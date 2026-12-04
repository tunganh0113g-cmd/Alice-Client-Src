package com.nnpg.aliceclient.core.setting;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface PickableSet<T> {
   List<T> choices();

   List<T> chosen();

   boolean isChosen(T var1);

   void toggle(T var1);

   String nameOf(T var1);

   default ItemStack iconOf(T var1) {
      return ItemStack.EMPTY;
   }
}
