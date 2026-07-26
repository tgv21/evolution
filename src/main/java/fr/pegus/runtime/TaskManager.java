package fr.pegus.runtime;

import fr.pegus.Main;

public class TaskManager {
    
    private final Main main;

    public TaskManager(Main main){
        this.main = main;
    }

    public void createTasks(){
        MCDSVC proxyVoc = new MCDSVC(main, Main.PORT);
        proxyVoc.runTaskTimer(main, 0L, 20L);
        ResearchRuntime researchRuntime = new ResearchRuntime(main.getScoreboardManager());
        researchRuntime.runTaskTimer(main, 0L, 1200L);
    }
}
