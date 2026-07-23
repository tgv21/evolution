package fr.pegus.commands;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.commands.civilisation.CivilisationCommand;
import fr.pegus.commands.player.PlayerCommand;

public class CommandManager {
    
    private final JavaPlugin plugin;

    public CommandManager(JavaPlugin plugin){
        this.plugin = plugin;
    }

    public void createCommands(){
        this.plugin.getCommand("civilisation").setExecutor(new CivilisationCommand());
        this.plugin.getCommand("player").setExecutor(new PlayerCommand());
    }
}
