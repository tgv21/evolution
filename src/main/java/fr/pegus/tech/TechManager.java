package fr.pegus.tech;

import java.io.File;
import java.io.FileReader;
import java.util.HashMap;

import org.bukkit.plugin.java.JavaPlugin;

import com.google.gson.Gson;

public class TechManager {
    
    private final JavaPlugin plugin;

    private HashMap<String, Tech> techs;

    public TechManager(JavaPlugin plugin){
        this.plugin = plugin;
        this.techs = new HashMap<String, Tech>();
    }

    public void initTechs(){
        
        File pluginFolder = this.plugin.getDataFolder();
        if(!pluginFolder.exists()) pluginFolder.mkdir();

        File techsFolder = new File(pluginFolder, "techsFolder");
        if(!techsFolder.exists()) techsFolder.mkdir();

        Gson gson = new Gson();
        for(File techFile : techsFolder.listFiles()){
            try (FileReader reader = new FileReader(techFile)){
                Tech tech = gson.fromJson(reader, Tech.class);
                this.techs.put(tech.getName(), tech);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
