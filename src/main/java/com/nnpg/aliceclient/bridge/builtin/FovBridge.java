package com.nnpg.aliceclient.bridge.builtin;

public final class FovBridge {
   private static volatile FovBridge.Owner owner;

   private FovBridge() {
   }

   public static synchronized void install(FovBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(FovBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static float fov(float var0, float var1, boolean var2) {
      FovBridge.Owner var3 = owner;
      return var3 != null && var2 ? var3.fov(var0, var1) : var0;
   }

   public interface Owner {
      float fov(float var1, float var2);
   }
}
