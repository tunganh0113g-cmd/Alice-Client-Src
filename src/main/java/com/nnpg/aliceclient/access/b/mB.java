package com.nnpg.aliceclient.access.b;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import net.minecraft.util.math.BlockPos;

public final class mB {
   private static final Comparator<uE> a = Comparator.comparingDouble(uE::a).thenComparingLong(var0 -> var0.b().asLong());
   private final BlockPos b;
   private final int c;
   private final PriorityQueue<uE> d;
public mB(BlockPos var1, int var2) {
      this.b = var1;
      this.c = Math.max(1, var2);
      this.d = new PriorityQueue<>(Math.min(this.c, 1024) + 1, a.reversed());
   }

   public void a(BlockPos var1) {
      int var5 = ((-1436962062) + (-900429038)) * 1589802671 * (-93254863)
         + -1762015142
         - (-1115282307);

      while (true) {
         switch (var5) {
            case -827238439:
            default:
               double var2 = var1.getSquaredDistance(this.b);
               if (this.d.size() >= this.c) {
                  var5 = -1265419405;
                  var5 = tA.b(var5, -240955504);
               } else {
                  var5 = 1099578386;
                  var5 = tA.a(var5, -1744852383);
               }

               label40:
               while (true) {
                  uE var4;
                  switch (var5) {
                     case 245728917:
                        uw.d(
                           Float.intBitsToFloat(1056964608),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1073741824)
                        );
                        uL.r(
                           1,
                           14,
                           2,
                           7,
                           -1,
                           Float.intBitsToFloat(1093664768),
                           Float.intBitsToFloat(1073741824)
                        );
                     case 245728916:
                     default:
                        var4 = this.d.peek();
                        if (!(var2 > var4.a())) {
                           var5 = Math.max(Math.max(1020745691, -1115446441), 1413874364)
                              ^ 487791668
                              ^ 2110272741;
                        } else {
                           var5 = Math.max(
                                 (-1261695864 * (125992563) ^ -508331504)
                                    * (-313156473),
                                 -450668872
                              )
                              + 73357623;
                        }
                        break;
                     case 245728918:
                        this.d.add(new uE(var2, var1));
                        return;
                  }

                  while (true) {
                     switch (var5) {
                        case 882715245:
                        default:
                           if (var2 == var4.a()) {
                              var5 = (Math.max(-895264773, -1575023127) + -518089711 - -1344622194)
                                    * 700014427
                                 ^ -127293766;
                           } else {
                              var5 = Math.max(-1728026489, 196977331) - 865085
                                 ^ 1059931399;
                           }
                           break;
                        case 882715246:
                           return;
                        case 882715247:
                           return;
                        case 882715248:
                           if (var1.asLong() >= var4.b().asLong()) {
                              var5 = -1261695864;
                              var5 = tA.d(var5, 1580595102);
                           } else {
                              var5 = -1728026489;
                              var5 = tA.c(var5, 542370219);
                           }
                           break;
                        case 882715249:
                           this.d.poll();
                           var5 = Math.max((1099578386) - -1163556621, -340408676)
                              ^ -451919862;
                           continue label40;
                     }
                  }
               }
            case -827238438:
               dt.f();
               fV.e(
                  (boolean)((int)-608004620L ^ true),
                  (boolean)(0),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6a4hssmas3mmo", 32) ^ 7282950504169200344L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccqvrvqb88jcs", 32) ^ -460497466009825892L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("96jvi9e9onmr5", 32) ^ -3220088802134729883L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2q9a2b66te2r0", 32) ^ -7870811821360870560L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d8v2441ooeq90", 32) ^ -3135556334422365920L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6mh3gsbnmora7", 32) ^ 6099123915348274503L),
                  -4,
                  -2,
                  -7
               );
               var5 = 1587803117 + 1970170291
                  ^ 474043103
                  ^ -899734721
                  ^ 63676774;
         }
      }
   }

   public List<BlockPos> b() {
      int var5 = 56110949;
      var5 = tA.f(var5, -801468337);
      switch (var5) {
         case 1298007969:
            aX.c(Float.intBitsToFloat(0));
         case 1298007970:
         default:
            ArrayList var1 = new ArrayList<>(this.d);
            var1.sort(a);
            ArrayList var2 = new ArrayList(var1.size());
            Iterator var3 = var1.iterator();
            var5 = (73973874 + 1145222141 ^ 1801501311)
               - (844509316)
               - (1921482933);

            while (true) {
               switch (var5) {
                  case 2129534166:
                     return var2;
                  case 2129534167:
                  default:
                     if (var3.hasNext()) {
                        var5 = (-2053028359) * (-628656063) - -132096160;
                     } else {
                        var5 = Math.max(-1926775650 * (-128882741), 965691511)
                           - (1922150515)
                           + -1208974126;
                     }
                     break;
                  case 2129534168:
                     throw null;
                  case 2129534169:
                     uE var4 = (uE)var3.next();
                     var2.add(var4.b());
                     var5 = 73973874;
                     var5 = tA.e(var5, -1415955145);
               }
            }
      }
   }

}
