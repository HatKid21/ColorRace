package org.example.SoloGame;

import net.minestom.server.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;

public class Score implements Comparable<Score>{

    private final Player player;
    private Duration time;

    public Score(Player player, Duration time){
        this.player = player;
        this.time = time;
    }

    protected void setTime(Duration time) {
        this.time = time;
    }

    public Player getPlayer() {
        return player;
    }

    public Duration getTime() {
        return time;
    }


    @Override
    public int compareTo(@NotNull Score o) {
        return (int) o.getTime().toMillis();
    }
}
