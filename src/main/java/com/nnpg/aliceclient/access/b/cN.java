package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.command.CommandResult;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;

public final class cN {
   public static final int a = 32;
   public static final int b = 256;
   public static final String c;
   public static final String d;
   public static final String e;
   private final String f;
   private final Keybind g = Keybind.none();
   private final List<String> h = new ArrayList<>();
public cN(String var1) {
      if (!i(var1)) {
         throw new IllegalArgumentException("Invalid macro name: " + var1);
      }

      this.f = var1;
   }

   public String a() {
      return this.f;
   }

   public Keybind b() {
      return this.g;
   }

   public List<String> c() {
      return List.copyOf(this.h);
   }

   public boolean d(String var1) {
      int var2 = 589583476 + 405937766;

      while (true) {
         switch (var2) {
            case 995521239:
               nQ.x(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ejjpi4p212rmo", 32) ^ -6210690221188485416L),
                  1,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ckbn2hlgrbis", 32) ^ 4152731260991417948L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("90favehf7n1i8", 32) ^ -3451622685996775864L)
               );
               bB.r(
                  12,
                  11,
                  (boolean)(1),
                  Float.intBitsToFloat(-1082130432),
                  16
               );
            case 995521240:
               return (boolean)((int)-323728981L ^ true);
            case 995521241:
               this.h.add(var1.trim());
               return (boolean)((int)1121866172L ^ true);
            case 995521242:
         }

         if (!j(var1)) {
            var2 = -588720192;
            var2 = jZ.f(var2, 1773224673);
         } else {
            var2 = 671823975;
            var2 = jZ.e(var2, -1783208631);
         }
      }
   }

   public void e() {
      this.h.clear();
   }

