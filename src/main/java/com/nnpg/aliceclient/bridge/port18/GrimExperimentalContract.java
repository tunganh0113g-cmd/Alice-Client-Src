package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.Objects;

public final class GrimExperimentalContract {
   private static volatile Object running;

   private GrimExperimentalContract() {
   }

   public static synchronized void install(GrimExperimentalContract.Policy var0) {
      running = Objects.requireNonNull(var0);
   }

   public static synchronized void remove(GrimExperimentalContract.Policy var0) {
      if (running == var0) {
         running = null;
      }
   }

   public static synchronized void installScoped(AttachmentScope.Reference<Module> var0) {
      Objects.requireNonNull(var0);
      if (var0.get() instanceof GrimExperimentalContract.Policy) {
         running = var0;
      }
   }

   public static synchronized void removeScoped(AttachmentScope.Reference<Module> var0) {
      if (running == var0) {
         running = null;
      }
   }

   public static synchronized void scopeIfCurrent(GrimExperimentalContract.Policy var0, AttachmentScope.Reference<Module> var1) {
      Objects.requireNonNull(var0);
      Objects.requireNonNull(var1);
      if (running == var0 && var1.get() == var0) {
         running = var1;
      }
   }

   private static GrimExperimentalContract.Policy policy() {
      Object var0 = running;
      if (var0 instanceof GrimExperimentalContract.Policy var4) {
         return var4;
      } else {
         return var0 instanceof AttachmentScope.Reference var1 && var1.get() instanceof GrimExperimentalContract.Policy var3 ? var3 : null;
      }
   }

   public static boolean multiInteract() {
      GrimExperimentalContract.Policy var0 = policy();
      return var0 != null && var0.multiInteract();
   }

   public static boolean inventoryAfterAction() {
      GrimExperimentalContract.Policy var0 = policy();
      return var0 != null && var0.inventoryAfterAction();
   }

   public static boolean predictedIdAirborne() {
      GrimExperimentalContract.Policy var0 = policy();
      return var0 != null && var0.predictedIdAirborne();
   }

   public interface Policy {
      boolean multiInteract();

      boolean inventoryAfterAction();

      boolean predictedIdAirborne();
   }
}
