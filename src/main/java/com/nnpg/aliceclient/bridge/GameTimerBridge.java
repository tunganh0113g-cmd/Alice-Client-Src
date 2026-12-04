package com.nnpg.aliceclient.bridge;

public final class GameTimerBridge {
   public static final double OFF = 1.0;
   private static volatile Object owner;
   private static volatile double multiplier = 1.0;

   private GameTimerBridge() {
   }

   public static synchronized void set(Object var0, double var1) {
      if (var0 != null) {
         owner = var0;
         multiplier = Double.isFinite(var1) && var1 > 0.0 ? var1 : 1.0;
      }
   }

   public static synchronized void release(Object var0) {
      if (var0 != null && owner == var0) {
         owner = null;
         multiplier = 1.0;
      }
   }

   public static double multiplier() {
      return multiplier;
   }
}
