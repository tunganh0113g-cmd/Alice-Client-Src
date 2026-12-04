package com.nnpg.aliceclient.access.b;

public record ti<T>(T target, double distanceSq, boolean living, double health, double angleSq) {
   private final T a;
   private final double b;
   private final boolean c;
   private final double d;
   private final double e;

   public ti(T target, double distanceSq, boolean living, double health, double angleSq) {
      this.a = (T)target;
      this.b = distanceSq;
      this.c = living;
      this.d = health;
      this.e = angleSq;
   }
}
