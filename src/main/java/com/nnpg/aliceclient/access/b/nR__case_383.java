package com.nnpg.aliceclient.access.b;

import java.time.Duration;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class nR {
   public final jW a;
   public volatile boolean b;
   public volatile ScheduledFuture<?> c;
   public long d;
   public int e;
   public int f;
   public boolean g;
   public long h;
   public long i;
   public boolean j;
   public long k;
public nR(jW var1, jx var2, Duration var3) {
      this.a = var1;
      this.d = var1.d();
      this.h = var2.a();
      long var4 = var3.toMillis() >= (Long.parseUnsignedLong("7l4vifj3qja18", 32) ^ 8832669911943330720L)
         ? Long.parseUnsignedLong("9a2h6bgbuafun", 32) ^ -7707305635311221641L
         : Math.max(
            Long.parseUnsignedLong("91gm5aqrgfpka", 32) ^ -8015627410537453941L, var3.multipliedBy(Long.parseUnsignedLong("ejuhsvd18j871", 32) ^ -1586888868843904796L).toMillis()
         );
      if (var1.e() != (Long.parseUnsignedLong("deq9ukaoslc3j", 32) ^ -2924737614511951757L)) {
         this.k = var1.e();
         this.j = (boolean)(1);
         this.i = Math.max(Long.parseUnsignedLong("4fdgos78deqqm", 32) ^ 5167344980604709718L, this.k - this.h);
      } else {
         this.i = TimeUnit.MILLISECONDS.toNanos(var4);

         try {
            long var6 = var2.c();
            this.k = var2.d(var6 + var4, var6);
            this.j = (boolean)(1);
         } catch (IllegalStateException var8) {
            this.j = (boolean)(0);
         }
      }
   }

}
