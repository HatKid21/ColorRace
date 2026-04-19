package org.example.SoloGame;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard {

    private List<Score> scores;

    public Leaderboard() {
        scores = new ArrayList<>();
    }

    public void addScore(Score score){
        scores.add(score);
        sort();
    }

    private void sort(){
        if (!check()){
            for (int i = 0; i < scores.size()-1; i++) {
                if (scores.get(i).getTime().toMillis() > scores.get(i+1).getTime().toMillis()){
                    Score one = scores.get(i);
                    Score two = scores.get(i+1);
                    scores.set(i,two);
                    scores.set(i+1,one);
                }
            }
            sort();
        }
    }

    private boolean check(){
        for (int i = 0; i < scores.size()-1; i++) {
            if (scores.get(i).getTime().toMillis() > scores.get(i+1).getTime().toMillis()){
                return false;
            }
        }
        return true;
    }

    public List<Score> geTopTen(){
        if (scores.size() < 10){
            return scores.subList(0,scores.size());
        }
        return scores.subList(0,10);
    }

}
