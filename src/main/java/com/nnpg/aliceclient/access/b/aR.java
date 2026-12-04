package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;

public final class aR {
   public static final int a = 32;
   public static final int b = 255;
   public static final String c;
   public static final String d;
   public static final String e;
   public static final String f;
   private final String g;
   private final List<String> h = new ArrayList<>();
   private final Map<String, NbtCompound> i = new LinkedHashMap<>();
   private NbtCompound j = new NbtCompound();
public aR(String var1) {
      if (!j(var1)) {
         throw new IllegalArgumentException("Invalid profile name: " + var1);
      }

      this.g = var1;
   }

   public String a() {
      return this.g;
   }

   public List<String> b() {
      return List.copyOf(this.h);
   }

   public boolean c(String var1) {
      int var2 = 1338636746;
      var2 = mk.C(var2, -312792721);

      int var10000;
      label20:
      while (true) {
         switch (var2) {
            case 1088630497:
               var10000 = 0;
               var2 = (-916722978) - (1492278493) + (651439288);
               break label20;
            case 1088630499:
            default:
               if (this.n(var1) >= 0) {
                  var2 = -2014539610;
                  var2 = mk.A(var2, -292845464);
               } else {
                  var2 = -99058843 - (-1187689340);
               }
               break;
            case 1088630500:
               iO.l(Float.intBitsToFloat(0));
            case 1088630498:
               var10000 = 1;
               var2 = -916722978;
               var2 = mk.B(var2, -805663453);
               break label20;
         }
      }

      switch (var2) {
         case -1757562183:
         default:
            return (boolean)var10000;
         case -1757562182:
            eT.a();
            return (boolean)((int)-876778937L ^ true);
      }
   }

   public boolean d(String var1) {
      int var2 = 460153920;
      var2 = mk.w(var2, -771747894);

      while (true) {
         switch (var2) {
            case -1812952217:
            default:
               if (k(var1)) {
                  var2 = -1488770070;
                  var2 = mk.v(var2, -1068240731);
               } else {
                  var2 = -1170835511 - 642116705;
               }
               break;
            case -1812952216:
               return (boolean)(0);
            case -1812952215:
               this.h.add(var1);
               return (boolean)(1);
            case -1812952214:
               throw null;
            case -1812952213:
               if (this.c(var1)) {
                  var2 = -1170835511 - 642116705;
               } else {
                  var2 = 1048712575 / (2) - (-1957658794);
               }
         }
      }
   }

   public boolean e(String var1) {
      int var3 = -1046631859;
      var3 = mk.u(var3, -395603787);
      switch (var3) {
         case -704132481:
            mC.c(Double.longBitsToDouble(Long.parseUnsignedLong("2vd9nlfsfueci", 32) ^ -8050967547098482286L));
            fl.a();
            return (boolean)(0);
         case -704132480:
         default:
            int var2 = this.n(var1);
            if (var2 < 0) {
               var3 = Math.max(
                     -1801996409 * (-955866147), -1093241621
                  )
                  ^ 1279951604;
            } else {
               var3 = -392994272;
               var3 = mk.t(var3, -1977123857);
            }

            switch (var3) {
               case 1387587197:
                  cw.f(
                     2,
                     5,
                     8,
                     -1,
                     11,
                     Double.longBitsToDouble(Long.parseUnsignedLong("cuo5npm39gvph", 32) ^ 8111185022248582961L),
                     1
                  );
                  GrimCombatCoordinator.sameLook(
                     Float.intBitsToFloat(-1082130432),
                     Float.intBitsToFloat(1065353216),
                     Float.intBitsToFloat(1056964608),
                     Float.intBitsToFloat(1065353216)
                  );
               case 1387587198:
                  this.h.remove(var2);
                  return (boolean)((int)1973676581L ^ true);
               case 1387587199:
               default:
                  return (boolean)(0);
            }
      }
   }

