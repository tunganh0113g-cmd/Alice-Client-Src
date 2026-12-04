package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class iy {
   private static final Comparator<Method> a = Comparator.comparing(Method::getName).thenComparing(var0 -> Arrays.toString(var0.getParameterTypes()));
private iy() {
   }

   public static List<IListener> a(Object var0, Class<?> var1) {
      int var12 = -1902659446;
      var12 = qr.l(var12, -820144326);

      while (true) {
         switch (var12) {
            case 1229554251:
               GrimCombatCoordinator.claimRotationFreeInventoryEpocoX.n(
                  0,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("5n011knatdubs", 32) ^ 1991753931345557884L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8rg56sfu35vog", 32) ^ 5607165034195255056L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1r9mg3m1uqed8", 32) ^ -6753481766009488984L),
                  2
               );
               var12 = -1509410578;
               var12 = qr.a(var12, -243246045);
               break;
            case 1229554252:
            default:
               ArrayList var2 = new ArrayList();
               HashMap var3 = new HashMap();
               Class var4 = var0.getClass();
               var12 = Math.max(((-974913129) - 1171272924) * 1263961719, -23538355) - (-2137017817)
                  ^ -2081376720;

               label85:
               while (true) {
                  switch (var12) {
                     case 1986063601:
                        if (var4 != var1) {
                           var12 = -2050018582;
                           var12 = qr.d(var12, 498398363);
                        } else {
                           var12 = -1425743311 * (-1029230437) * 931373401
                              + -1127465567
                              - (586433058);
                        }
                        break;
                     case 1986063602:
                        return var2;
                     case 1986063603:
                        throw null;
                     case 1986063604:
                        Method[] var5 = var4.getDeclaredMethods();
                        m(var5);
                        Method[] var6 = var5;
                        int var7 = var6.length;
                        int var8 = 0;
                        var12 = Math.max(646393559, 1425836464)
                              - -1168110433
                              + 838231480
                           ^ 840061099
                           ^ -1177141543;

                        label83:
                        while (true) {
                           Method var9;
                           AliceHandler var10;
                           switch (var12) {
                              case 1196854457:
                                 var9 = var6[var8];
                                 var10 = var9.getAnnotation(AliceHandler.class);
                                 if (var10 != null) {
                                    var12 = (
                                             -1692456821 / 3
                                                + (655593746)
                                          )
                                          * (-2060196305)
                                       - 1101163020;
                                 } else {
                                    var12 = 466543574;
                                    var12 = qr.g(var12, 825804274);
                                 }
                                 break;
                              case 1196854458:
                                 bX.C(
                                    4,
                                    -5,
                                    1,
                                    0,
                                    14
                                 );
                                 var12 = 1256628799;
                                 var12 = qr.b(var12, -976253319);
                                 continue;
                              case 1196854459:
                              default:
                                 if (var8 < var7) {
                                    var12 = -765679723;
                                    var12 = qr.f(var12, 12973978);
                                 } else {
                                    var12 = -2003266302;
                                    var12 = qr.e(var12, 925358217);
                                 }
                                 continue;
                              case 1196854460:
                                 var4 = var4.getSuperclass();
                                 var12 = Math.max(
                                          ((-974913129) - (1171272924)) * (1263961719),
                                          -23538355
                                       )
                                       - -2137017817
                                    ^ -2081376720;
                                 continue label85;
                           }

                           while (true) {
                              switch (var12) {
                                 case -1354010912:
                                    String var11 = c(var9);
                                    if (d(var9, (Set<String>)var3.get(var11))) {
                                       var12 = Math.max((2085651262) + (1966399107), 182955816)
                                          ^ 775798025;
                                    } else {
                                       var12 = Math.max(
                                             Math.max(-1701690211, -813861357) ^ -115270774, -2002849313
                                          )
                                          ^ 310804409;
                                    }

                                    switch (var12) {
                                       case 618271263:
                                          O.c(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2omdhchfeht3r", 32) ^ -7806513434422872965L),
                                             -1.0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a8em5gfhctmsu", 32) ^ -2001069914176169058L),
                                             Float.intBitsToFloat(1065353216),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3a0mp37mbgi0b", 32) ^ -8434440446742607861L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9v6usneskb04i", 32) ^ -2334029283036135278L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7mbvv15rtag8r", 32) ^ 8876593806700790043L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4tq8jcp1r8ggm", 32) ^ 1077789015768580630L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("97kobot5g4jln", 32) ^ 3184902312065912503L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eg03g9jjispnq", 32) ^ -6330811700577671430L),
                                             1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5kg7ktuihc119", 32) ^ -7329339083441437655L)
                                          );
                                       case 618271264:
                                          var3.computeIfAbsent(var11, var0x -> new HashSet<>()).add(var4.getPackageName());
                                          var12 = -810234641
                                                * (282273001)
                                                * -2107713717
                                                * (-1384107769)
                                                * -1294742233
                                             + (1602128772);
                                          continue;
                                       case 618271265:
                                       default:
                                          var12 = (
                                                Math.max(466543574 ^ -2049458401, 2107462562)
                                                   ^ -131426195
                                             )
                                             + 697541397;
                                          continue;
                                    }
                                 case -1354010911:
                                    var2.add(f(var0, var4, var9, var10.priority()));
                                    var12 = 466543574;
                                    var12 = qr.k(var12, -758171146);
                                    break;
                                 case -1354010910:
                                    b(var9);
                                    if (!Modifier.isPrivate(var9.getModifiers())) {
                                       var12 = Math.max(
                                             379122728 * (-1438202979) / (7),
                                             -1811586351
                                          )
                                          ^ 1541928747;
                                    } else {
                                       var12 = -810234641;
                                       var12 = qr.j(var12, -49438308);
                                    }
                                    break;
                                 case -1354010909:
                                 default:
                                    if (!var9.isBridge()) {
                                       var12 = (1934237742) / 15 / 15 + -1362607517;
                                    } else {
                                       var12 = 466543574;
                                       var12 = qr.h(var12, -2012531831);
                                    }
                                    break;
                                 case -1354010908:
                                    var8++;
                                    var12 = Math.max(646393559, 1425836464)
                                          - -1168110433
                                          + 838231480
                                       ^ 840061099
                                       ^ -1177141543;
                                    continue label83;
                                 case -1354010907:
                                    return null;
                                 case -1354010906:
                                    var12 = (
                                          Math.max(466543574 ^ -2049458401, 2107462562)
                                             ^ -131426195
                                       )
                                       + (697541397);
                                    break;
                                 case -1354010905:
                                    if (var9.isSynthetic()) {
                                       var12 = (
                                                Math.max(1982120610, -517741344) * -1612727649
                                                   + (-897152197)
                                             )
                                             * (1356076431)
                                          - 1343178321;
                                    } else {
                                       var12 = -959929844;
                                       var12 = qr.i(var12, -1553543280);
                                    }
                              }
                           }
                        }
                     case 1986063605:
                        if (var4 != Object.class) {
                           var12 = (1532774776)
                              + (-1275323142)
                              - 653903263
                              - (1769292525)
                              + (-143159541);
                        } else {
                           var12 = -1425743311 * -1029230437 * 931373401
                              + (-1127465567)
                              - (586433058);
                        }
                        break;
                     case 1986063606:
                     default:
                        if (var4 != null) {
                           var12 = -858621507;
                           var12 = qr.c(var12, -854799709);
                        } else {
                           var12 = (-1425743311) * (-1029230437) * (931373401)
                              + -1127465567
                              - (586433058);
                        }
                  }
               }
         }
      }
   }

