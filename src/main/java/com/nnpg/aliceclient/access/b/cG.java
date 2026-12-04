package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NameProtectionBridge;
import java.time.Instant;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;

public final class cG {
   private static final MinecraftClient a = MinecraftClient.getInstance();
   private static final ThreadLocal<wj> b = new ThreadLocal<>();
   private static final wj c = new wj(null, null, "none");
   private static final Semaphore d = new Semaphore(4);
   private static final ScheduledThreadPoolExecutor e = a();
   private final String f;
   private final AtomicInteger g = new AtomicInteger();
   private volatile gg h;
   private volatile String i;
public cG(String var1) {
      this.i = "off";
      if (!var1.equals("SelfTrap") && !var1.equals("Surround")) {
         throw new IllegalArgumentException(var1);
      }

      this.f = var1;
   }

   private static ScheduledThreadPoolExecutor a() {
      ScheduledThreadPoolExecutor var0 = new ScheduledThreadPoolExecutor(1, var0x -> {
         Thread var1 = new Thread(var0x, "alice-placement-diagnostics");
         var1.setDaemon((boolean)(1));
         return var1;
      });
      var0.setRemoveOnCancelPolicy((boolean)((int)179172510L ^ true));
      return var0;
   }

   public void b(boolean var1, String var2) {
      int var5 = 167619159;
      var5 = iN.i(var5, 161525558);

      while (true) {
         switch (var5) {
            case -372730918:
               if (!d.tryAcquire()) {
                  var5 = (1270351232) + -1039478475 + (-760141816) + (156538142);
               } else {
                  var5 = ((495794873) / 4 ^ -1934752935) - 1862908233
                     ^ -183826609;
               }
               break;
            case -372730917:
               this.i = "writer-busy";
               return;
            case -372730916:
               this.i = "no-world";
               return;
            case -372730915:
               if (a.world != null) {
                  var5 = (1979851392 * (-916765715) + (-189269209)) / 5
                     ^ 235985764;
               } else {
                  var5 = (
                        Math.max((-364284389) - (1726176532), 1688842215)
                           ^ -1607448169
                     )
                     + 623816044;
               }
               break;
            case -372730914:
               if (a.player != null) {
                  var5 = 1776921743 * -1370177519 ^ -910857437 ^ 983977345;
               } else {
                  var5 = (
                        Math.max(-364284389 - (1726176532), 1688842215)
                           ^ -1607448169
                     )
                     + 623816044;
               }
               break;
            case -372730913:
               if (a.getNetworkHandler() == null) {
                  var5 = (
                        Math.max((-364284389) - 1726176532, 1688842215)
                           ^ -1607448169
                     )
                     + 623816044;
               } else {
                  var5 = (-712566269) * (-719880793) - (777116443);
               }
               break;
            case -372730912:
               jA.c(0);
               tm.i(0, -1, 0, -1);
               var5 = -421876957;
               var5 = iN.a(var5, -1153896853);
               break;
            case -372730911:
               gg var3 = null;
               var5 = -652252837;
               var5 = iN.c(var5, -180671418);
               switch (var5) {
                  case 1104279104:
                     bR.q(1, Double.longBitsToDouble(Long.parseUnsignedLong("14qm8u34ain1g", 32) ^ -5937212222250329040L));
                     kF.o(-1, 10);
                     return;
                  case 1104279105:
                  default:
                     label75: {
                        try {
                           var3 = new gg(this, this.g.getAndIncrement());
                           this.h = var3;
                           this.i = "recording";
                           var3.k("BEGIN", "module=" + this.f + " schema=1 utc=" + Instant.now() + " nativeProtocol=" + SharedConstants.getProtocolVersion() + " targetProtocol=" + n() + " " + var2);
                           var3.k("SEMANTICS", "send-early/send-late=event observations; Orbit may stop before send-late on cancel; send-state=retained event sampled later, not a socket result; sent=connection send tail, NOT socket write or server acceptance; inbound=before world apply; sequence response is NOT placement success; unattributed packets may be vanilla or another module; coordinates are sensitive; max=15s/6000 events/786432 chars plus 32768 critical chars; three rotating files per module");
                           var3.a();
                        } catch (RuntimeException | LinkageError var6) {
                           var5 = -2003229494;
                           var5 = iN.h(var5, 1605357547);
                           switch (var5) {
                              case -1329245377:
                                 throw null;
                              case -1329245376:
                              default:
                                 RuntimeException var4 = var6;
                                 if (var3 != null) {
                                    var5 = -1578531906;
                                    var5 = iN.f(var5, 726340418);
                                 } else {
                                    var5 = 537619837;
                                    var5 = iN.e(var5, 1584963017);
                                 }

                                 while (true) {
                                    switch (var5) {
                                       case -1212613820:
                                       default:
                                          var3.n("start-error:" + var4.getClass().getSimpleName());
                                          var5 = Math.max(1231305103, 471639711) - (-1565653512)
                                             ^ 21593260
                                             ^ 273134716;
                                          break;
                                       case -1212613819:
                                          d.release();
                                          var5 = 1231305103;
                                          var5 = iN.g(var5, 459738045);
                                          break;
                                       case -1212613818:
                                          bY.j(Double.longBitsToDouble(Long.parseUnsignedLong("3p2vubkvms4oe", 32) ^ 8994531082261893902L));
                                          dP.c(32);
                                          return;
                                       case -1212613817:
                                          this.i = "start-error";
                                          var5 = Math.max(2096793655, -1481480901) / (14)
                                             + -883181892;
                                          break label75;
                                    }
                                 }
                           }
                        }

                        var5 = 1492023415
                           - (-856158893)
                           - (-568259070)
                           + (645115003);
                     }

                     while (true) {
                        switch (var5) {
                           case -733410917:
                              return;
                           case -733410916:
                              jn.C(
                                 -1,
                                 0,
                                 -6,
                                 2,
                                 0
                              );
                              ed.k(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("dm808o1g38566", 32) ^ -7276681475583109946L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7m65cl803q9qp", 32) ^ -4253460001903007911L)
                              );
                              return;
                           case -733410915:
                           default:
                              var5 = 2096793655;
                              var5 = iN.d(var5, 836595241);
                        }
                     }
               }
            case -372730910:
            default:
               this.d("reactivate");
               if (!var1) {
                  var5 = -1022667465;
                  var5 = iN.b(var5, 593288616);
               } else {
                  var5 = Math.max(1783097653, -1569367686) + (2139138729);
               }
               break;
            case -372730909:
               this.i = "off";
               return;
         }
      }
   }

