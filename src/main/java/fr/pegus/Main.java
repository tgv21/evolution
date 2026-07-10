package fr.pegus;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin{

    @Override
    public void onEnable(){
        this.getLogger().info("Loading Evolution plugin");
        this.getLogger().info("Plugin Evolution loaded");
    }
}