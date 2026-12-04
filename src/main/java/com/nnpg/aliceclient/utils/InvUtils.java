package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.mixins.ClientPlayerInteractionManagerAccessor;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public final class InvUtils {
   private static final InvUtils.Hotbar PLAYER_HOTBAR = new InvUtils.PlayerHotbar();
   private static final InvUtils.HotbarSwap HOTBAR_SWAP = new InvUtils.HotbarSwap();

   private InvUtils() {
   }

   public static FindItemResult find(Item... var0) {
      return find(var1 -> isOneOf(var1, var0));
   }

   public static FindItemResult find(Predicate<ItemStack> var0) {
      PlayerInventory var1 = inventory();
      return var1 == null ? FindItemResult.NOT_FOUND : pp$5e1649ef$search(var1::getStack, 0, var1.size() - 1, var0);
   }

   public static FindItemResult find(Predicate<ItemStack> var0, int var1, int var2) {
      PlayerInventory var3 = inventory();
      return var3 == null ? FindItemResult.NOT_FOUND : pp$5e1649ef$search(var3::getStack, var1, var2, var0);
   }

   public static FindItemResult findInHotbar(Item... var0) {
      return findInHotbar(var1 -> isOneOf(var1, var0));
   }

   public static FindItemResult findInHotbar(Predicate<ItemStack> var0) {
      PlayerInventory var1 = inventory();
      return var1 == null ? FindItemResult.NOT_FOUND : pp$5e1649ef$searchHotbar(var1::getStack, var1.getSelectedSlot(), var0);
   }

   public static FindItemResult findFastestTool(BlockState var0) {
      PlayerInventory var1 = inventory();
      return var1 == null ? FindItemResult.NOT_FOUND : pp$5e1649ef$searchFastestTool(var1::getStack, var0);
   }

   public static boolean swap(int var0, boolean var1) {
      return HOTBAR_SWAP.pp$5e1649ef$swap(PLAYER_HOTBAR, var0, var1);
   }

   public static boolean swapBack() {
      return HOTBAR_SWAP.pp$5e1649ef$swapBack(PLAYER_HOTBAR);
   }

   public static InvUtils.Action move() {
      return new InvUtils.Action(SlotActionType.PICKUP, true, 0);
   }

   public static InvUtils.Action click() {
      return new InvUtils.Action(SlotActionType.PICKUP, false, 0);
   }

   public static InvUtils.Action quickSwap() {
      return new InvUtils.Action(SlotActionType.SWAP, false, 0);
   }

   public static InvUtils.Action shiftClick() {
      return new InvUtils.Action(SlotActionType.QUICK_MOVE, false, 0);
   }

   public static InvUtils.Action drop() {
      return new InvUtils.Action(SlotActionType.THROW, false, 1);
   }

   public static InvUtils.Action dropOne() {
      return new InvUtils.Action(SlotActionType.THROW, false, 0);
   }

   public static FindItemResult pp$5e1649ef$search(IntFunction<ItemStack> var0, int var1, int var2, Predicate<ItemStack> var3) {
      int var4 = -1;
      int var5 = 0;

      for (int var6 = var1; var6 <= var2; var6++) {
         ItemStack var7 = (ItemStack)var0.apply(var6);
         if (var3.test(var7)) {
            if (var4 == -1) {
               var4 = var6;
            }

            var5 += var7.getCount();
         }
      }

      return var4 == -1 ? FindItemResult.NOT_FOUND : new FindItemResult(var4, var5);
   }

   public static FindItemResult pp$5e1649ef$searchHotbar(IntFunction<ItemStack> var0, int var1, Predicate<ItemStack> var2) {
      ItemStack var3 = (ItemStack)var0.apply(40);
      if (var2.test(var3)) {
         return new FindItemResult(40, var3.getCount());
      }

      if (SlotUtils.isHotbar(var1)) {
         ItemStack var4 = (ItemStack)var0.apply(var1);
         if (var2.test(var4)) {
            return new FindItemResult(var1, var4.getCount());
         }
      }

      return pp$5e1649ef$search(var0, 0, 8, var2);
   }

   public static FindItemResult pp$5e1649ef$searchFastestTool(IntFunction<ItemStack> var0, BlockState var1) {
      return pp$5e1649ef$searchFastestTool(var0, var1x -> var1x.isSuitableFor(var1), var1x -> var1x.getMiningSpeedMultiplier(var1));
   }

   public static FindItemResult pp$5e1649ef$searchFastestTool(IntFunction<ItemStack> var0, Predicate<ItemStack> var1, ToDoubleFunction<ItemStack> var2) {
      double var3 = 1.0;
      int var5 = -1;

      for (int var6 = 0; var6 <= 8; var6++) {
         ItemStack var7 = (ItemStack)var0.apply(var6);
         if (var1.test(var7)) {
            double var8 = var2.applyAsDouble(var7);
            if (var8 > var3) {
               var3 = var8;
               var5 = var6;
            }
         }
      }

      return var5 == -1 ? FindItemResult.NOT_FOUND : new FindItemResult(var5, 1);
   }

   private static ClientPlayerEntity player() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 == null ? null : var0.player;
   }

   private static PlayerInventory inventory() {
      ClientPlayerEntity var0 = player();
      return var0 == null ? null : var0.getInventory();
   }

   private static boolean isOneOf(ItemStack var0, Item... var1) {
      for (Item var5 : var1) {
         if (var0.isOf(var5)) {
            return true;
         }
      }

      return false;
   }

   public static final class Action {
      private final SlotActionType type;
      private final boolean twoClicks;
      private final int button;
      private int from = -1;
      private int to = -1;

      private Action(SlotActionType var1, boolean var2, int var3) {
         this.type = var1;
         this.twoClicks = var2;
         this.button = var3;
      }

      public InvUtils.Action fromId(int var1) {
         this.from = var1;
         return this;
      }

      public InvUtils.Action from(int var1) {
         return this.fromId(SlotUtils.indexToId(var1));
      }

      public InvUtils.Action fromHotbar(int var1) {
         return this.from(0 + var1);
      }

      public InvUtils.Action fromOffhand() {
         return this.from(40);
      }

      public InvUtils.Action fromMain(int var1) {
         return this.from(9 + var1);
      }

      public void toId(int var1) {
         this.to = var1;
         this.run();
      }

      public void to(int var1) {
         this.toId(SlotUtils.indexToId(var1));
      }

      public void toHotbar(int var1) {
         this.to(0 + var1);
      }

      public void toOffhand() {
         this.to(40);
      }

      public void toMain(int var1) {
         this.to(9 + var1);
      }

      public void slotId(int var1) {
         this.from = var1;
         this.to = var1;
         this.run();
      }

      public void slot(int var1) {
         this.slotId(SlotUtils.indexToId(var1));
      }

      public void slotHotbar(int var1) {
         this.slot(0 + var1);
      }

      public void slotOffhand() {
         this.slot(40);
      }

      public void slotMain(int var1) {
         this.slot(9 + var1);
      }

      private void run() {
         int var1 = this.from;
         int var2 = this.to;
         this.from = -1;
         this.to = -1;
         if (var1 != -1 && var2 != -1) {
            MinecraftClient var3 = MinecraftClient.getInstance();
            if (var3 != null && var3.player != null && var3.interactionManager != null) {
               ScreenHandler var4 = var3.player.currentScreenHandler;
               boolean var5 = var4.getCursorStack().isEmpty();
               if (this.type == SlotActionType.SWAP) {
                  sendClick(var3, var2, var1, SlotActionType.SWAP);
               } else {
                  sendClick(var3, var1, this.button, this.type);
                  if (this.twoClicks) {
                     sendClick(var3, var2, this.button, this.type);
                  }

                  if (this.twoClicks && var5 && !var4.getCursorStack().isEmpty()) {
                     new InvUtils.Action(SlotActionType.PICKUP, false, 0).slotId(var1);
                  }
               }
            }
         }
      }

      private static void sendClick(MinecraftClient var0, int var1, int var2, SlotActionType var3) {
         var0.interactionManager.clickSlot(var0.player.currentScreenHandler.syncId, var1, var2, var3, var0.player);
      }
   }

   public interface Hotbar {
      boolean present();

      int selected();

      void select(int var1);
   }

   public static final class HotbarSwap {
      private int remembered = -1;

      public boolean pp$5e1649ef$swap(InvUtils.Hotbar var1, int var2, boolean var3) {
         if (!var1.present()) {
            return false;
         }

         if (var2 == 40) {
            return true;
         }

         if (!SlotUtils.isHotbar(var2)) {
            return false;
         }

         if (!var3) {
            this.remembered = -1;
         } else if (this.remembered == -1) {
            this.remembered = var1.selected();
         }

         var1.select(var2);
         return true;
      }

      public boolean pp$5e1649ef$swapBack(InvUtils.Hotbar var1) {
         int var2 = this.remembered;
         this.remembered = -1;
         return var2 != -1 && var1.present() && this.pp$5e1649ef$swap(var1, var2, false);
      }

      public int pp$5e1649ef$remembered() {
         return this.remembered;
      }
   }

   private static final class PlayerHotbar implements InvUtils.Hotbar {
      @Override
      public boolean present() {
         return InvUtils.player() != null;
      }

      @Override
      public int selected() {
         return InvUtils.player().getInventory().getSelectedSlot();
      }

      @Override
      public void select(int var1) {
         InvUtils.player().getInventory().setSelectedSlot(var1);
         if (MinecraftClient.getInstance().interactionManager instanceof ClientPlayerInteractionManagerAccessor var2) {
            var2.aliceclient$syncSelectedSlot();
         }
      }
   }
}
