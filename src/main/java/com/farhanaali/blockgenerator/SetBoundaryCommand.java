package com.farhanaali.blockgenerator;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Location;

public class SetBoundaryCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can set boundaries!");
            return true;
        }

        Player player = (Player) sender;
        if (args.length != 1) {
            player.sendMessage("Usage: /setboundary <1|2>");
            return true;
        }

        int point;
        try {
            point = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            player.sendMessage("Please enter 1 or 2.");
            return true;
        }

        Location loc = player.getLocation();
        if (point == 1) {
            BlockGenerator.boundary.setPos1(loc);
            player.sendMessage("Position 1 set at " + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
        } else if (point == 2) {
            BlockGenerator.boundary.setPos2(loc);
            player.sendMessage("Position 2 set at " + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
        } else {
            player.sendMessage("Please enter 1 or 2.");
        }

        return true;
    }
}
