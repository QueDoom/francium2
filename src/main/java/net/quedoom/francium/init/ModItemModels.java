package net.quedoom.francium.init;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class ModItemModels {
    public static ItemModel getModel(Identifier id) {
        return Minecraft.getInstance().getModelManager().getItemModel(id);
    }
    public static ItemModel getModel(String id) {
        return Minecraft.getInstance().getModelManager().getItemModel(Identifier.parse(id));
    }
}
