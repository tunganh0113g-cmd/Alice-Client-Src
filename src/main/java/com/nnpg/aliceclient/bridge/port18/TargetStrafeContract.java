package com.nnpg.aliceclient.bridge.port18;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;

public interface TargetStrafeContract {
   boolean movementBusy();

   static boolean wrapsAuraInput(ClientPlayerEntity var0, Input var1) {
      return var0 != null && var0.input instanceof TargetStrafeContract.InputOwner var2 && var2.wrapsAuraInput(var0, var1);
   }

   static boolean claimsMovement(ClientPlayerEntity var0) {
      return var0 != null && var0.input instanceof TargetStrafeContract.InputOwner var1 && var1.claimsMovement(var0);
   }

   interface InputOwner {
      boolean wrapsAuraInput(ClientPlayerEntity var1, Input var2);

      boolean claimsMovement(ClientPlayerEntity var1);
   }
}
