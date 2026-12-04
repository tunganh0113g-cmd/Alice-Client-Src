package com.nnpg.aliceclient.access.b;

public interface gi {
   default void onHeaders(long var1) {
   }

   default void onBytes(long var1) {
   }

   default void onComplete() {
   }

   default void onFailure(String var1) {
   }

   static gi noop() {
      return rD.a;
   }
}
