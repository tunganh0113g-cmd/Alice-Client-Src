package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public record jX(Object worldToken, BlockPos pos1, BlockPos pos2) {
   private final Object a;
   private final BlockPos b;
   private final BlockPos c;
public jX(Object worldToken, BlockPos pos1, BlockPos pos2) {
      if (worldToken != null && pos1 != null && pos2 != null) {
         pos1 = pos1.toImmutable();
         pos2 = pos2.toImmutable();
         this.a = worldToken;
         this.b = pos1;
         this.c = pos2;
      } else {
         throw new IllegalArgumentException("supply region");
      }
   }

   public int a() {
      return Math.min(this.b.getX(), this.c.getX());
   }

   public int b() {
      return Math.min(this.b.getY(), this.c.getY());
   }

   public int c() {
      return Math.min(this.b.getZ(), this.c.getZ());
   }

   public int d() {
      return Math.max(this.b.getX(), this.c.getX());
   }

   public int e() {
      return Math.max(this.b.getY(), this.c.getY());
   }

   public int f() {
      return Math.max(this.b.getZ(), this.c.getZ());
   }

   public boolean g(Object var1, BlockPos var2) {
      int var3 = 854370279;
      var3 = vg.d(var3, -976480126);

      int var10000;
      label30:
      while (true) {
         switch (var3) {
            case 1910078252:
               wa.c(Long.parseUnsignedLong("ttt4da24fb1l", 32) ^ -1078511413171301430L);
               var3 = (1007298503) - (1078399459) + (1397922713);
               break;
            case 1910078253:
            default:
               if (var1 != null) {
                  var3 = Math.max(-1795571482, -1815651174) + -589317560;
               } else {
                  var3 = 1071868117 * 264586611 - -1283914369;
               }
               break;
            case 1910078254:
               if (var1 == this.a) {
                  var3 = Math.max(-377734265 - -924778744, -2043615857)
                     + 1363033776;
               } else {
                  var3 = 1071868117;
                  var3 = vg.a(var3, -516964726);
               }
               break;
            case 1910078255:
               if (this.h(var2)) {
                  var3 = (
                        (748960904) * -703505761 + (1453726337) ^ 698566196
                     )
                     + (-1433123609)
                     - -468742525;
               } else {
                  var3 = (1071868117) * 264586611 - -1283914369;
               }
               break;
            case 1910078256:
               var10000 = 0;
               var3 = 1188578088;
               var3 = vg.c(var3, -508706356);
               break label30;
            case 1910078257:
               var10000 = 1;
               var3 = 1188578088;
               var3 = vg.b(var3, -672387707);
               break label30;
         }
      }

      switch (var3) {
         case -630057791:
            throw null;
         case -630057790:
         default:
            return (boolean)var10000;
      }
   }

   public boolean h(BlockPos var1) {
      int var3 = Math.max(704359990, -1101854778) / 11 / (10)
         + (1072314737);

      while (true) {
         switch (var3) {
            case 1078718008:
               ai.t(
                  16,
                  256,
                  2,
                  1000,
                  2,
                  11,
                  100
               );
               fg.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3ehgfbqunmilh", 32) ^ -8595665939209696591L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cf484ubh47n51", 32) ^ -8678149565741540191L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5hupfvs1jdn51", 32) ^ 7425081182967487649L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ck53rpdmp4a24", 32) ^ -3885344464867022780L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("351u18pkb9gtm", 32) ^ 8277265673302098870L)
               );
            case 1078718007:
               return (boolean)(0);
            case 1078718009:
            default:
               if (var1 == null) {
                  var3 = 1809325258;
                  var3 = vg.v(var3, -327383886);
               } else {
                  var3 = 960109894;
                  var3 = vg.u(var3, -1069696691);
               }
               break;
            case 1078718010:
               Boolean var2 = mJ.c(
                  this.b.getX(), this.b.getY(), this.b.getZ(), this.c.getX(), this.c.getY(), this.c.getZ(), var1.getX(), var1.getY(), var1.getZ()
               );
               if (var2 != null) {
                  var3 = Math.max(-230124470, -1679373199)
                        / (5)
                        / 12
                        * -1293071779
                     + -1364266292;
               } else {
                  var3 = (-460297811 - 1943470829 - (687080511)) * 2062378817
                     - (711196774);
               }

               while (true) {
                  int var10000;
                  switch (var3) {
                     case 617146710:
                        var10000 = 0;
                        var3 = -913998073 + (1614136062) - -1897609234;
                        break;
                     case 617146711:
                        uL.d(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(0));
                        bi.y(
                           -1,
                           13,
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)((int)-215573467L ^ true),
                           (boolean)((int)404245037L ^ true),
                           (boolean)(1),
                           1
                        );
                     case 617146712:
                        if (var1.getY() >= this.b()) {
                           var3 = 1554568957;
                           var3 = vg.z(var3, -2054398755);
                        } else {
                           var3 = 1371524623;
                           var3 = vg.y(var3, 1121431596);
                        }
                        continue;
                     case 617146713:
                     default:
                        return var2;
                     case 617146714:
                        if (var1.getZ() >= this.c()) {
                           var3 = -1013266746;
                           var3 = vg.C(var3, 1003421416);
                        } else {
                           var3 = (Math.max(1371524623, 1730239291) ^ -647898002)
                              + -453588699
                              + (-2121164580);
                        }
                        continue;
                     case 617146715:
                        if (var1.getX() >= this.a()) {
                           var3 = 1622365824;
                           var3 = vg.w(var3, 54841275);
                        } else {
                           var3 = (Math.max(1371524623, 1730239291) ^ -647898002)
                              + -453588699
                              + -2121164580;
                        }
                        continue;
                     case 617146716:
                        if (var1.getX() <= this.d()) {
                           var3 = 628381791;
                           var3 = vg.x(var3, -1949541720);
                        } else {
                           var3 = (Math.max(1371524623, 1730239291) ^ -647898002)
                              + (-453588699)
                              + (-2121164580);
                        }
                        continue;
                     case 617146717:
                        if (var1.getY() <= this.e()) {
                           var3 = 1367291844;
                           var3 = vg.B(var3, 1933390301);
                        } else {
                           var3 = 1371524623;
                           var3 = vg.A(var3, -1429564432);
                        }
                        continue;
                     case 617146718:
                        if (var1.getZ() <= this.f()) {
                           var3 = 1897658876;
                           var3 = vg.E(var3, -1391588564);
                        } else {
                           var3 = 1371524623;
                           var3 = vg.D(var3, 515453250);
                        }
                        continue;
                     case 617146719:
                        var10000 = 1;
                        var3 = -913998073
                           + (1614136062)
                           - (-1897609234);
                  }

                  switch (var3) {
                     case -1697220073:
                     default:
                        return (boolean)var10000;
                     case -1697220072:
                        return (boolean)(1);
                  }
               }
         }
      }
   }

   public int i(BlockPos var1) {
      int var5 = -1268303365;
      var5 = vg.o(var5, 624088206);

      while (true) {
         switch (var5) {
            case -1710839060:
               Integer var2 = mJ.d(this.b.getX(), this.b.getY(), this.b.getZ(), this.c.getX(), this.c.getY(), this.c.getZ(), var1.getX(), var1.getZ());
               if (var2 != null) {
                  var5 = -1520131243;
                  var5 = vg.n(var5, 1027241765);
               } else {
                  var5 = (Math.max(1017354278, 693493360) / (15) ^ 1420305958)
                     - (-820958815);
               }

               switch (var5) {
                  case -2121161599:
                     throw null;
                  case -2121161598:
                  default:
                     return var2;
                  case -2121161597:
                     int var3 = Math.max(0, Math.max(this.a() - var1.getX(), var1.getX() - this.d()));
                     int var4 = Math.max(0, Math.max(this.c() - var1.getZ(), var1.getZ() - this.f()));
                     return Math.max(var3, var4);
               }
            case -1710839059:
               return Integer.MAX_VALUE;
            case -1710839058:
            default:
               if (var1 == null) {
                  var5 = 1739047477;
                  var5 = vg.m(var5, -1707891710);
               } else {
                  var5 = -869520132;
                  var5 = vg.l(var5, 1075121832);
               }
               break;
            case -1710839057:
               kz.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9riaiviie6a4k", 32) ^ -7077034094384437100L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e28j9vaa2bmhd", 32) ^ 6832640109622712877L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("963v7s4aed2v0", 32) ^ -3238114653151786016L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c3tb0e6grcpim", 32) ^ -9102794705661958570L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ssdtrpsenr1t", 32) ^ 8183530761118018621L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f3uiiienhf0t7", 32) ^ -3599974157878066265L)
               );
               cF.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("500ln9elvhnr", 32) ^ 4801986992858449659L),
                  100,
                  Double.longBitsToDouble(Long.parseUnsignedLong("28uveqm95sua6", 32) ^ 7229384427910887750L),
                  (boolean)((int)-286730377L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eqcc5ssv4qmbf", 32) ^ 5963194609844443503L)
               );
               var5 = 1524861481;
               var5 = vg.k(var5, -2071003748);
         }
      }
   }

   public boolean j(BlockPos var1, int var2) {
      int var7 = -1176155585;
      var7 = vg.j(var7, -517889339);

      while (true) {
         switch (var7) {
            case 914125565:
               return (boolean)(0);
            case 914125566:
               Boolean var3 = mJ.e(this.b.getX(), this.b.getY(), this.b.getZ(), this.c.getX(), this.c.getY(), this.c.getZ(), var1.getX(), var1.getZ(), var2);
               if (var3 != null) {
                  var7 = -1428516473;
                  var7 = vg.e(var7, 580841113);
               } else {
                  var7 = (((313814043) + (-2025040537)) * (966227727) ^ 132277305)
                     - 1297021630
                     - 126752318;
               }

               int var4;
               int var5;
               int var6;
               switch (var7) {
                  case 493981609:
                  default:
                     return var3;
                  case 493981610:
                     pc.g(
                        Double.longBitsToDouble(Long.parseUnsignedLong("9dsr9eujfdj6", 32) ^ 4271553521183602278L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7v4r0faece7in", 32) ^ -4583713916000461225L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("43u2j1fg7m2q9", 32) ^ -141772077786264759L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eecn0csosfnnq", 32) ^ -2827450882213814534L)
                     );
                  case 493981611:
                     var4 = Math.max(2, var2);
                     var5 = var1.getX() >> (4);
                     var6 = var1.getZ() >> (4);
                     if (this.a() >> (4) >= var5 - var4) {
                        var7 = Math.max(
                                 -1268844371 + (825669410) + 1643129958, -242101629
                              )
                              * (-116969957)
                           + 855356300;
                     } else {
                        var7 = -1052149200;
                        var7 = vg.f(var7, -530515428);
                     }
               }

               while (true) {
                  int var10000;
                  switch (var7) {
                     case 1579053859:
                     default:
                        if (this.d() >> 4 <= var5 + var4) {
                           var7 = -1112358592;
                           var7 = vg.g(var7, -905690446);
                        } else {
                           var7 = ((-1052149200) + (89730535)) * -461671751
                                 + 1908176367
                              ^ -181313624;
                        }
                        continue;
                     case 1579053860:
                        var10000 = 1;
                        var7 = 931523197;
                        var7 = vg.i(var7, 1985639310);
                        break;
                     case 1579053861:
                        if (this.f() >> (4) <= var6 + var4) {
                           var7 = (-2127145110 - (737743312)) / (10)
                              ^ 1452823467;
                        } else {
                           var7 = (-1052149200 + 89730535) * (-461671751)
                                 + (1908176367)
                              ^ -181313624;
                        }
                        continue;
                     case 1579053862:
                        var10000 = 0;
                        var7 = 931523197 - (-1335143821) - (-130857158);
                        break;
                     case 1579053863:
                        AutoReconnectBridge.lastServer();
                        rQ.a();
                        return (boolean)(1);
                     case 1579053864:
                        if (this.c() >> 4 >= var6 - var4) {
                           var7 = ((-887375507) - -274442493) / (4)
                              ^ -1463571522;
                        } else {
                           var7 = -1052149200;
                           var7 = vg.h(var7, -1539016462);
                        }
                        continue;
                  }

                  switch (var7) {
                     case -1897443121:
                        x.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("e1f5k2bp7sjqm", 32) ^ -2356310511550836906L),
                           1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("b7bcijr8unnv2", 32) ^ 886525912486240226L)
                        );
                        af.h();
                     case -1897443120:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 914125567:
            default:
               if (var1 == null) {
                  var7 = Math.max((1969113230) - -1069440837, 1700222980) * -253109789
                     + -1152367129
                     - (1183203958);
               } else {
                  var7 = 1169403430 - (255277864);
               }
               break;
            case 914125568:
               return bX.D(10, 1, 2);
         }
      }
   }

   public BlockPos k(BlockPos var1, int var2) {
      int var4;
      int var7;
      int var8;
      int var9;
      int var10;
      int var11;
      int var15;
      var15 = Math.max((1589425831) + (-443681282), 1182851486) - 902181303;
      label47:
      switch (var15) {
         case 280670183:
         default:
            int var3 = var1.getX();
            var4 = var1.getY();
            int var5 = var1.getZ();
            int[] var6 = mJ.f(this.b.getX(), this.b.getY(), this.b.getZ(), this.c.getX(), this.c.getY(), this.c.getZ(), var3, var4, var5, var2);
            if (var6 != null) {
               var15 = Math.max(-973348453, -1879029590) - (62222083) - (-306241181);
            } else {
               var15 = Math.max(
                        -1537033915 * -1081712961 ^ -1812597438, -1060503319
                     )
                     / 7
                  + (-598036363);
            }

            switch (var15) {
               case -729329356:
                  var7 = Math.max(2, var2);
                  var8 = var3 >> 4;
                  var9 = var5 >> 4;
                  var10 = var8;
                  var11 = var9;
                  if (this.a() >> 4 < var8 - var7) {
                     var15 = -977470337;
                     var15 = vg.p(var15, 621660489);
                  } else {
                     var15 = (282975721) / 15 * -225762107
                        - 780479952;
                  }
                  break label47;
               case -729329355:
               default:
                  return new BlockPos(var6[0], var6[1], var6[2]);
               case -729329354:
                  ct.z(
                     1,
                     15,
                     2,
                     1,
                     -1,
                     0,
                     2,
                     3,
                     0
                  );
                  return null;
            }
         case 280670184:
            aA.h(
               10,
               2,
               -1,
               1,
               (boolean)((int)-748916775L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("1h2sph3bpl398", 32) ^ -6378335634228343512L),
               Double.longBitsToDouble(Long.parseUnsignedLong("e1neef9b935is", 32) ^ -6855096032954313124L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cqknr5djmimvc", 32) ^ 8264944430015405036L),
               (boolean)((int)614525069L ^ true)
            );
            return null;
      }

      while (true) {
         switch (var15) {
            case 359149091:
               if (this.c() >> (4) < var9 - var7) {
                  var15 = 1536356162 / 8 ^ 505050051;
               } else {
                  var15 = 401365206;
                  var15 = vg.q(var15, 753528721);
               }
               break;
            case 359149092:
            default:
               var10 = l(var8 - var7, this.a() >> (4), this.d() >> 4);
               var15 = -251212061 / 12 / 2 ^ -368548164;
               break;
            case 359149093:
               if (this.f() >> 4 > var9 + var7) {
                  var15 = -287017040;
                  var15 = vg.s(var15, 448847747);
               } else {
                  var15 = -1420647056;
                  var15 = vg.r(var15, -106146126);
               }
               break;
            case 359149094:
               throw null;
            case 359149095:
               var11 = l(var9 + var7, this.c() >> 4, this.f() >> 4);
               var15 = -1420647056;
               var15 = vg.t(var15, 1361018731);
               break;
            case 359149096:
               if (this.d() >> 4 > var8 + var7) {
                  var15 = 1730524907 - 180772840 + -1190602969;
               } else {
                  var15 = -251212061 / 12 / (2) ^ -368548164;
               }
               break;
            case 359149097:
               return new BlockPos(
                  var10 * (16) + 8,
                  Math.max(this.b(), Math.min(this.e(), var4)),
                  var11 * 16 + (8)
               );
            case 359149098:
               var10 = l(var8 + var7, this.a() >> (4), this.d() >> 4);
               var15 = -251212061 / (12) / (2) ^ -368548164;
               break;
            case 359149099:
               var11 = l(var9 - var7, this.c() >> (4), this.f() >> 4);
               var15 = (-1420647056 * -1513195499 ^ -872434601)
                     / (12)
                     * -1645589677
                  - 481687475;
         }
      }
   }

   private static int l(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public Box m() {
      return new Box(
         this.a(),
         this.b(),
         this.c(),
         this.d() + Double.longBitsToDouble(Long.parseUnsignedLong("49evom7lr4cn4", 32) ^ 8884468132965659364L),
         this.e() + Double.longBitsToDouble(Long.parseUnsignedLong("aci8p6hnsavn5", 32) ^ -7369831602210898203L),
         this.f() + Double.longBitsToDouble(Long.parseUnsignedLong("283ecd4nr14ra", 32) ^ 2016992960275583850L)
      );
   }

   public String n() {
      return this.b.toShortString()
         + " -> "
         + this.c.toShortString()
         + " ("
         + (this.d() - this.a() + 1)
         + "x"
         + (this.e() - this.b() + (1))
         + "x"
         + (this.f() - this.c() + (1))
         + ")";
   }

   public Object o() {
      return this.a;
   }

   public BlockPos p() {
      return this.b;
   }

   public BlockPos q() {
      return this.c;
   }

}
