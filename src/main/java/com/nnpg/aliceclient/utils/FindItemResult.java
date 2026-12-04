package com.nnpg.aliceclient.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;

public record FindItemResult(int slot, int count) {
   public static final FindItemResult NOT_FOUND = new FindItemResult(-1, 0);

   public boolean found() {
      return this.slot != -1;
   }

   public boolean isHotbar() {
      return SlotUtils.isHotbar(this.slot);
   }

   public boolean isMain() {
      return SlotUtils.isMain(this.slot);
   }

   public boolean isArmor() {
      return SlotUtils.isArmor(this.slot);
   }

   public boolean isOffhand() {
      return this.getHand() == Hand.OFF_HAND;
   }

   public boolean isMainHand() {
      return this.getHand() == Hand.MAIN_HAND;
   }

   public Hand getHand() {
      if (this.slot == 40) {
         return Hand.OFF_HAND;
      } else {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null) {
            return this.slot == var1.player.getInventory().getSelectedSlot() ? Hand.MAIN_HAND : null;
         } else {
            return null;
         }
      }
   }
}
