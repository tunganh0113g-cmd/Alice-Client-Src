package com.nnpg.aliceclient.core.event.events;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;

public final class ArmRenderEvent {
   private static final ArmRenderEvent INSTANCE = new ArmRenderEvent();
   public Hand hand;
   public MatrixStack matrix;

   private ArmRenderEvent() {
   }

   public static ArmRenderEvent get(Hand var0, MatrixStack var1) {
      INSTANCE.hand = var0;
      INSTANCE.matrix = var1;
      return INSTANCE;
   }
}
