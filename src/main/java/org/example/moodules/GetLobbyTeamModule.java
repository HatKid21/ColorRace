package org.example.moodules;

import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Lobbies;
import org.example.ExistedObjects.Teams;

public class GetLobbyTeamModule {

    public GetLobbyTeamModule(GlobalEventHandler handler){

        handler.addListener(AsyncPlayerConfigurationEvent.class, event ->{
            Instance instance = event.getSpawningInstance();
            if (instance.equals(Lobbies.RACE_LOBBY.getInstance())){
                event.getPlayer().setTeam(Teams.LOBBY);
            }
        });
    }

}
