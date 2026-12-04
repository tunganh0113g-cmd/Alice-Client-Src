package com.nnpg.aliceclient.render;

import com.nnpg.aliceclient.access.b.kN;
public class Color {
   private static boolean clinitComplete = true;
   public static final Color WHITE = new Color(255, 255, 255, 255);
   public static final Color BLACK = new Color(0, 0, 0, 255);
   public static final Color GRAY = new Color(128, 128, 128, 255);
   public static final Color RED = new Color(255, 0, 0, 255);
   public static final Color GREEN = new Color(0, 255, 0, 255);
   public static final Color BLUE = new Color(0, 0, 255, 255);
   public static final Color YELLOW = new Color(255, 255, 0, 255);
   public static final Color ORANGE = new Color(255, 165, 0, 255);
   public static final Color CYAN = new Color(0, 255, 255, 255);
   public static final Color MAGENTA = new Color(255, 0, 255, 255);
   public int r;
   public int g;
   public int b;
   public int a;
public Color() {
      this(255, 255, 255, 255);
   }

   public Color(int var1, int var2, int var3) {
      this(var1, var2, var3, 255);
   }

   public Color(int var1, int var2, int var3, int var4) {
      this.set(var1, var2, var3, var4);
   }

   public Color(Color var1) {
      this(var1.r, var1.g, var1.b, var1.a);
   }

   public static Color fromPacked(int var0) {
      if (clinitComplete) {
         int[] var1 = kN.i(var0);
         if (var1 != null) {
            Color var2 = new Color(255, 255, 255, 255);
            var2.r = var1[0];
            var2.g = var1[1];
            var2.b = var1[2];
            var2.a = var1[3];
            return var2;
         }
      }

      return fromPackedJava(var0);
   }

   private static Color fromPackedJava(int var0) {
      return new Color(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >>> 24 & 0xFF);
   }

   public Color set(int var1, int var2, int var3, int var4) {
      if (clinitComplete) {
         int[] var5 = kN.g(var1, var2, var3, var4);
         if (var5 != null) {
            this.r = var5[0];
            this.g = var5[1];
            this.b = var5[2];
            this.a = var5[3];
            return this;
         }
      }

      this.r = clampJava(var1);
      this.g = clampJava(var2);
      this.b = clampJava(var3);
      this.a = clampJava(var4);
      return this;
   }

   public Color set(Color var1) {
      return this.set(var1.r, var1.g, var1.b, var1.a);
   }

   public Color copy() {
      return new Color(this);
   }

   public int getPacked() {
      if (clinitComplete) {
         Integer var1 = kN.h(this.r, this.g, this.b, this.a);
         if (var1 != null) {
            return var1;
         }
      }

      return getPackedJava(this.r, this.g, this.b, this.a);
   }

   private static int getPackedJava(int var0, int var1, int var2, int var3) {
      return clampJava(var3) << 24 | clampJava(var0) << 16 | clampJava(var1) << 8 | clampJava(var2);
   }

   public static int clamp(int var0) {
      if (clinitComplete) {
         Integer var1 = kN.f(var0);
         if (var1 != null) {
            return var1;
         }
      }

      return clampJava(var0);
   }

   private static int clampJava(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public static int[] clampBatch(int[] var0) {
      if (var0 == null) {
         throw new NullPointerException("channels");
      }

      if (clinitComplete) {
         int[] var1 = kN.l(var0);
         if (var1 != null) {
            return var1;
         }
      }

      int[] var3 = new int[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var3[var2] = clampJava(var0[var2]);
      }

      return var3;
   }

   public static int[] packRgbaBatch(int[] var0) {
      if (var0 == null) {
         throw new NullPointerException("rgbaInterleaved");
      }

      if ((var0.length & 3) != 0) {
         throw new IllegalArgumentException("rgbaInterleaved length must be a multiple of 4: " + var0.length);
      }

      if (clinitComplete) {
         int[] var1 = kN.m(var0);
         if (var1 != null) {
            return var1;
         }
      }

      int var5 = var0.length >>> 2;
      int[] var2 = new int[var5];

      for (int var3 = 0; var3 < var5; var3++) {
         int var4 = var3 << 2;
         var2[var3] = getPackedJava(var0[var4], var0[var4 + 1], var0[var4 + 2], var0[var4 + 3]);
      }

      return var2;
   }

   public static int[] unpackArgbBatch(int[] var0) {
      if (var0 == null) {
         throw new NullPointerException("argb");
      }

      if (var0.length > 536870911) {
         throw new IllegalArgumentException("argb length too large: " + var0.length);
      }

      if (clinitComplete) {
         int[] var1 = kN.n(var0);
         if (var1 != null) {
            return var1;
         }
      }

      int[] var5 = new int[var0.length << 2];

      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2];
         int var4 = var2 << 2;
         var5[var4] = var3 >> 16 & 0xFF;
         var5[var4 + 1] = var3 >> 8 & 0xFF;
         var5[var4 + 2] = var3 & 0xFF;
         var5[var4 + 3] = var3 >>> 24 & 0xFF;
      }

      return var5;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }

      if (var1 instanceof Color var2) {
         if (clinitComplete) {
            Boolean var3 = kN.j(this.r, this.g, this.b, this.a, var2.r, var2.g, var2.b, var2.a);
            if (var3 != null) {
               return var3;
            }
         }

         return this.r == var2.r && this.g == var2.g && this.b == var2.b && this.a == var2.a;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.getPacked();
   }

   @Override
   public String toString() {
      if (clinitComplete) {
         String var1 = kN.k(this.r, this.g, this.b, this.a);
         if (var1 != null) {
            return var1;
         }
      }

      return this.r + " " + this.g + " " + this.b + " " + this.a;
   }

}
