package org.example.moodules;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.instance.InstanceChunkLoadEvent;
import net.minestom.server.instance.Chunk;
import org.example.Enums.TextDisplays;

public class TextDisplayRenderModule {

    public TextDisplayRenderModule(GlobalEventHandler handler){
        handler.addListener(InstanceChunkLoadEvent.class, event->{
            for (TextDisplays textDisplay : TextDisplays.values()){;
                if (event.getChunkX() == textDisplay.getSpawnPosition().chunkX() && event.getChunkZ() == textDisplay.getSpawnPosition().chunkZ()){
                    textDisplay.setInstance();
                }
            }
        });
    }

}
