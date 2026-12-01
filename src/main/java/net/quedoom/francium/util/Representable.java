package net.quedoom.francium.util;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Representable<T> {
    @NotNull T getItem();
}
