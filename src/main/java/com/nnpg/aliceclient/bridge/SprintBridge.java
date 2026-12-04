package com.nnpg.aliceclient.bridge;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class SprintBridge {
   private static volatile SprintBridge.Owner owner;

   private SprintBridge() {
   }

   public static synchronized void install(SprintBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(SprintBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean canStart(LivingEntity var0, boolean var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && var2.rageSprint() ? var2.rageCanStartInput(var0.forwardSpeed, var0.sidewaysSpeed, var0.isSubmergedInWater()) : var1;
   }

   public static boolean doubleTapGate(LivingEntity var0, boolean var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && var2.rageSprint() ? var2.hasAnyMovementInput(var0.forwardSpeed, var0.sidewaysSpeed) : var1;
   }

   public static boolean stopSprintFlag(ClientPlayerEntity var0, boolean var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && var2.skipsStopSprint(var2.rageSprint(), var2.unsprintInWater(), var0.isTouchingWater()) ? var0.isSprinting() : var1;
   }

   public static float jumpYaw(LivingEntity var0, float var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && var2.rageSprint() && var0 == MinecraftClient.getInstance().player
         ? var2.sprintJumpYaw(var1, var0.forwardSpeed, var0.sidewaysSpeed)
         : var1;
   }

   public static boolean jumpBoost(LivingEntity var0, boolean var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && var2.rageSprint() && var0 == MinecraftClient.getInstance().player
         ? var1 && var2.hasAnyMovementInput(var0.forwardSpeed, var0.sidewaysSpeed)
         : var1;
   }

   public static Vec3d knockbackVelocity(Entity var0, Vec3d var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && !var2.stopSprinting() ? var0.getVelocity() : var1;
   }

   public static boolean knockbackSprint(Entity var0, boolean var1) {
      SprintBridge.Owner var2 = owner;
      return var2 != null && !var2.stopSprinting() ? var0.isSprinting() : var1;
   }

   public interface Owner {
      boolean rageSprint();

      boolean unsprintInWater();

      boolean stopSprinting();

      boolean rageCanStartInput(float var1, float var2, boolean var3);

      boolean hasAnyMovementInput(float var1, float var2);

      float sprintJumpYaw(float var1, float var2, float var3);

      boolean skipsStopSprint(boolean var1, boolean var2, boolean var3);
   }
}
