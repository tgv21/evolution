package fr.pegus.scoreboard;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.entity.Player;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.services.GetCivilisation;
import fr.pegus.database.civilisationresearch.CivilisationResearchEntity;
import fr.pegus.database.civilisationresearch.services.GetCivilisationResearch;
import fr.pegus.utils.ScoreboardUtils;


public class ScoreboardManager {


    private final Map<Integer, CivilisationScoreboard> scoreboards;

    public ScoreboardManager() {
        this.scoreboards = new HashMap<>();
    }

    public void register(
            CivilisationScoreboard scoreboard
    ) {

        scoreboards.put(
            scoreboard.getCivilisationId(),
            scoreboard
        );
    }

    public CivilisationScoreboard get(
            int civilisationId
    ) {

        return scoreboards.get(civilisationId);
    }



    public void apply(
            Player player,
            int civilisationId
    ) {

        CivilisationScoreboard scoreboard =
            get(civilisationId);


        if(scoreboard == null) {
            return;
        }


        player.setScoreboard(
            scoreboard.getScoreboard()
        );
    }
    
    public void refresh(int civilisation){

        CivilisationEntity entity;
        String techName = "None";
        int remaining = 0;
        try{
            entity = GetCivilisation.getById(civilisation);
            if(GetCivilisationResearch.exists(civilisation)){
                CivilisationResearchEntity rch = GetCivilisationResearch.getByCivilisation(civilisation);
                techName = rch.getTechPath();
                techName = techName.substring(0, techName.length() - 5);
                remaining = rch.getRemainingMinutes();
            }
        }catch (DatabaseException e){
            return;
        }
        
        if(!this.scoreboards.containsKey(civilisation)){
            this.scoreboards.put(civilisation, new CivilisationScoreboard(civilisation,"<dark_purple><bold>Evolution</bold></dark_purple>"));
        }
        CivilisationScoreboard board = this.scoreboards.get(civilisation);
        ScoreboardUtils.removeLinesWithScore(board.getScoreboard(), -1);
        ScoreboardUtils.removeLinesWithScore(board.getScoreboard(), -4);
        ScoreboardUtils.removeLinesWithScore(board.getScoreboard(), -5);
        board.setLine("<dark_green>Civilisation: " + entity.getName() + "</dark_green>", -1);
        board.setLine(" ", -2);
        board.setLine("<dark_green>Researching:</dark_green>", -3);
        board.setLine("<aqua>  " + techName + "</aqua>", -4);
        board.setLine("<dark_green>Time: </dark_green><aqua>" + remaining +"m</aqua>", -5);
    }
}