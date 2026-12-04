package com.nnpg.aliceclient.access.b;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.time.DateTimeException;
import java.time.Instant;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

public final class hf {
   private static final long a = 30L;
   public static final long b = 120L;
   public static final long c = 1860L;
   public static final long d = 120L;
   private static final long e = 946684800L;
   private static final long f = 4102444800L;
   private static final Pattern g = Pattern.compile("[A-Za-z0-9_-]{16}");
   private static final Pattern h = Pattern.compile("[0-9a-f]{32}");
   private static final Pattern i = Pattern.compile("[A-Za-z0-9_-]{32}");
   private static final int j = 5;
   private final me k;
   private final Map<String, PublicKey> l;
public hf(me var1) throws GeneralSecurityException {
      this(var1, null);
   }

   public hf(me var1, Map<String, PublicKey> var2) throws GeneralSecurityException {
      this.k = Objects.requireNonNull(var1, "config");
      this.l = var2 != null ? Map.copyOf(var2) : nA.l(var1.f());
      if (this.l.isEmpty()) {
         throw new GeneralSecurityException("No usable server verifier keys");
      }
   }

   public a a(wi var1, eX var2) throws GeneralSecurityException {
      Objects.requireNonNull(var1, "response");
      return this.d(var1.a, var1.e, var1.f, var1.h, var1.g, var1.i, var2);
   }

   public a b(lP var1, eX var2) throws GeneralSecurityException {
      Objects.requireNonNull(var1, "response");
      return this.d(var1.a, var1.b, var1.c, var1.f, var1.d, var1.g, var2);
   }

