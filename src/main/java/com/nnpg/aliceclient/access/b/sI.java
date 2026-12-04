package com.nnpg.aliceclient.access.b;

import java.util.Map;

public record sI<S>(Map<S, Integer> states, int lowestY, boolean complete) {
   private final Map<S, Integer> a;
   private final int b;
   private final boolean c;

   public sI(Map<S, Integer> states, int lowestY, boolean complete) {
      this.a = states;
      this.b = lowestY;
      this.c = complete;
   }
}
