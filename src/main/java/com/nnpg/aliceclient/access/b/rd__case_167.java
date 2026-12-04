package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

public final class rd {
   private static final long a = 50000000L;
   private static int b = -2147483648;
   private static long c;
   private static Supplier<? extends LivingEntity> d;
   private static LivingEntity e;
public static void a(Supplier<? extends LivingEntity> var0) {
      d = var0;
   }

   public static void b(Entity var0) {
      int var1 = Math.max(714386401 * (1620802329), -252110694) + -1923545732;

      while (true) {
         switch (var1) {
            case -1783764619:
            default:
               if (!(var0 instanceof LivingEntity)) {
                  var1 = -880137668 + (-966495477) + (-972822604) + 1035691131;
               } else {
                  var1 = (1725755372 * (1090590819) ^ -2039031636 ^ -2063434157)
                        - -1258688863
                     ^ 806979949;
               }
               break;
            case -1783764618:
               return;
            case -1783764617:
               b = var0.getId();
               c = System.nanoTime();
               return;
            case -1783764616:
               ar.h(2, (boolean)((int)684874489L ^ true), (boolean)((int)-200633551L ^ true));
               ai.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("al1qfeoq23pkv", 32) ^ 1546792366124426911L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5v2jmtbe7up7r", 32) ^ 2272759713055597819L),
                  -7,
                  2,
                  7,
                  1,
                  -6,
                  -1
               );
               var1 = (135017435 + (-1145953405)) * 1231246491 / 6
                  - (-86060725);
         }
      }
   }

   public static void c() {
      b = -2147483648;
      c = Long.parseUnsignedLong("kcu15sivr0bk", 32) ^ 735143572436517236L;
      e = null;
      f = Long.parseUnsignedLong("djo929daduof2", 32) ^ -2746876590777474590L;
   }

   public static LivingEntity d(double var0, long var2) {
      int var11 = -1773246351;
      var11 = dQ.z(var11, 713275730);
      MinecraftClient var4;
      switch (var11) {
         case 984081011:
         default:
            var4 = MinecraftClient.getInstance();
            if (var4.player != null) {
               var11 = 591470123;
               var11 = dQ.m(var11, 1804570896);
            } else {
               var11 = -1462829535;
               var11 = dQ.l(var11, 781141691);
            }
            break;
         case 984081012:
            sZ.E(2);
            br.f(1, (boolean)(1));
            return null;
      }

      while (true) {
         switch (var11) {
            case 188222042:
               long var5 = System.nanoTime();
               if (f != (Long.parseUnsignedLong("8909hr5eshl87", 32) ^ -8898776579056282361L)) {
                  var11 = -114478751;
                  var11 = dQ.p(var11, 652888387);
               } else {
                  var11 = Math.max((1932754451) / (15), 905090991)
                     ^ -1766669441;
               }

               while (true) {
                  double var12;
                  switch (var11) {
                     case -1556065074:
                     default:
                        if (var5 - f >= (Long.parseUnsignedLong("eoaqvts6aekeb", 32) ^ -1428942976417160885L)) {
                           var11 = 1932754451;
                           var11 = dQ.r(var11, -1460175544);
                        } else {
                           var11 = -1763429526;
                           var11 = dQ.q(var11, -782289502);
                        }
                        continue;
                     case -1556065073:
                        var12 = var0 * var0;
                        if (e(var4, e, var12)) {
                           var11 = (246600668)
                              + (1207988999)
                              - (-533492035)
                              + 756621231;
                        } else {
                           var11 = (
                                    (-1519416175) / 12 + 1293864063
                                       ^ -2069988731
                                 )
                                 * -920945045
                              + (-1174761976);
                        }
                        break;
                     case -1556065072:
                        Supplier var7 = d;
                        if (var7 == null) {
                           var11 = -855426628;
                           var11 = dQ.s(var11, 670740704);
                        } else {
                           var11 = Math.max(
                                    Math.max(1760812792 * (1800745925), -1883407251),
                                    2006055326
                                 )
                                 * 1749831135
                              - 1495735411;
                        }

                        LivingEntity var10000;
                        switch (var11) {
                           case 33413677:
                           default:
                              var10000 = null;
                              var11 = 403940155;
                              var11 = dQ.t(var11, 1451160156);
                              break;
                           case 33413678:
                              throw null;
                           case 33413679:
                              var10000 = (LivingEntity)var7.get();
                              var11 = 403940155;
                              var11 = dQ.u(var11, -1325673211);
                        }

                        switch (var11) {
                           case 1600731187:
                              throw null;
                           case 1600731188:
                           default:
                              e = var10000;
                              f = var5;
                              var11 = -1763429526;
                              var11 = dQ.v(var11, -1162246010);
                              continue;
                        }
                     case -1556065071:
                        throw null;
                  }

                  while (true) {
                     switch (var11) {
                        case -1550264368:
                           return null;
                        case -1550264367:
                           return null;
                        case -1550264366:
                           Entity var9 = var4.world.getEntityById(b);
                           if (var9 instanceof LivingEntity) {
                              var11 = Math.max(1579214265, 277063048)
                                    / (2)
                                    * -1632037817
                                 - (379181172)
                                 + 60622341;
                           } else {
                              var11 = 1597139166;
                              var11 = dQ.y(var11, -1389048732);
                           }

                           LivingEntity var37;
                           label101:
                           while (true) {
                              switch (var11) {
                                 case 210253971:
                                    TimerBridge.baseMultiplier();
                                 case 210253973:
                                 default:
                                    LivingEntity var10 = (LivingEntity)var9;
                                    if (e(var4, var10, var12)) {
                                       var11 = (
                                             ((1696729169) - -1772016692) * -2039873819
                                                   + (-659347266)
                                                ^ -1570598409
                                          )
                                          - -1415847515;

                                       while (true) {
                                          switch (var11) {
                                             case -380105062:
                                                AttachmentScope.closed();
                                                var11 = -688811224;
                                                var11 = dQ.k(var11, -1750623643);
                                                break;
                                             case -380105061:
                                             default:
                                                var37 = var10;
                                                var11 = (-1451532676) - 888089889 - (-1363779387);
                                                break label101;
                                          }
                                       }
                                    }

                                    var11 = Math.max(
                                          (1597139166) / 15
                                             + -1961892758
                                             + (-1584742826),
                                          437520747
                                       )
                                       + -644553684;
                                    break;
                                 case 210253972:
                                    var37 = null;
                                    var11 = (-1451532676) - 888089889 - -1363779387;
                                    break label101;
                              }
                           }

                           while (true) {
                              switch (var11) {
                                 case -975843178:
                                 default:
                                    return var37;
                                 case -975843177:
                                    aq.h(-1, 10, (boolean)((int)-384446527L ^ true));
                                    x.n(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("asn0qhcp8no5u", 32) ^ -1263230510326619970L),
                                       -5,
                                       (boolean)(0),
                                       2
                                    );
                                    var11 = (868130852 ^ 1773681396 ^ 1265332526)
                                       - -496291671;
                              }
                           }
                        case -1550264365:
                           throw null;
                        case -1550264364:
                           if (b == (-2147483648)) {
                              var11 = Math.max(
                                    Math.max(
                                       1032509228 - (2060126378) - (1890660267),
                                       -887026186
                                    ),
                                    -59418633
                                 )
                                 - -1368013050;
                           } else {
                              var11 = 2088868864;
                              var11 = dQ.w(var11, -586340669);
                           }
                           break;
                        case -1550264363:
                        default:
                           return e;
                        case -1550264362:
                           if (var5 - c > var2 * (Long.parseUnsignedLong("ci6tqh2enak37", 32) ^ -3955362751794507225L)) {
                              var11 = 1316194988;
                              var11 = dQ.x(var11, -1545550588);
                           } else {
                              var11 = Math.max(637912886 ^ 886255664, 306326109)
                                 - 1866342196;
                           }
                     }
                  }
               }
            case 188222043:
            default:
               if (var4.world == null) {
                  var11 = -1462829535;
                  var11 = dQ.o(var11, -429372125);
               } else {
                  var11 = 231973198;
                  var11 = dQ.n(var11, 1185765575);
               }
               break;
            case 188222045:
               hW.v(4, 0);
            case 188222044:
               e = null;
               f = Long.parseUnsignedLong("eir94uppan88q", 32) ^ -1626603249506475750L;
               return null;
         }
      }
   }

   private static boolean e(MinecraftClient var0, LivingEntity var1, double var2) {
      int var4 = Math.max(
            931938973 * -1706973975 * (-1324947615) / (13),
            115484031
         )
         ^ -1205999576;

      int var10000;
      label45:
      while (true) {
         switch (var4) {
            case -1090532014:
               var10000 = 1;
               var4 = -858755749;
               var4 = dQ.i(var4, 1056543652);
               break label45;
            case -1090532013:
               if (var1.getEntityWorld() == var0.world) {
                  var4 = Math.max(1400727179, -1897315542) + (1803708111);
               } else {
                  var4 = 1678715076;
                  var4 = dQ.g(var4, -107412745);
               }
               break;
            case -1090532012:
               if (var1 != var0.player) {
                  var4 = 402880774 * -923716809 - -1182702347;
               } else {
                  var4 = (1678715076) / (8) - (1255479759) + (-44891635);
               }
               break;
            case -1090532011:
               if (!var1.isRemoved()) {
                  var4 = -727875799;
                  var4 = dQ.d(var4, -1155743560);
               } else {
                  var4 = (1678715076) / (8) - (1255479759) + -44891635;
               }
               break;
            case -1090532010:
               var10000 = 0;
               var4 = -858755749;
               var4 = dQ.j(var4, 1929519220);
               break label45;
            case -1090532009:
            default:
               if (var1 != null) {
                  var4 = -805936895;
                  var4 = dQ.c(var4, 1950999715);
               } else {
                  var4 = 1678715076;
                  var4 = dQ.b(var4, 1956381218);
               }
               break;
            case -1090532008:
               if (var1.isAlive()) {
                  var4 = 616838614;
                  var4 = dQ.f(var4, 1785953719);
               } else {
                  var4 = 1678715076;
                  var4 = dQ.e(var4, -1390012266);
               }
               break;
            case -1090532007:
               as.H((boolean)((int)657008470L ^ true), (boolean)(1), (boolean)((int)527230349L ^ true));
               var4 = -406240374;
               var4 = dQ.a(var4, -1448371686);
               break;
            case -1090532006:
               if (var1.squaredDistanceTo(var0.player) <= var2) {
                  var4 = 1418402307;
                  var4 = dQ.h(var4, -820436757);
               } else {
                  var4 = (1678715076) / 8 - 1255479759 + (-44891635);
               }
         }
      }

      switch (var4) {
         case 1424606550:
            dk.e();
            return (boolean)(1);
         case 1424606551:
         default:
            return (boolean)var10000;
      }
   }

}
