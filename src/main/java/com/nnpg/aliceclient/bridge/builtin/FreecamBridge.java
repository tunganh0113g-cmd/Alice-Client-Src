package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;

public final class FreecamBridge {
   private static volatile FreecamBridge.Owner owner;

   private FreecamBridge() {
   }

   public static void install(FreecamBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(FreecamBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean isRunning() {
      return owner != null;
   }

   public static boolean overridesCamera(Entity var0) {
      return owner != null && var0 != null && var0 == MinecraftClient.getInstance().player;
   }

   public static double x(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 == null ? 0.0 : var1.getX(var0);
   }

   public static double y(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 == null ? 0.0 : var1.getY(var0);
   }

   public static double z(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 == null ? 0.0 : var1.getZ(var0);
   }

   public static float yaw(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 == null ? 0.0F : (float)var1.getYaw(var0);
   }

   public static float pitch(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 == null ? 0.0F : (float)var1.getPitch(var0);
   }

   public static boolean onChangeLookDirection(Entity var0, double var1, double var3) {
      FreecamBridge.Owner var5 = owner;
      if (var5 != null && var0 != null && var0 == MinecraftClient.getInstance().player) {
         var5.changeLookDirection(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   public static boolean onScroll(double var0) {
      FreecamBridge.Owner var2 = owner;
      return var2 != null && var2.onScroll(var0);
   }

   public static boolean pickCrosshair(float var0) {
      FreecamBridge.Owner var1 = owner;
      return var1 != null && var1.pickCrosshair(var0);
   }

   public static boolean hidesHands() {
      FreecamBridge.Owner var0 = owner;
      return var0 != null && var0.hidesHands();
   }

   public static boolean blocksBreaking() {
      FreecamBridge.Owner var0 = owner;
      return var0 != null && var0.blocksInteraction();
   }

   public static boolean staySneaking() {
      FreecamBridge.Owner var0 = owner;
      return var0 != null && var0.staySneaking();
   }

   public static Entity labelCamera(Entity var0) {
      return owner == null ? var0 : null;
   }

   public static ChunkSectionPos debugSection(ChunkSectionPos var0) {
      FreecamBridge.Owner var1 = owner;
      if (var1 == null) {
         return var0;
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      float var3 = var2.getRenderTickCounter().getTickProgress(false);
      return ChunkSectionPos.from(BlockPos.ofFloored(var1.getX(var3), var1.getY(var3), var1.getZ(var3)));
   }

   public static float compassYaw(float var0, HeldItemContext var1) {
      FreecamBridge.Owner var2 = owner;
      if (var2 != null && isLocalPlayer(var1)) {
         float var3 = MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
         return (float)var2.getYaw(var3);
      } else {
         return var0;
      }
   }

   public static double compassAngle(double var0, HeldItemContext var2, BlockPos var3) {
      FreecamBridge.Owner var4 = owner;
      if (var4 != null && isLocalPlayer(var2)) {
         float var5 = MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
         return var4.compassAngleTo(var3, var5);
      } else {
         return var0;
      }
   }

   private static boolean isLocalPlayer(HeldItemContext var0) {
      return var0 != null && var0.getEntity() != null && var0.getEntity() == MinecraftClient.getInstance().player;
   }

   public interface Owner {
      double getX(float var1);

      double getY(float var1);

      double getZ(float var1);

      double getYaw(float var1);

      double getPitch(float var1);

      boolean hidesHands();

      boolean staySneaking();

      boolean blocksInteraction();

      void changeLookDirection(double var1, double var3);

      boolean onScroll(double var1);

      double compassAngleTo(BlockPos var1, float var2);

      boolean pickCrosshair(float var1);
   }
}
