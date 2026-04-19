package org.example.ExistedObjects;

import net.minestom.server.item.ItemStack;
import net.minestom.server.item.Material;

public interface ColorItems {

    ItemStack RED_DYE = ItemStack.of(Material.RED_DYE).withTag(Tags.CHANGE_BLOCK_STATE, true);
    ItemStack BLUE_DYE = ItemStack.of(Material.BLUE_DYE).withTag(Tags.CHANGE_BLOCK_STATE, true);
    ItemStack GREEN_DYE = ItemStack.of(Material.GREEN_DYE).withTag(Tags.CHANGE_BLOCK_STATE, true);

}
