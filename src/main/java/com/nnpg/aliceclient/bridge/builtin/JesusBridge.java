package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.CollisionView;

public final class JesusBridge {
   private static volatile JesusBridge.Owner owner;

   private JesusBridge() {
   }

   public static synchronized void install(JesusBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(JesusBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static void onBubbleColumn(Entity var0) {
      JesusBridge.Owner var1 = owner;
      if (var1 != null) {
         var1.onBubbleColumn(var0);
      }
   }

   public static boolean canWalkOnFluid(LivingEntity var0, FluidState var1, boolean var2) {
      JesusBridge.Owner var3 = owner;
      return var3 == null ? var2 : var3.canWalkOnFluid(var0, var1, var2);
   }

   public static VoxelShape collisionShape(CollisionView var0, BlockState var1, BlockPos var2, VoxelShape var3) {
      JesusBridge.Owner var4 = owner;
      return var4 == null ? var3 : var4.collisionShape(var0, var1, var2, var3);
   }

   public static boolean walksOnPowderSnow(Entity var0, boolean var1) {
      JesusBridge.Owner var2 = owner;
      return var2 == null ? var1 : var2.walksOnPowderSnow(var0, var1);
   }

   public interface Owner {
      void onBubbleColumn(Entity var1);

      boolean canWalkOnFluid(LivingEntity var1, FluidState var2, boolean var3);

      VoxelShape collisionShape(CollisionView var1, BlockState var2, BlockPos var3, VoxelShape var4);

      boolean walksOnPowderSnow(Entity var1, boolean var2);
   }
}
