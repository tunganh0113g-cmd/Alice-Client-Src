package com.nnpg.aliceclient.bridge;

import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.OrderedText;
import net.minecraft.text.ClickEvent.Custom;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BetterChatBridge {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/BetterChat");
   private static final AtomicInteger FAILURES = new AtomicInteger();
   private static final String SEND_ANYWAY_PATH = "better_chat/send_anyway/";
   private static volatile BetterChatBridge.Owner owner;
   private static GameProfile sender;
   private static boolean bypass;
private BetterChatBridge() {
   }

   public static void install(BetterChatBridge.Owner var0) {
      owner = var0;
   }

   public static void clear(BetterChatBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static int modifyChatWidth(int var0) {
      BetterChatBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.modifyChatWidth(var0);
   }

   public static int chatLimit(int var0) {
      BetterChatBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.chatLimit(var0);
   }

   public static int chatInputLimit(int var0) {
      BetterChatBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.chatInputLimit(var0);
   }

   public static boolean keepHistory() {
      BetterChatBridge.Owner var0 = owner;
      return var0 != null && var0.keepHistory();
   }

   public static void beforeDraw(DrawContext var0, OrderedText var1, int var2, float var3) {
      BetterChatBridge.Owner var4 = owner;
      if (var4 != null) {
         try {
            var4.beforeDrawMessage(var0, var1, var2, var3);
         } catch (RuntimeException | LinkageError var6) {
            report("player heads", var6);
         }
      }
   }

   public static List<String> transformOutgoing(String var0) {
      BetterChatBridge.Owner var1 = owner;
      if (var1 == null) {
         return List.of(var0);
      }

      try {
         return var1.transformOutgoing(var0);
      } catch (RuntimeException | LinkageError var3) {
         report("outgoing chat", var3);
         return List.of(var0);
      }
   }

   public static boolean bypassing() {
      return bypass;
   }

   public static void sendUnfiltered(ClientPlayNetworkHandler var0, List<String> var1) {
      boolean var2 = bypass;
      bypass = true;

      try {
         for (String var4 : var1) {
            var0.sendChatMessage(var4);
         }
      } finally {
         bypass = var2;
      }
   }

   public static void beginChat(GameProfile var0) {
      sender = var0;
   }

   public static void endChat() {
      sender = null;
   }

   public static GameProfile currentSender() {
      return sender;
   }

   public static boolean handleCustomClick(Custom var0) {
      Identifier var1 = var0.id();
      if ("aliceclient".equals(var1.getNamespace()) && var1.getPath().startsWith("better_chat/send_anyway/")) {
         BetterChatBridge.Owner var2 = owner;
         if (var2 != null) {
            try {
               var2.sendHeld(var1.getPath().substring("better_chat/send_anyway/".length()));
            } catch (RuntimeException | LinkageError var4) {
               report("send anyway", var4);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static void report(String var0, Throwable var1) {
      if (FAILURES.getAndIncrement() == 0) {
         LOG.error("Better Chat failed in {}; vanilla is used instead", var0, var1);
      }
   }

   public static int failureCount() {
      return FAILURES.get();
   }

public interface Owner {
      int modifyChatWidth(int var1);

      int chatLimit(int var1);

      int chatInputLimit(int var1);

      boolean keepHistory();

      void beforeDrawMessage(DrawContext var1, OrderedText var2, int var3, float var4);

      List<String> transformOutgoing(String var1);

      void sendHeld(String var1);
   }
}
