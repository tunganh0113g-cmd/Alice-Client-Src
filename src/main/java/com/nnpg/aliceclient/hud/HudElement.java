package com.nnpg.aliceclient.hud;

import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;

public abstract class HudElement {
   public final String id;
   public final HudPosition position;
   public final HudStyle style;
   private int lastW = 1;
   private int lastH = 1;
   private int[] lastBounds = new int[]{0, 0, 0, 0};
public HudElement(String var1, HudPosition var2, HudStyle var3) {
      this.id = Objects.requireNonNull(var1, "id");
      this.position = Objects.requireNonNull(var2, "position");
      this.style = Objects.requireNonNull(var3, "style");
   }

   public abstract boolean isShown();

   public abstract int[] contentSize(boolean var1);

   public abstract void draw(DrawContext var1, int var2, int var3, boolean var4);

   public int minTop(int var1, int var2, int var3) {
      return BossBars.INSTANCE.minTop(var1, var2, var3);
   }

   public int[] render(DrawContext var1, int var2, int var3, boolean var4) {
      int[] var5 = this.contentSize(var4);
      if (var5 == null) {
         return this.lastBounds = new int[]{0, 0, 0, 0};
      }

      float var6 = this.style.scale();
      int var7 = Math.max(1, Math.round(var5[0] * var6));
      int var8 = Math.max(1, Math.round(var5[1] * var6));
      int[] var9 = this.position.place(var7, var8, var2, var3);
      if (!var4) {
         var9[1] = Math.max(var9[1], this.minTop(var2, var9[0], var7));
      }

      Matrix3x2fStack var10 = var1.getMatrices();
      var10.pushMatrix();

      try {
         var10.translate(var9[0], var9[1]);
         var10.scale(var6, var6);
         this.draw(var1, var5[0], var5[1], var4);
      } finally {
         var10.popMatrix();
      }

      this.lastW = var7;
      this.lastH = var8;
      return this.lastBounds = new int[]{var9[0], var9[1], var7, var8};
   }

   public int[] lastBounds() {
      return (int[])this.lastBounds.clone();
   }

   public void setTopLeft(int var1, int var2, int var3, int var4) {
      this.position.setTopLeft(var1, var2, this.lastW, this.lastH, var3, var4);
   }

}
