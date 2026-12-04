package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.function.BooleanSupplier;
public final class BuildInventoryBridge {
   private static volatile BuildInventoryBridge.Lease lease;
   private static volatile boolean hookInstalled;
private BuildInventoryBridge() {
   }

   public static boolean install(Object var0, BooleanSupplier var1) {
      if (var0 != null && var1 != null && hookInstalled) {
         lease = new BuildInventoryBridge.Lease(var0, var1);
         return true;
      } else {
         return false;
      }
   }

   public static void hookInstalled() {
      hookInstalled = true;
   }

   public static void uninstall(Object var0) {
      BuildInventoryBridge.Lease var1 = lease;
      if (var1 != null && var1.owner() == var0) {
         lease = null;
      }
   }

   public static boolean rejectNativeTransfer() {
      BuildInventoryBridge.Lease var0 = lease;
      if (var0 == null) {
         return false;
      }

      try {
         return !var0.allowed().getAsBoolean();
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report("AutoBuild native inventory guard", var2);
         return true;
      }
   }

private record Lease(Object owner, BooleanSupplier allowed) {
   }
}
