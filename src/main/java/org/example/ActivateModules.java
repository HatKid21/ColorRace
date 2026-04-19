package org.example;

import net.minestom.server.MinecraftServer;
import net.minestom.server.event.GlobalEventHandler;
import org.example.SoloGame.EndGameModule;
import org.example.SoloGame.TemporaryTeleportModule;
import org.example.SoloGame.WaitingModule;
import org.example.moodules.*;

public class ActivateModules {

    public static void modulesImport(){
        GlobalEventHandler handler = MinecraftServer.getGlobalEventHandler();
        new AsyncModule(handler);
        new PlayerSpawnModule(handler);
        new DisconnectModule(handler);
        new SlimeJumpBoostModule(handler);
        new ChunkLoadModule(handler);
        new RenderMultiStateBlockModule(handler);
        new GiveStarterItemsModule(handler);
        new GetLobbyTeamModule(handler);
        new TextDisplayRenderModule(handler);
        new PlayerEntityInteractModule(handler);
        new PlayerNPCRenderModule(handler);
        new TemporaryTeleportModule(handler);
        new WaitingModule(handler);
        new EndGameModule(handler);
    }

}
