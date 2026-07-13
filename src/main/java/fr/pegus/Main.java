package fr.pegus;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.database.Database;

public class Main extends JavaPlugin{

    @Override
    public void onEnable(){

        this.getLogger().info("Loading Evolution plugin");
        
        Database db = Database.getInstance();

        this.getLogger().info("Plugin Evolution loaded");
    }
}