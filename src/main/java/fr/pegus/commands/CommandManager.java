package fr.pegus.commands;

import fr.pegus.Main;
import fr.pegus.commands.civilisation.CivilisationCommand;
import fr.pegus.commands.player.PlayerCommand;
import fr.pegus.commands.research.ResearchCommand;

public class CommandManager {
    
    private final Main main;

    public CommandManager(Main main){
        this.main = main;
    }

    public void createCommands(){
        this.main.getCommand("civilisation").setExecutor(new CivilisationCommand());
        this.main.getCommand("player").setExecutor(new PlayerCommand());
        this.main.getCommand("research").setExecutor(new ResearchCommand(this.main.getTechManager()));
    }
}
