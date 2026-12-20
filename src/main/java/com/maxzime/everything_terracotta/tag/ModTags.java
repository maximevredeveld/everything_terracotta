package com.maxzime.everything_terracotta.tag;

import com.maxzime.everything_terracotta.EverythingTerracotta;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> DYEABLE_TERRACOTTA = createTag("dyeable_terracotta");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(EverythingTerracotta.MOD_ID, name));
        }
    }
}

