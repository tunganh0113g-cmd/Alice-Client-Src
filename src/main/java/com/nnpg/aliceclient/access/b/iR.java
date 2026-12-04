package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.event.events.Render2DEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class iR {
   private static final int a = 4;
   private static final int b = 3;
   private static final int c = 2;
   private static final int d = 2;
   private static final int e = 9;
   private static final int f = 4;
   private static final int g = 3;
   private static final int h = 12;
   private static final int i = 7;
   private static final int j = 4;
   private static final float k = 1.0F;
   private static final float l = 16.0F;
   private static final int m = 12;
   private final pP n = new pP();
   private final GuiTheme o = new mx();
   private final Map<bc, nZ> p = new HashMap<>();
@AliceHandler(order = 0)
   private void a(KeyEvent var1) {
      int var3 = -1041312314;
      var3 = jl.A(var3, 1173861316);

      while (true) {
         switch (var3) {
            case -926822362:
            default:
               if (c()) {
                  var3 = -615725974;
                  var3 = jl.v(var3, -1336319308);
               } else {
                  var3 = -1612688671;
                  var3 = jl.u(var3, 610182705);
               }
               break;
            case -926822361:
               fI.A(
                  (boolean)(1),
                  (boolean)((int)1967743996L ^ true),
                  (boolean)((int)-166563607L ^ true),
                  Long.parseUnsignedLong("c871enlsdd7cr", 32) ^ -4315522951616750186L,
                  (boolean)(0),
                  Long.parseUnsignedLong("od781jfvgf69", 32) ^ 879582969238928588L,
                  Long.parseUnsignedLong("7ehvmfhs1eo6f", 32) ^ 8595109428311056623L
               );
               t.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4d2di2jogb915", 32) ^ 8753223153784038437L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9ko30pq2nsd85", 32) ^ -2722038059649583867L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1btj3ie5nn9sd", 32) ^ 1582561804418787213L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("95r138cbsds4o", 32) ^ -3263663583891361640L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("926itapeej1um", 32) ^ -5838251341425047594L),
                  (boolean)((int)2117212127L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("qjm79otq1u94", 32) ^ 5570608927925664036L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e84lt1fr00oqb", 32) ^ -6624024242839067829L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("64plp7p7nejts", 32) ^ 6739277569678856124L),
                  (boolean)(0),
                  (boolean)((int)1442837995L ^ true)
               );
            case -926822360:
               return;
            case -926822359:
               if (var1.action == KeyAction.Release) {
                  var3 = -1612688671;
                  var3 = jl.w(var3, -1487742838);
               } else {
                  var3 = (-1206932348) / 12 + -485385741 + (-340858922);
               }
               break;
            case -926822358:
               Optional var2 = pP.d(var1.key());
               if (var2.isEmpty()) {
                  var3 = 455335719;
                  var3 = jl.x(var3, -998593585);
               } else {
                  var3 = (
                        1475459871 * 803183561 - 348099118
                           ^ -956308925
                     )
                     + 598047255;
               }

               while (true) {
                  switch (var3) {
                     case -414419328:
                     default:
                        return;
                     case -414419327:
                        var1.cancel();
                        if (var1.action == KeyAction.Repeat) {
                           var3 = Math.max(1493956741, 1351882945)
                                 * -831259379
                                 * (118012631)
                                 / (15)
                              - 378774109;
                        } else {
                           var3 = ((-1210574165) - (2090662368) + (1676958287))
                                 / 5
                                 / (5)
                              - (349448195);
                        }
                        break;
                     case -414419326:
                        return;
                     case -414419325:
                        if (var2.get() == rZ.e) {
                           var3 = -199480670;
                           var3 = jl.z(var3, 1331738111);
                        } else {
                           var3 = -1210574165;
                           var3 = jl.y(var3, 362843509);
                        }
                        break;
                     case -414419324:
                        this.n.h((rZ)var2.get(), d());
                        return;
                     case -414419323:
                        throw null;
                  }
               }
         }
      }
   }

   @AliceHandler(order = 1)
   private void b(Render2DEvent var1) {
      int var2 = Math.max(-949472084 - (39654924), 1724821793) + (-158395181)
         ^ -48788214;

      while (true) {
         switch (var2) {
            case -1605744388:
               return;
            case -1605744387:
               this.e(var1.drawContext, d());
               return;
            case -1605744386:
            default:
               if (c()) {
                  var2 = 1527790475;
                  var2 = jl.G(var2, -592707703);
               } else {
                  var2 = Math.max(-152000985 ^ -2120812386, -908843709)
                        - -1567804790
                     ^ 1955816659;
               }
               break;
            case -1605744385:
               return;
            case -1605744384:
               if (var1.drawContext == null) {
                  var2 = Math.max(-152000985 ^ -2120812386, -908843709)
                        - (-1567804790)
                     ^ 1955816659;
               } else {
                  var2 = (-1786980112 + (-367833111)) * (1443417367) / (10)
                     ^ -1581517170;
               }
         }
      }
   }

   private static boolean c() {
      int var1 = 1087274617;
      var1 = jl.f(var1, -263642514);

      while (true) {
         switch (var1) {
            case -669237527:
               pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("8f2fqhskoh7hs", 32) ^ 5161682140727385660L));
               var1 = 1326579507;
               var1 = jl.a(var1, 603717795);
               break;
            case -669237526:
               return (boolean)((int)-331210808L ^ true);
            case -669237525:
            default:
               if (!GuiSettings.get().tabGui.get()) {
                  var1 = Math.max(-560999891, 521656513) * (1750449113)
                        + 695966831
                     ^ -2013237790;
               } else {
                  var1 = -453793889 * (-1481238865) + (-2128937157);
               }
               break;
            case -669237524:
               MinecraftClient var0 = MinecraftClient.getInstance();
               if (var0 != null) {
                  var1 = (-1723987654) - (-381773303) + (-423784669) + -1973342585;
               } else {
                  var1 = (701269017 - 1840562997 ^ -72109339) - (646333736);
               }

               int var10000;
               label38:
               while (true) {
                  switch (var1) {
                     case 555625687:
                        if (!var0.options.hudHidden) {
                           var1 = -783871689;
                           var1 = jl.d(var1, -1027796217);
                        } else {
                           var1 = ((701269017) - 1840562997 ^ -72109339)
                              - 646333736;
                        }
                        break;
                     case 555625688:
                        var10000 = 1;
                        var1 = Math.max(641832696, -1099549142) ^ 1812168718;
                        break label38;
                     case 555625690:
                        ny.u(
                           Double.longBitsToDouble(Long.parseUnsignedLong("a0vk89gq2ksbn", 32) ^ -6949467314112007817L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6n9loj6fuh5fi", 32) ^ -3150627919346756110L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ekpvc9iuuf12", 32) ^ 4085678978804694050L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("29p5uaf8qpurd", 32) ^ 1951393805767605101L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6fh0d0f9nv1rd", 32) ^ 6355719284211025773L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fscinn875e8eg", 32) ^ -4748949350446063152L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5vnmae4t666au", 32) ^ 2296495447665219934L),
                           10,
                           Float.intBitsToFloat(0)
                        );
                        kx.r(
                           -1,
                           -1,
                           10,
                           0,
                           Float.intBitsToFloat(1056964608)
                        );
                     case 555625689:
                        var10000 = 0;
                        var1 = 641832696;
                        var1 = jl.e(var1, 689908301);
                        break label38;
                     case 555625691:
                     default:
                        if (var0.currentScreen == null) {
                           var1 = -171422486;
                           var1 = jl.c(var1, -856102820);
                        } else {
                           var1 = 701269017;
                           var1 = jl.b(var1, -1326904141);
                        }
                  }
               }

               switch (var1) {
                  case 1245845238:
                  default:
                     return (boolean)var10000;
                  case 1245845239:
                     throw null;
               }
         }
      }
   }

   private static List<vV> d() {
      int var7 = -2081174386 + -1701503120 - (428150248);
      switch (var7) {
         case 84139541:
            qk.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("48v9e8glsi0n3", 32) ^ -320549128146189597L),
               Double.longBitsToDouble(Long.parseUnsignedLong("106nluv1phekv", 32) ^ 3452842508820200095L),
               Double.longBitsToDouble(Long.parseUnsignedLong("243ftr7gtnfgs", 32) ^ 2161162508446711324L)
            );
            return qY.ab(10);
         case 84139542:
         default:
            Modules var0 = Modules.get();
            ArrayList var1 = new ArrayList();
            Iterator var2 = var0.getCategories().iterator();
            var7 = 886276112;
            var7 = jl.B(var7, -1167254020);

            label35:
            while (true) {
               switch (var7) {
                  case 1754207747:
                     Category var3 = (Category)var2.next();
                     ArrayList var4 = new ArrayList();
                     Iterator var5 = var0.getGroup(var3).iterator();
                     var7 = -2120004699;
                     var7 = jl.D(var7, 1339585607);

                     while (true) {
                        switch (var7) {
                           case 992578627:
                              var1.add(new vV(var3.name, var4));
                              var7 = 886276112;
                              var7 = jl.F(var7, -606261410);
                              continue label35;
                           case 992578628:
                           default:
                              if (var5.hasNext()) {
                                 var7 = -69775710;
                                 var7 = jl.E(var7, 1113027132);
                              } else {
                                 var7 = Math.max((-1414787091) + (289489894), -1535839148)
                                    + -1781603920
                                    - 395487552;
                              }
                              break;
                           case 992578629:
                              throw null;
                           case 992578630:
                              Module var6 = (Module)var5.next();
                              var4.add(new ek(var6.attachmentReference()));
                              var7 = (-2120004699 - (293090722)) * 177076725
                                 - 1143107483;
                        }
                     }
                  case 1754207748:
                     return var1;
                  case 1754207749:
                  default:
                     if (var2.hasNext()) {
                        var7 = (-1161926541 * -1351629395 + (1515869416) ^ 2009305398)
                           + -620290726;
                     } else {
                        var7 = -1123867673;
                        var7 = jl.C(var7, 1865926285);
                     }
                     break;
                  case 1754207750:
                     Y.c(
                        Double.longBitsToDouble(Long.parseUnsignedLong("524taf92d7c0t", 32) ^ 1230514565319733277L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("83nf061qi5lb2", 32) ^ 4480483703031780706L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9ko3669mpk1b2", 32) ^ -2711054608903830174L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("a2ck3bqvh0ncd", 32) ^ -2203523149712040563L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("cctlnmlh47qlv", 32) ^ -8765491735057667393L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8u3i8tfa9nsoq", 32) ^ -3524549480649329894L)
                     );
                     return null;
               }
            }
      }
   }

   private void e(DrawContext var1, List<vV> var2) {
      int var10 = 1041071826;
      var10 = jl.m(var10, -248079499);

      while (true) {
         switch (var10) {
            case -889010884:
            default:
               this.n.f(var2);
               if (var2.isEmpty()) {
                  var10 = 1777572700;
                  var10 = jl.g(var10, 516894015);
               } else {
                  var10 = -1666878950 + 58855665 ^ 1797604918;
               }
               break;
            case -889010883:
               int var3 = this.o.rowHeight();
               int var4 = 4;
               int var5 = 4;
               int var6 = 0;
               Iterator var7 = var2.iterator();
               var10 = (2068741412 + 1545259934 ^ -861781356) - (-1605019589);

               while (true) {
                  switch (var10) {
                     case 2071310875:
                     default:
                        if (var7.hasNext()) {
                           var10 = -640800658;
                           var10 = jl.h(var10, -904068067);
                        } else {
                           var10 = (-1640150225 + -74032601)
                                 * 226851249
                                 / (3)
                              + (-1732419594);
                        }
                        break;
                     case 2071310876:
                        G.g(10);
                        tk.a(-3);
                        var10 = (-1061713330)
                                 * (2044502447)
                                 / 3
                                 * (-1423873107)
                              + -1752227797
                           ^ 1264160350;
                        break;
                     case 2071310877:
                        vV var12 = (vV)var7.next();
                        var6 = Math.max(var6, UiFont.width(var12.a()));
                        var10 = 2068741412;
                        var10 = jl.i(var10, -48748814);
                        break;
                     case 2071310878:
                        int var11 = 9 + var6 + 4;
                        int var8 = var2.size() * var3 + (4);
                        this.f(var1, var5, var4, var11, var8, this.o.sidebar());
                        int var9 = 0;
                        var10 = -1876236116;
                        var10 = jl.j(var10, 450408826);

                        int var10000;
                        label54:
                        while (true) {
                           switch (var10) {
                              case -363268859:
                                 var10000 = 1;
                                 var10 = (
                                       (-581096350) * (9965329) + (1408410238)
                                          ^ -2045211725
                                    )
                                    - 607117458;
                                 break label54;
                              case -363268858:
                                 throw null;
                              case -363268857:
                              default:
                                 if (var9 < var2.size()) {
                                    var10 = 1139530430
                                       ^ -1966963180
                                       ^ 2003171177
                                       ^ 1410621129;
                                 } else {
                                    var10 = Math.max(
                                             (-21734405) - (352785815) ^ -750800845,
                                             684232242
                                          )
                                          / (12)
                                       ^ -289840754;
                                 }
                                 break;
                              case -363268856:
                                 var10000 = 0;
                                 var10 = (
                                       -581096350 * 9965329 + (1408410238)
                                          ^ -2045211725
                                    )
                                    - 607117458;
                                 break label54;
                              case -363268855:
                                 if (this.n.a() == mZ.b) {
                                    var10 = -193940983;
                                    var10 = jl.l(var10, 301117613);
                                 } else {
                                    var10 = (
                                             Math.max(-1177957035, 1521726949) - (-388304547)
                                                ^ -2030892534
                                          )
                                          / 10
                                       + (-348456453);
                                 }
                                 break;
                              case -363268854:
                                 this.i(var1, (vV)var2.get(var9), var9, var5, var4 + (2) + var9 * var3, var11, var3);
                                 var9++;
                                 var10 = -1876236116;
                                 var10 = jl.k(var10, -703838953);
                           }
                        }

                        switch (var10) {
                           case 751106081:
                           default:
                              var9 = var10000;
                              this.j(var1, (vV)var2.get(this.n.b()), (boolean)var9, var5 + var11 + (3), var4, var3);
                              return;
                           case 751106082:
                              throw null;
                        }
                  }
               }
            case -889010882:
               return;
            case -889010881:
               throw null;
         }
      }
   }

   private void f(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = this.o.radius();
      GuiDraw.shadow(var1, var2, var3, var4, var5, var7, Float.intBitsToFloat(1065353216));
      GuiDraw.roundedRect(var1, var2, var3, var4, var5, var7, var6);
      GuiDraw.roundedBorder(var1, var2, var3, var4, var5, var7, this.o.border());
   }

   private void g(DrawContext var1, int var2, int var3, int var4, int var5) {
      GuiDraw.roundedRect(
         var1, var2 + (3), var3, var4 - 6, var5, this.o.controlRadius(), this.o.sidebarSelected()
      );
   }

   private void h(DrawContext var1, int var2, int var3, int var4) {
      GuiDraw.roundedRect(
         var1,
         var2 + 3,
         var3 + 4,
         2,
         var4 - 8,
         1,
         this.o.accent()
      );
   }

   private void i(DrawContext var1, vV var2, int var3, int var4, int var5, int var6, int var7) {
      int var12 = (Math.max(-1551332020, -376101613) / 6 ^ -209178714)
         + (588207454)
         - (432347429);

      int var10000;
      label61:
      while (true) {
         switch (var12) {
            case 420865470:
               var10000 = 1;
               var12 = ((718326059) + -657858816 - (1409938690) ^ 1249232868)
                  - (1245241754);
               break label61;
            case 420865471:
               bi.x(0);
               var12 = (859440842 * (1445203087) ^ 300118759) + (971188499);
               break;
            case 420865472:
               var10000 = 0;
               var12 = (718326059 + (-657858816) - (1409938690) ^ 1249232868)
                  - (1245241754);
               break label61;
            case 420865473:
            default:
               if (var3 == this.n.b()) {
                  var12 = 2054334610 + 188209853 + -1821678993;
               } else {
                  var12 = -427645828;
                  var12 = jl.I(var12, 327428274);
               }
         }
      }

      while (true) {
         switch (var12) {
            case -1683188941:
            default:
               int var8 = var10000;
               if (this.n.a() == mZ.a) {
                  var12 = 799038850;
                  var12 = jl.J(var12, 1032117802);
               } else {
                  var12 = -1805710233 / 12 - 1003943924;
               }

               switch (var12) {
                  case -1154419776:
                     var10000 = 0;
                     var12 = -1282589667;
                     var12 = jl.K(var12, 1894599306);
                     break;
                  case -1154419775:
                     throw null;
                  case -1154419774:
                  default:
                     var10000 = 1;
                     var12 = (-1282589667 / (5) + -1555608434)
                              / (11)
                           - (-611581467)
                        ^ 1836112814;
               }

               int var9;
               int var10;
               switch (var12) {
                  case 2010291453:
                  default:
                     var9 = var10000;
                     var10 = this.o.textMuted();
                     if (var8 != 0) {
                        var12 = 913067103;
                        var12 = jl.M(var12, 1872601644);
                     } else {
                        var12 = -796876763;
                        var12 = jl.L(var12, -1885071120);
                     }
                     break;
                  case 2010291454:
                     throw null;
               }

               while (true) {
                  switch (var12) {
                     case 1425520463:
                        this.h(var1, var4, var5, var7);
                        var12 = 261513941;
                        var12 = jl.N(var12, 2029764592);
                        break;
                     case 1425520464:
                        dP.d(0);
                        ly.H((boolean)((int)-916131013L ^ true), -7, Float.intBitsToFloat(1092616192));
                        return;
                     case 1425520465:
                        var10 = this.o.text();
                        var12 = (-796876763) * -126842585 * 1639557277 + 264679771;
                        break;
                     case 1425520466:
                        int var11 = var5 + (var7 - UiFont.lineHeight()) / 2;
                        UiFont.draw(var1, var2.a(), var4 + (9), var11, var10, (boolean)(0));
                        return;
                     case 1425520467:
                     default:
                        this.g(var1, var4, var5, var6, var7);
                        if (var9 != 0) {
                           var12 = Math.max(1722795837, -143113530)
                              + (-904770605)
                              - -607495231;
                        } else {
                           var12 = (261513941) * -1521893513 - (-1788205902);
                        }
                  }
               }
            case -1683188940:
               kN.o(1);
               var12 = -1177088722;
               var12 = jl.H(var12, -1100393234);
         }
      }
   }

   private void j(DrawContext var1, vV var2, boolean var3, int var4, int var5, int var6) {
      int var16 = -1900434115;
      var16 = jl.U(var16, -1976069277);
      switch (var16) {
         case -1505148646:
            aJ.a();
         case -1505148645:
         default:
            List var7 = var2.b();
            int var8 = UiFont.width("No modules");
            Iterator var9 = var7.iterator();
            var16 = -452777070 + 1373414419;

            while (true) {
               switch (var16) {
                  case 920637349:
                  default:
                     if (var9.hasNext()) {
                        var16 = (-298774809) + (607047601) ^ 612372799;
                     } else {
                        var16 = -1402505226;
                        var16 = jl.Q(var16, -1765164524);
                     }
                     break;
                  case 920637350:
                     oC.values();
                     var16 = (245426759 * (-1995292647) ^ -597786910) / (9)
                        + -1170948768;
                     break;
                  case 920637351:
                     bc var18 = (bc)var9.next();
                     var8 = Math.max(var8, UiFont.width(var18.name()));
                     var16 = -452777070 + (1373414419);
                     break;
                  case 920637352:
                     int var17 = (25) + var8 + 4;
                     int var10 = Math.min(var7.size(), 12);
                     int var11 = Math.max(1, var10) * var6 + 4;
                     this.f(var1, var4, var5, var17, var11, this.o.panel());
                     if (var7.isEmpty()) {
                        var16 = (
                                 (Math.max(-1952936071, -724591465) ^ -1928161533)
                                    + (-53775923)
                              )
                              * (933111009)
                           + -801954462;
                     } else {
                        var16 = Math.max(1437680434, 1986425958) - -1851950910;
                     }

                     while (true) {
                        label64:
                        switch (var16) {
                           case -456590429:
                           default:
                              int var19 = var5 + 2 + (var6 - UiFont.lineHeight()) / 2;
                              UiFont.draw(var1, "No modules", var4 + (9), var19, this.o.textMuted(), (boolean)((int)1746243950L ^ true));
                              var16 = ((1297095097) * 113059079 ^ 1472477228)
                                    / 4
                                 ^ 1092779958;
                              break;
                           case -456590428:
                              int var12 = pP.j(this.n.c(), var7.size(), 12);
                              int var13 = 0;
                              var16 = (1504032084) / (5) - 1413735989;

                              label77:
                              while (true) {
                                 int var14;
                                 switch (var16) {
                                    case -1112929574:
                                       var14 = var12 + var13;
                                       if (var3) {
                                          var16 = -1985722710;
                                          var16 = jl.S(var16, -1427335930);
                                       } else {
                                          var16 = Math.max(936166790, -1603892053)
                                                * -1965446229
                                                * 1070809559
                                             - (1409078362);
                                       }
                                       break;
                                    case -1112929573:
                                    default:
                                       if (var13 >= var10) {
                                          var16 = ((1297095097) * 113059079 ^ 1472477228)
                                                / 4
                                             ^ 1092779958;
                                          break label64;
                                       }

                                       var16 = 89922289;
                                       var16 = jl.R(var16, 898441720);
                                       continue;
                                    case -1112929572:
                                       sR.a();
                                       J.c(8, -7, -1);
                                       var16 = 1323013676;
                                       var16 = jl.P(var16, 800176887);
                                       continue;
                                 }

                                 while (true) {
                                    int var10000;
                                    switch (var16) {
                                       case -1071753007:
                                          var10000 = 1;
                                          var16 = 930635655 * (-1993493587)
                                             + -368065322;
                                          break;
                                       case -1071753006:
                                          pt.a();
                                          GrimCombatCoordinator.combatOwnsCurrentEpoch();
                                          return;
                                       case -1071753005:
                                       default:
                                          if (var14 == this.n.c()) {
                                             var16 = Math.max(
                                                   -159218413 + 1684877726 + -575172623,
                                                   1983293147
                                                )
                                                - (-1239921142);
                                          } else {
                                             var16 = Math.max(936166790, -1603892053)
                                                   * (-1965446229)
                                                   * (1070809559)
                                                - 1409078362;
                                          }
                                          continue;
                                       case -1071753004:
                                          var10000 = 0;
                                          var16 = 930635655 * (-1993493587)
                                             + (-368065322);
                                    }

                                    switch (var16) {
                                       case -1695631343:
                                       default:
                                          int var15 = var10000;
                                          this.k(
                                             var1, (bc)var7.get(var14), (boolean)var15, var4, var5 + (2) + var13 * var6, var17, var6
                                          );
                                          var13++;
                                          var16 = 1504032084;
                                          var16 = jl.T(var16, -694639389);
                                          continue label77;
                                       case -1695631342:
                                          kx.s(
                                             2,
                                             2,
                                             1,
                                             3,
                                             Float.intBitsToFloat(-1059061760)
                                          );
                                          jV.t(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("e47iplfgiun0l", 32) ^ -2153184977084261355L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7jebe0ppk0b6g", 32) ^ -4158671806917497648L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1k06uvfe7fjvq", 32) ^ 2733930147130888186L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("833c2kl9op225", 32) ^ -9111482824517711803L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6d7vukp6io98l", 32) ^ 2783223084951020821L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4rf9veulelmoj", 32) ^ 1000994800384269075L),
                                             8,
                                             0,
                                             0
                                          );
                                          return;
                                    }
                                 }
                              }
                           case -456590427:
                              ai.v(2, 0);
                              var16 = -1514334867;
                              var16 = jl.O(var16, 34118027);
                              continue;
                        }

                        switch (var16) {
                           case 1439444478:
                           default:
                              return;
                           case 1439444479:
                              throw null;
                        }
                     }
               }
            }
      }
   }

   private void k(DrawContext var1, bc var2, boolean var3, int var4, int var5, int var6, int var7) {
      int var15 = -564930757;
      var15 = jl.t(var15, -1023957801);

      while (true) {
         switch (var15) {
            case -1927220858:
            default:
               if (var3) {
                  var15 = Math.max(
                        ((1621922424) - (193087383)) * 347285309 * (-1716709887),
                        2079920946
                     )
                     ^ -153492805;
               } else {
                  var15 = 934670093 - (712057811) + 628590385 + 1516543772;
               }
               break;
            case -1927220857:
               int var8 = var4 + (9);
               int var9 = var5 + (var7 - 7) / 2;
               nZ var10 = this.p.computeIfAbsent(var2, var0 -> new nZ(Float.intBitsToFloat(1098907648)));
               if (var2.active()) {
                  var15 = (
                           ((-1516983028) - 834497578) * (1277006293)
                              ^ 373823129
                        )
                        / 15
                     + -563206362;
               } else {
                  var15 = -1332281549;
                  var15 = jl.n(var15, 1582858839);
               }

               float var10001;
               switch (var15) {
                  case -660256841:
                     var10001 = Float.intBitsToFloat(0);
                     var15 = (-1202994406 + (-743897568)) * -79050851
                           - 928986427
                        ^ 1344711010;
                     break;
                  case -660256840:
                     fH.j(
                        2,
                        2,
                        2,
                        -1,
                        8,
                        1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("11q2ihncl9ng6", 32) ^ 5827748687007505926L)
                     );
                     lr.a();
                     return;
                  case -660256839:
                  default:
                     var10001 = Float.intBitsToFloat(1065353216);
                     var15 = -1202994406;
                     var15 = jl.o(var15, -1608950280);
               }

               int var12;
               int var13;

               var15 = switch (var15) {
                  case 1972428852 -> throw null;
                  default -> {
                     float var11 = var10.a(var10001);
                     GuiDraw.toggle(
                        var1,
                        var8,
                        var9,
                        12,
                        7,
                        var11,
                        this.o,
                        Float.intBitsToFloat(1065353216)
                     );
                     var12 = var8 + 12 + (4);
                     var13 = var5 + (var7 - UiFont.lineHeight()) / 2;
                     if (!var2.active()) {
                        yield Math.max(
                              (-1117175767 + 562934448 + (-1208025918))
                                 / (10),
                              776693895
                           )
                           - -1585268629;
                     } else {
                        var15 = -171009937;
                        yield jl.p(var15, 1100748887);
                     }
                  }
               };

               while (true) {
                  int var10000;
                  switch (var15) {
                     case -1933004774:
                        var10000 = this.o.textMuted();
                        var15 = 1697611288;
                        var15 = jl.s(var15, 1995630872);
                        break;
                     case -1933004773:
                        throw null;
                     case -1933004772:
                     default:
                        if (var3) {
                           var15 = -171009937;
                           var15 = jl.r(var15, 2058911798);
                        } else {
                           var15 = -585015143;
                           var15 = jl.q(var15, 59757966);
                        }
                        continue;
                     case -1933004771:
                        var10000 = this.o.text();
                        var15 = (Math.max(1697611288, -1751029584) + (-808503290))
                              * -204923473
                           + -213291363;
                  }

                  switch (var15) {
                     case 2140623646:
                        throw null;
                     case 2140623647:
                     default:
                        int var14 = var10000;
                        UiFont.draw(var1, var2.name(), var12, var13, var14, (boolean)(0));
                        return;
                  }
               }
            case -1927220856:
               return;
            case -1927220855:
               this.g(var1, var4, var5, var6, var7);
               this.h(var1, var4, var5, var7);
               var15 = 934670093 - 712057811 + 628590385 + 1516543772;
         }
      }
   }

}
