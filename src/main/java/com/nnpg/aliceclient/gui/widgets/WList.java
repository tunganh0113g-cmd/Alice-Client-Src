package com.nnpg.aliceclient.gui.widgets;

import com.nnpg.aliceclient.access.b.jT;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
public final class WList extends WContainer {
   public static final int SPACING = 2;
   private final GuiTheme theme;
   private final List<Widget> children = new ArrayList<>();
   private int scroll;
   private int contentHeight;
   public static final int SCROLLBAR_GUTTER = 5;
public WList(GuiTheme var1) {
      this.theme = Objects.requireNonNull(var1, "theme");
   }

   public void add(Widget var1) {
      this.children.add(Objects.requireNonNull(var1, "child"));
   }

   public void clear() {
      this.children.clear();
   }

   public int layout(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      return this.layoutChildren();
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      super.setBounds(var1, var2, var3, var4);
      this.layoutChildren();
   }

   public int getScroll() {
      return this.scroll;
   }

   public void setScroll(int var1) {
      this.scroll = var1;
      this.layoutChildren();
   }

   public int getMaxScroll() {
      return jT.h(this.contentHeight, this.height);
   }

   public int getContentHeight() {
      return this.contentHeight;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (!this.isHovered(var1, var3)) {
         return false;
      }

      if (var7 > 0.0 || var7 < 0.0) {
         int var9 = jT.g(this.scroll, var7, this.theme.rowHeight(), this.contentHeight, this.height);
         this.setScroll(var9);
      }

      return true;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      boolean var5 = GuiDraw.useStyle(var4);
      var1.enableScissor(this.x, this.y, this.x + this.width, this.y + this.height);

      try {
         for (Widget var7 : this.children) {
            if (var7.y + var7.height > this.y && var7.y < this.y + this.height) {
               var7.render(var1, var2, var3, var4);
            }
         }

         GuiDraw.scrollbar(var1, this.x + this.width - 2, this.y, this.height, this.contentHeight, this.scroll, GuiDraw.fade(var4.text(), 0.25F));
      } finally {
         var1.disableScissor();
         GuiDraw.restoreStyle(var5);
      }
   }

   @Override
   public Iterable<Widget> children() {
      return this.children;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var6 = this.isHovered(var1, var3);
      super.mouseClicked(var6 ? var1 : Double.NaN, var6 ? var3 : Double.NaN, var5);
      return var6;
   }

   @Override
   public String tooltip(double var1, double var3) {
      return this.isHovered(var1, var3) ? super.tooltip(var1, var3) : null;
   }

   public void relayout() {
      this.layoutChildren();
   }

   private int layoutChildren() {
      int var1 = this.children.size();
      int[] var2 = new int[var1];
      int var3 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         var2[var4] = this.children.get(var4).preferredHeight(this.theme);
         var3 += var2[var4];
      }

      if (var1 > 0) {
         var3 += (var1 - 1) * 2;
      }

      int[] var10 = jT.e(this.x, this.y, this.width, this.height, this.scroll, var2, 2, 5);
      if (var10 != null && var10.length == 7 + var1) {
         this.contentHeight = var10[0];
         this.scroll = var10[1];
      } else {
         this.contentHeight = var3;
         this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, this.contentHeight - this.height)));
      }

      int var5 = this.contentHeight > this.height && this.height > 0 ? Math.max(0, this.width - 5) : this.width;
      int var6 = this.y - this.scroll;

      for (Widget var8 : this.children) {
         int var9 = var8.preferredHeight(this.theme);
         var8.setBounds(this.x, var6, var5, var9);
         var6 += var9 + 2;
      }

      return this.contentHeight;
   }

}
