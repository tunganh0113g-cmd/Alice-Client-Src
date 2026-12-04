package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BaseDiggerBridge;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.keybind.KeyModifiers;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.ModuleMessages;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.render.ScreenPass;
import com.nnpg.aliceclient.utils.DamageUtils;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.block.BlockState;
import net.minecraft.block.HopperBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class hY {
   private static final int a = 2;
   private static final int b = 3;
   private static final int c = 64;
private hY() {
   }

   public static qc a(
      List<BlockPos> var0,
      Vec3d var1,
      gK var2,
      double var3,
      MinecraftClient var5,
      boolean var6,
      Predicate<BlockPos> var7,
      Set<BlockPos> var8,
      int var9,
      ToDoubleFunction<BlockPos> var10
   ) {
      int var22 = -1216055766 - -1162383996;

      label368:
      while (true) {
         ArrayList var11;
         Iterator var12;
         switch (var22) {
            case -53671771:
               break label368;
            case -53671770:
            default:
               if (var0 != null) {
                  var22 = -494327357;
                  var22 = jj.jh(var22, -1934112144);
               } else {
                  var22 = 1864110479;
                  var22 = jj.jg(var22, -331360132);
               }
               continue;
            case -53671769:
               if (!var0.isEmpty()) {
                  var22 = 1130435318;
                  var22 = jj.jB(var22, -1844093508);
               } else {
                  var22 = (1864110479 + -81285566) * -94248909
                     - -1756789612
                     + (1485797018);
               }
               continue;
            case -53671768:
               if (var5 == null) {
                  var22 = 1864110479;
                  var22 = jj.jE(var22, 834280343);
               } else {
                  var22 = 1035215880;
                  var22 = jj.jD(var22, -1922843079);
               }
               continue;
            case -53671767:
               return null;
            case -53671766:
               if (var1 != null) {
                  var22 = (-552921097) / (6) - -38481748;
               } else {
                  var22 = 1864110479;
                  var22 = jj.jC(var22, 1938712925);
               }
               continue;
            case -53671765:
               var11 = new ArrayList(var0.size());
               var12 = var0.iterator();
               var22 = (-2134297168) - (270477279) + 1516416476;
         }

         label366:
         while (true) {
            BlockPos var25;
            switch (var22) {
               case -888357973:
                  var25 = (BlockPos)var12.next();
                  if (var7 != null) {
                     var22 = 1830273571;
                     var22 = jj.jG(var22, -799473252);
                  } else {
                     var22 = (2146426082 + (-1281086856)) / 7
                        + -1703263807;
                  }
                  break;
               case -888357972:
                  throw null;
               case -888357971:
               default:
                  if (var12.hasNext()) {
                     var22 = -1980076990;
                     var22 = jj.jF(var22, 1825483962);
                  } else {
                     var22 = (611617584) + (1423052148) - (-1371939594);
                  }
                  continue;
               case -888357970:
                  ArrayList var23 = var11;
                  if (var11.isEmpty()) {
                     var22 = Math.max(
                           Math.max(664881335, -1771650285)
                              - 1098571281
                              + 851923298,
                           1974099562
                        )
                        ^ 44893437;
                  } else {
                     var22 = 1053146438;
                     var22 = jj.jQ(var22, -885081528);
                  }

                  label352:
                  while (true) {
                     Box var10000;
                     switch (var22) {
                        case 1996970646:
                           if (var23.isEmpty()) {
                              var22 = 418072168;
                              var22 = jj.jV(var22, 287313088);
                           } else {
                              var22 = (Math.max(694430250, -994332512) ^ -1507223964)
                                 - (407265717);
                           }
                           continue;
                        case 1996970648:
                           ur.a();
                        case 1996970647:
                        default:
                           var23 = new ArrayList(var0.size());
                           Iterator var24 = var0.iterator();
                           var22 = 636247737;
                           var22 = jj.jR(var22, 638247397);

                           label346:
                           while (true) {
                              switch (var22) {
                                 case 1305068024:
                                 default:
                                    if (!var24.hasNext()) {
                                       var22 = 1053146438 / (11) / 6 - -1981013882;
                                       continue label352;
                                    }

                                    var22 = 72818267 + (1232249759);
                                    continue;
                                 case 1305068025:
                                    x.a();
                                    gC.h(0, 1, 100);
                                 case 1305068026:
                              }

                              BlockPos var26 = (BlockPos)var24.next();
                              if (var7 != null) {
                                 var22 = -178460218 - -896496786;
                              } else {
                                 var22 = -1987780149;
                                 var22 = jj.jS(var22, -2019826739);
                              }

                              while (true) {
                                 switch (var22) {
                                    case 718036566:
                                       throw null;
                                    case 718036567:
                                       var23.add(var26);
                                       var22 = 636247737;
                                       var22 = jj.jU(var22, -430367206);
                                       continue label346;
                                    case 718036568:
                                    default:
                                       if (!var7.test(var26)) {
                                          var22 = (1501943331) * -2145793907
                                             + (-710219139)
                                             + 890280261
                                             - (-1944748308)
                                             - -1689849916;
                                       } else {
                                          var22 = -1987780149;
                                          var22 = jj.jT(var22, 911377671);
                                       }
                                       break;
                                    case 718036569:
                                       var22 = ((636247737) - -1026477348) / (2)
                                          - -473705482;
                                       continue label346;
                                 }
                              }
                           }
                        case 1996970649:
                           if (var5.player == null) {
                              var22 = 905913728;
                              var22 = jj.jX(var22, 1042821168);
                           } else {
                              var22 = -158575539;
                              var22 = jj.jW(var22, -1248229429);
                           }
                           continue;
                        case 1996970650:
                           return null;
                        case 1996970651:
                           var10000 = var5.player.getBoundingBox();
                           var22 = Math.max(-947914907, 927706461) / 7
                              + -1541366967
                              - (1249582575);
                           break;
                        case 1996970652:
                           var10000 = null;
                           var22 = -947914907;
                           var22 = jj.jY(var22, -633920341);
                     }

                     switch (var22) {
                        case 1636547248:
                        default:
                           Box var13 = var10000;
                           ArrayList var14 = new ArrayList(var23.size());
                           ArrayList var15 = null;
                           Iterator var16 = var23.iterator();
                           var22 = 1414813187;
                           var22 = jj.jZ(var22, -343563861);

                           label330:
                           while (true) {
                              BlockPos var17;
                              SchematicWork var18;
                              switch (var22) {
                                 case -950878836:
                                    var14.sort((var3x, var4) -> f(var2, var1, var3x.a(), d(var3x, var2, var10), var4.a(), d(var4, var2, var10)));
                                    qE var28 = new qE();
                                    qc var29 = g(var14, var1, var2, 2, var3, var5, var28, var6, var8, var9);
                                    if (var29 == null) {
                                       var22 = Math.max(965210197 + (-615109746), 1787966850)
                                             - (83434134)
                                          ^ -517745275;
                                    } else {
                                       var22 = -2093669462 + (-886316827) + 911854300;
                                    }

                                    while (true) {
                                       switch (var22) {
                                          case -2068131991:
                                          default:
                                             var29 = g(var14, var1, var2, 1, var3, var5, var28, var6, var8, var9);
                                             var22 = -2093669462;
                                             var22 = jj.jA(var22, -1911891795);
                                             break;
                                          case -2068131990:
                                             throw null;
                                          case -2068131989:
                                             return var29;
                                       }
                                    }
                                 case -950878835:
                                    e(var14, var15, var23, var1, var13, var5, var6, var7);
                                    if (var14.isEmpty()) {
                                       var22 = (-823023969) / (3) - 676537509;
                                    } else {
                                       var22 = (1472623344) + 1402863789 - -468601327;
                                    }
                                    continue;
                                 case -950878834:
                                 default:
                                    if (var16.hasNext()) {
                                       var22 = 1737084981;
                                       var22 = jj.kb(var22, 1081962464);
                                    } else {
                                       var22 = -1994769655;
                                       var22 = jj.ka(var22, 245663682);
                                    }
                                    continue;
                                 case -950878833:
                                    break label368;
                                 case -950878832:
                                    return null;
                                 case -950878831:
                                    var17 = (BlockPos)var16.next();
                                    var18 = qY.n(var5, var17);
                                    if (var18 == SchematicWork.COMPLETE) {
                                       var22 = 1414813187;
                                       var22 = jj.kc(var22, -556325883);
                                       continue;
                                    }

                                    var22 = (685643781) / 3
                                       - 1118050341
                                       - -598070329
                                       - 392303133;
                              }

                              label328:
                              while (true) {
                                 BlockPos var19;
                                 switch (var22) {
                                    case -683735229:
                                       GuiSettings.get();
                                    case -683735228:
                                       var14.add(new hO(var17, var1.squaredDistanceTo(Vec3d.ofCenter(var17))));
                                       var22 = 1414813187;
                                       var22 = jj.jz(var22, 1367601091);
                                       continue label330;
                                    case -683735227:
                                       if (var18 == SchematicWork.PLACE) {
                                          var22 = (
                                                Math.max(-41988800, 1557991187) * -737624515
                                                   ^ 1169669181
                                                   ^ 1977109745
                                             )
                                             + (-2128361988);
                                       } else {
                                          var22 = -190450779;
                                          var22 = jj.kf(var22, 199494427);
                                       }
                                       continue;
                                    case -683735226:
                                       if (qY.y(var5, var17)) {
                                          var22 = 1368939816 + 755209456
                                             ^ 1205777899
                                             ^ -293977928;
                                       } else {
                                          var22 = -47172985;
                                          var22 = jj.jt(var22, 2014624847);
                                       }
                                       continue;
                                    case -683735225:
                                       var19 = qY.x(var5, var17);
                                       if (var19 == null) {
                                          var22 = -1045107660 / (16)
                                                + (607715613)
                                             ^ -143963992;
                                          continue;
                                       }

                                       var22 = Math.max(
                                             (-290981909 / (7) + (-530679021))
                                                / 15,
                                             438475361
                                          )
                                          ^ -755690831;
                                       break;
                                    case -683735224:
                                       if (var13 != null) {
                                          var22 = (
                                                   -1044708883 * (1925060693)
                                                      - (-168328153)
                                                )
                                                * (1206168883)
                                             ^ 2051192110;
                                       } else {
                                          var22 = -47172985;
                                          var22 = jj.jq(var22, -1818066832);
                                       }
                                       continue;
                                    case -683735223:
                                       if (var18 != SchematicWork.BREAK_REPLACE) {
                                          var22 = 1213732836;
                                          var22 = jj.jo(var22, 379085040);
                                       } else {
                                          var22 = (-2129610124) / 9
                                             - (-1096978942)
                                             + (-1544090812);
                                       }
                                       continue;
                                    case -683735222:
                                       var19 = c(var5, var17);
                                       if (var19 == null) {
                                          var22 = 1414813187;
                                          var22 = jj.jw(var22, -1867411233);
                                          continue label330;
                                       }

                                       var22 = -1226507914;
                                       var22 = jj.jx(var22, 988280908);
                                       break;
                                    case -683735221:
                                       var22 = 1414813187;
                                       var22 = jj.ju(var22, -1701351021);
                                       continue label330;
                                    case -683735220:
                                       var22 = 1414813187;
                                       var22 = jj.ke(var22, -2118560426);
                                       continue label330;
                                    case -683735219:
                                       if (var6) {
                                          var22 = Math.max(-1777382200, 170529070) - (854264284);
                                       } else {
                                          var22 = (-1189196991)
                                                - -115926144
                                                + -961274782
                                                + 277005244
                                             ^ -182079648
                                             ^ -1255888901;
                                       }
                                       continue;
                                    case -683735218:
                                    default:
                                       if (var18 == SchematicWork.WAIT) {
                                          var22 = (-1551354474 ^ 1440607701 ^ -1183389212)
                                             + 2003019664
                                             - -280505877;
                                       } else {
                                          var22 = 1993506388;
                                          var22 = jj.kd(var22, 366263031);
                                       }
                                       continue;
                                    case -683735217:
                                       var14.add(new hO(var17, var1.squaredDistanceTo(Vec3d.ofCenter(var17))));
                                       var22 = 1414813187 + (178093737) ^ -1717343966;
                                       continue label330;
                                    case -683735216:
                                       if (j(var17, var13)) {
                                          var22 = 977900357;
                                          var22 = jj.js(var22, -995960738);
                                       } else {
                                          var22 = -47172985;
                                          var22 = jj.jr(var22, -768767865);
                                       }
                                       continue;
                                    case -683735215:
                                       if (var18 == SchematicWork.ADJUST) {
                                          var22 = (-2129610124) / (9)
                                             - (-1096978942)
                                             + -1544090812;
                                       } else {
                                          var22 = -1203484203;
                                          var22 = jj.jp(var22, -1272608213);
                                       }
                                       continue;
                                    case -683735214:
                                       if (qY.t(var5, var17)) {
                                          var22 = -2050188940;
                                          var22 = jj.jv(var22, -2064866522);
                                       } else {
                                          var22 = (-1189196991)
                                                - (-115926144)
                                                + (-961274782)
                                                + 277005244
                                             ^ -182079648
                                             ^ -1255888901;
                                       }
                                       continue;
                                 }

                                 while (true) {
                                    switch (var22) {
                                       case -925398835:
                                          throw null;
                                       case -925398834:
                                          if (!qY.u(var19)) {
                                             var22 = 1414813187;
                                             var22 = jj.jy(var22, 36206970);
                                             continue label330;
                                          }

                                          var22 = (-488168999) - -1162413493 - (-134655185)
                                             ^ -119448434;
                                          break;
                                       case -925398833:
                                          var15 = new ArrayList(4);
                                          var22 = (1712455173 * (-788566699) ^ 207074287)
                                                * (1561430745)
                                             + (1465810556);
                                          break;
                                       case -925398832:
                                       default:
                                          HashSet var20 = new HashSet();
                                          var22 = 1156261414 / (15) / (9)
                                             + 962405077;

                                          label321:
                                          while (true) {
                                             BlockPos var21;
                                             switch (var22) {
                                                case 970969974:
                                                   if (var20.size() < (8)) {
                                                      var22 = -107882446;
                                                      var22 = jj.ki(var22, 712695647);
                                                   } else {
                                                      var22 = Math.max(-2141768683, 123333892)
                                                         - 234753219
                                                         - (-1082389305);
                                                   }
                                                   continue;
                                                case 970969975:
                                                   if (var7 != null) {
                                                      var22 = -352751975;
                                                      var22 = jj.jm(var22, -144086726);
                                                   } else {
                                                      var22 = 149928796;
                                                      var22 = jj.jl(var22, -560872048);
                                                   }
                                                   continue;
                                                case 970969976:
                                                default:
                                                   if (var19 != null) {
                                                      var22 = 1506357851;
                                                      var22 = jj.kh(var22, 115508573);
                                                   } else {
                                                      var22 = -2141768683;
                                                      var22 = jj.kg(var22, 1311149200);
                                                   }
                                                   continue;
                                                case 970969977:
                                                   var21 = qY.x(var5, var19);
                                                   if (var21 == null) {
                                                      var22 = -1365648890;
                                                      var22 = jj.jj(var22, 600792487);
                                                   } else {
                                                      var22 = (Math.max(-897209, -416691865) - -1259692772)
                                                            / 2
                                                         ^ -724035181;
                                                   }
                                                   break;
                                                case 970969978:
                                                   if (var19 == null) {
                                                      var22 = -1045107660 / 16 + 607715613
                                                         ^ -143963992;
                                                      continue label328;
                                                   }

                                                   var22 = 868692584 + 1891532815 ^ -1655021312;
                                                   continue;
                                                case 970969979:
                                                   if (!var7.test(var19)) {
                                                      var22 = -190450779;
                                                      var22 = jj.jn(var22, -2046215244);
                                                      continue label328;
                                                   }

                                                   var22 = Math.max((149928796) * 1014204585, 1819288169)
                                                      - (848318188);
                                                   continue;
                                                case 970969980:
                                                   break label368;
                                                case 970969981:
                                                   var14.add(new hO(var19, var1.squaredDistanceTo(Vec3d.ofCenter(var19))));
                                                   var22 = (1414813187) + (178093737) ^ -1717343966;
                                                   continue label330;
                                                case 970969982:
                                                   var19 = null;
                                                   var22 = Math.max(-2141768683, 123333892)
                                                      - (234753219)
                                                      - -1082389305;
                                                   continue;
                                                case 970969983:
                                                   if (!var20.add(var19)) {
                                                      var22 = -1169243033;
                                                      var22 = jj.ji(var22, 1603663076);
                                                   } else {
                                                      var22 = (-1713630465) - -853652722 + 1830947720;
                                                   }
                                                   continue;
                                             }

                                             while (true) {
                                                switch (var22) {
                                                   case -245645180:
                                                   default:
                                                      var22 = -2141768683;
                                                      var22 = jj.jk(var22, 1054115317);
                                                      continue label321;
                                                   case -245645179:
                                                      jV.e(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9gj1f9g34tea4", 32) ^ 2863215466670635332L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("bivtd2itu5ai9", 32) ^ -468465531660096951L),
                                                         Float.intBitsToFloat(0)
                                                      );
                                                      var22 = (625745501) * 365781479 ^ -1289674045;
                                                      break;
                                                   case -245645178:
                                                      var19 = var21;
                                                      var22 = 1156261414 / 15 / 9
                                                         + (962405077);
                                                      continue label321;
                                                }
                                             }
                                          }
                                       case -925398831:
                                          if (var15 == null) {
                                             var22 = (-757083800) * (-1091417265)
                                                + (1203791240)
                                                + -1218704337;
                                          } else {
                                             var22 = (1712455173 * -788566699 ^ 207074287)
                                                   * (1561430745)
                                                + (1465810556);
                                          }
                                          break;
                                       case -925398830:
                                          var15.add(var19);
                                          var22 = 1414813187 + (178093737) ^ -1717343966;
                                          continue label330;
                                    }
                                 }
                              }
                           }
                        case 1636547249:
                           return null;
                     }
                  }
            }

            while (true) {
               switch (var22) {
                  case -1579643920:
                  default:
                     if (!var7.test(var25)) {
                        var22 = -1594873786;
                        var22 = jj.jI(var22, -1474837024);
                     } else {
                        var22 = 2146426082;
                        var22 = jj.jH(var22, 895037624);
                     }
                     break;
                  case -1579643919:
                     var22 = -2134297168 - 270477279 + (1516416476);
                     continue label366;
                  case -1579643917:
                     br.q(2);
                  case -1579643918:
                     SchematicWork var27 = qY.n(var5, var25);
                     if (var27 == SchematicWork.COMPLETE) {
                        var22 = (-2134297168) - 270477279 + (1516416476);
                        continue label366;
                     }

                     var22 = Math.max(
                           (-525216471 + (-1340795983) ^ -1023277316)
                              / 8,
                           464527021
                        )
                        ^ -1256946071;

                     while (true) {
                        switch (var22) {
                           case -1364944702:
                              throw null;
                           case -1364944701:
                              if (qY.B(var5, var25)) {
                                 var22 = (917356711 / 12 + (2129476970)) * (-1420835135)
                                    - (-1433828132);
                              } else {
                                 var22 = -627318717;
                                 var22 = jj.jO(var22, 12390415);
                              }
                              break;
                           case -1364944700:
                           default:
                              if (var27 == SchematicWork.WAIT) {
                                 var22 = Math.max(
                                       -729773864 * -1420848557 / (10),
                                       -1425136348
                                    )
                                    + (-1241419526);
                              } else {
                                 var22 = 1351734861;
                                 var22 = jj.jJ(var22, 1865021374);
                              }
                              break;
                           case -1364944699:
                              if (var27 != SchematicWork.ADJUST) {
                                 var22 = 1872188079;
                                 var22 = jj.jN(var22, 864591095);
                              } else {
                                 var22 = (917356711 / 12 + (2129476970)) * -1420835135
                                    - (-1433828132);
                              }
                              break;
                           case -1364944698:
                              var11.add(var25);
                              var22 = ((-627318717) * (1967997923) - (-38176049)) * -1950313727
                                    + (1209815751)
                                 ^ 363999910;
                              break;
                           case -1364944697:
                              var22 = -2134297168;
                              var22 = jj.jP(var22, -399061962);
                              continue label366;
                           case -1364944696:
                              var22 = -2134297168;
                              var22 = jj.jK(var22, -88883935);
                              continue label366;
                           case -1364944695:
                              if (var27 != SchematicWork.BREAK_REPLACE) {
                                 var22 = -1063887856;
                                 var22 = jj.jM(var22, -1147739590);
                              } else {
                                 var22 = 917356711;
                                 var22 = jj.jL(var22, 566918890);
                              }
                        }
                     }
               }
            }
         }
      }

      lO.j(Double.longBitsToDouble(Long.parseUnsignedLong("31djsnmugjcqu", 32) ^ 3510130113944073054L));
      return null;
   }

   public static qc b(
      List<BlockPos> var0, Vec3d var1, gK var2, double var3, MinecraftClient var5, boolean var6, Predicate<BlockPos> var7, Set<BlockPos> var8, int var9
   ) {
      return a(var0, var1, var2, var3, var5, var6, var7, var8, var9, null);
   }

   private static BlockPos c(MinecraftClient var0, BlockPos var1) {
      int var6 = ((-749768056) + (-2031966498) ^ -241959121)
            / 15
            * (233588547)
         + 1524679022;
      switch (var6) {
         case -359190094:
         default:
            BlockPos var2 = var1;
            HashSet var3 = new HashSet();
            int var4 = 0;
            var6 = (66515617)
               + -1614671400
               + (-1512721591)
               + 857994183
               + -1379364480;

            label45:
            while (true) {
               BlockPos var5;
               switch (var6) {
                  case 712719620:
                     var5 = qY.q(var0, var2);
                     if (var5 == null) {
                        var6 = (1247396336) * 1164878135 ^ -1534521445;
                     } else {
                        var6 = Math.max(-745220731, 1058782112) * (1578491835)
                           - (-1880565545);
                     }
                     break;
                  case 712719621:
                     nu.n(
                        10,
                        5,
                        0,
                        8,
                        2,
                        0,
                        14
                     );
                     kN.p(8, 1, 1, 1);
                     return gZ.O(Long.parseUnsignedLong("csfdsq7k7m72r", 32) ^ 3585502118582477732L);
                  case 712719622:
                     return null;
                  case 712719623:
                     if (!var3.add(var2)) {
                        var6 = (-1835561642 + (451557260) ^ 387661964)
                           - (-1876998296);
                     } else {
                        var6 = -1751897332;
                        var6 = jj.kk(var6, 1424630223);
                     }
                     continue;
                  case 712719624:
                     return null;
                  case 712719625:
                  default:
                     if (var4 < (64)) {
                        var6 = (1071721828) / (13) / (3)
                           - (-685239577);
                     } else {
                        var6 = -548223193;
                        var6 = jj.kj(var6, -1843196884);
                     }
                     continue;
               }

               while (true) {
                  switch (var6) {
                     case -706112248:
                        ct.D(
                           2,
                           -10364,
                           1,
                           31,
                           16,
                           2
                        );
                        var6 = (Math.max(-364546392, 275986135) ^ -1751728855)
                           + -1038176910;
                        break;
                     case -706112247:
                        if (!qY.t(var0, var5)) {
                           var6 = Math.max(
                                    (302404531) / (7) * -1289758897,
                                    -720430320
                                 )
                                 / (5)
                              - 562026182;
                        } else {
                           var6 = (
                                    270024932 / 13
                                       ^ -1192113947
                                 )
                                 - (859319298)
                              ^ 1400674475;
                        }
                        break;
                     case -706112246:
                        return var5;
                     case -706112245:
                     default:
                        return null;
                     case -706112244:
                        var2 = var5;
                        var4++;
                        var6 = (66515617)
                           + (-1614671400)
                           + -1512721591
                           + (857994183)
                           + -1379364480;
                        continue label45;
                  }
               }
            }
         case -359190093:
            throw null;
      }
   }

   private static double d(hO var0, gK var1, ToDoubleFunction<BlockPos> var2) {
      int var3 = (-1750881101) - -803079024 + (-1399207487);

      while (true) {
         switch (var3) {
            case 1947957729:
               return var2.applyAsDouble(var0.a()) + var0.b();
            case 1947957730:
               iC.u(14, 255);
               var3 = -939977675;
               var3 = jj.hN(var3, -1713222804);
               break;
            case 1947957731:
               if (var2 == null) {
                  var3 = (794705937 * -138074133 / (8) - (-516568162))
                        / 7
                     ^ 1984670608;
               } else {
                  var3 = 2059524769;
                  var3 = jj.hQ(var3, 1550633499);
               }
               break;
            case 1947957732:
            default:
               if (var1 != gK.a) {
                  var3 = -1498359850;
                  var3 = jj.hP(var3, -1177977698);
               } else {
                  var3 = 794705937;
                  var3 = jj.hO(var3, 195369620);
               }
               break;
            case 1947957733:
               return var0.b();
         }
      }
   }

   private static void e(
      List<hO> var0, List<BlockPos> var1, List<BlockPos> var2, Vec3d var3, Box var4, MinecraftClient var5, boolean var6, Predicate<BlockPos> var7
   ) {
      int var11 = 1294896969;
      var11 = jj.lx(var11, 1008937423);

      while (true) {
         switch (var11) {
            case -1033809790:
               gZ.O(Long.parseUnsignedLong("bk5tjlg281pgd", 32) ^ -5037360106799307249L);
               CrystalAuraPlusPlusContract.dtapEnabledForMelee();
               return;
            case -1033809789:
               if (var1.isEmpty()) {
                  var11 = (-41874833) - (62140899) - 113015097 - (-341746160)
                     ^ -988917305;
               } else {
                  var11 = -267067386;
                  var11 = jj.lk(var11, -1307546621);
               }
               break;
            case -1033809788:
               return;
            case -1033809787:
               HashSet var8 = new HashSet(var2);
               Iterator var9 = var1.iterator();
               var11 = 1895463350;
               var11 = jj.ll(var11, 1140978245);

               label87:
               while (true) {
                  BlockPos var10;
                  switch (var11) {
                     case 109781683:
                        return;
                     case 109781684:
                     default:
                        if (var9.hasNext()) {
                           var11 = ((1014289473) / (12) ^ -840940974)
                                 + -865039954
                              ^ -1814977280;
                        } else {
                           var11 = -1515815332;
                           var11 = jj.lm(var11, -2021947491);
                        }
                        continue;
                     case 109781685:
                        return;
                     case 109781686:
                        var10 = (BlockPos)var9.next();
                        if (!var8.add(var10)) {
                           var11 = -734233926 + (1527744127) - -1220780958;
                        } else {
                           var11 = -1575126498 * -164253515 - -2021167311
                              ^ 259337432;
                        }
                  }

                  while (true) {
                     switch (var11) {
                        case 2014291153:
                           if (!var7.test(var10)) {
                              var11 = -1196736987;
                              var11 = jj.lp(var11, 1912320002);
                           } else {
                              var11 = Math.max(-1184864144, 2119773639) - (-526489777)
                                 ^ -673320575
                                 ^ 845714213;
                           }
                           break;
                        case 2014291154:
                           var0.add(new hO(var10, var3.squaredDistanceTo(Vec3d.ofCenter(var10))));
                           var11 = 1895463350;
                           var11 = jj.lw(var11, 201063678);
                           continue label87;
                        case 2014291155:
                           if (qY.t(var5, var10)) {
                              var11 = (Math.max(-1842776763, -1475520845) ^ -106845718)
                                 - (-643999101);
                           } else {
                              var11 = (-958757272 - (888978640) ^ 240353429)
                                       / 11
                                    + (-508942083)
                                 ^ -1595275481;
                           }
                           break;
                        case 2014291156:
                           var11 = 1895463350;
                           var11 = jj.lq(var11, -900399057);
                           continue label87;
                        case 2014291157:
                           var11 = Math.max(1895463350, -1000086467) * (1155125849)
                              + (-1000765842);
                           continue label87;
                        case 2014291158:
                           var11 = 1895463350;
                           var11 = jj.lu(var11, -1215086713);
                           continue label87;
                        case 2014291159:
                        default:
                           var11 = Math.max(1895463350, -1000086467) * (1155125849)
                              + (-1000765842);
                           continue label87;
                        case 2014291160:
                           if (!qY.m(var5, var10, null)) {
                              var11 = -119623430 + (-522484766) ^ -1581936634;
                           } else {
                              var11 = (
                                    Math.max(
                                          Math.max(1567777062, 1886578821) + (-1902472043),
                                          -543321503
                                       )
                                       ^ -982126789
                                 )
                                 - -1033310897;
                           }
                           break;
                        case 2014291161:
                           throw null;
                        case 2014291162:
                           var11 = 1895463350;
                           var11 = jj.lv(var11, -1119838846);
                           continue label87;
                        case 2014291163:
                           if (j(var10, var4)) {
                              var11 = -261504568;
                              var11 = jj.lr(var11, -207596946);
                           } else {
                              var11 = -796347163 * -1334170353
                                 - (997419278)
                                 - 829279359;
                           }
                           break;
                        case 2014291164:
                           if (var4 != null) {
                              var11 = 154076509 * 1776736679 - (-700868095)
                                 ^ -2122113423;
                           } else {
                              var11 = (-796347163) * (-1334170353)
                                 - (997419278)
                                 - 829279359;
                           }
                           break;
                        case 2014291165:
                           if (var7 != null) {
                              var11 = 402213447;
                              var11 = jj.lo(var11, 1540371369);
                           } else {
                              var11 = -1184864144;
                              var11 = jj.ln(var11, 219623228);
                           }
                           break;
                        case 2014291166:
                           if (var6) {
                              var11 = 1933520564;
                              var11 = jj.lt(var11, -1820223121);
                           } else {
                              var11 = -958757272;
                              var11 = jj.ls(var11, 417256456);
                           }
                     }
                  }
               }
            case -1033809786:
            default:
               if (var1 != null) {
                  var11 = 510644425;
                  var11 = jj.lj(var11, -1552488427);
               } else {
                  var11 = -41874833;
                  var11 = jj.li(var11, 925660925);
               }
         }
      }
   }

   private static int f(gK var0, Vec3d var1, BlockPos var2, double var3, BlockPos var5, double var6) {
      int var10 = -1354351306;
      var10 = jj.bN(var10, 2129848510);

      while (true) {
         int var10000;
         label64: {
            int var8;
            int var9;
            switch (var10) {
               case 793509676:
                  ua.y(
                     Double.longBitsToDouble(Long.parseUnsignedLong("2gqa6fl1tb771", 32) ^ -7522904198722773791L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8ut6beeb5icag", 32) ^ 3496142908050452816L)
                  );
                  return J.o(-1, 127, 5);
               case 793509677:
                  var10000 = Double.compare(var3, var6);
                  var10 = 1622921156;
                  var10 = jj.bI(var10, -1679594093);
                  break label64;
               case 793509678:
                  throw new MatchException(null, null);
               case 793509679:
                  var10000 = Integer.compare(var2.getY(), var5.getY());
                  var10 = 1622921156;
                  var10 = jj.bH(var10, -1865117921);
                  break label64;
               case 793509680:
                  var10000 = Double.compare(var3, var6);
                  var10 = 1622921156;
                  var10 = jj.bM(var10, -1027735699);
                  break label64;
               case 793509681:
                  if (var2.getY() != var5.getY()) {
                     var10 = Math.max(-664245298 ^ -602755959, 397499044)
                           / (16)
                        + -1678941565
                        + -1847359742;
                  } else {
                     var10 = 1537500407;
                     var10 = jj.bG(var10, -1929784127);
                  }
                  continue;
               case 793509682:
                  var8 = Math.abs(var2.getY() - (int)var1.y);
                  var9 = Math.abs(var5.getY() - (int)var1.y);
                  if (var8 != var9) {
                     var10 = 2018101038;
                     var10 = jj.bJ(var10, 92969603);
                  } else {
                     var10 = Math.max(351781205 ^ -1415805949, 1834352377)
                        - -1761376339;
                  }
                  break;
               case 793509683:
               default:
                  switch (var0) {
                     case a:
                        var10 = -2058536313 / 3 - (-1479688451);
                        continue;
                     case b:
                        var10 = -1022407056 * (1889367097) + (-1230452671);
                        continue;
                     case c:
                        var10 = (
                              ((-333608110) - -174191418) * 1285928081
                                 ^ 879294530
                           )
                           - (666494428);
                        continue;
                     default:
                        var10 = Math.max(261345213, -2056690589)
                              + 759151834
                              + (1053481766)
                              + (-2063079780)
                           ^ 804106615;
                        continue;
                  }
            }

            label63:
            while (true) {
               switch (var10) {
                  case -699238583:
                  default:
                     var10000 = Integer.compare(var8, var9);
                     var10 = 1622921156;
                     var10 = jj.bK(var10, 405918467);
                     break label63;
                  case -699238582:
                     throw null;
                  case -699238581:
                     var10000 = Integer.compare(var2.getY(), var5.getY());
                     var10 = 1622921156;
                     var10 = jj.bL(var10, -1383714991);
                     break label63;
                  case -699238580:
                     if (var2.getY() != var5.getY()) {
                        var10 = Math.max((-616179638) - 983778039, -754070769) / 5
                           - 548424428;
                     } else {
                        var10 = (1322119004 / (4) ^ -1598250296)
                                 * 132172091
                              + (-1687708227)
                           ^ -202012241;
                     }
                     break;
                  case -699238579:
                     var10000 = Double.compare(var3, var6);
                     var10 = (1622921156) / (11) * (278756131) * 843473529
                        + 821104416
                        - (1837716941);
                     break label63;
               }
            }
         }

         while (true) {
            switch (var10) {
               case 492240396:
                  bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("9kqdnqt4qv0e6", 32) ^ -6513973250732621370L));
                  var10 = (1790272186)
                     + (-692888877)
                     + -1055591726
                     + 1267410428
                     + (1912210077)
                     + (-1990411521);
                  break;
               case 492240397:
               default:
                  return var10000;
            }
         }
      }
   }

   private static qc g(List<hO> var0, Vec3d var1, gK var2, int var3, double var4, MinecraftClient var6, qE var7, boolean var8, Set<BlockPos> var9, int var10) {
      int var20 = (Math.max(558406996, -2068099016) - -268275098) / (13)
         + -40975302;
      switch (var20) {
         case 22615627:
            return null;
         case 22615628:
         default:
            Iterator var11 = var0.iterator();
            var20 = Math.max(-660834317, 1568297059) / 3
               - (1146604044)
               - -35914027;

            label183:
            while (true) {
               switch (var20) {
                  case -587924334:
                     return null;
                  case -587924333:
                     hO var12 = (hO)var11.next();
                     BlockPos var13 = var12.a();
                     double var14 = var12.b();
                     SchematicWork var16 = qY.n(var6, var13);
                     if (var16 == SchematicWork.COMPLETE) {
                        var20 = -660834317;
                        var20 = jj.lA(var20, -1402187338);
                        break;
                     } else {
                        var20 = -795486885 ^ -1606726979 ^ 1020084860;

                        BlockPos var10000;
                        label159:
                        while (true) {
                           switch (var20) {
                              case 1281613207:
                                 var20 = Math.max(-660834317, 1568297059) / 3
                                    - (1146604044)
                                    - -35914027;
                                 continue label183;
                              case 1281613208:
                                 var20 = Math.max(-660834317, 1568297059) / 3
                                    - 1146604044
                                    - (-35914027);
                                 continue label183;
                              case 1281613209:
                                 if (var3 != 2) {
                                    var20 = 651786402 * -2136096995 ^ 1635669442;
                                 } else {
                                    var20 = ((-142168376 - 75072714 ^ -720969733) - (-609096866))
                                          / 3
                                       ^ 1420522391;
                                 }
                                 break;
                              case 1281613210:
                              default:
                                 if (var16 == SchematicWork.WAIT) {
                                    var20 = 336170817;
                                    var20 = jj.lC(var20, 1734201984);
                                 } else {
                                    var20 = 1635667945;
                                    var20 = jj.lB(var20, -1763982013);
                                 }
                                 break;
                              case 1281613211:
                                 if (var16 != SchematicWork.BREAK_REPLACE) {
                                    var20 = 222944795;
                                    var20 = jj.lE(var20, 852023672);
                                 } else {
                                    var20 = -1496553701;
                                    var20 = jj.lD(var20, -1673703105);
                                 }
                                 break;
                              case 1281613212:
                                 var10000 = null;
                                 var20 = ((-1704661789) - (-2037575189) ^ 147567809)
                                       / (4)
                                    ^ 1103195618;
                                 break label159;
                              case 1281613213:
                                 var10000 = qY.q(var6, var13);
                                 var20 = ((-1704661789) - (-2037575189) ^ 147567809)
                                       / (4)
                                    ^ 1103195618;
                                 break label159;
                              case 1281613214:
                                 if (var16 == SchematicWork.ADJUST) {
                                    var20 = -1496553701;
                                    var20 = jj.lG(var20, 938952317);
                                 } else {
                                    var20 = 264509263;
                                    var20 = jj.lF(var20, -1825243816);
                                 }
                                 break;
                              case 1281613215:
                                 return null;
                              case 1281613216:
                                 if (var16 == SchematicWork.BREAK_REPLACE) {
                                    var20 = 18271613;
                                    var20 = jj.lI(var20, 440534482);
                                 } else {
                                    var20 = -888381363;
                                    var20 = jj.lH(var20, -468480603);
                                 }

                                 double var10001;
                                 switch (var20) {
                                    case -2030423537:
                                    default:
                                       var10001 = var6.player.getBlockInteractionRange();
                                       var20 = -753268192;
                                       var20 = jj.lJ(var20, 614093037);
                                       break;
                                    case -2030423536:
                                       oX.n(
                                          8,
                                          2,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("169c5h72s0ucc", 32) ^ 5984586306619996556L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("9o14qqlc13ne5", 32) ^ -2567725971435037243L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("22757kjkb5d2r", 32) ^ 6997652247747408987L),
                                          0
                                       );
                                       GrimCombatCoordinator.emergencyMainhandBridgePending(Long.parseUnsignedLong("5rd74r7b551ct", 32) ^ 6752273365589984669L);
                                    case -2030423535:
                                       var10001 = var4;
                                       var20 = (-753268192) - (-2106627376) - (1960346908)
                                          ^ 468301357;
                                 }

                                 List var19;

                                 var20 = switch (var20) {
                                    default -> {
                                       double var17 = Math.min(var4, var10001);
                                       var19 = q(var13, var6, var17, Math.max(1, var10), Set.of(), var7);
                                       if (!var19.isEmpty()) {
                                          yield -567574536 / 2 + (-356900345);
                                       } else {
                                          yield (Math.max(-245434568, -419320774) - (-1590473528))
                                                / 11
                                             + 2027782940
                                             + (1504220472);
                                       }
                                    }
                                    case -1069831142 -> throw null;
                                 };

                                 while (true) {
                                    switch (var20) {
                                       case -640687615:
                                          if (var9 == null) {
                                             var20 = Math.max(-660834317, 1568297059) / 3
                                                - (1146604044)
                                                - (-35914027);
                                             continue label183;
                                          }

                                          var20 = ((1083739737) + (-874666290)) / 15
                                             - (654625843);
                                          break;
                                       case -640687614:
                                          var9.add(var13.toImmutable());
                                          var20 = -660834317;
                                          var20 = jj.lK(var20, -1751823531);
                                          continue label183;
                                       case -640687613:
                                       default:
                                          return new qc(var13, (BlockPos)var19.getFirst(), var14, 3, var19);
                                       case -640687612:
                                          return null;
                                    }
                                 }
                              case 1281613217:
                                 if (var8) {
                                    var20 = -552996482;
                                    var20 = jj.lM(var20, 844518070);
                                 } else {
                                    var20 = 1978596598;
                                    var20 = jj.lL(var20, -1804526510);
                                 }
                           }
                        }

                        while (true) {
                           switch (var20) {
                              case 1191605867:
                                 gi.noop();
                                 var20 = -46627185;
                                 var20 = jj.lz(var20, 138912750);
                                 break;
                              case 1191605868:
                              default:
                                 BlockPos var21 = var10000;
                                 if (var21 == null) {
                                    var20 = -812899500 + 845182291 ^ 783652539;
                                 } else {
                                    var20 = Math.max(
                                          Math.max((-1589333253) * -777590123, -1247764562),
                                          -908908174
                                       )
                                       + 1703273639;
                                 }

                                 while (true) {
                                    switch (var20) {
                                       case 794365465:
                                          if (var21 == null) {
                                             var20 = (
                                                   Math.max(-1111727690, 528554478) - (257514838)
                                                      ^ -1560425019
                                                )
                                                + 2088672445;
                                          } else {
                                             var20 = -1363034159;
                                             var20 = jj.lO(var20, -1791685291);
                                          }
                                          break;
                                       case 794365466:
                                          var21 = qY.v(var6, var13);
                                          var20 = -1363034159;
                                          var20 = jj.lP(var20, -575036370);
                                          break;
                                       case 794365467:
                                          List var18 = B(var13, var6, var3, var4, Math.max(1, var10), null, var21, var7);
                                          if (var18.isEmpty()) {
                                             var20 = 765634081;
                                             var20 = jj.lW(var20, -462969151);
                                          } else {
                                             var20 = -1745434210;
                                             var20 = jj.lV(var20, 1116039601);
                                          }

                                          while (true) {
                                             switch (var20) {
                                                case -841325764:
                                                   if (var21 == null) {
                                                      var20 = Math.max(-660834317, 1568297059)
                                                            / (3)
                                                         - 1146604044
                                                         - -35914027;
                                                      continue label183;
                                                   }

                                                   var20 = -1177644386;
                                                   var20 = jj.lY(var20, -912302223);
                                                   break;
                                                case -841325763:
                                                   if (var3 != 1) {
                                                      var20 = Math.max(-504663897 ^ 1715984838, -951299006) + 109973242;
                                                   } else {
                                                      var20 = 762459380 + -1603785142;
                                                   }
                                                   break;
                                                case -841325762:
                                                   var9.add(var13.toImmutable());
                                                   var20 = Math.max(-660834317, 1568297059)
                                                         / 3
                                                      - (1146604044)
                                                      - -35914027;
                                                   continue label183;
                                                case -841325761:
                                                default:
                                                   if (var9 == null) {
                                                      var20 = -660834317;
                                                      var20 = jj.lX(var20, 222753741);
                                                      continue label183;
                                                   }

                                                   var20 = -1726065339 * (1722063811) ^ -801777230;
                                                   break;
                                                case -841325760:
                                                   return null;
                                                case -841325759:
                                                   return new qc(var13, (BlockPos)var18.get(0), var14, var3, var18);
                                             }
                                          }
                                       case 794365468:
                                       default:
                                          var21 = qY.s(var13);
                                          var20 = -1589333253;
                                          var20 = jj.lN(var20, 428605633);
                                          break;
                                       case 794365469:
                                          var20 = -660834317;
                                          var20 = jj.lU(var20, -1381824614);
                                          continue label183;
                                       case 794365470:
                                          throw null;
                                       case 794365471:
                                          if (var21 != null) {
                                             var20 = -696547181;
                                             var20 = jj.lR(var20, -48924334);
                                          } else {
                                             var20 = -1392309141;
                                             var20 = jj.lQ(var20, -1502152808);
                                          }
                                          break;
                                       case 794365472:
                                          if (var3 < 2) {
                                             var20 = -557967802;
                                             var20 = jj.lT(var20, 996091572);
                                          } else {
                                             var20 = -1392309141;
                                             var20 = jj.lS(var20, 813372128);
                                          }
                                    }
                                 }
                           }
                        }
                     }
                  case -587924332:
                     FluidWork.setSupplyShortage((boolean)(1), (boolean)((int)-529852417L ^ true));
                     eH.S(6, 1, 0);
                     var20 = -1469368223;
                     var20 = jj.ly(var20, -48296377);
                     break;
                  case -587924331:
                  default:
                     if (var11.hasNext()) {
                        var20 = 868061122 / (14) + -649928698;
                     } else {
                        var20 = (-1181731183 - -1576437305) * 414240431
                           - (1395919549)
                           + -196907719;
                     }
               }
            }
      }
   }

   public static boolean h(List<BlockPos> var0, MinecraftClient var1) {
      int var7 = (518430067) / 5
         ^ -225794714
         ^ 452485214
         ^ 2065974382;

      while (true) {
         switch (var7) {
            case -1787257302:
               Box var2 = var1.player.getBoundingBox();
               int var3 = 0;
               qE var4 = new qE();
               Iterator var5 = var0.iterator();
               var7 = -67646484;
               var7 = jj.ld(var7, -145829079);

               label66:
               while (true) {
                  BlockPos var6;
                  switch (var7) {
                     case 1803944725:
                        return (boolean)var3;
                     case 1803944726:
                        throw null;
                     case 1803944727:
                     default:
                        if (var5.hasNext()) {
                           var7 = -610223276;
                           var7 = jj.le(var7, 789442863);
                        } else {
                           var7 = -1331407503 / 15 - -1892705225;
                        }
                        continue;
                     case 1803944728:
                        var6 = (BlockPos)var5.next();
                        if (j(var6, var2)) {
                           var7 = 1790131975;
                           var7 = jj.lf(var7, 842920783);
                        } else {
                           var7 = (
                                    -1095487522 * -1417561671 - 555434666
                                       ^ 2112935932
                                 )
                                 * -290006739
                              ^ 1851866565;
                        }
                  }

                  while (true) {
                     switch (var7) {
                        case -237957351:
                           var3 = 1;
                           var7 = (208909054) / (13) + (-254027273);
                           break;
                        case -237957350:
                        default:
                           if (qY.y(var1, var6)) {
                              var7 = Math.max(
                                    ((-1002132507) + (1885254361))
                                       / (9)
                                       / 12,
                                    1102281497
                                 )
                                 ^ -1335725056;
                           } else {
                              var7 = (
                                       (-1095487522) * (-1417561671) - (555434666)
                                          ^ 2112935932
                                    )
                                    * (-290006739)
                                 ^ 1851866565;
                           }
                           break;
                        case -237957349:
                           throw null;
                        case -237957348:
                           return (boolean)((int)-1963694370L ^ true);
                        case -237957347:
                           if (l(
                                 var6,
                                 var1,
                                 0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6qknbmem2r7t5", 32) ^ 3260865287136583589L),
                                 var4,
                                 null
                              )
                              != null) {
                              var7 = -1939398625;
                              var7 = jj.lh(var7, 1027517480);
                           } else {
                              var7 = 208909054;
                              var7 = jj.lg(var7, 439567321);
                           }
                           break;
                        case -237957346:
                           var7 = ((-67646484) + (1715598785)) / 4
                              - (-1391956652);
                           continue label66;
                     }
                  }
               }
            case -1787257301:
            default:
               if (var0 != null) {
                  var7 = (Math.max(1904898223, 1609193527) ^ -723392853)
                     - (267581398);
               } else {
                  var7 = -267462603;
                  var7 = jj.kY(var7, -684874888);
               }
               break;
            case -1787257300:
               if (var1 != null) {
                  var7 = 391730906;
                  var7 = jj.la(var7, 606097353);
               } else {
                  var7 = (-267462603) * (-1190102329) - -378882810;
               }
               break;
            case -1787257299:
               return (boolean)((int)-677513563L ^ true);
            case -1787257298:
               if (!var0.isEmpty()) {
                  var7 = 1864094539;
                  var7 = jj.kZ(var7, -1757884086);
               } else {
                  var7 = (-267462603) * (-1190102329) - -378882810;
               }
               break;
            case -1787257297:
               ev.c((boolean)((int)810151756L ^ true), 0);
               qR.a();
            case -1787257303:
               if (var1.player == null) {
                  var7 = -267462603;
                  var7 = jj.lc(var7, 1523093791);
               } else {
                  var7 = 1794082787;
                  var7 = jj.lb(var7, -1053745627);
               }
         }
      }
   }

   public static List<BlockPos> i(List<BlockPos> var0, MinecraftClient var1) {
      int var6 = Math.max(1008703335, 186930889) / (16)
         - (1248891648)
         - (591160934);
      ArrayList var2;
      switch (var6) {
         case -1777008625:
            jA.k(16);
            cF.d(
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("fevb6mc4kgi79", 32) ^ 3990583663967881449L),
               Double.longBitsToDouble(Long.parseUnsignedLong("io127cmd2aat", 32) ^ -3936108436771493539L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7ep974cb1ilkh", 32) ^ 5230129573908797073L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3c576knmsi4pe", 32) ^ 8508679196343079726L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5qdkrs3ieq3ds", 32) ^ -2105824385533407812L)
            );
            return null;
         case -1777008624:
         default:
            var2 = new ArrayList();
            if (var0 != null) {
               var6 = 488214358;
               var6 = jj.kK(var6, -2025783748);
            } else {
               var6 = 97477125
                  - (-160448390)
                  - (161519281)
                  + -438209311
                  - (-1168535070)
                  - 1411495526;
            }
      }

      while (true) {
         switch (var6) {
            case -584763533:
               return var2;
            case -584763532:
               if (var1.player == null) {
                  var6 = 97477125;
                  var6 = jj.kN(var6, 441196092);
               } else {
                  var6 = -1964144635;
                  var6 = jj.kM(var6, -2816639);
               }
               break;
            case -584763531:
            default:
               if (var1 != null) {
                  var6 = Math.max(-1064808700 ^ 1989571442, 669914423) / 16
                     ^ -547629529;
               } else {
                  var6 = 97477125;
                  var6 = jj.kL(var6, 127824488);
               }
               break;
            case -584763530:
               Box var3 = var1.player.getBoundingBox();
               Iterator var4 = var0.iterator();
               var6 = 2071315052;
               var6 = jj.kO(var6, 30866263);

               label59:
               while (true) {
                  BlockPos var5;
                  switch (var6) {
                     case -886134777:
                     default:
                        if (var4.hasNext()) {
                           var6 = -930796694;
                           var6 = jj.kQ(var6, -1863977148);
                        } else {
                           var6 = -1254303120;
                           var6 = jj.kP(var6, -2047249270);
                        }
                        continue;
                     case -886134776:
                        return var2;
                     case -886134775:
                        var5 = (BlockPos)var4.next();
                        if (j(var5, var3)) {
                           var6 = -843391872;
                           var6 = jj.kR(var6, 1191017394);
                        } else {
                           var6 = Math.max(
                                 -2018941764 / (2),
                                 -820772379
                              )
                              + -1071804157
                              - 163763998;
                        }
                        break;
                     case -886134774:
                        qk.e(10);
                        BuildInventoryBridge.rejectNativeTransfer();
                        var6 = -225436122;
                        var6 = jj.kJ(var6, 457846793);
                        continue;
                  }

                  while (true) {
                     switch (var6) {
                        case -2056340535:
                        default:
                           if (qY.y(var1, var5)) {
                              var6 = 1682770350;
                              var6 = jj.kS(var6, 579164237);
                           } else {
                              var6 = Math.max(
                                    -2018941764 / 2,
                                    -820772379
                                 )
                                 + -1071804157
                                 - 163763998;
                           }
                           break;
                        case -2056340533:
                           t.f(
                              Float.intBitsToFloat(0),
                              Float.intBitsToFloat(-1082130432),
                              Float.intBitsToFloat(0),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2nb0c5gmp0ijb", 32) ^ 7758589641935047275L),
                              (boolean)((int)1624274766L ^ true),
                              Double.longBitsToDouble(Long.parseUnsignedLong("aq1usv77bkhsg", 32) ^ 1366803977403516816L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("1614u32rfj47c", 32) ^ 3239387860972441836L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("90stktbtumtas", 32) ^ -3426195970156956324L),
                              (boolean)(0),
                              (boolean)(1)
                           );
                        case -2056340534:
                           var6 = Math.max(2071315052, 524965971)
                              + -2090935123
                              - 133201896
                              + -733312810;
                           continue label59;
                        case -2056340532:
                           var2.add(var5.toImmutable());
                           var6 = Math.max(
                                 -2018941764 / (2),
                                 -820772379
                              )
                              + (-1071804157)
                              - (163763998);
                     }
                  }
               }
            case -584763529:
               jV.A(
                  0,
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)-1981140029L ^ true),
                  (boolean)(0),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("fptiod3hn2qkn", 32) ^ -218890324365186409L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("816u56lqh01mk", 32) ^ -4557707464487729452L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b3p7g0c6s4u77", 32) ^ 1014699711971621095L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4todsa3bu45fd", 32) ^ 5684031260123600365L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7gsc8cngfp1nf", 32) ^ -4066319017391126801L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fgjfgvjk6ap5s", 32) ^ -4053819120542194500L),
                  9,
                  10,
                  1,
                  502,
                  3,
                  -1,
                  Float.intBitsToFloat(1090519040)
               );
               var6 = 1361348246 / (2) * (1301705563)
                  - -100725754;
         }
      }
   }

   private static boolean j(BlockPos var0, Box var1) {
      return var1.intersects(new Box(var0));
   }

   public static BlockPos k(BlockPos var0, MinecraftClient var1, int var2, double var3) {
      return l(var0, var1, var2, var3, new qE(), null);
   }

   public static BlockPos l(BlockPos var0, MinecraftClient var1, int var2, double var3, qE var5, BlockPos var6) {
      int var9 = -998964872;
      var9 = jj.kW(var9, -969448777);
      List var7;
      switch (var9) {
         case 543695676:
         default:
            var7 = C(
               var0, var1, var2, var3, 1, null, var5, 2, var6, null, -1
            );
            if (!var7.isEmpty()) {
               var9 = 135559305;
               var9 = jj.kU(var9, -2131400180);
            } else {
               var9 = -652883401;
               var9 = jj.kT(var9, -690435440);
            }
            break;
         case 543695677:
            pq.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("andkpq6oeua5f", 32) ^ -6073497921566857041L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9m6vckth2r43", 32) ^ 349274596996902019L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5b7gqokv78140", 32) ^ 1557711955575440512L)
            );
            bB.c(1);
            return pa.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("7ohitlbk4ids5", 32) ^ 4343261879268358021L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d53chrp19smc3", 32) ^ -7878605689321531005L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2c8oc17cfvke", 32) ^ 4521922302774345358L)
            );
      }

      while (true) {
         switch (var9) {
            case -65469532:
               List var8 = C(
                  var0, var1, var2, var3, 1, null, var5, 3, var6, null, 2
               );
               if (var8.isEmpty()) {
                  var9 = (
                        Math.max(
                              Math.max(-1859951370 - (1819792477), -37631723),
                              1768841589
                           )
                           ^ -676238017
                     )
                     + 535269771;
               } else {
                  var9 = -100819670;
                  var9 = jj.kV(var9, 1965080456);
               }

               BlockPos var10000;
               switch (var9) {
                  case -557408813:
                     var10000 = (BlockPos)var8.get(0);
                     var9 = (-264382329) * -1352241973 - -871082999 - -1762153554;
                     break;
                  case -557408812:
                     throw null;
                  case -557408811:
                  default:
                     var10000 = null;
                     var9 = -264382329 * (-1352241973)
                        - -871082999
                        - (-1762153554);
               }

               while (true) {
                  switch (var9) {
                     case -1004427434:
                     default:
                        return var10000;
                     case -1004427433:
                        kz.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("kn05kqo9q7md", 32) ^ 5358163870149844685L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("etfbfi5m9hi97", 32) ^ -3364910676192999129L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("tfsvsv8gd8oj", 32) ^ 5674429873503249171L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8d3t7qjtfbbob", 32) ^ -4131023699996987637L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("av3h904gjsvgh", 32) ^ -1184964567122412015L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1ktda9gq07jfo", 32) ^ -6515114041654653448L)
                        );
                        bt.h(2);
                        var9 = (
                              ((-87567505) - -113973645) / (7)
                                    - 467808452
                                 ^ -2137926299
                           )
                           - (1059161062);
                  }
               }
            case -65469531:
               kN.q(256, 5, 1, 1000);
               hS.b();
               var9 = (-1925651576) + 1720268151 + -28065515 - (-1977577764);
               break;
            case -65469530:
            default:
               return (BlockPos)var7.get(0);
         }
      }
   }

   public static List<BlockPos> m(BlockPos var0, MinecraftClient var1, int var2, double var3, int var5, Set<BlockPos> var6, BlockPos var7) {
      return B(var0, var1, var2, var3, var5, var6, var7, new qE());
   }

   public static List<BlockPos> n(BlockPos var0, MinecraftClient var1, double var2, int var4, Set<BlockPos> var5) {
      return q(var0, var1, var2, var4, var5, new qE());
   }

   public static List<BlockPos> o(BlockPos var0, MinecraftClient var1, double var2, int var4, Set<BlockPos> var5, BlockPos var6, int var7) {
      return C(var0, var1, 2, var2, var4, var5, new qE(), 3, var6, var7, -1);
   }

   public static List<BlockPos> p(BlockPos var0, MinecraftClient var1, double var2, int var4, Set<BlockPos> var5, int var6) {
      return r(var0, var1, var2, var4, var5, new qE(), var6);
   }

   private static List<BlockPos> q(BlockPos var0, MinecraftClient var1, double var2, int var4, Set<BlockPos> var5, qE var6) {
      return r(var0, var1, var2, var4, var5, var6, null);
   }

   private static List<BlockPos> r(BlockPos var0, MinecraftClient var1, double var2, int var4, Set<BlockPos> var5, qE var6, Integer var7) {
      int var18 = -1582918664 * (1710216869)
            - -1259342709
            + (891855153)
            - 1125554058
         ^ -245093756;

      while (true) {
         switch (var18) {
            case 1490872686:
               if (var1 != null) {
                  var18 = -459696645;
                  var18 = jj.hV(var18, -1447465661);
               } else {
                  var18 = (-1892902372) / (14) - -1626080003;
               }
               break;
            case 1490872687:
               List var8 = var1.world
                  .getBlockState(var0)
                  .getOutlineShape(var1.world, var0)
                  .getBoundingBoxes()
                  .stream()
                  .map(var1x -> var1x.offset(var0))
                  .toList();
               ArrayList var9 = new ArrayList();
               int[] var10 = H(var0.getY(), var2, var7, var8, (boolean)(1));
               int var11 = var10.length;
               int var12 = 0;
               var18 = -1747543564;
               var18 = jj.hZ(var18, -1218843827);

               label169:
               while (true) {
                  switch (var18) {
                     case -365522180:
                        ha.b(
                           Double.longBitsToDouble(Long.parseUnsignedLong("mq3um64tfcff", 32) ^ 5433732251409428975L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ue1qmnf4rcc7", 32) ^ 3519627661583167879L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7holjslqdi6tq", 32) ^ -4102018512491832390L)
                        );
                        ub.values();
                        var18 = -319120572;
                        var18 = jj.hR(var18, 1134687917);
                        break;
                     case -365522179:
                        int var13 = var10[var12];
                        int var14 = -3;
                        var18 = -291687799;
                        var18 = jj.ic(var18, 338656824);

                        label167:
                        while (true) {
                           int var15;
                           switch (var18) {
                              case -622927677:
                                 aq.a();
                                 BuildRepairBridge.isReady();
                                 var18 = -1746377645;
                                 var18 = jj.hS(var18, 998026832);
                                 continue;
                              case -622927676:
                                 var12++;
                                 var18 = (-1747543564 ^ 421751937 ^ 306420735)
                                       / 16
                                       / 15
                                    + -358581488;
                                 continue label169;
                              case -622927675:
                              default:
                                 if (var14 <= (3)) {
                                    var18 = 1700067724 * 843271217 ^ -1675382006;
                                 } else {
                                    var18 = Math.max(
                                          Math.max(-1934592494, 944426085) / 10,
                                          -1024182925
                                       )
                                       - 717370284;
                                 }
                                 continue;
                              case -622927674:
                                 var15 = -3;
                                 var18 = (2062380526 + (245764680)) * 1757517325
                                    - (242502014)
                                    + -575220125
                                    + (1867595773);
                           }

                           label165:
                           while (true) {
                              BlockPos var16;
                              switch (var18) {
                                 case 1088877472:
                                 default:
                                    if (var15 <= (3)) {
                                       var18 = 2003383843 / (9) + (866279271);
                                    } else {
                                       var18 = Math.max(899388157, -1150711861)
                                          ^ -1048345613
                                          ^ -1258364244;
                                    }
                                    continue;
                                 case 1088877473:
                                    return null;
                                 case 1088877474:
                                    var14++;
                                    var18 = -291687799;
                                    var18 = jj.it(var18, -1898066197);
                                    continue label167;
                                 case 1088877475:
                                    var16 = var0.add(var14, var13, var15);
                                    if (var5 != null) {
                                       var18 = (
                                                (1922409227) / 10 / 15
                                                   + (-1804079848)
                                             )
                                             * -2143766167
                                          + (-1423737);
                                    } else {
                                       var18 = 865546664;
                                       var18 = jj.id(var18, 227078259);
                                    }
                              }

                              label159:
                              while (true) {
                                 Vec3d var10000;
                                 switch (var18) {
                                    case -932905507:
                                       var18 = 1556411989;
                                       var18 = jj.im(var18, -1278565131);
                                       continue;
                                    case -932905506:
                                       if (var6 == null) {
                                          var18 = (
                                                Math.max(
                                                      Math.max(
                                                         Math.max(1972166338, -1882065342), 922862897
                                                      ),
                                                      460502968
                                                   )
                                                   ^ 850720148
                                             )
                                             + -2127768948;
                                       } else {
                                          var18 = (Math.max(-1929134428, -82370536) ^ -42891847)
                                             - 1040295870;
                                       }
                                       continue;
                                    case -932905505:
                                       if (ad(var16, var0, var1)) {
                                          var18 = 404045540;
                                          var18 = jj.ij(var18, 781978129);
                                       } else {
                                          var18 = -1454074639;
                                          var18 = jj.ii(var18, 1687140007);
                                       }
                                       continue;
                                    case -932905504:
                                       if (!var16.down().equals(var0)) {
                                          var18 = 1771722430;
                                          var18 = jj.ih(var18, -876603116);
                                       } else {
                                          var18 = 1556411989;
                                          var18 = jj.ig(var18, 405505058);
                                       }
                                       continue;
                                    case -932905503:
                                       var18 = 1556411989 + (-396667279) ^ -1924878036;
                                       continue;
                                    case -932905502:
                                       var10000 = ae(var16, var1);
                                       var18 = (-1096447298) / 9 * -400251883
                                          - -542448427
                                          + (-836893709);
                                       break;
                                    case -932905501:
                                       var10000 = var6.b(var16, var1);
                                       var18 = (-1096447298) / (9) * (-400251883)
                                          - -542448427
                                          + -836893709;
                                       break;
                                    case -932905500:
                                    default:
                                       if (var5.contains(var16)) {
                                          var18 = -2138299522;
                                          var18 = jj.if(var18, -1614814412);
                                       } else {
                                          var18 = 865546664;
                                          var18 = jj.ie(var18, -1463370630);
                                       }
                                       continue;
                                    case -932905499:
                                       return null;
                                    case -932905498:
                                       var18 = 1556411989;
                                       var18 = jj.ik(var18, 1087967512);
                                       continue;
                                    case -932905497:
                                       var18 = (1556411989) + -396667279 ^ -1924878036;
                                       continue;
                                    case -932905496:
                                       if (!K(
                                          Vec3d.ofCenter(var16)
                                             .add(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("djue0la646nru", 32) ^ -2739947059548037250L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("958pbve9vlud0", 32) ^ -5957487707289376692L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("2428jdc8ta72", 32) ^ 76641025708173538L)
                                             ),
                                          var8,
                                          (var2 + Double.longBitsToDouble(Long.parseUnsignedLong("3s5rrnchtfg4t", 32) ^ 137214357348532381L))
                                             * (var2 + Double.longBitsToDouble(Long.parseUnsignedLong("etn3qnmp94dk8", 32) ^ -3374187065644009848L))
                                       )) {
                                          var18 = 1884542777 + (1879189934) + -401670912;
                                       } else {
                                          var18 = Math.max(
                                                Math.max(-1550528401, -2145560738) * -682481381,
                                                -356268545
                                             )
                                             + -1245496524;
                                       }
                                       continue;
                                    case -932905495:
                                       if (!ag(var16, var1, var6)) {
                                          var18 = (1798882963 - -1996041379)
                                                / (14)
                                             + (-897188154);
                                       } else {
                                          var18 = -1931339441;
                                          var18 = jj.il(var18, -1614010402);
                                       }
                                       continue;
                                    case -932905494:
                                       var15++;
                                       var18 = 2062380526;
                                       var18 = jj.is(var18, 1361745397);
                                       continue label165;
                                 }

                                 while (true) {
                                    switch (var18) {
                                       case -1763578140:
                                          G.q(2, -1);
                                          mK.j(
                                             1,
                                             -1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7blg6c15p101q", 32) ^ 5342965018576060474L),
                                             8
                                          );
                                          var18 = -96808847;
                                          var18 = jj.hT(var18, -1755677210);
                                          break;
                                       case -1763578139:
                                       default:
                                          Vec3d var17 = var10000;
                                          if (!K(var17, var8, var2 * var2)) {
                                             var18 = 1172279939;
                                             var18 = jj.in(var18, 346370563);
                                          } else {
                                             var18 = (-1685033422 + (1446613184)) / 3
                                                + 636463312;
                                          }

                                          while (true) {
                                             switch (var18) {
                                                case 556989900:
                                                   if (s(var1, var0, var17, var2) == null) {
                                                      var18 = -1164447879;
                                                      var18 = jj.ip(var18, 1146940685);
                                                   } else {
                                                      var18 = -1638675142;
                                                      var18 = jj.io(var18, -1834141371);
                                                   }
                                                   break;
                                                case 556989901:
                                                   sk.s(
                                                      0,
                                                      256,
                                                      0,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("5s1tijg8d71uc", 32) ^ -7053848007978809396L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("a10esscs7pneo", 32) ^ -6880975887182012968L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("ck1a9kef4vomu", 32) ^ -8476819431533583650L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("77hegsfr4drr6", 32) ^ 5491524998156185446L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("1hjr426bnjb9r", 32) ^ 1787757603807931707L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("fhfcbieu4270l", 32) ^ -523108515070272491L)
                                                   );
                                                   var18 = (1029207488 + 324155137) / 10
                                                      + (-258291350);
                                                   break;
                                                case 556989902:
                                                   var9.add(
                                                      new ry(var16, var1.player.getEyePos().squaredDistanceTo(var17), (boolean)(0))
                                                   );
                                                   var18 = 1556411989;
                                                   var18 = jj.ir(var18, 990625103);
                                                   continue label159;
                                                case 556989903:
                                                   var18 = 1556411989;
                                                   var18 = jj.iq(var18, -1171927402);
                                                   continue label159;
                                                case 556989904:
                                                default:
                                                   var18 = 1556411989 + (-396667279) ^ -1924878036;
                                                   continue label159;
                                             }
                                          }
                                    }
                                 }
                              }
                           }
                        }
                     case -365522178:
                     default:
                        if (var12 < var11) {
                           var18 = 143326413;
                           var18 = jj.ib(var18, -1812210428);
                        } else {
                           var18 = 1118495189;
                           var18 = jj.ia(var18, 1147413589);
                        }
                        break;
                     case -365522177:
                        var9.sort((var0x, var1x) -> Double.compare(var0x.b(), var1x.b()));
                        return var9.stream().limit(Math.max(1, var4)).map(ry::a).toList();
                  }
               }
            case 1490872688:
            default:
               if (var0 != null) {
                  var18 = 1027245997 - (-396094244) - 270880780 + 338413225;
               } else {
                  var18 = -1892902372;
                  var18 = jj.hU(var18, 1228246327);
               }
               break;
            case 1490872689:
               dz.u(
                  Double.longBitsToDouble(Long.parseUnsignedLong("njjsgcoc5q5l", 32) ^ 5464692100761315509L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kpmp41b9kusc", 32) ^ 1902446625525758860L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bt9lc3jppv0ai", 32) ^ -72149828668260014L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5bi2poe814ns1", 32) ^ 1554122042890149761L)
               );
               ct.k(
                  1,
                  2,
                  10,
                  16,
                  8,
                  0
               );
               return null;
            case 1490872690:
               if (!var1.world.isPosLoaded(var0)) {
                  var18 = (-1892902372) / 14 - (-1626080003);
               } else {
                  var18 = -1261537024;
                  var18 = jj.hY(var18, -925873176);
               }
               break;
            case 1490872691:
               return List.of();
            case 1490872692:
               if (var1.player != null) {
                  var18 = 1797618100;
                  var18 = jj.hX(var18, -992093235);
               } else {
                  var18 = (-1892902372) / 14 - -1626080003;
               }
               break;
            case 1490872693:
               if (var1.world != null) {
                  var18 = -2100297269;
                  var18 = jj.hW(var18, 1500005184);
               } else {
                  var18 = (-1892902372) / (14) - -1626080003;
               }
         }
      }
   }

   public static BlockHitResult s(MinecraftClient var0, BlockPos var1, Vec3d var2, double var3) {
      return t(var0, var1, var2, var3, null);
   }

   public static BlockHitResult t(MinecraftClient var0, BlockPos var1, Vec3d var2, double var3, List<BlockPos> var5) {
      int var18 = (Math.max(2025008108, 351080099) + (1976705798)) * (-849705143)
         - (391904947);

      while (true) {
         switch (var18) {
            case -1000529329:
            default:
               if (var0 != null) {
                  var18 = ((-1861747564) + (-151976517) ^ -272155194)
                     - 412764701
                     - (-1958292709);
               } else {
                  var18 = 2100640634;
                  var18 = jj.ep(var18, 910977249);
               }
               break;
            case -1000529328:
               return null;
            case -1000529327:
               if (var0.world != null) {
                  var18 = Math.max(385737747, 1117528072) ^ -2034171299;
               } else {
                  var18 = (2100640634) + (609628425) ^ 1708543699;
               }
               break;
            case -1000529326:
               BlockState var6 = var0.world.getBlockState(var1);
               List var7 = var6.getOutlineShape(var0.world, var1).getBoundingBoxes();
               Iterator var8 = var7.iterator();
               var18 = 560900560;
               var18 = jj.es(var18, -855846538);

               label121:
               while (true) {
                  Box var10;
                  Vec3d var11;
                  Direction[] var12;
                  int var13;
                  int var14;
                  switch (var18) {
                     case -298497052:
                        return null;
                     case -298497051:
                        fh.d();
                        ol.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("2g8r4k5t5viev", 32) ^ -7511049108818245153L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9h2t116r1o5m6", 32) ^ -7454687695099652410L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("efckt53kqe87c", 32) ^ -2863553614009917204L),
                           1000,
                           -1,
                           1
                        );
                        var18 = 331967168;
                        var18 = jj.eo(var18, 360313572);
                        continue;
                     case -298497050:
                     default:
                        if (var8.hasNext()) {
                           var18 = (857477224 - (-1690016149)) * 1968008069 - (-621034614);
                        } else {
                           var18 = Math.max(
                                 (1905318946 ^ -1285464387 ^ -1628453171)
                                    - (2102838879),
                                 -1726595073
                              )
                              ^ 821179927;
                        }
                        continue;
                     case -298497049:
                        Box var9 = (Box)var8.next();
                        var10 = var9.offset(var1.getX(), var1.getY(), var1.getZ());
                        var11 = var10.getCenter();
                        var12 = Direction.values();
                        var13 = var12.length;
                        var14 = 0;
                        var18 = 99892397;
                        var18 = jj.et(var18, 229081141);
                  }

                  label118:
                  while (true) {
                     Vec3d var16;
                     switch (var18) {
                        case -1793589186:
                           Direction var15 = var12[var14];
                           var16 = T(var10, var15).lerp(var11, Double.longBitsToDouble(Long.parseUnsignedLong("aodu0u9891sk7", 32) ^ -7825106884123075717L));
                           if (var2.squaredDistanceTo(var16) > var3 * var3) {
                              var18 = 2046148144;
                              var18 = jj.ew(var18, 1531835993);
                           } else {
                              var18 = (
                                    (2014948403) * -337060741 / (16)
                                       ^ 239801102
                                 )
                                 - 1984914275;
                           }
                           break;
                        case -1793589185:
                           var18 = Math.max(
                                 Math.max(560900560 - (-2015147020), 2112025416),
                                 1587356179
                              )
                              ^ -1814579026;
                           continue label121;
                        case -1793589184:
                           throw null;
                        case -1793589183:
                        default:
                           if (var14 < var13) {
                              var18 = 2064861514;
                              var18 = jj.ev(var18, -51593030);
                           } else {
                              var18 = -825686624;
                              var18 = jj.eu(var18, -1518127635);
                           }
                           continue;
                     }

                     label113:
                     while (true) {
                        switch (var18) {
                           case 2116298402:
                              throw null;
                           case 2116298403:
                           default:
                              var18 = Math.max((338982736) / (8), -1686890565)
                                    / (14)
                                 ^ 2114586722;
                              break;
                           case 2116298404:
                              BlockHitResult var17 = var0.world.raycast(new RaycastContext(var2, var16, ShapeType.OUTLINE, FluidHandling.NONE, var0.player));
                              if (var17.getType() == Type.BLOCK) {
                                 var18 = 1217080186;
                                 var18 = jj.ex(var18, -1873668654);
                              } else {
                                 var18 = Math.max(-723535574, 30664337) + (1303909400)
                                    ^ 771158824;
                              }

                              while (true) {
                                 switch (var18) {
                                    case 1652361599:
                                       return var17;
                                    case 1652361600:
                                       if (var17.getType() != Type.BLOCK) {
                                          var18 = 338982736;
                                          var18 = jj.eC(var18, -1908736311);
                                          continue label113;
                                       }

                                       var18 = (1135823601)
                                          + (-746789886)
                                          + 1691197493
                                          - 427869606;
                                       break;
                                    case 1652361601:
                                       if (var5 == null) {
                                          var18 = 338982736;
                                          var18 = jj.eA(var18, 1482160820);
                                          continue label113;
                                       }

                                       var18 = -1275648001;
                                       var18 = jj.eB(var18, 1735094995);
                                       break;
                                    case 1652361602:
                                       var5.add(var17.getBlockPos().toImmutable());
                                       var18 = 338982736;
                                       var18 = jj.eD(var18, 2091986309);
                                       continue label113;
                                    case 1652361603:
                                    default:
                                       if (var1.equals(var17.getBlockPos())) {
                                          var18 = 1952223591;
                                          var18 = jj.ez(var18, -76841040);
                                       } else {
                                          var18 = -723535574;
                                          var18 = jj.ey(var18, 1020401735);
                                       }
                                       break;
                                    case 1652361604:
                                       throw null;
                                 }
                              }
                           case 2116298405:
                              var14++;
                              var18 = 99892397;
                              var18 = jj.eE(var18, -333280362);
                              continue label118;
                        }
                     }
                  }
               }
            case -1000529325:
               sC.aa((boolean)(0), 5, -3);
               return null;
            case -1000529324:
               if (!var0.world.isPosLoaded(var1)) {
                  var18 = 2100640634 + 609628425 ^ 1708543699;
               } else {
                  var18 = -1204642752;
                  var18 = jj.er(var18, -1930101920);
               }
               break;
            case -1000529323:
               if (var0.player != null) {
                  var18 = Math.max(1653726358, -89582453)
                        - -970276239
                        + (168399850)
                        - (-703205676)
                     ^ 336043375;
               } else {
                  var18 = 2100640634;
                  var18 = jj.eq(var18, 1615899566);
               }
         }
      }
   }

   public static List<BlockPos> u(MinecraftClient var0, BlockPos var1, double var2, int var4, Predicate<BlockPos> var5) {
      int var20 = 1397268832;
      var20 = jj.G(var20, -218826408);

      while (true) {
         switch (var20) {
            case -1725956552:
               pc.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ln0ag3ktfarn", 32) ^ 3831448931780766583L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("207mkcimk7buk", 32) ^ 6934088105159012308L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("65n28nce9rvqf", 32) ^ -2505047324248637617L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8u3rkuuvqebrb", 32) ^ -3526471375786659989L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("77ivosge25lfi", 32) ^ -3734617807365417486L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1n9n9aq6qjiea", 32) ^ 2614033191688325578L)
               );
               vS.k(8813, (boolean)((int)432764183L ^ true));
            case -1725956551:
               if (!var0.world.isPosLoaded(var1)) {
                  var20 = 866064389;
                  var20 = jj.q(var20, 1554380374);
               } else {
                  var20 = -139038973;
                  var20 = jj.p(var20, -109417256);
               }
               break;
            case -1725956550:
               if (var0.world != null) {
                  var20 = 495938174;
                  var20 = jj.o(var20, 1820719515);
               } else {
                  var20 = 866064389;
                  var20 = jj.n(var20, 1405885440);
               }
               break;
            case -1725956549:
               if (var0 != null) {
                  var20 = Math.max(936826630, 1196462394)
                     + (-804621550)
                     - (2117797394);
               } else {
                  var20 = (866064389) / (8) / 14
                     ^ 1785805202
                     ^ -216319424;
               }
               break;
            case -1725956548:
               List var6 = var0.world
                  .getBlockState(var1)
                  .getOutlineShape(var0.world, var1)
                  .getBoundingBoxes()
                  .stream()
                  .map(var1x -> var1x.offset(var1))
                  .toList();
               HashMap var7 = new HashMap();
               qE var8 = new qE();
               int[] var9 = H(var1.getY(), var2, null, var6, (boolean)((int)1894691388L ^ true));
               int var10 = var9.length;
               int var11 = 0;
               var20 = (-2081170579 ^ -526070025 ^ -803505396)
                  - -487716116
                  - (-1350973021);

               label175:
               while (true) {
                  switch (var20) {
                     case 551852550:
                        int var12 = var9[var11];
                        int var13 = -3;
                        var20 = (Math.max(2122910870, 2036110022) ^ -1194055422 ^ -577901108)
                           - 4276909;

                        label173:
                        while (true) {
                           switch (var20) {
                              case 462390699:
                              default:
                                 if (var13 <= 3) {
                                    var20 = (
                                          Math.max(Math.max(-530391557, 46307572), 786854276)
                                             ^ 2049874959
                                       )
                                       - (960063455);
                                 } else {
                                    var20 = -1846474303 * (1424265837) / 2
                                       + 1275390230;
                                 }
                                 break;
                              case 462390700:
                                 int var14 = -3;
                                 var20 = (Math.max(399763157, -1816241913) ^ -204629773)
                                       / 12
                                    ^ 833120310
                                    ^ -1528020276;

                                 label171:
                                 while (true) {
                                    BlockPos var15;
                                    switch (var20) {
                                       case 1760108498:
                                          var13++;
                                          var20 = (
                                                Math.max(2122910870, 2036110022)
                                                   ^ -1194055422
                                                   ^ -577901108
                                             )
                                             - 4276909;
                                          continue label173;
                                       case 1760108499:
                                          cF.r(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("etirvdna8g9q1", 32) ^ -1239757162716584127L),
                                             1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6ko6rc5ntdora", 32) ^ 7665367777319248746L),
                                             (boolean)((int)-1696674355L ^ true),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6bu6ifeta7n5f", 32) ^ 7347854220909075631L)
                                          );
                                          kl.c(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7qf3f13l2n6hk", 32) ^ 4402390719833807412L), 2
                                          );
                                          var20 = Math.max(1108872278, 223870061)
                                                / 10
                                                / (11)
                                             + 904586959;
                                          continue;
                                       case 1760108500:
                                       default:
                                          if (var14 <= 3) {
                                             var20 = -813966990;
                                             var20 = jj.r(var20, -1101206262);
                                          } else {
                                             var20 = (
                                                   (1740854055) * (928519653) * (-1597876289)
                                                      ^ 999173637
                                                )
                                                - -1226050426;
                                          }
                                          continue;
                                       case 1760108501:
                                          var15 = var1.add(var13, var12, var14);
                                          if (!var15.down().equals(var1)) {
                                             var20 = -1486183749;
                                             var20 = jj.t(var20, 303737430);
                                          } else {
                                             var20 = 1784794875;
                                             var20 = jj.s(var20, -718974983);
                                          }
                                    }

                                    label169:
                                    while (true) {
                                       switch (var20) {
                                          case 1323492391:
                                             if (!ag(var15, var0, var8)) {
                                                var20 = 370268112;
                                                var20 = jj.y(var20, -1948448865);
                                             } else {
                                                var20 = Math.max(-726752208, 548772899) ^ 1851226120;
                                             }
                                             break;
                                          case 1323492392:
                                             var20 = 1784794875;
                                             var20 = jj.z(var20, 199636455);
                                             break;
                                          case 1323492393:
                                             if (!K(
                                                Vec3d.ofCenter(var15)
                                                   .add(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("ablgl5oea6sp5", 32) ^ -6496982124642208987L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("3l4l3i2vnn1et", 32) ^ 388233250629473329L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("68oh17ju71ald", 32) ^ 7233380497327434413L)
                                                   ),
                                                var6,
                                                (var2 + Double.longBitsToDouble(Long.parseUnsignedLong("1p6vrjq4t21r4", 32) ^ 2552410272171100004L))
                                                   * (var2 + Double.longBitsToDouble(Long.parseUnsignedLong("a4uslmuvpemfq", 32) ^ -7094412171566163462L))
                                             )) {
                                                var20 = -1185074458;
                                                var20 = jj.x(var20, 1206822928);
                                             } else {
                                                var20 = 1501837358;
                                                var20 = jj.w(var20, 415246073);
                                             }
                                             break;
                                          case 1323492394:
                                          default:
                                             if (ad(var15, var1, var0)) {
                                                var20 = -37199609;
                                                var20 = jj.u(var20, -1395009178);
                                             } else {
                                                var20 = Math.max(
                                                      Math.max(334168655, 678898200), -1403213144
                                                   )
                                                   ^ 1721093681;
                                             }
                                             break;
                                          case 1323492395:
                                             if (var5 != null) {
                                                var20 = -128812928;
                                                var20 = jj.A(var20, -607611673);
                                             } else {
                                                var20 = 1117281518 / 2
                                                   + (1595927054)
                                                   + (-831075414);
                                             }
                                             break;
                                          case 1323492396:
                                             var20 = 1784794875 - 1189661466
                                                ^ -645703114
                                                ^ -1273446938;
                                             break;
                                          case 1323492398:
                                             if (!var5.test(var15)) {
                                                var20 = ((-445276218) + 1158385309)
                                                      * (-1321314013)
                                                      * (-294442287)
                                                   - 1197762477;
                                             } else {
                                                var20 = 1117281518 / (2)
                                                   + (1595927054)
                                                   + -831075414;
                                             }
                                             break;
                                          case 1323492399:
                                             Vec3d var16 = var8.b(var15, var0);
                                             if (!K(var16, var6, var2 * var2)) {
                                                var20 = (
                                                      Math.max(
                                                            Math.max(72774947, -15161578),
                                                            125940447
                                                         )
                                                         ^ -356042780
                                                   )
                                                   - 1972224399;
                                             } else {
                                                var20 = (-1972985555) / (7) * (-1156503893)
                                                   + 1568554618;
                                             }

                                             Iterator var18;
                                             switch (var20) {
                                                case 2008597420:
                                                default:
                                                   var20 = 1784794875;
                                                   var20 = jj.B(var20, -1706712252);
                                                   continue;
                                                case 2008597422:
                                                   bX.s(0, (boolean)((int)-1108637477L ^ true));
                                                case 2008597421:
                                                   ArrayList var17 = new ArrayList(2);
                                                   if (t(var0, var1, var16, var2, var17) != null) {
                                                      var20 = 1085118500;
                                                      var20 = jj.D(var20, -771767194);
                                                   } else {
                                                      var20 = 1818434234;
                                                      var20 = jj.C(var20, 1295739092);
                                                   }

                                                   switch (var20) {
                                                      case -6482290:
                                                         ja.c(8.0);
                                                         return null;
                                                      case -6482289:
                                                      default:
                                                         return List.of();
                                                      case -6482288:
                                                         var18 = var17.iterator();
                                                         var20 = 896027918;
                                                         var20 = jj.E(var20, -746330710);
                                                   }
                                             }

                                             label166:
                                             while (true) {
                                                switch (var20) {
                                                   case 205314328:
                                                   default:
                                                      if (!var18.hasNext()) {
                                                         var20 = 1784794875;
                                                         var20 = jj.F(var20, 629234441);
                                                         continue label169;
                                                      }

                                                      var20 = ((624388316) - (1892916530)) / (2)
                                                            + 802690782
                                                         ^ 104146346;
                                                      continue;
                                                   case 205314329:
                                                      break;
                                                   case 205314330:
                                                      vK.a();
                                                      vS.a();
                                                }

                                                BlockPos var19 = (BlockPos)var18.next();
                                                if (!var19.equals(var15.down())) {
                                                   var20 = -1712097630 + -1761065224 + 780262895;
                                                } else {
                                                   var20 = (
                                                            Math.max(
                                                                  1623019582 * 1235783069,
                                                                  -1867843341
                                                               )
                                                               + (-362358215)
                                                         )
                                                         * (-16571795)
                                                      ^ -766317221;
                                                }

                                                while (true) {
                                                   switch (var20) {
                                                      case 1602067335:
                                                         throw null;
                                                      case 1602067336:
                                                         var20 = (
                                                               (896027918) * (1035368515)
                                                                     - -1318200847
                                                                  ^ -1644198726
                                                            )
                                                            - -892171541;
                                                         continue label166;
                                                      case 1602067337:
                                                      default:
                                                         var7.merge(var19, 1, Integer::sum);
                                                         var20 = (
                                                                  Math.max(1623019582 * (1235783069), -1867843341)
                                                                     + (-362358215)
                                                               )
                                                               * (-16571795)
                                                            ^ -766317221;
                                                   }
                                                }
                                             }
                                          case 1323492397:
                                             throw null;
                                          case 1323492400:
                                             var20 = (1784794875) - (1189661466)
                                                ^ -645703114
                                                ^ -1273446938;
                                             break;
                                          case 1323492401:
                                             var14++;
                                             var20 = (Math.max(399763157, -1816241913) ^ -204629773)
                                                   / 12
                                                ^ 833120310
                                                ^ -1528020276;
                                             continue label171;
                                          case 1323492402:
                                             var20 = 1784794875;
                                             var20 = jj.v(var20, -651046834);
                                       }
                                    }
                                 }
                              case 462390701:
                                 var11++;
                                 var20 = (-2081170579 ^ -526070025 ^ -803505396)
                                    - -487716116
                                    - -1350973021;
                                 continue label175;
                              case 462390702:
                                 ey.v(1, Float.intBitsToFloat(0));
                                 gn.q((boolean)(1), (boolean)((int)718708070L ^ true), (boolean)((int)1973198392L ^ true));
                                 var20 = -756710528;
                                 var20 = jj.k(var20, 1015669761);
                           }
                        }
                     case 551852551:
                     default:
                        if (var11 < var10) {
                           var20 = (-1913595840)
                                 / (11)
                                 / 4
                                 / 3
                              + (1358149197)
                              - 791799709;
                        } else {
                           var20 = Math.max(1378565362, -1838875666) + -826712810;
                        }
                        break;
                     case 551852552:
                        return var7.entrySet()
                           .stream()
                           .sorted(Entry.comparingByValue().reversed().thenComparingDouble(var1x -> ((BlockPos)var1x.getKey()).getSquaredDistance(var1)))
                           .limit(Math.max(1, var4))
                           .map(Entry::getKey)
                           .toList();
                     case 551852553:
                        iB.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("bj249a7mm1sgd", 32) ^ -455838477303352819L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a5m5fdj4e29f7", 32) ^ -7117746329297541657L),
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5bguk98o1d4fs", 32) ^ 1578463609516102140L)
                        );
                        VelocityBridge.shouldCancelPushOutOfBlocks();
                        var20 = Math.max(
                              (780273520) + (1382075780) + (266829587), 532327759
                           )
                           - (595171209);
                  }
               }
            case -1725956547:
            default:
               if (var1 != null) {
                  var20 = 1254067776;
                  var20 = jj.m(var20, 1416183265);
               } else {
                  var20 = 866064389;
                  var20 = jj.l(var20, 519420345);
               }
               break;
            case -1725956546:
               if (var0.player != null) {
                  var20 = ((1998904487) / (4) ^ -1561165436) * (773197913)
                     - 1726698476;
               } else {
                  var20 = 866064389 / 8 / 14
                     ^ 1785805202
                     ^ -216319424;
               }
               break;
            case -1725956545:
               return List.of();
         }
      }
   }

   public static List<BlockPos> v(MinecraftClient var0, BlockPos var1, double var2, int var4) {
      return u(var0, var1, var2, var4, null);
   }

   public static List<BlockPos> w(MinecraftClient var0, BlockPos var1, double var2, int var4, Predicate<BlockPos> var5, Predicate<BlockPos> var6, int var7) {
      return x(var0, var1, var2, var4, var5, var6, var7, null);
   }

   public static List<BlockPos> x(
      MinecraftClient var0, BlockPos var1, double var2, int var4, Predicate<BlockPos> var5, Predicate<BlockPos> var6, int var7, Predicate<Direction> var8
   ) {
      int var30 = (1810020140 * -204231761 ^ 38778335) - 878643781;

      while (true) {
         switch (var30) {
            case -1149819778:
               if (var7 > 0) {
                  var30 = -1127740535;
                  var30 = jj.bb(var30, -1989449628);
               } else {
                  var30 = Math.max(Math.max(-2018108855 * -689468159, -815241525), -124654904)
                        / (6)
                     ^ 1169545459;
               }
               break;
            case -1149819777:
               if (!var0.world.isPosLoaded(var1)) {
                  var30 = -2018108855;
                  var30 = jj.bd(var30, -1508041133);
               } else {
                  var30 = 793683382;
                  var30 = jj.bc(var30, -1028441690);
               }
               break;
            case -1149819775:
               hD.f(13);
            case -1149819776:
               if (var0.player != null) {
                  var30 = -1331675632;
                  var30 = jj.ba(var30, -1218252103);
               } else {
                  var30 = Math.max(
                           Math.max(-2018108855 * (-689468159), -815241525),
                           -124654904
                        )
                        / 6
                     ^ 1169545459;
               }
               break;
            case -1149819774:
               if (var0 != null) {
                  var30 = 202250121;
                  var30 = jj.aY(var30, 1486412940);
               } else {
                  var30 = -2018108855;
                  var30 = jj.aB(var30, -1145501849);
               }
               break;
            case -1149819773:
               if (var0.world != null) {
                  var30 = (37614195) * 69489079 ^ -1554147403;
               } else {
                  var30 = -2018108855;
                  var30 = jj.aZ(var30, 175285573);
               }
               break;
            case -1149819772:
               return List.of();
            case -1149819771:
               ArrayList var9 = new ArrayList(6);
               Direction[] var10 = Direction.values();
               int var11 = var10.length;
               int var12 = 0;
               var30 = -139797740;
               var30 = jj.be(var30, 2103868930);

               label354:
               while (true) {
                  Direction var34;
                  switch (var30) {
                     case -1475359823:
                        var34 = var10[var12];
                        if (var8 != null) {
                           var30 = 668306745 * -367267145 ^ -1688135659 ^ 991933233;
                        } else {
                           var30 = -914860870;
                           var30 = jj.bg(var30, 540034473);
                        }
                        break;
                     case -1475359822:
                        List var31 = List.of(new Box(var1));
                        qE var32 = new qE();
                        List var33 = null;
                        int[] var13 = H(var1.getY(), var2, null, var31, (boolean)(1));
                        int var14 = var13.length;
                        int var15 = 0;
                        var30 = Math.max(-1177614636, -1868107360) + (2064920939);

                        label334:
                        while (true) {
                           List var10000;
                           switch (var30) {
                              case 887306301:
                                 if (var33 == null) {
                                    var30 = 147688892;
                                    var30 = jj.aV(var30, -1701524777);
                                 } else {
                                    var30 = 1355297718;
                                    var30 = jj.aU(var30, -491295862);
                                 }
                                 continue;
                              case 887306302:
                                 var10000 = List.copyOf(var33);
                                 var30 = 640880617;
                                 var30 = jj.aX(var30, -1139647857);
                                 break;
                              case 887306303:
                              default:
                                 if (var15 < var14) {
                                    var30 = Math.max(-212899803, 300496173) ^ 621415791;
                                 } else {
                                    var30 = -384137880;
                                    var30 = jj.bo(var30, 752774450);
                                 }
                                 continue;
                              case 887306305:
                                 Y.c(
                                    0.5,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("973n6dq6j2uma", 32) ^ -3202368922524222774L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("75vlmh7r4jube", 32) ^ 5557079693880588654L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9irvv1gbrejio", 32) ^ -7390408036089115048L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c9dn6t0463pa9", 32) ^ -8883659330694290103L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("31ck3m0hmpv69", 32) ^ 8120697870634253513L)
                                 );
                              case 887306304:
                                 var10000 = List.of();
                                 var30 = 640880617;
                                 var30 = jj.aW(var30, 200766754);
                                 break;
                              case 887306306:
                                 int var16 = var13[var15];
                                 if (var1.getY() + var16 < var4) {
                                    var30 = -1830317222;
                                    var30 = jj.bq(var30, -496863325);
                                 } else {
                                    var30 = 933857805;
                                    var30 = jj.bp(var30, 215101823);
                                 }

                                 label327:
                                 while (true) {
                                    switch (var30) {
                                       case 1599087659:
                                          var15++;
                                          var30 = Math.max(-1177614636, -1868107360) + 2064920939;
                                          continue label334;
                                       case 1599087660:
                                       default:
                                          var30 = 476802317;
                                          var30 = jj.br(var30, 2095584029);
                                          break;
                                       case 1599087661:
                                          int var17 = -3;
                                          var30 = Math.max((2061727492) * (1752295981), 68483986)
                                             + (174997764)
                                             + (66145386);

                                          label325:
                                          while (true) {
                                             switch (var30) {
                                                case 309627135:
                                                   int var18 = -3;
                                                   var30 = -1154091004;
                                                   var30 = jj.bt(var30, 111286053);

                                                   label323:
                                                   while (true) {
                                                      BlockPos var19;
                                                      switch (var30) {
                                                         case -1096588420:
                                                            var19 = var1.add(var17, var16, var18);
                                                            if (!var19.equals(var1)) {
                                                               var30 = -1591224100;
                                                               var30 = jj.bv(var30, 984221046);
                                                            } else {
                                                               var30 = Math.max(
                                                                     1210903397 / 15,
                                                                     -1737122545
                                                                  )
                                                                  - -1653796953
                                                                  - (-490639428)
                                                                  + -1690228046;
                                                            }
                                                            break;
                                                         case -1096588419:
                                                            var17++;
                                                            var30 = Math.max(2061727492 * (1752295981), 68483986)
                                                               + (174997764)
                                                               + 66145386;
                                                            continue label325;
                                                         case -1096588417:
                                                            ScreenPass.pp$81b56591$buildFullscreen();
                                                         case -1096588418:
                                                         default:
                                                            if (var18 <= (3)) {
                                                               var30 = -1407159737;
                                                               var30 = jj.bu(var30, -1309153610);
                                                            } else {
                                                               var30 = (1884429127) * -773926723
                                                                  - -2101973010;
                                                            }
                                                            continue;
                                                      }

                                                      label321:
                                                      while (true) {
                                                         switch (var30) {
                                                            case 534935220:
                                                               var30 = Math.max(
                                                                     1210903397 / 15,
                                                                     -1737122545
                                                                  )
                                                                  - -1653796953
                                                                  - (-490639428)
                                                                  + -1690228046;
                                                               break;
                                                            case 534935221:
                                                               var30 = Math.max(
                                                                     1210903397 / (15), -1737122545
                                                                  )
                                                                  - -1653796953
                                                                  - (-490639428)
                                                                  + (-1690228046);
                                                               break;
                                                            case 534935222:
                                                            default:
                                                               if (var19.down().equals(var1)) {
                                                                  var30 = 1759370270;
                                                                  var30 = jj.bx(var30, 1585324839);
                                                               } else {
                                                                  var30 = -1854854382;
                                                                  var30 = jj.bw(var30, 748804313);
                                                               }
                                                               break;
                                                            case 534935223:
                                                               if (!K(
                                                                  Vec3d.ofCenter(var19)
                                                                     .add(
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("4v7oll9875tv3", 32) ^ 5737328271531636707L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("4n0ldsgd2h4p9", 32) ^ 8391127913223733957L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("csnuqhn3qttv6", 32) ^ -3575899276633507866L)
                                                                     ),
                                                                  var31,
                                                                  (var2 + 1.0)
                                                                     * (
                                                                        var2
                                                                           + Double.longBitsToDouble(Long.parseUnsignedLong("5evdvkhbakkbp", 32) ^ 7533888464210252153L)
                                                                     )
                                                               )) {
                                                                  var30 = 12096267;
                                                                  var30 = jj.bA(var30, -256580245);
                                                               } else {
                                                                  var30 = -1181702146;
                                                                  var30 = jj.bz(var30, 2124317137);
                                                               }
                                                               break;
                                                            case 534935224:
                                                               if (var5 != null) {
                                                                  var30 = 1432910211;
                                                                  var30 = jj.bE(var30, -1256814039);
                                                               } else {
                                                                  var30 = 197498729;
                                                                  var30 = jj.bD(var30, -795998359);
                                                               }
                                                               break;
                                                            case 534935225:
                                                               if (ag(var19, var0, var32)) {
                                                                  var30 = 760424016;
                                                                  var30 = jj.bC(var30, 1473641178);
                                                               } else {
                                                                  var30 = 1210903397;
                                                                  var30 = jj.bB(var30, 279497664);
                                                               }
                                                               break;
                                                            case 534935226:
                                                               if (!var5.test(var19)) {
                                                                  var30 = (-1058872729)
                                                                     - (-781030864)
                                                                     + 693526610
                                                                     - -119250475;
                                                               } else {
                                                                  var30 = 197498729;
                                                                  var30 = jj.bF(var30, -2076236411);
                                                               }
                                                               break;
                                                            case 534935227:
                                                               var30 = 1210903397;
                                                               var30 = jj.by(var30, -620157491);
                                                               break;
                                                            case 534935228:
                                                               var18++;
                                                               var30 = -1154091004;
                                                               var30 = jj.aT(var30, 327618210);
                                                               continue label323;
                                                            case 534935229:
                                                               Vec3d var20 = var32.b(var19, var0);
                                                               Iterator var21 = var9.iterator();
                                                               var30 = (
                                                                        -1750483333
                                                                           + (-1534605713)
                                                                           - 113675000
                                                                     )
                                                                     / 15
                                                                  ^ 127807243;

                                                               label318:
                                                               while (true) {
                                                                  BlockPos var23;
                                                                  Direction var24;
                                                                  BlockHitResult var25;
                                                                  switch (var30) {
                                                                     case 68257096:
                                                                     default:
                                                                        if (!var21.hasNext()) {
                                                                           var30 = Math.max(
                                                                                 1210903397 / 15,
                                                                                 -1737122545
                                                                              )
                                                                              - (-1653796953)
                                                                              - -490639428
                                                                              + (-1690228046);
                                                                           continue label321;
                                                                        }

                                                                        var30 = (
                                                                              Math.max(1885080886, -422327634)
                                                                                 ^ -1816188303
                                                                                 ^ 2020738094
                                                                           )
                                                                           + 905653158
                                                                           - (-847590971);
                                                                        continue;
                                                                     case 68257097:
                                                                        break label318;
                                                                     case 68257098:
                                                                        Direction var22 = (Direction)var21.next();
                                                                        var23 = var1.offset(var22);
                                                                        var24 = var22.getOpposite();
                                                                        var25 = kq.A(var0, var23, var24, var20, var2);
                                                                        if (var25 != null) {
                                                                           var30 = (
                                                                                    -1247486467
                                                                                       ^ 932039494
                                                                                       ^ 955675758
                                                                                 )
                                                                                 / (2)
                                                                              - -339491858;
                                                                        } else {
                                                                           var30 = (
                                                                                    (851531181) - 1981540012
                                                                                       ^ -1848660301
                                                                                 )
                                                                                 * -796030565
                                                                              ^ 33449286;
                                                                        }
                                                                  }

                                                                  while (true) {
                                                                     switch (var30) {
                                                                        case -240390787:
                                                                        default:
                                                                           if (var25.getBlockPos().offset(var25.getSide()).equals(var1)) {
                                                                              var30 = -741535048;
                                                                              var30 = jj.aD(var30, 887951438);
                                                                           } else {
                                                                              var30 = 851531181;
                                                                              var30 = jj.aC(var30, 831034725);
                                                                           }
                                                                           break;
                                                                        case -240390786:
                                                                           break label318;
                                                                        case -240390785:
                                                                           return List.of();
                                                                        case -240390784:
                                                                           Iterator var26 = y(var0, var23, var24).iterator();
                                                                           var30 = (-527100559 + (903849987))
                                                                                 / (13)
                                                                                 / 5
                                                                                 * 71284057
                                                                              - (-429303603);

                                                                           label308:
                                                                           while (true) {
                                                                              switch (var30) {
                                                                                 case 1600955961:
                                                                                    var30 = (
                                                                                             -1750483333
                                                                                                + (-1534605713)
                                                                                                - 113675000
                                                                                          )
                                                                                          / 15
                                                                                       ^ 127807243;
                                                                                    continue label318;
                                                                                 case 1600955962:
                                                                                    break label318;
                                                                                 case 1600955963:
                                                                                    Vec3d var27 = (Vec3d)var26.next();
                                                                                    if (var20.squaredDistanceTo(var27) > var2 * var2) {
                                                                                       var30 = 1317581852;
                                                                                       var30 = jj.aH(var30, 83912013);
                                                                                    } else {
                                                                                       var30 = -1982280510;
                                                                                       var30 = jj.aG(var30, -1117454905);
                                                                                    }

                                                                                    switch (var30) {
                                                                                       case -2071192848:
                                                                                          Vec3d var28 = var27.add(
                                                                                             var24.getOffsetX()
                                                                                                * Double.longBitsToDouble(
                                                                                                   Long.parseUnsignedLong("4csael83q1a69", 32) ^ 8728306927048655157L
                                                                                                ),
                                                                                             var24.getOffsetY() * 0.001,
                                                                                             var24.getOffsetZ()
                                                                                                * Double.longBitsToDouble(
                                                                                                   Long.parseUnsignedLong("cpflbv0mpboi0", 32) ^ -869535894524900420L
                                                                                                )
                                                                                          );
                                                                                          List var29 = z(
                                                                                             var0,
                                                                                             var20,
                                                                                             var28,
                                                                                             var1,
                                                                                             var23,
                                                                                             var7 + 1
                                                                                          );
                                                                                          if (var29 == null) {
                                                                                             var30 = (
                                                                                                      -527100559
                                                                                                         + 903849987
                                                                                                   )
                                                                                                   / (13)
                                                                                                   / (5)
                                                                                                   * (71284057)
                                                                                                - -429303603;
                                                                                             continue;
                                                                                          } else {
                                                                                             var30 = -1127318289
                                                                                                + -1758564302;

                                                                                             while (true) {
                                                                                                switch (var30) {
                                                                                                   case 1409084702:
                                                                                                      var33 = var29;
                                                                                                      var30 = Math.max(
                                                                                                            Math.max(
                                                                                                               -1903305781, 178143614
                                                                                                            ),
                                                                                                            1416069276
                                                                                                         )
                                                                                                         + -6984569;
                                                                                                      break;
                                                                                                   case 1409084703:
                                                                                                      var30 = -527100559;
                                                                                                      var30 = jj.aS(var30, 867136083);
                                                                                                      continue label308;
                                                                                                   case 1409084704:
                                                                                                      if (var29.contains(var19.down())) {
                                                                                                         var30 = 878698468;
                                                                                                         var30 = jj.aN(var30, 1426108275);
                                                                                                      } else {
                                                                                                         var30 = 1729875691;
                                                                                                         var30 = jj.aM(var30, 2108645841);
                                                                                                      }
                                                                                                      break;
                                                                                                   case 1409084705:
                                                                                                   default:
                                                                                                      if (var29.isEmpty()) {
                                                                                                         var30 = -527100559;
                                                                                                         var30 = jj.aJ(var30, 155233529);
                                                                                                         continue label308;
                                                                                                      }

                                                                                                      var30 = 1948094615;
                                                                                                      var30 = jj.aK(var30, -510379484);
                                                                                                      break;
                                                                                                   case 1409084706:
                                                                                                      var30 = -527100559;
                                                                                                      var30 = jj.aO(var30, 1174192630);
                                                                                                      continue label308;
                                                                                                   case 1409084707:
                                                                                                      var30 = (
                                                                                                               -527100559
                                                                                                                  + 903849987
                                                                                                            )
                                                                                                            / (13)
                                                                                                            / 5
                                                                                                            * 71284057
                                                                                                         - -429303603;
                                                                                                      continue label308;
                                                                                                   case 1409084708:
                                                                                                      if (var29.stream().allMatch(var6)) {
                                                                                                         var30 = (1543948737)
                                                                                                                  / (10)
                                                                                                               + -728678366
                                                                                                            ^ -1908814843;
                                                                                                      } else {
                                                                                                         var30 = Math.max(
                                                                                                               Math.max(
                                                                                                                  -1903305781,
                                                                                                                  178143614
                                                                                                               ),
                                                                                                               1416069276
                                                                                                            )
                                                                                                            + (-6984569);
                                                                                                      }
                                                                                                      break;
                                                                                                   case 1409084709:
                                                                                                      throw null;
                                                                                                   case 1409084710:
                                                                                                      if (var29.size() >= var33.size()) {
                                                                                                         var30 = Math.max(
                                                                                                                  -1516699009,
                                                                                                                  817740985
                                                                                                               )
                                                                                                               * (-435817197)
                                                                                                               * (853108341)
                                                                                                            - -1081716648;
                                                                                                      } else {
                                                                                                         var30 = -34891574;
                                                                                                         var30 = jj.aR(var30, 834598551);
                                                                                                      }
                                                                                                      break;
                                                                                                   case 1409084711:
                                                                                                      if (var33 != null) {
                                                                                                         var30 = 1506566376;
                                                                                                         var30 = jj.aQ(var30, 1743420357);
                                                                                                      } else {
                                                                                                         var30 = -34891574;
                                                                                                         var30 = jj.aP(var30, 481687714);
                                                                                                      }
                                                                                                      break;
                                                                                                   case 1409084712:
                                                                                                      if (var29.size() > var7) {
                                                                                                         var30 = -527100559;
                                                                                                         var30 = jj.aL(var30, 1324779077);
                                                                                                         continue label308;
                                                                                                      }

                                                                                                      var30 = (
                                                                                                            Math.max(
                                                                                                                  (-1008181381)
                                                                                                                     + (-484727676)
                                                                                                                     - (-1334537926),
                                                                                                                  1928584612
                                                                                                               )
                                                                                                               ^ -1132440867
                                                                                                         )
                                                                                                         - (2054595161);
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       case -2071192847:
                                                                                       default:
                                                                                          var30 = -527100559;
                                                                                          var30 = jj.aI(var30, 1518149383);
                                                                                          continue;
                                                                                       case -2071192846:
                                                                                          throw null;
                                                                                    }
                                                                                 case 1600955964:
                                                                                 default:
                                                                                    if (var26.hasNext()) {
                                                                                       var30 = -982622468;
                                                                                       var30 = jj.aF(var30, 270570642);
                                                                                    } else {
                                                                                       var30 = 870889712;
                                                                                       var30 = jj.aE(var30, 725192092);
                                                                                    }
                                                                              }
                                                                           }
                                                                     }
                                                                  }
                                                               }

                                                               dq.h(
                                                                  0,
                                                                  5,
                                                                  1,
                                                                  10,
                                                                  3
                                                               );
                                                               SlotUtils.indexToId(1);
                                                               return null;
                                                            case 534935230:
                                                               throw null;
                                                         }
                                                      }
                                                   }
                                                case 309627136:
                                                default:
                                                   if (var17 > 3) {
                                                      var30 = 476802317;
                                                      var30 = jj.bs(var30, -1110169512);
                                                      continue label327;
                                                   }

                                                   var30 = (-1746114493) * -1633722779
                                                      - 87757273
                                                      - (-1032117865);
                                                   break;
                                                case 309627137:
                                                   throw null;
                                             }
                                          }
                                       case 1599087662:
                                          throw null;
                                    }
                                 }
                           }

                           switch (var30) {
                              case -1161219335:
                                 ModuleMessages.Level.values();
                                 gM.d(Float.intBitsToFloat(-1082130432));
                              case -1161219334:
                              default:
                                 return var10000;
                           }
                        }
                     case -1475359821:
                        return List.of();
                     case -1475359820:
                        if (var9.isEmpty()) {
                           var30 = 1621445084;
                           var30 = jj.bn(var30, -319890532);
                        } else {
                           var30 = (-1165199041 + -1142383428) * 533016201
                              + -364056993;
                        }
                        continue;
                     case -1475359819:
                        J.c(2, 3, 1);
                        fI.l(
                           (boolean)((int)1669685380L ^ true),
                           (boolean)(0),
                           Long.parseUnsignedLong("esee7r7m1pndk", 32) ^ 1280772880227050056L,
                           Long.parseUnsignedLong("4fstp69f9vsid", 32) ^ 5184691222020616775L,
                           Long.parseUnsignedLong("fher2gt17bn1d", 32) ^ 523716598583403474L
                        );
                        var30 = 1571365821 - (-1228304126) - -2097052329;
                        continue;
                     case -1475359818:
                     default:
                        if (var12 < var11) {
                           var30 = -1452624835;
                           var30 = jj.bf(var30, -1040301520);
                        } else {
                           var30 = Math.max(
                                 (2026159691) + -899215458 - 2027233236,
                                 237639999
                              )
                              - (2008433509)
                              - (-295433690);
                        }
                        continue;
                  }

                  label352:
                  while (true) {
                     BlockPos var35;
                     switch (var30) {
                        case -128680297:
                           throw null;
                        case -128680296:
                           var12++;
                           var30 = (-139797740) - (483216435) ^ 1926382935;
                           continue label354;
                        case -128680295:
                           var30 = -1779503809;
                           var30 = jj.bi(var30, -1207200936);
                           continue;
                        case -128680294:
                           var35 = var1.offset(var34);
                           if (!var0.world.isPosLoaded(var35)) {
                              var30 = 1660289337 * -1950000037 - 143821274;
                           } else {
                              var30 = -2142841668;
                              var30 = jj.bj(var30, -552130384);
                           }
                           break;
                        case -128680293:
                        default:
                           if (!var8.test(var34)) {
                              var30 = -939326927;
                              var30 = jj.bh(var30, 1279448395);
                           } else {
                              var30 = Math.max(-914860870, -1933998717) ^ 824977952;
                           }
                           continue;
                     }

                     while (true) {
                        switch (var30) {
                           case 1898799465:
                           default:
                              var30 = -908193548 + (779513252);
                              continue label352;
                           case 1898799466:
                              BlockState var36 = var0.world.getBlockState(var35);
                              if (var36.isAir()) {
                                 var30 = -908193548 + 779513252;
                                 continue label352;
                              }

                              var30 = 224220958;
                              var30 = jj.bk(var30, -1549512626);

                              while (true) {
                                 switch (var30) {
                                    case 1591346716:
                                    default:
                                       if (var36.isReplaceable()) {
                                          var30 = -1779503809;
                                          var30 = jj.bl(var30, -1924775008);
                                          continue label352;
                                       }

                                       var30 = -526885281
                                          - -340209269
                                          - -167384226
                                          + (1610638503);
                                       break;
                                    case 1591346717:
                                       if (var36.getOutlineShape(var0.world, var35).isEmpty()) {
                                          var30 = -628647224;
                                          var30 = jj.bm(var30, -1280153194);
                                       } else {
                                          var30 = Math.max(-492178240, 2044959402)
                                                * 1027974133
                                                / (12)
                                             + (1675062070);
                                       }
                                       break;
                                    case 1591346718:
                                       jV.p(
                                          7,
                                          1,
                                          -1,
                                          11,
                                          256,
                                          2
                                       );
                                       DamageUtils.model();
                                    case 1591346715:
                                       var9.add(var34);
                                       var30 = -908193548 + (779513252);
                                       continue label352;
                                    case 1591346719:
                                       var30 = -908193548 + (779513252);
                                       continue label352;
                                 }
                              }
                           case 1898799467:
                              pc.h(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("do7voqkqj7nb1", 32) ^ -7188878785562550943L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3725o3u22lp3d", 32) ^ 8335239455856845933L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f8q0os47cd9l7", 32) ^ -3776240932655552857L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1tcsslagkq0n8", 32) ^ -6826440353498987800L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("43llqc8rmh2to", 32) ^ 132498170053168056L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5imrpfdh2bcqn", 32) ^ 1837320743825027927L)
                              );
                              var30 = (75800278 ^ -1750138832 ^ 1861622092)
                                 + 1584500940
                                 - (-1914366629)
                                 + 282729700;
                        }
                     }
                  }
               }
            case -1149819770:
            default:
               if (var1 != null) {
                  var30 = 240029727;
                  var30 = jj.aA(var30, -1614644099);
               } else {
                  var30 = Math.max(Math.max((-2018108855) * (-689468159), -815241525), -124654904)
                        / 6
                     ^ 1169545459;
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static List<Vec3d> y(MinecraftClient var0, BlockPos var1, Direction var2) {
      int var10 = -292553577;
      var10 = jj.bY(var10, -1116934047);
      switch (var10) {
         case 602716462:
         default:
            ArrayList var3 = new ArrayList();
            Iterator var4 = var0.world.getBlockState(var1).getOutlineShape(var0.world, var1).getBoundingBoxes().iterator();
            var10 = Math.max((77041457) + -1009388077 + (819202713), 1538181995)
               - (-1590767998);

            label74:
            while (true) {
               switch (var10) {
                  case -1166017304:
                     aA.b(2);
                     ap.c(
                        Double.longBitsToDouble(Long.parseUnsignedLong("f3drrhtnup2ou", 32) ^ -3578255522934256866L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ktcnquu3v6t3", 32) ^ -5362212828482659421L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6cinnp6fte7cv", 32) ^ 2743809043340926367L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eejf3mo2b5hf2", 32) ^ -1779515906839099934L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2duuc3reuvaru", 32) ^ 7395697971040332670L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8ittf61ci8pmp", 32) ^ -3929479527668619559L)
                     );
                  case -1166017302:
                     Box var5 = (Box)var4.next();
                     Box var6 = var5.offset(var1);
                     Vec3d var7 = T(var6, var2);
                     var3.add(var7);
                     int var8 = -1;
                     var10 = (1585477463) / (12) / 5
                           + -530455542
                        ^ 1784460097;

                     label72:
                     while (true) {
                        switch (var10) {
                           case -1951815047:
                              mj.e(0);
                              oy.k(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bvrcq10tndavi", 32) ^ -4616864682836841486L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3anir3mtri5ko", 32) ^ 8457297333510018712L),
                                 Float.intBitsToFloat(1073741824),
                                 (boolean)((int)-654226417L ^ true),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("em2vdqj5ngm9d", 32) ^ -3099622420311942867L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("47qd6qa81jsg8", 32) ^ 274058575630430728L),
                                 Float.intBitsToFloat(0),
                                 (boolean)((int)-866794492L ^ true)
                              );
                              var10 = (-1612947752 - (351823073) + (724208969))
                                    * (1422637987)
                                 ^ -185354546;
                              break;
                           case -1951815046:
                              int var9 = -1;
                              var10 = -1661154105;
                              var10 = jj.bP(var10, -1786371843);

                              while (true) {
                                 switch (var10) {
                                    case 1166819176:
                                       vl.h(
                                          Float.intBitsToFloat(0),
                                          Float.intBitsToFloat(-1082130432),
                                          Float.intBitsToFloat(0),
                                          Float.intBitsToFloat(0)
                                       );
                                       qk.v(Double.longBitsToDouble(Long.parseUnsignedLong("ac69vu0blk0br", 32) ^ -1855412746060168837L));
                                    case 1166819177:
                                    default:
                                       if (var9 <= (1)) {
                                          var10 = Math.max(709596674, -342972221)
                                             + -13222321
                                             - -470444826;
                                       } else {
                                          var10 = 1882065753;
                                          var10 = jj.bQ(var10, 2127545987);
                                       }
                                       break;
                                    case 1166819178:
                                       var8 += 2;
                                       var10 = 1585477463;
                                       var10 = jj.bW(var10, -180458673);
                                       continue label72;
                                    case 1166819179:
                                       Vec3d var10001;
                                       switch (switch (<unrepresentable>.a[var2.getAxis().ordinal()]) {
                                          case 1 -> ((558736732) + -422107766 ^ 561523047)
                                             - -30921642;
                                          case 2 -> {
                                             var10 = -1737626331;
                                             yield jj.bR(var10, -21426515);
                                          }
                                          case 3 -> {
                                             var10 = 1707296154;
                                             yield jj.bS(var10, -1108770534);
                                          }
                                          default -> Math.max(
                                                Math.max(-542233836 * (702350129), -1218077303),
                                                -1641552379
                                             )
                                             + (-333890472);
                                       }) {
                                          case 724875050:
                                             var10001 = var7.add(
                                                var8 * var6.getLengthX() / Double.longBitsToDouble(Long.parseUnsignedLong("ed6356daaj8gb", 32) ^ -6446791595442724341L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5m2sojn1r7jne", 32) ^ 6560505085555887854L),
                                                var9 * var6.getLengthZ() / Double.longBitsToDouble(Long.parseUnsignedLong("79m4hsci7b7bc", 32) ^ 3803450290069675372L)
                                             );
                                             var10 = 1862817774 * 232955631 + (-1932471857)
                                                ^ 1542027395;
                                             break;
                                          case 724875051:
                                             var10001 = var7.add(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ciirugcgb01vg", 32) ^ -3941917947178514448L),
                                                var8 * var6.getLengthY() / Double.longBitsToDouble(Long.parseUnsignedLong("29tu8boo4b3cf", 32) ^ 7271000430275300751L),
                                                var9 * var6.getLengthZ() / Double.longBitsToDouble(Long.parseUnsignedLong("363tob8cf8ul7", 32) ^ 8295551735744985767L)
                                             );
                                             var10 = 1862817774;
                                             var10 = jj.bT(var10, 2061481717);
                                             break;
                                          case 724875052:
                                          default:
                                             throw new MatchException(null, null);
                                          case 724875053:
                                             var10001 = var7.add(
                                                var8 * var6.getLengthX() / Double.longBitsToDouble(Long.parseUnsignedLong("831vomla4i07b", 32) ^ -4496852245219311381L),
                                                var9 * var6.getLengthY() / Double.longBitsToDouble(Long.parseUnsignedLong("87j8pin4o8vt1", 32) ^ -4333279135338823775L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ffidsipcks558", 32) ^ -591734522093103960L)
                                             );
                                             var10 = 1862817774;
                                             var10 = jj.bU(var10, -1937597318);
                                             break;
                                          case 724875054:
                                             throw null;
                                       }

                                       switch (var10) {
                                          case 1242740098:
                                          default:
                                             var3.add(var10001);
                                             var9 += 2;
                                             var10 = -1661154105;
                                             var10 = jj.bV(var10, 1529472316);
                                             break;
                                          case 1242740099:
                                             throw null;
                                       }
                                 }
                              }
                           case -1951815045:
                           default:
                              if (var8 <= (1)) {
                                 var10 = Math.max(-241658815, -854609723)
                                       * 54996049
                                       / 4
                                       * 1447619573
                                    - (-334268177);
                              } else {
                                 var10 = -1695433310 - 1409613002 - -1153231268;
                              }
                              break;
                           case -1951815044:
                              var10 = 77041457;
                              var10 = jj.bX(var10, -1743288383);
                              continue label74;
                        }
                     }
                  case -1166017303:
                  default:
                     if (var4.hasNext()) {
                        var10 = 854962564;
                        var10 = jj.bO(var10, -1148269388);
                     } else {
                        var10 = (-845182361) + (1613597329) ^ -1061521383 ^ 1460178954;
                     }
                     break;
                  case -1166017301:
                     return var3;
               }
            }
         case 602716463:
            qY.ad();
            CameraTweaksBridge.skipsClip();
            return null;
      }
   }

   private static List<BlockPos> z(MinecraftClient var0, Vec3d var1, Vec3d var2, BlockPos var3, BlockPos var4, int var5) {
      int var11 = -305074946;
      var11 = jj.kI(var11, -1928070870);
      switch (var11) {
         case 1740156612:
         default:
            ArrayList var6 = new ArrayList(2);
            Iterator var7 = A(var1, var2, 64).iterator();
            var11 = -908467319 ^ 794113360 ^ 1627649897;

            label84:
            while (true) {
               BlockPos var8;
               switch (var11) {
                  case -2020662864:
                  default:
                     if (var7.hasNext()) {
                        var11 = -1888746669;
                        var11 = jj.ky(var11, -401051087);
                     } else {
                        var11 = (
                              ((210381924) * (1074480721) ^ -1830159361)
                                    + -2031967755
                                 ^ 247070337
                           )
                           + (-1199153952);
                     }
                     continue;
                  case -2020662863:
                     return var6;
                  case -2020662862:
                     he.a();
                     uC.e(2, 1);
                     var11 = -386179642;
                     var11 = jj.kx(var11, 609872207);
                     continue;
                  case -2020662861:
                     var8 = (BlockPos)var7.next();
                     if (var8.equals(var3)) {
                        var11 = -908467319;
                        var11 = jj.kz(var11, 208786948);
                        continue;
                     }

                     var11 = 357865911 - -941944373;
               }

               while (true) {
                  switch (var11) {
                     case 1299810279:
                        BlockState var9 = var0.world.getBlockState(var8);
                        if (var9.isAir()) {
                           var11 = (154023567) / 16
                              + (-54673337)
                              - (-969677086)
                              - -595562572;
                        } else {
                           var11 = 772242225;
                           var11 = jj.kC(var11, 1226791788);
                        }

                        switch (var11) {
                           case 1520192791:
                              VoxelShape var10 = var9.getOutlineShape(var0.world, var8);
                              if (var10.isEmpty()) {
                                 var11 = -908467319 ^ 794113360 ^ 1627649897;
                                 continue label84;
                              }

                              var11 = -1287826798
                                 + (-592042138)
                                 + (-15425379);

                              while (true) {
                                 switch (var11) {
                                    case -1895294316:
                                       GrimCombatCoordinator.sameLook(
                                          Float.intBitsToFloat(1065353216),
                                          Float.intBitsToFloat(0),
                                          Float.intBitsToFloat(1120403456),
                                          Float.intBitsToFloat(1092616192)
                                       );
                                    case -1895294317:
                                       var11 = -908467319;
                                       var11 = jj.kF(var11, -1684284078);
                                       continue label84;
                                    case -1895294315:
                                    default:
                                       if (var10.raycast(var1, var2, var8) == null) {
                                          var11 = -1917863829;
                                          var11 = jj.kE(var11, -166114244);
                                       } else {
                                          var11 = 1193249641;
                                          var11 = jj.kD(var11, 1245433191);
                                       }
                                       break;
                                    case -1895294314:
                                       var11 = -908467319 ^ 794113360 ^ 1627649897;
                                       continue label84;
                                    case -1895294313:
                                       var11 = 210381924;
                                       var11 = jj.kH(var11, 2074064472);
                                       continue label84;
                                    case -1895294312:
                                       var6.add(var8);
                                       if (var6.size() >= var5) {
                                          var11 = -1712168117;
                                          var11 = jj.kG(var11, 2137056053);
                                       } else {
                                          var11 = (-646810141)
                                                + (1780625660)
                                                - -1502778538
                                                - (300721677)
                                             ^ 70422506;
                                       }
                                 }
                              }
                           case 1520192792:
                              throw null;
                           case 1520192793:
                           default:
                              var11 = -908467319 ^ 794113360 ^ 1627649897;
                              continue label84;
                        }
                     case 1299810280:
                        if (!var0.world.isPosLoaded(var8)) {
                           var11 = Math.max(87211627, 1678206262) + (1628577073)
                              ^ -2006973044;
                        } else {
                           var11 = (2124562211) - (155685158) - (669066774);
                        }
                        break;
                     case 1299810281:
                        fg.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("b5ukultfgm4hr", 32) ^ -938263096302300613L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("97sqci8f7034s", 32) ^ -7785795140333859684L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dv1ojur4r8v9h", 32) ^ -6951565549156139727L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c3j6f77n9ki09", 32) ^ 9096373195104733193L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("33ac3djpoi20n", 32) ^ 3578535882888120343L)
                        );
                        return null;
                     case 1299810282:
                        var11 = -908467319 ^ 794113360 ^ 1627649897;
                        continue label84;
                     case 1299810283:
                        return null;
                     case 1299810284:
                     default:
                        if (var8.equals(var4)) {
                           var11 = 37829307;
                           var11 = jj.kB(var11, -1603534115);
                        } else {
                           var11 = -51468971;
                           var11 = jj.kA(var11, 1889095284);
                        }
                  }
               }
            }
         case 1740156613:
            aX.e(
               Float.intBitsToFloat(1056964608),
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1065353216)
            );
            return pt.a();
      }
   }

   public static List<BlockPos> A(Vec3d var0, Vec3d var1, int var2) {
      int var31 = 1337868182 - -531429108 + -1080902328;

      while (true) {
         switch (var31) {
            case 788394959:
               ArrayList var32 = new ArrayList();
               int var33 = (int)Math.floor(var0.x);
               int var34 = (int)Math.floor(var0.y);
               int var35 = (int)Math.floor(var0.z);
               int var36 = (int)Math.floor(var1.x);
               int var37 = (int)Math.floor(var1.y);
               int var9 = (int)Math.floor(var1.z);
               double var10 = var1.x - var0.x;
               double var12 = var1.y - var0.y;
               double var14 = var1.z - var0.z;
               if (var10 > Double.longBitsToDouble(Long.parseUnsignedLong("93g862qbpicu7", 32) ^ -7944061573602397241L)) {
                  var31 = 535168253 - 1268918400 + -531199237;
               } else {
                  var31 = -1816803628;
                  var31 = jj.W(var31, 132383523);
               }

               while (true) {
                  int var10000;
                  switch (var31) {
                     case -1264949384:
                     default:
                        var10000 = 1;
                        var31 = 1119882374 / 13 / 3 * (1497896801) - (1377669956) - -1453246818;
                        break;
                     case -1264949383:
                        if (var10 < Double.longBitsToDouble(Long.parseUnsignedLong("68ji7nf168p34", 32) ^ 7227793323722040420L)) {
                           var31 = (
                                 1538270985 - 432587664 - (-668849166) - (-1701658567)
                                    ^ -26702380
                              )
                              - 2092995358;
                        } else {
                           var31 = (Math.max(-1011129309, -1673752818) + (-1913952270))
                                 / (4)
                              + -1607420810;
                        }
                        continue;
                     case -1264949382:
                        return null;
                     case -1264949381:
                        var10000 = 0;
                        var31 = 1119882374 / (13) / (3) * (1497896801)
                           - 1377669956
                           - -1453246818;
                        break;
                     case -1264949380:
                        var10000 = -1;
                        var31 = (1119882374)
                              / 13
                              / 3
                              * 1497896801
                           - 1377669956
                           - (-1453246818);
                  }

                  while (true) {
                     switch (var31) {
                        case -961057455:
                           hI.i(9);
                           var31 = -809860010;
                           var31 = jj.H(var31, 660695096);
                           break;
                        case -961057454:
                        default:
                           int var16 = var10000;
                           if (var12 > Double.longBitsToDouble(Long.parseUnsignedLong("36guj9ar11uos", 32) ^ 3694028437209545500L)) {
                              var31 = Math.max(
                                    (1867735360 - (-1330253438) ^ 1148002827)
                                       * (1392976443),
                                    -1918051164
                                 )
                                 - (-522136388);
                           } else {
                              var31 = (-927016793 + 1538304937)
                                    * -418278117
                                    / 11
                                    * -636445999
                                 + (487496942);
                           }

                           label326:
                           while (true) {
                              switch (var31) {
                                 case -1379525126:
                                    var10000 = 0;
                                    var31 = ((-708950557) / 7 + 1554792456) / 4
                                       + (-510300588);
                                    break label326;
                                 case -1379525124:
                                    if (var12 < Double.longBitsToDouble(Long.parseUnsignedLong("9594prm385s8q", 32) ^ -7880004271267974886L)) {
                                       var31 = 1692521306 * 584806917 + 1848356020
                                          ^ -1201288300
                                          ^ -1391249633;
                                    } else {
                                       var31 = 1840169671;
                                       var31 = jj.Y(var31, -1764772148);
                                    }
                                    break;
                                 case -1379525123:
                                    var10000 = -1;
                                    var31 = -708950557;
                                    var31 = jj.Z(var31, 190026640);
                                    break label326;
                                 case -1379525122:
                                    mC.f(Double.longBitsToDouble(Long.parseUnsignedLong("a09ilqdi3jmis", 32) ^ 2294115426599819868L));
                                 case -1379525125:
                                 default:
                                    var10000 = 1;
                                    var31 = -708950557;
                                    var31 = jj.X(var31, 2021016361);
                                    break label326;
                              }
                           }

                           int var17;

                           var31 = switch (var31) {
                              case -146922138 -> throw null;
                              default -> {
                                 var17 = var10000;
                                 if (var14 > Double.longBitsToDouble(Long.parseUnsignedLong("1q08blq7r97dd", 32) ^ 2089964546439814573L)) {
                                    var31 = -1094667544;
                                    yield jj.aa(var31, -1256039890);
                                 } else {
                                    yield Math.max(934202101, 1112275159) - -887348504;
                                 }
                              }
                           };

                           label321:
                           while (true) {
                              switch (var31) {
                                 case 1999623660:
                                    var10000 = 0;
                                    var31 = Math.max(869235196 - 1110495494 + (1128896899), 170535176)
                                       + -1249642951
                                       + 1669193357;
                                    break label321;
                                 case 1999623661:
                                 default:
                                    var10000 = 1;
                                    var31 = 869235196;
                                    var31 = jj.ab(var31, 228717594);
                                    break label321;
                                 case 1999623662:
                                    fh.g();
                                    var31 = (-903531174) / 11 + (619591147);
                                    break;
                                 case 1999623663:
                                    if (var14 < Double.longBitsToDouble(Long.parseUnsignedLong("djgjisg7n6g06", 32) ^ -2755513698160001018L)) {
                                       var31 = -885147719 / 10
                                          + -633419554
                                          + -1573409307;
                                    } else {
                                       var31 = ((1568298581) - 808022486) * 1014298023 - (-791755795);
                                    }
                                    break;
                                 case 1999623664:
                                    var10000 = -1;
                                    var31 = 869235196;
                                    var31 = jj.ac(var31, -586355492);
                                    break label321;
                              }
                           }

                           int var18;
                           switch (var31) {
                              case 1307187008:
                                 jV.x(
                                    (boolean)((int)1809489184L ^ true),
                                    100,
                                    1,
                                    3,
                                    -2,
                                    -5,
                                    8,
                                    -6,
                                    7
                                 );
                              case 1307187007:
                              default:
                                 var18 = var10000;
                                 if (var16 == 0) {
                                    var31 = 680509114 * (499884479) - -1788648693
                                       ^ -920862106;
                                 } else {
                                    var31 = -1337082888;
                                    var31 = jj.ad(var31, -162837069);
                                 }
                           }

                           while (true) {
                              double var105;
                              switch (var31) {
                                 case -1387257382:
                                    throw null;
                                 case -1387257381:
                                    var105 = var33 + 1 - var0.x;
                                    var31 = (
                                          Math.max(480644264, -1492742356) * (-229636291)
                                             ^ -559794975
                                             ^ 835329751
                                       )
                                       + 191815201;
                                    break;
                                 case -1387257380:
                                    var105 = var0.x - var33;
                                    var31 = (
                                          Math.max(480644264, -1492742356) * (-229636291)
                                             ^ -559794975
                                             ^ 835329751
                                       )
                                       + (191815201);
                                    break;
                                 case -1387257379:
                                 default:
                                    var105 = Double.longBitsToDouble(Long.parseUnsignedLong("53ic62t5ai29j", 32) ^ 3330840834012154163L);
                                    var31 = Math.max(1340890904, -1358510173) + -1401349772
                                       ^ -2125697597
                                       ^ -1520860911;
                                    break;
                                 case -1387257378:
                                    if (var16 > 0) {
                                       var31 = -32737311;
                                       var31 = jj.af(var31, 1758423786);
                                    } else {
                                       var31 = -929616203;
                                       var31 = jj.ae(var31, -221544290);
                                    }
                                    continue;
                              }

                              while (true) {
                                 double var19;
                                 switch (var31) {
                                    case -663710627:
                                       return null;
                                    case -663710626:
                                       var19 = var105;
                                       if (var17 == 0) {
                                          var31 = Math.max(730043365, 1776473349) + (992400632);
                                       } else {
                                          var31 = -686735252 / 6 + -1411637438;
                                       }
                                       break;
                                    case -663710625:
                                    default:
                                       var105 /= Math.abs(var10);
                                       var31 = 1340890904;
                                       var31 = jj.ag(var31, -1347006248);
                                       continue;
                                 }

                                 while (true) {
                                    double var106;
                                    switch (var31) {
                                       case -1526093317:
                                          var106 = var0.y - var34;
                                          var31 = -1624717075 - 470973525 - 663282463;
                                          break;
                                       case -1526093316:
                                          throw null;
                                       case -1526093315:
                                       default:
                                          var106 = Double.longBitsToDouble(Long.parseUnsignedLong("9cbrdrgakl5eu", 32) ^ -1594434951048423970L);
                                          var31 = 526796738 * -1404361795
                                             - 1725003655
                                             + (976642245);
                                          break;
                                       case -1526093314:
                                          var106 = var34 + 1 - var0.y;
                                          var31 = (-1624717075) - (470973525) - (663282463);
                                          break;
                                       case -1526093313:
                                          if (var17 > 0) {
                                             var31 = 1060738166;
                                             var31 = jj.ah(var31, 385001447);
                                          } else {
                                             var31 = Math.max((-1906045359) - 1132319035, -1651766468)
                                                - (-1512271077);
                                          }
                                          continue;
                                    }

                                    label304:
                                    while (true) {
                                       switch (var31) {
                                          case 1535994231:
                                             gT.d(Long.parseUnsignedLong("efp9a8edjdstt", 32) ^ 1736935611426212930L);
                                             SlotUtils.isMain(127);
                                          case 1535994232:
                                             break label304;
                                          case 1535994233:
                                          default:
                                             var106 /= Math.abs(var12);
                                             var31 = -631700393;
                                             var31 = jj.ai(var31, 718211710);
                                       }
                                    }

                                    double var21 = var106;
                                    if (var18 == 0) {
                                       var31 = 824508595;
                                       var31 = jj.aj(var31, 1584968073);
                                    } else {
                                       var31 = (((1316939891) + 257374751) / 14 ^ 568702627)
                                          + 1196159405;
                                    }

                                    label298:
                                    while (true) {
                                       switch (var31) {
                                          case 1856134383:
                                          default:
                                             var107 = Double.POSITIVE_INFINITY;
                                             var31 = -746024278;
                                             var31 = jj.ak(var31, -120060743);
                                             break label298;
                                          case 1856134384:
                                             mD.i(Float.intBitsToFloat(0), Float.intBitsToFloat(-1090519040));
                                          case 1856134386:
                                             var107 = var0.z - var35;
                                             var31 = Math.max(
                                                      -228132078 + (-1198724043) + -1702708611,
                                                      1455547109
                                                   )
                                                   + 1641164199
                                                ^ 613949694;
                                             break label298;
                                          case 1856134385:
                                             var107 = var35 + 1 - var0.z;
                                             var31 = -228132078;
                                             var31 = jj.am(var31, -2011366827);
                                             break label298;
                                          case 1856134387:
                                             if (var18 > 0) {
                                                var31 = 1794802801;
                                                var31 = jj.al(var31, -128086667);
                                             } else {
                                                var31 = (
                                                         Math.max(-726058012, -1041776782) * 1033151197
                                                            + (1454382703)
                                                      )
                                                      * (135966223)
                                                   ^ -1410838753;
                                             }
                                       }
                                    }

                                    while (true) {
                                       switch (var31) {
                                          case -1676922766:
                                          default:
                                             var107 /= Math.abs(var14);
                                             var31 = (-746024278) * (-1154091425)
                                                + 1301007896
                                                - -112236870;
                                             break;
                                          case -1676922765:
                                             wk.d(
                                                Float.intBitsToFloat(-1073741824),
                                                Float.intBitsToFloat(-1082130432),
                                                Float.intBitsToFloat(1073741824)
                                             );
                                             return uC.e(5, -8);
                                          case -1676922764:
                                             double var23 = var107;
                                             if (var16 == 0) {
                                                var31 = 695329499 - 1250547554;
                                             } else {
                                                var31 = 897856561;
                                                var31 = jj.an(var31, 1917952278);
                                             }

                                             double var108;
                                             switch (var31) {
                                                case -555218057:
                                                   var108 = Double.longBitsToDouble(Long.parseUnsignedLong("599qn0s939re9", 32) ^ 7734746572913962441L)
                                                      / Math.abs(var10);
                                                   var31 = -645824924;
                                                   var31 = jj.ap(var31, 113895451);
                                                   break;
                                                case -555218056:
                                                   throw null;
                                                case -555218055:
                                                default:
                                                   var108 = Double.longBitsToDouble(Long.parseUnsignedLong("cd6mv1232udf3", 32) ^ -5086007601457580573L);
                                                   var31 = -645824924;
                                                   var31 = jj.ao(var31, -1143299342);
                                             }

                                             switch (var31) {
                                                case -122836571:
                                                default:
                                                   double var25 = var108;
                                                   if (var17 == 0) {
                                                      var31 = 590855113;
                                                      var31 = jj.ar(var31, -1079416006);
                                                   } else {
                                                      var31 = -880626092;
                                                      var31 = jj.aq(var31, 486499327);
                                                   }

                                                   double var109;
                                                   switch (var31) {
                                                      case 945318028:
                                                         aq.f(0, (boolean)(0));
                                                         hD.l(3);
                                                         return null;
                                                      case 945318029:
                                                         var109 = Double.longBitsToDouble(Long.parseUnsignedLong("a8ji53kp3e565", 32) ^ -7224260760556858171L)
                                                            / Math.abs(var12);
                                                         var31 = 581778129 * -253761677 ^ 1930313165;
                                                         break;
                                                      case 945318030:
                                                      default:
                                                         var109 = Double.longBitsToDouble(Long.parseUnsignedLong("fp0qiq1njvi30", 32) ^ -8974738577246140320L);
                                                         var31 = 581778129 * -253761677
                                                            ^ 1930313165;
                                                   }

                                                   double var27;
                                                   switch (var31) {
                                                      case 2096971565:
                                                         qk.k(Double.longBitsToDouble(Long.parseUnsignedLong("81r4b9c0kqmf5", 32) ^ -4560585893382104603L));
                                                         qk.A(2.0);
                                                      case 2096971566:
                                                      default:
                                                         var27 = var109;
                                                         if (var18 == 0) {
                                                            var31 = (
                                                                  (-996384848) - (-635965823)
                                                                     ^ -1350120130
                                                               )
                                                               - (-398382787);
                                                         } else {
                                                            var31 = -271659095;
                                                            var31 = jj.as(var31, 111901088);
                                                         }
                                                   }

                                                   label281:
                                                   while (true) {
                                                      switch (var31) {
                                                         case 1556189907:
                                                            tS.m();
                                                            var31 = 795878717;
                                                            var31 = jj.I(var31, 1350311521);
                                                            break;
                                                         case 1556189908:
                                                         default:
                                                            var110 = Double.longBitsToDouble(Long.parseUnsignedLong("9bki24bktqnev", 32) ^ -1575624201906332193L);
                                                            var31 = -1739181832
                                                                  + -128540991
                                                                  - 1550202426
                                                                  - -2133217981
                                                               ^ -1295448936;
                                                            break label281;
                                                         case 1556189909:
                                                            var110 = Double.longBitsToDouble(Long.parseUnsignedLong("f9rbqh9hfgkl5", 32) ^ -3810754974901054811L)
                                                               / Math.abs(var14);
                                                            var31 = (-1739181832)
                                                                  + -128540991
                                                                  - 1550202426
                                                                  - -2133217981
                                                               ^ -1295448936;
                                                            break label281;
                                                      }
                                                   }

                                                   switch (var31) {
                                                      case 27650211:
                                                         dA.v(1000, 2);
                                                      case 27650212:
                                                      default:
                                                         double var29 = var110;
                                                         var32.add(new BlockPos(var33, var34, var35));
                                                         var31 = Math.max(-1989746972, 1319047094)
                                                            + 1095347792;

                                                         while (true) {
                                                            switch (var31) {
                                                               case -1880572414:
                                                                  var31 = Math.max(
                                                                        Math.max(
                                                                              Math.max(-651282804, 1727803264),
                                                                              132044652
                                                                           )
                                                                           ^ 2113028389,
                                                                        -1092134900
                                                                     )
                                                                     ^ -1796812631;
                                                                  break;
                                                               case -1880572413:
                                                                  var35 += var18;
                                                                  var23 += var29;
                                                                  var31 = Math.max(1710365436 ^ 734106500, -254688336)
                                                                     ^ -1042598036;
                                                                  break;
                                                               case -1880572412:
                                                                  if (var34 == var37) {
                                                                     var31 = 665903780;
                                                                     var31 = jj.av(var31, -1398201693);
                                                                  } else {
                                                                     var31 = (887272933) * -1850377479
                                                                        ^ -200456518
                                                                        ^ -1325468393;
                                                                  }
                                                                  break;
                                                               case -1880572411:
                                                                  var34 += var17;
                                                                  var21 += var27;
                                                                  var31 = 1710365436;
                                                                  var31 = jj.Q(var31, 420225460);
                                                                  break;
                                                               case -1880572410:
                                                               default:
                                                                  if (var33 == var36) {
                                                                     var31 = 614820755;
                                                                     var31 = jj.au(var31, 712599489);
                                                                  } else {
                                                                     var31 = 887272933;
                                                                     var31 = jj.at(var31, 1484648188);
                                                                  }
                                                                  break;
                                                               case -1880572409:
                                                                  if (var23
                                                                     > Double.longBitsToDouble(Long.parseUnsignedLong("bmtrc1435g21f", 32) ^ -8897023752830187473L)) {
                                                                     var31 = Math.max(
                                                                              251817235 ^ -76754920, -2189190
                                                                           )
                                                                           / 16
                                                                        + -1880435579;
                                                                  } else {
                                                                     var31 = Math.max(-1759807908, 1967628240)
                                                                           - (-556705644)
                                                                        ^ 1035379590
                                                                        ^ 606624441;
                                                                  }
                                                                  break;
                                                               case -1880572408:
                                                                  if (var19
                                                                     > Double.longBitsToDouble(Long.parseUnsignedLong("2uakr4rs3fsin", 32) ^ 1214453641205248599L)) {
                                                                     var31 = 197342412;
                                                                     var31 = jj.L(var31, 1483381248);
                                                                  } else {
                                                                     var31 = 411304683;
                                                                     var31 = jj.K(var31, -1443234531);
                                                                  }
                                                                  break;
                                                               case -1880572407:
                                                                  if (var19 <= var23) {
                                                                     var31 = Math.max(1756024728, 1252524027)
                                                                        + 658370160;
                                                                  } else {
                                                                     var31 = -893078750;
                                                                     var31 = jj.J(var31, -2034536741);
                                                                  }
                                                                  break;
                                                               case -1880572406:
                                                                  var33 += var16;
                                                                  var19 += var25;
                                                                  var31 = 1710365436;
                                                                  var31 = jj.N(var31, 559851298);
                                                                  break;
                                                               case -1880572405:
                                                                  var31 = -651282804;
                                                                  var31 = jj.M(var31, 1967927692);
                                                                  break;
                                                               case -1880572404:
                                                                  return var32;
                                                               case -1880572403:
                                                                  var31 = -651282804;
                                                                  var31 = jj.R(var31, 1094351323);
                                                                  break;
                                                               case -1880572402:
                                                                  throw null;
                                                               case -1880572401:
                                                                  if (var35 != var9) {
                                                                     var31 = 887272933;
                                                                     var31 = jj.ax(var31, 1776684498);
                                                                  } else {
                                                                     var31 = -651282804;
                                                                     var31 = jj.aw(var31, -1152932600);
                                                                  }
                                                                  break;
                                                               case -1880572400:
                                                                  if (var32.size() < var2) {
                                                                     var31 = Math.max(
                                                                           (
                                                                                 (536771627)
                                                                                    + 949636336
                                                                                    + (-83196590)
                                                                              )
                                                                              / 7,
                                                                           -174834427
                                                                        )
                                                                        - 2081031164;
                                                                  } else {
                                                                     var31 = Math.max(
                                                                           Math.max(
                                                                                 Math.max(-651282804, 1727803264),
                                                                                 132044652
                                                                              )
                                                                              ^ 2113028389,
                                                                           -1092134900
                                                                        )
                                                                        ^ -1796812631;
                                                                  }
                                                                  break;
                                                               case -1880572399:
                                                                  if (var21 <= var23) {
                                                                     var31 = (1620083237) / (12) / 11
                                                                        - (1499116472)
                                                                        + 456483573
                                                                        - (850212856);
                                                                  } else {
                                                                     var31 = 1837970794;
                                                                     var31 = jj.O(var31, 607214351);
                                                                  }
                                                                  break;
                                                               case -1880572398:
                                                                  if (var21
                                                                     > Double.longBitsToDouble(Long.parseUnsignedLong("1fteefbuhs36q", 32) ^ 2883938164028607706L)) {
                                                                     var31 = -1771124828
                                                                           * -1322306455
                                                                        - (-1355779006);
                                                                  } else {
                                                                     var31 = 2139238195;
                                                                     var31 = jj.P(var31, -1247603738);
                                                                  }
                                                                  break;
                                                               case -1880572397:
                                                                  if (var19 <= var21) {
                                                                     var31 = 1718068634;
                                                                     var31 = jj.az(var31, -607915393);
                                                                  } else {
                                                                     var31 = -893078750;
                                                                     var31 = jj.ay(var31, 1113917753);
                                                                  }
                                                                  break;
                                                               case -1880572396:
                                                                  var32.add(new BlockPos(var33, var34, var35));
                                                                  var31 = Math.max(-1989746972, 1319047094) + (1095347792);
                                                            }
                                                         }
                                                   }
                                                case -122836570:
                                                   return null;
                                             }
                                       }
                                    }
                                 }
                              }
                           }
                     }
                  }
               }
            case 788394960:
               uz.n(
                  (boolean)((int)-282361053L ^ true),
                  -0.5,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4emp1k15ahtk1", 32) ^ 5141740371904624257L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ab64scafi62bv", 32) ^ -6514284913600820865L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eu7q50pmdbi5p", 32) ^ 5836459535993522361L)
               );
            case 788394963:
               if (hE.a()) {
                  var31 = 856194242;
                  var31 = jj.T(var31, 1402598945);
               } else {
                  var31 = ((-1455150849 - 1805495272) * -1757879319 / 12 ^ -1170558019)
                     + -332425352;
               }
               break;
            case 788394961:
               long[] var3 = hE.a(var0.x, var0.y, var0.z, var1.x, var1.y, var1.z, var2);
               ArrayList var4 = new ArrayList(var3.length);
               long[] var5 = var3;
               int var6 = var5.length;
               int var7 = 0;
               var31 = -1971103679;
               var31 = jj.U(var31, 1052601166);

               while (true) {
                  switch (var31) {
                     case 203017976:
                        ed.l(Double.longBitsToDouble(Long.parseUnsignedLong("30dfa5o0cqft9", 32) ^ -8086800072571011159L));
                        mK.g(Double.longBitsToDouble(Long.parseUnsignedLong("d9s9ef36gi26h", 32) ^ 7714998733033244881L), (boolean)((int)-717810014L ^ true), 1.0);
                        return var4;
                     case 203017977:
                        return var4;
                     case 203017978:
                        long var8 = var5[var7];
                        var4.add(BlockPos.fromLong(var8));
                        var7++;
                        var31 = -1971103679;
                        var31 = jj.V(var31, -1033949140);
                        break;
                     case 203017979:
                     default:
                        if (var7 < var6) {
                           var31 = 1338339101 + (-1764562766) - (-629241643);
                        } else {
                           var31 = -1623618327 * (654605249) - 1470193584;
                        }
                  }
               }
            case 788394962:
            default:
               if (gZ.i()) {
                  var31 = 1040084643;
                  var31 = jj.S(var31, -959323961);
               } else {
                  var31 = (
                        (-1455150849 - 1805495272) * -1757879319 / (12)
                           ^ -1170558019
                     )
                     + -332425352;
               }
         }
      }
   }

   private static List<BlockPos> B(BlockPos var0, MinecraftClient var1, int var2, double var3, int var5, Set<BlockPos> var6, BlockPos var7, qE var8) {
      int var10 = 764244810 * (799224843) + (794056389);

      while (true) {
         switch (var10) {
            case -571387149:
            default:
               List var9 = C(var0, var1, var2, var3, var5, var6, var8, 2, var7, null, -1);
               if (!var9.isEmpty()) {
                  var10 = Math.max(
                        -887324327 - (-131883118) ^ -1579312509, 9018870
                     )
                     - (2073424090);
               } else {
                  var10 = -1692905031;
                  var10 = jj.kX(var10, -1572754463);
               }

               switch (var10) {
                  case -141587864:
                     return C(var0, var1, var2, var3, var5, var6, var8, 3, var7, null, 2);
                  case -141587863:
                     throw null;
                  case -141587862:
                  default:
                     return var9;
               }
            case -571387148:
               tS.l();
               wk.e(Float.intBitsToFloat(0), 1);
               var10 = Math.max(
                        Math.max(Math.max(312709694, -1043212331), -1851195989),
                        702181520
                     )
                     / (3)
                  + 731195280;
         }
      }
   }

   private static List<BlockPos> C(
      BlockPos var0, MinecraftClient var1, int var2, double var3, int var5, Set<BlockPos> var6, qE var7, int var8, BlockPos var9, Integer var10, int var11
   ) {
      int var48 = (1560529450) / (10) + 1696657139;

      while (true) {
         int var10000;
         switch (var48) {
            case 1852710077:
               return List.of();
            case 1852710078:
               if (var1.player == null) {
                  var48 = 1697179972;
                  var48 = jj.ge(var48, -2037850348);
               } else {
                  var48 = -358505851;
                  var48 = jj.gd(var48, 1041566464);
               }
               continue;
            case 1852710079:
               if (!aa(var0, var1, var9)) {
                  var48 = (-519651571 - (1345014059))
                        * -966289117
                        * -820495589
                        * 78579123
                     + -775346281;
               } else {
                  var48 = 297887585;
                  var48 = jj.gf(var48, -83515412);
               }
               continue;
            case 1852710080:
               var10000 = 0;
               var48 = 17987517;
               var48 = jj.gh(var48, -1146791449);
               break;
            case 1852710081:
               oX.s(-1, -1);
               lo.E(-4, -5);
            case 1852710083:
               if (var1.world != null) {
                  var48 = (1671953408) / 4 * 978540845 ^ 161927102;
               } else {
                  var48 = 1697179972;
                  var48 = jj.gc(var48, 843765191);
               }
               continue;
            case 1852710082:
               var10000 = 1;
               var48 = Math.max(
                     (17987517) / 6 - 2082137253, -344448730
                  )
                  + -1351043631
                  + (-420323039);
               break;
            case 1852710084:
            default:
               if (var0 != null) {
                  var48 = 1839768313;
                  var48 = jj.fZ(var48, 1305628470);
               } else {
                  var48 = 1697179972;
                  var48 = jj.fY(var48, 1820463031);
               }
               continue;
            case 1852710085:
               if (var5 <= (1)) {
                  var48 = (15229597 * (646848553) + -292282550) / 15
                     - -1815566284;
               } else {
                  var48 = -38497664;
                  var48 = jj.gg(var48, 503409234);
               }
               continue;
            case 1852710086:
               return List.of();
            case 1852710087:
               if (var1 != null) {
                  var48 = -447689862;
                  var48 = jj.gb(var48, -865970687);
               } else {
                  var48 = 1697179972;
                  var48 = jj.ga(var48, -519024553);
               }
               continue;
         }

         int var12;
         List var13;
         List var14;
         Vec3d var16;
         double var17;
         double var19;
         int[] var49;
         switch (var48) {
            case -2115815401:
               iC.c(0, 2, 3);
            case -2115815400:
            default:
               var12 = var10000;
               var13 = L(var0, var1, var9);
               if (var13.isEmpty()) {
                  var48 = 1072785534;
                  var48 = jj.gj(var48, 1167275780);
               } else {
                  var48 = 1933746285;
                  var48 = jj.gi(var48, -351040926);
               }

               switch (var48) {
                  case 1638773346:
                     var14 = G(var13, var1);
                     var49 = H(var0.getY(), var3, var10, var14, (boolean)(0));
                     var49 = I(var0, var49);
                     var16 = var1.player.getEyePos();
                     var17 = var3 * var3;
                     var19 = (var3 + Double.longBitsToDouble(Long.parseUnsignedLong("2ppqapc5u8hvi", 32) ^ 1375650447123302386L)) * (var3 + 1.0);
                     if (var12 != 0) {
                        var48 = 1494269035;
                        var48 = jj.gl(var48, 806542490);
                     } else {
                        var48 = -2084613045;
                        var48 = jj.gk(var48, 122313277);
                     }
                     break;
                  case 1638773347:
                  default:
                     return List.of();
                  case 1638773348:
                     gn.l(-1);
                     return gQ.l();
               }
         }

         label501:
         while (true) {
            switch (var48) {
               case -302407011:
               default:
                  var158 = null;
                  var48 = Math.max(229236238, -2134172878) * (864489621) + (414336615);
                  break label501;
               case -302407010:
                  ur.d(1, 10);
                  var48 = 73937181 + (-1407810218) - (-693045897);
                  break;
               case -302407009:
                  var158 = new ArrayList();
                  var48 = 229236238;
                  var48 = jj.gm(var48, -276040909);
                  break label501;
            }
         }

         switch (var48) {
            case -1915526003:
            default:
               ArrayList var21 = var158;
               BlockPos var22 = null;
               double var23 = Double.longBitsToDouble(Long.parseUnsignedLong("3p83u76qkmord", 32) ^ 4850238012358171794L);
               int[] var25 = var49;
               int var26 = var25.length;
               int var27 = 0;
               var48 = 1422212548 / 14 - -2067582657;

               label497:
               while (true) {
                  List var159;
                  switch (var48) {
                     case -2125798037:
                        if (var22 == null) {
                           var48 = -1842652422;
                           var48 = jj.fN(var48, -862441374);
                        } else {
                           var48 = (759813808) * (684760315) + 1898914672 - (1159527572);
                        }
                        continue;
                     case -2125798036:
                        var159 = List.of(var22);
                        var48 = 151587747;
                        var48 = jj.fO(var48, -1127168976);
                        break;
                     case -2125798035:
                        int var28 = var25[var27];
                        int var29 = -var8;
                        var48 = -1673369776;
                        var48 = jj.go(var48, -945551753);

                        label493:
                        while (true) {
                           switch (var48) {
                              case 1636156778:
                              default:
                                 if (var29 <= var8) {
                                    var48 = Math.max(
                                          1808461391 + -1596339891,
                                          -49830310
                                       )
                                       + (1424035280);
                                 } else {
                                    var48 = Math.max(
                                             Math.max(-423901209 / (13), -1168702696),
                                             1073149383
                                          )
                                          / 5
                                       - (-1421526903);
                                 }
                                 continue;
                              case 1636156779:
                                 var27++;
                                 var48 = 1422212548;
                                 var48 = jj.fK(var48, 45031444);
                                 continue label497;
                              case 1636156780:
                                 int var30 = -var8;
                                 var48 = -726671234 + -209520593 - (797171348);

                                 label487:
                                 while (true) {
                                    BlockPos var31;
                                    switch (var48) {
                                       case -1733363177:
                                          var48 = 827989408;
                                          var48 = jj.gu(var48, -1549684945);
                                          continue;
                                       case -1733363176:
                                          var30++;
                                          var48 = -726671234 + -209520593 - 797171348;
                                          continue;
                                       case -1733363175:
                                       default:
                                          if (var30 <= var8) {
                                             var48 = -1325812345;
                                             var48 = jj.gp(var48, 1304455222);
                                          } else {
                                             var48 = (999252492)
                                                + (-34546342)
                                                + (30383030)
                                                - -1566514948;
                                          }
                                          continue;
                                       case -1733363174:
                                          throw null;
                                       case -1733363173:
                                          if (Math.abs(var30) <= var11) {
                                             var48 = (
                                                      Math.max(-1554313166, 1884065392)
                                                         ^ 365130061
                                                   )
                                                   / (8)
                                                   * -950559869
                                                ^ 1428761131;
                                          } else {
                                             var48 = 355746212;
                                             var48 = jj.gq(var48, -1837349438);
                                          }
                                          continue;
                                       case -1733363172:
                                          if (var30 == 0) {
                                             var48 = 804435210;
                                             var48 = jj.gs(var48, 1587758382);
                                          } else {
                                             var48 = (-1669700177 - 1695540206) / 4
                                                - (-1610598240)
                                                - (-718574162);
                                          }
                                          continue;
                                       case -1733363171:
                                          if (var28 == 0) {
                                             var48 = Math.max(
                                                   ((-1661213387) - (-155084617)) / 5,
                                                   56417886
                                                )
                                                - -1966235904
                                                - -538950329;
                                          } else {
                                             var48 = -1669700177;
                                             var48 = jj.gt(var48, 1355085974);
                                          }
                                          continue;
                                       case -1733363170:
                                          var48 = 827989408;
                                          var48 = jj.gr(var48, 1060918114);
                                          continue;
                                       case -1733363169:
                                          if (Math.abs(var29) <= var11) {
                                             var48 = (1842102211 + 206605089 + (-1991805137) ^ 425965571)
                                                + 2124873739;
                                          } else {
                                             var48 = -255898536
                                                - -13107300
                                                - (677169272)
                                                + (-813402659);
                                          }
                                          continue;
                                       case -1733363168:
                                          var29++;
                                          var48 = Math.max((-1673369776) - (1178996448), 1964267166)
                                             ^ -1320219576
                                             ^ -1512136772;
                                          continue label493;
                                       case -1733363167:
                                          if (var29 == 0) {
                                             var48 = -1733181204
                                                   * 2094228187
                                                   / (13)
                                                   / (14)
                                                   / 5
                                                ^ 1733391641;
                                          } else {
                                             var48 = (-1669700177 - 1695540206) / (4)
                                                - -1610598240
                                                - -718574162;
                                          }
                                          continue;
                                       case -1733363166:
                                          var31 = var0.add(var29, var28, var30);
                                          if (var6 != null) {
                                             var48 = -330447023;
                                             var48 = jj.gv(var48, -949045859);
                                          } else {
                                             var48 = Math.max(-754035999, 2028268945)
                                                - (-1593816955);
                                          }
                                    }

                                    while (true) {
                                       switch (var48) {
                                          case -672881396:
                                             if (ad(var31, var0, var1)) {
                                                var48 = Math.max((-1342161074) + 90610176, -615844198) - 57037193;
                                             } else {
                                                var48 = Math.max(
                                                      -267178239 / (14) ^ -1634330789,
                                                      -285289252
                                                   )
                                                   + (2006567219);
                                             }
                                             break;
                                          case -672881395:
                                             Vec3d var32 = Vec3d.ofCenter(var31);
                                             double var33 = var16.squaredDistanceTo(var32);
                                             if (var12 != 0) {
                                                var48 = 317170126;
                                                var48 = jj.gA(var48, -48668496);
                                             } else {
                                                var48 = -1008120688;
                                                var48 = jj.gz(var48, -618811195);
                                             }

                                             while (true) {
                                                Vec3d var160;
                                                switch (var48) {
                                                   case -871575713:
                                                      if (!ag(var31, var1, var7)) {
                                                         var48 = (437246910 - (-2139292688))
                                                               / (12)
                                                            + -1959689069
                                                            - -1231315674;
                                                      } else {
                                                         var48 = -752078735;
                                                         var48 = jj.fj(var48, -1002583824);
                                                      }
                                                      continue;
                                                   case -871575712:
                                                      var48 = 827989408;
                                                      var48 = jj.fi(var48, -331438207);
                                                      continue label487;
                                                   case -871575711:
                                                   default:
                                                      if (var33 >= var23) {
                                                         var48 = -721714265;
                                                         var48 = jj.gC(var48, 1357120904);
                                                      } else {
                                                         var48 = -1008120688;
                                                         var48 = jj.gB(var48, 1914556406);
                                                      }
                                                      continue;
                                                   case -871575709:
                                                      var48 = 827989408;
                                                      var48 = jj.gD(var48, -1252270606);
                                                      continue label487;
                                                   case -871575708:
                                                      if (var2 >= (1)) {
                                                         var48 = -637926343
                                                            - 1877180564
                                                            + -1141851005
                                                            + -1509585091;
                                                      } else {
                                                         var48 = -21618179;
                                                         var48 = jj.gE(var48, -584706200);
                                                      }
                                                      continue;
                                                   case -871575707:
                                                      if (!M(var13, var31, var32)) {
                                                         var48 = -1421765609;
                                                         var48 = jj.fg(var48, 398255797);
                                                      } else {
                                                         var48 = -21618179;
                                                         var48 = jj.ff(var48, -1814099312);
                                                      }
                                                      continue;
                                                   case -871575706:
                                                      if (!K(
                                                         var32.add(
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("71tj809uk8bgc", 32) ^ 8139807736419593740L),
                                                            1.12,
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("1qmilu6k1gl0q", 32) ^ 2115097471399515162L)
                                                         ),
                                                         var14,
                                                         var19
                                                      )) {
                                                         var48 = -2092991115;
                                                         var48 = jj.fh(var48, -1638785898);
                                                      } else {
                                                         var48 = Math.max(
                                                               (-1583428844) * (-1989313017)
                                                                  ^ 403025628,
                                                               689153847
                                                            )
                                                            + -1560729560;
                                                      }
                                                      continue;
                                                   case -871575705:
                                                      var160 = ae(var31, var1);
                                                      var48 = 1452705394;
                                                      var48 = jj.fn(var48, -37831774);
                                                      break;
                                                   case -871575704:
                                                      pc.d(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("8n99894om67uv", 32) ^ 3770964557818961887L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("elubruqoq1dc3", 32) ^ -6134610817936476797L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("8ff6jjv1ovf24", 32) ^ -4054132881406051260L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("1ir7ivt5h6p7s", 32) ^ -6441006188756507396L)
                                                      );
                                                      ul.b(1);
                                                   case -871575710:
                                                      var48 = (827989408) / 4
                                                         + -1940360528;
                                                      continue label487;
                                                   case -871575703:
                                                      var48 = 827989408;
                                                      var48 = jj.fk(var48, -2082409834);
                                                      continue label487;
                                                   case -871575702:
                                                      var160 = var7.b(var31, var1);
                                                      var48 = (
                                                               (1452705394) * -1537325833 * 2060552257
                                                                  - (-381698845)
                                                            )
                                                            * -971178653
                                                         + (1177408964);
                                                      break;
                                                   case -871575701:
                                                      if (var7 == null) {
                                                         var48 = -751092381;
                                                         var48 = jj.fm(var48, 234013918);
                                                      } else {
                                                         var48 = -175554909;
                                                         var48 = jj.fl(var48, -1819041233);
                                                      }
                                                      continue;
                                                }

                                                boolean var36;
                                                switch (var48) {
                                                   case 1050252980:
                                                      rO.g(
                                                         Float.intBitsToFloat(0),
                                                         Float.intBitsToFloat(0)
                                                      );
                                                   case 1050252981:
                                                   default:
                                                      Vec3d var35 = var160;
                                                      if (!K(var35, var14, var17)) {
                                                         var48 = 126545668
                                                               * (-1945776899)
                                                            + 1049147549;
                                                      } else {
                                                         var48 = -1376793784;
                                                         var48 = jj.fo(var48, -1397634970);
                                                      }

                                                      switch (var48) {
                                                         case 1147281295:
                                                            lo.d(2);
                                                         case 1147281297:
                                                         default:
                                                            var48 = 827989408;
                                                            var48 = jj.fp(var48, 845477182);
                                                            continue label487;
                                                         case 1147281296:
                                                            var36 = ac(var31, 0, var1, var7);
                                                            if (!var36) {
                                                               var48 = -1811014689;
                                                               var48 = jj.fq(var48, 1708088087);
                                                            } else {
                                                               var48 = (320796375)
                                                                     * -12295363
                                                                     / (11)
                                                                  + -1546183245;
                                                            }
                                                      }
                                                }

                                                while (true) {
                                                   switch (var48) {
                                                      case -1445603588:
                                                      default:
                                                         if (ac(var31, -1, var1, var7)) {
                                                            var48 = 1266763790
                                                               - (-1582599919);
                                                         } else {
                                                            var48 = (320796375)
                                                                  * -12295363
                                                                  / 11
                                                               + -1546183245;
                                                         }
                                                         continue;
                                                      case -1445603587:
                                                         var10000 = 1;
                                                         var48 = Math.max(-842064006, 1101717587)
                                                            - (-1320890690);
                                                         break;
                                                      case -1445603586:
                                                         var10000 = 0;
                                                         var48 = Math.max(-842064006, 1101717587)
                                                            - -1320890690;
                                                         break;
                                                      case -1445603585:
                                                         df.g(
                                                            (boolean)((int)-1417437434L ^ true),
                                                            (boolean)(1),
                                                            true,
                                                            1
                                                         );
                                                         return null;
                                                   }

                                                   int var37;
                                                   switch (var48) {
                                                      case -1872359018:
                                                         iO.p(
                                                            (boolean)(0),
                                                            Long.parseUnsignedLong("n0678am8fklt", 32) ^ -828881420612522686L,
                                                            Long.parseUnsignedLong("fps7n1kv5efgq", 32) ^ -220404745488613869L
                                                         );
                                                         vK.a();
                                                      case -1872359019:
                                                      default:
                                                         var37 = var10000;
                                                         if (!var36) {
                                                            var48 = -303387553 ^ 47007058 ^ -345667244;
                                                         } else {
                                                            var48 = (-1855757073)
                                                               - (881731156)
                                                               - 1486020165;
                                                         }
                                                   }

                                                   while (true) {
                                                      switch (var48) {
                                                         case 71458902:
                                                            double var38 = Double.longBitsToDouble(Long.parseUnsignedLong("78aluad6nidp5", 32) ^ 8370712122412840741L);
                                                            BlockPos var40 = var31.down(2);
                                                            if (var1.world.isPosLoaded(var40)) {
                                                               var48 = -2053941186;
                                                               var48 = jj.fs(var48, -675045873);
                                                            } else {
                                                               var48 = -1970779335;
                                                               var48 = jj.fr(var48, 206488195);
                                                            }

                                                            while (true) {
                                                               double var162;
                                                               switch (var48) {
                                                                  case 376665438:
                                                                     var38 = Double.longBitsToDouble(Long.parseUnsignedLong("3sgki0kbhom19", 32) ^ 117817090825279529L);
                                                                     var48 = -1970779335;
                                                                     var48 = jj.fu(var48, 1978609321);
                                                                     continue;
                                                                  case 376665439:
                                                                  default:
                                                                     if (var1.world.getBlockState(var40).isReplaceable()) {
                                                                        var48 = (
                                                                                 (-496136417 - (939838821))
                                                                                       / (3)
                                                                                    ^ -1253440064
                                                                              )
                                                                              / 12
                                                                           + (256154178);
                                                                     } else {
                                                                        var48 = -1970779335;
                                                                        var48 = jj.ft(var48, -2020633375);
                                                                     }
                                                                     continue;
                                                                  case 376665440:
                                                                     throw null;
                                                                  case 376665441:
                                                                     if (Math.abs(var30) > 1) {
                                                                        var48 = ((-1402877121) - 1719000118)
                                                                                 * (-1475859963)
                                                                              + (-391967573)
                                                                              - 320322411
                                                                           ^ 1591018249;
                                                                     } else {
                                                                        var48 = -861691426;
                                                                        var48 = jj.fv(var48, 134422006);
                                                                     }
                                                                     continue;
                                                                  case 376665442:
                                                                     if (Math.abs(var29) <= 1) {
                                                                        var48 = Math.max(-1557396248 * 2043114063, 1420909595)
                                                                              - -295481636
                                                                              - (-264851404)
                                                                           ^ -1728994839;
                                                                     } else {
                                                                        var48 = (-1402877121 - 1719000118)
                                                                                 * (-1475859963)
                                                                              + (-391967573)
                                                                              - (320322411)
                                                                           ^ 1591018249;
                                                                     }
                                                                     continue;
                                                                  case 376665443:
                                                                     var162 = Double.longBitsToDouble(Long.parseUnsignedLong("6unbtunoc5t14", 32) ^ 8024708606303859748L);
                                                                     var48 = -528722276;
                                                                     var48 = jj.fx(var48, 248299265);
                                                                     break;
                                                                  case 376665444:
                                                                     var162 = Double.longBitsToDouble(
                                                                        Long.parseUnsignedLong("dmhh7qh4eb6d6", 32) ^ -1964088594777400922L
                                                                     );
                                                                     var48 = -528722276;
                                                                     var48 = jj.fw(var48, 1625453082);
                                                               }

                                                               while (true) {
                                                                  switch (var48) {
                                                                     case -759353936:
                                                                     default:
                                                                        double var41 = var162;
                                                                        if (var36) {
                                                                           var48 = -1903197364
                                                                              - 1945074290;
                                                                        } else {
                                                                           var48 = 1398601754;
                                                                           var48 = jj.fy(var48, -1884284523);
                                                                        }

                                                                        double var163;
                                                                        switch (var48) {
                                                                           case 446695641:
                                                                              ed.a();
                                                                           case 446695640:
                                                                              var163 = Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("6d3uosk19b6u1", 32) ^ 6442356270079253441L
                                                                              );
                                                                              var48 = 1846818642;
                                                                              var48 = jj.fA(var48, 624528501);
                                                                              break;
                                                                           case 446695642:
                                                                           default:
                                                                              var163 = Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("1ohfmo9b4q6af", 32) ^ 2037305720986999119L
                                                                              );
                                                                              var48 = 1846818642;
                                                                              var48 = jj.fz(var48, 179869329);
                                                                        }

                                                                        while (true) {
                                                                           switch (var48) {
                                                                              case 1537463038:
                                                                              default:
                                                                                 double var43 = var163;
                                                                                 if (var2 >= 1) {
                                                                                    var48 = Math.max(
                                                                                             -977573358 - (621553739),
                                                                                             -1148045933
                                                                                          )
                                                                                          * -1724536353
                                                                                       - (-1480400043);
                                                                                 } else {
                                                                                    var48 = -1308692728;
                                                                                    var48 = jj.fB(var48, 1905433362);
                                                                                 }

                                                                                 label441:
                                                                                 while (true) {
                                                                                    switch (var48) {
                                                                                       case 879153845:
                                                                                          var10000 = 1;
                                                                                          var48 = -1912691115;
                                                                                          var48 = jj.fE(var48, 2000625409);
                                                                                          break label441;
                                                                                       case 879153846:
                                                                                          var10000 = 0;
                                                                                          var48 = (
                                                                                                   -1912691115
                                                                                                      + (-1069471837)
                                                                                                )
                                                                                                / 13
                                                                                                * (1953795911)
                                                                                             + 273341526;
                                                                                          break label441;
                                                                                       case 879153847:
                                                                                          break label487;
                                                                                       case 879153848:
                                                                                       default:
                                                                                          if (!N(var13, var32)) {
                                                                                             var48 = -184426634;
                                                                                             var48 = jj.fD(var48, 782835618);
                                                                                          } else {
                                                                                             var48 = -1308692728;
                                                                                             var48 = jj.fC(var48, 74541117);
                                                                                          }
                                                                                    }
                                                                                 }

                                                                                 int var45;
                                                                                 double var46;
                                                                                 switch (var48) {
                                                                                    case -763056182:
                                                                                       kF.j(
                                                                                          -16366,
                                                                                          (boolean)(0),
                                                                                          (boolean)(1),
                                                                                          Float.intBitsToFloat(1092616192),
                                                                                          Float.intBitsToFloat(1120403456),
                                                                                          0,
                                                                                          2,
                                                                                          -4,
                                                                                          1,
                                                                                          -1,
                                                                                          100
                                                                                       );
                                                                                       eM.g(2.0);
                                                                                    case -763056183:
                                                                                    default:
                                                                                       var45 = var10000;
                                                                                       var46 = var33 + var38 + var41 + var43;
                                                                                       if (var12 != 0) {
                                                                                          var48 = -1398468631;
                                                                                          var48 = jj.fG(var48, 350682431);
                                                                                       } else {
                                                                                          var48 = 1037118904;
                                                                                          var48 = jj.fF(var48, -299906256);
                                                                                       }
                                                                                 }

                                                                                 while (true) {
                                                                                    switch (var48) {
                                                                                       case 1436643180:
                                                                                          if (!E(var0, var31, var1, var2, var17, var9)) {
                                                                                             var48 = (
                                                                                                   (
                                                                                                            -2067984950
                                                                                                               - -1285072139
                                                                                                         )
                                                                                                         / (4)
                                                                                                      ^ 80658950
                                                                                                      ^ 1072477845
                                                                                                )
                                                                                                - 2044045489;
                                                                                          } else {
                                                                                             var48 = -1951124562
                                                                                                - 907199549;
                                                                                          }
                                                                                          break;
                                                                                       case 1436643181:
                                                                                       default:
                                                                                          if (var46 >= var23) {
                                                                                             var48 = 1935494108;
                                                                                             var48 = jj.fI(var48, -804843795);
                                                                                          } else {
                                                                                             var48 = 1037118904;
                                                                                             var48 = jj.fH(var48, -167408068);
                                                                                          }
                                                                                          break;
                                                                                       case 1436643182:
                                                                                          var48 = 827989408
                                                                                                / (4)
                                                                                             + -1940360528;
                                                                                          continue label487;
                                                                                       case 1436643183:
                                                                                          if (var2 >= (1)) {
                                                                                             var48 = Math.max(
                                                                                                   870622834, -1159798118
                                                                                                )
                                                                                                ^ 1715849502;
                                                                                          } else {
                                                                                             var48 = -1951124562
                                                                                                - (907199549);
                                                                                          }
                                                                                          break;
                                                                                       case 1436643184:
                                                                                          var23 = var46;
                                                                                          var22 = var31.toImmutable();
                                                                                          var48 = (827989408)
                                                                                                / 4
                                                                                             + -1940360528;
                                                                                          continue label487;
                                                                                       case 1436643185:
                                                                                          if (var12 != 0) {
                                                                                             var48 = -2100955760;
                                                                                             var48 = jj.fJ(var48, 1794689726);
                                                                                          } else {
                                                                                             var48 = (
                                                                                                      Math.max(
                                                                                                            -1902179692,
                                                                                                            -422286891
                                                                                                         )
                                                                                                         + (-1768806415)
                                                                                                   )
                                                                                                   / 4
                                                                                                   * (-601373807)
                                                                                                - -576862322;
                                                                                          }
                                                                                          break;
                                                                                       case 1436643186:
                                                                                          throw null;
                                                                                       case 1436643187:
                                                                                          var21.add(new ry(var31.toImmutable(), var46, (boolean)var45));
                                                                                          var48 = (827989408)
                                                                                                / (4)
                                                                                             + (-1940360528);
                                                                                          continue label487;
                                                                                       case 1436643188:
                                                                                          var48 = (827989408)
                                                                                                / (4)
                                                                                             + -1940360528;
                                                                                          continue label487;
                                                                                    }
                                                                                 }
                                                                              case 1537463039:
                                                                                 BaseDiggerBridge.blocksHeldMining();
                                                                                 var48 = -844297102;
                                                                                 var48 = jj.fP(var48, -1305328512);
                                                                           }
                                                                        }
                                                                     case -759353935:
                                                                        cU.b(true, (boolean)((int)1819738681L ^ true));
                                                                        ct.y(
                                                                           -15582,
                                                                           -1,
                                                                           2
                                                                        );
                                                                        var48 = 310811222;
                                                                        var48 = jj.fe(var48, 1566056976);
                                                                  }
                                                               }
                                                            }
                                                         case 71458903:
                                                            var48 = 827989408 / 4 + -1940360528;
                                                            continue label487;
                                                         case 71458904:
                                                            break label487;
                                                         case 71458905:
                                                         default:
                                                            if (var37 == 0) {
                                                               var48 = Math.max(
                                                                     1675637207 ^ 332559260,
                                                                     1773528917
                                                                  )
                                                                  - 2055188604
                                                                  - (-244305544);
                                                            } else {
                                                               var48 = (-1855757073)
                                                                  - 881731156
                                                                  - 1486020165;
                                                            }
                                                      }
                                                   }
                                                }
                                             }
                                          case -672881394:
                                          default:
                                             if (var6.contains(var31)) {
                                                var48 = -419052231 / (7) - 1146650176
                                                   ^ 1691222658
                                                   ^ -278754127
                                                   ^ -463593337;
                                             } else {
                                                var48 = -754035999;
                                                var48 = jj.gw(var48, -893147216);
                                             }
                                             break;
                                          case -672881393:
                                             break label487;
                                          case -672881392:
                                             var48 = 827989408;
                                             var48 = jj.gx(var48, 1731294662);
                                             continue label487;
                                          case -672881391:
                                             var48 = 827989408;
                                             var48 = jj.gy(var48, -820118745);
                                             continue label487;
                                       }
                                    }
                                 }
                              case 1636156781:
                           }

                           ey.c(0, -2983, -0.5F);
                           jE.o(1000, 11, 0, 10, 0);
                           return hW.m(
                              2,
                              -1,
                              2,
                              14,
                              -1
                           );
                        }
                     case -2125798034:
                        if (var12 != 0) {
                           var48 = 239944639;
                           var48 = jj.fM(var48, -1444481244);
                        } else {
                           var48 = 596687584;
                           var48 = jj.fL(var48, -1712115615);
                        }
                        continue;
                     case -2125798033:
                        var21.sort((var0x, var1x) -> Double.compare(var0x.b(), var1x.b()));
                        int var50 = 0;
                        var48 = 372734847;
                        var48 = jj.fS(var48, 1242734742);

                        while (true) {
                           switch (var48) {
                              case 982818473:
                                 var21.add(var26, (ry)var21.remove(var50));
                                 var48 = 1221513655;
                                 var48 = jj.fW(var48, -798740916);
                                 break;
                              case 982818474:
                                 int var51 = Math.min(var5, var21.size());
                                 ArrayList var52 = new ArrayList(var51);
                                 var27 = 0;
                                 var48 = 1051719614;
                                 var48 = jj.fX(var48, 1811607042);

                                 while (true) {
                                    switch (var48) {
                                       case 547848030:
                                          var52.add(((ry)var21.get(var27)).a());
                                          var27++;
                                          var48 = 1051719614 / (15)
                                                + -1786683727
                                                - -1003103146
                                                + (-671477475)
                                             ^ -1915482200;
                                          break;
                                       case 547848031:
                                          return Collections.unmodifiableList(var52);
                                       case 547848032:
                                       default:
                                          if (var27 < var51) {
                                             var48 = Math.max(259530496, 1450425839) * -96114705
                                                   - (744061536)
                                                ^ -1842577505;
                                          } else {
                                             var48 = Math.max(
                                                   11927625 / (3), 519145019
                                                )
                                                + 28703012;
                                          }
                                          break;
                                       case 547848033:
                                          kx.q(
                                             9,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4mhp3tdm9s34u", 32) ^ 817161351437618334L),
                                             1,
                                             -8,
                                             1
                                          );
                                          return Collections.unmodifiableList(var52);
                                    }
                                 }
                              case 982818475:
                                 var48 = Math.max(
                                       Math.max(-78144932 + -33246098, 1185572796) - -1853419290,
                                       -303528294
                                    )
                                    ^ -679733195;
                                 break;
                              case 982818476:
                                 if (!((ry)var21.get(var50)).c()) {
                                    var48 = 1239066752;
                                    var48 = jj.fU(var48, 439773660);
                                 } else {
                                    var48 = ((-866050873) - 917184766 - (1446704455)) * -244066761
                                       - (-1901038784);
                                 }
                                 break;
                              case 982818477:
                                 pc.j(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6vcns0reb9ucp", 32) ^ 5783461977899989401L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8a4ifg7abqk6g", 32) ^ -4246244079618404144L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8hpk3v3chvl59", 32) ^ -3981318440754359127L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d64eapf7r66k3", 32) ^ -7849269698818270589L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("61ov8tvqn53uf", 32) ^ -6845496791267110961L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3k1sukte2lim1", 32) ^ -8797888905401939263L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c30pdivj7f81r", 32) ^ -9114391090437840837L),
                                    1.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("e0ie8p0q08q7q", 32) ^ -6891131092615272198L)
                                 );
                                 return hW.m(9, 3, 0, 0, 2);
                              case 982818478:
                                 var26 = Math.min(8, Math.max(1, var5)) - 1;
                                 if (var50 > var26) {
                                    var48 = (1697016247 + (-2107750309) ^ 687226773)
                                       + 1629443561
                                       - (-167951161);
                                 } else {
                                    var48 = 1221513655;
                                    var48 = jj.fV(var48, 821149811);
                                 }
                                 break;
                              case 982818479:
                                 var50++;
                                 var48 = (372734847) * (2028190069) - (869869358)
                                    ^ 801803885;
                                 break;
                              case 982818480:
                              default:
                                 if (var50 < var21.size()) {
                                    var48 = -1859935351;
                                    var48 = jj.fT(var48, 438335772);
                                 } else {
                                    var48 = (1221513655) * (1241861201) + (-867242045);
                                 }
                           }
                        }
                     case -2125798032:
                        if (var21.isEmpty()) {
                           var48 = 2076437803;
                           var48 = jj.fR(var48, 1250514113);
                        } else {
                           var48 = 431855768;
                           var48 = jj.fQ(var48, 1996021299);
                        }
                        continue;
                     case -2125798031:
                        var159 = List.of();
                        var48 = (151587747 - -436711846 ^ 814422244 ^ -1961312433)
                              / (15)
                           - -1289365207;
                        break;
                     case -2125798030:
                        qa.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("95jdm0fijdeuk", 32) ^ 3259961833132833748L),
                           1,
                           (boolean)((int)154948687L ^ true)
                        );
                        ed.m(Double.longBitsToDouble(Long.parseUnsignedLong("44sj26gdd2gja", 32) ^ -179473059213655446L), 10.0, false, false);
                        var48 = 2107816503;
                        var48 = jj.fd(var48, -266938332);
                        continue;
                     case -2125798029:
                     default:
                        if (var27 < var26) {
                           var48 = -595736552;
                           var48 = jj.gn(var48, 381636285);
                        } else {
                           var48 = ((1975552522) + (-1388100403) ^ -525721503) * -1575917843
                              + -1580834064;
                        }
                        continue;
                     case -2125798028:
                        return List.of();
                  }

                  switch (var48) {
                     case 1173615982:
                        fg.x(10);
                        return null;
                     case 1173615983:
                     default:
                        return var159;
                  }
               }
            case -1915526002:
               throw null;
         }
      }
   }

   public static boolean D(BlockPos var0, BlockPos var1, MinecraftClient var2, int var3, double var4) {
      return E(var0, var1, var2, var3, var4, null);
   }

   public static boolean E(BlockPos var0, BlockPos var1, MinecraftClient var2, int var3, double var4, BlockPos var6) {
      int var17 = -305039646;
      var17 = jj.cP(var17, -1852329105);
      switch (var17) {
         case 1730123486:
         default:
            label152: {
               Vec3d var7 = null;
               if (var6 == null) {
                  var17 = 1606558598;
                  var17 = jj.cw(var17, -236429415);
               } else {
                  var17 = -1191522317;
                  var17 = jj.cv(var17, -2035553855);
               }

               Direction var10000;
               switch (var17) {
                  case 1823784160:
                     break label152;
                  case 1823784161:
                  default:
                     var10000 = null;
                     var17 = 1176260024;
                     var17 = jj.cx(var17, -1741691002);
                     break;
                  case 1823784162:
                     var10000 = ab(var0);
                     var17 = 1176260024 / (8) - -143649023;
               }

               switch (var17) {
                  case 290681526:
                  default:
                     Direction var8 = var10000;
                     Direction[] var9 = Direction.values();
                     int var10 = var9.length;
                     int var11 = 0;
                     var17 = Math.max(
                              -771226215 * 2053911199,
                              1548971611
                           )
                           + (-1117641369)
                        ^ -589839770;

                     label142:
                     while (true) {
                        Direction var12;
                        BlockPos var13;
                        switch (var17) {
                           case -983412318:
                              var12 = var9[var11];
                              var13 = var0.offset(var12);
                              if (!uD.c(var0, var8, var6, var13)) {
                                 var17 = (-2014751911 * (-1746355845) ^ 713680834)
                                    + -1500586624
                                    - (-1868880364)
                                    + (1391707871);
                              } else {
                                 var17 = 1176604217;
                                 var17 = jj.cy(var17, 1844294029);
                              }
                              break;
                           case -983412317:
                              return (boolean)(0);
                           case -983412316:
                           default:
                              if (var11 < var10) {
                                 var17 = (
                                          -1494268910 / 4 / 5
                                             ^ -1307044347
                                       )
                                       / 11
                                    ^ -1009644642;
                              } else {
                                 var17 = (-1959288720) + -835997983 ^ -1677648142;
                              }
                              continue;
                           case -983412315:
                              sY.f(Long.parseUnsignedLong("8uk62osb2kkm3", 32) ^ -8119775967822851391L);
                              var17 = -2118734135;
                              var17 = jj.cu(var17, -1652784937);
                              continue;
                        }

                        label140:
                        while (true) {
                           BlockState var14;
                           switch (var17) {
                              case 1147091271:
                                 if (!var2.world.isPosLoaded(var13)) {
                                    var17 = 610085638;
                                    var17 = jj.cB(var17, 503573079);
                                 } else {
                                    var17 = -1466734007;
                                    var17 = jj.cA(var17, -1609158989);
                                 }
                                 continue;
                              case 1147091272:
                                 ln.l(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d8dlal470tta3", 32) ^ -1457289786345720509L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f1povm0b42a7k", 32) ^ 5694555094981355764L)
                                 );
                                 var17 = (1402120847) + 470684528 - (932452849)
                                    ^ 348532658;
                                 continue;
                              case 1147091273:
                                 var11++;
                                 var17 = -121895880;
                                 var17 = jj.cO(var17, -528643528);
                                 continue label142;
                              case 1147091274:
                                 var17 = 1502212248;
                                 var17 = jj.cC(var17, 1048470436);
                                 continue;
                              case 1147091275:
                                 var14 = var2.world.getBlockState(var13);
                                 if (var14.isAir()) {
                                    var17 = (724237141) / (7) ^ -177260211;
                                 } else {
                                    var17 = 1044990115;
                                    var17 = jj.cD(var17, -1038499844);
                                 }
                                 break;
                              case 1147091276:
                              default:
                                 var17 = 1502212248;
                                 var17 = jj.cz(var17, 105973017);
                                 continue;
                           }

                           while (true) {
                              switch (var17) {
                                 case -213545097:
                                    if (var7 == null) {
                                       var17 = -2058034412;
                                       var17 = jj.cG(var17, -629642514);
                                    } else {
                                       var17 = (1236312283 + -1141572527)
                                             * (414524927)
                                             * -1220311289
                                          ^ 1117501620;
                                    }
                                    break;
                                 case -213545096:
                                    boolean var15 = U(var7, var13, var12.getOpposite(), var2);
                                    if (var15) {
                                       var17 = -2063002516;
                                       var17 = jj.cJ(var17, -87211755);
                                    } else {
                                       var17 = 184342690;
                                       var17 = jj.cI(var17, 145059991);
                                    }

                                    while (true) {
                                       switch (var17) {
                                          case 528973744:
                                          default:
                                             if (var3 <= 1) {
                                                var17 = -927169289;
                                                var17 = jj.cK(var17, 194914640);
                                             } else {
                                                var17 = (Math.max(569262985, 1276091528) ^ 939609575)
                                                   - 1418154430;
                                             }
                                             break;
                                          case 528973745:
                                             if (!S(var7, var13, var12, var2, var4)) {
                                                var17 = (1502212248 - 1290192948 ^ 2036438398)
                                                   + (-1935840309)
                                                   - (-1107234916);
                                                continue label140;
                                             }

                                             var17 = -1722648567;
                                             var17 = jj.cL(var17, -1135377654);
                                             break;
                                          case 528973746:
                                             return (boolean)(1);
                                          case 528973747:
                                             Vec3d var16 = F(var1, var7, var13, var12.getOpposite(), var2);
                                             if (var16 != null) {
                                                var17 = (Math.max(1841682817, 2028372481) ^ 2088655965)
                                                   + -1717194529
                                                   - (-1633768212);

                                                while (true) {
                                                   switch (var17) {
                                                      case -6299057:
                                                      default:
                                                         if (!S(var16, var13, var12, var2, var4)) {
                                                            var17 = (
                                                                  (1502212248) - (1290192948)
                                                                     ^ 2036438398
                                                               )
                                                               + (-1935840309)
                                                               - -1107234916;
                                                            continue label140;
                                                         }

                                                         var17 = -601655265
                                                            + (595356210);
                                                         break;
                                                      case -6299056:
                                                         throw null;
                                                      case -6299055:
                                                         return (boolean)(1);
                                                   }
                                                }
                                             }

                                             var17 = (1502212248 - 1290192948 ^ 2036438398)
                                                + -1935840309
                                                - -1107234916;
                                             continue label140;
                                          case 528973748:
                                             if (!Q(var1, var13, var12.getOpposite())) {
                                                var17 = 1142462048;
                                                var17 = jj.cM(var17, -1186533995);
                                             } else {
                                                var17 = Math.max(
                                                      1240176213
                                                         - (-2070747790)
                                                         - (-2059335188),
                                                      -261040594
                                                   )
                                                   + -546318148;
                                             }
                                             break;
                                          case 528973749:
                                             if (!kq.a(var2, var13)) {
                                                var17 = Math.max(780377686, -1567129621)
                                                      / (12)
                                                      / 14
                                                   - (-524328641);
                                             } else {
                                                var17 = (
                                                      Math.max(569262985, 1276091528) ^ 939609575
                                                   )
                                                   - 1418154430;
                                             }
                                             break;
                                          case 528973750:
                                             pq.m(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("a9qgv55satkkf", 32) ^ -1951713225532845425L),
                                                (boolean)(1),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("96sbcaj4lsolo", 32) ^ -7822351966354382152L)
                                             );
                                             vS.v(14);
                                             var17 = Math.max(483569393 * -531632187, 2035608571)
                                                + (-331588495);
                                             break;
                                          case 528973751:
                                             return (boolean)(1);
                                          case 528973752:
                                             var17 = 1502212248;
                                             var17 = jj.cN(var17, 660339420);
                                             continue label140;
                                       }
                                    }
                                 case -213545095:
                                    return (boolean)(1);
                                 case -213545094:
                                    var7 = ae(var1, var2);
                                    var17 = 1236312283;
                                    var17 = jj.cH(var17, -396169054);
                                    break;
                                 case -213545093:
                                    var17 = ((1502212248) - 1290192948 ^ 2036438398)
                                       + -1935840309
                                       - -1107234916;
                                    continue label140;
                                 case -213545092:
                                    if (var3 <= 0) {
                                       var17 = 722787958 * -1418977439
                                          + -1393258033
                                          - -1915361302
                                          - (-1317425374);
                                    } else {
                                       var17 = -1158106874 * -1605778061 + 1520331717;
                                    }
                                    break;
                                 case -213545091:
                                 default:
                                    var17 = 1502212248;
                                    var17 = jj.cE(var17, -1430230318);
                                    continue label140;
                                 case -213545090:
                                    if (var14.isReplaceable()) {
                                       var17 = (-83380900 * -731698271 ^ -1790132718)
                                             * (-1598611091)
                                          ^ 334560973;
                                    } else {
                                       var17 = -1438317891;
                                       var17 = jj.cF(var17, 1328066136);
                                    }
                                    break;
                                 case -213545089:
                                    throw null;
                              }
                           }
                        }
                     }
                  case 290681527:
                     hE.a();
                     do.g(2);
                     return (boolean)(1);
               }
            }
         case 1730123487:
      }

      gp.c(0, 3);
      return (boolean)(1);
   }

   private static Vec3d F(BlockPos var0, Vec3d var1, BlockPos var2, Direction var3, MinecraftClient var4) {
      int var7 = Math.max(1248624487, 238148009) - 917813379 - 84446072
         ^ -2034587364;

      while (true) {
         switch (var7) {
            case -2011852179:
               return null;
            case -2011852178:
               ow.w(
                  2,
                  Long.parseUnsignedLong("4tr72vs4a9f8t", 32) ^ 5687170014451645817L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("d9l9hp1jqpbip", 32) ^ 7725135472626544217L)
               );
               return null;
            case -2011852177:
               Vec3d var5 = kq.d(var4, var0);
               bP var6 = kq.t(var4, var2.offset(var3), var5, var2, var4.player.getBlockInteractionRange(), null);
               if (var6 == null) {
                  var7 = Math.max(-1692529941 / (8), -1730315152)
                     ^ 1837745170;
               } else {
                  var7 = -906434508;
                  var7 = jj.cb(var7, -8309774);
               }

               Vec3d var10000;
               switch (var7) {
                  case -1628830389:
                     bX.f(10, (boolean)(0));
                     sk.u(
                        (boolean)(0),
                        (boolean)(0),
                        Float.intBitsToFloat(-1065353216),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7vg7d461eql6i", 32) ^ 4593932348104201426L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("455kkgr1gqs4p", 32) ^ -182795428342959975L)
                     );
                     return null;
                  case -1628830388:
                  default:
                     var10000 = null;
                     var7 = -780009159;
                     var7 = jj.cc(var7, 440684766);
                     break;
                  case -1628830387:
                     var10000 = var6.d()
                        .add(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3ceoaddabrrl0", 32) ^ 3907728557773549216L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1srfs43l8bm3a", 32) ^ 2419584901339515270L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("227kmo4r4chpv", 32) ^ 2386510609136371519L)
                        );
                     var7 = Math.max(
                           (-780009159) / 5 + 178334247, 102659862
                        )
                        + (-675333616);
               }

               switch (var7) {
                  case -572673754:
                  default:
                     return var10000;
                  case -572673753:
                     return hP.a(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1065353216));
               }
            case -2011852176:
         }

         if (!var2.equals(kq.b(var4, var2.offset(var3), null))) {
            var7 = -1714095877;
            var7 = jj.ca(var7, -1613494228);
         } else {
            var7 = 1295020771;
            var7 = jj.bZ(var7, -1645634692);
         }
      }
   }

   private static List<Box> G(List<wf> var0, MinecraftClient var1) {
      int var8 = Math.max(
            (316229454 - -641264577) / (7), 2081098918
         )
         + -482754157;
      switch (var8) {
         case 1598344761:
         default:
            ArrayList var2 = new ArrayList();
            Iterator var3 = var0.iterator();
            var8 = 1000268542;
            var8 = jj.dC(var8, 2031642475);

            label37:
            while (true) {
               BlockPos var5;
               Iterator var6;
               switch (var8) {
                  case 1255869100:
                  default:
                     if (var3.hasNext()) {
                        var8 = -1852281214 - 1186816983;
                     } else {
                        var8 = -467504922;
                        var8 = jj.dD(var8, -1510571393);
                     }
                     continue;
                  case 1255869101:
                     return var2;
                  case 1255869102:
                     cG.g();
                  case 1255869099:
                     wf var4 = (wf)var3.next();
                     var5 = var4.a();
                     var6 = var1.world.getBlockState(var5).getOutlineShape(var1.world, var5).getBoundingBoxes().iterator();
                     var8 = -1966803128;
                     var8 = jj.dE(var8, -938801306);
               }

               while (true) {
                  switch (var8) {
                     case -906108431:
                        Box var7 = (Box)var6.next();
                        var2.add(var7.offset(var5));
                        var8 = -1966803128;
                        var8 = jj.dF(var8, 425927025);
                        break;
                     case -906108430:
                        var8 = 1000268542;
                        var8 = jj.dG(var8, -2125933740);
                        continue label37;
                     case -906108429:
                     default:
                        if (var6.hasNext()) {
                           var8 = Math.max(-1186480490, 1454160561) - (32005685)
                              ^ -1657160307;
                        } else {
                           var8 = (-1617086439) + -133109101 ^ 1582547806;
                        }
                        break;
                     case -906108428:
                        iQ.m(
                           (boolean)((int)-786844099L ^ true),
                           0,
                           (boolean)(0),
                           0,
                           -1
                        );
                        x.e(100, (boolean)(0), 0);
                        return hW.m(
                           4,
                           0,
                           100,
                           2,
                           -4
                        );
                  }
               }
            }
         case 1598344762:
            return null;
      }
   }

   public static int[] H(int var0, double var1, Integer var3, List<Box> var4, boolean var5) {
      int var18 = -494875104;
      var18 = jj.du(var18, -1043517810);

      while (true) {
         switch (var18) {
            case -351863762:
               return new int[0];
            case -351863761:
            default:
               if (gZ.i()) {
                  var18 = (Math.max(-959122613, 1358301200) + 885882110)
                        / (13)
                        * -1253130359
                     - 1584861301;
               } else {
                  var18 = -2020466545;
                  var18 = jj.cS(var18, 1010267046);
               }
               break;
            case -351863760:
               if (var4.isEmpty()) {
                  var18 = 2012147472;
                  var18 = jj.de(var18, -16898);
               } else {
                  var18 = -1443941502;
                  var18 = jj.dd(var18, 1586190338);
               }
               break;
            case -351863759:
               if (Double.isFinite(var1)) {
                  var18 = -855015040;
                  var18 = jj.db(var18, 319239957);
               } else {
                  var18 = (2012147472) / (8) ^ -436526644;
               }
               break;
            case -351863758:
               double var19 = Double.longBitsToDouble(Long.parseUnsignedLong("24f2htvdt1ssb", 32) ^ 6758867231403209611L);
               double var20 = Double.longBitsToDouble(Long.parseUnsignedLong("5iun47du3t92b", 32) ^ -6446088972488760245L);
               Iterator var10 = var4.iterator();
               var18 = (559955857) + (-915751665) ^ -655217889;

               while (true) {
                  int[] var67;
                  switch (var18) {
                     case 842586046:
                        if (var3.intValue() >= var19 - Double.longBitsToDouble(Long.parseUnsignedLong("8ra76uvklss2q", 32) ^ -5489271096322367726L)) {
                           var18 = 639973109;
                           var18 = jj.dk(var18, -62283333);
                        } else {
                           var18 = -1983765031;
                           var18 = jj.dj(var18, 1098080328);
                        }
                        continue;
                     case 842586047:
                     default:
                        if (var10.hasNext()) {
                           var18 = -1467706200;
                           var18 = jj.dg(var18, -216706811);
                        } else {
                           var18 = 1964080332;
                           var18 = jj.df(var18, 791103314);
                        }
                        continue;
                     case 842586048:
                        Box var22 = (Box)var10.next();
                        var19 = Math.min(var19, var22.minY - var1 - 1.62);
                        var20 = Math.max(var20, var22.maxY + var1 - Double.longBitsToDouble(Long.parseUnsignedLong("2gth3cvp6tbd0", 32) ^ 1697796461503642700L));
                        var18 = 559955857 + -915751665 ^ -655217889;
                        continue;
                     case 842586049:
                        var67 = new int[1];
                        var67[0] = var3 - var0;
                        var18 = 593700687;
                        var18 = jj.dl(var18, -1513324177);
                        break;
                     case 842586050:
                        tj.g(11, 0);
                        return new int[0];
                     case 842586051:
                        if (var3.intValue() <= var20 + Double.longBitsToDouble(Long.parseUnsignedLong("cck5iuob43pf0", 32) ^ -564527733061891416L)) {
                           var18 = ((1473427166) - 1100609670) * -1996056163
                              ^ 715621433;
                        } else {
                           var18 = Math.max(
                                 Math.max(Math.max(-1983765031, -2082434817), -1119308708)
                                    ^ 1474215281,
                                 -273422568
                              )
                              - (-1116008620);
                        }
                        continue;
                     case 842586052:
                        var67 = new int[0];
                        var18 = 593700687;
                        var18 = jj.dm(var18, -1196466265);
                        break;
                     case 842586053:
                        int var21 = (int)Math.ceil(var19 - Double.longBitsToDouble(Long.parseUnsignedLong("39lbdcdds5il6", 32) ^ 770039196482954734L)) - var0;
                        int var11 = (int)Math.floor(var20 + Double.longBitsToDouble(Long.parseUnsignedLong("91lfaraffq4ev", 32) ^ -5859397348106322281L)) - var0;
                        ArrayList var12 = new ArrayList();
                        if (var5) {
                           var18 = 528266895;
                           var18 = jj.do(var18, 998734551);
                        } else {
                           var18 = 719466122;
                           var18 = jj.dn(var18, 249161510);
                        }
                        switch (switch (var18) {
                           case 224249598 -> throw null;
                           default -> {
                              var67 = new int[4];
                              var67[0] = -2;
                              var67[1] = -1;
                              var67[2] = 0;
                              var67[3] = 1;
                              yield Math.max(1305237485 ^ 699215949, -963016257)
                                 ^ -509945440;
                           }
                           case 224249600 -> {
                              var67 = new int[4];
                              var67[0] = 0;
                              var67[1] = -1;
                              var67[2] = -2;
                              var67[3] = 1;
                              yield Math.max(1305237485 ^ 699215949, -963016257)
                                 ^ -509945440;
                           }
                        }) {
                           case -2047099392:
                           default:
                              int[] var13 = var67;
                              int[] var14 = var13;
                              int var15 = var14.length;
                              int var16 = 0;
                              var18 = -106399461;
                              var18 = jj.dp(var18, -1789252485);

                              label199:
                              while (true) {
                                 label195: {
                                    int var17;
                                    switch (var18) {
                                       case 289919153:
                                       default:
                                          if (var16 < var15) {
                                             var18 = Math.max(
                                                   Math.max(1407032499, 685728715) / (13)
                                                      ^ 602409625,
                                                   -73445410
                                                )
                                                - 341030904;
                                          } else {
                                             var18 = (
                                                   Math.max(
                                                         Math.max(-161685600, -392913880), 1034608841
                                                      )
                                                      ^ -175799171
                                                )
                                                - -980482682
                                                + 245854597;
                                          }
                                          continue;
                                       case 289919154:
                                          break label195;
                                       case 289919155:
                                          ArrayList var23 = new ArrayList();
                                          var15 = var21;
                                          var18 = Math.max(384081264, -704143418)
                                             - (-1464079687)
                                             + 1538241792;

                                          while (true) {
                                             switch (var18) {
                                                case -908564557:
                                                   if (!var12.contains(var15)) {
                                                      var18 = (
                                                            (-2061624649) * (-905161483)
                                                               ^ 354904133
                                                               ^ 835027571
                                                         )
                                                         + 1241251;
                                                   } else {
                                                      var18 = (Math.max(1667160849, -1116378322) - (1624983043))
                                                            * (1939044669)
                                                         - (-1275949145)
                                                         - 772614907;
                                                   }
                                                   break;
                                                case -908564556:
                                                   var15++;
                                                   var18 = 384081264;
                                                   var18 = jj.dt(var18, 367505048);
                                                   break;
                                                case -908564555:
                                                   var23.sort((var0x, var1x) -> {
                                                      int var2 = Integer.compare(Math.abs(var0x), Math.abs(var1x));
                                                      return var2 != 0 ? var2 : Integer.compare(var1x, var0x);
                                                   });
                                                   var12.addAll(var23);
                                                   return var12.stream().mapToInt(Integer::intValue).toArray();
                                                case -908564554:
                                                   dz.t(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("dn6r9smefnnfv", 32) ^ -7226190642190492161L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("4j5e24guh4vlu", 32) ^ 699678778025213630L),
                                                      0
                                                   );
                                                   var18 = -1049577708;
                                                   var18 = jj.cR(var18, 67320356);
                                                   break;
                                                case -908564553:
                                                default:
                                                   if (var15 <= var11) {
                                                      var18 = Math.max(
                                                            Math.max(242132736, 1312297204),
                                                            707157261
                                                         )
                                                         + 2074105535;
                                                   } else {
                                                      var18 = Math.max(
                                                            -219306636 + -361795723,
                                                            333523546
                                                         )
                                                         + -881236235
                                                         + (-360851866);
                                                   }
                                                   break;
                                                case -908564552:
                                                   var23.add(var15);
                                                   var18 = 1667160849;
                                                   var18 = jj.ds(var18, -2004197828);
                                             }
                                          }
                                       case 289919156:
                                          var17 = var14[var16];
                                          if (var17 >= var21) {
                                             var18 = Math.max(
                                                      -149586663 - 1912668308,
                                                      1115771016
                                                   )
                                                   / (6)
                                                + 1603746814;
                                          } else {
                                             var18 = 856828791;
                                             var18 = jj.dq(var18, -1535762202);
                                          }
                                    }

                                    label194:
                                    while (true) {
                                       switch (var18) {
                                          case 1789708650:
                                          default:
                                             if (var17 <= var11) {
                                                var18 = 590747605;
                                                var18 = jj.dr(var18, -1854563482);
                                             } else {
                                                var18 = (856828791) * (-1977567405) / 13
                                                   - -1747331268;
                                             }
                                             break;
                                          case 1789708651:
                                             var12.add(var17);
                                             var18 = 856828791 * -1977567405 / (13)
                                                - (-1747331268);
                                             break;
                                          case 1789708652:
                                             break label194;
                                          case 1789708653:
                                             var16++;
                                             var18 = Math.max(-106399461, -981199774)
                                                - (956363571)
                                                + 1352682185;
                                             continue label199;
                                       }
                                    }
                                 }

                                 oh.a();
                                 pc.m(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ped54vr3cje7", 32) ^ 5520750309279157703L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1mpvb8e411acr", 32) ^ -6586537254727931493L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bn3t68esduflv", 32) ^ -311972939377459521L)
                                 );
                                 return cw.g(
                                    1,
                                    100,
                                    1,
                                    10,
                                    4,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("lneob2q37da7", 32) ^ 5402587103499629895L),
                                    1
                                 );
                              }
                           case -2047099391:
                              return gT.j(
                                 10,
                                 0,
                                 -1,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3m63uv3326lcn", 32) ^ 8880112172208969111L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5ull3f1nulbah", 32) ^ 2268868049956941137L)
                              );
                        }
                     case 842586054:
                        if (var3 != null) {
                           var18 = 1148561451;
                           var18 = jj.di(var18, -1117172411);
                        } else {
                           var18 = -862573705;
                           var18 = jj.dh(var18, 1847946564);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var18) {
                        case 1247723895:
                           iu.a();
                           dt.k(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1073741824));
                           var18 = 256817485;
                           var18 = jj.cQ(var18, -1256977650);
                           break;
                        case 1247723896:
                        default:
                           return var67;
                     }
                  }
               }
            case -351863757:
               throw null;
            case -351863756:
               double[] var6 = new double[var4.size()];
               double[] var7 = new double[var4.size()];
               int var8 = 0;
               var18 = 1502669058;
               var18 = jj.cU(var18, 1808929252);

               while (true) {
                  switch (var18) {
                     case 867202314:
                        return new int[0];
                     case 867202315:
                     default:
                        if (var8 < var4.size()) {
                           var18 = -1820305424;
                           var18 = jj.cV(var18, 1011331700);
                        } else {
                           var18 = (1660451338) - (1253830646) + 460581625;
                        }
                        break;
                     case 867202316:
                        var6[var8] = ((Box)var4.get(var8)).minY;
                        var7[var8] = ((Box)var4.get(var8)).maxY;
                        var8++;
                        var18 = 1353063001
                           - 633626636
                           - -147765950;
                        break;
                     case 867202317:
                        if (var3 != null) {
                           var18 = -2143843280;
                           var18 = jj.cX(var18, 1485191479);
                        } else {
                           var18 = 1340616057;
                           var18 = jj.cW(var18, 338504760);
                        }

                        int var10002;
                        switch (var18) {
                           case 94982585:
                              var10002 = 0;
                              var18 = -1679636560 + (-1834372487);
                              break;
                           case 94982586:
                           default:
                              var10002 = 1;
                              var18 = -277065391;
                              var18 = jj.cY(var18, -495044626);
                              break;
                           case 94982587:
                              throw null;
                        }

                        while (true) {
                           int var10003;
                           switch (var18) {
                              case 780958246:
                                 var10003 = var3;
                                 var18 = 568469204;
                                 var18 = jj.da(var18, -228262455);
                                 break;
                              case 780958247:
                                 rQ.a();
                                 return new int[0];
                              case 780958248:
                                 var10003 = 0;
                                 var18 = (568469204 / 3 - -1861249930)
                                       * 857118587
                                    - (-1313604645);
                                 break;
                              case 780958249:
                              default:
                                 if (var3 == null) {
                                    var18 = 669765376;
                                    var18 = jj.cZ(var18, 902820085);
                                 } else {
                                    var18 = (Math.max(1232075305, -1317346134) ^ -1035252969)
                                       - (1762862400)
                                       + (-463087684)
                                       + 672470636;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var18) {
                                 case 1867355925:
                                 default:
                                    return hE.c(var0, var1, (boolean)var10002, var10003, var6, var7, var5);
                                 case 1867355926:
                                    sC.B();
                                    var18 = -845598423
                                          / 10
                                          * (-1346040361)
                                          / (15)
                                       + 507538728
                                       + (1707971402);
                              }
                           }
                        }
                  }
               }
            case -351863755:
               if (hE.a()) {
                  var18 = 1235887687;
                  var18 = jj.cT(var18, -1713436163);
               } else {
                  var18 = Math.max(-2020466545, 2082960723) / 6
                     ^ -4734455;
               }
               break;
            case -351863754:
               if (!(var1 <= Double.longBitsToDouble(Long.parseUnsignedLong("2dcj5798aidvu", 32) ^ 2788402420431534078L))) {
                  var18 = -1302529697;
                  var18 = jj.dc(var18, 269440881);
               } else {
                  var18 = (2012147472) / (8) ^ -436526644;
               }
         }
      }
   }

   private static int[] I(BlockPos var0, int[] var1) {
      int var2 = -238831272;
      var2 = jj.gO(var2, 1264941914);

      while (true) {
         int[] var10000;
         switch (var2) {
            case 1399391450:
               return uJ.s(
                  0,
                  3,
                  256,
                  -5,
                  0,
                  -1,
                  (boolean)(0)
               );
            case 1399391451:
               var10000 = J(var1, 1);
               var2 = Math.max(
                     Math.max(-521535007, -560252657) * -1750967373 ^ -440506665,
                     1675323910
                  )
                  + (-1290247832);
               break;
            case 1399391452:
            default:
               if (FluidWork.poursFromAbove(qY.l(var0))) {
                  var2 = ((1273885870) - 213106268) * 2068758655
                     - 1391436448
                     - 1396820787;
               } else {
                  var2 = 161497355;
                  var2 = jj.gM(var2, -348207070);
               }
               continue;
            case 1399391453:
               var10000 = var1;
               var2 = -521535007;
               var2 = jj.gN(var2, -545828506);
         }

         switch (var2) {
            case 385076078:
            default:
               return var10000;
            case 385076079:
               throw null;
         }
      }
   }

   public static int[] J(int[] var0, int var1) {
      return Arrays.stream(var0).filter(var1x -> (boolean)(var1x >= var1 ? (int)-104363945L ^ true : (int)500584277L ^ true)).toArray();
   }

   public static boolean K(Vec3d var0, List<Box> var1, double var2) {
      int var12 = Math.max(666275945, 1997961425) * 946610427
         - 871952197
         + -570809827;

      while (true) {
         switch (var12) {
            case -330315842:
               if (var2 <= Double.longBitsToDouble(Long.parseUnsignedLong("9sd27v4q5khuq", 32) ^ -7046928381277222950L)) {
                  var12 = -914930001;
                  var12 = jj.dM(var12, 1834129841);
               } else {
                  var12 = Math.max(((-1313384787) + 2018641107 - 1184863560) * -1921797091, -2053311352)
                     - (422775955);
               }
               break;
            case -330315841:
               cF.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dbv7nosk909fk", 32) ^ -3027272414748727820L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4m009ijjr0n51", 32) ^ 802777168725695649L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3jrmmfmfou42i", 32) ^ 436522048937726034L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3gaut2difrldu", 32) ^ 4047571765490996670L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a7tg67gno5b1u", 32) ^ -6632106545691579330L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9eldk048uidoh", 32) ^ -6289923387864565999L),
                  7,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3did9uupa6hgt", 32) ^ 8566877797507876381L)
               );
               ph.values();
            case -330315837:
            default:
               if (gZ.i()) {
                  var12 = 886334781;
                  var12 = jj.dI(var12, 2090065690);
               } else {
                  var12 = 918803367;
                  var12 = jj.dH(var12, 2052362530);
               }
               break;
            case -330315840:
               if (hE.a()) {
                  var12 = -390165301 * (-1430861135) ^ -1050263142;
               } else {
                  var12 = (918803367 - -2099213764)
                        / (5)
                        / 16
                     + (-314353961);
               }
               break;
            case -330315839:
               double[] var13 = new double[var1.size() * 6];
               int var14 = 0;
               Iterator var20 = var1.iterator();
               var12 = -2025659361;
               var12 = jj.dJ(var12, 663624190);

               while (true) {
                  switch (var12) {
                     case 413370284:
                        throw null;
                     case 413370285:
                     default:
                        if (var20.hasNext()) {
                           var12 = -1924011312;
                           var12 = jj.dK(var12, -2082736360);
                        } else {
                           var12 = ((1906680371) * -473282435 - (-926140646))
                                 * 728325929
                              + -1644689190;
                        }
                        break;
                     case 413370286:
                        Box var7 = (Box)var20.next();
                        var13[var14++] = var7.minX;
                        var13[var14++] = var7.minY;
                        var13[var14++] = var7.minZ;
                        var13[var14++] = var7.maxX;
                        var13[var14++] = var7.maxY;
                        var13[var14++] = var7.maxZ;
                        var12 = -2025659361;
                        var12 = jj.dL(var12, -835607996);
                        break;
                     case 413370287:
                        return hE.b(var0.x, var0.y, var0.z, var13, var2);
                  }
               }
            case -330315838:
               if (Double.isFinite(var2)) {
                  var12 = -103292324 / (8)
                     - (317404302);
               } else {
                  var12 = (-914930001 * 1337887843 ^ 399364396) / (5)
                     ^ 181235116
                     ^ 261516943;
               }
               break;
            case -330315836:
               return (boolean)(0);
            case -330315835:
               Iterator var4 = var1.iterator();
               var12 = (1086346350 - -1073667537 - (986403092))
                     / (2)
                     / 4
                  - (1681540453);

               while (true) {
                  switch (var12) {
                     case -1534839105:
                        Box var5 = (Box)var4.next();
                        double var6 = Math.max(var5.minX - var0.x, Math.max(0.0, var0.x - var5.maxX));
                        double var8 = Math.max(
                           var5.minY - var0.y, Math.max(Double.longBitsToDouble(Long.parseUnsignedLong("lv2qu9otdj6j", 32) ^ 791607631848852691L), var0.y - var5.maxY)
                        );
                        double var10 = Math.max(
                           var5.minZ - var0.z, Math.max(Double.longBitsToDouble(Long.parseUnsignedLong("f2bnavponiqqm", 32) ^ -1067657683093853354L), var0.z - var5.maxZ)
                        );
                        if (var6 * var6 + var8 * var8 + var10 * var10
                           <= var2 + Double.longBitsToDouble(Long.parseUnsignedLong("2fq92r7ottp0s", 32) ^ 1843086239358667604L)) {
                           var12 = 1001609474;
                           var12 = jj.dO(var12, -1242112487);
                        } else {
                           var12 = -658807890;
                           var12 = jj.dN(var12, 558277237);
                        }

                        switch (var12) {
                           case 1672718542:
                              var12 = 1086346350;
                              var12 = jj.dP(var12, -310021091);
                              continue;
                           case 1672718543:
                              x.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4appkp8efl3nn", 32) ^ -389784800070037769L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5bn3lp2svhc4j", 32) ^ 7650619371969622163L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("e0bebf4u2rm98", 32) ^ 6907901125017327912L)
                              );
                           case 1672718541:
                           default:
                              return (boolean)((int)1551398461L ^ true);
                        }
                     case -1534839104:
                     default:
                        if (var4.hasNext()) {
                           var12 = Math.max((-1501474651) + (436484039), 1449565454)
                                 * (199501899)
                              + -781057115;
                        } else {
                           var12 = -334740837
                                 * -187507627
                                 / (3)
                              - 1940055142;
                        }
                        break;
                     case -1534839103:
                        return (boolean)(0);
                     case -1534839102:
                        throw null;
                  }
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static List<wf> L(BlockPos var0, MinecraftClient var1, BlockPos var2) {
      int var15 = (478347827) / 15 - (-1251653900) - (-1100572759);
      switch (var15) {
         case -1910850782:
         default:
            label111: {
               ArrayList var3 = new ArrayList(6);
               if (var2 == null) {
                  var15 = 1330263358;
                  var15 = jj.gQ(var15, -979912163);
               } else {
                  var15 = -1646550416;
                  var15 = jj.gP(var15, -1818602466);
               }

               Direction var10000;
               switch (var15) {
                  case 514528262:
                  default:
                     var10000 = null;
                     var15 = ((181988372) - (550543927)) / 8
                        ^ 829691738
                        ^ 89094990;
                     break;
                  case 514528263:
                     var10000 = ab(var0);
                     var15 = 181988372;
                     var15 = jj.gR(var15, -1789027888);
                     break;
                  case 514528264:
                     break label111;
               }

               while (true) {
                  switch (var15) {
                     case -914725592:
                     default:
                        Direction var4 = var10000;
                        Direction[] var5 = Direction.values();
                        int var6 = var5.length;
                        int var7 = 0;
                        var15 = 1708941090;
                        var15 = jj.gS(var15, -330666091);

                        label96:
                        while (true) {
                           Direction var8;
                           BlockPos var9;
                           switch (var15) {
                              case -229741596:
                              default:
                                 if (var7 < var6) {
                                    var15 = 25003409;
                                    var15 = jj.gU(var15, 28660261);
                                 } else {
                                    var15 = -206408014;
                                    var15 = jj.gT(var15, -470483290);
                                 }
                                 continue;
                              case -229741595:
                                 var8 = var5[var7];
                                 var9 = var0.offset(var8);
                                 if (!uD.c(var0, var4, var2, var9)) {
                                    var15 = 304782486;
                                    var15 = jj.gV(var15, 846963597);
                                 } else {
                                    var15 = (
                                          Math.max(-2077534729 * 1393398229, 590554575)
                                             ^ -408009338
                                       )
                                       + -986141790;
                                 }
                                 break;
                              case -229741594:
                                 return var3;
                              case -229741593:
                                 ci.t(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1h223gfk5tnc0", 32) ^ -6379274638351999616L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("31qo63id1gv42", 32) ^ 8136603871689079938L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("chfg0dbpmm9l", 32) ^ 4158493728091887925L),
                                    Float.intBitsToFloat(0),
                                    Float.intBitsToFloat(-1082130432),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9mu83o5ejbicp", 32) ^ 6583985309266332057L)
                                 );
                                 ua.l(Float.intBitsToFloat(1065353216));
                                 var15 = (Math.max(524073917, -1922679758) ^ 972579301)
                                    - (1696325287);
                                 continue;
                           }

                           label94:
                           while (true) {
                              BlockState var10;
                              switch (var15) {
                                 case -1982460951:
                                    var7++;
                                    var15 = 1708941090;
                                    var15 = jj.hl(var15, 1311776813);
                                    continue label96;
                                 case -1982460949:
                                    if (!var1.world.isPosLoaded(var9)) {
                                       var15 = ((-210810572) * -383196711 - -161589234)
                                             * 125465467
                                          ^ 1246571535;
                                    } else {
                                       var15 = -228114825;
                                       var15 = jj.gX(var15, -359865291);
                                    }
                                    continue;
                                 case -1982460948:
                                 default:
                                    var15 = -1116943277;
                                    var15 = jj.gW(var15, 107603409);
                                    continue;
                                 case -1982460947:
                                    var15 = -1116943277;
                                    var15 = jj.gY(var15, 1184966649);
                                    continue;
                                 case -1982460946:
                                    gC.p(
                                       10,
                                       (boolean)(0),
                                       64,
                                       3
                                    );
                                 case -1982460950:
                                    var10 = var1.world.getBlockState(var9);
                                    if (var10.isAir()) {
                                       var15 = Math.max(
                                             ((-1116943277) - (-317909605)) / 11, -1284957369
                                          )
                                          - (1909821527);
                                       continue;
                                    }

                                    var15 = 178376959;
                                    var15 = jj.gZ(var15, 1323682333);
                              }

                              while (true) {
                                 switch (var15) {
                                    case 1776014279:
                                       var15 = -1116943277;
                                       var15 = jj.hb(var15, 271802824);
                                       continue label94;
                                    case 1776014280:
                                    default:
                                       if (var10.isReplaceable()) {
                                          var15 = 378208046;
                                          var15 = jj.ha(var15, -1363574906);
                                       } else {
                                          var15 = (
                                                Math.max(1272847932, 1431198956)
                                                      - 691990023
                                                      - (125229477)
                                                   ^ -436468777
                                             )
                                             - 1468580557;
                                       }
                                       break;
                                    case 1776014281:
                                       throw null;
                                    case 1776014282:
                                       Direction var11 = var8.getOpposite();
                                       Box var12 = P(var9, var10, var1);

                                       double var46;
                                       switch (switch (<unrepresentable>.b[var11.ordinal()]) {
                                          case 1 -> {
                                             var15 = -1294040215;
                                             yield jj.hc(var15, -1942076767);
                                          }
                                          case 2 -> {
                                             var15 = 1004168283;
                                             yield jj.hd(var15, 574020090);
                                          }
                                          case 3 -> 17484469 / 3 + -2049069475;
                                          case 4 -> {
                                             var15 = -1005630346;
                                             yield jj.he(var15, 983611873);
                                          }
                                          case 5 -> {
                                             var15 = -545779126;
                                             yield jj.hf(var15, -70066335);
                                          }
                                          case 6 -> {
                                             var15 = -2071714816;
                                             yield jj.hg(var15, -1559618038);
                                          }
                                          default -> {
                                             var15 = 2076454674;
                                             yield jj.hh(var15, 390338981);
                                          }
                                       }) {
                                          case -2043241321:
                                          default:
                                             throw new MatchException(null, null);
                                          case -2043241320:
                                             var46 = var12.minZ;
                                             var15 = -2017186353 * -617675547 + (454813002);
                                             break;
                                          case -2043241319:
                                             var46 = var12.maxZ;
                                             var15 = -2017186353 * -617675547 + 454813002;
                                             break;
                                          case -2043241318:
                                             var46 = var12.minY;
                                             var15 = -2017186353;
                                             var15 = jj.hj(var15, 1751407400);
                                             break;
                                          case -2043241317:
                                             var46 = var12.maxY;
                                             var15 = -2017186353;
                                             var15 = jj.hi(var15, 258355364);
                                             break;
                                          case -2043241316:
                                             var46 = var12.maxX;
                                             var15 = -2017186353 * -617675547 + (454813002);
                                             break;
                                          case -2043241315:
                                             throw null;
                                          case -2043241314:
                                             var46 = var12.minX;
                                             var15 = -2017186353 * -617675547 + (454813002);
                                       }

                                       switch (var15) {
                                          case 475077492:
                                             sZ.A();
                                          case 475077493:
                                          default:
                                             double var13 = var46;
                                             var3.add(new wf(var9.toImmutable(), var11, var13));
                                             var15 = -1116943277;
                                             var15 = jj.hk(var15, 1668177656);
                                             continue label94;
                                       }
                                 }
                              }
                           }
                        }
                     case -914725591:
                        InvUtils.swap(5, (boolean)(0));
                        Keybind.none();
                        var15 = (-1883289496) * -1119183991 * -1009229583
                           ^ -1607976273;
                  }
               }
            }
         case -1910850781:
      }

      BaseDiggerBridge.blocksHeldMining();
      J.n(-1, 1, 13628, -1);
      return gQ.k();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean M(List<wf> var0, BlockPos var1, Vec3d var2) {
      int var14 = 2006423685;
      var14 = jj.en(var14, 1391966611);
      switch (var14) {
         case -1121957662:
            oY.a();
            uJ.d(
               10,
               8,
               2,
               -1,
               7,
               0
            );
         case -1121957663:
         default:
            double var3 = var2.x;
            double var5 = var2.y + Double.longBitsToDouble(Long.parseUnsignedLong("1qps9rguijr55", 32) ^ 2492287578784513353L);
            double var7 = var2.z;
            double var9 = Double.longBitsToDouble(Long.parseUnsignedLong("ednca9t1b4mvd", 32) ^ -2754025193051645760L);
            Iterator var11 = var0.iterator();
            var14 = -2117152836;
            var14 = jj.dR(var14, 1136589036);

            label119:
            while (true) {
               wf var12;
               label109:
               switch (var14) {
                  case -801094566:
                     var12 = (wf)var11.next();
                     switch (<unrepresentable>.b[var12.b().ordinal()]) {
                        case 1:
                           var14 = 897025822;
                           var14 = jj.dS(var14, 1560129121);
                           break label109;
                        case 2:
                           var14 = (746027145 + -1270072311) * (329877777)
                              - -105764525
                              - 691663747;
                           break label109;
                        case 3:
                           var14 = -1352360858;
                           var14 = jj.dT(var14, -1829862718);
                           break label109;
                        case 4:
                           var14 = ((1198771318) * -1388584585 + (783650701))
                                 * -784824293
                              - 1055207437;
                           break label109;
                        case 5:
                           var14 = Math.max(
                                 Math.max((-638699125) - -2008720767, -708423285), 1261958930
                              )
                              ^ -1044390441;
                           break label109;
                        case 6:
                           var14 = -1254496380;
                           var14 = jj.dU(var14, -1698502211);
                           break label109;
                        default:
                           var14 = -386697736;
                           var14 = jj.dV(var14, 1570520584);
                           break label109;
                     }
                  case -801094565:
                     return (boolean)(0);
                  case -801094564:
                     break label119;
                  case -801094563:
                  default:
                     if (var11.hasNext()) {
                        var14 = (1783316353) / (4) - 1246923654;
                     } else {
                        var14 = 8205220 - -1610567589 ^ -1338194158;
                     }
                     continue;
               }

               int var10000;
               label116:
               while (true) {
                  switch (var14) {
                     case -1877540148:
                        var10000 = 0;
                        var14 = 835738674;
                        var14 = jj.ec(var14, 498720833);
                        break label116;
                     case -1877540147:
                        var10000 = 0;
                        var14 = 835738674 / 12 - (955242185) + 740793464;
                        break label116;
                     case -1877540146:
                        var10000 = 1;
                        var14 = 835738674;
                        var14 = jj.ee(var14, -2112710743);
                        break label116;
                     case -1877540145:
                        var10000 = 0;
                        var14 = (835738674) / 12
                           - 955242185
                           + (740793464);
                        break label116;
                     case -1877540144:
                        if (var7 <= var12.c() + var9) {
                           var14 = (1364674954) + (1334778736) ^ 821126708;
                        } else {
                           var14 = 973210982;
                           var14 = jj.ed(var14, -335125298);
                        }
                        break;
                     case -1877540143:
                        var10000 = 1;
                        var14 = 835738674 / 12
                           - (955242185)
                           + (740793464);
                        break label116;
                     case -1877540142:
                        if (var5 - Double.longBitsToDouble(Long.parseUnsignedLong("fm1ktvnpcltc4", 32) ^ -4254039083979180668L) <= var12.c() + var9) {
                           var14 = -1214823388;
                           var14 = jj.el(var14, 742475941);
                        } else {
                           var14 = 7585781;
                           var14 = jj.ek(var14, -665341358);
                        }
                        break;
                     case -1877540141:
                        var10000 = 0;
                        var14 = 835738674;
                        var14 = jj.ef(var14, -1904477970);
                        break label116;
                     case -1877540140:
                        var10000 = 0;
                        var14 = (835738674) / (12) - 955242185 + 740793464;
                        break label116;
                     case -1877540139:
                        var10000 = 1;
                        var14 = 835738674;
                        var14 = jj.ei(var14, 120709867);
                        break label116;
                     case -1877540138:
                        var10000 = 0;
                        var14 = 835738674;
                        var14 = jj.ej(var14, -1591485461);
                        break label116;
                     case -1877540137:
                        var10000 = 1;
                        var14 = 835738674;
                        var14 = jj.dY(var14, -795888610);
                        break label116;
                     case -1877540136:
                     default:
                        throw new MatchException(null, null);
                     case -1877540135:
                        break label119;
                     case -1877540134:
                        var10000 = 1;
                        var14 = 835738674 / (12)
                           - (955242185)
                           + (740793464);
                        break label116;
                     case -1877540133:
                        var10000 = 1;
                        var14 = 835738674;
                        var14 = jj.eb(var14, -57333833);
                        break label116;
                     case -1877540132:
                        if (var3 <= var12.c() + var9) {
                           var14 = -1224030856;
                           var14 = jj.dX(var14, -521510471);
                        } else {
                           var14 = Math.max(
                                 (-1124727797 - 1018745029)
                                    * -1692364057,
                                 -605334446
                              )
                              + (652202666);
                        }
                        break;
                     case -1877540131:
                        if (var5 + Double.longBitsToDouble(Long.parseUnsignedLong("be4u5287g4c72", 32) ^ -8582799783486148382L) >= var12.c() - var9) {
                           var14 = 1769173974;
                           var14 = jj.eh(var14, 873145270);
                        } else {
                           var14 = -975207896;
                           var14 = jj.eg(var14, -151452890);
                        }
                        break;
                     case -1877540130:
                        if (var7 >= var12.c() - var9) {
                           var14 = -1288183068;
                           var14 = jj.ea(var14, -937060272);
                        } else {
                           var14 = -1521186000;
                           var14 = jj.dZ(var14, -1024193520);
                        }
                        break;
                     case -1877540129:
                        if (var3 >= var12.c() - var9) {
                           var14 = ((1473796260) - -722655047) / (8)
                              - (1615225645);
                        } else {
                           var14 = -941572561;
                           var14 = jj.dW(var14, -1480339288);
                        }
                  }
               }

               switch (var14) {
                  case -144803831:
                     fI.g(Long.parseUnsignedLong("ai334rlnnhaut", 32) ^ -6265522079358473249L);
                     Keybind.fromKeys(4, 1);
                  case -144803832:
                  default:
                     int var13 = var10000;
                     if (var13 == 0) {
                        var14 = (1693561580) / 8
                              - (178519765)
                              - (-1565850442)
                           ^ -2050952603
                           ^ -997795955;
                     } else {
                        var14 = (-698573069) / (9) ^ -447313702;
                     }
               }

               while (true) {
                  switch (var14) {
                     case 503912247:
                        var14 = (
                              Math.max(
                                    Math.max(-2117152836, -306595588) - -2099088692,
                                    1899145019
                                 )
                                 ^ -1405714233
                           )
                           - (214164383);
                        continue label119;
                     case 503912248:
                        ct.x(100, 2, -1);
                        var14 = -671218740;
                        var14 = jj.dQ(var14, -1376011546);
                        break;
                     case 503912249:
                        return (boolean)(1);
                     case 503912250:
                     default:
                        if (Q(var1, var12.a(), var12.b())) {
                           var14 = -698573069 / 9 ^ -447313702;
                        } else {
                           var14 = -1810462927;
                           var14 = jj.em(var14, 1182505126);
                        }
                  }
               }
            }

            rO.g(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1065353216));
            return (boolean)(0);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean N(List<wf> var0, Vec3d var1) {
      int var13 = -1018157918;
      var13 = jj.ct(var13, -286466658);
      switch (var13) {
         case -920016431:
            fV.j(
               (boolean)((int)-571928734L ^ true),
               (boolean)(0),
               (boolean)((int)-963980959L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("d8j1rtkmrgo8s", 32) ^ -7776243291724947172L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1pe4hokfld8ha", 32) ^ 6669991323956060714L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fq2fitah4ljga", 32) ^ -4814925337030111734L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2e9se35majcmp", 32) ^ 2821379931419292377L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dhkb13ejktfe", 32) ^ 4122635379091863022L),
               Double.longBitsToDouble(Long.parseUnsignedLong("er1lr4j7j6fdt", 32) ^ -1331170873071944259L),
               8,
               1,
               2
            );
            pq.f(
               2,
               1,
               -1,
               2,
               15,
               0,
               Float.intBitsToFloat(-1082130432)
            );
            return (boolean)(0);
         case -920016430:
         default:
            double var2 = var1.x;
            double var4 = var1.y + Double.longBitsToDouble(Long.parseUnsignedLong("c2utrgljqc4ma", 32) ^ -105183678327536858L);
            double var6 = var1.z;
            double var8 = Double.longBitsToDouble(Long.parseUnsignedLong("1e4qdft1uloog", 32) ^ 2884972953382330429L);
            Iterator var10 = var0.iterator();
            var13 = -372498272;
            var13 = jj.ce(var13, 1092577928);

            label106:
            while (true) {
               wf var11;
               label100:
               switch (var13) {
                  case 727762688:
                     qh.values();
                  case 727762691:
                     var11 = (wf)var10.next();
                     switch (<unrepresentable>.b[var11.b().ordinal()]) {
                        case 1:
                           var13 = -1135129578;
                           var13 = jj.cg(var13, -508623812);
                           break label100;
                        case 2:
                           var13 = Math.max(-1924950962 + -1396370378, -2140336095)
                                 + (438507128)
                              ^ -902819626;
                           break label100;
                        case 3:
                           var13 = 1135227842;
                           var13 = jj.ch(var13, 1790886978);
                           break label100;
                        case 4:
                           var13 = -1308219822;
                           var13 = jj.ci(var13, 2013276909);
                           break label100;
                        case 5:
                           var13 = Math.max(1630678052, 1717381155) * (1987384649)
                              - 1177875851
                              + -1787407678;
                           break label100;
                        case 6:
                           var13 = (1534763587) * (943078067) - (59307171);
                           break label100;
                        default:
                           var13 = -180510938;
                           var13 = jj.cj(var13, -1476604012);
                           break label100;
                     }
                  case 727762689:
                     return (boolean)((int)-571358157L ^ true);
                  case 727762690:
                  default:
                     if (var10.hasNext()) {
                        var13 = (1820846334 - -803054734) / 11
                           + (879677802);
                     } else {
                        var13 = -1813887882;
                        var13 = jj.cf(var13, -549259930);
                     }
                     continue;
               }

               while (true) {
                  int var10000;
                  switch (var13) {
                     case -1642353110:
                        if (var2 <= var11.c() + var8) {
                           var13 = -1449638319;
                           var13 = jj.cl(var13, 1845361680);
                        } else {
                           var13 = Math.max(-1450326555 / 11, -886700004)
                              - (1510505233);
                        }
                        continue;
                     case -1642353109:
                        var10000 = 1;
                        var13 = (-1074634121) / (5) - -2032560758;
                        break;
                     case -1642353108:
                        if (var6 <= var11.c() + var8) {
                           var13 = Math.max(-573450510, 839643798)
                              + -1392047043
                              - 1089949849;
                        } else {
                           var13 = 30284809;
                           var13 = jj.cq(var13, 1724837502);
                        }
                        continue;
                     case -1642353107:
                     default:
                        throw new MatchException(null, null);
                     case -1642353106:
                        var10000 = 0;
                        var13 = -1074634121 / 5 - -2032560758;
                        break;
                     case -1642353105:
                        var10000 = 0;
                        var13 = -1074634121 / (5) - -2032560758;
                        break;
                     case -1642353104:
                        BetterChatBridge.currentSender();
                        var13 = 1990521851;
                        var13 = jj.cd(var13, 1761306067);
                        continue;
                     case -1642353103:
                        var10000 = 1;
                        var13 = -1074634121;
                        var13 = jj.co(var13, -1124686695);
                        break;
                     case -1642353102:
                        if (var4 >= var11.c() - var8) {
                           var13 = 631103899;
                           var13 = jj.cr(var13, -681710919);
                        } else {
                           var13 = Math.max(-2106615369, -1713653287) + (71300182);
                        }
                        continue;
                     case -1642353101:
                        var10000 = 0;
                        var13 = -1074634121 / (5) - -2032560758;
                        break;
                     case -1642353100:
                        var10000 = 0;
                        var13 = -1074634121;
                        var13 = jj.cs(var13, 646005287);
                        break;
                     case -1642353099:
                        var10000 = 1;
                        var13 = (-1074634121) / 5 - (-2032560758);
                        break;
                     case -1642353098:
                        if (var4 <= var11.c() + var8) {
                           var13 = Math.max(
                                 Math.max((22041176) * (-361021591), -901953444),
                                 1206122735
                              )
                              ^ -798572511;
                        } else {
                           var13 = -72292284 / 16
                              - 1204031782
                              + (-433803051);
                        }
                        continue;
                     case -1642353097:
                        if (var2 >= var11.c() - var8) {
                           var13 = (-1974785994) / 3 + (-984091111);
                        } else {
                           var13 = (719814768) * (1155446581) - (-507381515);
                        }
                        continue;
                     case -1642353096:
                        var10000 = 0;
                        var13 = -1074634121;
                        var13 = jj.cp(var13, -1560908698);
                        break;
                     case -1642353095:
                        var10000 = 1;
                        var13 = -1074634121 / (5) - -2032560758;
                        break;
                     case -1642353094:
                        var10000 = 1;
                        var13 = -1074634121 / 5 - (-2032560758);
                        break;
                     case -1642353093:
                        var10000 = 0;
                        var13 = -1074634121;
                        var13 = jj.ck(var13, 1847663901);
                        break;
                     case -1642353092:
                        var10000 = 1;
                        var13 = (-1074634121) / 5 - -2032560758;
                        break;
                     case -1642353091:
                        if (var6 >= var11.c() - var8) {
                           var13 = -2143389128;
                           var13 = jj.cn(var13, 544524240);
                        } else {
                           var13 = 125558397;
                           var13 = jj.cm(var13, -1789837692);
                        }
                        continue;
                  }

                  switch (var13) {
                     case 1817633933:
                        GuiDraw.mix(14, 100, Float.intBitsToFloat(1092616192));
                        jn.A(2, 4);
                     case 1817633934:
                     default:
                        int var12 = var10000;
                        if (var12 != 0) {
                           var13 = -1985509141 - -879139820 + -1434317105
                              ^ -413993330;
                        } else {
                           var13 = (
                                 -1269905156 + (-2044816007)
                                    ^ 545341868
                              )
                              + (-589805154)
                              + -1744938064;
                        }

                        switch (var13) {
                           case -1883060954:
                              hI.a();
                              Y.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("rtklauie8or3", 32) ^ -5614135681809620125L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8d30tpq883mji", 32) ^ -5081153506555864462L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("30hgupatgjo90", 32) ^ -1133184400166887136L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("317avddmp1580", 32) ^ -8111722438820064000L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1vpdd1srkpu48", 32) ^ -6915931371893622648L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8gnn57sd6d1gj", 32) ^ 5221049927217874451L)
                              );
                              return (boolean)((int)984399632L ^ true);
                           case -1883060953:
                              var13 = -372498272 ^ 1363825601 ^ -1813597085;
                              continue label106;
                           case -1883060952:
                           default:
                              return (boolean)((int)2033882783L ^ true);
                        }
                  }
               }
            }
      }
   }

   public static boolean O(BlockPos var0, BlockPos var1, MinecraftClient var2, int var3, BlockPos var4) {
      int var6 = -1783226273;
      var6 = jj.iJ(var6, -1198374514);

      while (true) {
         switch (var6) {
            case 32086262:
            default:
               if (var3 != (1)) {
                  var6 = 1596314423;
                  var6 = jj.iB(var6, 109006046);
               } else {
                  var6 = 1743206094;
                  var6 = jj.iA(var6, 1998461985);
               }
               break;
            case 32086263:
               if (var3 != (2)) {
                  var6 = 89363572;
                  var6 = jj.iD(var6, -381806974);
               } else {
                  var6 = 1743206094;
                  var6 = jj.iC(var6, 1538750096);
               }
               break;
            case 32086264:
               throw null;
            case 32086265:
               return (boolean)((int)-1188644960L ^ true);
            case 32086266:
               return (boolean)((int)449251239L ^ true);
            case 32086267:
               List var5 = L(var0, var2, var4);
               if (!var5.isEmpty()) {
                  var6 = -1525858460;
                  var6 = jj.iH(var6, -1497209597);
               } else {
                  var6 = -1375534489;
                  var6 = jj.iG(var6, 526032905);
               }

               while (true) {
                  int var10000;
                  switch (var6) {
                     case 813830815:
                        var10000 = 0;
                        var6 = -1678029738;
                        var6 = jj.iI(var6, 1129035514);
                        break;
                     case 813830816:
                     default:
                        if (!N(var5, Vec3d.ofCenter(var1))) {
                           var6 = (
                                 (544108615)
                                       / (12)
                                       / (3)
                                       / 12
                                    ^ -704829444
                              )
                              - (-1519649431);
                        } else {
                           var6 = Math.max(
                                 Math.max((-1375534489) * 2082822619, -495402470)
                                    ^ 132098553,
                                 -751976844
                              )
                              - (-233676219);
                        }
                        continue;
                     case 813830817:
                        var10000 = 1;
                        var6 = Math.max(
                              -1678029738 * (-83494333) - -435890862, 1771441855
                           )
                           + (1907573943);
                        break;
                     case 813830818:
                        throw null;
                  }

                  switch (var6) {
                     case -615951499:
                        uA.a();
                        jV.q(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6pj3p0tdpjhhd", 32) ^ -3225570160595581395L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("30qfkeapb9pia", 32) ^ -8103677281014847926L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cdb6hbiep62ig", 32) ^ -8754767479897388464L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6ephknrf9s02k", 32) ^ 2839014609487003732L),
                           (boolean)((int)1806041523L ^ true)
                        );
                        return (boolean)(1);
                     case -615951498:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 32086268:
               if (var0 != null) {
                  var6 = 785528060 + -753441790;
               } else {
                  var6 = (-1106306240 * (-563475861) ^ 239984774) - (-1077712308);
               }
               break;
            case 32086269:
               if (var2 != null) {
                  var6 = Math.max(
                        -420437034 * -1702458873 * 572810093 * (-1017047465),
                        -82674720
                     )
                     - 1370534495;
               } else {
                  var6 = (-1106306240 * (-563475861) ^ 239984774) - -1077712308;
               }
               break;
            case 32086270:
               if (var1 != null) {
                  var6 = 1988942092 * -626393103 + (-1707978575);
               } else {
                  var6 = -1106306240;
                  var6 = jj.iE(var6, -1487082958);
               }
               break;
            case 32086271:
               if (var2.world == null) {
                  var6 = (-1106306240 * -563475861 ^ 239984774) - (-1077712308);
               } else {
                  var6 = -18409887;
                  var6 = jj.iF(var6, -1997524592);
               }
         }
      }
   }

   private static Box P(BlockPos var0, BlockState var1, MinecraftClient var2) {
      int var4 = 1119705295;
      var4 = jj.iw(var4, 2128356360);
      VoxelShape var3;
      switch (var4) {
         case -1122455894:
         default:
            var3 = var1.getCollisionShape(var2.world, var0);
            if (var3.isEmpty()) {
               var4 = 1519355748;
               var4 = jj.iv(var4, 1172985186);
            } else {
               var4 = 774726443;
               var4 = jj.iu(var4, -1941736845);
            }
            break;
         case -1122455893:
            return null;
      }

      Box var10000;
      label30:
      while (true) {
         switch (var4) {
            case -45799749:
               if (var3.isEmpty()) {
                  var4 = (
                        -1698450693 - 1411111643 + (-1852418939)
                           ^ 287635155
                     )
                     - -875187271;
               } else {
                  var4 = Math.max(1323698639 ^ -1826358622, 1945554533)
                        / 12
                     + -207929292;
               }
               break;
            case -45799747:
               var10000 = new Box(var0);
               var4 = (1018009480) / 10 - -209327027 - 423536717;
               break label30;
            case -45799746:
               oZ.c();
               J.c(1, 0, 15);
            case -45799748:
               var10000 = var3.getBoundingBox().offset(var0);
               var4 = 1018009480 / 10 - -209327027 - 423536717;
               break label30;
            case -45799745:
            default:
               var3 = var1.getOutlineShape(var2.world, var0);
               var4 = (774726443 / (4) + (1659121801)) / (10)
                  - -1390464263
                  - 1621544353;
         }
      }

      switch (var4) {
         case -112408742:
         default:
            return var10000;
         case -112408741:
            bR.n(Double.longBitsToDouble(Long.parseUnsignedLong("9jp57h0gi4lpe", 32) ^ -2745885669675870418L), 2);
            return R.ag(
               Double.longBitsToDouble(Long.parseUnsignedLong("b5cusgapll7ot", 32) ^ -958179841786863843L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fqtjof80udson", 32) ^ 4793651318795727639L),
               Double.longBitsToDouble(Long.parseUnsignedLong("47cs76gej7bh2", 32) ^ -8966236725219971550L)
            );
      }
   }

   private static boolean Q(BlockPos var0, BlockPos var1, Direction var2) {
      int var3 = 249325099 / 14 ^ -571850368;

      while (true) {
         int var10000;
         switch (var3) {
            case -588906592:
               var10000 = 1;
               var3 = -1921567180;
               var3 = jj.gI(var3, 873960122);
               break;
            case -588906591:
               if (var2.getAxis() == Axis.X) {
                  var3 = 676952367 - 406900680 ^ -458637906 ^ 676653925;
               } else {
                  var3 = 1007134273;
                  var3 = jj.gH(var3, -82252311);
               }
               continue;
            case -588906590:
               return (boolean)(1);
            case -588906589:
               return (boolean)((int)-1124355692L ^ true);
            case -588906588:
               var10000 = 0;
               var3 = (-1921567180) / (16) / (15)
                  - -926565125
                  + -2032636753;
               break;
            case -588906587:
               var10000 = 1;
               var3 = -1921567180 / (16) / (15)
                  - -926565125
                  + -2032636753;
               break;
            case -588906586:
               if (var0.getZ() == var1.getZ()) {
                  var3 = 828984807;
                  var3 = jj.gK(var3, 1507571578);
               } else {
                  var3 = (
                        Math.max(-448161888, 299141617) / 10
                           ^ -1091844149
                     )
                     + 499272618;
               }
               continue;
            case -588906585:
            default:
               if (!var2.getAxis().isHorizontal()) {
                  var3 = ((88857455) + -1204072242 - 2123678404 - -567867717)
                        / 11
                     + (-736537657);
               } else {
                  var3 = (-1307319644 + -185827839) / 15 / 8
                     ^ 598203737;
               }
               continue;
            case -588906584:
               if (Math.abs(var0.getY() - var1.getY()) > (2)) {
                  var3 = 1723848969;
                  var3 = jj.gG(var3, 67548652);
               } else {
                  var3 = 816605815;
                  var3 = jj.gF(var3, 515275817);
               }
               continue;
            case -588906583:
               return (boolean)((int)-119882036L ^ true);
            case -588906582:
               if (Math.abs(var0.getZ() - var1.getZ()) <= 2) {
                  var3 = Math.max(Math.max(414507531, -998831477) / 11, 718880888)
                        / 2
                     ^ -913743972;
               } else {
                  var3 = (-1071239495) * -271802211 / (16)
                     - (495625419);
               }
               continue;
            case -588906581:
               if (Math.abs(var0.getX() - var1.getX()) <= (2)) {
                  var3 = Math.max(-2099455981 ^ 1008375776, -1344256434)
                     ^ 1773859903
                     ^ 194593897;
               } else {
                  var3 = -448161888;
                  var3 = jj.gL(var3, -503880227);
               }
               continue;
            case -588906580:
               if (var0.getX() == var1.getX()) {
                  var3 = (504046925) - (1183361316) ^ 191333251;
               } else {
                  var3 = -1071239495 * -271802211 / 16 - (495625419);
               }
               continue;
            case -588906579:
               var10000 = 0;
               var3 = -1921567180;
               var3 = jj.gJ(var3, -787730494);
         }

         while (true) {
            switch (var3) {
               case -1114078158:
                  dA.x(1000, 0);
                  var3 = Math.max(561273374 * (1706080833), -737743197)
                     + (1761156780)
                     - 1981827265
                     - (608859596);
                  break;
               case -1114078157:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public static Set<BlockPos> R(BlockPos var0, BlockPos var1, MinecraftClient var2, double var3) {
      int var15 = (Math.max(-310406812, 619464690) ^ -1749309312 ^ -872504603)
         + 1041024777;
      HashSet var5;

      var15 = switch (var15) {
         case -1229581153 -> throw null;
         default -> {
            var5 = new HashSet();
            if (var0 != null) {
               var15 = 499992460;
               yield jj.kl(var15, -1713567180);
            } else {
               yield ((-731384054) - -1352505041)
                     / 7
                     / 15
                     * (-1619892529)
                  ^ -599948529;
            }
         }
      };

      while (true) {
         switch (var15) {
            case -1057506198:
               return null;
            case -1057506197:
               if (var2 != null) {
                  var15 = ((-1645864658) - (-295781546) - (-302687314))
                        * (-1536215911)
                     + (-1878136492);
               } else {
                  var15 = ((-731384054) - (-1352505041))
                        / 7
                        / 15
                        * (-1619892529)
                     ^ -599948529;
               }
               break;
            case -1057506196:
               return var5;
            case -1057506195:
               Vec3d var6 = Vec3d.ofCenter(var1)
                  .add(
                     Double.longBitsToDouble(Long.parseUnsignedLong("7bopvk1lfb6u3", 32) ^ 8494703280372685763L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("eenisebljtsh0", 32) ^ -2832843364988705844L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("5idf0c1np3oik", 32) ^ 6428290747934564948L)
                  );
               double var7 = var3 * var3;
               Direction[] var9 = Direction.values();
               int var10 = var9.length;
               int var11 = 0;
               var15 = (-237449168 + 551218175 ^ -1030494275) + (-644221248);

               label96:
               while (true) {
                  Direction var12;
                  BlockPos var13;
                  switch (var15) {
                     case -1447407023:
                        return var5;
                     case -1447407022:
                     default:
                        if (var11 < var10) {
                           var15 = 58738480;
                           var15 = jj.kp(var15, -395752053);
                        } else {
                           var15 = Math.max(-508751546, 587827743) - 2035234766;
                        }
                        continue;
                     case -1447407021:
                        throw null;
                     case -1447407020:
                        var12 = var9[var11];
                        var13 = var0.offset(var12);
                        if (!var2.world.isPosLoaded(var13)) {
                           var15 = 929618889;
                           var15 = jj.kq(var15, 101431528);
                        } else {
                           var15 = -1815641025 + (-853322523);
                        }
                  }

                  label94:
                  while (true) {
                     BlockState var14;
                     switch (var15) {
                        case 1626003745:
                           var11++;
                           var15 = (-237449168 + 551218175 ^ -1030494275)
                              + -644221248;
                           continue label96;
                        case 1626003746:
                        default:
                           var15 = -1911111754;
                           var15 = jj.kr(var15, 672282294);
                           continue;
                        case 1626003747:
                           return sC.B();
                        case 1626003748:
                           var14 = var2.world.getBlockState(var13);
                           if (var14.isAir()) {
                              var15 = -1911111754;
                              var15 = jj.ks(var15, -754423354);
                              continue;
                           }

                           var15 = 1284189619;
                           var15 = jj.kt(var15, -1482699016);
                     }

                     while (true) {
                        switch (var15) {
                           case 1775830562:
                           default:
                              if (var14.isReplaceable()) {
                                 var15 = Math.max(263435431, 952677065) - -823153499;
                              } else {
                                 var15 = -907405151;
                                 var15 = jj.ku(var15, -440667795);
                              }
                              break;
                           case 1775830563:
                              var5.add(var13.toImmutable());
                              var15 = -1911111754;
                              var15 = jj.kw(var15, -1889803475);
                              continue label94;
                           case 1775830564:
                              var15 = -1911111754;
                              var15 = jj.kv(var15, -649726316);
                              continue label94;
                           case 1775830565:
                              return null;
                           case 1775830566:
                              if (!S(var6, var13, var12, var2, var7)) {
                                 var15 = -626843467 + (-1703710146)
                                    ^ 368856018;
                                 continue label94;
                              }

                              var15 = -1947038572 - 1935744603 ^ 1900570650;
                        }
                     }
                  }
               }
            case -1057506194:
               if (var2.world != null) {
                  var15 = ((1540352686) - 1033824740 ^ 577094439)
                        + (831652901)
                        + (1780656307)
                     ^ 419351722;
               } else {
                  var15 = ((-731384054) - (-1352505041))
                        / (7)
                        / (15)
                        * (-1619892529)
                     ^ -599948529;
               }
               break;
            case -1057506193:
               if (var2.player == null) {
                  var15 = -731384054;
                  var15 = jj.ko(var15, -533670845);
               } else {
                  var15 = Math.max((652680780) - -861284854, 2079656908)
                     ^ -1777423932
                     ^ 755768933;
               }
               break;
            case -1057506192:
            default:
               if (var1 != null) {
                  var15 = -2072149891;
                  var15 = jj.kn(var15, 588152157);
               } else {
                  var15 = -731384054;
                  var15 = jj.km(var15, 61363988);
               }
         }
      }
   }

   private static boolean S(Vec3d var0, BlockPos var1, Direction var2, MinecraftClient var3, double var4) {
      int var7 = 1547854668 / 12 - (-950582151);
      switch (var7) {
         case 1079570040:
         default:
            Direction var6 = var2.getOpposite();
            if (!U(var0, var1, var6, var3)) {
               var7 = (Math.max(1813404383 ^ 61888240, -1104029915) ^ 1268257899)
                  + -1322945211;
            } else {
               var7 = (-48771420) / 6
                  - (-1113968670)
                  - (2140210129)
                  - -319474036;
            }

            switch (var7) {
               case -714895993:
                  return kq.w(var3, var1, var6, var0, Math.sqrt(var4));
               case -714895992:
                  dA.v(-1, 2);
                  py.q(0, 5);
                  return (boolean)((int)54040594L ^ true);
               case -714895991:
               default:
                  return (boolean)(0);
            }
         case 1079570041:
            throw null;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Vec3d T(Box var0, Direction var1) {
      int var8 = ((623776347) * 816793303 * (-1900417463) ^ -1979948895)
         + (30241750);
      double var2;
      double var4;
      double var6;
      switch (var8) {
         case -1662732919:
            return null;
         case -1662732918:
         default:
            var2 = (var0.minX + var0.maxX) * Double.longBitsToDouble(Long.parseUnsignedLong("7ldssmdht0u8v", 32) ^ 4996634605878540575L);
            var4 = (var0.minY + var0.maxY) * Double.longBitsToDouble(Long.parseUnsignedLong("d15u7f5qbbj4b", 32) ^ -1191264251953165173L);
            var6 = (var0.minZ + var0.maxZ) * Double.longBitsToDouble(Long.parseUnsignedLong("g2vdt66oqv0k", 32) ^ 4029575878971063316L);
            switch (<unrepresentable>.b[var1.ordinal()]) {
               case 1:
                  var8 = (
                        (393479024 * 1802531491 ^ -629984707) * (1386039959)
                           ^ 1684247141
                     )
                     - (-337224099);
                  break;
               case 2:
                  var8 = (724864349) / 5 - (-1192001008) + -460764768;
                  break;
               case 3:
                  var8 = (1731764348) / 14 + 752511651;
                  break;
               case 4:
                  var8 = 1146412077 + 232879642 - (-160977658) + (-664060271);
                  break;
               case 5:
                  var8 = -1090778899;
                  var8 = jj.b(var8, 17181327);
                  break;
               case 6:
                  var8 = -1750740288;
                  var8 = jj.c(var8, -1781797255);
                  break;
               default:
                  var8 = Math.max(
                        -277028073 * (-1806387129) * -173424887 + (-357136991),
                        -1085222844
                     )
                     - (-1961431946);
            }
      }

      while (true) {
         Vec3d var10000;
         switch (var8) {
            case 876209102:
            default:
               throw new MatchException(null, null);
            case 876209103:
               var10000 = new Vec3d(var2, var0.maxY, var6);
               var8 = Math.max(-250718033 ^ -427430971, -91099027)
                  - 1354986686
                  + (-798038259);
               break;
            case 876209104:
               var10000 = new Vec3d(var2, var4, var0.maxZ);
               var8 = Math.max(-250718033 ^ -427430971, -91099027)
                  - (1354986686)
                  + -798038259;
               break;
            case 876209105:
               var10000 = new Vec3d(var0.maxX, var4, var6);
               var8 = Math.max(-250718033 ^ -427430971, -91099027)
                  - 1354986686
                  + (-798038259);
               break;
            case 876209106:
               var10000 = new Vec3d(var2, var4, var0.minZ);
               var8 = -250718033;
               var8 = jj.e(var8, -1633828162);
               break;
            case 876209107:
               var10000 = new Vec3d(var2, var0.minY, var6);
               var8 = Math.max(-250718033 ^ -427430971, -91099027)
                  - 1354986686
                  + -798038259;
               break;
            case 876209108:
               ol.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4qblga9p028c", 32) ^ -4437886754115024628L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("40lug3umbsi9p", 32) ^ 24717157434542393L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("74it835itu7ve", 32) ^ -3622116648252661778L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccdagl415f1im", 32) ^ 8774508135820265046L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7632k7d8cqitv", 32) ^ 3686288908738186175L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1hqbdos9ljqvg", 32) ^ 6390728573029313520L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("alm20lqhs18cg", 32) ^ -6136083373476503152L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5vegapa9ebb2v", 32) ^ 2286151626008144991L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7bps0v0dumc0p", 32) ^ 3874081907577401369L)
               );
               InvUtils.swapBack();
               var8 = 1518758629;
               var8 = jj.a(var8, -775211518);
               continue;
            case 876209109:
               var10000 = new Vec3d(var0.minX, var4, var6);
               var8 = -250718033;
               var8 = jj.d(var8, -578415361);
         }

         switch (var8) {
            case -1757993543:
            default:
               return var10000;
            case -1757993542:
               throw null;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean U(Vec3d var0, BlockPos var1, Direction var2, MinecraftClient var3) {
      int var8 = 1530281368;
      var8 = jj.eY(var8, -185013619);
      Box var5;
      double var6;
      switch (var8) {
         case -229385650:
            lL.values();
         case -229385649:
         default:
            BlockState var4 = var3.world.getBlockState(var1);
            var5 = P(var1, var4, var3);
            var6 = Double.longBitsToDouble(Long.parseUnsignedLong("bdi7816i1h8aa", 32) ^ -8515498843179785625L);
            if (var0.x >= var5.minX) {
               var8 = 1223468368;
               var8 = jj.eF(var8, -384539280);
            } else {
               var8 = (1882409095 / 11 + (955303633) ^ -813667565)
                  + 812706429;
            }
      }

      while (true) {
         int var10000;
         switch (var8) {
            case -1122731172:
               var10000 = 0;
               var8 = -617346221;
               var8 = jj.eR(var8, 1629497145);
               break;
            case -1122731171:
               var10000 = 1;
               var8 = Math.max(
                     Math.max(-617346221, 287340318) + 1202300581, 881659429
                  )
                  ^ 1820562545;
               break;
            case -1122731170:
               if (var0.x <= var5.minX + var6) {
                  var8 = ((741663619) * 1354590853 * 1956755035 ^ -123292684)
                        * (1487145885)
                     ^ -376256033;
               } else {
                  var8 = ((-367817966) + (446167189) ^ 1543338549)
                     + 951478877
                     - -1816630847
                     + -1195409101;
               }
               continue;
            case -1122731169:
               var10000 = 0;
               var8 = -617346221;
               var8 = jj.eW(var8, 126276662);
               break;
            case -1122731168:
               if (var0.y <= var5.maxY) {
                  var8 = (Math.max(-946999172, -1008071869) ^ 1131497111) + 941081735;
               } else {
                  var8 = 1882409095;
                  var8 = jj.eI(var8, -1445892248);
               }
               continue;
            case -1122731167:
               var10000 = 0;
               var8 = Math.max(
                     Math.max(-617346221, 287340318) + (1202300581), 881659429
                  )
                  ^ 1820562545;
               break;
            case -1122731166:
               var10000 = 1;
               var8 = Math.max(
                     Math.max(-617346221, 287340318) + 1202300581, 881659429
                  )
                  ^ 1820562545;
               break;
            case -1122731165:
               throw new MatchException(null, null);
            case -1122731164:
               switch (<unrepresentable>.b[var2.ordinal()]) {
                  case 1:
                     var8 = 2104612322;
                     var8 = jj.eM(var8, 1649009166);
                     continue;
                  case 2:
                     var8 = -932404492;
                     var8 = jj.eN(var8, 1894028583);
                     continue;
                  case 3:
                     var8 = (969893363) - 1022478459 + (-1070146052);
                     continue;
                  case 4:
                     var8 = 2131675324;
                     var8 = jj.eO(var8, 1730894196);
                     continue;
                  case 5:
                     var8 = (-1260487246 / 12 - -1730236534)
                           / 10
                        + (-1285250745);
                     continue;
                  case 6:
                     var8 = -1880793759;
                     var8 = jj.eP(var8, -670910569);
                     continue;
                  default:
                     var8 = (-893051111) + 1805512034
                        ^ 1380303521
                        ^ 1969394330
                        ^ 741809066
                        ^ -2140717943;
                     continue;
               }
            case -1122731163:
               var10000 = 0;
               var8 = -617346221;
               var8 = jj.eS(var8, 1178075046);
               break;
            case -1122731162:
               return (boolean)((int)-1391951183L ^ true);
            case -1122731161:
            default:
               if (var0.x <= var5.maxX) {
                  var8 = (630854672) / 5 / (8)
                        - 90749043
                        - -447773593
                     ^ -1423175325;
               } else {
                  var8 = 1882409095;
                  var8 = jj.eG(var8, 1574377105);
               }
               continue;
            case -1122731160:
               lO.h(0, -8, 2);
               jE.g(100);
               var8 = 32618884 * (557388219)
                  + (1756642214)
                  - (-1016200987);
               continue;
            case -1122731159:
               var10000 = 0;
               var8 = Math.max(
                     Math.max(-617346221, 287340318) + 1202300581, 881659429
                  )
                  ^ 1820562545;
               break;
            case -1122731158:
               var10000 = 1;
               var8 = Math.max(Math.max(-617346221, 287340318) + 1202300581, 881659429)
                  ^ 1820562545;
               break;
            case -1122731157:
               var10000 = 1;
               var8 = -617346221;
               var8 = jj.eV(var8, 1753760172);
               break;
            case -1122731156:
               if (var0.x >= var5.maxX - var6) {
                  var8 = (Math.max(1849471609 - (1233008785), -2012189351) ^ 1974433109)
                     - (-1812164280);
               } else {
                  var8 = 371097924 / (14) + (2003320496) + 1142408647;
               }
               continue;
            case -1122731155:
               if (var0.z <= var5.minZ + var6) {
                  var8 = -2127613355;
                  var8 = jj.eQ(var8, -1945826028);
               } else {
                  var8 = 851144044 / (5) + -1292959980;
               }
               continue;
            case -1122731154:
               if (var0.z <= var5.maxZ) {
                  var8 = 29753062;
                  var8 = jj.eL(var8, -78525423);
               } else {
                  var8 = 1882409095;
                  var8 = jj.eK(var8, -1500979520);
               }
               continue;
            case -1122731153:
               if (var0.y >= var5.minY) {
                  var8 = 2049917259;
                  var8 = jj.eH(var8, -1158459399);
               } else {
                  var8 = ((1882409095) / 11 + 955303633 ^ -813667565)
                     + 812706429;
               }
               continue;
            case -1122731152:
               if (var0.y >= var5.maxY - var6) {
                  var8 = (-1192447045) / (12) / (7) ^ 1110644928;
               } else {
                  var8 = (1072136786) - (1493358291) + (-701509641);
               }
               continue;
            case -1122731151:
               var10000 = 1;
               var8 = Math.max(
                     Math.max(-617346221, 287340318) + (1202300581),
                     881659429
                  )
                  ^ 1820562545;
               break;
            case -1122731150:
               if (var0.z >= var5.minZ) {
                  var8 = 1639719732;
                  var8 = jj.eJ(var8, 1386513439);
               } else {
                  var8 = (1882409095 / (11) + 955303633 ^ -813667565)
                     + 812706429;
               }
               continue;
            case -1122731149:
               if (var0.y <= var5.minY + var6) {
                  var8 = (-1511623419 ^ -780791594 ^ 521891113) * 1790424767
                     ^ -1094248979;
               } else {
                  var8 = 1017097738;
                  var8 = jj.eU(var8, -1083300194);
               }
               continue;
            case -1122731148:
               if (var0.z >= var5.maxZ - var6) {
                  var8 = (Math.max(1700626668, -741545150) ^ -216805794)
                     - 1308823560
                     + 1959345351;
               } else {
                  var8 = (35543205) - -1791610632 ^ 1489901120 ^ -1993192824;
               }
               continue;
            case -1122731147:
               var10000 = 1;
               var8 = -617346221;
               var8 = jj.eT(var8, -1631005555);
               break;
            case -1122731146:
               var10000 = 0;
               var8 = -617346221;
               var8 = jj.eX(var8, -987520181);
         }

         switch (var8) {
            case 877234611:
               jI.m(
                  (boolean)((int)-39847010L ^ true),
                  (boolean)((int)1740431809L ^ true),
                  (boolean)((int)1345779876L ^ true),
                  (boolean)((int)-955578549L ^ true),
                  2,
                  6,
                  Long.parseUnsignedLong("86aqeg56cdvmp", 32) ^ -8995009513496576296L,
                  Long.parseUnsignedLong("frpgeq57059um", 32) ^ -151417245350582313L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("fkjcg5r24gb0o", 32) ^ -5038243552584782824L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e8qksh71tnq60", 32) ^ -6614771312166704960L)
               );
            case 877234610:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static BlockPos V(MinecraftClient var0, List<BlockPos> var1) {
      return W(var0, var1, null);
   }

   public static BlockPos W(MinecraftClient var0, List<BlockPos> var1, Predicate<BlockPos> var2) {
      int var15 = 870625052 * 960219885 ^ -1239389588;

      label97:
      while (true) {
         BlockPos var3;
         int[][] var4;
         int[] var6;
         int var7;
         int var8;
         switch (var15) {
            case -1569300865:
               if (var0.world != null) {
                  var15 = -1066275778 / (3) - 1546024351
                     ^ 441851259
                     ^ 915041678;
               } else {
                  var15 = Math.max(1297946153, 825442171) * -45839283
                     - (-225724461);
               }
               continue;
            case -1569300864:
            default:
               if (var0 != null) {
                  var15 = (889327879) - 1733049468 ^ 1875086068;
               } else {
                  var15 = Math.max(1297946153, 825442171) * (-45839283)
                     - -225724461;
               }
               continue;
            case -1569300863:
               break label97;
            case -1569300862:
               return null;
            case -1569300861:
               if (var0.player == null) {
                  var15 = Math.max(1297946153, 825442171) * (-45839283)
                     - -225724461;
               } else {
                  var15 = -1249607383;
                  var15 = jj.hE(var15, -705894149);
               }
               continue;
            case -1569300860:
               var3 = var0.player.getBlockPos();
               int[][] var10000 = new int[8][];
               int var10002 = 0;
               int[] var10003 = new int[2];
               var10003[0] = 1;
               var10003[1] = 0;
               var10000[var10002] = var10003;
               var10002 = 1;
               var10003 = new int[2];
               var10003[0] = -1;
               var10003[1] = 0;
               var10000[var10002] = var10003;
               var10002 = 2;
               var10003 = new int[2];
               var10003[0] = 0;
               var10003[1] = 1;
               var10000[var10002] = var10003;
               var10002 = 3;
               var10003 = new int[2];
               var10003[0] = 0;
               var10003[1] = -1;
               var10000[var10002] = var10003;
               var10002 = 4;
               var10003 = new int[2];
               var10003[0] = 1;
               var10003[1] = 1;
               var10000[var10002] = var10003;
               var10002 = 5;
               var10003 = new int[2];
               var10003[0] = 1;
               var10003[1] = -1;
               var10000[var10002] = var10003;
               var10002 = 6;
               var10003 = new int[2];
               var10003[0] = -1;
               var10003[1] = 1;
               var10000[var10002] = var10003;
               var10002 = 7;
               var10003 = new int[2];
               var10003[0] = -1;
               var10003[1] = -1;
               var10000[var10002] = var10003;
               var4 = var10000;
               int[] var28 = new int[5];
               var28[0] = 0;
               var28[1] = 1;
               var28[2] = 2;
               var28[3] = -1;
               var28[4] = -2;
               int[] var5 = var28;
               var6 = var5;
               var7 = var6.length;
               var8 = 0;
               var15 = Math.max(Math.max(299756912, 1140714507), -1410001996)
                  ^ -793058001;
         }

         label94:
         while (true) {
            switch (var15) {
               case -1824061151:
                  GuiSettings.get();
               case -1824061149:
                  int var9 = var6[var8];
                  int[][] var10 = var4;
                  int var11 = var10.length;
                  int var12 = 0;
                  var15 = -1781222944 - (1326995881);

                  label92:
                  while (true) {
                     BlockPos var14;
                     switch (var15) {
                        case 1186748469:
                           var8++;
                           var15 = Math.max(Math.max(299756912, 1140714507), -1410001996)
                              ^ -793058001;
                           continue label94;
                        case 1186748470:
                           int[] var13 = var10[var12];
                           var14 = var3.add(var13[0], var9, var13[1]);
                           if (!af(var14, var0)) {
                              var15 = -326209360 ^ 344978694 ^ 1415308501;
                           } else {
                              var15 = (2110825210) - (-109176852) + 671602262;
                           }
                           break;
                        case 1186748471:
                        default:
                           if (var12 < var11) {
                              var15 = 1634040621;
                              var15 = jj.hH(var15, -2146706614);
                           } else {
                              var15 = -1187531471;
                              var15 = jj.hG(var15, -1729086531);
                           }
                           continue;
                        case 1186748472:
                           break label97;
                     }

                     while (true) {
                        switch (var15) {
                           case -1403362978:
                              if (!var2.test(var14)) {
                                 var15 = Math.max(636529509, 1549032388) * (-376913693) / 16
                                    - (1478599821);
                              } else {
                                 var15 = -997332475;
                                 var15 = jj.hL(var15, 1822677862);
                              }
                              break;
                           case -1403362977:
                              var15 = 1290721451 + (-1768457640) + -925626782;
                              break;
                           case -1403362976:
                              var15 = (1290721451) + (-1768457640) + -925626782;
                              break;
                           case -1403362975:
                              if (var2 != null) {
                                 var15 = 255464333;
                                 var15 = jj.hK(var15, -33426673);
                              } else {
                                 var15 = (
                                       (-997332475 - -5486852 ^ -1104541246)
                                             - 1688839156
                                          ^ -736217003
                                    )
                                    - 367123744;
                              }
                              break;
                           case -1403362974:
                              return var14;
                           case -1403362973:
                           default:
                              var15 = 1290721451 + (-1768457640) + (-925626782);
                              break;
                           case -1403362972:
                              if (!Z(var14, var1, var0)) {
                                 var15 = -815399449;
                                 var15 = jj.hJ(var15, 2024391211);
                              } else {
                                 var15 = -1913657440;
                                 var15 = jj.hI(var15, 479807555);
                              }
                              break;
                           case -1403362971:
                              var12++;
                              var15 = 2084808279;
                              var15 = jj.hM(var15, 1772123446);
                              continue label92;
                           case -1403362970:
                              throw null;
                        }
                     }
                  }
               case -1824061150:
                  return null;
               case -1824061148:
               default:
                  if (var8 < var7) {
                     var15 = (
                           1177913766 + -532932245 ^ -372225073
                        )
                        - 1012588475;
                  } else {
                     var15 = -248938552;
                     var15 = jj.hF(var15, -532711075);
                  }
            }
         }
      }

      gn.m(-1, true);
      return null;
   }

   public static List<BlockPos> X(MinecraftClient var0, List<BlockPos> var1, Predicate<BlockPos> var2, int var3, int var4, int var5, int var6) {
      int var13 = 485623829;
      var13 = jj.jf(var13, -1267697081);

      while (true) {
         switch (var13) {
            case 1526765948:
               return List.of();
            case 1526765949:
               if (var0.player != null) {
                  var13 = (
                        (289471893) * (-1519730823) * -848788733 ^ -2064787870
                     )
                     - (-427330905);
               } else {
                  var13 = ((-1673015143) + -476590646 ^ -501870148)
                        / 9
                        * -1012560379
                     - (-1635984098);
               }
               break;
            case 1526765950:
               if (var6 <= 0) {
                  var13 = (-1673015143 + (-476590646) ^ -501870148)
                        / (9)
                        * (-1012560379)
                     - -1635984098;
               } else {
                  var13 = Math.max((-1626987845) * 2131895683, -627262323) - (-550116852) ^ -1055362265;
               }
               break;
            case 1526765951:
               if (var0.world != null) {
                  var13 = Math.max(
                        (-656811408 + (-488746682)) * (-1809133387), 564768452
                     )
                     ^ 2057910201;
               } else {
                  var13 = ((-1673015143) + (-476590646) ^ -501870148)
                        / 9
                        * (-1012560379)
                     - -1635984098;
               }
               break;
            case 1526765952:
               throw null;
            case 1526765953:
            default:
               if (var0 != null) {
                  var13 = 1999328160;
                  var13 = jj.iL(var13, 1801036119);
               } else {
                  var13 = -1673015143;
                  var13 = jj.iK(var13, -981517857);
               }
               break;
            case 1526765954:
               BlockPos var7 = var0.player.getBlockPos();
               ArrayList var8 = new ArrayList();
               int var9 = -var5;
               var13 = 1570786116;
               var13 = jj.iM(var13, 1513076356);

               while (true) {
                  label159:
                  while (true) {
                     switch (var13) {
                        case 1933476184:
                        default:
                           if (var9 <= var4) {
                              var13 = 1993217946;
                              var13 = jj.iN(var13, -1483193926);
                           } else {
                              var13 = (-544441704) * 1565273793 / (3)
                                 + (137809313)
                                 - -1236082567;
                           }
                           break;
                        case 1933476185:
                           int var15 = -var3;
                           var13 = (
                                 Math.max((1523498110) + (-1027009016), 1354936068)
                                    ^ -963699968
                              )
                              + (-132558748)
                              + -192171578;

                           label156:
                           while (true) {
                              switch (var13) {
                                 case -2098022866:
                                 default:
                                    if (var15 <= var3) {
                                       var13 = 1539693440;
                                       var13 = jj.iP(var13, 2063913968);
                                    } else {
                                       var13 = 33887959;
                                       var13 = jj.iO(var13, 140980468);
                                    }
                                    break;
                                 case -2098022865:
                                    int var16 = -var3;
                                    var13 = Math.max((214314883) / 6, -927844148)
                                          - (-1479013213)
                                       ^ -52103289;

                                    label154:
                                    while (true) {
                                       switch (var13) {
                                          case -1498673975:
                                             BlockPos var12 = var7.add(var15, var9, var16);
                                             if (!af(var12, var0)) {
                                                var13 = 887752219;
                                                var13 = jj.iU(var13, 596708553);
                                                break;
                                             } else {
                                                var13 = 1714279178
                                                   ^ -930419688
                                                   ^ 1630621291
                                                   ^ 349921094;

                                                while (true) {
                                                   switch (var13) {
                                                      case -615698883:
                                                         var8.add(var12);
                                                         var13 = 887752219;
                                                         var13 = jj.iX(var13, 1753972958);
                                                         continue label154;
                                                      case -615698882:
                                                         throw null;
                                                      case -615698881:
                                                      default:
                                                         if (!Z(var12, var1, var0)) {
                                                            var13 = 887752219;
                                                            var13 = jj.iV(var13, 834444560);
                                                            continue label154;
                                                         }

                                                         var13 = -271358695;
                                                         var13 = jj.iW(var13, -1712475389);
                                                   }
                                                }
                                             }
                                          case -1498673974:
                                             if (var9 == 0) {
                                                var13 = 1345543965 + -534236252 + 1984985615;
                                             } else {
                                                var13 = Math.max(-1606188835 * 48489927, -2119277316)
                                                   ^ 1377423362;
                                             }
                                             break;
                                          case -1498673973:
                                             var13 = Math.max(887752219, 2126556764) - (-669736560);
                                             break;
                                          case -1498673972:
                                             var16++;
                                             var13 = Math.max(214314883 / (6), -927844148)
                                                   - -1479013213
                                                ^ -52103289;
                                             break;
                                          case -1498673971:
                                             var15++;
                                             var13 = 1523498110;
                                             var13 = jj.iY(var13, 840415480);
                                             continue label156;
                                          case -1498673970:
                                             if (var15 == 0) {
                                                var13 = -952470845;
                                                var13 = jj.iS(var13, 665714154);
                                             } else {
                                                var13 = -1606188835;
                                                var13 = jj.iR(var13, 1234568045);
                                             }
                                             break;
                                          case -1498673969:
                                          default:
                                             if (var16 <= var3) {
                                                var13 = -382979411;
                                                var13 = jj.iQ(var13, 1796176686);
                                             } else {
                                                var13 = Math.max((-1918121671) + 835515518, -2028882555)
                                                   - (416067818);
                                             }
                                             break;
                                          case -1498673968:
                                             if (var16 == 0) {
                                                var13 = 1916904757;
                                                var13 = jj.iT(var13, 1587691316);
                                             } else {
                                                var13 = Math.max(
                                                      (-1606188835) * (48489927), -2119277316
                                                   )
                                                   ^ 1377423362;
                                             }
                                             break;
                                          case -1498673967:
                                             break label159;
                                       }
                                    }
                                 case -2098022864:
                                    break label159;
                                 case -2098022863:
                                    var9++;
                                    var13 = (1570786116) + (-1247050547) - -1609740615;
                                    continue label159;
                              }
                           }
                        case 1933476186:
                           var8.sort((var1x, var2x) -> Double.compare(var1x.getSquaredDistance(var7), var2x.getSquaredDistance(var7)));
                           ArrayList var14 = new ArrayList();
                           Iterator var10 = var8.iterator();
                           var13 = Math.max(-1500788943, -77047166) * (247034837)
                              + (1915485777)
                              + 798655199
                              - 296563081;

                           label127:
                           while (true) {
                              BlockPos var11;
                              switch (var13) {
                                 case 579273678:
                                    var11 = (BlockPos)var10.next();
                                    if (var14.size() >= var6) {
                                       var13 = 1222126294 * (-969853027)
                                          ^ 629946936
                                          ^ -644924291;
                                    } else {
                                       var13 = 1708450346
                                          + -1773776716
                                          - -253644950
                                          - (-495302154);
                                    }
                                    break;
                                 case 579273679:
                                    return List.copyOf(var14);
                                 case 579273680:
                                    KeyModifiers.normalize(2, -5398, -1);
                                    return null;
                                 case 579273681:
                                 default:
                                    if (var10.hasNext()) {
                                       var13 = -1399855740 / 2
                                          - 1168481765
                                          - (1847283983);
                                    } else {
                                       var13 = 376361784;
                                       var13 = jj.iZ(var13, 1319063662);
                                    }
                                    continue;
                              }

                              while (true) {
                                 switch (var13) {
                                    case 683620729:
                                       var13 = -1500788943;
                                       var13 = jj.je(var13, 628391499);
                                       continue label127;
                                    case 683620730:
                                       if (var2.test(var11)) {
                                          var13 = 1192896513;
                                          var13 = jj.jc(var13, 1257548681);
                                       } else {
                                          var13 = Math.max(
                                                -450512815 + (172107274),
                                                -807226019
                                             )
                                             - -962026270;
                                       }
                                       break;
                                    case 683620731:
                                    default:
                                       var13 = 376361784;
                                       var13 = jj.ja(var13, 1170537781);
                                       continue label127;
                                    case 683620732:
                                       var14.add(var11);
                                       var13 = 1755732715;
                                       var13 = jj.jd(var13, -1728728564);
                                       break;
                                    case 683620733:
                                       DamageUtils.model();
                                       uz.i(
                                          (boolean)((int)-97576464L ^ true),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("7cco4l2vgd2ij", 32) ^ 5315097108033210963L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("1g7h1f9710dok", 32) ^ 2877274021115737876L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("bac4rf3ss0hej", 32) ^ 774790079796233683L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("64jop2i2jdj64", 32) ^ -6743831391085605692L)
                                       );
                                    case 683620734:
                                       if (var2 != null) {
                                          var13 = -850170606;
                                          var13 = jj.jb(var13, -902117202);
                                       } else {
                                          var13 = (1192896513) * 360982789 - (1212228956)
                                             ^ 697496277;
                                       }
                                 }
                              }
                           }
                        case 1933476187:
                           break label159;
                     }
                  }

                  kk.d(
                     Double.longBitsToDouble(Long.parseUnsignedLong("238vpr45vof7a", 32) ^ 7035741753487146218L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("65pg9otpv9lei", 32) ^ -2515812589591276078L),
                     1,
                     0,
                     127,
                     0
                  );
                  ma.f(Long.parseUnsignedLong("83iih0889gb1f", 32) ^ -9094367428211102674L, 1, (boolean)((int)-416609997L ^ true));
                  return uC.e(2, 0);
               }
         }
      }
   }

   public static BlockPos Y(MinecraftClient var0) {
      return V(var0, null);
   }

   private static boolean Z(BlockPos var0, List<BlockPos> var1, MinecraftClient var2) {
      int var5 = -1360610959 - 1599812595;

      while (true) {
         switch (var5) {
            case 1334543742:
            default:
               if (var1 != null) {
                  var5 = -1545189853;
                  var5 = jj.fa(var5, 1689718203);
               } else {
                  var5 = -1932733811;
                  var5 = jj.eZ(var5, -851818195);
               }
               break;
            case 1334543743:
               if (var1.isEmpty()) {
                  var5 = -625252739 / (5) - -1459594293;
               } else {
                  var5 = 836670117;
                  var5 = jj.fb(var5, 1537144570);
               }
               break;
            case 1334543744:
               kx.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("co4bhpt7untmd", 32) ^ 8350080319334643405L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("enudg1du4gs94", 32) ^ 6055564737352593700L),
                  4,
                  -1,
                  0,
                  2
               );
               var5 = -1923422759
                  + (-968718825)
                  + 71608119
                  - 1907229862;
               break;
            case 1334543745:
               Iterator var3 = var1.iterator();
               var5 = -126598085;
               var5 = jj.fc(var5, 1973306685);

               label44:
               while (true) {
                  switch (var5) {
                     case 926953585:
                        throw null;
                     case 926953586:
                        return (boolean)(1);
                     case 926953587:
                     default:
                        if (var3.hasNext()) {
                           var5 = (715571288) * -408139407 ^ 886296236;
                        } else {
                           var5 = (1088146824 * -648332511 ^ -945776239)
                              - (108514658)
                              + -1576227141;
                        }
                        continue;
                     case 926953588:
                        BlockPos var4 = (BlockPos)var3.next();
                        if (ad(var0, var4, var2)) {
                           var5 = 291361418 - (688946427) ^ 1134231794;
                        } else {
                           var5 = (1911782227 ^ 575284522 ^ -476767911)
                                 * (-318822313)
                              ^ -1998618981;
                        }
                  }

                  while (true) {
                     switch (var5) {
                        case -1412016773:
                           var5 = (
                                 Math.max(-126598085, 657678088) - 1229187828
                                    ^ -750023670
                              )
                              + (681261141);
                           continue label44;
                        case -1412016772:
                           eT.z(10, 100, 10);
                           rp.g(7, -1);
                           var5 = (
                                    ((893902244) + (-793610983)) / (4)
                                       - 22527614
                                 )
                                 * (198112127)
                              ^ -2040428392;
                           break;
                        case -1412016771:
                        default:
                           return (boolean)(0);
                     }
                  }
               }
            case 1334543746:
               return (boolean)(1);
         }
      }
   }

   private static boolean aa(BlockPos var0, MinecraftClient var1, BlockPos var2) {
      int var10 = (-1365217902) / (7) - -1537116652;

      while (true) {
         Direction var10000;
         switch (var10) {
            case 1342085522:
               throw null;
            case 1342085523:
               var10000 = null;
               var10 = Math.max(-1671423502, -143414126) * (2068360107) + -1149807847
                  ^ -968625181;
               break;
            case 1342085524:
            default:
               if (var2 == null) {
                  var10 = 2084909069 - (-1926759744) + 1900159106
                     ^ 1593779662
                     ^ 1902045586;
               } else {
                  var10 = (1689778045 / (14) ^ -1252816297 ^ -2030000533)
                     - -446431122;
               }
               continue;
            case 1342085525:
               var10000 = ab(var0);
               var10 = -1671423502;
               var10 = jj.hm(var10, 611948883);
         }

         switch (var10) {
            case 1062399355:
               throw null;
            case 1062399356:
            default:
               Direction var3 = var10000;
               Direction[] var4 = Direction.values();
               int var5 = var4.length;
               int var6 = 0;
               var10 = -1994298695;
               var10 = jj.hn(var10, 1787288434);

               label72:
               while (true) {
                  BlockPos var8;
                  switch (var10) {
                     case -1234896352:
                        GuiSettings.SortMode.values();
                        eK.a();
                        return (boolean)jT.h(2, 1);
                     case -1234896351:
                        Direction var7 = var4[var6];
                        var8 = var0.offset(var7);
                        if (!uD.c(var0, var3, var2, var8)) {
                           var10 = -737606831;
                           var10 = jj.hq(var10, 876373750);
                        } else {
                           var10 = (159119875 ^ -1667207628 ^ 1888244482 ^ -43008192)
                              - 687911021;
                        }
                        break;
                     case -1234896350:
                     default:
                        if (var6 < var5) {
                           var10 = -155503441;
                           var10 = jj.hp(var10, 1120696973);
                        } else {
                           var10 = 1290986864;
                           var10 = jj.ho(var10, 995227817);
                        }
                        continue;
                     case -1234896349:
                        return (boolean)((int)-815177631L ^ true);
                  }

                  label70:
                  while (true) {
                     switch (var10) {
                        case -281556987:
                           var10 = ((1152681629) + 2039835898) / (6)
                              + (-72400328)
                              + (1986057382)
                              - (2011472409);
                           break;
                        case -281556986:
                           ey.A(
                              100,
                              1,
                              2,
                              1000,
                              Float.intBitsToFloat(-1082130432),
                              -1,
                              11,
                              1
                           );
                           qY.g();
                        case -281556983:
                           var6++;
                           var10 = Math.max(
                                 ((-1994298695) / 14 - 1469090947)
                                    * (1744779839),
                                 513457596
                              )
                              ^ -1459730530;
                           continue label72;
                        case -281556985:
                           BlockState var9 = var1.world.getBlockState(var8);
                           if (var9.isAir()) {
                              var10 = 1152681629;
                              var10 = jj.hu(var10, -933780824);
                              break;
                           } else {
                              var10 = 872742720;
                              var10 = jj.hv(var10, -239334165);

                              while (true) {
                                 switch (var10) {
                                    case 1972681479:
                                       var10 = (1152681629 + 2039835898) / 6
                                          + -72400328
                                          + 1986057382
                                          - 2011472409;
                                       continue label70;
                                    case 1972681480:
                                       pc.f(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("9se8qe5hvrf50", 32) ^ -2444581098420847456L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("12ap1ckedqe08", 32) ^ 5848805259230394376L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("7r3bfgdlbmpbn", 32) ^ 4443205117599769975L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fiq44p9hb0d6e", 32) ^ -4136410252965825330L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("97g1na3voem0f", 32) ^ -6039266279279863793L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("e8h8veta403sn", 32) ^ -2619653010871021673L)
                                       );
                                       kl.g(Double.longBitsToDouble(Long.parseUnsignedLong("cagi3ukl6fgu2", 32) ^ 8841203738739196866L), 1);
                                    case 1972681478:
                                    default:
                                       if (var9.isReplaceable()) {
                                          var10 = (
                                                   1355545381 * 1835043885 / 10
                                                      ^ -149027779
                                                )
                                                / 13
                                             + (1953162068);
                                       } else {
                                          var10 = Math.max(
                                                ((-258312714) + (-1257618642)) / 14,
                                                1231560956
                                             )
                                             - (-158152292)
                                             - (-582968233);
                                       }
                                       break;
                                    case 1972681481:
                                       return (boolean)(1);
                                 }
                              }
                           }
                        case -281556984:
                           if (!var1.world.isPosLoaded(var8)) {
                              var10 = -1343392297;
                              var10 = jj.ht(var10, 630343109);
                           } else {
                              var10 = -834337396;
                              var10 = jj.hs(var10, 465160617);
                           }
                           break;
                        case -281556982:
                        default:
                           var10 = 1152681629;
                           var10 = jj.hr(var10, 1383692579);
                     }
                  }
               }
         }
      }
   }

   private static Direction ab(BlockPos var0) {
      int var2 = 456601686 - (901563990) - 164335585;
      BlockState var1;

      var2 = switch (var2) {
         default -> {
            var1 = qY.l(var0);
            if (var1 != null) {
               yield (687971441 ^ -1594219632 ^ 707989362) / (10)
                  ^ -1455327659;
            } else {
               var2 = -768165329;
               yield jj.dv(var2, -721441613);
            }
         }
         case -609297888 -> throw null;
      };

      while (true) {
         Direction var10000;
         switch (var2) {
            case 1602630278:
               ol.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("41afr1er1uu0a", 32) ^ 9172138143835453450L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ajr8rvod35so", 32) ^ 6147247327411279768L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5hm6ajors05pv", 32) ^ 1800536731930335039L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("del373c6u4ki1", 32) ^ -7534408810696125887L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("54221mjkdk6i2", 32) ^ 7924155789614914114L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fq1ql942j3sgq", 32) ^ -4397952738995867110L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f4dcvv7gfl2s4", 32) ^ 5608564806530009988L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7qnf8uii3lv9q", 32) ^ -4418619521955594950L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ft941ao9j839", 32) ^ 4041175868966019177L),
                  8
               );
               vK.c(Double.longBitsToDouble(Long.parseUnsignedLong("9uk7bnuh82nth", 32) ^ 6879507639106101169L));
               return null;
            case 1602630279:
               var10000 = (Direction)var1.get(HopperBlock.FACING);
               var2 = 433080072;
               var2 = jj.dA(var2, -47944406);
               break;
            case 1602630280:
               var10000 = null;
               var2 = 433080072;
               var2 = jj.dB(var2, -1882588988);
               break;
            case 1602630281:
            default:
               if (var1.getBlock() instanceof HopperBlock) {
                  var2 = -181782327;
                  var2 = jj.dx(var2, 1267648734);
               } else {
                  var2 = -768165329;
                  var2 = jj.dw(var2, -1290866119);
               }
               continue;
            case 1602630282:
               if (var1.contains(HopperBlock.FACING)) {
                  var2 = -1350244815;
                  var2 = jj.dz(var2, -421188432);
               } else {
                  var2 = -768165329;
                  var2 = jj.dy(var2, 1389344104);
               }
               continue;
         }

         switch (var2) {
            case -1078857034:
               throw null;
            case -1078857033:
            default:
               return var10000;
         }
      }
   }

   private static boolean ac(BlockPos var0, int var1, MinecraftClient var2, qE var3) {
      int var6 = Math.max(-1831021777 - 1179986628, -98917185)
            / (12)
            * (1237342433)
         ^ -197885703;
      switch (var6) {
         case -744266394:
            Y.m(
               12,
               4,
               14,
               Double.longBitsToDouble(Long.parseUnsignedLong("aao3pfd50vf4i", 32) ^ -1926281170177246062L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c9u9dmvvuvc35", 32) ^ 356116113835143269L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fmatcpmbvd8d", 32) ^ 5187405040293229837L),
               Double.longBitsToDouble(Long.parseUnsignedLong("aok0ds7luqjm0", 32) ^ 1414145546971336384L)
            );
            hD.o(
               (boolean)((int)-1393275268L ^ true),
               (boolean)((int)-343483678L ^ true),
               (boolean)((int)-1903977311L ^ true),
               (boolean)(1),
               -1,
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(-1073741824),
               -1.0,
               (boolean)((int)1499624966L ^ true),
               (boolean)((int)-1535156061L ^ true)
            );
            return (boolean)((int)-2090076507L ^ true);
         case -744266393:
         default:
            int var4 = -1;
            var6 = -358305847 + (-1621728798);

            label53:
            while (true) {
               int var5;
               switch (var6) {
                  case -1980034646:
                     return (boolean)((int)485559371L ^ true);
                  case -1980034645:
                  default:
                     if (var4 <= 1) {
                        var6 = (
                              Math.max(
                                    1061508634 * (-645430307) - -901817865,
                                    -1600119465
                                 )
                                 ^ -627396733
                           )
                           - (-1845438901);
                     } else {
                        var6 = (Math.max(-1192495090, -1786652730) - -1202996555)
                              / 2
                           ^ -1985278202;
                     }
                     continue;
                  case -1980034644:
                     sR.r(
                        8,
                        2,
                        10,
                        13,
                        -1,
                        (boolean)((int)-1782156055L ^ true),
                        8,
                        16,
                        1000
                     );
                     var6 = Math.max(1193729164, -1358589228)
                        - 922608944
                        + (-1579311673);
                     continue;
                  case -1980034643:
                     var5 = -1;
                     var6 = 1172052975;
                     var6 = jj.hw(var6, 1679221268);
               }

               while (true) {
                  switch (var6) {
                     case 1307328256:
                        if (var4 == 0) {
                           var6 = -1048602734;
                           var6 = jj.hy(var6, 974869067);
                        } else {
                           var6 = Math.max(-1825188590, 1446421689) + (-1253207909)
                              ^ 1181223510;
                        }
                        break;
                     case 1307328257:
                        var5++;
                        var6 = 1172052975;
                        var6 = jj.hC(var6, 375196794);
                        break;
                     case 1307328258:
                        if (ag(var0.add(var4, var1, var5), var2, var3)) {
                           var6 = (1177624081 / 2 + -2039801384)
                                 * (1610748117)
                                 * (-2052341719)
                              ^ 223469160;
                        } else {
                           var6 = -118483372;
                           var6 = jj.hB(var6, -621534099);
                        }
                        break;
                     case 1307328259:
                        if (var5 == 0) {
                           var6 = 811038361;
                           var6 = jj.hA(var6, 2047917682);
                        } else {
                           var6 = -1825188590;
                           var6 = jj.hz(var6, 95094330);
                        }
                        break;
                     case 1307328260:
                     default:
                        if (var5 <= (1)) {
                           var6 = -1195249311;
                           var6 = jj.hx(var6, -2144800294);
                        } else {
                           var6 = (
                                 Math.max(1051559197, -196780635)
                                    ^ -1543123260
                                    ^ -74773686
                                    ^ 417833545
                              )
                              + (-735618005);
                        }
                        break;
                     case 1307328261:
                        var4++;
                        var6 = -1405630546;
                        var6 = jj.hD(var6, 858292745);
                        continue label53;
                     case 1307328262:
                        rp.e(
                           (boolean)(0),
                           (boolean)((int)1423757734L ^ true),
                           (boolean)((int)1821734435L ^ true),
                           (boolean)(0),
                           (boolean)((int)-171247445L ^ true),
                           (boolean)(0)
                        );
                        jI.g(
                           8,
                           1,
                           -8,
                           16,
                           12,
                           0
                        );
                     case 1307328264:
                        return (boolean)((int)196794307L ^ true);
                     case 1307328263:
                        var6 = -118483372 + 100804492 - 1440840177 + (-1529119982);
                  }
               }
            }
      }
   }

   private static boolean ad(BlockPos var0, BlockPos var1, MinecraftClient var2) {
      int var4 = -1250151962 * 1001555 + (-864975417);

      while (true) {
         switch (var4) {
            case 2117624665:
            default:
               Box var3 = new Box(
                  var0.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("d8qaf6rdvuc7g", 32) ^ -1467937430301136534L),
                  var0.getY(),
                  var0.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("f0tat6jfhpgt2", 32) ^ -3477688563745334728L),
                  var0.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("6qd8bb0ohqi7v", 32) ^ 5970808566440055141L),
                  var0.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("ee8c47mj9g20q", 32) ^ -2820017589955803945L),
                  var0.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("2nsgn1g7hkb90", 32) ^ 1448908478256231610L)
               );
               if (!var3.intersects(new Box(var1))) {
                  var4 = (-2113137819) - (1282018813) + (1153272945);
               } else {
                  var4 = (
                        771597219 * (940766881) + (-2132718651) - (244916110)
                           ^ 1768726038
                     )
                     - -1332963375;
               }

               while (true) {
                  switch (var4) {
                     case 2053083609:
                     default:
                        return (boolean)((int)1188166906L ^ true);
                     case 2053083610:
                        ReportOnce.counts();
                        tj.j(31, 64);
                        var4 = -412391600;
                        var4 = jj.g(var4, -67607851);
                        break;
                     case 2053083611:
                        return qY.z(var2, var1, var3);
                  }
               }
            case 2117624666:
               df.a();
               var4 = 1131444650;
               var4 = jj.f(var4, 328349715);
         }
      }
   }

   public static Vec3d ae(BlockPos var0, MinecraftClient var1) {
      int var4 = (-444087158 - (738165182)) / (7) * (941017989)
         + -420097899;

      while (true) {
         switch (var4) {
            case 1091188978:
            default:
               double var2 = tk.E(var1, var0);
               if (!Double.isFinite(var2)) {
                  var4 = Math.max(1850717041, -772843327)
                        / 16
                        / (5)
                     + (367450055);
               } else {
                  var4 = Math.max(
                        1385965864 / 4, -1148940739
                     )
                     ^ 65068185;
               }

               while (true) {
                  switch (var4) {
                     case 390584019:
                        return new Vec3d(
                           var0.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("3h2kohv6e73ql", 32) ^ 534407249182035797L),
                           var2 + Double.longBitsToDouble(Long.parseUnsignedLong("ekdjlj9a1bqhv", 32) ^ -3040037366217720877L),
                           var0.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("b4usmpscdpi2f", 32) ^ -8242828876752041905L)
                        );
                     case 390584020:
                        uL.l(5, -1);
                        my.F(
                           255,
                           -1,
                           7,
                           31,
                           2,
                           -1,
                           2
                        );
                     case 390584018:
                     default:
                        var2 = var0.getY();
                        var4 = Math.max(
                              1385965864 / (4), -1148940739
                           )
                           ^ 65068185;
                  }
               }
            case 1091188979:
               kz.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("87bu0co951da", 32) ^ 4318246169883084202L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b1v9ogcke68ec", 32) ^ 1089088820871373260L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dabekb5sli6fv", 32) ^ -1522827618228299265L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b8235vo6r4i3u", 32) ^ -862327186815563650L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9oo9c2rfsqm5", 32) ^ 4963821525284055749L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("29obibpa15n2j", 32) ^ 7269217023015705683L)
               );
               ll.values();
               var4 = 1376516675 / 8 * (264836029) ^ -491431308;
         }
      }
   }

   private static boolean af(BlockPos var0, MinecraftClient var1) {
      return ah(var0, var1);
   }

   private static boolean ag(BlockPos var0, MinecraftClient var1, qE var2) {
      int var3 = Math.max(-2021952856 + 999410036, 2139655175) * 402454907
         ^ 334114092;

      boolean var10000;
      label20:
      while (true) {
         switch (var3) {
            case -1655161999:
            default:
               if (var2 == null) {
                  var3 = -1724217356;
                  var3 = jj.iy(var3, -2140265583);
               } else {
                  var3 = Math.max(
                        Math.max(
                           1848799089 * -750346353 * -2001871419, -1187619428
                        ),
                        1627121809
                     )
                     - (-1012683491);
               }
               break;
            case -1655161998:
               var10000 = ah(var0, var1);
               var3 = (1503027502) + (1311907985) - 204942344 + -1378655480;
               break label20;
            case -1655161997:
               ki.b(Float.intBitsToFloat(-1082130432));
               sR.r(
                  0,
                  1,
                  2,
                  1,
                  1,
                  (boolean)((int)1990597120L ^ true),
                  3,
                  0,
                  2
               );
               var3 = -595179438;
               var3 = jj.ix(var3, -1930831498);
               break;
            case -1655161996:
               var10000 = var2.a(var0, var1);
               var3 = 1503027502;
               var3 = jj.iz(var3, 409305356);
               break label20;
         }
      }

      switch (var3) {
         case 1231337663:
         default:
            return var10000;
         case 1231337664:
            ct.m(-1, 1);
            ly.a();
            return GrimExperimentalContract.predictedIdAirborne();
      }
   }

   private static boolean ah(BlockPos var0, MinecraftClient var1) {
      int var2 = 513977893;
      var2 = jj.j(var2, 1948681496);

      while (true) {
         switch (var2) {
            case -41690588:
               return lh.g(var1.world, var0);
            case -41690587:
               return (boolean)(0);
            case -41690586:
               if (!var1.world.isPosLoaded(var0)) {
                  var2 = -1206766994;
                  var2 = jj.i(var2, 1082144871);
               } else {
                  var2 = 93118330;
                  var2 = jj.h(var2, -1154519568);
               }
               break;
            case -41690585:
            default:
               if (var1.world != null) {
                  var2 = ((1005896944) + (-67235214) ^ -309529622 ^ -1987533399)
                     + 1040806453
                     + (1803806416);
               } else {
                  var2 = -1206766994 * -6360007 / (2) ^ -24980710;
               }
               break;
            case -41690584:
               dt.k(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1082130432));
               return (boolean)((int)274900073L ^ true);
         }
      }
   }

}
