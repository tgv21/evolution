package fr.pegus;

import java.io.File;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.commands.CommandManager;
import fr.pegus.database.Database;
import fr.pegus.listeners.ListenerManager;
import fr.pegus.runtime.TaskManager;
import fr.pegus.scoreboard.ScoreboardManager;
import fr.pegus.tech.TechManager;
import fr.pegus.utils.gui.GuiManager;

public class Main extends JavaPlugin{

    public static File pluginFolder;
    public static final int PORT = 54000;

    private GuiManager guiManager;
    private TechManager techManager;
    private ScoreboardManager scoreboardManager;

    @Override
    public void onEnable(){

        Main.pluginFolder = this.getDataFolder();

        this.guiManager = new GuiManager();
        this.scoreboardManager = new ScoreboardManager();
        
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

        this.getLogger().info("Enabling techs...");
        this.techManager = new TechManager(this);
        techManager.initTechs();
        this.getLogger().info("Techs enabled");

        this.getLogger().info("Enabling commands...");
        CommandManager commandManager = new CommandManager(this);
        commandManager.createCommands();
        this.getLogger().info("Commands enabled");

        this.getLogger().info("Plugin Evolution loaded");
    }

    public GuiManager getGuiManager(){
        return this.guiManager;
    }

    public TechManager getTechManager(){
        return this.techManager;
    }

    public ScoreboardManager getScoreboardManager(){
        return this.scoreboardManager;
    }
}