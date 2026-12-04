package com.nnpg.aliceclient.access.b;

import java.io.IOException;
import java.io.InputStream;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

public final class eN {
   private static final Logger a = System.getLogger("ALICE Access/Native");
   private static volatile String b;
   private static final long c = 8334405776011998735L;
   private static final byte[] d = new byte[]{
      60,
      -106,
      82,
      21,
      -113,
      -6,
      91,
      -81,
      104,
      21,
      -63,
      -69,
      -65,
      -121,
      92,
      76,
      112,
      99,
      -4,
      -84,
      21,
      41,
      126,
      82,
      4,
      -13,
      -28,
      -76,
      117,
      -117,
      -95,
      -82,
      -109,
      11,
      -28,
      -116,
      127,
      -4,
      66,
      -29,
      -58,
      -98,
      -105,
      2
   };
private eN() {
   }

   public static String a() {
      return b;
   }

   public static synchronized boolean b(String var0) {
      String var1 = n();
      List var2 = l(var0, var1);
      boolean var3 = false;
      Throwable var4 = null;
      String var5 = (String)var2.get(0);

      for (String var7 : var2) {
         InputStream var8 = eN.class.getResourceAsStream(var7);
         if (var8 != null) {
            var3 = true;
            var5 = var7;

            try (var8) {
               byte[] var10 = var8.readAllBytes();
               if (!d(var7, var10)) {
                  return o("native signature check failed for " + var7, null);
               }

               for (Path var12 : f()) {
                  Path var13 = null;

                  try {
                     var13 = e(var0, var10, var12);
                     System.load(var13.toAbsolutePath().toString());
                     b = null;
                     return true;
                  } catch (Throwable var19) {
                     var4 = var19;
                     if (var13 != null) {
                        try {
                           j(var13.getParent());
                        } catch (IOException var18) {
                        }
                     }
                  }
               }
            } catch (Throwable var21) {
               var4 = var21;
            }
         }
      }

      if (var3) {
         return o("load bundled " + var5, var4);
      }

      if (!k()) {
         return o("no bundled native for " + var1 + " (" + var5 + ")", null);
      }

      try {
         System.loadLibrary(var0);
         b = null;
         return true;
      } catch (Throwable var16) {
         return o("dev loadLibrary " + var0, var16);
      }
   }

   private static byte[] c() {
      byte[] var0 = new byte[d.length];
      long var1 = 8334405776011998735L;

      for (int var3 = 0; var3 < var0.length; var3++) {
         if ((var3 & 7) == 0) {
            long var4 = var1 + -7046029254386353131L;
            var4 = (var4 ^ var4 >>> 30) * -4658895280553007687L;
            var4 = (var4 ^ var4 >>> 27) * -7723592293110705685L;
            var1 = var4 ^ var4 >>> 31;
         }

         int var8 = (int)(var1 >>> ((var3 & 7) << 3)) & 0xFF;
         var0[var3] = (byte)(d[var3] & 0xFF ^ var8);
      }

      return var0;
   }

