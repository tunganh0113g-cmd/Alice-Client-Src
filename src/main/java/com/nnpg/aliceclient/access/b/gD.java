package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.NameProtectionBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.NametagUtils;
import com.nnpg.aliceclient.render.Render2DContext;
import com.nnpg.aliceclient.utils.BlockUtils;
import com.nnpg.aliceclient.utils.ChatUtils;
import com.nnpg.aliceclient.utils.FindItemResult;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.Rotations;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public final class gD {
   private static final Direction[] a;
   private static final int b = 20;
   private static final int c = 8;
   private static final int d = 20;
   private static final int e = 3;
   private static final int f = 8;
   private static final double g = 0.0625;
   private static final double h = 0.45;
   private final oD i;
   private final MinecraftClient j = MinecraftClient.getInstance();
   private final Map<BlockPos, kU> k = new HashMap<>();
   private final List<sK> l = new ArrayList<>();
   private final ConcurrentLinkedQueue<vd> m = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<Integer> n = new ConcurrentLinkedQueue<>();
   private int o;
   private int p;
   private boolean q;
   private int r;
   private float s;
   private float t;
   private dW u;
   private ji v;
   private gR w;
   private BlockPos x;
   private int y;
   private gR z;
   private Vec3d A;
   private Box B;
   private boolean C;
   private boolean D;
   private boolean E;
   private int F = -1;
   private int G;
   private long H;
public gD(oD var1) {
      this.i = var1;
   }

   public void a() {
      this.k.clear();
      this.l.clear();
      this.m.clear();
      this.n.clear();
      this.w = null;
      this.A = null;
      this.B = null;
      this.C = (boolean)(0);
      this.x = null;
      this.y = 0;
      this.p = 0;
      this.G = 0;
      this.H = Long.parseUnsignedLong("2kl18vc5cubcm", 32) ^ 3050107906319920534L;
      this.O();
   }

   public int b() {
      return this.o;
   }

   public BlockPos c() {
      return this.x;
   }

   public int d() {
      return this.y;
   }

   public boolean e() {
      int var1 = -1094116490 - (1909443843) + 712293854 - (-455227215);

      while (true) {
         switch (var1) {
            case -1836039272:
               GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
               if (this.o - this.r <= (3)) {
                  var1 = -970938749;
                  var1 = gU.ay(var1, -592634018);
               } else {
                  var1 = 1768500701;
                  var1 = gU.ax(var1, 1453630291);
               }
               break;
            case -1836039271:
               if (this.j.world == null) {
                  var1 = (678824927 - (1134455670))
                        / (14)
                        * -187148757
                     ^ -1774270019;
               } else {
                  var1 = 1360121561;
                  var1 = gU.au(var1, 2042385309);
               }
               break;
            case -1836039270:
               return (boolean)(0);
            case -1836039269:
               return (boolean)(1);
            case -1836039268:
               this.a();
               return (boolean)((int)-1375896246L ^ true);
            case -1836039267:
               throw null;
            case -1836039266:
               this.O();
               return (boolean)(0);
            case -1836039265:
               if (this.u != null) {
                  var1 = -6873665 * -2021673083 * 1922287325 / 7
                     - 2097932755;
               } else {
                  var1 = 789674804;
                  var1 = gU.aw(var1, 1626824632);
               }
               break;
            case -1836039264:
            default:
               if (this.j.player != null) {
                  var1 = 753062449;
                  var1 = gU.at(var1, 1750466344);
               } else {
                  var1 = -311276279;
                  var1 = gU.as(var1, -1340353435);
               }
               break;
            case -1836039263:
               this.o += 1;
               this.p = 0;
               this.z = null;
               this.A = this.j.player.getEyePos();
               this.B = this.j.player.getBoundingBox();
               this.P();
               this.Q();
               if (!this.q) {
                  var1 = 1776124279;
                  var1 = gU.av(var1, -986130510);
               } else {
                  var1 = -6873665 * (-2021673083) * (1922287325) / (7)
                     - 2097932755;
               }
         }
      }
   }

   public void f() {
      int var3 = 964212263 + 1711843796 + -944412372;

      while (true) {
         switch (var3) {
            case 1731643685:
               if (this.v != null) {
                  var3 = Math.max(-1804240143, 1972752113)
                     + (213707987)
                     + -454816411;
               } else {
                  var3 = 983610971;
                  var3 = gU.de(var3, 1435196619);
               }
               break;
            case 1731643686:
               ClientPlayerEntity var1 = this.j.player;
               if (var1 != null) {
                  var3 = ((1774173022) / (12) - -1090862635 ^ 1081339736)
                        / 7
                     - -1024831841;
               } else {
                  var3 = (-446915047 + (1943552379)) / 6
                     ^ 816352974;
               }

               while (true) {
                  switch (var3) {
                     case 1047964553:
                        ChatUtils.Level.values();
                        ja.a();
                     case 1047964556:
                        dW var2 = this.u;
                        this.u = null;
                        this.v = new ji(this, var1.input, var1, var2, this.i.keepCamera());
                        var1.input = this.v;
                        return;
                     case 1047964554:
                        if (var1.hasVehicle()) {
                           var3 = -971934414;
                           var3 = gU.dh(var3, 1575632023);
                        } else {
                           var3 = Math.max(-615468651, -400192330)
                              - (-996272196)
                              - -451884690;
                        }
                        break;
                     case 1047964555:
                     default:
                        if (var1.input != null) {
                           var3 = 592169534;
                           var3 = gU.dg(var3, -992664562);
                        } else {
                           var3 = -971934414;
                           var3 = gU.df(var3, 262910584);
                        }
                        break;
                     case 1047964557:
                        this.O();
                        return;
                  }
               }
            case 1731643688:
               sL.a();
            case 1731643687:
            default:
               if (this.q) {
                  var3 = (((22768161) - (921459780) ^ 1512958305) + 1091376066)
                        / 3
                     - (-1992739754);
               } else {
                  var3 = -1804240143;
                  var3 = gU.dc(var3, 520784284);
               }
               break;
            case 1731643689:
               return;
            case 1731643690:
               if (this.u != null) {
                  var3 = (661991840 - 1453079730) * (-499539149)
                     - -1235254770
                     - (1184107063);
               } else {
                  var3 = -1804240143;
                  var3 = gU.dd(var3, 567411452);
               }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void g() {
      int var8 = -969282372 - (479424729) + -1789068485;
      gR var1;

      var8 = switch (var8) {
         case 1057191709 -> throw null;
         default -> {
            var1 = this.z;
            this.z = null;
            if (var1 != null) {
               yield Math.max((-879027695) + (-1606234076), -1739674347) ^ -758167266;
            } else {
               var8 = 781846329;
               yield gU.dj(var8, 409766754);
            }
         }
      };

      while (true) {
         switch (var8) {
            case -1189960924:
               FindItemResult var2 = this.L();
               if (var2 == null) {
                  var8 = 1219226928 / (3) + 251137449;
               } else {
                  var8 = 625563212;
                  var8 = gU.du(var8, -1008494410);
               }

               while (true) {
                  switch (var8) {
                     case 657546425:
                     default:
                        return;
                     case 657546426:
                        sk.q(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1056964608));
                        var8 = 1755140042;
                        var8 = gU.di(var8, -1990684770);
                        break;
                     case 657546427:
                        boolean var3 = GrimCombatCoordinator.serverLookKnown();
                        float var4 = GrimCombatCoordinator.serverYaw();
                        float var5 = GrimCombatCoordinator.serverPitch();
                        List var6 = this.i.placementPlan();
                        this.C = (boolean)(1);
                        var8 = 603689230;
                        var8 = gU.dv(var8, 2042665455);

                        while (true) {
                           switch (var8) {
                              case -691511256:
                                 return;
                              case -691511255:
                                 this.C = (boolean)(0);
                                 var8 = -1094462300;
                                 var8 = gU.dx(var8, -1983318003);
                                 break;
                              case -691511254:
                                 iu.Q(Double.longBitsToDouble(Long.parseUnsignedLong("fqmf4u8tj6bb0", 32) ^ -4802555798587495072L));
                                 return;
                              case -691511253:
                              default:
                                 try {
                                    GrimCombatCoordinator.runEventDrivenAction(this.i.participant(), () -> {
                                       try {
                                          if (this.p != 0 || GrimCombatCoordinator.claimAction(this.i.participant())) {
                                             if (!this.s(var1, var2)) {
                                                return;
                                             }

                                             this.w = null;
                                             this.q(var1, var6, var2);
                                             if (var3 && this.p < this.u()) {
                                                this.r(var4, var1.f(), var6, var2);
                                             }

                                             if (var3 && this.p < this.u()) {
                                                this.r(var4, var5, var6, var2);
                                             }

                                             return;
                                          }
                                       } finally {
                                          if (GrimCombatCoordinator.hasSilentSlot(this.i.participant())) {
                                             GrimCombatCoordinator.restoreSilent(this.i.participant());
                                          }
                                       }
                                    });
                                 } catch (Throwable var15) {
                                    Throwable var10000 = var15;
                                    var8 = -940002519 - -1767739792;
                                    switch (var8) {
                                       case 827737273:
                                       default:
                                          while (true) {
                                             boolean var11 = false /* VF: Semaphore variable */;

                                             Throwable var7;
                                             try {
                                                var11 = true;
                                                var7 = var10000;
                                                var11 = false;
                                             } finally {
                                                if (var11) {
                                                   var8 = -940002519 - -1767739792;
                                                   switch (var8) {
                                                      case 827737272:
                                                         return;
                                                      case 827737273:
                                                      default:
                                                         continue;
                                                   }
                                                }
                                             }

                                             var8 = 229608096;
                                             var8 = gU.dy(var8, -1375646909);

                                             while (true) {
                                                switch (var8) {
                                                   case 1858385569:
                                                   default:
                                                      this.C = (boolean)(0);
                                                      throw var7;
                                                   case 1858385570:
                                                      eG.a();
                                                      var8 = (970555487) / (13)
                                                         ^ 1175258128;
                                                }
                                             }
                                          }
                                       case 827737272:
                                          return;
                                    }
                                 }

                                 var8 = -9796881;
                                 var8 = gU.dw(var8, 1022371392);
                           }
                        }
                  }
               }
            case -1189960923:
               if (!this.v.a()) {
                  var8 = (838342826 + (1154978055) ^ -290236198) + 546681276;
               } else {
                  var8 = 1418881954;
                  var8 = gU.dr(var8, 151724268);
               }
               break;
            case -1189960922:
               iB.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dkmutdnrk2nqb", 32) ^ -7316698555224072373L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ck9rna84qbgg", 32) ^ 6463012612724305424L),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kba4r82frb6d", 32) ^ -6494959384421094195L)
               );
               jV.o(
                  (boolean)((int)708632558L ^ true),
                  (boolean)(0),
                  -8,
                  7,
                  -1412,
                  10,
                  2,
                  -1,
                  1,
                  1,
                  Float.intBitsToFloat(1065353216)
               );
               return;
            case -1189960921:
               return;
            case -1189960920:
               if (this.j.player != null) {
                  var8 = Math.max(1727688016 + -1180228895, -1659539415)
                     + (748942530)
                     - -1808604733;
               } else {
                  var8 = 2008319900;
                  var8 = gU.dl(var8, -538923940);
               }
               break;
            case -1189960919:
               if (!this.ac(var1.a())) {
                  var8 = 1422593103;
                  var8 = gU.dt(var8, 416346636);
               } else {
                  var8 = 2075109627;
                  var8 = gU.ds(var8, -323755900);
               }
               break;
            case -1189960918:
               return;
            case -1189960917:
            default:
               if (this.i.safeTiming()) {
                  var8 = 781846329;
                  var8 = gU.dk(var8, -2110703308);
               } else {
                  var8 = (-1823332332 * -977885203 ^ 1777401499)
                        * 1810392923
                     + -1723508957;
               }
               break;
            case -1189960916:
               if (!this.q) {
                  var8 = -1251408759;
                  var8 = gU.dq(var8, 961188588);
               } else {
                  var8 = 1169774056;
                  var8 = gU.dp(var8, -203680298);
               }
               break;
            case -1189960915:
               if (this.w == var1) {
                  var8 = -1915054927;
                  var8 = gU.do(var8, -1146264233);
               } else {
                  var8 = ((-1251408759) - -456614111) * (-449439111) + (1728455938);
               }
               break;
            case -1189960914:
               return;
            case -1189960913:
               if (this.v != null) {
                  var8 = Math.max(
                        1119991450 * (1642313233) + 1732947438 - (603649005),
                        -1460271169
                     )
                     ^ 396293406;
               } else {
                  var8 = ((838342826) + 1154978055 ^ -290236198) + 546681276;
               }
               break;
            case -1189960912:
               if (this.j.world == null) {
                  var8 = 2008319900;
                  var8 = gU.dn(var8, -1287797692);
               } else {
                  var8 = -274930800;
                  var8 = gU.dm(var8, -1638104582);
               }
               break;
            case -1189960911:
               return;
            case -1189960910:
               return;
         }
      }
   }

   public void h() {
      int var2 = 774957519;
      var2 = gU.G(var2, 1967212806);
      ji var1;

      var2 = switch (var2) {
         case 865204171 -> throw null;
         default -> {
            var1 = this.v;
            if (var1 == null) {
               var2 = -1648717272;
               yield gU.C(var2, 1761621310);
            } else {
               yield Math.max(977413435, -698843091) - (1842555619);
            }
         }
      };

      while (true) {
         switch (var2) {
            case -865142186:
               this.q = (boolean)(0);
               var2 = -562735600;
               var2 = gU.F(var2, -1715225574);
               break;
            case -865142185:
               return;
            case -865142184:
               var1.b((boolean)((int)1382463727L ^ true));
               DelegatingInput.spliceOut(this.j.player, var1);
               this.v = null;
               if (this.q) {
                  var2 = 1062786463;
                  var2 = gU.D(var2, 1966729352);
               } else {
                  var2 = Math.max(-562735600 - 1168011292, 1982471807)
                     + (1182926289)
                     - -264427015;
               }
               break;
            case -865142183:
               jA.a();
               ey.g(12, -1);
            case -865142187:
            default:
               return;
            case -865142182:
               if (this.M(var1.b.a(), var1.b.b())) {
                  var2 = 2128683791;
                  var2 = gU.E(var2, -448407745);
               } else {
                  var2 = Math.max(-562735600 - 1168011292, 1982471807)
                     + (1182926289)
                     - (-264427015);
               }
         }
      }
   }

   public void i(PacketEvent.Sent var1) {
      int var5 = -469606300;
      var5 = gU.bW(var5, 554737811);

      while (true) {
         switch (var5) {
            case -1688534560:
            default:
               Packet var3 = var1.packet;
               if (var3 instanceof PlayerInteractBlockC2SPacket) {
                  var5 = -594175999 + -1124965593 - (2988751) ^ -1371533904;
               } else {
                  var5 = 341836917;
                  var5 = gU.bM(var5, 83371106);
               }

               while (true) {
                  switch (var5) {
                     case 924478952:
                        return;
                     case 924478953:
                     default:
                        PlayerInteractBlockC2SPacket var6 = (PlayerInteractBlockC2SPacket)var3;
                        if (this.D) {
                           var5 = -1138617371 * -979270473 + -1253105394;
                        } else {
                           var5 = (
                                    1161045831 / 10
                                       ^ -379043773
                                 )
                                 / (10)
                              - (2120715986);
                        }

                        while (true) {
                           switch (var5) {
                              case 2146594241:
                              default:
                                 this.E = true;
                                 this.F = var6.getSequence();
                                 var5 = -891161506;
                                 var5 = gU.bN(var5, 1521022980);
                                 break;
                              case 2146594242:
                                 return;
                              case 2146594243:
                                 SafeWalkBridge.endMove();
                                 az.c(2);
                                 var5 = (1204843920 + -2075035799)
                                       / 11
                                    + (-477137546)
                                    + (1004341813);
                           }
                        }
                     case 924478954:
                        var3 = var1.packet;
                        if (var3 instanceof PlayerMoveC2SPacket) {
                           var5 = 1400962232;
                           var5 = gU.bO(var5, 898445650);
                        } else {
                           var5 = ((-671823154) + -366362280) * (-1687359249) + (925496942);
                        }
                        break;
                     case 924478955:
                        PlayerMoveC2SPacket var2 = (PlayerMoveC2SPacket)var3;
                        if (var2.changesLook()) {
                           var5 = 379810736;
                           var5 = gU.bP(var5, 2019747461);

                           while (true) {
                              switch (var5) {
                                 case -1957733212:
                                 default:
                                    if (!this.q) {
                                       var5 = 347798296;
                                       var5 = gU.bR(var5, -2021204457);
                                    } else {
                                       var5 = -897481074;
                                       var5 = gU.bQ(var5, 165821409);
                                    }
                                    break;
                                 case -1957733211:
                                    return;
                                 case -1957733210:
                                    float var7 = var2.getYaw(this.s);
                                    float var4 = var2.getPitch(this.t);
                                    if (!GrimCombatCoordinator.sameLook(var7, var4, this.s, this.t)) {
                                       var5 = (-1587271116)
                                             - (300456049)
                                             - 2079072648
                                             + 704816236
                                          ^ 963342901;
                                    } else {
                                       var5 = -1144568341;
                                       var5 = gU.bS(var5, -471767630);
                                    }

                                    while (true) {
                                       switch (var5) {
                                          case 83453581:
                                             if (this.v.a()) {
                                                var5 = -248363369;
                                                var5 = gU.bV(var5, 469488993);
                                             } else {
                                                var5 = -610533744;
                                                var5 = gU.bU(var5, 2066389628);
                                             }
                                             break;
                                          case 83453582:
                                             tm.t(10, 11, 1);
                                             ua.c(
                                                Long.parseUnsignedLong("66vst9do2gje7", 32) ^ 7169622079126916551L,
                                                Long.parseUnsignedLong("d894l7qdajrpo", 32) ^ 3160236942391906503L
                                             );
                                             var5 = Math.max(
                                                      377470751 ^ -873444197 ^ 544223148,
                                                      1008133491
                                                   )
                                                   * 337323551
                                                + (726055558);
                                             break;
                                          case 83453583:
                                             GrimCombatCoordinator.observeOwnedLook(this.i.participant(), var7, var4);
                                             var5 = (-610533744) * (-1105364653)
                                                - 610086816
                                                - 2078212735;
                                             break;
                                          case 83453584:
                                             if (this.v != null) {
                                                var5 = Math.max(
                                                      477660581 / 8,
                                                      859998238
                                                   )
                                                   + (-776544657);
                                             } else {
                                                var5 = -610533744;
                                                var5 = gU.bT(var5, -419273310);
                                             }
                                             break;
                                          case 83453585:
                                             this.q = (boolean)(0);
                                             return;
                                          case 83453586:
                                          default:
                                             this.u = null;
                                             this.w = null;
                                             var5 = -610533744 * (-1105364653)
                                                - (610086816)
                                                - 2078212735;
                                       }
                                    }
                                 case -1957733209:
                                    dq.h(
                                       -1,
                                       2,
                                       0,
                                       1,
                                       6
                                    );
                                    return;
                              }
                           }
                        }

                        var5 = (-671823154 + -366362280) * -1687359249
                           + 925496942;
                        break;
                     case 924478956:
                        throw null;
                  }
               }
            case -1688534559:
               rp.c(
                  (boolean)((int)1437880205L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  2,
                  256,
                  (boolean)((int)301973591L ^ true),
                  (boolean)((int)-1628103714L ^ true)
               );
               df.d(
                  (boolean)((int)-400202917L ^ true),
                  (boolean)(0),
                  (boolean)(1),
                  16
               );
               var5 = (-967051828) - -1691777195 + (2129201660) ^ -163874903;
         }
      }
   }

   public void j(BlockPos var1, BlockState var2) {
      int var3 = 396288738;
      var3 = gU.ek(var3, -418121535);

      while (true) {
         switch (var3) {
            case -1889042760:
               this.m.offer(new vd(var1.toImmutable(), var2));
               return;
            case -1889042759:
               if (var2 == null) {
                  var3 = 1154824729 * (-2115569493) - (1612874185) - (1781865697)
                     ^ 78845619;
               } else {
                  var3 = 1939825626;
                  var3 = gU.ej(var3, -10136450);
               }
               break;
            case -1889042758:
               return;
            case -1889042757:
               ma.f(Long.parseUnsignedLong("dkoge4pnb5lek", 32) ^ -2710588467494857260L, 1000, (boolean)((int)-17871081L ^ true));
               return;
            case -1889042756:
            default:
               if (var1 != null) {
                  var3 = Math.max(
                           (634319498) + 1851224481 - (479823541), -207739903
                        )
                        * (-1748630237)
                     ^ 1958669211;
               } else {
                  var3 = 1154824729;
                  var3 = gU.ei(var3, 1023524405);
               }
         }
      }
   }

   public void k(int var1) {
      this.n.offer(var1);
   }

   public void l() {
      this.O();
   }

   public GrimCombatCoordinator.Intent m() {
      label188: {
         int var9 = 984005055 - -904864536 - 1442219816;
         ClientPlayerEntity var1;
         switch (var9) {
            case 446649774:
               break label188;
            case 446649775:
            default:
               var1 = this.j.player;
               if (var1 != null) {
                  var9 = Math.max(440687613 ^ -541564160, -2144261639)
                        - -1011009750
                        + 488088562
                     ^ 113550650;
               } else {
                  var9 = -319344941;
                  var9 = gU.em(var9, -2030718259);
               }
         }

         label180:
         while (true) {
            switch (var9) {
               case 428998902:
                  final List var2 = this.i.placementPlan();
                  if (var2.isEmpty()) {
                     var9 = -91710547;
                     var9 = gU.eu(var9, 960980533);
                  } else {
                     var9 = Math.max(1239131980, 1586575565) / (4)
                        + (917584388);
                  }

                  final FindItemResult var3;
                  gR var4;
                  label143:
                  switch (var9) {
                     case 1314228279:
                        var3 = this.L();
                        if (var3 == null) {
                           var9 = 1094832954;
                           var9 = gU.ev(var9, -309708151);
                        } else {
                           var9 = ((392869588) * (207260019) + (-2139704463))
                                    / (3)
                                 + 448375568
                              ^ 617812580;
                        }

                        switch (var9) {
                           case 321442091:
                           default:
                              this.w = null;
                              return null;
                           case 321442092:
                              throw null;
                           case 321442093:
                              var4 = this.w;
                              if (var4 != null) {
                                 var9 = -278533568 + (-973116859) ^ 1244464326;
                              } else {
                                 var9 = (1908341871 ^ 1498787551 ^ 1251049108) * (-680706445)
                                    ^ 632216595;
                              }
                              break label143;
                        }
                     case 1314228280:
                        tM.f(
                           2,
                           1,
                           1,
                           0,
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("9l325hlncjpk3", 32) ^ -2698705602950338941L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cgkbcu6cr0sio", 32) ^ -603081090169540008L)
                        );
                     case 1314228278:
                     default:
                        this.w = null;
                        return null;
                  }

                  int var10000;
                  label162:
                  while (true) {
                     switch (var9) {
                        case -12038081:
                           var10000 = 0;
                           var9 = -994044068;
                           var9 = gU.eD(var9, 58105821);
                           break label162;
                        case -12038080:
                           var10000 = 1;
                           var9 = -994044068;
                           var9 = gU.eC(var9, -1856345705);
                           break label162;
                        case -12038079:
                           rb.k(0, Float.intBitsToFloat(1073741824), 14);
                           py.G(-1, 100);
                           var9 = Math.max(-608617929 * 1498607317, -1566446613)
                              ^ -245231788;
                           break;
                        case -12038078:
                           if (this.K(var4.a())) {
                              var9 = 397071537 / (8) / (16)
                                 ^ -10025489;
                           } else {
                              var9 = (1908341871 ^ 1498787551 ^ 1251049108)
                                    * (-680706445)
                                 ^ 632216595;
                           }
                           break;
                        case -12038077:
                        default:
                           if (var2.contains(var4.a())) {
                              var9 = (-729759108) / (2) + 352841483;
                           } else {
                              var9 = (1908341871 ^ 1498787551 ^ 1251049108)
                                    * -680706445
                                 ^ 632216595;
                           }
                           break;
                        case -12038076:
                           if (this.G(var4.e(), var4.f(), var4.b())) {
                              var9 = 2100413697;
                              var9 = gU.eA(var9, 1938436498);
                           } else {
                              var9 = (1908341871 ^ 1498787551 ^ 1251049108)
                                    * -680706445
                                 ^ 632216595;
                           }
                           break;
                        case -12038075:
                           if (this.E(var4.b())) {
                              var9 = 1847507647 / 2 * 1514445595 ^ -1339355571;
                           } else {
                              var9 = (1908341871 ^ 1498787551 ^ 1251049108)
                                    * -680706445
                                 ^ 632216595;
                           }
                           break;
                        case -12038074:
                           if (this.J(var4.a(), var4.b(), var4.c(), var4.d(), var3)) {
                              var9 = Math.max(-183334746 / 5, 1174294757)
                                    - (-649498757)
                                    - 345006302
                                 ^ -1486040884;
                           } else {
                              var9 = (1908341871 ^ 1498787551 ^ 1251049108) * -680706445
                                 ^ 632216595;
                           }
                           break;
                        case -12038073:
                           if (this.z(var4.b())) {
                              var9 = -969910747;
                              var9 = gU.ez(var9, -1968050593);
                           } else {
                              var9 = 1908341871;
                              var9 = gU.ey(var9, -1390958716);
                           }
                           break;
                        case -12038072:
                           if (this.D(var4.b(), var4.c())) {
                              var9 = (
                                    Math.max(221571675, -380433708)
                                       ^ 1232176081
                                       ^ -73887252
                                 )
                                 - (-1063933916);
                           } else {
                              var9 = 1908341871;
                              var9 = gU.eB(var9, 1667679623);
                           }
                           break;
                        case -12038071:
                           if (this.M(var4.e(), var4.f())) {
                              var9 = -1859277857;
                              var9 = gU.ex(var9, 1621545412);
                           } else {
                              var9 = 1908341871;
                              var9 = gU.ew(var9, -1446683649);
                           }
                     }
                  }

                  switch (var9) {
                     case 204280859:
                        ma.d(Long.parseUnsignedLong("8pl4cqsm9ujet", 32) ^ 8298853357542486562L, -8);
                        PathManagerFactory.hasGoalNavigator();
                     case 204280858:
                     default:
                        int var5 = var10000;
                        if (var5 == 0) {
                           var9 = 1036233739
                                 * (607827577)
                                 / 16
                                 / (14)
                              ^ -1661286268;
                        } else {
                           var9 = -641415902;
                           var9 = gU.eE(var9, -248429483);
                        }
                  }

                  while (true) {
                     switch (var9) {
                        case 1664402193:
                           gR var6 = this.o(var2, var4, var3);
                           if (var4 == null) {
                              var9 = Math.max(541600516 + -354206605, 563868644)
                                 - 1860759237;
                           } else {
                              var9 = 1156451852;
                              var9 = gU.eF(var9, 591965612);
                           }

                           while (true) {
                              switch (var9) {
                                 case -1296890594:
                                    throw null;
                                 case -1296890593:
                                 default:
                                    if (var6 == null) {
                                       var9 = -691457584;
                                       var9 = gU.eH(var9, 421199976);
                                    } else {
                                       var9 = 1156451852;
                                       var9 = gU.eG(var9, 459720408);
                                    }
                                    break;
                                 case -1296890592:
                                    final gR var7 = var4;
                                    final gR var8 = var6;
                                    return new GrimCombatCoordinator.Intent() {
                                       @Override
                                       public GrimCombatCoordinator.Participant owner() {
                                          return gD.this.i.participant();
                                       }

                                       @Override
                                       public void execute() {
                                          gD.this.n(var7, var8, var2, var3);
                                       }
                                    };
                                 case -1296890591:
                                    return null;
                              }
                           }
                        case 1664402194:
                        default:
                           var4 = null;
                           this.w = null;
                           var9 = (-641415902)
                                 * -517412301
                                 / 3
                                 * (1642792271)
                              ^ 949886457;
                           break;
                        case 1664402195:
                           nd.i(
                              (boolean)((int)-1585248004L ^ true),
                              Long.parseUnsignedLong("bi00uco880vru", 32) ^ -5116055752980529346L,
                              -16L,
                              Long.parseUnsignedLong("6esk2tlhnornb", 32) ^ 7454164289339551462L
                           );
                           gn.p((boolean)(0), (boolean)(0), (boolean)((int)1227508083L ^ true));
                           var9 = 1304491604;
                           var9 = gU.el(var9, -1893746478);
                     }
                  }
               case 428998903:
                  return null;
               case 428998904:
                  if (this.u == null) {
                     var9 = -886709094;
                     var9 = gU.eq(var9, 591660115);
                  } else {
                     var9 = (Math.max(2113650172, 1885906959) - -907983398 - -9710063) * 1488474395
                        ^ -1166510027;
                  }
                  break;
               case 428998905:
                  if (var1.hasVehicle()) {
                     var9 = 1303263453;
                     var9 = gU.eo(var9, -1603590016);
                  } else {
                     var9 = Math.max(
                           168320889 * (-1447431757) * -925829451 ^ -1527894523,
                           -1831757830
                        )
                        ^ -1224098158;
                  }
                  break;
               case 428998906:
                  if (this.o < this.G) {
                     var9 = 1032629831;
                     var9 = gU.et(var9, 525168316);
                  } else {
                     var9 = 581344406;
                     var9 = gU.es(var9, -916298230);
                  }
                  break;
               case 428998907:
                  return null;
               case 428998908:
                  if (this.v != null) {
                     var9 = 2113650172;
                     var9 = gU.er(var9, -424614571);
                  } else {
                     var9 = ((-1826655029) / (7) ^ -1574744125)
                        + 504078890
                        - (1456151473);
                  }
                  break;
               case 428998909:
                  return null;
               case 428998910:
                  return null;
               case 428998911:
               default:
                  if (this.j.world == null) {
                     var9 = (
                              ((-319344941) / 7 ^ -2020464299)
                                 - 1745263517
                           )
                           * (2068356965)
                        + (2005909180);
                  } else {
                     var9 = 1095268637;
                     var9 = gU.en(var9, 548736935);
                  }
                  break;
               case 428998912:
                  if (!this.q) {
                     var9 = Math.max(1223594161, 835884481)
                        - (2111682518)
                        + (1317087261);
                  } else {
                     var9 = 2113650172;
                     var9 = gU.ep(var9, 1461588396);
                  }
                  break;
               case 428998913:
                  break label180;
               case 428998914:
                  if (var1.isAlive()) {
                     var9 = (-363615604)
                           * 1426314253
                           / (13)
                           * (1355170017)
                        + (-143753383);
                  } else {
                     var9 = Math.max(1303263453 ^ 977574195, 295304454)
                           / 12
                           * 1646044843
                        + (-1109661800);
                  }
            }
         }
      }

      vE.n(10, 0, 1);
      return null;
   }

   private void n(gR param1, gR param2, List<BlockPos> param3, FindItemResult param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 60620163
      // 003: l2i
      // 004: ldc_w -1435095669
      // 007: ixor
      // 008: ldc_w -401761537
      // 00b: i2l
      // 00c: ldc_w 509041722
      // 00f: i2l
      // 010: lxor
      // 011: l2i
      // 012: imul
      // 013: ldc_w -673955722
      // 016: i2l
      // 017: ldc_w 230779809
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: invokestatic java/lang/Math.max (II)I
      // 020: ldc_w 881568092
      // 023: i2l
      // 024: ldc_w 677752534
      // 027: i2l
      // 028: lxor
      // 029: l2i
      // 02a: invokestatic java/lang/Math.max (II)I
      // 02d: ldc2_w -234620
      // 030: l2i
      // 031: ldc_w -230785851
      // 034: ixor
      // 035: isub
      // 036: istore 7
      // 038: goto 115
      // 03b: aload 0
      // 03c: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 03f: invokeinterface com/nnpg/aliceclient/access/b/oD.participant ()Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant; 1
      // 044: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.claimAction (Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant;)Z
      // 047: ifne 214
      // 04a: goto 240
      // 04d: return
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 052: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 055: ifnull 260
      // 058: goto 299
      // 05b: aload 0
      // 05c: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 05f: getfield net/minecraft/client/MinecraftClient.world Lnet/minecraft/client/world/ClientWorld;
      // 062: ifnonnull 2bc
      // 065: goto 2e3
      // 068: return
      // 069: aload 2
      // 06a: astore 5
      // 06c: aload 1
      // 06d: ifnull 2ff
      // 070: goto 31d
      // 073: aload 0
      // 074: aload 1
      // 075: aload 4
      // 077: invokevirtual com/nnpg/aliceclient/access/b/gD.s (Lcom/nnpg/aliceclient/access/b/gR;Lcom/nnpg/aliceclient/utils/FindItemResult;)Z
      // 07a: ifeq 339
      // 07d: goto 350
      // 080: aload 0
      // 081: aconst_null
      // 082: putfield com/nnpg/aliceclient/access/b/gD.w Lcom/nnpg/aliceclient/access/b/gR;
      // 085: aload 0
      // 086: aload 1
      // 087: aload 3
      // 088: aload 4
      // 08a: invokevirtual com/nnpg/aliceclient/access/b/gD.q (Lcom/nnpg/aliceclient/access/b/gR;Ljava/util/List;Lcom/nnpg/aliceclient/utils/FindItemResult;)V
      // 08d: aload 0
      // 08e: aload 3
      // 08f: aconst_null
      // 090: aload 4
      // 092: invokevirtual com/nnpg/aliceclient/access/b/gD.o (Ljava/util/List;Lcom/nnpg/aliceclient/access/b/gR;Lcom/nnpg/aliceclient/utils/FindItemResult;)Lcom/nnpg/aliceclient/access/b/gR;
      // 095: astore 5
      // 097: goto 36e
      // 09a: aload 5
      // 09c: ifnull 38e
      // 09f: goto 3cb
      // 0a2: aload 0
      // 0a3: aload 5
      // 0a5: invokevirtual com/nnpg/aliceclient/access/b/gD.N (Lcom/nnpg/aliceclient/access/b/gR;)V
      // 0a8: aload 0
      // 0a9: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 0ac: invokeinterface com/nnpg/aliceclient/access/b/oD.safeTiming ()Z 1
      // 0b1: ifne 3f5
      // 0b4: goto 415
      // 0b7: aload 0
      // 0b8: getfield com/nnpg/aliceclient/access/b/gD.q Z
      // 0bb: ifeq 435
      // 0be: goto 470
      // 0c1: aload 0
      // 0c2: aload 5
      // 0c4: putfield com/nnpg/aliceclient/access/b/gD.z Lcom/nnpg/aliceclient/access/b/gR;
      // 0c7: goto 4a5
      // 0ca: aload 0
      // 0cb: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 0ce: invokeinterface com/nnpg/aliceclient/access/b/oD.participant ()Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant; 1
      // 0d3: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.hasSilentSlot (Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant;)Z
      // 0d6: ifeq 4c1
      // 0d9: goto 4e1
      // 0dc: aload 0
      // 0dd: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 0e0: invokeinterface com/nnpg/aliceclient/access/b/oD.participant ()Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant; 1
      // 0e5: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.restoreSilent (Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant;)V
      // 0e8: goto 4ff
      // 0eb: astore 6
      // 0ed: goto 541
      // 0f0: aload 0
      // 0f1: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 0f4: invokeinterface com/nnpg/aliceclient/access/b/oD.participant ()Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant; 1
      // 0f9: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.hasSilentSlot (Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant;)Z
      // 0fc: ifeq 56f
      // 0ff: goto 59d
      // 102: aload 0
      // 103: getfield com/nnpg/aliceclient/access/b/gD.i Lcom/nnpg/aliceclient/access/b/oD;
      // 106: invokeinterface com/nnpg/aliceclient/access/b/oD.participant ()Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant; 1
      // 10b: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.restoreSilent (Lcom/nnpg/aliceclient/modules/GrimCombatCoordinator$Participant;)V
      // 10e: goto 5c9
      // 111: aload 6
      // 113: athrow
      // 114: return
      // 115: iload 7
      // 117: tableswitch -220 598093542 598093548 -174 -220 -202 -175 153 -188 -201
      // 140: iload 7
      // 142: tableswitch -207 2035388304 2035388313 -102 -168 -207 113 -46 -120 -129 -160 -139 -194
      // 178: iload 7
      // 17a: tableswitch -143 1829332505 1829332506 58 -143
      // 190: iload 7
      // 192: tableswitch -162 -1957399416 -1957399413 42 -144 -162 -129
      // 1b0: nop
      // 1b1: aconst_null
      // 1b2: athrow
      // 1b3: return
      // 1b4: nop
      // 1b5: invokestatic com/nnpg/aliceclient/access/b/rQ.a ()Z
      // 1b8: pop
      // 1b9: goto 0eb
      // 1bc: nop
      // 1bd: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 1c0: sipush 145
      // 1c3: aaload
      // 1c4: bipush 32
      // 1c6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1c9: ldc2_w -5232683092184813550
      // 1cc: lxor
      // 1cd: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1d0: invokestatic com/nnpg/aliceclient/access/b/mK.c (D)[B
      // 1d3: pop
      // 1d4: ldc_w -2040740667
      // 1d7: i2l
      // 1d8: ldc_w -1831168678
      // 1db: i2l
      // 1dc: lxor
      // 1dd: l2i
      // 1de: ldc2_w -226133578
      // 1e1: l2i
      // 1e2: ldc_w 1907328776
      // 1e5: ixor
      // 1e6: ixor
      // 1e7: ldc2_w -979652841
      // 1ea: l2i
      // 1eb: ldc_w -649810998
      // 1ee: ixor
      // 1ef: ixor
      // 1f0: ldc_w -984234750
      // 1f3: i2l
      // 1f4: ldc_w 1368200784
      // 1f7: i2l
      // 1f8: lxor
      // 1f9: l2i
      // 1fa: isub
      // 1fb: ldc_w -654367161
      // 1fe: i2l
      // 1ff: ldc_w -654367163
      // 202: i2l
      // 203: lxor
      // 204: l2i
      // 205: idiv
      // 206: ldc2_w 580227091
      // 209: l2i
      // 20a: ldc_w -634796472
      // 20d: ixor
      // 20e: ixor
      // 20f: istore 7
      // 211: goto 190
      // 214: ldc2_w -366509990
      // 217: l2i
      // 218: ldc_w -1745871707
      // 21b: ixor
      // 21c: ldc2_w 131473139
      // 21f: l2i
      // 220: ldc_w -1779189501
      // 223: ixor
      // 224: ixor
      // 225: ldc_w 628832731
      // 228: i2l
      // 229: ldc_w 1547190689
      // 22c: i2l
      // 22d: lxor
      // 22e: l2i
      // 22f: iadd
      // 230: ldc_w -989672352
      // 233: i2l
      // 234: ldc_w -1886301947
      // 237: i2l
      // 238: lxor
      // 239: l2i
      // 23a: ixor
      // 23b: istore 7
      // 23d: goto 115
      // 240: ldc_w 879932379
      // 243: i2l
      // 244: ldc_w -1850248583
      // 247: i2l
      // 248: lxor
      // 249: l2i
      // 24a: istore 7
      // 24c: iload 7
      // 24e: ldc_w -731584213
      // 251: i2l
      // 252: ldc_w 1170758365
      // 255: i2l
      // 256: lxor
      // 257: l2i
      // 258: invokestatic com/nnpg/aliceclient/access/b/gU.aS (II)I
      // 25b: istore 7
      // 25d: goto 115
      // 260: ldc_w 746573864
      // 263: i2l
      // 264: ldc_w 1439888811
      // 267: i2l
      // 268: lxor
      // 269: l2i
      // 26a: ldc_w -29078826
      // 26d: i2l
      // 26e: ldc_w -29078829
      // 271: i2l
      // 272: lxor
      // 273: l2i
      // 274: idiv
      // 275: ldc_w -1240313259
      // 278: i2l
      // 279: ldc_w -1730500390
      // 27c: i2l
      // 27d: lxor
      // 27e: l2i
      // 27f: iadd
      // 280: ldc2_w -170709526
      // 283: l2i
      // 284: ldc_w -737260305
      // 287: ixor
      // 288: isub
      // 289: ldc_w 746378708
      // 28c: i2l
      // 28d: ldc_w -770173754
      // 290: i2l
      // 291: lxor
      // 292: l2i
      // 293: iadd
      // 294: istore 7
      // 296: goto 115
      // 299: ldc_w 432637750
      // 29c: i2l
      // 29d: ldc_w 850049543
      // 2a0: i2l
      // 2a1: lxor
      // 2a2: l2i
      // 2a3: ldc2_w -660250884
      // 2a6: l2i
      // 2a7: ldc_w -503219939
      // 2aa: ixor
      // 2ab: imul
      // 2ac: ldc_w -1996961701
      // 2af: i2l
      // 2b0: ldc_w -491661187
      // 2b3: i2l
      // 2b4: lxor
      // 2b5: l2i
      // 2b6: isub
      // 2b7: istore 7
      // 2b9: goto 115
      // 2bc: ldc_w -684098324
      // 2bf: ldc2_w -1833131892
      // 2c2: l2i
      // 2c3: ldc_w -282071081
      // 2c6: ixor
      // 2c7: isub
      // 2c8: ldc_w 1398510416
      // 2cb: i2l
      // 2cc: ldc_w -1536575242
      // 2cf: i2l
      // 2d0: lxor
      // 2d1: l2i
      // 2d2: iadd
      // 2d3: ldc_w -1731659143
      // 2d6: i2l
      // 2d7: ldc_w -1241853912
      // 2da: i2l
      // 2db: lxor
      // 2dc: l2i
      // 2dd: isub
      // 2de: istore 7
      // 2e0: goto 115
      // 2e3: ldc2_w 1922061867
      // 2e6: l2i
      // 2e7: ldc_w 188576680
      // 2ea: ixor
      // 2eb: istore 7
      // 2ed: iload 7
      // 2ef: ldc2_w 1313285620
      // 2f2: l2i
      // 2f3: ldc_w -923693813
      // 2f6: ixor
      // 2f7: invokestatic com/nnpg/aliceclient/access/b/gU.aT (II)I
      // 2fa: istore 7
      // 2fc: goto 115
      // 2ff: ldc_w 1727307199
      // 302: i2l
      // 303: ldc_w 1454267
      // 306: i2l
      // 307: lxor
      // 308: l2i
      // 309: istore 7
      // 30b: iload 7
      // 30d: ldc2_w -1157925952
      // 310: l2i
      // 311: ldc_w 478652065
      // 314: ixor
      // 315: invokestatic com/nnpg/aliceclient/access/b/gU.aU (II)I
      // 318: istore 7
      // 31a: goto 140
      // 31d: ldc2_w 803068293
      // 320: l2i
      // 321: ldc_w -1137419217
      // 324: ixor
      // 325: istore 7
      // 327: iload 7
      // 329: ldc2_w 1457325184
      // 32c: l2i
      // 32d: ldc_w -856008383
      // 330: ixor
      // 331: invokestatic com/nnpg/aliceclient/access/b/gU.aV (II)I
      // 334: istore 7
      // 336: goto 140
      // 339: ldc_w 1726131460
      // 33c: istore 7
      // 33e: iload 7
      // 340: ldc2_w 1141820151
      // 343: l2i
      // 344: ldc_w 1566275655
      // 347: ixor
      // 348: invokestatic com/nnpg/aliceclient/access/b/gU.aW (II)I
      // 34b: istore 7
      // 34d: goto 140
      // 350: ldc_w 1593599211
      // 353: i2l
      // 354: ldc_w -2124931572
      // 357: i2l
      // 358: lxor
      // 359: l2i
      // 35a: istore 7
      // 35c: iload 7
      // 35e: ldc2_w -489071946
      // 361: l2i
      // 362: ldc_w -1109000070
      // 365: ixor
      // 366: invokestatic com/nnpg/aliceclient/access/b/gU.aX (II)I
      // 369: istore 7
      // 36b: goto 140
      // 36e: ldc_w 1199257738
      // 371: i2l
      // 372: ldc_w 563713422
      // 375: i2l
      // 376: lxor
      // 377: l2i
      // 378: istore 7
      // 37a: iload 7
      // 37c: ldc_w 1055849025
      // 37f: i2l
      // 380: ldc_w -1087480267
      // 383: i2l
      // 384: lxor
      // 385: l2i
      // 386: invokestatic com/nnpg/aliceclient/access/b/gU.aY (II)I
      // 389: istore 7
      // 38b: goto 140
      // 38e: ldc_w -723024793
      // 391: i2l
      // 392: ldc_w 1200047713
      // 395: i2l
      // 396: lxor
      // 397: l2i
      // 398: ldc_w -838088714
      // 39b: i2l
      // 39c: ldc_w -2049694095
      // 39f: i2l
      // 3a0: lxor
      // 3a1: l2i
      // 3a2: invokestatic java/lang/Math.max (II)I
      // 3a5: ldc_w 1089652048
      // 3a8: i2l
      // 3a9: ldc_w -703172394
      // 3ac: i2l
      // 3ad: lxor
      // 3ae: l2i
      // 3af: iadd
      // 3b0: ldc_w 1838061332
      // 3b3: i2l
      // 3b4: ldc_w -712401246
      // 3b7: i2l
      // 3b8: lxor
      // 3b9: l2i
      // 3ba: iadd
      // 3bb: ldc_w -1661668416
      // 3be: i2l
      // 3bf: ldc_w 2137971862
      // 3c2: i2l
      // 3c3: lxor
      // 3c4: l2i
      // 3c5: ixor
      // 3c6: istore 7
      // 3c8: goto 140
      // 3cb: ldc2_w 1788367129
      // 3ce: l2i
      // 3cf: ldc_w -232574616
      // 3d2: ixor
      // 3d3: ldc2_w -2064917653
      // 3d6: l2i
      // 3d7: ldc_w 796094226
      // 3da: ixor
      // 3db: ixor
      // 3dc: ldc_w -121961963
      // 3df: i2l
      // 3e0: ldc_w 902602416
      // 3e3: i2l
      // 3e4: lxor
      // 3e5: l2i
      // 3e6: iadd
      // 3e7: ldc2_w -532918800
      // 3ea: l2i
      // 3eb: ldc_w -1735765222
      // 3ee: ixor
      // 3ef: iadd
      // 3f0: istore 7
      // 3f2: goto 140
      // 3f5: ldc_w 1830272036
      // 3f8: i2l
      // 3f9: ldc_w -25723358
      // 3fc: i2l
      // 3fd: lxor
      // 3fe: l2i
      // 3ff: istore 7
      // 401: iload 7
      // 403: ldc_w 1044414210
      // 406: i2l
      // 407: ldc_w -444865810
      // 40a: i2l
      // 40b: lxor
      // 40c: l2i
      // 40d: invokestatic com/nnpg/aliceclient/access/b/gU.aZ (II)I
      // 410: istore 7
      // 412: goto 140
      // 415: ldc_w 1757936694
      // 418: i2l
      // 419: ldc_w 13520967
      // 41c: i2l
      // 41d: lxor
      // 41e: l2i
      // 41f: istore 7
      // 421: iload 7
      // 423: ldc_w -1050543469
      // 426: i2l
      // 427: ldc_w -784514508
      // 42a: i2l
      // 42b: lxor
      // 42c: l2i
      // 42d: invokestatic com/nnpg/aliceclient/access/b/gU.ba (II)I
      // 430: istore 7
      // 432: goto 140
      // 435: ldc_w 861608560
      // 438: i2l
      // 439: ldc_w -1606690698
      // 43c: i2l
      // 43d: lxor
      // 43e: l2i
      // 43f: ldc_w -586724051
      // 442: i2l
      // 443: ldc_w -1764184918
      // 446: i2l
      // 447: lxor
      // 448: l2i
      // 449: invokestatic java/lang/Math.max (II)I
      // 44c: ldc_w -1245899372
      // 44f: i2l
      // 450: ldc_w 593076242
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: iadd
      // 457: ldc_w 1476074051
      // 45a: i2l
      // 45b: ldc_w -268692491
      // 45e: i2l
      // 45f: lxor
      // 460: l2i
      // 461: iadd
      // 462: ldc2_w 611124736
      // 465: l2i
      // 466: ldc_w -940103338
      // 469: ixor
      // 46a: ixor
      // 46b: istore 7
      // 46d: goto 140
      // 470: ldc_w -717418421
      // 473: i2l
      // 474: ldc_w 772413856
      // 477: i2l
      // 478: lxor
      // 479: l2i
      // 47a: ldc_w -1074957873
      // 47d: i2l
      // 47e: ldc_w -1978900566
      // 481: i2l
      // 482: lxor
      // 483: l2i
      // 484: imul
      // 485: ldc2_w -744337863
      // 488: l2i
      // 489: ldc_w 1784725507
      // 48c: ixor
      // 48d: iadd
      // 48e: ldc2_w -1437710591
      // 491: l2i
      // 492: ldc_w -1437710582
      // 495: ixor
      // 496: idiv
      // 497: ldc2_w 876993038
      // 49a: l2i
      // 49b: ldc_w 1331000043
      // 49e: ixor
      // 49f: ixor
      // 4a0: istore 7
      // 4a2: goto 140
      // 4a5: ldc2_w 465472716
      // 4a8: l2i
      // 4a9: ldc_w -1998696758
      // 4ac: ixor
      // 4ad: istore 7
      // 4af: iload 7
      // 4b1: ldc2_w 2042876695
      // 4b4: l2i
      // 4b5: ldc_w 403349191
      // 4b8: ixor
      // 4b9: invokestatic com/nnpg/aliceclient/access/b/gU.bb (II)I
      // 4bc: istore 7
      // 4be: goto 140
      // 4c1: ldc_w -460720616
      // 4c4: i2l
      // 4c5: ldc_w -1768972039
      // 4c8: i2l
      // 4c9: lxor
      // 4ca: l2i
      // 4cb: istore 7
      // 4cd: iload 7
      // 4cf: ldc_w -789653688
      // 4d2: i2l
      // 4d3: ldc_w 2062510879
      // 4d6: i2l
      // 4d7: lxor
      // 4d8: l2i
      // 4d9: invokestatic com/nnpg/aliceclient/access/b/gU.bc (II)I
      // 4dc: istore 7
      // 4de: goto 140
      // 4e1: ldc2_w 542350854
      // 4e4: l2i
      // 4e5: ldc_w -1762664582
      // 4e8: ixor
      // 4e9: istore 7
      // 4eb: iload 7
      // 4ed: ldc_w -934040323
      // 4f0: i2l
      // 4f1: ldc_w -815540933
      // 4f4: i2l
      // 4f5: lxor
      // 4f6: l2i
      // 4f7: invokestatic com/nnpg/aliceclient/access/b/gU.bd (II)I
      // 4fa: istore 7
      // 4fc: goto 140
      // 4ff: ldc_w 1311334546
      // 502: i2l
      // 503: ldc_w 1009727091
      // 506: i2l
      // 507: lxor
      // 508: l2i
      // 509: ldc_w 1386692832
      // 50c: i2l
      // 50d: ldc_w 2039315640
      // 510: i2l
      // 511: lxor
      // 512: l2i
      // 513: ixor
      // 514: ldc2_w 1824046454
      // 517: l2i
      // 518: ldc_w 534291568
      // 51b: ixor
      // 51c: isub
      // 51d: ldc_w 903160017
      // 520: i2l
      // 521: ldc_w 1152133826
      // 524: i2l
      // 525: lxor
      // 526: l2i
      // 527: isub
      // 528: ldc_w 1605821741
      // 52b: i2l
      // 52c: ldc_w 101385866
      // 52f: i2l
      // 530: lxor
      // 531: l2i
      // 532: isub
      // 533: ldc2_w 174188815
      // 536: l2i
      // 537: ldc_w 1423819412
      // 53a: ixor
      // 53b: iadd
      // 53c: istore 7
      // 53e: goto 140
      // 541: ldc_w -1144340242
      // 544: i2l
      // 545: ldc_w 1511407870
      // 548: i2l
      // 549: lxor
      // 54a: l2i
      // 54b: ldc2_w -1972404026
      // 54e: l2i
      // 54f: ldc_w -911526280
      // 552: ixor
      // 553: invokestatic java/lang/Math.max (II)I
      // 556: ldc2_w 127058961
      // 559: l2i
      // 55a: ldc_w 127058970
      // 55d: ixor
      // 55e: idiv
      // 55f: ldc_w -994726076
      // 562: i2l
      // 563: ldc_w 1100932076
      // 566: i2l
      // 567: lxor
      // 568: l2i
      // 569: iadd
      // 56a: istore 7
      // 56c: goto 190
      // 56f: ldc_w 1215426618
      // 572: i2l
      // 573: ldc_w -613090922
      // 576: i2l
      // 577: lxor
      // 578: l2i
      // 579: ldc_w 1437421419
      // 57c: i2l
      // 57d: ldc_w 1437421421
      // 580: i2l
      // 581: lxor
      // 582: l2i
      // 583: idiv
      // 584: ldc_w 1525436019
      // 587: i2l
      // 588: ldc_w -99528167
      // 58b: i2l
      // 58c: lxor
      // 58d: l2i
      // 58e: ixor
      // 58f: ldc2_w -124853946
      // 592: l2i
      // 593: ldc_w 1056024047
      // 596: ixor
      // 597: ixor
      // 598: istore 7
      // 59a: goto 190
      // 59d: ldc_w -1815897965
      // 5a0: i2l
      // 5a1: ldc_w 325423635
      // 5a4: i2l
      // 5a5: lxor
      // 5a6: l2i
      // 5a7: ldc2_w 737496150
      // 5aa: l2i
      // 5ab: ldc_w -590068399
      // 5ae: ixor
      // 5af: imul
      // 5b0: ldc2_w 2106591133
      // 5b3: l2i
      // 5b4: ldc_w 2106591135
      // 5b7: ixor
      // 5b8: idiv
      // 5b9: ldc_w -2084574911
      // 5bc: i2l
      // 5bd: ldc_w -216013176
      // 5c0: i2l
      // 5c1: lxor
      // 5c2: l2i
      // 5c3: iadd
      // 5c4: istore 7
      // 5c6: goto 190
      // 5c9: ldc2_w -1971300232
      // 5cc: l2i
      // 5cd: ldc_w 428167636
      // 5d0: ixor
      // 5d1: ldc_w 1225473119
      // 5d4: i2l
      // 5d5: ldc_w 1225473113
      // 5d8: i2l
      // 5d9: lxor
      // 5da: l2i
      // 5db: idiv
      // 5dc: ldc_w 655540829
      // 5df: i2l
      // 5e0: ldc_w -2014323145
      // 5e3: i2l
      // 5e4: lxor
      // 5e5: l2i
      // 5e6: ixor
      // 5e7: ldc2_w 1928188287
      // 5ea: l2i
      // 5eb: ldc_w -1265461802
      // 5ee: ixor
      // 5ef: ixor
      // 5f0: istore 7
      // 5f2: goto 190
      // 5f5: ldc_w 398103754
      // 5f8: i2l
      // 5f9: ldc_w -1890880310
      // 5fc: i2l
      // 5fd: lxor
      // 5fe: l2i
      // 5ff: istore 7
      // 601: iload 7
      // 603: ldc_w 1017579130
      // 606: i2l
      // 607: ldc_w 1670567808
      // 60a: i2l
      // 60b: lxor
      // 60c: l2i
      // 60d: invokestatic com/nnpg/aliceclient/access/b/gU.be (II)I
      // 610: istore 7
      // 612: goto 178
      // try (50 -> 95): 730 null
      // try (106 -> 108): 730 null
   }

   private gR o(List<BlockPos> var1, gR var2, FindItemResult var3) {
      int var10 = 982448691 - (-516891092);

      while (true) {
         switch (var10) {
            case 1499339781:
               Iterator var11 = var1.iterator();
               var10 = -1433770667 + (-657348124) ^ -944336363;

               label112:
               while (true) {
                  BlockPos var12;
                  switch (var10) {
                     case 1156226347:
                        var12 = (BlockPos)var11.next();
                        if (var2 != null) {
                           var10 = -1448722514;
                           var10 = gU.K(var10, 1240899339);
                        } else {
                           var10 = 1646980192;
                           var10 = gU.J(var10, 2002961767);
                        }
                        break;
                     case 1156226348:
                     default:
                        if (var11.hasNext()) {
                           var10 = 819181043;
                           var10 = gU.I(var10, 1097515421);
                        } else {
                           var10 = Math.max(Math.max(-137254988 ^ -1202628471, -1512717866), 469138219)
                              - 177627663;
                        }
                        continue;
                     case 1156226349:
                        throw null;
                     case 1156226350:
                        return null;
                  }

                  while (true) {
                     switch (var10) {
                        case 134781131:
                           var10 = -1433770667;
                           var10 = gU.M(var10, -2066490630);
                           continue label112;
                        case 134781132:
                           gR var13 = this.v(var12, var3);
                           if (var13 != null) {
                              var10 = -564460571;
                              var10 = gU.O(var10, -1982364325);
                           } else {
                              var10 = -590515152;
                              var10 = gU.N(var10, -766991099);
                           }

                           switch (var10) {
                              case -454352724:
                                 vS.e(
                                    (boolean)(1),
                                    (boolean)((int)1792016915L ^ true),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("71pnsv9cebgbj", 32) ^ 3523781910627467635L)
                                 );
                                 aA.b(0);
                                 return null;
                              case -454352723:
                              default:
                                 return var13;
                              case -454352722:
                                 var10 = -1433770667;
                                 var10 = gU.P(var10, -183506956);
                                 continue label112;
                           }
                        case 134781133:
                        default:
                           if (var12.equals(var2.a())) {
                              var10 = 994351369;
                              var10 = gU.L(var10, 1906565835);
                           } else {
                              var10 = ((1646980192) - -1111234431 ^ -735029304)
                                 - (1749990219);
                           }
                           break;
                        case 134781134:
                           return null;
                     }
                  }
               }
            case 1499339782:
               fh.d();
               py.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3st20f0elvlol", 32) ^ -9114088861257967851L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8usrf5g5rog3v", 32) ^ -5727612066119008129L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2mpvb28c4j7je", 32) ^ 7739412947608903278L),
                  10,
                  1,
                  100
               );
            case 1499339783:
            default:
               if (this.u() <= 1) {
                  var10 = Math.max(-570779421 - -689395321, 852389092)
                     - -646950689;
               } else {
                  var10 = 468429543;
                  var10 = gU.H(var10, 2007883427);
               }
               break;
            case 1499339784:
               gR var4 = null;
               int var5 = -1;
               Iterator var6 = var1.iterator();
               var10 = -1807501575;
               var10 = gU.Q(var10, -409900524);

               label104:
               while (true) {
                  BlockPos var7;
                  switch (var10) {
                     case 470754904:
                     default:
                        if (var6.hasNext()) {
                           var10 = ((-2123606540) + 529779943) * 996277977
                              - (-1958493383)
                              - -1571099632;
                        } else {
                           var10 = Math.max(
                                 (-287472970) / 5 * 1188730353
                                    - (-1981915398),
                                 195998206
                              )
                              ^ 396466085;
                        }
                        continue;
                     case 470754905:
                        vE.m(
                           0,
                           0,
                           2,
                           14,
                           1,
                           2,
                           16
                        );
                     case 470754907:
                        return var4;
                     case 470754906:
                        var7 = (BlockPos)var6.next();
                        if (var2 != null) {
                           var10 = -953825351;
                           var10 = gU.S(var10, -1710883223);
                        } else {
                           var10 = -1298850423;
                           var10 = gU.R(var10, 1649319800);
                        }
                  }

                  while (true) {
                     switch (var10) {
                        case 822517680:
                        default:
                           if (var7.equals(var2.a())) {
                              var10 = -1553701283;
                              var10 = gU.U(var10, 1569679607);
                           } else {
                              var10 = -1298850423;
                              var10 = gU.T(var10, -19169567);
                           }
                           break;
                        case 822517681:
                           var10 = (
                                 (-1807501575) / (15) / (13)
                                       - -1981788443
                                    ^ 1690082748
                              )
                              - -182471103;
                           continue label104;
                        case 822517682:
                           vS.f(
                              (boolean)((int)-1037839368L ^ true),
                              Double.longBitsToDouble(Long.parseUnsignedLong("dti1qrbb4arjo", 32) ^ 2225405877446602360L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9pm3bcs3qj4ob", 32) ^ -7144842718568934645L)
                           );
                           jV.o(
                              (boolean)(1),
                              false,
                              2,
                              8,
                              -1,
                              2,
                              4,
                              -1,
                              -7,
                              1,
                              Float.intBitsToFloat(1120403456)
                           );
                        case 822517683:
                           gR var8 = this.v(var7, var3);
                           if (var8 == null) {
                              var10 = 1206876373;
                              var10 = gU.V(var10, 1674405644);
                           } else {
                              var10 = Math.max(
                                    (619141406 ^ -1729986700 ^ -408979170)
                                       - (-711650396),
                                    1565534810
                                 )
                                 + -971020494;
                           }

                           int var9;
                           switch (var10) {
                              case 594514315:
                              default:
                                 var10 = (
                                       -1807501575 / 15 / (13)
                                             - (-1981788443)
                                          ^ 1690082748
                                    )
                                    - (-182471103);
                                 continue label104;
                              case 594514316:
                                 var9 = this.p(var8, var1, var3);
                                 if (var9 > var5) {
                                    var10 = -320286103
                                          / 6
                                          * 849724677
                                          / 4
                                       + (284135816);
                                 } else {
                                    var10 = Math.max(
                                          1812739316 / (6) * (176751815),
                                          -180324215
                                       )
                                       - (896522361)
                                       - -1044687167;
                                 }
                                 break;
                              case 594514317:
                                 throw null;
                           }

                           while (true) {
                              switch (var10) {
                                 case 125302985:
                                 default:
                                    var5 = var9;
                                    var4 = var8;
                                    var10 = 1812739316;
                                    var10 = gU.W(var10, 1984725874);
                                    break;
                                 case 125302986:
                                    tS.m();
                                    var10 = 1893788821
                                          * -240219247
                                          * (321228743)
                                          / 10
                                          * 933676071
                                       ^ -1304023048;
                                    break;
                                 case 125302987:
                                    var10 = -1807501575;
                                    var10 = gU.X(var10, -706679805);
                                    continue label104;
                              }
                           }
                     }
                  }
               }
         }
      }
   }

   private int p(gR var1, List<BlockPos> var2, FindItemResult var3) {
      int var7 = Math.max(
            Math.max(Math.max(-351873006, -2054076128), -1830367887), -685411820
         )
         - 935746849;

      while (true) {
         switch (var7) {
            case -1287619855:
            default:
               int var4 = 0;
               Iterator var5 = var2.iterator();
               var7 = -517901275;
               var7 = gU.cN(var7, 1799806839);

               label45:
               while (true) {
                  BlockPos var6;
                  switch (var7) {
                     case 943253494:
                        var6 = (BlockPos)var5.next();
                        if (var6.equals(var1.a())) {
                           var7 = 1430430880;
                           var7 = gU.cP(var7, -289482559);
                        } else {
                           var7 = -386202170;
                           var7 = gU.cO(var7, -733310231);
                        }
                        break;
                     case 943253495:
                        throw null;
                     case 943253496:
                        return var4;
                     case 943253497:
                     default:
                        if (var5.hasNext()) {
                           var7 = -1026365227
                              - (-697092033)
                              - -1272526688;
                        } else {
                           var7 = Math.max(
                                 Math.max(414265256, -1076173681) * (1254314853),
                                 -1208252794
                              )
                              + 719692464;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var7) {
                        case -571138220:
                           var7 = -517901275 + (305579422) ^ -882844102;
                           continue label45;
                        case -571138219:
                           if (this.w(var1, var6, var3) != null) {
                              var7 = -1836106207;
                              var7 = gU.cR(var7, -707952118);
                           } else {
                              var7 = (
                                    (477494179 - 335171033) / 10
                                       ^ -1340988518
                                 )
                                 - (768240637)
                                 - -1525973489;
                           }
                           break;
                        case -571138218:
                           var4++;
                           var7 = 477494179;
                           var7 = gU.cS(var7, 751317563);
                           break;
                        case -571138217:
                        default:
                           var7 = -517901275;
                           var7 = gU.cQ(var7, 985530255);
                           continue label45;
                        case -571138216:
                           throw null;
                     }
                  }
               }
            case -1287619854:
               py.a();
               var7 = 841345971;
               var7 = gU.cM(var7, 1085028777);
         }
      }
   }

   private void q(gR var1, List<BlockPos> var2, FindItemResult var3) {
      this.r(var1.e(), var1.f(), var2, var3);
   }

   private void r(float var1, float var2, List<BlockPos> var3, FindItemResult var4) {
      int var10 = 701137932;
      var10 = gU.dO(var10, 1543191201);

      label116:
      while (true) {
         switch (var10) {
            case -1982742510:
               return;
            case -1982742509:
            default:
               if (this.p >= this.u()) {
                  var10 = -1639372420;
                  var10 = gU.dB(var10, -2060353516);
               } else {
                  var10 = (
                           Math.max(-413954571 - 832873068, 59276811)
                              + (-990771129)
                        )
                        * (-758400119)
                     + (-115607502);
               }
               break;
            case -1982742508:
               ArrayList var5 = new ArrayList(var3);
               var10 = 896469199;
               var10 = gU.dC(var10, 1859131009);

               label113:
               while (true) {
                  int var6;
                  int var7;
                  switch (var10) {
                     case 367360606:
                        sZ.I();
                     case 367360607:
                     default:
                        var6 = 0;
                        var7 = 0;
                        var10 = Math.max(
                              Math.max(1814703892 - 414928738, -405025072),
                              1115184180
                           )
                           + 397413887;
                  }

                  label111:
                  while (true) {
                     switch (var10) {
                        case 1797189041:
                        default:
                           if (var7 < var5.size()) {
                              var10 = -1105226678;
                              var10 = gU.dE(var10, 1623776686);
                           } else {
                              var10 = -1871418809;
                              var10 = gU.dD(var10, -1494363219);
                           }
                           continue;
                        case 1797189042:
                           if (var6 != 0) {
                              var10 = 1665097389;
                              var10 = gU.dN(var10, -858932177);
                           } else {
                              var10 = -1209967920;
                              var10 = gU.dM(var10, -239101322);
                           }
                           continue;
                        case 1797189043:
                           return;
                        case 1797189044:
                           if (this.p >= this.u()) {
                              var10 = (
                                       (1337036986 + 757719821) / 5
                                          + -43335559
                                    )
                                    / 2
                                 + (1609381142);
                           } else {
                              var10 = -85906671;
                              var10 = gU.dF(var10, -402298760);
                           }
                           continue;
                        case 1797189045:
                           break label116;
                        case 1797189046:
                           return;
                        case 1797189047:
                           if (!var5.isEmpty()) {
                              var10 = (896469199)
                                    * 1189964449
                                    / (15)
                                    / 4
                                 ^ 573829326
                                 ^ 918151469;
                              continue label113;
                           }

                           var10 = 480293906 + 1316895140;
                           continue;
                        case 1797189048:
                     }

                     BlockPos var8 = (BlockPos)var5.get(var7);
                     if (var3.contains(var8)) {
                        var10 = 558587418;
                        var10 = gU.dG(var10, 708195317);
                     } else {
                        var10 = (
                              ((289016636) + 1552518494) * -807731457
                                 ^ 1839925415
                           )
                           - (1412021907);
                     }

                     while (true) {
                        switch (var10) {
                           case 966854447:
                           default:
                              if (!this.K(var8)) {
                                 var10 = 289016636;
                                 var10 = gU.dI(var10, -1933325164);
                              } else {
                                 var10 = 526941793;
                                 var10 = gU.dH(var10, -2004301828);
                              }
                              break;
                           case 966854448:
                              as.G(0);
                           case 966854446:
                              var5.remove(var7);
                              var10 = 1814703892;
                              var10 = gU.dJ(var10, -470915638);
                              continue label111;
                           case 966854449:
                              gR var9 = this.x(var1, var2, var8, var4);
                              if (var9 == null) {
                                 var10 = Math.max(
                                          1303585491 + (-1140798429) ^ 716116855,
                                          -950300410
                                       )
                                       / (9)
                                    ^ -1477960141;
                              } else {
                                 var10 = 1786267337 + 911845949 ^ 81734127;
                              }

                              while (true) {
                                 switch (var10) {
                                    case -1542530843:
                                       return;
                                    case -1542530842:
                                    default:
                                       var7++;
                                       var10 = 1814703892;
                                       var10 = gU.dK(var10, -75378533);
                                       continue label111;
                                    case -1542530841:
                                       var5.remove(var7);
                                       var6 = 1;
                                       var10 = -1871418809;
                                       var10 = gU.dL(var10, 1125878341);
                                       continue label111;
                                    case -1542530840:
                                       throw null;
                                    case -1542530839:
                                       if (!this.s(var9, var4)) {
                                          var10 = -1502363060 / 10 - 1392294537;
                                       } else {
                                          var10 = -1992810717 - -450279876;
                                       }
                                 }
                              }
                        }
                     }
                  }
               }
            case -1982742507:
               break label116;
         }
      }

      my.s(0, Long.parseUnsignedLong("4jloqm04lajqe", 32) ^ -5320750828134682447L);
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean s(gR var1, FindItemResult var2) {
      int var9 = 693286748;
      var9 = gU.bL(var9, 1996289329);

      while (true) {
         switch (var9) {
            case -992164295:
               return (boolean)((int)-148042372L ^ true);
            case -992164294:
            default:
               if (this.p >= this.u()) {
                  var9 = -161328421;
                  var9 = gU.bw(var9, -1432807687);
               } else {
                  var9 = -9969607;
                  var9 = gU.bv(var9, 1215519511);
               }
               break;
            case -992164293:
               if (!this.ac(var1.a())) {
                  var9 = 88275993 * (246144043) + -1891372538;
               } else {
                  var9 = ((1497720157) + 556438721 ^ -1757227967) - 676358176;
               }
               break;
            case -992164292:
               gA.a();
            case -992164289:
               long var3 = this.i.placeDelayMs();
               long var5 = System.currentTimeMillis();
               if (this.p == 0) {
                  var9 = 1188379672 ^ 963284767 ^ -1246141606;
               } else {
                  var9 = -310444442 ^ 895460822 ^ 304581606;
               }

               while (true) {
                  switch (var9) {
                     case -905523114:
                        if (this.p > 0) {
                           var9 = -230572695;
                           var9 = gU.bB(var9, 1245719390);
                        } else {
                           var9 = 2024124461;
                           var9 = gU.bA(var9, 2087250313);
                        }
                        break;
                     case -905523113:
                        return (boolean)(0);
                     case -905523112:
                        if (!GrimCombatCoordinator.forceAllowNextAction(this.i.participant())) {
                           var9 = 240065108;
                           var9 = gU.bD(var9, 1882205637);
                        } else {
                           var9 = 2024124461;
                           var9 = gU.bC(var9, 607855005);
                        }
                        break;
                     case -905523111:
                        if (this.H != (Long.parseUnsignedLong("516jmrdd69lar", 32) ^ 5808085353934148955L)) {
                           var9 = 740680363;
                           var9 = gU.bz(var9, 300934758);
                        } else {
                           var9 = -310444442;
                           var9 = gU.by(var9, 1151458754);
                        }
                        break;
                     case -905523110:
                        int var7 = GrimCombatCoordinator.sentActionCount();
                        this.D = (boolean)(1);
                        this.E = (boolean)(0);
                        this.F = -1;
                        var9 = ((1520702056) - (1747270204)) / (4)
                           + 712659769;

                        while (true) {
                           int var44;
                           switch (var9) {
                              case 656017725:
                                 ar.d(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("47u6134tfoqqg", 32) ^ 286190890445990736L),
                                    Float.intBitsToFloat(-1082130432),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bk54tibjjcur6", 32) ^ -418661511075562650L),
                                    13,
                                    (boolean)(0),
                                    0.0,
                                    Float.intBitsToFloat(0),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bp5u1dhsevtaq", 32) ^ 245377376344601946L),
                                    -1
                                 );
                                 var9 = 9770190 / (14) + -795115187;
                                 continue;
                              case 656017726:
                                 if (this.E) {
                                    var9 = (
                                             Math.max(845193129, 33707612)
                                                + (2085489754)
                                                + (996838533)
                                          )
                                          * (1688809563)
                                       + (-1010732819);
                                 } else {
                                    var9 = -1825787579;
                                    var9 = gU.bI(var9, 458223289);
                                 }
                                 continue;
                              case 656017727:
                                 return (boolean)((int)-755763264L ^ true);
                              case 656017728:
                                 var44 = 8;
                                 var9 = (1816622284)
                                    + 2079991249
                                    + 694953393
                                    - (-988408360);
                                 break;
                              case 656017729:
                                 this.j.player.swingHand(Hand.MAIN_HAND);
                                 this.p += 1;
                                 this.H = var5;
                                 this.G = this.o + Math.max(0, this.i.placeDelayTicks()) + (1);
                                 if (this.i.retryIfNotAck()) {
                                    var9 = -2009847813;
                                    var9 = gU.bJ(var9, -126936483);
                                 } else {
                                    var9 = ((231611866) - (-703174300) - -1507116832)
                                          * 2040209379
                                       + 1522485568;
                                 }
                                 continue;
                              case 656017730:
                                 var44 = 20;
                                 var9 = 1816622284 + 2079991249 + 694953393 - -988408360;
                                 break;
                              case 656017731:
                                 this.D = (boolean)(0);
                                 var9 = -2133811149;
                                 var9 = gU.bG(var9, -1674535120);
                                 continue;
                              case 656017732:
                              default:
                                 try {
                                    this.t(var1, var2);
                                 } catch (Throwable var16) {
                                    Throwable var10000 = var16;
                                    var9 = 697968011;
                                    var9 = gU.bK(var9, 244372963);
                                    switch (var9) {
                                       case 2001584462:
                                       default:
                                          while (true) {
                                             boolean var12 = false /* VF: Semaphore variable */;

                                             Throwable var8;
                                             try {
                                                var12 = true;
                                                var8 = var10000;
                                                var12 = false;
                                             } finally {
                                                if (var12) {
                                                   var9 = 697968011;
                                                   var9 = gU.bK(var9, 244372963);
                                                   switch (var9) {
                                                      case 2001584462:
                                                      default:
                                                         continue;
                                                      case 2001584463:
                                                         throw null;
                                                   }
                                                }
                                             }

                                             var9 = -1998259008;
                                             var9 = gU.bH(var9, -1214819825);
                                             switch (var9) {
                                                case 1641270757:
                                                   com.nnpg.aliceclient.access.b.G.h(2, 1);
                                                   nJ.a();
                                                case 1641270758:
                                                default:
                                                   this.D = (boolean)(0);
                                                   throw var8;
                                             }
                                          }
                                       case 2001584463:
                                          throw null;
                                    }
                                 }

                                 var9 = ((1254632928) * -711672053 + -1713396106)
                                       * (1742344739)
                                    - -1260084810
                                    - (-1858076407);
                                 continue;
                              case 656017733:
                                 if (GrimCombatCoordinator.sentActionCount() == var7) {
                                    var9 = Math.max(
                                          Math.max(
                                             (-1825787579) - -1262087946 ^ 114284130,
                                             -218868923
                                          ),
                                          1252098993
                                       )
                                       - 596081266;
                                 } else {
                                    var9 = Math.max(-1366342161, 102671186) * (1016590041)
                                       ^ -214737510
                                       ^ -318375847;
                                 }
                                 continue;
                           }

                           switch (var9) {
                              case 1285007990:
                              default:
                                 int var17 = var44;
                                 this.k.put(var1.a(), new kU(this.o + var17, this.F, var1.b()));
                                 this.x = var1.a();
                                 this.y = this.o;
                                 this.i.onPlaced(var1.a());
                                 return (boolean)(1);
                              case 1285007991:
                                 mj.f(
                                    3,
                                    Long.parseUnsignedLong("da48e7jeg8hq4", 32) ^ -3093675814457948347L,
                                    Long.parseUnsignedLong("5va7p760rja4n", 32) ^ 6893033255075424406L,
                                    Long.parseUnsignedLong("c8gvv3s9531sr", 32) ^ -4304316309919660133L,
                                    Long.parseUnsignedLong("babcg62epp6fi", 32) ^ -5391494640415499790L,
                                    Long.parseUnsignedLong("chi4l19m0h89c", 32) ^ -3978766398787116754L,
                                    Long.parseUnsignedLong("bvdu14gc5dsol", 32) ^ -4632021330955930859L,
                                    Long.parseUnsignedLong("8eambg95j45c4", 32) ^ -8706923169099672096L,
                                    Long.parseUnsignedLong("duo32bu3m48c5", 32) ^ -2350770843054628473L
                                 );
                                 oV.j(2, 2);
                                 return (boolean)(0);
                           }
                        }
                     case -905523109:
                        return (boolean)((int)-727602854L ^ true);
                     case -905523108:
                        if (!GrimCombatCoordinator.selectSilent(this.i.participant(), var2.slot())) {
                           var9 = 783888576;
                           var9 = gU.bF(var9, -1116158535);
                        } else {
                           var9 = -2088145479;
                           var9 = gU.bE(var9, 427176900);
                        }
                        break;
                     case -905523107:
                     default:
                        if (var3 > (Long.parseUnsignedLong("cue53clalfd7n", 32) ^ -3514879853543836425L)) {
                           var9 = (129359368) / (14) + -871852571 - (42910494);
                        } else {
                           var9 = -310444442 ^ 895460822 ^ 304581606;
                        }
                        break;
                     case -905523106:
                        return (boolean)((int)-1291076856L ^ true);
                     case -905523105:
                        return (boolean)(0);
                     case -905523104:
                        if (var5 - this.H < var3) {
                           var9 = (Math.max(-957174629, 1452995183) ^ -361404545) / 3
                              - -2135757608
                              + (1628736390);
                        } else {
                           var9 = -310444442 ^ 895460822 ^ 304581606;
                        }
                  }
               }
            case -992164291:
               return (boolean)((int)-649843744L ^ true);
            case -992164290:
               if (this.C) {
                  var9 = Math.max(
                        Math.max(413299551, 166780275) ^ 250948413,
                        -878349901
                     )
                     - (1366987303);
               } else {
                  var9 = 1497720157;
                  var9 = gU.bx(var9, 1477241071);
               }
         }
      }
   }

   private void t(gR param1, FindItemResult param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 1427689409
      // 003: ldc2_w 366636459
      // 006: l2i
      // 007: ldc_w 366636456
      // 00a: ixor
      // 00b: idiv
      // 00c: ldc_w -1259955940
      // 00f: i2l
      // 010: ldc_w -1326574678
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: iadd
      // 017: istore 7
      // 019: goto 1a8
      // 01c: aload 0
      // 01d: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 020: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 023: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 026: invokevirtual net/minecraft/entity/player/PlayerInventory.getSelectedSlot ()I
      // 029: istore 3
      // 02a: iload 3
      // 02b: aload 2
      // 02c: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 02f: if_icmpne 3a4
      // 032: goto 3c2
      // 035: aload 0
      // 036: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 039: getfield net/minecraft/client/MinecraftClient.interactionManager Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 03c: aload 0
      // 03d: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 040: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 043: getstatic net/minecraft/util/Hand.MAIN_HAND Lnet/minecraft/util/Hand;
      // 046: new net/minecraft/util/hit/BlockHitResult
      // 049: dup
      // 04a: aload 1
      // 04b: invokevirtual com/nnpg/aliceclient/access/b/gR.d ()Lnet/minecraft/util/math/Vec3d;
      // 04e: aload 1
      // 04f: invokevirtual com/nnpg/aliceclient/access/b/gR.c ()Lnet/minecraft/util/math/Direction;
      // 052: aload 1
      // 053: invokevirtual com/nnpg/aliceclient/access/b/gR.b ()Lnet/minecraft/util/math/BlockPos;
      // 056: ldc_w -392562187
      // 059: i2l
      // 05a: ldc_w -392562187
      // 05d: i2l
      // 05e: lxor
      // 05f: l2i
      // 060: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 063: invokevirtual net/minecraft/client/network/ClientPlayerInteractionManager.interactBlock (Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;
      // 066: pop
      // 067: return
      // 068: aload 0
      // 069: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 06c: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 06f: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 072: iload 3
      // 073: invokevirtual net/minecraft/entity/player/PlayerInventory.getStack (I)Lnet/minecraft/item/ItemStack;
      // 076: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 079: astore 4
      // 07b: aload 0
      // 07c: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 07f: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 082: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 085: aload 2
      // 086: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 089: invokevirtual net/minecraft/entity/player/PlayerInventory.getStack (I)Lnet/minecraft/item/ItemStack;
      // 08c: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 08f: astore 5
      // 091: aload 0
      // 092: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 095: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 098: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 09b: iload 3
      // 09c: aload 5
      // 09e: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 0a1: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 0a4: goto 3e5
      // 0a7: aload 0
      // 0a8: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 0ab: getfield net/minecraft/client/MinecraftClient.interactionManager Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 0ae: aload 0
      // 0af: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 0b2: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0b5: getstatic net/minecraft/util/Hand.MAIN_HAND Lnet/minecraft/util/Hand;
      // 0b8: new net/minecraft/util/hit/BlockHitResult
      // 0bb: dup
      // 0bc: aload 1
      // 0bd: invokevirtual com/nnpg/aliceclient/access/b/gR.d ()Lnet/minecraft/util/math/Vec3d;
      // 0c0: aload 1
      // 0c1: invokevirtual com/nnpg/aliceclient/access/b/gR.c ()Lnet/minecraft/util/math/Direction;
      // 0c4: aload 1
      // 0c5: invokevirtual com/nnpg/aliceclient/access/b/gR.b ()Lnet/minecraft/util/math/BlockPos;
      // 0c8: ldc_w 2095964454
      // 0cb: i2l
      // 0cc: ldc_w 2095964454
      // 0cf: i2l
      // 0d0: lxor
      // 0d1: l2i
      // 0d2: invokespecial net/minecraft/util/hit/BlockHitResult.<init> (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;Z)V
      // 0d5: invokevirtual net/minecraft/client/network/ClientPlayerInteractionManager.interactBlock (Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;
      // 0d8: pop
      // 0d9: goto 405
      // 0dc: aload 0
      // 0dd: getfield com/nnpg/aliceclient/access/b/gD.E Z
      // 0e0: ifeq 423
      // 0e3: goto 453
      // 0e6: aload 0
      // 0e7: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 0ea: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ed: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 0f0: aload 2
      // 0f1: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 0f4: aload 0
      // 0f5: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 0f8: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0fb: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 0fe: iload 3
      // 0ff: invokevirtual net/minecraft/entity/player/PlayerInventory.getStack (I)Lnet/minecraft/item/ItemStack;
      // 102: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 105: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 108: goto 471
      // 10b: aload 0
      // 10c: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 10f: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 112: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 115: aload 2
      // 116: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 119: aload 5
      // 11b: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 11e: goto 4af
      // 121: aload 0
      // 122: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 125: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 128: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 12b: iload 3
      // 12c: aload 4
      // 12e: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 131: goto 4f1
      // 134: nop
      // 135: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.pp$2ef9c39d$cleanInventoryWindowAvailable ()Z
      // 138: pop
      // 139: ldc_w -1656176822
      // 13c: i2l
      // 13d: ldc_w -1563902134
      // 140: i2l
      // 141: lxor
      // 142: l2i
      // 143: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 146: invokestatic com/nnpg/aliceclient/access/b/ar.j (F)Ljava/lang/Float;
      // 149: pop
      // 14a: astore 6
      // 14c: goto 50f
      // 14f: aload 0
      // 150: getfield com/nnpg/aliceclient/access/b/gD.E Z
      // 153: ifeq 54d
      // 156: goto 569
      // 159: aload 0
      // 15a: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 15d: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 160: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 163: aload 2
      // 164: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 167: aload 0
      // 168: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 16b: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 16e: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 171: iload 3
      // 172: invokevirtual net/minecraft/entity/player/PlayerInventory.getStack (I)Lnet/minecraft/item/ItemStack;
      // 175: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 178: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 17b: goto 587
      // 17e: aload 0
      // 17f: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 182: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 185: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 188: aload 2
      // 189: invokevirtual com/nnpg/aliceclient/utils/FindItemResult.slot ()I
      // 18c: aload 5
      // 18e: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 191: goto 5a7
      // 194: aload 0
      // 195: getfield com/nnpg/aliceclient/access/b/gD.j Lnet/minecraft/client/MinecraftClient;
      // 198: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 19b: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 19e: iload 3
      // 19f: aload 4
      // 1a1: invokevirtual net/minecraft/entity/player/PlayerInventory.setStack (ILnet/minecraft/item/ItemStack;)V
      // 1a4: aload 6
      // 1a6: athrow
      // 1a7: return
      // 1a8: iload 7
      // 1aa: tableswitch -398 543565130 543565131 154 -398
      // 1c0: iload 7
      // 1c2: tableswitch -397 729272090 729272092 -346 -397 145
      // 1dc: iload 7
      // 1de: tableswitch -311 1837686886 1837686892 -258 -211 -248 -189 120 -55 -311
      // 208: iload 7
      // 20a: tableswitch -192 -608401841 -608401840 -214 -192
      // 220: iload 7
      // 222: tableswitch -211 -2115623705 -2115623701 -164 -142 -211 53 -201
      // 244: ldc_w 85341618
      // 247: i2l
      // 248: ldc_w 85341623
      // 24b: i2l
      // 24c: lxor
      // 24d: l2i
      // 24e: invokestatic com/nnpg/aliceclient/access/b/kM.m (I)Ljava/util/Comparator;
      // 251: pop
      // 252: return
      // 253: nop
      // 254: aconst_null
      // 255: athrow
      // 256: return
      // 257: nop
      // 258: ldc2_w -2052973664
      // 25b: l2i
      // 25c: ldc_w -2052973659
      // 25f: ixor
      // 260: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 263: bipush 59
      // 265: aaload
      // 266: bipush 32
      // 268: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 26b: ldc2_w -1027561622783789980
      // 26e: lxor
      // 26f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 272: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 275: bipush 56
      // 277: aaload
      // 278: bipush 32
      // 27a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 27d: ldc2_w 6927866487782356735
      // 280: lxor
      // 281: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 284: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 287: bipush 61
      // 289: aaload
      // 28a: bipush 32
      // 28c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 28f: ldc2_w 1802847635224605885
      // 292: lxor
      // 293: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 296: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 299: bipush 60
      // 29b: aaload
      // 29c: bipush 32
      // 29e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a1: ldc2_w -9163930146171589793
      // 2a4: lxor
      // 2a5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2a8: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 2ab: bipush 65
      // 2ad: aaload
      // 2ae: bipush 32
      // 2b0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2b3: ldc2_w 5913750547563177762
      // 2b6: lxor
      // 2b7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ba: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 2bd: bipush 57
      // 2bf: aaload
      // 2c0: bipush 32
      // 2c2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c5: ldc2_w -8925676747824995931
      // 2c8: lxor
      // 2c9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2cc: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 2cf: bipush 55
      // 2d1: aaload
      // 2d2: bipush 32
      // 2d4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2d7: ldc2_w -4280157954429651085
      // 2da: lxor
      // 2db: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2de: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 2e1: bipush 66
      // 2e3: aaload
      // 2e4: bipush 32
      // 2e6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2e9: ldc2_w -7442046888078259594
      // 2ec: lxor
      // 2ed: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f0: invokestatic com/nnpg/aliceclient/access/b/mj.g (IDDDDDDDD)D
      // 2f3: pop2
      // 2f4: dconst_1
      // 2f5: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 2f8: bipush 58
      // 2fa: aaload
      // 2fb: bipush 32
      // 2fd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 300: ldc2_w 4026637096434928904
      // 303: lxor
      // 304: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 307: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 30a: bipush 64
      // 30c: aaload
      // 30d: bipush 32
      // 30f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 312: ldc2_w -8179631016798541032
      // 315: lxor
      // 316: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 319: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 31c: bipush 62
      // 31e: aaload
      // 31f: bipush 32
      // 321: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 324: ldc2_w 2628633079318233132
      // 327: lxor
      // 328: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 32b: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 32e: bipush 54
      // 330: aaload
      // 331: bipush 32
      // 333: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 336: ldc2_w 1076696603775605205
      // 339: lxor
      // 33a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 33d: getstatic com/nnpg/aliceclient/access/b/gD.I [Ljava/lang/String;
      // 340: bipush 63
      // 342: aaload
      // 343: bipush 32
      // 345: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 348: ldc2_w 4154147662031773264
      // 34b: lxor
      // 34c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 34f: ldc2_w -1946942482
      // 352: l2i
      // 353: ldc_w -1267465234
      // 356: ixor
      // 357: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 35a: ldc_w -1561888026
      // 35d: i2l
      // 35e: ldc_w -1654162714
      // 361: i2l
      // 362: lxor
      // 363: l2i
      // 364: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 367: invokestatic com/nnpg/aliceclient/access/b/pc.c (DDDDDDFF)[F
      // 36a: pop
      // 36b: ldc2_w -1179003228
      // 36e: l2i
      // 36f: ldc_w -674917219
      // 372: ixor
      // 373: ldc_w 621297071
      // 376: i2l
      // 377: ldc_w 2125347435
      // 37a: i2l
      // 37b: lxor
      // 37c: l2i
      // 37d: iadd
      // 37e: ldc_w 1903976403
      // 381: i2l
      // 382: ldc_w -1122500736
      // 385: i2l
      // 386: lxor
      // 387: l2i
      // 388: imul
      // 389: ldc_w 1173222277
      // 38c: i2l
      // 38d: ldc_w 1798184269
      // 390: i2l
      // 391: lxor
      // 392: l2i
      // 393: invokestatic java/lang/Math.max (II)I
      // 396: ldc2_w 1833464236
      // 399: l2i
      // 39a: ldc_w 1060059231
      // 39d: ixor
      // 39e: isub
      // 39f: istore 7
      // 3a1: goto 220
      // 3a4: ldc_w -268653388
      // 3a7: i2l
      // 3a8: ldc_w 1172344849
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: istore 7
      // 3b0: iload 7
      // 3b2: ldc2_w -470325501
      // 3b5: l2i
      // 3b6: ldc_w -31995141
      // 3b9: ixor
      // 3ba: invokestatic com/nnpg/aliceclient/access/b/gU.bf (II)I
      // 3bd: istore 7
      // 3bf: goto 1c0
      // 3c2: ldc2_w -246318961
      // 3c5: l2i
      // 3c6: ldc_w 131320079
      // 3c9: ixor
      // 3ca: ldc_w -111799990
      // 3cd: ixor
      // 3ce: ldc2_w 1829250432
      // 3d1: l2i
      // 3d2: ldc_w 1829250445
      // 3d5: ixor
      // 3d6: idiv
      // 3d7: ldc2_w -1004997602
      // 3da: l2i
      // 3db: ldc_w -296188260
      // 3de: ixor
      // 3df: ixor
      // 3e0: istore 7
      // 3e2: goto 1c0
      // 3e5: ldc_w -518448261
      // 3e8: i2l
      // 3e9: ldc_w 780242689
      // 3ec: i2l
      // 3ed: lxor
      // 3ee: l2i
      // 3ef: istore 7
      // 3f1: iload 7
      // 3f3: ldc_w -1993005681
      // 3f6: i2l
      // 3f7: ldc_w -113243053
      // 3fa: i2l
      // 3fb: lxor
      // 3fc: l2i
      // 3fd: invokestatic com/nnpg/aliceclient/access/b/gU.bg (II)I
      // 400: istore 7
      // 402: goto 1dc
      // 405: ldc2_w 1717807425
      // 408: l2i
      // 409: ldc_w -1749631997
      // 40c: ixor
      // 40d: istore 7
      // 40f: iload 7
      // 411: ldc_w 1305788863
      // 414: i2l
      // 415: ldc_w -737678111
      // 418: i2l
      // 419: lxor
      // 41a: l2i
      // 41b: invokestatic com/nnpg/aliceclient/access/b/gU.bh (II)I
      // 41e: istore 7
      // 420: goto 1dc
      // 423: ldc_w -1161513347
      // 426: i2l
      // 427: ldc_w 619841736
      // 42a: i2l
      // 42b: lxor
      // 42c: l2i
      // 42d: ldc2_w -1120165386
      // 430: l2i
      // 431: ldc_w -2007630526
      // 434: ixor
      // 435: isub
      // 436: ldc_w 192336841
      // 439: i2l
      // 43a: ldc_w -1989502475
      // 43d: i2l
      // 43e: lxor
      // 43f: l2i
      // 440: invokestatic java/lang/Math.max (II)I
      // 443: ldc_w -2023458831
      // 446: i2l
      // 447: ldc_w 2086401643
      // 44a: i2l
      // 44b: lxor
      // 44c: l2i
      // 44d: isub
      // 44e: istore 7
      // 450: goto 1dc
      // 453: ldc_w -1712629242
      // 456: i2l
      // 457: ldc_w -157639465
      // 45a: i2l
      // 45b: lxor
      // 45c: l2i
      // 45d: istore 7
      // 45f: iload 7
      // 461: ldc2_w 542259233
      // 464: l2i
      // 465: ldc_w 711993254
      // 468: ixor
      // 469: invokestatic com/nnpg/aliceclient/access/b/gU.bi (II)I
      // 46c: istore 7
      // 46e: goto 1dc
      // 471: ldc2_w -1114281100
      // 474: l2i
      // 475: ldc_w -1934337494
      // 478: ixor
      // 479: ldc_w 2136310109
      // 47c: i2l
      // 47d: ldc_w 2136310102
      // 480: i2l
      // 481: lxor
      // 482: l2i
      // 483: idiv
      // 484: ldc2_w -859368706
      // 487: l2i
      // 488: ldc_w 7677601
      // 48b: ixor
      // 48c: ixor
      // 48d: ldc2_w -151644919
      // 490: l2i
      // 491: ldc_w -1390084595
      // 494: ixor
      // 495: invokestatic java/lang/Math.max (II)I
      // 498: ldc2_w 102381039
      // 49b: l2i
      // 49c: ldc_w 1636845543
      // 49f: ixor
      // 4a0: iadd
      // 4a1: ldc2_w -199567699
      // 4a4: l2i
      // 4a5: ldc_w 1580291568
      // 4a8: ixor
      // 4a9: iadd
      // 4aa: istore 7
      // 4ac: goto 1dc
      // 4af: ldc2_w -192899071
      // 4b2: l2i
      // 4b3: ldc_w -979261089
      // 4b6: ixor
      // 4b7: ldc2_w -1167982363
      // 4ba: l2i
      // 4bb: ldc_w -1167982354
      // 4be: ixor
      // 4bf: idiv
      // 4c0: ldc2_w -1627633849
      // 4c3: l2i
      // 4c4: ldc_w 1380872984
      // 4c7: ixor
      // 4c8: ixor
      // 4c9: ldc_w 1997712268
      // 4cc: i2l
      // 4cd: ldc_w 750796936
      // 4d0: i2l
      // 4d1: lxor
      // 4d2: l2i
      // 4d3: invokestatic java/lang/Math.max (II)I
      // 4d6: ldc_w 1319347255
      // 4d9: i2l
      // 4da: ldc_w 690607679
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: iadd
      // 4e1: ldc_w 112971122
      // 4e4: i2l
      // 4e5: ldc_w -1399828945
      // 4e8: i2l
      // 4e9: lxor
      // 4ea: l2i
      // 4eb: iadd
      // 4ec: istore 7
      // 4ee: goto 1dc
      // 4f1: ldc_w 729472165
      // 4f4: i2l
      // 4f5: ldc_w 257636799
      // 4f8: i2l
      // 4f9: lxor
      // 4fa: l2i
      // 4fb: istore 7
      // 4fd: iload 7
      // 4ff: ldc2_w 1320413409
      // 502: l2i
      // 503: ldc_w -1808075227
      // 506: ixor
      // 507: invokestatic com/nnpg/aliceclient/access/b/gU.bj (II)I
      // 50a: istore 7
      // 50c: goto 1dc
      // 50f: ldc2_w 715318433
      // 512: l2i
      // 513: ldc_w -205274840
      // 516: ixor
      // 517: ldc2_w 1111243703
      // 51a: l2i
      // 51b: ldc_w 430917116
      // 51e: ixor
      // 51f: imul
      // 520: ldc_w -634940069
      // 523: i2l
      // 524: ldc_w 119828071
      // 527: i2l
      // 528: lxor
      // 529: l2i
      // 52a: ixor
      // 52b: ldc_w -761183654
      // 52e: i2l
      // 52f: ldc_w -761183662
      // 532: i2l
      // 533: lxor
      // 534: l2i
      // 535: idiv
      // 536: ldc2_w -832300803
      // 539: l2i
      // 53a: ldc_w -1520990729
      // 53d: ixor
      // 53e: isub
      // 53f: ldc2_w -1652254253
      // 542: l2i
      // 543: ldc_w 1960974051
      // 546: ixor
      // 547: iadd
      // 548: istore 7
      // 54a: goto 220
      // 54d: ldc2_w 983851239
      // 550: l2i
      // 551: ldc_w -1571710604
      // 554: ixor
      // 555: istore 7
      // 557: iload 7
      // 559: ldc2_w -1854081175
      // 55c: l2i
      // 55d: ldc_w -1751292635
      // 560: ixor
      // 561: invokestatic com/nnpg/aliceclient/access/b/gU.bk (II)I
      // 564: istore 7
      // 566: goto 220
      // 569: ldc_w 969662393
      // 56c: i2l
      // 56d: ldc_w -913903355
      // 570: i2l
      // 571: lxor
      // 572: l2i
      // 573: istore 7
      // 575: iload 7
      // 577: ldc2_w -437406150
      // 57a: l2i
      // 57b: ldc_w -345683561
      // 57e: ixor
      // 57f: invokestatic com/nnpg/aliceclient/access/b/gU.bl (II)I
      // 582: istore 7
      // 584: goto 220
      // 587: ldc_w -1516309429
      // 58a: i2l
      // 58b: ldc_w 118673197
      // 58e: i2l
      // 58f: lxor
      // 590: l2i
      // 591: istore 7
      // 593: iload 7
      // 595: ldc_w -1470818945
      // 598: i2l
      // 599: ldc_w -1280825793
      // 59c: i2l
      // 59d: lxor
      // 59e: l2i
      // 59f: invokestatic com/nnpg/aliceclient/access/b/gU.bm (II)I
      // 5a2: istore 7
      // 5a4: goto 220
      // 5a7: ldc2_w -141071557
      // 5aa: l2i
      // 5ab: ldc_w 1427853405
      // 5ae: ixor
      // 5af: istore 7
      // 5b1: iload 7
      // 5b3: ldc2_w 1871762401
      // 5b6: l2i
      // 5b7: ldc_w 2012769782
      // 5ba: ixor
      // 5bb: invokestatic com/nnpg/aliceclient/access/b/gU.bn (II)I
      // 5be: istore 7
      // 5c0: goto 220
      // 5c3: ldc_w -836103282
      // 5c6: i2l
      // 5c7: ldc_w 898053874
      // 5ca: i2l
      // 5cb: lxor
      // 5cc: l2i
      // 5cd: ldc_w -1821843664
      // 5d0: i2l
      // 5d1: ldc_w -206585124
      // 5d4: i2l
      // 5d5: lxor
      // 5d6: l2i
      // 5d7: isub
      // 5d8: ldc2_w -789605217
      // 5db: l2i
      // 5dc: ldc_w -1070932068
      // 5df: ixor
      // 5e0: iadd
      // 5e1: ldc2_w 864738709
      // 5e4: l2i
      // 5e5: ldc_w 60550696
      // 5e8: ixor
      // 5e9: iadd
      // 5ea: istore 7
      // 5ec: goto 208
      // try (77 -> 102): 656 null
      // try (150 -> 152): 656 null
   }

   private int u() {
      return Math.max(1, Math.min(8, this.i.blocksPerTick()));
   }

   private gR v(BlockPos var1, FindItemResult var2) {
      int var6 = -364006077 - -915942690 + -1719911475;

      while (true) {
         switch (var6) {
            case -1167974864:
               return null;
            case -1167974863:
               Iterator var3 = this.y(var1).iterator();
               var6 = 404387844;
               var6 = gU.aN(var6, -237422995);

               label52:
               while (true) {
                  vj var4;
                  Vec2f var5;
                  switch (var6) {
                     case -1737915377:
                        break label52;
                     case -1737915376:
                        return null;
                     case -1737915375:
                        var4 = (vj)var3.next();
                        var5 = this.I(var4.d());
                        if (!this.G(var5.x, var5.y, var4.a())) {
                           var6 = -1842800137
                                 * -299131047
                                 / 11
                                 * -907991561
                              - 1826401399;
                        } else {
                           var6 = ((-1942344366) / 11 ^ -1843296751)
                              - -801398271;
                        }
                        break;
                     case -1737915374:
                     default:
                        if (var3.hasNext()) {
                           var6 = -482830672;
                           var6 = gU.aO(var6, -367647515);
                        } else {
                           var6 = (
                                    Math.max((-322414731) * -1754128569, -699368151)
                                       ^ 512010438
                                 )
                                 * (-1500932927)
                              + (1304073115);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var6) {
                        case -1759740137:
                           return new gR(var1, var4.a(), var4.b(), var4.c(), var5.x, var5.y);
                        case -1759740136:
                           if (!this.J(var1, var4.a(), var4.b(), var4.c(), var2)) {
                              var6 = 1693505878 * (-602507141) * (1361282785)
                                 + 53612297;
                           } else {
                              var6 = 640752799;
                              var6 = gU.aQ(var6, -1773641041);
                           }
                           break;
                        case -1759740135:
                           break label52;
                        case -1759740134:
                        default:
                           var6 = 404387844;
                           var6 = gU.aP(var6, -1233172969);
                           continue label52;
                        case -1759740133:
                           var6 = Math.max(404387844, -1380865634)
                                    / 12
                                    * (1290054357)
                                 - (2052035268)
                              ^ -861779567;
                           continue label52;
                     }
                  }
               }

               af.e();
               return null;
            case -1167974862:
            default:
               if (!this.K(var1)) {
                  var6 = Math.max(1894378999, 1393065079) ^ -896797753;
               } else {
                  var6 = -1107716738;
                  var6 = gU.aM(var6, -1937216115);
               }
               break;
            case -1167974861:
               throw null;
         }
      }
   }

   private gR w(gR var1, BlockPos var2, FindItemResult var3) {
      return this.x(var1.e(), var1.f(), var2, var3);
   }

   private gR x(float var1, float var2, BlockPos var3, FindItemResult var4) {
      int var7 = -1886496501;
      var7 = gU.db(var7, 1635360823);

      while (true) {
         switch (var7) {
            case 901034501:
               InvUtils.swapBack();
               return null;
            case 901034502:
               Iterator var5 = this.y(var3).iterator();
               var7 = 697556635 ^ 1096124867 ^ -1391679949 ^ 754527256;

               label57:
               while (true) {
                  vj var6;
                  switch (var7) {
                     case -382476942:
                        return null;
                     case -382476941:
                     default:
                        if (var5.hasNext()) {
                           var7 = -1577148580;
                           var7 = gU.cX(var7, 341665634);
                        } else {
                           var7 = -1110204622 / (8) ^ 512339605;
                        }
                        continue;
                     case -382476940:
                        var6 = (vj)var5.next();
                        if (!this.G(var1, var2, var6.a())) {
                           var7 = 781463292;
                           var7 = gU.cY(var7, -1161373013);
                        } else {
                           var7 = Math.max(16200380, -1035113691) - -1429211283;
                        }
                        break;
                     case -382476939:
                        com.nnpg.aliceclient.access.b.t.i(
                           10,
                           Double.longBitsToDouble(Long.parseUnsignedLong("41jpu85im17p8", 32) ^ 9169115816944246568L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6lqrk80j4s4oc", 32) ^ 6128119536837071628L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("28ogtl54o20k0", 32) ^ 2621690546002920064L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1773snbjm4ugp", 32) ^ -6022301459513443815L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cdg6ho8462nr0", 32) ^ -8731123146270089376L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fohfk9p1v9e1a", 32) ^ 4874570788683167786L),
                           (boolean)(1),
                           2
                        );
                        var7 = Math.max(
                                 Math.max((-541243306) / (2), 1989381548),
                                 -284943691
                              )
                              / 16
                           - -205438356;
                        continue;
                  }

                  while (true) {
                     switch (var7) {
                        case 1445411662:
                           var7 = 697556635;
                           var7 = gU.da(var7, 681709617);
                           continue label57;
                        case 1445411663:
                           if (!this.J(var3, var6.a(), var6.b(), var6.c(), var4)) {
                              var7 = 1477413324;
                              var7 = gU.cZ(var7, -1340302131);
                           } else {
                              var7 = -2027792126 - (821763504);
                           }
                           break;
                        case 1445411664:
                           kk.c(Double.longBitsToDouble(Long.parseUnsignedLong("891urjd0p37id", 32) ^ -4285215060553261491L));
                        case 1445411666:
                           return new gR(var3, var6.a(), var6.b(), var6.c(), var1, var2);
                        case 1445411665:
                        default:
                           var7 = 697556635
                              ^ 1096124867
                              ^ -1391679949
                              ^ 754527256;
                           continue label57;
                     }
                  }
               }
            case 901034503:
               return null;
            case 901034504:
            default:
               if (!this.K(var3)) {
                  var7 = 905655756 / (15) + (822330845)
                     ^ -1353607245
                     ^ -1367857139;
               } else {
                  var7 = -2123865261;
                  var7 = gU.cT(var7, -332221322);
               }
               break;
            case 901034505:
               return null;
            case 901034506:
               if (!this.ac(var3)) {
                  var7 = -1914017946;
                  var7 = gU.cW(var7, 1603735702);
               } else {
                  var7 = -1644328775 * -1732545303 - -1204711813 - (1995572192);
               }
               break;
            case 901034507:
               if (this.C) {
                  var7 = -704009683;
                  var7 = gU.cV(var7, 1910439391);
               } else {
                  var7 = -1644328775;
                  var7 = gU.cU(var7, 1897767608);
               }
         }
      }
   }

   private List<vj> y(BlockPos var1) {
      int var11 = Math.max(2099284959 * (1504317801), 1078424387) / (5)
            + (1347552599)
         ^ 1559203304;
      switch (var11) {
         case 29528460:
         default:
            ArrayList var2 = new ArrayList(6);
            Direction[] var3 = a;
            int var4 = var3.length;
            int var5 = 0;
            var11 = -1184915592;
            var11 = gU.s(var11, 1841861440);

            label56:
            while (true) {
               BlockPos var7;
               Direction var8;
               switch (var11) {
                  case -2034611655:
                     Direction var6 = var3[var5];
                     var7 = var1.offset(var6);
                     var8 = var6.getOpposite();
                     if (!this.z(var7)) {
                        var11 = 2014727584;
                        var11 = gU.u(var11, -341350969);
                     } else {
                        var11 = (-1170924275 ^ -781568617 ^ -435739132)
                           + (-1250585928)
                           + 1724015421;
                     }
                     break;
                  case -2034611654:
                  default:
                     if (var5 < var4) {
                        var11 = (
                              (1475068978) / 2 / (5)
                                 ^ -516221039
                           )
                           - (1543530346)
                           - 121053085;
                     } else {
                        var11 = 591298547;
                        var11 = gU.t(var11, 391735169);
                     }
                     continue;
                  case -2034611653:
                     ClickGuiKey.createScreen();
                     return null;
                  case -2034611652:
                     return var2;
               }

               while (true) {
                  switch (var11) {
                     case -1450179439:
                        Vec3d var9 = var7.toCenterPos();
                        Vec3d var10 = Vec3d.of(var8.getVector());
                        var2.add(
                           new vj(
                              var7,
                              var8,
                              var9.add(var10.multiply(Double.longBitsToDouble(Long.parseUnsignedLong("abj3gvstl2ijp", 32) ^ -7337365451379225991L))),
                              var9.add(var10.multiply(Double.longBitsToDouble(Long.parseUnsignedLong("3f1n43dc7b6nf", 32) ^ 601838406585636386L)))
                           )
                        );
                        var11 = ((-1254655718) + -77487161) / 7
                           + -601089229
                           + (-658784081);
                        break;
                     case -1450179438:
                        throw null;
                     case -1450179437:
                        if (this.A(var1, var7)) {
                           var11 = (1261409439 - (-992961083) ^ -1437817488)
                                 * 705168137
                              + 340895864
                              - (-1347317029);
                        } else {
                           var11 = 1092812675;
                           var11 = gU.w(var11, -436943619);
                        }
                        break;
                     case -1450179436:
                        if (!this.D(var7, var8)) {
                           var11 = 420173450;
                           var11 = gU.y(var11, -346295164);
                        } else {
                           var11 = -1529287666 / 2
                              - 459552861
                              + (-225982737);
                        }
                        break;
                     case -1450179435:
                        var5++;
                        var11 = -1184915592;
                        var11 = gU.B(var11, -1128309346);
                        continue label56;
                     case -1450179434:
                        var11 = ((-1254655718) + (-77487161)) / 7
                           + -601089229
                           + -658784081;
                        break;
                     case -1450179433:
                        var11 = -1254655718;
                        var11 = gU.x(var11, -846782586);
                        break;
                     case -1450179432:
                     default:
                        var11 = -1254655718;
                        var11 = gU.v(var11, -1515248340);
                        break;
                     case -1450179431:
                        if (!this.E(var7)) {
                           var11 = 45049077;
                           var11 = gU.A(var11, -1078870864);
                        } else {
                           var11 = (
                                 -1948830884 - 1391216897 + -1728856884 ^ 1393797754
                              )
                              - (-650311476);
                        }
                        break;
                     case -1450179430:
                        var11 = -1254655718;
                        var11 = gU.z(var11, 799892849);
                  }
               }
            }
         case 29528461:
            qk.n(
               Double.longBitsToDouble(Long.parseUnsignedLong("8n3i4e8q6mggi", 32) ^ -3771126480672964078L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8v2dd329bqq3s", 32) ^ -3492069714996402052L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ecr0eq52thomv", 32) ^ -6464900973107551521L)
            );
            SendMovementPacketsEvent.Post.get();
            return null;
      }
   }

   private boolean z(BlockPos var1) {
      int var3 = -704610145;
      var3 = gU.cr(var3, 2109545077);
      BlockState var2;
      switch (var3) {
         case 2001598201:
         default:
            var2 = this.j.world.getBlockState(var1);
            if (!var2.isAir()) {
               var3 = (Math.max(-1109031417, -563297351) ^ 593490306)
                     - (-125946026)
                  ^ -703420963;
            } else {
               var3 = -499759534;
               var3 = gU.cl(var3, -1094188717);
            }
            break;
         case 2001598202:
            return (boolean)rW.g(
               (boolean)((int)1550569536L ^ true),
               (boolean)((int)-1407907970L ^ true),
               (boolean)((int)-1620708584L ^ true),
               (boolean)((int)-768983505L ^ true),
               (boolean)(1),
               (boolean)(0),
               (boolean)((int)-1274339357L ^ true),
               (boolean)(1),
               (boolean)((int)601476744L ^ true),
               (boolean)((int)-1454184935L ^ true),
               (boolean)((int)-1639041276L ^ true),
               (boolean)((int)625833621L ^ true),
               (boolean)(1),
               (boolean)((int)952452976L ^ true),
               (boolean)(0),
               (boolean)((int)522534354L ^ true),
               (boolean)(1)
            );
      }

      while (true) {
         int var10000;
         switch (var3) {
            case -760848588:
               if (!BlockUtils.isClickable(var2.getBlock())) {
                  var3 = -1106670522 / 11 ^ 682000640;
               } else {
                  var3 = 1314767070;
                  var3 = gU.co(var3, -1019216131);
               }
               continue;
            case -760848587:
               var10000 = 1;
               var3 = -683551673;
               var3 = gU.cp(var3, 1726508029);
               break;
            case -760848586:
               var10000 = 0;
               var3 = -683551673;
               var3 = gU.cq(var3, -2057249331);
               break;
            case -760848585:
               com.nnpg.aliceclient.access.b.G.a();
               uJ.d(
                  -1,
                  -2,
                  3,
                  11,
                  10,
                  10
               );
               var3 = -1137277262 * -1266569267 ^ -616828290;
               continue;
            case -760848584:
            default:
               if (var2.isReplaceable()) {
                  var3 = -499759534;
                  var3 = gU.cn(var3, -1391621765);
               } else {
                  var3 = 94479854;
                  var3 = gU.cm(var3, 202178442);
               }
               continue;
            case -760848583:
               return (boolean)(0);
         }

         switch (var3) {
            case 1309012522:
            default:
               return (boolean)var10000;
            case 1309012523:
               kM.n(Long.parseUnsignedLong("2kvah15bhhqfh", 32) ^ -3061692422239611383L);
               return (boolean)(0);
         }
      }
   }

   private boolean A(BlockPos var1, BlockPos var2) {
      int var5 = 1304411940;
      var5 = gU.r(var5, 16083170);

      while (true) {
         switch (var5) {
            case 1986690670:
               return (boolean)((int)-952971330L ^ true);
            case 1986690672:
               qk.i(Double.longBitsToDouble(Long.parseUnsignedLong("9g445uai9is3s", 32) ^ -7489338903127035780L));
               nV.a();
            case 1986690671:
               Iterator var3 = this.l.iterator();
               var5 = -44366686;
               var5 = gU.j(var5, -384801018);

               label51:
               while (true) {
                  sK var4;
                  switch (var5) {
                     case -1629875259:
                     default:
                        if (var3.hasNext()) {
                           var5 = 1771838031;
                           var5 = gU.l(var5, -254633727);
                        } else {
                           var5 = -55012507;
                           var5 = gU.k(var5, -1423405841);
                        }
                        continue;
                     case -1629875258:
                        dz.k(-1, -5);
                        var5 = 1832766843;
                        var5 = gU.h(var5, 1806980584);
                        continue;
                     case -1629875257:
                        return (boolean)((int)-897837941L ^ true);
                     case -1629875256:
                        var4 = (sK)var3.next();
                        if (var4.c() <= this.o) {
                           var5 = 266214651;
                           var5 = gU.m(var5, 1432182346);
                        } else {
                           var5 = ((-1613161625) * -221824379 ^ -686513956)
                              + (-681632058);
                        }
                  }

                  while (true) {
                     switch (var5) {
                        case 124014885:
                           if (var4.a().equals(var1)) {
                              var5 = (705089869) + -461020646 ^ 166224463;
                           } else {
                              var5 = 452603262;
                              var5 = gU.o(var5, 1091248786);
                           }
                           break;
                        case 124014886:
                           var5 = Math.max((-44366686) + 46724899, 835829467)
                              - -1829262570;
                           continue label51;
                        case 124014887:
                           return (boolean)((int)-1628135127L ^ true);
                        case 124014888:
                           if (var4.b().equals(var2)) {
                              var5 = -933509012;
                              var5 = gU.q(var5, -1704283700);
                           } else {
                              var5 = 452603262;
                              var5 = gU.p(var5, -1153177796);
                           }
                           break;
                        case 124014889:
                        default:
                           var5 = -44366686;
                           var5 = gU.n(var5, 536927770);
                           continue label51;
                        case 124014890:
                           Keybind.fromKeys(-8, 2);
                           var5 = 547974445 / (5) + -1651471689
                              ^ -1623134416;
                     }
                  }
               }
            case 1986690673:
            default:
               if (this.l.isEmpty()) {
                  var5 = Math.max(
                        856237388 + 361105693 + (-871797139) + (-1566124781),
                        341640598
                     )
                     ^ 1647803384;
               } else {
                  var5 = -511651059;
                  var5 = gU.i(var5, -1672462423);
               }
         }
      }
   }

   private void B(BlockPos var1, kU var2) {
      int var3 = ((-1197763550) / 12 - -801417181 ^ 440257061)
            - (-283702035)
         ^ 390236109;

      while (true) {
         switch (var3) {
            case 1402454034:
               if (var2.c() == null) {
                  var3 = (1302985711 * (856636919) ^ 162869468) + 2044299727;
               } else {
                  var3 = 775467804 / (7) * (-1946234517) ^ -331686488;
               }
               break;
            case 1402454035:
               sk.c(-1, 2, 100);
               var3 = -342324021;
               var3 = gU.eI(var3, 59757767);
               break;
            case 1402454036:
               return;
            case 1402454037:
            default:
               if (var2 != null) {
                  var3 = -847204473;
                  var3 = gU.eJ(var3, -1826375123);
               } else {
                  var3 = (1302985711 * (856636919) ^ 162869468) + (2044299727);
               }
               break;
            case 1402454038:
               this.l.add(new sK(var1, var2.c(), this.o + (20)));
               return;
         }
      }
   }

   private Vec3d C() {
      int var2 = -618503174;
      var2 = gU.eM(var2, -346098659);
      Vec3d var1;
      switch (var2) {
         case 200960450:
            return sZ.b(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1092616192));
         case 200960451:
         default:
            var1 = this.A;
            if (var1 != null) {
               var2 = ((666724479) * (1651375805) - (-158395213))
                     / 13
                  ^ 1804677589;
            } else {
               var2 = Math.max(
                     Math.max(
                        -471829345 / (11), 656183179
                     ),
                     -2137056612
                  )
                  - -1016897813;
            }
      }

      Vec3d var10000;
      label27:
      while (true) {
         switch (var2) {
            case 1673080992:
               var10000 = this.j.player.getEyePos();
               var2 = -1080277976;
               var2 = gU.eL(var2, -1333466979);
               break label27;
            case 1673080993:
               ct.s(-6, 0, 0);
               NametagUtils.end();
               var2 = Math.max(Math.max(-165965348, 536450644), -1681326228)
                        / 10
                     + (929603513)
                  ^ 1140940006;
               break;
            case 1673080994:
            default:
               var10000 = var1;
               var2 = (-1080277976 - -1600295072) * (-485712589) + (1700932269);
               break label27;
         }
      }

      while (true) {
         switch (var2) {
            case 738539140:
               as.k(3);
               vS.k(1853, (boolean)(0));
               var2 = 778527402;
               var2 = gU.eK(var2, -1885979626);
               break;
            case 738539141:
            default:
               return var10000;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean D(BlockPos var1, Direction var2) {
      int var10 = 1323889998 - (-2116196341);
      double var4;
      double var6;
      double var8;

      var10 = switch (var10) {
         case -854880958 -> throw null;
         default -> {
            Vec3d var3 = this.C();
            var4 = var3.x;
            var6 = var3.y;
            var8 = var3.z;
            switch (<unrepresentable>.a[var2.ordinal()]) {
               case 1:
                  yield (1567821254 / 2 ^ -1392372424) + (-2095813071);
               case 2:
                  var10 = 2051329077;
                  yield gU.dQ(var10, -1251124059);
               case 3:
                  var10 = -1952808317;
                  yield gU.dR(var10, 894946250);
               case 4:
                  yield Math.max(
                        ((-640186805) + -386889381) / 9
                           - (70820407),
                        -759743270
                     )
                     ^ -232126408;
               case 5:
                  var10 = -845183677;
                  yield gU.dS(var10, 1854479135);
               case 6:
                  var10 = -289530507;
                  yield gU.dT(var10, -659081733);
               default:
                  var10 = 432755134;
                  yield gU.dU(var10, 943052464);
            }
         }
      };

      while (true) {
         int var10000;
         switch (var10) {
            case 114295305:
               if (var4 >= var1.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("f0vj9l1qajslk", 32) ^ -3490736488932838732L)) {
                  var10 = Math.max(203087270, -57306006) + -88791964;
               } else {
                  var10 = 465084106;
                  var10 = gU.dZ(var10, 1151458057);
               }
               continue;
            case 114295306:
               var10000 = 1;
               var10 = -1094752097;
               var10 = gU.ea(var10, -1695502125);
               break;
            case 114295307:
               var10000 = 0;
               var10 = -1094752097;
               var10 = gU.eb(var10, -112342642);
               break;
            case 114295309:
               var10000 = 0;
               var10 = (-1094752097) * (-1094748859) + (-2085338726);
               break;
            case 114295310:
               var10000 = 1;
               var10 = (-1094752097) * (-1094748859) + -2085338726;
               break;
            case 114295311:
               var10000 = 0;
               var10 = (-1094752097) * -1094748859 + (-2085338726);
               break;
            case 114295312:
               nQ.z(
                  Double.longBitsToDouble(Long.parseUnsignedLong("b7ge04tprti54", 32) ^ 878694677992097956L),
                  -6,
                  2,
                  -1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bdltidf6oged4", 32) ^ -8563679990342207068L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("epu3s1buauudq", 32) ^ -3240203545262196294L)
               );
               pq.C(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bvgkssfcsslc2", 32) ^ -17278946130373246L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6flu3chltsajf", 32) ^ 2868726323732163183L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("375b67oifiuol", 32) ^ 8328675502985935637L)
               );
            case 114295308:
               if (var8 <= var1.getZ()) {
                  var10 = -274265673;
                  var10 = gU.dV(var10, 529293119);
               } else {
                  var10 = Math.max(598500046, -421562043) + -200124141 ^ 292469242;
               }
               continue;
            case 114295313:
               var10000 = 1;
               var10 = -1094752097;
               var10 = gU.dY(var10, -1509654387);
               break;
            case 114295314:
               if (var6 >= var1.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("8mtcq9fk9ijqt", 32) ^ -5438771324164419747L)) {
                  var10 = -1199814113 + (908971117) - -405138315;
               } else {
                  var10 = -693986877 - -819109794 + (-10827610);
               }
               continue;
            case 114295315:
               var10000 = 0;
               var10 = (-1094752097) * -1094748859 + -2085338726;
               break;
            case 114295316:
               var10000 = 1;
               var10 = (-1094752097) * -1094748859 + (-2085338726);
               break;
            case 114295317:
               if (var8 >= var1.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("7j1kldotq95c8", 32) ^ 5077409930586396040L)) {
                  var10 = 1518138776;
                  var10 = gU.dX(var10, 1493110051);
               } else {
                  var10 = Math.max(Math.max(173113937, 1704372722), 2014758660)
                     - (1900463349);
               }
               continue;
            case 114295318:
               var10000 = 0;
               var10 = -1094752097;
               var10 = gU.ec(var10, 1247859738);
               break;
            case 114295319:
               var10000 = 1;
               var10 = -1094752097 * (-1094748859) + (-2085338726);
               break;
            case 114295320:
               if (var6 <= var1.getY()) {
                  var10 = Math.max(
                        ((-1994206356) + 1255294143) * (1263612011), 1811621671
                     )
                     ^ 1831544105;
               } else {
                  var10 = (-845916760) / (13) ^ -87091106;
               }
               continue;
            case 114295321:
            default:
               throw new MatchException(null, null);
            case 114295322:
               var10000 = 1;
               var10 = (-1094752097) * -1094748859 + -2085338726;
               break;
            case 114295323:
               var10000 = 0;
               var10 = -1094752097;
               var10 = gU.dW(var10, -1373683074);
               break;
            case 114295324:
               if (var4 <= var1.getX()) {
                  var10 = 762590848
                     - -1195162321
                     + (790101420)
                     + -271987105
                     + 1733194375
                     - -200200750;
               } else {
                  var10 = Math.max(
                        Math.max(1399268358 + (-995772272), -953742027),
                        568480741
                     )
                     ^ 657609206;
               }
               continue;
         }

         while (true) {
            switch (var10) {
               case 2025660277:
               default:
                  return (boolean)var10000;
               case 2025660278:
                  oY.g(13, 2);
                  eT.c(1, -6);
                  var10 = 1374427256;
                  var10 = gU.dP(var10, 439011110);
            }
         }
      }
   }

   private boolean E(BlockPos var1) {
      int var12 = -807145793 + (-2003668506) + 1543270602;
      switch (var12) {
         case -1267543697:
         default:
            Vec3d var2 = this.C();
            Box var3 = new Box(var1);
            double var4 = F(var2.x, var3.minX, var3.maxX);
            double var6 = F(var2.y, var3.minY, var3.maxY);
            double var8 = F(var2.z, var3.minZ, var3.maxZ);
            double var10 = this.j.player.getBlockInteractionRange() - Double.longBitsToDouble(Long.parseUnsignedLong("9jr3umrkq1pgb", 32) ^ -6461003899460812911L);
            if (var4 * var4 + var6 * var6 + var8 * var8 <= var10 * var10) {
               var12 = -1129194294;
               var12 = gU.dA(var12, 204666866);
            } else {
               var12 = -1612371576;
               var12 = gU.dz(var12, 1917706724);
            }

            int var10000;
            switch (var12) {
               case -1138254998:
                  TimerBridge.baseMultiplier();
                  return (boolean)((int)1544757305L ^ true);
               case -1138254997:
                  var10000 = 0;
                  var12 = -527862574 / 4 ^ -1432968498;
                  break;
               case -1138254996:
               default:
                  var10000 = 1;
                  var12 = (-527862574) / 4 ^ -1432968498;
            }

            switch (var12) {
               case 1387593722:
                  fg.r(1);
                  jV.a();
               case 1387593723:
               default:
                  return (boolean)var10000;
            }
         case -1267543696:
            return (boolean)(1);
      }
   }

   private static double F(double var0, double var2, double var4) {
      int var6 = 868075720;
      var6 = gU.eQ(var6, -1921166076);

      while (true) {
         switch (var6) {
            case 1212348470:
               return var2 - var0;
            case 1212348471:
               if (var0 > var4) {
                  var6 = Math.max(-1311638578, 881077712)
                           / 10
                           * (-429431717)
                        - -478737064
                     ^ -109773352;
               } else {
                  var6 = 675397075;
                  var6 = gU.eP(var6, -623187559);
               }
               break;
            case 1212348472:
            default:
               if (var0 < var2) {
                  var6 = 1452405873;
                  var6 = gU.eO(var6, 836482107);
               } else {
                  var6 = (-493391287) + (-1972820602) + 1126850703 - (1743257639);
               }
               break;
            case 1212348473:
               return var0 - var4;
            case 1212348474:
               BuildRepairBridge.isReady();
               jA.e(
                  Float.intBitsToFloat(-1073741824),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2kbif0n2s6023", 32) ^ 3039453684732985411L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a4nt1iqab8q8p", 32) ^ -2127491680843831015L)
               );
               var6 = 1316971337;
               var6 = gU.eN(var6, 529332514);
               break;
            case 1212348475:
               return Double.longBitsToDouble(Long.parseUnsignedLong("9m7k5qslnjs5", 32) ^ 349297452636688261L);
         }
      }
   }

   private boolean G(float var1, float var2, BlockPos var3) {
      int var8 = (1823293947 - (-1936583694)) / 9 + -1376215615;
      switch (var8) {
         case -1435670021:
         default:
            Vec3d var4 = this.C();
            Box var5 = new Box(var3);
            if (var5.expand(Double.longBitsToDouble(Long.parseUnsignedLong("7anq97mf4og25", 32) ^ 5399615007238144069L)).contains(var4)) {
               var8 = Math.max(
                     Math.max((111250236) - (875737855), 518545117), -2096576815
                  )
                  - (1257897609);
            } else {
               var8 = 1606295782;
               var8 = gU.aR(var8, -1979124403);
            }

            switch (var8) {
               case -739352494:
                  jI.e(
                     (boolean)(1),
                     (boolean)(0),
                     (boolean)(0),
                     (boolean)((int)834156238L ^ true),
                     1,
                     -1,
                     Long.parseUnsignedLong("dr8ls4kf1m5p4", 32) ^ -2476209977495447770L,
                     Long.parseUnsignedLong("284ipen3m4ds7", 32) ^ 2599238297337345927L,
                     Double.longBitsToDouble(Long.parseUnsignedLong("dlpfntphsc6ai", 32) ^ -1939371461264926382L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("70speiu69omqt", 32) ^ 8102871383003650909L)
                  );
                  return NameProtectionBridge.isActive();
               case -739352493:
                  Vec3d var6 = H(var1, var2);
                  Vec3d var7 = var4.add(var6.multiply(this.j.player.getBlockInteractionRange()));
                  return var5.raycast(var4, var7).isPresent();
               case -739352492:
               default:
                  return (boolean)((int)1310764157L ^ true);
            }
         case -1435670020:
            kF.q(
               12,
               -1,
               0,
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(1092616192),
               -6,
               10,
               -11094,
               0,
               1000,
               -5483
            );
            return dP.e(127);
      }
   }

   private static Vec3d H(float var0, float var1) {
      float var2 = var0 * Float.intBitsToFloat(1016003125);
      float var3 = var1 * Float.intBitsToFloat(1016003125);
      float var4 = MathHelper.cos(var3);
      return new Vec3d(-MathHelper.sin(var2) * var4, -MathHelper.sin(var3), MathHelper.cos(var2) * var4);
   }

   private Vec2f I(Vec3d var1) {
      Vec3d var2 = this.C();
      double var3 = var1.x - var2.x;
      double var5 = var1.y - var2.y;
      double var7 = var1.z - var2.z;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - Float.intBitsToFloat(1119092736);
      float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
      return new Vec2f(
         MathHelper.wrapDegrees(var11),
         MathHelper.clamp(var12, Float.intBitsToFloat(-1028390912), Float.intBitsToFloat(1119092736))
      );
   }

   private boolean J(BlockPos var1, BlockPos var2, Direction var3, Vec3d var4, FindItemResult var5) {
      int var11 = -1115430769 + (-284501581) + (-1679081257) + -1608480944;
      switch (var11) {
         case -392527255:
         default:
            ItemStack var6 = this.j.player.getInventory().getStack(var5.slot());
            Item var8 = var6.getItem();
            if (var8 instanceof BlockItem) {
               var11 = (-1527923297) + -651514341 + (1933166647);
            } else {
               var11 = 176129901;
               var11 = gU.b(var11, -864497426);
            }

            switch (var11) {
               case -246270993:
                  break;
               case -246270992:
                  return (boolean)((int)472172123L ^ true);
               case -246270991:
               default:
                  BlockItem var7 = (BlockItem)var8;
                  var11 = -904440795 * 715374359 ^ -1164084526;

                  label86:
                  while (true) {
                     switch (var11) {
                        case -1879945090:
                           aX.j(Float.intBitsToFloat(1056964608));
                           jE.a();
                           break label86;
                        case -1879945089:
                           return (boolean)(1);
                        case -1879945088:
                           break label86;
                        case -1879945087:
                        default:
                           if (!this.i.strictPlaceCheck()) {
                              var11 = (1783583270 + (399743063)) * (1857865213)
                                 + -1706312448
                                 + (-1863932682);
                           } else {
                              var11 = Math.max(-1119188696, -1004360094) - (875584994);
                           }
                     }
                  }

                  BlockHitResult var12 = new BlockHitResult(var4, var3, var2, (boolean)((int)-1897582415L ^ true));
                  ItemPlacementContext var9 = new ItemPlacementContext(this.j.player, Hand.MAIN_HAND, var6, var12);
                  if (!var9.canPlace()) {
                     var11 = (-1220486646 + (-123810897) + 353062840 - 825840700)
                           * 1673055353
                        + 672258717;
                  } else {
                     var11 = (-537788817) / (7) ^ 469696008;
                  }

                  while (true) {
                     switch (var11) {
                        case -527087446:
                        default:
                           return (boolean)((int)-824840638L ^ true);
                        case -527087445:
                           if (!var9.getBlockPos().equals(var1)) {
                              var11 = 432773957;
                              var11 = gU.d(var11, 1768980502);
                           } else {
                              var11 = 711679685;
                              var11 = gU.c(var11, -388663288);
                           }
                           break;
                        case -527087444:
                           com.nnpg.aliceclient.access.b.x.l(
                              -6,
                              (boolean)(0),
                              1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("fvkvp19qdrt2t", 32) ^ 4626315065545323613L)
                           );
                           var11 = 610046794;
                           var11 = gU.a(var11, 794297868);
                           break;
                        case -527087443:
                           BlockState var10 = var7.getBlock().getPlacementState(var9);
                           if (var10 == null) {
                              var11 = Math.max(259763730, 1941696555)
                                    * (-893866161)
                                    * 1670414907
                                 + (965122238);
                           } else {
                              var11 = -605334718;
                              var11 = gU.e(var11, 1173776590);
                           }

                           while (true) {
                              switch (var11) {
                                 case 758622371:
                                    if (!var10.canPlaceAt(this.j.world, var1)) {
                                       var11 = -1226006313 / 7 - -933766131;
                                    } else {
                                       var11 = (-1547201621) / (7)
                                          - 139341871
                                          - -1118993048;
                                    }
                                    break;
                                 case 758622372:
                                    return (boolean)((int)-1619660968L ^ true);
                                 case 758622373:
                                 default:
                                    return (boolean)((int)-1400559613L ^ true);
                                 case 758622374:
                                    return this.j.world.canPlace(var10, var1, ShapeContext.ofPlacement(this.j.player));
                                 case 758622375:
                                    throw null;
                              }
                           }
                        case -527087442:
                           return (boolean)(0);
                     }
                  }
            }
         case -392527254:
      }

      throw null;
   }

   private boolean K(BlockPos var1) {
      return this.j.world.getBlockState(var1).isReplaceable();
   }

   private FindItemResult L() {
      int var4 = -908100631;
      var4 = gU.ca(var4, 2092319891);
      switch (var4) {
         case -1298727825:
         default:
            Iterator var1 = this.i.allowedBlocks().iterator();
            var4 = (-942521995 + 1668649029 ^ 740856503)
                  - 681947085
                  + -1642741808
               ^ -488127306;

            while (true) {
               switch (var4) {
                  case -1640458333:
                     return null;
                  case -1640458332:
                     uw.n(
                        Float.intBitsToFloat(0),
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(1073741824),
                        1
                     );
                     gt.i(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1082130432));
                     return null;
                  case -1640458331:
                     Block var2 = (Block)var1.next();
                     FindItemResult var3 = InvUtils.find(
                        var1x -> (boolean)(var1x.getItem() == var2.asItem() ? (int)-1139724122L ^ true : (int)1574253108L ^ true),
                        0,
                        8
                     );
                     if (var3.found()) {
                        var4 = 1506588600;
                        var4 = gU.bZ(var4, -493635844);
                     } else {
                        var4 = -1090712923;
                        var4 = gU.bY(var4, -1807176447);
                     }

                     switch (var4) {
                        case 1587956834:
                           ej.a();
                        case 1587956835:
                           var4 = (-942521995 + 1668649029 ^ 740856503)
                                 - 681947085
                                 + -1642741808
                              ^ -488127306;
                           continue;
                        case 1587956836:
                        default:
                           return var3;
                     }
                  case -1640458330:
                  default:
                     if (var1.hasNext()) {
                        var4 = 45370397;
                        var4 = gU.bX(var4, -1604312758);
                     } else {
                        var4 = 1009750553 / (16)
                           + (803932262)
                           + (-918291201)
                           - 1589208803;
                     }
               }
            }
         case -1298727824:
            return null;
      }
   }

   private boolean M(float var1, float var2) {
      int var3 = Math.max(
            Math.max((-1852477031) * 1950872843, -1174061865), 162421229
         )
         - (2037680793);

      int var10000;
      label25:
      while (true) {
         switch (var3) {
            case -1558330377:
               var10000 = 1;
               var3 = 1530587721;
               var3 = gU.eg(var3, -1158325619);
               break label25;
            case -1558330376:
               if (GrimCombatCoordinator.sameLook(GrimCombatCoordinator.serverYaw(), GrimCombatCoordinator.serverPitch(), var1, var2)) {
                  var3 = -1913134752;
                  var3 = gU.ef(var3, 846906520);
               } else {
                  var3 = -1233042845;
                  var3 = gU.ee(var3, 799446549);
               }
               break;
            case -1558330375:
               sZ.A();
               var3 = Math.max(
                        (-1154899754) - (-1703586594) + 830178472, 506250888
                     )
                     * 682468881
                  - 789378549;
               break;
            case -1558330374:
            default:
               if (GrimCombatCoordinator.serverLookKnown()) {
                  var3 = (Math.max(1189756808, 595472519) ^ -694049254) - -315763302;
               } else {
                  var3 = -1233042845;
                  var3 = gU.ed(var3, 1275381439);
               }
               break;
            case -1558330373:
               var10000 = 0;
               var3 = 1530587721;
               var3 = gU.eh(var3, -578813);
               break label25;
         }
      }

      switch (var3) {
         case -1502675543:
         default:
            return (boolean)var10000;
         case -1502675542:
            GrimCombatCoordinator.claimEmergencyMainhandBridgeInventoryEpoch(Long.parseUnsignedLong("27sjs86jbnete", 32) ^ 2590269357103496102L);
            Render2DContext.current();
            return (boolean)((int)1380285313L ^ true);
      }
   }

   private void N(gR var1) {
      int var2 = 1111234213;
      var2 = gU.cK(var2, -2125089629);

      while (true) {
         switch (var2) {
            case 607135500:
               return;
            case 607135502:
               if (this.u != null) {
                  var2 = 430849576;
                  var2 = gU.cJ(var2, -1574121477);
               } else {
                  var2 = -156008456
                        / 7
                        / 9
                        / 8
                        * (-27022103)
                     ^ 1515415857;
               }
               break;
            case 607135503:
               fV.e(
                  (boolean)((int)1976092911L ^ true),
                  (boolean)((int)110789286L ^ true),
                  (boolean)((int)-1550495759L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e4s6g0i686m2d", 32) ^ 6742117360129497165L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ch89gaej0q5ua", 32) ^ -625665737401493558L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("14g08om5qrrs8", 32) ^ 3292140972152844168L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6e75hj4p9hcpu", 32) ^ -2811176795849051330L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7dqh4gcjaqn6d", 32) ^ 3957015368306613453L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8p818ijfmn59m", 32) ^ 3692996314312447286L),
                  0,
                  0,
                  2
               );
            case 607135501:
               this.s = var1.e();
               this.t = var1.f();
               this.q = (boolean)(1);
               this.r = this.o;
               this.u = new dW(var1.e(), var1.f());
               this.w = var1;
               return;
            case 607135504:
            default:
               if (!this.q) {
                  var2 = -2143149719;
                  var2 = gU.cI(var2, 725672500);
               } else {
                  var2 = 430849576;
                  var2 = gU.cH(var2, -446809865);
               }
         }
      }
   }

   private void O() {
      int var2 = -1778772437;
      var2 = gU.cL(var2, -1952744648);
      ji var1;
      switch (var2) {
         case -28569990:
         default:
            this.u = null;
            this.q = (boolean)(0);
            this.w = null;
            this.z = null;
            var1 = this.v;
            if (var1 != null) {
               var2 = ((-707211674) - 979970026) / (10) ^ 283740283;
            } else {
               var2 = (-788392039) / (11) ^ 513951718;
            }
            break;
         case -28569989:
            rp.y(
               (boolean)((int)738354551L ^ true),
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)554063549L ^ true)
            );
            return;
      }

      while (true) {
         switch (var2) {
            case -451405605:
               return;
            case -451405604:
               return;
            case -451405603:
            default:
               var1.b((boolean)((int)-93351483L ^ true));
               DelegatingInput.spliceOut(this.j.player, var1);
               this.v = null;
               var2 = (-788392039) / 11 ^ 513951718;
         }
      }
   }

   private void P() {
      int var5 = 1837434199;
      var5 = gU.al(var5, -1237226351);

      label91:
      while (true) {
         vd var1;
         kU var6;
         BlockState var7;
         switch (var5) {
            case -344107991:
               throw null;
            case -344107990:
            default:
               if ((var1 = this.m.poll()) != null) {
                  var5 = Math.max(-144580135, 1266044462)
                     + -1042573942
                     + 410695826
                     - (795218762);
               } else {
                  var5 = 937834990;
                  var5 = gU.Y(var5, 1827812222);
               }

               label84:
               switch (var5) {
                  case -161052416:
                  default:
                     var6 = this.k.get(var1.a());
                     if (var6 == null) {
                        var5 = Math.max(
                              (2107310436)
                                 + (900390970)
                                 + (35800251)
                                 + (386395535),
                              -762269117
                           )
                           + (559718825);
                     } else {
                        var5 = 1422387707
                           - -312925089
                           - (1181255664)
                           + (-844023880)
                           + 87416454;
                     }

                     switch (var5) {
                        case -202550294:
                           var7 = var1.b();
                           if (!var7.isAir()) {
                              var5 = 845555417;
                              var5 = gU.aa(var5, -1809367947);
                           } else {
                              var5 = 1294381333;
                              var5 = gU.Z(var5, 1399280937);
                           }
                           break label84;
                        case -202550293:
                           ab.c(Double.longBitsToDouble(Long.parseUnsignedLong("avpfmio4qcr5s", 32) ^ -8064268433469576004L), 1);
                        case -202550292:
                        default:
                           var5 = ((1837434199) - -35470822) / (14) * -1897929401
                              - 1865335796;
                           continue;
                     }
                  case -161052415:
                     int var2 = -1;
                     var5 = 1103518300;
                     var5 = gU.af(var5, -206595676);

                     label78:
                     while (true) {
                        Integer var3;
                        switch (var5) {
                           case 1601121177:
                              O.d(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("b1phb5nhakkcn", 32) ^ -1088134783887060585L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("79iuiueku9rea", 32) ^ 3811684603608231370L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("14c0t6740rjlk", 32) ^ 3296667026882154164L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("838hdpu9j1gsk", 32) ^ 4490702147992732564L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8kgacn8jekuo6", 32) ^ -8484415860588774650L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("76hsq2sqeg5nj", 32) ^ 8306777462170719987L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6b76lukqudk2u", 32) ^ -2707554026808487842L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("er6g2e7pfoudg", 32) ^ -3284810289782163024L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1gouc905opvuq", 32) ^ 1757472889408126938L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2vldf47qtpvde", 32) ^ -8059843397715952210L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("a1lvtskeco76d", 32) ^ -6856732747175813939L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("78dh9d5h1irvv", 32) ^ 5460097130827444223L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("fhhvfkrohgcr5", 32) ^ -5123988450728987803L)
                              );
                              O.d(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("usnc70sm8hh7", 32) ^ 3500119586645493287L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8v68utkgrl3l9", 32) ^ -3477589333438198103L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("29u6dsieecb5s", 32) ^ 7275791579785604284L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6u54qa0v0n6fi", 32) ^ -3394418549701502478L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("d4ndd7uqv93hl", 32) ^ -1320208626602439115L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("daecopklr6g0p", 32) ^ -3082264462989508583L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3a3a30r15vdns", 32) ^ -8431509231057783044L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2gbhbdmf45avb", 32) ^ -7503512179346068501L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("97tec32f0f64p", 32) ^ -3173405956310067047L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("52l2km08fk15d", 32) ^ 5860402130291655853L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9qptsuvupancq", 32) ^ -6730703344784548454L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("e3bfri59hh6dh", 32) ^ -6793121961328731727L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("36lcipdvlrvtl", 32) ^ 911295902325276597L)
                              );
                           case 1601121178:
                           default:
                              if ((var3 = this.n.poll()) != null) {
                                 var5 = -222210080;
                                 var5 = gU.ah(var5, 1682135507);
                              } else {
                                 var5 = 1601076983;
                                 var5 = gU.ag(var5, -643629580);
                              }
                        }

                        while (true) {
                           switch (var5) {
                              case 1468315208:
                                 if (this.i.retryIfNotAck()) {
                                    var5 = 223046784;
                                    var5 = gU.ai(var5, 290261022);
                                 } else {
                                    var5 = Math.max(-1642224981, 1354393053) * (-1349429657)
                                       + -1626436800
                                       - (636358366);
                                 }
                                 break;
                              case 1468315209:
                                 int var4 = var2;
                                 this.k.entrySet().removeIf(var2x -> {
                                    if (var2x.getValue().b() >= 0 && var2x.getValue().b() <= var4) {
                                       this.B(var2x.getKey(), var2x.getValue());
                                       return (boolean)(1);
                                    } else {
                                       return (boolean)(0);
                                    }
                                 });
                                 var5 = -1642224981;
                                 var5 = gU.ak(var5, 209942492);
                                 break;
                              case 1468315211:
                                 gt.t(2);
                              case 1468315210:
                              default:
                                 var2 = Math.max(var2, var3);
                                 var5 = (1103518300 / (7) - (-397083407))
                                       / 3
                                    - -1416211552;
                                 continue label78;
                              case 1468315212:
                                 if (var2 >= 0) {
                                    var5 = -1154397543;
                                    var5 = gU.aj(var5, 976197159);
                                 } else {
                                    var5 = Math.max(-1642224981, 1354393053) * (-1349429657)
                                       + -1626436800
                                       - 636358366;
                                 }
                                 break;
                              case 1468315213:
                                 return;
                           }
                        }
                     }
                  case -161052414:
                     return;
               }
         }

         while (true) {
            switch (var5) {
               case 2050854999:
                  var5 = ((1837434199) - -35470822) / (14) * (-1897929401)
                     - (1865335796);
                  continue label91;
               case 2050855000:
               default:
                  if (!var7.isReplaceable()) {
                     var5 = 1775784182;
                     var5 = gU.ac(var5, 591144509);
                  } else {
                     var5 = 1294381333;
                     var5 = gU.ab(var5, 447540900);
                  }
                  break;
               case 2050855001:
                  this.k.remove(var1.a());
                  var5 = 1269546500;
                  var5 = gU.ad(var5, -1303611088);
                  break;
               case 2050855002:
                  this.B(var1.a(), var6);
                  if (this.i.retryIfNotAck()) {
                     var5 = -1358266436 ^ -1950681676 ^ 1586305620;
                  } else {
                     var5 = Math.max(
                              Math.max(1269546500, -305583730) + (1434930267),
                              2130703139
                           )
                           * (705310151)
                        + -2043909854;
                  }
                  break;
               case 2050855003:
                  ey.d(-1, -7, Float.intBitsToFloat(1120403456));
                  gC.c(1, -1, 3);
                  return;
               case 2050855004:
                  this.k.remove(var1.a());
                  var5 = 1269546500;
                  var5 = gU.ae(var5, 1381479580);
            }
         }
      }
   }

   private void Q() {
      this.k.entrySet().removeIf(var1 -> {
         if (var1.getValue().a() > this.o) {
            return (boolean)(0);
         }

         this.B(var1.getKey(), var1.getValue());
         return (boolean)(1);
      });
      this.l.removeIf(var1 -> (boolean)(var1.c() <= this.o ? (int)1768964893L ^ true : 0));
   }

   public boolean R(BlockPos var1) {
      return this.k.containsKey(var1);
   }

   public static BlockPos S(Vec3d var0) {
      int var5 = (
            (-2098118556) - 1913660818
               ^ 276500870
               ^ 587077675
               ^ -836436878
         )
         - (-1362611392);
      switch (var5) {
         case 1031322574:
            fI.r(
               (boolean)((int)324024070L ^ true),
               (boolean)(0),
               (boolean)(0),
               Long.parseUnsignedLong("9dclnhsufnab4", 32) ^ -7587800596334532242L,
               -1,
               Long.parseUnsignedLong("dfe65n1u52c9q", 32) ^ 2902352563689934533L,
               (boolean)(0),
               Long.parseUnsignedLong("d0c049gibl9s", 32) ^ 468796721370355005L,
               0,
               Long.parseUnsignedLong("788shihmj6a3j", 32) ^ 8368692599257770111L
            );
            eH.L(1);
         case 1031322573:
         default:
            double var1 = Math.floor(var0.getY());
            if (var0.getY() - var1 > Double.longBitsToDouble(Long.parseUnsignedLong("1hd4b1rofaau6", 32) ^ 2836443781831373404L)) {
               var5 = -1121209013;
               var5 = gU.g(var5, 672047947);
            } else {
               var5 = 1945754122;
               var5 = gU.f(var5, -2140585795);
            }

            double var10000;
            switch (var5) {
               case 1219599515:
                  Rotations.rotate(
                     Double.longBitsToDouble(Long.parseUnsignedLong("9nedg8ijjpgve", 32) ^ -2621745599149718546L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("93miahq72ucll", 32) ^ -3325263398728420683L)
                  );
                  return null;
               case 1219599516:
               default:
                  var10000 = var1 + Double.longBitsToDouble(Long.parseUnsignedLong("45dh5vrhl6ii5", 32) ^ 9026944279776545349L);
                  var5 = 521466729 - (-686020000) - (676935025);
                  break;
               case 1219599517:
                  var10000 = var1;
                  var5 = 521466729 - -686020000 - (676935025);
            }

            switch (var5) {
               case 530551703:
                  return null;
               case 530551704:
               default:
                  double var3 = var10000;
                  return BlockPos.ofFloored(var0.getX(), var3, var0.getZ());
            }
      }
   }

   public static List<BlockPos> T(Vec3d var0) {
      int var8 = -2126228918 * 670341263 / 12 * -671603579 / 2
         ^ 949332607;
      switch (var8) {
         case 145425252:
            throw null;
         case 145425253:
         default:
            ArrayList var1 = new ArrayList(4);
            BlockPos var2 = S(var0);
            var1.add(var2);
            int var3 = X(var0.getX() - Math.floor(var0.getX()));
            int var4 = X(var0.getZ() - Math.floor(var0.getZ()));
            int var5 = 0;
            var8 = -311256561;
            var8 = gU.cy(var8, -1007370535);

            label56:
            while (true) {
               switch (var8) {
                  case -892528915:
                     return var1;
                  case -892528914:
                     throw null;
                  case -892528913:
                     int var6 = 0;
                     var8 = -922927800;
                     var8 = gU.cA(var8, -1234570239);

                     label54:
                     while (true) {
                        BlockPos var7;
                        switch (var8) {
                           case -1707777438:
                              var5++;
                              var8 = -311256561;
                              var8 = gU.cG(var8, 468313417);
                              continue label56;
                           case -1707777437:
                              ny.l(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c1rni16ksjtj3", 32) ^ -9151611269453056413L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c6ups8vqjtlq4", 32) ^ -249039074634049724L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("dnv25ms8vo4ko", 32) ^ 2008119136436884120L)
                              );
                              qa.b(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8un3migats7pp", 32) ^ 3507308588208889657L),
                                 2,
                                 (boolean)(1)
                              );
                              return null;
                           case -1707777436:
                              var7 = var2.add(var5 * var3, 0, var6 * var4);
                              if (!var1.contains(var7)) {
                                 var8 = -1135135696;
                                 var8 = gU.cE(var8, -735396232);
                              } else {
                                 var8 = 634581927;
                                 var8 = gU.cD(var8, 1581685030);
                              }
                              break;
                           case -1707777435:
                           default:
                              if (var6 <= Math.abs(var4)) {
                                 var8 = 79652276;
                                 var8 = gU.cC(var8, 920242760);
                              } else {
                                 var8 = 1760777830;
                                 var8 = gU.cB(var8, 1907672603);
                              }
                              continue;
                        }

                        while (true) {
                           switch (var8) {
                              case -1662331284:
                              default:
                                 var1.add(var7);
                                 var8 = 634581927;
                                 var8 = gU.cF(var8, 1165991603);
                                 break;
                              case -1662331282:
                                 kN.h(
                                    2,
                                    2,
                                    1,
                                    -7
                                 );
                                 rS.a();
                              case -1662331283:
                                 var6++;
                                 var8 = (-922927800) / 13 / (5)
                                    + -61336629
                                    - (1632241917);
                                 continue label54;
                           }
                        }
                     }
                  case -892528912:
                  default:
                     if (var5 <= Math.abs(var3)) {
                        var8 = -2092206846;
                        var8 = gU.cz(var8, -2133741211);
                     } else {
                        var8 = -482772863
                           - 1142648362
                           + (-1546190680)
                           - (235142993)
                           - (1780741313);
                     }
               }
            }
      }
   }

   public static List<BlockPos> U(Vec3d var0) {
      return V(var0, BlockPos.ofFloored(var0));
   }

   public static List<BlockPos> V(Vec3d var0, BlockPos var1) {
      int var12 = 1792906556;
      var12 = gU.ck(var12, 886282214);
      switch (var12) {
         case -567016003:
         default:
            ArrayList var2 = new ArrayList(12);
            double var3 = Math.abs(var0.getX()) - Math.floor(Math.abs(var0.getX()));
            double var5 = Math.abs(var0.getZ()) - Math.floor(Math.abs(var0.getZ()));
            int var7 = Y(var3, (boolean)((int)1174985569L ^ true));
            int var8 = Y(var3, (boolean)(1));
            int var9 = Y(var5, (boolean)(0));
            int var10 = Y(var5, (boolean)((int)595990945L ^ true));
            int var11 = 1;
            var12 = ((417316240) + (-883314410) ^ 1882197887) - -611908673;

            while (true) {
               switch (var12) {
                  case -1199415789:
                     if (var11 < var9 + 1) {
                        var12 = -1514756766;
                        var12 = gU.ch(var12, 271335595);
                     } else {
                        var12 = Math.max((-576325809) - 1764720445, 611011502)
                              * (-1607560991)
                              * (1403719461)
                           + (-1724526907);
                     }
                     break;
                  case -1199415788:
                     var11 = 1;
                     var12 = 2141032476;
                     var12 = gU.cg(var12, 1213822994);
                     break;
                  case -1199415787:
                     return var2;
                  case -1199415786:
                     var2.add(
                        Z(
                           var1,
                           var11,
                           Double.longBitsToDouble(Long.parseUnsignedLong("dqmqq1m0madqt", 32) ^ -2496302554394839203L),
                           1 + var9
                        )
                     );
                     var2.add(
                        Z(
                           var1,
                           var11,
                           Double.longBitsToDouble(Long.parseUnsignedLong("3smoe3odn22i3", 32) ^ 4493200575704402499L),
                           -(1 + var10)
                        )
                     );
                     var11++;
                     var12 = 417316240;
                     var12 = gU.cc(var12, -962991246);
                     break;
                  case -1199415785:
                     var2.add(
                        Z(
                           var1,
                           1 + var7,
                           Double.longBitsToDouble(Long.parseUnsignedLong("afc3kp4ru4esg", 32) ^ -6363457865899689072L),
                           -var11
                        )
                     );
                     var2.add(
                        Z(
                           var1,
                           -((1) + var8),
                           Double.longBitsToDouble(Long.parseUnsignedLong("51q86e9ildjie", 32) ^ 5830198281004043854L),
                           -var11
                        )
                     );
                     var11++;
                     var12 = (-426034316) * (-1740171129) ^ 1041851440;
                     break;
                  case -1199415784:
                     var2.add(
                        Z(var1, 1 + var7, Double.longBitsToDouble(Long.parseUnsignedLong("4k1qvl92h883e", 32) ^ 5334337468551667822L), var11)
                     );
                     var2.add(
                        Z(
                           var1,
                           -(1 + var8),
                           Double.longBitsToDouble(Long.parseUnsignedLong("al63e8ga7trq3", 32) ^ -6154047652121088189L),
                           var11
                        )
                     );
                     var11++;
                     var12 = -1079061040 / 7
                        ^ -785719259
                        ^ -1620612271;
                     break;
                  case -1199415783:
                     iC.k(-1, 8, 0);
                     fH.j(
                        0,
                        2,
                        1,
                        0,
                        11,
                        -1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("v4s5m3uev9ut", 32) ^ -5736594505135577123L)
                     );
                  case -1199415780:
                     if (var11 <= var10) {
                        var12 = Math.max(
                              Math.max(1071193530, 2085820138) + (-618175090),
                              1751867246
                           )
                           - -414240732
                           + (929443533);
                     } else {
                        var12 = -1294911472;
                        var12 = gU.cj(var12, -1149114516);
                     }
                     break;
                  case -1199415782:
                  default:
                     if (var11 < var7 + 1) {
                        var12 = (
                                 -134301471 * (-470456689)
                                    + (267272201)
                              )
                              * 1635584279
                           + (-1706887026);
                     } else {
                        var12 = -1522113810;
                        var12 = gU.cb(var12, -1839720992);
                     }
                     break;
                  case -1199415781:
                     var11 = 0;
                     var12 = -2070452264 * (1495521979)
                        + -672060090
                        - -723280227
                        + -1578761044;
                     break;
                  case -1199415779:
                     if (var11 <= var8) {
                        var12 = -1300963051;
                        var12 = gU.ce(var12, 1341760123);
                     } else {
                        var12 = 1331078186;
                        var12 = gU.cd(var12, 1991692511);
                     }
                     break;
                  case -1199415778:
                     var2.add(
                        Z(var1, -var11, Double.longBitsToDouble(Long.parseUnsignedLong("8ae4eqds49cdi", 32) ^ -8847164429062327886L), 1 + var9)
                     );
                     var2.add(Z(var1, -var11, Double.longBitsToDouble(Long.parseUnsignedLong("4kvjtgt7gndlj", 32) ^ 5367865825972434611L), -(1 + var10)));
                     var11++;
                     var12 = -2070452264;
                     var12 = gU.cf(var12, -1140412071);
                     break;
                  case -1199415777:
                     var11 = 0;
                     var12 = -426034316;
                     var12 = gU.ci(var12, -1377375209);
               }
            }
         case -567016002:
            throw null;
      }
   }

   public static void W(List<BlockPos> var0, Vec3d var1) {
      var0.sort(
         Comparator.comparingInt(Vec3i::getY)
            .thenComparing(Comparator.<BlockPos>comparingDouble(var1x -> var1.squaredDistanceTo(var1x.toCenterPos())).reversed())
      );
   }

   public static int X(double var0) {
      int var2 = (-1605046436 - (724919504) - 330775308) / (12)
         - -888253887;

      while (true) {
         int var10000;
         switch (var2) {
            case 1024439389:
               var10000 = 0;
               var2 = -1308276993 / (7) * -1440768143 - -72375991;
               break;
            case 1024439390:
               var10000 = -1;
               var2 = -1308276993 / (7) * (-1440768143) - -72375991;
               break;
            case 1024439391:
            default:
               if (var0 >= Double.longBitsToDouble(Long.parseUnsignedLong("1nvttkttgm0jh", 32) ^ 2601351882252051479L)) {
                  var2 = -2132451737;
                  var2 = gU.aI(var2, -1657563520);
               } else {
                  var2 = -1110697138;
                  var2 = gU.aH(var2, 215493091);
               }
               continue;
            case 1024439392:
               var10000 = 1;
               var2 = -1308276993;
               var2 = gU.aJ(var2, -546676985);
               break;
            case 1024439393:
               if (var0 <= 0.3) {
                  var2 = 430445217;
                  var2 = gU.aL(var2, 1190715680);
               } else {
                  var2 = -1657377735;
                  var2 = gU.aK(var2, -393263288);
               }
               continue;
            case 1024439394:
               throw null;
         }

         switch (var2) {
            case 145598078:
            default:
               return var10000;
            case 145598079:
               throw null;
         }
      }
   }

   public static int Y(double var0, boolean var2) {
      int var3 = Math.max(1097332500, -1420302296) + -853590547 + (80522435);

      int var10000;
      label35:
      while (true) {
         switch (var3) {
            case 324264385:
               var10000 = 1;
               var3 = 1868781451;
               var3 = gU.aq(var3, -903749216);
               break label35;
            case 324264386:
               af.a();
               AutoTotemContract.needsOffhandRefill();
            case 324264388:
            default:
               if (var2) {
                  var3 = -539957779;
                  var3 = gU.am(var3, -1201779124);
               } else {
                  var3 = Math.max(5969320, 1640108614) - (370381195) + -945463030;
               }
               break;
            case 324264387:
               var10000 = 0;
               var3 = 1868781451;
               var3 = gU.ar(var3, -871284567);
               break label35;
            case 324264389:
               if (var0 >= Double.longBitsToDouble(Long.parseUnsignedLong("8shbmq15h54q", 32) ^ 4293141904368792316L)) {
                  var3 = 1198019524;
                  var3 = gU.ap(var3, -1750363939);
               } else {
                  var3 = 1417012221 - -706571191 - 1799319025;
               }
               break;
            case 324264390:
               var10000 = 1;
               var3 = -1301244307;
               var3 = gU.an(var3, 1028674082);
               break label35;
            case 324264391:
               if (var0 <= Double.longBitsToDouble(Long.parseUnsignedLong("1n27ici9j9eka", 32) ^ 2619900190337239481L)) {
                  var3 = 1874318818 * (1347722495) + (-155705944);
               } else {
                  var3 = Math.max(Math.max(-1844061687, 594085990), 13975927)
                     - 269821598;
               }
               break;
            case 324264392:
               var10000 = 0;
               var3 = -1301244307;
               var3 = gU.ao(var3, -869676431);
               break label35;
         }
      }

      switch (var3) {
         case 1004899994:
            ey.a();
            iz.q(
               (boolean)(1),
               0,
               8,
               (boolean)((int)127777195L ^ true),
               (boolean)((int)579737848L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("fguaat1f4i62f", 32) ^ -5154005936674105265L),
               (boolean)((int)1682402994L ^ true)
            );
         case 1004899996:
         default:
            return var10000;
         case 1004899995:
            return var10000;
      }
   }

   public static BlockPos Z(BlockPos var0, double var1, double var3, double var5) {
      int var7 = (573863177 ^ 1816070617 ^ -1814650594) + -1555805103;

      while (true) {
         switch (var7) {
            case -2128467430:
               if (var0.getZ() < 0) {
                  var7 = ((-2089915077) / (6) + (1463474764))
                        * (2694269)
                     - (-235705124);
               } else {
                  var7 = 1676286569;
                  var7 = gU.cx(var7, -1289008570);
               }
               break;
            case -2128467429:
               throw null;
            case -2128467428:
               var3 = -var3;
               var7 = -531961521;
               var7 = gU.cw(var7, -1990048265);
               break;
            case -2128467427:
               return var0.add(BlockPos.ofFloored(var1, var3, var5));
            case -2128467426:
               var1 = -var1;
               var7 = -232767568;
               var7 = gU.ct(var7, -1889673655);
               break;
            case -2128467425:
            default:
               if (var0.getX() < 0) {
                  var7 = 28715098;
                  var7 = gU.cs(var7, -649055318);
               } else {
                  var7 = (-232767568) + (751050079) + (1642971407) - -5245954;
               }
               break;
            case -2128467424:
               if (var0.getY() < 0) {
                  var7 = -1187481754;
                  var7 = gU.cv(var7, -365256992);
               } else {
                  var7 = -531961521;
                  var7 = gU.cu(var7, 2071207103);
               }
               break;
            case -2128467423:
               var5 = -var5;
               var7 = (1676286569 ^ -2029907486 ^ -1296210038) + (718061084);
         }
      }
   }

   public static Vec2f aa(PlayerInput var0) {
      int var3 = Math.max(-437770026, -1329083524) - (-1179231097);

      while (true) {
         float var10000;
         switch (var3) {
            case 741461069:
               ly.a();
               jV.f(7, -5, (boolean)(1));
               return null;
            case 741461070:
               var10000 = Float.intBitsToFloat(1065353216);
               var3 = ((374756540) / (12) / (16) ^ 1425589851)
                     * (762902239)
                  - -847930729;
               break;
            case 741461071:
            default:
               if (var0.left()) {
                  var3 = -1074509701;
                  var3 = gU.aA(var3, -1789865713);
               } else {
                  var3 = 1288270325;
                  var3 = gU.az(var3, -670640618);
               }
               continue;
            case 741461072:
               var10000 = Float.intBitsToFloat(0);
               var3 = 374756540;
               var3 = gU.aB(var3, 1587723379);
         }

         while (true) {
            float var10001;
            switch (var3) {
               case 1960251101:
                  throw null;
               case 1960251102:
               default:
                  if (var0.right()) {
                     var3 = Math.max(
                           1633010500 * -594109467 * (1854210543), 1240290027
                        )
                        - (-225098740);
                  } else {
                     var3 = 592598090;
                     var3 = gU.aC(var3, -191290225);
                  }
                  continue;
               case 1960251103:
                  var10001 = Float.intBitsToFloat(0);
                  var3 = Math.max(
                        Math.max((-2018808293) / 9, 1957335828), -1410995198
                     )
                     ^ -348509557;
                  break;
               case 1960251104:
                  var10001 = Float.intBitsToFloat(1065353216);
                  var3 = Math.max(
                        Math.max((-2018808293) / (9), 1957335828),
                        -1410995198
                     )
                     ^ -348509557;
            }

            label63: {
               float var1;
               switch (var3) {
                  case -1617905250:
                     break label63;
                  case -1617905249:
                  default:
                     var1 = var10000 - var10001;
                     if (var0.forward()) {
                        var3 = (-2048966403)
                           - (1788350866)
                           - 249720734
                           - 1897728327;
                     } else {
                        var3 = -1798412536;
                        var3 = gU.aD(var3, 926369402);
                     }

                     switch (var3) {
                        case -1689799035:
                           eK.a();
                        case -1689799036:
                           var10000 = Float.intBitsToFloat(0);
                           var3 = (1434798769) / (7) / 8
                              + (2020119834);
                           break;
                        case -1689799034:
                        default:
                           var10000 = Float.intBitsToFloat(1065353216);
                           var3 = 1434798769;
                           var3 = gU.aE(var3, -1639955822);
                     }
               }

               label62:
               while (true) {
                  switch (var3) {
                     case 2045741239:
                        var10001 = Float.intBitsToFloat(1065353216);
                        var3 = -720750516
                           - -1152841762
                           - (2146412294)
                           + (-1576928907);
                        break;
                     case 2045741240:
                     default:
                        if (var0.backward()) {
                           var3 = -690208646;
                           var3 = gU.aG(var3, 412250606);
                        } else {
                           var3 = -992229488;
                           var3 = gU.aF(var3, -556953961);
                        }
                        continue;
                     case 2045741241:
                        ua.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("evle6gggjbnia", 32) ^ -3443628069259714998L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("54ngsh6ssnhc0", 32) ^ 7903285773935035776L)
                        );
                        gn.l(127);
                        return null;
                     case 2045741242:
                        var10001 = Float.intBitsToFloat(0);
                        var3 = -720750516
                           - (-1152841762)
                           - 2146412294
                           + -1576928907;
                  }

                  switch (var3) {
                     case 1003717341:
                     default:
                        float var2 = var10000 - var10001;
                        return new Vec2f(var1, var2).normalize();
                     case 1003717342:
                        break label62;
                  }
               }
            }

            jI.o(
               -2,
               -2,
               3,
               0,
               2,
               1
            );
            jI.l((boolean)((int)-2116975386L ^ true), (boolean)((int)919557491L ^ true), -6);
            return null;
         }
      }
   }

   public static float ab(float var0, float var1) {
      return var1 + MathHelper.wrapDegrees(var0 - var1);
   }

   private boolean ac(BlockPos var1) {
      int var5 = -1086895492;
      var5 = gU.bu(var5, -846402250);

      while (true) {
         switch (var5) {
            case 1057299114:
               qY.R();
               GameLeftEvent.get();
               var5 = -529410286;
               var5 = gU.bo(var5, 1975324491);
               break;
            case 1057299115:
               return (boolean)((int)2136435562L ^ true);
            case 1057299116:
            default:
               if (this.j.player != null) {
                  var5 = Math.max(-1050773959, -657490855) + 1359987033 + -1962389590
                     ^ -1948084238;
               } else {
                  var5 = Math.max(-1888546826, 237970964)
                     + 1824842753
                     + -1005514602;
               }
               break;
            case 1057299117:
               Box var2 = this.B;
               Box var3 = this.j.player.getBoundingBox();
               Box var4 = new Box(
                     Math.min(var2.minX, var3.minX),
                     Math.min(var2.minY, var3.minY),
                     Math.min(var2.minZ, var3.minZ),
                     Math.max(var2.maxX, var3.maxX),
                     Math.max(var2.maxY, var3.maxY),
                     Math.max(var2.maxZ, var3.maxZ)
                  )
                  .expand(Double.longBitsToDouble(Long.parseUnsignedLong("8i56u46ep3m1e", 32) ^ -5285855826667251666L));
               if (!new Box(var1).intersects(var4)) {
                  var5 = (
                        1063371699 / 5 * 438522003 * -579361653
                           ^ -1271823688
                     )
                     + (984524604);
               } else {
                  var5 = -84915904;
                  var5 = gU.br(var5, 659274450);
               }

               int var10000;
               switch (var5) {
                  case -194691737:
                  default:
                     var10000 = 1;
                     var5 = 1509240076;
                     var5 = gU.bs(var5, -1313545678);
                     break;
                  case -194691736:
                     var10000 = 0;
                     var5 = 1509240076;
                     var5 = gU.bt(var5, -1630695847);
                     break;
                  case -194691735:
                     throw null;
               }

               switch (var5) {
                  case 432904618:
                     ed.j(
                        -1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("ddef5fe9fsgq3", 32) ^ -1636524670662589629L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8gh7bfj23gno1", 32) ^ -4009070647166083327L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dbn9iel2nj5rd", 32) ^ -7647901112947075219L),
                        (boolean)(0),
                        (boolean)((int)-193026813L ^ true)
                     );
                     vS.t(
                        (boolean)(0),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5rmfj3loi1ll8", 32) ^ 2161150703985284776L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("c65fgju3kb8sg", 32) ^ 8999863998329758608L)
                     );
                     return (boolean)(0);
                  case 432904619:
                  default:
                     return (boolean)var10000;
               }
            case 1057299118:
               if (this.B == null) {
                  var5 = -1888546826;
                  var5 = gU.bq(var5, -512206791);
               } else {
                  var5 = -2112815975;
                  var5 = gU.bp(var5, -1555444141);
               }
         }
      }
   }

   static {
Direction[] var10000 = new Direction[6];
      var10000[0] = Direction.DOWN;
      var10000[1] = Direction.UP;
      var10000[2] = Direction.WEST;
      var10000[3] = Direction.EAST;
      var10000[4] = Direction.SOUTH;
      var10000[5] = Direction.NORTH;
      a = var10000;
   }

}
