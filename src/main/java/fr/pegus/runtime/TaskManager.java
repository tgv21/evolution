package fr.pegus.runtime;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.Main;

public class TaskManager {
    
    private final JavaPlugin plugin;

    public TaskManager(JavaPlugin plugin){
        this.plugin = plugin;
    }

    public void createTasks(){
        MCDSVC proxyVoc = new MCDSVC(plugin, Main.PORT);
        proxyVoc.runTaskTimer(plugin, 0L, 40L);
    }
}
