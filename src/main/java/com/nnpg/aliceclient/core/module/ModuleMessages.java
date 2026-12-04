package com.nnpg.aliceclient.core.module;

import net.minecraft.text.Text;
@FunctionalInterface
public interface ModuleMessages {
   void send(Module var1, ModuleMessages.Level var2, Text var3);

   enum Level {
      INFO,
      WARNING,
      ERROR;

}
}
