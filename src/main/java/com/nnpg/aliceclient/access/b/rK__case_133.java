package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.event.events.MouseClickEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.utils.Rotations;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;

public final class rK {
   private final BooleanSupplier a;
   private final jt b;
   private final List<cN> c = new ArrayList<>();
   private final Set<cN> d = new HashSet<>();
public static rK a() {
      return jQ.INSTANCE;
   }

   public rK(BooleanSupplier var1, jt var2) {
      this.a = Objects.requireNonNull(var1, "inputBlocked");
      this.b = Objects.requireNonNull(var2, "sink");
   }

   public cN b(String var1) {
      int var4 = 378607777;
      var4 = bu.F(var4, 48703033);

      while (true) {
         switch (var4) {
            case 1202449609:
               Iterator var2 = this.c.iterator();
               var4 = 55136776 ^ 455118529 ^ 842359746;

               while (true) {
                  switch (var4) {
                     case 710721289:
                        gp.i(11, -1, 2, 0);
                        NoSlowBridge.crouchSlowdownSkipped();
                        return null;
                     case 710721290:
                        cN var3 = (cN)var2.next();
                        if (var3.a().equalsIgnoreCase(var1)) {
                           var4 = 57329466;
                           var4 = bu.D(var4, -168665870);
                        } else {
                           var4 = (
                                    (-318017358 ^ 986215669 ^ -1145908038)
                                       + -1544418918
                                 )
                                 * (-335671651)
                              ^ -829825137;
                        }

                        switch (var4) {
                           case -863334636:
                              var4 = 55136776;
                              var4 = bu.E(var4, 1441083516);
                              continue;
                           case -863334635:
                           default:
                              return var3;
                           case -863334634:
                              throw null;
                        }
                     case 710721291:
                     default:
                        if (var2.hasNext()) {
                           var4 = 431750866;
                           var4 = bu.C(var4, 2036233149);
                        } else {
                           var4 = Math.max(
                                 (1951381301) * (-235345919) * -379373621,
                                 544161713
                              )
                              + (166559579);
                        }
                        break;
                     case 710721292:
                        return null;
                  }
               }
            case 1202449610:
               return null;
            case 1202449611:
               return null;
            case 1202449612:
            default:
               if (var1 == null) {
                  var4 = 1184997962;
                  var4 = bu.B(var4, -987731203);
               } else {
                  var4 = -1864106211;
                  var4 = bu.A(var4, -1357063846);
               }
         }
      }
   }

   public List<cN> c() {
      return List.copyOf(this.c);
   }

   public boolean d() {
      return this.c.isEmpty();
   }

   public boolean e(cN var1) {
      int var2 = 754628989;
      var2 = bu.n(var2, 269646991);

      while (true) {
         switch (var2) {
            case 2016188548:
            default:
               Objects.requireNonNull(var1, "macro");
               if (this.b(var1.a()) != null) {
                  var2 = -704897584 / (6) - -613868077
                     ^ -1751496371
                     ^ -232723024;
               } else {
                  var2 = 1300299930;
                  var2 = bu.m(var2, -1232802970);
               }
               break;
            case 2016188549:
               t.f(
                  Float.intBitsToFloat(-1063256064),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Double.longBitsToDouble(Long.parseUnsignedLong("chqa40skm2la0", 32) ^ -641406674373880512L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccd6jf1v7m3fo", 32) ^ 8778874088123469304L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8rmamb15j0buj", 32) ^ -3613762288769552429L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fncehq78gjpbd", 32) ^ 4287939019318879597L),
                  (boolean)((int)1386454963L ^ true),
                  (boolean)(1)
               );
               var2 = Math.max(
                     (-1237817683 ^ 1801280309 ^ -828083895) * (-159765687),
                     423728166
                  )
                  ^ 1748969642;
               break;
            case 2016188550:
               return (boolean)((int)-168687877L ^ true);
            case 2016188551:
               this.c.add(var1);
               return (boolean)(1);
         }
      }
   }

