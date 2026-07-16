package fr.pegus;

import java.sql.SQLException;
import java.util.List;

import org.bukkit.plugin.java.JavaPlugin;

import fr.pegus.database.Database;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.CivilisationRepository;

public class Main extends JavaPlugin{

    @Override
    public void onEnable(){
        
        this.getLogger().info("Loading Evolution plugin...");

        Database db = Database.getInstance();
        db.migrate();

        this.getLogger().info("Plugin Evolution loaded");
    }
}