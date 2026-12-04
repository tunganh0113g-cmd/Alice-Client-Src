package com.nnpg.aliceclient.access.b;

public record fL(String name, String info, boolean nameCut, boolean infoCut, int dot) {
   private final String a;
   private final String b;
   private final boolean c;
   private final boolean d;
   private final int e;

   private fL(String name, String info, boolean nameCut, boolean infoCut, int dot) {
      this.a = name;
      this.b = info;
      this.c = nameCut;
      this.d = infoCut;
      this.e = dot;
   }
}
