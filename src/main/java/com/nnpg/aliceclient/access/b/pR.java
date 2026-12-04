package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.OptimizationBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class pR {
private pR() {
   }

   public static List<BlockPos> a(
      MinecraftClient var0, R var1, BlockPos var2, BlockState var3, double var4, int var6, Set<BlockPos> var7, Predicate<BlockPos> var8
   ) {
      return c(var0, var1, var2, var3, var4, var6, var7, var8, (boolean)(0));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static List<BlockPos> b(
      MinecraftClient var0, R var1, BlockPos var2, BlockState var3, double var4, int var6, Set<BlockPos> var7, Predicate<BlockPos> var8, BooleanSupplier var9
   ) {
      int var11 = -2114354746;
      var11 = fC.at(var11, -2085968021);

      RuntimeException var10000;
      label103:
      while (true) {
         switch (var11) {
            case 1132255100:
               if (!var3.isOf(Blocks.GLASS)) {
                  var11 = 47380789;
                  var11 = fC.al(var11, -813856251);
               } else {
                  var11 = 2126851954;
                  var11 = fC.ak(var11, 1973381727);
               }
               break;
            case 1132255101:
               return c(var0, var1, var2, null, var4, var6, var7, var8, (boolean)(1));
            case 1132255102:
            default:
               if (var0 != null) {
                  var11 = -640647969;
                  var11 = fC.af(var11, 1492407241);
               } else {
                  var11 = 484386275;
                  var11 = fC.ae(var11, 1169524003);
               }
               break;
            case 1132255103:
               if (var0.world != null) {
                  var11 = Math.max(
                        -1057377307 * 1966718505 + (-103370663), -1428775707
                     )
                     + (1903853561)
                     + -441654909;
               } else {
                  var11 = 484386275;
                  var11 = fC.ag(var11, -74916045);
               }
               break;
            case 1132255104:
               label98: {
                  try {
                     if (var9.getAsBoolean()) {
                        break label98;
                     }
                  } catch (RuntimeException var14) {
                     var10000 = var14;
                     var11 = -1593002779;
                     var11 = fC.as(var11, 463783628);
                     switch (var11) {
                        case 955566599:
                           throw null;
                        case 955566600:
                        default:
                           break label103;
                     }
                  }

                  var11 = (-1163231325) - (-2050758266) + -1610010553 + -1087033097 - 1353195475;
                  break;
               }

               var11 = Math.max(-1241271609, 116768018) ^ 1166633619;
               break;
            case 1132255105:
               var11 = (
                     9985304 + (1666596018) - 705101362
                        ^ -1513474476
                  )
                  - (1487984207);
               break;
            case 1132255106:
               if (var2 != null) {
                  var11 = -302782597;
                  var11 = fC.ai(var11, 1382832626);
               } else {
                  var11 = 484386275;
                  var11 = fC.ah(var11, -423472892);
               }
               break;
            case 1132255107:
               if (var0.world.isPosLoaded(var2)) {
                  var11 = -983553242;
                  var11 = fC.ao(var11, 1852241894);
               } else {
                  var11 = (Math.max(484386275, 327710898) ^ -1690442084) - (1147530234);
               }
               break;
            case 1132255108:
               if (var3 != null) {
                  var11 = -1750142888;
                  var11 = fC.aj(var11, 1864206168);
               } else {
                  var11 = (Math.max(484386275, 327710898) ^ -1690442084)
                     - 1147530234;
               }
               break;
            case 1132255109:
               return List.of();
            case 1132255110:
               if (!var3.equals(var0.world.getBlockState(var2))) {
                  var11 = 484386275;
                  var11 = fC.aq(var11, -816339586);
               } else {
                  var11 = -1206602552;
                  var11 = fC.ap(var11, -1631369573);
               }
               break;
            case 1132255111:
               label92: {
                  try {
                     if (var9 == null) {
                        break label92;
                     }
                  } catch (RuntimeException var13) {
                     var10000 = var13;
                     var11 = -1593002779;
                     var11 = fC.as(var11, 463783628);
                     switch (var11) {
                        case 955566599:
                           throw null;
                        case 955566600:
                        default:
                           break label103;
                     }
                  }

                  var11 = (-959834420) * (510721337) * (486925333)
                        - -2128376253
                     ^ 1465721975
                     ^ 748746350;
                  break;
               }

               var11 = (-1163231325)
                  - -2050758266
                  + -1610010553
                  + -1087033097
                  - (1353195475);
               break;
            case 1132255112:
               try {
                  var37 = List.of();
               } catch (RuntimeException var12) {
                  var10000 = var12;
                  var11 = -1593002779;
                  var11 = fC.as(var11, 463783628);
                  switch (var11) {
                     case 955566599:
                        throw null;
                     case 955566600:
                     default:
                        break label103;
                  }
               }

               var11 = 1523360367;
               var11 = fC.ar(var11, -1639445528);
               switch (var11) {
                  case 232815225:
                     oY.f(
                        Double.longBitsToDouble(Long.parseUnsignedLong("2obtc847gq9vi", 32) ^ 1427549002325108722L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ebk79eqs456q3", 32) ^ 6494447358775040835L),
                        (boolean)(0)
                     );
                     return uC.e(-11261, 8);
                  case 232815226:
                  default:
                     return var37;
               }
            case 1132255113:
               throw null;
            case 1132255114:
               if (var3.getBlock() instanceof StainedGlassBlock) {
                  var11 = 2126851954;
                  var11 = fC.an(var11, 510291832);
               } else {
                  var11 = 484386275;
                  var11 = fC.am(var11, -1551664425);
               }
         }
      }

      RuntimeException var10 = var10000;
      ReportOnce.report("AutoBuild HopperSupportGeometry lease", var10);
      return List.of();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static List<BlockPos> c(
      final MinecraftClient var0, R var1, BlockPos var2, BlockState var3, double var4, int var6, Set<BlockPos> var7, Predicate<BlockPos> var8, boolean var9
   ) {
      int var15 = -328133843;
      var15 = fC.aQ(var15, 352425733);

      while (true) {
         switch (var15) {
            case -1203284983:
               if (var0.player != null) {
                  var15 = Math.max(
                           Math.max(Math.max(-1108637995, 926254832), 1504996154),
                           -2114983234
                        )
                        + 1076536687
                     ^ 563627175;
               } else {
                  var15 = -1260329629;
                  var15 = fC.aG(var15, 544864085);
               }
               break;
            case -1203284982:
               jn.x(Double.longBitsToDouble(Long.parseUnsignedLong("2pafreog08j7s", 32) ^ 1394422044409744636L), 0);
               aG.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6msm55b8qijg7", 32) ^ 3110796755326291463L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("55hrvu7kcn5rp", 32) ^ 1341650415972489081L)
               );
               return null;
            case -1203284981:
               if (var2 != null) {
                  var15 = (-538577349 + 588411121 ^ -10458179) + -1162918016;
               } else {
                  var15 = Math.max(
                        -1485959963 * 225552939 / (8),
                        1408347155
                     )
                     ^ -340330493;
               }
               break;
            case -1203284980:
               if (var0.world != null) {
                  var15 = -1543665038;
                  var15 = fC.aF(var15, -830179480);
               } else {
                  var15 = -1260329629;
                  var15 = fC.aE(var15, -1739966323);
               }
               break;
            case -1203284979:
               final bJ var10 = var1.v(var0, var8);
               if (var10 == null) {
                  var15 = Math.max(
                        Math.max(-1031100310 + 1204696577, 192767213)
                           ^ -1711159620,
                        -1934466898
                     )
                     ^ 3547089;
               } else {
                  var15 = Math.max(
                        Math.max(
                           -873025816 * (834833171) ^ -1307353441, -149384729
                        ),
                        -596346451
                     )
                     - 1707988072;
               }

               RuntimeException var10000;
               label134:
               while (true) {
                  List var44;
                  switch (var15) {
                     case -1857372803:
                        try {
                           var44 = var3.getCollisionShape(var0.world, var2, ShapeContext.of(var0.player))
                              .getBoundingBoxes()
                              .stream()
                              .map(var1x -> var1x.offset(var2))
                              .toList();
                        } catch (RuntimeException var18) {
                           var10000 = var18;
                           var15 = 1986938357 * 1446244545
                              + 373416636
                              + (-1812950536);
                           switch (var15) {
                              case -1833311640:
                                 throw null;
                              case -1833311639:
                              default:
                                 break label134;
                           }
                        }

                        var15 = (1059136446 + 89016584) / 15 - (936612028);
                        break;
                     case -1857372802:
                        ev.f(
                           (boolean)(0),
                           16,
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("bunt4613pa67g", 32) ^ -45136943984076560L),
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("1l6qjcm0iaijj", 32) ^ -2696720056441288077L),
                           0
                        );
                        var15 = -1386344683 / 14 / (16)
                           + -1605033592
                           - -1706529193;
                        continue;
                     case -1857372801:
                        label115: {
                           try {
                              if (var3 != null) {
                                 break label115;
                              }
                           } catch (RuntimeException var16) {
                              var10000 = var16;
                              var15 = 1986938357 * 1446244545
                                 + 373416636
                                 + (-1812950536);
                              switch (var15) {
                                 case -1833311640:
                                    throw null;
                                 case -1833311639:
                                 default:
                                    break label134;
                              }
                           }

                           var15 = -1010988020;
                           var15 = fC.aK(var15, -830775735);
                           continue;
                        }

                        var15 = 698748691;
                        var15 = fC.aJ(var15, 1096189096);
                        continue;
                     case -1857372800:
                     default:
                        return List.of();
                     case -1857372799:
                        try {
                           var44 = List.of();
                        } catch (RuntimeException var19) {
                           var10000 = var19;
                           var15 = 1986938357 * 1446244545
                              + 373416636
                              + (-1812950536);
                           switch (var15) {
                              case -1833311640:
                                 throw null;
                              case -1833311639:
                              default:
                                 break label134;
                           }
                        }

                        var15 = ((1059136446) + 89016584) / 15
                           - 936612028;
                  }

                  switch (var15) {
                     case -860068493:
                     default:
                        final List var11;
                        try {
                           var11 = var44;
                        } catch (RuntimeException var17) {
                           var10000 = var17;
                           var15 = 1986938357 * 1446244545
                              + 373416636
                              + (-1812950536);
                           switch (var15) {
                              case -1833311640:
                                 throw null;
                              case -1833311639:
                              default:
                                 break label134;
                           }
                        }

                        var15 = -258815069;
                        var15 = fC.aL(var15, -1306742665);

                        while (true) {
                           switch (var15) {
                              case -665707433:
                                 cC var20 = new cC() {
@Override
                                    public boolean loaded(BlockPos var1) {
                                       return var0.world.isPosLoaded(var1);
                                    }

                                    @Override
                                    public boolean support(BlockPos var1) {
                                       int var3x = 1115980918;
                                       var3x = rf.e(var3x, -1031204743);
                                       BlockState var2x;
                                       switch (var3x) {
                                          case 257641922:
                                             uL.j(
                                                1,
                                                2,
                                                Float.intBitsToFloat(1073741824)
                                             );
                                             return (boolean)as.t(
                                                (boolean)((int)1929626176L ^ true),
                                                Long.parseUnsignedLong("5r6ulffdgfpsh", 32) ^ 6745219594849871770L,
                                                Long.parseUnsignedLong("8e8chjp3f2bjh", 32) ^ -8709520095376757135L,
                                                100
                                             );
                                          case 257641923:
                                          default:
                                             var2x = var0.world.getBlockState(var1);
                                             if (!var2x.isAir()) {
                                                var3x = 1893549320;
                                                var3x = rf.a(var3x, -414020717);
                                             } else {
                                                var3x = 467509966 + (-1137846885)
                                                   ^ 278477675;
                                             }
                                       }

                                       while (true) {
                                          int var10000x;
                                          switch (var3x) {
                                             case -929938686:
                                                var10000x = 0;
                                                var3x = 228109920;
                                                var3x = rf.d(var3x, -207469141);
                                                break;
                                             case -929938685:
                                                bB.k(
                                                   1,
                                                   14,
                                                   (boolean)((int)2092836231L ^ true),
                                                   Float.intBitsToFloat(1065353216),
                                                   2
                                                );
                                                ba.c();
                                                return (boolean)gD.X(Double.longBitsToDouble(Long.parseUnsignedLong("50cu803pgnuho", 32) ^ -8065445551240644040L));
                                             case -929938684:
                                                var10000x = 1;
                                                var3x = 228109920;
                                                var3x = rf.c(var3x, 157474457);
                                                break;
                                             case -929938683:
                                             default:
                                                if (!var2x.isReplaceable()) {
                                                   var3x = -2093883322;
                                                   var3x = rf.b(var3x, -774517838);
                                                } else {
                                                   var3x = 467509966 + -1137846885
                                                      ^ 278477675;
                                                }
                                                continue;
                                          }

                                          switch (var3x) {
                                             case -328545601:
                                                my.t(
                                                   -1,
                                                   Long.parseUnsignedLong("c2vhvt9dl4afm", 32) ^ 4504092301536908809L,
                                                   Long.parseUnsignedLong("6oion8015vhj2", 32) ^ -7803356343034693219L,
                                                   Long.parseUnsignedLong("1psaceo55l73j", 32) ^ 2085532172312812658L,
                                                   Long.parseUnsignedLong("9c3dgnu85f2jp", 32) ^ 7634251456516224390L,
                                                   (boolean)((int)1944376837L ^ true)
                                                );
                                                ny.k(
                                                   (boolean)((int)-241480696L ^ true),
                                                   (boolean)((int)-1747472439L ^ true),
                                                   (boolean)((int)711890889L ^ true),
                                                   (boolean)(0),
                                                   (boolean)((int)-1140489007L ^ true),
                                                   Float.intBitsToFloat(-1082130432)
                                                );
                                             case -328545602:
                                             default:
                                                return (boolean)var10000x;
                                          }
                                       }
                                    }

                                    @Override
                                    public VoxelShape outline(BlockPos var1) {
                                       return var0.world.getBlockState(var1).getOutlineShape(var0.world, var1);
                                    }

                                    @Override
                                    public boolean blocksTarget(BlockPos var1, Box var2x) {
                                       return R.ai(var2x, var11);
                                    }

                                    @Override
                                    public bJ geometry() {
                                       return var10;
                                    }

                                    @Override
                                    public BlockHitResult raycast(Vec3d var1, Vec3d var2x) {
                                       return var0.world.raycast(new RaycastContext(var1, var2x, ShapeType.OUTLINE, FluidHandling.NONE, var0.player));
                                    }

};
                                 double var13 = Math.max(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9joq8ob8odkkt", 32) ^ -2739515946748685667L),
                                    var0.player.getBlockInteractionRange() + Double.longBitsToDouble(Long.parseUnsignedLong("99d5ibmuq48kp", 32) ^ -6105559079124327783L)
                                 );
                                 if (var3 != null) {
                                    var15 = (-314297190) * -1441215995 * (-1470429263)
                                          - -1340971806
                                       ^ -616555459
                                       ^ -1550840659;
                                 } else {
                                    var15 = 1430765173;
                                    var15 = fC.aN(var15, 565597221);
                                 }

                                 int var10002;
                                 switch (var15) {
                                    case -1763257073:
                                       bY.i(Double.longBitsToDouble(Long.parseUnsignedLong("6kcvhv5msoh05", 32) ^ 7652726245423858693L), -4);
                                       C.g((boolean)((int)-277598361L ^ true));
                                       return null;
                                    case -1763257072:
                                    default:
                                       var10002 = 1;
                                       var15 = -850126588;
                                       var15 = fC.aO(var15, -161449917);
                                       break;
                                    case -1763257071:
                                       var10002 = 0;
                                       var15 = -850126588;
                                       var15 = fC.aP(var15, 1517152688);
                                 }

                                 switch (var15) {
                                    case -463386809:
                                    default:
                                       return f(
                                          var20,
                                          var2,
                                          (boolean)var10002,
                                          var4,
                                          var6,
                                          var7,
                                          var8,
                                          var0.player.getEntityPos(),
                                          var1x -> R.af(var0.world, var1x),
                                          (var8x, var9x) -> (boolean)(var3 != null
                                             ? (
                                                (var10.x(var8x.a(), var8x.f(), var8x.b(), var11) || var10.n(var8x, var11, var13) != null)
                                                      && var1.t(var0, var9x, var2, var3, var8x.f())
                                                   ? (int)-59759561L ^ true
                                                   : 0
                                             )
                                             : var10.b(var2, var8x.a(), var8x.f(), var8x.b(), var13)),
                                          var9,
                                          var11
                                       );
                                    case -463386808:
                                       throw null;
                                 }
                              case -665707432:
                                 throw null;
                              case -665707431:
                              default:
                                 var15 = -722998509;
                                 var15 = fC.aM(var15, 333442903);
                           }
                        }
                     case -860068492:
                        GuiDraw.mix(-1, 10, Float.intBitsToFloat(1065353216));
                        SlotUtils.isArmor(2);
                        return hW.m(
                           -1,
                           5,
                           127,
                           1,
                           2
                        );
                  }
               }

               RuntimeException var12 = var10000;
               ReportOnce.report("AutoBuild HopperSupportGeometry collision", var12);
               return List.of();
            case -1203284978:
               if (var1 != null) {
                  var15 = -1211578490;
                  var15 = fC.aH(var15, 247755070);
               } else {
                  var15 = Math.max(
                        -1485959963 * (225552939) / (8),
                        1408347155
                     )
                     ^ -340330493;
               }
               break;
            case -1203284977:
            default:
               if (var0 != null) {
                  var15 = Math.max(-10110427, -1496067131) - (1193174553);
               } else {
                  var15 = -1260329629;
                  var15 = fC.aD(var15, 1796478408);
               }
               break;
            case -1203284976:
               return List.of();
            case -1203284975:
               if (!var0.world.isPosLoaded(var2)) {
                  var15 = Math.max(
                        -1485959963 * 225552939 / 8,
                        1408347155
                     )
                     ^ -340330493;
               } else {
                  var15 = -268231450;
                  var15 = fC.aI(var15, 1190593456);
               }
         }
      }
   }

   public static List<BlockPos> d(
      cC var0,
      BlockPos var1,
      boolean var2,
      double var3,
      int var5,
      Set<BlockPos> var6,
      Predicate<BlockPos> var7,
      Vec3d var8,
      Function<dL, BlockPos> var9,
      oT var10
   ) {
      return f(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, (boolean)((int)207127252L ^ true), null);
   }

   public static List<BlockPos> e(
      cC var0,
      BlockPos var1,
      boolean var2,
      double var3,
      int var5,
      Set<BlockPos> var6,
      Predicate<BlockPos> var7,
      Vec3d var8,
      Function<dL, BlockPos> var9,
      oT var10,
      boolean var11
   ) {
      return f(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, null);
   }

   private static List<BlockPos> f(
      cC var0,
      BlockPos var1,
      boolean var2,
      double var3,
      int var5,
      Set<BlockPos> var6,
      Predicate<BlockPos> var7,
      Vec3d var8,
      Function<dL, BlockPos> var9,
      oT var10,
      boolean var11,
      List<Box> var12
   ) {
      int var23 = -482688649 + 473596072;

      while (true) {
         switch (var23) {
            case -9092578:
               int var13 = vR.b(var3, var5);
               if (var13 == (-2)) {
                  var23 = -1921303748;
                  var23 = fC.B(var23, -1112801296);
               } else {
                  var23 = -317724365;
                  var23 = fC.A(var23, 1079065896);
               }

               while (true) {
                  switch (var23) {
                     case 1578183906:
                        if (Double.isFinite(var3)) {
                           var23 = 401141669 / 15 - -1551441136;
                        } else {
                           var23 = -1526987429;
                           var23 = fC.D(var23, 599828736);
                        }
                        break;
                     case 1578183907:
                        var13 = Math.min(6, (int)Math.ceil(var3));
                        var23 = (-1782622186) * -876459549 - 255450761 + -506091023;
                        break;
                     case 1578183908:
                        return List.of();
                     case 1578183909:
                        return List.of();
                     case 1578183910:
                        return null;
                     case 1578183911:
                        if (var13 < 0) {
                           var23 = (-876680359) + (1920422105) + (534442163);
                        } else {
                           var23 = (-1782622186) * -876459549
                              - (255450761)
                              + (-506091023);
                        }
                        break;
                     case 1578183912:
                        bJ var14 = var0.geometry();
                        if (var14 == null) {
                           var23 = Math.max(
                                 (-1926507828) - 192868224 + (-975651992),
                                 -1021328231
                              )
                              + (-1779624699)
                              + (-801627210);
                        } else {
                           var23 = ((-1766097035) + (-833370687)) / 6 - 1663895917;
                        }

                        ArrayList var15;
                        switch (var23) {
                           case -1381312657:
                           default:
                              return List.of();
                           case -1381312656:
                              throw null;
                           case -1381312655:
                              var14 = var14.a(var7);
                              var15 = new ArrayList();
                              if (var2) {
                                 var23 = 332163590;
                                 var23 = fC.H(var23, -1649503129);
                              } else {
                                 var23 = Math.max(-1816269929, 99664128) ^ 388971390;
                              }
                        }

                        label359:
                        while (true) {
                           switch (var23) {
                              case 316668536:
                              default:
                                 Direction[] var25 = Direction.values();
                                 int var28 = var25.length;
                                 int var30 = 0;
                                 var23 = (2038355708) - (-819169805) - 1338020113;

                                 label357:
                                 while (true) {
                                    BlockPos var32;
                                    switch (var23) {
                                       case 1519505398:
                                          var23 = ((685140570) + (-1067846243))
                                                / (14)
                                                / 11
                                                / (14)
                                             + (316846045);
                                          continue label359;
                                       case 1519505399:
                                          Direction var31 = var25[var30];
                                          var32 = var1.offset(var31);
                                          if (var0.loaded(var32)) {
                                             var23 = 733092558;
                                             var23 = fC.L(var23, 1425992582);
                                          } else {
                                             var23 = -537729504;
                                             var23 = fC.K(var23, 17250218);
                                          }
                                          break;
                                       case 1519505400:
                                       default:
                                          if (var30 < var28) {
                                             var23 = -1477220455;
                                             var23 = fC.J(var23, 1225952131);
                                          } else {
                                             var23 = -1630662509;
                                             var23 = fC.I(var23, 684128346);
                                          }
                                          continue;
                                       case 1519505401:
                                          throw null;
                                    }

                                    while (true) {
                                       switch (var23) {
                                          case 43199672:
                                             var15.add(var32);
                                             var23 = -537729504;
                                             var23 = fC.Q(var23, 1290912918);
                                             break;
                                          case 43199673:
                                             if (var7.test(var32)) {
                                                var23 = 976093073;
                                                var23 = fC.P(var23, 778667644);
                                             } else {
                                                var23 = -537729504;
                                                var23 = fC.O(var23, 248104005);
                                             }
                                             break;
                                          case 43199674:
                                             var30++;
                                             var23 = 2038355708;
                                             var23 = fC.R(var23, 2135865704);
                                             continue label357;
                                          case 43199675:
                                             if (var7 != null) {
                                                var23 = 1853743178;
                                                var23 = fC.N(var23, 1322772137);
                                             } else {
                                                var23 = 976093073;
                                                var23 = fC.M(var23, -61809029);
                                             }
                                             break;
                                          case 43199676:
                                          default:
                                             if (var0.support(var32)) {
                                                var23 = Math.max(
                                                      28928208 - -235605793 - -350379165, 462265656
                                                   )
                                                   ^ 641071157;
                                             } else {
                                                var23 = Math.max(-537729504, -1933640460)
                                                      / 4
                                                   + 177632050;
                                             }
                                             break;
                                          case 43199677:
                                             throw null;
                                       }
                                    }
                                 }
                              case 316668537:
                                 return List.of();
                              case 316668538:
                                 if (var15.isEmpty()) {
                                    var23 = -735047236 * (690478717) + (-127776339);
                                 } else {
                                    var23 = (48788878) + 170392464
                                       ^ -736671591
                                       ^ -874986746;
                                 }
                                 break;
                              case 316668539:
                                 var15.add(var1);
                                 var23 = 685140570;
                                 var23 = fC.U(var23, 2062116889);
                                 break;
                              case 316668540:
                                 iz.l(
                                    (boolean)((int)-786670174L ^ true),
                                    0,
                                    0,
                                    (boolean)(1),
                                    (boolean)(1),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("q2qf30eg5ole", 32) ^ -5549755150819466578L),
                                    (boolean)(1)
                                 );
                              case 316668541:
                                 if (!var11) {
                                    var23 = (-42908705) * (1503063801) ^ 154251111;
                                 } else {
                                    var23 = 1122145972
                                       - (-1598520541)
                                       - 408207180
                                       + -1995790794;
                                 }
                                 break;
                              case 316668542:
                                 if (var0.support(var1)) {
                                    var23 = -1824338159;
                                    var23 = fC.S(var23, -1261382661);
                                 } else {
                                    var23 = (685140570 + -1067846243)
                                          / (14)
                                          / (11)
                                          / (14)
                                       + (316846045);
                                 }
                                 break;
                              case 316668543:
                                 if (var7.test(var1)) {
                                    var23 = 1122145972;
                                    var23 = fC.T(var23, 1684439541);
                                 } else {
                                    var23 = (685140570 + -1067846243)
                                          / 14
                                          / 11
                                          / 14
                                       + (316846045);
                                 }
                                 break;
                              case 316668544:
                                 if (var7 != null) {
                                    var23 = (1352192845) / (6) ^ 531707805;
                                 } else {
                                    var23 = (1122145972)
                                       - (-1598520541)
                                       - (408207180)
                                       + (-1995790794);
                                 }
                                 break;
                              case 316668545:
                                 ArrayList var16 = new ArrayList();
                                 int var17 = -var13;
                                 var23 = 1086242383;
                                 var23 = fC.V(var23, 1582520822);

                                 label345:
                                 while (true) {
                                    int var18;
                                    switch (var23) {
                                       case 556481719:
                                          if (var6 != null) {
                                             var23 = (971716447) / (4) / 14
                                                ^ 539228494;
                                          } else {
                                             var23 = -1354872011;
                                             var23 = fC.ad(var23, -1823279304);
                                          }
                                          continue;
                                       case 556481720:
                                          return List.of();
                                       case 556481721:
                                          if (var16.isEmpty()) {
                                             var23 = Math.max(-1727246348, -280051804)
                                                   / 10
                                                   / 11
                                                - (-559027645);
                                          } else {
                                             var23 = 1615182346;
                                             var23 = fC.aa(var23, 694972617);
                                          }
                                          continue;
                                       case 556481722:
                                          if (vR.a()) {
                                             var23 = 124981774;
                                             var23 = fC.ab(var23, 1438668368);
                                             continue;
                                          }

                                          var23 = Math.max(1777089178 - 822918541, -49523642)
                                             ^ -2135417022
                                             ^ 457539592;
                                          break label345;
                                       case 556481723:
                                          if (var12 != null) {
                                             var23 = Math.max(1155267386, -1533240713)
                                                + (1404827156)
                                                + (2119911137)
                                                + 171443345;
                                          } else {
                                             var23 = -2042713321;
                                             var23 = fC.d(var23, 613495093);
                                          }
                                          continue;
                                       case 556481724:
                                       default:
                                          if (var17 <= var13) {
                                             var23 = -706677898 / 11
                                                - -620725175;
                                          } else {
                                             var23 = ((-1303726468) + 666114019)
                                                   / (13)
                                                   * 1129955881
                                                - (499618792);
                                          }
                                          continue;
                                       case 556481725:
                                          dq.n(
                                             2,
                                             -1,
                                             0,
                                             100,
                                             9333,
                                             -1
                                          );
                                          ol.o(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1439mhmam1isf", 32) ^ 5919760216926243727L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("e8j4jfplnqbgb", 32) ^ 6610320524251573771L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("baajbthmkptgn", 32) ^ 782056148492416535L),
                                             -1,
                                             0,
                                             1
                                          );
                                          var23 = Math.max(76551081 - -539260671, 2134094260)
                                             ^ 684210729;
                                          continue;
                                       case 556481726:
                                          if (var16.size() <= 16384) {
                                             var23 = (1449787047) + 47506370 + -102580677
                                                ^ 1913297939;
                                             continue;
                                          }

                                          var23 = 1777089178;
                                          var23 = fC.ac(var23, -1150256995);
                                          break label345;
                                       case 556481727:
                                          List var26 = g(var0, var1, var2, var3, var5, var6, var8, var9, var10, var15, var16, var12);
                                          if (var26 != null) {
                                             var23 = -1467723913;
                                             var23 = fC.h(var23, -1439366559);

                                             while (true) {
                                                switch (var23) {
                                                   case 1995312934:
                                                   default:
                                                      return var26;
                                                   case 1995312935:
                                                      gZ.M(1, -1, 100);
                                                      vi.a();
                                                      var23 = (1714138682 + -1094141506) * (385276823)
                                                            - (-1053729700)
                                                         ^ -483977230;
                                                }
                                             }
                                          }

                                          var23 = 1777089178;
                                          var23 = fC.g(var23, -938727657);
                                          break label345;
                                       case 556481728:
                                          if (var12.size() <= 16384) {
                                             var23 = -2042713321;
                                             var23 = fC.f(var23, -1830818158);
                                             continue;
                                          }

                                          var23 = 1777089178;
                                          var23 = fC.e(var23, -465785351);
                                          break label345;
                                       case 556481729:
                                          if (var6.size() <= (16384)) {
                                             var23 = -1354872011;
                                             var23 = fC.c(var23, -15746960);
                                             continue;
                                          }

                                          var23 = Math.max(1777089178 - (822918541), -49523642)
                                             ^ -2135417022
                                             ^ 457539592;
                                          break label345;
                                       case 556481730:
                                          var18 = -var13;
                                          var23 = -1304342781 / 13 + 1211930949;
                                    }

                                    while (true) {
                                       switch (var23) {
                                          case 1111596888:
                                             GrimCombatCoordinator.serverLookKnown();
                                             oV.g(-1, 2);
                                             var23 = 2052498182;
                                             var23 = fC.a(var23, -517805794);
                                             break;
                                          case 1111596889:
                                          default:
                                             if (var18 <= var13) {
                                                var23 = 1059806406;
                                                var23 = fC.X(var23, -1280069680);
                                             } else {
                                                var23 = -634105492;
                                                var23 = fC.W(var23, -686100464);
                                             }
                                             break;
                                          case 1111596890:
                                             var17++;
                                             var23 = 1086242383;
                                             var23 = fC.Z(var23, -420556563);
                                             continue label345;
                                          case 1111596891:
                                             var16.addAll(
                                                var14.l(
                                                   var1.getX() + var17,
                                                   var1.getZ() + var18,
                                                   var1.getY() - (3),
                                                   var1.getY() + 2
                                                )
                                             );
                                             var18++;
                                             var23 = -1304342781;
                                             var23 = fC.Y(var23, -446435321);
                                       }
                                    }
                                 }

                                 switch (var23) {
                                    case -1557994936:
                                       jV.a();
                                       tM.b(6);
                                    case -1557994937:
                                    default:
                                       var16.sort(Comparator.comparingDouble(var1x -> new Vec3d(var1x.a(), var1x.f(), var1x.b()).squaredDistanceTo(var8)));
                                       LinkedHashSet var27 = new LinkedHashSet();
                                       Iterator var29 = var16.iterator();
                                       var23 = 284434528;
                                       var23 = fC.i(var23, 438432266);

                                       label327:
                                       while (true) {
                                          switch (var23) {
                                             case 1741569897:
                                                throw null;
                                             case 1741569898:
                                                dL var19 = (dL)var29.next();
                                                BlockPos var20 = (BlockPos)var9.apply(var19);
                                                if (var20 != null) {
                                                   var23 = -985616198;
                                                   var23 = fC.k(var23, -2129721758);

                                                   while (true) {
                                                      switch (var23) {
                                                         case -2138296424:
                                                            if (var6.contains(var20)) {
                                                               var23 = (
                                                                     Math.max(
                                                                           (284434528) + -1839382544,
                                                                           -1250851573
                                                                        )
                                                                        ^ -893123318
                                                                  )
                                                                  - (401031318);
                                                               continue label327;
                                                            }

                                                            var23 = -1088733189
                                                               + 722399763
                                                               - 1771962996;
                                                            break;
                                                         case -2138296423:
                                                            var23 = 284434528;
                                                            var23 = fC.m(var23, -462618819);
                                                            continue label327;
                                                         case -2138296422:
                                                            if (var27.contains(var20)) {
                                                               var23 = -899746953 / 15
                                                                  ^ 1536775290
                                                                  ^ 662290693;
                                                            } else {
                                                               var23 = 145384022;
                                                               var23 = fC.l(var23, -1025134768);
                                                            }
                                                            break;
                                                         case -2138296421:
                                                         default:
                                                            if (var6 != null) {
                                                               var23 = Math.max(
                                                                     (1931891538)
                                                                        - 286891204
                                                                        + (513201720)
                                                                        - 321387153,
                                                                     1513234050
                                                                  )
                                                                  + 319855971;
                                                            } else {
                                                               var23 = -1088733189
                                                                  + 722399763
                                                                  - 1771962996;
                                                            }
                                                            break;
                                                         case -2138296420:
                                                            Vec3d var21 = new Vec3d(
                                                               var19.a(),
                                                               var19.f() + Double.longBitsToDouble(Long.parseUnsignedLong("3ktjnvc17itb6", 32) ^ 400710957321495690L),
                                                               var19.b()
                                                            );
                                                            if (var0.blocksTarget(var1, R.ag(var19.a(), var19.f(), var19.b()))) {
                                                               var23 = Math.max(
                                                                     Math.max(1931106708, -2133173835)
                                                                        + 760432602
                                                                        - -325102722,
                                                                     1988626127
                                                                  )
                                                                  ^ -1740705370;
                                                            } else {
                                                               var23 = 2005517207;
                                                               var23 = fC.n(var23, 2145723395);
                                                            }

                                                            switch (var23) {
                                                               case -289998999:
                                                               default:
                                                                  var23 = 284434528;
                                                                  var23 = fC.o(var23, 1908706598);
                                                                  continue label327;
                                                               case -289998998:
                                                                  boolean var22 = h(var0, var1, var2, var3, var15, var21);
                                                                  if (!var22) {
                                                                     var23 = 284434528;
                                                                     var23 = fC.p(var23, 2133535075);
                                                                     continue label327;
                                                                  }

                                                                  var23 = -69520495;
                                                                  var23 = fC.q(var23, -672187480);

                                                                  while (true) {
                                                                     switch (var23) {
                                                                        case -326493569:
                                                                        default:
                                                                           if (!var10.allows(var19, var20)) {
                                                                              var23 = Math.max(
                                                                                       Math.max(-1212183426, 1725526079),
                                                                                       -230951723
                                                                                    )
                                                                                    / (5)
                                                                                 + 1625499675
                                                                                 + (1997868839);
                                                                           } else {
                                                                              var23 = 143556830
                                                                                 + 767121292
                                                                                 + -1237171686;
                                                                           }
                                                                           break;
                                                                        case -326493568:
                                                                           var23 = 284434528;
                                                                           var23 = fC.v(var23, -1216109237);
                                                                           continue label327;
                                                                        case -326493567:
                                                                           var23 = 284434528;
                                                                           var23 = fC.r(var23, -2098706232);
                                                                           continue label327;
                                                                        case -326493566:
                                                                           var23 = -611719172;
                                                                           var23 = fC.u(var23, 205971776);
                                                                           continue label327;
                                                                        case -326493565:
                                                                           py.M(
                                                                              4,
                                                                              0,
                                                                              5
                                                                           );
                                                                           wa.c(Long.parseUnsignedLong("f7hp744g9geeb", 32) ^ -880692178893391413L);
                                                                           var23 = -58378855;
                                                                           var23 = fC.b(var23, -1591046962);
                                                                           break;
                                                                        case -326493564:
                                                                           var27.add(var20.toImmutable());
                                                                           if (var27.size() == var5) {
                                                                              var23 = 672978994;
                                                                              var23 = fC.t(var23, 846432512);
                                                                           } else {
                                                                              var23 = -1357306422;
                                                                              var23 = fC.s(var23, 1277241574);
                                                                           }
                                                                     }
                                                                  }
                                                               case -289998997:
                                                                  return null;
                                                            }
                                                         case -2138296419:
                                                            throw null;
                                                      }
                                                   }
                                                }

                                                var23 = (
                                                      Math.max(
                                                            284434528 + (-1839382544), -1250851573
                                                         )
                                                         ^ -893123318
                                                   )
                                                   - 401031318;
                                                break;
                                             case 1741569899:
                                             default:
                                                if (var29.hasNext()) {
                                                   var23 = Math.max(465843210, -2114007687) * -1071418623
                                                         + (2072588392)
                                                      ^ 1069931800;
                                                } else {
                                                   var23 = -611719172;
                                                   var23 = fC.j(var23, -625477173);
                                                }
                                                break;
                                             case 1741569900:
                                                return List.copyOf(var27);
                                          }
                                       }
                                 }
                           }
                        }
                     case 1578183913:
                        if (var5 <= 0) {
                           var23 = Math.max(-1526987429 * (-1686347399), 2142698250)
                              - (1712147158)
                              - -1147632816;
                        } else {
                           var23 = -1427623617;
                           var23 = fC.E(var23, 844539890);
                        }
                        break;
                     case 1578183914:
                        if (!var0.loaded(var1)) {
                           var23 = -1930586919;
                           var23 = fC.G(var23, 1312041676);
                        } else {
                           var23 = 1402145664;
                           var23 = fC.F(var23, -920365169);
                        }
                        break;
                     case 1578183915:
                        return List.of();
                     case 1578183916:
                     default:
                        if (var3 > Double.longBitsToDouble(Long.parseUnsignedLong("fjf4aub7d7ud", 32) ^ 562356593328824269L)) {
                           var23 = Math.max(
                                    Math.max(-2104824967 * (890123497), 452681147),
                                    1760912586
                                 )
                                 / (10)
                              - (-1402092648);
                        } else {
                           var23 = -1526987429;
                           var23 = fC.C(var23, -1019446005);
                        }
                  }
               }
            case -9092577:
            default:
               if (var0 != null) {
                  var23 = Math.max(
                        -838288364 - (-1261912301), -1446251259
                     )
                     - (432716508);
               } else {
                  var23 = -381063020;
                  var23 = fC.w(var23, 329155107);
               }
               break;
            case -9092576:
               if (var9 != null) {
                  var23 = 749324376 + (1045590386) ^ -1786151960;
               } else {
                  var23 = Math.max(-381063020, 232910323) / (8)
                     + -38206362;
               }
               break;
            case -9092575:
               if (var8 != null) {
                  var23 = -1429038325;
                  var23 = fC.y(var23, -1136545740);
               } else {
                  var23 = Math.max(-381063020, 232910323) / (8)
                     + -38206362;
               }
               break;
            case -9092574:
               if (var10 == null) {
                  var23 = -381063020;
                  var23 = fC.z(var23, -1645882013);
               } else {
                  var23 = ((-2120422440) + 1384059452) / 12 / 13
                     - 4372303;
               }
               break;
            case -9092573:
               throw null;
            case -9092572:
               return List.of();
            case -9092571:
               if (var1 != null) {
                  var23 = 896002442 / 8 ^ -103170288;
               } else {
                  var23 = -381063020;
                  var23 = fC.x(var23, -63093565);
               }
         }
      }
   }

   private static List<BlockPos> g(
      cC var0,
      BlockPos var1,
      boolean var2,
      double var3,
      int var5,
      Set<BlockPos> var6,
      Vec3d var7,
      Function<dL, BlockPos> var8,
      oT var9,
      List<BlockPos> var10,
      List<dL> var11,
      List<Box> var12
   ) {
      int var31 = (((851393288) - (-1064539714) ^ 549659899) - 1961904770) * 2016199897
         + 1314681617;
      switch (var31) {
         case 954894824:
         default:
            int var13 = var11.size();
            int[] var14 = new int[var13];
            double[] var15 = new double[var13];
            int[] var16 = new int[var13];
            byte[] var17 = new byte[var13];
            long[] var18 = new long[var13];
            int var19 = 0;
            var31 = Math.max(
                  (-1108848707 * -1604476043 - 1132987465) / (15),
                  18476725
               )
               + (1385618393);

            while (true) {
               switch (var31) {
                  case 1404095115:
                     dL var33 = (dL)var11.get(var19);
                     var14[var19] = var33.e();
                     var15[var19] = var33.f();
                     var16[var19] = var33.g();
                     var17[var19] = (byte)(1);
                     var19++;
                     var31 = -1108848707;
                     var31 = fC.aT(var31, 1778604579);
                     break;
                  case 1404095116:
                     iu.Q(Double.longBitsToDouble(Long.parseUnsignedLong("cbr8qt195u0jl", 32) ^ -424153204786265483L));
                     R.b(
                        Double.longBitsToDouble(Long.parseUnsignedLong("9m4pugmjfg3i2", 32) ^ 2658036948831571522L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("affkmiqlcddte", 32) ^ -1736253557473626194L)
                     );
                     var31 = -1249166785;
                     var31 = fC.aR(var31, -1951615921);
                     break;
                  case 1404095117:
                     long[] var32 = new long[0];
                     if (var12 != null) {
                        var31 = Math.max(-350704249 ^ -230198494, 1550403402)
                           + -910539010
                           - (-891337797);
                     } else {
                        var31 = -1807442229;
                        var31 = fC.aU(var31, -1419199403);
                     }

                     int var10000;
                     switch (var31) {
                        case 1531202189:
                        default:
                           var10000 = 1;
                           var31 = -1571506506;
                           var31 = fC.aV(var31, -1941008332);
                           break;
                        case 1531202190:
                           var10000 = 0;
                           var31 = -1571506506 ^ 1523980985 ^ 413824669;
                           break;
                        case 1531202191:
                           return uC.d();
                     }

                     switch (var31) {
                        case -534193519:
                           bB.l(2);
                           sC.B();
                           return qY.ab(0);
                        case -534193518:
                        default:
                           int var20 = var10000;
                           if (var20 != 0) {
                              var31 = Math.max(
                                    ((-1274035251) + (164634459)) / 7,
                                    -1561352784
                                 )
                                 - (-1658205290);
                           } else {
                              var31 = Math.max(-1325737859, -2139083431) - 642085749 - (827424227);
                           }

                           label164: {
                              double[] var21;
                              switch (var31) {
                                 case 1499719461:
                                    var21 = new double[0];
                                    var31 = Math.max(
                                          -1069857478 * 995784057 * 290088881,
                                          -426180071
                                       )
                                       + (-2020957063);
                                    break;
                                 case 1499719462:
                                    break label164;
                                 case 1499719463:
                                 default:
                                    var21 = new double[var12.size() * (6)];
                                    int var22 = 0;
                                    Iterator var23 = var12.iterator();
                                    var31 = (Math.max(1887683529, -1778608232) ^ -340221442)
                                       + (-1248293209);

                                    label159:
                                    while (true) {
                                       switch (var31) {
                                          case 1356067035:
                                             Box var24 = (Box)var23.next();
                                             var21[var22++] = var24.minX;
                                             var21[var22++] = var24.minY;
                                             var21[var22++] = var24.minZ;
                                             var21[var22++] = var24.maxX;
                                             var21[var22++] = var24.maxY;
                                             var21[var22++] = var24.maxZ;
                                             var31 = (Math.max(1887683529, -1778608232) ^ -340221442)
                                                + -1248293209;
                                             break;
                                          case 1356067036:
                                             var31 = -1069857478;
                                             var31 = fC.aW(var31, 662448035);
                                             break label159;
                                          case 1356067037:
                                             break label164;
                                          case 1356067038:
                                          default:
                                             if (var23.hasNext()) {
                                                var31 = (-451636698 + 1888021777 ^ -2001731573)
                                                   + (1940287903);
                                             } else {
                                                var31 = Math.max(
                                                      Math.max(-98309802, 161556059)
                                                         / (3),
                                                      1762971569
                                                   )
                                                   ^ 969359213;
                                             }
                                       }
                                    }
                              }

                              switch (var31) {
                                 case 2004004290:
                                    break;
                                 case 2004004291:
                                 default:
                                    int[] var39 = vR.c(var14, var15, var16, var17, var18, var32, var7.x, var7.y, var7.z, var21, (boolean)var20);
                                    if (var39 == null) {
                                       var31 = Math.max(1875759958, -1931881408) + (730303037);
                                    } else {
                                       var31 = -971361933;
                                       var31 = fC.aX(var31, -650159873);
                                    }

                                    switch (var31) {
                                       case -1688904302:
                                          vS.s(
                                             (boolean)((int)-2144081278L ^ true),
                                             (boolean)(0),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("c3da4e762lcrj", 32) ^ 9098753877719298931L)
                                          );
                                          return gQ.k();
                                       case -1688904301:
                                       default:
                                          return null;
                                       case -1688904300:
                                          LinkedHashSet var40 = new LinkedHashSet();
                                          int[] var41 = var39;
                                          int var25 = var41.length;
                                          int var26 = 0;
                                          var31 = 1763838874
                                                / (8)
                                                * -1154109171
                                             + 1219342580
                                             - (2074780563);

                                          label146:
                                          while (true) {
                                             dL var28;
                                             BlockPos var29;
                                             switch (var31) {
                                                case 384426808:
                                                default:
                                                   if (var26 < var25) {
                                                      var31 = -66067527 - (-1090846614) - (640352276);
                                                   } else {
                                                      var31 = 569357220;
                                                      var31 = fC.aY(var31, -2125335078);
                                                   }
                                                   continue;
                                                case 384426809:
                                                   return List.copyOf(var40);
                                                case 384426810:
                                                   throw null;
                                                case 384426811:
                                                   int var27 = var41[var26];
                                                   var28 = (dL)var11.get(var27);
                                                   var29 = (BlockPos)var8.apply(var28);
                                                   if (var29 != null) {
                                                      var31 = Math.max(-84784395 / 16, 645190706)
                                                         - (1620045348)
                                                         - 507929345;
                                                   } else {
                                                      var31 = Math.max(
                                                            Math.max((-714423479) / 9, -995838305),
                                                            -1955534819
                                                         )
                                                         ^ 1557807958;
                                                   }
                                             }

                                             label144:
                                             while (true) {
                                                Vec3d var30;
                                                switch (var31) {
                                                   case -1482783993:
                                                      if (var40.contains(var29)) {
                                                         var31 = (
                                                                  Math.max(
                                                                        -1121520165 ^ 1553555647,
                                                                        377884218
                                                                     )
                                                                     ^ 1630899328
                                                               )
                                                               / 2
                                                            - (-1808056750);
                                                      } else {
                                                         var31 = -874123652;
                                                         var31 = fC.bb(var31, 835776795);
                                                      }
                                                      continue;
                                                   case -1482783992:
                                                      var26++;
                                                      var31 = 935064447;
                                                      var31 = fC.bj(var31, -1493188690);
                                                      continue label146;
                                                   case -1482783991:
                                                      if (!var6.contains(var29)) {
                                                         var31 = 1986126095;
                                                         var31 = fC.ba(var31, 1569694278);
                                                      } else {
                                                         var31 = Math.max(
                                                               Math.max(
                                                                  (-714423479) / (9), -995838305
                                                               ),
                                                               -1955534819
                                                            )
                                                            ^ 1557807958;
                                                      }
                                                      continue;
                                                   case -1482783990:
                                                      uj.a();
                                                      OptimizationBridge.freezeAnimations();
                                                      var31 = (
                                                            (-286081849) - (-1827329758) ^ -220181105
                                                         )
                                                         - 2068712357;
                                                      continue;
                                                   case -1482783989:
                                                      var31 = Math.max(
                                                            Math.max(
                                                               (-714423479) / 9,
                                                               -995838305
                                                            ),
                                                            -1955534819
                                                         )
                                                         ^ 1557807958;
                                                      continue;
                                                   case -1482783988:
                                                      var30 = new Vec3d(
                                                         var28.a(),
                                                         var28.f() + Double.longBitsToDouble(Long.parseUnsignedLong("mo4qb3li91tf", 32) ^ 3790185759531390531L),
                                                         var28.b()
                                                      );
                                                      if (var20 == 0) {
                                                         var31 = -500263185;
                                                         var31 = fC.bd(var31, 556033614);
                                                      } else {
                                                         var31 = 1966446674;
                                                         var31 = fC.bc(var31, 906587436);
                                                      }
                                                      break;
                                                   case -1482783987:
                                                   default:
                                                      if (var6 != null) {
                                                         var31 = Math.max(
                                                               Math.max(-355514835, 1497566255) - -1274264739, -528177230
                                                            )
                                                            + (-954606761);
                                                      } else {
                                                         var31 = 1986126095;
                                                         var31 = fC.aZ(var31, 1497209915);
                                                      }
                                                      continue;
                                                }

                                                while (true) {
                                                   switch (var31) {
                                                      case -1256010805:
                                                         var31 = Math.max(
                                                               Math.max(
                                                                  (-714423479) / 9, -995838305
                                                               ),
                                                               -1955534819
                                                            )
                                                            ^ 1557807958;
                                                         continue label144;
                                                      case -1256010804:
                                                         if (!h(var0, var1, var2, var3, var10, var30)) {
                                                            var31 = -714423479;
                                                            var31 = fC.bf(var31, 1269607836);
                                                            continue label144;
                                                         }

                                                         var31 = 20944263;
                                                         var31 = fC.bg(var31, -139224642);
                                                         break;
                                                      case -1256010803:
                                                         uJ.r(
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("97ql5quepdld1", 32) ^ 3178034832543765921L),
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("2g8abk25lge7f", 32) ^ -7511639550572611345L),
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("3dkgnll8p6oam", 32) ^ -650181163036221098L),
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("18p1lk0hto0cs", 32) ^ 1469358340342284700L)
                                                         );
                                                         rj.d(
                                                            Float.intBitsToFloat(1073741824),
                                                            Float.intBitsToFloat(1065353216),
                                                            Float.intBitsToFloat(-1082130432),
                                                            Float.intBitsToFloat(-1090519040),
                                                            Float.intBitsToFloat(-1082130432),
                                                            2,
                                                            Float.intBitsToFloat(1056964608),
                                                            32
                                                         );
                                                         var31 = -1611354258;
                                                         var31 = fC.aS(var31, -1905885139);
                                                         break;
                                                      case -1256010802:
                                                      default:
                                                         if (var0.blocksTarget(var1, R.ag(var28.a(), var28.f(), var28.b()))) {
                                                            var31 = 1977892579;
                                                            var31 = fC.be(var31, -1853035823);
                                                         } else {
                                                            var31 = (
                                                                     Math.max(
                                                                           1966446674 ^ -203735736,
                                                                           -118108982
                                                                        )
                                                                        - 1838559010
                                                                  )
                                                                  / 16
                                                               ^ 1301754391;
                                                         }
                                                         break;
                                                      case -1256010801:
                                                         var31 = Math.max(
                                                               Math.max(
                                                                  (-714423479) / (9),
                                                                  -995838305
                                                               ),
                                                               -1955534819
                                                            )
                                                            ^ 1557807958;
                                                         continue label144;
                                                      case -1256010800:
                                                         var31 = 569357220 * (-1188417697) + -346555602
                                                            ^ -1798888909;
                                                         continue label146;
                                                      case -1256010799:
                                                         var40.add(var29.toImmutable());
                                                         if (var40.size() != var5) {
                                                            var31 = -714423479;
                                                            var31 = fC.bi(var31, -346736570);
                                                            continue label144;
                                                         }

                                                         var31 = -479793324 - (776217476);
                                                         break;
                                                      case -1256010798:
                                                         if (!var9.allows(var28, var29)) {
                                                            var31 = (-843107866) * 178643707
                                                                  + -810094115
                                                                  - -1329356345
                                                               ^ 2107016019;
                                                         } else {
                                                            var31 = 940858917;
                                                            var31 = fC.bh(var31, -459397349);
                                                         }
                                                   }
                                                }
                                             }
                                          }
                                    }
                              }
                           }

                           uL.k(2, Float.intBitsToFloat(1073741824));
                           qY.k();
                           return bp.k(
                              Double.longBitsToDouble(Long.parseUnsignedLong("213eqab7ltreo", 32) ^ 2345771030131174872L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("dn8ql3s831ord", 32) ^ 7229215418763764589L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("4i76hongilmes", 32) ^ 5268316311933082076L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("396oes5o3enms", 32) ^ 8413303415294615260L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6otjhu9no0m03", 32) ^ 7815559489414780931L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("24d6ensdh2hdf", 32) ^ -7078305394131384913L)
                           );
                     }
                  case 1404095118:
                  default:
                     if (var19 < var13) {
                        var31 = (-1168972844)
                           - (-5628348)
                           + 1608330064
                           - (1560717440)
                           - (1775140309);
                     } else {
                        var31 = Math.max(1872243055 ^ -1454039301 ^ -1972956671, -657856110)
                           + (117875960);
                     }
               }
            }
         case 954894825:
            throw null;
      }
   }

   private static boolean h(cC var0, BlockPos var1, boolean var2, double var3, List<BlockPos> var5, Vec3d var6) {
      int var14 = (-321143459 + -549807667)
            / (4)
            * (1322000699)
            * (-1930182053)
         + (-2121677008);
      switch (var14) {
         case -1589645149:
         default:
            Iterator var7 = var5.iterator();
            var14 = (-1368337309 + (1283284791) + -1051529940)
                  * 982190785
                  * (1469441311)
               + (-41784683);

            label118:
            while (true) {
               switch (var14) {
                  case 102678540:
                     return (boolean)(0);
                  case 102678541:
                     fH.o(
                        2,
                        0,
                        -1,
                        1,
                        -1,
                        1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("ad8nfg1dg3bjb", 32) ^ -1802583891270062485L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("benfffgkvvcc5", 32) ^ -615322457506598523L)
                     );
                     GrimCombatCoordinator.sentClickSlotCount();
                     var14 = 541675833;
                     var14 = fC.au(var14, -1221026486);
                     break;
                  case 102678542:
                     BlockPos var8 = (BlockPos)var7.next();
                     int var9 = 0;
                     if (var2) {
                        var14 = (
                              (-446766712 / (15) - (-1782958010))
                                    * 1634147087
                                 ^ -1469838208
                           )
                           - (-516334332);
                     } else {
                        var14 = -779630106;
                        var14 = fC.aw(var14, 737289935);
                     }

                     label124: {
                        Direction var10;
                        switch (var14) {
                           case -404920849:
                              Direction[] var15 = Direction.values();
                              int var11 = var15.length;
                              int var12 = 0;
                              var14 = Math.max(
                                       (1363367204) / (3) ^ -1649976349,
                                       1056543277
                                    )
                                    * (-857800469)
                                 + (-78354668);

                              label101:
                              while (true) {
                                 switch (var14) {
                                    case -73361821:
                                    default:
                                       if (var12 >= var11) {
                                          var14 = 1604590407
                                             - (1198847199)
                                             - 1340772626
                                             + (1522769337)
                                             - 1826215340
                                             + -768711234;
                                          break label124;
                                       }

                                       var14 = -456551805;
                                       var14 = fC.aA(var14, -1662987965);
                                       continue;
                                    case -73361820:
                                       rj.i(
                                          Float.intBitsToFloat(1065353216),
                                          Float.intBitsToFloat(1073741824),
                                          Float.intBitsToFloat(-1082130432),
                                          Float.intBitsToFloat(1073741824),
                                          Float.intBitsToFloat(-1082130432),
                                          1,
                                          Float.intBitsToFloat(1092616192),
                                          1
                                       );
                                       return br.b(16);
                                    case -73361819:
                                 }

                                 Direction var13 = var15[var12];
                                 if (kq.D(var0, var8, var13, var6, var3) != null) {
                                    var14 = Math.max(-841655776 * (-1074958337), -1701660902)
                                       - (543990751)
                                       + 609261736;
                                 } else {
                                    var14 = 828277092;
                                    var14 = fC.aB(var14, -1053457554);
                                 }

                                 while (true) {
                                    switch (var14) {
                                       case -585327960:
                                          jA.a();
                                          var14 = Math.max(
                                                -1433773621 / 12 / (8),
                                                -554172051
                                             )
                                             - -1755295542;
                                          break;
                                       case -585327959:
                                       default:
                                          var9 = 1;
                                          var14 = (1604590407)
                                             - 1198847199
                                             - (1340772626)
                                             + (1522769337)
                                             - 1826215340
                                             + -768711234;
                                          break label124;
                                       case -585327958:
                                          var12++;
                                          var14 = Math.max(
                                                   (1363367204) / 3 ^ -1649976349,
                                                   1056543277
                                                )
                                                * -857800469
                                             + -78354668;
                                          continue label101;
                                    }
                                 }
                              }
                           case -404920848:
                              throw null;
                           case -404920847:
                           default:
                              var10 = Direction.fromVector(var1.getX() - var8.getX(), var1.getY() - var8.getY(), var1.getZ() - var8.getZ(), null);
                              if (var10 != null) {
                                 var14 = -16253176 - 1055915397 - -624627536;
                              } else {
                                 var14 = 558810445;
                                 var14 = fC.ax(var14, -399254183);
                              }
                        }

                        int var10000;
                        label109:
                        while (true) {
                           switch (var14) {
                              case -447541038:
                                 return (boolean)bt.g(
                                    -8, 0, Float.intBitsToFloat(-1059061760)
                                 );
                              case -447541037:
                              default:
                                 if (kq.D(var0, var8, var10, var6, var3) != null) {
                                    var14 = Math.max(1272485828, -481126931) ^ -1366587632;
                                 } else {
                                    var14 = Math.max(
                                          558810445 * (71317175) * -1278251855 + -784170004,
                                          1452520796
                                       )
                                       - 1900061831;
                                 }
                                 break;
                              case -447541036:
                                 var10000 = 1;
                                 var14 = 482749771;
                                 var14 = fC.ay(var14, 328594720);
                                 break label109;
                              case -447541035:
                                 var10000 = 0;
                                 var14 = 482749771 * -1033031953 + 63660606;
                                 break label109;
                           }
                        }

                        switch (var14) {
                           case -1679678141:
                           default:
                              var9 = var10000;
                              var14 = 1604590407;
                              var14 = fC.az(var14, 1114249541);
                              break;
                           case -1679678140:
                              throw null;
                        }
                     }

                     while (true) {
                        switch (var14) {
                           case -2007186656:
                              return (boolean)(1);
                           case -2007186655:
                           default:
                              if (var9 != 0) {
                                 var14 = Math.max(
                                       (-1406718963) + (319431177) + -1679681727,
                                       1826262673
                                    )
                                    - (-461517967);
                              } else {
                                 var14 = -1465726275;
                                 var14 = fC.aC(var14, 1788540714);
                              }
                              break;
                           case -2007186654:
                              var14 = (-1368337309 + 1283284791 + (-1051529940))
                                    * (982190785)
                                    * (1469441311)
                                 + -41784683;
                              continue label118;
                           case -2007186653:
                              dq.p(
                                 -1,
                                 4,
                                 -1,
                                 1,
                                 2,
                                 0,
                                 1
                              );
                              var14 = 623790692;
                              var14 = fC.av(var14, 1811301868);
                        }
                     }
                  case 102678543:
                  default:
                     if (var7.hasNext()) {
                        var14 = (828797980) * (1643866355) / 3
                           - (-153718236);
                     } else {
                        var14 = -2037469963 / (14) ^ -246573684;
                     }
               }
            }
         case -1589645148:
            throw null;
      }
   }

}
