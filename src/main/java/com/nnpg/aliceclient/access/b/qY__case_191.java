package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.GameTimerBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.PitcherCropBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.TallSeagrassBlock;
import net.minecraft.block.enums.BedPart;
import net.minecraft.block.enums.ChestType;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.block.enums.SlabType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class qY {
   private static volatile boolean a;
   private static volatile boolean b;
   private static volatile Method c;
   private static volatile boolean d;
   private static volatile Method e;
   private static volatile Method f;
   private static volatile boolean g;
   private static volatile boolean h;
   private static volatile Method i;
   private static volatile Method j;
   private static volatile Method k;
   private static volatile Method l;
   private static volatile Method m;
   private static volatile Method n;
   private static volatile Method o;
   private static volatile Method p;
   private static volatile Method q;
   private static final Map<BlockPos, BlockState> r = new HashMap<>();
   private static boolean s;
   private static BlockView t;
   private static BlockView u;
   private static boolean v;
   private static boolean w;
   private static Object x;
   private static int y = -2147483648;
   private static int z = Integer.MAX_VALUE;
   private static oo A;
   private static boolean B;
   private static long C;
   private static boolean D;
   private static boolean E;
   private static volatile boolean F = (boolean)(1);
   private static int G;
   private static boolean H;
   private static volatile Consumer<String> I = var0 -> {};
   private static Object J;
   private static volatile BooleanSupplier K;
   private static final int L = 40;
   private static final String M;
   private static final Set<BlockPos> N = new HashSet<>();
   private static final Deque<int[]> O = new ArrayDeque<>();
   private static BlockPos P;
   private static int Q;
   private static boolean R;
   private static boolean S = (boolean)(1);
   private static final int T = 8;
   private static final int U = 16;
   private static final long V = Long.MIN_VALUE;
private qY() {
   }

   public static boolean a() {
      return FabricLoader.getInstance().isModLoaded("litematica");
   }

   public static boolean b() {
      return ag();
   }

   public static void c(Consumer<String> var0) {
      int var1 = -2017816251
         + (2125573334)
         + (-766136056)
         - (-1696098020)
         + 1960249052;

      while (true) {
         Consumer var10000;
         switch (var1) {
            case -1296999197:
            default:
               J = null;
               if (var0 == null) {
                  var1 = -1279517485;
                  var1 = com.nnpg.aliceclient.access.b.T.gW(var1, 2108965341);
               } else {
                  var1 = -1238175946;
                  var1 = com.nnpg.aliceclient.access.b.T.gV(var1, -1877964590);
               }
               continue;
            case -1296999196:
               throw null;
            case -1296999195:
               var10000 = var0;
               var1 = 285691794;
               var1 = com.nnpg.aliceclient.access.b.T.gY(var1, 564835697);
               break;
            case -1296999194:
               var10000 = var0x -> {};
               var1 = 285691794;
               var1 = com.nnpg.aliceclient.access.b.T.gX(var1, 746794577);
         }

         switch (var1) {
            case 591615151:
               throw null;
            case 591615152:
            default:
               I = var10000;
               G = 0;
               H = (boolean)(0);
               return;
         }
      }
   }

   public static Object d(Consumer<String> var0, AttachmentScope var1) {
      AttachmentScope.Reference var2 = var1.retain(var0);
      Object var3 = new Object();
      c(var1x -> {
         Consumer var2x = (Consumer)var2.get();
         if (var2x != null) {
            var2x.accept(var1x);
         }
      });
      J = var3;
      return var3;
   }

   public static boolean e(Object var0) {
      int var1 = (97491996 - (201697331)) * (817939259) - -990979985
         ^ -1723506327;

      while (true) {
         switch (var1) {
            case -647776213:
               return (boolean)((int)-1529267270L ^ true);
            case -647776212:
               c(null);
               return (boolean)(1);
            case -647776211:
            default:
               if (var0 != null) {
                  var1 = 828791972;
                  var1 = com.nnpg.aliceclient.access.b.T.ak(var1, 332003433);
               } else {
                  var1 = Math.max(
                        Math.max(2035696007 - -864858398, -767481287)
                           / (16),
                        119475863
                     )
                     + -767252076;
               }
               break;
            case -647776209:
               nd.a();
               ow.l(
                  2,
                  Long.parseUnsignedLong("cmbclc0gioelr", 32) ^ -3806221869952255304L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("evgk19qphbgel", 32) ^ 5778823446881747413L)
               );
            case -647776210:
               if (J != var0) {
                  var1 = 2035696007;
                  var1 = com.nnpg.aliceclient.access.b.T.al(var1, -1311613128);
               } else {
                  var1 = ((-663860204) / (4) ^ 2076792905) + 1267789024;
               }
         }
      }
   }

   public static boolean f() {
      return F;
   }

   public static void g() {
      r.clear();
      s = (boolean)(0);
      t = null;
      w = (boolean)(0);
      x = null;
      B = (boolean)(0);
      D = (boolean)(0);
      uC.a();
   }

   public static long h() {
      int var1 = 1406449061;
      var1 = com.nnpg.aliceclient.access.b.T.gU(var1, -916185042);

      label40:
      while (true) {
         switch (var1) {
            case 929571501:
               try {
                  ai();
               } catch (ReflectiveOperationException | LinkageError | RuntimeException var2) {
                  var1 = (-1680550813) / 5 ^ 1535460580;

                  while (true) {
                     switch (var1) {
                        case -1334699703:
                           ey.l(-1, 1000, 1, 3);
                           lo.l(16, -1, 127);
                           var1 = 667221860;
                           var1 = com.nnpg.aliceclient.access.b.T.gO(var1, -1329133640);
                           break;
                        case -1334699702:
                        default:
                           ReportOnce.report("AutoBuild Litematica render revision", var2);
                           var1 = 447927566;
                           var1 = com.nnpg.aliceclient.access.b.T.gT(var1, 845315997);
                           continue label40;
                     }
                  }
               }

               var1 = -1024853205;
               var1 = com.nnpg.aliceclient.access.b.T.gS(var1, -563784631);
               break;
            case 929571502:
               if (ag()) {
                  var1 = -11017869;
                  var1 = com.nnpg.aliceclient.access.b.T.gR(var1, 22426176);
               } else {
                  var1 = 1807719436;
                  var1 = com.nnpg.aliceclient.access.b.T.gQ(var1, -88260686);
               }
               break;
            case 929571503:
               return C;
            case 929571504:
               var1 = 447927566 * (188884287) * (-401079477) ^ 1285181908;
               break;
            case 929571505:
               pZ.values();
               return eT.y(1, 1);
            case 929571506:
               al();
               var1 = Math.max(Math.max(1807719436, -1501236281), 755201487)
                  - 878147933;
               break;
            case 929571507:
               return C;
            case 929571508:
            default:
               if (ae("AutoBuild Litematica render revision off client thread")) {
                  var1 = -727764767;
                  var1 = com.nnpg.aliceclient.access.b.T.gP(var1, -602624205);
               } else {
                  var1 = Math.max(
                           Math.max(-652652522, -1744441015) * -287342561,
                           762813754
                        )
                        / 4
                     - (-738868064);
               }
         }
      }
   }

   public static void i() {
      S = (boolean)(1);
      R = (boolean)(0);
      N.clear();
      O.clear();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static BlockState j(BlockPos var0) {
      int var2 = -924047556;
      var2 = com.nnpg.aliceclient.access.b.T.bR(var2, -832589796);

      while (true) {
         switch (var2) {
            case -1101783698:
               if (var0 == null) {
                  var2 = 539402048;
                  var2 = com.nnpg.aliceclient.access.b.T.bM(var2, 1060945579);
               } else {
                  var2 = 567661661;
                  var2 = com.nnpg.aliceclient.access.b.T.bL(var2, 10650069);
               }
               break;
            case -1101783697:
               return null;
            case -1101783696:
               jV.u(
                  (boolean)((int)931351210L ^ true),
                  0,
                  10,
                  Double.longBitsToDouble(Long.parseUnsignedLong("qqegmsm7sune", 32) ^ 5570337799271250670L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5dhc56jnhjp8a", 32) ^ 7581112010144343306L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ft7ahbf3l2oe2", 32) ^ -99834162104409662L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1tvdtqhbmg9iv", 32) ^ -6841603539208755617L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7rhgbig1kvomd", 32) ^ -4456862050897894707L),
                  -1,
                  100,
                  -1
               );
               GameTimerBridge.multiplier();
            case -1101783699:
               ReflectiveOperationException var10000;
               label76: {
                  BlockView var1;
                  label68: {
                     label67: {
                        try {
                           var1 = ai();
                           if (var1 != null) {
                              break label67;
                           }
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var5) {
                           var10000 = var5;
                           var2 = 1427874975;
                           var2 = com.nnpg.aliceclient.access.b.T.bQ(var2, -1234570422);
                           switch (var2) {
                              case 1541135005:
                                 return null;
                              case 1541135006:
                              default:
                                 break label76;
                           }
                        }

                        var2 = 698535840;
                        var2 = com.nnpg.aliceclient.access.b.T.bO(var2, 1378747044);
                        break label68;
                     }

                     var2 = -1554530227;
                     var2 = com.nnpg.aliceclient.access.b.T.bN(var2, -1806853801);
                  }

                  BlockState var23;
                  switch (var2) {
                     case 1516995009:
                     default:
                        try {
                           var23 = null;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var4) {
                           var10000 = var4;
                           var2 = 1427874975;
                           var2 = com.nnpg.aliceclient.access.b.T.bQ(var2, -1234570422);
                           switch (var2) {
                              case 1541135005:
                                 return null;
                              case 1541135006:
                              default:
                                 break label76;
                           }
                        }

                        var2 = 1027015499;
                        var2 = com.nnpg.aliceclient.access.b.T.bP(var2, -1582429610);
                        break;
                     case 1516995010:
                        return null;
                     case 1516995011:
                        try {
                           var23 = var1.getBlockState(var0);
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var3) {
                           var10000 = var3;
                           var2 = 1427874975;
                           var2 = com.nnpg.aliceclient.access.b.T.bQ(var2, -1234570422);
                           switch (var2) {
                              case 1541135005:
                                 return null;
                              case 1541135006:
                              default:
                                 break label76;
                           }
                        }

                        var2 = 1880005085
                           - (-1168830620)
                           + (-1700942511);
                  }

                  while (true) {
                     switch (var2) {
                        case 1347893193:
                           CrystalAuraPlusPlusContract.provider();
                           rR.g(Double.longBitsToDouble(Long.parseUnsignedLong("2036igic2qbof", 32) ^ 2304948576237465359L));
                           var2 = -508001378;
                           var2 = com.nnpg.aliceclient.access.b.T.bJ(var2, 471932755);
                           break;
                        case 1347893194:
                        default:
                           return var23;
                     }
                  }
               }

               ReflectiveOperationException var6 = var10000;
               ReportOnce.report("AutoBuild Litematica unfiltered state", var6);
               return null;
            case -1101783695:
            default:
               if (ag()) {
                  var2 = -93554077;
                  var2 = com.nnpg.aliceclient.access.b.T.bK(var2, -1859006623);
               } else {
                  var2 = 887147750 + -60657630 - 1928273817;
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static World k() {
      int var2 = 461321270
         - -2146561635
         - 2066497435
         + 2104906873
         + (-1486547959);

      while (true) {
         switch (var2) {
            case 1159744384:
            default:
               if (!ag()) {
                  var2 = Math.max((499366380) * 1834467563, -1372304069)
                     + 2077204446;
               } else {
                  var2 = -877922949;
                  var2 = com.nnpg.aliceclient.access.b.T.gK(var2, -717408470);
               }
               break;
            case 1159744385:
               GrimCombatCoordinator.claimRotationFreeInventoryEpoch();
               ua.k(-1, -1);
               var2 = 1660843268;
               var2 = com.nnpg.aliceclient.access.b.T.gJ(var2, -426273495);
               break;
            case 1159744386:
               return null;
            case 1159744387:
               ReflectiveOperationException var10000;
               label61: {
                  label67: {
                     BlockView var0;
                     label59: {
                        label58: {
                           try {
                              var0 = ai();
                              if (!(var0 instanceof World)) {
                                 break label58;
                              }
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var5) {
                              var10000 = var5;
                              var2 = (31599726) - (-1171864166) ^ 1489063002;
                              switch (var2) {
                                 case 528099981:
                                    break label67;
                                 case 528099982:
                                 default:
                                    break label61;
                              }
                           }

                           var2 = 1505378505;
                           var2 = com.nnpg.aliceclient.access.b.T.gM(var2, 351555443);
                           break label59;
                        }

                        var2 = 1019681456;
                        var2 = com.nnpg.aliceclient.access.b.T.gL(var2, 1373666344);
                     }

                     World var17;
                     switch (var2) {
                        case -519075052:
                           try {
                              var17 = null;
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var3) {
                              var10000 = var3;
                              var2 = (31599726) - (-1171864166) ^ 1489063002;
                              switch (var2) {
                                 case 528099981:
                                    break label67;
                                 case 528099982:
                                 default:
                                    break label61;
                              }
                           }

                           var2 = Math.max(Math.max(1155032613, 1047092782), 2094645255)
                              - -1367672388;
                           break;
                        case -519075051:
                           throw null;
                        case -519075050:
                        default:
                           try {
                              World var1 = (World)var0;
                              var17 = var1;
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var4) {
                              var10000 = var4;
                              var2 = (31599726) - (-1171864166) ^ 1489063002;
                              switch (var2) {
                                 case 528099981:
                                    break label67;
                                 case 528099982:
                                 default:
                                    break label61;
                              }
                           }

                           var2 = 1155032613;
                           var2 = com.nnpg.aliceclient.access.b.T.gN(var2, 1951668537);
                     }

                     switch (var2) {
                        case -832649652:
                           kq.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("3ahq3di4m509v", 32) ^ 8439256885179351359L),
                              2,
                              Double.longBitsToDouble(Long.parseUnsignedLong("6fo19de6q5isp", 32) ^ -2877754619975251047L)
                           );
                        case -832649653:
                        default:
                           return var17;
                     }
                  }

                  rR.e(Double.longBitsToDouble(Long.parseUnsignedLong("4t62brii72cci", 32) ^ -1051507101967240814L));
                  return null;
               }

               ReflectiveOperationException var6 = var10000;
               ReportOnce.report("AutoBuild Litematica schematic world", var6);
               return null;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static BlockState l(BlockPos var0) {
      int var4 = -1692991427 + (-1114100880) ^ 1265832264;

      while (true) {
         switch (var4) {
            case 333200100:
               if (var0 == null) {
                  var4 = 703348958 - (862570639) + (1985645129) + 948530925
                     ^ -1229304989;
               } else {
                  var4 = ((-1674447621) / (8) * -1260101557 ^ 1884131223)
                        / 5
                     ^ -196891754;
               }
               break;
            case 333200101:
            default:
               if (ag()) {
                  var4 = 123132958;
                  var4 = com.nnpg.aliceclient.access.b.T.aR(var4, 782049897);
               } else {
                  var4 = 703348958;
                  var4 = com.nnpg.aliceclient.access.b.T.aQ(var4, 1972668279);
               }
               break;
            case 333200102:
               return null;
            case 333200103:
               return null;
            case 333200104:
               BlockPos var1 = var0.toImmutable();
               if (r.containsKey(var1)) {
                  var4 = ((331274332) - -1338486889) / (12) - -1717517322;
               } else {
                  var4 = Math.max(8783234 ^ -642552311, 1504933202)
                     + 351730889;
               }

               while (true) {
                  switch (var4) {
                     case 1856664090:
                     default:
                        return r.get(var1);
                     case 1856664091:
                        BlockState var2 = null;
                        if (!ak(var0)) {
                           var4 = 2010857899;
                           var4 = com.nnpg.aliceclient.access.b.T.aU(var4, 1661739653);
                        } else {
                           var4 = 1060128236;
                           var4 = com.nnpg.aliceclient.access.b.T.aV(var4, 1369381985);

                           label94:
                           while (true) {
                              switch (var4) {
                                 case -817891310:
                                 default:
                                    label117: {
                                       ReflectiveOperationException var10000;
                                       label87: {
                                          label86: {
                                             BlockView var3;
                                             try {
                                                var3 = ai();
                                                if (var3 == null) {
                                                   break label86;
                                                }
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var6) {
                                                var10000 = var6;
                                                var4 = 875575631;
                                                var4 = com.nnpg.aliceclient.access.b.T.ba(var4, 1578510398);
                                                switch (var4) {
                                                   case 1598069713:
                                                   default:
                                                      break label87;
                                                   case 1598069714:
                                                      throw null;
                                                }
                                             }

                                             var4 = 147901507;
                                             var4 = com.nnpg.aliceclient.access.b.T.aX(var4, -870933855);
                                             switch (var4) {
                                                case 1736390935:
                                                   throw null;
                                                case 1736390936:
                                                default:
                                                   try {
                                                      var2 = var3.getBlockState(var0);
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var5) {
                                                      var10000 = var5;
                                                      var4 = 875575631;
                                                      var4 = com.nnpg.aliceclient.access.b.T.ba(var4, 1578510398);
                                                      switch (var4) {
                                                         case 1598069713:
                                                         default:
                                                            break label87;
                                                         case 1598069714:
                                                            throw null;
                                                      }
                                                   }

                                                   var4 = -862735514;
                                                   var4 = com.nnpg.aliceclient.access.b.T.aY(var4, -1178123543);
                                                   break label117;
                                             }
                                          }

                                          var4 = -862735514;
                                          var4 = com.nnpg.aliceclient.access.b.T.aW(var4, 399909997);
                                          break label117;
                                       }

                                       ReflectiveOperationException var7 = var10000;
                                       ReportOnce.report("AutoBuild Litematica schematic state", var7);
                                       var2 = null;
                                       var4 = (
                                                Math.max((2010857899) - (-445605841), 672656029)
                                                   + 165878443
                                             )
                                             / 10
                                          + (-1530885341);
                                       break label94;
                                    }

                                    switch (var4) {
                                       case 669249536:
                                       default:
                                          var4 = 2010857899;
                                          var4 = com.nnpg.aliceclient.access.b.T.aZ(var4, -134503479);
                                          break label94;
                                       case 669249537:
                                          ln.a();
                                          td.c(
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(1092616192),
                                             Float.intBitsToFloat(-1082130432),
                                             Float.intBitsToFloat(1073741824),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6plisec2a76pq", 32) ^ 3230871431753734970L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9co6e8tbmtlts", 32) ^ -2999170546023868484L),
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(-1090519040),
                                             0,
                                             2
                                          );
                                          return null;
                                    }
                                 case -817891309:
                                    aG.i(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6usq90v7rhdvl", 32) ^ 3419156840002926581L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("23ac7o5r3p11p", 32) ^ 7037305157725226041L),
                                       0,
                                       -1
                                    );
                                    var4 = -1199154374;
                                    var4 = com.nnpg.aliceclient.access.b.T.aP(var4, 1579121256);
                              }
                           }
                        }

                        switch (var4) {
                           case -1447031895:
                              nJ.e(2);
                           case -1447031894:
                           default:
                              r.put(var1, var2);
                              return var2;
                        }
                     case 1856664092:
                        sk.j(
                           2,
                           2,
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("7i51o70si5rqk", 32) ^ 4129018247496527700L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("jhb0vpc7i5nv", 32) ^ 5323642880050927359L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2otuacj742mh5", 32) ^ 3204252194203327013L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("95t1ubv1r8tjg", 32) ^ -3245900850401085840L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a6i79odi6eb75", 32) ^ -2084628127083451163L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fs7b0vbcd7v88", 32) ^ -4747531801682772728L)
                        );
                        var4 = 979233331;
                        var4 = com.nnpg.aliceclient.access.b.T.aO(var4, 1359509183);
                  }
               }
            case 333200106:
               rR.c(-1);
               vS.B(
                  Double.longBitsToDouble(Long.parseUnsignedLong("29u6heiufpg60", 32) ^ 7275795497334128832L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c27j0fi5am1tb", 32) ^ -9134882806148954197L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3ertcjsfirkd", 32) ^ 6799165935073193613L),
                  2,
                  1,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3embh7lc5b36", 32) ^ -4730244665389699994L)
               );
            case 333200105:
               if (ae("AutoBuild Litematica schematic state off client thread")) {
                  var4 = -1139882880;
                  var4 = com.nnpg.aliceclient.access.b.T.aT(var4, -650926717);
               } else {
                  var4 = 787507070;
                  var4 = com.nnpg.aliceclient.access.b.T.aS(var4, 2020631680);
               }
         }
      }
   }

   public static boolean m(MinecraftClient var0, BlockPos var1, Predicate<BlockPos> var2) {
      int var4 = 1198349033;
      var4 = com.nnpg.aliceclient.access.b.T.eu(var4, -1738427339);

      while (true) {
         switch (var4) {
            case 1918412815:
               if (var1 == null) {
                  var4 = 506239036;
                  var4 = com.nnpg.aliceclient.access.b.T.en(var4, -1237985454);
               } else {
                  var4 = -151786313;
                  var4 = com.nnpg.aliceclient.access.b.T.em(var4, 1496154671);
               }
               break;
            case 1918412816:
               BlockState var3 = l(var1);
               if (var3 != null) {
                  var4 = 1551772818;
                  var4 = com.nnpg.aliceclient.access.b.T.ep(var4, -864000636);
               } else {
                  var4 = -90475618;
                  var4 = com.nnpg.aliceclient.access.b.T.eo(var4, -874950433);
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case 677667342:
                        PathManagerFactory.goalNavigator();
                        qh.values();
                        return (boolean)(1);
                     case 677667343:
                        return (boolean)((int)-415165788L ^ true);
                     case 677667344:
                        if (!var2.test(var1)) {
                           var4 = -1627401562;
                           var4 = com.nnpg.aliceclient.access.b.T.et(var4, 1342620991);
                        } else {
                           var4 = Math.max(-1280352537, -1222495783) - (-1900163133);
                        }
                        continue;
                     case 677667345:
                        if (var2 != null) {
                           var4 = Math.max(
                                 Math.max(49404385 ^ 258777776, -1708911638),
                                 -131305287
                              )
                              - -449242815;
                        } else {
                           var4 = Math.max(-1627401562, -2040742474) ^ -1231310668;
                        }
                        continue;
                     case 677667346:
                        var10000 = 1;
                        var4 = (
                              (1352061297) / 4 + -794958888 ^ -2032368853
                           )
                           - (1101585499);
                        break;
                     case 677667347:
                     default:
                        if (var3.isAir()) {
                           var4 = (
                                 -47181040 / 2
                                    ^ -2047688957
                              )
                              + (-1392923767);
                        } else {
                           var4 = 1811402969;
                           var4 = com.nnpg.aliceclient.access.b.T.eq(var4, 1750130392);
                        }
                        continue;
                     case 677667348:
                        return (boolean)(0);
                     case 677667349:
                        if (nY.i(var3, var0.world, var1) != SchematicWork.PLACE) {
                           var4 = -2125494859;
                           var4 = com.nnpg.aliceclient.access.b.T.es(var4, 223994275);
                        } else {
                           var4 = 382138464;
                           var4 = com.nnpg.aliceclient.access.b.T.er(var4, 1243487833);
                        }
                        continue;
                     case 677667350:
                        var10000 = 0;
                        var4 = (
                              (1352061297) / 4 + (-794958888)
                                 ^ -2032368853
                           )
                           - 1101585499;
                  }

                  switch (var4) {
                     case 544620229:
                        lr.a();
                        vS.u(Double.longBitsToDouble(Long.parseUnsignedLong("ej9irpsg5vk9b", 32) ^ -6197133617079004885L), (boolean)(1));
                     case 544620228:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 1918412817:
               if (var0.world != null) {
                  var4 = (-685148080 + (684058874) ^ 1957498904) / 3
                     ^ -1420915255;
               } else {
                  var4 = 506239036;
                  var4 = com.nnpg.aliceclient.access.b.T.el(var4, 808455570);
               }
               break;
            case 1918412818:
            default:
               if (var0 != null) {
                  var4 = (Math.max(1785956847, -513789062) ^ 1599591721)
                        - (1299104806)
                     ^ -1779617615;
               } else {
                  var4 = (506239036 + 365800012 - (443976808)) * (-1385451243)
                     - (1691936890)
                     + -283672595;
               }
               break;
            case 1918412819:
               return (boolean)((int)-286657392L ^ true);
            case 1918412820:
               throw null;
         }
      }
   }

   public static SchematicWork n(MinecraftClient var0, BlockPos var1) {
      int var2 = (1091956377) / 9 + 797669649;

      while (true) {
         switch (var2) {
            case 918998131:
               if (var1 != null) {
                  var2 = -992894078;
                  var2 = com.nnpg.aliceclient.access.b.T.bV(var2, 1740990680);
               } else {
                  var2 = 1380729096;
                  var2 = com.nnpg.aliceclient.access.b.T.bU(var2, -1333782319);
               }
               break;
            case 918998132:
               if (var0.world != null) {
                  var2 = (800216782) - -2141294646 ^ -1718277257;
               } else {
                  var2 = 1380729096 ^ 1876745673 ^ 190206137;
               }
               break;
            case 918998133:
               jV.t(
                  Double.longBitsToDouble(Long.parseUnsignedLong("anmggnjsdr9l7", 32) ^ -1451829526058391897L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3rjbejpg46qev", 32) ^ 161406788154124767L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4nidhudqmd1r2", 32) ^ -848451395577804958L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6kgnuens38g6n", 32) ^ 3054846229892841687L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9iticj65n39ge", 32) ^ -2790458696756255218L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1eftkeu4kqdcq", 32) ^ 2940767507193869722L),
                  7,
                  2,
                  -1
               );
            case 918998134:
               if (!var0.world.isPosLoaded(var1)) {
                  var2 = 1380729096;
                  var2 = com.nnpg.aliceclient.access.b.T.bW(var2, -379533029);
               } else {
                  var2 = 118138496 - -644218932 + 156640709;
               }
               break;
            case 918998135:
            default:
               if (var0 != null) {
                  var2 = -39944186;
                  var2 = com.nnpg.aliceclient.access.b.T.bT(var2, -131978511);
               } else {
                  var2 = 1380729096;
                  var2 = com.nnpg.aliceclient.access.b.T.bS(var2, -729689646);
               }
               break;
            case 918998136:
               return SchematicWork.COMPLETE;
            case 918998137:
               return nY.i(l(var1), var0.world, var1);
         }
      }
   }

   public static boolean o(MinecraftClient var0, BlockPos var1, Predicate<BlockPos> var2) {
      int var3 = 1472663737;
      var3 = com.nnpg.aliceclient.access.b.T.dL(var3, 1361417924);

      while (true) {
         int var10000;
         switch (var3) {
            case -1755760085:
               if (n(var0, var1) != SchematicWork.COMPLETE) {
                  var3 = -1593517643;
                  var3 = com.nnpg.aliceclient.access.b.T.dJ(var3, -1581342003);
               } else {
                  var3 = -141655819;
                  var3 = com.nnpg.aliceclient.access.b.T.dI(var3, -429926099);
               }
               continue;
            case -1755760084:
               var10000 = 0;
               var3 = ((-1251671172) * 1057421297 - (-1364272387)) * 1216863057
                  ^ 1650810590;
               break;
            case -1755760083:
            default:
               if (var1 != null) {
                  var3 = 1939911764;
                  var3 = com.nnpg.aliceclient.access.b.T.dE(var3, -544553156);
               } else {
                  var3 = (-706189881 + 1144132139) / (8)
                     + (-1810502866);
               }
               continue;
            case -1755760082:
               if (var2 != null) {
                  var3 = -1734514538;
                  var3 = com.nnpg.aliceclient.access.b.T.dF(var3, 1125947281);
               } else {
                  var3 = (-2124691377) * 562548329 + -60493643 - (529101041);
               }
               continue;
            case -1755760081:
               if (!var2.test(var1)) {
                  var3 = -2124691377;
                  var3 = com.nnpg.aliceclient.access.b.T.dH(var3, -1743235947);
               } else {
                  var3 = -141655819;
                  var3 = com.nnpg.aliceclient.access.b.T.dG(var3, -1781504627);
               }
               continue;
            case -1755760080:
               var10000 = 1;
               var3 = -1251671172;
               var3 = com.nnpg.aliceclient.access.b.T.dK(var3, -44231131);
               break;
            case -1755760079:
               throw null;
         }

         switch (var3) {
            case 1920659376:
               eM.l(0);
               return (boolean)uL.k(127, Float.intBitsToFloat(0));
            case 1920659377:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static BlockPos p(BlockPos var0) {
      int var2 = -1314861552;
      var2 = com.nnpg.aliceclient.access.b.T.ek(var2, -1140027893);

      while (true) {
         switch (var2) {
            case 604714817:
            default:
               BlockState var1 = l(var0);
               if (var1 != null) {
                  var2 = 1417601276;
                  var2 = com.nnpg.aliceclient.access.b.T.eg(var2, 860872386);
               } else {
                  var2 = ((1516793851) - (-700845109))
                        / (6)
                        / (10)
                        / (13)
                     - 1691587247;
               }

               while (true) {
                  switch (var2) {
                     case -1694250491:
                        return null;
                     case -1694250490:
                     default:
                        if (!(var1.getBlock() instanceof HopperBlock)) {
                           var2 = ((1516793851) - (-700845109))
                                 / (6)
                                 / 10
                                 / 13
                              - (1691587247);
                        } else {
                           var2 = 1522529566;
                           var2 = com.nnpg.aliceclient.access.b.T.eh(var2, -655317139);
                        }
                        break;
                     case -1694250489:
                        if (!var1.contains(HopperBlock.FACING)) {
                           var2 = 1895849631;
                           var2 = com.nnpg.aliceclient.access.b.T.ej(var2, -785020775);
                        } else {
                           var2 = 1187281826;
                           var2 = com.nnpg.aliceclient.access.b.T.ei(var2, 513727166);
                        }
                        break;
                     case -1694250488:
                        return null;
                     case -1694250487:
                        return var0.offset((Direction)var1.get(HopperBlock.FACING)).toImmutable();
                     case -1694250486:
                        kl.c(Double.longBitsToDouble(Long.parseUnsignedLong("5i0dam498o4l8", 32) ^ 7413394139125650088L), -225);
                        var2 = -1620949257;
                        var2 = com.nnpg.aliceclient.access.b.T.ef(var2, -753841877);
                  }
               }
            case 604714818:
               ct.D(-6052, -1, 127, -1, 100, 8);
               var2 = -575864909 + -866778185 - (58056002) + -779511814;
         }
      }
   }

   public static BlockPos q(MinecraftClient var0, BlockPos var1) {
      int var3 = -647266128;
      var3 = com.nnpg.aliceclient.access.b.T.dZ(var3, -2140511688);

      while (true) {
         switch (var3) {
            case -1646179188:
               return null;
            case -1646179187:
               SafeWalkBridge.endMove();
            case -1646179186:
            default:
               if (var0 != null) {
                  var3 = -1871785623;
                  var3 = com.nnpg.aliceclient.access.b.T.dV(var3, 1216761169);
               } else {
                  var3 = 554499749;
                  var3 = com.nnpg.aliceclient.access.b.T.dU(var3, -320128923);
               }
               break;
            case -1646179185:
               BlockState var2 = l(var1);
               if (var2 != null) {
                  var3 = (-1544914981) * 550651861 - 1034863110;
               } else {
                  var3 = 1836179127;
                  var3 = com.nnpg.aliceclient.access.b.T.dX(var3, -1290356459);
               }

               while (true) {
                  switch (var3) {
                     case -582306769:
                        if (!var2.contains(HopperBlock.FACING)) {
                           var3 = Math.max(1836179127, -636824287) * (406958899)
                              + (-1133879107);
                        } else {
                           var3 = 1636173228;
                           var3 = com.nnpg.aliceclient.access.b.T.dY(var3, -645684866);
                        }
                        break;
                     case -582306768:
                        return uD.i(var1, (Direction)var2.get(HopperBlock.FACING), var1x -> r(var0, var1x), qY::u);
                     case -582306767:
                     default:
                        if (var2.getBlock() instanceof HopperBlock) {
                           var3 = Math.max(
                                 2113667890 / (15),
                                 -1340805069
                              )
                              ^ -718498185;
                        } else {
                           var3 = Math.max(1836179127, -636824287) * (406958899)
                              + (-1133879107);
                        }
                        break;
                     case -582306766:
                        return null;
                     case -582306765:
                        throw null;
                  }
               }
            case -1646179184:
               if (var1 == null) {
                  var3 = 554499749;
                  var3 = com.nnpg.aliceclient.access.b.T.dW(var3, 2120180845);
               } else {
                  var3 = (-1439336633 * (-163354563) ^ -2085689511) + 1652008925;
               }
               break;
            case -1646179183:
               if (var0.world != null) {
                  var3 = (1985792302) - (-648460866) ^ 14864352;
               } else {
                  var3 = (554499749) * 1718832119 * -557685991 - (2038184303);
               }
         }
      }
   }

   private static boolean r(MinecraftClient var0, BlockPos var1) {
      int var3 = 1558916069;
      var3 = com.nnpg.aliceclient.access.b.T.iv(var3, -1040348977);

      while (true) {
         switch (var3) {
            case 1588810880:
               return (boolean)((int)-1782939652L ^ true);
            case 1588810881:
               throw null;
            case 1588810882:
            default:
               if (!var0.world.isPosLoaded(var1)) {
                  var3 = ((50075727) + (1058975128)) * -504799459 + -872730539;
               } else {
                  var3 = -969550046;
                  var3 = com.nnpg.aliceclient.access.b.T.ir(var3, 710739959);
               }
               break;
            case 1588810883:
               BlockState var2 = var0.world.getBlockState(var1);
               if (!var2.isAir()) {
                  var3 = 613498393;
                  var3 = com.nnpg.aliceclient.access.b.T.is(var3, -1212786774);
               } else {
                  var3 = 203081730 * (-54663609) + (-14501835);
               }

               int var10000;
               label37:
               while (true) {
                  switch (var3) {
                     case 196869313:
                        var10000 = 1;
                        var3 = Math.max((101433383) / (10), -1623459146)
                              / (13)
                           - (-841300968);
                        break label37;
                     case 196869314:
                     default:
                        if (!var2.isReplaceable()) {
                           var3 = (
                                    ((-752637536) - 1349262430) * (-1902691169)
                                       + 2002210223
                                 )
                                 * (160535059)
                              + 1921889002;
                        } else {
                           var3 = 203081730;
                           var3 = com.nnpg.aliceclient.access.b.T.it(var3, 542813367);
                        }
                        break;
                     case 196869315:
                        var10000 = 0;
                        var3 = 101433383;
                        var3 = com.nnpg.aliceclient.access.b.T.iu(var3, 850798992);
                        break label37;
                     case 196869316:
                        GrimCombatCoordinator.lastSentSlotValue();
                        tj.u(
                           3,
                           255,
                           2186,
                           0,
                           (boolean)(0)
                        );
                        var3 = Math.max(-311561265, -488788254) - (-570868817);
                  }
               }

               while (true) {
                  switch (var3) {
                     case 842081223:
                        br.i(2, Double.longBitsToDouble(Long.parseUnsignedLong("4tk10pcvq8iss", 32) ^ 5679075187432377244L));
                        uL.p(
                           100,
                           -6,
                           10,
                           -8,
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1073741824)
                        );
                        var3 = Math.max(
                              1164746855 * 255014717 - -209411314, 1345403493
                           )
                           + 338820812;
                        break;
                     case 842081224:
                     default:
                        return (boolean)var10000;
                  }
               }
         }
      }
   }

   public static BlockPos s(BlockPos var0) {
      int var2 = 1590137700;
      var2 = com.nnpg.aliceclient.access.b.T.bx(var2, 10115846);

      while (true) {
         switch (var2) {
            case 2087721658:
               return null;
            case 2087721659:
               BlockState var1 = l(var0);
               if (var1 != null) {
                  var2 = -2077980937;
                  var2 = com.nnpg.aliceclient.access.b.T.bu(var2, -985023829);
               } else {
                  var2 = (-856997951) * (-2106612277) - -1514095967;
               }

               while (true) {
                  switch (var2) {
                     case 529610858:
                        return null;
                     case 529610859:
                     default:
                        if (var1.getBlock() instanceof ShulkerBoxBlock) {
                           var2 = (1832192869) * -1789242417 - (-773010444)
                              ^ 1723470297;
                        } else {
                           var2 = -856997951 * -2106612277 - (-1514095967);
                        }
                        break;
                     case 529610860:
                        ow.v(1, 0);
                        dt.f();
                        return pa.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("a8rf9mi7kjb92", 32) ^ -1986674898893165278L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7sul47riukqq7", 32) ^ -4500604287551116473L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fr93l826jnmho", 32) ^ -169881965825369544L)
                        );
                     case 529610861:
                        return var0.offset(((Direction)var1.get(ShulkerBoxBlock.FACING)).getOpposite()).toImmutable();
                     case 529610862:
                        if (!var1.contains(ShulkerBoxBlock.FACING)) {
                           var2 = -856997951;
                           var2 = com.nnpg.aliceclient.access.b.T.bw(var2, -1560308256);
                        } else {
                           var2 = -1996215528;
                           var2 = com.nnpg.aliceclient.access.b.T.bv(var2, -240616181);
                        }
                  }
               }
            case 2087721660:
               ey.m(1, 10, 4, 1);
            case 2087721661:
            default:
               if (var0 == null) {
                  var2 = -1960584717;
                  var2 = com.nnpg.aliceclient.access.b.T.bt(var2, 703199174);
               } else {
                  var2 = 864609460;
                  var2 = com.nnpg.aliceclient.access.b.T.bs(var2, -247174893);
               }
         }
      }
   }

   public static boolean t(MinecraftClient var0, BlockPos var1) {
      int var3 = -1117825185;
      var3 = com.nnpg.aliceclient.access.b.T.aN(var3, 2041790675);

      while (true) {
         switch (var3) {
            case -2033676395:
               GrimCombatCoordinator.sentClickSlotCount();
               return GrimExperimentalContract.multiInteract();
            case -2033676394:
               BlockState var2 = l(var1);
               if (var2 != null) {
                  var3 = 718950502;
                  var3 = com.nnpg.aliceclient.access.b.T.aK(var3, -1418282617);
               } else {
                  var3 = -1378619203;
                  var3 = com.nnpg.aliceclient.access.b.T.aJ(var3, 404295744);
               }

               while (true) {
                  int var10000;
                  switch (var3) {
                     case -1865053287:
                        return (boolean)(0);
                     case -1865053286:
                        if (!var2.contains(HopperBlock.FACING)) {
                           var3 = 386755323 * (1895602851) ^ 1311739976;
                        } else {
                           var3 = Math.max(
                                 Math.max((-39252874) + -879101024, -1738005486),
                                 1833737854
                              )
                              - (-596176157);
                        }
                        continue;
                     case -1865053285:
                        if (nY.i(var2, var0.world, var1) != SchematicWork.PLACE) {
                           var3 = -1990454846;
                           var3 = com.nnpg.aliceclient.access.b.T.aM(var3, -38161151);
                        } else {
                           var3 = (561158268) * (2056621925)
                              - -230573279
                              - 659441488
                              - 1663688413;
                        }
                        continue;
                     case -1865053284:
                        var10000 = 0;
                        var3 = Math.max(-1909043787 + (2008141924), -719341607)
                              / 3
                              / (8)
                           ^ 418220222;
                        break;
                     case -1865053283:
                     default:
                        if (var2.getBlock() instanceof HopperBlock) {
                           var3 = Math.max((-1484813179) / (9), 921902111)
                                 * -2047883925
                                 / 12
                              ^ -1736751259;
                        } else {
                           var3 = -1378619203;
                           var3 = com.nnpg.aliceclient.access.b.T.aL(var3, -1198845907);
                        }
                        continue;
                     case -1865053282:
                        if (uD.e(var1, (Direction)var2.get(HopperBlock.FACING), var1x -> r(var0, var1x)) == null) {
                           var3 = (699585163 * (100935813) - 823062740)
                                 * 1338545003
                              ^ 227249793
                              ^ -1113251776;
                        } else {
                           var3 = Math.max(-1863330511 ^ 690742681, 1324302916)
                                 * (2072993435)
                              ^ 1090527304
                              ^ -2063876872;
                        }
                        continue;
                     case -1865053281:
                        throw null;
                     case -1865053280:
                        var10000 = 1;
                        var3 = Math.max(-1909043787 + 2008141924, -719341607)
                              / 3
                              / (8)
                           ^ 418220222;
                        break;
                     case -1865053279:
                        return (boolean)(0);
                  }

                  switch (var3) {
                     case 416451070:
                        throw null;
                     case 416451071:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -2033676393:
               return (boolean)(0);
            case -2033676392:
               if (var0.world != null) {
                  var3 = 617610203;
                  var3 = com.nnpg.aliceclient.access.b.T.aH(var3, 859517183);
               } else {
                  var3 = (1595425998 + -1629371277) / (7)
                     - (-221036057)
                     + 395901026
                     + 1649203145;
               }
               break;
            case -2033676391:
               if (var1 == null) {
                  var3 = 1595425998;
                  var3 = com.nnpg.aliceclient.access.b.T.aI(var3, 240554323);
               } else {
                  var3 = (932915527) * -2071231355 + 370887873 ^ -2042243790;
               }
               break;
            case -2033676390:
            default:
               if (var0 != null) {
                  var3 = -1627006570;
                  var3 = com.nnpg.aliceclient.access.b.T.aG(var3, -2084559331);
               } else {
                  var3 = 1595425998;
                  var3 = com.nnpg.aliceclient.access.b.T.aF(var3, 688061099);
               }
         }
      }
   }

   public static boolean u(BlockPos var0) {
      int var2 = 1926976221;
      var2 = com.nnpg.aliceclient.access.b.T.cW(var2, 1904563918);

      while (true) {
         switch (var2) {
            case -82341041:
               td.b(
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5o0v1uvhgkaa7", 32) ^ 2043193835748206919L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("akej5sboij34g", 32) ^ 1570179445475085456L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1056964608),
                  -3,
                  -1
               );
               var2 = Math.max(
                     Math.max(669598053 + -1062035716, -1903655138), -989952428
                  )
                  + 720793611
                  - 2036089226;
               break;
            case -82341040:
            default:
               BlockState var1 = l(var0);
               if (var1 != null) {
                  var2 = 1187146518;
                  var2 = com.nnpg.aliceclient.access.b.T.cT(var2, 23655579);
               } else {
                  var2 = (-1094736635 / 2 - 1729877620 ^ 1626909930)
                     + -285547631;
               }

               int var10000;
               label27:
               while (true) {
                  switch (var2) {
                     case 129381494:
                        var10000 = 0;
                        var2 = 2035960926;
                        var2 = com.nnpg.aliceclient.access.b.T.cV(var2, 901534952);
                        break label27;
                     case 129381495:
                     default:
                        if (!var1.isAir()) {
                           var2 = -2027402766
                              + 614363113
                              - 883024072
                              - (1869522075);
                        } else {
                           var2 = -1094736635;
                           var2 = com.nnpg.aliceclient.access.b.T.cU(var2, 661931308);
                        }
                        break;
                     case 129381497:
                        rR.d(Double.longBitsToDouble(Long.parseUnsignedLong("51jkq9q8gq9io", 32) ^ 8016014048997746264L));
                        eT.B(3, (boolean)(0), (boolean)((int)-795436872L ^ true));
                     case 129381496:
                        var10000 = 1;
                        var2 = (Math.max(2035960926, 1775420997) ^ -789821029)
                           - 1144997689;
                        break label27;
                  }
               }

               switch (var2) {
                  case 1702280844:
                  default:
                     return (boolean)var10000;
                  case 1702280845:
                     jI.k(
                        (boolean)(0),
                        (boolean)(1),
                        (boolean)(1),
                        (boolean)((int)-419342936L ^ true),
                        (boolean)(1),
                        (boolean)((int)1289056870L ^ true),
                        (boolean)(1),
                        Long.parseUnsignedLong("ap1npctijqn8o", 32) ^ -6014846029831250663L,
                        Long.parseUnsignedLong("6s8c1osokjnbr", 32) ^ -7935766710928924028L,
                        -1,
                        2,
                        0
                     );
                     return (boolean)((int)-196462870L ^ true);
               }
         }
      }
   }

   public static BlockPos v(MinecraftClient var0, BlockPos var1) {
      int var5 = ((-1186752424) + (-1307991509)) / (7) + -1943774542
         ^ -1793429703;

      while (true) {
         switch (var5) {
            case 241363094:
               return null;
            case 241363095:
               if (var1 == null) {
                  var5 = 1451962232 / 8 - (-312209924) - (252342109);
               } else {
                  var5 = -868074865;
                  var5 = com.nnpg.aliceclient.access.b.T.bd(var5, -52397596);
               }
               break;
            case 241363096:
               if (var0.world != null) {
                  var5 = 131466284;
                  var5 = com.nnpg.aliceclient.access.b.T.bc(var5, 2129061269);
               } else {
                  var5 = 1451962232 / 8 - -312209924 - (252342109);
               }
               break;
            case 241363098:
               BlockState var2 = l(var1);
               if (var2 != null) {
                  var5 = Math.max(
                           Math.max(139447291 ^ 1427955722, 788178867),
                           1039299549
                        )
                        * (174217167)
                     - 114805465;
               } else {
                  var5 = Math.max(-879026870, 747478630) + (-1022622300);
               }

               while (true) {
                  switch (var5) {
                     case -275143674:
                     default:
                        if (var2.getBlock() instanceof ChestBlock) {
                           var5 = (1097247009) + (589206722) ^ -1961059862;
                        } else {
                           var5 = Math.max(-879026870, 747478630) + (-1022622300);
                        }
                        break;
                     case -275143673:
                        if (var2.get(Properties.CHEST_TYPE) == ChestType.SINGLE) {
                           var5 = Math.max(-879026870, 747478630) + -1022622300;
                        } else {
                           var5 = (-133640854) / (7) ^ 289737641;
                        }
                        break;
                     case -275143672:
                        return pa.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("df7880fantimu", 32) ^ -1698692671889028386L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8cjcl02rfl13t", 32) ^ -5067230175419530115L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5c5dpl41hal1", 32) ^ 4805531899593796257L)
                        );
                     case -275143671:
                        if (var2.contains(Properties.CHEST_TYPE)) {
                           var5 = -1875396951;
                           var5 = com.nnpg.aliceclient.access.b.T.be(var5, -74853584);
                        } else {
                           var5 = Math.max(-879026870, 747478630) + -1022622300;
                        }
                        break;
                     case -275143670:
                        return null;
                     case -275143669:
                        BlockPos var3 = var1.offset(ChestBlock.getFacing(var2)).toImmutable();
                        if (!var0.world.isPosLoaded(var3)) {
                           var5 = Math.max(1764529468 + 1855765052, -563343493)
                              + (1609493331)
                              + -1795441602
                              - 1534333005;
                        } else {
                           var5 = -1145285311;
                           var5 = com.nnpg.aliceclient.access.b.T.bf(var5, 353001603);
                        }

                        while (true) {
                           switch (var5) {
                              case 2011342527:
                              default:
                                 return null;
                              case 2011342528:
                                 BlockState var4 = var0.world.getBlockState(var3);
                                 if (var4.getBlock() == var2.getBlock()) {
                                    var5 = -1550575963 * 508030145 - 1374988843;
                                 } else {
                                    var5 = 1079930330;
                                    var5 = com.nnpg.aliceclient.access.b.T.bg(var5, -216036743);
                                 }

                                 BlockPos var10000;
                                 switch (var5) {
                                    case 592675896:
                                       var10000 = null;
                                       var5 = 1403456360 * -1605521065 / (16)
                                          + 1235153422;
                                       break;
                                    case 592675897:
                                       iO.i(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("4miortnbjb49v", 32) ^ -812024599478431425L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d6pg7lu954sm8", 32) ^ -7836536375945825592L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d5uohae54ttia", 32) ^ -7855666074517309878L)
                                       );
                                       ma.g(Long.parseUnsignedLong("9ac2tu3gj82r1", 32) ^ 7696548474024359062L, -2);
                                    case 592675898:
                                    default:
                                       var10000 = var3;
                                       var5 = 1403456360 * -1605521065 / (16)
                                          + 1235153422;
                                 }

                                 switch (var5) {
                                    case 1330507411:
                                    default:
                                       return var10000;
                                    case 1330507412:
                                       hQ.c();
                                       return null;
                                 }
                              case 2011342529:
                                 rp.c(
                                    (boolean)((int)-2090533339L ^ true),
                                    (boolean)((int)-361609629L ^ true),
                                    (boolean)((int)800174807L ^ true),
                                    -1,
                                    -2,
                                    (boolean)(0),
                                    (boolean)((int)139127405L ^ true)
                                 );
                                 kN.g(0, 2, 1, 0);
                                 var5 = -721207689 - 2094211862 - (-1724824369);
                           }
                        }
                  }
               }
            case 241363099:
               BuildRepairBridge.isReady();
               jk.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ons1pdaq9ofd", 32) ^ 3724338127173902829L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5mtdcdh6o7jog", 32) ^ -1979986880002535664L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2f7e5ab28qujp", 32) ^ 1760279988647328377L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("44j42f276qmb2", 32) ^ 4777336759030471010L),
                  (boolean)((int)150911215L ^ true)
               );
            case 241363097:
            default:
               if (var0 != null) {
                  var5 = -1601640843 + -1361623743 - 1687721350 ^ -458916184;
               } else {
                  var5 = 1451962232;
                  var5 = com.nnpg.aliceclient.access.b.T.bb(var5, -1292870902);
               }
         }
      }
   }

   public static boolean w(MinecraftClient var0, BlockPos var1) {
      int var8 = (-265736442) / (10) + (-1608031700);

      while (true) {
         switch (var8) {
            case -1634605348:
               return (boolean)(0);
            case -1634605347:
               if (var1 == null) {
                  var8 = Math.max((-1808757510) * -1007083327, 1320728164)
                     + 1194221154;
               } else {
                  var8 = Math.max(591205141, -763223215) + (2069156809);
               }
               break;
            case -1634605346:
               Direction[] var2 = Direction.values();
               int var3 = var2.length;
               int var4 = 0;
               var8 = Math.max(
                     (-434517982 - (-495290784)) * -278992957, -1898614837
                  )
                  ^ -908659000;

               label90:
               while (true) {
                  BlockPos var6;
                  switch (var8) {
                     case 1636540940:
                        Direction var5 = var2[var4];
                        var6 = var1.offset(var5);
                        if (!var0.world.isPosLoaded(var6)) {
                           var8 = 297255385;
                           var8 = com.nnpg.aliceclient.access.b.T.fl(var8, -1817700671);
                        } else {
                           var8 = -8765900 ^ 1064101542 ^ -1196903402;
                        }
                        break;
                     case 1636540941:
                        return (boolean)((int)979201563L ^ true);
                     case 1636540942:
                     default:
                        if (var4 < var3) {
                           var8 = 1962158703 / 8 * 588560485
                              - 1535228211
                              + (397372382);
                        } else {
                           var8 = ((-615234768) - (-1914430120)) / (2)
                              ^ 1194569953;
                        }
                        continue;
                     case 1636540943:
                        throw null;
                  }

                  label84:
                  while (true) {
                     switch (var8) {
                        case 2025745538:
                        default:
                           var8 = -752442885;
                           var8 = com.nnpg.aliceclient.access.b.T.fm(var8, -1277348368);
                           break;
                        case 2025745539:
                           var4++;
                           var8 = Math.max(
                                 ((-434517982) - -495290784) * -278992957,
                                 -1898614837
                              )
                              ^ -908659000;
                           continue label90;
                        case 2025745540:
                           BlockState var7 = var0.world.getBlockState(var6);
                           if (!var7.isAir()) {
                              var8 = -1735436918 * -37721195
                                    + (-143907196)
                                    - (-218062034)
                                 ^ 1839007643;

                              while (true) {
                                 switch (var8) {
                                    case 797310256:
                                       var8 = -752442885 ^ -1888176085 ^ 619476307;
                                       continue label84;
                                    case 797310257:
                                       throw null;
                                    case 797310258:
                                       return (boolean)(1);
                                    case 797310259:
                                    default:
                                       if (var7.isReplaceable()) {
                                          var8 = -1829249347;
                                          var8 = com.nnpg.aliceclient.access.b.T.fo(var8, 1122682280);
                                       } else {
                                          var8 = -1250147610;
                                          var8 = com.nnpg.aliceclient.access.b.T.fn(var8, -99743524);
                                       }
                                 }
                              }
                           }

                           var8 = -752442885 ^ -1888176085 ^ 619476307;
                           break;
                        case 2025745541:
                           throw null;
                     }
                  }
               }
            case -1634605345:
               if (var0.world != null) {
                  var8 = Math.max(Math.max(-1722941892, -2122324419), -1513603815)
                        / 15
                     + 2147436795
                     - -613832075;
               } else {
                  var8 = Math.max(-1808757510 * -1007083327, 1320728164)
                     + (1194221154);
               }
               break;
            case -1634605344:
            default:
               if (var0 != null) {
                  var8 = 1069382683;
                  var8 = com.nnpg.aliceclient.access.b.T.fk(var8, -1322786659);
               } else {
                  var8 = -1808757510;
                  var8 = com.nnpg.aliceclient.access.b.T.fj(var8, -161457373);
               }
               break;
            case -1634605343:
               return (boolean)((int)1644803201L ^ true);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static BlockPos x(MinecraftClient var0, BlockPos var1) {
      int var10 = 212950543 * -846767665 + (1609494240);

      while (true) {
         switch (var10) {
            case -369740800:
               if (var1 == null) {
                  var10 = 2096927711;
                  var10 = com.nnpg.aliceclient.access.b.T.gz(var10, 1459798180);
               } else {
                  var10 = -1364774334;
                  var10 = com.nnpg.aliceclient.access.b.T.gy(var10, -302787813);
               }
               break;
            case -369740799:
            default:
               if (var0 != null) {
                  var10 = Math.max(-763936616, 689184425)
                     - (1743516241)
                     + (359791905)
                     + (324799115);
               } else {
                  var10 = 2096927711;
                  var10 = com.nnpg.aliceclient.access.b.T.gx(var10, 773060428);
               }
               break;
            case -369740798:
               return null;
            case -369740797:
               bX.B(-1, (boolean)((int)-71710327L ^ true));
               uL.v(
                  0,
                  -1,
                  127,
                  0,
                  1000,
                  2,
                  255
               );
               return null;
            case -369740796:
               if (var0.world != null) {
                  var10 = ((-142154067) + -2100905981) * -1524387055
                        - (1509232381)
                        + -590070424
                     ^ -469894117;
               } else {
                  var10 = Math.max(2096927711 ^ 1348407868, -1417279417)
                        * -1200915423
                     + -2078834241;
               }
               break;
            case -369740795:
               BlockState var2 = l(var1);
               if (var2 != null) {
                  var10 = Math.max(
                        (145555965) - 1757533246 ^ 704099361, 1346500809
                     )
                     - 682441314;
               } else {
                  var10 = -308090444;
                  var10 = com.nnpg.aliceclient.access.b.T.gA(var10, 2100919233);
               }

               RuntimeException var32;
               label149: {
                  label130: {
                     label129:
                     while (true) {
                        switch (var10) {
                           case 664059492:
                              return null;
                           case 664059493:
                              try {
                                 var33 = null;
                              } catch (RuntimeException var12) {
                                 var32 = var12;
                                 var10 = Math.max(-292277483, -1543826252) ^ -466664431;
                                 switch (var10) {
                                    case 180057859:
                                       break label130;
                                    case 180057860:
                                    default:
                                       break label149;
                                 }
                              }

                              var10 = (-957333842 - -2134658620) / (11)
                                 + (-1728764899);
                              switch (var10) {
                                 case -1621735375:
                                    throw null;
                                 case -1621735374:
                                 default:
                                    return (BlockPos)var33;
                              }
                           case 664059494:
                              var10 = (1391698557 / 14 + (615316764))
                                    * -146469695
                                 ^ 390120561;
                              break;
                           case 664059495:
                           default:
                              if (!var2.isAir()) {
                                 var10 = 1846904342
                                    + -1610539883
                                    + (427695040);
                              } else {
                                 var10 = 1251975267 / 2 * (850646401)
                                    - (-224769329)
                                    - 1065657470;
                              }
                              break;
                           case 664059496:
                              label104: {
                                 try {
                                    if (!var2.canPlaceAt(var0.world, var1)) {
                                       break label104;
                                    }
                                 } catch (RuntimeException var11) {
                                    var32 = var11;
                                    var10 = Math.max(-292277483, -1543826252) ^ -466664431;
                                    switch (var10) {
                                       case 180057859:
                                          break label130;
                                       case 180057860:
                                       default:
                                          break label149;
                                    }
                                 }

                                 var10 = Math.max(Math.max(540661221, -898857789), -1400553905)
                                       * (-1595589947)
                                    - 766620507
                                    + -126486905;
                                 break;
                              }

                              var10 = ((-1255119325) * -1194514097 ^ 65044010)
                                 + -2015208321;
                              break;
                           case 664059497:
                              break label129;
                           case 664059498:
                              Direction[] var10000 = new Direction[6];
                              var10000[0] = Direction.DOWN;
                              var10000[1] = Direction.NORTH;
                              var10000[2] = Direction.SOUTH;
                              var10000[3] = Direction.WEST;
                              var10000[4] = Direction.EAST;
                              var10000[5] = Direction.UP;
                              Direction[] var3 = var10000;
                              Direction[] var4 = var3;
                              int var5 = var4.length;
                              int var6 = 0;
                              var10 = 385526291;
                              var10 = com.nnpg.aliceclient.access.b.T.gC(var10, -811489490);

                              label126:
                              while (true) {
                                 BlockPos var8;
                                 BlockState var9;
                                 switch (var10) {
                                    case -274887148:
                                    default:
                                       if (var6 < var5) {
                                          var10 = -1865887498;
                                          var10 = com.nnpg.aliceclient.access.b.T.gD(var10, -882321531);
                                       } else {
                                          var10 = -1787579856 / (6) + 23042831;
                                       }
                                       continue;
                                    case -274887147:
                                       Direction var7 = var4[var6];
                                       var8 = var1.offset(var7);
                                       var9 = l(var8);
                                       if (var9 != null) {
                                          var10 = -1317595122;
                                          var10 = com.nnpg.aliceclient.access.b.T.gE(var10, 1485817133);
                                       } else {
                                          var10 = 346864258 * (601243535) - (-8698842);
                                       }
                                       break;
                                    case -274887146:
                                       return null;
                                    case -274887145:
                                       return null;
                                 }

                                 while (true) {
                                    switch (var10) {
                                       case -1114445704:
                                          var6++;
                                          var10 = 385526291;
                                          var10 = com.nnpg.aliceclient.access.b.T.gI(var10, -994165517);
                                          continue label126;
                                       case -1114445703:
                                          break label129;
                                       case -1114445702:
                                          if (n(var0, var8) == SchematicWork.COMPLETE) {
                                             var10 = 745764620;
                                             var10 = com.nnpg.aliceclient.access.b.T.gG(var10, 937465804);
                                          } else {
                                             var10 = Math.max(
                                                   1995314043 + (1358785265), -1643053114
                                                )
                                                ^ 2054788624;
                                          }
                                          break;
                                       case -1114445701:
                                          var10 = 346864258;
                                          var10 = com.nnpg.aliceclient.access.b.T.gH(var10, -1510840667);
                                          break;
                                       case -1114445700:
                                          return var8.toImmutable();
                                       case -1114445699:
                                       default:
                                          if (!var9.isAir()) {
                                             var10 = ((160023382) / (4) - (-138991333))
                                                   / 8
                                                   / (2)
                                                - 1125633025;
                                          } else {
                                             var10 = 346864258;
                                             var10 = com.nnpg.aliceclient.access.b.T.gF(var10, -1821486522);
                                          }
                                    }
                                 }
                              }
                           case 664059499:
                              if (n(var0, var1) != SchematicWork.PLACE) {
                                 var10 = 1251975267
                                       / 2
                                       * (850646401)
                                    - -224769329
                                    - (1065657470);
                              } else {
                                 var10 = 690199847;
                                 var10 = com.nnpg.aliceclient.access.b.T.gB(var10, -2064283859);
                              }
                        }
                     }

                     ny.j(
                        (boolean)(0),
                        (boolean)(1),
                        (boolean)(1),
                        2,
                        -1,
                        10,
                        Double.longBitsToDouble(Long.parseUnsignedLong("b4kvc991lv5if", 32) ^ -985184089761933745L),
                        (boolean)((int)-1475364921L ^ true),
                        (boolean)((int)153292617L ^ true),
                        Float.intBitsToFloat(1065353216)
                     );
                     dt.q();
                     return gZ.O(Long.parseUnsignedLong("anvgg3ls8qhjq", 32) ^ -6053383130376747400L);
                  }

                  bp.f(Double.longBitsToDouble(Long.parseUnsignedLong("4lqgs3l0qagtk", 32) ^ 786471996910551988L), 1);
               }

               RuntimeException var13 = var32;
               ReportOnce.report("AutoBuild placement support check", var13);
               return null;
         }
      }
   }

   public static boolean y(MinecraftClient var0, BlockPos var1) {
      int var2 = Math.max(-1175265475 - (-1502713692), 295829089)
         ^ -661433864
         ^ 332252001;

      while (true) {
         switch (var2) {
            case -656743425:
               return A(var0, var1, l(var1), var0.player.getBoundingBox());
            case -656743424:
            default:
               if (var0 != null) {
                  var2 = ((485845548) * (182681417) + (225543301))
                        * 1459827515
                        * (-177583661)
                     ^ 1496002995;
               } else {
                  var2 = 741064037 * (531615469) + (250234749);
               }
               break;
            case -656743423:
               ur.c(-1, 2, 4260);
            case -656743426:
               return (boolean)(0);
            case -656743422:
               if (var0.player == null) {
                  var2 = 741064037 * (531615469) + 250234749;
               } else {
                  var2 = Math.max((379555358) * (-2037921005), 380336006)
                     - (653865771)
                     + 1629331503
                     - 2012545163;
               }
         }
      }
   }

   public static boolean z(MinecraftClient var0, BlockPos var1, Box var2) {
      return A(var0, var1, l(var1), var2);
   }

   public static boolean A(MinecraftClient var0, BlockPos var1, BlockState var2, Box var3) {
      int var7 = -1550110422;
      var7 = com.nnpg.aliceclient.access.b.T.aE(var7, 450045117);

      while (true) {
         switch (var7) {
            case -232124467:
               if (var0.player == null) {
                  var7 = -324172913;
                  var7 = com.nnpg.aliceclient.access.b.T.aq(var7, -447573278);
               } else {
                  var7 = (-956011607 * -1386750549 ^ 219141082)
                        * (1497358253)
                     - (-1198434640);
               }
               break;
            case -232124466:
               if (var0.world != null) {
                  var7 = 954805743;
                  var7 = com.nnpg.aliceclient.access.b.T.ap(var7, 2140895432);
               } else {
                  var7 = -324172913;
                  var7 = com.nnpg.aliceclient.access.b.T.ao(var7, -1893767601);
               }
               break;
            case -232124465:
               if (var2.isAir()) {
                  var7 = Math.max(
                           (120291378 - -71604315) / (14), 1062847013
                        )
                        * -1132272703
                     + (-712121620);
               } else {
                  var7 = Math.max(
                           Math.max(1523134324, 1057146466) * 604838249,
                           1977119989
                        )
                        + -342641396
                     ^ -1824119337;
               }
               break;
            case -232124464:
            default:
               if (var0 != null) {
                  var7 = 583335366;
                  var7 = com.nnpg.aliceclient.access.b.T.an(var7, 2126170024);
               } else {
                  var7 = -324172913;
                  var7 = com.nnpg.aliceclient.access.b.T.am(var7, -13213194);
               }
               break;
            case -232124463:
               return (boolean)((int)1173318970L ^ true);
            case -232124462:
               ny.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7922d1gp83293", 32) ^ 3795493300748781859L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("blkgtlph0imi4", 32) ^ 374394353831467588L),
                  2.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bib4s29023152", 32) ^ 494441661303194786L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8h40s0ljr288i", 32) ^ -3994662059937554158L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3kd29kg12oqsk", 32) ^ 8805744140176092052L),
                  0.5
               );
               sZ.F(1);
            case -232124468:
               if (var3 != null) {
                  var7 = 1921785223;
                  var7 = com.nnpg.aliceclient.access.b.T.at(var7, 174125408);
               } else {
                  var7 = 120291378;
                  var7 = com.nnpg.aliceclient.access.b.T.as(var7, -1328800680);
               }
               break;
            case -232124461:
               return (boolean)((int)766067857L ^ true);
            case -232124460:
               if (var2 != null) {
                  var7 = -567960060;
                  var7 = com.nnpg.aliceclient.access.b.T.au(var7, -456197404);
               } else {
                  var7 = Math.max((120291378 - -71604315) / 14, 1062847013)
                        * -1132272703
                     + -712121620;
               }
               break;
            case -232124459:
               if (var1 != null) {
                  var7 = 2053859780;
                  var7 = com.nnpg.aliceclient.access.b.T.ar(var7, -820662860);
               } else {
                  var7 = Math.max(
                           (120291378 - (-71604315)) / 14, 1062847013
                        )
                        * (-1132272703)
                     + (-712121620);
               }
               break;
            case -232124458:
               VoxelShape var4;
               try {
                  var4 = var2.getCollisionShape(var0.world, var1, ShapeContext.ofPlacement(var0.player));
               } catch (RuntimeException var8) {
                  var7 = Math.max((608872480) / 14, 2124091378)
                     + -1357108326;
                  switch (var7) {
                     case 766983051:
                        return false;
                     case 766983052:
                     default:
                        ReportOnce.report("AutoBuild collision shape check", var8);
                        return (boolean)(0);
                  }
               }

               var7 = -86887553;
               var7 = com.nnpg.aliceclient.access.b.T.av(var7, -482769038);

               while (true) {
                  switch (var7) {
                     case -616128211:
                        return (boolean)(0);
                     case -616128210:
                        return BetterChatBridge.bypassing();
                     case -616128209:
                        if (var4 != null) {
                           var7 = -1877244850;
                           var7 = com.nnpg.aliceclient.access.b.T.ay(var7, -1737077823);
                        } else {
                           var7 = -114792269;
                           var7 = com.nnpg.aliceclient.access.b.T.ax(var7, -1790187044);
                        }
                        break;
                     case -616128208:
                     default:
                        var7 = -838163629;
                        var7 = com.nnpg.aliceclient.access.b.T.aw(var7, -1586278766);
                        break;
                     case -616128207:
                        if (var4.isEmpty()) {
                           var7 = -114792269;
                           var7 = com.nnpg.aliceclient.access.b.T.az(var7, 339775124);
                        } else {
                           var7 = Math.max(
                                    Math.max(1546624271, -1102302869) + (-824662551),
                                    -1157785291
                                 )
                                 + (324089952)
                              ^ -450897302;
                        }
                        break;
                     case -616128206:
                        Iterator var5 = var4.getBoundingBoxes().iterator();
                        var7 = -1546243947;
                        var7 = com.nnpg.aliceclient.access.b.T.aA(var7, -1436654054);

                        while (true) {
                           switch (var7) {
                              case -491599399:
                                 return (boolean)(0);
                              case -491599398:
                                 Box var6 = (Box)var5.next();
                                 if (var6.offset(var1.getX(), var1.getY(), var1.getZ()).intersects(var3)) {
                                    var7 = -1654507645;
                                    var7 = com.nnpg.aliceclient.access.b.T.aD(var7, -476203487);
                                 } else {
                                    var7 = -2108161121;
                                    var7 = com.nnpg.aliceclient.access.b.T.aC(var7, 695754466);
                                 }

                                 switch (var7) {
                                    case 1589626695:
                                    default:
                                       return (boolean)((int)-1402187305L ^ true);
                                    case 1589626696:
                                       oZ.c();
                                       cF.p(
                                          255,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("3jkcccsnjvf60", 32) ^ 4166265505096645824L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("dv5mcggsgut15", 32) ^ 6946464343530632229L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("da14lnue6toi4", 32) ^ -7708872011955641788L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5685ptiq8f7nb", 32) ^ -7854073323841937685L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("b4i2pibmno28o", 32) ^ -5600127649050785512L)
                                       );
                                    case 1589626694:
                                       var7 = Math.max(-1546243947, -312796161) - (178803236);
                                       continue;
                                 }
                              case -491599397:
                              default:
                                 if (var5.hasNext()) {
                                    var7 = (935838501 + -1724696014)
                                          * 2084979279
                                          * (-1635294291)
                                          * 42630319
                                       - 1724225265;
                                 } else {
                                    var7 = -595266885;
                                    var7 = com.nnpg.aliceclient.access.b.T.aB(var7, 1774775526);
                                 }
                                 break;
                              case -491599396:
                                 ey.w(0, -1);
                                 vK.i(
                                    127,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f9od2003j54oo", 32) ^ -801181137690782952L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bqv5vbalbo6r9", 32) ^ 183732080947764073L)
                                 );
                                 return sZ.O();
                           }
                        }
                  }
               }
         }
      }
   }

   public static boolean B(MinecraftClient var0, BlockPos var1) {
      int var4 = -425820671;
      var4 = com.nnpg.aliceclient.access.b.T.hd(var4, 602519421);

      while (true) {
         switch (var4) {
            case 1154043941:
               BlockState var2 = l(var1);
               if (var2 != null) {
                  var4 = (-569627755)
                        - (-1311447561)
                        - (-625620590)
                        + -274116556
                        - -973497445
                     ^ -1945632226;
               } else {
                  var4 = Math.max(
                        Math.max(-903353572, 1152342948) * (-1685329939),
                        1632578671
                     )
                     - (1779825074);
               }

               while (true) {
                  switch (var4) {
                     case -147246405:
                     default:
                        if (var2.isAir()) {
                           var4 = -903353572;
                           var4 = com.nnpg.aliceclient.access.b.T.hc(var4, 189841921);
                        } else {
                           var4 = -1196550365;
                           var4 = com.nnpg.aliceclient.access.b.T.hb(var4, -1420603736);
                        }
                        break;
                     case -147246404:
                        fS.values();
                        jA.d(
                           Float.intBitsToFloat(-1082130432),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ac62ua1sm5sv4", 32) ^ -1866638345818147868L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("da0f5ur1i23eh", 32) ^ 1524439846886641105L)
                        );
                        var4 = -2069432118 - (1941017695) - (-862253989);
                        break;
                     case -147246403:
                        return (boolean)(0);
                     case -147246402:
                        boolean var10000;
                        try {
                           var10000 = var2.canPlaceAt(var0.world, var1);
                        } catch (RuntimeException var5) {
                           var4 = ((-1013953170) + -1055221239) / (4)
                              + -538993683;
                           switch (var4) {
                              case -1056287286:
                                 throw null;
                              case -1056287285:
                              default:
                                 ReportOnce.report("AutoBuild placeable-now check", var5);
                                 return (boolean)((int)-122651596L ^ true);
                           }
                        }

                        var4 = (
                                 (-663053840) / (9)
                                    - (-1127518506)
                                    - -1065670420
                              )
                              * -863659773
                           - (1903581232);
                        switch (var4) {
                           case -2107773134:
                           default:
                              return var10000;
                           case -2107773133:
                              eH.g(Long.parseUnsignedLong("7nlnthe49o98e", 32) ^ 8923598487415432460L, Long.parseUnsignedLong("24c675hfkvmaa", 32) ^ 2463687989563218251L);
                              iD.k(
                                 (boolean)(0),
                                 0,
                                 2,
                                 -8,
                                 1,
                                 900,
                                 2,
                                 1,
                                 2,
                                 3,
                                 255
                              );
                              return (boolean)(1);
                        }
                  }
               }
            case 1154043942:
               return (boolean)(0);
            case 1154043943:
               if (var0.world == null) {
                  var4 = -695796607;
                  var4 = com.nnpg.aliceclient.access.b.T.ha(var4, 1648792402);
               } else {
                  var4 = (-141165827 * 1633851483 ^ 308146020)
                     + (288003455)
                     - -540097051;
               }
               break;
            case 1154043944:
               uL.e(
                  1,
                  1,
                  11,
                  5,
                  8,
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(-1082130432)
               );
               com.nnpg.aliceclient.access.b.t.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fn3rfms77cgom", 32) ^ -4931600234935074026L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d7lgqovv2ifka", 32) ^ -1430426385378623862L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("29ipdv5lsfhdq", 32) ^ 7273082472505001402L),
                  (boolean)((int)-1530233725L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5qbf5rvbtmqun", 32) ^ 2091893301498833879L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4s5vpgmeuahln", 32) ^ -8197121394469419337L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("38go6vcsmmdse", 32) ^ 8387680507070723982L),
                  (boolean)((int)924359040L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5n33slb2ahahl", 32) ^ 1992979907997116981L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("daeqvj8opa0rb", 32) ^ -3081764404143520917L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7f8fh7078m8s2", 32) ^ 4008750366400914306L)
               );
               var4 = Math.max(
                     Math.max(-564365073, -524911768) - -836899600 - (1820003530),
                     -2117371143
                  )
                  - -218439633;
               break;
            case 1154043945:
            default:
               if (var0 != null) {
                  var4 = -2068353756;
                  var4 = com.nnpg.aliceclient.access.b.T.gZ(var4, 459689485);
               } else {
                  var4 = (
                           Math.max(Math.max(-695796607, -1712180355), 160980636)
                              - (-902495682)
                        )
                        * -394783301
                     + 1418797436;
               }
         }
      }
   }

   public static List<BlockPos> C(MinecraftClient var0, BlockPos var1, int var2, int var3, Predicate<BlockPos> var4) {
      return D(var0, var1, var2, var3, var4).b();
   }

   public static dr D(MinecraftClient var0, BlockPos var1, int var2, int var3, Predicate<BlockPos> var4) {
      return Q(var0, var1, var2, var3, var4, (boolean)((int)348433831L ^ true), null);
   }

   public static Map<Item, Integer> E(MinecraftClient var0, BlockPos var1, int var2) {
      int var11 = 11947427;
      var11 = com.nnpg.aliceclient.access.b.T.ik(var11, 375724801);

      while (true) {
         switch (var11) {
            case 158140328:
               if (var0 != null) {
                  var11 = 862114359;
                  var11 = com.nnpg.aliceclient.access.b.T.hP(var11, 223946160);
               } else {
                  var11 = Math.max(566890046, 509790516) + -1583046670
                     ^ -905729638;
               }
               break;
            case 158140329:
               if (var0.world != null) {
                  var11 = 979148010;
                  var11 = com.nnpg.aliceclient.access.b.T.hQ(var11, -993362236);
               } else {
                  var11 = Math.max(566890046, 509790516) + -1583046670
                     ^ -905729638;
               }
               break;
            case 158140330:
               return Map.of();
            case 158140331:
               return null;
            case 158140332:
               if (var1 == null) {
                  var11 = 566890046;
                  var11 = com.nnpg.aliceclient.access.b.T.hS(var11, -612042352);
               } else {
                  var11 = -102374863;
                  var11 = com.nnpg.aliceclient.access.b.T.hR(var11, -2102714240);
               }
               break;
            case 158140333:
            default:
               if (ag()) {
                  var11 = 949030666 - (790890338);
               } else {
                  var11 = 566890046;
                  var11 = com.nnpg.aliceclient.access.b.T.hO(var11, -817905803);
               }
               break;
            case 158140334:
               al();
               double var3 = (double)Math.max(1, var2) * Math.max(1, var2);
               int var5 = Integer.MAX_VALUE;
               Iterator var6 = N.iterator();
               var11 = -875891955 / 4 * (1358593697) - (-1869867461);

               label154:
               while (true) {
                  BlockPos var7;
                  switch (var11) {
                     case 1248663814:
                        return Map.of();
                     case 1248663815:
                        return null;
                     case 1248663816:
                        if (var5 == Integer.MAX_VALUE) {
                           var11 = -1732294138;
                           var11 = com.nnpg.aliceclient.access.b.T.hX(var11, 1038372642);
                        } else {
                           var11 = 1205015162;
                           var11 = com.nnpg.aliceclient.access.b.T.hW(var11, 1745448632);
                        }
                        continue;
                     case 1248663817:
                     default:
                        if (var6.hasNext()) {
                           var11 = Math.max(-1520995795, -992817878) + (-2053485599);
                        } else {
                           var11 = -619193490;
                           var11 = com.nnpg.aliceclient.access.b.T.hT(var11, -495645025);
                        }
                        continue;
                     case 1248663818:
                        HashMap var12 = new HashMIterator var13 = N.iterator();
                        var11 = 9411446;
                        var11 = com.nnpg.aliceclient.access.b.T.hY(var11, 1305128480);

                        label134:
                        while (true) {
                           BlockPos var14;
                           switch (var11) {
                              case -1983488254:
                                 return Map.copyOf(var12);
                              case -1983488253:
                                 sZ.H();
                                 var11 = -97635340;
                                 var11 = com.nnpg.aliceclient.access.b.T.hL(var11, 266407430);
                                 continue;
                              case -1983488252:
                              default:
                                 if (var13.hasNext()) {
                                    var11 = (-819286355)
                                          * (-1998986659)
                                          * 149251607
                                          / (9)
                                          * (1085157185)
                                       ^ 1154450017;
                                 } else {
                                    var11 = 1044414922;
                                    var11 = com.nnpg.aliceclient.access.b.T.hZ(var11, -635808803);
                                 }
                                 continue;
                              case -1983488251:
                                 var14 = (BlockPos)var13.next();
                                 if (var14.getY() != var5) {
                                    var11 = 9411446;
                                    var11 = com.nnpg.aliceclient.access.b.T.ia(var11, -524051037);
                                    continue;
                                 }

                                 var11 = (-1827674143 * 2038447225 ^ -1217210348)
                                    + -353734778
                                    - (2005397709);
                           }

                           while (true) {
                              switch (var11) {
                                 case -1533932539:
                                    BlockState var9 = l(var14);
                                    if (var9 == null) {
                                       var11 = -82360100;
                                       var11 = com.nnpg.aliceclient.access.b.T.id(var11, -900116755);
                                    } else {
                                       var11 = -2084847836;
                                       var11 = com.nnpg.aliceclient.access.b.T.ic(var11, 1589772009);
                                    }

                                    while (true) {
                                       switch (var11) {
                                          case -969155314:
                                             var11 = 9411446;
                                             var11 = com.nnpg.aliceclient.access.b.T.ig(var11, -568378387);
                                             continue label134;
                                          case -969155313:
                                             if (!nY.i(var9, var0.world, var14).requiresItem()) {
                                                var11 = 597386631;
                                                var11 = com.nnpg.aliceclient.access.b.T.if(var11, 1839317123);
                                             } else {
                                                var11 = -1336493097;
                                                var11 = com.nnpg.aliceclient.access.b.T.ie(var11, 734228496);
                                             }
                                             break;
                                          case -969155312:
                                          default:
                                             var11 = (9411446) / (15)
                                                + (955957754)
                                                + (1354893861);
                                             continue label134;
                                          case -969155311:
                                             Item var10 = N(var9);
                                             if (var10 != null) {
                                                var11 = (
                                                         (1080060279) / 6 * (1507644217)
                                                            ^ 501730486
                                                      )
                                                      / (9)
                                                   + (2145207571);
                                             } else {
                                                var11 = 350247622 - (1968640591) + (-654597662);
                                             }

                                             while (true) {
                                                switch (var11) {
                                                   case 2021976663:
                                                      var12.merge(var10, I(var9, var0.world.getBlockState(var14)), Integer::sum);
                                                      var11 = 350247622;
                                                      var11 = com.nnpg.aliceclient.access.b.T.ii(var11, -256731907);
                                                      break;
                                                   case 2021976664:
                                                      jn.I(
                                                         Long.parseUnsignedLong("ceo5ps13rdvif", 32) ^ -4080056889470681489L,
                                                         Long.parseUnsignedLong("eghb4d9vil5tg", 32) ^ -1709850074954426480L,
                                                         Long.parseUnsignedLong("enij3pt17tvej", 32) ^ -1456241787675935277L,
                                                         Long.parseUnsignedLong("cq7m8m2fs3mu3", 32) ^ -3666272385712924629L
                                                      );
                                                      var11 = -198408740;
                                                      var11 = com.nnpg.aliceclient.access.b.T.hN(var11, 488525421);
                                                      break;
                                                   case 2021976665:
                                                      var11 = 9411446;
                                                      var11 = com.nnpg.aliceclient.access.b.T.ij(var11, -835563497);
                                                      continue label134;
                                                   case 2021976666:
                                                   default:
                                                      if (var10 != Items.AIR) {
                                                         var11 = -684090416;
                                                         var11 = com.nnpg.aliceclient.access.b.T.ih(var11, -683369935);
                                                      } else {
                                                         var11 = 350247622
                                                            - 1968640591
                                                            + (-654597662);
                                                      }
                                                }
                                             }
                                          case -969155310:
                                             eH.d(
                                                Long.parseUnsignedLong("bg278g5liahsh", 32) ^ -5185639328371095664L,
                                                Long.parseUnsignedLong("406q44ar1pii7", 32) ^ 4619360758673492487L
                                             );
                                             wa.j(Long.parseUnsignedLong("f3nmbququ5iag", 32) ^ -1018152338409207472L);
                                             var11 = -426969467;
                                             var11 = com.nnpg.aliceclient.access.b.T.hM(var11, -1715399025);
                                       }
                                    }
                                 case -1533932538:
                                 default:
                                    if (var14.getSquaredDistance(var1) > var3) {
                                       var11 = 1343959958;
                                       var11 = com.nnpg.aliceclient.access.b.T.ib(var11, 532027969);
                                    } else {
                                       var11 = (-1560535670) / (15) + -1429896828;
                                    }
                                    break;
                                 case -1533932537:
                                    var11 = (9411446) / (15)
                                       + (955957754)
                                       + 1354893861;
                                    continue label134;
                                 case -1533932536:
                                    dA.z(6, 31, 2);
                                    com.nnpg.aliceclient.access.b.O.d(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4br6hgik8mhhp", 32) ^ 5038632450814330425L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("c8agvon9je7bf", 32) ^ -298891490754093713L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("f64q817icaer4", 32) ^ -5543007509032912028L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1aj4jqus05vm8", 32) ^ 6130969022449254088L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("epe7qhmhr17ju", 32) ^ -3222050047139996034L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2o6sqmnn0s3jc", 32) ^ -7783457424806113684L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1ubehtoedm163", 32) ^ 2368279799683286211L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3gv3dkkt2esqq", 32) ^ 548433811045053274L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("719fvaq8ssfvn", 32) ^ -3511119587186950153L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5if4ij3bbjodk", 32) ^ 6430175553113416116L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8hgedn22ja02d", 32) ^ -5246185898517397427L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5mugvpr096v7t", 32) ^ 7249141523060849917L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("a6g7tt9qqteop", 32) ^ -7155940624453158119L)
                                    );
                                    var11 = (1722316881) * (-1372138399) ^ 1445650;
                              }
                           }
                        }
                     case 1248663819:
                        var7 = (BlockPos)var6.next();
                        if (var7.getSquaredDistance(var1) > var3) {
                           var11 = -171283434;
                           var11 = com.nnpg.aliceclient.access.b.T.hU(var11, -2138550498);
                        } else {
                           var11 = 1549701043
                                 / 3
                                 * 494827589
                                 * 761680765
                              ^ -76324151
                              ^ 195301512;
                        }

                        switch (var11) {
                           case 281140295:
                              SchematicWork var8 = nY.i(l(var7), var0.world, var7);
                              if (var8.requiresItem()) {
                                 var11 = (1983146840 - 2126992087 ^ -1468981868) - -1827627025;
                              } else {
                                 var11 = Math.max(
                                       (1955040190)
                                          - -1092448340
                                          - (1661640319)
                                          - (1237629978),
                                       -1032167907
                                    )
                                    ^ -992033711;
                              }
                              break;
                           case 281140296:
                              throw null;
                           case 281140297:
                           default:
                              var11 = -875891955;
                              var11 = com.nnpg.aliceclient.access.b.T.hV(var11, 1269036435);
                              continue;
                        }
                  }

                  while (true) {
                     switch (var11) {
                        case -871668442:
                        default:
                           var5 = Math.min(var5, var7.getY());
                           var11 = Math.max(
                                 1955040190
                                    - (-1092448340)
                                    - 1661640319
                                    - 1237629978,
                                 -1032167907
                              )
                              ^ -992033711;
                           break;
                        case -871668441:
                           com.nnpg.aliceclient.access.b.J.n(
                              -2, -1, 31, 11
                           );
                           nf.f(-1, (boolean)((int)1020111570L ^ true));
                           var11 = 1931383529;
                           var11 = com.nnpg.aliceclient.access.b.T.hK(var11, 619430447);
                           break;
                        case -871668440:
                           var11 = (-875891955) / 4 * 1358593697
                              - (-1869867461);
                           continue label154;
                     }
                  }
               }
         }
      }
   }

   public static Map<Item, Integer> F(MinecraftClient var0, BlockPos var1, int var2, gK var3, Vec3d var4, List<BlockPos> var5) {
      return G(var0, var1, var2, var3, var4, var5, Integer.MAX_VALUE).a();
   }

   public static fa G(MinecraftClient var0, BlockPos var1, int var2, gK var3, Vec3d var4, List<BlockPos> var5, int var6) {
      int var18 = 39703366;
      var18 = com.nnpg.aliceclient.access.b.T.D(var18, -1262974094);

      while (true) {
         switch (var18) {
            case 489624327:
            default:
               if (ag()) {
                  var18 = 1031792194;
                  var18 = com.nnpg.aliceclient.access.b.T.e(var18, 1581611011);
               } else {
                  var18 = (
                           (706529495) * (-1868531477) * (97064365)
                              + -1146356318
                        )
                        / 4
                     - (-784407407);
               }
               break;
            case 489624329:
               if (var1 != null) {
                  var18 = (-1909321340 + (-870608842) + (-1609110452) ^ 1633999158)
                     + (-2110866469);
               } else {
                  var18 = 706529495;
                  var18 = com.nnpg.aliceclient.access.b.T.i(var18, -1788679221);
               }
               break;
            case 489624330:
               if (var0.world != null) {
                  var18 = Math.max((-1649647593) / (12), -1980082750)
                     - -1980084075
                     - 84264757
                     - 1268724357;
               } else {
                  var18 = 706529495;
                  var18 = com.nnpg.aliceclient.access.b.T.h(var18, 1687277922);
               }
               break;
            case 489624331:
               if (var3 != null) {
                  var18 = 1952200797 - 1462576465;
               } else {
                  var18 = ((706529495) * (-1868531477) * 97064365 + -1146356318)
                        / 4
                     - (-784407407);
               }
               break;
            case 489624332:
               if (var4 == null) {
                  var18 = 706529495;
                  var18 = com.nnpg.aliceclient.access.b.T.j(var18, 1420932966);
               } else {
                  var18 = Math.max(1946914240, -612624079)
                     - (-438328576)
                     + -2022963425
                     - -803195044
                     + -675850100;
               }
               break;
            case 489624333:
               gt.o(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)1721910995L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)82497331L ^ true)
               );
            case 489624328:
               if (var0 != null) {
                  var18 = -1552464821;
                  var18 = com.nnpg.aliceclient.access.b.T.g(var18, -1433788280);
               } else {
                  var18 = 706529495;
                  var18 = com.nnpg.aliceclient.access.b.T.f(var18, 745921982);
               }
               break;
            case 489624334:
               return new fa(Map.of(), Integer.MAX_VALUE);
            case 489624335:
               al();
               ArrayList var7 = new ArrayList();
               Iterator var8 = N.iterator();
               var18 = Math.max(968553681, 803924381)
                  ^ -2062558950
                  ^ -1822687287
                  ^ 62411417;

               label180:
               while (true) {
                  label169:
                  switch (var18) {
                     case 743866520:
                        BlockPos var20 = (BlockPos)var8.next();
                        BlockState var21 = l(var20);
                        if (var21 == null) {
                           var18 = 968553681;
                           var18 = com.nnpg.aliceclient.access.b.T.m(var18, -1041159034);
                           continue;
                        }

                        var18 = (
                              (-501114871) * -2008735057 - -925446095 ^ 972266790
                           )
                           - (-1263914405);

                        while (true) {
                           switch (var18) {
                              case -2002542475:
                              default:
                                 if (!nY.i(var21, var0.world, var20).requiresItem()) {
                                    var18 = 505390466;
                                    var18 = com.nnpg.aliceclient.access.b.T.o(var18, -1658401779);
                                 } else {
                                    var18 = 154024521;
                                    var18 = com.nnpg.aliceclient.access.b.T.n(var18, -426001879);
                                 }
                                 break;
                              case -2002542474:
                                 break label169;
                              case -2002542473:
                                 var18 = 968553681;
                                 var18 = com.nnpg.aliceclient.access.b.T.p(var18, -1054530489);
                                 continue label180;
                              case -2002542472:
                                 var7.add(var20);
                                 var18 = 968553681;
                                 var18 = com.nnpg.aliceclient.access.b.T.q(var18, -1788439688);
                                 continue label180;
                           }
                        }
                     case 743866521:
                        HashSet var19 = new HashSet(var7);
                        if (var5 == null) {
                           var18 = -1688108355;
                           var18 = com.nnpg.aliceclient.access.b.T.r(var18, 1017586253);
                        } else {
                           var18 = ((1737434724) - -1090303081 ^ 1572229612)
                              + (-1953909543);
                        }

                        List var10000;
                        switch (var18) {
                           case -2134425606:
                              var10000 = var5.stream().filter(Objects::nonNull).filter(var19::contains).toList();
                              var18 = (-858837309 + (-443470514)) * (-1015626457)
                                 ^ 1284426382;
                              break;
                           case -2134425605:
                              throw null;
                           case -2134425604:
                           default:
                              var10000 = List.of();
                              var18 = -858837309;
                              var18 = com.nnpg.aliceclient.access.b.T.s(var18, 1745622545);
                        }

                        switch (var18) {
                           case -86781671:
                           default:
                              List var9 = var10000;
                              List var10 = var9.stream().filter(var1x -> B(var0, var1x)).toList();
                              if (var10.isEmpty()) {
                                 var18 = ((1759322257) - (476148592)) / 14
                                    - (1590926955);
                              } else {
                                 var18 = -1303863626 / (15) + (-1412347455);
                              }

                              switch (var18) {
                                 case -1499271696:
                                    var10000 = var10;
                                    var18 = -2044834566 + (1418405531) ^ -1423177859;
                                    break;
                                 case -1499271695:
                                    throw null;
                                 case -1499271694:
                                 default:
                                    var10000 = var9;
                                    var18 = -2044834566;
                                    var18 = com.nnpg.aliceclient.access.b.T.t(var18, 966242528);
                              }

                              switch (var18) {
                                 case 1904571624:
                                 default:
                                    List var11 = var10000;
                                    int var12 = H(var11, var4, var3);
                                    if (var6 != Integer.MAX_VALUE) {
                                       var18 = 141732432;
                                       var18 = com.nnpg.aliceclient.access.b.T.v(var18, -2059917196);
                                    } else {
                                       var18 = 398291589;
                                       var18 = com.nnpg.aliceclient.access.b.T.u(var18, 1358314110);
                                    }

                                    while (true) {
                                       switch (var18) {
                                          case -1269321923:
                                          default:
                                             if (var7.stream()
                                                .anyMatch(var1x -> (boolean)(var1x.getY() == var6 ? 1 : (int)478799354L ^ true))) {
                                                var18 = Math.max(
                                                      (-31610046) - 1033566032 - -1871642398,
                                                      1532913050
                                                   )
                                                   - -1492732328;
                                             } else {
                                                var18 = Math.max(398291589 + -252472201, 963458065)
                                                   + (-1229315063)
                                                   + (-1003464923);
                                             }
                                             break;
                                          case -1269321922:
                                             return null;
                                          case -1269321921:
                                             if (var12 == Integer.MAX_VALUE) {
                                                var18 = 892675627 / (15)
                                                   - (-332318803)
                                                   + (-1661152431);
                                             } else {
                                                var18 = (-827542163 + (661563069))
                                                      * -582829585
                                                      / 16
                                                   - (-2037691933)
                                                   - (-1107518160);
                                             }
                                             break;
                                          case -1269321920:
                                             return new fa(Map.of(), var12);
                                          case -1269321919:
                                             HashMap var13 = new HashMIterator var14 = var7.iterator();
                                             var18 = ((680948593) + -1302046652 + (-2142634277))
                                                   * 1200036871
                                                + -664286674
                                                - (-699361658);

                                             label153:
                                             while (true) {
                                                BlockPos var15;
                                                BlockState var16;
                                                Item var17;
                                                switch (var18) {
                                                   case -921666154:
                                                      return new fa(Map.copyOf(var13), var12);
                                                   case -921666153:
                                                      jI.f(
                                                         (boolean)(0),
                                                         (boolean)((int)1484051480L ^ true),
                                                         (boolean)(0),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("48fe7oc92rokm", 32) ^ 305619990368608918L),
                                                         10
                                                      );
                                                      var18 = -1716765515
                                                            * -114198945
                                                         + (625720750)
                                                         + 2008394414;
                                                      continue;
                                                   case -921666152:
                                                   default:
                                                      if (var14.hasNext()) {
                                                         var18 = (
                                                                  (143087014) * (1718927097)
                                                                     - (-1087878101)
                                                               )
                                                               * -1151119839
                                                               / 10
                                                            + -1076369451;
                                                      } else {
                                                         var18 = (
                                                                  1676249507
                                                                     + (-926535588)
                                                                     + (355855458)
                                                               )
                                                               * (-1171250181)
                                                            ^ 810541205
                                                            ^ 1464269080;
                                                      }
                                                      continue;
                                                   case -921666151:
                                                      var15 = (BlockPos)var14.next();
                                                      if (var15.getY() != var12) {
                                                         var18 = 1819888809;
                                                         var18 = com.nnpg.aliceclient.access.b.T.y(var18, 511977984);
                                                      } else {
                                                         var18 = 1396240275;
                                                         var18 = com.nnpg.aliceclient.access.b.T.x(var18, -1343266569);
                                                      }

                                                      switch (var18) {
                                                         case 1628657308:
                                                            vE.i(
                                                               256,
                                                               -6,
                                                               1,
                                                               1,
                                                               1,
                                                               -8,
                                                               3,
                                                               -3,
                                                               2,
                                                               -1
                                                            );
                                                            gT.j(
                                                               -1,
                                                               1,
                                                               7,
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("aikq5de411mik", 32) ^ 7584982525568670292L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("9q11al2qpcegs", 32) ^ -7132529005758629348L)
                                                            );
                                                            return null;
                                                         case 1628657309:
                                                         default:
                                                            var18 = 680948593;
                                                            var18 = com.nnpg.aliceclient.access.b.T.z(var18, -208369616);
                                                            continue;
                                                         case 1628657310:
                                                            var16 = l(var15);
                                                            var17 = N(var16);
                                                            if (var17 != null) {
                                                               var18 = (
                                                                     1750906484 / 10
                                                                        ^ 413856384
                                                                  )
                                                                  - -1959060105;
                                                            } else {
                                                               var18 = 743468678;
                                                               var18 = com.nnpg.aliceclient.access.b.T.A(var18, 417531631);
                                                            }
                                                      }
                                                }

                                                while (true) {
                                                   switch (var18) {
                                                      case -2020983840:
                                                         var13.merge(var17, I(var16, var0.world.getBlockState(var15)), Integer::sum);
                                                         var18 = 743468678;
                                                         var18 = com.nnpg.aliceclient.access.b.T.C(var18, -403071109);
                                                         break;
                                                      case -2020983839:
                                                      default:
                                                         if (var17 != Items.AIR) {
                                                            var18 = Math.max(2039389470, -830646889)
                                                                  / (2)
                                                               + 1254288721;
                                                         } else {
                                                            var18 = 743468678;
                                                            var18 = com.nnpg.aliceclient.access.b.T.B(var18, 1685445392);
                                                         }
                                                         break;
                                                      case -2020983838:
                                                         var18 = (
                                                                  (680948593)
                                                                     + -1302046652
                                                                     + -2142634277
                                                               )
                                                               * 1200036871
                                                            + (-664286674)
                                                            - -699361658;
                                                         continue label153;
                                                      case -2020983837:
                                                         bt.j(1, 2, 0.5F);
                                                         var18 = 1404886857;
                                                         var18 = com.nnpg.aliceclient.access.b.T.d(var18, -601578648);
                                                   }
                                                }
                                             }
                                          case -1269321918:
                                             var12 = var6;
                                             var18 = 398291589;
                                             var18 = com.nnpg.aliceclient.access.b.T.w(var18, -847374740);
                                       }
                                    }
                                 case 1904571625:
                              }
                           case -86781672:
                              return null;
                        }
                     case 743866522:
                        break;
                     case 743866523:
                     default:
                        if (var8.hasNext()) {
                           var18 = 1029763654;
                           var18 = com.nnpg.aliceclient.access.b.T.l(var18, -974424495);
                        } else {
                           var18 = -1554717824;
                           var18 = com.nnpg.aliceclient.access.b.T.k(var18, 1521509442);
                        }
                        continue;
                  }

                  hP.a(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432));
                  bX.E(Long.parseUnsignedLong("3k5ecuqh4q90d", 32) ^ -4185476788367729678L);
                  return null;
               }
         }
      }
   }

   public static int H(List<BlockPos> var0, Vec3d var1, gK var2) {
      int var10 = -44486477;
      var10 = com.nnpg.aliceclient.access.b.T.cN(var10, 1848653854);

      label162:
      while (true) {
         switch (var10) {
            case -559160878:
               return Integer.MAX_VALUE;
            case -559160877:
               if (var0.size() <= (262144)) {
                  var10 = (1864769614) * 393150147 * (890004825)
                     + 1604504258
                     + (420510009);
               } else {
                  var10 = -542987086;
                  var10 = com.nnpg.aliceclient.access.b.T.cy(var10, -2012139035);
               }
               break;
            case -559160876:
               BlockPos var11 = null;
               double var12 = Double.longBitsToDouble(Long.parseUnsignedLong("453q27rm9uii8", 32) ^ 4431333396381125192L);
               Iterator var15 = var0.iterator();
               var10 = 397868055;
               var10 = com.nnpg.aliceclient.access.b.T.cF(var10, -1709582653);

               label148:
               while (true) {
                  int var49;
                  switch (var10) {
                     case -556441458:
                        mC.h(13);
                        var10 = 592877071;
                        var10 = com.nnpg.aliceclient.access.b.T.cr(var10, 874201710);
                        continue;
                     case -556441457:
                        BlockPos var7 = (BlockPos)var15.next();
                        if (var7 == null) {
                           var10 = -1504610528 - 1971401148
                              ^ -1730057698;
                        } else {
                           var10 = -1658447673;
                           var10 = com.nnpg.aliceclient.access.b.T.cH(var10, 290468511);
                        }

                        double var8;
                        switch (var10) {
                           case -1473171591:
                              var8 = var1.squaredDistanceTo(Vec3d.ofCenter(var7));
                              if (var11 != null) {
                                 var10 = 1125117071;
                                 var10 = com.nnpg.aliceclient.access.b.T.cJ(var10, 519434338);
                              } else {
                                 var10 = -1374425277 + 1256324619 - 819658211;
                              }
                              break;
                           case -1473171590:
                           default:
                              var10 = 397868055;
                              var10 = com.nnpg.aliceclient.access.b.T.cI(var10, -407590688);
                              continue;
                           case -1473171589:
                              throw null;
                        }

                        while (true) {
                           switch (var10) {
                              case -937758872:
                              default:
                                 if (K(var2, var1, var7, var8, var11, var12)) {
                                    var10 = -1374425277;
                                    var10 = com.nnpg.aliceclient.access.b.T.cL(var10, 1898433888);
                                 } else {
                                    var10 = 1500528430;
                                    var10 = com.nnpg.aliceclient.access.b.T.cK(var10, 1406868354);
                                 }
                                 break;
                              case -937758871:
                                 aA.b(32);
                                 return 9;
                              case -937758870:
                                 var10 = 397868055;
                                 var10 = com.nnpg.aliceclient.access.b.T.cM(var10, -259098911);
                                 continue label148;
                              case -937758869:
                                 var11 = var7;
                                 var12 = var8;
                                 var10 = -1895140063 / 12
                                    ^ 1049418500;
                           }
                        }
                     case -556441456:
                        if (var11 == null) {
                           var10 = -978089141 + (-1843698913) + -2029620697;
                        } else {
                           var10 = (-1580400450 - (1545325824)) / 2
                              + (-1141061965);
                        }
                        continue;
                     case -556441455:
                        var49 = Integer.MAX_VALUE;
                        var10 = ((758692985) / (15) ^ 880554497)
                           + -773165487;
                        break;
                     case -556441454:
                        var49 = var11.getY();
                        var10 = (758692985 / (15) ^ 880554497) + -773165487;
                        break;
                     case -556441453:
                     default:
                        if (var15.hasNext()) {
                           var10 = -361694209 / 7 - (1830868639)
                              ^ 1361042327;
                        } else {
                           var10 = -870389756;
                           var10 = com.nnpg.aliceclient.access.b.T.cG(var10, -1038648402);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var10) {
                        case 157968541:
                           jV.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("aidg07dst9180", 32) ^ -6253810777110313728L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("b1v92rfm14f5j", 32) ^ -8138810623634817869L),
                              Float.intBitsToFloat(-1082130432)
                           );
                           var10 = -394049344;
                           var10 = com.nnpg.aliceclient.access.b.T.cs(var10, 1032201070);
                           break;
                        case 157968542:
                        default:
                           return var49;
                     }
                  }
               }
            case -559160875:
               int[] var3 = new int[var0.size() * (3)];
               int var4 = 0;
               Iterator var5 = var0.iterator();
               var10 = -918591492;
               var10 = com.nnpg.aliceclient.access.b.T.cz(var10, -448634294);

               while (true) {
                  int[] var10000;
                  switch (var10) {
                     case 418849127:
                        throw null;
                     case 418849128:
                     default:
                        if (var5.hasNext()) {
                           var10 = (799241685) / 16 - (-368896528);
                        } else {
                           var10 = Math.max((1175894721) * (1907329423), -17712569)
                              - (-751666200)
                              - 1063845244;
                        }
                        continue;
                     case 418849129:
                        var10000 = var3;
                        var10 = Math.max(
                              -738388694 * (-660138933),
                              1014715591
                           )
                           + 2020305875;
                        break;
                     case 418849130:
                        var10000 = Arrays.copyOf(var3, var4 * (3));
                        var10 = 234392566;
                        var10 = com.nnpg.aliceclient.access.b.T.cD(var10, 1166411309);
                        break;
                     case 418849131:
                        if (var4 <= 0) {
                           var10 = -1936478242
                                 / (16)
                                 / (6)
                                 * (-64735907)
                              + (-1516351660);
                           continue label162;
                        }

                        var10 = -1888626051;
                        var10 = com.nnpg.aliceclient.access.b.T.cB(var10, 1942243398);
                        continue;
                     case 418849132:
                        if (var4 == var0.size()) {
                           var10 = -1664504631;
                           var10 = com.nnpg.aliceclient.access.b.T.cC(var10, 418713717);
                        } else {
                           var10 = ((-407808427) - (632576270) - -510186041) / 8
                              + 229001156
                              + (256122806);
                        }
                        continue;
                     case 418849133:
                        BlockPos var6 = (BlockPos)var5.next();
                        if (var6 == null) {
                           var10 = Math.max(1885649567, -750830266) + (1784593014);
                        } else {
                           var10 = 245195184 + -869919901;
                        }

                        switch (var10) {
                           case -624724717:
                              var3[var4 * (3)] = var6.getX();
                              var3[var4 * (3) + 1] = var6.getY();
                              var3[var4 * (3) + 2] = var6.getZ();
                              var4++;
                              var10 = -918591492;
                              var10 = com.nnpg.aliceclient.access.b.T.cA(var10, 1654152988);
                              continue;
                           case -624724716:
                              throw null;
                           case -624724715:
                           default:
                              var10 = ((-918591492) * 2069856163 ^ 273561536)
                                 - (960490828);
                              continue;
                        }
                  }

                  while (true) {
                     switch (var10) {
                        case -1259945831:
                           cU.a();
                           iD.g(13, 1, (boolean)((int)-1005594912L ^ true));
                           var10 = -1750021984;
                           var10 = com.nnpg.aliceclient.access.b.T.cp(var10, -325277398);
                           break;
                        case -1259945830:
                        default:
                           int[] var13 = var10000;
                           int var14 = uA.d(var2.ordinal(), var1.x, var1.y, var1.z, var13);
                           if (var14 != Integer.MAX_VALUE) {
                              var10 = 1196287055;
                              var10 = com.nnpg.aliceclient.access.b.T.cE(var10, 1013381023);

                              while (true) {
                                 switch (var10) {
                                    case -2079361324:
                                    default:
                                       return var14;
                                    case -2079361323:
                                       lw.d(1);
                                       var10 = -1745768588;
                                       var10 = com.nnpg.aliceclient.access.b.T.cq(var10, -783221336);
                                 }
                              }
                           }

                           var10 = -1936478242
                                 / 16
                                 / 6
                                 * -64735907
                              + (-1516351660);
                           continue label162;
                     }
                  }
               }
            case -559160874:
               if (var1 != null) {
                  var10 = -1236603638;
                  var10 = com.nnpg.aliceclient.access.b.T.cw(var10, 144903100);
               } else {
                  var10 = 754496349 - (-1257679290) + (1723630779);
               }
               break;
            case -559160873:
               if (uA.a()) {
                  var10 = ((184033973) - -646541048 ^ 92568069) / (15)
                     - 617347759;
               } else {
                  var10 = -542987086;
                  var10 = com.nnpg.aliceclient.access.b.T.cx(var10, 59337483);
               }
               break;
            case -559160872:
               if (!var0.isEmpty()) {
                  var10 = -223351792 * -365807493 + -1779185868
                     ^ 946728180
                     ^ -2114207802;
               } else {
                  var10 = 754496349;
                  var10 = com.nnpg.aliceclient.access.b.T.cv(var10, -1808233299);
               }
               break;
            case -559160871:
               GuiDraw.sketch();
            case -559160869:
            default:
               if (var0 != null) {
                  var10 = 2078055369;
                  var10 = com.nnpg.aliceclient.access.b.T.cu(var10, -1863231478);
               } else {
                  var10 = 754496349;
                  var10 = com.nnpg.aliceclient.access.b.T.ct(var10, -1525187893);
               }
               break;
            case -559160870:
               if (var2 == null) {
                  var10 = (754496349) - (-1257679290) + 1723630779;
               } else {
                  var10 = (-840384374 - -1200809107 + (191872679) ^ 87215464)
                        * (18177341)
                     - 985872677;
               }
         }
      }
   }

   public static int I(BlockState var0, BlockState var1) {
      int var2 = 1316578879;
      var2 = com.nnpg.aliceclient.access.b.T.aj(var2, 1253523275);

      while (true) {
         int var10000;
         switch (var2) {
            case 1942828147:
               var10000 = 2;
               var2 = -2088709048;
               var2 = com.nnpg.aliceclient.access.b.T.ai(var2, -1585200387);
               break;
            case 1942828148:
               if (var1.contains(SlabBlock.TYPE)) {
                  var2 = (
                           Math.max(1825608322, 1075019926)
                              ^ 595996378
                              ^ 1895569686
                        )
                        - (35162675)
                     ^ 1314860903;
               } else {
                  var2 = Math.max(908446829, 1354437324) ^ 594945727;
               }
               continue;
            case 1942828149:
            default:
               if (var0 != null) {
                  var2 = 917045798;
                  var2 = com.nnpg.aliceclient.access.b.T.aa(var2, 36260597);
               } else {
                  var2 = -1476531019;
                  var2 = com.nnpg.aliceclient.access.b.T.Z(var2, -353241883);
               }
               continue;
            case 1942828150:
               if (var0.get(SlabBlock.TYPE) == SlabType.DOUBLE) {
                  var2 = 673234360;
                  var2 = com.nnpg.aliceclient.access.b.T.ae(var2, 1481337680);
               } else {
                  var2 = -1476531019;
                  var2 = com.nnpg.aliceclient.access.b.T.ad(var2, 412786941);
               }
               continue;
            case 1942828151:
               var10000 = 1;
               var2 = Math.max(-2088709048, -1729753196) ^ 178203734;
               break;
            case 1942828152:
               if (var1 != null) {
                  var2 = 1968339048;
                  var2 = com.nnpg.aliceclient.access.b.T.ag(var2, 1782752227);
               } else {
                  var2 = 908446829;
                  var2 = com.nnpg.aliceclient.access.b.T.af(var2, -1655736580);
               }
               continue;
            case 1942828153:
               return 1;
            case 1942828154:
               if (var0.contains(SlabBlock.TYPE)) {
                  var2 = 2101284882;
                  var2 = com.nnpg.aliceclient.access.b.T.ac(var2, 1406641721);
               } else {
                  var2 = -1476531019;
                  var2 = com.nnpg.aliceclient.access.b.T.ab(var2, -412307273);
               }
               continue;
            case 1942828155:
               oX.k(6, 14);
            case 1942828156:
               if (var1.get(SlabBlock.TYPE) != SlabType.DOUBLE) {
                  var2 = (
                           ((-213114545) + (91200805)) * (1655673873)
                              - (-612079803)
                        )
                        * (-860889417)
                     + -44441314;
               } else {
                  var2 = 908446829;
                  var2 = com.nnpg.aliceclient.access.b.T.ah(var2, -781143878);
               }
               continue;
            case 1942828157:
               if (var1.isOf(var0.getBlock())) {
                  var2 = ((549945826) * -545895573 ^ 2012007077) - (564363615);
               } else {
                  var2 = Math.max(908446829, 1354437324) ^ 594945727;
               }
               continue;
         }

         switch (var2) {
            case -1837554750:
            default:
               return var10000;
            case -1837554749:
               throw null;
         }
      }
   }

   public static boolean J(BlockPos var0, BlockState var1, Function<BlockPos, BlockState> var2) {
      int var5 = 1748466890;
      var5 = com.nnpg.aliceclient.access.b.T.dD(var5, 100465594);

      while (true) {
         switch (var5) {
            case 1967536264:
               if (var1.contains(Properties.BED_PART)) {
                  var5 = ((543843850) - -1799570181 - (-922022237) ^ -1712891392)
                     + (-1961837482)
                     - 1896891436;
               } else {
                  var5 = 1437046409 + 793615444 ^ -239924649;
               }
               break;
            case 1967536265:
               if (var1.contains(Properties.DOUBLE_BLOCK_HALF)) {
                  var5 = Math.max(Math.max(-1648577167, 1747630018), 1309468651)
                     + (1006340167)
                     - (786433910);
               } else {
                  var5 = -1535217062;
                  var5 = com.nnpg.aliceclient.access.b.T.dn(var5, -1798895626);
               }
               break;
            case 1967536266:
               return (boolean)(0);
            case 1967536267:
               GuiDraw.fadeJava(2, Float.intBitsToFloat(-1082130432));
               i();
               var5 = (866365703) * -470390047 + (1154852162);
               break;
            case 1967536268:
               Direction var6 = (Direction)var1.get(Properties.HORIZONTAL_FACING);
               BlockState var7 = (BlockState)var2.apply(var0.offset(var6.getOpposite()));
               if (var7 != null) {
                  var5 = (-731357523 - (-1248306740) ^ -1974184757) / 8
                     - (881865368);
               } else {
                  var5 = 1875095838 - 1777711742 ^ -1144151604;
               }

               while (true) {
                  int var33;
                  switch (var5) {
                     case -1107273879:
                        var33 = 1;
                        var5 = -1843570480;
                        var5 = com.nnpg.aliceclient.access.b.T.dC(var5, -294608478);
                        break;
                     case -1107273878:
                        if (var7.get(Properties.HORIZONTAL_FACING) == var6) {
                           var5 = -1146007070;
                           var5 = com.nnpg.aliceclient.access.b.T.dB(var5, 620071243);
                        } else {
                           var5 = 1875095838;
                           var5 = com.nnpg.aliceclient.access.b.T.dA(var5, -370508422);
                        }
                        continue;
                     case -1107273877:
                        if (var7.get(Properties.BED_PART) == BedPart.FOOT) {
                           var5 = (
                                 Math.max(1127280551, -395145042) / 2
                                    ^ -1853562704
                              )
                              - (-233029639);
                        } else {
                           var5 = (1875095838) - 1777711742 ^ -1144151604;
                        }
                        continue;
                     case -1107273876:
                        var33 = 0;
                        var5 = (-1843570480 * (-667044195) * 1233348075 + 2076739805)
                              * -1978072885
                           ^ 856608260;
                        break;
                     case -1107273875:
                        SendMovementPacketsEvent.Pre.get();
                        return (boolean)((int)-1804357430L ^ true);
                     case -1107273874:
                     default:
                        if (var7.isOf(var1.getBlock())) {
                           var5 = -2032679444
                                 * -1497956853
                                 / 13
                              - (-550638319)
                              - 1533281179;
                        } else {
                           var5 = 1875095838 - (1777711742) ^ -1144151604;
                        }
                        continue;
                  }

                  switch (var5) {
                     case -241088950:
                        dM.g(
                           0,
                           2,
                           Long.parseUnsignedLong("44l13hob3dsbj", 32) ^ -4779484197711966583L,
                           (boolean)((int)-796964949L ^ true),
                           Long.parseUnsignedLong("8iu6fbefqui04", 32) ^ -8540848700880107516L,
                           31,
                           13
                        );
                        kM.k();
                        return (boolean)(0);
                     case -241088949:
                     default:
                        return (boolean)var33;
                  }
               }
            case 1967536269:
               return (boolean)((int)-174782550L ^ true);
            case 1967536270:
               return (boolean)((int)-203252561L ^ true);
            case 1967536271:
               if (var2 == null) {
                  var5 = 581455960 * 1997655805 ^ -1685057939;
               } else {
                  var5 = 1555125745;
                  var5 = com.nnpg.aliceclient.access.b.T.dm(var5, -1645887625);
               }
               break;
            case 1967536272:
            default:
               if (var0 != null) {
                  var5 = 718582735;
                  var5 = com.nnpg.aliceclient.access.b.T.dl(var5, 504783881);
               } else {
                  var5 = 581455960 * 1997655805 ^ -1685057939;
               }
               break;
            case 1967536273:
               if (var1.get(Properties.BED_PART) != BedPart.HEAD) {
                  var5 = -554844241;
                  var5 = com.nnpg.aliceclient.access.b.T.dz(var5, 1467124322);
               } else {
                  var5 = (
                        1531661818 * (374115299) ^ -1077857008
                     )
                     + (-1668989557)
                     + 304816963;
               }
               break;
            case 1967536274:
               Block var3 = var1.getBlock();
               if (!(var3 instanceof PitcherCropBlock)) {
                  var5 = 2030163916;
                  var5 = com.nnpg.aliceclient.access.b.T.dq(var5, -1075696118);
               } else {
                  var5 = 1184209637;
                  var5 = com.nnpg.aliceclient.access.b.T.dp(var5, 12357139);
               }

               while (true) {
                  switch (var5) {
                     case 534754447:
                        return (boolean)(0);
                     case 534754449:
                     default:
                        if (var3 instanceof TallSeagrassBlock) {
                           var5 = 1184209637;
                           var5 = com.nnpg.aliceclient.access.b.T.ds(var5, 1010082066);
                        } else {
                           var5 = 1893380924;
                           var5 = com.nnpg.aliceclient.access.b.T.dr(var5, 355379127);
                        }
                        break;
                     case 534754450:
                        oY.i(-1, (boolean)(1));
                     case 534754448:
                        BlockState var4 = (BlockState)var2.apply(var0.down());
                        if (var4 != null) {
                           var5 = -146646685;
                           var5 = com.nnpg.aliceclient.access.b.T.dt(var5, -68676653);
                        } else {
                           var5 = (
                                 Math.max(1618597855 / (9), -185404812)
                                    ^ 1299327108
                              )
                              - 841130885;
                        }

                        int var10000;
                        label123:
                        while (true) {
                           switch (var5) {
                              case 363297124:
                              default:
                                 if (var4.isOf(var1.getBlock())) {
                                    var5 = 1031852908;
                                    var5 = com.nnpg.aliceclient.access.b.T.du(var5, -40982036);
                                 } else {
                                    var5 = (
                                          Math.max(1618597855 / (9), -185404812)
                                             ^ 1299327108
                                       )
                                       - (841130885);
                                 }
                                 break;
                              case 363297125:
                                 var10000 = 0;
                                 var5 = Math.max((-1966066343) * (-459091053), 932433582)
                                       / 12
                                    + 2100044596
                                    + -1776694741;
                                 break label123;
                              case 363297126:
                                 var10000 = 1;
                                 var5 = Math.max((-1966066343) * (-459091053), 932433582)
                                       / (12)
                                    + (2100044596)
                                    + (-1776694741);
                                 break label123;
                              case 363297127:
                                 jU.e(
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1056964608),
                                    Float.intBitsToFloat(1056964608)
                                 );
                                 AttachmentScope.closed();
                                 var5 = (1266280618 ^ 1737905792 ^ -1338893766)
                                       * -459601045
                                       / (10)
                                    + -425184879;
                                 break;
                              case 363297128:
                                 if (var4.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER) {
                                    var5 = -265892094;
                                    var5 = com.nnpg.aliceclient.access.b.T.dw(var5, 1207080439);
                                 } else {
                                    var5 = 1618597855;
                                    var5 = com.nnpg.aliceclient.access.b.T.dv(var5, 1317449336);
                                 }
                           }
                        }

                        while (true) {
                           switch (var5) {
                              case 446169717:
                                 com.nnpg.aliceclient.access.b.t.f(
                                    Float.intBitsToFloat(-1082130432),
                                    Float.intBitsToFloat(0),
                                    100.0F,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ble85v2unfpm9", 32) ^ 380842209378297545L),
                                    false,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9frscdq9uo143", 32) ^ 6339815307010114691L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5auu2vfu28jem", 32) ^ 1548045284454714838L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dotq0d6sdqqnu", 32) ^ -2051600282426709250L),
                                    (boolean)((int)-818783608L ^ true),
                                    (boolean)((int)1841371105L ^ true)
                                 );
                                 kx.r(
                                    31,
                                    -1,
                                    -8,
                                    -1,
                                    Float.intBitsToFloat(1073741824)
                                 );
                                 var5 = -1873596084;
                                 var5 = com.nnpg.aliceclient.access.b.T.dk(var5, -489906051);
                                 break;
                              case 446169718:
                              default:
                                 return (boolean)var10000;
                           }
                        }
                  }
               }
            case 1967536275:
               if (var1.get(Properties.DOUBLE_BLOCK_HALF) != DoubleBlockHalf.UPPER) {
                  var5 = (-1960612188) / 2 * -1915289105 + 1353105663;
               } else {
                  var5 = 312510608;
                  var5 = com.nnpg.aliceclient.access.b.T.do(var5, -598986447);
               }
               break;
            case 1967536276:
               if (var1 != null) {
                  var5 = Math.max(351740095, 377177571) ^ 1664974188;
               } else {
                  var5 = 581455960 * 1997655805 ^ -1685057939;
               }
               break;
            case 1967536277:
               return (boolean)((int)168254632L ^ true);
            case 1967536278:
               if (var1.contains(Properties.HORIZONTAL_FACING)) {
                  var5 = 542953034;
                  var5 = com.nnpg.aliceclient.access.b.T.dy(var5, 357654598);
               } else {
                  var5 = 1437046409;
                  var5 = com.nnpg.aliceclient.access.b.T.dx(var5, 1325857852);
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean K(gK var0, Vec3d var1, BlockPos var2, double var3, BlockPos var5, double var6) {
      int var10 = Math.max(-1870853267 ^ -1172966562, 754511095) - 1761357594;

      int var10000;
      label101:
      while (true) {
         int var8;
         int var9;
         switch (var10) {
            case -1006846512:
               switch (<unrepresentable>.a[var0.ordinal()]) {
                  case 1:
                     var10 = 1881271151;
                     var10 = com.nnpg.aliceclient.access.b.T.eU(var10, -1432528740);
                     continue;
                  case 2:
                     var10 = -986909927;
                     var10 = com.nnpg.aliceclient.access.b.T.eV(var10, -604513681);
                     continue;
                  case 3:
                     var10 = 2019718238;
                     var10 = com.nnpg.aliceclient.access.b.T.eW(var10, -1328936917);
                     continue;
                  default:
                     var10 = -1262039718;
                     var10 = com.nnpg.aliceclient.access.b.T.eX(var10, -1633947725);
                     continue;
               }
            case -1006846511:
               return uA.e(var0.ordinal(), var1.y, var2.getY(), var3, var5.getY(), var6);
            case -1006846510:
               var10000 = 1;
               var10 = 328695208;
               var10 = com.nnpg.aliceclient.access.b.T.fc(var10, 1042460985);
               break label101;
            case -1006846509:
               var10000 = 0;
               var10 = 328695208;
               var10 = com.nnpg.aliceclient.access.b.T.fi(var10, -1905057420);
               break label101;
            case -1006846508:
               throw new MatchException(null, null);
            case -1006846507:
               if (var3 < var6) {
                  var10 = -886639594;
                  var10 = com.nnpg.aliceclient.access.b.T.fb(var10, 196427640);
               } else {
                  var10 = -769205175;
                  var10 = com.nnpg.aliceclient.access.b.T.fa(var10, 1989955169);
               }
               continue;
            case -1006846506:
               if (var2.getY() >= var5.getY()) {
                  var10 = 1011505840;
                  var10 = com.nnpg.aliceclient.access.b.T.eY(var10, -172774810);
               } else {
                  var10 = (-886639594) / 16 - 951431536;
               }
               continue;
            case -1006846505:
               if (var2.getY() == var5.getY()) {
                  var10 = ((1418864253) - (-1437809173) + 1372495034) / (15)
                     + (256436358)
                     + -1258896276;
               } else {
                  var10 = -769205175;
                  var10 = com.nnpg.aliceclient.access.b.T.eZ(var10, -1998975347);
               }
               continue;
            case -1006846504:
               var10000 = 1;
               var10 = (328695208 - -1856934789 - 755257008 ^ -738871133)
                  - (-80087640);
               break label101;
            case -1006846503:
               var8 = Math.abs(var2.getY() - (int)var1.y);
               var9 = Math.abs(var5.getY() - (int)var1.y);
               if (var8 >= var9) {
                  var10 = (-594040225) - (-1213351358) + (-1909345715) ^ -1303313861;
               } else {
                  var10 = (
                        Math.max(-1412687009 - (1550218428), 112632377)
                           ^ 497678193
                     )
                     - 1367454082;
               }
               break;
            case -1006846502:
               var10000 = 0;
               var10 = 328695208;
               var10 = com.nnpg.aliceclient.access.b.T.fd(var10, 1956289683);
               break label101;
            case -1006846501:
               return GrimCombatCoordinator.sameLook(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(-1082130432)
               );
            case -1006846500:
               if (var3 < var6) {
                  var10 = (1089946753 ^ 545217875 ^ 2147218926) + -1534537316;
               } else {
                  var10 = (805882467) * -1621727693 + 928447002;
               }
               continue;
            case -1006846499:
            default:
               if (uA.a()) {
                  var10 = -914040110;
                  var10 = com.nnpg.aliceclient.access.b.T.eT(var10, -2110032716);
               } else {
                  var10 = Math.max(1072709164, 1926978452) + 1361142332;
               }
               continue;
         }

         while (true) {
            switch (var10) {
               case 21667916:
                  if (var8 == var9) {
                     var10 = (1148153113) / 12 * (633695225)
                        + -1609141600;
                  } else {
                     var10 = (1218956384 ^ 1821386872 ^ 553889992)
                        - (-1900354087)
                        - (1966001834);
                  }
                  break;
               case 21667917:
                  var10000 = 0;
                  var10 = ((328695208) - (-1856934789) - (755257008) ^ -738871133)
                     - (-80087640);
                  break label101;
               case 21667918:
                  aG.f(Long.parseUnsignedLong("2kb11cu2b070n", 32) ^ 3038840577059724311L, Long.parseUnsignedLong("80jo7tgkt3vq1", 32) ^ 9201126802799329462L);
                  return (boolean)(1);
               case 21667919:
                  if (var3 < var6) {
                     var10 = -1412687009;
                     var10 = com.nnpg.aliceclient.access.b.T.fg(var10, -939621425);
                  } else {
                     var10 = (1218956384 ^ 1821386872 ^ 553889992)
                        - -1900354087
                        - 1966001834;
                  }
                  break;
               case 21667920:
                  var10000 = 1;
                  var10 = 328695208;
                  var10 = com.nnpg.aliceclient.access.b.T.fh(var10, 1851780570);
                  break label101;
               case 21667921:
               default:
                  if (var8 == var9) {
                     var10 = -1864642867;
                     var10 = com.nnpg.aliceclient.access.b.T.fe(var10, 2118250247);
                  } else {
                     var10 = Math.max(Math.max(1847860880, 1329987823), 412686289)
                        + (-1826192964);
                  }
                  break;
               case 21667922:
                  if (var2.getY() == var5.getY()) {
                     var10 = ((1948562992) - (1228405013)) * 804168021
                        - -430431064;
                  } else {
                     var10 = (1218956384 ^ 1821386872 ^ 553889992)
                        - (-1900354087)
                        - 1966001834;
                  }
                  break;
               case 21667923:
                  if (var2.getY() >= var5.getY()) {
                     var10 = Math.max(Math.max(1847860880, 1329987823), 412686289)
                        + (-1826192964);
                  } else {
                     var10 = -1412687009;
                     var10 = com.nnpg.aliceclient.access.b.T.ff(var10, 1947873432);
                  }
            }
         }
      }

      switch (var10) {
         case -1954904779:
            sC.k();
            return FreecamBridge.blocksBreaking();
         case -1954904778:
         default:
            return (boolean)var10000;
      }
   }

   public static Map<Item, Integer> L(et var0) {
      int var5 = 450034358;
      var5 = com.nnpg.aliceclient.access.b.T.cS(var5, 275904572);

      label74:
      while (true) {
         switch (var5) {
            case -957068750:
            default:
               if (var0 != null) {
                  var5 = (1086088120 - -1076813138 ^ 250661869)
                        * 2129830451
                     - (-154366001);
               } else {
                  var5 = -545961596 / (9) / 15 + -953024590;
               }
               break;
            case -957068749:
               return Map.of();
            case -957068748:
               break label74;
            case -957068747:
               HashMap var1 = new HashMIterator var2 = var0.m().entrySet().iterator();
               var5 = 1158656427;
               var5 = com.nnpg.aliceclient.access.b.T.cQ(var5, -1424132488);

               label72:
               while (true) {
                  switch (var5) {
                     case 1594388207:
                        Entry var3 = (Entry)var2.next();
                        Item var4 = N((BlockState)var3.getKey());
                        if (var4 != null) {
                           var5 = -1175626009;
                           var5 = com.nnpg.aliceclient.access.b.T.cR(var5, 1467415589);
                        } else {
                           var5 = Math.max(
                                 (348993305 - -1471613263)
                                    * -284637945
                                    * (-386329889),
                                 1648808498
                              )
                              + (-487897761);
                        }

                        while (true) {
                           switch (var5) {
                              case 1160910736:
                                 if ((Integer)var3.getValue() > 0) {
                                    var5 = Math.max(479427987 * (1244865789), 241478025)
                                       + (996592088)
                                       + 977137260
                                       + (1373149447);
                                 } else {
                                    var5 = Math.max(
                                          ((348993305) - (-1471613263))
                                             * -284637945
                                             * -386329889,
                                          1648808498
                                       )
                                       + -487897761;
                                 }
                                 continue;
                              case 1160910737:
                                 var5 = 1158656427 * -414337261 ^ 1251082816;
                                 continue label72;
                              case 1160910738:
                                 break;
                              case 1160910739:
                                 ly.i(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7tp11jk61u1v", 32) ^ 4325462306434644031L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("606kjorfs0h0f", 32) ^ 6911499060520174607L),
                                    (boolean)(1),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6n6ajra0v7ovu", 32) ^ 6082484969688785918L)
                                 );
                                 rb.m(
                                    2,
                                    -3456,
                                    1,
                                    Float.intBitsToFloat(-1054867456),
                                    2
                                 );
                                 break;
                              case 1160910740:
                              default:
                                 if (var4 != Items.AIR) {
                                    var5 = (-271988401) + -663749426 + (2096648563);
                                 } else {
                                    var5 = Math.max(
                                          (348993305 - -1471613263)
                                             * -284637945
                                             * -386329889,
                                          1648808498
                                       )
                                       + -487897761;
                                 }
                                 continue;
                           }

                           var1.merge(var4, I((BlockState)var3.getKey(), null) * (Integer)var3.getValue(), Integer::sum);
                           var5 = Math.max(
                                 ((348993305) - (-1471613263))
                                    * -284637945
                                    * (-386329889),
                                 1648808498
                              )
                              + -487897761;
                        }
                     case 1594388208:
                        return Map.copyOf(var1);
                     case 1594388209:
                     default:
                        if (var2.hasNext()) {
                           var5 = (-1001554648) * (1597310893) - (688471321);
                        } else {
                           var5 = -2116521077 / (13) - (1496793509)
                              ^ -1038346614;
                        }
                        break;
                     case 1594388210:
                        break label74;
                  }
               }
            case -957068746:
               if (!var0.n()) {
                  var5 = -545961596;
                  var5 = com.nnpg.aliceclient.access.b.T.cP(var5, 372652513);
               } else {
                  var5 = -828624976;
                  var5 = com.nnpg.aliceclient.access.b.T.cO(var5, 1634439968);
               }
         }
      }

      iO.d(
         Double.longBitsToDouble(Long.parseUnsignedLong("55biag561r0c", 32) ^ -4799304122616452084L),
         Double.longBitsToDouble(Long.parseUnsignedLong("8fedhi7por8kt", 32) ^ -5162900257389043043L),
         1,
         (boolean)((int)101391143L ^ true),
         Double.longBitsToDouble(Long.parseUnsignedLong("m8ns8rbabq1k", 32) ^ -5416990020594177996L)
      );
      com.nnpg.aliceclient.access.b.t.g(
         Double.longBitsToDouble(Long.parseUnsignedLong("d8ofc2irm3a9", 32) ^ 5089928911630568777L),
         Double.longBitsToDouble(Long.parseUnsignedLong("79gbag211s5po", 32) ^ 5418228926874785592L),
         Double.longBitsToDouble(Long.parseUnsignedLong("afcjnri37u7ci", 32) ^ 1748091394406161810L),
         Double.longBitsToDouble(Long.parseUnsignedLong("3ovaoei3994v0", 32) ^ 8970423290289230816L),
         Double.longBitsToDouble(Long.parseUnsignedLong("6f5g7f441534a", 32) ^ 2852475630393658506L),
         (boolean)((int)-1085099782L ^ true),
         Double.longBitsToDouble(Long.parseUnsignedLong("4evg8mgej7s7d", 32) ^ 527493676032848109L),
         Double.longBitsToDouble(Long.parseUnsignedLong("1aptp5iq2srrh", 32) ^ 3069125272728924017L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dj83k9jm33cfc", 32) ^ -7351717042976607764L),
         (boolean)((int)1153484001L ^ true),
         (boolean)(1)
      );
      return ReportOnce.counts();
   }

   public static pX M(MinecraftClient var0) {
      int var11 = -1412227308;
      var11 = com.nnpg.aliceclient.access.b.T.gw(var11, -121500611);

      while (true) {
         switch (var11) {
            case -559015162:
               if (var0 != null) {
                  var11 = Math.max(767720197, 586510324) - (1326735358);
               } else {
                  var11 = (-2139684184) / 6 * (-1091970151)
                     + (1271433691)
                     + (-882424052);
               }
               break;
            case -559015161:
               if (var0.world != null) {
                  var11 = Math.max(1502863435, 297050448) ^ -428374013 ^ 1632269122;
               } else {
                  var11 = -2139684184;
                  var11 = com.nnpg.aliceclient.access.b.T.ge(var11, -2114995367);
               }
               break;
            case -559015160:
            default:
               if (ag()) {
                  var11 = -82378212;
                  var11 = com.nnpg.aliceclient.access.b.T.gd(var11, -2028585248);
               } else {
                  var11 = -2139684184 / 6 * -1091970151
                     + 1271433691
                     + (-882424052);
               }
               break;
            case -559015159:
               return new pX(
                  (boolean)(0),
                  Integer.MAX_VALUE,
                  0,
                  0,
                  Map.of(),
                  Map.of(),
                  Map.of(),
                  Map.of()
               );
            case -559015158:
               if (!R) {
                  var11 = -2139684184 / 6 * (-1091970151)
                     + (1271433691)
                     + -882424052;
               } else {
                  var11 = Math.max(1317262111 + (251490517), -937912180)
                        * -488046903
                     ^ 2007263647;
               }
               break;
            case -559015157:
               al();
               ArrayList var1 = new ArrayList(N.size());
               int var2 = Integer.MAX_VALUE;
               Iterator var3 = N.iterator();
               var11 = 711035067;
               var11 = com.nnpg.aliceclient.access.b.T.gf(var11, -1842170148);

               label164:
               while (true) {
                  record CellEntry(int y, Item item, int count, boolean complete) {
                     private final int a;
                     private final Item b;
                     private final int c;
                     private final boolean d;

                     public CellEntry(int y, Item item, int count, boolean complete) {
                        this.a = y;
                        this.b = item;
                        this.c = count;
                        this.d = complete;
                     }
                  }

                  switch (var11) {
                     case 591914129:
                        BlockPos var13 = (BlockPos)var3.next();
                        BlockState var14 = l(var13);
                        if (var14 == null) {
                           var11 = 711035067;
                           var11 = com.nnpg.aliceclient.access.b.T.gg(var11, -283927703);
                           break;
                        } else {
                           var11 = 425358128;
                           var11 = com.nnpg.aliceclient.access.b.T.gh(var11, 1494658746);

                           while (true) {
                              switch (var11) {
                                 case -493972233:
                                 default:
                                    if (var14.isAir()) {
                                       var11 = Math.max((-704080063) - 324323939, 802600754)
                                             + (-975063811)
                                          ^ 389478614;
                                    } else {
                                       var11 = Math.max(
                                             -1818058638 + -785072751 - (696798522), 1532353580
                                          )
                                          ^ 1880130276
                                          ^ -909391312;
                                    }
                                    break;
                                 case -493972232:
                                    Item var15 = N(var14);
                                    if (var15 == null) {
                                       var11 = 711035067;
                                       var11 = com.nnpg.aliceclient.access.b.T.gi(var11, -484109043);
                                       continue label164;
                                    }

                                    var11 = (
                                             Math.max(-88734114, -882178444)
                                                ^ -1507728661
                                                ^ 1430127582
                                          )
                                          - 2013782559
                                       ^ 2067128643;

                                    while (true) {
                                       switch (var11) {
                                          case -359144433:
                                          default:
                                             if (var15 == Items.AIR) {
                                                var11 = 359859676;
                                                var11 = com.nnpg.aliceclient.access.b.T.gk(var11, -1140624650);
                                             } else {
                                                var11 = -537232254;
                                                var11 = com.nnpg.aliceclient.access.b.T.gj(var11, 1162806878);
                                             }
                                             break;
                                          case -359144432:
                                             br.q(11);
                                          case -359144434:
                                             var11 = 711035067;
                                             var11 = com.nnpg.aliceclient.access.b.T.gl(var11, -326121816);
                                             continue label164;
                                          case -359144431:
                                             BlockState var16 = var0.world.getBlockState(var13);
                                             if (nY.i(var14, var0.world, var13) == SchematicWork.COMPLETE) {
                                                var11 = (85072609) + -715462314 ^ -1330556163;
                                             } else {
                                                var11 = 616225310;
                                                var11 = com.nnpg.aliceclient.access.b.T.gm(var11, -672418647);
                                             }

                                             int var10000;
                                             switch (var11) {
                                                case 1792825032:
                                                   vi.d(5);
                                                case 1792825033:
                                                   var10000 = 0;
                                                   var11 = -1119189664 / (16) ^ -1013994368;
                                                   break;
                                                case 1792825034:
                                                default:
                                                   var10000 = 1;
                                                   var11 = -1119189664;
                                                   var11 = com.nnpg.aliceclient.access.b.T.gn(var11, -518350740);
                                             }

                                             while (true) {
                                                switch (var11) {
                                                   case 945489110:
                                                   default:
                                                      int var17 = var10000;
                                                      int var18 = I(var14, var16);
                                                      var1.add(new CellEntry(var13.getY(), var15, var18, (boolean)var17));
                                                      if (var17 == 0) {
                                                         var11 = 136671200;
                                                         var11 = com.nnpg.aliceclient.access.b.T.go(var11, 1584387330);
                                                      } else {
                                                         var11 = (
                                                                  (1411896238)
                                                                     + (-338036159)
                                                                     + 1431547122
                                                               )
                                                               / (10)
                                                            + (64508208);
                                                      }

                                                      while (true) {
                                                         switch (var11) {
                                                            case -114447802:
                                                            default:
                                                               if (var13.getY() < var2) {
                                                                  var11 = 1910473253
                                                                     - -804366548
                                                                     - (1720249091)
                                                                     - (-553251793)
                                                                     - 1662290303;
                                                               } else {
                                                                  var11 = (
                                                                           1411896238
                                                                              + (-338036159)
                                                                              + (1431547122)
                                                                        )
                                                                        / (10)
                                                                     + 64508208;
                                                               }
                                                               break;
                                                            case -114447801:
                                                               var11 = 2008859305
                                                                  - (482699519)
                                                                  + -1663391625
                                                                  + (729145970);
                                                               continue label164;
                                                            case -114447800:
                                                               var2 = var13.getY();
                                                               var11 = 1411896238;
                                                               var11 = com.nnpg.aliceclient.access.b.T.gp(var11, -1399439084);
                                                               break;
                                                            case -114447799:
                                                               throw null;
                                                         }
                                                      }
                                                   case 945489111:
                                                      oX.A(-1, 16);
                                                      var11 = 1257663302;
                                                      var11 = com.nnpg.aliceclient.access.b.T.gc(var11, 1019772536);
                                                }
                                             }
                                       }
                                    }
                                 case -493972231:
                                    var11 = 2008859305
                                       - (482699519)
                                       + (-1663391625)
                                       + (729145970);
                                    continue label164;
                                 case -493972230:
                                    throw null;
                              }
                           }
                        }
                     case 591914131:
                     default:
                        if (var3.hasNext()) {
                           var11 = 1418759625
                                 * -81141605
                                 * -212657601
                                 / (14)
                                 / (16)
                              + 583248564;
                        } else {
                           var11 = (1545935249) + 1146121669 ^ -2093849660;
                        }
                        break;
                     case 591914132:
                        af.h();
                     case 591914130:
                        HashMap var12 = new HashMHashMap var4 = new HashMHashMap var5 = new HashMHashMap var6 = new HashMint var7 = 0;
                        int var8 = 0;
                        Iterator var9 = var1.iterator();
                        var11 = -587056576;
                        var11 = com.nnpg.aliceclient.access.b.T.gq(var11, -1353448430);

                        label132:
                        while (true) {
                           CellEntry var10;
                           switch (var11) {
                              case 418868933:
                              default:
                                 if (var9.hasNext()) {
                                    var11 = 1399864220;
                                    var11 = com.nnpg.aliceclient.access.b.T.gr(var11, 421831398);
                                 } else {
                                    var11 = Math.max(413619637, -82382858) + 5249297;
                                 }
                                 continue;
                              case 418868934:
                                 return new pX(
                                    (boolean)((int)596886642L ^ true),
                                    var2,
                                    var7,
                                    var8,
                                    Map.copyOf(var12),
                                    Map.copyOf(var4),
                                    Map.copyOf(var5),
                                    Map.copyOf(var6)
                                 );
                              case 418868935:
                                 var10 = (CellEntry)var9.next();
                                 var8 += var10.c();
                                 if (var10.d()) {
                                    var11 = ((-111863076) - (-736840760) ^ -1285847058)
                                          * -1901147819
                                       - (1059026440);
                                 } else {
                                    var11 = Math.max(2043892175, -511877645)
                                          / (9)
                                          * (-91357445)
                                          * (1254680731)
                                       ^ -47935279;
                                 }
                                 break;
                              case 418868936:
                                 ct.z(
                                    8,
                                    0,
                                    1,
                                    14,
                                    0,
                                    -4,
                                    1,
                                    256,
                                    14
                                 );
                                 return null;
                           }

                           while (true) {
                              switch (var11) {
                                 case 296912634:
                                 default:
                                    var5.merge(var10.b(), var10.c(), Integer::sum);
                                    if (var10.a() == var2) {
                                       var11 = -813066125;
                                       var11 = com.nnpg.aliceclient.access.b.T.gt(var11, -291220609);
                                    } else {
                                       var11 = 859074400;
                                       var11 = com.nnpg.aliceclient.access.b.T.gs(var11, -45138821);
                                    }
                                    break;
                                 case 296912635:
                                    var7 += var10.c();
                                    var12.merge(var10.b(), var10.c(), Integer::sum);
                                    if (var10.a() == var2) {
                                       var11 = 1348168110;
                                       var11 = com.nnpg.aliceclient.access.b.T.gu(var11, -796196179);
                                    } else {
                                       var11 = Math.max(859074400 / 2, -2114864018)
                                          + (-1713767293)
                                          + 1581142730;
                                    }
                                    break;
                                 case 296912636:
                                    var4.merge(var10.b(), var10.c(), Integer::sum);
                                    var11 = Math.max((859074400) / 2, -2114864018)
                                       + -1713767293
                                       + 1581142730;
                                    break;
                                 case 296912637:
                                    var11 = -587056576;
                                    var11 = com.nnpg.aliceclient.access.b.T.gv(var11, 565608387);
                                    continue label132;
                                 case 296912638:
                                    SlotUtils.isHotbar(4);
                                    return null;
                                 case 296912639:
                                    var6.merge(var10.b(), var10.c(), Integer::sum);
                                    var11 = Math.max((859074400) / (2), -2114864018)
                                       + -1713767293
                                       + (1581142730);
                              }
                           }
                        }
                  }
               }
            case -559015156:
               gt.q((boolean)((int)-1251508089L ^ true), (boolean)(1), (boolean)((int)-1782937175L ^ true));
               var11 = (Math.max(447022871, 946066400) ^ -1516833229) - -1449251457;
         }
      }
   }

   public static Item N(BlockState var0) {
      int var2 = (945377046 - -1256323964) * (1120550737) + 1240640505;

      while (true) {
         switch (var2) {
            case -498912728:
               if (var0.isAir()) {
                  var2 = -370818156;
                  var2 = com.nnpg.aliceclient.access.b.T.fY(var2, 640378659);
               } else {
                  var2 = 831793933;
                  var2 = com.nnpg.aliceclient.access.b.T.fX(var2, -1484514638);
               }
               break;
            case -498912727:
               Item var1 = var0.getBlock().asItem();
               if (var1 != Items.AIR) {
                  var2 = -1140337381;
                  var2 = com.nnpg.aliceclient.access.b.T.fZ(var2, -2015610512);
               } else {
                  var2 = -2049499865 - (1020959608) ^ 788747046 ^ -280425670;
               }

               switch (var2) {
                  case -2001282638:
                  default:
                     return var1;
                  case -2001282637:
                     return mY.a.getOrDefault(var0.getBlock(), Items.AIR);
                  case -2001282636:
                     throw null;
               }
            case -498912726:
               return null;
            case -498912725:
            default:
               if (var0 != null) {
                  var2 = 1134030223;
                  var2 = com.nnpg.aliceclient.access.b.T.fW(var2, -1416723730);
               } else {
                  var2 = -370818156;
                  var2 = com.nnpg.aliceclient.access.b.T.fV(var2, -1534941676);
               }
               break;
            case -498912724:
               vE.a();
               kF.n(3, 0, 11, 2);
               return null;
         }
      }
   }

   public static dr O(MinecraftClient var0, BlockPos var1, int var2, int var3, Predicate<BlockPos> var4) {
      return P(var0, var1, var2, var3, null, var4);
   }

   public static dr P(MinecraftClient var0, BlockPos var1, int var2, int var3, Predicate<BlockPos> var4, Predicate<BlockPos> var5) {
      return Q(var0, var1, var2, var3, var5, (boolean)((int)-530107687L ^ true), var4);
   }

   private static dr Q(MinecraftClient var0, BlockPos var1, int var2, int var3, Predicate<BlockPos> var4, boolean var5, Predicate<BlockPos> var6) {
      int var17 = -1979069588 ^ -658896977 ^ -1731217501;

      label252:
      while (true) {
         int var7;
         int var8;
         switch (var17) {
            case -897811620:
               if (var0.world != null) {
                  var17 = Math.max(-662437141 - 1416769426, -1095699862) * (1665689975)
                     - (-627672956)
                     - (-1100270236);
               } else {
                  var17 = Math.max(-428885959 * -958412505, 634385992)
                        / (14)
                     - (1015630452);
               }
               continue;
            case -897811619:
               al();
               var7 = Math.max(1, var2);
               var8 = 0;
               if (P != null) {
                  var17 = -482671133;
                  var17 = com.nnpg.aliceclient.access.b.T.hj(var17, 1521712532);
               } else {
                  var17 = 1892322160;
                  var17 = com.nnpg.aliceclient.access.b.T.hi(var17, 1809586642);
               }
               break;
            case -897811618:
               if (var1 == null) {
                  var17 = Math.max((-428885959) * (-958412505), 634385992)
                        / 14
                     - 1015630452;
               } else {
                  var17 = 1023418590;
                  var17 = com.nnpg.aliceclient.access.b.T.hh(var17, -1613662649);
               }
               continue;
            case -897811617:
               break label252;
            case -897811616:
            default:
               if (ag()) {
                  var17 = -78443230;
                  var17 = com.nnpg.aliceclient.access.b.T.hf(var17, -517535098);
               } else {
                  var17 = -428885959;
                  var17 = com.nnpg.aliceclient.access.b.T.he(var17, -1375393336);
               }
               continue;
            case -897811615:
               return new dr(new ArrayList<>(), Integer.MAX_VALUE, 0);
            case -897811614:
               if (var0 != null) {
                  var17 = 221868933;
                  var17 = com.nnpg.aliceclient.access.b.T.hg(var17, -1185745670);
               } else {
                  var17 = Math.max((-428885959) * -958412505, 634385992) / (14)
                     - 1015630452;
               }
               continue;
         }

         label249:
         while (true) {
            int var10000;
            switch (var17) {
               case -32580516:
                  var10000 = 1;
                  var17 = 1357641134;
                  var17 = com.nnpg.aliceclient.access.b.T.hk(var17, -1692398707);
                  break;
               case -32580515:
                  int[] var9 = O.peekFirst();
                  if (var9 != null) {
                     var17 = -1734661321;
                     var17 = com.nnpg.aliceclient.access.b.T.hq(var17, 341813448);
                  } else {
                     var17 = Math.max(-666298741 + -1452143129, -1940427814)
                           * 1645122103
                        ^ -1704801339;
                  }

                  while (true) {
                     switch (var17) {
                        case -967527407:
                           mB var10 = new mB(var1, Math.max(1, var3));
                           int var11 = Integer.MAX_VALUE;
                           int var12 = 0;
                           Iterator var13 = N.iterator();
                           var17 = (-1669913312) + (1496094947) ^ 1869471370;

                           label225:
                           while (true) {
                              BlockPos var14;
                              switch (var17) {
                                 case -1697750903:
                                 default:
                                    if (var13.hasNext()) {
                                       var17 = Math.max(-1428275091, 1243486248) + (1353730146);
                                    } else {
                                       var17 = (-1510810711) * 1485975681
                                          + -831347242
                                          - (-1164532364);
                                    }
                                    continue;
                                 case -1697750901:
                                    return new dr(var10.b(), var11, var12);
                                 case -1697750900:
                                    mj.d(Long.parseUnsignedLong("bpt52cie7rl9c", 32) ^ 4831057947255778012L);
                                 case -1697750902:
                                    var14 = (BlockPos)var13.next();
                                    if (var4 != null) {
                                       var17 = Math.max(-1309145778 ^ -398892780, 395748684)
                                          + 1354764632;
                                    } else {
                                       var17 = Math.max(-508614348 ^ 322110716, 922652770)
                                          - 720686131
                                          - 1636322942;
                                    }
                              }

                              label205:
                              while (true) {
                                 switch (var17) {
                                    case -1434356303:
                                       var10000 = 0;
                                       var17 = ((-139018395) - (1478344892)) * (1625730685)
                                          + (67127507)
                                          + 315055483
                                          - -138811990;
                                       break label205;
                                    case -1434356302:
                                    default:
                                       if (var4.test(var14)) {
                                          var17 = -1339693039 * 624337325 ^ -475532850;
                                       } else {
                                          var17 = Math.max(-508614348 ^ 322110716, 922652770)
                                             - 720686131
                                             - 1636322942;
                                       }
                                       break;
                                    case -1434356301:
                                       var10000 = 1;
                                       var17 = (-139018395 - 1478344892) * (1625730685)
                                          + 67127507
                                          + 315055483
                                          - (-138811990);
                                       break label205;
                                    case -1434356300:
                                       throw null;
                                 }
                              }

                              switch (var17) {
                                 case 900658984:
                                    my.E(
                                       2,
                                       Long.parseUnsignedLong("4rmrohu5ur4a5", 32) ^ 5610210318743343431L,
                                       Long.parseUnsignedLong("ar0kk34rt00ev", 32) ^ -5944025722144161314L,
                                       Long.parseUnsignedLong("76rvh9348h7gj", 32) ^ 8318132331680931345L,
                                       Long.parseUnsignedLong("4omk614db1uf1", 32) ^ 5501857268447115744L,
                                       (boolean)(1)
                                    );
                                    return null;
                                 case 900658985:
                              }

                              int var15 = var10000;
                              if (!var5) {
                                 var17 = (-1654032763)
                                    - (221399147)
                                    + (-908908463)
                                    - 400779594;
                              } else {
                                 var17 = ((1163286285) * -796881903 ^ 1811464227)
                                    - 1090991841;
                              }

                              label221:
                              while (true) {
                                 SchematicWork var16;
                                 switch (var17) {
                                    case 1109847320:
                                       var11 = var14.getY();
                                       var17 = -1228889864
                                          - -1164967654
                                          + (-985137692)
                                          - -84305925
                                          + (2074601300);
                                       continue;
                                    case 1109847321:
                                       var10.a(var14);
                                       var17 = -1669913312;
                                       var17 = com.nnpg.aliceclient.access.b.T.hJ(var17, -1399067278);
                                       continue label225;
                                    case 1109847322:
                                       var16 = nY.i(l(var14), var0.world, var14);
                                       if (var5) {
                                          var17 = -2104159174;
                                          var17 = com.nnpg.aliceclient.access.b.T.hy(var17, -1094484234);
                                       } else {
                                          var17 = Math.max(
                                                (1755051947) / 10 ^ -2134577482,
                                                -933400180
                                             )
                                             - (-771199263);
                                       }
                                       break;
                                    case 1109847324:
                                       as.I((boolean)(0), true, 0, 1000);
                                    case 1109847323:
                                       if (var15 != 0) {
                                          var17 = 729433545;
                                          var17 = com.nnpg.aliceclient.access.b.T.hE(var17, 1747570858);
                                       } else {
                                          var17 = Math.max(
                                                445543121
                                                   / 11
                                                   / 4
                                                   / (2),
                                                1669428449
                                             )
                                             ^ 564632005;
                                       }
                                       continue;
                                    case 1109847325:
                                       if (var15 == 0) {
                                          var17 = -900605500;
                                          var17 = com.nnpg.aliceclient.access.b.T.hx(var17, 812173827);
                                       } else {
                                          var17 = -151440557;
                                          var17 = com.nnpg.aliceclient.access.b.T.hw(var17, -878391792);
                                       }
                                       continue;
                                    case 1109847326:
                                       if (var6.test(var14)) {
                                          var17 = 31596779;
                                          var17 = com.nnpg.aliceclient.access.b.T.hH(var17, 1064175970);
                                       } else {
                                          var17 = 1086732663 * (612775783) * -1034570399 + 55718872;
                                       }
                                       continue;
                                    case 1109847327:
                                       var12++;
                                       if (var14.getY() < var11) {
                                          var17 = -461097902;
                                          var17 = com.nnpg.aliceclient.access.b.T.hD(var17, -1986476176);
                                       } else {
                                          var17 = -125751654;
                                          var17 = com.nnpg.aliceclient.access.b.T.hC(var17, 322617510);
                                       }
                                       continue;
                                    case 1109847328:
                                       var17 = -1669913312;
                                       var17 = com.nnpg.aliceclient.access.b.T.hI(var17, -989878708);
                                       continue label225;
                                    case 1109847329:
                                    default:
                                       if (var15 != 0) {
                                          var17 = 44256279;
                                          var17 = com.nnpg.aliceclient.access.b.T.hu(var17, 1075198592);
                                       } else {
                                          var17 = 1163286285;
                                          var17 = com.nnpg.aliceclient.access.b.T.ht(var17, -242560084);
                                       }
                                       continue;
                                    case 1109847330:
                                       var17 = -1669913312;
                                       var17 = com.nnpg.aliceclient.access.b.T.hv(var17, 1768619875);
                                       continue label225;
                                    case 1109847331:
                                       var17 = (-1669913312) + 1496094947 ^ 1869471370;
                                       continue label225;
                                    case 1109847332:
                                       if (var6 != null) {
                                          var17 = 1708503414;
                                          var17 = com.nnpg.aliceclient.access.b.T.hG(var17, -1092968180);
                                       } else {
                                          var17 = 1086732663;
                                          var17 = com.nnpg.aliceclient.access.b.T.hF(var17, -1018722322);
                                       }
                                       continue;
                                 }

                                 while (true) {
                                    switch (var17) {
                                       case -162200917:
                                          if (var16 == SchematicWork.PLACE) {
                                             var17 = -151440557;
                                             var17 = com.nnpg.aliceclient.access.b.T.hA(var17, 60601464);
                                             continue label221;
                                          }

                                          var17 = Math.max(849517503, 1960685264)
                                             + (-846083619)
                                             - 1276802559;
                                          break;
                                       case -162200916:
                                          var17 = -1669913312;
                                          var17 = com.nnpg.aliceclient.access.b.T.hz(var17, 1356928958);
                                          continue label225;
                                       case -162200915:
                                       default:
                                          if (var16 != SchematicWork.COMPLETE) {
                                             var17 = Math.max(-151440557, -1943820256) + (1261287884);
                                             continue label221;
                                          }

                                          var17 = Math.max(581464615, -357657753) / 14
                                             - (203734102);
                                          break;
                                       case -162200914:
                                          var17 = -1669913312;
                                          var17 = com.nnpg.aliceclient.access.b.T.hB(var17, 1147231711);
                                          continue label225;
                                       case -162200913:
                                          qN.i(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7k3ebvpv7bjdt", 32) ^ 4183223922800840125L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("aj6fbohj8q6gt", 32) ^ 1619584769783044637L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2jcs67nsgl7pq", 32) ^ 1604273493003378490L)
                                          );
                                          ob.a();
                                          var17 = (-775467134)
                                                / (10)
                                                / (5)
                                                * (1111078431)
                                             + (1384785703);
                                    }
                                 }
                              }
                           }
                        case -967527406:
                           throw null;
                        case -967527405:
                           if (!R) {
                              var17 = Math.max(-1610525009, -366818687) * 689617235 / 6
                                    + 2112173903
                                 ^ 1334700240;
                           } else {
                              var17 = -231616680;
                              var17 = com.nnpg.aliceclient.access.b.T.hr(var17, -91879015);
                           }
                           break;
                        case -967527404:
                        default:
                           O.pollFirst();
                           V(var0, var1, var7, var9);
                           var17 = Math.max(-666298741 + -1452143129, -1940427814) * (1645122103)
                              ^ -1704801339;
                           break;
                        case -967527403:
                           if (F) {
                              var17 = (460630166 * 333788411 ^ 118685158) + 997553442;
                           } else {
                              var17 = (-231616680 * -1063545059 ^ 934041990)
                                    / (15)
                                 - 1088975402;
                           }
                           break;
                        case -967527402:
                           R = (boolean)(1);
                           var17 = (-231616680 * -1063545059 ^ 934041990)
                                 / (15)
                              - (1088975402);
                           break;
                        case -967527401:
                           if (O.isEmpty()) {
                              var17 = (-455379570 * (-466261153) + (1415697198))
                                    * 827093689
                                 + 1761273397;
                           } else {
                              var17 = -231616680;
                              var17 = com.nnpg.aliceclient.access.b.T.hs(var17, -1624625194);
                           }
                     }
                  }
               case -32580514:
                  T(var1, var7);
                  var17 = 2054027004 - 2117363942 + 30756423;
                  continue;
               case -32580513:
                  if (P != null) {
                     var17 = Math.max(1070884618, -50912230) / 2
                        ^ -505090076;
                  } else {
                     var17 = ((-2076634317) + 1265032238) * (229870831)
                        + (1661097167);
                  }
                  continue;
               case -32580512:
                  if (!S) {
                     var17 = 64081513 / (6) - 43260765;
                  } else {
                     var17 = -2076634317;
                     var17 = com.nnpg.aliceclient.access.b.T.hl(var17, -2132038787);
                  }
                  continue;
               case -32580511:
                  if (var8 == 0) {
                     var17 = 779442504;
                     var17 = com.nnpg.aliceclient.access.b.T.hn(var17, 545393157);
                  } else {
                     var17 = -2076634317;
                     var17 = com.nnpg.aliceclient.access.b.T.hm(var17, 520492321);
                  }
                  continue;
               case -32580510:
                  if (var7 != Q) {
                     var17 = -2076634317;
                     var17 = com.nnpg.aliceclient.access.b.T.hp(var17, -284926165);
                  } else {
                     var17 = 2054027004;
                     var17 = com.nnpg.aliceclient.access.b.T.ho(var17, 1881907588);
                  }
                  continue;
               case -32580509:
                  var10000 = 0;
                  var17 = Math.max(
                        (Math.max(1357641134, -358433651) ^ -794927367)
                           * (1689977435),
                        1040486395
                     )
                     ^ 1204783300;
                  break;
               case -32580508:
               default:
                  if (Math.abs(var1.getX() - P.getX()) + Math.abs(var1.getY() - P.getY()) + Math.abs(var1.getZ() - P.getZ()) > 16
                     )
                   {
                     var17 = ((1301638385) - -288973289) * 1711791923
                        - (666640294)
                        - (1737367404);
                  } else {
                     var17 = (1957279774 / (9) - -510324587)
                           / 12
                        ^ -547268685
                        ^ 586349001;
                  }
                  continue;
               case -32580507:
                  break label252;
            }

            while (true) {
               switch (var17) {
                  case 2043348799:
                  default:
                     var8 = var10000;
                     var17 = ((1892322160) + (1323692463))
                           / (3)
                           / 10
                        ^ 64351039;
                     continue label249;
                  case 2043348800:
                     as.B(256, Float.intBitsToFloat(1073741824));
                     var17 = Math.max(
                              -1977131290 - 1909933163 ^ 528839251, -1172733366
                           )
                           * 1564504025
                        ^ -1367066028;
               }
            }
         }
      }

      vK.c(Double.longBitsToDouble(Long.parseUnsignedLong("2nrbih7bbhegi", 32) ^ 3165312049449843218L));
      pq.r(2);
      return null;
   }

   public static boolean R() {
      int var0 = 379158848;
      var0 = com.nnpg.aliceclient.access.b.T.iy(var0, -14591994);

      while (true) {
         int var10000;
         switch (var0) {
            case -1355304151:
            default:
               if (R) {
                  var0 = 1565475040;
                  var0 = com.nnpg.aliceclient.access.b.T.iw(var0, -1575401074);
               } else {
                  var0 = (1100145125) / 13 ^ -1438843041;
               }
               continue;
            case -1355304150:
               if (F) {
                  var0 = 1286609505 * -358338867
                        - (-1821315385)
                        + (2017813289)
                        + 108671408
                     ^ 637698195;
               } else {
                  var0 = (1100145125) / 13 ^ -1438843041;
               }
               continue;
            case -1355304149:
               var10000 = 0;
               var0 = -1029841413;
               var0 = com.nnpg.aliceclient.access.b.T.ix(var0, -1199476129);
               break;
            case -1355304148:
               var10000 = 1;
               var0 = ((-1029841413) + (843953473)) * (1058925345) ^ -1752807789;
               break;
            case -1355304147:
               throw null;
         }

         switch (var0) {
            case -741062609:
            default:
               return (boolean)var10000;
            case -741062608:
               return (boolean)((int)-646292816L ^ true);
         }
      }
   }

   public static int S() {
      return N.size();
   }

   private static void T(BlockPos var0, int var1) {
      int var16 = 554835011;
      var16 = com.nnpg.aliceclient.access.b.T.bI(var16, -893014873);
      switch (var16) {
         case -313224660:
         default:
            N.clear();
            O.clear();
            P = var0.toImmutable();
            Q = var1;
            R = (boolean)(0);
            S = (boolean)(0);
            int var2 = var0.getX() - var1;
            int var3 = var0.getY() - var1;
            int var4 = var0.getZ() - var1;
            int var5 = var0.getX() + var1;
            int var6 = var0.getY() + var1;
            int var7 = var0.getZ() + var1;
            int[] var8 = Z(var2, var3, var4, var5, var6, var7);
            var2 = var8[0];
            var3 = var8[1];
            var4 = var8[2];
            var5 = var8[3];
            var6 = var8[4];
            var7 = var8[5];
            int var9 = var0.getX();
            int var10 = var0.getY();
            int var11 = var0.getZ();
            ArrayList var12 = new ArrayList();
            int var13 = var2;
            var16 = (-294117331 ^ -113627096 ^ -1199605478) / 5
               - 68773757
               + 1400125367;

            label49:
            while (true) {
               switch (var16) {
                  case 1060365631:
                     var12.sort((var3x, var4x) -> Double.compare(U(var3x, var9, var10, var11), U(var4x, var9, var10, var11)));
                     O.addAll(var12);
                     return;
                  case 1060365632:
                     int var14 = var3;
                     var16 = 418293417;
                     var16 = com.nnpg.aliceclient.access.b.T.bE(var16, 1245881863);

                     label47:
                     while (true) {
                        int var15;
                        switch (var16) {
                           case -1222411443:
                           default:
                              if (var14 <= var6) {
                                 var16 = -971246631 ^ -248146450 ^ -2146624153;
                              } else {
                                 var16 = Math.max(-1414061784, -558159719)
                                       / (10)
                                       * 1874756757
                                    ^ 1981841391;
                              }
                              continue;
                           case -1222411442:
                              var13 += 8;
                              var16 = (-294117331 ^ -113627096 ^ -1199605478)
                                    / 5
                                 - (68773757)
                                 + (1400125367);
                              continue label49;
                           case -1222411441:
                              uL.a();
                           case -1222411440:
                              var15 = var4;
                              var16 = 58415059;
                              var16 = com.nnpg.aliceclient.access.b.T.bF(var16, -1800669222);
                        }

                        while (true) {
                           switch (var16) {
                              case 829490955:
                                 throw null;
                              case 829490956:
                              default:
                                 if (var15 <= var7) {
                                    var16 = (62583838 + (-1751332022) ^ -882784239)
                                          * (1857192481)
                                          * (896022595)
                                       - (-1119411970);
                                 } else {
                                    var16 = 1539029380;
                                    var16 = com.nnpg.aliceclient.access.b.T.bG(var16, -1017698546);
                                 }
                                 break;
                              case 829490957:
                                 int[] var10001 = new int[6];
                                 var10001[0] = var13;
                                 var10001[1] = var14;
                                 var10001[2] = var15;
                                 var10001[3] = Math.min(var13 + (8) - (1), var5);
                                 var10001[4] = Math.min(
                                    var14 + (8) - 1, var6
                                 );
                                 var10001[5] = Math.min(
                                    var15 + (8) - (1), var7
                                 );
                                 var12.add(var10001);
                                 var15 += 8;
                                 var16 = 58415059;
                                 var16 = com.nnpg.aliceclient.access.b.T.bH(var16, 768805160);
                                 break;
                              case 829490958:
                                 var14 += 8;
                                 var16 = 179613626
                                    - (-1778371794)
                                    + 1114570433;
                                 continue label47;
                           }
                        }
                     }
                  case 1060365633:
                  default:
                     if (var13 <= var5) {
                        var16 = (-1951936165) + (1928867960) + 1083433837;
                     } else {
                        var16 = Math.max(-199955392, 1148169819) + (-87804188);
                     }
                     break;
                  case 1060365634:
                     bR.a();
                     var16 = 520043703;
                     var16 = com.nnpg.aliceclient.access.b.T.bD(var16, -974451044);
               }
            }
         case -313224659:
            iD.k(
               (boolean)((int)-1295459613L ^ true),
               16,
               -1,
               7,
               0,
               5,
               10,
               1,
               3,
               1000,
               -1
            );
      }
   }

   private static double U(int[] var0, int var1, int var2, int var3) {
      int var7 = 1336830512;
      var7 = com.nnpg.aliceclient.access.b.T.im(var7, -1861864973);

      while (true) {
         switch (var7) {
            case 1809819203:
               rb.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3e23d4u61hi86", 32) ^ -8576985473705522938L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ea9mpoc382kbo", 32) ^ -6521254303758200456L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("86bsvmomcv9lf", 32) ^ -8993794326050920785L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9essm37sbisdd", 32) ^ -6304030015097310803L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5lkb2p44u79f6", 32) ^ 1944256279734363622L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7o9vkbhh6qf18", 32) ^ 8946387862420274216L),
                  2
               );
               Keybind.fromKey(2);
               return bp.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9mu83kljlat8k", 32) ^ 2632639466112906516L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8kjsmimka2m55", 32) ^ -3864204385737156443L)
               );
            case 1809819204:
            default:
               if (uA.a()) {
                  var7 = 1717263905 * -1494221883 * (204886515) / (16)
                     - (-1850909976);
               } else {
                  var7 = 804897780;
                  var7 = com.nnpg.aliceclient.access.b.T.il(var7, -1904893834);
               }
               break;
            case 1809819205:
               int var4 = Math.max(
                  var0[0] - var1, Math.max(0, var1 - var0[3])
               );
               int var5 = Math.max(
                  var0[1] - var2, Math.max(0, var2 - var0[4])
               );
               int var6 = Math.max(
                  var0[2] - var3, Math.max(0, var3 - var0[5])
               );
               return (double)var4 * var4 + var5 * var5 + var6 * var6;
            case 1809819206:
               return uA.h(var0, var1, var2, var3);
         }
      }
   }

   private static void V(MinecraftClient var0, BlockPos var1, int var2, int[] var3) {
      label96: {
         int var23 = (324658761 ^ 1585717247 ^ 1867874884 ^ -2117748580 ^ 1125033332)
            - -868581154;
         long var4;
         double var6;
         double var8;
         double var10;
         int var12;
         switch (var23) {
            case 336127291:
               break label96;
            case 336127292:
            default:
               var4 = (long)(var2 + 2) * (var2 + 2);
               var6 = var1.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("b38ovqcckpad6", 32) ^ -8195671905361155674L);
               var8 = var1.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("db2kfsmme5qlc", 32) ^ -1552787080040760512L);
               var10 = var1.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("164iv5bppiuh2", 32) ^ 3238755720112994850L);
               var12 = var3[0];
               var23 = (
                     Math.max((548304534 + -1594285530) * -1487538123, 253090834)
                        ^ 439678861
                  )
                  - -925016330;
         }

         label95:
         while (true) {
            switch (var23) {
               case 1279511719:
                  int var13 = var3[1];
                  var23 = 517694833;
                  var23 = com.nnpg.aliceclient.access.b.T.cZ(var23, 1394824104);

                  label89:
                  while (true) {
                     int var14;
                     switch (var23) {
                        case -1634857027:
                        default:
                           if (var13 <= var3[4]) {
                              var23 = -849153185;
                              var23 = com.nnpg.aliceclient.access.b.T.db(var23, 1732544579);
                           } else {
                              var23 = 1718366136;
                              var23 = com.nnpg.aliceclient.access.b.T.da(var23, -630644205);
                           }
                           continue;
                        case -1634857026:
                           cU.a();
                           sC.D();
                           var23 = 1860061350;
                           var23 = com.nnpg.aliceclient.access.b.T.cX(var23, -1714058412);
                           continue;
                        case -1634857025:
                           var12++;
                           var23 = (
                                 Math.max(
                                       (548304534 + -1594285530) * -1487538123,
                                       253090834
                                    )
                                    ^ 439678861
                              )
                              - (-925016330);
                           continue label95;
                        case -1634857024:
                           var14 = var3[2];
                           var23 = (Math.max(2124506214, 1923429977) / 7 ^ 2081613635)
                              + (30330690);
                     }

                     label87:
                     while (true) {
                        switch (var23) {
                           case 1876211796:
                              break label95;
                           case 1876211797:
                              double var15 = var12 + Double.longBitsToDouble(Long.parseUnsignedLong("69u8h9vef9bvp", 32) ^ 6564296966576320505L) - var6;
                              double var17 = var13 + Double.longBitsToDouble(Long.parseUnsignedLong("2kcm7iqr2uf2f", 32) ^ 1572538670021295183L) - var8;
                              double var19 = var14 + Double.longBitsToDouble(Long.parseUnsignedLong("51nddsmmq0c35", 32) ^ 8015754113761423461L) - var10;
                              if (var15 * var15 + var17 * var17 + var19 * var19 > var4) {
                                 var23 = 1285128222;
                                 var23 = com.nnpg.aliceclient.access.b.T.de(var23, 890892436);
                              } else {
                                 var23 = -2079777714;
                                 var23 = com.nnpg.aliceclient.access.b.T.dd(var23, -933828045);
                              }
                              break;
                           case 1876211798:
                           default:
                              if (var14 <= var3[5]) {
                                 var23 = (1870021154 - (-553387751) ^ 1366680003)
                                    - (93209725)
                                    - (-1693062755)
                                    + 1332821413;
                              } else {
                                 var23 = 889357384;
                                 var23 = com.nnpg.aliceclient.access.b.T.dc(var23, -1875307503);
                              }
                              continue;
                           case 1876211799:
                              var13++;
                              var23 = 517694833;
                              var23 = com.nnpg.aliceclient.access.b.T.dj(var23, -546106021);
                              continue label89;
                        }

                        label85:
                        while (true) {
                           switch (var23) {
                              case -931525216:
                                 BlockPos var21 = new BlockPos(var12, var13, var14);
                                 BlockState var22 = l(var21);
                                 if (var22 == null) {
                                    var23 = -1695685133;
                                    var23 = com.nnpg.aliceclient.access.b.T.dg(var23, 127717189);
                                    break;
                                 } else {
                                    var23 = -242717532;
                                    var23 = com.nnpg.aliceclient.access.b.T.dh(var23, -932787186);

                                    while (true) {
                                       switch (var23) {
                                          case -97337186:
                                             N.add(var21.toImmutable());
                                             var23 = (-1695685133) * -1133091207
                                                + (230550467)
                                                + (-306664124)
                                                + 1458631361;
                                             continue label85;
                                          case -97337185:
                                             var23 = -1695685133 * (-1133091207)
                                                + (230550467)
                                                + -306664124
                                                + (1458631361);
                                             continue label85;
                                          case -97337184:
                                             throw null;
                                          case -97337183:
                                          default:
                                             if (var22.isAir()) {
                                                var23 = 305283618;
                                                var23 = com.nnpg.aliceclient.access.b.T.di(var23, -1781658277);
                                             } else {
                                                var23 = 311786013 - -817153824
                                                   ^ -1183284829;
                                             }
                                       }
                                    }
                                 }
                              case -931525215:
                              default:
                                 var23 = -1695685133;
                                 var23 = com.nnpg.aliceclient.access.b.T.df(var23, -281789828);
                                 break;
                              case -931525214:
                                 pt.a();
                                 hQ.c();
                                 return;
                              case -931525213:
                                 var14++;
                                 var23 = (
                                       Math.max(2124506214, 1923429977) / 7
                                          ^ 2081613635
                                    )
                                    + 30330690;
                                 continue label87;
                           }
                        }
                     }
                  }
               case 1279511720:
                  return;
               case 1279511721:
               default:
                  if (var12 <= var3[3]) {
                     var23 = -1253265286 - 1762190291;
                  } else {
                     var23 = 1679215012;
                     var23 = com.nnpg.aliceclient.access.b.T.cY(var23, -1201020882);
                  }
                  break;
               case 1279511722:
                  throw null;
            }
         }
      }

      kM.m(-1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean W(BlockPos var0) {
      int var11 = Math.max(1650432170, 229361919) + -1368103511;

      while (true) {
         switch (var11) {
            case 282328656:
               if (!ac()) {
                  var11 = 337962808;
                  var11 = com.nnpg.aliceclient.access.b.T.ft(var11, 473172429);
               } else {
                  var11 = Math.max(417541622, -1659329920) - (135212964);
               }
               break;
            case 282328657:
               return (boolean)((int)-892010629L ^ true);
            case 282328659:
            default:
               if (var0 != null) {
                  var11 = 302032902 / (3) ^ 382977618;
               } else {
                  var11 = 337962808;
                  var11 = com.nnpg.aliceclient.access.b.T.fs(var11, -1023448199);
               }
               break;
            case 282328660:
               dj.e();
            case 282328658:
               ReflectiveOperationException var10000;
               label299: {
                  Object var1;
                  label288: {
                     label287: {
                        try {
                           var1 = i.invoke(null);
                           if (var1 != null) {
                              break label287;
                           }
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var33) {
                           var10000 = var33;
                           var11 = (893091332 - 1725887284 - (-96339601))
                                 / (15)
                              ^ -1919767211;
                           break label299;
                        }

                        var11 = Math.max(-1368860319, -2037149930) / 10
                           - (537688678);
                        break label288;
                     }

                     var11 = Math.max(320794664, -985513809)
                        + (1030426653)
                        - 2025796028;
                  }

                  switch (var11) {
                     case -674574711:
                        break;
                     case -674574710:
                        qM.a();
                        ua.j(Float.intBitsToFloat(0));
                        break;
                     case -674574709:
                     default:
                        try {
                           var64 = 0;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var14) {
                           var10000 = var14;
                           var11 = (893091332 - 1725887284 - (-96339601))
                                 / (15)
                              ^ -1919767211;
                           break label299;
                        }

                        var11 = (-939916290) * (-881176331) + (1729523230);
                        switch (var11) {
                           case 1000841269:
                              iu.e(Double.longBitsToDouble(Long.parseUnsignedLong("b6jsidpll21i9", 32) ^ -914351196388391351L));
                           case 1000841268:
                           default:
                              return (boolean)var64;
                        }
                  }

                  Object var2;
                  label280: {
                     label279: {
                        try {
                           var2 = j.invoke(var1);
                           if (!(var2 instanceof List)) {
                              break label279;
                           }
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var32) {
                           var10000 = var32;
                           var11 = (893091332 - 1725887284 - (-96339601))
                                 / (15)
                              ^ -1919767211;
                           break label299;
                        }

                        var11 = 127579743;
                        var11 = com.nnpg.aliceclient.access.b.T.fu(var11, 250095368);
                        break label280;
                     }

                     var11 = Math.max(1261587002 - -47008875, 1847199466)
                        ^ 1432718159;
                  }

                  label274:
                  while (true) {
                     switch (var11) {
                        case 998215077:
                           try {
                              var69 = 0;
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var12) {
                              var10000 = var12;
                              var11 = (893091332 - 1725887284 - (-96339601))
                                    / (15)
                                 ^ -1919767211;
                              break label274;
                           }

                           var11 = 1836328001;
                           var11 = com.nnpg.aliceclient.access.b.T.fv(var11, 1715908015);

                           while (true) {
                              switch (var11) {
                                 case -690101534:
                                 default:
                                    return (boolean)var69;
                                 case -690101533:
                                    ja.g(Double.longBitsToDouble(Long.parseUnsignedLong("9fm66as8v4ggr", 32) ^ -2900100082761055717L));
                                    cF.r(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6ipcrd84tft43", 32) ^ 2976768758449173635L),
                                       -1,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4ig8p450p2lvf", 32) ^ 655301376407066607L),
                                       (boolean)(0),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("99nf8u169s39c", 32) ^ 3111399036358102316L)
                                    );
                                    var11 = -380899680;
                                    var11 = com.nnpg.aliceclient.access.b.T.fp(var11, -59556745);
                              }
                           }
                        case 998215078:
                           aC.a();
                           var11 = (
                                 Math.max(Math.max(1201330322, -1651329502), 231162541)
                                       + -585940550
                                    ^ -1360122324
                              )
                              - 2041124160;
                           break;
                        case 998215079:
                        default:
                           List var3;
                           try {
                              var3 = (List)var2;
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var23) {
                              var10000 = var23;
                              var11 = (893091332 - 1725887284 - (-96339601))
                                    / (15)
                                 ^ -1919767211;
                              break label274;
                           }

                           var11 = -212009404 * 539744941 * (545879543)
                              + (1020629495);

                           while (true) {
                              switch (var11) {
                                 case -1795920285:
                                 default:
                                    ArrayList var4;
                                    Iterator var5;
                                    try {
                                       var4 = new ArrayList(var3.size());
                                       var5 = var3.iterator();
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var22) {
                                       var10000 = var22;
                                       var11 = (893091332 - 1725887284 - (-96339601))
                                             / (15)
                                          ^ -1919767211;
                                       break label274;
                                    }

                                    var11 = Math.max(-1164780268, -618433418) + (-124576715);

                                    label270:
                                    while (true) {
                                       switch (var11) {
                                          case -743010133:
                                          default:
                                             label267: {
                                                try {
                                                   if (!var5.hasNext()) {
                                                      break label267;
                                                   }
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var31) {
                                                   var10000 = var31;
                                                   var11 = (893091332 - 1725887284 - (-96339601))
                                                         / (15)
                                                      ^ -1919767211;
                                                   break label274;
                                                }

                                                var11 = 1530141869
                                                      - 566985945
                                                      - (-1071580481)
                                                   ^ -1427042887;
                                                break;
                                             }

                                             var11 = -1050802165;
                                             var11 = com.nnpg.aliceclient.access.b.T.fw(var11, 2030563112);
                                             break;
                                          case -743010132:
                                             label303: {
                                                Object var6;
                                                try {
                                                   var6 = var5.next();
                                                   if (var6 == null) {
                                                      break label303;
                                                   }
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var30) {
                                                   var10000 = var30;
                                                   var11 = (893091332 - 1725887284 - (-96339601))
                                                         / (15)
                                                      ^ -1919767211;
                                                   break label274;
                                                }

                                                var11 = 1247119176;
                                                var11 = com.nnpg.aliceclient.access.b.T.fx(var11, 619505649);

                                                while (true) {
                                                   int var66;
                                                   switch (var11) {
                                                      case -907695947:
                                                         label242: {
                                                            try {
                                                               if (q.invoke(var6) == BlockMirror.NONE) {
                                                                  break label242;
                                                               }
                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var28) {
                                                               var10000 = var28;
                                                               var11 = (
                                                                        893091332
                                                                           - 1725887284
                                                                           - (-96339601)
                                                                     )
                                                                     / (15)
                                                                  ^ -1919767211;
                                                               break label274;
                                                            }

                                                            var11 = (
                                                                     344882861
                                                                        + -1045083040
                                                                        - -1497493505
                                                                  )
                                                                  * -1263276057
                                                               ^ -1745718508;
                                                            continue;
                                                         }

                                                         var11 = -1004405370;
                                                         var11 = com.nnpg.aliceclient.access.b.T.fB(var11, 484883991);
                                                         continue;
                                                      case -907695946:
                                                         try {
                                                            var66 = 1;
                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var21) {
                                                            var10000 = var21;
                                                            var11 = (
                                                                     893091332
                                                                        - 1725887284
                                                                        - (-96339601)
                                                                  )
                                                                  / (15)
                                                               ^ -1919767211;
                                                            break label274;
                                                         }

                                                         var11 = -1821067528
                                                            - (13616822)
                                                            - -516570969;
                                                         break;
                                                      case -907695945:
                                                         var11 = Math.max(-1164780268, -618433418)
                                                            + -124576715;
                                                         continue label270;
                                                      case -907695944:
                                                         rp.e(
                                                            (boolean)((int)-345041613L ^ true),
                                                            (boolean)((int)-1008988456L ^ true),
                                                            (boolean)(0),
                                                            (boolean)((int)834037616L ^ true),
                                                            (boolean)((int)-850916386L ^ true),
                                                            (boolean)((int)420600772L ^ true)
                                                         );
                                                         var11 = -1317265084
                                                               - (-531573995)
                                                            ^ 1250093730;
                                                         continue;
                                                      case -907695943:
                                                         label236: {
                                                            try {
                                                               if (p.invoke(var6) != BlockRotation.NONE) {
                                                                  break label236;
                                                               }
                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var27) {
                                                               var10000 = var27;
                                                               var11 = (
                                                                        893091332
                                                                           - 1725887284
                                                                           - (-96339601)
                                                                     )
                                                                     / (15)
                                                                  ^ -1919767211;
                                                               break label274;
                                                            }

                                                            var11 = Math.max(
                                                                     (703859765)
                                                                        * -625574337
                                                                        / 8,
                                                                     551085622
                                                                  )
                                                                  - (225574681)
                                                               ^ -628928600;
                                                            continue;
                                                         }

                                                         var11 = (
                                                                  344882861
                                                                     + -1045083040
                                                                     - (-1497493505)
                                                               )
                                                               * (-1263276057)
                                                            ^ -1745718508;
                                                         continue;
                                                      case -907695942:
                                                      default:
                                                         label248: {
                                                            try {
                                                               if (!Boolean.TRUE.equals(k.invoke(var6))) {
                                                                  break label248;
                                                               }
                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var29) {
                                                               var10000 = var29;
                                                               var11 = (
                                                                        893091332
                                                                           - 1725887284
                                                                           - (-96339601)
                                                                     )
                                                                     / (15)
                                                                  ^ -1919767211;
                                                               break label274;
                                                            }

                                                            var11 = 1474243346;
                                                            var11 = com.nnpg.aliceclient.access.b.T.fz(var11, 897825655);
                                                            continue;
                                                         }

                                                         var11 = -1164780268;
                                                         var11 = com.nnpg.aliceclient.access.b.T.fy(var11, -50961514);
                                                         continue label270;
                                                      case -907695941:
                                                         try {
                                                            var66 = 0;
                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var20) {
                                                            var10000 = var20;
                                                            var11 = (
                                                                     893091332
                                                                        - 1725887284
                                                                        - (-96339601)
                                                                  )
                                                                  / (15)
                                                               ^ -1919767211;
                                                            break label274;
                                                         }

                                                         var11 = -1821067528
                                                            - 13616822
                                                            - -516570969;
                                                         break;
                                                      case -907695940:
                                                         label230: {
                                                            try {
                                                               if (Boolean.TRUE.equals(l.invoke(var6))) {
                                                                  break label230;
                                                               }
                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var26) {
                                                               var10000 = var26;
                                                               var11 = (
                                                                        893091332
                                                                           - 1725887284
                                                                           - (-96339601)
                                                                     )
                                                                     / (15)
                                                                  ^ -1919767211;
                                                               break label274;
                                                            }

                                                            var11 = 2039414005;
                                                            var11 = com.nnpg.aliceclient.access.b.T.fA(var11, -1030703522);
                                                            continue;
                                                         }

                                                         var11 = (
                                                                  (446095249)
                                                                        / (16)
                                                                        * -337079515
                                                                     - -1045323563
                                                               )
                                                               / (7)
                                                            + -913924172;
                                                         continue;
                                                   }

                                                   while (true) {
                                                      switch (var11) {
                                                         case -1318113381:
                                                         default:
                                                            int var7;
                                                            Object var8;
                                                            label218: {
                                                               label217: {
                                                                  try {
                                                                     var7 = var66;
                                                                     var8 = m.invoke(var6);
                                                                     if (var8 != null) {
                                                                        break label217;
                                                                     }
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var25) {
                                                                     var10000 = var25;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = ((-52846571) + 45646323)
                                                                        * (1374222839)
                                                                        * (2012769561)
                                                                     ^ 1718550166;
                                                                  break label218;
                                                               }

                                                               var11 = Math.max(
                                                                     Math.max(-1012776164, 300046663)
                                                                        - (-638741035)
                                                                        - (-882425960),
                                                                     1600959364
                                                                  )
                                                                  - (1680687981);
                                                            }

                                                            BlockPos var67;
                                                            switch (var11) {
                                                               case 140525677:
                                                                  try {
                                                                     var67 = (BlockPos)n.invoke(var8);
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var18) {
                                                                     var10000 = var18;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = 2028677949;
                                                                  var11 = com.nnpg.aliceclient.access.b.T.fD(var11, 786745467);
                                                                  break;
                                                               case 140525679:
                                                                  Y.c(
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("67lk64pqls3va", 32) ^ 7194084954506924010L),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("dgdp0eqm33u08", 32) ^ -2866786943730845688L),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("60vsosuoo7i0f", 32) ^ 2316707179211769871L),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("aq61tbbt2d0nm", 32) ^ -5973957444753784074L),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("8l37qkm67p0d", 32) ^ 311988439465845773L),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("5htnn7f9b4o2e", 32) ^ 6410582955918516302L)
                                                                  );
                                                               case 140525678:
                                                               default:
                                                                  try {
                                                                     var67 = null;
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var19) {
                                                                     var10000 = var19;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = 2028677949;
                                                                  var11 = com.nnpg.aliceclient.access.b.T.fC(var11, 214061610);
                                                            }

                                                            switch (var11) {
                                                               case -1962467700:
                                                               default:
                                                                  break;
                                                               case -1962467699:
                                                                  uw.a();
                                                            }

                                                            BlockPos var9;
                                                            label210: {
                                                               label209: {
                                                                  try {
                                                                     var9 = var67;
                                                                     if (var8 != null) {
                                                                        break label209;
                                                                     }
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var24) {
                                                                     var10000 = var24;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = -208665515
                                                                     + 852486597
                                                                     + (678773375);
                                                                  break label210;
                                                               }

                                                               var11 = Math.max(
                                                                     Math.max(-1373579134, 2054275413)
                                                                           / (14)
                                                                        - -73057777,
                                                                     134515861
                                                                  )
                                                                  + 1102802723;
                                                            }

                                                            BlockPos var68;
                                                            switch (var11) {
                                                               case 1322594456:
                                                                  tj.u(
                                                                     10,
                                                                     2,
                                                                     -6130,
                                                                     -1,
                                                                     (boolean)((int)1997242630L ^ true)
                                                                  );
                                                                  return (boolean)((int)-346284571L ^ true);
                                                               case 1322594457:
                                                               default:
                                                                  try {
                                                                     var68 = null;
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var17) {
                                                                     var10000 = var17;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = (
                                                                        (288543508)
                                                                              * -203382251
                                                                              * (1293757911)
                                                                           ^ -2019068955
                                                                     )
                                                                     + -1227952821;
                                                                  break;
                                                               case 1322594458:
                                                                  try {
                                                                     var68 = (BlockPos)o.invoke(var8);
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var16) {
                                                                     var10000 = var16;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = (
                                                                        (288543508)
                                                                              * (-203382251)
                                                                              * 1293757911
                                                                           ^ -2019068955
                                                                     )
                                                                     + (-1227952821);
                                                            }

                                                            switch (var11) {
                                                               case -2017279069:
                                                                  kF.l(
                                                                     Float.intBitsToFloat(1073741824),
                                                                     2.0F,
                                                                     -1
                                                                  );
                                                                  return (boolean)(1);
                                                               case -2017279068:
                                                               default:
                                                                  try {
                                                                     BlockPos var10 = var68;
                                                                     var4.add(new sX((boolean)var7, var9, var10));
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var15) {
                                                                     var10000 = var15;
                                                                     var11 = (
                                                                              893091332
                                                                                 - 1725887284
                                                                                 - (-96339601)
                                                                           )
                                                                           / (15)
                                                                        ^ -1919767211;
                                                                     break label274;
                                                                  }

                                                                  var11 = Math.max(-1164780268, -618433418) + -124576715;
                                                                  continue label270;
                                                            }
                                                         case -1318113380:
                                                            nQ.r(
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("bui7rti4b6tpt", 32) ^ -41381303228860611L),
                                                               4,
                                                               1,
                                                               3,
                                                               -8,
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("djvovm0ojp6jg", 32) ^ -7359128424499340688L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("fmejtsf5niutm", 32) ^ -4955510022643024970L)
                                                            );
                                                            var11 = Math.max(
                                                                  (2081859417)
                                                                        - -453379767
                                                                        - 238529193
                                                                     ^ -1565997345,
                                                                  82860369
                                                               )
                                                               - 38735971;
                                                      }
                                                   }
                                                }
                                             }

                                             var11 = Math.max(-1164780268, -618433418) + (-124576715);
                                             break;
                                          case -743010131:
                                             try {
                                                var65 = X(var0, var4);
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var13) {
                                                var10000 = var13;
                                                var11 = (893091332 - 1725887284 - (-96339601))
                                                      / (15)
                                                   ^ -1919767211;
                                                break label274;
                                             }

                                             var11 = (
                                                   Math.max(473139746, 1352318080) ^ -1232377200
                                                )
                                                - (-1223615116);
                                             switch (var11) {
                                                case 788576411:
                                                   throw null;
                                                case 788576412:
                                                default:
                                                   return var65;
                                             }
                                          case -743010130:
                                             throw null;
                                       }
                                    }
                                 case -1795920284:
                                    ua.y(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("fjkr25remfeed", 32) ^ -4169380876592367155L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cj5v0km7gealu", 32) ^ 686764469871127230L)
                                    );
                                    fg.i(
                                       (boolean)(1),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("asd4krf3vtun0", 32) ^ -7943060171100587296L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("uf4ek5dtnlhj", 32) ^ 3516342232751527475L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("fts43eso6robi", 32) ^ -76416645728444046L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("d8pg6o1tpco30", 32) ^ -1470980804512948128L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cgflbf5ad8t7h", 32) ^ 8633026073318421745L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("849b4h8nq9oj1", 32) ^ -4767794085834202527L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1gek0e4vbev3t", 32) ^ 6357535047858748541L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ae0qv18n2cu", 32) ^ 11752506959563166L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("dml2d2d1tug9q", 32) ^ -2642402336221216454L)
                                    );
                                    var11 = 1297253887;
                                    var11 = com.nnpg.aliceclient.access.b.T.fq(var11, -541288956);
                              }
                           }
                     }
                  }
               }

               while (true) {
                  switch (var11) {
                     case 1887468331:
                     default:
                        ReflectiveOperationException var34 = var10000;
                        ReportOnce.report("AutoBuild Litematica placement box", var34);
                        return (boolean)(0);
                     case 1887468332:
                        bR.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("a2pq19mfrtg6", 32) ^ 4983015329161410054L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6ead4h8guudkp", 32) ^ 2821967554706093721L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bmhhlcc2ciufv", 32) ^ -8883854515543377409L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c2lno2r9ssmrf", 32) ^ -4515148799465858193L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("10uukfmserqo1", 32) ^ 5797210781794560769L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9tvr0mpesfki3", 32) ^ -2378075741854641597L)
                        );
                        var11 = -1891174059;
                        var11 = com.nnpg.aliceclient.access.b.T.fr(var11, -1011289221);
                  }
               }
         }
      }
   }

   public static boolean X(BlockPos var0, List<sX> var1) {
      int var7 = ((-610500863) - -1056033667 ^ 988177884) * (-256009865)
         ^ 1976006663;

      while (true) {
         switch (var7) {
            case -1116282391:
               if (uA.a()) {
                  var7 = -1223063269;
                  var7 = com.nnpg.aliceclient.access.b.T.I(var7, 390763332);
               } else {
                  var7 = (137840480 ^ 622774574 ^ 466674983) / (6) - 1270001659;
               }
               break;
            case -1116282390:
               int[] var8 = new int[var1.size() * 6];
               byte[] var9 = new byte[var1.size()];
               int var4 = 0;
               var7 = Math.max(1473429572, 572187603) / 11
                  - (-1050691468);

               label132:
               while (true) {
                  sX var5;
                  switch (var7) {
                     case 1184639607:
                        return uA.g(var0.getX(), var0.getY(), var0.getZ(), var8, var9);
                     case 1184639609:
                        com.nnpg.aliceclient.access.b.G.i(0, 0);
                        uJ.i(
                           Double.longBitsToDouble(Long.parseUnsignedLong("29i8h88gpni5b", 32) ^ -7261753948428842837L),
                           (boolean)((int)-817681068L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1fl198lue8e89", 32) ^ 1717042736359815433L),
                           Float.intBitsToFloat(1065353216),
                           (boolean)((int)-2045055860L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8qatsnssg57nt", 32) ^ -3642641619108061443L)
                        );
                     case 1184639608:
                        var5 = (sX)var1.get(var4);
                        if (var5 != null) {
                           var7 = 1625903610;
                           var7 = com.nnpg.aliceclient.access.b.T.M(var7, 1630691786);
                        } else {
                           var7 = 1127579521;
                           var7 = com.nnpg.aliceclient.access.b.T.L(var7, -1581492728);
                        }
                        break;
                     case 1184639610:
                     default:
                        if (var4 < var1.size()) {
                           var7 = -574413988;
                           var7 = com.nnpg.aliceclient.access.b.T.K(var7, -369848127);
                        } else {
                           var7 = -1578697563;
                           var7 = com.nnpg.aliceclient.access.b.T.J(var7, -29399839);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var7) {
                        case 901415178:
                        default:
                           if (var5.b() != null) {
                              var7 = (902652770) - (-637284805)
                                 ^ -1770113277
                                 ^ -133356758;
                           } else {
                              var7 = 1127579521
                                    * 1770131827
                                    / (2)
                                    * -1300861837
                                 ^ 1485278678;
                           }
                           break;
                        case 901415179:
                           var4++;
                           var7 = Math.max(1473429572, 572187603) / 11
                              - (-1050691468);
                           continue label132;
                        case 901415180:
                           if (var5.a()) {
                              var7 = -885772430;
                              var7 = com.nnpg.aliceclient.access.b.T.P(var7, -341481538);
                           } else {
                              var7 = -1610785474;
                              var7 = com.nnpg.aliceclient.access.b.T.O(var7, 1308155430);
                           }

                           int var10002;
                           switch (var7) {
                              case -2004874757:
                                 return (boolean)kx.v(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("drd09vjdu1qqr", 32) ^ 7080795495758621531L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6it9r2gj2ooof", 32) ^ -2988917819964628209L),
                                    -1,
                                    1,
                                    3,
                                    1000
                                 );
                              case -2004874756:
                              default:
                                 var10002 = 1;
                                 var7 = -601286649;
                                 var7 = com.nnpg.aliceclient.access.b.T.Q(var7, -2101485447);
                                 break;
                              case -2004874755:
                                 var10002 = 0;
                                 var7 = (-601286649) / 11 - (1825261094);
                           }

                           switch (var7) {
                              case -1879923517:
                                 mC.f(Double.longBitsToDouble(Long.parseUnsignedLong("77v12d82d8uil", 32) ^ 3745906828808321621L));
                                 return ma.g(Long.parseUnsignedLong("621gvaqpnmfh", 32) ^ -218478435274316274L, 5);
                              case -1879923516:
                              default:
                                 var9[var4] = (byte)var10002;
                                 int var6 = var4 * (6);
                                 var8[var6] = var5.b().getX();
                                 var8[var6 + 1] = var5.b().getY();
                                 var8[var6 + (2)] = var5.b().getZ();
                                 var8[var6 + 3] = var5.c().getX();
                                 var8[var6 + 4] = var5.c().getY();
                                 var8[var6 + 5] = var5.c().getZ();
                                 var7 = -1207899977;
                                 var7 = com.nnpg.aliceclient.access.b.T.R(var7, 483054844);
                                 continue;
                           }
                        case 901415181:
                           var9[var4] = 1;
                           var7 = (
                                    -1207899977
                                       ^ 888558303
                                       ^ -467395132
                                       ^ -401678751
                                 )
                                 * (-507360987)
                              - -1019703658;
                           break;
                        case 901415182:
                           if (var5.c() == null) {
                              var7 = 1127579521;
                              var7 = com.nnpg.aliceclient.access.b.T.N(var7, -832599087);
                           } else {
                              var7 = Math.max(
                                    -2035260878 - (1810737867) ^ -94347864,
                                    1782331829
                                 )
                                 + (-880916649);
                           }
                           break;
                        case 901415183:
                           af.h();
                           var7 = 2100179452;
                           var7 = com.nnpg.aliceclient.access.b.T.E(var7, -1494274920);
                     }
                  }
               }
            case -1116282389:
               Iterator var2 = var1.iterator();
               var7 = Math.max(
                        Math.max(274433380 ^ 1685343067, 1324065502), -559879826
                     )
                     / 16
                  + (-673242756);

               label123:
               while (true) {
                  switch (var7) {
                     case -551412132:
                        throw null;
                     case -551412131:
                        sX var3 = (sX)var2.next();
                        if (var3.a()) {
                           var7 = Math.max(
                                    Math.max(274433380 ^ 1685343067, 1324065502),
                                    -559879826
                                 )
                                 / (16)
                              + (-673242756);
                           break;
                        } else {
                           var7 = 350640881;
                           var7 = com.nnpg.aliceclient.access.b.T.T(var7, 1842403586);

                           while (true) {
                              switch (var7) {
                                 case 1411511700:
                                    return (boolean)((int)-1303788457L ^ true);
                                 case 1411511701:
                                    if (var3.c() == null) {
                                       var7 = (1960899556) * (-1793031521) ^ 1345369862;
                                    } else {
                                       var7 = 1502394795;
                                       var7 = com.nnpg.aliceclient.access.b.T.V(var7, 381579288);
                                    }
                                    break;
                                 case 1411511702:
                                 default:
                                    if (var3.b() == null) {
                                       var7 = 274433380;
                                       var7 = com.nnpg.aliceclient.access.b.T.U(var7, 2114177029);
                                       continue label123;
                                    }

                                    var7 = 1805756593 / 11
                                       - (890243463)
                                       - -2137595474;
                                    break;
                                 case 1411511703:
                                    var7 = 274433380;
                                    var7 = com.nnpg.aliceclient.access.b.T.Y(var7, -1571526095);
                                    continue label123;
                                 case 1411511704:
                                    if (Y(var0, var3.b(), var3.c())) {
                                       var7 = 987575830;
                                       var7 = com.nnpg.aliceclient.access.b.T.X(var7, -2105246371);
                                    } else {
                                       var7 = Math.max(1176893306 ^ -1526503537, -46265099)
                                          + (-973635035)
                                          - (1863555459);
                                    }
                                    break;
                                 case 1411511705:
                                    return (boolean)((int)1020220045L ^ true);
                                 case 1411511706:
                                    var7 = 274433380;
                                    var7 = com.nnpg.aliceclient.access.b.T.W(var7, -505406319);
                                    continue label123;
                              }
                           }
                        }
                     case -551412130:
                        return (boolean)(0);
                     case -551412129:
                     default:
                        if (var2.hasNext()) {
                           var7 = (
                                 (86621384) / 5
                                    ^ 1632960672
                                    ^ -1311438930
                              )
                              - (1824693136)
                              + (2052872691);
                        } else {
                           var7 = 1214609846;
                           var7 = com.nnpg.aliceclient.access.b.T.S(var7, -1354842708);
                        }
                  }
               }
            case -1116282388:
               if (var1.size() <= (4096)) {
                  var7 = 1885850954 - -2092616365 - -564886930 ^ -1279724445;
               } else {
                  var7 = (137840480 ^ 622774574 ^ 466674983) / (6)
                     - 1270001659;
               }
               break;
            case -1116282387:
               throw null;
            case -1116282386:
               return (boolean)((int)-1884533725L ^ true);
            case -1116282385:
            default:
               if (var0 != null) {
                  var7 = (Math.max(-599600294, 274198292) ^ -414482413)
                     - 967150871;
               } else {
                  var7 = -2090189741;
                  var7 = com.nnpg.aliceclient.access.b.T.F(var7, -286999119);
               }
               break;
            case -1116282384:
               if (var1 == null) {
                  var7 = -2090189741;
                  var7 = com.nnpg.aliceclient.access.b.T.H(var7, -30884390);
               } else {
                  var7 = -875519641;
                  var7 = com.nnpg.aliceclient.access.b.T.G(var7, -787312925);
               }
         }
      }
   }

   private static boolean Y(BlockPos var0, BlockPos var1, BlockPos var2) {
      int var3 = -1811020020;
      var3 = com.nnpg.aliceclient.access.b.T.dT(var3, 140529578);

      while (true) {
         int var10000;
         switch (var3) {
            case 414407034:
               if (var0.getZ() <= Math.max(var1.getZ(), var2.getZ())) {
                  var3 = 282642566;
                  var3 = com.nnpg.aliceclient.access.b.T.dQ(var3, 975698784);
               } else {
                  var3 = -416221613;
                  var3 = com.nnpg.aliceclient.access.b.T.dP(var3, 1212939437);
               }
               continue;
            case 414407035:
               var10000 = 0;
               var3 = 194840409;
               var3 = com.nnpg.aliceclient.access.b.T.dS(var3, 1700931725);
               break;
            case 414407036:
               var10000 = 1;
               var3 = 194840409;
               var3 = com.nnpg.aliceclient.access.b.T.dR(var3, -35974580);
               break;
            case 414407037:
               throw null;
            case 414407038:
               if (var0.getX() <= Math.max(var1.getX(), var2.getX())) {
                  var3 = 217675640;
                  var3 = com.nnpg.aliceclient.access.b.T.dN(var3, 1577414856);
               } else {
                  var3 = Math.max(-416221613, 484323722) + (-69916687);
               }
               continue;
            case 414407039:
               if (var0.getY() <= Math.max(var1.getY(), var2.getY())) {
                  var3 = -1845694196 - (-793632261) - -1466468977;
               } else {
                  var3 = Math.max(-416221613, 484323722) + (-69916687);
               }
               continue;
            case 414407040:
               if (var0.getY() >= Math.min(var1.getY(), var2.getY())) {
                  var3 = ((-2069977500) - 258552914 ^ 1020348155) + -825285482;
               } else {
                  var3 = Math.max(-416221613, 484323722) + -69916687;
               }
               continue;
            case 414407041:
            default:
               if (var0.getX() >= Math.min(var1.getX(), var2.getX())) {
                  var3 = Math.max(
                        1492430951 / 9, 252518779
                     )
                     - (-161888259);
               } else {
                  var3 = -416221613;
                  var3 = com.nnpg.aliceclient.access.b.T.dM(var3, -417446897);
               }
               continue;
            case 414407042:
               if (var0.getZ() >= Math.min(var1.getZ(), var2.getZ())) {
                  var3 = Math.max(
                        (-1142618868 + -1465452294) / 16, 1785732890
                     )
                     + (1589032989)
                     - (-1334608451);
               } else {
                  var3 = -416221613;
                  var3 = com.nnpg.aliceclient.access.b.T.dO(var3, 504704417);
               }
               continue;
         }

         switch (var3) {
            case -760095535:
               throw null;
            case -760095534:
            default:
               return (boolean)var10000;
         }
      }
   }

   private static int[] Z(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var9 = Math.max(
            Math.max(((1155208280) + -1786546524) / (11), 513884936),
            1649486191
         )
         - 1989958243;

      while (true) {
         switch (var9) {
            case -340472052:
            default:
               if (var1 > var4) {
                  var9 = -735754778;
                  var9 = com.nnpg.aliceclient.access.b.T.bZ(var9, -763979823);
               } else {
                  var9 = 1159571572;
                  var9 = com.nnpg.aliceclient.access.b.T.bY(var9, -1045093073);
               }
               break;
            case -340472051:
               LinkedHashSet var6 = new LinkedHashSet();
               Iterator var7 = uC.d().iterator();
               var9 = Math.max(30014796 * (-1961550543), 73283980)
                  - (-1064285737);

               label46:
               while (true) {
                  switch (var9) {
                     case -2079928910:
                        bX.a();
                        oU.d(10.0);
                        var9 = ((-697343067) + (1771046245))
                              * (1577112773)
                              * (-796445355)
                           - 837743950;
                        break;
                     case -2079928909:
                        return aa(var6, var0, var1, var2, var3, var4, var5);
                     case -2079928908:
                        aB var8 = (aB)var7.next();
                        if (var8.h() < var1) {
                           var9 = Math.max(30014796 * (-1961550543), 73283980)
                              - (-1064285737);
                           break;
                        } else {
                           var9 = 1009280083 + 1077030924
                              ^ -1384803879;

                           while (true) {
                              switch (var9) {
                                 case -785447546:
                                 default:
                                    if (var8.e() > var4) {
                                       var9 = (
                                             ((-1763339609) - -1777381096)
                                                   / 10
                                                   * -1150998813
                                                ^ -2009567799
                                          )
                                          + -539538446;
                                    } else {
                                       var9 = 1018482415;
                                       var9 = com.nnpg.aliceclient.access.b.T.cb(var9, 1042241623);
                                    }
                                    break;
                                 case -785447545:
                                    var9 = Math.max(30014796 * -1961550543, 73283980)
                                       - -1064285737;
                                    continue label46;
                                 case -785447544:
                                    wk.i(-4320);
                                    var9 = -399373530;
                                    var9 = com.nnpg.aliceclient.access.b.T.bX(var9, 230930546);
                                    break;
                                 case -785447543:
                                    var6.add(var8);
                                    var9 = Math.max(30014796 * (-1961550543), 73283980)
                                       - -1064285737;
                                    continue label46;
                              }
                           }
                        }
                     case -2079928907:
                     default:
                        if (var7.hasNext()) {
                           var9 = 12051380 + -2091980288;
                        } else {
                           var9 = 1098114359;
                           var9 = com.nnpg.aliceclient.access.b.T.ca(var9, 106637707);
                        }
                  }
               }
            case -340472050:
               return new int[0];
            case -340472049:
               int[] var10000 = new int[6];
               var10000[0] = var0;
               var10000[1] = var1;
               var10000[2] = var2;
               var10000[3] = var3;
               var10000[4] = var4;
               var10000[5] = var5;
               return var10000;
         }
      }
   }

   public static int[] aa(Iterable<aB> var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var22 = Math.max(899453241, -701895643) + (-1599018593);

      while (true) {
         switch (var22) {
            case -699565353:
               if (var0 instanceof Collection) {
                  var22 = (-1883974033 + (-222548676) ^ -1921213883 ^ -1987502709)
                     + (1338570357);
               } else {
                  var22 = (416365830) - -1184904231 - -1994131884;
               }
               break;
            case -699565351:
               int var23 = 0;
               int var24 = 0;
               int var25 = 0;
               int var26 = 0;
               int var27 = 0;
               int var28 = 0;
               int var13 = 0;
               Iterator var14 = var0.iterator();
               var22 = 1531591116 + -1666395748 ^ 770500678 ^ -502374624;

               label98:
               while (true) {
                  switch (var22) {
                     case 940948492:
                        aB var15 = (aB)var14.next();
                        int var16 = Math.max(var1, var15.d());
                        int var17 = Math.max(var2, var15.e());
                        int var18 = Math.max(var3, var15.f());
                        int var19 = Math.min(var4, var15.g());
                        int var20 = Math.min(var5, var15.h());
                        int var21 = Math.min(var6, var15.i());
                        if (var16 > var19) {
                           var22 = (1531591116) + -1666395748 ^ 770500678 ^ -502374624;
                           break;
                        } else {
                           var22 = -1738796410;
                           var22 = com.nnpg.aliceclient.access.b.T.eL(var22, -483414169);

                           while (true) {
                              switch (var22) {
                                 case -2133083969:
                                    if (var18 > var21) {
                                       var22 = -603936921;
                                       var22 = com.nnpg.aliceclient.access.b.T.eO(var22, -1291925658);
                                    } else {
                                       var22 = 1208884231;
                                       var22 = com.nnpg.aliceclient.access.b.T.eN(var22, -440422185);
                                    }
                                    break;
                                 case -2133083968:
                                    var22 = 1531591116 + (-1666395748) ^ 770500678 ^ -502374624;
                                    continue label98;
                                 case -2133083967:
                                    var22 = 1531591116;
                                    var22 = com.nnpg.aliceclient.access.b.T.eP(var22, -29663224);
                                    continue label98;
                                 case -2133083966:
                                    eH.a();
                                    com.nnpg.aliceclient.access.b.G.e(0);
                                 case -2133083970:
                                    if (var23 == 0) {
                                       var22 = -123430481;
                                       var22 = com.nnpg.aliceclient.access.b.T.eQ(var22, -607175400);
                                    } else {
                                       var22 = Math.max((570964353) - (-202498909), -1171482708)
                                          + 1388420069;
                                    }
                                    break;
                                 case -2133083965:
                                    var24 = Math.min(var24, var16);
                                    var25 = Math.min(var25, var17);
                                    var26 = Math.min(var26, var18);
                                    var27 = Math.max(var27, var19);
                                    var28 = Math.max(var28, var20);
                                    var13 = Math.max(var13, var21);
                                    var22 = Math.max(-1043610158, 595742871) * (800936661)
                                       - 14463715;
                                    break;
                                 case -2133083964:
                                 default:
                                    if (var17 > var20) {
                                       var22 = (1531591116) + -1666395748 ^ 770500678 ^ -502374624;
                                       continue label98;
                                    }

                                    var22 = -1815417080;
                                    var22 = com.nnpg.aliceclient.access.b.T.eM(var22, -1251628964);
                                    break;
                                 case -2133083963:
                                    var24 = var16;
                                    var25 = var17;
                                    var26 = var18;
                                    var27 = var19;
                                    var28 = var20;
                                    var13 = var21;
                                    var23 = 1;
                                    var22 = -1043610158;
                                    var22 = com.nnpg.aliceclient.access.b.T.eR(var22, 396569560);
                              }
                           }
                        }
                     case 940948493:
                        int[] var48 = new int[6];
                        var48[0] = var1;
                        var48[1] = var2;
                        var48[2] = var3;
                        var48[3] = var4;
                        var48[4] = var5;
                        var48[5] = var6;
                        return var48;
                     case 940948494:
                     default:
                        if (var14.hasNext()) {
                           var22 = Math.max(
                                    1710408822 / (4) / 10,
                                    -45732826
                                 )
                                 * (-715212371)
                              - (1777052384);
                        } else {
                           var22 = (-59088403) + (-539708473) - -1539745373;
                        }
                        break;
                     case 940948495:
                        throw null;
                     case 940948496:
                        int[] var10000 = new int[6];
                        var10000[0] = var24;
                        var10000[1] = var25;
                        var10000[2] = var26;
                        var10000[3] = var27;
                        var10000[4] = var28;
                        var10000[5] = var13;
                        return var10000;
                     case 940948497:
                        if (var23 == 0) {
                           var22 = ((189398461) / 8 - (2004394478))
                                 / 5
                              ^ -797511985;
                        } else {
                           var22 = -203899284;
                           var22 = com.nnpg.aliceclient.access.b.T.eS(var22, -913062465);
                        }
                  }
               }
            case -699565350:
               Collection var7 = (Collection)var0;
               if (var7.size() <= (4096)) {
                  var22 = 983358844;
                  var22 = com.nnpg.aliceclient.access.b.T.eH(var22, -537148700);
                  switch (var22) {
                     case -1399158512:
                        throw null;
                     case -1399158511:
                     default:
                        int[] var8 = new int[var7.size() * (6)];
                        int var9 = 0;
                        Iterator var10 = var7.iterator();
                        var22 = 2036780737;
                        var22 = com.nnpg.aliceclient.access.b.T.eI(var22, 766293032);

                        while (true) {
                           switch (var22) {
                              case -1498561565:
                              default:
                                 if (var10.hasNext()) {
                                    var22 = (555875427) + (1182486958) ^ -1053782539;
                                 } else {
                                    var22 = 78201253;
                                    var22 = com.nnpg.aliceclient.access.b.T.eJ(var22, -165192629);
                                 }
                                 break;
                              case -1498561564:
                                 aB var11 = (aB)var10.next();
                                 int var12 = var9 * (6);
                                 var8[var12] = var11.d();
                                 var8[var12 + (1)] = var11.e();
                                 var8[var12 + 2] = var11.f();
                                 var8[var12 + 3] = var11.g();
                                 var8[var12 + 4] = var11.h();
                                 var8[var12 + (5)] = var11.i();
                                 var9++;
                                 var22 = 2036780737;
                                 var22 = com.nnpg.aliceclient.access.b.T.eK(var22, 1160879634);
                                 break;
                              case -1498561563:
                                 sL.a();
                                 var22 = -818535774;
                                 var22 = com.nnpg.aliceclient.access.b.T.eE(var22, 280101152);
                                 break;
                              case -1498561562:
                                 return uA.f(var8, var1, var2, var3, var4, var5, var6);
                           }
                        }
                  }
               }

               var22 = 416365830;
               var22 = com.nnpg.aliceclient.access.b.T.eG(var22, 1963651111);
               break;
            case -699565349:
               lZ.k(
                  7,
                  1,
                  1,
                  -1,
                  0,
                  2,
                  2,
                  14,
                  2
               );
               iu.R(Double.longBitsToDouble(Long.parseUnsignedLong("2mck6bmrn6fcd", 32) ^ -7727466273546486387L));
            case -699565352:
            default:
               if (uA.a()) {
                  var22 = 1564996236;
                  var22 = com.nnpg.aliceclient.access.b.T.eF(var22, 1812256603);
               } else {
                  var22 = (416365830) - (-1184904231) - -1994131884;
               }
         }
      }
   }

   public static List<int[]> ab(int var0) {
      int var4 = -954476931;
      var4 = com.nnpg.aliceclient.access.b.T.bC(var4, -1871488873);

      while (true) {
         switch (var4) {
            case -1570450047:
            default:
               if (!ag()) {
                  var4 = -876713568;
                  var4 = com.nnpg.aliceclient.access.b.T.bz(var4, 902164981);
               } else {
                  var4 = -212737567;
                  var4 = com.nnpg.aliceclient.access.b.T.by(var4, 2109502694);
               }
               break;
            case -1570450046:
               ArrayList var1 = new ArrayList();
               Iterator var2 = uC.e(var0, 16).iterator();
               var4 = ((-306351840) + -911190276 ^ -1970218795) + (1479468606);

               while (true) {
                  switch (var4) {
                     case -1775503611:
                        hP.a(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432));
                        fI.z(
                           (boolean)(1),
                           (boolean)((int)-769464139L ^ true),
                           (boolean)(0),
                           100,
                           Long.parseUnsignedLong("4b6psfn5bghju", 32) ^ -5015669120976832127L,
                           4,
                           Long.parseUnsignedLong("29sn402h5s8u3", 32) ^ 2662441021104595918L,
                           Long.parseUnsignedLong("6aphiilaqtvt8", 32) ^ 7306583062424256460L,
                           127,
                           Long.parseUnsignedLong("6tk529o7mm5am", 32) ^ 7985060595477714263L
                        );
                     case -1775503608:
                        aB var3 = (aB)var2.next();
                        int[] var10001 = new int[4];
                        var10001[0] = var3.d();
                        var10001[1] = var3.f();
                        var10001[2] = var3.g();
                        var10001[3] = var3.i();
                        var1.add(var10001);
                        var4 = ((-306351840) + -911190276 ^ -1970218795)
                           + 1479468606;
                        break;
                     case -1775503610:
                        return var1;
                     case -1775503609:
                     default:
                        if (var2.hasNext()) {
                           var4 = 374199396;
                           var4 = com.nnpg.aliceclient.access.b.T.bB(var4, 970084436);
                        } else {
                           var4 = 996083112;
                           var4 = com.nnpg.aliceclient.access.b.T.bA(var4, -1212240275);
                        }
                  }
               }
            case -1570450044:
               iC.y(
                  100,
                  1,
                  64,
                  2,
                  1,
                  -1
               );
            case -1570450045:
               return List.of();
         }
      }
   }

   private static boolean ac() {
      int var4 = -1225380098;
      var4 = com.nnpg.aliceclient.access.b.T.eD(var4, 909848992);

      while (true) {
         switch (var4) {
            case -1388661576:
               fh.d();
               uJ.s(
                  0,
                  0,
                  10,
                  0,
                  -3,
                  127,
                  (boolean)((int)1289216533L ^ true)
               );
               var4 = (
                     ((-188668205) / 11 ^ 1728080811) + (684718601)
                        ^ -1707489586
                  )
                  + -1780622916;
               break;
            case -1388661575:
               return h;
            case -1388661574:
               label52: {
                  try {
                     Class var0 = Class.forName("fi.dy.masa.litematica.data.DataManager");
                     i = var0.getMethod("getSchematicPlacementManager");
                     Class var1 = i.getReturnType();
                     j = var1.getMethod("getAllSchematicsPlacements");
                     Class var2 = Class.forName("fi.dy.masa.litematica.schematic.placement.SchematicPlacement");
                     k = var2.getMethod("isEnabled");
                     l = var2.getMethod("isRenderingEnabled");
                     m = var2.getMethod("getEclosingBox");
                     Class var3 = m.getReturnType();
                     n = var3.getMethod("getPos1");
                     o = var3.getMethod("getPos2");
                     p = var2.getMethod("getRotation");
                     q = var2.getMethod("getMirror");
                     h = (boolean)(1);
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var5) {
                     var4 = 1101544780 - -930989625 - (-939792406);

                     while (true) {
                        switch (var4) {
                           case -1322640486:
                              gt.g(
                                 (boolean)(0),
                                 (boolean)(0),
                                 15,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("elo4i9sher2ik", 32) ^ 6125056361809939028L)
                              );
                              var4 = 875852390;
                              var4 = com.nnpg.aliceclient.access.b.T.eB(var4, 1209657253);
                              break;
                           case -1322640485:
                           default:
                              ReportOnce.report("AutoBuild Litematica placement lookup", var5);
                              h = (boolean)(0);
                              var4 = ((-739381934) * (-1112480031) + 891307011)
                                    / (15)
                                 - (-817866341);
                              break label52;
                        }
                     }
                  }

                  var4 = (2128288910 + (-1289470052) + 585184344)
                        / (3)
                     ^ 1502104436;

                  label34:
                  while (true) {
                     switch (var4) {
                        case 1170379169:
                           sk.f(5, 7);
                           var4 = 177976751;
                           var4 = com.nnpg.aliceclient.access.b.T.eA(var4, 86145813);
                           break;
                        case 1170379170:
                        default:
                           var4 = (-739381934 * (-1112480031) + (891307011))
                                 / (15)
                              - (-817866341);
                           break label34;
                     }
                  }
               }

               switch (var4) {
                  case 798666565:
                  default:
                     g = (boolean)(1);
                     return h;
                  case 798666566:
                     fg.i(
                        (boolean)((int)645760380L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("cl2q4vt2b0o64", 32) ^ 8465435787732738244L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7de5j9dcpo5u9", 32) ^ 5285171298926598089L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("f5tfk0ipebq5b", 32) ^ -5558018064086865749L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("kvajk3e1afil", 32) ^ -5364539630776140203L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("a21rt923vq7df", 32) ^ 2231389890857999791L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2q97i287h4160", 32) ^ 3252990990244512960L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("a3np6uinq6vac", 32) ^ 2174999977403841868L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1luo6mpk1efi0", 32) ^ -2677101122994880960L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6p14r9vhpm824", 32) ^ -3209769866985004988L)
                     );
                     return (boolean)(0);
               }
            case -1388661573:
            default:
               if (g) {
                  var4 = (581401684) / 5 - -1161747708 + (700599577)
                     ^ 1666190120
                     ^ -1148859980;
               } else {
                  var4 = 44400093;
                  var4 = com.nnpg.aliceclient.access.b.T.eC(var4, 2145069726);
               }
         }
      }
   }

   public static boolean ad() {
      int var2 = (-551323275) / 14 * (-859803497) ^ 1820357193;
      MinecraftClient var1;
      switch (var2) {
         case -1440971271:
            pc.l(
               Float.intBitsToFloat(-1069547520),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(0)
            );
         case -1440971272:
         default:
            BooleanSupplier var0 = K;
            if (var0 != null) {
               var2 = 163991273;
               var2 = com.nnpg.aliceclient.access.b.T.ea(var2, 540816713);
            } else {
               var2 = Math.max(
                     Math.max(Math.max(-2038469021, -733200887), -2139663871)
                        * (1582080813),
                     1905588020
                  )
                  ^ -156884490;
            }

            switch (var2) {
               case -2026711358:
                  var1 = MinecraftClient.getInstance();
                  if (var1 != null) {
                     var2 = 1652585763;
                     var2 = com.nnpg.aliceclient.access.b.T.ec(var2, 1897563476);
                  } else {
                     var2 = -914732368;
                     var2 = com.nnpg.aliceclient.access.b.T.eb(var2, 1977676743);
                  }
                  break;
               case -2026711357:
                  ua.g(Double.longBitsToDouble(Long.parseUnsignedLong("6t8s5n94f10v1", 32) ^ 3352232532781335521L));
                  return (boolean)((int)1010504879L ^ true);
               case -2026711356:
               default:
                  return var0.getAsBoolean();
            }
      }

      int var10000;
      label38:
      while (true) {
         switch (var2) {
            case 681010085:
               kz.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7t2hrhp7nd8dg", 32) ^ 4718149042028585392L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3oh4f9a6a2v13", 32) ^ -8956376208583328733L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("33f0bebr76tue", 32) ^ -8193161033704835122L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("83c30k0rt6hfn", 32) ^ -4494486186868128265L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3m9e0giku1vm", 32) ^ 4755007376913795062L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("90t17k9jupile", 32) ^ -3446054561386804562L)
               );
               var2 = (1571637632) / (3) - 2050964687;
               break;
            case 681010086:
               var10000 = 1;
               var2 = 402683921;
               var2 = com.nnpg.aliceclient.access.b.T.ee(var2, 2023229372);
               break label38;
            case 681010087:
               var10000 = 0;
               var2 = Math.max(Math.max(402683921, 1851924364), -40930978) * (840174409)
                  + (1766707834)
                  - 1749166617;
               break label38;
            case 681010088:
            default:
               if (var1.isOnThread()) {
                  var2 = -914732368;
                  var2 = com.nnpg.aliceclient.access.b.T.ed(var2, -1498870250);
               } else {
                  var2 = (-1321405985) * (1842178427) ^ -493302142;
               }
         }
      }

      switch (var2) {
         case -2125354164:
            ly.l((boolean)(1), 1, Float.intBitsToFloat(1065353216));
            jV.n(
               1,
               (boolean)((int)-1923949141L ^ true),
               (boolean)((int)-1678031868L ^ true),
               false,
               (boolean)((int)-2037687328L ^ true),
               (boolean)(1),
               (boolean)((int)-225089896L ^ true),
               4285,
               Double.longBitsToDouble(Long.parseUnsignedLong("3qo3k4l9j3srk", 32) ^ -9038596748474190988L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f2jlp644o1dmg", 32) ^ -5662509961201010992L),
               Double.longBitsToDouble(Long.parseUnsignedLong("eobnvncrv0mp1", 32) ^ -6039608870694790367L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2gk7b9b2talmu", 32) ^ 2905080466033170142L),
               Double.longBitsToDouble(Long.parseUnsignedLong("eusgsag6h4klh", 32) ^ 3405315415567651505L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8lnvncudv78k5", 32) ^ -3833698633405717883L),
               0,
               8,
               10,
               -3,
               -1,
               -1,
               Float.intBitsToFloat(1065353216)
            );
            return (boolean)((int)488642156L ^ true);
         case -2125354163:
         default:
            return (boolean)var10000;
      }
   }

   private static boolean ae(String var0) {
      int var1 = (-164920210) - (1214661127) ^ -2057458878;

      while (true) {
         switch (var1) {
            case 681109795:
               ReportOnce.report(var0, new IllegalStateException("schematic cache used off the client thread"));
               return (boolean)((int)-376822615L ^ true);
            case 681109796:
               pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("a2gea3r5114eb", 32) ^ 7018800777868120523L));
               var1 = 1738813298;
               var1 = com.nnpg.aliceclient.access.b.T.ga(var1, -2084694909);
               break;
            case 681109797:
            default:
               if (ad()) {
                  var1 = Math.max(Math.max(1166555688, -2026104907), -609261390)
                     - (485445890);
               } else {
                  var1 = 2104892550;
                  var1 = com.nnpg.aliceclient.access.b.T.gb(var1, -90848337);
               }
               break;
            case 681109798:
               return (boolean)((int)2048328495L ^ true);
         }
      }
   }

   public static void af(BooleanSupplier var0) {
      K = var0;
   }

   private static boolean ag() {
      int var1 = (2109997134 + (-415725851))
            / 14
            * (-831566997)
         ^ 1572398523;

      while (true) {
         switch (var1) {
            case -759616257:
               label35: {
                  try {
                     Class var0 = Class.forName("fi.dy.masa.litematica.world.SchematicWorldHandler");
                     c = var0.getMethod("getSchematicWorld");
                     ah();
                     b = (boolean)(1);
                  } catch (ReflectiveOperationException | LinkageError var2) {
                     var1 = Math.max(1952171731, -47577332) * (-1898698221)
                        + 1825089029
                        - (-1232770840);
                     switch (var1) {
                        case 409836742:
                        default:
                           ReportOnce.report("AutoBuild Litematica init", var2);
                           b = (boolean)(0);
                           var1 = -486427048;
                           var1 = com.nnpg.aliceclient.access.b.T.c(var1, 1653396749);
                           break label35;
                        case 409836743:
                           vZ.values();
                           return (boolean)ey.k(
                              100, 1, 0, 1000
                           );
                     }
                  }

                  var1 = (Math.max(-880432134, -1437738994) - (-1135954891))
                        / 11
                     - 1456361228;
                  switch (var1) {
                     case -1433131888:
                        dM.g(
                           1,
                           -1,
                           Long.parseUnsignedLong("8k2lhvsnnvhgg", 32) ^ -8499785637136710127L,
                           (boolean)(0),
                           Long.parseUnsignedLong("6q8khr2ckts3u", 32) ^ 7864008258813358207L,
                           -1,
                           1
                        );
                        hI.a();
                        return (boolean)(0);
                     case -1433131887:
                     default:
                        var1 = -486427048;
                        var1 = com.nnpg.aliceclient.access.b.T.b(var1, 383528472);
                  }
               }

               switch (var1) {
                  case 203244174:
                  default:
                     a = (boolean)(1);
                     return b;
                  case 203244175:
                     throw null;
               }
            case -759616256:
            default:
               if (a) {
                  var1 = 1164524454 + -1924140708;
               } else {
                  var1 = (1370873132 / 2 - -319851825 - 295803819)
                        * 1895909871
                     + (180156123);
               }
               break;
            case -759616255:
               InvUtils.click();
               bX.B(2, (boolean)((int)-241970089L ^ true));
               var1 = 925303196;
               var1 = com.nnpg.aliceclient.access.b.T.a(var1, 590211299);
               break;
            case -759616254:
               return b;
         }
      }
   }

   private static void ah() {
      int var2 = -1262927031;
      var2 = com.nnpg.aliceclient.access.b.T.br(var2, 955971981);

      while (true) {
         switch (var2) {
            case 2129659631:
            default:
               label46: {
                  try {
                     Class var0 = Class.forName("fi.dy.masa.litematica.data.DataManager");
                     e = var0.getMethod("getRenderLayerRange");
                     Class var1 = e.getReturnType();
                     String var10001 = "isPositionWithinRange";
                     Class[] var10002 = new Class[1];
                     var10002[0] = BlockPos.class;
                     f = var1.getMethod(var10001, var10002);
                     d = (boolean)(1);
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var3) {
                     var2 = 84308999;
                     var2 = com.nnpg.aliceclient.access.b.T.bq(var2, -1915631787);
                     switch (var2) {
                        case -65259028:
                        default:
                           break;
                        case -65259027:
                           ct.o(1, 100, 15);
                     }

                     ReportOnce.report("AutoBuild Litematica layer lookup", var3);
                     d = (boolean)(0);
                     var2 = 919816408;
                     var2 = com.nnpg.aliceclient.access.b.T.bp(var2, 1417935155);
                     break label46;
                  }

                  var2 = (-2108659535) / (2) - -940977069;

                  label28:
                  while (true) {
                     switch (var2) {
                        case -113352699:
                           gT.i(
                              -1,
                              1,
                              1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("f7huj4fis35en", 32) ^ -880503050995657257L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("rvgk6344fkck", 32) ^ -5612025885905923692L)
                           );
                           iC.m(0, 2);
                           var2 = -568140193;
                           var2 = com.nnpg.aliceclient.access.b.T.bn(var2, -792579374);
                           break;
                        case -113352698:
                        default:
                           var2 = 919816408;
                           var2 = com.nnpg.aliceclient.access.b.T.bo(var2, -1127811317);
                           break label28;
                     }
                  }
               }

               switch (var2) {
                  case 650054490:
                     throw null;
                  case 650054491:
                  default:
                     return;
               }
            case 2129659632:
               oy.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("67o0djgb6botg", 32) ^ -2589554821696199760L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dnmkshmu49o50", 32) ^ 7217753485377593504L),
                  Float.intBitsToFloat(1065353216),
                  (boolean)((int)-595789484L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("86a321pvd6d6t", 32) ^ -4384146422848342819L),
                  -1.0,
                  Float.intBitsToFloat(1056964608),
                  (boolean)((int)541954910L ^ true)
               );
               var2 = -860388535;
               var2 = com.nnpg.aliceclient.access.b.T.bm(var2, 2034714672);
         }
      }
   }

   private static BlockView ai() throws ReflectiveOperationException {
      int var2 = (-14577077 / (4) ^ 651455463) - -563076462;

      while (true) {
         Object var0;
         switch (var2) {
            case -89395998:
            default:
               if (ae("AutoBuild Litematica schematic view off client thread")) {
                  var2 = 147203813;
                  var2 = com.nnpg.aliceclient.access.b.T.cd(var2, -1707104958);
               } else {
                  var2 = -1230373136;
                  var2 = com.nnpg.aliceclient.access.b.T.cc(var2, -321658871);
               }
               continue;
            case -89395997:
               return t;
            case -89395996:
               return null;
            case -89395995:
               throw null;
            case -89395994:
               var0 = c.invoke(null);
               if (var0 instanceof BlockView) {
                  var2 = (1517132197 * (-1169524503) * 1647616099 ^ -749064540)
                     + (1693399427)
                     + -408820431;
               } else {
                  var2 = -899580081 - -1876500469 - (946409417);
               }
               break;
            case -89395993:
               if (s) {
                  var2 = 644107042;
                  var2 = com.nnpg.aliceclient.access.b.T.ce(var2, 2100479747);
               } else {
                  var2 = ((1617858274) / (11) * 1009326599 - (-431367312))
                        / (5)
                     ^ 356473747;
               }
               continue;
         }

         while (true) {
            BlockView var10000;
            switch (var2) {
               case 30510965:
                  if (t != u) {
                     var2 = -1394924929;
                     var2 = com.nnpg.aliceclient.access.b.T.cj(var2, -1692236985);
                  } else {
                     var2 = 1349035444;
                     var2 = com.nnpg.aliceclient.access.b.T.ci(var2, -1377864844);
                  }
                  continue;
               case 30510966:
                  u = t;
                  r.clear();
                  C = C + (Long.parseUnsignedLong("20tgvur0l8p5n", 32) ^ 2339092201131500726L);
                  i();
                  var2 = 1349035444;
                  var2 = com.nnpg.aliceclient.access.b.T.ck(var2, 1006249533);
                  continue;
               case 30510967:
               default:
                  BlockView var1 = (BlockView)var0;
                  var10000 = var1;
                  var2 = 590835284;
                  var2 = com.nnpg.aliceclient.access.b.T.cf(var2, -1546964145);
                  break;
               case 30510968:
                  throw null;
               case 30510969:
                  u = t;
                  v = (boolean)(1);
                  var2 = Math.max(1349035444 ^ -988814510, 791688543)
                        - 1135157086
                     ^ -363423365;
                  continue;
               case 30510970:
                  return t;
               case 30510971:
                  var10000 = null;
                  var2 = 590835284;
                  var2 = com.nnpg.aliceclient.access.b.T.cg(var2, -1310830889);
            }

            switch (var2) {
               case 155931459:
                  oU.d(Double.longBitsToDouble(Long.parseUnsignedLong("3ccmdjed1aq55", 32) ^ -719786922237138779L));
               case 155931458:
               default:
                  t = var10000;
                  s = (boolean)(1);
                  if (!v) {
                     var2 = Math.max(1373595250, -1834487213)
                        + (-721416623)
                        + (-621667658);
                  } else {
                     var2 = 2055081641;
                     var2 = com.nnpg.aliceclient.access.b.T.ch(var2, -451814477);
                  }
            }
         }
      }
   }

   private static boolean aj() {
      int var0 = -184294649;
      var0 = com.nnpg.aliceclient.access.b.T.ez(var0, -1660676380);

      while (true) {
         int var10000;
         switch (var0) {
            case 1337780582:
            default:
               if (!D) {
                  var0 = 128918402;
                  var0 = com.nnpg.aliceclient.access.b.T.ev(var0, 181616803);
               } else {
                  var0 = (53513072) / (7) - -1330135860;
               }
               continue;
            case 1337780583:
               var10000 = 0;
               var0 = 12870158;
               var0 = com.nnpg.aliceclient.access.b.T.ey(var0, 1802673055);
               break;
            case 1337780584:
               return E;
            case 1337780585:
               var10000 = 1;
               var0 = 1498390981 + (1507415168);
               break;
            case 1337780586:
               throw null;
            case 1337780587:
               if (uC.c() != (Long.parseUnsignedLong("2ur8ejuv38rnh", 32) ^ -5805968265357005071L)) {
                  var0 = 1884634498;
                  var0 = com.nnpg.aliceclient.access.b.T.ex(var0, -1485786013);
               } else {
                  var0 = 877426034;
                  var0 = com.nnpg.aliceclient.access.b.T.ew(var0, -2070172993);
               }
               continue;
         }

         switch (var0) {
            case -1289161148:
               ai.u(0, 2, (boolean)((int)-1856872080L ^ true));
            case -1289161147:
            default:
               E = (boolean)var10000;
               D = (boolean)(1);
               var0 = (53513072) / 7 - (-1330135860);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean ak(BlockPos var0) {
      int var2 = 960754666 - 272533365 + 2004803756;

      ReflectiveOperationException var10000;
      label102:
      while (true) {
         label99:
         while (true) {
            int var23;
            switch (var2) {
               case -1601942239:
               default:
                  if (aj()) {
                     var2 = -13233269 + -1588708963;
                  } else {
                     var2 = -897353479
                           + 1460010006
                           + 118842626
                           + (1193295939)
                           + (505506181)
                        ^ 761581308;
                  }
                  continue;
               case -1601942238:
                  return (boolean)((int)-1592831148L ^ true);
               case -1601942237:
                  label86: {
                     try {
                        if (x != null) {
                           break label86;
                        }
                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var5) {
                        var10000 = var5;
                        var2 = 479601288;
                        var2 = com.nnpg.aliceclient.access.b.T.iq(var2, -1490187384);
                        switch (var2) {
                           case 1218495292:
                              break label99;
                           case 1218495293:
                           default:
                              break label102;
                        }
                     }

                     var2 = 1044222217;
                     var2 = com.nnpg.aliceclient.access.b.T.ip(var2, -1555641592);
                     continue;
                  }

                  var2 = ((-1338774828) - (-1762021008)) * -523299237 - (1073262946);
                  continue;
               case -1601942236:
                  if (!d) {
                     var2 = 64780837;
                     var2 = com.nnpg.aliceclient.access.b.T.io(var2, 1169404231);
                  } else {
                     var2 = Math.max(1905777435 - (203516870), -2136889708)
                           - -1275367183
                        ^ 301904706;
                  }
                  continue;
               case -1601942235:
                  return (boolean)(0);
               case -1601942234:
                  label80: {
                     try {
                        if (w) {
                           break label80;
                        }
                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var4) {
                        var10000 = var4;
                        var2 = 479601288;
                        var2 = com.nnpg.aliceclient.access.b.T.iq(var2, -1490187384);
                        switch (var2) {
                           case 1218495292:
                              break label99;
                           case 1218495293:
                           default:
                              break label102;
                        }
                     }

                     var2 = Math.max(-916749290, -1814176594) / 4
                        - 1372754911;
                     continue;
                  }

                  var2 = (-1710384452 - 1099763764 - (47123966) ^ -158812772)
                        + 858606465
                     ^ 1994611124;
                  continue;
               case -1601942233:
                  try {
                     x = fy.e(e);
                     w = (boolean)(1);
                     an();
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var3) {
                     var10000 = var3;
                     var2 = 479601288;
                     var2 = com.nnpg.aliceclient.access.b.T.iq(var2, -1490187384);
                     switch (var2) {
                        case 1218495292:
                           break label99;
                        case 1218495293:
                        default:
                           break label102;
                     }
                  }

                  var2 = ((-1710384452) - (1099763764) - (47123966) ^ -158812772)
                        + 858606465
                     ^ 1994611124;
                  continue;
               case -1601942232:
                  if (!uC.b(var0.getX(), var0.getY(), var0.getZ())) {
                     var2 = -897353479
                           + 1460010006
                           + (118842626)
                           + (1193295939)
                           + 505506181
                        ^ 761581308;
                  } else {
                     var2 = -1086790274;
                     var2 = com.nnpg.aliceclient.access.b.T.in(var2, -984330389);
                  }
                  continue;
               case -1601942231:
                  try {
                     var23 = 0;
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var7) {
                     var10000 = var7;
                     var2 = 479601288;
                     var2 = com.nnpg.aliceclient.access.b.T.iq(var2, -1490187384);
                     switch (var2) {
                        case 1218495292:
                           break label99;
                        case 1218495293:
                        default:
                           break label102;
                     }
                  }

                  var2 = 329884468 / 3 + (724417884);
                  break;
               case -1601942230:
                  try {
                     Boolean var22 = Boolean.TRUE;
                     Method var10001 = f;
                     Object var10002 = x;
                     Object[] var10003 = new Object[1];
                     var10003[0] = var0;
                     var23 = var22.equals(var10001.invoke(var10002, var10003));
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var6) {
                     var10000 = var6;
                     var2 = 479601288;
                     var2 = com.nnpg.aliceclient.access.b.T.iq(var2, -1490187384);
                     switch (var2) {
                        case 1218495292:
                           break label99;
                        case 1218495293:
                        default:
                           break label102;
                     }
                  }

                  var2 = Math.max(
                        (86176835 * (-273710541) ^ 853090322) - 1317336568,
                        1925889840
                     )
                     - (1091510469);
                  break;
               case -1601942229:
                  ua.n(4, Float.intBitsToFloat(-1082130432), -1);
                  var2 = Math.max(1171195416, -1933147697) * 567509181 * 1958399363
                     + 189498700;
                  continue;
            }

            switch (var2) {
               case 834379371:
                  return (boolean)var23;
               case 834379372:
                  uK.a();
                  af.a();
                  return (boolean)(1);
               case 834379373:
               default:
                  return (boolean)var23;
            }
         }

         sk.i(
            (boolean)((int)-2072501800L ^ true),
            (boolean)((int)1597067271L ^ true),
            (boolean)((int)1193807485L ^ true),
            (boolean)(1),
            (boolean)((int)1446874917L ^ true),
            (boolean)(0),
            (boolean)(0)
         );
         Y.t(
            0,
            127,
            2,
            Double.longBitsToDouble(Long.parseUnsignedLong("b99covvnvgpa6", 32) ^ 816727132447728966L),
            Double.longBitsToDouble(Long.parseUnsignedLong("c5n2d87lu4eb5", 32) ^ -199199337985459867L),
            Double.longBitsToDouble(Long.parseUnsignedLong("3fijjkg6q6e8q", 32) ^ 8616357660530522394L),
            Double.longBitsToDouble(Long.parseUnsignedLong("7gs8r3ldae9bm", 32) ^ 4046514078081295734L)
         );
         return ap.a();
      }

      ReflectiveOperationException var1 = var10000;
      ReportOnce.report("AutoBuild Litematica layer range", var1);
      return (boolean)((int)1925387415L ^ true);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void al() {
      int var5 = -1948791648;
      var5 = com.nnpg.aliceclient.access.b.T.fU(var5, -1431086899);

      while (true) {
         switch (var5) {
            case -1905667033:
               return;
            case -1905667032:
               B = (boolean)(1);
               long var0 = uC.c();
               if (var0 != (Long.parseUnsignedLong("8r35tsaug5toq", 32) ^ 976364000763901722L)) {
                  var5 = 895785959;
                  var5 = com.nnpg.aliceclient.access.b.T.fG(var5, -465434978);
               } else {
                  var5 = -1761073338;
                  var5 = com.nnpg.aliceclient.access.b.T.fF(var5, -537674153);
               }

               int var10000;
               label159:
               while (true) {
                  switch (var5) {
                     case -907906578:
                     default:
                        if (d) {
                           var5 = 207978664
                                 * (677002291)
                                 / 16
                                 * 217889977
                              ^ -739065688;
                        } else {
                           var5 = Math.max(
                                 (-1761073338) / 9 / 2
                                    ^ 985372250,
                                 434919018
                              )
                              ^ -804378725;
                        }
                        break;
                     case -907906577:
                        oY.p(2, 2);
                     case -907906575:
                        var10000 = 0;
                        var5 = 1276713741;
                        var5 = com.nnpg.aliceclient.access.b.T.fI(var5, 1606299434);
                        break label159;
                     case -907906576:
                        var10000 = 1;
                        var5 = 1276713741;
                        var5 = com.nnpg.aliceclient.access.b.T.fH(var5, 519277755);
                        break label159;
                  }
               }

               while (true) {
                  switch (var5) {
                     case 630089635:
                        ny.q(
                           Double.longBitsToDouble(Long.parseUnsignedLong("aoep21jbht5tc", 32) ^ 7792109218825148332L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1str490gup0tg", 32) ^ 6786471949463487408L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("acsoj994m3l3k", 32) ^ -6452792631312133004L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e75b4gdm5ijbo", 32) ^ -2047619939948737160L)
                        );
                        nV.e(
                           (boolean)(0),
                           (boolean)(1),
                           (boolean)((int)2022294979L ^ true),
                           (boolean)((int)1407192789L ^ true),
                           (boolean)((int)2086784787L ^ true),
                           (boolean)((int)538299282L ^ true)
                        );
                        var5 = ((-1447251090) - (345844027))
                              * (1709930309)
                              * -1336965581
                           - (296558821)
                           + -1674501673;
                        break;
                     case 630089636:
                     default:
                        int var2 = var10000;
                        var5 = -380654358;
                        var5 = com.nnpg.aliceclient.access.b.T.fJ(var5, -1505597979);
                        switch (var5) {
                           case -114579045:
                              com.nnpg.aliceclient.access.b.t.m(
                                 Float.intBitsToFloat(-1065353216),
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(-1049624576),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("38u6grk5aogp4", 32) ^ 8392687553390330660L),
                                 (boolean)(0),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("89pd932oisjsi", 32) ^ -4965877090589192302L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4snk2kissfr8n", 32) ^ 5647094626772315415L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2sma4utl2p668", 32) ^ 3339776428100851912L),
                                 (boolean)((int)1909618611L ^ true),
                                 (boolean)(0)
                              );
                              kx.r(1, 2, -1, 1, 0.0F);
                              return;
                           case -114579044:
                           default:
                              label152: {
                                 label151: {
                                    label150: {
                                       oo var3;
                                       label149: {
                                          label148: {
                                             try {
                                                var3 = new oo(null, null, 0, 0, var0);
                                                if (!d) {
                                                   break label148;
                                                }
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var13) {
                                                var45 = var13;
                                                var5 = (122012292 + (1449980646) - 1872613416)
                                                      / 5
                                                   - 535465630;
                                                switch (var5) {
                                                   case -595589726:
                                                      break label150;
                                                   case -595589725:
                                                   default:
                                                      break label151;
                                                }
                                             }

                                             var5 = -1489500087;
                                             var5 = com.nnpg.aliceclient.access.b.T.fL(var5, 2023453895);
                                             break label149;
                                          }

                                          var5 = -307864361;
                                          var5 = com.nnpg.aliceclient.access.b.T.fK(var5, -385896854);
                                       }

                                       label142:
                                       while (true) {
                                          switch (var5) {
                                             case -1267690675:
                                                var5 = 384677953;
                                                var5 = com.nnpg.aliceclient.access.b.T.fT(var5, 1760336246);
                                                break label152;
                                             case -1267690674:
                                                try {
                                                   A = var3;
                                                   C = C + (Long.parseUnsignedLong("cb4dribdubn3d", 32) ^ -4210377937185809300L);
                                                   i();
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var9) {
                                                   var45 = var9;
                                                   var5 = (122012292 + (1449980646) - 1872613416)
                                                         / 5
                                                      - 535465630;
                                                   switch (var5) {
                                                      case -595589726:
                                                         break label142;
                                                      case -595589725:
                                                      default:
                                                         break label151;
                                                   }
                                                }

                                                var5 = 2052247880;
                                                var5 = com.nnpg.aliceclient.access.b.T.fS(var5, -1904590840);
                                                break;
                                             case -1267690673:
                                                return;
                                             case -1267690672:
                                             default:
                                                label139: {
                                                   try {
                                                      if (w) {
                                                         break label139;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var12) {
                                                      var45 = var12;
                                                      var5 = (
                                                               122012292
                                                                  + (1449980646)
                                                                  - 1872613416
                                                            )
                                                            / 5
                                                         - 535465630;
                                                      switch (var5) {
                                                         case -595589726:
                                                            break label142;
                                                         case -595589725:
                                                         default:
                                                            break label151;
                                                      }
                                                   }

                                                   var5 = 341768832;
                                                   var5 = com.nnpg.aliceclient.access.b.T.fN(var5, 2020938257);
                                                   break;
                                                }

                                                var5 = 1948571754;
                                                var5 = com.nnpg.aliceclient.access.b.T.fM(var5, -484114715);
                                                break;
                                             case -1267690671:
                                                try {
                                                   var2 = 0;
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var8) {
                                                   var45 = var8;
                                                   var5 = (122012292 + (1449980646) - 1872613416)
                                                         / 5
                                                      - 535465630;
                                                   switch (var5) {
                                                      case -595589726:
                                                         break label142;
                                                      case -595589725:
                                                      default:
                                                         break label151;
                                                   }
                                                }

                                                var5 = -307864361;
                                                var5 = com.nnpg.aliceclient.access.b.T.fQ(var5, -947002967);
                                                break;
                                             case -1267690670:
                                                label129: {
                                                   try {
                                                      if (x != null) {
                                                         break label129;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var11) {
                                                      var45 = var11;
                                                      var5 = (
                                                               122012292
                                                                  + (1449980646)
                                                                  - 1872613416
                                                            )
                                                            / 5
                                                         - 535465630;
                                                      switch (var5) {
                                                         case -595589726:
                                                            break label142;
                                                         case -595589725:
                                                         default:
                                                            break label151;
                                                      }
                                                   }

                                                   var5 = 553897529;
                                                   var5 = com.nnpg.aliceclient.access.b.T.fP(var5, -2095359777);
                                                   break;
                                                }

                                                var5 = -74453885 + -810621199
                                                   ^ -557472833
                                                   ^ -1584667752;
                                                break;
                                             case -1267690669:
                                                try {
                                                   Class var4 = x.getClass();
                                                   var3 = new oo(
                                                      ((Enum)var4.getMethod("getLayerMode").invoke(x)).name(),
                                                      ((Enum)var4.getMethod("getAxis").invoke(x)).name(),
                                                      (Integer)var4.getMethod("getLayerMin").invoke(x),
                                                      (Integer)var4.getMethod("getLayerMax").invoke(x),
                                                      var0
                                                   );
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var7) {
                                                   var45 = var7;
                                                   var5 = (122012292 + (1449980646) - 1872613416)
                                                         / 5
                                                      - 535465630;
                                                   switch (var5) {
                                                      case -595589726:
                                                         break label142;
                                                      case -595589725:
                                                      default:
                                                         break label151;
                                                   }
                                                }

                                                var5 = (-307864361) / 14
                                                   - -351903402
                                                   + -1595944908
                                                   - 1658851;
                                                break;
                                             case -1267690668:
                                                label123: {
                                                   try {
                                                      if (Objects.equals(A, var3)) {
                                                         break label123;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var10) {
                                                      var45 = var10;
                                                      var5 = (
                                                               122012292
                                                                  + (1449980646)
                                                                  - 1872613416
                                                            )
                                                            / 5
                                                         - 535465630;
                                                      switch (var5) {
                                                         case -595589726:
                                                            break label142;
                                                         case -595589725:
                                                         default:
                                                            break label151;
                                                      }
                                                   }

                                                   var5 = 1246306273;
                                                   var5 = com.nnpg.aliceclient.access.b.T.fR(var5, 103007809);
                                                   break;
                                                }

                                                var5 = Math.max(2052247880 ^ 299472738, 676391764)
                                                   ^ -537143961;
                                                break;
                                             case -1267690667:
                                                try {
                                                   x = fy.e(e);
                                                   w = (boolean)(1);
                                                   an();
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var6) {
                                                   var45 = var6;
                                                   var5 = (122012292 + (1449980646) - 1872613416)
                                                         / 5
                                                      - 535465630;
                                                   switch (var5) {
                                                      case -595589726:
                                                         break label142;
                                                      case -595589725:
                                                      default:
                                                         break label151;
                                                   }
                                                }

                                                var5 = 1948571754;
                                                var5 = com.nnpg.aliceclient.access.b.T.fO(var5, -1713390677);
                                          }
                                       }
                                    }

                                    as.A(
                                       (boolean)((int)-630385609L ^ true),
                                       (boolean)(1),
                                       (boolean)((int)-1664854385L ^ true),
                                       (boolean)(0)
                                    );
                                 }

                                 ReflectiveOperationException var14 = var45;
                                 ReportOnce.report("AutoBuild Litematica scan render layer", var14);
                                 var2 = 0;
                                 var5 = (384677953) / (3) ^ 1856367766;
                              }

                              switch (var5) {
                                 case 1761705557:
                                    return;
                                 case 1761705558:
                                 default:
                                    am((boolean)var2);
                                    return;
                              }
                        }
                  }
               }
            case -1905667030:
               return;
            case -1905667031:
            default:
               if (B) {
                  var5 = Math.max(-252372979 ^ -1056279656, 1108857899)
                     ^ -864157684;
               } else {
                  var5 = -30697397;
                  var5 = com.nnpg.aliceclient.access.b.T.fE(var5, -2006693772);
               }
         }
      }
   }

   public static void am(boolean var0) {
      int var2 = -880945509;
      var2 = com.nnpg.aliceclient.access.b.T.co(var2, -748937501);

      while (true) {
         switch (var2) {
            case 1769158421:
               var2 = Math.max(-1526203828, -1798313856) * 405912733 - -1328735867;
               break;
            case 1769158422:
               G = 0;
               return;
            case 1769158423:
               return;
            case 1769158424:
               sC.f();
               fh.g();
               return;
            case 1769158425:
               try {
                  I.accept("AutoBuild: khong doc duoc Render layer hoac cong render cua Litematica, tam dung xay cho den khi doc duoc.");
               } catch (RuntimeException var3) {
                  var2 = Math.max(-165972276, 1808211058)
                     - (1281071471)
                     - (-1745411698);
                  switch (var2) {
                     case -2022416011:
                     default:
                        ReportOnce.report("AutoBuild Litematica unreadable notice", var3);
                        var2 = Math.max(-1526203828, -1798313856) * 405912733
                           - (-1328735867);
                        continue;
                     case -2022416010:
                        throw null;
                  }
               }

               var2 = ((-973726117 * 1836244761 ^ 1450093792) - -1659299684)
                     * -1039950347
                  ^ -956361594;
               break;
            case 1769158426:
            default:
               F = var0;
               if (var0) {
                  var2 = (1546145919) + (-1060162369) - -1283174872;
               } else {
                  var2 = Math.max(Math.max(1926218124, -13612442), -855974435)
                     - (157059696);
               }
               break;
            case 1769158427:
               H = (boolean)(1);
               var2 = 1306201574;
               var2 = com.nnpg.aliceclient.access.b.T.cn(var2, -1194127704);
               break;
            case 1769158428:
               if (!H) {
                  var2 = -1861296560 - (664512307);
               } else {
                  var2 = -443525833;
                  var2 = com.nnpg.aliceclient.access.b.T.cl(var2, 1187202936);
               }
               break;
            case 1769158429:
               if ((G += 1) < (40)) {
                  var2 = 916083164 + (853075266);
               } else {
                  var2 = 519991424;
                  var2 = com.nnpg.aliceclient.access.b.T.cm(var2, -538145511);
               }
               break;
            case 1769158430:
               return;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void an() {
      int var6 = -1966872360;
      var6 = com.nnpg.aliceclient.access.b.T.bl(var6, -382364644);

      while (true) {
         switch (var6) {
            case -2051799283:
               lo.D(Double.longBitsToDouble(Long.parseUnsignedLong("65jcjeibsmojb", 32) ^ 2507822696487412331L), 100);
            case -2051799284:
            default:
               y = -2147483648;
               z = Integer.MAX_VALUE;
               if (x == null) {
                  var6 = 2039162568;
                  var6 = com.nnpg.aliceclient.access.b.T.bh(var6, -157152896);
               } else {
                  var6 = (-198403260) * -1659960925
                     + 1127254627
                     - (-514242145)
                     + -1072233594
                     + -238574984;
               }
               break;
            case -2051799282:
               label84: {
                  label83: {
                     label82: {
                        label81: {
                           Object var3;
                           Object var4;
                           label80: {
                              label79: {
                                 try {
                                    Class var0 = x.getClass();
                                    Method var1 = var0.getMethod("getLayerMin");
                                    Method var2 = var0.getMethod("getLayerMax");
                                    var3 = var1.invoke(x);
                                    var4 = var2.invoke(x);
                                    if (!(var3 instanceof Integer)) {
                                       break label79;
                                    }
                                 } catch (ReflectiveOperationException | RuntimeException var10) {
                                    var6 = -476691422;
                                    var6 = com.nnpg.aliceclient.access.b.T.bk(var6, -1468415574);
                                    switch (var6) {
                                       case -77617730:
                                          break label81;
                                       case -77617729:
                                       default:
                                          break label82;
                                    }
                                 }

                                 var6 = Math.max(
                                       (2045787060) * (-1789650969) + 2078722256,
                                       1967433015
                                    )
                                    + (-1762907818);
                                 break label80;
                              }

                              var6 = (Math.max(-576853148, 898327377) - 1742780875)
                                       * 1369958435
                                    - (129527411)
                                 ^ -1332158383;
                           }

                           label73:
                           while (true) {
                              switch (var6) {
                                 case 204525196:
                                    try {
                                       Integer var11 = (Integer)var4;
                                       z = var11;
                                    } catch (ReflectiveOperationException | RuntimeException var7) {
                                       var6 = -476691422;
                                       var6 = com.nnpg.aliceclient.access.b.T.bk(var6, -1468415574);
                                       switch (var6) {
                                          case -77617730:
                                             break label73;
                                          case -77617729:
                                          default:
                                             break label82;
                                       }
                                    }

                                    var6 = -2010988175;
                                    var6 = com.nnpg.aliceclient.access.b.T.bi(var6, 1237081414);
                                    break;
                                 case 204525197:
                                 default:
                                    try {
                                       Integer var5 = (Integer)var3;
                                       y = var5;
                                    } catch (ReflectiveOperationException | RuntimeException var8) {
                                       var6 = -476691422;
                                       var6 = com.nnpg.aliceclient.access.b.T.bk(var6, -1468415574);
                                       switch (var6) {
                                          case -77617730:
                                             break label73;
                                          case -77617729:
                                          default:
                                             break label82;
                                       }
                                    }

                                    var6 = (Math.max(-576853148, 898327377) - (1742780875))
                                             * 1369958435
                                          - 129527411
                                       ^ -1332158383;
                                    break;
                                 case 204525198:
                                    label70: {
                                       try {
                                          if (!(var4 instanceof Integer)) {
                                             break label70;
                                          }
                                       } catch (ReflectiveOperationException | RuntimeException var9) {
                                          var6 = -476691422;
                                          var6 = com.nnpg.aliceclient.access.b.T.bk(var6, -1468415574);
                                          switch (var6) {
                                             case -77617730:
                                                break label73;
                                             case -77617729:
                                             default:
                                                break label82;
                                          }
                                       }

                                       var6 = 1540386454 * 975611417 + -2032353818;
                                       break;
                                    }

                                    var6 = Math.max(
                                          (-2010988175) * (-2089696871) - (627079527),
                                          -723758594
                                       )
                                       - -928283793;
                                    break;
                                 case 204525199:
                                    break label83;
                                 case 204525200:
                                    ln.l(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8qlfldhbe94fs", 32) ^ -3642860777902927364L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("biav9o4d9hi7c", 32) ^ -472057995336300308L)
                                    );
                                    cb.b(Double.longBitsToDouble(Long.parseUnsignedLong("8a5vmk94nitk2", 32) ^ -4974236086529591678L), 0.0);
                                    break label83;
                              }
                           }
                        }

                        com.nnpg.aliceclient.access.b.O.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("4mvc19bl0i5fv", 32) ^ 802908792332817919L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5okir3gm5jg4i", 32) ^ 6652479776140935314L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("86vldufbrmedd", 32) ^ -4855252085450786387L),
                           Float.intBitsToFloat(1097859072),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5kbkg8ma7fudq", 32) ^ 6498289940860238266L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9kfb09e20fija", 32) ^ -2720912722407994774L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("819urk3fnqrek", 32) ^ -4564438213325918764L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8ebmuckb96jh7", 32) ^ -8705776503908774361L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("eqf7tqd9a8g6m", 32) ^ -3252445746801917738L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3pe78k0g41pts", 32) ^ 236694754870486972L),
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("7r9virfbt7f26", 32) ^ 9054472601884408902L)
                        );
                        ue.c(-1);
                     }

                     var6 = (-898223745) * 2101061033 ^ 1437832022;
                     break label84;
                  }

                  var6 = -898223745;
                  var6 = com.nnpg.aliceclient.access.b.T.bj(var6, 2012200164);
               }

               switch (var6) {
                  case 344003712:
                     jn.J(Long.parseUnsignedLong("7o3f0ndmv8q0s", 32) ^ 8939047931008542749L, Long.parseUnsignedLong("c65mqq9i2peaq", 32) ^ -4389080189667329701L);
                     ua.z(Long.parseUnsignedLong("dnb46n9bi14l2", 32) ^ -2617569148525309277L, Long.parseUnsignedLong("66r6b35rpras2", 32) ^ 7164324417481059202L);
                  case 344003713:
                  default:
                     return;
               }
            case -2051799281:
               return;
         }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u(
         "֫ݳݑֱщ҆܌ګּҗݦޥٝߊޝӞލӫզӺҗӣЌѮ؍۪ۘ\u07b2ݻצ\u05eeׅٲڅֶ֑ݜܓ֩փЗҿҙҎ֎ӔѝҧݷوטٹѺӳٝЏӵ֘ѯԿۄфڄܘԃސҾفЉټՂإݰܰ߄ю\u06ddӱٵݤ۶֭חݓޜѦߢހݲߖдЋԘ֕ڙԋܵޢܔ؉֢֦ܓމۅ\u05faУ",
         var10000,
         0,
         1,
         -453504073
      );
      _s = var10000;
      M = _s[0];
}

}
