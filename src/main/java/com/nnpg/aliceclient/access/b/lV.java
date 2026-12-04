package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BaseDiggerBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.sketch.SketchDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.utils.DamageUtils;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;
import net.minecraft.client.gui.DrawContext;

public final class lV extends Widget {
   private static final int a = 7;
   private static final int b = 6;
   private static final int c = 10;
   private static final int d = 2;
   private final DoubleSupplier e;
   private final DoubleConsumer f;
   private final double g;
   private final double h;
   private final int i;
   private boolean j;
   private double k;
public lV(DoubleSupplier var1, double var2, double var4, int var6, DoubleConsumer var7) {
      this.e = Objects.requireNonNull(var1, "value");
      this.f = Objects.requireNonNull(var7, "onSet");
      this.g = Math.min(var2, var4);
      this.h = Math.max(var2, var4);
      this.i = Math.max(0, var6);
   }

   private int a() {
      return Math.max(1, this.width - (7));
   }

   private double b(double var1) {
      return nQ.f(var1, this.x, this.width, this.g, this.h);
   }

   public double c(double var1) {
      return nQ.g(var1, this.x, this.width, this.g, this.h, this.i);
   }

   public static double d(double var0, int var2, int var3) {
      return nQ.e(var0, var2, var3);
   }

   public boolean e() {
      return this.j;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var8 = -1228999013;
      var8 = rF.y(var8, 1661987148);

      while (true) {
         switch (var8) {
            case 394371934:
               if (!this.isHovered(var1, var3)) {
                  var8 = 169294191;
                  var8 = rF.u(var8, -90597948);
               } else {
                  var8 = -1316391028;
                  var8 = rF.t(var8, -1539333690);
               }
               break;
            case 394371935:
            default:
               if (var5 == 0) {
                  var8 = Math.max(
                        (-378793377) * 1689002361 / (12), 1068177929
                     )
                     - (673805995);
               } else {
                  var8 = 169294191;
                  var8 = rF.s(var8, 47245706);
               }
               break;
            case 394371936:
               this.j = (boolean)(1);
               double var6 = this.b(this.e.getAsDouble());
               if (Math.abs(var1 - var6) <= Double.longBitsToDouble(Long.parseUnsignedLong("5lgtb0um2qm8b", 32) ^ 1933076714513848587L)) {
                  var8 = 1485346813;
                  var8 = rF.w(var8, 2023926910);
               } else {
                  var8 = -1408802539;
                  var8 = rF.v(var8, 84366795);
               }

               while (true) {
                  switch (var8) {
                     case 2086539406:
                        bt.a();
                        var8 = 1599760828;
                        var8 = rF.r(var8, 63521563);
                        break;
                     case 2086539407:
                        this.k = Double.longBitsToDouble(Long.parseUnsignedLong("75pjn0qsln4ir", 32) ^ 8279435835730530907L);
                        this.f.accept(this.c(var1));
                        var8 = -2085027098;
                        var8 = rF.x(var8, -140951609);
                        break;
                     case 2086539408:
                        return (boolean)((int)-5545179L ^ true);
                     case 2086539409:
                     default:
                        this.k = var1 - var6;
                        var8 = (
                                 (-2085027098) * -203628587
                                    + -510157814
                                    - (-105649292)
                              )
                              / 15
                           + (1950078370);
                  }
               }
            case 394371937:
               jI.e(
                  (boolean)((int)2058128623L ^ true),
                  (boolean)(0),
                  (boolean)((int)-1657197820L ^ true),
                  (boolean)(1),
                  -1,
                  1000,
                  Long.parseUnsignedLong("auvu5baa6umqe", 32) ^ -5800700802201855156L,
                  Long.parseUnsignedLong("dfagjlsu7c5fv", 32) ^ 2906488966159657479L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ehfno68b76k6m", 32) ^ 2925923801939267798L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8m6ek94t6o3p1", 32) ^ 3817315570151067425L)
               );
               lo.f(-1, Double.longBitsToDouble(Long.parseUnsignedLong("93rtrl79ftnor", 32) ^ -3329361161446564069L));
               var8 = 181773372;
               var8 = rF.q(var8, -2078643042);
               break;
            case 394371938:
               return false;
         }
      }
   }

   @Override
   public boolean mouseDragged(double var1, double var3, int var5) {
      int var6 = -345179330 + (-1009094569) - 1782327942;

      while (true) {
         switch (var6) {
            case 1158365455:
            default:
               if (!this.j) {
                  var6 = Math.max(
                        625363294 * -1645216995 / (6), 637756402
                     )
                     + 520609056;
               } else {
                  var6 = -1876111454;
                  var6 = rF.g(var6, -868659329);
               }
               break;
            case 1158365456:
               this.f.accept(this.c(var1 - this.k));
               return (boolean)((int)-390529540L ^ true);
            case 1158365457:
               nQ.x(
                  Double.longBitsToDouble(Long.parseUnsignedLong("lbos87sqavop", 32) ^ 5381551149417856793L),
                  -7,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("d3eo415ium3ua", 32) ^ -3334066660726599734L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9snbp14rj3a26", 32) ^ -2423647943967791034L)
               );
               v.a();
               var6 = -1923277371;
               var6 = rF.f(var6, 703568840);
               break;
            case 1158365458:
               return (boolean)((int)1318613757L ^ true);
         }
      }
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      int var6 = 839333593;
      var6 = rF.j(var6, 874950887);

      while (true) {
         switch (var6) {
            case 1362716327:
               this.j = (boolean)(0);
               this.k = Double.longBitsToDouble(Long.parseUnsignedLong("eer4csmgdta09", 32) ^ -1770885635589101559L);
               return (boolean)(1);
            case 1362716328:
            default:
               if (!this.j) {
                  var6 = 1085977341;
                  var6 = rF.i(var6, 1125883728);
               } else {
                  var6 = 1525523117;
                  var6 = rF.h(var6, -2125351039);
               }
               break;
            case 1362716330:
               pc.l(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0)
               );
               wa.j(Long.parseUnsignedLong("5auknjkftvhg", 32) ^ -192481316921343543L);
            case 1362716329:
               return (boolean)(0);
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var13 = 1950366387;
      var13 = rF.p(var13, -465457294);
      double var5;
      int var7;
      int var8;
      int var9;
      switch (var13) {
         case 473537851:
            throw null;
         case 473537852:
         default:
            var5 = this.b(this.e.getAsDouble());
            if (var4.sketch()) {
               var13 = -299664640;
               var13 = rF.k(var13, 1149874925);
            } else {
               var13 = (-1351915600) / 3 + (-1116660815);
            }

            switch (var13) {
               case -1567299348:
                  var7 = this.y + (this.height - 2) / (2);
                  var8 = 1;
                  GuiDraw.roundedRect(var1, this.x, var7, this.width, 2, var8, var4.moduleOff());
                  var9 = (int)Math.round(var5 - this.x);
                  if (var9 > 0) {
                     var13 = (1202058548 + (-1317664617)) / 9
                           + (-1249649034)
                           + (-1812127952)
                        ^ -1123071276;
                  } else {
                     var13 = -1687421760;
                     var13 = rF.l(var13, 1402700078);
                  }
                  break;
               case -1567299347:
               default:
                  this.f(var1, var2, var3, var4, var5);
                  return;
               case -1567299346:
                  as.H((boolean)(1), (boolean)((int)1220399207L ^ true), (boolean)(1));
                  jn.y(0, 12);
                  return;
            }
      }

      while (true) {
         switch (var13) {
            case -172771396:
            default:
               GuiDraw.roundedRect(var1, this.x, var7, var9, 2, var8, var4.accent());
               var13 = Math.max(
                     Math.max(-1687421760 ^ -197792707, 764711932), 1823790963
                  )
                  - (2041207103);
               break;
            case -172771395:
               sC.Q(-1, 1);
               tm.a();
               var13 = (731742609) - 1909517792 - -1403863892;
               break;
            case -172771394:
               int var10 = (int)Math.round(var5 - Double.longBitsToDouble(Long.parseUnsignedLong("6m6usp87bnmqi", 32) ^ 3105193228483943250L));
               var10 = Math.max(this.x, Math.min(var10, this.x + this.width - (7)));
               int var11 = this.y + (this.height - 7) / 2;
               if (!this.isHovered(var2, var3)) {
                  var13 = (-1060462715)
                     + -2116764617
                     - (1657034607)
                     + -1777620844
                     - (-666973704);
               } else {
                  var13 = -95893963;
                  var13 = rF.m(var13, 314754270);
               }

               while (true) {
                  int var10000;
                  switch (var13) {
                     case -1649941785:
                        var10000 = 1;
                        var13 = -562060359;
                        var13 = rF.n(var13, -1018962538);
                        break;
                     case -1649941784:
                        var10000 = 0;
                        var13 = (
                              -562060359 * (913715281) - 366003681 ^ -188677322
                           )
                           + (730818204);
                        break;
                     case -1649941783:
                     default:
                        if (this.j) {
                           var13 = -165988793
                              + -800509302
                              + (945180995)
                              - (1628624685);
                        } else {
                           var13 = Math.max(
                                 (220159299) * 505580297 * 1778235601 * (1115901423), -1262287744
                              )
                              ^ 2066659821;
                        }
                        continue;
                     case -1649941782:
                        DamageUtils.Model.values();
                        return;
                  }

                  switch (var13) {
                     case 1943739193:
                        ed.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("e3f5695kj2qrf", 32) ^ -6792371303753880721L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("92kq6ocnos8gq", 32) ^ -7974952711012605414L),
                           100.0
                        );
                        fI.o(
                           false,
                           (boolean)(1),
                           (boolean)((int)1833170041L ^ true),
                           -3,
                           Long.parseUnsignedLong("fr9lrse9qo9fg", 32) ^ -169241349870311952L,
                           10,
                           Long.parseUnsignedLong("c3v7sc58inal6", 32) ^ -4468419235354531164L,
                           Long.parseUnsignedLong("3b3nm9h6554j9", 32) ^ -3859292738261521002L,
                           1,
                           Long.parseUnsignedLong("eg67m8pnvpjmg", 32) ^ 1722356075082232098L
                        );
                        return;
                     case 1943739194:
                     default:
                        int var12 = var10000;
                        if (var12 != 0) {
                           var13 = 1289268639 * (-599441979) - 1060339283;
                        } else {
                           var13 = -423689153;
                           var13 = rF.o(var13, -1133337082);
                        }
                  }

                  while (true) {
                     switch (var13) {
                        case -188481529:
                           return;
                        case -188481528:
                        default:
                           GuiDraw.roundedRect(var1, var10, var11, 7, 7, 3, var4.accent());
                           GuiDraw.roundedRect(
                              var1,
                              var10 + 1,
                              var11 + (1),
                              5,
                              5,
                              2,
                              -855308
                           );
                           var13 = 2076834243 - (-2029651524);
                           break;
                        case -188481527:
                           GuiDraw.roundedRect(
                              var1, var10, var11, 7, 7, 3, -855308
                           );
                           var13 = 2076834243 - -2029651524;
                           break;
                        case -188481526:
                           iD.f(
                              (boolean)(1),
                              31,
                              1,
                              3,
                              1,
                              -1,
                              -1,
                              2,
                              0,
                              100,
                              255
                           );
                           au.c(1, (boolean)(0));
                           var13 = Math.max((-1642625229) * (-99559815), 2053207778)
                              - -2052612325
                              - (2132134482)
                              - 803139411;
                     }
                  }
               }
         }
      }
   }

   private void f(DrawContext var1, int var2, int var3, GuiTheme var4, double var5) {
      int var15 = 1677106532;
      var15 = rF.e(var15, -1748736103);
      int var7;
      int var8;
      int var9;
      int var10;
      switch (var15) {
         case 1874260583:
            bI.values();
            ey.a();
            return;
         case 1874260584:
         default:
            var7 = 6;
            var8 = this.y + (this.height - var7) / 2;
            int[] var10000 = new int[3];
            var10000[0] = this.width;
            var10000[1] = var7;
            var10000[2] = this.x;
            var9 = Wobble.seed(var10000);
            HudDraw.roundedRect(var1, this.x, var8, this.width, var7, var7 / (2), var4.moduleOff());
            var10 = (int)Math.round(var5 - this.x);
            if (var10 > 0) {
               var15 = Math.max((1600472190) / (5), -1455753912)
                  ^ -1780599899;
            } else {
               var15 = 1415352725 * (-1896583453)
                  + 1506769179
                  + 810802440;
            }
      }

      while (true) {
         switch (var15) {
            case -2033552574:
               SketchDraw.outline(
                  var1,
                  this.x,
                  var8,
                  this.width,
                  var7,
                  var7 / Float.intBitsToFloat(1073741824),
                  var4.text(),
                  Float.intBitsToFloat(1061158912),
                  var9
               );
               float var11 = Float.intBitsToFloat(1092616192);
               float var12 = (float)Math.max(
                  this.x + var11 / Float.intBitsToFloat(1073741824),
                  Math.min(var5, this.x + this.width - var11 / Float.intBitsToFloat(1073741824))
               );
               float var13 = this.y + this.height / Float.intBitsToFloat(1073741824);
               if (!this.isHovered(var2, var3)) {
                  var15 = Math.max(
                        -1909116813 - -1314124015, 1066789351
                     )
                     + (-31963167);
               } else {
                  var15 = (-573145957) * -332360871 - -1974918746 - -1036583048;
               }

               while (true) {
                  int var25;
                  switch (var15) {
                     case 1034826181:
                        var25 = 1;
                        var15 = ((1688724226) + 309495265 + -2147212143)
                              * (-1010165233)
                           - -2113409215;
                        break;
                     case 1034826182:
                        ma.e(
                           (boolean)((int)-1329371072L ^ true),
                           (boolean)(1),
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(1),
                           (boolean)(0)
                        );
                        return;
                     case 1034826183:
                        var25 = 0;
                        var15 = 1688724226;
                        var15 = rF.b(var15, -67429083);
                        break;
                     case 1034826184:
                     default:
                        if (this.j) {
                           var15 = (-573145957) * -332360871
                              - -1974918746
                              - (-1036583048);
                        } else {
                           var15 = -649462346 - (-1684288529);
                        }
                        continue;
                  }

                  switch (var15) {
                     case 212345482:
                        mJ.i(
                           -1,
                           8,
                           0,
                           8,
                           0,
                           1,
                           -1,
                           1,
                           -1
                        );
                        return;
                     case 212345483:
                     default:
                        int var14 = var25;
                        if (var14 != 0) {
                           var15 = (-982298015 - -866892431)
                                 / 9
                              + (-1816557001);
                        } else {
                           var15 = -2009812429;
                           var15 = rF.c(var15, 1077800983);
                        }
                  }

                  label48:
                  while (true) {
                     switch (var15) {
                        case -1829379845:
                           BaseDiggerBridge.blocksHeldMining();
                        case -1829379844:
                           break label48;
                        case -1829379843:
                        default:
                           HudDraw.roundedRect(
                              var1,
                              Math.round(var12 - var11 / Float.intBitsToFloat(1073741824)) + (1),
                              Math.round(var13 - var11 / Float.intBitsToFloat(1073741824)) + (1),
                              (int)var11,
                              (int)var11,
                              (int)var11 / 2,
                              var4.text()
                           );
                           var15 = -2009812429;
                           var15 = rF.d(var15, 1800798920);
                     }
                  }

                  SketchDraw.ellipse(
                     var1,
                     var12,
                     var13,
                     var11 / Float.intBitsToFloat(1073741824),
                     var11 / Float.intBitsToFloat(1073741824),
                     -1,
                     var4.text(),
                     Float.intBitsToFloat(1061997773),
                     var9 + 1
                  );
                  return;
               }
            case -2033552572:
               qk.c(Double.longBitsToDouble(Long.parseUnsignedLong("680acbftfqk7g", 32) ^ 2594438818278756592L));
            case -2033552573:
            default:
               HudDraw.roundedRect(var1, this.x, var8, Math.min(this.width, var10), var7, var7 / 2, var4.moduleOn());
               var15 = 2110535575;
               var15 = rF.a(var15, -2072079325);
         }
      }
   }

}
