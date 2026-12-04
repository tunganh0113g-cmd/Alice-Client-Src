package com.nnpg.aliceclient.access.b;

public interface sl {
   void start(jW var1);

   void stop();

   static sl of(final rx var0) {
      return new sl() {
         @Override
         public void start(jW var1) {
            var0.f(var1);
         }

         @Override
         public void stop() {
            var0.g();
         }
      };
   }
}
