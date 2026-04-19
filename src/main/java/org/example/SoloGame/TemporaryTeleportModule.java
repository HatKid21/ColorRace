package org.example.SoloGame;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerMoveEvent;
import net.minestom.server.instance.SharedInstance;
import org.example.ExistedObjects.Races;

public class TemporaryTeleportModule {

    public TemporaryTeleportModule(GlobalEventHandler handler){
        handler.addListener(PlayerMoveEvent.class, event ->{
             if (SharedInstance.areLinked(Races.FIRST.getInstance(), event.getInstance())){
                 if(event.getNewPosition().y() < -20){
                     SoloGame soloGame = SoloGame.getPlayerSoloGame(event.getPlayer());
                     event.getPlayer().teleport(soloGame.getCheckpoint());
                 }
             }
        });
    }

}
