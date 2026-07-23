package fr.pegus.commands.player;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class PlayerCommand implements CommandExecutor{

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        
        if(args.length == 0){
            sender.sendMessage("Invalid usage: /player {create/delete/list}");
            return false;
        }

        switch (args[0]) {

            case "create": return PlayerCreate.create(sender, cmd, label, args);
            case "list": return PlayerList.list(sender, cmd, label, args);
            case "delete": return PlayerDelete.delete(sender, cmd, label, args);

            default:
                sender.sendMessage("Invalid usage: /player {create/delete/list}");
                return false;
        }
    }
}
