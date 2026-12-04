package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.mixins.ChatHudAccessor;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public final class ChatUtils {
   private static final String PREFIX = "[ALICE] ";
   private static final Formatting PREFIX_COLOR = Formatting.LIGHT_PURPLE;
   private static final Formatting DEFAULT_TITLE_COLOR = Formatting.AQUA;
   private static final Formatting DEFAULT_MESSAGE_COLOR = Formatting.GRAY;
   private static final Map<Integer, MessageSignatureData> LAST_BY_ID = new ConcurrentHashMap<>();
   private static final AtomicLong SIGNATURE_COUNTER = new AtomicLong();
private ChatUtils() {
   }

   public static void info(String var0, Object... var1) {
      post(0, null, null, Formatting.GRAY, pp$5e1649ef$format(var0, var1), ChatUtils.Level.INFO);
   }

   public static void warning(String var0, Object... var1) {
      post(0, null, null, Formatting.YELLOW, pp$5e1649ef$format(var0, var1), ChatUtils.Level.WARNING);
   }

   public static void error(String var0, Object... var1) {
      post(0, null, null, Formatting.RED, pp$5e1649ef$format(var0, var1), ChatUtils.Level.ERROR);
   }

   public static void sendMsg(int var0, String var1, Formatting var2, String var3, Formatting var4) {
      post(var0, var1, var2, var4, var3, ChatUtils.Level.INFO);
   }

   public static void sendPlayerMsg(String var0) {
      sendPlayerMsg(var0, true);
   }

   public static void sendPlayerMsg(String var0, boolean var1) {
      if (var0 != null) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.player != null && var2.inGameHud != null) {
            var2.execute(() -> sendAsPlayer(var2, var0, var1));
         } else {
            AliceClient.LOG.warn("Chat input not sent: no player in a world");
         }
      }
   }

   public static String pp$5e1649ef$format(String var0, Object... var1) {
      if (var0 == null) {
         return "null";
      }

      if (var1 != null && var1.length != 0) {
         try {
            return String.format(Locale.ROOT, var0, var1);
         } catch (IllegalFormatException var8) {
            StringBuilder var3 = new StringBuilder(var0);

            for (Object var7 : var1) {
               var3.append(' ').append(var7);
            }

            return var3.toString();
         }
      } else {
         return var0;
      }
   }

   public static MutableText pp$5e1649ef$buildLine(String var0, Formatting var1, Formatting var2, String var3) {
      MutableText var4 = Text.literal("[ALICE] ").formatted(PREFIX_COLOR);
      if (var0 != null && !var0.isEmpty()) {
         Formatting var5 = var1 == null ? DEFAULT_TITLE_COLOR : var1;
         var4.append(Text.literal("[" + var0 + "] ").formatted(var5));
      }

      Formatting var6 = var2 == null ? DEFAULT_MESSAGE_COLOR : var2;
      return var4.append(Text.literal(String.valueOf(var3)).formatted(var6));
   }

   private static void post(int var0, String var1, Formatting var2, Formatting var3, String var4, ChatUtils.Level var5) {
      String var6 = String.valueOf(var4);
      MinecraftClient var7 = MinecraftClient.getInstance();
      if (var7 != null && var7.player != null && var7.inGameHud != null) {
         MutableText var8 = pp$5e1649ef$buildLine(var1, var2, var3, var6);
         var7.execute(() -> show(var7, var0, var8, var5, var1, var6));
      } else {
         log(var5, var1, var6);
      }
   }

   private static void show(MinecraftClient var0, int var1, Text var2, ChatUtils.Level var3, String var4, String var5) {
      if (var0.inGameHud == null) {
         log(var3, var4, var5);
      } else {
         ChatHud var6 = var0.inGameHud.getChatHud();
         if (var1 == 0) {
            var6.addMessage(var2);
         } else {
            MessageSignatureData var7 = nextSignature();
            MessageSignatureData var8 = LAST_BY_ID.put(var1, var7);
            if (var8 != null && var6 instanceof ChatHudAccessor var9 && var9.aliceclient$messages().removeIf(var1x -> var8.equals(var1x.signature()))) {
               var9.aliceclient$refresh();
            }

            var6.addMessage(var2, var7, MessageIndicator.system());
         }
      }
   }

   private static void sendAsPlayer(MinecraftClient var0, String var1, boolean var2) {
      ClientPlayNetworkHandler var3 = var0.getNetworkHandler();
      if (var0.player != null && var0.inGameHud != null && var3 != null) {
         if (var2) {
            var0.inGameHud.getChatHud().addToMessageHistory(var1);
         }

         if (var1.startsWith("/")) {
            var3.sendChatCommand(var1.substring(1));
         } else {
            var3.sendChatMessage(var1);
         }
      } else {
         AliceClient.LOG.warn("Chat input not sent: no player in a world");
      }
   }

   private static void log(ChatUtils.Level var0, String var1, String var2) {
      String var3 = var1 != null && !var1.isEmpty() ? var1 : "ALICE";
      switch (var0) {
         case INFO:
            AliceClient.LOG.info("[{}] {}", var3, var2);
            break;
         case WARNING:
            AliceClient.LOG.warn("[{}] {}", var3, var2);
            break;
         case ERROR:
            AliceClient.LOG.error("[{}] {}", var3, var2);
      }
   }

   private static MessageSignatureData nextSignature() {
      long var0 = SIGNATURE_COUNTER.incrementAndGet();
      byte[] var2 = new byte[256];

      for (int var3 = 0; var3 < 8; var3++) {
         var2[var3] = (byte)(var0 >>> 8 * var3);
      }

      return new MessageSignatureData(var2);
   }

private enum Level {
      INFO,
      WARNING,
      ERROR;

      @GeneratedField
      private static String[] lyAViLBj4mqJ4zvn = new String[3];

      static {
         p91Vavxn3KR1LYiV();
      }

      @GeneratedMethod
      private static String _gyOJYa6AEywF1TV/* $VF was: 6gyOJYa6AEywF1TV */(char[] var0, long var1, int var3) {
         int var4 = 949164131 ^ var3;

         for (int var5 = 0; var5 < var0.length; var5++) {
            int var7 = var4 ^ (int)var1 ^ ~var5;
            int var8 = var7 ^ var3 - var5 * var0.length;
            var4 = -var8 * var3 | var5;
            var0[var5] = (char)(var0[var5] ^ var4);
            int var6 = var5 & 0xFF;
            var3 = var3 << var6 | var3 >>> -var6;
            var1 ^= var6;
         }

         return new String(var0);
      }

      @GeneratedMethod
      private static void p91Vavxn3KR1LYiV() {
         lyAViLBj4mqJ4zvn[0] = _gyOJYa6AEywF1TV/* $VF was: 6gyOJYa6AEywF1TV */(new char[]{'ネ', '\ue114', '쉜', '䟝', '薽', '䌳', '㱡'}, 20522L, -518547703);
         lyAViLBj4mqJ4zvn[1] = _gyOJYa6AEywF1TV/* $VF was: 6gyOJYa6AEywF1TV */(new char[]{'꒷', '\uf56d', '橔', 'ߴ'}, 39567L, 1215447862);
         lyAViLBj4mqJ4zvn[2] = _gyOJYa6AEywF1TV/* $VF was: 6gyOJYa6AEywF1TV */(new char[]{'魽', '\uda99', '暜', '筨', '\udc15'}, 96536L, 645465074);
      }
   }
}
