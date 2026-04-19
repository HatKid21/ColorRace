package org.example.SoloGame;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerMoveEvent;
import net.minestom.server.instance.SharedInstance;
import org.example.ExistedObjects.Races;

public class CheckPointModule {

    public CheckPointModule(GlobalEventHandler handler){
        handler.addListener(PlayerMoveEvent.class, event ->{
        });
    }

}
