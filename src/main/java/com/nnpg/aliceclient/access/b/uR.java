package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.GameTimerBridge;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.Arrays;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public final class uR {
   private static volatile int[] a;
private uR() {
   }

   public static void a(jX var0) {
      int var3 = 1558616972;
      var3 = sf.V(var3, -59520477);

      while (true) {
         int[] var10000;
         switch (var3) {
            case 2144399888:
               var10000 = null;
               var3 = Math.max(-330879039, -125651726) + -1669001421;
               break;
            case 2144399889:
               var10000 = new int[6];
               var10000[0] = var0.a();
               var10000[1] = var0.b();
               var10000[2] = var0.c();
               var10000[3] = var0.d();
               var10000[4] = var0.e();
               var10000[5] = var0.f();
               var3 = -330879039;
               var3 = sf.P(var3, -139636439);
               break;
            case 2144399890:
               throw null;
            case 2144399891:
            default:
               if (var0 == null) {
                  var3 = (-1219371243 / (3) + (937692579)) / (5)
                     + (2038152789);
               } else {
                  var3 = 27190850;
                  var3 = sf.O(var3, -411231040);
               }
               continue;
         }

         int[] var1;
         int[] var2;
         switch (var3) {
            case -1794653148:
               cg.j(1);
               return;
            case -1794653147:
            default:
               var1 = var10000;
               var2 = a;
               if (var2 == null) {
                  var3 = 1878068179;
                  var3 = sf.Q(var3, -2095578442);
               } else {
                  var3 = (-418045820) * -595799337 - -1651947110 ^ -1447989661;
               }
         }

         while (true) {
            switch (var3) {
               case 1348477726:
                  return;
               case 1348477727:
                  a = var1;
                  var3 = 95314175;
                  var3 = sf.U(var3, 901425946);
                  break;
               case 1348477728:
                  var3 = 71862466 + (1276615261);
                  break;
               case 1348477729:
                  if (!j(var2, var1)) {
                     var3 = 71862466 + (1276615261);
                  } else {
                     var3 = 95314175;
                     var3 = sf.T(var3, 397135256);
                  }
                  break;
               case 1348477730:
                  bI.values();
                  ar.j(Float.intBitsToFloat(0));
                  var3 = 35944967;
                  var3 = sf.N(var3, -1655211219);
                  break;
               case 1348477731:
               default:
                  if (var1 != null) {
                     var3 = 174744652;
                     var3 = sf.S(var3, -1108940920);
                  } else {
                     var3 = 95314175;
                     var3 = sf.R(var3, 446439366);
                  }
            }
         }
      }
   }

   public static void b(int var0, int var1, int var2, int var3, int var4, int var5) {
      int[] var10000 = new int[6];
      var10000[0] = var0;
      var10000[1] = var1;
      var10000[2] = var2;
      var10000[3] = var3;
      var10000[4] = var4;
      var10000[5] = var5;
      a = var10000;
   }

   public static void c() {
      a = null;
   }

   public static boolean d(int var0, int var1, int var2) {
      int var5 = Math.max(186706498 / (11) + -650755512, -2047130998)
         ^ 2036251612;

      while (true) {
         switch (var5) {
            case -1553466478:
            default:
               int[] var3 = a;
               if (var3 == null) {
                  var5 = -58937501;
                  var5 = sf.c(var5, -2048978578);
               } else {
                  var5 = -1537434658;
                  var5 = sf.b(var5, 994155694);
               }

               Boolean var4;
               switch (var5) {
                  case 1651530544:
                  default:
                     return (boolean)((int)-1404074126L ^ true);
                  case 1651530545:
                     var4 = lZ.f(var3, var0, var1, var2);
                     if (var4 != null) {
                        var5 = 255188497;
                        var5 = sf.d(var5, -1343945755);
                     } else {
                        var5 = (
                              (1253090318) * -169851075 * (-534674763)
                                 ^ -1890280671
                           )
                           - 1127270361;
                     }
                     break;
                  case 1651530546:
                     ey.o(
                        -1,
                        2,
                        2,
                        1000,
                        1,
                        Float.intBitsToFloat(1073741824)
                     );
                     gM.i(Float.intBitsToFloat(-1053818880));
                     return (boolean)(1);
               }

               while (true) {
                  int var10000;
                  switch (var5) {
                     case -1883986160:
                        if (var1 <= var3[4] + 1) {
                           var5 = Math.max(
                                 (1569159117 - -1298098716 + (865033315))
                                    / (7),
                                 131366343
                              )
                              + -2015352502;
                        } else {
                           var5 = 930711838;
                           var5 = sf.g(var5, 1125300420);
                        }
                        continue;
                     case -1883986158:
                        if (var1 >= var3[1]) {
                           var5 = -255145805;
                           var5 = sf.f(var5, 2129995256);
                        } else {
                           var5 = 930711838;
                           var5 = sf.e(var5, 1356443075);
                        }
                        continue;
                     case -1883986157:
                     default:
                        return var4;
                     case -1883986156:
                        var10000 = 0;
                        var5 = Math.max(-1297655150, -1956978611)
                           ^ -1984083345
                           ^ -1053851558
                           ^ 1022486019;
                        break;
                     case -1883986155:
                        c.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("dn0088ehqogd4", 32) ^ -1986078349068582492L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("35rkc6kri59sc", 32) ^ 8271577825805510540L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cqvaecotll5ve", 32) ^ -964528544197994514L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b3id0a5rqhksm", 32) ^ 1025026661963846550L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("28s8rbabrbidc", 32) ^ 2625910133639989676L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("193o74v6ovcc4", 32) ^ 1481410669962047876L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a8m8k8c0acumr", 32) ^ -1982405982966875429L)
                        );
                        cR.g(2, 2, (boolean)(1));
                     case -1883986159:
                        var10000 = 1;
                        var5 = Math.max(-1297655150, -1956978611)
                           ^ -1984083345
                           ^ -1053851558
                           ^ 1022486019;
                        break;
                     case -1883986154:
                        if (k(var3, var0, var2)) {
                           var5 = Math.max(129169307 ^ 1289362073, 775680485)
                              - (-1145813520);
                        } else {
                           var5 = (
                                 (930711838 + (-755249419)) * (1745737447)
                                    ^ 1950205441
                              )
                              - 1016067600;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var5) {
                        case -960203101:
                           oY.v(
                              -1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("9sbas9u4j6s5q", 32) ^ -6783163967076077382L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2233va1e7v4nh", 32) ^ 2228295898767528689L),
                              (boolean)((int)221117544L ^ true),
                              0,
                              11,
                              (boolean)(0)
                           );
                           py.k(1, 1);
                           var5 = -1961573807;
                           var5 = sf.a(var5, -828043945);
                           break;
                        case -960203100:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }
            case -1553466477:
               ly.E(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3gshnf45gf9av", 32) ^ 8671179125564089695L),
                  2.0,
                  (boolean)((int)829301494L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ahg2i3b2fglsl", 32) ^ 1670925736681691029L)
               );
               var5 = 2024475930 - (-2145307431) + (-4602233);
         }
      }
   }

   public static boolean e(int var0, int var1, int var2, BlockState var3) {
      int var8 = 600482159;
      var8 = sf.H(var8, 2047577129);
      int[] var4;
      switch (var8) {
         case 834204988:
            vS.x((boolean)(0), (boolean)(1));
         case 834204989:
         default:
            var4 = a;
            if (var4 == null) {
               var8 = (-2124573539 - (-1588917603)) / 12 + (-1841882748);
            } else {
               var8 = -15226033;
               var8 = sf.y(var8, 2117161399);
            }
      }

      while (true) {
         switch (var8) {
            case -1886520742:
            default:
               return (boolean)(0);
            case -1886520741:
               Boolean var5 = lZ.g(var4, var0, var1, var2);
               if (var5 != null) {
                  var8 = -36756013;
                  var8 = sf.z(var8, 1693440760);
               } else {
                  var8 = 900409047 / (3)
                     + -758403262
                     + (1965537185)
                     - (31685635);
               }

               int var6;
               label93: {
                  int var7;
                  switch (var8) {
                     case 1475584637:
                        var7 = var1 - 1;
                        if (k(var4, var0, var2)) {
                           var8 = Math.max(-2087384559 ^ 42369647, 139788587) - 1609130712;
                        } else {
                           var8 = (Math.max(1217759064, 152008418) ^ -932195652)
                                 - (257943909)
                                 - (126356019)
                              ^ -1032192998;
                        }
                        break;
                     case 1475584638:
                        ol.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("2p2jbpv1iac16", 32) ^ 7841729916258562086L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7grhhf2sk16so", 32) ^ -4067259018895123560L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fogr9ighn7e7e", 32) ^ 4342430550686152942L),
                           2,
                           1,
                           -1
                        );
                        ma.c(Long.parseUnsignedLong("2ciicdut99k03", 32) ^ 2759101764473246699L, 2, (boolean)((int)-1952225414L ^ true));
                     case 1475584639:
                     default:
                        var6 = var5;
                        var8 = 1754902336 * (-666166541) / 7
                           + (1908713647)
                           + 1269548881;
                        break label93;
                  }

                  int var10000;
                  label82:
                  while (true) {
                     switch (var8) {
                        case -1469342125:
                        default:
                           if (var7 >= var4[1]) {
                              var8 = 264852420;
                              var8 = sf.A(var8, 130198501);
                           } else {
                              var8 = (Math.max(1217759064, 152008418) ^ -932195652)
                                    - 257943909
                                    - (126356019)
                                 ^ -1032192998;
                           }
                           break;
                        case -1469342124:
                           if (var7 <= var4[4]) {
                              var8 = -1726676148;
                              var8 = sf.B(var8, 342029807);
                           } else {
                              var8 = (Math.max(1217759064, 152008418) ^ -932195652)
                                    - 257943909
                                    - (126356019)
                                 ^ -1032192998;
                           }
                           break;
                        case -1469342123:
                           var10000 = 1;
                           var8 = 766118672;
                           var8 = sf.C(var8, 1636115231);
                           break label82;
                        case -1469342122:
                           var10000 = 0;
                           var8 = Math.max(
                                    766118672 / 16 / 4,
                                    846025753
                                 )
                                 * -1275296633
                              ^ 935774734;
                           break label82;
                        case -1469342121:
                           bX.i(Long.parseUnsignedLong("dd6ma9pa69nsa", 32) ^ -2982849365407375477L);
                           return sZ.v();
                     }
                  }

                  label78:
                  while (true) {
                     switch (var8) {
                        case 224851744:
                           vE.q(
                              3,
                              1,
                              0,
                              -2,
                              127,
                              6,
                              2,
                              3,
                              2
                           );
                           var8 = 318617759 * (357594847) / (12)
                              ^ 524484884;
                           break;
                        case 224851745:
                        default:
                           var6 = var10000;
                           var8 = 1754902336;
                           var8 = sf.D(var8, -1490439246);
                           break label78;
                     }
                  }
               }

               while (true) {
                  int var25;
                  switch (var8) {
                     case -969474865:
                        if (i(var3)) {
                           var8 = -387364947;
                           var8 = sf.G(var8, -1312702333);
                        } else {
                           var8 = -1397374089;
                           var8 = sf.F(var8, -272082124);
                        }
                        continue;
                     case -969474864:
                        var25 = 1;
                        var8 = Math.max(1692847551, 1920971973) + (-491647948);
                        break;
                     case -969474863:
                        var25 = 0;
                        var8 = Math.max(1692847551, 1920971973) + (-491647948);
                        break;
                     case -969474862:
                     default:
                        if (var6 != 0) {
                           var8 = Math.max(Math.max(1563072965, -1736751166), -1928753408)
                              ^ 105836675
                              ^ -1655532151;
                        } else {
                           var8 = -1397374089;
                           var8 = sf.E(var8, 1275302300);
                        }
                        continue;
                     case -969474861:
                        NoRenderBridge.module();
                        return (boolean)((int)-716565174L ^ true);
                  }

                  switch (var8) {
                     case 1429324025:
                     default:
                        return (boolean)var25;
                     case 1429324026:
                        VelocityPlusPlusBridge.shouldCancelFishingRod();
                        G.f(13);
                        return (boolean)((int)1528562199L ^ true);
                  }
               }
            case -1886520740:
               sZ.C();
               var8 = ((-640457599) / (7) + (-1669418681)) / (8)
                  - (1992591508);
         }
      }
   }

   public static boolean f(BlockView var0, BlockPos var1) {
      int var2 = 1591826773;
      var2 = sf.M(var2, -446190015);

      while (true) {
         switch (var2) {
            case -1629461496:
               if (var1 == null) {
                  var2 = -73689337;
                  var2 = sf.L(var2, 651283126);
               } else {
                  var2 = (-210473883) * -555266019
                     ^ -253334746
                     ^ 985228161
                     ^ 260946908;
               }
               break;
            case -1629461495:
               oy.g(Float.intBitsToFloat(1120403456), 0, 1);
               ja.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6j4to1kafd112", 32) ^ -2998350560572832734L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5ah79ha4tdtsc", 32) ^ 6144292572867524492L)
               );
               var2 = 1867034833 - (-1957959143) + 1461157135 + (-1583757195);
               break;
            case -1629461494:
               return e(var1.getX(), var1.getY(), var1.getZ(), var0.getBlockState(var1.down()));
            case -1629461493:
               if (var0 != null) {
                  var2 = -1570097941;
                  var2 = sf.K(var2, -1515795775);
               } else {
                  var2 = (-73689337 * (1581906687) - (-2097916537)) * -531140555
                     - -517258355;
               }
               break;
            case -1629461492:
            default:
               if (a != null) {
                  var2 = 1161417689;
                  var2 = sf.J(var2, 414906538);
               } else {
                  var2 = -73689337;
                  var2 = sf.I(var2, 1844687410);
               }
               break;
            case -1629461491:
               return (boolean)((int)1817457275L ^ true);
         }
      }
   }

   public static byte[] g(int[] var0) {
      int var10 = (
            ((-423275526) - (1068873123)) * (-1827451787) - (-1413988396)
               ^ -417321454
         )
         + (-846430556);

      while (true) {
         switch (var10) {
            case -1353818467:
               int var1 = var0.length / (3);
               int[] var2 = a;
               if (var2 != null) {
                  var10 = (-988902735) - (884414252) + (-620094392);
               } else {
                  var10 = 566666339;
                  var10 = sf.aa(var10, 560029931);
               }

               while (true) {
                  switch (var10) {
                     case 1801555916:
                        return new byte[var1];
                     case 1801555917:
                     default:
                        if (var1 == 0) {
                           var10 = 566666339;
                           var10 = sf.ab(var10, -514315539);
                        } else {
                           var10 = Math.max(
                                 -552912065 ^ 918616961 ^ 1205817383, -749548788
                              )
                              + (-1743862589);
                        }
                        break;
                     case 1801555919:
                        byte[] var3 = lZ.i(var2, var0);
                        if (var3 != null) {
                           var10 = 2061832748;
                           var10 = sf.ad(var10, 1327201296);
                        } else {
                           var10 = 1625011004;
                           var10 = sf.ac(var10, 1230536329);
                        }

                        switch (var10) {
                           case -1652343726:
                              break;
                           case -1652343725:
                           default:
                              return var3;
                           case -1652343724:
                              byte[] var4 = new byte[var1];
                              int var5 = 0;
                              var10 = 2037488397;
                              var10 = sf.ae(var10, -1728125549);

                              label73:
                              while (true) {
                                 int var8;
                                 switch (var10) {
                                    case 1571465763:
                                    default:
                                       if (var5 < var1) {
                                          var10 = -1846984169 + 461443847 + (-1337961208);
                                       } else {
                                          var10 = 1781087337;
                                          var10 = sf.af(var10, 1569788293);
                                       }
                                       continue;
                                    case 1571465764:
                                       return var4;
                                    case 1571465765:
                                       return new byte[0];
                                    case 1571465766:
                                       int var6 = var5 * 3;
                                       int var7 = var0[var6];
                                       var8 = var0[var6 + (1)];
                                       int var9 = var0[var6 + (2)];
                                       if (k(var2, var7, var9)) {
                                          var10 = -1283161530;
                                          var10 = sf.ag(var10, 629788439);
                                       } else {
                                          var10 = -1067000891 ^ -186975563 ^ -795632814;
                                       }
                                 }

                                 while (true) {
                                    switch (var10) {
                                       case -466634206:
                                          var5++;
                                          var10 = 2037488397;
                                          var10 = sf.ak(var10, -1632062344);
                                          continue label73;
                                       case -466634205:
                                          if (var8 <= var2[4] + (1)) {
                                             var10 = 45599377;
                                             var10 = sf.aj(var10, 1319002082);
                                          } else {
                                             var10 = -1067000891 ^ -186975563 ^ -795632814;
                                          }
                                          break;
                                       case -466634204:
                                       default:
                                          if (var8 >= var2[1]) {
                                             var10 = 1561951225;
                                             var10 = sf.ai(var10, 441414438);
                                          } else {
                                             var10 = -1067000891;
                                             var10 = sf.ah(var10, -788232957);
                                          }
                                          break;
                                       case -466634203:
                                          var4[var5] = (byte)(1);
                                          var10 = -1067000891 ^ -186975563 ^ -795632814;
                                          break;
                                       case -466634202:
                                          throw null;
                                    }
                                 }
                              }
                        }
                     case 1801555918:
                        return mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("17u6mfjc6q82h", 32) ^ -6050350267676942255L));
                  }
               }
            case -1353818466:
               GrimCombatCoordinator.tryCloseMovedEpochForEmergencyOffhandSwap();
               var10 = 654817392;
               var10 = sf.Z(var10, -2124511185);
               break;
            case -1353818465:
               throw new IllegalArgumentException("coords must be non-null with length divisible by 3");
            case -1353818464:
               if (var0.length % (3) != 0) {
                  var10 = 417344428 + -1771162893;
               } else {
                  var10 = -1841343893 * (-1973448819)
                     - (38844781)
                     - (-158787464)
                     + (-1227556413)
                     + -1045164848;
               }
               break;
            case -1353818463:
            default:
               if (var0 != null) {
                  var10 = -470819548 * 556453391 - -1684369796;
               } else {
                  var10 = 417344428 + (-1771162893);
               }
         }
      }
   }

   public static byte[] h(int[] var0, byte[] var1) {
      int var12 = -260412150;
      var12 = sf.t(var12, 1077389754);

      while (true) {
         switch (var12) {
            case 1050319548:
               if (var1 != null) {
                  var12 = Math.max(
                        ((-37435597) + (-212878825)) / (15), 112336037
                     )
                     ^ 942179940;
               } else {
                  var12 = (1789773548) - (1652508202) + 754134858 + 158919347;
               }
               break;
            case 1050319549:
               int var2 = var1.length;
               int[] var3 = var1;
               int var4 = var3.length;
               int var5 = 0;
               var12 = -1605437100;
               var12 = sf.k(var12, 169917463);

               label122:
               while (true) {
                  byte var16;
                  switch (var12) {
                     case -705331879:
                        var16 = var3[var5];
                        if (var16 != 0) {
                           var12 = -1774869613
                              - (-379314890)
                              + (-838289874)
                              + 223164938
                              - (-358471456);
                        } else {
                           var12 = Math.max(2086467909, -213354667) - -556291183;
                        }
                        break;
                     case -705331877:
                        vK.d(
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("a46c90jpl9n37", 32) ^ -2154540292364772249L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c12tfvafillks", 32) ^ -9184053524144925028L)
                        );
                        an.l();
                     case -705331878:
                     default:
                        if (var5 < var4) {
                           var12 = (-1920942291 + 15280690 - (1272930246))
                                    / 7
                                 - 3219070
                              ^ -593158216;
                        } else {
                           var12 = -312524307;
                           var12 = sf.l(var12, -225221264);
                        }
                        continue;
                     case -705331876:
                        var3 = a;
                        if (var3 != null) {
                           var12 = 440873996 / (5) * (1634690949)
                              ^ -2143046774;
                        } else {
                           var12 = (1058014455) / (16) / (8)
                              ^ -400656649;
                        }

                        while (true) {
                           switch (var12) {
                              case -396339458:
                                 return new byte[var2];
                              case -396339457:
                                 byte[] var14 = lZ.j(var3, var0, var1);
                                 if (var14 != null) {
                                    var12 = -696752152
                                          * 1518479041
                                          * (-1542743435)
                                       ^ -140744501;
                                 } else {
                                    var12 = -1682917625;
                                    var12 = sf.o(var12, 1730104667);
                                 }

                                 switch (var12) {
                                    case -153719870:
                                       VisualBridge.chatRestyled();
                                    case -153719868:
                                       byte[] var15 = new byte[var2];
                                       var16 = 0;
                                       var12 = Math.max(
                                             -334049739 - 1669566128 + -1914994238, 894815351
                                          )
                                          ^ -1884303366
                                          ^ -1687875040;

                                       label110:
                                       while (true) {
                                          int var11;
                                          switch (var12) {
                                             case 564072875:
                                                int var7 = var16 * 3;
                                                int var8 = var0[var7];
                                                int var9 = var0[var7 + 1];
                                                int var10 = var0[var7 + 2];
                                                var11 = var9 - (1);
                                                if (k(var3, var8, var10)) {
                                                   var12 = -206914416;
                                                   var12 = sf.p(var12, -2025539898);
                                                } else {
                                                   var12 = (
                                                         Math.max(1942127022, 742779569)
                                                            ^ -1188592478
                                                            ^ -1285881772
                                                      )
                                                      - (697492366);
                                                }
                                                break;
                                             case 564072876:
                                                oY.p(2, 1);
                                                return new byte[0];
                                             case 564072877:
                                             default:
                                                if (var16 < var2) {
                                                   var12 = Math.max(22222333, 1452142336)
                                                      - 888069461;
                                                } else {
                                                   var12 = -1121602702 / (2) * (468143479)
                                                      + -2031077457;
                                                }
                                                continue;
                                             case 564072878:
                                                return var15;
                                          }

                                          while (true) {
                                             switch (var12) {
                                                case 1345003974:
                                                default:
                                                   if (var11 >= var3[1]) {
                                                      var12 = (464349304) * -1675947783
                                                         ^ -1225704065;
                                                   } else {
                                                      var12 = (
                                                            Math.max(1942127022, 742779569)
                                                               ^ -1188592478
                                                               ^ -1285881772
                                                         )
                                                         - (697492366);
                                                   }
                                                   break;
                                                case 1345003975:
                                                   if (var11 <= var3[4]) {
                                                      var12 = (935255721)
                                                            * (-1146651913)
                                                            * -307854613
                                                         + (1906852100);
                                                   } else {
                                                      var12 = (
                                                            Math.max(1942127022, 742779569)
                                                               ^ -1188592478
                                                               ^ -1285881772
                                                         )
                                                         - 697492366;
                                                   }
                                                   break;
                                                case 1345003976:
                                                   var15[var16] = (byte)(1);
                                                   var12 = (
                                                         Math.max(1942127022, 742779569)
                                                            ^ -1188592478
                                                            ^ -1285881772
                                                      )
                                                      - 697492366;
                                                   break;
                                                case 1345003977:
                                                   if (var1[var16] != 0) {
                                                      var12 = 311537932;
                                                      var12 = sf.r(var12, -1287799800);
                                                   } else {
                                                      var12 = 1942127022;
                                                      var12 = sf.q(var12, 295865131);
                                                   }
                                                   break;
                                                case 1345003978:
                                                   var16++;
                                                   var12 = -334049739;
                                                   var12 = sf.s(var12, 2033809287);
                                                   continue label110;
                                                case 1345003979:
                                                   gK.values();
                                                   vl.g(
                                                      Float.intBitsToFloat(-1082130432),
                                                      Float.intBitsToFloat(1065353216),
                                                      Float.intBitsToFloat(-1082130432),
                                                      Float.intBitsToFloat(1073741824)
                                                   );
                                                   var12 = -654397929 / 2
                                                      - -1370640138
                                                      - 367982804
                                                      + -2110122475
                                                      - 874796439;
                                             }
                                          }
                                       }
                                    case -153719869:
                                    default:
                                       return var14;
                                 }
                              case -396339456:
                                 bR.g(Double.longBitsToDouble(Long.parseUnsignedLong("cls1ir2on78ea", 32) ^ -8435186195793468982L), -1);
                                 var12 = 324059648;
                                 var12 = sf.h(var12, 1170140757);
                                 break;
                              case -396339455:
                              default:
                                 if (var2 == 0) {
                                    var12 = 1058014455 / (16) / 8 ^ -400656649;
                                 } else {
                                    var12 = -921608527;
                                    var12 = sf.n(var12, 1807964242);
                                 }
                           }
                        }
                  }

                  while (true) {
                     switch (var12) {
                        case -1652208206:
                           throw new IllegalArgumentException("containerFlags entries must be 0 or 1");
                        case -1652208205:
                           p.a();
                           return kN.t(127, 1, 13, 9);
                        case -1652208204:
                           var5++;
                           var12 = -1605437100;
                           var12 = sf.m(var12, -841675178);
                           continue label122;
                        case -1652208203:
                        default:
                           if (var16 != 1) {
                              var12 = (-1651943029) * (-1936640295)
                                 - (1986870260)
                                 + (-706260781);
                           } else {
                              var12 = Math.max(2086467909, -213354667) - -556291183;
                           }
                     }
                  }
               }
            case 1050319550:
            default:
               if (var0 != null) {
                  var12 = 1760010415;
                  var12 = sf.j(var12, -1843279320);
               } else {
                  var12 = 1789773548;
                  var12 = sf.i(var12, -917939045);
               }
               break;
            case 1050319551:
               throw new IllegalArgumentException("coords length must equal 3 * containerFlags.length");
            case 1050319552:
               throw null;
            case 1050319553:
               if (var0.length != var1.length * (3)) {
                  var12 = (1789773548) - (1652508202) + 754134858 + 158919347;
               } else {
                  var12 = (-263312199) + (1757128054) + (-443496306);
               }
         }
      }
   }

   public static boolean i(BlockState var0) {
      int var2 = 687201830;
      var2 = sf.ao(var2, -552029419);

      while (true) {
         switch (var2) {
            case 884084774:
               throw null;
            case 884084775:
               Block var1 = var0.getBlock();
               if (!(var1 instanceof AbstractChestBlock)) {
                  var2 = Math.max(Math.max(145850224, -444611535), -1692502872)
                        * 638083553
                     - -743304037;
               } else {
                  var2 = 1035652265;
                  var2 = sf.al(var2, 44501942);
               }

               int var10000;
               label38:
               while (true) {
                  switch (var2) {
                     case -1390912302:
                        var10000 = 0;
                        var2 = -1075600682 * -247555119 * (1782245587)
                           + -84374383;
                        break label38;
                     case -1390912300:
                        TickEvent.Post.get();
                     case -1390912301:
                        var10000 = 1;
                        var2 = -1075600682;
                        var2 = sf.an(var2, -927397975);
                        break label38;
                     case -1390912299:
                     default:
                        if (!(var1 instanceof BarrelBlock)) {
                           var2 = -634628412;
                           var2 = sf.am(var2, -606601801);
                        } else {
                           var2 = Math.max(1035652265, 1908662291) ^ -589579072;
                        }
                        break;
                     case -1390912298:
                        if (var1 instanceof ShulkerBoxBlock) {
                           var2 = Math.max(1035652265, 1908662291) ^ -589579072;
                        } else {
                           var2 = (
                                 (-373511988) + -1911080031 - -1344878618
                                    ^ 133290945
                              )
                              - (23221446)
                              + -294786478;
                        }
                  }
               }

               switch (var2) {
                  case 541997202:
                     ny.l(
                        Double.longBitsToDouble(Long.parseUnsignedLong("d5h0vusplu2o3", 32) ^ -7871131102157534461L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4j7o38cpfu52g", 32) ^ 701157754139513936L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("48v4jqki2nkij", 32) ^ 8902653107048796755L)
                     );
                     iC.y(
                        -1,
                        1,
                        13,
                        2,
                        -1,
                        64
                     );
                  case 541997203:
                  default:
                     return (boolean)var10000;
               }
            case 884084776:
            default:
               if (var0 == null) {
                  var2 = Math.max(
                        (Math.max(300263625, -1575824046) + (1662999281))
                           * -156764803,
                        -1114235773
                     )
                     + 441990231;
               } else {
                  var2 = Math.max(
                        Math.max(1631674581, -1528713453) * (-1323191771), -1244158157
                     )
                     + (-97856693)
                     - (162847725);
               }
               break;
            case 884084777:
               return (boolean)((int)1705084184L ^ true);
         }
      }
   }

   private static boolean j(int[] var0, int[] var1) {
      int var3 = 1596462831;
      var3 = sf.Y(var3, -2143844525);

      while (true) {
         switch (var3) {
            case 1503812051:
            default:
               if (var0 == var1) {
                  var3 = Math.max(357925306, 1892028821) - 388216766;
               } else {
                  var3 = Math.max(-1642696769, 1966423538)
                        * (-1406107221)
                        * 1065834933
                     - 1097911176;
               }
               break;
            case 1503812052:
               Boolean var2 = lZ.h(var0, var1);
               if (var2 != null) {
                  var3 = -1317425480;
                  var3 = sf.X(var3, -872402635);
               } else {
                  var3 = -913238496;
                  var3 = sf.W(var3, 1061790012);
               }

               switch (var3) {
                  case 1440068841:
                  default:
                     return var2;
                  case 1440068842:
                     return Arrays.equals(var0, var1);
                  case 1440068843:
                     return (boolean)((int)-946444821L ^ true);
               }
            case 1503812053:
               return (boolean)((int)-1186791494L ^ true);
            case 1503812054:
               if (var0 != null) {
                  var3 = -1635933779 * (1596831609) / 5 + (1214023851);
               } else {
                  var3 = Math.max(-81756136 / 3, -650410865) + (1531064098);
               }
               break;
            case 1503812055:
               return (boolean)(1);
            case 1503812056:
               GameTimerBridge.multiplier();
            case 1503812050:
               if (var1 == null) {
                  var3 = Math.max(-81756136 / 3, -650410865)
                     + 1531064098;
               } else {
                  var3 = -1569787468 + (1810800887) + -644018335 + (1906816968);
               }
         }
      }
   }

   private static boolean k(int[] var0, int var1, int var2) {
      int var3 = -337618616
         - 700112659
         - 1010981236
         - (-1108378696)
         - -1065871225;

      while (true) {
         int var10000;
         switch (var3) {
            case 125537410:
            default:
               if (var1 >= var0[0]) {
                  var3 = (1617071722 + (-1741100416)) * -359650467 / 7
                     - (79180485);
               } else {
                  var3 = (-946272446) - -1592043860 + -520234001;
               }
               continue;
            case 125537411:
               if (var2 <= var0[5]) {
                  var3 = -1032761248;
                  var3 = sf.w(var3, 461753982);
               } else {
                  var3 = (-946272446) - -1592043860 + -520234001;
               }
               continue;
            case 125537412:
               if (var1 <= var0[3]) {
                  var3 = Math.max(
                        597157661 / 9 ^ -34429844, 1405957217
                     )
                     - (-545661132)
                     + (-1826080934);
               } else {
                  var3 = -946272446;
                  var3 = sf.u(var3, 687261136);
               }
               continue;
            case 125537413:
               var10000 = 0;
               var3 = 1168813142;
               var3 = sf.x(var3, 480401015);
               break;
            case 125537414:
               ed.j(
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("c8915umgnjp1n", 32) ^ -4313280806207757257L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("16upp5hrk59tu", 32) ^ 3209722022573811646L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("anf1ct73ub64g", 32) ^ -7760778675273492336L),
                  (boolean)((int)-1487379026L ^ true),
                  (boolean)((int)1098851150L ^ true)
               );
               ol.a();
               return (boolean)((int)317442497L ^ true);
            case 125537415:
               if (var2 >= var0[2]) {
                  var3 = ((1144111909) - (-2071731445)) / (7)
                        - -218416130
                        + -233465013
                     ^ -225338087;
               } else {
                  var3 = -946272446;
                  var3 = sf.v(var3, 1207769203);
               }
               continue;
            case 125537416:
               var10000 = 1;
               var3 = Math.max(
                     (1168813142) - -578093985 + (-1047201005) + (897502656),
                     -717575186
                  )
                  + (509220403);
         }

         switch (var3) {
            case 2106429181:
            default:
               return (boolean)var10000;
            case 2106429182:
               kx.d(-1, 64);
               t.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("avesnl60p2s23", 32) ^ -1172176523720822717L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5tl3g914dn7q7", 32) ^ 6999843176602902343L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("82ju07kkoirr7", 32) ^ -4517180532306907289L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("740e2pnv0pb8n", 32) ^ 5616484400294046999L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("rcq8rtivcqe1", 32) ^ -5601553387193210431L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dhh4s6uhcgq92", 32) ^ -7438648921741039326L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7fh4ecr5t0qr8", 32) ^ 5202940041677007720L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7sv2dh2r2os8r", 32) ^ 4723235358772064539L),
                  (boolean)((int)793495687L ^ true),
                  (boolean)((int)1906380289L ^ true)
               );
               return false;
         }
      }
   }

}
