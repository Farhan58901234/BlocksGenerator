package com.farhanaali.blockgenerator;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class DefineBoundaryCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can define boundaries!");
            return true;
        }

        Player player = (Player) sender;

        if (!BlockGenerator.boundary.isSet()) {
            player.sendMessage("Please set both positions first using /setboundary 1 and /setboundary 2");
            return true;
        }

        if (args.length != 1) {
            player.sendMessage("Usage: /defineboundary <name>");
            return true;
        }

        String name = args[0];
        BlockGenerator.boundary.defineBoundary(name);
        player.sendMessage("Boundary '" + name + "' has been defined!");
        return true;
    }
}
