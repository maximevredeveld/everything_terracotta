package com.maxzime.everything_terracotta.datgagen;

import com.maxzime.everything_terracotta.block.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        var terracotta = blockModelGenerators.family(Blocks.TERRACOTTA);
        terracotta.stairs(ModBlocks.TERRACOTTA_STAIRS);
        terracotta.slab(ModBlocks.TERRACOTTA_SLAB);
        terracotta.wall(ModBlocks.TERRACOTTA_WALL);
        terracotta.button(ModBlocks.TERRACOTTA_BUTTON);
        terracotta.pressurePlate(ModBlocks.TERRACOTTA_PRESSURE_PLATE);

        var brownTerracotta = blockModelGenerators.family(Blocks.BROWN_TERRACOTTA);
        brownTerracotta.stairs(ModBlocks.BROWN_TERRACOTTA_STAIRS);
        brownTerracotta.slab(ModBlocks.BROWN_TERRACOTTA_SLAB);
        brownTerracotta.wall(ModBlocks.BROWN_TERRACOTTA_WALL);
        brownTerracotta.button(ModBlocks.BROWN_TERRACOTTA_BUTTON);
        brownTerracotta.pressurePlate(ModBlocks.BROWN_TERRACOTTA_PRESSURE_PLATE);

        var redTerracotta = blockModelGenerators.family(Blocks.RED_TERRACOTTA);
        redTerracotta.stairs(ModBlocks.RED_TERRACOTTA_STAIRS);
        redTerracotta.slab(ModBlocks.RED_TERRACOTTA_SLAB);
        redTerracotta.wall(ModBlocks.RED_TERRACOTTA_WALL);
        redTerracotta.button(ModBlocks.RED_TERRACOTTA_BUTTON);
        redTerracotta.pressurePlate(ModBlocks.RED_TERRACOTTA_PRESSURE_PLATE);

        var orangeTerracotta = blockModelGenerators.family(Blocks.ORANGE_TERRACOTTA);
        orangeTerracotta.stairs(ModBlocks.ORANGE_TERRACOTTA_STAIRS);
        orangeTerracotta.slab(ModBlocks.ORANGE_TERRACOTTA_SLAB);
        orangeTerracotta.wall(ModBlocks.ORANGE_TERRACOTTA_WALL);
        orangeTerracotta.button(ModBlocks.ORANGE_TERRACOTTA_BUTTON);
        orangeTerracotta.pressurePlate(ModBlocks.ORANGE_TERRACOTTA_PRESSURE_PLATE);

        var yellowTerracotta = blockModelGenerators.family(Blocks.YELLOW_TERRACOTTA);
        yellowTerracotta.stairs(ModBlocks.YELLOW_TERRACOTTA_STAIRS);
        yellowTerracotta.slab(ModBlocks.YELLOW_TERRACOTTA_SLAB);
        yellowTerracotta.wall(ModBlocks.YELLOW_TERRACOTTA_WALL);
        yellowTerracotta.button(ModBlocks.YELLOW_TERRACOTTA_BUTTON);
        yellowTerracotta.pressurePlate(ModBlocks.YELLOW_TERRACOTTA_PRESSURE_PLATE);

        var limeTerracotta = blockModelGenerators.family(Blocks.LIME_TERRACOTTA);
        limeTerracotta.stairs(ModBlocks.LIME_TERRACOTTA_STAIRS);
        limeTerracotta.slab(ModBlocks.LIME_TERRACOTTA_SLAB);
        limeTerracotta.wall(ModBlocks.LIME_TERRACOTTA_WALL);
        limeTerracotta.button(ModBlocks.LIME_TERRACOTTA_BUTTON);
        limeTerracotta.pressurePlate(ModBlocks.LIME_TERRACOTTA_PRESSURE_PLATE);

        var greenTerracotta = blockModelGenerators.family(Blocks.GREEN_TERRACOTTA);
        greenTerracotta.stairs(ModBlocks.GREEN_TERRACOTTA_STAIRS);
        greenTerracotta.slab(ModBlocks.GREEN_TERRACOTTA_SLAB);
        greenTerracotta.wall(ModBlocks.GREEN_TERRACOTTA_WALL);
        greenTerracotta.button(ModBlocks.GREEN_TERRACOTTA_BUTTON);
        greenTerracotta.pressurePlate(ModBlocks.GREEN_TERRACOTTA_PRESSURE_PLATE);

        var cyanTerracotta = blockModelGenerators.family(Blocks.CYAN_TERRACOTTA);
        cyanTerracotta.stairs(ModBlocks.CYAN_TERRACOTTA_STAIRS);
        cyanTerracotta.slab(ModBlocks.CYAN_TERRACOTTA_SLAB);
        cyanTerracotta.wall(ModBlocks.CYAN_TERRACOTTA_WALL);
        cyanTerracotta.button(ModBlocks.CYAN_TERRACOTTA_BUTTON);
        cyanTerracotta.pressurePlate(ModBlocks.CYAN_TERRACOTTA_PRESSURE_PLATE);

        var lightBlueTerracotta = blockModelGenerators.family(Blocks.LIGHT_BLUE_TERRACOTTA);
        lightBlueTerracotta.stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS);
        lightBlueTerracotta.slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB);
        lightBlueTerracotta.wall(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);
        lightBlueTerracotta.button(ModBlocks.LIGHT_BLUE_TERRACOTTA_BUTTON);
        lightBlueTerracotta.pressurePlate(ModBlocks.LIGHT_BLUE_TERRACOTTA_PRESSURE_PLATE);

        var blueTerracotta = blockModelGenerators.family(Blocks.BLUE_TERRACOTTA);
        blueTerracotta.stairs(ModBlocks.BLUE_TERRACOTTA_STAIRS);
        blueTerracotta.slab(ModBlocks.BLUE_TERRACOTTA_SLAB);
        blueTerracotta.wall(ModBlocks.BLUE_TERRACOTTA_WALL);
        blueTerracotta.button(ModBlocks.BLUE_TERRACOTTA_BUTTON);
        blueTerracotta.pressurePlate(ModBlocks.BLUE_TERRACOTTA_PRESSURE_PLATE);

        var purpleTerracotta = blockModelGenerators.family(Blocks.PURPLE_TERRACOTTA);
        purpleTerracotta.stairs(ModBlocks.PURPLE_TERRACOTTA_STAIRS);
        purpleTerracotta.slab(ModBlocks.PURPLE_TERRACOTTA_SLAB);
        purpleTerracotta.wall(ModBlocks.PURPLE_TERRACOTTA_WALL);
        purpleTerracotta.button(ModBlocks.PURPLE_TERRACOTTA_BUTTON);
        purpleTerracotta.pressurePlate(ModBlocks.PURPLE_TERRACOTTA_PRESSURE_PLATE);

        var magentaTerracotta = blockModelGenerators.family(Blocks.MAGENTA_TERRACOTTA);
        magentaTerracotta.stairs(ModBlocks.MAGENTA_TERRACOTTA_STAIRS);
        magentaTerracotta.slab(ModBlocks.MAGENTA_TERRACOTTA_SLAB);
        magentaTerracotta.wall(ModBlocks.MAGENTA_TERRACOTTA_WALL);
        magentaTerracotta.button(ModBlocks.MAGENTA_TERRACOTTA_BUTTON);
        magentaTerracotta.pressurePlate(ModBlocks.MAGENTA_TERRACOTTA_PRESSURE_PLATE);

        var pinkTerracotta = blockModelGenerators.family(Blocks.PINK_TERRACOTTA);
        pinkTerracotta.stairs(ModBlocks.PINK_TERRACOTTA_STAIRS);
        pinkTerracotta.slab(ModBlocks.PINK_TERRACOTTA_SLAB);
        pinkTerracotta.wall(ModBlocks.PINK_TERRACOTTA_WALL);
        pinkTerracotta.button(ModBlocks.PINK_TERRACOTTA_BUTTON);
        pinkTerracotta.pressurePlate(ModBlocks.PINK_TERRACOTTA_PRESSURE_PLATE);

        var whiteTerracotta = blockModelGenerators.family(Blocks.WHITE_TERRACOTTA);
        whiteTerracotta.stairs(ModBlocks.WHITE_TERRACOTTA_STAIRS);
        whiteTerracotta.slab(ModBlocks.WHITE_TERRACOTTA_SLAB);
        whiteTerracotta.wall(ModBlocks.WHITE_TERRACOTTA_WALL);
        whiteTerracotta.button(ModBlocks.WHITE_TERRACOTTA_BUTTON);
        whiteTerracotta.pressurePlate(ModBlocks.WHITE_TERRACOTTA_PRESSURE_PLATE);

        var lightGrayTerracotta = blockModelGenerators.family(Blocks.LIGHT_GRAY_TERRACOTTA);
        lightGrayTerracotta.stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS);
        lightGrayTerracotta.slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB);
        lightGrayTerracotta.wall(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);
        lightGrayTerracotta.button(ModBlocks.LIGHT_GRAY_TERRACOTTA_BUTTON);
        lightGrayTerracotta.pressurePlate(ModBlocks.LIGHT_GRAY_TERRACOTTA_PRESSURE_PLATE);

        var darkGrayTerracotta = blockModelGenerators.family(Blocks.GRAY_TERRACOTTA);
        darkGrayTerracotta.stairs(ModBlocks.GRAY_TERRACOTTA_STAIRS);
        darkGrayTerracotta.slab(ModBlocks.GRAY_TERRACOTTA_SLAB);
        darkGrayTerracotta.wall(ModBlocks.GRAY_TERRACOTTA_WALL);
        darkGrayTerracotta.button(ModBlocks.GRAY_TERRACOTTA_BUTTON);
        darkGrayTerracotta.pressurePlate(ModBlocks.GRAY_TERRACOTTA_PRESSURE_PLATE);

        var blackTerracotta = blockModelGenerators.family(Blocks.BLACK_TERRACOTTA);
        blackTerracotta.stairs(ModBlocks.BLACK_TERRACOTTA_STAIRS);
        blackTerracotta.slab(ModBlocks.BLACK_TERRACOTTA_SLAB);
        blackTerracotta.wall(ModBlocks.BLACK_TERRACOTTA_WALL);
        blackTerracotta.button(ModBlocks.BLACK_TERRACOTTA_BUTTON);
        blackTerracotta.pressurePlate(ModBlocks.BLACK_TERRACOTTA_PRESSURE_PLATE);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }


}