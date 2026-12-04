package com.nnpg.aliceclient.access.b;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.LongSupplier;

public final class pe {
   private final int a;
   private final int b;
   private final LongSupplier c;
   private final long d;
   private final StringBuilder e = new StringBuilder();
   private final StringBuilder f = new StringBuilder();
   private final Map<String, Integer> g = new LinkedHashMap<>();
   private int h;
   private int i;
   private int j;
   private boolean k;
public pe(int var1, int var2, LongSupplier var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var3.getAsLong();
   }

   public synchronized void a(String var1, String var2) {
      int var8 = (
            1258155879 + (405205136) - (-568571475)
               ^ -97016872
         )
         + -592162285;

      while (true) {
         switch (var8) {
            case 1542686628:
               bX.A(Long.parseUnsignedLong("fkj94t59te1r8", 32) ^ -410631406468266136L, Long.parseUnsignedLong("flgog599vpufs", 32) ^ -377440169785230851L);
               return;
            case 1542686629:
            default:
               if (this.k) {
                  var8 = Math.max(375632361 + 1556983435, -2069215186)
                        * 200587259
                     ^ 2082470426;
               } else {
                  var8 = 1929797563;
                  var8 = dv.a(var8, -1207283033);
               }
               break;
            case 1542686630:
               return;
            case 1542686631:
               String var3 = d(var1, 64);
               if (bX.f(this.g.size(), this.g.containsKey(var3))) {
                  var8 = (Math.max(293512215 - 50998898, -1662284548) ^ -1161273441)
                        * 418863187
                     - -741799891;
               } else {
                  var8 = Math.max(1353167189, -11126862) + (1359669070);
               }

               while (true) {
                  switch (var8) {
                     case -1582131039:
                     default:
                        this.g.merge(var3, 1, Integer::sum);
                        var8 = Math.max(1353167189, -11126862) + 1359669070;
                        break;
                     case -1582131038:
                        throw null;
                     case -1582131037:
                        long var4 = bX.e(this.c.getAsLong(), this.d);
                        String var6 = d(var2, 4096);
                        String var7 = bX.k(var4, var3, var6);
                        if (!bX.g(this.h, this.a, this.e.length(), var7.length(), this.b)) {
                           var8 = 2038172190;
                           var8 = dv.b(var8, -215026819);
                        } else {
                           var8 = Math.max(-1313825557, -1612773048)
                                 * (187082413)
                                 / 15
                                 * -804326937
                              ^ 781912374;
                        }

                        switch (var8) {
                           case 1879005611:
                              this.h += 1;
                              this.e.append(var7);
                              return;
                           case 1879005612:
                           default:
                              this.i += 1;
                              return;
                           case 1879005613:
                              kN.o(1);
                              qk.C(2);
                              return;
                        }
                  }
               }
         }
      }
   }

   public synchronized void b(String var1, String var2) {
      int var8 = -233133703;
      var8 = dv.c(var8, 963954009);

      while (true) {
         switch (var8) {
            case -1430684073:
               return;
            case -1430684071:
            default:
               if (this.k) {
                  var8 = ((-455239635) + 1689439591 - (366503469) ^ -256180589)
                     + (-1904481904)
                     + (1496355539);
               } else {
                  var8 = Math.max(993864394, -174273754) ^ -1853598574;
               }
               break;
            case -1430684070:
               aX.n(
                  (boolean)((int)-1409808803L ^ true),
                  (boolean)((int)2115147231L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)909538931L ^ true),
                  31,
                  127,
                  -1
               );
            case -1430684072:
               long var3 = bX.e(this.c.getAsLong(), this.d);
               String var5 = d(var1, 64);
               String var6 = d(var2, 4096);
               String var7 = bX.k(var3, var5, var6);
               if (!bX.h(this.f.length(), var7.length(), 32768)) {
                  var8 = Math.max(Math.max(-1751472182, -1732578665), 294970283)
                     ^ -1375425889
                     ^ -1288248122;
               } else {
                  var8 = ((1690059315) - -1006056121) / 9
                     - (-349416469)
                     - -40483836;
               }

               switch (var8) {
                  case 212250097:
                     throw null;
                  case 212250098:
                  default:
                     this.j += 1;
                     return;
                  case 212250099:
                     this.f.append(var7);
                     return;
               }
         }
      }
   }

   public synchronized String c(String var1) {
      int var2 = 1698020704;
      var2 = dv.f(var2, 1937953295);

      while (true) {
         switch (var2) {
            case -605023322:
            default:
               if (this.k) {
                  var2 = -580720631;
                  var2 = dv.e(var2, 368542343);
               } else {
                  var2 = 896586518;
                  var2 = dv.d(var2, 1370219158);
               }
               break;
            case -605023321:
               this.k = (boolean)(1);
               return this.e
                  + "IMPORTANT_DUPLICATES\n"
                  + this.f
                  + "END reason="
                  + d(var1, 128)
                  + " events="
                  + this.h
                  + " dropped="
                  + this.i
                  + " importantDropped="
                  + this.j
                  + " counts="
                  + this.g
                  + "\n";
            case -605023320:
               jV.A(
                  -1,
                  (boolean)(1),
                  (boolean)((int)955527677L ^ true),
                  (boolean)((int)-392152291L ^ true),
                  (boolean)(0),
                  (boolean)(1),
                  false,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8p7dom1fs3a8v", 32) ^ -3702600250968397537L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("euvsdb6pnutib", 32) ^ -1189076360199440821L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3aj5n6mo7g69", 32) ^ 120020188233187529L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("nc0o5500u72f", 32) ^ 5453885714193128527L),
                  0.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("be8bas22as057", 32) ^ -8587965501887610713L),
                  -1,
                  1,
                  1,
                  2,
                  0,
                  5,
                  Float.intBitsToFloat(0)
               );
               return "1";
            case -605023319:
               return null;
         }
      }
   }

   private static String d(String var0, int var1) {
      return bX.c(var0, var1);
   }

}
