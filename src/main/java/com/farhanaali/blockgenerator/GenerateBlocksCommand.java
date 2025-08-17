package com.farhanaali.blockgenerator;

import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;

public class GenerateBlocksCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can generate blocks!");
            return true;
        }

        Player player = (Player) sender;

        if (args.length != 2) {
            player.sendMessage("Usage: /generateblocks <boundaryName> <blockName>");
            return true;
        }

        String boundaryName = args[0];
        String blockName = args[1];

        if (!BlockGenerator.boundary.hasBoundary(boundaryName)) {
            player.sendMessage("Boundary '" + boundaryName + "' does not exist!");
            return true;
        }

        Material material = Material.getMaterial(blockName.toUpperCase());
        if (material == null) {
            player.sendMessage("Invalid block name!");
            return true;
        }

        // Set current material for regeneration
        BlockGenerator.currentMaterial = material;

        // Get named boundary
        Location[] locs = BlockGenerator.boundary.getNamedBoundary(boundaryName);
        Location pos1 = locs[0];
        Location pos2 = locs[1];

        int xMin = Math.min(pos1.getBlockX(), pos2.getBlockX());
        int xMax = Math.max(pos1.getBlockX(), pos2.getBlockX());
        int zMin = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        int zMax = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        int baseY = Math.min(pos1.getBlockY(), pos2.getBlockY());  // start from lower Y

        // Generate blocks inside the boundary (6 blocks high)
        for (int x = xMin; x <= xMax; x++) {
            for (int z = zMin; z <= zMax; z++) {
                for (int y = 0; y < 6; y++) {
                    Block block = pos1.getWorld().getBlockAt(x, baseY + y, z);
                    block.setType(material);
                }
            }
        }

        player.sendMessage("Filled boundary '" + boundaryName + "' with 6-block high columns of " + material.name() + "!");
        return true;
    }
}
