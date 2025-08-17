package com.farhanaali.blockgenerator;

import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockGenerator extends JavaPlugin {

    public static Boundary boundary = new Boundary();
    public static Material currentMaterial; // store current material for regeneration

    @Override
    public void onEnable() {
        getLogger().info("BlockGenerator has been enabled!");
        this.getCommand("setboundary").setExecutor(new SetBoundaryCommand());
        this.getCommand("generateblocks").setExecutor(new GenerateBlocksCommand());
        this.getCommand("defineboundary").setExecutor(new DefineBoundaryCommand());

        // Register one global block listener
        getServer().getPluginManager().registerEvents(new BlockListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("BlockGenerator has been disabled!");
    }
}
