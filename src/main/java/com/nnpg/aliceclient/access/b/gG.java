package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import net.minecraft.util.math.BlockPos;

public final class gG {
   private static final int a = 64;
   private static final int b = 128;
   private static final int c = 256;
   private static final int d = 6;
   private static final long e = 1048576L;
   private final gs f;
   private short[][] g;
   private int[][] h;
   private int i;
   private int j;
   private int k;
   private int l;
   private int m;
   private int n;
   private long[] o = gZ.Q(256);
   private short[] p = new short[256];
   private int[] q = new int[256];
   private int r;
   public boolean s;
   private long[] t;
   private double[] u;
   private int v;
public gG(gs var1, BlockPos var2) {
      this.f = var1;
      int[] var3 = var1.bounds();
      if (var3 != null) {
         int var4 = Math.min(var3[0], var2.getX()) - (6);
         int var5 = Math.min(var3[1], var2.getY()) - (6);
         int var6 = Math.min(var3[2], var2.getZ()) - 6;
         int var7 = Math.max(var3[3], var2.getX()) + (6);
         int var8 = Math.max(var3[4], var2.getY()) + (6);
         int var9 = Math.max(var3[5], var2.getZ()) + (6);
         this.i = var4 & -16;
         this.j = var5 & -16;
         this.k = var6 & (-16);
         this.l = (var7 - this.i >> (4)) + (1);
         this.m = (var8 - this.j >> 4) + (1);
         this.n = (var9 - this.k >> 4) + 1;
         if ((long)this.l * this.m * this.n <= (Long.parseUnsignedLong("905c8n1bhi5va", 32) ^ -8064389232421431318L)) {
            this.g = new short[this.l * this.m * this.n][];
            this.h = new int[this.g.length][];
         }
      }
   }

   private int a(int var1, int var2, int var3) {
      int var10 = 323932970;
      var10 = vk.J(var10, -911993439);

      while (true) {
         switch (var10) {
            case -1517133372:
               int var4 = var1 - this.i;
               int var5 = var2 - this.j;
               int var6 = var3 - this.k;
               if (var4 >= 0) {
                  var10 = ((484833772) / 10 ^ -1463075759)
                     - (-1569124969)
                     - (-439416161);
               } else {
                  var10 = Math.max(-1787879886 / 6, -1980388380)
                        / 14
                     + 589667815;
               }

               while (true) {
                  switch (var10) {
                     case 568383530:
                     default:
                        if (var5 >= 0) {
                           var10 = Math.max((132787164) - (771559507), -1217867257)
                                 / (4)
                              ^ -677667123;
                        } else {
                           var10 = Math.max(-1787879886 / 6, -1980388380)
                                 / (14)
                              + 589667815;
                        }
                        break;
                     case 568383531:
                        return -1;
                     case 568383532:
                        return 100;
                     case 568383533:
                        int var7 = var4 >> (4);
                        int var8 = var5 >> 4;
                        int var9 = var6 >> 4;
                        if (var7 < this.l) {
                           var10 = (-1576461279) * -1060827529 ^ -31522513;
                        } else {
                           var10 = 284665396;
                           var10 = vk.H(var10, 647567834);
                        }

                        while (true) {
                           switch (var10) {
                              case -919216010:
                                 ma.h(
                                    (boolean)((int)201778583L ^ true),
                                    (boolean)((int)1405929996L ^ true),
                                    (boolean)(0),
                                    (boolean)((int)240275807L ^ true),
                                    (boolean)(0),
                                    (boolean)((int)-185361529L ^ true)
                                 );
                                 gK.values();
                              case -919216007:
                                 if (var9 >= this.n) {
                                    var10 = 284665396 / (2) * (2077135501)
                                       + (565298981);
                                 } else {
                                    var10 = -1527581766;
                                    var10 = vk.I(var10, 233097923);
                                 }
                                 break;
                              case -919216009:
                                 return -1;
                              case -919216008:
                              default:
                                 if (var8 < this.m) {
                                    var10 = 929327554 / (13) - (-1000524942) + (-1991227683);
                                 } else {
                                    var10 = 284665396 / (2) * 2077135501
                                       + (565298981);
                                 }
                                 break;
                              case -919216006:
                                 return (var7 * this.n + var9) * this.m + var8;
                           }
                        }
                     case 568383534:
                        if (var6 < 0) {
                           var10 = Math.max(-1787879886 / 6, -1980388380)
                                 / 14
                              + 589667815;
                        } else {
                           var10 = ((1824382068) / (7) - -340706059)
                                 * (-1211267321)
                              - (1248548049)
                              - -1852784450;
                        }
                  }
               }
            case -1517133371:
            default:
               if (this.g == null) {
                  var10 = 549169289 - -1053688446 - -1174976192;
               } else {
                  var10 = -1144590632;
                  var10 = vk.G(var10, 1546808410);
               }
               break;
            case -1517133370:
               eJ.k(Float.intBitsToFloat(1073741824), Float.intBitsToFloat(1065353216));
               return 14;
            case -1517133369:
               return -1;
         }
      }
   }

