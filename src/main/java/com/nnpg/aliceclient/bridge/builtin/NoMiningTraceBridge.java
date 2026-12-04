package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public final class NoMiningTraceBridge {
   private static volatile NoMiningTraceBridge.Owner owner;

   private NoMiningTraceBridge() {
   }

   public static synchronized void install(NoMiningTraceBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(NoMiningTraceBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static HitResult target(HitResult var0, HitResult var1, Entity var2, float var3) {
      if (!(var0 instanceof EntityHitResult)) {
         return var0;
      }

      NoMiningTraceBridge.Owner var4 = owner;
      return var4 == null ? var0 : var4.resolve(var0, var1, var2, var3);
   }

   public interface Owner {
      HitResult resolve(HitResult var1, HitResult var2, Entity var3, float var4);
   }
}
