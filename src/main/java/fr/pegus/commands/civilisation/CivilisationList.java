package fr.pegus.commands.civilisation;

import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.services.GetCivilisation;

public class CivilisationList {
    
    public static boolean list(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        List<CivilisationEntity> list;

        try{
            list = GetCivilisation.listCivilisations();
        } catch(DatabaseException e){
            sender.sendMessage(e.getMessage());
            return false;
        }

        sender.sendMessage("List of civilisations:");
        for(CivilisationEntity e : list){
            sender.sendMessage("- " + e.getName());
        }

        return false;
    }
}
