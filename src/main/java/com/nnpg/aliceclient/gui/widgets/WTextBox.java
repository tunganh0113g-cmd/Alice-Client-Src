package com.nnpg.aliceclient.gui.widgets;

import com.nnpg.aliceclient.access.b.bN;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
public final class WTextBox extends Widget {
   private static final int MAX_LENGTH = 256;
   private static final int ERROR = -2076592;
   private static final int PAD = 4;
   private final Supplier<String> value;
   private final Supplier<String> display;
   private final Predicate<String> commit;
   private final boolean live;
   private final String placeholder;
   private final StringBuilder buffer = new StringBuilder();
   private boolean focused;
   private boolean selectAll;
   private boolean refused;
   private int cursor;
   private int leadingInset;
   private int radius = -1;
   private boolean bare;
public WTextBox(Supplier<String> var1, Predicate<String> var2, boolean var3, String var4) {
      this(var1, null, var2, var3, var4);
   }

   public WTextBox(Supplier<String> var1, Supplier<String> var2, Predicate<String> var3, boolean var4, String var5) {
      this.value = Objects.requireNonNull(var1, "value");
      this.display = var2;
      this.commit = Objects.requireNonNull(var3, "commit");
      this.live = var4;
      this.placeholder = var5 == null ? "" : var5;
   }

   public void focus() {
      if (!this.focused) {
         this.focused = true;
         this.refused = false;
         this.selectAll = false;
         this.buffer.setLength(0);
         String var1 = this.value.get();
         if (var1 != null) {
            this.buffer.append(var1);
         }

         this.cursor = this.buffer.length();
      }
   }

   public String text() {
      return this.focused ? this.buffer.toString() : String.valueOf(this.value.get());
   }

   public int cursor() {
      return this.cursor;
   }

   @Override
   public boolean isFocused() {
      return this.focused;
   }

   @Override
   public void unfocus() {
      if (this.focused) {
         if (!this.live && !this.buffer.toString().equals(this.value.get())) {
            this.commit.test(this.buffer.toString());
         }

         this.focused = false;
         this.refused = false;
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.isHovered(var1, var3) && var5 == 0) {
         this.focus();
         return true;
      }

      if (this.focused && !this.isHovered(var1, var3)) {
         this.unfocus();
      }

      return false;
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (!this.focused) {
         return false;
      }

      boolean var3 = (var2 & 2) != 0;
      switch (var1) {
         case 65:
            if (!var3) {
               return true;
            }

            this.selectAll = true;
            break;
         case 86:
            if (var3) {
               this.insert(clipboard());
            }
            break;
         case 256:
            this.focused = false;
            this.refused = false;
            break;
         case 257:
         case 335:
            this.submit();
            break;
         case 259:
            this.deleteEdit(true, var3);
            break;
         case 261:
            this.deleteEdit(false, var3);
            break;
         case 262:
            this.moveCursor(Math.min(this.buffer.length(), this.cursor + 1));
            break;
         case 263:
            this.moveCursor(Math.max(0, this.cursor - 1));
            break;
         case 268:
            this.moveCursor(0);
            break;
         case 269:
            this.moveCursor(this.buffer.length());
      }

      return true;
   }

   @Override
   public boolean charTyped(int var1, int var2) {
      if (!this.focused) {
         return false;
      } else if (!Character.isISOControl(var1) && Character.isValidCodePoint(var1)) {
         this.insert(new String(Character.toChars(var1)));
         return true;
      } else {
         return true;
      }
   }

   private void submit() {
      if (this.live) {
         this.focused = false;
      } else {
         if (this.commit.test(this.buffer.toString())) {
            this.focused = false;
            this.refused = false;
         } else {
            this.refused = true;
         }
      }
   }

   private void insert(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         char[] var2 = new char[this.buffer.length()];
         this.buffer.getChars(0, var2.length, var2, 0);
         int[] var3 = new int[2];
         char[] var4 = bN.j(var2, this.cursor, this.selectAll, var1.toCharArray(), 256, var3);
         if (var4 != null) {
            this.buffer.setLength(0);
            this.buffer.append(var4);
            this.cursor = var3[0];
            this.selectAll = false;
            this.changed();
         }
      }
   }

   private void deleteEdit(boolean var1, boolean var2) {
      char[] var3 = new char[this.buffer.length()];
      this.buffer.getChars(0, var3.length, var3, 0);
      int[] var4 = new int[2];
      char[] var5 = bN.l(var3, this.cursor, this.selectAll, var1, var2, var4);
      if (var5 != null) {
         this.buffer.setLength(0);
         this.buffer.append(var5);
         this.cursor = var4[0];
         this.selectAll = false;
         this.changed();
      }
   }

   private void moveCursor(int var1) {
      this.selectAll = false;
      this.cursor = var1;
   }

   private void changed() {
      this.refused = false;
      if (this.live) {
         this.commit.test(this.buffer.toString());
      }
   }

   private static String clipboard() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 == null ? "" : var0.keyboard.getClipboard();
   }

   public WTextBox leadingInset(int var1) {
      this.leadingInset = Math.max(0, var1);
      return this;
   }

   public WTextBox radius(int var1) {
      this.radius = var1;
      return this;
   }

   public WTextBox bare() {
      this.bare = true;
      return this;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var5 = this.radius >= 0 ? this.radius : var4.controlRadius();
      if (!this.bare) {
         GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var5, var4.surface());
         if (!this.focused && this.isHovered(var2, var3)) {
            GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var5, var4.rowHover());
         }
      }

      if (this.refused) {
         GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var5, -2076592);
      } else if (!this.bare) {
         if (this.focused) {
            GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var5, var4.accent());
         } else {
            GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var5, var4.border());
         }
      }

      int var6 = Math.max(0, this.width - 8 - this.leadingInset);
      int var7 = this.x + 4 + this.leadingInset;
      int var8 = this.y + (this.height - UiFont.lineHeight()) / 2 + 1;
      String var9 = !this.focused && this.display != null ? String.valueOf(this.display.get()) : this.text();
      if (!this.focused && var9.isEmpty()) {
         UiFont.draw(var1, GuiDraw.ellipsize(this.placeholder, var6), var7, var8, var4.textMuted(), false);
      } else {
         int var10 = visibleStart(var9, this.focused ? this.cursor : 0, var6);
         String var11 = this.focused ? UiFont.trimToWidth(var9.substring(var10), var6, false) : unfocusedText(var9, var6);
         int var12 = this.focused ? this.cursor : var9.length();
         int var13 = this.focused && this.selectAll ? var4.accent() : var4.text();
         var1.enableScissor(this.x + 1, this.y + 1, this.x + this.width - 1, this.y + this.height - 1);
         UiFont.draw(var1, var11, var7, var8, var13, false);
         if (this.focused && System.currentTimeMillis() / 500L % 2L == 0L) {
            int var14 = var7 + UiFont.width(var9.substring(var10, Math.min(var12, var9.length())));
            var1.fill(var14, var8 - 1, var14 + 1, var8 + UiFont.lineHeight(), var4.text());
         }

         var1.disableScissor();
      }
   }

   public static int visibleStart(String var0, int var1, int var2) {
      int var3 = 0;
      int var4 = Math.min(Math.max(0, var1), var0.length());

      while (var3 < var4 && UiFont.width(var0.substring(var3, var4)) > var2) {
         var3++;
      }

      return var3;
   }

   public static String unfocusedText(String var0, int var1) {
      return GuiDraw.ellipsize(var0, var1);
   }

}
