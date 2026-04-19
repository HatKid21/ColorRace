package org.example.moodules;

import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerSpawnEvent;
import org.example.Enums.NPC;
import org.example.ExistedObjects.Lobbies;

public class PlayerNPCRenderModule {

    public PlayerNPCRenderModule(GlobalEventHandler handler){
        handler.addListener(PlayerSpawnEvent.class, event ->{
            Player player = event.getPlayer();
            if (player.getInstance().equals(Lobbies.RACE_LOBBY.getInstance())){
                for (NPC npc : NPC.values()){
                    if (npc.getPlaybackPlayer().getViewers().contains(player)){
                        npc.getPlaybackPlayer().updateNewViewer(player);
                    } else{
                        npc.getPlaybackPlayer().updateOldViewer(player);
                    }
                }
            }
        });
    }

}
