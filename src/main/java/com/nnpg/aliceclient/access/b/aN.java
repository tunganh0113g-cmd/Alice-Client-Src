package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Objects;

public final class aN extends Command {
   private final Modules a;
public aN(Modules var1) {
      super("reset", "Puts a module's settings, or every module's settings, back to the defaults.");
      this.a = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)var1.then(literal("all").executes(var1x -> {
         for (Module var3 : this.a.getAll()) {
            var3.settings.reset();
         }

         int var4 = this.a.getCount();
         String var10001 = "Reset the settings of %d %s.";
         Object[] var10002 = new Object[2];
         var10002[0] = var4;
         var10002[1] = var4 == 1 ? "module" : "modules";
         this.info(var10001, var10002);
         return 1;
      }))).then(argument("module", new lA(this.a)).executes(var1x -> {
         Module var2 = lA.a(var1x);
         var2.settings.reset();
         String var10001 = "Reset the settings of %s.";
         Object[] var10002 = new Object[1];
         var10002[0] = var2.title;
         this.info(var10001, var10002);
         return 1;
      }));
   }

}
