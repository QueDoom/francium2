package net.quedoom.francium.util;

import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class InteractionalShift {
    private static volatile Long2LongMap MAP = Long2LongMaps.EMPTY_MAP;

    public static boolean active() { return !MAP.isEmpty(); }
    public static long lookup(long key) { return MAP.getOrDefault(key, key); }

    public static synchronized void add(BlockPos fromPos, BlockPos toPos) {
        long from = fromPos.asLong();
        long to = toPos.asLong();
        Long2LongMap copy = new Long2LongOpenHashMap(MAP);
        copy.put(from, to);
        MAP = Long2LongMaps.unmodifiable(copy);
    }

    public static synchronized void add(long from, long to) {
        Long2LongMap copy = new Long2LongOpenHashMap(MAP);
        copy.put(from, to);
        MAP = Long2LongMaps.unmodifiable(copy);
    }

    public static synchronized void remove(BlockPos fromPos) {
        long from = fromPos.asLong();
        Long2LongMap copy = new Long2LongOpenHashMap(MAP);
        copy.remove(from);
        MAP = Long2LongMaps.unmodifiable(copy);
    }

    public static synchronized void remove(long from) {
        Long2LongMap copy = new Long2LongOpenHashMap(MAP);
        copy.remove(from);
        MAP = Long2LongMaps.unmodifiable(copy);
    }
}
