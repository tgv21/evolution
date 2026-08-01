package fr.pegus.listeners;

import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.services.GetPlayer;
import fr.pegus.database.player.services.ManagePlayer;
import fr.pegus.utils.PlayerUtils;
import net.kyori.adventure.text.Component;

public class DeathListener implements Listener{
    
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event){

        event.deathMessage(null);

        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        Player killer = event.getEntity().getKiller();

        if(killer != null){
            try{
                ManagePlayer.killPlayer(uuid);
            } catch (DatabaseException e){
                player.sendMessage(e.getMessage());
            }
        }else{
            try{
                ManagePlayer.decrementLifeCount(uuid);
            } catch (DatabaseException e){
                player.sendMessage(e.getMessage());
            }
        }

        int lifeCount = GetPlayer.getFromUuid(uuid).getLifeCount();
        if(lifeCount <= 0){
            PlayerUtils.drop(player);
            try{
                PlayerEntity entity = GetPlayer.getFromUuid(uuid);
                ManagePlayer.deletePlayer(entity);
                player.kick(Component.text("You are dead ! Thanks for your participation !"));
            }catch (DatabaseException e){
                player.sendMessage(e.getMessage());
            }
        }else{
            player.sendMessage(Component.text("You got killed ! Lifes remaining: " + lifeCount));
        }
    }
}
