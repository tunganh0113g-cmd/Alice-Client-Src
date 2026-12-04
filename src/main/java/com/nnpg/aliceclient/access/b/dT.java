package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.ModuleAction;
import com.nnpg.aliceclient.core.setting.Setting;
import java.util.List;

public final class dT {
private dT() {
   }

   public static List<ModuleAction> a(Setting<String> var0, Setting<Boolean> var1, Setting<Integer> var2, Setting<Boolean> var3) {
      return List.of(
         new ModuleAction("Spawn", () -> gQ.a(new dX((String)var0.get(), (Boolean)var1.get(), (Integer)var2.get(), (Boolean)var3.get())), dT::b, "T\u1ea1o m\u1ed9t fake t\u1ea1i v\u1ecb tr\u00ed c\u1ee7a b\u1ea1n v\u1edbi c\u00e1c setting hi\u1ec7n t\u1ea1i."),
         new ModuleAction("Remove Last", gQ::e, dT::b, "Xo\u00e1 fake spawn g\u1ea7n nh\u1ea5t."),
         new ModuleAction("Clear All", gQ::f, dT::b, "Xo\u00e1 m\u1ecdi fake.")
      );
   }

   private static String b() {
      return gQ.g() + " fake";
   }

}
