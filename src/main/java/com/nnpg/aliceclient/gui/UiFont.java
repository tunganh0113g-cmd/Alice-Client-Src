package com.nnpg.aliceclient.gui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Identifier;
public final class UiFont {
   public static final int MAX_SCALE = 6;
   private static final int LINE_HEIGHT = 9;
   private static final int HEADLESS_CHAR_WIDTH = 6;
   private static final String NAMESPACE = "aliceclient";
   private static final Identifier[] IDS = new Identifier[24];
   private static final Style[] STYLES = new Style[24];
   private static Style vanillaBold;
private UiFont() {
   }

   public static int width(String var0) {
      return width(var0, false);
   }

   public static int width(String var0, boolean var1) {
      if (var0 != null && !var0.isEmpty()) {
         MinecraftClient var2 = client();
         return var2 == null ? var0.length() * 6 : var2.textRenderer.getWidth(StringVisitable.styled(var0, style(var2, var1)));
      } else {
         return 0;
      }
   }

   public static float pp$04bd8b2c$exactWidth(String var0, boolean var1) {
      if (var0 != null && !var0.isEmpty()) {
         MinecraftClient var2 = client();
         return var2 == null ? var0.length() * 6.0F : var2.textRenderer.getTextHandler().getWidth(StringVisitable.styled(var0, style(var2, var1)));
      } else {
         return 0.0F;
      }
   }

   public static int lineHeight() {
      return 9;
   }

   public static String trimToWidth(String var0, int var1, boolean var2) {
      if (var0 != null && !var0.isEmpty() && var1 > 0) {
         MinecraftClient var3 = client();
         return var3 == null
            ? var0.substring(0, Math.min(var0.length(), var1 / 6))
            : var3.textRenderer.getTextHandler().trimToWidth(var0, var1, style(var3, var2));
      } else {
         return "";
      }
   }

   public static List<String> wrap(String var0, int var1) {
      if (var0 != null && !var0.isEmpty() && var1 > 0) {
         MinecraftClient var2 = client();
         if (var2 == null) {
            return wrapHeadless(var0, var1 / 6);
         }

         List var3 = var2.textRenderer.getTextHandler().wrapLines(var0, var1, style(var2, false));
         ArrayList var4 = new ArrayList(var3.size());

         for (StringVisitable var6 : var3) {
            var4.add(var6.getString());
         }

         return var4;
      } else {
         return List.of();
      }
   }

   private static List<String> wrapHeadless(String var0, int var1) {
      int var2 = Math.max(1, var1);
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();

      for (String var8 : var0.split(" +")) {
         if (!var8.isEmpty()) {
            while (var8.length() > var2) {
               if (var4.length() > 0) {
                  var3.add(var4.toString());
                  var4.setLength(0);
               }

               var3.add(var8.substring(0, var2));
               var8 = var8.substring(var2);
            }

            if (var4.length() == 0) {
               var4.append(var8);
            } else if (var4.length() + 1 + var8.length() <= var2) {
               var4.append(' ').append(var8);
            } else {
               var3.add(var4.toString());
               var4.setLength(0);
               var4.append(var8);
            }
         }
      }

      if (var4.length() > 0) {
         var3.add(var4.toString());
      }

      return var3;
   }

   public static void draw(DrawContext var0, String var1, int var2, int var3, int var4, boolean var5) {
      draw(var0, var1, var2, var3, var4, var5, false);
   }

   public static void draw(DrawContext var0, String var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      if (var1 != null && !var1.isEmpty()) {
         MinecraftClient var7 = client();
         if (var7 != null) {
            var0.drawText(var7.textRenderer, Text.literal(var1).setStyle(style(var7, var6)), var2, var3, var4, var5);
         }
      }
   }

   public static void drawMagnified(DrawContext var0, String var1, int var2, int var3, int var4, boolean var5, float var6) {
      if (var1 != null && !var1.isEmpty()) {
         MinecraftClient var7 = client();
         if (var7 != null) {
            UiFont.Choice var8 = choice();
            Style var9;
            if (var8 == UiFont.Choice.Minecraft) {
               var9 = style(var7, var5);
            } else {
               int var10 = Math.max(1, Math.min(6, Math.round(guiScale(var7) * Math.max(1.0F, var6))));
               int var11 = slot(var8 == UiFont.Choice.Handwritten, var5, var10);
               var9 = STYLES[var11];
               if (var9 == null) {
                  var9 = Style.EMPTY.withFont(new Font(pp$04bd8b2c$fontId(var8, var10, var5)));
                  STYLES[var11] = var9;
               }
            }

            var0.drawText(var7.textRenderer, Text.literal(var1).setStyle(var9), var2, var3, var4, false);
         }
      }
   }

   public static Text text(String var0, boolean var1) {
      return Text.literal(var0 == null ? "" : var0).setStyle(style(client(), var1));
   }

   public static Identifier fontId(boolean var0) {
      return pp$04bd8b2c$fontId(choice(), guiScale(client()), var0);
   }

