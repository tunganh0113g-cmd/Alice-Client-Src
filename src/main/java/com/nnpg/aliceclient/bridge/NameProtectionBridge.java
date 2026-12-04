package com.nnpg.aliceclient.bridge;

import java.util.function.UnaryOperator;

public final class NameProtectionBridge {
   private static volatile Object owner;
   private static volatile UnaryOperator<String> transformer = UnaryOperator.identity();
   private static volatile boolean active;
   private static final UnaryOperator<String> TEXT_FILTER = NameProtectionBridge::protect;

   private NameProtectionBridge() {
   }

   public static synchronized void install(Object var0, UnaryOperator<String> var1) {
      if (var0 != null && var1 != null) {
         owner = var0;
         transformer = var1;
         active = true;
      }
   }

   public static synchronized void uninstall(Object var0) {
      if (owner == var0) {
         active = false;
         transformer = UnaryOperator.identity();
         owner = null;
      }
   }

   public static boolean isActive() {
      return active;
   }

   public static UnaryOperator<String> textFilter() {
      return TEXT_FILTER;
   }

   public static String protect(String var0) {
      return active && var0 != null && !var0.isEmpty() ? transformer.apply(var0) : var0;
   }
}
