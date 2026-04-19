package org.example.SoloGame;

import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerMoveEvent;

public class WaitingModule {

    public WaitingModule(GlobalEventHandler handler){
        handler.addListener(PlayerMoveEvent.class, event ->{
            Player player = event.getPlayer();
            for (SoloGame soloGame : SoloGame.getSoloGameList()){
                if (soloGame.getScore().getPlayer().equals(player) && soloGame.isWaiting()){
                    event.setCancelled(true);
                }
            }
        });
    }

}
