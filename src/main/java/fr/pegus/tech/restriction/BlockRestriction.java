package fr.pegus.tech.restriction;

import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockRestriction extends Restriction{

    private Material block;

    public BlockRestriction(Material block){
        this.block = block;
    }

    @Override
    public void onEvent(Event event) {
        
        if(!(event instanceof BlockBreakEvent)){
            throw new IllegalArgumentException("Event must be BlockBreakEvent");
        }

        BlockBreakEvent bEvent = (BlockBreakEvent) event;
        if(bEvent.getBlock().getType() == this.block){
            bEvent.setCancelled(true);
        }
    }
}
