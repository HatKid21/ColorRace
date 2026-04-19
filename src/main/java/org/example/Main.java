package org.example;

import net.minestom.server.MinecraftServer;
import org.w3c.dom.Text;

public class Main {
    public static void main(String[] args) {

        MinecraftServer minecraftServer = MinecraftServer.init();

        ActivateModules.modulesImport();
        CommandRegister.registerCommands();

        TextDisplayLeaderboard.setup();

        minecraftServer.start("0.0.0.0", 25565);

    }


}