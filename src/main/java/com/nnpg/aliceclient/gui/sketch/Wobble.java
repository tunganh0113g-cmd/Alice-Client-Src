package com.nnpg.aliceclient.gui.sketch;

import com.nnpg.aliceclient.access.b.pK;
import java.util.Objects;

public final class Wobble {
   private Wobble() {
   }

   public static float lattice(int var0, int var1) {
      float var2 = pK.e(var0, var1);
      return !Float.isNaN(var2) ? var2 : latticeJava(var0, var1);
   }

   private static float latticeJava(int var0, int var1) {
      int var2 = var0 * -1640531535 + var1 * -2048144789;
      var2 ^= var2 >>> 15;
      var2 *= 739982445;
      var2 ^= var2 >>> 12;
      var2 *= 695872825;
      var2 ^= var2 >>> 15;
      return (var2 & 16777215) / 8388607.0F - 1.0F;
   }

   public static float at(int var0, float var1) {
      float var2 = pK.f(var0, var1);
      return !Float.isNaN(var2) ? var2 : atJava(var0, var1);
   }

   private static float atJava(int var0, float var1) {
      int var2 = (int)Math.floor(var1);
      float var3 = var1 - var2;
      float var4 = var3 * var3 * (3.0F - 2.0F * var3);
      float var5 = latticeJava(var0, var2);
      float var6 = latticeJava(var0, var2 + 1);
      return var5 + (var6 - var5) * var4;
   }

   public static int seed(int... var0) {
      Objects.requireNonNull(var0);
      long var1 = pK.g(var0);
      return var1 != Long.MIN_VALUE ? (int)var1 : seedJava(var0);
   }

   private static int seedJava(int[] var0) {
      int var1 = 19088743;

      for (int var5 : var0) {
         var1 = var1 * 31 + var5;
         var1 ^= var1 >>> 13;
         var1 *= 1540483477;
      }

      return var1;
   }

   public static float[] atBatch(int var0, float[] var1) {
      boolean var2 = true;

      for (float var6 : var1) {
         if (!Float.isFinite(var6)) {
            var2 = false;
            break;
         }
      }

      if (var2) {
         float[] var7 = pK.h(var0, var1);
         if (var7 != null) {
            return var7;
         }
      }

      float[] var8 = new float[var1.length];

      for (int var9 = 0; var9 < var1.length; var9++) {
         var8[var9] = atJava(var0, var1[var9]);
      }

      return var8;
   }

   public static float[] latticeBatch(int var0, int[] var1) {
      Objects.requireNonNull(var1);
      float[] var2 = pK.i(var0, var1);
      if (var2 != null) {
         return var2;
      }

      float[] var3 = new float[var1.length];

      for (int var4 = 0; var4 < var1.length; var4++) {
         var3[var4] = latticeJava(var0, var1[var4]);
      }

      return var3;
   }
}
