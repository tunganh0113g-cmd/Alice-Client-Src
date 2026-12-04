package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public interface oD {
   GrimCombatCoordinator.Participant participant();

   List<BlockPos> placementPlan();

   List<Block> allowedBlocks();

   boolean keepCamera();

   boolean safeTiming();

   boolean strictPlaceCheck();

   int blocksPerTick();

   int placeDelayTicks();

   long placeDelayMs();

   default boolean retryIfNotAck() {
      return (boolean)((int)-494596963L ^ true);
   }

   void onPlaced(BlockPos var1);
}
