package fr.pegus.commands.player;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.services.GetPlayer;
import fr.pegus.database.player.services.ManagePlayer;
import fr.pegus.utils.PlayerUtils;

public class PlayerDelete {
    
    public static boolean delete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        if(args.length < 2){
            sender.sendMessage("Invalid usage: /player delete [name]");
            return false;
        }

        try{
            PlayerEntity playerEntity = GetPlayer.getFromUuid(PlayerUtils.getUUIDFromUserName(args[1]).getUniqueId());
            ManagePlayer.deletePlayer(playerEntity);
            sender.sendMessage("Player " + playerEntity.getUuid() + " deleted");
        } catch(DatabaseException e){
            sender.sendMessage(e.getMessage());
        }

        return false;
    }
}
