package net.quedoom.francium.api.jade.provider;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.jade.FranciumJadePlugin;
import net.quedoom.francium.block.entity.StokedCampfireBlockEntity;
import org.jspecify.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.StreamServerDataProvider;

public class StokedCampfireDataProvider implements StreamServerDataProvider<BlockAccessor, Integer> {
    public static final StokedCampfireDataProvider INSTANCE = new StokedCampfireDataProvider();

    @Override
    public @Nullable Integer streamData(BlockAccessor blockAccessor) {
        return blockAccessor.<StokedCampfireBlockEntity>typedBlockEntity().getProgress();
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Integer> streamCodec() {
        return ByteBufCodecs.VAR_INT.cast();
    }

    @Override
    public Identifier getUid() {
        return FranciumJadePlugin.STOKED_CAMPFIRE;
    }
}
