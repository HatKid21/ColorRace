package org.example.SoloGame;

import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;
import org.example.ExistedObjects.Races;

public class SoloCommand extends Command {

    public SoloCommand(){
        super("solo");

        addSyntax((sender, context) ->{
            Player player = (Player) sender;
            player.setInstance(Races.FIRST.getSharedInstance());
            new SoloGame(player);
        });

    }

}
