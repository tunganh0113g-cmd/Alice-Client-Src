package com.nnpg.aliceclient.render;

import java.util.Arrays;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.joml.Matrix4f;

public class Renderer3D {
   private final RenderLayer linesLayer;
   private final RenderLayer quadsLayer;
   private final Renderer3D.VertexBuffer lines = new Renderer3D.VertexBuffer();
   private final Renderer3D.VertexBuffer quads = new Renderer3D.VertexBuffer();

   public Renderer3D(RenderLayer var1, RenderLayer var2) {
      this.linesLayer = var1;
      this.quadsLayer = var2;
   }

   public void begin() {
      this.lines.pp$81b56591$clear();
      this.quads.pp$81b56591$clear();
   }

   public int lineVertices() {
      return this.lines.count;
   }

   public int quadVertices() {
      return this.quads.count;
   }

   public void render(MatrixStack var1, double var2, double var4, double var6, Immediate var8) {
      Matrix4f var9 = var1.peek().getPositionMatrix();
      emit(this.quads, this.quadsLayer, var9, var2, var4, var6, var8);
      emit(this.lines, this.linesLayer, var9, var2, var4, var6, var8);
   }

   private static void emit(Renderer3D.VertexBuffer var0, RenderLayer var1, Matrix4f var2, double var3, double var5, double var7, Immediate var9) {
      if (var0.count != 0) {
         VertexConsumer var10 = var9.getBuffer(var1);

         for (int var11 = 0; var11 < var0.count; var11++) {
            var10.vertex(var2, (float)(var0.xyz[var11 * 3] - var3), (float)(var0.xyz[var11 * 3 + 1] - var5), (float)(var0.xyz[var11 * 3 + 2] - var7))
               .color(var0.colors[var11]);
         }

         var9.draw(var1);
      }
   }

   public void line(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      this.lines.pp$81b56591$add(var1, var3, var5, var13.getPacked());
      this.lines.pp$81b56591$add(var7, var9, var11, var14.getPacked());
   }

   public void line(double var1, double var3, double var5, double var7, double var9, double var11, Color var13) {
      this.line(var1, var3, var5, var7, var9, var11, var13, var13);
   }

   public void boxLines(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, int var14) {
      boolean var15 = Dir.isNot(var14, 1);
      boolean var16 = Dir.isNot(var14, 2);
      boolean var17 = Dir.isNot(var14, 4);
      boolean var18 = Dir.isNot(var14, 8);
      boolean var19 = Dir.isNot(var14, 16);
      boolean var20 = Dir.isNot(var14, 32);
      if (var19 && var17) {
         this.line(var1, var3, var5, var1, var9, var5, var13);
      }

      if (var20 && var17) {
         this.line(var7, var3, var5, var7, var9, var5, var13);
      }

      if (var19 && var18) {
         this.line(var1, var3, var11, var1, var9, var11, var13);
      }

      if (var20 && var18) {
         this.line(var7, var3, var11, var7, var9, var11, var13);
      }

      if (var16 && var17) {
         this.line(var1, var3, var5, var7, var3, var5, var13);
      }

      if (var16 && var18) {
         this.line(var1, var3, var11, var7, var3, var11, var13);
      }

      if (var16 && var19) {
         this.line(var1, var3, var5, var1, var3, var11, var13);
      }

      if (var16 && var20) {
         this.line(var7, var3, var5, var7, var3, var11, var13);
      }

      if (var15 && var17) {
         this.line(var1, var9, var5, var7, var9, var5, var13);
      }

      if (var15 && var18) {
         this.line(var1, var9, var11, var7, var9, var11, var13);
      }

      if (var15 && var19) {
         this.line(var1, var9, var5, var1, var9, var11, var13);
      }

      if (var15 && var20) {
         this.line(var7, var9, var5, var7, var9, var11, var13);
      }
   }