private static String c(Method var0) {
      return var0.getName() + Arrays.toString(var0.getParameterTypes());
   }

   private static boolean d(Method var0, Set<String> var1) {
      int var3 = -1010732756;
      var3 = qr.E(var3, -95306511);

      while (true) {
         switch (var3) {
            case -563452576:
               return (boolean)((int)-255075333L ^ true);
            case -563452575:
               return (boolean)(0);
            case -563452574:
            default:
               if (var1 == null) {
                  var3 = -1182338528 - -618885953;
               } else {
                  var3 = ((-1302657152) + -94466357) / 16 + -476132354;
               }
               break;
            case -563452573:
               int var2 = var0.getModifiers();
               if (!Modifier.isPublic(var2)) {
                  var3 = 2086091531;
                  var3 = qr.D(var3, -1730187146);
               } else {
                  var3 = (805912887 / 14 + (-1184429554)) * (409842467)
                     + 1424946178;
               }

               while (true) {
                  switch (var3) {
                     case -257449234:
                        return (boolean)(1);
                     case -257449233:
                     default:
                        break;
                     case -257449232:
                        rR.a();
                        tr.a();
                        break;
                     case -257449231:
                        return var1.contains(var0.getDeclaringClass().getPackageName());
                  }

                  if (Modifier.isProtected(var2)) {
                     var3 = ((805912887) / 14 + (-1184429554))
                           * 409842467
                        + 1424946178;
                  } else {
                     var3 = (
                           (-932536790) * 1192601037 / (12)
                              ^ -593291174
                        )
                        + (-807344547);
                  }
               }
         }
      }
   }

   public static String e(Class<?> var0) {
      int var3 = (580673385) / 7 * (-442531993) / (4)
         + 1603586773;

      while (true) {
         switch (var3) {
            case 1480961867:
               return e(var0.getComponentType()) + "[]";
            case 1480961868:
               return var0.getName();
            case 1480961869:
               af.w(8);
               var3 = -747709771;
               var3 = qr.z(var3, 1017405598);
               break;
            case 1480961870:
            default:
               if (var0.isArray()) {
                  var3 = -384392892;
                  var3 = qr.A(var3, 1865943105);
               } else {
                  var3 = 106694850 / 13 ^ 1480103056;
               }
               break;
            case 1480961871:
               String var1 = var0.getName();
               String var2 = var0.getPackageName() + ".";
               if (var1.startsWith(var2)) {
                  var3 = -625049820;
                  var3 = qr.C(var3, 2089396033);
               } else {
                  var3 = -1793617327;
                  var3 = qr.B(var3, -633121274);
               }

               while (true) {
                  switch (var3) {
                     case 825028343:
                        throw null;
                     case 825028344:
                        return var1.replace((char)(36), (char)(46));
                     case 825028345:
                     default:
                        var1 = var1.substring(var2.length());
                        var3 = (-1793617327 - (1072340818) ^ -1843965989)
                           + (-1430609032)
                           - 1086943652;
                  }
               }
            case 1480961872:
               if (var0.isPrimitive()) {
                  var3 = (Math.max(-1080199828, -921476366) + 696612136)
                        * 77681483
                        / 3
                     + 1563761346;
               } else {
                  var3 = Math.max(-2143708603, -240587169) / 15 * -1752640877
                     - -1351719018
                     + (-1972183011);
               }
         }
      }
   }

   private static IListener f(Object var0, Class<?> var1, Method var2, final int var3) {
      int var9 = 69863124;
      var9 = qr.p(var9, 199276788);
      switch (var9) {
         case 1552890808:
            gM.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("c4v9jke2rjiem", 32) ^ -176428032981349930L),
               Double.longBitsToDouble(Long.parseUnsignedLong("59rfd0vtkrf57", 32) ^ 6119808087203101863L),
               Double.longBitsToDouble(Long.parseUnsignedLong("830lhr1nivlbi", 32) ^ -9114527152708004494L),
               1
            );
            return null;
         case 1552890809:
         default:
            final MethodHandle var4;
            try {
               var4 = MethodHandles.privateLookupIn(var1, MethodHandles.lookup())
                  .unreflect(var2)
                  .bindTo(var0)
                  .asType(MethodType.methodType(void.class, Object.class));
            } catch (IllegalAccessException var10) {
               var9 = 465252886
                  - 476321059
                  + -1254032793
                  + (-2007656833)
                  - 401141764;

               while (true) {
                  switch (var9) {
                     case 621067733:
                     default:
                        throw new IllegalStateException("Cannot bind event handler " + var2, var10);
                     case 621067734:
                        cJ.values();
                        wk.j(
                           Float.intBitsToFloat(0),
                           10,
                           2,
                           (boolean)((int)-908339327L ^ true),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(-1082130432),
                           (boolean)(0),
                           -5,
                           100,
                           (boolean)(1),
                           Float.intBitsToFloat(1120403456)
                        );
                        var9 = (
                              655497581 * 600389529 / 6 ^ 1104447986
                           )
                           - 285410248;
                  }
               }
            }

            var9 = (-199818230 + (-2035222699)) * -1433480553 + -1729762501;

            while (true) {
               switch (var9) {
                  case -1782505917:
                     final Class var5 = var2.getParameterTypes()[0];
                     Class var6 = var0.getClass();
                     if (var6 == var1) {
                        var9 = (
                              (1999229461 - (610928176)) / 13 * 763385311
                                 ^ -244447447
                           )
                           - 1263419195;
                     } else {
                        var9 = (657465897) / 13 ^ -2043095343;
                     }

                     String var10000;
                     label45:
                     while (true) {
                        switch (var9) {
                           case -2059705080:
                           default:
                              var10000 = var1.getName();
                              var9 = Math.max(
                                    (1807637114 + -64885507) / 4
                                       + 1103309544,
                                    -114036191
                                 )
                                 ^ -761525463;
                              break label45;
                           case -2059705079:
                              wk.g(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8nkarvs066tsd", 32) ^ -5466987321869764723L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3uha6hq4ailli", 32) ^ 9174191493922510514L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5f2tedghpia9s", 32) ^ 6308327482539452732L)
                              );
                              lo.k(2, 256);
                              var9 = 558970290;
                              var9 = qr.m(var9, 646569029);
                              break;
                           case -2059705078:
                              var10000 = var6.getName() + ">" + var1.getName();
                              var9 = 1807637114;
                              var9 = qr.o(var9, 334060885);
                              break label45;
                        }
                     }

                     switch (var9) {
                        case -1993918484:
                        default:
                           String var7 = var10000;
                           final String var8 = var7 + "#" + var2.getName() + "(" + e(var5) + ")";
                           return new IListener() {
@Override
                              public Class<?> getTarget() {
                                 return var5;
                              }

                              @Override
                              public int getPriority() {
                                 return var3;
                              }

                              @Override
                              public void call(Object var1) {
                                 int var3x = Math.max(-451087899 + -1191211950, 573044082)
                                    ^ 1314595012;

                                 while (true) {
                                    switch (var3x) {
                                       case 1820120502:
                                       default:
                                          label26: {
                                             Throwable var10000x;
                                             try {
                                                var4.invokeExact((Object)var1);
                                                break label26;
                                             } catch (RuntimeException | Error var4x) {
                                                var10000x = var4x;
                                                var3x = Math.max(-1971680766 * (-1549494741), -1776793282)
                                                   + (2021328384);
                                             } catch (Throwable var5x) {
                                                var10000x = var5x;
                                                var3x = Math.max(361887397, 1277556190)
                                                   + -351311239;
                                             }

                                             switch (var3x) {
                                                case 926244950:
                                                default:
                                                   Throwable var6x = var10000x;
                                                   throw var6x;
                                                case 926244951:
                                                   Throwable var2x = var10000x;
                                                   throw new IllegalStateException(var2x);
                                                case 926244952:
                                                   qY.f();
                                                   uw.n(
                                                      Float.intBitsToFloat(1073741824),
                                                      Float.intBitsToFloat(0),
                                                      Float.intBitsToFloat(-1090519040),
                                                      12
                                                   );
                                                   return;
                                             }
                                          }

                                          var3x = -1594502126;
                                          var3x = jr.a(var3x, 189535730);
                                          break;
                                       case 1820120503:
                                          return;
                                       case 1820120504:
                                          var3x = 1109424826 * -1377119331 - -963003301;
                                          break;
                                       case 1820120505:
                                          mK.g(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8ugh1nis68mko", 32) ^ -3502074565802829160L),
                                             (boolean)(0),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5kl4b41kl9712", 32) ^ -1899240171521139678L)
                                          );
                                          return;
                                    }
                                 }
                              }

                              @Override
                              public String getName() {
                                 return var8;
                              }

                              @Override
                              public String toString() {
                                 return var8;
                              }

};
                        case -1993918483:
                           throw null;
                     }
                  case -1782505916:
                  default:
                     var9 = -1490306404;
                     var9 = qr.n(var9, 211330660);
                     break;
                  case -1782505915:
                     throw null;
               }
            }
      }
   }

}
