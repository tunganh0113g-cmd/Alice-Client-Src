package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;

public final class uV extends Widget {
   private final Supplier<String> a;
   private final boolean b;
   private final boolean c;
public uV(Supplier<String> var1) {
      this(var1, (boolean)(0), (boolean)((int)-1605157202L ^ true));
   }

   public uV(Supplier<String> var1, boolean var2) {
      this(var1, var2, (boolean)((int)841199549L ^ true));
   }

   public uV(Supplier<String> var1, boolean var2, boolean var3) {
      this.a = Objects.requireNonNull(var1, "text");
      this.b = var2;
      this.c = var3;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      label54: {
         int var7 = 722686089;
         var7 = ih.g(var7, -1103352225);
         String var5;
         switch (var7) {
            case -1354822806:
            default:
               var5 = this.a.get();
               if (var5 != null) {
                  var7 = ((802274258) / 3 - -1499862913) * (-830851293)
                     ^ -815765788;
               } else {
                  var7 = 217956809;
                  var7 = ih.b(var7, 1912639769);
               }
               break;
            case -1354822805:
               break label54;
         }

         int var10000;
         label49:
         while (true) {
            switch (var7) {
               case 1760088469:
                  var10000 = var4.text();
                  var7 = (-767912136 - (-605511896)) * (216807473)
                     - 1637735403;
                  break label49;
               case 1760088470:
                  if (this.b) {
                     var7 = -991035447;
                     var7 = ih.f(var7, -1171200793);
                  } else {
                     var7 = -1367335158;
                     var7 = ih.e(var7, 103679525);
                  }
                  break;
               case 1760088471:
               default:
                  if (var5.isEmpty()) {
                     var7 = 217956809 * 40933221 + (1099812431);
                  } else {
                     var7 = -280070975;
                     var7 = ih.c(var7, -1529454600);
                  }
                  break;
               case 1760088472:
                  break label54;
               case 1760088473:
                  var10000 = var4.textMuted();
                  var7 = (-767912136 - -605511896) * (216807473)
                     - (1637735403);
                  break label49;
               case 1760088474:
                  if (this.width > 0) {
                     var7 = ((1715290247) - (-662865564)) * (-181561673) - -905704854;
                  } else {
                     var7 = 2139539917;
                     var7 = ih.d(var7, 1719949039);
                  }
                  break;
               case 1760088475:
                  var5 = GuiDraw.ellipsize(var5, this.width, this.c);
                  var7 = ((2139539917) + (1392457365) ^ -1097321085) / (5)
                     - (-200324621)
                     - (-1196980009);
                  break;
               case 1760088476:
                  return;
            }
         }

         while (true) {
            switch (var7) {
               case 555097893:
               default:
                  int var6 = var10000;
                  UiFont.draw(
                     var1,
                     var5,
                     this.x,
                     this.y + (this.height - UiFont.lineHeight()) / 2,
                     var6,
                     (boolean)(0),
                     this.c
                  );
                  return;
               case 555097894:
                  uJ.j(
                     2,
                     2,
                     1,
                     1,
                     -9800,
                     Float.intBitsToFloat(1095761920)
                  );
                  ai.c(
                     -2,
                     (boolean)(1),
                     6,
                     -1,
                     -6,
                     -2,
                     0
                  );
                  var7 = -2018876538;
                  var7 = ih.a(var7, 2011426453);
            }
         }
      }

      qN.k(
         2,
         2,
         Double.longBitsToDouble(Long.parseUnsignedLong("cg9nfjids4fsg", 32) ^ -8635951779529212016L),
         Double.longBitsToDouble(Long.parseUnsignedLong("3sd1380931ksv", 32) ^ 9093932305657942943L),
         Double.longBitsToDouble(Long.parseUnsignedLong("ehqji7i2oif78", 32) ^ -2946917401896600344L),
         Double.longBitsToDouble(Long.parseUnsignedLong("40ng0gr75fko2", 32) ^ -23080369102793982L),
         Double.longBitsToDouble(Long.parseUnsignedLong("p0a7outtttsl", 32) ^ 3706822891478644629L),
         Double.longBitsToDouble(Long.parseUnsignedLong("1c52r1178378s", 32) ^ 3018637741480058140L),
         Double.longBitsToDouble(Long.parseUnsignedLong("723ju5ir9rnmf", 32) ^ 5687622109922975439L),
         Double.longBitsToDouble(Long.parseUnsignedLong("71lqjjqf58jsc", 32) ^ 5708122993441656716L),
         Double.longBitsToDouble(Long.parseUnsignedLong("2dgi9ubna5sjq", 32) ^ -7412280728963845510L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5trvepfrmcpqv", 32) ^ 6840948918795528031L),
         Double.longBitsToDouble(Long.parseUnsignedLong("55mf17ifsacp", 32) ^ 4424451325341608345L),
         Double.longBitsToDouble(Long.parseUnsignedLong("6sa45tksad4bk", 32) ^ 5893107366318477684L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5d3p14mkfpvr8", 32) ^ 1625554436136697704L)
      );
      cU.c();
   }

}
