package org.example.moodules;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerSpawnEvent;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Lobbies;
import org.example.Scoreboard;

public class PlayerSpawnModule {

    public PlayerSpawnModule(GlobalEventHandler handler){
        handler.addListener(PlayerSpawnEvent.class, event ->{
            Player player = event.getPlayer();
            Instance instance = event.getInstance();
            if (instance.equals(Lobbies.RACE_LOBBY.getInstance())){
                new Scoreboard(player,Component.text("Color race lobby",NamedTextColor.AQUA));
                Scoreboard.getScoreboard(player).putLine("1", Component.text("Put some text here"));
            }
        });
    }

}
