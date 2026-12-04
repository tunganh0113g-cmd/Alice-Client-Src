package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.OptimizationBridge;
import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.utils.ReportOnce;
import com.nnpg.aliceclient.utils.SlotUtils;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class sC {
   private static final int a = 8192;
   private static final int b = 8192;
   private static final int c = 32;
   private static qu d;
   private static aU e;
   private static final qQ f = new qQ();
   private static final jR g = new jR();
   private static final mP h = new mP(16384);
   private static long i;
   private static final qQ j = new qQ();
   private static List<Object> k;
   private static List<rT> l = List.of();
   private static sy<BlockState> m;
   private static aU n;
   private static final qQ o = new qQ();
   private static Iterator<sA<BlockState>> p;
   private static final Map<Integer, Map<Item, Integer>> q = new TreeMap<>();
   private static final Map<Integer, Map<Item, Integer>> r = new TreeMap<>();
   private static final Map<Integer, Map<Item, Integer>> s = new TreeMap<>();
   private static final Map<Integer, BlockPos> t = new TreeMap<>();
   private static fO u = fO.a();
   private static boolean v;
   private static int w = -2147483648;
   private static final Set<Item> x = new LinkedHashSet<>();
   private static final Map<BlockPos, String> y = new HashMap<>();
   private static final Map<String, Integer> z = new TreeMap<>();
   private static Map<String, Integer> A = Map.of();
   private static final Set<BlockPos> B = new LinkedHashSet<>();
   private static final Map<BlockPos, nP> C = new HashMap<>();
   private static final Map<Integer, LongLinkedOpenHashSet> D = new TreeMap<>();
   private static final int E = 4;
   private static final Long2ObjectOpenHashMap<LongLinkedOpenHashSet> F = new Long2ObjectOpenHashMap();
   private static volatile vQ G;
   private static volatile Consumer<Throwable> H;
   private static final Logger I = LoggerFactory.getLogger("ALICE AutoBuild");
   private static long J;
   private static boolean K;
   public static volatile String L = "";
public static void a() {
      b(new N());
   }

   public static void b(Consumer<Throwable> var0) {
      H = var0;
   }

private static boolean d(BooleanSupplier var0) {
      int var2 = ((-1371715298) + -1589883351 ^ 1793589360) + (-776887338);
      switch (var2) {
         case -146588916:
            gC.h(0, 0, -5);
            sZ.y();
         case -146588915:
         default:
            boolean var10000;
            try {
               var10000 = var0.getAsBoolean();
            } catch (RuntimeException | LinkageError var3) {
               var2 = 915655882 + (-496495870);
               switch (var2) {
                  case 419160011:
                     eM.l(1);
                     return (boolean)(0);
                  case 419160012:
                  default:
                     c(var3);
                     return (boolean)((int)-1904100556L ^ true);
               }
            }

            var2 = 905957035;
            var2 = lM.f(var2, -1156987205);
            switch (var2) {
               case -709120688:
                  gn.n(
                     4,
                     1000,
                     0,
                     15,
                     127,
                     -2
                  );
                  hu.f();
               case -709120689:
               default:
                  return var10000;
            }
      }
   }

   public static void e(vQ var0) {
      int var1 = -932535358;
      var1 = lM.cq(var1, 48455452);

      while (true) {
         switch (var1) {
            case -1267054110:
               mD.i(Float.intBitsToFloat(0), Float.intBitsToFloat(1073741824));
            case -1267054109:
            default:
               break;
            case -1267054108:
               return;
            case -1267054107:
               G = var0;
               g();
               return;
         }

         if (G == var0) {
            var1 = Math.max(
                  (-1729132503 + (-428848098) ^ 1256243160) - (277587511),
                  -2026816753
               )
               + -1891203972;
         } else {
            var1 = Math.max(Math.max(441985585, 631620567), 2129487603) + (898425586);
         }
      }
   }

   public static void f() {
e = null;
      f.k = null;
      g.n();
      h.g();
      i = i + (Long.parseUnsignedLong("3p16vg17afsl4", 32) ^ 4360856081369920165L);
   }

   public static void g() {
      f();
   }

   public static void h() {
      C.forEach((var0, var1) -> {
         if (var1.e() != null) {
            B.add(var0);
         }
      });
   }

   public static boolean i(BlockState var0) {
      int var1 = (Math.max(1735603913, -1089897771) ^ 478638136)
            / (4)
            / (2)
         ^ 644757284;

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 688963575:
               if (x.contains(qY.N(var0))) {
                  var1 = (1657394386) * (-1742685151) + -360572698;
               } else {
                  var1 = 1947786252;
                  var1 = lM.aj(var1, -1053921290);
               }
               break;
            case 688963576:
               var10000 = 1;
               var1 = 1536620721;
               var1 = lM.ak(var1, 1341763583);
               break label25;
            case 688963577:
               sZ.D();
               com.nnpg.aliceclient.access.b.t.a();
            case 688963574:
               var10000 = 0;
               var1 = 1536620721;
               var1 = lM.al(var1, -1932087243);
               break label25;
            case 688963578:
            default:
               if (var0 != null) {
                  var1 = 442885168;
                  var1 = lM.ai(var1, -1643588954);
               } else {
                  var1 = 1947786252;
                  var1 = lM.ah(var1, -1580974974);
               }
         }
      }

      switch (var1) {
         case -644456048:
            throw null;
         case -644456047:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean j(Item var0) {
      return x.contains(var0);
   }

   public static Map<String, Integer> k() {
      int var0 = (604705768 + (337503938)) / (3) * 315015993
         - 619819136
         - (1423435843);

      Map var10000;
      label20:
      while (true) {
         switch (var0) {
            case -1262867494:
               var10000 = Map.of();
               var0 = -1678321242;
               var0 = lM.bK(var0, 1478448088);
               break label20;
            case -1262867493:
            default:
               if (u.f()) {
                  var0 = Math.max((1790735540) * -1026015101, 1189238775)
                     + 1842861030;
               } else {
                  var0 = Math.max(
                        (1549161668) * 1407130167 - (1913769492), -1291082328
                     )
                     - (-2094503310)
                     + (-2066288476);
               }
               break;
            case -1262867492:
               cu.values();
               var0 = 701657455;
               var0 = lM.bI(var0, 1226520923);
               break;
            case -1262867491:
               var10000 = A;
               var0 = -1678321242;
               var0 = lM.bJ(var0, 1375107010);
               break label20;
         }
      }

      switch (var0) {
         case 1795821053:
            qY.k();
            return null;
         case 1795821054:
         default:
            return var10000;
      }
   }

   private static void l(BlockPos var0, String var1) {
      label35: {
         int var3 = -566627253 - (812573194);
         String var2;
         switch (var3) {
            case -1379200448:
               break label35;
            case -1379200447:
            default:
               var2 = y.put(var0.toImmutable(), var1);
               if (var1.equals(var2)) {
                  var3 = 880175076;
                  var3 = lM.aI(var3, -1621758438);
               } else {
                  var3 = (199723150)
                        * (1426251151)
                        * (571029003)
                        * (1805667645)
                     - (1553889072);
               }
         }

         label34:
         while (true) {
            switch (var3) {
               case -760214339:
                  n(var2, -1);
                  var3 = Math.max(541055965 - -1279687448, 231306234)
                     - -1714009548;
                  break;
               case -760214338:
                  if (var2 != null) {
                     var3 = Math.max(-627151569, -227201222)
                        ^ 2118684576
                        ^ 1586342951;
                  } else {
                     var3 = 541055965;
                     var3 = lM.aJ(var3, -1325030576);
                  }
                  break;
               case -760214337:
                  break label34;
               case -760214336:
               default:
                  return;
               case -760214335:
                  n(var1, 1);
                  return;
            }
         }
      }

      gn.m(-1, (boolean)((int)-1740640937L ^ true));
   }

   private static void m(BlockPos var0) {
      label24: {
         int var2 = (-948644849) * (-800364977) + -239652285 - 461115230;
         String var1;
         switch (var2) {
            case 1076596102:
            default:
               var1 = y.remove(var0);
               if (var1 != null) {
                  var2 = Math.max(1237708522 / (5), -1598675525)
                     - 546195313
                     + (1861253072)
                     + -1445448448;
               } else {
                  var2 = Math.max(
                        (-134042578 - (937808661) + -1002029922)
                           * 66289101,
                        788750519
                     )
                     - (671599503);
               }
               break;
            case 1076596103:
               break label24;
         }

         label23:
         while (true) {
            switch (var2) {
               case 117151014:
                  break label23;
               case 117151015:
               default:
                  n(var1, -1);
                  var2 = -134042578;
                  var2 = lM.fT(var2, -523791946);
                  break;
               case 117151016:
                  return;
            }
         }
      }

      uR.c();
   }

   private static void n(String var0, int var1) {
      int var3 = 1816927391;
      var3 = lM.e(var3, -543645967);

      while (true) {
         switch (var3) {
            case 1988449268:
               as.a();
               var3 = -1959168051;
               var3 = lM.a(var3, 606087144);
               break;
            case 1988449269:
            default:
               int var2 = z.getOrDefault(var0, 0) + var1;
               if (var2 > 0) {
                  var3 = Math.max(-1915374639, -47728567) * -1523214093
                     + (578237752);
               } else {
                  var3 = -1743455161;
                  var3 = lM.b(var3, -1572963547);
               }

               while (true) {
                  switch (var3) {
                     case 951286401:
                        throw null;
                     case 951286402:
                        return;
                     case 951286403:
                     default:
                        z.put(var0, var2);
                        var3 = 1546230449;
                        var3 = lM.c(var3, 1951237039);
                        break;
                     case 951286404:
                        z.remove(var0);
                        var3 = 1546230449;
                        var3 = lM.d(var3, -878579098);
                  }
               }
         }
      }
   }

public static void p(Set<Item> var0) {
      x.addAll(var0);
      C.forEach((var1, var2) -> {
         if (var0.contains(var2.a()) || var2.e() != null && var0.contains(var2.e())) {
            B.add(var1);
         }
      });
   }

   public static void q(int var0) {
      int var2 = 40424322;
      var2 = lM.ag(var2, 1497584717);

      while (true) {
         switch (var2) {
            case -424010240:
               if (!m.i) {
                  var2 = 746164207;
                  var2 = lM.af(var2, -1820853102);
               } else {
                  var2 = Math.max(Math.max(1719329521, 1266717704), 1179798904)
                     - 2143339760;
               }
               break;
            case -424010239:
               w = var0;
               Iterator var1 = m.b
                  .entrySet()
                  .stream()
                  .filter(var1x -> (boolean)(var1x.getKey() >= var0 ? (int)2040481064L ^ true : (int)243815672L ^ true))
                  .flatMap(var0x -> var0x.getValue().values().stream())
                  .iterator();
               p = r(p, var0, var1);
               v = u.f();
               return;
            case -424010238:
               if (m != null) {
                  var2 = -1651592328 + (-1091624827) + (-1975760381);
               } else {
                  var2 = 746164207;
                  var2 = lM.ae(var2, 628967024);
               }
               break;
            case -424010237:
               if (var0 > w) {
                  var2 = -1660666528;
                  var2 = lM.ad(var2, 513108386);
               } else {
                  var2 = ((746164207 - 576608137) * -569062027 ^ 2072227573) + -1448590439;
               }
               break;
            case -424010236:
               return;
            case -424010235:
               return;
            case -424010234:
               if (var0 != Integer.MAX_VALUE) {
                  var2 = 503089677;
                  var2 = lM.ac(var2, 1995679020);
               } else {
                  var2 = 746164207;
                  var2 = lM.ab(var2, 1298942752);
               }
               break;
            case -424010233:
            default:
               if (var0 != (-2147483648)) {
                  var2 = -811992139 + (-2024550767) ^ -1336421312;
               } else {
                  var2 = ((746164207 - (576608137)) * -569062027 ^ 2072227573)
                     + -1448590439;
               }
         }
      }
   }

   public static <S> Iterator<sA<S>> r(final Iterator<sA<S>> var0, final int var1, final Iterator<sA<S>> var2) {
      int var3 = (1297073219 - -1015400754 - (-1711722269)) / (5)
         + -1287371247;

      while (true) {
         switch (var3) {
            case -1341525459:
               if (!var0.hasNext()) {
                  var3 = -1113510187;
                  var3 = lM.ct(var3, 231701032);
               } else {
                  var3 = 1602250206;
                  var3 = lM.cs(var3, -1622919148);
               }
               break;
            case -1341525458:
               return new Iterator<sA<S>>() {
                  private sA<S> a;
private void a() {
                     int var2x = -164799803;
                     var2x = fv.i(var2x, -1269423338);

                     label35:
                     while (true) {
                        sA var1x;
                        switch (var2x) {
                           case -1206034580:
                              var1x = (sA)var0.next();
                              if (var1x.a().getY() < var1) {
                                 var2x = Math.max(1308320331 ^ 1191909967, -567691654)
                                    ^ 849036863;
                              } else {
                                 var2x = (1121657060)
                                    + (-784384100)
                                    - (-1418203708)
                                    + (-808924288);
                              }
                              break;
                           case -1206034579:
                           default:
                              if (this.a == null) {
                                 var2x = -2060914212 + 854879636;
                              } else {
                                 var2x = 1552519290 * -1951697649 + (1329038801)
                                    ^ -506338920;
                              }
                              continue;
                           case -1206034578:
                              dz.y(100, 10, 4, 100);
                              return;
                           case -1206034577:
                              return;
                           case -1206034576:
                              if (var0.hasNext()) {
                                 var2x = 1133316603;
                                 var2x = fv.f(var2x, -1206778431);
                              } else {
                                 var2x = 1552519290;
                                 var2x = fv.e(var2x, 405552260);
                              }
                              continue;
                        }

                        while (true) {
                           switch (var2x) {
                              case 946552379:
                              default:
                                 this.a = var1x;
                                 var2x = 1121657060;
                                 var2x = fv.g(var2x, 294260801);
                                 break;
                              case 946552380:
                                 var2x = -164799803;
                                 var2x = fv.h(var2x, 2142796739);
                                 continue label35;
                              case 946552381:
                                 oy.k(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d1dbthsnb2vsh", 32) ^ -1205419271334559855L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d28ss00vmbft5", 32) ^ -3376683770720174171L),
                                    Float.intBitsToFloat(1073741824),
                                    (boolean)(1),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("nhnk3jrod80q", 32) ^ 848633985054973978L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("focmm10b6lo8l", 32) ^ -4336168160980180715L),
                                    Float.intBitsToFloat(1056964608),
                                    (boolean)((int)545740501L ^ true)
                                 );
                                 return;
                           }
                        }
                     }
                  }

                  @Override
                  public boolean hasNext() {
                     int var1x = Math.max(
                           1744070226 + (1548689306) ^ -1400947368,
                           1066396377
                        )
                        - (2095308306);

                     int var10000;
                     label25:
                     while (true) {
                        switch (var1x) {
                           case -346498401:
                              if (var2.hasNext()) {
                                 var1x = -651428700;
                                 var1x = fv.b(var1x, 684249409);
                              } else {
                                 var1x = ((1203958985) / 15 + (463706966))
                                       / (7)
                                    + (-424208528);
                              }
                              break;
                           case -346498400:
                              var10000 = 0;
                              var1x = 557631331;
                              var1x = fv.d(var1x, -2143187476);
                              break label25;
                           case -346498399:
                              gt.i(Float.intBitsToFloat(1073741824), Float.intBitsToFloat(-1082130432));
                              jI.k(
                                 (boolean)(0),
                                 (boolean)(0),
                                 (boolean)(0),
                                 (boolean)(0),
                                 (boolean)((int)2024600051L ^ true),
                                 (boolean)((int)-570002013L ^ true),
                                 (boolean)((int)620089386L ^ true),
                                 Long.parseUnsignedLong("d71nq8tnmu36o", 32) ^ -3204598900108358438L,
                                 Long.parseUnsignedLong("37l9fs5t8br18", 32) ^ -3734944111443438636L,
                                 1,
                                 1,
                                 7
                              );
                           case -346498398:
                           default:
                              this.a();
                              if (this.a == null) {
                                 var1x = -300648636;
                                 var1x = fv.a(var1x, -1370317285);
                              } else {
                                 var1x = (-651428700)
                                       + (644206182)
                                       + (1076808902)
                                       - (-1782634337)
                                    ^ 1096398226;
                              }
                              break;
                           case -346498397:
                              var10000 = 1;
                              var1x = 557631331;
                              var1x = fv.c(var1x, 1613894697);
                              break label25;
                        }
                     }

                     switch (var1x) {
                        case 311224158:
                           throw null;
                        case 311224159:
                        default:
                           return (boolean)var10000;
                     }
                  }

                  public sA<S> b() {
                     int var2x = Math.max(
                              Math.max(-1387253812, 770052705) + -1858256092,
                              -2080050650
                           )
                           - -792336924
                        ^ 345186909;

                     while (true) {
                        switch (var2x) {
                           case -87142917:
                              sA var1x = this.a;
                              this.a = null;
                              return var1x;
                           case -87142916:
                           default:
                              break;
                           case -87142915:
                              dq.g(
                                 0,
                                 -1,
                                 0,
                                 2,
                                 32,
                                 -1
                              );
                              ln.w(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9dc7o38e4913m", 32) ^ -2984487862012705674L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bjltudkqk7snk", 32) ^ -5055362680445734156L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("291tn044ce2k9", 32) ^ 7243959740718844553L)
                              );
                              break;
                           case -87142914:
                              return (sA<S>)var2.next();
                        }

                        this.a();
                        if (this.a != null) {
                           var2x = -1059202236;
                           var2x = fv.j(var2x, 1855248287);
                        } else {
                           var2x = Math.max(648928108, 1705585321) ^ -1620613289;
                        }
                     }
                  }

};
            case -1341525457:
            default:
               if (var0 != null) {
                  var3 = (
                           Math.max(1622428234, -928828402) * (-1069127169)
                              + (-988217357)
                        )
                        * -575529303
                     - 93326436;
               } else {
                  var3 = -1113510187;
                  var3 = lM.cr(var3, 1145607412);
               }
               break;
            case -1341525456:
               return null;
            case -1341525455:
               return var2;
         }
      }
   }

   public static BlockPos s(BlockPos var0, double var1, Predicate<Item> var3, Predicate<BlockPos> var4) {
      int var18 = -590618791;
      var18 = lM.eR(var18, -373327174);

      label297:
      while (true) {
         switch (var18) {
            case 1501636392:
            default:
               if (var0 != null) {
                  var18 = Math.max(
                           (-2137631259) + (-896022090) - 1531042205, -1301227065
                        )
                        * 79246403
                     ^ 203083348;
               } else {
                  var18 = 877205472;
                  var18 = lM.eT(var18, -574005553);
               }
               break;
            case 1501636393:
               if (C.size() <= (262144)) {
                  var18 = -816591814;
                  var18 = lM.eY(var18, 316469944);
               } else {
                  var18 = Math.max(-1245498420 / 7, -1361402627)
                        / 14
                     - -1514345568;
               }
               break;
            case 1501636394:
               return null;
            case 1501636395:
               ArrayList var19 = new ArrayList();
               Iterator var6 = C.entrySet().iterator();
               var18 = 865600416;
               var18 = lM.eZ(var18, 942654146);

               label295:
               while (true) {
                  Entry var21;
                  nP var23;
                  switch (var18) {
                     case -1202180112:
                        mJ.a();
                        return gZ.O(Long.parseUnsignedLong("fikoef8rk24ac", 32) ^ -481024817122700979L);
                     case -1202180111:
                        int var20 = var19.size();
                        if (var20 == 0) {
                           var18 = 1330621420 / (16)
                                 - (604289029)
                                 - 1217754767
                              ^ -91195704;
                        } else {
                           var18 = Math.max(-2109143263, 295498965) * (-1338149837)
                              + (2031521416)
                              - 2118262294;
                        }

                        switch (var18) {
                           case 1657453280:
                              dt.h(Float.intBitsToFloat(1073741824), Float.intBitsToFloat(1065353216));
                              return pa.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8734h5k6ppk4c", 32) ^ -4869357474406412148L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("aspkegqqv6l8g", 32) ^ -1279147059920546544L),
                                 -1.0
                              );
                           case 1657453281:
                              int[] var22 = new int[var20];
                              int[] var24 = new int[var20];
                              int[] var25 = new int[var20];
                              byte[] var27 = new byte[var20];
                              int var28 = 0;
                              var18 = (-910261252) / 10 + (1151188670);

                              while (true) {
                                 BlockPos var88;
                                 switch (var18) {
                                    case 1060162544:
                                       var28 = eT.o(var22, var24, var25, var27, var0.getX(), var0.getY(), var0.getZ(), var1);
                                       if (var28 < -1) {
                                          var18 = Math.max((-1245498420) / (7), -1361402627)
                                                / 14
                                             - -1514345568;
                                          continue label297;
                                       }

                                       var18 = ((518441020) * -1817281869 + -1948768794)
                                             * (-1796252623)
                                          + 709475128;
                                       continue;
                                    case 1060162545:
                                    default:
                                       if (var28 < var20) {
                                          var18 = -329012249;
                                          var18 = lM.fi(var18, 1750852802);
                                       } else {
                                          var18 = (-1124566717) * (1853184609) - -348801933;
                                       }
                                       continue;
                                    case 1060162546:
                                       if (var28 >= 0) {
                                          var18 = Math.max(-2059809688, -2035755566) / 14
                                                - (857001297)
                                             ^ -76501634;
                                       } else {
                                          var18 = 50842215;
                                          var18 = lM.fj(var18, 177046994);
                                       }
                                       continue;
                                    case 1060162547:
                                       BlockPos var29 = (BlockPos)var19.get(var28);
                                       var22[var28] = var29.getX();
                                       var24[var28] = var29.getY();
                                       var25[var28] = var29.getZ();
                                       var28++;
                                       var18 = -910261252 / 10 + (1151188670);
                                       continue;
                                    case 1060162548:
                                       return null;
                                    case 1060162549:
                                       var88 = null;
                                       var18 = 1683832708;
                                       var18 = lM.fl(var18, 1362054175);
                                       break;
                                    case 1060162550:
                                       var88 = (BlockPos)var19.get(var28);
                                       var18 = 1683832708;
                                       var18 = lM.fk(var18, 1648962290);
                                 }

                                 switch (var18) {
                                    case -895781499:
                                       OptimizationBridge.freezeAnimations();
                                    case -895781500:
                                    default:
                                       return var88;
                                 }
                              }
                           case 1657453282:
                           default:
                              return null;
                        }
                     case -1202180110:
                     default:
                        if (var6.hasNext()) {
                           var18 = -933173970;
                           var18 = lM.fa(var18, 1339425735);
                        } else {
                           var18 = Math.max(-1949719962 / (14), -855107841)
                                 / (15)
                              + 774136179
                              + (-1967031910);
                        }
                        continue;
                     case -1202180109:
                        var21 = (Entry)var6.next();
                        var23 = (nP)var21.getValue();
                        if (var23.a() != null) {
                           var18 = Math.max(1010930604 ^ -1663169629, -1819503314) ^ 80941091;
                        } else {
                           var18 = (
                                 Math.max((-241098469) / (5), -1904092426)
                                       * (409901775)
                                    ^ 4843305
                              )
                              + -209436810;
                        }
                  }

                  while (true) {
                     int var86;
                     switch (var18) {
                        case -1538488278:
                           var86 = 0;
                           var18 = 442653962;
                           var18 = lM.fd(var18, 496717513);
                           break;
                        case -1538488277:
                           if (var3.test(var23.a())) {
                              var18 = 1356403323;
                              var18 = lM.fc(var18, -1626805247);
                           } else {
                              var18 = (
                                    Math.max((-241098469) / 5, -1904092426) * 409901775
                                       ^ 4843305
                                 )
                                 + -209436810;
                           }
                           continue;
                        case -1538488276:
                        default:
                           if (var23.b() > 0) {
                              var18 = -892152257;
                              var18 = lM.fb(var18, 466235320);
                           } else {
                              var18 = (
                                    Math.max(-241098469 / (5), -1904092426)
                                          * 409901775
                                       ^ 4843305
                                 )
                                 + (-209436810);
                           }
                           continue;
                        case -1538488275:
                           return null;
                        case -1538488274:
                           var86 = 1;
                           var18 = 442653962 - -584401214 + (-1953269424);
                     }

                     int var9;

                     var18 = switch (var18) {
                        case -926214249 -> throw null;
                        default -> {
                           var9 = var86;
                           if (var23.e() != null) {
                              yield (-906809080) - (-1972281572) ^ 1120730472;
                           } else {
                              yield (804618083) / (4) + (1901055147);
                           }
                        }
                     };

                     label287:
                     while (true) {
                        switch (var18) {
                           case 2102209666:
                              var86 = 1;
                              var18 = 243586163;
                              var18 = lM.fe(var18, -1903674501);
                              break label287;
                           case 2102209667:
                              var86 = 0;
                              var18 = 243586163;
                              var18 = lM.ff(var18, -1634215681);
                              break label287;
                           case 2102209668:
                           default:
                              if (var3.test(var23.e())) {
                                 var18 = Math.max(211298100 ^ -1212854562, -1951568401) ^ -966769304;
                              } else {
                                 var18 = (804618083) / 4 + 1901055147;
                              }
                              break;
                           case 2102209669:
                              vS.e(
                                 (boolean)((int)-522960665L ^ true),
                                 (boolean)(0),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9sde0v63l6432", 32) ^ -6789808685241397150L)
                              );
                              iw.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("e3f5j6qdf7385", 32) ^ -6792357090872292091L),
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(-1052770304),
                                 0
                              );
                              var18 = Math.max(572667502 + (404792178), 1677538755)
                                       * -796675159
                                    + (929340521)
                                 ^ -187857592;
                        }
                     }

                     while (true) {
                        switch (var18) {
                           case 384754831:
                              BuildRepairBridge.managerHookInstallevar18 = 2135982002;
                              var18 = lM.eO(var18, -786206465);
                              break;
                           case 384754832:
                           default:
                              int var26 = var86;
                              if (var9 == 0) {
                                 var18 = (
                                          Math.max(-1511661482 / (15), 744154769)
                                             ^ -281734680
                                       )
                                       / (15)
                                    ^ 334106220;
                              } else {
                                 var18 = (186362647) / 13 * (231055303)
                                    ^ -182292476;
                              }

                              while (true) {
                                 switch (var18) {
                                    case -400790601:
                                       ey.v(1, -1.0F);
                                       SlotUtils.pp$5e1649ef$survivalId(32);
                                       var18 = 1910788359;
                                       var18 = lM.eS(var18, -557041386);
                                       break;
                                    case -400790600:
                                       var19.add((BlockPos)var21.getKey());
                                       var18 = ((1752346468) * (1998961763) ^ -1935966864)
                                          - 367252258;
                                       break;
                                    case -400790599:
                                    default:
                                       if (var26 != 0) {
                                          var18 = 186362647 / (13) * (231055303) ^ -182292476;
                                       } else {
                                          var18 = 1752346468;
                                          var18 = lM.fg(var18, 1757096447);
                                       }
                                       break;
                                    case -400790598:
                                       var18 = 865600416;
                                       var18 = lM.fh(var18, -1832645350);
                                       continue label295;
                                 }
                              }
                        }
                     }
                  }
               }
            case 1501636396:
               if (eT.a()) {
                  var18 = -1362909438;
                  var18 = lM.eX(var18, 299664761);
               } else {
                  var18 = Math.max(-1245498420 / (7), -1361402627)
                        / (14)
                     - -1514345568;
               }
               break;
            case 1501636397:
               if (var4 == null) {
                  var18 = -1649681257;
                  var18 = lM.eW(var18, 920026106);
               } else {
                  var18 = Math.max(-1245498420 / 7, -1361402627) / 14
                     - (-1514345568);
               }
               break;
            case 1501636398:
               if (u.f()) {
                  var18 = -587529326;
                  var18 = lM.eV(var18, -276579514);
               } else {
                  var18 = 877205472;
                  var18 = lM.eU(var18, 1908728000);
               }
               break;
            case 1501636399:
               if (C.isEmpty()) {
                  var18 = (Math.max(877205472, 1196618727) + 461004908 ^ 456570951) / 8
                     + (1245817256);
               } else {
                  var18 = Math.max(1338642568, -280000463) * (666369299) / 7
                     - -1406837327;
               }
               break;
            case 1501636400:
               bX.D(10, -2, 16);
               var18 = 1444270969;
               var18 = lM.eN(var18, -637829689);
               break;
            case 1501636401:
               double var5 = var1 * var1;
               BlockPos var7 = null;
               double var8 = Double.longBitsToDouble(Long.parseUnsignedLong("85g75u0rq2oqg", 32) ^ -202914803119907665L);
               Iterator var10 = C.entrySet().iterator();
               var18 = 839187691;
               var18 = lM.fm(var18, -937209653);

               label261:
               while (true) {
                  Entry var11;
                  nP var12;
                  switch (var18) {
                     case -1110219815:
                        var11 = (Entry)var10.next();
                        var12 = (nP)var11.getValue();
                        if (var12.a() != null) {
                           var18 = 728364360;
                           var18 = lM.fo(var18, -1561968498);
                        } else {
                           var18 = -1687582020;
                           var18 = lM.fn(var18, -1412929145);
                        }
                        break;
                     case -1110219814:
                        return var7;
                     case -1110219813:
                        throw null;
                     case -1110219812:
                     default:
                        if (var10.hasNext()) {
                           var18 = -1357803795 * 1212527141 / 16 ^ 1189074172;
                        } else {
                           var18 = (-1214621441) / 3 ^ 1510833777;
                        }
                        continue;
                  }

                  while (true) {
                     int var10000;
                     switch (var18) {
                        case -656597627:
                           var10000 = 0;
                           var18 = 1533911544 / 14
                              - -947188719
                              + (-282822437);
                           break;
                        case -656597626:
                           pq.B(
                              0,
                              1,
                              (boolean)((int)221577322L ^ true),
                              -7,
                              9,
                              0,
                              -4,
                              Float.intBitsToFloat(0)
                           );
                           return gZ.O(Long.parseUnsignedLong("6mltq1b5qjsdv", 32) ^ 7734855440561467829L);
                        case -656597625:
                           var10000 = 1;
                           var18 = (1533911544) / (14)
                              - (-947188719)
                              + (-282822437);
                           break;
                        case -656597624:
                        default:
                           if (var12.b() > 0) {
                              var18 = 719795524;
                              var18 = lM.fp(var18, 181504684);
                           } else {
                              var18 = ((-1687582020) - (-1182828712) ^ -438320142) - (727233297);
                           }
                           continue;
                        case -656597623:
                           if (var3.test(var12.a())) {
                              var18 = Math.max(745817435, 859768818) + -1516366443;
                           } else {
                              var18 = -1687582020;
                              var18 = lM.fq(var18, 1723045508);
                           }
                           continue;
                     }

                     int var13;

                     var18 = switch (var18) {
                        case 773931391 -> throw null;
                        default -> {
                           var13 = var10000;
                           if (var12.e() != null) {
                              yield 1187155331
                                 + -646861122
                                 - 1094756846
                                 - (-2057564340)
                                 - (931313317);
                           } else {
                              yield Math.max(-1742989617, 1519859021) ^ 2021914926;
                           }
                        }
                     };

                     label253:
                     while (true) {
                        switch (var18) {
                           case 571788384:
                              throw null;
                           case 571788385:
                              var10000 = 1;
                              var18 = -1450788;
                              var18 = lM.fs(var18, 56308982);
                              break label253;
                           case 571788386:
                           default:
                              if (var3.test(var12.e())) {
                                 var18 = 1500953601;
                                 var18 = lM.fr(var18, 570318235);
                              } else {
                                 var18 = Math.max(-1742989617, 1519859021) ^ 2021914926;
                              }
                              break;
                           case 571788387:
                              var10000 = 0;
                              var18 = (
                                    (-1450788) * 85954881 - 1921303133
                                       ^ -513101796
                                 )
                                 - (-771069642)
                                 + (-1611817349);
                              break label253;
                        }
                     }

                     int var14;
                     switch (var18) {
                        case -1210740057:
                           kz.h(
                              Double.longBitsToDouble(Long.parseUnsignedLong("61ng2n2n41oe0", 32) ^ 6980019464691573184L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("bia46k473jt81", 32) ^ -5104682151337921279L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("fqpnn25q1ofib", 32) ^ -187190680154784181L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9prsl37eq4m7f", 32) ^ 2526401854303262959L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("car251qj2rbs7", 32) ^ -8832608839960514681L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("s4hipg8r4hrj", 32) ^ 3598994904274061171L)
                           );
                           uw.f(
                              Float.intBitsToFloat(1065353216),
                              Float.intBitsToFloat(0),
                              Float.intBitsToFloat(1065353216),
                              Float.intBitsToFloat(-1073741824),
                              Float.intBitsToFloat(1092616192)
                           );
                        case -1210740056:
                        default:
                           var14 = var10000;
                           if (var13 == 0) {
                              var18 = 942680041;
                              var18 = lM.ft(var18, -737241019);
                           } else {
                              var18 = (
                                       1746600343 / (3)
                                          ^ -1009208784
                                          ^ 1242018299
                                    )
                                    / 5
                                 + (1956256150);
                           }
                     }

                     while (true) {
                        switch (var18) {
                           case 1672467704:
                              var18 = 592094875 - 1702314687;
                              continue label261;
                           case 1672467705:
                           default:
                              if (var14 == 0) {
                                 var18 = -1671377317
                                       / 5
                                       * 1028632507
                                       / 5
                                       * (-119883825)
                                    + -58148526;
                              } else {
                                 var18 = 1746600343;
                                 var18 = lM.fu(var18, -652413624);
                              }
                              break;
                           case 1672467706:
                              return gZ.O(Long.parseUnsignedLong("allep996u7fo2", 32) ^ -6136760004064854238L);
                           case 1672467707:
                              BlockPos var15 = (BlockPos)var11.getKey();
                              double var16 = var15.getSquaredDistance(var0);
                              if (var16 <= var5) {
                                 var18 = 839187691;
                                 var18 = lM.fv(var18, -1872251982);
                                 continue label261;
                              }

                              var18 = -1521531632;
                              var18 = lM.fw(var18, 1655370213);

                              while (true) {
                                 switch (var18) {
                                    case -1735766336:
                                       if (var4.test(var15)) {
                                          var18 = 1176447716;
                                          var18 = lM.eP(var18, 1834648212);
                                       } else {
                                          var18 = 1137052639;
                                          var18 = lM.fz(var18, -486582226);
                                       }
                                       break;
                                    case -1735766335:
                                       if (var4 != null) {
                                          var18 = (-1231895248 - (1096886755))
                                                / (12)
                                             + -1899615110;
                                       } else {
                                          var18 = 1137052639;
                                          var18 = lM.fy(var18, 2092731175);
                                       }
                                       break;
                                    case -1735766334:
                                       var18 = 839187691;
                                       var18 = lM.eQ(var18, 379215438);
                                       continue label261;
                                    case -1735766332:
                                    default:
                                       if (var16 >= var8) {
                                          var18 = 592094875 - 1702314687;
                                          continue label261;
                                       }

                                       var18 = 167568055;
                                       var18 = lM.fx(var18, -1260633155);
                                       break;
                                    case -1735766331:
                                       iQ.g(
                                          (boolean)(1),
                                          0,
                                          1,
                                          (boolean)((int)309310908L ^ true),
                                          false,
                                          14,
                                          (boolean)((int)-1653685404L ^ true)
                                       );
                                       hF.a();
                                    case -1735766333:
                                       var7 = var15;
                                       var8 = var16;
                                       var18 = 592094875 - (1702314687);
                                       continue label261;
                                 }
                              }
                        }
                     }
                  }
               }
         }
      }
   }

   public static boolean t() {
      return v;
   }

   public static void u(BlockPos var0) {
      int var1 = 1935649511;
      var1 = lM.aW(var1, 1965255280);

      while (true) {
         switch (var1) {
            case -448324044:
               throw null;
            case -448324043:
            default:
               if (var0 != null) {
                  var1 = 787073640 + -1625746945 - (-390349265);
               } else {
                  var1 = 1667090075;
                  var1 = lM.aR(var1, -1144566113);
               }
               break;
            case -448324042:
               if (m.b.getOrDefault(var0.getY(), Map.of()).containsKey(var0)) {
                  var1 = (350562195) * (1806912071) - 1082153356;
               } else {
                  var1 = 1667090075;
                  var1 = lM.aU(var1, -1422154679);
               }
               break;
            case -448324041:
               return;
            case -448324040:
               if (m != null) {
                  var1 = -1394825961;
                  var1 = lM.aT(var1, 236366760);
               } else {
                  var1 = 1667090075;
                  var1 = lM.aS(var1, -150103950);
               }
               break;
            case -448324039:
               B.add(var0.toImmutable());
               var1 = 1667090075;
               var1 = lM.aV(var1, 495423470);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static fO v(MinecraftClient var0, Predicate<BlockPos> var1) {
      int var21 = 271696838 / (10) + (2002515848);

      ReflectiveOperationException var10000;
      label1389:
      while (true) {
         switch (var21) {
            case 2029685531:
            default:
               if (var0 != null) {
                  var21 = ((-639214984) * -550425081 ^ 1348602684)
                        / 9
                        * -158489795
                     ^ -1343435099;
               } else {
                  var21 = -854554128 - (-1379936740) + (1504302921);
               }
               break;
            case 2029685532:
               label1381: {
                  try {
                     if (d != null) {
                        break label1381;
                     }
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var119) {
                     var10000 = var119;
                     var21 = -719247576 - -28387984 + -69621853;
                     switch (var21) {
                        case -760481446:
                           throw null;
                        case -760481445:
                        default:
                           break label1389;
                     }
                  }

                  var21 = 826817938;
                  var21 = lM.dy(var21, -36068409);
                  break;
               }

               var21 = ((1014402806) + (-1503034117)) * (-586416313)
                  - -1889334343;
               break;
            case 2029685533:
               return fO.a();
            case 2029685534:
               label1375: {
                  label1374: {
                     try {
                        aU var2 = d.a(var0);
                        x(var0, var2);
                        h.f(g);
                        H(var0, var2);
                        if (m.i) {
                           break label1374;
                        }
                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var118) {
                        var10000 = var118;
                        var21 = -719247576 - -28387984 + -69621853;
                        switch (var21) {
                           case -760481446:
                              throw null;
                           case -760481445:
                           default:
                              break label1389;
                        }
                     }

                     var21 = -811417931 * (-1472691351) + -416427819;
                     break label1375;
                  }

                  var21 = 852893492;
                  var21 = lM.dM(var21, -1972009513);
               }

               label1368:
               while (true) {
                  fO var345;
                  switch (var21) {
                     case -669210614:
                        try {
                           var345 = u;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var63) {
                           var10000 = var63;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = 397244727 / 3 / 15
                           ^ -765720999
                           ^ 52807808;
                        break;
                     case -669210613:
                        label1358: {
                           try {
                              if (p != null) {
                                 break label1358;
                              }
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var116) {
                              var10000 = var116;
                              var21 = -719247576 - -28387984 + -69621853;
                              switch (var21) {
                                 case -760481446:
                                    throw null;
                                 case -760481445:
                                 default:
                                    break label1389;
                              }
                           }

                           var21 = 347650302;
                           var21 = lM.dR(var21, -1522263631);
                           continue;
                        }

                        var21 = -1409748371;
                        var21 = lM.dQ(var21, -1658291721);
                        continue;
                     case -669210612:
                        try {
                           p = m.b.values().stream().flatMap(var0x -> var0x.values().stream()).iterator();
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var62) {
                           var10000 = var62;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = -1409748371;
                        var21 = lM.ec(var21, -794273902);
                        continue;
                     case -669210611:
                        int var122;
                        try {
                           var122 = 0;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var61) {
                           var10000 = var61;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = 1906170407;
                        var21 = lM.ed(var21, -1277957603);

                        label1351:
                        while (true) {
                           switch (var21) {
                              case -665388713:
                                 label955: {
                                    try {
                                       if (p.hasNext()) {
                                          break label955;
                                       }
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var72) {
                                       var10000 = var72;
                                       var21 = -719247576 - -28387984 + -69621853;
                                       switch (var21) {
                                          case -760481446:
                                             throw null;
                                          case -760481445:
                                          default:
                                             break label1389;
                                       }
                                    }

                                    var21 = (
                                             (512704018)
                                                + (-1828697970)
                                                - -1357286176
                                                + (-1208451896)
                                          )
                                          * (1444407379)
                                       - (1222933695);
                                    break;
                                 }

                                 var21 = (146437604 / 9 ^ -1905397490)
                                       * (39064799)
                                       * (-1590147649)
                                    + (-586838440);
                                 continue label1368;
                              case -665388712:
                                 sA var125;
                                 nP var127;
                                 label1348: {
                                    label1347: {
                                       try {
                                          var125 = p.next();
                                          L(ac(var125.a()), var125.a());
                                          m(var125.a());
                                          var127 = C.remove(var125.a());
                                          if (var127 == null) {
                                             break label1347;
                                          }
                                       } catch (ReflectiveOperationException | LinkageError | RuntimeException var115) {
                                          var10000 = var115;
                                          var21 = -719247576 - -28387984 + -69621853;
                                          switch (var21) {
                                             case -760481446:
                                                throw null;
                                             case -760481445:
                                             default:
                                                break label1389;
                                          }
                                       }

                                       var21 = 2009464575;
                                       var21 = lM.ej(var21, -940287559);
                                       break label1348;
                                    }

                                    var21 = -642679579;
                                    var21 = lM.ei(var21, 1639703993);
                                 }

                                 label1342:
                                 while (true) {
                                    switch (var21) {
                                       case -570255115:
                                          label1418: {
                                             LongLinkedOpenHashSet var129;
                                             try {
                                                var129 = D.get(var125.a().getY());
                                                if (var129 == null) {
                                                   break label1418;
                                                }
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var113) {
                                                var10000 = var113;
                                                var21 = -719247576 - -28387984 + -69621853;
                                                switch (var21) {
                                                   case -760481446:
                                                      throw null;
                                                   case -760481445:
                                                   default:
                                                      break label1389;
                                                }
                                             }

                                             var21 = 1789660638;
                                             var21 = lM.em(var21, -91508462);

                                             while (true) {
                                                switch (var21) {
                                                   case 1119188666:
                                                      CrystalAuraPlusPlusContract.dtapEnabledForMelee();
                                                      var21 = (1255450764 + -965724758)
                                                            * -1319529355
                                                            * 81537351
                                                            / (15)
                                                         - (-1901053014);
                                                      break;
                                                   case 1119188667:
                                                   default:
                                                      try {
                                                         var129.remove(var125.a().asLong());
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var58) {
                                                         var10000 = var58;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = (
                                                            -642679579 / (10) / (12)
                                                                  - (-1886030321)
                                                               ^ -357718471
                                                         )
                                                         - -1129128349;
                                                      continue label1342;
                                                }
                                             }
                                          }

                                          var21 = (
                                                -642679579 / 10 / 12 - -1886030321
                                                   ^ -357718471
                                             )
                                             - -1129128349;
                                          break;
                                       case -570255114:
                                       default:
                                          label1339: {
                                             try {
                                                if (var127.a() == null) {
                                                   break label1339;
                                                }
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var114) {
                                                var10000 = var114;
                                                var21 = -719247576 - -28387984 + -69621853;
                                                switch (var21) {
                                                   case -760481446:
                                                      throw null;
                                                   case -760481445:
                                                   default:
                                                      break label1389;
                                                }
                                             }

                                             var21 = -1120540258;
                                             var21 = lM.ek(var21, 744851453);
                                             break;
                                          }

                                          var21 = (1278578660) * (-595989683) * 2116952829
                                             ^ 719526334;
                                          break;
                                       case -570255113:
                                          VelocityPlusPlusBridge.shouldCancelLiquids();
                                          return null;
                                       case -570255112:
                                          boolean var7;
                                          Item var128;
                                          label1314: {
                                             label1313: {
                                                try {
                                                   var128 = qY.N((BlockState)var125.b());
                                                   var7 = oj.h((BlockState)var125.b());
                                                   if (!var7) {
                                                      break label1313;
                                                   }
                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var111) {
                                                   var10000 = var111;
                                                   var21 = -719247576 - -28387984 + -69621853;
                                                   switch (var21) {
                                                      case -760481446:
                                                         throw null;
                                                      case -760481445:
                                                      default:
                                                         break label1389;
                                                   }
                                                }

                                                var21 = -1238035907
                                                      * 1325979411
                                                      * (1340430979)
                                                      * (-657191837)
                                                   ^ -557713662;
                                                break label1314;
                                             }

                                             var21 = (1270803548) / 9
                                                   - 1633942303
                                                   + 278731650
                                                ^ 353167732;
                                          }

                                          while (true) {
                                             int var346;
                                             switch (var21) {
                                                case -1565571815:
                                                   label990: {
                                                      try {
                                                         if (var7) {
                                                            break label990;
                                                         }
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var77) {
                                                         var10000 = var77;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = -1040510802;
                                                      var21 = lM.en(var21, 1973112029);
                                                      continue;
                                                   }

                                                   var21 = Math.max(916775667, -1456250122)
                                                      ^ -1811175444;
                                                   continue;
                                                case -1565571814:
                                                   try {
                                                      var346 = 1;
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var56) {
                                                      var10000 = var56;
                                                      var21 = -719247576 - -28387984 + -69621853;
                                                      switch (var21) {
                                                         case -760481446:
                                                            throw null;
                                                         case -760481445:
                                                         default:
                                                            break label1389;
                                                      }
                                                   }

                                                   var21 = -667100642 ^ 474290207 ^ -1319170659;
                                                   break;
                                                case -1565571813:
                                                   label984: {
                                                      try {
                                                         if (var128 == null) {
                                                            break label984;
                                                         }
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var76) {
                                                         var10000 = var76;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = -102957822;
                                                      var21 = lM.ep(var21, -1757151418);
                                                      continue;
                                                   }

                                                   var21 = 916775667;
                                                   var21 = lM.eo(var21, 1726953029);
                                                   continue;
                                                case -1565571812:
                                                   label978: {
                                                      try {
                                                         if (i((BlockState)var125.b())) {
                                                            break label978;
                                                         }
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var75) {
                                                         var10000 = var75;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = (
                                                            Math.max(-45595509, 1079057372)
                                                               ^ -494122117
                                                         )
                                                         + (499189990)
                                                         - (502207603);
                                                      continue;
                                                   }

                                                   var21 = 916775667;
                                                   var21 = lM.es(var21, 1381625340);
                                                   continue;
                                                case -1565571811:
                                                default:
                                                   try {
                                                      l(var125.a(), oj.i((BlockState)var125.b()));
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var57) {
                                                      var10000 = var57;
                                                      var21 = -719247576 - -28387984 + -69621853;
                                                      switch (var21) {
                                                         case -760481446:
                                                            throw null;
                                                         case -760481445:
                                                         default:
                                                            break label1389;
                                                      }
                                                   }

                                                   var21 = (1270803548) / 9 - 1633942303 + (278731650)
                                                      ^ 353167732;
                                                   continue;
                                                case -1565571810:
                                                   throw null;
                                                case -1565571809:
                                                   try {
                                                      var346 = 0;
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var55) {
                                                      var10000 = var55;
                                                      var21 = -719247576 - -28387984 + -69621853;
                                                      switch (var21) {
                                                         case -760481446:
                                                            throw null;
                                                         case -760481445:
                                                         default:
                                                            break label1389;
                                                      }
                                                   }

                                                   var21 = -667100642 ^ 474290207 ^ -1319170659;
                                                   break;
                                                case -1565571808:
                                                   label972: {
                                                      try {
                                                         if (var128 == Items.AIR) {
                                                            break label972;
                                                         }
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var74) {
                                                         var10000 = var74;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = 48780073;
                                                      var21 = lM.er(var21, 927889423);
                                                      continue;
                                                   }

                                                   var21 = 916775667;
                                                   var21 = lM.eq(var21, 1813595454);
                                                   continue;
                                             }

                                             label1401: {
                                                switch (var21) {
                                                   case 1965477787:
                                                      break label1401;
                                                   case 1965477788:
                                                }

                                                int var8;
                                                vQ var9;
                                                label1302: {
                                                   label1301: {
                                                      try {
                                                         var8 = var346;
                                                         var9 = G;
                                                         if (var9 == null) {
                                                            break label1301;
                                                         }
                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var110) {
                                                         var10000 = var110;
                                                         var21 = -719247576 - -28387984 + -69621853;
                                                         switch (var21) {
                                                            case -760481446:
                                                               throw null;
                                                            case -760481445:
                                                            default:
                                                               break label1389;
                                                         }
                                                      }

                                                      var21 = Math.max(1816695297, 1842438809) / 12
                                                         + (1868376904);
                                                      break label1302;
                                                   }

                                                   var21 = Math.max(-891250194, 1236013225)
                                                      ^ 825221928;
                                                }

                                                label1295:
                                                while (true) {
                                                   switch (var21) {
                                                      case 2021913471:
                                                      default:
                                                         label1292: {
                                                            try {
                                                               if (!var9.fluid((BlockState)var125.b())) {
                                                                  break label1292;
                                                               }
                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var109) {
                                                               var10000 = var109;
                                                               var21 = -719247576 - -28387984 + -69621853;
                                                               switch (var21) {
                                                                  case -760481446:
                                                                     throw null;
                                                                  case -760481445:
                                                                  default:
                                                                     break label1389;
                                                               }
                                                            }

                                                            var21 = 1753156015 - -1596602962 - (-1350619757) ^ 1621747180;
                                                            break;
                                                         }

                                                         var21 = Math.max(-891250194, 1236013225)
                                                            ^ 825221928;
                                                         break;
                                                      case 2021913472:
                                                         break label1351;
                                                      case 2021913473:
                                                         try {
                                                            var347 = false;
                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var53) {
                                                            var10000 = var53;
                                                            var21 = -719247576 - -28387984 + -69621853;
                                                            switch (var21) {
                                                               case -760481446:
                                                                  throw null;
                                                               case -760481445:
                                                               default:
                                                                  break label1389;
                                                            }
                                                         }

                                                         var21 = -1859410742;
                                                         var21 = lM.cO(var21, -1333856713);
                                                         break label1295;
                                                      case 2021913474:
                                                         try {
                                                            var347 = true;
                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var54) {
                                                            var10000 = var54;
                                                            var21 = -719247576 - -28387984 + -69621853;
                                                            switch (var21) {
                                                               case -760481446:
                                                                  throw null;
                                                               case -760481445:
                                                               default:
                                                                  break label1389;
                                                            }
                                                         }

                                                         var21 = -120480619 + -1057335461;
                                                         break label1295;
                                                   }
                                                }

                                                label1282:
                                                while (true) {
                                                   switch (var21) {
                                                      case -1177816081:
                                                         oy.j(
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("a9qndgc4814hn", 32) ^ -7270237501397102025L),
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("3n8jmtpbutm7o", 32) ^ -8911929946563225352L),
                                                            Float.intBitsToFloat(1092616192),
                                                            (boolean)(1)
                                                         );
                                                         var21 = (1821941512 + -1730480828) / 7
                                                            - 1869281786;
                                                         break;
                                                      case -1177816080:
                                                      default:
                                                         boolean var10;
                                                         label1277: {
                                                            label1276: {
                                                               try {
                                                                  var10 = var347;
                                                                  if (var8 != 0) {
                                                                     break label1276;
                                                                  }
                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var108) {
                                                                  var10000 = var108;
                                                                  var21 = -719247576 - -28387984 + -69621853;
                                                                  switch (var21) {
                                                                     case -760481446:
                                                                        throw null;
                                                                     case -760481445:
                                                                     default:
                                                                        break label1389;
                                                                  }
                                                               }

                                                               var21 = (
                                                                        1301816348
                                                                           + -1951075708
                                                                     )
                                                                     * (-1263345975)
                                                                  + -72325605;
                                                               break label1277;
                                                            }

                                                            var21 = -1791278406;
                                                            var21 = lM.cP(var21, -350784826);
                                                         }

                                                         label1270:
                                                         while (true) {
                                                            switch (var21) {
                                                               case -1374295624:
                                                                  try {
                                                                     var122++;
                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var26) {
                                                                     var10000 = var26;
                                                                     var21 = -719247576 - -28387984 + -69621853;
                                                                     switch (var21) {
                                                                        case -760481446:
                                                                           throw null;
                                                                        case -760481445:
                                                                        default:
                                                                           break label1389;
                                                                     }
                                                                  }

                                                                  var21 = 1906170407;
                                                                  var21 = lM.dL(var21, 664659391);
                                                                  continue label1351;
                                                               case -1374295623:
                                                                  var21 = (-1890503352) / (2)
                                                                        + (-1668747733)
                                                                        + (392072906)
                                                                     ^ -712638943;
                                                                  break;
                                                               case -1374295622:
                                                                  int var11;
                                                                  boolean var12;
                                                                  label1257: {
                                                                     label1256: {
                                                                        try {
                                                                           var11 = var125.a().getY();
                                                                           var12 = var0.world.isPosLoaded(var125.a());
                                                                           if (var1 == null) {
                                                                              break label1256;
                                                                           }
                                                                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var106) {
                                                                           var10000 = var106;
                                                                           var21 = -719247576 - -28387984 + -69621853;
                                                                           switch (var21) {
                                                                              case -760481446:
                                                                                 throw null;
                                                                              case -760481445:
                                                                              default:
                                                                                 break label1389;
                                                                           }
                                                                        }

                                                                        var21 = Math.max(
                                                                                 Math.max(355763652, 2116725837),
                                                                                 1209662718
                                                                              )
                                                                              / 4
                                                                           + (9616528);
                                                                        break label1257;
                                                                     }

                                                                     var21 = 1918800887
                                                                           / (14)
                                                                           * (1338119137)
                                                                        + (893940908)
                                                                        + -298845441
                                                                        - (43130109);
                                                                  }

                                                                  label1250:
                                                                  while (true) {
                                                                     switch (var21) {
                                                                        case 538797986:
                                                                           throw null;
                                                                        case 538797987:
                                                                        default:
                                                                           label1247: {
                                                                              try {
                                                                                 if (!var1.test(var125.a())) {
                                                                                    break label1247;
                                                                                 }
                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var105) {
                                                                                 var10000 = var105;
                                                                                 var21 = -719247576 - -28387984 + -69621853;
                                                                                 switch (var21) {
                                                                                    case -760481446:
                                                                                       throw null;
                                                                                    case -760481445:
                                                                                    default:
                                                                                       break label1389;
                                                                                 }
                                                                              }

                                                                              var21 = -1415299011;
                                                                              var21 = lM.cR(var21, -1176710126);
                                                                              break;
                                                                           }

                                                                           var21 = 1918800887;
                                                                           var21 = lM.cQ(var21, -591420346);
                                                                           break;
                                                                        case 538797988:
                                                                           try {
                                                                              var348 = 0;
                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var51) {
                                                                              var10000 = var51;
                                                                              var21 = -719247576 - -28387984 + -69621853;
                                                                              switch (var21) {
                                                                                 case -760481446:
                                                                                    throw null;
                                                                                 case -760481445:
                                                                                 default:
                                                                                    break label1389;
                                                                              }
                                                                           }

                                                                           var21 = 1421962876;
                                                                           var21 = lM.cT(var21, -942401427);
                                                                           break label1250;
                                                                        case 538797989:
                                                                           try {
                                                                              var348 = 1;
                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var52) {
                                                                              var10000 = var52;
                                                                              var21 = -719247576 - -28387984 + -69621853;
                                                                              switch (var21) {
                                                                                 case -760481446:
                                                                                    throw null;
                                                                                 case -760481445:
                                                                                 default:
                                                                                    break label1389;
                                                                              }
                                                                           }

                                                                           var21 = 1421962876;
                                                                           var21 = lM.cS(var21, 1307628203);
                                                                           break label1250;
                                                                     }
                                                                  }

                                                                  switch (var21) {
                                                                     case -513964573:
                                                                     default:
                                                                        int var13;
                                                                        label1236: {
                                                                           label1235: {
                                                                              try {
                                                                                 var13 = var348;
                                                                                 if (var12) {
                                                                                    break label1235;
                                                                                 }
                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var104) {
                                                                                 var10000 = var104;
                                                                                 var21 = -719247576 - -28387984 + -69621853;
                                                                                 switch (var21) {
                                                                                    case -760481446:
                                                                                       throw null;
                                                                                    case -760481445:
                                                                                    default:
                                                                                       break label1389;
                                                                                 }
                                                                              }

                                                                              var21 = (-1337749413) * (-1749589699) / 3
                                                                                 + 1595023348
                                                                                 + -1464148602;
                                                                              break label1236;
                                                                           }

                                                                           var21 = 2001389841;
                                                                           var21 = lM.cU(var21, 861803270);
                                                                        }

                                                                        label1229:
                                                                        while (true) {
                                                                           switch (var21) {
                                                                              case 801108742:
                                                                                 label1218: {
                                                                                    try {
                                                                                       if (!g.o(var125.a())) {
                                                                                          break label1218;
                                                                                       }
                                                                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var102) {
                                                                                       var10000 = var102;
                                                                                       var21 = -719247576 - -28387984 + -69621853;
                                                                                       switch (var21) {
                                                                                          case -760481446:
                                                                                             throw null;
                                                                                          case -760481445:
                                                                                          default:
                                                                                             break label1389;
                                                                                       }
                                                                                    }

                                                                                    var21 = -792298995;
                                                                                    var21 = lM.cW(var21, 425827422);
                                                                                    continue;
                                                                                 }

                                                                                 var21 = 2001389841;
                                                                                 var21 = lM.cV(var21, -991073776);
                                                                                 continue;
                                                                              case 801108743:
                                                                                 try {
                                                                                    var349 = 1;
                                                                                 } catch (ReflectiveOperationException | LinkageError | RuntimeException var50) {
                                                                                    var10000 = var50;
                                                                                    var21 = -719247576 - -28387984 + -69621853;
                                                                                    switch (var21) {
                                                                                       case -760481446:
                                                                                          throw null;
                                                                                       case -760481445:
                                                                                       default:
                                                                                          break label1389;
                                                                                    }
                                                                                 }

                                                                                 var21 = Math.max(
                                                                                          -2063765181 / 13, 125595434
                                                                                       )
                                                                                       * -1012301861
                                                                                       / (8)
                                                                                    ^ -1562304457;
                                                                                 break label1229;
                                                                              case 801108744:
                                                                                 try {
                                                                                    var349 = 0;
                                                                                 } catch (ReflectiveOperationException | LinkageError | RuntimeException var49) {
                                                                                    var10000 = var49;
                                                                                    var21 = -719247576 - -28387984 + -69621853;
                                                                                    switch (var21) {
                                                                                       case -760481446:
                                                                                          throw null;
                                                                                       case -760481445:
                                                                                       default:
                                                                                          break label1389;
                                                                                    }
                                                                                 }

                                                                                 var21 = Math.max(
                                                                                          (-2063765181) / 13,
                                                                                          125595434
                                                                                       )
                                                                                       * (-1012301861)
                                                                                       / (8)
                                                                                    ^ -1562304457;
                                                                                 break label1229;
                                                                              case 801108745:
                                                                              default:
                                                                                 break;
                                                                              case 801108746:
                                                                                 kx.c(
                                                                                    4,
                                                                                    31,
                                                                                    1
                                                                                 );
                                                                           }

                                                                           label1226: {
                                                                              try {
                                                                                 if (var13 != 0) {
                                                                                    break label1226;
                                                                                 }
                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var103) {
                                                                                 var10000 = var103;
                                                                                 var21 = -719247576 - -28387984 + -69621853;
                                                                                 switch (var21) {
                                                                                    case -760481446:
                                                                                       throw null;
                                                                                    case -760481445:
                                                                                    default:
                                                                                       break label1389;
                                                                                 }
                                                                              }

                                                                              var21 = (Math.max(-1971180958, -2076816643) + -2027246596)
                                                                                    / (13)
                                                                                 + 778297993;
                                                                              continue;
                                                                           }

                                                                           var21 = Math.max(
                                                                                    Math.max(
                                                                                       (2001389841) * 798433533,
                                                                                       -500884775
                                                                                    ),
                                                                                    -1147343268
                                                                                 )
                                                                                 - (-303551516)
                                                                              ^ 664165089;
                                                                        }

                                                                        switch (var21) {
                                                                           case 1384873449:
                                                                           default:
                                                                              int var14;
                                                                              label1210: {
                                                                                 label1209: {
                                                                                    try {
                                                                                       var14 = var349;
                                                                                       if (var12) {
                                                                                          break label1209;
                                                                                       }
                                                                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var101) {
                                                                                       var10000 = var101;
                                                                                       var21 = -719247576 - -28387984 + -69621853;
                                                                                       switch (var21) {
                                                                                          case -760481446:
                                                                                             throw null;
                                                                                          case -760481445:
                                                                                          default:
                                                                                             break label1389;
                                                                                       }
                                                                                    }

                                                                                    var21 = -967657239;
                                                                                    var21 = lM.cY(var21, 1885913495);
                                                                                    break label1210;
                                                                                 }

                                                                                 var21 = -1745576712;
                                                                                 var21 = lM.cX(var21, 1002548321);
                                                                              }

                                                                              label1203:
                                                                              while (true) {
                                                                                 switch (var21) {
                                                                                    case 1856695345:
                                                                                       try {
                                                                                          var350 = 0;
                                                                                       } catch (ReflectiveOperationException | LinkageError | RuntimeException var47) {
                                                                                          var10000 = var47;
                                                                                          var21 = -719247576 - -28387984 + -69621853;
                                                                                          switch (var21) {
                                                                                             case -760481446:
                                                                                                throw null;
                                                                                             case -760481445:
                                                                                             default:
                                                                                                break label1389;
                                                                                          }
                                                                                       }

                                                                                       var21 = (296163195) / 16
                                                                                          + 1617739353;
                                                                                       break label1203;
                                                                                    case 1856695346:
                                                                                    default:
                                                                                       label1200: {
                                                                                          try {
                                                                                             if (var14 != 0) {
                                                                                                break label1200;
                                                                                             }
                                                                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var100) {
                                                                                             var10000 = var100;
                                                                                             var21 = -719247576 - -28387984 + -69621853;
                                                                                             switch (var21) {
                                                                                                case -760481446:
                                                                                                   throw null;
                                                                                                case -760481445:
                                                                                                default:
                                                                                                   break label1389;
                                                                                             }
                                                                                          }

                                                                                          var21 = 2093558106;
                                                                                          var21 = lM.cZ(var21, -246998193);
                                                                                          break;
                                                                                       }

                                                                                       var21 = -1745576712 + -1384237192 + (691541953);
                                                                                       break;
                                                                                    case 1856695347:
                                                                                       try {
                                                                                          var350 = 1;
                                                                                       } catch (ReflectiveOperationException | LinkageError | RuntimeException var48) {
                                                                                          var10000 = var48;
                                                                                          var21 = -719247576 - -28387984 + -69621853;
                                                                                          switch (var21) {
                                                                                             case -760481446:
                                                                                                throw null;
                                                                                             case -760481445:
                                                                                             default:
                                                                                                break label1389;
                                                                                          }
                                                                                       }

                                                                                       var21 = 296163195;
                                                                                       var21 = lM.da(var21, -907611275);
                                                                                       break label1203;
                                                                                    case 1856695348:
                                                                                       uA.e(
                                                                                          -6,
                                                                                          -1.0,
                                                                                          0,
                                                                                          Double.longBitsToDouble(
                                                                                             Long.parseUnsignedLong("7v018im4htc74", 32) ^ -4642040693196410652L
                                                                                          ),
                                                                                          1,
                                                                                          Double.longBitsToDouble(
                                                                                             Long.parseUnsignedLong("9bnelhgn06hk1", 32) ^ 6181706761586820737L
                                                                                          )
                                                                                       );
                                                                                       bX.j(
                                                                                          Long.parseUnsignedLong("e40al43463f6p", 32) ^ -2161352746871964456L,
                                                                                          255,
                                                                                          0
                                                                                       );
                                                                                       var21 = (
                                                                                             -1235011481
                                                                                                ^ 765806864
                                                                                                ^ 1111169617
                                                                                                ^ 734218641
                                                                                          )
                                                                                          + 1623529416;
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 switch (var21) {
                                                                                    case 1636249552:
                                                                                    default:
                                                                                       int var15;
                                                                                       label1186: {
                                                                                          label1185: {
                                                                                             try {
                                                                                                var15 = var350;
                                                                                                if (var13 == 0) {
                                                                                                   break label1185;
                                                                                                }
                                                                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var99) {
                                                                                                var10000 = var99;
                                                                                                var21 = -719247576 - -28387984 + -69621853;
                                                                                                switch (var21) {
                                                                                                   case -760481446:
                                                                                                      throw null;
                                                                                                   case -760481445:
                                                                                                   default:
                                                                                                      break label1389;
                                                                                                }
                                                                                             }

                                                                                             var21 = -749942654;
                                                                                             var21 = lM.dc(var21, -1398094850);
                                                                                             break label1186;
                                                                                          }

                                                                                          var21 = 911048709;
                                                                                          var21 = lM.db(var21, 685328704);
                                                                                       }

                                                                                       label1179:
                                                                                       while (true) {
                                                                                          switch (var21) {
                                                                                             case 1306592129:
                                                                                                label1176: {
                                                                                                   try {
                                                                                                      if (var13 != 0) {
                                                                                                         break label1176;
                                                                                                      }
                                                                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var98) {
                                                                                                      var10000 = var98;
                                                                                                      var21 = -719247576
                                                                                                         - -28387984
                                                                                                         + -69621853;
                                                                                                      switch (var21) {
                                                                                                         case -760481446:
                                                                                                            throw null;
                                                                                                         case -760481445:
                                                                                                         default:
                                                                                                            break label1389;
                                                                                                      }
                                                                                                   }

                                                                                                   var21 = 1963229282
                                                                                                         / 4
                                                                                                         / (15)
                                                                                                         * 509529343
                                                                                                      + 1984102894;
                                                                                                   break;
                                                                                                }

                                                                                                var21 = -1769118273;
                                                                                                var21 = lM.de(var21, 629397474);
                                                                                                break;
                                                                                             case 1306592130:
                                                                                                try {
                                                                                                   var351 = SchematicWork.COMPLETE;
                                                                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var44) {
                                                                                                   var10000 = var44;
                                                                                                   var21 = -719247576
                                                                                                      - -28387984
                                                                                                      + -69621853;
                                                                                                   switch (var21) {
                                                                                                      case -760481446:
                                                                                                         throw null;
                                                                                                      case -760481445:
                                                                                                      default:
                                                                                                         break label1389;
                                                                                                   }
                                                                                                }

                                                                                                var21 = -164945716;
                                                                                                var21 = lM.dg(var21, 1298262966);
                                                                                                break label1179;
                                                                                             case 1306592132:
                                                                                             default:
                                                                                                try {
                                                                                                   B.add(var125.a());
                                                                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var46) {
                                                                                                   var10000 = var46;
                                                                                                   var21 = -719247576
                                                                                                      - -28387984
                                                                                                      + -69621853;
                                                                                                   switch (var21) {
                                                                                                      case -760481446:
                                                                                                         throw null;
                                                                                                      case -760481445:
                                                                                                      default:
                                                                                                         break label1389;
                                                                                                   }
                                                                                                }

                                                                                                var21 = 911048709;
                                                                                                var21 = lM.dd(var21, -318741015);
                                                                                                break;
                                                                                             case 1306592133:
                                                                                                label1168: {
                                                                                                   try {
                                                                                                      if (!var12) {
                                                                                                         break label1168;
                                                                                                      }
                                                                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var97) {
                                                                                                      var10000 = var97;
                                                                                                      var21 = -719247576
                                                                                                         - -28387984
                                                                                                         + -69621853;
                                                                                                      switch (var21) {
                                                                                                         case -760481446:
                                                                                                            throw null;
                                                                                                         case -760481445:
                                                                                                         default:
                                                                                                            break label1389;
                                                                                                      }
                                                                                                   }

                                                                                                   var21 = (
                                                                                                            867402750
                                                                                                               - (-921766440)
                                                                                                         )
                                                                                                         * (-244292863)
                                                                                                      ^ -1990406087
                                                                                                      ^ -1065315426;
                                                                                                   break;
                                                                                                }

                                                                                                var21 = (-1769118273)
                                                                                                   - -1303307818
                                                                                                   - (1618836574)
                                                                                                   - (903728132);
                                                                                                break;
                                                                                             case 1306592134:
                                                                                                try {
                                                                                                   var351 = nY.i((BlockState)var125.b(), var0.world, var125.a());
                                                                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var45) {
                                                                                                   var10000 = var45;
                                                                                                   var21 = -719247576
                                                                                                      - -28387984
                                                                                                      + -69621853;
                                                                                                   switch (var21) {
                                                                                                      case -760481446:
                                                                                                         throw null;
                                                                                                      case -760481445:
                                                                                                      default:
                                                                                                         break label1389;
                                                                                                   }
                                                                                                }

                                                                                                var21 = -164945716;
                                                                                                var21 = lM.df(var21, 1582623434);
                                                                                                break label1179;
                                                                                             case 1306592135:
                                                                                                label1162: {
                                                                                                   try {
                                                                                                      if (var14 == 0) {
                                                                                                         break label1162;
                                                                                                      }
                                                                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var96) {
                                                                                                      var10000 = var96;
                                                                                                      var21 = -719247576
                                                                                                         - -28387984
                                                                                                         + -69621853;
                                                                                                      switch (var21) {
                                                                                                         case -760481446:
                                                                                                            throw null;
                                                                                                         case -760481445:
                                                                                                         default:
                                                                                                            break label1389;
                                                                                                      }
                                                                                                   }

                                                                                                   var21 = (
                                                                                                            (1356229006)
                                                                                                                  * (1995918143)
                                                                                                               - (1810438894)
                                                                                                         )
                                                                                                         * (-1130451023)
                                                                                                      + 1667406782;
                                                                                                   break;
                                                                                                }

                                                                                                var21 = 1081041810
                                                                                                   + 225550321;
                                                                                                break;
                                                                                             case 1306592136:
                                                                                                fg.f(0.0);
                                                                                             case 1306592131:
                                                                                                try {
                                                                                                   var351 = SchematicWork.WAIT;
                                                                                                } catch (ReflectiveOperationException | LinkageError | RuntimeException var43) {
                                                                                                   var10000 = var43;
                                                                                                   var21 = -719247576
                                                                                                      - -28387984
                                                                                                      + -69621853;
                                                                                                   switch (var21) {
                                                                                                      case -760481446:
                                                                                                         throw null;
                                                                                                      case -760481445:
                                                                                                      default:
                                                                                                         break label1389;
                                                                                                   }
                                                                                                }

                                                                                                var21 = (-164945716)
                                                                                                   - -433421787
                                                                                                   - 975101126;
                                                                                                break label1179;
                                                                                          }
                                                                                       }

                                                                                       switch (var21) {
                                                                                          case -706625055:
                                                                                          default:
                                                                                             SchematicWork var16;
                                                                                             int var17;
                                                                                             int var18;
                                                                                             label1154: {
                                                                                                label1153: {
                                                                                                   try {
                                                                                                      var16 = var351;
                                                                                                      var17 = 0;
                                                                                                      var18 = 0;
                                                                                                      if (var8 != 0) {
                                                                                                         break label1153;
                                                                                                      }
                                                                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var95) {
                                                                                                      var10000 = var95;
                                                                                                      var21 = -719247576
                                                                                                         - -28387984
                                                                                                         + -69621853;
                                                                                                      switch (var21) {
                                                                                                         case -760481446:
                                                                                                            throw null;
                                                                                                         case -760481445:
                                                                                                         default:
                                                                                                            break label1389;
                                                                                                      }
                                                                                                   }

                                                                                                   var21 = (-183088650 - -86924401)
                                                                                                         * -441658945
                                                                                                      ^ -2144949653;
                                                                                                   break label1154;
                                                                                                }

                                                                                                var21 = -992542985;
                                                                                                var21 = lM.dh(var21, -1601291208);
                                                                                             }

                                                                                             label1147:
                                                                                             while (true) {
                                                                                                switch (var21) {
                                                                                                   case 895522734:
                                                                                                      label1144: {
                                                                                                         try {
                                                                                                            if (var16.requiresItem()) {
                                                                                                               break label1144;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var94) {
                                                                                                            var10000 = var94;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = (
                                                                                                               352494021
                                                                                                                     / 9
                                                                                                                  ^ 935570984
                                                                                                            )
                                                                                                            - (61463201)
                                                                                                            + 1025042611
                                                                                                            + -967083124;
                                                                                                         break;
                                                                                                      }

                                                                                                      var21 = -99670229;
                                                                                                      var21 = lM.dk(var21, 1646339124);
                                                                                                      break;
                                                                                                   case 895522735:
                                                                                                      try {
                                                                                                         var18 = qY.I((BlockState)var125.b(), null);
                                                                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var41) {
                                                                                                         var10000 = var41;
                                                                                                         var21 = -719247576
                                                                                                            - -28387984
                                                                                                            + -69621853;
                                                                                                         switch (var21) {
                                                                                                            case -760481446:
                                                                                                               throw null;
                                                                                                            case -760481445:
                                                                                                            default:
                                                                                                               break label1389;
                                                                                                         }
                                                                                                      }

                                                                                                      var21 = -415529916;
                                                                                                      var21 = lM.dj(var21, 1971121979);
                                                                                                      break;
                                                                                                   case 895522736:
                                                                                                      label1135: {
                                                                                                         try {
                                                                                                            if (var16 != SchematicWork.COMPLETE) {
                                                                                                               break label1135;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var93) {
                                                                                                            var10000 = var93;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = -433936126;
                                                                                                         var21 = lM.di(var21, 1614061915);
                                                                                                         break;
                                                                                                      }

                                                                                                      var21 = -1620059293
                                                                                                         + -1560317735
                                                                                                         + -1632207386
                                                                                                         + 1413139852;
                                                                                                      break;
                                                                                                   case 895522737:
                                                                                                      label1129: {
                                                                                                         try {
                                                                                                            if (var13 == 0) {
                                                                                                               break label1129;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var92) {
                                                                                                            var10000 = var92;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = (
                                                                                                                  -99670229
                                                                                                                        / (14)
                                                                                                                     - (1461357197)
                                                                                                                     - 381994451
                                                                                                               )
                                                                                                               * -1580993079
                                                                                                            - 692972147;
                                                                                                         break;
                                                                                                      }

                                                                                                      var21 = -415529916;
                                                                                                      var21 = lM.dm(var21, -1430728761);
                                                                                                      break;
                                                                                                   case 895522738:
                                                                                                   default:
                                                                                                      try {
                                                                                                         var128 = null;
                                                                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var42) {
                                                                                                         var10000 = var42;
                                                                                                         var21 = -719247576
                                                                                                            - -28387984
                                                                                                            + -69621853;
                                                                                                         switch (var21) {
                                                                                                            case -760481446:
                                                                                                               throw null;
                                                                                                            case -760481445:
                                                                                                            default:
                                                                                                               break label1389;
                                                                                                         }
                                                                                                      }

                                                                                                      var21 = (-415529916)
                                                                                                            * -1177505147
                                                                                                            / 4
                                                                                                         + 764925920;
                                                                                                      break;
                                                                                                   case 895522740:
                                                                                                      br.d(
                                                                                                         (boolean)((int)339847522L ^ true),
                                                                                                         (boolean)(1)
                                                                                                      );
                                                                                                      Keybind.fromKey(2);
                                                                                                   case 895522739:
                                                                                                      try {
                                                                                                         var17 = 0;
                                                                                                         var18 = 0;
                                                                                                      } catch (ReflectiveOperationException | LinkageError | RuntimeException var37) {
                                                                                                         var10000 = var37;
                                                                                                         var21 = -719247576
                                                                                                            - -28387984
                                                                                                            + -69621853;
                                                                                                         switch (var21) {
                                                                                                            case -760481446:
                                                                                                               throw null;
                                                                                                            case -760481445:
                                                                                                            default:
                                                                                                               break label1389;
                                                                                                         }
                                                                                                      }

                                                                                                      var21 = -1117078860;
                                                                                                      var21 = lM.dt(var21, -419104027);
                                                                                                      break;
                                                                                                   case 895522741:
                                                                                                      label1123: {
                                                                                                         try {
                                                                                                            if (var128 == null) {
                                                                                                               break label1123;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var91) {
                                                                                                            var10000 = var91;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = -493991524
                                                                                                            + 1389514269;
                                                                                                         break;
                                                                                                      }

                                                                                                      var21 = -1117078860;
                                                                                                      var21 = lM.dr(var21, 614320548);
                                                                                                      break;
                                                                                                   case 895522742:
                                                                                                      Item var19;
                                                                                                      label1093: {
                                                                                                         label1411: {
                                                                                                            try {
                                                                                                               var19 = null;
                                                                                                               if (!var10) {
                                                                                                                  break label1411;
                                                                                                               }
                                                                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var87) {
                                                                                                               var10000 = var87;
                                                                                                               var21 = -719247576
                                                                                                                  - -28387984
                                                                                                                  + -69621853;
                                                                                                               switch (var21) {
                                                                                                                  case -760481446:
                                                                                                                     throw null;
                                                                                                                  case -760481445:
                                                                                                                  default:
                                                                                                                     break label1389;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = 2056832184;
                                                                                                            var21 = lM.dv(var21, -675844637);

                                                                                                            while (true) {
                                                                                                               switch (var21) {
                                                                                                                  case 976437572:
                                                                                                                     sA var20;
                                                                                                                     MinecraftClient var355;
                                                                                                                     BlockPos var10002;
                                                                                                                     BlockState var10003;
                                                                                                                     label1074: {
                                                                                                                        label1073: {
                                                                                                                           try {
                                                                                                                              var20 = m.b
                                                                                                                                 .getOrDefault(
                                                                                                                                    var11
                                                                                                                                       - 1,
                                                                                                                                    Map.of()
                                                                                                                                 )
                                                                                                                                 .get(var125.a().down());
                                                                                                                              var353 = var9;
                                                                                                                              var355 = var0;
                                                                                                                              var10002 = var125.a();
                                                                                                                              var10003 = (BlockState)var125.b();
                                                                                                                              if (!var12) {
                                                                                                                                 break label1073;
                                                                                                                              }
                                                                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var85) {
                                                                                                                              var10000 = var85;
                                                                                                                              var21 = -719247576
                                                                                                                                 - -28387984
                                                                                                                                 + -69621853;
                                                                                                                              switch (var21) {
                                                                                                                                 case -760481446:
                                                                                                                                    throw null;
                                                                                                                                 case -760481445:
                                                                                                                                 default:
                                                                                                                                    break label1389;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = (
                                                                                                                                       Math.max(
                                                                                                                                             517874201,
                                                                                                                                             -1675630610
                                                                                                                                          )
                                                                                                                                          ^ -1844817413
                                                                                                                                    )
                                                                                                                                    * (
                                                                                                                                       777517737
                                                                                                                                    )
                                                                                                                                 + 501163828
                                                                                                                              ^ -266762262;
                                                                                                                           break label1074;
                                                                                                                        }

                                                                                                                        var21 = (28347879)
                                                                                                                              / 6
                                                                                                                           + (2092549351);
                                                                                                                     }

                                                                                                                     BlockState var10004;
                                                                                                                     switch (var21) {
                                                                                                                        case 2097273996:
                                                                                                                        default:
                                                                                                                           try {
                                                                                                                              var10004 = var0.world
                                                                                                                                 .getBlockState(var125.a());
                                                                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var36) {
                                                                                                                              var10000 = var36;
                                                                                                                              var21 = -719247576
                                                                                                                                 - -28387984
                                                                                                                                 + -69621853;
                                                                                                                              switch (var21) {
                                                                                                                                 case -760481446:
                                                                                                                                    throw null;
                                                                                                                                 case -760481445:
                                                                                                                                 default:
                                                                                                                                    break label1389;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = -1849810699
                                                                                                                                 / 15
                                                                                                                              ^ 1748052558;
                                                                                                                           break;
                                                                                                                        case 2097273997:
                                                                                                                           try {
                                                                                                                              var10004 = null;
                                                                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var35) {
                                                                                                                              var10000 = var35;
                                                                                                                              var21 = -719247576
                                                                                                                                 - -28387984
                                                                                                                                 + -69621853;
                                                                                                                              switch (var21) {
                                                                                                                                 case -760481446:
                                                                                                                                    throw null;
                                                                                                                                 case -760481445:
                                                                                                                                 default:
                                                                                                                                    break label1389;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = -1849810699
                                                                                                                                 / (15)
                                                                                                                              ^ 1748052558;
                                                                                                                           break;
                                                                                                                        case 2097273998:
                                                                                                                           iD.c(
                                                                                                                              13,
                                                                                                                              (boolean)(1),
                                                                                                                              -1,
                                                                                                                              2
                                                                                                                           );
                                                                                                                           return null;
                                                                                                                     }

                                                                                                                     BlockState var10005;
                                                                                                                     label1066:
                                                                                                                     while (true) {
                                                                                                                        switch (var21) {
                                                                                                                           case -1869124554:
                                                                                                                              fI.e(
                                                                                                                                 Long.parseUnsignedLong(
                                                                                                                                       "djj2ggo8far62", 32
                                                                                                                                    )
                                                                                                                                    ^ -2752736735489856317L
                                                                                                                              );
                                                                                                                           case -1869124552:
                                                                                                                              try {
                                                                                                                                 var10005 = (BlockState)var20.b();
                                                                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var33) {
                                                                                                                                 var10000 = var33;
                                                                                                                                 var21 = -719247576
                                                                                                                                    - -28387984
                                                                                                                                    + -69621853;
                                                                                                                                 switch (var21) {
                                                                                                                                    case -760481446:
                                                                                                                                       throw null;
                                                                                                                                    case -760481445:
                                                                                                                                    default:
                                                                                                                                       break label1389;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var21 = -1294896761;
                                                                                                                              var21 = lM.dA(
                                                                                                                                 var21,
                                                                                                                                 -1718557712
                                                                                                                              );
                                                                                                                              break label1066;
                                                                                                                           case -1869124553:
                                                                                                                              try {
                                                                                                                                 var10005 = null;
                                                                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var34) {
                                                                                                                                 var10000 = var34;
                                                                                                                                 var21 = -719247576
                                                                                                                                    - -28387984
                                                                                                                                    + -69621853;
                                                                                                                                 switch (var21) {
                                                                                                                                    case -760481446:
                                                                                                                                       throw null;
                                                                                                                                    case -760481445:
                                                                                                                                    default:
                                                                                                                                       break label1389;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var21 = -1294896761;
                                                                                                                              var21 = lM.dz(
                                                                                                                                 var21,
                                                                                                                                 -332730949
                                                                                                                              );
                                                                                                                              break label1066;
                                                                                                                           case -1869124551:
                                                                                                                        }

                                                                                                                        label1063: {
                                                                                                                           try {
                                                                                                                              if (var20 != null) {
                                                                                                                                 break label1063;
                                                                                                                              }
                                                                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var84) {
                                                                                                                              var10000 = var84;
                                                                                                                              var21 = -719247576
                                                                                                                                 - -28387984
                                                                                                                                 + -69621853;
                                                                                                                              switch (var21) {
                                                                                                                                 case -760481446:
                                                                                                                                    throw null;
                                                                                                                                 case -760481445:
                                                                                                                                 default:
                                                                                                                                    break label1389;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = (
                                                                                                                                    -716747954
                                                                                                                                 )
                                                                                                                                 / (
                                                                                                                                    7
                                                                                                                                 )
                                                                                                                              + -1766731989;
                                                                                                                           continue;
                                                                                                                        }

                                                                                                                        var21 = -1119336385;
                                                                                                                        var21 = lM.dx(
                                                                                                                           var21, -21647183
                                                                                                                        );
                                                                                                                     }

                                                                                                                     switch (var21) {
                                                                                                                        case -1323765081:
                                                                                                                           as.P(
                                                                                                                              (boolean)((int)1745567224L ^ true),
                                                                                                                              0L,
                                                                                                                              Long.parseUnsignedLong("b0ena3hghhp58", 32)
                                                                                                                                 ^ -5748024566776011607L,
                                                                                                                              2
                                                                                                                           );
                                                                                                                           return null;
                                                                                                                        case -1323765080:
                                                                                                                     }

                                                                                                                     label1041: {
                                                                                                                        label1040: {
                                                                                                                           try {
                                                                                                                              var19 = var353.item(
                                                                                                                                 var355,
                                                                                                                                 var10002,
                                                                                                                                 var10003,
                                                                                                                                 var10004,
                                                                                                                                 var10005
                                                                                                                              );
                                                                                                                              if (var19 == Items.AIR) {
                                                                                                                                 break label1040;
                                                                                                                              }
                                                                                                                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var82) {
                                                                                                                              var10000 = var82;
                                                                                                                              var21 = -719247576
                                                                                                                                 - -28387984
                                                                                                                                 + -69621853;
                                                                                                                              switch (var21) {
                                                                                                                                 case -760481446:
                                                                                                                                    throw null;
                                                                                                                                 case -760481445:
                                                                                                                                 default:
                                                                                                                                    break label1389;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = -1484994990;
                                                                                                                           var21 = lM.dB(
                                                                                                                              var21,
                                                                                                                              1408107196
                                                                                                                           );
                                                                                                                           break label1041;
                                                                                                                        }

                                                                                                                        var21 = (
                                                                                                                              (483349641)
                                                                                                                                    + -1967928174
                                                                                                                                    + 523343948
                                                                                                                                 ^ -1168833370
                                                                                                                           )
                                                                                                                           + 984507912
                                                                                                                           + 150851379;
                                                                                                                     }

                                                                                                                     while (true) {
                                                                                                                        switch (var21) {
                                                                                                                           case -1064439046:
                                                                                                                              bR.d(
                                                                                                                                 14,
                                                                                                                                 Double.longBitsToDouble(
                                                                                                                                    Long.parseUnsignedLong(
                                                                                                                                          "6ddlk4ep97qe9", 32
                                                                                                                                       )
                                                                                                                                       ^ 2782859685174438345L
                                                                                                                                 )
                                                                                                                              );
                                                                                                                              cF.d(
                                                                                                                                 -3,
                                                                                                                                 Double.longBitsToDouble(
                                                                                                                                    Long.parseUnsignedLong(
                                                                                                                                          "6k4ioflv51mj6", 32
                                                                                                                                       )
                                                                                                                                       ^ 6193109733601237606L
                                                                                                                                 ),
                                                                                                                                 100.0,
                                                                                                                                 Double.longBitsToDouble(
                                                                                                                                    Long.parseUnsignedLong(
                                                                                                                                          "cmd83ejmqgapn", 32
                                                                                                                                       )
                                                                                                                                       ^ -8415816527933592777L
                                                                                                                                 ),
                                                                                                                                 Double.longBitsToDouble(
                                                                                                                                    Long.parseUnsignedLong(
                                                                                                                                          "15fcob6ur9itf", 32
                                                                                                                                       )
                                                                                                                                       ^ 5962088992910658479L
                                                                                                                                 ),
                                                                                                                                 2.0
                                                                                                                              );
                                                                                                                              var21 = Math.max(
                                                                                                                                    1066940407
                                                                                                                                          / (
                                                                                                                                             5
                                                                                                                                          )
                                                                                                                                       + -1651990288
                                                                                                                                       - (
                                                                                                                                          834201362
                                                                                                                                       ),
                                                                                                                                    1880595324
                                                                                                                                 )
                                                                                                                                 + -597322265;
                                                                                                                              break;
                                                                                                                           case -1064439045:
                                                                                                                           default:
                                                                                                                              label1051: {
                                                                                                                                 try {
                                                                                                                                    if (!x.contains(var19)) {
                                                                                                                                       break label1051;
                                                                                                                                    }
                                                                                                                                 } catch (ReflectiveOperationException | LinkageError | RuntimeException var83) {
                                                                                                                                    var10000 = var83;
                                                                                                                                    var21 = -719247576
                                                                                                                                       - -28387984
                                                                                                                                       + -69621853;
                                                                                                                                    switch (var21) {
                                                                                                                                       case -760481446:
                                                                                                                                          throw null;
                                                                                                                                       case -760481445:
                                                                                                                                       default:
                                                                                                                                          break label1389;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var21 = (
                                                                                                                                       (
                                                                                                                                                483349641
                                                                                                                                             )
                                                                                                                                             + (
                                                                                                                                                -1967928174
                                                                                                                                             )
                                                                                                                                             + 523343948
                                                                                                                                          ^ -1168833370
                                                                                                                                    )
                                                                                                                                    + 984507912
                                                                                                                                    + 150851379;
                                                                                                                                 break;
                                                                                                                              }

                                                                                                                              var21 = 739630962;
                                                                                                                              var21 = lM.dC(
                                                                                                                                 var21,
                                                                                                                                 -2110924970
                                                                                                                              );
                                                                                                                              break label1093;
                                                                                                                           case -1064439044:
                                                                                                                              try {
                                                                                                                                 var19 = null;
                                                                                                                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var32) {
                                                                                                                                 var10000 = var32;
                                                                                                                                 var21 = -719247576
                                                                                                                                    - -28387984
                                                                                                                                    + -69621853;
                                                                                                                                 switch (var21) {
                                                                                                                                    case -760481446:
                                                                                                                                       throw null;
                                                                                                                                    case -760481445:
                                                                                                                                    default:
                                                                                                                                       break label1389;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var21 = 739630962;
                                                                                                                              var21 = lM.dD(
                                                                                                                                 var21,
                                                                                                                                 -1428820827
                                                                                                                              );
                                                                                                                              break label1093;
                                                                                                                        }
                                                                                                                     }
                                                                                                                  case 976437573:
                                                                                                                     break label1351;
                                                                                                                  case 976437574:
                                                                                                               }

                                                                                                               try {
                                                                                                                  if (var16 == SchematicWork.COMPLETE) {
                                                                                                                     break;
                                                                                                                  }
                                                                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var86) {
                                                                                                                  var10000 = var86;
                                                                                                                  var21 = -719247576
                                                                                                                     - -28387984
                                                                                                                     + -69621853;
                                                                                                                  switch (var21) {
                                                                                                                     case -760481446:
                                                                                                                        throw null;
                                                                                                                     case -760481445:
                                                                                                                     default:
                                                                                                                        break label1389;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = Math.max(
                                                                                                                     Math.max(
                                                                                                                        (1603850208)
                                                                                                                           + (-1322080516)
                                                                                                                           - (21181638),
                                                                                                                        -2108880437
                                                                                                                     ),
                                                                                                                     1984987653
                                                                                                                  )
                                                                                                                  - (1008550081);
                                                                                                            }

                                                                                                            var21 = 739630962;
                                                                                                            var21 = lM.dw(var21, 1336764911);
                                                                                                            break label1093;
                                                                                                         }

                                                                                                         var21 = 739630962;
                                                                                                         var21 = lM.du(var21, 1054182717);
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         switch (var21) {
                                                                                                            case 1805705753:
                                                                                                               break label1351;
                                                                                                            case 1805705754:
                                                                                                               BlockPos var356;
                                                                                                               nP var357;
                                                                                                               nP var358;
                                                                                                               Item var359;
                                                                                                               int var360;
                                                                                                               int var10006;
                                                                                                               int var10007;
                                                                                                               Item var10008;
                                                                                                               label1023: {
                                                                                                                  label1022: {
                                                                                                                     try {
                                                                                                                        var354 = C;
                                                                                                                        var356 = var125.a();
                                                                                                                        var357 = new nP;
                                                                                                                        var358 = var357;
                                                                                                                        var359 = var128;
                                                                                                                        var360 = var17;
                                                                                                                        var10006 = var18;
                                                                                                                        var10007 = var15;
                                                                                                                        var10008 = var19;
                                                                                                                        if (var19 != null) {
                                                                                                                           break label1022;
                                                                                                                        }
                                                                                                                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var80) {
                                                                                                                        var10000 = var80;
                                                                                                                        var21 = -719247576
                                                                                                                           - -28387984
                                                                                                                           + -69621853;
                                                                                                                        switch (var21) {
                                                                                                                           case -760481446:
                                                                                                                              throw null;
                                                                                                                           case -760481445:
                                                                                                                           default:
                                                                                                                              break label1389;
                                                                                                                        }
                                                                                                                     }

                                                                                                                     var21 = (436924373)
                                                                                                                        - (1196643072)
                                                                                                                        + -896253714;
                                                                                                                     break label1023;
                                                                                                                  }

                                                                                                                  var21 = -914865179;
                                                                                                                  var21 = lM.dI(
                                                                                                                     var21, 1795248774
                                                                                                                  );
                                                                                                               }

                                                                                                               int var10009;
                                                                                                               switch (var21) {
                                                                                                                  case -1655972415:
                                                                                                                     dz.g(
                                                                                                                        Double.longBitsToDouble(
                                                                                                                           Long.parseUnsignedLong("ao7o6aahfu41e", 32)
                                                                                                                              ^ -6044105222916206546L
                                                                                                                        ),
                                                                                                                        Double.longBitsToDouble(
                                                                                                                           Long.parseUnsignedLong("bloadrj2uhvso", 32)
                                                                                                                              ^ -8858213381452529768L
                                                                                                                        ),
                                                                                                                        2
                                                                                                                     );
                                                                                                                     bX.B(
                                                                                                                        10,
                                                                                                                        (boolean)(0)
                                                                                                                     );
                                                                                                                  case -1655972414:
                                                                                                                     try {
                                                                                                                        var10009 = 1;
                                                                                                                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var28) {
                                                                                                                        var10000 = var28;
                                                                                                                        var21 = -719247576
                                                                                                                           - -28387984
                                                                                                                           + -69621853;
                                                                                                                        switch (var21) {
                                                                                                                           case -760481446:
                                                                                                                              throw null;
                                                                                                                           case -760481445:
                                                                                                                           default:
                                                                                                                              break label1389;
                                                                                                                        }
                                                                                                                     }

                                                                                                                     var21 = Math.max(
                                                                                                                           -268348386,
                                                                                                                           -915435142
                                                                                                                        )
                                                                                                                        + 338334513;
                                                                                                                     break;
                                                                                                                  case -1655972413:
                                                                                                                  default:
                                                                                                                     try {
                                                                                                                        var10009 = 0;
                                                                                                                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var29) {
                                                                                                                        var10000 = var29;
                                                                                                                        var21 = -719247576
                                                                                                                           - -28387984
                                                                                                                           + -69621853;
                                                                                                                        switch (var21) {
                                                                                                                           case -760481446:
                                                                                                                              throw null;
                                                                                                                           case -760481445:
                                                                                                                           default:
                                                                                                                              break label1389;
                                                                                                                        }
                                                                                                                     }

                                                                                                                     var21 = -268348386;
                                                                                                                     var21 = lM.dJ(
                                                                                                                        var21, 1477989137
                                                                                                                     );
                                                                                                               }

                                                                                                               switch (var21) {
                                                                                                                  case 69986127:
                                                                                                                  default:
                                                                                                                     label1015: {
                                                                                                                        try {
                                                                                                                           var358./* $VF: Unable to resugar constructor */<init>(
                                                                                                                              var359,
                                                                                                                              var360,
                                                                                                                              var10006,
                                                                                                                              (boolean)var10007,
                                                                                                                              var10008,
                                                                                                                              var10009
                                                                                                                           );
                                                                                                                           var354.put(var356, var357);
                                                                                                                           if (var15 == 0) {
                                                                                                                              break label1015;
                                                                                                                           }
                                                                                                                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var79) {
                                                                                                                           var10000 = var79;
                                                                                                                           var21 = -719247576
                                                                                                                              - -28387984
                                                                                                                              + -69621853;
                                                                                                                           switch (var21) {
                                                                                                                              case -760481446:
                                                                                                                                 throw null;
                                                                                                                              case -760481445:
                                                                                                                              default:
                                                                                                                                 break label1389;
                                                                                                                           }
                                                                                                                        }

                                                                                                                        var21 = Math.max(
                                                                                                                              1901991119,
                                                                                                                              -1565960318
                                                                                                                           )
                                                                                                                           + (1557658401)
                                                                                                                           - 1653943765;
                                                                                                                        continue;
                                                                                                                     }

                                                                                                                     var21 = -1890503352
                                                                                                                              / 2
                                                                                                                           + -1668747733
                                                                                                                           + 392072906
                                                                                                                        ^ -712638943;
                                                                                                                     continue label1270;
                                                                                                                  case 69986128:
                                                                                                                     eT.h(
                                                                                                                        127,
                                                                                                                        1,
                                                                                                                        0,
                                                                                                                        1,
                                                                                                                        2,
                                                                                                                        5,
                                                                                                                        0,
                                                                                                                        1,
                                                                                                                        -1,
                                                                                                                        0,
                                                                                                                        3
                                                                                                                     );
                                                                                                                     rY.a();
                                                                                                                     return null;
                                                                                                               }
                                                                                                            case 1805705755:
                                                                                                               try {
                                                                                                                  D.computeIfAbsent(
                                                                                                                        var11,
                                                                                                                        var0x -> new LongLinkedOpenHashSet()
                                                                                                                     )
                                                                                                                     .add(var125.a().asLong());
                                                                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var27) {
                                                                                                                  var10000 = var27;
                                                                                                                  var21 = -719247576
                                                                                                                     - -28387984
                                                                                                                     + -69621853;
                                                                                                                  switch (var21) {
                                                                                                                     case -760481446:
                                                                                                                        throw null;
                                                                                                                     case -760481445:
                                                                                                                     default:
                                                                                                                        break label1389;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = -1890503352;
                                                                                                               var21 = lM.dK(
                                                                                                                  var21, -790482876
                                                                                                               );
                                                                                                               continue label1270;
                                                                                                            case 1805705756:
                                                                                                               try {
                                                                                                                  G(q, var11, var128, var17);
                                                                                                                  G(r, var11, var128, var18);
                                                                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var31) {
                                                                                                                  var10000 = var31;
                                                                                                                  var21 = -719247576
                                                                                                                     - -28387984
                                                                                                                     + -69621853;
                                                                                                                  switch (var21) {
                                                                                                                     case -760481446:
                                                                                                                        throw null;
                                                                                                                     case -760481445:
                                                                                                                     default:
                                                                                                                        break label1389;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = -754457293;
                                                                                                               var21 = lM.dF(
                                                                                                                  var21, 1068017098
                                                                                                               );
                                                                                                               continue;
                                                                                                            case 1805705757:
                                                                                                               label1009: {
                                                                                                                  try {
                                                                                                                     if (var19 == null) {
                                                                                                                        break label1009;
                                                                                                                     }
                                                                                                                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var78) {
                                                                                                                     var10000 = var78;
                                                                                                                     var21 = -719247576
                                                                                                                        - -28387984
                                                                                                                        + -69621853;
                                                                                                                     switch (var21) {
                                                                                                                        case -760481446:
                                                                                                                           throw null;
                                                                                                                        case -760481445:
                                                                                                                        default:
                                                                                                                           break label1389;
                                                                                                                     }
                                                                                                                  }

                                                                                                                  var21 = (
                                                                                                                           1727438849
                                                                                                                              + 2070058010
                                                                                                                        )
                                                                                                                        * (1450430779)
                                                                                                                     - (211364635);
                                                                                                                  continue;
                                                                                                               }

                                                                                                               var21 = -233173739;
                                                                                                               var21 = lM.dG(
                                                                                                                  var21, 574888262
                                                                                                               );
                                                                                                               continue;
                                                                                                            case 1805705758:
                                                                                                               try {
                                                                                                                  G(q, var11, var19, 1);
                                                                                                                  G(
                                                                                                                     s,
                                                                                                                     var11,
                                                                                                                     var19,
                                                                                                                     1
                                                                                                                  );
                                                                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var30) {
                                                                                                                  var10000 = var30;
                                                                                                                  var21 = -719247576
                                                                                                                     - -28387984
                                                                                                                     + -69621853;
                                                                                                                  switch (var21) {
                                                                                                                     case -760481446:
                                                                                                                        throw null;
                                                                                                                     case -760481445:
                                                                                                                     default:
                                                                                                                        break label1389;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = -233173739;
                                                                                                               var21 = lM.dH(
                                                                                                                  var21, 805943796
                                                                                                               );
                                                                                                               continue;
                                                                                                            case 1805705759:
                                                                                                         }

                                                                                                         label1032: {
                                                                                                            try {
                                                                                                               if (var128 == null) {
                                                                                                                  break label1032;
                                                                                                               }
                                                                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var81) {
                                                                                                               var10000 = var81;
                                                                                                               var21 = -719247576
                                                                                                                  - -28387984
                                                                                                                  + -69621853;
                                                                                                               switch (var21) {
                                                                                                                  case -760481446:
                                                                                                                     throw null;
                                                                                                                  case -760481445:
                                                                                                                  default:
                                                                                                                     break label1389;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = -1144826198;
                                                                                                            var21 = lM.dE(var21, -1717954449);
                                                                                                            continue;
                                                                                                         }

                                                                                                         var21 = Math.max(
                                                                                                                  Math.max(
                                                                                                                     -754457293,
                                                                                                                     42775608
                                                                                                                  ),
                                                                                                                  923017545
                                                                                                               )
                                                                                                               / 4
                                                                                                            + 1574951371;
                                                                                                      }
                                                                                                   case 895522743:
                                                                                                      label1117: {
                                                                                                         label1116: {
                                                                                                            try {
                                                                                                               var352 = (BlockState)var125.b();
                                                                                                               if (!var12) {
                                                                                                                  break label1116;
                                                                                                               }
                                                                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var90) {
                                                                                                               var10000 = var90;
                                                                                                               var21 = -719247576
                                                                                                                  - -28387984
                                                                                                                  + -69621853;
                                                                                                               switch (var21) {
                                                                                                                  case -760481446:
                                                                                                                     throw null;
                                                                                                                  case -760481445:
                                                                                                                  default:
                                                                                                                     break label1389;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = 1251494865;
                                                                                                            var21 = lM.dn(var21, 1975685448);
                                                                                                            break label1117;
                                                                                                         }

                                                                                                         var21 = Math.max(
                                                                                                               Math.max(
                                                                                                                  -1339873498,
                                                                                                                  -1877914425
                                                                                                               ),
                                                                                                               -3030783
                                                                                                            )
                                                                                                            + (-71842525);
                                                                                                      }

                                                                                                      BlockState var10001;
                                                                                                      switch (var21) {
                                                                                                         case -74873310:
                                                                                                         default:
                                                                                                            try {
                                                                                                               var10001 = var0.world.getBlockState(var125.a());
                                                                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var40) {
                                                                                                               var10000 = var40;
                                                                                                               var21 = -719247576
                                                                                                                  - -28387984
                                                                                                                  + -69621853;
                                                                                                               switch (var21) {
                                                                                                                  case -760481446:
                                                                                                                     throw null;
                                                                                                                  case -760481445:
                                                                                                                  default:
                                                                                                                     break label1389;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = 217266896;
                                                                                                            var21 = lM.do(var21, 1677706567);
                                                                                                            break;
                                                                                                         case -74873309:
                                                                                                            throw null;
                                                                                                         case -74873308:
                                                                                                            try {
                                                                                                               var10001 = null;
                                                                                                            } catch (ReflectiveOperationException | LinkageError | RuntimeException var39) {
                                                                                                               var10000 = var39;
                                                                                                               var21 = -719247576
                                                                                                                  - -28387984
                                                                                                                  + -69621853;
                                                                                                               switch (var21) {
                                                                                                                  case -760481446:
                                                                                                                     throw null;
                                                                                                                  case -760481445:
                                                                                                                  default:
                                                                                                                     break label1389;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = 217266896;
                                                                                                            var21 = lM.dp(var21, -1607554896);
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         switch (var21) {
                                                                                                            case 840254439:
                                                                                                               tk.a(1);
                                                                                                               qN.h(
                                                                                                                  Long.parseUnsignedLong("7j4qe5bq879lg", 32)
                                                                                                                     ^ 8760431646563608240L
                                                                                                               );
                                                                                                               var21 = -1147894153;
                                                                                                               var21 = lM.cM(
                                                                                                                  var21, 1275215813
                                                                                                               );
                                                                                                               break;
                                                                                                            case 840254440:
                                                                                                            default:
                                                                                                               try {
                                                                                                                  var17 = qY.I(var352, var10001);
                                                                                                               } catch (ReflectiveOperationException | LinkageError | RuntimeException var38) {
                                                                                                                  var10000 = var38;
                                                                                                                  var21 = -719247576
                                                                                                                     - -28387984
                                                                                                                     + -69621853;
                                                                                                                  switch (var21) {
                                                                                                                     case -760481446:
                                                                                                                        throw null;
                                                                                                                     case -760481445:
                                                                                                                     default:
                                                                                                                        break label1389;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = -415529916;
                                                                                                               var21 = lM.dq(var21, -121433661);
                                                                                                               continue label1147;
                                                                                                         }
                                                                                                      }
                                                                                                   case 895522744:
                                                                                                      label1106: {
                                                                                                         try {
                                                                                                            if (!var12) {
                                                                                                               break label1106;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var89) {
                                                                                                            var10000 = var89;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = 353707733;
                                                                                                         var21 = lM.dl(var21, -1001272896);
                                                                                                         break;
                                                                                                      }

                                                                                                      var21 = (
                                                                                                               -99670229 / 14
                                                                                                                  - (1461357197)
                                                                                                                  - 381994451
                                                                                                            )
                                                                                                            * -1580993079
                                                                                                         - 692972147;
                                                                                                      break;
                                                                                                   case 895522745:
                                                                                                      label1100: {
                                                                                                         try {
                                                                                                            if (!qY.J(var125.a(), (BlockState)var125.b(), sC::F)
                                                                                                               )
                                                                                                             {
                                                                                                               break label1100;
                                                                                                            }
                                                                                                         } catch (ReflectiveOperationException | LinkageError | RuntimeException var88) {
                                                                                                            var10000 = var88;
                                                                                                            var21 = -719247576
                                                                                                               - -28387984
                                                                                                               + -69621853;
                                                                                                            switch (var21) {
                                                                                                               case -760481446:
                                                                                                                  throw null;
                                                                                                               case -760481445:
                                                                                                               default:
                                                                                                                  break label1389;
                                                                                                            }
                                                                                                         }

                                                                                                         var21 = 604341689;
                                                                                                         var21 = lM.ds(var21, -1351978548);
                                                                                                         continue;
                                                                                                      }

                                                                                                      var21 = (
                                                                                                               Math.max(
                                                                                                                     -1117078860
                                                                                                                        / (11),
                                                                                                                     1328621584
                                                                                                                  )
                                                                                                                  - -331918392
                                                                                                            )
                                                                                                            * -1241654001
                                                                                                         ^ 426577806;
                                                                                                }
                                                                                             }
                                                                                          case -706625054:
                                                                                             throw null;
                                                                                       }
                                                                                    case 1636249553:
                                                                                       U.m(
                                                                                          Double.longBitsToDouble(
                                                                                             Long.parseUnsignedLong("3pavmrb6rtjrb", 32) ^ -8981313612245184661L
                                                                                          ),
                                                                                          Double.longBitsToDouble(
                                                                                             Long.parseUnsignedLong("58k9s9f6dss65", 32) ^ -1467825707288727355L
                                                                                          ),
                                                                                          2,
                                                                                          256,
                                                                                          9,
                                                                                          10,
                                                                                          2,
                                                                                          1,
                                                                                          -9569
                                                                                       );
                                                                                       var21 = (1140842700 - 972225565)
                                                                                             / (9)
                                                                                          ^ -1844522008;
                                                                                 }
                                                                              }
                                                                           case 1384873450:
                                                                              break label1282;
                                                                        }
                                                                     case -513964572:
                                                                        throw null;
                                                                  }
                                                               case -1374295621:
                                                               default:
                                                                  label1267: {
                                                                     try {
                                                                        if (var10) {
                                                                           break label1267;
                                                                        }
                                                                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var107) {
                                                                        var10000 = var107;
                                                                        var21 = -719247576 - -28387984 + -69621853;
                                                                        switch (var21) {
                                                                           case -760481446:
                                                                              throw null;
                                                                           case -760481445:
                                                                           default:
                                                                              break label1389;
                                                                        }
                                                                     }

                                                                     var21 = Math.max(
                                                                           (1214311047 + (-1767522996))
                                                                              * -1045164443,
                                                                           599821963
                                                                        )
                                                                        + (1072441722);
                                                                     break;
                                                                  }

                                                                  var21 = Math.max(
                                                                        ((-1791278406) + -1993851977)
                                                                           / (8),
                                                                        196511966
                                                                     )
                                                                     - 1570807588;
                                                                  break;
                                                               case -1374295620:
                                                                  throw null;
                                                            }
                                                         }
                                                   }
                                                }
                                             }

                                             wa.c(Long.parseUnsignedLong("30jtfgd1032mn", 32) ^ -3481194015263656664L);
                                             return fO.a();
                                          }
                                       case -570255111:
                                          try {
                                             G(q, var125.a().getY(), var127.e(), -var127.f());
                                             G(s, var125.a().getY(), var127.e(), -var127.f());
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var59) {
                                             var10000 = var59;
                                             var21 = -719247576 - -28387984 + -69621853;
                                             switch (var21) {
                                                case -760481446:
                                                   throw null;
                                                case -760481445:
                                                default:
                                                   break label1389;
                                             }
                                          }

                                          var21 = -721079599;
                                          var21 = lM.el(var21, 1036976308);
                                          break;
                                       case -570255110:
                                          label1321: {
                                             try {
                                                if (var127.e() == null) {
                                                   break label1321;
                                                }
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var112) {
                                                var10000 = var112;
                                                var21 = -719247576 - -28387984 + -69621853;
                                                switch (var21) {
                                                   case -760481446:
                                                      throw null;
                                                   case -760481445:
                                                   default:
                                                      break label1389;
                                                }
                                             }

                                             var21 = (
                                                      Math.max((570933521) * 1884597743, 278730862)
                                                         - 934736773
                                                   )
                                                   * 1092422383
                                                ^ 229644158;
                                             break;
                                          }

                                          var21 = (
                                                Math.max(-721079599, -897076416) - -667506221
                                                   ^ -1265262506
                                             )
                                             - 1784188851;
                                          break;
                                       case -570255109:
                                          try {
                                             G(q, var125.a().getY(), var127.a(), -var127.b());
                                             G(r, var125.a().getY(), var127.a(), -var127.c());
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var60) {
                                             var10000 = var60;
                                             var21 = -719247576 - -28387984 + -69621853;
                                             switch (var21) {
                                                case -760481446:
                                                   throw null;
                                                case -760481445:
                                                default:
                                                   break label1389;
                                             }
                                          }

                                          var21 = (1278578660) * -595989683 * 2116952829
                                             ^ 719526334;
                                    }
                                 }
                              case -665388711:
                                 try {
                                    TreeMap var123 = new TreeMap();
                                    TreeMap var124 = new TreeMap();
                                    TreeMap var126 = new TreeMap();
                                    q.forEach((var1x, var2x) -> var123.put(var1x, Map.copyOf((Map<? extends Item, ? extends Integer>)var2x)));
                                    r.forEach((var1x, var2x) -> var124.put(var1x, Map.copyOf((Map<? extends Item, ? extends Integer>)var2x)));
                                    s.forEach((var1x, var2x) -> var126.put(var1x, Map.copyOf((Map<? extends Item, ? extends Integer>)var2x)));
                                    t.clear();
                                    D.forEach((var0x, var1x) -> {
                                       if (!var1x.isEmpty()) {
                                          t.put(var0x, BlockPos.fromLong(var1x.firstLong()));
                                       }
                                    });
                                    A = Map.copyOf(z);
                                    u = new fO(
                                       (boolean)(1),
                                       Collections.unmodifiableMap(var123),
                                       Collections.unmodifiableMap(var124),
                                       Map.copyOf(t),
                                       Collections.unmodifiableMap(var126)
                                    );
                                    p = null;
                                    v = (boolean)(0);
                                 } catch (ReflectiveOperationException | LinkageError | RuntimeException var25) {
                                    var10000 = var25;
                                    var21 = -719247576 - -28387984 + -69621853;
                                    switch (var21) {
                                       case -760481446:
                                          throw null;
                                       case -760481445:
                                       default:
                                          break label1389;
                                    }
                                 }

                                 var21 = (146437604 / 9 ^ -1905397490)
                                       * 39064799
                                       * (-1590147649)
                                    + -586838440;
                                 continue label1368;
                              case -665388710:
                                 break label1351;
                              case -665388709:
                              default:
                                 label961: {
                                    try {
                                       if (var122 >= (2048)) {
                                          break label961;
                                       }
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var73) {
                                       var10000 = var73;
                                       var21 = -719247576 - -28387984 + -69621853;
                                       switch (var21) {
                                          case -760481446:
                                             throw null;
                                          case -760481445:
                                          default:
                                             break label1389;
                                       }
                                    }

                                    var21 = 351623745;
                                    var21 = lM.ef(var21, 761604688);
                                    break;
                                 }

                                 var21 = 1661447188;
                                 var21 = lM.ee(var21, 711901493);
                                 break;
                              case -665388708:
                                 label949: {
                                    try {
                                       if (!p.hasNext()) {
                                          break label949;
                                       }
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var71) {
                                       var10000 = var71;
                                       var21 = -719247576 - -28387984 + -69621853;
                                       switch (var21) {
                                          case -760481446:
                                             throw null;
                                          case -760481445:
                                          default:
                                             break label1389;
                                       }
                                    }

                                    var21 = 1604607827;
                                    var21 = lM.eh(var21, -747770730);
                                    continue;
                                 }

                                 var21 = 1661447188;
                                 var21 = lM.eg(var21, 40525463);
                           }
                        }

                        eH.U(2, false, -5, 1000, false, 13);
                        nQ.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("e321fqifi56n6", 32) ^ 6807243427019922150L),
                           1000,
                           100,
                           11,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("13682nfn07c5t", 32) ^ -5879164832380112707L),
                           -0.5
                        );
                        return null;
                     case -669210610:
                        try {
                           var345 = u;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var65) {
                           var10000 = var65;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = -1051760774;
                        var21 = lM.dP(var21, 1962281851);
                        break;
                     case -669210609:
                        label942: {
                           try {
                              if (!u.f()) {
                                 break label942;
                              }
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var70) {
                              var10000 = var70;
                              var21 = -719247576 - -28387984 + -69621853;
                              switch (var21) {
                                 case -760481446:
                                    throw null;
                                 case -760481445:
                                 default:
                                    break label1389;
                              }
                           }

                           var21 = 1676832079;
                           var21 = lM.dT(var21, -421960784);
                           continue;
                        }

                        var21 = 966742548;
                        var21 = lM.dS(var21, -1360215316);
                        continue;
                     case -669210608:
                        try {
                           var345 = u;
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var64) {
                           var10000 = var64;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = -798108983;
                        var21 = lM.dV(var21, -100105136);
                        break;
                     case -669210607:
                        label936: {
                           try {
                              if (!B.isEmpty()) {
                                 break label936;
                              }
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var69) {
                              var10000 = var69;
                              var21 = -719247576 - -28387984 + -69621853;
                              switch (var21) {
                                 case -760481446:
                                    throw null;
                                 case -760481445:
                                 default:
                                    break label1389;
                              }
                           }

                           var21 = 46265966;
                           var21 = lM.dU(var21, 1129097290);
                           continue;
                        }

                        var21 = -746772497 ^ -1811914014 ^ -1620972258;
                        continue;
                     case -669210606:
                     default:
                        label1364: {
                           try {
                              m.h(8192, sC::I);
                              if (m.i) {
                                 break label1364;
                              }
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var117) {
                              var10000 = var117;
                              var21 = -719247576 - -28387984 + -69621853;
                              switch (var21) {
                                 case -760481446:
                                    throw null;
                                 case -760481445:
                                 default:
                                    break label1389;
                              }
                           }

                           var21 = 703482421;
                           var21 = lM.dO(var21, 1489466230);
                           continue;
                        }

                        var21 = 852893492;
                        var21 = lM.dN(var21, 1958595956);
                        continue;
                     case -669210605:
                        ArrayList var3;
                        Iterator var4;
                        try {
                           var3 = new ArrayList();
                           var4 = B.iterator();
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var24) {
                           var10000 = var24;
                           var21 = -719247576 - -28387984 + -69621853;
                           switch (var21) {
                              case -760481446:
                                 throw null;
                              case -760481445:
                              default:
                                 break label1389;
                           }
                        }

                        var21 = 185509816;
                        var21 = lM.dW(var21, -2019803791);

                        label930:
                        while (true) {
                           switch (var21) {
                              case -1799688428:
                                 mC.c(Double.longBitsToDouble(Long.parseUnsignedLong("1uildljc398sh", 32) ^ 2358388312755184529L));
                                 fI.m(
                                    Long.parseUnsignedLong("98q2ok86ltunj", 32) ^ 7752849305486034188L,
                                    Long.parseUnsignedLong("a13as8eus2bmi", 32) ^ 6877739609908760867L,
                                    Long.parseUnsignedLong("7b2bku0k9m7kj", 32) ^ 8469429149069156051L
                                 );
                              case -1799688427:
                              default:
                                 break;
                              case -1799688426:
                                 try {
                                    p = var3.iterator();
                                 } catch (ReflectiveOperationException | LinkageError | RuntimeException var22) {
                                    var10000 = var22;
                                    var21 = -719247576 - -28387984 + -69621853;
                                    switch (var21) {
                                       case -760481446:
                                          throw null;
                                       case -760481445:
                                       default:
                                          break label1389;
                                    }
                                 }

                                 var21 = (-1409748371 - (1926826698)) / 8 + (-789009639);
                                 continue label1368;
                              case -1799688425:
                                 label919: {
                                    try {
                                       if (var3.size() >= (2048)) {
                                          break label919;
                                       }
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var67) {
                                       var10000 = var67;
                                       var21 = -719247576 - -28387984 + -69621853;
                                       switch (var21) {
                                          case -760481446:
                                             throw null;
                                          case -760481445:
                                          default:
                                             break label1389;
                                       }
                                    }

                                    var21 = -1477464409;
                                    var21 = lM.dZ(var21, 1477666661);
                                    continue;
                                 }

                                 var21 = -583631670;
                                 var21 = lM.dY(var21, -1285918931);
                                 continue;
                              case -1799688424:
                                 sA var6;
                                 label913: {
                                    label912: {
                                       try {
                                          BlockPos var5 = (BlockPos)var4.next();
                                          var4.remove();
                                          var6 = m.b.getOrDefault(var5.getY(), Map.of()).get(var5);
                                          if (var6 == null) {
                                             break label912;
                                          }
                                       } catch (ReflectiveOperationException | LinkageError | RuntimeException var66) {
                                          var10000 = var66;
                                          var21 = -719247576 - -28387984 + -69621853;
                                          switch (var21) {
                                             case -760481446:
                                                throw null;
                                             case -760481445:
                                             default:
                                                break label1389;
                                          }
                                       }

                                       var21 = 1857870084;
                                       var21 = lM.eb(var21, -840762461);
                                       break label913;
                                    }

                                    var21 = -52196237;
                                    var21 = lM.ea(var21, -1118600945);
                                 }

                                 while (true) {
                                    switch (var21) {
                                       case 1359838296:
                                          return null;
                                       case 1359838297:
                                       default:
                                          try {
                                             var3.add(var6);
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var23) {
                                             var10000 = var23;
                                             var21 = -719247576 - -28387984 + -69621853;
                                             switch (var21) {
                                                case -760481446:
                                                   throw null;
                                                case -760481445:
                                                default:
                                                   break label1389;
                                             }
                                          }

                                          var21 = Math.max(-52196237 + 1862574883, -1353174886)
                                                * -1438875219
                                             - (1576878596);
                                          break;
                                       case 1359838298:
                                          var21 = 185509816 / (16) + -1811282790;
                                          continue label930;
                                    }
                                 }
                           }

                           label927: {
                              try {
                                 if (!var4.hasNext()) {
                                    break label927;
                                 }
                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var68) {
                                 var10000 = var68;
                                 var21 = -719247576 - -28387984 + -69621853;
                                 switch (var21) {
                                    case -760481446:
                                       throw null;
                                    case -760481445:
                                    default:
                                       break label1389;
                                 }
                              }

                              var21 = Math.max(-125308555 / 16, -909440353) ^ 1798475791;
                              continue;
                           }

                           var21 = -583631670;
                           var21 = lM.dX(var21, 514090126);
                        }
                     case -669210604:
                        throw null;
                  }

                  switch (var21) {
                     case -771785261:
                        return var345;
                     case -771785260:
                        return fO.a();
                     case -771785259:
                        return var345;
                     case -771785258:
                     default:
                        return var345;
                  }
               }
            case 2029685535:
               if (var0.world == null) {
                  var21 = (-854554128) - (-1379936740) + (1504302921);
               } else {
                  var21 = Math.max(-477632360 - -977436950, -316103049) ^ 1697702578;
               }
               break;
            case 2029685536:
               nh.values();
            case 2029685530:
               try {
                  d = new qu();
               } catch (ReflectiveOperationException | LinkageError | RuntimeException var120) {
                  var10000 = var120;
                  var21 = -719247576 - -28387984 + -69621853;
                  switch (var21) {
                     case -760481446:
                        throw null;
                     case -760481445:
                     default:
                        break label1389;
                  }
               }

               var21 = ((1014402806) + (-1503034117)) * (-586416313) - -1889334343;
               break;
            case 2029685537:
               if (var0.player != null) {
                  var21 = Math.max((594207514) * -483732825 * 422681209, 814209872)
                     - (-1215475663);
               } else {
                  var21 = -854554128;
                  var21 = lM.cN(var21, -959747047);
               }
         }
      }

      ReflectiveOperationException var121 = var10000;
      c(var121);
      u = fO.a();
      n = null;
      v = (boolean)(0);
      return u;
   }

   public static boolean w(Object var0, List<Object> var1, Object var2, List<Object> var3) {
      int var4 = 1714881847;
      var4 = lM.bz(var4, -1036642148);

      while (true) {
         int var10000;
         switch (var4) {
            case -1113348785:
               var10000 = 1;
               var4 = -1242978633;
               var4 = lM.bx(var4, -1101087596);
               break;
            case -1113348784:
               iC.w(
                  1,
                  0,
                  -2,
                  0,
                  -1,
                  2
               );
               tm.u(1, -1, (boolean)(1), -1);
               return (boolean)(0);
            case -1113348783:
               var10000 = 0;
               var4 = -1242978633;
               var4 = lM.by(var4, 1546856082);
               break;
            case -1113348782:
               if (var1.equals(var3)) {
                  var4 = -620220641;
                  var4 = lM.bw(var4, -1160167855);
               } else {
                  var4 = -1657770779;
                  var4 = lM.bv(var4, 52671000);
               }
               continue;
            case -1113348781:
            default:
               if (var0 == var2) {
                  var4 = 370282784;
                  var4 = lM.bs(var4, 680400273);
               } else {
                  var4 = ((-1657770779) - (-612732823)) * (-590391237) ^ 1448900037;
               }
               continue;
            case -1113348780:
               if (var1 != null) {
                  var4 = 1642901855;
                  var4 = lM.bu(var4, -615639361);
               } else {
                  var4 = -1657770779;
                  var4 = lM.bt(var4, -986358457);
               }
               continue;
         }

         switch (var4) {
            case 724141009:
            default:
               return (boolean)var10000;
            case 724141010:
               return (boolean)((int)-420546178L ^ true);
         }
      }
   }

   private static void x(MinecraftClient var0, aU var1) {
      l = List.copyOf(var1.e());
      y(var0.world, var1.b());
   }

   public static void y(Object var0, List<Object> var1) {
      int var2 = 1723075531;
      var2 = lM.aL(var2, -696960971);

      while (true) {
         switch (var2) {
            case 296022281:
               j.c(var0);
               k = var1;
               g.n();
               h.g();
               return;
            case 296022282:
               return;
            case 296022283:
            default:
               if (w(j.a(), k, var0, var1)) {
                  var2 = Math.max(-1445609506, 800502089)
                        + (1535679952)
                        + (-1404031657)
                        + (-1219770621)
                     ^ -8408455;
               } else {
                  var2 = -386484905;
                  var2 = lM.aK(var2, 1477055738);
               }
               break;
            case 296022284:
               throw null;
         }
      }
   }

   public static boolean z(BlockPos var0) {
      return g.o(var0);
   }

   public static void A(BlockPos var0) {
      g.b(1);
      g.i(var0, (boolean)((int)88000876L ^ true), (boolean)((int)-1201882447L ^ true), () -> SchematicWork.COMPLETE);
   }

   public static Set<Long> B() {
      return h.e();
   }

   public static int C() {
      return h.}

   public static void D() {
      h.g();
   }

   public static void E(List<rT> var0) {
      l = List.copyOf(var0);
   }

   private static BlockState F(BlockPos var0) {
      int var2 = 1510006878;
      var2 = lM.bR(var2, -1661664390);
      BlockState var10000;
      switch (var2) {
         case -1046561519:
            throw null;
         case -1046561518:
         default:
            sA var1 = m.b.getOrDefault(var0.getY(), Map.of()).get(var0);
            if (var1 == null) {
               var2 = -728840579;
               var2 = lM.bO(var2, -2081333514);
            } else {
               var2 = Math.max(1828324319, 561062568) - (2140998640);
            }

            switch (var2) {
               case -312674322:
                  sL.a();
                  oV.i(
                     -6,
                     100,
                     0,
                     0,
                     0,
                     -1
                  );
               case -312674321:
                  var10000 = (BlockState)var1.b();
                  var2 = 183290285;
                  var2 = lM.bQ(var2, -918814918);
                  break;
               case -312674320:
               default:
                  var10000 = null;
                  var2 = 183290285;
                  var2 = lM.bP(var2, 1400385199);
            }
      }

      while (true) {
         switch (var2) {
            case 151229278:
               ey.i(1, 1);
               AutoReconnectBridge.toggle();
               var2 = -1541804858;
               var2 = lM.bN(var2, -354552834);
               break;
            case 151229279:
            default:
               return var10000;
         }
      }
   }

   private static void G(Map<Integer, Map<Item, Integer>> var0, int var1, Item var2, int var3) {
      int var6 = ((-134198698) + 1571253156 ^ 1719615419)
         - (-147015204)
         - (1927976206)
         - -20446342;

      while (true) {
         switch (var6) {
            case -890685478:
               vl.e(-4, -1);
               var6 = (-433910984) / (5) ^ -2136284888;
               break;
            case -890685477:
               return;
            case -890685476:
               Map var4 = var0.computeIfAbsent(var1, var0x -> new HashMap());
               int var5 = var4.getOrDefault(var2, 0) + var3;
               if (var5 > 0) {
                  var6 = (1881462822 * (-404229117) * -463554765 ^ 1448189600)
                     + 610967868
                     + (-1575739383);
               } else {
                  var6 = 699913028;
                  var6 = lM.eI(var6, 249471441);
               }

               while (true) {
                  switch (var6) {
                     case -2083189930:
                        if (var4.isEmpty()) {
                           var6 = -1914943717;
                           var6 = lM.eL(var6, -1887468866);
                        } else {
                           var6 = 1144938107;
                           var6 = lM.eK(var6, 832789875);
                        }
                        break;
                     case -2083189929:
                        return;
                     case -2083189928:
                        var4.remove(var2);
                        var6 = -1370733927
                              * 1292312355
                              * 1089392673
                              / (10)
                           - (-2035132879);
                        break;
                     case -2083189927:
                        var0.remove(var1);
                        var6 = 1144938107;
                        var6 = lM.eM(var6, 1107292771);
                        break;
                     case -2083189926:
                        throw null;
                     case -2083189925:
                     default:
                        var4.put(var2, var5);
                        var6 = -1370733927;
                        var6 = lM.eJ(var6, -1873327298);
                  }
               }
            case -890685475:
            default:
               if (var3 == 0) {
                  var6 = 124576477;
                  var6 = lM.eH(var6, -368577256);
               } else {
                  var6 = -1642564743;
                  var6 = lM.eG(var6, 179851531);
               }
         }
      }
   }

   private static sy<BlockState> H(MinecraftClient var0, aU var1) {
      int var3 = Math.max(-1533879539, -329036337) - -97026702;

      label38:
      while (true) {
         sy var2;
         switch (var3) {
            case -232009635:
            default:
               if (o.b(var0.world)) {
                  var3 = 1212986985;
                  var3 = lM.am(var3, 1731566176);
               } else {
                  var3 = (1576895040) * (485117295) - (-1488278783) + -1981955679;
               }
               continue;
            case -232009634:
               return m;
            case -232009633:
               if (!n.a(var1)) {
                  var3 = 1576895040 * (485117295) - -1488278783 + (-1981955679);
               } else {
                  var3 = Math.max(
                        -704629655 * (-142312351) * 1249237283 - (1190703038),
                        -568504784
                     )
                     - (648610143);
               }
               continue;
            case -232009632:
               var2 = new sy<>(var1.d());
               if (n != null) {
                  var3 = -1570143027 / (10) ^ -1230526718;
               } else {
                  var3 = -314674128;
                  var3 = lM.ap(var3, 610174301);
               }
               break;
            case -232009631:
               throw null;
            case -232009630:
               if (n != null) {
                  var3 = -2020726417;
                  var3 = lM.ao(var3, 289546564);
               } else {
                  var3 = 1576895040;
                  var3 = lM.an(var3, 858230389);
               }
               continue;
         }

         while (true) {
            switch (var3) {
               case 1073971678:
                  dq.e(
                     10,
                     2,
                     2,
                     100,
                     Double.longBitsToDouble(Long.parseUnsignedLong("ea40u8dl5dlcg", 32) ^ -1941018164500966000L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fh10htb89u00d", 32) ^ -5125921100657655795L)
                  );
               case 1073971679:
                  o.c(var0.world);
                  n = var1;
                  m = var2;
                  p = null;
                  u = fO.a();
                  w = -2147483648;
                  v = (boolean)(0);
                  q.clear();
                  r.clear();
                  s.clear();
                  t.clear();
                  C.clear();
                  B.clear();
                  D.clear();
                  F.clear();
var3 = -704629655;
                  var3 = lM.aq(var3, -3355049);
                  continue label38;
               case 1073971680:
               default:
                  x.clear();
                  var3 = (-314674128) / 10 / (10) - (1291592866)
                     ^ -221227338;
            }
         }
      }
   }

   private static boolean I(BlockState var0) {
      int var1 = (-1437302663 + 704986189 - (1267568049) ^ 616045341) - -1330870833;

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case -70799816:
               var10000 = 1;
               var1 = Math.max(-137414453, -776210779)
                     * 75468637
                     * (2082248589)
                  ^ -1162506471;
               break label30;
            case -70799815:
            default:
               if (var0 != null) {
                  var1 = -1627521055;
                  var1 = lM.cJ(var1, -380843696);
               } else {
                  var1 = 2024932739;
                  var1 = lM.cI(var1, -706607825);
               }
               break;
            case -70799814:
               ab.a();
               var1 = 1532437451;
               var1 = lM.cH(var1, -572063014);
               break;
            case -70799813:
               var10000 = 0;
               var1 = Math.max(-137414453, -776210779) * 75468637 * 2082248589
                  ^ -1162506471;
               break label30;
            case -70799812:
               if (var0.isOf(Blocks.STRUCTURE_VOID)) {
                  var1 = 2024932739;
                  var1 = lM.cL(var1, 1716891676);
               } else {
                  var1 = -693939359;
                  var1 = lM.cK(var1, -1109611911);
               }
               break;
            case -70799811:
               if (!var0.isAir()) {
                  var1 = 321930989 * -246812521 / 16
                     ^ 91192929;
               } else {
                  var1 = 195353585 + (-2013791738) + (1747638337);
               }
         }
      }

      switch (var1) {
         case -1399460053:
            ey.l(255, 256, 2, -1);
            kx.r(
               1,
               3,
               0,
               64,
               Float.intBitsToFloat(1073741824)
            );
         case -1399460054:
         default:
            return (boolean)var10000;
      }
   }

public static void K(Long2ObjectMap<LongLinkedOpenHashSet> var0, long var1, Set<BlockPos> var3) {
      int var8 = 2104941128;
      var8 = lM.y(var8, -758703481);
      LongLinkedOpenHashSet var4;
      switch (var8) {
         case -1765924999:
         default:
            var4 = (LongLinkedOpenHashSet)var0.get(var1);
            if (var4 != null) {
               var8 = Math.max(
                     (-519455273) * (-1650702431) / 9 ^ 318667038,
                     2127659001
                  )
                  + (255412802);
            } else {
               var8 = -1089829971;
               var8 = lM.v(var8, 395690479);
            }
            break;
         case -1765924998:
            return;
      }

      label35:
      while (true) {
         switch (var8) {
            case -1911895493:
            default:
               LongListIterator var5 = var4.iterator();
               var8 = (
                     Math.max(-1205171478, -334171527) / 3
                        ^ -40862770
                  )
                  - (-1867780487);

               while (true) {
                  switch (var8) {
                     case 1948269731:
                        return;
                     case 1948269732:
                     default:
                        if (!var5.hasNext()) {
                           var8 = -1089829971;
                           var8 = lM.w(var8, -327782923);
                           continue label35;
                        }

                        var8 = 537010620;
                        var8 = lM.x(var8, -525625406);
                        break;
                     case 1948269733:
                        long var6 = (Long)var5.next();
                        var3.add(BlockPos.fromLong(var6));
                        var8 = (
                              Math.max(-1205171478, -334171527) / (3)
                                 ^ -40862770
                           )
                           - (-1867780487);
                  }
               }
            case -1911895492:
               return;
            case -1911895491:
               gt.p(
                  (boolean)((int)1920711244L ^ true),
                  (boolean)(1),
                  -4,
                  Double.longBitsToDouble(Long.parseUnsignedLong("qmbg5q195t83", 32) ^ 5583179508117337347L)
               );
               var8 = -2109073165;
               var8 = lM.u(var8, -896296702);
         }
      }
   }

   private static void L(long var0, BlockPos var2) {
      int var4 = Math.max((-1812868828) / (11), -871562867)
         - -38870889
         + 1749320715;
      LongLinkedOpenHashSet var3;
      switch (var4) {
         case 1623385346:
            throw null;
         case 1623385347:
         default:
            var3 = (LongLinkedOpenHashSet)F.get(var0);
            if (var3 == null) {
               var4 = 724767050;
               var4 = lM.aG(var4, 835508827);
            } else {
               var4 = 1910228382;
               var4 = lM.aF(var4, -269002649);
            }
      }

      while (true) {
         switch (var4) {
            case 1612417719:
            default:
               F.put(var0, var3 = new LongLinkedOpenHashSet(4));
               var4 = 1910228382;
               var4 = lM.aH(var4, 613536487);
               break;
            case 1612417720:
               var3.add(var2.asLong());
               return;
            case 1612417721:
               throw null;
         }
      }
   }

   private static void M(int var0, int var1, int var2) {
      int var5 = -1390746946;
      var5 = lM.eF(var5, -210377047);

      while (true) {
         switch (var5) {
            case -2124577457:
               pq.D(5);
               var5 = 394856944;
               var5 = lM.et(var5, -998443876);
               break;
            case -2124577456:
            default:
               Boolean var3 = eT.d(var0, var1, var2);
               if (var3 != null) {
                  var5 = 1651440213;
                  var5 = lM.ev(var5, -1157543772);
               } else {
                  var5 = 47997566 - (1016910870);
               }

               int var10000;
               label68:
               while (true) {
                  switch (var5) {
                     case -968913312:
                        TimerBridge.scale(Float.intBitsToFloat(1073741824));
                        ol.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("evb0kqtu2fik5", 32) ^ -3432845900229653883L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fgcmjs2jvkgj3", 32) ^ -5173840060050947485L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6ip57r5f0i2id", 32) ^ 2971715881161787981L),
                           15,
                           256,
                           -1
                        );
                     case -968913308:
                        if (var0 < (33554432)) {
                           var5 = Math.max(
                                 Math.max(Math.max(1096976637, 112142178), 1889583162)
                                    ^ -487819373,
                                 361536707
                              )
                              ^ -743239008;
                        } else {
                           var5 = Math.max(-1921364424 + (357123227), -1333753228)
                              - (-364839925);
                        }
                        break;
                     case -968913311:
                        if (var1 >= (-2048)) {
                           var5 = ((-308745622) * (-1113333795) - (1372425607))
                                    * (-1552669631)
                                 + 1868902597
                              ^ 764981218;
                        } else {
                           var5 = -1921364424;
                           var5 = lM.ez(var5, 1791475687);
                        }
                        break;
                     case -968913310:
                        if (var1 <= 2047) {
                           var5 = -2022758740;
                           var5 = lM.eB(var5, 1838744680);
                        } else {
                           var5 = -1921364424;
                           var5 = lM.eA(var5, 374463579);
                        }
                        break;
                     case -968913309:
                        if (var2 >= (-33554432)) {
                           var5 = -9371498;
                           var5 = lM.ey(var5, -1649042677);
                        } else {
                           var5 = Math.max(-1921364424 + (357123227), -1333753228)
                              - -364839925;
                        }
                        break;
                     case -968913307:
                        if (var2 < 33554432) {
                           var5 = Math.max(-2136209531 / 11, -746456503)
                              ^ 844313791;
                        } else {
                           var5 = Math.max(-1921364424 + (357123227), -1333753228)
                              - -364839925;
                        }
                        break;
                     case -968913306:
                     default:
                        var10000 = var3;
                        var5 = -1399135892 * 133333499 / (10)
                           ^ -1832856130;
                        break label68;
                     case -968913305:
                        var10000 = 1;
                        var5 = (-1399135892) * 133333499 / 10
                           ^ -1832856130;
                        break label68;
                     case -968913304:
                        if (var0 >= (-33554432)) {
                           var5 = -1748109583;
                           var5 = lM.ex(var5, 891389026);
                        } else {
                           var5 = -1921364424;
                           var5 = lM.ew(var5, -259201730);
                        }
                        break;
                     case -968913303:
                        var10000 = 0;
                        var5 = -1399135892;
                        var5 = lM.eC(var5, -867800412);
                        break label68;
                  }
               }

               switch (var5) {
                  case -1701154468:
                     throw null;
                  case -1701154467:
                  default:
                     int var4 = var10000;
                     if (var4 == 0) {
                        var5 = 371187596;
                        var5 = lM.eE(var5, 364996769);
                     } else {
                        var5 = -841048690;
                        var5 = lM.eD(var5, 647128546);
                     }
               }

               while (true) {
                  switch (var5) {
                     case 1455231324:
                     default:
                        throw new IllegalStateException("cell outside packed key range");
                     case 1455231325:
                        dz.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("182s9f3bvel0d", 32) ^ 1444399257614767117L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("t5pgj3nlsmnv", 32) ^ 5663048489850788607L),
                           -1
                        );
                        var5 = 560185900;
                        var5 = lM.eu(var5, 867868297);
                        break;
                     case 1455231326:
                        return;
                  }
               }
         }
      }
   }

   private sC() {
   }

   public static void N() {
      x.clear();
      B.clear();
      C.clear();
e = null;
      f.g.g();
      i = i + (Long.parseUnsignedLong("7556pqn2tuubf", 32) ^ 8256463529047980398L);
   }

   public static long O() {
      return J;
   }

   public static void P(BlockPos var0) {
      int var9 = 902369083;
      var9 = lM.bW(var9, -2011284058);

      while (true) {
         switch (var9) {
            case 1861287623:
               if (!R(var0)) {
                  var9 = 1065065112;
                  var9 = lM.bU(var9, 1328836918);
               } else {
                  var9 = (993098672) - (-1777127185) + (-908938230);
               }
               break;
            case 1861287624:
            default:
               J = J + (Long.parseUnsignedLong("6pu0t6o763q63", 32) ^ 7852058068327196866L);
               if (var0 != null) {
                  var9 = -1729887893;
                  var9 = lM.bT(var9, -1086272833);
               } else {
                  var9 = 1065065112;
                  var9 = lM.bS(var9, 939795365);
               }
               break;
            case 1861287625:
               return;
            case 1861287626:
               return;
            case 1861287627:
               int var1 = var0.getX();
               int var2 = var0.getY();
               int var3 = var0.getZ();
               BlockPos[] var10000 = new BlockPos[7];
               var10000[0] = var0;
               var10000[1] = new BlockPos(var1 + (1), var2, var3);
               var10000[2] = new BlockPos(var1 - 1, var2, var3);
               var10000[3] = new BlockPos(var1, var2 + 1, var3);
               var10000[4] = new BlockPos(var1, var2 - (1), var3);
               var10000[5] = new BlockPos(var1, var2, var3 + (1));
               var10000[6] = new BlockPos(var1, var2, var3 - (1));
               BlockPos[] var4 = var10000;
               BlockPos[] var5 = var4;
               int var6 = var5.length;
               int var7 = 0;
               var9 = Math.max(
                     (1099214872) - (-2051284785) + (-2095088442), -137456880
                  )
                  - (1870426198)
                  + -442033570;

               while (true) {
                  switch (var9) {
                     case -1257048554:
                        ey.D(
                           2,
                           5,
                           -1,
                           -4,
                           2,
                           -1,
                           31
                        );
                        bX.a();
                     case -1257048552:
                        BlockPos var8 = var5[var7];
                        u(var8);
                        h.a(var8);
                        var7++;
                        var9 = 1099214872;
                        var9 = lM.bV(var9, -2107506150);
                        break;
                     case -1257048553:
                     default:
                        if (var7 < var6) {
                           var9 = (
                                 (21028973 + 2004765893) / 16
                                    ^ -1185926386
                              )
                              - 164154309;
                        } else {
                           var9 = Math.max((422793430) * (-481792749), 191076123)
                                 - (2134632942)
                                 + -1675983048
                              ^ -430289611;
                        }
                        break;
                     case -1257048551:
                        return;
                  }
               }
         }
      }
   }

   public static void Q(int var0, int var1) {
      int var8 = -871036077;
      var8 = lM.t(var8, 1339463932);

      while (true) {
         switch (var8) {
            case 916461746:
            default:
               int var2 = -1;
               var8 = 396657350;
               var8 = lM.i(var8, -30742147);

               label59:
               while (true) {
                  int var3;
                  switch (var8) {
                     case 1540224751:
                        return;
                     case 1540224752:
                        gC.p(
                           16,
                           (boolean)(1),
                           -1,
                           10
                        );
                        return;
                     case 1540224753:
                     default:
                        if (var2 <= (1)) {
                           var8 = -20795642;
                           var8 = lM.k(var8, -399605860);
                        } else {
                           var8 = -1094290081;
                           var8 = lM.j(var8, -167708193);
                        }
                        continue;
                     case 1540224754:
                        var3 = -1;
                        var8 = 1264361646;
                        var8 = lM.l(var8, 1518534473);
                  }

                  label57:
                  while (true) {
                     switch (var8) {
                        case 479444099:
                           fI.z(
                              (boolean)(1),
                              (boolean)((int)-1739247444L ^ true),
                              (boolean)((int)765432251L ^ true),
                              0,
                              Long.parseUnsignedLong("8qqptieqmq2ee", 32) ^ 8256437787240363569L,
                              3,
                              Long.parseUnsignedLong("9q6kfa7l0krj4", 32) ^ -7126225878378713490L,
                              Long.parseUnsignedLong("daeaqu8qpje64", 32) ^ 3082332473630541619L,
                              11,
                              Long.parseUnsignedLong("7mni021o88evp", 32) ^ -8889613153827306490L
                           );
                        case 479444106:
                           int var4 = var0 + var2;
                           int var5 = var1 + var3;
                           long var6 = (long)var4 << (32) ^ var5 & (Long.parseUnsignedLong("374p0eofa7r29", 32) ^ 3716349812469928886L);
                           K(F, var6, B);
                           if (!S(var4, var5)) {
                              var8 = (-661867242 - (-524513587)) / 9
                                 - -494705619;
                              break;
                           } else {
                              var8 = 440944693;
                              var8 = lM.r(var8, 708053372);

                              while (true) {
                                 switch (var8) {
                                    case -494622634:
                                       fI.p(
                                          (boolean)((int)-1949915781L ^ true),
                                          (boolean)(1),
                                          (boolean)(1),
                                          Long.parseUnsignedLong("8sdrka0dj86d", 32) ^ -320243355140858049L,
                                          (boolean)(0),
                                          Long.parseUnsignedLong("8ftp4civ951hk", 32) ^ 8649404544229145035L,
                                          Long.parseUnsignedLong("5a1bb5ob10nfc", 32) ^ -6126420713790266858L
                                       );
                                       sL.a();
                                       var8 = -1627359111;
                                       var8 = lM.h(var8, -2022280273);
                                       break;
                                    case -494622633:
                                    default:
                                       h.b(var6);
                                       var8 = ((-661867242) - -524513587) / 9
                                          - -494705619;
                                       continue label57;
                                 }
                              }
                           }
                        case 479444100:
                           var8 = -661867242;
                           var8 = lM.q(var8, -446290248);
                           break;
                        case 479444101:
                           if (var3 != 0) {
                              var8 = -690798033;
                              var8 = lM.p(var8, -1535529300);
                           } else {
                              var8 = 877450149;
                              var8 = lM.o(var8, -253750501);
                           }
                           break;
                        case 479444102:
                           var3++;
                           var8 = 1264361646 / 11 * (852298967)
                              - 887825425;
                           break;
                        case 479444103:
                           var2++;
                           var8 = 396657350;
                           var8 = lM.s(var8, 423489597);
                           continue label59;
                        case 479444104:
                        default:
                           if (var3 <= (1)) {
                              var8 = (447020358) / 13 + (445057924);
                           } else {
                              var8 = (311910773)
                                 - (-556415858)
                                 - (-174437420)
                                 + -563319948;
                           }
                           break;
                        case 479444105:
                           if (var2 != 0) {
                              var8 = 1736937688;
                              var8 = lM.n(var8, 1068171416);
                           } else {
                              var8 = 877450149;
                              var8 = lM.m(var8, 1956039053);
                           }
                     }
                  }
               }
            case 916461747:
               lZ.a();
               cU.c();
               var8 = ((2048399341) - (-777782664) ^ 1406067515) + (-1278360410);
         }
      }
   }

   private static boolean R(BlockPos var0) {
      int var3 = (267506166 + 1868169977 ^ -2117183765)
         - (-1805426515)
         - (331838997);

      label102:
      while (true) {
         switch (var3) {
            case 1448782658:
            default:
               if (eT.a()) {
                  var3 = -981656353 / (2) ^ -253951824 ^ 1144595846;
               } else {
                  var3 = (734624806 + (1006135795) ^ -1831345661) + (1631889195);
               }
               break;
            case 1448782659:
               break label102;
            case 1448782660:
               int[] var4 = T(l);
               Boolean var5 = eT.i(var0.getX(), var0.getY(), var0.getZ(), var4);
               if (var5 != null) {
                  var3 = 262348609;
                  var3 = lM.ax(var3, -1139552613);

                  while (true) {
                     switch (var3) {
                        case 2072496176:
                        default:
                           return var5;
                        case 2072496177:
                           jE.e(2, 127, 4, 0, 7682);
                           VelocityBridge.shouldCancelPushOutOfBlocks();
                           var3 = 1670792605;
                           var3 = lM.at(var3, 793316578);
                     }
                  }
               }

               var3 = 734624806;
               var3 = lM.aw(var3, -865513822);
               break;
            case 1448782661:
               Iterator var1 = l.iterator();
               var3 = 75905786;
               var3 = lM.ay(var3, -2054597696);

               label100:
               while (true) {
                  switch (var3) {
                     case 2042962048:
                        return (boolean)(0);
                     case 2042962049:
                        rT var2 = (rT)var1.next();
                        if (var0.getX() >= var2.d() - (1)) {
                           var3 = Math.max(
                                    (293756144) / (8) / 16,
                                    -1105605626
                                 )
                                 * 714772697
                              ^ 1934912651;
                        } else {
                           var3 = ((-714660329) - 802532589 ^ -1376193916)
                              + 1787556015;
                        }

                        while (true) {
                           switch (var3) {
                              case 1928690776:
                                 if (var0.getZ() <= var2.i() + 1) {
                                    var3 = -28157484;
                                    var3 = lM.aE(var3, 47111355);
                                 } else {
                                    var3 = ((-714660329) - (802532589) ^ -1376193916)
                                       + 1787556015;
                                 }
                                 continue;
                              case 1928690777:
                                 gn.j(1);
                                 jA.j(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dr4r9tr2ammek", 32) ^ -2480522495528314412L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f811t9c2p7ehl", 32) ^ -3750305197267371467L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1b3cnfcp3nnik", 32) ^ 1553064001892245076L)
                                 );
                              case 1928690778:
                              default:
                                 if (var0.getX() <= var2.g() + 1) {
                                    var3 = -702843433;
                                    var3 = lM.aA(var3, -1763295593);
                                 } else {
                                    var3 = -714660329;
                                    var3 = lM.az(var3, 1297888082);
                                 }
                                 continue;
                              case 1928690779:
                                 if (var0.getZ() >= var2.f() - 1) {
                                    var3 = -369302817 / 4 + 2021016480;
                                 } else {
                                    var3 = -714660329;
                                    var3 = lM.aD(var3, -391387038);
                                 }
                                 continue;
                              case 1928690780:
                                 if (var0.getY() <= var2.h() + (1)) {
                                    var3 = (-607656754)
                                          / (10)
                                          / 11
                                          / (2)
                                          / (13)
                                       ^ -1928741290;
                                 } else {
                                    var3 = -714660329;
                                    var3 = lM.aC(var3, 1970506968);
                                 }
                                 continue;
                              case 1928690781:
                                 var3 = Math.max(75905786, -1234472702) - -1967056265;
                                 continue label100;
                              case 1928690782:
                                 return (boolean)((int)1057215408L ^ true);
                              case 1928690783:
                           }

                           if (var0.getY() >= var2.e() - 1) {
                              var3 = -588118079;
                              var3 = lM.aB(var3, -1507655843);
                           } else {
                              var3 = ((-714660329) - 802532589 ^ -1376193916)
                                 + (1787556015);
                           }
                        }
                     case 2042962050:
                        break label102;
                     case 2042962051:
                     default:
                        if (var1.hasNext()) {
                           var3 = (
                                    -1144630870 * 2048247055
                                       ^ -1541549535
                                 )
                                 / (2)
                              - (2121630699);
                        } else {
                           var3 = (Math.max(-1715584700, -466936482) ^ 101722677)
                              - (271143735)
                              + -663713406
                              + (-817712438);
                        }
                  }
               }
            case 1448782662:
               if (l.size() <= (4096)) {
                  var3 = -1964058765;
                  var3 = lM.av(var3, 1260882159);
               } else {
                  var3 = 734624806;
                  var3 = lM.au(var3, -389069598);
               }
         }
      }

      uJ.a();
      return (boolean)(0);
   }

   private static boolean S(int var0, int var1) {
      int var5 = 1386688675;
      var5 = lM.aa(var5, -990543601);

      while (true) {
         switch (var5) {
            case -962088560:
               int[] var6 = T(l);
               Boolean var7 = eT.j(var0, var1, var6);
               if (var7 != null) {
                  var5 = Math.max(
                        Math.max(
                           (2085452783 - (1773216367)) / 14,
                           -1581920678
                        ),
                        2072064844
                     )
                     ^ -521253104;
                  switch (var5) {
                     case -1687192485:
                        ev.f(
                           (boolean)((int)808162762L ^ true),
                           0,
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("f8grmod3v5lm1", 32) ^ -845701723917723967L),
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("8gg7m7mb3229p", 32) ^ -4016940123241248455L),
                           2
                        );
                     case -1687192484:
                     default:
                        return var7;
                  }
               }

               var5 = -1713509674;
               var5 = lM.W(var5, 1144269898);
               break;
            case -962088559:
               throw null;
            case -962088558:
               if (l.size() <= (4096)) {
                  var5 = ((-1647602295 + (1836558938)) * (406736399) ^ 1325636773)
                     - -507853992;
               } else {
                  var5 = -1713509674;
                  var5 = lM.V(var5, 245324663);
               }
               break;
            case -962088557:
            default:
               if (eT.a()) {
                  var5 = (Math.max(1374896775, -2113993893) ^ 1957239678)
                     + -1588766823;
               } else {
                  var5 = -1713509674;
                  var5 = lM.U(var5, 849650787);
               }
               break;
            case -962088556:
               rT var2 = new rT(
                  (var0 << (4)) - (1),
                  -2147483648,
                  (var1 << 4) - 1,
                  (var0 << 4) + 16,
                  Integer.MAX_VALUE,
                  (var1 << 4) + (16)
               );
               Iterator var3 = l.iterator();
               var5 = 535447478;
               var5 = lM.X(var5, -405246518);

               label53:
               while (true) {
                  switch (var5) {
                     case -1947036983:
                        rT var4 = (rT)var3.next();
                        if (var4.c(var2)) {
                           var5 = 1169800163 - (169480374);
                        } else {
                           var5 = Math.max(
                                 Math.max(Math.max(1641963909, 1921132234), 1330910384) ^ -1163517162,
                                 -844520941
                              )
                              - (-1844840729);
                        }
                        break;
                     case -1947036982:
                        return (boolean)((int)-1219882335L ^ true);
                     case -1947036981:
                     default:
                        if (var3.hasNext()) {
                           var5 = 1955950211 + 391980102;
                        } else {
                           var5 = 1868560203;
                           var5 = lM.Y(var5, -817088622);
                        }
                        continue;
                     case -1947036980:
                        throw null;
                  }

                  while (true) {
                     switch (var5) {
                        case 1000319787:
                           ny.g(
                              Double.longBitsToDouble(Long.parseUnsignedLong("92bsrmcv1ctv0", 32) ^ -3373306401734101024L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9g0gchigffbns", 32) ^ 6346148623053991676L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5996ln22b1uov", 32) ^ -7744830470693520609L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8s7l9ar3uo9g", 32) ^ -4297853193137725136L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("7pa6pa9gl3u7m", 32) ^ 4852867546335017206L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("cckptpjt44pk4", 32) ^ -8767596098978945404L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("973k5riqm0i9u", 32) ^ -6017224869138118338L)
                           );
                           var5 = -844381999;
                           var5 = lM.T(var5, 1756879531);
                           break;
                        case 1000319788:
                           var5 = 535447478;
                           var5 = lM.Z(var5, -1854263905);
                           continue label53;
                        case 1000319789:
                        default:
                           return (boolean)((int)-1035021859L ^ true);
                     }
                  }
               }
         }
      }
   }

   private static int[] T(List<rT> var0) {
      int var5 = -2046967465 / 8 + (522780455);
      switch (var5) {
         case 266909522:
         default:
            int[] var1 = new int[var0.size() * 6];
            int var2 = 0;
            var5 = -578184523;
            var5 = lM.ar(var5, -847502117);

            while (true) {
               switch (var5) {
                  case 1812927688:
                     rT var3 = (rT)var0.get(var2);
                     int var4 = var2 * (6);
                     var1[var4] = var3.var1[var4 + (1)] = var3.e();
                     var1[var4 + 2] = var3.f();
                     var1[var4 + (3)] = var3.g();
                     var1[var4 + (4)] = var3.h();
                     var1[var4 + (5)] = var3.i();
                     var2++;
                     var5 = ((-578184523) + (-103294464)) / 15 * (-807233347)
                           - 2116435376
                        ^ 1353018894;
                     break;
                  case 1812927689:
                     kz.h(
                        Double.longBitsToDouble(Long.parseUnsignedLong("1sia9ee90l0q9", 32) ^ 6777998199912825673L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("92obu70cg36kd", 32) ^ -5867770060084241779L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7368q4eug3cg7", 32) ^ 3573916520092381703L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5t2qf01sjkr51", 32) ^ 7024294907266886817L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("emjvbh7vdkgtg", 32) ^ 6106858597656445872L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("aue0c5n82bdps", 32) ^ -1197662634998646980L)
                     );
                     return new int[0];
                  case 1812927690:
                  default:
                     if (var2 < var0.size()) {
                        var5 = (-1891893035 + -536516404)
                              * -192457467
                           + (1607372707);
                     } else {
                        var5 = 1668672511;
                        var5 = lM.as(var5, -1941380975);
                     }
                     break;
                  case 1812927691:
                     return var1;
               }
            }
         case 266909523:
            tj.a();
            com.nnpg.aliceclient.access.b.G.m(2);
            return new int[0];
      }
   }

   public static et U(
      MinecraftClient var0, BlockPos var1, int var2, Predicate<BlockState> var3, Predicate<BlockState> var4, Predicate<BlockPos> var5, Predicate<BlockPos> var6
   ) {
      return V(var0, var1, var2, var3, var4, var5, var6, null);
   }

   public static et V(
      MinecraftClient var0,
      BlockPos var1,
      int var2,
      Predicate<BlockState> var3,
      Predicate<BlockState> var4,
      Predicate<BlockPos> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7
   ) {
      return W(var0, var1, var2, var3, var4, var5, var6, var7, null);
   }

   public static et W(
      MinecraftClient var0,
      BlockPos var1,
      int var2,
      Predicate<BlockState> var3,
      Predicate<BlockState> var4,
      Predicate<BlockPos> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      vp var8
   ) {
      return X(var0, var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public static et X(
      MinecraftClient var0,
      BlockPos var1,
      int var2,
      Predicate<BlockState> var3,
      Predicate<BlockState> var4,
      Predicate<BlockPos> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      vp var8,
      Predicate<BlockPos> var9
   ) {
      return Y(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, null);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static et Y(
      MinecraftClient var0,
      BlockPos var1,
      int var2,
      Predicate<BlockState> var3,
      Predicate<BlockState> var4,
      Predicate<BlockPos> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      vp var8,
      Predicate<BlockPos> var9,
      Predicate<BlockState> var10
   ) {
      int var37 = 1939658358;
      var37 = lM.br(var37, 996587253);

      label301:
      while (true) {
         ReflectiveOperationException var10000;
         label294:
         while (true) {
            switch (var37) {
               case 1785273186:
                  aU var11;
                  sy var12;
                  label291: {
                     label290: {
                        try {
                           var11 = d.a(var0);
                           x(var0, var11);
                           var12 = H(var0, var11);
                           if (!f.b(var0.world)) {
                              break label290;
                           }
                        } catch (ReflectiveOperationException | LinkageError | RuntimeException var59) {
                           var10000 = var59;
                           var37 = -1260412932;
                           var37 = lM.bq(var37, 714968365);
                           break label294;
                        }

                        var37 = (((-353904510) + 161458612 ^ 877814255) / 9 ^ -1356130362)
                           + (-1902967914);
                        break label291;
                     }

                     var37 = Math.max(
                           Math.max(1171409635, 2118490570) / (8)
                              ^ -477001967,
                           1502895015
                        )
                        - 1932595743;
                  }

                  while (true) {
                     switch (var37) {
                        case -429700729:
                           break label301;
                        case -429700728:
                           try {
                              f.c(var0.world);
                              e = var11;
                              i = i + (Long.parseUnsignedLong("9i6nb8n9s9pl4", 32) ^ -7414355151373932891L);
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var52) {
                              var10000 = var52;
                              var37 = -1260412932;
                              var37 = lM.bq(var37, 714968365);
                              break label294;
                           }

                           var37 = (
                                    -22194429
                                       - (-413282621)
                                       + -1562491692
                                 )
                                 * (935679485)
                              + -1784416057;
                           break;
                        case -429700727:
                        default:
                           label281: {
                              try {
                                 if (e == null) {
                                    break label281;
                                 }
                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var58) {
                                 var10000 = var58;
                                 var37 = -1260412932;
                                 var37 = lM.bq(var37, 714968365);
                                 break label294;
                              }

                              var37 = 770285274 / (2) ^ -258504985;
                              break;
                           }

                           var37 = 1171409635;
                           var37 = lM.bc(var37, 1879422328);
                           break;
                        case -429700726:
                           label271: {
                              try {
                                 if (e.a(var11)) {
                                    break label271;
                                 }
                              } catch (ReflectiveOperationException | LinkageError | RuntimeException var57) {
                                 var10000 = var57;
                                 var37 = -1260412932;
                                 var37 = lM.bq(var37, 714968365);
                                 break label294;
                              }

                              var37 = 1171409635;
                              var37 = lM.bd(var37, -2125556503);
                              break;
                           }

                           var37 = (
                                    -22194429
                                       - (-413282621)
                                       + (-1562491692)
                                 )
                                 * (935679485)
                              + -1784416057;
                           break;
                        case -429700725:
                           HashMap var14;
                           HashMap var15;
                           Predicate var16;
                           Iterator var17;
                           try {
                              h.f(g);
                              HashMap var13 = new HashMap();
                              var14 = new HashMap();
                              var15 = new HashMap();
                              var16 = var2x -> var13.computeIfAbsent(ac(var2x), var2xx -> var0.world.isPosLoaded(var2x));
                              var17 = g.d(8192, var16).iterator();
                           } catch (ReflectiveOperationException | LinkageError | RuntimeException var51) {
                              var10000 = var51;
                              var37 = -1260412932;
                              var37 = lM.bq(var37, 714968365);
                              break label294;
                           }

                           var37 = -376238666;
                           var37 = lM.be(var37, 1147458895);

                           while (true) {
                              switch (var37) {
                                 case -1017050410:
                                 default:
                                    label260: {
                                       try {
                                          if (!var17.hasNext()) {
                                             break label260;
                                          }
                                       } catch (ReflectiveOperationException | LinkageError | RuntimeException var56) {
                                          var10000 = var56;
                                          var37 = -1260412932;
                                          var37 = lM.bq(var37, 714968365);
                                          break label294;
                                       }

                                       var37 = Math.max(
                                             ((-1078697153) - 1619520474) / 7
                                                ^ -1545803811,
                                             -435281843
                                          )
                                          ^ 628042394;
                                       break;
                                    }

                                    var37 = Math.max(
                                          Math.max(564308895, -701402051) / 11 * -1942045249,
                                          1668979975
                                       )
                                       ^ -1307558175;
                                    break;
                                 case -1017050409:
                                    try {
                                       long var62 = (Long)var17.next();
                                       K(F, var62, B);
                                    } catch (ReflectiveOperationException | LinkageError | RuntimeException var50) {
                                       var10000 = var50;
                                       var37 = -1260412932;
                                       var37 = lM.bq(var37, 714968365);
                                       break label294;
                                    }

                                    var37 = -376238666 * (1127032811) + (-414270780);
                                    break;
                                 case -1017050408:
                                    break label301;
                                 case -1017050407:
                                    Predicate var19;
                                    Predicate var21;
                                    Predicate var22;
                                    Predicate var23;
                                    Predicate var24;
                                    label249: {
                                       label248: {
                                          try {
                                             var61 = var4x -> var14.computeIfAbsent(
                                                var4x.a(),
                                                var4xx -> {
                                                   int var5x = var6 != null && var6.test(var4xx)
                                                      ? 1
                                                      : 0;
                                                   return g.i(var4xx, var16.test(var4xx), (boolean)var5x, () -> nY.i((BlockState)var4x.b(), var0.world, var4xx));
                                                }
                                             );
                                             HashMap var18 = new HashMap();
                                             var19 = var2x -> var18.computeIfAbsent(
                                                var2x,
                                                var1xx -> Boolean.valueOf(
                                                   (boolean)(!i(var1xx) && !oj.h(var1xx) && (var3 == null || !var3.test(var1xx))
                                                      ? 0
                                                      : 1)
                                                )
                                             );
                                             HashMap var20 = new HashMap();
                                             var21 = var2x -> (boolean)(var8 != null && var20.computeIfAbsent(var2x, var1xx -> d(() -> var8.fluid(var1xx)))
                                                ? 1
                                                : (int)-864072649L ^ true);
                                             var22 = var6x -> {
                                                if (var19.test((BlockState)var6x.b())) {
                                                   return (boolean)(FluidWork.refillsWhenCleared((BlockState)var6x.b()) && var61.apply(var6x) == tU.d
                                                      ? (int)903394728L ^ true
                                                      : (int)-1792341878L ^ true);
                                                } else if (!var21.test((BlockState)var6x.b())) {
                                                   boolean var8x = var15.computeIfAbsent(
                                                      (BlockState)var6x.b(),
                                                      var1xx -> Boolean.valueOf(
                                                         (boolean)(var4 != null && !var4.test(var1xx)
                                                            ? 0
                                                            : 1)
                                                      )
                                                   );
                                                   return ad((tU)var61.apply(var6x), var8x);
                                                } else {
                                                   tU var7x = (tU)var61.apply(var6x);
                                                   return (boolean)(var7x != tU.a
                                                         && var7x != tU.b
                                                         && (var7x == tU.f || !d(() -> var8.ready(var6x.a(), (BlockState)var6x.b())))
                                                      ? 0
                                                      : 1);
                                                }
                                             };
                                             var23 = var3x -> (boolean)(var5 != null && !var5.test(var3x)
                                                   || var14.get(var3x) == tU.b
                                                   || var16.test(var3x) && !af((tU)var14.get(var3x))
                                                ? 0
                                                : (int)-1707446215L ^ true);
                                             var24 = var4x -> {
                                                if (var21.test((BlockState)var4x.b()) && !var19.test((BlockState)var4x.b()) && var16.test(var4x.a())) {
                                                   tU var5x = (tU)var14.get(var4x.a());
                                                   return (boolean)(var5x != tU.c && var5x != tU.e && var5x != tU.d
                                                      ? (int)896344195L ^ true
                                                      : (int)-1821066832L ^ true);
                                                } else {
                                                   return (boolean)((int)-1929400788L ^ true);
                                                }
                                             };
                                             if (var8 != null) {
                                                break label248;
                                             }
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var55) {
                                             var10000 = var55;
                                             var37 = -1260412932;
                                             var37 = lM.bq(var37, 714968365);
                                             break label294;
                                          }

                                          var37 = 1991698642;
                                          var37 = lM.bg(var37, 124198662);
                                          break label249;
                                       }

                                       var37 = 1481599381;
                                       var37 = lM.bf(var37, -2130679518);
                                    }

                                    Predicate var117;
                                    switch (var37) {
                                       case -1027194102:
                                          try {
                                             var117 = var2x -> (boolean)(var24.test(var2x)
                                                   && d(() -> var8.waitsForContainment(var2x.a(), (BlockState)var2x.b()))
                                                ? (int)1052304151L ^ true
                                                : (int)1669387803L ^ true);
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var48) {
                                             var10000 = var48;
                                             var37 = -1260412932;
                                             var37 = lM.bq(var37, 714968365);
                                             break label294;
                                          }

                                          var37 = (
                                                Math.max(-1132322907 * (-1302981897), -1640732432)
                                                      * -1358128163
                                                   ^ 1630124206
                                             )
                                             - (1684111318);
                                          break;
                                       case -1027194101:
                                          throw null;
                                       case -1027194100:
                                       default:
                                          try {
                                             var117 = null;
                                          } catch (ReflectiveOperationException | LinkageError | RuntimeException var49) {
                                             var10000 = var49;
                                             var37 = -1260412932;
                                             var37 = lM.bq(var37, 714968365);
                                             break label294;
                                          }

                                          var37 = -1132322907;
                                          var37 = lM.bh(var37, 801529790);
                                    }

                                    while (true) {
                                       switch (var37) {
                                          case 1758617554:
                                             kQ.a();
                                             com.nnpg.aliceclient.access.b.x.g(
                                                2,
                                                (boolean)(1),
                                                2,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("384rlvgbruj2p", 32) ^ -849080279145427879L)
                                             );
                                             var37 = 63036969;
                                             var37 = lM.aX(var37, 90407807);
                                             break;
                                          case 1758617555:
                                          default:
                                             Predicate var25;
                                             label236: {
                                                label235: {
                                                   try {
                                                      var25 = var117;
                                                      if (var8 != null) {
                                                         break label235;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var54) {
                                                      var10000 = var54;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = -1349200754;
                                                   var37 = lM.bj(var37, 1555793884);
                                                   break label236;
                                                }

                                                var37 = 1281153178;
                                                var37 = lM.bi(var37, -1021150973);
                                             }

                                             Predicate var118;
                                             switch (var37) {
                                                case -2002793264:
                                                default:
                                                   try {
                                                      var118 = null;
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var47) {
                                                      var10000 = var47;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = 1396450858
                                                      + -1059899172
                                                      - (-957122131)
                                                      - -1654509152;
                                                   break;
                                                case -2002793263:
                                                   break label301;
                                                case -2002793262:
                                                   try {
                                                      var118 = var2x -> (boolean)(var24.test(var2x)
                                                            && d(() -> var8.waitsForWater(var2x.a(), (BlockState)var2x.b()))
                                                         ? 1
                                                         : (int)150649980L ^ true);
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var46) {
                                                      var10000 = var46;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = -1787984987;
                                                   var37 = lM.bk(var37, 910379133);
                                             }

                                             switch (var37) {
                                                case -1346784328:
                                                   throw null;
                                                case -1346784327:
                                             }

                                             Predicate var26;
                                             Predicate var28;
                                             Predicate var29;
                                             label228: {
                                                label227: {
                                                   try {
                                                      var26 = var118;
                                                      HashMap var27 = new HashMap();
                                                      var28 = var5x -> (boolean)(var7 != null
                                                            && (
                                                               ag((tU)var14.get(var5x.a()), var16.test(var5x.a()))
                                                                  || var14.get(var5x.a()) == tU.e && var25 != null && var25.test(var5x)
                                                            )
                                                            && var27.computeIfAbsent(var5x.a(), var7::test)
                                                         ? (int)949550255L ^ true
                                                         : (int)345478494L ^ true);
                                                      var29 = var3x -> {
                                                         if (!var21.test((BlockState)var3x.b())) {
                                                            return (boolean)((int)-316779675L ^ true);
                                                         } else {
                                                            return (boolean)(!var16.test(var3x.a())
                                                               ? 1
                                                               : ae((tU)var14.get(var3x.a())));
                                                         }
                                                      };
                                                      if (var9 != null) {
                                                         break label227;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var53) {
                                                      var10000 = var53;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = (1038434689)
                                                      - (266960317)
                                                      - (781273664)
                                                      - (-2074224046)
                                                      - -656222245;
                                                   break label228;
                                                }

                                                var37 = Math.max(
                                                      (-1803597667 - (-978445230)) / (12)
                                                         - (-1152812676),
                                                      -2096003191
                                                   )
                                                   + (1636597028);
                                             }

                                             Predicate var119;
                                             switch (var37) {
                                                case -1574320297:
                                                default:
                                                   try {
                                                      var119 = null;
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var45) {
                                                      var10000 = var45;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = Math.max(
                                                            (-1803546505) - -1168311347, -1421076636
                                                         )
                                                         * (1304770913)
                                                      + (-302678427);
                                                   break;
                                                case -1574320296:
                                                   throw null;
                                                case -1574320295:
                                                   try {
                                                      var119 = var1x -> var9.test(var1x.a());
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var44) {
                                                      var10000 = var44;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = Math.max(
                                                            -1803546505 - -1168311347, -1421076636
                                                         )
                                                         * 1304770913
                                                      + -302678427;
                                             }

                                             switch (var37) {
                                                case 1840000206:
                                                   gt.g(
                                                      (boolean)((int)1171437185L ^ true),
                                                      (boolean)(0),
                                                      1,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("71dbqiccdu5g5", 32) ^ 8121532275228612101L)
                                                   );
                                                case 1840000207:
                                             }

                                             Predicate var30;
                                             label178: {
                                                label177: {
                                                   try {
                                                      var30 = var119;
                                                      if (var10 != null) {
                                                         break label177;
                                                      }
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var43) {
                                                      var10000 = var43;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = -1308573841;
                                                   var37 = lM.bm(var37, -841497370);
                                                   break label178;
                                                }

                                                var37 = -1467657987;
                                                var37 = lM.bl(var37, -1457009812);
                                             }

                                             Predicate var120;
                                             switch (var37) {
                                                case 1519599362:
                                                   hU.e(Double.longBitsToDouble(Long.parseUnsignedLong("537mash9pj5bi", 32) ^ -1265851363240602254L));
                                                   dz.q(
                                                      0,
                                                      -1,
                                                      -8,
                                                      100
                                                   );
                                                case 1519599363:
                                                default:
                                                   try {
                                                      var120 = null;
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var42) {
                                                      var10000 = var42;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = 919737635;
                                                   var37 = lM.bn(var37, -850521481);
                                                   break;
                                                case 1519599364:
                                                   try {
                                                      var120 = var7x -> {
                                                         if (var19.test((BlockState)var7x.b())) {
                                                            return (boolean)((int)1150092354L ^ true);
                                                         } else {
                                                            tU var8x = (tU)var14.get(var7x.a());
                                                            if (var8x == null || var8x == tU.f || !var16.test(var7x.a())) {
                                                               return (boolean)(0);
                                                            } else if (var21.test((BlockState)var7x.b())) {
                                                               return (boolean)((var8x == tU.c || var8x == tU.e || var8x == tU.d)
                                                                     && d(() -> var8.waitsForItems(var7x.a(), (BlockState)var7x.b()))
                                                                  ? (int)-1930810742L ^ true
                                                                  : 0);
                                                            } else {
                                                               return (boolean)((var8x == tU.c || var8x == tU.d)
                                                                     && !var15.getOrDefault(
                                                                        var7x.b(), Boolean.valueOf((boolean)(1))
                                                                     )
                                                                     && var10.test((BlockState)var7x.b())
                                                                  ? 1
                                                                  : (int)63385530L ^ true);
                                                            }
                                                         }
                                                      };
                                                   } catch (ReflectiveOperationException | LinkageError | RuntimeException var41) {
                                                      var10000 = var41;
                                                      var37 = -1260412932;
                                                      var37 = lM.bq(var37, 714968365);
                                                      break label294;
                                                   }

                                                   var37 = 919737635;
                                                   var37 = lM.bo(var37, 1313935448);
                                             }

                                             switch (var37) {
                                                case -1695080972:
                                                   Friends.get();
                                                   gT.l(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("41rg6t8h4u3q6", 32) ^ 9155262695158517574L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("4a983sdumtl7n", 32) ^ 4982392838352196855L),
                                                      1,
                                                      8,
                                                      0,
                                                      100
                                                   );
                                                case -1695080971:
                                             }

                                             try {
                                                Predicate var31 = var120;
                                                HashMap var32 = new HashMap();
                                                Predicate var33 = var2x -> (boolean)(!var21.test((BlockState)var2x.b())
                                                      && var32.computeIfAbsent((BlockState)var2x.b(), tH::a)
                                                   ? 1
                                                   : 0);
                                                fn var34 = var12.g(
                                                   var1,
                                                   var2,
                                                   8192,
                                                   sC::I,
                                                   var22,
                                                   var16,
                                                   var23,
                                                   var28,
                                                   var29,
                                                   var30,
                                                   var31,
                                                   var33,
                                                   var25,
                                                   var26
                                                );
                                                K = aa(var34.d(), var34.b(), g.c());
                                                Predicate var35 = var3x -> {
                                                   tU var4x = (tU)var61.apply(var3x);
                                                   if (var4x == tU.a || var4x == tU.b) {
                                                      return (boolean)((int)230776752L ^ true);
                                                   } else if (var4x == tU.f) {
                                                      return (boolean)((int)1545506233L ^ true);
                                                   } else {
                                                      return (boolean)(!d(() -> var8.ready(var3x.a(), (BlockState)var3x.b()))
                                                            && !d(() -> var8.waitsForItems(var3x.a(), (BlockState)var3x.b()))
                                                            && (var25 == null || !var25.test(var3x))
                                                         ? 0
                                                         : 1);
                                                   }
                                                };
                                                sI var36 = var12.t(
                                                   var4x -> (boolean)(var19.test((BlockState)var4x.b())
                                                         || (
                                                            var21.test((BlockState)var4x.b())
                                                               ? !var35.test(var4x)
                                                               : !ad((tU)var61.apply(var4x), (boolean)((int)-90623954L ^ true))
                                                         )
                                                      ? 0
                                                      : 1),
                                                   var28,
                                                   var2x -> (boolean)(var61.apply(var2x) == tU.a && var16.test(var2x.a())
                                                      ? 1
                                                      : 0),
                                                   var1x -> {
                                                      tU var2x = (tU)var61.apply(var1x);
                                                      return (boolean)(var2x != tU.c && var2x != tU.d
                                                         ? 0
                                                         : (int)-1013383094L ^ true);
                                                   }
                                                );
                                                var121 = new et(
                                                   var34.a(),
                                                   var34.b(),
                                                   var34.c(),
                                                   var34.d(),
                                                   var34.e(),
                                                   var34.f(),
                                                   (boolean)((int)282208775L ^ true),
                                                   i,
                                                   var34.g(),
                                                   var34.h(),
                                                   var34.i(),
                                                   var34.j(),
                                                   var36.a(),
                                                   var36.c(),
                                                   var36.b(),
                                                   var34.k(),
                                                   var34.l(),
                                                   var34.m(),
                                                   var34.n()
                                                );
                                             } catch (ReflectiveOperationException | LinkageError | RuntimeException var40) {
                                                var10000 = var40;
                                                var37 = -1260412932;
                                                var37 = lM.bq(var37, 714968365);
                                                break label294;
                                             }

                                             var37 = 140046597;
                                             var37 = lM.bp(var37, -415751996);

                                             while (true) {
                                                switch (var37) {
                                                   case 1526348315:
                                                   default:
                                                      return var121;
                                                   case 1526348316:
                                                      ap.c(
                                                         0.0,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("d4hjatjub4mdg", 32) ^ -7917492053809669712L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("1rkqdbpsfpufm", 32) ^ 2149146515337968118L),
                                                         7.0,
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("a6ttb5r2vq2fo", 32) ^ -6667672505920189960L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("1f5u24rp8sfk", 32) ^ -4657638933451738636L)
                                                      );
                                                      var37 = 246535531;
                                                      var37 = lM.aY(var37, -1463888695);
                                                }
                                             }
                                       }
                                    }
                              }
                           }
                     }
                  }
               case 1785273187:
                  try {
                     d = new qu();
                  } catch (ReflectiveOperationException | LinkageError | RuntimeException var39) {
                     var10000 = var39;
                     var37 = -1260412932;
                     var37 = lM.bq(var37, 714968365);
                     break label294;
                  }

                  var37 = 89379252 * -30585001 - (-1217547062);
                  break;
               case 1785273188:
                  if (var1 == null) {
                     var37 = (-712353630) + 1983716998 + (513909823);
                  } else {
                     var37 = Math.max(2000994243 + 798775767, -972211892)
                        ^ -1402723803;
                  }
                  break;
               case 1785273189:
                  if (var0.world != null) {
                     var37 = 1909221764;
                     var37 = lM.bb(var37, -112461415);
                  } else {
                     var37 = -712353630;
                     var37 = lM.ba(var37, 973631036);
                  }
                  break;
               case 1785273190:
               default:
                  if (var0 != null) {
                     var37 = (2105270976 * -1544172549 ^ 1517813828)
                              * 256471595
                           + (1061010853)
                        ^ 1461065524;
                  } else {
                     var37 = -712353630;
                     var37 = lM.aZ(var37, -770910756);
                  }
                  break;
               case 1785273191:
                  return ab();
               case 1785273192:
                  break label301;
               case 1785273193:
                  label156: {
                     try {
                        if (d != null) {
                           break label156;
                        }
                     } catch (ReflectiveOperationException | LinkageError | RuntimeException var38) {
                        var10000 = var38;
                        var37 = -1260412932;
                        var37 = lM.bq(var37, 714968365);
                        break label294;
                     }

                     var37 = -115919864
                           * -486779369
                           / (15)
                        - -1655038466;
                     continue;
                  }

                  var37 = (89379252) * -30585001 - (-1217547062);
            }
         }

         while (true) {
            switch (var37) {
               case -821903253:
                  uL.a();
                  var37 = (265692719) - -2107654803 - 1559103723 ^ 997084601;
                  break;
               case -821903252:
               default:
                  ReflectiveOperationException var60 = var10000;
                  c(var60);
                  return ab();
            }
         }
      }

      ob.c(
         0,
         2,
         -1,
         4,
         -1,
         0,
         6
      );
      kl.g(Double.longBitsToDouble(Long.parseUnsignedLong("1dtcm7977dpe7", 32) ^ 1654393615297209799L), 1);
      return null;
   }

   public static boolean Z() {
      return K;
   }

   public static boolean aa(boolean var0, int var1, int var2) {
      int var4 = Math.max(
            Math.max(1029749297, 1948128680) - 1787427746, 299332494
         )
         ^ -1972183840;

      while (true) {
         switch (var4) {
            case -1683640467:
               eH.x(Long.parseUnsignedLong("23no5a0i671ri", 32) ^ 2440675364824123256L, Long.parseUnsignedLong("e4pd830dnl2ri", 32) ^ 2133114026996364431L);
               oV.d(
                  32,
                  1,
                  1,
                  10,
                  16,
                  255
               );
               var4 = (-246266841) * (-1529347497) ^ 1798780024;
               break;
            case -1683640466:
            default:
               Boolean var3 = eT.e(var0, var1, var2);
               if (var3 != null) {
                  var4 = -160803359;
                  var4 = lM.aM(var4, -1605564665);
               } else {
                  var4 = -884155361 ^ -29409018 ^ 304402800;
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case 660032615:
                        var10000 = 1;
                        var4 = 1139955934;
                        var4 = lM.aQ(var4, -1862414934);
                        break;
                     case 660032616:
                     default:
                        return var3;
                     case 660032617:
                        if (var0) {
                           var4 = -1878957612;
                           var4 = lM.aO(var4, -80428254);
                        } else {
                           var4 = 1959611604;
                           var4 = lM.aN(var4, 1532664396);
                        }
                        continue;
                     case 660032618:
                        throw null;
                     case 660032619:
                        if (var2 > var1) {
                           var4 = -2144216603;
                           var4 = lM.aP(var4, -637949751);
                        } else {
                           var4 = (
                                    Math.max((1959611604) + 845862467, -584984606)
                                       ^ 1869171453
                                 )
                                 / 2
                              - (-1311964636);
                        }
                        continue;
                     case 660032620:
                        var10000 = 0;
                        var4 = Math.max(1139955934 / (10), -2043463314)
                           ^ 2090935774;
                  }

                  while (true) {
                     switch (var4) {
                        case 2053786262:
                           ey.C(1);
                           uL.m(
                              0,
                              2,
                              100,
                              255,
                              8,
                              Float.intBitsToFloat(-1090519040),
                              Float.intBitsToFloat(0)
                           );
                           var4 = (1380314593 / (16) - -1933600135)
                                 / 4
                              + (2144015468)
                              - -1942286547;
                           break;
                        case 2053786263:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }
         }
      }
   }

   private static et ab() {
      K = (boolean)(0);
      return new et(
         List.of(),
         -2147483648,
         0,
         (boolean)((int)1741846817L ^ true),
         (boolean)((int)497162527L ^ true),
         null,
         (boolean)((int)1090452035L ^ true),
         i,
         null,
         0,
         null,
         List.of(),
         Map.of(),
         (boolean)((int)1642709455L ^ true),
         Integer.MAX_VALUE,
         (boolean)((int)1251131204L ^ true)
      );
   }

   public static long ac(BlockPos var0) {
      int var2 = Math.max((16865052 + (1739321663)) * 499996613, 328872417)
         + (143341830)
         + (-948377200);

      while (true) {
         switch (var2) {
            case -476162954:
               pq.q(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fc037b3cmi0rf", 32) ^ 5327871990481617775L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("56voptqp6vjl3", 32) ^ 1404870121749466787L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("i8okl38t2dvm", 32) ^ 3950524013441267702L)
               );
               jV.A(
                  1,
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)1053560043L ^ true),
                  (boolean)((int)1095626550L ^ true),
                  (boolean)((int)3625183L ^ true),
                  (boolean)((int)1575071436L ^ true),
                  10,
                  Double.longBitsToDouble(Long.parseUnsignedLong("d2ea6iss97tm8", 32) ^ -3370585230806878520L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6gmm28fclfl8p", 32) ^ 2917983205247669529L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("mlhtsk4es4ga", 32) ^ 5428594454748336650L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bqvr277aaj5en", 32) ^ -9038897926588754473L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1deln0cdsgef5", 32) ^ 2975391727810525669L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b75bsqfo5oegm", 32) ^ 893257350815431190L),
                  100,
                  -1,
                  -2,
                  6,
                  31,
                  0,
                  Float.intBitsToFloat(1073741824)
               );
               var2 = (483372857 + 721194414) / 10
                  - -1976951700
                  + 2031731255;
               break;
            case -476162953:
            default:
               Long var1 = eT.c(var0.getX(), var0.getZ());
               if (var1 != null) {
                  var2 = (-1490223764 + (-2121589176) + (-1946809975)) / (6)
                     + (854163522)
                     - (-385040762);
               } else {
                  var2 = 1126943649;
                  var2 = lM.g(var2, -1236590331);
               }

               while (true) {
                  switch (var2) {
                     case 1028595013:
                        return (long)(var0.getX() >> 4) << (32)
                           ^ var0.getZ() >> (4) & (Long.parseUnsignedLong("7rk0vls8liird", 32) ^ 9065780890380448914L);
                     case 1028595014:
                        mu.d(
                           Long.parseUnsignedLong("9kc9d0n4jtvvs", 32) ^ -7336032815135391746L,
                           Long.parseUnsignedLong("9qq582pucnoqr", 32) ^ -7104243597640473765L,
                           Long.parseUnsignedLong("fvq23fb0dql8p", 32) ^ -6681204940253929L
                        );
                        var2 = ((-931083975) - 31280012 ^ -913759594)
                              - -1863272278
                           ^ 1504930449;
                        break;
                     case 1028595015:
                     default:
                        return var1;
                  }
               }
         }
      }
   }

   public static boolean ad(tU var0, boolean var1) {
      int var3 = -510575645;
      var3 = lM.S(var3, -1979732185);

      while (true) {
         int var10000;
         switch (var3) {
            case 498066766:
               if (var0 != tU.f) {
                  var3 = 324350068;
                  var3 = lM.Q(var3, 1805580381);
               } else {
                  var3 = 1353855638;
                  var3 = lM.P(var3, 967806980);
               }
               continue;
            case 498066767:
               if (var0 != tU.e) {
                  var3 = -1596504654;
                  var3 = lM.O(var3, -744458227);
               } else {
                  var3 = Math.max(1382717840, 1947854985) / (5)
                     ^ 1731001398
                     ^ 1841002710;
               }
               continue;
            case 498066768:
               if (var0 != tU.b) {
                  var3 = 772790865;
                  var3 = lM.M(var3, -155975591);
               } else {
                  var3 = 1382717840;
                  var3 = lM.L(var3, -79288717);
               }
               continue;
            case 498066769:
            default:
               if (var0 != null) {
                  var3 = -1703194260;
                  var3 = lM.J(var3, 1116319792);
               } else {
                  var3 = -818073604;
                  var3 = lM.I(var3, -260888477);
               }
               continue;
            case 498066770:
               if (var0 != tU.a) {
                  var3 = 1020542440 / (7) - (-352274990);
               } else {
                  var3 = 1382717840;
                  var3 = lM.N(var3, 116204808);
               }
               continue;
            case 498066771:
               throw null;
            case 498066772:
               if (var1) {
                  var3 = Math.max(1382717840, 1947854985) / (5)
                     ^ 1731001398
                     ^ 1841002710;
               } else {
                  var3 = 1353855638;
                  var3 = lM.R(var3, -1125005057);
               }
               continue;
            case 498066773:
               var10000 = 1;
               var3 = (151643838) / (12) / (14) - -911927309;
               break;
            case 498066774:
               int var2 = eT.f(var0.ordinal(), var1, (boolean)((int)459357053L ^ true));
               if (var2 >= 0) {
                  var3 = Math.max((-1731378724) / (16), 1772198982)
                        * 1147712455
                        * (-1405978655)
                     + -457266826;

                  while (true) {
                     switch (var3) {
                        case 1525430430:
                           var10000 = 1;
                           var3 = -2133326490;
                           var3 = lM.K(var3, -1104572369);
                           break;
                        case 1525430431:
                           var10000 = 0;
                           var3 = ((-2133326490) - 1986180927 ^ 1990650217)
                              + (-868642655);
                           break;
                        case 1525430432:
                        default:
                           if ((var2 & 1) != 0) {
                              var3 = Math.max(215941855 ^ -428885846, 1909383715)
                                    * 2024242147
                                    * (-555924175)
                                 - -794317797;
                           } else {
                              var3 = -3216250
                                 + (632404857)
                                 + 1468609098
                                 - (572367274);
                           }
                           continue;
                        case 1525430433:
                           com.nnpg.aliceclient.access.b.p.a();
                           jA.i(Float.intBitsToFloat(1092616192), Float.intBitsToFloat(-1069547520));
                           return (boolean)(0);
                     }

                     switch (var3) {
                        case 1225603055:
                        default:
                           return (boolean)var10000;
                        case 1225603056:
                           throw null;
                     }
                  }
               }

               var3 = (-818073604) - 741115923 ^ -1094761799;
               continue;
            case 498066775:
               var10000 = 0;
               var3 = (151643838) / (12) / 14 - -911927309;
         }

         switch (var3) {
            case 912829950:
            default:
               return (boolean)var10000;
            case 912829951:
               rp.r(
                  (boolean)((int)1806907120L ^ true),
                  (boolean)((int)-518176534L ^ true),
                  (boolean)((int)-290796555L ^ true),
                  (boolean)(0)
               );
               return (boolean)(1);
         }
      }
   }

   public static boolean ae(tU var0) {
      int var2 = (-2061614029) + (-470328233) - (1703403293) + 84557180;

      while (true) {
         int var10000;
         switch (var2) {
            case 144178917:
               int var1 = eT.f(var0.ordinal(), (boolean)(0), (boolean)(0));
               if (var1 >= 0) {
                  var2 = -1075488911;
                  var2 = lM.bB(var2, 256007096);

                  while (true) {
                     switch (var2) {
                        case -1909664882:
                           var10000 = 0;
                           var2 = -1568355468;
                           var2 = lM.bD(var2, 645369409);
                           break;
                        case -1909664881:
                        default:
                           if ((var1 & (2)) != 0) {
                              var2 = -346702801;
                              var2 = lM.bC(var2, 21681509);
                           } else {
                              var2 = (
                                    (-339389281) / 8 * -1709972655 + -427552618
                                       ^ -1016512565
                                 )
                                 - (2086250259);
                           }
                           continue;
                        case -1909664880:
                           var10000 = 1;
                           var2 = ((-1568355468) + 643989449) * -1799052761
                                 - -1955361167
                              ^ -1933353821
                              ^ -736150301;
                           break;
                        case -1909664879:
                           return (boolean)(1);
                     }

                     switch (var2) {
                        case 348512666:
                        default:
                           return (boolean)var10000;
                        case 348512667:
                           jn.C(
                              10,
                              2,
                              0,
                              -1,
                              3
                           );
                           fd.m((boolean)((int)-1432322194L ^ true), (boolean)(1), 4);
                           return (boolean)(1);
                     }
                  }
               }

               var2 = 1827312196;
               var2 = lM.bA(var2, 569947829);
               continue;
            case 144178918:
               var10000 = 1;
               var2 = 840209342 - 1625169421;
               break;
            case 144178919:
               if (var0 != tU.c) {
                  var2 = 262593432;
                  var2 = lM.bE(var2, -308111664);
               } else {
                  var2 = Math.max(1175125723, 1115706689) ^ 1318912061;
               }
               continue;
            case 144178920:
               var10000 = 0;
               var2 = -1627499171;
               var2 = lM.bH(var2, -676876187);
               break;
            case 144178921:
            default:
               if (var0 != null) {
                  var2 = Math.max(
                           Math.max(-1336073437, 1415020338) - (-1939096665),
                           1677335165
                        )
                        / (13)
                     ^ 254228496;
               } else {
                  var2 = (1827312196 - -775411144) * -10436893 - 144911293;
               }
               continue;
            case 144178922:
               return dq.a();
            case 144178923:
               if (var0 != tU.e) {
                  var2 = -1312193901;
                  var2 = lM.bF(var2, -327155816);
               } else {
                  var2 = Math.max(1175125723, 1115706689) ^ 1318912061;
               }
               continue;
            case 144178924:
               if (var0 == tU.d) {
                  var2 = 1175125723;
                  var2 = lM.bG(var2, -373290095);
               } else {
                  var2 = (((1337640390) * 1321103137 ^ -1710435486) + -662109717)
                        * -1843730497
                     + 2092918903;
               }
               continue;
         }

         switch (var2) {
            case -784960080:
               throw null;
            case -784960079:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean af(tU var0) {
      int var2 = -1753490990;
      var2 = lM.cG(var2, -266796545);

      int var10000;
      label61:
      while (true) {
         switch (var2) {
            case -120798666:
               if (var0 == tU.e) {
                  var2 = 361002062 ^ -2139540453 ^ 1831961193;
               } else {
                  var2 = -30149587 + 1737841817 - (1828490893);
               }
               break;
            case -120798665:
               int var1 = eT.f(var0.ordinal(), (boolean)((int)1496491387L ^ true), (boolean)(0));
               if (var1 >= 0) {
                  var2 = -1210222645 - -1815556558 - (-1369603247);

                  while (true) {
                     switch (var2) {
                        case 1974937157:
                           var10000 = 0;
                           var2 = 1643357358;
                           var2 = lM.cz(var2, -120475950);
                           break;
                        case 1974937158:
                           var10000 = 1;
                           var2 = 1643357358;
                           var2 = lM.cy(var2, 2024690190);
                           break;
                        case 1974937159:
                           ua.m(4, Float.intBitsToFloat(1056964608));
                           return (boolean)fH.t(
                              2,
                              -5,
                              -1,
                              -1,
                              (boolean)((int)-817337655L ^ true),
                              -1,
                              6,
                              16,
                              -7,
                              (boolean)((int)-252551904L ^ true)
                           );
                        case 1974937160:
                        default:
                           if ((var1 & 4) != 0) {
                              var2 = 1455783546;
                              var2 = lM.cx(var2, 1952208883);
                           } else {
                              var2 = 1572742261;
                              var2 = lM.cw(var2, -324665410);
                           }
                           continue;
                     }

                     switch (var2) {
                        case -580076718:
                           mj.e(2);
                        case -580076719:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }

               var2 = -1748330794;
               var2 = lM.cv(var2, 436902818);
               break;
            case -120798664:
               if (var0 != tU.d) {
                  var2 = 1001289629;
                  var2 = lM.cD(var2, -1597370670);
               } else {
                  var2 = 361002062;
                  var2 = lM.cC(var2, 1977742798);
               }
               break;
            case -120798663:
               var10000 = 0;
               var2 = 1093715847;
               var2 = lM.cF(var2, -1533663245);
               break label61;
            case -120798662:
            default:
               if (var0 != null) {
                  var2 = 1621777023 - 1742575688;
               } else {
                  var2 = -1748330794;
                  var2 = lM.cu(var2, 900121030);
               }
               break;
            case -120798661:
               if (var0 != tU.c) {
                  var2 = -729585563;
                  var2 = lM.cB(var2, -70146894);
               } else {
                  var2 = 361002062;
                  var2 = lM.cA(var2, -36646940);
               }
               break;
            case -120798660:
               var10000 = 1;
               var2 = 1093715847;
               var2 = lM.cE(var2, -1094178337);
               break label61;
            case -120798659:
               py.a();
               py.l(7);
               var2 = Math.max(
                     (-497980113) * (-153957817) * (1795481471), -514705353
                  )
                  ^ 1224251831;
         }
      }

      switch (var2) {
         case -1676092408:
            dP.l(
               Double.longBitsToDouble(Long.parseUnsignedLong("28ndns7jjknf3", 32) ^ 1994452390869884387L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7krnoq26jv8o", 32) ^ -4325857222557303528L)
            );
            qk.w(Double.longBitsToDouble(Long.parseUnsignedLong("8i6oknv57q82k", 32) ^ -3947663734398443436L));
         case -1676092409:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean ag(tU var0, boolean var1) {
      int var3 = 2079250851;
      var3 = lM.H(var3, 1409104432);

      while (true) {
         int var10000;
         switch (var3) {
            case 1977558280:
               if (var1) {
                  var3 = (-1496031557) * -947265541 + (-1965573848) ^ 1601657480;
               } else {
                  var3 = (
                        253170619
                              / (8)
                              / 12
                           ^ -1379809969
                     )
                     - (940233658);
               }
               continue;
            case 1977558281:
               if (var0 != tU.c) {
                  var3 = -759090528;
                  var3 = lM.E(var3, 1042960219);
               } else {
                  var3 = -464330297
                     + 252652852
                     + 1637497988
                     + 551737744;
               }
               continue;
            case 1977558282:
               throw null;
            case 1977558283:
               if (var0 == tU.d) {
                  var3 = -1292910918;
                  var3 = lM.F(var3, 1630813331);
               } else {
                  var3 = (
                        253170619 / (8) / 12
                           ^ -1379809969
                     )
                     - 940233658;
               }
               continue;
            case 1977558284:
               var10000 = 0;
               var3 = Math.max(972358879, -1866578236) / 5 - 1734364089
                  ^ -1682856771;
               break;
            case 1977558285:
               int var2 = eT.f(var0.ordinal(), (boolean)(0), var1);
               if (var2 >= 0) {
                  var3 = Math.max(902378831, -1209232968) ^ -1523020677;

                  while (true) {
                     switch (var3) {
                        case -1863206605:
                           var10000 = 0;
                           var3 = 1814178564 ^ -1101490286 ^ 926951130;
                           break;
                        case -1863206604:
                        default:
                           if ((var2 & 8) != 0) {
                              var3 = 504266674;
                              var3 = lM.D(var3, 68079692);
                           } else {
                              var3 = 1151056142;
                              var3 = lM.C(var3, -1218982302);
                           }
                           continue;
                        case -1863206603:
                           wa.f(Long.parseUnsignedLong("3hhdkt2skf7m3", 32) ^ 4090874748169854659L);
                           return (boolean)((int)686898880L ^ true);
                        case -1863206602:
                           var10000 = 1;
                           var3 = 1814178564 ^ -1101490286 ^ 926951130;
                     }

                     switch (var3) {
                        case -449144245:
                           throw null;
                        case -449144244:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }

               var3 = -1657798541;
               var3 = lM.B(var3, -1971592708);
               continue;
            case 1977558286:
            default:
               if (var0 != null) {
                  var3 = 1020074101;
                  var3 = lM.A(var3, -1842968489);
               } else {
                  var3 = -1657798541;
                  var3 = lM.z(var3, -471812319);
               }
               continue;
            case 1977558287:
               var10000 = 1;
               var3 = 972358879;
               var3 = lM.G(var3, -1198324685);
         }

         switch (var3) {
            case 1065795356:
               nf.a();
               FluidWork.fluidObtainable(
                  (boolean)(1), (boolean)((int)556187574L ^ true), (boolean)(0)
               );
            case 1065795355:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static vY ah(BlockPos var0, BlockPos var1, Z var2) throws ReflectiveOperationException {
      BlockPos var3 = new BlockPos(
         Math.min(0, var1.getX() + (1)),
         Math.min(0, var1.getY() + 1),
         Math.min(0, var1.getZ() + 1)
      );
      return new vY(
         var0.add(var2.apply(var3)),
         var2.apply(new BlockPos(1, 0, 0)),
         var2.apply(new BlockPos(0, 0, 1))
      );
   }

   public static <S> boolean ai(String var0, S var1, S var2, Predicate<S> var3, Predicate<S> var4) {
      int var10 = 1143777118 + 1599344036;

      while (true) {
         int var10000;
         switch (var10) {
            case -1551846147:
               var10000 = 1;
               var10 = Math.max(1058215424, -629595038) + -1660867863;
               break;
            case -1551846146:
               if (var1 != null) {
                  var10 = 287234623;
                  var10 = lM.bZ(var10, -579874180);
               } else {
                  var10 = ((836932446) + 1738398986 ^ -1075690971)
                        * 1304331993
                        * 1412005639
                     - (1715347172);
               }
               continue;
            case -1551846145:
               var10000 = 0;
               var10 = 1058215424;
               var10 = lM.ca(var10, -582681808);
               break;
            case -1551846144:
               if (var4.test(var2)) {
                  var10 = (1709233585 * (-733469023) - (-1006657458) + (754574301))
                        / (15)
                     - 1418611146;
               } else {
                  var10 = 2103957831;
                  var10 = lM.bY(var10, -202040222);
               }
               continue;
            case -1551846143:
               return (boolean)((int)-1900416564L ^ true);
            case -1551846142:
            default:
               if (var2 != null) {
                  var10 = (-1685644534 / (10) - (1878599104)) * -1555934145
                     - (-339395995);
               } else {
                  var10 = (1709233585 * -733469023 - (-1006657458) + (754574301))
                        / (15)
                     - (1418611146);
               }
               continue;
            case -1551846141:
               bX.s(2, (boolean)(1));
               pc.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bq7mlm1fnv93k", 32) ^ -9012030850828622732L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7kkbs5ho8580t", 32) ^ 8813962476048785437L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8uecdogv3qadp", 32) ^ -8126308178616047175L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8gk23l7m8h4vs", 32) ^ -4012632870890204164L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c1em6skeqon94", 32) ^ -9178680303186846428L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ekbv2vsgk2h8", 32) ^ -5227132051554432472L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bbdss19gkqjjt", 32) ^ -740952045283094915L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f17un2eqlve76", 32) ^ 3509385014299048166L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9upagesndgdum", 32) ^ -2359516256948176938L)
               );
               return (boolean)((int)-230948080L ^ true);
         }

         while (true) {
            switch (var10) {
               case -602652440:
                  jI.s(
                     false,
                     (boolean)(1),
                     (boolean)((int)-1639746550L ^ true),
                     (boolean)((int)774856516L ^ true),
                     (boolean)(0),
                     false,
                     (boolean)(1),
                     Long.parseUnsignedLong("3a82e4a9m7l94", 32) ^ 3828145593673569636L,
                     Long.parseUnsignedLong("3lern8dhpk9ea", 32) ^ 4232107406162273738L,
                     2,
                     -4,
                     1
                  );
                  var10 = 1721928500;
                  var10 = lM.bX(var10, 1705343134);
                  break;
               case -602652439:
               default:
                  int var5 = var10000;
                  if (var5 != 0) {
                     var10 = 1850380570;
                     var10 = lM.cc(var10, 323589616);
                  } else {
                     var10 = 468774947;
                     var10 = lM.cb(var10, 1667822464);
                  }

                  label142:
                  while (true) {
                     switch (var10) {
                        case -1050310360:
                        default:
                           if (var0.equals("NONE")) {
                              var10 = 16687629
                                    / (8)
                                    / (12)
                                    / (16)
                                 + -2064999617
                                 + 1014678395;
                           } else {
                              var10 = 5947604 + (-1056257960);
                           }
                           break;
                        case -1050310359:
                           var10000 = 1;
                           var10 = 395261997;
                           var10 = lM.cd(var10, -1956052414);
                           break label142;
                        case -1050310357:
                           mJ.j(
                              8,
                              -1,
                              0,
                              15,
                              1,
                              1,
                              -1,
                              100,
                              1,
                              2
                           );
                           jn.h(
                              2,
                              1,
                              0,
                              1,
                              2
                           );
                        case -1050310358:
                           if (var3.test(var1)) {
                              var10 = 1510007420 / (7) + (-1266025704);
                           } else {
                              var10 = 5947604 + (-1056257960);
                           }
                           break;
                        case -1050310356:
                           var10000 = 0;
                           var10 = Math.max(395261997 + 1528361052 ^ 954638801, 964852953)
                              - (665859814);
                           break label142;
                     }
                  }

                  int var6;
                  switch (var10) {
                     case 580801137:
                        lo.e(Double.longBitsToDouble(Long.parseUnsignedLong("4kaab5cqnc9oq", 32) ^ 8491901221336393498L), -1);
                     case 580801138:
                     default:
                        var6 = var10000;
                        if (var0.equals("WITH_NON_AIR")) {
                           var10 = Math.max(-1711812157 - (-1295897726), 1081100586)
                              + -1323362145;
                        } else {
                           var10 = Math.max(1748086822, -2019323714) - 439662338
                              ^ -1133274900;
                        }
                  }

                  label136:
                  while (true) {
                     switch (var10) {
                        case -242261562:
                           var10000 = 1;
                           var10 = 1831919928;
                           var10 = lM.cf(var10, 528297523);
                           break;
                        case -242261561:
                           break label136;
                        case -242261560:
                           var10000 = 0;
                           var10 = 1831919928 ^ 74456378 ^ -724832162;
                           break;
                        case -242261559:
                        default:
                           if (var3.test(var2)) {
                              var10 = -819880526 * (-668923401) - 2086381533 + (-503406363);
                           } else {
                              var10 = 1748086822;
                              var10 = lM.ce(var10, 30646116);
                           }
                           continue;
                     }

                     label157: {
                        int var7;
                        int var8;
                        switch (var10) {
                           case -1114960805:
                              break label157;
                           case -1114960804:
                           default:
                              var7 = var10000;
                              var8 = eT.q(var0);
                              if (var8 >= 0) {
                                 var10 = -1531026203;
                                 var10 = lM.ch(var10, -1712178753);
                              } else {
                                 var10 = -914010701;
                                 var10 = lM.cg(var10, -2023531028);
                              }
                        }

                        label131:
                        while (true) {
                           switch (var10) {
                              case -414921210:
                                 jn.h(
                                    10,
                                    1,
                                    0,
                                    0,
                                    0
                                 );
                                 GrimCombatCoordinator.finishEmergencyMainhandBridgeAuthority(Long.parseUnsignedLong("9h1cmutnps37r", 32) ^ -7456387618568270607L);
                                 var10 = ((782697114) * -973646459 ^ -1363172491)
                                    - (211978023);
                                 break;
                              case -414921209:
                              default:
                                 Boolean var9 = eT.g(
                                    var8,
                                    (boolean)var5,
                                    (boolean)var6,
                                    (boolean)(1),
                                    (boolean)var7,
                                    (boolean)((int)1211742533L ^ true)
                                 );
                                 if (var9 != null) {
                                    var10 = -1311011432;
                                    var10 = lM.ci(var10, -2071882389);
                                    switch (var10) {
                                       case -577259134:
                                          break label136;
                                       case -577259133:
                                       default:
                                          return var9;
                                    }
                                 }

                                 var10 = Math.max(-914010701, 1508889795) + -1923811002;
                                 break;
                              case -414921208:
                                 if (var6 == 0) {
                                    var10 = 1433387898;
                                    var10 = lM.cl(var10, 1694397635);
                                 } else {
                                    var10 = ((-200291683) + 648161557) * (-533321761)
                                       - (-1653958657);
                                 }
                                 break;
                              case -414921207:
                                 if (var0.equals("NONE")) {
                                    var10 = ((-755106447) - 1881106635) * (245068855)
                                       - 1181374876;
                                 } else {
                                    var10 = -200291683;
                                    var10 = lM.cj(var10, -1954863619);
                                 }
                                 break;
                              case -414921206:
                                 var10000 = 1;
                                 var10 = 1938136568;
                                 var10 = lM.co(var10, 313267648);
                                 break label131;
                              case -414921205:
                                 return (boolean)(0);
                              case -414921204:
                                 var10000 = 0;
                                 var10 = 1938136568;
                                 var10 = lM.cp(var10, -1036386922);
                                 break label131;
                              case -414921203:
                                 if (var7 == 0) {
                                    var10 = Math.max(
                                          Math.max(-929185805, -1788750028) / 11
                                             ^ 995380290,
                                          1769913028
                                       )
                                       - (-2110133062);
                                 } else {
                                    var10 = -1601576726;
                                    var10 = lM.cn(var10, -1274927319);
                                 }
                                 break;
                              case -414921202:
                                 if (var1 != null) {
                                    var10 = 1807061452;
                                    var10 = lM.ck(var10, -1330602015);
                                 } else {
                                    var10 = (-200291683 + 648161557) * (-533321761)
                                       - (-1653958657);
                                 }
                                 break;
                              case -414921201:
                                 if (var0.equals("WITH_NON_AIR")) {
                                    var10 = (
                                             (527921759) * 992988301 * -624975757
                                                ^ -2100083474
                                          )
                                          / 5
                                       - 660625479;
                                 } else {
                                    var10 = -929185805;
                                    var10 = lM.cm(var10, 1082159627);
                                 }
                           }
                        }

                        switch (var10) {
                           case 1465506253:
                              break;
                           case 1465506254:
                           default:
                              return (boolean)var10000;
                        }
                     }

                     nu.s(
                        255,
                        -4,
                        1,
                        1,
                        1,
                        1000,
                        1
                     );
                     jn.e(13, 11, 1, 1);
                     return (boolean)((int)2072673582L ^ true);
                  }

                  ny.p(Float.intBitsToFloat(1092616192));
                  return (boolean)oX.e(16);
            }
         }
      }
   }

   public static rT aj(BlockPos var0, BlockPos var1, String var2, int var3, int var4, int var5, int var6) {
      int var8 = 938178215;
      var8 = lM.fS(var8, -954371853);
      switch (var8) {
         case 281393098:
         default:
            int[] var7 = eT.h(var0.getX(), var0.getY(), var0.getZ(), var1.getX(), var1.getY(), var1.getZ(), eT.p(var2), var3, var4, var5, var6);
            if (var7 != null) {
               var8 = -894933861;
               var8 = lM.fC(var8, 1427092422);
            } else {
               var8 = 106676833;
               var8 = lM.fB(var8, 1736452953);
            }

            switch (var8) {
               case -2080030645:
               default:
                  return new rT(
                     var7[0],
                     var7[1],
                     var7[2],
                     var7[3],
                     var7[4],
                     var7[5]
                  );
               case -2080030644:
                  break;
               case -2080030643:
                  rT var10000 = new rT;
                  int var10002 = Math.min(var0.getX(), var1.getX());
                  if (var2.equals("X")) {
                     var8 = 1284977857;
                     var8 = lM.fD(var8, -850566730);
                  } else {
                     var8 = ((240637679) * (-1126748155) + (-1799929261))
                           * 1789533183
                        - 593500271
                        + (639312198);
                  }

                  int var10003;
                  switch (var8) {
                     case 1535019991:
                        com.nnpg.aliceclient.access.b.x.k(
                           Double.longBitsToDouble(Long.parseUnsignedLong("b0kpmfhhu0emo", 32) ^ -1129499173660378408L),
                           -2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("9bujiudjirdce", 32) ^ 3029360089093748110L)
                        );
                        cR.f(0, 5, 0);
                     case 1535019993:
                        var10003 = -2147483648;
                        var8 = 807458534;
                        var8 = lM.fF(var8, 1711015409);
                        break;
                     case 1535019992:
                     default:
                        var10003 = var3;
                        var8 = 807458534;
                        var8 = lM.fE(var8, -689438716);
                  }

                  while (true) {
                     int var10004;
                     switch (var8) {
                        case 1367216215:
                           var10004 = var3;
                           var8 = -646543330;
                           var8 = lM.fH(var8, -1208502899);
                           break;
                        case 1367216216:
                           var10004 = -2147483648;
                           var8 = -646543330;
                           var8 = lM.fI(var8, -511791154);
                           break;
                        case 1367216217:
                        default:
                           var10002 = Math.max(var10002, var10003);
                           var10003 = Math.max(Math.min(var0.getY(), var1.getY()), var5);
                           if (var2.equals("Y")) {
                              var8 = (1752502253) / (9) ^ 1524968191;
                           } else {
                              var8 = -2147013966;
                              var8 = lM.fG(var8, -495557608);
                           }
                           continue;
                        case 1367216218:
                           return null;
                     }

                     int var10005;
                     label98:
                     while (true) {
                        switch (var8) {
                           case 1531890197:
                           default:
                              var10003 = Math.max(var10003, var10004);
                              var10004 = Math.min(var0.getZ(), var1.getZ());
                              if (var2.equals("Z")) {
                                 var8 = 1584307099;
                                 var8 = lM.fK(var8, -1353538661);
                              } else {
                                 var8 = -658784604;
                                 var8 = lM.fJ(var8, -1789742938);
                              }
                              break;
                           case 1531890198:
                              sZ.A();
                           case 1531890200:
                              var10005 = var3;
                              var8 = Math.max(-52910666, -1978559319) / 6
                                 + (-23026174);
                              break label98;
                           case 1531890199:
                              var10005 = -2147483648;
                              var8 = -52910666;
                              var8 = lM.fL(var8, 1489652367);
                              break label98;
                        }
                     }

                     int var10006;
                     label94:
                     while (true) {
                        switch (var8) {
                           case -31844621:
                              var10006 = var4;
                              var8 = -1267615798;
                              var8 = lM.fO(var8, 1630800184);
                              break label94;
                           case -31844620:
                              var10006 = Integer.MAX_VALUE;
                              var8 = (-1267615798 ^ -665879271 ^ -1732529850)
                                 + (1500278443)
                                 - (-2083419690);
                              break label94;
                           case -31844619:
                              oX.m(
                                 (boolean)((int)-1789736412L ^ true),
                                 (boolean)(0),
                                 (boolean)((int)699055568L ^ true),
                                 (boolean)((int)-1779928068L ^ true)
                              );
                              var8 = -567980477;
                              var8 = lM.fA(var8, 1072897299);
                              break;
                           case -31844618:
                           default:
                              var10004 = Math.max(var10004, var10005);
                              var10005 = Math.max(var0.getX(), var1.getX());
                              if (var2.equals("X")) {
                                 var8 = 1424305141;
                                 var8 = lM.fN(var8, -1875179827);
                              } else {
                                 var8 = -274656756;
                                 var8 = lM.fM(var8, -458665015);
                              }
                        }
                     }

                     while (true) {
                        int var10007;
                        switch (var8) {
                           case -903847831:
                              throw null;
                           case -903847830:
                           default:
                              var10005 = Math.min(var10005, var10006);
                              var10006 = Math.min(Math.max(var0.getY(), var1.getY()), var6);
                              if (var2.equals("Y")) {
                                 var8 = (764032742 - (-1934466202)) * (-1391397225) - 845832212;
                              } else {
                                 var8 = -749564406;
                                 var8 = lM.fP(var8, 750516562);
                              }
                              continue;
                           case -903847829:
                              var10007 = Integer.MAX_VALUE;
                              var8 = -302757766;
                              var8 = lM.fQ(var8, 1791963901);
                              break;
                           case -903847828:
                              var10007 = var4;
                              var8 = Math.max(
                                       (-302757766) / 3 ^ 687766738,
                                       -1901244152
                                    )
                                    * -658841385
                                 ^ 1921743462;
                        }

                        while (true) {
                           int var10008;
                           switch (var8) {
                              case -1254681429:
                              default:
                                 var10006 = Math.min(var10006, var10007);
                                 var10007 = Math.max(var0.getZ(), var1.getZ());
                                 if (var2.equals("Z")) {
                                    var8 = (-1559280391) * (1679895707) ^ 923114093;
                                 } else {
                                    var8 = 1681028573;
                                    var8 = lM.fR(var8, 2129683880);
                                 }
                                 continue;
                              case -1254681428:
                                 var10008 = Integer.MAX_VALUE;
                                 var8 = (-1289814088 - (-1645069700)) * (-1025377193)
                                    + -480287178;
                                 break;
                              case -1254681427:
                                 throw null;
                              case -1254681426:
                                 var10008 = var4;
                                 var8 = ((-1289814088) - -1645069700) * -1025377193
                                    + -480287178;
                           }

                           switch (var8) {
                              case -109478503:
                                 return null;
                              case -109478502:
                              default:
                                 var10000./* $VF: Unable to resugar constructor */<init>(
                                    var10002, var10003, var10004, var10005, var10006, Math.min(var10007, var10008)
                                 );
                                 return var10000;
                           }
                        }
                     }
                  }
            }
         case 281393097:
            return null;
      }
   }

}
