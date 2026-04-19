package org.example;

import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Player;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.SharedInstance;

public class Race extends ServerInstance{

    public Race(String path, Pos spawnPos) {
        super(path, spawnPos);
    }

}
