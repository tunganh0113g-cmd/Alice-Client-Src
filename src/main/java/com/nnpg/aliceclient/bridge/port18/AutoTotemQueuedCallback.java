package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.Objects;
import java.util.function.Consumer;
public final class AutoTotemQueuedCallback {
private AutoTotemQueuedCallback() {
   }

   public static <T> Runnable wrap(AttachmentScope.Reference<Consumer<T>> var0, T var1) {
      Objects.requireNonNull(var0, "callback");
      return () -> {
         Consumer var2 = (Consumer)var0.get();
         if (var2 != null) {
            var2.accept(var1);
         }
      };
   }

public static final class Generation {
      private volatile long popIncomingNanos;

      public long popIncomingNanos() {
         return this.popIncomingNanos;
      }

      public void setPopIncomingNanos(long var1) {
         this.popIncomingNanos = var1;
      }
   }
}
