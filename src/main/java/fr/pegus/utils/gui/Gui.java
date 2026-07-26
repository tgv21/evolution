package fr.pegus.utils.gui;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import net.kyori.adventure.text.Component;

public abstract class Gui {

    protected Inventory inventory;

    private final Map<Integer, GuiButton> buttons = new HashMap<>();


    public Gui(String title, int size) {

        this.inventory = Bukkit.createInventory(
            null,
            size,
            Component.text(title)
        );
    }

    public abstract void initialize();

    public final void refresh() {

        this.buttons.clear();
        this.inventory.clear();

        initialize();
    }

    protected void addButton(GuiButton button) {

        buttons.put(
            button.getSlot(),
            button
        );

        inventory.setItem(
            button.getSlot(),
            button.getItem()
        );
    }

    public Map<Integer, GuiButton> getButtons() {
        return buttons;
    }

    public void open(Player player) {
        initialize();
        player.openInventory(inventory);
    }

    public Inventory getInventory() {
        return inventory;
    }
}