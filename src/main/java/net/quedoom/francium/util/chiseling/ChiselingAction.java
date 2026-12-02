package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;

import java.awt.*;

public interface ChiselingAction {
    Codec<ChiselingAction> CODEC = ChiselingActionType.CODEC.dispatch(
            "type",
            ChiselingAction::type,
            ChiselingActionType::codec
    );

    ChiselingActionType type();

    ChiselingActionResult execute(ChiselingContext ctx);

    Component description();
}