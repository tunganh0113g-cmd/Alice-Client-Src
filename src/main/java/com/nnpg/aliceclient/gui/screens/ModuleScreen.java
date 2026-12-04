package com.nnpg.aliceclient.gui.screens;

import com.nnpg.aliceclient.access.b.dq;
import com.nnpg.aliceclient.access.b.nM;
import com.nnpg.aliceclient.access.b.nZ;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.SettingsPanel;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
public final class ModuleScreen extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int OVERLAY = -1879048192;
   private static final int HEADER = 32;
   private static final int PILL_WIDTH = 18;
   private static final int PILL_HEIGHT = 10;
   private static final int PILL_TOP = 11;
   public final Module module;
   private final Screen parent;
   private final GuiTheme theme;
   private final SettingsPanel panel;
   private final nZ pillOn = new nZ(16.0F);
   private final nZ pillHover = new nZ(14.0F);
   private int left;
   private int top;
   private int windowWidth;
   private int windowHeight;
public ModuleScreen(Module var1, Screen var2, GuiTheme var3) {
      super(Text.literal(var1.title));
      this.module = Objects.requireNonNull(var1, "module");
      this.parent = var2;
      this.theme = Objects.requireNonNull(var3, "theme");
      this.panel = new SettingsPanel(var1, var3);
      this.pillOn.b(var1.isActive() ? 1.0F : 0.0F);
   }

   public Module module() {
      return this.module;
   }

   public void init() {
      int[] var1 = dq.d(this.width, this.height);
      if (var1 != null && var1.length == 4) {
         this.left = var1[0];
         this.top = var1[1];
         this.windowWidth = var1[2];
         this.windowHeight = var1[3];
      } else {
         this.windowWidth = Math.max(0, Math.min(380, this.width - 32));
         this.windowHeight = Math.max(0, Math.min(380, this.height - 32));
         this.left = (this.width - this.windowWidth) / 2;
         this.top = (this.height - this.windowHeight) / 2;
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      this.panel.list().unfocus();
      if (this.client != null) {
         this.client.setScreen(this.parent);
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      boolean var5 = GuiDraw.useStyle(this.theme);

      try {
         this.renderStyled(context, mouseX, mouseY, deltaTicks);
      } finally {
         GuiDraw.restoreStyle(var5);
      }
   }

   private void renderStyled(DrawContext var1, int var2, int var3, float var4) {
      var1.fill(0, 0, this.width, this.height, -1879048192);
      if (this.windowWidth > 0 && this.windowHeight > 0) {
         int var5 = this.theme.padding();
         int var6 = this.theme.radius();
         int var7 = this.left + this.windowWidth;
         int var8 = this.top + this.windowHeight;
         GuiDraw.shadow(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, 1.0F);
         GuiDraw.roundedRect(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, this.theme.windowBackground());
         this.strip(var1, 32, var6, this.theme.titleBar());
         var1.fill(this.left + 1, this.top + 32, var7 - 1, this.top + 32 + 1, this.theme.border());
         int[] var12 = dq.h(this.left, this.top, this.windowWidth, var5, UiFont.lineHeight());
         int var9;
         int var10;
         int var11;
         if (var12 != null && var12.length == 4) {
            var10 = var12[0];
            var11 = var12[1];
            var9 = var12[2];
         } else {
            var10 = this.left + var5;
            var11 = this.top + (32 - UiFont.lineHeight()) / 2;
            var9 = this.pillX() - (this.left + var5) - 6;
         }

         String var13 = GuiDraw.ellipsize(this.module.title, var9, true);
         UiFont.draw(var1, var13, var10, var11, this.theme.text(), false, true);
         this.drawPill(var1, var2, var3);
         int var14 = this.top + 32 + 1;
         var1.enableScissor(this.left, var14, var7, var8);
         int var15 = var14 + var5;
         int var16 = 0;
         if (!this.module.description.isEmpty()) {
            List var17 = UiFont.wrap(this.module.description, this.windowWidth - 2 * var5);
            var16 = var17.size();

            for (String var19 : var17) {
               UiFont.draw(var1, var19, this.left + var5, var15, this.theme.textMuted(), false);
               var15 += UiFont.lineHeight() + 1;
            }

            var15 += 3;
         }

         int[] var20 = dq.i(this.left, this.top, this.windowWidth, this.windowHeight, var5, var16, UiFont.lineHeight());
         if (var20 != null && var20.length == 4) {
            this.panel.layout(var20[0], var20[1], var20[2], var20[3]);
         } else {
            this.panel.layout(this.left + var5, var15, this.windowWidth - 2 * var5, Math.max(0, var8 - var5 - var15));
         }

         this.panel.render(var1, var2, var3);
         var1.disableScissor();
         GuiDraw.roundedBorder(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, this.theme.border());
         String var21 = this.panel.list().tooltip(var2, var3);
         if (var21 != null) {
            GuiDraw.tooltip(var1, var21, var2, var3, this.width, this.height, this.theme);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() == 0 && this.pillHovered(click.x(), click.y())) {
         this.module.toggle();
         return true;
      } else {
         this.panel.list().mouseClicked(click.x(), click.y(), click.button());
         return true;
      }
   }

   public boolean mouseReleased(Click click) {
      this.panel.list().mouseReleased(click.x(), click.y(), click.button());
      return true;
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      this.panel.list().mouseDragged(click.x(), click.y(), click.button());
      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      return nM.ap(this.panel.list(), mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   public boolean keyPressed(KeyInput input) {
      if (input.key() == 256 && this.panel.list().isFocused()) {
         this.panel.list().keyPressed(input.key(), input.modifiers());
         this.panel.list().unfocus();
         return true;
      } else {
         return this.panel.list().keyPressed(input.key(), input.modifiers()) ? true : super.keyPressed(input);
      }
   }

   public boolean charTyped(CharInput input) {
      return this.panel.list().charTyped(input.codepoint(), input.modifiers());
   }

   private int pillX() {
      return this.left + this.windowWidth - this.theme.padding() - 18;
   }

   private boolean pillHovered(double var1, double var3) {
      int var5 = dq.e(this.left, this.top, this.windowWidth, this.theme.padding(), var1, var3);
      if (var5 >= 0) {
         return var5 != 0;
      }

      int var6 = this.pillX();
      int var7 = this.top + 11;
      return var1 >= var6 && var1 < var6 + 18 && var3 >= var7 && var3 < var7 + 10;
   }

   private void drawPill(DrawContext var1, int var2, int var3) {
      int var4 = this.pillX();
      int var5 = this.top + 11;
      float var6 = this.pillOn.a(this.module.isActive() ? 1.0F : 0.0F);
      float var7 = this.pillHover.a(this.pillHovered(var2, var3) ? 1.0F : 0.0F);
      if (var7 > 0.01F) {
         GuiDraw.roundedBorder(var1, var4 - 1, var5 - 1, 20, 12, 6, GuiDraw.fade(this.theme.text(), 0.3F * var7));
      }

      GuiDraw.toggle(var1, var4, var5, 18, 10, var6, this.theme, 1.0F);
   }

   private void strip(DrawContext var1, int var2, int var3, int var4) {
      int[] var5 = dq.g(this.left, this.top, this.windowWidth, this.windowHeight, var3, var2);
      if (var5 != null && var5.length == var2 * 4) {
         for (byte var8 = 0; var8 < var5.length; var8 += 4) {
            var1.fill(var5[var8], var5[var8 + 1], var5[var8 + 2], var5[var8 + 3], var4);
         }
      } else {
         for (int var6 = 0; var6 < var2; var6++) {
            int var7 = HudDraw.inset(var6, this.windowHeight, var3);
            var1.fill(this.left + var7, this.top + var6, this.left + this.windowWidth - var7, this.top + var6 + 1, var4);
         }
      }
   }

}
