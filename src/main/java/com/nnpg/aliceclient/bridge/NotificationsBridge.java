package com.nnpg.aliceclient.bridge;

public final class NotificationsBridge {
   private static volatile NotificationsBridge.Owner owner;

   private NotificationsBridge() {
   }

   public static synchronized void install(NotificationsBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(NotificationsBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static void push(String var0, String var1, int var2) {
      NotificationsBridge.Owner var3 = owner;
      if (var3 != null) {
         var3.pushToast(var0, var1, var2);
      }
   }

   public interface Owner {
      void pushToast(String var1, String var2, int var3);
   }
}
