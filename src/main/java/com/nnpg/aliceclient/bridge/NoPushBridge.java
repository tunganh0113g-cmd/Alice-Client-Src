package com.nnpg.aliceclient.bridge;

import java.util.function.BooleanSupplier;

public final class NoPushBridge {
   private static volatile Object owner;
   private static volatile BooleanSupplier enabled = () -> false;

   private NoPushBridge() {
   }

   public static void install(Object var0, BooleanSupplier var1) {
      if (var0 != null && var1 != null) {
         owner = var0;
         enabled = var1;
      }
   }

   public static void uninstall(Object var0) {
      if (owner == var0) {
         enabled = () -> false;
         owner = null;
      }
   }

   public static boolean isEnabled() {
      try {
         return owner != null && enabled.getAsBoolean();
      } catch (RuntimeException | LinkageError var1) {
         return false;
      }
   }

   public interface Owner {
      boolean isActive();

      void toggle();
   }
}
