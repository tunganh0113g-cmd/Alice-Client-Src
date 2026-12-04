package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;

public final class C {
   public static final MinecraftClient a = MinecraftClient.getInstance();
   private static final MethodHandle b = a();
   private static final MethodHandle c = b();
private C() {
   }

   private static MethodHandle a() {
      int var6 = 1802860905;
      var6 = pn.A(var6, -2121688755);
      switch (var6) {
         case -473464352:
         default:
            Method[] var0 = ClientPlayerInteractionManager.class.getDeclaredMethods();
            int var1 = var0.length;
            int var2 = 0;
            var6 = -463206230 + -1683691065 + -1243115032;

            label68:
            while (true) {
               Method var3;
               Class[] var4;
               switch (var6) {
                  case 904954967:
                     return null;
                  case 904954968:
                     var3 = var0[var2];
                     var4 = var3.getParameterTypes();
                     if (var3.getReturnType() == void.class) {
                        var6 = 1049886099;
                        var6 = pn.r(var6, 853674521);
                     } else {
                        var6 = -922550268
                              * (1647739193)
                              / (9)
                           - 536054443;
                     }
                     break;
                  case 904954969:
                  default:
                     if (var2 < var1) {
                        var6 = Math.max(-719087937, -1394240925) ^ -523037977;
                     } else {
                        var6 = Math.max(
                              (-319417631 * -34905163 ^ -1416139265)
                                 + (-610683151),
                              -1064411819
                           )
                           - -1969366786;
                     }
                     continue;
                  case 904954970:
                     throw null;
               }

               while (true) {
                  switch (var6) {
                     case -630156721:
                        VisualBridge.chatRestyled();
                     case -630156722:
                        MethodHandle var10000;
                        try {
                           var3.setAccessible((boolean)((int)770962593L ^ true));
                           var10000 = MethodHandles.lookup().unreflect(var3);
                        } catch (IllegalAccessException | RuntimeException var7) {
                           var6 = -1222044200 - -1992806466;
                           switch (var6) {
                              case 770762266:
                              default:
                                 break;
                              case 770762267:
                                 eN.a();
                           }

                           return null;
                        }

                        var6 = 1521052894;
                        var6 = pn.y(var6, 635939607);
                        switch (var6) {
                           case -433213554:
                              fg.g(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4inehl90ue9lb", 32) ^ 8551721796626753195L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2f7nb4bts6eg4", 32) ^ 7478204241757288964L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5ker82br4a9bi", 32) ^ 6501904917689869682L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f8us0etva954d", 32) ^ 3775002163380786317L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("87cc6l4qq99hh", 32) ^ -4345544104128240079L)
                              );
                              return null;
                           case -433213553:
                           default:
                              return var10000;
                        }
                     case -630156720:
                        if (var4[0] == ClientWorld.class) {
                           var6 = -1233072665;
                           var6 = pn.v(var6, -644260818);
                        } else {
                           var6 = -1791271085;
                           var6 = pn.u(var6, -102063648);
                        }
                        break;
                     case -630156719:
                        var6 = -1791271085;
                        var6 = pn.x(var6, 1790813822);
                        break;
                     case -630156718:
                        var2++;
                        var6 = -463206230;
                        var6 = pn.z(var6, -1139372773);
                        continue label68;
                     case -630156717:
                        if (var4[1] != SequencedPacketCreator.class) {
                           var6 = (
                                    (-1395941235) * (509910589) / 3
                                       + (-267697558)
                                 )
                                 * (-223352725)
                              - 1104642396;
                        } else {
                           var6 = 1702260667;
                           var6 = pn.w(var6, 341339202);
                        }
                        break;
                     case -630156716:
                     default:
                        if (var4.length == 2) {
                           var6 = 1292943862;
                           var6 = pn.t(var6, -984275741);
                        } else {
                           var6 = -1791271085;
                           var6 = pn.s(var6, 1908064410);
                        }
                  }
               }
            }
         case -473464351:
            nd.q(
               (boolean)((int)1099939077L ^ true),
               Long.parseUnsignedLong("3p9pl03aicdiu", 32) ^ 4370520241078679134L,
               Long.parseUnsignedLong("3g3mf3rn0f9ip", 32) ^ 4039393647547360859L,
               Long.parseUnsignedLong("9rltiq60ug4t", 32) ^ -355429874901401758L
            );
            cV.values();
            return null;
      }
   }

   private static MethodHandle b() {
      int var5 = (571027115) - (-1112831967) ^ 1446494771;
      switch (var5) {
         case 845833400:
            gp.i(100, 16, 2, -1);
            lo.z(1000, 10);
         case 845833401:
         default:
            Method[] var0 = ClientPlayerInteractionManager.class.getDeclaredMethods();
            int var1 = var0.length;
            int var2 = 0;
            var5 = -1486849462;
            var5 = pn.d(var5, -397092550);

            label65:
            while (true) {
               Method var3;
               switch (var5) {
                  case -562860652:
                     FreecamBridge.isRunning();
                     rR.d(Double.longBitsToDouble(Long.parseUnsignedLong("f5q7af8n52if", 32) ^ -5159076422807811505L));
                     var5 = 2062847109;
                     var5 = pn.b(var5, -2031115741);
                     continue;
                  case -562860651:
                  default:
                     if (var2 < var1) {
                        var5 = 83178642;
                        var5 = pn.e(var5, -683662738);
                     } else {
                        var5 = (684694424) - (-449557633) + -1697112707;
                     }
                     continue;
                  case -562860650:
                     return null;
                  case -562860649:
                     var3 = var0[var2];
                     if (var3.getReturnType() == void.class) {
                        var5 = -1739864045 + (2101948956);
                     } else {
                        var5 = 2143492620 - 158999014 - (-118533946) - (1740942638);
                     }
               }

               while (true) {
                  switch (var5) {
                     case 362084909:
                        throw null;
                     case 362084910:
                        MethodHandle var10000;
                        try {
                           var3.setAccessible((boolean)(1));
                           var10000 = MethodHandles.lookup().unreflect(var3);
                        } catch (IllegalAccessException | RuntimeException var6) {
                           var5 = -1103747206 - -612371888;

                           while (true) {
                              switch (var5) {
                                 case -491375318:
                                 default:
                                    return null;
                                 case -491375317:
                                    iu.D(Double.longBitsToDouble(Long.parseUnsignedLong("2n26nirt1r9dr", 32) ^ -7752709715076995653L));
                                    ct.q(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("9jf7qi6q9f2cb", 32) ^ 2759856175378303371L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8u0ta3h90u0bc", 32) ^ -8141476662743203476L),
                                       15,
                                       1,
                                       2,
                                       2,
                                       100,
                                       0,
                                       1000
                                    );
                                    var5 = -899720774;
                                    var5 = pn.c(var5, 1318180314);
                              }
                           }
                        }

                        var5 = Math.max((-383053934) / (16), -1354260539)
                           ^ -1053456462;
                        switch (var5) {
                           case 1067923273:
                              iu.c(Double.longBitsToDouble(Long.parseUnsignedLong("f15m6gjv94gr7", 32) ^ -3501893385725000857L));
                              hu.b();
                           case 1067923272:
                           default:
                              return var10000;
                        }
                     case 362084911:
                     default:
                        if (var3.getParameterCount() == 0) {
                           var5 = -63819641;
                           var5 = pn.g(var5, -606927200);
                        } else {
                           var5 = 2143492620;
                           var5 = pn.f(var5, -1147456905);
                        }
                        break;
                     case 362084912:
                        var5 = 2143492620;
                        var5 = pn.j(var5, -97210215);
                        break;
                     case 362084913:
                        if (!Modifier.isPrivate(var3.getModifiers())) {
                           var5 = -1208227319;
                           var5 = pn.i(var5, -1022529174);
                        } else {
                           var5 = -98690799;
                           var5 = pn.h(var5, 1227195692);
                        }
                        break;
                     case 362084914:
                        var2++;
                        var5 = -1486849462;
                        var5 = pn.k(var5, -1120595766);
                        continue label65;
                  }
               }
            }
      }
   }

   public static void c(Packet<?> var0) {
      int var2 = -1331436967 / (2) ^ 766132189;
      switch (var2) {
         case -168046865:
            throw null;
         case -168046864:
         default:
            cG.m(var0);
            ClientPlayNetworkHandler var1 = a.getNetworkHandler();
            if (var1 == null) {
               var2 = -343952148 * (-151649521) ^ -1001334867;
            } else {
               var2 = 1673049416 - (622103894) + -342990203;
            }

            switch (var2) {
               case 707955319:
                  var1.sendPacket(var0);
                  return;
               case 707955320:
                  throw null;
               case 707955321:
               default:
                  cG.h("DISPATCH_SKIP", "no-network-handler");
            }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void d(SequencedPacketCreator var0) {
      int var2 = 563635059;
      var2 = pn.J(var2, -1013508429);

      label115: {
         label114:
         while (true) {
            Throwable var10000;
            label107:
            while (true) {
               SequencedPacketCreator var28;
               switch (var2) {
                  case -1065451057:
                     try {
                        var28 = var0;
                     } catch (Throwable var6) {
                        var10000 = var6;
                        var2 = -370358283;
                        var2 = pn.I(var2, 2014451418);
                        switch (var2) {
                           case 1729511767:
                              break label115;
                           case 1729511768:
                           default:
                              break label107;
                        }
                     }

                     var2 = -584731059;
                     var2 = pn.D(var2, -112409009);
                     break;
                  case -1065451056:
                     cG.h("DISPATCH_SKIP", "sequenced-sender-or-world-unavailable");
                     return;
                  case -1065451055:
                  default:
                     if (b != null) {
                        var2 = (164088296)
                              * (-1202428387)
                              * (-932831837)
                              / (10)
                           ^ 976398389;
                     } else {
                        var2 = Math.max(
                              Math.max(-808078143 ^ 1151096225, -1274448026),
                              1313023100
                           )
                           + (1916493140);
                     }
                     continue;
                  case -1065451054:
                     if (a.world == null) {
                        var2 = Math.max(
                              Math.max(-808078143 ^ 1151096225, -1274448026),
                              1313023100
                           )
                           + (1916493140);
                     } else {
                        var2 = Math.max(-1421421658 ^ 205313565, -51895356)
                           + -1013555696;
                     }
                     continue;
                  case -1065451053:
                     try {
                        var28 = var1x -> {
                           Packet var2x = var0.predict(var1x);
                           cG.m(var2x);
                           return var2x;
                        };
                     } catch (Throwable var5) {
                        var10000 = var5;
                        var2 = -370358283;
                        var2 = pn.I(var2, 2014451418);
                        switch (var2) {
                           case 1729511767:
                              break label115;
                           case 1729511768:
                           default:
                              break label107;
                        }
                     }

                     var2 = -584731059;
                     var2 = pn.E(var2, -1126106916);
                     break;
                  case -1065451052:
                     label82: {
                        try {
                           if (cG.g()) {
                              break label82;
                           }
                        } catch (Throwable var3) {
                           var10000 = var3;
                           var2 = -370358283;
                           var2 = pn.I(var2, 2014451418);
                           switch (var2) {
                              case 1729511767:
                                 break label115;
                              case 1729511768:
                              default:
                                 break label107;
                           }
                        }

                        var2 = 962908511;
                        var2 = pn.C(var2, 840136043);
                        continue;
                     }

                     var2 = 1812442743;
                     var2 = pn.B(var2, -752290144);
                     continue;
                  case -1065451051:
                     throw null;
                  case -1065451050:
                     if (a.interactionManager != null) {
                        var2 = Math.max(165575519, 1578752682) + (-2020565023)
                           ^ 634714969;
                     } else {
                        var2 = Math.max(
                              Math.max(-808078143 ^ 1151096225, -1274448026),
                              1313023100
                           )
                           + (1916493140);
                     }
                     continue;
               }

               switch (var2) {
                  case 869073024:
                  default:
                     break;
                  case 869073025:
                     dz.q(100, 1, 10, 11);
                     fH.m(16, 10, 2);
               }

               try {
                  SequencedPacketCreator var7 = var28;
                  b.invoke((ClientPlayerInteractionManager)a.interactionManager, (ClientWorld)a.world, (SequencedPacketCreator)var7);
               } catch (Throwable var4) {
                  var10000 = var4;
                  var2 = -370358283;
                  var2 = pn.I(var2, 2014451418);
                  switch (var2) {
                     case 1729511767:
                        break label115;
                     case 1729511768:
                     default:
                        break label107;
                  }
               }

               var2 = 832038201;
               var2 = pn.F(var2, 1351995679);
               switch (var2) {
                  case 1404598304:
                  default:
                     var2 = 825711522;
                     var2 = pn.G(var2, -365385535);
                     break label114;
                  case 1404598305:
                     jn.g(
                        10,
                        0,
                        -1,
                        (boolean)((int)-1864850895L ^ true),
                        1,
                        -1
                     );
                     ai.d(
                        Double.longBitsToDouble(Long.parseUnsignedLong("1irtqm90k6epm", 32) ^ 6428530792879831862L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5rrqkb8u3undq", 32) ^ 7070462686529543610L),
                        2,
                        6,
                        0,
                        -1,
                        -1,
                        4
                     );
                     return;
               }
            }

            Throwable var1 = var10000;
            if (cG.g()) {
               var2 = 1085870512;
               var2 = pn.H(var2, -1575258250);
               switch (var2) {
                  case -1037473192:
                  default:
                     cG.h("DISPATCH_EXCEPTION", var1.getClass().getName());
                     var2 = (825711522) / 10 + (-2122185460)
                        ^ 89259087;
                     break label114;
                  case -1037473191:
                     hD.f(-6);
                     return;
               }
            } else {
               var2 = 825711522 / (10) + -2122185460 ^ 89259087;
               break;
            }
         }

         switch (var2) {
            case -2093217582:
               py.G(1, -1);
               cB.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9q7q0avjphutp", 32) ^ -7124905339184940103L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("csqu2nck65nt9", 32) ^ -3572547770296115287L)
               );
            case -2093217581:
            default:
               return;
         }
      }

      bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("emidmfemgj0dv", 32) ^ -3118260624677043777L));
      jT.o(
         13,
         Double.longBitsToDouble(Long.parseUnsignedLong("bcj06ldlu9kre", 32) ^ -699176508829936786L),
         1,
         0,
         0
      );
   }

   public static void e() {
      int var1 = (-677908751 ^ -2063371641 ^ -1846411595) - (-1489075717);

      while (true) {
         switch (var1) {
            case 472309958:
               throw null;
            case 472309959:
               try {
                  c.invoke((ClientPlayerInteractionManager)a.interactionManager);
               } catch (Throwable var2) {
                  var1 = -480183438 / (9) ^ 1562061710;
                  switch (var1) {
                     case -1580545918:
                        jV.k(
                           (boolean)(0),
                           0,
                           0,
                           1,
                           2,
                           2,
                           1,
                           3,
                           -1
                        );
                        dz.n(
                           10,
                           -1,
                           3,
                           -1,
                           -3
                        );
                     case -1580545917:
                  }

                  var1 = -1447466311 * -407007801
                     + -1417724156
                     + (1711702570)
                     + -318617122
                     + (1428159215);
                  break;
               }

               var1 = (43072529 - (-1601519262) + 2086363171)
                     * (835195755)
                     / (3)
                  - (43328288);
               break;
            case 472309960:
            default:
               if (c != null) {
                  var1 = 1218651374;
                  var1 = pn.K(var1, 1854043);
               } else {
                  var1 = Math.max(-382602339, 1035893558) - 563583597;
               }
               break;
            case 472309961:
               return;
            case 472309962:
               return;
            case 472309963:
               if (a.interactionManager == null) {
                  var1 = Math.max(-382602339, 1035893558) - (563583597);
               } else {
                  var1 = 8034351;
                  var1 = pn.L(var1, 167456125);
               }
               break;
            case 472309964:
               var1 = -1447466311;
               var1 = pn.M(var1, -423456070);
         }
      }
   }

   public static void f(Entity var0) {
      int var1 = 504287845;
      var1 = pn.a(var1, -290340235);

      while (true) {
         switch (var1) {
            case -473960512:
               c(PlayerInteractEntityC2SPacket.attack(var0, (boolean)((int)635642468L ^ true)));
               return;
            case -473960511:
            default:
               if (var0 == null) {
                  var1 = Math.max(
                        ((-137325809) + (-1525908914)) * -1774462485, -74620594
                     )
                     + -399339915;
               } else {
                  var1 = (630835385 ^ 32733919 ^ -60530999)
                     - -19351226
                     - (-176798807);
               }
               break;
            case -473960510:
               throw null;
            case -473960509:
               return;
         }
      }
   }

   public static void g(boolean var0) {
      int var1 = (827494309 / (6) ^ -147424106) * -1379144467
         + 290049224;

      while (true) {
         switch (var1) {
            case -643036584:
            default:
               if (var0) {
                  var1 = 1829041691;
                  var1 = pn.m(var1, 27969077);
               } else {
                  var1 = 1524441740;
                  var1 = pn.l(var1, 1767898314);
               }
               break;
            case -643036583:
               c(new HandSwingC2SPacket(Hand.MAIN_HAND));
               var1 = Math.max(
                     Math.max(1524441740 / 11, -1711449881) * -1913515875,
                     -2130175575
                  )
                  ^ 389324551;
               break;
            case -643036582:
               return;
            case -643036581:
               return;
         }
      }
   }

   public static int h() {
      int var2 = 555682709;
      var2 = pn.q(var2, 16141433);
      ClientPlayNetworkHandler var0;
      switch (var2) {
         case -2065880420:
            wk.j(
               Float.intBitsToFloat(1120403456),
               -2,
               1,
               (boolean)((int)369173155L ^ true),
               Float.intBitsToFloat(-1052770304),
               Float.intBitsToFloat(1065353216),
               (boolean)((int)-378663878L ^ true),
               6,
               5,
               (boolean)(1),
               Float.intBitsToFloat(-1056964608)
            );
            bX.w(Long.parseUnsignedLong("4os186bd3fjp8", 32) ^ 5507946543148683042L, 0, 1);
            return 2;
         case -2065880419:
         default:
            var0 = a.getNetworkHandler();
            if (var0 != null) {
               var2 = Math.max(1797531856, 1379082102) + 711839101;
            } else {
               var2 = -400536550;
               var2 = pn.o(var2, -458304185);
            }
      }

      while (true) {
         switch (var2) {
            case -1785596340:
               PlayerListEntry var1 = var0.getPlayerListEntry(a.player.getUuid());
               if (var1 != null) {
                  var2 = -1551170744;
                  var2 = pn.p(var2, 935916490);

                  while (true) {
                     switch (var2) {
                        case -1165413748:
                           ua.c(Long.parseUnsignedLong("dip9u8ra3l54i", 32) ^ 2781748720902171502L, Long.parseUnsignedLong("15vii2s3bubdk", 32) ^ 1368621595618127286L);
                           var2 = 1525805304;
                           var2 = pn.n(var2, -622464389);
                           break;
                        case -1165413747:
                        default:
                           return Math.max(0, var1.getLatency());
                     }
                  }
               }

               var2 = Math.max(-400536550, -1103378156) * 1198887047
                  ^ 69810168;
               break;
            case -1785596339:
            default:
               if (a.player != null) {
                  var2 = -840956661 / (12) - -172672975 ^ -1819507542;
               } else {
                  var2 = Math.max(-400536550, -1103378156) * (1198887047)
                     ^ 69810168;
               }
               break;
            case -1785596338:
               return 0;
            case -1785596337:
               ow.m(-1, -4);
               return -1;
         }
      }
   }

}
