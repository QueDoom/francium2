package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.resources.Identifier;
import net.quedoom.francium.init.ModItemModels;

public record MEGAAdditionItemModel(Identifier id) {
    public static final Codec<MEGAAdditionItemModel> CODEC =
            Identifier.CODEC.xmap(MEGAAdditionItemModel::new, MEGAAdditionItemModel::id);

    public ItemModel resolve() {
        return ModItemModels.getModel(id);
    }
}
