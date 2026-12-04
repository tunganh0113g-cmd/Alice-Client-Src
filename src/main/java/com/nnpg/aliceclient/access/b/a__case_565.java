package com.nnpg.aliceclient.access.b;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.render.Projection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public record a(
   JsonObject access,
   JsonObject manifest,
   JsonObject lease,
   String payloadRevision,
   long accessExpSeconds,
   long accessGraceExpSeconds,
   long leaseExpiresAtMillis,
   long serverTimeMillis,
   String leaseSubKey,
   String leaseToken
) {
   private final JsonObject a;
   private final JsonObject b;
   private final JsonObject c;
   private final String d;
   private final long e;
   private final long f;
   private final long g;
   private final long h;
   private final String i;
   private final String j;
public a(
      JsonObject access,
      JsonObject manifest,
      JsonObject lease,
      String payloadRevision,
      long accessExpSeconds,
      long accessGraceExpSeconds,
      long leaseExpiresAtMillis,
      long serverTimeMillis,
      String leaseSubKey,
      String leaseToken
   ) {
      this.a = access;
      this.b = manifest;
      this.c = lease;
      this.d = payloadRevision;
      this.e = accessExpSeconds;
      this.f = accessGraceExpSeconds;
      this.g = leaseExpiresAtMillis;
      this.h = serverTimeMillis;
      this.i = leaseSubKey;
      this.j = leaseToken;
   }

   public long a() {
      int var3 = Math.max((-1770661987) / 6 + (-884501740), -1147938428)
            * (-1286434865)
         ^ -1196169142;

      JsonElement var10000;
      label64:
      while (true) {
         switch (var3) {
            case -2082048524:
               var10000 = this.c.get("iat");
               var3 = (
                     -1039161567 * -1573311435 - -806021042
                        ^ -269164863
                  )
                  + 1822649834;
               break label64;
            case -2082048523:
               var10000 = null;
               var3 = (
                     -1039161567 * (-1573311435) - (-806021042)
                        ^ -269164863
                  )
                  + 1822649834;
               break label64;
            case -2082048521:
               kx.A(
                  31,
                  16,
                  2,
                  -1,
                  Float.intBitsToFloat(1073741824)
               );
               au.a(
                  Double.longBitsToDouble(Long.parseUnsignedLong("eqfnuvda7itbo", 32) ^ -5963048501184465544L),
                  -1,
                  (boolean)((int)1616029556L ^ true)
               );
            case -2082048522:
            default:
               if (this.c == null) {
                  var3 = 1243904624;
                  var3 = iq.k(var3, -1781399717);
               } else {
                  var3 = Math.max(
                        Math.max(-741673794 * 794066307, 1727013056), -841230548
                     )
                     - -485905716;
               }
         }
      }

      JsonElement var1;
      switch (var3) {
         case 911434032:
         default:
            var1 = var10000;
            if (var1 != null) {
               var3 = 2065929733;
               var3 = iq.l(var3, -1378772274);
            } else {
               var3 = 1996824483
                  - (701402528)
                  + -263787660
                  + -1819371669;
            }
            break;
         case 911434033:
            return Long.parseUnsignedLong("1qdoe69klkmhk", 32) ^ 2105166960497678900L;
      }

      while (true) {
         switch (var3) {
            case -787737377:
            default:
               if (var1.isJsonPrimitive()) {
                  var3 = Math.max(-635536536, -1776380373) - (462101036) + 309900196;
               } else {
                  var3 = -1064753129;
                  var3 = iq.m(var3, 531238656);
               }
               break;
            case -787737376:
               if (!var1.getAsJsonPrimitive().isNumber()) {
                  var3 = -1064753129;
                  var3 = iq.n(var3, 2075401712);
               } else {
                  var3 = -729621472 / 14 ^ 1963558471 ^ 1491162161;
               }
               break;
            case -787737375:
               throw null;
            case -787737374:
               return Long.parseUnsignedLong("9scn574uguste", 32) ^ -7047318432881085522L;
            case -787737373:
               try {
                  var13 = var1.getAsJsonPrimitive().getAsBigDecimal().longValueExact();
               } catch (ArithmeticException | NumberFormatException var4) {
                  var3 = Math.max(324400137, 1500211025) * (544727593)
                     - (1900138325);
                  switch (var3) {
                     case -657572188:
                     default:
                        return Long.parseUnsignedLong("fkvqshvl400bl", 32) ^ -396496469005172363L;
                     case -657572187:
                        return fH.m(-1, -8, 0);
                  }
               }

               var3 = (1166376031 + (1248730490)) * 549310129 ^ 1983971395;

               while (true) {
                  switch (var3) {
                     case 875560266:
                     default:
                        return var13;
                     case 875560267:
                        iQ.m(
                           (boolean)(1),
                           8520,
                           (boolean)((int)1627662170L ^ true),
                           2,
                           1
                        );
                        bR.n(Double.longBitsToDouble(Long.parseUnsignedLong("8use0iv3kc01a", 32) ^ -8110489695801704406L), 1);
                        var3 = Math.max((2041983012) - (1530940098), -615371949)
                           + (-1788818322);
                  }
               }
         }
      }
   }

   public List<String> b() {
      int var5 = Math.max((-1856957481) / (14), 286485542)
         - 604983546
         - (-965306728);

      JsonElement var10000;
      label77:
      while (true) {
         switch (var5) {
            case 646808723:
               var10000 = this.b.get("watermarks");
               var5 = (-512760724 * -504309323 ^ 861040909)
                     / 9
                  ^ -1754597587;
               break label77;
            case 646808725:
               eH.c(Long.parseUnsignedLong("1q62fi1b1d12o", 32) ^ 2096513107879167066L);
               hS.b();
            case 646808724:
            default:
               if (this.b == null) {
                  var5 = -1841015610;
                  var5 = iq.a(var5, -1855752848);
               } else {
                  var5 = ((143773431) * (-1141830859) ^ -2046953749 ^ 921100788)
                        / 4
                     ^ -651322148;
               }
               break;
            case 646808726:
               var10000 = null;
               var5 = -912589942;
               var5 = iq.b(var5, 1553214242);
               break label77;
         }
      }

      JsonElement var1;
      switch (var5) {
         case -1720085396:
         default:
            var1 = var10000;
            if (var1 != null) {
               var5 = (-1307231200) / (15) + (-520001073);
            } else {
               var5 = -1453691124;
               var5 = iq.c(var5, 1314846092);
            }
            break;
         case -1720085395:
            dS.g(Double.longBitsToDouble(Long.parseUnsignedLong("8r8iqt5nibc5o", 32) ^ 3621557008997920952L));
            return bp.k(
               Double.longBitsToDouble(Long.parseUnsignedLong("a6hgi838pldcv", 32) ^ 2068861148427105695L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9g4piro39ko8s", 32) ^ -7488585826212093668L),
               Double.longBitsToDouble(Long.parseUnsignedLong("qhd5crfugjgk", 32) ^ -5573867102539330028L),
               Double.longBitsToDouble(Long.parseUnsignedLong("a31rimaeb6p0r", 32) ^ 2195349454825153563L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3jksg6fd2i935", 32) ^ 8778518651053089893L),
               Double.longBitsToDouble(Long.parseUnsignedLong("at3nauldgp1sp", 32) ^ -7967172351256393831L)
            );
      }

      while (true) {
         switch (var5) {
            case -607149819:
            default:
               if (!var1.isJsonArray()) {
                  var5 = Math.max(-1453691124, 2101739)
                     + (1759877698)
                     - -1947068392
                     + (-21230349);
               } else {
                  var5 = -1212357382;
                  var5 = iq.d(var5, 135771682);
               }
               break;
            case -607149818:
               Projection.clipToScreen(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(-1082130432),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5472ltkoauc41", 32) ^ 1305012469242998913L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8nas7djnr1suv", 32) ^ -8382457379472477217L),
                  (boolean)((int)-1141259388L ^ true)
               );
            case -607149817:
               ArrayList var2 = new ArrayList();
               Iterator var3 = var1.getAsJsonArray().iterator();
               var5 = 537321343;
               var5 = iq.e(var5, -857850992);

               label69:
               while (true) {
                  JsonElement var4;
                  switch (var5) {
                     case 1130778935:
                     default:
                        if (var3.hasNext()) {
                           var5 = 2047490326;
                           var5 = iq.f(var5, 697800003);
                        } else {
                           var5 = (-1050956071 + 915919980) / (4)
                              - (-1164537960);
                        }
                        continue;
                     case 1130778936:
                        var4 = (JsonElement)var3.next();
                        if (var4 != null) {
                           var5 = 450926755 / 8 ^ 1980776289;
                        } else {
                           var5 = -276553310;
                           var5 = iq.g(var5, -1961475519);
                        }
                        break;
                     case 1130778937:
                        return hW.m(
                           0,
                           -1,
                           886,
                           -9630,
                           2
                        );
                     case 1130778938:
                        return List.copyOf(var2);
                  }

                  while (true) {
                     switch (var5) {
                        case 1967926389:
                        default:
                           if (var4.isJsonPrimitive()) {
                              var5 = 1316102564;
                              var5 = iq.h(var5, 95960641);
                           } else {
                              var5 = -276553310 * 914596669
                                 - -1749989258
                                 - 186796916
                                 + (-2108451129);
                           }
                           break;
                        case 1967926390:
                           if (var4.getAsJsonPrimitive().isString()) {
                              var5 = ((655664316) / (10) ^ 602979408)
                                    + 281981267
                                 ^ 1168856986;
                           } else {
                              var5 = (-276553310) * (914596669)
                                 - -1749989258
                                 - 186796916
                                 + -2108451129;
                           }
                           break;
                        case 1967926391:
                           var5 = 537321343;
                           var5 = iq.j(var5, -987041848);
                           continue label69;
                        case 1967926392:
                           var2.add(var4.getAsString());
                           var5 = -276553310;
                           var5 = iq.i(var5, -116931772);
                           break;
                        case 1967926393:
                           nd.k(Long.parseUnsignedLong("5p2ivf3s7oc77", 32) ^ -6668247171445043435L);
                           var5 = 1919497930
                                 * 1293670927
                                 * 1429397319
                                 / 15
                              ^ -740644272;
                     }
                  }
               }
            case -607149816:
               return List.of();
         }
      }
   }

   public String c() {
      int var2 = (-646993415) / (10) - (-1771162839);

      while (true) {
         JsonElement var10000;
         switch (var2) {
            case 1706463498:
            default:
               if (this.b == null) {
                  var2 = (563121675) / 2 - -1424902664;
               } else {
                  var2 = 1589951964;
                  var2 = iq.t(var2, -1236980272);
               }
               continue;
            case 1706463499:
               throw null;
            case 1706463500:
               var10000 = this.b.get("sha256");
               var2 = (279553960 - (1906025879) + 1127496134) * (1596700107)
                  - -940806328
                  + 812615770;
               break;
            case 1706463501:
               var10000 = null;
               var2 = 279553960;
               var2 = iq.u(var2, -598904200);
         }

         JsonElement var1;
         switch (var2) {
            case 2104790926:
               qY.i();
               as.c(15);
               return eN.a();
            case 2104790927:
            default:
               var1 = var10000;
               if (var1 != null) {
                  var2 = 636360949;
                  var2 = iq.w(var2, -1519955464);
               } else {
                  var2 = 848452691;
                  var2 = iq.v(var2, 985994257);
               }
         }

         while (true) {
            String var12;
            switch (var2) {
               case 1756926363:
               default:
                  if (var1.isJsonPrimitive()) {
                     var2 = -1023337719
                        + 1423047740
                        + 1488554416
                        + (1797143903)
                        - (230951712)
                        - (1697530263);
                  } else {
                     var2 = 848452691;
                     var2 = iq.x(var2, -1048207974);
                  }
                  continue;
               case 1756926364:
                  var12 = var1.getAsString();
                  var2 = (917318128) / (16) * (1564316017)
                     ^ 1657685887
                     ^ 1313398027;
                  break;
               case 1756926365:
                  if (var1.getAsJsonPrimitive().isString()) {
                     var2 = -1724294182;
                     var2 = iq.y(var2, 601495808);
                  } else {
                     var2 = Math.max(
                              (848452691) / 5 / (11), -1185036014
                           )
                           * (-1473638215)
                        - 659621741;
                  }
                  continue;
               case 1756926366:
                  throw null;
               case 1756926367:
                  var12 = null;
                  var2 = (917318128) / (16) * 1564316017
                     ^ 1657685887
                     ^ 1313398027;
            }

            switch (var2) {
               case -623862438:
                  dA.z(9, -594, -1);
                  UiFont.Choice.values();
               case -623862437:
               default:
                  return var12;
            }
         }
      }
   }

   public long d() {
      int var3 = -350649485 / 3 * -1246829499 * 1977334041
         - -1196261278;

      while (true) {
         JsonElement var10000;
         switch (var3) {
            case -1193751961:
               var10000 = null;
               var3 = (-1073673674) * (1604289245) + (-136143886) - (-1866334871);
               break;
            case -1193751960:
               uJ.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8m7khlfb6ida2", 32) ^ 3814146101652043074L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("62ek7gfmb360f", 32) ^ 2405915626627504143L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("enmr6hlodir8k", 32) ^ -1451453697227133676L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("56cqls82f55ck", 32) ^ 7837202205788771732L)
               );
               return Long.parseUnsignedLong("5jnne6strl6op", 32) ^ 6475875235198049113L;
            case -1193751959:
            default:
               if (this.b == null) {
                  var3 = -801407317;
                  var3 = iq.o(var3, 604791120);
               } else {
                  var3 = -2004133789 * (-906351023) / 2 - 1811584575;
               }
               continue;
            case -1193751958:
               var10000 = this.b.get("size");
               var3 = -1073673674 * (1604289245) + -136143886 - (-1866334871);
         }

         JsonElement var1;
         switch (var3) {
            case 281008935:
            default:
               var1 = var10000;
               if (var1 != null) {
                  var3 = 1554160159;
                  var3 = iq.q(var3, -679034471);
               } else {
                  var3 = -1484095037;
                  var3 = iq.p(var3, -988432489);
               }
               break;
            case 281008936:
               throw null;
         }

         while (true) {
            switch (var3) {
               case 669429920:
                  if (!var1.getAsJsonPrimitive().isNumber()) {
                     var3 = -1484095037;
                     var3 = iq.s(var3, -6446772);
                  } else {
                     var3 = 8278884;
                     var3 = iq.r(var3, 1831193382);
                  }
                  break;
               case 669429921:
                  fh.d();
               case 669429923:
               default:
                  if (var1.isJsonPrimitive()) {
                     var3 = -1815886001 - (-415523387) ^ -1955686102;
                  } else {
                     var3 = Math.max((-1484095037) + 254696018, 1193104457)
                        + (1033369618)
                        + (-1557044153);
                  }
                  break;
               case 669429922:
                  return Long.parseUnsignedLong("1v21s0kpmpc0t", 32) ^ -2272132005043679262L;
               case 669429924:
                  try {
                     var14 = var1.getAsJsonPrimitive().getAsBigDecimal().longValueExact();
                  } catch (ArithmeticException | NumberFormatException var4) {
                     var3 = -553161134 + (1714857128) - (-608829068);
                     switch (var3) {
                        case 1770525062:
                        default:
                           break;
                        case 1770525063:
                           mg.values();
                           dA.y(1, 1, 2);
                     }

                     return Long.parseUnsignedLong("66euf8aoejggj", 32) ^ -7150536718723695124L;
                  }

                  var3 = ((-175696048) + -151008882)
                        * -2075876915
                        * (-293822773)
                     ^ 762164824;
                  switch (var3) {
                     case -1469374373:
                        kF.k(1, 255, 2);
                     case -1469374374:
                     default:
                        return var14;
                  }
            }
         }
      }
   }

   public JsonObject e() {
      return this.a;
   }

   public JsonObject f() {
      return this.b;
   }

   public JsonObject g() {
      return this.c;
   }

   public String h() {
      return this.d;
   }

   public long i() {
      return this.e;
   }

   public long j() {
      return this.f;
   }

   public long k() {
      return this.g;
   }

   public long l() {
      return this.h;
   }

   public String m() {
      return this.i;
   }

   public String n() {
      return this.j;
   }

}
