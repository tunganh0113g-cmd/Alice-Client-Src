package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.utils.ChatUtils;

public final class gY extends Command {
   private static final String a;
public gY() {
      super("say", "Sends the rest of the line to chat as you, even if it starts with the prefix.");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(argument("message", StringArgumentType.greedyString()).executes(var0 -> {
         requireWorld();
         ChatUtils.sendPlayerMsg((String)var0.getArgument("message", String.class));
         return 1;
      }));
   }

   static {
      String[] var10000 = new String[1];
      _u("߇ܕߗзܜڀ\u07bc\u05f7", var10000, 0, 1, -2056966466);
      _s = var10000;
      a = _s[0];
}

}
