package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Objects;
import java.util.stream.Collectors;

public final class fo extends Command {
   private final Modules a;
public fo(Modules var1) {
      String var10001 = "modules";
      String var10002 = "Lists every module by category, with its on or off state.";
      String[] var10003 = new String[1];
      var10003[0] = "features";
      super(var10001, var10002, var10003);
      this.a = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.executes(var1x -> {
         String var10001 = "--- Modules (%d) ---";
         Object[] var10002 = new Object[1];
         var10002[0] = this.a.getCount();
         this.info(var10001, var10002);

         for (Category var3 : this.a.getCategories()) {
            String var4 = this.a.getGroup(var3).stream().map(var0 -> var0.title + (var0.isActive() ? " (on)" : " (off)")).collect(Collectors.joining(", "));
            if (!var4.isEmpty()) {
               var10001 = "%s: %s";
               var10002 = new Object[2];
               var10002[0] = var3.name;
               var10002[1] = var4;
               this.info(var10001, var10002);
            }
         }

         return 1;
      });
   }

}
