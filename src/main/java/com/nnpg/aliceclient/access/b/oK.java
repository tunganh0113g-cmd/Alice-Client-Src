package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.command.CommandResult;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.utils.ChatUtils;
import net.minecraft.util.Formatting;

public final class oK implements jt {
   public static final oK INSTANCE = new oK();
private oK() {
   }

   @Override
   public String prefix() {
      return Commands.get().getPrefix();
   }

   @Override
   public CommandResult command(String var1) {
      return Commands.get().dispatch(var1);
   }

   @Override
   public void chat(String var1) {
      ChatUtils.sendPlayerMsg(var1);
   }

   @Override
   public void fail(String var1) {
      ChatUtils.sendMsg(0, "Macro", Formatting.RED, var1, Formatting.RED);
   }

}