   private static boolean d(String var0, byte[] var1) {
      byte[] var2;
      try (InputStream var3 = eN.class.getResourceAsStream(var0 + ".sig")) {
         if (var3 == null) {
            return o("missing native signature " + var0 + ".sig", null);
         }

         var2 = var3.readAllBytes();
      } catch (IOException var17) {
         return o("read native signature " + var0 + ".sig", var17);
      }

      byte[] var18 = c();

      try {
         PublicKey var19 = KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(var18));
         Signature var5 = Signature.getInstance("Ed25519");
         var5.initVerify(var19);
         var5.update(var1);
         return var5.verify(var2);
      } catch (Exception var14) {
         return o("verify native signature", var14);
      } finally {
         Arrays.fill(var18, (byte)0);
      }
   }

   private static Path e(String var0, byte[] var1, Path var2) throws IOException {
      String var3 = r(var1);
      Path var4 = g(var2);
      i(var4);
      Path var5 = Files.createTempDirectory(var4, "nl-");
      h(var5);
      Path var6 = var5.resolve(System.mapLibraryName(var0));
      Files.write(var6, var1);
      h(var6);
      if (!var3.equals(r(Files.readAllBytes(var6)))) {
         throw new IOException("native library integrity check failed for " + var0);
      } else {
         return var6;
      }
   }

   private static List<Path> f() {
      LinkedHashSet var0 = new LinkedHashSeString var1 = System.getenv("LOCALAPPDATA");
      String var2 = System.getenv("XDG_CACHE_HOME");
      String var3 = System.getProperty("user.home");
      String var4 = System.getProperty("java.io.tmpdir");
      String var5 = System.getenv("TMPDIR");
      String var6 = System.getenv("POJAV_NATIVEDIR");
      String var7 = System.getProperty("java.home");
      boolean var8 = m();
      if (var8) {
         if (p(var4) && var4.startsWith("/data/")) {
            var0.add(Path.of(var4, "alice-native"));
         }

         if (p(var5) && var5.startsWith("/data/")) {
            var0.add(Path.of(var5, "alice-native"));
         }

         if (p(var7)) {
            try {
               Path var9 = Path.of(var7).toAbsolutePath().normalize();
               if (var9.getParent() != null) {
                  var0.add(var9.getParent().resolve("alice-native"));
               }

               var0.add(var9.resolve("alice-native"));
            } catch (Exception var11) {
            }
         }

         if (p(var6)) {
            var0.add(Path.of(var6, "alice-native"));
         }
      }

      if (p(var1)) {
         var0.add(Path.of(var1, "alice-native"));
      }

      if (p(var2)) {
         var0.add(Path.of(var2, "alice-native"));
      }

      if (p(var3)) {
         var0.add(Path.of(var3, ".cache", "alice-native"));
      }

      if (p(var4)) {
         var0.add(Path.of(var4, "alice-native-" + q(System.getProperty("user.name", "user"))));
      }

      if (p(var5)) {
         var0.add(Path.of(var5, "alice-native"));
      }

      if (p(var7)) {
         try {
            Path var12 = Path.of(var7).toAbsolutePath().normalize();
            if (var12.getParent() != null) {
               var0.add(var12.getParent().resolve("alice-native"));
            }
         } catch (Exception var10) {
         }
      }

      return new ArrayList<>(var0);
   }

   private static Path g(Path var0) throws IOException {
      if (!Files.isDirectory(var0)) {
         try {
            Files.createDirectories(
               var0,
               PosixFilePermissions.asFileAttribute(
                  EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE)
               )
            );
         } catch (UnsupportedOperationException | IOException var2) {
            Files.createDirectories(var0);
         }
      }

      return var0;
   }

   private static void h(Path var0) {
      try {
         Files.setPosixFilePermissions(var0, EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE));
      } catch (UnsupportedOperationException | IOException var2) {
      }
   }

   private static void i(Path var0) {
      Instant var1 = Instant.now().minus(Duration.ofHours(6L));

      try (DirectoryStream var2 = Files.newDirectoryStream(var0, "nl-*")) {
         for (Path var4 : var2) {
            try {
               FileTime var5 = Files.getLastModifiedTime(var4);
               if (var5.toInstant().isBefore(var1)) {
                  j(var4);
               }
            } catch (IOException var7) {
            }
         }
      } catch (IOException var9) {
      }
   }

   private static void j(Path var0) throws IOException {
      try (DirectoryStream var1 = Files.newDirectoryStream(var0)) {
         for (Path var3 : var1) {
            Files.deleteIfExists(var3);
         }
      }

      Files.deleteIfExists(var0);
   }

   private static boolean k() {
      try {
         return FabricLoader.getInstance().isDevelopmentEnvironmen} catch (Throwable var1) {
         return false;
      }
   }

   private static List<String> l(String var0, String var1) {
      String var2 = System.mapLibraryName(var0);
      if (var1.startsWith("linux-")) {
         String var3 = var1.substring("linux-".length());
         String var4 = "/natives/android-" + var3 + "/" + var2;
         String var5 = "/natives/linux-" + var3 + "/" + var2;
         return m() ? List.of(var4, var5) : List.of(var5, var4);
      } else {
         return List.of("/natives/" + var1 + "/" + var2);
      }
   }

   private static boolean m() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      if (var0.contains("android")) {
         return true;
      }

      if (!p(System.getenv("ANDROID_ROOT")) && !p(System.getenv("ANDROID_DATA")) && !p(System.getenv("POJAV_RENDERER")) && !p(System.getenv("POJAV_NATIVEDIR"))) {
         try {
            return Files.exists(Path.of("/system/bin/linker64")) || Files.exists(Path.of("/system/build.prop"));
         } catch (Exception var2) {
            return false;
         }
      } else {
         return true;
      }
   }

   private static String n() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
      String var2;
      if (var0.contains("mac") || var0.contains("darwin")) {
         var2 = "macos";
      } else if (var0.startsWith("windows")) {
         var2 = "windows";
      } else if (!var0.contains("linux") && !var0.contains("android")) {
         var2 = "unknown";
      } else {
         var2 = "linux";
      }

      String var3;
      if (var1.equals("amd64") || var1.equals("x86_64")) {
         var3 = "x86_64";
      } else if (!var1.equals("aarch64") && !var1.equals("arm64") && !var1.startsWith("armv8")) {
         var3 = "unknown";
      } else {
         var3 = "aarch64";
      }

      return var2 + "-" + var3;
   }

   private static boolean o(String var0, Throwable var1) {
      String var2 = "native: " + var0 + (var1 != null ? " :: " + var1 : "");
      b = var2;
      a.log(var1 != null ? Level.WARNING : Level.INFO, var2);
      return false;
   }

   private static boolean p(String var0) {
      return var0 != null && !var0.isBlank();
   }

   private static String q(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         var1.append(Character.isLetterOrDigit(var3) ? var3 : '_');
      }

      return var1.length() == 0 ? "user" : var1.toString();
   }

   private static String r(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
      } catch (Exception var2) {
         throw new IllegalStateException("SHA-256 unavailable", var2);
      }
   }

}
