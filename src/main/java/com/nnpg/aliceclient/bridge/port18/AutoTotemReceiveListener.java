package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.Objects;
import java.util.function.Consumer;
public final class AutoTotemReceiveListener implements IListener {
   private final AttachmentScope.Reference<Consumer<PacketEvent.Receive>> callback;
   private final String name;
   private final int priority;
public AutoTotemReceiveListener(AttachmentScope.Reference<Consumer<PacketEvent.Receive>> var1, String var2, int var3) {
      this.callback = Objects.requireNonNull(var1, "callback");
      this.name = Objects.requireNonNull(var2, "name");
      this.priority = var3;
   }

   @Override
   public Class<?> getTarget() {
      return PacketEvent.Receive.class;
   }

   @Override
   public int getPriority() {
      return this.priority;
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public void call(Object var1) {
      Consumer var2 = this.callback.get();
      if (var2 != null) {
         var2.accept((PacketEvent.Receive)var1);
      }
   }

}
