package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.function.Predicate;
public final class NoClipBridge {
   private static volatile Object owner;
   private static volatile Predicate<Object> collisionFilter = var0 -> false;
private NoClipBridge() {
   }

   public static synchronized void install(Object var0, Predicate<Object> var1) {
      if (var0 != null && var1 != null) {
         owner = var0;
         collisionFilter = var1;
      }
   }

   public static synchronized void uninstall(Object var0) {
      if (owner == var0) {
         collisionFilter = var0x -> false;
         owner = null;
      }
   }

   public static boolean shouldIgnoreCollision(Object var0) {
      try {
         return owner != null && collisionFilter.test(var0);
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report("NoClipBridge shouldIgnoreCollision", var2);
         return false;
      }
   }

}
