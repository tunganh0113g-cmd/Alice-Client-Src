package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.command.CommandResult;

public interface jt {
   String prefix();

   CommandResult command(String var1);

   void chat(String var1);

   void fail(String var1);
}
