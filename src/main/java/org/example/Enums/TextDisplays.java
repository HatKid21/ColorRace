package org.example.Enums;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.metadata.display.TextDisplayMeta;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Lobbies;

public enum TextDisplays {

    TUTORIAL(Lobbies.RACE_LOBBY.getInstance(), new Pos(8.5, -40,19, 180, 0),
            Component.text("Color race\n", NamedTextColor.AQUA)
            .append(Component.text("Use your color dyes to change block state\n", NamedTextColor.WHITE))
            .append(Component.text("Use slime block to gain jump boost\n", NamedTextColor.WHITE))
            .append(Component.text("Play solo or with other people\n",NamedTextColor.WHITE))
            .append(Component.text("Try your best to get to the finish as fast as you can", NamedTextColor.WHITE))),
    SOLO_PLAY(Lobbies.RACE_LOBBY.getInstance(), new Pos(-2.5, -40,8.5, -90, 0),
            Component.text("Solo mode\n", NamedTextColor.AQUA)
            .append(Component.text("Run alone and put your name in the leaderboard", NamedTextColor.WHITE))),
    MULTI_PLAY(Lobbies.RACE_LOBBY.getInstance(), new Pos(19.5, -40,8.5, 90, 0),
            Component.text("Multiplayer mode\n", NamedTextColor.AQUA)
            .append(Component.text("Get into queue and compete with other players for the first place", NamedTextColor.WHITE)));

    private final Component text;
    private Entity textDisplay;
    private final Instance instance;
    private final Pos spawnPosition;

    TextDisplays(Instance instance, Pos spawnPosition, Component text){
        this.text = text;
        this.spawnPosition = spawnPosition;
        this.instance = instance;
        createTextDisplay();
    }

    public Pos getSpawnPosition() {
        return spawnPosition;
    }

    private void createTextDisplay(){
        Entity textDisplay = new Entity(EntityType.TEXT_DISPLAY);
        TextDisplayMeta meta = (TextDisplayMeta) textDisplay.getEntityMeta();
        meta.setText(text);
        textDisplay.setNoGravity(true);
        this.textDisplay = textDisplay;
    }

    public void setInstance(){
        textDisplay.setInstance(instance,spawnPosition);
    }

}
