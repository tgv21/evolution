package fr.pegus.listeners;

import java.util.UUID;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.services.GetPlayer;
import fr.pegus.scoreboard.ScoreboardManager;
import net.kyori.adventure.text.Component;

public class ConnectionListener implements Listener{
    
    private final ScoreboardManager scoreboardManager;

    public ConnectionListener(ScoreboardManager scoreboardManager){
        this.scoreboardManager = scoreboardManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {

        UUID uuid = event.getPlayer().getUniqueId();
        PlayerEntity entity;
        try{
            entity = GetPlayer.getFromUuid(uuid);
        } catch (DatabaseException e){
            event.getPlayer().kick(Component.text("You are not registered"));
            return;
        }

        int civId = entity.getCivilisationId();
        this.scoreboardManager.refresh(civId);
        this.scoreboardManager.apply(event.getPlayer(), civId);
    }
}
