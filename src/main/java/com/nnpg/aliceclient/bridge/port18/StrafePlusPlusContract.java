package com.nnpg.aliceclient.bridge.port18;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;

public interface StrafePlusPlusContract {
   boolean wrapsAuraInput(ClientPlayerEntity var1, Input var2);

   static boolean isWrappingAuraInput(ClientPlayerEntity var0, Input var1) {
      return var0 != null && var0.input instanceof StrafePlusPlusContract var2 && var2.wrapsAuraInput(var0, var1);
   }
}
