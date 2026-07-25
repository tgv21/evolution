package fr.pegus.commands.research;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import fr.pegus.tech.TechManager;

public class ResearchCommand implements CommandExecutor{

    private final TechManager techManager;

    public ResearchCommand(TechManager techManager){
        this.techManager = techManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        
        if(!(sender instanceof Player)){
            sender.sendMessage("This command is only available for players");
            return false;
        }
        
        this.techManager.openResearchGui((Player) sender);
        return false;
    }
}
