package com.nnpg.aliceclient.bridge.builtin;

import com.nnpg.aliceclient.utils.ReportOnce;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
public final class InventoryTweaksBridge {
   private static volatile InventoryTweaksBridge.Hooks hooks;
private InventoryTweaksBridge() {
   }

   public static void install(InventoryTweaksBridge.Hooks var0) {
      hooks = var0;
   }

   public static void uninstall(InventoryTweaksBridge.Hooks var0) {
      if (hooks == var0) {
         hooks = null;
      }
   }

   public static boolean blockDrop(ItemStack var0) {
      InventoryTweaksBridge.Hooks var1 = hooks;
      return var1 != null && var0 != null && !var0.isEmpty() && var1.blockDrop(var0);
   }

   public static boolean blockClick(int var0, SlotActionType var1, ItemStack var2, ItemStack var3) {
      if (hooks == null) {
         return false;
      } else {
         return var0 == -999 ? blockDrop(var3) : var1 == SlotActionType.THROW && blockDrop(var2);
      }
   }

   public static boolean blockFrame(Entity var0, ItemStack var1) {
      InventoryTweaksBridge.Hooks var2 = hooks;
      return var2 != null && var2.blockFrame(var0, var1);
   }

   public static void addButtons(HandledScreen<?> var0, int var1, int var2, InventoryTweaksBridge.ButtonSink var3) {
      InventoryTweaksBridge.Hooks var4 = hooks;
      if (var4 != null) {
         try {
            var4.addButtons(var0, var1, var2, var3);
         } catch (RuntimeException var6) {
            ReportOnce.report("inventory-tweaks buttons", var6);
         }
      }
   }

   public static boolean shiftDragMove() {
      InventoryTweaksBridge.Hooks var0 = hooks;
      return var0 != null && var0.shiftDragMove();
   }

   public static boolean uncapBundleScroll() {
      InventoryTweaksBridge.Hooks var0 = hooks;
      return var0 != null && var0.uncapBundleScroll();
   }

public interface ButtonSink {
      void add(String var1, int var2, int var3, int var4, int var5, Runnable var6);
   }

   public interface Hooks {
      boolean blockDrop(ItemStack var1);

      boolean blockFrame(Entity var1, ItemStack var2);

      void addButtons(HandledScreen<?> var1, int var2, int var3, InventoryTweaksBridge.ButtonSink var4);

      boolean shiftDragMove();

      boolean uncapBundleScroll();
   }
}
