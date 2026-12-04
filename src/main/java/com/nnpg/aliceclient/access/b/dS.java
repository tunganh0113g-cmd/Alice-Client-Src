package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.fallback.RotationFallback;
import java.lang.System.Logger.Level;

public final class dS {
   public static final double a = 35.0;
   public static final double b = 17.5;
   public static final double c = 7.0;
   public static final double d = 3.5;
   private double e;
   private double f;
   private static volatile boolean g;
public kY a(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      double var15 = e(
         g(var5 - var1),
         this.e,
         var9,
         Math.min(var11, Double.longBitsToDouble(Long.parseUnsignedLong("9e7b04c0gj6eg", 32) ^ -2928219216751781424L)),
         Double.longBitsToDouble(Long.parseUnsignedLong("31j43d9p14evb", 32) ^ 8129141820607314923L),
         Double.longBitsToDouble(Long.parseUnsignedLong("2tupsl131tnd5", 32) ^ -3380862638700289446L),
         Double.longBitsToDouble(Long.parseUnsignedLong("7j3qn3bsaj0ds", 32) ^ 459552863615876675L),
         Long.parseUnsignedLong("2lppjfj2vn0gl", 32) ^ 7036430376208466452L
      );
      double var17 = e(
         h(
               var7,
               Double.longBitsToDouble(Long.parseUnsignedLong("d19g7ad16mskb", 32) ^ 1220624290683777675L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2uufuemtjoa6g", 32) ^ 8011761306232957136L)
            )
            - var3,
         this.f,
         var9,
         Math.min(var13, Double.longBitsToDouble(Long.parseUnsignedLong("atk8io4l7vha2", 32) ^ -1233824939560155838L)),
         Double.longBitsToDouble(Long.parseUnsignedLong("cfmvehnsvutah", 32) ^ -8658189465044421295L),
         Double.longBitsToDouble(Long.parseUnsignedLong("2veb0cccnvlqi", 32) ^ -1157459862976735406L)
            - var3
            - var9 * Double.longBitsToDouble(Long.parseUnsignedLong("195vr0uci3fha", 32) ^ 3132248075911937578L),
         Double.longBitsToDouble(Long.parseUnsignedLong("9ljsn5h3oa0td", 32) ^ -2695097423058631763L)
            - var3
            + var9 * Double.longBitsToDouble(Long.parseUnsignedLong("78eamnb2lg0a2", 32) ^ 5465494982965592386L),
         Long.parseUnsignedLong("959qed7ok4jtq", 32) ^ -2745487983236460613L
      );
      return new kY(
         (float)var1,
         (float)var3,
         (float)(var1 + var15),
         (float)h(
            var3 + var17,
            Double.longBitsToDouble(Long.parseUnsignedLong("2i9em8cp818sq", 32) ^ -1624860193940528230L),
            Double.longBitsToDouble(Long.parseUnsignedLong("elsl5jm0ipoit", 32) ^ -6150749832673959331L)
         )
      );
   }

   public void b(kY var1) {
      this.e = g((double)var1.c - var1.a);
      this.f = (double)var1.d - var1.b;
   }

   public boolean c(double var1) {
      int var3 = Math.max(759621791 + 1061475001 - -757421568, -1890527295)
         ^ -1761475472;

      int var10000;
      label25:
      while (true) {
         switch (var3) {
            case 246617384:
            default:
               if (Math.abs(this.e) <= var1 * Double.longBitsToDouble(Long.parseUnsignedLong("546qck1ebdhj9", 32) ^ 7925012220922480233L)) {
                  var3 = -488421636;
                  var3 = kg.c(var3, 22719253);
               } else {
                  var3 = 1754715877;
                  var3 = kg.b(var3, 941631885);
               }
               break;
            case 246617385:
               var10000 = 1;
               var3 = -2142476889;
               var3 = kg.f(var3, -247188374);
               break label25;
            case 246617386:
               if (Math.abs(this.f) <= var1 * Double.longBitsToDouble(Long.parseUnsignedLong("boc9q97jri2qk", 32) ^ -8948306895513777324L)) {
                  var3 = 1710508663;
                  var3 = kg.e(var3, -1396003175);
               } else {
                  var3 = 1754715877;
                  var3 = kg.d(var3, 1723099944);
               }
               break;
            case 246617387:
               var10000 = 0;
               var3 = 1525621394 - -489931519;
               break label25;
            case 246617388:
               aX.n(
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)667106408L ^ true),
                  (boolean)((int)1400735285L ^ true),
                  (boolean)(0),
                  -3,
                  -1,
                  1
               );
               var3 = 1565178081;
               var3 = kg.a(var3, 807916848);
         }
      }