   public void blockLines(int var1, int var2, int var3, Color var4, int var5) {
      this.boxLines(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
   }

   public void quad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25,
      Color var26,
      Color var27,
      Color var28
   ) {
      this.quads.pp$81b56591$add(var1, var3, var5, var28.getPacked());
      this.quads.pp$81b56591$add(var7, var9, var11, var25.getPacked());
      this.quads.pp$81b56591$add(var13, var15, var17, var26.getPacked());
      this.quads.pp$81b56591$add(var19, var21, var23, var27.getPacked());
   }

   public void quad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25
   ) {
      this.quad(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var25, var25, var25);
   }

   public void quadVertical(double var1, double var3, double var5, double var7, double var9, double var11, Color var13) {
      this.quad(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13);
   }

   public void quadHorizontal(double var1, double var3, double var5, double var7, double var9, Color var11) {
      this.quad(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11);
   }

   public void gradientQuadVertical(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      this.quad(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var13, var14, var14);
   }

   public void side(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25,
      Color var26,
      ShapeMode var27
   ) {
      if (var27.sides()) {
         this.quad(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      }

      if (var27.lines()) {
         this.line(var1, var3, var5, var7, var9, var11, var26);
         this.line(var7, var9, var11, var13, var15, var17, var26);
         this.line(var13, var15, var17, var19, var21, var23, var26);
         this.line(var19, var21, var23, var1, var3, var5, var26);
      }
   }

   public void sideVertical(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, ShapeMode var15) {
      this.side(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var14, var15);
   }

   public void sideHorizontal(double var1, double var3, double var5, double var7, double var9, Color var11, Color var12, ShapeMode var13) {
      this.side(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11, var12, var13);
   }

   public void boxSides(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, int var14) {
      if (Dir.isNot(var14, 2)) {
         this.quad(var1, var3, var5, var1, var3, var11, var7, var3, var11, var7, var3, var5, var13);
      }

      if (Dir.isNot(var14, 1)) {
         this.quad(var1, var9, var5, var7, var9, var5, var7, var9, var11, var1, var9, var11, var13);
      }

      if (Dir.isNot(var14, 4)) {
         this.quad(var1, var3, var5, var7, var3, var5, var7, var9, var5, var1, var9, var5, var13);
      }

      if (Dir.isNot(var14, 8)) {
         this.quad(var1, var3, var11, var1, var9, var11, var7, var9, var11, var7, var3, var11, var13);
      }

      if (Dir.isNot(var14, 16)) {
         this.quad(var1, var3, var5, var1, var9, var5, var1, var9, var11, var1, var3, var11, var13);
      }

      if (Dir.isNot(var14, 32)) {
         this.quad(var7, var3, var5, var7, var3, var11, var7, var9, var11, var7, var9, var5, var13);
      }
   }

   public void blockSides(int var1, int var2, int var3, Color var4, int var5) {
      this.boxSides(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
   }

   public void box(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, ShapeMode var15, int var16) {
      if (var15.sides()) {
         this.boxSides(var1, var3, var5, var7, var9, var11, var13, var16);
      }

      if (var15.lines()) {
         this.boxLines(var1, var3, var5, var7, var9, var11, var14, var16);
      }
   }

   public void box(BlockPos var1, Color var2, Color var3, ShapeMode var4, int var5) {
      this.box(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1, var2, var3, var4, var5);
   }

   public void box(Box var1, Color var2, Color var3, ShapeMode var4, int var5) {
      this.box(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2, var3, var4, var5);
   }

   public static final class VertexBuffer {
      public double[] xyz = new double[192];
      public int[] colors = new int[64];
      public int count;

      public void pp$81b56591$add(double var1, double var3, double var5, int var7) {
         if (this.count == this.colors.length) {
            this.colors = Arrays.copyOf(this.colors, this.count * 2);
            this.xyz = Arrays.copyOf(this.xyz, this.count * 6);
         }

         this.xyz[this.count * 3] = var1;
         this.xyz[this.count * 3 + 1] = var3;
         this.xyz[this.count * 3 + 2] = var5;
         this.colors[this.count] = var7;
         this.count++;
      }

      public void pp$81b56591$clear() {
         this.count = 0;
      }
   }
}
