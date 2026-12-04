package com.nnpg.aliceclient.access.b;

import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.Objects;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public final class oL {
   private final rD a;
   private final hf b;
   private final Supplier<qM> c;
   private final qU d;
   private final String e;
   private final LongSupplier f;
public oL(rD var1, hf var2, Supplier<qM> var3, qU var4, String var5) {
      this(var1, var2, var3, var4, var5, () -> Instant.now().getEpochSecond());
   }

   public oL(rD var1, hf var2, Supplier<qM> var3, qU var4, String var5, LongSupplier var6) {
      this.a = Objects.requireNonNull(var1, "api");
      this.b = Objects.requireNonNull(var2, "verifier");
      this.c = Objects.requireNonNull(var3, "installationKey");
      this.d = Objects.requireNonNull(var4, "loaderIdentity");
      this.e = Objects.requireNonNull(var5, "machineFingerprint");
      this.f = Objects.requireNonNull(var6, "wallClockSeconds");
   }

   public jq a(String var1, String var2) throws lS, GeneralSecurityException {
      int var14 = 81426870;
      var14 = vC.c(var14, -1698632943);
      qM var3;
      long var4;
      String var7;
      lP var11;
      switch (var14) {
         case 957386944:
         default:
            Objects.requireNonNull(var1, "accessToken");
            Objects.requireNonNull(var2, "runtimeId");
            var3 = Objects.requireNonNull(this.c.get(), "installationKey");
            var4 = this.f.getAsLong();
            String var6 = Long.toString(var4);
            var7 = dk.e();
            String var8 = rD.x(dk.h((boolean)((int)-1748393762L ^ true)));
            String var9 = rD.C(var1, var6, var2, var7, this.e, var8);
            mc var10 = new mvar10.a = var2;
            var10.b = var7;
            var10.c = var6;
            var10.d = this.e;
            var10.e = var8;
            var10.f = var3.h(var9);
            var11 = this.a.h(var1, var2, var10);
            if (var8 != null) {
               var14 = 1376141173;
               var14 = vC.b(var14, 658968068);
            } else {
               var14 = -1979297444;
               var14 = vC.a(var14, -1377485182);
            }
            break;
         case 957386945:
            gZ.h((boolean)((int)-130571642L ^ true));
            return null;
      }

      while (true) {
         switch (var14) {
            case -220814108:
               eX var12 = new eX(var3.f(), this.d.d(), var2, null, var4, var7);
               a var13 = this.b.b(var11, var12);
               return new jq(var11.a, var13, var2);
            case -220814107:
            default:
               dk.h((boolean)(1));
               var14 = -1445429953
                  - (1303274509)
                  - (1710769609)
                  + -56307333;
               break;
            case -220814106:
               lN.a();
               var14 = -472394338 * (808475173)
                  ^ -1798597249
                  ^ 589932010;
         }
      }
   }

}