   public aj c(kX var1, String var2, long var3, eX var5) throws GeneralSecurityException {
      int var25 = -1251223400;
      var25 = eI.af(var25, 2035210475);
      String var6;

      var25 = switch (var25) {
         default -> {
            Objects.requireNonNull(var1, "response");
            e(var5);
            var6 = var5.d();
            if (f(var6)) {
               var25 = -1644241339;
               yield eI.V(var25, 1246641503);
            } else {
               yield (-1288187509 * (-1177506241) - (1107005321) ^ 1043292571)
                     + -375144630
                  ^ 213407158;
            }
         }
         case 329095102 -> throw null;
      };

      while (true) {
         switch (var25) {
            case 544050231:
               if (var3 >= (Long.parseUnsignedLong("6g01fm7dm2tcs", 32) ^ 7494042220880819612L)) {
                  var25 = 1382924089;
                  var25 = eI.W(var25, -843191040);
               } else {
                  var25 = ((-122409201) + (-1307470546)) * -1455023551 - 1063614788;
               }
               break;
            case 544050232:
               if (var1.e != var3 + (Long.parseUnsignedLong("dcbi44pv5rshq", 32) ^ -3013396168544751045L)) {
                  var25 = -122409201;
                  var25 = eI.aa(var25, -1654576561);
               } else {
                  var25 = 488391339;
                  var25 = eI.Z(var25, 1196546775);
               }
               break;
            case 544050233:
               throw new GeneralSecurityException("Heartbeat sequence does not advance by one");
            case 544050234:
               sZ.O();
               uJ.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("51jmd9ebai0kf", 32) ^ 1217886473784197775L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8vf7u05nml41j", 32) ^ 3484939493795598387L),
                  Float.intBitsToFloat(1065353216),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1888arcaq90b7", 32) ^ 1450452491067228519L)
               );
            case 544050238:
               if (!var6.equals(var1.c)) {
                  var25 = (-657676159 - (-1692992572) ^ -1945753597) + (1857685373);
               } else {
                  var25 = Math.max(1852574462 / 10, -1158473920)
                        * (-979064035)
                        * 1865969851
                     + (372337410);
               }
               break;
            case 544050235:
               throw new GeneralSecurityException("Heartbeat payload revision changed");
            case 544050236:
               JsonObject var7 = nA.k(var2, this.l);
               JsonObject var8 = nA.k(var1.a, this.l);
               String var9 = var5.a();
               String var10 = nA.n(var5.c());
               long var11 = var5.e();
               String var13 = g(var7, "iss");
               h(var7, "aud", "glazed-addon");
               h(var7, "pk", var9);
               h(var7, "loader", this.k.e());
               h(var7, "loaderSha256", var5.b());
               h(var7, "runtime", var10);
               h(var8, "iss", var13);
               h(var8, "aud", "glazed-lease");
               h(var8, "pk", var9);
               h(var8, "loader", this.k.e());
               h(var8, "loaderSha256", var5.b());
               h(var8, "sub", g(var7, "sub"));
               h(var8, "grant", g(var7, "jti"));
               h(var8, "runtime", var10);
               h(var8, "rev", var6);
               i(var8, var5.f());
               String var14 = n(var8);
               long var15 = k(var8, "iat");
               long var17 = k(var8, "nbf");
               long var19 = k(var8, "exp");
               long var21 = k(var7, "graceExp");
               if (var15 <= var11 + (Long.parseUnsignedLong("fu6a705kdtp1m", 32) ^ -64942648240184280L)) {
                  var25 = -675297948 - (-1514262565);
               } else {
                  var25 = 1050481478 * 1021684679 ^ 261499118;
               }

               while (true) {
                  switch (var25) {
                     case 838964612:
                        throw new GeneralSecurityException("Heartbeat lease has inconsistent time claims");
                     case 838964613:
                        m(var15, var19);
                        if (var15 < var11 - (Long.parseUnsignedLong("dnahm3cl6h4da", 32) ^ -2618220743059009070L)) {
                           var25 = Math.max(1099051715 / 2, -2083636368)
                                 + 1805603814
                                 - -902656002
                              ^ -265533245;
                        } else {
                           var25 = 2099462179 * 1782156837 ^ 1534540420;
                        }
                        break;
                     case 838964614:
                        if (var15 <= var19) {
                           var25 = -1159932296;
                           var25 = eI.ac(var25, 111962180);
                        } else {
                           var25 = 1050481478;
                           var25 = eI.ab(var25, -912939776);
                        }
                        break;
                     case 838964615:
                        if (var19 > var21) {
                           var25 = 1050481478 * 1021684679 ^ 261499118;
                        } else {
                           var25 = -862504206;
                           var25 = eI.ae(var25, 249496674);
                        }
                        break;
                     case 838964616:
                        bX.D(100, 0, 1);
                        return null;
                     case 838964617:
                     default:
                        if (var17 <= var11 + (Long.parseUnsignedLong("386sboe7ihs59", 32) ^ 3754748386380148919L)) {
                           var25 = Math.max((-342070464) / (2), -967697884)
                                 * (1214477129)
                              ^ -1189288810
                              ^ -36086864;
                        } else {
                           var25 = (1050481478) * 1021684679 ^ 261499118;
                        }
                        break;
                     case 838964618:
                        throw new GeneralSecurityException("Heartbeat lease is stale");
                     case 838964619:
                        p(var1.b, var19);
                        long var23 = q(var1.d, var15);
                        return new aj(var8, var19 * (Long.parseUnsignedLong("28b0qu9cduha3", 32) ^ 2606487912516109995L), var15, var23, var14, var1.e, var1.a);
                     case 838964620:
                        if (var19 > var11) {
                           var25 = Math.max(2071204906, 1555619402) - (1232240291);
                        } else {
                           var25 = 1050481478;
                           var25 = eI.ad(var25, 941029449);
                        }
                  }
               }
            case 544050237:
            default:
               throw new GeneralSecurityException("Heartbeat verification needs the bound payload revision");
            case 544050239:
               if (var3 != (Long.parseUnsignedLong("532cd3eqq8jg7", 32) ^ 3347989697822175736L)) {
                  var25 = -43610542;
                  var25 = eI.Y(var25, 2086334874);
               } else {
                  var25 = -122409201;
                  var25 = eI.X(var25, 1646125022);
               }
         }
      }
   }

   private a d(String var1, String var2, String var3, String var4, String var5, String var6, eX var7) throws GeneralSecurityException {
      int var35 = -425049179 + (602292475);

      label130:
      while (true) {
         JsonObject var8;
         JsonObject var9;
         JsonObject var10;
         long var13;
         String var16;
         long var19;
         long var21;
         long var23;
         long var25;
         long var27;
         long var29;
         long var31;
         switch (var35) {
            case 177243295:
               throw new GeneralSecurityException("Grant payload revision is missing or unexpected");
            case 177243296:
            default:
               e(var7);
               if (!f(var4)) {
                  var35 = 1188868206;
                  var35 = eI.an(var35, -387366153);
               } else {
                  var35 = 1489884130;
                  var35 = eI.am(var35, -1450276929);
               }
               continue;
            case 177243297:
               var8 = nA.k(var1, this.l);
               var9 = nA.k(var2, this.l);
               var10 = nA.k(var3, this.l);
               String var11 = var7.a();
               String var12 = nA.n(var7.c());
               var13 = var7.e();
               String var15 = g(var8, "iss");
               h(var8, "aud", "glazed-addon");
               h(var8, "pk", var11);
               h(var8, "build", this.k.e());
               h(var8, "loader", this.k.e());
               h(var8, "loaderSha256", var7.b());
               h(var9, "iss", var15);
               h(var9, "aud", "glazed-payload");
               h(var9, "path", "/v1/payload/current");
               h(var9, "pk", var11);
               h(var9, "loader", this.k.e());
               h(var9, "loaderSha256", var7.b());
               h(var9, "rev", var4);
               h(var10, "iss", var15);
               h(var10, "aud", "glazed-lease");
               h(var10, "pk", var11);
               h(var10, "loader", this.k.e());
               h(var10, "loaderSha256", var7.b());
               h(var10, "rev", var4);
               var16 = n(var10);
               String var17 = g(var8, "sub");
               String var18 = g(var8, "jti");
               g(var9, "sub");
               h(var9, "installation", var17);
               h(var10, "sub", var17);
               h(var9, "grant", var18);
               h(var10, "grant", var18);
               h(var8, "runtime", var12);
               h(var9, "runtime", var12);
               h(var10, "runtime", var12);
               i(var10, var7.f());
               var19 = k(var8, "exp");
               var21 = k(var9, "exp");
               var23 = k(var8, "graceExp");
               var25 = k(var10, "exp");
               var27 = k(var8, "iat");
               var29 = k(var9, "iat");
               var31 = k(var10, "iat");
               if (var19 == var21) {
                  var35 = -1952720906;
                  var35 = eI.aq(var35, 682943879);
               } else {
                  var35 = 599684090;
                  var35 = eI.ap(var35, -1362451539);
               }
               break;
            case 177243298:
               if (var7.d() != null) {
                  var35 = 390210373;
                  var35 = eI.ao(var35, 96967676);
               } else {
                  var35 = Math.max(859291155 * -193808969, -2145115413)
                     - -1138636300;
               }
               continue;
            case 177243299:
               if (!var7.d().equals(var4)) {
                  var35 = -1528156001 + (1705399296);
               } else {
                  var35 = Math.max((859291155) * (-193808969), -2145115413) - -1138636300;
               }
               continue;
            case 177243300:
               break label130;
         }

         while (true) {
            switch (var35) {
               case -859623142:
                  break label130;
               case -859623141:
                  if (var25 <= var23) {
                     var35 = (-821954933) * 282071793
                        ^ -701195837
                        ^ -739803816
                        ^ -776927005
                        ^ 499057541;
                  } else {
                     var35 = Math.max(599684090 - -52911950, 1920502397)
                        - -1514841773;
                  }
                  break;
               case -859623140:
               default:
                  if (var27 <= var13 + (Long.parseUnsignedLong("25jtp0sucb2b6", 32) ^ 2508426958204143992L)) {
                     var35 = Math.max(-164578040 + (278142565), 783520549)
                        + -139334024
                        + (-1503809656);
                  } else {
                     var35 = Math.max(599684090 - -52911950, 1920502397)
                        - -1514841773;
                  }
                  break;
               case -859623139:
                  if (var13 >= var23) {
                     var35 = (547115733) / 10 * (-129439887) ^ -932368274;
                  } else {
                     var35 = Math.max(1681401692, -1689884287) - -1753942470;
                  }
                  break;
               case -859623138:
                  if (var31 <= var13 + 30L) {
                     var35 = -374389941
                           * (-1231094599)
                           * (1409038659)
                           / (3)
                        - (1243926867);
                  } else {
                     var35 = Math.max(599684090 - (-52911950), 1920502397)
                        - -1514841773;
                  }
                  break;
               case -859623137:
                  if (var31 <= var25) {
                     var35 = (-1097329323) + 1749750700 - 1512044509;
                  } else {
                     var35 = 599684090;
                     var35 = eI.ax(var35, 173498392);
                  }
                  break;
               case -859623136:
                  if (k(var10, "nbf") <= var13 + (Long.parseUnsignedLong("ej7aen2s95v9", 32) ^ 526053048045574135L)) {
                     var35 = -666290125 - 457108701
                        ^ 906756815
                        ^ 1256754544
                        ^ 221115848;
                  } else {
                     var35 = 599684090;
                     var35 = eI.av(var35, -211351460);
                  }
                  break;
               case -859623135:
                  if (var27 <= var19) {
                     var35 = (-433842283) - (-189409656) - (615190497);
                  } else {
                     var35 = Math.max(599684090 - (-52911950), 1920502397) - (-1514841773);
                  }
                  break;
               case -859623134:
                  m(var31, var25);
                  p(var5, var25);
                  o(var9);
                  long var33 = q(var6, var31);
                  return new a(var8, var9, var10, var4, var19, var23, var25 * 1000L, var33, var16, var3);
               case -859623133:
                  if (var13 >= var21) {
                     var35 = (-1041372454 + (2091139112)) / (5)
                        + (-1017494888)
                        + (-52081566);
                  } else {
                     var35 = Math.max(-1535318128, 524147825) + -1383770964;
                  }
                  break;
               case -859623132:
                  if (var23 >= var19) {
                     var35 = -1196068496 + 463431420 - (126986065);
                  } else {
                     var35 = Math.max(599684090 - -52911950, 1920502397)
                        - -1514841773;
                  }
                  break;
               case -859623131:
                  if (k(var8, "nbf") <= var13 + (Long.parseUnsignedLong("eabsrsg4p9abn", 32) ^ -1932154311403067031L)) {
                     var35 = Math.max(Math.max(-1211326720, -233995039), -652245841)
                        - 625628090;
                  } else {
                     var35 = 599684090;
                     var35 = eI.ar(var35, 1050337258);
                  }
                  break;
               case -859623130:
                  if (var25 <= var13) {
                     var35 = 599684090;
                     var35 = eI.ay(var35, 1164376416);
                  } else {
                     var35 = (142882407 * (-1574395163) - -124605556)
                           * (-1822706731)
                           / 13
                        + -744454608;
                  }
                  break;
               case -859623129:
                  if (var29 <= var13 + (Long.parseUnsignedLong("b5ajh72cvec3n", 32) ^ -5572517101002346391L)) {
                     var35 = -781287712;
                     var35 = eI.at(var35, -726748298);
                  } else {
                     var35 = 599684090;
                     var35 = eI.as(var35, 1663100156);
                  }
                  break;
               case -859623128:
                  if (k(var9, "nbf") <= var13 + (Long.parseUnsignedLong("57eq338jjjjl7", 32) ^ 6033489905399221945L)) {
                     var35 = -719018715 * (-1572005831) - (771886111);
                  } else {
                     var35 = 599684090;
                     var35 = eI.au(var35, 2043410997);
                  }
                  break;
               case -859623127:
                  if (var13 < var19) {
                     var35 = -581034614;
                     var35 = eI.aA(var35, 404115519);
                  } else {
                     var35 = -1041372454;
                     var35 = eI.az(var35, 2056653245);
                  }
                  break;
               case -859623126:
                  throw new GeneralSecurityException("Signed session has inconsistent time claims");
               case -859623125:
                  throw new GeneralSecurityException("Signed session is past its grace period");
               case -859623124:
                  if (var29 <= var21) {
                     var35 = -366456523;
                     var35 = eI.aw(var35, 245140864);
                  } else {
                     var35 = Math.max((599684090) - (-52911950), 1920502397)
                        - -1514841773;
                  }
                  break;
               case -859623123:
                  throw new GeneralSecurityException("Signed session is expired");
            }
         }
      }

      fg.k(0, -2, -6, 2);
      return null;
   }

   private static void e(eX var0) throws GeneralSecurityException {
      int var1 = (-1327831419 + (-1638377401) + 1025925273) / 6
         + 1534431682;

      while (true) {
         switch (var1) {
            case 1211051089:
               if (f(var0.c())) {
                  var1 = (
                           632333937 * (2004861937)
                              + (-2056822576)
                        )
                        / 6
                     + 1455597132;
               } else {
                  var1 = 2116493248 * (1809727323)
                     + (88474177)
                     + 28352721;
               }
               break;
            case 1211051090:
               return;
            case 1211051091:
            default:
               if (var0 != null) {
                  var1 = 186939554 * (730938571) + 1547406304;
               } else {
                  var1 = (632333937 * (2004861937) + -2056822576)
                        / (6)
                     + (1455597132);
               }
               break;
            case 1211051092:
               if (!f(var0.b())) {
                  var1 = -220911698;
                  var1 = eI.g(var1, 1199490672);
               } else {
                  var1 = (632333937 * 2004861937 + -2056822576)
                        / 6
                     + 1455597132;
               }
               break;
            case 1211051093:
               throw new GeneralSecurityException("Incomplete verification context");
            case 1211051094:
               if (!f(var0.a())) {
                  var1 = -1644372466;
                  var1 = eI.f(var1, -147316446);
               } else {
                  var1 = (632333937 * 2004861937 + -2056822576)
                        / 6
                     + 1455597132;
               }
               break;
            case 1211051095:
               lo.j(-7, 2, 0);
               qk.e(-1);
               return;
         }
      }
   }

   private static boolean f(String var0) {
      int var1 = (1032082980) - -1423929739 + 570757530 - 1364426584;

      while (true) {
         int var10000;
         switch (var1) {
            case 1662343663:
               if (var0.isEmpty()) {
                  var1 = (
                        Math.max(-1367469778, 1997460952) / 11
                           ^ 265266022
                     )
                     + (1056439216)
                     - (-520089417);
               } else {
                  var1 = (-860667986 ^ 2022804159 ^ 1723430313) + (-1871079112);
               }
               continue;
            case 1662343664:
               var10000 = 0;
               var1 = 1136125545;
               var1 = eI.al(var1, -1093162076);
               break;
            case 1662343665:
            default:
               if (var0 != null) {
                  var1 = Math.max(-553654455, 1903970098)
                     + (2079389518)
                     - (-1973951343);
               } else {
                  var1 = (
                        Math.max(-1367469778, 1997460952) / 11
                           ^ 265266022
                     )
                     + 1056439216
                     - (-520089417);
               }
               continue;
            case 1662343666:
               var10000 = 1;
               var1 = 1136125545
                  - (-1054676979)
                  + (1764372990)
                  - (-1103335005)
                  - (-516778086);
               break;
            case 1662343667:
               throw null;
         }

         switch (var1) {
            case 1280321308:
               throw null;
            case 1280321309:
            default:
               return (boolean)var10000;
         }
      }
   }

   private static String g(JsonObject var0, String var1) throws GeneralSecurityException {
      int var4 = 134267854;
      var4 = eI.G(var4, 681741010);
      JsonElement var2;
      switch (var4) {
         case -1479304488:
            aA.h(
               6,
               8,
               1,
               8343,
               (boolean)(1),
               0.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("d6m3p6vnb9acn", 32) ^ 7829641233318586775L),
               Double.longBitsToDouble(Long.parseUnsignedLong("50a65ug47ghhv", 32) ^ 1184945828879943231L),
               (boolean)((int)-2133636549L ^ true)
            );
            as.a();
            return "null";
         case -1479304487:
         default:
            var2 = var0.get(var1);
            if (var2 != null) {
               var4 = -337905745;
               var4 = eI.A(var4, 171493191);
            } else {
               var4 = Math.max(Math.max(-2048798285, 1249838180), -771189551)
                  - -111048548
                  + -1553442735;
            }
      }

      while (true) {
         switch (var4) {
            case -192556009:
               String var3 = var2.getAsString();
               if (var3.isEmpty()) {
                  var4 = 182768440;
                  var4 = eI.F(var4, 1155162010);
               } else {
                  var4 = -1099355474;
                  var4 = eI.E(var4, -1168585177);
               }

               while (true) {
                  switch (var4) {
                     case 1316740113:
                        return var3;
                     case 1316740114:
                     default:
                        throw new GeneralSecurityException("Signed claim empty: " + var1);
                     case 1316740115:
                        BetterChatBridge.keepHistory();
                        bX.a();
                        var4 = 1264720988;
                        var4 = eI.z(var4, -1042501235);
                  }
               }
            case -192556008:
               throw null;
            case -192556007:
               throw new GeneralSecurityException("Signed claim missing or not text: " + var1);
            case -192556006:
               if (!var2.getAsJsonPrimitive().isString()) {
                  var4 = Math.max(Math.max(-2048798285, 1249838180), -771189551)
                     - -111048548
                     + -1553442735;
               } else {
                  var4 = 1600165250;
                  var4 = eI.D(var4, -204552752);
               }
               break;
            case -192556005:
            default:
               if (var2.isJsonPrimitive()) {
                  var4 = -1356359062;
                  var4 = eI.C(var4, 808482440);
               } else {
                  var4 = -2048798285;
                  var4 = eI.B(var4, -1862354420);
               }
         }
      }
   }

   private static void h(JsonObject var0, String var1, String var2) throws GeneralSecurityException {
      int var4 = -1238796041;
      var4 = eI.J(var4, -752606088);
      switch (var4) {
         case 683833127:
            bi.p(
               255,
               10,
               (boolean)((int)-606195168L ^ true),
               (boolean)(0),
               (boolean)((int)908562207L ^ true),
               (boolean)(1),
               (boolean)((int)751202342L ^ true),
               1
            );
            iC.z(2, 16, 2, 14);
         case 683833126:
         default:
            String var3 = g(var0, var1);
            if (var2 != null) {
               var4 = Math.max(
                     (Math.max(-1587822704, 1520284279) ^ -1841441723) + (2088344680),
                     -1644516260
                  )
                  + (-1768116854);
            } else {
               var4 = ((-325224696) - (-1990925789)) / (12) - 747592770;
            }

            while (true) {
               switch (var4) {
                  case -608784348:
                  default:
                     if (!MessageDigest.isEqual(var3.getBytes(StandardCharsets.UTF_8), var2.getBytes(StandardCharsets.UTF_8))) {
                        var4 = -325224696;
                        var4 = eI.I(var4, -1490122677);
                     } else {
                        var4 = -1544963386;
                        var4 = eI.H(var4, -931550827);
                     }
                     break;
                  case -608784347:
                     return;
                  case -608784346:
                     throw new GeneralSecurityException("Signed claim mismatch: " + var1);
                  case -608784345:
                     gC.a();
                     return;
               }
            }
      }
   }

   private static void i(JsonObject var0, String var1) throws GeneralSecurityException {
      int var5 = -618488315;
      var5 = eI.U(var5, 224319667);
      boolean var2;
      switch (var5) {
         case -1715962027:
            aG.a();
            ct.f(100, -1, 64);
            return;
         case -1715962026:
         default:
            var2 = cU.a();
            if (var0.has("bn")) {
               var5 = Math.max(
                     (-941481059 - (-532447822) ^ 804903339) + -1766459289,
                     280935338
                  )
                  - (1454052818);
            } else {
               var5 = 389665833;
               var5 = eI.K(var5, -182326780);
            }
      }

      label86:
      while (true) {
         int var10000;
         switch (var5) {
            case 141713107:
               var10000 = 1;
               var5 = -1306776094;
               var5 = eI.N(var5, 1444874390);
               break;
            case 141713108:
               var10000 = 0;
               var5 = -1306776094;
               var5 = eI.O(var5, -997819391);
               break;
            case 141713109:
            default:
               if (!var0.get("bn").isJsonNull()) {
                  var5 = 2085932287;
                  var5 = eI.M(var5, -1982547892);
               } else {
                  var5 = 389665833;
                  var5 = eI.L(var5, 988889211);
               }
               continue;
            case 141713110:
               break label86;
         }

         int var3;

         var5 = switch (var5) {
            case -410686707 -> throw null;
            default -> {
               var3 = var10000;
               if (!var2) {
                  yield (
                        (2144236102 - 1803102506) / (12)
                           ^ 1422101266
                     )
                     + 1816406969;
               } else {
                  var5 = -1136239125;
                  yield eI.P(var5, -495035198);
               }
            }
         };

         label84:
         while (true) {
            switch (var5) {
               case -1045006147:
                  if (!h.matcher(var1).matches()) {
                     var5 = Math.max(Math.max(-1558692410, -1960884089), 2057708201)
                           / (5)
                        - (1456547785);
                  } else {
                     var5 = -523749350;
                     var5 = eI.S(var5, 818516209);
                  }
                  continue;
               case -1045006146:
               default:
                  if (var3 != 0) {
                     var5 = (-337690995 + (11928514) ^ 558051556)
                        + (-1934982329)
                        + (1731560145);
                  } else {
                     var5 = Math.max(
                           -2101835518 - (406637353) + 780356782, 1876285587
                        )
                        - -1373675565;
                  }
                  continue;
               case -1045006145:
                  throw new GeneralSecurityException("Missing or malformed local bootNonce for lease bn verification");
               case -1045006144:
                  return;
               case -1045006143:
                  String var4 = g(var0, "bn");
                  if (h.matcher(var4).matches()) {
                     var5 = 1619025970 * -1292309051 + 358681225;
                  } else {
                     var5 = Math.max(
                           1085073920 + 53127188 - (1522949257) - (1962486290),
                           770988146
                        )
                        + -1315876983;
                  }

                  while (true) {
                     switch (var5) {
                        case 631855873:
                           return;
                        case 631855874:
                           throw new GeneralSecurityException("Signed lease bootNonce (bn) mismatch");
                        case 631855875:
                     }

                     if (MessageDigest.isEqual(var4.getBytes(StandardCharsets.UTF_8), var1.getBytes(StandardCharsets.UTF_8))) {
                        var5 = -2101835518;
                        var5 = eI.T(var5, -1086117040);
                        continue label84;
                     }

                     var5 = Math.max(
                           1085073920 + 53127188 - 1522949257 - (1962486290),
                           770988146
                        )
                        + (-1315876983);
                  }
               case -1045006142:
                  break label86;
               case -1045006141:
            }

            if (!f(var1)) {
               var5 = -1777001717;
               var5 = eI.R(var5, 1651184789);
            } else {
               var5 = -1558692410;
               var5 = eI.Q(var5, 929444683);
            }
         }
      }

      eT.a();
   }

   private static long j(JsonObject var0, String var1) throws GeneralSecurityException {
      int var5 = (Math.max(1504955991 / 16, -113464731) ^ 446421110)
         - (136032524);
      JsonElement var2;
      switch (var5) {
         case 384119687:
         default:
            var2 = var0.get(var1);
            if (var2 != null) {
               var5 = ((-1213981955) + 1323611934) * (-1366978503) / (5)
                  ^ -1512480793;
            } else {
               var5 = 1246981971 - -262690961;
            }
            break;
         case 384119688:
            ei.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("56d50er2qahu9", 32) ^ 1399951491164620745L),
               (boolean)((int)-578951364L ^ true),
               (boolean)(1),
               (boolean)(0)
            );
            return dz.l(2, 4);
      }

      while (true) {
         switch (var5) {
            case 1509672932:
               throw new GeneralSecurityException("Signed claim missing: " + var1);
            case 1509672933:
               JsonPrimitive var3 = var2.getAsJsonPrimitive();
               if (!var3.isNumber()) {
                  var5 = -228450521 / (8) ^ 2038594113;
               } else {
                  var5 = (-1202970923) - (-1348963753) + 2132446503;
               }

               switch (var5) {
                  case -2016527964:
                  default:
                     throw new GeneralSecurityException("Signed claim not numeric: " + var1);
                  case -2016527963:
                     long var10000;
                     try {
                        BigDecimal var4 = var3.getAsBigDecimal();
                        var10000 = var4.longValueExac} catch (ArithmeticException | NumberFormatException var6) {
                        var5 = -1759139887;
                        var5 = eI.aj(var5, 873518933);
                        switch (var5) {
                           case 1261440544:
                           default:
                              throw new GeneralSecurityException("Signed claim not an integer: " + var1, var6);
                           case 1261440545:
                              throw null;
                        }
                     }

                     var5 = (
                              ((1069850688) + -1145803773 ^ 2012525699)
                                 - -1355749010
                           )
                           * 2014763783
                        + 1974219709;
                     switch (var5) {
                        case 698156283:
                        default:
                           return var10000;
                        case 698156284:
                           kM.m(-8);
                           return Long.parseUnsignedLong("1mev470uh1oo3", 32) ^ -1962412992843801348L;
                     }
                  case -2016527962:
                     rX.d(
                        Double.longBitsToDouble(Long.parseUnsignedLong("2rbcq6rgga7f8", 32) ^ -7899988610843861528L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("52ca9dpdtm6j4", 32) ^ 5850538129267300964L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("946hkashuupbc", 32) ^ -5914857611728034452L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("er76jghcust5o", 32) ^ 5943858173620155576L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9upmae62bt1fb", 32) ^ -6960653585147329045L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4nghskd4m9ibe", 32) ^ 8372821329243851118L),
                        2,
                        -8,
                        -1,
                        16
                     );
                     cR.o(100, -1, (boolean)(0));
                     return Long.parseUnsignedLong("2tenuig2m0l4n", 32) ^ -3367283583111681176L;
               }
            case 1509672934:
            default:
               if (!var2.isJsonPrimitive()) {
                  var5 = -340995372;
                  var5 = eI.ai(var5, 2081282015);
               } else {
                  var5 = -1470563555;
                  var5 = eI.ah(var5, 1473138765);
               }
               break;
            case 1509672935:
               sk.j(
                  -1,
                  4,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8nc342ucg5at4", 32) ^ 5448902651678993316L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c0uhac0a5f3qs", 32) ^ -33167455105347748L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e17o5fkjlfgiu", 32) ^ -2346650845747625378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5cr8k5ki3e9v3", 32) ^ 1605273976294549475L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b8bs9a27lhb8o", 32) ^ 851049833691655448L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5bsudf106suj2", 32) ^ -7650545425611589022L)
               );
               oX.d(
                  (boolean)((int)1893703039L ^ true),
                  (boolean)((int)1323129396L ^ true),
                  (boolean)((int)1326521994L ^ true),
                  (boolean)(1)
               );
               return Long.parseUnsignedLong("23gf4itrmu81i", 32) ^ 2432476612951744560L;
         }
      }
   }

   private static long k(JsonObject var0, String var1) throws GeneralSecurityException {
      long var2 = j(var0, var1);
      l(var2, var1);
      return var2;
   }

   private static void l(long var0, String var2) throws GeneralSecurityException {
      int var3 = -1282242316;
      var3 = eI.u(var3, -526329429);

      while (true) {
         switch (var3) {
            case -1246244825:
               if (var0 > (Long.parseUnsignedLong("d9l2n9rl0a7sp", 32) ^ -3110765449575184231L)) {
                  var3 = (-1320802416 * 2071567661 + (-1225805964)) * 196589695
                     + 1999739438
                     - -1473472449;
               } else {
                  var3 = 61835278
                        + (-985995529)
                        + (1196705636)
                        - -1225731325
                     ^ -319147185;
               }
               break;
            case -1246244824:
            default:
               if (var0 >= (Long.parseUnsignedLong("au6kgkah6kr72", 32) ^ -5829187739634421918L)) {
                  var3 = 1216151746;
                  var3 = eI.t(var3, 1778263652);
               } else {
                  var3 = ((-1320802416) * (2071567661) + -1225805964) * (196589695)
                     + (1999739438)
                     - (-1473472449);
               }
               break;
            case -1246244823:
               return;
            case -1246244822:
               uC.c();
               var3 = Math.max(Math.max(1195307672, -691520920), 772010049)
                     * (896349253)
                  + (-974193014);
               break;
            case -1246244821:
               throw new GeneralSecurityException("Time value outside the plausible range: " + var2);
         }
      }
   }

   private static void m(long var0, long var2) throws GeneralSecurityException {
      int var4 = (-1947703167) / 3 - 522864876;

      while (true) {
         switch (var4) {
            case -1172099268:
               throw new GeneralSecurityException("Lease lifetime exceeds the cap");
            case -1172099267:
               return;
            case -1172099266:
               return;
            case -1172099265:
         }

         if (var2 - var0 > (Long.parseUnsignedLong("aupuhi6v8hmup", 32) ^ -5807442770573861731L)) {
            var4 = (-1595397117) / (6) + (-906199749);
         } else {
            var4 = ((-1235955913) - -11165376) / (12) / (9)
               + 1097424336
               - (-2036784347);
         }
      }
   }

   private static String n(JsonObject var0) throws GeneralSecurityException {
      int var2 = ((20483142) / 13 - -1589430567 + -915866448)
            * (-255084715)
         ^ -1920105604;
      String var1;
      switch (var2) {
         case 1641668360:
            as.F(
               (boolean)((int)640433273L ^ true),
               Long.parseUnsignedLong("4oatme3oke69", 32) ^ 171521286471301320L,
               Long.parseUnsignedLong("aotv1uvp78nkm", 32) ^ -6019093921916494180L,
               2
            );
            return "key";
         case 1641668361:
         default:
            var1 = g(var0, "sk");
            if (!g.matcher(var1).matches()) {
               var2 = -2098577001;
               var2 = eI.ag(var2, 637468957);
            } else {
               var2 = -1436727906 / 3 + -1710808571;
            }
      }

      while (true) {
         switch (var2) {
            case 2105249421:
            default:
               throw new GeneralSecurityException("Signed lease has an invalid sub-key claim");
            case 2105249422:
               cg.p(2);
               var2 = (1987505211) * (1822729313) + (26329011);
               break;
            case 2105249423:
               return var1;
         }
      }
   }

   private static void o(JsonObject var0) throws GeneralSecurityException {
      int var6 = -414958075;
      var6 = eI.s(var6, -193331573);
      JsonElement var1;

      var6 = switch (var6) {
         default -> {
            var1 = var0.get("watermarks");
            if (var1 != null) {
               yield -1432448126 / (2) * -204373543 + (2013216370);
            } else {
               yield Math.max(505635496 * (154522611), 2021169769) + 762800548;
            }
         }
         case -1728183567 -> throw null;
      };

      while (true) {
         switch (var6) {
            case -1510996982:
               JsonArray var2 = var1.getAsJsonArray();
               if (var2.size() != (5)) {
                  var6 = 1186612903
                     - (-932918538)
                     - 964405802
                     - -6116182
                     - -246389643;
               } else {
                  var6 = Math.max(Math.max(-46890204, -1335168016), -921862425)
                     - -1454521666;
               }

               switch (var6) {
                  case 1407631462:
                     HashSet var3 = new HashSeIterator var4 = var2.iterator();
                     var6 = 1325095934;
                     var6 = eI.j(var6, 2040716461);

                     label72:
                     while (true) {
                        JsonElement var5;
                        switch (var6) {
                           case 1164321548:
                              return;
                           case 1164321549:
                           default:
                              if (var4.hasNext()) {
                                 var6 = 1639078128 - 474756577;
                              } else {
                                 var6 = 2124545366;
                                 var6 = eI.k(var6, -1962726093);
                              }
                              continue;
                           case 1164321550:
                              iC.n(
                                 100, 0, 12, 8
                              );
                              ja.d(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("d3fg89pbi87jc", 32) ^ -3333217541645132180L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("70qmnqlp0s5ul", 32) ^ -3491741249330866219L)
                              );
                              return;
                           case 1164321551:
                              var5 = (JsonElement)var4.nexif (var5.isJsonPrimitive()) {
                                 var6 = 574974923;
                                 var6 = eI.m(var6, 1731498228);
                              } else {
                                 var6 = -442613467;
                                 var6 = eI.l(var6, 1102863905);
                              }
                        }

                        while (true) {
                           switch (var6) {
                              case 1576190128:
                                 throw null;
                              case 1576190129:
                                 var6 = 1325095934;
                                 var6 = eI.r(var6, 1594688104);
                                 continue label72;
                              case 1576190130:
                                 if (!var3.add(var5.getAsString())) {
                                    var6 = (-442613467) * (38946217)
                                       - (-1783008593)
                                       + -2096850935
                                       + 197501164;
                                 } else {
                                    var6 = -1368555307;
                                    var6 = eI.q(var6, 597221485);
                                 }
                                 break;
                              case 1576190131:
                                 throw new GeneralSecurityException("Manifest watermarks are malformed or repeated");
                              case 1576190132:
                                 if (i.matcher(var5.getAsString()).matches()) {
                                    var6 = 418783210;
                                    var6 = eI.p(var6, 535992806);
                                 } else {
                                    var6 = -442613467;
                                    var6 = eI.o(var6, -1862265449);
                                 }
                                 break;
                              case 1576190133:
                              default:
                                 if (var5.getAsJsonPrimitive().isString()) {
                                    var6 = 907444663;
                                    var6 = eI.n(var6, -1256534074);
                                 } else {
                                    var6 = (-442613467) * 38946217
                                       - (-1783008593)
                                       + (-2096850935)
                                       + 197501164;
                                 }
                           }
                        }
                     }
                  case 1407631463:
                     return;
                  case 1407631464:
                  default:
                     throw new GeneralSecurityException("Manifest watermark count is wrong");
               }
            case -1510996981:
            default:
               if (!var1.isJsonArray()) {
                  var6 = Math.max((505635496) * 154522611, 2021169769) + (762800548);
               } else {
                  var6 = -151506060;
                  var6 = eI.i(var6, -1608866024);
               }
               break;
            case -1510996980:
               nu.a();
               var6 = 1680724834;
               var6 = eI.h(var6, 1048316174);
               break;
            case -1510996979:
               throw new GeneralSecurityException("Manifest watermarks missing");
         }
      }
   }

   private static void p(String var0, long var1) throws GeneralSecurityException {
      int var5 = -424422860;
      var5 = eI.ak(var5, -1925892918);
      switch (var5) {
         case -525462850:
            throw null;
         case -525462849:
         default:
            long var3 = r(var0, "leaseExpiresAt").getEpochSecond();
            l(var3, "leaseExpiresAt");
            if (var3 != var1) {
               var5 = Math.max(
                     117160586 - (273544006) - (1876212900), 1340316415
                  )
                  - (1776743798)
                  + -1653491181;
            } else {
               var5 = (1117347267 * (1086698081) + (-573828289)) * -1039346483
                  - 318854047;
            }

            switch (var5) {
               case -2089918565:
                  return;
               case -2089918564:
               default:
                  throw new GeneralSecurityException("leaseExpiresAt does not match the signed lease");
               case -2089918563:
                  GrimExperimentalContract.predictedIdAirborne();
            }
      }
   }

   private static long q(String var0, long var1) throws GeneralSecurityException {
      int var8 = -1156731186;
      var8 = eI.e(var8, -1805159098);

      while (true) {
         switch (var8) {
            case -90914570:
            default:
               Instant var3 = r(var0, "serverTime");
               l(var3.getEpochSecond(), "serverTime");
               var8 = (-1448668415) + 1442483727 ^ 2118926342;
               switch (var8) {
                  case -2115116778:
                  default:
                     long var4;
                     try {
                        var4 = var3.toEpochMilli();
                     } catch (ArithmeticException var9) {
                        var8 = 2125730942;
                        var8 = eI.d(var8, 1899003553);
                        switch (var8) {
                           case -478930445:
                           default:
                              break;
                           case -478930444:
                              rb.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("79kv8hdcd95vd", 32) ^ 3803264095526098925L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("57pfeg1cvnfj0", 32) ^ 1422273817375129184L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9an1fmj00crt4", 32) ^ -7684214410838642780L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cm398kdvhvqel", 32) ^ 800840991419394517L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("715b6p54ju0p", 32) ^ 4356294989237057561L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1thgvfls5it9r", 32) ^ 2217494490277049659L),
                                 -7
                              );
                              bX.g(
                                 0,
                                 -1,
                                 8,
                                 -16241,
                                 2
                              );
                        }

                        throw new GeneralSecurityException("Invalid time field: serverTime", var9);
                     }

                     var8 = -1015421772;
                     var8 = eI.b(var8, -1332692833);

                     while (true) {
                        switch (var8) {
                           case -364134437:
                              return Long.parseUnsignedLong("1u6ueqk7a4k7a", 32) ^ 2241612654015828202L;
                           case -364134436:
                           default:
                              var8 = ((-325418927) / 3 + 1473002798)
                                    * 1589168317
                                 ^ -1779504237
                                 ^ 956801837;
                              break;
                           case -364134435:
                              long var6 = Math.abs(var4 - var1 * (Long.parseUnsignedLong("318m7uht0gr54", 32) ^ 3504583312880987980L));
                              if (var6 > (Long.parseUnsignedLong("b9brl8d8b689l", 32) ^ -5426990093980994059L)) {
                                 var8 = (
                                          ((-1785273533) + (1933596593)) / 7
                                             + -2091805073
                                       )
                                       / 8
                                    ^ -87340928;
                              } else {
                                 var8 = -1406871363;
                                 var8 = eI.c(var8, 1234573054);
                              }

                              switch (var8) {
                                 case 173659518:
                                    return var4;
                                 case 173659519:
                                    return Long.parseUnsignedLong("1u6ueqk7a4k7a", 32) ^ 2241612654015828202L;
                                 case 173659520:
                                 default:
                                    throw new GeneralSecurityException("serverTime disagrees with the signed lease.iat");
                              }
                        }
                     }
                  case -2115116777:
                     ly.m(
                        1,
                        -1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("dvpvumpoh4c64", 32) ^ -2299089025214828348L)
                     );
                     UiFont.Choice.values();
                     return mj.d(Long.parseUnsignedLong("crn6pl5t7h5i8", 32) ^ 3612773479130556855L);
               }
            case -90914569:
               qk.i(Double.longBitsToDouble(Long.parseUnsignedLong("9k1n4ocmu892k", 32) ^ -7347934215068703660L));
               var8 = 981279319;
               var8 = eI.a(var8, -1423132310);
         }
      }
   }

   private static Instant r(String var0, String var1) throws GeneralSecurityException {
      int var3 = 233345699;
      var3 = eI.y(var3, 785076296);

      while (true) {
         switch (var3) {
            case -907948404:
               Instant var10000;
               try {
                  var10000 = Instant.parse(var0);
               } catch (DateTimeException | ArithmeticException var4) {
                  var3 = 610148003;
                  var3 = eI.x(var3, -547235971);
                  switch (var3) {
                     case -1339929200:
                     default:
                        break;
                     case -1339929199:
                        FluidWork.configure(
                           (boolean)((int)-1365394608L ^ true), (boolean)(0), (boolean)(1)
                        );
                        fV.i(
                           (boolean)((int)1875743600L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dougg4rrmb767", 32) ^ -2559715678661272377L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3o4963g5flpoe", 32) ^ 8942220437005985550L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1lnjfjug79u16", 32) ^ 6547793639625783334L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e7bvdd5k0cft9", 32) ^ 6651796211622100905L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cm5kftjvsdu33", 32) ^ -8408343731211143069L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6vjnqiqh1i3ta", 32) ^ 3446092189763440554L),
                           0,
                           15,
                           7
                        );
                  }

                  throw new GeneralSecurityException("Invalid time field: " + var1, var4);
               }

               var3 = -1703044306 / 10 ^ -1619472152;

               while (true) {
                  switch (var3) {
                     case 1788972218:
                     default:
                        return var10000;
                     case 1788972219:
                        jI.f(
                           (boolean)((int)250420833L ^ true),
                           (boolean)(1),
                           (boolean)((int)-1430427594L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8vkl8h1frobq7", 32) ^ -5750348470523515065L),
                           -1
                        );
                        var3 = 446510087;
                        var3 = eI.v(var3, -78487403);
                  }
               }
            case -907948403:
            default:
               if (var0 == null) {
                  var3 = -1981047547;
                  var3 = eI.w(var3, 513535241);
               } else {
                  var3 = Math.max(-1113126578 * (-129933531), -1919360937)
                        / (6)
                     ^ -1000703609;
               }
               break;
            case -907948401:
               hu.e();
               mK.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("flpvb9csbf8vp", 32) ^ 4978706621388006393L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1qgee5egjh08s", 32) ^ 2500005954951086364L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("62tqhk31orqle", 32) ^ 6811502712338639534L)
               );
            case -907948402:
               throw new GeneralSecurityException("Missing time field: " + var1);
         }
      }
   }

}
