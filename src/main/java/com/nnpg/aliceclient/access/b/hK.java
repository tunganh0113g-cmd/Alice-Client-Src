package com.nnpg.aliceclient.access.b;

public record hK(md schematic, long modified, int blocks) {
   private final md a;
   private final long b;
   private final int c;

   private hK(md schematic, long modified, int blocks) {
      this.a = schematic;
      this.b = modified;
      this.c = blocks;
   }
}
