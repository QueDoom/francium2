package net.quedoom.francium.api.jade.provider;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.jade.FranciumJadePlugin;
import net.quedoom.francium.api.prickle.FranciumConfigManager;
import org.jspecify.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.Element;
import snownee.jade.api.ui.JadeUI;

import java.util.Optional;

public class StokedFireComponentProvider implements IBlockComponentProvider {
    public static final StokedFireComponentProvider INSTANCE = new StokedFireComponentProvider();

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        Optional<Integer> burnTime = StokedFireDataProvider.INSTANCE.decodeFromData(blockAccessor);
        burnTime.ifPresent(integer ->
                iTooltip.add(Component.translatable(Francium.translationString("jade", "tooltip", "stoked_block", "burnTimeLeft"), FranciumConfigManager.CONFIG.stoked_fire_time + 1 - integer)));
    }

    @Override
    public Identifier getUid() {
        return FranciumJadePlugin.STOKED_FIRE;
    }
}
