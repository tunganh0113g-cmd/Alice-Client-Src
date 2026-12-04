package com.nnpg.aliceclient.access.b;

public record kZ(md placement, md container, String name, rT bounds, vY transform, ie stateTransform) {
   private final md a;
   private final md b;
   private final String c;
   private final rT d;
   private final vY e;
   private final ie f;

   private kZ(md placement, md container, String name, rT bounds, vY transform, ie stateTransform) {
      this.a = placement;
      this.b = container;
      this.c = name;
      this.d = bounds;
      this.e = transform;
      this.f = stateTransform;
   }
}
