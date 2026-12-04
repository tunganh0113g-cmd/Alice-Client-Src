package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public final class er {
   private er() {
   }

   public static CommandSyntaxException a(String var0) {
      return new SimpleCommandExceptionType(new LiteralMessage(String.valueOf(var0))).create();
   }
}
