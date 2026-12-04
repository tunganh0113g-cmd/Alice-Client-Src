package com.nnpg.aliceclient.bridge;

import java.util.function.BooleanSupplier;

public final class VelocityPlusPlusBridge {
   private static volatile Object owner;
   private static volatile BooleanSupplier pushEnabled = () -> false;
   private static volatile BooleanSupplier liquidsEnabled = () -> false;
   private static volatile BooleanSupplier fishingEnabled = () -> false;
   private static volatile BooleanSupplier explosionEnabled = () -> false;
   private static volatile BooleanSupplier scaleVelocityEnabled = () -> false;
   private static volatile BooleanSupplier phaseEnabled = () -> false;
   private static volatile Object phaseOwner;
   private static volatile BooleanSupplier extraPhaseEnabled = () -> false;
   private static volatile BooleanSupplier cancelExplosionKnockback = () -> false;
   private static volatile BooleanSupplier scaleExplosionKnockback = () -> false;

   private VelocityPlusPlusBridge() {
   }

   public static void install(
      Object var0,
      BooleanSupplier var1,
      BooleanSupplier var2,
      BooleanSupplier var3,
      BooleanSupplier var4,
      BooleanSupplier var5,
      BooleanSupplier var6,
      BooleanSupplier var7
   ) {
      install(var0, var1, var2, var3, var4, var5, var6, var7, () -> false);
   }

   public static void install(
      Object var0,
      BooleanSupplier var1,
      BooleanSupplier var2,
      BooleanSupplier var3,
      BooleanSupplier var4,
      BooleanSupplier var5,
      BooleanSupplier var6,
      BooleanSupplier var7,
      BooleanSupplier var8
   ) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null && var7 != null && var8 != null) {
         owner = var0;
         pushEnabled = var1;
         liquidsEnabled = var2;
         fishingEnabled = var8;
         explosionEnabled = var3;
         scaleVelocityEnabled = var4;
         phaseEnabled = var5;
         cancelExplosionKnockback = var6;
         scaleExplosionKnockback = var7;
      }
   }

   public static void uninstall(Object var0) {
      if (owner == var0) {
         pushEnabled = () -> false;
         liquidsEnabled = () -> false;
         fishingEnabled = () -> false;
         explosionEnabled = () -> false;
         scaleVelocityEnabled = () -> false;
         phaseEnabled = () -> false;
         cancelExplosionKnockback = () -> false;
         scaleExplosionKnockback = () -> false;
         owner = null;
      }
   }

   public static void installPhase(Object var0, BooleanSupplier var1) {
      if (var0 != null && var1 != null) {
         phaseOwner = var0;
         extraPhaseEnabled = var1;
      }
   }

   public static void uninstallPhase(Object var0) {
      if (phaseOwner == var0) {
         extraPhaseEnabled = () -> false;
         phaseOwner = null;
      }
   }

   public static boolean shouldCancelPush() {
      return enabled(pushEnabled);
   }

   public static boolean shouldCancelLiquids() {
      return enabled(liquidsEnabled);
   }

   public static boolean shouldCancelFishingRod() {
      return enabled(fishingEnabled);
   }

   public static boolean shouldCancelExplosionVelocity() {
      return enabled(explosionEnabled);
   }

   public static boolean shouldScaleVelocity() {
      return enabled(scaleVelocityEnabled);
   }

   public static boolean shouldCancelPushOutOfBlocks() {
      if (enabled(phaseEnabled)) {
         return true;
      }

      try {
         return phaseOwner != null && extraPhaseEnabled.getAsBoolean();
      } catch (RuntimeException | LinkageError var1) {
         return false;
      }
   }

   public static boolean shouldCancelExplosionKnockback() {
      return enabled(cancelExplosionKnockback);
   }

   public static boolean shouldScaleExplosionKnockback() {
      return enabled(scaleExplosionKnockback);
   }

   private static boolean enabled(BooleanSupplier var0) {
      try {
         return owner != null && var0.getAsBoolean();
      } catch (RuntimeException | LinkageError var2) {
         return false;
      }
   }
}
