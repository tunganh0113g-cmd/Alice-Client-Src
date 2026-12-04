package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NameProtectionBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.DrawContext;

public final class fz extends Widget {
   private static final int a = 14;
   private static final int b = 8;
   private static final int c = 20;
   private static final int d = 11;
   private static final int e = 5;
   private final String f;
   private final BooleanSupplier g;
   private final Runnable h;
   private final nZ i = new nZ(Float.intBitsToFloat(1096810496));
   private final nZ j = new nZ(Float.intBitsToFloat(1098907648));
   private boolean k;
public fz(String var1, BooleanSupplier var2, Runnable var3) {
      this.f = Objects.requireNonNull(var1, "label");
      this.g = Objects.requireNonNull(var2, "checked");
      this.h = Objects.requireNonNull(var3, "onToggle");
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var12 = 1446168503;
      var12 = bT.x(var12, 1681042304);

      while (true) {
         switch (var12) {
            case 355851045:
               ev.c((boolean)((int)1389009567L ^ true), 31);
               var12 = 12422178 / (8) + 102383497;
               break;
            case 355851046:
            default:
               nZ var10000 = this.i;
               if (this.isHovered(var2, var3)) {
                  var12 = -1382037659;
                  var12 = bT.f(var12, -1751248818);
               } else {
                  var12 = Math.max(-937698972, 1685512693) * 2059018755
                     - (1279196446);
               }

               float var10001;
               switch (var12) {
                  case -1725287744:
                     throw null;
                  case -1725287743:
                     var10001 = Float.intBitsToFloat(0);
                     var12 = 855647751;
                     var12 = bT.h(var12, 74486664);
                     break;
                  case -1725287742:
                  default:
                     var10001 = Float.intBitsToFloat(1065353216);
                     var12 = 855647751;
                     var12 = bT.g(var12, -758523626);
               }

               float var5;
               switch (var12) {
                  case 1862425077:
                     return;
                  case 1862425078:
                  default:
                     var5 = var10000.a(var10001);
                     if (var5 > Float.intBitsToFloat(0)) {
                        var12 = -866489868;
                        var12 = bT.j(var12, -1950920564);
                     } else {
                        var12 = -366378649;
                        var12 = bT.i(var12, 1070113414);
                     }
               }

               while (true) {
                  switch (var12) {
                     case -732913801:
                        var10000 = this.j;
                        if (this.g.getAsBoolean()) {
                           var12 = -2022346627;
                           var12 = bT.m(var12, -1483310783);
                        } else {
                           var12 = -854509311;
                           var12 = bT.l(var12, -207897058);
                        }

                        switch (var12) {
                           case -43366475:
                              bB.e(5);
                              py.B(1, 2);
                           case -43366474:
                           default:
                              var10001 = Float.intBitsToFloat(1065353216);
                              var12 = -575095;
                              var12 = bT.n(var12, 4391582);
                              break;
                           case -43366473:
                              var10001 = Float.intBitsToFloat(0);
                              var12 = -575095;
                              var12 = bT.o(var12, 507226232);
                        }

                        float var6;
                        int var7;
                        switch (var12) {
                           case -981081222:
                              jg.a(
                                 (boolean)((int)-1518963425L ^ true),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9mkfan706d3dn", 32) ^ -6579219497093788233L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c4j0rics7mnsn", 32) ^ -9073315555146244201L)
                              );
                              NameProtectionBridge.isActive();
                           case -981081223:
                           default:
                              var6 = var10000.a(var10001);
                              if (var4.largeControls()) {
                                 var12 = (497733783 - 1561910398) * 1922331809 - (306696589);
                              } else {
                                 var12 = 2019687553;
                                 var12 = bT.p(var12, -949467258);
                              }

                              int var49;
                              switch (var12) {
                                 case 1821509162:
                                    var49 = 14;
                                    var12 = -957473068 - (1675736310) + -1895141321;
                                    break;
                                 case 1821509163:
                                    tm.t(2, -1, 1000);
                                    mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("6tpe2t4jkc47j", 32) ^ -3380581638629617421L));
                                    return;
                                 case 1821509164:
                                 default:
                                    var49 = 20;
                                    var12 = -957473068;
                                    var12 = bT.q(var12, 69098517);
                              }

                              switch (var12) {
                                 case -233383402:
                                    kF.o(0, -1);
                                    rp.l(
                                       (boolean)((int)297404221L ^ true),
                                       (boolean)((int)1867826010L ^ true),
                                       (boolean)((int)1979076869L ^ true),
                                       (boolean)((int)606048789L ^ true),
                                       true,
                                       (boolean)((int)-15018113L ^ true),
                                       (boolean)((int)836084764L ^ true),
                                       (boolean)(0),
                                       (boolean)(0),
                                       (boolean)((int)1315715657L ^ true),
                                       (boolean)((int)-652770840L ^ true),
                                       (boolean)((int)125524304L ^ true),
                                       (boolean)((int)-977924715L ^ true)
                                    );
                                 case -233383403:
                                 default:
                                    var7 = var49;
                                    if (var4.largeControls()) {
                                       var12 = Math.max(
                                                (-333531523 + 647934186) / (8),
                                                -348209778
                                             )
                                             * (1936805681)
                                          - (1939744729);
                                    } else {
                                       var12 = Math.max(676577196, -504960878) + 1029637542;
                                    }
                              }
                        }

                        label141:
                        while (true) {
                           switch (var12) {
                              case 1706214737:
                                 nQ.f(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8eopgnfhm361p", 32) ^ -8691049272363083719L),
                                    0,
                                    -5,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4rs9m1j234g1n", 32) ^ -8232239215397421001L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5bisapq1rfjva", 32) ^ 7654864611224047594L)
                                 );
                                 my.u(
                                    2,
                                    2,
                                    -1,
                                    2,
                                    256,
                                    -5,
                                    -5
                                 );
                                 var12 = Math.max(129889280, -2038313344) * (1421270933)
                                    ^ -1057415698
                                    ^ 1441107932;
                                 break;
                              case 1706214738:
                                 var50 = 8;
                                 var12 = Math.max(-1172328262, 1884256004) + 689303574
                                    ^ 934058649;
                                 break label141;
                              case 1706214739:
                              default:
                                 var50 = 11;
                                 var12 = Math.max(-1172328262, 1884256004) + 689303574
                                    ^ 934058649;
                                 break label141;
                           }
                        }

                        switch (var12) {
                           case -1362494077:
                           default:
                              int var8 = var50;
                              int var9 = this.y + (this.height - var8) / (2);
                              int var53 = this.x;
                              if (var4.largeControls()) {
                                 var12 = 1731902612;
                                 var12 = bT.s(var12, -1652260578);
                              } else {
                                 var12 = 438737961;
                                 var12 = bT.r(var12, 1985937292);
                              }

                              int var10002;
                              switch (var12) {
                                 case -1295159129:
                                    return;
                                 case -1295159128:
                                    var10002 = 0;
                                    var12 = 1564572343;
                                    var12 = bT.t(var12, 1558628355);
                                    break;
                                 case -1295159127:
                                 default:
                                    var10002 = 1;
                                    var12 = Math.max(
                                          (1564572343) / 3 + 1554190273,
                                          -834656697
                                       )
                                       + (1249178187);
                              }

                              switch (var12) {
                                 case -970074722:
                                 default:
                                    GuiDraw.toggle(var1, var53 + var10002, var9, var7, var8, var6, var4, Float.intBitsToFloat(1065353216));
                                    int var51 = this.x + var7 + 5;
                                    if (var4.largeControls()) {
                                       var12 = 31806302
                                          + 879092567
                                          - (216775706);
                                    } else {
                                       var12 = -802552590;
                                       var12 = bT.u(var12, 847333396);
                                    }

                                    int var54;
                                    switch (var12) {
                                       case 694123162:
                                          return;
                                       case 694123163:
                                       default:
                                          var54 = 3;
                                          var12 = -829836501 * -1349524789
                                             + (1675275839)
                                             - (2091131040)
                                             - -323332178;
                                          break;
                                       case 694123164:
                                          var54 = 0;
                                          var12 = (-829836501) * -1349524789
                                             + 1675275839
                                             - (2091131040)
                                             - -323332178;
                                    }

                                    while (true) {
                                       switch (var12) {
                                          case -874627319:
                                             kM.q(Long.parseUnsignedLong("51b56psf5oiqe", 32) ^ 5813204627526273860L);
                                             var12 = (761229586) * (159355387)
                                                - (1926729107)
                                                - -1880672786;
                                             break;
                                          case -874627318:
                                          default:
                                             int var10 = var51 + var54;
                                             String var11 = GuiDraw.ellipsize(
                                                this.f, Math.max(0, this.width - (var10 - this.x) - (2))
                                             );
                                             if (!var11.equals(this.f)) {
                                                var12 = 292459618;
                                                var12 = bT.v(var12, -513346692);
                                             } else {
                                                var12 = Math.max(564812716, 1345454644)
                                                   + 1640941948
                                                   - (-400524873);
                                             }

                                             int var55;
                                             switch (var12) {
                                                case -908045833:
                                                   ci.p(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("3vqs630f49qp0", 32) ^ 7747262516357920L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("d6h2b5f8id9ii", 32) ^ 7832968303468783186L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("1o0ibgas5tb69", 32) ^ 6629944626253835465L),
                                                      Float.intBitsToFloat(-1082130432),
                                                      Float.intBitsToFloat(-1082130432),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("69s9a0legqf2u", 32) ^ -2665803301902271394L)
                                                   );
                                                   oX.e(256);
                                                   return;
                                                case -908045832:
                                                default:
                                                   var55 = 1;
                                                   var12 = Math.max(
                                                         (1635422587 + -327244372) * (-2139862923),
                                                         417594698
                                                      )
                                                      + -158791691;
                                                   break;
                                                case -908045831:
                                                   var55 = 0;
                                                   var12 = 1635422587;
                                                   var12 = bT.w(var12, 1473723537);
                                             }

                                             switch (var12) {
                                                case 782120136:
                                                default:
                                                   this.k = (boolean)var55;
                                                   UiFont.draw(
                                                      var1,
                                                      var11,
                                                      var10,
                                                      this.y
                                                         + (this.height - UiFont.lineHeight()) / 2
                                                         + 1,
                                                      var4.text(),
                                                      (boolean)(0)
                                                   );
                                                   return;
                                                case 782120137:
                                                   throw null;
                                             }
                                       }
                                    }
                                 case -970074721:
                                    VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
                                    return;
                              }
                           case -1362494076:
                              return;
                        }
                     case -732913800:
                        ow.a();
                        var12 = 572187838;
                        var12 = bT.e(var12, 737111843);
                        break;
                     case -732913799:
                     default:
                        GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var4.controlRadius(), GuiDraw.fade(var4.rowHover(), var5));
                        var12 = -366378649;
                        var12 = bT.k(var12, -54383636);
                  }
               }
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var6 = 1026817409;
      var6 = bT.z(var6, -801461526);

      while (true) {
         switch (var6) {
            case 1357234430:
               return (boolean)((int)-1986753986L ^ true);
            case 1357234431:
               this.h.run();
               return (boolean)((int)-1275880908L ^ true);
            case 1357234432:
            default:
               if (var5 == 0) {
                  var6 = 1344873463 / 3 - -908943279;
               } else {
                  var6 = (Math.max(-564015225, -715688855) ^ -488384778)
                     + -83395885
                     + (1196363844)
                     + (-770892682);
               }
               break;
            case 1357234433:
               if (!this.isHovered(var1, var3)) {
                  var6 = -564015225;
                  var6 = bT.y(var6, -1348535618);
               } else {
                  var6 = 1017018107 / (5)
                     + (685884562)
                     - 1209228428
                     - 1742130375
                     - 875662245;
               }
               break;
            case 1357234434:
               throw null;
         }
      }
   }

   @Override
   public String tooltip(double var1, double var3) {
      int var5 = -1825498332;
      var5 = bT.d(var5, 1914767012);

      String var10000;
      label29:
      while (true) {
         switch (var5) {
            case -1918896501:
               if (this.isHovered(var1, var3)) {
                  var5 = 1044654811;
                  var5 = bT.b(var5, 858410789);
               } else {
                  var5 = (1090013260) * -123880903 + 1716546274 - (1479471763)
                     ^ 1829978039;
               }
               break;
            case -1918896500:
               var10000 = null;
               var5 = ((-2018231921) / (5) ^ 136824274) - 583100632;
               break label29;
            case -1918896499:
               mD.a(Float.intBitsToFloat(-1082130432));
               var5 = -456981577 / (14) - (-369388142);
               break;
            case -1918896498:
            default:
               if (this.k) {
                  var5 = -284271394;
                  var5 = bT.a(var5, 474261089);
               } else {
                  var5 = 1090013260 * (-123880903) + (1716546274) - (1479471763)
                     ^ 1829978039;
               }
               break;
            case -1918896497:
               var10000 = this.f;
               var5 = -2018231921;
               var5 = bT.c(var5, -1982099667);
               break label29;
         }
      }

      while (true) {
         switch (var5) {
            case -854215511:
               lo.k(0, 2);
               iQ.o(
                  (boolean)((int)697924298L ^ true),
                  1,
                  (boolean)((int)1228482478L ^ true),
                  4,
                  0
               );
               var5 = 778971589 * 1433656297 - -1099578717 + (1228720597);
               break;
            case -854215510:
            default:
               return var10000;
         }
      }
   }

}
