package com.nnpg.aliceclient.bridge.builtin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.nnpg.aliceclient.mixins.builtin.FullbrightStatusEffectInstanceMixin;
import net.minecraft.entity.effect.StatusEffectInstance;

public final class FullbrightBridge {
   private static final int WHITE = -1;
   private static volatile FullbrightBridge.Owner owner;

   private FullbrightBridge() {
   }

   public static void install(FullbrightBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(FullbrightBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean gamma() {
      FullbrightBridge.Owner var0 = owner;
      return var0 != null && var0.gamma();
   }

   public static boolean whiteLightmap(GpuTexture var0) {
      if (!gamma()) {
         return false;
      }

      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var0, -1);
      return true;
   }

   public static int sky(int var0) {
      return brighten(var0, true);
   }

   public static int block(int var0) {
      return brighten(var0, false);
   }

   private static int brighten(int var0, boolean var1) {
      FullbrightBridge.Owner var2 = owner;
      return var2 == null ? var0 : Math.max(var0, var2.minimumLight(var1));
   }

   public static void setNightVisionDuration(StatusEffectInstance var0, int var1) {
      ((FullbrightStatusEffectInstanceMixin)var0).aliceclient$setDuration(var1);
   }

   public interface Owner {
      boolean gamma();

      int minimumLight(boolean var1);
   }
}
