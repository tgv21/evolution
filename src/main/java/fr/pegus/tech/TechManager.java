package fr.pegus.tech;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.UUID;

import org.bukkit.entity.Player;

import com.google.gson.Gson;

import fr.pegus.Main;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.services.GetPlayer;
import fr.pegus.gson.GsonManager;
import fr.pegus.tech.researchgui.ResearchGui;
import fr.pegus.utils.gui.GuiManager;
import net.kyori.adventure.text.Component;

public class TechManager {

    private final Main main;
    private ArrayList<Tech> techs;

    public TechManager(Main main){
        this.main = main;
        this.techs = new ArrayList<Tech>();
    }

    public void openResearchGui(Player player){
        GuiManager guiManager = main.getGuiManager();
        UUID uuid = player.getUniqueId();
        int id;
        try{
            id = GetPlayer.getFromUuid(uuid).getCivilisationId();
            guiManager.open(player, new ResearchGui(main.getScoreboardManager(), id, this.techs));
        } catch (DatabaseException e){
            player.sendMessage(Component.text(e.getMessage()));
        }
    }

    public void initTechs(){
        
        File pluginFolder = Main.pluginFolder;
        if(!pluginFolder.exists()) pluginFolder.mkdir();

        File techsFolder = new File(pluginFolder, "techsFolder");
        if(!techsFolder.exists()) techsFolder.mkdir();

        Gson gson = GsonManager.INSTANCE;
        for(File techFile : techsFolder.listFiles()){
            try (FileReader reader = new FileReader(techFile)){
                Tech tech = gson.fromJson(reader, Tech.class);
                this.techs.add(tech);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public ArrayList<Tech> getTechs(){
        return this.techs;
    }
}
