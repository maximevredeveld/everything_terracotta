package com.maxzime.everything_terracotta.item;

import com.maxzime.everything_terracotta.EverythingTerracotta;
import com.maxzime.everything_terracotta.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

public class ModCreativeModeTab {

    public static final CreativeModeTab TERRACOTTA_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(EverythingTerracotta.MOD_ID, "terracotta_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.TERRACOTTA_STAIRS))
                    .title(Component.translatable("creativetab.everything_terracotta.terracotta_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(Blocks.TERRACOTTA);
                        output.accept(ModBlocks.TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.TERRACOTTA_SLAB);
                        output.accept(ModBlocks.TERRACOTTA_WALL);
                        output.accept(ModBlocks.TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.BROWN_TERRACOTTA);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_WALL);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.RED_TERRACOTTA);
                        output.accept(ModBlocks.RED_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.RED_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.RED_TERRACOTTA_WALL);
                        output.accept(ModBlocks.RED_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.RED_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.ORANGE_TERRACOTTA);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_WALL);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.YELLOW_TERRACOTTA);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_WALL);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.LIME_TERRACOTTA);
                        output.accept(ModBlocks.LIME_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIME_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIME_TERRACOTTA_WALL);
                        output.accept(ModBlocks.LIME_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.LIME_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.GREEN_TERRACOTTA);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_WALL);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.CYAN_TERRACOTTA);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_WALL);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.LIGHT_BLUE_TERRACOTTA);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.BLUE_TERRACOTTA);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_WALL);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.PURPLE_TERRACOTTA);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_WALL);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.MAGENTA_TERRACOTTA);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_WALL);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.PINK_TERRACOTTA);
                        output.accept(ModBlocks.PINK_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.PINK_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.PINK_TERRACOTTA_WALL);
                        output.accept(ModBlocks.PINK_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.PINK_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.WHITE_TERRACOTTA);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_WALL);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.LIGHT_GRAY_TERRACOTTA);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.GRAY_TERRACOTTA);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_WALL);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_PRESSURE_PLATE);

                        output.accept(Blocks.BLACK_TERRACOTTA);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_WALL);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_BUTTON);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_PRESSURE_PLATE);
                    }).build());

    public static void registerCreativeModeTabs() {
        EverythingTerracotta.LOGGER.info("Registering Creative Mode Tabs for " + EverythingTerracotta.MOD_ID);
    }
}

