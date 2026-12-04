package com.nnpg.aliceclient.bridge;

import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
public final class AliceServerBridge {
   private static volatile AliceServerBridge.View view;
private AliceServerBridge() {
   }

   public static void install(AliceServerBridge.View var0) {
      view = var0;
   }

   public static void uninstall(AliceServerBridge.View var0) {
      if (view == var0) {
         view = null;
      }
   }

   public static boolean handleCommand(String var0) {
      if (var0 != null
         && var0.length() >= 5
         && var0.regionMatches(true, 0, "alice", 0, 5)
         && (var0.length() <= 5 || Character.isWhitespace(var0.charAt(5)))) {
         AliceServerBridge.View var1 = view;
         if (var1 != null) {
            var1.send(var0.substring(5).strip());
         } else {
            MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(Text.literal("[ALICE] Alice Server ch\u01b0a s\u1eb5n s\u00e0ng. Tin nh\u1eafn kh\u00f4ng \u0111\u01b0\u1ee3c g\u1eedi v\u00e0o server Minecraft."));
         }

         return true;
      } else {
         return false;
      }
   }

   public static Text nametag(UUID var0, Text var1) {
      AliceServerBridge.View var2 = view;
      return var2 != null && var1 != null ? var2.nametag(var0, var1) : var1;
   }

   public static Text chat(UUID var0, Text var1) {
      AliceServerBridge.View var2 = view;
      return var2 != null && var1 != null ? var2.chat(var0, var1) : var1;
   }

   public static int color(UUID var0, int var1) {
      AliceServerBridge.View var2 = view;
      return var2 == null ? var1 : var2.color(var0, var1);
   }

public interface View {
      void send(String var1);

      Text nametag(UUID var1, Text var2);

      Text chat(UUID var1, Text var2);

      int color(UUID var1, int var2);
   }
}
