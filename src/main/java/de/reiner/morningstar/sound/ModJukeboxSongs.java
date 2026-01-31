package de.reiner.morningstar.sound;

import de.reiner.morningstar.Morningstar;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;

public interface ModJukeboxSongs {
    ResourceKey<JukeboxSong> MORNING_STAR_SONG = create("morning_star", Morningstar.MOD_ID);

    private static ResourceKey<JukeboxSong> create(String string, String identifier) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(identifier, string));
    }

    private static void register(BootstrapContext<JukeboxSong> bootstrapContext, ResourceKey<JukeboxSong> resourceKey, Holder.Reference<SoundEvent> reference, int i, int j) {
        bootstrapContext.register(resourceKey, new JukeboxSong(reference, Component.translatable(Util.makeDescriptionId("jukebox_song", resourceKey.identifier())), (float)i, j));
    }

    static void bootstrap(BootstrapContext<JukeboxSong> bootstrapContext) {
        register(bootstrapContext, MORNING_STAR_SONG, ModSounds.MORNING_STAR, 178, 1);
    }
    public static void initialize(){
        Morningstar.LOGGER.info("Initialized Jukeboxsongs for Morningstar");
    }
}
