package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public final class FreeLookBridge {
   private static volatile FreeLookBridge.Owner owner;

   private FreeLookBridge() {
   }

   public static void install(FreeLookBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(FreeLookBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean overridesCamera() {
      return owner != null;
   }

   public static float cameraYaw() {
      FreeLookBridge.Owner var0 = owner;
      return var0 == null ? 0.0F : var0.cameraYaw();
   }

   public static float cameraPitch() {
      FreeLookBridge.Owner var0 = owner;
      return var0 == null ? 0.0F : var0.cameraPitch();
   }

   public static boolean onChangeLookDirection(Entity var0, double var1, double var3) {
      FreeLookBridge.Owner var5 = owner;
      if (var5 == null || !var5.cameraMode()) {
         return false;
      } else if (var0 != null && var0 == MinecraftClient.getInstance().player) {
         var5.turnCameraWithMouse(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   public interface Owner {
      float cameraYaw();

      float cameraPitch();

      boolean cameraMode();

      void turnCameraWithMouse(double var1, double var3);
   }
}
