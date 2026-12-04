package com.nnpg.aliceclient.access.b;

import java.util.Iterator;
import java.util.List;

public record fx(List<im> entries) {
   private final List<im> a;

   public fx(List<im> entries) {
      entries = List.copyOf(entries);
      this.a = entries;
   }

   public int a(hi var1) {
      int var5 = -280652817;
      var5 = qX.e(var5, 2046801965);
      switch (var5) {
         case -750309537:
         default:
            int var2 = 0;
            Iterator var3 = this.a.iterator();
            var5 = (720980090) / 4 ^ -306688727;

            label45:
            while (true) {
               switch (var5) {
                  case -419029194:
                     im var4 = (im)var3.next();
                     if (var4.b() == var1) {
                        var5 = 1381298013;
                        var5 = qX.c(var5, 1476445551);
                     } else {
                        var5 = -1897044561;
                        var5 = qX.b(var5, 1672394050);
                     }

                     while (true) {
                        switch (var5) {
                           case 1205406747:
                           default:
                              var2++;
                              var5 = -1897044561;
                              var5 = qX.d(var5, -702841153);
                              break;
                           case 1205406748:
                              var5 = (720980090) / (4) ^ -306688727;
                              continue label45;
                           case 1205406749:
                              throw null;
                        }
                     }
                  case -419029193:
                  default:
                     if (var3.hasNext()) {
                        var5 = 1466609906;
                        var5 = qX.a(var5, 535347815);
                     } else {
                        var5 = (655690918) + 2037252862 + -535631862
                           ^ 1737746583;
                     }
                     break;
                  case -419029192:
                     throw null;
                  case -419029191:
                     return var2;
               }
            }
         case -750309536:
            throw null;
      }
   }

   public int b() {
      return this.a(hi.a);
   }

   public int c() {
      return this.a(hi.b);
   }

   public int d() {
      return this.a(hi.c);
   }

   public List<im> e() {
      return this.a;
   }
}
