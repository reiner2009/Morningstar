package de.reiner.morningstar.block;

import de.reiner.morningstar.sound.ModSounds;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public record ModWoodType(String name, BlockSetType setType, SoundType soundType, SoundType hangingSignSoundType, SoundEvent fenceGateClose, SoundEvent fenceGateOpen) {
    private static final Map<String, net.minecraft.world.level.block.state.properties.WoodType> TYPES = new Object2ObjectArrayMap();

    public ModWoodType(String string, BlockSetType blockSetType) {
        this(string, blockSetType, SoundType.WOOD, SoundType.HANGING_SIGN, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
    }

    private static net.minecraft.world.level.block.state.properties.WoodType register(net.minecraft.world.level.block.state.properties.WoodType woodType) {
        TYPES.put(woodType.name(), woodType);
        return woodType;
    }

    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }


    public static final WoodType NETHERITE = register(new WoodType("netherite", BlockSetType.IRON, SoundType.NETHERITE_BLOCK, SoundType.BAMBOO_WOOD_HANGING_SIGN, ModSounds.NETHERITE_FENCE_GATE_CLOSE, ModSounds.NETHERITE_FENCE_GATE_OPEN));

}