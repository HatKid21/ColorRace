package org.example;


import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.metadata.display.TextDisplayMeta;
import net.minestom.server.instance.Instance;
import org.example.ExistedObjects.Lobbies;
import org.example.SoloGame.Leaderboard;
import org.example.SoloGame.Score;

import java.util.List;

public class TextDisplayLeaderboard {

    private static final Entity TEXT_DISPLAY = new Entity(EntityType.TEXT_DISPLAY);
    private static final Pos SPAWN_POINT = new Pos(8.5,-41,-2.5);
    private static final ServerInstance INSTANCE = Lobbies.RACE_LOBBY;

    public static void setup(){
        TEXT_DISPLAY.setNoGravity(true);
        TextDisplayMeta meta = (TextDisplayMeta) TEXT_DISPLAY.getEntityMeta();
        meta.setText(getText(INSTANCE.getLeaderboard()));
        TEXT_DISPLAY.setInstance(INSTANCE.getInstance(), SPAWN_POINT);
    }

    private static TextColor getColorByPlace(int place){
        return switch (place){
            case 1 -> NamedTextColor.GOLD;
            case 2 -> NamedTextColor.GRAY;
            case 3 -> TextColor.color(205,127,50);
            default -> NamedTextColor.WHITE;
        };
    }

    private static Component getText(Leaderboard leaderboard){
        List<Score> topTen = leaderboard.geTopTen();
        Component text = Component.text("Leaderboard\n", NamedTextColor.AQUA);
        for (int i = 0; i < 10; i++) {
            if (i >= topTen.size()){
               text = text.append(Component.text((i+1) + ". " + "---------- \n", getColorByPlace(i+1)));
            } else{
                text = text.append(Component.text((i+1) + ". " + topTen.get(i).getPlayer().getUsername() + topTen.get(i).getTime().toString().toLowerCase().substring(2) + "\n", getColorByPlace(i+1)));
            }
        }
        return text;
    }

    public static void update(){
        TextDisplayMeta meta = (TextDisplayMeta) TEXT_DISPLAY.getEntityMeta();
        meta.setText(getText(INSTANCE.getLeaderboard()));
    }

}
