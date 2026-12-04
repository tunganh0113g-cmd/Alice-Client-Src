package com.nnpg.aliceclient.render;

import java.util.Objects;
import java.util.function.UnaryOperator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;

public final class TextRenderer {
   private static final TextRenderer INSTANCE = new TextRenderer();
   private static UnaryOperator<String> filter = UnaryOperator.identity();
   private DrawContext context;
   private double scale = 1.0;
private TextRenderer() {
   }

   public static TextRenderer get() {
      return INSTANCE;
   }

   public static void setTextFilter(UnaryOperator<String> var0) {
      filter = Objects.requireNonNull(var0, "textFilter");
   }

   public void begin(double var1, boolean var3, boolean var4) {
      this.begin(Render2DContext.current(), var1);
   }

   public void begin(double var1) {
      this.begin(Render2DContext.current(), var1);
   }

   public void begin() {
      this.begin(Render2DContext.current(), 1.0);
   }

   public void begin(DrawContext var1, double var2) {
      this.context = var1;
      this.scale = var2;
   }

   public void end() {
      this.context = null;
      this.scale = 1.0;
   }

   public boolean isBuilding() {
      return this.context != null;
   }

   public double getWidth(String var1, boolean var2) {
      return (MinecraftClient.getInstance().textRenderer.getWidth(filter.apply(var1)) + (var2 ? 1 : 0)) * this.scale;
   }

   public double getWidth(String var1) {
      return this.getWidth(var1, false);
   }

   public double getHeight(boolean var1) {
      return (9 + (var1 ? 1 : 0)) * this.scale;
   }

   public double getHeight() {
      return this.getHeight(false);
   }

   public double render(String var1, double var2, double var4, Color var6, boolean var7) {
      if (this.context == null) {
         return var2;
      }

      String var8 = filter.apply(var1);
      Matrix3x2fStack var9 = this.context.getMatrices();
      var9.pushMatrix();
      var9.translate((float)var2, (float)var4);
      var9.scale((float)this.scale, (float)this.scale);
      this.context.drawText(MinecraftClient.getInstance().textRenderer, var8, 0, 0, var6.getPacked(), var7);
      var9.popMatrix();
      return var2 + MinecraftClient.getInstance().textRenderer.getWidth(var8) * this.scale;
   }

   public double render(String var1, double var2, double var4, Color var6) {
      return this.render(var1, var2, var4, var6, false);
   }

   static {
      _oV2vy59U648TIJN/* $VF was: 2oV2vy59U648TIJN */();
   }

@GeneratedMethod
   private static void _oV2vy59U648TIJN/* $VF was: 2oV2vy59U648TIJN */() {
      "textFilter" = Ld2OoTGV41OkHN7l(new char[]{'称', '뀐', 'ꭆ', 'ㅻ', '僑', '釞', '\ue0fa', 'Ἃ', '„', '瞟'}, 39860L, -28374498);
   }
}
