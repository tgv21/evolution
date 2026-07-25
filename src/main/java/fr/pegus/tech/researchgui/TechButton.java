package fr.pegus.tech.researchgui;

import java.util.List;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import fr.pegus.tech.Tech;
import fr.pegus.utils.gui.GuiButton;
import net.kyori.adventure.text.Component;

public class TechButton extends GuiButton {

    private final Tech tech;
    private final int civilisationId;

    public TechButton(int slot, Tech tech, int civilisationId) {

        super(slot);

        this.tech = tech;
        this.civilisationId = civilisationId;
    }


    @Override
    public ItemStack getItem() {

        ItemStack item = new ItemStack(this.tech.getMaterial());

        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(tech.getDisplayName()));
        meta.lore(List.of(
            Component.text("§bResearch time: " + tech.getResearchTime() + "m"),
            Component.text(tech.getDescription())
        ));
        item.setItemMeta(meta);

        return item;
    }


    @Override
    public void onClick(Player player) {
        player.sendMessage("Tentative de recherche de " + tech.getDisplayName());
    }
}