   private int b(int var1, int var2, int var3) {
      return (var1 - this.i & (15)) << (8)
         | (var3 - this.k & (15)) << 4
         | var2 - this.j & 15;
   }

   public int c(int var1, int var2, int var3) {
      int var4;
      short[] var5;
      int var11;
      var11 = (-163416897 ^ -1742034501 ^ 237279368) - (-554692098);
      label36:
      switch (var11) {
         case -2124663922:
         default:
            var4 = this.a(var1, var2, var3);
            if (var4 < 0) {
               var11 = (1379221595) * 1800326423 + -987986746 ^ 743784974;
            } else {
               var11 = -1426957465 / (12) - (-1687413341);
            }

            switch (var11) {
               case 1568500219:
                  var5 = this.g[var4];
                  if (var5 == null) {
                     var11 = -981598799;
                     var11 = vk.L(var11, -1118582560);
                  } else {
                     var11 = 506794288;
                     var11 = vk.K(var11, -2011956231);
                  }
                  break label36;
               case 1568500220:
                  eG.a();
                  J.s(-1, 2, 0, 100);
                  return 2;
               case 1568500221:
               default:
                  return this.l(var1, var2, var3);
            }
         case -2124663921:
            throw null;
      }

      while (true) {
         switch (var11) {
            case -1813231739:
               return VelocityPlusPlusBridge.shouldCancelPushOutOfBlocks();
            case -1813231738:
            default:
               this.g[var4] = var5 = new short[4096];
               var11 = 506794288;
               var11 = vk.M(var11, -573644739);
               break;
            case -1813231737:
               int var6 = this.b(var1, var2, var3);
               int var7 = var5[var6] & (65535);
               if (var7 == 0) {
                  var11 = -240936616;
                  var11 = vk.N(var11, -1156288516);
               } else {
                  var11 = (
                        Math.max(-1202118689, -1132907113) / (3)
                           ^ -482176075
                     )
                     - (1775763400);
               }

               while (true) {
                  switch (var11) {
                     case -1603850380:
                     default:
                        var7 = this.d(var1, var2, var3);
                        var5[var6] = (short)var7;
                        var11 = -1202118689;
                        var11 = vk.O(var11, -1915994077);
                        break;
                     case -1603850379:
                        return var7;
                     case -1603850378:
                        throw null;
                  }
               }
         }
      }
   }

   private int d(int var1, int var2, int var3) {
      int var5 = 967153891 * (-521113863) * -1932721355
         + (-160043120)
         + (882270997);

      while (true) {
         switch (var5) {
            case -707546196:
            default:
               int var4 = this.f.flags(var1, var2, var3) | 64;
               if ((var4 & (1)) != 0) {
                  var5 = 1583966236;
                  var5 = vk.ah(var5, 1409191226);
               } else {
                  var5 = Math.max((1819968508) / 6, -1894220997)
                     ^ -741885961;
               }

               while (true) {
                  switch (var5) {
                     case -1043080030:
                        throw null;
                     case -1043080029:
                        return var4;
                     case -1043080028:
                     default:
                        this.s = (boolean)(1);
                        var5 = 1819968508;
                        var5 = vk.ai(var5, -1456829329);
                  }
               }
            case -707546195:
               rR.g(Double.longBitsToDouble(Long.parseUnsignedLong("31p5c2eh8j549", 32) ^ -8136689426420362103L));
               hi.values();
               var5 = Math.max((-1114399917) * -859628673, 822564502)
                  + (-425553444)
                  - (17597299);
         }
      }
   }

