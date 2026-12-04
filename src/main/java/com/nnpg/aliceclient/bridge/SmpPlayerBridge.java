package com.nnpg.aliceclient.bridge;

import java.util.function.BiFunction;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;

public final class SmpPlayerBridge {
   private static volatile SmpPlayerBridge.Hook<SmpPlayerBridge.Dummy> dummy;
   private static volatile SmpPlayerBridge.Hook<Supplier<SkinTextures>> skin;
   private static volatile SmpPlayerBridge.Hook<Supplier<Text>> name;
   private static volatile SmpPlayerBridge.Hook<BiFunction<Text, Boolean, Text>> media;

   private SmpPlayerBridge() {
   }

   public static synchronized void installDummy(Object var0, SmpPlayerBridge.Dummy var1) {
      if (var0 != null && var1 != null) {
         dummy = new SmpPlayerBridge.Hook<>(var0, var1);
      }
   }

   public static synchronized void uninstallDummy(Object var0) {
      if (dummy != null && dummy.owner() == var0) {
         dummy = null;
      }
   }

   public static synchronized void installSkin(Object var0, Supplier<SkinTextures> var1) {
      if (var0 != null && var1 != null) {
         skin = new SmpPlayerBridge.Hook<>(var0, var1);
      }
   }

   public static synchronized void uninstallSkin(Object var0) {
      if (skin != null && skin.owner() == var0) {
         skin = null;
      }
   }

   public static synchronized void installName(Object var0, Supplier<Text> var1) {
      if (var0 != null && var1 != null) {
         name = new SmpPlayerBridge.Hook<>(var0, var1);
      }
   }

   public static synchronized void uninstallName(Object var0) {
      if (name != null && name.owner() == var0) {
         name = null;
      }
   }

   public static synchronized void installMedia(Object var0, BiFunction<Text, Boolean, Text> var1) {
      if (var0 != null && var1 != null) {
         media = new SmpPlayerBridge.Hook<>(var0, var1);
      }
   }

   public static synchronized void uninstallMedia(Object var0) {
      if (media != null && media.owner() == var0) {
         media = null;
      }
   }

   private static SmpPlayerBridge.Dummy dummyFor(Entity var0) {
      SmpPlayerBridge.Hook var1 = dummy;
      return var0 != null && var1 != null && ((SmpPlayerBridge.Dummy)var1.handler()).entity() == var0 ? (SmpPlayerBridge.Dummy)var1.handler() : null;
   }

   public static boolean isDummy(Entity var0) {
      return dummyFor(var0) != null;
   }

   public static boolean attack(PlayerEntity var0, Entity var1) {
      SmpPlayerBridge.Dummy var2 = dummyFor(var1);
      if (var2 == null) {
         return false;
      }

      var2.attack(var0);
      return true;
   }

   public static SkinTextures ownSkin() {
      SmpPlayerBridge.Hook var0 = skin;
      return var0 == null ? null : (SkinTextures)((Supplier)var0.handler()).get();
   }

   public static SkinTextures skin(Entity var0) {
      SmpPlayerBridge.Dummy var1 = dummyFor(var0);
      if (var1 != null) {
         return var1.skin();
      } else {
         return var0 == MinecraftClient.getInstance().player ? ownSkin() : null;
      }
   }

   public static Boolean labelVisible(Entity var0, double var1) {
      SmpPlayerBridge.Dummy var3 = dummyFor(var0);
      if (var3 != null) {
         return var3.showNameplate() && var1 < 4096.0;
      }

      SmpPlayerBridge.Hook var4 = name;
      return var0 == MinecraftClient.getInstance().player && (media != null || var4 != null && ((Supplier)var4.handler()).get() != null) ? var1 < 4096.0 : null;
   }

   public static Text label(Entity var0, Text var1) {
      if (var1 == null) {
         return null;
      }

      SmpPlayerBridge.Dummy var2 = dummyFor(var0);
      if (var2 != null) {
         return var2.label(var1);
      }

      if (var0 != MinecraftClient.getInstance().player) {
         return var1;
      }

      SmpPlayerBridge.Hook var3 = name;
      Text var4 = var3 == null ? null : (Text)((Supplier)var3.handler()).get();
      Text var5 = var4 == null ? var1 : var4;
      SmpPlayerBridge.Hook var6 = media;
      return var6 == null ? var5 : (Text)((BiFunction)var6.handler()).apply(var5, var4 != null);
   }

   public interface Dummy {
      Entity entity();

      SkinTextures skin();

      boolean showNameplate();

      Text label(Text var1);

      void attack(PlayerEntity var1);
   }

   private record Hook<T>(Object owner, T handler) {
   }
}
