package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.access.b.dz;
import com.nnpg.aliceclient.access.b.mx;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
public final class HudEditorScreen extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int OUTLINE_ALPHA = 128;
   private static final int OUTLINE_RADIUS = 4;
   private static final int HINT_PAD = 8;
   private static final String HINT = "Drag to arrange  /  Arrow keys to nudge  /  Esc to save";
   private final List<HudElement> only;
   private final Screen parent;
   private HudElement dragged;
   private HudElement selected;
   private final GuiTheme theme = new mx();
   private double grabX;
   private double grabY;
public HudEditorScreen(Screen var1) {
      this(null, var1);
   }

   public HudEditorScreen(List<HudElement> var1, Screen var2) {
      super(Text.literal("HUD editor"));
      this.only = var1 == null ? null : List.copyOf(var1);
      this.parent = var2;
   }

   private List<HudElement> editable() {
      return this.only == null ? Hud.INSTANCE.shown() : this.only;
   }

   public boolean isEditing(HudElement var1) {
      return this.editable().contains(var1);
   }

   public HudElement dragged() {
      return this.dragged;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client != null) {
         if (this.client.world == null) {
            super.renderBackground(context, mouseX, mouseY, deltaTicks);
         } else {
            context.fill(0, 0, this.width, this.height, 805306368);
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      super.render(context, mouseX, mouseY, deltaTicks);

      for (byte var5 = 16; var5 < this.width; var5 += 32) {
         for (byte var6 = 16; var6 < this.height; var6 += 32) {
            context.fill(var5, var6, var5 + 1, var6 + 1, 654311423);
         }
      }

      context.fill(this.width / 2, 0, this.width / 2 + 1, this.height, GuiDraw.fade(this.theme.accent(), 0.12F));
      context.fill(0, this.height / 2, this.width, this.height / 2 + 1, GuiDraw.fade(this.theme.accent(), 0.12F));

      for (HudElement var18 : this.editable()) {
         int[] var7 = var18.render(context, this.width, this.height, true);
         if (var7[2] > 0 && var7[3] > 0) {
            boolean var8 = mouseX >= var7[0] && mouseX < var7[0] + var7[2] && mouseY >= var7[1] && mouseY < var7[1] + var7[3];
            boolean var9 = var18 == this.dragged || var18 == this.selected;
            int var10 = var9 ? this.theme.accent() : GuiDraw.withAlpha(this.theme.text(), var8 ? 176 : 56);
            GuiDraw.roundedBorder(context, var7[0] - 1, var7[1] - 1, var7[2] + 2, var7[3] + 2, 4, var10);
            if (var9 || var8) {
               String var11 = GuiDraw.ellipsize(var18.id.replace('-', ' '), Math.max(1, this.width - 24));
               int var12 = UiFont.width(var11) + 12;
               long var13 = dz.m(var7[0], var7[1], var7[3], var12, this.width);
               int var15 = (int)(var13 >> 32);
               int var16 = (int)var13;
               GuiDraw.roundedRect(context, var15, var16, var12, 13, 3, this.theme.titleBar());
               UiFont.draw(context, var11, var15 + 6, var16 + 2, var9 ? this.theme.accent() : this.theme.text(), false);
            }

            if (var18 == this.dragged) {
               int var19 = GuiDraw.fade(this.theme.accent(), 0.4F);
               context.fill(0, var7[1], this.width, var7[1] + 1, var19);
               context.fill(var7[0], 0, var7[0] + 1, this.height, var19);
               int[] var20 = dz.q(var7[0], var7[1], var7[2], var7[3]);

               for (byte var21 = 0; var21 < 8; var21 += 2) {
                  GuiDraw.roundedRect(context, var20[var21], var20[var21 + 1], 4, 4, 1, this.theme.accent());
               }
            }
         }
      }

      this.drawHint(context, this.theme);
   }

   private void drawHint(DrawContext var1, GuiTheme var2) {
      String var3 = GuiDraw.ellipsize("Drag to arrange  /  Arrow keys to nudge  /  Esc to save", Math.max(0, this.width - 48));
      int var4 = UiFont.width(var3);
      int[] var5 = dz.o(var4, this.width, this.height);
      int var6 = var5[0];
      int var7 = var5[1];
      int var8 = var5[2];
      int var9 = var5[3];
      int var10 = var5[4];
      int var11 = var5[5];
      int var12 = var5[6];
      int var13 = var5[7];
      GuiDraw.shadow(var1, var6, var7, var8, var9, 6, 0.6F);
      GuiDraw.roundedRect(var1, var6, var7, var8, var9, 6, var2.windowBackground());
      GuiDraw.roundedBorder(var1, var6, var7, var8, var9, 6, var2.border());
      UiFont.draw(var1, var3, var6 + 8, var7 + 8, var2.textMuted(), false);
      GuiDraw.roundedRect(var1, var10, var11, var12, var13, 7, var2.windowBackground());
      GuiDraw.roundedBorder(var1, var10, var11, var12, var13, 7, var2.border());
      GuiDraw.brandMark(var1, var10 + 10, 19, var2.accent());
      UiFont.draw(var1, "HUD EDITOR", var10 + 29, 15, var2.text(), false, true);
      String var14 = this.editable().size() + " elements";
      if (this.selected != null) {
         int[] var15 = this.selected.lastBounds();
         var14 = this.selected.id + "  \u00b7  " + var15[0] + ", " + var15[1];
      }

      UiFont.draw(var1, GuiDraw.ellipsize(var14, var12 - 95), var10 + 29, 28, var2.textMuted(), false);
      GuiDraw.roundedRect(var1, var10 + var12 - 49, 16, 39, 17, 4, var2.sidebarSelected());
      UiFont.draw(var1, "Done", var10 + var12 - 41, 20, var2.text(), false);
   }

   public HudElement elementAt(double var1, double var3) {
      List var5 = this.editable();

      for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
         int[] var7 = ((HudElement)var5.get(var6)).lastBounds();
         if (var1 >= var7[0] && var1 < var7[0] + var7[2] && var3 >= var7[1] && var3 < var7[1] + var7[3]) {
            return (HudElement)var5.get(var6);
         }
      }

      return null;
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() != 0) {
         return false;
      }

      int var3 = dz.g(click.x(), click.y(), this.width);
      if (var3 == 2) {
         this.close();
         return true;
      }

      if (var3 == 1) {
         return true;
      }

      HudElement var4 = this.elementAt(click.x(), click.y());
      this.selected = var4;
      if (var4 == null) {
         return false;
      }

      int[] var5 = var4.lastBounds();
      this.dragged = var4;
      this.grabX = click.x() - var5[0];
      this.grabY = click.y() - var5[1];
      return true;
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.dragged == null) {
         return false;
      }

      long var6 = dz.i(click.x(), click.y(), this.grabX, this.grabY);
      int var8 = (int)(var6 >> 32);
      int var9 = (int)var6;
      this.dragged.setTopLeft(var8, var9, this.width, this.height);
      return true;
   }

   public boolean mouseReleased(Click click) {
      if (this.dragged == null) {
         return false;
      }

      this.dragged = null;
      return true;
   }

   public boolean keyPressed(KeyInput input) {
      if (input.key() == 256) {
         this.close();
         return true;
      }

      if (this.selected != null) {
         long var2 = dz.k(input.key(), input.modifiers());
         int var4 = (int)(var2 >> 32);
         int var5 = (int)var2;
         if (var4 != 0 || var5 != 0) {
            int[] var6 = this.selected.lastBounds();
            this.selected.setTopLeft(var6[0] + var4, var6[1] + var5, this.width, this.height);
            return true;
         }
      }

      return super.keyPressed(input);
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      this.dragged = null;
      AliceClient.CONFIG.saveChanged();
      if (this.client != null) {
         this.client.setScreen(this.parent);
      }
   }

   public static void open(List<HudElement> var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      var1.setScreen(new HudEditorScreen(var0, var1.currentScreen));
   }

}
