package org.example.moodules;

import net.minestom.server.coordinate.Point;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.instance.InstanceChunkLoadEvent;
import net.minestom.server.instance.Chunk;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.block.Block;
import org.example.MultiStateBlock;

public class ChunkLoadModule {

    public ChunkLoadModule(GlobalEventHandler handler){
        handler.addListener(InstanceChunkLoadEvent.class, event ->{
            int chunkX = event.getChunkX();
            int chunkZ = event.getChunkZ();
            Instance instance = event.getInstance();
            Chunk chunk = event.getInstance().getChunk(chunkX,chunkZ);
            for (int x = 0; x < 16; x++){
                for (int y = 256; y > -64; y--){
                    for(int z = 0; z < 16; z++){
                        assert chunk != null;
                        Block block = chunk.getBlock(x,y,z);
                        Point point = new Pos(x,y,z);
                        if (block.equals(Block.BLUE_CONCRETE)){
                            new MultiStateBlock(MultiStateBlock.getBlue(), instance,point, chunkX, chunkZ);
                            chunk.setBlock(x,y,z, Block.AIR);
                        } else if (block.equals(Block.GREEN_CONCRETE)){
                            new MultiStateBlock(MultiStateBlock.getGreen(), instance,point,chunkX, chunkZ);
                            chunk.setBlock(x,y,z, Block.AIR);
                        } else if (block.equals(Block.RED_CONCRETE)) {
                            new MultiStateBlock(MultiStateBlock.getRed(), instance,point,chunkX, chunkZ);
                            chunk.setBlock(x,y,z, Block.AIR);
                        }
                    }
                }
            }
        });
    }

}
