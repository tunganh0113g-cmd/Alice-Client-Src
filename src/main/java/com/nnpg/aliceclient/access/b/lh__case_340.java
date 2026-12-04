package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public final class lh {
   private static final double a = 1.000001;
   private static final double[] b = new double[0];
private lh() {
   }

   public static boolean a(boolean var0, boolean var1, VoxelShape var2) {
      int var5 = 1808945903;
      var5 = lk.bf(var5, -212561915);

      while (true) {
         int var10000;
         switch (var5) {
            case -819591749:
            default:
               if (!var1) {
                  var5 = -2130879399;
                  var5 = lk.aT(var5, -1435807649);
               } else {
                  var5 = -528853798;
                  var5 = lk.aS(var5, -468429283);
               }
               continue;
            case -819591748:
               return (boolean)((int)-1263407134L ^ true);
            case -819591747:
               if (var2.isEmpty()) {
                  var5 = -562044226;
                  var5 = lk.aY(var5, -1842193459);
               } else {
                  var5 = 1045108696;
                  var5 = lk.aX(var5, -2011759456);
               }
               continue;
            case -819591746:
               var10000 = 1;
               var5 = -419646388 ^ -1120742053 ^ 753607439;
               break;
            case -819591745:
               var10000 = 0;
               var5 = -419646388 ^ -1120742053 ^ 753607439;
               break;
            case -819591744:
               if (var0) {
                  var5 = -214551645;
                  var5 = lk.aU(var5, -1664528997);
               } else {
                  var5 = (-528853798) * 1750888701 + (-210540776) + (1867866935);
               }
               continue;
            case -819591743:
               if (!var1) {
                  var5 = -164937637;
                  var5 = lk.aW(var5, 109844290);
               } else {
                  var5 = 1045108696;
                  var5 = lk.aV(var5, -1981297050);
               }
               continue;
            case -819591742:
               com.nnpg.aliceclient.access.b.c.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("c22fc76to8gog", 32) ^ -4536835416895765744L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2kcb5b98u4oai", 32) ^ 7646942130893644114L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3k3t8ls78s4s", 32) ^ -6806771624466681700L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eseoci8n04udm", 32) ^ -3325050077906306634L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ejeg1nm4fppi", 32) ^ 5237070699919042354L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6fknvp9d7s7kg", 32) ^ 2869637157155118736L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3r4ltbf312otb", 32) ^ 9064546876875957163L)
               );
               pq.z(
                  Double.longBitsToDouble(Long.parseUnsignedLong("69b69icqgpv8j", 32) ^ 6583358389396241683L),
                  (boolean)((int)1220740028L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6m16qc3q3b5j", 32) ^ 4370786126171057331L)
               );
               return (boolean)((int)-857549493L ^ true);
         }

         int var3;
         Boolean var4;
         switch (var5) {
            case 1998930457:
               GuiSettings.Theme.values();
               G.p(-1, 1);
            case 1998930456:
            default:
               var3 = var10000;
               var4 = wg.c(var0, var1, (boolean)var3);
               if (var4 != null) {
                  var5 = -1375931793
                     - (-1963011400)
                     + (1238593809)
                     + (-1277437471)
                     - -1197918924;
               } else {
                  var5 = -336031758;
                  var5 = lk.aZ(var5, 2050245219);
               }
         }

         while (true) {
            switch (var5) {
               case 1746154866:
                  if (!var1) {
                     var5 = Math.max(
                           -2087383705 - (-137854132) ^ -1276743120,
                           -275921780
                        )
                        - -803814729;
                  } else {
                     var5 = 472576559;
                     var5 = lk.ba(var5, 1790991589);
                  }
                  continue;
               case 1746154867:
                  var10000 = 1;
                  var5 = -825035008;
                  var5 = lk.bd(var5, 1275752884);
                  break;
               case 1746154868:
                  if (!var0) {
                     var5 = -179806375;
                     var5 = lk.bc(var5, 1176238506);
                  } else {
                     var5 = 1209575879;
                     var5 = lk.bb(var5, -1754798319);
                  }
                  continue;
               case 1746154869:
               default:
                  return var4;
               case 1746154870:
                  if (var3 != 0) {
                     var5 = ((1209575879) + (-79511771) ^ 2136132998) * 998825673
                        + (-1732286151);
                  } else {
                     var5 = (
                              (472576559)
                                 - (2040053393)
                                 + (-1830488033)
                                 - (1582594999)
                           )
                           / 8
                        - -1831853943;
                  }
                  continue;
               case 1746154871:
                  throw null;
               case 1746154872:
                  var10000 = 0;
                  var5 = -825035008;
                  var5 = lk.be(var5, -1825296032);
            }

            switch (var5) {
               case -1549054925:
               default:
                  return (boolean)var10000;
               case -1549054924:
                  iu.H(-1, 0);
                  return (boolean)(0);
            }
         }
      }
   }

   public static boolean b(boolean var0, boolean var1, boolean var2, boolean var3, VoxelShape var4) {
      return c(var0, var1, var2, var3, var4, (boolean)(0));
   }

   public static boolean c(boolean var0, boolean var1, boolean var2, boolean var3, VoxelShape var4, boolean var5) {
      return d(var0, var1, var2, var3, var4, var5, (boolean)(0));
   }

   public static boolean d(boolean var0, boolean var1, boolean var2, boolean var3, VoxelShape var4, boolean var5, boolean var6) {
      int var15 = -325154775;
      var15 = lk.aQ(var15, -244809151);

      while (true) {
         int var10000;
         switch (var15) {
            case -793665904:
               var10000 = 1;
               var15 = -29057244;
               var15 = lk.aq(var15, 1842367075);
               break;
            case -793665903:
               throw null;
            case -793665902:
            default:
               if (!var0) {
                  var15 = 1370246707;
                  var15 = lk.am(var15, 38595736);
               } else {
                  var15 = ((-343730863) + -1423044891 ^ 883835259)
                     - 1389451541
                     - 2124180904;
               }
               continue;
            case -793665901:
               if (var3) {
                  var15 = ((-343730863) + -1423044891 ^ 883835259)
                     - (1389451541)
                     - 2124180904;
               } else {
                  var15 = 525361620 + 327172290 ^ -499747812 ^ 5720092;
               }
               continue;
            case -793665900:
               if (!var2) {
                  var15 = 985695735;
                  var15 = lk.ap(var15, 1759785264);
               } else {
                  var15 = -343730863;
                  var15 = lk.ao(var15, -1037810508);
               }
               continue;
            case -793665899:
               if (!var1) {
                  var15 = Math.max((-552302229) + 1220453893, -1713791194)
                     - -1827210917
                     - -236834833
                     + 769103982;
               } else {
                  var15 = -343730863;
                  var15 = lk.an(var15, -19777924);
               }
               continue;
            case -793665898:
               var10000 = 0;
               var15 = Math.max(-29057244, 389405129)
                        * (453294355)
                        / (11)
                     + -802610859
                  ^ 202836021;
         }

         switch (var15) {
            case -640160498:
            default:
               int var7 = var10000;
               if (var7 == 0) {
                  var15 = -912318273;
                  var15 = lk.ar(var15, 2015516009);
               } else {
                  var15 = 944500748 - -1564750548 + -27035052;
               }

               label191:
               while (true) {
                  switch (var15) {
                     case -1812751055:
                        var10000 = 0;
                        var15 = Math.max(-1216968958 + (115436101), -535500756)
                           ^ -1060692680;
                        break label191;
                     case -1812751054:
                     default:
                        if (var4.isEmpty()) {
                           var15 = 944500748;
                           var15 = lk.as(var15, -10722499);
                        } else {
                           var15 = 1107281845 - (12052000) ^ -759923548;
                        }
                        break;
                     case -1812751053:
                        fI.w(
                           (boolean)((int)140300553L ^ true),
                           (boolean)((int)1241232016L ^ true),
                           Long.parseUnsignedLong("6v62fe04sk2bo", 32) ^ 8041264477289187701L,
                           Long.parseUnsignedLong("d3hq2kobl15or", 32) ^ -3330620118294030565L,
                           Long.parseUnsignedLong("a9i8jllrrcm4a", 32) ^ -6572700545411819377L
                        );
                        nf.g(
                           (boolean)(1),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2f1unrf42gul9", 32) ^ 2848482628291033769L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cdhu1sb7pf083", 32) ^ 8734663182197948675L)
                        );
                        var15 = 2131399846;
                        var15 = lk.al(var15, -153710811);
                        break;
                     case -1812751052:
                        var10000 = 1;
                        var15 = Math.max(-1216968958 + 115436101, -535500756)
                           ^ -1060692680;
                        break label191;
                  }
               }

               switch (var15) {
                  case 550761747:
                     break;
                  case 550761748:
                  default:
                     int var8 = var10000;
                     if (var7 == 0) {
                        var15 = Math.max((-2118142877) * 1186791531 ^ -831690563, -1946702898)
                              * (943835473)
                           + 905067737;
                     } else {
                        var15 = (-1182892695) * (1195648899) - -7679927;
                     }

                     while (true) {
                        double var60;
                        switch (var15) {
                           case -1607574670:
                              var60 = Double.longBitsToDouble(Long.parseUnsignedLong("dgfl0qqqpde6s", 32) ^ -2864675468931057444L);
                              var15 = 1570418032;
                              var15 = lk.au(var15, 1041174946);
                              break;
                           case -1607574669:
                              return (boolean)((int)-1476517046L ^ true);
                           case -1607574668:
                              var60 = var4.getMax(Axis.Y);
                              var15 = 1570418032;
                              var15 = lk.av(var15, 1065426486);
                              break;
                           case -1607574667:
                           default:
                              if (var8 != 0) {
                                 var15 = (-1182892695) * (1195648899) - (-7679927);
                              } else {
                                 var15 = 438291932;
                                 var15 = lk.at(var15, -165091738);
                              }
                              continue;
                        }

                        double var9;
                        switch (var15) {
                           case -193717741:
                           default:
                              var9 = var60;
                              if (var7 == 0) {
                                 var15 = Math.max(
                                       Math.max(342518828, 1195931993) * (706335889),
                                       992127855
                                    )
                                    + (-403613876)
                                    - (-722310597);
                              } else {
                                 var15 = 287064058;
                                 var15 = lk.aw(var15, -1410662211);
                              }
                              break;
                           case -193717740:
                              py.D(
                                 (boolean)(0),
                                 (boolean)((int)-1188276019L ^ true),
                                 Long.parseUnsignedLong("b0uoiadmsqib5", 32) ^ -5729965951365068441L,
                                 2L,
                                 12,
                                 1
                              );
                              dz.y(10, 5271, 6, 1000);
                              return (boolean)((int)272994477L ^ true);
                        }

                        label178:
                        while (true) {
                           switch (var15) {
                              case 1310824573:
                                 throw null;
                              case 1310824574:
                                 var61 = i(var4);
                                 var15 = -1812088256;
                                 var15 = lk.aC(var15, -2013662571);
                                 break label178;
                              case 1310824575:
                                 if (!var5) {
                                    var15 = 1254832457;
                                    var15 = lk.az(var15, 1053992965);
                                 } else {
                                    var15 = 287064058;
                                    var15 = lk.ay(var15, -32251344);
                                 }
                                 break;
                              case 1310824576:
                              default:
                                 if (var8 == 0) {
                                    var15 = 1090863708;
                                    var15 = lk.ax(var15, 1145351803);
                                 } else {
                                    var15 = (287064058)
                                       + (433730370)
                                       - -1603861259
                                       - (1013831110);
                                 }
                                 break;
                              case 1310824577:
                                 var61 = b;
                                 var15 = -1812088256;
                                 var15 = lk.aB(var15, 1216894745);
                                 break label178;
                              case 1310824578:
                                 if (var6) {
                                    var15 = 287064058
                                       + (433730370)
                                       - (-1603861259)
                                       - (1013831110);
                                 } else {
                                    var15 = 1643816147;
                                    var15 = lk.aA(var15, -172292111);
                                 }
                           }
                        }

                        Boolean var12;
                        switch (var15) {
                           case -1415987813:
                              lo.c(100);
                           case -1415987814:
                           default:
                              double[] var11 = var61;
                              var12 = wg.d(var0, var1, var2, var3, (boolean)var8, var9, var11, var5, var6);
                              if (var12 != null) {
                                 var15 = (1944435472 / 13 ^ 1371647040)
                                    - -411858679;
                              } else {
                                 var15 = -585009306;
                                 var15 = lk.aD(var15, 1123669480);
                              }
                        }

                        while (true) {
                           double var62;
                           switch (var15) {
                              case 1907907627:
                                 if (var6) {
                                    var15 = (-126521721 * (-315787605) - -410164121)
                                          / 9
                                          / (16)
                                       - -1919958669;
                                 } else {
                                    var15 = -1700564134 / 5 * (1693311109)
                                       - 257945594
                                       - 1109368924
                                       - (-799282729);
                                 }
                                 continue;
                              case 1907907628:
                                 if (var8 != 0) {
                                    var15 = -315848775;
                                    var15 = lk.aG(var15, 1458771878);
                                 } else {
                                    var15 = 999463489;
                                    var15 = lk.aF(var15, -1975733190);
                                 }
                                 continue;
                              case 1907907629:
                                 var62 = Double.longBitsToDouble(Long.parseUnsignedLong("9irqlto0b0hna", 32) ^ -6442586256728703775L);
                                 var15 = 305856631;
                                 var15 = lk.aH(var15, 1992036344);
                                 break;
                              case 1907907630:
                              default:
                                 return var12;
                              case 1907907631:
                                 return (boolean)((int)-361632165L ^ true);
                              case 1907907632:
                                 throw null;
                              case 1907907633:
                                 var62 = Double.longBitsToDouble(Long.parseUnsignedLong("kng052ims33p", 32) ^ 3868029308886939250L);
                                 var15 = 305856631;
                                 var15 = lk.aI(var15, 733788495);
                                 break;
                              case 1907907634:
                                 if (var7 == 0) {
                                    var15 = -1487618541;
                                    var15 = lk.aE(var15, -474051258);
                                 } else {
                                    var15 = (-315848775) - (-144615631) ^ -1514237616 ^ 567148023;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var15) {
                                 case 2033275255:
                                 default:
                                    double var13 = var62;
                                    if (var9 > var13) {
                                       var15 = -1925796973;
                                       var15 = lk.aK(var15, -993589439);
                                    } else {
                                       var15 = -1404365716;
                                       var15 = lk.aJ(var15, 265511081);
                                    }

                                    while (true) {
                                       switch (var15) {
                                          case 2063915976:
                                             if (!var6) {
                                                var15 = -1093988880;
                                                var15 = lk.aN(var15, -1894513679);
                                             } else {
                                                var15 = -1500986070;
                                                var15 = lk.aM(var15, -312645407);
                                             }
                                             continue;
                                          case 2063915977:
                                             var10000 = 0;
                                             var15 = Math.max(1287563734 * 926845023, 1199309778)
                                                + (828332484);
                                             break;
                                          case 2063915978:
                                          default:
                                             return (boolean)(0);
                                          case 2063915979:
                                             if (!var5) {
                                                var15 = 2011297267;
                                                var15 = lk.aL(var15, 965756383);
                                             } else {
                                                var15 = (
                                                         Math.max(
                                                               Math.max(-1500986070, -1372711736),
                                                               803469934
                                                            )
                                                            - (1988307430)
                                                      )
                                                      * (-406346791)
                                                   - 512393084;
                                             }
                                             continue;
                                          case 2063915980:
                                             var10000 = 1;
                                             var15 = 1287563734;
                                             var15 = lk.aP(var15, -818023757);
                                             break;
                                          case 2063915981:
                                             throw null;
                                          case 2063915982:
                                             if (hU.t(var4)) {
                                                var15 = (
                                                         Math.max(
                                                               Math.max(-1500986070, -1372711736),
                                                               803469934
                                                            )
                                                            - (1988307430)
                                                      )
                                                      * (-406346791)
                                                   - 512393084;
                                             } else {
                                                var15 = 47011414;
                                                var15 = lk.aO(var15, 314881017);
                                             }
                                             continue;
                                       }

                                       switch (var15) {
                                          case 2027642261:
                                             throw null;
                                          case 2027642262:
                                          default:
                                             return (boolean)var10000;
                                       }
                                    }
                                 case 2033275256:
                                    iQ.f(
                                       (boolean)(1),
                                       2,
                                       (boolean)((int)1338246626L ^ true),
                                       -1,
                                       256
                                    );
                                    uw.u(
                                       Float.intBitsToFloat(-1082130432),
                                       Float.intBitsToFloat(-1090519040),
                                       Float.intBitsToFloat(0),
                                       12680
                                    );
                                    var15 = (1299985808) - (1307711215) + 1060413683;
                              }
                           }
                        }
                     }
               }
            case -640160497:
               throw null;
         }
      }
   }

   public static boolean e(ClientWorld var0, BlockPos var1, BlockState var2) {
      int var3 = 735454060;
      var3 = lk.aR(var3, -891377034);

      while (true) {
         int var10000;
         switch (var3) {
            case 1084765059:
               if (var2.isOf(Blocks.MOVING_PISTON)) {
                  var3 = (1040701328)
                     - (-1829485611)
                     + (-827284231)
                     - (1601007705)
                     - (-642870058);
               } else {
                  var3 = (530928312 + 1531069549 ^ 987485676) / 2
                     - (-545919520);
               }
               continue;
            case 1084765060:
               var10000 = 0;
               var3 = -781887667 * 1030500933 / (10)
                  + (1139060955)
                  + -768204532;
               break;
            case 1084765061:
               var10000 = 1;
               var3 = -781887667 * 1030500933 / 10
                  + (1139060955)
                  + -768204532;
               break;
            case 1084765062:
            default:
               if (!var2.isOf(Blocks.IRON_BARS)) {
                  var3 = Math.max(Math.max(304659614, 1700424905), 983706313)
                        * (-330382883)
                     + 609665278;
               } else {
                  var3 = 1040701328
                     - (-1829485611)
                     + -827284231
                     - 1601007705
                     - (-642870058);
               }
               continue;
            case 1084765063:
               kN.r(-4112);
               kF.k(4, 13, 2);
               return (boolean)((int)-1463075792L ^ true);
         }

         switch (var3) {
            case 546765332:
               jT.q(3, -8, 0);
            case 546765331:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean f(ClientWorld var0, BlockPos var1) {
      return h(var0, var1, (boolean)(0));
   }

   public static boolean g(ClientWorld var0, BlockPos var1) {
      return h(var0, var1, (boolean)((int)-975981247L ^ true));
   }

   private static boolean h(ClientWorld var0, BlockPos var1, boolean var2) {
      int var32 = (949726195) - -31313386 - -1332910328 + (-1172709784);

      while (true) {
         switch (var32) {
            case 1141240120:
               return (boolean)(0);
            case 1141240121:
               BlockPos var3 = var1.up();
               BlockPos var4 = var1.down();
               if (var0.isPosLoaded(var1)) {
                  var32 = (480551181 - 433712726) / 10 - -609682555;
               } else {
                  var32 = -1682788597;
                  var32 = lk.G(var32, 609761351);
               }

               while (true) {
                  switch (var32) {
                     case 614366399:
                        return (boolean)((int)1298291007L ^ true);
                     case 614366400:
                     default:
                        if (var0.isPosLoaded(var3)) {
                           var32 = 1968689074;
                           var32 = lk.H(var32, 103372149);
                        } else {
                           var32 = (-1682788597) + (-545434870) - -692295427 - 2144672857;
                        }
                        break;
                     case 614366401:
                        BlockState var5 = var0.getBlockState(var1);
                        BlockState var6 = var0.getBlockState(var3);
                        BlockState var7 = var0.getBlockState(var4);
                        VoxelShape var8 = var7.getCollisionShape(var0, var4);
                        boolean var9 = hU.p(var7);
                        if (wg.a()) {
                           var32 = 117978023;
                           var32 = lk.J(var32, -685937135);
                        } else {
                           var32 = (-978916740) - (-368131376) ^ 340736342;
                        }

                        label426:
                        while (true) {
                           boolean var10;
                           int var11;
                           label424: {
                              switch (var32) {
                                 case -807985415:
                                    break label426;
                                 case -807985414:
                                    var10 = hU.q(var7, var8);
                                    if (var10) {
                                       var32 = (1329477963) / (10) ^ -1780623264;
                                    } else {
                                       var32 = 2021871274;
                                       var32 = lk.m(var32, -32099000);
                                    }
                                    break;
                                 case -807985413:
                                 default:
                                    var10 = var5.isAir();
                                    var11 = nB.n(var5);
                                    if (var11 == 0) {
                                       var32 = -1147872045;
                                       var32 = lk.K(var32, 2086598063);
                                    } else {
                                       var32 = Math.max(203431944 / (5), 1419064399)
                                          ^ -1330086489;
                                    }
                                    break label424;
                              }

                              label423:
                              while (true) {
                                 int var10000;
                                 switch (var32) {
                                    case -1842264272:
                                       if (a(var6.isAir(), nB.n(var6), var6.getCollisionShape(var0, var3))) {
                                          var32 = 48715644;
                                          var32 = lk.r(var32, 1080837924);
                                       } else {
                                          var32 = -735100946;
                                          var32 = lk.q(var32, 828108027);
                                       }
                                       continue;
                                    case -1842264271:
                                       throw null;
                                    case -1842264270:
                                       var10000 = 1;
                                       var32 = -882046111;
                                       var32 = lk.y(var32, -1797947567);
                                       break;
                                    case -1842264269:
                                       if (a(var5.isAir(), nB.n(var5), var5.getCollisionShape(var0, var1))) {
                                          var32 = 88096251 - (1464607701) - 465752822;
                                       } else {
                                          var32 = -735100946;
                                          var32 = lk.p(var32, 1282075482);
                                       }
                                       continue;
                                    case -1842264268:
                                    default:
                                       BlockPos var33 = var3.up();
                                       if (!var0.isPosLoaded(var33)) {
                                          var32 = (-434063118)
                                                * (1855059009)
                                                * -1468663901
                                                * (1345349133)
                                             ^ -313626096;
                                       } else {
                                          var32 = 564707779;
                                          var32 = lk.n(var32, 1419233695);
                                       }

                                       switch (var32) {
                                          case -1770613107:
                                             dt.c();
                                          case -1770613106:
                                          default:
                                             return (boolean)((int)804777263L ^ true);
                                          case -1770613105:
                                       }

                                       BlockState var12 = var0.getBlockState(var33);
                                       if (!a(var12.isAir(), nB.n(var12), var12.getCollisionShape(var0, var33))) {
                                          var32 = Math.max(-1220558280 / (12), -890841673)
                                                / 15
                                             - -554774744
                                             - -1176554163;
                                          switch (var32) {
                                             case 1724548027:
                                                break label426;
                                             case 1724548028:
                                             default:
                                                return (boolean)(0);
                                          }
                                       }

                                       var32 = 2021871274;
                                       var32 = lk.o(var32, -1364413691);
                                       continue;
                                    case -1842264267:
                                       var10000 = 0;
                                       var32 = Math.max(-882046111, -721655612)
                                             * 547837809
                                             * 89984445
                                          + (-2069649714)
                                          - (-2050406922);
                                       break;
                                    case -1842264266:
                                       var10000 = var7.isAir();
                                       if (!var7.getFluidState().isEmpty()) {
                                          var32 = -383993623;
                                          var32 = lk.t(var32, -574089491);
                                       } else {
                                          var32 = -2053305707;
                                          var32 = lk.s(var32, -841468106);
                                       }
                                 }

                                 while (true) {
                                    boolean var10001;
                                    switch (var32) {
                                       case -1612158901:
                                          oX.p(
                                             (boolean)(1),
                                             (boolean)((int)647326472L ^ true),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("br2d4piako9o0", 32) ^ 178354858842924800L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("30uq03buevehd", 32) ^ 8080091166112987693L),
                                             0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a3os8j39289a3", 32) ^ -2181280879565593277L)
                                          );
                                       case -1612158900:
                                          var11 = var10000;
                                          if (var11 == 0) {
                                             var32 = Math.max(-1094293561, 1742915407)
                                                - -1069570523
                                                + 1015687355;
                                          } else {
                                             var32 = 30345880;
                                             var32 = lk.z(var32, -828345931);
                                          }
                                          break label423;
                                       case -1612158899:
                                       default:
                                          if (var8.isEmpty()) {
                                             var32 = 1539587807;
                                             var32 = lk.v(var32, 1394240584);
                                          } else {
                                             var32 = -2053305707;
                                             var32 = lk.u(var32, -1258453890);
                                          }
                                          continue;
                                       case -1612158898:
                                          var10001 = false;
                                          var32 = 2087285691 / (5)
                                             - (1154474453)
                                             + (-1557257226);
                                          break;
                                       case -1612158897:
                                          var10001 = true;
                                          var32 = 2087285691;
                                          var32 = lk.w(var32, -1907239158);
                                    }

                                    switch (var32) {
                                       case 2000692755:
                                       default:
                                          if (d((boolean)var10000, var10001, nB.n(var7), e(var0, var4, var7), var8, hU.s(var7), var10)) {
                                             var32 = -729154433;
                                             var32 = lk.x(var32, 991240588);
                                          } else {
                                             var32 = (-735100946 - (-1746160368) ^ -1862304314)
                                                - 445362147;
                                          }
                                          continue label423;
                                       case 2000692756:
                                          ar.d(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("ctkoit40b96ul", 32) ^ -1070991494435529771L),
                                             Float.intBitsToFloat(-1082130432),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7gq604ojk716i", 32) ^ 4064709933801899218L),
                                             1,
                                             (boolean)((int)-106023725L ^ true),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4lag77c9vm6v9", 32) ^ 8456079200661216233L),
                                             Float.intBitsToFloat(1065353216),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("do9q4k9roehvp", 32) ^ -7194706415120332807L),
                                             -1
                                          );
                                          return (boolean)((int)-1968463364L ^ true);
                                    }
                                 }
                              }
                           }

                           while (true) {
                              int var125;
                              switch (var32) {
                                 case -466794011:
                                    return (boolean)(0);
                                 case -466794010:
                                    if (var5.getCollisionShape(var0, var1).isEmpty()) {
                                       var32 = -287923801;
                                       var32 = lk.N(var32, 1547383035);
                                    } else {
                                       var32 = Math.max(203431944 / (5), 1419064399) ^ -1330086489;
                                    }
                                    continue;
                                 case -466794009:
                                    if (var2) {
                                       var32 = -620652446;
                                       var32 = lk.A(var32, -1561070365);
                                    } else {
                                       var32 = ((-1808911191) + (1821596400)) / (5)
                                          ^ -468975686;
                                    }
                                    continue;
                                 case -466794008:
                                    var125 = 0;
                                    var32 = 180174519;
                                    var32 = lk.P(var32, 622088715);
                                    break;
                                 case -466794007:
                                    throw null;
                                 case -466794006:
                                    if (var0.getBlockState(var1).getFluidState().isEmpty()) {
                                       var32 = Math.max(-1791813942, -1749266067) + (-926715393)
                                          ^ -2074965374;
                                    } else {
                                       var32 = ((1000460618) - -639219294) / (10)
                                             + -2058454758
                                          ^ 1798907133;
                                    }
                                    continue;
                                 case -466794005:
                                    var125 = 1;
                                    var32 = Math.max(-1624691888, 1732581941) + (845757814);
                                    break;
                                 case -466794004:
                                    var125 = 0;
                                    var32 = -1624691888;
                                    var32 = lk.C(var32, -219586483);
                                    break;
                                 case -466794003:
                                 default:
                                    if (!var10) {
                                       var32 = 1935918269;
                                       var32 = lk.M(var32, 1463105274);
                                    } else {
                                       var32 = -287923801;
                                       var32 = lk.L(var32, 2013618614);
                                    }
                                    continue;
                                 case -466794002:
                                    if (var0.getBlockState(var1.up()).getFluidState().isEmpty()) {
                                       var32 = -1808911191;
                                       var32 = lk.B(var32, 1552634194);
                                    } else {
                                       var32 = (1000460618 - (-639219294)) / 10
                                             + (-2058454758)
                                          ^ 1798907133;
                                    }
                                    continue;
                                 case -466794001:
                                    var125 = 1;
                                    var32 = 180174519;
                                    var32 = lk.O(var32, 420867403);
                              }

                              while (true) {
                                 switch (var32) {
                                    case -1716627541:
                                       return (boolean)var125;
                                    case -1716627540:
                                    default:
                                       int var34 = var125;
                                       boolean var13 = var6.isAir();
                                       boolean var14 = nB.n(var6);
                                       if (!var14) {
                                          var32 = 1486465167;
                                          var32 = lk.R(var32, -1606701414);
                                       } else {
                                          var32 = -360597128;
                                          var32 = lk.Q(var32, -1064521956);
                                       }

                                       label393:
                                       while (true) {
                                          switch (var32) {
                                             case 1251841595:
                                                var125 = 0;
                                                var32 = Math.max(-131982482 + (813550262), 1803798435)
                                                   - (-844829665);
                                                break label393;
                                             case 1251841596:
                                                var125 = 1;
                                                var32 = -131982482;
                                                var32 = lk.U(var32, 1543686015);
                                                break label393;
                                             case 1251841597:
                                                if (var6.getCollisionShape(var0, var3).isEmpty()) {
                                                   var32 = 832179758;
                                                   var32 = lk.T(var32, -1019159330);
                                                } else {
                                                   var32 = Math.max(
                                                         ((-360597128) + (1716897242)) / 3,
                                                         26527510
                                                      )
                                                      - 789749613
                                                      + (1589491170);
                                                }
                                                break;
                                             case 1251841598:
                                             default:
                                                if (!var13) {
                                                   var32 = -1826540673;
                                                   var32 = lk.S(var32, 1186037954);
                                                } else {
                                                   var32 = Math.max(832179758, 1374580983)
                                                      + -122739387;
                                                }
                                                break;
                                             case 1251841599:
                                                GuiDraw.mixJava(
                                                   12,
                                                   1,
                                                   Float.intBitsToFloat(1065353216)
                                                );
                                                ol.a();
                                                var32 = -1787166449 / 3 + (-1756270228);
                                          }
                                       }

                                       int var15;
                                       boolean var16;
                                       switch (var32) {
                                          case -1646339197:
                                             throw null;
                                          case -1646339196:
                                          default:
                                             var15 = var125;
                                             var16 = var7.isAir();
                                             if (!var7.getFluidState().isEmpty()) {
                                                var32 = (
                                                      Math.max(-761642943 ^ -1879917387, -1671192204)
                                                         ^ 1955672574
                                                   )
                                                   + (1305240361)
                                                   + 1081862930;
                                             } else {
                                                var32 = 1166862171;
                                                var32 = lk.V(var32, -648691378);
                                             }

                                             switch (var32) {
                                                case -1203627194:
                                                   var125 = 0;
                                                   var32 = Math.max(
                                                         (-1427734017) * 1769499529 ^ -526610061,
                                                         535938240
                                                      )
                                                      - (1823337582);
                                                   break;
                                                case -1203627193:
                                                   cg.j(-1);
                                                   fI.B(
                                                      (boolean)((int)1983947219L ^ true),
                                                      (boolean)((int)-841521140L ^ true),
                                                      (boolean)((int)620210222L ^ true),
                                                      Long.parseUnsignedLong("b4ru6k8sievev", 32) ^ -5589030212497605163L,
                                                      4,
                                                      Long.parseUnsignedLong("5vb48obm8cirs", 32) ^ 6894035500370643736L
                                                   );
                                                case -1203627195:
                                                default:
                                                   var125 = 1;
                                                   var32 = -1427734017;
                                                   var32 = lk.W(var32, -1412909859);
                                             }
                                       }

                                       while (true) {
                                          switch (var32) {
                                             case -1287399343:
                                                rj.j(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("7sm8sjvgu20hp", 32) ^ 9104339594721165881L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("5u72frbqs7af4", 32) ^ 6984044923989502436L),
                                                   0.5,
                                                   (boolean)(1),
                                                   (boolean)((int)-104003263L ^ true),
                                                   1
                                                );
                                                var32 = 969335375;
                                                var32 = lk.a(var32, -1139793343);
                                                break;
                                             case -1287399342:
                                             default:
                                                int var17 = var125;
                                                boolean var18 = nB.n(var7);
                                                boolean var19 = e(var0, var4, var7);
                                                boolean var20 = hU.s(var7);
                                                boolean var21 = var8.isEmpty();
                                                if (var21) {
                                                   var32 = (
                                                         -1549064477 - -766518724 + 794106174
                                                            ^ -706811775
                                                      )
                                                      + (-1860331862);
                                                } else {
                                                   var32 = Math.max(
                                                            Math.max(-204804963, -1360866372)
                                                               / (8),
                                                            -365338600
                                                         )
                                                         * (809623257)
                                                      ^ 269913720;
                                                }

                                                double var128;
                                                switch (var32) {
                                                   case 1720460300:
                                                      var128 = var8.getMax(Axis.Y);
                                                      var32 = Math.max(-437493915, 1362270296) / 11 * -63125245 + (664571319);
                                                      break;
                                                   case 1720460301:
                                                      throw null;
                                                   case 1720460302:
                                                   default:
                                                      var128 = Double.longBitsToDouble(Long.parseUnsignedLong("921lf4a74j0q6", 32) ^ -7996511525398805690L);
                                                      var32 = -437493915;
                                                      var32 = lk.X(var32, 303861430);
                                                }

                                                double var22;
                                                switch (var32) {
                                                   case 1459745277:
                                                   default:
                                                      var22 = var128;
                                                      if (!var21) {
                                                         var32 = 2024240054;
                                                         var32 = lk.Y(var32, -1951172884);
                                                      } else {
                                                         var32 = (1900508685 * 843665229 ^ -790226984)
                                                               * 479066903
                                                               * (-1769255203)
                                                            - 305502862;
                                                      }
                                                      break;
                                                   case 1459745278:
                                                      py.G(-8, 0);
                                                      return false;
                                                }

                                                label380:
                                                while (true) {
                                                   switch (var32) {
                                                      case 2031473750:
                                                         if (!var19) {
                                                            var32 = -1837544664;
                                                            var32 = lk.ac(var32, -855501088);
                                                         } else {
                                                            var32 = (
                                                                     (1900508685) * 843665229
                                                                        ^ -790226984
                                                                  )
                                                                  * (479066903)
                                                                  * -1769255203
                                                               - (305502862);
                                                         }
                                                         break;
                                                      case 2031473751:
                                                         break label426;
                                                      case 2031473752:
                                                         if (!var16) {
                                                            var32 = 261223594;
                                                            var32 = lk.aa(var32, -920613213);
                                                         } else {
                                                            var32 = (
                                                                     1900508685 * (843665229)
                                                                        ^ -790226984
                                                                  )
                                                                  * 479066903
                                                                  * -1769255203
                                                               - 305502862;
                                                         }
                                                         break;
                                                      case 2031473753:
                                                      default:
                                                         if (!var9) {
                                                            var32 = Math.max(
                                                                  Math.max(474359368, -1758730671),
                                                                  -686829747
                                                               )
                                                               - (-1557114384);
                                                         } else {
                                                            var32 = 1449751774;
                                                            var32 = lk.Z(var32, 1574175707);
                                                         }
                                                         break;
                                                      case 2031473754:
                                                         var129 = i(var8);
                                                         var32 = Math.max(Math.max(1267591713, -929936624), -1570563165)
                                                            ^ 888629920;
                                                         break label380;
                                                      case 2031473755:
                                                         if (var20) {
                                                            var32 = 1900508685;
                                                            var32 = lk.ad(var32, 1668687454);
                                                         } else {
                                                            var32 = ((1449751774) / 13 + 1944237853)
                                                                  / 13
                                                               + 655102374
                                                               + 1218236210;
                                                         }
                                                         break;
                                                      case 2031473756:
                                                         if (!var18) {
                                                            var32 = Math.max(
                                                                     -124257409 + (-1647794929)
                                                                        ^ -1857737785,
                                                                     -2104776658
                                                                  )
                                                                  / (8)
                                                               ^ 2045863231;
                                                         } else {
                                                            var32 = 1900508685;
                                                            var32 = lk.ab(var32, -984906631);
                                                         }
                                                         break;
                                                      case 2031473757:
                                                         var129 = b;
                                                         var32 = Math.max(
                                                               Math.max(1267591713, -929936624),
                                                               -1570563165
                                                            )
                                                            ^ 888629920;
                                                         break label380;
                                                   }
                                                }

                                                while (true) {
                                                   switch (var32) {
                                                      case 2138734720:
                                                         mJ.h(
                                                            0,
                                                            31,
                                                            0,
                                                            -8233,
                                                            12,
                                                            0,
                                                            -1,
                                                            2
                                                         );
                                                         var32 = (-1166642068)
                                                            - (594067428)
                                                            - (-1318405937)
                                                            - -1791597711
                                                            - 1329204026;
                                                         break;
                                                      case 2138734721:
                                                      default:
                                                         double[] var24 = var129;
                                                         int var25 = 0;
                                                         boolean var26 = false;
                                                         int var27 = 0;
                                                         int var28 = 0;
                                                         if (var9) {
                                                            var32 = -1355520667
                                                               + (857176373)
                                                               - (1700417484);
                                                         } else {
                                                            var32 = -1801231657;
                                                            var32 = lk.ae(var32, 349169941);
                                                         }

                                                         label368:
                                                         while (true) {
                                                            BlockPos var29;
                                                            BlockState var30;
                                                            switch (var32) {
                                                               case 2096205513:
                                                                  var125 = 1;
                                                                  var32 = 812241780;
                                                                  var32 = lk.e(var32, -1623623936);
                                                                  break label368;
                                                               case 2096205514:
                                                                  var125 = 0;
                                                                  var32 = 812241780;
                                                                  var32 = lk.f(var32, 1103369721);
                                                                  break label368;
                                                               case 2096205515:
                                                                  InvUtils.quickSwap();
                                                                  var32 = (-1711422831) / 3
                                                                     - (-320522604);
                                                                  continue;
                                                               case 2096205516:
                                                                  if (var2) {
                                                                     var32 = 1308265917;
                                                                     var32 = lk.ak(var32, 414346088);
                                                                  } else {
                                                                     var32 = 742755086;
                                                                     var32 = lk.aj(var32, 1768519313);
                                                                  }
                                                                  continue;
                                                               case 2096205517:
                                                                  if (var5.getFluidState().isEmpty()) {
                                                                     var32 = 742755086;
                                                                     var32 = lk.d(var32, -1736461027);
                                                                  } else {
                                                                     var32 = 801145605;
                                                                     var32 = lk.c(var32, -1558241541);
                                                                  }
                                                                  continue;
                                                               case 2096205518:
                                                               default:
                                                                  var29 = var3.up();
                                                                  var25 = var0.isPosLoaded(var29);
                                                                  if (var25 == 0) {
                                                                     var32 = Math.max(-1801231657 - -40341126, -1509491714)
                                                                           - -698851066
                                                                           + (-958327298)
                                                                        ^ -360825286;
                                                                     continue;
                                                                  }

                                                                  var32 = (
                                                                           503844308
                                                                              ^ -1141264549
                                                                              ^ 894288736
                                                                        )
                                                                        * -1195717371
                                                                        / (8)
                                                                     - 1344888621;
                                                                  switch (var32) {
                                                                     case -1550931351:
                                                                     default:
                                                                        var30 = var0.getBlockState(var29);
                                                                        var26 = var30.isAir();
                                                                        var27 = nB.n(var30);
                                                                        if (var27 == 0) {
                                                                           var32 = 1846769216;
                                                                           var32 = lk.af(var32, -1264742929);
                                                                        } else {
                                                                           var32 = Math.max(
                                                                                 (1197217351)
                                                                                    / (9)
                                                                                    / (2),
                                                                                 941668097
                                                                              )
                                                                              ^ 878550985
                                                                              ^ 79323861;
                                                                        }
                                                                        break;
                                                                     case -1550931350:
                                                                        throw null;
                                                                  }
                                                            }

                                                            while (true) {
                                                               switch (var32) {
                                                                  case 147278361:
                                                                  default:
                                                                     if (!var26) {
                                                                        var32 = 1282934711;
                                                                        var32 = lk.ag(var32, -1059658423);
                                                                     } else {
                                                                        var32 = (633356663 - 101368463)
                                                                              * -442964335
                                                                              * -116070107
                                                                           - 913383917;
                                                                     }
                                                                     continue;
                                                                  case 147278362:
                                                                     if (var30.getCollisionShape(var0, var29).isEmpty()) {
                                                                        var32 = ((633356663) - 101368463)
                                                                              * -442964335
                                                                              * -116070107
                                                                           - (913383917);
                                                                     } else {
                                                                        var32 = Math.max(
                                                                              (1197217351) / 9 / 2,
                                                                              941668097
                                                                           )
                                                                           ^ 878550985
                                                                           ^ 79323861;
                                                                     }
                                                                     continue;
                                                                  case 147278363:
                                                                     var125 = 1;
                                                                     var32 = 367644998;
                                                                     var32 = lk.ah(var32, 1680022711);
                                                                     break;
                                                                  case 147278364:
                                                                     nA.c();
                                                                     var32 = -1503511408;
                                                                     var32 = lk.b(var32, 599493088);
                                                                     continue;
                                                                  case 147278365:
                                                                     var125 = 0;
                                                                     var32 = Math.max(
                                                                           Math.max(367644998, 1030812379),
                                                                           -939776624
                                                                        )
                                                                        + (794412611);
                                                               }

                                                               switch (var32) {
                                                                  case 1825224989:
                                                                     ua.e(
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("8onfii63oik52", 32) ^ -5499472863091404638L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("bd39q4h950kaq", 32) ^ -8539605390750363302L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("egtd57kdshod0", 32) ^ -6328501694484651616L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("7ogdoaar88rhv", 32) ^ -4345489500046856641L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("2ui6kom8e4tm8", 32) ^ 8018893081537574600L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("42h0i1a8demgc", 32) ^ 9125438581548472844L)
                                                                     );
                                                                     ly.t(
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("1h69oq3ckpcq0", 32) ^ -6383508527170931904L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("230ttnus5b6la", 32) ^ 2414982456329738922L),
                                                                        (boolean)((int)596895645L ^ true),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("bdsnk685v0i4i", 32) ^ -658382949717096302L)
                                                                     );
                                                                     return (boolean)(0);
                                                                  case 1825224990:
                                                                  default:
                                                                     var28 = var125;
                                                                     var32 = -1801231657;
                                                                     var32 = lk.ai(var32, -557135962);
                                                                     continue label368;
                                                               }
                                                            }
                                                         }

                                                         int var35;
                                                         switch (var32) {
                                                            case -1000708763:
                                                            default:
                                                               var35 = var125;
                                                               if (var2) {
                                                                  var32 = 485169013;
                                                                  var32 = lk.g(var32, -2085852483);
                                                               } else {
                                                                  var32 = ((1757482385) - (352793104))
                                                                        * (-1391611877)
                                                                     + (-117741033);
                                                               }
                                                               break;
                                                            case -1000708762:
                                                               lO.j(Double.longBitsToDouble(Long.parseUnsignedLong("75d7t4p5kp3q2", 32) ^ 8265509557045595970L));
                                                               return gT.l(
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("c5cet71n31llq", 32) ^ -9029192543464532294L),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("5qm2nn3i8dj1m", 32) ^ 2114536476670086198L),
                                                                  1000,
                                                                  10,
                                                                  16,
                                                                  1
                                                               );
                                                         }

                                                         label355:
                                                         while (true) {
                                                            switch (var32) {
                                                               case -418692944:
                                                               default:
                                                                  if (var35 != 0) {
                                                                     var32 = 864247177;
                                                                     var32 = lk.h(var32, -1435242998);
                                                                  } else {
                                                                     var32 = (1757482385 - (352793104))
                                                                           * (-1391611877)
                                                                        + -117741033;
                                                                  }
                                                                  break;
                                                               case -418692943:
                                                                  break label426;
                                                               case -418692942:
                                                                  var125 = 1;
                                                                  var32 = 1728970782;
                                                                  var32 = lk.j(var32, 1714778079);
                                                                  break label355;
                                                               case -418692941:
                                                                  var125 = 0;
                                                                  var32 = (1728970782)
                                                                     - 32356010
                                                                     - (-101834348)
                                                                     + 461511192;
                                                                  break label355;
                                                               case -418692940:
                                                                  if (var6.getFluidState().isEmpty()) {
                                                                     var32 = 1757482385;
                                                                     var32 = lk.i(var32, 931471355);
                                                                  } else {
                                                                     var32 = 1844268326
                                                                           * (-1762095545)
                                                                           * 1325649647
                                                                        + (38386909);
                                                                  }
                                                            }
                                                         }

                                                         switch (var32) {
                                                            case -2035006984:
                                                            default:
                                                               break;
                                                            case -2035006983:
                                                               sZ.P();
                                                         }

                                                         int var36 = var125;
                                                         Boolean var31 = wg.e(
                                                            var1.getY(),
                                                            (boolean)(0),
                                                            (boolean)(1),
                                                            true,
                                                            (boolean)((int)235530962L ^ true),
                                                            var10,
                                                            (boolean)var11,
                                                            (boolean)var34,
                                                            var13,
                                                            var14,
                                                            (boolean)var15,
                                                            var16,
                                                            (boolean)var17,
                                                            var18,
                                                            var19,
                                                            var20,
                                                            var9,
                                                            var21,
                                                            var22,
                                                            var24,
                                                            (boolean)var25,
                                                            var26,
                                                            (boolean)var27,
                                                            (boolean)var28,
                                                            var2,
                                                            (boolean)var35,
                                                            (boolean)var36
                                                         );
                                                         if (var31 == null) {
                                                            var32 = -978916740;
                                                            var32 = lk.k(var32, 116381010);
                                                            continue label426;
                                                         }

                                                         var32 = 858348325;
                                                         var32 = lk.l(var32, -777360379);
                                                         switch (var32) {
                                                            case -925531706:
                                                               break label426;
                                                            case -925531705:
                                                            default:
                                                               return var31;
                                                         }
                                                   }
                                                }
                                          }
                                       }
                                    case -1716627539:
                                       EventBus.LogAction.values();
                                       var32 = 1603500911 * (-674637943) / (3)
                                          - (-1733569399);
                                 }
                              }
                           }
                        }

                        pG.S(5);
                        cg.f(
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("fkahmtpr1vegd", 32) ^ 5028892331724487181L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4mrggdt0s73np", 32) ^ 8403172024750673657L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3evdle13ght7j", 32) ^ 620851817479730419L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d9dri7889rj32", 32) ^ 1484906095861156962L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("euqhkbkl59r85", 32) ^ 5808012244194487557L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9pgf764ilvdiv", 32) ^ 2536062263452743263L)
                        );
                        return (boolean)(1);
                     case 614366402:
                        if (!var0.isPosLoaded(var4)) {
                           var32 = -1682788597
                              + (-545434870)
                              - (-692295427)
                              - 2144672857;
                        } else {
                           var32 = 521707940;
                           var32 = lk.I(var32, -1207220322);
                        }
                        break;
                     case 614366403:
                        VisualBridge.failureCount();
                        var32 = 531723345 / 5 + -1659943602 + 667974156;
                  }
               }
            case 1141240122:
               return (boolean)(0);
            case 1141240123:
               rp.p(1);
               return py.D(
                  (boolean)((int)724553434L ^ true),
                  (boolean)((int)1631210895L ^ true),
                  Long.parseUnsignedLong("9qc0kco1t087f", 32) ^ -7120168582489562929L,
                  13L,
                  1,
                  -1
               );
            case 1141240124:
               if (var1.getY() <= (-64)) {
                  var32 = Math.max(
                        (2058813149) + (979709264) - 1044450457, -928258849
                     )
                     ^ 853470892;
               } else {
                  var32 = -1774664700;
                  var32 = lk.F(var32, -888537649);
               }
               break;
            case 1141240125:
            default:
               if (var0 != null) {
                  var32 = 955886973;
                  var32 = lk.D(var32, -2023054110);
               } else {
                  var32 = Math.max(2058813149 + 979709264 - 1044450457, -928258849)
                     ^ 853470892;
               }
               break;
            case 1141240126:
               if (var1 != null) {
                  var32 = (-907590699) - (209881210) + (-2036255263);
               } else {
                  var32 = 2058813149;
                  var32 = lk.E(var32, 556437646);
               }
               break;
            case 1141240127:
               if (uR.f(var0, var1)) {
                  var32 = (539614517) / 11 / (15)
                     + (-941212336)
                     - -2079182067;
               } else {
                  var32 = (Math.max(-1963507708, -714774454) / (10) ^ -981308316)
                        / 3
                     - -793129668;
               }
         }
      }
   }

   private static double[] i(VoxelShape var0) {
      int var7 = (-1121143932 + (-297054199)) / 5 - 2050352221;

      label56:
      while (true) {
         switch (var7) {
            case 1960975446:
               List var1 = var0.getBoundingBoxes();
               int var2 = var1.size();
               if (var2 == 0) {
                  var7 = -1617527115;
                  var7 = lk.bi(var7, 847757569);
               } else {
                  var7 = (-1207797725 + (-89689648) ^ -2055619030) - (-1871804150);
               }

               switch (var7) {
                  case -1486762291:
                  default:
                     return b;
                  case -1486762290:
                     break label56;
                  case -1486762289:
                     double[] var3 = new double[var2 * (6)];
                     int var4 = 0;
                     var7 = 396528269;
                     var7 = lk.bj(var7, 409686054);

                     while (true) {
                        switch (var7) {
                           case 1684562015:
                              Box var5 = (Box)var1.get(var4);
                              int var6 = var4 * 6;
                              var3[var6] = var5.minX;
                              var3[var6 + (1)] = var5.minY;
                              var3[var6 + 2] = var5.minZ;
                              var3[var6 + 3] = var5.maxX;
                              var3[var6 + (4)] = var5.maxY;
                              var3[var6 + 5] = var5.maxZ;
                              var4++;
                              var7 = (396528269) + -777934869 - -2065968618;
                              break;
                           case 1684562016:
                              return var3;
                           case 1684562017:
                              break label56;
                           case 1684562018:
                           default:
                              if (var4 < var2) {
                                 var7 = (
                                          Math.max(-1402206944, 610958393)
                                             + (2067202756)
                                             - -1655384281
                                       )
                                       / (13)
                                    - (-1681594467);
                              } else {
                                 var7 = ((-1878400004) / (3) - 1007606193)
                                       * 1115164507
                                       * (1805967299)
                                    + (-957024617);
                              }
                        }
                     }
               }
            case 1960975447:
               break label56;
            case 1960975448:
               if (var0.isEmpty()) {
                  var7 = -480641947 - (1853349899);
               } else {
                  var7 = -154272881;
                  var7 = lk.bh(var7, -556839730);
               }
               break;
            case 1960975449:
            default:
               if (var0 != null) {
                  var7 = Math.max(-2146728595, 53451698) + (1907523750);
               } else {
                  var7 = 125028548;
                  var7 = lk.bg(var7, 1649767421);
               }
               break;
            case 1960975450:
               return b;
         }
      }

      eH.E(5, 0, 5);
      return ua.t(2, Float.intBitsToFloat(0), -1);
   }

}
