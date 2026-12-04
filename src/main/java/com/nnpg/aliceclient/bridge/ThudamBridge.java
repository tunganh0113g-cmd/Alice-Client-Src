package com.nnpg.aliceclient.bridge;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ThudamBridge {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/Thudam");
   private static final AtomicInteger FAILURES = new AtomicInteger();
   private static volatile Object owner;
   private static volatile ThudamBridge.Animator animator;
   private static volatile boolean active;
private ThudamBridge() {
   }

   public static void install(Object var0, ThudamBridge.Animator var1) {
      if (var0 != null && var1 != null) {
         owner = var0;
         animator = var1;
         active = true;
      }
   }

   public static void uninstall(Object var0) {
      if (owner == var0) {
         active = false;
         animator = null;
         owner = null;
      }
   }

   public static boolean isActive() {
      return active;
   }

   public static float[] pose(int var0) {
      if (!active) {
         return null;
      }

      ThudamBridge.Animator var1 = animator;
      if (var1 == null) {
         return null;
      }

      try {
         return var1.pose(var0);
      } catch (RuntimeException | LinkageError var3) {
         if (FAILURES.getAndIncrement() == 0) {
            LOG.error("Thudam animator failed; vanilla pose is drawn instead", var3);
         }

         return null;
      }
   }

@FunctionalInterface
   public interface Animator {
      float[] pose(int var1);
   }
}
