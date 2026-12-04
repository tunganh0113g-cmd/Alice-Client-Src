package com.nnpg.aliceclient.bridge;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;

public final class NoSlowBridge {
   private static volatile NoSlowBridge.Owner owner;

   private NoSlowBridge() {
   }

   public static synchronized void install(NoSlowBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(NoSlowBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean items() {
      NoSlowBridge.Owner var0 = owner;
      return var0 != null && var0.items();
   }

   public static boolean crouchSlowdownSkipped() {
      NoSlowBridge.Owner var0 = owner;
      return var0 != null && var0.sneaking();
   }

   public static boolean skipsCobwebSlowdown(Entity var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 != null && var1.skipsCobwebSlowdown(var0);
   }

   public static boolean skipsBerryBushSlowdown(Entity var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 != null && var1.skipsBerryBushSlowdown(var0);
   }

   public static boolean skipsSlimeStep(Entity var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 != null && var1.skipsSlimeStep(var0);
   }

   public static boolean ignoresFluids(Entity var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 != null && var1.ignoresFluids(var0);
   }

   public static boolean skipsHungerLimit(Entity var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 != null && var1.skipsHungerLimit(var0);
   }

   public static float slimeFriction(Entity var0, Block var1, float var2) {
      NoSlowBridge.Owner var3 = owner;
      return var3 == null ? var2 : var3.slimeFriction(var0, var1, var2);
   }

   public static Block velocityBlock(Entity var0, Block var1) {
      NoSlowBridge.Owner var2 = owner;
      return var2 == null ? var1 : var2.velocityBlock(var0, var1);
   }

   public static float movementSpeed(PlayerEntity var0, float var1) {
      NoSlowBridge.Owner var2 = owner;
      return var2 == null ? var1 : var2.movementSpeed(var0, var1);
   }

   public static PlayerInput packetInput(PlayerInput var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.packetInput(var0);
   }

   public static boolean forceInteractSneak(boolean var0) {
      NoSlowBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.forceInteractSneak(var0);
   }

   public interface Owner {
      boolean items();

      boolean sneaking();

      boolean skipsCobwebSlowdown(Entity var1);

      boolean skipsBerryBushSlowdown(Entity var1);

      boolean skipsSlimeStep(Entity var1);

      boolean ignoresFluids(Entity var1);

      boolean skipsHungerLimit(Entity var1);

      float slimeFriction(Entity var1, Block var2, float var3);

      float movementSpeed(PlayerEntity var1, float var2);

      Block velocityBlock(Entity var1, Block var2);

      PlayerInput packetInput(PlayerInput var1);

      boolean forceInteractSneak(boolean var1);
   }
}
