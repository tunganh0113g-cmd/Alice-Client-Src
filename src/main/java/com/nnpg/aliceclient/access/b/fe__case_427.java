package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.ModuleGate;
import com.nnpg.aliceclient.core.module.Modules;

public interface fe {
   void installGate(ModuleGate var1);

   void suspend();

   void revoke();

   static fe real() {
      return new fe() {
         @Override
         public void installGate(ModuleGate var1) {
            Modules.installGate(var1);
         }

         @Override
         public void suspend() {
            Modules.get().suspend();
         }

         @Override
         public void revoke() {
            Modules.get().revoke();
         }
      };
   }
}
