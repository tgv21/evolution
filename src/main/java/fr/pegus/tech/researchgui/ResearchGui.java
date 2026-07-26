package fr.pegus.tech.researchgui;

import java.util.List;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisationtech.services.GetCivTech;
import fr.pegus.scoreboard.ScoreboardManager;
import fr.pegus.tech.Tech;
import fr.pegus.tech.requisite.Requisite;
import fr.pegus.utils.gui.Gui;
import net.kyori.adventure.text.Component;

public class ResearchGui extends Gui {

    private final ScoreboardManager scoreboardManager;
    private final int civilisationId;
    private final List<Tech> allTechs;

    public ResearchGui(ScoreboardManager scoreboardManager, int civilisationId, List<Tech> allTechs) {
        super("Tech reasearch", 54);

        this.scoreboardManager = scoreboardManager;
        this.civilisationId = civilisationId;
        this.allTechs = allTechs;
    }


    @Override
    public void initialize() {

        createBorder();

        int slot = 10;

        for (Tech tech : getResearchableTechs()) {

            while (isBorder(slot)) {
                slot++;
            }

            addButton(
                new TechButton(slot, this, tech, civilisationId)
            );

            slot++;
        }
    }


    private List<Tech> getResearchableTechs() {
        return allTechs.stream()
            .filter(this::canResearch)
            .toList();
    }


    private boolean canResearch(Tech tech) {

        try{
            if(GetCivTech.hasUnlocked(this.civilisationId, tech.getName() + ".json")){
                return false;
            }
        }catch (DatabaseException e){
            return false;
        }
        
        for (Requisite requisite : tech.getRequisites()) {

            if (!requisite.isMet(civilisationId)) {
                return false;
            }
        }

        return true;
    }

    private void createBorder() {

        for (int slot = 0; slot < 54; slot++) {
            if (isBorder(slot)) {
                inventory.setItem(
                    slot,
                    createGlass()
                );
            }
        }
    }


    private boolean isBorder(int slot) {

        int row = slot / 9;
        int col = slot % 9;

        return row == 0
            || row == 5
            || col == 0
            || col == 8;
    }


    private ItemStack createGlass() {

        ItemStack item = new ItemStack(
            Material.BLACK_STAINED_GLASS_PANE
        );

        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(" "));

        item.setItemMeta(meta);

        return item;
    }

    public ScoreboardManager getScoreboardManager(){
        return this.scoreboardManager;
    }
}