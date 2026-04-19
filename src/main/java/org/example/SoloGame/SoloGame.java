package org.example.SoloGame;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Player;
import net.minestom.server.event.player.PlayerMoveEvent;
import net.minestom.server.instance.SharedInstance;
import net.minestom.server.timer.TaskSchedule;
import org.example.ExistedObjects.Lobbies;
import org.example.ExistedObjects.Races;
import org.example.Race;
import org.example.TextDisplayLeaderboard;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class SoloGame {

    private static final List<SoloGame> soloGameList = new ArrayList<>();

    private Pos checkpoint;
    private Score score;
    private boolean waiting = false;
    private boolean game = false;
    private boolean leave;

    public SoloGame(Player player){
        this.checkpoint = Races.FIRST.getSpawnPos();
        this.score = new Score(player, Duration.ZERO);
        soloGameList.add(this);
        player.sendMessage(Component.text("Race: Default"));
        waiting();
    }

    private void waiting(){
        waiting = true;
        Player player = score.getPlayer();
        AtomicInteger time = new AtomicInteger(5);
        MinecraftServer.getSchedulerManager().submitTask(()->{
            Title title = Title.title(Component.text(time.get(), NamedTextColor.AQUA), Component.empty());
            player.showTitle(title);
            if (leave){
                leave();
                return TaskSchedule.stop();
            }
            if (time.get() <= 0){
                Title go = Title.title(Component.text("GO!", NamedTextColor.GREEN), Component.empty());
                player.showTitle(go);
                waiting = false;
                game();
                return TaskSchedule.stop();
            }
            time.getAndDecrement();
            return TaskSchedule.seconds(1);
        });
    }

    private void game(){
        game = true;
        checkpointChange();
        MinecraftServer.getSchedulerManager().submitTask(()->{
            score.setTime(score.getTime().plus(Duration.ofMillis(100)));
            score.getPlayer().sendActionBar(Component.text(score.getTime().toString().toLowerCase().substring(2)));
            if (!game){
                endGame();
                return TaskSchedule.stop();
            }
            if (leave){
                leave();
                return TaskSchedule.stop();
            }
            return TaskSchedule.millis(100);
        });
    }

    private void checkpointChange(){
        MinecraftServer.getGlobalEventHandler().addListener(PlayerMoveEvent.class, event ->{
            if (game){
                if (event.getNewPosition().z() >= 73 && event.getNewPosition().z() < 126){
                    checkpoint = new Pos(3,-2,73,0,0);
                } else if (event.getNewPosition().z() >= 126){
                    checkpoint = new Pos(3,7,126,0,0);
                }
            }
        });
    }

    public Pos getCheckpoint() {
        return checkpoint;
    }

    protected void changeGameState(){
        this.game = !game;
    }

    protected void setCheckpoint(Pos pos){
        this.checkpoint = pos;
    }

    protected void changeLeaveState(){
        this.leave = true;
    }

    public boolean isWaiting() {
        return waiting;
    }

    private void leave(){
        score.getPlayer().sendMessage("You have leaved the race. Your time won't be registered");
        returnToLobby();
        clearRace();
    }

    private void clearRace(){
        this.score = null;
        this.leave = false;
        this.checkpoint = null;
        soloGameList.remove(this);
    }

    private void returnToLobby(){
        score.getPlayer().setInstance(Lobbies.RACE_LOBBY.getInstance(), Lobbies.RACE_LOBBY.getSpawnPos());
    }

    protected void endGame(){
        score.getPlayer().setInstance(Lobbies.RACE_LOBBY.getInstance(), Lobbies.RACE_LOBBY.getSpawnPos());
        score.getPlayer().sendMessage("Your time is " + score.getTime().toString().substring(2).toLowerCase());
        Lobbies.RACE_LOBBY.getLeaderboard().addScore(score);
        TextDisplayLeaderboard.update();
        clearRace();
    }

    public Score getScore() {
        return score;
    }

    public static List<SoloGame> getSoloGameList(){
        return soloGameList;
    }

    public static SoloGame getPlayerSoloGame(Player player){
        for (SoloGame soloGame : soloGameList){
            if (soloGame.getScore().getPlayer().equals(player)){
                return soloGame;
            }
        }
        return null;
    }

}