   public static Identifier pp$04bd8b2c$fontId(UiFont.Choice var0, int var1, boolean var2) {
      if (var0 == UiFont.Choice.Minecraft) {
         return StyleSpriteSource.DEFAULT.id();
      }

      int var3 = Math.max(1, Math.min(6, var1));
      boolean var4 = var0 == UiFont.Choice.Handwritten;
      int var5 = slot(var4, var2, var3);
      Identifier var6 = IDS[var5];
      if (var6 == null) {
         var6 = Identifier.of(
            "aliceclient", (var4 ? "hand_" : "ui_") + (var2 ? "bold_" : "medium_") + var3
         );
         IDS[var5] = var6;
      }

      return var6;
   }

   private static int slot(boolean var0, boolean var1, int var2) {
      return ((var0 ? 2 : 0) + (var1 ? 1 : 0)) * 6 + var2 - 1;
   }

   public static UiFont.Choice pp$04bd8b2c$resolve(UiFont.Choice var0, GuiSettings.Theme var1) {
      if (var0 != UiFont.Choice.Auto) {
         return var0;
      } else {
         return var1 == GuiSettings.Theme.Sketch ? UiFont.Choice.Handwritten : UiFont.Choice.BeVietnamPro;
      }
   }

   private static Style style(MinecraftClient var0, boolean var1) {
      UiFont.Choice var2 = choice();
      if (var2 == UiFont.Choice.Minecraft) {
         if (!var1) {
            return Style.EMPTY;
         }

         if (vanillaBold == null) {
            vanillaBold = Style.EMPTY.withBold(true);
         }

         return vanillaBold;
      } else {
         int var3 = guiScale(var0);
         int var4 = slot(var2 == UiFont.Choice.Handwritten, var1, var3);
         Style var5 = STYLES[var4];
         if (var5 == null) {
            var5 = Style.EMPTY.withFont(new Font(pp$04bd8b2c$fontId(var2, var3, var1)));
            STYLES[var4] = var5;
         }

         return var5;
      }
   }

   private static UiFont.Choice choice() {
      GuiSettings var0 = GuiSettings.get();
      return pp$04bd8b2c$resolve(var0.font.get(), var0.theme.get());
   }

   private static int guiScale(MinecraftClient var0) {
      if (var0 == null) {
         return 1;
      }

      Window var1 = var0.getWindow();
      return var1 == null ? 1 : Math.max(1, Math.min(6, var1.getScaleFactor()));
   }

   private static MinecraftClient client() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.textRenderer != null ? var0 : null;
   }

public enum Choice {
      Auto(UiFont.Choice.uzLdy699cHVqCXhb[4]),
      BeVietnamPro(UiFont.Choice.uzLdy699cHVqCXhb[1]),
      Handwritten(UiFont.Choice.uzLdy699cHVqCXhb[3]),
      Minecraft(UiFont.Choice.uzLdy699cHVqCXhb[0]);

      private final String title;
      @GeneratedField
      private static String[] uzLdy699cHVqCXhb = new String[5];

      Choice(String var3) {
         this.title = var3;
      }

      @Override
      public String toString() {
         return this.title;
      }

      static {
         _eAuIT1do7MYT31c/* $VF was: 9eAuIT1do7MYT31c */();
      }

      @GeneratedMethod
      private static String _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(char[] var0, long var1, int var3) {
         int var4 = 159966199 ^ var3;

         for (int var5 = 0; var5 < var0.length; var5++) {
            int var7 = var4 ^ (int)var1 ^ ~var5;
            int var8 = var7 ^ var3 - var5 * var0.length;
            var4 = -var8 * var3 | var5;
            var0[var5] = (char)(var0[var5] ^ var4);
            int var6 = var5 & 0xFF;
            var3 = var3 << var6 | var3 >>> -var6;
            var1 ^= var6;
         }

         return new String(var0);
      }

      @GeneratedMethod
      private static void _eAuIT1do7MYT31c/* $VF was: 9eAuIT1do7MYT31c */() {
         uzLdy699cHVqCXhb[0] = _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(
            new char[]{'퍈', '뎘', '獵', '䧮', '畟', '禵', '嚧', '\ud971', '\ud818'}, 86827L, -289360823
         );
         uzLdy699cHVqCXhb[1] = _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(
            new char[]{'螎', '슘', '\udb62', '쪵', '옍', 'ᚈ', '㉢', '䁹', '덭', '䣖', 'せ', '\ue21f', '碎', '撠'}, 23157L, 623766340
         );
         uzLdy699cHVqCXhb[2] = _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(
            new char[]{'襒', 'ㆸ', '縀', '륢', '㙡', 'ﭩ', '녰', '퍦', 'ꨲ', '蟉', '᪬', '悴'}, 26456L, 41193747
         );
         uzLdy699cHVqCXhb[3] = _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(
            new char[]{'婨', 'ⳤ', '㎄', 'ᚧ', '좳', '啝', '囗', 'ᱣ', '襸', '閈', '酄'}, 2096L, 331229284
         );
         uzLdy699cHVqCXhb[4] = _ijJvDwOJwb45J6D/* $VF was: 3ijJvDwOJwb45J6D */(new char[]{'䂕', '齨', '뿶', '륬'}, 1217L, 84445132);
      }
   }
}
