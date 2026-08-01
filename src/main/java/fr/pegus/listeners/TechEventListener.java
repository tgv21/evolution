package fr.pegus.listeners;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import fr.pegus.database.civilisationtech.CivilisationTechEntity;
import fr.pegus.database.civilisationtech.services.GetCivTech;
import fr.pegus.database.player.services.GetPlayer;
import fr.pegus.tech.Tech;
import fr.pegus.tech.TechManager;
import fr.pegus.tech.restriction.BlockRestriction;
import fr.pegus.tech.restriction.Restriction;

public class TechEventListener implements Listener{

    private final TechManager techManager;

    public TechEventListener(TechManager techManager){
        this.techManager = techManager;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){

        UUID uuid = event.getPlayer().getUniqueId();
        int civId = GetPlayer.getFromUuid(uuid).getCivilisationId();
        applyRestrictions(BlockRestriction.class, event, civId);
    }

    private void applyRestrictions(Class<? extends Restriction> clazz, Event event, int civId){

        List<String> techsName = new ArrayList<String>();
        for(CivilisationTechEntity e : GetCivTech.getLockedTechs(civId)){
            techsName.add(e.getTechPath());
        }

        for(Tech tech : this.techManager.getTechs()){
            if(techsName.contains(tech.getName()+".json")){
                for(Restriction restriction : tech.getRestrictions()){
                    if(clazz.isInstance(restriction)){
                        restriction.onEvent(event);
                    }
                }
            }
        }
    }
}
