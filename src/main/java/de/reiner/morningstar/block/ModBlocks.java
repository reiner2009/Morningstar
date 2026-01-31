package de.reiner.morningstar.block;

import de.reiner.morningstar.Morningstar;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import java.util.function.Function;

public class ModBlocks {
    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem) {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.setId(blockKey));
        if (shouldRegisterItem) {
            ResourceKey<Item> itemKey = keyOfItem(name);
            BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Morningstar.MOD_ID, name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Morningstar.MOD_ID, name));
    }

    public static void initialize() {
        Morningstar.LOGGER.info("Initialized Blocks for Morningstar");
    }

    public static final Block NETHERITE_CHAIN = register(
            "netherite_chain",
            ChainBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.CHAIN).strength(6.0f, 9.0f).requiresCorrectToolForDrops(),
            true
    );
    public static final Block NETHERITE_FENCE=register(
            "netherite_fence",
            FenceBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(8.0f, 11.0f).requiresCorrectToolForDrops(),
            true
    );
    public static final Block NETHERITE_LANTERN=register(
            "netherite_lantern",
            LanternBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.LANTERN).strength(6.0f, 9.0f).requiresCorrectToolForDrops().lightLevel((blockState)->15),
            true
    );
    public static final Block NETHERITE_FENCE_GATE = register(
            "netherite_fence_gate",
            props -> new FenceGateBlock(ModWoodType.NETHERITE, props),
            BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(8.0f, 11.0f).requiresCorrectToolForDrops(),
            true
    );
    public static final Block NETHERITE_BARS=register(
            "netherite_bars",
            IronBarsBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(8.0f, 11.0f).requiresCorrectToolForDrops(),
            true
    );
    public static final Block NETHERITE_BRICKS=register(
            "netherite_bricks",
            Block::new,
            BlockBehaviour.Properties.of().sound(SoundType.NETHER_BRICKS).strength(50.0f, 1200.0f).requiresCorrectToolForDrops(),
            true
    );
}