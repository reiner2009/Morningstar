package de.reiner.morningstar.sound;

import de.reiner.morningstar.Morningstar;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    private ModSounds(){
    }
    public static void initialize(){
        Morningstar.LOGGER.info("Initialized sounds for Morningstar");
    }
    private static Holder.Reference<SoundEvent> registerForHolder(String  name, Identifier identifier) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }
    private static SoundEvent registerSound(String id) {
        Identifier identifier = Identifier.fromNamespaceAndPath(Morningstar.MOD_ID, id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static final SoundEvent NETHERITE_FENCE_GATE_OPEN=registerSound("netherite_fence_gate_open");
    public static final SoundEvent NETHERITE_FENCE_GATE_CLOSE=registerSound("netherite_fence_gate_close");
    public static final Holder.Reference<SoundEvent> MORNING_STAR = registerForHolder("morning_star", Identifier.fromNamespaceAndPath(Morningstar.MOD_ID, "morning_star"));

}
