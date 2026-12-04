package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.PlayerUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.nbt.NbtCompound;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class an {
   private static final Logger a = LoggerFactory.getLogger("ALICE Client/Profiles");
   private final Modules b;
   private final Supplier<String> c;
   private final Consumer<String> d;
   private final List<aR> e = new ArrayList<>();
public static an a() {
      return q.INSTANCE;
   }

   public an(Modules var1, Supplier<String> var2, Consumer<String> var3) {
      this.b = Objects.requireNonNull(var1, "modules");
      this.c = Objects.requireNonNull(var2, "currentServer");
      this.d = Objects.requireNonNull(var3, "notices");
   }

   public List<aR> b() {
      return List.copyOf(this.e);
   }

   public boolean c() {
      return this.e.isEmpty();
   }

   public aR d(String var1) {
      int var4 = -1512311745;
      var4 = ts.D(var4, 280290912);

      while (true) {
         switch (var4) {
            case 1592624352:
               iu.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e0klfns49ag2s", 32) ^ 6895767214475264092L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c1ncofh8qiert", 32) ^ -9186049680215557251L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bg9vpfj0jqmm5", 32) ^ -562957114184738107L)
               );
               mK.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1hd72icainpst", 32) ^ 6381849793327261597L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dvlaf9et4fs78", 32) ^ 6928030788445794536L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("csnjj3v47e4lo", 32) ^ -3576294473741167944L)
               );
               return null;
            case 1592624353:
            default:
               if (var1 == null) {
                  var4 = ((1827270451) * (1491940087) ^ 1836008681) * -1751835359
                     + -778536826;
               } else {
                  var4 = Math.max(-1676016590, -478070913)
                        - (202859646)
                        - (1645860054)
                     ^ 732068552;
               }
               break;
            case 1592624354:
               return null;
            case 1592624355:
               Iterator var2 = this.e.iterator();
               var4 = Math.max(294880664, -1477339868)
                  - 1846469338
                  + (-2078095389)
                  + (1308892433);

               label39:
               while (true) {
                  aR var3;
                  switch (var4) {
                     case 1974175665:
                        return null;
                     case 1974175666:
                     default:
                        if (var2.hasNext()) {
                           var4 = -1460824728;
                           var4 = ts.C(var4, -530238409);
                        } else {
                           var4 = -1255520133 + (802699508) - 37597354
                              ^ -1754310796;
                        }
                        continue;
                     case 1974175668:
                        aJ.a();
                        ed.n(Long.parseUnsignedLong("8g6ja2jeorm22", 32) ^ 8639476297307924413L, Long.parseUnsignedLong("epmt4jcm30920", 32) ^ 1379327874490686398L);
                     case 1974175667:
                        var3 = (aR)var2.next();
                        if (var3.a().equalsIgnoreCase(var1)) {
                           var4 = (-600581969) - (-1554414282) - -440127175;
                        } else {
                           var4 = Math.max(
                                 (-415839115 + (1954865714) ^ 2146908846)
                                    + -1796575477,
                                 -307865112
                              )
                              ^ -1095730217;
                        }
                  }

                  while (true) {
                     switch (var4) {
                        case 1393959486:
                           t.a();
                           kN.g(-1, 1, 2, 14);
                           var4 = 2132832955;
                           var4 = ts.B(var4, -1074882820);
                           break;
                        case 1393959487:
                           var4 = Math.max(294880664, -1477339868)
                              - 1846469338
                              + -2078095389
                              + 1308892433;
                           continue label39;
                        case 1393959488:
                        default:
                           return var3;
                     }
                  }
               }
         }
      }
   }

   public List<aR> e(String var1) {
      int var2 = -19664696 - -1645018255 ^ 582193274;

      while (true) {
         switch (var2) {
            case 1112767789:
            default:
               if (var1 != null) {
                  var2 = -1859484012;
                  var2 = ts.H(var2, 666157668);
               } else {
                  var2 = -352641724 ^ 246762474 ^ -1508037759;
               }
               break;
            case 1112767790:
               return this.e.stream().filter(var1x -> var1x.c(var1)).toList();
            case 1112767791:
               return List.of();
            case 1112767792:
               FreeLookBridge.cameraPitch();
               return gQ.l();
            case 1112767793:
               if (var1.isBlank()) {
                  var2 = -352641724 ^ 246762474 ^ -1508037759;
               } else {
                  var2 = 1816872514;
                  var2 = ts.I(var2, 593211974);
               }
         }
      }
   }

   public aR f(String var1) {
      int var3 = Math.max(1923027351 / (8), -1879001361) / 6
         ^ 604944010;
      aR var2;
      switch (var3) {
         case 644736726:
            jV.l(
               (boolean)(0),
               (boolean)(0),
               -1,
               3,
               6,
               (boolean)((int)1086743928L ^ true),
               10,
               0,
               0
            );
            jA.a();
         case 644736727:
         default:
            var2 = this.d(var1);
            if (var2 == null) {
               var3 = -508575715;
               var3 = ts.F(var3, 1504089629);
            } else {
               var3 = 496915590;
               var3 = ts.E(var3, 2114247267);
            }
      }

      while (true) {
         switch (var3) {
            case 430613959:
            default:
               var2 = new aR(var1);
               this.e.add(var2);
               var3 = 496915590;
               var3 = ts.G(var3, -235452796);
               break;
            case 430613960:
               throw null;
            case 430613961:
               var2.g(this.b.getAll());
               return var2;
         }
      }
   }

   public boolean g(String var1) {
      int var8 = Math.max((-104874101) - (-782426756), -1551109071)
         + -1565859983
         + 1845408071;

      while (true) {
         switch (var8) {
            case 957100742:
               iD.l(8, -1, (boolean)(1));
               x.j(-1, (boolean)(1), 2);
               var8 = 605202318;
               var8 = ts.l(var8, 877244421);
               break;
            case 957100743:
            default:
               aR var2 = this.d(var1);
               if (var2 == null) {
                  var8 = 1665022908;
                  var8 = ts.o(var8, 1849466867);
               } else {
                  var8 = 341585610;
                  var8 = ts.n(var8, 306900340);
               }

               switch (var8) {
                  case -917684753:
                     Map var3 = var2.f();
                     List var4 = this.b.getAll();
                     Iterator var5 = var4.iterator();
                     var8 = 1918577506;
                     var8 = ts.p(var8, 1657084768);

                     label66:
                     while (true) {
                        NbtCompound var7;
                        Module var9;
                        switch (var8) {
                           case -736226689:
                              return (boolean)((int)-657736913L ^ true);
                           case -736226688:
                              if (var5.hasNext()) {
                                 var8 = 339461439;
                                 var8 = ts.u(var8, -627477167);
                              } else {
                                 var8 = -691037014;
                                 var8 = ts.t(var8, 1907810933);
                              }
                              continue;
                           case -736226687:
                              var9 = (Module)var5.next();
                              var7 = (NbtCompound)var3.get(aR.l(var9.name));
                              if (var7 != null) {
                                 var8 = -808623883;
                                 var8 = ts.w(var8, 742446632);
                              } else {
                                 var8 = -1935702293;
                                 var8 = ts.v(var8, -1140588861);
                              }
                              break;
                           case -736226686:
                              var9 = (Module)var5.next();
                              if (!var3.containsKey(aR.l(var9.name))) {
                                 var8 = Math.max(
                                          513674191 - 969320346 - (-526723479),
                                          -130202312
                                       )
                                       + 1650227359
                                    ^ -1378367715;
                              } else {
                                 var8 = -2006039808;
                                 var8 = ts.q(var8, -817967335);
                              }

                              while (true) {
                                 switch (var8) {
                                    case -884031115:
                                       fI.A(
                                          (boolean)((int)1955792466L ^ true),
                                          (boolean)(1),
                                          (boolean)(1),
                                          Long.parseUnsignedLong("6ed4vtsmfc65p", 32) ^ 7436744734295857337L,
                                          (boolean)(1),
                                          Long.parseUnsignedLong("cbvc46m6q7cnj", 32) ^ 4180039513585503500L,
                                          Long.parseUnsignedLong("6prb65ammjtur", 32) ^ -7849042059060705236L
                                       );
                                       cb.a(Double.longBitsToDouble(Long.parseUnsignedLong("brvihhkma4mpt", 32) ^ -9075226532323894467L));
                                    case -884031116:
                                       var8 = 1918577506;
                                       var8 = ts.r(var8, 919211137);
                                       continue label66;
                                    case -884031114:
                                    default:
                                       var9.disable();
                                       var8 = -2006039808 + 1275316561 ^ 524078373;
                                 }
                              }
                           case -736226685:
                              throw null;
                           case -736226684:
                              var5 = var4.iterator();
                              var8 = -1048946386;
                              var8 = ts.s(var8, -1173079104);
                              continue;
                           case -736226683:
                           default:
                              if (var5.hasNext()) {
                                 var8 = -1165375091 - -1870343116 + (-1441194711);
                              } else {
                                 var8 = -964628100
                                    - 2015840319
                                    + 1782310373
                                    + (461931362);
                              }
                              continue;
                        }

                        while (true) {
                           switch (var8) {
                              case 1512663626:
                                 eJ.a();
                                 ed.r(
                                    1,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8eecam489s3n0", 32) ^ -4091086293396746528L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4qlpithkvumb5", 32) ^ 8261628032406477157L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9bqlv6eklllag", 32) ^ -6189424509261785776L),
                                    (boolean)((int)729424657L ^ true),
                                    (boolean)(1)
                                 );
                                 var8 = 591742685;
                                 var8 = ts.m(var8, 1338447855);
                                 break;
                              case 1512663627:
                                 var8 = -1048946386;
                                 var8 = ts.x(var8, -1361371135);
                                 continue label66;
                              case 1512663628:
                              default:
                                 var9.fromTag(var7);
                                 var8 = -1935702293 / (15)
                                    - -347747420
                                    - (-1603096105)
                                    + (-309133079);
                           }
                        }
                     }
                  case -917684752:
                     return G.l(16);
                  case -917684751:
                  default:
                     return (boolean)(0);
               }
         }
      }
   }

   public boolean h(String var1) {
      int var3 = ((1855169007) - (-1857415700)) * (1296063609) * 613798793
         - 1681309783;
      aR var2;
      switch (var3) {
         case -208506131:
            iC.s(-8375, 100, 2);
         case -208506132:
         default:
            var2 = this.d(var1);
            if (var2 != null) {
               var3 = (-1498643296) * -1804391283 ^ -88168468;
            } else {
               var3 = 723435679;
               var3 = ts.y(var3, -184504862);
            }
      }

      int var10000;
      label28:
      while (true) {
         switch (var3) {
            case 2098080716:
            default:
               if (this.e.remove(var2)) {
                  var3 = -571292384;
                  var3 = ts.A(var3, -465445754);
               } else {
                  var3 = 723435679;
                  var3 = ts.z(var3, -1413025680);
               }
               break;
            case 2098080717:
               GrimCombatCoordinator.serverAttackProgress();
               var3 = (395244097) + -1539948689 - (21655443);
               break;
            case 2098080718:
               var10000 = 1;
               var3 = (
                     -392248070 * (582247785) * 1502538941
                        ^ 1252743224
                  )
                  - 306188914;
               break label28;
            case 2098080719:
               var10000 = 0;
               var3 = (
                     -392248070 * (582247785) * (1502538941)
                        ^ 1252743224
                  )
                  - (306188914);
               break label28;
         }
      }

      switch (var3) {
         case -1237389465:
            mj.f(
               8,
               Long.parseUnsignedLong("fbl82jgul6d4a", 32) ^ -732676494310820728L,
               Long.parseUnsignedLong("820oiqihn0r20", 32) ^ -9150449313402295222L,
               Long.parseUnsignedLong("bm58l2fqr7vje", 32) ^ -4966039838635328122L,
               Long.parseUnsignedLong("a3fs4o2t8n8q", 32) ^ 364224385123638554L,
               Long.parseUnsignedLong("e8habp87ukqts", 32) ^ 1998107528446448709L,
               Long.parseUnsignedLong("ajtlevk03ooj8", 32) ^ -6199575435374992792L,
               Long.parseUnsignedLong("ffcc63042lt6h", 32) ^ 598549837689195310L,
               Long.parseUnsignedLong("cq4niin5dus84", 32) ^ -3669604021185842938L
            );
            PlayerUtils.getPing();
         case -1237389464:
         default:
            return (boolean)var10000;
      }
   }

   public List<Module> i() {
      return this.b.getActive();
   }

   public int j(Collection<aR> var1) {
      int var6 = (-1765141720) * 825654525 - -239383238 + (710359582);
      switch (var6) {
         case -771212437:
            ei.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("4hel1a7b4f523", 32) ^ 8595860211649451075L),
               (boolean)((int)-1671700872L ^ true),
               (boolean)(1),
               (boolean)(0)
            );
            return 2;
         case -771212436:
         default:
            List var2 = List.copyOf(var1);
            this.e.clear();
            int var3 = 0;
            Iterator var4 = var2.iterator();
            var6 = Math.max(723710554, -355030714) / 14 + (1277411048);

            label37:
            while (true) {
               aR var5;
               switch (var6) {
                  case 1329104657:
                     return var3;
                  case 1329104658:
                     eT.k(
                        0,
                        64,
                        1,
                        16,
                        100,
                        -1,
                        100,
                        2,
                        2,
                        0
                     );
                     var6 = (-1169667869 - (596717880)) / (5) ^ -2040332698;
                     continue;
                  case 1329104659:
                  default:
                     if (var4.hasNext()) {
                        var6 = -320184277;
                        var6 = ts.K(var6, 157034860);
                     } else {
                        var6 = 1283639387;
                        var6 = ts.J(var6, -1043594367);
                     }
                     continue;
                  case 1329104660:
                     var5 = (aR)var4.next();
                     if (this.d(var5.a()) != null) {
                        var6 = (1910151894) - -100425481 + 766610061;
                     } else {
                        var6 = -369654840;
                        var6 = ts.L(var6, 1269735026);
                     }
               }

               while (true) {
                  switch (var6) {
                     case -1517779863:
                        var6 = 723710554;
                        var6 = ts.N(var6, 263900024);
                        continue label37;
                     case -1517779862:
                        this.e.add(var5);
                        var6 = -242123681;
                        var6 = ts.M(var6, 760685713);
                        break;
                     case -1517779861:
                        cU.a();
                        return 0;
                     case -1517779860:
                     default:
                        var3++;
                        var6 = -242123681 - (2063704019) - -1182143500 ^ 411923697;
                  }
               }
            }
      }
   }

   @AliceHandler(priority = 100, order = 0)
   private void k(GameJoinedEvent var1) {
      int var5 = -1580872752
            * -219569209
            / (5)
            / (10)
         + 933774364;
      String var2;
      List var3;
      aR var4;
      switch (var5) {
         case 918285417:
            Y.t(
               1,
               1,
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("bcrtmr0uns34p", 32) ^ 693473907499207833L),
               -12.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("dr896scla9mjt", 32) ^ -7096222880737469827L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ci5prrb9r3e3u", 32) ^ 8567882627136206974L)
            );
         case 918285416:
         default:
            var2 = this.c.get();
            var3 = this.e(var2);
            if (var3.isEmpty()) {
               var5 = -2060809617;
               var5 = ts.i(var5, 1138729296);
            } else {
               var5 = 1906177703;
               var5 = ts.h(var5, 1987140966);
            }

            switch (var5) {
               case 1558132692:
                  throw null;
               case 1558132693:
                  var4 = (aR)var3.get(0);
                  if (var3.size() > (1)) {
                     var5 = -52390427;
                     var5 = ts.j(var5, -919988844);
                  } else {
                     var5 = Math.max(
                           (-1498512524 ^ -603886665 ^ -808210685) * (-1091170123),
                           1602570551
                        )
                        ^ -1020820508;
                  }
                  break;
               case 1558132694:
               default:
                  return;
            }
      }

      while (true) {
         switch (var5) {
            case -1667052845:
               this.g(var4.a());
               this.d.accept("Loaded profile " + var4.a() + " for " + var2 + ".");
               return;
            case -1667052844:
               SafeWalkBridge.inPreMove();
               var5 = -1486332382;
               var5 = ts.g(var5, -2122571637);
               break;
            case -1667052843:
            default:
               Logger var10000 = a;
               String var10001 = "{} profiles list {}; loading {}";
               Object[] var10002 = new Object[3];
               var10002[0] = var3.size();
               var10002[1] = var2;
               var10002[2] = var4.a();
               var10000.warn(var10001, var10002);
               var5 = -1498512524;
               var5 = ts.k(var5, -973200142);
         }
      }
   }

   public static String l() {
      int var2 = 798797449;
      var2 = ts.f(var2, 926296617);
      MinecraftClient var0;
      switch (var2) {
         case -557104491:
            SafeWalkBridge.beginMove();
         case -557104490:
         default:
            var0 = MinecraftClient.getInstance();
            if (var0 != null) {
               var2 = ((1638199322) - (-1477789643) - (335877370) ^ -1803214785)
                  + 1718051078;
            } else {
               var2 = 629292348 * -1278622093 + (-90342937);
            }
      }

      while (true) {
         switch (var2) {
            case -1751686182:
            default:
               if (var0.isIntegratedServerRunning()) {
                  var2 = 629292348;
                  var2 = ts.b(var2, 720083356);
               } else {
                  var2 = -590132645 * -1224732467 + -501853744 ^ 1870262131;
               }
               break;
            case -1751686181:
               return null;
            case -1751686180:
               ServerInfo var1 = var0.getCurrentServerEntry();
               if (var1 == null) {
                  var2 = 505537780;
                  var2 = ts.d(var2, 2054568102);
               } else {
                  var2 = 1839360951;
                  var2 = ts.c(var2, 279390965);
               }

               String var10000;
               switch (var2) {
                  case 130394441:
                     hS.b();
                     return vi.d(0);
                  case 130394442:
                     var10000 = var1.address;
                     var2 = -2111035379 + (309335549);
                     break;
                  case 130394443:
                  default:
                     var10000 = null;
                     var2 = 267913296;
                     var2 = ts.e(var2, -1087828426);
               }

               while (true) {
                  switch (var2) {
                     case -1801699831:
                        gn.r(
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)(0)
                        );
                        nu.c(
                           -2,
                           1,
                           0,
                           4,
                           -6,
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("9ct0mlsv6nlnj", 32) ^ -2993742910372194573L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("885rnkihjkmtt", 32) ^ -4316850168814478403L)
                        );
                        var2 = (-21108110 ^ -2097682027 ^ -863346550)
                              * -219871823
                           - -2042320484;
                        break;
                     case -1801699830:
                     default:
                        return var10000;
                  }
               }
            case -1751686179:
               uw.e(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1092616192)
               );
               var2 = -1636791177;
               var2 = ts.a(var2, 1100915771);
         }
      }
   }

}
