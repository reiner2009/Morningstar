package de.reiner.morningstar;

import de.reiner.morningstar.block.ModBlocks;
import de.reiner.morningstar.item.ModItems;
import de.reiner.morningstar.sound.ModJukeboxSongs;
import de.reiner.morningstar.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class Morningstar implements ModInitializer {
    public static final String MOD_ID="morningstar";
    public static final Logger LOGGER=LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModSounds.initialize();
        ModBlocks.initialize();
        ModJukeboxSongs.initialize();
        LOGGER.info("Initialized Morningstar");
    }
}
