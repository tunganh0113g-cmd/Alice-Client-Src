package com.nnpg.aliceclient.bridge.builtin;

public final class SkyBridge {
   private static volatile SkyBridge.Owner owner;
   private static volatile int lastSky = 7907327;

   private SkyBridge() {
   }

   public static void observeSky(int var0) {
      lastSky = var0 & 16777215;
   }

   public static int lastSky() {
      return lastSky;
   }

   public static synchronized void install(SkyBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(SkyBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static int fog(int var0) {
      SkyBridge.Owner var1 = owner;
      return var1 != null && var1.isActive() ? var1.fog(var0) : -1;
   }

   public interface Owner {
      boolean isActive();

      int fog(int var1);
   }
}
