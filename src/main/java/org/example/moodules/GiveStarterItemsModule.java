package org.example.moodules;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerSpawnEvent;
import net.minestom.server.inventory.PlayerInventory;
import org.example.ExistedObjects.ColorItems;

public class GiveStarterItemsModule {

    public GiveStarterItemsModule(GlobalEventHandler handler){
        handler.addListener(PlayerSpawnEvent.class, event ->{
            PlayerInventory inventory = event.getPlayer().getInventory();
            inventory.clear();
            inventory.addItemStack(ColorItems.GREEN_DYE);
            inventory.addItemStack(ColorItems.RED_DYE);
            inventory.addItemStack(ColorItems.BLUE_DYE);
        });
    }

}
