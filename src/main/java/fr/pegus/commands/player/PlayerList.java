package fr.pegus.commands.player;

import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.services.GetCivilisation;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.services.GetPlayer;

public class PlayerList {
    
    public static boolean list(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        List<PlayerEntity> list;

        try{
            list = GetPlayer.getAll();
        } catch(DatabaseException e){
            sender.sendMessage(e.getMessage());
            return false;
        }

        sender.sendMessage("List of players:");
        for(PlayerEntity e : list){
            CivilisationEntity entity;
            try{
                entity = GetCivilisation.getById(e.getCivilisationId());
            } catch(DatabaseException error){
                sender.sendMessage(error.getMessage());
                return false;
            }
            sender.sendMessage("- " + e.getUuid().toString() + " " + e.getDiscordId() + " " + entity.getName());
        }

        return false;
    }
}
