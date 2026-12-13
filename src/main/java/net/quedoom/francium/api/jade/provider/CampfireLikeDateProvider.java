package net.quedoom.francium.api.jade.provider;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.quedoom.francium.api.jade.FranciumJadePlugin;
import net.quedoom.francium.block.entity.CampfireLikeBlockEntity;
import org.jspecify.annotations.Nullable;
import snownee.jade.addon.vanilla.CampfireProvider;
import snownee.jade.api.Accessor;
import snownee.jade.api.theme.IThemeHelper;
import snownee.jade.api.view.*;

import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

public class CampfireLikeDateProvider implements IServerExtensionProvider<ItemStack>, IClientExtensionProvider<ItemStack, ItemView> {
    public static final CampfireLikeDateProvider INSTANCE = new CampfireLikeDateProvider();
    private static final MapCodec<Integer> COOKING_TIME_CODEC = Codec.INT.fieldOf("jade:cooking");

    public List<ClientViewGroup<ItemView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<ItemStack>> groups) {
        return ClientViewGroup.map(groups, (stack) -> {
            CustomData customData = (CustomData)stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            if (customData.isEmpty()) {
                return null;
            } else {
                Optional<Integer> result = customData.tag.read(COOKING_TIME_CODEC);
                if (result.isEmpty()) {
                    return null;
                } else {
                    String text = IThemeHelper.get().seconds((Integer)result.get(), accessor.tickRate()).getString();
                    return (new ItemView(stack)).amountText(text);
                }
            }
        }, (BiConsumer)null);
    }

    public @Nullable List<ViewGroup<ItemStack>> getGroups(Accessor<?> accessor) {
        List<ItemStack> list = (List<ItemStack>)accessor.getTarget();
        if (list instanceof CampfireLikeBlockEntity campfire) {
            list = Lists.newArrayList();

            for(int i = 0; i < campfire.cookingTime.length; ++i) {
                ItemStack stack = (ItemStack)campfire.getItems().get(i);
                if (!stack.isEmpty()) {
                    stack = stack.copy();
                    int time = campfire.cookingTime[i] - campfire.cookingProgress[i];
                    CustomData customData = ((CustomData)stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)).update((tag) -> tag.putInt("jade:cooking", time));
                    stack.set(DataComponents.CUSTOM_DATA, customData);
                    list.add(stack);
                }
            }

            return List.of(new ViewGroup(list));
        } else {
            return null;
        }
    }

    @Override
    public Identifier getUid() {
        return FranciumJadePlugin.CAMPFIRE_LIKE;
    }
}
