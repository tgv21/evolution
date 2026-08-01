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
        
        this.getLogger().info("Loading Evolution plugin...");

        Database db = Database.getInstance();
        db.migrate();
        
        this.guiManager = new GuiManager();
        this.scoreboardManager = new ScoreboardManager();
        TaskManager taskManager = new TaskManager(this);
        ListenerManager listenerManager = new ListenerManager(this);
        this.techManager = new TechManager(this);
        CommandManager commandManager = new CommandManager(this);

        taskManager.createTasks();
        listenerManager.registerListeners();
        techManager.initTechs();
        commandManager.createCommands();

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