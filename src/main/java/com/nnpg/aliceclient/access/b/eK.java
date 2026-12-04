package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.TargetStrafeContract;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

public final class eK {
   private eK() {
   }

   public static ez a() {
      return new ez(0, 0);
   }

   public static boolean b(boolean var0, double var1, double var3) {
      return jg.a(var0, var1, var3);
   }

   public static boolean c(ClientPlayerEntity var0, ClientWorld var1, double var2, double var4) {
      return tu.b(var0, var1, var2, var4);
   }

   public static ez d(ClientPlayerEntity var0, ClientWorld var1, double var2, double var4, double var6, boolean var8) {
      z var9 = jg.b(
         var2,
         var4,
         var6,
         (boolean)((int)-1703882629L ^ true),
         var3 -> (boolean)(var8 && tu.a(var0, var1, var3) ? (int)-1944866185L ^ true : 0)
      );
      return new ez(var9.a(), var9.b());
   }

   public static boolean e(ClientPlayerEntity var0) {
      return TargetStrafeContract.claimsMovement(var0);
   }
}
