package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceCategories;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.hud.HudDraw;

public final class he {
   public static final Category a = AliceCategories.VISUAL_CATEGORY;

   private he() {
   }

   public static void a() {
   }

   public static void b() {
      HudDraw.setBorderPainter(
         (var0, var1, var2, var3, var4, var5, var6) -> lo.g(var0, var1, var2, var3, var4, var5, 1, var6, lo.F())
      );
      HudDraw.setBackground(lo::a);
      HudDraw.setFramePainter(
         (var0, var1, var2, var3, var4, var5, var6) -> {
            if (!fh.e()) {
               return (boolean)((int)-172656864L ^ true);
            }

            lo.v(
               var0,
               0,
               0,
               var1,
               var2,
               Math.max(var3, 6),
               lo.w(var4),
               var5,
               var6
            );
            return (boolean)(1);
         }
      );
   }
}
