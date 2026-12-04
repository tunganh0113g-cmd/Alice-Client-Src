package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.util.hit.HitResult;

public final class AutoGapBridge {
   private static volatile AutoGapBridge.Owner owner;

   private AutoGapBridge() {
   }

   public static synchronized void install(AutoGapBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(AutoGapBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static HitResult useCrosshairTarget(HitResult var0) {
      AutoGapBridge.Owner var1 = owner;
      return var1 != null && var1.suppressesUseTarget() ? null : var0;
   }

   public interface Owner {
      boolean suppressesUseTarget();
   }
}
