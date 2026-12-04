package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.particle.ParticleEffect;

public final class OptimizationBridge {
   private static volatile OptimizationBridge.Owner owner;

   private OptimizationBridge() {
   }

   public static synchronized void install(OptimizationBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(OptimizationBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean skipBlockEntity(BlockEntityRenderState var0) {
      OptimizationBridge.Owner var1 = owner;
      return var1 != null && var1.skipsBlockEntity(var0);
   }

   public static boolean skipParticle(ParticleEffect var0, double var1, double var3, double var5) {
      OptimizationBridge.Owner var7 = owner;
      return var7 != null && var7.skipsParticle(var0, var1, var3, var5);
   }

   public static boolean freezeAnimations() {
      OptimizationBridge.Owner var0 = owner;
      return var0 != null && var0.freezesAnimations();
   }

   public interface Owner {
      boolean skipsBlockEntity(BlockEntityRenderState var1);

      boolean skipsParticle(ParticleEffect var1, double var2, double var4, double var6);

      boolean freezesAnimations();
   }
}
