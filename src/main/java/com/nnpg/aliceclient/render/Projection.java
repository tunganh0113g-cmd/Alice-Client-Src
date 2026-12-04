package com.nnpg.aliceclient.render;

import com.nnpg.aliceclient.access.b.tV;
import java.util.Objects;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class Projection {
private Projection() {
   }

   public static double[] toScreen(Matrix4f var0, Matrix4f var1, double var2, double var4, double var6, double var8, double var10, boolean var12) {
      Objects.requireNonNull(var1, "view");
      Objects.requireNonNull(var0, "projection");
      Vector4f var13 = new Vector4f((float)var2, (float)var4, (float)var6, 1.0F);
      var1.transform(var13);
      var0.transform(var13);
      return clipToScreen(var13.x, var13.y, var13.w, var8, var10, var12);
   }

   public static double[] clipToScreen(float var0, float var1, float var2, double var3, double var5, boolean var7) {
      double[] var8 = tV.e(var0, var1, var2, var3, var5, var7);
      if (var8 != null) {
         return var8.length == 0 ? null : var8;
      } else {
         return clipToScreenJava(var0, var1, var2, var3, var5, var7);
      }
   }

   private static double[] clipToScreenJava(float var0, float var1, float var2, double var3, double var5, boolean var7) {
      float var8 = var2;
      boolean var9 = var8 <= 0.0F;
      if (var9 && !var7) {
         return null;
      }

      float var10 = Math.abs(var8) < 1.0E-6F ? 1.0E-6F : var8;
      double var11 = var0 / var10;
      double var13 = var1 / var10;
      if (var9) {
         var11 = -var11;
         var13 = -var13;
      }

      double var15 = (var11 + 1.0) * 0.5 * var3;
      double var17 = (1.0 - var13) * 0.5 * var5;
      return !Double.isNaN(var15) && !Double.isNaN(var17) && !Double.isInfinite(var15) && !Double.isInfinite(var17) ? new double[]{var15, var17, var8} : null;
   }

   public static double distanceScale(double var0) {
      Double var2 = tV.f(var0);
      return var2 != null ? var2 : distanceScaleJava(var0);
   }

   private static double distanceScaleJava(double var0) {
      return Math.max(0.5, 1.0 - var0 * 0.01);
   }

   public static double[] clipToScreenBatch(float[] var0, float[] var1, float[] var2, double var3, double var5, boolean var7) {
      Objects.requireNonNull(var0, "clipX");
      Objects.requireNonNull(var1, "clipY");
      Objects.requireNonNull(var2, "clipW");
      if (var0.length == var1.length && var0.length == var2.length) {
         if (var0.length > 536870911) {
            throw new IllegalArgumentException("clip batch length too large: " + var0.length);
         }

         double[] var8 = tV.g(var0, var1, var2, var3, var5, var7);
         if (var8 != null) {
            return var8;
         }

         int var9 = var0.length;
         double[] var10 = new double[var9 << 2];

         for (int var11 = 0; var11 < var9; var11++) {
            double[] var12 = clipToScreenJava(var0[var11], var1[var11], var2[var11], var3, var5, var7);
            int var13 = var11 << 2;
            if (var12 != null) {
               var10[var13] = 1.0;
               var10[var13 + 1] = var12[0];
               var10[var13 + 2] = var12[1];
               var10[var13 + 3] = var12[2];
            }
         }

         return var10;
      } else {
         throw new IllegalArgumentException("clipX, clipY, and clipW lengths must match");
      }
   }

   public static double[] distanceScaleBatch(double[] var0) {
      Objects.requireNonNull(var0, "distances");
      double[] var1 = tV.h(var0);
      if (var1 != null) {
         return var1;
      }

      double[] var2 = new double[var0.length];

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2[var3] = distanceScaleJava(var0[var3]);
      }

      return var2;
   }

}