   public boolean f(String var1) {
      label38: {
         int var3 = (Math.max(1946324336 + 802973836, 117217970) - 1937516100)
               / (14)
            + -1019538285;
         cN var2;
         switch (var3) {
            case -1149559580:
            default:
               var2 = this.b(var1);
               if (var2 != null) {
                  var3 = 994188880 + (-1856085385);
               } else {
                  var3 = Math.max(-25202048 / 2, -758571775)
                        * 802185331
                     - (108508919);
               }
               break;
            case -1149559579:
               break label38;
         }

         int var10000;
         label34:
         while (true) {
            switch (var3) {
               case -861896506:
                  var10000 = 1;
                  var3 = 124541255;
                  var3 = bu.y(var3, 1841679296);
                  break label34;
               case -861896505:
               default:
                  if (this.c.remove(var2)) {
                     var3 = 57912629;
                     var3 = bu.x(var3, -1857103790);
                  } else {
                     var3 = Math.max((-25202048) / (2), -758571775)
                           * (802185331)
                        - (108508919);
                  }
                  break;
               case -861896504:
                  break label38;
               case -861896503:
                  var10000 = 0;
                  var3 = 124541255;
                  var3 = bu.z(var3, -1954807900);
                  break label34;
            }
         }

         while (true) {
            switch (var3) {
               case 357810598:
               default:
                  return (boolean)var10000;
               case 357810599:
                  uL.l(0, -1);
                  var3 = 1919852527;
                  var3 = bu.w(var3, -836428074);
            }
         }
      }

      Rotations.rotate(
         Double.longBitsToDouble(Long.parseUnsignedLong("e3d83mv3sfgg8", 32) ^ -6794520374952869368L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5j5urbr5bb9er", 32) ^ 7379107714644157915L),
         0
      );
      hU.e(Double.longBitsToDouble(Long.parseUnsignedLong("3eaup6bs7lcv2", 32) ^ 8607180650798822370L));
      return (boolean)(0);
   }

   public int g(Collection<cN> var1) {
      int var6 = 1448653078 * -175121043 / (11) * 165037879
            - 2145362841
         ^ 2003358467;
      switch (var6) {
         case 1499067159:
            gT.k(13, 7491);
         case 1499067158:
         default:
            List var2 = List.copyOf(var1);
            this.c.clear();
            int var3 = 0;
            Iterator var4 = var2.iterator();
            var6 = (540099310 - -2029081803 ^ 1171679021) - -113270475;

            label35:
            while (true) {
               switch (var6) {
                  case -474656931:
                     throw null;
                  case -474656930:
                     return var3;
                  case -474656929:
                  default:
                     if (var4.hasNext()) {
                        var6 = 1563646638;
                        var6 = bu.f(var6, 1615562068);
                     } else {
                        var6 = 1304081884;
                        var6 = bu.e(var6, 1692900946);
                     }
                     continue;
                  case -474656928:
                     cN var5 = (cN)var4.next();
                     if (!this.e(var5)) {
                        var6 = -1693484739;
                        var6 = bu.h(var6, 1470436268);
                     } else {
                        var6 = 1935432603;
                        var6 = bu.g(var6, 318731592);
                     }
               }

               while (true) {
                  switch (var6) {
                     case 261225237:
                        w.c(1, -5);
                        return -1;
                     case 261225238:
                        var6 = (540099310 - (-2029081803) ^ 1171679021) - -113270475;
                        continue label35;
                     case 261225239:
                     default:
                        var3++;
                        var6 = 1935432603;
                        var6 = bu.i(var6, 476217672);
                  }
               }
            }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void h(cN var1) {
      int var3 = Math.max(Math.max(1929862677, 116991467), 1899499218)
         + (-1105845732);

      while (true) {
         switch (var3) {
            case 824016943:
               this.d.remove(var1);
               var3 = (
                     ((-34853331) + (1340819546)) / 15 + (-1558539135)
                        ^ 881050189
                  )
                  + (-1806389598);
               break;
            case 824016944:
               eJ.h(Double.longBitsToDouble(Long.parseUnsignedLong("b9o4c8r9st20e", 32) ^ -8430584266608441330L));
               return;
            case 824016945:
            default:
               Objects.requireNonNull(var1, "macro");
               if (!this.d.add(var1)) {
                  var3 = -435423938;
                  var3 = bu.b(var3, -695409815);
               } else {
                  var3 = -1285300367;
                  var3 = bu.a(var3, -2038087493);
               }
               break;
            case 824016946:
               try {
                  var1.f(this.b);
               } catch (Throwable var5) {
                  var3 = -2142196466;
                  var3 = bu.d(var3, 1852271806);
                  switch (var3) {
                     case 516579813:
                     default:
                        this.d.remove(var1);
                        throw var5;
                     case 516579814:
                        dz.t(
                           Double.longBitsToDouble(Long.parseUnsignedLong("1s2bsmnh7ng1o", 32) ^ 2443621393455890488L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5hjpm47m4991s", 32) ^ 1795588395763016764L),
                           100
                        );
                        fe.real();
                        return;
                  }
               }

               var3 = -925810106;
               var3 = bu.c(var3, 901092757);
               break;
            case 824016947:
               this.b.fail(var1.a() + " runs itself, so it was stopped.");
               return;
            case 824016948:
               return;
         }
      }
   }

   @AliceHandler(priority = 100, order = 0)
   private void i(KeyEvent var1) {
      int var2 = -937862055;
      var2 = bu.l(var2, -1454945696);

      while (true) {
         switch (var2) {
            case 1458118434:
               EventBus.pp$a4d8f9a5$logAction(Long.parseUnsignedLong("cbsc95lqguvre", 32) ^ -4183411750519996562L);
               kN.f(-1);
               return;
            case 1458118435:
               return;
            case 1458118436:
            default:
               if (var1.action == KeyAction.Press) {
                  var2 = (-2082662459 / (2) ^ -2124762326)
                        - -227050985
                     ^ 416653719;
               } else {
                  var2 = 656520802;
                  var2 = bu.j(var2, 739496092);
               }
               break;
            case 1458118437:
               this.k((boolean)((int)2051439656L ^ true), var1.key(), var1.modifiers());
               var2 = 656520802;
               var2 = bu.k(var2, 1468749692);
         }
      }
   }

   @AliceHandler(priority = 100, order = 1)
   private void j(MouseClickEvent var1) {
      int var2 = -804563166 + -1785983897;

      while (true) {
         switch (var2) {
            case 1704420232:
               return;
            case 1704420233:
            default:
               if (var1.action == KeyAction.Press) {
                  var2 = (
                           Math.max(-1752724823, 162668035) - (1544968187)
                              ^ 2131851529
                        )
                        / 5
                     ^ -1820332271;
               } else {
                  var2 = -1822438395;
                  var2 = bu.u(var2, -1266483871);
               }
               break;
            case 1704420234:
               throw null;
            case 1704420235:
               this.k((boolean)((int)1803413924L ^ true), var1.button(), 0);
               var2 = -1822438395;
               var2 = bu.v(var2, -289004413);
         }
      }
   }

   private void k(boolean var1, int var2, int var3) {
      int var6 = -1354292129 - (256656391) ^ -937152719;

      while (true) {
         switch (var6) {
            case 1474219878:
               return;
            case 1474219879:
               throw null;
            case 1474219880:
               Iterator var4 = List.copyOf(this.c).iterator();
               var6 = Math.max(1762654102, -1804747949) * -615480331 - -1257245622;

               label56:
               while (true) {
                  switch (var6) {
                     case -1278623678:
                        return;
                     case -1278623677:
                        throw null;
                     case -1278623676:
                     default:
                        if (var4.hasNext()) {
                           var6 = Math.max(
                                 Math.max(Math.max(1008386323, -1893481163), -602632406),
                                 -1316086059
                              )
                              + (2007957298);
                        } else {
                           var6 = -816849881;
                           var6 = bu.p(var6, 919590330);
                        }
                        continue;
                     case -1278623675:
                  }

                  cN var5 = (cN)var4.next();
                  if (var5.b().matches(var1, var2, var3)) {
                     var6 = -242574905;
                     var6 = bu.r(var6, 2000964825);
                  } else {
                     var6 = -1368975515;
                     var6 = bu.q(var6, -1867072187);
                  }

                  while (true) {
                     switch (var6) {
                        case 1951393770:
                           as.L(-1, Float.intBitsToFloat(-1069547520));
                           break;
                        case 1951393771:
                           var6 = 1762654102;
                           var6 = bu.t(var6, -286094416);
                           continue label56;
                        case 1951393772:
                     }

                     this.h(var5);
                     var6 = -1368975515;
                     var6 = bu.s(var6, 465412433);
                  }
               }
            case 1474219881:
            default:
               if (this.a.getAsBoolean()) {
                  var6 = 1236802614 * (809199653) ^ 1146801320;
               } else {
                  var6 = 1161645769;
                  var6 = bu.o(var6, 31304563);
               }
         }
      }
   }

}
