package fr.pegus;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.commands.CommandManager;
import fr.pegus.database.Database;
import fr.pegus.handlers.ListenerManager;
import fr.pegus.runtime.TaskManager;

public class Main extends JavaPlugin{

    public static final int PORT = 54000;

    @Override
    public void onEnable(){
        
        this.getLogger().info("Loading Evolution plugin...");

        this.getLogger().info("Enabling database...");
        Database db = Database.getInstance();
        db.migrate();
        this.getLogger().info("Database enabled");
        
        this.getLogger().info("Enabling tasks...");
        TaskManager taskManager = new TaskManager(this);
        taskManager.createTasks();
        this.getLogger().info("Tasks enabled");

        this.getLogger().info("Enabling handlers...");
        ListenerManager listenerManager = new ListenerManager(this);
        listenerManager.registerListeners();
        this.getLogger().info("Handlers enabled");

        this.getLogger().info("Enabling commands...");
        CommandManager commandManager = new CommandManager(this);
        commandManager.createCommands();
        this.getLogger().info("Commands enabled");

        this.getLogger().info("Plugin Evolution loaded");
    }
}