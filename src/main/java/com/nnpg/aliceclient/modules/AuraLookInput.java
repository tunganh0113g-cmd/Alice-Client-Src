package com.nnpg.aliceclient.modules;

import net.minecraft.client.input.Input;

public interface AuraLookInput {
   boolean auraLookApplied();

   static boolean appliedBelow(DelegatingInput var0) {
      Input var1 = var0.delegate();

      for (int var2 = 0; var1 != null && var2 < 32; var2++) {
         if (var1 instanceof AuraLookInput var3 && var3.auraLookApplied()) {
            return true;
         }

         var1 = var1 instanceof DelegatingInput var4 ? var4.delegate() : null;
      }

      return false;
   }
}
