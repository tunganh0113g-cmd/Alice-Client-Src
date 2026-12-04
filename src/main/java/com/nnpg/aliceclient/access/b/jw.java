package com.nnpg.aliceclient.access.b;

import java.util.List;

public record jw(boolean known, boolean open, List<aB> boxes) {
   private final boolean a;
   private final boolean b;
   private final List<aB> c;
   public static final jw d = new jw((boolean)((int)1929645800L ^ true), (boolean)(1), List.of());

   public jw(boolean known, boolean open, List<aB> boxes) {
      boxes = List.copyOf(boxes);
      this.a = known;
      this.b = open;
      this.c = boxes;
   }
}
