package org.example.moodules;

import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerChangeHeldSlotEvent;
import net.minestom.server.item.ItemStack;
import org.example.MultiStateBlock;
import org.example.ExistedObjects.Tags;

public class RenderMultiStateBlockModule {

    public RenderMultiStateBlockModule(GlobalEventHandler handler){
           handler.addListener(PlayerChangeHeldSlotEvent.class, event ->{
               ItemStack item = event.getPlayer().getInventory().getItemStack(event.getSlot());
               Player player = event.getPlayer();
               for (MultiStateBlock multiStateBlock : MultiStateBlock.getList()){
                   if (item.hasTag(Tags.CHANGE_BLOCK_STATE)) {
                       if (multiStateBlock.getColorChangeItem().equals(item)) {
                           multiStateBlock.setSolid(player);
                       } else {
                           multiStateBlock.setTransparent(player);
                       }
                   }else {
                       multiStateBlock.setTransparent(player);
                   }
               }
           });
    }

}
