package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import com.nnpg.aliceclient.bridge.builtin.OptimizationBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.InvUtils;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class tk {
   private static final Logger a = LoggerFactory.getLogger("ALICE Navigation");
   private long b;
   private long c;
   public static final int d = 12;
   public static final int e = 6000;
   public static final long f = 8000000L;
   public static final int g = 8;
   public static final int h = 16;
   public static final int i = 64;
   public static final int j = 120000;
   public static final int k = 16;
   private static final long l = 10000000000L;
   private final pG m = new pG();
   private final jk n = new jk();
   private nB o;
   private volatile boolean p;
   private volatile long q;
   private volatile gZ r;
   private volatile int s = 60000;
   private List<BlockPos> t = List.of();
   private BlockPos u;
   private int v = 16;
   public static final int w = 3;
   public static final int x = 40;
   public static final int y = 320;
   private int z;
   private BlockPos A;
   private int B;
   private BlockPos C;
   private List<BlockPos> D = List.of();
   private int E = 16;
   private int F;
   private boolean G;
   private List<BlockPos> H = List.of();
   private long I;
   private volatile Consumer<String> J;
   private final Map<tC, Integer> K = new HashMap<>();
   private Object L;
   private Object M;
   private final po N = new po();
   public static final String O;
   private Object P;
   private Object Q;
   public static final int R = 3;
   public static final int S = 3;
   private eR T;
   private final Map<Long, Integer> U = new HashMap<>();
   private nB V;
   private int W = -1;
   public static final double X = 8.0;
   public static final double Y = 400.0;
   private nt Z;
   private long aa;
   private List<BlockPos> ab = List.of();
   private cO ac = bc();
   private long ad;
   public static final int ae = 3;
   public static final int af = 200;
public static int a(int var0) {
      return Math.min(
         320,
         (40) << Math.min(Math.max(0, var0), 3)
      );
   }

   public void b(BlockPos var1, int var2) {
      int var3 = (Math.max(-760440447, 398013392) - (-75980102)) / (16)
         + (-337717988)
         + (1337142375);

      while (true) {
         switch (var3) {
            case 1029048978:
               return;
            case 1029048979:
               this.U.merge(var1.asLong(), var2, Math::max);
               var3 = -531239712;
               var3 = hn.eP(var3, 1159758188);
               break;
            case 1029048980:
            default:
               if (var1 != null) {
                  var3 = Math.max(-576202118 * -176430125, -17069451)
                     - 89863675;
               } else {
                  var3 = -531239712;
                  var3 = hn.eO(var3, -208143740);
               }
               break;
            case 1029048981:
               GrimCombatCoordinator.finishEmergencyMainhandBridgeClick(
                  Long.parseUnsignedLong("4feoojls57m1r", 32) ^ -5168752061945468977L, (boolean)(1)
               );
               return;
         }
      }
   }

   private Set<Long> c(MinecraftClient var1) {
      int var3 = -397990578;
      var3 = hn.hW(var3, -2099586330);

      while (true) {
         switch (var3) {
            case 1795511984:
            default:
               if (!this.U.isEmpty()) {
                  var3 = -796100378;
                  var3 = hn.hS(var3, -1729606939);
               } else {
                  var3 = -937348003;
                  var3 = hn.hR(var3, 764194130);
               }
               break;
            case 1795511985:
               wk.d(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1056964608),
                  Float.intBitsToFloat(-1082130432)
               );
            case 1795511986:
               return Set.of();
            case 1795511987:
               int var2 = var1.player.age;
               this.U
                  .values()
                  .removeIf(
                     var1x -> (boolean)(var1x > var2 && var1x - var2 <= (72000) ? (int)-87668284L ^ true : (int)1702840792L ^ true)
                  );
               return Set.copyOf(this.U.keySet());
            case 1795511988:
               if (var1 != null) {
                  var3 = -1617115674;
                  var3 = hn.hU(var3, 164071260);
               } else {
                  var3 = -937348003;
                  var3 = hn.hT(var3, -1682689757);
               }
               break;
            case 1795511989:
               if (var1.player == null) {
                  var3 = -937348003;
                  var3 = hn.hV(var3, -2006022185);
               } else {
                  var3 = Math.max(-684590794, 1933393404) ^ 406350671;
               }
         }
      }
   }

   public void d(eR var1) {
      this.T = var1;
   }

   public static double e(BlockState var0, BlockState var1) {
      int var2 = -270770453;
      var2 = hn.gO(var2, -2097842676);

      while (true) {
         switch (var2) {
            case -1346997069:
               py.I(
                  (boolean)((int)-1663844518L ^ true),
                  (boolean)((int)353898103L ^ true),
                  Long.parseUnsignedLong("7t0506mngbl4o", 32) ^ 9115461798227989653L,
                  Long.parseUnsignedLong("b0pv9nulfltom", 32) ^ -5735358591016437989L,
                  1,
                  5
               );
               sk.o(8, 0);
               var2 = Math.max(
                     (-1328786512 + 616965799) / (14), -124996088
                  )
                  - (-1232101841)
                  + -1891403479;
               break;
            case -1346997068:
               if (var1.isAir()) {
                  var2 = (1215682448 ^ 1617337762 ^ -2021502470) / (2)
                     + -497512882
                     + -174761853;
               } else {
                  var2 = -961533552;
                  var2 = hn.gM(var2, -1727282814);
               }
               break;
            case -1346997067:
               return Double.longBitsToDouble(Long.parseUnsignedLong("8mk3aagrj2oif", 32) ^ -8408103594364935601L);
            case -1346997066:
               return Double.longBitsToDouble(Long.parseUnsignedLong("1f5k980uuu3as", 32) ^ -6312206918703182500L);
            case -1346997065:
               if (var1.getCollisionShape(EmptyBlockView.INSTANCE, BlockPos.ORIGIN).isEmpty()) {
                  var2 = -478752415 ^ -1060866313 ^ -1945840855;
               } else {
                  var2 = ((1806990735) + (-1126421181) ^ 1128835983)
                        / (16)
                        / 5
                     + (-1369613538);
               }
               break;
            case -1346997064:
               if (var0.getBlock() == var1.getBlock()) {
                  var2 = 1650547066;
                  var2 = hn.gK(var2, -1395322223);
               } else {
                  var2 = 1464628571;
                  var2 = hn.gJ(var2, 216978283);
               }
               break;
            case -1346997063:
               if (!var0.isAir()) {
                  var2 = 483218572;
                  var2 = hn.gE(var2, -1780470979);
               } else {
                  var2 = 1464628571;
                  var2 = hn.gD(var2, 1507367417);
               }
               break;
            case -1346997062:
               if (!var1.getFluidState().isEmpty()) {
                  var2 = (-974980801) / 15 + (1130935741)
                     ^ -1277510506
                     ^ 602153052;
               } else {
                  var2 = 1806990735;
                  var2 = hn.gN(var2, -523569161);
               }
               break;
            case -1346997061:
               return Double.longBitsToDouble(Long.parseUnsignedLong("fpjp4mrrikiv5", 32) ^ -4848647580568368155L);
            case -1346997060:
            default:
               if (var0 != null) {
                  var2 = (
                        Math.max(-1793936248 + (1838602893), 1609612197)
                           ^ -1142406022
                     )
                     - (878873382);
               } else {
                  var2 = 1464628571 / (4) + -809819225 - 903334972;
               }
               break;
            case -1346997059:
               return Double.longBitsToDouble(Long.parseUnsignedLong("dhbvbqtg8172o", 32) ^ 7448931618963627096L);
            case -1346997058:
               if (var1 != null) {
                  var2 = Math.max(
                        Math.max((-1866385592) + (558907535), 1673959785),
                        -1309134093
                     )
                     ^ -865014319;
               } else {
                  var2 = 1464628571 / (4) + -809819225 - (903334972);
               }
               break;
            case -1346997057:
               return Double.longBitsToDouble(Long.parseUnsignedLong("aep8utmedql9r", 32) ^ -1781984071667329733L);
            case -1346997056:
               if (!var0.getFluidState().isEmpty()) {
                  var2 = 1528246040;
                  var2 = hn.gI(var2, 1969154969);
               } else {
                  var2 = 1134348541;
                  var2 = hn.gH(var2, -1828936003);
               }
               break;
            case -1346997055:
               if (var1 != null) {
                  var2 = 1176974924;
                  var2 = hn.gL(var2, 1143641022);
               } else {
                  var2 = (1215682448 ^ 1617337762 ^ -2021502470) / 2
                     + (-497512882)
                     + (-174761853);
               }
               break;
            case -1346997054:
               if (var0.isReplaceable()) {
                  var2 = -510641467;
                  var2 = hn.gG(var2, 568624708);
               } else {
                  var2 = 1528246040;
                  var2 = hn.gF(var2, -578060946);
               }
         }
      }
   }

   public static double f(nB var0, nB var1, int var2, int var3, int var4) {
      return e(var0.i(var2, var3, var4), var1.i(var2, var3, var4));
   }

   private nB g(BlockPos var1, List<BlockPos> var2, int var3, int var4) {
      int var7 = -1440770219;
      var7 = hn.dV(var7, -1641143190);
      eR var5;
      switch (var7) {
         case 171168574:
            return null;
         case 171168575:
         default:
            var5 = this.T;
            if (var5 != null) {
               var7 = 1690530319;
               var7 = hn.dP(var7, -1837217443);
            } else {
               var7 = Math.max((1419324125) + (1523993751), 5122091) - (305296610);
            }
      }

      while (true) {
         switch (var7) {
            case -300174522:
               World var6 = var5.schematicWorld();
               if (var6 == null) {
                  var7 = -668406200;
                  var7 = hn.dS(var7, 112911918);
               } else {
                  var7 = 638610689;
                  var7 = hn.dR(var7, -1841823896);
               }

               nB var10000;
               switch (var7) {
                  case 1262854214:
                  default:
                     var10000 = null;
                     var7 = -446913597;
                     var7 = hn.dT(var7, -151252873);
                     break;
                  case 1262854215:
                     rO.f(
                        1,
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(-1090519040),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eg1up5mkjg7he", 32) ^ -2889101845799100882L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2qbdprb8lpjro", 32) ^ 7867148473552654200L),
                        (boolean)(1),
                        Float.intBitsToFloat(0),
                        255,
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(1065353216),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6dprspbg8b0t4", 32) ^ 2796028154459030436L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8j03b26r4r3hd", 32) ^ -8538707169677308371L),
                        (boolean)((int)2091096428L ^ true),
                        Float.intBitsToFloat(-1090519040),
                        -1
                     );
                  case 1262854213:
                     var10000 = nB.e(var6, var1, var2, var3, var4);
                     var7 = -446913597;
                     var7 = hn.dU(var7, 1609361254);
               }

               switch (var7) {
                  case -1967009480:
                     throw null;
                  case -1967009479:
                  default:
                     return var10000;
               }
            case -300174521:
            default:
               if (var5.glassBudget() <= 0) {
                  var7 = 1419324125;
                  var7 = hn.dQ(var7, -1311947121);
               } else {
                  var7 = -1378141796 + (1077967274);
               }
               break;
            case -300174520:
               return null;
            case -300174519:
               return null;
         }
      }
   }

   public nt h() {
      return this.Z;
   }

   private void i(BlockPos var1, boolean var2, cW var3, int var4, boolean var5) {
      int var6 = -46504701;
      var6 = hn.fS(var6, -1031096489);

      while (true) {
         switch (var6) {
            case 1980195593:
            default:
               if (var1 == null) {
                  var6 = Math.max(
                        (-2099064451) / 4 / 13, -561450687
                     )
                     - -2020562220;
               } else {
                  var6 = Math.max((1594217126) + (-2030301855), -2103263308)
                        / 9
                     - (-2028649452);
               }
               break;
            case 1980195594:
               nt var10001 = new nt;
               long var10003 = this.aa = this.aa + (Long.parseUnsignedLong("4ravstqt3650c", 32) ^ 5596845064194298893L);
               long var10004 = System.currentTimeMillis();
               BlockPos var10005 = var1.toImmutable();
               if (var3 == null) {
                  var6 = -110313026;
                  var6 = hn.fQ(var6, 66801030);
               } else {
                  var6 = 1587051098;
                  var6 = hn.fP(var6, 1477542923);
               }

               cW var10007;
               label28:
               while (true) {
                  switch (var6) {
                     case -1587180700:
                        var10007 = var3;
                        var6 = -1630684279;
                        var6 = hn.fR(var6, -42645266);
                        break label28;
                     case -1587180699:
                     default:
                        var10007 = cW.b;
                        var6 = Math.max(
                              (-1630684279) * (916514421) - 568668523,
                              -592721720
                           )
                           ^ -1569537148;
                        break label28;
                     case -1587180698:
                        cR.g(0, -1, (boolean)((int)-2099991038L ^ true));
                        ct.k(
                           1,
                           0,
                           -1,
                           1,
                           0,
                           10
                        );
                        var6 = 331439727;
                        var6 = hn.fO(var6, -973619524);
                  }
               }

               switch (var6) {
                  case -968074826:
                  default:
                     var10001./* $VF: Unable to resugar constructor */<init>(var10003, var10004, var10005, var2, var10007, var4, var5);
                     this.Z = var10001;
                     return;
                  case -968074825:
                     throw null;
               }
            case 1980195595:
               ow.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("89usn5rm9lrfh", 32) ^ -4277690468254683663L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5ureubkc3c485", 32) ^ 6957461490776805637L)
               );
               var6 = Math.max((19945715) + -1682257521 + 560425373, -1457717411)
                  ^ -1966249733;
               break;
            case 1980195596:
               return;
         }
      }
   }

   private void j(BlockPos var1, co var2) {
      int var4 = (1390655093) * (-1454056381)
         - (-2066348881)
         - 1296862465
         - (-117042971);

      while (true) {
         int var10000;
         switch (var4) {
            case -1298093564:
               return;
            case -1298093563:
               if (!var2.a()) {
                  var4 = (1722107523) / 11 / 9 ^ -1280719017;
               } else {
                  var4 = Math.max(-463997927 ^ 430171566, 245426510)
                        * (14659659)
                        / 3
                     + -1502128448;
               }
               continue;
            case -1298093562:
               if (var2.f()) {
                  var4 = 1090414011;
                  var4 = hn.dK(var4, 30279315);
               } else {
                  var4 = -1049454032;
                  var4 = hn.dJ(var4, -639497249);
               }
               continue;
            case -1298093560:
               var10000 = 1;
               var4 = Math.max(-150116261, -826919533) - (667878378) ^ -701991617;
               break;
            case -1298093559:
               if (var2.d().isEmpty()) {
                  var4 = -463997927;
                  var4 = hn.dL(var4, 1444734049);
               } else {
                  var4 = Math.max((-1049454032) / (5), -720093721) - 111911870
                     ^ 1584464971;
               }
               continue;
            case -1298093558:
            default:
               if (var2 == null) {
                  var4 = (-755576999) / 8 / 5 ^ 1283419956;
               } else {
                  var4 = -656593223;
                  var4 = hn.dI(var4, -1010998929);
               }
               continue;
            case -1298093557:
               nq.m(
                  Long.parseUnsignedLong("4f1tco24b8b11", 32) ^ 5154278241476029483L,
                  Long.parseUnsignedLong("6v66m2ot1tjv4", 32) ^ 8041412525622743013L,
                  31
               );
            case -1298093561:
               var10000 = 0;
               var4 = Math.max(-150116261, -826919533) - 667878378 ^ -701991617;
         }

         switch (var4) {
            case 420876621:
               oX.A(-1, -1);
               com.nnpg.aliceclient.access.b.G.r(
                  0, -5, (boolean)(1), -1
               );
            case 420876622:
            default:
               int var3 = var10000;
               if (var3 != 0) {
                  var4 = 1195475205 + (-1080749258);
               } else {
                  var4 = 1699556137;
                  var4 = hn.dM(var4, -823653339);
               }

               cW var10003;
               switch (var4) {
                  case 114725947:
                  default:
                     var10003 = cW.a;
                     var4 = 1428697838;
                     var4 = hn.dN(var4, -2065688632);
                     break;
                  case 114725948:
                     az.a();
                     iQ.n(
                        (boolean)((int)-1964696667L ^ true),
                        2,
                        2,
                        (boolean)(1),
                        (boolean)((int)-829844787L ^ true),
                        -1,
                        (boolean)(0)
                     );
                  case 114725949:
                     var10003 = var2.h();
                     var4 = 1428697838;
                     var4 = hn.dO(var4, -29270138);
               }

               switch (var4) {
                  case 422770281:
                     return;
                  case 422770282:
                  default:
                     this.i(var1, (boolean)var3, var10003, var2.g(), var2.i());
                     return;
               }
         }
      }
   }

   public void k(Consumer<String> var1) {
      this.J = var1;
   }

   private void l(String var1) {
      int var4 = -1082011777;
      var4 = hn.gb(var4, -1403304470);

      while (true) {
         switch (var4) {
            case 135139333:
            default:
               Consumer var2 = this.J;
               if (var2 != null) {
                  var4 = 189403019;
                  var4 = hn.fZ(var4, -465210006);
               } else {
                  var4 = 507165720;
                  var4 = hn.fY(var4, -29462517);
               }

               while (true) {
                  switch (var4) {
                     case -101942173:
                        throw null;
                     case -101942172:
                        return;
                     case -101942171:
                     default:
                        MinecraftClient var3 = MinecraftClient.getInstance();
                        var3.execute(() -> var2.accept(var1));
                        var4 = 507165720;
                        var4 = hn.ga(var4, 632825501);
                  }
               }
            case 135139334:
               ci.e(Double.longBitsToDouble(Long.parseUnsignedLong("8ldbpf2hpjoli", 32) ^ -5384764220403752270L));
               kz.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("40jbnm3gkitlp", 32) ^ 9204644814992799417L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2j819e9id2ubn", 32) ^ 2999442923123210615L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ct4gfvfse1smg", 32) ^ -8173452798837329200L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("80rt3h0bghucl", 32) ^ -4592084440137008747L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6f4rltch2apsb", 32) ^ 7463438660233684875L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3gga2gemerfku", 32) ^ 554297362452692638L)
               );
               var4 = (
                        Math.max(-1689859888, 1528257203) / 8
                           + -2022866471
                     )
                     / (5)
                  ^ 1329273637;
         }
      }
   }

   public boolean m() {
      return (boolean)(1);
   }

   public boolean n(MinecraftClient var1) {
      return (boolean)(0);
   }

   public boolean o(MinecraftClient var1) {
      return (boolean)(0);
   }

   public void p() {
   }

   public void q() {
   }

   public void r() {
      this.am();
      this.n.q();
   }

   public boolean s(BlockPos var1) {
      return this.z(List.of(var1));
   }

   public boolean t(BlockPos var1) {
      return this.z(List.of(var1));
   }

   public static BlockPos u(MinecraftClient var0) {
      int var4 = (-338849979 + 743629414) * (1417163923)
         - 355793297;

      while (true) {
         switch (var4) {
            case -1062533219:
               return BlockPos.ORIGIN;
            case -1062533218:
               if (var0.player == null) {
                  var4 = (-123996958 / (6) ^ -1698537821 ^ 252430612)
                     - -1436403767;
               } else {
                  var4 = (1810752228 + 242542029) / (12)
                     + (-1233641069);
               }
               break;
            case -1062533217:
               throw null;
            case -1062533216:
            default:
               if (var0 != null) {
                  var4 = 1357338235;
                  var4 = hn.ae(var4, 332770895);
               } else {
                  var4 = ((-123996958) / (6) ^ -1698537821 ^ 252430612)
                     - (-1436403767);
               }
               break;
            case -1062533215:
               BlockPos var1 = var0.player.getBlockPos();
               if (var0.world != null) {
                  var4 = (-1428708148 - -610582509) / (6) ^ -1545335331;
               } else {
                  var4 = (574809707) * (352827141) - 1035374934;
               }

               label68:
               while (true) {
                  BlockPos var2;
                  switch (var4) {
                     case 1413180353:
                        return var1;
                     case 1413180355:
                        oZ.c();
                     case 1413180354:
                     default:
                        var2 = sc.f(var0);
                        if (var2 != null) {
                           var4 = 689823107;
                           var4 = hn.ag(var4, -955419032);
                        } else {
                           var4 = 1424920331;
                           var4 = hn.af(var4, 2074831630);
                        }
                  }

                  while (true) {
                     switch (var4) {
                        case 855692111:
                        default:
                           return var2;
                        case 855692112:
                           if (!var0.player.isOnGround()) {
                              var4 = 574809707;
                              var4 = hn.aj(var4, -959775644);
                              continue label68;
                           }

                           var4 = 1291182749;
                           var4 = hn.ak(var4, -667100233);
                           break;
                        case 855692113:
                           if (sc.a(var0, var1.up()) != null) {
                              var4 = 2087501952;
                              var4 = hn.ai(var4, 675756977);
                           } else {
                              var4 = -1507617085;
                              var4 = hn.ah(var4, 1916096023);
                           }
                           break;
                        case 855692114:
                           rO.d(Double.longBitsToDouble(Long.parseUnsignedLong("3pmh8c6rmsv1i", 32) ^ -8995332905564734414L));
                           var4 = -1522098566;
                           var4 = hn.ad(var4, -769012848);
                           break;
                        case 855692115:
                           return var1.up();
                        case 855692116:
                           BlockPos var3 = v(var0, var1);
                           if (var3 != null) {
                              var4 = -1775054699;
                              var4 = hn.am(var4, 1903799872);
                              switch (var4) {
                                 case -136189897:
                                 default:
                                    return var3;
                                 case -136189896:
                                    throw null;
                              }
                           }

                           var4 = 574809707;
                           var4 = hn.al(var4, 1691756725);
                           continue label68;
                        case 855692117:
                           if (sc.a(var0, var1) != null) {
                              var4 = 574809707 * 352827141 - (1035374934);
                              continue label68;
                           }

                           var4 = Math.max(-955710862 / 13, -692525373)
                              - -659658516
                              + 2011274032
                              - 1741724212;
                     }
                  }
               }
         }
      }
   }

   private static BlockPos v(MinecraftClient var0, BlockPos var1) {
      int var12 = -134966838 / 7 ^ 2087723224;
      switch (var12) {
         case -2102793369:
            throw null;
         case -2102793368:
         default:
            Box var2 = var0.player.getBoundingBox();
            BlockPos var3 = null;
            double var4 = Double.longBitsToDouble(Long.parseUnsignedLong("9q22b6u460670", 32) ^ -7131367308057896736L);
            int var6 = -1;
            var12 = Math.max(-193589288, -592212161) * 353199173
                  + -1326139905
                  - (-885333202)
               ^ 2010055684;

            label84:
            while (true) {
               switch (var12) {
                  case 444300300:
                     int var7 = -1;
                     var12 = -20435641;
                     var12 = hn.cK(var12, 556463787);

                     label82:
                     while (true) {
                        switch (var12) {
                           case -1744465800:
                              if (var6 == 0) {
                                 var12 = -552889659;
                                 var12 = hn.cL(var12, -2068738359);
                              } else {
                                 var12 = Math.max(-1163313913 + (1655997621), 162174979)
                                    + (-1825455440)
                                    + (1930599259)
                                    + (1952673971);
                              }
                              break;
                           case -1744465798:
                              BlockPos var8 = var1.add(var6, 0, var7);
                              cM var9 = sc.a(var0, var8);
                              if (var9 == null) {
                                 var12 = 1384145753;
                                 var12 = hn.cN(var12, -798633694);
                                 break;
                              } else {
                                 var12 = 2008741126;
                                 var12 = hn.cO(var12, -159754016);

                                 while (true) {
                                    switch (var12) {
                                       case 105834866:
                                          break label84;
                                       case 105834867:
                                          var12 = (
                                                ((1384145753) + (197230559) + (765813330))
                                                      / 9
                                                   ^ -514284603
                                             )
                                             + (-2050720035);
                                          continue label82;
                                       case 105834868:
                                       default:
                                          if (Math.abs(var9.d() - var0.player.getY())
                                             > Double.longBitsToDouble(Long.parseUnsignedLong("ao3n8lj8ifopu", 32) ^ -7787030876735937730L)) {
                                             var12 = -1356586375;
                                             var12 = hn.cQ(var12, 1798518047);
                                          } else {
                                             var12 = -788227815;
                                             var12 = hn.cP(var12, -724487738);
                                          }
                                          break;
                                       case 105834869:
                                          double var10 = w(var2.minX, var2.maxX, var2.minZ, var2.maxZ, var9.e(), var9.f(), var9.g(), var9.h());
                                          if (var10 > var4) {
                                             var12 = -479515422 / (2) * (1302424411)
                                                + (-1516352240);
                                             switch (var12) {
                                                case 287113787:
                                                default:
                                                   var4 = var10;
                                                   var3 = var8;
                                                   var12 = 1384145753;
                                                   var12 = hn.cR(var12, -635178397);
                                                   continue label82;
                                                case 287113788:
                                                   break label84;
                                             }
                                          } else {
                                             var12 = (
                                                   (1384145753 + (197230559) + 765813330)
                                                         / (9)
                                                      ^ -514284603
                                                )
                                                + -2050720035;
                                             continue label82;
                                          }
                                    }
                                 }
                              }
                           case -1744465797:
                              var12 = (
                                    ((1384145753) + 197230559 + 765813330)
                                          / (9)
                                       ^ -514284603
                                 )
                                 + (-2050720035);
                              break;
                           case -1744465796:
                              ua.s(Long.parseUnsignedLong("5ac24j1ji4qcj", 32) ^ 6138481713462012306L, Long.parseUnsignedLong("6jial5g112hv6", 32) ^ 7622717491802884076L);
                           case -1744465799:
                              if (var7 == 0) {
                                 var12 = (-1476631303 + -834948112 ^ 1283662226)
                                       + (-111849795)
                                       - 781145524
                                    ^ -1652251905;
                              } else {
                                 var12 = -1163313913;
                                 var12 = hn.cM(var12, 1151950142);
                              }
                              break;
                           case -1744465795:
                              var7++;
                              var12 = -20435641;
                              var12 = hn.cS(var12, -186694081);
                              break;
                           case -1744465794:
                           default:
                              if (var7 <= 1) {
                                 var12 = Math.max(
                                       (-2131761681 - (569024564) + (-2081703515))
                                          * (-1327787151),
                                       -1675434242
                                    )
                                    - 1847544040;
                              } else {
                                 var12 = (Math.max(-337204588, 250201075) ^ -25613356)
                                       * -281819261
                                    + 816018314;
                              }
                              break;
                           case -1744465793:
                              var6++;
                              var12 = -193589288;
                              var12 = hn.cT(var12, -2146484716);
                              continue label84;
                        }
                     }
                  case 444300301:
                  default:
                     if (var6 <= 1) {
                        var12 = -1331615792
                           - 83219918
                           - -1859136010;
                     } else {
                        var12 = Math.max(875094934 + 1209116189, -807765014)
                           ^ 1715598781;
                     }
                     break;
                  case 444300302:
                     return var3;
                  case 444300303:
                     throw null;
               }
            }

            ua.i(4, Float.intBitsToFloat(1073741824));
            return null;
      }
   }

   public static double w(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      int var17 = 727030140 / 8 - (1706194920) ^ -342275045;
      switch (var17) {
         case 1948350300:
         default:
            Double var16 = lN.c(var0, var2, var4, var6, var8, var10, var12, var14);
            if (var16 != null) {
               var17 = ((776164563) + (1337171650) ^ -2088062095 ^ -1765715237)
                  + -1948086836
                  + (-1472931517);
            } else {
               var17 = ((-1631908473 / (11) ^ -1979553060) + (688851409))
                     * (-1583285219)
                  - (833244171);
            }

            switch (var17) {
               case -1663796914:
               default:
                  return var16;
               case -1663796912:
                  nX.f(-3950);
               case -1663796913:
                  return x(var0, var2, var4, var6, var8, var10, var12, var14);
            }
         case 1948350301:
            wk.j(
               Float.intBitsToFloat(-1082130432),
               13,
               -1,
               (boolean)(0),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1073741824),
               (boolean)(0),
               -6521,
               2,
               (boolean)((int)-939004707L ^ true),
               Float.intBitsToFloat(1092616192)
            );
            com.nnpg.aliceclient.access.b.ab.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("40q9g07er2ih2", 32) ^ -9203897478889256414L), 13
            );
            return qk.n(
               Double.longBitsToDouble(Long.parseUnsignedLong("45etmk9mo75c8", 32) ^ -190357750494816888L),
               2.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("4k28o15301ofd", 32) ^ 8496348600119386605L)
            );
      }
   }

   private static double x(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      int var20 = 1392515739;
      var20 = hn.fj(var20, 564217589);
      double var16;
      double var18;
      switch (var20) {
         case -1974198867:
         default:
            var16 = Math.min(var2, var10) - Math.max(var0, var8);
            var18 = Math.min(var6, var14) - Math.max(var4, var12);
            if (!(var16 <= Double.longBitsToDouble(Long.parseUnsignedLong("aen58dojolugb", 32) ^ -6387044980454917621L))) {
               var20 = Math.max(
                        (-105335176 + (209636140)) / (5), 212639093
                     )
                     * (1184472291)
                  ^ -1854262128;
            } else {
               var20 = 114870746;
               var20 = hn.fg(var20, 1376724685);
            }
            break;
         case -1974198866:
            return Double.longBitsToDouble(Long.parseUnsignedLong("5cdo0g00ggii2", 32) ^ 7622061444120988226L);
      }

      while (true) {
         double var10000;
         switch (var20) {
            case 345366060:
               throw null;
            case 345366061:
               var10000 = var16 * var18;
               var20 = -751790679;
               var20 = hn.fi(var20, 346534609);
               break;
            case 345366062:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("6kamrc7pprnsa", 32) ^ 7650168130787729290L);
               var20 = -751790679;
               var20 = hn.fh(var20, -724919556);
               break;
            case 345366063:
            default:
               if (var18 <= Double.longBitsToDouble(Long.parseUnsignedLong("33dc683u0nvnl", 32) ^ 3581916692307771125L)) {
                  var20 = 114870746 / 14 + 824088260 - (486927251);
               } else {
                  var20 = Math.max(-711850813 ^ 1255727147, 1909593560)
                        / (8)
                     ^ 447716502;
               }
               continue;
         }

         switch (var20) {
            case -487296263:
               bR.p(
                  15,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("41nsi96b95bjh", 32) ^ -9151998022990516623L)
               );
               vl.f(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1092616192)
               );
               return Double.longBitsToDouble(Long.parseUnsignedLong("ejlqsl0p72hhn", 32) ^ -6208391683836393929L);
            case -487296262:
            default:
               return var10000;
         }
      }
   }

   private static List<BlockPos> y(List<BlockPos> var0) {
      int var5 = (43626585 - 1888256595) / 11
         - -1375178075
         - -220858495;
      switch (var5) {
         case 1428342933:
         default:
            MinecraftClient var1 = MinecraftClient.getInstance();
            ArrayList var2 = new ArrayList(var0.size());
            Iterator var3 = var0.iterator();
            var5 = 362930924;
            var5 = hn.fT(var5, 1380872920);

            label53:
            while (true) {
               BlockPos var4;
               switch (var5) {
                  case -414523973:
                     return var2;
                  case -414523972:
                  default:
                     if (var3.hasNext()) {
                        var5 = 2071396363;
                        var5 = hn.fU(var5, -1187788911);
                     } else {
                        var5 = Math.max(-281259238 ^ -1979569134, 744532625)
                           ^ -2106285389;
                     }
                     continue;
                  case -414523971:
                     var4 = (BlockPos)var3.next();
                     if (var4 != null) {
                        var5 = -1521281979;
                        var5 = hn.fV(var5, 1163577035);
                     } else {
                        var5 = Math.max(-645687345 ^ -894801084, -1451810677)
                           - 321965874
                           + (455004758)
                           + (2031897689);
                     }
                     break;
                  case -414523970:
                     throw null;
               }

               while (true) {
                  ClientWorld var10000;
                  switch (var5) {
                     case -1808511993:
                        fH.k(
                           1,
                           8,
                           2,
                           11,
                           (boolean)(1),
                           2,
                           3,
                           1,
                           0,
                           (boolean)(1)
                        );
                        return null;
                     case -1808511992:
                        var5 = 362930924 * (-349108431) - (-1122892432);
                        continue label53;
                     case -1808511991:
                        var10000 = null;
                        var5 = 2069100426;
                        var5 = hn.fW(var5, 2095741479);
                        break;
                     case -1808511990:
                        var10000 = var1.world;
                        var5 = (2069100426) / (14) + -1757775502;
                        break;
                     case -1808511989:
                        var2.add(var4);
                        var5 = Math.max(-645687345 ^ -894801084, -1451810677)
                           - 321965874
                           + 455004758
                           + 2031897689;
                        continue;
                     case -1808511988:
                     default:
                        if (var1 == null) {
                           var5 = ((2131775613) * 1978911129 ^ 1878113043)
                              + 1808516963;
                        } else {
                           var5 = (30779938) / (15) / (5)
                                 + (-763380064)
                              ^ 1186090421;
                        }
                        continue;
                  }

                  switch (var5) {
                     case -1609982614:
                        dt.d();
                     case -1609982615:
                     default:
                        if (!uR.f(var10000, var4)) {
                           var5 = 934789343;
                           var5 = hn.fX(var5, 754588917);
                        } else {
                           var5 = Math.max(-645687345 ^ -894801084, -1451810677)
                              - 321965874
                              + (455004758)
                              + (2031897689);
                        }
                  }
               }
            }
         case 1428342934:
            throw null;
      }
   }

   public boolean z(List<BlockPos> var1) {
      return this.B(var1, (boolean)(0));
   }

   public boolean A(List<BlockPos> var1) {
      return this.B(var1, (boolean)(1));
   }

   private boolean B(List<BlockPos> var1, boolean var2) {
      int var8 = ((-1626766700) / (3) ^ -565536927) + (708238695);

      label278:
      while (true) {
         MinecraftClient var3;
         switch (var8) {
            case 740171450:
            default:
               if (var1 != null) {
                  var8 = -151991042 + 1039906668 - (147744173);
               } else {
                  var8 = (1337990464 ^ -1594124654 ^ 1524302917) - -1983745829;
               }
               continue;
            case 740171451:
               break label278;
            case 740171452:
               return (boolean)(0);
            case 740171453:
               if (var1.isEmpty()) {
                  var8 = (1337990464 ^ -1594124654 ^ 1524302917) - (-1983745829);
               } else {
                  var8 = -1055251152;
                  var8 = hn.bD(var8, 239459634);
               }
               continue;
            case 740171454:
               var3 = MinecraftClient.getInstance();
               if (var3 != null) {
                  var8 = Math.max(1149691584, 1445822506)
                     ^ 148742272
                     ^ 1200692688;
               } else {
                  var8 = 1071991543
                     ^ 557926843
                     ^ 1818666506
                     ^ 735661126
                     ^ 1081791608;
               }
         }

         while (true) {
            switch (var8) {
               case 425803126:
                  this.K.clear();
                  this.C = null;
                  this.D = List.of();
                  this.F = 0;
                  this.B = 0;
                  this.U.clear();
                  this.L = var3.world;
                  this.M = var3.player;
                  var8 = -894287260;
                  var8 = hn.bK(var8, -270170699);
                  break;
               case 425803127:
                  break label278;
               case 425803128:
                  return (boolean)((int)-1863987358L ^ true);
               case 425803129:
                  BlockPos var4 = u(var3);
                  if (var2) {
                     var8 = -181293029;
                     var8 = hn.bL(var8, 76773599);
                  } else {
                     var8 = (
                              ((947889869) + -900607837) / (5)
                                 + (-600790863)
                           )
                           * (-66876883)
                        + (826932624);
                  }

                  List var10000;
                  switch (var8) {
                     case -1041031797:
                        var10000 = y(var1);
                        var8 = 413351953;
                        var8 = hn.bN(var8, 780107269);
                        break;
                     case -1041031796:
                        com.nnpg.aliceclient.access.b.ac.d();
                     case -1041031798:
                     default:
                        var10000 = List.copyOf(var1);
                        var8 = 413351953;
                        var8 = hn.bM(var8, 449241973);
                  }

                  List var6;
                  switch (var8) {
                     case 1702369421:
                        sY.f(Long.parseUnsignedLong("frkcb013jpnoh", 32) ^ -157191678669824237L);
                        pq.C(
                           Double.longBitsToDouble(Long.parseUnsignedLong("1ps06j66d0ma6", 32) ^ -6696845389337700026L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dmabc7ekli4re", 32) ^ -2654471501858139282L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5f03qqshs3sg8", 32) ^ 1703621623489360392L)
                        );
                     case 1702369422:
                     default:
                        List var5 = var10000;
                        if (var5.isEmpty()) {
                           var8 = 821702792;
                           var8 = hn.bO(var8, -1652700548);
                        } else {
                           var8 = 814658932 * -51268427
                              ^ 832161662;
                        }

                        switch (var8) {
                           case -1623843719:
                           default:
                              return (boolean)((int)834915818L ^ true);
                           case -1623843718:
                              this.ab = List.copyOf(var5);
                              var6 = this.ab;
                              if (this.m.b()) {
                                 var8 = -1389897874;
                                 var8 = hn.bQ(var8, 112951735);
                              } else {
                                 var8 = 82181490;
                                 var8 = hn.bP(var8, -102931468);
                              }
                              break;
                           case -1623843717:
                              throw null;
                        }
                  }

                  label267:
                  while (true) {
                     BlockPos var9;
                     switch (var8) {
                        case 1007758631:
                           if (this.p) {
                              var8 = -1337438343;
                              var8 = hn.cb(var8, -1813955179);
                           } else {
                              var8 = -1089177131;
                              var8 = hn.ca(var8, -334930649);
                           }
                           continue;
                        case 1007758632:
                           if (this.u != null) {
                              var8 = -2001216009 * 279969433 - (333876570);
                           } else {
                              var8 = (-1330992543 + 710363227 ^ -346574553)
                                 - -196798866;
                           }
                           continue;
                        case 1007758633:
                           if (this.L(var3, var4, var6)) {
                              var8 = -555260126;
                              var8 = hn.bH(var8, 1339087415);
                           } else {
                              var8 = -2018351008;
                              var8 = hn.bG(var8, 361427601);
                           }
                           continue;
                        case 1007758634:
                           this.q = this.q + (Long.parseUnsignedLong("a8moc6iuogdns", 32) ^ -6603671007951046915L);
                           this.p = (boolean)(0);
                           this.t = List.of();
                           this.u = null;
                           this.V();
                           var8 = -1089177131 ^ -309471570 ^ 1854440008;
                           continue;
                        case 1007758635:
                           if (J(var6, this.D)) {
                              var8 = 1957311730;
                              var8 = hn.bV(var8, 2129466036);
                           } else {
                              var8 = Math.max(
                                    Math.max(78372477 ^ -1560055284, -529981172),
                                    682052776
                                 )
                                 ^ 347496852;
                           }
                           continue;
                        case 1007758636:
                        default:
                           if (!var3.player.isOnGround()) {
                              var8 = (-1795419191)
                                 + (-757996307)
                                 - 2115652077
                                 - -1381858928;
                           } else {
                              var8 = -109068059 - (-318654775) + (798171929);
                           }
                           continue;
                        case 1007758637:
                           this.q = this.q + (Long.parseUnsignedLong("2sdh4i52jsg2o", 32) ^ 3329889180837625945L);
                           this.p = (boolean)(0);
                           this.t = List.of();
                           this.u = null;
                           this.V();
                           var8 = 2044772967;
                           var8 = hn.cp(var8, -120789143);
                           continue;
                        case 1007758638:
                           if (this.m.b()) {
                              var8 = (-1498420357 - -831008278) / 4
                                 - (-1174611669);
                           } else {
                              var8 = -625465786;
                              var8 = hn.cg(var8, -1955612592);
                           }
                           continue;
                        case 1007758639:
                           this.N();
                           return (boolean)((int)561161847L ^ true);
                        case 1007758640:
                           if (this.p) {
                              var8 = -898370238;
                              var8 = hn.cl(var8, -1212014507);
                           } else {
                              var8 = 2044772967;
                              var8 = hn.ck(var8, 866067295);
                           }
                           continue;
                        case 1007758641:
                           if (!(this.u.getSquaredDistance(var4) <= Double.longBitsToDouble(Long.parseUnsignedLong("d8dqf6p5env8n", 32) ^ -7771155537400693481L))) {
                              var8 = (1020007959 + 1638120441) / (4)
                                 + (1416968372);
                           } else {
                              var8 = 1253503406
                                 + (-2021023189)
                                 - (-1775278421);
                           }
                           continue;
                        case 1007758642:
                           if (this.C.equals(var4)) {
                              var8 = 1218461783;
                              var8 = hn.bU(var8, 1686093358);
                           } else {
                              var8 = Math.max(
                                    Math.max(78372477 ^ -1560055284, -529981172),
                                    682052776
                                 )
                                 ^ 347496852;
                           }
                           continue;
                        case 1007758643:
                           this.m.q(var3);
                           this.H = var6;
                           this.i(
                              var4, (boolean)(1), cW.a, 0, (boolean)((int)-1787359363L ^ true)
                           );
                           this.l("Nav: da o vi tri dung (0 buoc)");
                           return (boolean)((int)1037418300L ^ true);
                        case 1007758644:
                           if (this.p) {
                              var8 = 1036905725;
                              var8 = hn.cc(var8, 439518517);
                           } else {
                              var8 = 1253503406 + -2021023189 - (-1775278421);
                           }
                           continue;
                        case 1007758645:
                           if (this.C != null) {
                              var8 = -1631327316 - 1655881338;
                           } else {
                              var8 = Math.max(
                                    Math.max(78372477 ^ -1560055284, -529981172), 682052776
                                 )
                                 ^ 347496852;
                           }
                           continue;
                        case 1007758646:
                           return (boolean)((int)-1149151743L ^ true);
                        case 1007758647:
                           this.C = null;
                           this.D = List.of();
                           var8 = Math.max(
                                 Math.max(78372477 ^ -1560055284, -529981172),
                                 682052776
                              )
                              ^ 347496852;
                           continue;
                        case 1007758648:
                           this.q = this.q + (Long.parseUnsignedLong("aubefh55liff7", 32) ^ -5823770554538574362L);
                           this.p = false;
                           this.t = List.of();
                           this.u = null;
                           this.V();
                           var8 = -708872224;
                           var8 = hn.cf(var8, -268374880);
                           continue;
                        case 1007758649:
                           if (!var3.player.isTouchingWater()) {
                              var8 = 1512436320 / (10)
                                 - -856515027;
                           } else {
                              var8 = -109068059
                                 - (-318654775)
                                 + (798171929);
                           }
                           continue;
                        case 1007758650:
                           var9 = this.aC();
                           if (var9 != null) {
                              var8 = Math.max(1908837128, -228676912)
                                       / 14
                                       / 4
                                    + (606899701)
                                 ^ 664388022;
                           } else {
                              var8 = -117159601;
                              var8 = hn.ch(var8, -609265715);
                           }
                           break;
                        case 1007758651:
                           if (J(var6, this.t)) {
                              var8 = -2031540484;
                              var8 = hn.cm(var8, -567282392);
                           } else {
                              var8 = (-1330992543 + (710363227) ^ -346574553) - -196798866;
                           }
                           continue;
                        case 1007758652:
                           if (var6.contains(var4)) {
                              var8 = -1311314241;
                              var8 = hn.bZ(var8, -107055394);
                           } else {
                              var8 = -887604136;
                              var8 = hn.bY(var8, -987995688);
                           }
                           continue;
                        case 1007758653:
                           if (var3.player.age < this.F) {
                              var8 = -848137235;
                              var8 = hn.bX(var8, 968843307);
                           } else {
                              var8 = -901498315;
                              var8 = hn.bW(var8, -1769067991);
                           }
                           continue;
                        case 1007758654:
                           return (boolean)((int)-627765616L ^ true);
                        case 1007758655:
                           ny.q(
                              Double.longBitsToDouble(Long.parseUnsignedLong("dpl07c6cjaesk", 32) ^ -2534392574539121772L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5a6h5ikok212o", 32) ^ 6132255165325050968L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("p4qhug470aos", 32) ^ -5520478609670657252L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9b898tiok0ulo", 32) ^ 3049263419757722296L)
                           );
                           ei.f(Double.longBitsToDouble(Long.parseUnsignedLong("a09f5jfsdt2vb", 32) ^ -2305309076178957333L), (boolean)((int)2089978389L ^ true));
                        case 1007758660:
                           if (K(var4, var6)) {
                              var8 = ((-1833317474) - 1170713526) * (477112239)
                                 - -1781597585;
                           } else {
                              var8 = -2018351008;
                              var8 = hn.bF(var8, 923002331);
                           }
                           continue;
                        case 1007758656:
                           if (J(var6, this.t)) {
                              var8 = 1294353599;
                              var8 = hn.cd(var8, 1975531237);
                           } else {
                              var8 = (1020007959 + (1638120441)) / 4
                                 + 1416968372;
                           }
                           continue;
                        case 1007758657:
                           return (boolean)((int)-63433665L ^ true);
                        case 1007758658:
                           if (this.u != null) {
                              var8 = 972347221 / (13) - (511116589) - 1287853685
                                 ^ -1523966669;
                           } else {
                              var8 = 1020007959;
                              var8 = hn.ce(var8, 2127997765);
                           }
                           continue;
                        case 1007758659:
                           sv var7 = this.m.h();
                           if (var7 != null) {
                              var8 = Math.max(
                                    (-1092005080) / 9 + (48419328),
                                    -769351242
                                 )
                                 - -16626491;

                              while (true) {
                                 switch (var8) {
                                    case -56288078:
                                    default:
                                       if (var7.c() != com.nnpg.aliceclient.access.b.b.c) {
                                          var8 = 82181490;
                                          var8 = hn.bR(var8, 1949051096);
                                          continue label267;
                                       }

                                       var8 = Math.max(-896330288, -1178543062)
                                                / (8)
                                                / 10
                                             + (2023593028)
                                          ^ -1957199209;
                                       break;
                                    case -56288077:
                                       if (var7.a().getY() - var7.b().getY() <= (3)) {
                                          var8 = 82181490;
                                          var8 = hn.bS(var8, -126885580);
                                          continue label267;
                                       }

                                       var8 = -303122260;
                                       var8 = hn.bT(var8, -1761080571);
                                       break;
                                    case -56288076:
                                       return (boolean)(1);
                                    case -56288075:
                                       return (boolean)((int)-85046121L ^ true);
                                 }
                              }
                           }

                           var8 = -109068059
                              - -318654775
                              + 798171929;
                           continue;
                        case 1007758661:
                           if (this.u.getSquaredDistance(var4) <= Double.longBitsToDouble(Long.parseUnsignedLong("65amitb5llhti", 32) ^ 2502544448833636274L)) {
                              var8 = -132755287;
                              var8 = hn.co(var8, 2014277572);
                           } else {
                              var8 = -1330992543;
                              var8 = hn.cn(var8, -1702431264);
                           }
                           continue;
                     }

                     while (true) {
                        switch (var8) {
                           case 28142183:
                              break label278;
                           case 28142184:
                           default:
                              if (var6.contains(var9)) {
                                 var8 = 1226888024;
                                 var8 = hn.ci(var8, -2060593304);
                              } else {
                                 var8 = Math.max(
                                       -1120633689 / (12) * -1629649249,
                                       282808312
                                    )
                                    + -1494114739;
                              }
                              break;
                           case 28142185:
                              this.m.q(var3);
                              this.H = List.of();
                              var8 = -625465786;
                              var8 = hn.cj(var8, 663735292);
                              continue label267;
                           case 28142186:
                              return (boolean)(1);
                        }
                     }
                  }
               case 425803130:
               default:
                  if (var3.player != null) {
                     var8 = 442607309;
                     var8 = hn.bE(var8, 367786784);
                  } else {
                     var8 = 1071991543
                        ^ 557926843
                        ^ 1818666506
                        ^ 735661126
                        ^ 1081791608;
                  }
                  break;
               case 425803131:
                  if (this.M != var3.player) {
                     var8 = 179594924;
                     var8 = hn.bJ(var8, -68697287);
                  } else {
                     var8 = -894287260;
                     var8 = hn.bI(var8, -1066272383);
                  }
                  break;
               case 425803132:
                  if (var3.world == null) {
                     var8 = 1071991543
                        ^ 557926843
                        ^ 1818666506
                        ^ 735661126
                        ^ 1081791608;
                  } else {
                     var8 = Math.max(-913971824, 1183935561)
                        + (-1742193552)
                        + (984061124);
                  }
                  break;
               case 425803133:
                  if (this.L == var3.world) {
                     var8 = (689618819) + -690934982 + (-21848009) ^ -402671729;
                  } else {
                     var8 = (179594924 / 11 ^ -784324398) * -1213179147 - -1966253465;
                  }
            }
         }
      }

      iO.t(
         1.0,
         Double.longBitsToDouble(Long.parseUnsignedLong("ao4lsamk3m6c8", 32) ^ -1419834181424572024L),
         Double.longBitsToDouble(Long.parseUnsignedLong("45cjdtjeh497r", 32) ^ 4806024616446403835L),
         2.0
      );
      return (boolean)((int)-976540477L ^ true);
   }

   public boolean C(BlockPos var1) {
      return this.t(var1);
   }

   public boolean D(BlockPos var1) {
      int var45 = 1522633201 * -142728731 ^ -108264521;

      while (true) {
         switch (var45) {
            case 1946842658:
            default:
               if (var1 == null) {
                  var45 = -907419170 * -781877403 ^ 2128824499;
               } else {
                  var45 = 1306015120;
                  var45 = hn.G(var45, -1642975174);
               }
               break;
            case 1946842659:
               MinecraftClient var2 = MinecraftClient.getInstance();
               if (var2 != null) {
                  var45 = -53958167;
                  var45 = hn.H(var45, -1029831572);
               } else {
                  var45 = ((1296303221) + (268477368) ^ -911779588 ^ 1939810117)
                        + (-1959223637)
                     ^ 1090692960;
               }

               while (true) {
                  switch (var45) {
                     case 867684701:
                     default:
                        if (var2.player != null) {
                           var45 = 587926749;
                           var45 = hn.J(var45, 1275481091);
                        } else {
                           var45 = 1296303221;
                           var45 = hn.I(var45, -2048669876);
                        }
                        break;
                     case 867684702:
                        if (var2.world == null) {
                           var45 = (
                                    1296303221 + (268477368)
                                       ^ -911779588
                                       ^ 1939810117
                                 )
                                 + (-1959223637)
                              ^ 1090692960;
                        } else {
                           var45 = (
                                 Math.max(-1074459222 - -2054147893, -955448443)
                                    ^ 367501020
                              )
                              + (1486944024)
                              + (-1416390587);
                        }
                        break;
                     case 867684703:
                        return (boolean)((int)1504802616L ^ true);
                     case 867684704:
                        int var3 = Math.floorDiv(var1.getX(), 16);
                        int var4 = Math.floorDiv(var1.getZ(), 16);
                        if (var2.world.isChunkLoaded(var3, var4)) {
                           var45 = 1974329800;
                           var45 = hn.L(var45, 1012943433);
                        } else {
                           var45 = -872356972;
                           var45 = hn.K(var45, 1141804528);
                        }

                        switch (var45) {
                           case -698673500:
                              BlockPos var5 = u(var2);
                              double var6 = var1.getX() - var5.getX();
                              double var8 = var1.getZ() - var5.getZ();
                              double var10 = Math.hypot(var6, var8);
                              if (var10 < 1.0E-6) {
                                 var45 = -514746490;
                                 var45 = hn.M(var45, -138915775);
                              } else {
                                 var45 = 1771399834 / (15)
                                    + (608805178);
                              }

                              switch (var45) {
                                 case 726898499:
                                    iz.h(64);
                                 case 726898498:
                                 default:
                                    return this.t(var1);
                                 case 726898500:
                                    double var12 = var6 / var10;
                                    double var14 = var8 / var10;
                                    int var16 = Math.floorDiv(var5.getX(), 16);
                                    int var17 = Math.floorDiv(var5.getZ(), 16);
                                    BlockPos var18 = null;
                                    double var19 = Double.longBitsToDouble(Long.parseUnsignedLong("9d2op2btts7dl", 32) ^ 7594448777304465994L);
                                    int var21 = 12;
                                    int var22 = var16 - var21;
                                    var45 = ((-1816948452 - (-1209373083)) * 1467578015 ^ 813122952)
                                       + 216230002;

                                    label205:
                                    while (true) {
                                       int var10000;
                                       switch (var45) {
                                          case -301984625:
                                             var10000 = 0;
                                             var45 = 986013158 - (325755778) + -55849396;
                                             break;
                                          case -301984624:
                                             return (boolean)(1);
                                          case -301984623:
                                             if (this.t(var18)) {
                                                var45 = (-282037962 / (13) ^ 255917740)
                                                      / (5)
                                                   - 254851725;
                                             } else {
                                                var45 = 26572839;
                                                var45 = hn.ab(var45, -1255728997);
                                             }
                                             continue;
                                          case -301984622:
                                             int var23 = var17 - var21;
                                             var45 = -1702570637;
                                             var45 = hn.O(var45, -1213211498);

                                             label201:
                                             while (true) {
                                                switch (var45) {
                                                   case -1305792664:
                                                      var10000 = var22 * (16) + (1);
                                                      var45 = (
                                                               -625791024
                                                                     * (-114123057)
                                                                  ^ -1020819379
                                                            )
                                                            * (428975531)
                                                         - -1098338315;
                                                      break;
                                                   case -1305792663:
                                                      if (!var2.world.isChunkLoaded(var22, var23)) {
                                                         var45 = -378657430 / 12 + -1274237873;
                                                      } else {
                                                         var45 = (-1389711338 + (-2132812087))
                                                               / (8)
                                                            - 1402348140;
                                                      }
                                                      continue;
                                                   case -1305792662:
                                                      gC.a();
                                                      uA.p(
                                                         2,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("3i7avcc0ondon", 32) ^ -8719708424687077609L),
                                                         5,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("40pkamg8pqvav", 32) ^ -29683841537049249L),
                                                         1,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("5afcv1pl76nct", 32) ^ 7695982222510349725L)
                                                      );
                                                      var45 = (
                                                               (-1349098043 - -583958282)
                                                                     / 10
                                                                  - 1729471274
                                                            )
                                                            * 1198853665
                                                         - (-578383918);
                                                      continue;
                                                   case -1305792661:
                                                      var22++;
                                                      var45 = (
                                                            (-1816948452 - (-1209373083))
                                                                  * 1467578015
                                                               ^ 813122952
                                                         )
                                                         + (216230002);
                                                      continue label205;
                                                   case -1305792660:
                                                      var23++;
                                                      var45 = -1702570637;
                                                      var45 = hn.Y(var45, -40648769);
                                                      continue;
                                                   case -1305792659:
                                                   default:
                                                      if (var23 <= var17 + var21) {
                                                         var45 = ((801627127) - -996755006)
                                                               / 13
                                                            + 852973885
                                                            + 2035036343
                                                            - (37172682);
                                                      } else {
                                                         var45 = Math.max(
                                                               -463097711 - 94116289
                                                                  ^ -489645235,
                                                               83914656
                                                            )
                                                            ^ -1909316874;
                                                      }
                                                      continue;
                                                   case -1305792658:
                                                      var45 = -505403632;
                                                      var45 = hn.P(var45, -767177373);
                                                      continue;
                                                   case -1305792657:
                                                      if (var12 >= Double.longBitsToDouble(Long.parseUnsignedLong("6sq67ftiu1avv", 32) ^ 7955828091733978111L)) {
                                                         var45 = 1176537894;
                                                         var45 = hn.Q(var45, 282108235);
                                                      } else {
                                                         var45 = Math.max(
                                                               (370854531) - -515015133
                                                                  ^ 1492917138
                                                                  ^ -1100717597,
                                                               -811096235
                                                            )
                                                            + (-539625129);
                                                      }
                                                      continue;
                                                   case -1305792656:
                                                      var10000 = var22 * (16) + 14;
                                                      var45 = (
                                                               -625791024 * (-114123057)
                                                                  ^ -1020819379
                                                            )
                                                            * 428975531
                                                         - -1098338315;
                                                }

                                                int var24;
                                                switch (var45) {
                                                   case 1864064906:
                                                   default:
                                                      var24 = var10000;
                                                      if (var14 >= Double.longBitsToDouble(Long.parseUnsignedLong("flo379778c4bb", 32) ^ -369181602749214357L)) {
                                                         var45 = Math.max(-1187909296, 1873143772)
                                                            - (-1914608369)
                                                            + -1820307644;
                                                      } else {
                                                         var45 = Math.max(1686278492, -921237127)
                                                            ^ 298206028;
                                                      }
                                                      break;
                                                   case 1864064907:
                                                      bi.E(
                                                         Long.parseUnsignedLong("7tnnck0bad1kg", 32) ^ 9142004465927620240L,
                                                         Long.parseUnsignedLong("d3gdn018bjrfs", 32) ^ -3332181037295211011L
                                                      );
                                                      return qY.R();
                                                }

                                                label198:
                                                while (true) {
                                                   switch (var45) {
                                                      case 1967444496:
                                                         var10000 = var23 * 16 + (1);
                                                         var45 = -1169974793;
                                                         var45 = hn.S(var45, 1725883041);
                                                         break label198;
                                                      case 1967444497:
                                                      default:
                                                         var10000 = var23 * (16) + 14;
                                                         var45 = -1169974793;
                                                         var45 = hn.R(var45, 1823904704);
                                                         break label198;
                                                      case 1967444498:
                                                         uC.b(-5, 1, 127);
                                                         bt.h(10);
                                                         var45 = 1955882471;
                                                         var45 = hn.F(var45, -684527413);
                                                   }
                                                }

                                                int var25;
                                                int var26;
                                                int var27;
                                                int var28;
                                                int var29;
                                                int var30;
                                                switch (var45) {
                                                   case 1598219612:
                                                      iz.a();
                                                      return (boolean)(1);
                                                   case 1598219613:
                                                   default:
                                                      var25 = var10000;
                                                      var26 = var22 * (16) + 1;
                                                      var27 = var22 * 16 + 14;
                                                      var28 = var23 * (16) + 1;
                                                      var29 = var23 * (16) + 14;
                                                      var30 = -2;
                                                      var45 = (-1817566300) + (472809712) - 283061311;
                                                }

                                                label194:
                                                while (true) {
                                                   switch (var45) {
                                                      case -1627817899:
                                                      default:
                                                         if (var30 > 2) {
                                                            var45 = (
                                                                     -505403632 + 1690949489
                                                                        ^ 871401456
                                                                  )
                                                                  / 4
                                                                  * (1621320207)
                                                               + 1432907784;
                                                            continue label201;
                                                         }

                                                         var45 = (
                                                               ((1806155592) + -778582929)
                                                                     / (7)
                                                                  ^ -1891749022
                                                            )
                                                            - (-393714426);
                                                         break;
                                                      case -1627817898:
                                                         int var31 = -2;
                                                         var45 = (-806390372 / 12 ^ 1314684622)
                                                               * (-365534035)
                                                            - -297322398;

                                                         label192:
                                                         while (true) {
                                                            int var32;
                                                            int var33;
                                                            BlockPos var34;
                                                            switch (var45) {
                                                               case -1156970298:
                                                                  jV.B(
                                                                     (boolean)((int)-444198569L ^ true),
                                                                     (boolean)((int)-450049427L ^ true),
                                                                     1,
                                                                     3,
                                                                     1,
                                                                     1,
                                                                     -1,
                                                                     0,
                                                                     0,
                                                                     -1,
                                                                     Float.intBitsToFloat(1073741824)
                                                                  );
                                                                  EventBus.LogAction.values();
                                                               case -1156970297:
                                                               default:
                                                                  if (var31 <= 2) {
                                                                     var45 = (-545945950) * -1880969303
                                                                           - (2010381002)
                                                                        ^ 130329824;
                                                                  } else {
                                                                     var45 = 1569531327;
                                                                     var45 = hn.T(var45, -809509554);
                                                                  }
                                                                  continue;
                                                               case -1156970296:
                                                                  var32 = Math.max(var26, Math.min(var27, var24 + var30));
                                                                  var33 = Math.max(var28, Math.min(var29, var25 + var31));
                                                                  var34 = new BlockPos(var32, var5.getY(), var33);
                                                                  if (!H(var2, var34)) {
                                                                     var45 = (
                                                                           1818464456
                                                                              ^ 1801034549
                                                                              ^ 1161088210
                                                                        )
                                                                        - (817836974);
                                                                  } else {
                                                                     var45 = -2042774520;
                                                                     var45 = hn.U(var45, 906919368);
                                                                  }
                                                                  break;
                                                               case -1156970295:
                                                                  var30++;
                                                                  var45 = -1817566300;
                                                                  var45 = hn.X(var45, 1139679444);
                                                                  continue label194;
                                                            }

                                                            while (true) {
                                                               switch (var45) {
                                                                  case 290427777:
                                                                  default:
                                                                     var45 = -388778522;
                                                                     var45 = hn.V(var45, -912047552);
                                                                     break;
                                                                  case 290427779:
                                                                     double var35 = var32 - var5.getX();
                                                                     double var37 = var33 - var5.getZ();
                                                                     double var39 = var35 * var12 + var37 * var14;
                                                                     if (var39
                                                                        <= Double.longBitsToDouble(Long.parseUnsignedLong("f7geu6aat92es", 32) ^ -3732958307269965348L)
                                                                        )
                                                                      {
                                                                        var45 = 1877703854 * (1352766343)
                                                                           ^ -890485184;
                                                                     } else {
                                                                        var45 = -218978394 * (-288074473) + 1055506839;
                                                                     }

                                                                     switch (var45) {
                                                                        case -841420927:
                                                                           double var41 = Math.abs(var35 * var14 - var37 * var12);
                                                                           double var43 = var39
                                                                              - var41
                                                                                 * Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("22kk71cbb7949", 32) ^ 2199130378224386799L
                                                                                 );
                                                                           if (!(var43 > var19)) {
                                                                              var45 = (-388778522) * -1236710525
                                                                                 - (2078729006);
                                                                           } else {
                                                                              var45 = (
                                                                                       (831939073) * -1723423637
                                                                                          - 1143665734
                                                                                    )
                                                                                    * (1678205639)
                                                                                 + (1658625431);
                                                                              switch (var45) {
                                                                                 case 145550937:
                                                                                    return gQ.o(-1);
                                                                                 case 145550938:
                                                                                 default:
                                                                                    var19 = var43;
                                                                                    var18 = var34;
                                                                                    var45 = -388778522;
                                                                                    var45 = hn.W(var45, -694030884);
                                                                              }
                                                                           }
                                                                           continue;
                                                                        case -841420926:
                                                                        default:
                                                                           var45 = (-388778522) * (-1236710525)
                                                                              - 2078729006;
                                                                           continue;
                                                                        case -841420925:
                                                                           cF.c(
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("40778cdo45hdi", 32) ^ 4619822831558116786L
                                                                              ),
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("9lele6f7mvu60", 32) ^ 2687151665226709184L
                                                                              ),
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("bkj15hinveaq5", 32) ^ -5022598198247085243L
                                                                              ),
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("5r71boavlu8cl", 32) ^ -2131280408218754667L
                                                                              ),
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("49cjc7c91uhgs", 32) ^ -341591620763826660L
                                                                              ),
                                                                              Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("bm2fs0hc583jf", 32) ^ 8871523936581717615L
                                                                              ),
                                                                              0,
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("bsahmrkmd9ogp", 32) ^ 128975862901301785L)
                                                                           );
                                                                           ma.h(
                                                                              (boolean)((int)-1399678340L ^ true),
                                                                              (boolean)(0),
                                                                              (boolean)((int)-1146742401L ^ true),
                                                                              (boolean)((int)223889512L ^ true),
                                                                              (boolean)((int)-1557057620L ^ true),
                                                                              (boolean)(1)
                                                                           );
                                                                           return (boolean)((int)1754652096L ^ true);
                                                                     }
                                                                  case 290427778:
                                                                     return gQ.o(-1);
                                                                  case 290427780:
                                                                     var31++;
                                                                     var45 = (-806390372 / 12 ^ 1314684622)
                                                                           * (-365534035)
                                                                        - -297322398;
                                                                     continue label192;
                                                               }
                                                            }
                                                         }
                                                      case -1627817897:
                                                         return pk.a();
                                                   }
                                                }
                                             }
                                          case -301984621:
                                          default:
                                             if (var22 <= var16 + var21) {
                                                var45 = Math.max(
                                                      (-1382495955) - (714117041), -2002592664
                                                   )
                                                   + 1700608042;
                                             } else {
                                                var45 = -565338617;
                                                var45 = hn.N(var45, 1205964400);
                                             }
                                             continue;
                                          case -301984620:
                                             if (var18 != null) {
                                                var45 = -1996136523;
                                                var45 = hn.aa(var45, 1830589279);
                                             } else {
                                                var45 = 26572839;
                                                var45 = hn.Z(var45, -560588061);
                                             }
                                             continue;
                                          case -301984619:
                                             var10000 = 1;
                                             var45 = 986013158;
                                             var45 = hn.ac(var45, -621401371);
                                       }

                                       while (true) {
                                          switch (var45) {
                                             case 604407984:
                                             default:
                                                return (boolean)var10000;
                                             case 604407985:
                                                mj.g(
                                                   1,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("621rlg3o3v6qs", 32) ^ 6843067355459722076L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("31h1montim7g4", 32) ^ -1086433186152767996L),
                                                   9.0,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("3jd7b1c1bi2hr", 32) ^ 451744295166741051L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ceik6859q49pr", 32) ^ -8697992115178559685L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("3tei4h7u5hqs1", 32) ^ 4520000535454608257L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("91mr8thkp1diq", 32) ^ 3403429308001203802L),
                                                   2.0
                                                );
                                                lZ.m(
                                                   -1,
                                                   -1,
                                                   0,
                                                   2,
                                                   2,
                                                   14,
                                                   -1,
                                                   -4,
                                                   5,
                                                   -1,
                                                   2,
                                                   13
                                                );
                                                var45 = Math.max(931327857, -2091068730) / (16)
                                                   ^ -530788574;
                                          }
                                       }
                                    }
                              }
                           case -698673498:
                              iC.h(
                                 32,
                                 -1,
                                 1,
                                 10,
                                 1,
                                 4
                              );
                              pq.B(
                                 -1,
                                 1,
                                 (boolean)(0),
                                 127,
                                 0,
                                 -1,
                                 2,
                                 Float.intBitsToFloat(1065353216)
                              );
                           case -698673499:
                           default:
                              return this.t(var1);
                        }
                     case 867684705:
                        bi.z(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1120403456));
                        var45 = (
                                 ((-1342185916) / (3) ^ -219926808)
                                    + 1077577866
                              )
                              / (2)
                           - (-1577245996);
                  }
               }
            case 1946842660:
               throw null;
            case 1946842661:
               return (boolean)(0);
         }
      }
   }

   public static double E(MinecraftClient var0, BlockPos var1) {
      int var3 = 1473838420 ^ 492821560 ^ -2123297304 ^ 1381707483;

      while (true) {
         switch (var3) {
            case -1716714916:
               if (!var0.world.isPosLoaded(var1.down())) {
                  var3 = -1066432793;
                  var3 = hn.e(var3, -330379815);
               } else {
                  var3 = Math.max(1945524874 + -818398793, 1270581888)
                     ^ -1006597603
                     ^ 370541248;
               }
               break;
            case -1716714915:
               cM var2 = sc.a(var0, var1);
               if (var2 == null) {
                  var3 = ((466754182) / 3 / (4) ^ 166629973)
                     + -1448287213
                     + -1411698663;
               } else {
                  var3 = Math.max(2096002995, -1390431473) / (4) + 1108051614;
               }

               double var10000;
               switch (var3) {
                  case 1632052362:
                     var10000 = var2.d();
                     var3 = -1434718584;
                     var3 = hn.f(var3, -814277116);
                     break;
                  case 1632052363:
                     gC.p(-1, (boolean)((int)642834355L ^ true), -5, 15);
                  case 1632052364:
                  default:
                     var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("buvi5499aa993", 32) ^ -4573892357830400733L);
                     var3 = (-1434718584 + -1289042876)
                           * (-2063072945)
                           / 6
                        ^ 549514894
                        ^ -1512241852;
               }

               switch (var3) {
                  case -2141371725:
                     mC.a();
                     pI.c(
                        -5,
                        0,
                        (boolean)((int)-577181894L ^ true),
                        (boolean)(0),
                        2
                     );
                     return Double.longBitsToDouble(Long.parseUnsignedLong("80prseebessq2", 32) ^ 4647570176364933954L);
                  case -2141371724:
                  default:
                     return var10000;
               }
            case -1716714914:
               if (var0.world != null) {
                  var3 = 193779026;
                  var3 = hn.b(var3, -540907812);
               } else {
                  var3 = Math.max(
                        (-1066432793 - 37357096 + (1720537419)) / (10),
                        1567319115
                     )
                     ^ -993630679;
               }
               break;
            case -1716714913:
            default:
               if (var0 != null) {
                  var3 = 1246109006;
                  var3 = hn.a(var3, -815658223);
               } else {
                  var3 = Math.max(
                        (-1066432793 - 37357096 + 1720537419) / 10,
                        1567319115
                     )
                     ^ -993630679;
               }
               break;
            case -1716714912:
               if (var1 != null) {
                  var3 = -892431194;
                  var3 = hn.d(var3, 377931854);
               } else {
                  var3 = -1066432793;
                  var3 = hn.c(var3, 1541037976);
               }
               break;
            case -1716714911:
               eJ.f(Float.intBitsToFloat(0), Float.intBitsToFloat(1073741824));
               return qa.e(1, (boolean)(1));
            case -1716714910:
               return Double.longBitsToDouble(Long.parseUnsignedLong("fldkigs38nmp", 32) ^ 8659776207194447577L);
         }
      }
   }

   public static boolean F(MinecraftClient var0, BlockPos var1) {
      int var2 = 1179172892;
      var2 = hn.fe(var2, 272311626);

      while (true) {
         int var10000;
         switch (var2) {
            case -1002626367:
               if (var0.player != null) {
                  var2 = Math.max(-769300809 ^ 178586933, 729594087)
                     + (-1732220448);
               } else {
                  var2 = 1866220189;
                  var2 = hn.eZ(var2, 246971281);
               }
               continue;
            case -1002626366:
            default:
               if (var0 != null) {
                  var2 = (
                           (Math.max(178320927, -1666752911) ^ 1109876600)
                              + -1717756621
                        )
                        * (-175123715)
                     - (923498348);
               } else {
                  var2 = 1866220189;
                  var2 = hn.eW(var2, 2005193967);
               }
               continue;
            case -1002626365:
               var10000 = 0;
               var2 = (711340661) / (11) - (83095747) - (956797704);
               break;
            case -1002626364:
               if (uR.f(var0.world, var1)) {
                  var2 = 111560237;
                  var2 = hn.fb(var2, -654026537);
               } else {
                  var2 = (
                           Math.max(1866220189, -1576859579)
                              - -737674783
                              - -43464054
                        )
                        / 12
                     ^ 871225324;
               }
               continue;
            case -1002626363:
               var10000 = 1;
               var2 = 711340661;
               var2 = hn.fd(var2, -187224946);
               break;
            case -1002626362:
               if (var0.world != null) {
                  var2 = -1425251523;
                  var2 = hn.eY(var2, -799309360);
               } else {
                  var2 = 1866220189;
                  var2 = hn.eX(var2, -425487823);
               }
               continue;
            case -1002626361:
               if (var1 != null) {
                  var2 = -1019877033;
                  var2 = hn.fa(var2, -2006405268);
               } else {
                  var2 = (
                           Math.max(1866220189, -1576859579)
                              - (-737674783)
                              - (-43464054)
                        )
                        / 12
                     ^ 871225324;
               }
               continue;
            case -1002626360:
               if (H(var0, var1)) {
                  var2 = (1980204214 + -442803137) / 11 / 12
                     - (1014273340);
               } else {
                  var2 = 1866220189;
                  var2 = hn.fc(var2, 1902300017);
               }
               continue;
            case -1002626359:
               ar.m(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(-1090519040));
               return oY.d(0);
         }

         switch (var2) {
            case -975226119:
            default:
               return (boolean)var10000;
            case -975226118:
               throw null;
         }
      }
   }

   public static boolean G(MinecraftClient var0, BlockPos var1) {
      int var2 = 1777458600;
      var2 = hn.gn(var2, -1227035323);

      while (true) {
         int var10000;
         switch (var2) {
            case 1380605882:
               var10000 = 0;
               var2 = Math.max(2029798801, -2095860087)
                        / 15
                        / (11)
                     + (-2110434776)
                  ^ -1304948177;
               break;
            case 1380605883:
               if (var1 != null) {
                  var2 = -1765267978;
                  var2 = hn.gk(var2, 1014755117);
               } else {
                  var2 = ((707022857) + (870343735) + 2134243718) / (13)
                     - (-1425479496);
               }
               continue;
            case 1380605884:
               if (var0.player != null) {
                  var2 = -1545678687;
                  var2 = hn.gj(var2, -1195165917);
               } else {
                  var2 = (707022857 + (870343735) + (2134243718)) / (13)
                     - (-1425479496);
               }
               continue;
            case 1380605885:
            default:
               if (var0 != null) {
                  var2 = Math.max(
                        519872272 * -392229237 - 1489170548,
                        -2144682543
                     )
                     ^ -1002433796;
               } else {
                  var2 = (707022857 + 870343735 + 2134243718) / 13
                     - -1425479496;
               }
               continue;
            case 1380605886:
               if (H(var0, var1)) {
                  var2 = Math.max(
                        -437790339 - 358823823, -1460873401
                     )
                     + -2117747245;
               } else {
                  var2 = ((707022857) + (870343735) + (2134243718))
                        / (13)
                     - -1425479496;
               }
               continue;
            case 1380605887:
               if (!uR.f(var0.world, var1)) {
                  var2 = -1218420172;
                  var2 = hn.gl(var2, 63739015);
               } else {
                  var2 = ((707022857) + 870343735 + (2134243718))
                        / 13
                     - -1425479496;
               }
               continue;
            case 1380605888:
               if (var0.world != null) {
                  var2 = 1781972298;
                  var2 = hn.gi(var2, -1199469515);
               } else {
                  var2 = (707022857 + 870343735 + 2134243718) / (13)
                     - (-1425479496);
               }
               continue;
            case 1380605889:
               var10000 = 1;
               var2 = 2029798801;
               var2 = hn.gm(var2, -611307911);
               break;
            case 1380605890:
               throw null;
         }

         switch (var2) {
            case 818485814:
               aX.i(Float.intBitsToFloat(1065353216));
               cg.p(-5);
            case 818485813:
            default:
               return (boolean)var10000;
         }
      }
   }

   private static boolean H(MinecraftClient var0, BlockPos var1) {
      int var2 = 740416691;
      var2 = hn.fN(var2, -623666003);

      while (true) {
         int var10000;
         switch (var2) {
            case -1710998151:
               if (hU.k(var0.world, var1)) {
                  var2 = 1606544850;
                  var2 = hn.fL(var2, 1151990224);
               } else {
                  var2 = -857180910;
                  var2 = hn.fK(var2, 357855795);
               }
               continue;
            case -1710998150:
               if (sc.a(var0, var1) != null) {
                  var2 = -694644097
                     - -1041978824
                     + -66851834
                     - 1991481039;
               } else {
                  var2 = (Math.max(-857180910, 376186374) ^ 397095241)
                        * (-270771457)
                     - -228474827;
               }
               continue;
            case -1710998149:
            default:
               if (var0.world.isPosLoaded(var1)) {
                  var2 = -807283278;
                  var2 = hn.fJ(var2, -947646490);
               } else {
                  var2 = (Math.max(-857180910, 376186374) ^ 397095241)
                        * (-270771457)
                     - (-228474827);
               }
               continue;
            case -1710998148:
               var10000 = 0;
               var2 = 2020266627;
               var2 = hn.fM(var2, -1914249359);
               break;
            case -1710998147:
               uJ.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bvu1lek1qlv1d", 32) ^ -9221061460352107475L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ud28h4e26fl6", 32) ^ 5702762781877681830L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("486idofqao9i1", 32) ^ 4907320247992460865L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e66dqgsfts1uo", 32) ^ 6695087410580948952L)
               );
               return (boolean)((int)643790464L ^ true);
            case -1710998146:
               var10000 = 1;
               var2 = 2020266627 + (17014637) - (-539205775);
         }

         switch (var2) {
            case -1718480256:
               uJ.d(
                  1,
                  1,
                  -2,
                  0,
                  2,
                  4
               );
            case -1718480257:
            default:
               return (boolean)var10000;
         }
      }
   }

   private Set<tC> I(MinecraftClient var1) {
      int var3 = Math.max(637002768 ^ 1447075265, 1869387294)
            - (1762617911)
            + (-200486266)
         ^ -1019414428;

      while (true) {
         switch (var3) {
            case 1032329790:
               this.K.clear();
               this.C = null;
               this.D = List.of();
               this.F = 0;
               this.B = 0;
               this.U.clear();
               this.L = var1.world;
               this.M = var1.player;
               var3 = (-185420776) * 1788434659 + (-1866167512) + 2035129809;
               break;
            case 1032329791:
               fH.u(
                  -1,
                  16,
                  10,
                  (boolean)(1),
                  11,
                  (boolean)((int)17214232L ^ true),
                  -1,
                  1,
                  256,
                  -1,
                  (boolean)(0),
                  (boolean)((int)435974825L ^ true),
                  0,
                  -6,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8m84tp4emsbb9", 32) ^ -3817753096995590807L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dmv76kktif28p", 32) ^ -1977952538986051303L),
                  (boolean)(0),
                  2,
                  2,
                  12
               );
               return sC.B();
            case 1032329792:
               if (var1.player == null) {
                  var3 = -629471247;
                  var3 = hn.es(var3, -457889279);
               } else {
                  var3 = 614984384;
                  var3 = hn.er(var3, 1272852369);
               }
               break;
            case 1032329793:
               int var2 = var1.player.age;
               this.K.entrySet().removeIf(var1x -> (boolean)(var1x.getValue() <= var2 ? (int)999773426L ^ true : 0));
               return Set.copyOf(this.K.keySet());
            case 1032329794:
               if (this.M != var1.player) {
                  var3 = (-1533498293) - -574531833 - (-1991296250);
               } else {
                  var3 = -185420776;
                  var3 = hn.ev(var3, 1366907052);
               }
               break;
            case 1032329795:
               return Set.of();
            case 1032329796:
            default:
               if (var1 != null) {
                  var3 = 1332252110;
                  var3 = hn.eq(var3, 1269323628);
               } else {
                  var3 = -629471247 / 10 / (2)
                     - (2029995426)
                     + -1201168513;
               }
               break;
            case 1032329797:
               if (this.L == var1.world) {
                  var3 = 101273984;
                  var3 = hn.eu(var3, -1401943378);
               } else {
                  var3 = -1533498293;
                  var3 = hn.et(var3, -659514217);
               }
         }
      }
   }

   public static boolean J(List<BlockPos> var0, List<BlockPos> var1) {
      int var2 = -1110787288;
      var2 = hn.fC(var2, 1485775164);

      while (true) {
         switch (var2) {
            case 207914296:
               if (var0 != null) {
                  var2 = 1314146646;
                  var2 = hn.fy(var2, -180277787);
               } else {
                  var2 = -1420559574 + (1628473877);
               }
               break;
            case 207914297:
               if (var1 != null) {
                  var2 = -2094802559;
                  var2 = hn.fA(var2, -975305550);
               } else {
                  var2 = 1432793629;
                  var2 = hn.fz(var2, -256213183);
               }
               break;
            case 207914298:
               if (var0.size() != var1.size()) {
                  var2 = -1420559574 + 1628473877;
               } else {
                  var2 = 451719277;
                  var2 = hn.fB(var2, 817829993);
               }
               break;
            case 207914299:
               cU.c();
               uz.h(-1, 0);
               var2 = 1745780891;
               var2 = hn.fw(var2, -538402619);
               break;
            case 207914300:
               return new HashSet(var0).equals(new HashSet(var1));
            case 207914301:
               return (boolean)((int)2067001642L ^ true);
            case 207914302:
            default:
               if (var0 == var1) {
                  var2 = Math.max(
                        (751383026) + (2025753093) + (-1735918983) ^ -633189222,
                        1346018663
                     )
                     - 1138104362;
               } else {
                  var2 = -1687477459;
                  var2 = hn.fx(var2, 455515659);
               }
               break;
            case 207914303:
               return (boolean)((int)716311723L ^ true);
         }
      }
   }

   public static boolean K(BlockPos var0, List<BlockPos> var1) {
      int var7 = ((1162808659) / (4) + 701975861) / 9
         - (-100416839)
         + (557521929);

      while (true) {
         switch (var7) {
            case 768236322:
               if (var1 != null) {
                  var7 = Math.max(-1438419167 + 1302376884, 549505884)
                        * 1708329153
                     - (1925043512);
               } else {
                  var7 = 80270126;
                  var7 = hn.hC(var7, 1030944262);
               }
               break;
            case 768236323:
               Iterator var2 = var1.iterator();
               var7 = 2003511533;
               var7 = hn.hD(var7, 851365201);

               label69:
               while (true) {
                  int var5;
                  int var6;
                  switch (var7) {
                     case 1851330784:
                     default:
                        if (var2.hasNext()) {
                           var7 = -625485475;
                           var7 = hn.hE(var7, 994107135);
                        } else {
                           var7 = Math.max(263538466, -2048382663) / 3
                              ^ 1867229509
                              ^ 70177964;
                        }
                        continue;
                     case 1851330785:
                        throw null;
                     case 1851330786:
                        return (boolean)(1);
                     case 1851330787:
                        BlockPos var3 = (BlockPos)var2.next();
                        if (var3 == null) {
                           var7 = -503981767;
                           var7 = hn.hG(var7, -1015926110);
                        } else {
                           var7 = -966291041;
                           var7 = hn.hF(var7, 143108189);
                        }

                        switch (var7) {
                           case -1997499306:
                           default:
                              return (boolean)((int)-385323498L ^ true);
                           case -1997499305:
                              int var4 = Math.abs(var3.getX() - var0.getX());
                              var5 = Math.abs(var3.getY() - var0.getY());
                              var6 = Math.abs(var3.getZ() - var0.getZ());
                              if (var4 <= (12)) {
                                 var7 = (Math.max(-1910335199, 1534801543) + (1036959467))
                                       / (13)
                                    ^ -1441738796;
                              } else {
                                 var7 = 1761553632;
                                 var7 = hn.hH(var7, 1260898991);
                              }
                              break;
                           case -1997499304:
                              ey.A(
                                 -3,
                                 1,
                                 2,
                                 0,
                                 Float.intBitsToFloat(1073741824),
                                 1,
                                 -1,
                                 -1
                              );
                              gc.d(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4alcav1rpreok", 32) ^ 8837622643547814676L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("fribug606v1ih", 32) ^ 4767480775219054161L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1nqlvsrrv64eg", 32) ^ 2011631182297633232L),
                                 10.0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5l8pek38g28mh", 32) ^ 7296727089506493137L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c17q3taf6h8s9", 32) ^ -36235597036608631L)
                              );
                              return (boolean)((int)1515149456L ^ true);
                        }
                  }

                  while (true) {
                     switch (var7) {
                        case 1376366192:
                           if (var6 > 12) {
                              var7 = 1761553632;
                              var7 = hn.hL(var7, 254962637);
                           } else {
                              var7 = 1501886082;
                              var7 = hn.hK(var7, 495543520);
                           }
                           break;
                        case 1376366193:
                           rb.k(2, Float.intBitsToFloat(-1059061760), -5);
                           aA.f(
                              64,
                              -7,
                              1,
                              11,
                              Double.longBitsToDouble(Long.parseUnsignedLong("nh2m6dktcejv", 32) ^ -5461645669274600833L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("427buoon94rb8", 32) ^ 9146105807909317992L)
                           );
                           var7 = -999244645;
                           var7 = hn.hA(var7, 1703077393);
                           break;
                        case 1376366194:
                           var7 = 2003511533;
                           var7 = hn.hM(var7, -1845578929);
                           continue label69;
                        case 1376366195:
                        default:
                           if (var5 <= 12) {
                              var7 = 218200087;
                              var7 = hn.hJ(var7, 1285636844);
                           } else {
                              var7 = 1761553632;
                              var7 = hn.hI(var7, -1361572531);
                           }
                           break;
                        case 1376366196:
                           return (boolean)((int)-125285237L ^ true);
                     }
                  }
               }
            case 768236324:
               if (var1.isEmpty()) {
                  var7 = ((80270126) / (16) - (-1423914219)) * (-1718322051)
                     + -677214468;
               } else {
                  var7 = (
                        2054773642 / (2)
                           ^ 1870554503
                           ^ -72097801
                     )
                     - 2082913426;
               }
               break;
            case 768236325:
               return (boolean)(0);
            case 768236326:
            default:
               if (var0 != null) {
                  var7 = -870493732;
                  var7 = hn.hB(var7, 1541920839);
               } else {
                  var7 = ((80270126) / (16) - -1423914219) * (-1718322051)
                     + (-677214468);
               }
               break;
            case 768236327:
               br.g(1);
               return (boolean)((int)1915876342L ^ true);
         }
      }
   }

   private boolean L(MinecraftClient var1, BlockPos var2, List<BlockPos> var3) {
      int var9 = ((1269416956) - (106876060)) * -1296355801 + -1722580624;

      while (true) {
         switch (var9) {
            case 324169999:
               fU.a();
               var9 = -84715726;
               var9 = hn.bf(var9, 1499838793);
               break;
            case 324170000:
            default:
               long var4 = System.nanoTime();
               this.o = nB.d(var1.world, var2, var3, 8);
               this.V = this.g(var2, var3, 8, 8);
               aH.a.a("navCapture", var4);
               long var6 = System.nanoTime();
               co var8 = this.M(var1, var2).j(var2, var3, bd());
               aH.a.a("navSync", var6);
               if (var8 != null) {
                  var9 = (1713896217) - 1702661468 - 260786754;
               } else {
                  var9 = ((162348658) - (-1150255798) + (1019982122))
                        / 8
                     + -4254412;
               }

               while (true) {
                  switch (var9) {
                     case -249552005:
                     default:
                        if (var8.f()) {
                           var9 = -1053182738;
                           var9 = hn.bh(var9, -1684421365);
                        } else {
                           var9 = 162348658;
                           var9 = hn.bg(var9, -1527896518);
                        }
                        break;
                     case -249552004:
                        this.q = this.q + (Long.parseUnsignedLong("5o2utc10t96ka", 32) ^ 6632638281724238475L);
                        this.p = (boolean)(0);
                        this.t = List.of();
                        this.u = null;
                        this.W = -1;
                        this.m.p(var8.d());
                        this.H = var3;
                        this.j(var2, var8);
                        this.l("Nav: tim thay duong " + var8.d().size() + " buoc");
                        return (boolean)(1);
                     case -249552003:
                        this.q = this.q + (Long.parseUnsignedLong("vhnc22p1mnhf", 32) ^ 1136855512409398830L);
                        this.p = false;
                        this.t = List.of();
                        this.u = null;
                        this.m.q(var1);
                        this.H = var3;
                        this.j(var2, var8);
                        this.l("Nav: da o vi tri dung (0 buoc)");
                        return (boolean)(1);
                     case -249552002:
                        if (var8.d().isEmpty()) {
                           var9 = 11509377;
                           var9 = hn.bi(var9, 1137483497);
                        } else {
                           var9 = ((162348658) - (-1150255798) + 1019982122)
                                 / (8)
                              + -4254412;
                        }
                        break;
                     case -249552001:
                        if (!var8.a()) {
                           var9 = Math.max(790304377, -1442871554) / (10)
                              - (328582436);
                        } else {
                           var9 = (
                                 Math.max(Math.max(374652503, 943302097), 895756355)
                                    ^ -523231140
                                    ^ -359130851
                              )
                              - 1095858452;
                        }
                        break;
                     case -249552000:
                        oh.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("f6e6j3demcbbp", 32) ^ -3690467780145566343L),
                           Double.longBitsToDouble(Long.parseUnsignedLong(ag[109], 32) ^ 6968834515496075014L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2ffcpjt72h3p1", 32) ^ 7475299865995022113L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("he103rifur6l", 32) ^ 5237721683694939349L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7ipkqmo4h3vvq", 32) ^ 4136163414413279226L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ej8papn92pu3j", 32) ^ 6215858974184241267L)
                        );
                        var9 = -64332698 * (988707587)
                           ^ -218724302;
                        break;
                     case -249551999:
                        return (boolean)(0);
                  }
               }
         }
      }
   }

   private gZ M(MinecraftClient var1, BlockPos var2) {
      int var9 = 800277312 / (11) * 22299579
         + -533382508
         - (301000418);

      while (true) {
         switch (var9) {
            case -1996197817:
               gt.h((boolean)(0), (boolean)((int)-1874990669L ^ true), (boolean)((int)1206123103L ^ true));
               vE.h(1, 1, 2);
               var9 = (((629433642) * (-207219647) ^ 2094295835) + (-1385820136))
                     * (-708378713)
                  + (-753547041);
               break;
            case -1996197816:
            default:
               gZ var3 = new gZ(this.o, this.I(var1)).d(3);
               int var10001 = 15;
               if (var1.player == null) {
                  var9 = -43792546;
                  var9 = hn.aC(var9, -22149254);
               } else {
                  var9 = 441767799;
                  var9 = hn.aB(var9, 1926601880);
               }

               double var10002;
               label89:
               while (true) {
                  switch (var9) {
                     case 1518645103:
                     default:
                        var10002 = Double.longBitsToDouble(Long.parseUnsignedLong("1o343hsued1vi", 32) ^ 2021134984007813106L);
                        var9 = 2063839618;
                        var9 = hn.aD(var9, 206588052);
                        break label89;
                     case 1518645104:
                        var10002 = var1.player.getHealth();
                        var9 = 2063839618;
                        var9 = hn.aE(var9, -116401065);
                        break label89;
                     case 1518645105:
                        ZoomBridge.onScroll(Double.longBitsToDouble(Long.parseUnsignedLong("eku33vibugb3f", 32) ^ -1551380135097652113L));
                        UiFont.fontId((boolean)((int)-1716030994L ^ true));
                        var9 = 811589799;
                        var9 = hn.aA(var9, -1981717234);
                  }
               }

               switch (var9) {
                  case 1060481091:
                     return null;
                  case 1060481092:
                  default:
                     var3.e(var10001, var10002);
                     if (sc.a(var1, var2) != null) {
                        var9 = -576966560 + -1442515906 ^ -1307467044;
                     } else {
                        var9 = Math.max(-693674581 ^ -673587615, 1181747327)
                           - 820241749
                           + (539255575);
                     }
               }

               while (true) {
                  switch (var9) {
                     case 900761153:
                        var3.g(var2);
                        var9 = 1851493837 - (-652327130) - (1603059809);
                        break;
                     case 900761154:
                     default:
                        if (var2.equals(sc.f(var1))) {
                           var9 = -693674581;
                           var9 = hn.aF(var9, -1597410906);
                        } else {
                           var9 = (1851493837) - (-652327130) - (1603059809);
                        }
                        break;
                     case 900761156:
                        eR var4 = this.T;
                        final nB var5 = this.o;
                        final nB var6 = this.V;
                        if (var4 != null) {
                           var9 = ((-212878515) / 15 ^ -2136813702)
                                 * -1415213243
                              + 1912071463;
                        } else {
                           var9 = 459968977;
                           var9 = hn.aH(var9, 529138409);
                        }

                        int var10000;
                        label78:
                        while (true) {
                           switch (var9) {
                              case -326535583:
                                 lO.g(-1);
                                 var9 = (-1156050661) / (10) + (1591836458);
                                 break;
                              case -326535582:
                                 var10000 = 0;
                                 var9 = 800473149 / 8 * (421708053)
                                    + (1259381534);
                                 break label78;
                              case -326535581:
                                 var10000 = var4.glassBudget();
                                 var9 = 800473149;
                                 var9 = hn.aJ(var9, 2104924840);
                                 break label78;
                              case -326535580:
                              default:
                                 if (var6 == null) {
                                    var9 = Math.max(Math.max(459968977, 309136455), -687629475)
                                       + -786504559;
                                 } else {
                                    var9 = 768188256;
                                    var9 = hn.aI(var9, 1756354951);
                                 }
                           }
                        }

                        int var7;
                        final Set var8;
                        switch (var9) {
                           case 352998066:
                              jV.r(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2he1i26fdfa0n", 32) ^ 1677645912456275991L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5uu56abltai9s", 32) ^ 6955992499547883836L),
                                 Float.intBitsToFloat(1065353216)
                              );
                              CameraTweaksBridge.onPerspectiveChanged();
                           case 352998065:
                           default:
                              var7 = var10000;
                              var8 = this.c(var1);
                              if (var7 > 0) {
                                 var9 = 810004092;
                                 var9 = hn.aK(var9, 1751463709);
                              } else {
                                 var9 = Math.max(Math.max(-1569807712, -1855428661), -178054525)
                                       / 10
                                    ^ 1118427812;
                              }
                        }

                        while (true) {
                           switch (var9) {
                              case -1134979632:
                                 return var3;
                              case -1134979631:
                              default:
                                 var3.b(
                                       new sr() {
@Override
                                          public boolean allowed(int var1, int var2x, int var3x) {
                                             int var4x = 1880955299;
                                             var4x = bb.f(var4x, 1490081054);

                                             int var10000x;
                                             label24:
                                             while (true) {
                                                switch (var4x) {
                                                   case -357824165:
                                                      var10000x = 0;
                                                      var4x = -879321299;
                                                      var4x = bb.e(var4x, 682039737);
                                                      break label24;
                                                   case -357824163:
                                                   default:
                                                      if (this.penalty(var1, var2x, var3x)
                                                         == Double.longBitsToDouble(Long.parseUnsignedLong("199qn02vuoct1", 32) ^ 1488253862600782753L)) {
                                                         var4x = -324150767;
                                                         var4x = bb.c(var4x, 443607223);
                                                      } else {
                                                         var4x = -268273293;
                                                         var4x = bb.b(var4x, 603201581);
                                                      }
                                                      break;
                                                   case -357824162:
                                                      aX.i(Float.intBitsToFloat(-1082130432));
                                                      qk.a();
                                                   case -357824164:
                                                      var10000x = 1;
                                                      var4x = -879321299;
                                                      var4x = bb.d(var4x, -1295955960);
                                                      break label24;
                                                }
                                             }

                                             while (true) {
                                                switch (var4x) {
                                                   case -1528276022:
                                                      dP.d(1);
                                                      var4x = -2054607388;
                                                      var4x = bb.a(var4x, -223746955);
                                                      break;
                                                   case -1528276021:
                                                   default:
                                                      return (boolean)var10000x;
                                                }
                                             }
                                          }

                                          @Override
                                          public double penalty(int var1, int var2x, int var3x) {
                                             int var4x = -1094655420;
                                             var4x = bb.i(var4x, -1157645782);

                                             while (true) {
                                                switch (var4x) {
                                                   case -605109834:
                                                      return tk.f(var5, var6, var1, var2x, var3x);
                                                   case -605109833:
                                                      return Double.longBitsToDouble(Long.parseUnsignedLong("8fc2f5i9d1djs", 32) ^ 4053326717493753468L);
                                                   case -605109832:
                                                      if (pB.b(var1, var2x, var3x, var5::i, var6::i)) {
                                                         var4x = 1185080423;
                                                         var4x = bb.h(var4x, -752625059);
                                                      } else {
                                                         var4x = -1621641893;
                                                         var4x = bb.g(var4x, 903979805);
                                                      }
                                                      break;
                                                   case -605109831:
                                                   default:
                                                      if (uR.d(var1, var2x, var3x)) {
                                                         var4x = (666012473 + (864592283))
                                                               / (11)
                                                            ^ -744099031;
                                                      } else {
                                                         var4x = (
                                                               446999850
                                                                  ^ -170165371
                                                                  ^ 1976239075
                                                            )
                                                            + -912720938
                                                            + (501268073)
                                                            + (1505767981);
                                                      }
                                                      break;
                                                   case -605109830:
                                                      return Double.longBitsToDouble(Long.parseUnsignedLong("3thv967p85vqm", 32) ^ -9135576918366421162L);
                                                   case -605109829:
                                                      return nQ.y(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("c664i6ikeds30", 32) ^ 9000604610169598048L),
                                                         1,
                                                         10,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("dci9j4j275inl", 32) ^ -7617501061712786699L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("akm873cksr9lq", 32) ^ 1560786559107442362L),
                                                         1
                                                      );
                                                }
                                             }
                                          }

                                          @Override
                                          public boolean launchAllowed(int var1, int var2x, int var3x) {
                                             int var4x = -157635965;
                                             var4x = bb.n(var4x, -1313725423);

                                             while (true) {
                                                int var10000x;
                                                switch (var4x) {
                                                   case -1748259262:
                                                      return (boolean)((int)999113101L ^ true);
                                                   case -1748259261:
                                                      var10000x = 1;
                                                      var4x = -1640968061
                                                         - (1111299354)
                                                         + (1068489207);
                                                      break;
                                                   case -1748259260:
                                                      return (boolean)(1);
                                                   case -1748259259:
                                                      var10000x = 0;
                                                      var4x = -1640968061;
                                                      var4x = bb.m(var4x, -99909133);
                                                      break;
                                                   case -1748259258:
                                                      if (!uR.e(var1, var2x, var3x, var5.i(var1, var2x - (1), var3x))) {
                                                         var4x = 1708603418
                                                               * 1096258031
                                                               / 8
                                                            ^ 1669000458;
                                                      } else {
                                                         var4x = -1111970592;
                                                         var4x = bb.l(var4x, 1193328852);
                                                      }
                                                      continue;
                                                   case -1748259257:
                                                   default:
                                                      if (!var8.isEmpty()) {
                                                         var4x = 2077390849;
                                                         var4x = bb.k(var4x, -474557413);
                                                      } else {
                                                         var4x = 1232356967;
                                                         var4x = bb.j(var4x, -1822143372);
                                                      }
                                                      continue;
                                                   case -1748259256:
                                                      if (var8.contains(BlockPos.asLong(var1, var2x, var3x))) {
                                                         var4x = (
                                                               Math.max(
                                                                        (-2051327075) - -424637887,
                                                                        1491489000
                                                                     )
                                                                     - -1641872239
                                                                  ^ 379589357
                                                            )
                                                            + (-345485432);
                                                      } else {
                                                         var4x = (
                                                               1393962428
                                                                     / (10)
                                                                  ^ 167099976
                                                            )
                                                            - -389459173
                                                            + (2128234119);
                                                      }
                                                      continue;
                                                }

                                                switch (var4x) {
                                                   case -1683778208:
                                                   default:
                                                      return (boolean)var10000x;
                                                   case -1683778207:
                                                      gt.f(
                                                         (boolean)(0),
                                                         (boolean)((int)363883406L ^ true),
                                                         (boolean)((int)-1523334346L ^ true),
                                                         (boolean)(1),
                                                         (boolean)((int)-743123784L ^ true),
                                                         (boolean)(1)
                                                      );
                                                      as.L(2, Float.intBitsToFloat(0));
                                                      return (boolean)(1);
                                                }
                                             }
                                          }

},
                                       var7
                                    )
                                    .c(3);
                                 var9 = Math.max(Math.max(-1569807712, -1855428661), -178054525)
                                       / 10
                                    ^ 1118427812;
                                 break;
                              case -1134979630:
                                 bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("2rpjfmj0a8ilk", 32) ^ 1298848364659755700L));
                                 var9 = Math.max(
                                          Math.max(1586900161, -1207197669) / 13,
                                          730114163
                                       )
                                       / (4)
                                    ^ -1886692590;
                           }
                        }
                     case 900761157:
                        kN.f(0);
                        AutoTotemContract.needsOffhandRefill();
                     case 900761155:
                        var3.f(this.N.g(var1.player.age));
                        var9 = 760799465;
                        var9 = hn.aG(var9, -593094334);
                        break;
                     case 900761158:
                        if (this.aW(var1)) {
                           var9 = Math.max(2131249229 ^ 672155847, -963765500)
                              ^ 1655211721;
                        } else {
                           var9 = Math.max(760799465, -1593659656)
                              - (1054529898)
                              - -1194491589;
                        }
                  }
               }
         }
      }
   }

   private void N() {
      int var2 = (
            Math.max(1574493075 ^ 584050286, 2101252117) * (-648532629)
               ^ 1263829477
         )
         - (1856112016);

      while (true) {
         switch (var2) {
            case 1159649994:
            default:
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (var1 != null) {
                  var2 = (-651013497 + (956075658)) * 210279015 ^ -2121204824;
               } else {
                  var2 = (1345530995) + (26294739) ^ 823941829;
               }

               while (true) {
                  switch (var2) {
                     case 1624783999:
                     default:
                        if (var1.player != null) {
                           var2 = ((-33379524) - 1696545486)
                                 * -1446954251
                                 * (-1117973965)
                              - (-2072888208);
                        } else {
                           var2 = 1345530995;
                           var2 = hn.cW(var2, 1277463240);
                        }
                        break;
                     case 1624784000:
                        eH.q(Long.parseUnsignedLong("fpv10tqc98igi", 32) ^ -217262472886466030L, Long.parseUnsignedLong("69c2rvljt7dkh", 32) ^ 7255400143620650643L);
                        return;
                     case 1624784001:
                        this.U(var1, u(var1), this.ab, 16);
                        return;
                     case 1624784002:
                        if (var1.world == null) {
                           var2 = 1345530995;
                           var2 = hn.cX(var2, -453487198);
                        } else {
                           var2 = (
                                 Math.max(
                                       (-723929180 + 1691125307) * (1988782225),
                                       1589797747
                                    )
                                    ^ 17850873
                              )
                              + 17185271;
                        }
                        break;
                     case 1624784003:
                        return;
                  }
               }
            case 1159649995:
               rp.p(10);
               ny.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5ivujki1lnqj9", 32) ^ 6449105894949775977L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f3mtmg4u9bk4", 32) ^ 5156302388715630212L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6tgmbmb1rag5v", 32) ^ 3379612539036188863L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fhbiep0eh4l9f", 32) ^ 4087666233180312879L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4hrce719fb3i2", 32) ^ 643326694344986178L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bo156g53ubfs8", 32) ^ -8942839885863731320L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b55c3ksk3e426", 32) ^ -957151641835466682L),
                  1,
                  Float.intBitsToFloat(-1082130432)
               );
               var2 = Math.max(1965371619, 510662448) ^ 342516524;
         }
      }
   }

   public static int O(int var0) {
      int var1 = 1433005621;
      var1 = hn.hQ(var1, -1108970639);

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case 630599172:
               var10000 = -1;
               var1 = 1694668002;
               var1 = hn.hP(var1, -926199408);
               break label20;
            case 630599173:
               com.nnpg.aliceclient.access.b.G.d(10);
               com.nnpg.aliceclient.access.b.t.s(1, 3);
            case 630599174:
               var10000 = Math.min(64, var0 * 2);
               var1 = (1694668002 / 4 + 310964702) / 2
                  ^ -1541056233;
               break label20;
            case 630599175:
            default:
               if (var0 >= (64)) {
                  var1 = ((1051435506) - (2002349064)) / 15 ^ -642875321;
               } else {
                  var1 = (-301070907) / 14 * -1738292545
                     - 740175804
                     - 1385846886;
               }
         }
      }

      switch (var1) {
         case -1312714084:
         default:
            return var10000;
         case -1312714083:
            return VelocityPlusPlusBridge.shouldCancelLiquids();
      }
   }

   public static boolean P(BlockPos var0, List<BlockPos> var1, int var2) {
      int var5 = Math.max(-1940216676, -1488579020) ^ -649831564;

      while (true) {
         switch (var5) {
            case 2114080060:
               return (boolean)((int)1734738984L ^ true);
            case 2114080061:
               int[] var3 = Q(var0, var1);
               if (var3 != null) {
                  var5 = (65962943 * -564862653 ^ 378648227) / 15
                     + -639548080;
               } else {
                  var5 = -402539229;
                  var5 = hn.n(var5, -942387762);
               }

               while (true) {
                  switch (var5) {
                     case -760960357:
                     default:
                        Boolean var4 = lN.d(var3, var2);
                        if (var4 == null) {
                           var5 = -402539229 / (10)
                              + (-1246665769)
                              - -525959336;
                           break;
                        } else {
                           var5 = -1717947123
                                 * (-657332853)
                                 * 1248404609
                              + -1566652964;
                           switch (var5) {
                              case -882386837:
                              default:
                                 return var4;
                              case -882386836:
                           }
                        }
                     case -760960356:
                        FreecamBridge.isRunning();
                        ja.i(
                           Double.longBitsToDouble(Long.parseUnsignedLong("28dfj6kqklte3", 32) ^ -7222099017565801021L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fobfiq6nj8pdk", 32) ^ 4890331752795760052L)
                        );
                        return (boolean)ct.o(1, -1, -3);
                     case -760960355:
                        return R(var0, var1, var2);
                  }
               }
            case 2114080062:
               if (var2 <= 0) {
                  var5 = -1498671557;
                  var5 = hn.m(var5, 721261668);
               } else {
                  var5 = Math.max(
                        ((1266243029) + (1229659131)) * (1263584313),
                        -1140384577
                     )
                     - -1981920749;
               }
               break;
            case 2114080063:
               if (!var1.isEmpty()) {
                  var5 = ((-2135754699) * (1696546321) - -743938304)
                        / (11)
                     + (2102248335);
               } else {
                  var5 = -1498671557;
                  var5 = hn.l(var5, 669296963);
               }
               break;
            case 2114080064:
            default:
               if (var0 != null) {
                  var5 = -1591163118 + (-589724112);
               } else {
                  var5 = (-1498671557 ^ 1216360368 ^ -1761588764) + (81124557);
               }
               break;
            case 2114080065:
               throw null;
            case 2114080066:
               if (var1 != null) {
                  var5 = 255209109 / 5 + -1106352752 ^ -1088719214;
               } else {
                  var5 = (-1498671557 ^ 1216360368 ^ -1761588764) + (81124557);
               }
         }
      }
   }

   private static int[] Q(BlockPos var0, List<BlockPos> var1) {
      int var7 = Math.max((-1645568451) / (5), 1078376429)
         - (-1098934852);

      while (true) {
         switch (var7) {
            case -2117656020:
               return null;
            case -2117656019:
               int var2 = 0;
               int var3 = 0;
               var7 = 768745613;
               var7 = hn.gX(var7, -1250050892);

               while (true) {
                  switch (var7) {
                     case 750170366:
                        uJ.u(
                           1,
                           100,
                           100,
                           5,
                           1000,
                           Float.intBitsToFloat(-1054867456)
                        );
                     case 750170367:
                        if (var2 > (4096)) {
                           var7 = (1809862599) / (4) - (-297704722);
                        } else {
                           var7 = -163494389;
                           var7 = hn.hb(var7, 565165038);
                        }
                        break;
                     case 750170368:
                        var2++;
                        var7 = 1999690576;
                        var7 = hn.gZ(var7, 781269575);
                        break;
                     case 750170369:
                        var3++;
                        var7 = 768745613 / 9 * -420900747 + (1876384247);
                        break;
                     case 750170370:
                        int[] var8 = new int[(var2 + (1)) * 2];
                        var8[0] = var0.getX();
                        var8[1] = var0.getZ();
                        int var4 = 2;
                        int var5 = 0;
                        var7 = 1751377229;
                        var7 = hn.hc(var7, 853909916);

                        label79:
                        while (true) {
                           BlockPos var6;
                           switch (var7) {
                              case 881420932:
                                 return var8;
                              case 881420933:
                                 var6 = (BlockPos)var1.get(var5);
                                 if (var6 == null) {
                                    var7 = Math.max(1240571564, 1307546570)
                                          - (956912604)
                                          + (2125880674)
                                       ^ 2114337724
                                       ^ 1266958540;
                                 } else {
                                    var7 = -1291692889;
                                    var7 = hn.hd(var7, -1136967144);
                                 }
                                 break;
                              case 881420934:
                                 cU.c();
                                 GrimExperimentalContract.inventoryAfterAction();
                                 var7 = Math.max(995672715, 25813321) - -445466382;
                                 continue;
                              case 881420935:
                              default:
                                 if (var5 < var1.size()) {
                                    var7 = Math.max(-2026821749, -1684867470)
                                          * (-596906377)
                                          / (7)
                                          * (900993335)
                                       - 590749145;
                                 } else {
                                    var7 = 868292350 / (8) ^ 854673499;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var7) {
                                 case -1507924450:
                                    var8[var4] = var6.getX();
                                    var8[var4 + 1] = var6.getZ();
                                    var4 += 2;
                                    var7 = Math.max(
                                          (1228337801) * -1523768193 * 1234105047,
                                          -1175778717
                                       )
                                       ^ -1155557778;
                                    break;
                                 case -1507924449:
                                    var5++;
                                    var7 = 1225785462
                                          / 15
                                          * -830514585
                                       ^ -516437379;
                                    continue label79;
                                 case -1507924448:
                                 default:
                                    var7 = 1228337801;
                                    var7 = hn.he(var7, 900631933);
                                    break;
                                 case -1507924447:
                                    gT.i(
                                       14941,
                                       1,
                                       -1,
                                       -0.5,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("b65e2gklljtnh", 32) ^ -915142747049298191L)
                                    );
                                    sL.e(0);
                                    return new int[0];
                              }
                           }
                        }
                     case 750170371:
                        return null;
                     case 750170372:
                        if (var1.get(var3) != null) {
                           var7 = (713671835 + -1210762977 ^ -605887336) * (459799287)
                              + 352402738;
                        } else {
                           var7 = 1999690576 * (781817655) ^ -216137935;
                        }
                        break;
                     case 750170373:
                        if (var2 != 0) {
                           var7 = -824279628 - 2019068665
                              ^ 2050179652;
                        } else {
                           var7 = 1809862599;
                           var7 = hn.ha(var7, -64718419);
                        }
                        break;
                     case 750170374:
                     default:
                        if (var3 < var1.size()) {
                           var7 = -1544773620;
                           var7 = hn.gY(var7, 836997333);
                        } else {
                           var7 = (1926410836) / 14 ^ 612707843;
                        }
                  }
               }
            case -2117656018:
               if (var1 != null) {
                  var7 = Math.max(-365648281 / 9, -1324593240) ^ 2085826638;
               } else {
                  var7 = -1698550744;
                  var7 = hn.gU(var7, 1905671463);
               }
               break;
            case -2117656017:
               gt.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5apmjhjd4bs5j", 32) ^ -7689663761824223053L),
                  Float.intBitsToFloat(-1056964608),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(-1090519040)
               );
               return new int[0];
            case -2117656016:
               if (var1.isEmpty()) {
                  var7 = -1698550744;
                  var7 = hn.gW(var7, 707953198);
               } else {
                  var7 = 403473856;
                  var7 = hn.gV(var7, 1405553514);
               }
               break;
            case -2117656015:
            default:
               if (var0 != null) {
                  var7 = -1064255924;
                  var7 = hn.gT(var7, 1737931029);
               } else {
                  var7 = -1698550744;
                  var7 = hn.gS(var7, 410267380);
               }
         }
      }
   }

   private static boolean R(BlockPos var0, List<BlockPos> var1, int var2) {
      int var6 = (-1892260936) + (2062700052) + 1711068035 + (2107290127);

      while (true) {
         switch (var6) {
            case -306170023:
               if (!var1.isEmpty()) {
                  var6 = (528809762 / (16) ^ -257451105) + 1917487257
                     ^ -1905628581;
               } else {
                  var6 = Math.max(
                        Math.max(-1682315568, -798552401) + (-933411282),
                        836864885
                     )
                     + -1143034905;
               }
               break;
            case -306170022:
               if (var1 != null) {
                  var6 = 1337990885;
                  var6 = hn.fl(var6, -180882660);
               } else {
                  var6 = Math.max(
                        Math.max(-1682315568, -798552401) + (-933411282),
                        836864885
                     )
                     + (-1143034905);
               }
               break;
            case -306170021:
               int var3 = Math.max(1, 16);
               Iterator var4 = var1.iterator();
               var6 = -2054566852;
               var6 = hn.fn(var6, -1861729254);

               label66:
               while (true) {
                  BlockPos var5;
                  switch (var6) {
                     case -978548980:
                        return (boolean)((int)-1781195653L ^ true);
                     case -978548979:
                     default:
                        if (var4.hasNext()) {
                           var6 = -307314093;
                           var6 = hn.fo(var6, -290976756);
                        } else {
                           var6 = Math.max((-1952990712) / 9, -112671838)
                              + -865877142;
                        }
                        continue;
                     case -978548978:
                        throw null;
                     case -978548977:
                        var5 = (BlockPos)var4.next();
                        if (var5 == null) {
                           var6 = 1162356181;
                           var6 = hn.fq(var6, -1997324680);
                        } else {
                           var6 = 1152916708;
                           var6 = hn.fp(var6, -190058091);
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case 1115703264:
                           ly.a();
                           com.nnpg.aliceclient.access.b.w.c(100, 2);
                        case 1115703266:
                           if (Math.abs(var5.getX() - var0.getX()) < var3) {
                              var6 = -952868567;
                              var6 = hn.ft(var6, 2075319318);
                           } else {
                              var6 = 1636820491;
                              var6 = hn.fs(var6, -997375681);
                           }
                           break;
                        case 1115703265:
                           if (Math.abs(var5.getZ() - var0.getZ()) >= var3) {
                              var6 = 1636820491;
                              var6 = hn.fu(var6, 394525377);
                           } else {
                              var6 = -486125936 * 1462965927
                                 + 133343219;
                           }
                           break;
                        case 1115703267:
                           var6 = -2054566852;
                           var6 = hn.fv(var6, -11090395);
                           continue label66;
                        case 1115703268:
                           return (boolean)(1);
                        case 1115703269:
                        default:
                           var6 = -2054566852;
                           var6 = hn.fr(var6, -2110128320);
                           continue label66;
                     }
                  }
               }
            case -306170020:
               return (boolean)((int)-77166228L ^ true);
            case -306170019:
               if (var2 <= 0) {
                  var6 = Math.max(
                        Math.max(-1682315568, -798552401) + (-933411282),
                        836864885
                     )
                     + (-1143034905);
               } else {
                  var6 = 663800681;
                  var6 = hn.fm(var6, 1712719962);
               }
               break;
            case -306170018:
            default:
               if (var0 != null) {
                  var6 = (-1618021644 ^ -1941548662 ^ 661467939) + (-1189435651);
               } else {
                  var6 = Math.max(
                        Math.max(-1682315568, -798552401) + -933411282,
                        836864885
                     )
                     + -1143034905;
               }
               break;
            case -306170017:
               hU.a(
                  Double.longBitsToDouble(Long.parseUnsignedLong("47vvuvf5o0k8a", 32) ^ 280347959231533322L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7nbnkdeqhs1k2", 32) ^ 4290510338461140610L)
               );
               gM.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("793ftd29kmoce", 32) ^ 8398647505705460110L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ptl0c7ecfijh", 32) ^ 5982645497184635505L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ovrq6nner299", 32) ^ 5487207568057927977L),
                  2
               );
               var6 = -1249470657;
               var6 = hn.fk(var6, 1223122215);
         }
      }
   }

   public static int S(int var0, int var1) {
      int var3 = 1326275519;
      var3 = hn.ff(var3, -155408052);
      switch (var3) {
         case -747003776:
            gn.B(-3137, 2, 2);
            uJ.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("dj27lpb6rlfrf", 32) ^ -2771695319262773393L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5r19u0mpmo1a1", 32) ^ -2128727054656731839L),
               Float.intBitsToFloat(1065353216),
               Double.longBitsToDouble(Long.parseUnsignedLong("e9q10ecf7mu9o", 32) ^ 2662788958487542072L)
            );
            return az.b(
               0,
               8,
               2,
               64,
               100
            );
         case -747003775:
         default:
            Integer var2 = lN.e(var0, var1);
            if (var2 != null) {
               var3 = (
                     Math.max(-45692581 + -1215686706, -4117779) ^ 1251010794
                  )
                  - (-1888587698);
            } else {
               var3 = -303736179 / (10) ^ -606873417;
            }

            switch (var3) {
               case 635654583:
                  throw null;
               case 635654584:
                  return T(var0, var1);
               case 635654585:
               default:
                  return var2;
            }
      }
   }

   private static int T(int var0, int var1) {
      long var2 = (long)var0 * Math.max(1, var1 / 16);
      return (int)Math.min(Math.max(var0, 120000), Math.max(var0, var2));
   }

   private void U(MinecraftClient var1, BlockPos var2, List<BlockPos> var3, int var4) {
      int var13 = -206616456;
      var13 = hn.gR(var13, -1410916005);
      switch (var13) {
         case 470212618:
            BetterChatBridge.failureCount();
            qD.values();
         case 470212619:
         default:
            this.V();
            long var5 = System.nanoTime();
            this.o = nB.e(var1.world, var2, var3, var4, 16);
            this.V = this.g(var2, var3, var4, 16);
            aH.a.a("navCapture", var5);
            gZ var7 = this.M(var1, var2);
            cO var8 = this.ac;
            if (var4 <= (16)) {
               var13 = 1248146137;
               var13 = hn.gP(var13, 2081807845);
            } else {
               var13 = (-611866918) + 1683477883 - 309523233;
            }

            cO var10000;
            switch (var13) {
               case 762087732:
                  var10000 = new cO(var8.a(), var8.b(), var8.c(), var8.d(), var8.e(), var8.f(), S(var8.g(), var4), var8.h());
                  var13 = -1274306014 - -858898102;
                  break;
               case 762087733:
                  eH.L(1000);
                  qN.e(Long.parseUnsignedLong("aemrk7h3nl3pu", 32) ^ -6387383844248842434L);
               case 762087734:
               default:
                  var10000 = var8;
                  var13 = 509209664;
                  var13 = hn.gQ(var13, 1967137680);
            }

            switch (var13) {
               case -415407913:
                  return;
               case -415407912:
               default:
                  cO var9 = var10000;
                  this.s = var9.g();
                  this.ad = System.nanoTime();
                  long var10 = this.q = this.q + (Long.parseUnsignedLong("erifmdq14rm55", 32) ^ -1312246861908813660L);
                  this.t = var3;
                  this.u = var2.toImmutable();
                  this.v = var4;
                  this.p = (boolean)(1);
                  this.r = var7;
                  Thread var12 = new Thread(() -> {
                     co var8x;
                     try {
                        var8x = var7.j(var2, var3, var9);
                     } catch (Throwable var10x) {
                        var1.execute(() -> this.W(var10, var7, null, "Nav: loi search - " + var10x.getClass().getSimpleName()));
                        return;
                     }

                     var1.execute(() -> this.W(var10, var7, var8x, null));
                  }, "alice-nav-worker");
                  var12.setDaemon((boolean)((int)323671368L ^ true));
                  var12.start();
            }
      }
   }

   private void V() {
      int var2 = -1547402932;
      var2 = hn.ey(var2, -871202418);
      gZ var1;
      switch (var2) {
         case 1326002793:
            ba.c();
            InventoryTweaksBridge.uncapBundleScroll();
         case 1326002792:
         default:
            var1 = this.r;
            this.r = null;
            if (var1 != null) {
               var2 = (
                        Math.max(-839003866, -108960004) * (550277457)
                           ^ 72813908
                     )
                     * (1041447691)
                  + 1372596241;
            } else {
               var2 = -508737894;
               var2 = hn.ew(var2, 2109102386);
            }
      }

      while (true) {
         switch (var2) {
            case 675323401:
            default:
               var1.a();
               var2 = -508737894;
               var2 = hn.ex(var2, -302238263);
               break;
            case 675323402:
               return;
            case 675323403:
               return;
         }
      }
   }

   private void W(long var1, gZ var3, co var4, String var5) {
      int var17 = -1938026362;
      var17 = hn.dH(var17, 848764921);

      while (true) {
         switch (var17) {
            case 803858854:
               this.Z("Nav: bo qua search cu (da co search moi)");
               return;
            case 803858855:
               List var6 = this.t;
               BlockPos var7 = this.u;
               int var8 = this.v;
               int var9 = this.s;
               this.X(var4, var8, var9, var6.size());
               this.p = (boolean)(0);
               this.t = List.of();
               this.u = null;
               if (var5 != null) {
                  var17 = -922065054 / (16) ^ 1504602449;
               } else {
                  var17 = -1990992452;
                  var17 = hn.db(var17, 2044804931);
               }

               label238:
               while (true) {
                  int var10000;
                  switch (var17) {
                     case -1522610394:
                     default:
                        this.l(var5);
                        return;
                     case -1522610393:
                        this.C = null;
                        this.D = List.of();
                        this.B = 0;
                        this.j(var7, var4);
                        this.l("Nav: da o vi tri dung (0 buoc)");
                        this.m.q(MinecraftClient.getInstance());
                        this.H = var6;
                        return;
                     case -1522610392:
                        if (var4.f()) {
                           var17 = 1272787114;
                           var17 = hn.dd(var17, 989702594);
                        } else {
                           var17 = -1849345761;
                           var17 = hn.dc(var17, -741430674);
                        }
                        continue;
                     case -1522610391:
                        this.C = null;
                        this.D = List.of();
                        this.B = 0;
                        this.j(var7, var4);
                        this.l("Nav: tim thay duong " + var4.d().size() + " buoc");
                        this.W = -1;
                        this.m.p(var4.d());
                        this.H = var6;
                        var17 = -39306760;
                        var17 = hn.dh(var17, 223343327);
                        continue;
                     case -1522610390:
                        uA.e(
                           255,
                           Double.longBitsToDouble(Long.parseUnsignedLong("6a0n9ksne6p5", 32) ^ 227457401626237733L),
                           2,
                           -1.0,
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("2242mbogaidfr", 32) ^ 6994185183581255163L)
                        );
                        var17 = 322947708;
                        var17 = hn.cZ(var17, -1683333914);
                        continue;
                     case -1522610389:
                        var10000 = 0;
                        var17 = (956197632 + (264162942) ^ 493714851)
                           - 513679554;
                        break;
                     case -1522610388:
                        return;
                     case -1522610387:
                        if (var4 != null) {
                           var17 = Math.max(
                                 ((-645926177) * -1396865729 - -1595428566) * (1300371325),
                                 1744650794
                              )
                              + 1027706118;
                        } else {
                           var17 = 389859762;
                           var17 = hn.df(var17, 1087375840);
                        }
                        continue;
                     case -1522610386:
                        if (var4.d().isEmpty()) {
                           var17 = ((-158554021) + (-1621182648))
                                 * 986210697
                                 / 2
                                 * (1435617267)
                              - (-1377716000);
                        } else {
                           var17 = -1849345761;
                           var17 = hn.de(var17, -56125441);
                        }
                        continue;
                     case -1522610385:
                        if (var4 != null) {
                           var17 = Math.max(-411246154, 1353931213) ^ -175270171;
                        } else {
                           var17 = -1849345761 / (15) / 14
                              - (145868081)
                              + (-1367935898);
                        }
                        continue;
                     case -1522610384:
                        if (var4.a()) {
                           var17 = ((-58123466) - 1499831440 ^ -1362454481)
                              + (-459765506)
                              - 1296277598;
                        } else {
                           var17 = 389859762;
                           var17 = hn.dg(var17, 639087233);
                        }
                        continue;
                     case -1522610383:
                        if (var4 != null) {
                           var17 = Math.max(1354012910, 1058058555) * -2000836839
                              - (1675452940);
                        } else {
                           var17 = 282582528
                                 / 11
                                 * (1154172867)
                                 / 13
                                 * 940546021
                              - 1846146679;
                        }
                        continue;
                     case -1522610382:
                        if (var4.h() == cW.f) {
                           var17 = -1202539108;
                           var17 = hn.dj(var17, -2145596525);
                        } else {
                           var17 = 282582528;
                           var17 = hn.di(var17, -558838097);
                        }
                        continue;
                     case -1522610381:
                        var10000 = 1;
                        var17 = 956197632;
                        var17 = hn.dk(var17, -672547231);
                  }

                  int var10;
                  switch (var17) {
                     case 926032922:
                        vS.j((boolean)(0), (boolean)(0));
                        jT.k(
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("52k7gatqjl2ne", 32) ^ 7971635598865369838L),
                           5,
                           0,
                           255
                        );
                        return;
                     case 926032923:
                     default:
                        var10 = var10000;
                        if (var4 != null) {
                           var17 = -1213222239;
                           var17 = hn.dm(var17, -615067789);
                        } else {
                           var17 = -1313779754;
                           var17 = hn.dl(var17, 2124352652);
                        }
                  }

                  while (true) {
                     switch (var17) {
                        case 1640489763:
                           throw null;
                        case 1640489764:
                           var10000 = 1;
                           var17 = Math.max(-378492632, 1414693628) + (681842510);
                           break;
                        case 1640489765:
                           if (!var4.j()) {
                              var17 = -1305982185;
                              var17 = hn.dp(var17, 1915416820);
                           } else {
                              var17 = Math.max(
                                    -1313779754 / 4 / (4),
                                    -1059409813
                                 )
                                 + 1722601001;
                           }
                           continue;
                        case 1640489766:
                        default:
                           if (var4.h() == cW.b) {
                              var17 = -641182477;
                              var17 = hn.do(var17, -592852879);
                           } else {
                              var17 = -1313779754;
                              var17 = hn.dn(var17, -66284752);
                           }
                           continue;
                        case 1640489767:
                           var10000 = 0;
                           var17 = Math.max(-378492632, 1414693628) + (681842510);
                     }

                     int var11;

                     var17 = switch (var17) {
                        default -> {
                           var11 = var10000;
                           if (var10 == 0) {
                              yield -1305979615 / (11)
                                 + (-273567070)
                                 + -1611073181;
                           } else {
                              var17 = 81825644;
                              yield hn.dq(var17, -1816009901);
                           }
                        }
                        case 2096536139 -> throw null;
                     };

                     while (true) {
                        switch (var17) {
                           case -2003365675:
                              var10000 = -1;
                              var17 = -1432832577;
                              var17 = hn.dx(var17, -1677701853);
                              break;
                           case -2003365674:
                              if (!Y(var4, var9)) {
                                 var17 = -336038944;
                                 var17 = hn.dt(var17, -821007193);
                              } else {
                                 var17 = 81825644;
                                 var17 = hn.ds(var17, -1530868666);
                              }
                              continue;
                           case -2003365673:
                              var10000 = O(var8);
                              var17 = -1432832577;
                              var17 = hn.dw(var17, 1392894511);
                              break;
                           case -2003365672:
                              if (P(var7, var6, var8)) {
                                 var17 = 248073437;
                                 var17 = hn.dv(var17, -1469677472);
                              } else {
                                 var17 = 81825644;
                                 var17 = hn.du(var17, -907804946);
                              }
                              continue;
                           case -2003365671:
                              throw null;
                           case -2003365670:
                           default:
                              if (var11 == 0) {
                                 var17 = Math.max(-1673107977, 1322766214) - 1475647084
                                    ^ 2121542092;
                              } else {
                                 var17 = 81825644;
                                 var17 = hn.dr(var17, -448980209);
                              }
                              continue;
                        }

                        int var12;
                        MinecraftClient var13;

                        var17 = switch (var17) {
                           default -> {
                              var12 = var10000;
                              var13 = MinecraftClient.getInstance();
                              if (var12 > 0) {
                                 yield -796402521 - (-2039421004) + -1699387853
                                    ^ 1186259492;
                              } else {
                                 yield Math.max(
                                       Math.max(1448856521 + 941158634, -1424785369) ^ -988175503,
                                       1224167593
                                    )
                                    ^ -864904279;
                              }
                           }
                           case -656442992 -> throw null;
                        };

                        while (true) {
                           switch (var17) {
                              case -1569146625:
                                 this.C = var7;
                                 this.E = var8;
                                 this.D = var6;
                                 if (var4 != null) {
                                    var17 = (-2095980214) / 3 * -441978217
                                          + 71915847
                                          + (1131247362)
                                       ^ 883375803;
                                 } else {
                                    var17 = -1529184032 ^ -429575815 ^ 683946285;
                                 }

                                 int var10001;
                                 label221:
                                 while (true) {
                                    switch (var17) {
                                       case 1786478769:
                                          lo.j(-1, 0, 2);
                                          as.c(0);
                                          var17 = (
                                                (-911034554) * 1519516367
                                                   ^ 1875660168
                                                   ^ 1954806934
                                             )
                                             + -1557993888;
                                          break;
                                       case 1786478770:
                                          var10001 = 1;
                                          var17 = 422946827;
                                          var17 = hn.dB(var17, 1924333169);
                                          break label221;
                                       case 1786478771:
                                       default:
                                          if (var4.b()) {
                                             var17 = -650267258;
                                             var17 = hn.dA(var17, 763617294);
                                          } else {
                                             var17 = -1529184032 ^ -429575815 ^ 683946285;
                                          }
                                          break;
                                       case 1786478772:
                                          var10001 = 0;
                                          var17 = Math.max(
                                                Math.max((422946827) * (768282905), -1465481079),
                                                402630119
                                             )
                                             ^ -1314607781;
                                          break label221;
                                    }
                                 }

                                 MinecraftClient var14;
                                 int var15;
                                 switch (var17) {
                                    case -2017752759:
                                       ar.h(2, (boolean)((int)-445600467L ^ true), (boolean)(1));
                                       aG.i(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("a2mga7v5u18h2", 32) ^ -2214070897686306270L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5ohni341ajb51", 32) ^ 2026604546572790945L),
                                          0,
                                          2
                                       );
                                    case -2017752760:
                                    default:
                                       this.G = (boolean)var10001;
                                       this.j(var7, var4);
                                       var14 = MinecraftClient.getInstance();
                                       var15 = a(this.B++);
                                       if (var14 != null) {
                                          var17 = 1923951379;
                                          var17 = hn.dC(var17, 816437223);
                                       } else {
                                          var17 = -1822369817 + -100310023 - 96452116;
                                       }
                                 }

                                 label216:
                                 while (true) {
                                    switch (var17) {
                                       case -2019131957:
                                          var10001 = var14.player.age + var15;
                                          var17 = (1606519684) / 11 - 1713748448;
                                          break label216;
                                       case -2019131955:
                                       default:
                                          if (var14.player != null) {
                                             var17 = -605698456;
                                             var17 = hn.dD(var17, 2064255853);
                                          } else {
                                             var17 = -1822369817 + (-100310023) - 96452116;
                                          }
                                          break;
                                       case -2019131954:
                                          AutoTotemContract.needsOffhandRefill();
                                       case -2019131956:
                                          var10001 = var15;
                                          var17 = 1606519684;
                                          var17 = hn.dE(var17, -1132676204);
                                          break label216;
                                    }
                                 }

                                 while (true) {
                                    switch (var17) {
                                       case -1567701205:
                                          bi.A(16, -1);
                                          var17 = (-1405603993) - 1189584628 - 1843719143;
                                          break;
                                       case -1567701204:
                                       default:
                                          this.F = var10001;
                                          if (var4 == null) {
                                             var17 = Math.max(-1393617617, 1963238089) / 14
                                                - -471361578
                                                + (2025222874)
                                                + (1909060157);
                                          } else {
                                             var17 = 1443495789 / (3) - 230256656;
                                          }

                                          switch (var17) {
                                             case 250908605:
                                             default:
                                                var10000 = -1;
                                                var17 = -1599577062;
                                                var17 = hn.dF(var17, 435463147);
                                                break;
                                             case 250908606:
                                                rd.c();
                                                return;
                                             case 250908607:
                                                var10000 = var4.g();
                                                var17 = -1599577062;
                                                var17 = hn.dG(var17, 1264786018);
                                          }

                                          switch (var17) {
                                             case -912705947:
                                                jT.o(
                                                   2,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("385tlpp801ecr", 32) ^ 8380835854293186971L),
                                                   0,
                                                   -1,
                                                   11
                                                );
                                                eT.a();
                                             case -912705948:
                                             default:
                                                int var16 = var10000;
                                                this.m.q(MinecraftClient.getInstance());
                                                this.H = List.of();
                                                this.l("Nav: KHONG tim thay duong (expanded " + var16 + ", captured " + this.o.a() + " sections)");
                                                var17 = Math.max(-39306760 + 25290762, 160229670)
                                                      + (844217547)
                                                   ^ -1629459747;
                                                continue label238;
                                          }
                                    }
                                 }
                              case -1569146624:
                                 if (var13.player != null) {
                                    var17 = (-520139833 - 326691014 + (1714353755) ^ -69580924)
                                       + -2074023796
                                       - (-1437118879);
                                 } else {
                                    var17 = Math.max(
                                          Math.max(1448856521 + (941158634), -1424785369)
                                             ^ -988175503,
                                          1224167593
                                       )
                                       ^ -864904279;
                                 }
                                 break;
                              case -1569146623:
                                 if (J(var6, this.ab)) {
                                    var17 = 681173751 / (9)
                                          - -2104836111
                                          + -1318221973
                                          - (1380079334)
                                       ^ 1130097132;
                                 } else {
                                    var17 = 1448856521;
                                    var17 = hn.dz(var17, -880535412);
                                 }
                                 break;
                              case -1569146622:
                              default:
                                 if (var13 != null) {
                                    var17 = 1168992747;
                                    var17 = hn.dy(var17, -2022912791);
                                 } else {
                                    var17 = Math.max(
                                          Math.max((1448856521) + 941158634, -1424785369)
                                             ^ -988175503,
                                          1224167593
                                       )
                                       ^ -864904279;
                                 }
                                 break;
                              case -1569146621:
                                 if (var13.world != null) {
                                    var17 = -1789359910
                                       - (1190753276)
                                       + (386812667)
                                       + (1024153896);
                                 } else {
                                    var17 = Math.max(
                                          Math.max(1448856521 + (941158634), -1424785369) ^ -988175503, 1224167593
                                       )
                                       ^ -864904279;
                                 }
                                 break;
                              case -1569146620:
                                 this.l("Nav: khong co duong trong vung " + var8 + " - mo rong vung tim " + var12);
                                 this.U(var13, u(var13), var6, var12);
                                 return;
                              case -1569146619:
                                 ei.a();
                                 ap.g(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4k1e7ck6r3g64", 32) ^ 722202552098209988L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("338in4pb1lr4n", 32) ^ -8191388950068532073L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("18uoqc72qmk1u", 32) ^ 3137630572624171070L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("2rruo39b3sf5h", 32) ^ 3310101858768272561L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f3lie61k830nb", 32) ^ -5632228314161511701L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4iab4t4sa5337", 32) ^ -8559824563907425177L)
                                 );
                                 return;
                           }
                        }
                     }
                  }
               }
            case 803858856:
               jV.c(
                  11,
                  2,
                  -1,
                  2,
                  0,
                  8
               );
               var17 = 1281714811;
               var17 = hn.cY(var17, -674333441);
               break;
            case 803858857:
            default:
               if (this.r == var3) {
                  var17 = -1687496950;
                  var17 = hn.da(var17, -1329422839);
               } else {
                  var17 = (-1796364320) - -607900724 - (-762784617) + (1729900225)
                     ^ 1649754005;
               }
               break;
            case 803858858:
               this.r = null;
               var17 = -1796364320 - (-607900724) - (-762784617) + 1729900225
                  ^ 1649754005;
               break;
            case 803858859:
               if (var1 != this.q) {
                  var17 = (1121449875 + 80386937) / 2 + 202940448;
               } else {
                  var17 = (1865895340) - -999953 ^ 1085236762;
               }
         }
      }
   }

   private void X(co var1, int var2, int var3, int var4) {
      int var10 = (((-698189419) - -1414101824) / 16 + (1931365679))
            * (-1507859133)
         ^ -533165908;

      while (true) {
         switch (var10) {
            case 1995815128:
            default:
               long var5 = (System.nanoTime() - this.ad) / (Long.parseUnsignedLong("4guc04vg0nlf9", 32) ^ 5222346151663277993L);
               if (var1 == null) {
                  var10 = 542646603;
                  var10 = hn.bv(var10, 2107637422);
               } else {
                  var10 = -1962597998;
                  var10 = hn.bu(var10, -994570001);
               }

               switch (var10) {
                  case 1484666539:
                     ev.d(
                        (boolean)(1),
                        -10867,
                        -8,
                        Double.longBitsToDouble(Long.parseUnsignedLong("e2n2dg1aa26s7", 32) ^ -2396955688096949369L),
                        100,
                        1.0,
                        -1
                     );
                  case 1484666541:
                     int var7 = 0;
                     Iterator var8 = var1.d().iterator();
                     var10 = 981192578;
                     var10 = hn.bw(var10, 1039102147);

                     label66:
                     while (true) {
                        sv var9;
                        switch (var10) {
                           case 1414733572:
                              var9 = (sv)var8.next();
                              if (var9.c() != com.nnpg.aliceclient.access.b.b.g) {
                                 var10 = Math.max(1497717570, 392435746)
                                       * (28914601)
                                       / 16
                                    ^ 1067575812;
                              } else {
                                 var10 = -121822906;
                                 var10 = hn.by(var10, -1436079257);
                              }
                              break;
                           case 1414733573:
                              Modules.loopCategories();
                              var10 = Math.max(-140745762, -2096448395) - 921135840;
                              continue;
                           case 1414733574:
                           default:
                              if (var8.hasNext()) {
                                 var10 = Math.max(
                                          2035280657 * -1597402813 ^ -416864397,
                                          276655420
                                       )
                                       / (14)
                                    + (1394972471);
                              } else {
                                 var10 = -1494788789;
                                 var10 = hn.bx(var10, -1239323279);
                              }
                              continue;
                           case 1414733575:
                              Logger var25 = a;
                              String var26 = "search margin={} budget={} goals={} expanded={} ms={} moves={} glass={} stop={} sections={}";
                              Object[] var27 = new Object[9];
                              var27[0] = var2;
                              var27[1] = var3;
                              var27[2] = var4;
                              var27[3] = var1.g();
                              var27[4] = var5;
                              var27[5] = var1.d().size();
                              var27[6] = var7;
                              var27[7] = var1.h();
                              int var10004 = 8;
                              if (this.o == null) {
                                 var10 = -1045510838;
                                 var10 = hn.bB(var10, -507959342);
                              } else {
                                 var10 = Math.max(-1531070030 - (-1034081784), 957810736)
                                       / 12
                                       * 1824681273
                                    ^ -1431289680;
                              }

                              int var10005;
                              label57:
                              while (true) {
                                 switch (var10) {
                                    case 795085664:
                                    default:
                                       var10005 = -1;
                                       var10 = Math.max(710855782 - -789977633, 1548704254)
                                          - -271722535;
                                       break label57;
                                    case 795085665:
                                       var10005 = this.o.a();
                                       var10 = 710855782;
                                       var10 = hn.bC(var10, -1671565719);
                                       break label57;
                                    case 795085666:
                                       iC.o(
                                          -11895,
                                          0,
                                          2,
                                          1,
                                          -1,
                                          4
                                       );
                                       jV.g(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("m04ghutgqe7f", 32) ^ 5404478499837524207L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("ecdl1isoh70b5", 32) ^ 6469035585499791717L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("c3nc5ecsgs0g6", 32) ^ 9092069952655852038L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("42h3tqbklt4i5", 32) ^ -93311347456044475L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("dla4nbr037e28", 32) ^ -7304672162387609528L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("aj5pttm7tc8t7", 32) ^ -1599272727140228185L),
                                          0,
                                          8,
                                          8
                                       );
                                       var10 = Math.max(-658696865, -1321450900) - (366353541);
                                 }
                              }

                              switch (var10) {
                                 case 1820426789:
                                 default:
                                    var27[var10004] = var10005;
                                    var25.info(var26, var27);
                                    return;
                                 case 1820426790:
                                    aA.h(
                                       0,
                                       1,
                                       -6,
                                       0,
                                       (boolean)(0),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("9636mvv6t8ed9", 32) ^ -3231096338480088663L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("78tkngf14gtr0", 32) ^ -3781168244974913696L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ajvmh1ljup8ou", 32) ^ 1593941173644075806L),
                                       (boolean)(1)
                                    );
                                    return;
                              }
                        }

                        while (true) {
                           switch (var10) {
                              case -1058309044:
                                 var7++;
                                 var10 = -248396091;
                                 var10 = hn.bA(var10, -875496443);
                                 break;
                              case -1058309043:
                                 var10 = ((981192578) * 1658170915 ^ -1520109272)
                                       * (-1819629903)
                                    + (-32058504);
                                 continue label66;
                              case -1058309042:
                              default:
                                 if (var9.c() == com.nnpg.aliceclient.access.b.b.e) {
                                    var10 = -121822906;
                                    var10 = hn.bz(var10, 1985344130);
                                 } else {
                                    var10 = Math.max(-248396091, 1063877228) + -2122186271;
                                 }
                                 break;
                              case -1058309041:
                                 my.v(
                                    31,
                                    2,
                                    0,
                                    2,
                                    2,
                                    0,
                                    0
                                 );
                                 as.E(
                                    2,
                                    (boolean)((int)-877658610L ^ true),
                                    (boolean)((int)1827834994L ^ true),
                                    (boolean)(0),
                                    (boolean)(0),
                                    0
                                 );
                                 return;
                           }
                        }
                     }
                  case 1484666540:
                  default:
                     Logger var10000 = a;
                     String var10001 = "search margin={} budget={} goals={} ms={} result=null";
                     Object[] var10002 = new Object[4];
                     var10002[0] = var2;
                     var10002[1] = var3;
                     var10002[2] = var4;
                     var10002[3] = var5;
                     var10000.info(var10001, var10002);
                     return;
               }
            case 1995815129:
               pc.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6pohuhejb57h4", 32) ^ -5997037084279136732L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ohvigicnid33", 32) ^ -6649579673464785821L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eii62l61k7um0", 32) ^ 2974841587185744576L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4mduuk8e4rck0", 32) ^ -803929220621421952L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ulenahb429me", 32) ^ 8117130660629522126L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ibmjnvemteqo", 32) ^ 5273385034704665432L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0)
               );
               var10 = Math.max(832012501, -1408461965)
                  - (-1982925955)
                  + (1734880917);
         }
      }
   }

   private static boolean Y(co var0, int var1) {
      int var2 = 1188190434;
      var2 = hn.cv(var2, -677949302);

      while (true) {
         int var10000;
         switch (var2) {
            case 661253632:
               if (var0.g() >= var1) {
                  var2 = (1843865769) / 9 - (-148247039) + (308132621);
               } else {
                  var2 = 810270403;
                  var2 = hn.ct(var2, 1769502008);
               }
               continue;
            case 661253633:
               if (var1 > 0) {
                  var2 = -600390373 + 497020278 ^ -557884271;
               } else {
                  var2 = 810270403;
                  var2 = hn.cs(var2, 549883579);
               }
               continue;
            case 661253634:
               var10000 = 1;
               var2 = Math.max(
                     85142743 * (1446129173) / 14 / (12),
                     -374608846
                  )
                  - -1121389912;
               break;
            case 661253635:
            default:
               if (var0 != null) {
                  var2 = -561711929;
                  var2 = hn.cr(var2, 397710076);
               } else {
                  var2 = 1843865769;
                  var2 = hn.cq(var2, 1204340930);
               }
               continue;
            case 661253636:
               ol.q(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bpse0r68u0kgl", 32) ^ -4831868884503997931L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5iaibo720v2ke", 32) ^ 1833892768860048014L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5dgp4s24r6o2a", 32) ^ -1642928892258590646L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9cv1ugtlqvq14", 32) ^ -6225031833584670684L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("93016lqiid64t", 32) ^ -5881658581808932707L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5rgcucve5fhhg", 32) ^ 7075610658491319856L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("49rtks3ohj3ec", 32) ^ 355701773796216268L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5fabr50incgll", 32) ^ 1705029346293858997L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("mfsjpkc5e8bd", 32) ^ 5433192509555024237L)
               );
               return (boolean)eH.e(
                  Long.parseUnsignedLong("di2hv639bagqs", 32) ^ -2807361938786008226L,
                  Long.parseUnsignedLong("7gq24pskqck5s", 32) ^ -8676260338676945079L,
                  Long.parseUnsignedLong("7ifu0sofa483h", 32) ^ 8736913896711004284L
               );
            case 661253637:
               var10000 = 0;
               var2 = 85142743;
               var2 = hn.cu(var2, 855911921);
         }

         switch (var2) {
            case 1117457483:
               kx.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("514orctapma4c", 32) ^ 8026289091536169100L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c268hdr60k0d2", 32) ^ -9144258400831798878L),
                  0,
                  2,
                  2,
                  1
               );
            case 1117457484:
            default:
               return (boolean)var10000;
         }
      }
   }

   private void Z(String var1) {
      int var4 = -1282336633;
      var4 = hn.k(var4, 381356466);
      long var2;
      switch (var4) {
         case -2003393219:
            py.x(
               0,
               0,
               2,
               Double.longBitsToDouble(Long.parseUnsignedLong("6kmiqkqbfb36l", 32) ^ 7663537387468066005L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cut3qu210dcrg", 32) ^ 8107740402565952368L),
               127,
               -1,
               2,
               -1
            );
            return;
         case -2003393218:
         default:
            var2 = System.nanoTime();
            if (var2 - this.I < (Long.parseUnsignedLong("a8qcdfre7dmo6", 32) ^ -6599588212929380602L)) {
               var4 = -1280681825;
               var4 = hn.j(var4, 1447685508);
            } else {
               var4 = -931278656
                  - -889937694
                  + (1245499051)
                  + 1152962713
                  - (571698987);
            }
      }

      while (true) {
         switch (var4) {
            case 1785421814:
               gM.k(2, 14);
               jn.y(-6, 1);
               var4 = (-305484373 * 1675679935 ^ -581253447)
                  + (-1068162713)
                  + (1873302214);
               break;
            case 1785421815:
               this.I = var2;
               this.l(var1);
               return;
            case 1785421816:
            default:
               return;
         }
      }
   }

   public boolean aa() {
      int var1 = -1621411465;
      var1 = hn.cy(var1, -743665780);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case 1435068734:
               if (!this.p) {
                  var1 = Math.max(
                        1855711483 + -140580854 - -47968984 - (1929694176),
                        -1562842595
                     )
                     + 1601663301;
               } else {
                  var1 = -1915177160;
                  var1 = hn.cw(var1, 619966247);
               }
               break;
            case 1435068736:
               lo.z(2, 12);
               kk.h(Double.longBitsToDouble(Long.parseUnsignedLong("38179j40t9e0b", 32) ^ -8361801764750182389L));
            case 1435068735:
               var10000 = 1;
               var1 = Math.max(-550881816, -750964257) - -203115801;
               break label30;
            case 1435068737:
            default:
               if (!this.aM()) {
                  var1 = (1885719023 + (-2067002142)) * -766860049 - 201721825;
               } else {
                  var1 = (-1915177160) - (1379011112) - -434289711;
               }
               break;
            case 1435068738:
               if (this.m.b()) {
                  var1 = -1915177160 - (1379011112) - -434289711;
               } else {
                  var1 = Math.max(1656135778, -245421544) ^ 926927137;
               }
               break;
            case 1435068739:
               var10000 = 0;
               var1 = -550881816;
               var1 = hn.cx(var1, -2092166182);
               break label30;
         }
      }

      switch (var1) {
         case -347766015:
         default:
            return (boolean)var10000;
         case -347766014:
            throw null;
      }
   }

   public boolean ab() {
      return this.m.}

   public void ac() {
      this.K.clear();
      this.C = null;
      this.D = List.of();
      this.G = (boolean)(0);
      this.F = 0;
      this.z = 0;
      this.A = null;
      this.B = 0;
   }

   public void ad(BlockPos var1, int var2) {
      int var5 = -58779251;
      var5 = hn.eV(var5, -1782406725);

      while (true) {
         switch (var5) {
            case 1096424847:
               long var3 = (long)var2 * var2;
               this.K
                  .keySet()
                  .removeIf(
                     var3x -> (boolean)(!(var3x.b().getSquaredDistance(var1) <= var3) && !(var3x.c().getSquaredDistance(var1) <= var3)
                        ? 0
                        : 1)
                  );
               if (this.C != null) {
                  var5 = -1829157755 / 7 + -2074130084;
               } else {
                  var5 = 92151184;
                  var5 = hn.eT(var5, 362836908);
               }

               while (true) {
                  switch (var5) {
                     case 1959528959:
                        return;
                     case 1959528960:
                        sk.j(
                           1,
                           1,
                           100,
                           Double.longBitsToDouble(Long.parseUnsignedLong("chsa9m1786l91", 32) ^ -643652250156968671L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("en6vd52mu3qo9", 32) ^ -6081006112861983991L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ct8bodadth4m8", 32) ^ -8169115849796840760L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3a72nveemhv1a", 32) ^ 3827030521547389994L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9fa12ulibmghq", 32) ^ 2907111996819980858L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bp5oe2ae6p3tn", 32) ^ -230231057852756041L)
                        );
                        ey.n(
                           0,
                           -3,
                           -1,
                           1000,
                           Float.intBitsToFloat(1073741824),
                           4,
                           -1,
                           0
                        );
                     case 1959528961:
                        this.C = null;
                        this.D = List.of();
                        this.G = (boolean)(0);
                        this.F = 0;
                        this.B = 0;
                        return;
                     case 1959528962:
                  }

                  if (!this.ae(var1)) {
                     var5 = 92151184;
                     var5 = hn.eU(var5, 1012159729);
                  } else {
                     var5 = (-1222975510) + -775779924 + (-336682901);
                  }
               }
            case 1096424848:
            default:
               if (var1 == null) {
                  var5 = (
                        (Math.max(-367578195, -1536332195) ^ -1121000069)
                              / (9)
                           ^ -1619188163
                     )
                     + -1433539666;
               } else {
                  var5 = -398420314;
                  var5 = hn.eS(var5, -567375066);
               }
               break;
            case 1096424849:
               return;
            case 1096424850:
               fH.n(
                  -1532,
                  1,
                  5,
                  100,
                  3
               );
               return;
         }
      }
   }

   private boolean ae(BlockPos var1) {
      int var10 = 958459083 * (-1060775387) - 850366041;
      switch (var10) {
         case -1863415553:
            rR.g(Double.longBitsToDouble(Long.parseUnsignedLong("2d9dh575n0gih", 32) ^ -7397812019821264303L));
         case -1863415554:
         default:
            int var2 = this.C.getX();
            int var3 = var2;
            int var4 = this.C.getY();
            int var5 = var4;
            int var6 = this.C.getZ();
            int var7 = var6;
            Iterator var8 = this.D.iterator();
            var10 = -789178128;
            var10 = hn.ho(var10, -1326529214);

            while (true) {
               int var10000;
               switch (var10) {
                  case -1021319466:
                     if (var1.getX() <= var3 + this.E) {
                        var10 = 1121937230;
                        var10 = hn.hu(var10, 1125644385);
                     } else {
                        var10 = 950620323;
                        var10 = hn.ht(var10, -2126124393);
                     }
                     continue;
                  case -1021319465:
                  default:
                     if (var8.hasNext()) {
                        var10 = 1018670692;
                        var10 = hn.hp(var10, 1662451939);
                     } else {
                        var10 = Math.max((-2001987854) * (852278001), -833615525)
                           + -2050192741
                           + (-36835728);
                     }
                     continue;
                  case -1021319464:
                     var10000 = 0;
                     var10 = 1491184901;
                     var10 = hn.hz(var10, -837760980);
                     break;
                  case -1021319463:
                     if (var1.getZ() >= var6 - this.E) {
                        var10 = Math.max(-1148527269, 1813384749) - -1460263089;
                     } else {
                        var10 = Math.max(
                              950620323 - (1430203622) + -1904996466 + -1981233977,
                              -1600704907
                           )
                           ^ 953753290;
                     }
                     continue;
                  case -1021319462:
                     var10000 = 1;
                     var10 = 1700221697
                              / (8)
                              * (-1586009069)
                           + (-1699605678)
                        ^ 1478427535;
                     break;
                  case -1021319461:
                     bi.d(-1);
                     return (boolean)pG.S(0);
                  case -1021319460:
                     if (var1.getY() <= var5 + 16) {
                        var10 = -253437868;
                        var10 = hn.hy(var10, 7888464);
                     } else {
                        var10 = Math.max(
                              950620323 - (1430203622) + -1904996466 + -1981233977,
                              -1600704907
                           )
                           ^ 953753290;
                     }
                     continue;
                  case -1021319459:
                     if (var1.getX() >= var2 - this.E) {
                        var10 = 646233691;
                        var10 = hn.hs(var10, 1435843734);
                     } else {
                        var10 = Math.max(
                              950620323
                                 - 1430203622
                                 + (-1904996466)
                                 + (-1981233977),
                              -1600704907
                           )
                           ^ 953753290;
                     }
                     continue;
                  case -1021319458:
                     if (var1.getZ() <= var7 + this.E) {
                        var10 = 166750964;
                        var10 = hn.hv(var10, 974552709);
                     } else {
                        var10 = Math.max(
                              950620323 - 1430203622 + -1904996466 + -1981233977,
                              -1600704907
                           )
                           ^ 953753290;
                     }
                     continue;
                  case -1021319457:
                     BlockPos var9 = (BlockPos)var8.next();
                     if (var9 == null) {
                        var10 = -1580807221 / (11) / (16)
                           + (-429867390);
                     } else {
                        var10 = (1877083818) - (1947667111) + (-368265957);
                     }

                     switch (var10) {
                        case -438849250:
                           var2 = Math.min(var2, var9.getX());
                           var3 = Math.max(var3, var9.getX());
                           var4 = Math.min(var4, var9.getY());
                           var5 = Math.max(var5, var9.getY());
                           var6 = Math.min(var6, var9.getZ());
                           var7 = Math.max(var7, var9.getZ());
                           var10 = -789178128;
                           var10 = hn.hr(var10, -669432626);
                           continue;
                        case -438849249:
                        default:
                           var10 = -789178128;
                           var10 = hn.hq(var10, -1371628675);
                           continue;
                        case -438849248:
                           throw null;
                     }
                  case -1021319456:
                     if (var1.getY() >= var4 - 16) {
                        var10 = -673894808;
                        var10 = hn.hx(var10, 1850728138);
                     } else {
                        var10 = 950620323;
                        var10 = hn.hw(var10, -1688017524);
                     }
                     continue;
               }

               switch (var10) {
                  case -1593902084:
                     qk.B(13, 0);
                     dM.g(
                        3,
                        1,
                        Long.parseUnsignedLong("8u01fc06j8i2c", 32) ^ -8142456036700960691L,
                        true,
                        Long.parseUnsignedLong("6fok6mticasem", 32) ^ 7485693652870984150L,
                        100,
                        2
                     );
                  case -1593902083:
                  default:
                     return (boolean)var10000;
               }
            }
      }
   }

   public int af() {
      return this.K.size();
   }

   public void ag(tC var1, int var2) {
      this.K.put(var1, var2);
   }

   public void ah(BlockPos var1, List<BlockPos> var2, int var3) {
      this.C = var1;
      this.D = List.copyOf(var2);
      this.E = var3;
      this.G = (boolean)(1);
   }

   public boolean ai() {
      int var1 = 1450687217 * 1596451677 + 1505539823 + -343657344;

      while (true) {
         int var10000;
         switch (var1) {
            case -2129522693:
               var10000 = 0;
               var1 = Math.max(
                     Math.max(920041508, 1450219750) * -1063429325 ^ -1801895981,
                     -1141122773
                  )
                  - (-1752160554);
               break;
            case -2129522692:
            default:
               if (this.C != null) {
                  var1 = (1816859714 - (-1653115056)) * 268282007 - (507366362)
                     ^ -1985046247;
               } else {
                  var1 = -285926264;
                  var1 = hn.gB(var1, -1118470568);
               }
               continue;
            case -2129522691:
               var10000 = 1;
               var1 = 920041508;
               var1 = hn.gC(var1, 1342105265);
               break;
            case -2129522690:
               throw null;
         }

         switch (var1) {
            case 2143215914:
               eH.x(Long.parseUnsignedLong("678drq7u5beke", 32) ^ 7179225791561316996L, Long.parseUnsignedLong("fu5o936gop7ea", 32) ^ 65573663884403253L);
               as.d(0);
            case 2143215915:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean aj(List<BlockPos> var1) {
      int var3 = -1066089855;
      var3 = hn.ep(var3, -1830922168);
      MinecraftClient var2;
      switch (var3) {
         case -28402812:
            iu.E(Double.longBitsToDouble(Long.parseUnsignedLong("dv55lj6rorjbd", 32) ^ -6937595554150101651L));
            hP.i(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1097859072));
         case -28402811:
         default:
            var2 = MinecraftClient.getInstance();
            if (this.G) {
               var3 = 1460248675;
               var3 = hn.ef(var3, 1149107053);
            } else {
               var3 = 1755051719;
               var3 = hn.ee(var3, -1000033481);
            }
      }

      while (true) {
         int var10000;
         switch (var3) {
            case 1164025893:
            default:
               if (this.C != null) {
                  var3 = (732174897)
                     - (-582108419)
                     - (1134515807)
                     - (-1652829490)
                     + -668571103;
               } else {
                  var3 = 1755051719 * -499586761 + -42636476 ^ 1367027491;
               }
               continue;
            case 1164025894:
               return (boolean)((int)-1084754655L ^ true);
            case 1164025895:
               var10000 = 1;
               var3 = 1907727894;
               var3 = hn.eo(var3, -273684963);
               break;
            case 1164025896:
               if (var1 != null) {
                  var3 = ((1483763911) / (2) ^ 926628102 ^ 1045337082)
                        - 913824332
                     ^ -1414260637;
               } else {
                  var3 = 1755051719 * (-499586761) + -42636476 ^ 1367027491;
               }
               continue;
            case 1164025897:
               dz.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5fikvaous4shu", 32) ^ 7510490521345880638L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("oifme6iqsiks", 32) ^ 5510706587035912860L),
                  -7
               );
               mj.var3 = -2097280020;
               var3 = hn.ed(var3, -1539331577);
               continue;
            case 1164025898:
               var10000 = 0;
               var3 = -90830975 - -181544890 + -1706969068;
               break;
            case 1164025899:
               if (this.C.equals(u(var2))) {
                  var3 = 1149332884;
                  var3 = hn.el(var3, 2117615247);
               } else {
                  var3 = 1195059138;
                  var3 = hn.ek(var3, 1383413460);
               }
               continue;
            case 1164025900:
               if (var2 != null) {
                  var3 = 1549251523;
                  var3 = hn.eh(var3, -972209683);
               } else {
                  var3 = 1755051719;
                  var3 = hn.eg(var3, -1719007550);
               }
               continue;
            case 1164025901:
               if (this.D.containsAll(var1)) {
                  var3 = -1842647233;
                  var3 = hn.en(var3, -1670605286);
               } else {
                  var3 = 1195059138;
                  var3 = hn.em(var3, -1177729732);
               }
               continue;
            case 1164025902:
               if (var2.player != null) {
                  var3 = -1892354694;
                  var3 = hn.ej(var3, 1023310149);
               } else {
                  var3 = 1755051719;
                  var3 = hn.ei(var3, -350396055);
               }
               continue;
            case 1164025903:
               if (var2.world == null) {
                  var3 = 1755051719 * -499586761 + -42636476 ^ 1367027491;
               } else {
                  var3 = -1212058447 * -531956771 / 15 + 1187980266;
               }
               continue;
            case 1164025904:
               if (!var1.isEmpty()) {
                  var3 = (1020983156) * (-704449921) / (16) / 16
                     ^ 1811592662
                     ^ 781083024;
               } else {
                  var3 = (1755051719) * -499586761 + -42636476 ^ 1367027491;
               }
               continue;
         }

         switch (var3) {
            case -1616255154:
               pZ.values();
               GuiDraw.withAlphaJava(-1, 0);
               return (boolean)uL.l(0, 1);
            case -1616255153:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean ak() {
      return this.p;
   }

   public boolean al() {
      return (boolean)((int)-1003778570L ^ true);
   }

   public void am() {
      int var4 = (
            Math.max(575688327 * -315015601, -1682625849) + -1433518685
               ^ -446420059
         )
         - 448613234;

      while (true) {
         switch (var4) {
            case -2006321062:
               long var1 = System.nanoTime();
               if (var1 - this.b >= (Long.parseUnsignedLong("71k75ngtjpuhl", 32) ^ 8129249924296044085L)) {
                  var4 = -1829290345;
                  var4 = hn.bd(var4, 1943736912);
                  switch (var4) {
                     case 691143762:
                     default:
                        this.b = var1;
                        String var3 = StackWalker.getInstance()
                           .walk(
                              var0 -> var0.skip(Long.parseUnsignedLong("5rpifqf41tp3u", 32) ^ 6766183261184910463L)
                                 .limit(Long.parseUnsignedLong("bbatu785liuml", 32) ^ -5355978175319278896L)
                                 .map(var0x -> var0x.getClassName() + "." + var0x.getMethodName() + ":" + var0x.getLineNumber())
                                 .collect(Collectors.joining(" <- "))
                           );
                        Logger var10000 = a;
                        String var10001 = "cancel generation={} goals={} {} caller={}";
                        Object[] var10002 = new Object[4];
                        var10002[0] = this.q;
                        var10002[1] = this.ab;
                        var10002[2] = this.m.X(MinecraftClient.getInstance());
                        var10002[3] = var3;
                        var10000.info(var10001, var10002);
                        var4 = -44474560;
                        var4 = hn.be(var4, -1981631163);
                        continue;
                     case 691143763:
                        fl.d(
                           Float.intBitsToFloat(-1050673152),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1084227584),
                           Float.intBitsToFloat(1065353216)
                        );
                        return;
                  }
               } else {
                  var4 = -44474560;
                  var4 = hn.bc(var4, -553084072);
                  break;
               }
            case -2006321061:
               bR.d(2, Double.longBitsToDouble(Long.parseUnsignedLong("c583e2ie20f8l", 32) ^ -193533749179171563L));
               hu.f();
               var4 = Math.max(
                     (-786141264) * (1625067385) * (166510481) - -1725033058,
                     1828330258
                  )
                  + (-955816685);
               break;
            case -2006321060:
               this.q = this.q + (Long.parseUnsignedLong("13qs5g716nbjc", 32) ^ 1291272510530891373L);
               this.t = List.of();
               this.u = null;
               this.p = (boolean)(0);
               this.V();
               this.m.q(MinecraftClient.getInstance());
               this.H = List.of();
               this.ab = List.of();
               return;
            case -2006321059:
            default:
               this.W = -1;
               if (!this.p) {
                  var4 = 194277414
                        / 7
                        * (1082200777)
                        * 643214407
                        / 3
                     ^ 2082700188;
               } else {
                  var4 = -647243299 * 689500479 / 4 - (1852633663);
               }
               break;
            case -2006321058:
               if (this.m.b()) {
                  var4 = (-647243299) * (689500479) / (4)
                     - (1852633663);
               } else {
                  var4 = (
                           Math.max(-44474560 ^ -674881021, 1138417129)
                              ^ -997167069
                        )
                        * (-2132608189)
                     ^ -2060619390;
               }
         }
      }
   }

   public boolean an(boolean var1) {
      int var2 = -460501766;
      var2 = hn.fI(var2, -1071618304);

      while (true) {
         int var10000;
         switch (var2) {
            case 1916484210:
            default:
               if (!this.m.B()) {
                  var2 = Math.max(Math.max(-284113241, -1244564405), 2068972545)
                        / (5)
                     - (-1502689703);
               } else {
                  var2 = -194756327;
                  var2 = hn.fH(var2, -652310299);
               }
               continue;
            case 1916484211:
               var10000 = 1;
               var2 = Math.max(-2033347080 + 1363590474, -486452405)
                     / (10)
                  ^ -1021991776;
               break;
            case 1916484212:
               if (this.n.y()) {
                  var2 = (-194756327) - (-523892843) + (1587347695);
               } else {
                  var2 = ((-1241709454) + (-32740435) - (-684892270) ^ -1115014049)
                     - (-283446691);
               }
               continue;
            case 1916484213:
               var10000 = 0;
               var2 = Math.max(-2033347080 + (1363590474), -486452405)
                     / 10
                  ^ -1021991776;
               break;
            case 1916484214:
               throw null;
         }

         while (true) {
            switch (var2) {
               case 1040981799:
                  nQ.f(
                     Double.longBitsToDouble(Long.parseUnsignedLong("7d00ie4arm369", 32) ^ 5291749839065517257L),
                     0,
                     -7,
                     Double.longBitsToDouble(Long.parseUnsignedLong("71h03nu903qt8", 32) ^ -3520684887373648984L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("eavd6t45nbki2", 32) ^ -6546924438439996862L)
                  );
                  var2 = -801266127;
                  var2 = hn.fG(var2, -784741985);
                  break;
               case 1040981800:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public void ao() {
   }

   public String ap() {
      int var2 = (-104225146 ^ 1764901838 ^ 1426147193) - -62371780
         ^ -1034264608;

      while (true) {
         sv var10000;
         switch (var2) {
            case 199755283:
               var10000 = this.m.h();
               var2 = 743345986;
               var2 = hn.h(var2, 506166458);
               break;
            case 199755284:
               do.g(100);
               oY.g(2, 1);
               return "";
            case 199755285:
            default:
               if (this.m.b()) {
                  var2 = Math.max(1893066347, 1144820137) ^ 1543090122 ^ 549736370;
               } else {
                  var2 = 1156934296 - 466977793 + -432670833 + -57530384;
               }
               continue;
            case 199755286:
               var10000 = null;
               var2 = 743345986;
               var2 = hn.i(var2, -1507511116);
         }

         sv var1;
         StringBuilder var9;
         switch (var2) {
            case -410687585:
               uK.c(1);
            case -410687584:
            default:
               var1 = var10000;
               var9 = new StringBuilder().append("move=");
               if (var1 == null) {
                  var2 = (((-184893931) - -181195408) / 14 ^ -867146514)
                     - 1132998509;
               } else {
                  var2 = (2084838737 / (9) - 1083784006) * 1008990869
                     - (1184917803);
               }
         }

         Constable var10001;
         label34:
         while (true) {
            switch (var2) {
               case -266113677:
                  var10001 = var1.c();
                  var2 = 2052056041 - (200445607);
                  break label34;
               case -266113676:
                  OptimizationBridge.freezeAnimations();
                  var2 = 1396822142;
                  var2 = hn.g(var2, 1219621158);
                  break;
               case -266113675:
               default:
                  var10001 = "idle";
                  var2 = 2052056041 - (200445607);
                  break label34;
            }
         }

         switch (var2) {
            case 1851610434:
            default:
               return var9.append(var10001).append(" exclusive=").append(this.aq()).toString();
            case 1851610435:
               InvUtils.shiftClick();
               return "value";
         }
      }
   }

   public boolean aq() {
      int var3 = -1223208044 * (-486459653) + -1446283919 + 90210127;

      while (true) {
         switch (var3) {
            case -1371529509:
               pq.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8f1u8qsva398e", 32) ^ 4068941615146837262L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9r4saf470ij06", 32) ^ 2477976472515070982L)
               );
               gi.noop();
               var3 = (
                     Math.max((-1663185403) + 1452164487, -1907353325) ^ 1010633280
                  )
                  + (-1151738127);
               break;
            case -1371529508:
            default:
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (var1 != null) {
                  var3 = -951726530 - -663033537 - 1211912952;
               } else {
                  var3 = -534181112;
                  var3 = hn.eB(var3, -102974534);
               }

               while (true) {
                  switch (var3) {
                     case -1500605946:
                        if (!var1.player.isOnGround()) {
                           var3 = (-1355527797) - -1128120558 + (1186508065) - -1835260533;
                        } else {
                           var3 = 518850149;
                           var3 = hn.eF(var3, -2031415815);
                        }
                        break;
                     case -1500605945:
                     default:
                        if (var1.player == null) {
                           var3 = (
                                 (-534181112 + (742021396)) / 4
                                    ^ 1691953488
                              )
                              + (-1673236658)
                              + (-1568132501);
                        } else {
                           var3 = 1677476855;
                           var3 = hn.eC(var3, -880065054);
                        }
                        break;
                     case -1500605944:
                        return (boolean)((int)568229654L ^ true);
                     case -1500605943:
                        return (boolean)((int)889204777L ^ true);
                     case -1500605942:
                        fg.x(14);
                        pK.f(1, Float.intBitsToFloat(-1054867456));
                        var3 = ((-1963112267) - (-1006758676)) * (-1009322591)
                           - (214107557);
                        break;
                     case -1500605941:
                        if (!var1.player.isTouchingWater()) {
                           var3 = -1540921948;
                           var3 = hn.eI(var3, -1123961383);
                        } else {
                           var3 = 518850149;
                           var3 = hn.eH(var3, 1201650974);
                        }
                        break;
                     case -1500605940:
                        sv var2 = this.m.h();
                        if (var2 != null) {
                           var3 = ((1035217136) - -515879719) / 5
                              + 309009718;
                        } else {
                           var3 = -927528601;
                           var3 = hn.eK(var3, -417636677);
                        }

                        int var10000;
                        label73:
                        while (true) {
                           switch (var3) {
                              case 619229088:
                                 qY.R();
                                 var3 = -2133113862;
                                 var3 = hn.eA(var3, -639569156);
                                 break;
                              case 619229089:
                              default:
                                 if (var2.c() != com.nnpg.aliceclient.access.b.b.d) {
                                    var3 = -191733179;
                                    var3 = hn.eL(var3, -2044320326);
                                 } else {
                                    var3 = 1959929262 / (14)
                                          + (1325444809)
                                          - (1724291545)
                                       ^ -730164335;
                                 }
                                 break;
                              case 619229090:
                                 var10000 = 1;
                                 var3 = Math.max(
                                       (653316269)
                                          - (-1958644983)
                                          - 898765839
                                          + 488574825,
                                       1485899871
                                    )
                                    ^ -1208596918;
                                 break label73;
                              case 619229091:
                                 if (var2.c() == com.nnpg.aliceclient.access.b.b.b) {
                                    var3 = 1959929262;
                                    var3 = hn.eM(var3, 1267179877);
                                 } else {
                                    var3 = (-927528601) / 13 + -774610251
                                       ^ -377807472;
                                 }
                                 break;
                              case 619229092:
                                 var10000 = 0;
                                 var3 = 653316269;
                                 var3 = hn.eN(var3, -2041015596);
                                 break label73;
                           }
                        }

                        switch (var3) {
                           case -278442476:
                              tr.c();
                              return (boolean)(0);
                           case -278442475:
                           default:
                              return (boolean)var10000;
                        }
                     case -1500605939:
                        if (this.n.s()) {
                           var3 = -880666531;
                           var3 = hn.eE(var3, -566671218);
                        } else {
                           var3 = -1185260978;
                           var3 = hn.eD(var3, -1571630671);
                        }
                        break;
                     case -1500605938:
                        return (boolean)((int)-1867570379L ^ true);
                     case -1500605937:
                        if (!this.m.b()) {
                           var3 = (
                                 Math.max(
                                       620955842 ^ 1694618940 ^ 81174347,
                                       -1874406431
                                    )
                                    ^ 673524321
                              )
                              + 966601015;
                        } else {
                           var3 = -1540921948;
                           var3 = hn.eG(var3, 249143426);
                        }
                        break;
                     case -1500605936:
                        return (boolean)((int)-757902424L ^ true);
                     case -1500605935:
                        if (!this.m.b()) {
                           var3 = ((-2135016342) - (-801963234) ^ 1766326138)
                              - 859714606;
                        } else {
                           var3 = 786983142;
                           var3 = hn.eJ(var3, -2070755282);
                        }
                  }
               }
         }
      }
   }

   public boolean ar() {
      int var1 = (Math.max(748774470, -1659810400) ^ 1663875067) + -1640980916;

      while (true) {
         int var10000;
         switch (var1) {
            case -306286074:
               var10000 = 1;
               var1 = -357574556;
               var1 = hn.cI(var1, 971715004);
               break;
            case -306286073:
               throw null;
            case -306286072:
               var10000 = 0;
               var1 = -357574556;
               var1 = hn.cJ(var1, 534667817);
               break;
            case -306286071:
            default:
               if (!this.aq()) {
                  var1 = (-271394620)
                     + (-802260126)
                     + (1039931269)
                     + (1347097332)
                     + -1619659929;
               } else {
                  var1 = -1128208567 - (201091920) + (-980271661)
                     ^ -1679242300;
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 1911202689:
                  kz.o(
                     Double.longBitsToDouble(Long.parseUnsignedLong("4g4pg3omru5ie", 32) ^ -584570620453382578L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("49iqa07lin1uq", 32) ^ 8879772462391986138L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("4mpro3kvtk9cv", 32) ^ -822056339951180385L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("cso8n397hhkhq", 32) ^ 8178843800045146682L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("1ddv1atkta5dm", 32) ^ 2974593844455478710L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("euikogb7c25r5", 32) ^ 5817129556284348261L)
                  );
                  var1 = (-599729285) / (3) / (6)
                     + (343580088)
                     - (1725130671)
                     - 1089633437;
                  break;
               case 1911202690:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public float as(float var1) {
      return this.n.x(this.m.C(var1));
   }

   public boolean at() {
      int var1 = 1152133598;
      var1 = hn.cV(var1, 857840477);

      while (true) {
         switch (var1) {
            case 252311542:
               ua.g(Double.longBitsToDouble(Long.parseUnsignedLong("2rfsq6a7uti2l", 32) ^ 3296522994212325461L));
               hD.e(
                  (boolean)((int)1029671828L ^ true), (boolean)((int)-950752115L ^ true), (boolean)((int)868020896L ^ true), (boolean)((int)293862349L ^ true)
               );
            case 252311545:
            default:
               if (this.m.b()) {
                  var1 = (Math.max(1970861294, -1864977934) - 78542705)
                        * -957619829
                        * (-877379007)
                     ^ 1169588840;
               } else {
                  var1 = Math.max(1439678970, 941822073) * 1451943391 + -372810446;
               }
               break;
            case 252311543:
               if (this.aq()) {
                  var1 = Math.max(1439678970, 941822073) * (1451943391)
                     + (-372810446);
               } else {
                  var1 = -483201448;
                  var1 = hn.cU(var1, -2123990211);
               }
               break;
            case 252311544:
               return (boolean)(0);
            case 252311546:
               return this.m.i();
         }
      }
   }

   public boolean au() {
      return this.m.k();
   }

   public boolean av() {
      return this.m.l();
   }

   public void aw() {
      this.m.j();
   }

   public void ax(BooleanSupplier var1) {
      this.m.m(var1);
   }

   public boolean ay() {
      int var3 = -421058644;
      var3 = hn.hn(var3, 605639953);

      while (true) {
         switch (var3) {
            case 1968061636:
            default:
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (var1 != null) {
                  var3 = Math.max(
                        (-570148923) * (67863009) + (-1271172756), -2056782551
                     )
                     ^ -659146567;
               } else {
                  var3 = (-1506171455) / (7) / 4
                     + (972563798)
                     - 2139870923;
               }

               while (true) {
                  switch (var3) {
                     case -1221098970:
                        if (!var1.player.isTouchingWater()) {
                           var3 = 834271564 * 737560501 ^ -1197550441;
                        } else {
                           var3 = -1506171455;
                           var3 = hn.hg(var3, 1243947589);
                        }
                        break;
                     case -1221098969:
                        cw.f(
                           10,
                           1,
                           1000,
                           -2,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("85h5p2pugick", 32) ^ 4914031687356664212L),
                           2
                        );
                        jV.t(
                           Double.longBitsToDouble(Long.parseUnsignedLong("27n9mtfo4v4ct", 32) ^ 2030339393990922653L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ba680iss1gi0p", 32) ^ -790099610145634279L),
                           -1.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("1ltlkqss13pop", 32) ^ -6555353371139512551L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ci969819e7t2f", 32) ^ -8564499313246079921L),
                           1.0,
                           0,
                           -1,
                           -1
                        );
                        return (boolean)((int)1241791410L ^ true);
                     case -1221098968:
                     default:
                        if (var1.player != null) {
                           var3 = (1767101756 / 14 + (835280915))
                                    / (9)
                                 + (312882561)
                              ^ -1372332443;
                        } else {
                           var3 = (-1506171455) / 7 / (4)
                              + (972563798)
                              - (2139870923);
                        }
                        break;
                     case -1221098967:
                        sv var2 = this.m.h();
                        if (var2 != null) {
                           var3 = (1702220626) - (1688494473) - -322798479;
                        } else {
                           var3 = (Math.max(-1716385977, 1698962933) ^ 322706775)
                                 * -1977995271
                                 / (8)
                              - (-522562023);
                        }

                        while (true) {
                           int var10000;
                           switch (var3) {
                              case 336524632:
                              default:
                                 if (var2.c() == com.nnpg.aliceclient.access.b.b.a) {
                                    var3 = Math.max(
                                          Math.max(-487272841 * (2078266625), 2107913497),
                                          1273858920
                                       )
                                       - (1771388864);
                                 } else {
                                    var3 = -1716385977;
                                    var3 = hn.hl(var3, 685402707);
                                 }
                                 continue;
                              case 336524633:
                                 var10000 = 1;
                                 var3 = Math.max(-1356815234, 494720399) / 5
                                       + 1367361347
                                       - -1092868360
                                    ^ -343593802;
                                 break;
                              case 336524634:
                                 var10000 = 0;
                                 var3 = -1356815234;
                                 var3 = hn.hm(var3, -320710708);
                                 break;
                              case 336524635:
                                 throw null;
                           }

                           switch (var3) {
                              case 1930217515:
                                 throw null;
                              case 1930217516:
                              default:
                                 return (boolean)var10000;
                           }
                        }
                     case -1221098966:
                        if (this.m.b()) {
                           var3 = -101457116;
                           var3 = hn.hj(var3, 92932900);
                        } else {
                           var3 = -1506171455;
                           var3 = hn.hi(var3, -1166980308);
                        }
                        break;
                     case -1221098965:
                        if (!this.n.s()) {
                           var3 = ((1724196734) - (-2039106222))
                                 * (1275352085)
                                 / (11)
                              - (1344132696);
                        } else {
                           var3 = -1506171455;
                           var3 = hn.hh(var3, 1697439820);
                        }
                        break;
                     case -1221098964:
                        if (this.aq()) {
                           var3 = -1506171455;
                           var3 = hn.hk(var3, 701688447);
                        } else {
                           var3 = (Math.max(-737768875, -951140678) ^ 1021289765)
                              + (-832679239);
                        }
                        break;
                     case -1221098963:
                        if (var1.player.isOnGround()) {
                           var3 = 830021646;
                           var3 = hn.hf(var3, 317570906);
                        } else {
                           var3 = -1506171455 / (7) / (4)
                              + 972563798
                              - (2139870923);
                        }
                        break;
                     case -1221098962:
                        return (boolean)((int)-783606646L ^ true);
                  }
               }
            case 1968061637:
               oY.l((boolean)(0), Double.longBitsToDouble(Long.parseUnsignedLong("8pn20vaom0dha", 32) ^ 3687393640371467818L));
               ai.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1lso96imrfood", 32) ^ 6533044331311784717L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fp8fu8juh1hk2", 32) ^ 4850937845911701122L),
                  16,
                  0,
                  11,
                  127,
                  0,
                  1
               );
               var3 = 762428386 / 9 / (5) + -1179648716;
         }
      }
   }

   public void az() {
      this.m.n();
   }

   public jP aA() {
      int var5 = -1369827516;
      var5 = hn.fF(var5, -1699643624);
      switch (var5) {
         case -821901270:
            ct.a();
            uJ.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("2ih7lm9dsr946", 32) ^ 7585457818791945350L),
               Double.longBitsToDouble(Long.parseUnsignedLong("258dpn0vbr9rs", 32) ^ 7099284588597192572L),
               Float.intBitsToFloat(-1090519040),
               Double.longBitsToDouble(Long.parseUnsignedLong("evtuef01t2f67", 32) ^ 3448014004584266951L)
            );
         case -821901269:
         default:
            List var1 = this.m.f();
            if (this.m.b()) {
               var5 = (-1425894162) + (-433118099) + (574091598) ^ 898797255;
            } else {
               var5 = 12488959;
               var5 = hn.fD(var5, 1716976500);
            }

            while (true) {
               switch (var5) {
                  case -2030361490:
                  default:
                     if (var1.isEmpty()) {
                        var5 = (12488959 - (1011084744)) * (-1126804977)
                           ^ 428477014;
                     } else {
                        var5 = 753055211;
                        var5 = hn.fE(var5, 434628072);
                     }
                     break;
                  case -2030361489:
                     return new jP(this.p, this.p, null);
                  case -2030361488:
                     gt.i(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(-1082130432));
                     sk.u(
                        (boolean)(0),
                        (boolean)(0),
                        Float.intBitsToFloat(-1082130432),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dta7d3bsv269a", 32) ^ -2402409701083899606L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6kueq4m6bhvs1", 32) ^ 3060717276584542081L)
                     );
                     return null;
                  case -2030361487:
                     int var2 = this.m.c();
                     BlockPos var3 = ((sv)var1.get(Math.min(var2, var1.size() - 1))).a();
                     BlockPos var4 = ((sv)var1.getLast()).return new jP((boolean)((int)-725291805L ^ true), this.p, new ud(var1, var2, var1.size(), var1.size() - var2, var3, var4, var4));
               }
            }
      }
   }

   public boolean aB(BlockPos var1) {
      int var6 = -1541212547;
      var6 = hn.az(var6, -2142664124);

      while (true) {
         switch (var6) {
            case 233752886:
            default:
               if (var1 != null) {
                  var6 = Math.max(1381388972 * (109188415), 1013360357)
                        / (5)
                     ^ 531160691;
               } else {
                  var6 = 1509643540;
                  var6 = hn.ar(var6, 993959967);
               }
               break;
            case 233752887:
               if (!this.m.b()) {
                  var6 = Math.max(
                        (1509643540) + (-972808458) ^ -300108134, -1448399299
                     )
                     ^ 1013750026
                     ^ -1067347294;
               } else {
                  var6 = -2086588578;
                  var6 = hn.as(var6, 937698496);
               }
               break;
            case 233752888:
               return (boolean)((int)-1596950087L ^ true);
            case 233752889:
               throw null;
            case 233752890:
               List var2 = this.m.f();
               int var3 = this.m.c();
               int var4 = Math.max(0, var3);
               var6 = Math.max(
                        Math.max(280962668 ^ -2143547064, -1814944479),
                        1422667504
                     )
                     * (-786508571)
                  ^ -533663655;

               label58:
               while (true) {
                  BlockPos var5;
                  switch (var6) {
                     case -2120987415:
                     default:
                        if (var4 < Math.min(var2.size(), var3 + 3)) {
                           var6 = -1460435222;
                           var6 = hn.au(var6, 492301039);
                        } else {
                           var6 = 914837534;
                           var6 = hn.at(var6, 873513904);
                        }
                        continue;
                     case -2120987414:
                        return (boolean)(0);
                     case -2120987412:
                        ow.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("9g0qr29lka2m5", 32) ^ -6344627315367671099L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fq5vf3t7d3ani", 32) ^ -4821121958331438350L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f1hqu3e5rf3il", 32) ^ -3515237511738192299L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5ec3fr88staj", 32) ^ 4808018657882830163L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1vfkgol7tla16", 32) ^ 2332460834147182630L),
                           (boolean)(0)
                        );
                        cv.a();
                     case -2120987413:
                        var5 = ((sv)var2.get(var4)).if (var5.getX() == var1.getX()) {
                           var6 = (Math.max(-719150333, -492357662) + -1535449304)
                                 * (-1974823645)
                              + 1635659366;
                        } else {
                           var6 = Math.max((2064649543) + -1685566352, 369017292)
                              ^ 42297202;
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case 337460929:
                           if (var5.getY() != var1.getY()) {
                              var6 = 1684122206;
                              var6 = hn.ax(var6, -715789226);
                           } else {
                              var6 = -1633613691;
                              var6 = hn.aw(var6, 430292828);
                           }
                           break;
                        case 337460930:
                           if (var5.getY() + 1 == var1.getY()) {
                              var6 = -1633613691 / 6 ^ -69681238;
                           } else {
                              var6 = Math.max((2064649543) + (-1685566352), 369017292)
                                 ^ 42297202;
                           }
                           break;
                        case 337460931:
                           oU.d(Double.longBitsToDouble(Long.parseUnsignedLong("4ldhj70tm6f76", 32) ^ 5383546721175551206L));
                           hP.i(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1053818880));
                           return com.nnpg.aliceclient.access.b.x.l(
                              2,
                              (boolean)((int)-1457906576L ^ true),
                              5,
                              Double.longBitsToDouble(Long.parseUnsignedLong("fmg7ah9itfc39", 32) ^ 4949713870615195753L)
                           );
                        case 337460932:
                        default:
                           if (var5.getZ() == var1.getZ()) {
                              var6 = 1153161411;
                              var6 = hn.av(var6, 1023938347);
                           } else {
                              var6 = Math.max((2064649543) + -1685566352, 369017292)
                                 ^ 42297202;
                           }
                           break;
                        case 337460933:
                           var4++;
                           var6 = 280962668;
                           var6 = hn.ay(var6, 1943976536);
                           continue label58;
                        case 337460934:
                           return (boolean)(1);
                     }
                  }
               }
         }
      }
   }

   public BlockPos aC() {
      int var1 = -1206717444
            * 615891465
            * (-844423171)
            * (-617482317)
         - (-2137349899);

      BlockPos var10000;
      label25:
      while (true) {
         switch (var1) {
            case -2041859441:
            default:
               if (this.m.b()) {
                  var1 = -937001475;
                  var1 = hn.eQ(var1, -681377868);
               } else {
                  var1 = -425140666 + (-388900313) - (1227818460);
               }
               break;
            case -2041859440:
               com.nnpg.aliceclient.access.b.R.ae(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fsgacmksk4kab", 32) ^ 4729145424949170507L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("90oi0150q79p8", 32) ^ -3439553806904088792L)
               );
               vK.i(
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("7hj7gdko7ggv2", 32) ^ -5132713323540233246L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("13kv81dscdo6o", 32) ^ -3316364514613075752L)
               );
            case -2041859442:
               if (!this.m.f().isEmpty()) {
                  var1 = (Math.max(413342077 ^ 216525939, 1560072615) ^ -1944084546)
                        / 10
                     + -1962818468;
               } else {
                  var1 = (-425140666) + -388900313 - (1227818460);
               }
               break;
            case -2041859439:
               var10000 = null;
               var1 = Math.max(
                     Math.max(
                        Math.max(-754424326, -629321746) ^ -589647962,
                        1760955701
                     ),
                     1943840236
                  )
                  + (434233127);
               break label25;
            case -2041859438:
               var10000 = this.m.f().getLast().var1 = -754424326;
               var1 = hn.eR(var1, 471055186);
               break label25;
         }
      }

      switch (var1) {
         case -1916893933:
         default:
            return var10000;
         case -1916893932:
            uw.o(
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1056964608),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1092616192),
               2,
               (boolean)(0)
            );
            com.nnpg.aliceclient.access.b.t.a();
            return null;
      }
   }

   public dd aD() {
      int var6 = -954981541;
      var6 = hn.aq(var6, 1236034695);

      while (true) {
         switch (var6) {
            case 569613505:
            default:
               List var1 = this.m.f();
               if (this.m.b()) {
                  var6 = Math.max(Math.max(-836577611, 1600785118), 1382562598)
                     ^ 1376395019;
               } else {
                  var6 = Math.max(820151436, 1906416491)
                        / 11
                        / 9
                     - (-205144122);
               }

               while (true) {
                  switch (var6) {
                     case 224400852:
                        fH.n(
                           0,
                           0,
                           1,
                           100,
                           9
                        );
                     case 224400854:
                        return null;
                     case 224400853:
                     default:
                        if (var1.isEmpty()) {
                           var6 = 820151436;
                           var6 = hn.ao(var6, 2132095980);
                        } else {
                           var6 = (
                                    (-1889473360 - (801566933) ^ 404375023)
                                       + (1319949314)
                                 )
                                 * (-366201343)
                              + (-1156571231);
                        }
                        break;
                     case 224400855:
                        double var2 = Double.longBitsToDouble(Long.parseUnsignedLong("8qkhob5jifjvr", 32) ^ -8263480409637531653L);
                        Iterator var4 = var1.iterator();
                        var6 = -1998317620;
                        var6 = hn.ap(var6, -824173398);

                        while (true) {
                           switch (var6) {
                              case -1601496043:
                                 return new dd(var2, ((sv)var1.getLast()).b());
                              case -1601496042:
                                 sv var5 = (sv)var4.next();
                                 var2 += Math.sqrt(var5.a().getSquaredDistance(var5.b()));
                                 var6 = (-1998317620 ^ -1807447587 ^ 146231550)
                                       / (13)
                                       * (1496545467)
                                    ^ -587657308;
                                 break;
                              case -1601496041:
                                 ct.l(
                                    14821,
                                    -1,
                                    255,
                                    1,
                                    0,
                                    127,
                                    31,
                                    11,
                                    -3,
                                    10
                                 );
                                 return null;
                              case -1601496040:
                              default:
                                 if (var4.hasNext()) {
                                    var6 = (-889676087 + (1649150499))
                                          * 825233423
                                       ^ 1767881154;
                                 } else {
                                    var6 = Math.max(2061423096, -1259657161) / (6)
                                       + (-1945066559);
                                 }
                           }
                        }
                  }
               }
            case 569613506:
               cw.c(
                  1,
                  1,
                  -1,
                  2,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("chlmnq2g2e5sf", 32) ^ 645940887614330767L),
                  2
               );
               vS.t(
                  (boolean)((int)-1510165479L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("37anfg6ikedjs", 32) ^ 8326856101157353084L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("49ivmtoic2dp5", 32) ^ 4957327317530654501L)
               );
               var6 = -2114345244;
               var6 = hn.an(var6, -1661454624);
         }
      }
   }

   public double aE() {
      int var14 = 1558077926;
      var14 = hn.cH(var14, 1277489912);
      MinecraftClient var1;

      var14 = switch (var14) {
         default -> {
            var1 = MinecraftClient.getInstance();
            if (this.m.b()) {
               var14 = 136360429;
               yield hn.cz(var14, 2051400107);
            } else {
               yield Math.max(
                     Math.max((739993729) / 7, 1056925232),
                     84175008
                  )
                  - (-561799545);
            }
         }
         case -1333824856 -> throw null;
      };

      label63:
      while (true) {
         switch (var14) {
            case 1618724775:
            default:
               if (var1 != null) {
                  var14 = -654929052 * (-1282479467)
                        - -1507045075
                     ^ -772593745;
               } else {
                  var14 = 739993729;
                  var14 = hn.cA(var14, -245752541);
               }
               break;
            case 1618724776:
               if (var1.player == null) {
                  var14 = 739993729;
                  var14 = hn.cB(var14, -1717171814);
               } else {
                  var14 = Math.max(
                        (91827108) - (-689593857) + -1009637643 - 788786966,
                        1469296475
                     )
                     ^ 937978096;
               }
               break;
            case 1618724777:
               return Double.longBitsToDouble(Long.parseUnsignedLong("4fcsupf02k7o", 32) ^ 9065074206919708920L);
            case 1618724778:
               BetterChatBridge.chatInputLimit(1000);
            case 1618724779:
               break label63;
         }
      }

      List var2 = this.m.f();
      int var3 = this.m.c();
      if (var3 >= var2.size()) {
         var14 = -1793041375;
         var14 = hn.cD(var14, -297231487);
      } else {
         var14 = 2102634214;
         var14 = hn.cC(var14, 388359507);
      }

      switch (var14) {
         case -2059505640:
            BlockPos var4 = ((sv)var2.get(var3)).double var5 = var4.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("o3rkbc44og9n", 32) ^ 3742337749698232631L) - var1.player.getX();
            double var7 = var4.getY() - var1.player.getY();
            double var9 = var4.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("mvf024f1kgac", 32) ^ 3791432825439928652L) - var1.player.getZ();
            double var11 = Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9);
            int var13 = var3 + 1;
            var14 = -345971656;
            var14 = hn.cE(var14, 372888555);

            while (true) {
               switch (var14) {
                  case 1919465851:
                     return var11;
                  case 1919465852:
                     throw null;
                  case 1919465853:
                  default:
                     if (var13 < var2.size()) {
                        var14 = 1610715006;
                        var14 = hn.cG(var14, -349018871);
                     } else {
                        var14 = -104634154;
                        var14 = hn.cF(var14, 414544405);
                     }
                     continue;
                  case 1919465854:
               }

               var11 += Math.sqrt(((sv)var2.get(var13)).a().getSquaredDistance(((sv)var2.get(var13)).b()));
               var13++;
               var14 = ((-345971656) + 2134642665 ^ -30515300) + (-575271488);
            }
         case -2059505639:
            throw null;
         case -2059505638:
         default:
            return Double.longBitsToDouble(Long.parseUnsignedLong("9r07cgvlppnjd", 32) ^ -7097412944218235283L);
      }
   }

   public boolean aF() {
      return (boolean)((int)-1621276451L ^ true);
   }

   public boolean aG(BlockPos var1, BlockPos var2, Item var3, BooleanSupplier var4, Predicate<BlockHitResult> var5, BooleanSupplier var6) {
      int var7 = -1110632359;
      var7 = hn.ez(var7, -1685282750);

      while (true) {
         switch (var7) {
            case 1436455808:
            default:
               if (!this.n.b(var1, var2, var3, var4, var5, var6)) {
                  var7 = (
                        ((-316547218) / (10) + -414678936) / (12)
                           ^ 981407443
                     )
                     + -1914228807;
               } else {
                  var7 = 1053935762 / (2) - 1097832747 ^ -2006460257;
               }
               break;
            case 1436455809:
               this.am();
               return (boolean)((int)-641002968L ^ true);
            case 1436455810:
               return (boolean)((int)1045513407L ^ true);
            case 1436455811:
               return (boolean)(0);
         }
      }
   }

   public boolean aH(BlockPos var1, BlockPos var2, Item var3, BooleanSupplier var4, Predicate<BlockHitResult> var5, BooleanSupplier var6) {
      return this.n.b(var1, var2, var3, var4, var5, var6);
   }

   private boolean aI(MinecraftClient var1) {
      int var4 = Math.max(
            -156291998 + 575005555 + -1365416994 ^ 2134485461,
            100973595
         )
         - (-2007009984);
      sv var2;
      switch (var4) {
         case 2107983579:
         default:
            var2 = this.m.h();
            if (var2 != null) {
               var4 = -136349586;
               var4 = hn.aS(var4, -1762085713);
            } else {
               var4 = 444043591;
               var4 = hn.aR(var4, 1824766970);
            }
            break;
         case 2107983580:
            return (boolean)((int)758361209L ^ true);
      }

      while (true) {
         switch (var4) {
            case -1496411673:
               if (this.W == this.m.c()) {
                  var4 = -2090178231;
                  var4 = hn.aW(var4, 1490844265);
               } else {
                  var4 = -1976774836;
                  var4 = hn.aV(var4, -2040307554);
               }
               break;
            case -1496411672:
               eR var3 = this.T;
               if (var3 == null) {
                  var4 = (588498743) * 1084287349 - 2114761608;
               } else {
                  var4 = 477015765;
                  var4 = hn.aX(var4, -750519541);
               }

               while (true) {
                  switch (var4) {
                     case -860985450:
                        this.W = this.m.c();
                        if (!var3.startStep(var2.a(), var2.b())) {
                           var4 = -728740456;
                           var4 = hn.bb(var4, 352651165);
                        } else {
                           var4 = -1829296095;
                           var4 = hn.ba(var4, -1956355762);
                        }
                        break;
                     case -860985449:
                        this.m.x(var1);
                        if (var1.player != null) {
                           var4 = -328607494 - (2108315703) + 1575937749;
                        } else {
                           var4 = -1811766581;
                           var4 = hn.aY(var4, -1887823660);
                        }
                        break;
                     case -860985448:
                        if (!var1.player.isOnGround()) {
                           var4 = ((-1811766581) + (-1656871989) ^ 11878401)
                                 * -1655133869
                              ^ -336447896;
                        } else {
                           var4 = -103201259;
                           var4 = hn.aZ(var4, 370837421);
                        }
                        break;
                     case -860985447:
                        return (boolean)((int)758361209L ^ true);
                     case -860985446:
                        this.W = -1;
                        this.m.y(var1, "scaffold-refused");
                        var4 = (-1829296095) / 12 ^ 977766815;
                        break;
                     case -860985445:
                     default:
                        this.m.y(var1, "scaffold-refused");
                        return (boolean)(1);
                     case -860985444:
                        return (boolean)(1);
                     case -860985443:
                        return (boolean)(1);
                  }
               }
            case -1496411671:
            default:
               if (var2.c() != com.nnpg.aliceclient.access.b.b.g) {
                  var4 = Math.max(444043591 ^ -66862143 ^ 1001075161, -190424203)
                     - 1000291672
                     - (305695795);
               } else {
                  var4 = (-1904978284 + -1848664757) * (993690793) ^ 1525574617;
               }
               break;
            case -1496411670:
               this.W = -1;
               return (boolean)((int)1755815601L ^ true);
            case -1496411669:
               this.W = -1;
               this.m.y(var1, "scaffold-failed");
               return (boolean)((int)-341881140L ^ true);
            case -1496411668:
               return (boolean)(0);
            case -1496411667:
               throw null;
            case -1496411666:
               if (sc.a(var1, var2.b()) != null) {
                  var4 = -598789041;
                  var4 = hn.aU(var4, -1594813208);
               } else {
                  var4 = 348222133;
                  var4 = hn.aT(var4, 360913361);
               }
         }
      }
   }

   public boolean aJ(BlockPos var1, BlockPos var2, Item var3) {
      return this.n.c(var1, var2, var3);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public qD aK() {
      int var1 = 417493022;
      var1 = hn.ec(var1, 1054646017);

      while (true) {
         qD var10000;
         switch (var1) {
            case 1312909048:
               throw new MatchException(null, null);
            case 1312909049:
               var10000 = qD.a;
               var1 = 78886269;
               var1 = hn.dZ(var1, -1678235468);
               break;
            case 1312909050:
               var10000 = qD.d;
               var1 = 78886269 - -1982037167 ^ 450557395;
               break;
            case 1312909051:
               rp.c(
                  (boolean)((int)12132038L ^ true),
                  (boolean)(0),
                  (boolean)((int)-1283781387L ^ true),
                  0,
                  2,
                  (boolean)(0),
                  (boolean)(1)
               );
               return null;
            case 1312909052:
            default:
               switch (<unrepresentable>.a[this.n.r().ordinal()]) {
                  case 1:
                     var1 = -1977513114;
                     var1 = hn.dW(var1, 1924142179);
                     continue;
                  case 2:
                     var1 = -263830933 ^ 2072191609 ^ -981203220;
                     continue;
                  case 3:
                     var1 = 1976658966;
                     var1 = hn.dX(var1, -1332864135);
                     continue;
                  case 4:
                     var1 = (Math.max(1575225899, 1031018185) ^ 1978867408)
                           / (2)
                        ^ 1514859655;
                     continue;
                  case 5:
                     var1 = Math.max(2063159, 10188477) / (3)
                        + 274804599
                        - (-1034708295);
                     continue;
                  default:
                     var1 = 1762294879;
                     var1 = hn.dY(var1, 1233163603);
                     continue;
               }
            case 1312909053:
               var10000 = qD.e;
               var1 = 78886269;
               var1 = hn.eb(var1, 866887671);
               break;
            case 1312909054:
               var10000 = qD.b;
               var1 = 78886269 - -1982037167 ^ 450557395;
               break;
            case 1312909055:
               var10000 = qD.c;
               var1 = 78886269;
               var1 = hn.ea(var1, 1305058982);
         }

         switch (var1) {
            case 1611515904:
               eJ.a();
            case 1611515903:
            default:
               return var10000;
         }
      }
   }

   public String aL() {
      return this.n.t();
   }

   public boolean aM() {
      return this.n.s();
   }

   public BlockPos aN() {
      return this.n.u();
   }

   public void aO() {
      this.n.q();
   }

   public void aP() {
      this.n.v();
   }

   public void aQ(int var1, int var2, int var3, int var4) {
      this.n.z(var1, var2, var3, var4);
   }

   public void aR(int var1, int var2, List<ItemStack> var3) {
      this.n.A(var1, var2, var3);
   }

   public void aS(int var1, int var2, int var3, ItemStack var4) {
      this.n.B(var1, var2, var3, var4);
   }

   public boolean aT(Hand var1, BlockHitResult var2) {
      return this.n.C(var1, var2);
   }

   public void aU(MinecraftClient var1) {
      int var3 = Math.max(-433698043 / (10), 1133678941) - 2130623522;

      while (true) {
         switch (var3) {
            case -996944586:
               return;
            case -996944585:
               return;
            case -996944584:
               if (var1.player != null) {
                  var3 = 1750363150;
                  var3 = hn.hZ(var3, -680440558);
               } else {
                  var3 = 1294467284;
                  var3 = hn.hY(var3, 1679631291);
               }
               break;
            case -996944583:
               sv var2 = this.m.h();
               if (var2 == null) {
                  var3 = 1635037788;
                  var3 = hn.ib(var3, -536327321);
               } else {
                  var3 = (-321445487) / (14) - 1279407426 + (-1954072325);
               }

               switch (var3) {
                  case 1038527153:
                  default:
                     return;
                  case 1038527155:
                     nq.e(
                        -1,
                        -1,
                        2,
                        1,
                        1000,
                        0
                     );
                  case 1038527154:
                     this.K.put(tC.a(var2), var1.player.age + (200));
                     Logger var10000 = a;
                     String var10001 = "server-setback generation={} edge={} rejected for {} ticks";
                     Object[] var10002 = new Object[3];
                     var10002[0] = this.q;
                     var10002[1] = var2;
                     var10002[2] = 200;
                     var10000.info(var10001, var10002);
                     this.m.q(var1);
                     return;
               }
            case -996944582:
               if (!this.m.b()) {
                  var3 = 1294467284;
                  var3 = hn.ia(var3, 29699634);
               } else {
                  var3 = (-722491691 / 10 - 1008926435) * (382208421)
                     - (617631555);
               }
               break;
            case -996944581:
            default:
               if (var1 != null) {
                  var3 = -669251657 - 1649046313 - (-1321353386);
               } else {
                  var3 = 1294467284;
                  var3 = hn.hX(var3, 224518418);
               }
         }
      }
   }

   public void aV(MinecraftClient var1) {
      int var5 = -1683825944;
      var5 = hn.E(var5, 2046721618);

      label125:
      while (true) {
         sv var2;
         switch (var5) {
            case 502098073:
               if (!this.H.isEmpty()) {
                  var5 = 231248087 + -1806192779 + (1808389413) + (268653365);
               } else {
                  var5 = Math.max(
                        (-750160893 - (-1784203130)) / (11),
                        322386747
                     )
                     + (179711328);
               }
               continue;
            case 502098074:
               if (!this.aI(var1)) {
                  var5 = 611660157;
                  var5 = hn.s(var5, -4946989);
               } else {
                  var5 = 2009019565;
                  var5 = hn.r(var5, 918563297);
               }
               continue;
            case 502098075:
               if (this.n.s()) {
                  var5 = (138122427) + (-786605081) + 441005577 ^ -296792566;
               } else {
                  var5 = Math.max(Math.max(1320277204, 187481109), 598003590) * -96595503
                     - -2084869004;
               }
               continue;
            case 502098076:
            default:
               if (this.m.b()) {
                  var5 = 521300705;
                  var5 = hn.p(var5, -1299842705);
               } else {
                  var5 = -179978963;
                  var5 = hn.o(var5, -292642049);
               }
               continue;
            case 502098077:
               if (this.m.a() == cn.d) {
                  var5 = 1956281634;
                  var5 = hn.v(var5, -694416653);
               } else {
                  var5 = 865802347;
                  var5 = hn.u(var5, -419210519);
               }
               continue;
            case 502098078:
               this.B = 0;
               var5 = 855897324 * -20022935 + 346187729;
               continue;
            case 502098079:
               return;
            case 502098080:
               return;
            case 502098081:
               this.n.d(var1);
               var5 = Math.max(Math.max(1320277204, 187481109), 598003590)
                     * -96595503
                  - -2084869004;
               continue;
            case 502098082:
               var2 = this.m.A();
               if (var2 != null) {
                  var5 = 1548447011;
                  var5 = hn.w(var5, 1470711027);
               } else {
                  var5 = -1557617216 - (887508768);
               }
               break;
            case 502098083:
               this.m.r(var1);
               var5 = Math.max(2009019565, 1242982965) - -1323694446 - (-562955791)
                  ^ -169976689;
               continue;
            case 502098084:
               if (!this.n.s()) {
                  var5 = 1098536976;
                  var5 = hn.q(var5, -617905091);
               } else {
                  var5 = Math.max(2009019565, 1242982965) - (-1323694446) - -562955791
                     ^ -169976689;
               }
               continue;
            case 502098085:
               this.aY(var1);
               if (this.m.a() == cn.c) {
                  var5 = (519223159 - 2110815966) / 16
                     + 601572628;
               } else {
                  var5 = 855897324;
                  var5 = hn.t(var5, 761069644);
               }
               continue;
            case 502098086:
               this.H = List.of();
               var5 = Math.max(
                     (-750160893 - (-1784203130))
                        / 11,
                     322386747
                  )
                  + (179711328);
               continue;
         }

         label113:
         while (true) {
            int var3;
            switch (var5) {
               case 1849841310:
               default:
                  if (var1 != null) {
                     var5 = (
                           (1349883409) / (11) + (997274538)
                              ^ -365662080
                        )
                        + (-984837769);
                  } else {
                     var5 = 1741739005;
                     var5 = hn.x(var5, -1275092364);
                  }
                  continue;
               case 1849841311:
                  aq.e(0);
                  return;
               case 1849841312:
                  long var6 = System.nanoTime();
                  if (var6 - this.c >= (Long.parseUnsignedLong("a3194grkjs0pr", 32) ^ -6807995101104859333L)) {
                     var5 = 1420448307 - (-1340976628);
                  } else {
                     var5 = 1348312801;
                     var5 = hn.B(var5, 1307532862);
                  }

                  while (true) {
                     switch (var5) {
                        case -1533542363:
                           return;
                        case -1533542362:
                           var5 = 865802347;
                           var5 = hn.D(var5, 216582228);
                           continue label125;
                        case -1533542361:
                        default:
                           this.c = var6;
                           Logger var10000 = a;
                           String var10001 = "executor-failed generation={} goals={} {}";
                           Object[] var10002 = new Object[3];
                           var10002[0] = this.q;
                           var10002[1] = this.ab;
                           var10002[2] = this.m.X(var1);
                           var10000.info(var10001, var10002);
                           var5 = 1348312801;
                           var5 = hn.C(var5, 2087685010);
                     }
                  }
               case 1849841313:
                  var3 = pG.ae(this.m.e());
                  if (var2.c() == com.nnpg.aliceclient.access.b.b.d) {
                     var5 = -235229593;
                     var5 = hn.z(var5, -44217368);
                  } else {
                     var5 = (675380192 ^ -1582660026 ^ 2080436104) * (208719657)
                        + (-1995356694);
                  }
                  break;
               case 1849841314:
                  if (var1.player != null) {
                     var5 = Math.max((1715605933) - (2108981466), -774642226)
                           + (-1772500541)
                        ^ 279252023;
                  } else {
                     var5 = 1741739005;
                     var5 = hn.y(var5, -1468973642);
                  }
                  continue;
            }

            while (true) {
               switch (var5) {
                  case 462053705:
                  default:
                     var3 = Math.max(var3, 200);
                     var5 = (675380192 ^ -1582660026 ^ 2080436104)
                           * (208719657)
                        + -1995356694;
                     break;
                  case 462053706:
                     iO.l(Float.intBitsToFloat(1056964608));
                  case 462053704:
                     this.K.put(tC.a(var2), var1.player.age + var3);
                     this.ba(var1, var2);
                     this.aZ(var1);
                     var5 = 1741739005;
                     var5 = hn.A(var5, 830656282);
                     continue label113;
               }
            }
         }
      }
   }

   private boolean aW(MinecraftClient var1) {
      int var2 = Math.max(2008734, 1809316559) - 803262757;

      while (true) {
         switch (var2) {
            case 1006053794:
               return (boolean)((int)1388738694L ^ true);
            case 1006053796:
               if (this.P == var1.world) {
                  var2 = (323829244) + (1362421770) + -680197214;
               } else {
                  var2 = (-493723381)
                        / (13)
                        / (12)
                        * -455585373
                        * (-602062319)
                     - -405826250;
               }
               break;
            case 1006053797:
               if (var1.world == null) {
                  var2 = -1226175636;
                  var2 = hn.gf(var2, 1056391478);
               } else {
                  var2 = Math.max(
                        1421707713 - (1733983677) ^ -661729955,
                        100261907
                     )
                     + (101279819);
               }
               break;
            case 1006053798:
               cg.j(2);
            case 1006053795:
               this.N.h();
               this.P = var1.world;
               this.Q = var1.player;
               var2 = (-998007688 / (6) - 1026448566 ^ -773653263)
                     * (285141087)
                  - (1634814457);
               break;
            case 1006053799:
               return (boolean)(0);
            case 1006053800:
               if (this.Q != var1.player) {
                  var2 = -493723381;
                  var2 = hn.gh(var2, -225401054);
               } else {
                  var2 = -998007688;
                  var2 = hn.gg(var2, 515619821);
               }
               break;
            case 1006053801:
               if (var1.player != null) {
                  var2 = -1244252270;
                  var2 = hn.ge(var2, 2006076121);
               } else {
                  var2 = -1226175636;
                  var2 = hn.gd(var2, -533910596);
               }
               break;
            case 1006053802:
            default:
               if (var1 != null) {
                  var2 = ((-918753616) - (-1106925119) ^ 1348334231) - (527666383);
               } else {
                  var2 = -1226175636;
                  var2 = hn.gc(var2, 2090806996);
               }
         }
      }
   }

   private static boolean aX(MinecraftClient var0, BlockPos var1) {
      int var2 = 1486771223;
      var2 = hn.aQ(var2, 194162387);

      int var10000;
      label25:
      while (true) {
         switch (var2) {
            case -1983416397:
            default:
               if (var0.world.getFluidState(var1).isEmpty()) {
                  var2 = -550293835;
                  var2 = hn.aN(var2, 1198642517);
               } else {
                  var2 = 1370514475;
                  var2 = hn.aM(var2, -859785057);
               }
               break;
            case -1983416396:
               if (!var0.world.getFluidState(var1.up()).isEmpty()) {
                  var2 = Math.max(1370514475, 699388775) - -941036428;
               } else {
                  var2 = -1952604372;
                  var2 = hn.aO(var2, -2139348248);
               }
               break;
            case -1983416395:
               var10000 = 0;
               var2 = -330011681;
               var2 = hn.aP(var2, 207794608);
               break label25;
            case -1983416394:
               aG.f(Long.parseUnsignedLong("7n19nr7dvve06", 32) ^ 8900581647406053376L, Long.parseUnsignedLong("7dokhjderpjgr", 32) ^ -8566569537690717724L);
               var2 = -1851606090;
               var2 = hn.aL(var2, -2030460762);
               break;
            case -1983416393:
               var10000 = 1;
               var2 = Math.max(-330011681, 1032258399) + -1229161139 + -712072600
                  ^ -1532772426;
               break label25;
         }
      }

      switch (var2) {
         case 1836162209:
            throw null;
         case 1836162210:
         default:
            return (boolean)var10000;
      }
   }

   private void aY(MinecraftClient var1) {
      int var3 = 303689258;
      var3 = hn.gA(var3, -1216487097);

      while (true) {
         switch (var3) {
            case -262966921:
               uL.f(
                  -7,
                  -1,
                  0,
                  10,
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1048576000)
               );
               cR.f(1, 2, 0);
            case -262966922:
               boolean var2 = var1.player.isTouchingWater();
               if (!var2) {
                  var3 = (471645709) * (903298325) ^ -613522096;
               } else {
                  var3 = 1226791050;
                  var3 = hn.gp(var3, 131196837);
               }

               while (true) {
                  switch (var3) {
                     case -1360931523:
                        this.N.f();
                        var3 = Math.max(
                              ((1226791050) / 7 ^ -259346710)
                                 / 4,
                              326438911
                           )
                           ^ -1114318145;
                        break;
                     case -1360931522:
                        if (!this.n.s()) {
                           var3 = -742639859;
                           var3 = hn.gv(var3, 1300347559);
                        } else {
                           var3 = -1831712752;
                           var3 = hn.gu(var3, -377158218);
                        }
                        break;
                     case -1360931521:
                        this.m.z(var1, "water-exit-timeout");
                        var3 = 543327930;
                        var3 = hn.gz(var3, -690023320);
                        break;
                     case -1360931520:
                        if (this.m.b()) {
                           var3 = 496907718;
                           var3 = hn.gt(var3, 852604336);
                        } else {
                           var3 = -1831712752;
                           var3 = hn.gs(var3, -819740658);
                        }
                        break;
                     case -1360931519:
                     default:
                        if (var1.player.isOnGround()) {
                           var3 = -963718462;
                           var3 = hn.gr(var3, -1621731711);
                        } else {
                           var3 = 1226791050;
                           var3 = hn.gq(var3, -400661445);
                        }
                        break;
                     case -1360931518:
                        return;
                     case -1360931517:
                        if (this.N.c(this.m.f(), this.m.c(), var2, var1x -> aX(var1, var1x))) {
                           var3 = -957716763;
                           var3 = hn.gy(var3, -1764043245);
                        } else {
                           var3 = 543327930;
                           var3 = hn.gx(var3, 553331946);
                        }
                        break;
                     case -1360931516:
                        if (this.m.l()) {
                           var3 = -1831712752;
                           var3 = hn.gw(var3, 1388168843);
                        } else {
                           var3 = (-482779499 + -1405086963)
                                 / 11
                                 * (499671041)
                              ^ -298520414
                              ^ -1758151424;
                        }
                        break;
                     case -1360931515:
                        return;
                     case -1360931514:
                        sW.t(-8, 0);
                        BuildRepairBridge.clientHookInstalled();
                        return;
                  }
               }
            case -262966920:
            default:
               if (!this.aW(var1)) {
                  var3 = -1004922206;
                  var3 = hn.go(var3, -108165592);
               } else {
                  var3 = (1353509740 ^ -1224674162 ^ 1514394837) - (-845391423);
               }
               break;
            case -262966919:
               return;
         }
      }
   }

   private void aZ(MinecraftClient var1) {
      int var6 = 1152730529;
      var6 = hn.bt(var6, -259309488);

      while (true) {
         int var10000;
         switch (var6) {
            case -184605973:
               if (!var1.player.isTouchingWater()) {
                  var6 = (2123648967) * -769162963 + -596412837 ^ -889790023;
               } else {
                  var6 = -1823026969;
                  var6 = hn.bm(var6, 1841966900);
               }
               continue;
            case -184605972:
               var10000 = 1;
               var6 = ((1074983149) + 1757629653) / 4 + (108667188);
               break;
            case -184605971:
               return;
            case -184605970:
               ow.a();
               ey.k(10, 9, -4, -1);
               return;
            case -184605969:
               if ("water-exit-timeout".equals(this.m.e())) {
                  var6 = -1823026969;
                  var6 = hn.bo(var6, 1754445329);
               } else {
                  var6 = -2014830065;
                  var6 = hn.bn(var6, 258014784);
               }
               continue;
            case -184605968:
            default:
               if (!this.aW(var1)) {
                  var6 = -492418244;
                  var6 = hn.bl(var6, 1828616670);
               } else {
                  var6 = 1331496048;
                  var6 = hn.bk(var6, -1669714327);
               }
               continue;
            case -184605967:
               var10000 = 0;
               var6 = 1074983149;
               var6 = hn.bp(var6, -1496481164);
         }

         while (true) {
            switch (var6) {
               case -256921435:
               default:
                  int var2 = var10000;
                  vb var3 = this.N.d(this.m.f(), this.m.c(), (boolean)var2, var1x -> aX(var1, var1x), var1.player.age);
                  if (var3 == null) {
                     var6 = -987007276 / 2 + -1444543764;
                  } else {
                     var6 = 1850917255;
                     var6 = hn.bq(var6, 1059035121);
                  }

                  switch (var6) {
                     case -1938047402:
                     default:
                        return;
                     case -1938047401:
                        throw null;
                     case -1938047400:
                        BlockPos var4 = var3.a();
                        String var5 = var4.getX() + ", " + var4.getY() + ", " + var4.getZ();
                        Logger var22 = a;
                        String var10001 = "water-exit-failed shore={} failures={} abandoned={} reason={}";
                        Object[] var10002 = new Object[4];
                        var10002[0] = var5;
                        var10002[1] = var3.var10002[2] = var3.c();
                        var10002[3] = this.m.e();
                        var22.info(var10001, var10002);
                        if (var3.c()) {
                           var6 = -2095723021;
                           var6 = hn.br(var6, -2040646581);
                        } else {
                           var6 = 35700899
                              + (-691890655)
                              + (-1535760480);
                        }

                        switch (var6) {
                           case 2103017059:
                           default:
                              var10001 = "Nav: khong len duoc bo " + var5 + " sau " + var3.b() + " lan - doi sang bo khac";
                              var6 = 636785188;
                              var6 = hn.bs(var6, 1537228167);
                              break;
                           case 2103017060:
                              var10001 = "Nav: chua len duoc bo " + var5 + " (" + var3.b() + "/" + (2) + ") - thu lai";
                              var6 = ((636785188) / (11) + -520244075)
                                    * (-911303809)
                                 - 953029609;
                              break;
                           case 2103017061:
                              throw null;
                        }

                        switch (var6) {
                           case 719171816:
                           default:
                              this.l(var10001);
                              return;
                           case 719171817:
                              ThudamBridge.pose(0);
                              return;
                        }
                  }
               case -256921434:
                  py.p(-2, 2);
                  oY.f(
                     Double.longBitsToDouble(Long.parseUnsignedLong("6bbho7q5tldgd", 32) ^ 2735717139936359949L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("27558un3cn98j", 32) ^ 7175545879863731475L),
                     (boolean)((int)-2126120157L ^ true)
                  );
                  var6 = 121805838;
                  var6 = hn.bj(var6, 2141870176);
            }
         }
      }
   }

   private void ba(MinecraftClient var1, sv var2) {
      int var4 = (Math.max((-753665118) - (-174300743), 690888101) ^ -1330791760)
         - 1544366875;

      while (true) {
         switch (var4) {
            case 1031175159:
               this.z = 0;
               this.A = null;
               this.B = 0;
               return;
            case 1031175160:
               BlockPos var3 = var2.a();
               if (var3.equals(this.A)) {
                  var4 = Math.max(
                        Math.max((-1294320671) - -906782076 ^ 918984229, 1801112587),
                        453454982
                     )
                     - (-1811069393);
               } else {
                  var4 = -1940261763;
                  var4 = hn.hN(var4, -1086438812);
               }

               int var10001;
               switch (var4) {
                  case -682785318:
                     var10001 = 1;
                     var4 = -2025174078
                        + -679680658
                        + (1335597452)
                        - (370252715)
                        - (-1854677477);
                     break;
                  case -682785317:
                     throw null;
                  case -682785316:
                  default:
                     var10001 = this.z + 1;
                     var4 = -2025174078
                        + (-679680658)
                        + 1335597452
                        - (370252715)
                        - (-1854677477);
               }

               switch (var4) {
                  case 115167477:
                     throw null;
                  case 115167478:
                  default:
                     this.z = var10001;
                     this.A = var3.toImmutable();
                     if (this.z >= (3)) {
                        var4 = (Math.max((558990778) * (1156256955), 277624045) ^ 125794835)
                              * (959735947)
                           + (-361613706);
                     } else {
                        var4 = -1758877350;
                        var4 = hn.hO(var4, 300769241);
                     }

                     while (true) {
                        switch (var4) {
                           case 1564297821:
                              return;
                           case 1564297822:
                              kz.g(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cguiohi66108n", 32) ^ 8618298197600665879L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f61b3joal2fti", 32) ^ 5540944447162892210L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("onsnscmtec47", 32) ^ 3724362418841137287L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bhoio2rr9ejio", 32) ^ -8713805473358852520L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3gf3nrf2i066r", 32) ^ -8661416197551548197L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ap3nt67cdgh1l", 32) ^ -7818533512535325643L)
                              );
                           case 1564297823:
                              this.z = 0;
                              this.A = null;
                              this.C = u(var1);
                              this.E = 16;
                              this.D = this.ab;
                              this.G = (boolean)(0);
                              var10001 = var1.player.age;
                              int var10002 = this.B;
                              this.B += 1;
                              this.F = var10001 + a(var10002);
                              this.l("Nav: route that bai ngay tu cung diem xuat phat - tam tu choi dich nay");
                              return;
                           case 1564297824:
                        }

                        if (this.ab.isEmpty()) {
                           var4 = (
                                 Math.max(-1758877350 * (-206087269), 2094097852)
                                    ^ 1188468939
                              )
                              + 159592491
                              - -431103163;
                        } else {
                           var4 = -1803485474 ^ 2021504970 ^ -1312816309;
                        }
                     }
               }
            case 1031175161:
               kM.m(1);
               lo.C(-1);
               return;
            case 1031175162:
         }

         if (this.m.d() > 0) {
            var4 = (1890980803 + 1259965240 + 909579714) / 4
               ^ -1040722233;
         } else {
            var4 = Math.max(239457244, -640357810) ^ 859023396;
         }
      }
   }

   public void bb(MinecraftClient var1) {
      this.m.U(var1);
      this.n.w(var1);
   }

   private static cO bc() {
      return new cO(
         3,
         -2147483648,
         (boolean)(1),
         (boolean)((int)1391909176L ^ true),
         0,
         null,
         60000,
         Long.parseUnsignedLong("1ng933451i183", 32) ^ 1999918299979777283L
      );
   }

   private static cO bd() {
      return new cO(
         3,
         -2147483648,
         (boolean)((int)-806943752L ^ true),
         (boolean)(0),
         0,
         null,
         6000,
         Long.parseUnsignedLong("3mkb663a949et", 32) ^ 4274309881267763165L
      );
   }

   static {
      String[] var10000 = new String[1];
      _u("ܓۢۘӡ҆Եׇ،ܶإІޙޔاבщبه߮", var10000, 0, 1, 1702629506);
      _s = var10000;
      O = _s[0];
}

}
