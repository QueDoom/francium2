package net.quedoom.francium.util.mega_mixing;

import net.minecraft.core.NonNullList;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MEGASustenance {
    protected static final int MIDDLE = 13;

    protected final NonNullList<MEGAGoo> sustenance = NonNullList.withSize(27, MEGAGoo.EMPTY);
    protected final Map<MEGAAdditiveType, Integer> strength = new HashMap<>();

    public MEGASustenance() {
        for (MEGAAdditiveType type : MEGAAdditiveType.values()) {
            strength.put(type, 0);
        }
    }

    public MEGASustenance(MEGAGoo... goos) {
        this();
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

    public MEGASustenance setStrength(MEGAAdditiveType type, int value) {
        strength.replace(type, value);
        return this;
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public boolean hasGoo() {
        for (MEGAGoo goo : sustenance) if (goo.isPresent()) return true;
        return false;
    }
    public int gooCount() {
        if (!hasGoo()) return 0;
        int count = 0;
        for (MEGAGoo goo : sustenance) if (goo.isPresent()) count++;
        return count;
    }

    protected static int index(int x, int y, int z) {
        Objects.checkIndex(x, 3);
        Objects.checkIndex(y, 3);
        Objects.checkIndex(z, 3);
        int index = y * 9 + z * 3 + x;
        if (index == MIDDLE) throw new IllegalArgumentException("There is no sustenance in the middle.");
        return index;
    }

    public int strength(MEGAAdditiveType type) {
        if (!hasGoo()) return 0;
        return strength.get(type);
    }
}