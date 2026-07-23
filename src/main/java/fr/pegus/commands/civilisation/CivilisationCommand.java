package fr.pegus.commands.civilisation;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CivilisationCommand implements CommandExecutor{

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {

        if(args.length == 0){
            sender.sendMessage("Invalid usage: /civilisation {create/delete/list}");
            return false;
        }

        switch (args[0]) {

            case "create": return CivilisationCreate.create(sender, cmd, label, args);
            case "list": return CivilisationList.list(sender, cmd, label, args);
            case "delete": return CivilisationDelete.delete(sender, cmd, label, args);

            default:
                sender.sendMessage("Invalid usage: /civilisation {create/delete/list}");
                return false;
        }
    }
}
