package com.nnpg.aliceclient.bridge;

import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HandViewBridge {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/HandView");
   private static final AtomicInteger FAILURES = new AtomicInteger();
   private static volatile HandViewBridge.Owner view;
private HandViewBridge() {
   }

   public static synchronized void install(HandViewBridge.Owner var0) {
      if (var0 != null) {
         view = var0;
      }
   }

   public static synchronized void uninstall(HandViewBridge.Owner var0) {
      if (view == var0) {
         view = null;
      }
   }

   public static boolean skipSwap(boolean var0) {
      HandViewBridge.Owner var1 = view;
      if (var1 == null) {
         return var0;
      }

      try {
         return var1.shouldSkipSwap(var0);
      } catch (RuntimeException | LinkageError var3) {
         return fail("skip-swap", var3, var0);
      }
   }

   public static float swingProgress(float var0, Hand var1, ItemStack var2, ItemStack var3) {
      HandViewBridge.Owner var4 = view;
      if (var4 == null) {
         return var0;
      }

      try {
         return var4.swingProgress(var0, var1, var2, var3);
      } catch (RuntimeException | LinkageError var6) {
         return fail("swing-progress", var6, var0);
      }
   }

   public static float equipArg(boolean var0, float var1, float var2, ClientPlayerEntity var3) {
      HandViewBridge.Owner var4 = view;
      if (var4 != null && var3 != null) {
         try {
            return var4.equipClampArg(var0, var1, var2, var3);
         } catch (RuntimeException | LinkageError var6) {
            return fail("equip-clamp", var6, var1);
         }
      } else {
         return var1;
      }
   }

   public static boolean skipEatTransform(ItemStack var0) {
      HandViewBridge.Owner var1 = view;
      if (var1 == null) {
         return false;
      }

      try {
         return var1.skipEatTransform(var0);
      } catch (RuntimeException | LinkageError var3) {
         return fail("eat-transform", var3, false);
      }
   }

   public static Hand swingHand(LivingEntity var0, Hand var1) {
      HandViewBridge.Owner var2 = view;
      if (var2 != null && localPlayer(var0)) {
         try {
            return var2.remapSwingHand(var1);
         } catch (RuntimeException | LinkageError var4) {
            return fail("swing-hand", var4, var1);
         }
      } else {
         return var1;
      }
   }

   public static int swingDuration(LivingEntity var0, int var1) {
      HandViewBridge.Owner var2 = view;
      if (var2 != null && localPlayer(var0)) {
         try {
            return var2.swingDuration(var1);
         } catch (RuntimeException | LinkageError var4) {
            return fail("swing-duration", var4, var1);
         }
      } else {
         return var1;
      }
   }

   public static int clampSwingDuration(LivingEntity var0, int var1) {
      HandViewBridge.Owner var2 = view;
      if (var2 != null && localPlayer(var0)) {
         try {
            return var2.clampSwingDuration(var1);
         } catch (RuntimeException | LinkageError var4) {
            return fail("swing-clamp", var4, var1);
         }
      } else {
         return var1;
      }
   }

   private static boolean localPlayer(LivingEntity var0) {
      return var0 != null && var0 == MinecraftClient.getInstance().player;
   }

   private static <T> T fail(String var0, Throwable var1, T var2) {
      if (FAILURES.getAndIncrement() == 0) {
         LOG.error("HandView hook failed in {}; vanilla is used instead", var0, var1);
      }

      return (T)var2;
   }

   public static int failureCount() {
      return FAILURES.get();
   }

public interface Owner {
      boolean shouldSkipSwap(boolean var1);

      float swingProgress(float var1, Hand var2, ItemStack var3, ItemStack var4);

      float equipClampArg(boolean var1, float var2, float var3, ClientPlayerEntity var4);

      boolean skipEatTransform(ItemStack var1);

      Hand remapSwingHand(Hand var1);

      int swingDuration(int var1);

      int clampSwingDuration(int var1);
   }
}
