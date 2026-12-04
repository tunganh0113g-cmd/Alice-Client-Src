package com.nnpg.aliceclient.bridge.port18;

import net.minecraft.util.math.MathHelper;

public final class CrystalSharedMath {
   private CrystalSharedMath() {
   }

   public static double steppedAngle(double var0, double var2, double var4) {
      return var0 + MathHelper.clamp(MathHelper.wrapDegrees(var2 - var0), -var4, var4);
   }
}
