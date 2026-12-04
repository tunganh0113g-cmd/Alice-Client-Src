package com.nnpg.aliceclient.core.event.events;

public final class SafeWalkClipAtLedgeEvent {
   private static final SafeWalkClipAtLedgeEvent INSTANCE = new SafeWalkClipAtLedgeEvent();
   private boolean preMove;
   private boolean set;
   private boolean clip;

   private SafeWalkClipAtLedgeEvent() {
   }

   public static SafeWalkClipAtLedgeEvent get(boolean var0) {
      INSTANCE.preMove = var0;
      INSTANCE.set = false;
      INSTANCE.clip = false;
      return INSTANCE;
   }

   public boolean preMove() {
      return this.preMove;
   }

   public void set(boolean var1) {
      this.set = true;
      this.clip = var1;
   }

   public boolean isSet() {
      return this.set;
   }

   public boolean clip() {
      return this.clip;
   }
}
