package com.nnpg.aliceclient.core.event;

public abstract class Cancellable {
   private boolean cancelled;

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   public void cancel() {
      this.cancelled = true;
   }
}
