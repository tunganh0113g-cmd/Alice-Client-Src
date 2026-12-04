package com.nnpg.aliceclient.bridge.builtin;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public final class FarmBridge {
   private static final Set<FarmBridge.Owner> OWNERS = new CopyOnWriteArraySet<>();

   private FarmBridge() {
   }

   public static void install(FarmBridge.Owner var0) {
      if (var0 != null) {
         OWNERS.add(var0);
      }
   }

   public static void uninstall(FarmBridge.Owner var0) {
      OWNERS.remove(var0);
   }

   public static boolean keepsBreaking() {
      for (FarmBridge.Owner var1 : OWNERS) {
         if (var1.holdsBreaking()) {
            return true;
         }
      }

      return false;
   }

   public interface Owner {
      boolean holdsBreaking();
   }
}
