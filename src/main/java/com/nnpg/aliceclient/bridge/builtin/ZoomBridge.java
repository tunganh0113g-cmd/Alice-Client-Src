package com.nnpg.aliceclient.bridge.builtin;

public final class ZoomBridge {
   private static volatile ZoomBridge.Owner owner;

   private ZoomBridge() {
   }

   public static synchronized void install(ZoomBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(ZoomBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean onScroll(double var0) {
      ZoomBridge.Owner var2 = owner;
      return var2 != null && var2.onScroll(var0);
   }

   public static float fov(float var0) {
      ZoomBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.fov(var0);
   }

   public static boolean renderHands() {
      ZoomBridge.Owner var0 = owner;
      return var0 == null || var0.renderHands();
   }

   public static double scaling() {
      ZoomBridge.Owner var0 = owner;
      return var0 == null ? 1.0 : var0.getScaling();
   }

   public interface Owner {
      boolean onScroll(double var1);

      float fov(float var1);

      boolean renderHands();

      double getScaling();
   }
}
