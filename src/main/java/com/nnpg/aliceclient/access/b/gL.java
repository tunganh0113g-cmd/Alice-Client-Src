package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.command.builtin.SettingCommand;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Collection;
import java.util.function.Supplier;

public final class gL {
   private gL() {
   }

   public static void a(Commands var0, Modules var1, hQ var2, Friends var3, Supplier<? extends Collection<jd>> var4) {
      var0.add(new oc(var1));
      var0.add(new sB(var1, var2));
      var0.add(new eW(var1));
      var0.add(new fo(var1));
      var0.add(new SettingCommand(var1));
      var0.add(new aN(var1));
      var0.add(new am(var3, var4));
      var0.add(new gY());
      var0.add(new qS());
      var0.add(new cY());
      var0.add(new aF());
      var0.add(new gu());
      var0.add(new dn());
      var0.add(new dB(an::a));
      var0.add(new aM(rK::a, var2));
      var0.add(new su());
      var0.add(new gw(var0));
   }
}
