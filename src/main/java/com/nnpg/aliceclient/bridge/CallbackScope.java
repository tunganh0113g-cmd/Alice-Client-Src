package com.nnpg.aliceclient.bridge;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
public final class CallbackScope implements AutoCloseable {
   private static final Runnable INERT = () -> {};
   private final Set<CallbackScope.Task> tasks = new HashSet<>();
   private boolean closed;
public Runnable repeating(Runnable var1) {
      return this.register(var1, false);
   }

   public Runnable once(Runnable var1) {
      return this.register(var1, true);
   }

   private synchronized Runnable register(Runnable var1, boolean var2) {
      Objects.requireNonNull(var1, "callback");
      if (this.closed) {
         return INERT;
      }

      CallbackScope.Task var3 = new CallbackScope.Task(this, var1, var2);
      this.tasks.add(var3);
      return var3;
   }

   private void invoke(CallbackScope.Task var1) {
      Runnable var2;
      synchronized (this) {
         var2 = var1.callback;
         if (var2 == null) {
            return;
         }

         if (var1.once) {
            var1.callback = null;
            this.tasks.remove(var1);
         }
      }

      var2.run();
   }

   @Override
   public synchronized void close() {
      if (!this.closed) {
         this.closed = true;

         for (CallbackScope.Task var2 : this.tasks) {
            var2.callback = null;
         }

         this.tasks.clear();
      }
   }

private static final class Task implements Runnable {
      private final CallbackScope scope;
      private final boolean once;
      private Runnable callback;

      private Task(CallbackScope var1, Runnable var2, boolean var3) {
         this.scope = var1;
         this.callback = var2;
         this.once = var3;
      }

      @Override
      public void run() {
         this.scope.invoke(this);
      }
   }
}
