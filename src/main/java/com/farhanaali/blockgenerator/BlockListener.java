package com.farhanaali.blockgenerator;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

public class BlockListener implements Listener {

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Player player = event.getPlayer();
        Location loc = block.getLocation();

        if (!BlockGenerator.boundary.isSet()) return;
        Material material = BlockGenerator.currentMaterial;
        if (material == null) return;

        Location pos1 = BlockGenerator.boundary.getPos1();
        Location pos2 = BlockGenerator.boundary.getPos2();

        int xMin = Math.min(pos1.getBlockX(), pos2.getBlockX());
        int xMax = Math.max(pos1.getBlockX(), pos2.getBlockX());
        int yMin = Math.min(pos1.getBlockY(), pos2.getBlockY());
        int yMax = yMin + 5; // 6-block high
        int zMin = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        int zMax = Math.max(pos1.getBlockZ(), pos2.getBlockZ());

        if (loc.getBlockX() >= xMin && loc.getBlockX() <= xMax
                && loc.getBlockY() >= yMin && loc.getBlockY() <= yMax
                && loc.getBlockZ() >= zMin && loc.getBlockZ() <= zMax) {

            // Cancel default drops
            event.setDropItems(false);

            // Determine what to give the player
            ItemStack dropItem = getDropItem(material);

            // Give to player
            player.getInventory().addItem(dropItem);

            // Schedule regeneration after 3 minutes
            Bukkit.getScheduler().runTaskLater(BlockGenerator.getPlugin(BlockGenerator.class), () -> {
                block.setType(material);
            }, 20L * 60 * 3); // 3 minutes delay
        }
    }

    private ItemStack getDropItem(Material material) {
        switch (material) {
            case IRON_ORE:
                return new ItemStack(Material.IRON_INGOT, 1);
            case GOLD_ORE:
                return new ItemStack(Material.GOLD_INGOT, 1);
            case COPPER_ORE:
                return new ItemStack(Material.COPPER_INGOT, 1);
            case ANCIENT_DEBRIS:
                return new ItemStack(Material.NETHERITE_SCRAP, 1);
            // add more ores if needed
            default:
                return new ItemStack(material, 1);
        }
    }
}
