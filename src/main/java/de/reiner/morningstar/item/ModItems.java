package de.reiner.morningstar.item;

import de.reiner.morningstar.Morningstar;
import de.reiner.morningstar.block.ModBlocks;
import de.reiner.morningstar.sound.ModJukeboxSongs;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Function;

public class ModItems {

    public static <GenericItem extends Item> GenericItem register(String name, Function<Item.Properties, GenericItem> itemFactory, Item.Properties settings){
        ResourceKey<Item> itemKey=ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Morningstar.MOD_ID, name));
        GenericItem item=itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final Item WOOD_MORNING_STAR=register("wood_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.WOOD, 7.4f, 3.0f));
    public static final Item STONE_MORNING_STAR=register("stone_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.STONE, 7.5f, 2.9f));
    public static final Item GOLD_MORNING_STAR=register("gold_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.GOLD, 7.6f, 2.8f));
    public static final Item COPPPER_MORNING_STAR=register("copper_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.COPPER, 7.7f, 2.7f));
    public static final Item IRON_MORNING_STAR=register("iron_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.IRON, 7.8f, 2.6f));
    public static final Item DIAMOND_MORNING_STAR=register("diamond_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.DIAMOND, 7.9f, 2.5f));
    public static final Item NETHERITE_MORNING_STAR=register("netherite_morning_star", Item::new, new Item.Properties().sword(ToolMaterial.NETHERITE, 8.0f, 2.4f));
    public static final Item NETHERITE_STICK=register("netherite_stick", Item::new, new Item.Properties());
    public static final Item MORNING_STAR_MUSIC_DISC = register("morning_star_music_disc", Item::new, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(ModJukeboxSongs.MORNING_STAR_SONG));
    public static final Item NETHERITE_NUGGET=register("netherite_nugget", Item::new, new Item.Properties());
    public static void initialize(){
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register((itemGroup)->{
            itemGroup.addAfter(Items.NETHERITE_SPEAR, ModItems.WOOD_MORNING_STAR);
            itemGroup.addAfter(ModItems.WOOD_MORNING_STAR, ModItems.STONE_MORNING_STAR);
            itemGroup.addAfter(ModItems.STONE_MORNING_STAR, ModItems.COPPPER_MORNING_STAR);
            itemGroup.addAfter(ModItems.COPPPER_MORNING_STAR, ModItems.IRON_MORNING_STAR);
            itemGroup.addAfter(ModItems.IRON_MORNING_STAR, ModItems.GOLD_MORNING_STAR);
            itemGroup.addAfter(ModItems.GOLD_MORNING_STAR, ModItems.DIAMOND_MORNING_STAR);
            itemGroup.addAfter(ModItems.DIAMOND_MORNING_STAR, ModItems.NETHERITE_MORNING_STAR);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register((itemGroup)->{
            itemGroup.addAfter(Items.STICK, ModItems.NETHERITE_STICK);
        itemGroup.addAfter(Items.GOLD_NUGGET, ModItems.NETHERITE_NUGGET);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register((itemGroup)->{
            itemGroup.addAfter(Blocks.NETHERITE_BLOCK, ModBlocks.NETHERITE_CHAIN);
            itemGroup.addAfter(ModBlocks.NETHERITE_CHAIN, ModBlocks.NETHERITE_BARS);
            itemGroup.addAfter(ModBlocks.NETHERITE_BARS, ModBlocks.NETHERITE_FENCE);
            itemGroup.addAfter(ModBlocks.NETHERITE_FENCE, ModBlocks.NETHERITE_FENCE_GATE);
            itemGroup.addAfter(ModBlocks.NETHERITE_FENCE_GATE, ModBlocks.NETHERITE_LANTERN);
            itemGroup.addAfter(ModBlocks.NETHERITE_LANTERN, ModBlocks.NETHERITE_BRICKS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register((itemGroup)->{
            itemGroup.accept(ModItems.MORNING_STAR_MUSIC_DISC);
        });
        Morningstar.LOGGER.info("Initialized items for Morningstar");
    }
}
