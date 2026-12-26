package net.quedoom.francium.util.mega_mixing;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.quedoom.francium.Francium;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import net.quedoom.quet.init.ModRegistrator;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MEGATooltips {
    private static final float oneGoo = 1f / 26f;

    public static <T extends Comparable<? super T>> Map<T, Integer> sortAndOrder(List<T> list) {
        Map<T, Integer> counted = list.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        TreeMap::new,
                        Collectors.summingInt(_ -> 1)
                ));
        return counted.entrySet().stream()
                .sorted(Map.Entry.<T, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (t, i) -> i,
                        LinkedHashMap::new
                ));

    }

    public static void acceptAdditives(Map<MEGAAdditiveType, Integer> map, Consumer<Component> builder) {
        map.forEach((additiveType, integer) -> {
             Component component = Component.translatableWithFallback(
                    Francium.translationString("tooltip", "mega_bottle", "additives", additiveType.getSerializedName()),
                    QTTranslationBuilder.snakeToTitleCase(QTTranslationBuilder.getLastPartOfPath(additiveType.getSerializedName())) + " x%s".formatted(integer), integer);
             builder.accept(component);
        });
    }

    public static void acceptGoo(Map<String, Integer> map, Consumer<Component> builder) {
        map.forEach((s, integer) -> {
            Identifier id = Identifier.parse(s);
            ModRegistrator registrator = new ModRegistrator(id.getNamespace());
            Component component = Component.translatableWithFallback(
                    registrator.translationString("tooltip", "mega_bottle", "sustenance", id.getPath()),
                    QTTranslationBuilder.snakeToTitleCase(QTTranslationBuilder.getLastPartOfPath(id.getPath())) + " x%s (%s%%)".formatted(integer, ((int) (oneGoo * integer * 100))), integer, ((int) (oneGoo * integer * 100)));
            builder.accept(component);
        });
    }
}