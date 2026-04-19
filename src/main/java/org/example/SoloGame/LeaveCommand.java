package org.example.SoloGame;

import net.kyori.adventure.text.Component;
import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;
import net.minestom.server.instance.SharedInstance;
import org.example.ExistedObjects.Lobbies;
import org.example.ExistedObjects.Races;

public class LeaveCommand extends Command {

    public LeaveCommand(){
        super("leave");

        addSyntax((sender, context) ->{
            Player player = (Player) sender;
            if (SharedInstance.areLinked(player.getInstance(), Races.FIRST.getInstance())){
                for(SoloGame soloGame : SoloGame.getSoloGameList()){
                    if (soloGame.getScore().getPlayer().equals(player)){
                        soloGame.changeLeaveState();
                    }
                }
            }
        });

    }
}
