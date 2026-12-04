package com.nnpg.aliceclient.access.b;

public record mF<K>(K key, int target, int required, int maxStack, boolean urgent) {
   private final K a;
   private final int b;
   private final int c;
   private final int d;
   private final boolean e;
public mF(K key, int target, int required, int maxStack, boolean urgent) {
      if (key == null) {
         throw new IllegalArgumentException("key");
      }

      target = Math.max(0, target);
      required = Math.max(0, Math.min(required, target));
      maxStack = Math.max(1, maxStack);
      this.a = (K)key;
      this.b = target;
      this.c = required;
      this.d = maxStack;
      this.e = urgent;
   }

   public mF(K var1, int var2, int var3, boolean var4) {
      this((K)var1, var2, var2, var3, var4);
   }

}
