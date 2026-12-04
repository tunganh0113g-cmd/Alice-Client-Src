package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.gui.theme.GuiThemes;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.Rotations;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class kq {
   public static final double a = 0.03;
   public static final double b = 0.8;
   private static final Direction[] c = Direction.values();
   private static final double[] d;
   private static final double e = 0.6;
   private static final int[][] f;
private kq() {
   }

   public static boolean a(MinecraftClient var0, BlockPos var1) {
      int var2 = Math.max(-754075489 ^ -237377903 ^ 1078208188, 1996212481)
         - 27523041
         + 927963717;

      int var10000;
      label20:
      while (true) {
         switch (var2) {
            case -1398314139:
            default:
               if (!Block.isShapeFullCube(var0.world.getBlockState(var1).getOutlineShape(var0.world, var1))) {
                  var2 = -2020431956;
                  var2 = W.eB(var2, -470003120);
               } else {
                  var2 = -680277621;
                  var2 = W.eA(var2, -1013159278);
               }
               break;
            case -1398314138:
               var10000 = 0;
               var2 = 689741094;
               var2 = W.eD(var2, 1699006919);
               break label20;
            case -1398314137:
               oX.i(
                  -1,
                  64,
                  0,
                  1,
                  16,
                  -7
               );
               lO.i(-1, (boolean)(0), 9, 2);
            case -1398314140:
               var10000 = 1;
               var2 = 689741094;
               var2 = W.eC(var2, 1123132248);
               break label20;
         }
      }

      switch (var2) {
         case 1356986674:
            qk.j(Double.longBitsToDouble(Long.parseUnsignedLong("4ins8v4rtkt8h", 32) ^ 5287095091521549585L));
            vI.values();
         case 1356986673:
         default:
            return (boolean)var10000;
      }
   }

   public static BlockPos b(MinecraftClient var0, BlockPos var1, Predicate<BlockPos> var2) {
      int var3 = 1909126763;
      var3 = W.eG(var3, 1578706094);

      while (true) {
         switch (var3) {
            case -409903907:
               if (var1 == null) {
                  var3 = 1371546717 / 10 - (179209269) - (367849306);
               } else {
                  var3 = (453462279) - -1676082436 + (1755518676);
               }
               break;
            case -409903906:
               GrimExperimentalContract.inventoryAfterAction();
               vE.j(15, 64, 2);
               var3 = 1566686362;
               var3 = W.eE(var3, 850077240);
               break;
            case -409903905:
               return c(new lp(var0), var1, var2);
            case -409903904:
               return null;
            case -409903903:
            default:
               if (var0 != null) {
                  var3 = (-869390816 * -976381071 ^ 212546221) + (-1311615403);
               } else {
                  var3 = 1371546717;
                  var3 = W.eF(var3, -1389792073);
               }
               break;
            case -409903902:
               if (var0.world != null) {
                  var3 = Math.max(
                        -330221164 * (2084247953) * (-1889498421) - 624592089,
                        633792193
                     )
                     - (1043696100);
               } else {
                  var3 = (1371546717) / 10 - 179209269 - (367849306);
               }
         }
      }
   }

   public static BlockPos c(cC var0, BlockPos var1, Predicate<BlockPos> var2) {
      int var9 = Math.max(-1940052095 - 671620771, -1709491470) + (461780412);
      switch (var9) {
         case 2145074842:
         default:
            BlockPos var3 = null;
            Direction[] var4 = Direction.values();
            int var5 = var4.length;
            int var6 = 0;
            var9 = -500715568;
            var9 = W.eH(var9, -802848347);

            label57:
            while (true) {
               BlockPos var8;
               switch (var9) {
                  case -1781727627:
                     throw null;
                  case -1781727626:
                     return var3;
                  case -1781727625:
                  default:
                     if (var6 < var5) {
                        var9 = -58745037;
                        var9 = W.eJ(var9, -1316098718);
                     } else {
                        var9 = 411286356;
                        var9 = W.eI(var9, 609396888);
                     }
                     continue;
                  case -1781727624:
                     Direction var7 = var4[var6];
                     var8 = var1.offset(var7);
                     if (!var0.loaded(var8)) {
                        var9 = 392076630;
                        var9 = W.eL(var9, 1841336088);
                     } else {
                        var9 = -937819014;
                        var9 = W.eK(var9, -82700661);
                     }
               }

               while (true) {
                  switch (var9) {
                     case -359345226:
                        var9 = -1273907222;
                        var9 = W.eM(var9, -1100831733);
                        break;
                     case -359345225:
                        if (var2 != null) {
                           var9 = Math.max(-1909317393, 262424697) + -621769918;
                        } else {
                           var9 = -963642980;
                           var9 = W.eP(var9, -2042859451);
                        }
                        break;
                     case -359345224:
                        var3 = var8.toImmutable();
                        var9 = -1273907222;
                        var9 = W.eS(var9, -779395563);
                        break;
                     case -359345223:
                        var6++;
                        var9 = Math.max(-500715568, 230195676) - 2011923301;
                        continue label57;
                     case -359345222:
                        if (!var0.support(var8)) {
                           var9 = -1161673383 ^ -112866620 ^ -1458349013;
                        } else {
                           var9 = (179139712 - (-570424485) ^ 851384040)
                                 / (6)
                                 / (6)
                              ^ -364835957;
                        }
                        break;
                     case -359345220:
                        if (var3 == null) {
                           var9 = -2074747844;
                           var9 = W.eO(var9, -1176965386);
                        } else {
                           var9 = -1829924887;
                           var9 = W.eN(var9, 2096046201);
                        }
                        break;
                     case -359345219:
                        az.i(
                           1,
                           1,
                           2,
                           10,
                           2
                        );
                        az.f(
                           100,
                           12,
                           7739,
                           0,
                           0
                        );
                     case -359345221:
                        if (!var2.test(var8)) {
                           var9 = -1829924887;
                           var9 = W.eR(var9, 901752524);
                        } else {
                           var9 = -963642980;
                           var9 = W.eQ(var9, -640140132);
                        }
                        break;
                     case -359345218:
                        return null;
                     case -359345217:
                     default:
                        return null;
                  }
               }
            }
         case 2145074843:
            return pa.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("7171gm044hc7k", 32) ^ -5726273393590226700L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2uskjc0sr4cll", 32) ^ 8010658403702682293L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dorlt2vd5d6ve", 32) ^ 7178382766220155886L)
            );
      }
   }

   public static Vec3d d(MinecraftClient var0, BlockPos var1) {
      int var5 = 1886806681;
      var5 = W.fh(var5, 138679177);

      while (true) {
         switch (var5) {
            case 1179431967:
               iB.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3odt5fv1hml5d", 32) ^ 8950804752574928045L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("33jhoheo70mj0", 32) ^ 1021816338071444064L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8hcf86cid7806", 32) ^ -8596834907314741242L)
               );
               eJ.d(Float.intBitsToFloat(-1082130432), (boolean)(1), (boolean)((int)86384998L ^ true));
               var5 = -1899656238 - (613584130);
               break;
            case 1179431968:
            default:
               bJ var2 = R.c(var0);
               if (var2 == null) {
                  var5 = -2137757426;
                  var5 = W.fd(var5, 2122128486);
               } else {
                  var5 = 1611156359;
                  var5 = W.fc(var5, -156983998);
               }

               switch (var5) {
                  case -1492160989:
                     Iterator var3 = var2.l(
                           var1.getX(), var1.getZ(), var1.getY() - (1), var1.getY() + 1
                        )
                        .iterator();
                     var5 = -1218373965;
                     var5 = W.fe(var5, -914792489);

                     label43:
                     while (true) {
                        dL var4;
                        switch (var5) {
                           case -2084725528:
                           default:
                              if (var3.hasNext()) {
                                 var5 = -1594760216;
                                 var5 = W.ff(var5, 2028314010);
                              } else {
                                 var5 = Math.max(
                                       Math.max(2056617066 / (4), -1088809419)
                                          ^ 1852084492,
                                       1622705113
                                    )
                                    + (318492373);
                              }
                              continue;
                           case -2084725527:
                              var4 = (dL)var3.next();
                              if (R.af(var0.world, var4).equals(var1)) {
                                 var5 = -525183937;
                                 var5 = W.fg(var5, -600488646);
                              } else {
                                 var5 = (
                                          Math.max((-299856535) + -362375153, 1908691727)
                                             - 629610872
                                       )
                                       / (5)
                                    ^ 230021054;
                              }
                              break;
                           case -2084725526:
                              throw null;
                           case -2084725525:
                              return null;
                        }

                        while (true) {
                           switch (var5) {
                              case 42640980:
                              default:
                                 return new Vec3d(var4.a(), var4.f(), var4.b());
                              case 42640981:
                                 var5 = (
                                       Math.max(
                                             2109276881 + -292266492,
                                             391182743
                                          )
                                          ^ 2034422482
                                    )
                                    + (1856891617);
                                 continue label43;
                              case 42640982:
                                 cw.f(
                                    11,
                                    -1,
                                    0,
                                    2,
                                    4,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("43mm091tvffm0", 32) ^ 9091290215350779584L),
                                    -1
                                 );
                                 ey.e(100, Float.intBitsToFloat(1065353216));
                                 var5 = 372923076;
                                 var5 = W.fb(var5, -1378519872);
                           }
                        }
                     }
                  case -1492160988:
                     BetterChatBridge.failureCount();
                     ey.p(1);
                     return pa.l(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1090519040));
                  case -1492160987:
                  default:
                     return null;
               }
         }
      }
   }

   public static boolean e(double var0, int var2, double var3) {
      int var8 = ((-1666551350 + (-1657162828)) / (15) ^ 307934248)
         + (1904388987);
      Boolean var5;
      switch (var8) {
         case -2096537134:
         default:
            var5 = tM.e(var0, var2, var3);
            if (var5 != null) {
               var8 = Math.max(Math.max(1805459156, 2119519941), -1618995748) - (-1069485707);
            } else {
               var8 = (2006005361 - -812518912 ^ -615052342) - -1097600403;
            }
            break;
         case -2096537133:
            return (boolean)(0);
      }

      while (true) {
         switch (var8) {
            case -1105961652:
               nq.p(
                  false,
                  -1,
                  12,
                  -1,
                  -1,
                  1,
                  2,
                  (boolean)(1),
                  (boolean)((int)-36120204L ^ true),
                  0,
                  0,
                  1000,
                  -1,
                  -5,
                  2,
                  Long.parseUnsignedLong("74ehqq9i2h6vk", 32) ^ -8230955944270928885L,
                  Long.parseUnsignedLong("cv2fcflggcl8s", 32) ^ 3492000012806236902L
               );
               var8 = Math.max(-346604615 * (-1835538941) ^ 1915320259, -156772783)
                  ^ -14294888
                  ^ 2053077455;
               break;
            case -1105961651:
               double var6 = var0 - var2;
               if (Math.abs(var6) <= Double.longBitsToDouble(Long.parseUnsignedLong("6vk0tqql1sn29", 32) ^ 5792868510613915698L)) {
                  var8 = -821471315 + 1192621199 ^ -1029221522;
               } else {
                  var8 = 113788273;
                  var8 = W.ek(var8, -1989235949);
               }

               while (true) {
                  int var10000;
                  switch (var8) {
                     case -726130866:
                        if (var6 > Double.longBitsToDouble(Long.parseUnsignedLong("bnoueefb6m8t6", 32) ^ -8910454796125390883L)) {
                           var8 = (Math.max(469817228, -1831644911) - -1012763075)
                                 / (14)
                              ^ -755499727;
                        } else {
                           var8 = 791791322;
                           var8 = W.el(var8, 1798902248);
                        }
                        continue;
                     case -726130865:
                        var10000 = 1;
                        var8 = 941153910 + 977159479 + 608121229 ^ -1973279381;
                        break;
                     case -726130864:
                        if (var6 <= Math.min(Double.longBitsToDouble(Long.parseUnsignedLong("3mkkj311k8fqm", 32) ^ 338227555460385893L), var3)) {
                           var8 = 1631602662;
                           var8 = W.em(var8, 1012169825);
                        } else {
                           var8 = 791791322 - (-1023128545) - -1753916568;
                        }
                        continue;
                     case -726130863:
                        bi.B(
                           100,
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("9fge0lfc8hqot", 32) ^ -6327064157174043875L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7qfo7p3k88vbj", 32) ^ 9024940737749613939L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6rcn3nm6vrsb", 32) ^ 4858705727779237771L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cpgfs9fb3c2a9", 32) ^ 8296189391239776585L),
                           0.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("7sgbeniai0ved", 32) ^ 9097674478499954125L)
                        );
                        ua.r(Double.longBitsToDouble(Long.parseUnsignedLong("31sd3frd08ptd", 32) ^ 1081325150764558253L), 1.0);
                        return (boolean)((int)575699569L ^ true);
                     case -726130862:
                     default:
                        return (boolean)((int)-1697131908L ^ true);
                     case -726130861:
                        var10000 = 0;
                        var8 = 941153910 + 977159479 + 608121229 ^ -1973279381;
                  }

                  switch (var8) {
                     case 485781584:
                        return (boolean)(1);
                     case 485781585:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -1105961650:
               if (!Double.isFinite(var0)) {
                  var8 = -900216312;
                  var8 = W.ej(var8, 1038687622);
               } else {
                  var8 = (395173922 - (-1010626996)) / 11 - 2133632397
                     ^ 912601291;
               }
               break;
            case -1105961649:
               return (boolean)((int)-1661496699L ^ true);
            case -1105961648:
            default:
               return var5;
         }
      }
   }

   public static List<bE> f(MinecraftClient var0, BlockPos var1, BlockPos var2, double var3, Predicate<BlockPos> var5, boolean var6) {
      int var8 = -219371258 * (1367757815) * (1679562847)
         + (-629082708)
         + -174643758;

      while (true) {
         switch (var8) {
            case 1435340916:
            default:
               if (var0 != null) {
                  var8 = Math.max(
                        (-689804993) / (5) + 1135200506 + (-1954394459),
                        54220848
                     )
                     - -1381120071;
               } else {
                  var8 = 76574450;
                  var8 = W.aE(var8, -467418983);
               }
               break;
            case 1435340917:
               if (var1 == null) {
                  var8 = 76574450;
                  var8 = W.aJ(var8, 861574933);
               } else {
                  var8 = -30231864;
                  var8 = W.aI(var8, 908724737);
               }
               break;
            case 1435340918:
               if (var0.player != null) {
                  var8 = -2042743952;
                  var8 = W.aH(var8, 1329447331);
               } else {
                  var8 = 76574450;
                  var8 = W.aG(var8, -867464134);
               }
               break;
            case 1435340919:
               if (var0.world != null) {
                  var8 = (405014251 + 570893903 ^ 307241764) - (-756187736);
               } else {
                  var8 = 76574450;
                  var8 = W.aF(var8, 614078283);
               }
               break;
            case 1435340920:
               lp var7 = new lp(var0);
               return h(var7, var1, var2, var3, var5, var6, var0.player.getEntityPos(), var1x -> R.af(var0.world, var1x));
            case 1435340921:
               return List.of();
            case 1435340922:
               throw null;
         }
      }
   }

   public static List<bE> g(MinecraftClient var0, BlockPos var1, BlockPos var2, double var3, Predicate<BlockPos> var5, boolean var6, double var7) {
      int var9 = 1356145136 + (-797584016) + 341599927;

      while (true) {
         switch (var9) {
            case 900161040:
               if (var1 != null) {
                  var9 = (
                        -1330195265 - -1700838729 - (1221104428) + (-2141738256)
                           ^ -681068228
                     )
                     - 1696183004;
               } else {
                  var9 = 863175917;
                  var9 = W.cL(var9, 2020675887);
               }
               break;
            case 900161041:
               if (var0.player != null) {
                  var9 = Math.max(
                        -791234547 ^ 539216673 ^ 2082771984 ^ 274616862,
                        -254917929
                     )
                     - -1155078969;
               } else {
                  var9 = 863175917;
                  var9 = W.cK(var9, 749328648);
               }
               break;
            case 900161042:
               pI.d(
                  3,
                  12,
                  (boolean)((int)-2102768744L ^ true),
                  (boolean)((int)541958522L ^ true),
                  2
               );
            case 900161046:
               if (var0.world != null) {
                  var9 = Math.max(
                        Math.max((-1273602474) - 217661344, 1419114674),
                        1782584127
                     )
                     - 882423086;
               } else {
                  var9 = (863175917) * (1413922115) / 10
                     + -689376451
                     + 961273425
                     + 415958484;
               }
               break;
            case 900161043:
               return i(new lp(var0), var1, var2, var3, var5, var6, var0.player.getEntityPos(), var1x -> R.af(var0.world, var1x), var7);
            case 900161044:
               if (!Double.isFinite(var7)) {
                  var9 = 863175917;
                  var9 = W.cM(var9, -818252489);
               } else {
                  var9 = (-1301198962) / (3) ^ 355942117 ^ -961174925;
               }
               break;
            case 900161045:
               return List.of();
            case 900161047:
            default:
               if (var0 != null) {
                  var9 = -1957940531 ^ 1208202981 ^ -152511938;
               } else {
                  var9 = (863175917) * (1413922115) / (10)
                     + -689376451
                     + (961273425)
                     + (415958484);
               }
         }
      }
   }

   public static List<bE> h(cC var0, BlockPos var1, BlockPos var2, double var3, Predicate<BlockPos> var5, boolean var6, Vec3d var7, Function<dL, BlockPos> var8) {
      return j(var0, var1, var2, var3, var5, var6, var7, var8, null);
   }

   public static List<bE> i(
      cC var0, BlockPos var1, BlockPos var2, double var3, Predicate<BlockPos> var5, boolean var6, Vec3d var7, Function<dL, BlockPos> var8, double var9
   ) {
      int var11 = (973648269) / (11) * (-497135683) ^ -2015384234;

      while (true) {
         switch (var11) {
            case 396019643:
               lo.w(-1);
            case 396019646:
               return List.of();
            case 396019644:
               return j(var0, var1, var2, var3, var5, var6, var7, var8, var9);
            case 396019645:
         }

         if (!Double.isFinite(var9)) {
            var11 = 924624736;
            var11 = W.ct(var11, 1678815637);
         } else {
            var11 = 1308932017;
            var11 = W.cs(var11, -333479691);
         }
      }
   }

   private static List<bE> j(
      cC var0, BlockPos var1, BlockPos var2, double var3, Predicate<BlockPos> var5, boolean var6, Vec3d var7, Function<dL, BlockPos> var8, Double var9
   ) {
      return k(var0, var1, var2, var3, var5, var6, var7, var8, var9, 0, 169);
   }

   private static List<bE> k(
      cC var0,
      BlockPos var1,
      BlockPos var2,
      double var3,
      Predicate<BlockPos> var5,
      boolean var6,
      Vec3d var7,
      Function<dL, BlockPos> var8,
      Double var9,
      int var10,
      int var11
   ) {
      int var38 = -1174282213 * (-181933171) ^ 1245053812 ^ 1627486008;

      while (true) {
         switch (var38) {
            case 233390995:
            default:
               if (var3 > Double.longBitsToDouble(Long.parseUnsignedLong("5fdm6kkou0ia9", 32) ^ 6320457539869755721L)) {
                  var38 = Math.max(-95484681, 1364388859)
                     ^ 1836741324
                     ^ 834788000;
               } else {
                  var38 = 1123234075 / (13) - -985259980 + 103321699 ^ 1273075192;
               }
               break;
            case 233390997:
               ArrayList var12 = new ArrayList();
               Direction[] var13 = Direction.values();
               int var14 = var13.length;
               int var15 = 0;
               var38 = 43370333;
               var38 = W.D(var38, 964512257);

               label439:
               while (true) {
                  BlockPos var17;
                  switch (var38) {
                     case 1712907632:
                        return List.of();
                     case 1712907633:
                        if (var12.isEmpty()) {
                           var38 = 953162012;
                           var38 = W.ah(var38, -661396163);
                        } else {
                           var38 = (
                                 617035049 - -1722672135 + 151563999
                                    ^ -1738570279
                              )
                              + 1509332892;
                        }
                        continue;
                     case 1712907634:
                        bJ var39 = var0.geometry();
                        if (var39 == null) {
                           var38 = -1606715342;
                           var38 = W.ai(var38, -694209242);
                        } else {
                           var38 = (-692916238 + -698816641 ^ -665243529)
                              + -945824995;
                        }

                        L var40;
                        uO var41;
                        switch (var38) {
                           case 1022542369:
                              jE.e(
                                 1,
                                 1,
                                 1,
                                 -1,
                                 -1
                              );
                           case 1022542371:
                              var40 = new L();
                              var41 = new uO(var0, var39, var40);
                              if (var6) {
                                 var38 = Math.max(-1637378619 - (-1254375000), -1461121686)
                                       * -1444774559
                                    + (311984175);
                              } else {
                                 var38 = -577486065;
                                 var38 = W.aj(var38, -1835260333);
                              }
                              break;
                           case 1022542370:
                           default:
                              return List.of();
                        }

                        label414:
                        while (true) {
                           int var10000;
                           switch (var38) {
                              case 962594858:
                                 var10000 = 1;
                                 var38 = Math.max(
                                       (-1662580166 / 9 ^ -611802381) / (4),
                                       -1805291655
                                    )
                                    - 1050300201;
                                 break;
                              case 962594859:
                                 var10000 = 0;
                                 var38 = Math.max(
                                       (-1662580166 / (9) ^ -611802381)
                                          / 4,
                                       -1805291655
                                    )
                                    - 1050300201;
                                 break;
                              case 962594860:
                              default:
                                 if (c(var41, var1, var5) != null) {
                                    var38 = (
                                             (258466014 + (1769188765) ^ 510390244)
                                                - 21277437
                                          )
                                          * -474655765
                                       ^ -171891556;
                                 } else {
                                    var38 = -577486065;
                                    var38 = W.ak(var38, -251133475);
                                 }
                                 continue;
                              case 962594861:
                                 break label414;
                           }

                           while (true) {
                              switch (var38) {
                                 case -851241196:
                                 default:
                                    int var42 = var10000;
                                    ArrayList var43 = new ArrayList();
                                    Iterator var18 = var12.iterator();
                                    var38 = 926962606;
                                    var38 = W.al(var38, -1884801054);

                                    label405:
                                    while (true) {
                                       BlockPos var45;
                                       VoxelShape var46;
                                       switch (var38) {
                                          case 970321925:
                                             return List.of();
                                          case 970321926:
                                          default:
                                             if (var18.hasNext()) {
                                                var38 = (-372114783 - 2115526591 + 2130707602)
                                                      / 5
                                                   + 1041708681;
                                             } else {
                                                var38 = 203200838 / (7)
                                                   ^ -319726832
                                                   ^ -727819702;
                                             }
                                             continue;
                                          case 970321927:
                                             var45 = (BlockPos)var18.next();
                                             var46 = var41.outline(var45);
                                             if (!var46.isEmpty()) {
                                                var38 = (709347512) + 1525038598 - -829186645
                                                   ^ 806915568;
                                             } else {
                                                var38 = Math.max(-1059225912, 1994719133)
                                                   - (316101935)
                                                   - 2039065165
                                                   - (1677794109);
                                             }
                                             break;
                                          case 970321928:
                                             ArrayList var44 = new ArrayList();
                                             bJ var19 = var39.a(var5);
                                             uO var20 = new uO(var0, var19, var40);
                                             if (var9 == null) {
                                                var38 = -1793163147;
                                                var38 = W.ap(var38, 872795708);
                                             } else {
                                                var38 = -438949460 / 7 / (3)
                                                   ^ -771737225;
                                             }

                                             double var132;
                                             switch (var38) {
                                                case 750860121:
                                                   return gQ.l();
                                                case 750860122:
                                                   var132 = var9;
                                                   var38 = -905340358;
                                                   var38 = W.aq(var38, -1208736871);
                                                   break;
                                                case 750860123:
                                                default:
                                                   var132 = var1.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("3fcmq9k66tcen", 32) ^ 595278125222244823L);
                                                   var38 = Math.max(
                                                         -905340358 - -429478228 ^ 635758171,
                                                         -1090819775
                                                      )
                                                      ^ 1566011640;
                                             }

                                             double var21;

                                             var38 = switch (var38) {
                                                default -> {
                                                   var21 = var132;
                                                   if (var42 != 0) {
                                                      yield (768564651) / (2) ^ -1163594580;
                                                   } else {
                                                      var38 = -1723211976;
                                                      yield W.ar(var38, 1156914032);
                                                   }
                                                }
                                                case -1693352658 -> throw null;
                                             };

                                             double var10001;
                                             label392:
                                             while (true) {
                                                switch (var38) {
                                                   case -1404872073:
                                                      GuiThemes.current();
                                                      var38 = (
                                                               Math.max(2065118264, 455058492)
                                                                  + 992333582
                                                                  + 1351064732
                                                            )
                                                            / (16)
                                                         + 1828341063;
                                                      break;
                                                   case -1404872072:
                                                      var10001 = Double.longBitsToDouble(Long.parseUnsignedLong("bdb9738dcg7ka", 32) ^ -5283523794763768182L);
                                                      var38 = 1664769117;
                                                      var38 = W.at(var38, -99934968);
                                                      break label392;
                                                   case -1404872071:
                                                   default:
                                                      var10001 = 0.8;
                                                      var38 = 1664769117;
                                                      var38 = W.as(var38, -248397127);
                                                      break label392;
                                                }
                                             }

                                             while (true) {
                                                switch (var38) {
                                                   case -1466101657:
                                                      pq.w(Double.longBitsToDouble(Long.parseUnsignedLong("ac4lnt0pff5hk", 32) ^ -1868228687489952204L));
                                                      lO.g(16);
                                                      var38 = 1762662779 * (387136035) - (1100977515);
                                                      break;
                                                   case -1466101656:
                                                   default:
                                                      double var23 = var3 + var10001;
                                                      double[] var25 = m(var43);
                                                      int var137 = var1.getX();
                                                      int var10002 = var1.getY();
                                                      int var10003 = var1.getZ();
                                                      if (var9 != null) {
                                                         var38 = Math.max(
                                                               Math.max(-630477699, 718451518)
                                                                  * -1183180457,
                                                               -2008051289
                                                            )
                                                            - -2062111620
                                                            - 919738358;
                                                      } else {
                                                         var38 = 724962264;
                                                         var38 = W.au(var38, -841669785);
                                                      }

                                                      int var10006;
                                                      switch (var38) {
                                                         case -1631636578:
                                                            sC.Z();
                                                            return gA.a();
                                                         case -1631636577:
                                                            var10006 = 0;
                                                            var38 = (
                                                                  Math.max(
                                                                        11954239 - -1718740177,
                                                                        -1310576929
                                                                     )
                                                                     ^ 193421930
                                                               )
                                                               + -1943724402;
                                                            break;
                                                         case -1631636576:
                                                         default:
                                                            var10006 = 1;
                                                            var38 = (
                                                                  Math.max(
                                                                        11954239 - (-1718740177),
                                                                        -1310576929
                                                                     )
                                                                     ^ 193421930
                                                               )
                                                               + -1943724402;
                                                      }

                                                      while (true) {
                                                         double var10007;
                                                         switch (var38) {
                                                            case -120304121:
                                                               var10007 = Double.longBitsToDouble(Long.parseUnsignedLong("6f4lbehph442p", 32) ^ 7463216049141452889L);
                                                               var38 = 182948692;
                                                               var38 = W.av(var38, 184115144);
                                                               break;
                                                            case -120304120:
                                                            default:
                                                               if (var9 == null) {
                                                                  var38 = 1976405740
                                                                     - -1967401835
                                                                     - (-230855600);
                                                               } else {
                                                                  var38 = 282024833 / (16)
                                                                     - (-788587349)
                                                                     + (743792265)
                                                                     - (1670310284);
                                                               }
                                                               continue;
                                                            case -120304119:
                                                               return null;
                                                            case -120304118:
                                                               var10007 = var9;
                                                               var38 = 182948692 * -246502819
                                                                  + (1950061770);
                                                         }

                                                         switch (var38) {
                                                            case 701096526:
                                                            default:
                                                               double[] var26 = tM.i(
                                                                  var25,
                                                                  var137,
                                                                  var10002,
                                                                  var10003,
                                                                  var3,
                                                                  (boolean)var42,
                                                                  (boolean)var10006,
                                                                  var10007,
                                                                  var10,
                                                                  var11
                                                               );
                                                               if (var26 != null) {
                                                                  var38 = 928303002
                                                                     - (-1273471936)
                                                                     + 1672255258
                                                                     + (-1142197939);
                                                               } else {
                                                                  var38 = 491002749;
                                                                  var38 = W.aw(var38, 469872145);
                                                               }

                                                               int var27;
                                                               label343:
                                                               switch (var38) {
                                                                  case -1563135041:
                                                                     var10000 = 6;
                                                                     var10001 = var3
                                                                        + Double.longBitsToDouble(Long.parseUnsignedLong("2jp0rdgct2jgk", 32) ^ 1593178519285878292L);
                                                                     if (var42 != 0) {
                                                                        var38 = 656528012;
                                                                        var38 = W.aC(var38, -2121185209);
                                                                     } else {
                                                                        var38 = Math.max(
                                                                              Math.max(-217929324, 1674800919)
                                                                                 ^ -2012952481,
                                                                              -876829926
                                                                           )
                                                                           - -1944435667;
                                                                     }

                                                                     double var139;
                                                                     switch (var38) {
                                                                        case 1606247193:
                                                                        default:
                                                                           var139 = 0.8;
                                                                           var38 = 2054104210;
                                                                           var38 = W.aD(var38, 32934049);
                                                                           break;
                                                                        case 1606247194:
                                                                           return null;
                                                                        case 1606247195:
                                                                           var139 = Double.longBitsToDouble(
                                                                              Long.parseUnsignedLong("f757ve4gnc3es", 32) ^ -894809564582113828L
                                                                           );
                                                                           var38 = Math.max(2054104210, -297113058)
                                                                              - -1899677915;
                                                                     }

                                                                     switch (var38) {
                                                                        case -341185171:
                                                                        default:
                                                                           var27 = Math.min(var10000, (int)Math.ceil(var10001 + var139));
                                                                           int var28 = var10;
                                                                           var38 = -390774155;
                                                                           var38 = W.E(var38, 843868550);

                                                                           label372:
                                                                           while (true) {
                                                                              switch (var38) {
                                                                                 case -761729442:
                                                                                 default:
                                                                                    if (var28 >= Math.min(169, var10 + var11)) {
                                                                                       var38 = 1135337787;
                                                                                       var38 = W.F(var38, 830236241);
                                                                                       break label343;
                                                                                    }

                                                                                    var38 = Math.max(1620627296, 2122629113)
                                                                                       + 1410608742;
                                                                                    break;
                                                                                 case -761729441:
                                                                                    int var29 = var28 / 13
                                                                                       - 6;
                                                                                    int var30 = var28 % 13
                                                                                       - (6);
                                                                                    if (Math.abs(var29) <= var27) {
                                                                                       var38 = 79313553;
                                                                                       var38 = W.G(var38, 321381577);
                                                                                    } else {
                                                                                       var38 = Math.max(
                                                                                                   -1881790395
                                                                                                      + (1202274703),
                                                                                                   -2041953615
                                                                                                )
                                                                                                / 14
                                                                                             + (-1187680033)
                                                                                          ^ 1536183270;
                                                                                    }

                                                                                    label369:
                                                                                    while (true) {
                                                                                       la var35;
                                                                                       la var36;
                                                                                       switch (var38) {
                                                                                          case -306145224:
                                                                                             iC.n(
                                                                                                0,
                                                                                                4,
                                                                                                1,
                                                                                                0
                                                                                             );
                                                                                             fI.l(
                                                                                                (boolean)(1),
                                                                                                (boolean)((int)1981091101L ^ true),
                                                                                                Long.parseUnsignedLong("7c3ccsfouicle", 32) ^ 8506610181816791726L,
                                                                                                Long.parseUnsignedLong("81rbiu516cd30", 32) ^ 9156536086847671199L,
                                                                                                Long.parseUnsignedLong("2dc1sknnmb34c", 32) ^ -2787794852726017165L
                                                                                             );
                                                                                          case -306145220:
                                                                                          default:
                                                                                             if (Math.abs(var30) > var27) {
                                                                                                var38 = -793963965;
                                                                                                var38 = W.H(var38, 619244503);
                                                                                             } else {
                                                                                                var38 = 526060575
                                                                                                      - (-1628756326)
                                                                                                   ^ 1840217532;
                                                                                             }
                                                                                             continue;
                                                                                          case -306145223:
                                                                                             double var31 = var1.getX() + var29 + 0.5;
                                                                                             double var33 = var1.getZ() + var30
                                                                                                + Double.longBitsToDouble(
                                                                                                   Long.parseUnsignedLong("cit6vp9njrvjj", 32) ^ -678671583283380621L
                                                                                                );
                                                                                             var35 = o(var43, var25, var31, var33, var23);
                                                                                             var36 = o(
                                                                                                var43,
                                                                                                var25,
                                                                                                var31,
                                                                                                var33,
                                                                                                var23
                                                                                                   + Math.sqrt(
                                                                                                         Double.longBitsToDouble(
                                                                                                            Long.parseUnsignedLong("2mkhihkbtkvib", 32)
                                                                                                               ^ 7733299091720535627L
                                                                                                         )
                                                                                                      )
                                                                                                      * Double.longBitsToDouble(
                                                                                                         Long.parseUnsignedLong("74hk4498l36a5", 32)
                                                                                                            ^ 5584901277280783951L
                                                                                                      )
                                                                                             );
                                                                                             if (var36 != null) {
                                                                                                var38 = 1682978795;
                                                                                                var38 = W.K(var38, -1399112271);
                                                                                             } else {
                                                                                                var38 = 1687083928;
                                                                                                var38 = W.J(var38, 1149966027);
                                                                                             }
                                                                                             break;
                                                                                          case -306145222:
                                                                                             var28++;
                                                                                             var38 = -390774155
                                                                                                   * 428126561
                                                                                                ^ 1059771351
                                                                                                ^ -582537508;
                                                                                             continue label372;
                                                                                          case -306145221:
                                                                                             var38 = -1881790395;
                                                                                             var38 = W.I(var38, -1166977839);
                                                                                             continue;
                                                                                       }

                                                                                       label364:
                                                                                       while (true) {
                                                                                          switch (var38) {
                                                                                             case -1713866691:
                                                                                                if (var21
                                                                                                   <= var36.b()
                                                                                                      + Double.longBitsToDouble(
                                                                                                         Long.parseUnsignedLong("3i3sq6tmr2sjo", 32)
                                                                                                            ^ 485228595306784259L
                                                                                                      )) {
                                                                                                   var38 = -1058114608;
                                                                                                   var38 = W.M(var38, 69990241);
                                                                                                } else {
                                                                                                   var38 = 1687083928;
                                                                                                   var38 = W.L(var38, -611692061);
                                                                                                }
                                                                                                break;
                                                                                             case -1713866690:
                                                                                             default:
                                                                                                if (var21
                                                                                                   >= var36.a()
                                                                                                      - Double.longBitsToDouble(
                                                                                                         Long.parseUnsignedLong("a5dku3j1qn9qc", 32)
                                                                                                            ^ -7132887082308619465L
                                                                                                      )) {
                                                                                                   var38 = Math.max(
                                                                                                         1314576501,
                                                                                                         -365976070
                                                                                                      )
                                                                                                      + 1266524104;
                                                                                                } else {
                                                                                                   var38 = (
                                                                                                         Math.max(
                                                                                                               (1687083928)
                                                                                                                  * (-1762918297),
                                                                                                               739963742
                                                                                                            )
                                                                                                            ^ 214577322
                                                                                                      )
                                                                                                      - -2030548044;
                                                                                                }
                                                                                                break;
                                                                                             case -1713866689:
                                                                                                var10000 = 1;
                                                                                                var38 = (
                                                                                                      Math.max(
                                                                                                            653127953,
                                                                                                            1546075856
                                                                                                         )
                                                                                                         ^ 913843455
                                                                                                   )
                                                                                                   - (1061026724);
                                                                                                break label364;
                                                                                             case -1713866688:
                                                                                                var10000 = 0;
                                                                                                var38 = 653127953;
                                                                                                var38 = W.N(var38, -1667702580);
                                                                                                break label364;
                                                                                             case -1713866687:
                                                                                                throw null;
                                                                                          }
                                                                                       }

                                                                                       int var37;

                                                                                       var38 = switch (var38) {
                                                                                          default -> {
                                                                                             var37 = var10000;
                                                                                             if (var35 != null) {
                                                                                                yield (
                                                                                                         (-475261562)
                                                                                                               * 1303949515
                                                                                                            + (1983440427)
                                                                                                      )
                                                                                                      / (4)
                                                                                                   - 1717474600;
                                                                                             } else {
                                                                                                yield -991149715
                                                                                                      * (-735212979)
                                                                                                      / 3
                                                                                                      / (3)
                                                                                                   + -1798963016;
                                                                                             }
                                                                                          }
                                                                                          case 723590796 -> throw null;
                                                                                       };

                                                                                       while (true) {
                                                                                          switch (var38) {
                                                                                             case -1630277459:
                                                                                                var35 = null;
                                                                                                var38 = -991149715;
                                                                                                var38 = W.P(var38, -1975042191);
                                                                                                break;
                                                                                             case -1630277458:
                                                                                                var38 = -1881790395;
                                                                                                var38 = W.U(var38, -962412315);
                                                                                                continue label369;
                                                                                             case -1630277457:
                                                                                                var35 = new la(
                                                                                                   Math.max(var35.a(), var9 - 0.08),
                                                                                                   Math.min(var35.b(), var9 + 0.6)
                                                                                                );
                                                                                                if (var35.a() > var35.b()) {
                                                                                                   var38 = (-331038826)
                                                                                                      + (-1659817296)
                                                                                                      - (-352224958)
                                                                                                      + 8353705;
                                                                                                } else {
                                                                                                   var38 = -991149715;
                                                                                                   var38 = W.O(var38, 48521047);
                                                                                                }
                                                                                                break;
                                                                                             case -1630277456:
                                                                                                throw null;
                                                                                             case -1630277455:
                                                                                                if (var35 == null) {
                                                                                                   var38 = 817987159;
                                                                                                   var38 = W.R(var38, 1587590212);
                                                                                                } else {
                                                                                                   var38 = 422931203;
                                                                                                   var38 = W.Q(var38, 2036561253);
                                                                                                }
                                                                                                break;
                                                                                             case -1630277454:
                                                                                                if (var37 == 0) {
                                                                                                   var38 = -1754364799;
                                                                                                   var38 = W.T(var38, 516122921);
                                                                                                } else {
                                                                                                   var38 = 422931203;
                                                                                                   var38 = W.S(var38, -359042841);
                                                                                                }
                                                                                                break;
                                                                                             case -1630277453:
                                                                                             default:
                                                                                                if (var9 != null) {
                                                                                                   var38 = Math.max(
                                                                                                         436200190
                                                                                                               / (15)
                                                                                                            - (482725446),
                                                                                                         1261063467
                                                                                                      )
                                                                                                      + 1403626372;
                                                                                                } else {
                                                                                                   var38 = -991149715
                                                                                                         * -735212979
                                                                                                         / 3
                                                                                                         / 3
                                                                                                      + (-1798963016);
                                                                                                }
                                                                                                break;
                                                                                             case -1630277452:
                                                                                                l(
                                                                                                   var1,
                                                                                                   var2,
                                                                                                   var3,
                                                                                                   var5,
                                                                                                   var8,
                                                                                                   var9,
                                                                                                   var12,
                                                                                                   var39,
                                                                                                   var41,
                                                                                                   (boolean)var42,
                                                                                                   var43,
                                                                                                   var25,
                                                                                                   var44,
                                                                                                   var19,
                                                                                                   var20,
                                                                                                   var21,
                                                                                                   var23,
                                                                                                   var29,
                                                                                                   var30,
                                                                                                   var35,
                                                                                                   (boolean)var37
                                                                                                );
                                                                                                var38 = -1881790395;
                                                                                                var38 = W.V(var38, 497790494);
                                                                                                continue label369;
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 case -761729440:
                                                                                    break label414;
                                                                              }
                                                                           }
                                                                        case -341185170:
                                                                           throw null;
                                                                     }
                                                                  case -1563135040:
                                                                     throw null;
                                                                  case -1563135039:
                                                                  default:
                                                                     var27 = 0;
                                                                     var38 = -878999388
                                                                        - (1344965277)
                                                                        + 687177697;
                                                               }

                                                               label335:
                                                               while (true) {
                                                                  int var47;
                                                                  int var48;
                                                                  la var49;
                                                                  label326:
                                                                  switch (var38) {
                                                                     case -1536786968:
                                                                     default:
                                                                        if (var27 < var26.length) {
                                                                           var38 = 609493913;
                                                                           var38 = W.ax(var38, 100802099);
                                                                        } else {
                                                                           var38 = -540534093 - -546546388 ^ -1539456916;
                                                                        }
                                                                        continue;
                                                                     case -1536786967:
                                                                        cg.a();
                                                                     case -1536786966:
                                                                        var47 = (int)var26[var27];
                                                                        var48 = (int)var26[var27 + (1)];
                                                                        if (var26[var27 + 2] != 0.0) {
                                                                           var38 = -1189113552;
                                                                           var38 = W.az(var38, 429173254);
                                                                        } else {
                                                                           var38 = -2129216820;
                                                                           var38 = W.ay(var38, -1184647688);
                                                                        }

                                                                        la var135;
                                                                        switch (var38) {
                                                                           case 1585647812:
                                                                              oY.d(1);
                                                                           case 1585647814:
                                                                           default:
                                                                              var135 = new la(
                                                                                 var26[var27 + (3)],
                                                                                 var26[var27 + (4)]
                                                                              );
                                                                              var38 = Math.max(
                                                                                    1922111263 / 8
                                                                                       + -479204158
                                                                                       - 2005114616,
                                                                                    -475135333
                                                                                 )
                                                                                 - -1687423788;
                                                                              break;
                                                                           case 1585647813:
                                                                              var135 = null;
                                                                              var38 = Math.max(
                                                                                    (1922111263) / (8)
                                                                                       + -479204158
                                                                                       - 2005114616,
                                                                                    -475135333
                                                                                 )
                                                                                 - (-1687423788);
                                                                        }

                                                                        switch (var38) {
                                                                           case -556631080:
                                                                              nu.k(
                                                                                 1,
                                                                                 0,
                                                                                 0,
                                                                                 4,
                                                                                 -1,
                                                                                 9,
                                                                                 true,
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("af4ubs1t4dopo", 32) ^ -1759838864387153096L
                                                                                 ),
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("22npfjlga56d7", 32) ^ 7016379097444161959L
                                                                                 )
                                                                              );
                                                                           case -556631079:
                                                                           default:
                                                                              var49 = var135;
                                                                              if (var26[var27 + 5] != 0.0) {
                                                                                 var38 = 1397592475;
                                                                                 var38 = W.aA(var38, 2138773542);
                                                                              } else {
                                                                                 var38 = 1440501962 * 2053798775
                                                                                    ^ -1976301166;
                                                                              }

                                                                              switch (var38) {
                                                                                 case -236285325:
                                                                                 default:
                                                                                    var10000 = 1;
                                                                                    var38 = (
                                                                                             Math.max(
                                                                                                   -2009939772,
                                                                                                   1890220832
                                                                                                )
                                                                                                - (2085028972)
                                                                                          )
                                                                                          * 1430907117
                                                                                       - (-1361308548);
                                                                                    break label326;
                                                                                 case -236285324:
                                                                                    var10000 = 0;
                                                                                    var38 = -2009939772;
                                                                                    var38 = W.aB(var38, -1613929150);
                                                                                    break label326;
                                                                                 case -236285323:
                                                                                    break label414;
                                                                              }
                                                                        }
                                                                     case -1536786965:
                                                                        var38 = Math.max(
                                                                                 (1135337787) - -1695021647, -649732234
                                                                              )
                                                                              + (112075659)
                                                                           ^ 2073198317;
                                                                        continue;
                                                                     case -1536786964:
                                                                        var44.sort(Comparator.comparingDouble(var1x -> var1x.b().squaredDistanceTo(var7)));
                                                                        return List.copyOf(var44);
                                                                  }

                                                                  while (true) {
                                                                     switch (var38) {
                                                                        case 1377824807:
                                                                           NoSlowBridge.items();
                                                                           uJ.t(
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("872sbsfnrnkuv", 32) ^ -8967920421882309665L),
                                                                              (boolean)(1),
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("4da63ubmvg3p9", 32) ^ 479848808456916777L),
                                                                              Float.intBitsToFloat(-1082130432),
                                                                              (boolean)(1),
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("9t5am4f75u98k", 32) ^ 2406424287685584148L)
                                                                           );
                                                                           var38 = 564315646
                                                                              - (-985715635);
                                                                           break;
                                                                        case 1377824808:
                                                                        default:
                                                                           int var50 = var10000;
                                                                           l(
                                                                              var1,
                                                                              var2,
                                                                              var3,
                                                                              var5,
                                                                              var8,
                                                                              var9,
                                                                              var12,
                                                                              var39,
                                                                              var41,
                                                                              (boolean)var42,
                                                                              var43,
                                                                              var25,
                                                                              var44,
                                                                              var19,
                                                                              var20,
                                                                              var21,
                                                                              var23,
                                                                              var47,
                                                                              var48,
                                                                              var49,
                                                                              (boolean)var50
                                                                           );
                                                                           var27 += 6;
                                                                           var38 = (-878999388)
                                                                              - (1344965277)
                                                                              + (687177697);
                                                                           continue label335;
                                                                     }
                                                                  }
                                                               }
                                                            case 701096527:
                                                               throw null;
                                                         }
                                                      }
                                                }
                                             }
                                          case 970321929:
                                             if (var43.isEmpty()) {
                                                var38 = 680622433
                                                   + -46443040
                                                   - 1634497802
                                                   - -1678625352
                                                   + (292014982);
                                             } else {
                                                var38 = 509456506;
                                                var38 = W.ao(var38, 650473067);
                                             }
                                             continue;
                                          case 970321930:
                                             break label414;
                                       }

                                       while (true) {
                                          switch (var38) {
                                             case -2038242077:
                                             default:
                                                var43.add(var46.getBoundingBox().offset(var45));
                                                var38 = -1059225912;
                                                var38 = W.am(var38, 642947526);
                                                break;
                                             case -2038242076:
                                                var38 = 926962606;
                                                var38 = W.an(var38, -906437228);
                                                continue label405;
                                             case -2038242075:
                                                break label414;
                                          }
                                       }
                                    }
                                 case -851241195:
                                    sC.h();
                                    var38 = -1168221970;
                                    var38 = W.C(var38, 698726082);
                              }
                           }
                        }

                        uK.a();
                        hu.f();
                        return null;
                     case 1712907635:
                     default:
                        if (var15 < var14) {
                           var38 = -334020718;
                           var38 = W.X(var38, -1515016951);
                        } else {
                           var38 = 1857144458;
                           var38 = W.W(var38, -536220456);
                        }
                        continue;
                     case 1712907636:
                        Direction var16 = var13[var15];
                        var17 = var1.offset(var16);
                        if (var0.allowsSupport(var1, var2, var17)) {
                           var38 = 1956889536;
                           var38 = W.Z(var38, -654855443);
                        } else {
                           var38 = 1657745924;
                           var38 = W.Y(var38, 1491780259);
                        }
                        break;
                     case 1712907637:
                        throw null;
                  }

                  while (true) {
                     switch (var38) {
                        case 997730089:
                           var12.add(var17);
                           var38 = 1657745924;
                           var38 = W.af(var38, -381144012);
                           break;
                        case 997730090:
                           if (var5 != null) {
                              var38 = (
                                    (Math.max(-2129214376, -784156523) ^ 1884481614)
                                          + 1869975284
                                       ^ 896048070
                                 )
                                 + (361423652);
                           } else {
                              var38 = 1273674079;
                              var38 = W.ad(var38, -2122193389);
                           }
                           break;
                        case 997730091:
                           var15++;
                           var38 = 43370333;
                           var38 = W.ag(var38, -422028155);
                           continue label439;
                        case 997730092:
                           if (var0.support(var17)) {
                              var38 = 455066811;
                              var38 = W.ac(var38, -395008833);
                           } else {
                              var38 = 1657745924;
                              var38 = W.ab(var38, 787789144);
                           }
                           break;
                        case 997730093:
                           if (var5.test(var17)) {
                              var38 = 1273674079;
                              var38 = W.ae(var38, 933935959);
                           } else {
                              var38 = Math.max(1657745924 * 1243816155, -1539566535) - 815014465;
                           }
                           break;
                        case 997730094:
                           throw null;
                        case 997730095:
                        default:
                           if (var0.loaded(var17)) {
                              var38 = Math.max(
                                    Math.max(77038147, 1500140003) - 2051417450, 1418185206
                                 )
                                 - (-1940754825)
                                 + (1933757357);
                           } else {
                              var38 = 1657745924;
                              var38 = W.aa(var38, 1743383970);
                           }
                     }
                  }
               }
            case 233390998:
               kN.i(-1);
               lG.a();
            case 233390996:
               return List.of();
            case 233390999:
               if (!Double.isFinite(var3)) {
                  var38 = (1123234075) / 13 - (-985259980) + 103321699
                     ^ 1273075192;
               } else {
                  var38 = (Math.max(1578505771, -1689501085) ^ -761448892)
                        * -416551057
                     - 1633054092;
               }
         }
      }
   }

   private static void l(
      BlockPos var0,
      BlockPos var1,
      double var2,
      Predicate<BlockPos> var4,
      Function<dL, BlockPos> var5,
      Double var6,
      List<BlockPos> var7,
      bJ var8,
      cC var9,
      boolean var10,
      List<Box> var11,
      double[] var12,
      List<bE> var13,
      bJ var14,
      cC var15,
      double var16,
      double var18,
      int var20,
      int var21,
      la var22,
      boolean var23
   ) {
      int var42 = -534257075;
      var42 = W.dy(var42, -332528602);

      List var10000;
      label342:
      while (true) {
         switch (var42) {
            case 605422394:
               bX.g(
                  32,
                  -1,
                  1,
                  0,
                  -3
               );
               var42 = -157302285;
               var42 = W.dj(var42, 938227224);
               break;
            case 605422395:
            default:
               if (var22 == null) {
                  var42 = -1380015092;
                  var42 = W.dC(var42, -210607016);
               } else {
                  var42 = -1503722162;
                  var42 = W.dB(var42, -392065325);
               }
               break;
            case 605422396:
               var10000 = var8.l(var0.getX() + var20, var0.getZ() + var21, var22.a(), var22.b());
               var42 = (-873359782) - -698056615 + (-1074213641) + (1731623163);
               break label342;
            case 605422397:
               var10000 = List.of();
               var42 = -873359782;
               var42 = W.dD(var42, -1856987300);
               break label342;
         }
      }

      switch (var42) {
         case 482106354:
            throw null;
         case 482106355:
         default:
            List var24 = var10000;
            Iterator var25 = var24.iterator();
            var42 = -65055308;
            var42 = W.dE(var42, 1468587580);

            label333:
            while (true) {
               BlockPos var43;
               switch (var42) {
                  case 1327021963:
                     if (var24.stream()
                        .noneMatch(
                           var2x -> (boolean)(Math.abs(var2x.f() - var16) <= Double.longBitsToDouble(Long.parseUnsignedLong("56dkqu2v63d58", 32) ^ 7819058270878802131L)
                              ? (int)1883342252L ^ true
                              : 0)
                        )) {
                        var42 = -1298429127
                              * (-1426850853)
                              / 14
                              / 13
                              * (348633965)
                           + (1581998090);
                        continue;
                     }

                     var42 = 800964833 * (-1302650141) * -1469383089
                        - (534356825);
                     break label333;
                  case 1327021964:
                     throw null;
                  case 1327021965:
                     var43 = new BlockPos(var0.getX() + var20, (int)Math.rint(var16) - (1), var0.getZ() + var21);
                     if (var9.loaded(var43)) {
                        var42 = 1132865287 / 2 / 10
                           + (1914497996)
                           - (-191996722);
                     } else {
                        var42 = (112305692) - (35005626) ^ -2072683297;
                     }
                     break;
                  case 1327021966:
                     if (Math.abs(var16 - Math.rint(var16)) <= Double.longBitsToDouble(Long.parseUnsignedLong("4hph0eou1mn1", 32) ^ 4369557847957287440L)) {
                        var42 = -839043557;
                        var42 = W.dW(var42, 200848061);
                        continue;
                     }

                     var42 = 800964833;
                     var42 = W.dV(var42, 1453071569);
                     break label333;
                  case 1327021967:
                     dL var26 = (dL)var25.next();
                     if (var6 != null) {
                        var42 = (
                                 1146286659 / (5)
                                    + 585152442
                                    + (1994821109)
                              )
                              * -1209927787
                           - (-857929285);
                     } else {
                        var42 = (-1479314522 ^ 830498411 ^ 2141362778)
                           - (-1494742649);
                     }

                     while (true) {
                        switch (var42) {
                           case 1124697615:
                           default:
                              if (!R.ae(var26.f(), var6)) {
                                 var42 = (-165065354 + 2106267211) / (16) ^ 1144176685;
                              } else {
                                 var42 = -1479314522;
                                 var42 = W.dG(var42, 67169088);
                              }
                              break;
                           case 1124697616:
                              Vec3d var27 = new Vec3d(var26.a(), var26.f(), var26.b());
                              Vec3d var28 = var27.add(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5i4hu643nqclr", 32) ^ 6418260799256343227L),
                                 1.62,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("862jei5aikl08", 32) ^ -9004262934495734776L)
                              );
                              if (!q(var11, var12, var28.x, var28.y, var28.z, var18, (boolean)(1))) {
                                 var42 = -65055308;
                                 var42 = W.dI(var42, -1932081372);
                                 continue label333;
                              }

                              var42 = 48218526;
                              var42 = W.dJ(var42, -1502769319);

                              while (true) {
                                 switch (var42) {
                                    case 694243152:
                                       throw null;
                                    case 694243153:
                                       var42 = -65055308;
                                       var42 = W.dL(var42, 922244422);
                                       continue label333;
                                    case 694243154:
                                    default:
                                       if (var9.blocksTarget(var0, R.ag(var27.x, var27.y, var27.z))) {
                                          var42 = -1612888589;
                                          var42 = W.dK(var42, -247788510);
                                       } else {
                                          var42 = (
                                                Math.max(
                                                      383056978 * (-963542545) - (1991905728),
                                                      -1891487126
                                                   )
                                                   ^ -1977268418
                                             )
                                             - (-603576831);
                                       }
                                       break;
                                    case 694243155:
                                       int var29 = 0;
                                       Iterator var30 = var7.iterator();
                                       var42 = -1624103535;
                                       var42 = W.dM(var42, -659421104);

                                       while (true) {
                                          switch (var42) {
                                             case -974644820:
                                                if (v(var9, var0, var27, var1, var2, var4) != null) {
                                                   var42 = Math.max(
                                                            -1616628127 * (-1712592371), 154966120
                                                         )
                                                         / 8
                                                      + (-1027257322);
                                                } else {
                                                   var42 = -1517979799;
                                                   var42 = W.dU(var42, 1975222098);
                                                }
                                                break;
                                             case -974644819:
                                             default:
                                                if (var30.hasNext()) {
                                                   var42 = 352152377;
                                                   var42 = W.dO(var42, 1087640708);
                                                } else {
                                                   var42 = 1838821271;
                                                   var42 = W.dN(var42, 355892831);
                                                }
                                                break;
                                             case -974644818:
                                                if (var10) {
                                                   var42 = (2046638408)
                                                         - -1914086119
                                                         - 1793898986
                                                         + -1345600574
                                                         - 1872409132
                                                      ^ 78654071;
                                                } else {
                                                   var42 = (-1517979799) * 1081680885 * 985757923
                                                      - (71078694);
                                                }
                                                break;
                                             case -974644817:
                                                return;
                                             case -974644816:
                                                BlockPos var31 = (BlockPos)var30.next();
                                                Direction var32 = Direction.fromVector(
                                                   var0.getX() - var31.getX(), var0.getY() - var31.getY(), var0.getZ() - var31.getZ(), null
                                                );
                                                if (var9.hasPlacementFace(var31, var32, var28, var2)) {
                                                   var42 = -635112920;
                                                   var42 = W.dQ(var42, 1763124240);
                                                } else {
                                                   var42 = -1613741032;
                                                   var42 = W.dP(var42, 1397165353);
                                                }

                                                switch (var42) {
                                                   case -1839143121:
                                                      var42 = -1624103535;
                                                      var42 = W.dR(var42, 1591118950);
                                                      continue;
                                                   case -1839143119:
                                                      VisualBridge.aspectRatio();
                                                   case -1839143120:
                                                   default:
                                                      var29 = 1;
                                                      var42 = (1838821271) / 9
                                                         - (-878995061)
                                                         + (-2057953349);
                                                      continue;
                                                }
                                             case -974644815:
                                                var42 = Math.max(
                                                      (-65055308 + (-2103360588)) / 7,
                                                      -624957730
                                                   )
                                                   - 864804970
                                                   - (-1888033882);
                                                continue label333;
                                             case -974644814:
                                                if (var29 != 0) {
                                                   var42 = 589172762;
                                                   var42 = W.dT(var42, -265014346);
                                                } else {
                                                   var42 = -1945252776;
                                                   var42 = W.dS(var42, 1291408225);
                                                }
                                                break;
                                             case -974644813:
                                                var13.add(new bE((BlockPos)var5.apply(var26), var27, (boolean)(1)));
                                                var42 = (-1517979799) * (1081680885) * 985757923
                                                   - (71078694);
                                                break;
                                             case -974644812:
                                                var13.add(new bE((BlockPos)var5.apply(var26), var27, (boolean)((int)-492906839L ^ true)));
                                                var42 = -1517979799 * (1081680885) * (985757923)
                                                   - (71078694);
                                          }
                                       }
                                 }
                              }
                           case 1124697618:
                              FreeLookBridge.cameraPitch();
                              hW.m(6, 1, 10, -9212, -1);
                           case 1124697617:
                              var42 = -65055308;
                              var42 = W.dH(var42, -721948373);
                              continue label333;
                        }
                     }
                  case 1327021968:
                     if (var23) {
                        var42 = 840932101 / 5 + (1158835546);
                        continue;
                     }

                     var42 = 800964833 * -1302650141 * -1469383089 - 534356825;
                     break label333;
                  case 1327021969:
                  default:
                     if (var25.hasNext()) {
                        var42 = (1046878380 + (-1745029673) + (1745618580))
                              * -165351259
                           ^ 1031968860;
                     } else {
                        var42 = -1706063589;
                        var42 = W.dF(var42, -1146126782);
                     }
                     continue;
               }

               label330:
               while (true) {
                  switch (var42) {
                     case -2131829318:
                        com.nnpg.aliceclient.access.b.c.a();
                        break label330;
                     case -2131829317:
                        if (var4 != null) {
                           var42 = (-122655723) + -1113568053 + (-895605537);
                        } else {
                           var42 = -1584328886;
                           var42 = W.dX(var42, 21326272);
                        }
                        break;
                     case -2131829316:
                        break label330;
                     case -2131829315:
                        return;
                     case -2131829314:
                     default:
                        if (var9.hopper(var43)) {
                           var42 = (-401200769 - -1788615776 + (-643992070))
                                 * 220892213
                                 / 5
                              ^ 1823523186;
                        } else {
                           var42 = (112305692) - 35005626 ^ -2072683297;
                        }
                        break;
                     case -2131829313:
                        if (!var4.test(var43)) {
                           var42 = 112305692 - 35005626 ^ -2072683297;
                        } else {
                           var42 = -1584328886;
                           var42 = W.dY(var42, -1503274258);
                        }
                  }
               }

               double[] var44 = d;
               int var45 = var44.length;
               int var46 = 0;
               var42 = 1865968470;
               var42 = W.dZ(var42, -317226345);

               label324:
               while (true) {
                  switch (var42) {
                     case 1683408895:
                     default:
                        if (var46 >= var45) {
                           var42 = 800964833;
                           var42 = W.ea(var42, -383866508);
                           break label333;
                        }

                        var42 = 177746291;
                        var42 = W.eb(var42, -1665386324);
                        continue;
                     case 1683408896:
                        fg.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("bo93nb7q29m89", 32) ^ -8947395331446482679L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8lnl97dadmnoq", 32) ^ -5391185631624077542L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("70q5525qlhl6o", 32) ^ 5731012020230739160L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bh4r1dfmah60u", 32) ^ -8690995739735058402L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b1ci08qieb8g1", 32) ^ 1099511931190223361L)
                        );
                        return;
                     case 1683408897:
                  }

                  double var47 = var44[var46];
                  double[] var48 = d;
                  int var49 = var48.length;
                  int var33 = 0;
                  var42 = 1861769010;
                  var42 = W.ec(var42, 700467627);

                  label321:
                  while (true) {
                     switch (var42) {
                        case 1493926547:
                           throw null;
                        case 1493926548:
                           double var34 = var48[var33];
                           if (var47 == Double.longBitsToDouble(Long.parseUnsignedLong("9ud0kquqdgr7t", 32) ^ -6857833415893816067L)) {
                              var42 = 428890198;
                              var42 = W.ee(var42, -1635121440);
                           } else {
                              var42 = Math.max(-1228397473 / 12, -1028290054)
                                    / 14
                                    * -132606437
                                 + (-307912399);
                           }

                           label318:
                           while (true) {
                              switch (var42) {
                                 case 1488143203:
                                 default:
                                    if (var34 == Double.longBitsToDouble(Long.parseUnsignedLong("e6a518d2ke23p", 32) ^ -2537601079726110599L)) {
                                       var42 = -752829788;
                                       var42 = W.eg(var42, -152964012);
                                    } else {
                                       var42 = -1228397473;
                                       var42 = W.ef(var42, 1117541503);
                                    }
                                    continue;
                                 case 1488143204:
                                    var42 = -1048082337 * (374588357) - -1600059572 ^ -1293220438;
                                    continue;
                                 case 1488143205:
                                    var33++;
                                    var42 = 1861769010
                                       ^ -1113347894
                                       ^ -555291428
                                       ^ 1421250993;
                                    continue label321;
                                 case 1488143206:
                                    break;
                                 case 1488143207:
                                    kN.p(
                                       16,
                                       10,
                                       0,
                                       16
                                    );
                              }

                              Vec3d var36 = new Vec3d(var43.getX() + var47, var16, var43.getZ() + var34);
                              if (var14.u(var36.x, var36.y, var36.z, var36.x, var36.y, var36.z, 0.0) != null) {
                                 var42 = Math.max(-278888063, 181412031)
                                       / 13
                                       * (-908325831)
                                    + -1415841914
                                    + 504552071;

                                 label313:
                                 while (true) {
                                    switch (var42) {
                                       case -593632507:
                                          break label313;
                                       case -593632506:
                                          eM.n(Double.longBitsToDouble(Long.parseUnsignedLong("bb0jb7cspdk3u", 32) ^ -755923885331394434L));
                                          break label313;
                                       case -593632505:
                                          var42 = -1048082337;
                                          var42 = W.dl(var42, -1092201559);
                                          continue label318;
                                       case -593632504:
                                       default:
                                          if (var9.blocksTarget(var0, R.ag(var36.x, var36.y, var36.z))) {
                                             var42 = -498347853 + (-95284652);
                                          } else {
                                             var42 = (-1566285705)
                                                - (-16858650)
                                                + -1845222959
                                                + (-357037663)
                                                + -1136912126;
                                          }
                                    }
                                 }

                                 Vec3d var37 = var36.add(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("b6lu3dkf8mbkp", 32) ^ -5523731544515334503L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dukfheu7fs0ka", 32) ^ -2258525584021367962L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6ksva7ptod6o5", 32) ^ 7670732144423377669L)
                                 );
                                 if (!q(var11, var12, var37.x, var37.y, var37.z, var18, (boolean)((int)-1618555307L ^ true))) {
                                    var42 = -1786191263;
                                    var42 = W.dn(var42, -1507712595);
                                 } else {
                                    var42 = 481510985;
                                    var42 = W.dm(var42, -626339143);
                                 }

                                 while (true) {
                                    switch (var42) {
                                       case -878107884:
                                       default:
                                          var42 = (-1048082337) * 374588357 - (-1600059572)
                                             ^ -1293220438;
                                          continue label318;
                                       case -878107883:
                                          int var38 = 0;
                                          Iterator var39 = var7.iterator();
                                          var42 = 1785762628;
                                          var42 = W.do(var42, -1332413785);

                                          label302:
                                          while (true) {
                                             switch (var42) {
                                                case 420150845:
                                                   BlockPos var40 = (BlockPos)var39.next();
                                                   Direction var41 = Direction.fromVector(
                                                      var0.getX() - var40.getX(), var0.getY() - var40.getY(), var0.getZ() - var40.getZ(), null
                                                   );
                                                   if (var9.hasPlacementFace(var40, var41, var37, var2)) {
                                                      var42 = -1803787953;
                                                      var42 = W.ds(var42, 1856257433);
                                                   } else {
                                                      var42 = -1779954970;
                                                      var42 = W.dr(var42, 1538206188);
                                                   }
                                                   break;
                                                case 420150846:
                                                default:
                                                   if (var39.hasNext()) {
                                                      var42 = -1076515603;
                                                      var42 = W.dq(var42, -1480943243);
                                                   } else {
                                                      var42 = 1616870070;
                                                      var42 = W.dp(var42, 1742491289);
                                                   }
                                                   continue;
                                                case 420150847:
                                                   BlockPos var50 = (BlockPos)var5.apply(new dL(var43.getX(), var16, var43.getZ()));
                                                   if (var38 != 0) {
                                                      var42 = 1946382108;
                                                      var42 = W.dt(var42, 2093595881);
                                                   } else {
                                                      var42 = 1784385823 * -1987321889
                                                         + 850741720
                                                         + (97064477);
                                                   }

                                                   while (true) {
                                                      switch (var42) {
                                                         case 75549428:
                                                            if (v(var15, var0, var36, var1, var2, var4) == null) {
                                                               var42 = -1048082337;
                                                               var42 = W.dv(var42, 1299373873);
                                                               continue label318;
                                                            }

                                                            var42 = -1217159359;
                                                            var42 = W.dw(var42, -425898822);
                                                            break;
                                                         case 75549429:
                                                            rp.s(
                                                               (boolean)(0),
                                                               (boolean)((int)1694733540L ^ true),
                                                               (boolean)((int)1041706097L ^ true),
                                                               (boolean)((int)869952967L ^ true),
                                                               (boolean)((int)-2139686812L ^ true),
                                                               (boolean)((int)-892573387L ^ true)
                                                            );
                                                            cg.p(5);
                                                            var42 = 1811304889;
                                                            var42 = W.dA(var42, 383176114);
                                                            break;
                                                         case 75549430:
                                                            if (!var10) {
                                                               var42 = -1048082337;
                                                               var42 = W.du(var42, -931063225);
                                                               continue label318;
                                                            }

                                                            var42 = (
                                                                  (-125226505) + 1793884445
                                                                     ^ 2001469272
                                                               )
                                                               - 264077656;
                                                            break;
                                                         case 75549431:
                                                         default:
                                                            var13.add(new bE(var50, var36, (boolean)(0)));
                                                            var42 = -1048082337 * (374588357)
                                                                  - -1600059572
                                                               ^ -1293220438;
                                                            continue label318;
                                                         case 75549432:
                                                            var13.add(new bE(var50, var36, true));
                                                            var42 = (-1048082337) * (374588357)
                                                                  - (-1600059572)
                                                               ^ -1293220438;
                                                            continue label318;
                                                      }
                                                   }
                                                case 420150848:
                                                   gn.s(2);
                                                   Y.e(
                                                      1.0,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("dqaabp28nmkpb", 32) ^ 7122807610469471019L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("b140r03l16j7b", 32) ^ -1112359417219429141L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("c6bcbho3j2e95", 32) ^ 8997501072678402341L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("2g27t5eqb0nbr", 32) ^ 2884833925487680891L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("41a7uhc3ht30c", 32) ^ 9171860514213366796L),
                                                      -1,
                                                      -5,
                                                      1
                                                   );
                                                   var42 = (-1932466317 + -927680391)
                                                         * (1038760311)
                                                         / 13
                                                      - (1419493003);
                                                   continue;
                                             }

                                             while (true) {
                                                switch (var42) {
                                                   case -1200323907:
                                                      var42 = (
                                                            Math.max(1785762628, -2112113748)
                                                               ^ 889228590
                                                         )
                                                         + (-884266500)
                                                         + (-296765992);
                                                      continue label302;
                                                   case -1200323906:
                                                   default:
                                                      var38 = 1;
                                                      var42 = (1616870070) * -775512179
                                                         + (-1543783130)
                                                         - 1803706149;
                                                      continue label302;
                                                   case -1200323905:
                                                      br.n(-1, 15);
                                                      var42 = -821506472;
                                                      var42 = W.dz(var42, -1625130377);
                                                }
                                             }
                                          }
                                       case -878107882:
                                          uA.a();
                                          gM.a();
                                          var42 = 922245522;
                                          var42 = W.dk(var42, -297892378);
                                    }
                                 }
                              } else {
                                 var42 = -1048082337 * (374588357) - (-1600059572)
                                    ^ -1293220438;
                              }
                           }
                        case 1493926549:
                        default:
                           if (var33 < var49) {
                              var42 = -1063792175;
                              var42 = W.ed(var42, -1135622257);
                           } else {
                              var42 = 722437020 + (-548649374) + 1320138904;
                           }
                           break;
                        case 1493926550:
                           var46++;
                           var42 = 1865968470;
                           var42 = W.dx(var42, 1889969017);
                           continue label324;
                     }
                  }
               }
            }

            switch (var42) {
               case -1784519149:
                  oX.h(
                     (boolean)((int)365796794L ^ true),
                     (boolean)((int)1480802536L ^ true),
                     Double.longBitsToDouble(Long.parseUnsignedLong("5ag3h8461fvvf", 32) ^ 6143034415923068911L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7a8ar60mvjvbk", 32) ^ -5392678816311542412L),
                     0,
                     Double.longBitsToDouble(Long.parseUnsignedLong("6ll5lha2ifl5j", 32) ^ 3086291251199726771L)
                  );
               case -1784519148:
            }
      }
   }

   private static double[] m(List<Box> var0) {
      int var5 = (-306102765 + -1629593697 - (955212383) ^ -468801061)
         + 260065595;
      switch (var5) {
         case -952181821:
         default:
            double[] var1 = new double[var0.size() * (6)];
            int var2 = 0;
            Iterator var3 = var0.iterator();
            var5 = 1528923937;
            var5 = W.eU(var5, -168877547);

            while (true) {
               switch (var5) {
                  case 1309366764:
                  default:
                     if (var3.hasNext()) {
                        var5 = Math.max(
                              Math.max(Math.max(-1352274671, -1880371484), -391645061),
                              1499022626
                           )
                           + -189655859;
                     } else {
                        var5 = -867738994
                              / 11
                              * (984765887)
                              * 1802464645
                              * -1302336143
                           + 629143390;
                     }
                     break;
                  case 1309366765:
                     return var1;
                  case 1309366766:
                     ct.C(
                        -1,
                        1,
                        4,
                        1,
                        1,
                        3,
                        2
                     );
                     oi.b();
                     var5 = -1238463401;
                     var5 = W.eT(var5, -598637121);
                     break;
                  case 1309366767:
                     Box var4 = (Box)var3.next();
                     var1[var2++] = var4.minX;
                     var1[var2++] = var4.minY;
                     var1[var2++] = var4.minZ;
                     var1[var2++] = var4.maxX;
                     var1[var2++] = var4.maxY;
                     var1[var2++] = var4.maxZ;
                     var5 = 1528923937;
                     var5 = W.eV(var5, -1126551739);
               }
            }
         case -952181820:
            throw null;
      }
   }

   private static double[] n(Box var0) {
      double[] var10000 = new double[6];
      var10000[0] = var0.minX;
      var10000[1] = var0.minY;
      var10000[2] = var0.minZ;
      var10000[3] = var0.maxX;
      var10000[4] = var0.maxY;
      var10000[5] = var0.maxZ;
      return var10000;
   }

   private static la o(List<Box> var0, double[] var1, double var2, double var4, double var6) {
      int var9 = -286728797;
      var9 = W.ez(var9, 2066431817);

      while (true) {
         switch (var9) {
            case -302320257:
            default:
               double[] var8 = tM.g(var1, var2, var4, var6);
               if (var8 != null) {
                  var9 = ((1377028145) + 878253236 ^ 1865362715)
                     + (-514163929)
                     + (-1220333071);
               } else {
                  var9 = (264384622 * -1044230201 + (622989599))
                        / 3
                     ^ 2049605112;
               }

               while (true) {
                  la var10000;
                  switch (var9) {
                     case -2115920106:
                     default:
                        if (var8.length == (2)) {
                           var9 = -556412720;
                           var9 = W.ex(var9, 1926486188);
                        } else {
                           var9 = -654150215;
                           var9 = W.ew(var9, -869277781);
                        }
                        continue;
                     case -2115920105:
                        var10000 = new la(var8[0], var8[1]);
                        var9 = 1739906963 / 10 - -288017634;
                        break;
                     case -2115920104:
                        var10000 = null;
                        var9 = 1739906963;
                        var9 = W.ey(var9, -439464926);
                        break;
                     case -2115920103:
                        return p(var0, var2, var4, var6);
                     case -2115920102:
                        iD.e(
                           (boolean)(0),
                           -1,
                           -1,
                           100,
                           -1,
                           1000,
                           32,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5gfhiljqnlmjo", 32) ^ 1735630424832137848L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("utfqjng5qu9a", 32) ^ 5715624958090901802L),
                           1,
                           0,
                           1
                        );
                        uA.e(
                           255,
                           Double.longBitsToDouble(Long.parseUnsignedLong("3n3ktoi694sk4", 32) ^ 8923774654155485828L),
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("7pc7c0bk5psg0", 32) ^ 4365373436061348352L),
                           -11055,
                           Double.longBitsToDouble(Long.parseUnsignedLong("ct4tv5jpntjao", 32) ^ -1052787688089924264L)
                        );
                        return null;
                  }

                  while (true) {
                     switch (var9) {
                        case 462008330:
                        default:
                           return var10000;
                        case 462008331:
                           Keybind.none();
                           var9 = ((-1231692598) / 6 - (1016363628))
                                 / 11
                              + (614131968);
                     }
                  }
               }
            case -302320256:
               mJ.g(
                  2,
                  -1,
                  -1,
                  0,
                  -1886,
                  1,
                  10,
                  31,
                  -1
               );
               fI.r(
                  (boolean)((int)517619135L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  Long.parseUnsignedLong("km6c6pvn5ihc", 32) ^ 745570272768346664L,
                  0,
                  Long.parseUnsignedLong("13htmj2ude8tj", 32) ^ 1281193386129695665L,
                  (boolean)((int)1573674229L ^ true),
                  Long.parseUnsignedLong("3gnv1op6cs3rr", 32) ^ 4062213630719823739L,
                  -5,
                  Long.parseUnsignedLong("ei7t2st51j0in", 32) ^ 1648419824329981352L
               );
               var9 = -2110194609 - (1887255983) - 1296981001;
         }
      }
   }

   private static la p(List<Box> var0, double var1, double var3, double var5) {
      int var21 = (
            Math.max(-130158661 ^ -409184252, 858934298) - -343286514
               ^ 724845225
         )
         + -1292544623;
      switch (var21) {
         case 529630007:
            BetterChatBridge.currentSender();
         case 529630006:
         default:
            double var7 = Double.longBitsToDouble(Long.parseUnsignedLong("4recr67nh0bki", 32) ^ 3623598013962792594L);
            double var9 = Double.longBitsToDouble(Long.parseUnsignedLong("2p0jjqetocko5", 32) ^ -3210376231140306171L);
            Iterator var11 = var0.iterator();
            var21 = 199347790;
            var21 = W.bU(var21, 95084726);

            while (true) {
               la var10000;
               switch (var21) {
                  case 1106388152:
                     var10000 = new la(var7, var9);
                     var21 = -1982268375;
                     var21 = W.bY(var21, -1636080145);
                     break;
                  case 1106388154:
                  default:
                     if (var11.hasNext()) {
                        var21 = (
                              Math.max((637482716) / 16, -849284114)
                                    / 9
                                 ^ 490632151
                           )
                           - (-611591609);
                     } else {
                        var21 = 1419746165;
                        var21 = W.bV(var21, 1689608360);
                     }
                     continue;
                  case 1106388155:
                     if (var7 <= var9) {
                        var21 = Math.max(786699648 + -185998958, -1445409200)
                           - -505687462;
                     } else {
                        var21 = -1436944378;
                        var21 = W.bX(var21, 1631484763);
                     }
                     continue;
                  case 1106388156:
                     var10000 = null;
                     var21 = -1982268375;
                     var21 = W.bZ(var21, 473295161);
                     break;
                  case 1106388157:
                     Box var12 = (Box)var11.next();
                     double var13 = Math.max(
                        Double.longBitsToDouble(Long.parseUnsignedLong("2l19rgp7eei17", 32) ^ 3063920569530927143L), Math.max(var12.minX - var1, var1 - var12.maxX)
                     );
                     double var15 = Math.max(
                        Double.longBitsToDouble(Long.parseUnsignedLong("3kmt5c77s4i4h", 32) ^ 4205136516596517009L), Math.max(var12.minZ - var3, var3 - var12.maxZ)
                     );
                     double var17 = var5 * var5 - var13 * var13 - var15 * var15;
                     if (var17 < Double.longBitsToDouble(Long.parseUnsignedLong("7gv2g3seem7p4", 32) ^ 8681902276222852900L)) {
                        var21 = -1083980245
                                 / (16)
                                 / 8
                                 / 8
                              + -1683118566
                           ^ 1906623022;
                     } else {
                        var21 = -511441508;
                        var21 = W.bW(var21, -1343699377);
                     }

                     switch (var21) {
                        case -365314782:
                        default:
                           var21 = 199347790 / 8 / 2
                              + 1093928918;
                           continue;
                        case -365314781:
                           break;
                        case -365314780:
                           double var19 = Math.sqrt(var17);
                           var7 = Math.min(var7, var12.minY - var19 - Double.longBitsToDouble(Long.parseUnsignedLong("7kouj2b1pa6nd", 32) ^ 5015383359932418817L));
                           var9 = Math.max(var9, var12.maxY + var19 - Double.longBitsToDouble(Long.parseUnsignedLong("ep4a9t0s2c5pk", 32) ^ -3213139744445806888L));
                           var21 = (199347790) / 8 / (2)
                              + 1093928918;
                           continue;
                     }
                  case 1106388153:
                     throw null;
               }

               while (true) {
                  switch (var21) {
                     case 1043404062:
                        rX.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8po3hn9br3sn8", 32) ^ -3691700749387828504L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d3ljk9o40tpkh", 32) ^ -3326343396275067247L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b4t5h82bhnmqs", 32) ^ -5587646346688734372L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8s89ers27go4q", 32) ^ -3593539492277362534L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c871ipoe2mq9i", 32) ^ -4315518482110518990L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7bbl0gjtem4vq", 32) ^ 5354393499995935738L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6oogpct996upk", 32) ^ -3201468453549278412L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5n9nc3tahtp0a", 32) ^ 7230225871106139146L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6sfrijkpnhn7l", 32) ^ 3332508268776447221L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d3jah8fkr8am4", 32) ^ -1279777366977795388L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("221qashk4efd7", 32) ^ 6998394690819538343L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a3fs448r8mnsk", 32) ^ 2184109626776838036L),
                           16
                        );
                        tr.a();
                        var21 = (1739451067) / 5 - (196478137)
                           ^ 274758465;
                        break;
                     case 1043404063:
                     default:
                        return var10000;
                  }
               }
            }
      }
   }

   private static boolean q(List<Box> var0, double[] var1, double var2, double var4, double var6, double var8, boolean var10) {
      int var12 = (-1483591121) / 10 + -1827569754;
      switch (var12) {
         case -1975928867:
            uw.u(
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1120403456),
               Float.intBitsToFloat(1056964608),
               0
            );
            GrimExperimentalContract.predictedIdAirborne();
         case -1975928866:
         default:
            Boolean var11 = tM.h(var1, var2, var4, var6, var8, var10);
            if (var11 != null) {
               var12 = (93954552 + 1929618453) * 1366510961 + -805490043
                  ^ -893346258;
            } else {
               var12 = ((-232476364) - -1572064025) * (-660265121)
                  + 267120069
                  + (2025836566);
            }

            switch (var12) {
               case 982686060:
               default:
                  return var11;
               case 982686061:
                  rb.l(
                     -7,
                     0,
                     -1,
                     14,
                     2,
                     10,
                     0,
                     (boolean)((int)1669706497L ^ true)
                  );
                  ResourcePacksReloadedEvent.get();
               case 982686062:
                  return r(var0, var2, var4, var6, var8, var10);
            }
      }
   }

   private static boolean r(List<Box> var0, double var1, double var3, double var5, double var7, boolean var9) {
      int var20 = -1332315471;
      var20 = W.cJ(var20, 336714534);
      switch (var20) {
         case 1173857024:
            jV.p(
               -1,
               2,
               -2,
               1,
               1000,
               -1
            );
         case 1173857025:
         default:
            double var10 = var7 * var7;
            Iterator var12 = var0.iterator();
            var20 = -1332958621;
            var20 = W.cC(var20, 1415960311);

            label51:
            while (true) {
               switch (var20) {
                  case -745582463:
                     dq.k(-1, 1);
                     return (boolean)((int)-1749523081L ^ true);
                  case -745582462:
                  default:
                     if (var12.hasNext()) {
                        var20 = -92347643;
                        var20 = W.cE(var20, -1392240815);
                     } else {
                        var20 = 649164448;
                        var20 = W.cD(var20, 1845221965);
                     }
                     continue;
                  case -745582461:
                     return (boolean)((int)-364586962L ^ true);
                  case -745582460:
                     Box var13 = (Box)var12.next();
                     double var14 = Math.max(
                        Double.longBitsToDouble(Long.parseUnsignedLong("b5916rul7gvvk", 32) ^ -5574287696698245132L), Math.max(var13.minX - var1, var1 - var13.maxX)
                     );
                     if (var9) {
                        var20 = -851062196;
                        var20 = W.cF(var20, 1832352750);
                     } else {
                        var20 = Math.max(
                              (-1406301626 * -1770109961 + -1572214210) / (9),
                              -608450442
                           )
                           - 1531795386;
                     }

                     double var10000;
                     switch (var20) {
                        case -1651342899:
                           throw null;
                        case -1651342898:
                           var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("d6a6udqdudi39", 32) ^ -3231088165994968983L);
                           var20 = Math.max(-326300205 + -2000517618, 1586843411)
                                 * (-2131065071)
                              + -97679252;
                           break;
                        case -1651342897:
                        default:
                           var10000 = Math.max(
                              Double.longBitsToDouble(Long.parseUnsignedLong("atvu37l14bek1", 32) ^ -5836731924176586111L),
                              Math.max(var13.minY - var3, var3 - var13.maxY)
                           );
                           var20 = -326300205;
                           var20 = W.cG(var20, 2029012151);
                     }

                     switch (var20) {
                        case -1523842722:
                           ny.w(
                              (boolean)(0),
                              (boolean)((int)1354559467L ^ true),
                              (boolean)(0),
                              (boolean)(1),
                              (boolean)((int)1119385604L ^ true),
                              Float.intBitsToFloat(-1082130432)
                           );
                           NoSlowBridge.forceInteractSneak((boolean)(1));
                        case -1523842723:
                        default:
                           double var16 = var10000;
                           double var18 = Math.max(0.0, Math.max(var13.minZ - var5, var5 - var13.maxZ));
                           if (var14 * var14 + var16 * var16 + var18 * var18 <= var10) {
                              var20 = -1794836062;
                              var20 = W.cI(var20, 1402477655);
                           } else {
                              var20 = -1573466454;
                              var20 = W.cH(var20, 1338612136);
                           }
                     }
               }

               while (true) {
                  switch (var20) {
                     case -1579392646:
                        dz.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("apo292bqearso", 32) ^ -7849693804739858536L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("57nkhhk67u1r2", 32) ^ 6043427784963852130L),
                           2
                        );
                        t.l(2, -5);
                        var20 = Math.max((-799775753) - -1273080040, -6958102)
                              - (1281926939)
                           ^ 938924357;
                        break;
                     case -1579392645:
                     default:
                        return (boolean)((int)-729051371L ^ true);
                     case -1579392644:
                        var20 = -1332958621 * (-1286272215) + -1244215897;
                        continue label51;
                  }
               }
            }
      }
   }

   public static bP s(MinecraftClient var0, BlockPos var1, Vec3d var2, BlockPos var3, double var4, Predicate<BlockPos> var6) {
      int var7 = (((-1456922726) - (827012129)) * 1886565773 - -98125070)
            / (10)
         ^ 1975757734;

      while (true) {
         switch (var7) {
            case -1934462373:
               if (var0.world != null) {
                  var7 = 1661850554;
                  var7 = W.ck(var7, 1354939956);
               } else {
                  var7 = -420990314;
                  var7 = W.cj(var7, 1087220529);
               }
               break;
            case -1934462372:
               if (var0.player == null) {
                  var7 = -420990314;
                  var7 = W.cl(var7, 1852524990);
               } else {
                  var7 = -2135540696 / (5) ^ 1782098568;
               }
               break;
            case -1934462371:
               return v(new lp(var0), var1, var2, var3, var4, var6);
            case -1934462370:
               oX.A(14777, 8);
               kz.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1v6700ksvb708", 32) ^ -6888009317011317752L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8mtem4tkh53ss", 32) ^ -5438705510225113188L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dhus9sqnaa0hs", 32) ^ -1798192002338848196L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("anr68ijbrqfkl", 32) ^ -1462041962411639147L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a0th3eial4052", 32) ^ -6951829991171424094L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d7q6sug77qcdg", 32) ^ 7789218496310489520L)
               );
            case -1934462368:
               return null;
            case -1934462369:
            default:
               if (var0 != null) {
                  var7 = -807023408;
                  var7 = W.ci(var7, 234223761);
               } else {
                  var7 = -420990314;
                  var7 = W.ch(var7, 71744453);
               }
         }
      }
   }

   public static bP t(MinecraftClient var0, BlockPos var1, Vec3d var2, BlockPos var3, double var4, Predicate<BlockPos> var6) {
      int var7 = 1331308911;
      var7 = W.cr(var7, 360729509);

      while (true) {
         switch (var7) {
            case 298331234:
               bX.E(Long.parseUnsignedLong("8ddgq6ke1i1a1", 32) ^ -8739769211458878144L);
               tj.u(
                  10,
                  0,
                  -1,
                  1,
                  (boolean)(0)
               );
            case 298331236:
               if (var0.world != null) {
                  var7 = -1186355173;
                  var7 = W.cp(var7, -171770012);
               } else {
                  var7 = 1129875015;
                  var7 = W.co(var7, 1104774743);
               }
               break;
            case 298331235:
            default:
               if (var0 != null) {
                  var7 = 770766071;
                  var7 = W.cn(var7, -1631698726);
               } else {
                  var7 = 1129875015;
                  var7 = W.cm(var7, -1039550054);
               }
               break;
            case 298331237:
               if (var0.player == null) {
                  var7 = (1654634828 + 1928232373 - 293545127)
                        / (11)
                     + (389753531);
               } else {
                  var7 = 1187378623;
                  var7 = W.cq(var7, -1900740736);
               }
               break;
            case 298331238:
               return u(new lp(var0), var1, var2, var3, var4, var6);
            case 298331239:
               return null;
         }
      }
   }

   public static bP u(cC var0, BlockPos var1, Vec3d var2, BlockPos var3, double var4, Predicate<BlockPos> var6) {
      return v(new uO(var0, var0.geometry(), new L()), var1, var2, var3, var4, var6);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static bP v(cC var0, BlockPos var1, Vec3d var2, BlockPos var3, double var4, Predicate<BlockPos> var6) {
      int var17 = -15472433;
      var17 = W.B(var17, -78984069);

      while (true) {
         switch (var17) {
            case -840657812:
               if (!(var4 > 0.0)) {
                  var17 = (1395200178 + (620816140) ^ -1386305859)
                     - 127057044;
               } else {
                  var17 = -1140235242;
                  var17 = W.e(var17, 1559495799);
               }
               break;
            case -840657811:
               BlockPos var7 = c(var0, var1, var6);
               if (var7 != null) {
                  var17 = Math.max(1455174202, 1263245563) - (-250704864);
               } else {
                  var17 = (-994196861 * (-1125421039) * 201414711 ^ -1462741883)
                        * 1481162627
                     - -1620429640;
               }

               while (true) {
                  switch (var17) {
                     case 1705879064:
                        return null;
                     case 1705879065:
                        Direction var8 = Direction.fromVector(var1.getX() - var7.getX(), var1.getY() - var7.getY(), var1.getZ() - var7.getZ(), null);
                        if (var8 != null) {
                           var17 = -1128102572;
                           var17 = W.j(var17, 144723715);
                        } else {
                           var17 = 1064633822;
                           var17 = W.i(var17, -603836149);
                        }

                        while (true) {
                           switch (var17) {
                              case 952738590:
                              default:
                                 if (var8.getAxis().isHorizontal()) {
                                    var17 = -1917517027;
                                    var17 = W.l(var17, 799483163);
                                 } else {
                                    var17 = 1064633822;
                                    var17 = W.k(var17, -1637376620);
                                 }
                                 break;
                              case 952738591:
                                 return null;
                              case 952738592:
                                 if (!(
                                    Math.abs(var2.x - (var7.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("8tcvdgu7vg1ci", 32) ^ -5668926339437558382L)))
                                       > Double.longBitsToDouble(Long.parseUnsignedLong("18h28bstcrnfl", 32) ^ 6070931871541091829L)
                                 )) {
                                    var17 = Math.max((-9971559) - (-104993600), -1154033201)
                                          / 6
                                          / 5
                                       - -949571192;
                                 } else {
                                    var17 = 1064633822;
                                    var17 = W.m(var17, 1067472496);
                                 }
                                 break;
                              case 952738593:
                                 if (Math.abs(var2.z - (var7.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("c7pcu92lbegov", 32) ^ -286648966329187553L)))
                                    > 2.5) {
                                    var17 = 1064633822;
                                    var17 = W.o(var17, -2055377950);
                                 } else {
                                    var17 = 1880668474;
                                    var17 = W.n(var17, 311086329);
                                 }
                                 break;
                              case 952738594:
                                 return null;
                              case 952738595:
                                 VoxelShape var9 = var0.outline(var7);
                                 if (var9.isEmpty()) {
                                    var17 = 1350801682;
                                    var17 = W.p(var17, 538068917);
                                 } else {
                                    var17 = (
                                             (Math.max(1011329092, 105150944) ^ -2000078154)
                                                - (-1877825530)
                                          )
                                          * (-1464222905)
                                       ^ -13433418;
                                 }

                                 while (true) {
                                    switch (var17) {
                                       case -1195929920:
                                          aq.d(0, (boolean)(0));
                                          kx.A(
                                             2,
                                             -1,
                                             -1,
                                             0,
                                             Float.intBitsToFloat(1120403456)
                                          );
                                          var17 = -735531286 * 1368380795 - (-343450434);
                                          break;
                                       case -1195929919:
                                       default:
                                          return null;
                                       case -1195929918:
                                          Box var10 = var9.getBoundingBox();
                                          double[] var13 = tM.j(
                                             var1.getX(),
                                             var1.getY(),
                                             var1.getZ(),
                                             var7.getX(),
                                             var7.getY(),
                                             var7.getZ(),
                                             var2.x,
                                             var2.y,
                                             var2.z,
                                             var4,
                                             n(var10)
                                          );
                                          if (var13 != null) {
                                             var17 = (1200541714) / (5)
                                                   - (1136493539)
                                                   + (1285075206)
                                                ^ 1095348533
                                                ^ 1392960886;
                                          } else {
                                             var17 = 901450870;
                                             var17 = W.q(var17, -39312707);
                                          }

                                          while (true) {
                                             label181: {
                                                Vec3d var11;
                                                Box var12;
                                                label180: {
                                                   double var15;
                                                   label173:
                                                   switch (var17) {
                                                      case 90547222:
                                                         ar.f(
                                                            0L,
                                                            Long.parseUnsignedLong("60e6vgqu9v5tr", 32) ^ 6933537396120066015L,
                                                            (boolean)(1),
                                                            (boolean)(1)
                                                         );
                                                         break label181;
                                                      case 90547223:
                                                         Box var14 = var10.offset(var7);

                                                         double var10000;
                                                         switch (switch (<unrepresentable>.a[var8.ordinal()]) {
                                                            case 1 -> Math.max(
                                                                  Math.max(-1798500934 + 2077893611, 2028625181),
                                                                  -1457475238
                                                               )
                                                               ^ 1014879381;
                                                            case 2 -> -38441210
                                                               ^ 291215602
                                                               ^ -1468432781;
                                                            case 3 -> Math.max(
                                                                  (
                                                                        Math.max(-1707088450, 1621279689)
                                                                           ^ -67909175
                                                                     )
                                                                     - -2015057222,
                                                                  1758480326
                                                               )
                                                               + (-607698493);
                                                            case 4 -> {
                                                               var17 = 540106645;
                                                               yield W.t(var17, 643138277);
                                                            }
                                                            default -> (
                                                                     (1613782408) / (10)
                                                                        ^ -672662773
                                                                  )
                                                                  / (9)
                                                               + (1213277095);
                                                         }) {
                                                            case 1150781829:
                                                               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("egsavv9fuc6i1", 32) ^ 6305426482250783297L);
                                                               var17 = (-903325978) / (3)
                                                                  - 1133465112
                                                                  + 1240354038
                                                                  - (-1172707383)
                                                                  + 1850126298;
                                                               break;
                                                            case 1150781830:
                                                               var10000 = var2.z
                                                                  - var14.minZ
                                                                  + Double.longBitsToDouble(Long.parseUnsignedLong("cb71s36iivh4f", 32) ^ -431637168181814729L);
                                                               var17 = -903325978;
                                                               var17 = W.v(var17, 747174111);
                                                               break;
                                                            case 1150781831:
                                                               var10000 = var2.x
                                                                  - var14.minX
                                                                  + Double.longBitsToDouble(Long.parseUnsignedLong("67hc5gfsnm5dp", 32) ^ 6654980846841105153L);
                                                               var17 = (-903325978) / (3)
                                                                  - (1133465112)
                                                                  + (1240354038)
                                                                  - (-1172707383)
                                                                  + 1850126298;
                                                               break;
                                                            case 1150781832:
                                                            default:
                                                               var10000 = var14.maxX
                                                                  + Double.longBitsToDouble(Long.parseUnsignedLong("90annhtf4u3gh", 32) ^ -5785911803312992087L)
                                                                  - var2.x;
                                                               var17 = -903325978 / 3
                                                                  - 1133465112
                                                                  + (1240354038)
                                                                  - -1172707383
                                                                  + (1850126298);
                                                               break;
                                                            case 1150781833:
                                                               var10000 = var14.maxZ
                                                                  + Double.longBitsToDouble(Long.parseUnsignedLong("3nulde55b62i4", 32) ^ 316401103710590204L)
                                                                  - var2.z;
                                                               var17 = -903325978;
                                                               var17 = W.u(var17, -470469797);
                                                               break;
                                                            case 1150781834:
                                                               fH.k(
                                                                  -1,
                                                                  10,
                                                                  64,
                                                                  1,
                                                                  (boolean)(0),
                                                                  8,
                                                                  16,
                                                                  6,
                                                                  -1,
                                                                  (boolean)((int)780869388L ^ true)
                                                               );
                                                               return null;
                                                         }

                                                         switch (var17) {
                                                            case -1466353348:
                                                            default:
                                                               var15 = var10000;
                                                               if (var15 > Double.longBitsToDouble(Long.parseUnsignedLong("2ivntsq58i1lk", 32) ^ 2990106369229129396L)) {
                                                                  var17 = (
                                                                           1307552955
                                                                              ^ 2038136669
                                                                              ^ 201252402
                                                                        )
                                                                        / 15
                                                                     ^ -1941730707;
                                                               } else {
                                                                  var17 = -1402570291 * (-213899951)
                                                                     ^ -297867902;
                                                               }
                                                               break label173;
                                                            case -1466353347:
                                                               throw null;
                                                         }
                                                      case 90547224:
                                                         var8 = c[(int)var13[0]];
                                                         var11 = new Vec3d(
                                                            var13[1],
                                                            var13[2],
                                                            var13[3]
                                                         );
                                                         var12 = new Box(
                                                            var13[4],
                                                            var13[5],
                                                            var13[6],
                                                            var13[7],
                                                            var13[8],
                                                            var13[9]
                                                         );
                                                         var17 = 1160353370;
                                                         var17 = W.s(var17, -1313778042);
                                                         break label180;
                                                      case 90547225:
                                                         return null;
                                                      case 90547226:
                                                      default:
                                                         break label181;
                                                   }

                                                   label179:
                                                   while (true) {
                                                      switch (var17) {
                                                         case -2005282980:
                                                            oh.m(
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("74tparo6bigek", 32) ^ 5586480995960963540L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("5kr26l77rf2qn", 32) ^ 1888493313900120919L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("fgg307q3iv5g6", 32) ^ -5181004074640763386L)
                                                            );
                                                            var17 = -1001403673;
                                                            var17 = W.b(var17, 1648253473);
                                                            break;
                                                         case -2005282979:
                                                         default:
                                                            if (!(var15 <= Double.longBitsToDouble(Long.parseUnsignedLong("12qj8d9nb75j0", 32) ^ 3351788577819856890L))) {
                                                               var17 = -1402570291;
                                                               var17 = W.w(var17, 487280518);
                                                            } else {
                                                               var17 = (-96063528) / (8)
                                                                  ^ 1999702693;
                                                            }
                                                            break;
                                                         case -2005282978:
                                                            var11 = var2.add(
                                                               var8.getOffsetX() * var15,
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("d62rjllqu1461", 32) ^ -3239368318118752063L),
                                                               var8.getOffsetZ() * var15
                                                            );
                                                            var12 = new Box(
                                                               var11.x - Double.longBitsToDouble(Long.parseUnsignedLong("50f068irt33iu", 32) ^ 8065724245090680173L),
                                                               var11.y,
                                                               var11.z - Double.longBitsToDouble(Long.parseUnsignedLong("2ff4um1vu1t9p", 32) ^ 1760816758766421514L),
                                                               var11.x + Double.longBitsToDouble(Long.parseUnsignedLong("cfko0iepmbclu", 32) ^ -576403987862486643L),
                                                               var11.y + Double.longBitsToDouble(Long.parseUnsignedLong("29ea80b0ucchk", 32) ^ 1965122832936140537L),
                                                               var11.z + Double.longBitsToDouble(Long.parseUnsignedLong("3g4tivhia7qea", 32) ^ 558589081321265913L)
                                                            );
                                                            var17 = 1160353370 + (-1962534958)
                                                               ^ -1625269484
                                                               ^ 1190183451;
                                                            break label179;
                                                         case -2005282977:
                                                            return null;
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   switch (var17) {
                                                      case 167720737:
                                                         return null;
                                                      case 167720738:
                                                         return null;
                                                      case 167720739:
                                                      default:
                                                         if (var0.blocksTarget(var1, var12)) {
                                                            var17 = -1761912705;
                                                            var17 = W.x(var17, 402428528);
                                                         } else {
                                                            var17 = (
                                                                  (263249688) - 535630200
                                                                     ^ -149135524
                                                               )
                                                               + -249584600;
                                                         }
                                                         break;
                                                      case 167720740:
                                                         if (var0.hasPlacementFace(
                                                            var7,
                                                            var8,
                                                            var2.add(
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("cu70v36ebfi3o", 32) ^ -3522906613646636936L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("dqvhm8a007hur", 32) ^ -2123484849850575305L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("56mlir482f0ss", 32) ^ 6006309698400650140L)
                                                            ),
                                                            var4
                                                         )) {
                                                            var17 = (
                                                                  (482855728) * (-1543814999) * 890221361
                                                                     ^ -1711112341
                                                               )
                                                               + (1889850318)
                                                               + (-1060137351);
                                                         } else {
                                                            var17 = Math.max(
                                                                  1255210640 - 374147655,
                                                                  1478608257
                                                               )
                                                               - (1310887513);
                                                         }
                                                         break;
                                                      case 167720741:
                                                         uJ.a();
                                                         XrayBridge.withAlpha(-1, 2);
                                                         return null;
                                                      case 167720742:
                                                         bJ var18 = var0.geometry();
                                                         if (var18 != null) {
                                                            var17 = -582455855;
                                                            var17 = W.A(var17, -1988412735);
                                                         } else {
                                                            var17 = Math.max(
                                                                  2028582755
                                                                     ^ 942484063
                                                                     ^ 452732336,
                                                                  665968377
                                                               )
                                                               ^ -1103247342;
                                                         }

                                                         while (true) {
                                                            switch (var17) {
                                                               case -469405538:
                                                                  return null;
                                                               case -469405537:
                                                                  return new bP(var1.toImmutable(), var7, var8, var11);
                                                               case -469405536:
                                                               default:
                                                                  if (var18.u(
                                                                        var2.x,
                                                                        var2.y,
                                                                        var2.z,
                                                                        var11.x,
                                                                        var11.y,
                                                                        var11.z,
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("3b46au0m280jg", 32) ^ 3859808013538034288L)
                                                                     )
                                                                     == null) {
                                                                     var17 = Math.max(
                                                                           2028582755 ^ 942484063 ^ 452732336,
                                                                           665968377
                                                                        )
                                                                        ^ -1103247342;
                                                                  } else {
                                                                     var17 = Math.max(-1768263933, 713446307)
                                                                           / (4)
                                                                        ^ -291183497;
                                                                  }
                                                                  break;
                                                               case -469405535:
                                                                  my.q(-2);
                                                                  var17 = (1194959378) / 9
                                                                        + (180343240)
                                                                     ^ 1357292637;
                                                            }
                                                         }
                                                      case 167720743:
                                                         return null;
                                                      case 167720744:
                                                         if (!var0.hasPlacementFace(
                                                            var7,
                                                            var8,
                                                            var11.add(
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("f3b2qs79hfb8g", 32) ^ -1032350288619000560L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("6droiofq2t1r", 32) ^ 4381601197310158295L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("2fp276nku015r", 32) ^ 2874500759051830459L)
                                                            ),
                                                            var4
                                                         )) {
                                                            var17 = 1683739957;
                                                            var17 = W.z(var17, -1070089376);
                                                         } else {
                                                            var17 = 1081701990;
                                                            var17 = W.y(var17, 1913011300);
                                                         }
                                                   }
                                                }
                                             }

                                             if (var13.length == 0) {
                                                var17 = Math.max(-891144884, -683336560) - (-773883785);
                                             } else {
                                                var17 = -1123839803;
                                                var17 = W.r(var17, 147433007);
                                             }
                                          }
                                    }
                                 }
                           }
                        }
                     case 1705879066:
                     default:
                        if (var3 != null) {
                           var17 = -2131804710;
                           var17 = W.g(var17, 2093191641);
                        } else {
                           var17 = 952187090;
                           var17 = W.f(var17, -1152044494);
                        }
                        break;
                     case 1705879067:
                        if (!var3.equals(var7)) {
                           var17 = (
                                    -994196861 * -1125421039 * (201414711)
                                       ^ -1462741883
                                 )
                                 * 1481162627
                              - -1620429640;
                        } else {
                           var17 = 952187090;
                           var17 = W.h(var17, 1125277581);
                        }
                        break;
                     case 1705879068:
                        throw null;
                  }
               }
            case -840657810:
               gZ.O(Long.parseUnsignedLong("3v4urjha0mo3j", 32) ^ 4581246710437339251L);
               dq.c(1);
               var17 = 292592069;
               var17 = W.a(var17, 103756648);
               break;
            case -840657809:
               return null;
            case -840657808:
            default:
               if (var2 != null) {
                  var17 = 1202684584 - (-1222834037) - (-1028790868);
               } else {
                  var17 = 1395200178;
                  var17 = W.c(var17, 976341898);
               }
               break;
            case -840657807:
               if (var1 != null) {
                  var17 = -917973936;
                  var17 = W.d(var17, -840456310);
               } else {
                  var17 = (1395200178 + (620816140) ^ -1386305859) - 127057044;
               }
         }
      }
   }

   public static boolean w(MinecraftClient var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var6 = -1020064074;
      var6 = W.fa(var6, 1322632301);

      while (true) {
         switch (var6) {
            case -349794841:
               if (var0.player != null) {
                  var6 = -1553726121;
                  var6 = W.eW(var6, -1829546347);
               } else {
                  var6 = ((1202697486) * 269636349 ^ 511765913)
                     - 999698485
                     - (2120468785);
               }
               break;
            case -349794840:
               if (!var0.world.isPosLoaded(var1)) {
                  var6 = (1202697486 * 269636349 ^ 511765913)
                     - (999698485)
                     - 2120468785;
               } else {
                  var6 = -1047328105;
                  var6 = W.eZ(var6, -1290547511);
               }
               break;
            case -349794839:
               return (boolean)(0);
            case -349794838:
               if (var0.world != null) {
                  var6 = (922940436 ^ 2120552359 ^ 1604003778 ^ 2076041458)
                        / 3
                     ^ -816997940;
               } else {
                  var6 = (1202697486 * 269636349 ^ 511765913)
                     - 999698485
                     - (2120468785);
               }
               break;
            case -349794837:
            default:
               if (var0 != null) {
                  var6 = ((-938812280) / (4) ^ -1021348670 ^ 934304551)
                        * (-1040280395)
                     + (967081271);
               } else {
                  var6 = (1202697486 * 269636349 ^ 511765913)
                     - (999698485)
                     - (2120468785);
               }
               break;
            case -349794836:
               qk.j(Double.longBitsToDouble(Long.parseUnsignedLong("6bdbghhkdd77a", 32) ^ -2714139452064228118L));
            case -349794842:
               return x(new lp(var0), var1, var2, var3, var4);
            case -349794835:
               if (var1 != null) {
                  var6 = -86393646;
                  var6 = W.eY(var6, 27349376);
               } else {
                  var6 = 1202697486;
                  var6 = W.eX(var6, 1478778822);
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean x(cC var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var24 = 942011816;
      var24 = W.fI(var24, -42219351);

      while (true) {
         switch (var24) {
            case -423811710:
               if (var2 != null) {
                  var24 = (-52673647 ^ -1134555918 ^ -1790150304)
                     + (1469414027)
                     + 2086066329
                     - (-1021353052);
               } else {
                  var24 = Math.max(1070973506, 983354641) / 6 ^ -333543963;
               }
               break;
            case -423811709:
               if (var3 != null) {
                  var24 = 282801208 / 11
                     - (-1628933759)
                     - 395209895
                     - (1683244768);
               } else {
                  var24 = Math.max(1070973506, 983354641) / 6 ^ -333543963;
               }
               break;
            case -423811708:
               Rotations.setCamRotation(
                  Double.longBitsToDouble(Long.parseUnsignedLong("21kauip0rql6q", 32) ^ 2364775278787253466L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ctjd1cas41hrm", 32) ^ -8148804605380081802L)
               );
               sk.f(12, 0);
               var24 = 1820404303
                  + (742566895)
                  + (-1569980034)
                  + -1395637067
                  - 1979644371;
               break;
            case -423811707:
               return (boolean)((int)117891652L ^ true);
            case -423811706:
               VoxelShape var6 = var0.outline(var1);
               if (var6.isEmpty()) {
                  var24 = -1242790943;
                  var24 = W.fp(var24, 1031918313);
               } else {
                  var24 = ((2013572649) + (-812437692)) / 15
                        + 638839353
                     ^ -1312040736;
               }

               switch (var24) {
                  case -1693311706:
                  default:
                     return (boolean)((int)-682856639L ^ true);
                  case -1693311705:
                     break;
                  case -1693311704:
                     Box var7 = var6.getBoundingBox();
                     Box var8 = var7.offset(var1);
                     if (!y(var8, var2, var3)) {
                        var24 = -43312182;
                        var24 = W.fq(var24, -1817332617);
                     } else {
                        var24 = Math.max(-267959187, -945259401) / 15
                           - -1653691803;
                     }

                     label188:
                     switch (var24) {
                        case 1635827858:
                           BlockPos var9 = var1.offset(var2);
                           List var10 = var0.outlineBoxes(var1);
                           double[] var11 = tM.k(n(var7), m(var10), var1.getX(), var1.getY(), var1.getZ(), var2.ordinal(), var3.x, var3.y, var3.z, var4);
                           if (var11 != null) {
                              var24 = 1329231313;
                              var24 = W.fs(var24, -1521426895);
                           } else {
                              var24 = -220867802;
                              var24 = W.fr(var24, -2057313466);
                           }

                           switch (var24) {
                              case -1545077901:
                                 break label188;
                              case -1545077900:
                                 double var25 = var4 * var4;
                                 Iterator var14 = var10.iterator();
                                 var24 = ((719485171) + (-1540598254) ^ -1503766066)
                                    + -1347751962;

                                 label210:
                                 while (true) {
                                    switch (var24) {
                                       case 419137201:
                                       default:
                                          if (var14.hasNext()) {
                                             var24 = ((-805565517) - 53319745) * (1290118259)
                                                - 1186028932;
                                          } else {
                                             var24 = 2102167048;
                                             var24 = W.fx(var24, 17745295);
                                          }
                                          break;
                                       case 419137202:
                                          Box var15 = (Box)var14.next();
                                          Box var16 = var15.offset(var1);
                                          if (!y(var16, var2, var3)) {
                                             var24 = -1178949033;
                                             var24 = W.fz(var24, -281910579);
                                          } else {
                                             var24 = -1921259569;
                                             var24 = W.fy(var24, 780740092);
                                          }

                                          switch (var24) {
                                             case 165733661:
                                                tk.w(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("fd5n2imsdh4tr", 32) ^ -678105561193475141L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("et5s77m25rfuc", 32) ^ -3357566298897924148L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("fuloqnbjfeur2", 32) ^ -47539881022882974L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("cenma0o38hshf", 32) ^ -8716776426524052945L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("fh6fllsh2v06a", 32) ^ -5133833442660745014L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("2c9f1hqtbo2b6", 32) ^ -7361730012732716698L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("7s7vooa773fbh", 32) ^ 4751289646396325233L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("207su0kffpr2e", 32) ^ -6922140357413245874L)
                                                );
                                                vE.a();
                                             case 165733663:
                                                Vec3d var17 = var16.getCenter();

                                                Vec3d var10000;
                                                switch (switch (<unrepresentable>.a[var2.ordinal()]) {
                                                   case 1 -> (-124900584) * 246448233
                                                      ^ 1368174950
                                                      ^ 1069397824;
                                                   case 2 -> Math.max(
                                                         (589664660)
                                                            * (-236124673)
                                                            / (5)
                                                            * 1974611687,
                                                         159631907
                                                      )
                                                      + (708035619);
                                                   case 3 -> (
                                                            Math.max(
                                                                  169115683 ^ -182761346, -1802882093
                                                               )
                                                               - (-1605594299)
                                                         )
                                                         / (4)
                                                      ^ -2116393031;
                                                   case 4 -> (1570196386) * (-1081049723)
                                                      - (1379777065);
                                                   case 5 -> Math.max(
                                                            -8811665 * 72320339,
                                                            -1426119834
                                                         )
                                                         / 10
                                                      ^ 1864747470;
                                                   case 6 -> {
                                                      var24 = -1245372015;
                                                      yield W.fB(var24, -441478802);
                                                   }
                                                   default -> Math.max(
                                                            Math.max(131494403 ^ 1323212543, -1357084318),
                                                            -806367975
                                                         )
                                                         * 1761819041
                                                      ^ -1740665476;
                                                }) {
                                                   case -1771394309:
                                                      var10000 = new Vec3d(var17.x, var16.maxY, var17.z);
                                                      var24 = ((-1338278729) * (-571988735) ^ -1124063413)
                                                            * (418838769)
                                                         ^ 161207127;
                                                      break;
                                                   case -1771394308:
                                                      dt.l(
                                                         Float.intBitsToFloat(1065353216),
                                                         Float.intBitsToFloat(0),
                                                         (boolean)((int)-1546209174L ^ true)
                                                      );
                                                   case -1771394303:
                                                      var10000 = new Vec3d(var17.x, var17.y, var16.minZ);
                                                      var24 = -1338278729;
                                                      var24 = W.fC(var24, -938681424);
                                                      break;
                                                   case -1771394307:
                                                      var10000 = new Vec3d(var17.x, var16.minY, var17.z);
                                                      var24 = (
                                                               (-1338278729) * (-571988735)
                                                                  ^ -1124063413
                                                            )
                                                            * 418838769
                                                         ^ 161207127;
                                                      break;
                                                   case -1771394306:
                                                      var10000 = new Vec3d(var16.maxX, var17.y, var17.z);
                                                      var24 = (
                                                               (-1338278729) * (-571988735)
                                                                  ^ -1124063413
                                                            )
                                                            * 418838769
                                                         ^ 161207127;
                                                      break;
                                                   case -1771394305:
                                                      var10000 = new Vec3d(var17.x, var17.y, var16.maxZ);
                                                      var24 = (
                                                               (-1338278729) * (-571988735)
                                                                  ^ -1124063413
                                                            )
                                                            * (418838769)
                                                         ^ 161207127;
                                                      break;
                                                   case -1771394304:
                                                   default:
                                                      throw new MatchException(null, null);
                                                   case -1771394302:
                                                      var10000 = new Vec3d(var16.minX, var17.y, var17.z);
                                                      var24 = (-1338278729 * -571988735 ^ -1124063413)
                                                            * 418838769
                                                         ^ 161207127;
                                                }

                                                switch (var24) {
                                                   case 1438221932:
                                                      ai.t(
                                                         2,
                                                         0,
                                                         2,
                                                         2,
                                                         -5,
                                                         1,
                                                         2
                                                      );
                                                   case 1438221931:
                                                   default:
                                                      Vec3d var18 = var10000;
                                                      int[][] var19 = f;
                                                      int var20 = var19.length;
                                                      int var21 = 0;
                                                      var24 = (
                                                            (1729331280 - 1706011930)
                                                                  * 1656867339
                                                               ^ -252803964
                                                         )
                                                         + (-1218779161);

                                                      label208:
                                                      while (true) {
                                                         Vec3d var23;
                                                         label201:
                                                         switch (var24) {
                                                            case 44110778:
                                                               break label188;
                                                            case 44110779:
                                                               var24 = (
                                                                     (719485171) + (-1540598254)
                                                                        ^ -1503766066
                                                                  )
                                                                  + -1347751962;
                                                               continue label210;
                                                            case 44110780:
                                                               int[] var22 = var19[var21];

                                                               switch (switch (<unrepresentable>.b[var2.getAxis().ordinal()]) {
                                                                  case 1 -> (
                                                                        654242863 + -1689265667
                                                                           ^ 591769292
                                                                     )
                                                                     - 1060435397
                                                                     - -1116945051;
                                                                  case 2 -> (-1111289980) * -1873386551 + 15362836;
                                                                  case 3 -> Math.max(681779991, 1926957340)
                                                                     ^ -1766675285;
                                                                  default -> {
                                                                     var24 = 464429992;
                                                                     yield W.fF(var24, 1167800484);
                                                                  }
                                                               }) {
                                                                  case -462838348:
                                                                  default:
                                                                     throw new MatchException(null, null);
                                                                  case -462838347:
                                                                     break label188;
                                                                  case -462838346:
                                                                     var10000 = var18.add(
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("cl3m78slslq60", 32) ^ -3850921522863871808L),
                                                                        G(var22[0], var16.getLengthY()),
                                                                        G(var22[1], var16.getLengthZ())
                                                                     );
                                                                     var24 = 2019648482;
                                                                     var24 = W.fG(var24, 1410753042);
                                                                     break;
                                                                  case -462838345:
                                                                     var10000 = var18.add(
                                                                        G(var22[0], var16.getLengthX()),
                                                                        G(var22[1], var16.getLengthY()),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("d02j5jnev4r8v", 32) ^ -3455838035345511137L)
                                                                     );
                                                                     var24 = (2019648482)
                                                                           / 8
                                                                           / (13)
                                                                        + -1499070904;
                                                                     break;
                                                                  case -462838344:
                                                                     var10000 = var18.add(
                                                                        G(var22[0], var16.getLengthX()),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("rnd5vfo29jm0", 32) ^ 999137193830436544L),
                                                                        G(var22[1], var16.getLengthZ())
                                                                     );
                                                                     var24 = 2019648482
                                                                           / (8)
                                                                           / (13)
                                                                        + -1499070904;
                                                               }

                                                               switch (var24) {
                                                                  case -1479651207:
                                                                     iC.o(
                                                                        256,
                                                                        1,
                                                                        127,
                                                                        0,
                                                                        -1,
                                                                        -4158
                                                                     );
                                                                     vE.c(
                                                                        2,
                                                                        2,
                                                                        0,
                                                                        255,
                                                                        2,
                                                                        -1,
                                                                        7,
                                                                        0
                                                                     );
                                                                  case -1479651208:
                                                                  default:
                                                                     var23 = var10000;
                                                                     if (var3.squaredDistanceTo(var23) <= var25) {
                                                                        var24 = Math.max(
                                                                              -1988650719
                                                                                 * (1084847331),
                                                                              507063661
                                                                           )
                                                                           - (436611406)
                                                                           - (-1610264615);
                                                                     } else {
                                                                        var24 = Math.max(
                                                                              (
                                                                                    -814324165 - (1809958767)
                                                                                       ^ 254622718
                                                                                 )
                                                                                 - -977897476,
                                                                              -222732869
                                                                           )
                                                                           + (-1066146466);
                                                                     }
                                                                     break label201;
                                                               }
                                                            case 44110781:
                                                            default:
                                                               if (var21 < var20) {
                                                                  var24 = -1868773569;
                                                                  var24 = W.fE(var24, -1737521008);
                                                               } else {
                                                                  var24 = -1070688096;
                                                                  var24 = W.fD(var24, -503497429);
                                                               }
                                                               continue;
                                                         }

                                                         while (true) {
                                                            switch (var24) {
                                                               case -1288879335:
                                                                  var21++;
                                                                  var24 = 1729331280;
                                                                  var24 = W.fH(var24, -586981093);
                                                                  continue label208;
                                                               case -1288879334:
                                                                  return (boolean)(1);
                                                               case -1288879333:
                                                                  throw null;
                                                               case -1288879332:
                                                               default:
                                                                  if (var0.allowsPlacementHit(var9, var3, var23)) {
                                                                     var24 = Math.max((-745376804) / 14, 2111349171)
                                                                           + (-1100214920)
                                                                        ^ -1888883663;
                                                                  } else {
                                                                     var24 = Math.max(
                                                                           (
                                                                                 -814324165 - 1809958767
                                                                                    ^ 254622718
                                                                              )
                                                                              - -977897476,
                                                                           -222732869
                                                                        )
                                                                        + (-1066146466);
                                                                  }
                                                            }
                                                         }
                                                      }
                                                }
                                             case 165733662:
                                             default:
                                                var24 = 719485171;
                                                var24 = W.fA(var24, -1036955905);
                                                continue;
                                          }
                                       case 419137203:
                                          return (boolean)(0);
                                       case 419137204:
                                          throw null;
                                    }
                                 }
                              case -1545077899:
                              default:
                                 int var12 = 0;
                                 var24 = (859716089 - 841230665) * 459875297 ^ 1554623670;

                                 label171:
                                 while (true) {
                                    switch (var24) {
                                       case -1396107773:
                                          throw null;
                                       case -1396107772:
                                          return (boolean)((int)-1979762206L ^ true);
                                       case -1396107771:
                                          Vec3d var13 = new Vec3d(
                                             var11[var12], var11[var12 + (1)], var11[var12 + 2]
                                          );
                                          if (var0.allowsPlacementHit(var9, var3, var13)) {
                                             var24 = 1978143416;
                                             var24 = W.fv(var24, 357296968);
                                          } else {
                                             var24 = 1521094328;
                                             var24 = W.fu(var24, 1436275745);
                                          }
                                          break;
                                       case -1396107770:
                                       default:
                                          if (var12 < var11.length) {
                                             var24 = Math.max(613445073, 1556361737) + 1342497788;
                                          } else {
                                             var24 = 1175522603;
                                             var24 = W.ft(var24, 727501103);
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var24) {
                                          case 1193153235:
                                             as.A(
                                                (boolean)(0),
                                                (boolean)((int)-1748560296L ^ true),
                                                (boolean)(0),
                                                (boolean)(0)
                                             );
                                             ur.d(-1, 2);
                                             var24 = -1251496551;
                                             var24 = W.fi(var24, 343658004);
                                             break;
                                          case 1193153236:
                                             var12 += 3;
                                             var24 = 859716089;
                                             var24 = W.fw(var24, 923144169);
                                             continue label171;
                                          case 1193153237:
                                          default:
                                             return (boolean)(1);
                                       }
                                    }
                                 }
                           }
                        case 1635827859:
                        default:
                           return (boolean)((int)-1103582467L ^ true);
                        case 1635827860:
                     }
               }

               as.c(0);
               return rY.a();
            case -423811705:
               if (!Double.isFinite(var4)) {
                  var24 = 1070973506;
                  var24 = W.fo(var24, -1622471056);
               } else {
                  var24 = -421270990;
                  var24 = W.fn(var24, 285707577);
               }
               break;
            case -423811704:
               if (var4 > Double.longBitsToDouble(Long.parseUnsignedLong("6rgu9m0rqjgd2", 32) ^ 7909387129278022050L)) {
                  var24 = -587664558;
                  var24 = W.fm(var24, -1522699850);
               } else {
                  var24 = 1070973506;
                  var24 = W.fl(var24, 2086107499);
               }
               break;
            case -423811703:
            default:
               if (var1 != null) {
                  var24 = 1370556540;
                  var24 = W.fk(var24, 1017563135);
               } else {
                  var24 = 1070973506;
                  var24 = W.fj(var24, -795445436);
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean y(Box var0, Direction var1, Vec3d var2) {
      int var3 = -1852779927;
      var3 = W.di(var3, -1389524295);

      while (true) {
         int var10000;
         switch (var3) {
            case 1940488856:
               if (var2.z <= var0.minZ + Double.longBitsToDouble(Long.parseUnsignedLong("6pnh18fjeb1du", 32) ^ 6035975381074953875L)) {
                  var3 = 1908999140;
                  var3 = W.de(var3, -692454091);
               } else {
                  var3 = ((1745815469) * (-404093189) ^ 1682608349) * 90999189
                     + (147437113);
               }
               continue;
            case 1940488857:
               if (var2.y <= var0.minY + Double.longBitsToDouble(Long.parseUnsignedLong("72qatoonlhshj", 32) ^ 5652979762935935262L)) {
                  var3 = 161160913;
                  var3 = W.db(var3, -1929141454);
               } else {
                  var3 = (1238672495)
                     + -1712977130
                     + -1911903054
                     + (813115750)
                     + -781386495;
               }
               continue;
            case 1940488858:
               var10000 = 1;
               var3 = Math.max(436638381, -784097189) * -1621638567 * (1946405327)
                  - -1475616978
                  - 52458631;
               break;
            case 1940488859:
               throw new MatchException(null, null);
            case 1940488860:
               if (var2.y <= var0.maxY) {
                  var3 = 2070633503;
                  var3 = W.cQ(var3, 859093644);
               } else {
                  var3 = -206850533 + 2147339416;
               }
               continue;
            case 1940488861:
               if (var2.x >= var0.maxX - Double.longBitsToDouble(Long.parseUnsignedLong("4tkg7qoib42dk", 32) ^ 8198857224520354457L)) {
                  var3 = (1955799520) / 12 - -1777505576;
               } else {
                  var3 = Math.max(
                        Math.max(-1669382258, -616514993) + (1635146406),
                        1325415371
                     )
                     - 1195017106
                     + (1810090617);
               }
               continue;
            case 1940488862:
               var10000 = 0;
               var3 = 436638381;
               var3 = W.dc(var3, 37266372);
               break;
            case 1940488863:
            default:
               if (var2.x >= var0.minX) {
                  var3 = 875175622;
                  var3 = W.cO(var3, 1062611702);
               } else {
                  var3 = -1862034003;
                  var3 = W.cN(var3, -1320540437);
               }
               continue;
            case 1940488864:
               var10000 = 1;
               var3 = Math.max(436638381, -784097189)
                     * (-1621638567)
                     * (1946405327)
                  - (-1475616978)
                  - (52458631);
               break;
            case 1940488865:
               if (var2.x <= var0.maxX) {
                  var3 = Math.max(
                           1631197602 * -2098038855 - (1785475763), -1812259915
                        )
                        - -1002169965
                     ^ -420280989;
               } else {
                  var3 = -206850533 + 2147339416;
               }
               continue;
            case 1940488866:
               var10000 = 1;
               var3 = Math.max(436638381, -784097189)
                     * (-1621638567)
                     * (1946405327)
                  - -1475616978
                  - (52458631);
               break;
            case 1940488867:
               var10000 = 0;
               var3 = 436638381;
               var3 = W.df(var3, 1347318928);
               break;
            case 1940488868:
               if (var2.z <= var0.maxZ) {
                  var3 = Math.max(
                        ((-640396091) + -97527940 ^ -765863702)
                           / (11),
                        -2010944410
                     )
                     ^ 1933422373;
               } else {
                  var3 = -206850533 + 2147339416;
               }
               continue;
            case 1940488869:
               var10000 = 1;
               var3 = Math.max(436638381, -784097189) * (-1621638567) * 1946405327
                  - -1475616978
                  - (52458631);
               break;
            case 1940488870:
               return (boolean)(1);
            case 1940488871:
               var10000 = 0;
               var3 = Math.max(436638381, -784097189) * -1621638567 * (1946405327)
                  - (-1475616978)
                  - 52458631;
               break;
            case 1940488872:
               if (var2.y >= var0.maxY - Double.longBitsToDouble(Long.parseUnsignedLong("bgu3dqm0fvgvo", 32) ^ -8691284037280235307L)) {
                  var3 = -949336685;
                  var3 = W.dd(var3, -2095067777);
               } else {
                  var3 = -2081967089 * 2078711635 / 4
                     + (1242426820)
                     - -1069541483;
               }
               continue;
            case 1940488873:
               dt.n(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1073741824));
               ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("2m8kcc10jsquf", 32) ^ 7719887056305810383L));
               var3 = (336507676 - (1372996058)) / (5)
                  ^ 1161077140;
               continue;
            case 1940488874:
               if (var2.z >= var0.minZ) {
                  var3 = (1556060521 * (1545547317) + -1909953474) * (351895441)
                     ^ -699638385;
               } else {
                  var3 = -206850533 + 2147339416;
               }
               continue;
            case 1940488875:
               var10000 = 1;
               var3 = 436638381;
               var3 = W.cZ(var3, -702216093);
               break;
            case 1940488876:
               var10000 = 0;
               var3 = Math.max(436638381, -784097189)
                     * (-1621638567)
                     * (1946405327)
                  - -1475616978
                  - (52458631);
               break;
            case 1940488877:
               var10000 = 1;
               var3 = Math.max(436638381, -784097189) * (-1621638567) * 1946405327
                  - -1475616978
                  - 52458631;
               break;
            case 1940488878:
               if (var2.x <= var0.minX + Double.longBitsToDouble(Long.parseUnsignedLong("8jj730m7o8gcr", 32) ^ -5271791123988741450L)) {
                  var3 = 1353007868;
                  var3 = W.cY(var3, -2128891413);
               } else {
                  var3 = 1538151453;
                  var3 = W.cX(var3, -1778549392);
               }
               continue;
            case 1940488879:
               if (var2.y >= var0.minY) {
                  var3 = ((-2108245887) + -590175617 ^ -1875791443)
                     + (-842548339)
                     + -691479454;
               } else {
                  var3 = -1862034003;
                  var3 = W.cP(var3, 621503894);
               }
               continue;
            case 1940488880:
               var10000 = 0;
               var3 = 436638381;
               var3 = W.dh(var3, 1709540501);
               break;
            case 1940488881:
               if (var2.z >= var0.maxZ - Double.longBitsToDouble(Long.parseUnsignedLong("4dabm9erbkhk8", 32) ^ 8769423995585299877L)) {
                  var3 = (367426661) + 220701536 + 1352360680;
               } else {
                  var3 = 1157962939;
                  var3 = W.dg(var3, 1286286734);
               }
               continue;
            case 1940488882:
               var10000 = 0;
               var3 = 436638381;
               var3 = W.da(var3, 697655883);
               break;
            case 1940488883:
               switch (<unrepresentable>.a[var1.ordinal()]) {
                  case 1:
                     var3 = -723578224;
                     var3 = W.cR(var3, -1081376933);
                     continue;
                  case 2:
                     var3 = 222622208;
                     var3 = W.cS(var3, 1665538903);
                     continue;
                  case 3:
                     var3 = 326553434;
                     var3 = W.cT(var3, 240488099);
                     continue;
                  case 4:
                     var3 = 1880096756;
                     var3 = W.cU(var3, 370415617);
                     continue;
                  case 5:
                     var3 = 657687452;
                     var3 = W.cV(var3, -1123217013);
                     continue;
                  case 6:
                     var3 = ((-1600874199) - (1671124867) ^ 1362365305) + 98318281;
                     continue;
                  default:
                     var3 = 2026255496;
                     var3 = W.cW(var3, -1489834544);
                     continue;
               }
         }

         switch (var3) {
            case 335560501:
               lN.e(-1, -1);
               pk.o(-2);
               return (boolean)sZ.C();
            case 335560502:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static BlockHitResult z(MinecraftClient var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var6 = 1201040604;
      var6 = W.cg(var6, 388340437);

      while (true) {
         switch (var6) {
            case -1605137828:
               if (var0.player != null) {
                  var6 = (681359457) / (7) + (599796136) + 1992696272;
               } else {
                  var6 = 1075202017;
                  var6 = W.cd(var6, -1034889710);
               }
               break;
            case -1605137827:
               if (!var0.world.isPosLoaded(var1)) {
                  var6 = 1075202017;
                  var6 = W.cf(var6, -251444586);
               } else {
                  var6 = ((1952888539) + 936713206 ^ -1742732492 ^ 285112867)
                     + (2070797978);
               }
               break;
            case -1605137826:
               return null;
            case -1605137825:
               throw null;
            case -1605137824:
               return D(new lp(var0), var1, var2, var3, var4);
            case -1605137823:
               if (var1 != null) {
                  var6 = Math.max(
                        (1656158694 + 1900160632) * (-161134227), -1049337129
                     )
                     + (1005581405);
               } else {
                  var6 = (1075202017 * (-1055741329) - 992947459 ^ 789337906)
                     - (-1329828606)
                     + 721733282;
               }
               break;
            case -1605137822:
               if (var0.world != null) {
                  var6 = -623265539;
                  var6 = W.cc(var6, 1986698741);
               } else {
                  var6 = 1075202017;
                  var6 = W.cb(var6, 25611804);
               }
               break;
            case -1605137821:
               if (var2 != null) {
                  var6 = Math.max(
                        -1759140794 + (104099571) - 996065328, 293591727
                     )
                     + 1045968731;
               } else {
                  var6 = ((1075202017) * -1055741329 - (992947459) ^ 789337906)
                     - (-1329828606)
                     + (721733282);
               }
               break;
            case -1605137820:
               if (var3 != null) {
                  var6 = (2116085509) + -324874531 - -898618491;
               } else {
                  var6 = 1075202017;
                  var6 = W.ce(var6, -122479876);
               }
               break;
            case -1605137819:
            default:
               if (var0 != null) {
                  var6 = Math.max(1272393632, 1658797350) - (-1031032124);
               } else {
                  var6 = 1075202017;
                  var6 = W.ca(var6, -1009479411);
               }
         }
      }
   }

   public static BlockHitResult A(MinecraftClient var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var6 = 1989492498;
      var6 = W.ev(var6, 1107958047);

      while (true) {
         switch (var6) {
            case 71336514:
               if (var0.world != null) {
                  var6 = 435750028;
                  var6 = W.eo(var6, -1458528768);
               } else {
                  var6 = (731353676 * (-2054501907) ^ -50010307)
                     + -1189902618;
               }
               break;
            case 71336515:
            default:
               if (var0 != null) {
                  var6 = (
                        (-696425195 / 3 ^ 1490123925) * (-329164967)
                           ^ 1314036611
                     )
                     + -432239561;
               } else {
                  var6 = 731353676;
                  var6 = W.en(var6, -263987809);
               }
               break;
            case 71336516:
               if (var3 != null) {
                  var6 = -899162807 / (5) / (15) + 83325359;
               } else {
                  var6 = 731353676;
                  var6 = W.es(var6, -1701561943);
               }
               break;
            case 71336517:
               if (var2 != null) {
                  var6 = (Math.max(959032153, -1743480242) + 1990935021)
                        * 1388384431
                     ^ -882372450;
               } else {
                  var6 = 731353676;
                  var6 = W.er(var6, 2046013372);
               }
               break;
            case 71336518:
               return C(new lp(var0), var1, var2, var3, var4);
            case 71336520:
               if (var1 != null) {
                  var6 = -684150461;
                  var6 = W.eq(var6, 1802277759);
               } else {
                  var6 = 731353676;
                  var6 = W.ep(var6, 1265268099);
               }
               break;
            case 71336521:
               GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
               mu.b(Long.parseUnsignedLong("c6ggqkarpfpj6", 32) ^ -4376906601683491225L, Long.parseUnsignedLong("s98odo3r05l4", 32) ^ -1019247751523735205L);
            case 71336519:
               return null;
            case 71336522:
               if (!var0.world.isPosLoaded(var1)) {
                  var6 = 731353676;
                  var6 = W.eu(var6, -17290927);
               } else {
                  var6 = 967648876;
                  var6 = W.et(var6, -1826905527);
               }
               break;
            case 71336523:
               if (var0.player != null) {
                  var6 = -408170904 * -157261913 - -815023216;
               } else {
                  var6 = ((731353676) * (-2054501907) ^ -50010307) + -1189902618;
               }
         }
      }
   }

   public static BlockHitResult B(MinecraftClient var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var8 = 981577773;
      var8 = W.cB(var8, 1387515600);

      while (true) {
         switch (var8) {
            case -727909451:
            default:
               if (var0 != null) {
                  var8 = 855809775 * 470645741 + (2003562481) + (-1421601910);
               } else {
                  var8 = Math.max(834269400, 1683469916) + 286217788
                     ^ -1577322715;
               }
               break;
            case -727909450:
               aq.j(2, (boolean)((int)1991192104L ^ true));
               py.l(100);
               return null;
            case -727909449:
               BlockPos var6 = var1.offset(var2);
               BlockState var7 = qY.l(var6);
               return E(new lp(var0), var1, var2, var3, var4, var2x -> ok.d(var7, var3, var2x.getPos()));
            case -727909448:
               if (var2 != null) {
                  var8 = 1506363102;
                  var8 = W.cz(var8, 1745640541);
               } else {
                  var8 = 834269400;
                  var8 = W.cy(var8, 615851404);
               }
               break;
            case -727909447:
               if (var0.player != null) {
                  var8 = 1302380838 / 12 + (1164509341) + (-2000950521);
               } else {
                  var8 = 834269400;
                  var8 = W.cw(var8, 1845510923);
               }
               break;
            case -727909446:
               if (var3 != null) {
                  var8 = Math.max(
                        Math.max(
                           (-2112192607) * 1593031699 * (-1452565227), 1117104744
                        ),
                        1026793334
                     )
                     ^ -1141889708;
               } else {
                  var8 = Math.max(834269400, 1683469916) + 286217788
                     ^ -1577322715;
               }
               break;
            case -727909445:
               if (!var0.world.isPosLoaded(var1)) {
                  var8 = Math.max(834269400, 1683469916) + (286217788)
                     ^ -1577322715;
               } else {
                  var8 = -641950792;
                  var8 = W.cA(var8, 1949763044);
               }
               break;
            case -727909444:
               if (var1 != null) {
                  var8 = -1130640050;
                  var8 = W.cx(var8, -814611415);
               } else {
                  var8 = Math.max(834269400, 1683469916) + (286217788)
                     ^ -1577322715;
               }
               break;
            case -727909443:
               return null;
            case -727909442:
               if (var0.world != null) {
                  var8 = -1086826999;
                  var8 = W.cv(var8, -1308514096);
               } else {
                  var8 = 834269400;
                  var8 = W.cu(var8, 968736667);
               }
         }
      }
   }

   public static BlockHitResult C(cC var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var7 = (Math.max(1755420077, 199723536) ^ -24015731) / (9)
         + (-2003526919)
         + 915766020;

      while (true) {
         switch (var7) {
            case -1285008984:
               return null;
            case -1285008983:
               if (var2 == null) {
                  var7 = (-598943832 + (-1496716479) ^ -629708727) - -1510385419;
               } else {
                  var7 = -1293447431;
                  var7 = W.ei(var7, -486519241);
               }
               break;
            case -1285008982:
               BlockPos var6 = var1.offset(var2);
               return E(var0, var1, var2, var3, var4, var3x -> var0.allowsPlacementHit(var6, var3, var3x.getPos()));
            case -1285008981:
               return null;
            case -1285008980:
            default:
               if (var1 != null) {
                  var7 = Math.max(
                        Math.max(804915065 / (10) + 155032938, 2040630320),
                        389307384
                     )
                     - (-969327993);
               } else {
                  var7 = -598943832;
                  var7 = W.eh(var7, 1034335484);
               }
         }
      }
   }

   public static BlockHitResult D(cC var0, BlockPos var1, Direction var2, Vec3d var3, double var4) {
      return E(var0, var1, var2, var3, var4, null);
   }

   private static BlockHitResult E(cC var0, BlockPos var1, Direction var2, Vec3d var3, double var4, Predicate<BlockHitResult> var6) {
      return F(var0, var1, var2, var3, var4, var6, (boolean)((int)-1443859866L ^ true));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static BlockHitResult F(cC var0, BlockPos var1, Direction var2, Vec3d var3, double var4, Predicate<BlockHitResult> var6, boolean var7) {
      int var35 = -1324383110;
      var35 = W.bl(var35, -1841151291);

      while (true) {
         switch (var35) {
            case -1346788696:
               return null;
            case -1346788695:
               if (var3 != null) {
                  var35 = Math.max((170500951) - -102648477, -2057733981)
                     - 1619938118;
               } else {
                  var35 = (-513150328 * 117863431 ^ 1443775002)
                        - (-419713142)
                     ^ 1916860080;
               }
               break;
            case -1346788694:
               throw null;
            case -1346788693:
               if (var2 != null) {
                  var35 = (380203262 ^ 1327878231 ^ 1186113709) - 1870947675;
               } else {
                  var35 = -513150328;
                  var35 = W.bn(var35, -1054840890);
               }
               break;
            case -1346788692:
            default:
               if (var1 != null) {
                  var35 = ((2081559885) * (-408482533) / 15 - -2039641518)
                        / 9
                     ^ 1584464866;
               } else {
                  var35 = ((-513150328) * 117863431 ^ 1443775002) - -419713142
                     ^ 1916860080;
               }
               break;
            case -1346788691:
               if (!Double.isFinite(var4)) {
                  var35 = -513150328;
                  var35 = W.bq(var35, 41231382);
               } else {
                  var35 = -1772647113;
                  var35 = W.bp(var35, 1991116367);
               }
               break;
            case -1346788690:
               if (var4 > 0.0) {
                  var35 = ((535179349) + -816544346) / 15 ^ 1364747635;
               } else {
                  var35 = -513150328;
                  var35 = W.bo(var35, -1804055729);
               }
               break;
            case -1346788689:
               BlockHitResult var8 = null;
               double var9 = var4 * var4;
               int var11 = Integer.MAX_VALUE;
               List var12 = var0.outlineBoxes(var1);
               double[] var13 = null;
               int var14 = 0;
               var35 = -645535854;
               var35 = W.br(var35, 384111459);

               label415:
               while (true) {
                  double[] var10000;
                  switch (var35) {
                     case 1216101153:
                        if (var13 == null) {
                           var35 = 1875268456;
                           var35 = W.bu(var35, -1057470607);
                        } else {
                           var35 = -2026303845;
                           var35 = W.bt(var35, 1088787453);
                        }
                        continue;
                     case 1216101154:
                        var10000 = null;
                        var35 = 762126585;
                        var35 = W.bw(var35, 446598281);
                        break;
                     case 1216101155:
                        return var8;
                     case 1216101156:
                     default:
                        if (var14 < 2) {
                           var35 = (1006808679) / 14 + 1144186248;
                        } else {
                           var35 = 990490451;
                           var35 = W.bs(var35, -1293099089);
                        }
                        continue;
                     case 1216101157:
                        var10000 = tM.l(var13, var1.getX(), var1.getY(), var1.getZ(), var2.ordinal(), var14);
                        var35 = Math.max(Math.max(762126585, -470053951), -890243956)
                           + -1352956942
                           - 1830958282;
                        break;
                     case 1216101158:
                        if (var13 != null) {
                           var35 = (223651998 + -512710141 ^ -861617447) * (292109599)
                              - 1509481315;
                        } else {
                           var35 = Math.max((-2132576559) - (2132983021), 101379577)
                                 - -1207250723
                              ^ 108799550;
                        }
                        continue;
                     case 1216101159:
                        if (tM.a()) {
                           var35 = Math.max(
                                 (-296954305) * (-2035370875) / 16, 681940393
                              )
                              - -534160768;
                        } else {
                           var35 = Math.max(Math.max(-2026303845 - (1494564317), 2079818433) - -69282345, 1764034721)
                              - (547933563);
                        }
                        continue;
                     case 1216101160:
                        tn.c(10, 2, -1, (boolean)(1));
                        cg.i(
                           100,
                           Double.longBitsToDouble(Long.parseUnsignedLong("fl8di1psi8gp8", 32) ^ 4994969236962296616L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("51sknihi36iq8", 32) ^ 5832891130990250824L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e0brps0d26jre", 32) ^ 6908374356827787118L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5demf7oog34a1", 32) ^ 1637849280519704897L)
                        );
                        return null;
                     case 1216101161:
                        var13 = m(var12);
                        var35 = -2026303845;
                        var35 = W.bv(var35, -2006702177);
                        continue;
                  }

                  while (true) {
                     switch (var35) {
                        case 1873178657:
                        default:
                           double[] var15 = var10000;
                           if (var15 != null) {
                              var35 = 965541621;
                              var35 = W.bx(var35, -133807050);
                           } else {
                              var35 = ((-1412141967) - (1883945245)) * (1650732327)
                                 + 1576561097;
                           }

                           label407:
                           while (true) {
                              int var16;
                              switch (var35) {
                                 case -649560173:
                                    if (var8 != null) {
                                       var35 = Math.max(218770833, 1321304225)
                                             + -979416824
                                             + -1746724145
                                          ^ 1963695084;
                                    } else {
                                       var35 = (-694305414) - 147918764 + 192664008;
                                    }
                                    continue;
                                 case -649560172:
                                    return var8;
                                 case -649560171:
                                    Iterator var36 = var12.iterator();
                                    var35 = -2069992234;
                                    var35 = W.bM(var35, 1584363342);

                                    label372:
                                    while (true) {
                                       Box var38;
                                       Vec3d var39;
                                       switch (var35) {
                                          case 153910382:
                                          default:
                                             if (!var36.hasNext()) {
                                                var35 = -2044332827
                                                      * 1672749195
                                                      / (16)
                                                   ^ -602163690;
                                                continue label407;
                                             }

                                             var35 = 1291849200
                                                   / (9)
                                                   * (726374025)
                                                   * 1498564599
                                                ^ -1943726368;
                                             continue;
                                          case 153910383:
                                             break label372;
                                          case 153910384:
                                             Box var37 = (Box)var36.next();
                                             var38 = var37.offset(var1);
                                             var39 = var38.getCenter();
                                             switch (<unrepresentable>.a[var2.ordinal()]) {
                                                case 1:
                                                   var35 = ((-151601688) + 23795710)
                                                         * -783078719
                                                      ^ -9138387;
                                                   break;
                                                case 2:
                                                   var35 = -620888535 + 511017945 ^ 1751970635;
                                                   break;
                                                case 3:
                                                   var35 = -1238596125;
                                                   var35 = W.bN(var35, 1545558287);
                                                   break;
                                                case 4:
                                                   var35 = 1761093351;
                                                   var35 = W.bO(var35, -1623186737);
                                                   break;
                                                case 5:
                                                   var35 = 645808879;
                                                   var35 = W.bP(var35, 1612508480);
                                                   break;
                                                case 6:
                                                   var35 = Math.max(961568751, 1641289464) - 811985252
                                                      ^ -1603183396;
                                                   break;
                                                default:
                                                   var35 = 1435438248
                                                      - (-719400121)
                                                      - (1369789653)
                                                      - 1039168875
                                                      + (-1219140467)
                                                      + -386949727;
                                             }
                                       }

                                       label369:
                                       while (true) {
                                          switch (var35) {
                                             case -1860210360:
                                                var122 = new Vec3d(var39.x, var38.maxY, var39.z);
                                                var35 = 291328970 * 571645235 - -50614578;
                                                break label369;
                                             case -1860210359:
                                                var122 = new Vec3d(var38.minX, var39.y, var39.z);
                                                var35 = 291328970 * (571645235) - -50614578;
                                                break label369;
                                             case -1860210358:
                                                var122 = new Vec3d(var39.x, var38.minY, var39.z);
                                                var35 = 291328970;
                                                var35 = W.bQ(var35, 1959120239);
                                                break label369;
                                             case -1860210357:
                                                var122 = new Vec3d(var38.maxX, var39.y, var39.z);
                                                var35 = 291328970 * (571645235) - (-50614578);
                                                break label369;
                                             case -1860210356:
                                                var122 = new Vec3d(var39.x, var39.y, var38.maxZ);
                                                var35 = 291328970 * 571645235 - -50614578;
                                                break label369;
                                             case -1860210355:
                                                var122 = new Vec3d(var39.x, var39.y, var38.minZ);
                                                var35 = 291328970 * 571645235 - -50614578;
                                                break label369;
                                             case -1860210354:
                                                mu.b(
                                                   Long.parseUnsignedLong("fjrv0ch4ts6ji", 32) ^ -436883917491004814L,
                                                   Long.parseUnsignedLong("4n0d9vdo8osfj", 32) ^ -5440816722230407668L
                                                );
                                                var35 = -1881471761;
                                                var35 = W.aK(var35, 1779020040);
                                                break;
                                             case -1860210353:
                                             default:
                                                throw new MatchException(null, null);
                                          }
                                       }

                                       switch (var35) {
                                          case 1832051824:
                                          default:
                                             Vec3d var40 = var122;
                                             if (var14 == 0) {
                                                var35 = (1625136815) / 4 + 1317107988;
                                             } else {
                                                var35 = 406257243 + (1317134947);
                                             }

                                             int var123;
                                             switch (var35) {
                                                case 1723392191:
                                                default:
                                                   var123 = 0;
                                                   var35 = Math.max(
                                                         322382246 / 6 - (-1000055129),
                                                         -1101428856
                                                      )
                                                      - (-1203149764);
                                                   break;
                                                case 1723392192:
                                                   rR.a();
                                                case 1723392190:
                                                   var123 = 5;
                                                   var35 = Math.max(
                                                         322382246 / 6
                                                            - -1000055129,
                                                         -1101428856
                                                      )
                                                      - (-1203149764);
                                             }

                                             switch (var35) {
                                                case -2038032030:
                                                   throw null;
                                                case -2038032029:
                                                default:
                                                   int var21 = var123;
                                                   var35 = (-1845084658 - (865514486)) / 7
                                                      + 109723350
                                                      + (753223767);

                                                   label364:
                                                   while (true) {
                                                      double var22;
                                                      double var24;
                                                      double var26;
                                                      int var28;
                                                      int var29;
                                                      label342:
                                                      switch (var35) {
                                                         case 1089285422:
                                                            var22 = Double.longBitsToDouble(Long.parseUnsignedLong("bg9msn7n8dc7u", 32) ^ -5177208030486941442L);
                                                            var24 = Double.longBitsToDouble(Long.parseUnsignedLong("62kcapd3ctutc", 32) ^ 7012538700463537068L);
                                                            var26 = Double.longBitsToDouble(Long.parseUnsignedLong("6081enhqgssvk", 32) ^ 6926587613848433652L);
                                                            var28 = f[var21][0];
                                                            var29 = f[var21][1];
                                                            switch (<unrepresentable>.b[var2.getAxis().ordinal()]) {
                                                               case 1:
                                                                  var35 = -1829457658;
                                                                  var35 = W.aM(var35, 1275014709);
                                                                  break label342;
                                                               case 2:
                                                                  var35 = -1890362383;
                                                                  var35 = W.aN(var35, -248912228);
                                                                  break label342;
                                                               case 3:
                                                                  var35 = -1039843358;
                                                                  var35 = W.aO(var35, -1333306925);
                                                                  break label342;
                                                               default:
                                                                  var35 = (
                                                                           Math.max(-741527177, -1558173659)
                                                                              + 275536738
                                                                        )
                                                                        * (607973255)
                                                                        * 1405172407
                                                                     - -1461511701;
                                                                  break label342;
                                                            }
                                                         case 1089285423:
                                                            break label372;
                                                         case 1089285424:
                                                         default:
                                                            if (var14 == 0) {
                                                               var35 = (
                                                                        (
                                                                              Math.max(-2076247860, -359631281)
                                                                                 ^ -461456411
                                                                           )
                                                                           + (566706389)
                                                                     )
                                                                     * (-603759341)
                                                                  - 186636429;
                                                            } else {
                                                               var35 = 1722142566;
                                                               var35 = W.bR(var35, -2023086257);
                                                            }

                                                            int var10001;
                                                            switch (var35) {
                                                               case 86269406:
                                                                  throw null;
                                                               case 86269407:
                                                                  var10001 = f.length;
                                                                  var35 = (-1365964394)
                                                                     - (1301216627)
                                                                     - 444020237;
                                                                  break;
                                                               case 86269408:
                                                               default:
                                                                  var10001 = 5;
                                                                  var35 = -1365964394 - 1301216627 - (444020237);
                                                            }

                                                            switch (var35) {
                                                               case 1183766037:
                                                                  throw null;
                                                               case 1183766038:
                                                               default:
                                                                  if (var21 < var10001) {
                                                                     var35 = 434440498;
                                                                     var35 = W.bT(var35, 400422571);
                                                                  } else {
                                                                     var35 = -23556469;
                                                                     var35 = W.bS(var35, 739218324);
                                                                  }
                                                                  continue;
                                                            }
                                                         case 1089285425:
                                                            var35 = -2069992234;
                                                            var35 = W.bj(var35, 1514014372);
                                                            continue label372;
                                                      }

                                                      while (true) {
                                                         switch (var35) {
                                                            case 1384797806:
                                                               Vec3d var30 = var40.add(var22, var24, var26)
                                                                  .add(
                                                                     -var2.getOffsetX()
                                                                        * Double.longBitsToDouble(Long.parseUnsignedLong("b5nsf147ebgb", 32) ^ 4218969716454812966L),
                                                                     -var2.getOffsetY()
                                                                        * Double.longBitsToDouble(Long.parseUnsignedLong("3bhtifp1nm3f2", 32) ^ 782927718607441615L),
                                                                     -var2.getOffsetZ()
                                                                        * Double.longBitsToDouble(Long.parseUnsignedLong("3tdo7lvn81140", 32) ^ 120806971885275053L)
                                                                  );
                                                               BlockHitResult var31 = var0.raycast(var3, var30);
                                                               if (var31.getType() == Type.BLOCK) {
                                                                  var35 = Math.max(
                                                                        Math.max(
                                                                           -1190697777
                                                                              * 1409009501,
                                                                           -2114493205
                                                                        ),
                                                                        -1408615612
                                                                     )
                                                                     ^ -1331692005;
                                                               } else {
                                                                  var35 = Math.max(-882944035, 6771470)
                                                                     - 207872774
                                                                     + (1738212894);
                                                               }

                                                               label356:
                                                               while (true) {
                                                                  switch (var35) {
                                                                     case 1537111590:
                                                                        var21++;
                                                                        var35 = -1845084658;
                                                                        var35 = W.bi(var35, -1390494376);
                                                                        continue label364;
                                                                     case 1537111591:
                                                                        var35 = Math.max(-882944035, 6771470)
                                                                           - 207872774
                                                                           + (1738212894);
                                                                        break;
                                                                     case 1537111592:
                                                                     default:
                                                                        if (var1.equals(var31.getBlockPos())) {
                                                                           var35 = -532629176;
                                                                           var35 = W.aS(var35, -1454966143);
                                                                        } else {
                                                                           var35 = -882944035;
                                                                           var35 = W.aR(var35, -96507394);
                                                                        }
                                                                        break;
                                                                     case 1537111593:
                                                                        double var32 = var3.squaredDistanceTo(var31.getPos());
                                                                        if (var14 == 0) {
                                                                           var35 = Math.max(1254178485, -734733826)
                                                                                 - -1413399446
                                                                              ^ -1608346938
                                                                              ^ -957409894;
                                                                        } else {
                                                                           var35 = -37601503;
                                                                           var35 = W.aY(var35, 1694838432);
                                                                        }

                                                                        int var124;
                                                                        switch (var35) {
                                                                           case -103971562:
                                                                              var124 = Math.max(Math.abs(var28), Math.abs(var29));
                                                                              var35 = (
                                                                                    (-1533092355 + -327290399)
                                                                                          / (3)
                                                                                          * 1135256629
                                                                                       ^ 250898805
                                                                                 )
                                                                                 + (-1793327471);
                                                                              break;
                                                                           case -103971561:
                                                                           default:
                                                                              var124 = 0;
                                                                              var35 = (
                                                                                    ((-1533092355) + (-327290399))
                                                                                          / 3
                                                                                          * 1135256629
                                                                                       ^ 250898805
                                                                                 )
                                                                                 + (-1793327471);
                                                                              break;
                                                                           case -103971560:
                                                                              break label372;
                                                                        }

                                                                        while (true) {
                                                                           switch (var35) {
                                                                              case -1780750106:
                                                                              default:
                                                                                 int var34 = var124;
                                                                                 if (var32 > var4 * var4) {
                                                                                    var35 = -882944035;
                                                                                    var35 = W.aZ(var35, 1238350926);
                                                                                    continue label356;
                                                                                 }

                                                                                 var35 = -1952694924;
                                                                                 var35 = W.ba(var35, -1687403196);

                                                                                 while (true) {
                                                                                    switch (var35) {
                                                                                       case 143647296:
                                                                                          return var31;
                                                                                       case 143647297:
                                                                                       default:
                                                                                          if (var34 > var11) {
                                                                                             var35 = -882944035;
                                                                                             var35 = W.bb(var35, -1512354517);
                                                                                             continue label356;
                                                                                          }

                                                                                          var35 = 927256565;
                                                                                          var35 = W.bc(var35, -858523628);
                                                                                          break;
                                                                                       case 143647298:
                                                                                          if (var34 == var11) {
                                                                                             var35 = Math.max(
                                                                                                   2004583987
                                                                                                      * (1068428193),
                                                                                                   -656688366
                                                                                                )
                                                                                                - (1140479182);
                                                                                          } else {
                                                                                             var35 = 1626396012
                                                                                                   * (1117432003)
                                                                                                ^ 385258243;
                                                                                          }
                                                                                          break;
                                                                                       case 143647299:
                                                                                          var11 = var34;
                                                                                          var9 = var32;
                                                                                          var8 = var31;
                                                                                          var35 = -882944035;
                                                                                          var35 = W.bh(var35, 119763997);
                                                                                          continue label356;
                                                                                       case 143647300:
                                                                                          var35 = -882944035;
                                                                                          var35 = W.be(var35, -1788919640);
                                                                                          continue label356;
                                                                                       case 143647301:
                                                                                          if (var32 > var9) {
                                                                                             var35 = 1838835861;
                                                                                             var35 = W.bd(var35, -2059219278);
                                                                                          } else {
                                                                                             var35 = (1626396012)
                                                                                                   * 1117432003
                                                                                                ^ 385258243;
                                                                                          }
                                                                                          break;
                                                                                       case 143647302:
                                                                                          return null;
                                                                                       case 143647303:
                                                                                          if (var7) {
                                                                                             var35 = 1387860336;
                                                                                             var35 = W.bg(var35, -946343371);
                                                                                          } else {
                                                                                             var35 = -906684564;
                                                                                             var35 = W.bf(var35, -473130940);
                                                                                          }
                                                                                    }
                                                                                 }
                                                                              case -1780750105:
                                                                                 oX.f(
                                                                                    -1,
                                                                                    16,
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("386jvo09qe8lb", 32) ^ -8364732894947106133L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("7fpc5fa16p18d", 32) ^ 8639458221400818957L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("amq7l5ppojsgb", 32) ^ -1492673696617598453L
                                                                                    ),
                                                                                    1
                                                                                 );
                                                                                 mD.a(Float.intBitsToFloat(0));
                                                                                 var35 = 1028118440;
                                                                                 var35 = W.bm(var35, -959949016);
                                                                           }
                                                                        }
                                                                     case 1537111594:
                                                                        if (var31.getSide() != var2) {
                                                                           var35 = -551045850;
                                                                           var35 = W.aT(var35, -1423312431);
                                                                        } else {
                                                                           var35 = (1089662260 / 6 ^ -1589704970)
                                                                                 - 1196668472
                                                                              ^ 1057365357;
                                                                        }
                                                                        break;
                                                                     case 1537111595:
                                                                        if (var6 != null) {
                                                                           var35 = 1728766126;
                                                                           var35 = W.aV(var35, -370126860);
                                                                        } else {
                                                                           var35 = 1127278211;
                                                                           var35 = W.aU(var35, 665258962);
                                                                        }
                                                                        break;
                                                                     case 1537111596:
                                                                        var35 = Math.max(-882944035, 6771470)
                                                                           - 207872774
                                                                           + (1738212894);
                                                                        break;
                                                                     case 1537111597:
                                                                        bR.i(-14880, -1, 2.0);
                                                                        fg.u(
                                                                           255,
                                                                           0,
                                                                           100,
                                                                           1
                                                                        );
                                                                        var35 = 484913042;
                                                                        var35 = W.aL(var35, 1356383931);
                                                                        break;
                                                                     case 1537111598:
                                                                        if (!var6.test(var31)) {
                                                                           var35 = 1633189809;
                                                                           var35 = W.aX(var35, -1836259737);
                                                                        } else {
                                                                           var35 = 1127278211;
                                                                           var35 = W.aW(var35, -174708765);
                                                                        }
                                                                  }
                                                               }
                                                            case 1384797807:
                                                               var22 = G(var28, var38.getLengthX());
                                                               var24 = G(var29, var38.getLengthY());
                                                               var35 = -741527177;
                                                               var35 = W.aQ(var35, 289409729);
                                                               break;
                                                            case 1384797809:
                                                               var22 = G(var28, var38.getLengthX());
                                                               var26 = G(var29, var38.getLengthZ());
                                                               var35 = (
                                                                        Math.max(-741527177, -1558173659)
                                                                           + (275536738)
                                                                     )
                                                                     * (607973255)
                                                                     * 1405172407
                                                                  - -1461511701;
                                                               break;
                                                            case 1384797810:
                                                               ua.m(11, Float.intBitsToFloat(-1061158912));
                                                            case 1384797808:
                                                            default:
                                                               var24 = G(var28, var38.getLengthY());
                                                               var26 = G(var29, var38.getLengthZ());
                                                               var35 = -741527177;
                                                               var35 = W.aP(var35, 286715127);
                                                         }
                                                      }
                                                   }
                                             }
                                          case 1832051825:
                                             throw null;
                                       }
                                    }

                                    Command.requireWorld();
                                    return null;
                                 case -649560170:
                                    var14++;
                                    var35 = -645535854;
                                    var35 = W.bk(var35, -2120424087);
                                    continue label415;
                                 case -649560169:
                                    jE.e(
                                       -1,
                                       9,
                                       -8,
                                       -7,
                                       -1
                                    );
                                    mK.f(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6r1duk493qav8", 32) ^ -3286010754091897880L),
                                       2.0,
                                       (boolean)((int)2023641505L ^ true),
                                       1
                                    );
                                    var35 = (1859661159) + 307398441 + (-2045701946);
                                    continue;
                                 case -649560168:
                                 default:
                                    var16 = 0;
                                    var35 = (1067310386) / 5 ^ 1030737529;
                              }

                              label404:
                              while (true) {
                                 label429: {
                                    int var18;
                                    BlockHitResult var19;
                                    switch (var35) {
                                       case 836166209:
                                          break label429;
                                       case 836166210:
                                          var35 = 1359442675;
                                          var35 = W.bL(var35, 5823661);
                                          continue label407;
                                       case 836166211:
                                          Vec3d var17 = new Vec3d(
                                             var15[var16], var15[var16 + 1], var15[var16 + (2)]
                                          );
                                          var18 = (int)var15[var16 + (3)];
                                          var19 = var0.raycast(var3, var17);
                                          if (var19.getType() == Type.BLOCK) {
                                             var35 = (1005209283 + (-326303821) - (-940596443))
                                                   / (2)
                                                - (-2065574425)
                                                + 142120083;
                                          } else {
                                             var35 = 1452811095;
                                             var35 = W.bA(var35, 1030363998);
                                          }
                                          break;
                                       case 836166212:
                                       default:
                                          if (var16 < var15.length) {
                                             var35 = -1033049217;
                                             var35 = W.bz(var35, -342947571);
                                          } else {
                                             var35 = 863096676;
                                             var35 = W.by(var35, 553298135);
                                          }
                                          continue;
                                    }

                                    label398:
                                    while (true) {
                                       switch (var35) {
                                          case -1277521837:
                                             var35 = 1452811095;
                                             var35 = W.bD(var35, 8342186);
                                             break;
                                          case -1277521836:
                                          default:
                                             if (var1.equals(var19.getBlockPos())) {
                                                var35 = -802865680;
                                                var35 = W.bC(var35, 119400525);
                                             } else {
                                                var35 = 1452811095;
                                                var35 = W.bB(var35, 1678868798);
                                             }
                                             break;
                                          case -1277521835:
                                             if (!var6.test(var19)) {
                                                var35 = 1048939769;
                                                var35 = W.bF(var35, 1210932246);
                                             } else {
                                                var35 = (-1779459537 ^ -959877607 ^ 1645278694)
                                                      / 9
                                                   + (-1369257718);
                                             }
                                             break;
                                          case -1277521834:
                                             if (var19.getSide() != var2) {
                                                var35 = (
                                                      (-791577115 + (-371588238)) / (7)
                                                         ^ 886850229
                                                   )
                                                   - 250229297;
                                             } else {
                                                var35 = Math.max(
                                                      Math.max((-1268983668) - -2068264903, -1898036260),
                                                      1691655465
                                                   )
                                                   - -1325789999;
                                             }
                                             break;
                                          case -1277521833:
                                             var35 = (
                                                   -1804918003
                                                         - (662250748)
                                                         + 1579871054
                                                      ^ -774979753
                                                )
                                                - (1727514031);
                                             break;
                                          case -1277521832:
                                             if (var6 != null) {
                                                var35 = (
                                                         (-544665331) / 9 * 1661406157
                                                            + (-2116540887)
                                                      )
                                                      * (-220726483)
                                                   + 470514450;
                                             } else {
                                                var35 = -1779459537;
                                                var35 = W.bE(var35, -1884054854);
                                             }
                                             break;
                                          case -1277521831:
                                             var16 += 4;
                                             var35 = 1067310386;
                                             var35 = W.bK(var35, -1354000092);
                                             continue label404;
                                          case -1277521830:
                                             double var20 = var3.squaredDistanceTo(var19.getPos());
                                             if (var20 > var4 * var4) {
                                                var35 = 1452811095;
                                                var35 = W.bG(var35, 1164039279);
                                                break;
                                             } else {
                                                var35 = (Math.max(-1654349531, -228830418) ^ -287089786)
                                                   + (-740437036)
                                                   - 1249456476;

                                                while (true) {
                                                   switch (var35) {
                                                      case -1507611874:
                                                         if (var20 > var9) {
                                                            var35 = 43690604
                                                               + (-634860554)
                                                               - 916441923;
                                                         } else {
                                                            var35 = Math.max(-1997160918, -1815640938)
                                                                  * (-1329561695)
                                                               ^ -572299405;
                                                         }
                                                         break;
                                                      case -1507611873:
                                                         var35 = (
                                                               -1804918003 - 662250748 + 1579871054
                                                                  ^ -774979753
                                                            )
                                                            - 1727514031;
                                                         continue label398;
                                                      case -1507611872:
                                                      default:
                                                         if (var18 > var11) {
                                                            var35 = 1452811095;
                                                            var35 = W.bH(var35, 2073833705);
                                                            continue label398;
                                                         }

                                                         var35 = 1726724876
                                                            + 1060630549;
                                                         break;
                                                      case -1507611871:
                                                         if (var18 == var11) {
                                                            var35 = (
                                                                     (-1257305038) * -1574461605
                                                                        + (-1485891306)
                                                                  )
                                                                  / 14
                                                               + -1464439977;
                                                         } else {
                                                            var35 = Math.max(-1997160918, -1815640938)
                                                                  * (-1329561695)
                                                               ^ -572299405;
                                                         }
                                                         break;
                                                      case -1507611870:
                                                         break label429;
                                                      case -1507611869:
                                                         return var19;
                                                      case -1507611868:
                                                         var11 = var18;
                                                         var9 = var20;
                                                         var8 = var19;
                                                         var35 = 1452811095;
                                                         var35 = W.bJ(var35, -348576019);
                                                         continue label398;
                                                      case -1507611867:
                                                         if (var7) {
                                                            var35 = Math.max(
                                                                     (1171184612 - 337655010)
                                                                        * -1357282765,
                                                                     -983664177
                                                                  )
                                                                  / 5
                                                               - (1735104190);
                                                         } else {
                                                            var35 = 1344838068;
                                                            var35 = W.bI(var35, -390605450);
                                                         }
                                                   }
                                                }
                                             }
                                          case -1277521829:
                                             hu.g();
                                             nQ.s(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("a2ae8irvqouvf", 32) ^ -2222024390270485521L),
                                                0,
                                                -1,
                                                3,
                                                2,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("e3hk6v8bq673l", 32) ^ -2434610139850662795L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4lkq8g5bbvm5r", 32) ^ 790179979970205883L)
                                             );
                                             return null;
                                       }
                                    }
                                 }

                                 rK.a();
                                 x.n(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f1aj3buem3tup", 32) ^ -5724528814027835431L),
                                    1000,
                                    (boolean)((int)795494896L ^ true),
                                    127
                                 );
                                 return null;
                              }
                           }
                        case 1873178658:
                           mJ.f(
                              2,
                              2,
                              -4,
                              -1,
                              -8,
                              -1,
                              100,
                              -5,
                              14,
                              -1
                           );
                           J.C(-1, 13105, 2);
                           var35 = (89370477) * -1061268529 * 215297655
                              ^ 1774269630;
                     }
                  }
               }
         }
      }
   }

   private static double G(int var0, double var1) {
      int var3 = ((-58691969) + (-2071430713)) / 3 - (359515475)
         ^ -2119033940;

      double var10000;
      label26:
      while (true) {
         switch (var3) {
            case 1099810498:
               var10000 = -var1 * Double.longBitsToDouble(Long.parseUnsignedLong("75eieusra6dhe", 32) ^ 5576853435126786198L);
               var3 = -948262112;
               var3 = W.fM(var3, -1028975635);
               break label26;
            case 1099810500:
               dp.a();
            case 1099810499:
            default:
               switch (var0) {
                  case -2:
                     var3 = 1681630568 / 14 - -557297185
                        ^ 1777157588;
                     continue;
                  case -1:
                     var3 = 752679451 / (15) ^ 1131441280;
                     continue;
                  case 0:
                     var3 = (124787564) * 411942429 + (-83590261);
                     continue;
                  case 1:
                     var3 = 1339355425;
                     var3 = W.fJ(var3, -2134263145);
                     continue;
                  case 2:
                     var3 = 1510595725;
                     var3 = W.fK(var3, 1359017411);
                     continue;
                  default:
                     var3 = (124787564) * 411942429 + (-83590261);
                     continue;
               }
            case 1099810501:
               var10000 = Math.min(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6g58otu0bnlt6", 32) ^ 6323443167414043613L),
                  var1 * Double.longBitsToDouble(Long.parseUnsignedLong("28u9b19gkora5", 32) ^ 1990787383902467295L)
               );
               var3 = (-948262112) + -1244904408 + (1921193104);
               break label26;
            case 1099810502:
               var10000 = -Math.min(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4p56lstnhk6ur", 32) ^ 8304830153858748320L),
                  var1 * Double.longBitsToDouble(Long.parseUnsignedLong("d31gol9s1hus8", 32) ^ -1270154510068522478L)
               );
               var3 = (-948262112) + (-1244904408) + 1921193104;
               break label26;
            case 1099810503:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("f7jhptbn7bk9i", 32) ^ -878701196104838862L);
               var3 = -948262112 + -1244904408 + 1921193104;
               break label26;
            case 1099810504:
               var10000 = var1 * Double.longBitsToDouble(Long.parseUnsignedLong("1rhdse3f65ngs", 32) ^ 2457562562345549988L);
               var3 = -948262112;
               var3 = W.fL(var3, 237619948);
               break label26;
         }
      }

      switch (var3) {
         case -271973417:
            throw null;
         case -271973416:
         default:
            return var10000;
      }
   }

   static {
double[] var10000 = new double[3];
      var10000[0] = Double.longBitsToDouble(Long.parseUnsignedLong("ahirpgjvchp3r", 32) ^ -7557317914267291648L);
      var10000[1] = Double.longBitsToDouble(Long.parseUnsignedLong("6haaka1kug7sp", 32) ^ 6289651058950545305L);
      var10000[2] = Double.longBitsToDouble(Long.parseUnsignedLong("c48lvc569674a", 32) ^ -160020800311924407L);
      d = var10000;
      int[][] var0 = new int[25][];
      int var10002 = 0;
      int[] var10003 = new int[2];
      var10003[0] = 0;
      var10003[1] = 0;
      var0[var10002] = var10003;
      var10002 = 1;
      var10003 = new int[2];
      var10003[0] = 1;
      var10003[1] = 0;
      var0[var10002] = var10003;
      var10002 = 2;
      var10003 = new int[2];
      var10003[0] = -1;
      var10003[1] = 0;
      var0[var10002] = var10003;
      var10002 = 3;
      var10003 = new int[2];
      var10003[0] = 0;
      var10003[1] = 1;
      var0[var10002] = var10003;
      var10002 = 4;
      var10003 = new int[2];
      var10003[0] = 0;
      var10003[1] = -1;
      var0[var10002] = var10003;
      var10002 = 5;
      var10003 = new int[2];
      var10003[0] = 1;
      var10003[1] = 1;
      var0[var10002] = var10003;
      var10002 = 6;
      var10003 = new int[2];
      var10003[0] = 1;
      var10003[1] = -1;
      var0[var10002] = var10003;
      var10002 = 7;
      var10003 = new int[2];
      var10003[0] = -1;
      var10003[1] = 1;
      var0[var10002] = var10003;
      var10002 = 8;
      var10003 = new int[2];
      var10003[0] = -1;
      var10003[1] = -1;
      var0[var10002] = var10003;
      var10002 = 9;
      var10003 = new int[2];
      var10003[0] = 2;
      var10003[1] = 0;
      var0[var10002] = var10003;
      var10002 = 10;
      var10003 = new int[2];
      var10003[0] = -2;
      var10003[1] = 0;
      var0[var10002] = var10003;
      var10002 = 11;
      var10003 = new int[2];
      var10003[0] = 0;
      var10003[1] = 2;
      var0[var10002] = var10003;
      var10002 = 12;
      var10003 = new int[2];
      var10003[0] = 0;
      var10003[1] = -2;
      var0[var10002] = var10003;
      var10002 = 13;
      var10003 = new int[2];
      var10003[0] = 2;
      var10003[1] = 1;
      var0[var10002] = var10003;
      var10002 = 14;
      var10003 = new int[2];
      var10003[0] = 2;
      var10003[1] = -1;
      var0[var10002] = var10003;
      var10002 = 15;
      var10003 = new int[2];
      var10003[0] = -2;
      var10003[1] = 1;
      var0[var10002] = var10003;
      var10002 = 16;
      var10003 = new int[2];
      var10003[0] = -2;
      var10003[1] = -1;
      var0[var10002] = var10003;
      var10002 = 17;
      var10003 = new int[2];
      var10003[0] = 1;
      var10003[1] = 2;
      var0[var10002] = var10003;
      var10002 = 18;
      var10003 = new int[2];
      var10003[0] = -1;
      var10003[1] = 2;
      var0[var10002] = var10003;
      var10002 = 19;
      var10003 = new int[2];
      var10003[0] = 1;
      var10003[1] = -2;
      var0[var10002] = var10003;
      var10002 = 20;
      var10003 = new int[2];
      var10003[0] = -1;
      var10003[1] = -2;
      var0[var10002] = var10003;
      var10002 = 21;
      var10003 = new int[2];
      var10003[0] = 2;
      var10003[1] = 2;
      var0[var10002] = var10003;
      var10002 = 22;
      var10003 = new int[2];
      var10003[0] = 2;
      var10003[1] = -2;
      var0[var10002] = var10003;
      var10002 = 23;
      var10003 = new int[2];
      var10003[0] = -2;
      var10003[1] = 2;
      var0[var10002] = var10003;
      var10002 = 24;
      var10003 = new int[2];
      var10003[0] = -2;
      var10003[1] = -2;
      var0[var10002] = var10003;
      f = var0;
   }

}
