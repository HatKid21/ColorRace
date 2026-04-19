package org.example.SoloGame;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerMoveEvent;

public class EndGameModule {

    public EndGameModule(GlobalEventHandler handler){
        handler.addListener(PlayerMoveEvent.class, event ->{
            if (event.getNewPosition().z() >= 167){
                SoloGame soloGame = SoloGame.getPlayerSoloGame(event.getPlayer());
                soloGame.changeGameState();
            }
        });
    }

}