   public String c() {
      return this.i;
   }

   public void d(String var1) {
      int var3 = 1968463346;
      var3 = iN.l(var3, 1361724702);

      while (true) {
         switch (var3) {
            case 341738368:
               oC.values();
               var3 = -380531546;
               var3 = iN.j(var3, -446087925);
               break;
            case 341738369:
            default:
               gg var2 = this.h;
               if (var2 != null) {
                  var3 = 812540673;
                  var3 = iN.k(var3, -1650296620);
               } else {
                  var3 = Math.max(
                        724259889 / (16) + (-1950711469) - -1628811082,
                        1783672455
                     )
                     - (-1658481947);
               }

               while (true) {
                  switch (var3) {
                     case -852812895:
                        return;
                     case -852812894:
                        return;
                     case -852812893:
                     default:
                        var2.n(var1);
                        var3 = Math.max(
                              724259889 / (16)
                                 + (-1950711469)
                                 - (-1628811082),
                              1783672455
                           )
                           - -1658481947;
                  }
               }
         }
      }
   }

   public void e() {
      int var2 = 1396314607;
      var2 = iN.n(var2, 928149719);
      gg var1;

      var2 = switch (var2) {
         case 1311455447 -> throw null;
         default -> {
            var1 = this.h;
            if (var1 != null) {
               var2 = -1848845104;
               yield iN.m(var2, -1355329624);
            } else {
               yield Math.max(1148823937, 229312662) ^ 1976345088;
            }
         }
      };

      while (true) {
         switch (var2) {
            case 833948543:
            default:
               var1.k("DEACTIVATE", "tail-observation=2s");
               var1.m();
               var2 = Math.max(1148823937, 229312662) ^ 1976345088;
               break;
            case 833948544:
               eM.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ibt5toqdifsb", 32) ^ -4116389091885891701L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3iirisled2fuu", 32) ^ -8742767922179391522L)
               );
               return;
            case 833948545:
               return;
         }
      }
   }

   public wj f(String var1) {
      int var4 = (28939457 * (863230545) - 394390992 ^ 1769026382)
            / 5
         - -1083452187;
      gg var2;
      switch (var4) {
         case 801231953:
            jT.j(100, 1000, 7, -8);
            ar.e(
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1065353216),
               (boolean)((int)-1185057539L ^ true),
               Float.intBitsToFloat(-1090519040),
               Float.intBitsToFloat(1065353216),
               (boolean)(0)
            );
         case 801231954:
         default:
            var2 = this.h;
            if (var2 != null) {
               var4 = 1616365949;
               var4 = iN.p(var4, 15017470);
            } else {
               var4 = -667874390;
               var4 = iN.o(var4, 398096891);
            }
      }

      while (true) {
         switch (var4) {
            case -864277149:
            default:
               if (var2.j) {
                  var4 = Math.max((-667874390) + (-1381914573), 1227829820)
                        * 1732660635
                     - -981194356
                     - -803791005;
               } else {
                  var4 = Math.max(-1634772945, -1696476902) ^ 1391686987;
               }
               break;
            case -864277148:
               wj var3 = new wj(var2, b.get(), var1);
               b.set(var3);
               if (!var1.equals("packet-receive")) {
                  var4 = 309843375;
                  var4 = iN.r(var4, 1592507581);
               } else {
                  var4 = -359339983;
                  var4 = iN.q(var4, 72270287);
               }

               while (true) {
                  switch (var4) {
                     case -2035955879:
                        return null;
                     case -2035955878:
                     default:
                        var2.k("SCOPE_ENTER", var1);
                        var4 = (-359339983 - -99489123 ^ 368617909) + -1590987974;
                        break;
                     case -2035955877:
                        return var3;
                  }
               }
            case -864277147:
               return c;
            case -864277146:
               rD.a();
               dq.k(-1, 1);
               return null;
         }
      }
   }

   public static boolean g() {
      int var1 = -1968869379;
      var1 = iN.J(var1, -130981229);
      wj var0;

      var1 = switch (var1) {
         case -1126943543 -> throw null;
         default -> {
            var0 = b.get();
            if (var0 != null) {
               var1 = 1295655022;
               yield iN.I(var1, 630786995);
            } else {
               yield -943343827 * 79051909
                  - (1896143300)
                  - (-1183269365);
            }
         }
      };

      int var10000;
      label28:
      while (true) {
         switch (var1) {
            case -467198319:
            default:
               if (!var0.a.j) {
                  var1 = (
                        Math.max(
                              1169702478 + (79976356) ^ -2126451805, 332892113
                           )
                           ^ 1923691807
                     )
                     + (-2102891579);
               } else {
                  var1 = -943343827 * 79051909
                     - 1896143300
                     - -1183269365;
               }
               break;
            case -467198318:
               var10000 = 0;
               var1 = 1914331823 + 123185949 ^ 1975636983 ^ -1370702632;
               break label28;
            case -467198317:
               var10000 = 1;
               var1 = (1914331823) + 123185949 ^ 1975636983 ^ -1370702632;
               break label28;
            case -467198316:
               pk.p(2, 8, 1000);
               var1 = -539619876;
               var1 = iN.H(var1, 890767532);
         }
      }

      switch (var1) {
         case -1560321310:
            kN.k(2, 2, 0, 2);
            wg.a();
            return NameProtectionBridge.isActive();
         case -1560321309:
         default:
            return (boolean)var10000;
      }
   }

   public static void h(String var0, String var1) {
      int var3 = 2105927915;
      var3 = iN.V(var3, 47294826);
      wj var2;
      switch (var3) {
         case -1861564996:
         default:
            var2 = b.get();
            if (var2 != null) {
               var3 = 337255968;
               var3 = iN.T(var3, 1172998607);
            } else {
               var3 = 1153576546 * 434372631 / (11) - (-285060986)
                  ^ 2102042031;
            }
            break;
         case -1861564995:
            return;
      }

      while (true) {
         switch (var3) {
            case 1864298531:
               return;
            case 1864298532:
               nu.l(
                  31,
                  10,
                  16,
                  2,
                  Float.intBitsToFloat(0)
               );
               var3 = 1974021298;
               var3 = iN.S(var3, 1391445553);
               break;
            case 1864298533:
            default:
               var2.a.k(var0, var1);
               var3 = 1153576546;
               var3 = iN.U(var3, 2131204930);
         }
      }
   }

   public static void i(String var0, BlockPos var1, String var2) {
      int var4 = (1365996797) / 8 + (-1567116240);
      wj var3;

      var4 = switch (var4) {
         case -1396366642 -> throw null;
         default -> {
            var3 = b.get();
            if (var3 != null) {
               var4 = -1178328576;
               yield iN.P(var4, -636825296);
            } else {
               yield (
                     -188235094 * -1734934987 - 2128348976
                        ^ 535315251
                        ^ -1247075642
                  )
                  + 1419977003;
            }
         }
      };

      while (true) {
         switch (var4) {
            case 538948896:
               kk.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3p0o1tm1mu0ls", 32) ^ -8979331112422669636L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cu3kgv54498cu", 32) ^ -8117860402978315874L),
                  12780,
                  2,
                  -5,
                  0
               );
               var4 = 1779832510;
               var4 = iN.O(var4, 1216282561);
               break;
            case 538948897:
            default:
               if (var3.a.j) {
                  var4 = (
                        -188235094 * (-1734934987) - 2128348976
                           ^ 535315251
                           ^ -1247075642
                     )
                     + (1419977003);
               } else {
                  var4 = -920273191
                     + (-1362550132)
                     - (-372489627)
                     + (-1064625442)
                     + (-781059259);
               }
               break;
            case 538948898:
               return;
            case 538948899:
               if (var1 != null) {
                  var4 = (-1903767817 - -1638044500) * -338880007 - (298399951);
               } else {
                  var4 = -1323997873;
                  var4 = iN.Q(var4, 208814125);
               }
               break;
            case 538948900:
               var3.a.d(var1);
               var4 = -1323997873;
               var4 = iN.R(var4, 184442230);
               break;
            case 538948901:
               var3.a.k(var0, "target=" + var1 + " " + var2);
               return;
         }
      }
   }

   public static boolean j(BlockPos var0, String var1, boolean var2) {
      int var3 = 545392550;
      var3 = iN.N(var3, -304447491);

      while (true) {
         switch (var3) {
            case -1071916201:
               i("DECISION", var0, "reason=" + var1 + " result=" + var2);
               var3 = Math.max(-1779302196 + 771146341, 1430338822)
                  - (-2061788387)
                  - (269076113);
               break;
            case -1071916200:
               return var2;
            case -1071916199:
            default:
               if (g()) {
                  var3 = 607496866;
                  var3 = iN.M(var3, 20420459);
               } else {
                  var3 = Math.max(-1779302196 + 771146341, 1430338822)
                     - -2061788387
                     - 269076113;
               }
               break;
            case -1071916198:
               throw null;
         }
      }
   }

   public static void k(String var0, String var1, int var2) {
      int var4 = -1862066625;
      var4 = iN.G(var4, -1041404514);

      while (true) {
         switch (var4) {
            case 496008263:
               return;
            case 496008264:
               return;
            case 496008265:
               try {
                  l(var0, var1, var2);
               } catch (RuntimeException | LinkageError var5) {
                  var4 = ((-1253153041) * -651738517 ^ 975430695)
                     + (-168354714);
                  switch (var4) {
                     case 1871406120:
                     default:
                        break;
                     case 1871406121:
                        gQ.m();
                        ly.u(Double.longBitsToDouble(Long.parseUnsignedLong("d3njqi1e262af", 32) ^ -7935770732940555953L));
                  }

                  h("OBSERVER_ERROR", "inventory:" + var5.getClass().getSimpleName());
                  var4 = -715282477;
                  var4 = iN.F(var4, 1269455647);
                  break;
               }

               var4 = -257053686;
               var4 = iN.E(var4, -750886578);
               break;
            case 496008266:
            default:
               if (!g()) {
                  var4 = -1332554240 ^ 1300584269 ^ -527958779;
               } else {
                  var4 = Math.max(Math.max(-622811783, -1646709032), 1445694624)
                        * (699898335)
                        * (-1644901725)
                     + 1581892137;
               }
               break;
            case 496008267:
               return;
            case 496008268:
               var4 = Math.max(-715282477 + -139616764, -1344173981) + 1350907508;
         }
      }
   }

   private static void l(String var0, String var1, int var2) {
      int var8 = 2099762068;
      var8 = iN.D(var8, -1534690839);

      while (true) {
         switch (var8) {
            case 1689856717:
               StringBuilder var3 = new StringBuilder(
                  "reason=" + var0 + " mode=" + var1 + " chosen=" + var2 + " selected=" + a.player.getInventory().getSelectedSlot() + " nightServerSlot=" + af.a()
               );
               int var4 = 0;
               var8 = -1505885709;
               var8 = iN.y(var8, -856323610);

               label43:
               while (true) {
                  Item var7;
                  switch (var8) {
                     case -757981634:
                        h("INVENTORY", var3.toString());
                        return;
                     case -757981633:
                        ItemStack var5 = a.player.getInventory().getStack(var4);
                        var3.append(" [")
                           .append(var4)
                           .append((char)(58))
                           .append(Registries.ITEM.getId(var5.getItem()))
                           .append(" count=")
                           .append(var5.getCount())
                           .append(" empty=")
                           .append(var5.isEmpty());
                        var7 = var5.getItem();
                        if (var7 instanceof BlockItem) {
                           var8 = -217745858 * (-1386764641) - (1218706496);
                        } else {
                           var8 = 944971007;
                           var8 = iN.A(var8, -2094235628);
                        }
                        break;
                     case -757981632:
                        throw null;
                     case -757981631:
                     default:
                        if (var4 < 9) {
                           var8 = 461995525;
                           var8 = iN.z(var8, 1995566154);
                        } else {
                           var8 = (-691943859)
                              - -2026871708
                              + -1444150998
                              + (-648758485);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var8) {
                        case 1199482944:
                           throw null;
                        case 1199482945:
                           var3.append((char)(93));
                           var4++;
                           var8 = -1505885709;
                           var8 = iN.C(var8, -1530345810);
                           continue label43;
                        case 1199482946:
                        default:
                           BlockItem var6 = (BlockItem)var7;
                           var3.append(" block=").append(Registries.BLOCK.getId(var6.getBlock())).append(" hardness=").append(var6.getBlock().getHardness());
                           var8 = 944971007;
                           var8 = iN.B(var8, -453642380);
                     }
                  }
               }
            case 1689856718:
            default:
               if (a.isOnThread()) {
                  var8 = 1396897450;
                  var8 = iN.v(var8, 1756692558);
               } else {
                  var8 = (-1143649831 ^ -2018212010 ^ 699358432) + 1323997280;
               }
               break;
            case 1689856719:
               h("INVENTORY", var0 + " mode=" + var1 + " chosen=" + var2 + " snapshot=not-main-thread");
               return;
            case 1689856720:
               throw null;
            case 1689856721:
               if (a.player == null) {
                  var8 = -1143649831;
                  var8 = iN.x(var8, 521031005);
               } else {
                  var8 = -362448068;
                  var8 = iN.w(var8, -1902771028);
               }
         }
      }
   }

   public static void m(Packet<?> var0) {
      int var3 = -1200929037;
      var3 = iN.u(var3, 1314439138);
      wj var1;
      switch (var3) {
         case 1691207038:
         default:
            var1 = b.get();
            if (var1 != null) {
               var3 = (-613685163) + (-1597147553) ^ -864817829;
            } else {
               var3 = -2086729942;
               var3 = iN.s(var3, -1917430737);
            }
            break;
         case 1691207039:
            return;
      }

      label42:
      while (true) {
         switch (var3) {
            case -1337281553:
            default:
               try {
                  var1.a.e("REQUEST", var0, "");
               } catch (RuntimeException | LinkageError var4) {
                  var3 = Math.max(
                        1988816791 + -1736241810 - -1675153421, -1413802840
                     )
                     + 638442063;

                  while (true) {
                     switch (var3) {
                        case -1728796831:
                        default:
                           var1.a.k("OBSERVER_ERROR", var4.getClass().getSimpleName());
                           var3 = -2086729942;
                           var3 = iN.t(var3, -1307638415);
                           continue label42;
                        case -1728796830:
                           ow.g(
                              Double.longBitsToDouble(Long.parseUnsignedLong("91rvq0ejp9a3p", 32) ^ 5835532635791992953L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("gek7nkd4lgcu", 32) ^ -5203197173213511266L)
                           );
                           dz.j(
                              Double.longBitsToDouble(Long.parseUnsignedLong("cmt04sh0mck4s", 32) ^ -8398082026742853476L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9kj3lim32hpqc", 32) ^ -6504194476768434356L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3p14fpk1m7ujn", 32) ^ 248981990100171383L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8f5ksbi94tjg3", 32) ^ -4067141492063416829L)
                           );
                           var3 = ((862748904) + -313489918) * -305800493
                              ^ -1997830508;
                     }
                  }
               }

               var3 = ((1547030041) + 466829028) / (5) - 1740053365;
               break;
            case -1337281552:
               var3 = (-2086729942 * (-625892211) / 13 ^ -175800507)
                     * (2051567659)
                  - -1258431565;
               break;
            case -1337281551:
               return;
            case -1337281550:
               return;
         }
      }
   }

   private static String n() {
      int var1 = -399114683;
      var1 = iN.L(var1, 1111959101);
      switch (var1) {
         case 1831233409:
            nQ.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("13k78ic0d0aid", 32) ^ -5899459793783870899L),
               -1,
               0
            );
         case 1831233408:
         default:
            String var10000;
            try {
               Object var0 = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator").getMethod("getTargetVersion").invoke(null);
               var10000 = String.valueOf(var0);
            } catch (ReflectiveOperationException | LinkageError | RuntimeException var2) {
               var1 = -1977185182 / (3) - (-1334257071);
               switch (var1) {
                  case 675195343:
                     ob.b(
                        1000,
                        -1,
                        -5,
                        -2,
                        0
                     );
                     dz.u(
                        Double.longBitsToDouble(Long.parseUnsignedLong("cpm4jnc8cv3me", 32) ^ -925327291774431538L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8jhqv13pcsasu", 32) ^ -5316676343049606242L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("vpv342odlpd2", 32) ^ 3465488167830480290L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5o16tfo3ipft", 32) ^ -4396596341430983171L)
                     );
                     return "1";
                  case 675195344:
                  default:
                     return "unavailable:" + var2.getClass().getSimpleName();
               }
            }

            var1 = -53106170 + 905666200 - (455734730) ^ -1632275573;

            while (true) {
               switch (var1) {
                  case -1995284130:
                     t.p(
                        8,
                        Double.longBitsToDouble(Long.parseUnsignedLong("4ab26g4ntms39", 32) ^ 393298063132422249L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("47fvgeig621gc", 32) ^ 8962146167188162060L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6i03393ropgkf", 32) ^ -2963259389767794033L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d63k644d5cgad", 32) ^ -1369509759940148915L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("c76j1g5ckfmm", 32) ^ 5063685404722085590L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e63rphgiopr6c", 32) ^ -2526667223099183924L),
                        (boolean)(1),
                        0
                     );
                     ow.q(
                        31,
                        0,
                        -1,
                        0,
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("c718frhs5qu1q", 32) ^ -8945257320278034374L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2c7tqc4b0et1b", 32) ^ 1868917296526226475L)
                     );
                     var1 = -1304297816;
                     var1 = iN.K(var1, -924005950);
                     break;
                  case -1995284129:
                  default:
                     return var10000;
               }
            }
      }
   }

}
