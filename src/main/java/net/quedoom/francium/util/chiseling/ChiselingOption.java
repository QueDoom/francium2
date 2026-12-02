package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;

import java.awt.*;

public interface ChiselingOption {
    Codec<ChiselingOption> CODEC = ChiselingOptionType.CODEC.dispatch(
            "type",
            ChiselingOption::type,
            ChiselingOptionType::codec
    );

    ChiselingOptionType type();

    boolean test(ChiselingContext ctx);

    Component description();
}
