package com.nnpg.aliceclient.access.b;

public record eZ(boolean source, int button) {
   private final boolean a;
   private final int b;

   public eZ(boolean source, int button) {
      this.a = source;
      this.b = button;
   }
}
