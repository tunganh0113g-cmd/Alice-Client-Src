package com.nnpg.aliceclient.bridge.builtin;

import com.nnpg.aliceclient.bridge.GameTimerBridge;

public final class TimerBridge {
   private static volatile TimerBridge.Owner owner;

   public static synchronized void install(TimerBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(TimerBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   private TimerBridge() {
   }

   public static float scale(float var0) {
      double var1 = baseMultiplier();
      return var1 == 1.0 ? var0 : (float)(var0 * var1);
   }

   public static double baseMultiplier() {
      if (GameTimerBridge.multiplier() != 1.0) {
         return 1.0;
      }

      TimerBridge.Owner var0 = owner;
      return var0 == null ? 1.0 : var0.getBaseMultiplier();
   }

   public interface Owner {
      double getBaseMultiplier();
   }
}
