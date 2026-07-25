package fr.pegus.handlers;

import fr.pegus.Main;

public class ListenerManager {
    
    private final Main main;

    public ListenerManager(Main main){
        this.main = main;
    }

    public void registerListeners(){
        this.main.getServer().getPluginManager().registerEvents(new ConnectionListener(), this.main);
    }
}