   public boolean e(int var1, int var2, int var3) {
      int var9 = 974273083;
      var9 = vk.u(var9, 450107153);
      int var4;
      short[] var5;
      switch (var9) {
         case 800989949:
            bX.E(Long.parseUnsignedLong("5hsk171f8e7lq", 32) ^ 6409327298805702331L);
            SkyBridge.fog(0);
            return (boolean)ct.p(
               10,
               2,
               -1,
               1,
               2,
               -1,
               -1,
               16,
               13
            );
         case 800989950:
         default:
            var4 = this.a(var1, var2, var3);
            if (var4 < 0) {
               var9 = 325029592;
               var9 = vk.k(var9, 137952463);
            } else {
               var9 = (-777752705) * -465752411 + (-1859363671);
            }

            switch (var9) {
               case -378270845:
                  qY.i();
                  return (boolean)(1);
               case -378270844:
                  var5 = this.g[var4];
                  if (var5 == null) {
                     var9 = -145668338;
                     var9 = vk.m(var9, -336986456);
                  } else {
                     var9 = 525242710;
                     var9 = vk.l(var9, -1696694833);
                  }
                  break;
               case -378270843:
               default:
                  return this.f(this.l(var1, var2, var3), var1, var2, var3);
            }
      }

      while (true) {
         switch (var9) {
            case -623625325:
               dz.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kt8qcjk1toq", 32) ^ 4671262863363471130L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8gk2if0gisu38", 32) ^ 4008294344265988200L),
                  64
               );
               var9 = -1489065014;
               var9 = vk.i(var9, -726557680);
               break;
            case -623625324:
               int var6 = this.b(var1, var2, var3);
               int var7 = var5[var6] & 65535;
               if (var7 == 0) {
                  var9 = (1045355644 + 856107570) * -1059265149
                     ^ 2098463660
                     ^ 1519819090
                     ^ 1642547255;
               } else {
                  var9 = -221516865;
                  var9 = vk.n(var9, -1924526159);
               }

