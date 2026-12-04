package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public interface oB {
   boolean isActive();

   double reachLimit();

   void clearExternalTarget();

   boolean autoMineHandoffAccepted(BlockPos var1, BlockPos var2);

   boolean deferAutoMineRotation();

   boolean submitAutoMineTargets(BlockPos var1, Direction var2, BlockPos var3, Direction var4, double var5, boolean var7);

   boolean blockAllowed(BlockPos var1);

   void releaseArmedLane(BlockPos var1);

   BlockPos activeTarget();

   BlockPos secondaryTarget();
}
