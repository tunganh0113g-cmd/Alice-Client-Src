package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record dL(int x, double y, int z) {
   private final int a;
   private final double b;
   private final int c;
public dL(int x, double y, int z) {
      this.a = x;
      this.b = y;
      this.c = z;
   }

   public double a() {
      return this.a + Double.longBitsToDouble(Long.parseUnsignedLong("ap5d6j8hbcf7l", 32) ^ -7821161996921455371L);
   }

   public double b() {
      return this.c + Double.longBitsToDouble(Long.parseUnsignedLong("8c9i08bccffa7", 32) ^ -5060286475455185593L);
   }

   public double c(double var1, double var3) {
      double var5 = this.a() - var1;
      double var7 = this.b() - var3;
      return var5 * var5 + var7 * var7;
   }

   public BlockPos d() {
      return new BlockPos(this.a, (int)Math.floor(this.b + Double.longBitsToDouble(Long.parseUnsignedLong("8mbm57hcs2cod", 32) ^ -5347393945420538884L)), this.c);
   }

   public int e() {
      return this.a;
   }

   public double f() {
      return this.b;
   }

   public int g() {
      return this.c;
   }

}