               while (true) {
                  int var10000;
                  switch (var9) {
                     case 1994572734:
                        if ((var7 & 128) != 0) {
                           var9 = (473656710 ^ 617949648 ^ 46274803)
                              + -381011658
                              - -1399598567;
                        } else {
                           var9 = 2647821
                              + -280908227
                              + (1249972644)
                              + 1022860498;
                        }
                        continue;
                     case 1994572735:
                        var10000 = 0;
                        var9 = -1121061149;
                        var9 = vk.q(var9, -488805446);
                        break;
                     case 1994572736:
                        boolean var8 = this.f(var7, var1, var2, var3);
                        int var10002 = var7 | 128;
                        if (var8) {
                           var9 = -139662538;
                           var9 = vk.s(var9, 2015164959);
                        } else {
                           var9 = 778692651;
                           var9 = vk.r(var9, -953772359);
                        }

                        int var10003;
                        label69:
                        while (true) {
                           switch (var9) {
                              case -2019730045:
                              default:
                                 var10003 = 256;
                                 var9 = 981083537 / (9)
                                    + 1596678984
                                    + (-439523611);
                                 break label69;
                              case -2019730044:
                                 nf.f(0, (boolean)((int)1873896099L ^ true));
                                 var9 = 791035103;
                                 var9 = vk.j(var9, -1249035860);
                                 break;
                              case -2019730043:
                                 var10003 = 0;
                                 var9 = 1359455322;
                                 var9 = vk.t(var9, -1008987301);
                                 break label69;
                           }
                        }

                        switch (var9) {
                           case 1266164653:
                              rp.u(-1, 1000);
                           case 1266164654:
                           default:
                              var5[var6] = (short)(var10002 | var10003);
                              return var8;
                        }
                     case 1994572737:
                        var10000 = 1;
                        var9 = (-1121061149) - 2058848311 + (605248751);
                        break;
                     case 1994572738:
                        if ((var7 & (256)) != 0) {
                           var9 = (-1230966313 + -1683460487 ^ -145368194)
                                 - (1068935404)
                              ^ 327471491;
                        } else {
                           var9 = -532678468;
                           var9 = vk.p(var9, 2088056878);
                        }
                        continue;
                     case 1994572739:
                     default:
                        var7 = this.d(var1, var2, var3);
                        var9 = -221516865;
                        var9 = vk.o(var9, 235428284);
                        continue;
                     case 1994572740:
                        hu.b();
                        sC.D();
                        return (boolean)(0);
                  }

                  switch (var9) {
                     case 1720306587:
                     default:
                        return (boolean)var10000;
                     case 1720306588:
                        return (boolean)(1);
                  }
               }
            case -623625323:
            default:
               this.g[var4] = var5 = new short[4096];
               var9 = (525242710 / 12 + 674187267) * (2071622587)
                  - (679094312);
         }
      }
   }

   private boolean f(int var1, int var2, int var3, int var4) {
      int var5 = 318624683;
      var5 = vk.F(var5, -737091496);

      while (true) {
         int var10000;
         switch (var5) {
            case 292648196:
               return (boolean)((int)-164905295L ^ true);
            case 292648197:
               if ((this.c(var2, var3 + 2, var4) & (7)) == (2)) {
                  var5 = (591963027) / 12 ^ 327273799;
               } else {
                  var5 = 34115993;
                  var5 = vk.D(var5, -1934045932);
               }
               continue;
            case 292648198:
               if ((this.c(var2, var3 - 1, var4) & 8) == 0) {
                  var5 = Math.max(-538923125, 2011789375) * 1964420359
                        + (-1423018895)
                     ^ -934534098;
               } else {
                  var5 = 584597378;
                  var5 = vk.B(var5, 1340085784);
               }
               continue;
            case 292648199:
               if (var3 > -64) {
                  var5 = -892323618;
                  var5 = vk.A(var5, -255291004);
               } else {
                  var5 = Math.max(-538923125, 2011789375) * (1964420359)
                        + -1423018895
                     ^ -934534098;
               }
               continue;
            case 292648200:
               if ((this.c(var2, var3 + 1, var4) & 7) == (2)) {
                  var5 = -368592562;
                  var5 = vk.z(var5, 224503029);
               } else {
                  var5 = Math.max(-538923125, 2011789375) * (1964420359)
                        + -1423018895
                     ^ -934534098;
               }
               continue;
            case 292648201:
            default:
               if ((var1 & (7)) == (2)) {
                  var5 = -843367900 * -284982463 ^ 1153915436;
               } else {
                  var5 = -538923125;
                  var5 = vk.y(var5, -616118550);
               }
               continue;
            case 292648202:
               throw null;
            case 292648203:
               var10000 = 1;
               var5 = -1466263446;
               var5 = vk.E(var5, -592551935);
               break;
            case 292648204:
               if (this.g(var2, var3 - 1, var4)) {
                  var5 = Math.max(
                        (-688323319) * (1609436405) ^ 1055929680, 1056695350
                     )
                     - (1101697992);
               } else {
                  var5 = 591963027;
                  var5 = vk.C(var5, 2062561506);
               }
               continue;
            case 292648205:
               var10000 = 0;
               var5 = Math.max(-1466263446 + -1742826829 - 1306627558, -2055649553)
                     / (15)
                  ^ 1106086931;
         }

         switch (var5) {
            case -1091371792:
               rj.c(
                  Float.intBitsToFloat(1065353216),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5rd4o2au3kit2", 32) ^ -7096379906594288734L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("19006em7rdkju", 32) ^ 6099569847311979134L),
                  (boolean)(1),
                  1,
                  10,
                  (boolean)((int)-1720312586L ^ true),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(1065353216),
                  (boolean)(0),
                  0,
                  0,
                  (boolean)((int)-830097795L ^ true),
                  Float.intBitsToFloat(-1082130432)
               );
               qk.e(0);
               return false;
            case -1091371791:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean g(int var1, int var2, int var3) {
      int var6 = -960208798;
      var6 = vk.x(var6, -1619549724);
      double var4;
      switch (var6) {
         case -180063018:
            vl.j(
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1093664768),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1092616192)
            );
         case -180063017:
         default:
            var4 = this.j(var1, var2, var3);
            if (Double.isFinite(var4)) {
               var6 = (294033520 / (12) / (5) - (-1167965097))
                     * (-154687919)
                  + (-1348744126);
            } else {
               var6 = (
                        Math.max(1253770631 - (196791766), 1407220081)
                           - (1255864217)
                     )
                     / (2)
                  - (-1388608764);
            }
      }

      while (true) {
         int var10000;
         switch (var6) {
            case 1464286695:
               throw null;
            case 1464286696:
               var10000 = 0;
               var6 = (939946191 + (-299049274))
                     * 1035551181
                     / 2
                     / (8)
                  - (180983880);
               break;
            case 1464286697:
            default:
               if (var4
                  > var2
                     + Double.longBitsToDouble(Long.parseUnsignedLong("bk8ba7pgkhr06", 32) ^ -8804138980379923450L)
                     + Double.longBitsToDouble(Long.parseUnsignedLong("atpcjug6jh1sh", 32) ^ -8046431684942534116L)) {
                  var6 = -1926778784;
                  var6 = vk.w(var6, -1766439034);
               } else {
                  var6 = (
                           Math.max((1253770631) - (196791766), 1407220081)
                              - (1255864217)
                        )
                        / 2
                     - -1388608764;
               }
               continue;
            case 1464286698:
               var10000 = 1;
               var6 = ((939946191) + -299049274)
                     * 1035551181
                     / (2)
                     / 8
                  - (180983880);
         }

         while (true) {
            switch (var6) {
               case -279580498:
               default:
                  return (boolean)var10000;
               case -279580497:
                  nu.q(
                     1000,
                     1,
                     2,
                     256,
                     Float.intBitsToFloat(-1090519040)
                  );
                  gD.X(Double.longBitsToDouble(Long.parseUnsignedLong("bbnl8u1a8uvee", 32) ^ -5341646357850522162L));
                  var6 = -1226909040;
                  var6 = vk.v(var6, 1510718901);
            }
         }
      }
   }

   public int h(int var1, int var2, int var3) {
      int[] var5;
      int var10;
      var10 = 425458103;
      var10 = vk.h(var10, -1712160041);
      label47:
      switch (var10) {
         case -1193273957:
         default:
            int var4 = this.a(var1, var2, var3);
            if (var4 < 0) {
               var10 = (-855868308 * (-653945383) - (1354789367)) / 3
                  ^ -421118792;
            } else {
               var10 = Math.max(
                     Math.max(Math.max(-1864175209, -481863486), 1409903773),
                     -723962642
                  )
                  + (-1526779999);
            }

            switch (var10) {
               case -116876227:
                  qN.d(
                     Double.longBitsToDouble(Long.parseUnsignedLong("2c4r73k3rn5qh", 32) ^ 2743649972380211025L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("q9ejnanjg6if", 32) ^ 947396095388424783L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("cfu7kfb67941n", 32) ^ -4037208257684271049L)
                  );
               case -116876225:
               default:
                  int var7 = this.k(gZ.M(var1, var2, var3));
                  if (this.o[var7] == (Long.parseUnsignedLong("884c06rnljem4", 32) ^ 293156424188017348L)) {
                     var10 = 1009867394;
                     var10 = vk.f(var10, -1787042673);
                  } else {
                     var10 = 1524914886 - -2055525656;
                  }

                  int var17;
                  switch (var10) {
                     case -714526754:
                        var17 = this.q[var7] - (1);
                        var10 = (
                              (-7485892) / 7 / 14 + 1082001907
                                 ^ -1800723181
                           )
                           + 596065023;
                        break;
                     case -714526753:
                        throw null;
                     case -714526752:
                     default:
                        var17 = -1;
                        var10 = (
                              -7485892 / (7) / 14 + (1082001907)
                                 ^ -1800723181
                           )
                           + 596065023;
                  }

                  switch (var10) {
                     case -127978111:
                     default:
                        return var17;
                     case -127978110:
                        ct.q(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7k3gv7uilj4tj", 32) ^ -5036678875042966605L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dc6tn7jo37nnn", 32) ^ -3018617652865933577L),
                           -1,
                           10,
                           0,
                           2,
                           100,
                           -8,
                           1
                        );
                        return tM.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("f062qm91fu1di", 32) ^ 5757951845267867058L),
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("2s8nbp5veh9ia", 32) ^ 1284348094404142666L)
                        );
                  }
               case -116876226:
                  var5 = this.h[var4];
                  if (var5 == null) {
                     var10 = Math.max(1612879729, 998279858) - 992192405;
                  } else {
                     var10 = (-1113220036 / (13) ^ 1181955605)
                           / 9
                           * (1827675401)
                        ^ 572924733;
                  }
                  break label47;
            }
         case -1193273956:
            return 100;
      }

      int var10000;
      label50:
      while (true) {
         switch (var10) {
            case 620687324:
            default:
               var10000 = -1;
               var10 = -528960496;
               var10 = vk.g(var10, 954223802);
               break label50;
            case 620687325:
               var10000 = var5[this.b(var1, var2, var3)] - (1);
               var10 = Math.max(
                     Math.max(-528960496, -216336201)
                        / (3)
                        * (2087920491),
                     -476633563
                  )
                  - 596601319;
               break label50;
            case 620687326:
               rd.c();
               var10 = -140922078;
               var10 = vk.e(var10, -856904649);
         }
      }

      switch (var10) {
         case -1073234883:
            ki.c(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432));
            return aP.a();
         case -1073234882:
         default:
            return var10000;
      }
   }

   public void i(int var1, int var2, int var3, int var4) {
      int var7 = 1037821289;
      var7 = vk.am(var7, -1414099649);
      int var5;
      int[] var6;
      switch (var7) {
         case -1994090436:
            in.a(Long.parseUnsignedLong("7r8ret38ogoe2", 32) ^ 9053201622171673027L, (boolean)((int)1335362438L ^ true));
            pK.a();
         case -1994090437:
         default:
            var5 = this.a(var1, var2, var3);
            if (var5 < 0) {
               var7 = -1662167847;
               var7 = vk.aj(var7, -1315240594);
            } else {
               var7 = Math.max(-1926222351 / 15, -587797073)
                  - -763008274;
            }

            switch (var7) {
               case 634593449:
                  nu.r(1, 1, 100);
                  return;
               case 634593450:
               default:
                  this.l(var1, var2, var3);
                  this.q[this.k(gZ.M(var1, var2, var3))] = var4 + 1;
                  return;
               case 634593451:
                  var6 = this.h[var5];
                  if (var6 == null) {
                     var7 = Math.max(Math.max(550104679, -86918941), -327842034)
                        - 1136488578;
                  } else {
                     var7 = 931122892;
                     var7 = vk.ak(var7, -230331950);
                  }
            }
      }

      while (true) {
         switch (var7) {
            case -586383900:
               var6[this.b(var1, var2, var3)] = var4 + 1;
               return;
            case -586383898:
               aX.i(Float.intBitsToFloat(-1082130432));
            case -586383899:
            default:
               this.h[var5] = var6 = new int[4096];
               var7 = 931122892;
               var7 = vk.al(var7, 519228798);
         }
      }
   }

   public double j(int var1, int var2, int var3) {
      int var14 = -90177808;
      var14 = vk.ag(var14, 732774893);

      while (true) {
         switch (var14) {
            case 1540448526:
               iz.q(
                  (boolean)((int)-71940595L ^ true),
                  16,
                  0,
                  (boolean)((int)574798536L ^ true),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ughs67rvtfq2", 32) ^ 5711193462770941762L),
                  (boolean)((int)2145857068L ^ true)
               );
               wk.h(1000);
               return Double.longBitsToDouble(Long.parseUnsignedLong("2g11jve52hvi9", 32) ^ 1721558113010122313L);
            case 1540448527:
               long var4 = gZ.M(var1, var2, var3);
               int var6 = this.t.length - 1;
               int var7 = gZ.P(var4) & var6;
               var14 = -2024615087;
               var14 = vk.S(var14, 55107255);

               while (true) {
                  switch (var14) {
                     case 1840447596:
                        return this.u[var7];
                     case 1840447597:
                        af.s(0);
                        var14 = -1128905506;
                        var14 = vk.P(var14, 860609986);
                        break;
                     case 1840447598:
                        double var8 = this.f.supportHeight(var1, var2, var3);
                        if ((this.v + 1) * 2 > this.t.length) {
                           var14 = (
                                 ((-1387165832) - -810356919) * (-618163367)
                                    ^ 1278618886
                              )
                              - (240249561);
                        } else {
                           var14 = 1311062955;
                           var14 = vk.W(var14, -33983609);
                        }

                        label93:
                        while (true) {
                           switch (var14) {
                              case -1085874825:
                                 this.t[var7] = var4;
                                 this.u[var7] = var8;
                                 this.v += 1;
                                 return var8;
                              case -1085874824:
                              default:
                                 long[] var10 = this.t;
                                 double[] var11 = this.u;
                                 this.t = gZ.Q(var10.length * 2);
                                 this.u = new double[this.t.length];
                                 var6 = this.t.length - 1;
                                 int var12 = 0;
                                 var14 = -1293623011;
                                 var14 = vk.X(var14, -307100880);

                                 label91:
                                 while (true) {
                                    switch (var14) {
                                       case 270236556:
                                          throw null;
                                       case 270236557:
                                          if (var10[var12] == (Long.parseUnsignedLong("al6s65fout79q", 32) ^ 3070195094283787578L)) {
                                             var14 = -2058001502;
                                             var14 = vk.aa(var14, -1688244922);
                                          } else {
                                             var14 = -2022609633;
                                             var14 = vk.Z(var14, -1462198321);
                                          }
                                          break;
                                       case 270236558:
                                       default:
                                          if (var12 < var10.length) {
                                             var14 = -1990960186;
                                             var14 = vk.Y(var14, -1990049050);
                                          } else {
                                             var14 = 1746256874 - (1476020315);
                                          }
                                          break;
                                       case 270236559:
                                          var7 = gZ.P(var4) & var6;
                                          var14 = (
                                                (1973887387)
                                                      + 1729317270
                                                      - (-760775820)
                                                      + (296265236)
                                                   ^ -25469622
                                             )
                                             - (-710587126);
                                          break;
                                       case 270236560:
                                          var12++;
                                          var14 = -1293623011;
                                          var14 = vk.af(var14, 1539775827);
                                          break;
                                       case 270236561:
                                          if (this.t[var7] == (Long.parseUnsignedLong("3ph4kt950irdn", 32) ^ -4844583565158421065L)) {
                                             var14 = -38303342 - 1047571483;
                                             continue label93;
                                          }

                                          var14 = (
                                                   Math.max(627173315, 1874219997) - 1079619772
                                                      ^ 1308888620
                                                )
                                                / 9
                                             + 88769740;
                                          break;
                                       case 270236562:
                                          var14 = (1494104511)
                                             + (-972941590)
                                             - -214732524
                                             + 2076124408
                                             - (-1753184003);
                                          break;
                                       case 270236563:
                                          int var13 = gZ.P(var10[var12]) & var6;
                                          var14 = -1251085186;
                                          var14 = vk.ab(var14, -487989969);

                                          while (true) {
                                             switch (var14) {
                                                case -443311417:
                                                   uC.d();
                                                   uL.r(
                                                      1,
                                                      3,
                                                      -1,
                                                      1,
                                                      1000,
                                                      Float.intBitsToFloat(1065353216),
                                                      Float.intBitsToFloat(-1082130432)
                                                   );
                                                case -443311416:
                                                   this.t[var13] = var10[var12];
                                                   this.u[var13] = var11[var12];
                                                   var14 = 1494104511;
                                                   var14 = vk.ae(var14, -2097289370);
                                                   continue label91;
                                                case -443311415:
                                                default:
                                                   if (this.t[var13] != Long.MIN_VALUE) {
                                                      var14 = Math.max(
                                                            -1518695164 ^ 1843778870, -2002024474
                                                         )
                                                         + (-102291952)
                                                         + 588061832;
                                                   } else {
                                                      var14 = -1360459994;
                                                      var14 = vk.ac(var14, 279032718);
                                                   }
                                                   break;
                                                case -443311414:
                                                   var13 = var13 + (1) & var6;
                                                   var14 = -1251085186;
                                                   var14 = vk.ad(var14, 2074083447);
                                             }
                                          }
                                       case 270236564:
                                          var7 = var7 + 1 & var6;
                                          var14 = (
                                                1973887387
                                                      + (1729317270)
                                                      - -760775820
                                                      + (296265236)
                                                   ^ -25469622
                                             )
                                             - (-710587126);
                                    }
                                 }
                              case -1085874823:
                                 return fg.j(
                                    (boolean)(1),
                                    1.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d0ak7mfc99eem", 32) ^ -3446793358296172074L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7ibt4kis50ca0", 32) ^ 8732379229868536128L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ecomvt3s45hgr", 32) ^ 6449963808038503963L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9cqu007lil224", 32) ^ 2998201091418130500L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f5epmmvui2hpq", 32) ^ 3646005537186858810L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9044h18q1o2lp", 32) ^ -5773455249279022407L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ehup7n3lmvvh0", 32) ^ -6270374381005832672L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ctsre6vvgsei4", 32) ^ -1075394699230037436L)
                                 );
                           }
                        }
                     case 1840447599:
                        var7 = var7 + 1 & var6;
                        var14 = -2024615087;
                        var14 = vk.V(var14, -2111970508);
                        break;
                     case 1840447600:
                        if (this.t[var7] == var4) {
                           var14 = ((1176760250) + (-520777866)) * -178378615
                              + (-510758980);
                        } else {
                           var14 = Math.max(
                                 (636628644) / 3 - 295571457,
                                 -495609035
                              )
                              - (-1923809508);
                        }
                        break;
                     case 1840447601:
                     default:
                        if (this.t[var7] != (Long.parseUnsignedLong("83n9d8vjh60go", 32) ^ 134313350733693464L)) {
                           var14 = -267728473;
                           var14 = vk.U(var14, -74981779);
                        } else {
                           var14 = -1118198942;
                           var14 = vk.T(var14, -1512162926);
                        }
                  }
               }
            case 1540448528:
            default:
               if (this.t == null) {
                  var14 = 1600303578;
                  var14 = vk.R(var14, 1136891676);
               } else {
                  var14 = -1675778044;
                  var14 = vk.Q(var14, -418122675);
               }
               break;
            case 1540448529:
               this.t = gZ.Q(256);
               this.u = new double[256];
               var14 = -94345192
                     * 22712247
                     * (177668551)
                     / (11)
                  ^ 1595764807;
         }
      }
   }

   private int k(long var1) {
      int var5 = 1206216739;
      var5 = vk.d(var5, 125753243);

      while (true) {
         switch (var5) {
            case 1421345089:
            default:
               int var3 = this.o.length - (1);
               int var4 = gZ.P(var1) & var3;
               var5 = (Math.max(1467320998, 1786613610) ^ 1237754795)
                  + -815468774;

               while (true) {
                  switch (var5) {
                     case -215999525:
                     default:
                        if (this.o[var4] != var1) {
                           var5 = 567655743;
                           var5 = vk.b(var5, 1013844533);
                        } else {
                           var5 = 1106866486;
                           var5 = vk.a(var5, 1632030791);
                        }
                        break;
                     case -215999524:
                        var4 = var4 + 1 & var3;
                        var5 = (Math.max(1467320998, 1786613610) ^ 1237754795)
                           + (-815468774);
                        break;
                     case -215999523:
                        if (this.o[var4] != (Long.parseUnsignedLong("2snet6rgmi7v4", 32) ^ -5882302310496264220L)) {
                           var5 = -422770482 - -866236701
                              ^ 1003803285
                              ^ -761657182;
                        } else {
                           var5 = 1106866486;
                           var5 = vk.c(var5, -1160996490);
                        }
                        break;
                     case -215999522:
                        return br.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("14joe6je2ng51", 32) ^ 3291865472826065057L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dtb4qk547dm8f", 32) ^ 2201867285326911759L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b0825s3aui60p", 32) ^ -8083884499166226407L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8knq7110ainja", 32) ^ -5354983331150078358L),
                           (boolean)(1),
                           (boolean)(1),
                           -1,
                           100
                        );
                     case -215999521:
                        return var4;
                  }
               }
            case 1421345090:
               iC.h(
                  2,
                  1,
                  -1,
                  31,
                  3,
                  -2
               );
               var5 = (-539862034 / 8 / 9 + (-2037569784))
                     / (7)
                  + (-527560823);
         }
      }
   }

   private int l(int var1, int var2, int var3) {
      int var13 = 801737768;
      var13 = vk.at(var13, -1708052857);
      long var4;
      int var6;
      switch (var13) {
         case 1207998683:
            return dq.a();
         case 1207998684:
         default:
            var4 = gZ.M(var1, var2, var3);
            var6 = this.k(var4);
            if (this.o[var6] == var4) {
               var13 = 324498651;
               var13 = vk.ao(var13, 915164577);
            } else {
               var13 = 144183001;
               var13 = vk.an(var13, 1767905024);
            }
      }

      while (true) {
         switch (var13) {
            case -259926086:
            default:
               return this.p[var6] & (65535);
            case -259926085:
               int var7 = this.d(var1, var2, var3);
               if ((this.r + 1) * 2 > this.o.length) {
                  var13 = Math.max(-1952344109, 1159913336)
                        * (-811195435)
                        * -2048653439
                     + (1547996647);
               } else {
                  var13 = -2087661788;
                  var13 = vk.ap(var13, -864335326);
               }

               label54:
               while (true) {
                  switch (var13) {
                     case 17905854:
                        this.o[var6] = var4;
                        this.p[var6] = (short)var7;
                        this.r += 1;
                        return var7;
                     case 17905855:
                     default:
                        long[] var8 = this.o;
                        short[] var9 = this.p;
                        int[] var10 = this.q;
                        this.o = gZ.Q(var8.length * 2);
                        this.p = new short[this.o.length];
                        this.q = new int[this.o.length];
                        int var11 = 0;
                        var13 = -126847695;
                        var13 = vk.aq(var13, 677348864);

                        while (true) {
                           switch (var13) {
                              case -1936949554:
                                 var6 = this.k(var4);
                                 var13 = -2087661788;
                                 var13 = vk.as(var13, 619855314);
                                 continue label54;
                              case -1936949553:
                                 var13 = Math.max(-1527366371, -178127461) * -1710828269
                                    - 1633503918;
                                 break;
                              case -1936949552:
                              default:
                                 if (var11 < var8.length) {
                                    var13 = ((-591356629) + 742450245 + (-1205007018))
                                          * -369549133
                                       + (270783611)
                                       + -2106845723;
                                 } else {
                                    var13 = Math.max(
                                          -1486795533 / 11,
                                          1608025189
                                       )
                                       + (749992553);
                                 }
                                 break;
                              case -1936949551:
                                 int var12 = this.k(var8[var11]);
                                 this.o[var12] = var8[var11];
                                 this.p[var12] = var9[var11];
                                 this.q[var12] = var10[var11];
                                 var13 = -1527366371;
                                 var13 = vk.ar(var13, -327612101);
                                 break;
                              case -1936949550:
                                 if (var8[var11] == (Long.parseUnsignedLong("1q2crir8jb67f", 32) ^ -7130997462907119377L)) {
                                    var13 = 1759705177 + (132825470) - (-465487096);
                                 } else {
                                    var13 = -1574646245 / (16) + -1838534161;
                                 }
                                 break;
                              case -1936949549:
                                 var11++;
                                 var13 = (-126847695 + (-205045312)) * (1630323799)
                                    + -618606871;
                                 break;
                              case -1936949548:
                                 return dq.a();
                           }
                        }
                     case 17905856:
                        throw null;
                  }
               }
            case -259926084:
               ci.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dsvl17p1jh6s1", 32) ^ -7036697128978572415L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fs5oioicht9n9", 32) ^ -4749306646447085847L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cfsr330cjsa8n", 32) ^ -8657779853489198825L),
                  Float.intBitsToFloat(1098907648),
                  Float.intBitsToFloat(-1082130432),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dku9v8nocrdoc", 32) ^ -7315746550061353204L)
               );
               ly.I(
                  -1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dmse4u2g3dvhi", 32) ^ 1975326449337826866L)
               );
               var13 = (-622445479 + 547115238 - -1865971663) / (11)
                  - (-2002853939);
         }
      }
   }

}
