package fr.pegus.utils;

import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardUtils {
    public static void removeLinesWithScore(Scoreboard scoreboard, int score) {
        for (String entry : scoreboard.getEntries()) {
            Objective objective = scoreboard.getObjective(DisplaySlot.SIDEBAR);

            if (objective != null && objective.getScore(entry).getScore() == score) {
                scoreboard.resetScores(entry);
            }
        }
    }
}
