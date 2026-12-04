package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import net.minecraft.client.gui.DrawContext;

public final class uT {
   private static final GuiTheme a = new mx();
private uT() {
   }

   public static void a(DrawContext var0, int var1, int var2, int[] var3, boolean var4, String var5, String var6) {
      label41: {
         int var7;
         int var8;
         int var11;
         int var23;
         var23 = -1901765382;
         var23 = kS.d(var23, 1515447484);
         label34:
         switch (var23) {
            case 1481933487:
            default:
               var7 = var3[0];
               var8 = var3[1];
               int var9 = var3[2];
               int var10 = var3[3];
               int var10000 = a.accent();
               if (var4) {
                  var23 = Math.max(
                        68843176 * (-1141503481) * (1504470403), -1725793251
                     )
                     - 1633495257
                     + 1091415457;
               } else {
                  var23 = 903629210 * -1410205859 * -1182692005
                     + (-1083019639);
               }

               float var10001;
               switch (var23) {
                  case -56806257:
                     var10001 = Float.intBitsToFloat(1056964608);
                     var23 = -874028839 * -2057111499 * (-1862333227)
                        ^ 920177808;
                     break;
                  case -56806256:
                  default:
                     var10001 = Float.intBitsToFloat(1065353216);
                     var23 = 1292623178;
                     var23 = kS.a(var23, -1341660853);
                     break;
                  case -56806255:
                     uw.c(Float.intBitsToFloat(-1090519040));
                     bi.J(Float.intBitsToFloat(-1082130432), -1.0F);
                     return;
               }

               switch (var23) {
                  case -222905950:
                     oi.b();
                     tj.g(2, 4);
                  case -222905951:
                  default:
                     var11 = GuiDraw.fade(var10000, var10001);
                     GuiDraw.roundedBorder(
                        var0,
                        var7 - (2),
                        var8 - (2),
                        var9 + 4,
                        var10 + 4,
                        6,
                        var11
                     );
                     if (var4) {
                        var23 = Math.max((-1319985177) - -1194949154, 245170351)
                           - 1242718133
                           + (-1295651051);
                     } else {
                        var23 = 246716751;
                        var23 = kS.b(var23, -651721634);
                     }
                     break label34;
               }
            case 1481933488:
               break label41;
         }

         label40:
         while (true) {
            switch (var23) {
               case 2001768462:
                  break label40;
               case 2001768463:
               default:
                  var0.fill(
                     var7,
                     0,
                     var7 + (1),
                     var2,
                     GuiDraw.fade(var11, Float.intBitsToFloat(1051931443))
                  );
                  var0.fill(
                     0,
                     var8,
                     var1,
                     var8 + (1),
                     GuiDraw.fade(var11, Float.intBitsToFloat(1051931443))
                  );
                  var23 = 246716751;
                  var23 = kS.c(var23, -416713505);
                  break;
               case 2001768464:
                  String var12 = GuiDraw.ellipsize(var5, var1 - 52);
                  int var13 = UiFont.width(var12, (boolean)(1)) + (44);
                  int var14 = (var1 - var13) / 2;
                  GuiDraw.roundedRect(
                     var0, var14, 8, var13, 28, 6, a.windowBackground()
                  );
                  GuiDraw.roundedBorder(
                     var0, var14, 8, var13, 28, 6, a.border()
                  );
                  GuiDraw.brandMark(var0, var14 + 9, 17, a.accent());
                  UiFont.draw(
                     var0,
                     var12,
                     var14 + (27),
                     18,
                     a.text(),
                     (boolean)(0),
                     (boolean)((int)2097999537L ^ true)
                  );
                  String var15 = GuiDraw.ellipsize(var6, var1 - (36));
                  int var16 = UiFont.width(var15) + 20;
                  int var17 = (var1 - var16) / 2;
                  GuiDraw.roundedRect(
                     var0,
                     var17,
                     var2 - (33),
                     var16,
                     25,
                     6,
                     a.windowBackground()
                  );
                  GuiDraw.roundedBorder(
                     var0, var17, var2 - 33, var16, 25, 6, a.border()
                  );
                  UiFont.draw(
                     var0,
                     var15,
                     var17 + (10),
                     var2 - 25,
                     a.textMuted(),
                     (boolean)((int)-1873812828L ^ true)
                  );
                  return;
            }
         }
      }

      kF.b(2);
      pq.C(
         Double.longBitsToDouble(Long.parseUnsignedLong("1lpjr3bon3fji", 32) ^ 2667955184913727090L),
         Double.longBitsToDouble(Long.parseUnsignedLong("e7egachio4l3p", 32) ^ -2568729211145399175L),
         Double.longBitsToDouble(Long.parseUnsignedLong("8ks0hujrl6aiq", 32) ^ -8471251155264787878L)
      );
   }

}
