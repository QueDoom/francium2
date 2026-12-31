package net.quedoom.francium;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.api.LoadedMods;
import net.quedoom.francium.api.prickle.FranciumConfigManager;
import net.quedoom.francium.init.*;
import net.quedoom.francium.util.mega_mixing.render.AdditionModels;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import net.quedoom.quet.misc.Packs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Francium implements ModInitializer {
	public static final String MOD_ID = "francium_2";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static final Packs packs = new Packs(MOD_ID);

	public static Identifier of(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Component translatable(String prefix, String suffix) {
		return Component.translatable(translationString(prefix, suffix));
	}
	public static Component translatable(String prefix, String suffix, String... suffixes) {
		return Component.translatable(translationString(prefix, suffix, suffixes));
	}

	public static String translationString(String prefix, String suffix) {
		return prefix + '.' + MOD_ID + '.' + suffix;
	}
	public static String translationString(String prefix, String suffix, String... suffixes) {
		StringBuilder builder = new StringBuilder(translationString(prefix, suffix));
		for (String string : suffixes) {
			builder.append(".").append(string);
		}
		return builder.toString();
	}

	@Override
	public void onInitialize() {
		LoadedMods.set();
		FranciumConfigManager.init();
		ModRegistries.init();

		if (!LoadedMods.MODMENU_BADGES) LOGGER.warn("You should get Modmenu Badges lib :), I'd quite like it!");

		QTTranslationBuilder.SHOULD_AUTO_TRANSLATE_BY_DEFAULT = true;
		ModAdvancementTriggers.init();

		ModComponents.register();
		ModItems.registerItem();
		ModCreativeModeTabs.registerTabs();

		ModBlocks.registerBlock();
		ModBlockStateModels.register();
		ModBlockEntities.registerBlockEntities();

		ModEntityTypes.registerEntityTypes();

		ModRecipeBooks.register();
		ModRecipeTypes.registerRecipeTypes();

		ModMenuTypes.registerMenus();

		ModWorldGeneration.generate();

		ModStats.registerStats();
		ModLootTables.registerLootTables();
		ModParticles.server();
		AdditionModels.register();

		FlammableBlockRegistry.getDefaultInstance().add(Blocks.CACTUS, 5, 5);

		packs.add("dataoverride", "assetsoverride", "tools", "armor");
	}
}
