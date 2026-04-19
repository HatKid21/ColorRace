package org.example;

import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.SharedInstance;
import net.minestom.server.instance.anvil.AnvilLoader;
import org.example.SoloGame.Leaderboard;

public class ServerInstance {

    private Leaderboard leaderboard;
    private final InstanceContainer instanceContainer;
    private final Instance instance;
    private final Pos spawnPos;

    public ServerInstance(String path, Pos spawnPos){
        InstanceContainer instanceContainer = MinecraftServer.getInstanceManager().createInstanceContainer();
        instanceContainer.setChunkLoader(new AnvilLoader(path));
        this.instanceContainer = instanceContainer;
        this.instance = instanceContainer;
        this.spawnPos = spawnPos;
        this.leaderboard = new Leaderboard();
    }

    public SharedInstance getSharedInstance(){
        return MinecraftServer.getInstanceManager().createSharedInstance(instanceContainer);
    }

    public Leaderboard getLeaderboard() {
        return leaderboard;
    }

    public Instance getInstance() {
        return instance;
    }

    public Pos getSpawnPos() {
        return spawnPos;
    }

}