   public void f(jt var1) {
      int var6 = 1959066466;
      var6 = jZ.p(var6, 1333985482);
      switch (var6) {
         case 226942756:
            bp.k(
               Double.longBitsToDouble(Long.parseUnsignedLong("9epbjq2hf1m9s", 32) ^ -7537491061410571972L),
               Double.longBitsToDouble(Long.parseUnsignedLong("322fbs99obd11", 32) ^ 8145300758372660257L),
               Double.longBitsToDouble(Long.parseUnsignedLong("agvl0s3tnd6t4", 32) ^ -7521397439510176860L),
               Double.longBitsToDouble(Long.parseUnsignedLong("chekq5f9mi3tk", 32) ^ -3982701407434633292L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7vm0i1boc1ptf", 32) ^ 9212132875984496559L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cbnnv180i8cef", 32) ^ -8792434904053567025L)
            );
            tm.u(16, 14, (boolean)(0), 127);
         case 226942757:
         default:
            String var2 = var1.prefix();
            Iterator var3 = List.copyOf(this.h).iterator();
            var6 = -658482383
               - (1558481412)
               - 1197925455
               - -1737286196
               - (1546461767)
               + (-806221735);

            label60:
            while (true) {
               String var4;
               switch (var6) {
                  case 264680739:
                     return;
                  case 264680740:
                  default:
                     if (var3.hasNext()) {
                        var6 = Math.max(-147506582, -56039313) - (-320720054);
                     } else {
                        var6 = 1419104398 * 1500111975
                           + (-239910610)
                           - (538230992)
                           + 131691792
                           - (670343533);
                     }
                     continue;
                  case 264680741:
                     var4 = (String)var3.next();
                     if (var2 != null) {
                        var6 = (-498204794) * (-1045056161) ^ -1744489937;
                     } else {
                        var6 = (
                              ((-1190298144) - 644606562) * (-1771769127)
                                 ^ -1299009335
                           )
                           - (-2102595986);
                     }
                     break;
                  case 264680742:
                     gQ.l();
                     var6 = ((-1070163509) + (1377435088)) / 3
                        - 1950307344;
                     continue;
               }

               label58:
               while (true) {
                  CommandResult var5;
                  switch (var6) {
                     case 1214030485:
                     default:
                        if (!var2.isEmpty()) {
                           var6 = Math.max((1895615173) - (-11538696), 1937085000)
                              + (-723054514);
                        } else {
                           var6 = -1190298144;
                           var6 = jZ.j(var6, 1580121337);
                        }
                        continue;
                     case 1214030486:
                        if (var4.startsWith(var2)) {
                           var6 = 1346319402;
                           var6 = jZ.l(var6, 1920601259);
                        } else {
                           var6 = -1190298144;
                           var6 = jZ.k(var6, -1729228841);
                        }
                        continue;
                     case 1214030487:
                        GrimExperimentalContract.multiInteract();
                        ReportOnce.counts();
                        var6 = 613851041;
                        var6 = jZ.i(var6, 1660635135);
                        continue;
                     case 1214030488:
                        var5 = var1.command(var4.substring(var2.length()));
                        if (!var5.ok()) {
                           var6 = 1264579329;
                           var6 = jZ.m(var6, -515950809);
                        } else {
                           var6 = Math.max(-261216148 / (8), 2132794257)
                              + 926440040;
                        }
                        break;
                     case 1214030489:
                        var1.chat(var4);
                        var6 = -313455431;
                        var6 = jZ.o(var6, -1809643639);
                        continue;
                     case 1214030490:
                        var6 = -658482383
                           - 1558481412
                           - 1197925455
                           - (-1737286196)
                           - (1546461767)
                           + (-806221735);
                        continue label60;
                  }

                  while (true) {
                     switch (var6) {
                        case -1235733001:
                        default:
                           var1.fail(this.f + ": " + var5.error());
                           var6 = Math.max((-261216148) / 8, 2132794257)
                              + 926440040;
                           break;
                        case -1235733000:
                           return;
                        case -1235732999:
                           var6 = -313455431;
                           var6 = jZ.n(var6, -1717152847);
                           continue label58;
                     }
                  }
               }
            }
      }
   }

   public NbtCompound g() {
      int var5 = -203028144;
      var5 = jZ.s(var5, -330184478);
      switch (var5) {
         case -1723765845:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putString("name", this.f);
            var1.put("keybind", this.g.toTag());
            NbtList var2 = new NbtList();
            Iterator var3 = this.h.iterator();
            var5 = 653153336 - -991399794;

            while (true) {
               switch (var5) {
                  case 1644553128:
                     var1.put("lines", var2);
                     return var1;
                  case 1644553129:
                     String var4 = (String)var3.next();
                     var2.add(NbtString.of(var4));
                     var5 = 561867623;
                     var5 = jZ.r(var5, 1957355714);
                     break;
                  case 1644553130:
                  default:
                     if (var3.hasNext()) {
                        var5 = ((523871149) - -1813676036)
                              / (3)
                              / 16
                           + 1685332714;
                     } else {
                        var5 = 789401957;
                        var5 = jZ.q(var5, 1382041119);
                     }
                     break;
                  case 1644553131:
                     throw null;
               }
            }
         case -1723765844:
            throw null;
      }
   }

   public static Optional<cN> h(NbtCompound var0) {
      int var5 = 741943551;
      var5 = jZ.x(var5, 590748829);

      while (true) {
         switch (var5) {
            case 1243088909:
               gQ.g();
               var5 = Math.max(390980677 * 581808235, 216934178) * 947894213
                  ^ -1510227427;
               break;
            case 1243088910:
            default:
               String var1 = var0.getString("name", "");
               if (!i(var1)) {
                  var5 = 808838964;
                  var5 = jZ.u(var5, 1545795767);
               } else {
                  var5 = -112221024;
                  var5 = jZ.t(var5, -1363348542);
               }

               switch (var5) {
                  case 307705413:
                     cN var2 = new cN(var1);
                     var0.getCompound("keybind").ifPresent(var2.g::fromTag);
                     NbtList var3 = var0.getListOrEmpty("lines");
                     int var4 = 0;
                     var5 = 731099989;
                     var5 = jZ.v(var5, -2116502301);

                     while (true) {
                        switch (var5) {
                           case 753081503:
                              var2.d(var3.getString(var4, ""));
                              var4++;
                              var5 = 1853537000
                                    / (9)
                                    * (1198412475)
                                    * (-1952608845)
                                 - -1610084566;
                              break;
                           case 753081504:
                              bi.E(Long.parseUnsignedLong("7jeajf14llqh", 32) ^ 274097922667894608L, Long.parseUnsignedLong("cs0s17q57jbc8", 32) ^ -3601893171355079289L);
                              return Optional.of(var2);
                           case 753081505:
                           default:
                              if (var4 < var3.size()) {
                                 var5 = (
                                          Math.max(-540209263, -286073920)
                                             + -252819664
                                             - -1154623310
                                       )
                                       / (6)
                                    ^ 721354026;
                              } else {
                                 var5 = 1256083610;
                                 var5 = jZ.w(var5, 300411382);
                              }
                              break;
                           case 753081506:
                              return Optional.of(var2);
                        }
                     }
                  case 307705414:
                     as.B(2, Float.intBitsToFloat(-1090519040));
                     return null;
                  case 307705415:
                  default:
                     return Optional.empty();
               }
         }
      }
   }

   public static boolean i(String var0) {
      int var1 = (2008514164 - 1810137010 ^ -2024162942) / (14)
            - (-405439101)
         ^ 496524658;

      int var10000;
      label29:
      while (true) {
         switch (var1) {
            case 309530056:
               var10000 = 1;
               var1 = -811054602;
               var1 = jZ.c(var1, 322522);
               break label29;
            case 309530057:
               lZ.m(
                  -1,
                  0,
                  1,
                  -1,
                  -8,
                  1,
                  -1,
                  -2,
                  2,
                  16,
                  0,
                  100
               );
               iO.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ft2heej1o0fkj", 32) ^ -4703395781804015981L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4qhih4habu3ls", 32) ^ 956541187345288892L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("edcrd8tl98rpl", 32) ^ -2791267190541357259L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("867n2lirdupem", 32) ^ 4843307680713893334L)
               );
               var1 = Math.max((-793164624) - 1307166545, -1568731403)
                     / 2
                  - -1385050594;
               break;
            case 309530058:
               var10000 = 0;
               var1 = -811054602;
               var1 = jZ.d(var1, -895310271);
               break label29;
            case 309530059:
            default:
               if (k(var0)) {
                  var1 = 1369283812;
                  var1 = jZ.a(var1, -847633358);
               } else {
                  var1 = -766467680 / (10) - 1306191017 + (1692367843);
               }
               break;
            case 309530060:
               if (var0.length() <= (32)) {
                  var1 = (-920646246) + (-1570458370) - 1494332624;
               } else {
                  var1 = -766467680;
                  var1 = jZ.b(var1, -47055791);
               }
         }
      }

      while (true) {
         switch (var1) {
            case -2086218778:
            default:
               return (boolean)var10000;
            case -2086218777:
               lo.b(-1);
               var1 = ((1842813467) * (440230713) - 449946125 - (625316687))
                     / 15
                  + (954279402);
         }
      }
   }

   public static boolean j(String var0) {
      int var2 = 1750860267;
      var2 = jZ.B(var2, -2040425716);

      while (true) {
         String var1;
         switch (var2) {
            case -1073996049:
               return (boolean)((int)-489560583L ^ true);
            case -1073996048:
               var1 = var0.triif (!var1.isEmpty()) {
                  var2 = 1831828463;
                  var2 = jZ.z(var2, -1462215586);
               } else {
                  var2 = Math.max(89955747, 1821105556)
                        * (1205841249)
                        / (16)
                     - -206979524;
               }
               break;
            case -1073996047:
               return (boolean)(0);
            case -1073996046:
            default:
               if (var0 == null) {
                  var2 = ((-1763515184) + (857991307) - (-1985464594))
                        * -1710859917
                        * (-725343357)
                     - (-162985610);
               } else {
                  var2 = -1047627625;
                  var2 = jZ.y(var2, 223780163);
               }
               continue;
         }

         int var10000;
         label39:
         while (true) {
            switch (var2) {
               case 129024339:
                  var10000 = 1;
                  var2 = Math.max(-140613131 + 544834702 ^ -1868821382, 467073812)
                     ^ -1638634620;
                  break label39;
               case 129024340:
                  return (boolean)(0);
               case 129024341:
               default:
                  if (var1.length() <= 256) {
                     var2 = -115177130;
                     var2 = jZ.A(var2, 185136843);
                  } else {
                     var2 = Math.max(89955747, 1821105556)
                           * (1205841249)
                           / (16)
                        - -206979524;
                  }
                  break;
               case 129024342:
                  var10000 = 0;
                  var2 = Math.max(
                        -140613131 + 544834702 ^ -1868821382, 467073812
                     )
                     ^ -1638634620;
                  break label39;
            }
         }

         switch (var2) {
            case -2055040881:
               jE.o(
                  0,
                  3,
                  -4,
                  4,
                  16
               );
            case -2055040880:
            default:
               return (boolean)var10000;
         }
      }
   }

   private static boolean k(String var0) {
      int var1 = Math.max(-1484921564 + 1429258047, -2093462151) * (-1188009417)
         ^ 955466099;

      while (true) {
         int var10000;
         switch (var1) {
            case -808120781:
               var10000 = 0;
               var1 = -582353194 - (-425975437) + 1145764747 - -258593167;
               break;
            case -808120780:
               if (!var0.isBlank()) {
                  var1 = -466926244;
                  var1 = jZ.h(var1, -967120956);
               } else {
                  var1 = Math.max(
                        1725287507 - -97206745 ^ 1463656210 ^ -829715604,
                        -70672454
                     )
                     + -737448327;
               }
               continue;
            case -808120779:
               if (var0.chars()
                  .noneMatch(
                     var0x -> (boolean)(!Character.isWhitespace(var0x) && !Character.isISOControl(var0x)
                        ? (int)-176284016L ^ true
                        : 1)
                  )) {
                  var1 = -334336886 + (88161788) + -561945678;
               } else {
                  var1 = Math.max(
                        1725287507 - -97206745 ^ 1463656210 ^ -829715604,
                        -70672454
                     )
                     + -737448327;
               }
               continue;
            case -808120778:
            default:
               if (var0 != null) {
                  var1 = (Math.max(-329641125, -1491006313) + 488044901)
                        * 1218056431
                     - -1123952372;
               } else {
                  var1 = 1725287507;
                  var1 = jZ.g(var1, -1710043338);
               }
               continue;
            case -808120777:
               return (boolean)(0);
            case -808120776:
               var10000 = 1;
               var1 = -582353194 - (-425975437) + (1145764747) - -258593167;
         }

         switch (var1) {
            case 1247980158:
               ai.k(
                  64,
                  -3,
                  3,
                  -1,
                  -1,
                  0,
                  1000
               );
               gp.c(-1, 2);
            case 1247980157:
            default:
               return (boolean)var10000;
         }
      }
   }

   @Override
   public String toString() {
      return "Macro[" + this.f + "]";
   }

   static {
      String[] var10000 = new String[3];
      _u("֠اۦІւݓޮҚخ߭ޠІС֚Ѳڱձըܺ", var10000, 0, 3, -244327133);
      _s = var10000;
      c = _s[0];
      d = _s[1];
      e = _s[2];
}

}
