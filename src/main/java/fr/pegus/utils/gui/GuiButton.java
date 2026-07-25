package fr.pegus.utils.gui;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public abstract class GuiButton {

    private final int slot;


    public GuiButton(int slot) {
        this.slot = slot;
    }


    public abstract ItemStack getItem();


    public abstract void onClick(Player player);


    public int getSlot() {
        return slot;
    }
}