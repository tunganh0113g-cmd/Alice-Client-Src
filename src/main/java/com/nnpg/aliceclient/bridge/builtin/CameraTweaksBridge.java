package com.nnpg.aliceclient.bridge.builtin;

public final class CameraTweaksBridge {
   private static volatile CameraTweaksBridge.Owner owner;

   private CameraTweaksBridge() {
   }

   public static synchronized void install(CameraTweaksBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(CameraTweaksBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static float distance(float var0) {
      CameraTweaksBridge.Owner var1 = owner;
      return var1 == null ? var0 : (float)var1.distance();
   }

   public static boolean skipsClip() {
      CameraTweaksBridge.Owner var0 = owner;
      return var0 != null && var0.clip();
   }

   public static boolean onScroll(double var0) {
      CameraTweaksBridge.Owner var2 = owner;
      return var2 != null && var2.onScroll(var0);
   }

   public static void onPerspectiveChanged() {
      CameraTweaksBridge.Owner var0 = owner;
      if (var0 != null) {
         var0.resetDistance();
      }
   }

   public interface Owner {
      double distance();

      boolean clip();

      boolean onScroll(double var1);

      void resetDistance();
   }
}
