package org.example;

import net.minestom.server.MinecraftServer;
import net.minestom.server.command.CommandManager;
import org.example.SoloGame.LeaveCommand;
import org.example.SoloGame.SoloCommand;
import org.example.commands.Test;

public class CommandRegister {

    public static void registerCommands(){
        CommandManager commandManager = MinecraftServer.getCommandManager();
        commandManager.register(new LeaveCommand());
        commandManager.register(new Test());
        commandManager.register(new SoloCommand());
    }

}
