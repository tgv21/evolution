package fr.pegus.scoreboard;

import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class CivilisationScoreboard {

    private final int civilisationId;

    private final Scoreboard scoreboard;
    private final Objective objective;


    public CivilisationScoreboard(int civilisationId, String title) {

        this.civilisationId = civilisationId;

        this.scoreboard =
            Bukkit.getScoreboardManager().getNewScoreboard();


        this.objective = scoreboard.registerNewObjective(
            "civ",
            Criteria.DUMMY,
            Component.text(
                LegacyComponentSerializer
                .legacySection()
                .serialize(
                    MiniMessage.miniMessage()
                    .deserialize(title)
                )
            )
        );

        this.objective.setDisplaySlot(
            org.bukkit.scoreboard.DisplaySlot.SIDEBAR
        );
    }


    public int getCivilisationId() {
        return civilisationId;
    }


    public Scoreboard getScoreboard() {
        return scoreboard;
    }


    public void setLine(
            String text,
            int score
    ) {

        objective
            .getScore(
                LegacyComponentSerializer
                .legacySection()
                .serialize(
                    MiniMessage.miniMessage()
                    .deserialize(text)
                )
            )
            .setScore(score);
    }
}