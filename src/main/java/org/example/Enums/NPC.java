package org.example.Enums;

import net.minestom.server.coordinate.Pos;
import net.minestom.server.instance.Instance;
import net.minestom.server.tag.Tag;
import org.example.ExistedObjects.Lobbies;
import org.example.PlaybackPlayer;
import org.example.ExistedObjects.Tags;

public enum NPC {

    SOLO("Solo mode", Lobbies.RACE_LOBBY.getInstance(),new Pos(-12.5,-41,8.5,-90,0), Tags.COLOR_RACE_MODE),
    MULTIPLAYER("Multiplayer mode",Lobbies.RACE_LOBBY.getInstance(), new Pos(29.5,-41,8.5,90,0), Tags.COLOR_RACE_MODE);

    private PlaybackPlayer playbackPlayer;

    NPC(String name, Instance instance, Pos pos, Tag<String> tag){
        PlaybackPlayer playbackPlayer  = new PlaybackPlayer(name,"_Cat_Gamer_","Steve");
        playbackPlayer.setTag(tag,name);
        playbackPlayer.setInstance(instance, pos);
        this.playbackPlayer = playbackPlayer;
    }

    public PlaybackPlayer getPlaybackPlayer() {
        return playbackPlayer;
    }
}
