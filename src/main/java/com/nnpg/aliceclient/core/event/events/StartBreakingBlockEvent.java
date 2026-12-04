package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class StartBreakingBlockEvent extends Cancellable {
   private static final StartBreakingBlockEvent INSTANCE = new StartBreakingBlockEvent();
   public BlockPos blockPos;
   public Direction direction;

   private StartBreakingBlockEvent() {
   }

   public static StartBreakingBlockEvent get(BlockPos var0, Direction var1) {
      INSTANCE.blockPos = var0;
      INSTANCE.direction = var1;
      return INSTANCE;
   }
}
