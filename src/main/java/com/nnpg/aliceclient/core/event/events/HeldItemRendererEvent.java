package com.nnpg.aliceclient.core.event.events;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;

public final class HeldItemRendererEvent {
   private static final HeldItemRendererEvent INSTANCE = new HeldItemRendererEvent();
   public Hand hand;
   public MatrixStack matrix;

   private HeldItemRendererEvent() {
   }

   public static HeldItemRendererEvent get(Hand var0, MatrixStack var1) {
      INSTANCE.hand = var0;
      INSTANCE.matrix = var1;
      return INSTANCE;
   }
}
