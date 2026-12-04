package com.nnpg.aliceclient.access.b;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import java.util.regex.Pattern;

public final class dk {
   private static final boolean a = eN.b("alice_native_probe");
   private static final Pattern b = Pattern.compile("^[0-9a-f]{32}$");
   private static final int c = 108;
   private static volatile String d;
private dk() {
   }

   public static boolean a() {
      return a;
   }

   public static boolean b() {
      return a && c();
   }

   private static boolean c() {
      try {
         return i();
      } catch (UnsatisfiedLinkError var1) {
         return false;
      }
   }

   public static double d(int var0, double var1) {
      if (!a) {
         return var1;
      }

      try {
         return d() ? e(-360287970189639680L | var0 & 255L) / 1000000.0 : var1;
      } catch (UnsatisfiedLinkError var4) {
         return var1;
      }
   }

   public static String e() {
      if (a) {
         try {
            String var0 =if (var0 != null && b.matcher(var0).matches()) {
               return var0;
            }
         } catch (LinkageError | RuntimeException var1) {
         }
      }

      return cU.a() ? "" : f();
   }

   private static String f() {
      String var0 = d;
      if (var0 != null) {
         return var0;
      }

      synchronized (dk.class) {
         if (d == null) {
            byte[] var2 = new byte[16];
            new SecureRandom().nextBytes(var2);
            d = HexFormat.of().formatHex(var2);
         }

         return d;
      }
   }

   public static boolean g(long var0, long var2) {
      if (var0 == 0L) {
         return false;
      }

      if (a) {
         try {
            return k(var0, var2);
         } catch (UnsatisfiedLinkError var5) {
            return !cU.a();
         } catch (LinkageError | RuntimeException var6) {
            return false;
         }
      } else {
         return !cU.a();
      }
   }

   public static String h(boolean var0) {
      if (!a) {
         return null;
      }

      try {
         byte[] var1 = l(var0);
         if (var0 || var1 == null || var1.length != 108) {
            return null;
         } else {
            return var1[0] == 65 && var1[1] == 84 && var1[2] == 77 && var1[3] == 66 && var1[4] == 1
               ? Base64.getUrlEncoder().withoutPadding().encodeToString(var1)
               : null;
         }
      } catch (LinkageError | RuntimeException var2) {
         return null;
      }
   }

   public static native void a(long var0);

   public static native void b();

   public static native boolean d();

   public static native int e(long var0);

   public static native boolean f(byte[] var0, byte[] var1, byte[] var2);

   public static native byte[] g(byte[] var0, byte[] var1);

   public static native boolean h(byte[] var0);

   public static native boolean i();

   public static native Stringpublic static native boolean k(long var0, long var2);

   public static native byte[] l(boolean var0);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native library did not load");
      }

      b();
      if (d()) {
         throw new AssertionError("reset must be closed");
      }

      a(1311768467463790320L);
      if (d()) {
         throw new AssertionError("raw install(long) must not open the gate");
      }

      if (f(new byte[]{1, 2, 3}, new byte[]{4, 5}, new byte[]{6, 7})) {
         throw new AssertionError("garbage lease must be refused");
      }

      if (h(new byte[]{1, 2, 3})) {
         throw new AssertionError("garbage heartbeat must be refused");
      }

      if (d()) {
         throw new AssertionError("a refused lease must leave the gate closed");
      }

      if (e(7L) == e(8L)) {
         throw new AssertionError("fold must depend on the domain");
      }

      if (Double.compare(d(0, 1.0), 1.0) != 0) {
         throw new AssertionError("closed foldSlot must return fallback");
      }

      b();
      System.out.println("NativeSession smoke PASS: gate opens only for a verified lease");
   }

}
