package org.example;

import net.minestom.server.coordinate.Point;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.Player;
import net.minestom.server.entity.metadata.display.BlockDisplayMeta;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.SharedInstance;
import net.minestom.server.instance.block.Block;
import net.minestom.server.item.ItemStack;
import net.minestom.server.network.packet.server.play.BlockChangePacket;
import org.example.ExistedObjects.ColorItems;

import java.util.ArrayList;
import java.util.List;

public class MultiStateBlock {

    private static final MultiStateBlock RED = new MultiStateBlock(Block.RED_CONCRETE, Block.RED_STAINED_GLASS, ColorItems.RED_DYE);
    private static final MultiStateBlock BLUE = new MultiStateBlock(Block.BLUE_CONCRETE, Block.BLUE_STAINED_GLASS, ColorItems.BLUE_DYE);
    private static final MultiStateBlock GREEN = new MultiStateBlock(Block.GREEN_CONCRETE, Block.GREEN_STAINED_GLASS, ColorItems.GREEN_DYE);

    private static final List<MultiStateBlock> MULTI_STATE_BLOCK_LIST = new ArrayList<>();

    private Instance instance;
    private final Block solidBlock;
    private final Block transparentBlock;
    private Entity transparentBlockDisplay;
    private final ItemStack colorChangeItem;

    private Point point;

    public MultiStateBlock(MultiStateBlock multiStateBlock, Instance instance, Point point, int chunkX, int chunkZ){
        this.solidBlock = multiStateBlock.getSolidBlock();
        this.instance = instance;
        this.transparentBlock = multiStateBlock.getTransparentBlock();
        this.colorChangeItem = multiStateBlock.getColorChangeItem();
        convertToAbsoluteCoordinates(point, chunkX, chunkZ);
        this.transparentBlockDisplay = createBlockDisplay(transparentBlock);
        MULTI_STATE_BLOCK_LIST.add(this);
    }

    private void convertToAbsoluteCoordinates(Point point, int chunkX, int chunkZ){
        this.point = point.add(chunkX*16, 0 , chunkZ*16);
    }

    private Entity createBlockDisplay(Block block){
        Entity display = new Entity(EntityType.BLOCK_DISPLAY);
        BlockDisplayMeta meta = (BlockDisplayMeta) display.getEntityMeta();
        meta.setBlockState(block);
        display.setNoGravity(true);
        display.setInstance(instance);
        display.teleport(new Pos(point));
        return display;
    }

    private MultiStateBlock(Block solid, Block transparent, ItemStack colorChangeItem){
        this.solidBlock = solid;
        this.transparentBlock = transparent;
        this.colorChangeItem = colorChangeItem;
    }

    private boolean compareInstances(Instance playerInst, Instance multiBlockInst){
        boolean shared = SharedInstance.areLinked(multiBlockInst,playerInst);
        if (shared){
            return true;
        } else {
            return playerInst.equals(multiBlockInst);
        }
    }

    public void setSolid(Player player){
        if (compareInstances(player.getInstance(),instance)){
            transparentBlockDisplay.removeViewer(player);
            player.sendPacket(new BlockChangePacket(point,solidBlock));
        }
    }

    public void setTransparent(Player player){
        if (compareInstances(player.getInstance(), instance)){
            transparentBlockDisplay.addViewer(player);
            player.sendPacket(new BlockChangePacket(point,Block.AIR));
        }
    }

    public static MultiStateBlock getRed(){
        return RED;
    }

    public static MultiStateBlock getBlue(){
        return BLUE;
    }

    public static MultiStateBlock getGreen(){
        return GREEN;
    }

    public Block getSolidBlock(){
        return solidBlock;
    }

    public Block getTransparentBlock(){
        return transparentBlock;
    }

    public ItemStack getColorChangeItem(){
        return colorChangeItem;
    }

    public static List<MultiStateBlock> getList(){
        return MULTI_STATE_BLOCK_LIST;
    }

    public Instance getInstance() {
        return instance;
    }
}