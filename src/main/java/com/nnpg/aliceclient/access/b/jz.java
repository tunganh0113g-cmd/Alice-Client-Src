package com.nnpg.aliceclient.access.b;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public record jz(Function<Object, qp> request, Consumer<Object> release) {
   private final Function<Object, qp> a;
   private final Consumer<Object> b;

   public jz(Function<Object, qp> request, Consumer<Object> release) {
      Objects.requireNonNull(request);
      Objects.requireNonNull(release);
      this.a = request;
      this.b = release;
   }
}
