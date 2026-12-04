package com.nnpg.aliceclient.access.b;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public final class N implements Consumer<Throwable> {
   private final Map<String, Integer> a = new ConcurrentHashMap<>();
private N() {
   }

   public void a(Throwable var1) {
      int var5 = ((193367407) - -738123977) * -563259089 ^ 948872232;

      while (true) {
         switch (var5) {
            case 707137631:
               fI.p(
                  (boolean)((int)236089077L ^ true),
                  (boolean)(0),
                  (boolean)(0),
                  Long.parseUnsignedLong("cch40nopgie7b", 32) ^ -4160058601395111703L,
                  (boolean)((int)-1509096952L ^ true),
                  Long.parseUnsignedLong("c3rre5foc8o42", 32) ^ -4472234769953562491L,
                  Long.parseUnsignedLong("22l3shrnnmkkc", 32) ^ 2401681454640353934L
               );
               var5 = 774593828;
               var5 = hx.a(var5, -472701827);
               break;
            case 707137632:
            default:
               StackTraceElement[] var2 = var1.getStackTrace();
               StringBuilder var10000 = new StringBuilder().append(var1.getClass().getName()).append("@");
               if (var2.length > 0) {
                  var5 = Math.max(-1652890885 + (-1706346589), 1435047493)
                        * (-1256710639)
                     - (1310987853);
               } else {
                  var5 = Math.max(
                        (1638044799 - -1789505791 ^ 1477092248) - -1036908860,
                        1498703364
                     )
                     + (-155839418);
               }

               Serializable var10001;
               switch (var5) {
                  case 1342863944:
                  default:
                     var10001 = var2[0];
                     var5 = 1002489972;
                     var5 = hx.c(var5, -476025659);
                     break;
                  case 1342863945:
                     throw null;
                  case 1342863946:
                     var10001 = "?";
                     var5 = 1002489972;
                     var5 = hx.d(var5, 125007812);
               }

               while (true) {
                  switch (var5) {
                     case -1081516739:
                     default:
                        String var3 = var10000.append(var10001).toString();
                        int var4 = this.a.merge(var3, 1, Integer::sum);
                        if (var4 != (1)) {
                           var5 = 331676329;
                           var5 = hx.f(var5, -967087036);
                        } else {
                           var5 = -1439992329;
                           var5 = hx.e(var5, 250043257);
                        }

                        while (true) {
                           switch (var5) {
                              case -1089128993:
                                 return;
                              case -1089128992:
                              default:
                                 if (var4 % 200 == 0) {
                                    var5 = -1439992329;
                                    var5 = hx.h(var5, -2135889978);
                                 } else {
                                    var5 = 2006288307;
                                    var5 = hx.g(var5, -2047973615);
                                 }
                                 break;
                              case -1089128991:
                                 throw null;
                              case -1089128990:
                                 sC.I.warn("schematic-index-failure count={}", var4, var1);
                                 var5 = (
                                          Math.max((2006288307) - -220886894, -629297694)
                                             - -1135513982
                                       )
                                       / (12)
                                    + (-1131313683);
                           }
                        }
                     case -1081516738:
                        ct.h(
                           Double.longBitsToDouble(Long.parseUnsignedLong("9rf5is8d5aa15", 32) ^ -7080587829959120859L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("emvjqtm20hstq", 32) ^ 6092942506419876794L),
                           -1,
                           0,
                           2,
                           0,
                           -7,
                           2,
                           4
                        );
                        oy.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7ne0nisnn922q", 32) ^ 4920208531005933658L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ej641nkm6o94v", 32) ^ 6230872733961168031L),
                           Float.intBitsToFloat(-1082130432),
                           (boolean)((int)-1293067390L ^ true)
                        );
                        var5 = -1572999464;
                        var5 = hx.b(var5, 2002041408);
                  }
               }
         }
      }
   }

}
