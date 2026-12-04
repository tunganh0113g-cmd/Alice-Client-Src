package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class pF<K> {
   private final Map<K, gr> a = new LinkedHashMap<>();
public void a(K var1, long var2, long var4) {
      int var6 = Math.max(295038788, 1576069520) / 10 * (2017107437)
         - (-376523392);

      while (true) {
         switch (var6) {
            case 433392517:
               return;
            case 433392518:
               bR.p(
                  -1,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("boi67am0rmrhr", 32) ^ -8955188688963539397L)
               );
               return;
            case 433392519:
               this.a.put((K)var1, new gr(var2, var4));
               var6 = -2143807895;
               var6 = iI.b(var6, -1255745139);
               break;
            case 433392520:
            default:
               if (var1 != null) {
                  var6 = 1142283543;
                  var6 = iI.a(var6, -2142489858);
               } else {
                  var6 = -2143807895 + (-36154173) ^ 1740988585;
               }
         }
      }
   }

   public boolean b(K var1) {
      return this.a.containsKey(var1);
   }

   public boolean c(K var1, long var2, long var4) {
      int var7 = -1824230795;
      var7 = iI.f(var7, 481243207);
      gr var6;
      switch (var7) {
         case -280599661:
            return (boolean)(1);
         case -280599660:
         default:
            var6 = this.a.get(var1);
            if (var6 == null) {
               var7 = Math.max((-159795513) - -1132893704, 761426198)
                  ^ 1772582305;
            } else {
               var7 = -761024479;
               var7 = iI.d(var7, -1009959259);
            }
      }

      while (true) {
         switch (var7) {
            case 1403468141:
               return (boolean)((int)-41169120L ^ true);
            case 1403468142:
            default:
               return (boolean)((int)868129964L ^ true);
            case 1403468143:
               TimerBridge.scale(Float.intBitsToFloat(0));
               ar.g(
                  12,
                  2,
                  -7,
                  0,
                  16,
                  1
               );
               var7 = 587890321;
               var7 = iI.c(var7, 1713250302);
               break;
            case 1403468144:
               this.a.remove(var1);
               return (boolean)(0);
            case 1403468145:
               if (!var6.a(var2, var4)) {
                  var7 = -1763773391;
                  var7 = iI.e(var7, 1664631623);
               } else {
                  var7 = ((-358164274) - -1684695175 ^ -1651242907) - (2128482243);
               }
         }
      }
   }

   public void d(long var1) {
      this.a.replaceAll((var2, var3) -> var3.b(var1));
   }

   public void e(long var1, long var3) {
      this.a.entrySet().removeIf(var4 -> (boolean)(!var4.getValue().a(var1, var3) ? (int)293318428L ^ true : 0));
   }

   public Set<K> f() {
      return Set.copyOf(this.a.keySet());
   }

   public int g() {
      return this.a.size();
   }

   public boolean h() {
      return this.a.isEmpty();
   }

   public void i() {
      this.a.clear();
   }

}
