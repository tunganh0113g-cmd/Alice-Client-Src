package com.nnpg.aliceclient.core.event.events;

import net.minecraft.world.chunk.WorldChunk;

public record ChunkDataEvent(WorldChunk chunk) {
}
