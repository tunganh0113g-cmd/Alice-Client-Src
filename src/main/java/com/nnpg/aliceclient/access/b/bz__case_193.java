package com.nnpg.aliceclient.access.b;

public record bz(oC action, int layerY) {
   private final oC a;
   private final int b;
   public static final bz c = new bz(oC.a, -2147483648);

   public bz(oC action, int layerY) {
      this.a = action;
      this.b = layerY;
   }
}
