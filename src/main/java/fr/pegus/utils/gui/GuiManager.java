package fr.pegus.utils.gui;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class GuiManager {


    private final Map<Inventory, Gui> guis = new HashMap<>();


    public void open(Player player, Gui gui) {

        guis.put(
            gui.getInventory(),
            gui
        );

        gui.open(player);
    }


    public Gui getGui(Inventory inventory) {
        return guis.get(inventory);
    }

    public GuiButton getButton(Gui gui, int slot) {
        return gui.getButtons().get(slot);
    }
}