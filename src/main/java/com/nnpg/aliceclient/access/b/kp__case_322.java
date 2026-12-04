package com.nnpg.aliceclient.access.b;

public record kp(md placement, long chunk) {
   private final md a;
   private final long b;

   private kp(md placement, long chunk) {
      this.a = placement;
      this.b = chunk;
   }
}
