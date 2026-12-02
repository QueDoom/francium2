package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import net.minecraft.network.chat.Component;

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
