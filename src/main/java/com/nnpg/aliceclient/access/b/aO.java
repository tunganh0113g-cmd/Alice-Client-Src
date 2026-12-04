package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public record aO(List<dL> feet, List<Box> reserved) {
   private final List<dL> a;
   private final List<Box> b;
public aO(List<dL> feet, List<Box> reserved) {
      this.a = feet;
      this.b = reserved;
   }

   public boolean a(List<Box> var1) {
      int var4 = -1853197248 * -1360780269 + 119235076;
      switch (var4) {
         case 1438319300:
         default:
            Iterator var2 = this.b.iterator();
            var4 = Math.max((517838466) / 3 / 15, -1511521676)
               ^ -185920794;

            while (true) {
               switch (var4) {
                  case -196835932:
                     Box var3 = (Box)var2.next();
                     if (R.ai(var3, var1)) {
                        var4 = (-1452478513 - -179065271) * 356564853
                           ^ 557440401
                           ^ 1460392056;
                     } else {
                        var4 = -204699741;
                        var4 = lT.a(var4, 1640114926);
                     }

                     switch (var4) {
                        case -253763115:
                           eM.e(1);
                           NukerBridge.breakCooldown(-8);
                           return (boolean)(1);
                        case -253763114:
                           var4 = Math.max(
                                 517838466 / 3 / 15,
                                 -1511521676
                              )
                              ^ -185920794;
                           continue;
                        case -253763113:
                        default:
                           return (boolean)((int)-237554468L ^ true);
                     }
                  case -196835931:
                     throw null;
                  case -196835930:
                     return (boolean)(0);
                  case -196835929:
                  default:
                     if (var2.hasNext()) {
                        var4 = (1242653048) - 429845454 ^ -1003032562;
                     } else {
                        var4 = 1163009525 - -294002804 - (1653848259);
                     }
               }
            }
         case 1438319301:
            return (boolean)(0);
      }
   }

   public boolean b(BlockPos var1) {
      int var5 = 179703883;
      var5 = lT.g(var5, -1099052180);
      switch (var5) {
         case -885588678:
         default:
            Box var2 = new Box(var1).expand(Double.longBitsToDouble(Long.parseUnsignedLong("fcnq5fke5pl50", 32) ^ -5305445432370080608L));
            Iterator var3 = this.b.iterator();
            var5 = 2103284686;
            var5 = lT.b(var5, 586595903);

            while (true) {
               switch (var5) {
                  case 368475208:
                     return (boolean)((int)-2137246926L ^ true);
                  case 368475209:
                     ai.s(
                        0,
                        1,
                        -1,
                        0,
                        (boolean)((int)-1114168821L ^ true),
                        2,
                        (boolean)(0),
                        2,
                        0,
                        (boolean)(0),
                        2
                     );
                  case 368475207:
                  default:
                     if (var3.hasNext()) {
                        var5 = 485010910 - -616960279 + -733495979;
                     } else {
                        var5 = -2081414835;
                        var5 = lT.c(var5, 587123596);
                     }
                     break;
                  case 368475210:
                     Box var4 = (Box)var3.next();
                     if (var4.intersects(var2)) {
                        var5 = 1707624559;
                        var5 = lT.e(var5, -732013839);
                     } else {
                        var5 = 2053668924;
                        var5 = lT.d(var5, 1303645702);
                     }

                     switch (var5) {
                        case -2038620767:
                        default:
                           return (boolean)((int)1153769935L ^ true);
                        case -2038620766:
                           var5 = 2103284686;
                           var5 = lT.f(var5, -719503131);
                           break;
                        case -2038620765:
                           return mj.b();
                     }
               }
            }
         case -885588677:
            throw null;
      }
   }

   public boolean c(int var1, int var2) {
      int var13 = Math.max(
            (996110188 - (677797547) ^ 348317680) * (421823315),
            -2110314603
         )
         - -160835264;

      while (true) {
         switch (var13) {
            case 1248419491:
            default:
               if (ln.a()) {
                  var13 = Math.max((-2067177019) / 11, -1285382302)
                     ^ -1096473628;
               } else {
                  var13 = 662879142;
                  var13 = lT.k(var13, 685789390);
               }
               break;
            case 1248419492:
               throw null;
            case 1248419493:
               double[] var14 = R.aj(this.b);
               if (var14 != null) {
                  var13 = 515197675;
                  var13 = lT.m(var13, 22475729);
                  switch (var13) {
                     case -1282775861:
                        ly.G(2, Float.intBitsToFloat(1056964608));
                     case -1282775862:
                     default:
                        Boolean var4 = ln.k(var14, var1, var2);
                        if (var4 != null) {
                           var13 = (-1070994600) / 4
                              + -414595761
                              + 1287785174;
                           switch (var13) {
                              case 605440762:
                                 return VelocityBridge.shouldCancelFishingRod();
                              case 605440763:
                              default:
                                 return var4;
                           }
                        }

                        var13 = 662879142;
                        var13 = lT.n(var13, 346301600);
                  }
               } else {
                  var13 = 662879142;
                  var13 = lT.l(var13, 1672577219);
               }
               break;
            case 1248419494:
               double var3 = var1 * Double.longBitsToDouble(Long.parseUnsignedLong("5c37gbo66tr15", 32) ^ 1602419854163242021L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("3t28bcuatq7d3", 32) ^ 9117831460112113059L);
               double var5 = var3 + Double.longBitsToDouble(Long.parseUnsignedLong("10b9vuocgh5g6", 32) ^ 5771714723666499078L);
               double var7 = var2 * Double.longBitsToDouble(Long.parseUnsignedLong("f1c2ii9dve59d", 32) ^ -5728487937453648595L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("8j15e532bsstl", 32) ^ -3925821485037489227L);
               double var9 = var7 + Double.longBitsToDouble(Long.parseUnsignedLong("9umc1r4188e5k", 32) ^ -2347077061740054348L);
               Iterator var11 = this.b.iterator();
               var13 = 640728808 / 12 * -468290971 ^ 1273191303;

               label71:
               while (true) {
                  Box var12;
                  switch (var13) {
                     case 1321486967:
                        var12 = (Box)var11.next();
                        if (var12.maxX > var3) {
                           var13 = 861555487;
                           var13 = lT.r(var13, 1840167527);
                        } else {
                           var13 = -1571944957;
                           var13 = lT.q(var13, 1030928463);
                        }
                        break;
                     case 1321486968:
                     default:
                        if (var11.hasNext()) {
                           var13 = -1388269231;
                           var13 = lT.p(var13, 1274661229);
                        } else {
                           var13 = 1052089554;
                           var13 = lT.o(var13, 880078068);
                        }
                        continue;
                     case 1321486969:
                        cv.a();
                        return (boolean)kF.h(-1, 0);
                     case 1321486970:
                        return (boolean)((int)-680875041L ^ true);
                  }

                  while (true) {
                     switch (var13) {
                        case 1171535712:
                           if (var12.minZ < var9) {
                              var13 = Math.max(-2044568163 ^ -730155676, 67070716)
                                 + (-210022804);
                           } else {
                              var13 = -1571944957
                                 - (-1494636664)
                                 - -1216379966
                                 - -32464043;
                           }
                           break;
                        case 1171535713:
                           if (var12.maxZ > var7) {
                              var13 = -1293378438;
                              var13 = lT.v(var13, -528045130);
                           } else {
                              var13 = -1571944957;
                              var13 = lT.u(var13, -507684115);
                           }
                           break;
                        case 1171535714:
                           iB.d(
                              Double.longBitsToDouble(Long.parseUnsignedLong("p5qqdpl0p00b", 32) ^ 3704028648807628811L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("juilg9gj5vgr", 32) ^ 718981108983856667L),
                              0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("2jv2j2pfh4id1", 32) ^ 7637070423662938529L)
                           );
                           var13 = (-86711484 / (13) ^ -669430303)
                                 * 2030108327
                              + 1698961642;
                           break;
                        case 1171535715:
                        default:
                           if (var12.minX < var5) {
                              var13 = -1187222142;
                              var13 = lT.t(var13, 1986413097);
                           } else {
                              var13 = -1571944957;
                              var13 = lT.s(var13, 687618133);
                           }
                           break;
                        case 1171535716:
                           var13 = (640728808) / (12) * (-468290971)
                              ^ 1273191303;
                           continue label71;
                        case 1171535717:
                           return (boolean)((int)1592438018L ^ true);
                     }
                  }
               }
         }
      }
   }

   public boolean d(BlockPos var1) {
      int var5 = 1400049413 * (1248476885) ^ 44145593;
      switch (var5) {
         case -187617649:
            GrimCombatCoordinator.combatOwnsCurrentEpocdA.x(-4, 5);
            return eM.m(2, 1);
         case -187617648:
         default:
            Box var2 = new Box(var1);
            Iterator var3 = this.b.iterator();
            var5 = (1988171333 + -296216119 ^ 1661739763) - (103599954);

            while (true) {
               switch (var5) {
                  case 27804585:
                     return (boolean)(0);
                  case 27804586:
                     vE.j(12913, 16, 1);
                  case 27804587:
                  default:
                     if (var3.hasNext()) {
                        var5 = -1412300367;
                        var5 = lT.h(var5, -1410790009);
                     } else {
                        var5 = (
                                 Math.max(1680174412 ^ 420590048, -66454470)
                                    ^ -1546842400
                              )
                              - (529599889)
                           ^ -1094678766;
                     }
                     break;
                  case 27804588:
                     Box var4 = (Box)var3.next();
                     if (var4.intersects(var2)) {
                        var5 = -941995230;
                        var5 = lT.i(var5, 665663585);
                     } else {
                        var5 = Math.max(1114293944, 1636418943) ^ 545314759;
                     }

                     switch (var5) {
                        case 1091113655:
                           ha.b(
                              Double.longBitsToDouble(Long.parseUnsignedLong("5dfr399ucus68", 32) ^ -7584234075895926584L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("d5dltfb6jooec", 32) ^ -7858854489611279924L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("een9r64nsvpqt", 32) ^ -6394764913447803043L)
                           );
                           return (boolean)((int)-529008063L ^ true);
                        case 1091113656:
                           var5 = 1988171333;
                           var5 = lT.j(var5, 1552700427);
                           break;
                        case 1091113657:
                        default:
                           return (boolean)((int)1547435471L ^ true);
                     }
               }
            }
      }
   }

   public List<dL> e() {
      return this.a;
   }

   public List<Box> f() {
      return this.b;
   }

}
