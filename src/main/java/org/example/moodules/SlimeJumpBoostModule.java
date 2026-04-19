package org.example.moodules;

import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerMoveEvent;
import net.minestom.server.instance.block.Block;

public class SlimeJumpBoostModule {

    public SlimeJumpBoostModule(GlobalEventHandler handler){
        handler.addListener(PlayerMoveEvent.class, event -> {
            Player player = event.getPlayer();
           if (player.getInstance().getBlock(event.getNewPosition().add(0,-0.5,0)).equals(Block.SLIME_BLOCK)){
               player.setVelocity(new Vec(0,30,0));
           }
        });
    }

}
