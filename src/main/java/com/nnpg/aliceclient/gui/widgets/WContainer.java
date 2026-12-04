package com.nnpg.aliceclient.gui.widgets;

public abstract class WContainer extends Widget {
   public abstract Iterable<Widget> children();

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var6 = false;

      for (Widget var8 : this.children()) {
         var6 |= var8.mouseClicked(var1, var3, var5);
      }

      return var6;
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      boolean var6 = false;

      for (Widget var8 : this.children()) {
         var6 |= var8.mouseReleased(var1, var3, var5);
      }

      return var6;
   }

   @Override
   public boolean mouseDragged(double var1, double var3, int var5) {
      boolean var6 = false;

      for (Widget var8 : this.children()) {
         var6 |= var8.mouseDragged(var1, var3, var5);
      }

      return var6;
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      boolean var3 = false;

      for (Widget var5 : this.children()) {
         var3 |= var5.keyPressed(var1, var2);
      }

      return var3;
   }

   @Override
   public boolean charTyped(int var1, int var2) {
      boolean var3 = false;

      for (Widget var5 : this.children()) {
         var3 |= var5.charTyped(var1, var2);
      }

      return var3;
   }

   @Override
   public boolean isFocused() {
      for (Widget var2 : this.children()) {
         if (var2.isFocused()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void unfocus() {
      for (Widget var2 : this.children()) {
         var2.unfocus();
      }
   }

   @Override
   public String tooltip(double var1, double var3) {
      for (Widget var6 : this.children()) {
         if (var6.isHovered(var1, var3)) {
            String var7 = var6.tooltip(var1, var3);
            if (var7 != null) {
               return var7;
            }
         }
      }

      return null;
   }
}
