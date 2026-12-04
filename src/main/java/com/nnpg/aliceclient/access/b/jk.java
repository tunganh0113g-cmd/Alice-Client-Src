package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.Rotations;
import java.util.Iterator;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class jk {
   private kf a;
   private BlockPos b;
   private BlockPos c;
   private Item d;
   private BooleanSupplier e;
   private BooleanSupplier f;
   private Predicate<BlockHitResult> g;
   private int h;
   private int i;
   private int j;
   private int k;
   private int l;
   private int m;
   private boolean n;
   private boolean o;
   private boolean p;
   private boolean q;
   private boolean r;
   private boolean s;
   private boolean t;
   private long u;
   private String v;
   private String w;
   private String x;
   private ClientPlayerEntity y;
   private Object z;
   private lY A;
   private final pG B;
   private static final int C = 160;
   public static final int D = 40;
   public static final int E = 40;
   private static final double F = 0.03;
   private static final double G = 0.6;
   private int H;
   private int I;
   public static final int J = 2;
   public static final double K = 1.0E-4;
   public static final double L = 0.003;
   private int M;
   private double N;
   private double O;
public jk() {
      this.a = kf.a;
      this.j = -1;
      this.k = -1;
      this.v = "";
      this.w = "";
      this.x = "";
      this.B = new pG();
      this.N = Double.longBitsToDouble(Long.parseUnsignedLong("bl9l4m2h2s079", 32) ^ -4224758321884823319L);
      this.O = Double.longBitsToDouble(Long.parseUnsignedLong("60u43dn92icl9", 32) ^ 2269958719895319209L);
   }

   public boolean a() {
      return (boolean)((int)1293150722L ^ true);
   }

   public boolean b(BlockPos var1, BlockPos var2, Item var3, BooleanSupplier var4, Predicate<BlockHitResult> var5, BooleanSupplier var6) {
      int var7 = (384373672) - (1140017359) + -1746568389;

      while (true) {
         switch (var7) {
            case 1792755215:
               if (var4 != null) {
                  var7 = Math.max(
                        Math.max(1396519859, -1451910880) - (1902540969), -1681513515
                     )
                     - (1996190970);
               } else {
                  var7 = -1988692998;
                  var7 = sQ.cW(var7, 46562841);
               }
               break;
            case 1792755216:
               if (var5 != null) {
                  var7 = -1435604746 + 727177082 + -864804407 + (-928980004);
               } else {
                  var7 = Math.max(-1988692998, 1443638978)
                        / 16
                        * (-1217655)
                     - 1877061178;
               }
               break;
            case 1792755217:
               this.o();
               this.b = var1.toImmutable();
               this.c = var2.toImmutable();
               this.d = var3;
               this.e = var4;
               this.g = var5;
               this.f = var6;
               this.h = this.H = this.I = this.M = 0;
               this.N = this.O = Double.longBitsToDouble(Long.parseUnsignedLong("ch3v6bdaobvfq", 32) ^ -5226455562588914182L);
               this.n = this.o = this.p = this.q = this.r = this.s = this.t = (boolean)(0);
               this.j = this.k = -1;
               this.y = null;
               this.z = null;
               this.v = "";
               this.w = this.x = "";
               this.u = this.u + (Long.parseUnsignedLong("5gs7bkl7hse15", 32) ^ 6372852567958763556L);
               this.a = kf.b;
               return (boolean)((int)1206319356L ^ true);
            case 1792755218:
               return (boolean)(0);
            case 1792755219:
               if (this.c(var1, var2, var3)) {
                  var7 = Math.max(-1500539573, 603607692) - (2034329788)
                     ^ -1067208737;
               } else {
                  var7 = -1988692998;
                  var7 = sQ.cV(var7, -1456922724);
               }
               break;
            case 1792755220:
            default:
               if (!this.s()) {
                  var7 = -1920427463;
                  var7 = sQ.cU(var7, -287000805);
               } else {
                  var7 = -1988692998;
                  var7 = sQ.cT(var7, -267480917);
               }
               break;
            case 1792755221:
               if (var6 == null) {
                  var7 = Math.max(-1988692998, 1443638978) / (16) * -1217655
                     - 1877061178;
               } else {
                  var7 = 947730238;
                  var7 = sQ.cX(var7, 308294997);
               }
               break;
            case 1792755222:
               tm.h(-1);
               dk.h((boolean)(0));
               var7 = (
                     Math.max(
                           (-974602485 - (1343398546)) / (14),
                           -1020498000
                        )
                        ^ 786402717
                  )
                  + (795510863);
         }
      }
   }

   public boolean c(BlockPos var1, BlockPos var2, Item var3) {
      int var7 = 1469963146;
      var7 = sQ.cS(var7, -2145975936);

      while (true) {
         switch (var7) {
            case 770907913:
               if (var2 != null) {
                  var7 = 2136988530;
                  var7 = sQ.cL(var7, -1098977061);
               } else {
                  var7 = (-637588327 * -241967987 + -1426307853)
                        * 822757513
                     ^ 577382899;
               }
               break;
            case 770907914:
               if (var3 == null) {
                  var7 = (-637588327 * -241967987 + (-1426307853)) * 822757513
                     ^ 577382899;
               } else {
                  var7 = 1339805931;
                  var7 = sQ.cM(var7, -1985010987);
               }
               break;
            case 770907915:
               return (boolean)((int)1104226849L ^ true);
            case 770907916:
               Boolean var4 = jV.c(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ());
               if (var4 != null) {
                  var7 = -1289817725 + (-2128239757) + -1226218539 + 576508379;
               } else {
                  var7 = -2000820256 - 777337973 ^ 1474453964;
               }

               int var5;
               int var6;
               switch (var7) {
                  case 227199654:
                  default:
                     return var4;
                  case 227199655:
                     var5 = var2.getY() - var1.getY();
                     var6 = Math.abs(var2.getX() - var1.getX()) + Math.abs(var2.getZ() - var1.getZ());
                     if (var5 == (1)) {
                        var7 = -1034193581;
                        var7 = sQ.cN(var7, 870406532);
                     } else {
                        var7 = (999371022) - (-1369542580) - (-2033419289);
                     }
                     break;
                  case 227199656:
                     throw null;
               }

               int var10000;
               label63:
               while (true) {
                  switch (var7) {
                     case 107365592:
                        var10000 = 0;
                        var7 = 1304962575;
                        var7 = sQ.cR(var7, 1413402368);
                        break label63;
                     case 107365594:
                        if (var6 == 1) {
                           var7 = (Math.max(394273664, -52535479) ^ 2066350458)
                              + (-2092890146)
                              + (377166340);
                        } else {
                           var7 = (1570325521 * -1337814797 + (414328431))
                                 / (11)
                                 * (1655798765)
                              ^ 913283880;
                        }
                        break;
                     case 107365595:
                        if (var5 == 0) {
                           var7 = -87470192;
                           var7 = sQ.cP(var7, 191656219);
                        } else {
                           var7 = ((1570325521) * (-1337814797) + (414328431))
                                 / 11
                                 * (1655798765)
                              ^ 913283880;
                        }
                        break;
                     case 107365596:
                        var10000 = 1;
                        var7 = 1304962575;
                        var7 = sQ.cQ(var7, 1119155862);
                        break label63;
                     case 107365597:
                        rp.p(0);
                        dP.c(2);
                     case 107365593:
                     default:
                        if (var6 > (1)) {
                           var7 = 999371022 - -1369542580 - -2033419289;
                        } else {
                           var7 = 394273664;
                           var7 = sQ.cO(var7, -1258313720);
                        }
                  }
               }

               switch (var7) {
                  case 451195561:
                  default:
                     return (boolean)var10000;
                  case 451195562:
                     eH.c(Long.parseUnsignedLong("6e1jujgog2krj", 32) ^ -7423760245069009788L);
                     return (boolean)ly.I(
                        0,
                        0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("biq98de5qu6pp", 32) ^ -490847917013263559L)
                     );
               }
            case 770907917:
               qk.f(Double.longBitsToDouble(Long.parseUnsignedLong("plg5hsj9vr8h", 32) ^ -5533228979791598319L));
               ey.C(-1);
               return kx.a();
            case 770907918:
            default:
               if (var1 != null) {
                  var7 = -858009996;
                  var7 = sQ.cK(var7, 407376453);
               } else {
                  var7 = (-637588327 * -241967987 + (-1426307853))
                        * (822757513)
                     ^ 577382899;
               }
         }
      }
   }

   public void d(MinecraftClient var1) {
      int var8 = 1632335520;
      var8 = sQ.am(var8, 1048242562);

      while (true) {
         label375:
         switch (var8) {
            case 1678230876:
               return;
            case 1678230877:
               if (var1.interactionManager != null) {
                  var8 = -517105398;
                  var8 = sQ.ap(var8, 1931478092);
               } else {
                  var8 = ((-1974087622) + -1870083407) * -1046244979 + -1147249471 + (-143787468);
               }
               continue;
            case 1678230878:
               if (var1.currentScreen == null) {
                  var8 = Math.max((-1069822655) + 1862484092, -89053454) / 14 - -502246162
                     ^ 1162370210;
               } else {
                  var8 = ((-1974087622) + -1870083407) * -1046244979 + -1147249471 + -143787468;
               }
               continue;
            case 1678230879:
            default:
               if (!this.s()) {
                  var8 = Math.max(205973104 - 535271085, -222670606) / 13
                     + 1695359384;
               } else {
                  var8 = 581409489;
                  var8 = sQ.y(var8, 696944388);
               }
               continue;
            case 1678230880:
               Vec3d var2 = this.y.getVelocity();
               if (g(this.y.getX() - this.N, this.y.getZ() - this.O, var2.x, var2.z, this.y.isOnGround())) {
                  var8 = -263324920;
                  var8 = sQ.aI(var8, -544446401);
               } else {
                  var8 = 85846130;
                  var8 = sQ.aH(var8, -1370261871);
               }

               int var101;
               switch (var8) {
                  case 1931965258:
                  default:
                     var101 = this.M + 1;
                     var8 = -81076399;
                     var8 = sQ.aJ(var8, 1394986782);
                     break;
                  case 1931965259:
                     var101 = 0;
                     var8 = -81076399;
                     var8 = sQ.aK(var8, -743145174);
                     break;
                  case 1931965260:
                     return;
               }

               switch (var8) {
                  case -872376380:
                     eH.s(Long.parseUnsignedLong("d7tq6egckpopb", 32) ^ -3172989948004605141L);
                     ju.values();
                  case -872376379:
                  default:
                     this.M = var101;
                     this.N = this.y.getX();
                     this.O = this.y.getZ();
                     if (this.b.getX() == this.c.getX()) {
                        var8 = 193507015;
                        var8 = sQ.aL(var8, -1266063185);
                     } else {
                        var8 = (-195922920) / 14 - 1810872173 ^ -1721308593;
                     }
                     break label375;
               }
            case 1678230881:
               if (this.y == null) {
                  var8 = (-465981904) - -100486674 + -403120053 ^ -1238885914;
               } else {
                  var8 = (446118622 * (1542095001) - -44756739) * (-1286525033)
                     - 433470713;
               }
               continue;
            case 1678230882:
               if (!this.y.isOnGround()) {
                  var8 = 1066135889;
                  var8 = sQ.aF(var8, -988906788);
               } else {
                  var8 = 1714605863;
                  var8 = sQ.aE(var8, 432224701);
               }
               continue;
            case 1678230883:
               this.s = (boolean)(1);
               var8 = 1714605863;
               var8 = sQ.aG(var8, 782431352);
               continue;
            case 1678230884:
               this.p("climb context/lease lost");
               return;
            case 1678230885:
               if (this.e.getAsBoolean()) {
                  var8 = -1900192588;
                  var8 = sQ.au(var8, -37563324);
               } else {
                  var8 = -1974087622;
                  var8 = sQ.at(var8, -1815989936);
               }
               continue;
            case 1678230886:
               if (!var1.player.isAlive()) {
                  var8 = -1974087622;
                  var8 = sQ.av(var8, -1262498542);
               } else {
                  var8 = (-526395998) / 14 - -1715830595;
               }
               continue;
            case 1678230887:
               if (this.z == var1.world) {
                  var8 = Math.max(
                           (938126846) / (13) + -1569857959, -644019920
                        )
                        * 932559139
                     - (-2130432981);
               } else {
                  var8 = -1974087622;
                  var8 = sQ.as(var8, -10733017);
               }
               continue;
            case 1678230888:
               if (var1 != null) {
                  var8 = -610582555 - 2006153852;
               } else {
                  var8 = -1974087622;
                  var8 = sQ.z(var8, -624036795);
               }
               continue;
            case 1678230889:
               if (var1.player != null) {
                  var8 = (-430700821 + (-387930032) ^ -1300313599)
                        * (388102385)
                        / 16
                     ^ 1618932436;
               } else {
                  var8 = -1974087622;
                  var8 = sQ.ak(var8, -345180543);
               }
               continue;
            case 1678230890:
               if (this.y == var1.player) {
                  var8 = -60445041;
                  var8 = sQ.ar(var8, 679942349);
               } else {
                  var8 = -1974087622;
                  var8 = sQ.aq(var8, 1353900267);
               }
               continue;
            case 1678230891:
               this.y = var1.player;
               this.z = var1.world;
               this.i = this.y.getInventory().getSelectedSlot();
               var8 = 446118622;
               var8 = sQ.aw(var8, -816354602);
               continue;
            case 1678230892:
               if (this.y != null) {
                  var8 = -1223567701 / (2) - 2004952556;
               } else {
                  var8 = Math.max(938126846 / 13 + -1569857959, -644019920) * 932559139
                     - -2130432981;
               }
               continue;
            case 1678230893:
               if (var1.world != null) {
                  var8 = 374386026;
                  var8 = sQ.ao(var8, 1813754353);
               } else {
                  var8 = -1974087622;
                  var8 = sQ.an(var8, 2050142873);
               }
               continue;
            case 1678230894:
               if ((this.h += 1) > 160) {
                  var8 = 1228827976;
                  var8 = sQ.ay(var8, -1109760293);
               } else {
                  var8 = 1191456225;
                  var8 = sQ.ax(var8, -3152746);
               }
               continue;
            case 1678230895:
               if (this.w.isEmpty()) {
                  var8 = 447976727;
                  var8 = sQ.aA(var8, -1708483408);
               } else {
                  var8 = 1260034218;
                  var8 = sQ.az(var8, 360098410);
               }

               String var100;
               label294:
               switch (var8) {
                  case -1126142958:
                  default:
                     var100 = "climb step timeout";
                     var8 = 596936197;
                     var8 = sQ.aB(var8, 1543356574);
                     break;
                  case -1126142957:
                     StringBuilder var10001 = new StringBuilder().append("climb step timeout (cho ").append(this.w);
                     if (this.x.isEmpty()) {
                        var8 = -611785473;
                        var8 = sQ.aC(var8, -1194373213);
                     } else {
                        var8 = (
                                 -2116279512 * 1589381383
                                    ^ -422545839
                              )
                              - 524658011
                           ^ 1076068420;
                     }

                     String var10002;
                     switch (var8) {
                        case 1309147817:
                           throw null;
                        case 1309147818:
                           var10002 = "; " + this.x;
                           var8 = (15184934) + -2055515765 - -2059634928 + -398870808
                              ^ 1785587098;
                           break;
                        case 1309147819:
                        default:
                           var10002 = "";
                           var8 = 15184934 + -2055515765 - -2059634928 + -398870808
                              ^ 1785587098;
                     }

                     switch (var8) {
                        case -2096259054:
                           throw null;
                        case -2096259053:
                        default:
                           var100 = var10001.append(var10002).append(")").toString();
                           var8 = 596936197;
                           var8 = sQ.aD(var8, 47200461);
                           break label294;
                     }
                  case -1126142956:
                     SmpPaymentBridge.completionCommand();
                     rb.d(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(-1053818880));
                     return;
               }

               switch (var8) {
                  case 1976125705:
                     sZ.v();
                     pP.j(-2, -1, -1);
                  case 1976125704:
                  default:
                     this.p(var100);
                     return;
               }
            case 1678230896:
               throw null;
         }

         while (true) {
            int var10000;
            switch (var8) {
               case 173823193:
                  var10000 = 1;
                  var8 = -1264158798;
                  var8 = sQ.aO(var8, -1458464318);
                  break;
               case 173823194:
                  var10000 = 0;
                  var8 = -1264158798;
                  var8 = sQ.aP(var8, 609810429);
                  break;
               case 173823195:
                  return;
               case 173823196:
               default:
                  if (this.b.getZ() == this.c.getZ()) {
                     var8 = -1119979928;
                     var8 = sQ.aN(var8, -265535557);
                  } else {
                     var8 = -195922920;
                     var8 = sQ.aM(var8, 617801504);
                  }
                  continue;
            }

            switch (var8) {
               case 938329758:
               default:
                  int var3 = var10000;
                  if (this.n) {
                     var8 = 2065812860;
                     var8 = sQ.aQ(var8, -1317548267);
                  } else {
                     var8 = ((1430025501) / 10 - (-903486056)) / 3
                        - (-318024879)
                        + -1602336066;
                  }

                  label415:
                  while (true) {
                     switch (var8) {
                        case -935481677:
                           this.w = "lui than ra khoi o kinh";
                           if (++this.H > 40) {
                              var8 = -81881617;
                              var8 = sQ.T(var8, 2082378957);
                           } else {
                              var8 = -189979125;
                              var8 = sQ.S(var8, 2092347846);
                           }
                           break;
                        case -935481676:
                           this.p("than nguoi chan o kinh, khong lui ra duoc");
                           return;
                        case -935481675:
                           this.w = "nhay pillar";
                           if (var3 != 0) {
                              var8 = 817417541 / 2 - -1142539993 - -1808236876;
                           } else {
                              var8 = (-489725442) + (1236340345) - (-310034342)
                                 ^ -154755369;
                           }
                           break;
                        case -935481674:
                           this.w = "mat dat hop le";
                           if (var3 == 0) {
                              var8 = -619247832 / (3) * -1434624263 / 10
                                 + 1047760138
                                 + (-1784463790);
                           } else {
                              var8 = -1295786563;
                              var8 = sQ.aa(var8, -504404866);
                           }
                           break;
                        case -935481673:
                           var10000 = 1;
                           var8 = (-344388367 / 11 + -1747195190)
                                 / (2)
                              + (-1783696639);
                           break label415;
                        case -935481672:
                           if (this.s) {
                              var8 = 855431359;
                              var8 = sQ.Y(var8, 1980546624);
                           } else {
                              var8 = Math.max(
                                    1271302641 / (6) / (11),
                                    -206968857
                                 )
                                 ^ -921156502;
                           }
                           break;
                        case -935481671:
                           if (!this.y.isOnGround()) {
                              var8 = ((1519373043) * 1335314023 ^ 1223590290) - 1929570714;
                           } else {
                              var8 = 2059888027;
                              var8 = sQ.V(var8, 1532610721);
                           }
                           break;
                        case -935481670:
                           if (this.y.isOnGround()) {
                              var8 = ((767902204) - (59136700) ^ 1982882780)
                                 + (1815030300);
                           } else {
                              var8 = 780773044;
                              var8 = sQ.X(var8, -1758155478);
                           }
                           break;
                        case -935481669:
                           return;
                        case -935481668:
                           this.w = "buoc len kinh";
                           if (this.k()) {
                              var8 = 497675589;
                              var8 = sQ.aS(var8, -2084300826);
                           } else {
                              var8 = 867278536 - 1802760197;
                           }
                           break;
                        case -935481667:
                           return;
                        case -935481666:
                           if (var3 == 0) {
                              var8 = Math.max(-1904348274 / (8), -112447565)
                                 - (823034078);
                           } else {
                              var8 = 1997984161;
                              var8 = sQ.R(var8, -927639589);
                           }
                           break;
                        case -935481665:
                           this.l((boolean)((int)900514212L ^ true));
                           if (this.s) {
                              var8 = -257685117;
                              var8 = sQ.L(var8, 1346029098);
                           } else {
                              var8 = Math.max(692372459 ^ 719130032, -180941890) / (13)
                                 ^ -931445078;
                           }
                           break;
                        case -935481664:
                           this.p("pillar jump missed placement window");
                           var8 = Math.max(1271302641 / 6 / (11), -206968857)
                              ^ -921156502;
                           break;
                        case -935481663:
                           return;
                        case -935481662:
                           if (this.c.getY() == this.b.getY()) {
                              var8 = -75720228;
                              var8 = sQ.ac(var8, 1776141227);
                           } else {
                              var8 = -1295786563;
                              var8 = sQ.ab(var8, -1121523926);
                           }
                           break;
                        case -935481661:
                           if (var3 == 0) {
                              var8 = 1583930920;
                              var8 = sQ.A(var8, -2099567424);
                           } else {
                              var8 = 349721940;
                              var8 = sQ.aT(var8, -1201733504);
                           }
                           break;
                        case -935481660:
                           this.r = (boolean)(1);
                           this.l((boolean)(1));
                           return;
                        case -935481659:
                           var10000 = 0;
                           var8 = (-344388367 / (11) + -1747195190) / 2
                              + -1783696639;
                           break label415;
                        case -935481658:
                           this.p("landed below glass");
                           var8 = 692372459;
                           var8 = sQ.M(var8, 1392521496);
                           break;
                        case -935481657:
                           if (!this.r) {
                              var8 = -35170401;
                              var8 = sQ.U(var8, 1617138242);
                           } else {
                              var8 = -489725442 + (1236340345) - (-310034342)
                                 ^ -154755369;
                           }
                           break;
                        case -935481656:
                           return;
                        case -935481655:
                           if (this.B.a() == cn.c) {
                              var8 = 443174191;
                              var8 = sQ.J(var8, 1172067181);
                           } else {
                              var8 = 692372459;
                              var8 = sQ.I(var8, -258260373);
                           }
                           break;
                        case -935481654:
                           if (var3 != 0) {
                              var8 = Math.max(
                                    Math.max(
                                       Math.max(Math.max(-2015668571, -1811893452), -1253715797),
                                       -141442900
                                    ),
                                    -270527377
                                 )
                                 - (794038770);
                           } else {
                              var8 = 780773044;
                              var8 = sQ.W(var8, 976299881);
                           }
                           break;
                        case -935481653:
                           this.p("confirmed glass landing unreachable");
                           var8 = 692372459;
                           var8 = sQ.H(var8, -769722751);
                           break;
                        case -935481652:
                           this.l((boolean)((int)-1680769703L ^ true));
                           if (this.n) {
                              var8 = -1141947906 - (-1785554445) + -1579088189;
                           } else {
                              var8 = -594808176;
                              var8 = sQ.N(var8, -1300456413);
                           }
                           break;
                        case -935481651:
                           this.w = "callback xoay";
                           if (this.o) {
                              var8 = 816752252;
                              var8 = sQ.Z(var8, -430885239);
                           } else {
                              var8 = (Math.max(-2003356059, 1276573474) + -786945992 + 1170118224)
                                    / (16)
                                 ^ -837585428;
                           }
                           break;
                        case -935481650:
                           this.w = "server xac nhan kinh";
                           this.a = kf.c;
                           return;
                        case -935481649:
                           this.l((boolean)(0));
                           var8 = 692372459;
                           var8 = sQ.K(var8, 866931369);
                           break;
                        case -935481648:
                        default:
                           if (this.f.getAsBoolean()) {
                              var8 = Math.max(1168544279 / 14, -1678820334)
                                 + -348009850
                                 - (670939266);
                           } else {
                              var8 = 1430025501;
                              var8 = sQ.aR(var8, -783330191);
                           }
                           break;
                        case -935481647:
                           this.t = (boolean)(1);
                           pG var98 = this.B;
                           sv var102 = new sv;
                           BlockPos var10003 = this.b;
                           BlockPos var10004 = this.c;
                           if (this.c.getY() > this.b.getY()) {
                              var8 = (-1390691291) / (16)
                                 + -625016204
                                 + 1781199293
                                 + (-690795738)
                                 - (1028174245);
                           } else {
                              var8 = -395638894 / 9 + (-1086177275) ^ 1709519030;
                           }

                           b var10005;
                           switch (var8) {
                              case -649705100:
                                 vE.n(-1, 2, 2);
                                 return;
                              case -649705099:
                              default:
                                 var10005 = com.nnpg.aliceclient.access.b.b.b;
                                 var8 = -1478560502;
                                 var8 = sQ.D(var8, -1100946496);
                                 break;
                              case -649705098:
                                 var10005 = com.nnpg.aliceclient.access.b.b.a;
                                 var8 = -1478560502 + (-2048129707) + (716504605);
                           }

                           switch (var8) {
                              case 1484781691:
                                 return;
                              case 1484781692:
                              default:
                                 var102./* $VF: Unable to resugar constructor */<init>(
                                    var10003, var10004, var10005, Double.longBitsToDouble(Long.parseUnsignedLong("d36s8k4btulao", 32) ^ -1266768644703038120L), null
                                 );
                                 var98.p(List.of(var102));
                                 var8 = 2081620058;
                                 var8 = sQ.E(var8, 1683790929);
                                 continue;
                           }
                        case -935481646:
                           this.w = "slot kinh";
                           if (!this.e(var1)) {
                              var8 = (-102870183) * (1470760263) + -1948658643;
                           } else {
                              var8 = -232102696;
                              var8 = sQ.O(var8, -1941213084);
                           }
                           break;
                        case -935481645:
                           int[] var4 = i(this.b.getX() - this.c.getX(), this.b.getZ() - this.c.getZ(), this.y.getYaw());
                           this.A.b = var4[0];
                           this.A.c = var4[1];
                           return;
                        case -935481644:
                           this.B.r(var1);
                           if (this.B.a() == cn.d) {
                              var8 = 1762002697;
                              var8 = sQ.G(var8, 749002321);
                           } else {
                              var8 = 1121880467;
                              var8 = sQ.F(var8, 596865344);
                           }
                           break;
                        case -935481643:
                           if (this.h()) {
                              var8 = Math.max(
                                    Math.max(2092162282, 562137715) ^ 38000549,
                                    71262168
                                 )
                                 ^ -1228036612;
                           } else {
                              var8 = ((1997984161) - 2122209160 ^ -274729234)
                                    - (683970117)
                                    - (-1753125753)
                                 ^ -1627636578;
                           }
                           break;
                        case -935481642:
                           this.n();
                           if (!this.t) {
                              var8 = -1367941600;
                              var8 = sQ.C(var8, 875460632);
                           } else {
                              var8 = 2081620058;
                              var8 = sQ.B(var8, 1382776693);
                           }
                           break;
                        case -935481641:
                           return;
                        case -935481640:
                           if (!this.y.isSneaking()) {
                              var8 = (-27973597) - 691076616 - 216431443;
                           } else {
                              var8 = (-1597406122) * 1328135585 + -1457005838
                                 ^ -2107621962;
                           }
                           break;
                        case -935481639:
                           if (this.y.isOnGround()) {
                              var8 = -1810411067 - -717026678 ^ 1995041277;
                           } else {
                              var8 = Math.max(692372459 ^ 719130032, -180941890)
                                    / (13)
                                 ^ -931445078;
                           }
                           break;
                        case -935481638:
                           this.a = kf.d;
                           this.o();
                           return;
                        case -935481637:
                           this.w = "sneak";
                           if (this.h >= (3)) {
                              var8 = -370885136;
                              var8 = sQ.Q(var8, 1594020623);
                           } else {
                              var8 = -27973597;
                              var8 = sQ.P(var8, 1454272992);
                           }
                           break;
                        case -935481636:
                           return;
                        case -935481635:
                           throw null;
                     }
                  }

                  switch (var8) {
                     case 1622019046:
                     default:
                        int var9 = var10000;
                        BlockHitResult var5 = this.f(var1);
                        if (var5 == null) {
                           var8 = 440482446;
                           var8 = sQ.ae(var8, 690388986);
                        } else {
                           var8 = 142175196;
                           var8 = sQ.ad(var8, -810401388);
                        }

                        while (true) {
                           switch (var8) {
                              case 1711309608:
                                 return;
                              case 1711309609:
                                 this.I = 0;
                                 this.w = "callback xoay";
                                 long var10 = this.u;
                                 this.o = (boolean)(1);
                                 Rotations.rotate(Rotations.getYaw(var5.getPos()), Rotations.getPitch(var5.getPos()), 100, () -> {
                                    if (var10 == this.u && this.s()) {
                                       this.o = (boolean)(0);
                                       if (var1.player == this.y && var1.world == this.z && this.e.getAsBoolean()) {
                                          if (!this.g.test(var5)) {
                                             this.x = "placementAllowed tu choi luc gui";
                                          } else {
                                             var1.interactionManager.interactBlock(this.y, Hand.MAIN_HAND, var5);
                                             if (this.s() && !this.n) {
                                                this.p("glass interaction did not send a permitted placement");
                                             }
                                          }
                                       }
                                    }
                                 });
                                 return;
                              case 1711309610:
                              default:
                                 if ((this.I += 1) > 40) {
                                    var8 = 1764412957;
                                    var8 = sQ.ag(var8, 318085780);
                                 } else {
                                    var8 = 1625643819;
                                    var8 = sQ.af(var8, -1549042576);
                                 }
                                 break;
                              case 1711309611:
                                 this.p("khong co mat dat hop le");
                                 return;
                              case 1711309612:
                                 if (this.M < (2)) {
                                    var8 = -253332310;
                                    var8 = sQ.al(var8, -1736929138);
                                 } else {
                                    var8 = (880605065) / (7)
                                       ^ -1714387178
                                       ^ -122710740;
                                 }
                                 break;
                              case 1711309613:
                                 if (var9 != 0) {
                                    var8 = ((-1192977835) + 2115022868) / (13) ^ 1648018403;
                                 } else {
                                    var8 = 486313854;
                                    var8 = sQ.ah(var8, 1633464629);
                                 }
                                 break;
                              case 1711309614:
                                 this.w = "bo toi mep de thay mat dat";
                                 int[] var6 = i(this.c.getX() - this.b.getX(), this.c.getZ() - this.b.getZ(), this.y.getYaw());
                                 this.A.b = var6[0];
                                 this.A.c = var6[1];
                                 var8 = 486313854;
                                 var8 = sQ.ai(var8, -691019931);
                                 break;
                              case 1711309615:
                                 if (var3 == 0) {
                                    var8 = -2130214302;
                                    var8 = sQ.aj(var8, 677508262);
                                 } else {
                                    var8 = (880605065) / (7)
                                       ^ -1714387178
                                       ^ -122710740;
                                 }
                                 break;
                              case 1711309616:
                                 this.w = "dung han truoc khi dat kinh";
                                 return;
                              case 1711309617:
                                 return;
                           }
                        }
                     case 1622019047:
                  }
               case 938329759:
                  throw null;
            }
         }
      }
   }

   private boolean e(MinecraftClient var1) {
      int var3 = -834911261;
      var3 = sQ.cx(var3, 867495138);

      while (true) {
         int var10000;
         switch (var3) {
            case 1971455178:
            default:
               if (this.j >= 0) {
                  var3 = -1314597099;
                  var3 = sQ.cl(var3, 614673469);
               } else {
                  var3 = 2088756262 - (-347582548) - 464883625;
               }
               continue;
            case 1971455179:
               if (this.y.getMainHandStack().isOf(this.d)) {
                  var3 = 1818919760;
                  var3 = sQ.cp(var3, -669557148);
               } else {
                  var3 = (28351357 * (299037809) - 1533664275) * 450409051
                     + -1506035313;
               }
               continue;
            case 1971455180:
               if (this.y.getInventory().getSelectedSlot() != this.j) {
                  var3 = 346859134 * -251565899 ^ 1940972485;
               } else {
                  var3 = -1603248723 / 5 ^ -1721679553;
               }
               continue;
            case 1971455181:
               var10000 = 0;
               var3 = (-69660048) * (-139040413) * (-707312469) + (1294442833);
               break;
            case 1971455182:
               if (this.p) {
                  var3 = -733998624 / (13) / 15
                     + (1936984513)
                     - -1754698688
                     + (-1716463918);
               } else {
                  var3 = 28351357;
                  var3 = sQ.cn(var3, -1083898755);
               }
               continue;
            case 1971455183:
               if (this.k >= 0) {
                  var3 = Math.max(-1888826274 ^ -1587406411, 2113188239) ^ 141997377;
               } else {
                  var3 = 1934642459;
                  var3 = sQ.cm(var3, -367993813);
               }
               continue;
            case 1971455184:
               throw null;
            case 1971455185:
               int var2 = 0;
               var3 = (
                     Math.max(
                           Math.max(1019679169, -797479533) - -26503854,
                           465600536
                        )
                        ^ -1914678577
                  )
                  - (206003386);

               while (true) {
                  switch (var3) {
                     case -1485581850:
                     default:
                        if (var2 < 36) {
                           var3 = -689232646;
                           var3 = sQ.cq(var3, -1058651234);
                        } else {
                           var3 = (
                                    Math.max(Math.max(1820976835, -1251026848), 1812572488)
                                       + (-2018417480)
                                 )
                                 / 7
                              ^ 1495420158;
                        }
                        continue;
                     case -1485581849:
                        if (!this.y.getInventory().getStack(var2).isOf(this.d)) {
                           var3 = (-1702730846) / (5) - 1598272290
                              ^ 723266446;
                        } else {
                           var3 = Math.max(Math.max(1501995577, 1343177638), -1486047462)
                              + (1307389871);
                        }
                        continue;
                     case -1485581848:
                        if (var2 < 9) {
                           var3 = 1931801664;
                           var3 = sQ.ct(var3, -1004958074);
                        } else {
                           var3 = -1614515116;
                           var3 = sQ.cs(var3, -53556037);
                        }
                        break;
                     case -1485581847:
                        this.p("foreign inventory handler");
                        return (boolean)((int)-5237713L ^ true);
                     case -1485581846:
                        if (this.y.currentScreenHandler != this.y.playerScreenHandler) {
                           var3 = -2057824903;
                           var3 = sQ.cv(var3, -2026297270);
                        } else {
                           var3 = 765041473 * 1466086173 ^ -1331373901;
                        }
                        continue;
                     case -1485581845:
                        var3 = -338227974;
                        var3 = sQ.cr(var3, -1906585379);
                        continue;
                     case -1485581844:
                        this.p("glass unavailable");
                        return (boolean)(0);
                     case -1485581843:
                        jn.J(Long.parseUnsignedLong("cblqeolnqagje", 32) ^ 4190794318356331921L, Long.parseUnsignedLong("5p99g74k3hrcu", 32) ^ 6675795044692717050L);
                        var3 = -539113324 / 9 + -2107912657;
                        continue;
                     case -1485581842:
                        this.k = var2;
                        this.m = this.y.currentScreenHandler.syncId;
                        this.l = this.y.currentScreenHandler.getRevision();
                        var1.interactionManager.clickSlot(this.m, this.k, this.j, SlotActionType.SWAP, this.y);
                        return false;
                     case -1485581841:
                        var2++;
                        var3 = 1019679169;
                        var3 = sQ.cw(var3, 815555046);
                        continue;
                     case -1485581840:
                        return (boolean)((int)-176035830L ^ true);
                  }

                  while (true) {
                     int var10001;
                     switch (var3) {
                        case 83533880:
                           com.nnpg.aliceclient.access.b.G.q(0, 1);
                           var3 = -203283047;
                           var3 = sQ.ck(var3, 55415955);
                           continue;
                        case 83533881:
                        default:
                           var10001 = var2;
                           var3 = Math.max(343689959, -2033933407) / (4)
                              ^ -30217938;
                           break;
                        case 83533882:
                           var10001 = this.i;
                           var3 = Math.max(343689959, -2033933407) / (4)
                              ^ -30217938;
                     }

                     switch (var3) {
                        case -80872554:
                           jT.g(
                              2,
                              Double.longBitsToDouble(Long.parseUnsignedLong("663r7rchr3qco", 32) ^ 2524100307058813336L),
                              2,
                              -1,
                              1
                           );
                           return (boolean)(0);
                        case -80872553:
                     }

                     this.j = var10001;
                     this.y.getInventory().setSelectedSlot(this.j);
                     if (var2 < 9) {
                        var3 = 1366644101;
                        var3 = sQ.cu(var3, -1857810532);
                     } else {
                        var3 = Math.max(
                              Math.max((-1964854092) * (-1939833205), 471842577),
                              945869681
                           )
                           + (1863515769);
                     }
                     break;
                  }
               }
            case 1971455186:
               var10000 = 1;
               var3 = -69660048 * -139040413 * (-707312469) + 1294442833;
               break;
            case 1971455187:
               this.p("glass slot ownership lost");
               return (boolean)(0);
            case 1971455188:
               if (this.q) {
                  var3 = 1934642459 / (15) - (-1842479016);
               } else {
                  var3 = 28351357;
                  var3 = sQ.co(var3, -292742038);
               }
               continue;
         }

         switch (var3) {
            case -1112378943:
            default:
               return (boolean)var10000;
            case -1112378942:
               rb.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6oo6k9m7n2j7h", 32) ^ 3189907865669291249L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("24jbd5qjr5892", 32) ^ 7067393762400575778L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("p90ptgsrqg1p", 32) ^ 5522567545434751033L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2m6hjd1m031mu", 32) ^ 7729077909079557854L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ack7f89d6tc6t", 32) ^ -1840583279423606563L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9ikp09s6ucge5", 32) ^ -2807395893804383803L),
                  127
               );
               vS.e(
                  (boolean)(1),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fhah102a63q60", 32) ^ -5140259738316838720L)
               );
               return (boolean)(0);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private BlockHitResult f(MinecraftClient var1) {
      int var18 = (-1432213964) * 1400330825 / 8 + 1062648420;

      while (true) {
         switch (var18) {
            case 1213308926:
            default:
               BlockPos var2 = this.u();
               Direction[] var3 = Direction.values();
               int var4 = var3.length;
               int var5 = 0;
               var18 = Math.max(-574435550, -1683214807) - 601242231;

               label135:
               while (true) {
                  Direction var6;
                  BlockPos var7;
                  switch (var18) {
                     case -1175677783:
                        return null;
                     case -1175677782:
                        var6 = var3[var5];
                        var7 = var2.offset(var6.getOpposite());
                        if (!var1.world.isPosLoaded(var7)) {
                           var18 = Math.max((-1029237653) * -1191944259, -1948199552)
                              - -88510198
                              - (-1314341760)
                              + -1260663956;
                        } else {
                           var18 = Math.max(1598552031, -442482982) * (-1684101141)
                              + (-704948481)
                              + 1728782773
                              - (-1962404473);
                        }
                        break;
                     case -1175677781:
                     default:
                        if (var5 < var4) {
                           var18 = -501382187 + (369524712) + (-1043820307);
                        } else {
                           var18 = 691232955;
                           var18 = sQ.bR(var18, -615951574);
                        }
                        continue;
                     case -1175677780:
                        throw null;
                  }

                  label128:
                  while (true) {
                     switch (var18) {
                        case 476276192:
                           var5++;
                           var18 = -574435550;
                           var18 = sQ.cf(var18, -1252780648);
                           continue label135;
                        case 476276193:
                        default:
                           var18 = 2146836179;
                           var18 = sQ.bS(var18, 1137218453);
                           break;
                        case 476276194:
                           BlockState var8 = var1.world.getBlockState(var7);
                           if (!var8.isAir()) {
                              var18 = (
                                    (-49159594) / 7
                                          - (-1063922049)
                                          + -2114297980
                                       ^ -1005330679
                                 )
                                 - (-768597240);

                              while (true) {
                                 switch (var18) {
                                    case 851090485:
                                       return null;
                                    case 851090486:
                                       var18 = 1683138913 - 1206862721;
                                       continue label128;
                                    case 851090487:
                                    default:
                                       if (var8.isReplaceable()) {
                                          var18 = (
                                                -1161063906 * -1532248713 * -1480002683
                                                      - 450302027
                                                   ^ 2025740169
                                             )
                                             - (210047920);
                                       } else {
                                          var18 = -772825960;
                                          var18 = sQ.bT(var18, 1571015385);
                                       }
                                       break;
                                    case 851090488:
                                       Iterator var9 = var8.getCollisionShape(var1.world, var7, ShapeContext.of(this.y)).getBoundingBoxes().iterator();
                                       var18 = 1391968012;
                                       var18 = sQ.bU(var18, -1099092168);

                                       label121:
                                       while (true) {
                                          switch (var18) {
                                             case -1807672824:
                                             default:
                                                if (!var9.hasNext()) {
                                                   var18 = 2146836179;
                                                   var18 = sQ.bV(var18, -1227574781);
                                                   continue label128;
                                                }

                                                var18 = -926134102;
                                                var18 = sQ.bW(var18, -260063013);
                                                continue;
                                             case -1807672823:
                                                return null;
                                             case -1807672822:
                                          }

                                          Box var10 = (Box)var9.next();
                                          double var11 = (var10.minX + var10.maxX)
                                             / Double.longBitsToDouble(Long.parseUnsignedLong("8f73cjlvpm742", 32) ^ -4063253340088492926L);
                                          double var13 = (var10.minY + var10.maxY)
                                             / Double.longBitsToDouble(Long.parseUnsignedLong("4opvqsmfjj8e0", 32) ^ 893958915182141888L);
                                          double var15 = (var10.minZ + var10.maxZ)
                                             / Double.longBitsToDouble(Long.parseUnsignedLong("28veouqhcac4b", 32) ^ 7241182329686012043L);

                                          var18 = switch (<unrepresentable>.a[var6.ordinal()]) {
                                             case 1 -> Math.max(613296572 ^ 754701219, -1894450359)
                                                - (406329443);
                                             case 2 -> (
                                                      Math.max((1474554090) - (803898238), 252865317)
                                                         + 2136404862
                                                   )
                                                   * 314323465
                                                ^ -1556793980;
                                             case 3 -> {
                                                var18 = 403691755;
                                                yield sQ.bX(var18, 656312036);
                                             }
                                             case 4 -> {
                                                var18 = -958071261;
                                                yield sQ.bY(var18, -1193614932);
                                             }
                                             case 5 -> Math.max(
                                                   (-1513533549) + (425750115) + (359212870),
                                                   683596757
                                                )
                                                - 947976730;
                                             case 6 -> {
                                                var18 = 353942682;
                                                yield sQ.bZ(var18, 435269453);
                                             }
                                             default -> {
                                                var18 = -1587317039;
                                                yield sQ.ca(var18, -279488942);
                                             }
                                          };

                                          while (true) {
                                             switch (var18) {
                                                case -264379975:
                                                   BlockHitResult var17 = new BlockHitResult(
                                                      new Vec3d(var7.getX() + var11, var7.getY() + var13, var7.getZ() + var15),
                                                      var6,
                                                      var7,
                                                      (boolean)(0)
                                                   );
                                                   if (this.g.test(var17)) {
                                                      var18 = 487954293;
                                                      var18 = sQ.ce(var18, 1049231989);
                                                   } else {
                                                      var18 = -90610256
                                                         - -1538182324
                                                         + (-308551861)
                                                         - -1871651414;
                                                   }

                                                   switch (var18) {
                                                      case -1284295676:
                                                      default:
                                                         return var17;
                                                      case -1284295675:
                                                         var18 = Math.max(
                                                               (1391968012) + (1462694847),
                                                               -2106266111
                                                            )
                                                            - (490485121)
                                                            + 123116734;
                                                         continue label121;
                                                      case -1284295674:
                                                         return null;
                                                   }
                                                case -264379974:
                                                   return null;
                                                case -264379973:
                                                   var15 = var10.maxZ;
                                                   var18 = -1587317039 * -13497557 - -714863006;
                                                   continue;
                                                case -264379972:
                                                default:
                                                   var13 = var10.maxY;
                                                   var18 = -1587317039;
                                                   var18 = sQ.cb(var18, -1055556880);
                                                   continue;
                                                case -264379971:
                                                   var11 = var10.minX;
                                                   var18 = -1587317039;
                                                   var18 = sQ.cd(var18, 1275692365);
                                                   continue;
                                                case -264379970:
                                                   var13 = var10.minY;
                                                   var18 = -1587317039;
                                                   var18 = sQ.cc(var18, -1396647348);
                                                   continue;
                                                case -264379969:
                                                   var15 = var10.minZ;
                                                   var18 = -1587317039 * -13497557 - (-714863006);
                                                   continue;
                                                case -264379968:
                                             }

                                             var11 = var10.maxX;
                                             var18 = -1587317039 * (-13497557) - (-714863006);
                                          }
                                       }
                                 }
                              }
                           }

                           var18 = 1683138913 - 1206862721;
                           break;
                        case 476276195:
                           throw null;
                     }
                  }
               }
            case 1213308927:
               aw.i(3, 256);
               var18 = 627093533;
               var18 = sQ.bQ(var18, 1396483930);
         }
      }
   }

   public static boolean g(double var0, double var2, double var4, double var6, boolean var8) {
      int var10 = ((1602955148) + 826902681) * -1233085415 + (-654286772)
         ^ -1591008524;
      Boolean var9;
      switch (var10) {
         case 1488403740:
            iO.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("7e3tblu05hlhh", 32) ^ -3967763976429185487L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dnb4gt8vin8e8", 32) ^ -7239377065241501240L)
            );
            return (boolean)ow.r(
               Double.longBitsToDouble(Long.parseUnsignedLong("bn2bpnj2c1noi", 32) ^ -4933278065145880814L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7gq98gkqnan0j", 32) ^ 8676510709698616339L)
            );
         case 1488403741:
         default:
            var9 = jV.d(var0, var2, var4, var6, var8);
            if (var9 != null) {
               var10 = Math.max(-225979447, 1017226123) + 1940780800
                  ^ -464792710
                  ^ -1404257505
                  ^ -216600421;
            } else {
               var10 = 72140153;
               var10 = sQ.g(var10, 1225565777);
            }
      }

      while (true) {
         int var10000;
         switch (var10) {
            case 190710387:
               if (Math.abs(var4) < Double.longBitsToDouble(Long.parseUnsignedLong("2cs8npftdg8pt", 32) ^ 1808622682425679303L)) {
                  var10 = (760274397)
                     - (412279417)
                     + (715409268)
                     + -86143140
                     + (-869167887)
                     + 82617173;
               } else {
                  var10 = 2033064064;
                  var10 = sQ.k(var10, 900305945);
               }
               continue;
            case 190710388:
               if (Math.abs(var0) < Double.longBitsToDouble(Long.parseUnsignedLong("d0dkhcu4v6q47", 32) ^ -1212410008337175638L)) {
                  var10 = -141323313;
                  var10 = sQ.h(var10, -162588869);
               } else {
                  var10 = (2033064064) / (14) * -1762395807 / 16
                     ^ -158782648;
               }
               continue;
            case 190710389:
            default:
               return var9;
            case 190710390:
               if (Math.abs(var2) < Double.longBitsToDouble(Long.parseUnsignedLong("5edjotmmm05u3", 32) ^ 7506460506433803502L)) {
                  var10 = -776098641;
                  var10 = sQ.j(var10, -533788523);
               } else {
                  var10 = 2033064064;
                  var10 = sQ.i(var10, 1223085507);
               }
               continue;
            case 190710391:
               throw null;
            case 190710392:
               var10000 = 1;
               var10 = -1741413783 * (861394937) - (-1572520131);
               break;
            case 190710393:
               var10000 = 0;
               var10 = (-1741413783) * 861394937 - -1572520131;
               break;
            case 190710394:
               if (Math.abs(var6) < Double.longBitsToDouble(Long.parseUnsignedLong("4rvi1vvt3nckp", 32) ^ 8257018462452436067L)) {
                  var10 = 2011502337;
                  var10 = sQ.l(var10, -454147513);
               } else {
                  var10 = 2033064064 / 14 * (-1762395807) / 16
                     ^ -158782648;
               }
               continue;
            case 190710395:
               if (var8) {
                  var10 = 112997155 / (3) * 914081285
                     + (1960369307)
                     + (-1193747840)
                     - 1194206005;
               } else {
                  var10 = 2033064064 / 14 * -1762395807 / 16
                     ^ -158782648;
               }
               continue;
         }

         switch (var10) {
            case -838506524:
            default:
               return (boolean)var10000;
            case -838506523:
               gn.r(
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)400044915L ^ true)
               );
               return (boolean)((int)-1538947198L ^ true);
         }
      }
   }

   private boolean h() {
      int var4 = -2011887853 + -1761409904 + 106192814;

      while (true) {
         switch (var4) {
            case 627862352:
               U.c(-13393);
               var4 = Math.max(1617660642, 1241599870) + (-475065356);
               break;
            case 627862353:
            default:
               BlockPos var1 = this.u();
               if (var1 != null) {
                  var4 = 1697524206;
                  var4 = sQ.aV(var4, 1242378442);
               } else {
                  var4 = -1011514635;
                  var4 = sQ.aU(var4, 1807173994);
               }

               while (true) {
                  switch (var4) {
                     case 496193952:
                        throw null;
                     case 496193953:
                        Box var2 = this.y.getBoundingBox();
                        Boolean var3 = jV.g(var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var1.getX(), var1.getY(), var1.getZ());
                        if (var3 != null) {
                           var4 = 1893206695;
                           var4 = sQ.aY(var4, -1393328513);
                           switch (var4) {
                              case -1571783971:
                                 gc.c(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("e1rl9n6qt2hvp", 32) ^ -6860484467261093895L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("puhonv9on2mf", 32) ^ 5522319964625406671L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6d076tu0l9uc", 32) ^ 4378632672596633548L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3mdri0k7558c4", 32) ^ 8878690556424921476L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("b5msm1ma9qcvq", 32) ^ -8269851305663712262L)
                                 );
                              case -1571783970:
                              default:
                                 return var3;
                           }
                        }

                        var4 = (-1011514635) - 1643242407 + (-1144016298);
                        break;
                     case 496193954:
                     default:
                        if (this.y != null) {
                           var4 = 1961767222;
                           var4 = sQ.aW(var4, -289396442);
                        } else {
                           var4 = (-1011514635) - (1643242407) + -1144016298;
                        }
                        break;
                     case 496193955:
                        if (jV.a()) {
                           var4 = 1810272293;
                           var4 = sQ.aX(var4, 933490967);
                        } else {
                           var4 = (-1011514635) - (1643242407) + (-1144016298);
                        }
                        break;
                     case 496193956:
                        return this.y
                           .getBoundingBox()
                           .intersects(
                              new Box(this.u())
                                 .expand(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5552vv86nj5kg", 32) ^ 7857347225401985064L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1qfu7eho2f5us", 32) ^ 2107622453544458204L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6qaq6s6321qb8", 32) ^ 5959949715602012112L)
                                 )
                           );
                  }
               }
         }
      }
   }

   public static int[] i(double var0, double var2, float var4) {
      label44: {
         int var18 = Math.max(-1818034149, -481663126) / (13) / 4
            - 1713018856;
         int[] var5;
         switch (var18) {
            case -1722281608:
            default:
               var5 = jV.e(var0, var2, var4);
               if (var5 != null) {
                  var18 = -1540682086;
                  var18 = sQ.cy(var18, -1011266619);
               } else {
                  var18 = (-1036722605 ^ -1445444783 ^ -379938919) - 51856747;
               }
               break;
            case -1722281607:
               break label44;
         }

         label39:
         while (true) {
            switch (var18) {
               case 2141111598:
                  return var5;
               case 2141111599:
                  break label39;
               case 2141111600:
                  double var6 = Math.hypot(var0, var2);
                  if (var6 < Double.longBitsToDouble(Long.parseUnsignedLong("5md28dpsmtf15", 32) ^ 7315128486192697768L)) {
                     var18 = (1698299097) * (-308481285) / 10
                        ^ -1668618684;
                  } else {
                     var18 = -1528664319 / 7 - (1433639698);
                  }

                  switch (var18) {
                     case -1652020316:
                     default:
                        int[] var23 = new int[2];
                        var23[0] = 0;
                        var23[1] = 0;
                        return var23;
                     case -1652020315:
                        double var8 = Math.toRadians(var4);
                        double var10 = Math.sin(var8);
                        double var12 = Math.cos(var8);
                        double var14 = (-var0 * var10 + var2 * var12) / var6;
                        double var16 = (var0 * var12 + var2 * var10) / var6;
                        int[] var10000 = new int[2];
                        var10000[0] = j(var14);
                        var10000[1] = j(var16);
                        return var10000;
                     case -1652020314:
                        return new int[0];
                  }
               case 2141111601:
               default:
                  if (var5.length == 2) {
                     var18 = Math.max(1182399888, -1808631148)
                        - (-1080429568)
                        + -121717858;
                  } else {
                     var18 = -1036722605;
                     var18 = sQ.cz(var18, 836842754);
                  }
            }
         }
      }

      kM.o(Long.parseUnsignedLong("ap9dn1drekfep", 32) ^ 6006193268161102374L, 2);
      ct.D(
         100,
         -7,
         -7959,
         -1,
         2,
         2
      );
      return rb.m(
         1000,
         11,
         8,
         Float.intBitsToFloat(1065353216),
         100
      );
   }

   private static int j(double var0) {
      int var2 = -1981077954;
      var2 = sQ.bD(var2, -1637555108);

      int var10000;
      label27:
      while (true) {
         switch (var2) {
            case 464693562:
               var10000 = 1;
               var2 = 710641655;
               var2 = sQ.bA(var2, 902703063);
               break label27;
            case 464693563:
               mD.i(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(0));
               tB.l(Long.parseUnsignedLong("9e9trcu03blij", 32) ^ -7554863796683680174L);
            case 464693566:
               var10000 = 0;
               var2 = 710641655;
               var2 = sQ.bC(var2, -2097821494);
               break label27;
            case 464693564:
               if (var0 < Double.longBitsToDouble(Long.parseUnsignedLong("9b3otr8odq0hh", 32) ^ 3051017163949636146L)) {
                  var2 = 25223452;
                  var2 = sQ.bB(var2, 2007422212);
               } else {
                  var2 = Math.max(
                        1967720231 * -1214643043, 325051141
                     )
                     - 615077293;
               }
               break;
            case 464693565:
            default:
               if (var0 > Double.longBitsToDouble(Long.parseUnsignedLong("bbaunabl3ej1c", 32) ^ -8470240129242614737L)) {
                  var2 = 458710650;
                  var2 = sQ.bz(var2, -885201020);
               } else {
                  var2 = -470297056;
                  var2 = sQ.by(var2, -578361903);
               }
               break;
            case 464693567:
               var10000 = -1;
               var2 = Math.max(710641655 + (-1212147976), 1843072706) + (409669382);
               break label27;
         }
      }

      switch (var2) {
         case -2042225207:
            ap.a();
            cb.d(
               Double.longBitsToDouble(Long.parseUnsignedLong("4ns9mivhlsmrv", 32) ^ 8359022409358924671L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ba0jeof0tt6hj", 32) ^ 788814671793527347L)
            );
         case -2042225208:
         default:
            return var10000;
      }
   }

   private boolean k() {
      int var3 = (204133741) - 606438315 ^ 1489561792;

      while (true) {
         switch (var3) {
            case -1328695044:
               if (this.y.getBlockZ() == this.c.getZ()) {
                  var3 = Math.max(-483392209, 716980839) ^ -1703806310;
               } else {
                  var3 = (1522363625 + (-513127128) + (422534602)) / 12
                     + -1448009298;
               }
               break;
            case -1328695043:
               if (Math.abs(this.y.getY() - this.c.getY()) > Double.longBitsToDouble(Long.parseUnsignedLong("cdsds62geb4bq", 32) ^ -484762780041509631L)) {
                  var3 = 1522363625;
                  var3 = sQ.bk(var3, 2144040138);
               } else {
                  var3 = -1352302518;
                  var3 = sQ.bj(var3, -474984822);
               }
               break;
            case -1328695042:
               qa.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("51ko891g6cbn8", 32) ^ -1210614767884554520L),
                  1,
                  (boolean)(0)
               );
               iO.a();
               return (boolean)((int)-411374805L ^ true);
            case -1328695041:
               if (this.y.getBlockX() == this.c.getX()) {
                  var3 = -553305593 * (939956289) ^ -613610901 ^ -179220144;
               } else {
                  var3 = 1522363625;
                  var3 = sQ.bi(var3, -205673012);
               }
               break;
            case -1328695040:
               return (boolean)((int)2114307607L ^ true);
            case -1328695039:
               Vec3d var1 = this.y.getVelocity();
               Boolean var2 = jV.h(
                  this.y.isOnGround(),
                  this.y.getBlockX(),
                  this.y.getBlockZ(),
                  this.y.getX(),
                  this.y.getY(),
                  this.y.getZ(),
                  var1.x,
                  var1.z,
                  this.c.getX(),
                  this.c.getY(),
                  this.c.getZ()
               );
               if (var2 != null) {
                  var3 = 1494383041;
                  var3 = sQ.bm(var3, 974369692);
               } else {
                  var3 = -1297387766;
                  var3 = sQ.bl(var3, 1793666959);
               }

               switch (var3) {
                  case 2122577704:
                     qL.a();
                     as.n(
                        (boolean)(1),
                        0,
                        (boolean)(1),
                        Float.intBitsToFloat(-1082130432),
                        (boolean)((int)-1792823701L ^ true)
                     );
                  case 2122577705:
                     return cb.f(
                        this.y.getX(),
                        this.y.getZ(),
                        var1.x,
                        var1.z,
                        Double.longBitsToDouble(Long.parseUnsignedLong("7721pt3l234fu", 32) ^ 5506506908746556109L),
                        this.c.getX(),
                        this.c.getX() + 1,
                        this.c.getZ(),
                        this.c.getZ() + 1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("1jpki9alfsm13", 32) ^ 1866339944985679907L)
                     );
                  case 2122577706:
                  default:
                     return var2;
               }
            case -1328695038:
            default:
               if (this.y.isOnGround()) {
                  var3 = (-1951489423 / (10) ^ 1567718509) - -127826400;
               } else {
                  var3 = (1522363625 + (-513127128) + (422534602))
                        / (12)
                     + -1448009298;
               }
         }
      }
   }

   private void l(boolean var1) {
      int var2 = Math.max(Math.max(854957449, 198526226), 511563951)
         - (1331653770)
         - (1301171964);

      while (true) {
         switch (var2) {
            case -1777868286:
               if (!this.m()) {
                  var2 = -152571873;
                  var2 = sQ.o(var2, -1732892080);
               } else {
                  var2 = 1002520012 - (-1514579001);
               }
               break;
            case -1777868285:
            default:
               if (this.A != null) {
                  var2 = 1431123337;
                  var2 = sQ.n(var2, 2065199425);
               } else {
                  var2 = 14709693;
                  var2 = sQ.m(var2, 2022613821);
               }
               break;
            case -1777868284:
               this.A.a = var1;
               this.A.b = this.A.c = 0;
               return;
            case -1777868283:
               if (this.A == null) {
                  var2 = -1765724063;
                  var2 = sQ.q(var2, 900979560);
               } else {
                  var2 = (-1891435808 ^ 1356927225 ^ -2137994330)
                     - -1405429500
                     + (-485516983);
               }
               break;
            case -1777868282:
               gM.a();
            case -1777868280:
               this.A = new lY(this, this.y.input);
               this.y.input = this.A;
               var2 = (-1891435808 ^ 1356927225 ^ -2137994330)
                  - -1405429500
                  + (-485516983);
               break;
            case -1777868281:
               this.n();
               var2 = 14709693;
               var2 = sQ.p(var2, 1364613902);
         }
      }
   }

   private boolean m() {
      int var3 = -2092202768;
      var3 = sQ.bP(var3, -1372822167);
      switch (var3) {
         case 491675779:
            ey.c(0, 1, Float.intBitsToFloat(0));
            ap.p(
               11,
               -4,
               4,
               Double.longBitsToDouble(Long.parseUnsignedLong("6bl7si5v67a2p", 32) ^ 2735651525495072857L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dftcr771n7koi", 32) ^ -1727804209632128238L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fe78hoa24d3n6", 32) ^ 3980357172805930726L)
            );
         case 491675780:
         default:
            Input var1 = this.y.input;
            var3 = 1317813834;
            var3 = sQ.bI(var3, -1052001162);

            label44:
            while (true) {
               DelegatingInput var2;
               switch (var3) {
                  case -1599066310:
                     var2 = (DelegatingInput)var1;
                     if (var2 == this.A) {
                        var3 = Math.max(
                              ((2117107807) + -669326003 - 129777823)
                                 * 822000307,
                              -1848829587
                           )
                           + (1898567293);
                     } else {
                        var3 = -1662391688;
                        var3 = sQ.bL(var3, -491387070);
                     }
                     break;
                  case -1599066309:
                     return (boolean)((int)-760807097L ^ true);
                  case -1599066308:
                  default:
                     if (var1 instanceof DelegatingInput) {
                        var3 = 1773644607;
                        var3 = sQ.bK(var3, 1216887158);
                     } else {
                        var3 = -794179955;
                        var3 = sQ.bJ(var3, 1643303736);
                     }
                     continue;
                  case -1599066307:
                     return (boolean)((int)1696803135L ^ true);
               }

               while (true) {
                  int var10000;
                  switch (var3) {
                     case -1827524461:
                        throw null;
                     case -1827524460:
                     default:
                        if (!var2.isDead()) {
                           var3 = Math.max(
                                 Math.max(
                                    -759493071 / (6),
                                    797354305
                                 ),
                                 905493264
                              )
                              - (-1561949574);
                        } else {
                           var3 = 1781191841;
                           var3 = sQ.bM(var3, -373877726);
                        }
                        continue;
                     case -1827524459:
                        var10000 = 0;
                        var3 = (
                                 (-1384451706) / 16
                                    - -849586272
                                    - 1707246994
                              )
                              / (14)
                           ^ 393562169;
                        break;
                     case -1827524458:
                        var10000 = 1;
                        var3 = -1384451706;
                        var3 = sQ.bN(var3, -829553683);
                        break;
                     case -1827524457:
                        var1 = var2.delegate();
                        var3 = 1317813834;
                        var3 = sQ.bO(var3, -1228491188);
                        continue label44;
                  }

                  switch (var3) {
                     case -326131116:
                        throw null;
                     case -326131115:
                     default:
                        return (boolean)var10000;
                  }
               }
            }
      }
   }

   private void n() {
      int var1 = -923051315;
      var1 = sQ.ch(var1, -479707253);

      while (true) {
         switch (var1) {
            case -701166754:
               return;
            case -701166753:
            default:
               if (this.A != null) {
                  var1 = 599611081;
                  var1 = sQ.cg(var1, -2130011242);
               } else {
                  var1 = -910043020
                        / (2)
                        / 10
                        / (5)
                     - 1004866948
                     + (312800624);
               }
               break;
            case -701166752:
               throw null;
            case -701166751:
               DelegatingInput.spliceOut(this.y, this.A);
               this.A = null;
               var1 = -910043020 / 2 / 10 / 5
                  - 1004866948
                  + (312800624);
         }
      }
   }

   private void o() {
      int var1 = 1463495516;
      var1 = sQ.bx(var1, 461270087);

      while (true) {
         switch (var1) {
            case -1798612918:
            default:
               this.u = this.u + (Long.parseUnsignedLong("4lebb1tk4p5vn", 32) ^ 5384452543416670198L);
               this.o = (boolean)(0);
               this.n();
               this.B.q(MinecraftClient.getInstance());
               if (this.y != null) {
                  var1 = (1739414751 + (-1759387626) ^ -678097183)
                     + (-1920758900)
                     - (1020298100)
                     - (-448667169);
               } else {
                  var1 = 2034672892;
                  var1 = sQ.bs(var1, 1359568378);
               }
               break;
            case -1798612917:
               if (this.y.getInventory().getSelectedSlot() == this.j) {
                  var1 = -744675951;
                  var1 = sQ.bv(var1, 447136642);
               } else {
                  var1 = 2034672892;
                  var1 = sQ.bu(var1, 416244788);
               }
               break;
            case -1798612916:
               return;
            case -1798612915:
               if (this.j >= 0) {
                  var1 = (-1797470861) / 9 * 939468337 * (-79571141)
                     - 1358416541;
               } else {
                  var1 = 2034672892;
                  var1 = sQ.bt(var1, -2128864239);
               }
               break;
            case -1798612914:
               this.y.getInventory().setSelectedSlot(this.i);
               var1 = 2034672892;
               var1 = sQ.bw(var1, 994709879);
               break;
            case -1798612913:
               this.j = -1;
               return;
         }
      }
   }

   private void p(String var1) {
      this.v = var1;
      this.a = kf.e;
      this.o();
   }

   public void q() {
      int var1 = (402946437) / 10 - (1323219697);

      while (true) {
         switch (var1) {
            case -1282925055:
               return;
            case -1282925054:
            default:
               if (this.s()) {
                  var1 = 1836256550 + (-929388234) ^ -2054838183;
               } else {
                  var1 = (-1643466317 * (-966296043) ^ -1371630410 ^ 1535554993)
                        * -1518157947
                     ^ -185502388;
               }
               break;
            case -1282925053:
               aX.k(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1056964608),
                  Float.intBitsToFloat(0)
               );
               eJ.h(Double.longBitsToDouble(Long.parseUnsignedLong("4rluuhrp747ko", 32) ^ 8225787949949787800L));
            case -1282925051:
               this.p("climb cancelled");
               var1 = -1954941030;
               var1 = sQ.ci(var1, -1918241830);
               break;
            case -1282925052:
               this.o();
               var1 = -1954941030;
               var1 = sQ.cj(var1, 2031426522);
         }
      }
   }

   public kf r() {
      return this.a;
   }

   public boolean s() {
      int var1 = -1460692621;
      var1 = sQ.b(var1, -411514096);

      while (true) {
         int var10000;
         switch (var1) {
            case -857225721:
            default:
               if (this.a != kf.b) {
                  var1 = ((757071359) + (400940378))
                        * 1346175299
                        * (-1642889681)
                     ^ 1868079309;
               } else {
                  var1 = (-230538754) * -481295437
                     - -1528020217
                     + (-2056822389)
                     + -403535635;
               }
               continue;
            case -857225720:
               if (this.a == kf.c) {
                  var1 = -230538754;
                  var1 = sQ.a(var1, -1701808896);
               } else {
                  var1 = ((722337057) / (2) - 1812165879 ^ 480233844)
                        - (2022565740)
                     ^ -261513336;
               }
               continue;
            case -857225719:
               var10000 = 0;
               var1 = Math.max((-691302023) * -1015787199, 1896851489)
                  + (1915646146);
               break;
            case -857225718:
               ly.I(
                  1,
                  1000,
                  Double.longBitsToDouble(Long.parseUnsignedLong("7qqvdrqucags8", 32) ^ -4797479437127564408L)
               );
               pk.o(2);
               return (boolean)((int)615951899L ^ true);
            case -857225717:
               var10000 = 1;
               var1 = Math.max(-691302023 * -1015787199, 1896851489) + 1915646146;
         }

         switch (var1) {
            case -482469661:
            default:
               return (boolean)var10000;
            case -482469660:
               as.s(
                  2,
                  (boolean)((int)155369042L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(1),
                  9
               );
               iC.s(-1, 0, 3);
               return (boolean)((int)429973291L ^ true);
         }
      }
   }

   public String t() {
      return this.v;
   }

   public BlockPos u() {
      int var1 = 1669100725;
      var1 = sQ.f(var1, 1964420741);

      BlockPos var10000;
      label20:
      while (true) {
         switch (var1) {
            case -1567612251:
               lo.a();
               com.nnpg.aliceclient.access.b.C.h();
               var1 = (-430263017) / 2 - -1104833203 ^ 1142213617;
               break;
            case -1567612250:
               var10000 = null;
               var1 = 879100417;
               var1 = sQ.e(var1, -423401080);
               break label20;
            case -1567612249:
            default:
               if (this.c == null) {
                  var1 = 569409662;
                  var1 = sQ.d(var1, -761331787);
               } else {
                  var1 = -1231796405;
                  var1 = sQ.c(var1, 1018188489);
               }
               break;
            case -1567612248:
               var10000 = this.c.down();
               var1 = (879100417) * (-1433514627) / 7
                  + -381889178
                  - -223989466
                  - (1539659030);
               break label20;
         }
      }

      switch (var1) {
         case -1671276192:
         default:
            return var10000;
         case -1671276191:
            throw null;
      }
   }

   public void v() {
      int var1 = (-1398704432) + (1606794814) - -873770391 + (31223513);

      while (true) {
         switch (var1) {
            case 1113084284:
               this.n = (boolean)(1);
               this.a = kf.c;
               var1 = (-645250403 + (-723163651) ^ -1914895978)
                     / (14)
                     * 1580678897
                  ^ -2138867853;
               break;
            case 1113084285:
               return;
            case 1113084286:
            default:
               if (this.s()) {
                  var1 = -1254859795 * (1986335745) / 2 ^ 1697234570;
               } else {
                  var1 = (-645250403 + (-723163651) ^ -1914895978)
                        / 14
                        * 1580678897
                     ^ -2138867853;
               }
               break;
            case 1113084287:
               throw null;
         }
      }
   }

   public void w(MinecraftClient var1) {
      this.B.U(var1);
   }

   public float x(float var1) {
      return this.B.C(var1);
   }

   public boolean y() {
      int var1 = Math.max(-1702421358, -1430308328) * -1315883531 / (15)
         ^ -2070201209;

      while (true) {
         int var10000;
         switch (var1) {
            case -1944518570:
               if (this.B.B()) {
                  var1 = (-104383602) / (7) * 1150240865 / 2
                     - 1616308597;
               } else {
                  var1 = Math.max(992131756, -1016568669) + 1358316973;
               }
               continue;
            case -1944518569:
               throw null;
            case -1944518568:
               var10000 = 1;
               var1 = ((Math.max(-1123802391, -995642991) ^ -1385575185) + 1682226464)
                     / 16
                  + -1931664805;
               break;
            case -1944518567:
               var10000 = 0;
               var1 = -1123802391;
               var1 = sQ.bH(var1, 1065063625);
               break;
            case -1944518566:
            default:
               if (this.A == null) {
                  var1 = -1030115665;
                  var1 = sQ.bG(var1, 748912472);
               } else {
                  var1 = -104383602;
                  var1 = sQ.bF(var1, -970400296);
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case -1984014843:
               default:
                  return (boolean)var10000;
               case -1984014842:
                  pc.c(
                     Double.longBitsToDouble(Long.parseUnsignedLong("ccbrpas5sbmvm", 32) ^ 8781871213162388470L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("b4q6makvdg6bd", 32) ^ -8243603456286779027L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("e3mq03k7m84q6", 32) ^ -6783757920147074234L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("24cbjja9q2hjp", 32) ^ -7079250031510731143L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("as4q4omkomj1o", 32) ^ 1288949534101818424L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("4rs67pp5qfgb7", 32) ^ 996641106402197863L),
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(1065353216)
                  );
                  var1 = -250871691;
                  var1 = sQ.bE(var1, -1829980510);
            }
         }
      }
   }

   public void z(int var1, int var2, int var3, int var4) {
      int var6 = Math.max(-1981983403, 702641529) ^ 37079943 ^ 300458193;
      Boolean var5;
      switch (var6) {
         case 977018415:
         default:
            var5 = jV.k(this.s(), var1, var2, var3, var4, this.m, this.l, this.k, this.j);
            if (var5 != null) {
               var6 = 872150447;
               var6 = sQ.ba(var6, -221287276);
            } else {
               var6 = 53671836;
               var6 = sQ.aZ(var6, -199178228);
            }
            break;
         case 977018416:
            throw null;
      }

      while (true) {
         switch (var6) {
            case 1668309798:
            default:
               if (var5) {
                  var6 = 404172425;
                  var6 = sQ.bc(var6, 1322885954);
               } else {
                  var6 = 972129328;
                  var6 = sQ.bb(var6, 786449250);
               }
               break;
            case 1668309799:
               if (var3 == this.k) {
                  var6 = -1078952404;
                  var6 = sQ.bg(var6, -1424904838);
               } else {
                  var6 = 877933608;
                  var6 = sQ.bf(var6, 54690521);
               }
               break;
            case 1668309800:
               bB.m(
                  1,
                  2,
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)(0)
               );
               pq.a();
               return;
            case 1668309801:
               if (var1 == this.m) {
                  var6 = (-1286473606)
                     - 823629727
                     - -315978550
                     + (-1706391189)
                     + 873858482;
               } else {
                  var6 = -788388618 + (-1838268873);
               }
               break;
            case 1668309802:
               return;
            case 1668309803:
               if (var4 == this.j) {
                  var6 = (-1581531372 - (-1056429245)) * 1577159219 * 1020925697
                        + (-1460404112)
                     ^ 216703267;
               } else {
                  var6 = -788388618 + (-1838268873);
               }
               break;
            case 1668309804:
               if (this.s()) {
                  var6 = -1795597005;
                  var6 = sQ.bd(var6, -1966099468);
               } else {
                  var6 = -788388618 + -1838268873;
               }
               break;
            case 1668309805:
               return;
            case 1668309806:
               if (var2 == this.l) {
                  var6 = Math.max(
                        (-1271874345) / (7) / (13) + -1395479229,
                        1431489259
                     )
                     ^ 908241356;
               } else {
                  var6 = 877933608;
                  var6 = sQ.be(var6, -984738951);
               }
               break;
            case 1668309807:
               this.p = (boolean)(1);
               var6 = ((972129328 + 397162454) * (-1842050079) + (1799547899))
                     / 2
                  ^ 1474974858;
               break;
            case 1668309808:
               this.p = (boolean)(1);
               var6 = 877933608;
               var6 = sQ.bh(var6, -1909819543);
         }
      }
   }

   public void A(int var1, int var2, List<?> var3) {
      int var4 = -1290052488;
      var4 = sQ.br(var4, 1897758004);

      while (true) {
         switch (var4) {
            case 1765645572:
               this.B(var1, var2, 36 + this.j, var3.get(36 + this.j));
               var4 = (952504987 - -695647472 + -1345878927) / 7
                  ^ 1806662250;
               break;
            case 1765645573:
               if (this.j >= 0) {
                  var4 = 1048700725;
                  var4 = sQ.bq(var4, -1911533768);
               } else {
                  var4 = 682197238;
                  var4 = sQ.bp(var4, 461934721);
               }
               break;
            case 1765645574:
            default:
               if (var3 != null) {
                  var4 = 1196650715;
                  var4 = sQ.bo(var4, -1398545788);
               } else {
                  var4 = 682197238;
                  var4 = sQ.bn(var4, -989794290);
               }
               break;
            case 1765645575:
               return;
            case 1765645576:
               bR.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("74o1pn4vq5ivn", 32) ^ 8241650785887374327L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9ligbdmp5pde5", 32) ^ 2677965494196942277L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("178dm6brlnnsm", 32) ^ 6017853857111728022L),
                  1
               );
               GrimCombatCoordinator.abortEmergencyMainhandBridge(Long.parseUnsignedLong("245iqfav86ik7", 32) ^ -2456250130005969544L);
               return;
            case 1765645577:
               if (var3.size() > 36 + this.j) {
                  var4 = ((-1830748021) * (-1616364131) ^ -1256708748) / (7)
                     + 1870369127;
               } else {
                  var4 = (952504987 - (-695647472) + -1345878927)
                        / 7
                     ^ 1806662250;
               }
         }
      }
   }

   public void B(int var1, int var2, int var3, Object var4) {
      int var7 = ((-1979867761) + 234712834 ^ 705879296)
         - (1693232070)
         - 1606140243;

      while (true) {
         int var10000;
         switch (var7) {
            case -113154954:
               var10000 = 0;
               var7 = 767572996 * (-902697607)
                  + -1625271244
                  + 1885092211;
               break;
            case -113154953:
               ey.k(0, -2, 0, -1);
               jn.x(Double.longBitsToDouble(Long.parseUnsignedLong("b1lol378bv2j0", 32) ^ -1084499884645578144L), 15);
               return;
            case -113154952:
            default:
               if (var4 instanceof ItemStack) {
                  var7 = 2079070512;
                  var7 = sQ.cA(var7, 918185811);
               } else {
                  var7 = 571466725
                        - -1275054925
                        - (-331056024)
                        + -1252701183
                        + (-522012084)
                     ^ -515744415;
               }
               continue;
            case -113154951:
               ItemStack var6 = (ItemStack)var4;
               if (!var6.isOf(this.d)) {
                  var7 = 571466725
                        - -1275054925
                        - (-331056024)
                        + -1252701183
                        + -522012084
                     ^ -515744415;
                  continue;
               }

               var7 = 129906603;
               var7 = sQ.cB(var7, 945932439);
               switch (var7) {
                  case -1358360598:
                  default:
                     var10000 = 1;
                     var7 = -1280678154;
                     var7 = sQ.cC(var7, -1402653729);
                     break;
                  case -1358360597:
                     throw null;
               }
         }

         int var5;
         Boolean var8;
         switch (var7) {
            case 1269604235:
            default:
               var5 = var10000;
               var8 = jV.l(this.s(), this.p, var1, var2, var3, (boolean)var5, this.m, this.l, this.j);
               if (var8 != null) {
                  var7 = -1875044465;
                  var7 = sQ.cD(var7, 1782404281);
               } else {
                  var7 = (914979930) / 9 + (-1486815068);
               }
               break;
            case 1269604236:
               kx.q(
                  256,
                  Double.longBitsToDouble(Long.parseUnsignedLong("aoi9hlp92gpb6", 32) ^ -7806653854297594522L),
                  -1,
                  2,
                  1
               );
               return;
         }

         while (true) {
            switch (var7) {
               case -1385150632:
                  if (this.s()) {
                     var7 = 1209114475;
                     var7 = sQ.cG(var7, 1365284457);
                  } else {
                     var7 = -229360221;
                     var7 = sQ.cF(var7, 524197085);
                  }
                  break;
               case -1385150631:
                  this.q = (boolean)(1);
                  var7 = (-229360221) * 2047603601 / (7) ^ 1107670468;
                  break;
               case -1385150630:
               default:
                  if (var8) {
                     var7 = (-1997178223) + (1935712347) ^ 1361468848;
                  } else {
                     var7 = 1154902763 * (-161293651) + -779622253;
                  }
                  break;
               case -1385150629:
                  return;
               case -1385150628:
                  this.q = (boolean)(1);
                  var7 = 1060124281;
                  var7 = sQ.cE(var7, -1229654009);
                  break;
               case -1385150627:
                  if (var5 != 0) {
                     var7 = Math.max(-1596823303, -995045719)
                        ^ 2000139183
                        ^ 519518815;
                  } else {
                     var7 = (-229360221) * (2047603601) / (7) ^ 1107670468;
                  }
                  break;
               case -1385150626:
                  if (var1 == this.m) {
                     var7 = (-1920714463 / 16 + -589346309 ^ -1190548578)
                        - -1085415761;
                  } else {
                     var7 = -229360221;
                     var7 = sQ.cI(var7, 352943385);
                  }
                  break;
               case -1385150625:
                  throw null;
               case -1385150624:
                  if (var3 == (36) + this.j) {
                     var7 = -787320627 - 835037768 + -2123495605 - (1934263923);
                  } else {
                     var7 = -229360221 * 2047603601 / 7 ^ 1107670468;
                  }
                  break;
               case -1385150623:
                  if (var2 >= this.l) {
                     var7 = -1664308907;
                     var7 = sQ.cJ(var7, -1793155308);
                  } else {
                     var7 = (-229360221) * (2047603601) / 7
                        ^ 1107670468;
                  }
                  break;
               case -1385150622:
                  return;
               case -1385150621:
                  if (this.p) {
                     var7 = -201348879;
                     var7 = sQ.cH(var7, -1859201727);
                  } else {
                     var7 = -229360221 * (2047603601) / 7 ^ 1107670468;
                  }
            }
         }
      }
   }

   public boolean C(Hand var1, BlockHitResult var2) {
      int var3 = Math.max(
            Math.max(529966227 ^ -1282792118, -428317433) + -930385232,
            -152840654
         )
         - (1257414728);

      int var10000;
      label45:
      while (true) {
         switch (var3) {
            case -1410255389:
               if (var1 == Hand.MAIN_HAND) {
                  var3 = 119330257;
                  var3 = sQ.t(var3, 1942755982);
               } else {
                  var3 = -1997655328 - 127893870 + (1534599073) + (-819305261);
               }
               break;
            case -1410255387:
               var10000 = 1;
               var3 = Math.max(-1163096737, 1965950799) - (857553579);
               break label45;
            case -1410255386:
               var10000 = 0;
               var3 = -1163096737;
               var3 = sQ.x(var3, 833103272);
               break label45;
            case -1410255385:
               if (this.g.test(var2)) {
                  var3 = 1341008751;
                  var3 = sQ.w(var3, -347104414);
               } else {
                  var3 = (-1997655328) - 127893870 + 1534599073 + (-819305261);
               }
               break;
            case -1410255384:
               com.nnpg.aliceclient.access.b.O.a();
               jV.m(
                  -1,
                  (boolean)(0),
                  100,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ah2qqqdcce8q8", 32) ^ 1692045948781798216L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cj7ua4qj50qua", 32) ^ -689109950616540214L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("enm8aplp3ckg0", 32) ^ -3158981786122956288L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("agvt37nsda1hn", 32) ^ -7525616965749766601L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8f8iht2rbkv8d", 32) ^ -5169479362327970547L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5s11vrh0foour", 32) ^ 2162923936260318171L),
                  (boolean)((int)-1881231886L ^ true),
                  10,
                  -6,
                  1,
                  -2
               );
            case -1410255388:
               if (!this.n) {
                  var3 = Math.max(
                        -1089877187 / 4 + (-2116314105), -2088119432
                     )
                     + (978528012);
               } else {
                  var3 = -1997655328 - (127893870) + (1534599073) + -819305261;
               }
               break;
            case -1410255383:
               if (var2 != null) {
                  var3 = (772364414 * (445869497) - (1462751513) + 1133250019)
                        * -253675043
                     + (1199467123);
               } else {
                  var3 = -1997655328;
                  var3 = sQ.u(var3, -257894224);
               }
               break;
            case -1410255382:
            default:
               if (this.s()) {
                  var3 = -679559379;
                  var3 = sQ.s(var3, -1345533980);
               } else {
                  var3 = -1997655328;
                  var3 = sQ.r(var3, 2039389061);
               }
               break;
            case -1410255381:
               if (this.e.getAsBoolean()) {
                  var3 = Math.max(-780865601 * 1140162365, 997048829)
                     ^ -244919196;
               } else {
                  var3 = -1997655328;
                  var3 = sQ.v(var3, 335700222);
               }
         }
      }

      switch (var3) {
         case 1108397219:
            mj.d(Long.parseUnsignedLong("f08h0mjbi7q4f", 32) ^ -1143315394323027827L);
            dn.d();
            return (boolean)(0);
         case 1108397220:
         default:
            return (boolean)var10000;
      }
   }

}
