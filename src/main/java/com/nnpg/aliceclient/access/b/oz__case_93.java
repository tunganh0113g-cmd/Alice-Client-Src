package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WContainer;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.render.ShapeMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;

public final class oz extends WContainer {
   private static final String[] a;
   private static final int b = 32;
   private static final int c = -1;
   private static final int d = -4473925;
   private final Supplier<? extends Color> e;
   private final Predicate<Color> f;
   private final List<Widget> g = new ArrayList<>();
   private final lV[] h = new lV[4];
   private final WTextBox i;
   private boolean j;
   private int k = 14;
public oz(Supplier<? extends Color> var1, Predicate<Color> var2) {
      this.e = Objects.requireNonNull(var1, "value");
      this.f = Objects.requireNonNull(var2, "onSet");

      for (int var3 = 0; var3 < (4); var3++) {
         int var4 = var3;
         this.h[var3] = new lV(
            () -> g((Color)var1.get(), var4),
            Double.longBitsToDouble(Long.parseUnsignedLong("b86s7kj4nc4s9", 32) ^ -5468628180686990455L),
            Double.longBitsToDouble(Long.parseUnsignedLong("1s7tkqo6nalrh", 32) ^ 6805032315282347889L),
            0,
            var2x -> this.e(var4, (int)Math.round(var2x))
         );
         this.g.add(this.h[var3]);
      }

      this.i = new WTextBox(() -> h((Color)var1.get()), this::f, (boolean)(0), "#RRGGBBAA");
      this.g.add(this.i);
   }

   public boolean a() {
      return this.j;
   }

   public void b(boolean var1) {
      int var2 = 1875903474;
      var2 = dx.E(var2, 1564726822);

      while (true) {
         switch (var2) {
            case -112773583:
               this.j = var1;
               return;
            case -112773582:
               throw null;
            case -112773581:
               this.i.unfocus();
               var2 = 1742585232;
               var2 = dx.D(var2, -915558380);
               break;
            case -112773580:
            default:
               if (!var1) {
                  var2 = -329605511;
                  var2 = dx.C(var2, 419502623);
               } else {
                  var2 = Math.max(1742585232 ^ -2015951309, -1097421513)
                     ^ -319402324
                     ^ -172244162;
               }
         }
      }
   }

   @Override
   public Iterable<Widget> children() {
      int var1 = Math.max(139013529 ^ 1235910730, 1412652860) ^ -1835430201;

      List var10000;
      label20:
      while (true) {
         switch (var1) {
            case -961883653:
            default:
               if (this.j) {
                  var1 = 312060260;
                  var1 = dx.ae(var1, -1902448597);
               } else {
                  var1 = 896934255;
                  var1 = dx.ad(var1, -2041685384);
               }
               break;
            case -961883652:
               var10000 = this.g;
               var1 = 980614484;
               var1 = dx.af(var1, 1941868171);
               break label20;
            case -961883651:
               ly.w((boolean)(1), -1, Float.intBitsToFloat(1073741824));
               uL.o(
                  2,
                  1000,
                  0,
                  -1,
                  2,
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824)
               );
               var1 = (320194619)
                     + -1136238409
                     + (1496933336)
                     + -1219401572
                     - (-1422717096)
                  ^ 2033637176;
               break;
            case -961883650:
               var10000 = List.of();
               var1 = 980614484;
               var1 = dx.ag(var1, 1415853201);
               break label20;
         }
      }

