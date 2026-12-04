package com.nnpg.aliceclient.core.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public final class AttachmentScope {
   private final List<AttachmentScope.Reference<?>> references = new ArrayList<>();
   private boolean closed;
public static AttachmentScope closed() {
      AttachmentScope var0 = new AttachmentScope();
      var0.close();
      return var0;
   }

   public synchronized <T> AttachmentScope.Reference<T> retain(T var1) {
      Objects.requireNonNull(var1, "value");
      if (this.closed) {
         return new AttachmentScope.Reference<>(null);
      }

      AttachmentScope.Reference var2 = new AttachmentScope.Reference<>(var1);
      this.references.add(var2);
      return var2;
   }

   public synchronized boolean isClosed() {
      return this.closed;
   }

   public synchronized void close() {
      if (!this.closed) {
         this.closed = true;

         for (AttachmentScope.Reference var2 : this.references) {
            var2.value = null;
         }

         this.references.clear();
      }
   }

public static final class Reference<T> {
      private volatile T value;

      private Reference(T var1) {
         this.value = (T)var1;
      }

      public T get() {
         return this.value;
      }
   }
}
