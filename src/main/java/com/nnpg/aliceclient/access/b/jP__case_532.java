package com.nnpg.aliceclient.access.b;

public record jP(boolean busy, boolean calculating, ud path) {
   private final boolean a;
   private final boolean b;
   private final ud c;

   public jP(boolean busy, boolean calculating, ud path) {
      this.a = busy;
      this.b = calculating;
      this.c = path;
   }
}
