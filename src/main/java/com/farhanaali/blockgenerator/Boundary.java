package com.farhanaali.blockgenerator;

import org.bukkit.Location;
import java.util.HashMap;
import java.util.Map;

public class Boundary {

    private Location pos1;
    private Location pos2;

    private final Map<String, Location[]> namedBoundaries = new HashMap<>();

    // Temporary points
    public void setPos1(Location loc) { this.pos1 = loc; }
    public void setPos2(Location loc) { this.pos2 = loc; }

    public Location getPos1() { return pos1; }
    public Location getPos2() { return pos2; }

    public boolean isSet() { return pos1 != null && pos2 != null; }

    // Named boundaries
    public void defineBoundary(String name) {
        if (isSet()) {
            namedBoundaries.put(name.toLowerCase(), new Location[]{pos1.clone(), pos2.clone()});
        }
    }

    public Location[] getNamedBoundary(String name) {
        return namedBoundaries.get(name.toLowerCase());
    }

    public boolean hasBoundary(String name) {
        return namedBoundaries.containsKey(name.toLowerCase());
    }
}
