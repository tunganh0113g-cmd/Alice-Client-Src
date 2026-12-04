package com.nnpg.aliceclient.access.payload;

import com.nnpg.aliceclient.core.module.Module;
import java.util.List;

public interface PayloadEntrypoint {
   void prepare(PayloadRuntimeHost var1);

   default List<Module> createModules() {
      return List.of();
   }
}
