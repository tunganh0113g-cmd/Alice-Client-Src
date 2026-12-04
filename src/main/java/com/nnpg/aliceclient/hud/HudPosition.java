package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.access.b.kk;
import com.nnpg.aliceclient.core.setting.DoubleSetting;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
public class HudPosition {
   private final Setting<Double> x;
   private final Setting<Double> y;
public HudPosition(SettingGroup var1, double var2, double var4) {
      this.x = var1.add(
         new DoubleSetting.Builder()
            .name("x")
            .description("Horizontal place, as a fraction of the free space.")
            .defaultValue(var2)
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(3)
            .visible(() -> false)
            .build()
      );
      this.y = var1.add(
         new DoubleSetting.Builder()
            .name("y")
            .description("Vertical place, as a fraction of the free space.")
            .defaultValue(var4)
            .range(0.0, 1.0)
            .sliderRange(0.0, 1.0)
            .decimalPlaces(3)
            .visible(() -> false)
            .build()
      );
   }

   public int[] place(int var1, int var2, int var3, int var4) {
      double var5 = this.x.get();
      double var7 = this.y.get();
      if (kk.a()) {
         int[] var9 = kk.d(var5, var7, var1, var2, var3, var4);
         if (var9 != null) {
            return var9;
         }
      }

      return placeJava(var5, var7, var1, var2, var3, var4);
   }

   public void setTopLeft(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (kk.a()) {
         double[] var7 = kk.e(var1, var2, var3, var4, var5, var6);
         if (var7 != null && var7.length == 2) {
            this.x.set(var7[0]);
            this.y.set(var7[1]);
            return;
         }
      }

      this.setTopLeftJava(var1, var2, var3, var4, var5, var6);
   }

   public double horizontal() {
      return pp$4f6e420d$clamp01(this.x.get());
   }

   public double vertical() {
      return pp$4f6e420d$clamp01(this.y.get());
   }

   public static double pp$4f6e420d$clamp01(double var0) {
      return kk.a() ? kk.c(var0) : clamp01Java(var0);
   }

   private static int[] placeJava(double var0, double var2, int var4, int var5, int var6, int var7) {
      int var8 = (int)Math.round(clamp01Java(var0) * Math.max(0, var6 - var4));
      int var9 = (int)Math.round(clamp01Java(var2) * Math.max(0, var7 - var5));
      return new int[]{var8, var9};
   }

   private void setTopLeftJava(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = Math.max(0, var5 - var3);
      int var8 = Math.max(0, var6 - var4);
      var1 = Math.max(0, Math.min(var1, var7));
      var2 = Math.max(0, Math.min(var2, var8));
      this.x.set(var7 > 0 ? (double)var1 / var7 : 0.0);
      this.y.set(var8 > 0 ? (double)var2 / var8 : 0.0);
   }

   private static double clamp01Java(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

}
