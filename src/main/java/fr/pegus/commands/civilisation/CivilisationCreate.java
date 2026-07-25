package fr.pegus.commands.civilisation;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.services.ManageCivilisation;

public class CivilisationCreate {
    
    public static boolean create(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args){
        
        if(args.length < 2){
            sender.sendMessage("Invalid usage: /civilisation create [name]");
            return false;
        }

        try{

            ManageCivilisation.createCivilisation(args[1]);
            sender.sendMessage("Civilisation " + args[1] + " created");
        }catch (DatabaseException e){
            sender.sendMessage(e.getMessage());
        }

        return false;
    }
}
