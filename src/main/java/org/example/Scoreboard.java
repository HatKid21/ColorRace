package org.example;

import net.kyori.adventure.text.Component;
import net.minestom.server.entity.Player;
import net.minestom.server.scoreboard.Sidebar;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Scoreboard extends Sidebar {

    private static final Map<UUID, Scoreboard> SCOREBOARDS = new ConcurrentHashMap<>();

    public Scoreboard(Player player, String scoreboardName){
        super(Component.text(scoreboardName));
        SCOREBOARDS.put(player.getUuid(),this);
        addViewer(player);
    }

    public Scoreboard(Player player, Component scoreboardName){
        super(scoreboardName);
        SCOREBOARDS.put(player.getUuid(),this);
        addViewer(player);
    }

    public void putLine(String line, Component text){
        if (getLine(line) == null){
            createLine(new ScoreboardLine(line,text,Integer.parseInt(line), NumberFormat.blank()));
        } else{
            updateLineContent(line,text);
        }
    }

    public void putEmptyLine(String line){
        putLine(line,Component.empty());
    }

    public static void removeScoreboard(Player player){
        SCOREBOARDS.remove(player.getUuid());
    }

    public static Scoreboard getScoreboard(Player player){
        return SCOREBOARDS.get(player.getUuid());
    }

}
