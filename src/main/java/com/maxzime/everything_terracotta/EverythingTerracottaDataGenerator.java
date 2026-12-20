package com.maxzime.everything_terracotta;

import com.maxzime.everything_terracotta.datgagen.ModBlockLootTableProvider;
import com.maxzime.everything_terracotta.datgagen.ModBlockTagProvider;
import com.maxzime.everything_terracotta.datgagen.ModModelProvider;
import com.maxzime.everything_terracotta.datgagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class EverythingTerracottaDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModBlockTagProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
