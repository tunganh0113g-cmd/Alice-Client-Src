package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Collection;
import java.util.List;

public final class eb {
   public static final int a = Integer.MIN_VALUE;
   public static final int b = 8192;
   public static final int c = 32768;
   public static final int d = 4096;
   public static final int e = 65536;
   public static final int f = 524288;
   public static final byte g = 1;
   public static final byte h = 2;
   public static final byte i = 4;
   private static volatile boolean j;
private eb() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12FuzzyMatch.linkage", var0);
   }

   public static byte c(char var0) {
      byte var1 = 0;
      if (Character.isLetterOrDigit(var0)) {
         var1 = (byte)(var1 | 1);
      }

      if (Character.isUpperCase(var0)) {
         var1 = (byte)(var1 | 2);
      }

      if (Character.isLowerCase(var0)) {
         var1 = (byte)(var1 | 4);
      }

      return var1;
   }

   public static char[] d(String var0) {
      String var1 = var0 == null ? "" : var0.strip();
      if (var1.isEmpty()) {
         return new char[0];
      }

      char[] var2 = var1.toCharArray();

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = Character.toLowerCase(var2[var3]);
      }

      return var2;
   }

   public static void e(String var0, char[] var1, byte[] var2, int var3) {
      int var4 = var0.length();

      for (int var5 = 0; var5 < var4; var5++) {
         char var6 = var0.charAt(var5);
         var1[var3 + var5] = Character.toLowerCase(var6);
         var2[var3 + var5] = c(var6);
      }
   }

   public static boolean f(char[] var0, char[] var1, byte[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         if (var0.length <= 4096 && var1.length <= 65536) {
            if (var1.length != var2.length) {
               return false;
            }

            for (byte var6 : var2) {
               if ((var6 & -8) != 0) {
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

   public static boolean g(char[] var0, char[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length <= 4096 && var1.length <= 65536) {
            for (char var5 : var0) {
               if (var5 > 127) {
                  return false;
               }
            }

            for (char var9 : var1) {
               if (var9 > 127) {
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

   public static boolean h(char[] var0, int[] var1, int[] var2, byte[] var3, char[] var4, byte[] var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         if (var0.length > 4096) {
            return false;
         }

         if (var1.length >= 1 && var1.length <= 8193) {
            int var6 = var1.length - 1;
            if (var1[0] != 0) {
               return false;
            }

            int var7 = var1[var6];
            if (var7 < 0 || var7 > 32768) {
               return false;
            }

            if (var2.length != var7 + 1 || var3.length != var7) {
               return false;
            }

            if (var2[0] != 0) {
               return false;
            }

            int var8 = var2[var7];
            if (var8 < 0 || var8 > 524288) {
               return false;
            }

            if (var4.length == var8 && var5.length == var8) {
               for (int var9 = 0; var9 < var6; var9++) {
                  int var10 = var1[var9];
                  int var11 = var1[var9 + 1];
                  if (var10 < 0 || var11 < var10 || var11 > var7) {
                     return false;
                  }
               }

               for (int var13 = 0; var13 < var7; var13++) {
                  byte var15 = var3[var13];
                  if (var15 != 0 && var15 != 1) {
                     return false;
                  }

                  int var17 = var2[var13];
                  int var12 = var2[var13 + 1];
                  if (var17 < 0 || var12 < var17 || var12 > var8 || var12 - var17 > 65536) {
                     return false;
                  }

                  if (var15 == 0 && var17 != var12) {
                     return false;
                  }
               }

               for (byte var19 : var5) {
                  if ((var19 & -8) != 0) {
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
      } else {
         return false;
      }
   }

   public static boolean i(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length <= var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean j(String var0) {
      int var1 = 0;

      for (int var2 = var0.length(); var1 < var2; var1++) {
         if (var0.charAt(var1) > 127) {
            return false;
         }
      }

      return true;
   }

   public static Integer k(String var0, String var1) {
      if (var1 == null) {
         return Integer.MIN_VALUE;
      }

      if (!a()) {
         return null;
      }

      if (var1.length() > 65536) {
         return null;
      }

      if (var0 != null && var0.length() <= 4096 && j(var0) && j(var1)) {
         char[] var11 = var0.toCharArray();
         char[] var12 = var1.toCharArray();

         try {
            return b(var11, var12);
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("FuzzyMatch.scoreAscii native input", var8);
            return null;
         }
      } else {
         char[] var2 = d(var0);
         if (var2.length > 4096) {
            return null;
         }

         if (var2.length == 0) {
            return 0;
         }

         if (var2.length > var1.length()) {
            return Integer.MIN_VALUE;
         }

         int var3 = var1.length();
         char[] var4 = new char[var3];
         byte[] var5 = new byte[var3];
         e(var1, var4, var5, 0);

         try {
            return a(var2, var4, var5);
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("FuzzyMatch.scorePrepared native input", var10);
            return null;
         }
      }
   }

   public static int[] l(String var0, List<? extends Collection<String>> var1) {
      if (var1 != null && a()) {
         int var2 = var1.size();
         if (var2 > 8192) {
            return null;
         }

         char[] var3 = d(var0);
         if (var3.length > 4096) {
            return null;
         }

         int var4 = 0;
         int var5 = 0;

         for (int var6 = 0; var6 < var2; var6++) {
            Collection var7 = (Collection)var1.get(var6);
            if (var7 == null) {
               return null;
            }

            int var8 = var7.size();
            if (var8 > 32768 - var4) {
               return null;
            }

            var4 += var8;

            for (String var10 : var7) {
               if (var10 != null) {
                  int var11 = var10.length();
                  if (var11 > 65536 || var11 > 524288 - var5) {
                     return null;
                  }

                  var5 += var11;
               }
            }
         }

         int[] var19 = new int[var2 + 1];
         int[] var20 = new int[var4 + 1];
         byte[] var21 = new byte[var4];
         char[] var22 = new char[var5];
         byte[] var23 = new byte[var5];
         int var24 = 0;
         int var12 = 0;

         for (int var13 = 0; var13 < var2; var13++) {
            var19[var13] = var24;

            for (String var15 : (Collection)var1.get(var13)) {
               var20[var24] = var12;
               if (var15 != null) {
                  var21[var24] = 1;
                  int var16 = var15.length();
                  if (var16 > 0) {
                     e(var15, var22, var23, var12);
                     var12 += var16;
                  }
               }

               var24++;
            }
         }

         var19[var2] = var24;
         var20[var4] = var12;

         try {
            int[] var25 = c(var3, var19, var20, var21, var22, var23);
            if (i(var25, var2)) {
               return var25;
            }

            ReportOnce.report("FuzzyMatch.rank native result", new IllegalStateException("invalid native rank index array"));
            return null;
         } catch (LinkageError var17) {
            b(var17);
            return null;
         } catch (IllegalArgumentException var18) {
            ReportOnce.report("FuzzyMatch.rank native input", var18);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int m(char[] var0, char[] var1, byte[] var2) {
      return a(var0, var1, var2);
   }

   public static int n(char[] var0, char[] var1) {
      return b(var0, var1);
   }

   public static int[] o(char[] var0, int[] var1, int[] var2, byte[] var3, char[] var4, byte[] var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static native int a(char[] var0, char[] var1, byte[] var2);

   public static native int b(char[] var0, char[] var1);

   public static native int[] c(char[] var0, int[] var1, int[] var2, byte[] var3, char[] var4, byte[] var5);

}
