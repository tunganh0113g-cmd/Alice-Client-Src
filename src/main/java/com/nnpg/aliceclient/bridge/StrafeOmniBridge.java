package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.function.Predicate;
import net.minecraft.client.input.Input;
public final class StrafeOmniBridge {
   private static volatile Object owner;
   private static volatile Predicate<Input> countsAsForward = var0 -> false;
private StrafeOmniBridge() {
   }

   public static void install(Object var0, Predicate<Input> var1) {
      if (var0 != null && var1 != null) {
         owner = var0;
         countsAsForward = var1;
      }
   }

   public static void uninstall(Object var0) {
      if (owner == var0) {
         countsAsForward = var0x -> false;
         owner = null;
      }
   }

   public static boolean omniCountsAsForward(Input var0) {
      try {
         return owner != null && countsAsForward.test(var0);
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report("Strafe++ omni bridge", var2);
         return false;
      }
   }

}
