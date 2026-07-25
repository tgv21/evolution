package fr.pegus.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import fr.pegus.utils.gui.Gui;
import fr.pegus.utils.gui.GuiButton;
import fr.pegus.utils.gui.GuiManager;

public class GuiListener implements Listener {


    private final GuiManager manager;


    public GuiListener(GuiManager manager) {
        this.manager = manager;
    }


    @EventHandler
    public void onClick(InventoryClickEvent event) {

        if (!(event.getWhoClicked() instanceof Player player)) return;

        Gui gui = manager.getGui(event.getInventory());

        if(gui == null) return;

        event.setCancelled(true);

        GuiButton button = manager.getButton(
            gui,
            event.getSlot()
        );

        if(button != null) {
            button.onClick(player);
        }
    }
}