package fr.pegus.commands.civilisation;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.services.GetCivilisation;
import fr.pegus.database.civilisation.services.ManageCivilisation;

public class CivilisationDelete {

    public static boolean delete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        if(args.length < 2){
            sender.sendMessage("Invalid usage: /civilisation delete [name]");
            return false;
        }

        CivilisationEntity entity;
        try{
            entity = GetCivilisation.getByName(args[1]);
            ManageCivilisation.deleteCivilisation(entity);
            sender.sendMessage("Civilisation " + args[1] + " deleted");
        } catch (DatabaseException e){
            sender.sendMessage(e.getMessage());
        }

        return false;
    }
}