   public Map<String, NbtCompound> f() {
      int var4 = 2100326093;
      var4 = mk.c(var4, 1389467687);
      switch (var4) {
         case -838522803:
         default:
            LinkedHashMap var1 = new LinkedHashMaIterator var2 = this.i.entrySet().iterator();
            var4 = Math.max((1943775440) * (207186979), 1690893419) ^ -1447357215;

            while (true) {
               switch (var4) {
                  case -848041847:
                     as.P(
                        (boolean)((int)1776693462L ^ true),
                        Long.parseUnsignedLong("43gum749v2qav", 32) ^ -4738866773559961952L,
                        Long.parseUnsignedLong("708btg5sd83q2", 32) ^ 8079877201510797123L,
                        255
                     );
                     NoSlowBridge.crouchSlowdownSkipped();
                     return null;
                  case -848041846:
                  default:
                     if (var2.hasNext()) {
                        var4 = -2115458882;
                        var4 = mk.a(var4, 382566569);
                     } else {
                        var4 = Math.max(-1352227926, -1472623913)
                           + -1325011810
                           - -1829197891;
                     }
                     break;
                  case -848041845:
                     return var1;
                  case -848041844:
                     Entry var3 = (Entry)var2.next();
                     var1.put((String)var3.getKey(), ((NbtCompound)var3.getValue()).copy());
                     var4 = 1943775440;
                     var4 = mk.b(var4, -901174586);
               }
            }
         case -838522802:
            qk.C(11414);
            bB.a();
            return null;
      }
   }

