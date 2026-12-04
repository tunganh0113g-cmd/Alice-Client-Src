package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.SmpPlayerBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.hud.BossBars;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.utils.PathManagers;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class bJ {
   private final uH a;
   private final Map<dR, List<dL>> b = new HashMap<>();
   private final Map<kc, List<Box>> c = new HashMap<>();
   private final Map<rP, aO> d = new HashMap<>();
   private final Map<dw, bJ> e = new HashMap<>();
   private double f;
   public String g;
public bJ(uH var1) {
      this.f = Double.longBitsToDouble(Long.parseUnsignedLong("eufjfbodor86e", 32) ^ -3396456920062716931L);
      this.g = "";
      this.a = var1;
   }

   public bJ a(Predicate<BlockPos> var1) {
      int var3 = (1269230030 / 7 / 3 - (1706181938))
            * (1157460653)
         - -2122565181;

      while (true) {
         switch (var3) {
            case -620219597:
               return null;
            case -620219596:
            default:
               if (var1 == null) {
                  var3 = Math.max(149016231, -254269183) ^ -739639918;
               } else {
                  var3 = -1988976602;
                  var3 = uU.ba(var3, 1776395368);
               }
               break;
            case -620219595:
               return this;
            case -620219594:
               bJ var2 = new bJ(var2x -> {
                  ii var3x = this.a.cell(var2x);
                  return var3x != null && !var3x.a().isEmpty() && !var1.test(var2x) ? new ii(List.of(), var3x.b()) : var3x;
               });
               var2.d(this.f);
               return var2;
         }
      }
   }

   public boolean b(BlockPos var1, double var2, double var4, double var6, double var8) {
      int var11 = ((-2104030373) - (620045542) - 414687670 ^ -511541390)
            * (-805510983)
         ^ 1034286812;

      while (true) {
         switch (var11) {
            case 1624728057:
            default:
               if (var1 != null) {
                  var11 = (-1292171520) * -625685619 + -771258629;
               } else {
                  var11 = -929322649;
                  var11 = uU.ax(var11, -1311906270);
               }
               break;
            case 1624728058:
               return (boolean)((int)-173836624L ^ true);
            case 1624728059:
               if (this.a.cell(var1) == null) {
                  var11 = (-929322649) + (1030074080) - (-1523976627);
               } else {
                  var11 = Math.max(515238967, 1238691304) / (12) / 12
                     + 1616126039;
               }
               break;
            case 1624728060:
               ol.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9d6ekunp55ceo", 32) ^ -2972986026197077544L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("97tlp37ib1kre", 32) ^ -6050945528463568018L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bib95jcne4kie", 32) ^ -8728779154337410482L),
                  -1,
                  0,
                  -1
               );
               ja.c(Double.longBitsToDouble(Long.parseUnsignedLong("26prqbpk4j6gq", 32) ^ 2060249900440459802L));
            case 1624728061:
               bJ var10 = new bJ(var2x -> var2x.equals(var1) ? new ii(List.of(), List.of()) : this.a.cell(var2x));
               var10.d(this.f);
               if (var10.e(
                     var2,
                     var4,
                     var6,
                     this.f,
                     var3 -> var10.x(var3.a(), var3.f(), var3.b(), List.of())
                        ? new aO(List.of(var3), List.of(R.ag(var3.a(), var3.f(), var3.b())))
                        : var10.n(var3, List.of(), var8)
                  )
                  != null) {
                  var11 = (-921195588) * -181196113 * 775828503 ^ -1550041089;
               } else {
                  var11 = Math.max(
                        1222772845 - 886882436 ^ -1707083333, -637300356
                     )
                     ^ -1349846952;
               }

               int var10000;
               switch (var11) {
                  case 1971939620:
                     var10000 = 0;
                     var11 = (1920314458 + (-1137001093) - (-1930759526))
                           / (10)
                        - (404485452);
                     break;
                  case 1971939621:
                     my.C(
                        100,
                        Long.parseUnsignedLong("l5b4t2412b8o", 32) ^ 762626661787184410L,
                        Long.parseUnsignedLong("7go87v1mu13h3", 32) ^ 8674223120869002795L,
                        Long.parseUnsignedLong("5s8m01aqf130r", 32) ^ 6783195140991257627L,
                        Long.parseUnsignedLong("393sb3li968n4", 32) ^ 3787398769999553253L
                     );
                  case 1971939619:
                  default:
                     var10000 = 1;
                     var11 = (1920314458 + -1137001093 - -1930759526) / 10
                        - 404485452;
               }

               while (true) {
                  switch (var11) {
                     case -562574893:
                        FreecamBridge.yaw(Float.intBitsToFloat(1073741824));
                        var11 = -1151090194 - (-14247263) - -618103762;
                        break;
                     case -562574892:
                     default:
                        return (boolean)var10000;
                  }
               }
         }
      }
   }

   public void c() {
      this.b.clear();
      this.c.clear();
      this.d.clear();
      this.e.clear();
   }

   public boolean d(double var1) {
      int var3 = 1016083920;
      var3 = uU.cj(var3, -1138478997);

      while (true) {
         switch (var3) {
            case -1387517993:
               this.f = var1;
               this.c.clear();
               this.d.clear();
               return (boolean)(1);
            case -1387517992:
            default:
               if (Double.compare(this.f, var1) == 0) {
                  var3 = 644108819;
                  var3 = uU.ci(var3, 1363733624);
               } else {
                  var3 = (-1803374965 + (-404212248)) / (14) + (-1536616570);
               }
               break;
            case -1387517991:
               return (boolean)((int)-1609013307L ^ true);
            case -1387517990:
               return (boolean)((int)-409251154L ^ true);
         }
      }
   }

   public aO e(double var1, double var3, double var5, double var7, Function<dL, aO> var9) {
      return this.i(var1, var3, var5, var7, var9, List.of());
   }

   public boolean f(double var1, double var3, double var5, List<Box> var7, double var8) {
      int var10 = 1968176191;
      var10 = uU.ah(var10, 1981559242);

      while (true) {
         int var10000;
         switch (var10) {
            case -1830766614:
               var10000 = 1;
               var10 = Math.max(-1481884697, 1029100082) - (319379457);
               break;
            case -1830766613:
               return (boolean)((int)311601323L ^ true);
            case -1830766612:
               if (!this.B(R.ag(var1, var3, var5), var7)) {
                  var10 = -1874185107;
                  var10 = uU.ae(var10, -1352497692);
               } else {
                  var10 = 493643541;
                  var10 = uU.ad(var10, 1122574961);
               }
               continue;
            case -1830766611:
               if (this.u(var1, var3, var5, var1, var3, var5, Double.longBitsToDouble(Long.parseUnsignedLong("6te510d272hmc", 32) ^ 7978303775292081868L)) != null) {
                  var10 = 298666717;
                  var10 = uU.ac(var10, 1859401439);
               } else {
                  var10 = -1874185107;
                  var10 = uU.ab(var10, 1504209400);
               }
               continue;
            case -1830766610:
               var10000 = 0;
               var10 = Math.max(-1481884697, 1029100082) - (319379457);
               break;
            case -1830766609:
               return (boolean)(1);
            case -1830766608:
               if (this.x(var1, var3, var5, var7)) {
                  var10 = 1618875118;
                  var10 = uU.af(var10, 676039335);
               } else {
                  var10 = (-1019334251 ^ -42577632 ^ -1773656569) - (354389694);
               }
               continue;
            case -1830766607:
               FluidWork.active();
            case -1830766604:
               if (this.i(var1, var3, var5, this.f, var4 -> this.h(var4, var7, var8), var7) != null) {
                  var10 = -823742706;
                  var10 = uU.ag(var10, -1384651414);
               } else {
                  var10 = -131915860 + (982090601) + 1614025945;
               }
               continue;
            case -1830766606:
               if (Double.isFinite(var5)) {
                  var10 = -221401957 / 10 * (-1695499193)
                        - (1780561392)
                        + (1077971153)
                     ^ 334968257;
               } else {
                  var10 = ((-1874185107) - -714102750) * -1713140673 + -656528010;
               }
               continue;
            case -1830766605:
            default:
               if (Double.isFinite(var1)) {
                  var10 = (
                        1261073959 - 813874788 ^ 1136160549
                     )
                     - (-968941327);
               } else {
                  var10 = -1874185107;
                  var10 = uU.Z(var10, 1382121804);
               }
               continue;
            case -1830766603:
               if (Double.isFinite(var3)) {
                  var10 = -1367201806;
                  var10 = uU.aa(var10, -1175579275);
               } else {
                  var10 = ((-1874185107) - (-714102750)) * -1713140673
                     + -656528010;
               }
               continue;
         }

         while (true) {
            switch (var10) {
               case 709720625:
               default:
                  return (boolean)var10000;
               case 709720626:
                  eD.a();
                  var10 = -1040673467;
                  var10 = uU.Y(var10, 1043572783);
            }
         }
      }
   }

   public aO g(aO var1, double var2, double var4, double var6, double var8, List<Box> var10, double var11) {
      int var13 = (-1082479957)
         + (1676005730)
         + 1640586066
         + (1728039840)
         + 794580661;

      while (true) {
         switch (var13) {
            case 461765040:
               if (!var1.a(var10)) {
                  var13 = (-754843893) * -1974650665 - -554990719 + (-1347755275);
               } else {
                  var13 = 898352619 / 4 ^ 384239816;
               }
               break;
            case 461765041:
               return var1;
            case 461765042:
               return this.i(var2, var4, var6, var8, var4x -> this.h(var4x, var10, var11), var10);
            case 461765043:
               cU.a();
            case 461765044:
            default:
               if (var1 != null) {
                  var13 = 1653588087 + (1749590395) - (-1353553854);
               } else {
                  var13 = (898352619) / 4 ^ 384239816;
               }
         }
      }
   }

   private aO h(dL var1, List<Box> var2, double var3) {
      label34: {
         rP var5;
         aO var6;
         int var12;
         var12 = -1144899527;
         var12 = uU.ce(var12, -172764750);
         label27:
         switch (var12) {
            case 250216027:
            default:
               var5 = new rP(var1, List.copyOf(var2), var3);
               if (this.d.containsKey(var5)) {
                  var12 = 78937580
                     - 1392320287
                     - 929516177
                     - (1273884660)
                     + 1539904089;
               } else {
                  var12 = -1908976377;
                  var12 = uU.cc(var12, -1039301938);
               }

               switch (var12) {
                  case -1976879456:
                     var6 = this.n(var1, var2, var3);
                     if (this.d.size() >= 256) {
                        var12 = 2066473704;
                        var12 = uU.cd(var12, -983130715);
                     } else {
                        var12 = (711604931) * (1724996951) + (-1597667026);
                     }
                     break label27;
                  case -1976879455:
                  default:
                     return this.d.get(var5);
                  case -1976879454:
                     return null;
               }
            case 250216028:
               break label34;
         }

         label33:
         while (true) {
            switch (var12) {
               case 1298880625:
               default:
                  this.d.clear();
                  var12 = (711604931) * 1724996951 + -1597667026;
                  break;
               case 1298880626:
                  break label33;
               case 1298880627:
                  this.d.put(var5, var6);
                  return var6;
            }
         }
      }

      tm.s((boolean)(1), (boolean)(0));
      return null;
   }

   private aO i(double var1, double var3, double var5, double var7, Function<dL, aO> var9, List<Box> var10) {
      int var22 = (455607069) - (258716212) + 643979550;

      while (true) {
         switch (var22) {
            case 840870407:
            default:
               if (Double.isFinite(var1)) {
                  var22 = -1421306893;
                  var22 = uU.b(var22, -1841533277);
               } else {
                  var22 = (-1788314901) + (1697073146) + (-1487492068) - (1875363064);
               }
               break;
            case 840870408:
               if (Double.isFinite(var5)) {
                  var22 = 801504992;
                  var22 = uU.e(var22, -395899866);
               } else {
                  var22 = -1788314901 + (1697073146) + -1487492068 - (1875363064);
               }
               break;
            case 840870409:
               return null;
            case 840870410:
               if (Double.isFinite(var3)) {
                  var22 = -1752529890;
                  var22 = uU.d(var22, -568314753);
               } else {
                  var22 = -1788314901;
                  var22 = uU.c(var22, 1391604222);
               }
               break;
            case 840870411:
               ct.m(-1, 13);
               mD.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8fj05emf0lnjl", 32) ^ -4041974662844195211L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("14amb3ss7kknu", 32) ^ 1309081976656515838L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cghsk600qot0e", 32) ^ -4015077608870087666L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("116o8nrji3kbr", 32) ^ 5808245760438948219L)
               );
               var22 = 2142011489;
               var22 = uU.a(var22, 5066452);
               break;
            case 840870412:
               if (Double.isFinite(var7)) {
                  var22 = 1266545590;
                  var22 = uU.g(var22, 811897254);
               } else {
                  var22 = -1788314901;
                  var22 = uU.f(var22, -25314540);
               }
               break;
            case 840870413:
               if (var7 < Double.longBitsToDouble(Long.parseUnsignedLong("6ee43lh2upn66", 32) ^ 7437839560533138630L)) {
                  var22 = -1788314901;
                  var22 = uU.i(var22, -1288249138);
               } else {
                  var22 = -665135595;
                  var22 = uU.h(var22, -1833056138);
               }
               break;
            case 840870414:
               int var11 = (int)Math.floor(var1);
               int var12 = (int)Math.floor(var5);
               int var13 = 0;
               var22 = 1738513282;
               var22 = uU.j(var22, -1546545258);

               label171:
               while (true) {
                  double var10000;
                  switch (var22) {
                     case -196508825:
                     default:
                        if (var13 < 2) {
                           var22 = 744480482 / 8 + -289568882;
                        } else {
                           var22 = 645142382;
                           var22 = uU.k(var22, -824050798);
                        }
                        continue;
                     case -196508824:
                        sk.a();
                        tz.e(16, 0, Long.parseUnsignedLong("2819v16ts3sc9", 32) ^ 2595550071286264201L);
                     case -196508821:
                        return null;
                     case -196508823:
                        var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("7u7m7anbql1k4", 32) ^ 4659745347676181247L);
                        var22 = (-1697021478) - (769421059) + (29409982);
                        break;
                     case -196508822:
                        if (var13 == 0) {
                           var22 = Math.max(
                                 Math.max(1900084712 ^ 1688668638, -815044007),
                                 -733272939
                              )
                              ^ 1779972678
                              ^ -1950986983;
                        } else {
                           var22 = Math.max(
                                 Math.max((-468264860) + (960585197), 1268617910)
                                    ^ -758101655,
                                 2077740793
                              )
                              ^ -1885450859;
                        }
                        continue;
                     case -196508820:
                        var10000 = var7;
                        var22 = -1697021478;
                        var22 = uU.l(var22, 1911914148);
                  }

                  switch (var22) {
                     case 1857934741:
                     default:
                        double var14 = var10000;
                        ArrayList var16 = new ArrayList();
                        int var17 = -1;
                        var22 = Math.max((-1563840723) + 1677458158, -335820931)
                           ^ 360320078;

                        label168:
                        while (true) {
                           int var18;
                           switch (var22) {
                              case 331327060:
                                 var16.sort((var4, var5x) -> Double.compare(var4.c(var1, var5), var5x.c(var1, var5)));
                                 Iterator var23 = var16.iterator();
                                 var22 = Math.max(1366022894, 2111064236) + (-739462135);

                                 label159:
                                 while (true) {
                                    switch (var22) {
                                       case 1371602099:
                                          dL var24 = (dL)var23.next();
                                          if (var13 == 0) {
                                             var22 = 1861805483;
                                             var22 = uU.t(var22, 1185010349);
                                          } else {
                                             var22 = -533558879;
                                             var22 = uU.s(var22, 1302376695);
                                          }

                                          List var61;
                                          switch (var22) {
                                             case -112741473:
                                             default:
                                                var61 = this.y(var1, var3, var5, var24);
                                                var22 = 169010027;
                                                var22 = uU.u(var22, 1056028130);
                                                break;
                                             case -112741472:
                                                var61 = this.u(var1, var3, var5, var24.a(), var24.f(), var24.b(), var7);
                                                var22 = 169010027;
                                                var22 = uU.v(var22, 505297165);
                                                break;
                                             case -112741471:
                                                cv.a();
                                                vE.m(
                                                   2,
                                                   0,
                                                   1,
                                                   2,
                                                   100,
                                                   2,
                                                   1
                                                );
                                                return null;
                                          }

                                          switch (var22) {
                                             case -286130642:
                                             default:
                                                break;
                                             case -286130641:
                                                ow.e(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("cv45726k02aj5", 32) ^ 8102159423914453605L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("fh8i586t9013n", 32) ^ -4084125763466427273L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("5rlmqmanst6bq", 32) ^ 2150146333104576890L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("c1elk7d2glfbr", 32) ^ -9170819524532191877L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("fhqoudndh8fah", 32) ^ 5123722458239876433L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("6gco716hq4jke", 32) ^ -6327831213450834290L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("bfngjeu8mqhle", 32) ^ 589430005494007470L),
                                                   (boolean)((int)1355995886L ^ true),
                                                   1.0,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("6sq2ur4duf3fp", 32) ^ -3343818436753519111L),
                                                   (boolean)((int)-794781308L ^ true)
                                                );
                                          }

                                          List var19 = var61;
                                          if (var19 == null) {
                                             var22 = 1366022894;
                                             var22 = uU.w(var22, 1291438573);
                                             break;
                                          } else {
                                             var22 = (1593128111) - 2045753013 - 1782383453;

                                             while (true) {
                                                switch (var22) {
                                                   case 2059958941:
                                                   default:
                                                      if (var19.stream().anyMatch(var1x -> R.ai(var1x, var10))) {
                                                         var22 = Math.max(
                                                               Math.max(
                                                                  2003136895 - -789029079,
                                                                  1239955583
                                                               ),
                                                               -644145125
                                                            )
                                                            + (820003359);
                                                      } else {
                                                         var22 = Math.max(
                                                               Math.max(
                                                                  Math.max(-1534169072, -1934208511),
                                                                  947796862
                                                               ),
                                                               569785695
                                                            )
                                                            + 1112162081;
                                                      }
                                                      break;
                                                   case 2059958943:
                                                      aO var20 = (aO)var9.apply(var24);
                                                      if (var20 == null) {
                                                         var22 = 1366022894;
                                                         var22 = uU.x(var22, 1771412556);
                                                         continue label159;
                                                      }

                                                      var22 = -1916775206;
                                                      var22 = uU.y(var22, -1419160979);

                                                      while (true) {
                                                         switch (var22) {
                                                            case 762926991:
                                                               var22 = Math.max(1366022894, 2111064236) + -739462135;
                                                               continue label159;
                                                            case 762926992:
                                                               throw null;
                                                            case 762926993:
                                                            default:
                                                               if (var20.a(var10)) {
                                                                  var22 = 518043496;
                                                                  var22 = uU.z(var22, 1700750035);
                                                               } else {
                                                                  var22 = (
                                                                           (1931520977)
                                                                              + (-1559099081)
                                                                              - -655210337
                                                                        )
                                                                        / (16)
                                                                     + 698699980;
                                                               }
                                                               break;
                                                            case 762926994:
                                                               ArrayList var21 = new ArrayList(var19);
                                                               var21.addAll(var20.f());
                                                               return new aO(var20.e(), List.copyOf(var21));
                                                         }
                                                      }
                                                   case 2059958944:
                                                      vK.i(
                                                         6,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9pl8u76anp6ob", 32) ^ -7145772001083483381L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("eahree7p8vkq0", 32) ^ -6529253599077215424L)
                                                      );
                                                   case 2059958942:
                                                      var22 = Math.max(1366022894, 2111064236)
                                                         + (-739462135);
                                                      continue label159;
                                                }
                                             }
                                          }
                                       case 1371602100:
                                          var13++;
                                          var22 = 1738513282;
                                          var22 = uU.A(var22, -1807957758);
                                          continue label171;
                                       case 1371602101:
                                       default:
                                          if (var23.hasNext()) {
                                             var22 = Math.max(402018464 - (-401973202), -602971681)
                                                   / (11)
                                                   * (1331965173)
                                                + -177548768;
                                          } else {
                                             var22 = -154709576;
                                             var22 = uU.r(var22, 1165189274);
                                          }
                                          break;
                                       case 1371602102:
                                          gp.h(-1, 15);
                                          var22 = Math.max(-1313285647, -200548364) ^ -1007522915;
                                    }
                                 }
                              case 331327061:
                              default:
                                 if (var17 <= 1) {
                                    var22 = Math.max(379501685, 1620943409) ^ 1931609190;
                                 } else {
                                    var22 = -1561882505;
                                    var22 = uU.m(var22, 1837678630);
                                 }
                                 continue;
                              case 331327062:
                                 ly.F(Double.longBitsToDouble(Long.parseUnsignedLong("auiuba0pu1rcv", 32) ^ -1219689003735781985L));
                                 gn.a();
                                 var22 = 314607200 * 412963159 ^ 1740396408;
                                 continue;
                              case 331327063:
                                 var18 = -1;
                                 var22 = Math.max(1296254865 ^ 917834567, 2111932810)
                                       * (1652901155)
                                    + (1153468795);
                           }

                           while (true) {
                              switch (var22) {
                                 case -1923446439:
                                 default:
                                    if (var18 <= 1) {
                                       var22 = 2066703287 + (-1609393556) - (-1914211130);
                                    } else {
                                       var22 = (1249826508) / 12 + -2027598645;
                                    }
                                    break;
                                 case -1923446437:
                                    ct.n(0, -1, 2);
                                 case -1923446438:
                                    var16.addAll(this.l(var11 + var17, var12 + var18, var3 - var14, var3 + var14));
                                    var22 = 8581756;
                                    var22 = uU.o(var22, -1587848127);
                                    break;
                                 case -1923446436:
                                    var17++;
                                    var22 = -1563840723;
                                    var22 = uU.q(var22, -1606628188);
                                    continue label168;
                                 case -1923446435:
                                    if (Math.hypot(
                                          var11 + var17 + Double.longBitsToDouble(Long.parseUnsignedLong("f5m63eq4pdk0m", 32) ^ -3658959783356608490L) - var1,
                                          var12 + var18 + Double.longBitsToDouble(Long.parseUnsignedLong("3lfa8d7r2e2p6", 32) ^ 386544762962250534L) - var5
                                       )
                                       > Double.longBitsToDouble(Long.parseUnsignedLong("2a4oqq4094e5e", 32) ^ 1944847741242072776L)) {
                                       var22 = 1057534925 * 593466697 * -1557996995
                                          ^ -60034370;
                                    } else {
                                       var22 = (-1639323562 * -141706581 ^ -1063066136)
                                             * 331564581
                                          - (849350888);
                                    }
                                    break;
                                 case -1923446434:
                                    var18++;
                                    var22 = 1296254865;
                                    var22 = uU.p(var22, 137884920);
                                    break;
                                 case -1923446433:
                                    var22 = 8581756;
                                    var22 = uU.n(var22, -504688579);
                              }
                           }
                        }
                     case 1857934742:
                        rY.a();
                        return null;
                  }
               }
         }
      }
   }

   private boolean j(String var1) {
      this.g = var1;
      return (boolean)(0);
   }

   public boolean k(dL var1, dL var2, List<Box> var3, double var4) {
      int var16 = -939628631;
      var16 = uU.df(var16, 319223984);

      while (true) {
         switch (var16) {
            case -555183225:
               return this.j("no-scaffold");
            case -555183224:
               if (var3 != null) {
                  var16 = -1146191724;
                  var16 = uU.cJ(var16, -1470060369);
               } else {
                  var16 = ((-1840189815) + -1967304933 + (-1044719697)) / 2
                     + -629643452
                     - -353083801;
               }
               break;
            case -555183223:
               if (var2 != null) {
                  var16 = -1873039928;
                  var16 = uU.cI(var16, 2103452575);
               } else {
                  var16 = -1840189815;
                  var16 = uU.cH(var16, -1309442438);
               }
               break;
            case -555183222:
            default:
               this.g = "";
               if (var1 != null) {
                  var16 = Math.max(185558615, -1681514271) - 740741838;
               } else {
                  var16 = -1840189815;
                  var16 = uU.cG(var16, 978886399);
               }
               break;
            case -555183221:
               int var6 = Math.abs(var1.e() - var2.e()) + Math.abs(var1.g() - var2.g());
               double var7 = var2.f() - var1.f();
               if (Double.isFinite(var7)) {
                  var16 = -334449407 + (1695228068) + 1741058157;
               } else {
                  var16 = 948186988;
                  var16 = uU.cK(var16, -672857328);
               }

               while (true) {
                  switch (var16) {
                     case -1193130481:
                        if (var6 == 0) {
                           var16 = 1158912137;
                           var16 = uU.cO(var16, 953747269);
                        } else {
                           var16 = -794172795;
                           var16 = uU.cN(var16, 481766910);
                        }
                        break;
                     case -1193130480:
                        return this.j("from-surface");
                     case -1193130479:
                        tM.f(
                           2,
                           -8,
                           -1,
                           9,
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("9k45ajk322p3q", 32) ^ -2733497382424451974L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2uujpk79qhqir", 32) ^ 1196402386968046171L)
                        );
                     case -1193130476:
                        if (var7 <= Double.longBitsToDouble(Long.parseUnsignedLong("a7qd7ucgdu7i1", 32) ^ -7129937877982742864L)) {
                           var16 = 948186988;
                           var16 = uU.cQ(var16, 1103618024);
                        } else {
                           var16 = -794172795;
                           var16 = uU.cP(var16, -1874930516);
                        }
                        break;
                     case -1193130478:
                     default:
                        if (!(var7 < Double.longBitsToDouble(Long.parseUnsignedLong("7b46ipqr0k2kj", 32) ^ -3786354677886918046L))) {
                           var16 = -18600964;
                           var16 = uU.cL(var16, -949190133);
                        } else {
                           var16 = (948186988 + 687037101) / 4 + (-2088039953)
                              ^ 587901536;
                        }
                        break;
                     case -1193130477:
                        if (var6 <= (1)) {
                           var16 = 805860978 * -1140852207 - -51975293;
                        } else {
                           var16 = (948186988 + 687037101) / 4 + -2088039953
                              ^ 587901536;
                        }
                        break;
                     case -1193130475:
                        return this.j("rise");
                     case -1193130474:
                        if (!this.l(var1.e(), var1.g(), var1.f(), var1.f()).contains(var1)) {
                           var16 = (-311494474 + (599344104)) / 9
                              ^ -1190510420;
                        } else {
                           var16 = 760591463 + (1551866713) ^ 825690583;
                        }
                        break;
                     case -1193130473:
                        BlockPos var9 = var2.d().down().toImmutable();
                        dw var10 = new dw(var9, List.copyOf(var3));
                        bJ var11 = this.e.get(var10);
                        if (var11 == null) {
                           var16 = (-546908945) / 6 + 501035249 + 66530585;
                        } else {
                           var16 = (1237545711) - (-137036403) - (547679770)
                              ^ 757860034;
                        }

                        label144:
                        while (true) {
                           Box var14;
                           Box var15;
                           switch (var16) {
                              case 476414339:
                                 var11 = new bJ(var3x -> var3x.equals(var9) ? new ii(var10.b(), var10.b()) : this.a.cell(var3x));
                                 this.e.put(var10, var11);
                                 var16 = 1237545711;
                                 var16 = uU.cT(var16, -538354574);
                                 continue;
                              case 476414340:
                                 return this.j("transition");
                              case 476414341:
                                 return (boolean)((int)-894720238L ^ true);
                              case 476414342:
                                 if (var6 == 0) {
                                    var16 = -1637210090;
                                    var16 = uU.cX(var16, -660189421);
                                 } else {
                                    var16 = 616049790;
                                    var16 = uU.cW(var16, 549807061);
                                 }
                                 continue;
                              case 476414343:
                                 hU.d(7, 0);
                                 var16 = -381954887;
                                 var16 = uU.cE(var16, -1188142242);
                                 continue;
                              case 476414344:
                              default:
                                 if (this.e.size() >= (256)) {
                                    var16 = 90218701;
                                    var16 = uU.cR(var16, -1420171288);
                                 } else {
                                    var16 = Math.max(-1974242653, -1398403357) ^ -1329361056;
                                 }
                                 continue;
                              case 476414345:
                                 this.e.clear();
                                 var16 = -1974242653;
                                 var16 = uU.cS(var16, 1314964350);
                                 continue;
                              case 476414346:
                                 var11.d(this.f);
                                 if (!var11.l(var2.e(), var2.g(), var2.f(), var2.f()).contains(var2)) {
                                    var16 = 1891863728;
                                    var16 = uU.cV(var16, 25301591);
                                 } else {
                                    var16 = -625828483;
                                    var16 = uU.cU(var16, 1189617052);
                                 }
                                 continue;
                              case 476414347:
                                 return this.j("landing-surface");
                              case 476414348:
                                 if (var7 > Double.longBitsToDouble(Long.parseUnsignedLong("1rpdd6shrvi2t", 32) ^ 2456059650913930287L)) {
                                    var16 = -1294292806;
                                    var16 = uU.da(var16, 186246856);
                                 } else {
                                    var16 = Math.max(-1365725094 * (-89053109), -771779220)
                                       ^ -1662935494
                                       ^ 1409787369;
                                 }
                                 continue;
                              case 476414349:
                                 if (var11.q(var1, var2, List.of()) == null) {
                                    var16 = (-990482282 + 1603670537) * -604498491
                                       ^ 700059359;
                                 } else {
                                    var16 = (1388767529 / (6) ^ 872657729)
                                       - 493019458;
                                 }
                                 continue;
                              case 476414350:
                                 double var17 = var1.f() + Double.longBitsToDouble(Long.parseUnsignedLong("cp8l4vc3haipg", 32) ^ -912360476433364176L);
                                 var14 = R.ag(var1.a(), var17, var1.b());
                                 var15 = R.ag(var2.a(), var17, var2.b());
                                 if (var11.B(R.ah(R.ag(var1.a(), var1.f(), var1.b()), var14), List.of())) {
                                    var16 = 347620542 * (986007205) * (-1452751855)
                                       ^ 1954784470;
                                 } else {
                                    var16 = -1813602259;
                                    var16 = uU.db(var16, 1839946778);
                                 }
                                 break;
                              case 476414351:
                                 Box var12 = R.ah(
                                    R.ag(var1.a(), var1.f(), var1.b()),
                                    R.ag(var1.a(), var1.f() + Double.longBitsToDouble(Long.parseUnsignedLong("908u3d0c39v48", 32) ^ -5775933145229230968L), var1.b())
                                 );
                                 if (!this.B(var12, List.of())) {
                                    var16 = 203463513;
                                    var16 = uU.cY(var16, -842213446);
                                 } else {
                                    var16 = Math.max(
                                          (-795047207) / (10)
                                             + 1063961379
                                             + (1750778264),
                                          1655144764
                                       )
                                       - (-614261657);
                                 }

                                 switch (var16) {
                                    case -2025560877:
                                       ev.f(
                                          (boolean)(1),
                                          12,
                                          0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("65grs6s2fs9lv", 32) ^ 6715848045088351935L),
                                          0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("7q5j5tfg1t600", 32) ^ 4409699048900958208L),
                                          2
                                       );
                                       PathManagerFactory.isPathing();
                                       return (boolean)(1);
                                    case -2025560876:
                                    default:
                                       return this.j("pillar-jump");
                                    case -2025560875:
                                       var16 = 1388767529;
                                       var16 = uU.cZ(var16, 267673492);
                                       continue;
                                 }
                           }

                           while (true) {
                              switch (var16) {
                                 case 679437568:
                                 default:
                                    if (var11.B(R.ah(var14, var15), List.of())) {
                                       var16 = 991310482;
                                       var16 = uU.dd(var16, -1799170862);
                                    } else {
                                       var16 = -1813602259;
                                       var16 = uU.dc(var16, -1306108769);
                                    }
                                    break;
                                 case 679437569:
                                    if (!var11.B(R.ah(R.ag(var2.a(), var2.f(), var2.b()), var15), List.of())) {
                                       var16 = Math.max(-1813602259, 957241194)
                                          - (-897846425)
                                          - (-1884708656)
                                          + (-666851900)
                                          - (-1901460491);
                                    } else {
                                       var16 = 1407671376;
                                       var16 = uU.de(var16, -1616038706);
                                    }
                                    break;
                                 case 679437570:
                                    return this.j("tall-jump");
                                 case 679437571:
                                    var16 = (1388767529 / 6 ^ 872657729)
                                       - 493019458;
                                    continue label144;
                                 case 679437572:
                                    my.r(
                                       127,
                                       Long.parseUnsignedLong("cif3fpmsjn7t3", 32) ^ -3946156244116725789L,
                                       Long.parseUnsignedLong("386lc7ufbchk3", 32) ^ 3754502628612392578L,
                                       Long.parseUnsignedLong("7ra6ofkrpicl7", 32) ^ 9054725083143680677L,
                                       Long.parseUnsignedLong("c8i0r77isj8tk", 32) ^ 4303159508470225999L
                                    );
                                    hF.a();
                                    var16 = -254903618;
                                    var16 = uU.cF(var16, -327610417);
                              }
                           }
                        }
                     case -1193130472:
                        if (!(var7 > Double.longBitsToDouble(Long.parseUnsignedLong("cc0tecs4tvtt3", 32) ^ -434687053871631407L))) {
                           var16 = 2057632865;
                           var16 = uU.cM(var16, 7450435);
                        } else {
                           var16 = (948186988 + (687037101)) / (4)
                                 + (-2088039953)
                              ^ 587901536;
                        }
                  }
               }
            case -555183220:
               bi.z(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1120403456));
               cg.c(100);
            case -555183219:
               if (var3.isEmpty()) {
                  var16 = (-1840189815 + (-1967304933) + -1044719697)
                        / (2)
                     + -629643452
                     - (-353083801);
               } else {
                  var16 = ((308950738) - -632638975) / (16) / 2
                     + (-584607899);
               }
         }
      }
   }

   public List<dL> l(int var1, int var2, double var3, double var5) {
      int var10 = -1128491968;
      var10 = uU.X(var10, -693847125);
      dR var7;
      List var9;
      switch (var10) {
         case -315856770:
            lo.C(-6);
            ed.q(Float.intBitsToFloat(-1082130432), Double.longBitsToDouble(Long.parseUnsignedLong("dg4qm7vb97vko", 32) ^ -1732946599424557416L));
            return null;
         case -315856769:
         default:
            var7 = new dR(var1, var2, var3, var5);
            List var8 = this.b.get(var7);
            if (var8 != null) {
               var10 = 1225880541;
               var10 = uU.V(var10, 680797151);
            } else {
               var10 = 1211123131 + -2111488748 + -1261183811;
            }

            switch (var10) {
               case 2133417868:
                  var9 = this.m(var1, var2, var3, var5);
                  if (this.b.size() >= 4096) {
                     var10 = 612043272;
                     var10 = uU.W(var10, -602847117);
                  } else {
                     var10 = (733509865 + -931443756 ^ -1752709318)
                        - (1505249486);
                  }
                  break;
               case 2133417869:
                  AutoReconnectBridge.lastServer();
                  AutoTotemContract.ownsPriority();
                  return null;
               case 2133417870:
               default:
                  return var8;
            }
      }

      while (true) {
         switch (var10) {
            case 167492279:
               ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("72hovvnlker0c", 32) ^ -3551334605723833332L));
               return null;
            case 167492280:
            default:
               this.b.clear();
               var10 = ((733509865) + (-931443756) ^ -1752709318) - (1505249486);
               break;
            case 167492281:
               this.b.put(var7, var9);
               return var9;
         }
      }
   }

   private List<dL> m(int var1, int var2, double var3, double var5) {
      int var17 = ((-1387011218) - 1113820862 ^ 359572610) + (1090895399) + (576199907);
      List var7;
      switch (var17) {
         case -486749381:
            throw null;
         case -486749380:
         default:
            var7 = this.A(
               var1 + Double.longBitsToDouble(Long.parseUnsignedLong("fovesmeh9oo6b", 32) ^ -4351079000884617013L) - 0.16,
               var2
                  + Double.longBitsToDouble(Long.parseUnsignedLong("8act39g6h23fr", 32) ^ -4984460815536943621L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("ajq01eu2kvm8r", 32) ^ -7625584181600203424L),
               var1
                  + Double.longBitsToDouble(Long.parseUnsignedLong("7ttbcur9p1di7", 32) ^ 4689774394343470663L)
                  + Double.longBitsToDouble(Long.parseUnsignedLong("229u3f2mge9op", 32) ^ 2225826711569249122L),
               var2
                  + Double.longBitsToDouble(Long.parseUnsignedLong("1a57qk21ic66s", 32) ^ 3095374411212396764L)
                  + Double.longBitsToDouble(Long.parseUnsignedLong("fgloo78s30ntc", 32) ^ -4065797343706985513L),
               var3,
               var5
            );
            if (var7 == null) {
               var17 = -1345066050;
               var17 = uU.eN(var17, -152810081);
            } else {
               var17 = -209406913;
               var17 = uU.eM(var17, -928403490);
            }
      }

      while (true) {
         switch (var17) {
            case 1595932250:
               TreeSet var18 = new TreeSet();
               Iterator var19 = var7.iterator();
               var17 = (1486211106) - 1742981039 - 2073705070 ^ -1903463797;

               label224:
               while (true) {
                  Box var22;
                  switch (var17) {
                     case -73616243:
                        var22 = (Box)var19.next();
                        if (var22.maxY >= var3 - Double.longBitsToDouble(Long.parseUnsignedLong("55jngh5pmj8l5", 32) ^ 7794051163129301588L)) {
                           var17 = 287830727;
                           var17 = uU.eW(var17, 1653967117);
                        } else {
                           var17 = 2139740214;
                           var17 = uU.eV(var17, 1503392710);
                        }
                        break;
                     case -73616242:
                     default:
                        if (var19.hasNext()) {
                           var17 = -897860551;
                           var17 = uU.eU(var17, -659359899);
                        } else {
                           var17 = 1093683579;
                           var17 = uU.eT(var17, 592914933);
                        }
                        continue;
                     case -73616241:
                        as.D(0, 2, 1);
                        var17 = ((-541094928) * 434514865 ^ -2070254177) * 1081853655
                              - 1424232686
                           ^ 1811094096;
                        continue;
                     case -73616240:
                        ArrayList var20 = new ArrayList();
                        Iterator var21 = var18.iterator();
                        var17 = 1460252937;
                        var17 = uU.eZ(var17, 1923245313);

                        label216:
                        while (true) {
                           double var23;
                           dL var24;
                           switch (var17) {
                              case 346045700:
                                 return var20;
                              case 346045701:
                              default:
                                 if (var21.hasNext()) {
                                    var17 = 1758368680;
                                    var17 = uU.fa(var17, -600272017);
                                 } else {
                                    var17 = (-885227841 - (-35447043) + (2123365575))
                                          / 6
                                       - -133781571;
                                 }
                                 continue;
                              case 346045702:
                                 var23 = (Double)var21.next();
                                 var24 = new dL(var1, var23, var2);
                                 if (!D(
                                    var7,
                                    var1
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("bv6ogidu96584", 32) ^ -9188732389083114236L)
                                       - Double.longBitsToDouble(Long.parseUnsignedLong("5rk1nmqh54tgg", 32) ^ 7067358755167167083L),
                                    var2
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("7u0u73br4frd0", 32) ^ 4675799756755692960L)
                                       - Double.longBitsToDouble(Long.parseUnsignedLong("8qt9pp3cjsjvm", 32) ^ -5570597418047612019L),
                                    var1 + Double.longBitsToDouble(Long.parseUnsignedLong("7tr0a42bltkk9", 32) ^ 4687132447280648841L) + 0.16,
                                    var2
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("4mor79d1mjgp6", 32) ^ 8395667703299949350L)
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("c6pahtdc0m0ql", 32) ^ -242865582420715730L),
                                    var23
                                 )) {
                                    var17 = -1153182309;
                                    var17 = uU.fb(var17, -357596933);
                                 } else {
                                    var17 = (-763122588 + -376431303 ^ 648598726)
                                       - (340885605);
                                 }
                                 break;
                              case 346045703:
                                 return pt.a();
                           }

                           int var10000;
                           label213:
                           while (true) {
                              switch (var17) {
                                 case -2039898892:
                                    var10000 = 0;
                                    var17 = 720674518;
                                    var17 = uU.ff(var17, -1316065561);
                                    break label213;
                                 case -2039898891:
                                    fK.values();
                                    var17 = (Math.max(76459263, -2116286340) + 842919760)
                                          / 13
                                       - 828735828;
                                    break;
                                 case -2039898890:
                                    var10000 = 1;
                                    var17 = 720674518;
                                    var17 = uU.fe(var17, 1889982537);
                                    break label213;
                                 case -2039898889:
                                 default:
                                    if (D(
                                       var7,
                                       var1 + Double.longBitsToDouble(Long.parseUnsignedLong("4akfhada6sv27", 32) ^ 8830953753862545518L),
                                       var2 + Double.longBitsToDouble(Long.parseUnsignedLong("2nmkdf0r8oppn", 32) ^ 1443022759721646878L),
                                       var1 + Double.longBitsToDouble(Long.parseUnsignedLong("cvbb9v3fpbi8a", 32) ^ -1131385929753323290L),
                                       var2 + Double.longBitsToDouble(Long.parseUnsignedLong("16vq11lupdebi", 32) ^ 3215194686745405598L),
                                       var23
                                    )) {
                                       var17 = -763122588;
                                       var17 = uU.fd(var17, -1168941615);
                                    } else {
                                       var17 = -1642909915;
                                       var17 = uU.fc(var17, 368470966);
                                    }
                              }
                           }

                           while (true) {
                              switch (var17) {
                                 case 409099000:
                                 default:
                                    int var25 = var10000;
                                    int var15 = 0;
                                    var17 = 48595588;
                                    var17 = uU.fg(var17, -1305579653);

                                    label204:
                                    while (true) {
                                       double var10001;
                                       switch (var17) {
                                          case 718066607:
                                             var17 = 1460252937 / 14 - -241741920;
                                             continue label216;
                                          case 718066608:
                                             lZ.k(
                                                2,
                                                1,
                                                1,
                                                3,
                                                10,
                                                -1,
                                                -1,
                                                1,
                                                0
                                             );
                                             tZ.a();
                                             var17 = 20775896;
                                             var17 = uU.eL(var17, -604965201);
                                             continue;
                                          case 718066609:
                                             if (this.B(R.ag(var24.a(), var23, var24.b()), List.of())) {
                                                var17 = -1515137443;
                                                var17 = uU.eK(var17, 1194953754);
                                             } else {
                                                var17 = (-253764624) - 582949911 ^ -454267786;
                                             }
                                             continue;
                                          case 718066610:
                                             var20.add(var24);
                                             var17 = (-253764624) - 582949911 ^ -454267786;
                                             continue;
                                          case 718066611:
                                             if (var25 != 0) {
                                                var17 = (704602194 + (765751256)) * 1541599871 + 581753563;
                                             } else {
                                                var17 = -253764624;
                                                var17 = uU.eJ(var17, -759467045);
                                             }
                                             continue;
                                          case 718066612:
                                          default:
                                             if (var15 < (4)) {
                                                var17 = -379951062;
                                                var17 = uU.fi(var17, 1430834014);
                                             } else {
                                                var17 = -1743925708;
                                                var17 = uU.fh(var17, 256551959);
                                             }
                                             continue;
                                          case 718066613:
                                             if (var25 == 0) {
                                                var17 = 749963854 ^ -1346117905 ^ -1447262441;
                                             } else {
                                                var17 = -1743925708;
                                                var17 = uU.fj(var17, -1638463954);
                                             }
                                             continue;
                                          case 718066614:
                                             var10001 = var1;
                                             if (var15 == 3) {
                                                var17 = (1975281480 - 830051671)
                                                      * (-428537107)
                                                      * (-1881168613)
                                                   ^ 1020991937
                                                   ^ -485540689;
                                             } else {
                                                var17 = -2028440038;
                                                var17 = uU.fk(var17, 1760661972);
                                             }
                                       }

                                       double var10002;
                                       label201:
                                       while (true) {
                                          switch (var17) {
                                             case -1823427744:
                                                qD.values();
                                                br.f(-6, (boolean)((int)-1987574972L ^ true));
                                                var17 = Math.max(
                                                      (-80593883) - (-393978709), 193204888
                                                   )
                                                   ^ 1741310448;
                                                break;
                                             case -1823427743:
                                             default:
                                                var10002 = Double.longBitsToDouble(Long.parseUnsignedLong("a0v1k5au2h49g", 32) ^ -6945619167162101456L);
                                                var17 = (-1264335268 * (1079997687) ^ -1146974690)
                                                      * -1051584401
                                                   - (48910558);
                                                break label201;
                                             case -1823427742:
                                                var10002 = Double.longBitsToDouble(Long.parseUnsignedLong("9du4ut1t0qtp6", 32) ^ -6255210221710020932L);
                                                var17 = -1264335268;
                                                var17 = uU.fl(var17, -166038811);
                                                break label201;
                                          }
                                       }

                                       while (true) {
                                          double var10003;
                                          switch (var17) {
                                             case 364519846:
                                                var10003 = Double.longBitsToDouble(Long.parseUnsignedLong("6bpbe5419ldrf", 32) ^ 6497840700275764981L);
                                                var17 = 1702382114;
                                                var17 = uU.fn(var17, 724363623);
                                                break;
                                             case 364519847:
                                                var10003 = Double.longBitsToDouble(Long.parseUnsignedLong("fn72b56ttoe3f", 32) ^ -4288470102546040721L);
                                                var17 = (1702382114) * 772076343 + -1597874012;
                                                break;
                                             case 364519848:
                                             default:
                                                var10001 += var10002;
                                                var10002 = var2;
                                                if (var15 == 1) {
                                                   var17 = (
                                                         (
                                                                  Math.max(502061799, 450550920)
                                                                     ^ -395167567
                                                               )
                                                               / 3
                                                            ^ 718838350
                                                      )
                                                      - (-1063735403);
                                                } else {
                                                   var17 = -1763986195;
                                                   var17 = uU.fm(var17, 1704535523);
                                                }
                                                continue;
                                             case 364519849:
                                                throw null;
                                          }

                                          double var10004;
                                          label193:
                                          while (true) {
                                             switch (var17) {
                                                case -528444430:
                                                default:
                                                   var10002 += var10003;
                                                   var10003 = var1;
                                                   if (var15 == 2) {
                                                      var17 = ((-8399964) - (586535395))
                                                               / 10
                                                               / (14)
                                                            + (-1280354344)
                                                         ^ 1408111587;
                                                   } else {
                                                      var17 = (
                                                               Math.max(
                                                                     Math.max(-1204108867, 249387842),
                                                                     1158810167
                                                                  )
                                                                  ^ 397171252
                                                            )
                                                            / (11)
                                                         + -654644794;
                                                   }
                                                   break;
                                                case -528444429:
                                                   gT.j(
                                                      -1,
                                                      1,
                                                      1,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("e7qfhuqs9imui", 32) ^ -6635506533992408110L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("9csiaplefutt4", 32) ^ -6232336688438347868L)
                                                   );
                                                case -528444428:
                                                   var10004 = Double.longBitsToDouble(Long.parseUnsignedLong("da8cf915sv8p3", 32) ^ -1528946983059440967L);
                                                   var17 = -234457181;
                                                   var17 = uU.fo(var17, 1013986604);
                                                   break label193;
                                                case -528444427:
                                                   var10004 = Double.longBitsToDouble(Long.parseUnsignedLong("3ka5nlbe0ljug", 32) ^ 416784909995790288L);
                                                   var17 = -234457181
                                                      + 1812807519
                                                      + 1087408968
                                                      - (-319405926)
                                                      - (1999218746)
                                                      + -568384222;
                                                   break label193;
                                             }
                                          }

                                          while (true) {
                                             double var10005;
                                             switch (var17) {
                                                case 417562262:
                                                   var10005 = Double.longBitsToDouble(Long.parseUnsignedLong("c6i7l5ua6fsic", 32) ^ -242793375726670890L);
                                                   var17 = -168979024;
                                                   var17 = uU.fr(var17, 1193546642);
                                                   break;
                                                case 417562263:
                                                   var10005 = Double.longBitsToDouble(Long.parseUnsignedLong("an0b5djj6jf1u", 32) ^ -7754805564958720962L);
                                                   var17 = 628392314 / 5
                                                      - -473092893;
                                                   break;
                                                case 417562264:
                                                default:
                                                   var10003 += var10004;
                                                   var10004 = var2;
                                                   if (var15 == 0) {
                                                      var17 = 1266332854;
                                                      var17 = uU.fq(var17, -1932570351);
                                                   } else {
                                                      var17 = -329676552;
                                                      var17 = uU.fp(var17, -1793554171);
                                                   }
                                                   continue;
                                                case 417562265:
                                                   return gA.a();
                                             }

                                             switch (var17) {
                                                case 598771355:
                                                default:
                                                   var25 = D(var7, var10001, var10002, var10003, var10004 + var10005, var23);
                                                   var15++;
                                                   var17 = 48595588;
                                                   var17 = uU.fs(var17, 1516991141);
                                                   continue label204;
                                                case 598771356:
                                                   throw null;
                                             }
                                          }
                                       }
                                    }
                                 case 409099001:
                                    ly.I(
                                       0,
                                       -1,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4pf7gdjtolrbe", 32) ^ 917872774944058734L)
                                    );
                                    oh.d(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2772h4ksfpi5l", 32) ^ 2566015108006070453L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("e2pk2jnksudfa", 32) ^ -2407593336038803990L)
                                    );
                                    var17 = -773860957;
                                    var17 = uU.eI(var17, 1272493351);
                              }
                           }
                        }
                  }

                  while (true) {
                     switch (var17) {
                        case 1998025657:
                           var17 = 1486211106;
                           var17 = uU.eY(var17, -2017218701);
                           continue label224;
                        case 1998025658:
                           throw null;
                        case 1998025659:
                           var18.add(var22.maxY);
                           var17 = Math.max(2139740214, 2006080992)
                              - 1251531550
                              - (-1109816993);
                           break;
                        case 1998025660:
                        default:
                           if (var22.maxY <= var5 + Double.longBitsToDouble(Long.parseUnsignedLong("cb78tomvcnm3e", 32) ^ -325977227899916129L)) {
                              var17 = -395889730;
                              var17 = uU.eX(var17, 1059072169);
                           } else {
                              var17 = Math.max(2139740214, 2006080992)
                                 - 1251531550
                                 - -1109816993;
                           }
                     }
                  }
               }
            case 1595932252:
               if (ln.a()) {
                  var17 = Math.max(888946048 ^ 1898643964, -1380835123)
                        + (-1106015759)
                     ^ 1494029749
                     ^ 100150661;
               } else {
                  var17 = -1297547891;
                  var17 = uU.eO(var17, -220978779);
               }
               break;
            case 1595932253:
               double[] var8 = R.aj(var7);
               if (var8 == null) {
                  var17 = ((Math.max(-1297547891, 1333749763) ^ 395647062) - (-457110144))
                        / 13
                     + 1446019225;
                  break;
               } else {
                  var17 = -2027723360;
                  var17 = uU.eP(var17, -1556130518);
                  switch (var17) {
                     case 1225970347:
                        return null;
                     case 1225970348:
                     default:
                        double[] var9 = ln.e(var8, var1, var2, var3, var5);
                        if (var9 == null) {
                           var17 = -1297547891;
                           var17 = uU.eQ(var17, -648739534);
                           continue;
                        }

                        var17 = Math.max(774699484 - (-1142450243), 353539245)
                                 / (12)
                              - (-558227792)
                           ^ -977362533;

                        while (true) {
                           switch (var17) {
                              case -277542683:
                                 rR.g(Double.longBitsToDouble(Long.parseUnsignedLong("13clgaihelm0g", 32) ^ 5886961540483700752L));
                                 eJ.d(
                                    Float.intBitsToFloat(1056964608),
                                    (boolean)((int)-1741830329L ^ true),
                                    (boolean)((int)-932842669L ^ true)
                                 );
                                 var17 = -1206607663;
                                 var17 = uU.eH(var17, -1487900197);
                                 break;
                              case -277542682:
                              default:
                                 ArrayList var10 = new ArrayList(var9.length);
                                 double[] var11 = var9;
                                 int var12 = var11.length;
                                 int var13 = 0;
                                 var17 = ((-925751311) - -1055656592) * 1792688521 ^ -907275925;

                                 label246:
                                 while (true) {
                                    dL var16;
                                    switch (var17) {
                                       case 312072546:
                                       default:
                                          if (var13 < var12) {
                                             var17 = (
                                                   Math.max(-649005562, 1469345315) * 1437974703
                                                      ^ 1788757212
                                                )
                                                - -1313541168;
                                          } else {
                                             var17 = Math.max(
                                                   -181489835 * (-2031552911)
                                                      - (1527608558),
                                                   542053497
                                                )
                                                + -229980949;
                                          }
                                          continue;
                                       case 312072547:
                                          rR.e(Double.longBitsToDouble(Long.parseUnsignedLong("6p03mrooe24du", 32) ^ 6012436199214485950L));
                                       case 312072545:
                                          double var14 = var11[var13];
                                          var16 = new dL(var1, var14, var2);
                                          if (this.B(R.ag(var16.a(), var14, var16.b()), List.of())) {
                                             var17 = -1877746391;
                                             var17 = uU.eR(var17, 1512442553);
                                          } else {
                                             var17 = (-763360282 ^ 315549701 ^ -1627317250)
                                                   * -44623087
                                                ^ -1257414218;
                                          }
                                          break;
                                       case 312072548:
                                          return var10;
                                    }

                                    while (true) {
                                       switch (var17) {
                                          case 190376283:
                                             var13++;
                                             var17 = ((-925751311) - -1055656592) * (1792688521)
                                                ^ -907275925;
                                             continue label246;
                                          case 190376284:
                                             return null;
                                          case 190376285:
                                          default:
                                             var10.add(var16);
                                             var17 = -763360282;
                                             var17 = uU.eS(var17, -322012940);
                                       }
                                    }
                                 }
                           }
                        }
                  }
               }
            case 1595932254:
               aX.j(Float.intBitsToFloat(1092616192));
            case 1595932251:
            default:
               return List.of();
         }
      }
   }

   public aO n(dL var1, List<Box> var2, double var3) {
      return this.o(var1, var2, var3, Set.of());
   }

   public aO o(dL var1, List<Box> var2, double var3, Set<dL> var5) {
      int var21 = 1020368697;
      var21 = uU.dY(var21, 1557795991);

      while (true) {
         switch (var21) {
            case -441861082:
               an.l();
            case -441861081:
               return null;
            case -441861080:
            default:
               if (!this.B(R.ag(var1.a(), var1.f(), var1.b()), var2)) {
                  var21 = 1920756061
                        * (42807797)
                        * 1013137761
                        / 4
                        * (1903580829)
                     ^ 454887327;
               } else {
                  var21 = 145453420;
                  var21 = uU.dC(var21, 1411097446);
               }
               break;
            case -441861079:
               aO var6 = this.p(var1, var2, var3, var5);
               if (var6 != null) {
                  var21 = ((-1694037859 * -2012290697 ^ -1174104684) - -1313896970)
                        * (-1935702615)
                     ^ 1355118413;
               } else {
                  var21 = (46555536 / (3) ^ -1166953616)
                     + (-113814003)
                     - 482124959;
               }

               while (true) {
                  switch (var21) {
                     case -1760024148:
                     default:
                        return var6;
                     case -1760024147:
                        ey.D(
                           -5,
                           16,
                           7,
                           2,
                           -1,
                           14945,
                           2882
                        );
                        gn.f(5);
                        var21 = (-535627532 / 16 + (591019955))
                              * 1870484219
                           - -2063072401
                           - (1751409371);
                        break;
                     case -1760024146:
                        HashMap var7 = new HashMap();
                        HashMap var8 = new HashMap();
                        ArrayDeque var9 = new ArrayDeque();
                        var7.put(var1, null);
                        var9.add(var1);
                        int[][] var10000 = new int[4][];
                        int var10002 = 0;
                        int[] var10003 = new int[2];
                        var10003[0] = 1;
                        var10003[1] = 0;
                        var10000[var10002] = var10003;
                        var10002 = 1;
                        var10003 = new int[2];
                        var10003[0] = -1;
                        var10003[1] = 0;
                        var10000[var10002] = var10003;
                        var10002 = 2;
                        var10003 = new int[2];
                        var10003[0] = 0;
                        var10003[1] = 1;
                        var10000[var10002] = var10003;
                        var10002 = 3;
                        var10003 = new int[2];
                        var10003[0] = 0;
                        var10003[1] = -1;
                        var10000[var10002] = var10003;
                        int[][] var10 = var10000;
                        var21 = 509075558;
                        var21 = uU.dD(var21, -29479266);

                        label180:
                        while (true) {
                           dL var11;
                           switch (var21) {
                              case -923260587:
                                 vE.c(
                                    0,
                                    2,
                                    -1,
                                    15,
                                    0,
                                    5,
                                    10,
                                    1
                                 );
                                 ei.h((boolean)((int)612125159L ^ true), (boolean)(1), (boolean)((int)1815807474L ^ true));
                              case -923260588:
                                 var11 = (dL)var9.removeFirst();
                                 if (var11.f() >= var1.f() - Double.longBitsToDouble(Long.parseUnsignedLong("d5v692usjeip1", 32) ^ -1434341908627053616L)) {
                                    var21 = -975569963;
                                    var21 = uU.dH(var21, 381229368);
                                 } else {
                                    var21 = Math.max(1722656527 - (-1570185735), -507595325)
                                       - 2012423222
                                       - -214534371;
                                 }
                                 break;
                              case -923260586:
                                 return null;
                              case -923260585:
                                 if (var7.size() <= (768)) {
                                    var21 = -1727120585;
                                    var21 = uU.dG(var21, 1502181691);
                                 } else {
                                    var21 = -1982186408;
                                    var21 = uU.dF(var21, -224797485);
                                 }
                                 continue;
                              case -923260584:
                              default:
                                 if (!var9.isEmpty()) {
                                    var21 = -1354559538;
                                    var21 = uU.dE(var21, -1084684808);
                                 } else {
                                    var21 = -1982186408 ^ 963528766 ^ 2018270512;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var21) {
                                 case 1989483118:
                                    if (!var5.contains(var11)) {
                                       var21 = Math.max(
                                             -130305500 * -339636997 / (15),
                                             -1894236311
                                          )
                                          + (1063590552)
                                          - -817297891;
                                    } else {
                                       var21 = Math.max(1722656527 - (-1570185735), -507595325)
                                          - 2012423222
                                          - -214534371;
                                    }
                                    break;
                                 case 1989483119:
                                    ArrayList var22 = new ArrayList();
                                    ArrayList var23 = new ArrayList();
                                    dL var24 = var11;
                                    var21 = (-2005973143) * (-1379449211) - (-1022957758);

                                    label147:
                                    while (true) {
                                       List var25;
                                       switch (var21) {
                                          case 65988680:
                                             var22.add(var24);
                                             var23.add(R.ag(var24.a(), var24.f(), var24.b()));
                                             var25 = (List)var8.get(var24);
                                             if (var25 != null) {
                                                var21 = (817047365 + (1341540167)) * -1814358863
                                                   + -1932336305
                                                   - (2130029163)
                                                   - (-729116039);
                                             } else {
                                                var21 = Math.max((-1213899844) / (3), -1317398683)
                                                   - -2029861878;
                                             }
                                             break;
                                          case 65988681:
                                             sZ.L();
                                             GrimCombatCoordinator.finishEmergencyMainhandBridgeClick(
                                                Long.parseUnsignedLong("4kscdqhdheeul", 32) ^ 5364224574375803861L, (boolean)(0)
                                             );
                                             var21 = -90970933;
                                             var21 = uU.dA(var21, 444259101);
                                             continue;
                                          case 65988682:
                                             Collections.reverse(var22);
                                             return new aO(List.copyOf(var22), List.copyOf(var23));
                                          case 65988683:
                                          default:
                                             if (var24 != null) {
                                                var21 = (-1498479037 + (-2113964396))
                                                      * -745838177
                                                      / (3)
                                                   + (315883546);
                                             } else {
                                                var21 = Math.max(
                                                      994372486 * 1486714515, 889524352
                                                   )
                                                   ^ 1304422840;
                                             }
                                             continue;
                                       }

                                       while (true) {
                                          switch (var21) {
                                             case 1625228598:
                                                tj.g(10, -8);
                                                py.M(15, 0, -1);
                                             case 1625228597:
                                                var24 = (dL)var7.get(var24);
                                                var21 = -2005973143;
                                                var21 = uU.dK(var21, -349284777);
                                                continue label147;
                                             case 1625228599:
                                             default:
                                                var23.addAll(var25);
                                                var21 = -1213899844;
                                                var21 = uU.dJ(var21, 2139965558);
                                          }
                                       }
                                    }
                                 case 1989483120:
                                    int[][] var12 = var10;
                                    int var13 = var12.length;
                                    int var14 = 0;
                                    var21 = -463787864;
                                    var21 = uU.dL(var21, 134944337);

                                    label174:
                                    while (true) {
                                       int var16;
                                       int var17;
                                       switch (var21) {
                                          case -810794760:
                                             ev.d(
                                                (boolean)((int)-2107439730L ^ true),
                                                0,
                                                -1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("f9utmua1hcps1", 32) ^ -793839756603136127L),
                                                -8,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("c01tenkitvg4t", 32) ^ 9221030889471852701L),
                                                31
                                             );
                                             var21 = 1506478297 * 1312344873
                                                + -1323818022;
                                             continue;
                                          case -810794759:
                                          default:
                                             if (var14 < var13) {
                                                var21 = (1888365974) * 2127377997
                                                   + (-1502741230)
                                                   - (599175083)
                                                   + 110142413
                                                   + 417658281;
                                             } else {
                                                var21 = (-2089386669) + 25156934 + 1253434977;
                                             }
                                             continue;
                                          case -810794758:
                                             var21 = 509075558;
                                             var21 = uU.dX(var21, 616484937);
                                             continue label180;
                                          case -810794757:
                                             int[] var15 = var12[var14];
                                             var16 = var11.e() + var15[0];
                                             var17 = var11.g() + var15[1];
                                             if (Math.abs(var16 - var1.e()) <= (7)) {
                                                var21 = Math.max(
                                                      1619726359 * -2139507387,
                                                      241410572
                                                   )
                                                   + (1032611910);
                                             } else {
                                                var21 = -1001788697;
                                                var21 = uU.dM(var21, -349196267);
                                             }
                                       }

                                       label172:
                                       while (true) {
                                          switch (var21) {
                                             case -1337523850:
                                                var21 = Math.max(
                                                      Math.max(-1001788697, -765254695) + -527763487,
                                                      -2024620801
                                                   )
                                                   ^ 566919597
                                                   ^ 593730400;
                                                break;
                                             case -1337523849:
                                                var14++;
                                                var21 = -463787864;
                                                var21 = uU.dW(var21, -54954833);
                                                continue label174;
                                             case -1337523848:
                                                Iterator var18 = this.l(
                                                      var16,
                                                      var17,
                                                      var11.f() - Double.longBitsToDouble(Long.parseUnsignedLong("808hn0q3tfr2d", 32) ^ -4624573366167671731L),
                                                      var11.f() + Double.longBitsToDouble(Long.parseUnsignedLong("78egaj101nums", 32) ^ 5461189147167029980L)
                                                   )
                                                   .iterator();
                                                var21 = -519665508;
                                                var21 = uU.dO(var21, 1872736099);

                                                label170:
                                                while (true) {
                                                   switch (var21) {
                                                      case 2133927376:
                                                      default:
                                                         if (!var18.hasNext()) {
                                                            var21 = Math.max(
                                                                  Math.max(-1001788697, -765254695)
                                                                     + -527763487,
                                                                  -2024620801
                                                               )
                                                               ^ 566919597
                                                               ^ 593730400;
                                                            continue label172;
                                                         }

                                                         var21 = 379387651;
                                                         var21 = uU.dP(var21, -791007548);
                                                         break;
                                                      case 2133927377:
                                                         dL var19 = (dL)var18.next();
                                                         if (Math.abs(var19.f() - var1.f())
                                                            > Double.longBitsToDouble(Long.parseUnsignedLong("vdivn12ov", 32) ^ 4613972370169826079L)) {
                                                            var21 = (-519665508)
                                                                  * (1880427561)
                                                                  / (3)
                                                               - 1877207684;
                                                            break;
                                                         } else {
                                                            var21 = (2100930508)
                                                                  - 1207980897
                                                                  - 40886632
                                                                  - 1345018064
                                                               ^ 1713903203;

                                                            while (true) {
                                                               switch (var21) {
                                                                  case -2068444081:
                                                                     List var20 = this.q(var11, var19, var2);
                                                                     if (var20 == null) {
                                                                        var21 = -776692584;
                                                                        var21 = uU.dT(var21, 600442795);
                                                                     } else {
                                                                        var21 = 138808210;
                                                                        var21 = uU.dS(var21, 1472880857);
                                                                     }

                                                                     while (true) {
                                                                        switch (var21) {
                                                                           case 1131161290:
                                                                              var21 = -519665508
                                                                                    * (1880427561)
                                                                                    / (3)
                                                                                 - (1877207684);
                                                                              continue label170;
                                                                           case 1131161291:
                                                                           default:
                                                                              var21 = (-519665508)
                                                                                    * (1880427561)
                                                                                    / 3
                                                                                 - (1877207684);
                                                                              continue label170;
                                                                           case 1131161292:
                                                                              var7.put(var19, var11);
                                                                              var8.put(var19, var20);
                                                                              var9.addLast(var19);
                                                                              if (var7.size() > 768) {
                                                                                 var21 = Math.max(
                                                                                          1758611528, 1893131728
                                                                                       )
                                                                                       / 11
                                                                                    ^ 1227764265;
                                                                              } else {
                                                                                 var21 = 313938142;
                                                                                 var21 = uU.dU(var21, 626777997);
                                                                              }
                                                                              break;
                                                                           case 1131161293:
                                                                              var21 = -1001788697;
                                                                              var21 = uU.dV(var21, 53023469);
                                                                              continue label172;
                                                                           case 1131161294:
                                                                              hD.o(
                                                                                 (boolean)(1),
                                                                                 (boolean)((int)719297533L ^ true),
                                                                                 (boolean)((int)-604878197L ^ true),
                                                                                 (boolean)((int)369495508L ^ true),
                                                                                 2,
                                                                                 Float.intBitsToFloat(-1082130432),
                                                                                 Float.intBitsToFloat(1092616192),
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("77979n4vlmipv", 32) ^ -3727597609714758849L
                                                                                 ),
                                                                                 (boolean)(0),
                                                                                 (boolean)(0)
                                                                              );
                                                                              jA.g(
                                                                                 Float.intBitsToFloat(1065353216),
                                                                                 0.0F,
                                                                                 Float.intBitsToFloat(1056964608)
                                                                              );
                                                                              var21 = -1471274336;
                                                                              var21 = uU.dB(var21, 1653232077);
                                                                        }
                                                                     }
                                                                  case -2068444080:
                                                                  default:
                                                                     if (var7.containsKey(var19)) {
                                                                        var21 = 1167850335;
                                                                        var21 = uU.dQ(var21, -473395575);
                                                                     } else {
                                                                        var21 = (
                                                                                 Math.max(
                                                                                       -1213698463 + (-2039397390),
                                                                                       1700099424
                                                                                    )
                                                                                    - -1344906257
                                                                              )
                                                                              * -922713973
                                                                           - 1292190732;
                                                                     }
                                                                     break;
                                                                  case -2068444079:
                                                                     var21 = -519665508;
                                                                     var21 = uU.dR(var21, 1982326204);
                                                                     continue label170;
                                                                  case -2068444078:
                                                                     ai.j(
                                                                        8,
                                                                        -7,
                                                                        -1,
                                                                        -7,
                                                                        0
                                                                     );
                                                                     return null;
                                                               }
                                                            }
                                                         }
                                                      case 2133927378:
                                                         sk.g(1000);
                                                         sZ.w();
                                                         var21 = -84092306
                                                            - (-1077268315)
                                                            + -859211942;
                                                   }
                                                }
                                             case -1337523847:
                                             default:
                                                if (Math.abs(var17 - var1.g()) > (7)) {
                                                   var21 = ((1302867450) / (11) ^ 1881205861)
                                                      - -957832156;
                                                } else {
                                                   var21 = 836146807;
                                                   var21 = uU.dN(var21, 1936921189);
                                                }
                                                break;
                                             case -1337523846:
                                                throw null;
                                          }
                                       }
                                    }
                                 case 1989483121:
                                 default:
                                    if (var11.c(var1.a(), var1.b()) >= var3 * var3) {
                                       var21 = (-1537614647) * -461721889 * (60096673)
                                          + 265911031;
                                    } else {
                                       var21 = 1722656527;
                                       var21 = uU.dI(var21, 1482111492);
                                    }
                                    break;
                                 case 1989483122:
                                    throw null;
                              }
                           }
                        }
                  }
               }
         }
      }
   }

   private aO p(dL var1, List<Box> var2, double var3, Set<dL> var5) {
      int var23 = Math.max(1979288749, -429532193) / (4) ^ 1174306241;

      while (true) {
         switch (var23) {
            case 1484791528:
               return null;
            case 1484791529:
               int var6 = (int)Math.ceil(var3);
               int[][] var10000 = new int[4][];
               int var10002 = 0;
               int[] var10003 = new int[2];
               var10003[0] = 1;
               var10003[1] = 0;
               var10000[var10002] = var10003;
               var10002 = 1;
               var10003 = new int[2];
               var10003[0] = -1;
               var10003[1] = 0;
               var10000[var10002] = var10003;
               var10002 = 2;
               var10003 = new int[2];
               var10003[0] = 0;
               var10003[1] = 1;
               var10000[var10002] = var10003;
               var10002 = 3;
               var10003 = new int[2];
               var10003[0] = 0;
               var10003[1] = -1;
               var10000[var10002] = var10003;
               int[][] var7 = var10000;
               int[][] var8 = var7;
               int var9 = var8.length;
               int var10 = 0;
               var23 = -1466102790;
               var23 = uU.dk(var23, -1441735296);

               label120:
               while (true) {
                  switch (var23) {
                     case 1071034524:
                        int[] var11 = var8[var10];
                        ArrayList var12 = new ArrayList(var6 + (1));
                        ArrayList var13 = new ArrayList();
                        var12.add(var1);
                        var13.add(R.ag(var1.a(), var1.f(), var1.b()));
                        dL var14 = var1;
                        int var15 = 0;
                        var23 = (Math.max(-1226088332 * 29877959, 727179326) ^ -1908486281)
                           - 1476448414
                           + -261563522;

                        label118:
                        while (true) {
                           switch (var23) {
                              case 1037122089:
                              default:
                                 if (var15 < var6) {
                                    var23 = 1327781066;
                                    var23 = uU.dn(var23, 1515722514);
                                 } else {
                                    var23 = Math.max((-1816225177) + 966271107, -904941481)
                                       ^ -259555130;
                                 }
                                 break;
                              case 1037122090:
                                 as.m(
                                    (boolean)((int)-1880745674L ^ true),
                                    (boolean)(0),
                                    2,
                                    0
                                 );
                                 kN.g(12, 8, -1, -1);
                                 var23 = (68740867) - (-1423307543) + -1428397335;
                                 break;
                              case 1037122091:
                                 int var16 = var14.e() + var11[0];
                                 int var17 = var14.g() + var11[1];
                                 dL var18 = null;
                                 List var19 = null;
                                 Iterator var20 = this.l(
                                       var16,
                                       var17,
                                       var14.f() - Double.longBitsToDouble(Long.parseUnsignedLong("6v8lim1ii3hhr", 32) ^ 5787884941805209147L),
                                       var14.f() + Double.longBitsToDouble(Long.parseUnsignedLong("bl4s0ndj96me4", 32) ^ -8835076501602608700L)
                                    )
                                    .iterator();
                                 var23 = (-189742030) - (1307837046) ^ 1275905430;

                                 label116:
                                 while (true) {
                                    switch (var23) {
                                       case -357563356:
                                          if (var18 == null) {
                                             var23 = -917028574;
                                             var23 = uU.du(var23, -700164737);
                                          } else {
                                             var23 = Math.max(554698355, -642502443) ^ -878706091;
                                          }
                                          break;
                                       case -357563355:
                                          return new aO(List.copyOf(var12), List.copyOf(var13));
                                       case -357563354:
                                          var12.add(var18);
                                          var13.add(R.ag(var18.a(), var18.f(), var18.b()));
                                          var13.addAll(var19);
                                          var14 = var18;
                                          if (var14.f() >= var1.f() - Double.longBitsToDouble(Long.parseUnsignedLong("94692opdhvc9a", 32) ^ -5981384539065493029L)) {
                                             var23 = 1930017553 ^ 1752448337 ^ -238189977;
                                          } else {
                                             var23 = Math.max(1368362280 ^ -1365312798, -1534000430)
                                                - 341930909;
                                          }
                                          break;
                                       case -357563353:
                                          if (var14.c(var1.a(), var1.b()) >= var3 * var3) {
                                             var23 = (
                                                      ((-1065768983) - (1647496749)) * 949272875
                                                         + (172798272)
                                                   )
                                                   * 452281465
                                                + (1830668533);
                                          } else {
                                             var23 = 1368362280;
                                             var23 = uU.dw(var23, 1381158463);
                                          }
                                          break;
                                       case -357563352:
                                          br.d((boolean)((int)-1543996751L ^ true), (boolean)(0));
                                          hU.e(Double.longBitsToDouble(Long.parseUnsignedLong("fe7h08dithmdc", 32) ^ -5240184167578674772L));
                                          return null;
                                       case -357563351:
                                          if (!var5.contains(var14)) {
                                             var23 = -1714238792;
                                             var23 = uU.dx(var23, -1728775256);
                                          } else {
                                             var23 = Math.max(1368362280 ^ -1365312798, -1534000430)
                                                - (341930909);
                                          }
                                          break;
                                       case -357563350:
                                       default:
                                          if (var20.hasNext()) {
                                             var23 = ((1524041869) + 215265094 ^ 1763090420)
                                                + (380469310)
                                                + 419197410
                                                - 1404507675;
                                          } else {
                                             var23 = Math.max(
                                                   Math.max(
                                                      Math.max((855384410) - -464187502, -57255182),
                                                      1732611402
                                                   ),
                                                   1809092576
                                                )
                                                - -2128311364;
                                          }
                                          break;
                                       case -357563349:
                                          var23 = -1816225177;
                                          var23 = uU.dv(var23, 681576496);
                                          continue label118;
                                       case -357563348:
                                          dL var21 = (dL)var20.next();
                                          if (Math.abs(var21.f() - var1.f())
                                             > Double.longBitsToDouble(Long.parseUnsignedLong("anei1r125455r", 32) ^ -1463034531827018565L)) {
                                             var23 = (-189742030) - 1307837046 ^ 1275905430;
                                             break;
                                          } else {
                                             var23 = (-639032691 / (7) ^ 462534006)
                                                   - (1946083759)
                                                ^ 1633941605;

                                             while (true) {
                                                switch (var23) {
                                                   case 209467310:
                                                      throw null;
                                                   case 209467311:
                                                      List var22 = this.q(var14, var21, var2);
                                                      if (var22 == null) {
                                                         var23 = 1378524978;
                                                         var23 = uU.dr(var23, -2081303966);
                                                      } else {
                                                         var23 = (
                                                                  (296223942) / 13
                                                                     ^ 912391464
                                                                     ^ -1116536142
                                                               )
                                                               * 872433087
                                                            - -1175896679;
                                                      }

                                                      while (true) {
                                                         switch (var23) {
                                                            case -791755358:
                                                            default:
                                                               var23 = -189742030;
                                                               var23 = uU.ds(var23, -1508604577);
                                                               continue label116;
                                                            case -791755357:
                                                               oU.a();
                                                               var23 = (-1062995679 - (581250870))
                                                                     * (379862237)
                                                                  - 1520105815;
                                                               break;
                                                            case -791755356:
                                                               var18 = var21;
                                                               var19 = var22;
                                                               var23 = -189742030;
                                                               var23 = uU.dt(var23, -1254688104);
                                                               continue label116;
                                                         }
                                                      }
                                                   case 209467312:
                                                      if (Math.abs(var21.f() - var14.f()) >= Math.abs(var18.f() - var14.f())) {
                                                         var23 = -1238641724
                                                               * (1105154987)
                                                               * 722041329
                                                            - (-39699512)
                                                            + -757007795;
                                                      } else {
                                                         var23 = 834602590;
                                                         var23 = uU.dp(var23, 2017880432);
                                                      }
                                                      break;
                                                   case 209467313:
                                                      var23 = -189742030;
                                                      var23 = uU.dq(var23, 1429532767);
                                                      continue label116;
                                                   case 209467314:
                                                   default:
                                                      if (var18 != null) {
                                                         var23 = 1611719153;
                                                         var23 = uU.do(var23, -1821342547);
                                                      } else {
                                                         var23 = (834602590) / 5
                                                            ^ 93271785;
                                                      }
                                                }
                                             }
                                          }
                                       case -357563347:
                                          var15++;
                                          var23 = -1226088332;
                                          var23 = uU.dy(var23, 37509480);
                                          continue label118;
                                    }
                                 }
                              case 1037122092:
                                 var10++;
                                 var23 = -1466102790;
                                 var23 = uU.dz(var23, 1787938412);
                                 continue label120;
                           }
                        }
                     case 1071034525:
                     default:
                        if (var10 < var9) {
                           var23 = 367458191;
                           var23 = uU.dm(var23, 797748180);
                        } else {
                           var23 = 1551391193;
                           var23 = uU.dl(var23, 2040701007);
                        }
                        break;
                     case 1071034526:
                        eN.a();
                        return null;
                     case 1071034527:
                        return null;
                  }
               }
            case 1484791530:
            default:
               if (var3 > 0.0) {
                  var23 = -1941759544;
                  var23 = uU.dh(var23, -1932178876);
               } else {
                  var23 = 166209502;
                  var23 = uU.dg(var23, 1776723715);
               }
               break;
            case 1484791531:
               if (var3 > Double.longBitsToDouble(Long.parseUnsignedLong("8j5tum4m8qkrv", 32) ^ -3923832982157307009L)) {
                  var23 = 166209502;
                  var23 = uU.dj(var23, 1191140048);
               } else {
                  var23 = -827619566;
                  var23 = uU.di(var23, 1102256674);
               }
               break;
            case 1484791532:
               throw null;
         }
      }
   }

   public List<Box> q(dL var1, dL var2, List<Box> var3) {
      int var8 = 1350992808;
      var8 = uU.R(var8, -392080565);
      kc var4;
      List var5;
      switch (var8) {
         case 750083065:
            throw null;
         case 750083066:
         default:
            var4 = new kc(var1, var2);
            if (this.c.containsKey(var4)) {
               var8 = 409740579;
               var8 = uU.K(var8, -968380094);
            } else {
               var8 = -1029232710;
               var8 = uU.J(var8, -131605678);
            }

            switch (var8) {
               case 1030621408:
               default:
                  var5 = this.c.get(var4);
                  var8 = ((332336812) + 189082110) / (16) + 2079694119;
                  break;
               case 1030621409:
                  fV.f(
                     (boolean)((int)-1739366174L ^ true),
                     (boolean)(0),
                     Double.longBitsToDouble(Long.parseUnsignedLong("77o4331up7ob7", 32) ^ 5476521288091820391L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ab26soposvgeb", 32) ^ 1907517187062481355L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("om2pjgsust9j", 32) ^ 3722323619543414067L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ctmtt5ckg9iud", 32) ^ -1064048893873566771L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("75gh68e4siq9b", 32) ^ -5555148068845164245L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3f1t3igsc5ans", 32) ^ 8613032669372132092L),
                     2,
                     -2,
                     -1
                  );
               case 1030621407:
                  var5 = this.r(var1, var2);
                  if (this.c.size() >= 8192) {
                     var8 = -1302897536;
                     var8 = uU.M(var8, 725990594);
                  } else {
                     var8 = -926731685;
                     var8 = uU.L(var8, -1154938157);
                  }
            }
      }

      while (true) {
         switch (var8) {
            case 2112282797:
               return null;
            case 2112282798:
            default:
               this.c.clear();
               var8 = -926731685 * (1832669699) / (14) + (1981965684);
               break;
            case 2112282799:
               kz.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3lb8mfqm8k56b", 32) ^ 4228060358487184587L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6976bpl9rl861", 32) ^ -2631003999557738303L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b1peujrjm9b4n", 32) ^ -8140855977333969769L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a5cnh92p72alu", 32) ^ -2095315907077133634L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cdscqc01o990b", 32) ^ -503951946122222581L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8pleim2o25chq", 32) ^ -3678927764273843654L)
               );
               kF.k(1, 0, -1);
            case 2112282796:
               this.c.put(var4, var5);
               this.c.put(new kc(var2, var1), var5);
               var8 = ((332336812) + 189082110) / (16) + 2079694119;
               break;
            case 2112282800:
               Iterator var6 = var5.iterator();
               var8 = 1379693169 - (1577118193) - 1773791021;

               while (true) {
                  switch (var8) {
                     case -1971216048:
                        throw null;
                     case -1971216047:
                        Box var7 = (Box)var6.next();
                        if (R.ai(var7, var3)) {
                           var8 = ((1448079064) - (-1521855406)) / (11)
                              ^ -1058240245;
                        } else {
                           var8 = 356359186;
                           var8 = uU.Q(var8, -173115738);
                        }

                        switch (var8) {
                           case 943554506:
                              var8 = 1379693169 - (1577118193) - (1773791021);
                              continue;
                           case 943554507:
                              x.g(
                                 8,
                                 (boolean)((int)-2081526487L ^ true),
                                 2,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bvbvpl0hqmcmg", 32) ^ -4634210990992706864L)
                              );
                              ly.u(Double.longBitsToDouble(Long.parseUnsignedLong("fdrjno5l4muff", 32) ^ -5265139241753806353L));
                              return null;
                           case 943554508:
                           default:
                              return null;
                        }
                     case -1971216046:
                        return var5;
                     case -1971216045:
                     default:
                        if (var6.hasNext()) {
                           var8 = 1530807364;
                           var8 = uU.P(var8, 100021607);
                        } else {
                           var8 = 1494158304;
                           var8 = uU.O(var8, -870965301);
                        }
                  }
               }
            case 2112282801:
               if (var5 == null) {
                  var8 = -1521197536;
                  var8 = uU.N(var8, 1783473256);
               } else {
                  var8 = 1189601784 + (485131068) + 740087393
                     ^ 1778334565
                     ^ -1678319552;
               }
         }
      }
   }

   private List<Box> r(dL var1, dL var2) {
      int var19 = Math.max((-1427235246) - (179992444), -1895734296) + -1672261639;

      while (true) {
         switch (var19) {
            case 1015477967:
            default:
               if (Double.isFinite(this.f)) {
                  var19 = -1895936914;
                  var19 = uU.ec(var19, -1093671671);
               } else {
                  var19 = 832606856;
                  var19 = uU.eb(var19, 347118574);
               }
               break;
            case 1015477968:
               if (!(this.f < Double.longBitsToDouble(Long.parseUnsignedLong("coji7un9e9298", 32) ^ -3724960720658069208L))) {
                  var19 = 77787110 / 10
                     - (-322803930)
                     + 339067012
                     - -1404280450
                     + -1058452130;
               } else {
                  var19 = 832606856;
                  var19 = uU.ed(var19, 1719575150);
               }
               break;
            case 1015477969:
               Box var3 = R.ag(var1.a(), var1.f(), var1.b());
               Box var4 = R.ag(var2.a(), var2.f(), var2.b());
               double var5 = Math.min(var1.f(), var2.f());
               double var7 = Math.max(var1.f(), var2.f());
               double var9 = var7;
               if (var7 - var5 > this.f + Double.longBitsToDouble(Long.parseUnsignedLong("9cl4m0alodts5", 32) ^ -6291406946584649868L)) {
                  var19 = -734733420;
                  var19 = uU.eg(var19, -1829182479);
               } else {
                  var19 = Math.max((-1508813792) * -1841321327, -1999658109)
                     - (-2035677527);
               }

               label142:
               while (true) {
                  double var10000;
                  switch (var19) {
                     case 36019413:
                        if (!this.B(R.ah(var3, var4), List.of())) {
                           var19 = -627977132;
                           var19 = uU.ek(var19, 374232244);
                        } else {
                           var19 = -2009739640;
                           var19 = uU.ej(var19, -355980650);
                        }
                        continue;
                     case 36019414:
                     default:
                        var9 = var5 + Double.longBitsToDouble(Long.parseUnsignedLong("frhnm7tsstbci", 32) ^ -4453226329029038702L);
                        var19 = -2009739640;
                        var19 = uU.eh(var19, -1547415015);
                        continue;
                     case 36019415:
                        if (this.z(var1, var2)) {
                           var19 = Math.max(Math.max(-1854437114, -224406160), 738220979)
                              ^ 774227814;
                        } else {
                           var19 = -627977132;
                           var19 = uU.ei(var19, 1755780706);
                        }
                        continue;
                     case 36019416:
                        gQ.g();
                        dt.l(
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(-1082130432),
                           (boolean)(1)
                        );
                        var19 = ((-250809211) - (1147353412)) / (10)
                              + 827512708
                           ^ -1526256707;
                        continue;
                     case 36019417:
                        int var20 = 0;
                        int var12 = 0;
                        var19 = (1039494121 ^ 295365654 ^ 628616627)
                           + (1114221436)
                           + (442883485);

                        label133:
                        while (true) {
                           switch (var19) {
                              case 1709699939:
                                 in.a(Long.parseUnsignedLong("4n6k2lsrg4115", 32) ^ 5447810388311802945L, (boolean)((int)-509327600L ^ true));
                                 gM.h(2);
                              case 1709699938:
                                 return null;
                              case 1709699940:
                                 Box var13 = R.ag(var1.a(), var9, var1.b());
                                 Box var14 = R.ag(var2.a(), var9, var2.b());
                                 List var15 = List.of(R.ah(var3, var13), R.ah(var13, var14), R.ah(var4, var14));
                                 int var16 = 1;
                                 Iterator var17 = var15.iterator();
                                 var19 = Math.max(1574165281 ^ 1298633922, 1616894952)
                                    + -302656770;

                                 while (true) {
                                    switch (var19) {
                                       case 1314238182:
                                       default:
                                          if (var17.hasNext()) {
                                             var19 = 730876600;
                                             var19 = uU.ep(var19, -913083052);
                                          } else {
                                             var19 = -1307704612 + (-1673024499);
                                          }
                                          break;
                                       case 1314238183:
                                          var12++;
                                          var19 = (1039494121 ^ 295365654 ^ 628616627)
                                             + 1114221436
                                             + 442883485;
                                          continue label133;
                                       case 1314238184:
                                          bR.e(Double.longBitsToDouble(Long.parseUnsignedLong("e98a07v3ipnbh", 32) ^ -2643260863621046927L));
                                          var19 = 246403182;
                                          var19 = uU.ea(var19, 1904443355);
                                          break;
                                       case 1314238185:
                                          if (var16 != 0) {
                                             var19 = Math.max((-1983234718) - -158861068, 1965328644)
                                                - 651090453;
                                          } else {
                                             var19 = 31108113;
                                             var19 = uU.eu(var19, 1012393982);
                                          }
                                          break;
                                       case 1314238186:
                                          if (var9 < var5 + Double.longBitsToDouble(Long.parseUnsignedLong("34q3u0jll9o37", 32) ^ 980797378453102695L) - 1.0E-5) {
                                             var19 = -340501385;
                                             var19 = uU.ev(var19, 1082307183);
                                          } else {
                                             var19 = Math.max(-176767947, 1161887804) - -152350388;
                                          }
                                          break;
                                       case 1314238187:
                                          var9 = var5 + Double.longBitsToDouble(Long.parseUnsignedLong("85k064j1hl4g6", 32) ^ -4817718946417700346L);
                                          var19 = -1475637149;
                                          var19 = uU.ew(var19, -1153677343);
                                          break;
                                       case 1314238188:
                                          if (var7 - var5 <= this.f + Double.longBitsToDouble(Long.parseUnsignedLong("ffjhvlntb7kmj", 32) ^ -3951126815253153246L)) {
                                             var19 = 275243621 + (-1397509437) + (-1858463290);
                                          } else {
                                             var19 = Math.max(
                                                   Math.max(-503886434 * -449065961, -1786360792),
                                                   -828497612
                                                )
                                                ^ -2134143015;
                                          }
                                          break;
                                       case 1314238189:
                                          var20 = 1;
                                          var9 = var7 + Double.longBitsToDouble(Long.parseUnsignedLong("6lrb87a9sdc4e", 32) ^ 6135294274941430036L);
                                          var19 = (
                                                   ((-1475637149) - (-25720830)) * 712354487
                                                      + -799753444
                                                )
                                                / 10
                                             ^ 1280278233;
                                          break;
                                       case 1314238190:
                                          return null;
                                       case 1314238191:
                                          return var15;
                                       case 1314238192:
                                          if (var20 == 0) {
                                             var19 = -356031056
                                                - 884592280
                                                + (899219903)
                                                + (1655641621);
                                          } else {
                                             var19 = 275243621 + -1397509437 + -1858463290;
                                          }
                                          break;
                                       case 1314238193:
                                          Box var18 = (Box)var17.next();
                                          if (!this.B(var18, List.of())) {
                                             var19 = -1030551856;
                                             var19 = uU.er(var19, 188291382);
                                          } else {
                                             var19 = -520224391;
                                             var19 = uU.eq(var19, -2037475976);
                                          }

                                          switch (var19) {
                                             case 536111459:
                                                var19 = 1574165281;
                                                var19 = uU.et(var19, -1686014512);
                                                break;
                                             case 536111460:
                                                rp.p(2);
                                             case 536111461:
                                             default:
                                                var16 = 0;
                                                var19 = 406186697;
                                                var19 = uU.es(var19, 391930812);
                                          }
                                    }
                                 }
                              case 1709699941:
                              default:
                                 if (var12 < 3) {
                                    var19 = 1736848199;
                                    var19 = uU.eo(var19, 190903871);
                                 } else {
                                    var19 = -381316969;
                                    var19 = uU.en(var19, -1549341367);
                                 }
                           }
                        }
                     case 36019418:
                        if (!(var7 - var5 >= Double.longBitsToDouble(Long.parseUnsignedLong("4hq0ekrd6jgrd", 32) ^ 8506444359045655452L))) {
                           var19 = (251955245) / (13)
                              + (1872456116)
                              - 1855817873;
                        } else {
                           var19 = -627977132 * (-1002357923) - (974643625);
                        }
                        continue;
                     case 36019419:
                        double var11 = this.s(var1, var2);
                        if (Double.isNaN(var11)) {
                           var19 = ((26864566) - 26590825) * -728682219
                                 - 1398597767
                              ^ 1299023766;
                        } else {
                           var19 = Math.max(
                                 Math.max((-1153479626) - (1902199125), 56979649)
                                    * (1885576931),
                                 -350138559
                              )
                              ^ -2068607010;
                        }

                        switch (var19) {
                           case -1423045540:
                           default:
                              var10000 = var5 + Double.longBitsToDouble(Long.parseUnsignedLong("8flubat8pks4o", 32) ^ -5178071570654269288L);
                              var19 = 2013285755;
                              var19 = uU.el(var19, -2124141294);
                              break;
                           case -1423045539:
                              var10000 = var11;
                              var19 = 2013285755 / 10 ^ -1333265756;
                              break;
                           case -1423045538:
                              return null;
                        }
                  }

                  while (true) {
                     switch (var19) {
                        case -1131938533:
                        default:
                           var9 = var10000;
                           var19 = -2009739640;
                           var19 = uU.em(var19, -510289503);
                           continue label142;
                        case -1131938532:
                           iO.g(
                              Double.longBitsToDouble(Long.parseUnsignedLong("1pcloi0vi5t50", 32) ^ 6672848727576868000L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("932jcd8a3fg7r", 32) ^ -3347744170135011077L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("78kt3ubqn882b", 32) ^ -3768488199283531701L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("189p6vt1cq8mt", 32) ^ 3159036541402948317L)
                           );
                           var19 = 1519405858;
                           var19 = uU.dZ(var19, 1680457619);
                     }
                  }
               }
            case 1015477970:
               return null;
            case 1015477971:
               if (Math.abs(var1.f() - var2.f()) > Double.longBitsToDouble(Long.parseUnsignedLong("b1nijio49v1b8", 32) ^ -8129468345918078694L)) {
                  var19 = 832606856;
                  var19 = uU.ef(var19, 283240420);
               } else {
                  var19 = (-206518986) - 1744818608 ^ -1221196457;
               }
               break;
            case 1015477972:
               dS.g(Double.longBitsToDouble(Long.parseUnsignedLong("3jnmkimh48uab", 32) ^ 450030751921240395L));
               return gA.a();
            case 1015477973:
               if (Math.abs(var1.e() - var2.e()) + Math.abs(var1.g() - var2.g()) == (1)) {
                  var19 = 941575860;
                  var19 = uU.ee(var19, -127339182);
               } else {
                  var19 = 832606856 * (1344264641)
                        + (-149649564)
                        + 218882612
                        + 248775238
                     ^ -348726604;
               }
         }
      }
   }

   public double s(dL var1, dL var2) {
      double var3 = Math.min(var1.f(), var2.f());
      double var5 = Math.min(var1.a(), var2.a()) - Double.longBitsToDouble(Long.parseUnsignedLong("1tqq9pce9jpqm", 32) ^ 2391186184169059117L);
      double var7 = Math.max(var1.a(), var2.a()) + Double.longBitsToDouble(Long.parseUnsignedLong("2fp0s8hh10lq6", 32) ^ 1738502315653874493L);
      double var9 = Math.min(var1.b(), var2.b()) - Double.longBitsToDouble(Long.parseUnsignedLong("bj8qu96ri03ls", 32) ^ -8761994242017060153L);
      double var11 = Math.max(var1.b(), var2.b()) + Double.longBitsToDouble(Long.parseUnsignedLong("bjvt485plq71m", 32) ^ -8774174669336803251L);
      return this.t(var5, var9, var7, var11, var3, Math.max(var1.f(), var2.f()), this.f);
   }

   private double t(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      int var22 = 2107676005;
      var22 = uU.aS(var22, -1152568819);

      while (true) {
         List var15;
         switch (var22) {
            case 241320238:
               var15 = this.A(var1, var3, var5, var7, var9, var9 + var13);
               if (var15 == null) {
                  var22 = 1648998487;
                  var22 = uU.aA(var22, 1942136240);
               } else {
                  var22 = 1790737455;
                  var22 = uU.az(var22, 1099520814);
               }
               break;
            case 241320239:
            default:
               if (Double.isFinite(var13)) {
                  var22 = 1433153598 * 1762293655 - -280558240;
               } else {
                  var22 = -1728194436 / (11) - 1405488913 ^ -1396775242;
               }
               continue;
            case 241320240:
               return Double.longBitsToDouble(Long.parseUnsignedLong("2f20vbvdo76ba", 32) ^ 6372627969294440810L);
            case 241320241:
               throw null;
            case 241320242:
               if (var13 < Double.longBitsToDouble(Long.parseUnsignedLong("a997i8gtfbhkk", 32) ^ -6582870380447938924L)) {
                  var22 = -1728194436;
                  var22 = uU.ay(var22, -2097368151);
               } else {
                  var22 = -2039951396 / (8) + 496314162;
               }
               continue;
         }

         while (true) {
            switch (var22) {
               case 556158915:
                  ArrayList var23 = new ArrayList();
                  double var24 = var11;
                  Iterator var19 = var15.iterator();
                  var22 = -247802232;
                  var22 = uU.aC(var22, 763801574);

                  while (true) {
                     label165:
                     while (true) {
                        switch (var22) {
                           case -2049481815:
                           default:
                              if (var19.hasNext()) {
                                 var22 = -591976765;
                                 var22 = uU.aE(var22, 155363116);
                              } else {
                                 var22 = -2127081143;
                                 var22 = uU.aD(var22, -719006385);
                              }
                              break;
                           case -2049481814:
                              ArrayList var25 = new ArrayList(var23.size());
                              Iterator var26 = var23.iterator();
                              var22 = -1905203123;
                              var22 = uU.aN(var22, 523509600);

                              double var10000;
                              label138:
                              while (true) {
                                 switch (var22) {
                                    case 2145653725:
                                       Box var21 = (Box)var26.next();
                                       var25.add(new Box(var21.minX, var21.minY, var21.minZ, var21.maxX, var24, var21.maxZ));
                                       var22 = -1905203123;
                                       var22 = uU.aO(var22, -1686024179);
                                       break;
                                    case 2145653726:
                                       var10000 = Double.NaN;
                                       var22 = -1660748878;
                                       var22 = uU.aR(var22, 2138461605);
                                       break label138;
                                    case 2145653727:
                                       if (D(var25, var1, var3, var5, var7, var24)) {
                                          var22 = -307961804;
                                          var22 = uU.aP(var22, -492171104);
                                       } else {
                                          var22 = Math.max((-370425305) + (-2082989598), 2015197348)
                                                / 16
                                                * (-529777445)
                                             ^ -148133680;
                                       }
                                       break;
                                    case 2145653728:
                                       throw null;
                                    case 2145653729:
                                    default:
                                       if (var26.hasNext()) {
                                          var22 = (-333227731) / 13 ^ -2120430425;
                                       } else {
                                          var22 = Math.max(
                                                1398877167 * 1924095019 - 1662118691,
                                                -2037761336
                                             )
                                             + (1322314090)
                                             - -816304243;
                                       }
                                       break;
                                    case 2145653730:
                                       var10000 = var24;
                                       var22 = -1660748878;
                                       var22 = uU.aQ(var22, -686553370);
                                       break label138;
                                 }
                              }

                              switch (var22) {
                                 case -1411342078:
                                    jV.a();
                                    return rR.f(2);
                                 case -1411342077:
                                 default:
                                    return var10000;
                              }
                           case -2049481813:
                              if (!var23.isEmpty()) {
                                 var22 = -1398538913;
                                 var22 = uU.aK(var22, 696772826);
                              } else {
                                 var22 = 442941128 - (-1802544358);
                              }
                              break;
                           case -2049481812:
                              Box var20 = (Box)var19.next();
                              if (var20.maxY < var9 - Double.longBitsToDouble(Long.parseUnsignedLong("33iu0qj55rpic", 32) ^ 1094155224857087677L)) {
                                 var22 = -247802232;
                                 var22 = uU.aF(var22, 1171196163);
                                 break;
                              } else {
                                 var22 = (-1107632304) - (-1892098722) ^ -1160487566;

                                 while (true) {
                                    switch (var22) {
                                       case -1810473858:
                                          if (var20.minX >= var5) {
                                             var22 = (-247802232 + -1045494762 ^ -1436340162)
                                                   / (5)
                                                   * (-2073620115)
                                                - -478170194;
                                             continue label165;
                                          }

                                          var22 = 2072321597;
                                          var22 = uU.aI(var22, 1632604288);
                                          break;
                                       case -1810473857:
                                          break label165;
                                       case -1810473856:
                                       default:
                                          if (var20.maxY > var9 + var13 + Double.longBitsToDouble(Long.parseUnsignedLong("9tb0oteeof9s", 32) ^ 4184293147755369933L)) {
                                             var22 = ((-247802232) + -1045494762 ^ -1436340162)
                                                   / 5
                                                   * (-2073620115)
                                                - (-478170194);
                                             continue label165;
                                          }

                                          var22 = -1158167869;
                                          var22 = uU.aG(var22, 536783020);
                                          break;
                                       case -1810473855:
                                          if (var20.maxZ <= var3) {
                                             var22 = (-247802232 + -1045494762 ^ -1436340162)
                                                   / (5)
                                                   * (-2073620115)
                                                - (-478170194);
                                             continue label165;
                                          }

                                          var22 = 145120068;
                                          var22 = uU.aJ(var22, 263389227);
                                          break;
                                       case -1810473854:
                                          if (var20.maxX <= var1) {
                                             var22 = -247802232;
                                             var22 = uU.aH(var22, 669982233);
                                             continue label165;
                                          }

                                          var22 = -478957907 + (1849869811) - -1210313920
                                             ^ 231488798;
                                          break;
                                       case -1810473853:
                                          if (var20.minZ >= var7) {
                                             var22 = -1330875241 + -479598610;
                                          } else {
                                             var22 = (
                                                      Math.max(-820613915, -366125091)
                                                         ^ -1446284724
                                                   )
                                                   * (-818107219)
                                                + (502277511);
                                          }
                                          break;
                                       case -1810473852:
                                          var23.add(var20);
                                          var24 = Math.max(var24, var20.maxY);
                                          var22 = (-247802232 + -1045494762 ^ -1436340162)
                                                / 5
                                                * -2073620115
                                             - -478170194;
                                          continue label165;
                                       case -1810473851:
                                          var22 = ((-247802232) + (-1045494762) ^ -1436340162)
                                                / (5)
                                                * -2073620115
                                             - -478170194;
                                          continue label165;
                                    }
                                 }
                              }
                           case -2049481811:
                              break label165;
                           case -2049481810:
                              return Double.longBitsToDouble(Long.parseUnsignedLong("d96tfb89nr16f", 32) ^ -6096836669120609073L);
                           case -2049481809:
                              if (var24 > var9 + var13 + Double.longBitsToDouble(Long.parseUnsignedLong("66gsersrsphvh", 32) ^ 6748492767484161792L)) {
                                 var22 = 625147416;
                                 var22 = uU.aM(var22, 526566952);
                              } else {
                                 var22 = 960844026;
                                 var22 = uU.aL(var22, -360100182);
                              }
                        }
                     }

                     bp.c(
                        Double.longBitsToDouble(Long.parseUnsignedLong("3gl7v84eepo0s", 32) ^ 8678717137066188828L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3q933lqti20kn", 32) ^ 4405755937590149783L)
                     );
                     return qk.z(
                        Double.longBitsToDouble(Long.parseUnsignedLong("9ammobp17odir", 32) ^ -3072905896372980133L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5fbl1vhh9rhm", 32) ^ 197442669768928822L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("47bkktuqdv4li", 32) ^ 265313185314083506L)
                     );
                  }
               case 556158916:
                  ha.a();
                  return Double.longBitsToDouble(Long.parseUnsignedLong("3l9ktni41vf9m", 32) ^ 8837924751824370998L);
               case 556158917:
                  double[] var16 = R.aj(var15);
                  if (var16 != null) {
                     var22 = 1018467856 ^ -322711812 ^ 2106433490;
                     switch (var22) {
                        case -1376073922:
                        default:
                           break;
                        case -1376073921:
                           iQ.g(
                              (boolean)(0),
                              7,
                              4,
                              (boolean)((int)-694440686L ^ true),
                              (boolean)(1),
                              13,
                              (boolean)((int)219559947L ^ true)
                           );
                           hu.e();
                     }

                     Double var17 = ln.f(var16, var1, var3, var5, var7, var9, var11, var13);
                     if (var17 != null) {
                        var22 = -1347696103;
                        var22 = uU.aB(var22, -365203523);

                        while (true) {
                           switch (var22) {
                              case 1102330434:
                              default:
                                 return var17;
                              case 1102330435:
                                 eT.d(2, 2141, 0);
                                 hW.l(
                                    -1,
                                    0,
                                    1,
                                    -1
                                 );
                                 var22 = ((-843642640) * (-301858853) + 878544168) * 957730477
                                    ^ 1237056796
                                    ^ -1274049218;
                           }
                        }
                     }

                     var22 = Math.max(1467534648, -1485207718) ^ 1985905403;
                  } else {
                     var22 = Math.max(1467534648, -1485207718) ^ 1985905403;
                  }
                  break;
               case 556158918:
               default:
                  return Double.longBitsToDouble(Long.parseUnsignedLong("c0mfm1f4pdf1g", 32) ^ -4638155610727728080L);
               case 556158919:
                  if (ln.a()) {
                     var22 = (369314190 * 1875956713 ^ 109956100 ^ -1896641050)
                        - 2052943383;
                  } else {
                     var22 = Math.max(1467534648, -1485207718) ^ 1985905403;
                  }
            }
         }
      }
   }

   public List<Box> u(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      int var26 = -743351672;
      var26 = uU.bA(var26, -1837165294);

      while (true) {
         switch (var26) {
            case 803915669:
               if (Math.abs(var9 - var3) > var13 + Double.longBitsToDouble(Long.parseUnsignedLong("7asvd6hk5blpi", 32) ^ 5446845921892941763L)) {
                  var26 = (533548690 * -157764853 ^ -1947134223) + -630757663;
               } else {
                  var26 = 1407571794 * (7648743) + 1763738269;
               }
               break;
            case 803915670:
               if (Double.isFinite(var5)) {
                  var26 = Math.max(-2027930936 - (173037485), -1603298032)
                     - 1290083199;
               } else {
                  var26 = (533548690 * -157764853 ^ -1947134223) + -630757663;
               }
               break;
            case 803915671:
               if (Double.isFinite(var3)) {
                  var26 = 1921480120;
                  var26 = uU.be(var26, 2100990526);
               } else {
                  var26 = 533548690;
                  var26 = uU.bd(var26, 365543249);
               }
               break;
            case 803915672:
               return null;
            case 803915673:
               if (Double.isFinite(var11)) {
                  var26 = -873396127;
                  var26 = uU.bj(var26, -1135950005);
               } else {
                  var26 = 533548690;
                  var26 = uU.bi(var26, 111915333);
               }
               break;
            case 803915675:
               Box var15 = R.ag(var1, var3, var5);
               Box var16 = R.ag(var7, var9, var11);
               if (this.v(var15, var3, Double.longBitsToDouble(Long.parseUnsignedLong("batkv296iucbr", 32) ^ -8389529185562109558L))) {
                  var26 = 957037908;
                  var26 = uU.bp(var26, -1628201305);
               } else {
                  var26 = (
                        2051382011 / 13 - 343449421 - (-74148377)
                           ^ 2001960536
                     )
                     + 636050744;
               }

               while (true) {
                  switch (var26) {
                     case -1275903184:
                     default:
                        if (!this.v(var16, var9, Double.longBitsToDouble(Long.parseUnsignedLong("13nmc36chrsev", 32) ^ 3338207078847232589L))) {
                           var26 = (
                                 2051382011 / 13
                                       - 343449421
                                       - -74148377
                                    ^ 2001960536
                              )
                              + (636050744);
                        } else {
                           var26 = -970182387;
                           var26 = uU.bq(var26, 861096747);
                        }
                        break;
                     case -1275903183:
                        if (this.w(var15, var16, var3)) {
                           var26 = -1092264727;
                           var26 = uU.bt(var26, -1894654426);
                        } else {
                           var26 = -490791397;
                           var26 = uU.bs(var26, 867737008);
                        }
                        break;
                     case -1275903182:
                        lZ.a();
                     case -1275903180:
                        return null;
                     case -1275903181:
                        Box var27 = R.ah(var15, var16);
                        if (this.B(var27, List.of())) {
                           var26 = ((1357928571) + -1046017879 ^ 558616786)
                              + (1793189384);
                        } else {
                           var26 = 653502807;
                           var26 = uU.bu(var26, 1474475503);
                        }

                        List var10000;
                        switch (var26) {
                           case -1631676418:
                           default:
                              var10000 = List.of(var27);
                              var26 = 282592738;
                              var26 = uU.bv(var26, -58774494);
                              break;
                           case -1631676417:
                              var10000 = null;
                              var26 = (282592738) / 5 * (-280945171)
                                 + (-1417371225);
                              break;
                           case -1631676416:
                              tm.i(8, 2, 11, 7);
                              return qY.ab(255);
                        }

                        while (true) {
                           switch (var26) {
                              case 83438526:
                              default:
                                 return var10000;
                              case 83438527:
                                 uK.c(-1);
                                 lo.f(4, Double.longBitsToDouble(Long.parseUnsignedLong("bea806u74m566", 32) ^ -8585830975994653498L));
                                 var26 = -2004616462;
                                 var26 = uU.bb(var26, 1135986881);
                           }
                        }
                     case -1275903179:
                        if (Math.abs(var3 - var9) <= Double.longBitsToDouble(Long.parseUnsignedLong("a5klpcs4v4n3k", 32) ^ -7190487382686092155L)) {
                           var26 = (-339591286 - (-241361604)) * 1968127447 + -1987781201;
                        } else {
                           var26 = -490791397;
                           var26 = uU.br(var26, 211410949);
                        }
                        break;
                     case -1275903178:
                        double var17 = Math.min(var3, var9);
                        double var19 = this.t(
                           Math.min(var1, var7) - Double.longBitsToDouble(Long.parseUnsignedLong("foqj8j2ppmua8", 32) ^ -4346516275368465101L),
                           Math.min(var5, var11) - Double.longBitsToDouble(Long.parseUnsignedLong("b4jffpoa5oivl", 32) ^ -8247897212047958130L),
                           Math.max(var1, var7) + Double.longBitsToDouble(Long.parseUnsignedLong("9i5si23bdckcu", 32) ^ -6425536119102224923L),
                           Math.max(var5, var11) + Double.longBitsToDouble(Long.parseUnsignedLong("ap7km21obgm3g", 32) ^ -7828684481474704373L),
                           var17,
                           Math.max(var3, var9),
                           var13
                        );
                        if (Double.isNaN(var19)) {
                           var26 = 860711290;
                           var26 = uU.bx(var26, -1111093674);
                        } else {
                           var26 = -330810627;
                           var26 = uU.bw(var26, 622385957);
                        }

                        while (true) {
                           switch (var26) {
                              case 1211045217:
                              default:
                                 return null;
                              case 1211045218:
                                 Box var21 = R.ag(var1, var19, var5);
                                 Box var22 = R.ag(var7, var19, var11);
                                 List var23 = List.of(R.ah(var15, var21), R.ah(var21, var22), R.ah(var16, var22));
                                 Iterator var24 = var23.iterator();
                                 var26 = -825138722 * (-1711830485)
                                    + -1218896244
                                    - -731581480
                                    - 1935491974
                                    - (-1362936013);

                                 while (true) {
                                    switch (var26) {
                                       case 2012398658:
                                          Box var25 = (Box)var24.next();
                                          if (!this.B(var25, List.of())) {
                                             var26 = -758833355;
                                             var26 = uU.bz(var26, 1043962067);
                                          } else {
                                             var26 = -1970386572;
                                             var26 = uU.by(var26, -2019455043);
                                          }

                                          switch (var26) {
                                             case -1379826482:
                                             default:
                                                return null;
                                             case -1379826481:
                                                var26 = -825138722 * -1711830485
                                                   + (-1218896244)
                                                   - -731581480
                                                   - (1935491974)
                                                   - (-1362936013);
                                                continue;
                                             case -1379826480:
                                                throw null;
                                          }
                                       case 2012398659:
                                          return var23;
                                       case 2012398660:
                                          dq.n(
                                             2,
                                             0,
                                             6090,
                                             2,
                                             0,
                                             -6
                                          );
                                          qY.ab(2);
                                          return var23;
                                       case 2012398661:
                                       default:
                                          if (var24.hasNext()) {
                                             var26 = -984867799 + (272606148) - (1570306987);
                                          } else {
                                             var26 = Math.max(-117191967 ^ -100391604, -1079810520)
                                                + (1961546902);
                                          }
                                    }
                                 }
                              case 1211045219:
                                 PathManagers.get();
                                 var26 = Math.max(
                                       -1266573173 ^ -814342789 ^ -1912335964,
                                       -17356518
                                    )
                                    - (14327166)
                                    - 1627198138;
                           }
                        }
                  }
               }
            case 803915676:
               if (Double.isFinite(var7)) {
                  var26 = 32622769;
                  var26 = uU.bf(var26, -247209037);
               } else {
                  var26 = (533548690 * (-157764853) ^ -1947134223)
                     + (-630757663);
               }
               break;
            case 803915677:
               if (!(Math.hypot(var7 - var1, var11 - var5) > Double.longBitsToDouble(Long.parseUnsignedLong("d4h0o6n8ucugc", 32) ^ -1318402171478836724L))) {
                  var26 = 489592625;
                  var26 = uU.bo(var26, 1498789951);
               } else {
                  var26 = ((533548690) * -157764853 ^ -1947134223)
                     + (-630757663);
               }
               break;
            case 803915678:
               if (Double.isFinite(var13)) {
                  var26 = 815437767;
                  var26 = uU.bl(var26, -283315343);
               } else {
                  var26 = 533548690;
                  var26 = uU.bk(var26, 674828223);
               }
               break;
            case 803915679:
               if (!(var13 < Double.longBitsToDouble(Long.parseUnsignedLong("esb900ik35pcr", 32) ^ -1284335114356857445L))) {
                  var26 = 201594039;
                  var26 = uU.bn(var26, 1206456045);
               } else {
                  var26 = 533548690;
                  var26 = uU.bm(var26, 553698383);
               }
               break;
            case 803915680:
               if (Double.isFinite(var9)) {
                  var26 = 1321347872;
                  var26 = uU.bh(var26, 895476034);
               } else {
                  var26 = 533548690;
                  var26 = uU.bg(var26, 38248053);
               }
               break;
            case 803915681:
               ab.c(Double.longBitsToDouble(Long.parseUnsignedLong("7s3ok153hv7l1", 32) ^ 4479696284430605985L), 14);
            case 803915674:
            default:
               if (Double.isFinite(var1)) {
                  var26 = ((-500269129) - (-1574821630)) / 14 / (16)
                     ^ 799274274;
               } else {
                  var26 = 533548690;
                  var26 = uU.bc(var26, 189715512);
               }
         }
      }
   }

   private boolean v(Box var1, double var2, double var4) {
      int var9 = -2070146319 / (7) ^ 232718163;
      List var6;
      switch (var9) {
         case -478048450:
            mu.a();
            qk.l(Double.longBitsToDouble(Long.parseUnsignedLong("63euf8e1r77o6", 32) ^ -2424116085529534714L));
         case -478048449:
         default:
            var6 = this.A(var1.minX, var1.minZ, var1.maxX, var1.maxZ, var2, var2);
            if (var6 == null) {
               var9 = (1704437582 / (6) - 1385398715 ^ 766447811)
                  - (836590188);
            } else {
               var9 = (1689122690 / 8 * (-514748503) + (1525688617))
                     / (16)
                  ^ -1736408029;
            }
      }

      label78:
      while (true) {
         switch (var9) {
            case 1645654133:
               Iterator var10 = var6.iterator();
               var9 = (-1348322637 + (1687129165)) / 10 - (-71082103);

               label68:
               while (true) {
                  Box var11;
                  switch (var9) {
                     case 104962755:
                     default:
                        if (var10.hasNext()) {
                           var9 = (1434301705) * -185647659 + (-1996264652)
                              ^ 811903604;
                        } else {
                           var9 = (Math.max(-809593427, 1687105643) ^ 451970665)
                              - 398338858
                              + -1618997268;
                        }
                        continue;
                     case 104962756:
                        return (boolean)((int)495337990L ^ true);
                     case 104962757:
                        var11 = (Box)var10.next();
                        if (Math.abs(var11.maxY - var2) <= Double.longBitsToDouble(Long.parseUnsignedLong("67f2sl5trat3f", 32) ^ 6726306487726382238L)) {
                           var9 = 1971556602 - (1549007966);
                        } else {
                           var9 = -183250867;
                           var9 = uU.F(var9, -2080809142);
                        }
                        break;
                     case 104962758:
                        iB.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6u7ladk4ocav", 32) ^ 250219517899977055L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1c2377ll85voc", 32) ^ -3010542837419540724L),
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("6167h8tujivtv", 32) ^ 2359025594181189567L)
                        );
                        SmpPlayerBridge.ownSkin();
                        var9 = -1209779842;
                        var9 = uU.C(var9, -1673006762);
                        continue;
                  }

                  while (true) {
                     switch (var9) {
                        case 422548633:
                           var9 = -1348322637;
                           var9 = uU.I(var9, -217099887);
                           continue label68;
                        case 422548634:
                           return (boolean)(1);
                        case 422548635:
                           throw null;
                        case 422548636:
                        default:
                           if (C(var11, var1) >= var4) {
                              var9 = 1205885925;
                              var9 = uU.H(var9, 1413090356);
                           } else {
                              var9 = -183250867;
                              var9 = uU.G(var9, 1015101521);
                           }
                     }
                  }
               }
            case 1645654134:
               double[] var7 = R.aj(var6);
               if (var7 == null) {
                  var9 = -1395624910;
                  var9 = uU.E(var9, 665316475);
                  break;
               } else {
                  var9 = Math.max(-625266036, -723008380) - 51785315
                     ^ 439926599;

                  while (true) {
                     switch (var9) {
                        case -845300882:
                        default:
                           Boolean var8 = ln.g(var7, var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2, var4);
                           if (var8 != null) {
                              var9 = (-1319222093 + 16584063)
                                    / (7)
                                 ^ 1797859233;
                              switch (var9) {
                                 case -1614717229:
                                    throw null;
                                 case -1614717228:
                                 default:
                                    return var8;
                              }
                           }

                           var9 = -1395624910 - (493746013) + -759942240;
                           continue label78;
                        case -845300881:
                           EventBus.pp$a4d8f9a5$logAction(Long.parseUnsignedLong("7r5gc3k4c80pa", 32) ^ -9049433820088238887L);
                           var9 = Math.max(
                                 -1817566606 * (301971749) ^ -2004694371, -1593223185
                              )
                              - (1381893173);
                     }
                  }
               }
            case 1645654135:
               pG.J(
                  Double.longBitsToDouble(Long.parseUnsignedLong("a6d1hicegqppc", 32) ^ -2074979020393584852L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ms6us5juic5i", 32) ^ -6593024794778062670L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eaq71mai6pbjr", 32) ^ -6535600801842418053L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3a3e9mk1vvu4r", 32) ^ 8434619456428177563L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3u1ehkijjff77", 32) ^ 9160833622158589159L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("719f44em5ofdk", 32) ^ 3505458726844513716L)
               );
               var9 = -1652508366;
               var9 = uU.B(var9, -1070576684);
               break;
            case 1645654136:
            default:
               return (boolean)(0);
            case 1645654137:
               if (ln.a()) {
                  var9 = Math.max((794922503) / 10, -572146648)
                     + (1566161884);
               } else {
                  var9 = -1395624910;
                  var9 = uU.D(var9, -1006143920);
               }
         }
      }
   }

   private boolean w(Box var1, Box var2, double var3) {
      int var13 = ((-551998055) - -1470884553) / 12 ^ 1862010947;
      List var5;
      switch (var13) {
         case 1785488626:
            jU.e(
               Float.intBitsToFloat(-1090519040),
               Float.intBitsToFloat(1092616192),
               Float.intBitsToFloat(0)
            );
            oy.k(
               Double.longBitsToDouble(Long.parseUnsignedLong("eiajnna10hc3o", 32) ^ -1645371070921265032L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ab05hopbj17fn", 32) ^ -1909330776580645385L),
               Float.intBitsToFloat(-1063256064),
               (boolean)(0),
               Double.longBitsToDouble(Long.parseUnsignedLong("ebgsln264h22j", 32) ^ -6492055717971195821L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2fqk83ai6cams", 32) ^ -7486521782541341988L),
               Float.intBitsToFloat(-1082130432),
               true
            );
         case 1785488625:
         default:
            var5 = this.A(
               Math.min(var1.minX, var2.minX), Math.min(var1.minZ, var2.minZ), Math.max(var1.maxX, var2.maxX), Math.max(var1.maxZ, var2.maxZ), var3, var3
            );
            if (var5 == null) {
               var13 = ((343069519) / (5) ^ 115530209) - -1275592543;
            } else {
               var13 = Math.max(
                     Math.max((-684862396) * (68271671), -1263905044)
                        - (-1085807306),
                     -170699341
                  )
                  ^ -1154515971;
            }
      }

      label214:
      while (true) {
         switch (var13) {
            case 1325149772:
               break label214;
            case 1325149773:
            default:
               return (boolean)(0);
            case 1325149774:
               if (ln.a()) {
                  var13 = 155470602 + 1169679174;
               } else {
                  var13 = 1752345237;
                  var13 = uU.cl(var13, 599957990);
               }
               break;
            case 1325149775:
               ArrayList var14 = new ArrayList();
               Iterator var15 = var5.iterator();
               var13 = Math.max(-1300959290 ^ -1297572885, 225458195)
                     * (-19708585)
                  ^ 1402839026;

               label212:
               while (true) {
                  Box var8;
                  switch (var13) {
                     case -1300974969:
                     default:
                        if (var15.hasNext()) {
                           var13 = -515803594;
                           var13 = uU.co(var13, -751237903);
                        } else {
                           var13 = -2100861816;
                           var13 = uU.cn(var13, 728586799);
                        }
                        continue;
                     case -1300974968:
                        int var16 = 0;
                        var13 = (
                              ((330511716) + 693213619) * (729853841)
                                    + 785841383
                                 ^ -1558425598
                           )
                           + (835213190);

                        label204:
                        while (true) {
                           switch (var13) {
                              case 92645746:
                              default:
                                 if (var16 < var14.size()) {
                                    var13 = Math.max(
                                          -7408599 * 2006028405,
                                          1458777470
                                       )
                                       - (933406942)
                                       + (-432724780);
                                 } else {
                                    var13 = -344720359 - (1268589583) - -1705955691;
                                 }
                                 break;
                              case 92645747:
                                 jn.d(-4, 1);
                                 ly.l(true, -1, Float.intBitsToFloat(-1059061760));
                                 var13 = Math.max(-569421123, -2026115775)
                                       * -207553149
                                       * -507369133
                                    ^ -1547767939;
                                 break;
                              case 92645748:
                                 var8 = (Box)var14.get(var16);
                                 int var9 = var16 + (1);
                                 var13 = -942298644;
                                 var13 = uU.cq(var13, -1235258119);

                                 label200:
                                 while (true) {
                                    Box var10;
                                    switch (var13) {
                                       case 521543826:
                                          fS.values();
                                          var13 = 837090970;
                                          var13 = uU.ck(var13, -1283698401);
                                          continue;
                                       case 521543827:
                                       default:
                                          if (var9 < var14.size()) {
                                             var13 = (-2031158848)
                                                   - 1354452313
                                                   + 1995267255
                                                   + (-140725964)
                                                ^ -1146381625;
                                          } else {
                                             var13 = 1217434599;
                                             var13 = uU.cr(var13, -261338800);
                                          }
                                          continue;
                                       case 521543828:
                                          if (C(var8, var2) >= Double.longBitsToDouble(Long.parseUnsignedLong("bkrltl32bst4f", 32) ^ -8798978039573528803L)) {
                                             var13 = -1805865915;
                                             var13 = uU.cD(var13, -617067241);
                                          } else {
                                             var13 = ((-1655589515) / 16 + -1495031478)
                                                   / (6)
                                                - -787961467;
                                          }
                                          continue;
                                       case 521543829:
                                          var10 = (Box)var14.get(var9);
                                          if (Math.abs(var8.minX - var10.minX)
                                             <= Double.longBitsToDouble(Long.parseUnsignedLong("d3nhi271smr3i", 32) ^ -1208430743011195773L)) {
                                             var13 = 1288229517;
                                             var13 = uU.ct(var13, -438291769);
                                          } else {
                                             var13 = 1643227894;
                                             var13 = uU.cs(var13, -652834814);
                                          }
                                          break;
                                       case 521543830:
                                          var16++;
                                          var13 = (
                                                (330511716 + 693213619) * 729853841 + 785841383
                                                   ^ -1558425598
                                             )
                                             + 835213190;
                                          continue label204;
                                       case 521543831:
                                          return (boolean)((int)1050569035L ^ true);
                                       case 521543832:
                                          if (C(var8, var1) >= Double.longBitsToDouble(Long.parseUnsignedLong("ekfv7q9c9bb93", 32) ^ -3108856587029658158L)) {
                                             var13 = 1118091139;
                                             var13 = uU.cC(var13, -223554102);
                                          } else {
                                             var13 = -1655589515;
                                             var13 = uU.cB(var13, 60507028);
                                          }
                                          continue;
                                    }

                                    int var10000;
                                    label195:
                                    while (true) {
                                       switch (var13) {
                                          case -390940683:
                                             var10000 = 1;
                                             var13 = (Math.max(1201365888, -2085394454) ^ 1317921823)
                                                - (-1062034491);
                                             break label195;
                                          case -390940682:
                                          default:
                                             if (Math.abs(var8.maxX - var10.maxX)
                                                <= Double.longBitsToDouble(Long.parseUnsignedLong("dlutc691c8qch", 32) ^ -2008793966595079840L)) {
                                                var13 = 556818270 - 947758953;
                                             } else {
                                                var13 = ((1643227894) + (-5623632)) * -26641887
                                                   + (1104694161);
                                             }
                                             break;
                                          case -390940680:
                                             ja.g(Double.longBitsToDouble(Long.parseUnsignedLong("1qqhoa9u1dp4d", 32) ^ -6734508365858806643L));
                                             x.i(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("75ounrk1vhl6m", 32) ^ 8278697884291486934L),
                                                2,
                                                (boolean)((int)-2126939426L ^ true),
                                                0
                                             );
                                          case -390940681:
                                             var10000 = 0;
                                             var13 = (Math.max(1201365888, -2085394454) ^ 1317921823)
                                                - -1062034491;
                                             break label195;
                                       }
                                    }

                                    int var11;

                                    var13 = switch (var13) {
                                       case 1214505945 -> throw null;
                                       default -> {
                                          var11 = var10000;
                                          if (Math.abs(var8.minZ - var10.minZ)
                                             <= Double.longBitsToDouble(Long.parseUnsignedLong("6cqd0pftk4ug5", 32) ^ 6380853547182920436L)) {
                                             yield 128258976 / 4 ^ 1242561104;
                                          } else {
                                             yield -1802185653 * 1391008975 + -1575755246;
                                          }
                                       }
                                    };

                                    label190:
                                    while (true) {
                                       switch (var13) {
                                          case 1273413301:
                                             var10000 = 1;
                                             var13 = Math.max(
                                                   (-1071362538 - -1470964447) / (12),
                                                   485071044
                                                )
                                                + (1190668204);
                                             break label190;
                                          case 1273413302:
                                             break label214;
                                          case 1273413303:
                                             var10000 = 0;
                                             var13 = 426330150;
                                             var13 = uU.cv(var13, 781508325);
                                             break label190;
                                          case 1273413304:
                                          default:
                                             if (Math.abs(var8.maxZ - var10.maxZ)
                                                <= Double.longBitsToDouble(Long.parseUnsignedLong("3fn3p796eeirf", 32) ^ 664423399506060190L)) {
                                                var13 = 1705683993 * -2025072259 / 7
                                                      - (319877387)
                                                   ^ -1573354239;
                                             } else {
                                                var13 = -1802185653;
                                                var13 = uU.cu(var13, 470569036);
                                             }
                                       }
                                    }

                                    int var12;
                                    switch (var13) {
                                       case 1675739247:
                                          return true;
                                       case 1675739248:
                                       default:
                                          var12 = var10000;
                                          if (var11 != 0) {
                                             var13 = 734559172;
                                             var13 = uU.cw(var13, 1473608856);
                                          } else {
                                             var13 = (
                                                      Math.max((-1972902258) / 8, -1883067877)
                                                         ^ -543457794
                                                   )
                                                   + (-611796879)
                                                ^ -1712696598;
                                          }
                                    }

                                    while (true) {
                                       switch (var13) {
                                          case -1819645071:
                                             if (var10.maxX >= var8.minX - 1.0E-5) {
                                                var13 = -884703404;
                                                var13 = uU.cz(var13, 12008817);
                                             } else {
                                                var13 = Math.max(
                                                      Math.max(1797544600, -220902175),
                                                      1347631090
                                                   )
                                                   - -677777630;
                                             }
                                             break;
                                          case -1819645070:
                                             if (var8.maxX >= var10.minX - Double.longBitsToDouble(Long.parseUnsignedLong("7tdaav0jure7u", 32) ^ 4634681538260160527L)) {
                                                var13 = Math.max(753368340 ^ 81561457, -860164636)
                                                   - (613159379)
                                                   - (-1396297527)
                                                   - -1017164712;
                                             } else {
                                                var13 = Math.max(
                                                      Math.max(1797544600, -220902175),
                                                      1347631090
                                                   )
                                                   - -677777630;
                                             }
                                             break;
                                          case -1819645069:
                                             if (!(var10.maxZ >= var8.minZ - Double.longBitsToDouble(Long.parseUnsignedLong("dua2beek6t9s6", 32) ^ -2176166856395731081L))
                                                )
                                              {
                                                var13 = (
                                                         Math.max((-1972902258) / 8, -1883067877)
                                                            ^ -543457794
                                                      )
                                                      + -611796879
                                                   ^ -1712696598;
                                             } else {
                                                var13 = Math.max(
                                                      (-884703404) / 9, 1961615270
                                                   )
                                                   ^ 1332555656
                                                   ^ -1475568810;
                                             }
                                             break;
                                          case -1819645068:
                                             BossBars.pp$4f6e420d$minTop(
                                                -1,
                                                5,
                                                12,
                                                1,
                                                0
                                             );
                                             dt.d();
                                             var13 = -1811868140 / (16) - 26896559;
                                             break;
                                          case -1819645067:
                                          default:
                                             if (var8.maxZ >= var10.minZ - Double.longBitsToDouble(Long.parseUnsignedLong("7o6amdl34u888", 32) ^ 4827206621814606329L)) {
                                                var13 = -723018308 - (1096626761);
                                             } else {
                                                var13 = (
                                                         Math.max(
                                                               (-1972902258) / (8), -1883067877
                                                            )
                                                            ^ -543457794
                                                      )
                                                      + (-611796879)
                                                   ^ -1712696598;
                                             }
                                             break;
                                          case -1819645066:
                                             var9++;
                                             var13 = Math.max(
                                                   Math.max(-942298644, -801049314) * (-683970083),
                                                   1251802437
                                                )
                                                + 851963838
                                                - 1582222448;
                                             continue label200;
                                          case -1819645065:
                                             if (var12 != 0) {
                                                var13 = -1689450557;
                                                var13 = uU.cy(var13, 1727415734);
                                             } else {
                                                var13 = 1797544600;
                                                var13 = uU.cx(var13, 785525810);
                                             }
                                             break;
                                          case -1819645064:
                                             var8 = R.ah(var8, var10);
                                             var14.set(var16, var8);
                                             var14.remove(var9);
                                             var9 = var16;
                                             var13 = 1797544600;
                                             var13 = uU.cA(var13, -1580317696);
                                       }
                                    }
                                 }
                              case 92645749:
                                 return (boolean)(0);
                           }
                        }
                     case -1300974966:
                        hU.d(31, 2);
                        mJ.d(
                           0,
                           100,
                           -1,
                           -1,
                           2,
                           0,
                           0,
                           2
                        );
                     case -1300974967:
                        var8 = (Box)var15.next();
                        if (Math.abs(var8.maxY - var3) <= Double.longBitsToDouble(Long.parseUnsignedLong("6a5ppeq0s25so", 32) ^ 6625852520208170857L)) {
                           var13 = (1456228688) * -894812369 / 15
                              - -850410556;
                        } else {
                           var13 = -594640949;
                           var13 = uU.cp(var13, -547797945);
                        }
                  }

                  while (true) {
                     switch (var13) {
                        case 855636600:
                           var13 = Math.max(-1300959290 ^ -1297572885, 225458195) * -19708585
                              ^ 1402839026;
                           continue label212;
                        case 855636601:
                           throw null;
                        case 855636602:
                        default:
                           var14.add(var8);
                           var13 = 1347110419 / (16)
                              + 771442199;
                     }
                  }
               }
            case 1325149776:
               double[] var6 = R.aj(var5);
               if (var6 == null) {
                  var13 = Math.max(1752345237 + (53804154), 1244582307)
                     ^ 626755904;
               } else {
                  var13 = (169291038 + -590407221 ^ 1996312908) - -1840857931;

                  while (true) {
                     switch (var13) {
                        case -36414736:
                        default:
                           Boolean var7 = ln.h(
                              var6,
                              var1.minX,
                              var1.minY,
                              var1.minZ,
                              var1.maxX,
                              var1.maxY,
                              var1.maxZ,
                              var2.minX,
                              var2.minY,
                              var2.minZ,
                              var2.maxX,
                              var2.maxY,
                              var2.maxZ,
                              var3
                           );
                           if (var7 != null) {
                              var13 = -258798683;
                              var13 = uU.cm(var13, 1035044316);
                              switch (var13) {
                                 case -957563188:
                                    throw null;
                                 case -957563187:
                                 default:
                                    return var7;
                              }
                           }

                           var13 = Math.max((1752345237) + 53804154, 1244582307) ^ 626755904;
                           continue label214;
                        case -36414735:
                           EventBus.LogAction.values();
                           U.f(
                              1,
                              2,
                              0,
                              100,
                              -1,
                              2,
                              2
                           );
                           var13 = Math.max(585822450 + (-120115060), 1550058528)
                                 * 641212231
                                 / 13
                              ^ -1705746464;
                     }
                  }
               }
         }
      }

      bR.k(
         Double.longBitsToDouble(Long.parseUnsignedLong("a3ntoblopk40q", 32) ^ -6782499802319286246L),
         Double.longBitsToDouble(Long.parseUnsignedLong("cppajiv8b4cld", 32) ^ -8305671701271530835L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dnnsbtn64vc9b", 32) ^ -2603208206145572565L),
         Double.longBitsToDouble(Long.parseUnsignedLong("18dc548k83snt", 32) ^ 1456216436279210749L),
         Double.longBitsToDouble(Long.parseUnsignedLong("am80nkjrkkgbp", 32) ^ 1499724673205289337L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dhgc3l3ohpk2u", 32) ^ -7439520347816406946L)
      );
      return py.r(
         (boolean)(0),
         (boolean)(0),
         Long.parseUnsignedLong("ec7fjuqckn6dd", 32) ^ 1865066430202144338L,
         Long.parseUnsignedLong("5eajtvdr8do4r", 32) ^ 6280971149300392089L,
         1,
         -3
      );
   }

   public boolean x(double var1, double var3, double var5, List<Box> var7) {
      int var10 = -636247842;
      var10 = uU.ch(var10, -125100678);

      while (true) {
         switch (var10) {
            case -1262566112:
            default:
               Iterator var8 = var7.iterator();
               var10 = -1624371214;
               var10 = uU.cf(var10, -739945634);

               while (true) {
                  switch (var10) {
                     case 1688813534:
                     default:
                        if (var8.hasNext()) {
                           var10 = -457380971 * -1543907225
                              - 705447403
                              + 486540503;
                        } else {
                           var10 = -1589562174;
                           var10 = uU.cg(var10, -448185499);
                        }
                        break;
                     case 1688813535:
                        Box var9 = (Box)var8.next();
                        if (var9.maxY > var3 + Double.longBitsToDouble(Long.parseUnsignedLong("3j9tth556p1ft", 32) ^ 523338108969676044L)) {
                           var10 = Math.max(2093460233, -1979063015) + 1294101452;
                        } else {
                           var10 = (1688599116) * (1644956827) + (1042283218);
                        }

                        switch (var10) {
                           case -907405611:
                           default:
                              return (boolean)(0);
                           case -907405610:
                              var10 = Math.max(-1624371214, 2053248583) ^ 516630937;
                              continue;
                           case -907405609:
                              throw null;
                        }
                     case 1688813536:
                        GrimCombatCoordinator.finishEmergencyMainhandBridgeAuthority(Long.parseUnsignedLong("3og294sjcfm9q", 32) ^ 4341550473288341817L);
                        cn.values();
                        return (boolean)((int)-939900504L ^ true);
                     case 1688813537:
                        return this.B(
                           new Box(
                              var1 - Double.longBitsToDouble(Long.parseUnsignedLong("7lq9hq70khs53", 32) ^ 4980415064164285550L),
                              var3 + Double.longBitsToDouble(Long.parseUnsignedLong("52e2oajg4jj1l", 32) ^ 8060494323070444740L),
                              var5 - Double.longBitsToDouble(Long.parseUnsignedLong("7o0jd6jmfkusm", 32) ^ 4897279731876411227L),
                              var1 + Double.longBitsToDouble(Long.parseUnsignedLong("4fugmfeajuoub", 32) ^ 8651092415248314118L),
                              var3 + Double.longBitsToDouble(Long.parseUnsignedLong("co9jgbheoqq86", 32) ^ -8345609517462099706L),
                              var5 + Double.longBitsToDouble(Long.parseUnsignedLong("4mg6ocurq90tk", 32) ^ 8409369130949955449L)
                           ),
                           List.of()
                        );
                  }
               }
            case -1262566111:
               ei.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("eottmnh99fge6", 32) ^ -3204391689895034426L),
                  (boolean)((int)-1215348082L ^ true),
                  (boolean)(0),
                  (boolean)((int)-1281314511L ^ true)
               );
               var10 = -518911227 / 7 / 8
                  - 1864685788;
         }
      }
   }

   public List<Box> y(double var1, double var3, double var5, dL var7) {
      int var14 = Math.max(
            455782003 / (13) + -1198309759 ^ 502265033, -1097247294
         )
         + (-1469882952);

      while (true) {
         switch (var14) {
            case 1727837048:
               return null;
            case 1727837049:
               Box var8 = R.ag(var1, Math.min(var3, var7.f()), var5);
               Box var9 = R.ag(var7.a(), var7.f(), var7.b());
               Box var10 = R.ah(var8, var9);
               if (!this.B(var10, List.of())) {
                  var14 = -526414587;
                  var14 = uU.aj(var14, 1260069558);
               } else {
                  var14 = 1988792087 / 2 - (893655487);
               }

               while (true) {
                  switch (var14) {
                     case 100740556:
                        List var11 = this.A(
                           Math.min(var8.minX, var9.minX),
                           Math.min(var8.minZ, var9.minZ),
                           Math.max(var8.maxX, var9.maxX),
                           Math.max(var8.maxZ, var9.maxZ),
                           var7.f(),
                           var7.f()
                        );
                        if (var11 == null) {
                           var14 = 289194973;
                           var14 = uU.ak(var14, 113802743);
                        } else {
                           var14 = (1559176888) + -1619061187 ^ -346985560;
                        }

                        label141:
                        while (true) {
                           switch (var14) {
                              case 390027098:
                                 double[] var15 = R.aj(var11);
                                 if (var15 == null) {
                                    var14 = Math.max(
                                          ((1039041741) - -27909268) * (683291157),
                                          -1793948699
                                       )
                                       - (-532987263)
                                       - -343648999;
                                    break;
                                 } else {
                                    var14 = Math.max(94717283, -520691074) * (-1222369745)
                                       + -1331337851
                                       - (-285775694)
                                       - -1737896360;

                                    while (true) {
                                       switch (var14) {
                                          case 396985768:
                                          default:
                                             Boolean var16 = ln.i(
                                                var15,
                                                var8.minX,
                                                var8.minY,
                                                var8.minZ,
                                                var8.maxX,
                                                var8.maxY,
                                                var8.maxZ,
                                                var9.minX,
                                                var9.minY,
                                                var9.minZ,
                                                var9.maxX,
                                                var9.maxY,
                                                var9.maxZ,
                                                var7.a(),
                                                var7.f(),
                                                var7.b()
                                             );
                                             if (var16 != null) {
                                                var14 = -346016527;
                                                var14 = uU.am(var14, -1954198751);

                                                List var10000;
                                                label128:
                                                while (true) {
                                                   switch (var14) {
                                                      case 1446581242:
                                                         fI.p(
                                                            (boolean)((int)-220851500L ^ true),
                                                            false,
                                                            (boolean)((int)-1959916201L ^ true),
                                                            Long.parseUnsignedLong("2rdoc89gaii16", 32) ^ 3294115131673888812L,
                                                            (boolean)(1),
                                                            Long.parseUnsignedLong("6vdlg0vpr7l20", 32) ^ 8049814932171248707L,
                                                            Long.parseUnsignedLong("bmg51o5oivfi2", 32) ^ -4953781737907831232L
                                                         );
                                                      case 1446581243:
                                                      default:
                                                         if (var16) {
                                                            var14 = 1468421650;
                                                            var14 = uU.ao(var14, 1848067100);
                                                         } else {
                                                            var14 = 1370168726;
                                                            var14 = uU.an(var14, -1648107194);
                                                         }
                                                         break;
                                                      case 1446581244:
                                                         var10000 = List.of(var10);
                                                         var14 = Math.max(1754860776, 2025557370)
                                                            ^ 159464095;
                                                         break label128;
                                                      case 1446581245:
                                                         var10000 = null;
                                                         var14 = 1754860776;
                                                         var14 = uU.ap(var14, -2047035697);
                                                         break label128;
                                                   }
                                                }

                                                while (true) {
                                                   switch (var14) {
                                                      case 1899673573:
                                                      default:
                                                         return var10000;
                                                      case 1899673574:
                                                         qY.f();
                                                         mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("5pgf6d5a081dc", 32) ^ 2060650169577506220L));
                                                         var14 = Math.max(
                                                                  (-863747534) * 348224597,
                                                                  -1631164814
                                                               )
                                                               * (-2099327343)
                                                            + (-1014180472);
                                                   }
                                                }
                                             }

                                             var14 = Math.max(
                                                   ((1039041741) - (-27909268)) * (683291157),
                                                   -1793948699
                                                )
                                                - -532987263
                                                - (-343648999);
                                             continue label141;
                                          case 396985769:
                                             fH.o(
                                                0,
                                                1,
                                                2,
                                                1,
                                                8,
                                                1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("424eusauqdkob", 32) ^ 87220833229394699L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("45a3st468p4bj", 32) ^ -191265643783483021L)
                                             );
                                             vE.n(1, 2, 2);
                                             var14 = Math.max(
                                                      Math.max(
                                                         Math.max(1057174931, 2099692340), -1528113013
                                                      ),
                                                      -633501732
                                                   )
                                                   / 9
                                                + (320652347);
                                       }
                                    }
                                 }
                              case 390027099:
                                 Iterator var12 = var11.iterator();
                                 var14 = 1296983255;
                                 var14 = uU.aq(var14, -2090280248);

                                 label115:
                                 while (true) {
                                    Box var13;
                                    switch (var14) {
                                       case 104824692:
                                          return null;
                                       case 104824693:
                                          var13 = (Box)var12.next();
                                          if (Math.abs(var13.maxY - var7.f())
                                             > Double.longBitsToDouble(Long.parseUnsignedLong("773fccd6t1l35", 32) ^ 5578012526139128980L)) {
                                             var14 = Math.max(
                                                   -785463500 - -1598043931 - (-1723348762),
                                                   37732851
                                                )
                                                - 3728269;
                                          } else {
                                             var14 = 1449108556;
                                             var14 = uU.ar(var14, 253507879);
                                          }
                                          break;
                                       case 104824694:
                                          return null;
                                       case 104824695:
                                       default:
                                          if (var12.hasNext()) {
                                             var14 = (1939661261 + (-84517264) ^ 17546426)
                                                   * -1768019745
                                                - 214667812;
                                          } else {
                                             var14 = -1571113129
                                                - -2095860427
                                                - 632295389
                                                - (-212372783);
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var14) {
                                          case 34004577:
                                             var14 = 1296983255;
                                             var14 = uU.aw(var14, -1339243089);
                                             continue label115;
                                          case 34004578:
                                             return null;
                                          case 34004579:
                                             if (C(var13, var9) >= Double.longBitsToDouble(Long.parseUnsignedLong("1j8kc3rgmpp5k", 32) ^ 2744652600803782863L)) {
                                                var14 = -101846432
                                                   + (339121438)
                                                   + (1442377988)
                                                   - (-1056469791)
                                                   + (1592849095);
                                             } else {
                                                var14 = (1822572537 - -264627319)
                                                      / 11
                                                   ^ 155817798;
                                             }
                                             break;
                                          case 34004580:
                                             if (D(
                                                List.of(var13),
                                                var7.a() - Double.longBitsToDouble(Long.parseUnsignedLong("1rgcbc73nkj61", 32) ^ 2481258201710809721L),
                                                var7.b() - Double.longBitsToDouble(Long.parseUnsignedLong("43o89nm7np08h", 32) ^ 9101689000803540905L),
                                                var7.a() + Double.longBitsToDouble(Long.parseUnsignedLong("cgcaakpighmac", 32) ^ -603496679981856780L),
                                                var7.b() + Double.longBitsToDouble(Long.parseUnsignedLong("dft3aj4be2c8b", 32) ^ -1703817748319817805L),
                                                var7.f()
                                             )) {
                                                var14 = -441423970
                                                   - (1744088411)
                                                   + (1793261924)
                                                   + (426255042);
                                             } else {
                                                var14 = -898472428;
                                                var14 = uU.av(var14, 682700183);
                                             }
                                             break;
                                          case 34004581:
                                             if (C(var13, var8) >= Double.longBitsToDouble(Long.parseUnsignedLong("chjm53m6dstt8", 32) ^ -622974505971588141L)) {
                                                var14 = 1978813140;
                                                var14 = uU.at(var14, 1987721261);
                                             } else {
                                                var14 = 295991558;
                                                var14 = uU.as(var14, 300094429);
                                             }
                                             break;
                                          case 34004582:
                                          default:
                                             var14 = (1296983255) + (211475470) ^ 1607876498;
                                             continue label115;
                                          case 34004583:
                                             if (C(var13, var8) >= Double.longBitsToDouble(Long.parseUnsignedLong("a6034vr09hqm4", 32) ^ -7166043662816173738L)) {
                                                var14 = 2105511743 * (-600535631) + -1104994091;
                                             } else {
                                                var14 = -898472428;
                                                var14 = uU.au(var14, 444326748);
                                             }
                                             break;
                                          case 34004584:
                                             return List.of(var10);
                                          case 34004585:
                                             return List.of(var10);
                                       }
                                    }
                                 }
                              case 390027100:
                                 throw null;
                              case 390027101:
                                 if (ln.a()) {
                                    var14 = 2135562802;
                                    var14 = uU.al(var14, 1529781031);
                                 } else {
                                    var14 = Math.max(
                                          (1039041741 - (-27909268)) * (683291157),
                                          -1793948699
                                       )
                                       - (-532987263)
                                       - -343648999;
                                 }
                                 break;
                              case 390027102:
                              default:
                                 return null;
                           }
                        }
                     case 100740557:
                     default:
                        return null;
                     case 100740558:
                        ci.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("1buan0dqm5jol", 32) ^ 6195078434790756117L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d2bkp571f146", 32) ^ 5102706785758184582L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("98nqq39c6mbdq", 32) ^ 3147833733754334650L),
                           Float.intBitsToFloat(1082130432),
                           Float.intBitsToFloat(0),
                           Double.longBitsToDouble(Long.parseUnsignedLong("55i10s1k8b1h4", 32) ^ 1337886712504092196L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fiibcemjcm3or", 32) ^ -4127148330943049957L)
                        );
                        var14 = (1765180733 - (1869641186)) / 13
                           + 190157261;
                  }
               }
            case 1727837050:
            default:
               if (Math.abs(var3 - var7.f()) > Double.longBitsToDouble(Long.parseUnsignedLong("69tj2s8541b75", 32) ^ 6575844808385804446L)) {
                  var14 = ((1671844769) - -784348138 ^ -703457303) * 1634637121
                     + (20906134);
               } else {
                  var14 = -1583679887;
                  var14 = uU.ai(var14, -652414022);
               }
               break;
            case 1727837051:
               dp.a();
               bR.d(1, Double.longBitsToDouble(Long.parseUnsignedLong("4u64udit9foom", 32) ^ -1082941520558431466L));
               var14 = Math.max(Math.max(-42650519, 152551707), -2013373592)
                  ^ 237006529;
         }
      }
   }

   private boolean z(dL var1, dL var2) {
      int var12 = 1469795756;
      var12 = uU.U(var12, 596500187);
      double var3;
      double var5;
      double var7;
      double var9;
      List var11;

      var12 = switch (var12) {
         case -46150266 -> throw null;
         default -> {
            var3 = Math.min(var1.a(), var2.a()) - Double.longBitsToDouble(Long.parseUnsignedLong("dc59s0ujcq6ri", 32) ^ -1598418435302027511L);
            var5 = Math.max(var1.a(), var2.a()) + Double.longBitsToDouble(Long.parseUnsignedLong("bk420vbmdneoe", 32) ^ -8803347481087332491L);
            var7 = Math.min(var1.b(), var2.b()) - Double.longBitsToDouble(Long.parseUnsignedLong("8nv7befd4kkv", 32) ^ 4295200095466178276L);
            var9 = Math.max(var1.b(), var2.b()) + Double.longBitsToDouble(Long.parseUnsignedLong("3b26uubn522rc", 32) ^ 742148442972692247L);
            var11 = this.A(var3, var7, var5, var9, var1.f(), var1.f());
            if (var11 != null) {
               yield ((-1635918510 + (-1167459937)) / (9) + 268612551)
                     / 3
                  - -76261660;
            } else {
               yield 2078063182 - 1408188614 + -448831359;
            }
         }
      };

      while (true) {
         int var10000;
         switch (var12) {
            case 221043207:
               var10000 = 1;
               var12 = 1688419376;
               var12 = uU.T(var12, -588611791);
               break;
            case 221043208:
            default:
               if (!D(var11, var3, var7, var5, var9, var1.f())) {
                  var12 = (
                        Math.max(-1857600094, -1480893596) + (466502461)
                           ^ -948956830
                     )
                     - (-137579079);
               } else {
                  var12 = -1716500293 - -300515460 + 1637028040;
               }
               continue;
            case 221043209:
               var10000 = 0;
               var12 = (1688419376) * -2073544333 + -418376286;
               break;
            case 221043210:
               if (this.w(R.ag(var1.a(), var1.f(), var1.b()), R.ag(var2.a(), var2.f(), var2.b()), var1.f())) {
                  var12 = (-1716500293) - -300515460 + (1637028040);
               } else {
                  var12 = 2078063182 - (1408188614) + (-448831359);
               }
               continue;
            case 221043211:
               throw null;
         }

         while (true) {
            switch (var12) {
               case -1471492302:
               default:
                  return (boolean)var10000;
               case -1471492301:
                  dz.r(1, 32, 7, 1000);
                  var12 = -1725477725;
                  var12 = uU.S(var12, 1605110123);
            }
         }
      }
   }

   private List<Box> A(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var18 = 1646164589 - 2017317281;
      switch (var18) {
         case -371152692:
         default:
            ArrayList var13 = new ArrayList();
            int var14 = (int)Math.floor(var1);
            var18 = 1410743046 - -1190610926 - 531030902;

            label59:
            while (true) {
               switch (var18) {
                  case 2070323068:
                     int var15 = (int)Math.floor(var3);
                     var18 = 1345061871;
                     var18 = uU.aU(var18, -1710726937);

                     label57:
                     while (true) {
                        switch (var18) {
                           case -1684351344:
                           default:
                              if (var15 <= Math.floor(var7 - Double.longBitsToDouble(Long.parseUnsignedLong("cqdon5205ium", 32) ^ 4074983661561291559L))) {
                                 var18 = Math.max(903294547, -1020044449)
                                    + (2103573092)
                                    - 396251685;
                              } else {
                                 var18 = (1048203853 - 511435354)
                                       * 1305635529
                                       * (46618107)
                                    ^ 1180191130;
                              }
                              break;
                           case -1684351343:
                              eH.V(
                                 -1,
                                 8,
                                 3948,
                                 0,
                                 12,
                                 2
                              );
                              return null;
                           case -1684351342:
                              int var16 = (int)Math.floor(var9) - 2;
                              var18 = -1147435220;
                              var18 = uU.aV(var18, -845086904);

                              while (true) {
                                 switch (var18) {
                                    case -2079501769:
                                       throw null;
                                    case -2079501768:
                                       ii var17 = this.a.cell(new BlockPos(var14, var16, var15));
                                       if (var17 == null) {
                                          var18 = 1897252132;
                                          var18 = uU.aZ(var18, 790473195);
                                       } else {
                                          var18 = 2030981283;
                                          var18 = uU.aY(var18, 94466327);
                                       }

                                       switch (var18) {
                                          case -746441408:
                                             ed.q(
                                                Float.intBitsToFloat(1056964608),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4rv970adpvnic", 32) ^ 8218267787175386700L)
                                             );
                                          case -746441406:
                                          default:
                                             return null;
                                          case -746441407:
                                             var13.addAll(var17.a());
                                             var16++;
                                             var18 = -1147435220 ^ -1618593400 ^ -1609503586;
                                             continue;
                                       }
                                    case -2079501767:
                                       var15++;
                                       var18 = (1345061871) * 1203913573 * 155055195
                                          - 485359129;
                                       continue label57;
                                    case -2079501766:
                                    default:
                                       if (var16 <= Math.floor(var11)) {
                                          var18 = -2064519317;
                                          var18 = uU.aX(var18, -1540851713);
                                       } else {
                                          var18 = 1182939790;
                                          var18 = uU.aW(var18, 1890655374);
                                       }
                                 }
                              }
                           case -1684351341:
                              var14++;
                              var18 = (1410743046) - -1190610926 - (531030902);
                              continue label59;
                        }
                     }
                  case 2070323069:
                     return var13;
                  case 2070323070:
                  default:
                     if (var14 <= Math.floor(var5 - Double.longBitsToDouble(Long.parseUnsignedLong("3bdukfcbtqkju", 32) ^ 816045223430732431L))) {
                        var18 = 1145205592;
                        var18 = uU.aT(var18, 452916196);
                     } else {
                        var18 = -997508108 - 1896984194 - (-669848075);
                     }
                     break;
                  case 2070323071:
                     px.values();
                     U.g(12, 8, 0, 8, 0);
                     return null;
               }
            }
         case -371152691:
            return gQ.l();
      }
   }

   private boolean B(Box var1, List<Box> var2) {
      int var7 = 999413627;
      var7 = uU.eG(var7, 1871929632);

      while (true) {
         switch (var7) {
            case -1909388434:
               tk.a(2);
               var7 = -1265296709 - (-696653128) - (199427736);
               break;
            case -1909388433:
            default:
               if (R.ai(var1, var2)) {
                  var7 = (
                        Math.max(
                              1065174386 / (14), -2110971008
                           )
                           ^ -403919081
                     )
                     - 1429426762;
               } else {
                  var7 = Math.max(380903656, 970136087) ^ -1209921177;
               }
               break;
            case -1909388432:
               int var3 = (int)Math.floor(var1.minX) - 2;
               var7 = 1501757951 / (6) / (2) / 4
                  - (-1138739729);

               label87:
               while (true) {
                  switch (var7) {
                     case 1170026349:
                        oU.d(Double.longBitsToDouble(Long.parseUnsignedLong("bkh6smuhr7nco", 32) ^ 8810409452327132568L));
                        pc.l(
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(-1090519040),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(-1082130432)
                        );
                        return (boolean)fg.k(2, 100, 0, 0);
                     case 1170026350:
                        return (boolean)((int)561494416L ^ true);
                     case 1170026351:
                        int var4 = (int)Math.floor(var1.minZ) - (2);
                        var7 = -1244569728;
                        var7 = uU.ey(var7, 1276624482);

                        label84:
                        while (true) {
                           switch (var7) {
                              case -112335154:
                                 throw null;
                              case -112335153:
                                 int var5 = (int)Math.floor(var1.minY) - (2);
                                 var7 = ((1364473606) + (2056655858)) * (-239251617)
                                    - -2128035051;

                                 label78:
                                 while (true) {
                                    ii var6;
                                    switch (var7) {
                                       case 1224972016:
                                          var4++;
                                          var7 = -1244569728 ^ -548599787 ^ -1814974140;
                                          continue label84;
                                       case 1224972017:
                                          var6 = this.a.cell(new BlockPos(var3, var5, var4));
                                          if (var6 != null) {
                                             var7 = -1197316312;
                                             var7 = uU.eD(var7, 319963085);
                                          } else {
                                             var7 = -1376256019;
                                             var7 = uU.eC(var7, -1138251379);
                                          }
                                          break;
                                       case 1224972018:
                                          gC.h(16, 100, -1);
                                          var7 = (-110949366)
                                             - 1044062936
                                             + (-1217687964)
                                             + 488105234;
                                          continue;
                                       case 1224972019:
                                       default:
                                          if (var5 <= Math.floor(var1.maxY) + Double.longBitsToDouble(Long.parseUnsignedLong("1l2ol6lrphsrs", 32) ^ 6524331804560257916L)
                                             )
                                           {
                                             var7 = 638560282;
                                             var7 = uU.eB(var7, 1732794747);
                                          } else {
                                             var7 = -1751470124;
                                             var7 = uU.eA(var7, 528661519);
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var7) {
                                          case 350575426:
                                             throw null;
                                          case 350575427:
                                          default:
                                             if (R.ai(var1, var6.b())) {
                                                var7 = -1376256019 * -1479229467 * (-1735072315)
                                                   + (-1555770902)
                                                   + (-571778667);
                                             } else {
                                                var7 = 329216938;
                                                var7 = uU.eE(var7, 1394095238);
                                             }
                                             break;
                                          case 350575428:
                                             return (boolean)(0);
                                          case 350575429:
                                             var5++;
                                             var7 = ((1364473606) + 2056655858) * -239251617
                                                - (-2128035051);
                                             continue label78;
                                       }
                                    }
                                 }
                              case -112335152:
                                 var3++;
                                 var7 = 1501757951;
                                 var7 = uU.eF(var7, -761213973);
                                 continue label87;
                              case -112335151:
                              default:
                                 if (var4 <= Math.floor(var1.maxZ) + Double.longBitsToDouble(Long.parseUnsignedLong("7fvsi1tb0kia", 32) ^ 4881898218556772938L)) {
                                    var7 = (911912307) - (2019529286) + 995281826;
                                 } else {
                                    var7 = -7547228;
                                    var7 = uU.ez(var7, -577143948);
                                 }
                           }
                        }
                     case 1170026352:
                     default:
                        if (var3 <= Math.floor(var1.maxX) + Double.longBitsToDouble(Long.parseUnsignedLong("bascdbc5mddr4", 32) ^ -760671439876081820L)) {
                           var7 = -1771348775 / 8 + 2040740764
                              ^ 701335639;
                        } else {
                           var7 = -600808072;
                           var7 = uU.ex(var7, 1302327795);
                        }
                  }
               }
            case -1909388431:
               return (boolean)((int)-1823957594L ^ true);
         }
      }
   }

   private static double C(Box var0, Box var1) {
      return Math.max(
            Double.longBitsToDouble(Long.parseUnsignedLong("71fn5vhf7ehts", 32) ^ 8124183649902348220L), Math.min(var0.maxX, var1.maxX) - Math.max(var0.minX, var1.minX)
         )
         * Math.max(
            Double.longBitsToDouble(Long.parseUnsignedLong("bobdv32ril404", 32) ^ -4887039907753979900L),
            Math.min(var0.maxZ, var1.maxZ) - Math.max(var0.minZ, var1.minZ)
         );
   }

   public static boolean D(List<Box> var0, double var1, double var3, double var5, double var7, double var9) {
      int var23 = Math.max(
            (1259086260 - (-757266590)) * (-449515465) + 899797509,
            -1258558471
         )
         ^ 553039801;

      label214:
      while (true) {
         TreeSet var11;
         Iterator var12;
         switch (var23) {
            case -1008472550:
            default:
               if (ln.a()) {
                  var23 = (-2130172127) - (91199289) + 1212898868;
               } else {
                  var23 = Math.max((543069598) - (-1849983780), -371788415)
                        * 1814170841
                     + 476683710
                     - -1436559879;
               }
               continue;
            case -1008472549:
               break label214;
            case -1008472548:
               if (var0 != null) {
                  var23 = (331865031) + (1254492563) ^ -260458271 ^ 1830269862;
               } else {
                  var23 = 543069598;
                  var23 = uU.bB(var23, 819709626);
               }
               continue;
            case -1008472547:
               double[] var24 = R.aj(var0);
               if (var24 != null) {
                  var23 = 1256567337;
                  var23 = uU.bC(var23, 205729815);
                  switch (var23) {
                     case 161124653:
                        x.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("f5k96clcldr4h", 32) ^ 5557765631884323985L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ftt5ea07jur1g", 32) ^ 4685061171248589872L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8tlq8i7c1v02c", 32) ^ 3541879423183585356L)
                        );
                        hI.g(0);
                     case 161124652:
                     default:
                        Boolean var26 = ln.d(var24, var1, var3, var5, var7, var9);
                        if (var26 != null) {
                           var23 = ((-1078275687) - (1611569885)) * 1001053317 + 1316333633;
                           switch (var23) {
                              case -1362122772:
                                 sk.t(
                                    Float.intBitsToFloat(1098907648),
                                    Float.intBitsToFloat(-1082130432),
                                    Float.intBitsToFloat(-1090519040),
                                    Float.intBitsToFloat(1073741824)
                                 );
                                 return (boolean)(0);
                              case -1362122771:
                              default:
                                 return var26;
                           }
                        }

                        var23 = 543069598;
                        var23 = uU.bD(var23, -715233814);
                  }
               } else {
                  var23 = Math.max(543069598 - -1849983780, -371788415)
                        * 1814170841
                     + 476683710
                     - -1436559879;
               }
               continue;
            case -1008472546:
               var11 = new TreeSet();
               var11.add(var1);
               var11.add(var5);
               var12 = var0.iterator();
               var23 = ((607020518) + -454853421 + (-210373511))
                     / (13)
                     / 6
                  + (752397300);
         }

         label212:
         while (true) {
            switch (var23) {
               case 751651064:
               default:
                  if (var12.hasNext()) {
                     var23 = -1437686894;
                     var23 = uU.bF(var23, 1082089774);
                  } else {
                     var23 = -1562587771;
                     var23 = uU.bE(var23, -1522836955);
                  }
                  break;
               case 751651065:
                  Box var27 = (Box)var12.next();
                  if (Math.abs(var27.maxY - var9) > Double.longBitsToDouble(Long.parseUnsignedLong("3f4hdu58lkhip", 32) ^ 681966885280493224L)) {
                     var23 = 607020518;
                     var23 = uU.bG(var23, -263038952);
                     break;
                  } else {
                     var23 = -1940727276;
                     var23 = uU.bH(var23, -1317188757);

                     while (true) {
                        switch (var23) {
                           case -1275067865:
                           default:
                              if (var27.maxX <= var1) {
                                 var23 = 607020518;
                                 var23 = uU.bI(var23, -1106600230);
                                 continue label212;
                              }

                              var23 = (-1835613166 / (15) ^ 13476688)
                                 + (1923864466)
                                 + (-1318005122)
                                 + -1754644692;
                              break;
                           case -1275067864:
                              throw null;
                           case -1275067863:
                              if (var27.minX >= var5) {
                                 var23 = (837097221)
                                       / (2)
                                       / 12
                                       / 11
                                    ^ -1271898067;
                              } else {
                                 var23 = 129982930;
                                 var23 = uU.bJ(var23, -1261348158);
                              }
                              break;
                           case -1275067862:
                              var11.add(Math.max(var1, var27.minX));
                              var11.add(Math.min(var5, var27.maxX));
                              var23 = (607020518 + (-454853421) + -210373511)
                                    / 13
                                    / 6
                                 + 752397300;
                              continue label212;
                           case -1275067861:
                              var23 = 607020518;
                              var23 = uU.bK(var23, -846603261);
                              continue label212;
                        }
                     }
                  }
               case 751651066:
                  break label214;
               case 751651067:
                  Double var25 = null;
                  Iterator var13 = var11.iterator();
                  var23 = Math.max(1039240425, 1415561554) / 14
                     ^ -50800958;

                  label193:
                  while (true) {
                     switch (var23) {
                        case -84017103:
                        default:
                           if (var13.hasNext()) {
                              var23 = 1728603363;
                              var23 = uU.bM(var23, 1058990114);
                           } else {
                              var23 = 617984094;
                              var23 = uU.bL(var23, -458389876);
                           }
                           break;
                        case -84017102:
                           throw null;
                        case -84017101:
                           double var14 = (Double)var13.next();
                           if (var25 == null) {
                              var23 = (Math.max(1084915990, -1922032910) ^ -757447723)
                                 - 166165625;
                           } else {
                              var23 = Math.max(
                                    Math.max(
                                       Math.max(-1358019634 / 7, 1652767652), 1042284456
                                    ),
                                    1102119248
                                 )
                                 - -637930152;
                           }

                           switch (var23) {
                              case -2004269494:
                              default:
                                 var25 = var14;
                                 var23 = Math.max(1039240425, 1415561554) / (14)
                                    ^ -50800958;
                                 continue;
                              case -2004269493:
                                 GuiDraw.mixJava(
                                    3, 5, Float.intBitsToFloat(1120403456)
                                 );
                                 vi.d(2);
                                 return GrimCombatCoordinator.pp$2ef9c39d$cleanInventoryWindowAvailable();
                              case -2004269492:
                                 double var16 = (var25 + var14) * Double.longBitsToDouble(Long.parseUnsignedLong("3apa6l8fhafpj", 32) ^ 758089808761667379L);
                                 ArrayList var18 = new ArrayList();
                                 Iterator var19 = var0.iterator();
                                 var23 = 822073835;
                                 var23 = uU.bN(var23, 251098599);

                                 label186:
                                 while (true) {
                                    Box var20;
                                    switch (var23) {
                                       case 841682940:
                                          var20 = (Box)var19.next();
                                          if (Math.abs(var20.maxY - var9) <= Double.longBitsToDouble(Long.parseUnsignedLong("cd9h8n2k5oh4k", 32) ^ -557654649037968283L)
                                             )
                                           {
                                             var23 = Math.max(
                                                   ((-1943118530) + (2140916230)) / (11),
                                                   -1708785095
                                                )
                                                - -989676631;
                                          } else {
                                             var23 = 557067011;
                                             var23 = uU.bP(var23, -579701642);
                                          }
                                          break;
                                       case 841682941:
                                          var18.sort((var0x, var1x) -> Double.compare(var0x.minZ, var1x.minZ));
                                          double var28 = var3;
                                          Iterator var21 = var18.iterator();
                                          var23 = 257223822;
                                          var23 = uU.bY(var23, 1195484191);

                                          label176:
                                          while (true) {
                                             Box var22;
                                             switch (var23) {
                                                case -292194865:
                                                default:
                                                   if (var21.hasNext()) {
                                                      var23 = -1003017833;
                                                      var23 = uU.bZ(var23, -1680923656);
                                                   } else {
                                                      var23 = 1915013176 / 15
                                                            + (705845408)
                                                            - -521561804
                                                         ^ -1101940463;
                                                   }
                                                   continue;
                                                case -292194864:
                                                   var22 = (Box)var21.next();
                                                   if (var22.minZ > var28 + 1.0E-5) {
                                                      var23 = -347697236;
                                                      var23 = uU.ca(var23, 69999069);
                                                   } else {
                                                      var23 = (
                                                            748674969 - (-809212654) - (-645041956)
                                                               ^ -933729656
                                                         )
                                                         + (1466330904);
                                                   }
                                                   break;
                                                case -292194863:
                                                   throw null;
                                                case -292194862:
                                                   return (boolean)(0);
                                                case -292194861:
                                                   var25 = var14;
                                                   var23 = Math.max(1039240425, 1415561554) / 14 ^ -50800958;
                                                   continue label193;
                                                case -292194860:
                                                   if (var28 < var7 - Double.longBitsToDouble(Long.parseUnsignedLong("9fcu54oeibilv", 32) ^ -6244454654243593650L)) {
                                                      var23 = (778139856) + 291987735 + (-1362322453);
                                                   } else {
                                                      var23 = (
                                                            -1874383401 ^ 189594083 ^ 1132320298
                                                         )
                                                         + -2103185377
                                                         + -1820621930;
                                                   }
                                                   continue;
                                             }

                                             while (true) {
                                                switch (var23) {
                                                   case -1568878023:
                                                      var23 = 1915013176
                                                               / (15)
                                                            + 705845408
                                                            - -521561804
                                                         ^ -1101940463;
                                                      continue label176;
                                                   case -1568878022:
                                                      pk.p(1, 2, 12);
                                                      bB.p(
                                                         (boolean)((int)326266058L ^ true),
                                                         Float.intBitsToFloat(-1082130432),
                                                         2,
                                                         -5
                                                      );
                                                   case -1568878021:
                                                      var28 = Math.max(var28, var22.maxZ);
                                                      if (var28 >= var7 - 1.0E-5) {
                                                         var23 = ((-37567550) - (187582333))
                                                               * (-2113975043)
                                                            ^ -48062968;
                                                      } else {
                                                         var23 = -2049583059
                                                               / 4
                                                               / (2)
                                                            ^ 1388734778;
                                                      }
                                                      break;
                                                   case -1568878020:
                                                      var23 = 257223822;
                                                      var23 = uU.cb(var23, 1682416892);
                                                      continue label176;
                                                   case -1568878019:
                                                   default:
                                                      return (boolean)(0);
                                                }
                                             }
                                          }
                                       case 841682942:
                                          throw null;
                                       case 841682943:
                                       default:
                                          if (var19.hasNext()) {
                                             var23 = -1002786788 - (-1844469728);
                                          } else {
                                             var23 = 216646901;
                                             var23 = uU.bO(var23, -1648947001);
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var23) {
                                          case 1007658235:
                                             var23 = 822073835;
                                             var23 = uU.bX(var23, 791258421);
                                             continue label186;
                                          case 1007658236:
                                             var18.add(var20);
                                             var23 = 557067011;
                                             var23 = uU.bW(var23, 1430378431);
                                             break;
                                          case 1007658238:
                                             nd.k(Long.parseUnsignedLong("d8trtrv16kn3b", 32) ^ -3136900215447331734L);
                                             ci.n(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4qkkq72dqrd3r", 32) ^ 940014515157578875L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5u3vcojeovbdq", 32) ^ 6989565476977225146L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("d4iu0shf7od4n", 32) ^ -1316246379005463401L),
                                                Float.intBitsToFloat(1073741824),
                                                Float.intBitsToFloat(1065353216),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("1i3ddsk4ule0g", 32) ^ -6413779095080224752L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4q0fu56vrfvel", 32) ^ 5548995671160782293L)
                                             );
                                          case 1007658237:
                                             if (var20.maxZ > var3) {
                                                var23 = 886456761;
                                                var23 = uU.bV(var23, 1811866646);
                                             } else {
                                                var23 = 557067011;
                                                var23 = uU.bU(var23, 718502273);
                                             }
                                             break;
                                          case 1007658239:
                                             if (var20.minZ < var7) {
                                                var23 = Math.max(
                                                            732992026 + (650878503), 719025136
                                                         )
                                                         * (1109125261)
                                                      - -245003608
                                                   ^ -577153575;
                                             } else {
                                                var23 = (557067011) * 1170045013
                                                   ^ 200243552
                                                   ^ 1028813412;
                                             }
                                             break;
                                          case 1007658240:
                                          default:
                                             if (var20.minX <= var16) {
                                                var23 = -714131064;
                                                var23 = uU.bR(var23, 1932593433);
                                             } else {
                                                var23 = 557067011;
                                                var23 = uU.bQ(var23, -2093231832);
                                             }
                                             break;
                                          case 1007658241:
                                             if (var20.maxX >= var16) {
                                                var23 = -2144142207;
                                                var23 = uU.bT(var23, -1760372673);
                                             } else {
                                                var23 = 557067011;
                                                var23 = uU.bS(var23, 1938314767);
                                             }
                                       }
                                    }
                                 }
                           }
                        case -84017100:
                           return (boolean)((int)-1540420233L ^ true);
                     }
                  }
            }
         }
      }

      sg.a();
      iC.j(14, 10, 10787, -1);
      return (boolean)((int)24531927L ^ true);
   }

}
