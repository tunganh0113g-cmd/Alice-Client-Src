package com.nnpg.aliceclient.access.b;

import java.util.Objects;
import java.util.function.Supplier;

public final class kw implements Supplier<qM> {
   private volatile qM a;
public kw(qM var1) {
      this.a = Objects.requireNonNull(var1, "initial");
   }

   public qM a() {
      return this.a;
   }

   public void b(qM var1) {
      this.a = Objects.requireNonNull(var1, "next");
   }

}
