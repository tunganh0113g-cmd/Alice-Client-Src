package com.nnpg.aliceclient.gui.widgets;

import com.nnpg.aliceclient.gui.theme.GuiTheme;
import net.minecraft.client.gui.DrawContext;

public abstract class Widget {
   public int x;
   public int y;
   public int width;
   public int height;

   public void setBounds(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public boolean isHovered(double var1, double var3) {
      return var1 >= this.x && var1 < this.x + this.width && var3 >= this.y && var3 < this.y + this.height;
   }

   public abstract void render(DrawContext var1, int var2, int var3, GuiTheme var4);

   public boolean mouseClicked(double var1, double var3, int var5) {
      return false;
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   public boolean mouseDragged(double var1, double var3, int var5) {
      return false;
   }

   public boolean keyPressed(int var1, int var2) {
      return false;
   }

   public boolean charTyped(int var1, int var2) {
      return false;
   }

   public boolean isFocused() {
      return false;
   }

   public void unfocus() {
   }

   public String tooltip(double var1, double var3) {
      return null;
   }

   public int preferredHeight(GuiTheme var1) {
      return var1.rowHeight();
   }
}