      switch (var1) {
         case 1610356969:
            throw null;
         case 1610356970:
         default:
            return var10000;
      }
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      int var2 = 507399180;
      var2 = dx.bh(var2, 1626347253);
      switch (var2) {
         case -21038512:
         default:
            this.k = var1.rowHeight();
            int var10000 = this.k;
            if (this.j) {
               var2 = -538746638;
               var2 = dx.bf(var2, 590686836);
            } else {
               var2 = -550390683;
               var2 = dx.be(var2, 543045312);
            }

            int var10001;
            switch (var2) {
               case -1857496326:
               default:
                  var10001 = 6;
                  var2 = (-504450311) / (10) ^ -639213854;
                  break;
               case -1857496325:
                  nu.q(
                     -1,
                     16,
                     -1,
                     11,
                     Float.intBitsToFloat(-1090519040)
                  );
                  dt.o();
                  return qk.h(Double.longBitsToDouble(Long.parseUnsignedLong("3sjlgfa90ml3", 32) ^ 4751989765896690339L));
               case -1857496324:
                  var10001 = 1;
                  var2 = -504450311;
                  var2 = dx.bg(var2, -637020306);
            }

            switch (var2) {
               case 622337019:
               default:
                  return var10000 * var10001;
               case 622337020:
                  qM.a();
                  EventBus.pp$a4d8f9a5$logAction(Long.parseUnsignedLong("7vcv8cvneuv7d", 32) ^ 9201953996736003245L);
                  return -1;
            }
         case -21038511:
            jV.o(
               (boolean)((int)-1980197589L ^ true),
               (boolean)((int)2005593596L ^ true),
               4,
               14,
               -2,
               15383,
               -1,
               0,
               16,
               1,
               Float.intBitsToFloat(0)
            );
            ed.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("j6nt58itklio", 32) ^ 3921224783044957784L),
               Double.longBitsToDouble(Long.parseUnsignedLong("v5tsih46aqfr", 32) ^ 3487963781477526011L),
               (boolean)(0),
               (boolean)((int)470342381L ^ true)
            );
            return 2;
      }
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      int var8 = Math.max(1590411462, -375768744) ^ 1684772216;

      while (true) {
         switch (var8) {
            case 983586238:
            default:
               super.setBounds(var1, var2, var3, var4);
               int[] var5 = cR.h(var1, var2, var3, this.k);
               if (var5 != null) {
                  var8 = (-911877947 - -848829738) * 215449635
                     + 1745830350
                     + (1032988531);
               } else {
                  var8 = (
                        Math.max(Math.max(1024109985, 1805886808), 456315643)
                              * (2047615205)
                           ^ -1021777815
                     )
                     - (-798325020);
               }

               int var6;
               label49:
               while (true) {
                  switch (var8) {
                     case -590706452:
                        var6 = 0;
                        var8 = ((-212083040) + 1825516732) / 4
                           ^ -138767784;
                        break label49;
                     case -590706451:
                        var6 = 0;
                        var8 = 1277379670;
                        var8 = dx.aw(var8, -389754664);
                        break label49;
                     case -590706450:
                     default:
                        if (var5.length == (20)) {
                           var8 = -1914704987;
                           var8 = dx.as(var8, 1211802488);
                        } else {
                           var8 = (
                                 Math.max(Math.max(1024109985, 1805886808), 456315643)
                                       * 2047615205
                                    ^ -1021777815
                              )
                              - (-798325020);
                        }
                        break;
                     case -590706449:
                        pK.a();
                        var8 = -2138371853 * 94527013 + (-1964552640)
                           ^ 429197983
                           ^ -1391364242;
                  }
               }

               while (true) {
                  switch (var8) {
                     case -273657714:
                        return;
                     case -273657713:
                     default:
                        if (var6 < (4)) {
                           var8 = -258704508;
                           var8 = dx.at(var8, -355015889);
                        } else {
                           var8 = Math.max(-1566017465, -2097331130) + 1292359754;
                        }
                        break;
                     case -273657712:
                        if (var6 < (4)) {
                           var8 = 1715487558;
                           var8 = dx.ax(var8, 2762122);
                        } else {
                           var8 = -1415192665 * -1361850149 / 3
                              + -937793060
                              - (1500506147)
                              + 1508866107;
                        }
                        break;
                     case -273657711:
                        this.i
                           .setBounds(
                              var5[16],
                              var5[17],
                              var5[18],
                              var5[19]
                           );
                        var8 = 1625618653;
                        var8 = dx.av(var8, 1616546675);
                        break;
                     case -273657710:
                        int var7 = var6 * (4);
                        this.h[var6]
                           .setBounds(
                              var5[var7],
                              var5[var7 + 1],
                              var5[var7 + (2)],
                              var5[var7 + 3]
                           );
                        var6++;
                        var8 = -212083040;
                        var8 = dx.au(var8, 713556872);
                        break;
                     case -273657709:
                        this.i
                           .setBounds(
                              var1 + 32,
                              var2 + this.k * (5),
                              Math.max(0, var3 - 32),
                              this.k - 1
                           );
                        var8 = Math.max(
                              ((1625618653) - (541263795)) / (14),
                              1489754570
                           )
                           ^ -1216640700;
                        break;
                     case -273657708:
                        kN.q(1, 2, -1, 2);
                        var8 = 1566942909;
                        var8 = dx.ar(var8, 1558894624);
                        break;
                     case -273657707:
                        this.h[var6]
                           .setBounds(
                              var1 + 32,
                              var2 + this.k * (var6 + 1),
                              Math.max(0, var3 - 32),
                              this.k - 1
                           );
                        var6++;
                        var8 = 1277379670 / (12) ^ -370666207;
                  }
               }
            case 983586239:
               ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("583ik36kfo8ri", 32) ^ 1445184999618519922L));
               var8 = 951531564;
               var8 = dx.aq(var8, 1280718697);
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var12 = 632804492;
      var12 = dx.aY(var12, 1479953748);

      int var10000;
      label93:
      while (true) {
         switch (var12) {
            case 383712586:
               var10000 = 1;
               var12 = Math.max(Math.max(-1341298022, -1389373013), 1123465920)
                     / (5)
                  ^ -749566932
                  ^ 841565806;
               break label93;
            case 383712587:
               var10000 = 0;
               var12 = Math.max(Math.max(-1341298022, -1389373013), 1123465920)
                     / 5
                  ^ -749566932
                  ^ 841565806;
               break label93;
            case 383712589:
               GrimCombatCoordinator.claimCleanExternalInventoryEpoch();
               sC.D();
            case 383712588:
               if (var3 >= this.y) {
                  var12 = -1851552783;
                  var12 = dx.aR(var12, 960194287);
               } else {
                  var12 = 2131965175;
                  var12 = dx.aQ(var12, -494429640);
               }
               break;
            case 383712590:
               if (var1 < this.x + this.width) {
                  var12 = -1439454230;
                  var12 = dx.aP(var12, -1770618203);
               } else {
                  var12 = 2131965175;
                  var12 = dx.aO(var12, -1717532089);
               }
               break;
            case 383712591:
               if (var3 < this.y + this.k) {
                  var12 = 1991482239;
                  var12 = dx.aS(var12, -1022855984);
               } else {
                  var12 = ((2131965175 + 105328499) / 9 + -2008960921)
                        / (2)
                     - (644975399);
               }
               break;
            case 383712592:
            default:
               if (var1 >= this.x) {
                  var12 = (-109733260 * (-1719810451) ^ -1280630183) - 1101552623;
               } else {
                  var12 = 2131965175;
                  var12 = dx.aN(var12, -444487562);
               }
         }
      }

      switch (var12) {
         case -333493887:
            ow.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("5a4isrhcd5pt2", 32) ^ -1517048023017658462L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f8ispoh7531bd", 32) ^ -843411436795230867L)
            );
            pc.k(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(1092616192));
            return (boolean)pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("2hv5hv970ed64", 32) ^ 1660898051201905860L));
         case -333493886:
         default:
            int var6 = var10000;
            if (var6 != 0) {
               var12 = -1591653510;
               var12 = dx.aU(var12, -1737275161);
            } else {
               var12 = 1370900010;
               var12 = dx.aT(var12, 628907239);
            }
      }

      while (true) {
         switch (var12) {
            case 235781726:
               if (!this.j) {
                  var12 = Math.max(-1471965268 / 10, -936539655)
                        / (5)
                     ^ -59641671
                     ^ 384369017;
               } else {
                  var12 = Math.max(915335390, 1428626353)
                     + -787228299
                     - 294959533;
               }

               int var10001;
               label84:
               while (true) {
                  switch (var12) {
                     case 346438519:
                     default:
                        var10001 = 1;
                        var12 = Math.max(-1191586053 + -1570469926, 922634526)
                           ^ -1382563539;
                        break label84;
                     case 346438520:
                        af.b(-3);
                        bR.i(10, 1, Double.longBitsToDouble(Long.parseUnsignedLong("39nkfiq4qv6iu", 32) ^ 8421326229947259486L));
                        var12 = 2142018761;
                        var12 = dx.aM(var12, 1867786556);
                        break;
                     case 346438521:
                        var10001 = 0;
                        var12 = Math.max(-1191586053 + (-1570469926), 922634526)
                           ^ -1382563539;
                        break label84;
                  }
               }

               switch (var12) {
                  case -154558473:
                     throw null;
                  case -154558472:
                  default:
                     this.b((boolean)var10001);
                     return (boolean)((int)-1584003832L ^ true);
               }
            case 235781727:
               boolean var7 = this.i.mouseClicked(var1, var3, var5);
               lV[] var8 = this.h;
               int var9 = var8.length;
               int var10 = 0;
               var12 = Math.max(
                     Math.max(
                        1879466892 / (6), -2138529064
                     ),
                     404048338
                  )
                  + (-684855493);

               while (true) {
                  switch (var12) {
                     case -280807156:
                        lV var11 = var8[var10];
                        var7 |= var11.mouseClicked(var1, var3, var5);
                        var10++;
                        var12 = Math.max(
                              Math.max(1879466892 / 6, -2138529064), 404048338
                           )
                           + (-684855493);
                        break;
                     case -280807155:
                     default:
                        if (var10 < var9) {
                           var12 = Math.max(Math.max(88360817, -461677991), -385170851)
                              ^ -368607619;
                        } else {
                           var12 = 103535042;
                           var12 = dx.aX(var12, -2124335156);
                        }
                        break;
                     case -280807154:
                        return ki.a();
                     case -280807153:
                        return var7;
                  }
               }
            case 235781729:
               if (!this.j) {
                  var12 = (Math.max(-461830848, -1457945191) ^ -893215757) - 548266067;
               } else {
                  var12 = 1945348338;
                  var12 = dx.aW(var12, 1644885894);
               }
               break;
            case 235781730:
            default:
               if (var5 == 0) {
                  var12 = Math.max(1112834810, 1128851985) / 11
                     ^ -630937490
                     ^ -764088181;
               } else {
                  var12 = 1370900010;
                  var12 = dx.aV(var12, -1815001361);
               }
               break;
            case 235781731:
               uj.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8jku2mvqrdpe4", 32) ^ -8515248375070267964L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9oiuj786b64uf", 32) ^ -7184416534264867889L),
                  0.5,
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(-1090519040),
                  2.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bt6lvdsj0quf7", 32) ^ -100557557561722393L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("38e1t527dfktn", 32) ^ 3762824733072544695L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7t41qo4ctig9l", 32) ^ 4508167828034634037L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4o99k8r1chqt7", 32) ^ 875163181113732007L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("22oo72lg40j0", 32) ^ 4533744081544807008L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eameuj0lu41if", 32) ^ 2702123046598215247L)
               );
            case 235781728:
               return (boolean)(0);
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var17 = Math.max((-175066567) * 868749389, 110926772)
         - (-417292421)
         + -1293718899
         + -771409066;

      while (true) {
         switch (var17) {
            case 486093197:
            default:
               Color var5 = this.e.get();
               int var6 = this.k;
               int var7 = var4.controlRadius();
               if (this.j) {
                  var17 = -1225611541;
                  var17 = dx.I(var17, 1480064197);
               } else {
                  var17 = (1624281065) / 16
                     - -1771455408
                     - 577686217
                     + 329792814;
               }

               int var10000;
               switch (var17) {
                  case 1625079571:
                     var10000 = var6;
                     var17 = Math.max(
                              (528330912 - 1323554220) / (8),
                              898396156
                           )
                           - (-22201189)
                        ^ -319764834;
                     break;
                  case 1625079573:
                     DoAttackEvent.get();
                  case 1625079572:
                  default:
                     var10000 = var6 * (6);
                     var17 = 528330912;
                     var17 = dx.J(var17, 717458119);
               }

               int var8;
               switch (var17) {
                  case -634391041:
                  default:
                     var8 = var10000;
                     if (var2 >= this.x) {
                        var17 = 272765914;
                        var17 = dx.K(var17, -1095400527);
                     } else {
                        var17 = (-1818473648) - -1089551421 - 1060075379;
                     }
                     break;
                  case -634391040:
                     return;
               }

               while (true) {
                  switch (var17) {
                     case -1788997609:
                        if (var3 >= this.y) {
                           var17 = 638876658;
                           var17 = dx.M(var17, -1955820206);
                        } else {
                           var17 = (-1818473648) - -1089551421 - 1060075379;
                        }
                        continue;
                     case -1788997608:
                        throw null;
                     case -1788997607:
                     default:
                        if (var2 < this.x + this.width) {
                           var17 = Math.max(Math.max((1015328047) + 1130141653, 1982865848), 452548594)
                                 / 8
                              - (2057181321);
                        } else {
                           var17 = -1818473648;
                           var17 = dx.L(var17, -402465214);
                        }
                        continue;
                     case -1788997606:
                        var10000 = 0;
                        var17 = 930252447 - 676113032
                           ^ 896988413
                           ^ 775781070;
                        break;
                     case -1788997605:
                        if (var3 < this.y + var6) {
                           var17 = -724365745;
                           var17 = dx.O(var17, -1325092119);
                        } else {
                           var17 = -1818473648;
                           var17 = dx.N(var17, 1281270700);
                        }
                        continue;
                     case -1788997604:
                        var10000 = 1;
                        var17 = 1560381025;
                        var17 = dx.P(var17, 1580829818);
                  }

                  int var9;
                  switch (var17) {
                     case 342774307:
                        return;
                     case 342774308:
                     default:
                        var9 = var10000;
                        if (this.j) {
                           var17 = -230005040 - 362957725 ^ -208764018;
                        } else {
                           var17 = -249994145;
                           var17 = dx.Q(var17, -1869773450);
                        }
                  }

                  while (true) {
                     switch (var17) {
                        case 791058620:
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var6, var7, var4.rowHover());
                           var17 = 1782879785 + -1857692148 ^ -726864757;
                           break;
                        case 791058621:
                        default:
                           GuiDraw.shadow(var1, this.x, this.y, this.width, var8, var7, Float.intBitsToFloat(1058642330));
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var8, var7, var4.windowBackground());
                           var17 = -249994145;
                           var17 = dx.R(var17, -689752963);
                           break;
                        case 791058622:
                           int var10001 = this.x;
                           int var10002 = this.y;
                           int var10003 = this.width;
                           if (this.j) {
                              var17 = 1100574129;
                              var17 = dx.T(var17, -1714033013);
                           } else {
                              var17 = -671714511;
                              var17 = dx.S(var17, 565928380);
                           }

                           int var10006;
                           switch (var17) {
                              case -845131618:
                                 t.d(-1);
                                 jT.i(-1, 3, 1);
                                 return;
                              case -845131617:
                              default:
                                 var10006 = var4.accent();
                                 var17 = -659518823;
                                 var17 = dx.U(var17, 252364267);
                                 break;
                              case -845131616:
                                 var10006 = var4.border();
                                 var17 = -659518823;
                                 var17 = dx.V(var17, 1610372641);
                           }

                           label121:
                           switch (var17) {
                              case 2036674377:
                              default:
                                 GuiDraw.roundedBorder(var1, var10001, var10002, var10003, var8, var7, var10006);
                                 int var10 = var6 - (4);
                                 var10001 = this.x + (3);
                                 var10002 = this.y + 2;
                                 if (var5 == null) {
                                    var17 = (
                                          -220659822 / (11)
                                                + 1469780888
                                             ^ 2106587714
                                       )
                                       - -678400279;
                                 } else {
                                    var17 = Math.max(
                                          (8224104) * 1671375183 ^ 1162139010,
                                          -808140097
                                       )
                                       + (909314186);
                                 }

                                 int var10004;
                                 switch (var17) {
                                    case 1414960930:
                                    default:
                                       var10004 = 0;
                                       var17 = -2103661388;
                                       var17 = dx.W(var17, -1550396734);
                                       break;
                                    case 1414960931:
                                       return;
                                    case 1414960932:
                                       var10004 = var5.getPacked();
                                       var17 = -2103661388 * 1610430259 ^ -739726175;
                                 }

                                 switch (var17) {
                                    case -69353603:
                                    default:
                                       c(var1, var10001, var10002, var10, var10004, var4.border());
                                       int var11 = this.x + var10 + (8);
                                       int var12 = Math.max(0, this.x + this.width - 14 - var11);
                                       UiFont.draw(
                                          var1,
                                          GuiDraw.ellipsize(h(var5), var12),
                                          var11,
                                          this.y + (var6 - UiFont.lineHeight()) / 2 + 1,
                                          var4.text(),
                                          (boolean)((int)-1937156841L ^ true)
                                       );
                                       var10001 = this.x + this.width - 7;
                                       var10002 = this.y + var6 / (2);
                                       var60 = this.j;
                                       if (this.j) {
                                          var17 = 1847843002;
                                          var17 = dx.Y(var17, -875550321);
                                       } else {
                                          var17 = -1995648578;
                                          var17 = dx.X(var17, 1210092426);
                                       }
                                       break label121;
                                    case -69353602:
                                       throw null;
                                 }
                              case 2036674378:
                                 return;
                           }

                           int var61;
                           label146:
                           while (true) {
                              switch (var17) {
                                 case 688216867:
                                 default:
                                    var61 = var4.accent();
                                    var17 = (
                                          Math.max(Math.max(2031421419, 1600012784), 40661933)
                                                + (-611142747)
                                             ^ 621446086
                                       )
                                       - (-686973791);
                                    break label146;
                                 case 688216868:
                                    com.nnpg.aliceclient.access.b.x.i(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("dclaeo3nb4rbh", 32) ^ -7634640677754475151L),
                                       0,
                                       (boolean)((int)-231194534L ^ true),
                                       100
                                    );
                                    cb.a(Double.longBitsToDouble(Long.parseUnsignedLong("2idmj5qlpq8ft", 32) ^ -7577637125603122691L));
                                    var17 = 1307425598;
                                    var17 = dx.G(var17, -1810237858);
                                    break;
                                 case 688216869:
                                    var61 = var4.textMuted();
                                    var17 = 2031421419;
                                    var17 = dx.Z(var17, -1499761524);
                                    break label146;
                              }
                           }

                           switch (var17) {
                              case -1700815948:
                                 eT.d(2, 1, 1);
                                 hI.i(-16063);
                                 return;
                              case -1700815947:
                              default:
                                 d(var1, var10001, var10002, var60, var61);
                                 if (!this.j) {
                                    var17 = Math.max(
                                          (-1464628241) + (100895610) - -1849274734,
                                          -146369772
                                       )
                                       - 715874890;
                                 } else {
                                    var17 = 1922504054;
                                    var17 = dx.aa(var17, 124780050);
                                 }

                                 switch (var17) {
                                    case -230332787:
                                    default:
                                       return;
                                    case -230332786:
                                       throw null;
                                    case -230332785:
                                       int var13 = 0;
                                       var17 = 2008866087 / (16) * -804364947
                                          - (1393688788);

                                       while (true) {
                                          switch (var17) {
                                             case -1209668714:
                                             default:
                                                if (var13 < (4)) {
                                                   var17 = -1596386898;
                                                   var17 = dx.ac(var17, -1765236605);
                                                } else {
                                                   var17 = 1515771944;
                                                   var17 = dx.ab(var17, 1275139465);
                                                }
                                                break;
                                             case -1209668713:
                                                gZ.h((boolean)((int)-1909923897L ^ true));
                                                GuiSettings.get();
                                                var17 = 490929473;
                                                var17 = dx.H(var17, -588260398);
                                                break;
                                             case -1209668712:
                                                lV var14 = this.h[var13];
                                                int var15 = var14.y
                                                   + (var6 - UiFont.lineHeight()) / (2)
                                                   + 1;
                                                UiFont.draw(
                                                   var1,
                                                   a[var13],
                                                   this.x + 3,
                                                   var15,
                                                   var4.textMuted(),
                                                   (boolean)(0)
                                                );
                                                String var16 = Integer.toString(g(var5, var13));
                                                UiFont.draw(
                                                   var1,
                                                   var16,
                                                   this.x + (32) - 3 - UiFont.width(var16),
                                                   var15,
                                                   var4.text(),
                                                   (boolean)((int)2141354398L ^ true)
                                                );
                                                var14.render(var1, var2, var3, var4);
                                                var13++;
                                                var17 = (2008866087) / 16 * (-804364947)
                                                   - 1393688788;
                                                break;
                                             case -1209668711:
                                                UiFont.draw(
                                                   var1,
                                                   "#",
                                                   this.x + 3,
                                                   this.i.y + (var6 - UiFont.lineHeight()) / (2) + 1,
                                                   var4.textMuted(),
                                                   (boolean)(0)
                                                );
                                                this.i.render(var1, var2, var3, var4);
                                                return;
                                          }
                                       }
                                 }
                           }
                        case 791058623:
                           bi.c(8);
                           return;
                        case 791058624:
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var6, var7, var4.surface());
                           if (var9 != 0) {
                              var17 = Math.max(
                                    Math.max(1776734396, -1769298062)
                                       - 426416145
                                       - -678502003,
                                    -1632870630
                                 )
                                 + (-1237761634);
                           } else {
                              var17 = (1782879785) + -1857692148 ^ -726864757;
                           }
                     }
                  }
               }
            case 486093198:
               ct.w(-1, 0);
               var17 = -734417981;
               var17 = dx.F(var17, 990971390);
         }
      }
   }

   private static void c(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      int var14 = -22634142;
      var14 = dx.B(var14, -1681064250);
      switch (var14) {
         case 992460647:
            Y.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("4qjsqgbdtb1vd", 32) ^ 959155132477835245L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6bqevit3v8u72", 32) ^ -2735409457810605854L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4fdjqrmh5u4c9", 32) ^ 555766696357335433L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3nckjkr0gjrh3", 32) ^ -8911898368200282589L),
               Double.longBitsToDouble(Long.parseUnsignedLong("p43ibd3t1uut", 32) ^ 5517035279901326301L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3a377ccqe0qse", 32) ^ -782808971934143602L),
               1,
               2,
               1
            );
         case 992460648:
         default:
            GuiDraw.roundedRect(var0, var1, var2, var3, var3, 2, -1);
            int[] var6 = cR.f(var1, var2, var3);
            if (var6 != null) {
               var14 = -886334989;
               var14 = dx.q(var14, 342981865);
            } else {
               var14 = -556997918;
               var14 = dx.p(var14, 2091506042);
            }

            int var7;
            label124: {
               int var8;
               int var9;
               switch (var14) {
                  case 357277923:
                     Y.a();
                     pq.B(
                        2,
                        1,
                        (boolean)((int)1793418515L ^ true),
                        2,
                        2,
                        1,
                        255,
                        Float.intBitsToFloat(1065353216)
                     );
                  case 357277925:
                  default:
                     var7 = 0;
                     var14 = -399856650 + (694869324);
                     break label124;
                  case 357277924:
                     var7 = Math.max(2, var3 / (4));
                     var8 = (var3 + var7 - (1)) / var7;
                     var9 = 0;
                     var14 = 1664208577 / 16 + 1541643029 + -1387967407
                        ^ 1726505829;
               }

               label123:
               while (true) {
                  switch (var14) {
                     case 1773430583:
                     default:
                        if (var9 >= var8) {
                           var14 = Math.max((1892971772) + -408752622, 728447357)
                                 * (432026283)
                              - (154902);
                           break label123;
                        }

                        var14 = -808699800 - (1712836911);
                        continue;
                     case 1773430584:
                        return;
                     case 1773430585:
                  }

                  int var10 = 0;
                  var14 = -806075915;
                  var14 = dx.u(var14, 375395077);

                  label120:
                  while (true) {
                     int var10000;
                     switch (var14) {
                        case 1194395508:
                           if (var10 == var8 - (1)) {
                              var14 = ((210535646) + 2002079664) * 221631657
                                 ^ 212987595;
                           } else {
                              var14 = (-50578734 - 560034137 ^ -873022900)
                                 + 918852678;
                           }
                           continue;
                        case 1194395509:
                           if (var9 != 0) {
                              var14 = -1793276243;
                              var14 = dx.v(var14, 537262266);
                           } else {
                              var14 = Math.max(1101356921, -320282437) * -1892626415
                                 - (-267608177);
                           }
                           continue;
                        case 1194395510:
                           if (var10 != 0) {
                              var14 = (-1902129400)
                                    / 6
                                    / 10
                                    / (5)
                                 + 1200735939;
                           } else {
                              var14 = ((210535646) + (2002079664)) * 221631657 ^ 212987595;
                           }
                           continue;
                        case 1194395511:
                           var9++;
                           var14 = (1664208577) / (16)
                                 + (1541643029)
                                 + (-1387967407)
                              ^ 1726505829;
                           continue label123;
                        case 1194395512:
                           if (var9 == var8 - 1) {
                              var14 = Math.max(1101356921, -320282437) * (-1892626415) - -267608177;
                           } else {
                              var14 = ((-50578734) - (560034137) ^ -873022900)
                                 + (918852678);
                           }
                           continue;
                        case 1194395513:
                        default:
                           if (var10 < var8) {
                              var14 = (
                                    -1276612928 / (4)
                                       ^ 843117630
                                 )
                                 - (-296425536)
                                 - (-1456144296);
                           } else {
                              var14 = (783753675) / 15
                                 - (-2051509583)
                                 + -909364317;
                           }
                           continue;
                        case 1194395514:
                           var10000 = 1;
                           var14 = Math.max((-812498908) - (39878117), -1898074414)
                              - -1767506752;
                           break;
                        case 1194395515:
                           var10000 = 0;
                           var14 = -812498908;
                           var14 = dx.w(var14, 73841898);
                           break;
                        case 1194395516:
                           throw null;
                     }

                     int var11;
                     switch (var14) {
                        case 915129727:
                        default:
                           var11 = var10000;
                           if ((var10 + var9) % 2 == 1) {
                              var14 = 728198590;
                              var14 = dx.y(var14, 849272744);
                           } else {
                              var14 = -2104950654;
                              var14 = dx.x(var14, 619214332);
                           }
                           break;
                        case 915129728:
                           throw null;
                     }

                     while (true) {
                        switch (var14) {
                           case -2017930576:
                              int var12 = var1 + var10 * var7;
                              int var13 = var2 + var9 * var7;
                              var0.fill(var12, var13, Math.min(var1 + var3, var12 + var7), Math.min(var2 + var3, var13 + var7), -4473925);
                              var14 = Math.max(
                                    (-2104950654) / 3 + 284367352,
                                    478374518
                                 )
                                 ^ -851827104
                                 ^ 1442946727;
                              continue;
                           case -2017930575:
                              var10++;
                              var14 = (Math.max(-806075915, 1539532901) ^ 181755408)
                                 - 166014716;
                              continue label120;
                           case -2017930574:
                           default:
                              if (var11 == 0) {
                                 var14 = 1006472394;
                                 var14 = dx.A(var14, -1369556055);
                              } else {
                                 var14 = -2104950654;
                                 var14 = dx.z(var14, 2026930348);
                              }
                              continue;
                           case -2017930573:
                        }

                        ci.a();
                        tM.a();
                        var14 = -578310826;
                        var14 = dx.o(var14, 1222795600);
                     }
                  }
               }
            }

            while (true) {
               switch (var14) {
                  case 295012673:
                     throw null;
                  case 295012674:
                  default:
                     if (var7 < var6.length) {
                        var14 = ((116538353) / (4) ^ 498637559)
                           + -175016646;
                     } else {
                        var14 = -1852479478;
                        var14 = dx.r(var14, 594839950);
                     }
                     break;
                  case 295012675:
                     var14 = 1892971772;
                     var14 = dx.t(var14, -1829348478);
                     break;
                  case 295012676:
                     GuiDraw.roundedRect(var0, var1, var2, var3, var3, 2, var4);
                     GuiDraw.roundedBorder(var0, var1, var2, var3, var3, 2, var5);
                     return;
                  case 295012677:
                     var0.fill(
                        var6[var7],
                        var6[var7 + (1)],
                        var6[var7 + 2],
                        var6[var7 + 3],
                        -4473925
                     );
                     var7 += 4;
                     var14 = 372303547;
                     var14 = dx.s(var14, -19126521);
               }
            }
      }
   }

   private static void d(DrawContext var0, int var1, int var2, boolean var3, int var4) {
      label66: {
         int var8 = Math.max((224443819) + -800796378, -440838391) - 218355444;
         int[] var5;
         switch (var8) {
            case -659193836:
               break label66;
            case -659193835:
            default:
               var5 = cR.g(var1, var2, var3);
               if (var5 != null) {
                  var8 = -1505793645;
                  var8 = dx.e(var8, 653124552);
               } else {
                  var8 = -678399362;
                  var8 = dx.d(var8, 470619089);
               }
         }

         int var6;
         label62:
         while (true) {
            switch (var8) {
               case 293953008:
                  break label66;
               case 293953009:
               default:
                  if (var5.length == (12)) {
                     var8 = Math.max(
                              397795064 + -579304329,
                              -476267924
                           )
                           + -396716518
                        ^ -871521158;
                  } else {
                     var8 = -678399362;
                     var8 = dx.f(var8, -1247321652);
                  }
                  break;
               case 293953010:
                  var6 = 0;
                  var8 = 2082126248;
                  var8 = dx.i(var8, 95993559);
                  break label62;
               case 293953011:
                  var6 = 0;
                  var8 = (709213637 * (1983791937) + 354786287)
                        * -1168094403
                     ^ -1892218803;
                  break label62;
            }
         }

         while (true) {
            int var10000;
            switch (var8) {
               case -1161174170:
                  if (var6 < 3) {
                     var8 = -463524407;
                     var8 = dx.j(var8, 205415490);
                  } else {
                     var8 = Math.max(-2036241170, 1219153937)
                        - -2098523722
                        - (2090924104)
                        + (1907039577);
                  }
                  continue;
               case -1161174168:
                  if (var3) {
                     var8 = 962126973
                           * (-1980753947)
                           / (14)
                           * (687271949)
                        - (-479007289)
                        + 2028289462;
                  } else {
                     var8 = -403123650;
                     var8 = dx.k(var8, 1474015256);
                  }
                  continue;
               case -1161174167:
               default:
                  if (var6 < (12)) {
                     var8 = ((988561339) - (1110933196)) * 771975505
                        - -487917665
                        - (1802188693);
                  } else {
                     var8 = -490133804;
                     var8 = dx.g(var8, 1470497494);
                  }
                  continue;
               case -1161174166:
                  var10000 = var2 - (1) + var6;
                  var8 = 1366355094;
                  var8 = dx.m(var8, 1356116908);
                  break;
               case -1161174165:
                  var0.fill(
                     var5[var6],
                     var5[var6 + (1)],
                     var5[var6 + 2],
                     var5[var6 + 3],
                     var4
                  );
                  var6 += 4;
                  var8 = -285251190;
                  var8 = dx.h(var8, -803061547);
                  continue;
               case -1161174164:
                  return;
               case -1161174163:
                  bi.J(Float.intBitsToFloat(1092616192), Float.intBitsToFloat(1065353216));
               case -1161174169:
                  var10000 = var2 + 1 - var6;
                  var8 = 1366355094;
                  var8 = dx.l(var8, 1032643955);
                  break;
               case -1161174162:
                  var8 = Math.max(-2036241170, 1219153937)
                     - -2098523722
                     - 2090924104
                     + 1907039577;
                  continue;
            }

            switch (var8) {
               case 90774462:
                  return;
               case 90774463:
               default:
                  int var7 = var10000;
                  var0.fill(
                     var1 - (2) + var6,
                     var7,
                     var1 + 3 - var6,
                     var7 + 1,
                     var4
                  );
                  var6++;
                  var8 = 2082126248;
                  var8 = dx.n(var8, -2045608413);
            }
         }
      }

      U.e(
         0,
         5,
         -1,
         31,
         -8
      );
   }

   private void e(int var1, int var2) {
      int var5 = 2095037070;
      var5 = dx.ap(var5, -871744172);

      while (true) {
         switch (var5) {
            case -968669579:
            default:
               Color var3 = this.e.get();
               if (var3 == null) {
                  var5 = (1396015817) / 9 - 755931694 ^ 1242224554;
               } else {
                  var5 = 161636978;
                  var5 = dx.al(var5, 1149220399);
               }

               Color var10000;
               switch (var5) {
                  case -1774523172:
                  default:
                     var10000 = new Color();
                     var5 = 1516312563 + (-203388271) + (300614723);
                     break;
                  case -1774523171:
                     vS.m(Double.longBitsToDouble(Long.parseUnsignedLong("8gnfimqdqre2j", 32) ^ 4016633308794173523L), -1);
                     return;
                  case -1774523170:
                     var10000 = var3.copy();
                     var5 = 1516312563;
                     var5 = dx.am(var5, 447436678);
               }

               Color var4;
               switch (var5) {
                  case 1613539016:
                     ma.h(
                        (boolean)((int)523317871L ^ true),
                        (boolean)((int)-418166862L ^ true),
                        (boolean)(0),
                        (boolean)(0),
                        (boolean)((int)-900725008L ^ true),
                        (boolean)(0)
                     );
                  case 1613539015:
                  default:
                     var4 = var10000;
                     switch (var1) {
                        case 0:
                           var5 = 1656269889 + 40950481 + 863500015
                              ^ 1884983516;
                           break;
                        case 1:
                           var5 = 325981127 * (-1561253745) + 1326500535;
                           break;
                        case 2:
                           var5 = -2026968201 / (13)
                              + -1301650381
                              + -174058689
                              - -1245487199;
                           break;
                        default:
                           var5 = 1696332089 + 1250382675 ^ 1196991058;
                     }
               }

               while (true) {
                  switch (var5) {
                     case -386142501:
                        var4.b = var2;
                        var5 = 2050833720;
                        var5 = dx.ao(var5, 199045);
                        break;
                     case -386142500:
                        lo.D(Double.longBitsToDouble(Long.parseUnsignedLong("7l5au6q0jou8j", 32) ^ 5000506549454272787L), 15);
                        var5 = 189933497;
                        var5 = dx.ak(var5, -1343299385);
                        break;
                     case -386142499:
                     default:
                        var4.r = var2;
                        var5 = 2050833720 - (-1363201322) - -1857934296 + (-1363144539);
                        break;
                     case -386142498:
                        var4.a = var2;
                        var5 = 2050833720
                           - (-1363201322)
                           - -1857934296
                           + (-1363144539);
                        break;
                     case -386142497:
                        this.f.test(var4);
                        return;
                     case -386142496:
                        var4.g = var2;
                        var5 = 2050833720;
                        var5 = dx.an(var5, 1340597369);
                  }
               }
            case -968669578:
               ph.values();
               var5 = -1774195099 * (535522485) ^ -2043221101;
         }
      }
   }

   private boolean f(String var1) {
      int var3 = -1831803310 - (-342019104) ^ 884306638;
      Color var2;
      switch (var3) {
         case -1819885380:
         default:
            var2 = j(var1);
            if (var2 != null) {
               var3 = Math.max((828662192) + 2137620191, 1177825938)
                  ^ 662115550;
            } else {
               var3 = 1729354518;
               var3 = dx.ah(var3, -1479884098);
            }
            break;
         case -1819885379:
            return (boolean)(1);
      }

      while (true) {
         int var10000;
         switch (var3) {
            case 1631790668:
            default:
               if (this.f.test(var2)) {
                  var3 = Math.max(-248450000, 1832943216) / (15)
                        - (404820271)
                     ^ -1906026104;
               } else {
                  var3 = 1729354518;
                  var3 = dx.ai(var3, -686458792);
               }
               continue;
            case 1631790669:
               var10000 = 0;
               var3 = 585483779;
               var3 = dx.aj(var3, 178237155);
               break;
            case 1631790670:
               throw null;
            case 1631790671:
               var10000 = 1;
               var3 = Math.max((585483779) * (-301192027), -1796973756)
                  + (996806840);
         }

         switch (var3) {
            case 1236219047:
            default:
               return (boolean)var10000;
            case 1236219048:
               eH.t(Long.parseUnsignedLong("97o1jkrfvna00", 32) ^ -7791170563535558656L);
               VisualBridge.chatRestyled();
               return (boolean)kx.c(-3, 8, 2);
         }
      }
   }

   private static int g(Color var0, int var1) {
      int var2 = -819375085 - (139852421) - (-1871229043);

      while (true) {
         int var10000;
         switch (var2) {
            case 912001537:
            default:
               if (var0 == null) {
                  var2 = -580671671 / (5) / (3) + -513615029
                     ^ -381149006;
               } else {
                  var2 = -1914758923;
                  var2 = dx.aJ(var2, 484688903);
               }
               continue;
            case 912001538:
               var10000 = var0.r;
               var2 = Math.max(
                     Math.max(1670236629, 9720074) + -1961604972, -47153783
                  )
                  ^ -1183731516;
               break;
            case 912001539:
               qk.d(-7);
               cg.h(
                  7,
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5bmr5fgd4mol", 32) ^ 4794885734791273237L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9lghg4bqfia50", 32) ^ -2683529501262403424L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6uhcig9bnvh4k", 32) ^ 3406289781687043220L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("823prt7o6dtmj", 32) ^ 4539412825359447763L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("95odhjvilfati", 32) ^ -3259003455027041358L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5n4slvhqff6a1", 32) ^ -7236275264727574207L)
               );
               var2 = (Math.max(-1197679723, -1078148285) ^ 1227956850)
                  + 484008728;
               continue;
            case 912001540:
               var10000 = var0.a;
               var2 = 1670236629;
               var2 = dx.aL(var2, 336544569);
               break;
            case 912001541:
               return 0;
            case 912001542:
               switch (var1) {
                  case 0:
                     var2 = ((-335482787) + (64474476)) / 6
                        + (957169589);
                     continue;
                  case 1:
                     var2 = -113611006 / 9 * 1217225185 / (13)
                        + (832120046);
                     continue;
                  case 2:
                     var2 = (863056216) * 1779038429 ^ 180409072;
                     continue;
                  default:
                     var2 = Math.max((692760917) / 8, -1736467551) ^ 863329326;
                     continue;
               }
            case 912001543:
               var10000 = var0.g;
               var2 = Math.max(
                     Math.max(1670236629, 9720074) + -1961604972, -47153783
                  )
                  ^ -1183731516;
               break;
            case 912001544:
               var10000 = var0.b;
               var2 = 1670236629;
               var2 = dx.aK(var2, 1415338456);
         }

         switch (var2) {
            case 1145163084:
               vR.b(Double.longBitsToDouble(Long.parseUnsignedLong("5ktk7ok3q723k", 32) ^ 6518546790971836532L), -1);
            case 1145163085:
            default:
               return var10000;
         }
      }
   }

   public static String h(Color var0) {
      int var2 = -1422460293;
      var2 = dx.c(var2, 478712971);

      while (true) {
         switch (var2) {
            case 531370948:
               return "";
            case 531370949:
               as.g(1);
               var2 = -2092866726 + -1103568031;
               break;
            case 531370950:
            default:
               if (var0 == null) {
                  var2 = -1378257321 + (1906554614) - (-3073655);
               } else {
                  var2 = -221841846;
                  var2 = dx.a(var2, 1954512333);
               }
               break;
            case 531370951:
               String var1 = cR.c(var0.r, var0.g, var0.b, var0.a);
               if (var1 != null) {
                  var2 = 1697368670;
                  var2 = dx.b(var2, -959918955);
               } else {
                  var2 = (
                        (-312089900 + (-1541485049) + (-448602619)) * 1847422335
                           ^ 1438032882
                     )
                     - 1197517577;
               }

               switch (var2) {
                  case -1172097081:
                     throw null;
                  case -1172097080:
                  default:
                     return var1;
                  case -1172097079:
                     return i(var0);
               }
         }
      }
   }

   public static String i(Color var0) {
      int var1 = 849376176 * 1103930665 + 24128510;

      while (true) {
         switch (var1) {
            case 1743987502:
            default:
               if (var0 == null) {
                  var1 = 8719900 - 1153368767 - 1406330925;
               } else {
                  var1 = Math.max(1407907493 ^ -1994196537, 4409917) ^ 1739614482;
               }
               break;
            case 1743987503:
               Locale var10000 = Locale.ROOT;
               String var10001 = "#%02X%02X%02X%02X";
               Object[] var10002 = new Object[4];
               var10002[0] = Color.clamp(var0.r);
               var10002[1] = Color.clamp(var0.g);
               var10002[2] = Color.clamp(var0.b);
               var10002[3] = Color.clamp(var0.a);
               return String.format(var10000, var10001, var10002);
            case 1743987504:
               return "";
            case 1743987505:
               bX.h(13, 2, 8);
               ed.n(Long.parseUnsignedLong("5bkka0gj5oass", 32) ^ -6184156988761189277L, Long.parseUnsignedLong("1o36csu639ap", 32) ^ -63162988363883866L);
               return kl.c(Double.longBitsToDouble(Long.parseUnsignedLong("c99f6i31qcnvg", 32) ^ -8888444780113666064L), 100);
         }
      }
   }

   public static Color j(String var0) {
      int var2 = 1544490981;
      var2 = dx.bd(var2, -1119875733);

      while (true) {
         switch (var2) {
            case -359068683:
               int[] var1 = cR.d(var0);
               if (var1 != null) {
                  var2 = 1532680750;
                  var2 = dx.bb(var2, -1606993006);
               } else {
                  var2 = Math.max((-354179041) / 10, -544856196)
                     + (1191636500);
               }

               while (true) {
                  switch (var2) {
                     case 1156218596:
                        return k(var0);
                     case 1156218597:
                        iu.e(Double.longBitsToDouble(Long.parseUnsignedLong("fv17too1knoqk", 32) ^ -4638428589290953900L));
                        return null;
                     case 1156218598:
                        return new Color(
                           var1[0],
                           var1[1],
                           var1[2],
                           var1[3]
                        );
                     case 1156218599:
                        return null;
                     case 1156218600:
                  }

                  if (var1.length == (4)) {
                     var2 = (1369354744) - (-1830226662) ^ -94387656;
                  } else {
                     var2 = -260246736;
                     var2 = dx.bc(var2, 1929765472);
                  }
               }
            case -359068682:
               hI.i(6);
            case -359068681:
            default:
               break;
            case -359068680:
               return null;
         }

         if (var0 == null) {
            var2 = 86414581;
            var2 = dx.ba(var2, 1253111867);
         } else {
            var2 = 511796341;
            var2 = dx.aZ(var2, -843176609);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Color k(String var0) {
      int var7 = ((-583639421) * (163653325) / 8 ^ 930645491)
         + (-496043611);

      while (true) {
         switch (var7) {
            case 396426131:
               throw null;
            case 396426132:
            default:
               if (var0 == null) {
                  var7 = (395676873) - (1107039680) + (1107788941);
               } else {
                  var7 = Math.max(Math.max(2126696933, -613397720) - (-1310952292), 1083966234)
                     ^ 1463613583;
               }
               break;
            case 396426133:
               String var1 = var0.triif (var1.startsWith("#")) {
                  var7 = Math.max(976735645, 1548548720)
                     - -2072414320
                     - (1092778487);
               } else {
                  var7 = -1858346563;
                  var7 = dx.az(var7, 557504067);
               }

               while (true) {
                  switch (var7) {
                     case -1766782746:
                        if (var1.length() != 6) {
                           var7 = (-80094525 - (-437256569) ^ -1795979162)
                              + (-467404173)
                              + 819116573;
                        } else {
                           var7 = 892540714;
                           var7 = dx.aA(var7, 523141529);
                        }
                        break;
                     case -1766782745:
                        label155: {
                           long var2;
                           label142: {
                              label141: {
                                 try {
                                    var2 = Long.parseLong(var1, 16);
                                    if (var1.length() != 8) {
                                       break label141;
                                    }
                                 } catch (NumberFormatException var14) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = -2111872059;
                                 var7 = dx.aD(var7, -1769021810);
                                 break label142;
                              }

                              var7 = 78674219;
                              var7 = dx.aC(var7, -372134748);
                           }

                           int var10000;
                           switch (var7) {
                              case -41082170:
                                 try {
                                    var10000 = 255;
                                 } catch (NumberFormatException var11) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = 1696389303;
                                 var7 = dx.aF(var7, -1668611800);
                                 break;
                              case -41082169:
                                 GrimCombatCoordinator.selectEmergencyMainhandBridge(
                                    1, Long.parseUnsignedLong("5s9547t09be7q", 32) ^ 6783727530300258552L
                                 );
                              case -41082171:
                              default:
                                 try {
                                    var10000 = (int)(var2 & (Long.parseUnsignedLong("2rirm7aeq8o0j", 32) ^ 3299861146103996652L));
                                 } catch (NumberFormatException var12) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = 1696389303;
                                 var7 = dx.aE(var7, -1752415689);
                           }

                           switch (var7) {
                              case -431332680:
                                 throw null;
                              case -431332679:
                           }

                           int var4;
                           label134: {
                              label133: {
                                 try {
                                    var4 = var10000;
                                    if (var1.length() != (8)) {
                                       break label133;
                                    }
                                 } catch (NumberFormatException var13) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = -36715266;
                                 var7 = dx.aG(var7, -509044452);
                                 break label134;
                              }

                              var7 = Math.max(-1113820994, -1657443024) - 1538345017;
                           }

                           long var45;
                           switch (var7) {
                              case 1642801283:
                                 return null;
                              case 1642801284:
                              default:
                                 try {
                                    var45 = var2 >>> 8;
                                 } catch (NumberFormatException var10) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = -1924967184 + (-1766549699)
                                    ^ -788464246;
                                 break;
                              case 1642801285:
                                 try {
                                    var45 = var2;
                                 } catch (NumberFormatException var9) {
                                    var7 = 1209212654;
                                    var7 = dx.aI(var7, 602343252);
                                    switch (var7) {
                                       case 1436120698:
                                       default:
                                          return null;
                                       case 1436120699:
                                          break label155;
                                    }
                                 }

                                 var7 = -674193444;
                                 var7 = dx.aH(var7, 764706750);
                           }

                           switch (var7) {
                              case -218689114:
                                 return Color.fromPacked(1);
                              case -218689113:
                           }

                           try {
                              long var5 = var45;
                              var46 = new Color(
                                 (int)(var5 >> 16) & 255,
                                 (int)(var5 >> (8)) & 255,
                                 (int)var5 & 255,
                                 var4
                              );
                           } catch (NumberFormatException var8) {
                              var7 = 1209212654;
                              var7 = dx.aI(var7, 602343252);
                              switch (var7) {
                                 case 1436120698:
                                 default:
                                    return null;
                                 case 1436120699:
                                    break label155;
                              }
                           }

                           var7 = (
                                    (1556239648) / (9) * 1502150009
                                       + -1736365702
                                 )
                                 / (2)
                              - 30934457;

                           while (true) {
                              switch (var7) {
                                 case 734647473:
                                    qN.h(Long.parseUnsignedLong("bjqj6v8hq1hhk", 32) ^ 5050110807616993736L);
                                    var7 = -1951455395;
                                    var7 = dx.ay(var7, 1763294061);
                                    break;
                                 case 734647474:
                                 default:
                                    return var46;
                              }
                           }
                        }

                        U.g(
                           14555,
                           0,
                           -1,
                           0,
                           10
                        );
                        return Color.fromPacked(2);
                     case -1766782744:
                        return null;
                     case -1766782743:
                     default:
                        var1 = var1.substring(1);
                        var7 = (-1858346563 ^ 1877574086 ^ -1724642362)
                           - (-785030441);
                        break;
                     case -1766782742:
                        if (var1.length() != 8) {
                           var7 = -1203471590;
                           var7 = dx.aB(var7, 1142838671);
                        } else {
                           var7 = (-381737256 + (-305196281))
                                 * (2078172645)
                              + 1170229612;
                        }
                        break;
                     case -1766782741:
                        nd.f(Long.parseUnsignedLong("b279747oufl9j", 32) ^ 5684344127925791436L);
                        ShapeMode.values();
                        var7 = -1220322263 / 5 ^ -1019623924;
                  }
               }
            case 396426134:
               return null;
         }
      }
   }

   static {
String[] var10000 = new String[4];
      var10000[0] = "R";
      var10000[1] = "G";
      var10000[2] = "B";
      var10000[3] = "A";
      a = var10000;
   }

}
