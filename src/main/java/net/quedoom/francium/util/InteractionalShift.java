package net.quedoom.francium.util;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class InteractionalShift {
    private static final Map<ResourceKey<Level>, Long2LongOpenHashMap> MAPS = new ConcurrentHashMap<>();

    public static BlockPos resolve(Level level, BlockPos pos) {
        Long2LongOpenHashMap map = MAPS.get(level.dimension());
        if (map == null || map.isEmpty()) return pos;            // fast path
        long key = pos.asLong();
        return map.containsKey(key) ? BlockPos.of(map.get(key)) : pos;
    }
}
