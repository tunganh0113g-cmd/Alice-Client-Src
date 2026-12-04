package com.nnpg.aliceclient.gui.widgets;

import com.nnpg.aliceclient.access.b.nZ;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
public final class WSettingRow extends WContainer {
   private static final int LABEL_PERCENT = 42;
   private static final int TITLE_LEFT = 4;
   private static final int TITLE_GAP = 6;
   private static final int CHANGED_DOT = 2;
   private final Setting<?> setting;
   private final Widget control;
   private final boolean fullWidth;
   private final nZ hover = new nZ(14.0F);
   private boolean titleTruncated;
public WSettingRow(Setting<?> var1, Widget var2, boolean var3) {
      this.setting = Objects.requireNonNull(var1, "setting");
      this.control = Objects.requireNonNull(var2, "control");
      this.fullWidth = var3;
   }

   public Setting<?> setting() {
      return this.setting;
   }

   public Widget control() {
      return this.control;
   }

   @Override
   public Iterable<Widget> children() {
      return List.of(this.control);
   }

   private int labelWidth() {
      return this.fullWidth ? 0 : this.width * 42 / 100;
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      return Math.max(var1.rowHeight(), this.control.preferredHeight(var1));
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      super.setBounds(var1, var2, var3, var4);
      int var5 = this.labelWidth();
      this.control.setBounds(var1 + var5, var2, Math.max(0, var3 - var5), var4);
   }

   private boolean overLabel(double var1, double var3) {
      return !this.fullWidth && var1 >= this.x && var1 < this.x + this.labelWidth() && var3 >= this.y && var3 < this.y + this.height;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.overLabel(var1, var3) && var5 == 1) {
         this.setting.reset();
         return true;
      } else {
         return super.mouseClicked(var1, var3, var5);
      }
   }

   @Override
   public String tooltip(double var1, double var3) {
      String var5 = this.control.isHovered(var1, var3) ? this.control.tooltip(var1, var3) : null;
      String var6 = this.setting.description != null && !this.setting.description.isEmpty() ? this.setting.description : "";
      String var7 = var6.isEmpty() ? "Right click the name to reset." : var6 + "\nRight click the name to reset.";
      if (var5 != null) {
         return this.fullWidth ? var5 + "\n" + var7 : var5;
      } else {
         return this.titleTruncated && this.overLabel(var1, var3) ? this.setting.title + "\n" + var7 : var7;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      if (!this.fullWidth) {
         int var5 = this.labelWidth();
         float var6 = this.hover.a(this.isHovered(var2, var3) ? 1.0F : 0.0F);
         if (var6 > 0.0F) {
            GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var4.controlRadius(), GuiDraw.fade(var4.rowHover(), 0.6F * var6));
         }

         boolean var7 = this.setting.isChanged();
         int var8 = UiFont.lineHeight();
         int var9 = this.y + (var4.rowHeight() - var8) / 2 + 1;
         if (var7) {
            int var10 = this.y + var4.rowHeight() / 2 - 1;
            GuiDraw.roundedRect(var1, this.x, var10, 2, 2, 1, var4.accent());
         }

         String var11 = GuiDraw.ellipsize(this.setting.title, Math.max(0, var5 - 4 - 6));
         this.titleTruncated = !var11.equals(this.setting.title);
         UiFont.draw(var1, var11, this.x + 4, var9, var7 ? var4.text() : GuiDraw.mix(var4.textMuted(), var4.text(), 0.35F), false);
      }

      this.control.render(var1, var2, var3, var4);
   }

}
