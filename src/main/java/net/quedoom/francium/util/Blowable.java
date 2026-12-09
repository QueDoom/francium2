package net.quedoom.francium.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

@FunctionalInterface
public interface Blowable {
    void francium2$blow(Level level, BlockPos pos);
}
