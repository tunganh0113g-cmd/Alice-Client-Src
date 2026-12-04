package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.GameTimerBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.proxy.ProxyType;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.render.ScreenPass;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.Rotations;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public final class pG {
   private static final double a = 0.12249999999999998;
   private static final int b = 30;
   public static final String c;
   public static final String d;
   public static final String e;
   private static final double f = 1.5;
   private static final int g = 14;
   public static final int h = 4;
   private static final double i = 0.05;
   public static final int j = 8;
   public static final int k = 20;
   public static final int l = 200;
   public static final int m = 8;
   public static final double n = 0.2;
   public static final double o = 0.05;
   private static final double p = 0.28;
   private static final float q = 45.0F;
   private List<sv> r = List.of();
   private int s;
   private volatile cn t = cn.a;
   private Vec3d u;
   private int v;
   private int w;
   private int x;
   private double y;
   private double z;
   private boolean A;
   private K B;
   private ClientPlayerEntity C;
   private Object D;
   private float E;
   private float F;
   private float G;
   private boolean H;
   private boolean I;
   private int J;
   private int K;
   private boolean L;
   private boolean M;
   private boolean N;
   private boolean O;
   private int P;
   private int Q;
   private boolean R;
   private boolean S;
   private int T;
   private float U;
   private float V;
   private float W;
   private boolean X;
   private int Y;
   private boolean Z;
   private int aa;
   private final oH ab;
   private int ac;
   private int ad;
   private BooleanSupplier ae;
   private int af;
   private int ag;
   private String ah;
   private sv ai;
   private boolean aj;
public pG() {
      this.y = Double.longBitsToDouble(Long.parseUnsignedLong("7ti0dlafddanu", 32) ^ 83301566645884161L);
      this.z = Double.longBitsToDouble(Long.parseUnsignedLong("6rp13uj6he5pt", 32) ^ -7922997178771380030L);
      this.P = 1;
      this.ab = new oH();
      this.ae = () -> (boolean)(0);
   }

   public cn a() {
      return this.t;
   }

   public boolean b() {
      int var1 = -337144081;
      var1 = com.nnpg.aliceclient.access.b.r.ar(var1, -469574469);

      int var10000;
      label24:
      while (true) {
         switch (var1) {
            case 795306914:
               rb.d(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1082130432));
               vi.a();
            case 795306913:
               var10000 = 0;
               var1 = (-179687983 * -2113653475 ^ 1246493469)
                     * -380963689
                     / 12
                  + 248151875;
               break label24;
            case 795306915:
               var10000 = 1;
               var1 = (-179687983 * (-2113653475) ^ 1246493469)
                     * -380963689
                     / 12
                  + (248151875);
               break label24;
            case 795306916:
            default:
               if (this.t == cn.b) {
                  var1 = Math.max(1274834810 - (1535198573), 15388343)
                     + (718744098)
                     + (61174474);
               } else {
                  var1 = 1416101096 / (16) / (11)
                     ^ 1401568125
                     ^ 2090308880;
               }
         }
      }

      while (true) {
         switch (var1) {
            case 364062739:
               qa.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3ovu4d2965cal", 32) ^ 256639657194991957L),
                  5,
                  (boolean)((int)702059103L ^ true)
               );
               var1 = (
                     (-1926247635) * 1356680223 * 86682767
                        ^ -1800297706
                        ^ 1499285355
                  )
                  + (-1756681462);
               break;
            case 364062740:
            default:
               return (boolean)var10000;
         }
      }
   }

   public int c() {
      return this.s;
   }

   public int d() {
      return this.K;
   }

   public String e() {
      return this.ah;
   }

   public List<sv> f() {
      return this.r;
   }

   public BlockPos g() {
      int var1 = (-1581371588) * 1969947397 + 1337001159;

      BlockPos var10000;
      label25:
      while (true) {
         switch (var1) {
            case -586570510:
               if (this.s < this.r.size()) {
                  var1 = -269238419;
                  var1 = com.nnpg.aliceclient.access.b.r.ep(var1, -529004873);
               } else {
                  var1 = -199363995;
                  var1 = com.nnpg.aliceclient.access.b.r.eo(var1, -985828409);
               }
               break;
            case -586570509:
            default:
               if (this.b()) {
                  var1 = 414295966 - (1535859090) - (-534992614);
               } else {
                  var1 = Math.max(-199363995, 1375328503) + (-1961899010);
               }
               break;
            case -586570508:
               kF.b(-1);
               var1 = -1275106878;
               var1 = com.nnpg.aliceclient.access.b.r.en(var1, 68194185);
               break;
            case -586570507:
               var10000 = null;
               var1 = 1896739596 - 1360931063 - (-715344148) + -1807956433;
               break label25;
            case -586570506:
               var10000 = this.r.get(this.s).b();
               var1 = 1896739596;
               var1 = com.nnpg.aliceclient.access.b.r.eq(var1, -2059820293);
               break label25;
         }
      }

      switch (var1) {
         case -556803753:
            jn.C(
               2,
               0,
               5,
               -9666,
               -4
            );
            return null;
         case -556803752:
         default:
            return var10000;
      }
   }

   public sv h() {
      int var1 = (Math.max(733710928, -1672442249) ^ 801089824) * 1980763763
         + (534652489);

      sv var10000;
      label29:
      while (true) {
         switch (var1) {
            case -22400617:
               if (this.s < this.r.size()) {
                  var1 = -1391930703;
                  var1 = com.nnpg.aliceclient.access.b.r.ap(var1, 1075036797);
               } else {
                  var1 = 1349732812;
                  var1 = com.nnpg.aliceclient.access.b.r.ao(var1, 1028592345);
               }
               break;
            case -22400616:
               var10000 = null;
               var1 = -346753858;
               var1 = com.nnpg.aliceclient.access.b.r.aq(var1, 1096649414);
               break label29;
            case -22400615:
            default:
               if (this.b()) {
                  var1 = -1719752168;
                  var1 = com.nnpg.aliceclient.access.b.r.an(var1, -80540981);
               } else {
                  var1 = 1349732812;
                  var1 = com.nnpg.aliceclient.access.b.r.am(var1, 1149656425);
               }
               break;
            case -22400614:
               var10000 = this.r.get(this.s);
               var1 = (-346753858)
                  + 1887698238
                  - 1758220811
                  - (-1192727302)
                  - (1065065407);
               break label29;
            case -22400613:
               InvUtils.shiftClick();
               GameTimerBridge.multiplier();
               var1 = (1733852660) * 223618433 - -330658344;
         }
      }

      while (true) {
         switch (var1) {
            case -89614537:
               ct.j(
                  0,
                  0,
                  1,
                  13,
                  100,
                  8,
                  1
               );
               InvUtils.swapBack();
               var1 = -917750230 / 10 + (705189874);
               break;
            case -89614536:
            default:
               return var10000;
         }
      }
   }

   public boolean i() {
      int var1 = 1200870116;
      var1 = com.nnpg.aliceclient.access.b.r.bZ(var1, 1044185558);

      while (true) {
         switch (var1) {
            case -499752681:
               return (boolean)((int)912137069L ^ true);
            case -499752680:
               return (boolean)((int)1935571681L ^ true);
            case -499752679:
               this.O = (boolean)(1);
               this.V();
               return (boolean)((int)-216729719L ^ true);
            case -499752678:
         }

         if (!this.b()) {
            var1 = 1868289052;
            var1 = com.nnpg.aliceclient.access.b.r.bY(var1, -1182862830);
         } else {
            var1 = 648717798;
            var1 = com.nnpg.aliceclient.access.b.r.bX(var1, 848804275);
         }
      }
   }

   public void j() {
      this.O = (boolean)(0);
   }

   public boolean k() {
      return this.O;
   }

   public boolean l() {
      return this.O;
   }

   public void m(BooleanSupplier var1) {
      int var2 = -1433241056;
      var2 = com.nnpg.aliceclient.access.b.r.dz(var2, 1554844171);

      while (true) {
         switch (var2) {
            case -1930725070:
               jV.x(
                  (boolean)((int)-983724395L ^ true),
                  100,
                  -1,
                  -1,
                  2,
                  1000,
                  10,
                  2,
                  -1
               );
               com.nnpg.aliceclient.access.b.t.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("aum65m010cbth", 32) ^ 1200426660433113009L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("29987ehnabbep", 32) ^ -1979605314552091175L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4musblnfe0j5f", 32) ^ 816712486322457775L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ds4cdl0pnck0", 32) ^ -4119513358257114496L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("11l0l49gdr1hf", 32) ^ 3396863256342398511L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4a2dlevpjc4m5", 32) ^ 4974706790193566405L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a4gia7os07ru1", 32) ^ -6754754860014112831L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3djv07oi4mvmm", 32) ^ -8561377809106501930L),
                  (boolean)((int)920833040L ^ true),
                  (boolean)((int)-266349272L ^ true)
               );
               var2 = -52587554 - (1192556521);
               break;
            case -1930725069:
            default:
               if (var1 == null) {
                  var2 = -618167167;
                  var2 = com.nnpg.aliceclient.access.b.r.dw(var2, -1360957692);
               } else {
                  var2 = Math.max(
                        (1694078564) * 204045703 + 1941295648, 1377986058
                     )
                     ^ 1709360519
                     ^ 983899384;
               }

               BooleanSupplier var10001;
               label22:
               while (true) {
                  switch (var2) {
                     case 142683553:
                     default:
                        var10001 = () -> (boolean)((int)1214214183L ^ true);
                        var2 = -1633324925;
                        var2 = com.nnpg.aliceclient.access.b.r.dx(var2, -253809439);
                        break label22;
                     case 142683554:
                        oX.h(
                           (boolean)((int)-1004054116L ^ true),
                           (boolean)((int)1677126943L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8891d71m5rbk4", 32) ^ -8924958841181983100L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9dp70fofne898", 32) ^ 2960237687387660584L),
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("fodh1fsdq74ae", 32) ^ -272993897601068722L)
                        );
                        var2 = -8596415;
                        var2 = com.nnpg.aliceclient.access.b.r.dv(var2, -406212873);
                        break;
                     case 142683555:
                        var10001 = var1;
                        var2 = -1633324925;
                        var2 = com.nnpg.aliceclient.access.b.r.dy(var2, 234935179);
                        break label22;
                  }
               }

               switch (var2) {
                  case 810364121:
                  default:
                     this.ae = var10001;
                     return;
                  case 810364122:
                     lO.i(-1, (boolean)((int)36450365L ^ true), 0, 1);
                     ct.k(
                        100,
                        2,
                        4,
                        2,
                        4,
                        2
                     );
                     return;
               }
         }
      }
   }

   public void n() {
      int var1 = (
            ((-145860732) - 602683693 ^ -2065865713) / (2)
               ^ 895061195
         )
         + (-1750828221);

      while (true) {
         switch (var1) {
            case -1238717143:
               this.ac = 2;
               var1 = -225570175;
               var1 = com.nnpg.aliceclient.access.b.r.es(var1, 1138626607);
               break;
            case -1238717142:
            default:
               if (this.b()) {
                  var1 = (-2793691) + (2019014429) - -1040029415;
               } else {
                  var1 = -225570175;
                  var1 = com.nnpg.aliceclient.access.b.r.er(var1, -1652229441);
               }
               break;
            case -1238717141:
               return;
            case -1238717140:
               rW.g(
                  (boolean)((int)876543554L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)-2037050662L ^ true),
                  (boolean)(1),
                  (boolean)((int)-1795703381L ^ true),
                  (boolean)((int)-1337551276L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)-57295835L ^ true),
                  (boolean)((int)1083683664L ^ true),
                  (boolean)(1),
                  (boolean)((int)1384617568L ^ true),
                  (boolean)(1),
                  (boolean)((int)-1992377561L ^ true),
                  (boolean)(0)
               );
               tm.u(1, 0, (boolean)((int)2084448298L ^ true), 9);
               var1 = Math.max(
                     Math.max(966431400, 1440880709) ^ 850466472, -904249636
                  )
                  + 477029088
                  + 1212847671;
         }
      }
   }

   public int o() {
      return this.ad;
   }

   public void p(List<sv> var1) {
      int var2 = -112341870;
      var2 = com.nnpg.aliceclient.access.b.r.al(var2, 1537211459);
      pG var10000;
      switch (var2) {
         case -912996399:
            sk.g(6);
         case -912996398:
         default:
            this.V();
            this.K = 0;
            var10000 = this;
            if (var1 == null) {
               var2 = Math.max(
                        (-2094341239) * (253231345) ^ -236141168, 410524793
                     )
                     / (7)
                  + (1528379416);
            } else {
               var2 = (-1064108508 / (6) - 1084116348) * 1850169753
                  + 1194876882;
            }
      }

      while (true) {
         List var13;
         label48: {
            cn var10001;
            switch (var2) {
               case 1621449546:
                  eH.V(
                     -4,
                     100,
                     6291,
                     1,
                     12,
                     2
                  );
                  return;
               case 1621449547:
               default:
                  var13 = List.of();
                  var2 = 2005878351;
                  var2 = com.nnpg.aliceclient.access.b.r.ag(var2, 1701805364);
                  break label48;
               case 1621449548:
                  var13 = List.copyOf(var1);
                  var2 = 2005878351;
                  var2 = com.nnpg.aliceclient.access.b.r.ah(var2, -1758388155);
                  break label48;
               case 1621449549:
                  var10001 = cn.d;
                  var2 = (2058559086) * 2075223481 - -813192374;
                  break;
               case 1621449550:
                  var10001 = cn.b;
                  var2 = 2058559086;
                  var2 = com.nnpg.aliceclient.access.b.r.ak(var2, -2083592514);
            }

            while (true) {
               switch (var2) {
                  case 1794684979:
                     ci.l(
                        Double.longBitsToDouble(Long.parseUnsignedLong("2gi9vo5tbtlf1", 32) ^ 2902921535037560289L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("62q4bop3m9h48", 32) ^ 2407327684547101832L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e6rn05ho3hbc2", 32) ^ -6680280615784764030L),
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(1073741824),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2o27injijsf1e", 32) ^ 7784738849023736878L)
                     );
                     var2 = 458046467;
                     var2 = com.nnpg.aliceclient.access.b.r.af(var2, 554426989);
                     break;
                  case 1794684980:
                  default:
                     var10000.t = var10001;
                     this.v = 0;
                     this.w = 0;
                     this.u();
                     this.af = 0;
                     this.u = null;
                     this.O = (boolean)(0);
                     this.Z = (boolean)(0);
                     this.aa = 0;
                     this.ac = 0;
                     this.ad = 0;
                     this.R = this.S = (boolean)(0);
                     this.T = 0;
                     this.ah = null;
                     this.ai = null;
                     this.aj = (boolean)(0);
                     return;
               }
            }
         }

         switch (var2) {
            case 1115897689:
               vs.a();
            case 1115897690:
            default:
               var10000.r = var13;
               this.s = 0;
               var10000 = this;
               if (this.r.isEmpty()) {
                  var2 = 1683165151;
                  var2 = com.nnpg.aliceclient.access.b.r.aj(var2, -1066207351);
               } else {
                  var2 = 1590100757;
                  var2 = com.nnpg.aliceclient.access.b.r.ai(var2, -442899208);
               }
         }
      }
   }

   public void q(MinecraftClient var1) {
      this.t = cn.a;
      this.r = List.of();
      this.O = (boolean)(0);
      this.ac = 0;
      this.W(var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void r(MinecraftClient var1) {
      this.V();
      if (this.ac > 0) {
         this.ac -= 1;
      }

      if (this.b()) {
         if (var1 != null && var1.player != null && var1.world != null && (this.C == null || var1.player == this.C && var1.world == this.D)) {
            if (this.O) {
               this.U(var1);
            } else {
               ClientPlayerEntity var2 = var1.player;
               if (this.s >= this.r.size()) {
                  this.t = cn.c;
                  this.W(var1);
               } else {
                  Vec3d var3 = var2.getEntityPos();

                  do {
                     sv var4 = this.r.get(this.s);
                     cM var5 = sc.a(var1, var4.b());
                     if (var5 == null && var4.c() == com.nnpg.aliceclient.access.b.b.g) {
                        this.x(var1);
                        return;
                     }

                     if (var5 == null) {
                        this.w(var1, "missing-live-landing");
                        return;
                     }

                     double var6 = var5.a() - var3.x;
                     double var8 = var5.b() - var3.z;
                     double var10 = var6 * var6 + var8 * var8;
                     double var12 = var5.d() - var3.y;
                     int var15 = !var2.isOnGround()
                           && var10 < Double.longBitsToDouble(Long.parseUnsignedLong("cpiltd4kivatp", 32) ^ -903568477222263582L)
                           && var5.c(var3.x, var3.z)
                           && sc.e(var1, var4.b(), var3.y)
                        ? 1
                        : 0;
                     int var16 = var15 == 0 && !ac(var10, var12, var2.isOnGround(), var5.c(var3.x, var3.z))
                        ? 0
                        : 1;
                     int var17 = var15 == 0
                           && !(Math.abs(var12) < Double.longBitsToDouble(Long.parseUnsignedLong("90s6i3vmepo0v", 32) ^ -5778564388505387353L))
                           && !ad(var3, var4.b())
                        ? 0
                        : 1;
                     int var14 = this.R && !this.G(var1, var3, var2.getVelocity(), var5) ? 0 : 1;
                     int var18 = var16 != 0 && var17 != 0 && var14 != 0 ? 1 : 0;
                     this.af = var16 != 0 && var14 != 0 && var18 == 0 ? this.af + (1) : 0;
                     if (var18 == 0 && this.af >= (8)) {
                        var18 = 1;
                        this.ag += 1;
                     }

                     if (var18 == 0) {
                        if ((var2.isOnGround() || var2.isTouchingWater())
                           && var3.y
                              < Math.min(var5.d(), var4.a().getY()) - Double.longBitsToDouble(Long.parseUnsignedLong("cb0skdg74t2o9", 32) ^ -397560950274749687L)) {
                           this.w(var1, "fell-off-route");
                           return;
                        }

                        BlockPos var24 = var4.b();
                        var16 = var4.c() == com.nnpg.aliceclient.access.b.b.b ? 1 : 0;
                        boolean var26 = s(var2);
                        this.E = (float)Math.toDegrees(Math.atan2(-var6, var8));
                        this.M = (boolean)(0);
                        this.N = (boolean)(0);
                        this.L = (boolean)(1);
                        this.P = 1;
                        this.Q = 0;
                        switch (<unrepresentable>.a[var4.c().ordinal()]) {
                           case 1:
                              this.M = (boolean)(var26
                                 ? (
                                    var12 > Double.longBitsToDouble(Long.parseUnsignedLong("4gj0e1fv4qoq4", 32) ^ 8639478115243195102L)
                                       ? 1
                                       : 0
                                 )
                                 : (
                                    var2.isOnGround() && var12 > Double.longBitsToDouble(Long.parseUnsignedLong("d8pg2mv8obvo0", 32) ^ -1475718856084894669L)
                                       ? 1
                                       : 0
                                 ));
                              this.L = (boolean)(0);
                              break;
                           case 2:
                              if (!this.D(var1, var4, var5, var3, var6, var8)) {
                                 return;
                              }
                              break;
                           case 3:
                              this.L = (boolean)(0);
                              this.N = (boolean)(0);
                              var18 = var4.a().getY() - var4.b().getY();
                              if (var18 > (3)) {
                                 if (var2.isOnGround() && ad(var3, var4.a()) && !au.a(var2.getHealth(), var18, sc.d(var1, var4.b()))) {
                                    this.w(var1, "fall-health-refused");
                                    return;
                                 }

                                 if (!var2.isOnGround()) {
                                    this.P = E(var2, var3, var6, var8, var5);
                                 }
                              }
                              break;
                           case 4:
                           case 5:
                              this.L = (boolean)(0);
                              this.P = 0;
                              break;
                           case 6:
                              this.M = (boolean)(var26
                                 ? (
                                    var12 > Double.longBitsToDouble(Long.parseUnsignedLong("b53cv4kfn0341", 32) ^ -8276482808413055717L)
                                       ? 1
                                       : 0
                                 )
                                 : (
                                    var2.isOnGround() && var12 > Double.longBitsToDouble(Long.parseUnsignedLong("fbinp849763e3", 32) ^ -3879347012470030608L)
                                       ? 1
                                       : 0
                                 ));
                              this.L = (boolean)(0);
                              break;
                           case 7:
                              sv var27 = this.s + (1) < this.r.size() ? this.r.get(this.s + (1)) : null;
                              if (var10 < Double.longBitsToDouble(Long.parseUnsignedLong("d2q5q5j2g2thh", 32) ^ -1254047794776148431L) && !ab(var4, var27)) {
                                 this.L = (boolean)(0);
                              }
                        }

                        if (var4.c() != com.nnpg.aliceclient.access.b.b.d && this.P > 0 && !this.M && !var26 && var2.isOnGround()) {
                           cM var29 = sc.a(var1, var4.a());
                           double var19 = Math.max(
                              var5.i(), var29 == null ? Double.longBitsToDouble(Long.parseUnsignedLong("brpd7trc97ot2", 32) ^ -4763216386596805726L) : var29.i()
                           );
                           if (cb.a(var19)) {
                              Vec3d var21 = var2.getVelocity();
                              double var22 = Math.sqrt(var10);
                              if (J(var6, var8, var21.x, var21.z, var19, var22 + L(this.r, this.s))) {
                                 this.P = 0;
                                 this.L = (boolean)(0);
                              } else {
                                 this.E = P(var6, var8, var21.x, var21.z);
                              }
                           }
                        }

                        if (var14 != 0 && ac(var10, var12, var2.isOnGround(), var5.c(var3.x, var3.z))) {
                           this.P = 0;
                           this.Q = 0;
                           this.L = (boolean)(0);
                           this.M = (boolean)(0);
                        }

                        boolean var30 = this.X;
                        this.X = (boolean)(0);
                        if (var30) {
                           this.u = var3;
                           this.R(var1);
                           return;
                        }

                        boolean var31 = this.Z;
                        this.Z = (boolean)(0);
                        if (var31) {
                           this.u = var3;
                           this.R(var1);
                           return;
                        }

                        if (var4.c() != com.nnpg.aliceclient.access.b.b.d
                           && !var2.isTouchingWater()
                           && this.v(var2.isOnGround(), var10, var3.y) >= (4)) {
                           this.w(var1, "hop-without-progress");
                           return;
                        }

                        if (this.u != null
                           && var3.squaredDistanceTo(this.u) < Double.longBitsToDouble(Long.parseUnsignedLong("3nus8f262a2tk", 32) ^ 342764617022916761L)
                           && var2.isOnGround()) {
                           this.w++;
                           if (this.w > 30) {
                              this.w(var1, "no-position-progress");
                              return;
                           }

                           if (this.w > (14) && var4.c() != com.nnpg.aliceclient.access.b.b.d) {
                              this.M = (boolean)(var16 != 0 && !(var12 > 0.6) ? 0 : 1);
                              if (var16 != 0
                                 && var12 > Double.longBitsToDouble(Long.parseUnsignedLong("6cuivmc36vo0j", 32) ^ 6456310838719206176L)
                                 && this.w % (4) < 2) {
                                 this.E = this.E + Float.intBitsToFloat(1127481344);
                              }
                           }
                        } else {
                           this.w = 0;
                        }

                        this.u = var3;
                        this.R(var1);
                        return;
                     }

                     this.s += 1;
                     this.af = 0;
                     this.w = 0;
                     this.u();
                     this.R = this.S = (boolean)(0);
                     this.T = 0;
                  } while (this.s < this.r.size());

                  this.t = cn.c;
                  this.W(var1);
               }
            }
         } else {
            this.q(var1);
         }
      }
   }

   private static boolean s(ClientPlayerEntity var0) {
      int var3 = 1751329055;
      var3 = com.nnpg.aliceclient.access.b.r.aX(var3, -457489344);
      double var1;
      switch (var3) {
         case -230163724:
            qN.g(
               16,
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("5he522r7tsv3p", 32) ^ -1780995433764586375L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dobgaiicosojk", 32) ^ -2581113903089032588L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ao4cf7sntclk7", 32) ^ -6047895323033577849L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bm5h6mlb6mlng", 32) ^ -4965738978848581904L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bihvcgb05ehrf", 32) ^ -484158388602189969L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7dn988rf336bj", 32) ^ 8565046351169165683L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3cvs4dc4nv87d", 32) ^ -8534457173588074259L),
               Double.longBitsToDouble(Long.parseUnsignedLong("chu5qpavfkksm", 32) ^ -3965214091949485162L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4i1hsdkguk8ik", 32) ^ 8572105380164411988L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b1b39n6di5ppm", 32) ^ -1104391562719992010L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dlag4eg87hhtf", 32) ^ -7309900248636667985L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cajr9h9ec6q7q", 32) ^ -8840731500522280710L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bsslb98hvk0n5", 32) ^ -9114534360924945691L)
            );
            rp.z(
               (boolean)((int)-1815750230L ^ true),
               (boolean)((int)-1129628311L ^ true),
               (boolean)((int)-1142770710L ^ true),
               (boolean)((int)-1192175819L ^ true),
               (boolean)(0),
               (boolean)((int)254318412L ^ true)
            );
         case -230163725:
         default:
            var1 = var0.getFluidHeight(FluidTags.WATER);
            if (var0.isTouchingWater()) {
               var3 = Math.max(
                     Math.max(-698071159, -1247151915) + 469307942 ^ 1469123440,
                     -1713718586
                  )
                  + (1285294642);
            } else {
               var3 = (-73347733 + (-1863308073))
                     / 6
                     / (12)
                     / (13)
                  + -225972376;
            }
      }

      while (true) {
         int var10000;
         switch (var3) {
            case -228041456:
               if (var1 > var0.getSwimHeight()) {
                  var3 = -1289247727;
                  var3 = com.nnpg.aliceclient.access.b.r.aW(var3, 407484339);
               } else {
                  var3 = -73347733;
                  var3 = com.nnpg.aliceclient.access.b.r.aV(var3, -835663944);
               }
               continue;
            case -228041455:
            default:
               if (var1 > Double.longBitsToDouble(Long.parseUnsignedLong("9a36cp2cgj97f", 32) ^ -7706559700404689681L)) {
                  var3 = 1351849671;
                  var3 = com.nnpg.aliceclient.access.b.r.aS(var3, -725082474);
               } else {
                  var3 = -73347733;
                  var3 = com.nnpg.aliceclient.access.b.r.aR(var3, -860460790);
               }
               continue;
            case -228041454:
               var10000 = 1;
               var3 = Math.max(
                     (918725503 * 1583141141 + (-236733179)) / 8,
                     -358730130
                  )
                  - 1641911783;
               break;
            case -228041453:
               sk.r(
                  (boolean)((int)517794451L ^ true),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)-1751119623L ^ true),
                  (boolean)((int)-807964020L ^ true),
                  (boolean)((int)281439070L ^ true),
                  (boolean)(1)
               );
               jM.values();
               return (boolean)((int)-1659797895L ^ true);
            case -228041452:
               var10000 = 0;
               var3 = Math.max(
                     ((918725503) * (1583141141) + -236733179)
                        / (8),
                     -358730130
                  )
                  - (1641911783);
               break;
            case -228041451:
               if (var0.isOnGround()) {
                  var3 = 1317078343;
                  var3 = com.nnpg.aliceclient.access.b.r.aU(var3, -1145264337);
               } else {
                  var3 = -1289247727;
                  var3 = com.nnpg.aliceclient.access.b.r.aT(var3, -1441417545);
               }
               continue;
         }

         switch (var3) {
            case -1786665784:
               gt.a();
            case -1786665785:
            default:
               return (boolean)var10000;
         }
      }
   }

   private void t(MinecraftClient var1) {
      this.w(var1, "jump-trajectory");
   }

   private void u() {
      this.x = 0;
      this.y = Double.longBitsToDouble(Long.parseUnsignedLong("83o18pghds55n", 32) ^ -139656445671904440L);
      this.z = Double.longBitsToDouble(Long.parseUnsignedLong("11j6ovv7egqd6", 32) ^ -1215084592682789287L);
      this.A = (boolean)(0);
   }

   public int v(boolean var1, double var2, double var4) {
      int var8 = (
               Math.max(735637074 * (-758009107), -400984736) ^ -680551037
            )
            * -1320756873
         - (1979058166);

      while (true) {
         int var10000;
         switch (var8) {
            case -577063:
            default:
               if (!var1) {
                  var8 = 702231671;
                  var8 = com.nnpg.aliceclient.access.b.r.a(var8, -1404685963);
               } else {
                  var8 = Math.max(
                        (-255094491 - (-1092876447)) / (13), 1470114464
                     )
                     + -1470691524;
               }
               continue;
            case -577062:
               var10000 = 0;
               var8 = (-681651094) / 11 / 4 + 317478609;
               break;
            case -577061:
               throw null;
            case -577060:
               if (var2 < this.y - Double.longBitsToDouble(Long.parseUnsignedLong("d9kgt8v5s4pl", 32) ^ 4111515377153313455L)) {
                  var8 = -1727081728;
                  var8 = com.nnpg.aliceclient.access.b.r.c(var8, -567325560);
               } else {
                  var8 = 1629762643;
                  var8 = com.nnpg.aliceclient.access.b.r.b(var8, -1592427610);
               }
               continue;
            case -577059:
               this.A = (boolean)(1);
               return this.x;
            case -577058:
               var10000 = 1;
               var8 = -681651094;
               var8 = com.nnpg.aliceclient.access.b.r.d(var8, 1963365826);
         }

         int var6;
         label77:
         switch (var8) {
            case 301986539:
            default:
               var6 = var10000;
               if (var4 > this.z + Double.longBitsToDouble(Long.parseUnsignedLong("b0g15sdnkupps", 32) ^ -8076717220398956890L)) {
                  var8 = -1024972941;
                  var8 = com.nnpg.aliceclient.access.b.r.f(var8, -1722167852);
               } else {
                  var8 = 1752105226;
                  var8 = com.nnpg.aliceclient.access.b.r.e(var8, 1285323120);
               }

               switch (var8) {
                  case 242380639:
                     var10000 = 0;
                     var8 = 622015611;
                     var8 = com.nnpg.aliceclient.access.b.r.g(var8, 1321502303);
                     break label77;
                  case 242380640:
                  default:
                     var10000 = 1;
                     var8 = 622015611 ^ 1360146392 ^ -1286195510 ^ 624488640;
                     break label77;
                  case 242380641:
                     throw null;
               }
            case 301986540:
               rZ.values();
               com.nnpg.aliceclient.access.b.x.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bnb8lopoikrai", 32) ^ -8908940545822659246L),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("39c76s6tigapc", 32) ^ 815405389736061740L)
               );
               return 0;
         }

         while (true) {
            switch (var8) {
               case -495985240:
                  jn.e(0, 1, 1, 9);
                  var8 = (688316644 - (314995159) - (-626303125)) * 1020736835
                     + 1186711300;
                  break;
               case -495985239:
               default:
                  int var7 = var10000;
                  if (var6 != 0) {
                     var8 = ((-10942565) - -2046015687) / (11)
                        + (260117235);
                  } else {
                     var8 = (-2070802796 - (284626854) + (1453233312)) / 7
                        ^ -489073892;
                  }

                  while (true) {
                     switch (var8) {
                        case 445123877:
                           if (var7 != 0) {
                              var8 = (1344543879) - -444797871 + (-1344217870);
                           } else {
                              var8 = 1027542226;
                              var8 = com.nnpg.aliceclient.access.b.r.h(var8, -335561167);
                           }
                           break;
                        case 445123878:
                           jT.l(-1, -6, 2);
                           eJ.c(Double.longBitsToDouble(Long.parseUnsignedLong("4cka74nncltph", 32) ^ 465356364748355377L));
                           return eH.m(1000, 2, -1);
                        case 445123879:
                           if (!this.A) {
                              var8 = (
                                    ((634556341) - -1807457019)
                                          / 3
                                          * -2074592349
                                       ^ 1351014244
                                 )
                                 - -1987037527;
                           } else {
                              var8 = ((479227926) + (186039222)) / 15
                                 + 400772738;
                           }
                           break;
                        case 445123880:
                           this.z = var4;
                           var8 = 1027542226;
                           var8 = com.nnpg.aliceclient.access.b.r.i(var8, 1983578467);
                           break;
                        case 445123881:
                           this.A = (boolean)(0);
                           if (var6 == 0) {
                              var8 = -1868526306;
                              var8 = com.nnpg.aliceclient.access.b.r.j(var8, 1017556888);
                           } else {
                              var8 = (
                                       (-301444750 / (16) ^ -243656140)
                                          + (1970093253)
                                    )
                                    / (6)
                                 - 863435605;
                           }

                           while (true) {
                              int var10001;
                              switch (var8) {
                                 case -1207282693:
                                    var10001 = this.x + (1);
                                    var8 = 1594528367;
                                    var8 = com.nnpg.aliceclient.access.b.r.m(var8, 1753637021);
                                    break;
                                 case -1207282692:
                                    ul.e(-1, -1, 1);
                                    return 16;
                                 case -1207282691:
                                 default:
                                    if (var7 != 0) {
                                       var8 = -301444750;
                                       var8 = com.nnpg.aliceclient.access.b.r.l(var8, -1815027133);
                                    } else {
                                       var8 = 1951033922;
                                       var8 = com.nnpg.aliceclient.access.b.r.k(var8, -1436220962);
                                    }
                                    continue;
                                 case -1207282690:
                                    var10001 = 0;
                                    var8 = 1594528367 ^ -2061336448 ^ 1987488870;
                              }

                              switch (var8) {
                                 case -1403076982:
                                    sZ.u();
                                    pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("afnur5102tvdl", 32) ^ -7480519490117108299L));
                                 case -1403076983:
                                 default:
                                    this.x = var10001;
                                    return this.x;
                              }
                           }
                        case 445123882:
                        default:
                           this.y = var2;
                           var8 = ((-2070802796) - 284626854 + 1453233312)
                                 / 7
                              ^ -489073892;
                           break;
                        case 445123883:
                           return this.x;
                     }
                  }
            }
         }
      }
   }

   private void w(MinecraftClient var1, String var2) {
      int var3 = -351043006;
      var3 = com.nnpg.aliceclient.access.b.r.ba(var3, -1022703434);

      var3 = switch (var3) {
         default -> {
            this.ah = var2;
            this.u();
            if (this.s < this.r.size()) {
               yield (887785676) * (-2098794171) / 5
                  - -946208754
                  - -603786038;
            } else {
               yield 586787377 + 1790964431 ^ -2075215599 ^ 1283857975;
            }
         }
         case -1564464719 -> throw null;
      };

      sv var10001;
      label23:
      while (true) {
         switch (var3) {
            case 1165048358:
               var10001 = null;
               var3 = (
                     (Math.max(1535449033, -288318863) ^ 2104415632)
                           - (-346853670)
                        ^ 1716215165
                  )
                  + (-1569576250);
               break label23;
            case 1165048359:
               kD.f(32);
               gn.d(
                  2,
                  1,
                  (boolean)((int)-2123482936L ^ true),
                  (boolean)((int)621359067L ^ true),
                  (boolean)(0),
                  (boolean)((int)341880489L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)822348757L ^ true)
               );
               var3 = -1294866694;
               var3 = com.nnpg.aliceclient.access.b.r.aY(var3, 670325819);
               break;
            case 1165048360:
            default:
               var10001 = this.r.get(this.s);
               var3 = 1535449033;
               var3 = com.nnpg.aliceclient.access.b.r.aZ(var3, -457778811);
               break label23;
         }
      }

      switch (var3) {
         case 4536519:
            throw null;
         case 4536520:
         default:
            this.ai = var10001;
            this.aj = (boolean)(0);
            this.t = cn.d;
            this.W(var1);
      }
   }

   public void x(MinecraftClient var1) {
      this.V();
      this.W(var1);
      this.w = 0;
      this.u();
      this.af = 0;
      this.u = null;
   }

   public void y(MinecraftClient var1, String var2) {
      int var3 = Math.max(
            (-1665929139) - -1569357314 ^ -128399457 ^ 1642447104,
            1977981657
         )
         ^ -314687861;

      while (true) {
         switch (var3) {
            case -1730436017:
               return;
            case -1730436016:
               this.w(var1, var2);
               var3 = ((1055125140) - (80692536) ^ 501605786) / 8
                  + (-1814201673);
               break;
            case -1730436015:
               Keybind.fromKey(1);
               return;
            case -1730436014:
            default:
               if (this.b()) {
                  var3 = ((-2106453275) * (-874430371) + (-2068179215) - -1242277904)
                        / (14)
                     + -1703120893;
               } else {
                  var3 = (1055125140 - (80692536) ^ 501605786)
                        / (8)
                     + (-1814201673);
               }
         }
      }
   }

   public void z(MinecraftClient var1, String var2) {
      int var3 = -446306682;
      var3 = com.nnpg.aliceclient.access.b.r.du(var3, 379396046);

      while (true) {
         switch (var3) {
            case -443667796:
               eH.u(Long.parseUnsignedLong("24kehi90ou6a6", 32) ^ 2472988096498440518L, Long.parseUnsignedLong("82k6nogsdch7j", 32) ^ -9128559206912867078L);
            case -443667794:
               this.w(var1, var2);
               var3 = 83144832;
               var3 = com.nnpg.aliceclient.access.b.r.dt(var3, -1289538106);
               break;
            case -443667795:
            default:
               if (this.b()) {
                  var3 = 616975733;
                  var3 = com.nnpg.aliceclient.access.b.r.ds(var3, 450442490);
               } else {
                  var3 = ((83144832) - (-2058024499) - (-1944508067))
                        / (14)
                     + (-1451875238)
                     - -1023156723;
               }
               break;
            case -443667793:
               return;
         }
      }
   }

   public sv A() {
      int var1 = -1947575179;
      var1 = com.nnpg.aliceclient.access.b.r.dC(var1, -260034516);

      while (true) {
         switch (var1) {
            case 457488362:
               return null;
            case 457488363:
               if (this.aj) {
                  var1 = 2088071720;
                  var1 = com.nnpg.aliceclient.access.b.r.dB(var1, -934593606);
               } else {
                  var1 = (1470029736) - -1466217049 - -1816208876;
               }
               break;
            case 457488364:
            default:
               if (this.t == cn.d) {
                  var1 = 1958935490;
                  var1 = com.nnpg.aliceclient.access.b.r.dA(var1, 1753050516);
               } else {
                  var1 = 2088071720 / 4
                        - 565391773
                        + (92211783)
                        + 1877483775
                     ^ 1771430361;
               }
               break;
            case 457488365:
               this.aj = (boolean)(1);
               return this.ai;
            case 457488366:
               vl.f(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0)
               );
               return null;
         }
      }
   }

   public boolean B() {
      int var1 = 1328334299;
      var1 = com.nnpg.aliceclient.access.b.r.dr(var1, -4583196);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case 1990977224:
               if (this.N) {
                  var1 = 778457735 - -1212519494;
               } else {
                  var1 = -1709815509;
                  var1 = com.nnpg.aliceclient.access.b.r.dq(var1, 1051132691);
               }
               break;
            case 1990977225:
               cU.b((boolean)(1), (boolean)(0));
               eD.a();
               var1 = -325539308 * 504982059 + -1451563015;
               break;
            case 1990977226:
               var10000 = 0;
               var1 = Math.max(
                     Math.max((-859658775) / 2, 1060815945), 411146091
                  )
                  + (1263388626);
               break label30;
            case 1990977227:
            default:
               if (this.b()) {
                  var1 = (919815581) * (777776735) + (-1094837367);
               } else {
                  var1 = -1709815509 ^ 1925465327 ^ -1636177138;
               }
               break;
            case 1990977228:
               if (this.I) {
                  var1 = 1543341645;
                  var1 = com.nnpg.aliceclient.access.b.r.dp(var1, -1395526288);
               } else {
                  var1 = -1709815509 ^ 1925465327 ^ -1636177138;
               }
               break;
            case 1990977229:
               var10000 = 1;
               var1 = Math.max(
                     Math.max(-859658775 / 2, 1060815945),
                     411146091
                  )
                  + 1263388626;
               break label30;
         }
      }

      switch (var1) {
         case -1970762724:
            vE.j(64, 0, 0);
         case -1970762725:
         default:
            return (boolean)var10000;
      }
   }

   public float C(float var1) {
      int var2 = Math.max(-2057626076, 1018003251) / 12
         ^ 579968511
         ^ -1542705186;

      float var10000;
      label24:
      while (true) {
         switch (var2) {
            case -2087467166:
               var10000 = this.F;
               var2 = -108500564;
               var2 = com.nnpg.aliceclient.access.b.r.bl(var2, 591686587);
               break label24;
            case -2087467165:
               var10000 = var1;
               var2 = -108500564;
               var2 = com.nnpg.aliceclient.access.b.r.bm(var2, -1945645980);
               break label24;
            case -2087467164:
               bi.o(0);
               var2 = -1101265055;
               var2 = com.nnpg.aliceclient.access.b.r.bk(var2, -335592207);
               break;
            case -2087467163:
            default:
               if (this.H) {
                  var2 = (924905722) + (-428311864) - -1861198505 ^ 253413641;
               } else {
                  var2 = Math.max(-1086312444 ^ 1024983762, -1728489357)
                     ^ 459972368;
               }
         }
      }

      while (true) {
         switch (var2) {
            case 1911968799:
               ja.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bnkh4r7k4ebg7", 32) ^ -8925530993171419641L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("560cas2hnqdjh", 32) ^ 7850208322903684721L)
               );
               gn.a();
               var2 = ((1771194636) - (-1295635372) - (-797362096)) / 8
                  + -1477032932;
               break;
            case 1911968800:
            default:
               return var10000;
         }
      }
   }

   private boolean D(MinecraftClient var1, sv var2, cM var3, Vec3d var4, double var5, double var7) {
      int var34 = Math.max((-57182765) / (11), -340807872) + (1598740218);
      Vec3d var9;
      switch (var34) {
         case 1593541786:
            eH.m(0, 1, 2);
            com.nnpg.aliceclient.access.b.G.f(2);
         case 1593541785:
         default:
            var9 = var1.player.getVelocity();
            if (this.R) {
               var34 = -101106144;
               var34 = com.nnpg.aliceclient.access.b.r.cB(var34, -1969329219);
            } else {
               var34 = 854980064;
               var34 = com.nnpg.aliceclient.access.b.r.cA(var34, -406607472);
            }
      }

      while (true) {
         switch (var34) {
            case 1541285541:
               if (!var1.player.isOnGround()) {
                  var34 = (-1582711269 ^ 1521589537 ^ 716979609)
                     + (-336008408)
                     - (1639899937);
               } else {
                  var34 = -1565660972;
                  var34 = com.nnpg.aliceclient.access.b.r.cM(var34, 1302330033);
               }
               break;
            case 1541285542:
               this.w(var1, "awaiting-launch-footing");
               return false;
            case 1541285543:
               this.E = this.U;
               double var35 = Math.toRadians(this.U);
               double var12 = -Math.sin(var35);
               double var14 = Math.cos(var35);
               if (var1.player.isOnGround()) {
                  var34 = (Math.max(-1959138587, -2119760003) * (-1526791501) ^ -1469629166)
                        * (1717357805)
                     + (-806264659);
               } else {
                  var34 = (
                           Math.max(1939989313, -243189006) - -466859581
                              ^ 541953232
                        )
                        - -52896981
                     ^ 1258349370;
               }

               while (true) {
                  switch (var34) {
                     case -111158860:
                        return (boolean)((int)-1995606363L ^ true);
                     case -111158859:
                        GameJoinedEvent.get();
                     case -111158858:
                     default:
                        this.M = (boolean)(0);
                        this.L = (boolean)(0);
                        this.N = (boolean)(1);
                        if (H(var5, var7, var9.x, var9.z, var3.i())) {
                           var34 = -1927814773;
                           var34 = com.nnpg.aliceclient.access.b.r.cH(var34, 1579507842);
                        } else {
                           var34 = -213722040 / (5) + (-1541954050) - -1473539601;
                        }
                        break;
                     case -111158857:
                        this.P = 0;
                        var34 = (1332416334) / 2 / 4 + -396810771 ^ 186211938;
                        break;
                     case -111158856:
                        this.E = (float)Math.toDegrees(Math.atan2(-var5, var7));
                        var34 = 1332416334;
                        var34 = com.nnpg.aliceclient.access.b.r.cI(var34, -728613598);
                        break;
                     case -111158855:
                        int var16 = dY.a(var4.y, var9.y, var3.d());
                        if (var16 < 0) {
                           var34 = 1486529766;
                           var34 = com.nnpg.aliceclient.access.b.r.cJ(var34, -731975573);
                        } else {
                           var34 = Math.max(
                                 (827964046) * -2097109991 * -615978967 * -192205407,
                                 -66093840
                              )
                              - 634309811;
                        }

                        switch (var34) {
                           case -653419366:
                              throw null;
                           case -653419365:
                              this.P = dY.e(var5 * var12 + var7 * var14, var9.x * var12 + var9.z * var14, var16);
                              this.Q = dY.e(var5 * var14 - var7 * var12, var9.x * var14 - var9.z * var12, var16);
                              if (this.P > 0) {
                                 var34 = (573277272) / 10 + 63949382 + -1586438917;
                              } else {
                                 var34 = -638926244;
                                 var34 = com.nnpg.aliceclient.access.b.r.cK(var34, 1672252855);
                              }
                              break;
                           case -653419364:
                           default:
                              this.t(var1);
                              return false;
                        }

                        int var88;
                        label258:
                        while (true) {
                           switch (var34) {
                              case -1465161810:
                                 as.G(2);
                                 ct.e(100, 100, 11);
                                 var34 = Math.max(
                                       -950835883 * 697118647 ^ -1732669985,
                                       1565030210
                                    )
                                    ^ 905451440;
                                 break;
                              case -1465161809:
                                 var88 = 0;
                                 var34 = -1028477362;
                                 var34 = com.nnpg.aliceclient.access.b.r.cL(var34, -555733094);
                                 break label258;
                              case -1465161808:
                              default:
                                 var88 = 1;
                                 var34 = (
                                       Math.max(-1028477362, -260446663) - (-1063050798)
                                          ^ -1723895057
                                    )
                                    - (149363828);
                                 break label258;
                           }
                        }

                        switch (var34) {
                           case -1375561197:
                              FluidWork.iceUnobtainable();
                              sC.a();
                              return (boolean)((int)-1085580380L ^ true);
                           case -1375561196:
                           default:
                              this.L = (boolean)var88;
                              return (boolean)(1);
                        }
                  }
               }
            case 1541285544:
               return (boolean)(0);
            case 1541285545:
               this.T = 0;
               cM var10 = sc.a(var1, var2.a());
               if (var10 == null) {
                  var34 = Math.max(-1379225345, 894802243) / 5
                     + -1808922824
                     + (-1488204394);
               } else {
                  var34 = -736699660 + -183377941 ^ -1895024688;
               }

               while (true) {
                  switch (var34) {
                     case 1176800525:
                        nu.e(
                           0,
                           8,
                           10,
                           1,
                           Float.intBitsToFloat(1056964608)
                        );
                        var34 = (Math.max(-514732119, 535374328) ^ -1873417790) + 1149965674;
                        break;
                     case 1176800526:
                     default:
                        this.w(var1, "missing-live-launch");
                        return (boolean)((int)1386545837L ^ true);
                     case 1176800527:
                        double var11 = Math.hypot(var5, var7);
                        if (var11 < Double.longBitsToDouble(Long.parseUnsignedLong("cjn5o7s9u4ucr", 32) ^ -680929257239359385L)) {
                           var34 = 24945008;
                           var34 = com.nnpg.aliceclient.access.b.r.cP(var34, 653198986);
                        } else {
                           var34 = (
                                    Math.max((1324627771) - (50822828), -899331150)
                                       - 544928056
                                 )
                                 * 1851570343
                              + -114902410;
                        }

                        double var13;
                        double var15;
                        double var17;
                        switch (var34) {
                           case 485116983:
                              var13 = var5 / var11;
                              var15 = var7 / var11;
                              var17 = var9.x * var13 + var9.z * var15;
                              if (Math.abs(var13) > Double.longBitsToDouble(Long.parseUnsignedLong("fcroe74f3fdaa", 32) ^ -3922901111933520566L)) {
                                 var34 = Math.max(322663961, 853705890) / (13)
                                    - 665178263;
                              } else {
                                 var34 = -521879383;
                                 var34 = com.nnpg.aliceclient.access.b.r.cQ(var34, 804223353);
                              }
                              break;
                           case 485116984:
                           default:
                              this.t(var1);
                              return (boolean)(0);
                           case 485116985:
                              throw null;
                        }

                        double var10000;
                        label249:
                        while (true) {
                           switch (var34) {
                              case -599508581:
                                 var10000 = var4.x - var10.e();
                                 var34 = -1333087365;
                                 var34 = com.nnpg.aliceclient.access.b.r.cT(var34, 776417787);
                                 break label249;
                              case -599508580:
                              default:
                                 if (var13 > Double.longBitsToDouble(Long.parseUnsignedLong("8oqit732ujajl", 32) ^ -8328742062448334219L)) {
                                    var34 = 1672948263;
                                    var34 = com.nnpg.aliceclient.access.b.r.cR(var34, 272357810);
                                 } else {
                                    var34 = (-120780742 * -1019014969 / (9) ^ 410999798)
                                          / (10)
                                       + -564724413;
                                 }
                                 break;
                              case -599508579:
                                 var10000 = var10.h() - var4.z;
                                 var34 = Math.max(
                                          Math.max(-1333087365 * -1522225363, 1295428782),
                                          1896951982
                                       )
                                       * 1836889331
                                    + (-598761138);
                                 break label249;
                              case -599508578:
                                 jV.r(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bkivc1ekd90bl", 32) ^ -8810188711198949003L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("aeb7c6ubgrt8", 32) ^ -4987341442860421208L),
                                    Float.intBitsToFloat(-1082130432)
                                 );
                                 var34 = -1461711359;
                                 var34 = com.nnpg.aliceclient.access.b.r.cz(var34, -577956937);
                                 break;
                              case -599508577:
                                 var10000 = var10.f() - var4.x;
                                 var34 = -1333087365;
                                 var34 = com.nnpg.aliceclient.access.b.r.cS(var34, -1678271098);
                                 break label249;
                              case -599508576:
                                 if (var15 > Double.longBitsToDouble(Long.parseUnsignedLong("9ijjr1kk0mov7", 32) ^ -7399841841286519833L)) {
                                    var34 = 1974557692;
                                    var34 = com.nnpg.aliceclient.access.b.r.cU(var34, 1031037078);
                                 } else {
                                    var34 = Math.max(
                                          Math.max(1307280710 * (582211793), -698828980),
                                          -1366833205
                                       )
                                       - (-99320405);
                                 }
                                 break;
                              case -599508575:
                                 var10000 = var4.z - var10.g();
                                 var34 = Math.max(
                                          Math.max(-1333087365 * (-1522225363), 1295428782),
                                          1896951982
                                       )
                                       * (1836889331)
                                    + -598761138;
                                 break label249;
                           }
                        }

                        double var19;
                        double var21;
                        int var24;
                        double var25;
                        double var27;
                        double var29;
                        label214:
                        switch (var34) {
                           case -266129800:
                           default:
                              var19 = var10000;
                              var21 = Double.longBitsToDouble(Long.parseUnsignedLong("elara45vd0eei", 32) ^ -3082807264146718346L)
                                 / Math.pow(var10.i(), Double.longBitsToDouble(Long.parseUnsignedLong("8j4cnl62jhsj0", 32) ^ -3919935246308937120L));
                              if (var19 <= Math.max(Double.longBitsToDouble(Long.parseUnsignedLong("9g4hbd01o700n", 32) ^ -6352800574363298708L), var17 + var21 + 0.04)
                                 )
                               {
                                 var34 = (213423228) * (-1585086337) + (-379733783);
                              } else {
                                 var34 = -1602856692;
                                 var34 = com.nnpg.aliceclient.access.b.r.cV(var34, 905447864);
                              }

                              int var86;
                              switch (var34) {
                                 case -1550228885:
                                    var86 = 0;
                                    var34 = 917264357;
                                    var34 = com.nnpg.aliceclient.access.b.r.cX(var34, 542437036);
                                    break;
                                 case -1550228884:
                                    return (boolean)(1);
                                 case -1550228883:
                                 default:
                                    var86 = 1;
                                    var34 = 917264357;
                                    var34 = com.nnpg.aliceclient.access.b.r.cW(var34, 1045662492);
                              }

                              switch (var34) {
                                 case -1264981619:
                                 default:
                                    int var23 = var86;
                                    if (var23 == 0) {
                                       var34 = (Math.max(2133897469, -833156446) ^ -738964860)
                                          + -2037973760;
                                    } else {
                                       var34 = (
                                             Math.max(-1244303204 / (7), -516178761)
                                                ^ 1820689997
                                          )
                                          - 1721117877;
                                    }

                                    switch (var34) {
                                       case 860616568:
                                          var24 = dY.a(var4.y, Double.longBitsToDouble(Long.parseUnsignedLong("4fe86qt2omc2a", 32) ^ 8675031916860099243L), var3.d());
                                          var25 = var17 + Double.longBitsToDouble(Long.parseUnsignedLong("3mql8h3d113f7", 32) ^ 334164747572810877L) + var21;
                                          var27 = var25
                                             + dY.c(
                                                var25 * var10.i() * Double.longBitsToDouble(Long.parseUnsignedLong("2mc25aomrqg81", 32) ^ 1503458930458018846L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("3phhqf8p1se0l", 32) ^ 242250742358248492L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("42lfnesctuaes", 32) ^ 9131305320972594371L),
                                                Math.max(0, var24 - 1)
                                             );
                                          if (Math.abs(var13) > Double.longBitsToDouble(Long.parseUnsignedLong("f9rmv3gt40j1u", 32) ^ -3814866522006860738L)) {
                                             var34 = -534526112;
                                             var34 = com.nnpg.aliceclient.access.b.r.cZ(var34, 309636203);
                                          } else {
                                             var34 = 886267679;
                                             var34 = com.nnpg.aliceclient.access.b.r.cY(var34, 555631280);
                                          }

                                          switch (var34) {
                                             case -2095888185:
                                             default:
                                                var10000 = (var3.f() - var3.e())
                                                   * Double.longBitsToDouble(Long.parseUnsignedLong("4tu3mcomsjs69", 32) ^ 8149393706953863369L);
                                                var34 = Math.max(-860036429, -757065457) + 1162020317;
                                                break;
                                             case -2095888184:
                                                var10000 = (var3.h() - var3.g())
                                                   * Double.longBitsToDouble(Long.parseUnsignedLong("8lf8c6e2dvpj4", 32) ^ -5378128964598372764L);
                                                var34 = Math.max(-860036429, -757065457)
                                                   + 1162020317;
                                                break;
                                             case -2095888183:
                                                return (boolean)((int)981688120L ^ true);
                                          }

                                          switch (var34) {
                                             case 404954859:
                                                fH.f(
                                                   0,
                                                   2,
                                                   -8,
                                                   100,
                                                   6,
                                                   0,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("46frcovjb91lm", 32) ^ 223892212309853878L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("f23fm24ifsa7l", 32) ^ 3540944285538855157L)
                                                );
                                             case 404954860:
                                             default:
                                                var29 = var10000;
                                                double var31 = var25
                                                   + dY.c(
                                                      var25 * var10.i() * 0.91,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("qgdvqihn5ani", 32) ^ -5560321329655398775L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("d45t53lkvnu1f", 32) ^ -1298519224258364112L),
                                                      Math.max(0, var24 - 1)
                                                   );
                                                if (var31
                                                   > var11 + var29 + Double.longBitsToDouble(Long.parseUnsignedLong("9i31og1rgvf25", 32) ^ -6426905278662537354L)) {
                                                   var34 = 837123078;
                                                   var34 = com.nnpg.aliceclient.access.b.r.db(var34, -1336344454);
                                                } else {
                                                   var34 = 1703615575;
                                                   var34 = com.nnpg.aliceclient.access.b.r.da(var34, -1150651138);
                                                }
                                                break label214;
                                          }
                                       case 860616569:
                                       default:
                                          return (boolean)(1);
                                       case 860616570:
                                          com.nnpg.aliceclient.access.b.t.e(32);
                                          return (boolean)nq.e(
                                             -2,
                                             2,
                                             -1,
                                             -1,
                                             -7,
                                             -3
                                          );
                                    }
                                 case -1264981618:
                                    throw null;
                              }
                           case -266129799:
                              vK.a();
                              mC.e(1);
                              return (boolean)((int)386486999L ^ true);
                        }

                        while (true) {
                           switch (var34) {
                              case 543620005:
                                 if (var27 < var11 - var29 - Double.longBitsToDouble(Long.parseUnsignedLong("7rg4paf6mfl4", 32) ^ 4340912359119470244L)) {
                                    var34 = (((403096345) + -103510657 ^ 952538756) / 6 ^ -700992482)
                                       + 1333328890;
                                 } else {
                                    var34 = Math.max(422497058, 1188606860)
                                          / 13
                                          * 1060503387
                                       - (1339891814)
                                       - -1652077452;
                                 }
                                 break;
                              case 543620006:
                                 Vec3d var33 = new Vec3d(
                                    var4.x + var13 * var25,
                                    var4.y + Double.longBitsToDouble(Long.parseUnsignedLong("fgm64fd0hme0m", 32) ^ -4070650169550486793L),
                                    var4.z + var15 * var25
                                 );
                                 if (!sc.b(var1, var4, var33)) {
                                    var34 = (
                                          Math.max(
                                                -1500274688 - (671284320),
                                                511432984
                                             )
                                             ^ 1846737774
                                       )
                                       + 609986151;
                                 } else {
                                    var34 = 1579218315;
                                    var34 = com.nnpg.aliceclient.access.b.r.dd(var34, 1562278581);
                                 }

                                 switch (var34) {
                                    case 886964020:
                                       ow.c(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("26b6v89o5dn0e", 32) ^ 2079782604383902734L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fgslnseilt4lk", 32) ^ -4070488924829609292L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("4uk1sc94or00p", 32) ^ 1103448301544243225L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("aapba6sr3i3jg", 32) ^ -7307818034973307280L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("2ail78o358a9p", 32) ^ 2687144046875650361L),
                                          (boolean)((int)1415516562L ^ true)
                                       );
                                       com.nnpg.aliceclient.access.b.ai.v(6, 12);
                                       return (boolean)((int)1862635745L ^ true);
                                    case 886964021:
                                    default:
                                       this.w(var1, "blocked-takeoff-envelope");
                                       return (boolean)(0);
                                    case 886964022:
                                       this.M = (boolean)(1);
                                       this.U = this.E;
                                       return (boolean)(1);
                                 }
                              case 543620007:
                                 this.P = -1;
                                 this.N = (boolean)(1);
                                 return (boolean)(1);
                              case 543620008:
                                 throw null;
                              case 543620009:
                              default:
                                 this.L = (boolean)(0);
                                 var25 = var17 + var21 / Double.longBitsToDouble(Long.parseUnsignedLong("8i8eocg81gtdb", 32) ^ -5272285073275307674L);
                                 var27 = var25
                                    + dY.c(
                                       var25 * var10.i() * Double.longBitsToDouble(Long.parseUnsignedLong("3l4sgpii2d2jn", 32) ^ 395910450246389608L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6uc1b8kl1noun", 32) ^ 5812657260762191854L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5qme00lko387j", 32) ^ 7112554615801521644L),
                                       Math.max(0, var24 - 1)
                                    );
                                 double var36 = var25
                                    + dY.c(
                                       var25 * var10.i() * Double.longBitsToDouble(Long.parseUnsignedLong("7dotkp1u8r29", 32) ^ 4348791817866570070L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2c60ohl8hdhnn", 32) ^ -7382417472789884276L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("637i9h21ae47v", 32) ^ 6805879329102009824L),
                                       Math.max(0, var24 - 1)
                                    );
                                 if (var36 > var11 + var29 + Double.longBitsToDouble(Long.parseUnsignedLong("5c9eil421pqfc", 32) ^ 7631034671092980447L)) {
                                    var34 = Math.max(
                                          (-390890706 / (2) - (-2118405695))
                                             * (935160051),
                                          -695081307
                                       )
                                       ^ -151577342;
                                 } else {
                                    var34 = 1703615575 / 16
                                       + (-1838029229)
                                       + -2019794027;
                                 }
                                 break;
                              case 543620010:
                                 return (boolean)((int)647660089L ^ true);
                              case 543620011:
                                 if (var17 + var21 < var19 + Double.longBitsToDouble(Long.parseUnsignedLong("dsf9psdtmrptt", 32) ^ -2167012196504180803L)) {
                                    var34 = -1936501610 + (-1814845676);
                                 } else {
                                    var34 = 1296412894;
                                    var34 = com.nnpg.aliceclient.access.b.r.dc(var34, -1761348560);
                                 }
                                 break;
                              case 543620012:
                                 this.w(var1, "insufficient-launch-speed");
                                 return (boolean)((int)-1821630066L ^ true);
                              case 543620013:
                                 if (var24 >= 0) {
                                    var34 = -956991711 * (-1161919961) ^ 2047284130;
                                 } else {
                                    var34 = (
                                          (403096345 + (-103510657) ^ 952538756)
                                                / (6)
                                             ^ -700992482
                                       )
                                       + (1333328890);
                                 }
                           }
                        }
                  }
               }
            case 1541285546:
               this.P = 0;
               this.L = (boolean)(0);
               if (++this.T > (40)) {
                  var34 = 903201008;
                  var34 = com.nnpg.aliceclient.access.b.r.cO(var34, -1782049693);
               } else {
                  var34 = 1271462047;
                  var34 = com.nnpg.aliceclient.access.b.r.cN(var34, 191531630);
               }
               break;
            case 1541285547:
               if (var1.player.isOnGround()) {
                  var34 = -1577795399;
                  var34 = com.nnpg.aliceclient.access.b.r.cG(var34, 335595971);
               } else {
                  var34 = Math.max(-463638221 * 1139151027, 173580100) / 9
                     - (461853952)
                     - -1983852825;
               }
               break;
            case 1541285548:
               if (this.T > (5)) {
                  var34 = Math.max(-463638221 * (1139151027), 173580100)
                        / (9)
                     - 461853952
                     - -1983852825;
               } else {
                  var34 = ((-1067740359) - -409704830 ^ -944736460) - -1013369636;
               }
               break;
            case 1541285549:
               return (boolean)((int)1989887990L ^ true);
            case 1541285550:
               this.t(var1);
               return (boolean)((int)1333442262L ^ true);
            case 1541285551:
               if (!this.S) {
                  var34 = (-664550384 + 1288300298) / 6 - (-1437327229);
               } else {
                  var34 = (-1067740359 - -409704830 ^ -944736460) - -1013369636;
               }
               break;
            case 1541285552:
            default:
               this.T += 1;
               byte var10001 = this.S;
               if (!var1.player.isOnGround()) {
                  var34 = -1635548226;
                  var34 = com.nnpg.aliceclient.access.b.r.cD(var34, 1901958893);
               } else {
                  var34 = 194206443;
                  var34 = com.nnpg.aliceclient.access.b.r.cC(var34, 1336105417);
               }

               int var10002;
               switch (var34) {
                  case -2012329286:
                     ei.b(
                        Double.longBitsToDouble(Long.parseUnsignedLong("1dprrg2ttkokh", 32) ^ -6262400963997703535L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("441afijuvkulq", 32) ^ -9073258372933190982L)
                     );
                  case -2012329287:
                  default:
                     var10002 = 1;
                     var34 = Math.max(1050459003, -2073681788)
                           / (9)
                           * (52172913)
                        - (-237918749);
                     break;
                  case -2012329285:
                     var10002 = 0;
                     var34 = 1050459003;
                     var34 = com.nnpg.aliceclient.access.b.r.cE(var34, -641467355);
               }

               switch (var34) {
                  case 1802323409:
                     ul.d(0, 2, 12);
                  case 1802323408:
                  default:
                     this.S = (boolean)(var10001 | var10002);
                     if (this.T > (40)) {
                        var34 = -334264080;
                        var34 = com.nnpg.aliceclient.access.b.r.cF(var34, 237370472);
                     } else {
                        var34 = -1577795399 * 108495347 - (-1601109526);
                     }
                     continue;
               }
            case 1541285553:
               if (!(var4.y < var3.d() - Double.longBitsToDouble(Long.parseUnsignedLong("342nno8qdqnu8", 32) ^ 1002548931565874427L))) {
                  var34 = 954907489 * -717653019 * 1367353777
                     ^ 535227290;
               } else {
                  var34 = Math.max(-463638221 * (1139151027), 173580100) / 9
                     - (461853952)
                     - -1983852825;
               }
         }
      }
   }

   private static int E(ClientPlayerEntity var0, Vec3d var1, double var2, double var4, cM var6) {
      int var13 = (-968251909 * -382473721 - (-226372867) ^ -1551533408)
         + (-426943792);
      switch (var13) {
         case -749946609:
            FullbrightBridge.sky(-1);
            return oX.k(2, 16);
         case -749946608:
         default:
            double var7 = Math.hypot(var2, var4);
            int var9 = dY.a(var1.y, var0.getVelocity().y, var6.d());
            if (!(var7 < Double.longBitsToDouble(Long.parseUnsignedLong("92djierimp2q4", 32) ^ -5879994416963444040L))) {
               var13 = (1233018225) + (949421183) + (-205624251);
            } else {
               var13 = 415277154;
               var13 = com.nnpg.aliceclient.access.b.r.ca(var13, -973105445);
            }

            while (true) {
               switch (var13) {
                  case 1976815157:
                  default:
                     if (var9 < 0) {
                        var13 = Math.max(
                              ((415277154) * -683177181 ^ -1903926753) / (6),
                              -117632539
                           )
                           - (-1763984206);
                     } else {
                        var13 = 2046300842;
                        var13 = com.nnpg.aliceclient.access.b.r.cb(var13, 625692120);
                     }
                     break;
                  case 1976815158:
                     Vec3d var10 = var0.getVelocity();
                     double var11 = (var10.x * var2 + var10.z * var4) / var7;
                     return dY.f(var7, var11, var9, Double.longBitsToDouble(Long.parseUnsignedLong("ekh9re695hc8k", 32) ^ -3039576183177566865L));
                  case 1976815159:
                     return 0;
                  case 1976815160:
                     throw null;
               }
            }
      }
   }

   private static double F(cM var0) {
      return Math.min(
         Double.longBitsToDouble(Long.parseUnsignedLong("c0lf4p4k4id37", 32) ^ -5809163321201953L),
         Double.longBitsToDouble(Long.parseUnsignedLong("2mae3s9jscl6p", 32) ^ 1511454527130588377L)
            * (
               Double.longBitsToDouble(Long.parseUnsignedLong("u402hil431s4", 32) ^ 3521817711778826116L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("9bfg33kemhlm6", 32) ^ -6173558068404333607L) * var0.i()
            )
      );
   }

   private boolean G(MinecraftClient var1, Vec3d var2, Vec3d var3, cM var4) {
      int var22 = -1948721902;
      var22 = com.nnpg.aliceclient.access.b.r.H(var22, -1507657204);
      switch (var22) {
         case -1402254708:
         default:
            double var5 = F(var4);
            if (var3.x * var3.x + var3.z * var3.z <= var5 * var5) {
               var22 = ((-609164303) - (-1132555760) ^ -444596711) + 1113593285;
            } else {
               var22 = (-2039675127 - 876852117) / (5) / 13
                  - -996814540;
            }

            switch (var22) {
               case 1018021308:
                  nJ.e(2);
               case 1018021309:
               default:
                  return (boolean)(1);
               case 1018021310:
                  double var7 = var4.e();
                  double var9 = var4.f();
                  double var11 = var4.g();
                  double var13 = var4.h();
                  double var15 = var4.i();
                  sv var17 = this.r.get(this.s);
                  int var18 = this.s + (1);
                  var22 = (-691549922) + (-454882142) + -1998231030;

                  label111:
                  while (true) {
                     sv var19;
                     switch (var22) {
                        case 1150304201:
                           uL.t(
                              0,
                              8,
                              2,
                              0,
                              -1,
                              Float.intBitsToFloat(0),
                              Float.intBitsToFloat(-1082130432),
                              Float.intBitsToFloat(1073741824)
                           );
                           my.u(
                              10,
                              1,
                              16,
                              -1,
                              2,
                              14,
                              5
                           );
                        case 1150304205:
                           if (var18 <= this.s + (8)) {
                              var22 = -596902371;
                              var22 = com.nnpg.aliceclient.access.b.r.u(var22, -340521199);
                           } else {
                              var22 = ((-297935300) + (658542669)) / 4
                                 + (1060152361);
                           }
                           continue;
                        case 1150304202:
                        default:
                           if (var18 < this.r.size()) {
                              var22 = Math.max(-155001297, 1799025726) - 648721521;
                           } else {
                              var22 = (-297935300 + 658542669) / (4)
                                 + (1060152361);
                           }
                           continue;
                        case 1150304203:
                           return cb.f(
                              var2.x,
                              var2.z,
                              var3.x,
                              var3.z,
                              var15,
                              var7,
                              var9,
                              var11,
                              var13,
                              Double.longBitsToDouble(Long.parseUnsignedLong("5j5o58ji66i4b", 32) ^ 7376505714794746129L)
                           );
                        case 1150304204:
                           var19 = this.r.get(var18);
                           if (var18 == this.s + (1)) {
                              var22 = Math.max(
                                    Math.max(1350788228, 208590765) ^ 815928,
                                    -319381767
                                 )
                                 ^ -414872238;
                           } else {
                              var22 = -222444507;
                              var22 = com.nnpg.aliceclient.access.b.r.v(var22, 12610717);
                           }
                     }

                     int var10000;
                     label108:
                     while (true) {
                        switch (var22) {
                           case -1211458834:
                           default:
                              if (var19.c() == com.nnpg.aliceclient.access.b.b.a) {
                                 var22 = 409585626;
                                 var22 = com.nnpg.aliceclient.access.b.r.w(var22, 1083089226);
                              } else {
                                 var22 = (-1843170802) * (1372083321) ^ -1965614486;
                              }
                              break;
                           case -1211458833:
                              var10000 = 1;
                              var22 = 1471169581;
                              var22 = com.nnpg.aliceclient.access.b.r.A(var22, -684282978);
                              break label108;
                           case -1211458832:
                              gC.i(
                                 -1,
                                 (boolean)((int)1644523310L ^ true),
                                 1,
                                 1
                              );
                              mJ.f(
                                 5,
                                 0,
                                 0,
                                 16,
                                 -7,
                                 -1,
                                 0,
                                 2,
                                 10,
                                 1
                              );
                              var22 = 1025161819;
                              var22 = com.nnpg.aliceclient.access.b.r.s(var22, 1691619389);
                              break;
                           case -1211458831:
                              if (var19.b().getY() == var17.b().getY()) {
                                 var22 = 1309181343;
                                 var22 = com.nnpg.aliceclient.access.b.r.z(var22, -288952645);
                              } else {
                                 var22 = -1843170802;
                                 var22 = com.nnpg.aliceclient.access.b.r.y(var22, -194935623);
                              }
                              break;
                           case -1211458830:
                              var10000 = ab(var17, var19);
                              var22 = 1471169581;
                              var22 = com.nnpg.aliceclient.access.b.r.B(var22, 641183609);
                              break label108;
                           case -1211458829:
                              if (var19.a().equals(var17.b())) {
                                 var22 = 480426885;
                                 var22 = com.nnpg.aliceclient.access.b.r.x(var22, -932098268);
                              } else {
                                 var22 = -1843170802 * (1372083321) ^ -1965614486;
                              }
                              break;
                           case -1211458828:
                              var10000 = 0;
                              var22 = 1471169581 * -1610578685
                                 - (1362795337)
                                 - (-932478306);
                              break label108;
                        }
                     }

                     while (true) {
                        switch (var22) {
                           case -1596584033:
                              mK.h(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("62du286lnp5e3", 32) ^ -2393731089618397757L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("634kg29k6b86u", 32) ^ -2422215240836603682L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8ssjkpgeojleh", 32) ^ -5651326162378828335L)
                              );
                              eH.J(Long.parseUnsignedLong("n7ura7mlq665", 32) ^ 837629200635336900L, Long.parseUnsignedLong("23apnurp4cha", 32) ^ 75815448688603691L);
                              var22 = -1059670187;
                              var22 = com.nnpg.aliceclient.access.b.r.t(var22, 1712861943);
                              break;
                           case -1596584032:
                           default:
                              int var20 = var10000;
                              if (var20 == 0) {
                                 var22 = ((-297935300) + 658542669) / 4
                                    + 1060152361;
                                 continue label111;
                              } else {
                                 var22 = -1181230656;
                                 var22 = com.nnpg.aliceclient.access.b.r.C(var22, -1392103502);

                                 while (true) {
                                    switch (var22) {
                                       case 2119110240:
                                          ey.d(
                                             1,
                                             -8,
                                             Float.intBitsToFloat(-1090519040)
                                          );
                                          py.n(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("dpnbj497vjgqh", 32) ^ -7168478115659136175L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("f62bhseubpu0r", 32) ^ -5525791519845582821L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("dcr06cda82ibg", 32) ^ -7607698646846322320L),
                                             1,
                                             0,
                                             1000
                                          );
                                          return (boolean)((int)108448254L ^ true);
                                       case 2119110241:
                                          var22 = -297935300;
                                          var22 = com.nnpg.aliceclient.access.b.r.E(var22, 1948254589);
                                          continue label111;
                                       case 2119110242:
                                       default:
                                          if (Math.abs(var19.b().getX() - var19.a().getX()) + Math.abs(var19.b().getZ() - var19.a().getZ())
                                             != (1)) {
                                             var22 = 2127689592;
                                             var22 = com.nnpg.aliceclient.access.b.r.D(var22, 1563985151);
                                          } else {
                                             var22 = 1682418538
                                                   / (8)
                                                   / (14)
                                                   / 15
                                                - (-162900131)
                                                - (-1955208673);
                                          }
                                          break;
                                       case 2119110243:
                                          cM var21 = sc.a(var1, var19.b());
                                          if (var21 == null) {
                                             var22 = -1497112857;
                                             var22 = com.nnpg.aliceclient.access.b.r.G(var22, -824883162);
                                          } else {
                                             var22 = 2082950600;
                                             var22 = com.nnpg.aliceclient.access.b.r.F(var22, -781078456);
                                          }

                                          switch (var22) {
                                             case -1054821727:
                                             default:
                                                var22 = (-297935300 + 658542669) / 4
                                                   + 1060152361;
                                                continue label111;
                                             case -1054821726:
                                                var7 = Math.min(var7, var21.e());
                                                var9 = Math.max(var9, var21.f());
                                                var11 = Math.min(var11, var21.g());
                                                var13 = Math.max(var13, var21.h());
                                                var15 = Math.max(var15, var21.i());
                                                var17 = var19;
                                                var18++;
                                                var22 = -691549922 + (-454882142) + -1998231030;
                                                continue label111;
                                             case -1054821725:
                                                break label111;
                                          }
                                    }
                                 }
                              }
                        }
                     }
                  }
            }
         case -1402254707:
      }

      sC.N();
      Rotations.claimsNextLook();
      return false;
   }

   public static boolean H(double var0, double var2, double var4, double var6, double var8) {
      int var11 = Math.max(-125914361, 325372633) * 602923207
         - -518617172
         - (-319271543);
      switch (var11) {
         case -2107655814:
         default:
            Boolean var10 = gc.c(var0, var2, var4, var6, var8);
            if (var10 != null) {
               var11 = -324404984;
               var11 = com.nnpg.aliceclient.access.b.r.dY(var11, 1337448297);
            } else {
               var11 = -1596463208;
               var11 = com.nnpg.aliceclient.access.b.r.dX(var11, 1485337332);
            }

            switch (var11) {
               case -1913060146:
                  rQ.a();
                  FreecamBridge.hidesHands();
                  return (boolean)((int)1270607197L ^ true);
               case -1913060145:
                  return I(var0, var2, var4, var6, var8);
               case -1913060144:
               default:
                  return var10;
            }
         case -2107655813:
            vZ.values();
            return (boolean)iC.B(
               Double.longBitsToDouble(Long.parseUnsignedLong("2pui8vi68htsc", 32) ^ 7852669149800626060L),
               Double.longBitsToDouble(Long.parseUnsignedLong("emgkg58uels0c", 32) ^ -3120273080729276404L),
               2,
               1,
               0,
               1,
               1,
               5
            );
      }
   }

   private static boolean I(double var0, double var2, double var4, double var6, double var8) {
      int var14 = 1498595859;
      var14 = com.nnpg.aliceclient.access.b.r.dW(var14, -1111428202);

      while (true) {
         switch (var14) {
            case 718135938:
            default:
               if (cb.b(Math.hypot(var4, var6), var8) < Double.longBitsToDouble(Long.parseUnsignedLong("f8nn46ibstrbj", 32) ^ -3749389982539221783L)) {
                  var14 = -1408747519;
                  var14 = com.nnpg.aliceclient.access.b.r.dP(var14, 2143415824);
               } else {
                  var14 = 1723950794;
                  var14 = com.nnpg.aliceclient.access.b.r.dO(var14, -215395744);
               }
               break;
            case 718135939:
               fg.u(100, -1, 2, 2);
               bi.E(Long.parseUnsignedLong("8tli57tpu3kk", 32) ^ -321640316788477589L, Long.parseUnsignedLong("d2hh49lvliran", 32) ^ -3366963756145218281L);
               var14 = -542116887;
               var14 = com.nnpg.aliceclient.access.b.r.dN(var14, 1923490262);
               break;
            case 718135940:
               double var10 = Math.hypot(var0, var2);
               if (var10 < Double.longBitsToDouble(Long.parseUnsignedLong("ankkiuvk1li65", 32) ^ -7682485654144473784L)) {
                  var14 = 1541640230;
                  var14 = com.nnpg.aliceclient.access.b.r.dR(var14, -2018480821);
               } else {
                  var14 = 583469485;
                  var14 = com.nnpg.aliceclient.access.b.r.dQ(var14, -1442088448);
               }

               double var12;
               switch (var14) {
                  case -572977370:
                     var12 = (var4 * var0 + var6 * var2) / var10;
                     if (var12 > Double.longBitsToDouble(Long.parseUnsignedLong("4bji672ee4sg7", 32) ^ 5030035042783621639L)) {
                        var14 = 1305493594;
                        var14 = com.nnpg.aliceclient.access.b.r.dS(var14, -841126157);
                     } else {
                        var14 = 48303424 + (-1681630784);
                     }
                     break;
                  case -572977368:
                     ei.a();
                  case -572977369:
                  default:
                     return (boolean)((int)-1293220825L ^ true);
               }

               while (true) {
                  int var10000;
                  switch (var14) {
                     case -1633327361:
                     default:
                        if (cb.b(var12, var8) < var10) {
                           var14 = -1519996715;
                           var14 = com.nnpg.aliceclient.access.b.r.dU(var14, 1342483812);
                        } else {
                           var14 = -1446962454;
                           var14 = com.nnpg.aliceclient.access.b.r.dT(var14, 1301392697);
                        }
                        continue;
                     case -1633327360:
                        var10000 = 0;
                        var14 = -1240745899 * (1778303719)
                           + -339444709
                           + (-793953192)
                           + (-1288017829);
                        break;
                     case -1633327359:
                        var10000 = 1;
                        var14 = -1240745899;
                        var14 = com.nnpg.aliceclient.access.b.r.dV(var14, -304767085);
                        break;
                     case -1633327358:
                        throw null;
                  }

                  switch (var14) {
                     case 1464196994:
                        ol.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("daudg2bo5ktk7", 32) ^ 1541832042832623239L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9sf469tnt7act", 32) ^ -6787902862617499235L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("42p55la8brjm6", 32) ^ 4712073262127763142L),
                           1,
                           -12595,
                           100
                        );
                        iC.e(0, -1);
                     case 1464196993:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 718135941:
               return (boolean)((int)1103966438L ^ true);
         }
      }
   }

   public static boolean J(double var0, double var2, double var4, double var6, double var8, double var10) {
      int var13 = (-1559943401) / 16 / 11 - (-1179397168);
      switch (var13) {
         case 1170533855:
            bX.E(Long.parseUnsignedLong("emh7k1jvk4dcf", 32) ^ -1493800839720847985L);
            ct.l(
               1,
               10,
               100,
               4,
               1,
               1,
               1000,
               100,
               10,
               10
            );
         case 1170533854:
         default:
            Boolean var12 = gc.d(var0, var2, var4, var6, var8, var10);
            if (var12 != null) {
               var13 = -980840826;
               var13 = com.nnpg.aliceclient.access.b.r.cy(var13, -315664956);
            } else {
               var13 = 2113648598;
               var13 = com.nnpg.aliceclient.access.b.r.cx(var13, -429170442);
            }

            switch (var13) {
               case -1859379392:
                  return K(var0, var2, var4, var6, var8, var10);
               case -1859379391:
                  GameLeftEvent.get();
                  return (boolean)(1);
               case -1859379390:
               default:
                  return var12;
            }
      }
   }

   private static boolean K(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var14;
      int var19;
      var19 = (Math.max(-1692397000 ^ 1849641975, 1747913893) ^ 2096123372)
         - (-2132324290)
         - (227931079);
      label35:
      switch (var19) {
         case -2040398524:
         default:
            double var12 = Math.hypot(var0, var2);
            if (var12 < Double.longBitsToDouble(Long.parseUnsignedLong("b610lc0er9n70", 32) ^ -8235725169889300115L)) {
               var19 = 1244159600 * -1167049569 * (704083383) + (-470093280);
            } else {
               var19 = -1062911738;
               var19 = com.nnpg.aliceclient.access.b.r.cc(var19, -1466400729);
            }

            switch (var19) {
               case 1301367310:
                  var14 = (var4 * var0 + var6 * var2) / var12;
                  if (var14 > Double.longBitsToDouble(Long.parseUnsignedLong("drh439rpa3noe", 32) ^ -2466702320790806770L)) {
                     var19 = Math.max(-335142843, 1645240244) / 10
                        - 2083059787;
                  } else {
                     var19 = (1999759271 / (12) + (-186484259))
                           / (15)
                        ^ 1917757020;
                  }
                  break label35;
               case 1301367311:
                  throw null;
               case 1301367312:
               default:
                  return (boolean)(0);
            }
         case -2040398523:
            throw null;
      }

      while (true) {
         int var10000;
         switch (var19) {
            case -1918535765:
               throw null;
            case -1918535764:
               var10000 = 1;
               var19 = -1325598274;
               var19 = com.nnpg.aliceclient.access.b.r.ce(var19, -1185421343);
               break;
            case -1918535763:
            default:
               if (cb.b(var14, var8) >= var10) {
                  var19 = -481976062;
                  var19 = com.nnpg.aliceclient.access.b.r.cd(var19, -857504649);
               } else {
                  var19 = ((1999759271) / 12 + (-186484259))
                        / 15
                     ^ 1917757020;
               }
               continue;
            case -1918535762:
               var10000 = 0;
               var19 = -1325598274;
               var19 = com.nnpg.aliceclient.access.b.r.cf(var19, -1829413636);
         }

         switch (var19) {
            case -1454891464:
               tn.e(2, 10, 16, (boolean)(0));
            case -1454891463:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static double L(List<sv> var0, int var1) {
      int var4 = 1589430715 + -1583198794 + -335727597;
      int[] var2;
      switch (var4) {
         case -329495676:
         default:
            var2 = M(var0, var1);
            if (var2 != null) {
               var4 = -542734166;
               var4 = com.nnpg.aliceclient.access.b.r.R(var4, -1651696115);
            } else {
               var4 = 615319416
                  - 660149523
                  - 357334487
                  + (-1070224081)
                  + 1749730196;
            }
            break;
         case -329495675:
            return Double.longBitsToDouble(Long.parseUnsignedLong("5ogm1misdh2rj", 32) ^ 7184017337548835699L);
      }

      while (true) {
         switch (var4) {
            case 277341521:
               return N(var0, var1);
            case 277341522:
               ScreenPass.begin();
            case 277341520:
            default:
               Double var3 = gc.e(var2, 0);
               if (var3 != null) {
                  var4 = (-278594370) + -1952537463 - 1787101612;
                  switch (var4) {
                     case 276733851:
                     default:
                        return var3;
                     case 276733852:
                        throw null;
                  }
               }

               var4 = 615319416;
               var4 = com.nnpg.aliceclient.access.b.r.S(var4, 1415384597);
         }
      }
   }

   private static int[] M(List<sv> var0, int var1) {
      int var7 = 438323389;
      var7 = com.nnpg.aliceclient.access.b.r.dM(var7, 115354713);

      while (true) {
         switch (var7) {
            case -1365886814:
               ey.o(
                  0,
                  1,
                  1,
                  255,
                  10,
                  Float.intBitsToFloat(0)
               );
               mj.g(
                  5,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dr2k1lfsj14tk", 32) ^ -7074168014048816204L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("32s60otc4mjt", 32) ^ -4725536022681462147L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("am0b24niuihcd", 32) ^ -1512820084909193843L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5ksmqfeo1gcmv", 32) ^ 1885841093754893023L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ha7p3ruvhc1q", 32) ^ 6390881782744002618L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5rjajef67etqp", 32) ^ 7078905946113013593L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e7q65pkvq6eo5", 32) ^ -6635836565603796219L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("l1p47eb25vjq", 32) ^ -5370784192275480966L)
               );
            case -1365886809:
               if (var1 >= var0.size()) {
                  var7 = 534282239;
                  var7 = com.nnpg.aliceclient.access.b.r.dH(var7, -2046015906);
               } else {
                  var7 = -1933651797;
                  var7 = com.nnpg.aliceclient.access.b.r.dG(var7, -1377869064);
               }
               break;
            case -1365886813:
            default:
               if (var0 != null) {
                  var7 = 133451171;
                  var7 = com.nnpg.aliceclient.access.b.r.dF(var7, -273927340);
               } else {
                  var7 = 534282239;
                  var7 = com.nnpg.aliceclient.access.b.r.dE(var7, 1913729845);
               }
               break;
            case -1365886812:
               if (var1 >= 0) {
                  var7 = (-1997795392 - (258010783) ^ 925371536)
                        - (1700654736)
                        - 2073811070
                     ^ -1019257340;
               } else {
                  var7 = 534282239 + -2083284299 - (-183115250);
               }
               break;
            case -1365886811:
               int var2 = Math.min(var0.size() - var1, 9);
               int[] var3 = new int[var2 * 8];
               int var4 = 0;
               var7 = Math.max((1945062062) / (15), -1948075459)
                  - (1672190216);

               label63:
               while (true) {
                  sv var5;
                  switch (var7) {
                     case -1542519413:
                        var5 = (sv)var0.get(var1 + var4);
                        if (var5 != null) {
                           var7 = -1248158140;
                           var7 = com.nnpg.aliceclient.access.b.r.dK(var7, 1672386968);
                        } else {
                           var7 = 485834467;
                           var7 = com.nnpg.aliceclient.access.b.r.dJ(var7, -1576820239);
                        }
                        break;
                     case -1542519412:
                     default:
                        if (var4 < var2) {
                           var7 = 897744706;
                           var7 = com.nnpg.aliceclient.access.b.r.dI(var7, -1259217731);
                        } else {
                           var7 = Math.max(205129152, -832691036) ^ -1472921522;
                        }
                        continue;
                     case -1542519411:
                        bX.v(Long.parseUnsignedLong("1j84h7jan11i1", 32) ^ 1846635537686890049L);
                        return new int[0];
                     case -1542519410:
                        return var3;
                  }

                  while (true) {
                     switch (var7) {
                        case 414418615:
                           if (var5.c() == null) {
                              var7 = 485834467;
                              var7 = com.nnpg.aliceclient.access.b.r.dL(var7, -1475769537);
                           } else {
                              var7 = 422560915 / 16 - -388008559;
                           }
                           break;
                        case 414418616:
                           int var6 = var4 * (8);
                           var3[var6] = var5.a().getX();
                           var3[var6 + (1)] = var5.a().getY();
                           var3[var6 + (2)] = var5.a().getZ();
                           var3[var6 + 3] = var5.b().getX();
                           var3[var6 + 4] = var5.b().getY();
                           var3[var6 + (5)] = var5.b().getZ();
                           var3[var6 + (6)] = var5.c().ordinal();
                           var3[var6 + (7)] = 0;
                           var4++;
                           var7 = Math.max(1945062062 / (15), -1948075459)
                              - (1672190216);
                           continue label63;
                        case 414418617:
                           if (var5.b() != null) {
                              var7 = 1934430084 + (-1952385747) + 759650107 - 327275829;
                           } else {
                              var7 = Math.max(485834467, -897773448) ^ 71743576;
                           }
                           break;
                        case 414418618:
                        default:
                           if (var5.a() != null) {
                              var7 = (Math.max(-1666180237, 1237902578) - (-880029550))
                                    * (-1560913619)
                                 + 1470206425;
                           } else {
                              var7 = Math.max(485834467, -897773448) ^ 71743576;
                           }
                           break;
                        case 414418619:
                           return null;
                        case 414418620:
                           ProxyType.values();
                           var7 = 1182513702;
                           var7 = com.nnpg.aliceclient.access.b.r.dD(var7, -2140380465);
                     }
                  }
               }
            case -1365886810:
               return null;
         }
      }
   }

   private static double N(List<sv> var0, int var1) {
      int var7 = -1120403023;
      var7 = com.nnpg.aliceclient.access.b.r.ae(var7, 1092623925);

      while (true) {
         switch (var7) {
            case -801318980:
            default:
               if (var0 != null) {
                  var7 = 826523115 - 731888668 + (567080067) - 1463033492;
               } else {
                  var7 = (-2140218384 + -705575438 + -1225810458)
                        / (3)
                        * (-1900873923)
                     ^ 1193765242;
               }
               break;
            case -801318979:
               uL.g(
                  -1,
                  8,
                  1000,
                  -7,
                  6,
                  -3,
                  1000
               );
               my.a();
            case -801318981:
               if (var1 >= var0.size()) {
                  var7 = -2140218384;
                  var7 = com.nnpg.aliceclient.access.b.r.U(var7, 1404919223);
               } else {
                  var7 = 1930661951;
                  var7 = com.nnpg.aliceclient.access.b.r.T(var7, 416852174);
               }
               break;
            case -801318978:
               if (var1 >= 0) {
                  var7 = -409628247 * -371556687 ^ 1194865762;
               } else {
                  var7 = ((-2140218384) + (-705575438) + (-1225810458))
                        / 3
                        * -1900873923
                     ^ 1193765242;
               }
               break;
            case -801318977:
               double var2 = Double.longBitsToDouble(Long.parseUnsignedLong("5i2fp9k2icmr4", 32) ^ 6415933253360180068L);
               sv var4 = (sv)var0.get(var1);
               int var5 = var1 + 1;
               var7 = 1549430388;
               var7 = com.nnpg.aliceclient.access.b.r.V(var7, -1271373220);

               label70:
               while (true) {
                  sv var6;
                  switch (var7) {
                     case 138582982:
                        var6 = (sv)var0.get(var5);
                        if (var6.c() == com.nnpg.aliceclient.access.b.b.d) {
                           var7 = -2084726787;
                           var7 = com.nnpg.aliceclient.access.b.r.aa(var7, 1091017201);
                        } else {
                           var7 = -1738184577
                              + (-2055800833)
                              + (204965868)
                              + (-473716991);
                        }
                        break;
                     case 138582983:
                        if (var5 <= var1 + 8) {
                           var7 = 1024669234;
                           var7 = com.nnpg.aliceclient.access.b.r.Z(var7, -1892836320);
                        } else {
                           var7 = 142919048;
                           var7 = com.nnpg.aliceclient.access.b.r.Y(var7, 878651041);
                        }
                        continue;
                     case 138582984:
                        lo.w(3);
                     case 138582986:
                     default:
                        if (var5 < var0.size()) {
                           var7 = -1262658125;
                           var7 = com.nnpg.aliceclient.access.b.r.X(var7, 859820348);
                        } else {
                           var7 = 142919048;
                           var7 = com.nnpg.aliceclient.access.b.r.W(var7, 1250292253);
                        }
                        continue;
                     case 138582985:
                        return var2;
                  }

                  while (true) {
                     switch (var7) {
                        case 232230760:
                           return Double.longBitsToDouble(Long.parseUnsignedLong("bcpeh7a5ktk9v", 32) ^ -3920997851180641985L);
                        case 232230762:
                           var7 = 142919048;
                           var7 = com.nnpg.aliceclient.access.b.r.ac(var7, 395622090);
                           continue label70;
                        case 232230763:
                           if (!ab(var4, var6)) {
                              var7 = (
                                       (1939434170 - 2012879037) * 2032323399
                                          - -174034952
                                    )
                                    / (8)
                                 ^ -107867411;
                           } else {
                              var7 = Math.max(1882251166 * (1691021523), 60536435)
                                    * -111717743
                                 - (114689134);
                           }
                           break;
                        case 232230764:
                           var2 += Math.hypot(var6.b().getX() - var6.a().getX(), var6.b().getZ() - var6.a().getZ());
                           var4 = var6;
                           var5++;
                           var7 = 1549430388;
                           var7 = com.nnpg.aliceclient.access.b.r.ad(var7, -420460827);
                           continue label70;
                        case 232230765:
                        default:
                           if (O(var4, var6)) {
                              var7 = (1320796458) + 932298337 + (-2020864034);
                           } else {
                              var7 = -1738184577
                                 + -2055800833
                                 + (204965868)
                                 + (-473716991);
                           }
                           break;
                        case 232230766:
                           eH.n(10, -6, 1000);
                        case 232230761:
                           if (var6.a().equals(var4.b())) {
                              var7 = 3816766 ^ -1619085984 ^ -1835858122;
                           } else {
                              var7 = -1738184577;
                              var7 = com.nnpg.aliceclient.access.b.r.ab(var7, -1525203381);
                           }
                     }
                  }
               }
            case -801318976:
               return Double.longBitsToDouble(Long.parseUnsignedLong("fjasn5c43tovr", 32) ^ -456104726170246149L);
         }
      }
   }

   private static boolean O(sv var0, sv var1) {
      int var2 = -402079451;
      var2 = com.nnpg.aliceclient.access.b.r.dm(var2, 163522519);

      while (true) {
         int var10000;
         switch (var2) {
            case 151275634:
               var10000 = 1;
               var2 = Math.max(
                     (2054392769) * 973153975 * 352623165 - -2136714665,
                     305190097
                  )
                  ^ 14224464;
               break;
            case 151275635:
            default:
               if (Integer.signum(var0.b().getX() - var0.a().getX()) == Integer.signum(var1.b().getX() - var1.a().getX())) {
                  var2 = (1986945591 - (-987451831)) / (2)
                     ^ -778006143;
               } else {
                  var2 = 191324649;
                  var2 = com.nnpg.aliceclient.access.b.r.dk(var2, -1423368827);
               }
               continue;
            case 151275636:
               var10000 = 0;
               var2 = Math.max(
                     2054392769 * 973153975 * 352623165 - (-2136714665),
                     305190097
                  )
                  ^ 14224464;
               break;
            case 151275637:
               sC.q(6);
               jU.a();
               return (boolean)((int)1924885722L ^ true);
            case 151275638:
               if (Integer.signum(var0.b().getZ() - var0.a().getZ()) == Integer.signum(var1.b().getZ() - var1.a().getZ())) {
                  var2 = Math.max(1022576096 + (-1049612221), 1815191036)
                     + -1663915402;
               } else {
                  var2 = 191324649;
                  var2 = com.nnpg.aliceclient.access.b.r.dl(var2, -393552906);
               }
               continue;
         }

         switch (var2) {
            case 553965268:
            default:
               return (boolean)var10000;
            case 553965269:
               throw null;
         }
      }
   }

   public static float P(double var0, double var2, double var4, double var6) {
      return Q(var0, var2, var4, var6);
   }

   private static float Q(double var0, double var2, double var4, double var6) {
      int var29 = Math.max(1711430421 * (-1687301773), -1722294356)
         - (-1732365139)
         - (-662853935)
         + 1999881734;
      switch (var29) {
         case 1146354166:
            return Float.intBitsToFloat(1092616192);
         case 1146354167:
         default:
            double var8 = Math.hypot(var0, var2);
            float var10 = (float)Math.toDegrees(Math.atan2(-var0, var2));
            if (var8 < Double.longBitsToDouble(Long.parseUnsignedLong("aa0kpn0a2tojv", 32) ^ -7227609656039108622L)) {
               var29 = -184792127;
               var29 = com.nnpg.aliceclient.access.b.r.bo(var29, -1333223885);
            } else {
               var29 = 1944409359;
               var29 = com.nnpg.aliceclient.access.b.r.bn(var29, 709335105);
            }

            switch (var29) {
               case -1632543565:
               default:
                  return var10;
               case -1632543564:
                  double var11 = var0 / var8;
                  double var13 = var2 / var8;
                  double var15 = var4 * var11 + var6 * var13;
                  double var17 = var4 - var15 * var11;
                  double var19 = var6 - var15 * var13;
                  double var21 = Math.max(
                     Double.longBitsToDouble(Long.parseUnsignedLong("8fopm4h6u1qsm", 32) ^ -5173829336937481606L) - var15,
                     Double.longBitsToDouble(Long.parseUnsignedLong("8usgj8taj1adn", 32) ^ -5702811813613588435L)
                  );
                  double var23 = var11 * var21 - var17;
                  double var25 = var13 * var21 - var19;
                  float var27 = (float)Math.toDegrees(Math.atan2(-var23, var25));
                  float var28 = af(var10, var27) - var10;
                  return var10
                     + Math.max(Float.intBitsToFloat(-1036779520), Math.min(Float.intBitsToFloat(1110704128), var28));
               case -1632543563:
                  throw null;
            }
      }
   }

   private void R(MinecraftClient var1) {
      int var6 = 768494981 - 1210082095 + (1514428732) - -1038098351;
      switch (var6) {
         case 2110939970:
            Commands.get();
         case 2110939969:
         default:
            ClientPlayerEntity var2 = var1.player;
            int var3 = 0;
            Input var5 = var2.input;
            var6 = 1965877139 / (6) / 4
                  + 772984303
                  + 1908060899
               ^ 394239527;

            label47:
            while (true) {
               DelegatingInput var4;
               switch (var6) {
                  case -1278164506:
                     this.I = (boolean)(1);
                     this.J = S(var2.age);
                     return;
                  case -1278164505:
                     sZ.D();
                     var6 = (1341983190) + (932808370) - (1210855259);
                     continue;
                  case -1278164504:
                     if (var3 == 0) {
                        var6 = ((-2103075308) + (-846424409) ^ -309367275)
                           + (-166500549);
                     } else {
                        var6 = Math.max(-419423580, 1327376207) - (-1689426583);
                     }
                     continue;
                  case -1278164503:
                     this.W(var1);
                     this.C = var2;
                     this.D = var1.world;
                     this.B = new K(var2.input, this, var1);
                     var2.input = this.B;
                     var6 = Math.max(-419423580, 1327376207) - (-1689426583);
                     continue;
                  case -1278164502:
                  default:
                     if (var5 instanceof DelegatingInput) {
                        var6 = 1327825472;
                        var6 = com.nnpg.aliceclient.access.b.r.df(var6, 173488264);
                     } else {
                        var6 = 1163142430;
                        var6 = com.nnpg.aliceclient.access.b.r.de(var6, 878324978);
                     }
                     continue;
                  case -1278164501:
                     var4 = (DelegatingInput)var5;
                     if (var5 == this.B) {
                        var6 = -1165165202;
                        var6 = com.nnpg.aliceclient.access.b.r.dg(var6, 172181580);
                     } else {
                        var6 = ((-1346946065) + 1429722470) * -1068226199
                           + (-1969549039);
                     }
               }

               while (true) {
                  switch (var6) {
                     case 1247005166:
                        var5 = var4.delegate();
                        var6 = 1965877139;
                        var6 = com.nnpg.aliceclient.access.b.r.dj(var6, 1126329812);
                        continue label47;
                     case 1247005167:
                        var3 = 1;
                        var6 = 1163142430;
                        var6 = com.nnpg.aliceclient.access.b.r.di(var6, 1923950960);
                        continue label47;
                     case 1247005168:
                        GrimCombatCoordinator.sentUtilityItemCount();
                        bi.x(1);
                     case 1247005169:
                     default:
                        if (!var4.isDead()) {
                           var6 = -1104480016;
                           var6 = com.nnpg.aliceclient.access.b.r.dh(var6, -388092045);
                        } else {
                           var6 = ((-1346946065) + 1429722470) * (-1068226199)
                              + -1969549039;
                        }
                  }
               }
            }
      }
   }

   public static int S(int var0) {
      return var0 + 1;
   }

   public static boolean T(boolean var0, int var1, int var2) {
      int var3 = 673941768 / 2 - 1758875932;

      int var10000;
      label25:
      while (true) {
         switch (var3) {
            case -1421905051:
               var10000 = 0;
               var3 = 1192992793;
               var3 = com.nnpg.aliceclient.access.b.r.Q(var3, 2132772058);
               break label25;
            case -1421905050:
               uA.a();
               var3 = Math.max(1275319420 + (90064898) ^ -1827679250, -1870222615)
                  - (356758019);
               break;
            case -1421905049:
               if (var1 == var2) {
                  var3 = -191492076;
                  var3 = com.nnpg.aliceclient.access.b.r.P(var3, 1181152593);
               } else {
                  var3 = -268602712;
                  var3 = com.nnpg.aliceclient.access.b.r.O(var3, -1896041920);
               }
               break;
            case -1421905048:
            default:
               if (var0) {
                  var3 = ((261831734) - (1115619468))
                        / (4)
                        / (15)
                     - 1407675254;
               } else {
                  var3 = -268602712;
                  var3 = com.nnpg.aliceclient.access.b.r.N(var3, 352970307);
               }
               break;
            case -1421905047:
               var10000 = 1;
               var3 = Math.max(
                     (1192992793 + (-736814730)) * (406438115), -1231289752
                  )
                  + (-1016628261);
               break label25;
         }
      }

      switch (var3) {
         case 597575079:
            throw null;
         case 597575080:
         default:
            return (boolean)var10000;
      }
   }

   public void U(MinecraftClient var1) {
      int var2 = (-1172167714) + (559835751) - (-1342066239);

      while (true) {
         switch (var2) {
            case 729734275:
               this.H = (boolean)(0);
               return;
            case 729734277:
               if (this.C != null) {
                  var2 = (1717020391) - (97235796) ^ 1274359579;
               } else {
                  var2 = -697965539;
                  var2 = com.nnpg.aliceclient.access.b.r.dn(var2, -1773387325);
               }
               break;
            case 729734278:
               this.C.setYaw(this.F);
               var2 = Math.max(-697965539 ^ -1996781253, 1859105436)
                     * 1368729363
                  ^ 85121303;
               break;
            case 729734279:
               iC.y(
                  16,
                  8,
                  6,
                  -2,
                  2,
                  0
               );
               uj.a();
            case 729734276:
            default:
               if (this.H) {
                  var2 = Math.max((575855673) / (15), 1929700114)
                     ^ 1484406679;
               } else {
                  var2 = Math.max(-697965539 ^ -1996781253, 1859105436)
                        * 1368729363
                     ^ 85121303;
               }
               break;
            case 729734280:
               if (Float.compare(this.C.getYaw(), this.G) == 0) {
                  var2 = 1959795247;
                  var2 = com.nnpg.aliceclient.access.b.r.do(var2, 62650756);
               } else {
                  var2 = Math.max(-697965539 ^ -1996781253, 1859105436) * (1368729363)
                     ^ 85121303;
               }
         }
      }
   }

   private void V() {
      int var1 = 1530590343;
      var1 = com.nnpg.aliceclient.access.b.r.bc(var1, 1205302777);

      while (true) {
         switch (var1) {
            case -2104883593:
               throw null;
            case -2104883592:
               return;
            case -2104883591:
               this.B.a();
               var1 = ((-226001218) - -1749999273) / (8) / (3)
                  + 2126583786;
               break;
            case -2104883590:
            default:
               this.U(null);
               this.I = (boolean)(0);
               if (this.B != null) {
                  var1 = -1398018312;
                  var1 = com.nnpg.aliceclient.access.b.r.bb(var1, 1038490629);
               } else {
                  var1 = ((-226001218) - (-1749999273))
                        / 8
                        / (3)
                     + 2126583786;
               }
         }
      }
   }

   private void W(MinecraftClient var1) {
      int var3 = (2058817342 - -302237750 ^ -313649240)
            / 14
            / 10
         ^ 1597848689;

      label51:
      while (true) {
         switch (var3) {
            case 1603150541:
               DelegatingInput.spliceOut(this.C, this.B);
               var3 = -893955635;
               var3 = com.nnpg.aliceclient.access.b.r.em(var3, -2094020145);
               break;
            case 1603150542:
               ua.t(2, Float.intBitsToFloat(1065353216), -5);
            case 1603150544:
               this.V();
               if (this.B != null) {
                  var3 = (-1381990501) - (885057872) + (-1860163810) ^ 1450287012;
               } else {
                  var3 = (-893955635) + (974791932) ^ 1532974104;
               }
               break;
            case 1603150543:
               PlayerInput var2 = this.C.getLastPlayerInput();
               if (var2 == null) {
                  var3 = (Math.max(-1844721813, -1171186252) ^ 1742782816)
                        - 1750076470
                     ^ 705688142;
                  break;
               } else {
                  var3 = -942895177;
                  var3 = com.nnpg.aliceclient.access.b.r.ek(var3, -1047073047);

                  while (true) {
                     switch (var3) {
                        case -573356655:
                           this.ab.a(S(this.C.age));
                           var3 = -1844721813;
                           var3 = com.nnpg.aliceclient.access.b.r.el(var3, -677152439);
                           continue label51;
                        case -573356654:
                        default:
                           if (!var2.sneak()) {
                              var3 = (Math.max(-1844721813, -1171186252) ^ 1742782816)
                                    - (1750076470)
                                 ^ 705688142;
                              continue label51;
                           }

                           var3 = Math.max(-1353222401 ^ 296686948, -193621898)
                                 * 1223154567
                              - 1396600661
                              + 704877740;
                           break;
                        case -573356653:
                           throw null;
                     }
                  }
               }
            case 1603150545:
               this.B = null;
               this.C = null;
               this.D = null;
               return;
            case 1603150546:
               if (var1.player == this.C) {
                  var3 = (-275669702) / 4 ^ -1536539264;
               } else {
                  var3 = -1844721813;
                  var3 = com.nnpg.aliceclient.access.b.r.ej(var3, 1313930528);
               }
               break;
            case 1603150547:
            default:
               if (this.B != null) {
                  var3 = (733036035 * -486259905 ^ 1794312099)
                     + -808574811
                     - (508955119);
               } else {
                  var3 = (Math.max(-1844721813, -1171186252) ^ 1742782816)
                        - 1750076470
                     ^ 705688142;
               }
               break;
            case 1603150548:
               if (var1 != null) {
                  var3 = Math.max((-1021745752) / (15), -2129381689)
                     + (1671266929);
               } else {
                  var3 = (Math.max(-1844721813, -1171186252) ^ 1742782816)
                        - 1750076470
                     ^ 705688142;
               }
         }
      }
   }

   public String X(MinecraftClient var1) {
      int var6 = -1014624671 + -676389438 + -901988581;
      StringBuilder var2;
      switch (var6) {
         case 1701964607:
            uw.n(
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1092616192),
               Float.intBitsToFloat(1056964608),
               0
            );
         case 1701964606:
         default:
            var2 = new StringBuilder();
            if (var1 != null) {
               var6 = Math.max(
                     (1365188632) * 301030205 / (16), -529016548
                  )
                  - 816457826;
            } else {
               var6 = 1796013965;
               var6 = com.nnpg.aliceclient.access.b.r.ck(var6, 1997012906);
            }
      }

      while (true) {
         Input var10000;
         switch (var6) {
            case -813659530:
               var10000 = null;
               var6 = -1077115826;
               var6 = com.nnpg.aliceclient.access.b.r.cm(var6, -491658659);
               break;
            case -813659529:
               throw null;
            case -813659528:
               var10000 = var1.player.input;
               var6 = -1077115826;
               var6 = com.nnpg.aliceclient.access.b.r.cn(var6, 917818745);
               break;
            case -813659527:
            default:
               if (var1.player == null) {
                  var6 = 1796013965 / (5) - 1172862323;
               } else {
                  var6 = 2145171798;
                  var6 = com.nnpg.aliceclient.access.b.r.cl(var6, 1831685688);
               }
               continue;
         }

         switch (var6) {
            case -1430127919:
            default:
               Input var3 = var10000;
               int var4 = 0;
               var6 = Math.max(
                     (-1856207549) - (1010088884) - 1727804310 + -1227063534,
                     -1003048278
                  )
                  ^ 1959818988;

               while (true) {
                  switch (var6) {
                     case -1327053761:
                        DelegatingInput var5 = (DelegatingInput)var3;
                        var10000 = var5.delegate();
                        var6 = -217364121 / 14 + 65808751;
                        break;
                     case -1327053760:
                        throw null;
                     case -1327053759:
                        var2.append((char)(62));
                        var6 = -1561534151 / (16) / (15)
                           - 1167192140
                           + -153355224;
                        continue;
                     case -1327053758:
                        StringBuilder var30 = new StringBuilder()
                           .append("status=")
                           .append(this.t)
                           .append(" index=")
                           .append(this.s)
                           .append("/")
                           .append(this.r.size())
                           .append(" failure=")
                           .append(this.ah)
                           .append(" edge=");
                        if (this.s < this.r.size()) {
                           var6 = 1988318471 ^ 1880704736 ^ -1684673932;
                        } else {
                           var6 = (
                                 (796617784) / 13 + (-1719945779)
                                    ^ -160714700
                              )
                              + 835120001;
                        }

                        String var32;
                        label113:
                        while (true) {
                           sv var10001;
                           switch (var6) {
                              case -1659897455:
                                 bN.a();
                                 uK.c(14);
                                 var6 = (557385445 ^ -1999249360 ^ 361827732)
                                    - (-727653428);
                                 continue;
                              case -1659897454:
                                 var32 = "";
                                 var6 = 786968881;
                                 var6 = com.nnpg.aliceclient.access.b.r.ct(var6, 1863353302);
                                 break label113;
                              case -1659897453:
                              default:
                                 var10001 = this.r.get(this.s);
                                 var6 = 454658680;
                                 var6 = com.nnpg.aliceclient.access.b.r.cp(var6, 707690457);
                                 break;
                              case -1659897452:
                                 StringBuilder var31 = new StringBuilder().append(" pos=").append(var1.player.getEntityPos()).append(" effective=");
                                 if (var1.player.input == null) {
                                    var6 = 1187606747;
                                    var6 = com.nnpg.aliceclient.access.b.r.cv(var6, -1583662544);
                                 } else {
                                    var6 = -1044165146;
                                    var6 = com.nnpg.aliceclient.access.b.r.cu(var6, 10513845);
                                 }

                                 Object var10002;
                                 switch (var6) {
                                    case 1848396541:
                                    default:
                                       var10002 = "none";
                                       var6 = (1337100930) / (12) / 13 + -1754512546;
                                       break;
                                    case 1848396542:
                                       throw null;
                                    case 1848396543:
                                       var10002 = var1.player.input.playerInput;
                                       var6 = (1337100930) / 12 / 13
                                          + -1754512546;
                                 }

                                 switch (var6) {
                                    case -1745941388:
                                       throw null;
                                    case -1745941387:
                                    default:
                                       var32 = var31.append(var10002).toString();
                                       var6 = 786968881;
                                       var6 = com.nnpg.aliceclient.access.b.r.cw(var6, 176072332);
                                       break label113;
                                 }
                              case -1659897451:
                                 var10001 = null;
                                 var6 = 454658680;
                                 var6 = com.nnpg.aliceclient.access.b.r.cq(var6, -1736360625);
                                 break;
                              case -1659897450:
                                 if (var1.player == null) {
                                    var6 = -2033923919;
                                    var6 = com.nnpg.aliceclient.access.b.r.cs(var6, 1551148120);
                                 } else {
                                    var6 = Math.max(Math.max(-1262706351, -1078254270), -610286418)
                                       + (421537422)
                                       + -1471148456;
                                 }
                                 continue;
                           }

                           switch (var6) {
                              case -831540094:
                                 ar.c(
                                    Float.intBitsToFloat(-1090519040),
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1065353216),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8v60tr6mgh6qv", 32) ^ 3488070732146580319L),
                                    (boolean)(0),
                                    (boolean)(1)
                                 );
                                 return "false";
                              case -831540093:
                           }

                           var30 = var30.append(var10001)
                              .append(" inputTicks=")
                              .append(this.K)
                              .append(" yielded=")
                              .append(this.Y)
                              .append(" held=")
                              .append(this.aa)
                              .append(" settledArrivals=")
                              .append(this.ag)
                              .append(" stalled=")
                              .append(this.w)
                              .append(" paused=")
                              .append(this.O)
                              .append(" ready=")
                              .append(this.I)
                              .append(" chain=")
                              .append(var2);
                           if (var1 != null) {
                              var6 = -567969011 / 6
                                 - -839692057
                                 - (-1890039290);
                           } else {
                              var6 = -2033923919;
                              var6 = com.nnpg.aliceclient.access.b.r.cr(var6, -1798464391);
                           }
                        }

                        switch (var6) {
                           case 1974308619:
                              ua.i(0, Float.intBitsToFloat(1073741824));
                              nf.g(
                                 (boolean)(0),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1lqamk6i30jrd", 32) ^ 2673263106065452909L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("356oi6i5bj67a", 32) ^ -8256485474978653974L)
                              );
                           case 1974308618:
                           default:
                              return var30.append(var32).toString();
                        }
                     case -1327053757:
                        var10000 = null;
                        var6 = -217364121;
                        var6 = com.nnpg.aliceclient.access.b.r.co(var6, 1718763279);
                        break;
                     case -1327053756:
                        var2.append(var3.getClass().getSimpleName());
                        if (var3 instanceof DelegatingInput) {
                           var6 = -1705937937 * 1327474431
                              - -1881557762
                              - (310377428);
                        } else {
                           var6 = 1374701032 / 14 / 13 - 1334607059;
                        }
                        continue;
                     case -1327053755:
                        if (var4 < 8) {
                           var6 = Math.max(902537865, -1157359462)
                              ^ 696253487
                              ^ -1181874435
                              ^ 366779420;
                        } else {
                           var6 = Math.max(
                                    -376255054 + 204476006,
                                    -775098968
                                 )
                                 / 9
                              ^ 1312425826;
                        }
                        continue;
                     case -1327053754:
                     default:
                        if (var3 != null) {
                           var6 = ((56384143) + 703282181) / 15
                              - 1377698176;
                        } else {
                           var6 = Math.max(
                                    -376255054 + 204476006,
                                    -775098968
                                 )
                                 / (9)
                              ^ 1312425826;
                        }
                        continue;
                     case -1327053753:
                        if (var4 > 0) {
                           var6 = (-1696048041) * -1783672253 ^ 171691140;
                        } else {
                           var6 = -1561534151
                                 / (16)
                                 / (15)
                              - 1167192140
                              + (-153355224);
                        }
                        continue;
                  }

                  switch (var6) {
                     case 50282743:
                     default:
                        var3 = var10000;
                        var4++;
                        var6 = Math.max(
                              (-1856207549) - 1010088884 - 1727804310 + -1227063534,
                              -1003048278
                           )
                           ^ 1959818988;
                        break;
                     case 50282744:
                        throw null;
                  }
               }
            case -1430127918:
               rg.a();
               NoSlowBridge.crouchSlowdownSkipped();
               return "value";
         }
      }
   }

   private boolean Y(MinecraftClient var1) {
      int var4 = 594453061;
      var4 = com.nnpg.aliceclient.access.b.r.aB(var4, -465469348);

      while (true) {
         switch (var4) {
            case -342908371:
               if (var1.player != null) {
                  var4 = Math.max(
                        Math.max(-1637923930 ^ -1210064188, -714271988),
                        460292459
                     )
                     ^ -1039203497;
               } else {
                  var4 = -886899207;
                  var4 = com.nnpg.aliceclient.access.b.r.ax(var4, 976081571);
               }
               break;
            case -342908370:
            default:
               if (this.ac > 0) {
                  var4 = 1434704987;
                  var4 = com.nnpg.aliceclient.access.b.r.at(var4, -537865852);
               } else {
                  var4 = -886899207;
                  var4 = com.nnpg.aliceclient.access.b.r.as(var4, 1570014036);
               }
               break;
            case -342908369:
               if (var1.player.isTouchingWater()) {
                  var4 = -886899207;
                  var4 = com.nnpg.aliceclient.access.b.r.aA(var4, -1437293358);
               } else {
                  var4 = -981462597;
                  var4 = com.nnpg.aliceclient.access.b.r.az(var4, 361845369);
               }
               break;
            case -342908368:
               return (boolean)((int)535293222L ^ true);
            case -342908367:
               sv var2 = this.h();
               if (var2 != null) {
                  var4 = ((-1969464959) * 1092614091 - 267541677 - -159029644)
                        / 9
                     - 1272887122;
               } else {
                  var4 = Math.max(-620533686, -1079666250) / (10)
                     + -458118962
                     - 593348159;
               }

               while (true) {
                  switch (var4) {
                     case -1113520491:
                        sC.N();
                     case -1113520490:
                     default:
                        if (var2.c() != com.nnpg.aliceclient.access.b.b.a) {
                           var4 = Math.max(-620533686, -1079666250) / 10
                              + (-458118962)
                              - 593348159;
                        } else {
                           var4 = ((2058395751) + -1389641057) / 6 * (-686356611)
                                 - -1840255953
                              ^ -1497652664;
                        }
                        break;
                     case -1113520489:
                        return (boolean)((int)-502177047L ^ true);
                     case -1113520488:
                        boolean var10000;
                        try {
                           var10000 = this.ae.getAsBoolean();
                        } catch (RuntimeException var5) {
                           var4 = Math.max((713520555) * (1058628689) / 7, -984523042)
                              ^ -959853188;
                           switch (var4) {
                              case 992435760:
                                 SafeWalkBridge.beginAutoJump();
                                 return (boolean)bX.i(Long.parseUnsignedLong("5hiuoq1uamf15", 32) ^ 6398446085566315557L);
                              case 992435761:
                              default:
                                 ReportOnce.report("AutoBuild NavExecutor carriesPlacementLook", var5);
                                 return (boolean)((int)-1966963198L ^ true);
                           }
                        }

                        var4 = (385304023) + (1231938188) + (-1387110594);
                        switch (var4) {
                           case 230131618:
                              ha.b(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f7scg39a9qlam", 32) ^ 5476817064622380374L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cuoo0so4plduu", 32) ^ -1111543695026767906L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f36qkv52uq4q3", 32) ^ -3572668449791601853L)
                              );
                              ua.t(-1, Float.intBitsToFloat(-1082130432), 100);
                           case 230131617:
                           default:
                              return var10000;
                        }
                  }
               }
            case -342908366:
               return (boolean)(0);
            case -342908365:
               if (!this.M) {
                  var4 = -2111203099;
                  var4 = com.nnpg.aliceclient.access.b.r.av(var4, 135895967);
               } else {
                  var4 = -886899207;
                  var4 = com.nnpg.aliceclient.access.b.r.au(var4, -943513052);
               }
               break;
            case -342908364:
               if (!this.N) {
                  var4 = -1476050260;
                  var4 = com.nnpg.aliceclient.access.b.r.aw(var4, 241567174);
               } else {
                  var4 = Math.max(
                        Math.max(-886899207, 2009188824)
                           + 273027455
                           + -557908443,
                        -1426155740
                     )
                     ^ -1924564148;
               }
               break;
            case -342908363:
               if (var1.player.isOnGround()) {
                  var4 = 642704133;
                  var4 = com.nnpg.aliceclient.access.b.r.ay(var4, 1984640708);
               } else {
                  var4 = Math.max(
                        Math.max(-886899207, 2009188824)
                           + (273027455)
                           + -557908443,
                        -1426155740
                     )
                     ^ -1924564148;
               }
         }
      }
   }

   public static int[] Z(float var0, int var1, int var2, float var3) {
      int var8 = (-140017519 - 1774137956) * 1510873527 + (-1211696299)
         ^ -1297891363;

      while (true) {
         switch (var8) {
            case 1112341853:
            default:
               if (var1 == 0) {
                  var8 = -228203963;
                  var8 = com.nnpg.aliceclient.access.b.r.aD(var8, 1013664574);
               } else {
                  var8 = 419855641;
                  var8 = com.nnpg.aliceclient.access.b.r.aC(var8, -1023175314);
               }
               break;
            case 1112341854:
               double var4 = var0 + Math.toDegrees(Math.atan2(-var2, var1));
               double var6 = (
                        (var4 - var3) % Double.longBitsToDouble(Long.parseUnsignedLong("e7c3o2b1u2sre", 32) ^ -6645351440659156114L)
                           + Double.longBitsToDouble(Long.parseUnsignedLong("8d13141e3nlup", 32) ^ -4178072578306615335L)
                     )
                     % Double.longBitsToDouble(Long.parseUnsignedLong("8vv5v75c6gulp", 32) ^ -3491909045543470407L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("5igib0u9it3em", 32) ^ 1811796183504293334L);

               int[] var26;

               switch (switch (switch (Math.floorMod(
                  (int)Math.round(var6 / Double.longBitsToDouble(Long.parseUnsignedLong("7caubb83p6ogn", 32) ^ 3921873700555809303L)), 8
               )) {
                  case 0 -> {
                     var8 = -523329284;
                     yield com.nnpg.aliceclient.access.b.r.aE(var8, 1680001856);
                  }
                  case 1 -> Math.max(1035713440, -552289859) ^ -1905802112;
                  case 2 -> {
                     var8 = 1828434870;
                     yield com.nnpg.aliceclient.access.b.r.aF(var8, -1554203476);
                  }
                  case 3 -> {
                     var8 = -813472203;
                     yield com.nnpg.aliceclient.access.b.r.aG(var8, -1556124981);
                  }
                  case 4 -> {
                     var8 = 405257599;
                     yield com.nnpg.aliceclient.access.b.r.aH(var8, -1271983428);
                  }
                  case 5 -> {
                     var8 = 488359799;
                     yield com.nnpg.aliceclient.access.b.r.aI(var8, -530000802);
                  }
                  case 6 -> {
                     var8 = -1343047878;
                     yield com.nnpg.aliceclient.access.b.r.aJ(var8, -13747920);
                  }
                  default -> (-988968890) * (386000509) + (-2121527051);
               }) {
                  case -1277395171 -> {
                     var26 = new int[2];
                     var26[0] = 0;
                     var26[1] = -1;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aM(var8, 814796120);
                  }
                  default -> {
                     var26 = new int[2];
                     var26[0] = 1;
                     var26[1] = 0;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aK(var8, 1842321894);
                  }
                  case -1277395169 -> {
                     var26 = new int[2];
                     var26[0] = 0;
                     var26[1] = 1;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aP(var8, 574673854);
                  }
                  case -1277395168 -> {
                     var26 = new int[2];
                     var26[0] = 1;
                     var26[1] = -1;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aL(var8, -3920820);
                  }
                  case -1277395167 -> {
                     var26 = new int[2];
                     var26[0] = -1;
                     var26[1] = 1;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aO(var8, -1360912614);
                  }
                  case -1277395166 -> throw null;
                  case -1277395165 -> {
                     var26 = new int[2];
                     var26[0] = 1;
                     var26[1] = 1;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aQ(var8, 197005374);
                  }
                  case -1277395164 -> {
                     var26 = new int[2];
                     var26[0] = -1;
                     var26[1] = -1;
                     yield (-1497648189) * (190330675) + -2121741186;
                  }
                  case -1277395163 -> {
                     var26 = new int[2];
                     var26[0] = -1;
                     var26[1] = 0;
                     var8 = -1497648189;
                     yield com.nnpg.aliceclient.access.b.r.aN(var8, -282539635);
                  }
               }) {
                  case 949256534:
                     return new int[0];
                  case 949256535:
                  default:
                     return var26;
               }
            case 1112341855:
               hu.a(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1073741824));
               iO.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f00b473m8sqgn", 32) ^ -1152529833980433897L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fsr37hutkl4bq", 32) ^ -4500108060629757574L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1s4mqa25ja3ko", 32) ^ 2441753987455979160L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9hf2sm58jqm6", 32) ^ -5420677100970841402L)
               );
            case 1112341852:
               int[] var10000 = new int[2];
               var10000[0] = 0;
               var10000[1] = 0;
               return var10000;
            case 1112341856:
               if (var2 == 0) {
                  var8 = (-1086505252 - -463671877 ^ 1575965710 ^ 1150795178)
                     - (-1263815628)
                     + 861927691;
               } else {
                  var8 = 419855641
                     - -1871598809
                     - 687230708
                     - (175870693)
                     - (316011195);
               }
         }
      }
   }

   private boolean aa(MinecraftClient var1) {
      int var3 = Math.max(358499612, -125546288)
         + 1332706823
         - (1427298791)
         + (-1389181485);

      while (true) {
         switch (var3) {
            case -1125273841:
            default:
               if (!this.R) {
                  var3 = (
                        Math.max(
                              Math.max(-1521543085, 71434163) ^ 823808727,
                              -292436418
                           )
                           ^ 1446379705
                     )
                     + (1501561140);
               } else {
                  var3 = -2046559883;
                  var3 = com.nnpg.aliceclient.access.b.r.n(var3, -809328302);
               }
               break;
            case -1125273840:
               tk.w(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8cqg46vl68kka", 32) ^ -4149499468466335094L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dkkp0mn9m7omi", 32) ^ -1895135052885138734L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bf3fgskf4i5tk", 32) ^ -600121258477545548L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1t5aduj5f11lo", 32) ^ 6826135373982238392L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a9r3v4d6lv6em", 32) ^ -7269795908884129322L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8vokq0id2jqdo", 32) ^ -3474920717912774216L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d883ahtt5habc", 32) ^ -1459049114802542228L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5memgcvbppa2q", 32) ^ 6573795750518237274L)
               );
               return (boolean)ey.p(9);
            case -1125273839:
               if (var1.player != null) {
                  var3 = (-1740406901) + 514908679 ^ 169463425;
               } else {
                  var3 = (-2046559883) * (-1305090317) * -161592009 * (823867065)
                     ^ 1604825637;
               }
               break;
            case -1125273838:
               sv var2 = this.h();
               if (var2 != null) {
                  var3 = (-1404188064 + -64268013 ^ 1336379289)
                     - (176905540)
                     + (-1277956204);
               } else {
                  var3 = (-1596802325) + -858244362 ^ -57818401;
               }

               int var10000;
               label48:
               while (true) {
                  switch (var3) {
                     case -1859700934:
                     default:
                        if (var2.c() != com.nnpg.aliceclient.access.b.b.d) {
                           var3 = (Math.max(1501374363, -1572236675) ^ -1102910482)
                              - (1444451641);
                        } else {
                           var3 = 420725186;
                           var3 = com.nnpg.aliceclient.access.b.r.p(var3, 1337069064);
                        }
                        break;
                     case -1859700932:
                        if (var2.c() == com.nnpg.aliceclient.access.b.b.b) {
                           var3 = 420725186;
                           var3 = com.nnpg.aliceclient.access.b.r.q(var3, 78505205);
                        } else {
                           var3 = (-1596802325) + (-858244362) ^ -57818401;
                        }
                        break;
                     case -1859700931:
                        SafeWalkBridge.beginAutoJump();
                     case -1859700933:
                        var10000 = 1;
                        var3 = 518066974;
                        var3 = com.nnpg.aliceclient.access.b.r.r(var3, 15707751);
                        break label48;
                     case -1859700930:
                        var10000 = 0;
                        var3 = (-2008407367 + (-292617994))
                              / (11)
                           + -857548046;
                        break label48;
                  }
               }

               switch (var3) {
                  case -676280599:
                     throw null;
                  case -676280598:
                  default:
                     return (boolean)var10000;
               }
            case -1125273837:
               if (!var1.player.isOnGround()) {
                  var3 = (-2046559883) * (-1305090317) * -161592009 * (823867065)
                     ^ 1604825637;
               } else {
                  var3 = 1992790977;
                  var3 = com.nnpg.aliceclient.access.b.r.o(var3, 1267564751);
               }
               break;
            case -1125273836:
               return (boolean)((int)-1144670416L ^ true);
         }
      }
   }

   public static boolean ab(sv var0, sv var1) {
      int var6 = (2121050131) / 9 + (1586266823) - -1872804303;

      while (true) {
         switch (var6) {
            case -600223938:
               if (var1.c() != com.nnpg.aliceclient.access.b.b.a) {
                  var6 = Math.max(59950659, -148421934) ^ -542406400;
               } else {
                  var6 = (-1839054643) / 2 - -809367448 ^ 626415806;
               }
               break;
            case -600223937:
               GrimCombatCoordinator.pp$2ef9c39d$managedSlotSendInProgress();
               aG.f(Long.parseUnsignedLong("3sj0mtt0q2vhv", 32) ^ 4488988145435639359L, Long.parseUnsignedLong("76td454i8pafl", 32) ^ 8319736383250672119L);
               var6 = -126483207;
               var6 = com.nnpg.aliceclient.access.b.r.bd(var6, -612461404);
               break;
            case -600223936:
               if (var1 != null) {
                  var6 = 1807978305;
                  var6 = com.nnpg.aliceclient.access.b.r.bf(var6, -886971573);
               } else {
                  var6 = Math.max(59950659, -148421934) ^ -542406400;
               }
               break;
            case -600223935:
               BlockPos var2 = var0.a();
               BlockPos var3 = var0.b();
               BlockPos var4 = var1.a();
               BlockPos var5 = var1.b();
               if (var3.getY() == var5.getY()) {
                  var6 = -2046377317 + 1014615724
                     ^ -274402049
                     ^ -1339426404
                     ^ -1262589417;
               } else {
                  var6 = (-487644831) + 1325715639 ^ 406848557;
               }

               int var10000;
               label53:
               while (true) {
                  switch (var6) {
                     case 699659826:
                        if (var3.getZ() - var2.getZ() == var5.getZ() - var4.getZ()) {
                           var6 = Math.max((1620913219) / (15), -654976368)
                              ^ 801314533;
                        } else {
                           var6 = (-487644831) + (1325715639) ^ 406848557;
                        }
                        break;
                     case 699659827:
                     default:
                        if (var2.getY() == var3.getY()) {
                           var6 = (1239267636) / 13 ^ 740126241;
                        } else {
                           var6 = -487644831;
                           var6 = com.nnpg.aliceclient.access.b.r.bg(var6, -404419308);
                        }
                        break;
                     case 699659828:
                        var10000 = 1;
                        var6 = 1607765724 - (660439653) ^ 1975636962;
                        break label53;
                     case 699659830:
                        if (var3.getX() - var2.getX() == var5.getX() - var4.getX()) {
                           var6 = 423593396;
                           var6 = com.nnpg.aliceclient.access.b.r.bi(var6, 1936047766);
                        } else {
                           var6 = -487644831;
                           var6 = com.nnpg.aliceclient.access.b.r.bh(var6, 337621694);
                        }
                        break;
                     case 699659831:
                        tr.b();
                     case 699659829:
                        var10000 = 0;
                        var6 = 1607765724;
                        var6 = com.nnpg.aliceclient.access.b.r.bj(var6, 84853912);
                        break label53;
                  }
               }

               switch (var6) {
                  case 1303830421:
                  default:
                     return (boolean)var10000;
                  case 1303830422:
                     return (boolean)BetterChatBridge.chatLimit(8);
               }
            case -600223934:
            default:
               if (var0 != null) {
                  var6 = -812747121;
                  var6 = com.nnpg.aliceclient.access.b.r.be(var6, -1920417357);
               } else {
                  var6 = Math.max(59950659, -148421934) ^ -542406400;
               }
               break;
            case -600223933:
               return (boolean)(0);
         }
      }
   }

   public static boolean ac(double var0, double var2, boolean var4, boolean var5) {
      int var6 = Math.max(461949526, -1901920834) + -1135160783;

      while (true) {
         int var10000;
         switch (var6) {
            case -673211260:
               var10000 = 1;
               var6 = (202337496) * (1103208389) ^ 640672437;
               break;
            case -673211259:
               if (var5) {
                  var6 = 1754963018;
                  var6 = com.nnpg.aliceclient.access.b.r.cg(var6, -2068014548);
               } else {
                  var6 = Math.max(-2059390989 - (-1486706685), 1693685887)
                        / 11
                     + -827182702;
               }
               continue;
            case -673211258:
               var10000 = 0;
               var6 = 202337496;
               var6 = com.nnpg.aliceclient.access.b.r.cj(var6, 1350680245);
               break;
            case -673211257:
            default:
               if (var4) {
                  var6 = -313045369 / (16)
                     - (653645924);
               } else {
                  var6 = Math.max(-2059390989 - -1486706685, 1693685887)
                        / (11)
                     + -827182702;
               }
               continue;
            case -673211256:
               if (var0 < Double.longBitsToDouble(Long.parseUnsignedLong("bama2lb3mci0m", 32) ^ -8438023307287804083L)) {
                  var6 = -1825663695;
                  var6 = com.nnpg.aliceclient.access.b.r.ci(var6, 278445681);
               } else {
                  var6 = -2059390989;
                  var6 = com.nnpg.aliceclient.access.b.r.ch(var6, -225365663);
               }
               continue;
            case -673211255:
               throw null;
            case -673211254:
               if (Math.abs(var2) < Double.longBitsToDouble(Long.parseUnsignedLong("dkgrco2d0br8e", 32) ^ -1900413542629712323L)) {
                  var6 = -627700248 + -45511012;
               } else {
                  var6 = Math.max(-2059390989 - -1486706685, 1693685887)
                        / (11)
                     + -827182702;
               }
               continue;
         }

         switch (var6) {
            case -444659571:
            default:
               return (boolean)var10000;
            case -444659570:
               throw null;
         }
      }
   }

   public static boolean ad(Vec3d var0, BlockPos var1) {
      int var2 = -1458885541;
      var2 = com.nnpg.aliceclient.access.b.r.ei(var2, 68278166);

      while (true) {
         int var10000;
         switch (var2) {
            case 1481784247:
               var10000 = 0;
               var2 = (-1170385152 - (-145119932) ^ 308753029)
                  - -1196204851;
               break;
            case 1481784248:
               VisualBridge.chatRestyled();
               return (boolean)(0);
            case 1481784249:
               if ((int)Math.floor(var0.z) == var1.getZ()) {
                  var2 = -1984555947;
                  var2 = com.nnpg.aliceclient.access.b.r.eg(var2, 1469931640);
               } else {
                  var2 = 65869290 ^ -1868494872 ^ -887215691;
               }
               continue;
            case 1481784250:
            default:
               if ((int)Math.floor(var0.x) == var1.getX()) {
                  var2 = -510081804;
                  var2 = com.nnpg.aliceclient.access.b.r.ef(var2, 1990572446);
               } else {
                  var2 = 65869290 ^ -1868494872 ^ -887215691;
               }
               continue;
            case 1481784251:
               if ((int)Math.floor(var0.y + Double.longBitsToDouble(Long.parseUnsignedLong("a0ln14jmsjp6k", 32) ^ -6938110627193166636L)) == var1.getY()) {
                  var2 = 1306145219;
                  var2 = com.nnpg.aliceclient.access.b.r.eh(var2, -346103417);
               } else {
                  var2 = 65869290 ^ -1868494872 ^ -887215691;
               }
               continue;
            case 1481784252:
               var10000 = 1;
               var2 = (-1170385152 - -145119932 ^ 308753029)
                  - (-1196204851);
         }

         switch (var2) {
            case 399582827:
               return (boolean)com.nnpg.aliceclient.access.b.t.q(
                  Double.longBitsToDouble(Long.parseUnsignedLong("2rhgs676eq292", 32) ^ 1312267341642139938L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6q8gv1c8km0d", 32) ^ 245746313491798029L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("485kla5st82td", 32) ^ -295384548377359443L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1o43h5sh5dena", 32) ^ 2022240679942863594L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1j38al871qeku", 32) ^ 1841139548161915550L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("45hg6d395lne2", 32) ^ -9014510556859933246L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("571284fmcte4o", 32) ^ -1408421464326096744L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("enoai1hravfa9", 32) ^ -1449787391552275127L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("98i9unpqv0tlo", 32) ^ 3150618402065774264L)
               );
            case 399582828:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static int ae(String var0) {
      int var3 = 1631041891;
      var3 = com.nnpg.aliceclient.access.b.r.bW(var3, -1217514828);

      while (true) {
         switch (var3) {
            case 439934095:
               return 20;
            case 439934096:
               String var1 = var0;
               int var2 = -1;
               switch (var1.hashCode()) {
                  case -2036486668:
                     var3 = 1275487600 * (-539029007) / (6) / (11)
                        - (-1043756003);
                     break;
                  case -829407239:
                     var3 = Math.max(-1148923936, -1935862643) + -2107544194;
                     break;
                  case -165411017:
                     var3 = 180606883 + -1194570824 - -2052463105;
                     break;
                  case 751458973:
                     var3 = -1181689912;
                     var3 = com.nnpg.aliceclient.access.b.r.br(var3, 1005284698);
                     break;
                  case 878108806:
                     var3 = -233934636 / (7) / 3
                           - (922512591)
                        ^ -171989557;
                     break;
                  case 1011936822:
                     var3 = -613977097;
                     var3 = com.nnpg.aliceclient.access.b.r.bs(var3, 586003456);
                     break;
                  case 1342509718:
                     var3 = -355018027 * (2072443007) * 2030651303 - (364007466);
                     break;
                  case 1539433933:
                     var3 = -191386280;
                     var3 = com.nnpg.aliceclient.access.b.r.bt(var3, -955112562);
                     break;
                  case 1770051003:
                     var3 = (1241964382) * (1033760677) * (-1852708215) ^ -107065306;
                     break;
                  case 1893891313:
                     var3 = -260673462;
                     var3 = com.nnpg.aliceclient.access.b.r.bu(var3, -2082768076);
                     break;
                  default:
                     var3 = -1363522760;
                     var3 = com.nnpg.aliceclient.access.b.r.bv(var3, -966018508);
               }

               int var10000;
               label123:
               while (true) {
                  switch (var3) {
                     case 1038499147:
                        if (var1.equals("missing-live-launch")) {
                           var3 = (2113023243) - (1459729044) + (385204973);
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bB(var3, -1415265805);
                        }
                        break;
                     case 1038499148:
                        wa.c(Long.parseUnsignedLong("1k76qsj1jbh9t", 32) ^ -1881619420396504377L);
                     case 1038499155:
                        var2 = 2;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.by(var3, -508189821);
                        break;
                     case 1038499149:
                        var2 = 9;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bL(var3, -715115164);
                        break;
                     case 1038499150:
                        switch (var2) {
                           case 0:
                              var3 = -407599907;
                              var3 = com.nnpg.aliceclient.access.b.r.bM(var3, 1738154689);
                              continue;
                           case 1:
                              var3 = (
                                    Math.max(-407599907, -563071521) + (-1727020358)
                                       ^ -2048592407
                                 )
                                 + 952470239;
                              continue;
                           case 2:
                              var3 = (
                                    Math.max(-407599907, -563071521) + (-1727020358)
                                       ^ -2048592407
                                 )
                                 + (952470239);
                              continue;
                           case 3:
                              var3 = (
                                    Math.max(-407599907, -563071521) + -1727020358
                                       ^ -2048592407
                                 )
                                 + 952470239;
                              continue;
                           case 4:
                              var3 = (
                                    Math.max(-407599907, -563071521) + (-1727020358)
                                       ^ -2048592407
                                 )
                                 + (952470239);
                              continue;
                           case 5:
                              var3 = 1164200720;
                              var3 = com.nnpg.aliceclient.access.b.r.bN(var3, 121085306);
                              continue;
                           case 6:
                              var3 = 1164200720;
                              var3 = com.nnpg.aliceclient.access.b.r.bO(var3, 1495734053);
                              continue;
                           case 7:
                              var3 = -399777648;
                              var3 = com.nnpg.aliceclient.access.b.r.bP(var3, 1726849499);
                              continue;
                           case 8:
                              var3 = (Math.max(-928991732, 1807287582) - (532432629))
                                    * -1353463331
                                 + 918855956
                                 + (1314406875);
                              continue;
                           case 9:
                              var3 = -233132250;
                              var3 = com.nnpg.aliceclient.access.b.r.bQ(var3, -313482545);
                              continue;
                           default:
                              var3 = -1767865999;
                              var3 = com.nnpg.aliceclient.access.b.r.bR(var3, 1575571553);
                              continue;
                        }
                     case 1038499151:
                        if (var1.equals("blocked-takeoff-envelope")) {
                           var3 = (-461227545) / (6) - -1115370412;
                        } else {
                           var3 = -1363522760 * (79645703)
                              - 994252137
                              - -1378297376
                              + (315457039);
                        }
                        break;
                     case 1038499152:
                        var2 = 6;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bG(var3, -1982444011);
                        break;
                     case 1038499153:
                        var10000 = 200;
                        var3 = 378210177;
                        var3 = com.nnpg.aliceclient.access.b.r.bT(var3, -288759249);
                        break label123;
                     case 1038499154:
                        if (var1.equals("scaffold-failed")) {
                           var3 = -2028187743;
                           var3 = com.nnpg.aliceclient.access.b.r.bF(var3, 1822051396);
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bE(var3, -796125243);
                        }
                        break;
                     case 1038499156:
                        var10000 = 200;
                        var3 = (
                              Math.max((378210177) * -955147517, 241800515) - (-1483423646)
                                 ^ -1367129920
                           )
                           + (300413781);
                        break label123;
                     case 1038499157:
                        var2 = 0;
                        var3 = -1363522760 * 79645703
                           - 994252137
                           - -1378297376
                           + (315457039);
                        break;
                     case 1038499158:
                        var2 = 5;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bD(var3, 809829234);
                        break;
                     case 1038499159:
                        if (var1.equals("fall-health-refused")) {
                           var3 = -769717281 - -1808216441;
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bJ(var3, -1501122708);
                        }
                        break;
                     case 1038499160:
                        var2 = 8;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bK(var3, -196113428);
                        break;
                     case 1038499161:
                        var2 = 1;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bx(var3, -2122996544);
                        break;
                     case 1038499162:
                        if (var1.equals("jump-trajectory")) {
                           var3 = Math.max(-381538370, 312464796) * -554721409
                              + 1202458469
                              + (182933472)
                              - (1279788624);
                        } else {
                           var3 = -1363522760 * (79645703)
                              - (994252137)
                              - (-1378297376)
                              + (315457039);
                        }
                        break;
                     case 1038499163:
                        var10000 = 200;
                        var3 = 378210177;
                        var3 = com.nnpg.aliceclient.access.b.r.bU(var3, 1874694459);
                        break label123;
                     case 1038499164:
                     default:
                        if (var1.equals("insufficient-launch-speed")) {
                           var3 = Math.max(-571747012, 1355549407) + 1513130748
                              ^ -1759860594;
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bw(var3, 502034542);
                        }
                        break;
                     case 1038499165:
                        var10000 = 200;
                        var3 = 378210177;
                        var3 = com.nnpg.aliceclient.access.b.r.bS(var3, -1592804341);
                        break label123;
                     case 1038499166:
                        if (var1.equals("scaffold-refused")) {
                           var3 = 602875744;
                           var3 = com.nnpg.aliceclient.access.b.r.bC(var3, -1991926713);
                        } else {
                           var3 = (-1363522760) * (79645703)
                              - 994252137
                              - -1378297376
                              + (315457039);
                        }
                        break;
                     case 1038499167:
                        var2 = 3;
                        var3 = -1363522760;
                        var3 = com.nnpg.aliceclient.access.b.r.bA(var3, -1350057721);
                        break;
                     case 1038499168:
                        if (var1.equals("awaiting-launch-footing")) {
                           var3 = 661988733 / (16) ^ 1066495752;
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bz(var3, 1895571225);
                        }
                        break;
                     case 1038499169:
                        if (var1.equals("fell-off-route")) {
                           var3 = 2137895266;
                           var3 = com.nnpg.aliceclient.access.b.r.bI(var3, 765625371);
                        } else {
                           var3 = -1363522760;
                           var3 = com.nnpg.aliceclient.access.b.r.bH(var3, -66076472);
                        }
                        break;
                     case 1038499170:
                        var10000 = 20;
                        var3 = (
                              Math.max(378210177 * -955147517, 241800515)
                                    - -1483423646
                                 ^ -1367129920
                           )
                           + (300413781);
                        break label123;
                     case 1038499171:
                        if (var1.equals("hop-without-progress")) {
                           var3 = -1874582964 / 15 * (1219033617)
                              ^ 1149889964
                              ^ -393021462;
                        } else {
                           var3 = -1363522760 * (79645703)
                              - 994252137
                              - (-1378297376)
                              + (315457039);
                        }
                        break;
                     case 1038499172:
                        var2 = 4;
                        var3 = -1363522760 * 79645703
                           - (994252137)
                           - (-1378297376)
                           + (315457039);
                        break;
                     case 1038499173:
                        var2 = 7;
                        var3 = -1363522760 * 79645703
                           - 994252137
                           - (-1378297376)
                           + 315457039;
                        break;
                     case 1038499174:
                        var10000 = 200;
                        var3 = 378210177;
                        var3 = com.nnpg.aliceclient.access.b.r.bV(var3, -1048602330);
                        break label123;
                  }
               }

               switch (var3) {
                  case 1351820598:
                  default:
                     return var10000;
                  case 1351820599:
                     ly.a();
                     oX.g(
                        false,
                        Double.longBitsToDouble(Long.parseUnsignedLong("257vcf33tp575", 32) ^ 7114540039855183077L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("932fadjgv4t00", 32) ^ 3348965551294804992L),
                        8860
                     );
                     return 255;
               }
            case 439934097:
            default:
               if (var0 == null) {
                  var3 = 1948381214;
                  var3 = com.nnpg.aliceclient.access.b.r.bq(var3, 988774042);
               } else {
                  var3 = -1702831157;
                  var3 = com.nnpg.aliceclient.access.b.r.bp(var3, 359051469);
               }
               break;
            case 439934098:
               return -3;
         }
      }
   }

   public static float af(float var0, float var1) {
      int var3 = 1788549054;
      var3 = com.nnpg.aliceclient.access.b.r.M(var3, 1572532963);
      float var2;
      switch (var3) {
         case -284666387:
            gM.l(
               Double.longBitsToDouble(Long.parseUnsignedLong("86mpheiq3tfuh", 32) ^ -8981530654550343727L),
               10.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("671c9rc8ioq7o", 32) ^ -2565492838738663176L),
               0
            );
         case -284666386:
         default:
            var2 = (var1 - var0) % Float.intBitsToFloat(1135869952);
            if (var2 >= Float.intBitsToFloat(1127481344)) {
               var3 = -576541734;
               var3 = com.nnpg.aliceclient.access.b.r.I(var3, 777913993);
            } else {
               var3 = (-1707448308 - (-1732590201) ^ 1822279840) + (-28230871);
            }
      }

      while (true) {
         switch (var3) {
            case 1815323979:
            default:
               var2 -= Float.intBitsToFloat(1135869952);
               var3 = -1707448308;
               var3 = com.nnpg.aliceclient.access.b.r.J(var3, -993799818);
               break;
            case 1815323980:
               throw null;
            case 1815323981:
               return var0 + var2;
            case 1815323982:
               if (var2 < Float.intBitsToFloat(-1020002304)) {
                  var3 = -1931779518;
                  var3 = com.nnpg.aliceclient.access.b.r.K(var3, -1648213483);
               } else {
                  var3 = (
                        -1791345341 + 961832487
                           ^ 1273688500
                           ^ 2104477894
                           ^ 701259787
                     )
                     - 1704219846;
               }
               break;
            case 1815323983:
               var2 += Float.intBitsToFloat(1135869952);
               var3 = -1791345341;
               var3 = com.nnpg.aliceclient.access.b.r.L(var3, -1170369843);
         }
      }
   }

   private static Vec2f ag(int var0, int var1) {
      int var3 = -1679381719;
      var3 = com.nnpg.aliceclient.access.b.r.ee(var3, 2007254746);

      float var10000;
      label25:
      while (true) {
         switch (var3) {
            case -1875684422:
               var10000 = (float)(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fiucpjr09uhht", 32) ^ -4140609475274914243L)
                     / Math.sqrt(Double.longBitsToDouble(Long.parseUnsignedLong("cp1uhcem7h0pm", 32) ^ -8320451560518155466L))
               );
               var3 = 487177829;
               var3 = com.nnpg.aliceclient.access.b.r.ed(var3, 669681463);
               break label25;
            case -1875684421:
               if (var1 != 0) {
                  var3 = -640869149;
                  var3 = com.nnpg.aliceclient.access.b.r.ec(var3, 205272146);
               } else {
                  var3 = -1071546496;
                  var3 = com.nnpg.aliceclient.access.b.r.eb(var3, 336560490);
               }
               break;
            case -1875684420:
               dz.y(1, 10, 3, 0);
               var3 = 957874604;
               var3 = com.nnpg.aliceclient.access.b.r.dZ(var3, -925932417);
               break;
            case -1875684419:
            default:
               if (var0 != 0) {
                  var3 = -384836632;
                  var3 = com.nnpg.aliceclient.access.b.r.ea(var3, -1611262136);
               } else {
                  var3 = ((-1071546496) - (1346778207) - -2080920216 ^ -848681539)
                     + 1772723130;
               }
               break;
            case -1875684418:
               var10000 = Float.intBitsToFloat(1065353216);
               var3 = Math.max(487177829, -2031119189) + -1411291495;
               break label25;
         }
      }

      switch (var3) {
         case -924113667:
            my.q(9);
            as.I((boolean)((int)-1413637347L ^ true), (boolean)(0), -1, -1);
            return null;
         case -924113666:
         default:
            float var2 = var10000;
            return new Vec2f(var0 * var2, var1 * var2);
      }
   }

   public float ah() {
      return this.E;
   }

   static {
      String[] var10000 = new String[3];
      _u("ۿؠٗމՋՀمҵӤَиՐޢԂܫаԣܑ߱߮حۮߍסпӻӻқޓؒݵ\u07b5џґӽЎԱؖӞЇ݄\u0601۪ӷ\u0600\u05f8ܭӗр\u07ba߸܍\u07beݯُޭ", var10000, 0, 3, -726423870);
      _s = var10000;
      c = _s[0];
      d = _s[1];
      e = _s[2];
}

}
