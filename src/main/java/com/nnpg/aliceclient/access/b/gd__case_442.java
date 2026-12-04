package com.nnpg.aliceclient.access.b;

import java.io.IOException;
import java.util.Optional;

public interface gd {
   Optional<gE> load() throws IOException;

   void save(gE var1) throws IOException;

   static gd of(final od var0) {
      return new gd() {
         @Override
         public Optional<gE> load() throws IOException {
            return var0.a();
         }

         @Override
         public void save(gE var1) throws IOException {
            var0.b(var1);
         }
      };
   }
}
