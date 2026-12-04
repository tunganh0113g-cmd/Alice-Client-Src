package com.nnpg.aliceclient.bridge.builtin;

public final class NukerBridge {
   private static volatile NukerBridge.Owner owner;

   private NukerBridge() {
   }

   public static void install(NukerBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(NukerBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static int breakCooldown(int var0) {
      NukerBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.breakCooldown(var0);
   }

   public static boolean keepsBreaking() {
      NukerBridge.Owner var0 = owner;
      return var0 != null && var0.holdsBreaking();
   }

   public interface Owner {
      int breakCooldown(int var1);

      boolean holdsBreaking();
   }
}
