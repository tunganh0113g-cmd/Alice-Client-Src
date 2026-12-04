package com.nnpg.aliceclient.core.event.events;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public final class BlockUpdateEvent {
   private static final BlockUpdateEvent INSTANCE = new BlockUpdateEvent();
   public BlockPos pos;
   public BlockState oldState;
   public BlockState newState;

   private BlockUpdateEvent() {
   }

   public static BlockUpdateEvent get(BlockPos var0, BlockState var1, BlockState var2) {
      INSTANCE.pos = var0;
      INSTANCE.oldState = var1;
      INSTANCE.newState = var2;
      return INSTANCE;
   }
}
