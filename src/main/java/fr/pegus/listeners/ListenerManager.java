package fr.pegus.listeners;

import fr.pegus.Main;

public class ListenerManager {
    
    private final Main main;

    public ListenerManager(Main main){
        this.main = main;
    }

    public void registerListeners(){
        this.main.getServer().getPluginManager().registerEvents(new ConnectionListener(main.getScoreboardManager()), this.main);
        this.main.getServer().getPluginManager().registerEvents(new GuiListener(main.getGuiManager()), this.main);
        this.main.getServer().getPluginManager().registerEvents(new DeathListener(), this.main);
        this.main.getServer().getPluginManager().registerEvents(new TechEventListener(main.getTechManager()), main);
    }
}
