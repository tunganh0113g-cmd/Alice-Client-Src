package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.Iterator;

public final class dn extends Command {
public dn() {
      String var10001 = "access";
      String var10002 = "Shows ALICE activation status and the activation link.";
      String[] var10003 = new String[2];
      var10003[0] = "activate";
      var10003[1] = "license";
      super(var10001, var10002, var10003);
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.executes(var1x -> {
         this.a();
         return 1;
      });
      var1.then(literal("retry").executes(var1x -> {
         this.b();
         return 1;
      }));
   }

   private void a() {
      int var4 = Math.max(
            Math.max(565583694, 1147360626) / 5 ^ 948799669,
            -267901889
         )
         ^ -658762756;

      while (true) {
         switch (var4) {
            case -308483021:
               fg.i(
                  (boolean)((int)1338685754L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4fou8iftq60o1", 32) ^ 5180204534313714433L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1coj4an6e9f81", 32) ^ 6224647954651987201L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8dcl0almiva4a", 32) ^ 4130540097016670346L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ilmkhmckfh6c", 32) ^ 6248415237650236620L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9fpoffugm3boh", 32) ^ -6334577310030516463L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1mlvn98fhri3c", 32) ^ -6577516833029633940L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("30kh3bukdku4c", 32) ^ 1126501750557800588L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cdkim0q8aancj", 32) ^ 8733137213621362067L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2c0t3fvdg7sn2", 32) ^ 7350898786329424610L)
               );
               var4 = -2078432916 - 1374450471;
               break;
            case -308483020:
            default:
               lF var1 = rg.a();
               Iterator var2 = rg.g(var1).iterator();
               var4 = 1705960942;
               var4 = uQ.i(var4, 1374153188);

               while (true) {
                  switch (var4) {
                     case -1062674995:
                        return;
                     case -1062674994:
                     default:
                        if (var2.hasNext()) {
                           var4 = Math.max(
                                 (-802259815) / 16 * 226447199
                                    ^ -798585120,
                                 -1079040179
                              )
                              + (-403634502);
                        } else {
                           var4 = 499757547 * (-807317495) * (-1640659351)
                              ^ 1939634726
                              ^ 790061456;
                        }
                        break;
                     case -1062674993:
                        nV.e(
                           (boolean)((int)-1434839653L ^ true),
                           (boolean)((int)661050680L ^ true),
                           (boolean)((int)-1848467927L ^ true),
                           (boolean)((int)-1017793703L ^ true),
                           (boolean)((int)91906854L ^ true),
                           (boolean)((int)-967991542L ^ true)
                        );
                        return;
                     case -1062674992:
                        aQ var3 = (aQ)var2.next();
                        this.e(var3);
                        var4 = 1705960942;
                        var4 = uQ.j(var4, -1846778202);
                  }
               }
         }
      }
   }

   private void b() {
      int var3 = 534155104 * -2092433313 * (806521773)
         + (-393110653);
      switch (var3) {
         case -1074066525:
         default:
            eG var1 = tr.d();
            if (var1 != null) {
               var3 = (
                     Math.max((1811572269) - 1327984623 ^ 835051501, 53616216)
                        ^ -2140405692
                  )
                  - -1730815247;
            } else {
               var3 = (-838754884 ^ 475214318 ^ -661895875 ^ -542010273)
                  + (-1059092939)
                  - (-2119584579);
            }

            while (true) {
               switch (var3) {
                  case 346377894:
                  default:
                     if (tr.b() != vI.e) {
                        var3 = (-838754884 ^ 475214318 ^ -661895875 ^ -542010273)
                           + (-1059092939)
                           - (-2119584579);
                     } else {
                        var3 = -1565138848;
                        var3 = uQ.q(var3, -2126690335);
                     }
                     break;
                  case 346377895:
                     throw null;
                  case 346377896:
                     this.warning("ALICE access is starting or unavailable; no running coordinator can retry yet.");
                     return;
                  case 346377897:
                     lF var2 = rg.c(var1, tr.b());
                     if (!c(var2)) {
                        var3 = -974905757;
                        var3 = uQ.s(var3, -1778287123);
                     } else {
                        var3 = -472407113;
                        var3 = uQ.r(var3, -2024410387);
                     }

                     switch (var3) {
                        case -536223382:
                           ja.a();
                           return;
                        case -536223381:
                        default:
                           this.warning("Retry is not available for the current access status.");
                           this.a();
                           return;
                        case -536223380:
                           var1.h();
                           this.info(d());
                           this.a();
                           return;
                     }
               }
            }
         case -1074066524:
            nQ.a();
            GrimCombatCoordinator.pp$2ef9c39d$serverChargeAtLastAttack();
      }
   }

   public static boolean c(lF var0) {
      int var1 = (-701417126 - 1086192990 ^ -217265686) / (15)
         ^ -905473326
         ^ -607831729;

      while (true) {
         int var10000;
         switch (var1) {
            case 387448822:
               return (boolean)(0);
            case 387448823:
               if (var0.a() != ub.c) {
                  var1 = (-1666435348 + (-2034193938))
                        / (10)
                        * 67139537
                        * -767750379
                     + (-1855276177);
               } else {
                  var1 = 558035978;
                  var1 = uQ.l(var1, -759919688);
               }
               continue;
            case 387448824:
               var10000 = 0;
               var1 = 1109854205 ^ 2093459093 ^ -616111039;
               break;
            case 387448825:
               if (var0.a() == ub.l) {
                  var1 = 558035978;
                  var1 = uQ.p(var1, 126100623);
               } else {
                  var1 = -1649826084;
                  var1 = uQ.o(var1, 1871217138);
               }
               continue;
            case 387448826:
            default:
               if (var0 != null) {
                  var1 = (
                        1473099864 - 1258492643 + -1263055534
                           ^ 442499965
                           ^ 1872381536
                     )
                     - -1654409252;
               } else {
                  var1 = (1320465247 - (-812881436)) / (16) + (254114655);
               }
               continue;
            case 387448827:
               var10000 = 1;
               var1 = 1109854205 ^ 2093459093 ^ -616111039;
               break;
            case 387448828:
               if (var0.a() != ub.j) {
                  var1 = 456552557;
                  var1 = uQ.n(var1, 1258521835);
               } else {
                  var1 = 558035978;
                  var1 = uQ.m(var1, 1794444239);
               }
               continue;
            case 387448829:
               rZ.values();
               sk.r(
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)-957530229L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)-44830357L ^ true)
               );
               var1 = ((-963318555) - (1773744423) + (1211027734) - (-142750908))
                     * -1367028045
                  - (-571327881);
               continue;
            case 387448830:
               if (var0.f() != vI.e) {
                  var1 = 1320465247;
                  var1 = uQ.k(var1, -325201356);
               } else {
                  var1 = Math.max(
                           1465021169 / (6) - (-1257342049), 975227838
                        )
                        / 10
                     + 237297599;
               }
               continue;
         }

         switch (var1) {
            case -442088152:
               throw null;
            case -442088151:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static String d() {
      return "Retry requested; it may be ignored if access status changes before processing.";
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void e(aQ var1) {
      int var2 = 956612307;
      var2 = uQ.h(var2, -97768692);

      while (true) {
         switch (var2) {
            case -2048001676:
               pq.j(Double.longBitsToDouble(Long.parseUnsignedLong("dmabubv3mg6ns", 32) ^ -7266137573953103108L));
               sZ.a(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  (boolean)(1)
               );
               var2 = -1331298992;
               var2 = uQ.a(var2, -30796202);
               break;
            case -2048001675:
               return;
            case -2048001674:
               this.info(var1.b());
               var2 = -730003290;
               var2 = uQ.e(var2, -1993984228);
               break;
            case -2048001673:
               this.warning(var1.b());
               var2 = -730003290;
               var2 = uQ.f(var2, 777740045);
               break;
            case -2048001672:
            default:
               switch (<unrepresentable>.a[var1.a().ordinal()]) {
                  case 1:
                     var2 = -1188495735;
                     var2 = uQ.b(var2, 1663292654);
                     continue;
                  case 2:
                     var2 = 289399664;
                     var2 = uQ.c(var2, 845292252);
                     continue;
                  case 3:
                     var2 = 1190770297;
                     var2 = uQ.d(var2, -1066195448);
                     continue;
                  default:
                     var2 = Math.max(
                           Math.max(-730003290 ^ 1847951024, 377337854),
                           1312205707
                        )
                        ^ -874818818;
                     continue;
               }
            case -2048001671:
               this.error(var1.b());
               var2 = -730003290;
               var2 = uQ.g(var2, -639421360);
         }
      }
   }

}
