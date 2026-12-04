package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.List;
import java.util.Objects;

public final class eW extends Command {
   private final Modules a;
public eW(Modules var1) {
      super("binds", "Lists the modules that have a keybind.");
      this.a = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.executes(var1x -> {
         List var2 = this.a.getAll().stream().filter(var0 -> var0.keybind.isSet()).toList();
         String var10001 = "--- Bound modules (%d) ---";
         Object[] var10002 = new Object[1];
         var10002[0] = var2.size();
         this.info(var10001, var10002);

         for (Module var4 : var2) {
            var10001 = "%s - %s";
            var10002 = new Object[2];
            var10002[0] = var4.title;
            var10002[1] = var4.keybind;
            this.info(var10001, var10002);
         }

         return 1;
      });
   }

}
