package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.List;

public final class jY {
   public static final int a = 4096;
   public static final int b = 4096;
   public static final int c = 262144;
   public static final int d = -1;
   public static final int e = 0;
   public static final int f = 1;
   public static final int g = 2;
   public static final int h = 3;
   public static final int i = 4;
   public static final int j = 5;
   public static final int k = 6;
   public static final int l = 7;
   public static final int m = 8;
   public static final int n = 9;
   public static final int o = 10;
   public static final int p = 11;
   public static final int q = 12;
   public static final int r = 13;
   public static final int s = 14;
   public static final int t = 15;
   public static final int u = 16;
   public static final int v = 17;
   public static final int w = 18;
   public static final int x = 19;
   public static final int y = 20;
   public static final int z = 21;
   public static final int A = 22;
   public static final List<String> B = List.of(
      "bedrock",
      "barrier",
      "light",
      "structure_block",
      "structure_void",
      "jigsaw",
      "command_block",
      "chain_command_block",
      "repeating_command_block",
      "test_block",
      "test_instance_block",
      "end_portal_frame",
      "reinforced_deepslate",
      "budding_amethyst",
      "chorus_plant",
      "infested_stone",
      "infested_cobblestone",
      "infested_stone_bricks",
      "infested_mossy_stone_bricks",
      "infested_cracked_stone_bricks",
      "infested_chiseled_stone_bricks",
      "infested_deepslate"
   );
   private static volatile boolean C;
private jY() {
   }

   public static boolean a() {
      return !C && dk.b();
   }

   private static void b(LinkageError var0) {
      C = true;
      ReportOnce.report("NativeN12Unobtainable.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean d(char[] var0, int[] var1, int[] var2, boolean[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 > 262144) {
            return false;
         }

         int var5 = var1.length;
         if (var5 <= 4096 && var2.length == var5 && var3.length == var5) {
            for (int var6 = 0; var6 < var5; var6++) {
               int var7 = var1[var6];
               int var8 = var2[var6];
               if (var7 < 0 || var8 < 0 || var8 > 4096) {
                  return false;
               }

               if ((long)var7 + var8 > var4) {
                  return false;
               }

               if (!var3[var6] && var8 != 0) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean e(char[] var0, int[] var1, int[] var2, boolean[] var3, int[] var4) {
      return var4 != null && var1 != null && var4.length == var1.length && d(var0, var1, var2, var3);
   }

   public static boolean f(int[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         for (int var5 : var0) {
            if (var5 < -1 || var5 >= 22) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Boolean g(String var0) {
      if (var0 == null) {
         return Boolean.FALSE;
      }

      if (a() && var0.length() <= 4096) {
         try {
            return a(var0.toCharArray());
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12Unobtainable.isUnobtainablePath", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer h(String var0) {
      if (var0 == null) {
         return -1;
      }

      if (a() && var0.length() <= 4096) {
         try {
            int var1 = b(var0.toCharArray());
            if (var1 >= -1 && var1 < 22) {
               return var1;
            }

            ReportOnce.report("NativeN12Unobtainable.classifyPathCodeResult", new IllegalStateException("unexpected native path code: " + var1));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12Unobtainable.classifyPathCode", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(String[] var0) {
      if (var0 != null && var0.length <= 4096 && a()) {
         int var1 = var0.length;
         long var2 = 0L;

         for (String var7 : var0) {
            if (var7 != null) {
               if (var7.length() > 4096) {
                  return null;
               }

               var2 += var7.length();
               if (var2 > 262144L) {
                  return null;
               }
            }
         }

         char[] var12 = new char[(int)var2];
         int[] var13 = new int[var1];
         int[] var14 = new int[var1];
         boolean[] var15 = new boolean[var1];
         int var8 = 0;

         for (int var9 = 0; var9 < var1; var9++) {
            var13[var9] = var8;
            String var10 = var0[var9];
            if (var10 != null) {
               int var11 = var10.length();
               var10.getChars(0, var11, var12, var8);
               var14[var9] = var11;
               var15[var9] = true;
               var8 += var11;
            }
         }

         return j(var12, var13, var14, var15);
      } else {
         return null;
      }
   }

   public static int[] j(char[] var0, int[] var1, int[] var2, boolean[] var3) {
      if (a() && d(var0, var1, var2, var3)) {
         try {
            int[] var4 = c(var0, var1, var2, var3);
            if (f(var4, var1.length)) {
               return var4;
            }

            ReportOnce.report("NativeN12Unobtainable.classifyPathsBatchResult", new IllegalStateException("invalid native batch path codes"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12Unobtainable.classifyPathsBatch", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(char[] var0, int[] var1, int[] var2, boolean[] var3, int[] var4) {
      if (a() && e(var0, var1, var2, var3, var4)) {
         try {
            int[] var5 = d(var0, var1, var2, var3, var4);
            if (var5 != null && var5.length == 22) {
               return var5;
            }

            ReportOnce.report("NativeN12Unobtainable.aggregateUnobtainableCountsResult", new IllegalStateException("invalid native aggregate histogram length"));
            return null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12Unobtainable.aggregateUnobtainableCounts", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(char[] var0) {
      return a(var0);
   }

   public static int m(char[] var0) {
      return b(var0);
   }

   public static int[] n(char[] var0, int[] var1, int[] var2, boolean[] var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] o(char[] var0, int[] var1, int[] var2, boolean[] var3, int[] var4) {
      return d(var0, var1, var2, var3, var4);
   }

   public static native boolean a(char[] var0);

   public static native int b(char[] var0);

   public static native int[] c(char[] var0, int[] var1, int[] var2, boolean[] var3);

   public static native int[] d(char[] var0, int[] var1, int[] var2, boolean[] var3, int[] var4);

}
