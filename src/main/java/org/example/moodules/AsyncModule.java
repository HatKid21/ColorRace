package org.example.moodules;

import net.kyori.adventure.text.Component;
import net.minestom.server.entity.GameMode;
import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Lobbies;
import org.example.ServerInstance;

public class AsyncModule {

    public AsyncModule(GlobalEventHandler handler){
        handler.addListener(AsyncPlayerConfigurationEvent.class, event ->{
            Player player = event.getPlayer();
            player.setGameMode(GameMode.ADVENTURE);
            player.setAllowFlying(true);
            ServerInstance lobby = Lobbies.RACE_LOBBY;
            event.setSpawningInstance(lobby.getInstance());
            player.setRespawnPoint(lobby.getSpawnPos());
            sendMessage(player);
        });
    }

    private void sendMessage(Player player){
        Instance instance = Lobbies.RACE_LOBBY.getInstance();
        instance.sendMessage(Component.text(player.getUsername() + " has joined"));
    }

}
