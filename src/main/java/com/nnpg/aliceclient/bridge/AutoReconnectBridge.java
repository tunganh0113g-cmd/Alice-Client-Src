package com.nnpg.aliceclient.bridge;

import java.util.function.Consumer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public final class AutoReconnectBridge {
   private static volatile AutoReconnectBridge.Owner module;
   private static volatile AutoReconnectBridge.ServerTarget last;

   private AutoReconnectBridge() {
   }

   public static synchronized void install(AutoReconnectBridge.Owner var0) {
      if (var0 != null) {
         module = var0;
      }
   }

   public static synchronized void uninstall(AutoReconnectBridge.Owner var0) {
      if (module == var0) {
         module = null;
      }
   }

   public static void remember(ServerAddress var0, ServerInfo var1) {
      if (var0 != null && var1 != null) {
         last = new AutoReconnectBridge.ServerTarget(var0, var1);
      }
   }

   public static AutoReconnectBridge.ServerTarget lastServer() {
      return last;
   }

   public static boolean showButtons() {
      AutoReconnectBridge.Owner var0 = module;
      return var0 != null && last != null && var0.showButtons();
   }

   public static void screenShown(Screen var0, Consumer<String> var1) {
      AutoReconnectBridge.Owner var2 = module;
      if (var2 != null && var0 != null && var1 != null) {
         var2.screenShown(var0, var1);
      }
   }

   public static void reconnect() {
      AutoReconnectBridge.Owner var0 = module;
      if (var0 != null) {
         var0.reconnectNow();
      }
   }

   public static void toggle() {
      AutoReconnectBridge.Owner var0 = module;
      if (var0 != null) {
         var0.toggleFromScreen();
      }
   }

   public interface Owner {
      boolean isActive();

      void toggle();

      void disable();

      boolean showButtons();

      void screenShown(Screen var1, Consumer<String> var2);

      void toggleFromScreen();

      void reconnectNow();
   }

   public record ServerTarget(ServerAddress address, ServerInfo info) {
   }
}