   public void g(Iterable<Module> var1) {
      int var4 = (Math.max(406170430, -1767602351) * (1503639471) ^ 43375928)
         + (-1851302079);

      while (true) {
         switch (var4) {
            case 1656101787:
            default:
               Iterator var2 = var1.iterator();
               var4 = 1813295197;
               var4 = mk.e(var4, -1734959222);

               while (true) {
                  switch (var4) {
                     case 1351017779:
                        ar.n(
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1065353216),
                           (boolean)((int)-879372351L ^ true),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1065353216)
                        );
                        cU.a();
                        var4 = 1135035456;
                        var4 = mk.d(var4, 522685582);
                        break;
                     case 1351017780:
                        return;
                     case 1351017781:
                        Module var3 = (Module)var2.next();
                        this.i.put(l(var3.name), var3.toTag());
                        var4 = 1813295197 / 2
                           - (155582670)
                           - -599952854;
                        break;
                     case 1351017782:
                     default:
                        if (var2.hasNext()) {
                           var4 = (-417112945)
                                 + -775078561
                                 + 985806687
                                 - 1470888821
                                 + (1571194739)
                              ^ -1456752514;
                        } else {
                           var4 = 1143424028;
                           var4 = mk.f(var4, 29027751);
                        }
                  }
               }
            case 1656101788:
               vS.x((boolean)((int)-2032997897L ^ true), (boolean)(0));
               mC.h(0);
               var4 = 614990585 - (-3398783) ^ -2115162790;
         }
      }
   }

   public NbtCompound h() {
      int var6 = -670461486;
      var6 = mk.F(var6, 1140385238);
      switch (var6) {
         case -232698931:
            ey.p(2);
         case -232698930:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putString("name", this.g);
            NbtList var2 = new NbtList();
            Iterator var3 = this.h.iterator();
            var6 = 333730882;
            var6 = mk.E(var6, 120604789);

            while (true) {
               switch (var6) {
                  case -185517532:
                     String var8 = (String)var3.next();
                     var2.add(NbtString.of(var8));
                     var6 = (Math.max(333730882, -1851691379) ^ 1496303582)
                           - 842214142
                        ^ -328641863;
                     break;
                  case -185517531:
                     hu.a(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1073741824));
                     iz.l(
                        (boolean)(1),
                        -1,
                        1,
                        (boolean)((int)1905403662L ^ true),
                        (boolean)(0),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d2k2ldsc8slt1", 32) ^ -7975781004431435871L),
                        (boolean)(1)
                     );
                     var6 = -1633006706;
                     var6 = mk.D(var6, 665509297);
                     break;
                  case -185517530:
                     var1.put("servers", var2);
                     NbtCompound var7 = new NbtCompound();
                     Iterator var4 = this.i.entrySet().iterator();
                     var6 = 665229037 + 1614185266 + (1334891798);

                     while (true) {
                        switch (var6) {
                           case -680661195:
                           default:
                              if (var4.hasNext()) {
                                 var6 = -1374335363 + 693674169;
                              } else {
                                 var6 = Math.max(
                                          (-863615533) / (6) * -1210928213,
                                          -2047729022
                                       )
                                       * (-1283856079)
                                    ^ 1335497154;
                              }
                              break;
                           case -680661194:
                              Entry var5 = (Entry)var4.next();
                              var7.put((String)var5.getKey(), ((NbtCompound)var5.getValue()).copy());
                              var6 = 665229037 + (1614185266) + 1334891798;
                              break;
                           case -680661193:
                              throw null;
                           case -680661192:
                              var1.put("modules", var7);
                              var1.put("hud", this.j.copy());
                              return var1;
                        }
                     }
                  case -185517529:
                  default:
                     if (var3.hasNext()) {
                        var6 = 1253466618 - -719665118 + (2136318028);
                     } else {
                        var6 = (715204261 - (1165581460) + -1168644328)
                              / (14)
                           + -69873136;
                     }
               }
            }
      }
   }

   public static Optional<aR> i(NbtCompound var0) {
      int var7 = (-1113638888) / 5 ^ 1952617119 ^ -1785710153;
      switch (var7) {
         case 323738295:
         default:
            String var1 = var0.getString("name", "");
            if (!j(var1)) {
               var7 = -694413306;
               var7 = mk.i(var7, -1224441387);
            } else {
               var7 = Math.max(1861458641, 1365907749) ^ 1622281909;
            }

            switch (var7) {
               case 239178852:
                  aR var2 = new aR(var1);
                  NbtList var3 = var0.getListOrEmpty("servers");
                  int var4 = 0;
                  var7 = -1916263255;
                  var7 = mk.j(var7, -1769162530);

                  while (true) {
                     switch (var7) {
                        case -2082264054:
                           var2.d(var3.getString(var4, ""));
                           var4++;
                           var7 = Math.max(-1916263255, -1071793756) / (4)
                              - (1814315613);
                           break;
                        case -2082264053:
                           throw null;
                        case -2082264052:
                        default:
                           if (var4 < var3.size()) {
                              var7 = ((-918366000) / (11) - 1703232168)
                                    * (1192590225)
                                 ^ 426577636;
                           } else {
                              var7 = Math.max(
                                    Math.max(273073819, -2074950116) * (198844515),
                                    -531740727
                                 )
                                 + (-1766654436);
                           }
                           break;
                        case -2082264051:
                           NbtCompound var8 = var0.getCompoundOrEmpty("modules");
                           Iterator var5 = var8.getKeys().iterator();
                           var7 = 1556951904 * -15261851 + 1066991274;

                           label39:
                           while (true) {
                              switch (var7) {
                                 case -211360887:
                                    break label39;
                                 case -211360886:
                                 default:
                                    if (var5.hasNext()) {
                                       var7 = 377578365 + -588939250;
                                    } else {
                                       var7 = 1659922781;
                                       var7 = mk.k(var7, 804839710);
                                    }
                                    break;
                                 case -211360885:
                                    String var6 = (String)var5.next();
                                    var8.getCompound(var6).ifPresent(var2x -> var2.i.put(l(var6), var2x.copy()));
                                    var7 = 1556951904 * -15261851 + (1066991274);
                                    break;
                                 case -211360884:
                                    VelocityPlusPlusBridge.shouldCancelPush();
                                    break label39;
                              }
                           }

                           var2.j = var0.getCompoundOrEmpty("hud").copy();
                           return Optional.of(var2);
                     }
                  }
               case 239178853:
                  throw null;
               case 239178854:
               default:
                  return Optional.empty();
            }
         case 323738296:
            lo.e(Double.longBitsToDouble(Long.parseUnsignedLong("960i9rtni724q", 32) ^ -3216896284834953062L), 0);
            bi.s(
               -15744,
               -4048,
               Double.longBitsToDouble(Long.parseUnsignedLong("arsdqb9jd9i7o", 32) ^ -7925848971760318216L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2muu2kos8nfn", 32) ^ 4684550745029369335L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1832k0edolc8b", 32) ^ 1444621954950279435L),
               Double.longBitsToDouble(Long.parseUnsignedLong("aocpg105fhcg9", 32) ^ -1426743845844372983L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d1tak9c66h5ml", 32) ^ -8021944154946234667L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5sqbaon9vn3hl", 32) ^ -2190602345841455563L)
            );
            return null;
      }
   }

   public static boolean j(String var0) {
      int var1 = 918630583;
      var1 = mk.s(var1, -1341847811);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 498544096:
               if (var0.length() <= (32)) {
                  var1 = Math.max(1680476958, -21063157) - 1181932858;
               } else {
                  var1 = -1520867508;
                  var1 = mk.p(var1, -2095781093);
               }
               break;
            case 498544098:
            default:
               if (m(var0)) {
                  var1 = 1295064402;
                  var1 = mk.o(var1, -1339065023);
               } else {
                  var1 = -1520867508 ^ 271721103 ^ -1461950430;
               }
               break;
            case 498544099:
               ju.values();
            case 498544097:
               var10000 = 0;
               var1 = -13368605;
               var1 = mk.r(var1, -2109541370);
               break label25;
            case 498544100:
               var10000 = 1;
               var1 = -13368605;
               var1 = mk.q(var1, -326934813);
               break label25;
         }
      }

      switch (var1) {
         case -1500116407:
            aq.e(2);
         case -1500116408:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean k(String var0) {
      int var1 = 565736949;
      var1 = mk.h(var1, -1549294040);

      while (true) {
         int var10000;
         switch (var1) {
            case -1314744654:
               var10000 = 0;
               var1 = Math.max(-1590052252, 1957592117) ^ 1097888995;
               break;
            case -1314744653:
               throw null;
            case -1314744652:
               if (var0.length() <= 255) {
                  var1 = (
                           Math.max(1078693503 - (-865943820), 1429056871)
                              - 676943002
                        )
                        * -1006637109
                     - 905569637;
               } else {
                  var1 = ((417447372) / (3) + (707405464))
                        / (6)
                     ^ -1177915139;
               }
               continue;
            case -1314744651:
            default:
               if (m(var0)) {
                  var1 = 947968171 - (-2032254473);
               } else {
                  var1 = ((417447372) / 3 + (707405464)) / (6)
                     ^ -1177915139;
               }
               continue;
            case -1314744650:
               var10000 = 1;
               var1 = -1590052252;
               var1 = mk.g(var1, 1414734442);
         }

         switch (var1) {
            case 903743701:
               ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("1bifi2ecb96j4", 32) ^ 6181738129522989668L));
               eT.D(
                  -4,
                  -1,
                  2,
                  5,
                  2,
                  100,
                  2,
                  11,
                  -1,
                  2,
                  0
               );
               return pG.T((boolean)(1), 6395, -1);
            case 903743702:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static String l(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   private static boolean m(String var0) {
      int var1 = ((1265568208) * (-2078556953) + (1621657908)) * (1190081133)
         ^ -866855518;

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case -1328282190:
               cF.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("d0dsigo6mj0al", 32) ^ 8054567563023712597L),
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dr0dms41kbd5m", 32) ^ 7093651965624038582L),
                  (boolean)((int)-588520630L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("61ga38hr7800n", 32) ^ 6971927659470389271L)
               );
               var1 = Math.max(-1308396991, 1050559929)
                  + (-1735901963)
                  - (-1650318061)
                  + (-315596479)
                  + (-1970319820);
               break;
            case -1328282189:
               if (var0.chars()
                  .noneMatch(
                     var0x -> (boolean)(!Character.isWhitespace(var0x) && !Character.isISOControl(var0x)
                        ? 0
                        : (int)-1843957250L ^ true)
                  )) {
                  var1 = (749561734 ^ -1446485397 ^ 191830878) + -1724241009
                     ^ -17265756
                     ^ 1768473683;
               } else {
                  var1 = Math.max(
                           ((-911924469) + (-192378612)) * (1577225347),
                           1111475591
                        )
                        * -2059288585
                     + (-425347210);
               }
               break;
            case -1328282188:
               if (!var0.isBlank()) {
                  var1 = 676182668 - (-1043546658) ^ -699074275;
               } else {
                  var1 = -911924469;
                  var1 = mk.l(var1, -1995316006);
               }
               break;
            case -1328282187:
               var10000 = 1;
               var1 = 218358896;
               var1 = mk.m(var1, -1789341377);
               break label30;
            case -1328282186:
            default:
               if (var0 != null) {
                  var1 = (-1618399422) * (-2122180963) / (16)
                     + -1297568964;
               } else {
                  var1 = Math.max(
                           ((-911924469) + (-192378612)) * (1577225347),
                           1111475591
                        )
                        * -2059288585
                     + -425347210;
               }
               break;
            case -1328282185:
               var10000 = 0;
               var1 = 218358896;
               var1 = mk.n(var1, 965511874);
               break label30;
         }
      }

      switch (var1) {
         case -1187861822:
            qN.d(
               Double.longBitsToDouble(Long.parseUnsignedLong("psk6q9gc29jq", 32) ^ -5547723552842504582L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bf2kdotilf6nl", 32) ^ -8612415449854403851L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ehlicqcg4d6qa", 32) ^ -2943580836776731830L)
            );
         case -1187861821:
         default:
            return (boolean)var10000;
      }
   }

   private int n(String var1) {
      int var3 = (1501790275) / 11 - (1256174191) - 857832806;

      while (true) {
         switch (var3) {
            case -1977480611:
               tm.u(0, 2, (boolean)((int)173281852L ^ true), 0);
            case -1977480610:
               return -1;
            case -1977480609:
            default:
               if (var1 == null) {
                  var3 = 1798367547;
                  var3 = mk.y(var3, -1631977920);
               } else {
                  var3 = 1189771181 * (-153398877)
                     + (2015521510)
                     + (467185491);
               }
               break;
            case -1977480608:
               int var2 = 0;
               var3 = (501332588 ^ 1300903721 ^ 343164114)
                  + (-1369310031)
                  - 270676309;

               while (true) {
                  switch (var3) {
                     case -497052434:
                        qk.o(Double.longBitsToDouble(Long.parseUnsignedLong("dfi4rd0psecdt", 32) ^ -7501137257491385923L));
                        var3 = -617693819;
                        var3 = mk.x(var3, -923051841);
                        break;
                     case -497052433:
                        return -1;
                     case -497052432:
                        var2++;
                        var3 = (501332588 ^ 1300903721 ^ 343164114)
                           + -1369310031
                           - 270676309;
                        break;
                     case -497052431:
                        return var2;
                     case -497052430:
                        if (this.h.get(var2).equalsIgnoreCase(var1)) {
                           var3 = 672170708 + 167083565 + -1336306704;
                        } else {
                           var3 = 497295526;
                           var3 = mk.z(var3, -1778201059);
                        }
                        break;
                     case -497052429:
                     default:
                        if (var2 < this.h.size()) {
                           var3 = Math.max(
                                 -1987126518 / 6 * (437930921), 611216719
                              )
                              + (-1108269149);
                        } else {
                           var3 = (-803401459) * (-645336915)
                              - 813456982
                              - (-458440060);
                        }
                  }
               }
         }
      }
   }

   @Override
   public String toString() {
      return "Profile[" + this.g + "]";
   }

   static {
      String[] var10000 = new String[4];
      _u("ؚ۶\u05fa߫ףڼТڇЯԌ߿Ԁ٧٠ڃҼܽےפ\u0557ׄмטްߥ", var10000, 0, 4, 1998587560);
      _s = var10000;
      c = _s[0];
      d = _s[1];
      e = _s[2];
      f = _s[3];
}

}
