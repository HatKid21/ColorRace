package org.example.ExistedObjects;

import net.minestom.server.MinecraftServer;
import net.minestom.server.scoreboard.Team;

public interface Teams {

    Team LOBBY = MinecraftServer.getTeamManager().createTeam("LobbyTeam");
    Team SOLO = MinecraftServer.getTeamManager().createTeam("SoloPlay");

}
