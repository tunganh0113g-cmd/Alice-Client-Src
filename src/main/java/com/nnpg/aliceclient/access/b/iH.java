package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.GameTimerBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Projection;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.joml.Matrix3x2fStack;

public final class iH {
   private static final int a = 12;
   private static final float b = 0.75F;
   private static final int c = 3;
   private static final int d = 4;
   private static final int e = 5;
   private static final int f = 3;
   private static final int g = 14;
   private static final int h = 8;
   private static final int i = 6;
   private static final int j = 14;
   private static final int k = 40;
   private static final float l = 0.1F;
   private static final float m = 0.045F;
   private static final int n = 5;
   private static final int o = 3;
   private static final int p = 6;
   private static final int q = 4;
   private static final int r = 12;
   private static final float s = 0.6F;
   private static final float t = 0.04F;
   private static final float u = 0.96F;
   private static final float v = 14.0F;
   private static final float w = 16.0F;
   private final Category x;
   private final Map<AttachmentScope.Reference<Module>, aZ> y = new HashMap<>();
   private final Map<AttachmentScope.Reference<Module>, String> z = new HashMap<>();
   private List<AttachmentScope.Reference<Module>> A = List.of();
   private int B;
   private int C;
   private boolean D;
   private int E = 1;
   private int F;
   private int G;
   private int H;
   private boolean I;
   private float J = Float.intBitsToFloat(1065353216);
public iH(Category var1) {
      this.x = Objects.requireNonNull(var1, "category");
   }

   public Category a() {
      return this.x;
   }

   public String b() {
      return this.x.name;
   }

   public int c() {
      return this.B;
   }

   public int d() {
      return this.C;
   }

   public int e() {
      return this.H;
   }

   public void f(int var1) {
      this.H = Math.max(0, var1);
   }

   public List<Module> g() {
      int var5 = -831162192;
      var5 = fq.bf(var5, -739878905);
      switch (var5) {
         case -793134092:
            lG.a();
         case -793134093:
         default:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.A.iterator();
            var5 = 153403409;
            var5 = fq.bc(var5, -978520835);

            label36:
            while (true) {
               Module var4;
               switch (var5) {
                  case -1698440845:
                     AttachmentScope.Reference var3 = (AttachmentScope.Reference)var2.next();
                     var4 = (Module)var3.get();
                     if (var4 != null) {
                        var5 = 1776995953;
                        var5 = fq.bd(var5, 488234022);
                     } else {
                        var5 = (-181527813 + 1215574404 ^ 890601147)
                              / (7)
                           ^ 1113581240;
                     }
                     break;
                  case -1698440844:
                     bY.j(Double.longBitsToDouble(Long.parseUnsignedLong("6b0qvrqoqsp2r", 32) ^ 6513154896176243803L));
                     gC.b(10);
                  case -1698440842:
                  default:
                     if (var2.hasNext()) {
                        var5 = Math.max(
                              Math.max((1801862536) + (1180204645), 302045532),
                              1811703192
                           )
                           ^ -247481109;
                     } else {
                        var5 = Math.max((796532157) * -1318858691, 2124509096)
                              * 160911761
                           ^ 186629981;
                     }
                     continue;
                  case -1698440843:
                     return List.copyOf(var1);
               }

               while (true) {
                  switch (var5) {
                     case 1130453156:
                        var5 = Math.max(153403409, -2106309481) - -550103156
                           ^ -1288867341;
                        continue label36;
                     case 1130453157:
                        nY.h();
                        sZ.v();
                     case 1130453155:
                     default:
                        var1.add(var4);
                        var5 = -181527813;
                        var5 = fq.be(var5, 1633006903);
                  }
               }
            }
      }
   }

   public String h(Module var1) {
      int var2 = -1385701529;
      var2 = fq.l(var2, -647523449);

      while (true) {
         String var10000;
         switch (var2) {
            case -1493210477:
               var10000 = null;
               var2 = 895427290 + (-1365215768) ^ 1806451080;
               break;
            case -1493210476:
               var10000 = this.z.get(var1.attachmentReference());
               var2 = 895427290 + -1365215768 ^ 1806451080;
               break;
            case -1493210475:
            default:
               if (var1 == null) {
                  var2 = 19281521;
                  var2 = fq.k(var2, 1668659853);
               } else {
                  var2 = -1308164252;
                  var2 = fq.j(var2, -1789270914);
               }
               continue;
            case -1493210474:
               iu.q(Double.longBitsToDouble(Long.parseUnsignedLong("1q2bn19us5qp8", 32) ^ 2515672753806437160L));
               return "true";
         }

         while (true) {
            switch (var2) {
               case -2007770806:
               default:
                  return var10000;
               case -2007770805:
                  jI.l((boolean)(1), (boolean)((int)1760921891L ^ true), 0);
                  XrayBridge.quadAlpha(Float.intBitsToFloat(-1090519040));
                  var2 = -260804002;
                  var2 = fq.i(var2, -136666054);
            }
         }
      }
   }

   public void i(hd var1, List<Module> var2, int var3, int var4) {
      this.j(var1, var2, var3, var4, dA.w(var4));
   }

   public void j(hd var1, List<Module> var2, int var3, int var4, int var5) {
      int var9 = (
            (1833601575) + -1423067034 - (2082386587) - (1922669825)
               ^ 1125693800
         )
         + (-1299295404);
      switch (var9) {
         case 490053357:
         default:
            this.B = var1.a();
            this.C = var1.b();
            this.D = var1.c();
            ArrayList var6 = new ArrayList(var2.size());
            Iterator var7 = var2.iterator();
            var9 = 2081192241;
            var9 = fq.bF(var9, -469675448);

            while (true) {
               switch (var9) {
                  case 340209027:
                     this.A = List.copyOf(var6);
                     this.z.clear();
                     int[] var10 = ai.c(this.C, this.D, this.A.size(), var3, var4, var5, this.H);
                     if (var10 != null) {
                        var9 = -221170993;
                        var9 = fq.bI(var9, -2002753316);
                     } else {
                        var9 = -411787364;
                        var9 = fq.bH(var9, 1642614422);
                     }

                     label101:
                     while (true) {
                        int var11;
                        iH var10000;
                        switch (var9) {
                           case 912952212:
                              return;
                           case 912952213:
                              this.E = Math.max(1, var3);
                              this.F = dA.x(this.A.size(), this.E);
                              var11 = Math.min(var5, dA.w(var4));
                              var10000 = this;
                              if (this.D) {
                                 var9 = -406187648;
                                 var9 = fq.bL(var9, -2139677919);
                              } else {
                                 var9 = 1076023201;
                                 var9 = fq.bK(var9, -1380778141);
                              }
                              break;
                           case 912952215:
                              az.i(
                                 3,
                                 2,
                                 64,
                                 0,
                                 -3
                              );
                           case 912952214:
                           default:
                              this.E = var10[0];
                              this.F = var10[1];
                              this.G = var10[2];
                              if (var10[3] != 0) {
                                 var9 = Math.max(
                                       330372565 - (1297609147),
                                       -1603017464
                                    )
                                    + (-1990648882)
                                    + (-1058801076);
                              } else {
                                 var9 = 726789811;
                                 var9 = fq.bJ(var9, 546483021);
                              }

                              int var10001;
                              switch (var9) {
                                 case 278280755:
                                    throw null;
                                 case 278280756:
                                 default:
                                    var10001 = 1;
                                    var9 = Math.max(-521867423, 474456186) * 1752970221
                                       + 268883700
                                       + (1162793445);
                                    break;
                                 case 278280757:
                                    var10001 = 0;
                                    var9 = Math.max(-521867423, 474456186) * (1752970221)
                                       + (268883700)
                                       + (1162793445);
                              }

                              switch (var9) {
                                 case 330663882:
                                    cw.f(
                                       8,
                                       1000,
                                       1,
                                       0,
                                       0,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4ppukqfk0iqu2", 32) ^ -930040791432598590L),
                                       -1
                                    );
                                    uw.e(
                                       Float.intBitsToFloat(1120403456),
                                       Float.intBitsToFloat(0),
                                       Float.intBitsToFloat(0),
                                       Float.intBitsToFloat(1065353216),
                                       Float.intBitsToFloat(1073741824),
                                       Float.intBitsToFloat(-1073741824)
                                    );
                                 case 330663883:
                                 default:
                                    this.I = (boolean)var10001;
                                    this.H = var10[4];
                                    var9 = Math.max(575669972 ^ 1997190335, -517639909)
                                          / (16)
                                       ^ 859775154;
                                    continue;
                              }
                        }

                        label99:
                        while (true) {
                           int var36;
                           switch (var9) {
                              case -907313954:
                                 R.ae(10.0, Double.longBitsToDouble(Long.parseUnsignedLong("bi4l12psqb6ir", 32) ^ -483115417109947813L));
                                 gn.j(11);
                                 var9 = 116432782;
                                 var9 = fq.bD(var9, 1591843530);
                                 continue;
                              case -907313953:
                              default:
                                 var36 = 0;
                                 var9 = 2143882830;
                                 var9 = fq.bM(var9, 1421463737);
                                 break;
                              case -907313952:
                                 if (this.F > this.G) {
                                    var9 = (
                                          1994126653 / 5
                                             ^ 1615881276
                                             ^ -1884411297
                                       )
                                       - (777018416);
                                 } else {
                                    var9 = -1568352642;
                                    var9 = fq.bS(var9, 1778755795);
                                 }
                                 continue;
                              case -907313951:
                                 var36 = 1;
                                 var9 = -895722614
                                    + 147639426
                                    - -247708578
                                    - (662022989);
                                 break;
                              case -907313950:
                                 var36 = Math.max(0, Math.min(this.F, var11 - this.A()));
                                 var9 = 2143882830;
                                 var9 = fq.bN(var9, 1584586659);
                                 break;
                              case -907313949:
                                 var36 = 0;
                                 var9 = 928473737;
                                 var9 = fq.bT(var9, 1469716304);
                           }

                           switch (var9) {
                              case -1162397600:
                                 return;
                              case -1162397599:
                                 var10000.I = (boolean)var36;
                                 this.H = dA.z(this.H, this.F, this.G);
                                 var9 = Math.max(575669972 ^ 1997190335, -517639909)
                                       / (16)
                                    ^ 859775154;
                                 continue label101;
                              case -1162397598:
                              default:
                                 var10000.G = var36;
                                 if (this.G < this.F) {
                                    var9 = 1239902864;
                                    var9 = fq.bP(var9, -1085139842);
                                 } else {
                                    var9 = 1656449005;
                                    var9 = fq.bO(var9, -1691180574);
                                 }
                           }

                           while (true) {
                              switch (var9) {
                                 case 1800768404:
                                    var10000 = this;
                                    if (!this.D) {
                                       var9 = 747786603;
                                       var9 = fq.bR(var9, 28642528);
                                    } else {
                                       var9 = -1568352642;
                                       var9 = fq.bQ(var9, -660367849);
                                    }
                                    continue label99;
                                 case 1800768405:
                                 default:
                                    if (this.G >= this.E) {
                                       var9 = (
                                             1128196633 - 112773321
                                                ^ -33471736
                                          )
                                          - (-49644623)
                                          + -1512528656;
                                    } else {
                                       var9 = Math.max(
                                                Math.max((1656449005) + 554253777, -379114537),
                                                532246407
                                             )
                                             * 715376119
                                          + -207418029;
                                    }
                                    break;
                                 case 1800768406:
                                    mC.d(10.0, 1);
                                    lw.d(2);
                                    var9 = -1902050947;
                                    var9 = fq.bE(var9, -2039761022);
                                    break;
                                 case 1800768407:
                                    this.G = this.G - this.G % this.E;
                                    var9 = Math.max(
                                             Math.max(1656449005 + (554253777), -379114537),
                                             532246407
                                          )
                                          * 715376119
                                       + -207418029;
                              }
                           }
                        }
                     }
                  case 340209028:
                     Module var8 = (Module)var7.next();
                     var6.add(var8.attachmentReference());
                     var9 = 2081192241 * (19113119) - 88006805 ^ -762190497;
                     break;
                  case 340209029:
                  default:
                     if (var7.hasNext()) {
                        var9 = ((863630433) - 1472092279 ^ 2015088084)
                           + -1724040050
                           + -680944968;
                     } else {
                        var9 = -1051899036;
                        var9 = fq.bG(var9, 1162922813);
                     }
                     break;
                  case 340209030:
                     dk.e();
                     return;
               }
            }
         case 490053358:
      }
   }

   public int k() {
      return dA.A(this.D, this.G);
   }

   public void l(int var1) {
      this.H = ai.p(this.H + var1, this.F, this.G);
   }

