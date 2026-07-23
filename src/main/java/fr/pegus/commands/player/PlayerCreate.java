package fr.pegus.commands.player;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.services.GetCivilisation;
import fr.pegus.database.player.services.ManagePlayer;
import fr.pegus.utils.PlayerUtils;

public class PlayerCreate {
    
    public static boolean create(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        if(args.length < 4){
            sender.sendMessage("Invalid usage: /player create [name] [discord id] [civilisation]");
            return false;
        }

        try{
            CivilisationEntity entity = GetCivilisation.getByName(args[3]);
            ManagePlayer.createPlayer(PlayerUtils.getUUIDFromUserName(args[1]).getUniqueId(), args[2], entity);
            sender.sendMessage("Player " + args[1] + " created with discord id " + args[2] + " in the civilisation " + entity.getName());
        }catch (DatabaseException e){
            sender.sendMessage(e.getMessage());
        }

        return false;
    }
}
