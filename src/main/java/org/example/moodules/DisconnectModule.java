package org.example.moodules;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.PlayerDisconnectEvent;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Teams;

public class DisconnectModule {

    public DisconnectModule(GlobalEventHandler handler){
        handler.addListener(PlayerDisconnectEvent.class, event ->{
            Instance instance = event.getInstance();
            instance.sendMessage(Component.text(event.getPlayer().getUsername() + "has leaved", TextColor.color(245, 66, 78)));
            Teams.LOBBY.removeMember(event.getPlayer().getUsername());
        });
    }

}
