package com.nnpg.aliceclient.access.b;

public record uM<K>(K key, int target, int required, int slots, boolean urgent) {
   private final K a;
   private final int b;
   private final int c;
   private final int d;
   private final boolean e;

   public uM(K var1, int var2, int var3, boolean var4) {
      this((K)var1, var2, var2, var3, var4);
   }

   public uM(K key, int target, int required, int slots, boolean urgent) {
      this.a = (K)key;
      this.b = target;
      this.c = required;
      this.d = slots;
      this.e = urgent;
   }
}
