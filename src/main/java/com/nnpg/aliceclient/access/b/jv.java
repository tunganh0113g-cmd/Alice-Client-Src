package com.nnpg.aliceclient.access.b;

import java.security.GeneralSecurityException;
import java.util.function.BooleanSupplier;

@FunctionalInterface
public interface jv {
   jq run(String var1, hs var2, BooleanSupplier var3) throws lS, GeneralSecurityException, InterruptedException;

   default qM installationKey() {
      return null;
   }

   static jv of(final st var0) {
      return new jv() {
         @Override
         public jq run(String var1, hs var2, BooleanSupplier var3) throws lS, GeneralSecurityException, InterruptedException {
            return var0.b(var1, var2, var3);
         }

         @Override
         public qM installationKey() {
            return var0.a();
         }
      };
   }
}
