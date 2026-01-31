package de.reiner.morningstar.client;

import de.reiner.morningstar.Morningstar;
import de.reiner.morningstar.block.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class MorningstarClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(ModBlocks.NETHERITE_CHAIN, ChunkSectionLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.NETHERITE_LANTERN, ChunkSectionLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.NETHERITE_BARS,ChunkSectionLayer.CUTOUT);
        Morningstar.LOGGER.info("Initialized Morningstar Client");
    }
}
