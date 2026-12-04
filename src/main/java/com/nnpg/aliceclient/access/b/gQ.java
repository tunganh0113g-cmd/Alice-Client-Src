package com.nnpg.aliceclient.access.b;

import com.mojang.authlib.GameProfile;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.world.World;

public final class gQ {
   private static final List<bf> a = new CopyOnWriteArrayList<>();
   private static final AtomicInteger b = new AtomicIntegeprivate gQ() {
   }

   public static bf a(dX var0) {
      int var6 = ((-1603254924) + 1258434021) * (568591363) + (-1793062123);
      MinecraftClient var1;
      switch (var6) {
         case 1435027745:
            gn.u(0, 2, 0);
            NoSlowBridge.forceInteractSneak((boolean)(1));
         case 1435027744:
         default:
            var1 = MinecraftClient.getInstance();
            if (var1 == null) {
               var6 = -1754085408;
               var6 = oG.s(var6, -765118305);
            } else {
               var6 = 473381765 * (-1736117137) + (-1792430593) + (-402725196);
            }
      }

      ClientPlayerEntity var10000;
      label60:
      while (true) {
         switch (var6) {
            case 107620188:
               ei.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fb6nu9ldkitci", 32) ^ 5362377914535474578L),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0)
               );
               uL.j(5, 32, Float.intBitsToFloat(1092616192));
               var6 = 1475866654;
               var6 = oG.r(var6, 1052145176);
               break;
            case 107620189:
            default:
               var10000 = null;
               var6 = -401182159;
               var6 = oG.t(var6, 1930246396);
               break label60;
            case 107620190:
               var10000 = var1.player;
               var6 = Math.max(-401182159 ^ -351452883, -129361533)
                     - 1435062637
                  ^ 59440162
                  ^ 1675041894;
               break label60;
         }
      }

