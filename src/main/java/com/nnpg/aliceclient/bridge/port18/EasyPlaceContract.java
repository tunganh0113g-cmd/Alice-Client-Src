package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.access.b.ll;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public interface EasyPlaceContract {
   boolean isActive();

   boolean ensureCompanionAura(double var1);

   void releaseCompanionAura();

   boolean isCompanionAuraReady();

   boolean isPlacementInFlight();

   void setCompanionMovementLock(boolean var1);

   void setCompanionLayerCeiling(int var1);

   boolean isCompanionCreeping();

   void clearCompanionLayerCeiling();

   void setCompanionRedstoneLayer(int var1);

   void setCompanionFluidLayer(int var1);

   FluidWork.Step companionFluidStep(BlockPos var1);

   boolean lastCompanionFluidWaterBlocked(BlockPos var1);

   void setCompanionTemporarySupport(BlockPos var1, BlockState var2, BooleanSupplier var3, Runnable var4);

   void clearCompanionTemporarySupport();

   boolean requestCompanionTemporarySupportPlacement();

   void cancelEscapeBlockedPlacement();

   boolean canCompanionPlaceCellNow(BlockPos var1);

   boolean companionEdgeCreepEnabled();

   boolean canCompanionPlaceCellDirectly(BlockPos var1);

   List<Direction> companionPlacementSupportDirections(BlockPos var1);

   Boolean companionSupportVisibleFrom(BlockPos var1, Vec3d var2);

   Boolean companionCreepStandAllows(BlockPos var1, Vec3d var2);

   boolean companionRefusesEveryStand(BlockPos var1);

   List<BlockPos> companionRequiredSupports(BlockPos var1);

   boolean companionOutsideRenderedBox(BlockPos var1);

   List<ll> companionStateProducers(BlockPos var1);

   boolean companionCellIsUnbuildable(BlockPos var1);

   boolean companionStateIsUnbuildable(BlockState var1);

   boolean companionCellAwaitingConfirmation(BlockPos var1);

   boolean companionEscapeIntentActive(BlockPos var1, BlockState var2);

   boolean companionAdjustmentHandReady(BlockPos var1);

   boolean canCompanionAdjustCellNow(BlockPos var1);

   boolean requestCompanionAdjustment(BlockPos var1);

   boolean companionCellItemReady(BlockPos var1);

   boolean companionStateBuildableWhenCarried(BlockState var1);

   boolean companionStateItemReady(BlockState var1);

   double companionReach();

   boolean companionForcesSchematicHopperFacing();

   boolean companionPlacementCarryable();

   BlockPos companionUpperPlacementCandidate(int var1);

   void resetInFlightPlacement();
}
