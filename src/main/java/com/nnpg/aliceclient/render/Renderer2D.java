package com.nnpg.aliceclient.render;

import com.nnpg.aliceclient.access.b.lG;
import java.util.Arrays;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;

public class Renderer2D {
   public static final Renderer2D COLOR = new Renderer2D();
   private static final float HORIZONTAL_ROTATION = (float) (-Math.PI / 2);
   private double[] bounds = new double[128];
   private int[] colors = new int[128];
   private int count;

   public void begin() {
      this.count = 0;
   }

   public int quads() {
      return this.count;
   }

   public void quad(double var1, double var3, double var5, double var7, Color var9) {
      int var10 = var9.getPacked();
      this.add(var1, var3, var5, var7, var10, var10, var10, var10);
   }

   public void quad(double var1, double var3, double var5, double var7, Color var9, Color var10, Color var11, Color var12) {
      this.add(var1, var3, var5, var7, var9.getPacked(), var10.getPacked(), var11.getPacked(), var12.getPacked());
   }

   public void boxLines(double var1, double var3, double var5, double var7, double var9, Color var11) {
      this.quad(var1, var3, var5, var9, var11);
      this.quad(var1, var3 + var7 - var9, var5, var9, var11);
      this.quad(var1, var3 + var9, var9, var7 - 2.0 * var9, var11);
      this.quad(var1 + var5 - var9, var3 + var9, var9, var7 - 2.0 * var9, var11);
   }

   public void render(DrawContext var1) {
      int[] var2 = lG.e(this.bounds, this.colors, this.count);
      if (var2 == null || !drawCommands(var1, var2)) {
         this.drawJava(var1);
      }

      this.count = 0;
   }

   private static boolean drawCommands(DrawContext var0, int[] var1) {
      for (byte var2 = 0; var2 < var1.length; var2 += 7) {
         int var3 = var1[var2 + 0];
         if (var3 != 0 && var3 != 1 && var3 != 2) {
            return false;
         }
      }

      for (byte var10 = 0; var10 < var1.length; var10 += 7) {
         int var11 = var1[var10 + 0];
         int var4 = var1[var10 + 1];
         int var5 = var1[var10 + 2];
         int var6 = var1[var10 + 3];
         int var7 = var1[var10 + 4];
         int var8 = var1[var10 + 5];
         int var9 = var1[var10 + 6];
         if (var11 == 0) {
            var0.fill(var4, var5, var6, var7, var8);
         } else if (var11 == 1) {
            horizontalGradient(var0, var4, var5, var6, var7, var8, var9);
         } else {
            var0.fillGradient(var4, var5, var6, var7, var8, var9);
         }
      }

      return true;
   }

   private void drawJava(DrawContext var1) {
      for (int var2 = 0; var2 < this.count; var2++) {
         int var3 = (int)Math.round(this.bounds[var2 * 4]);
         int var4 = (int)Math.round(this.bounds[var2 * 4 + 1]);
         int var5 = (int)Math.round(this.bounds[var2 * 4] + this.bounds[var2 * 4 + 2]);
         int var6 = (int)Math.round(this.bounds[var2 * 4 + 1] + this.bounds[var2 * 4 + 3]);
         if (var5 > var3 && var6 > var4) {
            int var7 = this.colors[var2 * 4];
            int var8 = this.colors[var2 * 4 + 1];
            int var9 = this.colors[var2 * 4 + 2];
            int var10 = this.colors[var2 * 4 + 3];
            if (var7 == var8 && var7 == var9 && var7 == var10) {
               var1.fill(var3, var4, var5, var6, var7);
            } else if (var7 == var10 && var8 == var9) {
               horizontalGradient(var1, var3, var4, var5, var6, var7, var8);
            } else {
               var1.fillGradient(var3, var4, var5, var6, var7, var10);
            }
         }
      }
   }

   private static void horizontalGradient(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Matrix3x2fStack var7 = var0.getMatrices();
      var7.pushMatrix();
      var7.translate(var1, var4);
      var7.rotate((float) (-Math.PI / 2));
      var0.fillGradient(0, 0, var4 - var2, var3 - var1, var5, var6);
      var7.popMatrix();
   }

   private void add(double var1, double var3, double var5, double var7, int var9, int var10, int var11, int var12) {
      if (this.count * 4 == this.colors.length) {
         this.colors = Arrays.copyOf(this.colors, this.colors.length * 2);
         this.bounds = Arrays.copyOf(this.bounds, this.bounds.length * 2);
      }

      this.bounds[this.count * 4] = var1;
      this.bounds[this.count * 4 + 1] = var3;
      this.bounds[this.count * 4 + 2] = var5;
      this.bounds[this.count * 4 + 3] = var7;
      this.colors[this.count * 4] = var9;
      this.colors[this.count * 4 + 1] = var10;
      this.colors[this.count * 4 + 2] = var11;
      this.colors[this.count * 4 + 3] = var12;
      this.count++;
   }
}
