package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.utils.ReportOnce;
import net.minecraft.util.math.BlockPos;
public final class PathManagerFactory {
   private static volatile PathManagerFactory.Backend activeBackend;
   private static volatile PathManagerFactory.GoalNavigator activeGoalNavigator;
private PathManagerFactory() {
   }

   public static void registerBackend(PathManagerFactory.Backend var0) {
      activeBackend = var0;
   }

   public static void clearBackend(PathManagerFactory.Backend var0) {
      if (var0 != null && activeBackend == var0) {
         activeBackend = null;
      }
   }

   public static PathManagerFactory.Backend backend() {
      return activeBackend;
   }

   public static String backendName() {
      PathManagerFactory.Backend var0 = activeBackend;
      if (var0 == null) {
         return "None";
      }

      try {
         String var1 = var0.getName();
         return var1 != null && !var1.isEmpty() ? var1 : "None";
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report("PathManagerFactory backendName", var2);
         return "None";
      }
   }

   public static boolean isPathing() {
      PathManagerFactory.Backend var0 = activeBackend;
      if (var0 == null) {
         return false;
      }

      try {
         return var0.isPathing();
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report("PathManagerFactory isPathing", var2);
         return false;
      }
   }

   public static void registerGoalNavigator(PathManagerFactory.GoalNavigator var0) {
      activeGoalNavigator = var0;
   }

   public static void clearGoalNavigator(PathManagerFactory.GoalNavigator var0) {
      if (var0 != null && activeGoalNavigator == var0) {
         activeGoalNavigator = null;
      }
   }

   public static PathManagerFactory.GoalNavigator goalNavigator() {
      return activeGoalNavigator;
   }

   public static boolean hasGoalNavigator() {
      return activeGoalNavigator != null;
   }

   public static boolean moveTo(BlockPos var0) {
      if (var0 == null) {
         return false;
      }

      PathManagerFactory.GoalNavigator var1 = activeGoalNavigator;
      if (var1 == null) {
         return false;
      }

      try {
         return var1.moveTo(var0);
      } catch (RuntimeException | LinkageError var3) {
         ReportOnce.report("PathManagerFactory moveTo", var3);
         return false;
      }
   }

public interface Backend {
      String getName();

      boolean isPathing();
   }

   public interface GoalNavigator {
      boolean moveTo(BlockPos var1);
   }
}
