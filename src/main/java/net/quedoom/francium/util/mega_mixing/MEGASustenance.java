package net.quedoom.francium.util.mega_mixing;

import net.minecraft.core.NonNullList;
import net.quedoom.francium.util.mega_mixing.render.MEGAGoo;

import java.util.Objects;

public class MEGASustenance {
    private static final int MIDDLE = 13;

    private final NonNullList<MEGAGoo> sustenance = NonNullList.withSize(27, MEGAGoo.EMPTY);

    public MEGASustenance() {}

    public MEGASustenance(MEGAGoo... goos) {
        if (goos.length != 26) throw new IllegalArgumentException("Expected 26 goos, got " + goos.length);

        for (int i = 0; i < 26; i++) {
            sustenance.set(i < MIDDLE ? i : i + 1, goos[i]);
        }
    }

    public MEGAGoo get(int x, int y, int z) {
        return sustenance.get(index(x, y, z));
    }

    public MEGASustenance set(MEGAGoo goo, int x, int y, int z) {
        sustenance.set(index(x, y, z), goo);
        return this;
    }

    private static int index(int x, int y, int z) {
        Objects.checkIndex(x, 3);
        Objects.checkIndex(y, 3);
        Objects.checkIndex(z, 3);
        int index = y * 9 + z * 3 + x;
        if (index == MIDDLE) throw new IllegalArgumentException("There is no sustenance in the middle.");
        return index;
    }
}