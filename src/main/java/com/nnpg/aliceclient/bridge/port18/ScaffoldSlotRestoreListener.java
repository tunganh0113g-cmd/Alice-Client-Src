package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.Objects;
import java.util.function.Consumer;
public final class ScaffoldSlotRestoreListener implements IListener {
   private final AttachmentScope.Reference<Module> owner;
   private volatile boolean valid = true;
public ScaffoldSlotRestoreListener(AttachmentScope.Reference<Module> var1) {
      this.owner = Objects.requireNonNull(var1, "owner");
   }

   public void subscribe(Consumer<IListener> var1, Consumer<IListener> var2) {
      try {
         var1.accept(this);
      } catch (RuntimeException | Error var6) {
         this.invalidate();

         try {
            var2.accept(this);
         } catch (RuntimeException | Error var5) {
            if (var6 != var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }
   }

   public void invalidate() {
      this.valid = false;
   }

   public void unsubscribe(Consumer<IListener> var1) {
      this.invalidate();
      var1.accept(this);
   }

   @Override
   public void call(Object var1) {
      if (this.valid) {
         Module var2 = this.owner.get();
         if (this.valid && var2 instanceof ScaffoldSlotRestoreListener.Callback var3) {
            var3.restoreScaffoldSlot(this);
         }
      }
   }

   @Override
   public Class<?> getTarget() {
      return TickEvent.Pre.class;
   }

   @Override
   public int getPriority() {
      return 0;
   }

public interface Callback {
      void restoreScaffoldSlot(ScaffoldSlotRestoreListener var1);
   }
}
