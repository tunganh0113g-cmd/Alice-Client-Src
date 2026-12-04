package com.nnpg.aliceclient.access.b;

import java.util.Objects;
import java.util.function.LongSupplier;

public final class jx {
   private static final long a = 1000000L;
   private static final long b = 1099511627776L;
   private final LongSupplier c;
   private final LongSupplier d;
   private volatile bK e;
public jx() {
      this(System::currentTimeMillis, System::nanoTime);
   }

   public jx(LongSupplier var1) {
      this(var1, System::nanoTime);
   }

   public jx(LongSupplier var1, LongSupplier var2) {
      this.c = Objects.requireNonNull(var1, "wallMillis");
      this.d = Objects.requireNonNull(var2, "nanoSource");
   }

   public long a() {
      return this.d.getAsLong();
   }

   public void b(long var1) {
      this.e = new bK(var1, this.d.getAsLong());
   }

   public long c() {
      bK var1 = this.g();
      return var1.a + (this.d.getAsLong() - var1.b) / (Long.parseUnsignedLong("30kccd6hhm11p", 32) ^ 3481718372269573753L);
   }

   public long d(long var1, long var3) {
      bK var5 = this.g();
      long var6 = h(var1 - var3);
      return i(var5.b, var6 * (Long.parseUnsignedLong("16ot6sb3t1shf", 32) ^ 1397143802361131119L));
   }

   public boolean e(long var1) {
      int var3 = -734944143;
      var3 = mo.c(var3, -1040094609);

      int var10000;
      label20:
      while (true) {
         switch (var3) {
            case -252366576:
               var10000 = 0;
               var3 = (-1556875750) + (434256810) - (-1826324643);
               break label20;
            case -252366575:
               var10000 = 1;
               var3 = -1556875750;
               var3 = mo.b(var3, -620249652);
               break label20;
            case -252366574:
            default:
               if (this.d.getAsLong() - var1 < (Long.parseUnsignedLong("16rmkj7j2fv3e", 32) ^ 1400290291615267950L)) {
                  var3 = Math.max(1076842534, 1370498171) / 14
                     - (350259301);
               } else {
                  var3 = -1633180139;
                  var3 = mo.a(var3, 857385558);
               }
               break;
            case -252366573:
               eT.k(
                  -6,
                  -5,
                  -1,
                  2,
                  0,
                  -1,
                  16,
                  1,
                  10,
                  10
               );
               var3 = (
                     (1509879496) / (13) / 5 - (-2019537573)
                        ^ 82547377
                  )
                  + (1718280016);
         }
      }

      switch (var3) {
         case 703705703:
         default:
            return (boolean)var10000;
         case 703705704:
            pk.i(-1, -1, 100);
            return (boolean)((int)-981784749L ^ true);
      }
   }

   public long f() {
      return Math.max(this.c.getAsLong(), this.c());
   }

   private bK g() {
      int var2 = (-1828975166) - (799512995) - -1146906612;
      switch (var2) {
         case -1481581549:
         default:
            bK var1 = this.e;
            if (var1 == null) {
               var2 = -515899953;
               var2 = mo.e(var2, 594838705);
            } else {
               var2 = 926702476;
               var2 = mo.d(var2, -1794530616);
            }

            switch (var2) {
               case -744874316:
               default:
                  throw new IllegalStateException("LeaseClock is not anchored to server time");
               case -744874315:
                  return null;
               case -744874314:
                  return var1;
            }
         case -1481581548:
            throw null;
      }
   }

   private static long h(long var0) {
      return Math.max(Long.parseUnsignedLong("1vjf35p78ku87", 32) ^ -2291738275166390009L, Math.min(Long.parseUnsignedLong("9krbrivsu6cvk", 32) ^ -7319059026256120844L, var0));
   }

   private static long i(long var0, long var2) {
      int var6 = Math.max(1403897637 / 14, -554656691) ^ 392264815;

      while (true) {
         switch (var6) {
            case 312171757:
            default:
               long var4 = var0 + var2;
               if (((var0 ^ var4) & (var2 ^ var4)) < (Long.parseUnsignedLong("7ughlpjksvgmu", 32) ^ 9169950945492058846L)) {
                  var6 = -1871825562;
                  var6 = mo.g(var6, 1213554642);
               } else {
                  var6 = -1341998351 * 1574881129 + 1519099843;
               }

               while (true) {
                  long var10000;
                  switch (var6) {
                     case 1425646490:
                        oU.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("efpi8k4vp0t9g", 32) ^ 6347340582218659120L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7d6ssa0nuorq0", 32) ^ -5283957869573804224L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e7jie0bdccved", 32) ^ -6658767749876646451L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("gdqelr89vsae", 32) ^ 5203714407181316430L)
                        );
                     case 1425646493:
                        var10000 = Long.parseUnsignedLong("fo4dvoopoecf6", 32) ^ -8940137593296073191L;
                        var6 = Math.max(1394596607, -1437764132) - -1154793970;
                        break;
                     case 1425646491:
                        var10000 = Long.parseUnsignedLong("dmus3lpgs2175", 32) ^ 6592007264574440677L;
                        var6 = 1394596607;
                        var6 = mo.i(var6, 1569083923);
                        break;
                     case 1425646492:
                        return var4;
                     case 1425646494:
                     default:
                        if (var2 < (Long.parseUnsignedLong("1tak4rpddq4ir", 32) ^ 2209724657720693339L)) {
                           var6 = (-239550606 + (-1454231437)) / (10)
                              + (-1482795787)
                              - (1217146814);
                        } else {
                           var6 = -1752631142;
                           var6 = mo.h(var6, 492128330);
                        }
                        continue;
                  }

                  switch (var6) {
                     case -1745576719:
                     default:
                        return var10000;
                     case -1745576718:
                        kk.h(Double.longBitsToDouble(Long.parseUnsignedLong("971t4jvfscbon", 32) ^ -6023664970023686377L));
                        return Long.parseUnsignedLong("5a9lfkhi76a7c", 32) ^ -6135784662933645549L;
                  }
               }
            case 312171758:
               iO.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("deo2gbfculbua", 32) ^ 7534610532019122122L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("36thq8jd4eal3", 32) ^ 8319901429007854243L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7jsaoshvnue7t", 32) ^ 8786902086391380221L)
               );
               kM.n(Long.parseUnsignedLong("5r3bnoor40c2e", 32) ^ -6741175910440906822L);
               var6 = -598755192;
               var6 = mo.f(var6, -659307735);
         }
      }
   }

}
