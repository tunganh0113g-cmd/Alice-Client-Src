package com.nnpg.aliceclient.access.b;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.render.NametagUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.GeneralSecurityException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class od {
   private static final int a = 1;
   private static final String b;
   private static final String c;
   private static final String d;
   private static final int e = 5;
   private static final Gson f = new GsonBuilder().disableHtmlEscaping().create();
   private static final ReentrantLock g = new ReentrantLock();
   private final Path h;
   private final byte[] i;
   private final on j;
public od(Path var1, byte[] var2, on var3) {
      this.h = Objects.requireNonNull(var1, "directory").toAbsolutePath().normalize();
      this.i = (byte[])Objects.requireNonNull(var2, "macKey").clone();
      if (this.i.length == 0) {
         throw new IllegalArgumentException("macKey must not be empty");
      }

      this.j = Objects.requireNonNull(var3, "protection");
   }

   public Optional<gE> a() throws IOException {
      return this.e(() -> Optional.ofNullable(this.g()));
   }

   public void b(gE var1) throws IOException {
      Objects.requireNonNull(var1, "state");
      this.e(() -> {
         this.i(var1);
         return null;
      });
   }

   public void c(jb var1) throws IOException, GeneralSecurityException {
      int var3 = -569493172;
      var3 = lu.b(var3, 1454066284);

      while (true) {
         switch (var3) {
            case 942039300:
            default:
               Objects.requireNonNull(var1, "mutator");
               GeneralSecurityException[] var2 = new GeneralSecurityException[1];
               this.e(() -> {
                  gE var3x;
                  try {
                     var3x = var1.apply(this.g());
                  } catch (GeneralSecurityException var5x) {
                     var2[0] = var5x;
                     return null;
                  }

                  if (var3x != null) {
                     this.i(var3x);
                  }

                  return null;
               });
               if (var2[0] != null) {
                  var3 = (-1405418263) - (-1401199793) - 659035554;
               } else {
                  var3 = 1243176264;
                  var3 = lu.a(var3, -152494270);
               }

               switch (var3) {
                  case -663254024:
                  default:
                     throw var2[0];
                  case -663254023:
                     return;
                  case -663254022:
                     return;
               }
            case 942039301:
               az.c(15);
               var3 = -5676259 / 14 ^ -457603280;
         }
      }
   }

   public void d() throws IOException {
      this.e(() -> {
         Files.deleteIfExists(this.f());
         return null;
      });
   }

   private <T> T e(aT<T> param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -1469281512
      // 003: l2i
      // 004: ldc 64396903
      // 006: ixor
      // 007: ldc2_w -1926630871
      // 00a: l2i
      // 00b: ldc -504514666
      // 00d: ixor
      // 00e: iadd
      // 00f: ldc 2080210209
      // 011: i2l
      // 012: ldc -1287700398
      // 014: i2l
      // 015: lxor
      // 016: l2i
      // 017: isub
      // 018: istore 8
      // 01a: goto 110
      // 01d: getstatic com/nnpg/aliceclient/access/b/od.g Ljava/util/concurrent/locks/ReentrantLock;
      // 020: invokevirtual java/util/concurrent/locks/ReentrantLock.lock ()V
      // 023: goto 413
      // 026: aload 0
      // 027: getfield com/nnpg/aliceclient/access/b/od.h Ljava/nio/file/Path;
      // 02a: invokestatic com/nnpg/aliceclient/access/b/sa.a (Ljava/nio/file/Path;)V
      // 02d: aload 0
      // 02e: getfield com/nnpg/aliceclient/access/b/od.h Ljava/nio/file/Path;
      // 031: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 034: bipush 26
      // 036: aaload
      // 037: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 03c: astore 2
      // 03d: aload 2
      // 03e: ldc 2109318061
      // 040: i2l
      // 041: ldc 2109318063
      // 043: i2l
      // 044: lxor
      // 045: l2i
      // 046: anewarray 221
      // 049: dup
      // 04a: ldc 1342444079
      // 04c: i2l
      // 04d: ldc 1342444079
      // 04f: i2l
      // 050: lxor
      // 051: l2i
      // 052: getstatic java/nio/file/StandardOpenOption.CREATE Ljava/nio/file/StandardOpenOption;
      // 055: aastore
      // 056: dup
      // 057: ldc2_w 952206428
      // 05a: l2i
      // 05b: ldc 952206429
      // 05d: ixor
      // 05e: getstatic java/nio/file/StandardOpenOption.WRITE Ljava/nio/file/StandardOpenOption;
      // 061: aastore
      // 062: invokestatic java/nio/channels/FileChannel.open (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;
      // 065: astore 3
      // 066: goto 42c
      // 069: aload 3
      // 06a: invokevirtual java/nio/channels/FileChannel.lock ()Ljava/nio/channels/FileLock;
      // 06d: astore 4
      // 06f: goto 44c
      // 072: aload 2
      // 073: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 076: aload 1
      // 077: invokeinterface com/nnpg/aliceclient/access/b/aT.run ()Ljava/lang/Object; 1
      // 07c: astore 5
      // 07e: goto 46e
      // 081: aload 4
      // 083: ifnull 49e
      // 086: goto 4cc
      // 089: aload 4
      // 08b: invokevirtual java/nio/channels/FileLock.close ()V
      // 08e: goto 4ea
      // 091: aload 3
      // 092: ifnull 508
      // 095: goto 524
      // 098: aload 3
      // 099: invokevirtual java/nio/channels/FileChannel.close ()V
      // 09c: goto 559
      // 09f: getstatic com/nnpg/aliceclient/access/b/od.g Ljava/util/concurrent/locks/ReentrantLock;
      // 0a2: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 0a5: aload 5
      // 0a7: areturn
      // 0a8: astore 5
      // 0aa: aload 4
      // 0ac: ifnull 58e
      // 0af: goto 5d2
      // 0b2: aload 4
      // 0b4: invokevirtual java/nio/channels/FileLock.close ()V
      // 0b7: goto 604
      // 0ba: goto 620
      // 0bd: nop
      // 0be: invokestatic com/nnpg/aliceclient/access/b/nf.a ()Z
      // 0c1: pop
      // 0c2: ldc2_w 1845236516
      // 0c5: l2i
      // 0c6: ldc_w 1845236516
      // 0c9: ixor
      // 0ca: ldc_w -1.0
      // 0cd: invokestatic com/nnpg/aliceclient/access/b/as.L (IF)I
      // 0d0: pop
      // 0d1: astore 6
      // 0d3: aload 5
      // 0d5: aload 6
      // 0d7: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0da: goto 63c
      // 0dd: aload 5
      // 0df: athrow
      // 0e0: astore 4
      // 0e2: aload 3
      // 0e3: ifnull 679
      // 0e6: goto 699
      // 0e9: aload 3
      // 0ea: invokevirtual java/nio/channels/FileChannel.close ()V
      // 0ed: goto 6b7
      // 0f0: goto 6f8
      // 0f3: astore 5
      // 0f5: aload 4
      // 0f7: aload 5
      // 0f9: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0fc: goto 71d
      // 0ff: aload 4
      // 101: athrow
      // 102: astore 7
      // 104: goto 73b
      // 107: getstatic com/nnpg/aliceclient/access/b/od.g Ljava/util/concurrent/locks/ReentrantLock;
      // 10a: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 10d: aload 7
      // 10f: athrow
      // 110: iload 8
      // 112: tableswitch -245 1337728458 1337728460 -236 -245 322
      // 12c: iload 8
      // 12e: tableswitch -197 -1399674776 -1399674775 -197 349
      // 144: iload 8
      // 146: tableswitch -212 682211204 682211205 411 -212
      // 15c: iload 8
      // 15e: tableswitch -221 -312803261 -312803256 -198 246 -205 -221 -213 -191
      // 184: iload 8
      // 186: tableswitch -222 1016430801 1016430802 350 -222
      // 19c: iload 8
      // 19e: tableswitch -236 -1118251550 -1118251547 -193 182 -228 -236
      // 1bc: iload 8
      // 1be: tableswitch -237 489453592 489453593 -237 -257
      // 1d4: iload 8
      // 1d6: tableswitch -246 1590067552 1590067553 -246 278
      // 1ec: iload 8
      // 1ee: tableswitch -261 -1328574733 -1328574730 -254 -239 -261 333
      // 20c: iload 8
      // 20e: tableswitch -283 1098419288 1098419289 -283 399
      // 224: iload 8
      // 226: tableswitch -292 -342771639 -342771638 -292 395
      // 23c: iload 8
      // 23e: tableswitch -311 -162526179 -162526178 -311 416
      // 254: invokestatic com/nnpg/aliceclient/access/b/lN.a ()Z
      // 257: pop
      // 258: ldc2_w -475010339
      // 25b: l2i
      // 25c: ldc_w 475010340
      // 25f: ixor
      // 260: ldc_w -1277949812
      // 263: i2l
      // 264: ldc_w -1277949812
      // 267: i2l
      // 268: lxor
      // 269: l2i
      // 26a: ldc_w -2038923767
      // 26d: i2l
      // 26e: ldc_w -2038923775
      // 271: i2l
      // 272: lxor
      // 273: l2i
      // 274: ldc_w -142255604
      // 277: i2l
      // 278: ldc_w -142255603
      // 27b: i2l
      // 27c: lxor
      // 27d: l2i
      // 27e: ldc2_w -3971724
      // 281: l2i
      // 282: ldc_w 3965230
      // 285: ixor
      // 286: bipush 1
      // 287: invokestatic com/nnpg/aliceclient/access/b/iC.y (IIIIII)[I
      // 28a: areturn
      // 28b: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 28e: bipush 24
      // 290: aaload
      // 291: bipush 32
      // 293: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 296: ldc2_w -7146425097110465894
      // 299: lxor
      // 29a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 29d: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 2a0: bipush 28
      // 2a2: aaload
      // 2a3: bipush 32
      // 2a5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a8: ldc2_w -7699261699072853206
      // 2ab: lxor
      // 2ac: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2af: ldc2_w 1453884068
      // 2b2: l2i
      // 2b3: ldc_w 1453884084
      // 2b6: ixor
      // 2b7: ldc2_w -1011964147
      // 2ba: l2i
      // 2bb: ldc_w -1011964147
      // 2be: ixor
      // 2bf: ldc2_w 752432777
      // 2c2: l2i
      // 2c3: ldc_w 752432776
      // 2c6: ixor
      // 2c7: ldc2_w 732343095
      // 2ca: l2i
      // 2cb: ldc_w 732343095
      // 2ce: ixor
      // 2cf: invokestatic com/nnpg/aliceclient/access/b/kk.i (DDIIII)[I
      // 2d2: pop
      // 2d3: ldc_w 374039757
      // 2d6: i2l
      // 2d7: ldc_w 374039744
      // 2da: i2l
      // 2db: lxor
      // 2dc: l2i
      // 2dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e0: areturn
      // 2e1: nop
      // 2e2: aconst_null
      // 2e3: athrow
      // 2e4: nop
      // 2e5: invokestatic com/nnpg/aliceclient/bridge/builtin/BlockSelectionBridge.cancelsVanillaOutline ()Z
      // 2e8: pop
      // 2e9: goto 0a8
      // 2ec: nop
      // 2ed: ldc2_w -451611466
      // 2f0: l2i
      // 2f1: ldc_w 451611465
      // 2f4: ixor
      // 2f5: ldc2_w -310045469
      // 2f8: l2i
      // 2f9: ldc_w -310045472
      // 2fc: ixor
      // 2fd: ldc_w 1882060331
      // 300: i2l
      // 301: ldc_w 1882060325
      // 304: i2l
      // 305: lxor
      // 306: l2i
      // 307: invokestatic com/nnpg/aliceclient/access/b/iC.A (III)[I
      // 30a: pop
      // 30b: ldc_w -320369541
      // 30e: i2l
      // 30f: ldc_w 1729062059
      // 312: i2l
      // 313: lxor
      // 314: l2i
      // 315: ldc_w -709541041
      // 318: i2l
      // 319: ldc_w -709541048
      // 31c: i2l
      // 31d: lxor
      // 31e: l2i
      // 31f: idiv
      // 320: ldc_w -1029559549
      // 323: i2l
      // 324: ldc_w 642487190
      // 327: i2l
      // 328: lxor
      // 329: l2i
      // 32a: iadd
      // 32b: ldc_w 1120798995
      // 32e: i2l
      // 32f: ldc_w -972011394
      // 332: i2l
      // 333: lxor
      // 334: l2i
      // 335: iadd
      // 336: istore 8
      // 338: goto 1d4
      // 33b: nop
      // 33c: invokestatic com/nnpg/aliceclient/access/b/tB.c ()V
      // 33f: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 342: bipush 27
      // 344: aaload
      // 345: bipush 32
      // 347: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 34a: ldc2_w 1175552928180015876
      // 34d: lxor
      // 34e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 351: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 354: bipush 25
      // 356: aaload
      // 357: bipush 32
      // 359: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 35c: ldc2_w 549795132225376892
      // 35f: lxor
      // 360: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 363: ldc_w -1821253742
      // 366: i2l
      // 367: ldc_w 1821253741
      // 36a: i2l
      // 36b: lxor
      // 36c: l2i
      // 36d: invokestatic com/nnpg/aliceclient/access/b/dz.h (DDI)I
      // 370: pop
      // 371: ldc2_w 2144313902
      // 374: l2i
      // 375: ldc_w 1489188155
      // 378: ixor
      // 379: ldc_w 1064593381
      // 37c: i2l
      // 37d: ldc_w -1893324694
      // 380: i2l
      // 381: lxor
      // 382: l2i
      // 383: ixor
      // 384: ldc_w -282561294
      // 387: i2l
      // 388: ldc_w 490140810
      // 38b: i2l
      // 38c: lxor
      // 38d: l2i
      // 38e: isub
      // 38f: ldc2_w -2135080712
      // 392: l2i
      // 393: ldc_w 914021261
      // 396: ixor
      // 397: ixor
      // 398: istore 8
      // 39a: goto 1ec
      // 39d: pop
      // 39e: invokestatic com/nnpg/aliceclient/modules/autobuild/FluidWork.bucketUnobtainable ()Z
      // 3a1: pop
      // 3a2: ldc2_w 1827902611
      // 3a5: l2i
      // 3a6: ldc_w -747400045
      // 3a9: ixor
      // 3aa: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 3ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b0: areturn
      // 3b1: nop
      // 3b2: invokestatic com/nnpg/aliceclient/bridge/builtin/SkyBridge.lastSky ()I
      // 3b5: pop
      // 3b6: ldc2_w 1525812229
      // 3b9: l2i
      // 3ba: ldc_w 793353614
      // 3bd: ixor
      // 3be: ldc2_w -1192169966
      // 3c1: l2i
      // 3c2: ldc_w -802453345
      // 3c5: ixor
      // 3c6: isub
      // 3c7: ldc2_w 468548274
      // 3ca: l2i
      // 3cb: ldc_w -1503183331
      // 3ce: ixor
      // 3cf: imul
      // 3d0: ldc2_w -600687396
      // 3d3: l2i
      // 3d4: ldc_w -387291041
      // 3d7: ixor
      // 3d8: iadd
      // 3d9: istore 8
      // 3db: goto 224
      // 3de: nop
      // 3df: ldc2_w 504980143
      // 3e2: l2i
      // 3e3: ldc_w 504980141
      // 3e6: ixor
      // 3e7: ldc2_w -579404029
      // 3ea: l2i
      // 3eb: ldc_w 579404028
      // 3ee: ixor
      // 3ef: invokestatic com/nnpg/aliceclient/access/b/ct.m (II)[I
      // 3f2: pop
      // 3f3: ldc_w -350202118
      // 3f6: i2l
      // 3f7: ldc_w 1193152340
      // 3fa: i2l
      // 3fb: lxor
      // 3fc: l2i
      // 3fd: istore 8
      // 3ff: iload 8
      // 401: ldc_w -1722142239
      // 404: i2l
      // 405: ldc_w -736232658
      // 408: i2l
      // 409: lxor
      // 40a: l2i
      // 40b: invokestatic com/nnpg/aliceclient/access/b/lu.g (II)I
      // 40e: istore 8
      // 410: goto 23c
      // 413: ldc_w -73012310
      // 416: i2l
      // 417: ldc_w -1502715987
      // 41a: i2l
      // 41b: lxor
      // 41c: l2i
      // 41d: istore 8
      // 41f: iload 8
      // 421: ldc_w 1609349400
      // 424: invokestatic com/nnpg/aliceclient/access/b/lu.h (II)I
      // 427: istore 8
      // 429: goto 110
      // 42c: ldc_w 1603106403
      // 42f: i2l
      // 430: ldc_w -876995635
      // 433: i2l
      // 434: lxor
      // 435: l2i
      // 436: istore 8
      // 438: iload 8
      // 43a: ldc_w -952915889
      // 43d: i2l
      // 43e: ldc_w 1622488335
      // 441: i2l
      // 442: lxor
      // 443: l2i
      // 444: invokestatic com/nnpg/aliceclient/access/b/lu.i (II)I
      // 447: istore 8
      // 449: goto 12c
      // 44c: ldc_w 507472669
      // 44f: i2l
      // 450: ldc_w 2106948097
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: ldc_w -1763403870
      // 459: invokestatic java/lang/Math.max (II)I
      // 45c: ldc2_w -1217180149
      // 45f: l2i
      // 460: ldc_w -1682833450
      // 463: ixor
      // 464: ixor
      // 465: ldc_w 650045756
      // 468: isub
      // 469: istore 8
      // 46b: goto 144
      // 46e: ldc_w -1766952172
      // 471: i2l
      // 472: ldc_w 709678781
      // 475: i2l
      // 476: lxor
      // 477: l2i
      // 478: ldc_w 1685016223
      // 47b: i2l
      // 47c: ldc_w -1280971992
      // 47f: i2l
      // 480: lxor
      // 481: l2i
      // 482: imul
      // 483: ldc2_w 1712151979
      // 486: l2i
      // 487: ldc_w -371551804
      // 48a: ixor
      // 48b: invokestatic java/lang/Math.max (II)I
      // 48e: ldc_w -834372348
      // 491: i2l
      // 492: ldc_w -499440243
      // 495: i2l
      // 496: lxor
      // 497: l2i
      // 498: ixor
      // 499: istore 8
      // 49b: goto 15c
      // 49e: ldc2_w -1464488500
      // 4a1: l2i
      // 4a2: ldc_w 650360948
      // 4a5: ixor
      // 4a6: ldc_w 1681085416
      // 4a9: i2l
      // 4aa: ldc_w 325797845
      // 4ad: i2l
      // 4ae: lxor
      // 4af: l2i
      // 4b0: invokestatic java/lang/Math.max (II)I
      // 4b3: ldc_w -1499149791
      // 4b6: i2l
      // 4b7: ldc_w 726488242
      // 4ba: i2l
      // 4bb: lxor
      // 4bc: l2i
      // 4bd: iadd
      // 4be: ldc2_w 228981969
      // 4c1: l2i
      // 4c2: ldc_w -440447420
      // 4c5: ixor
      // 4c6: ixor
      // 4c7: istore 8
      // 4c9: goto 15c
      // 4cc: ldc2_w -1418547494
      // 4cf: l2i
      // 4d0: ldc_w -335294147
      // 4d3: ixor
      // 4d4: istore 8
      // 4d6: iload 8
      // 4d8: ldc_w 798455585
      // 4db: i2l
      // 4dc: ldc_w -532107210
      // 4df: i2l
      // 4e0: lxor
      // 4e1: l2i
      // 4e2: invokestatic com/nnpg/aliceclient/access/b/lu.j (II)I
      // 4e5: istore 8
      // 4e7: goto 15c
      // 4ea: ldc_w -812230957
      // 4ed: i2l
      // 4ee: ldc_w 1105216363
      // 4f1: i2l
      // 4f2: lxor
      // 4f3: l2i
      // 4f4: istore 8
      // 4f6: iload 8
      // 4f8: ldc2_w 998089263
      // 4fb: l2i
      // 4fc: ldc_w 2019102674
      // 4ff: ixor
      // 500: invokestatic com/nnpg/aliceclient/access/b/lu.k (II)I
      // 503: istore 8
      // 505: goto 15c
      // 508: ldc2_w 796285028
      // 50b: l2i
      // 50c: ldc_w -574270473
      // 50f: ixor
      // 510: istore 8
      // 512: iload 8
      // 514: ldc2_w 614775349
      // 517: l2i
      // 518: ldc_w -147047916
      // 51b: ixor
      // 51c: invokestatic com/nnpg/aliceclient/access/b/lu.l (II)I
      // 51f: istore 8
      // 521: goto 15c
      // 524: ldc2_w 1614532192
      // 527: l2i
      // 528: ldc_w -790641052
      // 52b: ixor
      // 52c: ldc2_w -176494319
      // 52f: l2i
      // 530: ldc_w -636554167
      // 533: ixor
      // 534: iadd
      // 535: ldc_w -1119734906
      // 538: i2l
      // 539: ldc_w -748081287
      // 53c: i2l
      // 53d: lxor
      // 53e: l2i
      // 53f: isub
      // 540: ldc_w -927358354
      // 543: i2l
      // 544: ldc_w 1220262624
      // 547: i2l
      // 548: lxor
      // 549: l2i
      // 54a: isub
      // 54b: ldc2_w -1919151183
      // 54e: l2i
      // 54f: ldc_w -1990984643
      // 552: ixor
      // 553: isub
      // 554: istore 8
      // 556: goto 15c
      // 559: ldc2_w -972730312
      // 55c: l2i
      // 55d: ldc_w 884366251
      // 560: ixor
      // 561: ldc2_w 1064543566
      // 564: l2i
      // 565: ldc_w -1050162152
      // 568: ixor
      // 569: isub
      // 56a: ldc_w 333260305
      // 56d: i2l
      // 56e: ldc_w 333260309
      // 571: i2l
      // 572: lxor
      // 573: l2i
      // 574: idiv
      // 575: ldc_w 1804525201
      // 578: i2l
      // 579: ldc_w -730602194
      // 57c: i2l
      // 57d: lxor
      // 57e: l2i
      // 57f: isub
      // 580: ldc2_w -515670669
      // 583: l2i
      // 584: ldc_w 825364970
      // 587: ixor
      // 588: ixor
      // 589: istore 8
      // 58b: goto 15c
      // 58e: ldc_w -1142588744
      // 591: i2l
      // 592: ldc_w 534791311
      // 595: i2l
      // 596: lxor
      // 597: l2i
      // 598: ldc_w 2001763818
      // 59b: i2l
      // 59c: ldc_w 1096787758
      // 59f: i2l
      // 5a0: lxor
      // 5a1: l2i
      // 5a2: invokestatic java/lang/Math.max (II)I
      // 5a5: ldc2_w -296629753
      // 5a8: l2i
      // 5a9: ldc_w -296629760
      // 5ac: ixor
      // 5ad: idiv
      // 5ae: ldc2_w 945223929
      // 5b1: l2i
      // 5b2: ldc_w 910795471
      // 5b5: ixor
      // 5b6: invokestatic java/lang/Math.max (II)I
      // 5b9: ldc2_w -1592202907
      // 5bc: l2i
      // 5bd: ldc_w -1592202903
      // 5c0: ixor
      // 5c1: idiv
      // 5c2: ldc_w 1086722614
      // 5c5: i2l
      // 5c6: ldc_w -51536792
      // 5c9: i2l
      // 5ca: lxor
      // 5cb: l2i
      // 5cc: iadd
      // 5cd: istore 8
      // 5cf: goto 19c
      // 5d2: ldc_w 1849276616
      // 5d5: i2l
      // 5d6: ldc_w 1761253160
      // 5d9: i2l
      // 5da: lxor
      // 5db: l2i
      // 5dc: ldc_w 152258947
      // 5df: i2l
      // 5e0: ldc_w -1899468989
      // 5e3: i2l
      // 5e4: lxor
      // 5e5: l2i
      // 5e6: iadd
      // 5e7: ldc_w -1978400447
      // 5ea: i2l
      // 5eb: ldc_w 912248913
      // 5ee: i2l
      // 5ef: lxor
      // 5f0: l2i
      // 5f1: invokestatic java/lang/Math.max (II)I
      // 5f4: ldc_w 1401450422
      // 5f7: i2l
      // 5f8: ldc_w 1384475491
      // 5fb: i2l
      // 5fc: lxor
      // 5fd: l2i
      // 5fe: iadd
      // 5ff: istore 8
      // 601: goto 19c
      // 604: ldc2_w 984799745
      // 607: l2i
      // 608: ldc_w 627687201
      // 60b: ixor
      // 60c: istore 8
      // 60e: iload 8
      // 610: ldc2_w -1939474606
      // 613: l2i
      // 614: ldc_w -12580143
      // 617: ixor
      // 618: invokestatic com/nnpg/aliceclient/access/b/lu.m (II)I
      // 61b: istore 8
      // 61d: goto 19c
      // 620: ldc2_w -695108735
      // 623: l2i
      // 624: ldc_w 1922319798
      // 627: ixor
      // 628: istore 8
      // 62a: iload 8
      // 62c: ldc2_w -90791773
      // 62f: l2i
      // 630: ldc_w -321972587
      // 633: ixor
      // 634: invokestatic com/nnpg/aliceclient/access/b/lu.n (II)I
      // 637: istore 8
      // 639: goto 19c
      // 63c: ldc2_w 452497378
      // 63f: l2i
      // 640: ldc_w -1090670123
      // 643: ixor
      // 644: ldc_w -1637490959
      // 647: i2l
      // 648: ldc_w -1469447115
      // 64b: i2l
      // 64c: lxor
      // 64d: l2i
      // 64e: invokestatic java/lang/Math.max (II)I
      // 651: ldc_w -54809582
      // 654: i2l
      // 655: ldc_w -54809579
      // 658: i2l
      // 659: lxor
      // 65a: l2i
      // 65b: idiv
      // 65c: ldc2_w -593865496
      // 65f: l2i
      // 660: ldc_w -763031842
      // 663: ixor
      // 664: invokestatic java/lang/Math.max (II)I
      // 667: ldc2_w 1425841283
      // 66a: l2i
      // 66b: ldc_w 1425841295
      // 66e: ixor
      // 66f: idiv
      // 670: ldc_w -1137996194
      // 673: iadd
      // 674: istore 8
      // 676: goto 19c
      // 679: ldc_w 1995642475
      // 67c: i2l
      // 67d: ldc_w -2011618931
      // 680: i2l
      // 681: lxor
      // 682: l2i
      // 683: istore 8
      // 685: iload 8
      // 687: ldc_w -1314134480
      // 68a: i2l
      // 68b: ldc_w -2144815388
      // 68e: i2l
      // 68f: lxor
      // 690: l2i
      // 691: invokestatic com/nnpg/aliceclient/access/b/lu.o (II)I
      // 694: istore 8
      // 696: goto 1ec
      // 699: ldc2_w 1190089181
      // 69c: l2i
      // 69d: ldc_w 1379812507
      // 6a0: ixor
      // 6a1: istore 8
      // 6a3: iload 8
      // 6a5: ldc_w -108633000
      // 6a8: i2l
      // 6a9: ldc_w 130111669
      // 6ac: i2l
      // 6ad: lxor
      // 6ae: l2i
      // 6af: invokestatic com/nnpg/aliceclient/access/b/lu.p (II)I
      // 6b2: istore 8
      // 6b4: goto 1ec
      // 6b7: ldc_w 868976910
      // 6ba: ldc_w -1026691245
      // 6bd: i2l
      // 6be: ldc_w -1066736488
      // 6c1: i2l
      // 6c2: lxor
      // 6c3: l2i
      // 6c4: imul
      // 6c5: ldc_w -269746987
      // 6c8: i2l
      // 6c9: ldc_w -269746991
      // 6cc: i2l
      // 6cd: lxor
      // 6ce: l2i
      // 6cf: idiv
      // 6d0: ldc_w -1548871082
      // 6d3: i2l
      // 6d4: ldc_w 637016421
      // 6d7: i2l
      // 6d8: lxor
      // 6d9: l2i
      // 6da: invokestatic java/lang/Math.max (II)I
      // 6dd: ldc_w -840346003
      // 6e0: i2l
      // 6e1: ldc_w -1524991147
      // 6e4: i2l
      // 6e5: lxor
      // 6e6: l2i
      // 6e7: ixor
      // 6e8: ldc_w -784311236
      // 6eb: i2l
      // 6ec: ldc_w 496643191
      // 6ef: i2l
      // 6f0: lxor
      // 6f1: l2i
      // 6f2: isub
      // 6f3: istore 8
      // 6f5: goto 1ec
      // 6f8: ldc_w 380397858
      // 6fb: i2l
      // 6fc: ldc_w -398041404
      // 6ff: i2l
      // 700: lxor
      // 701: l2i
      // 702: ldc_w -1308461777
      // 705: i2l
      // 706: ldc_w -1308461779
      // 709: i2l
      // 70a: lxor
      // 70b: l2i
      // 70c: idiv
      // 70d: ldc_w 78458362
      // 710: i2l
      // 711: ldc_w -1242079493
      // 714: i2l
      // 715: lxor
      // 716: l2i
      // 717: iadd
      // 718: istore 8
      // 71a: goto 1ec
      // 71d: ldc2_w 2032023692
      // 720: l2i
      // 721: ldc_w -2014048406
      // 724: ixor
      // 725: istore 8
      // 727: iload 8
      // 729: ldc_w 632199241
      // 72c: i2l
      // 72d: ldc_w 2044198962
      // 730: i2l
      // 731: lxor
      // 732: l2i
      // 733: invokestatic com/nnpg/aliceclient/access/b/lu.q (II)I
      // 736: istore 8
      // 738: goto 1ec
      // 73b: ldc_w -247053908
      // 73e: i2l
      // 73f: ldc_w 1927134461
      // 742: i2l
      // 743: lxor
      // 744: l2i
      // 745: ldc_w 389928425
      // 748: i2l
      // 749: ldc_w 1465764888
      // 74c: i2l
      // 74d: lxor
      // 74e: l2i
      // 74f: imul
      // 750: ldc_w -260442450
      // 753: i2l
      // 754: ldc_w 1713397618
      // 757: i2l
      // 758: lxor
      // 759: l2i
      // 75a: iadd
      // 75b: istore 8
      // 75d: goto 23c
      // 760: ldc2_w 2075422658
      // 763: l2i
      // 764: ldc_w 1745643342
      // 767: ixor
      // 768: ldc2_w -140816957
      // 76b: l2i
      // 76c: ldc_w 407365798
      // 76f: ixor
      // 770: imul
      // 771: ldc2_w 860079735
      // 774: l2i
      // 775: ldc_w -2017822494
      // 778: ixor
      // 779: ixor
      // 77a: ldc2_w -363480448
      // 77d: l2i
      // 77e: ldc_w -1035451983
      // 781: ixor
      // 782: imul
      // 783: ldc_w 1984521200
      // 786: i2l
      // 787: ldc_w -189789317
      // 78a: i2l
      // 78b: lxor
      // 78c: l2i
      // 78d: ixor
      // 78e: istore 8
      // 790: goto 184
      // 793: ldc2_w 1402106539
      // 796: l2i
      // 797: ldc_w 974788904
      // 79a: ixor
      // 79b: istore 8
      // 79d: iload 8
      // 79f: ldc_w 275115077
      // 7a2: i2l
      // 7a3: ldc_w -1997452009
      // 7a6: i2l
      // 7a7: lxor
      // 7a8: l2i
      // 7a9: invokestatic com/nnpg/aliceclient/access/b/lu.r (II)I
      // 7ac: istore 8
      // 7ae: goto 1bc
      // 7b1: ldc2_w 709457775
      // 7b4: l2i
      // 7b5: ldc_w -1584394493
      // 7b8: ixor
      // 7b9: ldc_w 499345737
      // 7bc: i2l
      // 7bd: ldc_w 499345730
      // 7c0: i2l
      // 7c1: lxor
      // 7c2: l2i
      // 7c3: idiv
      // 7c4: ldc2_w -573688344
      // 7c7: l2i
      // 7c8: ldc_w -1194857589
      // 7cb: ixor
      // 7cc: isub
      // 7cd: ldc2_w 185591030
      // 7d0: l2i
      // 7d1: ldc_w 443376201
      // 7d4: ixor
      // 7d5: imul
      // 7d6: ldc_w -789815668
      // 7d9: i2l
      // 7da: ldc_w -2052776209
      // 7dd: i2l
      // 7de: lxor
      // 7df: l2i
      // 7e0: ixor
      // 7e1: ldc2_w 1118367291
      // 7e4: l2i
      // 7e5: ldc_w 1375646980
      // 7e8: ixor
      // 7e9: isub
      // 7ea: istore 8
      // 7ec: goto 1d4
      // 7ef: ldc2_w -1063082201
      // 7f2: l2i
      // 7f3: ldc_w 1452442546
      // 7f6: ixor
      // 7f7: istore 8
      // 7f9: iload 8
      // 7fb: ldc2_w 526616167
      // 7fe: l2i
      // 7ff: ldc_w -813374885
      // 802: ixor
      // 803: invokestatic com/nnpg/aliceclient/access/b/lu.s (II)I
      // 806: istore 8
      // 808: goto 20c
      // 80b: ldc_w 1563857550
      // 80e: i2l
      // 80f: ldc_w 744294684
      // 812: i2l
      // 813: lxor
      // 814: l2i
      // 815: istore 8
      // 817: iload 8
      // 819: ldc_w 111184539
      // 81c: i2l
      // 81d: ldc_w -550446031
      // 820: i2l
      // 821: lxor
      // 822: l2i
      // 823: invokestatic com/nnpg/aliceclient/access/b/lu.t (II)I
      // 826: istore 8
      // 828: goto 224
      // try (62 -> 68): 847 java/lang/Throwable
      // try (88 -> 91): 875 java/lang/Throwable
      // try (58 -> 74): 890 java/lang/Throwable
      // try (84 -> 92): 890 java/lang/Throwable
      // try (102 -> 109): 890 java/lang/Throwable
      // try (113 -> 116): 925 java/lang/Throwable
      // try (21 -> 80): 938 null
      // try (84 -> 92): 938 null
      // try (102 -> 126): 938 null
   }

   private Path f() {
      return this.h.resolve("state.json");
   }

   private gE g() throws IOException {
      label53: {
         int var4 = -1404389718;
         var4 = lu.U(var4, 921408828);
         Path var1;
         byte[] var2;
         switch (var4) {
            case 1805521400:
               break label53;
            case 1805521401:
            default:
               var1 = this.f();
               var4 = ((768770638) / 5 ^ -433929185) * -303209067
                  - (-397659264)
                  + -276775534;
               switch (var4) {
                  case 197794145:
                     NametagUtils.end();
                     ed.r(
                        8,
                        Double.longBitsToDouble(Long.parseUnsignedLong("6mjf74ete1f06", 32) ^ 7732090275910171654L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7sd8g7scue5i6", 32) ^ 4482506867320755782L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("co3rra61cavku", 32) ^ -864837013415297378L),
                        (boolean)((int)-385716291L ^ true),
                        (boolean)(1)
                     );
                  case 197794146:
                  default:
                     try {
                        var2 = Files.readAllBytes(var1);
                     } catch (NoSuchFileException var6) {
                        var4 = ((-1143286744) - (441950345)) * (465591269)
                           - 889194473
                           + (477727811)
                           + -919348952;
                        switch (var4) {
                           case 1252265916:
                              py.l(2);
                              BetterChatBridge.endChat();
                              return null;
                           case 1252265917:
                           default:
                              return null;
                        }
                     }

                     var4 = (
                              Math.max((1008727949) * (1204701665), 1710614487)
                                 + -592312655
                           )
                           * (-364992363)
                        + -1083901264;
               }
         }

         label49:
         while (true) {
            switch (var4) {
               case -727969834:
                  break label49;
               case -727969833:
                  gE var10000;
                  try {
                     var10000 = this.h(var2);
                  } catch (GeneralSecurityException | RuntimeException | sF var5) {
                     var4 = Math.max(446374472, 2129966293)
                        - -1804879880
                        + 863198173;
                     switch (var4) {
                        case 503077050:
                        default:
                           this.k(var1);
                           return null;
                        case 503077051:
                           throw null;
                     }
                  }

                  var4 = (34502162) - (1609467658) - 2108617374;
                  switch (var4) {
                     case 611384425:
                        throw null;
                     case 611384426:
                     default:
                        return var10000;
                  }
               case -727969832:
               default:
                  var4 = (-870394062) - -1396222388 - -946809106 + 2094360031;
            }
         }
      }

      jT.i(-1, 0, -1);
      jT.o(
         2,
         Double.longBitsToDouble(Long.parseUnsignedLong("ei7fcg30kocf8", 32) ^ -6249610345140440600L),
         10,
         9,
         -1
      );
      return null;
   }

   private gE h(byte[] param1) throws GeneralSecurityException, IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:312)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc2_w 347067069
      // 003: l2i
      // 004: ldc_w 1570834554
      // 007: ixor
      // 008: istore 11
      // 00a: iload 11
      // 00c: ldc2_w 811818279
      // 00f: l2i
      // 010: ldc_w -823659633
      // 013: ixor
      // 014: invokestatic com/nnpg/aliceclient/access/b/lu.T (II)I
      // 017: istore 11
      // 019: goto 1fb
      // 01c: getstatic com/nnpg/aliceclient/access/b/od.f Lcom/google/gson/Gson;
      // 01f: new java/lang/String
      // 022: dup
      // 023: aload 1
      // 024: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 027: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 02a: ldc com/nnpg/aliceclient/access/b/eF
      // 02c: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 02f: checkcast com/nnpg/aliceclient/access/b/eF
      // 032: astore 2
      // 033: aload 2
      // 034: ifnull 5a7
      // 037: goto 5c8
      // 03a: aload 2
      // 03b: getfield com/nnpg/aliceclient/access/b/eF.a I
      // 03e: ldc2_w -1210910043
      // 041: l2i
      // 042: ldc_w -1210910044
      // 045: ixor
      // 046: if_icmpne 5ed
      // 049: goto 60b
      // 04c: aload 2
      // 04d: getfield com/nnpg/aliceclient/access/b/eF.b Ljava/lang/String;
      // 050: ifnull 627
      // 053: goto 643
      // 056: aload 2
      // 057: getfield com/nnpg/aliceclient/access/b/eF.c Ljava/lang/String;
      // 05a: ifnonnull 673
      // 05d: goto 694
      // 060: new java/security/GeneralSecurityException
      // 063: dup
      // 064: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 067: bipush 52
      // 069: aaload
      // 06a: invokespecial java/security/GeneralSecurityException.<init> (Ljava/lang/String;)V
      // 06d: athrow
      // 06e: aload 0
      // 06f: aload 2
      // 070: getfield com/nnpg/aliceclient/access/b/eF.a I
      // 073: aload 2
      // 074: getfield com/nnpg/aliceclient/access/b/eF.b Ljava/lang/String;
      // 077: invokevirtual com/nnpg/aliceclient/access/b/od.j (ILjava/lang/String;)[B
      // 07a: astore 3
      // 07b: goto 6b4
      // 07e: invokestatic java/util/Base64.getDecoder ()Ljava/util/Base64$Decoder;
      // 081: aload 2
      // 082: getfield com/nnpg/aliceclient/access/b/eF.c Ljava/lang/String;
      // 085: invokevirtual java/util/Base64$Decoder.decode (Ljava/lang/String;)[B
      // 088: astore 4
      // 08a: goto 6eb
      // 08d: goto 717
      // 090: astore 5
      // 092: new java/security/GeneralSecurityException
      // 095: dup
      // 096: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 099: bipush 46
      // 09b: aaload
      // 09c: aload 5
      // 09e: invokespecial java/security/GeneralSecurityException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0a1: athrow
      // 0a2: aload 3
      // 0a3: aload 4
      // 0a5: invokestatic java/security/MessageDigest.isEqual ([B[B)Z
      // 0a8: istore 5
      // 0aa: aload 3
      // 0ab: ldc_w 1095704536
      // 0ae: i2l
      // 0af: ldc_w 1095704536
      // 0b2: i2l
      // 0b3: lxor
      // 0b4: l2i
      // 0b5: invokestatic java/util/Arrays.fill ([BB)V
      // 0b8: iload 5
      // 0ba: ifne 749
      // 0bd: goto 773
      // 0c0: new java/security/GeneralSecurityException
      // 0c3: dup
      // 0c4: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0c7: bipush 55
      // 0c9: aaload
      // 0ca: invokespecial java/security/GeneralSecurityException.<init> (Ljava/lang/String;)V
      // 0cd: athrow
      // 0ce: invokestatic java/util/Base64.getDecoder ()Ljava/util/Base64$Decoder;
      // 0d1: aload 2
      // 0d2: getfield com/nnpg/aliceclient/access/b/eF.b Ljava/lang/String;
      // 0d5: invokevirtual java/util/Base64$Decoder.decode (Ljava/lang/String;)[B
      // 0d8: astore 6
      // 0da: goto 791
      // 0dd: goto 7af
      // 0e0: astore 7
      // 0e2: new java/security/GeneralSecurityException
      // 0e5: dup
      // 0e6: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0e9: bipush 41
      // 0eb: aaload
      // 0ec: aload 7
      // 0ee: invokespecial java/security/GeneralSecurityException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: getfield com/nnpg/aliceclient/access/b/od.j Lcom/nnpg/aliceclient/access/b/on;
      // 0f6: aload 6
      // 0f8: invokeinterface com/nnpg/aliceclient/access/b/on.unprotect ([B)[B 2
      // 0fd: astore 7
      // 0ff: goto 7e6
      // 102: nop
      // 103: ldc_w 583441202
      // 106: i2l
      // 107: ldc_w 583441208
      // 10a: i2l
      // 10b: lxor
      // 10c: l2i
      // 10d: ldc2_w 1704273054
      // 110: l2i
      // 111: ldc_w 1704273051
      // 114: ixor
      // 115: ldc_w 721918292
      // 118: i2l
      // 119: ldc_w 721918295
      // 11c: i2l
      // 11d: lxor
      // 11e: l2i
      // 11f: ldc2_w -1385399581
      // 122: l2i
      // 123: ldc_w -1385399581
      // 126: ixor
      // 127: ldc2_w -686312780
      // 12a: l2i
      // 12b: ldc_w -686312752
      // 12e: ixor
      // 12f: ldc_w -93577841
      // 132: i2l
      // 133: ldc_w -93577847
      // 136: i2l
      // 137: lxor
      // 138: l2i
      // 139: ldc2_w -1447403743
      // 13c: l2i
      // 13d: ldc_w -1447403775
      // 140: ixor
      // 141: ldc_w -1433370368
      // 144: i2l
      // 145: ldc_w -1433370367
      // 148: i2l
      // 149: lxor
      // 14a: l2i
      // 14b: ldc_w -1921504444
      // 14e: i2l
      // 14f: ldc_w -1921504444
      // 152: i2l
      // 153: lxor
      // 154: l2i
      // 155: ldc_w -470240989
      // 158: i2l
      // 159: ldc_w -470240989
      // 15c: i2l
      // 15d: lxor
      // 15e: l2i
      // 15f: invokestatic com/nnpg/aliceclient/access/b/vE.i (IIIIIIIIII)Ljava/lang/Boolean;
      // 162: pop
      // 163: getstatic com/nnpg/aliceclient/access/b/od.f Lcom/google/gson/Gson;
      // 166: new java/lang/String
      // 169: dup
      // 16a: aload 7
      // 16c: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 16f: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 172: ldc_w com/nnpg/aliceclient/access/b/gE
      // 175: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 178: checkcast com/nnpg/aliceclient/access/b/gE
      // 17b: astore 8
      // 17d: aload 8
      // 17f: ifnonnull 804
      // 182: goto 822
      // 185: new java/security/GeneralSecurityException
      // 188: dup
      // 189: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 18c: bipush 47
      // 18e: aaload
      // 18f: invokespecial java/security/GeneralSecurityException.<init> (Ljava/lang/String;)V
      // 192: athrow
      // 193: aload 8
      // 195: aconst_null
      // 196: putfield com/nnpg/aliceclient/access/b/gE.e Ljava/lang/String;
      // 199: aload 8
      // 19b: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 19e: bipush 54
      // 1a0: aaload
      // 1a1: bipush 32
      // 1a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1a6: ldc2_w -4357624027191688169
      // 1a9: lxor
      // 1aa: putfield com/nnpg/aliceclient/access/b/gE.j J
      // 1ad: aload 8
      // 1af: astore 9
      // 1b1: goto 864
      // 1b4: aload 7
      // 1b6: ldc_w 635026550
      // 1b9: i2l
      // 1ba: ldc_w 635026550
      // 1bd: i2l
      // 1be: lxor
      // 1bf: l2i
      // 1c0: invokestatic java/util/Arrays.fill ([BB)V
      // 1c3: aload 6
      // 1c5: ldc_w -1222052862
      // 1c8: i2l
      // 1c9: ldc_w -1222052862
      // 1cc: i2l
      // 1cd: lxor
      // 1ce: l2i
      // 1cf: invokestatic java/util/Arrays.fill ([BB)V
      // 1d2: aload 9
      // 1d4: areturn
      // 1d5: astore 10
      // 1d7: goto 882
      // 1da: aload 7
      // 1dc: ldc_w -1983233480
      // 1df: i2l
      // 1e0: ldc_w -1983233480
      // 1e3: i2l
      // 1e4: lxor
      // 1e5: l2i
      // 1e6: invokestatic java/util/Arrays.fill ([BB)V
      // 1e9: aload 6
      // 1eb: ldc_w -222648897
      // 1ee: i2l
      // 1ef: ldc_w -222648897
      // 1f2: i2l
      // 1f3: lxor
      // 1f4: l2i
      // 1f5: invokestatic java/util/Arrays.fill ([BB)V
      // 1f8: aload 10
      // 1fa: athrow
      // 1fb: iload 11
      // 1fd: tableswitch -481 -1735290910 -1735290909 343 -481
      // 214: iload 11
      // 216: tableswitch -476 -626593323 -626593318 -458 -448 489 -476 -424 -438
      // 23c: iload 11
      // 23e: tableswitch -448 -1007923420 -1007923419 545 -448
      // 254: iload 11
      // 256: tableswitch -457 1824902167 1824902169 -436 -457 529
      // 270: iload 11
      // 272: tableswitch -482 1031675050 1031675051 -482 599
      // 288: iload 11
      // 28a: tableswitch -458 287378664 287378666 -458 582 -444
      // 2a4: iload 11
      // 2a6: tableswitch -457 814378155 814378157 -436 174 -457
      // 2c0: iload 11
      // 2c2: tableswitch -482 481208036 481208037 519 -482
      // 2d8: iload 11
      // 2da: tableswitch -375 -817052471 -817052470 -472 -375
      // 2f0: iload 11
      // 2f2: tableswitch -365 1966057416 1966057418 -351 625 -365
      // 30c: iload 11
      // 30e: tableswitch -346 -458761201 -458761200 -346 599
      // 324: iload 11
      // 326: tableswitch -337 331578732 331578733 -337 581
      // 33c: iload 11
      // 33e: tableswitch -356 1078564581 1078564582 614 -356
      // 354: ldc2_w 136415477
      // 357: l2i
      // 358: ldc_w 136415477
      // 35b: ixor
      // 35c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 35f: ldc_w 765802935
      // 362: i2l
      // 363: ldc_w -1843054153
      // 366: i2l
      // 367: lxor
      // 368: l2i
      // 369: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 36c: ldc_w -950148132
      // 36f: i2l
      // 370: ldc_w 2027807708
      // 373: i2l
      // 374: lxor
      // 375: l2i
      // 376: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 379: ldc_w 1602223842
      // 37c: i2l
      // 37d: ldc_w 1602223842
      // 380: i2l
      // 381: lxor
      // 382: l2i
      // 383: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 386: ldc_w -2034983163
      // 389: i2l
      // 38a: ldc_w -961241339
      // 38d: i2l
      // 38e: lxor
      // 38f: l2i
      // 390: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 393: ldc_w 970302264
      // 396: i2l
      // 397: ldc_w 970302266
      // 39a: i2l
      // 39b: lxor
      // 39c: l2i
      // 39d: ldc2_w 1105475351
      // 3a0: l2i
      // 3a1: ldc_w 1105475350
      // 3a4: ixor
      // 3a5: invokestatic com/nnpg/aliceclient/access/b/uw.p (FFFFFIZ)[F
      // 3a8: pop
      // 3a9: ldc_w -332321819
      // 3ac: i2l
      // 3ad: ldc_w -332321817
      // 3b0: i2l
      // 3b1: lxor
      // 3b2: l2i
      // 3b3: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 3b6: bipush 42
      // 3b8: aaload
      // 3b9: bipush 32
      // 3bb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3be: ldc2_w 3439945838079089964
      // 3c1: lxor
      // 3c2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3c5: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 3c8: bipush 51
      // 3ca: aaload
      // 3cb: bipush 32
      // 3cd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3d0: ldc2_w 3613205341671354945
      // 3d3: lxor
      // 3d4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3d7: ldc2_w 566902394
      // 3da: l2i
      // 3db: ldc_w 566902394
      // 3de: ixor
      // 3df: ldc2_w 411834822
      // 3e2: l2i
      // 3e3: ldc_w -411834823
      // 3e6: ixor
      // 3e7: ldc2_w 979284068
      // 3ea: l2i
      // 3eb: ldc_w -979284069
      // 3ee: ixor
      // 3ef: ldc_w 1068366455
      // 3f2: i2l
      // 3f3: ldc_w 1068366454
      // 3f6: i2l
      // 3f7: lxor
      // 3f8: l2i
      // 3f9: invokestatic com/nnpg/aliceclient/access/b/oY.m (IDDZIIZ)Ljava/lang/Boolean;
      // 3fc: pop
      // 3fd: aconst_null
      // 3fe: areturn
      // 3ff: nop
      // 400: ldc_w -1997994979
      // 403: i2l
      // 404: ldc_w -1997994980
      // 407: i2l
      // 408: lxor
      // 409: l2i
      // 40a: ldc2_w 1621580748
      // 40d: l2i
      // 40e: ldc_w -1621580745
      // 411: ixor
      // 412: ldc_w -1544865845
      // 415: i2l
      // 416: ldc_w -1544865853
      // 419: i2l
      // 41a: lxor
      // 41b: l2i
      // 41c: ldc_w -527307808
      // 41f: i2l
      // 420: ldc_w 527307807
      // 423: i2l
      // 424: lxor
      // 425: l2i
      // 426: ldc2_w -2052414931
      // 429: l2i
      // 42a: ldc_w -2052414931
      // 42d: ixor
      // 42e: ldc_w 1553047654
      // 431: i2l
      // 432: ldc_w 1553047577
      // 435: i2l
      // 436: lxor
      // 437: l2i
      // 438: ldc2_w -864646666
      // 43b: l2i
      // 43c: ldc_w -864646626
      // 43f: ixor
      // 440: ldc_w -1173353858
      // 443: i2l
      // 444: ldc_w 1173353857
      // 447: i2l
      // 448: lxor
      // 449: l2i
      // 44a: ldc_w 1591643738
      // 44d: i2l
      // 44e: ldc_w -1591643739
      // 451: i2l
      // 452: lxor
      // 453: l2i
      // 454: invokestatic com/nnpg/aliceclient/access/b/lZ.l (IIIIIIIII)Z
      // 457: pop
      // 458: invokestatic com/nnpg/aliceclient/access/b/sC.k ()Ljava/util/Map;
      // 45b: pop
      // 45c: goto 03a
      // 45f: nop
      // 460: invokestatic com/nnpg/aliceclient/utils/InvUtils.click ()Lcom/nnpg/aliceclient/utils/InvUtils$Action;
      // 463: pop
      // 464: goto 07e
      // 467: ldc_w 1145201110
      // 46a: i2l
      // 46b: ldc_w 1145201108
      // 46e: i2l
      // 46f: lxor
      // 470: l2i
      // 471: ldc2_w 2097375247
      // 474: l2i
      // 475: ldc_w -2097375248
      // 478: ixor
      // 479: ldc2_w -776787371
      // 47c: l2i
      // 47d: ldc_w -776787371
      // 480: ixor
      // 481: ldc_w 973360894
      // 484: i2l
      // 485: ldc_w 973360895
      // 488: i2l
      // 489: lxor
      // 48a: l2i
      // 48b: ldc2_w -941354489
      // 48e: l2i
      // 48f: ldc_w 941354489
      // 492: ixor
      // 493: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 496: bipush 45
      // 498: aaload
      // 499: bipush 32
      // 49b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 49e: ldc2_w 2072416796593179889
      // 4a1: lxor
      // 4a2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4a5: ldc2_w 1982124571
      // 4a8: l2i
      // 4a9: ldc_w 1982133128
      // 4ac: ixor
      // 4ad: invokestatic com/nnpg/aliceclient/access/b/cw.c (IIIIIDI)Z
      // 4b0: pop
      // 4b1: ldc2_w 1734720471
      // 4b4: l2i
      // 4b5: ldc_w 1734720471
      // 4b8: ixor
      // 4b9: ldc_w 553921062
      // 4bc: i2l
      // 4bd: ldc_w 553921062
      // 4c0: i2l
      // 4c1: lxor
      // 4c2: l2i
      // 4c3: invokestatic com/nnpg/aliceclient/access/b/vS.j (ZZ)Ljava/lang/Boolean;
      // 4c6: pop
      // 4c7: aconst_null
      // 4c8: areturn
      // 4c9: pop
      // 4ca: invokestatic com/nnpg/aliceclient/access/b/oy.a ()Z
      // 4cd: pop
      // 4ce: aconst_null
      // 4cf: areturn
      // 4d0: nop
      // 4d1: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 4d4: bipush 49
      // 4d6: aaload
      // 4d7: bipush 32
      // 4d9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4dc: ldc2_w -6103601696600438006
      // 4df: lxor
      // 4e0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4e3: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 4e6: bipush 50
      // 4e8: aaload
      // 4e9: bipush 32
      // 4eb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4ee: ldc2_w 7441532245459509679
      // 4f1: lxor
      // 4f2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4f5: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 4f8: bipush 44
      // 4fa: aaload
      // 4fb: bipush 32
      // 4fd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 500: ldc2_w -7057451131550705066
      // 503: lxor
      // 504: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 507: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 50a: bipush 56
      // 50c: aaload
      // 50d: bipush 32
      // 50f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 512: ldc2_w -4502782494440576211
      // 515: lxor
      // 516: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 519: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 51c: bipush 53
      // 51e: aaload
      // 51f: bipush 32
      // 521: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 524: ldc2_w 4632850234756646401
      // 527: lxor
      // 528: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 52b: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 52e: bipush 48
      // 530: aaload
      // 531: bipush 32
      // 533: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 536: ldc2_w -723823073024800145
      // 539: lxor
      // 53a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 53d: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 540: bipush 43
      // 542: aaload
      // 543: bipush 32
      // 545: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 548: ldc2_w 7294806770990070115
      // 54b: lxor
      // 54c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 54f: invokestatic com/nnpg/aliceclient/access/b/ny.s (DDDDDDD)F
      // 552: pop
      // 553: ldc_w 8531296
      // 556: i2l
      // 557: ldc_w 8531359
      // 55a: i2l
      // 55b: lxor
      // 55c: l2i
      // 55d: invokestatic com/nnpg/aliceclient/access/b/nJ.e (I)V
      // 560: goto 0ce
      // 563: aconst_null
      // 564: areturn
      // 565: invokestatic com/nnpg/aliceclient/bridge/port18/AutoTotemContract.wantsReserveRefill ()Z
      // 568: pop
      // 569: aconst_null
      // 56a: areturn
      // 56b: nop
      // 56c: ldc_w 1391052778
      // 56f: i2l
      // 570: ldc_w 1391052778
      // 573: i2l
      // 574: lxor
      // 575: l2i
      // 576: invokestatic com/nnpg/aliceclient/access/b/lO.l (I)I
      // 579: pop
      // 57a: ldc2_w 1203559502
      // 57d: l2i
      // 57e: ldc_w 1203559502
      // 581: ixor
      // 582: invokestatic com/nnpg/aliceclient/access/b/gn.y (I)I
      // 585: pop
      // 586: ldc_w -1965778235
      // 589: i2l
      // 58a: ldc_w 1175452888
      // 58d: i2l
      // 58e: lxor
      // 58f: l2i
      // 590: istore 11
      // 592: iload 11
      // 594: ldc2_w 1195502494
      // 597: l2i
      // 598: ldc_w 38189223
      // 59b: ixor
      // 59c: invokestatic com/nnpg/aliceclient/access/b/lu.I (II)I
      // 59f: istore 11
      // 5a1: goto 324
      // 5a4: nop
      // 5a5: aconst_null
      // 5a6: athrow
      // 5a7: ldc2_w -1558249879
      // 5aa: l2i
      // 5ab: ldc_w 1297591089
      // 5ae: ixor
      // 5af: ldc2_w -1283081346
      // 5b2: l2i
      // 5b3: ldc_w 133957098
      // 5b6: ixor
      // 5b7: isub
      // 5b8: ldc_w 727183042
      // 5bb: i2l
      // 5bc: ldc_w -935425572
      // 5bf: i2l
      // 5c0: lxor
      // 5c1: l2i
      // 5c2: ixor
      // 5c3: istore 11
      // 5c5: goto 214
      // 5c8: ldc_w -359376048
      // 5cb: i2l
      // 5cc: ldc_w -946379181
      // 5cf: i2l
      // 5d0: lxor
      // 5d1: l2i
      // 5d2: ldc2_w -1973360560
      // 5d5: l2i
      // 5d6: ldc_w 1160702807
      // 5d9: ixor
      // 5da: invokestatic java/lang/Math.max (II)I
      // 5dd: ldc_w -1765642594
      // 5e0: i2l
      // 5e1: ldc_w -996268619
      // 5e4: i2l
      // 5e5: lxor
      // 5e6: l2i
      // 5e7: isub
      // 5e8: istore 11
      // 5ea: goto 214
      // 5ed: ldc_w -1687714942
      // 5f0: i2l
      // 5f1: ldc_w 1966003930
      // 5f4: i2l
      // 5f5: lxor
      // 5f6: l2i
      // 5f7: istore 11
      // 5f9: iload 11
      // 5fb: ldc2_w 901315026
      // 5fe: l2i
      // 5ff: ldc_w 153264943
      // 602: ixor
      // 603: invokestatic com/nnpg/aliceclient/access/b/lu.J (II)I
      // 606: istore 11
      // 608: goto 214
      // 60b: ldc2_w 1729794409
      // 60e: l2i
      // 60f: ldc_w -948980998
      // 612: ixor
      // 613: istore 11
      // 615: iload 11
      // 617: ldc2_w 649347485
      // 61a: l2i
      // 61b: ldc_w -829904726
      // 61e: ixor
      // 61f: invokestatic com/nnpg/aliceclient/access/b/lu.K (II)I
      // 622: istore 11
      // 624: goto 214
      // 627: ldc2_w -1672859599
      // 62a: l2i
      // 62b: ldc_w 1912825193
      // 62e: ixor
      // 62f: istore 11
      // 631: iload 11
      // 633: ldc2_w -1059670679
      // 636: l2i
      // 637: ldc_w -2045404124
      // 63a: ixor
      // 63b: invokestatic com/nnpg/aliceclient/access/b/lu.L (II)I
      // 63e: istore 11
      // 640: goto 214
      // 643: ldc_w -579403363
      // 646: i2l
      // 647: ldc_w -1703673726
      // 64a: i2l
      // 64b: lxor
      // 64c: l2i
      // 64d: ldc_w 667405533
      // 650: i2l
      // 651: ldc_w -1073296098
      // 654: i2l
      // 655: lxor
      // 656: l2i
      // 657: invokestatic java/lang/Math.max (II)I
      // 65a: ldc2_w 537318575
      // 65d: l2i
      // 65e: ldc_w -1689874264
      // 661: ixor
      // 662: ixor
      // 663: ldc_w -1092197667
      // 666: i2l
      // 667: ldc_w -1744579053
      // 66a: i2l
      // 66b: lxor
      // 66c: l2i
      // 66d: ixor
      // 66e: istore 11
      // 670: goto 214
      // 673: ldc_w 1539554191
      // 676: i2l
      // 677: ldc_w 530210008
      // 67a: i2l
      // 67b: lxor
      // 67c: l2i
      // 67d: ldc2_w 17970381
      // 680: l2i
      // 681: ldc_w -215524545
      // 684: ixor
      // 685: ixor
      // 686: ldc2_w 982154997
      // 689: l2i
      // 68a: ldc_w 514856897
      // 68d: ixor
      // 68e: iadd
      // 68f: istore 11
      // 691: goto 214
      // 694: ldc_w 968929934
      // 697: i2l
      // 698: ldc_w -678828074
      // 69b: i2l
      // 69c: lxor
      // 69d: l2i
      // 69e: istore 11
      // 6a0: iload 11
      // 6a2: ldc_w 1821109098
      // 6a5: i2l
      // 6a6: ldc_w 444568583
      // 6a9: i2l
      // 6aa: lxor
      // 6ab: l2i
      // 6ac: invokestatic com/nnpg/aliceclient/access/b/lu.M (II)I
      // 6af: istore 11
      // 6b1: goto 214
      // 6b4: ldc2_w 1322991181
      // 6b7: l2i
      // 6b8: ldc_w 560084271
      // 6bb: ixor
      // 6bc: ldc_w -1193240708
      // 6bf: i2l
      // 6c0: ldc_w -1780615317
      // 6c3: i2l
      // 6c4: lxor
      // 6c5: l2i
      // 6c6: imul
      // 6c7: ldc_w 1536694667
      // 6ca: i2l
      // 6cb: ldc_w 1083430393
      // 6ce: i2l
      // 6cf: lxor
      // 6d0: l2i
      // 6d1: isub
      // 6d2: ldc_w -365135153
      // 6d5: i2l
      // 6d6: ldc_w 821245683
      // 6d9: i2l
      // 6da: lxor
      // 6db: l2i
      // 6dc: isub
      // 6dd: ldc2_w -98757398
      // 6e0: l2i
      // 6e1: ldc_w -1584023825
      // 6e4: ixor
      // 6e5: iadd
      // 6e6: istore 11
      // 6e8: goto 23c
      // 6eb: ldc_w -112195672
      // 6ee: i2l
      // 6ef: ldc_w 2112071243
      // 6f2: i2l
      // 6f3: lxor
      // 6f4: l2i
      // 6f5: ldc_w 781730271
      // 6f8: i2l
      // 6f9: ldc_w -747853610
      // 6fc: i2l
      // 6fd: lxor
      // 6fe: l2i
      // 6ff: imul
      // 700: ldc2_w 183468619
      // 703: l2i
      // 704: ldc_w 183468617
      // 707: ixor
      // 708: idiv
      // 709: ldc2_w -79676298
      // 70c: l2i
      // 70d: ldc_w 1904727440
      // 710: ixor
      // 711: ixor
      // 712: istore 11
      // 714: goto 254
      // 717: ldc_w -293499047
      // 71a: i2l
      // 71b: ldc_w -874618902
      // 71e: i2l
      // 71f: lxor
      // 720: l2i
      // 721: ldc_w 1859886779
      // 724: i2l
      // 725: ldc_w -2077085583
      // 728: i2l
      // 729: lxor
      // 72a: l2i
      // 72b: invokestatic java/lang/Math.max (II)I
      // 72e: ldc_w -1178259431
      // 731: i2l
      // 732: ldc_w -184502205
      // 735: i2l
      // 736: lxor
      // 737: l2i
      // 738: isub
      // 739: ldc_w -330698630
      // 73c: i2l
      // 73d: ldc_w 1477866548
      // 740: i2l
      // 741: lxor
      // 742: l2i
      // 743: ixor
      // 744: istore 11
      // 746: goto 254
      // 749: ldc2_w 245870555
      // 74c: l2i
      // 74d: ldc_w -1736919462
      // 750: ixor
      // 751: ldc2_w -1598927517
      // 754: l2i
      // 755: ldc_w -1598927513
      // 758: ixor
      // 759: idiv
      // 75a: ldc2_w -650055386
      // 75d: l2i
      // 75e: ldc_w 83055285
      // 761: ixor
      // 762: invokestatic java/lang/Math.max (II)I
      // 765: ldc2_w -559603954
      // 768: l2i
      // 769: ldc_w 171157113
      // 76c: ixor
      // 76d: isub
      // 76e: istore 11
      // 770: goto 288
      // 773: ldc2_w -822618740
      // 776: l2i
      // 777: ldc_w 234867538
      // 77a: ixor
      // 77b: istore 11
      // 77d: iload 11
      // 77f: ldc_w -1666172501
      // 782: i2l
      // 783: ldc_w -1431223342
      // 786: i2l
      // 787: lxor
      // 788: l2i
      // 789: invokestatic com/nnpg/aliceclient/access/b/lu.N (II)I
      // 78c: istore 11
      // 78e: goto 288
      // 791: ldc2_w 885423928
      // 794: l2i
      // 795: ldc_w 560402910
      // 798: ixor
      // 799: istore 11
      // 79b: iload 11
      // 79d: ldc_w -441652188
      // 7a0: i2l
      // 7a1: ldc_w 1140328248
      // 7a4: i2l
      // 7a5: lxor
      // 7a6: l2i
      // 7a7: invokestatic com/nnpg/aliceclient/access/b/lu.O (II)I
      // 7aa: istore 11
      // 7ac: goto 2a4
      // 7af: ldc_w -543452684
      // 7b2: i2l
      // 7b3: ldc_w -1493216307
      // 7b6: i2l
      // 7b7: lxor
      // 7b8: l2i
      // 7b9: ldc_w -115720218
      // 7bc: isub
      // 7bd: ldc2_w 1368673529
      // 7c0: l2i
      // 7c1: ldc_w 902484203
      // 7c4: ixor
      // 7c5: iadd
      // 7c6: ldc2_w 214356526
      // 7c9: l2i
      // 7ca: ldc_w 94714195
      // 7cd: ixor
      // 7ce: ixor
      // 7cf: ldc2_w 628969597
      // 7d2: l2i
      // 7d3: ldc_w -934616386
      // 7d6: ixor
      // 7d7: imul
      // 7d8: ldc2_w -1895150009
      // 7db: l2i
      // 7dc: ldc_w 1621801690
      // 7df: ixor
      // 7e0: isub
      // 7e1: istore 11
      // 7e3: goto 2a4
      // 7e6: ldc_w 870889123
      // 7e9: i2l
      // 7ea: ldc_w -1063327402
      // 7ed: i2l
      // 7ee: lxor
      // 7ef: l2i
      // 7f0: istore 11
      // 7f2: iload 11
      // 7f4: ldc2_w -894016884
      // 7f7: l2i
      // 7f8: ldc_w -2121121674
      // 7fb: ixor
      // 7fc: invokestatic com/nnpg/aliceclient/access/b/lu.P (II)I
      // 7ff: istore 11
      // 801: goto 2d8
      // 804: ldc2_w 1338400728
      // 807: l2i
      // 808: ldc_w -819553661
      // 80b: ixor
      // 80c: istore 11
      // 80e: iload 11
      // 810: ldc_w 1067940355
      // 813: i2l
      // 814: ldc_w -1132010743
      // 817: i2l
      // 818: lxor
      // 819: l2i
      // 81a: invokestatic com/nnpg/aliceclient/access/b/lu.Q (II)I
      // 81d: istore 11
      // 81f: goto 2f0
      // 822: ldc2_w 1550359489
      // 825: l2i
      // 826: ldc_w 908216570
      // 829: ixor
      // 82a: ldc2_w 759430236
      // 82d: l2i
      // 82e: ldc_w 1710661063
      // 831: ixor
      // 832: ixor
      // 833: ldc2_w 472784201
      // 836: l2i
      // 837: ldc_w -1336773051
      // 83a: ixor
      // 83b: invokestatic java/lang/Math.max (II)I
      // 83e: ldc_w 1363456877
      // 841: i2l
      // 842: ldc_w -1786621632
      // 845: i2l
      // 846: lxor
      // 847: l2i
      // 848: imul
      // 849: ldc_w -1523277449
      // 84c: i2l
      // 84d: ldc_w -1543681780
      // 850: i2l
      // 851: lxor
      // 852: l2i
      // 853: ixor
      // 854: ldc_w -1683667391
      // 857: i2l
      // 858: ldc_w 1931484974
      // 85b: i2l
      // 85c: lxor
      // 85d: l2i
      // 85e: iadd
      // 85f: istore 11
      // 861: goto 2f0
      // 864: ldc_w 32725617
      // 867: i2l
      // 868: ldc_w -866850196
      // 86b: i2l
      // 86c: lxor
      // 86d: l2i
      // 86e: istore 11
      // 870: iload 11
      // 872: ldc2_w -348982437
      // 875: l2i
      // 876: ldc_w 375169176
      // 879: ixor
      // 87a: invokestatic com/nnpg/aliceclient/access/b/lu.R (II)I
      // 87d: istore 11
      // 87f: goto 30c
      // 882: ldc_w -34531068
      // 885: i2l
      // 886: ldc_w -1735145521
      // 889: i2l
      // 88a: lxor
      // 88b: l2i
      // 88c: istore 11
      // 88e: iload 11
      // 890: ldc_w -739715279
      // 893: i2l
      // 894: ldc_w 565146304
      // 897: i2l
      // 898: lxor
      // 899: l2i
      // 89a: invokestatic com/nnpg/aliceclient/access/b/lu.S (II)I
      // 89d: istore 11
      // 89f: goto 33c
      // 8a2: ldc2_w -1148017004
      // 8a5: l2i
      // 8a6: ldc_w 1434444094
      // 8a9: ixor
      // 8aa: ldc2_w -1703846952
      // 8ad: l2i
      // 8ae: ldc_w -1352888419
      // 8b1: ixor
      // 8b2: ixor
      // 8b3: ldc2_w 1319369420
      // 8b6: l2i
      // 8b7: ldc_w 357087980
      // 8ba: ixor
      // 8bb: iadd
      // 8bc: ldc2_w 740081370
      // 8bf: l2i
      // 8c0: ldc_w 740081374
      // 8c3: ixor
      // 8c4: idiv
      // 8c5: ldc_w 445031397
      // 8c8: i2l
      // 8c9: ldc_w -112806444
      // 8cc: i2l
      // 8cd: lxor
      // 8ce: l2i
      // 8cf: imul
      // 8d0: ldc2_w 1344119620
      // 8d3: l2i
      // 8d4: ldc_w -1490332077
      // 8d7: ixor
      // 8d8: iadd
      // 8d9: istore 11
      // 8db: goto 270
      // 8de: ldc_w 681417532
      // 8e1: i2l
      // 8e2: ldc_w 1106719552
      // 8e5: i2l
      // 8e6: lxor
      // 8e7: l2i
      // 8e8: ldc_w -882509063
      // 8eb: i2l
      // 8ec: ldc_w -714910575
      // 8ef: i2l
      // 8f0: lxor
      // 8f1: l2i
      // 8f2: iadd
      // 8f3: ldc_w 1904598315
      // 8f6: i2l
      // 8f7: ldc_w -374281086
      // 8fa: i2l
      // 8fb: lxor
      // 8fc: l2i
      // 8fd: imul
      // 8fe: ldc_w 86412277
      // 901: i2l
      // 902: ldc_w -367250853
      // 905: i2l
      // 906: lxor
      // 907: l2i
      // 908: isub
      // 909: ldc2_w -1155897958
      // 90c: l2i
      // 90d: ldc_w 786007465
      // 910: ixor
      // 911: ixor
      // 912: istore 11
      // 914: goto 2c0
      // 917: ldc_w -1684290895
      // 91a: i2l
      // 91b: ldc_w 1765277767
      // 91e: i2l
      // 91f: lxor
      // 920: l2i
      // 921: ldc_w 2096568848
      // 924: i2l
      // 925: ldc_w 2096568832
      // 928: i2l
      // 929: lxor
      // 92a: l2i
      // 92b: idiv
      // 92c: ldc_w -982810096
      // 92f: i2l
      // 930: ldc_w 1700851750
      // 933: i2l
      // 934: lxor
      // 935: l2i
      // 936: ixor
      // 937: ldc2_w -805371244
      // 93a: l2i
      // 93b: ldc_w -561413163
      // 93e: ixor
      // 93f: invokestatic java/lang/Math.max (II)I
      // 942: ldc2_w 1635134727
      // 945: l2i
      // 946: ldc_w -136348931
      // 949: ixor
      // 94a: iadd
      // 94b: ldc_w -2052220040
      // 94e: i2l
      // 94f: ldc_w 1739240428
      // 952: i2l
      // 953: lxor
      // 954: l2i
      // 955: isub
      // 956: istore 11
      // 958: goto 324
      // try (57 -> 63): 988 java/lang/IllegalArgumentException
      // try (95 -> 101): 1021 java/lang/IllegalArgumentException
      // try (172 -> 207): 1055 null
      // try (225 -> 227): 1055 null
   }

   private void i(gE param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w -1975569322
      // 003: i2l
      // 004: ldc_w -2049754456
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -93171297
      // 00d: l2i
      // 00e: ldc_w -1989349733
      // 011: ixor
      // 012: isub
      // 013: ldc_w -204113162
      // 016: i2l
      // 017: ldc_w -1475266587
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: isub
      // 01e: ldc_w 809003499
      // 021: i2l
      // 022: ldc_w -1930395826
      // 025: i2l
      // 026: lxor
      // 027: l2i
      // 028: isub
      // 029: ldc_w -1180543517
      // 02c: i2l
      // 02d: ldc_w -1280591156
      // 030: i2l
      // 031: lxor
      // 032: l2i
      // 033: ixor
      // 034: ldc_w -1449692471
      // 037: i2l
      // 038: ldc_w 1699095218
      // 03b: i2l
      // 03c: lxor
      // 03d: l2i
      // 03e: iadd
      // 03f: istore 7
      // 041: goto 181
      // 044: getstatic com/nnpg/aliceclient/access/b/od.f Lcom/google/gson/Gson;
      // 047: aload 1
      // 048: invokevirtual com/google/gson/Gson.toJsonTree (Ljava/lang/Object;)Lcom/google/gson/JsonElement;
      // 04b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 04e: astore 2
      // 04f: aload 2
      // 050: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 053: bipush 33
      // 055: aaload
      // 056: invokevirtual com/google/gson/JsonObject.remove (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 059: pop
      // 05a: aload 2
      // 05b: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 05e: bipush 37
      // 060: aaload
      // 061: invokevirtual com/google/gson/JsonObject.remove (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 064: pop
      // 065: getstatic com/nnpg/aliceclient/access/b/od.f Lcom/google/gson/Gson;
      // 068: aload 2
      // 069: invokevirtual com/google/gson/Gson.toJson (Lcom/google/gson/JsonElement;)Ljava/lang/String;
      // 06c: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 06f: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 072: astore 3
      // 073: goto 2f6
      // 076: aload 0
      // 077: getfield com/nnpg/aliceclient/access/b/od.j Lcom/nnpg/aliceclient/access/b/on;
      // 07a: aload 3
      // 07b: invokeinterface com/nnpg/aliceclient/access/b/on.protect ([B)[B 2
      // 080: astore 4
      // 082: goto 32d
      // 085: aload 3
      // 086: ldc2_w 1040794251
      // 089: l2i
      // 08a: ldc_w 1040794251
      // 08d: ixor
      // 08e: invokestatic java/util/Arrays.fill ([BB)V
      // 091: goto 35b
      // 094: nop
      // 095: ldc2_w -907014230
      // 098: l2i
      // 099: ldc_w -907014262
      // 09c: ixor
      // 09d: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0a0: bipush 30
      // 0a2: aaload
      // 0a3: bipush 32
      // 0a5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0a8: ldc2_w 1890563503160518105
      // 0ab: lxor
      // 0ac: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0af: bipush 29
      // 0b1: aaload
      // 0b2: bipush 32
      // 0b4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0b7: ldc2_w 8000094464580614565
      // 0ba: lxor
      // 0bb: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0be: bipush 40
      // 0c0: aaload
      // 0c1: bipush 32
      // 0c3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0c6: ldc2_w 3820273554168674813
      // 0c9: lxor
      // 0ca: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 0cd: bipush 34
      // 0cf: aaload
      // 0d0: bipush 32
      // 0d2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0d5: ldc2_w -7410359322730540932
      // 0d8: lxor
      // 0d9: ldc2_w 847108109
      // 0dc: l2i
      // 0dd: ldc_w 847108108
      // 0e0: ixor
      // 0e1: invokestatic com/nnpg/aliceclient/access/b/my.E (IJJJJZ)[J
      // 0e4: pop
      // 0e5: ldc2_w 1206601790
      // 0e8: l2i
      // 0e9: ldc_w 1206601788
      // 0ec: ixor
      // 0ed: invokestatic com/nnpg/aliceclient/access/b/lO.l (I)I
      // 0f0: pop
      // 0f1: astore 5
      // 0f3: goto 377
      // 0f6: aload 3
      // 0f7: ldc_w -1967835624
      // 0fa: i2l
      // 0fb: ldc_w -1967835624
      // 0fe: i2l
      // 0ff: lxor
      // 100: l2i
      // 101: invokestatic java/util/Arrays.fill ([BB)V
      // 104: aload 5
      // 106: athrow
      // 107: new com/nnpg/aliceclient/access/b/eF
      // 10a: dup
      // 10b: invokespecial com/nnpg/aliceclient/access/b/eF.<init> ()V
      // 10e: astore 5
      // 110: aload 5
      // 112: ldc2_w 1935164986
      // 115: l2i
      // 116: ldc_w 1935164987
      // 119: ixor
      // 11a: putfield com/nnpg/aliceclient/access/b/eF.a I
      // 11d: aload 5
      // 11f: invokestatic java/util/Base64.getEncoder ()Ljava/util/Base64$Encoder;
      // 122: aload 4
      // 124: invokevirtual java/util/Base64$Encoder.encodeToString ([B)Ljava/lang/String;
      // 127: putfield com/nnpg/aliceclient/access/b/eF.b Ljava/lang/String;
      // 12a: aload 4
      // 12c: ldc2_w -767404663
      // 12f: l2i
      // 130: ldc_w -767404663
      // 133: ixor
      // 134: invokestatic java/util/Arrays.fill ([BB)V
      // 137: goto 39a
      // 13a: aload 5
      // 13c: invokestatic java/util/Base64.getEncoder ()Ljava/util/Base64$Encoder;
      // 13f: aload 0
      // 140: aload 5
      // 142: getfield com/nnpg/aliceclient/access/b/eF.a I
      // 145: aload 5
      // 147: getfield com/nnpg/aliceclient/access/b/eF.b Ljava/lang/String;
      // 14a: invokevirtual com/nnpg/aliceclient/access/b/od.j (ILjava/lang/String;)[B
      // 14d: invokevirtual java/util/Base64$Encoder.encodeToString ([B)Ljava/lang/String;
      // 150: putfield com/nnpg/aliceclient/access/b/eF.c Ljava/lang/String;
      // 153: goto 3bd
      // 156: goto 3f4
      // 159: astore 6
      // 15b: new java/io/IOException
      // 15e: dup
      // 15f: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 162: bipush 39
      // 164: aaload
      // 165: aload 6
      // 167: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 16a: athrow
      // 16b: aload 0
      // 16c: invokevirtual com/nnpg/aliceclient/access/b/od.f ()Ljava/nio/file/Path;
      // 16f: getstatic com/nnpg/aliceclient/access/b/od.f Lcom/google/gson/Gson;
      // 172: aload 5
      // 174: invokevirtual com/google/gson/Gson.toJson (Ljava/lang/Object;)Ljava/lang/String;
      // 177: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 17a: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 17d: invokestatic com/nnpg/aliceclient/access/b/sa.c (Ljava/nio/file/Path;[B)V
      // 180: return
      // 181: iload 7
      // 183: tableswitch -319 1528452071 1528452072 177 -319
      // 198: iload 7
      // 19a: tableswitch -292 651386502 651386503 180 -292
      // 1b0: iload 7
      // 1b2: tableswitch -301 -1209296383 -1209296381 191 -301 -171
      // 1cc: iload 7
      // 1ce: tableswitch -221 619865537 619865538 -221 -314
      // 1e4: iload 7
      // 1e6: tableswitch -240 -844285039 -844285038 -240 140
      // 1fc: iload 7
      // 1fe: tableswitch -196 -2083471617 -2083471614 -168 -196 -147 241
      // 21c: iload 7
      // 21e: tableswitch -197 -867709515 -867709514 -197 212
      // 234: nop
      // 235: ldc_w 665873633
      // 238: i2l
      // 239: ldc_w -665873634
      // 23c: i2l
      // 23d: lxor
      // 23e: l2i
      // 23f: ldc2_w 2080609882
      // 242: l2i
      // 243: ldc_w -2080609883
      // 246: ixor
      // 247: invokestatic com/nnpg/aliceclient/access/b/G.i (II)Ljava/lang/Integer;
      // 24a: pop
      // 24b: goto 044
      // 24e: nop
      // 24f: invokestatic com/nnpg/aliceclient/access/b/gi.noop ()Lcom/nnpg/aliceclient/access/b/gi;
      // 252: pop
      // 253: ldc_w -1896017759
      // 256: i2l
      // 257: ldc_w 1477745848
      // 25a: i2l
      // 25b: lxor
      // 25c: l2i
      // 25d: istore 7
      // 25f: iload 7
      // 261: ldc2_w -1707195075
      // 264: l2i
      // 265: ldc_w -552949458
      // 268: ixor
      // 269: invokestatic com/nnpg/aliceclient/access/b/lu.c (II)I
      // 26c: istore 7
      // 26e: goto 198
      // 271: return
      // 272: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 275: bipush 38
      // 277: aaload
      // 278: bipush 32
      // 27a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 27d: ldc2_w -1564117591234402618
      // 280: lxor
      // 281: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 284: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 287: bipush 31
      // 289: aaload
      // 28a: bipush 32
      // 28c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 28f: ldc2_w 8052147504760644451
      // 292: lxor
      // 293: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 296: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 299: bipush 36
      // 29b: aaload
      // 29c: bipush 32
      // 29e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a1: ldc2_w 461479137249377121
      // 2a4: lxor
      // 2a5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2a8: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 2ab: bipush 35
      // 2ad: aaload
      // 2ae: bipush 32
      // 2b0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2b3: ldc2_w 3624586653508786257
      // 2b6: lxor
      // 2b7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ba: getstatic com/nnpg/aliceclient/access/b/od.k [Ljava/lang/String;
      // 2bd: bipush 32
      // 2bf: aaload
      // 2c0: bipush 32
      // 2c2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c5: ldc2_w 5469506587476637728
      // 2c8: lxor
      // 2c9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2cc: invokestatic com/nnpg/aliceclient/access/b/fg.g (DDDDD)D
      // 2cf: pop2
      // 2d0: ldc2_w 1071134478
      // 2d3: l2i
      // 2d4: ldc_w 1071134464
      // 2d7: ixor
      // 2d8: ldc2_w 477062616
      // 2db: l2i
      // 2dc: ldc_w 477063327
      // 2df: ixor
      // 2e0: ldc_w 1336584751
      // 2e3: i2l
      // 2e4: ldc_w 1336584751
      // 2e7: i2l
      // 2e8: lxor
      // 2e9: l2i
      // 2ea: invokestatic com/nnpg/aliceclient/access/b/ct.x (III)[I
      // 2ed: pop
      // 2ee: return
      // 2ef: nop
      // 2f0: aconst_null
      // 2f1: athrow
      // 2f2: nop
      // 2f3: pop
      // 2f4: aconst_null
      // 2f5: athrow
      // 2f6: ldc_w 2100579336
      // 2f9: i2l
      // 2fa: ldc_w -711957892
      // 2fd: i2l
      // 2fe: lxor
      // 2ff: l2i
      // 300: ldc2_w 1756891022
      // 303: l2i
      // 304: ldc_w 829264472
      // 307: ixor
      // 308: ixor
      // 309: ldc_w 1539800304
      // 30c: i2l
      // 30d: ldc_w -1927539060
      // 310: i2l
      // 311: lxor
      // 312: l2i
      // 313: isub
      // 314: ldc_w 1826269880
      // 317: i2l
      // 318: ldc_w 1826269877
      // 31b: i2l
      // 31c: lxor
      // 31d: l2i
      // 31e: idiv
      // 31f: ldc2_w -2037678267
      // 322: l2i
      // 323: ldc_w -1572032204
      // 326: ixor
      // 327: iadd
      // 328: istore 7
      // 32a: goto 198
      // 32d: ldc_w -625947297
      // 330: i2l
      // 331: ldc_w 163885470
      // 334: i2l
      // 335: lxor
      // 336: l2i
      // 337: ldc_w -1794211516
      // 33a: i2l
      // 33b: ldc_w -1702853658
      // 33e: i2l
      // 33f: lxor
      // 340: l2i
      // 341: ixor
      // 342: ldc_w -404608163
      // 345: i2l
      // 346: ldc_w -404608175
      // 349: i2l
      // 34a: lxor
      // 34b: l2i
      // 34c: idiv
      // 34d: ldc2_w 1091066788
      // 350: l2i
      // 351: ldc_w 200744568
      // 354: ixor
      // 355: ixor
      // 356: istore 7
      // 358: goto 1b0
      // 35b: ldc2_w 1756501511
      // 35e: l2i
      // 35f: ldc_w -1096931977
      // 362: ixor
      // 363: istore 7
      // 365: iload 7
      // 367: ldc2_w -1359271892
      // 36a: l2i
      // 36b: ldc_w -857642045
      // 36e: ixor
      // 36f: invokestatic com/nnpg/aliceclient/access/b/lu.d (II)I
      // 372: istore 7
      // 374: goto 1b0
      // 377: ldc2_w -1749345159
      // 37a: l2i
      // 37b: ldc_w 1323753308
      // 37e: ixor
      // 37f: ldc_w 1039369402
      // 382: i2l
      // 383: ldc_w 1163856577
      // 386: i2l
      // 387: lxor
      // 388: l2i
      // 389: imul
      // 38a: ldc_w 1970425091
      // 38d: i2l
      // 38e: ldc_w -1812480055
      // 391: i2l
      // 392: lxor
      // 393: l2i
      // 394: iadd
      // 395: istore 7
      // 397: goto 1e4
      // 39a: ldc_w -688579471
      // 39d: i2l
      // 39e: ldc_w -1305340484
      // 3a1: i2l
      // 3a2: lxor
      // 3a3: l2i
      // 3a4: ldc_w -897484437
      // 3a7: i2l
      // 3a8: ldc_w -1169016173
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: ixor
      // 3af: ldc2_w 409066508
      // 3b2: l2i
      // 3b3: ldc_w 2011015367
      // 3b6: ixor
      // 3b7: iadd
      // 3b8: istore 7
      // 3ba: goto 1fc
      // 3bd: ldc_w -1704444912
      // 3c0: i2l
      // 3c1: ldc_w -511963763
      // 3c4: i2l
      // 3c5: lxor
      // 3c6: l2i
      // 3c7: ldc_w 647256175
      // 3ca: i2l
      // 3cb: ldc_w -835903189
      // 3ce: i2l
      // 3cf: lxor
      // 3d0: l2i
      // 3d1: isub
      // 3d2: ldc_w -1289825331
      // 3d5: i2l
      // 3d6: ldc_w 1023090820
      // 3d9: i2l
      // 3da: lxor
      // 3db: l2i
      // 3dc: ixor
      // 3dd: ldc2_w 1116793112
      // 3e0: l2i
      // 3e1: ldc_w 2008287812
      // 3e4: ixor
      // 3e5: ixor
      // 3e6: ldc2_w 1424271418
      // 3e9: l2i
      // 3ea: ldc_w 265404041
      // 3ed: ixor
      // 3ee: iadd
      // 3ef: istore 7
      // 3f1: goto 1fc
      // 3f4: ldc2_w -2140542718
      // 3f7: l2i
      // 3f8: ldc_w 1658418638
      // 3fb: ixor
      // 3fc: istore 7
      // 3fe: iload 7
      // 400: ldc_w 243455434
      // 403: i2l
      // 404: ldc_w -1709949951
      // 407: i2l
      // 408: lxor
      // 409: l2i
      // 40a: invokestatic com/nnpg/aliceclient/access/b/lu.e (II)I
      // 40d: istore 7
      // 40f: goto 1fc
      // 412: ldc2_w -626343371
      // 415: l2i
      // 416: ldc_w 341382024
      // 419: ixor
      // 41a: ldc2_w 466984335
      // 41d: l2i
      // 41e: ldc_w -2063536117
      // 421: ixor
      // 422: invokestatic java/lang/Math.max (II)I
      // 425: ldc2_w 2006820848
      // 428: l2i
      // 429: ldc_w -515568498
      // 42c: ixor
      // 42d: invokestatic java/lang/Math.max (II)I
      // 430: ldc2_w -1894618658
      // 433: l2i
      // 434: ldc_w 1695800738
      // 437: ixor
      // 438: ixor
      // 439: istore 7
      // 43b: goto 1cc
      // 43e: ldc_w -1771259079
      // 441: istore 7
      // 443: iload 7
      // 445: ldc2_w 906159474
      // 448: l2i
      // 449: ldc_w 984022496
      // 44c: ixor
      // 44d: invokestatic com/nnpg/aliceclient/access/b/lu.f (II)I
      // 450: istore 7
      // 452: goto 21c
      // try (65 -> 71): 459 null
      // try (123 -> 125): 459 null
      // try (157 -> 168): 480 java/security/GeneralSecurityException
   }

   private byte[] j(int var1, String var2) throws GeneralSecurityException {
      Mac var3 = Mac.getInstance("HmacSHA256");
      var3.init(new SecretKeySpec(this.i, "HmacSHA256"));
      return var3.doFinal(("alice-state-envelope\n" + var1 + "\n" + var2).getBytes(StandardCharsets.UTF_8));
   }

   private void k(Path var1) throws IOException {
      int var4 = 1005102443;
      var4 = lu.H(var4, -1503403233);
      switch (var4) {
         case -1774497300:
            throw null;
         case -1774497299:
         default:
            Path var2 = this.h.resolve("state.invalid-" + System.currentTimeMillis() + ".json");
            var4 = 1749945452;
            var4 = lu.F(var4, -1266929138);

            while (true) {
               switch (var4) {
                  case -1798261098:
                     return;
                  case -1798261097:
                     var4 = Math.max(-805263005, 1984416893) ^ -493389084;
                     break;
                  case -1798261096:
                  default:
                     try {
                        CopyOption[] var10002 = new CopyOption[1];
                        var10002[0] = StandardCopyOption.REPLACE_EXISTING;
                        Files.move(var1, var2, var10002);
                        sa.b(var2);
                     } catch (IOException var5) {
                        var4 = -1230661257;
                        var4 = lu.G(var4, -1742429573);
                        switch (var4) {
                           case 121241830:
                              return;
                           case 121241831:
                           default:
                              Files.deleteIfExists(var1);
                              var4 = Math.max(-805263005, 1984416893) ^ -493389084;
                              continue;
                        }
                     }

                     var4 = Math.max(446744818, 784244346) - -1712461853;
                     break;
                  case -1798261095:
                     this.l();
                     return;
               }
            }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void l() {
      int var5 = 298638601;
      var5 = lu.E(var5, 110654494);
      switch (var5) {
         case -1527487828:
            uL.r(
               -1,
               2,
               0,
               2,
               0,
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(-1082130432)
            );
         case -1527487829:
         default:
            label200: {
               label180: {
                  label179: {
                     label178: {
                        Stream var1;
                        try {
                           var1 = Files.list(this.h);
                        } catch (IOException var19) {
                           var5 = -1477711197;
                           var5 = lu.D(var5, -1296758403);
                           switch (var5) {
                              case 1953285592:
                              default:
                                 break label179;
                              case 1953285593:
                                 break label178;
                           }
                        }

                        var5 = (
                                 Math.max(-672050208, -1931177504)
                                    + 1451475478
                                    + (-1675280915)
                              )
                              * 1565651549
                           ^ 768067272;
                        switch (var5) {
                           case 1391970750:
                              throw null;
                           case 1391970751:
                           default:
                              label189: {
                                 Throwable var10000;
                                 label190: {
                                    Iterator var3;
                                    try {
                                       List var2 = var1.filter(var0 -> var0.getFileName().toString().startsWith("state.invalid-"))
                                          .sorted(Comparator.<Path, String>comparing(var0 -> var0.getFileName().toString()).reversed())
                                          .skip(Long.parseUnsignedLong("fe6pbnlfragib", 32) ^ -640870429615635890L)
                                          .toList();
                                       var3 = var2.iterator();
                                    } catch (Throwable var17) {
                                       var10000 = var17;
                                       var5 = (
                                             1247870917 * -2080121477 + (607378413)
                                                ^ -977205286
                                          )
                                          + 1690129144;
                                       switch (var5) {
                                          case 1508452933:
                                             break label180;
                                          case 1508452934:
                                          default:
                                             break label190;
                                       }
                                    } catch (IOException var18) {
                                       var5 = -1477711197;
                                       var5 = lu.D(var5, -1296758403);
                                       switch (var5) {
                                          case 1953285592:
                                          default:
                                             break label179;
                                          case 1953285593:
                                             break label189;
                                       }
                                    }

                                    var5 = Math.max(-2118082335, -1794807552)
                                       + (-729357135)
                                       + 1431269790;

                                    label168:
                                    while (true) {
                                       switch (var5) {
                                          case -1092894897:
                                          default:
                                             label165: {
                                                try {
                                                   if (!var3.hasNext()) {
                                                      break label165;
                                                   }
                                                } catch (Throwable var15) {
                                                   var10000 = var15;
                                                   var5 = (
                                                         1247870917 * -2080121477 + (607378413)
                                                            ^ -977205286
                                                      )
                                                      + 1690129144;
                                                   switch (var5) {
                                                      case 1508452933:
                                                         break label180;
                                                      case 1508452934:
                                                      default:
                                                         break label168;
                                                   }
                                                } catch (IOException var16) {
                                                   var5 = -1477711197;
                                                   var5 = lu.D(var5, -1296758403);
                                                   switch (var5) {
                                                      case 1953285592:
                                                      default:
                                                         break label179;
                                                      case 1953285593:
                                                         break label189;
                                                   }
                                                }

                                                var5 = Math.max(
                                                      Math.max(115135832, 1387156296), 1951569153
                                                   )
                                                   + (1250503248);
                                                break;
                                             }

                                             var5 = 1548819267 - 1281624670 ^ -1321816138;
                                             break;
                                          case -1092894896:
                                             var5 = 1556392506;
                                             var5 = lu.B(var5, -1531539502);
                                             break label200;
                                          case -1092894895:
                                             try {
                                                Path var4 = (Path)var3.next();
                                                Files.deleteIfExists(var4);
                                             } catch (Throwable var13) {
                                                var10000 = var13;
                                                var5 = (
                                                      1247870917 * -2080121477 + (607378413)
                                                         ^ -977205286
                                                   )
                                                   + 1690129144;
                                                switch (var5) {
                                                   case 1508452933:
                                                      break label180;
                                                   case 1508452934:
                                                   default:
                                                      break label168;
                                                }
                                             } catch (IOException var14) {
                                                var5 = -1477711197;
                                                var5 = lu.D(var5, -1296758403);
                                                switch (var5) {
                                                   case 1953285592:
                                                   default:
                                                      break label179;
                                                   case 1953285593:
                                                      break label189;
                                                }
                                             }

                                             var5 = Math.max(-2118082335, -1794807552)
                                                + (-729357135)
                                                + (1431269790);
                                             break;
                                          case -1092894894:
                                             try {
                                                var1.close();
                                             } catch (IOException var11) {
                                                var5 = -1477711197;
                                                var5 = lu.D(var5, -1296758403);
                                                switch (var5) {
                                                   case 1953285592:
                                                   default:
                                                      break label179;
                                                   case 1953285593:
                                                      break label189;
                                                }
                                             }

                                             var5 = 1445944847;
                                             var5 = lu.w(var5, -1893918818);
                                             break;
                                          case -1092894892:
                                             bB.a();
                                          case -1092894893:
                                             label153: {
                                                try {
                                                   if (var1 == null) {
                                                      break label153;
                                                   }
                                                } catch (IOException var12) {
                                                   var5 = -1477711197;
                                                   var5 = lu.D(var5, -1296758403);
                                                   switch (var5) {
                                                      case 1953285592:
                                                      default:
                                                         break label179;
                                                      case 1953285593:
                                                         break label189;
                                                   }
                                                }

                                                var5 = 379863522;
                                                var5 = lu.v(var5, 1847407756);
                                                continue;
                                             }

                                             var5 = ((1445944847) * 788255737 + -1379254330)
                                                   / 11
                                                ^ -1770670535
                                                ^ 578661470;
                                       }
                                    }
                                 }

                                 Throwable var20;
                                 label144: {
                                    label143: {
                                       try {
                                          var20 = var10000;
                                          if (var1 == null) {
                                             break label143;
                                          }
                                       } catch (IOException var10) {
                                          var5 = -1477711197;
                                          var5 = lu.D(var5, -1296758403);
                                          switch (var5) {
                                             case 1953285592:
                                             default:
                                                break label179;
                                             case 1953285593:
                                                break label189;
                                          }
                                       }

                                       var5 = Math.max(-65655740, -291771731)
                                          + 1957469437
                                          - -815868291
                                          + 1525168689;
                                       break label144;
                                    }

                                    var5 = 342105309;
                                    var5 = lu.x(var5, -2013309157);
                                 }

                                 label137:
                                 while (true) {
                                    switch (var5) {
                                       case -62116621:
                                          var5 = 342105309;
                                          var5 = lu.z(var5, 675065404);
                                          break;
                                       case -62116620:
                                          try {
                                             throw var20;
                                          } catch (IOException var6) {
                                             var5 = -1477711197;
                                             var5 = lu.D(var5, -1296758403);
                                             switch (var5) {
                                                case 1953285592:
                                                default:
                                                   break label179;
                                                case 1953285593:
                                                   break label137;
                                             }
                                          }
                                       case -62116619:
                                       default:
                                          try {
                                             var1.close();
                                          } catch (Throwable var8) {
                                             var10000 = var8;
                                             var5 = (-1676318208) - 1460763099 - 1209127795;
                                             switch (var5) {
                                                case -51241807:
                                                   tk.O(2);
                                                   uA.p(
                                                      -5,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("dvacueqodm0ao", 32) ^ -6941843118004436648L),
                                                      0,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("8pqekbsfo7rtl", 32) ^ 3682207675367813045L),
                                                      100,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("e5hmttuoq3jih", 32) ^ 2511563763759566417L)
                                                   );
                                                   return;
                                                case -51241806:
                                                default:
                                                   try {
                                                      Throwable var21 = var10000;
                                                      var20.addSuppressed(var21);
                                                   } catch (IOException var7) {
                                                      var5 = -1477711197;
                                                      var5 = lu.D(var5, -1296758403);
                                                      switch (var5) {
                                                         case 1953285592:
                                                         default:
                                                            break label179;
                                                         case 1953285593:
                                                            break label137;
                                                      }
                                                   }

                                                   var5 = 342105309;
                                                   var5 = lu.A(var5, -1462050482);
                                                   continue;
                                             }
                                          } catch (IOException var9) {
                                             var5 = -1477711197;
                                             var5 = lu.D(var5, -1296758403);
                                             switch (var5) {
                                                case 1953285592:
                                                default:
                                                   break label179;
                                                case 1953285593:
                                                   break label137;
                                             }
                                          }

                                          var5 = 251250777;
                                          var5 = lu.y(var5, -2030438734);
                                          break;
                                       case -62116618:
                                          throw null;
                                    }
                                 }
                              }
                        }
                     }

                     py.w(
                        4,
                        15,
                        0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("6f2ur66sd6nbs", 32) ^ 2851863995656396156L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("be6njvk7q7gs1", 32) ^ -629391254687071359L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("33n6hjbp8nbia", 32) ^ 8204663084586610250L),
                        -1
                     );
                  }

                  var5 = 1556392506;
                  var5 = lu.C(var5, -707669625);
                  break label200;
               }

               eH.e(
                  Long.parseUnsignedLong("3uv0ol63tcvv9", 32) ^ 4574558437909102568L,
                  Long.parseUnsignedLong("620619u97jo6m", 32) ^ -6989799169183047903L,
                  Long.parseUnsignedLong("80aal7542ab7k", 32) ^ -9211737858297746187L
               );
               return;
            }

            while (true) {
               switch (var5) {
                  case -641402993:
                     iC.f(-8, 1, -1, -1);
                     oX.g(
                        (boolean)((int)-454490265L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1ceo9p3p4di5p", 32) ^ 6213570869550565561L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6epp6si0vs5d0", 32) ^ -2839758277158496864L),
                        -5
                     );
                     var5 = -892289039;
                     var5 = lu.u(var5, 2104748035);
                     break;
                  case -641402992:
                  default:
                     return;
               }
            }
      }
   }

   static {
      String[] var10000 = new String[3];
      _u("ոЉܴӟҳՍ٘վѤ҂ث߳ע֙ҴъׂܳЕոМݏԇڨӜߥҘׯܡޓչևѓوж҃ڸ", var10000, 0, 3, -1704884447);
      _s = var10000;
      b = _s[0];
      c = _s[1];
      d = _s[2];
}

}
