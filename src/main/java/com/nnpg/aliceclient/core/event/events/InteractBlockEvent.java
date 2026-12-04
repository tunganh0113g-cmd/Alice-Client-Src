package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public final class InteractBlockEvent extends Cancellable {
   private static final InteractBlockEvent INSTANCE = new InteractBlockEvent();
   public Hand hand;
   public BlockHitResult result;

   private InteractBlockEvent() {
   }

   public static InteractBlockEvent get(Hand var0, BlockHitResult var1) {
      INSTANCE.hand = var0;
      INSTANCE.result = var1;
      return INSTANCE;
   }
}