      switch (var6) {
         case -842268181:
         default:
            ClientPlayerEntity var2 = var10000;
            if (var1 == null) {
               var6 = 1889606092 - 658065142 + -1373692771;
            } else {
               var6 = Math.max(-142968943, 176293718) - 318445538;
            }

            ClientWorld var19;
            switch (var6) {
               case -142151821:
               default:
                  var19 = null;
                  var6 = 1121917081;
                  var6 = oG.u(var6, -1515617970);
                  break;
               case -142151820:
                  var19 = var1.world;
                  var6 = 1121917081;
                  var6 = oG.v(var6, 2048890193);
                  break;
               case -142151819:
                  throw null;
            }

            switch (var6) {
               case 952722323:
                  uJ.i(
                     Double.longBitsToDouble(Long.parseUnsignedLong("8e12ffvr72ssr", 32) ^ -5123883065026710629L),
                     (boolean)(0),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7v9n9vm3gtnab", 32) ^ 4586610545625324875L),
                     Float.intBitsToFloat(1065353216),
                     (boolean)((int)1165312240L ^ true),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fn8eknpu51a22", 32) ^ -4304925854194948030L)
                  );
                  tm.m(0, 1, 1);
                  return null;
               case 952722324:
               default:
                  ClientWorld var3 = var19;
                  if (var2 != null) {
                     var6 = 19924447;
                     var6 = oG.w(var6, -353895523);
                  } else {
                     var6 = Math.max(
                           (Math.max(1813606845, 1433612584) + (1030503982)) * -1216439021,
                           425989161
                        )
                        ^ 642515703;
                  }

                  while (true) {
                     switch (var6) {
                        case 37040006:
                           return null;
                        case 37040007:
                           return null;
                        case 37040008:
                        default:
                           if (var3 == null) {
                              var6 = Math.max(
                                    (Math.max(1813606845, 1433612584) + (1030503982))
                                       * (-1216439021),
                                    425989161
                                 )
                                 ^ 642515703;
                           } else {
                              var6 = -1668114761;
                              var6 = oG.x(var6, -1554784040);
                           }
                           break;
                        case 37040009:
                           String var4 = lw.a(var0.c());
                           bf var5 = new bf(var3, new GameProfile(UUID.randomUUID(), var4));
                           var5.setId(lw.c(b.getAndIncrement()));
                           var5.a = var0.f();
                           var5.d = var0.f();
                           var5.a(var2, lw.b(var0.e()), var0.d());
                           var3.addEntity(var5);
                           b(var5);
                           return var5;
                     }
                  }
            }
         case -842268180:
            return null;
      }
   }

   public static void b(bf var0) {
      int var1 = -548389391 + (-1315322494);

      while (true) {
         switch (var1) {
            case -1863711888:
               return;
            case -1863711887:
               a.add(var0);
               oi.a();
               return;
            case -1863711886:
               throw null;
            case -1863711885:
         }

         if (a.contains(var0)) {
            var1 = ((1381463955) / (6) ^ 1522608637)
               - -93142143
               - (-870625164);
         } else {
            var1 = -184384319;
            var1 = oG.q(var1, -1421962386);
         }
      }
   }

   public static int c(String var0) {
      int var4 = (-255817867 - (-1092521092)) / (13) ^ 1076404752;

      while (true) {
         switch (var4) {
            case 1140766506:
            default:
               ArrayList var1 = new ArrayLisIterator var2 = a.iteratovar4 = (207786685) - (-2075002189) ^ 1725070389;

               label43:
               while (true) {
                  bf var5;
                  switch (var4) {
                     case -289217474:
                        var2 = var1.iteratovar4 = (Math.max(-1640850122, 345931154) + (731401547))
                              / 15
                           - 361039649;
                        continue;
                     case -289217473:
                     default:
                        if (var2.hasNext()) {
                           var4 = -511218479;
                           var4 = oG.Q(var4, 107396049);
                        } else {
                           var4 = 247233973;
                           var4 = oG.P(var4, -1609868227);
                        }
                        continue;
                     case -289217472:
                        var5 = (bf)var2.nexif (var5.getGameProfile().name().equals(var0)) {
                           var4 = (424561688) * (-1523229909) - (1819864329);
                        } else {
                           var4 = 1470016655;
                           var4 = oG.R(var4, -244511561);
                        }
                        break;
                     case -289217471:
                        gt.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("1olgttj0nmi59", 32) ^ 6653538402182056105L),
                           Float.intBitsToFloat(-1048576000),
                           Float.intBitsToFloat(1056964608),
                           Float.intBitsToFloat(0)
                        );
                        ln.c(0, -1, 2);
                        var4 = Math.max(1718493528, 517949257) - (-176989477);
                        continue;
                     case -289217470:
                        var5 = (bf)var2.nexa.remove(var5);
                        var4 = -1640850122;
                        var4 = oG.T(var4, 941685842);
                        continue;
                     case -289217469:
                        if (var2.hasNext()) {
                           var4 = 1789415382 - 2078632852;
                        } else {
                           var4 = -969045489 * -185762187 ^ 288661151;
                        }
                        continue;
                     case -289217468:
                        p(var1);
return var1.size();
                  }

                  while (true) {
                     switch (var4) {
                        case -508402945:
                        default:
                           var1.add(var5);
                           var4 = 1470016655;
                           var4 = oG.S(var4, 164500613);
                           break;
                        case -508402943:
                           aq.h(1, 127, (boolean)((int)-1401763811L ^ true));
                           dn.d();
                        case -508402944:
                           var4 = (207786685) - (-2075002189) ^ 1725070389;
                           continue label43;
                     }
                  }
               }
            case 1140766507:
               ha.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bat20o1eekbd7", 32) ^ -8461066604985569881L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9ie3h375ooemg", 32) ^ -7406045231607694640L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2ql8fbs8446d5", 32) ^ 7878220024123627941L)
               );
               var4 = -316109217;
               var4 = oG.O(var4, -106045098);
         }
      }
   }

   public static boolean d(bf var0) {
      int var1 = 584485418;
      var1 = oG.Z(var1, 1925991467);

      while (true) {
         switch (var1) {
            case -1502495373:
               VelocityBridge.shouldCancelPush();
               eH.H(
                  2,
                  14,
                  1000,
                  64,
                  10,
                  1000
               );
               break;
            case -1502495372:
               p(List.of(var0));
return (boolean)((int)-1117089841L ^ true);
            case -1502495371:
            default:
               break;
            case -1502495370:
               return (boolean)(0);
         }

         if (!a.remove(var0)) {
            var1 = 1663617989;
            var1 = oG.Y(var1, 561159618);
         } else {
            var1 = -1834624915;
            var1 = oG.X(var1, -1594833851);
         }
      }
   }

   public static boolean e() {
      int var1 = Math.max(1803892944, -1629765054) - (1411962833);
      List var0;
      switch (var1) {
         case 391930111:
         default:
            var0 = k();
            if (!var0.isEmpty()) {
               var1 = 589653062;
               var1 = oG.a(var1, -478678068);
            } else {
               var1 = (1693117491) * 650569573 * (-424832335) ^ 1786899497;
            }
            break;
         case 391930112:
            VelocityBridge.shouldCancelPushOutOfBlocks();
            return (boolean)(0);
      }

      while (true) {
         int var10000;
         switch (var1) {
            case 1429701699:
               SafeWalkBridge.beginAutoJump();
               return (boolean)(0);
            case 1429701700:
               var10000 = 1;
               var1 = -174250551;
               var1 = oG.b(var1, -145897);
               break;
            case 1429701701:
            default:
               if (d((bf)var0.get(var0.size() - (1)))) {
                  var1 = (1703929941) / 16 ^ 1399814849;
               } else {
                  var1 = (1693117491) * 650569573 * -424832335 ^ 1786899497;
               }
               continue;
            case 1429701702:
               var10000 = 0;
               var1 = -174250551;
               var1 = oG.c(var1, 876125357);
         }

         switch (var1) {
            case 212690746:
            default:
               return (boolean)var10000;
            case 212690747:
               return (boolean)(1);
         }
      }
   }

   public static void f() {
      int var1 = -33686089;
      var1 = oG.p(var1, -122437288);

      while (true) {
         switch (var1) {
            case -2047365708:
               return;
            case -2047365707:
            default:
               if (a.isEmpty()) {
                  var1 = -141656413;
                  var1 = oG.o(var1, 114037867);
               } else {
                  var1 = (Math.max(864723427, -628024855) - 358160585)
                        * (90118139)
                     ^ -176197688;
               }
               break;
            case -2047365706:
               List var0 = k();
               a.cleap(var0);
return;
            case -2047365705:
               return;
         }
      }
   }

   public static int g() {
      return a.size();
   }

   public static bf h(String var0) {
      int var3 = -1902788898;
      var3 = oG.K(var3, 1609469086);
      switch (var3) {
         case 300015195:
         default:
            Iterator var1 = a.iteratovar3 = 1830242068;
            var3 = oG.G(var3, -446405043);

            while (true) {
               switch (var3) {
                  case -2059164768:
                     return null;
                  case -2059164767:
                     uz.i(
                        (boolean)(1),
                        Double.longBitsToDouble(Long.parseUnsignedLong("901k1gaj575do", 32) ^ -3449051966476151368L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5ls12u3jtjplg", 32) ^ 1941089857473996464L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bsp1t231j6f9p", 32) ^ 9097338389492088121L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2o8tn6pmoi821", 32) ^ -7799188685281746879L)
                     );
                  case -2059164766:
                  default:
                     if (var1.hasNext()) {
                        var3 = (-1345994359 - (-1518320645))
                              / 3
                              * -679657887
                           - -1600590036;
                     } else {
                        var3 = -1958858991;
                        var3 = oG.H(var3, -666166739);
                     }
                     break;
                  case -2059164765:
                     bf var2 = (bf)var1.nexif (var2.getGameProfile().name().equals(var0)) {
                        var3 = -1725403898 + (1806790548) + 1874933668
                           ^ -1770018380;
                     } else {
                        var3 = 1236397363;
                        var3 = oG.I(var3, -169680639);
                     }

                     switch (var3) {
                        case -488325751:
                           pK.a();
                        case -488325750:
                        default:
                           return var2;
                        case -488325749:
                           var3 = 1830242068;
                           var3 = oG.J(var3, -1305773715);
                     }
               }
            }
         case 300015196:
            hD.i(
               (boolean)(1),
               (boolean)((int)1210033498L ^ true),
               (boolean)((int)-1826206147L ^ true),
               (boolean)(0),
               2,
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1073741824),
               Double.longBitsToDouble(Long.parseUnsignedLong("dd90d06v4j3o5", 32) ^ -2980242752273805563L),
               (boolean)((int)1967314416L ^ true),
               (boolean)(0)
            );
            kz.o(
               Double.longBitsToDouble(Long.parseUnsignedLong("8a0cusric4742", 32) ^ -4980524998377464702L),
               Double.longBitsToDouble(Long.parseUnsignedLong("h5bk5r5sjvnu", 32) ^ 618528268169641726L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fd0prc6kdfsli", 32) ^ -3930732759133719886L),
               Double.longBitsToDouble(Long.parseUnsignedLong("388md2gn2v4p2", 32) ^ 8360595244817814306L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2nv46hks526ac", 32) ^ 7781242197282724172L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1jh8ad295khsu", 32) ^ -6470253845399582818L)
            );
            return null;
      }
   }

   public static boolean i(String var0) {
      int var1 = -1280745719 ^ 470510304 ^ 529290861;

      while (true) {
         int var10000;
         switch (var1) {
            case -1339137151:
               var10000 = 0;
               var1 = (1283098985) - (1923043692) ^ -840854595;
               break;
            case -1339137150:
               throw null;
            case -1339137149:
               var10000 = 1;
               var1 = 1283098985;
               var1 = oG.ag(var1, 479201871);
               break;
            case -1339137148:
            default:
               if (h(var0) != null) {
                  var1 = -1290291646;
                  var1 = oG.af(var1, 685187597);
               } else {
                  var1 = ((875250010) - 431491682 ^ 1730224969 ^ -1796173661)
                     + -963912081;
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 339387456:
               default:
                  return (boolean)var10000;
               case 339387457:
                  mD.n(
                     (boolean)(0),
                     (boolean)((int)1827793741L ^ true),
                     (boolean)((int)1106735012L ^ true),
                     (boolean)(0),
                     (boolean)((int)-153260096L ^ true),
                     Float.intBitsToFloat(1095761920)
                  );
                  var1 = ((1063031276) / 7 ^ -883627959)
                     + (2130441042)
                     - 457465945;
            }
         }
      }
   }

   public static boolean j(bf var0) {
      return a.contains(var0);
   }

   public static List<bf> k() {
      return new ArrayList<>(a);
   }

   public static List<String> l() {
      int var3 = 2070198017;
      var3 = oG.N(var3, -1379000183);
      switch (var3) {
         case 1424670991:
            bR.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("9n0q5uklrvcd7", 32) ^ 2622016327363047847L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ejtjmdrssl3p0", 32) ^ 6198772156131348256L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6739468vorch4", 32) ^ -2558849215043358172L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3bilte1c7fo2b", 32) ^ 8487804737951359051L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4sh3ldt2hq6cs", 32) ^ 1017098211616954780L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2ldmbmfpd0kmp", 32) ^ 7676046588632912601L)
            );
            kz.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("bmsntcl578b9c", 32) ^ -8898271302248026836L),
               Double.longBitsToDouble(Long.parseUnsignedLong("r18nni5nr0qb", 32) ^ 974210992957129547L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3t9rth6dim6pm", 32) ^ 9150889522830711606L),
               Double.longBitsToDouble(Long.parseUnsignedLong("450e6aavcb1ol", 32) ^ 190776617923348245L),
               Double.longBitsToDouble(Long.parseUnsignedLong("et2oppp10gbfe", 32) ^ -5869569315685519890L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8d144a1o05554", 32) ^ -4142040276262546268L)
            );
         case 1424670990:
         default:
            ArrayList var0 = new ArrayLisIterator var1 = a.iteratovar3 = 1990871627;
            var3 = oG.L(var3, -1036701894);

            while (true) {
               switch (var3) {
                  case -169548025:
                     return var0;
                  case -169548024:
                     bf var2 = (bf)var1.nexvar0.add(var2.getGameProfile().name());
                     var3 = Math.max(
                           (1990871627 ^ -694935952 ^ 2058228233) - (-365289591),
                           -1247022868
                        )
                        + 93241441;
                     break;
                  case -169548023:
                     cg.p(2);
                     ua.g(Double.longBitsToDouble(Long.parseUnsignedLong("b149qkhfkt1vj", 32) ^ 1108231460957882355L));
                     return null;
                  case -169548022:
                  default:
                     if (var1.hasNext()) {
                        var3 = (
                              (-2141285194)
                                    - 2116435322
                                    + -796725173
                                    - (-1007818240)
                                 ^ 758462644
                           )
                           - (773029419);
                     } else {
                        var3 = -1386253082;
                        var3 = oG.M(var3, -1553697391);
                     }
               }
            }
      }
   }

   public static void m() {
      int var2 = 1016981581;
      var2 = oG.ae(var2, 272908015);

      while (true) {
         switch (var2) {
            case -696031676:
            default:
               if (a.isEmpty()) {
                  var2 = 1516259146;
                  var2 = oG.aa(var2, -271998796);
               } else {
                  var2 = Math.max(-1690114737 ^ 1071369655, -1781086647)
                        / 11
                     + 39067937
                     + -595693577;
               }
               break;
            case -696031675:
               iC.c(0, 8, 100);
            case -696031673:
               return;
            case -696031674:
               MinecraftClient var0 = MinecraftClient.getInstance();
               if (var0 == null) {
                  var2 = 1654240927;
                  var2 = oG.ab(var2, -841049232);
               } else {
                  var2 = (426266021 / 10 - (-378035339))
                        / (14)
                     ^ -2058936720;
               }

               ClientWorld var10000;
               switch (var2) {
                  case -2071109057:
                     fg.a();
                  case -2071109056:
                  default:
                     var10000 = null;
                     var2 = 1839179894;
                     var2 = oG.ac(var2, 425291408);
                     break;
                  case -2071109055:
                     var10000 = var0.world;
                     var2 = 1839179894;
                     var2 = oG.ad(var2, 1027959287);
               }

               switch (var2) {
                  case -146805891:
                     return;
                  case -146805890:
                  default:
                     ClientWorld var1 = var10000;
                     a.removeIf(
                        var1x -> (boolean)(!var1x.isRemoved() && var1x.getEntityWorld() == var1
                           ? 0
                           : 1)
                     );
return;
               }
         }
      }
   }

   public static boolean n(Entity var0) {
      int var2 = -1501744298;
      var2 = oG.F(var2, 1899251329);

      int var10000;
      label29:
      while (true) {
         switch (var2) {
            case -1933852878:
               eH.n(2, 1, 1);
            case -1933852877:
               bf var1 = (bf)var0;
               if (var1.d) {
                  var2 = 1517854789 - -410196336 + (496181049);
                  switch (var2) {
                     case -1870735122:
                     default:
                        var10000 = 1;
                        var2 = Math.max(2141705766, 1995329562) * (1962761349)
                           - (-429711211);
                        break label29;
                     case -1870735121:
                        dk.b();
                        bR.q(13, Double.longBitsToDouble(Long.parseUnsignedLong("beoj78ogeish9", 32) ^ -620820247726165463L));
                        return (boolean)(1);
                  }
               }

               var2 = -1800916351;
               var2 = oG.E(var2, -2116993333);
               break;
            case -1933852876:
            default:
               if (var0 instanceof bf) {
                  var2 = -1457998696;
                  var2 = oG.D(var2, 1325944591);
               } else {
                  var2 = -1800916351;
                  var2 = oG.C(var2, -453483164);
               }
               break;
            case -1933852875:
               var10000 = 0;
               var2 = Math.max(2141705766, 1995329562) * (1962761349)
                  - (-429711211);
               break label29;
         }
      }

      switch (var2) {
         case -1739405015:
         default:
            return (boolean)var10000;
         case -1739405014:
            throw null;
      }
   }

   public static boolean o(int var0) {
      int var3 = -250467405;
      var3 = oG.n(var3, -235443254);

      while (true) {
         switch (var3) {
            case 87052716:
            default:
               if (!lw.d(var0)) {
                  var3 = (-718288664) / 16 ^ -127750878;
               } else {
                  var3 = 374391217;
                  var3 = oG.i(var3, 359014845);
               }
               break;
            case 87052717:
               return (boolean)(0);
            case 87052718:
               bR.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6dp2vi5ige7ja", 32) ^ -2804511589875114390L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4p3h4bdvrf7jj", 32) ^ 8317625537203248755L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8gs2t5mpll90u", 32) ^ -8615283636295785442L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8cn4d7lgnsc3h", 32) ^ -5067520185930469263L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("addfs22eecv0c", 32) ^ -1822273325919470580L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7nb92rm59hdko", 32) ^ 4926131902321571480L)
               );
               my.u(
                  -1,
                  2,
                  15,
                  5,
                  5,
                  1,
                  -1
               );
               var3 = 735952820 / 12 ^ 1030887938 ^ -1563988089;
               break;
            case 87052719:
               Iterator var1 = a.iteratovar3 = Math.max(25537754 - 1189792681 - (516034602), -1247293719)
                  + 1534875134;

               while (true) {
                  switch (var3) {
                     case 287581413:
                        return (boolean)((int)-800971875L ^ true);
                     case 287581415:
                     default:
                        if (var1.hasNext()) {
                           var3 = Math.max((642678605) - (178724383), 515183298)
                              + 1040328686
                              + (-1267930568);
                        } else {
                           var3 = -2117395336;
                           var3 = oG.j(var3, 1232874335);
                        }
                        break;
                     case 287581416:
                        bf var2 = (bf)var1.nexif (var2.getId() == var0) {
                           var3 = 1378635832;
                           var3 = oG.l(var3, 928255182);
                        } else {
                           var3 = -2054185189;
                           var3 = oG.k(var3, 1227245559);
                        }

                        switch (var3) {
                           case 551529786:
                              break;
                           case 551529787:
                           default:
                              return var2.d;
                           case 551529788:
                              var3 = 25537754;
                              var3 = oG.m(var3, -1923400418);
                              continue;
                        }
                     case 287581414:
                        return (boolean)(0);
                  }
               }
         }
      }
   }

   private static void p(List<bf> var0) {
      int var4 = -428767425 / (15) * (-1080236379) / (3)
         ^ -2136827976
         ^ -1422913358;
      switch (var4) {
         case 1038137069:
         default:
            Iterator var1 = var0.iteratovar4 = Math.max(749641883, -1421238031) - -1300654846 + 943671823;

            label47:
            while (true) {
               bf var2;
               switch (var4) {
                  case -1300998745:
                     return;
                  case -1300998744:
                  default:
                     if (var1.hasNext()) {
                        var4 = -629228688;
                        var4 = oG.f(var4, -1798000634);
                     } else {
                        var4 = Math.max(
                                 Math.max((1339117349) / 5, 1633915690),
                                 1401642054
                              )
                              / (14)
                           - 1417707008;
                     }
                     continue;
                  case -1300998743:
                     tj.f(Long.parseUnsignedLong("ccdvc1ftdqr9h", 32) ^ 4163599794283123406L);
                     return;
                  case -1300998742:
                     var2 = (bf)var1.nexvar4 = Math.max(-929161720 / (7), 2144956787)
                        ^ -305513391;
               }

               label45:
               while (true) {
                  switch (var4) {
                     case -1844228833:
                        var4 = Math.max(749641883, -1421238031)
                           - -1300654846
                           + 943671823;
                        continue label47;
                     case -1844228832:
                        BetterChatBridge.keepHistory();
                        var4 = -1879405398;
                        var4 = oG.d(var4, 879612207);
                        break;
                     case -1844228831:
                        var4 = 1544778157 + -406299599 + (1312259905);
                        break;
                     case -1844228830:
                     default:
                        try {
                           q(var2);
                        } catch (RuntimeException var5) {
                           var4 = (582139460) - 1330311218 ^ -249391405;

                           while (true) {
                              switch (var4) {
                                 case 574970049:
                                 default:
                                    AliceClient.LOG.error("Could not remove fake player {}", var2.getGameProfile().name(), var5);
                                    var4 = 1544778157;
                                    var4 = oG.h(var4, 1625267870);
                                    continue label45;
                                 case 574970050:
                                    rW.l(1, -2, 2);
                                    var4 = 839585789;
                                    var4 = oG.e(var4, 1055053313);
                              }
                           }
                        }

                        var4 = -1031830794;
                        var4 = oG.g(var4, -1873653667);
                  }
               }
            }
         case 1038137070:
            throw null;
      }
   }

   private static void q(bf var0) {
      label45: {
         int var4 = ((86982341) * -1903411215 ^ 679023347) * -1889941281
               - (-1555590014)
            ^ 870492435;
         MinecraftClient var1;
         switch (var4) {
            case -2032879317:
            default:
               var1 = MinecraftClient.getInstance();
               if (var1 != null) {
                  var4 = -1601161543;
                  var4 = oG.z(var4, 340317155);
               } else {
                  var4 = (-1050855030) + (-1368217347) ^ 437265960 ^ 1606876032;
               }
               break;
            case -2032879316:
               break label45;
         }

         label44:
         while (true) {
            switch (var4) {
               case 706297645:
               default:
                  World var3 = var0.getEntityWorld();
                  if (var3 instanceof ClientWorld) {
                     var4 = Math.max(Math.max(-2064629839, -900974921), 1031974296)
                        ^ 674057541
                        ^ -965743812;
                     switch (var4) {
                        case -742388768:
                           throw null;
                        case -742388767:
                     }

                     ClientWorld var2 = (ClientWorld)var3;
                     if (var2 == var1.world) {
                        var4 = 1010744867 * (794894633) - 1409831293;
                        switch (var4) {
                           case -523655906:
                           default:
                              var2.removeEntity(var0.getId(), RemovalReason.DISCARDED);
                              var4 = -1050855030 + (-1368217347)
                                 ^ 437265960
                                 ^ 1606876032;
                              break;
                           case -523655905:
                              break label44;
                        }
                     } else {
                        var4 = -1050855030;
                        var4 = oG.B(var4, 1375385796);
                     }
                  } else {
                     var4 = -1050855030;
                     var4 = oG.A(var4, -1918426068);
                  }
                  break;
               case 706297646:
                  com.nnpg.aliceclient.access.b.c.a();
                  fI.x(
                     Long.parseUnsignedLong("2j2evtbgad7fv", 32) ^ 2993169627248762365L,
                     Long.parseUnsignedLong("dmcfjkqu3j7md", 32) ^ -2652070808096497971L,
                     Long.parseUnsignedLong("epj9r5kq11iqi", 32) ^ -1383384445199791280L
                  );
                  var4 = -543075771;
                  var4 = oG.y(var4, 764406574);
                  break;
               case 706297647:
                  var0.setRemoved(RemovalReason.DISCARDED);
                  return;
            }
         }
      }

      aq.e(-1);
      ar.d(
         Double.longBitsToDouble(Long.parseUnsignedLong("9gjpjkjpimnau", 32) ^ -6359307365276492450L),
         Float.intBitsToFloat(-1082130432),
         Double.longBitsToDouble(Long.parseUnsignedLong("8gmgf8c2s1tg6", 32) ^ -4009875737686247930L),
         16,
         (boolean)(1),
         Double.longBitsToDouble(Long.parseUnsignedLong("7qrhqbj081ts6", 32) ^ 4426539653792855942L),
         Float.intBitsToFloat(1073741824),
         Double.longBitsToDouble(Long.parseUnsignedLong("12u4pbne3d95g", 32) ^ 1258924724255630512L),
         2
      );
   }

}
