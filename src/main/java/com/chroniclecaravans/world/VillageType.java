package com.chroniclecaravans.world;

import java.util.Locale;

/** What a stop is known for. Caravans bring and want different goods depending on it. */
public enum VillageType {
    FARM, HUNT, MINE, MILITARY, MERCHANT, HARBOR;

    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static VillageType byKey(String s) {
        if (s == null) return null;
        for (VillageType t : values()) if (t.key().equals(s.toLowerCase(Locale.ROOT))) return t;
        return null;
    }

    /** Land types a stop away from the coast is given by its position. */
    public static VillageType fromPos(net.minecraft.core.BlockPos pos) {
        VillageType[] land = {FARM, HUNT, MINE, MILITARY, MERCHANT};
        long h = pos.asLong() * 0x9E3779B97F4A7C15L;
        return land[(int) ((h >>> 33) % land.length)];
    }
}
