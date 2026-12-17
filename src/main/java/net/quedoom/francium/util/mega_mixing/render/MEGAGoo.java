package net.quedoom.francium.util.mega_mixing.render;

import net.minecraft.resources.Identifier;

public record MEGAGoo(Identifier texture) {
    public static final MEGAGoo EMPTY = new MEGAGoo(null);
}
