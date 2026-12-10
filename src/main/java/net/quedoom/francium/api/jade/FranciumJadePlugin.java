package net.quedoom.francium.api.jade;

import net.minecraft.resources.Identifier;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.jade.provider.StokedCampfireComponentProvider;
import net.quedoom.francium.api.jade.provider.StokedCampfireDataProvider;
import net.quedoom.francium.api.jade.provider.StokedFireComponentProvider;
import net.quedoom.francium.api.jade.provider.StokedFireDataProvider;
import net.quedoom.francium.block.StokedCampfireBlock;
import net.quedoom.francium.block.StokedFireBlock;
import net.quedoom.francium.block.entity.StokedCampfireBlockEntity;
import net.quedoom.francium.block.entity.StokedFireEntity;
import org.jspecify.annotations.NonNull;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;

public class FranciumJadePlugin implements IWailaPlugin {
    public static final Identifier STOKED_CAMPFIRE = Francium.of("stoked_campfire_plugin");
    public static final Identifier STOKED_FIRE = Francium.of("stoked_fire_plugin");

    @Override
    public void register(@NonNull IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(StokedCampfireDataProvider.INSTANCE, StokedCampfireBlockEntity.class);
        registration.registerBlockDataProvider(StokedFireDataProvider.INSTANCE, StokedFireEntity.class);
    }

    @Override
    public void registerClient(@NonNull IWailaClientRegistration registration) {
        registration.registerBlockComponent(StokedCampfireComponentProvider.INSTANCE, StokedCampfireBlock.class);
        registration.registerBlockIcon(StokedCampfireComponentProvider.INSTANCE, StokedCampfireBlock.class);
        registration.registerBlockComponent(StokedFireComponentProvider.INSTANCE, StokedFireBlock.class);
    }
}