      switch (var3) {
         case 2015552913:
         default:
            return (boolean)var10000;
         case 2015552914:
            wk.h(10);
            return (boolean)(0);
      }
   }

   public void d() {
      this.e = Double.longBitsToDouble(Long.parseUnsignedLong("e67lrvl02ssg3", 32) ^ -2081019281420684797L);
      this.f = Double.longBitsToDouble(Long.parseUnsignedLong("aif5o1b1spcqm", 32) ^ -6251919826322934954L);
   }

   private static double e(double var0, double var2, double var4, double var6, double var8, double var10, double var12, long var14) {
      int var17 = -1968626241 + (-2016242249) - -1073991366 + (-1673900948)
         ^ -1955773679
         ^ 1796977471;

      while (true) {
         switch (var17) {
            case 248456837:
               double var10000;
               try {
                  var10000 = RotationFallback.axisStep(var0, var2, var4, var6, var8, var10, var12);
               } catch (NoClassDefFoundError var18) {
                  var17 = (Math.max(356077771, -1695620754) + (-16760891))
                        * (2073556529)
                        * 680270351
                     ^ -1052913673;
                  switch (var17) {
                     case -473726329:
                     default:
return Double.longBitsToDouble(Long.parseUnsignedLong("4u3s2ud50r966", 32) ^ 5696916035078038726L);
                     case -473726328:
                        return Double.longBitsToDouble(Long.parseUnsignedLong("et7pv5gpuld74", 32) ^ -5852921206639250204L);
                  }
               }

               var17 = (-351699225) * (-616233315) - -212970121;
               switch (var17) {
                  case 1002498099:
                     mD.e(Double.longBitsToDouble(Long.parseUnsignedLong("cc7eo3easkrmh", 32) ^ -4170940066886422831L), 1);
                     oY.r(0, (boolean)((int)2109826085L ^ true));
                  case 1002498100:
                  default:
                     return var10000;
               }
            case 248456838:
            default:
               if (if.a()) {
                  var17 = -547676906;
                  var17 = kg.i(var17, 2106521471);
               } else {
                  var17 = -402899358;
                  var17 = kg.h(var17, -1619876970);
               }
               break;
            case 248456839:
               return if.a(var0, var2, var4, var6, var8, var10, var12, var14);
            case 248456840:
               qN.e(Long.parseUnsignedLong("124rq88f8sc5i", 32) ^ -1230461547601342642L);
               dz.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ba2udv1ikfvjf", 32) ^ -8431919410586321297L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2g027k2dv3rin", 32) ^ -7502918224062583209L),
                  -1
               );
               var17 = -1569502989;
               var17 = kg.g(var17, -1329775704);
         }
      }
   }

public static double g(double var0) {
      int var4 = (-2110559547 - (2126136709)) / 2
         ^ 590370625
         ^ 1353934845;

      while (true) {
         switch (var4) {
            case 1916772891:
               ed.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5d67kfr5h5vsh", 32) ^ -1627782439884357743L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3j361ua5sbgv2", 32) ^ 4146902604372624354L)
               );
               var4 = 107058308;
               var4 = kg.l(var4, -742198606);
               break;
            case 1916772892:
            default:
               double var2 = var0 % Double.longBitsToDouble(Long.parseUnsignedLong("bqos3qd1c4vjh", 32) ^ -210257601709834639L);
               if (var2 >= Double.longBitsToDouble(Long.parseUnsignedLong("coaui8s3t9mn8", 32) ^ -8336916870165374232L)) {
                  var4 = (-1573052827 * (1093649765) - (-2098332828))
                        * 2015423297
                     - (692095808);
               } else {
                  var4 = 1186798905;
                  var4 = kg.m(var4, 1791095589);
               }

               while (true) {
                  switch (var4) {
                     case 1895855221:
                     default:
                        var2 -= Double.longBitsToDouble(Long.parseUnsignedLong("cm1lqbjaa8cr2", 32) ^ -8399149134667041950L);
                        var4 = 1186798905;
                        var4 = kg.n(var4, 1353056490);
                        break;
                     case 1895855223:
                        jV.B(
                           (boolean)(0),
                           (boolean)(1),
                           -1,
                           0,
                           0,
                           100,
                           -6,
                           -13543,
                           -1,
                           2,
                           Float.intBitsToFloat(-1082130432)
                        );
                     case 1895855222:
                        var2 += Double.longBitsToDouble(Long.parseUnsignedLong("4fkiio77qfnki", 32) ^ 550796784300449426L);
                        var4 = -802639275
                           + (-782709273)
                           - (-100219887)
                           - 562322912
                           - 351660498;
                        break;
                     case 1895855224:
                        if (var2 < Double.longBitsToDouble(Long.parseUnsignedLong("495h3rrn8f528", 32) ^ -8867407488412576696L)) {
                           var4 = 1291251402 / 6 - -2031424025
                              ^ -186085146;
                        } else {
                           var4 = -802639275;
                           var4 = kg.o(var4, -1138659834);
                        }
                        break;
                     case 1895855225:
                        return var2;
                  }
               }
         }
      }
   }

   private static double h(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

}
