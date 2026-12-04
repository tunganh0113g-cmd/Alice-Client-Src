package com.nnpg.aliceclient.core.event.events;

import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

public final class InteractItemEvent {
   private static final InteractItemEvent INSTANCE = new InteractItemEvent();
   public Hand hand;
   public ActionResult toReturn;

   private InteractItemEvent() {
   }

   public static InteractItemEvent get(Hand var0) {
      INSTANCE.hand = var0;
      INSTANCE.toReturn = null;
      return INSTANCE;
   }
}
