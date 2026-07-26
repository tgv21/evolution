package fr.pegus.runtime;

import org.bukkit.scheduler.BukkitRunnable;

import fr.pegus.database.civilisationresearch.CivilisationResearchEntity;
import fr.pegus.database.civilisationresearch.services.GetCivilisationResearch;
import fr.pegus.database.civilisationresearch.services.ManageCivilisationResearch;
import fr.pegus.database.civilisationtech.services.ManageCivTech;
import fr.pegus.scoreboard.ScoreboardManager;

public class ResearchRuntime extends BukkitRunnable{

    private final ScoreboardManager scoreboardManager;

    public ResearchRuntime(ScoreboardManager scoreboardManager){
        this.scoreboardManager = scoreboardManager;
    }

    @Override
    public void run() {
        for (CivilisationResearchEntity research :
                GetCivilisationResearch.getAll()) {

            ManageCivilisationResearch.decrement(research);

            if (research.getRemainingMinutes() <= 0) {

                ManageCivTech.unlock(
                    research.getCivilisationId(),
                    research.getTechPath()
                );

                ManageCivilisationResearch.finish(research);
            }

            this.scoreboardManager.refresh(research.getCivilisationId());
        }
    }
}