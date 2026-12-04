package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import net.minecraft.entity.player.PlayerEntity;

public final class CrystalAuraPlusPlusContract {
   private static volatile AttachmentScope.Reference<CrystalAuraPlusPlusContract.Provider> provider;

   private CrystalAuraPlusPlusContract() {
   }

   public static synchronized void setProvider(AttachmentScope.Reference<CrystalAuraPlusPlusContract.Provider> var0) {
      provider = var0;
   }

   public static synchronized void clearProvider(AttachmentScope.Reference<CrystalAuraPlusPlusContract.Provider> var0) {
      if (provider == var0) {
         provider = null;
      }
   }

   public static CrystalAuraPlusPlusContract.Provider provider() {
      AttachmentScope.Reference var0 = provider;
      return var0 == null ? null : (CrystalAuraPlusPlusContract.Provider)var0.get();
   }

   public static PlayerEntity hvhTarget() {
      CrystalAuraPlusPlusContract.Provider var0 = provider();
      return var0 == null ? null : var0.hvhTarget();
   }

   public static boolean dtapEnabledForMelee() {
      CrystalAuraPlusPlusContract.Provider var0 = provider();
      return var0 != null && var0.dtapEnabledForMelee();
   }

   public static void cancelDtapMelee() {
      CrystalAuraPlusPlusContract.Provider var0 = provider();
      if (var0 != null) {
         var0.cancelDtapMelee();
      }
   }

   public static void observeDtapMeleeTarget(PlayerEntity var0) {
      CrystalAuraPlusPlusContract.Provider var1 = provider();
      if (var1 != null) {
         var1.observeDtapMeleeTarget(var0);
      }
   }

   public static void observeDtapSwordAttack(PlayerEntity var0) {
      CrystalAuraPlusPlusContract.Provider var1 = provider();
      if (var1 != null) {
         var1.observeDtapSwordAttack(var0);
      }
   }

   public interface Provider {
      PlayerEntity hvhTarget();

      boolean dtapEnabledForMelee();

      void cancelDtapMelee();

      void observeDtapMeleeTarget(PlayerEntity var1);

      void observeDtapSwordAttack(PlayerEntity var1);
   }
}
