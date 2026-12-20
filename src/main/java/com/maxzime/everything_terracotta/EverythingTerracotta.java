package com.maxzime.everything_terracotta;

import com.maxzime.everything_terracotta.block.ModBlocks;
import com.maxzime.everything_terracotta.item.ModCreativeModeTab;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EverythingTerracotta implements ModInitializer {
	public static final String MOD_ID = "everything_terracotta";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTab.registerCreativeModeTabs();

		ModBlocks.registerModBlocks();

	}

}