package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Objects;

public final class sB extends Command {
   private final Modules a;
   private final hQ b;
public sB(Modules var1, hQ var2) {
      super("bind", "Binds a module to the next key or mouse button you press. Escape removes the bind.");
      this.a = Objects.requireNonNull(var1, "modules");
      this.b = Objects.requireNonNull(var2, "keybinds");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(argument("module", new lA(this.a)).executes(var1x -> {
         Module var2 = lA.a(var1x);
         this.b.d(var2);
         String var10001 = "Press a key or mouse button to bind %s. Escape removes the bind.";
         Object[] var10002 = new Object[1];
         var10002[0] = var2.title;
         this.info(var10001, var10002);
         return 1;
      }));
   }

}