   public boolean m(double var1, double var3) {
      int var6 = -1626270711;
      var6 = fq.ce(var6, -777197948);
      Boolean var5;
      switch (var6) {
         case 866697483:
            return (boolean)(0);
         case 866697484:
         default:
            var5 = ai.e(var1, var3, this.B, this.C);
            if (var5 != null) {
               var6 = -1795895122;
               var6 = fq.bX(var6, 986729198);
            } else {
               var6 = -862029154;
               var6 = fq.bW(var6, -1682262094);
            }
      }

      while (true) {
         int var10000;
         switch (var6) {
            case -725956168:
               if (var1 < this.B + (128)) {
                  var6 = 1402809614 + (1146155645) - -1675049857 - 655003985;
               } else {
                  var6 = 1201686167;
                  var6 = fq.bY(var6, 1059642973);
               }
               continue;
            case -725956167:
               if (var1 >= this.B) {
                  var6 = -1978630593 + (-647284858) + (1899959283);
               } else {
                  var6 = Math.max(
                        Math.max(
                           Math.max(1201686167 + (1133390113), -301856014),
                           -261796267
                        ),
                        -1378126369
                     )
                     + (-464159896);
               }
               continue;
            case -725956166:
            default:
               return var5;
            case -725956165:
               if (var3 >= this.C) {
                  var6 = 875423592;
                  var6 = fq.ca(var6, -1350330603);
               } else {
                  var6 = 1201686167;
                  var6 = fq.bZ(var6, 1601070006);
               }
               continue;
            case -725956164:
               if (var3 < this.C + (25)) {
                  var6 = 979860428;
                  var6 = fq.cb(var6, 224359518);
               } else {
                  var6 = Math.max(
                        Math.max(
                           Math.max((1201686167) + 1133390113, -301856014),
                           -261796267
                        ),
                        -1378126369
                     )
                     + -464159896;
               }
               continue;
            case -725956163:
               var10000 = 0;
               var6 = -269371491;
               var6 = fq.cd(var6, 1524308402);
               break;
            case -725956162:
               var10000 = 1;
               var6 = -269371491;
               var6 = fq.cc(var6, 865740423);
               break;
            case -725956161:
               kM.o(Long.parseUnsignedLong("8agg0nraiuse5", 32) ^ -8844505898581790265L, -1);
               kF.e(Float.intBitsToFloat(1120403456), Float.intBitsToFloat(-1082130432), 2);
               var6 = (715265339 * (961493575) ^ -872071037) * -544159855
                  + 156110106;
               continue;
         }

         switch (var6) {
            case 1285916379:
            default:
               return (boolean)var10000;
            case 1285916380:
               dq.j(16, 0, -1);
               ja.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bn12r6p5r1jc0", 32) ^ -8902390274648388224L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("715advlfmk71n", 32) ^ 3516271159692368951L)
               );
               return cF.a();
         }
      }
   }

   public boolean n(double var1, double var3) {
      int var6 = -894619975;
      var6 = fq.r(var6, 104019176);
      Boolean var5;

      var6 = switch (var6) {
         case 1417534941 -> throw null;
         default -> {
            var5 = ai.f(var1, var3, this.B, this.C, this.G);
            if (var5 != null) {
               yield (
                     Math.max((-311631647) / 13, 1749920679)
                        ^ -180712341
                  )
                  + -1950828205;
            } else {
               yield 1002201454 + -311197773;
            }
         }
      };

      while (true) {
         int var10000;
         switch (var6) {
            case 691003679:
            default:
               return var5;
            case 691003680:
               if (var1 >= this.B) {
                  var6 = (
                        Math.max((-291705554) * -167835573 / (9), -28439026)
                           ^ 2129307648
                     )
                     - (1399660381);
               } else {
                  var6 = -1369542484;
                  var6 = fq.n(var6, -947798287);
               }
               continue;
            case 691003681:
               if (this.G > 0) {
                  var6 = ((-508365835) - (-1553072056)) / (11)
                     - -596030388;
               } else {
                  var6 = -1369542484;
                  var6 = fq.m(var6, 1007258550);
               }
               continue;
            case 691003682:
               if (var1 < this.B + 128) {
                  var6 = 1321394890 * -619587929 - (-17765216);
               } else {
                  var6 = -1369542484 * (2114914977) / 12
                     - -921261282
                     - (-1831351740)
                     + -1921622141;
               }
               continue;
            case 691003683:
               var10000 = 1;
               var6 = 1453102860;
               var6 = fq.q(var6, 1006094241);
               break;
            case 691003685:
               var10000 = 0;
               var6 = Math.max((1453102860) * 1171969745, -140636523) - 974227891
                  ^ 275981638;
               break;
            case 691003686:
               if (var3 >= this.A()) {
                  var6 = 1464725955 - (1845225452) + (-1551819247)
                     ^ 1234254848
                     ^ -328336692;
               } else {
                  var6 = -1369542484;
                  var6 = fq.o(var6, 157097555);
               }
               continue;
            case 691003687:
               vE.d(
                  -1,
                  -1,
                  1,
                  -6,
                  0
               );
            case 691003684:
               if (var3 < this.A() + this.G) {
                  var6 = 1328457961 + (-1150260343) ^ 598799697;
               } else {
                  var6 = -1369542484;
                  var6 = fq.p(var6, 1269200885);
               }
               continue;
         }

         switch (var6) {
            case 775088736:
               rj.d(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(1120403456),
                  14,
                  Float.intBitsToFloat(0),
                  0
               );
               ai.j(
                  -1,
                  1000,
                  1,
                  -1,
                  -1
               );
            case 775088735:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean o(double var1, double var3) {
      int var6 = (915303773 / (8) ^ 1709869795) / (2)
         - 821397420;

      while (true) {
         switch (var6) {
            case 11017208:
            default:
               Boolean var5 = ai.g(var1, var3, this.B, this.C, this.G);
               if (var5 != null) {
                  var6 = Math.max(
                        (Math.max(1654770905, 1371456664) + (-2023512819))
                           / (8),
                        1700804021
                     )
                     - (638612983);
               } else {
                  var6 = 900690279;
                  var6 = fq.e(var6, 1308724714);
               }

               while (true) {
                  int var10000;
                  switch (var6) {
                     case 1062191033:
                        var10000 = 1;
                        var6 = 2050842269;
                        var6 = fq.h(var6, -1479540809);
                        break;
                     case 1062191034:
                        if (!this.m(var1, var3)) {
                           var6 = 1203135916;
                           var6 = fq.f(var6, 2054155450);
                        } else {
                           var6 = (
                                    (553259968) + (399389708) + 43817956
                                       ^ -1477924505
                                 )
                                 * (-1166676973)
                              + -509280828;
                        }
                        continue;
                     case 1062191035:
                        var10000 = 0;
                        var6 = Math.max(2050842269 * -1518378639, -1851504791)
                           + (-407905796)
                           - 311803212;
                        break;
                     case 1062191036:
                        if (this.n(var1, var3)) {
                           var6 = 553259968;
                           var6 = fq.g(var6, -1934837245);
                        } else {
                           var6 = Math.max(
                                 (-220740091) / 3
                                    - (-966002826)
                                    - -901354665,
                                 -951282106
                              )
                              ^ 1436901518;
                        }
                        continue;
                     case 1062191037:
                        throw null;
                     case 1062191038:
                     default:
                        return var5;
                  }

                  switch (var6) {
                     case 736976125:
                     default:
                        return (boolean)var10000;
                     case 736976126:
                        bt.f(2, 1, Float.intBitsToFloat(1092616192));
                        return (boolean)((int)-211906797L ^ true);
                  }
               }
            case 11017209:
               lo.z(-8, 1000);
               ar.f(
                  Long.parseUnsignedLong("1stcg0at7uq5s", 32) ^ 2194818734806231229L,
                  Long.parseUnsignedLong("d9bbp6t2k50vn", 32) ^ -3121705688405736521L,
                  (boolean)(1),
                  (boolean)((int)562403361L ^ true)
               );
               var6 = Math.max(1639299456, -303468022)
                  + (-1979119963)
                  + 926464905;
         }
      }
   }

   public Module p(double var1, double var3) {
      int var7 = (-314880294) - (245212584) ^ -473719187;

      while (true) {
         switch (var7) {
            case 1029584734:
               cg.l(
                  10,
                  Double.longBitsToDouble(Long.parseUnsignedLong("e361o09s7kofa", 32) ^ -6808255153414970902L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("be7a63hgo1njm", 32) ^ -5251964502735266186L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("l7br3hsgebt9", 32) ^ -5373503418163318871L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7l2kj3p1vt6uq", 32) ^ -4216896342879986726L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5c9bmmkdqn1bh", 32) ^ 7626132064247186801L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3rlos65dau5f0", 32) ^ -145491564659010080L)
               );
               var7 = -1377905005;
               var7 = fq.aT(var7, 90689459);
               break;
            case 1029584735:
            default:
               Integer var5 = ai.h(var1, var3, this.B, this.C, this.G, this.H, this.E, this.A.size());
               if (var5 != null) {
                  var7 = 1893532084;
                  var7 = fq.aV(var7, 628575416);
               } else {
                  var7 = Math.max(-333661113, 779140890) ^ -1955505906;
               }

               while (true) {
                  Module var21;
                  switch (var7) {
                     case -1526602226:
                        var21 = null;
                        var7 = ((212877825) / 13 - (827065546))
                                 / (3)
                              + 492721603
                           ^ 1255191019;
                        break;
                     case -1526602225:
                     default:
                        if (var5 >= 0) {
                           var7 = -668103347 - (-867807423)
                              ^ -1360603107;
                        } else {
                           var7 = -1460895587;
                           var7 = fq.aW(var7, 381581395);
                        }
                        continue;
                     case -1526602224:
                        return null;
                     case -1526602223:
                        if (var5 < this.A.size()) {
                           var7 = Math.max(
                                 Math.max(-2516871, -980954333) * -47734679 - 1036934199,
                                 1088168007
                              )
                              - -1680197068;
                        } else {
                           var7 = -1460895587;
                           var7 = fq.aX(var7, -1487385611);
                        }
                        continue;
                     case -1526602222:
                        throw null;
                     case -1526602221:
                        var21 = this.A.get(var5).get();
                        var7 = ((212877825) / (13) - 827065546)
                                 / (3)
                              + 492721603
                           ^ 1255191019;
                        break;
                     case -1526602220:
                        if (!this.n(var1, var3)) {
                           var7 = -1111607049;
                           var7 = fq.aZ(var7, -144158839);
                        } else {
                           var7 = 2125745341;
                           var7 = fq.aY(var7, 1471788071);
                        }
                        continue;
                     case -1526602219:
                        int var6 = (int)Math.floor((var3 - this.A() + this.H) / this.E);
                        if (var6 >= 0) {
                           var7 = -73989038 / (7) + 2020707709;
                        } else {
                           var7 = -909769504 / (3)
                              + (560912298)
                              - (1318256625)
                              - 1224228623;
                        }

                        while (true) {
                           switch (var7) {
                              case 2010137845:
                                 var21 = null;
                                 var7 = 659303488;
                                 var7 = fq.bb(var7, 841113499);
                                 break;
                              case 2010137846:
                                 throw null;
                              case 2010137847:
                              default:
                                 if (var6 < this.A.size()) {
                                    var7 = Math.max(-767184181 * (-1926324353), 558590431)
                                             / 4
                                          + -583524663
                                       ^ -1839546952;
                                 } else {
                                    var7 = (-909769504) / (3)
                                       + (560912298)
                                       - (1318256625)
                                       - 1224228623;
                                 }
                                 continue;
                              case 2010137848:
                                 var21 = this.A.get(var6).get();
                                 var7 = 659303488;
                                 var7 = fq.ba(var7, -379161185);
                           }

                           while (true) {
                              switch (var7) {
                                 case 1800321260:
                                    kF.h(14, -1);
                                    var7 = -227057467;
                                    var7 = fq.aU(var7, -456917067);
                                    break;
                                 case 1800321261:
                                 default:
                                    return var21;
                              }
                           }
                        }
                  }

                  switch (var7) {
                     case 1200767629:
                     default:
                        return var21;
                     case 1200767630:
                        aq.c(-1, 13, (boolean)((int)177401750L ^ true));
                        SlotUtils.isMain(10);
                        return AutoTotemContract.module();
                  }
               }
         }
      }
   }

   public void q(DrawContext var1, GuiTheme var2, int var3, int var4) {
      this.r(var1, var2, var3, var4, Float.intBitsToFloat(1065353216));
   }

   public void r(DrawContext var1, GuiTheme var2, int var3, int var4, float var5) {
      int var12 = 1049676583;
      var12 = fq.z(var12, 90209295);

      while (true) {
         switch (var12) {
            case 1793992478:
               throw null;
            case 1793992479:
            default:
               this.J = Math.max(Float.intBitsToFloat(0), Math.min(Float.intBitsToFloat(1065353216), var5));
               if (this.J < Float.intBitsToFloat(1008981770)) {
                  var12 = -1417553975;
                  var12 = fq.s(var12, 2098512411);
               } else {
                  var12 = (847049344) * (1338405637) - (-1049488032);
               }
               break;
            case 1793992480:
               int var6 = this.k();
               if (this.J < Float.intBitsToFloat(1065353216)) {
                  var12 = ((1614874002) - (-611799035))
                           / (7)
                           / (10)
                        - (-1793143709)
                     ^ -215556685;
               } else {
                  var12 = ((-1646527135) / (7) * 1536941205 ^ -1691479005)
                     - (56430124);
               }

               int var10000;
               label56:
               while (true) {
                  switch (var12) {
                     case -1707572008:
                        as.D(6, -1, 16);
                        oh.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6g8po56rpvpb5", 32) ^ 7503903155954902373L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6u2lcm2k4ffs6", 32) ^ 3410259217587093382L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1118n7rhgm9q9", 32) ^ 1190383235373934409L),
                           Float.intBitsToFloat(-1073741824)
                        );
                        var12 = Math.max(-712193660, -1280149184) + -1951148570;
                        break;
                     case -1707572007:
                        var10000 = 0;
                        var12 = -1709974355;
                        var12 = fq.t(var12, -2066098930);
                        break label56;
                     case -1707572006:
                     default:
                        var10000 = 1;
                        var12 = -1709974355 * (649970557) ^ 1021617523;
                        break label56;
                  }
               }

               int var7;
               Matrix3x2fStack var8;
               switch (var12) {
                  case -899210742:
                  default:
                     var7 = var10000;
                     var8 = var1.getMatrices();
                     if (var7 != 0) {
                        var12 = 1680328275;
                        var12 = fq.v(var12, -1718117049);
                     } else {
                        var12 = 37222832;
                        var12 = fq.u(var12, 1185445383);
                     }
                     break;
                  case -899210741:
                     throw null;
               }

               while (true) {
                  switch (var12) {
                     case 1921265799:
                        this.s(var1, var2, var6);
                        this.t(var1, var2, var3, var4, var6);
                        if (this.G > 0) {
                           var12 = 1370953443 / 13
                              + 1815807845;
                        } else {
                           var12 = (13509449) + (-849866715) + (-1537344227);
                        }
                        break;
                     case 1921265800:
                        return;
                     case 1921265801:
                        return;
                     case 1921265802:
                        this.w(var1, var2, var3, var4);
                        var12 = 13509449 + -849866715 + (-1537344227);
                        break;
                     case 1921265803:
                        if (var7 != 0) {
                           var12 = 2135489931 + -214224126;
                        } else {
                           var12 = 12383931;
                           var12 = fq.x(var12, 703762273);
                        }
                        break;
                     case 1921265804:
                     default:
                        float var9 = Float.intBitsToFloat(1064682127) + Float.intBitsToFloat(1025758992) * this.J;
                        float var10 = this.B + Float.intBitsToFloat(1115684864);
                        float var11 = this.C + var6 / Float.intBitsToFloat(1073741824);
                        var8.pushMatrix();
                        var8.translate(var10, var11);
                        var8.scale(var9, var9);
                        var8.translate(-var10, -var11);
                        var12 = 37222832;
                        var12 = fq.w(var12, -1020571473);
                        break;
                     case 1921265805:
                        var8.popMatrix();
                        var12 = 12383931;
                        var12 = fq.y(var12, -489787577);
                  }
               }
            case 1793992481:
               return;
         }
      }
   }

   private void s(DrawContext var1, GuiTheme var2, int var3) {
      int var4 = var2.radius();
      int var5 = 128;
      GuiDraw.shadow(var1, this.B, this.C, var5, var3, var4, Float.intBitsToFloat(1058642330) * this.J);
      GuiDraw.roundedRect(var1, this.B, this.C, var5, var3, var4, this.z(var2.windowBackground()));
      GuiDraw.roundedBorder(var1, this.B, this.C, var5, var3, var4, this.z(var2.border()));
   }

   private void t(DrawContext var1, GuiTheme var2, int var3, int var4, int var5) {
      int var27 = 1829722898;
      var27 = fq.H(var27, -1627243203);
      int var6;
      int var7;
      int var8;
      int var9;
      switch (var27) {
         case -1281682875:
            return;
         case -1281682874:
         default:
            var6 = 25;
            var7 = this.B + 128;
            var8 = Math.max(0, var2.radius() - (1));
            if (var5 <= var6) {
               var27 = 724704381;
               var27 = fq.K(var27, 378790313);
            } else {
               var27 = -1196708734;
               var27 = fq.J(var27, 1288428724);
            }

            int var10000;
            switch (var27) {
               case 432687398:
                  return;
               case 432687399:
                  var10000 = 0;
                  var27 = Math.max(2056446111, -648984773)
                        + 828896817
                        - (-1427440809)
                     ^ 601776091;
                  break;
               case 432687400:
               default:
                  var10000 = 1;
                  var27 = Math.max(2056446111, -648984773) + (828896817) - (-1427440809)
                     ^ 601776091;
            }

            switch (var27) {
               case 584156321:
                  Friends.get();
               case 584156322:
               default:
                  var9 = var10000;
                  if (var9 != 0) {
                     var27 = 1970736689;
                     var27 = fq.M(var27, -603868600);
                  } else {
                     var27 = -1373984158;
                     var27 = fq.L(var27, -858830590);
                  }
            }
      }

      int var96;
      label270:
      while (true) {
         switch (var27) {
            case -316129668:
               nV.c(1000, 0, Long.parseUnsignedLong("1i2i2hhh09cak", 32) ^ 1804327771422634324L);
               ua.l(1.0F);
               var27 = 1346124659;
               var27 = fq.A(var27, 1889309239);
               break;
            case -316129667:
            default:
               var96 = var6 - 2;
               var27 = 109837012;
               var27 = fq.N(var27, -1567851161);
               break label270;
            case -316129666:
               var96 = var6 - 1 + var8;
               var27 = Math.max(109837012, 897259297) * 424005039
                  - -334403384;
               break label270;
         }
      }

      int var10;
      switch (var27) {
         case -1451371578:
            lL.values();
            ar.n(
               2.0F,
               Float.intBitsToFloat(-1082130432),
               (boolean)(0),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1073741824)
            );
            return;
         case -1451371577:
         default:
            var10 = Math.min(var96, var5 - 2);
            float var97 = Float.intBitsToFloat(1027101164);
            if (this.m(var3, var4)) {
               var27 = -2065735447;
               var27 = fq.P(var27, -1047459640);
            } else {
               var27 = -1334372103;
               var27 = fq.O(var27, -194572179);
            }

            float var10001;
            switch (var27) {
               case -258020257:
                  var10001 = Float.intBitsToFloat(0);
                  var27 = -110493498 + -235706805 ^ -2046185196;
                  break;
               case -258020256:
                  throw null;
               case -258020255:
               default:
                  var10001 = Float.intBitsToFloat(1025758986);
                  var27 = 1267549962;
                  var27 = fq.Q(var27, 1475938156);
            }

            switch (var27) {
               case 1834276358:
                  rp.c(
                     (boolean)(1),
                     true,
                     (boolean)((int)320295585L ^ true),
                     1,
                     -4,
                     (boolean)(1),
                     (boolean)((int)-65415652L ^ true)
                  );
                  fe.real();
               case 1834276357:
               default:
                  float var11 = var97 + var10001;
                  GuiDraw.roundedRect(
                     var1,
                     this.B + (1),
                     this.C + 1,
                     var7 - this.B - (2),
                     var10,
                     var8,
                     this.z(GuiDraw.mix(var2.windowBackground() | -16777216, var2.text(), var11))
                  );
                  if (var9 == 0) {
                     var27 = 1858394928;
                     var27 = fq.R(var27, 861412343);
                  } else {
                     var27 = 1030042433 ^ -251989403 ^ 1154787247;
                  }
            }
      }

      while (true) {
         switch (var27) {
            case -1991547255:
            default:
               var1.fill(
                  this.B + (1),
                  this.C + var6 - (1),
                  var7 - (1),
                  this.C + (1) + var10,
                  this.z(var2.windowBackground())
               );
               var1.fill(
                  this.B + 1,
                  this.C + var6 - 1,
                  var7 - 1,
                  this.C + var6,
                  this.z(var2.border())
               );
               var27 = 1030042433 ^ -251989403 ^ 1154787247;
               break;
            case -1991547254:
               throw null;
            case -1991547253:
               int var12 = UiFont.lineHeight();
               int var13 = var2.padding();
               int var14 = this.C + (var6 - var12) / (2);
               int var15 = var7 - var13 - 5;
               int var16 = this.B + var13 + 12 + (3);
               GuiDraw.categoryIcon(
                  var1, this.x.name, this.B + var13, this.C + (var6 - 12) / 2, this.z(var2.accent())
               );
               int var17 = 0;
               int var18 = 0;
               Iterator var19 = this.A.iterator();
               var27 = 108631137 + 1631144692 ^ -1838964514;

               label262:
               while (true) {
                  Module var30;
                  switch (var27) {
                     case -170819701:
                     default:
                        if (var19.hasNext()) {
                           var27 = -247349888;
                           var27 = fq.S(var27, -1022378806);
                        } else {
                           var27 = 1591358934 + 286045727 ^ -1707633544;
                        }
                        continue;
                     case -170819700:
                        AttachmentScope.Reference var29 = (AttachmentScope.Reference)var19.next();
                        var30 = (Module)var29.get();
                        if (var30 == null) {
                           var27 = 1827351647;
                           var27 = fq.U(var27, -1913762398);
                        } else {
                           var27 = -76237225;
                           var27 = fq.T(var27, 1896660011);
                        }
                        break;
                     case -170819699:
                        String var28 = Integer.toString(var17);
                        if (var18 == 0) {
                           var27 = -1430168457 + -2125451928 ^ -491338162;
                        } else {
                           var27 = Math.max(1881243845, 649752190)
                                 * (-709685625)
                                 / (2)
                              ^ 974985568;
                        }

                        String var98;
                        switch (var27) {
                           case -827895920:
                              sS.activeCompanionBuilder();
                              fh.i();
                           case -827895919:
                           default:
                              var98 = "";
                              var27 = 57627282;
                              var27 = fq.Y(var27, 594920802);
                              break;
                           case -827895918:
                              var98 = "/" + var18;
                              var27 = 57627282;
                              var27 = fq.Z(var27, 1652438002);
                        }

                        String var20;
                        String var99;
                        switch (var27) {
                           case -42719473:
                              ar.k(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6bb669fu2n3ee", 32) ^ -2712074845928321586L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1rtllraf35phi", 32) ^ 2159113021932365362L)
                              );
                           case -42719472:
                           default:
                              var20 = var98;
                              if (var18 == 0) {
                                 var27 = (Math.max(888525950, -1881864860) ^ -1814242083)
                                       / 3
                                       * -32062403
                                    ^ 1918486104;
                              } else {
                                 var27 = 846434632
                                       - 1439849434
                                       - 1027936803
                                       + -1927668462
                                    ^ 1661891993;
                              }

                              switch (var27) {
                                 case 1333278147:
                                    throw null;
                                 case 1333278148:
                                    var99 = var28 + var20;
                                    var27 = 263054746;
                                    var27 = fq.ab(var27, -2034798221);
                                    break;
                                 case 1333278149:
                                 default:
                                    var99 = "";
                                    var27 = 263054746;
                                    var27 = fq.aa(var27, 2043363597);
                              }
                        }

                        while (true) {
                           switch (var27) {
                              case -1189159798:
                              default:
                                 String var21 = var99;
                                 int var22 = UiFont.width(var21);
                                 int var23 = var15 - 4 - var22;
                                 if (var21.isEmpty()) {
                                    var27 = -868957117;
                                    var27 = fq.ac(var27, 1837079544);
                                 } else {
                                    var27 = (-285118281) * -1711420825 + 955171199;
                                 }

                                 switch (var27) {
                                    case 1229881631:
                                    default:
                                       var96 = var15 - (4);
                                       var27 = Math.max(
                                             -139076235 / 4 / 6,
                                             1424938481
                                          )
                                          + (719310944);
                                       break;
                                    case 1229881632:
                                       var96 = var23 - (4);
                                       var27 = -139076235;
                                       var27 = fq.ad(var27, 1062416889);
                                       break;
                                    case 1229881633:
                                       pq.q(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("buj9anvte1m0j", 32) ^ -50337016795047917L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("b49hjr4uvheqc", 32) ^ -8226330661205001396L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("2mkl3vf7nf4q0", 32) ^ -7736440907956251840L)
                                       );
                                       ct.u(
                                          31,
                                          1,
                                          32,
                                          -8,
                                          9,
                                          -1
                                       );
                                       return;
                                 }

                                 int var24;
                                 int[] var25;

                                 var27 = switch (var27) {
                                    default -> {
                                       var24 = var96;
                                       var25 = ai.k(this.B, this.C, var5, var2.radius(), var13, var22, var12);
                                       if (var25 != null) {
                                          yield Math.max(1250889183 * 1411834557, 1021549198)
                                                   * -1800041133
                                                - (1080024234)
                                             ^ -1057526628;
                                       } else {
                                          var27 = -1258052669;
                                          yield fq.ae(var27, -795327619);
                                       }
                                    }
                                    case 2144249426 -> throw null;
                                 };

                                 while (true) {
                                    switch (var27) {
                                       case -150595082:
                                          if (var25[0] == var10) {
                                             var27 = 53442956;
                                             var27 = fq.aj(var27, -1658744318);
                                          } else {
                                             var27 = (-1258052669)
                                                   * -72487069
                                                   * (215332873)
                                                   * 806031257
                                                + (2122255662);
                                          }
                                          continue;
                                       case -150595081:
                                          String var26 = GuiDraw.ellipsize(this.x.name, var24 - var16, (boolean)((int)-641761658L ^ true));
                                          if (!var21.isEmpty()) {
                                             var27 = -1745504319;
                                             var27 = fq.am(var27, -1667866732);
                                          } else {
                                             var27 = Math.max(1572879357 - 765633673, 562664558)
                                                - -1338750792;
                                          }

                                          label224:
                                          while (true) {
                                             switch (var27) {
                                                case 2145996474:
                                                   throw null;
                                                case 2145996475:
                                                default:
                                                   if (var17 == 0) {
                                                      var27 = -1913359108;
                                                      var27 = fq.ao(var27, -924173501);
                                                   } else {
                                                      var27 = -927826637;
                                                      var27 = fq.an(var27, -2117569369);
                                                   }

                                                   int var10005;
                                                   switch (var27) {
                                                      case 132281114:
                                                         kF.l(
                                                            Float.intBitsToFloat(0),
                                                            Float.intBitsToFloat(1073741824),
                                                            1
                                                         );
                                                         ol.a();
                                                         return;
                                                      case 132281115:
                                                      default:
                                                         var10005 = var2.textMuted();
                                                         var27 = 564190183;
                                                         var27 = fq.ap(var27, -504776569);
                                                         break;
                                                      case 132281116:
                                                         var10005 = var2.accent();
                                                         var27 = 564190183;
                                                         var27 = fq.C(var27, 871372305);
                                                   }

                                                   while (true) {
                                                      switch (var27) {
                                                         case 2090084373:
                                                         default:
                                                            UiFont.draw(var1, var28, var23, var14, this.z(var10005), (boolean)((int)-1598986296L ^ true));
                                                            UiFont.draw(
                                                               var1,
                                                               var20,
                                                               var23 + UiFont.width(var28),
                                                               var14,
                                                               this.z(GuiDraw.fade(var2.textMuted(), Float.intBitsToFloat(1061158912))),
                                                               (boolean)(0)
                                                            );
                                                            var27 = 1572879357;
                                                            var27 = fq.D(var27, -1632872208);
                                                            continue label224;
                                                         case 2090084374:
                                                            aX.e(
                                                               Float.intBitsToFloat(1097859072),
                                                               Float.intBitsToFloat(-1082130432),
                                                               Float.intBitsToFloat(1092616192)
                                                            );
                                                            var27 = (1694439407) - (1435493513)
                                                               ^ -883465399;
                                                      }
                                                   }
                                                case 2145996476:
                                                   int var103 = var15 + (2);
                                                   int var10002 = this.C + var6 / 2 - (1);
                                                   if (var9 == 0) {
                                                      var27 = Math.max(Math.max(1227363363, 1131479787), -1290353211)
                                                         - -2017518164;
                                                   } else {
                                                      var27 = 1597851304;
                                                      var27 = fq.E(var27, -2041298267);
                                                   }

                                                   int var10003;
                                                   switch (var27) {
                                                      case -1050085770:
                                                         var10003 = 0;
                                                         var27 = -1792034424;
                                                         var27 = fq.G(var27, 1278657438);
                                                         break;
                                                      case -1050085768:
                                                         InventoryTweaksBridge.shiftDragMove();
                                                         pP.j(-2, 0, -1);
                                                      case -1050085769:
                                                      default:
                                                         var10003 = 1;
                                                         var27 = -1792034424;
                                                         var27 = fq.F(var27, -1584582981);
                                                   }

                                                   switch (var27) {
                                                      case 1043773242:
                                                         oh.i(
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("51f6h3dmtnds1", 32) ^ -1198853485049956479L),
                                                            1.0,
                                                            Double.longBitsToDouble(Long.parseUnsignedLong("3v4hei9e3jq1h", 32) ^ 27635753865046065L),
                                                            Float.intBitsToFloat(1092616192)
                                                         );
                                                         FreeLookBridge.cameraYaw();
                                                         return;
                                                      case 1043773243:
                                                      default:
                                                         v(var1, var103, var10002, (boolean)var10003, this.z(var2.textMuted()));
                                                         return;
                                                   }
                                             }
                                          }
                                       case -150595080:
                                          eT.A((boolean)(1), -1, 256);
                                          bi.r(0, 32);
                                          var27 = 1709025941;
                                          var27 = fq.I(var27, 883808266);
                                          continue;
                                       case -150595079:
                                          var96 = var23 - (4);
                                          var27 = -1657564109
                                             + 890628344
                                             - (-1160090560)
                                             - (-2063977927)
                                             + (41035270);
                                          break;
                                       case -150595078:
                                          var14 = var25[1];
                                          var15 = var25[2];
                                          var16 = var25[3];
                                          var23 = var25[4];
                                          if (var21.isEmpty()) {
                                             var27 = (-85020856) / (2) ^ 175197791;
                                          } else {
                                             var27 = (1595354131) * 34364931 - (1692581325)
                                                ^ -2039228011;
                                          }
                                          continue;
                                       case -150595077:
                                          var96 = var15 - (4);
                                          var27 = -153008041;
                                          var27 = fq.ak(var27, -1723221308);
                                          break;
                                       case -150595076:
                                       default:
                                          var96 = var25[8];
                                          if (var9 != 0) {
                                             var27 = 266084437;
                                             var27 = fq.ag(var27, 925636861);
                                          } else {
                                             var27 = 930042488;
                                             var27 = fq.af(var27, -972247452);
                                          }
                                    }

                                    int var102;
                                    switch (var27) {
                                       case -1796799305:
                                          var102 = 0;
                                          var27 = ((25373564) - (-1975031251)) / 10
                                                - (-2077180981)
                                             ^ 1214706345;
                                          break;
                                       case -1796799304:
                                          var24 = var96;
                                          var27 = -1258052669;
                                          var27 = fq.al(var27, -2063012928);
                                          continue;
                                       case -1796799303:
                                       default:
                                          var102 = 1;
                                          var27 = 25373564;
                                          var27 = fq.ah(var27, -903690489);
                                          break;
                                       case -1796799302:
                                          throw null;
                                    }

                                    switch (var27) {
                                       case -807577858:
                                          uL.k(10, Float.intBitsToFloat(0));
                                       case -807577857:
                                       default:
                                          if (var96 == var102) {
                                             var27 = 444973209;
                                             var27 = fq.ai(var27, -543118347);
                                          } else {
                                             var27 = (-1258052669)
                                                   * -72487069
                                                   * (215332873)
                                                   * (806031257)
                                                + (2122255662);
                                          }
                                    }
                                 }
                              case -1189159797:
                                 py.o(31);
                                 dY.e(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("fq2ce4l73rvae", 32) ^ -4397327270272959154L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c7dgfujh4qf88", 32) ^ -8966086363698086648L),
                                    9
                                 );
                                 var27 = -671204314;
                                 var27 = fq.B(var27, 569548984);
                           }
                        }
                     case -170819698:
                        sY.f(Long.parseUnsignedLong("9lold6tuhl805", 32) ^ -7286070793298337788L);
                        return;
                  }

                  while (true) {
                     switch (var27) {
                        case 996491385:
                           var17++;
                           var27 = -967629111 * 487171561 - 5871990;
                           break;
                        case 996491386:
                           return;
                        case 996491387:
                           var27 = 108631137;
                           var27 = fq.X(var27, 1654317622);
                           continue label262;
                        case 996491388:
                           var18++;
                           if (var30.isActive()) {
                              var27 = 841432775;
                              var27 = fq.W(var27, -1699691528);
                           } else {
                              var27 = -967629111;
                              var27 = fq.V(var27, -853603173);
                           }
                           break;
                        case 996491389:
                        default:
                           var27 = 108631137 + (1631144692) ^ -1838964514;
                           continue label262;
                     }
                  }
               }
         }
      }
   }

   private void u(DrawContext var1, ItemStack var2, int var3, int var4) {
      Matrix3x2fStack var5 = var1.getMatrices();
      var5.pushMatrix();
      var5.translate(var3, var4);
      var5.scale(Float.intBitsToFloat(1061158912), Float.intBitsToFloat(1061158912));
      var1.drawItem(var2, 0, 0);
      var5.popMatrix();
   }

   private static void v(DrawContext var0, int var1, int var2, boolean var3, int var4) {
      int var7 = ((-54517313) + 1403433824) * -1883627779 / (8)
         + -2017440324;
      int[] var5;
      switch (var7) {
         case 2101630448:
            return;
         case 2101630449:
         default:
            var5 = ai.l(var1, var2, var3);
            if (var5 != null) {
               var7 = 1298508913;
               var7 = fq.aF(var7, 1999037491);
            } else {
               var7 = -813603507;
               var7 = fq.aE(var7, -1300929266);
            }
      }

      while (true) {
         int var6;
         switch (var7) {
            case 470426683:
               var6 = 0;
               var7 = -493964267;
               var7 = fq.aM(var7, -1787350975);
               break;
            case 470426684:
               if (var3) {
                  var7 = -1297032170;
                  var7 = fq.aJ(var7, 289496509);
               } else {
                  var7 = 1402909889;
                  var7 = fq.aI(var7, 1391748470);
               }
               continue;
            case 470426685:
               var6 = 0;
               var7 = 199667600;
               var7 = fq.aK(var7, 1544138178);
               break;
            case 470426686:
               throw null;
            case 470426687:
            default:
               var6 = 0;
               var7 = 2078809755;
               var7 = fq.aG(var7, 239260689);
         }

         while (true) {
            switch (var7) {
               case -1142845766:
                  var0.fill(
                     var1 - 1 + var6,
                     var2 - (2) + var6,
                     var1 + var6,
                     var2 + (3) - var6,
                     var4
                  );
                  var6++;
                  var7 = -493964267;
                  var7 = fq.aO(var7, -1677606479);
                  break;
               case -1142845765:
                  var0.fill(
                     var1 - (2) + var6,
                     var2 - 1 + var6,
                     var1 + 3 - var6,
                     var2 + var6,
                     var4
                  );
                  var6++;
                  var7 = Math.max(
                        Math.max(Math.max(199667600, -1964867151), 2121097956),
                        873681392
                     )
                     - (-34783421)
                     - (-996240156);
                  break;
               case -1142845764:
                  var7 = Math.max(1821797165, 1730193817) + 1330324374;
                  break;
               case -1142845763:
                  if (var6 < 3) {
                     var7 = 2021807653;
                     var7 = fq.aL(var7, -1467250910);
                  } else {
                     var7 = (-705523893) + (-1109838198) - -1881710207
                        ^ -1206523160;
                  }
                  break;
               case -1142845762:
                  lV.d(
                     Double.longBitsToDouble(Long.parseUnsignedLong("5llet8k4fbhgg", 32) ^ 1933694903598302736L),
                     1,
                     1
                  );
                  ma.a();
                  var7 = (-1811409845 - (-1532641047))
                        * (-2051525719)
                        / 10
                     - (-1301975839);
                  break;
               case -1142845761:
               default:
                  if (var6 < var5.length) {
                     var7 = 696587542;
                     var7 = fq.aH(var7, 949506870);
                  } else {
                     var7 = -184210967 * (1568702745) ^ -1694626304;
                  }
                  break;
               case -1142845760:
                  var0.fill(
                     var5[var6],
                     var5[var6 + (1)],
                     var5[var6 + 2],
                     var5[var6 + (3)],
                     var4
                  );
                  var6 += 4;
                  var7 = (1171962759 * -1164157953 ^ 1614177074)
                        / 5
                     + -988438608;
                  break;
               case -1142845759:
                  return;
               case -1142845758:
                  if (var6 < 3) {
                     var7 = 870843228;
                     var7 = fq.aN(var7, -1122712352);
                  } else {
                     var7 = Math.max(1821797165, 1730193817) + (1330324374);
                  }
                  break;
               case -1142845757:
                  return;
            }
         }
      }
   }

   private void w(DrawContext var1, GuiTheme var2, int var3, int var4) {
      label154: {
         int var15 = 491199868 * 74442023 + (1227789505) - (1111143445);
         int var5;
         int var6;
         int var7;
         switch (var15) {
            case -756200817:
               break label154;
            case -756200816:
            default:
               var5 = this.A();
               var6 = var5 + this.G;
               var7 = this.B + (128);
               var1.enableScissor(this.B + (1), var5, var7 - 1, var6);
               if (this.A.isEmpty()) {
                  var15 = (-729999257 - (1816827341))
                        * -1141667711
                        / 16
                     - 2126475790;
               } else {
                  var15 = -874254109;
                  var15 = fq.bg(var15, 1698971608);
               }
         }

         label146:
         while (true) {
            switch (var15) {
               case 2115028970:
                  break label146;
               case 2115028971:
                  int var8 = this.A.size();
                  if (this.E > 0) {
                     var15 = 1877597454;
                     var15 = fq.bj(var15, -687976250);
                  } else {
                     var15 = 637869649;
                     var15 = fq.bi(var15, 1266021017);
                  }

                  int[] var10000;
                  switch (var15) {
                     case 582765935:
                        hI.i(2);
                        iC.v(4, -1, -4, 14);
                     case 582765934:
                     default:
                        var10000 = ai.j(var5, this.G, this.H, this.E, var8);
                        var15 = (-176342532) + (-1913326809) ^ -478079669;
                        break;
                     case 582765936:
                        var10000 = null;
                        var15 = -176342532;
                        var15 = fq.bk(var15, 1060132973);
                  }

                  int[] var9;
                  int var10;
                  int var11;

                  var15 = switch (var15) {
                     default -> {
                        var9 = var10000;
                        var10 = 0;
                        var11 = var8;
                        if (var9 != null) {
                           var15 = -1572429588;
                           yield fq.bl(var15, 577849380);
                        } else {
                           yield Math.max(
                                 1121560470 - -939929794,
                                 1266726955
                              )
                              + (1316673905)
                              + (-168343935);
                        }
                     }
                     case 1626552425 -> throw null;
                  };

                  while (true) {
                     switch (var15) {
                        case -1085147065:
                           break label146;
                        case -1085147064:
                           int var12 = var10;
                           var15 = Math.max(
                                 642894240 - -42928306,
                                 -822167109
                              )
                              - 2089273225;

                           label133:
                           while (true) {
                              int var13;
                              switch (var15) {
                                 case -1403450680:
                                    var1.disableScissor();
                                    if (this.I) {
                                       var15 = 1675811281;
                                       var15 = fq.bA(var15, 1554059580);
                                    } else {
                                       var15 = (1887324936) / 9 + (-1613153445);
                                    }
                                    continue;
                                 case -1403450679:
                                 default:
                                    if (var12 < var11) {
                                       var15 = 1775205495;
                                       var15 = fq.bs(var15, -1252737353);
                                    } else {
                                       var15 = -703687674;
                                       var15 = fq.br(var15, -194364799);
                                    }
                                    continue;
                                 case -1403450678:
                                    var13 = var5 + var12 * this.E - this.H;
                                    if (var9 == null) {
                                       var15 = -2047746448;
                                       var15 = fq.bt(var15, -742583825);
                                    } else {
                                       var15 = Math.max(
                                             Math.max((546869373) * 73785643, -2097597924)
                                                + 1048299741,
                                             1362046895
                                          )
                                          - -2027891181;
                                    }
                                    break;
                                 case -1403450677:
                                    GuiDraw.scrollbar(
                                       var1,
                                       var7 - 3,
                                       var5,
                                       this.G,
                                       this.F,
                                       this.H,
                                       this.z(GuiDraw.fade(var2.text(), Float.intBitsToFloat(1048576000)))
                                    );
                                    var15 = 1887324936;
                                    var15 = fq.bC(var15, 513685530);
                                    continue;
                                 case -1403450676:
                                    break label146;
                                 case -1403450675:
                                    return;
                                 case -1403450674:
                                    if (this.G >= 12) {
                                       var15 = -4165819;
                                       var15 = fq.bB(var15, 637689659);
                                    } else {
                                       var15 = 1887324936 / (9) + -1613153445;
                                    }
                                    continue;
                              }

                              while (true) {
                                 switch (var15) {
                                    case -905029220:
                                       Module var14 = this.A.get(var12).get();
                                       if (var14 == null) {
                                          var15 = -147102020 + -84875700 ^ 282550961;
                                       } else {
                                          var15 = 532508112;
                                          var15 = fq.bw(var15, -1927058075);
                                       }

                                       switch (var15) {
                                          case -486854728:
                                             ga.a();
                                             kN.r(0);
                                          case -486854726:
                                             this.x(var1, var2, var14, var13, var5, var6, var3, var4);
                                             var15 = 1594486990;
                                             var15 = fq.by(var15, 416489548);
                                             continue;
                                          case -486854727:
                                          default:
                                             var15 = 1594486990;
                                             var15 = fq.bx(var15, -165938215);
                                             continue;
                                       }
                                    case -905029219:
                                    default:
                                       if (var13 + this.E <= var5) {
                                          var15 = -1538026527;
                                          var15 = fq.bu(var15, 1183139574);
                                       } else {
                                          var15 = (
                                                Math.max(
                                                      Math.max(-433979233 + (1464386146), -386571593),
                                                      -1904653893
                                                   )
                                                   ^ 513148151
                                             )
                                             - (1508798040);
                                       }
                                       break;
                                    case -905029218:
                                       if (var13 >= var6) {
                                          var15 = (
                                                -591402988
                                                   ^ -1569989853
                                                   ^ -621391253
                                                   ^ -963758876
                                             )
                                             + (171160380)
                                             + 1563316397;
                                       } else {
                                          var15 = Math.max(
                                                Math.max((546869373) * (73785643), -2097597924)
                                                   + (1048299741),
                                                1362046895
                                             )
                                             - (-2027891181);
                                       }
                                       break;
                                    case -905029217:
                                       var12++;
                                       var15 = -188928550;
                                       var15 = fq.bz(var15, -266958667);
                                       continue label133;
                                    case -905029216:
                                       var15 = 1594486990;
                                       var15 = fq.bv(var15, -2004605871);
                                       break;
                                    case -905029215:
                                       var15 = Math.max(-703687674 / 15 - (971735605), -298653468)
                                          - 1104797212;
                                       continue label133;
                                    case -905029214:
                                       py.E(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5vcbosl28710t", 32) ^ 2275858112797967389L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("3pv3rvhfotf21", 32) ^ 8981721355725487169L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("euunh2879bikb", 32) ^ -5802060110057059701L),
                                          -1,
                                          0,
                                          -1
                                       );
                                       var15 = 1129100488 ^ -584821993 ^ 1269744465;
                                 }
                              }
                           }
                        case -1085147063:
                           if (var9[1] >= var9[0]) {
                              var15 = (75494047) * (1386718225) + 1202454463;
                           } else {
                              var15 = 39018048;
                              var15 = fq.bm(var15, -1540667335);
                           }
                           break;
                        case -1085147062:
                           var9 = null;
                           var15 = 1801241177;
                           var15 = fq.bq(var15, -1946240655);
                           break;
                        case -1085147061:
                           if (var9[2] == var5 + var9[0] * this.E - this.H) {
                              var15 = -1590858914;
                              var15 = fq.bo(var15, 843082788);
                           } else {
                              var15 = Math.max(
                                    1121560470 - -939929794,
                                    1266726955
                                 )
                                 + 1316673905
                                 + -168343935;
                           }
                           break;
                        case -1085147060:
                        default:
                           if (var9[0] >= 0) {
                              var15 = Math.max(720169635 * (928144815), -1689740919)
                                 + -1486348591
                                 - (-2090942447);
                           } else {
                              var15 = Math.max(
                                    1121560470 - (-939929794),
                                    1266726955
                                 )
                                 + (1316673905)
                                 + -168343935;
                           }
                           break;
                        case -1085147059:
                           var10 = var9[0];
                           var11 = var9[1];
                           var15 = 1801241177;
                           var15 = fq.bp(var15, -1469473706);
                           break;
                        case -1085147058:
                           if (var9[1] <= var8) {
                              var15 = -1702094193;
                              var15 = fq.bn(var15, -462677879);
                           } else {
                              var15 = Math.max(
                                    1121560470 - -939929794,
                                    1266726955
                                 )
                                 + 1316673905
                                 + (-168343935);
                           }
                     }
                  }
               case 2115028972:
               default:
                  UiFont.draw(
                     var1,
                     "No modules",
                     this.B + var2.padding(),
                     var5 + (this.E - UiFont.lineHeight()) / (2),
                     this.z(var2.textMuted()),
                     (boolean)(0)
                  );
                  var15 = -874254109;
                  var15 = fq.bh(var15, 1289980620);
            }
         }
      }

      my.t(
         -1,
         Long.parseUnsignedLong("dt8j75rg8ef9l", 32) ^ -2404245800029307600L,
         Long.parseUnsignedLong("647lt75al9dgs", 32) ^ 7070296518960657948L,
         Long.parseUnsignedLong("e0hhopm16mlrq", 32) ^ -2286077305536424070L,
         Long.parseUnsignedLong("dtolr02dkqf0f", 32) ^ 2386139241273017328L,
         (boolean)(0)
      );
   }

   private void x(DrawContext var1, GuiTheme var2, Module var3, int var4, int var5, int var6, int var7, int var8) {
      int var41 = 1318783814;
      var41 = fq.cD(var41, -923412305);
      int var9;
      switch (var41) {
         case -1271788539:
            aX.e(
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1065353216)
            );
         case -1271788538:
         default:
            var9 = this.B + 128;
            if (var7 >= this.B + (3)) {
               var41 = 2013907678;
               var41 = fq.cF(var41, -1408829371);
            } else {
               var41 = -55502811 / 4 - -1806667629;
            }
      }

      label462:
      while (true) {
         int var10000;
         switch (var41) {
            case 1792791924:
            default:
               if (var7 < var9 - (3)) {
                  var41 = -1349173090;
                  var41 = fq.cG(var41, 1733579352);
               } else {
                  var41 = -55502811 / 4 - -1806667629;
               }
               continue;
            case 1792791925:
               if (var8 < Math.min(var4 + this.E, var6)) {
                  var41 = -1525027403;
                  var41 = fq.cJ(var41, -423554250);
               } else {
                  var41 = -770983390;
                  var41 = fq.cI(var41, -720570142);
               }
               continue;
            case 1792791926:
               break label462;
            case 1792791927:
               var10000 = 0;
               var41 = Math.max(1248392224 / (11) ^ 405623437, 850080799)
                  - 1294830791;
               break;
            case 1792791928:
               var10000 = 1;
               var41 = Math.max((1248392224) / (11) ^ 405623437, 850080799) - 1294830791;
               break;
            case 1792791929:
               if (var8 >= Math.max(var4, var5)) {
                  var41 = -1069741542;
                  var41 = fq.cH(var41, 117997636);
               } else {
                  var41 = -55502811 / 4
                     - -1806667629;
               }
               continue;
         }

         while (true) {
            switch (var41) {
               case -444749992:
               default:
                  int var10 = var10000;
                  AttachmentScope.Reference var11 = var3.attachmentReference();
                  aZ var12 = this.y.computeIfAbsent(var11, var0 -> new aZ());
                  nZ var140 = var12.a;
                  if (var10 != 0) {
                     var41 = (Math.max(388168561, -2006223833) - (-989041836))
                              * 1348325679
                           - (-1607777330)
                        ^ 1789775648;
                  } else {
                     var41 = -1562654935;
                     var41 = fq.cK(var41, -48104514);
                  }

                  float var10001;
                  label453:
                  while (true) {
                     switch (var41) {
                        case 579080611:
                           as.A((boolean)(0), (boolean)(1), true, (boolean)((int)641518205L ^ true));
                           sp.a();
                           var41 = ((707157090) - (1484232294))
                                 * 1736327593
                                 / 3
                                 / 9
                              - (-1565976837);
                           break;
                        case 579080612:
                           var10001 = Float.intBitsToFloat(0);
                           var41 = (
                                    Math.max(34023808, 1709686705)
                                       + (44423803)
                                       - -1115468939
                                 )
                                 * (-483732407)
                              ^ -208658418;
                           break label453;
                        case 579080613:
                        default:
                           var10001 = Float.intBitsToFloat(1065353216);
                           var41 = 34023808;
                           var41 = fq.cL(var41, 519112484);
                           break label453;
                     }
                  }

                  float var13;
                  int var14;
                  int var15;
                  float var17;
                  label337:
                  switch (var41) {
                     case -1917460959:
                     default:
                        var13 = var140.a(var10001);
                        var14 = this.B + (3);
                        var15 = var9 - this.B - 6;
                        boolean var16 = var3.isActive();
                        nZ var141 = var12.b;
                        if (var16) {
                           var41 = 1595879272;
                           var41 = fq.cM(var41, -1760996950);
                        } else {
                           var41 = Math.max(
                                 Math.max(Math.max(693371249, 1456068195), 1031490609), 678908934
                              )
                              ^ -2024239480;
                        }

                        switch (var41) {
                           case -779003669:
                              var10001 = 0.0F;
                              var41 = ((1032261530) + (118015600) ^ 2088809325)
                                 - (1192274680);
                              break;
                           case -779003668:
                              gn.p(
                                 (boolean)(1), (boolean)(1), (boolean)(1)
                              );
                              return;
                           case -779003667:
                           default:
                              var10001 = Float.intBitsToFloat(1065353216);
                              var41 = 1032261530;
                              var41 = fq.cN(var41, 1433751125);
                        }

                        switch (var41) {
                           case -251741585:
                           default:
                              var17 = var141.a(var10001);
                              if (var17 > Float.intBitsToFloat(1008981770)) {
                                 var41 = 1189036988;
                                 var41 = fq.cP(var41, 2139993881);
                              } else {
                                 var41 = -731933533;
                                 var41 = fq.cO(var41, 234076053);
                              }
                              break label337;
                           case -251741584:
                              com.nnpg.aliceclient.access.b.x.c(1);
                              return;
                        }
                     case -1917460958:
                        throw null;
                  }

                  while (true) {
                     switch (var41) {
                        case 1325874280:
                        default:
                           GuiDraw.roundedRect(
                              var1,
                              var14,
                              var4 + (1),
                              var15,
                              this.E - (2),
                              var2.controlRadius(),
                              this.z(GuiDraw.fade(var2.accent(), Float.intBitsToFloat(1036831949) * var17))
                           );
                           var41 = -731933533;
                           var41 = fq.cQ(var41, -1509589385);
                           break;
                        case 1325874281:
                           GuiDraw.roundedRect(
                              var1,
                              var14,
                              var4 + 1,
                              var15,
                              this.E - 2,
                              var2.controlRadius(),
                              this.z(GuiDraw.fade(var2.rowHover(), var13))
                           );
                           var41 = 921158130 / 13 / (5)
                              ^ 1340015203;
                           break;
                        case 1325874282:
                           throw null;
                        case 1325874283:
                           if (var13 > Float.intBitsToFloat(1008981770)) {
                              var41 = -477022426;
                              var41 = fq.cR(var41, -1121975994);
                           } else {
                              var41 = (921158130) / 13 / 5
                                 ^ 1340015203;
                           }
                           break;
                        case 1325874284:
                           int var18 = var2.padding();
                           int var19 = UiFont.lineHeight();
                           if (var3.getInfoString() == null) {
                              var41 = (
                                       Math.max(851886764 / (12), -19025586)
                                          ^ 363087916
                                    )
                                    * (-113834553)
                                 ^ 2073992442;
                           } else {
                              var41 = Math.max(
                                    1169370749 / (7) * (1221187989),
                                    -164066634
                                 )
                                 + -1275114916;
                           }

                           String var142;
                           switch (var41) {
                              case -1439181551:
                                 GrimCombatCoordinator.releaseCleanExternalInventoryEpoch();
                                 ha.a();
                              case -1439181549:
                              default:
                                 var142 = "";
                                 var41 = 688676298;
                                 var41 = fq.cS(var41, 1482468670);
                                 break;
                              case -1439181550:
                                 var142 = var3.getInfoString();
                                 var41 = 688676298;
                                 var41 = fq.cT(var41, 1133218226);
                           }

                           switch (var41) {
                              case 1602780775:
                              default:
                                 String var20 = var142;
                                 int var21 = UiFont.width(var3.title);
                                 int var22 = UiFont.width(var20);
                                 boolean var23 = var3.favorite;
                                 var10000 = this.B;
                                 int var10002 = this.E;
                                 boolean var10004 = this.I;
                                 if (!var20.isEmpty()) {
                                    var41 = -409955699;
                                    var41 = fq.cV(var41, -1327301963);
                                 } else {
                                    var41 = 1961929877;
                                    var41 = fq.cU(var41, -413000391);
                                 }

                                 int var10009;
                                 switch (var41) {
                                    case 393509720:
                                       var10009 = 0;
                                       var41 = (-1241451711 + (1759916157))
                                             * -328636851
                                          - -1578159880;
                                       break;
                                    case 393509721:
                                    default:
                                       var10009 = 1;
                                       var41 = (-1241451711 + 1759916157) * -328636851
                                          - (-1578159880);
                                       break;
                                    case 393509722:
                                       ar.l(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("f09cfeqfpc99p", 32) ^ 5752661838682006841L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("oovqq48o793r", 32) ^ -3728423240637111173L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("993df8veo9251", 32) ^ 3133853638913722529L)
                                       );
                                       return;
                                 }

                                 switch (var41) {
                                    case -1832762577:
                                       vE.p(0, 1, 0);
                                       gT.n(15, 7, -5);
                                    case -1832762578:
                                    default:
                                       int[] var24 = ai.i(
                                          var10000,
                                          var4,
                                          var10002,
                                          var18,
                                          var10004,
                                          var19,
                                          var23,
                                          var21,
                                          var22,
                                          (boolean)var10009,
                                          0
                                       );
                                       if (var24 != null) {
                                          var41 = Math.max(
                                                Math.max(
                                                   Math.max(-76316618, -509000164), 872784272
                                                ),
                                                1939655607
                                             )
                                             + -1271857096
                                             - (-1310009198);
                                       } else {
                                          var41 = 563106578
                                             + (455254233)
                                             + (-724397092)
                                             + 1683843992;
                                       }

                                       int var25;
                                       int var26;
                                       int var27;
                                       int var28;
                                       int var29;
                                       int var30;
                                       int var31;
                                       int var32;
                                       switch (var41) {
                                          case 1977807709:
                                          default:
                                             var25 = var24[0];
                                             var26 = var24[1];
                                             var27 = var24[2];
                                             var28 = var24[3];
                                             var29 = var24[4];
                                             var30 = var24[5];
                                             var31 = var24[6];
                                             var32 = var24[7];
                                             if (var24[8] != 0) {
                                                var41 = -790400417 - -2001360110;
                                             } else {
                                                var41 = -1711442966;
                                                var41 = fq.cW(var41, -1871914174);
                                             }
                                             break;
                                          case 1977807710:
                                             break label462;
                                          case 1977807711:
                                             var25 = this.B + var18;
                                             var26 = var4 + (this.E - (8)) / 2;
                                             var27 = var25 + 14 + (6);
                                             var10000 = var9 - var18;
                                             if (this.I) {
                                                var41 = Math.max(
                                                      (-359438446) - -1881631463, 638103464
                                                   )
                                                   - (128738179);
                                             } else {
                                                var41 = -2055076663;
                                                var41 = fq.cY(var41, 737027802);
                                             }

                                             int var156;
                                             switch (var41) {
                                                case 1393454838:
                                                default:
                                                   var156 = 4;
                                                   var41 = 1907671917;
                                                   var41 = fq.cZ(var41, -2063545826);
                                                   break;
                                                case 1393454839:
                                                   iQ.j(-1, 11);
                                                   pq.f(
                                                      4,
                                                      1,
                                                      100,
                                                      -1,
                                                      0,
                                                      2,
                                                      Float.intBitsToFloat(-1082130432)
                                                   );
                                                   return;
                                                case 1393454840:
                                                   var156 = 0;
                                                   var41 = Math.max(
                                                         1907671917 - (792976000), 518065942
                                                      )
                                                      ^ -1809213383;
                                             }

                                             label436:
                                             while (true) {
                                                switch (var41) {
                                                   case -698781484:
                                                   default:
                                                      var28 = var10000 - var156;
                                                      var29 = var4 + (this.E - var19) / (2);
                                                      var30 = Math.max(0, var28 - var27);
                                                      if (var23) {
                                                         var41 = 101188351;
                                                         var41 = fq.db(var41, -1358622768);
                                                      } else {
                                                         var41 = -1854847532;
                                                         var41 = fq.da(var41, -1477266324);
                                                      }

                                                      label429:
                                                      while (true) {
                                                         switch (var41) {
                                                            case 1315490401:
                                                            default:
                                                               var10000 = 8;
                                                               var41 = -1722528348;
                                                               var41 = fq.dc(var41, 260616235);
                                                               break label429;
                                                            case 1315490402:
                                                               var10000 = 0;
                                                               var41 = -1722528348;
                                                               var41 = fq.dd(var41, 1959818770);
                                                               break label429;
                                                            case 1315490403:
                                                               bt.j(
                                                                  -1,
                                                                  0,
                                                                  Float.intBitsToFloat(-1055916032)
                                                               );
                                                               ai.k(
                                                                  1,
                                                                  -1,
                                                                  3,
                                                                  9,
                                                                  2,
                                                                  1,
                                                                  2
                                                               );
                                                               var41 = 1383567055;
                                                               var41 = fq.cg(var41, 1433855929);
                                                         }
                                                      }

                                                      switch (var41) {
                                                         case -1465741252:
                                                            iD.k(
                                                               (boolean)(0),
                                                               14,
                                                               4,
                                                               100,
                                                               -8681,
                                                               -1,
                                                               5,
                                                               -1,
                                                               64,
                                                               2,
                                                               -5
                                                            );
                                                         case -1465741253:
                                                         default:
                                                            var31 = var10000;
                                                            var32 = var30 - var31 - var21 - 6;
                                                            if (var22 <= var32) {
                                                               var41 = -649225640
                                                                     * -1403444127
                                                                     * (68941957)
                                                                  + 66556566;
                                                            } else {
                                                               var41 = Math.max(
                                                                     (962319723)
                                                                        / 3
                                                                        * (1157244071),
                                                                     -717854795
                                                                  )
                                                                  + (1928814491);
                                                            }
                                                            break label436;
                                                      }
                                                   case -698781483:
                                                      bp.a(Double.longBitsToDouble(Long.parseUnsignedLong("8evdv7bphepkq", 32) ^ 4075123497747572378L));
                                                      jn.z(
                                                         2,
                                                         9,
                                                         1,
                                                         2
                                                      );
                                                      var41 = 1617601215
                                                         + -425945078
                                                         + 1352926119;
                                                }
                                             }
                                       }

                                       switch (var41) {
                                          case 1210959692:
                                             break label462;
                                          case 1210959693:
                                          default:
                                             var10000 = 1;
                                             var41 = (1149685829 + 775730216 ^ -606954619) + (345467684);
                                             break;
                                          case 1210959694:
                                             var10000 = 1;
                                             var41 = (36492460 + (-1184063193))
                                                   * (-1069003373)
                                                ^ -112225245;
                                             break;
                                          case 1210959695:
                                             var10000 = 0;
                                             var41 = (1149685829 + (775730216) ^ -606954619)
                                                + (345467684);
                                             break;
                                          case 1210959696:
                                             var10000 = 0;
                                             var41 = -334234514;
                                             var41 = fq.de(var41, 142632188);
                                       }

                                       int var33;
                                       label423:
                                       switch (var41) {
                                          case -1113027830:
                                             int var34 = var10000;
                                             if (!var20.isEmpty()) {
                                                var41 = 953859408;
                                                var41 = fq.dg(var41, -1890117153);
                                             } else {
                                                var41 = 1218171597;
                                                var41 = fq.df(var41, -1276754154);
                                             }

                                             while (true) {
                                                switch (var41) {
                                                   case -1736877644:
                                                   default:
                                                      var10000 = var32;
                                                      if (var34 != 0) {
                                                         var41 = 1395221615 - 2091606506 + -1773793859;
                                                      } else {
                                                         var41 = 1024991862;
                                                         var41 = fq.dh(var41, -1641675354);
                                                      }
                                                      break;
                                                   case -1736877643:
                                                      var10000 = 0;
                                                      var41 = 792345648;
                                                      var41 = fq.dj(var41, -1662410032);
                                                      break;
                                                   case -1736877642:
                                                      Commands.get();
                                                      var41 = -612398023;
                                                      var41 = fq.cE(var41, -731527362);
                                                      continue;
                                                   case -1736877641:
                                                      var10000 = 1;
                                                      var41 = ((792345648) + 8424754 ^ -1981271019)
                                                            * -1574923491
                                                         + (-252574520);
                                                }

                                                int var157;
                                                switch (var41) {
                                                   case 1824788547:
                                                      var33 = var10000;
                                                      var41 = Math.max(
                                                            Math.max(-283304319, -408310094),
                                                            570830845
                                                         )
                                                         - (-1748159405);
                                                      break label423;
                                                   case 1824788548:
                                                      var157 = 40;
                                                      var41 = -1385951875;
                                                      var41 = fq.di(var41, 1940140268);
                                                      break;
                                                   case 1824788549:
                                                      qY.R();
                                                   case 1824788546:
                                                   default:
                                                      var157 = 14;
                                                      var41 = ((-1385951875) + (-1499920430))
                                                            * (1139561813)
                                                         ^ -555204871
                                                         ^ 1359811549;
                                                }

                                                switch (var41) {
                                                   case -1291164897:
                                                   default:
                                                      if (var10000 >= var157) {
                                                         var41 = 1174904134 / (11)
                                                            + -1843687107;
                                                      } else {
                                                         var41 = 267274958
                                                            - (2004152601);
                                                      }
                                                      break;
                                                   case -1291164896:
                                                      return;
                                                }
                                             }
                                          case -1113027829:
                                             tk.w(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("lmmvvbfsf2is", 32) ^ 3831120701621242460L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("18vqkoeqjqa8q", 32) ^ 6063627147836991770L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("eer2hcq4h5oqu", 32) ^ -2842807763949395106L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("30rm75kdl2ur6", 32) ^ 8091498677070297958L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("3l6cvuuubc3p", 32) ^ 4743641706302648441L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("c4q6f78tk5o02", 32) ^ -9049755602191720446L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("cpjlsiiu6dfm7", 32) ^ 8299778510292434631L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("7irgl8uf6odnj", 32) ^ 8749954523372205811L)
                                             );
                                             ua.w(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("87jgfm7mkhsi8", 32) ^ -4329630834898701752L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9duqr6qk5d6ij", 32) ^ 2957557870609472083L),
                                                (boolean)(0)
                                             );
                                             return;
                                          case -1113027828:
                                          default:
                                             var33 = var10000;
                                             var41 = -283304319;
                                             var41 = fq.cX(var41, -1710258713);
                                       }

                                       while (true) {
                                          String var148;
                                          switch (var41) {
                                             case -1975977047:
                                                var148 = "";
                                                var41 = (
                                                      Math.max(-1781719830 / 8, -1703483520)
                                                         ^ -1211045506
                                                   )
                                                   - -996332229
                                                   + -1946884605;
                                                break;
                                             case -1975977046:
                                             default:
                                                GuiDraw.toggle(
                                                   var1, var25, var26, 14, 8, var17, var2, this.J
                                                );
                                                if (var33 != 0) {
                                                   var41 = Math.max(-1048760499, 734625028)
                                                      - -1584365223;
                                                } else {
                                                   var41 = (
                                                            (-774453645) * (-1057312021) / 12
                                                               - 866805406
                                                         )
                                                         * -2562573
                                                      - -911344801;
                                                }
                                                continue;
                                             case -1975977045:
                                                var148 = GuiDraw.ellipsize(var20, var32);
                                                var41 = -1781719830;
                                                var41 = fq.dk(var41, 1143602845);
                                                break;
                                             case -1975977044:
                                                throw null;
                                          }

                                          String var42;
                                          switch (var41) {
                                             case 213975976:
                                             default:
                                                var42 = var148;
                                                if (var42.equals("\u2026")) {
                                                   var41 = (
                                                         Math.max(-2024590900, -242220019) ^ -1015439173
                                                      )
                                                      - (-242489106)
                                                      - (-1952633933)
                                                      + 27148984;
                                                } else {
                                                   var41 = 1581749863 - 1649394811 - (1150877470);
                                                }
                                                break;
                                             case 213975977:
                                                ed.c(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("dh1a2fedv3doc", 32) ^ -1768434180008331508L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("33se8ie7dr0pq", 32) ^ -8214063709264444614L)
                                                );
                                                bi.p(
                                                   2,
                                                   15,
                                                   (boolean)(0),
                                                   (boolean)((int)1631413875L ^ true),
                                                   (boolean)(1),
                                                   (boolean)(1),
                                                   (boolean)(1),
                                                   8
                                                );
                                                return;
                                          }

                                          label405:
                                          while (true) {
                                             switch (var41) {
                                                case -1218522420:
                                                   GameTimerBridge.multiplier();
                                                   aq.j(0, (boolean)((int)-809549454L ^ true));
                                                case -1218522417:
                                                   var10000 = UiFont.width(var42);
                                                   var41 = 449664727
                                                         / 7
                                                         * (1567162867)
                                                         * 921623883
                                                      - -43776975;
                                                   break label405;
                                                case -1218522419:
                                                default:
                                                   var42 = "";
                                                   var41 = 1581749863 - 1649394811 - (1150877470);
                                                   break;
                                                case -1218522418:
                                                   if (var42.isEmpty()) {
                                                      var41 = -1205098503 ^ 1114034908 ^ 1293133813;
                                                   } else {
                                                      var41 = -1142022296;
                                                      var41 = fq.dl(var41, 439663234);
                                                   }
                                                   break;
                                                case -1218522416:
                                                   var10000 = 0;
                                                   var41 = 449664727
                                                         / 7
                                                         * (1567162867)
                                                         * 921623883
                                                      - (-43776975);
                                                   break label405;
                                             }
                                          }

                                          int var35;
                                          switch (var41) {
                                             case -1726462550:
                                                eT.f(-5, (boolean)(0), (boolean)(0));
                                                cu.values();
                                             case -1726462551:
                                             default:
                                                var35 = var10000;
                                                var10000 = var30 - var31;
                                                if (var35 > 0) {
                                                   var41 = 106935779;
                                                   var41 = fq.ch(var41, -1254349268);
                                                } else {
                                                   var41 = -2005935808 * 1713786743 + 762243685;
                                                }
                                          }

                                          label400:
                                          while (true) {
                                             switch (var41) {
                                                case -587749596:
                                                default:
                                                   var158 = var35 + 6;
                                                   var41 = Math.max(
                                                         (Math.max(-1306103692, 364336198) ^ -227289403)
                                                            + (-2023252815),
                                                         -223643390
                                                      )
                                                      - 1008380241;
                                                   break label400;
                                                case -587749595:
                                                   var158 = 0;
                                                   var41 = Math.max(
                                                         (
                                                               Math.max(-1306103692, 364336198)
                                                                  ^ -227289403
                                                            )
                                                            + (-2023252815),
                                                         -223643390
                                                      )
                                                      - (1008380241);
                                                   break label400;
                                                case -587749594:
                                                   rp.r(
                                                      (boolean)(1),
                                                      (boolean)((int)1429710518L ^ true),
                                                      (boolean)(0),
                                                      (boolean)(1)
                                                   );
                                                   var41 = -1509508524 - 909837090;
                                             }
                                          }

                                          while (true) {
                                             switch (var41) {
                                                case 856782307:
                                                default:
                                                   int var36 = var10000 - var158;
                                                   if (var3.favorite) {
                                                      var41 = -1389450648 * (-735454951) + 428397683;
                                                   } else {
                                                      var41 = -1352929811;
                                                      var41 = fq.ci(var41, 563091446);
                                                   }

                                                   while (true) {
                                                      switch (var41) {
                                                         case -63856487:
                                                            String var37 = GuiDraw.ellipsize(var3.title, var36);
                                                            if (!var37.equals(var3.title)) {
                                                               var41 = 350509632;
                                                               var41 = fq.cl(var41, -494837155);
                                                            } else {
                                                               var41 = 473544076;
                                                               var41 = fq.ck(var41, 842102665);
                                                            }

                                                            switch (var41) {
                                                               case 89041990:
                                                                  var10000 = 0;
                                                                  var41 = -1777906355;
                                                                  var41 = fq.cn(var41, 993798763);
                                                                  break;
                                                               case 89041991:
                                                               default:
                                                                  var10000 = 1;
                                                                  var41 = -1777906355;
                                                                  var41 = fq.cm(var41, 1090084266);
                                                                  break;
                                                               case 89041992:
                                                                  throw null;
                                                            }

                                                            int var38;
                                                            switch (var41) {
                                                               case -1357312581:
                                                               default:
                                                                  var38 = var10000;
                                                                  if (!var20.isEmpty()) {
                                                                     var41 = -2092182326;
                                                                     var41 = fq.cp(var41, 1762003246);
                                                                  } else {
                                                                     var41 = 1119865357;
                                                                     var41 = fq.co(var41, -877983728);
                                                                  }
                                                                  break;
                                                               case -1357312580:
                                                                  throw null;
                                                            }

                                                            label386:
                                                            while (true) {
                                                               switch (var41) {
                                                                  case -1432108408:
                                                                  default:
                                                                     if (!var42.equals(var20)) {
                                                                        var41 = (
                                                                              (-440393368 + -1019164286 ^ -1471156447)
                                                                                    * 326799937
                                                                                 ^ 333306389
                                                                           )
                                                                           + (-2132681237);
                                                                     } else {
                                                                        var41 = 1119865357 + -1522704614 + (-1029269149);
                                                                     }
                                                                     break;
                                                                  case -1432108407:
                                                                     var10000 = 1;
                                                                     var41 = -1686551871;
                                                                     var41 = fq.cq(var41, 1185908508);
                                                                     break label386;
                                                                  case -1432108406:
                                                                     var10000 = 0;
                                                                     var41 = -1686551871;
                                                                     var41 = fq.cr(var41, -458849138);
                                                                     break label386;
                                                                  case -1432108405:
                                                                     break label462;
                                                               }
                                                            }

                                                            while (true) {
                                                               switch (var41) {
                                                                  case -675814987:
                                                                  default:
                                                                     int var39 = var10000;
                                                                     if (var38 == 0) {
                                                                        var41 = -2102991681;
                                                                        var41 = fq.ct(var41, -1290681428);
                                                                     } else {
                                                                        var41 = -189352876;
                                                                        var41 = fq.cs(var41, 953180379);
                                                                     }

                                                                     label376:
                                                                     while (true) {
                                                                        String var153;
                                                                        switch (var41) {
                                                                           case 1160501814:
                                                                              var153 = var3.title;
                                                                              var41 = Math.max(1956976025, -726377690)
                                                                                 - 940129232;
                                                                              break;
                                                                           case 1160501815:
                                                                           default:
                                                                              if (var39 != 0) {
                                                                                 var41 = Math.max(
                                                                                          Math.max(
                                                                                             Math.max(
                                                                                                -189352876, 2021160628
                                                                                             ),
                                                                                             474818024
                                                                                          ),
                                                                                          -1275964252
                                                                                       )
                                                                                       * 780463023
                                                                                    ^ 957070135;
                                                                              } else {
                                                                                 var41 = 671366012
                                                                                       / 8
                                                                                       * (674348911)
                                                                                    - 2147226684
                                                                                    + (-257792939);
                                                                              }
                                                                              continue;
                                                                           case 1160501816:
                                                                              var153 = "";
                                                                              var41 = 1956976025;
                                                                              var41 = fq.cv(var41, 116552449);
                                                                              break;
                                                                           case 1160501817:
                                                                              break label462;
                                                                           case 1160501818:
                                                                              int var40 = GuiDraw.mix(
                                                                                 GuiDraw.mix(
                                                                                    var2.textMuted(),
                                                                                    var2.text(),
                                                                                    var13 * Float.intBitsToFloat(1058642330)
                                                                                 ),
                                                                                 var2.text(),
                                                                                 var17
                                                                              );
                                                                              UiFont.draw(
                                                                                 var1,
                                                                                 var37,
                                                                                 var27 + var31,
                                                                                 var29,
                                                                                 this.z(var40),
                                                                                 (boolean)((int)-1693215024L ^ true)
                                                                              );
                                                                              if (var35 > 0) {
                                                                                 var41 = 1933753267
                                                                                    + -905345512
                                                                                    + -673349423;
                                                                              } else {
                                                                                 var41 = 367396129;
                                                                                 var41 = fq.cB(var41, -2044550556);
                                                                              }

                                                                              while (true) {
                                                                                 switch (var41) {
                                                                                    case 355058330:
                                                                                       return;
                                                                                    case 355058331:
                                                                                       throw null;
                                                                                    case 355058332:
                                                                                    default:
                                                                                       UiFont.draw(
                                                                                          var1,
                                                                                          var42,
                                                                                          var28 - var35,
                                                                                          var29,
                                                                                          this.z(var2.textMuted()),
                                                                                          (boolean)((int)-478165678L ^ true)
                                                                                       );
                                                                                       var41 = 367396129;
                                                                                       var41 = fq.cC(var41, -291223326);
                                                                                 }
                                                                              }
                                                                           case 1160501819:
                                                                              if (var38 != 0) {
                                                                                 var41 = Math.max(
                                                                                       Math.max(-404816699, 1875918495)
                                                                                          - -135740921
                                                                                          - -90724106,
                                                                                       1687983877
                                                                                    )
                                                                                    + -941881708;
                                                                              } else {
                                                                                 var41 = 761817308;
                                                                                 var41 = fq.cu(var41, 1265708251);
                                                                              }
                                                                              continue;
                                                                        }

                                                                        String var43;
                                                                        switch (var41) {
                                                                           case 1016846794:
                                                                              cR.h(
                                                                                 1,
                                                                                 -1,
                                                                                 -2,
                                                                                 0
                                                                              );
                                                                           case 1016846793:
                                                                           default:
                                                                              var43 = var153;
                                                                              if (var39 != 0) {
                                                                                 var41 = Math.max(-1264932959, 1658632493)
                                                                                    - (-2012644033);
                                                                              } else {
                                                                                 var41 = -1595986402
                                                                                    - (-972295631);
                                                                              }
                                                                        }

                                                                        while (true) {
                                                                           String var154;
                                                                           switch (var41) {
                                                                              case -623690771:
                                                                                 this.z.put(var11, var43);
                                                                                 var41 = 671366012;
                                                                                 var41 = fq.cA(var41, -1716807794);
                                                                                 continue label376;
                                                                              case -623690770:
                                                                              default:
                                                                                 if (var43.isEmpty()) {
                                                                                    var41 = 1654691646;
                                                                                    var41 = fq.cx(var41, 1784768928);
                                                                                 } else {
                                                                                    var41 = -298283351;
                                                                                    var41 = fq.cw(var41, 529752588);
                                                                                 }
                                                                                 continue;
                                                                              case -623690769:
                                                                                 ct.j(
                                                                                    -1,
                                                                                    -1,
                                                                                    -1,
                                                                                    2,
                                                                                    16,
                                                                                    0,
                                                                                    15
                                                                                 );
                                                                                 return;
                                                                              case -623690768:
                                                                                 var154 = var20;
                                                                                 var41 = -2119453217;
                                                                                 var41 = fq.cy(var41, -750320023);
                                                                                 break;
                                                                              case -623690767:
                                                                                 var154 = var43 + "\n" + var20;
                                                                                 var41 = 1842881334
                                                                                    + 1628839037
                                                                                    + -2028606414;
                                                                           }

                                                                           switch (var41) {
                                                                              case 1443113956:
                                                                                 VisualBridge.chatRestyled();
                                                                                 qN.g(
                                                                                    1,
                                                                                    2,
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("u2lv61rjg29j", 32) ^ 5705707992804493619L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("13qk6jqdf9kva", 32) ^ -5905759945580293142L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("29ddaptrghhrn", 32) ^ 7246761083447854967L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("4ocougvqo1j42", 32) ^ 5490765939983043714L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("4cj4l4rmaiqsv", 32) ^ 8772050168622705567L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("ekhbn8bbpfjnt", 32) ^ -6177400184900169987L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("f6t926pmjhrle", 32) ^ -903778533061890386L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("dfn7es55nokod", 32) ^ -1712231106906139891L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("d5d5rjar2asq5", 32) ^ -7875463575208889531L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("5ak2vb7efv707", 32) ^ 1540335912125176839L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("3rjjrs3d5en5s", 32) ^ 4453633287182048444L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("fp56h1i57tah0", 32) ^ -246342227805165024L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("8orioe4v7uo5j", 32) ^ -5503864451197083469L
                                                                                    )
                                                                                 );
                                                                              case 1443113957:
                                                                              default:
                                                                                 var43 = var154;
                                                                                 var41 = -1723248052;
                                                                                 var41 = fq.cz(var41, 1129956656);
                                                                           }
                                                                        }
                                                                     }
                                                                  case -675814986:
                                                                     tU.values();
                                                                     dq.l(
                                                                        3320,
                                                                        2,
                                                                        3,
                                                                        -6,
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("74g8rnvodikqc", 32) ^ 3621206086576067404L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("15temvkag4o9r", 32) ^ -5974632948169547461L)
                                                                     );
                                                                     var41 = 1534819499
                                                                           / 10
                                                                           * (-1157370675)
                                                                           / 4
                                                                        + 1271573272;
                                                               }
                                                            }
                                                         case -63856486:
                                                            throw null;
                                                         case -63856485:
                                                         default:
                                                            this.y(var1, var27, var4 + this.E / (2));
                                                            var41 = -1352929811;
                                                            var41 = fq.cj(var41, -111888671);
                                                      }
                                                   }
                                                case 856782308:
                                                   uJ.m(
                                                      5,
                                                      6,
                                                      -1,
                                                      0,
                                                      2,
                                                      2,
                                                      (boolean)(0)
                                                   );
                                                   pc.k(
                                                      Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1056964608)
                                                   );
                                                   var41 = -1878882012 * (-1006586167)
                                                      ^ 307406894
                                                      ^ 1011080348;
                                             }
                                          }
                                       }
                                 }
                              case 1602780776:
                                 rX.a();
                                 Projection.clipToScreen(
                                    Float.intBitsToFloat(0),
                                    Float.intBitsToFloat(-1082130432),
                                    Float.intBitsToFloat(-1090519040),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ad31imup6mdsd", 32) ^ 1831894912986724237L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("co6e760fa40bo", 32) ^ -8341291925333999240L),
                                    (boolean)(0)
                                 );
                                 return;
                           }
                     }
                  }
               case -444749991:
                  pk.a();
                  wk.b(
                     Float.intBitsToFloat(1056964608),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2m636vplqo7dh", 32) ^ 7713653504692985265L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("402ails7t13kn", 32) ^ -9211740650971558249L)
                  );
                  var41 = 1916036401;
                  var41 = fq.cf(var41, 1682941865);
            }
         }
      }

      UiFont.lineHeight();
   }

   private void y(DrawContext var1, int var2, int var3) {
      int var9 = -1525734384;
      var9 = fq.aw(var9, -985061617);
      switch (var9) {
         case 761742106:
            break;
         case 761742107:
         default:
            int var4 = this.z(-1920952);
            int[] var5 = ai.m(var2, var3);
            if (var5 != null) {
               var9 = 1309998142;
               var9 = fq.aq(var9, -93643386);
            } else {
               var9 = Math.max(-601445710, 1857315393) ^ 171200863;
            }

            switch (var9) {
               case 1686123292:
                  break;
               case 1686123293:
               default:
                  int var10 = 0;
                  var9 = 338637334;
                  var9 = fq.ar(var9, -273135249);

                  while (true) {
                     switch (var9) {
                        case -1700899689:
                        default:
                           if (var10 < var5.length) {
                              var9 = -1301946765
                                    / (9)
                                    * 2108474519
                                 - (639674254);
                           } else {
                              var9 = -457366009;
                              var9 = fq.as(var9, 1545127781);
                           }
                           break;
                        case -1700899688:
                           return;
                        case -1700899687:
                           var1.fill(
                              var5[var10],
                              var5[var10 + 1],
                              var5[var10 + 2],
                              var5[var10 + 3],
                              var4
                           );
                           var10 += 4;
                           var9 = (
                                 (338637334) + (-1954279530)
                                    ^ 1993559019
                                    ^ -540194788
                              )
                              - (-626258478)
                              - (-1050484750);
                           break;
                        case -1700899686:
                           return;
                     }
                  }
               case 1686123294:
                  int var6 = 2;
                  int var7 = -var6;
                  var9 = Math.max(Math.max(1086606493, 1104244855), 285592138)
                     ^ -569740846;

                  while (true) {
                     switch (var9) {
                        case -1613037150:
                           br.n(8, 0);
                           com.nnpg.aliceclient.access.b.t.l(-5, -1);
                        case -1613037149:
                           int var8 = Math.abs(var7);
                           var1.fill(var2 + var8, var3 + var7, var2 + 5 - var8, var3 + var7 + 1, var4);
                           var7++;
                           var9 = 1086606493;
                           var9 = fq.av(var9, 1062153117);
                           break;
                        case -1613037148:
                           return;
                        case -1613037147:
                        default:
                           if (var7 <= var6) {
                              var9 = -753873360;
                              var9 = fq.au(var9, 84743304);
                           } else {
                              var9 = 1566413531;
                              var9 = fq.at(var9, -498077955);
                           }
                     }
                  }
            }
      }
   }

   private int z(int var1) {
      int var2 = (1121380659 ^ 149359390 ^ -446667245)
            * -1396747945
            / 15
         ^ -1243886783;

      int var10000;
      label24:
      while (true) {
         switch (var2) {
            case 1326621871:
               var10000 = var1;
               var2 = -1850180481;
               var2 = fq.aR(var2, 603887890);
               break label24;
            case 1326621872:
            default:
               if (this.J >= Float.intBitsToFloat(1065353216)) {
                  var2 = 529682345;
                  var2 = fq.aQ(var2, 184711107);
               } else {
                  var2 = 601361409 * (863937665) - (2124394188) ^ 1535091975;
               }
               break;
            case 1326621873:
               ey.o(
                  -1,
                  -4,
                  -1,
                  -1,
                  -4,
                  Float.intBitsToFloat(-1082130432)
               );
               var2 = 1897324682;
               var2 = fq.aP(var2, 1122545034);
               break;
            case 1326621874:
               var10000 = GuiDraw.fade(var1, this.J);
               var2 = -1850180481;
               var2 = fq.aS(var2, -1007932537);
               break label24;
         }
      }

      while (true) {
         switch (var2) {
            case 867123522:
            default:
               return var10000;
            case 867123523:
               bX.B(1, (boolean)(1));
               var2 = ((1715160790) - (296613910) + 1051734386) * (1303517869)
                  - 1578579965;
         }
      }
   }

   private int A() {
      return this.C + 25;
   }

   public static boolean B(String var0, String var1, String var2, String var3) {
      int var6 = -805569017 * (-637893141) - 1528858696;
      Boolean var4;
      switch (var6) {
         case 2114013988:
            return bi.x(-8);
         case 2114013989:
         default:
            var4 = ai.n(var0, var1, var2, var3);
            if (var4 != null) {
               var6 = (1324587624) / 7 ^ -3817687;
            } else {
               var6 = -786033942;
               var6 = fq.ax(var6, 413741304);
            }
      }

      String var10000;
      label74:
      while (true) {
         switch (var6) {
            case -192749543:
               var10000 = var0.trim().toLowerCase(Locale.ROOT);
               var6 = Math.max(-1683636077 - (603151560), -1536007066)
                     / 3
                  - -854735219;
               break label74;
            case -192749542:
            default:
               return var4;
            case -192749541:
               var10000 = "";
               var6 = Math.max((-1683636077) - 603151560, -1536007066) / 3
                  - (-854735219);
               break label74;
            case -192749540:
               return bi.x(-8);
            case -192749539:
               if (var0 == null) {
                  var6 = 877171739;
                  var6 = fq.az(var6, 1326314493);
               } else {
                  var6 = -1530935076;
                  var6 = fq.ay(var6, 1044601774);
               }
         }
      }

      while (true) {
         switch (var6) {
            case 1524128437:
               sC.Q(7, 1);
               var6 = 672634287 - (-1268462008) - -280558915 + 1515571478;
               break;
            case 1524128438:
            default:
               String var5 = var10000;
               if (var5.isEmpty()) {
                  var6 = -299925644;
                  var6 = fq.aA(var6, 952083055);
               } else {
                  var6 = Math.max((1462393346) - -1072973574, -1522833937)
                     ^ -756954989;
               }

               label62:
               while (true) {
                  switch (var6) {
                     case 2010819964:
                        if (!D(var1, var5)) {
                           var6 = Math.max(-313101228, 544316991) ^ 1470837694;
                        } else {
                           var6 = 2041014549 * -1450616835
                              ^ 1337938243;
                        }
                        break;
                     case 2010819965:
                     default:
                        return (boolean)(1);
                     case 2010819966:
                        var18 = 0;
                        var6 = -1914822337;
                        var6 = fq.aD(var6, 193596163);
                        break label62;
                     case 2010819967:
                        if (D(var3, var5)) {
                           var6 = 2041014549 * (-1450616835)
                              ^ 1337938243;
                        } else {
                           var6 = Math.max(378257039, 1474218522) ^ 537159524;
                        }
                        break;
                     case 2010819968:
                        return bi.x(-8);
                     case 2010819969:
                        if (!D(var2, var5)) {
                           var6 = -562916046 / 14 / 3
                              ^ -1997942774;
                        } else {
                           var6 = 140366288;
                           var6 = fq.aB(var6, 780682205);
                        }
                        break;
                     case 2010819970:
                        var18 = 1;
                        var6 = -1914822337;
                        var6 = fq.aC(var6, -1952899924);
                        break label62;
                  }
               }

               switch (var6) {
                  case -1115363776:
                  default:
                     return (boolean)var18;
                  case -1115363775:
                     throw null;
               }
         }
      }
   }

   public static List<Module> C(Collection<Module> var0, String var1, Comparator<Module> var2) {
      int var6 = -2140661229;
      var6 = fq.bV(var6, 990727861);
      switch (var6) {
         case -1139245858:
            rR.a();
            jU.f(
               Float.intBitsToFloat(1092616192),
               Float.intBitsToFloat(1120403456),
               1,
               (boolean)(0)
            );
         case -1139245857:
         default:
            ArrayList var3 = new ArrayList();
            Iterator var4 = var0.iterator();
            var6 = (
                  Math.max(
                        Math.max(-439677354, -335513800) ^ -2033967284,
                        532665426
                     )
                     ^ 1445606857
               )
               + -1127998326;

            label39:
            while (true) {
               Module var5;
               switch (var6) {
                  case -105743803:
                     var3.sort(var2);
                     return var3;
                  case -105743802:
                     var5 = (Module)var4.next();
                     if (B(var1, var5.name, var5.title, var5.description)) {
                        var6 = 1896076803
                              / (8)
                              / (15)
                              / 6
                           - -670166849
                           - -834237018;
                     } else {
                        var6 = 410799095;
                        var6 = fq.bU(var6, -13148608);
                     }
                     break;
                  case -105743801:
                  default:
                     if (var4.hasNext()) {
                        var6 = (-317798524 + (-677229420) ^ 74026842)
                              + 1848775035
                           ^ -692529413;
                     } else {
                        var6 = 697601783 * (246794797)
                           - (-363985168)
                           + (-982418998);
                     }
                     continue;
                  case -105743800:
                     break label39;
               }

               while (true) {
                  switch (var6) {
                     case 1507037307:
                     default:
                        var3.add(var5);
                        var6 = (
                                 (410799095)
                                    + -751129352
                                    - -2010238424
                                    + -560597913
                              )
                              / 15
                           - -1433083293;
                        break;
                     case 1507037308:
                        break label39;
                     case 1507037309:
                        var6 = (
                              Math.max(
                                    Math.max(-439677354, -335513800) ^ -2033967284,
                                    532665426
                                 )
                                 ^ 1445606857
                           )
                           + -1127998326;
                        continue label39;
                  }
               }
            }

            uJ.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("avd7m7efbop67", 32) ^ -1177420566630734649L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bp2v7rsshedvb", 32) ^ -8976826486311405589L),
               Float.intBitsToFloat(1065353216),
               Double.longBitsToDouble(Long.parseUnsignedLong("fuh8b6g6239nd", 32) ^ -4656428221554645267L)
            );
            return hW.m(
               -8,
               -1,
               10,
               1,
               0
            );
      }
   }

   private static boolean D(String var0, String var1) {
      int var2 = -1674096678;
      var2 = fq.d(var2, -1112383101);

      int var10000;
      label25:
      while (true) {
         switch (var2) {
            case -331964520:
               com.nnpg.aliceclient.access.b.t.m(
                  Float.intBitsToFloat(-1054867456),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(-1082130432),
                  Double.longBitsToDouble(Long.parseUnsignedLong("tu86s8akmcgk", 32) ^ 3533362950738489876L),
                  (boolean)((int)-2064004038L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bputbaesbhudo", 32) ^ 8994158306905356728L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("38dle96del82a", 32) ^ -8370311226266574774L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("qo4nuc0cso5h", 32) ^ -5579792868365672271L),
                  (boolean)(0),
                  (boolean)((int)-964285024L ^ true)
               );
               aB.c(
                  5,
                  100,
                  2,
                  1,
                  0,
                  0
               );
               var2 = (963265815)
                     * (-808690267)
                     / 13
                     / (12)
                     * (677112021)
                  + (-359410675);
               break;
            case -331964519:
            default:
               if (var0 != null) {
                  var2 = 740876895;
                  var2 = fq.b(var2, -1639847715);
               } else {
                  var2 = -1163676656;
                  var2 = fq.a(var2, 1524304723);
               }
               break;
            case -331964518:
               if (var0.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = Math.max(Math.max(423197284, -1809393115), 574619748)
                     ^ -831086600;
               } else {
                  var2 = -1163676656;
                  var2 = fq.c(var2, 356184952);
               }
               break;
            case -331964517:
               var10000 = 0;
               var2 = Math.max((680703103) + 2081558438, -1303946292)
                  ^ -1079440787
                  ^ 1519967702;
               break label25;
            case -331964516:
               var10000 = 1;
               var2 = Math.max(680703103 + (2081558438), -1303946292)
                  ^ -1079440787
                  ^ 1519967702;
               break label25;
         }
      }

      switch (var2) {
         case 1467386999:
         default:
            return (boolean)var10000;
         case 1467387000:
            fV.d(
               (boolean)(0),
               100.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("u000accbnojb", 32) ^ 3521815265500979819L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dv92bofk8k8gl", 32) ^ 6941256230476849685L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4uljn7pm6o6r", 32) ^ 178652746468253915L),
               Double.longBitsToDouble(Long.parseUnsignedLong("a2i2oarsb694u", 32) ^ -2228903210008763234L),
               Double.longBitsToDouble(Long.parseUnsignedLong("deihhkbk7t85i", 32) ^ -2933477631523381070L),
               1,
               1,
               -1
            );
            return (boolean)(0);
      }
   }

}
