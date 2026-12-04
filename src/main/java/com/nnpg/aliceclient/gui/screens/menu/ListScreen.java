package com.nnpg.aliceclient.gui.screens.menu;

import com.nnpg.aliceclient.access.b.ct;
import com.nnpg.aliceclient.access.b.nZ;
import com.nnpg.aliceclient.access.b.pE;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
public abstract class ListScreen<T> extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int OVERLAY = -1610612736;
   private static final int TITLE_HEIGHT = 20;
   private static final int ROW_INSET = 3;
   private static final int TEXT_LEFT = 8;
   private static final int BUTTON_GAP = 3;
   public final Screen parent;
   public final GuiTheme theme;
   public final WTextBox input;
   private final List<pE> buttons = new ArrayList<>();
   private final nZ hoverFade = new nZ(14.0F);
   private int hoverRow = -1;
   private T selected;
   private String status = "";
   private int scroll;
   private int left;
   private int top;
   private int windowWidth;
   private int windowHeight;
public ListScreen(Text var1, Screen var2, GuiTheme var3, String var4) {
      super(var1);
      this.parent = var2;
      this.theme = Objects.requireNonNull(var3, "theme");
      this.input = new WTextBox(() -> "", var1x -> {
         this.submit(var1x.trim());
         return true;
      }, false, var4);
   }

   public abstract List<T> entries();

   public abstract String line(T var1);

   public int lineColor(T var1) {
      return this.theme.text();
   }

   public abstract void submit(String var1);

   public void activate(T var1) {
   }

   public void button(Supplier<String> var1, Runnable var2) {
      this.buttons.add(new pE(var1, var2));
   }

   public T selected() {
      Object var1 = this.selected;
      return (T)(var1 != null && this.entries().contains(var1) ? var1 : null);
   }

   public void setStatus(String var1) {
      this.status = var1 == null ? "" : var1;
   }

   public void init() {
      int[] var1 = ct.d(this.width, this.height);
      this.windowWidth = var1[0];
      this.windowHeight = var1[1];
      this.left = var1[2];
      this.top = var1[3];
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      this.input.unfocus();
      if (this.client != null) {
         this.client.setScreen(this.parent);
      }
   }

   private int row() {
      return this.theme.rowHeight();
   }

   private int listTop() {
      return this.top + 20 + 4;
   }

   private int listBottom() {
      return this.top + this.windowHeight - 3 * this.row() - 10;
   }

   private int visibleRows() {
      int[] var1 = ct.e(this.top, this.windowHeight, this.row());
      return var1[2];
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
      var1.fill(0, 0, this.width, this.height, -1610612736);
      if (this.windowWidth > 0 && this.windowHeight > 0) {
         int var5 = this.theme.padding();
         int var6 = this.theme.radius();
         int var7 = this.left + this.windowWidth;
         GuiDraw.shadow(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, 1.0F);
         GuiDraw.roundedRect(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, this.theme.windowBackground());
         this.strip(var1, 20, var6, this.theme.titleBar());
         var1.fill(this.left + 1, this.top + 20, var7 - 1, this.top + 20 + 1, this.theme.border());
         UiFont.draw(var1, this.getTitle().getString(), this.left + var5, this.top + (20 - UiFont.lineHeight()) / 2, this.theme.text(), false, true);
         List var8 = this.entries();
         int var9 = this.row();
         int[] var10 = ct.l(this.width, this.height, var5, var6, var9, this.scroll, var8.size(), var2, var3, this.buttons.size());
         int var11 = var10[6];
         this.scroll = var10[7];
         int var12 = var10[8];
         int var13 = var10[9];
         int var14 = var10[4];
         int var15 = var10[5];
         GuiDraw.roundedRect(var1, var12, var14, var13 - var12, var15 - var14, this.theme.controlRadius(), this.theme.panel());
         int var16 = var10[10];
         int var17 = var10[11];
         if (var8.isEmpty()) {
            int var18 = var14 + (var9 - UiFont.lineHeight()) / 2;
            UiFont.draw(var1, "Nothing here yet.", var16 + 8, var18, this.theme.textMuted(), false);
         }

         int var37 = var10[12];
         if (var37 >= 0 && var37 != this.hoverRow) {
            this.hoverRow = var37;
            this.hoverFade.b(0.0F);
         }

         float var19 = this.hoverFade.a(var37 >= 0 ? 1.0F : 0.0F);
         Object var20 = this.selected();
         int var21 = Math.max(0, Math.min(var11, var8.size() - this.scroll));
         int[] var22 = ct.k(var14, var16, var17, var9, UiFont.lineHeight(), var21);

         for (int var23 = 0; var23 < var21; var23++) {
            Object var24 = var8.get(this.scroll + var23);
            int var25 = var23 * 9;
            int var26 = var22[var25];
            int var27 = var22[var25 + 1];
            int var28 = var22[var25 + 2];
            int var29 = var22[var25 + 3];
            int var30 = var22[var25 + 4];
            int var31 = var22[var25 + 5];
            int var32 = var22[var25 + 6];
            int var33 = var22[var25 + 7];
            int var34 = var22[var25 + 8];
            boolean var35 = this.scroll + var23 == this.hoverRow;
            if (var24 == var20) {
               GuiDraw.roundedRect(var1, var16, var26, var27, var9, this.theme.controlRadius(), this.theme.sidebarSelected());
               GuiDraw.roundedRect(var1, var28, var29, var30, var31, 1, this.theme.accent());
            } else if (var35) {
               GuiDraw.roundedRect(var1, var16, var26, var27, var9, this.theme.controlRadius(), GuiDraw.fade(this.theme.rowHover(), var19));
            }

            String var36 = GuiDraw.ellipsize(this.line((T)var24), var34);
            UiFont.draw(var1, var36, var32, var33, this.lineColor((T)var24), false);
         }

         GuiDraw.scrollbar(var1, var13 - 2, var14, var10[22], var10[23], this.scroll * var9, GuiDraw.fade(this.theme.text(), 0.25F));
         this.input.setBounds(var10[13], var10[14], var10[15], var10[16]);
         this.input.render(var1, var2, var3, this.theme);
         int var38 = var10[17];
         int[] var39 = ct.j(this.left, var5, this.windowWidth, 3, this.buttons.size(), var38, var9);

         for (int var40 = 0; var40 < this.buttons.size(); var40++) {
            pE var42 = this.buttons.get(var40);
            var42.setBounds(var39[var40 * 4], var39[var40 * 4 + 1], var39[var40 * 4 + 2], var39[var40 * 4 + 3]);
            var42.render(var1, var2, var3, this.theme);
         }

         if (!this.status.isEmpty()) {
            String var41 = GuiDraw.ellipsize(this.status, var10[21]);
            UiFont.draw(var1, var41, var10[19], var10[20], this.theme.textMuted(), false);
         }

         GuiDraw.roundedBorder(var1, this.left, this.top, this.windowWidth, this.windowHeight, var6, this.theme.border());
      }
   }

   private void strip(DrawContext var1, int var2, int var3, int var4) {
      int[] var5 = ct.i(var2, this.windowHeight, var3);

      for (int var6 = 0; var6 < var2; var6++) {
         int var7 = var5[var6];
         var1.fill(this.left + var7, this.top + var6, this.left + this.windowWidth - var7, this.top + var6 + 1, var4);
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double var3 = click.x();
      double var5 = click.y();
      this.input.mouseClicked(var3, var5, click.button());

      for (pE var8 : this.buttons) {
         if (var8.mouseClicked(var3, var5, click.button())) {
            return true;
         }
      }

      int var14 = this.theme.padding();
      int var15 = this.listTop();
      int var9 = this.listBottom();
      if (var3 >= this.left + var14 && var3 < this.left + this.windowWidth - var14 && var5 >= var15 && var5 < var9) {
         List var10 = this.entries();
         int var11 = this.row();
         int var12 = ct.h(var3, var5, this.left + var14, this.left + this.windowWidth - var14, var15, var9, var11, this.scroll, var10.size());
         if (var12 >= 0 && var12 < var10.size()) {
            Object var13 = var10.get(var12);
            if (doubled && var13 == this.selected) {
               this.activate((T)var13);
            } else {
               this.selected = (T)var13;
            }

            return true;
         }
      }

      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.scroll = this.scroll - (int)Math.signum(verticalAmount);
      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (this.input.isFocused()) {
         this.input.keyPressed(input.key(), input.modifiers());
         return true;
      } else if (input.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public boolean charTyped(CharInput input) {
      if (!this.input.isFocused()) {
         this.input.focus();
      }

      return this.input.charTyped(input.codepoint(), input.modifiers());
   }

}
