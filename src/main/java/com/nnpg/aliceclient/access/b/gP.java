package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.mixins.ClientPlayerInteractionManagerAccessor;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.Rotations;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.OperatorBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;

public final class gP {
   private static final int a = 600;
   private static final int b = 60;
   public static final long c = 200L;
   private long d;
   private static final int e = 8;
   private volatile ClientWorld f;
   private ClientPlayerEntity g;
   private BlockPos h;
   private BlockState i;
   private boolean j;
   private BooleanSupplier k;
   private volatile uo l;
   private final Map<BlockPos, uo> m = new LinkedHashMap<>();
   private volatile Set<BlockPos> n = Set.of();
   private int o;
   private int p;
   private float q;
   private int r = -1;
   private int s = -1;
   private long t;
   private boolean u;
   private boolean v;
   private boolean w;
   private boolean x;
   private String y;
   private static volatile oN z;
public static void a(oN var0) {
      z = var0;
   }

   public static boolean b(BlockState var0, BlockState var1, ItemStack var2) {
      int var4 = 922795293;
      var4 = M.cq(var4, -396933029);

      while (true) {
         switch (var4) {
            case -1607279420:
            default:
               oN var3 = z;
               if (var3 != null) {
                  var4 = -1609725719;
                  var4 = M.cm(var4, -999094527);
               } else {
                  var4 = Math.max((-1433570006) + (-1955222870), 1955360114)
                        * 1569667943
                     - (-1649731069)
                     - -1666987913;
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case -1810338718:
                        ow.x(-2583, 2);
                        as.w(1);
                        return fh.e();
                     case -1810338717:
                     default:
                        if (var3.refuses(var0, var1, var2)) {
                           var4 = -2062814197;
                           var4 = M.co(var4, -471074074);
                        } else {
                           var4 = -1433570006;
                           var4 = M.cn(var4, -728164649);
                        }
                        continue;
                     case -1810338716:
                        var10000 = 0;
                        var4 = -102008005;
                        var4 = M.cp(var4, 171534069);
                        break;
                     case -1810338715:
                        var10000 = 1;
                        var4 = -102008005 + (1517726075) + (-1937845328);
                  }

                  while (true) {
                     switch (var4) {
                        case -522127259:
                           iC.i(
                              2,
                              1,
                              2,
                              1,
                              1000,
                              10
                           );
                           var4 = Math.max(
                                 Math.max(-429368828, -1947641973) + (2025342811),
                                 -450375271
                              )
                              - 1097475340;
                           break;
                        case -522127258:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }
            case -1607279419:
               bX.w(Long.parseUnsignedLong("7cb075vuoc7t1", 32) ^ 8515188898149048227L, -6, 2);
               var4 = 1547975983;
               var4 = M.cl(var4, 1469339141);
         }
      }
   }

   public static boolean c() {
      int var1 = 325595449 / (5) / (16) ^ 343136175;
      switch (var1) {
         case 340643224:
         default:
            boolean var10000;
            try {
               var10000 = BuildRepairBridge.isReady();
            } catch (LinkageError var2) {
               var1 = 146876178;
               var1 = M.aJ(var1, -1813515507);
               switch (var1) {
                  case -248249352:
                  default:
                     break;
                  case -248249351:
                     hu.f();
               }

               ReportOnce.report("AutoBuild repair bridge probe", var2);
               return (boolean)(0);
            }

            var1 = 511785782;
            var1 = M.aI(var1, -1587251376);
            switch (var1) {
               case -1388288975:
               default:
                  return var10000;
               case -1388288974:
                  throw null;
            }
         case 340643225:
            return (boolean)((int)1658608828L ^ true);
      }
   }

   public static boolean d(MinecraftClient var0, BlockPos var1) {
      int var2 = -2102174573;
      var2 = M.W(var2, 2100638675);

      while (true) {
         int var10000;
         switch (var2) {
            case -2000105418:
               if (hY.s(var0, var1, var0.player.getEyePos(), var0.player.getBlockInteractionRange()) != null) {
                  var2 = -1036399367;
                  var2 = M.V(var2, 20092103);
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - (-511629891);
               }
               continue;
            case -2000105417:
               var10000 = 0;
               var2 = -1490850361 + (780593450) + 1849704889 + 151590139;
               break;
            case -2000105416:
               if (nY.i(qY.l(var1), var0.world, var1) == SchematicWork.BREAK_REPLACE) {
                  var2 = Math.max(
                        850358307 / (5) + -441096250, -554748731
                     )
                     ^ 1729146378;
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - (-511629891);
               }
               continue;
            case -2000105415:
               if (B(var0, var1)) {
                  var2 = 645647836;
                  var2 = M.U(var2, 2085842628);
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - (-511629891);
               }
               continue;
            case -2000105414:
            default:
               if (var0 != null) {
                  var2 = Math.max(
                        1324413784 / (8), -1801878974
                     )
                     ^ -2129211818;
               } else {
                  var2 = -1458829622;
                  var2 = M.O(var2, -23177487);
               }
               continue;
            case -2000105413:
               if (var0.world != null) {
                  var2 = 2087110136 - -1652521504 - 1444769753;
               } else {
                  var2 = -1458829622;
                  var2 = M.Q(var2, 2128758926);
               }
               continue;
            case -2000105412:
               if (!tW.a(var0)) {
                  var2 = -222950341;
                  var2 = M.S(var2, 884208095);
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - (-511629891);
               }
               continue;
            case -2000105411:
               if (var0.player != null) {
                  var2 = (1613399569 * (929788231) ^ -166318414) - (-1251169425)
                     ^ -1454373459;
               } else {
                  var2 = -1458829622;
                  var2 = M.P(var2, -560362488);
               }
               continue;
            case -2000105410:
               var10000 = 1;
               var2 = (-1490850361) + 780593450 + 1849704889 + (151590139);
               break;
            case -2000105409:
               if (var0.interactionManager != null) {
                  var2 = -2086102000;
                  var2 = M.R(var2, -1410675987);
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - -511629891;
               }
               continue;
            case -2000105408:
               return (boolean)((int)35584630L ^ true);
            case -2000105407:
               if (var1 != null) {
                  var2 = 156674690;
                  var2 = M.T(var2, 990106915);
               } else {
                  var2 = (-1458829622 ^ 1104414505 ^ -2104364009) - -511629891;
               }
               continue;
         }

         while (true) {
            switch (var2) {
               case 1291038116:
                  G.d(8);
                  uL.s(Float.intBitsToFloat(-1051721728), Float.intBitsToFloat(-1061158912));
                  var2 = 2027277768;
                  var2 = M.N(var2, -628854009);
                  break;
               case 1291038117:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public boolean e(MinecraftClient var1, BlockPos var2, BlockState var3) {
      return this.h(var1, var2, var3, (boolean)(0), null);
   }

   public boolean f(MinecraftClient var1, BlockPos var2, BlockState var3, BooleanSupplier var4) {
      return this.h(var1, var2, var3, (boolean)((int)281609808L ^ true), var4);
   }

   public static boolean g(MinecraftClient var0, BlockPos var1, BlockState var2, BooleanSupplier var3) {
      int var4 = 1895292485;
      var4 = M.at(var4, -1528792932);

      int var10000;
      label60:
      while (true) {
         switch (var4) {
            case -1612851437:
               if (var0.player != null) {
                  var4 = Math.max(-1427447923, -189096666) - (1244424305) - 179330463;
               } else {
                  var4 = (-2091899465 + -1201270217 + 1372278452 ^ 1154805767)
                     + -1324315374
                     + 628609888;
               }
               break;
            case -1612851436:
               gD.ab(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1073741824));
               uL.o(
                  -11263,
                  -1,
                  2,
                  1,
                  -8,
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1094713344),
                  Float.intBitsToFloat(1120403456)
               );
               var4 = -978307492;
               var4 = M.ag(var4, 1217969412);
               break;
            case -1612851435:
               if (x(var0, var1, var2, var3)) {
                  var4 = Math.max(
                        Math.max((1202174294) - -1808573233, -1738343386)
                           ^ -1218694971,
                        127992328
                     )
                     - 1740843758;
               } else {
                  var4 = -2091899465;
                  var4 = M.ao(var4, -1014669159);
               }
               break;
            case -1612851434:
               if (var0.world != null) {
                  var4 = -1799321909 * -387224735 ^ 377437426;
               } else {
                  var4 = -2091899465;
                  var4 = M.ai(var4, -1109018539);
               }
               break;
            case -1612851433:
               var10000 = 0;
               var4 = 1150945757 - 2090361039 - (-464329082);
               break label60;
            case -1612851432:
               if (c()) {
                  var4 = 1567936468 - -1114179393;
               } else {
                  var4 = -2091899465;
                  var4 = M.an(var4, 1842334455);
               }
               break;
            case -1612851431:
               if (var0.interactionManager != null) {
                  var4 = -462396105;
                  var4 = M.ak(var4, -1867891543);
               } else {
                  var4 = -2091899465;
                  var4 = M.aj(var4, -1195125603);
               }
               break;
            case -1612851430:
               if (B(var0, var1)) {
                  var4 = 1778728453;
                  var4 = M.ap(var4, 904505163);
               } else {
                  var4 = ((-2091899465) + -1201270217 + (1372278452) ^ 1154805767)
                     + -1324315374
                     + (628609888);
               }
               break;
            case -1612851429:
               var10000 = 1;
               var4 = 1150945757;
               var4 = M.as(var4, 345358462);
               break label60;
            case -1612851428:
            default:
               if (var0 != null) {
                  var4 = (((-380428804) + -769114237) * (-1497625973) ^ 806551052)
                     + 250187546;
               } else {
                  var4 = -2091899465;
                  var4 = M.ah(var4, 972997962);
               }
               break;
            case -1612851427:
               if (hY.s(var0, var1, var0.player.getEyePos(), var0.player.getBlockInteractionRange()) != null) {
                  var4 = -2136433279;
                  var4 = M.ar(var4, 408631477);
               } else {
                  var4 = -2091899465;
                  var4 = M.aq(var4, 2044674813);
               }
               break;
            case -1612851426:
               if (!tW.a(var0)) {
                  var4 = 499851649;
                  var4 = M.am(var4, -1952575735);
               } else {
                  var4 = -2091899465;
                  var4 = M.al(var4, 1385606008);
               }
         }
      }

      switch (var4) {
         case -475086201:
            SlotUtils.pp$5e1649ef$survivalId(0);
            return (boolean)(0);
         case -475086200:
         default:
            return (boolean)var10000;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private boolean h(MinecraftClient var1, BlockPos var2, BlockState var3, boolean var4, BooleanSupplier var5) {
      int var7 = (
            (228711966 + (781511151) ^ 942764711) * -1922148025
               ^ 1538144119
         )
         + (-287520721);

      LinkageError var10000;
      label162:
      while (true) {
         label156:
         switch (var7) {
            case -308760456:
               return (boolean)((int)-1945599375L ^ true);
            case -308760455:
               return (boolean)(0);
            case -308760454:
               if (var4) {
                  var7 = -61152959;
                  var7 = M.ed(var7, 1488267315);
               } else {
                  var7 = -1976763730;
                  var7 = M.ec(var7, -1373498986);
               }
               continue;
            case -308760453:
               if (var3 == null) {
                  var7 = 978334183 * (1319300179) ^ 565678435;
               } else {
                  var7 = -2125139643;
                  var7 = M.eb(var7, 1050502712);
               }
               continue;
            case -308760452:
               if (!tW.a(var1)) {
                  var7 = -360027304;
                  var7 = M.dZ(var7, 1784924586);
               } else {
                  var7 = (978334183) * 1319300179 ^ 565678435;
               }
               continue;
            case -308760451:
               if (!x(var1, var2, var3, var5)) {
                  var7 = (Math.max(-1977943745, -1877142413) ^ -1670331545)
                     - (517285531);
               } else {
                  var7 = -1045838598;
                  var7 = M.ee(var7, -762162606);
               }
               continue;
            case -308760450:
               if (var2 != null) {
                  var7 = 1789839038;
                  var7 = M.dU(var7, 1573408097);
               } else {
                  var7 = ((1489443238) - (-948965832) ^ 43827762)
                     + 500432783
                     + 1006159777;
               }
               continue;
            case -308760449:
               if (this.n() == null) {
                  var7 = 1675638288;
                  var7 = M.dS(var7, -1894288232);
               } else {
                  var7 = (978334183) * 1319300179 ^ 565678435;
               }
               continue;
            case -308760448:
            default:
               if (c()) {
                  var7 = -1251746942;
                  var7 = M.dR(var7, 720410477);
               } else {
                  var7 = 978334183;
                  var7 = M.dQ(var7, 1667823391);
               }
               continue;
            case -308760447:
               if (this.m.size() < (8)) {
                  var7 = 624360632 / (16) * 1944827957 - (1449155721);
               } else {
                  var7 = 978334183;
                  var7 = M.dT(var7, 232228069);
               }
               continue;
            case -308760446:
               if (nY.i(var3, var1.world, var2) != SchematicWork.BREAK_REPLACE) {
                  var7 = Math.max(
                        Math.max(Math.max(1457197186, -220896985), -431677642)
                           * (880254811),
                        786866353
                     )
                     ^ -1015148488;
               } else {
                  var7 = -1045838598;
                  var7 = M.eg(var7, -391001032);
               }
               continue;
            case -308760445:
               label154: {
                  try {
                     if (BuildRepairBridge.install(
                        this,
                        () -> (boolean)(this.h != null && var1.world == this.f && var1.player == this.g && !tW.a(var1)
                           ? 1
                           : 0),
                        var2x -> (boolean)(!this.v || this.h == null || !this.h.equals(var2x) || this.j && !x(var1, this.h, this.i, this.k)
                           ? 0
                           : 1)
                     )) {
                        break label154;
                     }
                  } catch (LinkageError var9) {
                     var10000 = var9;
                     var7 = (-668679173 / 8 ^ -989766982) + (-1485991164)
                        ^ 847551586
                        ^ 2114748856;
                     switch (var7) {
                        case -1443149597:
                           break label156;
                        case -1443149596:
                        default:
                           break label162;
                     }
                  }

                  var7 = -1823701786;
                  var7 = M.ek(var7, -1931971571);
                  continue;
               }

               var7 = (-90331246 + -354519006) / 8
                  + -253154157;
               continue;
            case -308760444:
               if (y(var3, var2)) {
                  var7 = -1611092660;
                  var7 = M.ef(var7, -691654479);
               } else {
                  var7 = Math.max(
                        Math.max(Math.max(1457197186, -220896985), -431677642) * 880254811,
                        786866353
                     )
                     ^ -1015148488;
               }
               continue;
            case -308760443:
               if (var1.interactionManager != null) {
                  var7 = Math.max(1485444341 + 1536675103, 1450110392)
                        * (-1454245191)
                        * (274636239)
                     + (1244657908);
               } else {
                  var7 = 978334183;
                  var7 = M.dY(var7, 989048397);
               }
               continue;
            case -308760442:
               return (boolean)(0);
            case -308760441:
               return (boolean)((int)-122158808L ^ true);
            case -308760440:
               var1.interactionManager.cancelBlockBreaking();
               this.f = var1.world;
               this.g = var1.player;
               this.h = var2.toImmutable();
               this.i = var3;
               this.j = var4;
               if (var4) {
                  var7 = (1393019134 - (-1388005064)) / (16) - (-681421870);
               } else {
                  var7 = ((1543868512) + -978205247 ^ -1614274528) / (10)
                     ^ -611649461;
               }

               BooleanSupplier var10001;
               switch (var7) {
                  case 586800427:
                  default:
                     var10001 = var5;
                     var7 = (
                           (-2145848198) / (14) * (-1562527271)
                              ^ -1833575951
                        )
                        + 997811489;
                     break;
                  case 586800428:
                     var10001 = null;
                     var7 = -2145848198;
                     var7 = M.ei(var7, -882732808);
                     break;
                  case 586800429:
                     return (boolean)((int)-523833522L ^ true);
               }

               switch (var7) {
                  case 593165425:
                  default:
                     this.k = var10001;
                     this.p = this.o;
                     this.q = Float.intBitsToFloat(0);
                     this.x = (boolean)(0);
                     this.y = null;
                     this.w = (boolean)(0);
                     this.t = this.t + (Long.parseUnsignedLong("ae1o0ai256pit", 32) ^ -6411155181541300644L);
                     var7 = 1587489435;
                     var7 = M.ej(var7, -34070633);
                     continue;
                  case 593165426:
                     hu.g();
                     aG.e(Double.longBitsToDouble(Long.parseUnsignedLong("cj82939rjmts0", 32) ^ -697977564224063616L));
                     return (boolean)((int)246811975L ^ true);
               }
            case -308760439:
               return (boolean)(0);
            case -308760438:
               var7 = (-1089732220) * (-346363631) / 15 ^ -387388940;
               continue;
            case -308760437:
               if (!this.m.containsKey(var2)) {
                  var7 = (1489443238 - (-948965832) ^ 43827762)
                     + (500432783)
                     + 1006159777;
               } else {
                  var7 = (978334183) * (1319300179) ^ 565678435;
               }
               continue;
            case -308760436:
               if (var1 != null) {
                  var7 = 1877495008;
                  var7 = M.dW(var7, 1512044249);
               } else {
                  var7 = 978334183;
                  var7 = M.dV(var7, -1170526750);
               }
               continue;
            case -308760435:
               if (var2 != null) {
                  var7 = -1900496216;
                  var7 = M.ea(var7, -68458893);
               } else {
                  var7 = 978334183 * 1319300179 ^ 565678435;
               }
               continue;
            case -308760434:
               if (!B(var1, var2)) {
                  var7 = ((1317379442) * 938376329 / (8) ^ 1373078636)
                     - -1799662248
                     + -542868829;
               } else {
                  var7 = 448060481;
                  var7 = M.eh(var7, -1166236847);
               }
               continue;
            case -308760433:
               if (var1.player != null) {
                  var7 = Math.max(972707586, 703177695) ^ -731715694;
               } else {
                  var7 = (978334183) * (1319300179) ^ 565678435;
               }
               continue;
            case -308760432:
               if (var1.world != null) {
                  var7 = 465113294;
                  var7 = M.dX(var7, 1227200056);
               } else {
                  var7 = (978334183) * 1319300179 ^ 565678435;
               }
               continue;
            case -308760431:
               return (boolean)(1);
            case -308760430:
               label149: {
                  try {
                     this.D(var1);
                     var37 = 0;
                  } catch (LinkageError var8) {
                     var10000 = var8;
                     var7 = (-668679173 / 8 ^ -989766982) + (-1485991164)
                        ^ 847551586
                        ^ 2114748856;
                     switch (var7) {
                        case -1443149597:
                           break label149;
                        case -1443149596:
                        default:
                           break label162;
                     }
                  }

                  var7 = -392405230;
                  var7 = M.el(var7, -1972388933);
                  switch (var7) {
                     case -1891876986:
                        aq.g(2);
                        ey.C(31);
                     case -1891876985:
                     default:
                        return (boolean)var37;
                  }
               }
         }

         dt.s(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(-1050673152));
         nV.g(
            (boolean)((int)-1848511460L ^ true),
            (boolean)((int)1078149809L ^ true),
            (boolean)((int)1647839208L ^ true),
            (boolean)(0),
            (boolean)((int)1242912150L ^ true),
            (boolean)(0)
         );
         return (boolean)(0);
      }

      LinkageError var6 = var10000;
      ReportOnce.report("AutoBuild repair hook install", var6);
      this.D(var1);
      return (boolean)((int)-835621494L ^ true);
   }

   public I i(MinecraftClient var1, BooleanSupplier var2) {
      int var9 = 1855036100;
      var9 = M.bC(var9, -55702328);

      while (true) {
         int var10000;
         switch (var9) {
            case 1353506622:
               if (z(var1, this.l)) {
                  var9 = Math.max(-1783941987, -950417047)
                        * (158453895)
                        / (3)
                     - (-1821356672);
               } else {
                  var9 = Math.max(1304946430, -83476452)
                     + (-1297102943)
                     - (-1345663143);
               }
               continue;
            case 1353506623:
               var10000 = 0;
               var9 = -1004011868;
               var9 = M.bh(var9, 1722506394);
               break;
            case 1353506624:
               if (this.l != null) {
                  var9 = (-884951808 * 662120295 + (-895989156))
                        * -464971683
                        * (2093935339)
                     + 1472255517;
               } else {
                  var9 = -1918562149;
                  var9 = M.bf(var9, 389442705);
               }
               continue;
            case 1353506625:
               this.D(var1);
               if (bi.a()) {
                  var9 = (525191958) + (-1113730767) - (-50923419) - -1891122024;
               } else {
                  var9 = Math.max(-742849121, 1195922573)
                     + (-5047323)
                     - (2112560125)
                     - (2019775799);
               }
               continue;
            case 1353506626:
               this.E();
               this.y = "doi world/nguoi choi";
               return I.d;
            case 1353506627:
            default:
               this.o += 1;
               if (var1 != null) {
                  var9 = -755996279 / (3) * 761861373 - 2106712134 ^ -2050139032;
               } else {
                  var9 = (
                        (-359789039 / (3) + (-516102745)) / (13)
                           ^ 270503519
                     )
                     + (1671554336);
               }
               continue;
            case 1353506628:
               if (this.h == null) {
                  var9 = 858589030;
                  var9 = M.bs(var9, -866953657);
               } else {
                  var9 = -791771702;
                  var9 = M.br(var9, -1263268938);
               }
               continue;
            case 1353506629:
               boolean var3 = bi.r(this.o, this.p);
               if (!this.x) {
                  var9 = -1938588472;
                  var9 = M.bu(var9, -271300921);
               } else {
                  var9 = -1289035221;
                  var9 = M.bt(var9, 400722838);
               }

               while (true) {
                  switch (var9) {
                     case -1615330890:
                        this.D(var1);
                        return I.d;
                     case -1615330889:
                        if (this.y == null) {
                           var9 = -292417207;
                           var9 = M.bw(var9, 1378850059);
                        } else {
                           var9 = Math.max(356101725 ^ -1375179672, 1019939280)
                              ^ 1658609103
                              ^ -1045473879;
                        }
                        break;
                     case -1615330888:
                        this.y = "khong giu duoc slot cong cu";
                        var9 = 1560835696;
                        var9 = M.bA(var9, 635151672);
                        break;
                     case -1615330887:
                        if (!this.w(var1, var2)) {
                           var9 = Math.max(
                                 Math.max(-1289035221 * -1778405427, -1969088573)
                                    + 1011937606,
                                 -594092459
                              )
                              ^ -912231678;
                        } else {
                           var9 = Math.max((1473437064) * -1174472527, 1016981031)
                                 / 6
                                 / (4)
                              ^ -1656842755;
                        }
                        break;
                     case -1615330886:
                        if (this.y == null) {
                           var9 = 1284355592 ^ -1464796727 ^ 2072333945;
                        } else {
                           var9 = 1560835696;
                           var9 = M.bz(var9, -956203551);
                        }
                        break;
                     case -1615330885:
                        if (var3) {
                           var9 = 848822119 / 16
                                 - (-183115096)
                              ^ 960640708;
                        } else {
                           var9 = Math.max(-695613376, 1944074991) + (-1015975783);
                        }

                        String var10001;
                        switch (var9) {
                           case 928099208:
                              var10001 = "mat quyen pha (lease)";
                              var9 = -1644592835 * (1908690143) - (1082201533);
                              break;
                           case 928099209:
                              throw null;
                           case 928099210:
                           default:
                              var10001 = "khong tien trien 30s";
                              var9 = (-1644592835) * (1908690143) - (1082201533);
                        }

                        switch (var9) {
                           case 1307089510:
                           default:
                              this.y = var10001;
                              var9 = 356101725;
                              var9 = M.bx(var9, -2080525518);
                              continue;
                           case 1307089511:
                              return null;
                        }
                     case -1615330884:
                        if (!this.C(var1)) {
                           var9 = ((-210216901) - 1422060565) * (555326051)
                              - (2040359195)
                              + (543669283);
                        } else {
                           var9 = -792775632;
                           var9 = M.by(var9, 1604388205);
                        }
                        break;
                     case -1615330883:
                     default:
                        if (!var3) {
                           var9 = 1137115090 * (-103763339) / 11 - (1792939008);
                        } else {
                           var9 = -1289035221;
                           var9 = M.bv(var9, 744629971);
                        }
                        break;
                     case -1615330882:
                        pq.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8sehpgpgvudm1", 32) ^ -3574950429869525311L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e5bgnqrdq0son", 32) ^ -2495530931941510377L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d08lsc86j2bpd", 32) ^ 8057709812633382701L)
                        );
                        ai.z(
                           8,
                           10,
                           255,
                           100,
                           1
                        );
                        return null;
                     case -1615330881:
                        this.D(var1);
                        return I.d;
                     case -1615330880:
                        BlockHitResult var4 = hY.s(var1, this.h, var1.player.getEyePos(), var1.player.getBlockInteractionRange());
                        if (var4 == null) {
                           var9 = Math.max(-813795785, 401566570)
                              - (212856933)
                              + 1809777027;
                        } else {
                           var9 = 2022386077;
                           var9 = M.bB(var9, -1430767778);
                        }

                        while (true) {
                           switch (var9) {
                              case 1998486661:
                                 if (this.u) {
                                    var9 = (
                                          (506948091) / 4
                                                + (1890952254)
                                                + -131386962
                                             ^ -808064438
                                       )
                                       + -1218239897;
                                 } else {
                                    var9 = Math.max(244064116, -125535622) - -1754422546;
                                 }
                                 break;
                              case 1998486662:
                                 BlockPos var5 = this.h;
                                 long var6 = this.t = this.t + (Long.parseUnsignedLong("2lr37irodaop6", 32) ^ 3092960942079959847L);
                                 this.u = (boolean)(1);
                                 Rotations.rotate(
                                    Rotations.getYaw(var4.getPos()),
                                    Rotations.getPitch(var4.getPos()),
                                    100,
                                    () -> {
                                       if (var6 == this.t) {
                                          this.u = (boolean)(0);
                                          if (var5.equals(this.h) && this.w(var1, var2) && var1.player.getInventory().getSelectedSlot() == this.s) {
                                             BlockHitResult var7x = hY.s(var1, var5, var1.player.getEyePos(), var1.player.getBlockInteractionRange());
                                             if (var7x == null) {
                                                this.l("khong nhin thay/ngoai tam");
                                             } else {
                                                int var8x = bi.a()
                                                   ? bi.s(
                                                      var7x.getSide().ordinal(),
                                                      var4.getSide().ordinal(),
                                                      var7x.getPos().x,
                                                      var7x.getPos().y,
                                                      var7x.getPos().z,
                                                      var4.getPos().x,
                                                      var4.getPos().y,
                                                      var4.getPos().z
                                                   )
                                                   : (
                                                      var7x.getSide() == var4.getSide()
                                                            && !(
                                                               var7x.getPos().squaredDistanceTo(var4.getPos())
                                                                  > Double.longBitsToDouble(Long.parseUnsignedLong("2e4n7t3tmp3tf", 32) ^ 1847075215744000546L)
                                                            )
                                                         ? 0
                                                         : 1
                                                   );
                                                if (var8x == 0) {
                                                   BlockState var9x = var1.world.getBlockState(var5);
                                                   ItemStack var10x = var1.player.getMainHandStack();
                                                   if (!var10x.canMine(var9x, var1.world, var5, var1.player)) {
                                                      this.l("tay/cong cu khong duoc phep pha");
                                                   } else {
                                                      this.v = (boolean)(1);
                                                      boolean var13x = false /* VF: Semaphore variable */;

                                                      try {
                                                         var13x = true;
                                                         if (var1.interactionManager.updateBlockBreakingProgress(var5, var7x.getSide())) {
                                                            var1.world.spawnBlockBreakingParticle(var5, var7x.getSide());
                                                            var1.player.swingHand(Hand.MAIN_HAND);
                                                         } else if (!this.w || !var1.world.getBlockState(var5).isReplaceable()) {
                                                            this.l("vanilla tu choi pha");
                                                         }

                                                         if (this.w
                                                            && this.l == null
                                                            && (this.j ? var1.world.getBlockState(var5).isAir() : A(nY.i(this.i, var1.world, var5)))) {
                                                            this.l = new uo(var5, this.i, this.o, this.j);
                                                         }

                                                         this.j(var1);
                                                         var13x = false;
                                                      } finally {
                                                         if (var13x) {
                                                            this.v = (boolean)(0);
                                                         }
                                                      }

                                                      this.v = (boolean)(0);
                                                   }
                                                }
                                             }
                                          } else {
                                             this.l(!var5.equals(this.h) ? "doi muc tieu" : (!this.w(var1, var2) ? "mat quyen pha (lease)" : "slot cong cu bi doi"));
                                          }
                                       }
                                    }
                                 );
                                 return I.a;
                              case 1998486663:
                                 return I.a;
                              case 1998486664:
                              default:
                                 this.y = "khong nhin thay/ngoai tam";
                                 this.D(var1);
                                 return I.d;
                              case 1998486665:
                                 return null;
                           }
                        }
                  }
               }
            case 1353506630:
               if (this.o - this.l.c >= (60)) {
                  var9 = -1554536924;
                  var9 = M.bq(var9, -2064548448);
               } else {
                  var9 = 2007120519;
                  var9 = M.bp(var9, 1367018531);
               }
               continue;
            case 1353506631:
               if (var1.world == this.f) {
                  var9 = -1126437828;
                  var9 = M.be(var9, -280751361);
               } else {
                  var9 = -359789039;
                  var9 = M.bd(var9, -558528895);
               }
               continue;
            case 1353506632:
               return I.b;
            case 1353506633:
               throw null;
            case 1353506634:
               if (this.l.e != null) {
                  var9 = -1181194941 * (240850501) + (-1995124163);
               } else {
                  var9 = 1577633631;
                  var9 = M.bg(var9, -2127334427);
               }
               continue;
            case 1353506635:
               this.s(var1, this.l);
               this.l = null;
               return I.c;
            case 1353506636:
               var10000 = 1;
               var9 = Math.max(-1004011868, -125564914) * (1220574781) - (464589678)
                  ^ 401757555;
               break;
            case 1353506637:
               return I.d;
            case 1353506638:
               this.s(var1, this.l);
               this.l = null;
               this.y = "server khong xac nhan da pha";
               return I.d;
            case 1353506639:
               if (var1.player != this.g) {
                  var9 = (
                        (-359789039 / 3 + -516102745) / (13)
                           ^ 270503519
                     )
                     + (1671554336);
               } else {
                  var9 = 1035898111 - (-1060075721) + (1459166236)
                     ^ -2092171612;
               }
               continue;
         }

         int var7;
         int var10;
         boolean var11;
         int var12;
         int var13;
         switch (var9) {
            case 97119898:
               throw null;
            case 97119899:
            default:
               var10 = var10000;
               var11 = false;
               var12 = 0;
               var13 = 0;
               var7 = -1;
               if (var10 != 0) {
                  var9 = -1326211257;
                  var9 = M.bj(var9, 1894255507);
               } else {
                  var9 = 1864499814;
                  var9 = M.bi(var9, 278708874);
               }
         }

         while (true) {
            switch (var9) {
               case 1956604055:
                  throw null;
               case 1956604056:
                  var13 = var1.world.getBlockState(this.l.a).isAir();
                  var9 = 1864499814;
                  var9 = M.bn(var9, 1541308997);
                  break;
               case 1956604057:
                  int var8 = bi.p(this.o, this.l.c, (boolean)var10, this.l.d, var11, (boolean)var12, (boolean)var13, var7);
                  if (var8 == (1)) {
                     var9 = 1675448976;
                     var9 = M.bo(var9, -643738844);
                  } else {
                     var9 = Math.max(1035843047, 1104880038)
                        - -396404553
                        + -77276796
                        - (-798037630);
                  }

                  while (true) {
                     switch (var9) {
                        case -2072921871:
                           if (var8 == 2) {
                              var9 = 1491468046
                                    / 12
                                    * (-2088275041)
                                 + (1126610173);
                           } else {
                              var9 = 592809019 * -867839463
                                 + (338141489);
                           }
                           break;
                        case -2072921870:
                           this.s(var1, this.l);
                           this.l = null;
                           this.y = "server khong xac nhan da pha";
                           return I.d;
                        case -2072921869:
                        default:
                           this.s(var1, this.l);
                           this.l = null;
                           return I.c;
                        case -2072921868:
                           return I.b;
                        case -2072921867:
                           bB.q(1, 10, (boolean)((int)-1587598332L ^ true));
                           tz.b();
                           var9 = -268367202 * -1662769989 ^ 742910547;
                     }
                  }
               case 1956604058:
               default:
                  if (this.l.d) {
                     var9 = -1679194558;
                     var9 = M.bk(var9, 1994664716);
                  } else {
                     var9 = (
                              1221004696 / (2)
                                 + 642453227
                           )
                           / (9)
                        + (1817386775);
                  }
                  break;
               case 1956604059:
                  var11 = this.l.e.isAir();
                  if (var11) {
                     var9 = (-1119136987) + (-944457536) + -292245255 - -17476542;
                  } else {
                     var9 = 1864499814;
                     var9 = M.bl(var9, 1021530233);
                  }
                  break;
               case 1956604060:
                  var12 = var1.world.isPosLoaded(this.l.a);
                  if (var12 != 0) {
                     var9 = -383945252;
                     var9 = M.bm(var9, -1077297347);
                  } else {
                     var9 = Math.max(
                           Math.max((1864499814) / (16), -1810111102)
                              ^ -80742312,
                           -877402955
                        )
                        ^ -1992118041;
                  }
                  break;
               case 1956604061:
                  var7 = SchematicWork.classify(this.l.b, this.l.e).ordinal();
                  var9 = Math.max(
                        Math.max(1864499814 / (16), -1810111102)
                           ^ -80742312,
                        -877402955
                     )
                     ^ -1992118041;
            }
         }
      }
   }

   private void j(MinecraftClient var1) {
      int var4 = 621840411;
      var4 = M.cN(var4, 2023989437);

      label59:
      while (true) {
         float var5;
         switch (var4) {
            case -1352464926:
               if (this.l == null) {
                  var4 = -656282739 ^ 1030812869 ^ 1257380526;
               } else {
                  var4 = -1596776239;
                  var4 = M.cI(var4, -858907440);
               }
               continue;
            case -1352464925:
               return;
            case -1352464924:
            default:
               if (this.w) {
                  var4 = ((-1680579760) * -190836173 - (1365703316)) * 2124701853
                     + -1808532894
                     + -1731928812;
               } else {
                  var4 = (-1596776239 ^ -1187014173 ^ -844375218)
                        * 1585523397
                        * 807572411
                     ^ -1805555705;
               }
               continue;
            case -1352464923:
               break label59;
            case -1352464922:
               ClientPlayerInteractionManager var3 = var1.interactionManager;
               if (!(var3 instanceof ClientPlayerInteractionManagerAccessor)) {
                  var4 = -1596776239;
                  var4 = M.cJ(var4, 799985227);
                  continue;
               }

               var4 = -2003299346;
               var4 = M.cK(var4, -2094035810);
               switch (var4) {
                  case 633591453:
                     ja.h(
                        Double.longBitsToDouble(Long.parseUnsignedLong("dv684no4i8nfl", 32) ^ -2334829717571215883L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("abd0dbe65te36", 32) ^ -1894874856367933338L)
                     );
                     sR.r(
                        0,
                        0,
                        1,
                        1,
                        1,
                        (boolean)(1),
                        10,
                        0,
                        0
                     );
                  case 633591454:
               }

               ClientPlayerInteractionManagerAccessor var2 = (ClientPlayerInteractionManagerAccessor)var3;
               if (!this.h.equals(var2.aliceclient$getBreakingPos())) {
                  var4 = (-1596776239 ^ -1187014173 ^ -844375218)
                        * 1585523397
                        * (807572411)
                     ^ -1805555705;
                  continue;
               }

               var4 = 2124993281;
               var4 = M.cL(var4, -1951360875);
               switch (var4) {
                  case 968092738:
                     ki.c(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(-1082130432));
                     sC.g();
                  case 968092737:
                  default:
                     var5 = var2.aliceclient$getBreakingProgress();
                     if (bi.q(var5, this.q)) {
                        var4 = -1050033691;
                        var4 = M.cM(var4, 1131794482);
                     } else {
                        var4 = (773201511 ^ 1861093435 ^ -103115359) - -1824530774;
                     }
               }
         }

         while (true) {
            switch (var4) {
               case 635610451:
                  return;
               case 635610452:
                  break label59;
               case 635610453:
               default:
                  this.q = var5;
                  this.p = this.o;
                  var4 = (773201511 ^ 1861093435 ^ -103115359) - -1824530774;
            }
         }
      }

      ai.d(
         Double.longBitsToDouble(Long.parseUnsignedLong("f6a4h08del03q", 32) ^ -5537016303624486790L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dqbv205ru7c0d", 32) ^ -2508537971487821811L),
         100,
         0,
         -1,
         0,
         1,
         8
      );
   }

   public void k(MinecraftClient var1) {
      int var2 = 839557900;
      var2 = M.ab(var2, 323937603);

      while (true) {
         switch (var2) {
            case 1297995960:
               if (var1.world == this.f) {
                  var2 = 537246717;
                  var2 = M.Z(var2, 808495307);
               } else {
                  var2 = 1154675915 - -1367084505 + (-1223764455);
               }
               break;
            case 1297995961:
               ow.f(
                  2,
                  13,
                  -4,
                  -3,
                  13,
                  Double.longBitsToDouble(Long.parseUnsignedLong("s2hqg5vfsb58", 32) ^ -5622116856962863960L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fmr7svmt1jnmh", 32) ^ -4941296524453093679L)
               );
            case 1297995963:
            default:
               if (var1 != null) {
                  var2 = -807719125;
                  var2 = M.Y(var2, 1655799053);
               } else {
                  var2 = 1154675915;
                  var2 = M.X(var2, 537638717);
               }
               break;
            case 1297995962:
               this.D(var1);
               return;
            case 1297995964:
               if (var1.player != this.g) {
                  var2 = 1154675915 - -1367084505 + -1223764455;
               } else {
                  var2 = -394211899;
                  var2 = M.aa(var2, 782162207);
               }
               break;
            case 1297995965:
               this.E();
               return;
         }
      }
   }

   private void l(String var1) {
      int var2 = 700694187;
      var2 = M.au(var2, 676914129);

      while (true) {
         switch (var2) {
            case 642586047:
               return;
            case 642586048:
               c();
               var2 = Math.max((-1649158567) / (11), -1179457336)
                  + -2014721670;
               break;
            case 642586049:
               this.y = var1;
               var2 = (1446238185) / (14) + (539283320);
               break;
            case 642586050:
            default:
               this.x = (boolean)(1);
               if (this.y == null) {
                  var2 = ((-862959187) * -406832427 + 1419008067) * -803706151
                     - 1235672403;
               } else {
                  var2 = (1446238185) / (14) + 539283320;
               }
         }
      }
   }

   public String m() {
      return this.y;
   }

   public BlockPos n() {
      int var1 = -314342539;
      var1 = M.u(var1, 27411842);

      while (true) {
         BlockPos var10000;
         switch (var1) {
            case 384694531:
               var10000 = this.h;
               var1 = 1428879662;
               var1 = M.t(var1, -881798138);
               break;
            case 384694532:
               var10000 = this.l.a;
               var1 = Math.max(1428879662, 1843458774) / (12)
                  - (645229106);
               break;
            case 384694533:
            default:
               if (this.l != null) {
                  var1 = (-264991640 + (-724294424)) / 3 ^ -88751585;
               } else {
                  var1 = 361753209;
                  var1 = M.s(var1, -55434889);
               }
               continue;
            case 384694534:
               bX.s(0, (boolean)(0));
               return null;
         }

         while (true) {
            switch (var1) {
               case -491607543:
                  dY.e(
                     Double.longBitsToDouble(Long.parseUnsignedLong("del29g90mh9uu", 32) ^ -1683139536937768994L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fb42s1ujg5nis", 32) ^ -3863987257987637668L),
                     -6
                  );
                  var1 = Math.max(640452745 * -357209723, -474257950) + 2115790416
                     ^ -2140754753;
                  break;
               case -491607542:
               default:
                  return var10000;
            }
         }
      }
   }

   public boolean o(BlockPos var1) {
      int var2 = 605361051 + 671914658;

      while (true) {
         int var10000;
         switch (var2) {
            case 1277275707:
               var10000 = 1;
               var2 = -652639124;
               var2 = M.bG(var2, 1909222572);
               break;
            case 1277275708:
               throw null;
            case 1277275709:
            default:
               if (var1 != null) {
                  var2 = 697715279;
                  var2 = M.bD(var2, -2093543197);
               } else {
                  var2 = (270090024) + -1471045262 + -1816736347;
               }
               continue;
            case 1277275710:
               if (this.n.contains(var1)) {
                  var2 = -1169777122 * 337378451
                     + -1981983836
                     - (271511082)
                     + 1394013575;
               } else {
                  var2 = (270090024) + -1471045262 + -1816736347;
               }
               continue;
            case 1277275711:
               var10000 = 0;
               var2 = -652639124;
               var2 = M.bH(var2, 1523438763);
               break;
            case 1277275712:
               if (this.l != null) {
                  var2 = 866711123;
                  var2 = M.bE(var2, -523570786);
               } else {
                  var2 = -824369870 * 190030623 - (661762256);
               }
               continue;
            case 1277275713:
               if (!this.l.a.equals(var1)) {
                  var2 = (-824369870) * (190030623) - (661762256);
               } else {
                  var2 = 2110548534;
                  var2 = M.bF(var2, -1240427080);
               }
               continue;
         }

         switch (var2) {
            case 793198913:
            default:
               return (boolean)var10000;
            case 793198914:
               return (boolean)((int)1962683799L ^ true);
         }
      }
   }

   public void p(MinecraftClient var1) {
      int var13 = Math.max(-1513201123, -1490662204) - (-465955430);

      while (true) {
         switch (var13) {
            case -1024706777:
               long var2 = this.d = this.d + (Long.parseUnsignedLong("b3hlrn18krd49", 32) ^ -5636611483295173496L);
               int var4 = this.m.size();
               if (var4 > 0) {
                  var13 = 327840660;
                  var13 = M.d(var13, -1981538847);
               } else {
                  var13 = Math.max(
                        Math.max(700319419 / (3) ^ -1955996350, -606723883),
                        -1019374023
                     )
                     + -541093187;
               }

               label123:
               while (true) {
                  long[] var5;
                  byte[] var6;
                  byte[] var7;
                  byte[] var8;
                  int var9;
                  Iterator var10;
                  switch (var13) {
                     case -1147817072:
                     default:
                        if (var4 <= 64) {
                           var13 = 125315080 / (13)
                              - 1633933163
                              - 362908754
                              + (839385227);
                        } else {
                           var13 = 700319419;
                           var13 = M.e(var13, 878385450);
                        }
                        continue;
                     case -1147817071:
                        ey.m(10, 2, 5, 1);
                        wk.i(12);
                        var13 = (1141176884 + (1714393377))
                              / 4
                           + 1786470106;
                        continue;
                     case -1147817070:
                        this.m
                           .values()
                           .removeIf(
                              var3 -> (boolean)((var3.e == null || !var1.world.isPosLoaded(var3.a) || !var3.e.equals(var1.world.getBlockState(var3.a)))
                                    && !q(var3.f, var2)
                                 ? (int)102282050L ^ true
                                 : (int)-1650613736L ^ true)
                           );
                        this.n = Set.copyOf(this.m.keySet());
                        return;
                     case -1147817069:
                        if (bi.a()) {
                           var13 = 425621182;
                           var13 = M.f(var13, -836183721);
                        } else {
                           var13 = Math.max(
                                 Math.max(700319419 / 3 ^ -1955996350, -606723883),
                                 -1019374023
                              )
                              + (-541093187);
                        }
                        continue;
                     case -1147817068:
                        var5 = new long[var4];
                        var6 = new byte[var4];
                        var7 = new byte[var4];
                        var8 = new byte[var4];
                        var9 = 0;
                        var10 = this.m.values().iterator();
                        var13 = Math.max(-149786375 + 484567923, 497547143)
                           - 708248532;
                  }

                  label121:
                  while (true) {
                     uo var15;
                     switch (var13) {
                        case -210701388:
                           GuiSettings.Theme.values();
                        case -210701389:
                        default:
                           if (var10.hasNext()) {
                              var13 = ((-536059618) / (3) ^ -1981053565)
                                    / 12
                                 + -385043194;
                           } else {
                              var13 = -2049428579;
                              var13 = M.g(var13, -140904699);
                           }
                           continue;
                        case -210701387:
                           var15 = (uo)var10.next();
                           var5[var9] = var15.f;
                           if (var15.e != null) {
                              var13 = (-647063246 - (-529050001))
                                    * (-1461808705)
                                    * (354952553)
                                 + 1314890739
                                 + -523622806;
                           } else {
                              var13 = ((1765139106) + (164250651)) / (4)
                                 ^ 1159080207;
                           }
                           break;
                        case -210701386:
                           byte[] var14 = bi.m(var5, var6, var7, var8, var2);
                           if (var14 != null) {
                              var13 = -1494488683;
                              var13 = M.l(var13, 80934468);

                              while (true) {
                                 switch (var13) {
                                    case 1019792927:
                                    default:
                                       Iterator var11 = this.m.values().iterator();
                                       int var12 = 0;
                                       var13 = 1497741853;
                                       var13 = M.m(var13, 1328755216);

                                       while (true) {
                                          switch (var13) {
                                             case -417867604:
                                                this.n = Set.copyOf(this.m.keySet());
                                                return;
                                             case -417867602:
                                             default:
                                                if (var11.hasNext()) {
                                                   var13 = -1874273788;
                                                   var13 = M.o(var13, 324651924);
                                                } else {
                                                   var13 = -106570987;
                                                   var13 = M.n(var13, -1561861107);
                                                }
                                                break;
                                             case -417867601:
                                                var11.next();
                                                if (var14[var12++] != 0) {
                                                   var13 = (-1539634891 - -143210382)
                                                         * -2071577377
                                                      ^ 388220272;
                                                } else {
                                                   var13 = 1497741853;
                                                   var13 = M.r(var13, 1210011025);
                                                }
                                                break;
                                             case -417867600:
                                                nV.e(
                                                   (boolean)(1),
                                                   (boolean)(1),
                                                   (boolean)((int)-94422945L ^ true),
                                                   (boolean)(0),
                                                   (boolean)((int)-685770639L ^ true),
                                                   (boolean)((int)1518510318L ^ true)
                                                );
                                                tr.d();
                                             case -417867603:
                                                var11.remove();
                                                var13 = (1497741853) * (-180638515) + -343452811;
                                                break;
                                             case -417867599:
                                                if (var12 < var14.length) {
                                                   var13 = 1678701506;
                                                   var13 = M.q(var13, 710781033);
                                                } else {
                                                   var13 = -106570987;
                                                   var13 = M.p(var13, -1020327931);
                                                }
                                          }
                                       }
                                    case 1019792928:
                                       eH.G(
                                          2,
                                          (boolean)(1),
                                          0,
                                          -7,
                                          (boolean)((int)-552932179L ^ true),
                                          1
                                       );
                                       pq.z(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("eb1ranu1a31p3", 32) ^ 2709876971556407075L),
                                          (boolean)(1),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("8ruclqtsgkvpv", 32) ^ 3605577729368031039L)
                                       );
                                       var13 = (-1132004096) * -1584809647 ^ -95429509;
                                 }
                              }
                           }

                           var13 = Math.max(
                                 Math.max(
                                    700319419 / 3 ^ -1955996350, -606723883
                                 ),
                                 -1019374023
                              )
                              + -541093187;
                           continue label123;
                     }

                     while (true) {
                        switch (var13) {
                           case 1507205280:
                              var9++;
                              var13 = Math.max(-149786375 + 484567923, 497547143)
                                 - 708248532;
                              continue label121;
                           case 1507205282:
                           default:
                              var6[var9] = (byte)(1);
                              if (var1.world.isPosLoaded(var15.a)) {
                                 var13 = 1563633223;
                                 var13 = M.h(var13, -1157086971);
                              } else {
                                 var13 = ((1765139106) + 164250651) / (4)
                                    ^ 1159080207;
                              }
                              break;
                           case 1507205283:
                              com.nnpg.aliceclient.access.b.c.a();
                           case 1507205281:
                              var8[var9] = (byte)(1);
                              var13 = 1765139106;
                              var13 = M.k(var13, -1244782285);
                              break;
                           case 1507205284:
                              var7[var9] = (byte)(1);
                              if (var15.e.equals(var1.world.getBlockState(var15.a))) {
                                 var13 = 1942359362;
                                 var13 = M.j(var13, -1101657839);
                              } else {
                                 var13 = 1765139106;
                                 var13 = M.i(var13, -912895350);
                              }
                        }
                     }
                  }
               }
            case -1024706776:
               gc.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7d88qdr7ust97", 32) ^ -3940339135735237337L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kj2gt9n4lij4", 32) ^ -6504234794026874268L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1fu9pd1k36e4n", 32) ^ 2884900156895082647L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b284ips5bjek2", 32) ^ -8155857507232138622L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8v8mtj2d003dq", 32) ^ -3484979514142880326L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4egcfj1jrkbbm", 32) ^ 8696890240167193974L)
               );
               iO.p(
                  (boolean)((int)786818811L ^ true),
                  Long.parseUnsignedLong("adhulfqmb3v6n", 32) ^ 6428935203008152360L,
                  Long.parseUnsignedLong("7jeks5epn6edl", 32) ^ 8771494935765662137L
               );
               return;
            case -1024706775:
               if (var1.player != this.g) {
                  var13 = -1077523111;
                  var13 = M.c(var13, 313955793);
               } else {
                  var13 = 253790063;
                  var13 = M.b(var13, 1971837253);
               }
               break;
            case -1024706774:
            default:
               if (var1 != null) {
                  var13 = -779437290;
                  var13 = M.a(var13, -1086631408);
               } else {
                  var13 = (-1077523111) * (-263259165) ^ -1188630592;
               }
               break;
            case -1024706773:
               this.E();
               return;
            case -1024706772:
               if (var1.world == this.f) {
                  var13 = 1546244311 * -1004083809 - (-1566372618) ^ 1575210170;
               } else {
                  var13 = (-1077523111) * (-263259165) ^ -1188630592;
               }
         }
      }
   }

   public static boolean q(long var0, long var2) {
      return bi.l(var0, var2);
   }

   public void r(MinecraftClient var1, Object var2) {
      int var17 = 1373988943;
      var17 = M.M(var17, 1803576058);

      while (true) {
         switch (var17) {
            case -995431897:
               return;
            case -995431896:
               bp.e(2, 14);
               var17 = -775356333;
               var17 = M.v(var17, -853427058);
               break;
            case -995431895:
            default:
               if (var1 != null) {
                  var17 = ((1668806404) + -96950396)
                        / (6)
                        / 12
                        * (-466158615)
                     + (-1918877955);
               } else {
                  var17 = 971361675;
                  var17 = M.x(var17, -1991322812);
               }
               break;
            case -995431894:
               if (var2 instanceof Chunk) {
                  var17 = -102645278;
                  var17 = M.z(var17, 586994623);
               } else {
                  var17 = 971361675;
                  var17 = M.y(var17, 1203841567);
               }
               break;
            case -995431893:
               Chunk var3 = (Chunk)var2;
               if (var1.world == this.f) {
                  var17 = (-380468575)
                     - (2116808950)
                     - (-1288578790)
                     - (678909981);

                  while (true) {
                     switch (var17) {
                        case -1887608716:
                        default:
                           ChunkPos var4 = var3.getPos();
                           int var5 = var4.x;
                           int var6 = var4.z;
                           int var7 = this.m.size();
                           if (var7 > 0) {
                              var17 = ((-2095414135) + (1107700612)) / (7)
                                 - 1354703801;
                           } else {
                              var17 = Math.max(-334848309, 1524792610) / 15 - -187997256
                                 ^ -1215011504;
                           }

                           label117:
                           while (true) {
                              switch (var17) {
                                 case -1495805732:
                                 default:
                                    if (var7 <= (64)) {
                                       var17 = -994117125;
                                       var17 = M.B(var17, -967762271);
                                    } else {
                                       var17 = Math.max(-334848309, 1524792610) / (15)
                                             - (-187997256)
                                          ^ -1215011504;
                                    }
                                    break;
                                 case -1495805731:
                                    throw null;
                                 case -1495805730:
                                    uo[] var18 = this.m.values().toArray(new uo[0]);
                                    int[] var19 = new int[var18.length];
                                    int[] var10 = new int[var18.length];
                                    int var11 = 0;
                                    var17 = -605800355;
                                    var17 = M.D(var17, -1089085158);

                                    while (true) {
                                       switch (var17) {
                                          case -1118802212:
                                             aA.f(
                                                0,
                                                0,
                                                1,
                                                0,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("enbv866k89a3m", 32) ^ -3148042314530379658L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("3c00jis53gtsu", 32) ^ 711590280557000606L)
                                             );
                                             cb.b(Double.longBitsToDouble(Long.parseUnsignedLong("2v2alvvdj6kbe", 32) ^ -1180692969918606994L), -1.0);
                                          case -1118802210:
                                          default:
                                             if (var11 < var18.length) {
                                                var17 = -1582075415;
                                                var17 = M.E(var17, -1531401004);
                                             } else {
                                                var17 = Math.max(
                                                            -2106121112 + 495216094, 427312021
                                                         )
                                                         * (1984621605)
                                                      - 811831730
                                                   ^ 772661256;
                                             }
                                             break;
                                          case -1118802211:
                                             var19[var11] = var18[var11].a.getX();
                                             var10[var11] = var18[var11].a.getZ();
                                             var11++;
                                             var17 = -167951528 + -1875320059
                                                ^ 996558979;
                                             break;
                                          case -1118802209:
                                             int[] var20 = bi.n(var19, var10, var5, var6);
                                             if (var20 != null) {
                                                var17 = Math.max(2048309124 ^ 1963096629, -2114144870)
                                                   ^ -177222989
                                                   ^ 864970797
                                                   ^ 1120689568;
                                                switch (var17) {
                                                   case -1959185777:
                                                   default:
                                                      int[] var12 = var20;
                                                      int var13 = var12.length;
                                                      int var14 = 0;
                                                      var17 = -1079400798;
                                                      var17 = M.F(var17, -861288379);

                                                      while (true) {
                                                         switch (var17) {
                                                            case 559974497:
                                                            default:
                                                               if (var14 < var13) {
                                                                  var17 = -1645349633
                                                                        / 6
                                                                     + 462402706
                                                                     + (371796730);
                                                               } else {
                                                                  var17 = (
                                                                           -349474183 * (1027663399)
                                                                              - (-892667041)
                                                                              - (177784086)
                                                                        )
                                                                        / (4)
                                                                     ^ 1072976157;
                                                               }
                                                               break;
                                                            case 559974498:
                                                               int var15 = var12[var14];
                                                               uo var16 = var18[var15];
                                                               var16.e = var3.getBlockState(var16.a);
                                                               var14++;
                                                               var17 = -1079400798;
                                                               var17 = M.G(var17, -480039806);
                                                               break;
                                                            case 559974499:
                                                               this.n = Set.copyOf(this.m.keySet());
                                                               return;
                                                            case 559974500:
                                                               iO.f(10.0, Double.longBitsToDouble(Long.parseUnsignedLong("1h3g0l2evb622", 32) ^ 2845712738749356098L));
                                                               rp.p(2);
                                                               return;
                                                         }
                                                      }
                                                   case -1959185776:
                                                      throw null;
                                                }
                                             }

                                             var17 = Math.max(-334848309, 1524792610) / 15
                                                   - -187997256
                                                ^ -1215011504;
                                             continue label117;
                                       }
                                    }
                                 case -1495805729:
                                    if (bi.a()) {
                                       var17 = -2053621488;
                                       var17 = M.C(var17, 1728715959);
                                    } else {
                                       var17 = Math.max(-334848309, 1524792610) / 15
                                             - -187997256
                                          ^ -1215011504;
                                    }
                                    break;
                                 case -1495805728:
                                    Iterator var8 = this.m.values().iterator();
                                    var17 = (1809839789) * -2020026019
                                       + 1811624128
                                       - -1949389372
                                       - -1851320290
                                       + (1301256579);

                                    label103:
                                    while (true) {
                                       uo var9;
                                       switch (var17) {
                                          case 1447183928:
                                             nd.m(
                                                (boolean)(0),
                                                Long.parseUnsignedLong("asgrikpe5aeiq", 32) ^ -5889737828831249998L,
                                                Long.parseUnsignedLong("83d4vr0a05jg", 32) ^ 292070964909315708L,
                                                Long.parseUnsignedLong("40n2kpv8e9v6p", 32) ^ 4637674967824399579L
                                             );
                                             ar.c(
                                                Float.intBitsToFloat(1073741824),
                                                Float.intBitsToFloat(1065353216),
                                                Float.intBitsToFloat(1097859072),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ctroa9rt5ti1a", 32) ^ -8147281866565695446L),
                                                (boolean)(1),
                                                false
                                             );
                                             return;
                                          case 1447183929:
                                             var9 = (uo)var8.next();
                                             if (var9.a.getX() >> 4 == var5) {
                                                var17 = -1353094959;
                                                var17 = M.J(var17, 939538122);
                                             } else {
                                                var17 = -1654918718;
                                                var17 = M.I(var17, 1203521368);
                                             }
                                             break;
                                          case 1447183930:
                                          default:
                                             if (var8.hasNext()) {
                                                var17 = Math.max(2089705035, -36320955)
                                                      / (5)
                                                   + (1029242922);
                                             } else {
                                                var17 = 202931688;
                                                var17 = M.H(var17, -1227483552);
                                             }
                                             continue;
                                          case 1447183931:
                                             this.n = Set.copyOf(this.m.keySet());
                                             return;
                                       }

                                       while (true) {
                                          switch (var17) {
                                             case -800384223:
                                             default:
                                                if (var9.a.getZ() >> 4 == var6) {
                                                   var17 = 1651198772
                                                      - 107442928
                                                      + 1950827231;
                                                } else {
                                                   var17 = -1654918718;
                                                   var17 = M.K(var17, 244746001);
                                                }
                                                break;
                                             case -800384222:
                                                af.b(2);
                                                var17 = Math.max(
                                                      Math.max(1754994053, 735198657)
                                                         / (11),
                                                      126450857
                                                   )
                                                   ^ -2031926419;
                                                break;
                                             case -800384221:
                                                var9.e = var3.getBlockState(var9.a);
                                                var17 = -1654918718;
                                                var17 = M.L(var17, 1477005644);
                                                break;
                                             case -800384220:
                                                var17 = 1809839789 * -2020026019
                                                   + 1811624128
                                                   - (-1949389372)
                                                   - -1851320290
                                                   + 1301256579;
                                                continue label103;
                                          }
                                       }
                                    }
                              }
                           }
                        case -1887608715:
                           sZ.J(
                              Float.intBitsToFloat(1073741824),
                              Float.intBitsToFloat(1065353216),
                              Float.intBitsToFloat(1073741824),
                              Float.intBitsToFloat(1065353216)
                           );
                           var17 = -499749722;
                           var17 = M.w(var17, 366128225);
                     }
                  }
               }

               var17 = 971361675;
               var17 = M.A(var17, 1568308039);
         }
      }
   }

   private void s(MinecraftClient var1, uo var2) {
      int var3 = -1855282407;
      var3 = M.aM(var3, 641526132);

      while (true) {
         switch (var3) {
            case 449384641:
               var2.f = this.d;
               this.m.put(var2.a, var2);
               this.n = Set.copyOf(this.m.keySet());
               var3 = (Math.max(-823053510, 781400914) - 1624290224) * 1929087909
                  ^ 1192587688;
               break;
            case 449384642:
               return;
            case 449384643:
               throw null;
            case 449384644:
               if (!var2.e.equals(var1.world.getBlockState(var2.a))) {
                  var3 = (792621607 - 910778709 - (1734822104))
                        / 11
                     + (617837296);
               } else {
                  var3 = -823053510;
                  var3 = M.aL(var3, 271852283);
               }
               break;
            case 449384645:
               if (var1.world.isPosLoaded(var2.a)) {
                  var3 = -1963686001;
                  var3 = M.aK(var3, -828047718);
               } else {
                  var3 = ((792621607) - 910778709 - 1734822104) / 11
                     + (617837296);
               }
               break;
            case 449384646:
            default:
               if (var2.e != null) {
                  var3 = (-1644997250 * (1072441813) - (-1638758694))
                        / 12
                        * (1460772981)
                     + -1984927483;
               } else {
                  var3 = (792621607 - (910778709) - 1734822104) / (11)
                     + 617837296;
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void t(Packet<?> var1) {
      int var3 = (-1666101867 + 1861591551 ^ 1838661973) / 14
         + -1114623464;

      label66:
      while (true) {
         PlayerActionC2SPacket var2;
         switch (var3) {
            case -992159231:
            default:
               if (var1 instanceof PlayerActionC2SPacket) {
                  var3 = 1528990834 / (14)
                        - (100806020)
                        - (-169970388)
                        + (1986810645)
                     ^ 1171452448;
               } else {
                  var3 = 349747879;
                  var3 = M.bY(var3, -1614230034);
               }
               continue;
            case -992159230:
               throw null;
            case -992159229:
               return;
            case -992159228:
               var2 = (PlayerActionC2SPacket)var1;
               if (this.h == null) {
                  var3 = 349747879;
                  var3 = M.bZ(var3, 31988708);
                  continue;
               }

               var3 = -63073886;
               var3 = M.ca(var3, -1234958563);
         }

         while (true) {
            switch (var3) {
               case -1912518936:
                  if (!this.v) {
                     var3 = Math.max(-200104357 + (1158228471), 537086552)
                           * 468638831
                        + -1850770591;
                  } else {
                     var3 = 1950564805;
                     var3 = M.cf(var3, -689092798);
                  }
                  break;
               case -1912518935:
                  return;
               case -1912518934:
                  tr.c();
                  as.B(0, Float.intBitsToFloat(0));
               case -1912518931:
                  this.w = (boolean)(1);
                  var3 = -861981690 / (6) * (-1388644901)
                     + (-412086536)
                     + -248686570;
                  break;
               case -1912518933:
                  this.w = (boolean)(0);
                  if (!this.v) {
                     var3 = Math.max(-653381643, -113346372) * (-2121228947)
                        - -2023527138;
                  } else {
                     var3 = -861981690;
                     var3 = M.cj(var3, -627881970);
                  }
                  break;
               case -1912518932:
                  if (this.l == null) {
                     var3 = Math.max(-495349239, 277319774) - (-2105128595);
                  } else {
                     var3 = -861981690;
                     var3 = M.ci(var3, -1107504834);
                  }
                  break;
               case -1912518930:
                  this.l("lenh pha bi huy (ABORT) tu ngoai");
                  var3 = -861981690;
                  var3 = M.ck(var3, -1303117982);
                  break;
               case -1912518929:
                  return;
               case -1912518928:
                  if (this.v) {
                     var3 = 886092761;
                     var3 = M.ch(var3, 993687669);
                  } else {
                     var3 = -861981690;
                     var3 = M.cg(var3, -915412431);
                  }
                  break;
               case -1912518927:
                  this.l = new uo(this.h, this.i, this.o, this.j);
                  var3 = (-861981690) / 6 * (-1388644901)
                     + (-412086536)
                     + -248686570;
                  break;
               case -1912518926:
               default:
                  if (!this.h.equals(var2.getPos())) {
                     var3 = 349747879;
                     var3 = M.cc(var3, -659361798);
                     continue label66;
                  }

                  var3 = -47209093;
                  var3 = M.cb(var3, -1419750379);
                  break;
               case -1912518925:
                  switch (<unrepresentable>.a[var2.getAction().ordinal()]) {
                     case 1:
                        var3 = -947760545 / 7 - (1777124573);
                        break;
                     case 2:
                        var3 = 447110431;
                        var3 = M.cd(var3, 1564661531);
                        break;
                     case 3:
                        var3 = Math.max(-874511135, 1071980239) ^ -1310435292;
                        break;
                     default:
                        var3 = -861981690;
                        var3 = M.ce(var3, 1393164981);
                  }
            }
         }
      }
   }

   public void u(MinecraftClient var1, Packet<?> var2) {
      int var7 = -1634822832;
      var7 = M.er(var7, 278872271);
      uo var3;
      ClientWorld var4;
      switch (var7) {
         case 1266191909:
            qY.am((boolean)((int)1772735792L ^ true));
            return;
         case 1266191910:
         default:
            var3 = this.l;
            var4 = this.f;
            if (var1 != null) {
               var7 = Math.max(
                     Math.max(Math.max(-473909093, 1681507285), 463346305),
                     -68903931
                  )
                  ^ -365884564;
            } else {
               var7 = Math.max(-732298071 * (290499245), -1847313530) ^ 2075502733;
            }
      }

      while (true) {
         switch (var7) {
            case -1912026956:
               if (var3 == null) {
                  var7 = Math.max(-1257315991, -2092891328) - (654710957);
               } else {
                  var7 = Math.max((-1614075937) / (14), -1133903014)
                     ^ 1999110979;
               }
               break;
            case -1912026955:
               return;
            case -1912026954:
               ChunkDeltaUpdateS2CPacket var6 = (ChunkDeltaUpdateS2CPacket)var2;
               var6.visitUpdates((var4x, var5x) -> this.v(var1, var4, var3, var4x, var5x));
               var7 = 1295581904 * (-1957928369) ^ -480004475;
               break;
            case -1912026953:
               vl.h(
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1082130432)
               );
            case -1912026948:
               if (this.n.isEmpty()) {
                  var7 = Math.max(-732298071 * 290499245, -1847313530)
                     ^ 2075502733;
               } else {
                  var7 = -1614075937;
                  var7 = M.en(var7, -2057256762);
               }
               break;
            case -1912026952:
               return;
            case -1912026951:
            default:
               if (var1.world == var4) {
                  var7 = (-1641465637) + 1682189447 ^ -1939493418;
               } else {
                  var7 = -732298071;
                  var7 = M.em(var7, -87166287);
               }
               break;
            case -1912026950:
               BlockUpdateS2CPacket var5 = (BlockUpdateS2CPacket)var2;
               this.v(var1, var4, var3, var5.getPos(), var5.getState());
               var7 = 1295581904 * (-1957928369) ^ -480004475;
               break;
            case -1912026949:
               if (var2 instanceof ChunkDeltaUpdateS2CPacket) {
                  var7 = -223456865;
                  var7 = M.eq(var7, 563446467);
               } else {
                  var7 = 1295581904;
                  var7 = M.ep(var7, -1821592457);
               }
               break;
            case -1912026947:
               if (var2 instanceof BlockUpdateS2CPacket) {
                  var7 = (276382407) / (14) ^ -1893338342;
               } else {
                  var7 = 392911381;
                  var7 = M.eo(var7, 218253256);
               }
         }
      }
   }

   private void v(MinecraftClient var1, ClientWorld var2, uo var3, BlockPos var4, BlockState var5) {
      int var7 = ((-1229090981) - -388928563) / (5) - -673348342;

      while (true) {
         switch (var7) {
            case 505315854:
               BlockPos var6 = var4.toImmutable();
               var1.execute(() -> {
                  if (var1.world == var2) {
                     if (var3 != null && var3.a.equals(var6) && this.l == var3) {
                        var3.e = var5;
                     }

                     uo var6x = this.m.get(var6);
                     if (var6x != null) {
                        var6x.e = var5;
                     }
                  }
               });
               return;
            case 505315855:
               return;
            case 505315857:
               ev.e((boolean)(1), 0);
               rb.l(
                  -1,
                  2,
                  -2,
                  0,
                  0,
                  2,
                  4,
                  (boolean)((int)-422134153L ^ true)
               );
            case 505315856:
               if (!this.n.contains(var4)) {
                  var7 = (-1818188925) - (-2081530548) ^ 296535096;
               } else {
                  var7 = 923170201;
                  var7 = M.bX(var7, -319631531);
               }
               break;
            case 505315858:
               if (!var3.a.equals(var4)) {
                  var7 = (947880288) + 655479437 + (-1098043869);
               } else {
                  var7 = 923170201;
                  var7 = M.bW(var7, 490658413);
               }
               break;
            case 505315859:
            default:
               if (var3 != null) {
                  var7 = 1852578929;
                  var7 = M.bV(var7, -1462895424);
               } else {
                  var7 = 947880288;
                  var7 = M.bU(var7, 931692313);
               }
         }
      }
   }

   private boolean w(MinecraftClient var1, BooleanSupplier var2) {
      int var3 = Math.max(-1394501090, -549458279) ^ 365337527 ^ -882055031;

      int var10000;
      label82:
      while (true) {
         switch (var3) {
            case 26582424:
               if (this.h != null) {
                  var3 = 1930255652;
                  var3 = M.cw(var3, 1308920529);
               } else {
                  var3 = (-1671928399 + (-469892938) ^ 579465657) - (-1588987323);
               }
               break;
            case 26582425:
               var10000 = 0;
               var3 = 457319230;
               var3 = M.cH(var3, 643942009);
               break label82;
            case 26582426:
               var10000 = 1;
               var3 = (457319230) * 369077947 ^ 663213782;
               break label82;
            case 26582427:
               if (x(var1, this.h, this.i, this.k)) {
                  var3 = (-1539158690) * 1964045185 - (2133039294);
               } else {
                  var3 = -1671928399;
                  var3 = M.cD(var3, -2144537690);
               }
               break;
            case 26582428:
               if (!tW.a(var1)) {
                  var3 = -92009767;
                  var3 = M.cv(var3, 606000450);
               } else {
                  var3 = -1671928399;
                  var3 = M.cu(var3, -874322385);
               }
               break;
            case 26582429:
               if (this.j) {
                  var3 = 768509045;
                  var3 = M.cC(var3, 904772762);
               } else {
                  var3 = -465785739;
                  var3 = M.cB(var3, 429394194);
               }
               break;
            case 26582430:
               if (y(this.i, this.h)) {
                  var3 = -1573239141;
                  var3 = M.cF(var3, -1037076518);
               } else {
                  var3 = -1671928399;
                  var3 = M.cE(var3, -1832959458);
               }
               break;
            case 26582432:
               var3 = Math.max(-780670674 / (11), -1643992816) * -717126011
                  - (856321332)
                  - -1831884116;
               break;
            case 26582433:
               if (this.l == null) {
                  var3 = -2024315958;
                  var3 = M.cx(var3, -900358334);
               } else {
                  var3 = ((-1671928399) + (-469892938) ^ 579465657) - (-1588987323);
               }
               break;
            case 26582434:
               if (var2 != null) {
                  var3 = -1358418560
                     - (-716253968)
                     - (-554670664)
                     + (986784883)
                     + -872708519;
               } else {
                  var3 = -1671928399;
                  var3 = M.cy(var3, -551592059);
               }
               break;
            case 26582435:
               if (var1.player == this.g) {
                  var3 = (-1060994741 + 206752006 + 1681347564 + 579418922)
                        * -1167578925
                     - -1451447745;
               } else {
                  var3 = -1671928399;
                  var3 = M.cs(var3, 1024779767);
               }
               break;
            case 26582436:
               if (var2.getAsBoolean()) {
                  var3 = -753440886;
                  var3 = M.cA(var3, -100512743);
               } else {
                  var3 = -1671928399;
                  var3 = M.cz(var3, 1147125353);
               }
               break;
            case 26582437:
               if (nY.i(this.i, var1.world, this.h) == SchematicWork.BREAK_REPLACE) {
                  var3 = Math.max((-780670674) / (11), -1643992816)
                        * (-717126011)
                     - 856321332
                     - (-1831884116);
               } else {
                  var3 = -1671928399;
                  var3 = M.cG(var3, -359413320);
               }
               break;
            case 26582438:
               if (var1.interactionManager != null) {
                  var3 = 2103499330;
                  var3 = M.ct(var3, -1597347214);
               } else {
                  var3 = ((-1671928399) + -469892938 ^ 579465657) - (-1588987323);
               }
               break;
            case 26582439:
            default:
               if (var1.world == this.f) {
                  var3 = Math.max(1213558686 * (1236269743), 1195504401)
                     - (1168921966);
               } else {
                  var3 = -1671928399;
                  var3 = M.cr(var3, 2093711171);
               }
               break;
            case 26582440:
               br.p(-1, 3);
            case 26582431:
               if (B(var1, this.h)) {
                  var3 = Math.max(-753482847 ^ -20870478, 265629145)
                     - 742501241;
               } else {
                  var3 = (-1671928399 + (-469892938) ^ 579465657) - -1588987323;
               }
         }
      }

      switch (var3) {
         case 696399003:
            return (boolean)(1);
         case 696399004:
         default:
            return (boolean)var10000;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static boolean x(MinecraftClient var0, BlockPos var1, BlockState var2, BooleanSupplier var3) {
      int var6 = (1792602527) + (-810462744) + -1849526016;

      RuntimeException var10000;
      label136: {
         label135:
         while (true) {
            BlockState var4;
            switch (var6) {
               case -867386238:
                  return (boolean)((int)482050345L ^ true);
               case -867386237:
                  if (!var2.isOf(Blocks.GLASS)) {
                     var6 = Math.max((129714499) - -144159577, -1955919521)
                        - 1141260306;
                  } else {
                     var6 = (-1313535402) - 122692288 + 568841454;
                  }
                  continue;
               case -867386236:
                  if (var0.world.isPosLoaded(var1)) {
                     var6 = 787248211;
                     var6 = M.aT(var6, -1929584344);
                  } else {
                     var6 = -1717350787;
                     var6 = M.aS(var6, -1336357070);
                  }
                  continue;
               case -867386235:
                  var4 = qY.j(var1);
                  if (var4 != null) {
                     var6 = -1933103983;
                     var6 = M.aX(var6, 117223997);
                  } else {
                     var6 = -864525915;
                     var6 = M.aW(var6, -1565439308);
                  }
                  break;
               case -867386234:
                  break label135;
               case -867386233:
               default:
                  if (var0 != null) {
                     var6 = -1730159982 - 1772797108 - (1659396435);
                  } else {
                     var6 = -1717350787;
                     var6 = M.aO(var6, -1675150780);
                  }
                  continue;
               case -867386232:
                  if (var1 != null) {
                     var6 = -1288481;
                     var6 = M.aR(var6, -877490139);
                  } else {
                     var6 = -1717350787;
                     var6 = M.aQ(var6, 1872242919);
                  }
                  continue;
               case -867386231:
                  if (var2 != null) {
                     var6 = Math.max(184382134, -1861329799) / (16)
                           - 559235044
                        ^ 320220100;
                  } else {
                     var6 = Math.max(-1717350787 + -773960833, -684740621)
                        - -1623925382;
                  }
                  continue;
               case -867386230:
                  if (var2.getBlock() instanceof StainedGlassBlock) {
                     var6 = -1313535402 - (122692288) + 568841454;
                  } else {
                     var6 = Math.max((-1717350787) + (-773960833), -684740621)
                        - -1623925382;
                  }
                  continue;
               case -867386229:
                  if (var0.world != null) {
                     var6 = ((-1462370922) / 4 ^ 625798544)
                           / (9)
                           / 16
                        ^ 870647608;
                  } else {
                     var6 = -1717350787;
                     var6 = M.aP(var6, -1098614163);
                  }
                  continue;
               case -867386228:
                  if (!var2.equals(var0.world.getBlockState(var1))) {
                     var6 = -1717350787;
                     var6 = M.aV(var6, 1664200817);
                  } else {
                     var6 = -111837457;
                     var6 = M.aU(var6, -1518148858);
                  }
                  continue;
            }

            label132:
            while (true) {
               switch (var6) {
                  case -1849838475:
                  default:
                     if (!var4.isAir()) {
                        var6 = -864525915;
                        var6 = M.aZ(var6, -1151872253);
                     } else {
                        var6 = 789469563;
                        var6 = M.aY(var6, 1318517765);
                     }
                     break;
                  case -1849838474:
                     label126: {
                        try {
                           if (var3 == null) {
                              break label126;
                           }
                        } catch (RuntimeException | LinkageError var10) {
                           var10000 = var10;
                           var6 = -1374371007;
                           var6 = M.bc(var6, 1877941944);
                           switch (var6) {
                              case -446218101:
                              default:
                                 break label136;
                              case -446218100:
                                 throw null;
                           }
                        }

                        var6 = (791956663 * 1822301325 ^ 663567650)
                                 / 12
                              - 662978888
                           ^ 1896430745;
                        break;
                     }

                     var6 = -491177173;
                     var6 = M.ba(var6, 303146904);
                     break;
                  case -1849838473:
                     break label135;
                  case -1849838472:
                     try {
                        var36 = 1;
                     } catch (RuntimeException | LinkageError var9) {
                        var10000 = var9;
                        var6 = -1374371007;
                        var6 = M.bc(var6, 1877941944);
                        switch (var6) {
                           case -446218101:
                           default:
                              break label136;
                           case -446218100:
                              throw null;
                        }
                     }

                     var6 = -243343373 / (13) - -389666210
                        ^ -153479970;
                     break label132;
                  case -1849838471:
                     label117: {
                        try {
                           if (!var3.getAsBoolean()) {
                              break label117;
                           }
                        } catch (RuntimeException | LinkageError var8) {
                           var10000 = var8;
                           var6 = -1374371007;
                           var6 = M.bc(var6, 1877941944);
                           switch (var6) {
                              case -446218101:
                              default:
                                 break label136;
                              case -446218100:
                                 throw null;
                           }
                        }

                        var6 = (819678147 * (-1479579409) + 251492174)
                                 / (7)
                              + (-1505752526)
                           ^ 1060249556;
                        break;
                     }

                     var6 = -491177173;
                     var6 = M.bb(var6, -1215303617);
                     break;
                  case -1849838470:
                     return (boolean)((int)1805506790L ^ true);
                  case -1849838469:
                     try {
                        var36 = 0;
                     } catch (RuntimeException | LinkageError var7) {
                        var10000 = var7;
                        var6 = -1374371007;
                        var6 = M.bc(var6, 1877941944);
                        switch (var6) {
                           case -446218101:
                           default:
                              break label136;
                           case -446218100:
                              throw null;
                        }
                     }

                     var6 = -243343373 / 13 - (-389666210)
                        ^ -153479970;
                     break label132;
               }
            }

            while (true) {
               switch (var6) {
                  case -523886210:
                     bX.v(Long.parseUnsignedLong("1nbq0436143cv", 32) ^ 1994883669555285407L);
                     ap.p(
                        -1,
                        -1,
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("eklunv5sfvv51", 32) ^ -1560541279383716703L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("emhodcl4eiq1g", 32) ^ -6116436515256440784L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e95tppoagh6sg", 32) ^ -6578710335890875504L)
                     );
                     var6 = 733034675;
                     var6 = M.aN(var6, -850531464);
                     break;
                  case -523886209:
                  default:
                     return (boolean)var36;
               }
            }
         }

         ma.a();
         return (boolean)(0);
      }

      RuntimeException var5 = var10000;
      ReportOnce.report("AutoBuild cleanup ownership lease", var5);
      return (boolean)(0);
   }

   private static boolean y(BlockState var0, BlockPos var1) {
      int var3 = 586416870;
      var3 = M.bK(var3, -824711982);
      BlockState var2;
      switch (var3) {
         case -813856886:
         default:
            var2 = qY.l(var1);
            if (var2 == null) {
               var3 = (499949503 ^ 1798425901 ^ -157642376 ^ -1554062855)
                     + 2142047953
                  ^ -766341937;
            } else {
               var3 = -1232746936 - (-101116534) + -1272444050;
            }
            break;
         case -813856885:
            jA.j(
               Double.longBitsToDouble(Long.parseUnsignedLong("2tbelpu26d4ep", 32) ^ 7975265602399277529L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7afo48bavmal9", 32) ^ -3832840072764642647L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c65cnusr3hvqs", 32) ^ -4389435173780258980L)
            );
            fI.C(
               (boolean)(1),
               (boolean)(0),
               (boolean)(0),
               Long.parseUnsignedLong("84ejbresb6ohv", 32) ^ -9062812708688928193L,
               0,
               Long.parseUnsignedLong("fo832c4g3oh1p", 32) ^ -279115007604800456L,
               (boolean)((int)-80151802L ^ true),
               Long.parseUnsignedLong("761cklkm8r2pf", 32) ^ -8288194160742992679L,
               0,
               Long.parseUnsignedLong("dj9rb4pvf2p3a", 32) ^ -2763122033285831573L
            );
            return py.I(
               (boolean)(0),
               (boolean)((int)-138643914L ^ true),
               Long.parseUnsignedLong("dt3lusfs015ki", 32) ^ -2409778864268994926L,
               Long.parseUnsignedLong("4b4akgmicuibo", 32) ^ 5012880793212504442L,
               -3,
               2
            );
      }

      while (true) {
         switch (var3) {
            case 1890892840:
               DoAttackEvent.get();
            case 1890892843:
            default:
               if (var0 != null) {
                  var3 = 137092689;
                  var3 = M.bI(var3, 1684882778);
               } else {
                  var3 = -1232746936 - (-101116534) + (-1272444050);
               }
               break;
            case 1890892841:
               return nY.b(var1);
            case 1890892842:
               if (var0.isAir()) {
                  var3 = -1882000239;
                  var3 = M.bJ(var3, -783869271);
               } else {
                  var3 = -1232746936 - -101116534 + -1272444050;
               }
               break;
            case 1890892844:
               return SchematicWork.sameConstructionIntent(var0, var2);
         }
      }
   }

   private static boolean z(MinecraftClient var0, uo var1) {
      int var2 = ((-846876695 - 234992314) * -1673072441 ^ -584488305)
            + -330900415
         ^ -1788368478;

      while (true) {
         int var10000;
         switch (var2) {
            case 105527517:
               return (boolean)((int)586892028L ^ true);
            case 105527518:
               if (var0.world.isPosLoaded(var1.a)) {
                  var2 = (
                           Math.max(-24177555 * (177425791), 1731642679)
                              ^ -705166797
                        )
                        / (14)
                     ^ -63552760;
               } else {
                  var2 = (-1085798363) / 5 * -2129025617 + (1704719212);
               }
               continue;
            case 105527519:
               lo.E(1000, 10);
               return (boolean)((int)-722504189L ^ true);
            case 105527520:
               if (var1.e.isAir()) {
                  var2 = Math.max((-1245953226) + 1208876212, 1344584197)
                        / 3
                     - (342667214);
               } else {
                  var2 = (-1085798363) / 5 * (-2129025617) + 1704719212;
               }
               continue;
            case 105527521:
               var10000 = 1;
               var2 = (
                     448769606 * (247736115) * (-500510717)
                        ^ 1554258269
                        ^ -1612472090
                  )
                  - -1402156660;
               break;
            case 105527522:
               if (var1.d) {
                  var2 = (
                           Math.max(-1710719225, -1321219511)
                              - -909483517
                              + (-656859857)
                        )
                        / 5
                     - (-319246690);
               } else {
                  var2 = -138461047;
                  var2 = M.dN(var2, -1434767876);
               }
               continue;
            case 105527523:
               return A(SchematicWork.classify(var1.b, var1.e));
            case 105527524:
               var10000 = 0;
               var2 = (
                     (448769606) * 247736115 * -500510717
                        ^ 1554258269
                        ^ -1612472090
                  )
                  - (-1402156660);
               break;
            case 105527525:
            default:
               if (var1.e == null) {
                  var2 = Math.max(
                        (385241203) / 16 + 1386931905 + (-718142022),
                        9166205
                     )
                     - (587339941);
               } else {
                  var2 = (-1165669688 * (-1837670331) / 15 - -1938811059)
                        * 1252990663
                     ^ 225656693;
               }
               continue;
            case 105527526:
               if (var0.world.getBlockState(var1.a).isAir()) {
                  var2 = -1163414930;
                  var2 = M.dP(var2, -1691832141);
               } else {
                  var2 = -1085798363;
                  var2 = M.dO(var2, 671290696);
               }
               continue;
         }

         while (true) {
            switch (var2) {
               case -1248480543:
               default:
                  return (boolean)var10000;
               case -1248480542:
                  ny.d(Float.intBitsToFloat(0));
                  var2 = 1930194291;
                  var2 = M.dM(var2, 974853274);
            }
         }
      }
   }

   private static boolean A(SchematicWork var0) {
      int var1 = 1540822960;
      var1 = M.af(var1, -1296177733);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case -406542415:
            default:
               if (var0 != null) {
                  var1 = 510550381;
                  var1 = M.ad(var1, 1810229704);
               } else {
                  var1 = -1536653066;
                  var1 = M.ac(var1, 1376523089);
               }
               break;
            case -406542414:
               rW.a();
               uJ.u(
                  1,
                  12624,
                  1,
                  0,
                  14,
                  Float.intBitsToFloat(1073741824)
               );
            case -406542412:
               var10000 = 0;
               var1 = Math.max((-1456155210) * (310553383) / 14, -624593560)
                     / 15
                  - (2005023404);
               break label25;
            case -406542413:
               if (bi.o(var0.ordinal())) {
                  var1 = Math.max(
                        1703739449 + -298521994 - 1015898796 + (63927285),
                        -227510420
                     )
                     + (-859788355);
               } else {
                  var1 = (-1536653066) / 14 - 296781479;
               }
               break;
            case -406542411:
               var10000 = 1;
               var1 = -1456155210;
               var1 = M.ae(var1, 387591397);
               break label25;
         }
      }

      switch (var1) {
         case -1997016425:
            VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
            aG.i(
               Double.longBitsToDouble(Long.parseUnsignedLong("d977homkv9ic5", 32) ^ -1482544346049492603L),
               Double.longBitsToDouble(Long.parseUnsignedLong("17asd4engijee", 32) ^ 6021186411217636814L),
               -1,
               -1
            );
         case -1997016426:
         default:
            return (boolean)var10000;
      }
   }

   private static boolean B(MinecraftClient var0, BlockPos var1) {
      int var9 = ((622147343) + 541863319 - -241169549) * (811163683)
            + (396647056)
         ^ -207747317;

      while (true) {
         switch (var9) {
            case 1826597758:
               if (!var0.player.isBlockBreakingRestricted(var0.world, var1, var0.interactionManager.getCurrentGameMode())) {
                  var9 = (-2102093296 - -845913678) / 15 / 3
                     - (-1854512862);
               } else {
                  var9 = -2665393;
                  var9 = M.aw(var9, -2040262697);
               }
               break;
            case 1826597759:
               BlockState var2 = var0.world.getBlockState(var1);
               if (!var2.isAir()) {
                  var9 = 1890007842;
                  var9 = M.ax(var9, -865529121);
               } else {
                  var9 = (-799745169) / 12 / (9) * -1223326353
                     + 1538308673;
               }

               while (true) {
                  switch (var9) {
                     case 276711715:
                     default:
                        if (!var2.isOf(Blocks.MOVING_PISTON)) {
                           var9 = 2018562852;
                           var9 = M.az(var9, 1740210995);
                        } else {
                           var9 = -799745169;
                           var9 = M.ay(var9, 897742350);
                        }
                        break;
                     case 276711716:
                        if (!var0.player.getAbilities().creativeMode) {
                           var9 = 797635149;
                           var9 = M.aB(var9, 1926626808);
                        } else {
                           var9 = 1078633300;
                           var9 = M.aA(var9, -1109367165);
                        }
                        break;
                     case 276711717:
                        throw null;
                     case 276711718:
                        Box var3 = var0.player.getBoundingBox();
                        List var4 = var2.getCollisionShape(var0.world, var1, ShapeContext.of(var0.player)).getBoundingBoxes();
                        if (var4.isEmpty()) {
                           var9 = (Math.max(2056680037, 1271022172) * (909354269) / 5 ^ -1093095830)
                              + (-672130292);
                        } else {
                           var9 = (552068878) * -1701160617 * -463976547
                                 - (399517546)
                                 + 77337222
                              ^ 1874796682;
                        }

                        while (true) {
                           switch (var9) {
                              case 464111513:
                                 Box var10 = new Box(
                                    var3.minX,
                                    var3.minY - Double.longBitsToDouble(Long.parseUnsignedLong("vh1jo0qt9nq7", 32) ^ 3493257919595659775L),
                                    var3.minZ,
                                    var3.maxX,
                                    var3.maxY,
                                    var3.maxZ
                                 );
                                 Iterator var11 = var4.iterator();
                                 var9 = -1368056185;
                                 var9 = M.aG(var9, -693490029);

                                 while (true) {
                                    switch (var9) {
                                       case -1184490460:
                                       default:
                                          if (var11.hasNext()) {
                                             var9 = -1522228435;
                                             var9 = M.aH(var9, -1049618386);
                                          } else {
                                             var9 = -569537525
                                                   * 78935281
                                                   / (7)
                                                - (-425817717)
                                                - (1499925159);
                                          }
                                          break;
                                       case -1184490459:
                                          return (boolean)((int)623872771L ^ true);
                                       case -1184490458:
                                          com.nnpg.aliceclient.access.b.c.e(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eef8aenk5f0ov", 32) ^ -6406077493432319201L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2l4pr4qtotit2", 32) ^ -7682231501822440542L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3rmt5o1qgpa00", 32) ^ 9079157619818276864L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("etkivuugrs2im", 32) ^ -1237821430398317994L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("cf7tgqfkn1b34", 32) ^ 8682853030794669156L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6nthc4dgg3fea", 32) ^ 3147783195018247626L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5hlhoe8d4icl6", 32) ^ 1789679964644782758L)
                                          );
                                          return fI.A(
                                             (boolean)(0),
                                             (boolean)(0),
                                             (boolean)((int)-368740737L ^ true),
                                             0L,
                                             (boolean)((int)612182094L ^ true),
                                             Long.parseUnsignedLong("6fd4qnfcre2vh", 32) ^ -7472767813316709366L,
                                             Long.parseUnsignedLong("dbg56ofhqvjs4", 32) ^ -3044249987833671803L
                                          );
                                       case -1184490457:
                                          Box var12 = (Box)var11.next();
                                          if (var12.offset(var1.getX(), var1.getY(), var1.getZ()).intersects(var10)) {
                                             var9 = Math.max(
                                                      (-1280791851) + (1059258882), 1470427312
                                                   )
                                                   - 1776247649
                                                ^ -2002468114;
                                          } else {
                                             var9 = Math.max(-739848168 ^ 866371619, 446266134)
                                                   / (3)
                                                ^ 1841077265;
                                          }

                                          switch (var9) {
                                             case 1700876193:
                                             default:
                                                return (boolean)((int)1224703488L ^ true);
                                             case 1700876194:
                                                cR.n(10, 1000, 256);
                                             case 1700876195:
                                                var9 = (
                                                         (-1368056185) * (-1849593477) / (11)
                                                            + (-1996316128)
                                                      )
                                                      / 10
                                                   - (984786316);
                                          }
                                    }
                                 }
                              case 464111515:
                                 U.a();
                                 iD.c(
                                    -2,
                                    (boolean)((int)992682397L ^ true),
                                    3150,
                                    0
                                 );
                              case 464111514:
                              default:
                                 return (boolean)(1);
                              case 464111516:
                                 if (var4.size() <= 512) {
                                    var9 = 688021008;
                                    var9 = M.aD(var9, 452442588);
                                 } else {
                                    var9 = Math.max(
                                          (-1815604058) + 1822793293 + -535299439,
                                          1324330034
                                       )
                                       - 860218521;
                                 }
                                 break;
                              case 464111517:
                                 double[] var5 = new double[var4.size() * (6)];
                                 int var6 = 0;
                                 var9 = 600490933;
                                 var9 = M.aE(var9, 988842940);

                                 while (true) {
                                    switch (var9) {
                                       case -1262223819:
                                          Box var7 = (Box)var4.get(var6);
                                          int var8 = var6 * 6;
                                          var5[var8] = var7.minX;
                                          var5[var8 + 1] = var7.minY;
                                          var5[var8 + (2)] = var7.minZ;
                                          var5[var8 + (3)] = var7.maxX;
                                          var5[var8 + 4] = var7.maxY;
                                          var5[var8 + (5)] = var7.maxZ;
                                          var6++;
                                          var9 = Math.max(
                                                   Math.max(600490933 ^ -1060404339, -133853588),
                                                   -419519019
                                                )
                                                * -123624877
                                             + (-1796572876);
                                          break;
                                       case -1262223818:
                                          jV.e(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1ho31jobtlk6v", 32) ^ 6404226001753788639L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("an9hrccrg094q", 32) ^ -1466419331351960422L),
                                             Float.intBitsToFloat(1073741824)
                                          );
                                          kx.z(
                                             1000,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6blqn0ee28ev5", 32) ^ 2726743772412263397L),
                                             1,
                                             14,
                                             14
                                          );
                                          return (boolean)(1);
                                       case -1262223817:
                                          return bi.k(
                                             var1.getX(), var1.getY(), var1.getZ(), var3.minX, var3.minY, var3.minZ, var3.maxX, var3.maxY, var3.maxZ, var5
                                          );
                                       case -1262223816:
                                       default:
                                          if (var6 < var4.size()) {
                                             var9 = ((-1848865097) - (1011159535)) / (5)
                                                + -1549212351;
                                          } else {
                                             var9 = 772744465;
                                             var9 = M.aF(var9, -1755223767);
                                          }
                                    }
                                 }
                              case 464111518:
                                 if (bi.a()) {
                                    var9 = -1326706100
                                       + -159668158
                                       - (-376949896)
                                       - (-1573535879);
                                 } else {
                                    var9 = Math.max(
                                          (-1815604058) + 1822793293 + (-535299439),
                                          1324330034
                                       )
                                       - 860218521;
                                 }
                           }
                        }
                     case 276711719:
                        if (!var0.player.isCreativeLevelTwoOp()) {
                           var9 = -799745169 / (12) / (9) * (-1223326353)
                              + (1538308673);
                        } else {
                           var9 = -180322445;
                           var9 = M.aC(var9, -1265608705);
                        }
                        break;
                     case 276711720:
                        return (boolean)((int)1146650697L ^ true);
                     case 276711721:
                        if (!(var2.getHardness(var0.world, var1) < Float.intBitsToFloat(0))) {
                           var9 = (Math.max(1078633300, -980332956) - 751551648)
                                 / 11
                              - -246977027;
                        } else {
                           var9 = (-799745169) / 12 / (9) * -1223326353
                              + 1538308673;
                        }
                        break;
                     case 276711722:
                        if (var2.getBlock() instanceof OperatorBlock) {
                           var9 = Math.max(
                                 ((1575433503) * (-1348159747) ^ 471939641)
                                    / (2),
                                 -365289525
                              )
                              - 748753062;
                        } else {
                           var9 = Math.max(-180322445 / 16, -657544410)
                              + 1741827793
                              - 1453845923;
                        }
                  }
               }
            case 1826597760:
               if (var1.equals(var0.player.getBlockPos().down())) {
                  var9 = -2665393 * (1521449761) ^ -1264879445;
               } else {
                  var9 = (-1963277317 / 6 - (820621769))
                        * 1594855815
                     - (552222248);
               }
               break;
            case 1826597761:
               if (var0.world.getWorldBorder().contains(var1)) {
                  var9 = -192728109;
                  var9 = M.av(var9, -1489572403);
               } else {
                  var9 = -2665393 * 1521449761 ^ -1264879445;
               }
               break;
            case 1826597762:
            default:
               if (var0.world.isPosLoaded(var1)) {
                  var9 = Math.max(
                        (1464812662 + 534059589) / 5, -1719212672
                     )
                     ^ 2064365939;
               } else {
                  var9 = (-2665393) * 1521449761 ^ -1264879445;
               }
               break;
            case 1826597763:
               my.u(
                  2,
                  2,
                  10,
                  1,
                  -4692,
                  2,
                  2
               );
               return mD.l(
                  (boolean)((int)-975031541L ^ true),
                  (boolean)(0),
                  (boolean)(1),
                  0,
                  1,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("fhle8q4k89j4t", 32) ^ -5127971800037929827L),
                  (boolean)(1),
                  (boolean)((int)1865165136L ^ true),
                  Float.intBitsToFloat(1073741824)
               );
            case 1826597764:
               return (boolean)(0);
         }
      }
   }

   private boolean C(MinecraftClient var1) {
      int var13 = Math.max(Math.max(1358903795 * -1916170183, -2085376889), -1581170712)
         + 1608056997;
      int var2;
      switch (var13) {
         case 1343264703:
            eJ.f(Float.intBitsToFloat(1073741824), Float.intBitsToFloat(0));
         case 1343264704:
         default:
            var2 = var1.player.getInventory().getSelectedSlot();
            if (this.s >= 0) {
               var13 = -1482942357;
               var13 = M.dd(var13, 560306910);
            } else {
               var13 = 1025841412;
               var13 = M.dc(var13, 1127005669);
            }
      }

      label290:
      while (true) {
         int var86;
         switch (var13) {
            case -1016498508:
               var86 = 1;
               var13 = -1848445673;
               var13 = M.de(var13, -708400980);
               break;
            case -1016498506:
            default:
               if (var2 == this.s) {
                  var13 = (341236593) / 16 ^ -1037296893;
               } else {
                  var13 = -1151588140 - 1530298846 - (978229467) + (-1651349350);
               }
               continue;
            case -1016498505:
               dA.w(0);
            case -1016498507:
               var86 = 0;
               var13 = -1848445673;
               var13 = M.df(var13, -1643469846);
               break;
            case -1016498504:
               BlockState var3 = var1.world.getBlockState(this.h);
               boolean var4 = var1.player.getAbilities().creativeMode;
               if (var2 >= 0) {
                  var13 = 1996211805;
                  var13 = M.dh(var13, 1719481008);
               } else {
                  var13 = 419162630;
                  var13 = M.dg(var13, 242986937);
               }

               while (true) {
                  switch (var13) {
                     case 1614009970:
                        if (var3.isToolRequired()) {
                           var13 = -1165632937;
                           var13 = M.dl(var13, 1150617242);
                        } else {
                           var13 = Math.max((2113852919) * (-1304805829), 713444993)
                                 * (2055774631)
                              + (-55607471);
                        }
                        continue;
                     case 1614009971:
                        if (!var4) {
                           var13 = Math.max(1293910206 ^ -934476894, 1903751457)
                              - 1721414062
                              - -1431672575;
                        } else {
                           var13 = Math.max(2113852919 * (-1304805829), 713444993)
                                 * 2055774631
                              + -55607471;
                        }
                        continue;
                     case 1614009972:
                        if (bi.a()) {
                           var13 = -270324374;
                           var13 = M.dk(var13, -997365187);
                        } else {
                           var13 = 419162630;
                           var13 = M.dj(var13, 826755627);
                        }
                        continue;
                     case 1614009973:
                        return false;
                     case 1614009974:
                        var86 = 1;
                        var13 = Math.max(Math.max(575544868, 1035841495), -2042173083)
                           - -1988000539
                           - 1788974310;
                        break;
                     case 1614009975:
                     default:
                        if (var2 < 9) {
                           var13 = -347350744;
                           var13 = M.di(var13, 77417902);
                        } else {
                           var13 = (419162630 * -4303129 + -434209922)
                                 * (510721067)
                              + (416989569);
                        }
                        continue;
                     case 1614009976:
                        var86 = 0;
                        var13 = 575544868;
                        var13 = M.dm(var13, -1674963092);
                        break;
                     case 1614009977:
                        int var5 = -1;
                        float var6 = Float.intBitsToFloat(-1082130432);
                        int var7 = 0;
                        int var8 = 0;
                        var13 = -1494023563;
                        var13 = M.dJ(var13, 3991871);

                        label280:
                        while (true) {
                           switch (var13) {
                              case 349437147:
                                 this.y = "chi co cong cu bi cam (Silk Touch tren ice)";
                                 var13 = Math.max(
                                       Math.max(
                                          ((-1310147694) - 859270967) * 181790189,
                                          -1941519159
                                       ),
                                       71194892
                                    )
                                    + (278242259);
                                 continue;
                              case 349437148:
                                 if (this.y == null) {
                                    var13 = 276625188;
                                    var13 = M.db(var13, 271447583);
                                 } else {
                                    var13 = -1310147694;
                                    var13 = M.da(var13, 1544181224);
                                 }
                                 continue;
                              case 349437149:
                                 return false;
                              case 349437150:
                              default:
                                 if (var8 < 9) {
                                    var13 = -860589518;
                                    var13 = M.cQ(var13, -906084111);
                                 } else {
                                    var13 = (524501375) / (12) + (305728705);
                                 }
                                 continue;
                              case 349437151:
                                 return false;
                              case 349437152:
                                 if (var5 < 0) {
                                    var13 = -1149064944
                                          / (13)
                                          / 14
                                          * (-990835473)
                                       + -2019107547;
                                 } else {
                                    var13 = -1417038676;
                                    var13 = M.cZ(var13, -965069575);
                                 }
                                 continue;
                              case 349437153:
                                 this.r = var2;
                                 this.s = var5;
                                 var1.player.getInventory().setSelectedSlot(var5);
                                 return (boolean)(1);
                              case 349437154:
                           }

                           int var9 = (var2 + var8) % 9;
                           ItemStack var10 = var1.player.getInventory().getStack(var9);
                           if (!var10.canMine(var3, var1.world, this.h, var1.player)) {
                              var13 = Math.max(773541007 + (10966356), -178332874)
                                    * -1760313011
                                 ^ -51427907;
                           } else {
                              var13 = -263864486
                                    / 13
                                    * (231999647)
                                    / 10
                                 + (1214903043);
                           }

                           label278:
                           while (true) {
                              switch (var13) {
                                 case 1233162741:
                                    throw null;
                                 case 1233162742:
                                    if (var10.isSuitableFor(var3)) {
                                       var13 = -517693859;
                                       var13 = M.cU(var13, -155444669);
                                    } else {
                                       var13 = (283633703) + (-966926155) - -1916455196;
                                    }
                                    continue;
                                 case 1233162743:
                                    var86 = 1;
                                    var13 = 1026164692;
                                    var13 = M.cV(var13, -317382004);
                                    break;
                                 case 1233162744:
                                    var86 = 0;
                                    var13 = Math.max(1026164692 ^ 1959502238, -786048510)
                                       ^ 2001014618;
                                    break;
                                 case 1233162745:
                                    var13 = 1306747741 + (734604466)
                                       ^ 808190449;
                                    continue;
                                 case 1233162746:
                                 default:
                                    var13 = 1306747741 + 734604466 ^ 808190449;
                                    continue;
                                 case 1233162747:
                                    if (b(this.i, var3, var10)) {
                                       var13 = (1076110003 + (-104763816)) * 180627817
                                             + (-485665481)
                                          ^ -1453587389;
                                    } else {
                                       var13 = (-1429388222)
                                             * -84071165
                                             / 6
                                             / (16)
                                          + 1841042932
                                          - (607640843);
                                    }
                                    continue;
                                 case 1233162748:
                                    if (!var4) {
                                       var13 = 148409579;
                                       var13 = M.cR(var13, -739770762);
                                    } else {
                                       var13 = Math.max(-517693859, -103062790)
                                             / 9
                                             / (8)
                                             / 9
                                          ^ -1233321138;
                                    }
                                    continue;
                                 case 1233162749:
                                    if (var3.isToolRequired()) {
                                       var13 = -428758743;
                                       var13 = M.cT(var13, 2058558655);
                                    } else {
                                       var13 = -517693859;
                                       var13 = M.cS(var13, -1064794505);
                                    }
                                    continue;
                                 case 1233162750:
                                    var8++;
                                    var13 = (-1494023563) - (-1724661950) - (-118798763);
                                    continue label280;
                              }

                              int var11;
                              float var12;
                              switch (var13) {
                                 case 1050978577:
                                    iu.u(-1, -1);
                                    kF.j(
                                       32,
                                       (boolean)(0),
                                       (boolean)(0),
                                       Float.intBitsToFloat(1065353216),
                                       Float.intBitsToFloat(-1082130432),
                                       1,
                                       -1,
                                       -8,
                                       2,
                                       2,
                                       -3
                                    );
                                 case 1050978576:
                                 default:
                                    var11 = var86;
                                    if (var4) {
                                       var13 = -287291197 * (-261415557)
                                          - 1951621741
                                          - (1999817968)
                                          - (-387948581);
                                    } else {
                                       var13 = -1036725180 * (283877891)
                                          + (-1010960210);
                                    }

                                    float var84;
                                    switch (var13) {
                                       case -1826914951:
                                       default:
                                          var84 = Float.intBitsToFloat(1065353216);
                                          var13 = (
                                                (-1537688471) + 791710529
                                                   ^ -1616851323
                                                   ^ 1163953392
                                             )
                                             - 486754633;
                                          break;
                                       case -1826914950:
                                          var84 = var10.getMiningSpeedMultiplier(var3);
                                          var13 = (
                                                (-1537688471) + 791710529
                                                   ^ -1616851323
                                                   ^ 1163953392
                                             )
                                             - 486754633;
                                          break;
                                       case -1826914949:
                                          return false;
                                    }

                                    switch (var13) {
                                       case -330972011:
                                          throw null;
                                       case -330972010:
                                       default:
                                          var12 = var84;
                                          if (var5 >= 0) {
                                             var13 = -1917134115 / (15) - -1131368513;
                                          } else {
                                             var13 = (493463349) + 825763772
                                                ^ 327475523
                                                ^ 1727280423;
                                          }
                                    }
                              }

                              while (true) {
                                 switch (var13) {
                                    case 1003559569:
                                       if (var7 != 0) {
                                          var13 = (-587066523) + 499795844 + 1090830253;
                                       } else {
                                          var13 = 493463349 + 825763772
                                             ^ 327475523
                                             ^ 1727280423;
                                       }
                                       break;
                                    case 1003559570:
                                       throw null;
                                    case 1003559571:
                                       if (!(var12 > var6)) {
                                          var13 = 298372459;
                                          var13 = M.cX(var13, -631294033);
                                          continue label278;
                                       }

                                       var13 = 493463349;
                                       var13 = M.cY(var13, -1539298820);
                                       break;
                                    case 1003559572:
                                    default:
                                       if (var11 != 0) {
                                          var13 = -1984936730;
                                          var13 = M.cW(var13, -704179466);
                                       } else {
                                          var13 = (-587066523) + (499795844) + 1090830253;
                                       }
                                       break;
                                    case 1003559573:
                                       var6 = var12;
                                       var5 = var9;
                                       var7 = var11;
                                       var13 = 1306747741 + 734604466 ^ 808190449;
                                       continue label278;
                                    case 1003559574:
                                       if (var11 != var7) {
                                          var13 = 1306747741 + 734604466
                                             ^ 808190449;
                                          continue label278;
                                       }

                                       var13 = -465408586 - (1517876331) ^ -1307024424;
                                 }
                              }
                           }
                        }
                  }

                  switch (var13) {
                     case 1234867723:
                        break label290;
                     case 1234867724:
                     default:
                        int var14 = var86;
                        byte[] var15 = new byte[9];
                        byte[] var16 = new byte[9];
                        byte[] var17 = new byte[9];
                        float[] var18 = new float[9];
                        int var19 = 0;
                        var13 = 1860801184;
                        var13 = M.dn(var13, -1509683955);

                        label243:
                        while (true) {
                           int var20;
                           ItemStack var21;
                           switch (var13) {
                              case -2007590092:
                                 this.r = var2;
                                 this.s = var19;
                                 var1.player.getInventory().setSelectedSlot(var19);
                                 return (boolean)(1);
                              case -2007590091:
                                 var20 = (var2 + var19) % 9;
                                 var21 = var1.player.getInventory().getStack(var20);
                                 if (!var21.canMine(var3, var1.world, this.h, var1.player)) {
                                    var13 = -866106292;
                                    var13 = M.dq(var13, -1598945220);
                                 } else {
                                    var13 = 164829229;
                                    var13 = M.dp(var13, 1736947393);
                                 }
                                 break;
                              case -2007590090:
                              default:
                                 if (var19 < 9) {
                                    var13 = (-1196178525 * (-713853525) ^ 8332433)
                                       - (-950084529)
                                       + (1173122836);
                                 } else {
                                    var13 = 576696741;
                                    var13 = M.do(var13, -1995570019);
                                 }
                                 continue;
                              case -2007590089:
                                 return false;
                              case -2007590088:
                                 var19 = bi.j(var2, var4, (boolean)var14, var15, var16, var17, var18);
                                 if (var19 < 0) {
                                    var13 = 1870356060;
                                    var13 = M.dF(var13, 1902301220);
                                 } else {
                                    var13 = (Math.max(-1926537640, 364160408) + 677175603)
                                             * -702791981
                                          + 1665644988
                                       ^ -1295751623;
                                 }
                                 continue;
                              case -2007590087:
                                 return (boolean)((int)-2128962136L ^ true);
                              case -2007590086:
                                 this.y = "chi co cong cu bi cam (Silk Touch tren ice)";
                                 var13 = 2096104789;
                                 var13 = M.dI(var13, 132466142);
                                 continue;
                              case -2007590085:
                                 if (this.y == null) {
                                    var13 = -1688135796;
                                    var13 = M.dH(var13, 1618508828);
                                 } else {
                                    var13 = 2096104789;
                                    var13 = M.dG(var13, -1020221799);
                                 }
                                 continue;
                           }

                           label241:
                           while (true) {
                              switch (var13) {
                                 case 631884533:
                                 default:
                                    var13 = -1405145727;
                                    var13 = M.dr(var13, -1298501100);
                                    continue;
                                 case 631884534:
                                    var16[var20] = (byte)(1);
                                    var13 = -1405145727;
                                    var13 = M.du(var13, -1825736339);
                                    continue;
                                 case 631884535:
                                    if (var14 != 0) {
                                       var13 = -936991073 - (-1568875611);
                                    } else {
                                       var13 = -136316998;
                                       var13 = M.dv(var13, -1753529158);
                                    }
                                    continue;
                                 case 631884536:
                                    if (var4) {
                                       var13 = -1590961824;
                                       var13 = M.dA(var13, 66921599);
                                    } else {
                                       var13 = 1156347652;
                                       var13 = M.dz(var13, -2108951212);
                                    }
                                    break;
                                 case 631884537:
                                    var17[var20] = (byte)(1);
                                    var13 = -136316998;
                                    var13 = M.dy(var13, -990498690);
                                    continue;
                                 case 631884538:
                                    if (var21.isSuitableFor(var3)) {
                                       var13 = 1753685627;
                                       var13 = M.dx(var13, 1698431987);
                                    } else {
                                       var13 = -136316998;
                                       var13 = M.dw(var13, 1109099614);
                                    }
                                    continue;
                                 case 631884539:
                                    var19++;
                                    var13 = 1860801184;
                                    var13 = M.dE(var13, -295456367);
                                    continue label243;
                                 case 631884540:
                                    var15[var20] = (byte)(1);
                                    if (b(this.i, var3, var21)) {
                                       var13 = 605918321;
                                       var13 = M.dt(var13, -2054720079);
                                    } else {
                                       var13 = 1166464072;
                                       var13 = M.ds(var13, -1348221754);
                                    }
                                    continue;
                                 case 631884541:
                                    cV.values();
                                    var13 = 1773430395;
                                    var13 = M.cO(var13, 1834393247);
                                    continue;
                              }

                              float var10002;
                              label238:
                              while (true) {
                                 switch (var13) {
                                    case -903314894:
                                       var10002 = var21.getMiningSpeedMultiplier(var3);
                                       var13 = 484998458;
                                       var13 = M.dC(var13, -742816674);
                                       break label238;
                                    case -903314893:
                                       ct.d(-4139, 3);
                                       ai.r(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("22qrh1pe4ur8c", 32) ^ 2200977149392809228L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("dv9polq56d95a", 32) ^ 6942079672912356522L),
                                          100,
                                          1,
                                          -4,
                                          0,
                                          10,
                                          2
                                       );
                                       var13 = -1356959098;
                                       var13 = M.cP(var13, 1942499608);
                                       break;
                                    case -903314892:
                                    default:
                                       var10002 = Float.intBitsToFloat(1065353216);
                                       var13 = 484998458;
                                       var13 = M.dB(var13, 942406282);
                                       break label238;
                                 }
                              }

                              while (true) {
                                 switch (var13) {
                                    case 1860712600:
                                    default:
                                       var18[var20] = var10002;
                                       var13 = -1405145727;
                                       var13 = M.dD(var13, -955063516);
                                       continue label241;
                                    case 1860712601:
                                       fl.a();
                                       jT.g(
                                          0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("6lfd97e29nqqb", 32) ^ 3079803793284262731L),
                                          100,
                                          2,
                                          2
                                       );
                                       var13 = -863221780
                                          - (283625108)
                                          - (1351749106)
                                          + 1123997136;
                                 }
                              }
                           }
                        }
                  }
               }
         }

         switch (var13) {
            case 998156409:
            default:
               return (boolean)var86;
            case 998156410:
               break label290;
         }
      }

      bR.q(2, Double.longBitsToDouble(Long.parseUnsignedLong("7jkf63rlo3ddf", 32) ^ -5046311836970797649L));
      tj.d(0, 2);
      return (boolean)((int)632818215L ^ true);
   }

   private void D(MinecraftClient var1) {
      int var2 = -1296579942 + 1327605817 ^ -1612439586;

      while (true) {
         switch (var2) {
            case -1640139510:
               jA.b(15);
               var2 = ((-757057281) - (1225123004))
                     * -144693435
                     / 10
                     * 1946533185
                  + -156719746;
               break;
            case -1640139509:
               if (var1.player != null) {
                  var2 = 1306434177;
                  var2 = M.bR(var2, -1021128267);
               } else {
                  var2 = 1222787792;
                  var2 = M.bQ(var2, -816934969);
               }
               break;
            case -1640139508:
               var1.interactionManager.cancelBlockBreaking();
               var2 = (937888429) - -822612691 + (894326673);
               break;
            case -1640139507:
            default:
               this.t = this.t + (Long.parseUnsignedLong("9kn5fuokj1cue", 32) ^ -7323785422223395889L);
               this.u = (boolean)(0);
               this.F();
               if (this.w) {
                  var2 = 1854746698;
                  var2 = M.bL(var2, 188286476);
               } else {
                  var2 = (937888429) - (-822612691) + (894326673);
               }
               break;
            case -1640139506:
               var1.player.getInventory().setSelectedSlot(this.r);
               var2 = (1222787792) + 495009165 ^ -127994547;
               break;
            case -1640139505:
               if (var1.player.getInventory().getSelectedSlot() == this.s) {
                  var2 = -1143741449;
                  var2 = M.bT(var2, 1754291383);
               } else {
                  var2 = 1222787792;
                  var2 = M.bS(var2, -1552826783);
               }
               break;
            case -1640139504:
               this.r = -1;
               this.s = -1;
               this.h = null;
               this.i = null;
               this.j = (boolean)(0);
               this.k = null;
               this.w = (boolean)(0);
               this.v = (boolean)(0);
               return;
            case -1640139503:
               if (this.s >= 0) {
                  var2 = Math.max(
                           (-466411585) - (193640568) ^ 1125430277, 928846862
                        )
                        / (14)
                     ^ -1647760937;
               } else {
                  var2 = 1222787792;
                  var2 = M.bP(var2, -1649165288);
               }
               break;
            case -1640139502:
               if (this.l == null) {
                  var2 = 82299209;
                  var2 = M.bM(var2, 109753469);
               } else {
                  var2 = 937888429 - (-822612691) + 894326673;
               }
               break;
            case -1640139501:
               if (var1.interactionManager != null) {
                  var2 = 145361318;
                  var2 = M.bO(var2, -1972221495);
               } else {
                  var2 = 937888429;
                  var2 = M.bN(var2, 1385093088);
               }
         }
      }
   }

   private void E() {
      this.t = this.t + (Long.parseUnsignedLong("9e47ihki5thuq", 32) ^ -7561277086340560933L);
      this.F();
      this.f = null;
      this.g = null;
      this.h = null;
      this.i = null;
      this.j = (boolean)(0);
      this.k = null;
      this.l = null;
      this.m.clear();
      this.n = Set.of();
      this.r = -1;
      this.s = -1;
      this.u = (boolean)(0);
      this.v = (boolean)(0);
      this.w = (boolean)(0);
   }

   private void F() {
      int var2 = Math.max(1841845427, 1067964521) - 779797015 ^ 199448481;

      while (true) {
         switch (var2) {
            case 883868987:
               var2 = -1880903976;
               var2 = M.dK(var2, -1075660141);
               break;
            case 883868988:
               bB.n(2, 127);
               ey.z(-1, 1, -1, -1);
               return;
            case 883868989:
            default:
               try {
                  BuildRepairBridge.uninstall(this);
               } catch (LinkageError var3) {
                  var2 = -861162310;
                  var2 = M.dL(var2, 805921690);
                  switch (var2) {
                     case -2027604457:
                     default:
                        break;
                     case -2027604456:
                        dz.r(1, -4, -5, 3);
                  }

                  ReportOnce.report("AutoBuild repair hook release", var3);
                  var2 = Math.max(-1880903976, 1274001258) * -829756847
                        - -124548242
                     ^ -40425170
                     ^ -1641444084;
                  break;
               }

               var2 = Math.max(
                     (1074487616) / 6 / (2) / (11),
                     654585202
                  )
                  - -229283785;
               break;
            case 883868990:
               return;
         }
      }
   }

}
