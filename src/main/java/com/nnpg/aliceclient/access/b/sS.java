package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public interface sS {
   boolean isActive();

   int companionLayerCeiling();

   boolean companionHeightAllows(BlockPos var1);

   boolean companionEscapeAllows(BlockPos var1, BlockState var2);

   boolean companionHopperPlacementProbeAllows(BlockPos var1, BlockState var2);

   void requestCompanionEscape(BlockPos var1, BlockState var2);

   void onCompanionPlacementSent(BlockPos var1, BlockState var2);

   boolean isCompanionClimbing();

   Integer companionContinuousAuraLayer();

   void companionPlacementFailed(BlockPos var1);

   default void companionServerRefused(BlockPos var1) {
   }

   boolean companionCellReserved(BlockPos var1);

   BlockPos companionBuildTarget();

   boolean companionCreepAllowed(BlockPos var1);

   boolean companionCreepPathAllows(Vec3d var1);

   float navigationCameraYaw(float var1);

   boolean allowsCompanionGuiActions();

   default String companionMovementDetail() {
      return "";
   }

   default boolean companionSupplyActive() {
      return (boolean)((int)-782763237L ^ true);
   }

   default boolean companionOwnsSupplyInteraction(BlockPos var1) {
      return (boolean)(0);
   }

   static sS activeCompanionBuilder() {
      int var1 = -1264005196;
      var1 = ix.d(var1, -1112168962);
      sS var0;

      var1 = switch (var1) {
         default -> {
            var0 = tq.b();
            if (var0 != null) {
               yield -1669836189 / 5 * (-2073646057)
                  - (1865010071)
                  + (-46844454);
            } else {
               var1 = -1263104624;
               yield ix.a(var1, -616695707);
            }
         }
         case -1381379344 -> throw null;
      };

      while (true) {
         sS var10000;
         switch (var1) {
            case -330725042:
               var10000 = null;
               var1 = -562801701 - 1703779439 ^ 121118083 ^ -1562619670;
               break;
            case -330725041:
               rO.a();
               jU.d(
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(0),
                  3,
                  (boolean)(1)
               );
               return activeCompanionBuilder();
            case -330725040:
            default:
               if (var0.isActive()) {
                  var1 = Math.max(
                        ((-19024364) + -1687666989 ^ -774744421) * 1628552383,
                        77701496
                     )
                     ^ -387438551;
               } else {
                  var1 = -1263104624;
                  var1 = ix.b(var1, -1739149463);
               }
               continue;
            case -330725039:
               var10000 = var0;
               var1 = -562801701;
               var1 = ix.c(var1, -370445641);
         }

         switch (var1) {
            case -587007484:
               wk.h(2);
               Friends.get();
            case -587007483:
            default:
               return var10000;
         }
      }
   }

   static void activate(sS var0) {
      tq.c(var0);
   }

   static Object activateScoped(sS var0, AttachmentScope var1) {
      return tq.d(var1.retain(var0));
   }

   static boolean rollbackScoped(Object var0) {
      return tq.e(var0);
   }

   static void deactivate(sS var0) {
      tq.f(var0);
   }
}
