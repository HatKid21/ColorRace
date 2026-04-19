package org.example.moodules;

import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerEntityInteractEvent;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.SharedInstance;
import org.example.ExistedObjects.Races;
import org.example.Race;
import org.example.SoloGame.SoloGame;
import org.example.ExistedObjects.Tags;

public class PlayerEntityInteractModule {

    public PlayerEntityInteractModule(GlobalEventHandler handler){
        handler.addListener(PlayerEntityInteractEvent.class, event ->{
            Player.Hand hand = event.getHand();
            if (event.getTarget().getTag(Tags.COLOR_RACE_MODE).equals("Solo mode") && hand.equals(Player.Hand.OFF)){
                event.getPlayer().setInstance(Races.FIRST.getSharedInstance());
                new SoloGame(event.getPlayer());
            } else if(event.getTarget().getTag(Tags.COLOR_RACE_MODE).equals("Multiplayer mode") && hand.equals(Player.Hand.OFF)){
                event.getPlayer().sendMessage("Multiplayer mode is under maintenance");
            }
        });
    }

}
