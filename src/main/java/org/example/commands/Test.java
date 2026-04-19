package org.example.commands;

import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;
import net.minestom.server.inventory.Inventory;
import net.minestom.server.inventory.InventoryType;
import org.example.ExistedObjects.ColorItems;

public class Test extends Command {


    public Test() {
        super("test");

        addSyntax((sender,context) -> {
            Player player = (Player) sender;
            Inventory inventory = new Inventory(InventoryType.CHEST_6_ROW, "TEST");
            inventory.addItemStack(ColorItems.BLUE_DYE);
            inventory.addViewer(player);
            player.openInventory(inventory);
        });

    }
}
