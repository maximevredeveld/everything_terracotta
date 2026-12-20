package com.maxzime.everything_terracotta.datgagen;

import com.maxzime.everything_terracotta.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.TERRACOTTA_STAIRS);
        add(ModBlocks.TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.TERRACOTTA_SLAB));
        dropSelf(ModBlocks.TERRACOTTA_WALL);
        dropSelf(ModBlocks.TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.BROWN_TERRACOTTA_STAIRS);
        add(ModBlocks.BROWN_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.BROWN_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.BROWN_TERRACOTTA_WALL);
        dropSelf(ModBlocks.BROWN_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.BROWN_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.RED_TERRACOTTA_STAIRS);
        add(ModBlocks.RED_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.RED_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.RED_TERRACOTTA_WALL);
        dropSelf(ModBlocks.RED_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.RED_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.ORANGE_TERRACOTTA_STAIRS);
        add(ModBlocks.ORANGE_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.ORANGE_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.ORANGE_TERRACOTTA_WALL);
        dropSelf(ModBlocks.ORANGE_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.ORANGE_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.YELLOW_TERRACOTTA_STAIRS);
        add(ModBlocks.YELLOW_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.YELLOW_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.YELLOW_TERRACOTTA_WALL);
        dropSelf(ModBlocks.YELLOW_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.YELLOW_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.LIME_TERRACOTTA_STAIRS);
        add(ModBlocks.LIME_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.LIME_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.LIME_TERRACOTTA_WALL);
        dropSelf(ModBlocks.LIME_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.LIME_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.GREEN_TERRACOTTA_STAIRS);
        add(ModBlocks.GREEN_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.GREEN_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.GREEN_TERRACOTTA_WALL);
        dropSelf(ModBlocks.GREEN_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.GREEN_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.CYAN_TERRACOTTA_STAIRS);
        add(ModBlocks.CYAN_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.CYAN_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.CYAN_TERRACOTTA_WALL);
        dropSelf(ModBlocks.CYAN_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.CYAN_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS);
        add(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);
        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.BLUE_TERRACOTTA_STAIRS);
        add(ModBlocks.BLUE_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.BLUE_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.BLUE_TERRACOTTA_WALL);
        dropSelf(ModBlocks.BLUE_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.BLUE_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.PURPLE_TERRACOTTA_STAIRS);
        add(ModBlocks.PURPLE_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.PURPLE_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.PURPLE_TERRACOTTA_WALL);
        dropSelf(ModBlocks.PURPLE_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.PURPLE_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_STAIRS);
        add(ModBlocks.MAGENTA_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.MAGENTA_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_WALL);
        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.PINK_TERRACOTTA_STAIRS);
        add(ModBlocks.PINK_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.PINK_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.PINK_TERRACOTTA_WALL);
        dropSelf(ModBlocks.PINK_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.PINK_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.WHITE_TERRACOTTA_STAIRS);
        add(ModBlocks.WHITE_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.WHITE_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.WHITE_TERRACOTTA_WALL);
        dropSelf(ModBlocks.WHITE_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.WHITE_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS);
        add(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);
        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.GRAY_TERRACOTTA_STAIRS);
        add(ModBlocks.GRAY_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.GRAY_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.GRAY_TERRACOTTA_WALL);
        dropSelf(ModBlocks.GRAY_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.GRAY_TERRACOTTA_PRESSURE_PLATE);

        dropSelf(ModBlocks.BLACK_TERRACOTTA_STAIRS);
        add(ModBlocks.BLACK_TERRACOTTA_SLAB, createSlabItemTable(ModBlocks.BLACK_TERRACOTTA_SLAB));
        dropSelf(ModBlocks.BLACK_TERRACOTTA_WALL);
        dropSelf(ModBlocks.BLACK_TERRACOTTA_BUTTON);
        dropSelf(ModBlocks.BLACK_TERRACOTTA_PRESSURE_PLATE);

    }
}
