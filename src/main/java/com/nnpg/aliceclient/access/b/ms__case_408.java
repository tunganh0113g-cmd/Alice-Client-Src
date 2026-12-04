package com.nnpg.aliceclient.access.b;

import com.sun.jna.platform.win32.Crypt32Util;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Objects;

public final class ms implements on {
   private static final byte a = 1;
   private static final int b = 32;
   private static final int c = 12;
   private static final int d = 128;
   private static final byte[] e = "alice-file-key-protection-v1".getBytes(StandardCharsets.US_ASCII);
   private static final SecureRandom f = new SecureRandom();
   private static final Object g = new Object();
   private static final byte[] h = "ALICE-DPAPI-KEY-1\n".getBytes(StandardCharsets.US_ASCII);
   private static final boolean i = System.getProperty("os.name", "").startsWith("Windows");
   private final Path j;
private static byte[] a(byte[] var0) throws IOException {
      int var3 = -1360912718;
      var3 = fW.w(var3, 341436484);

      while (true) {
         switch (var3) {
            case 848706169:
            default:
               if (!i) {
                  var3 = -601757312;
                  var3 = fW.u(var3, 380678474);
               } else {
                  var3 = -1588576492;
                  var3 = fW.t(var3, -632889882);
               }
               break;
            case 848706170:
               jA.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9c3g8fhsh7lse", 32) ^ -3022468969218713714L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6seskp89kdipj", 32) ^ 7943105963425712947L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c62igvfpppbvi", 32) ^ -4392609443492352014L)
               );
               var3 = -179988913;
               var3 = fW.r(var3, -239899545);
               break;
            case 848706171:
               byte[] var10000;
               try {
                  byte[] var1 = Crypt32Util.cryptProtectData(var0);
                  byte[] var2 = Arrays.copyOf(h, h.length + var1.length);
                  System.arraycopy(var1, 0, var2, h.length, var1.length);
                  Arrays.fill(var1, (byte)(0));
                  var10000 = var2;
               } catch (RuntimeException | LinkageError var4) {
                  var3 = 1813695192;
                  var3 = fW.v(var3, -1505765231);
                  switch (var3) {
                     case 1258742839:
                        return mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("8qlg992ano175", 32) ^ 3654118355007964389L));
                     case 1258742840:
                     default:
                        throw new IOException("Windows key protection unavailable");
                  }
               }

               var3 = ((58005327) + (-721272142) - -1703912272 ^ -778768713)
                  - 2072286879;

               while (true) {
                  switch (var3) {
                     case 1947041095:
                     default:
                        return var10000;
                     case 1947041096:
                        nu.c(
                           0,
                           -1,
                           -1,
                           2,
                           -1,
                           8,
                           Double.longBitsToDouble(Long.parseUnsignedLong("aotr3ge38n8ae", 32) ^ -7816169211729043122L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2vjlcrpo734a8", 32) ^ 1166059424904745288L)
                        );
                        tm.t(-3, 1, 11);
                        var3 = -1256795909;
                        var3 = fW.s(var3, -269967345);
                  }
               }
            case 848706172:
               return (byte[])var0.clone();
         }
      }
   }

   public ms(Path var1) {
      this.j = Objects.requireNonNull(var1, "keyFile");
   }

   @Override
   public byte[] protect(byte[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc 182328299
      // 002: i2l
      // 003: ldc 1498136838
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: ldc 1646306950
      // 00a: i2l
      // 00b: ldc 939007955
      // 00d: i2l
      // 00e: lxor
      // 00f: l2i
      // 010: invokestatic java/lang/Math.max (II)I
      // 013: ldc2_w -3483686
      // 016: l2i
      // 017: ldc -664226930
      // 019: ixor
      // 01a: invokestatic java/lang/Math.max (II)I
      // 01d: ldc2_w 1581871228
      // 020: l2i
      // 021: ldc 1698752842
      // 023: ixor
      // 024: iadd
      // 025: ldc -12660206
      // 027: i2l
      // 028: ldc -1091664551
      // 02a: i2l
      // 02b: lxor
      // 02c: l2i
      // 02d: ixor
      // 02e: ldc2_w 2033209741
      // 031: l2i
      // 032: ldc 1787366744
      // 034: ixor
      // 035: ixor
      // 036: istore 9
      // 038: goto 1b9
      // 03b: nop
      // 03c: ldc 1520645317
      // 03e: i2l
      // 03f: ldc 446903493
      // 041: i2l
      // 042: lxor
      // 043: l2i
      // 044: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 047: ldc2_w 2126485732
      // 04a: l2i
      // 04b: ldc_w -1052796700
      // 04e: ixor
      // 04f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 052: ldc2_w 1889657227
      // 055: l2i
      // 056: ldc_w 815915403
      // 059: ixor
      // 05a: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 05d: ldc_w -980262607
      // 060: i2l
      // 061: ldc_w -980262607
      // 064: i2l
      // 065: lxor
      // 066: l2i
      // 067: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 06a: invokestatic com/nnpg/aliceclient/access/b/fl.d (FFFF)F
      // 06d: pop
      // 06e: ldc_w 961537131
      // 071: i2l
      // 072: ldc_w -961537133
      // 075: i2l
      // 076: lxor
      // 077: l2i
      // 078: ldc2_w -402201114
      // 07b: l2i
      // 07c: ldc_w -402201113
      // 07f: ixor
      // 080: ldc2_w -610324771
      // 083: l2i
      // 084: ldc_w -610324772
      // 087: ixor
      // 088: ldc2_w 315214294
      // 08b: l2i
      // 08c: ldc_w 315214258
      // 08f: ixor
      // 090: invokestatic com/nnpg/aliceclient/access/b/fg.l (IIII)I
      // 093: pop
      // 094: aload 1
      // 095: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 098: bipush 24
      // 09a: aaload
      // 09b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 09e: pop
      // 09f: aload 0
      // 0a0: ldc_w 668534796
      // 0a3: i2l
      // 0a4: ldc_w 668534797
      // 0a7: i2l
      // 0a8: lxor
      // 0a9: l2i
      // 0aa: invokevirtual com/nnpg/aliceclient/access/b/ms.b (Z)[B
      // 0ad: astore 2
      // 0ae: ldc_w 1299944489
      // 0b1: i2l
      // 0b2: ldc_w 1299944485
      // 0b5: i2l
      // 0b6: lxor
      // 0b7: l2i
      // 0b8: newarray 8
      // 0ba: astore 3
      // 0bb: getstatic com/nnpg/aliceclient/access/b/ms.f Ljava/security/SecureRandom;
      // 0be: aload 3
      // 0bf: invokevirtual java/security/SecureRandom.nextBytes ([B)V
      // 0c2: goto 3c8
      // 0c5: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 0c8: bipush 26
      // 0ca: aaload
      // 0cb: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 0ce: astore 4
      // 0d0: aload 4
      // 0d2: ldc_w -1552294061
      // 0d5: i2l
      // 0d6: ldc_w -1552294062
      // 0d9: i2l
      // 0da: lxor
      // 0db: l2i
      // 0dc: new javax/crypto/spec/SecretKeySpec
      // 0df: dup
      // 0e0: aload 2
      // 0e1: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 0e4: bipush 25
      // 0e6: aaload
      // 0e7: invokespecial javax/crypto/spec/SecretKeySpec.<init> ([BLjava/lang/String;)V
      // 0ea: new javax/crypto/spec/GCMParameterSpec
      // 0ed: dup
      // 0ee: ldc2_w 915598930
      // 0f1: l2i
      // 0f2: ldc_w 915599058
      // 0f5: ixor
      // 0f6: aload 3
      // 0f7: invokespecial javax/crypto/spec/GCMParameterSpec.<init> (I[B)V
      // 0fa: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 0fd: aload 4
      // 0ff: getstatic com/nnpg/aliceclient/access/b/ms.e [B
      // 102: invokevirtual javax/crypto/Cipher.updateAAD ([B)V
      // 105: aload 4
      // 107: aload 1
      // 108: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 10b: astore 5
      // 10d: ldc_w 1404183611
      // 110: i2l
      // 111: ldc_w 1404183606
      // 114: i2l
      // 115: lxor
      // 116: l2i
      // 117: aload 5
      // 119: arraylength
      // 11a: iadd
      // 11b: newarray 8
      // 11d: astore 6
      // 11f: aload 6
      // 121: ldc2_w 1265641176
      // 124: l2i
      // 125: ldc_w 1265641176
      // 128: ixor
      // 129: ldc2_w 1060877309
      // 12c: l2i
      // 12d: ldc_w 1060877308
      // 130: ixor
      // 131: bastore
      // 132: aload 3
      // 133: ldc2_w 1921717443
      // 136: l2i
      // 137: ldc_w 1921717443
      // 13a: ixor
      // 13b: aload 6
      // 13d: ldc2_w 1591002743
      // 140: l2i
      // 141: ldc_w 1591002742
      // 144: ixor
      // 145: ldc_w 2100524544
      // 148: i2l
      // 149: ldc_w 2100524556
      // 14c: i2l
      // 14d: lxor
      // 14e: l2i
      // 14f: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 152: aload 5
      // 154: ldc2_w -518102173
      // 157: l2i
      // 158: ldc_w -518102173
      // 15b: ixor
      // 15c: aload 6
      // 15e: ldc_w -280262899
      // 161: i2l
      // 162: ldc_w -280262912
      // 165: i2l
      // 166: lxor
      // 167: l2i
      // 168: aload 5
      // 16a: arraylength
      // 16b: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 16e: aload 5
      // 170: ldc2_w 341595436
      // 173: l2i
      // 174: ldc_w 341595436
      // 177: ixor
      // 178: invokestatic java/util/Arrays.fill ([BB)V
      // 17b: aload 6
      // 17d: astore 7
      // 17f: goto 3e8
      // 182: aload 2
      // 183: ldc_w -549638502
      // 186: i2l
      // 187: ldc_w -549638502
      // 18a: i2l
      // 18b: lxor
      // 18c: l2i
      // 18d: invokestatic java/util/Arrays.fill ([BB)V
      // 190: aload 7
      // 192: areturn
      // 193: astore 4
      // 195: new java/io/IOException
      // 198: dup
      // 199: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 19c: bipush 29
      // 19e: aaload
      // 19f: aload 4
      // 1a1: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1a4: athrow
      // 1a5: astore 8
      // 1a7: goto 406
      // 1aa: aload 2
      // 1ab: ldc2_w 2067239734
      // 1ae: l2i
      // 1af: ldc_w 2067239734
      // 1b2: ixor
      // 1b3: invokestatic java/util/Arrays.fill ([BB)V
      // 1b6: aload 8
      // 1b8: athrow
      // 1b9: iload 9
      // 1bb: tableswitch -295 -1031055084 -1031055083 -384 -295
      // 1d0: iload 9
      // 1d2: tableswitch -269 304219260 304219261 118 -269
      // 1e8: iload 9
      // 1ea: tableswitch -104 -1750332781 -1750332780 236 -104
      // 200: iload 9
      // 202: tableswitch -111 295260500 295260501 -111 215
      // 218: iload 9
      // 21a: tableswitch -117 -258532016 -258532015 -117 277
      // 230: iload 9
      // 232: tableswitch -136 -217610335 -217610334 -136 22
      // 248: ldc2_w -141607628
      // 24b: l2i
      // 24c: ldc_w -141607600
      // 24f: ixor
      // 250: ldc_w -279598031
      // 253: i2l
      // 254: ldc_w -279598032
      // 257: i2l
      // 258: lxor
      // 259: l2i
      // 25a: ldc2_w -1634895798
      // 25d: l2i
      // 25e: ldc_w -1634895797
      // 261: ixor
      // 262: ldc2_w -934762835
      // 265: l2i
      // 266: ldc_w -934762835
      // 269: ixor
      // 26a: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 26d: ldc2_w -1580774646
      // 270: l2i
      // 271: ldc_w -1639494902
      // 274: ixor
      // 275: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 278: ldc2_w 507473231
      // 27b: l2i
      // 27c: ldc_w 507473229
      // 27f: ixor
      // 280: ldc_w -2051707862
      // 283: i2l
      // 284: ldc_w -2051707872
      // 287: i2l
      // 288: lxor
      // 289: l2i
      // 28a: ldc_w -984976908
      // 28d: i2l
      // 28e: ldc_w 984988988
      // 291: i2l
      // 292: lxor
      // 293: l2i
      // 294: ldc2_w 681962604
      // 297: l2i
      // 298: ldc_w 681962611
      // 29b: ixor
      // 29c: ldc2_w -1599008948
      // 29f: l2i
      // 2a0: ldc_w -1599008948
      // 2a3: ixor
      // 2a4: ldc2_w -1466535623
      // 2a7: l2i
      // 2a8: ldc_w -1466535623
      // 2ab: ixor
      // 2ac: invokestatic com/nnpg/aliceclient/access/b/kF.j (IZZFFIIIIII)I
      // 2af: pop
      // 2b0: ldc2_w 1241990058
      // 2b3: l2i
      // 2b4: ldc_w -1241990058
      // 2b7: ixor
      // 2b8: ldc2_w 1398642997
      // 2bb: l2i
      // 2bc: ldc_w 1398643007
      // 2bf: ixor
      // 2c0: ldc_w 1139016371
      // 2c3: i2l
      // 2c4: ldc_w -1139016372
      // 2c7: i2l
      // 2c8: lxor
      // 2c9: l2i
      // 2ca: ldc2_w 2084321454
      // 2cd: l2i
      // 2ce: ldc_w 2084321455
      // 2d1: ixor
      // 2d2: invokestatic com/nnpg/aliceclient/access/b/cR.m (IIII)[B
      // 2d5: areturn
      // 2d6: nop
      // 2d7: aconst_null
      // 2d8: athrow
      // 2d9: pop
      // 2da: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 2dd: bipush 28
      // 2df: aaload
      // 2e0: bipush 32
      // 2e2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2e5: ldc2_w 3920229076727575218
      // 2e8: lxor
      // 2e9: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 2ec: bipush 23
      // 2ee: aaload
      // 2ef: bipush 32
      // 2f1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2f4: ldc2_w 3010967476212390993
      // 2f7: lxor
      // 2f8: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 2fb: bipush 21
      // 2fd: aaload
      // 2fe: bipush 32
      // 300: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 303: ldc2_w 4933513372452198602
      // 306: lxor
      // 307: invokestatic com/nnpg/aliceclient/access/b/eH.K (JJJ)I
      // 30a: pop
      // 30b: ldc2_w -106731213
      // 30e: l2i
      // 30f: ldc_w -106731213
      // 312: ixor
      // 313: ldc2_w -1740595853
      // 316: l2i
      // 317: ldc_w 1740595855
      // 31a: ixor
      // 31b: ldc2_w -1562933103
      // 31e: l2i
      // 31f: ldc_w -1562933101
      // 322: ixor
      // 323: ldc2_w 1160128422
      // 326: l2i
      // 327: ldc_w 1160128428
      // 32a: ixor
      // 32b: invokestatic com/nnpg/aliceclient/access/b/kN.t (IIII)[B
      // 32e: areturn
      // 32f: nop
      // 330: ldc2_w 649340344
      // 333: l2i
      // 334: ldc_w 649340345
      // 337: ixor
      // 338: ldc_w -151592151
      // 33b: i2l
      // 33c: ldc_w -151592152
      // 33f: i2l
      // 340: lxor
      // 341: l2i
      // 342: ldc_w -326219177
      // 345: i2l
      // 346: ldc_w -326219178
      // 349: i2l
      // 34a: lxor
      // 34b: l2i
      // 34c: ldc2_w 105682504
      // 34f: l2i
      // 350: ldc_w 105682504
      // 353: ixor
      // 354: ldc_w -1221045860
      // 357: i2l
      // 358: ldc_w -1221045860
      // 35b: i2l
      // 35c: lxor
      // 35d: l2i
      // 35e: ldc_w -106990432
      // 361: i2l
      // 362: ldc_w -106990432
      // 365: i2l
      // 366: lxor
      // 367: l2i
      // 368: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 36b: ldc2_w 1241821292
      // 36e: l2i
      // 36f: ldc_w -175853460
      // 372: ixor
      // 373: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 376: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 379: bipush 22
      // 37b: aaload
      // 37c: bipush 32
      // 37e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 381: ldc2_w 3004740590876808320
      // 384: lxor
      // 385: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 388: ldc_w -1699154235
      // 38b: i2l
      // 38c: ldc_w -1699154236
      // 38f: i2l
      // 390: lxor
      // 391: l2i
      // 392: ldc_w -808213727
      // 395: i2l
      // 396: ldc_w -808213728
      // 399: i2l
      // 39a: lxor
      // 39b: l2i
      // 39c: invokestatic com/nnpg/aliceclient/access/b/hD.o (ZZZZIFFDZZ)I
      // 39f: pop
      // 3a0: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3a3: bipush 27
      // 3a5: aaload
      // 3a6: bipush 32
      // 3a8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3ab: ldc2_w 8315572670133965588
      // 3ae: lxor
      // 3af: ldc2_w -954669234
      // 3b2: l2i
      // 3b3: ldc_w 954669232
      // 3b6: ixor
      // 3b7: ldc_w 2120001510
      // 3ba: i2l
      // 3bb: ldc_w 2120001510
      // 3be: i2l
      // 3bf: lxor
      // 3c0: l2i
      // 3c1: invokestatic com/nnpg/aliceclient/access/b/ma.f (JIZ)J
      // 3c4: pop2
      // 3c5: goto 1a5
      // 3c8: ldc_w 1204709388
      // 3cb: i2l
      // 3cc: ldc_w -1072859845
      // 3cf: i2l
      // 3d0: lxor
      // 3d1: l2i
      // 3d2: istore 9
      // 3d4: iload 9
      // 3d6: ldc_w 1791631533
      // 3d9: i2l
      // 3da: ldc_w -1444986564
      // 3dd: i2l
      // 3de: lxor
      // 3df: l2i
      // 3e0: invokestatic com/nnpg/aliceclient/access/b/fW.o (II)I
      // 3e3: istore 9
      // 3e5: goto 1d0
      // 3e8: ldc2_w 1675383828
      // 3eb: l2i
      // 3ec: ldc_w 2115851930
      // 3ef: ixor
      // 3f0: istore 9
      // 3f2: iload 9
      // 3f4: ldc_w -1027943264
      // 3f7: i2l
      // 3f8: ldc_w 2133599622
      // 3fb: i2l
      // 3fc: lxor
      // 3fd: l2i
      // 3fe: invokestatic com/nnpg/aliceclient/access/b/fW.p (II)I
      // 401: istore 9
      // 403: goto 1e8
      // 406: ldc2_w 695573873
      // 409: l2i
      // 40a: ldc_w 1204257404
      // 40d: ixor
      // 40e: istore 9
      // 410: iload 9
      // 412: ldc2_w 2040073937
      // 415: l2i
      // 416: ldc_w 808020566
      // 419: ixor
      // 41a: invokestatic com/nnpg/aliceclient/access/b/fW.q (II)I
      // 41d: istore 9
      // 41f: goto 230
      // 422: ldc2_w 1305799078
      // 425: l2i
      // 426: ldc_w -97728547
      // 429: ixor
      // 42a: ldc2_w 1061739539
      // 42d: l2i
      // 42e: ldc_w 2091087158
      // 431: ixor
      // 432: imul
      // 433: ldc_w 910930459
      // 436: i2l
      // 437: ldc_w -459727329
      // 43a: i2l
      // 43b: lxor
      // 43c: l2i
      // 43d: invokestatic java/lang/Math.max (II)I
      // 440: ldc2_w -845069835
      // 443: l2i
      // 444: ldc_w 243479971
      // 447: ixor
      // 448: isub
      // 449: ldc2_w 1022872766
      // 44c: l2i
      // 44d: ldc_w 362240190
      // 450: ixor
      // 451: ixor
      // 452: ldc2_w -1955398397
      // 455: l2i
      // 456: ldc_w -384396320
      // 459: ixor
      // 45a: iadd
      // 45b: istore 9
      // 45d: goto 200
      // 460: ldc_w -953057816
      // 463: i2l
      // 464: ldc_w -1976129115
      // 467: i2l
      // 468: lxor
      // 469: l2i
      // 46a: ldc2_w 1206861734
      // 46d: l2i
      // 46e: ldc_w 1206861738
      // 471: ixor
      // 472: idiv
      // 473: ldc_w -394864566
      // 476: i2l
      // 477: ldc_w 1984308164
      // 47a: i2l
      // 47b: lxor
      // 47c: l2i
      // 47d: iadd
      // 47e: ldc2_w 2037078047
      // 481: l2i
      // 482: ldc_w -96873856
      // 485: ixor
      // 486: ixor
      // 487: ldc2_w 674376030
      // 48a: l2i
      // 48b: ldc_w 520454926
      // 48e: ixor
      // 48f: isub
      // 490: istore 9
      // 492: goto 218
      // try (111 -> 208): 494 java/security/GeneralSecurityException
      // try (111 -> 208): 527 null
      // try (218 -> 229): 527 null
   }

   @Override
   public byte[] unprotect(byte[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 1687171276
      // 003: i2l
      // 004: ldc_w -290994433
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w 2088286371
      // 00d: i2l
      // 00e: ldc_w 1853966004
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: iadd
      // 015: ldc_w 1253289782
      // 018: i2l
      // 019: ldc_w 1576683404
      // 01c: i2l
      // 01d: lxor
      // 01e: l2i
      // 01f: ixor
      // 020: istore 6
      // 022: goto 1a4
      // 025: aload 1
      // 026: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 029: bipush 57
      // 02b: aaload
      // 02c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02f: pop
      // 030: aload 1
      // 031: arraylength
      // 032: ldc_w 382995914
      // 035: i2l
      // 036: ldc_w 382995927
      // 039: i2l
      // 03a: lxor
      // 03b: l2i
      // 03c: if_icmplt 26e
      // 03f: goto 28c
      // 042: aload 1
      // 043: ldc2_w -1876051778
      // 046: l2i
      // 047: ldc_w -1876051778
      // 04a: ixor
      // 04b: baload
      // 04c: ldc_w 154777905
      // 04f: i2l
      // 050: ldc_w 154777904
      // 053: i2l
      // 054: lxor
      // 055: l2i
      // 056: if_icmpeq 2b8
      // 059: goto 2e8
      // 05c: new com/nnpg/aliceclient/access/b/sF
      // 05f: dup
      // 060: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 063: bipush 54
      // 065: aaload
      // 066: invokespecial com/nnpg/aliceclient/access/b/sF.<init> (Ljava/lang/String;)V
      // 069: athrow
      // 06a: aload 0
      // 06b: ldc_w 679978433
      // 06e: i2l
      // 06f: ldc_w 679978433
      // 072: i2l
      // 073: lxor
      // 074: l2i
      // 075: invokevirtual com/nnpg/aliceclient/access/b/ms.b (Z)[B
      // 078: astore 2
      // 079: goto 304
      // 07c: nop
      // 07d: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 080: bipush 59
      // 082: aaload
      // 083: bipush 32
      // 085: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 088: ldc2_w 832017076270074088
      // 08b: lxor
      // 08c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 08f: invokestatic com/nnpg/aliceclient/access/b/qk.g (D)Ljava/lang/Integer;
      // 092: pop
      // 093: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 096: bipush 26
      // 098: aaload
      // 099: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 09c: astore 3
      // 09d: aload 3
      // 09e: ldc_w 217934521
      // 0a1: i2l
      // 0a2: ldc_w 217934523
      // 0a5: i2l
      // 0a6: lxor
      // 0a7: l2i
      // 0a8: new javax/crypto/spec/SecretKeySpec
      // 0ab: dup
      // 0ac: aload 2
      // 0ad: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 0b0: bipush 25
      // 0b2: aaload
      // 0b3: invokespecial javax/crypto/spec/SecretKeySpec.<init> ([BLjava/lang/String;)V
      // 0b6: new javax/crypto/spec/GCMParameterSpec
      // 0b9: dup
      // 0ba: ldc_w -1432651902
      // 0bd: i2l
      // 0be: ldc_w -1432652030
      // 0c1: i2l
      // 0c2: lxor
      // 0c3: l2i
      // 0c4: aload 1
      // 0c5: ldc_w 1138735501
      // 0c8: i2l
      // 0c9: ldc_w 1138735500
      // 0cc: i2l
      // 0cd: lxor
      // 0ce: l2i
      // 0cf: ldc_w 965995416
      // 0d2: i2l
      // 0d3: ldc_w 965995412
      // 0d6: i2l
      // 0d7: lxor
      // 0d8: l2i
      // 0d9: invokespecial javax/crypto/spec/GCMParameterSpec.<init> (I[BII)V
      // 0dc: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 0df: aload 3
      // 0e0: getstatic com/nnpg/aliceclient/access/b/ms.e [B
      // 0e3: invokevirtual javax/crypto/Cipher.updateAAD ([B)V
      // 0e6: aload 3
      // 0e7: aload 1
      // 0e8: ldc2_w -761762213
      // 0eb: l2i
      // 0ec: ldc_w -761762218
      // 0ef: ixor
      // 0f0: aload 1
      // 0f1: arraylength
      // 0f2: ldc2_w -653221131
      // 0f5: l2i
      // 0f6: ldc_w -653221132
      // 0f9: ixor
      // 0fa: isub
      // 0fb: ldc2_w 2136025066
      // 0fe: l2i
      // 0ff: ldc_w 2136025062
      // 102: ixor
      // 103: isub
      // 104: invokevirtual javax/crypto/Cipher.doFinal ([BII)[B
      // 107: astore 4
      // 109: goto 33f
      // 10c: aload 2
      // 10d: ldc2_w -691139442
      // 110: l2i
      // 111: ldc_w -691139442
      // 114: ixor
      // 115: invokestatic java/util/Arrays.fill ([BB)V
      // 118: aload 4
      // 11a: areturn
      // 11b: astore 3
      // 11c: new com/nnpg/aliceclient/access/b/sF
      // 11f: dup
      // 120: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 123: bipush 61
      // 125: aaload
      // 126: aload 3
      // 127: invokespecial com/nnpg/aliceclient/access/b/sF.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12a: athrow
      // 12b: astore 5
      // 12d: goto 360
      // 130: nop
      // 131: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 134: bipush 55
      // 136: aaload
      // 137: bipush 32
      // 139: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 13c: ldc2_w 1403417018079137979
      // 13f: lxor
      // 140: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 143: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 146: bipush 58
      // 148: aaload
      // 149: bipush 32
      // 14b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 14e: ldc2_w -4735459173098106307
      // 151: lxor
      // 152: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 155: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 158: bipush 56
      // 15a: aaload
      // 15b: bipush 32
      // 15d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 160: ldc2_w 5084547689493305579
      // 163: lxor
      // 164: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 167: invokestatic com/nnpg/aliceclient/access/b/iB.e (DDD)I
      // 16a: pop
      // 16b: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 16e: bipush 53
      // 170: aaload
      // 171: bipush 32
      // 173: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 176: ldc2_w -8349699786365791914
      // 179: lxor
      // 17a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 17d: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 180: bipush 60
      // 182: aaload
      // 183: bipush 32
      // 185: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 188: ldc2_w 6773528803691117428
      // 18b: lxor
      // 18c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 18f: invokestatic com/nnpg/aliceclient/access/b/ei.b (DD)Z
      // 192: pop
      // 193: aload 2
      // 194: ldc_w 1816420897
      // 197: i2l
      // 198: ldc_w 1816420897
      // 19b: i2l
      // 19c: lxor
      // 19d: l2i
      // 19e: invokestatic java/util/Arrays.fill ([BB)V
      // 1a1: aload 5
      // 1a3: athrow
      // 1a4: iload 6
      // 1a6: tableswitch -385 -1971839764 -1971839760 -356 -316 154 -330 -385
      // 1c8: iload 6
      // 1ca: tableswitch -311 720530233 720530234 -311 -334
      // 1e0: iload 6
      // 1e2: tableswitch -214 1342548486 1342548487 129 -214
      // 1f8: iload 6
      // 1fa: tableswitch -223 503093067 503093068 -223 108
      // 210: iload 6
      // 212: tableswitch -231 795562069 795562070 -231 88
      // 228: iload 6
      // 22a: tableswitch -151 959066745 959066746 -250 -151
      // 240: ldc2_w 1201441924
      // 243: l2i
      // 244: ldc_w -1201448519
      // 247: ixor
      // 248: ldc2_w -656217787
      // 24b: l2i
      // 24c: ldc_w -656217788
      // 24f: ixor
      // 250: invokestatic com/nnpg/aliceclient/access/b/dz.k (II)J
      // 253: pop2
      // 254: invokestatic com/nnpg/aliceclient/access/b/hS.b ()Ljava/util/Set;
      // 257: pop
      // 258: ldc2_w -361647530
      // 25b: l2i
      // 25c: ldc_w -361647530
      // 25f: ixor
      // 260: newarray 8
      // 262: areturn
      // 263: nop
      // 264: aconst_null
      // 265: athrow
      // 266: nop
      // 267: pop
      // 268: aconst_null
      // 269: athrow
      // 26a: nop
      // 26b: pop
      // 26c: aconst_null
      // 26d: athrow
      // 26e: ldc_w 947939049
      // 271: i2l
      // 272: ldc_w 513393267
      // 275: i2l
      // 276: lxor
      // 277: l2i
      // 278: istore 6
      // 27a: iload 6
      // 27c: ldc2_w 2022036314
      // 27f: l2i
      // 280: ldc_w -1805898464
      // 283: ixor
      // 284: invokestatic com/nnpg/aliceclient/access/b/fW.a (II)I
      // 287: istore 6
      // 289: goto 1a4
      // 28c: ldc_w -558659713
      // 28f: i2l
      // 290: ldc_w -285331728
      // 293: i2l
      // 294: lxor
      // 295: l2i
      // 296: ldc2_w -1411758454
      // 299: l2i
      // 29a: ldc_w -2117421840
      // 29d: ixor
      // 29e: iadd
      // 29f: ldc2_w -1276825317
      // 2a2: l2i
      // 2a3: ldc_w 919618456
      // 2a6: ixor
      // 2a7: imul
      // 2a8: ldc_w -1891315509
      // 2ab: i2l
      // 2ac: ldc_w 1594781028
      // 2af: i2l
      // 2b0: lxor
      // 2b1: l2i
      // 2b2: isub
      // 2b3: istore 6
      // 2b5: goto 1a4
      // 2b8: ldc_w -793414015
      // 2bb: i2l
      // 2bc: ldc_w 1517385509
      // 2bf: i2l
      // 2c0: lxor
      // 2c1: l2i
      // 2c2: ldc_w 707052124
      // 2c5: i2l
      // 2c6: ldc_w 707052119
      // 2c9: i2l
      // 2ca: lxor
      // 2cb: l2i
      // 2cc: idiv
      // 2cd: ldc_w -235566370
      // 2d0: i2l
      // 2d1: ldc_w 1194175615
      // 2d4: i2l
      // 2d5: lxor
      // 2d6: l2i
      // 2d7: imul
      // 2d8: ldc_w 748056067
      // 2db: i2l
      // 2dc: ldc_w -773310339
      // 2df: i2l
      // 2e0: lxor
      // 2e1: l2i
      // 2e2: iadd
      // 2e3: istore 6
      // 2e5: goto 1a4
      // 2e8: ldc2_w 1093319124
      // 2eb: l2i
      // 2ec: ldc_w 1731403086
      // 2ef: ixor
      // 2f0: istore 6
      // 2f2: iload 6
      // 2f4: ldc2_w 834557695
      // 2f7: l2i
      // 2f8: ldc_w 1968676295
      // 2fb: ixor
      // 2fc: invokestatic com/nnpg/aliceclient/access/b/fW.b (II)I
      // 2ff: istore 6
      // 301: goto 1a4
      // 304: ldc2_w -1256612069
      // 307: l2i
      // 308: ldc_w -1530890461
      // 30b: ixor
      // 30c: ldc2_w -654331708
      // 30f: l2i
      // 310: ldc_w 1453527081
      // 313: ixor
      // 314: invokestatic java/lang/Math.max (II)I
      // 317: ldc_w -1335129667
      // 31a: i2l
      // 31b: ldc_w 2120913936
      // 31e: i2l
      // 31f: lxor
      // 320: l2i
      // 321: invokestatic java/lang/Math.max (II)I
      // 324: ldc2_w 1570462281
      // 327: l2i
      // 328: ldc_w 761891187
      // 32b: ixor
      // 32c: invokestatic java/lang/Math.max (II)I
      // 32f: ldc_w -1009780236
      // 332: i2l
      // 333: ldc_w -2049994251
      // 336: i2l
      // 337: lxor
      // 338: l2i
      // 339: isub
      // 33a: istore 6
      // 33c: goto 1c8
      // 33f: ldc2_w -190995061
      // 342: l2i
      // 343: ldc_w -833265627
      // 346: ixor
      // 347: ldc2_w 803574064
      // 34a: l2i
      // 34b: ldc_w 803574079
      // 34e: ixor
      // 34f: idiv
      // 350: ldc_w -1316455696
      // 353: i2l
      // 354: ldc_w -40758441
      // 357: i2l
      // 358: lxor
      // 359: l2i
      // 35a: iadd
      // 35b: istore 6
      // 35d: goto 1e0
      // 360: ldc_w -349923271
      // 363: i2l
      // 364: ldc_w -868245978
      // 367: i2l
      // 368: lxor
      // 369: l2i
      // 36a: ldc_w 950231842
      // 36d: i2l
      // 36e: ldc_w -793749987
      // 371: i2l
      // 372: lxor
      // 373: l2i
      // 374: imul
      // 375: ldc2_w 1303599450
      // 378: l2i
      // 379: ldc_w -146851916
      // 37c: ixor
      // 37d: isub
      // 37e: ldc_w -76995958
      // 381: i2l
      // 382: ldc_w -736651699
      // 385: i2l
      // 386: lxor
      // 387: l2i
      // 388: iadd
      // 389: istore 6
      // 38b: goto 228
      // 38e: ldc2_w 1232900825
      // 391: l2i
      // 392: ldc_w -1241393565
      // 395: ixor
      // 396: istore 6
      // 398: iload 6
      // 39a: ldc2_w -745068885
      // 39d: l2i
      // 39e: ldc_w -934003920
      // 3a1: ixor
      // 3a2: invokestatic com/nnpg/aliceclient/access/b/fW.c (II)I
      // 3a5: istore 6
      // 3a7: goto 1f8
      // 3aa: ldc2_w 1139282428
      // 3ad: l2i
      // 3ae: ldc_w -1542630359
      // 3b1: ixor
      // 3b2: istore 6
      // 3b4: iload 6
      // 3b6: ldc2_w -1011458128
      // 3b9: l2i
      // 3ba: ldc_w 1593472505
      // 3bd: ixor
      // 3be: invokestatic com/nnpg/aliceclient/access/b/fW.d (II)I
      // 3c1: istore 6
      // 3c3: goto 210
      // try (80 -> 146): 418 java/security/GeneralSecurityException
      // try (80 -> 146): 431 null
      // try (154 -> 165): 431 null
   }

   private byte[] b(boolean param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 611620274
      // 003: l2i
      // 004: ldc_w -952559426
      // 007: ixor
      // 008: istore 10
      // 00a: iload 10
      // 00c: ldc2_w 2125383914
      // 00f: l2i
      // 010: ldc_w -495190183
      // 013: ixor
      // 014: invokestatic com/nnpg/aliceclient/access/b/fW.ai (II)I
      // 017: istore 10
      // 019: goto 137
      // 01c: getstatic com/nnpg/aliceclient/access/b/ms.g Ljava/lang/Object;
      // 01f: dup
      // 020: astore 2
      // 021: monitorenter
      // 022: goto 593
      // 025: aload 0
      // 026: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 029: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 02e: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 033: astore 3
      // 034: aload 3
      // 035: ifnull 5b1
      // 038: goto 5cd
      // 03b: aload 3
      // 03c: invokestatic com/nnpg/aliceclient/access/b/sa.a (Ljava/nio/file/Path;)V
      // 03f: goto 5fd
      // 042: aload 0
      // 043: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 046: new java/lang/StringBuilder
      // 049: dup
      // 04a: invokespecial java/lang/StringBuilder.<init> ()V
      // 04d: aload 0
      // 04e: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 051: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 056: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 059: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 05c: bipush 46
      // 05e: aaload
      // 05f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 062: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 065: invokeinterface java/nio/file/Path.resolveSibling (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 06a: astore 4
      // 06c: aload 4
      // 06e: ldc_w 1703675016
      // 071: i2l
      // 072: ldc_w 1703675018
      // 075: i2l
      // 076: lxor
      // 077: l2i
      // 078: anewarray 749
      // 07b: dup
      // 07c: ldc_w -2077199670
      // 07f: i2l
      // 080: ldc_w -2077199670
      // 083: i2l
      // 084: lxor
      // 085: l2i
      // 086: getstatic java/nio/file/StandardOpenOption.CREATE Ljava/nio/file/StandardOpenOption;
      // 089: aastore
      // 08a: dup
      // 08b: ldc2_w -40396339
      // 08e: l2i
      // 08f: ldc_w -40396340
      // 092: ixor
      // 093: getstatic java/nio/file/StandardOpenOption.WRITE Ljava/nio/file/StandardOpenOption;
      // 096: aastore
      // 097: invokestatic java/nio/channels/FileChannel.open (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;
      // 09a: astore 5
      // 09c: goto 61b
      // 09f: aload 5
      // 0a1: invokevirtual java/nio/channels/FileChannel.lock ()Ljava/nio/channels/FileLock;
      // 0a4: astore 6
      // 0a6: goto 63e
      // 0a9: aload 4
      // 0ab: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 0ae: aload 0
      // 0af: iload 1
      // 0b0: invokevirtual com/nnpg/aliceclient/access/b/ms.c (Z)[B
      // 0b3: astore 7
      // 0b5: goto 65c
      // 0b8: aload 6
      // 0ba: ifnull 678
      // 0bd: goto 6a0
      // 0c0: aload 6
      // 0c2: invokevirtual java/nio/channels/FileLock.close ()V
      // 0c5: goto 6be
      // 0c8: aload 5
      // 0ca: ifnull 6dc
      // 0cd: goto 6fa
      // 0d0: aload 5
      // 0d2: invokevirtual java/nio/channels/FileChannel.close ()V
      // 0d5: goto 73e
      // 0d8: aload 2
      // 0d9: monitorexit
      // 0da: goto 771
      // 0dd: aload 7
      // 0df: areturn
      // 0e0: nop
      // 0e1: invokestatic com/nnpg/aliceclient/bridge/BuildRepairBridge.suppressVanillaMining ()Z
      // 0e4: pop
      // 0e5: astore 7
      // 0e7: aload 6
      // 0e9: ifnull 7a8
      // 0ec: goto 7d8
      // 0ef: aload 6
      // 0f1: invokevirtual java/nio/channels/FileLock.close ()V
      // 0f4: goto 802
      // 0f7: goto 819
      // 0fa: astore 8
      // 0fc: aload 7
      // 0fe: aload 8
      // 100: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 103: goto 84e
      // 106: aload 7
      // 108: athrow
      // 109: astore 6
      // 10b: aload 5
      // 10d: ifnull 883
      // 110: goto 8a3
      // 113: aload 5
      // 115: invokevirtual java/nio/channels/FileChannel.close ()V
      // 118: goto 8bf
      // 11b: goto 8df
      // 11e: astore 7
      // 120: aload 6
      // 122: aload 7
      // 124: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 127: goto 8fd
      // 12a: aload 6
      // 12c: athrow
      // 12d: astore 9
      // 12f: aload 2
      // 130: monitorexit
      // 131: goto 93f
      // 134: aload 9
      // 136: athrow
      // 137: iload 10
      // 139: tableswitch -285 -477587914 -477587913 375 -285
      // 150: iload 10
      // 152: tableswitch -301 1978394104 1978394105 -301 358
      // 168: iload 10
      // 16a: tableswitch -303 1650026945 1650026947 -303 -296 337
      // 184: iload 10
      // 186: tableswitch -231 1981757355 1981757356 381 -231
      // 19c: iload 10
      // 19e: tableswitch -245 -1290307135 -1290307134 285 -245
      // 1b4: iload 10
      // 1b6: tableswitch -254 764693776 764693782 -254 336 -230 -222 -246 -217 -238
      // 1e0: iload 10
      // 1e2: tableswitch -253 1084048846 1084048847 -258 -253
      // 1f8: iload 10
      // 1fa: tableswitch -267 -962272594 -962272591 -259 -267 -244 193
      // 218: iload 10
      // 21a: tableswitch -288 -1155355527 -1155355526 351 -288
      // 230: iload 10
      // 232: tableswitch -297 -1112731148 -1112731147 -297 331
      // 248: iload 10
      // 24a: tableswitch -311 -876709247 -876709244 -288 -303 -311 311
      // 268: iload 10
      // 26a: tableswitch -332 1384822172 1384822173 -332 416
      // 280: iload 10
      // 282: tableswitch -341 527230696 527230697 482 -341
      // 298: iload 10
      // 29a: tableswitch -358 -924689553 -924689552 629 -358
      // 2b0: invokestatic com/nnpg/aliceclient/core/event/events/GameJoinedEvent.get ()Lcom/nnpg/aliceclient/core/event/events/GameJoinedEvent;
      // 2b3: pop
      // 2b4: invokestatic com/nnpg/aliceclient/access/b/hF.c ()[B
      // 2b7: areturn
      // 2b8: nop
      // 2b9: aconst_null
      // 2ba: athrow
      // 2bb: ldc2_w -1869612316
      // 2be: l2i
      // 2bf: ldc_w 789576420
      // 2c2: ixor
      // 2c3: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2c6: ldc2_w -1329460638
      // 2c9: l2i
      // 2ca: ldc_w 1881279074
      // 2cd: ixor
      // 2ce: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2d1: ldc2_w -958907089
      // 2d4: l2i
      // 2d5: ldc_w -958907089
      // 2d8: ixor
      // 2d9: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2dc: ldc_w -1918953418
      // 2df: i2l
      // 2e0: ldc_w -816375754
      // 2e3: i2l
      // 2e4: lxor
      // 2e5: l2i
      // 2e6: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2e9: invokestatic com/nnpg/aliceclient/access/b/pc.l (FFFF)[D
      // 2ec: pop
      // 2ed: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 2f0: bipush 40
      // 2f2: aaload
      // 2f3: bipush 32
      // 2f5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2f8: ldc2_w -4109924672036540730
      // 2fb: lxor
      // 2fc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ff: invokestatic com/nnpg/aliceclient/access/b/mK.c (D)[B
      // 302: areturn
      // 303: nop
      // 304: aconst_null
      // 305: athrow
      // 306: ldc_w -784706032
      // 309: i2l
      // 30a: ldc_w -784706031
      // 30d: i2l
      // 30e: lxor
      // 30f: l2i
      // 310: ldc_w 944737461
      // 313: i2l
      // 314: ldc_w 944737461
      // 317: i2l
      // 318: lxor
      // 319: l2i
      // 31a: invokestatic com/nnpg/aliceclient/access/b/qa.e (IZ)D
      // 31d: pop2
      // 31e: ldc_w 500441837
      // 321: i2l
      // 322: ldc_w 500441853
      // 325: i2l
      // 326: lxor
      // 327: l2i
      // 328: ldc2_w -151115897
      // 32b: l2i
      // 32c: ldc_w -151115897
      // 32f: ixor
      // 330: ldc2_w -1739835071
      // 333: l2i
      // 334: ldc_w -1739835072
      // 337: ixor
      // 338: ldc_w 118617636
      // 33b: i2l
      // 33c: ldc_w 118617647
      // 33f: i2l
      // 340: lxor
      // 341: l2i
      // 342: ldc_w -1216045141
      // 345: i2l
      // 346: ldc_w -1216045142
      // 349: i2l
      // 34a: lxor
      // 34b: l2i
      // 34c: ldc2_w 386223982
      // 34f: l2i
      // 350: ldc_w 1445285742
      // 353: ixor
      // 354: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 357: ldc_w -621952223
      // 35a: i2l
      // 35b: ldc_w -1695694047
      // 35e: i2l
      // 35f: lxor
      // 360: l2i
      // 361: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 364: ldc_w -903021265
      // 367: i2l
      // 368: ldc_w -173212369
      // 36b: i2l
      // 36c: lxor
      // 36d: l2i
      // 36e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 371: invokestatic com/nnpg/aliceclient/access/b/uL.t (IIIIIFFF)[I
      // 374: pop
      // 375: invokestatic com/nnpg/aliceclient/access/b/vO.a ()[B
      // 378: areturn
      // 379: nop
      // 37a: pop
      // 37b: aconst_null
      // 37c: athrow
      // 37d: nop
      // 37e: pop
      // 37f: aconst_null
      // 380: athrow
      // 381: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 384: bipush 52
      // 386: aaload
      // 387: bipush 32
      // 389: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 38c: ldc2_w 3767903595861041452
      // 38f: lxor
      // 390: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 393: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 396: bipush 38
      // 398: aaload
      // 399: bipush 32
      // 39b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 39e: ldc2_w 4840303392257557183
      // 3a1: lxor
      // 3a2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3a5: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3a8: bipush 35
      // 3aa: aaload
      // 3ab: bipush 32
      // 3ad: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3b0: ldc2_w 2144659405986430497
      // 3b3: lxor
      // 3b4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3b7: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3ba: bipush 51
      // 3bc: aaload
      // 3bd: bipush 32
      // 3bf: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3c2: ldc2_w 5153777872375229474
      // 3c5: lxor
      // 3c6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3c9: ldc_w -1186344330
      // 3cc: i2l
      // 3cd: ldc_w -1186344329
      // 3d0: i2l
      // 3d1: lxor
      // 3d2: l2i
      // 3d3: invokestatic com/nnpg/aliceclient/access/b/jk.g (DDDDZ)Z
      // 3d6: pop
      // 3d7: ldc_w -1641088109
      // 3da: i2l
      // 3db: ldc_w -1641088109
      // 3de: i2l
      // 3df: lxor
      // 3e0: l2i
      // 3e1: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 3e4: ldc_w -1622963490
      // 3e7: i2l
      // 3e8: ldc_w -1597797666
      // 3eb: i2l
      // 3ec: lxor
      // 3ed: l2i
      // 3ee: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 3f1: ldc2_w -146641360
      // 3f4: l2i
      // 3f5: ldc_w -146641359
      // 3f8: ixor
      // 3f9: invokestatic com/nnpg/aliceclient/bridge/builtin/FovBridge.fov (FFZ)F
      // 3fc: pop
      // 3fd: ldc_w -1859261903
      // 400: i2l
      // 401: ldc_w -1859261903
      // 404: i2l
      // 405: lxor
      // 406: l2i
      // 407: newarray 8
      // 409: areturn
      // 40a: pop
      // 40b: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 40e: bipush 41
      // 410: aaload
      // 411: bipush 32
      // 413: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 416: ldc2_w -8673728571296209379
      // 419: lxor
      // 41a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 41d: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 420: bipush 36
      // 422: aaload
      // 423: bipush 32
      // 425: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 428: ldc2_w 6366951618891319614
      // 42b: lxor
      // 42c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 42f: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 432: bipush 34
      // 434: aaload
      // 435: bipush 32
      // 437: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 43a: ldc2_w -9139027484875016164
      // 43d: lxor
      // 43e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 441: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 444: bipush 42
      // 446: aaload
      // 447: bipush 32
      // 449: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 44c: ldc2_w -4681212678096101579
      // 44f: lxor
      // 450: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 453: invokestatic com/nnpg/aliceclient/access/b/rX.c (DDDD)Ljava/lang/Integer;
      // 456: pop
      // 457: ldc_w 703102944
      // 45a: i2l
      // 45b: ldc_w 703102944
      // 45e: i2l
      // 45f: lxor
      // 460: l2i
      // 461: newarray 8
      // 463: areturn
      // 464: pop
      // 465: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 468: bipush 47
      // 46a: aaload
      // 46b: bipush 32
      // 46d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 470: ldc2_w -5994362712415240929
      // 473: lxor
      // 474: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 477: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 47a: bipush 50
      // 47c: aaload
      // 47d: bipush 32
      // 47f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 482: ldc2_w 6683236043247045811
      // 485: lxor
      // 486: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 489: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 48c: bipush 49
      // 48e: aaload
      // 48f: bipush 32
      // 491: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 494: ldc2_w 6740231045475794677
      // 497: lxor
      // 498: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 49b: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 49e: bipush 37
      // 4a0: aaload
      // 4a1: bipush 32
      // 4a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4a6: ldc2_w -8466433227225471519
      // 4a9: lxor
      // 4aa: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4ad: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4b0: bipush 45
      // 4b2: aaload
      // 4b3: bipush 32
      // 4b5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4b8: ldc2_w 5170086447554155996
      // 4bb: lxor
      // 4bc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4bf: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4c2: bipush 44
      // 4c4: aaload
      // 4c5: bipush 32
      // 4c7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4ca: ldc2_w -4454089765297262774
      // 4cd: lxor
      // 4ce: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4d1: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4d4: bipush 48
      // 4d6: aaload
      // 4d7: bipush 32
      // 4d9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4dc: ldc2_w -7837623432608328106
      // 4df: lxor
      // 4e0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4e3: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4e6: bipush 43
      // 4e8: aaload
      // 4e9: bipush 32
      // 4eb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4ee: ldc2_w 3711888490943566790
      // 4f1: lxor
      // 4f2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4f5: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4f8: bipush 39
      // 4fa: aaload
      // 4fb: bipush 32
      // 4fd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 500: ldc2_w -4840805232989005776
      // 503: lxor
      // 504: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 507: invokestatic com/nnpg/aliceclient/access/b/ar.i (DDDDDDDDD)Ljava/lang/Double;
      // 50a: pop
      // 50b: invokestatic com/nnpg/aliceclient/access/b/vO.a ()[B
      // 50e: areturn
      // 50f: nop
      // 510: ldc_w -106286521
      // 513: i2l
      // 514: ldc_w -106286522
      // 517: i2l
      // 518: lxor
      // 519: l2i
      // 51a: ldc_w -2066656972
      // 51d: i2l
      // 51e: ldc_w -2066656988
      // 521: i2l
      // 522: lxor
      // 523: l2i
      // 524: ldc_w 965705417
      // 527: i2l
      // 528: ldc_w 965705409
      // 52b: i2l
      // 52c: lxor
      // 52d: l2i
      // 52e: ldc_w -1754113286
      // 531: i2l
      // 532: ldc_w -1754113288
      // 535: i2l
      // 536: lxor
      // 537: l2i
      // 538: ldc_w -408118522
      // 53b: i2l
      // 53c: ldc_w -408118490
      // 53f: i2l
      // 540: lxor
      // 541: l2i
      // 542: ldc_w 706041847
      // 545: i2l
      // 546: ldc_w 706041847
      // 549: i2l
      // 54a: lxor
      // 54b: l2i
      // 54c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 54f: ldc2_w 2031063705
      // 552: l2i
      // 553: ldc_w -972057959
      // 556: ixor
      // 557: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 55a: ldc2_w 586360575
      // 55d: l2i
      // 55e: ldc_w 1670588159
      // 561: ixor
      // 562: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 565: invokestatic com/nnpg/aliceclient/access/b/uL.e (IIIIIFFF)[I
      // 568: pop
      // 569: ldc_w 238758771
      // 56c: i2l
      // 56d: ldc_w -217740531
      // 570: i2l
      // 571: lxor
      // 572: l2i
      // 573: ldc2_w -2025425124
      // 576: l2i
      // 577: ldc_w -1669148093
      // 57a: ixor
      // 57b: isub
      // 57c: ldc2_w 185141310
      // 57f: l2i
      // 580: ldc_w -951575780
      // 583: ixor
      // 584: isub
      // 585: ldc2_w -747561262
      // 588: l2i
      // 589: ldc_w -2045385223
      // 58c: ixor
      // 58d: iadd
      // 58e: istore 10
      // 590: goto 298
      // 593: ldc2_w 167519739
      // 596: l2i
      // 597: ldc_w -1914384385
      // 59a: ixor
      // 59b: istore 10
      // 59d: iload 10
      // 59f: ldc_w -1081209705
      // 5a2: i2l
      // 5a3: ldc_w 468661897
      // 5a6: i2l
      // 5a7: lxor
      // 5a8: l2i
      // 5a9: invokestatic com/nnpg/aliceclient/access/b/fW.T (II)I
      // 5ac: istore 10
      // 5ae: goto 150
      // 5b1: ldc2_w 82601140
      // 5b4: l2i
      // 5b5: ldc_w 1317619444
      // 5b8: ixor
      // 5b9: istore 10
      // 5bb: iload 10
      // 5bd: ldc2_w -1848491371
      // 5c0: l2i
      // 5c1: ldc_w -130971799
      // 5c4: ixor
      // 5c5: invokestatic com/nnpg/aliceclient/access/b/fW.U (II)I
      // 5c8: istore 10
      // 5ca: goto 168
      // 5cd: ldc_w 1653723102
      // 5d0: i2l
      // 5d1: ldc_w -1376921244
      // 5d4: i2l
      // 5d5: lxor
      // 5d6: l2i
      // 5d7: ldc_w -1015633594
      // 5da: i2l
      // 5db: ldc_w -1015633586
      // 5de: i2l
      // 5df: lxor
      // 5e0: l2i
      // 5e1: idiv
      // 5e2: ldc_w -1200676185
      // 5e5: i2l
      // 5e6: ldc_w -582314757
      // 5e9: i2l
      // 5ea: lxor
      // 5eb: l2i
      // 5ec: ixor
      // 5ed: ldc_w -524239028
      // 5f0: i2l
      // 5f1: ldc_w 625969777
      // 5f4: i2l
      // 5f5: lxor
      // 5f6: l2i
      // 5f7: iadd
      // 5f8: istore 10
      // 5fa: goto 168
      // 5fd: ldc2_w 1936723914
      // 600: l2i
      // 601: ldc_w 957689226
      // 604: ixor
      // 605: istore 10
      // 607: iload 10
      // 609: ldc_w -525175390
      // 60c: i2l
      // 60d: ldc_w 1412642818
      // 610: i2l
      // 611: lxor
      // 612: l2i
      // 613: invokestatic com/nnpg/aliceclient/access/b/fW.V (II)I
      // 616: istore 10
      // 618: goto 168
      // 61b: ldc2_w 188770788
      // 61e: l2i
      // 61f: ldc_w -899329585
      // 622: ixor
      // 623: ldc_w -1922274929
      // 626: i2l
      // 627: ldc_w -1922274937
      // 62a: i2l
      // 62b: lxor
      // 62c: l2i
      // 62d: idiv
      // 62e: ldc_w -1639154840
      // 631: i2l
      // 632: ldc_w 276294594
      // 635: i2l
      // 636: lxor
      // 637: l2i
      // 638: ixor
      // 639: istore 10
      // 63b: goto 184
      // 63e: ldc_w 1212750499
      // 641: i2l
      // 642: ldc_w -771859044
      // 645: i2l
      // 646: lxor
      // 647: l2i
      // 648: istore 10
      // 64a: iload 10
      // 64c: ldc2_w -1518288202
      // 64f: l2i
      // 650: ldc_w 596953767
      // 653: ixor
      // 654: invokestatic com/nnpg/aliceclient/access/b/fW.W (II)I
      // 657: istore 10
      // 659: goto 19c
      // 65c: ldc2_w -1646967063
      // 65f: l2i
      // 660: ldc_w -844885074
      // 663: ixor
      // 664: istore 10
      // 666: iload 10
      // 668: ldc2_w -2005460760
      // 66b: l2i
      // 66c: ldc_w 656109051
      // 66f: ixor
      // 670: invokestatic com/nnpg/aliceclient/access/b/fW.X (II)I
      // 673: istore 10
      // 675: goto 1b4
      // 678: ldc2_w -415979809
      // 67b: l2i
      // 67c: ldc_w -1638544778
      // 67f: ixor
      // 680: ldc_w -2009293584
      // 683: i2l
      // 684: ldc_w 1112984394
      // 687: i2l
      // 688: lxor
      // 689: l2i
      // 68a: invokestatic java/lang/Math.max (II)I
      // 68d: bipush 6
      // 68f: idiv
      // 690: ldc_w -1481568317
      // 693: i2l
      // 694: ldc_w 1092064664
      // 697: i2l
      // 698: lxor
      // 699: l2i
      // 69a: isub
      // 69b: istore 10
      // 69d: goto 1b4
      // 6a0: ldc2_w 849114347
      // 6a3: l2i
      // 6a4: ldc_w 668293410
      // 6a7: ixor
      // 6a8: istore 10
      // 6aa: iload 10
      // 6ac: ldc_w -1471132572
      // 6af: i2l
      // 6b0: ldc_w 1017035484
      // 6b3: i2l
      // 6b4: lxor
      // 6b5: l2i
      // 6b6: invokestatic com/nnpg/aliceclient/access/b/fW.Y (II)I
      // 6b9: istore 10
      // 6bb: goto 1b4
      // 6be: ldc_w 102845229
      // 6c1: i2l
      // 6c2: ldc_w 2134910852
      // 6c5: i2l
      // 6c6: lxor
      // 6c7: l2i
      // 6c8: istore 10
      // 6ca: iload 10
      // 6cc: ldc2_w 1091732011
      // 6cf: l2i
      // 6d0: ldc_w -1179687561
      // 6d3: ixor
      // 6d4: invokestatic com/nnpg/aliceclient/access/b/fW.Z (II)I
      // 6d7: istore 10
      // 6d9: goto 1b4
      // 6dc: ldc2_w 631545280
      // 6df: l2i
      // 6e0: ldc_w 1068751109
      // 6e3: ixor
      // 6e4: istore 10
      // 6e6: iload 10
      // 6e8: ldc_w -1400857853
      // 6eb: i2l
      // 6ec: ldc_w -1203843223
      // 6ef: i2l
      // 6f0: lxor
      // 6f1: l2i
      // 6f2: invokestatic com/nnpg/aliceclient/access/b/fW.aa (II)I
      // 6f5: istore 10
      // 6f7: goto 1b4
      // 6fa: ldc_w 32263683
      // 6fd: i2l
      // 6fe: ldc_w 829211708
      // 701: i2l
      // 702: lxor
      // 703: l2i
      // 704: ldc2_w -570809199
      // 707: l2i
      // 708: ldc_w 1979160686
      // 70b: ixor
      // 70c: ixor
      // 70d: ldc_w 7115580
      // 710: i2l
      // 711: ldc_w 1791189956
      // 714: i2l
      // 715: lxor
      // 716: l2i
      // 717: isub
      // 718: ldc_w 92839475
      // 71b: i2l
      // 71c: ldc_w 704780360
      // 71f: i2l
      // 720: lxor
      // 721: l2i
      // 722: imul
      // 723: ldc2_w -141445922
      // 726: l2i
      // 727: ldc_w -1186383998
      // 72a: ixor
      // 72b: invokestatic java/lang/Math.max (II)I
      // 72e: ldc_w 544336342
      // 731: i2l
      // 732: ldc_w 1128081304
      // 735: i2l
      // 736: lxor
      // 737: l2i
      // 738: ixor
      // 739: istore 10
      // 73b: goto 1b4
      // 73e: ldc2_w -876637290
      // 741: l2i
      // 742: ldc_w -777463981
      // 745: ixor
      // 746: ldc2_w 1927201959
      // 749: l2i
      // 74a: ldc_w -2051586073
      // 74d: ixor
      // 74e: ixor
      // 74f: ldc2_w 1168941854
      // 752: l2i
      // 753: ldc_w -2067977203
      // 756: ixor
      // 757: isub
      // 758: ldc2_w -1843198680
      // 75b: l2i
      // 75c: ldc_w -2088545739
      // 75f: ixor
      // 760: ixor
      // 761: ldc_w -846617858
      // 764: i2l
      // 765: ldc_w -573538174
      // 768: i2l
      // 769: lxor
      // 76a: l2i
      // 76b: ixor
      // 76c: istore 10
      // 76e: goto 1b4
      // 771: ldc_w 2008522369
      // 774: i2l
      // 775: ldc_w -1774151924
      // 778: i2l
      // 779: lxor
      // 77a: l2i
      // 77b: ldc2_w -1332799446
      // 77e: l2i
      // 77f: ldc_w -872146115
      // 782: ixor
      // 783: isub
      // 784: ldc_w 1383725875
      // 787: i2l
      // 788: ldc_w -460862418
      // 78b: i2l
      // 78c: lxor
      // 78d: l2i
      // 78e: imul
      // 78f: ldc2_w 375272081
      // 792: l2i
      // 793: ldc_w -930972444
      // 796: ixor
      // 797: imul
      // 798: ldc_w 1996506533
      // 79b: i2l
      // 79c: ldc_w -402939718
      // 79f: i2l
      // 7a0: lxor
      // 7a1: l2i
      // 7a2: iadd
      // 7a3: istore 10
      // 7a5: goto 1b4
      // 7a8: ldc_w -2137066757
      // 7ab: i2l
      // 7ac: ldc_w 1443494504
      // 7af: i2l
      // 7b0: lxor
      // 7b1: l2i
      // 7b2: ldc_w -707034347
      // 7b5: ixor
      // 7b6: ldc_w -1395893075
      // 7b9: i2l
      // 7ba: ldc_w -1395893073
      // 7bd: i2l
      // 7be: lxor
      // 7bf: l2i
      // 7c0: idiv
      // 7c1: ldc2_w -1480238440
      // 7c4: l2i
      // 7c5: ldc_w 861014748
      // 7c8: ixor
      // 7c9: isub
      // 7ca: ldc2_w 1342897809
      // 7cd: l2i
      // 7ce: ldc_w -161420194
      // 7d1: ixor
      // 7d2: isub
      // 7d3: istore 10
      // 7d5: goto 1f8
      // 7d8: ldc2_w -960635326
      // 7db: l2i
      // 7dc: ldc_w -916170674
      // 7df: ixor
      // 7e0: ldc_w 954119148
      // 7e3: i2l
      // 7e4: ldc_w 1694216575
      // 7e7: i2l
      // 7e8: lxor
      // 7e9: l2i
      // 7ea: imul
      // 7eb: ldc2_w 1940208004
      // 7ee: l2i
      // 7ef: ldc_w 1063563939
      // 7f2: ixor
      // 7f3: imul
      // 7f4: ldc2_w -1976917174
      // 7f7: l2i
      // 7f8: ldc_w 1223172281
      // 7fb: ixor
      // 7fc: iadd
      // 7fd: istore 10
      // 7ff: goto 1f8
      // 802: ldc2_w 540876928
      // 805: l2i
      // 806: ldc_w -272887271
      // 809: ixor
      // 80a: istore 10
      // 80c: iload 10
      // 80e: ldc_w 625441966
      // 811: invokestatic com/nnpg/aliceclient/access/b/fW.ab (II)I
      // 814: istore 10
      // 816: goto 1f8
      // 819: ldc2_w 764078115
      // 81c: l2i
      // 81d: ldc_w -81928016
      // 820: ixor
      // 821: ldc2_w 699433133
      // 824: l2i
      // 825: ldc_w -60095560
      // 828: ixor
      // 829: ixor
      // 82a: ldc_w 2067549275
      // 82d: i2l
      // 82e: ldc_w 2067549273
      // 831: i2l
      // 832: lxor
      // 833: l2i
      // 834: idiv
      // 835: ldc_w -139971575
      // 838: i2l
      // 839: ldc_w 1665098829
      // 83c: i2l
      // 83d: lxor
      // 83e: l2i
      // 83f: isub
      // 840: ldc2_w -1953887353
      // 843: l2i
      // 844: ldc_w 769661256
      // 847: ixor
      // 848: isub
      // 849: istore 10
      // 84b: goto 1f8
      // 84e: ldc2_w -1148828140
      // 851: l2i
      // 852: ldc_w 1829850759
      // 855: ixor
      // 856: ldc2_w 1747688049
      // 859: l2i
      // 85a: ldc_w -1108338332
      // 85d: ixor
      // 85e: ixor
      // 85f: ldc_w 897235383
      // 862: i2l
      // 863: ldc_w 897235381
      // 866: i2l
      // 867: lxor
      // 868: l2i
      // 869: idiv
      // 86a: ldc2_w -1756823364
      // 86d: l2i
      // 86e: ldc_w 64901368
      // 871: ixor
      // 872: isub
      // 873: ldc_w -927583394
      // 876: i2l
      // 877: ldc_w 1859920273
      // 87a: i2l
      // 87b: lxor
      // 87c: l2i
      // 87d: isub
      // 87e: istore 10
      // 880: goto 1f8
      // 883: ldc_w 373408342
      // 886: i2l
      // 887: ldc_w -1704461153
      // 88a: i2l
      // 88b: lxor
      // 88c: l2i
      // 88d: istore 10
      // 88f: iload 10
      // 891: ldc_w -112236916
      // 894: i2l
      // 895: ldc_w -1073787570
      // 898: i2l
      // 899: lxor
      // 89a: l2i
      // 89b: invokestatic com/nnpg/aliceclient/access/b/fW.ac (II)I
      // 89e: istore 10
      // 8a0: goto 248
      // 8a3: ldc2_w 716616627
      // 8a6: l2i
      // 8a7: ldc_w -722364515
      // 8aa: ixor
      // 8ab: istore 10
      // 8ad: iload 10
      // 8af: ldc2_w 1667390428
      // 8b2: l2i
      // 8b3: ldc_w 378941838
      // 8b6: ixor
      // 8b7: invokestatic com/nnpg/aliceclient/access/b/fW.ad (II)I
      // 8ba: istore 10
      // 8bc: goto 248
      // 8bf: ldc_w 178405417
      // 8c2: i2l
      // 8c3: ldc_w -446369850
      // 8c6: i2l
      // 8c7: lxor
      // 8c8: l2i
      // 8c9: istore 10
      // 8cb: iload 10
      // 8cd: ldc_w -96130264
      // 8d0: i2l
      // 8d1: ldc_w 1331427550
      // 8d4: i2l
      // 8d5: lxor
      // 8d6: l2i
      // 8d7: invokestatic com/nnpg/aliceclient/access/b/fW.ae (II)I
      // 8da: istore 10
      // 8dc: goto 248
      // 8df: ldc_w -12373779
      // 8e2: i2l
      // 8e3: ldc_w 1936002596
      // 8e6: i2l
      // 8e7: lxor
      // 8e8: l2i
      // 8e9: istore 10
      // 8eb: iload 10
      // 8ed: ldc2_w -1167682956
      // 8f0: l2i
      // 8f1: ldc_w -444868992
      // 8f4: ixor
      // 8f5: invokestatic com/nnpg/aliceclient/access/b/fW.af (II)I
      // 8f8: istore 10
      // 8fa: goto 248
      // 8fd: ldc_w -1537894772
      // 900: i2l
      // 901: ldc_w 678668357
      // 904: i2l
      // 905: lxor
      // 906: l2i
      // 907: ldc_w -412585035
      // 90a: i2l
      // 90b: ldc_w 1318004726
      // 90e: i2l
      // 90f: lxor
      // 910: l2i
      // 911: imul
      // 912: ldc_w -1088715082
      // 915: i2l
      // 916: ldc_w -1546146792
      // 919: i2l
      // 91a: lxor
      // 91b: l2i
      // 91c: iadd
      // 91d: ldc2_w -1161306
      // 920: l2i
      // 921: ldc_w -1161308
      // 924: ixor
      // 925: idiv
      // 926: ldc2_w -1519967563
      // 929: l2i
      // 92a: ldc_w -1519967566
      // 92d: ixor
      // 92e: idiv
      // 92f: ldc_w -1526377759
      // 932: i2l
      // 933: ldc_w -1795279871
      // 936: i2l
      // 937: lxor
      // 938: l2i
      // 939: ixor
      // 93a: istore 10
      // 93c: goto 248
      // 93f: ldc2_w 1473913952
      // 942: l2i
      // 943: ldc_w -488634285
      // 946: ixor
      // 947: istore 10
      // 949: iload 10
      // 94b: ldc_w -1861440293
      // 94e: i2l
      // 94f: ldc_w 1091632508
      // 952: i2l
      // 953: lxor
      // 954: l2i
      // 955: invokestatic com/nnpg/aliceclient/access/b/fW.ag (II)I
      // 958: istore 10
      // 95a: goto 298
      // 95d: ldc2_w -956391060
      // 960: l2i
      // 961: ldc_w 1132162868
      // 964: ixor
      // 965: istore 10
      // 967: iload 10
      // 969: ldc2_w -843213266
      // 96c: l2i
      // 96d: ldc_w 738163975
      // 970: ixor
      // 971: invokestatic com/nnpg/aliceclient/access/b/fW.ah (II)I
      // 974: istore 10
      // 976: goto 1e0
      // 979: ldc2_w -1937641410
      // 97c: l2i
      // 97d: ldc_w 2118818678
      // 980: ixor
      // 981: ldc2_w 1298109453
      // 984: l2i
      // 985: ldc_w -2063149293
      // 988: ixor
      // 989: invokestatic java/lang/Math.max (II)I
      // 98c: ldc2_w -1654779488
      // 98f: l2i
      // 990: ldc_w -121632036
      // 993: ixor
      // 994: isub
      // 995: ldc2_w 423493429
      // 998: l2i
      // 999: ldc_w -629534710
      // 99c: ixor
      // 99d: isub
      // 99e: ldc2_w -1391536867
      // 9a1: l2i
      // 9a2: ldc_w 1546886896
      // 9a5: ixor
      // 9a6: iadd
      // 9a7: istore 10
      // 9a9: goto 218
      // 9ac: ldc2_w -1998050468
      // 9af: l2i
      // 9b0: ldc_w -1834771298
      // 9b3: ixor
      // 9b4: ldc_w -515689644
      // 9b7: i2l
      // 9b8: ldc_w 1784255111
      // 9bb: i2l
      // 9bc: lxor
      // 9bd: l2i
      // 9be: iadd
      // 9bf: ldc_w -2072286689
      // 9c2: i2l
      // 9c3: ldc_w -1666178434
      // 9c6: i2l
      // 9c7: lxor
      // 9c8: l2i
      // 9c9: ixor
      // 9ca: istore 10
      // 9cc: goto 230
      // 9cf: ldc_w 72920765
      // 9d2: i2l
      // 9d3: ldc_w -461250793
      // 9d6: i2l
      // 9d7: lxor
      // 9d8: l2i
      // 9d9: ldc_w -138963809
      // 9dc: i2l
      // 9dd: ldc_w -138963813
      // 9e0: i2l
      // 9e1: lxor
      // 9e2: l2i
      // 9e3: idiv
      // 9e4: ldc2_w 1773267387
      // 9e7: l2i
      // 9e8: ldc_w -1701914380
      // 9eb: ixor
      // 9ec: ixor
      // 9ed: ldc_w -527720733
      // 9f0: i2l
      // 9f1: ldc_w -1919087823
      // 9f4: i2l
      // 9f5: lxor
      // 9f6: l2i
      // 9f7: invokestatic java/lang/Math.max (II)I
      // 9fa: ldc_w -878656687
      // 9fd: i2l
      // 9fe: ldc_w -494468327
      // a01: i2l
      // a02: lxor
      // a03: l2i
      // a04: ixor
      // a05: ldc_w -1038042706
      // a08: i2l
      // a09: ldc_w -728016472
      // a0c: i2l
      // a0d: lxor
      // a0e: l2i
      // a0f: ixor
      // a10: istore 10
      // a12: goto 268
      // a15: ldc2_w 681413636
      // a18: l2i
      // a19: ldc_w -1836771270
      // a1c: ixor
      // a1d: ldc_w -1844072221
      // a20: i2l
      // a21: ldc_w 98185941
      // a24: i2l
      // a25: lxor
      // a26: l2i
      // a27: invokestatic java/lang/Math.max (II)I
      // a2a: ldc2_w 368179067
      // a2d: l2i
      // a2e: ldc_w 1889904080
      // a31: ixor
      // a32: iadd
      // a33: istore 10
      // a35: goto 280
      // try (76 -> 83): 1065 java/lang/Throwable
      // try (107 -> 110): 1078 java/lang/Throwable
      // try (72 -> 89): 1104 java/lang/Throwable
      // try (103 -> 118): 1104 java/lang/Throwable
      // try (122 -> 125): 1124 java/lang/Throwable
      // try (18 -> 98): 1165 null
      // try (103 -> 137): 1165 null
   }

   private byte[] c(boolean param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 56857802
      // 003: i2l
      // 004: ldc_w 956031385
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w -321279896
      // 00d: i2l
      // 00e: ldc_w -512862955
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: imul
      // 015: ldc_w 605228003
      // 018: i2l
      // 019: ldc_w -1463692150
      // 01c: i2l
      // 01d: lxor
      // 01e: l2i
      // 01f: imul
      // 020: ldc2_w 2134938370
      // 023: l2i
      // 024: ldc_w 2134938373
      // 027: ixor
      // 028: idiv
      // 029: ldc_w -1064668769
      // 02c: i2l
      // 02d: ldc_w -589169103
      // 030: i2l
      // 031: lxor
      // 032: l2i
      // 033: isub
      // 034: istore 8
      // 036: goto 116
      // 039: aload 0
      // 03a: invokevirtual com/nnpg/aliceclient/access/b/ms.d ()[B
      // 03d: astore 2
      // 03e: aload 2
      // 03f: ifnonnull 3b8
      // 042: goto 3d6
      // 045: iload 1
      // 046: ifne 414
      // 049: goto 435
      // 04c: new java/io/IOException
      // 04f: dup
      // 050: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 053: bipush 5
      // 054: aaload
      // 055: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 058: athrow
      // 059: aload 0
      // 05a: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 05d: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 062: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 067: astore 3
      // 068: aload 3
      // 069: ifnull 44e
      // 06c: goto 46e
      // 06f: aload 3
      // 070: invokestatic com/nnpg/aliceclient/access/b/sa.a (Ljava/nio/file/Path;)V
      // 073: goto 48c
      // 076: ldc_w -762882298
      // 079: i2l
      // 07a: ldc_w -762882266
      // 07d: i2l
      // 07e: lxor
      // 07f: l2i
      // 080: newarray 8
      // 082: astore 4
      // 084: getstatic com/nnpg/aliceclient/access/b/ms.f Ljava/security/SecureRandom;
      // 087: aload 4
      // 089: invokevirtual java/security/SecureRandom.nextBytes ([B)V
      // 08c: goto 4c3
      // 08f: aload 4
      // 091: invokestatic com/nnpg/aliceclient/access/b/ms.a ([B)[B
      // 094: astore 5
      // 096: goto 4e6
      // 099: aload 0
      // 09a: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 09d: aload 5
      // 09f: invokestatic com/nnpg/aliceclient/access/b/sa.f (Ljava/nio/file/Path;[B)Z
      // 0a2: pop
      // 0a3: goto 502
      // 0a6: aload 5
      // 0a8: ldc_w 1192021669
      // 0ab: i2l
      // 0ac: ldc_w 1192021669
      // 0af: i2l
      // 0b0: lxor
      // 0b1: l2i
      // 0b2: invokestatic java/util/Arrays.fill ([BB)V
      // 0b5: goto 546
      // 0b8: astore 6
      // 0ba: goto 586
      // 0bd: aload 5
      // 0bf: ldc2_w 1668365069
      // 0c2: l2i
      // 0c3: ldc_w 1668365069
      // 0c6: ixor
      // 0c7: invokestatic java/util/Arrays.fill ([BB)V
      // 0ca: aload 6
      // 0cc: athrow
      // 0cd: aload 4
      // 0cf: ldc_w 2045876653
      // 0d2: i2l
      // 0d3: ldc_w 2045876653
      // 0d6: i2l
      // 0d7: lxor
      // 0d8: l2i
      // 0d9: invokestatic java/util/Arrays.fill ([BB)V
      // 0dc: goto 5a2
      // 0df: nop
      // 0e0: invokestatic com/nnpg/aliceclient/access/b/cJ.values ()[Lcom/nnpg/aliceclient/access/b/cJ;
      // 0e3: pop
      // 0e4: astore 7
      // 0e6: goto 5d7
      // 0e9: aload 4
      // 0eb: ldc_w 890934516
      // 0ee: i2l
      // 0ef: ldc_w 890934516
      // 0f2: i2l
      // 0f3: lxor
      // 0f4: l2i
      // 0f5: invokestatic java/util/Arrays.fill ([BB)V
      // 0f8: aload 7
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: invokevirtual com/nnpg/aliceclient/access/b/ms.d ()[B
      // 0ff: astore 2
      // 100: aload 2
      // 101: ifnonnull 5f7
      // 104: goto 625
      // 107: new java/io/IOException
      // 10a: dup
      // 10b: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 10e: bipush 2
      // 10f: aaload
      // 110: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 113: athrow
      // 114: aload 2
      // 115: areturn
      // 116: iload 8
      // 118: tableswitch -223 -462677629 -462677628 248 -223
      // 130: iload 8
      // 132: tableswitch -237 506863419 506863423 -30 -230 225 -217 -237
      // 154: iload 8
      // 156: tableswitch -231 1087230881 1087230883 352 -231 -224
      // 170: iload 8
      // 172: tableswitch -227 1680156477 1680156478 -227 328
      // 188: iload 8
      // 18a: tableswitch -241 -599462674 -599462669 134 -189 -143 -241 -228 -131
      // 1b0: iload 8
      // 1b2: tableswitch -250 485647956 485647957 267 -250
      // 1c8: iload 8
      // 1ca: tableswitch -269 1703467379 1703467380 -269 318
      // 1e0: iload 8
      // 1e2: tableswitch -254 -247137053 -247137052 -254 -259
      // 1f8: iload 8
      // 1fa: tableswitch -273 -1640053098 -1640053097 433 -273
      // 210: nop
      // 211: aconst_null
      // 212: athrow
      // 213: ldc_w 1542427507
      // 216: i2l
      // 217: ldc_w 1542427507
      // 21a: i2l
      // 21b: lxor
      // 21c: l2i
      // 21d: invokestatic com/nnpg/aliceclient/access/b/cg.c (I)Z
      // 220: pop
      // 221: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 224: bipush 11
      // 226: aaload
      // 227: bipush 32
      // 229: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 22c: ldc2_w -5982572258932212829
      // 22f: lxor
      // 230: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 233: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 236: bipush 9
      // 238: aaload
      // 239: bipush 32
      // 23b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23e: ldc2_w 4776169365781317433
      // 241: lxor
      // 242: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 245: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 248: bipush 12
      // 24a: aaload
      // 24b: bipush 32
      // 24d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 250: ldc2_w 7814345540608601562
      // 253: lxor
      // 254: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 257: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 25a: bipush 0
      // 25b: aaload
      // 25c: bipush 32
      // 25e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 261: ldc2_w 3476902392931091711
      // 264: lxor
      // 265: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 268: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 26b: bipush 10
      // 26d: aaload
      // 26e: bipush 32
      // 270: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 273: ldc2_w -4840716054281190925
      // 276: lxor
      // 277: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 27a: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 27d: bipush 6
      // 27f: aaload
      // 280: bipush 32
      // 282: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 285: ldc2_w 5439806486137371741
      // 288: lxor
      // 289: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 28c: invokestatic com/nnpg/aliceclient/access/b/ua.e (DDDDDD)[D
      // 28f: pop
      // 290: ldc2_w 1013745905
      // 293: l2i
      // 294: ldc_w 1013745904
      // 297: ixor
      // 298: ldc2_w 1400558344
      // 29b: l2i
      // 29c: ldc_w 1400558338
      // 29f: ixor
      // 2a0: ldc2_w 1289799603
      // 2a3: l2i
      // 2a4: ldc_w -1289812278
      // 2a7: ixor
      // 2a8: ldc_w 606764147
      // 2ab: i2l
      // 2ac: ldc_w 606764147
      // 2af: i2l
      // 2b0: lxor
      // 2b1: l2i
      // 2b2: invokestatic com/nnpg/aliceclient/access/b/kN.t (IIII)[B
      // 2b5: areturn
      // 2b6: invokestatic com/nnpg/aliceclient/access/b/hF.c ()[B
      // 2b9: areturn
      // 2ba: nop
      // 2bb: aconst_null
      // 2bc: athrow
      // 2bd: pop
      // 2be: ldc_w 504535476
      // 2c1: i2l
      // 2c2: ldc_w 504535478
      // 2c5: i2l
      // 2c6: lxor
      // 2c7: l2i
      // 2c8: ldc_w 81756101
      // 2cb: i2l
      // 2cc: ldc_w -81756102
      // 2cf: i2l
      // 2d0: lxor
      // 2d1: l2i
      // 2d2: ldc_w 929909680
      // 2d5: i2l
      // 2d6: ldc_w -929909681
      // 2d9: i2l
      // 2da: lxor
      // 2db: l2i
      // 2dc: ldc2_w 426595852
      // 2df: l2i
      // 2e0: ldc_w 426595853
      // 2e3: ixor
      // 2e4: ldc2_w 1543093161
      // 2e7: l2i
      // 2e8: ldc_w 1543093163
      // 2eb: ixor
      // 2ec: ldc2_w 465224200
      // 2ef: l2i
      // 2f0: ldc_w 1520091656
      // 2f3: ixor
      // 2f4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2f7: invokestatic com/nnpg/aliceclient/access/b/uJ.j (IIIIIF)[I
      // 2fa: pop
      // 2fb: ldc_w 2138480761
      // 2fe: i2l
      // 2ff: ldc_w 2138480761
      // 302: i2l
      // 303: lxor
      // 304: l2i
      // 305: newarray 8
      // 307: areturn
      // 308: nop
      // 309: ldc2_w -1163975594
      // 30c: l2i
      // 30d: ldc_w -1163975594
      // 310: ixor
      // 311: ldc2_w -535276527
      // 314: l2i
      // 315: ldc_w -535276527
      // 318: ixor
      // 319: ldc_w -120361249
      // 31c: i2l
      // 31d: ldc_w -120361250
      // 320: i2l
      // 321: lxor
      // 322: l2i
      // 323: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 326: bipush 8
      // 328: aaload
      // 329: bipush 32
      // 32b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 32e: ldc2_w 1600984426533644463
      // 331: lxor
      // 332: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 335: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 338: bipush 3
      // 339: aaload
      // 33a: bipush 32
      // 33c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 33f: ldc2_w 6869702517165453612
      // 342: lxor
      // 343: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 346: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 349: bipush 13
      // 34b: aaload
      // 34c: bipush 32
      // 34e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 351: ldc2_w -4874260115099297217
      // 354: lxor
      // 355: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 358: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 35b: bipush 1
      // 35c: aaload
      // 35d: bipush 32
      // 35f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 362: ldc2_w 7533165440599379215
      // 365: lxor
      // 366: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 369: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 36c: bipush 4
      // 36d: aaload
      // 36e: bipush 32
      // 370: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 373: ldc2_w -4672125332793262159
      // 376: lxor
      // 377: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 37a: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 37d: bipush 7
      // 37f: aaload
      // 380: bipush 32
      // 382: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 385: ldc2_w -2122218505763759984
      // 388: lxor
      // 389: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 38c: ldc2_w 304699755
      // 38f: l2i
      // 390: ldc_w 304699755
      // 393: ixor
      // 394: ldc2_w 1838148665
      // 397: l2i
      // 398: ldc_w 1838148701
      // 39b: ixor
      // 39c: ldc2_w 68156890
      // 39f: l2i
      // 3a0: ldc_w -68156891
      // 3a3: ixor
      // 3a4: invokestatic com/nnpg/aliceclient/access/b/fV.j (ZZZDDDDDDIII)Z
      // 3a7: pop
      // 3a8: goto 0bd
      // 3ab: ldc_w -1862832713
      // 3ae: i2l
      // 3af: ldc_w -1862832713
      // 3b2: i2l
      // 3b3: lxor
      // 3b4: l2i
      // 3b5: newarray 8
      // 3b7: areturn
      // 3b8: ldc2_w -1869810559
      // 3bb: l2i
      // 3bc: ldc_w 1905612328
      // 3bf: ixor
      // 3c0: istore 8
      // 3c2: iload 8
      // 3c4: ldc_w -1519718508
      // 3c7: i2l
      // 3c8: ldc_w 40063752
      // 3cb: i2l
      // 3cc: lxor
      // 3cd: l2i
      // 3ce: invokestatic com/nnpg/aliceclient/access/b/fW.e (II)I
      // 3d1: istore 8
      // 3d3: goto 130
      // 3d6: ldc2_w 1870494122
      // 3d9: l2i
      // 3da: ldc_w 612128477
      // 3dd: ixor
      // 3de: ldc_w -1082693105
      // 3e1: i2l
      // 3e2: ldc_w -1051403942
      // 3e5: i2l
      // 3e6: lxor
      // 3e7: l2i
      // 3e8: iadd
      // 3e9: ldc_w -1505246774
      // 3ec: i2l
      // 3ed: ldc_w 73478777
      // 3f0: i2l
      // 3f1: lxor
      // 3f2: l2i
      // 3f3: imul
      // 3f4: ldc2_w 106061407
      // 3f7: l2i
      // 3f8: ldc_w -2094828458
      // 3fb: ixor
      // 3fc: imul
      // 3fd: ldc2_w -383198200
      // 400: l2i
      // 401: ldc_w -1594378171
      // 404: ixor
      // 405: iadd
      // 406: ldc2_w -2077489140
      // 409: l2i
      // 40a: ldc_w -1834984158
      // 40d: ixor
      // 40e: ixor
      // 40f: istore 8
      // 411: goto 130
      // 414: ldc_w 298107233
      // 417: i2l
      // 418: ldc_w -1555204310
      // 41b: i2l
      // 41c: lxor
      // 41d: l2i
      // 41e: ldc2_w -1134793850
      // 421: l2i
      // 422: ldc_w 11061533
      // 425: ixor
      // 426: imul
      // 427: ldc2_w 38366978
      // 42a: l2i
      // 42b: ldc_w 239576405
      // 42e: ixor
      // 42f: ixor
      // 430: istore 8
      // 432: goto 130
      // 435: ldc_w 819468510
      // 438: istore 8
      // 43a: iload 8
      // 43c: ldc_w -109811387
      // 43f: i2l
      // 440: ldc_w 446931935
      // 443: i2l
      // 444: lxor
      // 445: l2i
      // 446: invokestatic com/nnpg/aliceclient/access/b/fW.f (II)I
      // 449: istore 8
      // 44b: goto 130
      // 44e: ldc_w 1593959983
      // 451: i2l
      // 452: ldc_w -34291830
      // 455: i2l
      // 456: lxor
      // 457: l2i
      // 458: istore 8
      // 45a: iload 8
      // 45c: ldc_w -1933768890
      // 45f: i2l
      // 460: ldc_w 855679322
      // 463: i2l
      // 464: lxor
      // 465: l2i
      // 466: invokestatic com/nnpg/aliceclient/access/b/fW.g (II)I
      // 469: istore 8
      // 46b: goto 154
      // 46e: ldc2_w 1261116542
      // 471: l2i
      // 472: ldc_w -987431313
      // 475: ixor
      // 476: istore 8
      // 478: iload 8
      // 47a: ldc_w -1019816862
      // 47d: i2l
      // 47e: ldc_w 312591980
      // 481: i2l
      // 482: lxor
      // 483: l2i
      // 484: invokestatic com/nnpg/aliceclient/access/b/fW.h (II)I
      // 487: istore 8
      // 489: goto 154
      // 48c: ldc2_w -1359685723
      // 48f: l2i
      // 490: ldc_w 201428480
      // 493: ixor
      // 494: ldc_w 1297438368
      // 497: i2l
      // 498: ldc_w -2141104830
      // 49b: i2l
      // 49c: lxor
      // 49d: l2i
      // 49e: invokestatic java/lang/Math.max (II)I
      // 4a1: ldc2_w -1710084481
      // 4a4: l2i
      // 4a5: ldc_w -993726960
      // 4a8: ixor
      // 4a9: imul
      // 4aa: ldc2_w 2026363150
      // 4ad: l2i
      // 4ae: ldc_w -1818877185
      // 4b1: ixor
      // 4b2: isub
      // 4b3: ldc_w -1914833856
      // 4b6: i2l
      // 4b7: ldc_w 2036421846
      // 4ba: i2l
      // 4bb: lxor
      // 4bc: l2i
      // 4bd: iadd
      // 4be: istore 8
      // 4c0: goto 154
      // 4c3: ldc_w -915253534
      // 4c6: i2l
      // 4c7: ldc_w -300892510
      // 4ca: i2l
      // 4cb: lxor
      // 4cc: l2i
      // 4cd: ldc2_w 729349128
      // 4d0: l2i
      // 4d1: ldc_w -1589099408
      // 4d4: ixor
      // 4d5: ixor
      // 4d6: ldc_w 739493261
      // 4d9: i2l
      // 4da: ldc_w -1698622840
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: iadd
      // 4e1: istore 8
      // 4e3: goto 170
      // 4e6: ldc2_w 1051086557
      // 4e9: l2i
      // 4ea: ldc_w 1921474945
      // 4ed: ixor
      // 4ee: istore 8
      // 4f0: iload 8
      // 4f2: ldc2_w 1723179429
      // 4f5: l2i
      // 4f6: ldc_w 853340049
      // 4f9: ixor
      // 4fa: invokestatic com/nnpg/aliceclient/access/b/fW.i (II)I
      // 4fd: istore 8
      // 4ff: goto 188
      // 502: ldc_w -2091262096
      // 505: i2l
      // 506: ldc_w -1272668668
      // 509: i2l
      // 50a: lxor
      // 50b: l2i
      // 50c: ldc2_w 889026452
      // 50f: l2i
      // 510: ldc_w -244873743
      // 513: ixor
      // 514: isub
      // 515: ldc_w -405641433
      // 518: i2l
      // 519: ldc_w 830023510
      // 51c: i2l
      // 51d: lxor
      // 51e: l2i
      // 51f: imul
      // 520: ldc2_w -831248331
      // 523: l2i
      // 524: ldc_w -1685712559
      // 527: ixor
      // 528: invokestatic java/lang/Math.max (II)I
      // 52b: ldc_w 1915057369
      // 52e: i2l
      // 52f: ldc_w 533889994
      // 532: i2l
      // 533: lxor
      // 534: l2i
      // 535: imul
      // 536: ldc_w -1195052602
      // 539: i2l
      // 53a: ldc_w 1789648704
      // 53d: i2l
      // 53e: lxor
      // 53f: l2i
      // 540: iadd
      // 541: istore 8
      // 543: goto 188
      // 546: ldc2_w 949620079
      // 549: l2i
      // 54a: ldc_w 2072555561
      // 54d: ixor
      // 54e: ldc_w 1834609590
      // 551: i2l
      // 552: ldc_w 1834609592
      // 555: i2l
      // 556: lxor
      // 557: l2i
      // 558: idiv
      // 559: ldc2_w 1916650374
      // 55c: l2i
      // 55d: ldc_w 326109241
      // 560: ixor
      // 561: imul
      // 562: ldc_w 1076226506
      // 565: i2l
      // 566: ldc_w 1076226500
      // 569: i2l
      // 56a: lxor
      // 56b: l2i
      // 56c: idiv
      // 56d: ldc_w 189486422
      // 570: i2l
      // 571: ldc_w -946043195
      // 574: i2l
      // 575: lxor
      // 576: l2i
      // 577: imul
      // 578: ldc2_w 862970894
      // 57b: l2i
      // 57c: ldc_w -1487082389
      // 57f: ixor
      // 580: isub
      // 581: istore 8
      // 583: goto 188
      // 586: ldc2_w -1404702005
      // 589: l2i
      // 58a: ldc_w 1844315787
      // 58d: ixor
      // 58e: istore 8
      // 590: iload 8
      // 592: ldc2_w -1356290017
      // 595: l2i
      // 596: ldc_w -1872645480
      // 599: ixor
      // 59a: invokestatic com/nnpg/aliceclient/access/b/fW.j (II)I
      // 59d: istore 8
      // 59f: goto 1c8
      // 5a2: ldc2_w -1037242337
      // 5a5: l2i
      // 5a6: ldc_w -321405830
      // 5a9: ixor
      // 5aa: ldc_w -777676012
      // 5ad: i2l
      // 5ae: ldc_w 1558058730
      // 5b1: i2l
      // 5b2: lxor
      // 5b3: l2i
      // 5b4: invokestatic java/lang/Math.max (II)I
      // 5b7: ldc2_w -2115709272
      // 5ba: l2i
      // 5bb: ldc_w 33880611
      // 5be: ixor
      // 5bf: ixor
      // 5c0: ldc2_w 273344784
      // 5c3: l2i
      // 5c4: ldc_w 3227301
      // 5c7: ixor
      // 5c8: ixor
      // 5c9: ldc2_w -308252932
      // 5cc: l2i
      // 5cd: ldc_w 213623959
      // 5d0: ixor
      // 5d1: isub
      // 5d2: istore 8
      // 5d4: goto 188
      // 5d7: ldc_w -1801899737
      // 5da: i2l
      // 5db: ldc_w 1289928889
      // 5de: i2l
      // 5df: lxor
      // 5e0: l2i
      // 5e1: istore 8
      // 5e3: iload 8
      // 5e5: ldc_w -408525039
      // 5e8: i2l
      // 5e9: ldc_w -1731114182
      // 5ec: i2l
      // 5ed: lxor
      // 5ee: l2i
      // 5ef: invokestatic com/nnpg/aliceclient/access/b/fW.k (II)I
      // 5f2: istore 8
      // 5f4: goto 1f8
      // 5f7: ldc2_w 105713460
      // 5fa: l2i
      // 5fb: ldc_w -413880931
      // 5fe: ixor
      // 5ff: ldc2_w -1159808436
      // 602: l2i
      // 603: ldc_w 1510149425
      // 606: ixor
      // 607: isub
      // 608: ldc_w -745184270
      // 60b: i2l
      // 60c: ldc_w -1102680753
      // 60f: i2l
      // 610: lxor
      // 611: l2i
      // 612: invokestatic java/lang/Math.max (II)I
      // 615: ldc_w -1243597649
      // 618: i2l
      // 619: ldc_w -92480723
      // 61c: i2l
      // 61d: lxor
      // 61e: l2i
      // 61f: isub
      // 620: istore 8
      // 622: goto 130
      // 625: ldc2_w 649419264
      // 628: l2i
      // 629: ldc_w -1569882040
      // 62c: ixor
      // 62d: istore 8
      // 62f: iload 8
      // 631: ldc2_w -1227399811
      // 634: l2i
      // 635: ldc_w 1123948208
      // 638: ixor
      // 639: invokestatic com/nnpg/aliceclient/access/b/fW.l (II)I
      // 63c: istore 8
      // 63e: goto 188
      // 641: ldc_w 2121272340
      // 644: istore 8
      // 646: iload 8
      // 648: ldc2_w 1388980079
      // 64b: l2i
      // 64c: ldc_w 2055884058
      // 64f: ixor
      // 650: invokestatic com/nnpg/aliceclient/access/b/fW.m (II)I
      // 653: istore 8
      // 655: goto 1b0
      // 658: ldc_w -112198484
      // 65b: i2l
      // 65c: ldc_w -129816231
      // 65f: i2l
      // 660: lxor
      // 661: l2i
      // 662: istore 8
      // 664: iload 8
      // 666: ldc_w 1694576711
      // 669: i2l
      // 66a: ldc_w -1758519354
      // 66d: i2l
      // 66e: lxor
      // 66f: l2i
      // 670: invokestatic com/nnpg/aliceclient/access/b/fW.n (II)I
      // 673: istore 8
      // 675: goto 1e0
      // try (77 -> 83): 720 null
      // try (92 -> 94): 720 null
      // try (73 -> 102): 730 null
      // try (114 -> 116): 730 null
   }

   private byte[] d() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w -1697290899
      // 003: istore 9
      // 005: iload 9
      // 007: ldc_w 1456857014
      // 00a: i2l
      // 00b: ldc_w 270842826
      // 00e: i2l
      // 00f: lxor
      // 010: l2i
      // 011: invokestatic com/nnpg/aliceclient/access/b/fW.S (II)I
      // 014: istore 9
      // 016: goto 207
      // 019: getstatic com/nnpg/aliceclient/access/b/ms.g Ljava/lang/Object;
      // 01c: dup
      // 01d: astore 1
      // 01e: monitorenter
      // 01f: goto 53a
      // 022: nop
      // 023: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 026: bipush 70
      // 028: aaload
      // 029: bipush 32
      // 02b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 02e: ldc2_w 1347194737844426432
      // 031: lxor
      // 032: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 035: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 038: bipush 72
      // 03a: aaload
      // 03b: bipush 32
      // 03d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 040: ldc2_w 691731046971051962
      // 043: lxor
      // 044: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 047: invokestatic com/nnpg/aliceclient/access/b/eM.k (DD)I
      // 04a: pop
      // 04b: aload 0
      // 04c: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 04f: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 052: astore 2
      // 053: goto 558
      // 056: goto 578
      // 059: astore 3
      // 05a: aconst_null
      // 05b: aload 1
      // 05c: monitorexit
      // 05d: goto 5af
      // 060: areturn
      // 061: aload 2
      // 062: arraylength
      // 063: ldc2_w -1850181816
      // 066: l2i
      // 067: ldc_w -1850181784
      // 06a: ixor
      // 06b: if_icmpne 5d4
      // 06e: goto 602
      // 071: getstatic com/nnpg/aliceclient/access/b/ms.i Z
      // 074: ifeq 644
      // 077: goto 662
      // 07a: aload 2
      // 07b: invokestatic com/nnpg/aliceclient/access/b/ms.a ([B)[B
      // 07e: astore 3
      // 07f: goto 682
      // 082: aload 0
      // 083: getfield com/nnpg/aliceclient/access/b/ms.j Ljava/nio/file/Path;
      // 086: aload 3
      // 087: invokestatic com/nnpg/aliceclient/access/b/sa.d (Ljava/nio/file/Path;[B)V
      // 08a: goto 699
      // 08d: aload 3
      // 08e: ldc_w 468219991
      // 091: i2l
      // 092: ldc_w 468219991
      // 095: i2l
      // 096: lxor
      // 097: l2i
      // 098: invokestatic java/util/Arrays.fill ([BB)V
      // 09b: goto 6b5
      // 09e: astore 4
      // 0a0: goto 6d5
      // 0a3: aload 3
      // 0a4: ldc_w 1759918709
      // 0a7: i2l
      // 0a8: ldc_w 1759918709
      // 0ab: i2l
      // 0ac: lxor
      // 0ad: l2i
      // 0ae: invokestatic java/util/Arrays.fill ([BB)V
      // 0b1: aload 4
      // 0b3: athrow
      // 0b4: aload 2
      // 0b5: invokevirtual [B.clone ()Ljava/lang/Object;
      // 0b8: checkcast [B
      // 0bb: astore 3
      // 0bc: goto 6f5
      // 0bf: aload 2
      // 0c0: ldc2_w 455607211
      // 0c3: l2i
      // 0c4: ldc_w 455607211
      // 0c7: ixor
      // 0c8: invokestatic java/util/Arrays.fill ([BB)V
      // 0cb: aload 1
      // 0cc: monitorexit
      // 0cd: goto 711
      // 0d0: aload 3
      // 0d1: areturn
      // 0d2: aload 2
      // 0d3: arraylength
      // 0d4: getstatic com/nnpg/aliceclient/access/b/ms.h [B
      // 0d7: arraylength
      // 0d8: if_icmple 728
      // 0db: goto 765
      // 0de: aload 2
      // 0df: getstatic com/nnpg/aliceclient/access/b/ms.h [B
      // 0e2: arraylength
      // 0e3: invokestatic java/util/Arrays.copyOf ([BI)[B
      // 0e6: getstatic com/nnpg/aliceclient/access/b/ms.h [B
      // 0e9: invokestatic java/util/Arrays.equals ([B[B)Z
      // 0ec: ifeq 78f
      // 0ef: goto 7ad
      // 0f2: getstatic com/nnpg/aliceclient/access/b/ms.i Z
      // 0f5: ifne 7d4
      // 0f8: goto 807
      // 0fb: new java/io/IOException
      // 0fe: dup
      // 0ff: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 102: bipush 67
      // 104: aaload
      // 105: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 108: athrow
      // 109: aload 2
      // 10a: getstatic com/nnpg/aliceclient/access/b/ms.h [B
      // 10d: arraylength
      // 10e: aload 2
      // 10f: arraylength
      // 110: invokestatic java/util/Arrays.copyOfRange ([BII)[B
      // 113: astore 3
      // 114: goto 827
      // 117: aload 3
      // 118: invokestatic com/sun/jna/platform/win32/Crypt32Util.cryptUnprotectData ([B)[B
      // 11b: astore 4
      // 11d: goto 84c
      // 120: aload 3
      // 121: ldc_w -538275726
      // 124: i2l
      // 125: ldc_w -538275726
      // 128: i2l
      // 129: lxor
      // 12a: l2i
      // 12b: invokestatic java/util/Arrays.fill ([BB)V
      // 12e: goto 86c
      // 131: nop
      // 132: ldc_w -1422143242
      // 135: i2l
      // 136: ldc_w 347853046
      // 139: i2l
      // 13a: lxor
      // 13b: l2i
      // 13c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 13f: invokestatic com/nnpg/aliceclient/access/b/ny.d (F)Ljava/lang/Boolean;
      // 142: pop
      // 143: ldc2_w -1047680029
      // 146: l2i
      // 147: ldc_w -1047680030
      // 14a: ixor
      // 14b: ldc2_w 962160255
      // 14e: l2i
      // 14f: ldc_w 962160255
      // 152: ixor
      // 153: invokestatic com/nnpg/aliceclient/access/b/fI.d (II)J
      // 156: pop2
      // 157: astore 5
      // 159: new java/io/IOException
      // 15c: dup
      // 15d: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 160: bipush 68
      // 162: aaload
      // 163: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 166: athrow
      // 167: astore 6
      // 169: goto 8a5
      // 16c: aload 3
      // 16d: ldc2_w -1849128031
      // 170: l2i
      // 171: ldc_w -1849128031
      // 174: ixor
      // 175: invokestatic java/util/Arrays.fill ([BB)V
      // 178: aload 6
      // 17a: athrow
      // 17b: aload 4
      // 17d: arraylength
      // 17e: ldc2_w -241136102
      // 181: l2i
      // 182: ldc_w -241136070
      // 185: ixor
      // 186: if_icmpne 8d3
      // 189: goto 908
      // 18c: aload 4
      // 18e: astore 5
      // 190: goto 946
      // 193: aload 2
      // 194: ldc_w 275614078
      // 197: i2l
      // 198: ldc_w 275614078
      // 19b: i2l
      // 19c: lxor
      // 19d: l2i
      // 19e: invokestatic java/util/Arrays.fill ([BB)V
      // 1a1: aload 1
      // 1a2: monitorexit
      // 1a3: goto 964
      // 1a6: aload 5
      // 1a8: areturn
      // 1a9: aload 4
      // 1ab: ldc2_w -1987413653
      // 1ae: l2i
      // 1af: ldc_w -1987413653
      // 1b2: ixor
      // 1b3: invokestatic java/util/Arrays.fill ([BB)V
      // 1b6: new java/io/IOException
      // 1b9: dup
      // 1ba: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 1bd: bipush 73
      // 1bf: aaload
      // 1c0: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1c3: athrow
      // 1c4: new java/io/IOException
      // 1c7: dup
      // 1c8: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 1cb: bipush 63
      // 1cd: aaload
      // 1ce: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1d1: athrow
      // 1d2: astore 7
      // 1d4: goto 996
      // 1d7: aload 2
      // 1d8: ldc_w 1814142551
      // 1db: i2l
      // 1dc: ldc_w 1814142551
      // 1df: i2l
      // 1e0: lxor
      // 1e1: l2i
      // 1e2: invokestatic java/util/Arrays.fill ([BB)V
      // 1e5: aload 7
      // 1e7: athrow
      // 1e8: astore 8
      // 1ea: aload 1
      // 1eb: monitorexit
      // 1ec: goto 9b2
      // 1ef: nop
      // 1f0: ldc2_w 136615023
      // 1f3: l2i
      // 1f4: ldc_w 136615023
      // 1f7: ixor
      // 1f8: ldc2_w 561321208
      // 1fb: l2i
      // 1fc: ldc_w 561321209
      // 1ff: ixor
      // 200: invokestatic com/nnpg/aliceclient/access/b/vS.x (ZZ)Z
      // 203: pop
      // 204: aload 8
      // 206: athrow
      // 207: iload 9
      // 209: tableswitch -496 1904525793 1904525794 -496 439
      // 220: iload 9
      // 222: tableswitch -471 936763334 936763335 -512 -471
      // 238: iload 9
      // 23a: tableswitch -484 -1075786713 -1075786702 -473 -360 -484 -390 412 -457 -348 -118 -328 -448 -319 -305
      // 278: iload 9
      // 27a: tableswitch -545 -370023745 -370023744 445 -545
      // 290: iload 9
      // 292: tableswitch -562 -1047485382 -1047485381 -562 421
      // 2a8: iload 9
      // 2aa: tableswitch -552 -1716307670 -1716307665 -474 413 -552 -491 -541 -403
      // 2d0: iload 9
      // 2d2: tableswitch -564 672490918 672490921 -379 -564 -363 -417
      // 2f0: iload 9
      // 2f2: tableswitch -591 1514614587 1514614588 -591 353
      // 308: iload 9
      // 30a: tableswitch -490 1252498281 1252498285 367 -399 -490 -353 -382
      // 32c: iload 9
      // 32e: tableswitch -450 1709673016 1709673017 334 -450
      // 344: iload 9
      // 346: tableswitch -435 -1757356453 -1757356451 -435 313 -416
      // 360: iload 9
      // 362: tableswitch -400 798682349 798682350 -400 361
      // 378: iload 9
      // 37a: tableswitch -419 2039191532 2039191533 -419 360
      // 390: iload 9
      // 392: tableswitch -426 -902123799 -902123798 -426 384
      // 3a8: iload 9
      // 3aa: tableswitch -422 -354513651 -354513650 -422 -443
      // 3c0: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3c3: bipush 65
      // 3c5: aaload
      // 3c6: bipush 32
      // 3c8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3cb: ldc2_w 6138439678274570093
      // 3ce: lxor
      // 3cf: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3d2: invokestatic com/nnpg/aliceclient/access/b/mK.c (D)[B
      // 3d5: areturn
      // 3d6: nop
      // 3d7: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3da: bipush 66
      // 3dc: aaload
      // 3dd: bipush 32
      // 3df: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3e2: ldc2_w 8015305915538719574
      // 3e5: lxor
      // 3e6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3e9: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 3ec: bipush 71
      // 3ee: aaload
      // 3ef: bipush 32
      // 3f1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3f4: ldc2_w 7164143706575153564
      // 3f7: lxor
      // 3f8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3fb: invokestatic com/nnpg/aliceclient/access/b/cb.b (DD)D
      // 3fe: pop2
      // 3ff: ldc2_w 2058868029
      // 402: l2i
      // 403: ldc_w 2058868023
      // 406: ixor
      // 407: ldc_w -952890380
      // 40a: i2l
      // 40b: ldc_w -952890378
      // 40e: i2l
      // 40f: lxor
      // 410: l2i
      // 411: ldc_w 1136422875
      // 414: i2l
      // 415: ldc_w 1136422865
      // 418: i2l
      // 419: lxor
      // 41a: l2i
      // 41b: ldc_w -1785815145
      // 41e: i2l
      // 41f: ldc_w -1785815147
      // 422: i2l
      // 423: lxor
      // 424: l2i
      // 425: ldc2_w -1897655068
      // 428: l2i
      // 429: ldc_w -1310452508
      // 42c: ixor
      // 42d: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 430: invokestatic com/nnpg/aliceclient/access/b/nu.q (IIIIF)[F
      // 433: pop
      // 434: goto 061
      // 437: pop
      // 438: invokestatic com/nnpg/aliceclient/access/b/ja.a ()Z
      // 43b: pop
      // 43c: ldc2_w 1812645530
      // 43f: l2i
      // 440: ldc_w 1812645530
      // 443: ixor
      // 444: newarray 8
      // 446: areturn
      // 447: nop
      // 448: invokestatic com/nnpg/aliceclient/core/event/events/SendMovementPacketsEvent$Pre.get ()Lcom/nnpg/aliceclient/core/event/events/SendMovementPacketsEvent$Pre;
      // 44b: pop
      // 44c: invokestatic com/nnpg/aliceclient/access/b/av.a ()Z
      // 44f: pop
      // 450: goto 0d0
      // 453: nop
      // 454: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 457: bipush 69
      // 459: aaload
      // 45a: bipush 32
      // 45c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 45f: ldc2_w -8811727497565695996
      // 462: lxor
      // 463: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 466: invokestatic com/nnpg/aliceclient/access/b/vK.h (D)[I
      // 469: pop
      // 46a: ldc2_w -630428552
      // 46d: l2i
      // 46e: ldc_w -630428548
      // 471: ixor
      // 472: invokestatic com/nnpg/aliceclient/access/b/G.f (I)Ljava/lang/Boolean;
      // 475: pop
      // 476: goto 0a3
      // 479: nop
      // 47a: aconst_null
      // 47b: athrow
      // 47c: nop
      // 47d: aconst_null
      // 47e: athrow
      // 47f: nop
      // 480: ldc_w 295743932
      // 483: i2l
      // 484: ldc_w 295743933
      // 487: i2l
      // 488: lxor
      // 489: l2i
      // 48a: ldc2_w 1600740947
      // 48d: l2i
      // 48e: ldc_w 1600740945
      // 491: ixor
      // 492: ldc2_w 1057563729
      // 495: l2i
      // 496: ldc_w -1057561709
      // 499: ixor
      // 49a: ldc_w -648418798
      // 49d: i2l
      // 49e: ldc_w -648418787
      // 4a1: i2l
      // 4a2: lxor
      // 4a3: l2i
      // 4a4: invokestatic com/nnpg/aliceclient/access/b/cR.h (IIII)[I
      // 4a7: pop
      // 4a8: ldc2_w 37177178
      // 4ab: l2i
      // 4ac: ldc_w 37177178
      // 4af: ixor
      // 4b0: invokestatic com/nnpg/aliceclient/access/b/G.m (I)Z
      // 4b3: pop
      // 4b4: ldc_w -1817984084
      // 4b7: i2l
      // 4b8: ldc_w -313576962
      // 4bb: i2l
      // 4bc: lxor
      // 4bd: l2i
      // 4be: ldc_w 751392633
      // 4c1: ixor
      // 4c2: ldc_w -35147397
      // 4c5: iadd
      // 4c6: istore 9
      // 4c8: goto 344
      // 4cb: pop
      // 4cc: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4cf: bipush 74
      // 4d1: aaload
      // 4d2: bipush 32
      // 4d4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4d7: ldc2_w -475259917784743995
      // 4da: lxor
      // 4db: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4de: invokestatic com/nnpg/aliceclient/access/b/mK.i (D)[B
      // 4e1: areturn
      // 4e2: nop
      // 4e3: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 4e6: bipush 64
      // 4e8: aaload
      // 4e9: bipush 32
      // 4eb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4ee: ldc2_w 3305020668986017970
      // 4f1: lxor
      // 4f2: invokestatic com/nnpg/aliceclient/access/b/fI.f (J)I
      // 4f5: pop
      // 4f6: ldc2_w 1900270613
      // 4f9: l2i
      // 4fa: ldc_w -953909777
      // 4fd: ixor
      // 4fe: istore 9
      // 500: iload 9
      // 502: ldc2_w -1990382941
      // 505: l2i
      // 506: ldc_w 382001590
      // 509: ixor
      // 50a: invokestatic com/nnpg/aliceclient/access/b/fW.x (II)I
      // 50d: istore 9
      // 50f: goto 378
      // 512: nop
      // 513: getstatic com/nnpg/aliceclient/access/b/ms.k [Ljava/lang/String;
      // 516: bipush 62
      // 518: aaload
      // 519: bipush 32
      // 51b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 51e: ldc2_w 1015628970308618881
      // 521: lxor
      // 522: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 525: invokestatic com/nnpg/aliceclient/access/b/qk.v (D)D
      // 528: pop2
      // 529: ldc_w -845594344
      // 52c: i2l
      // 52d: ldc_w -845594344
      // 530: i2l
      // 531: lxor
      // 532: l2i
      // 533: invokestatic com/nnpg/aliceclient/access/b/gt.t (I)D
      // 536: pop2
      // 537: goto 1e8
      // 53a: ldc_w 178070476
      // 53d: i2l
      // 53e: ldc_w -828819644
      // 541: i2l
      // 542: lxor
      // 543: l2i
      // 544: istore 9
      // 546: iload 9
      // 548: ldc2_w -2063767345
      // 54b: l2i
      // 54c: ldc_w -1978332204
      // 54f: ixor
      // 550: invokestatic com/nnpg/aliceclient/access/b/fW.y (II)I
      // 553: istore 9
      // 555: goto 220
      // 558: ldc_w -1571558693
      // 55b: i2l
      // 55c: ldc_w -953112197
      // 55f: i2l
      // 560: lxor
      // 561: l2i
      // 562: istore 9
      // 564: iload 9
      // 566: ldc_w 1646281486
      // 569: i2l
      // 56a: ldc_w 1860985676
      // 56d: i2l
      // 56e: lxor
      // 56f: l2i
      // 570: invokestatic com/nnpg/aliceclient/access/b/fW.z (II)I
      // 573: istore 9
      // 575: goto 238
      // 578: ldc2_w 152380948
      // 57b: l2i
      // 57c: ldc_w -577356978
      // 57f: ixor
      // 580: ldc2_w 409813084
      // 583: l2i
      // 584: ldc_w 409813073
      // 587: ixor
      // 588: idiv
      // 589: ldc_w 1378758483
      // 58c: i2l
      // 58d: ldc_w 55397172
      // 590: i2l
      // 591: lxor
      // 592: l2i
      // 593: imul
      // 594: ldc_w -1758746100
      // 597: i2l
      // 598: ldc_w 1033498973
      // 59b: i2l
      // 59c: lxor
      // 59d: l2i
      // 59e: invokestatic java/lang/Math.max (II)I
      // 5a1: ldc2_w 2056756320
      // 5a4: l2i
      // 5a5: ldc_w -1015565683
      // 5a8: ixor
      // 5a9: isub
      // 5aa: istore 9
      // 5ac: goto 238
      // 5af: ldc_w -185300583
      // 5b2: i2l
      // 5b3: ldc_w -1837033791
      // 5b6: i2l
      // 5b7: lxor
      // 5b8: l2i
      // 5b9: ldc_w 419683491
      // 5bc: i2l
      // 5bd: ldc_w 419683493
      // 5c0: i2l
      // 5c1: lxor
      // 5c2: l2i
      // 5c3: idiv
      // 5c4: ldc_w 1427868657
      // 5c7: i2l
      // 5c8: ldc_w -2053589691
      // 5cb: i2l
      // 5cc: lxor
      // 5cd: l2i
      // 5ce: ixor
      // 5cf: istore 9
      // 5d1: goto 290
      // 5d4: ldc_w 1293723920
      // 5d7: i2l
      // 5d8: ldc_w 1088681395
      // 5db: i2l
      // 5dc: lxor
      // 5dd: l2i
      // 5de: ldc_w 1415590442
      // 5e1: i2l
      // 5e2: ldc_w 385441280
      // 5e5: i2l
      // 5e6: lxor
      // 5e7: l2i
      // 5e8: isub
      // 5e9: ldc_w 1608163562
      // 5ec: i2l
      // 5ed: ldc_w 1608163557
      // 5f0: i2l
      // 5f1: lxor
      // 5f2: l2i
      // 5f3: idiv
      // 5f4: ldc2_w 2036029793
      // 5f7: l2i
      // 5f8: ldc_w 986044021
      // 5fb: ixor
      // 5fc: ixor
      // 5fd: istore 9
      // 5ff: goto 238
      // 602: ldc_w -1728713298
      // 605: i2l
      // 606: ldc_w -1891417205
      // 609: i2l
      // 60a: lxor
      // 60b: l2i
      // 60c: ldc_w 546090371
      // 60f: i2l
      // 610: ldc_w 901762708
      // 613: i2l
      // 614: lxor
      // 615: l2i
      // 616: imul
      // 617: ldc2_w 1337727041
      // 61a: l2i
      // 61b: ldc_w 247114951
      // 61e: ixor
      // 61f: ixor
      // 620: ldc_w -37198499
      // 623: i2l
      // 624: ldc_w -669627413
      // 627: i2l
      // 628: lxor
      // 629: l2i
      // 62a: iadd
      // 62b: ldc2_w 717636428
      // 62e: l2i
      // 62f: ldc_w -20697800
      // 632: ixor
      // 633: iadd
      // 634: ldc_w 2136932478
      // 637: i2l
      // 638: ldc_w 2055663187
      // 63b: i2l
      // 63c: lxor
      // 63d: l2i
      // 63e: iadd
      // 63f: istore 9
      // 641: goto 238
      // 644: ldc_w 1736388866
      // 647: i2l
      // 648: ldc_w -1829307111
      // 64b: i2l
      // 64c: lxor
      // 64d: l2i
      // 64e: istore 9
      // 650: iload 9
      // 652: ldc2_w -651042757
      // 655: l2i
      // 656: ldc_w -1038423688
      // 659: ixor
      // 65a: invokestatic com/nnpg/aliceclient/access/b/fW.A (II)I
      // 65d: istore 9
      // 65f: goto 238
      // 662: ldc_w -2010208553
      // 665: i2l
      // 666: ldc_w 1246948447
      // 669: i2l
      // 66a: lxor
      // 66b: l2i
      // 66c: istore 9
      // 66e: iload 9
      // 670: ldc_w 599727029
      // 673: i2l
      // 674: ldc_w -817995091
      // 677: i2l
      // 678: lxor
      // 679: l2i
      // 67a: invokestatic com/nnpg/aliceclient/access/b/fW.B (II)I
      // 67d: istore 9
      // 67f: goto 238
      // 682: ldc2_w 1867473553
      // 685: l2i
      // 686: ldc_w 196621879
      // 689: ixor
      // 68a: istore 9
      // 68c: iload 9
      // 68e: ldc_w -1388639308
      // 691: invokestatic com/nnpg/aliceclient/access/b/fW.C (II)I
      // 694: istore 9
      // 696: goto 2a8
      // 699: ldc2_w -2090479777
      // 69c: l2i
      // 69d: ldc_w 525845722
      // 6a0: ixor
      // 6a1: istore 9
      // 6a3: iload 9
      // 6a5: ldc2_w 333853608
      // 6a8: l2i
      // 6a9: ldc_w -986802347
      // 6ac: ixor
      // 6ad: invokestatic com/nnpg/aliceclient/access/b/fW.D (II)I
      // 6b0: istore 9
      // 6b2: goto 2a8
      // 6b5: ldc_w 760291893
      // 6b8: i2l
      // 6b9: ldc_w -656871890
      // 6bc: i2l
      // 6bd: lxor
      // 6be: l2i
      // 6bf: istore 9
      // 6c1: iload 9
      // 6c3: ldc_w 1689774898
      // 6c6: i2l
      // 6c7: ldc_w 1265137469
      // 6ca: i2l
      // 6cb: lxor
      // 6cc: l2i
      // 6cd: invokestatic com/nnpg/aliceclient/access/b/fW.E (II)I
      // 6d0: istore 9
      // 6d2: goto 238
      // 6d5: ldc_w 117565085
      // 6d8: i2l
      // 6d9: ldc_w 1195224887
      // 6dc: i2l
      // 6dd: lxor
      // 6de: l2i
      // 6df: istore 9
      // 6e1: iload 9
      // 6e3: ldc_w -1454421311
      // 6e6: i2l
      // 6e7: ldc_w -161061824
      // 6ea: i2l
      // 6eb: lxor
      // 6ec: l2i
      // 6ed: invokestatic com/nnpg/aliceclient/access/b/fW.F (II)I
      // 6f0: istore 9
      // 6f2: goto 2f0
      // 6f5: ldc2_w 1374185344
      // 6f8: l2i
      // 6f9: ldc_w 499638240
      // 6fc: ixor
      // 6fd: istore 9
      // 6ff: iload 9
      // 701: ldc2_w -839415368
      // 704: l2i
      // 705: ldc_w -477796998
      // 708: ixor
      // 709: invokestatic com/nnpg/aliceclient/access/b/fW.G (II)I
      // 70c: istore 9
      // 70e: goto 2a8
      // 711: ldc2_w 1453241159
      // 714: l2i
      // 715: ldc_w 920762851
      // 718: ixor
      // 719: istore 9
      // 71b: iload 9
      // 71d: ldc_w -1623316375
      // 720: invokestatic com/nnpg/aliceclient/access/b/fW.H (II)I
      // 723: istore 9
      // 725: goto 2a8
      // 728: ldc_w 444456211
      // 72b: i2l
      // 72c: ldc_w -631629589
      // 72f: i2l
      // 730: lxor
      // 731: l2i
      // 732: ldc_w -256003704
      // 735: i2l
      // 736: ldc_w 728426722
      // 739: i2l
      // 73a: lxor
      // 73b: l2i
      // 73c: invokestatic java/lang/Math.max (II)I
      // 73f: ldc_w -1611458668
      // 742: i2l
      // 743: ldc_w -1577711368
      // 746: i2l
      // 747: lxor
      // 748: l2i
      // 749: isub
      // 74a: ldc_w -1245832005
      // 74d: i2l
      // 74e: ldc_w 1228836090
      // 751: i2l
      // 752: lxor
      // 753: l2i
      // 754: isub
      // 755: ldc_w -1897393721
      // 758: i2l
      // 759: ldc_w 1872284744
      // 75c: i2l
      // 75d: lxor
      // 75e: l2i
      // 75f: isub
      // 760: istore 9
      // 762: goto 238
      // 765: ldc2_w -1365057956
      // 768: l2i
      // 769: ldc_w -589919664
      // 76c: ixor
      // 76d: ldc2_w 968501509
      // 770: l2i
      // 771: ldc_w -1135321018
      // 774: ixor
      // 775: ixor
      // 776: ldc_w 1302065874
      // 779: i2l
      // 77a: ldc_w -412785998
      // 77d: i2l
      // 77e: lxor
      // 77f: l2i
      // 780: ixor
      // 781: ldc2_w -2056129314
      // 784: l2i
      // 785: ldc_w -418526688
      // 788: ixor
      // 789: iadd
      // 78a: istore 9
      // 78c: goto 238
      // 78f: ldc2_w 70967969
      // 792: l2i
      // 793: ldc_w -1004722343
      // 796: ixor
      // 797: istore 9
      // 799: iload 9
      // 79b: ldc_w 1267971935
      // 79e: i2l
      // 79f: ldc_w -1018138179
      // 7a2: i2l
      // 7a3: lxor
      // 7a4: l2i
      // 7a5: invokestatic com/nnpg/aliceclient/access/b/fW.I (II)I
      // 7a8: istore 9
      // 7aa: goto 238
      // 7ad: ldc_w 1786319266
      // 7b0: ldc_w 275314977
      // 7b3: ixor
      // 7b4: ldc2_w -95597134
      // 7b7: l2i
      // 7b8: ldc_w -2071514715
      // 7bb: ixor
      // 7bc: imul
      // 7bd: ldc2_w -1922156942
      // 7c0: l2i
      // 7c1: ldc_w -1922156935
      // 7c4: ixor
      // 7c5: idiv
      // 7c6: ldc2_w -2048222269
      // 7c9: l2i
      // 7ca: ldc_w 1281855942
      // 7cd: ixor
      // 7ce: iadd
      // 7cf: istore 9
      // 7d1: goto 238
      // 7d4: ldc2_w 1586584844
      // 7d7: l2i
      // 7d8: ldc_w -540110568
      // 7db: ixor
      // 7dc: ldc2_w -1053123051
      // 7df: l2i
      // 7e0: ldc_w -277477076
      // 7e3: ixor
      // 7e4: iadd
      // 7e5: ldc_w -741834762
      // 7e8: i2l
      // 7e9: ldc_w -394524009
      // 7ec: i2l
      // 7ed: lxor
      // 7ee: l2i
      // 7ef: imul
      // 7f0: ldc2_w -1934202595
      // 7f3: l2i
      // 7f4: ldc_w 1248318020
      // 7f7: ixor
      // 7f8: ixor
      // 7f9: ldc2_w 1308821901
      // 7fc: l2i
      // 7fd: ldc_w 572954575
      // 800: ixor
      // 801: isub
      // 802: istore 9
      // 804: goto 238
      // 807: ldc_w -701228413
      // 80a: i2l
      // 80b: ldc_w 1855638938
      // 80e: i2l
      // 80f: lxor
      // 810: l2i
      // 811: istore 9
      // 813: iload 9
      // 815: ldc_w -1903456022
      // 818: i2l
      // 819: ldc_w 1573718428
      // 81c: i2l
      // 81d: lxor
      // 81e: l2i
      // 81f: invokestatic com/nnpg/aliceclient/access/b/fW.J (II)I
      // 822: istore 9
      // 824: goto 238
      // 827: ldc_w 925738779
      // 82a: i2l
      // 82b: ldc_w -831209527
      // 82e: i2l
      // 82f: lxor
      // 830: l2i
      // 831: ldc_w -82762917
      // 834: i2l
      // 835: ldc_w -470457617
      // 838: i2l
      // 839: lxor
      // 83a: l2i
      // 83b: iadd
      // 83c: ldc_w 105216405
      // 83f: i2l
      // 840: ldc_w 2127517890
      // 843: i2l
      // 844: lxor
      // 845: l2i
      // 846: isub
      // 847: istore 9
      // 849: goto 2a8
      // 84c: ldc_w 1509998649
      // 84f: i2l
      // 850: ldc_w -1050910392
      // 853: i2l
      // 854: lxor
      // 855: l2i
      // 856: istore 9
      // 858: iload 9
      // 85a: ldc_w -612364013
      // 85d: i2l
      // 85e: ldc_w -328844293
      // 861: i2l
      // 862: lxor
      // 863: l2i
      // 864: invokestatic com/nnpg/aliceclient/access/b/fW.K (II)I
      // 867: istore 9
      // 869: goto 308
      // 86c: ldc_w -1933478874
      // 86f: ldc_w 481027452
      // 872: i2l
      // 873: ldc_w -1721500631
      // 876: i2l
      // 877: lxor
      // 878: l2i
      // 879: ixor
      // 87a: ldc2_w -1280136797
      // 87d: l2i
      // 87e: ldc_w -39814226
      // 881: ixor
      // 882: imul
      // 883: ldc2_w 1621909603
      // 886: l2i
      // 887: ldc_w -614705844
      // 88a: ixor
      // 88b: imul
      // 88c: ldc2_w -55146303
      // 88f: l2i
      // 890: ldc_w -55146298
      // 893: ixor
      // 894: idiv
      // 895: ldc_w -509454063
      // 898: i2l
      // 899: ldc_w 1529598285
      // 89c: i2l
      // 89d: lxor
      // 89e: l2i
      // 89f: ixor
      // 8a0: istore 9
      // 8a2: goto 308
      // 8a5: ldc2_w -294426610
      // 8a8: l2i
      // 8a9: ldc_w 1771410690
      // 8ac: ixor
      // 8ad: ldc_w -1370191426
      // 8b0: i2l
      // 8b1: ldc_w 1195680629
      // 8b4: i2l
      // 8b5: lxor
      // 8b6: l2i
      // 8b7: isub
      // 8b8: ldc_w -1041715839
      // 8bb: i2l
      // 8bc: ldc_w -419559566
      // 8bf: i2l
      // 8c0: lxor
      // 8c1: l2i
      // 8c2: isub
      // 8c3: ldc_w -737560354
      // 8c6: i2l
      // 8c7: ldc_w -970058327
      // 8ca: i2l
      // 8cb: lxor
      // 8cc: l2i
      // 8cd: ixor
      // 8ce: istore 9
      // 8d0: goto 32c
      // 8d3: ldc_w -1637586234
      // 8d6: i2l
      // 8d7: ldc_w -1122503132
      // 8da: i2l
      // 8db: lxor
      // 8dc: l2i
      // 8dd: ldc2_w 1524505906
      // 8e0: l2i
      // 8e1: ldc_w -814344095
      // 8e4: ixor
      // 8e5: ixor
      // 8e6: ldc_w 766387138
      // 8e9: i2l
      // 8ea: ldc_w 766387142
      // 8ed: i2l
      // 8ee: lxor
      // 8ef: l2i
      // 8f0: idiv
      // 8f1: ldc2_w 1543822369
      // 8f4: l2i
      // 8f5: ldc_w 1764107197
      // 8f8: ixor
      // 8f9: isub
      // 8fa: ldc2_w 1941266340
      // 8fd: l2i
      // 8fe: ldc_w -509154497
      // 901: ixor
      // 902: iadd
      // 903: istore 9
      // 905: goto 308
      // 908: ldc_w -1733371428
      // 90b: i2l
      // 90c: ldc_w -39504013
      // 90f: i2l
      // 910: lxor
      // 911: l2i
      // 912: bipush 8
      // 914: idiv
      // 915: ldc_w 1863209302
      // 918: i2l
      // 919: ldc_w -1447638672
      // 91c: i2l
      // 91d: lxor
      // 91e: l2i
      // 91f: invokestatic java/lang/Math.max (II)I
      // 922: ldc2_w 1366228566
      // 925: l2i
      // 926: ldc_w -1103320890
      // 929: ixor
      // 92a: isub
      // 92b: ldc_w -1582720470
      // 92e: i2l
      // 92f: ldc_w -1582720472
      // 932: i2l
      // 933: lxor
      // 934: l2i
      // 935: idiv
      // 936: ldc_w 679889571
      // 939: i2l
      // 93a: ldc_w -344345962
      // 93d: i2l
      // 93e: lxor
      // 93f: l2i
      // 940: isub
      // 941: istore 9
      // 943: goto 308
      // 946: ldc_w 1134372374
      // 949: i2l
      // 94a: ldc_w 1607603704
      // 94d: i2l
      // 94e: lxor
      // 94f: l2i
      // 950: istore 9
      // 952: iload 9
      // 954: ldc2_w -1044189427
      // 957: l2i
      // 958: ldc_w -718066970
      // 95b: ixor
      // 95c: invokestatic com/nnpg/aliceclient/access/b/fW.L (II)I
      // 95f: istore 9
      // 961: goto 344
      // 964: ldc2_w -1145553058
      // 967: l2i
      // 968: ldc_w 1029671947
      // 96b: ixor
      // 96c: ldc_w 596713852
      // 96f: i2l
      // 970: ldc_w 1354594664
      // 973: i2l
      // 974: lxor
      // 975: l2i
      // 976: ixor
      // 977: ldc2_w 133854712
      // 97a: l2i
      // 97b: ldc_w 508807417
      // 97e: ixor
      // 97f: iadd
      // 980: ldc_w -893200888
      // 983: invokestatic java/lang/Math.max (II)I
      // 986: ldc_w 910309274
      // 989: i2l
      // 98a: ldc_w -1316421247
      // 98d: i2l
      // 98e: lxor
      // 98f: l2i
      // 990: iadd
      // 991: istore 9
      // 993: goto 344
      // 996: ldc2_w 2027645689
      // 999: l2i
      // 99a: ldc_w -157843887
      // 99d: ixor
      // 99e: istore 9
      // 9a0: iload 9
      // 9a2: ldc2_w 518884171
      // 9a5: l2i
      // 9a6: ldc_w 353038588
      // 9a9: ixor
      // 9aa: invokestatic com/nnpg/aliceclient/access/b/fW.M (II)I
      // 9ad: istore 9
      // 9af: goto 378
      // 9b2: ldc_w 1773533559
      // 9b5: i2l
      // 9b6: ldc_w -761665706
      // 9b9: i2l
      // 9ba: lxor
      // 9bb: l2i
      // 9bc: istore 9
      // 9be: iload 9
      // 9c0: ldc_w 897999853
      // 9c3: i2l
      // 9c4: ldc_w -126006466
      // 9c7: i2l
      // 9c8: lxor
      // 9c9: l2i
      // 9ca: invokestatic com/nnpg/aliceclient/access/b/fW.N (II)I
      // 9cd: istore 9
      // 9cf: goto 3a8
      // 9d2: ldc_w -755537157
      // 9d5: i2l
      // 9d6: ldc_w -2068549226
      // 9d9: i2l
      // 9da: lxor
      // 9db: l2i
      // 9dc: istore 9
      // 9de: iload 9
      // 9e0: ldc2_w -1808086490
      // 9e3: l2i
      // 9e4: ldc_w -1192816663
      // 9e7: ixor
      // 9e8: invokestatic com/nnpg/aliceclient/access/b/fW.O (II)I
      // 9eb: istore 9
      // 9ed: goto 278
      // 9f0: ldc_w -1049667216
      // 9f3: istore 9
      // 9f5: iload 9
      // 9f7: ldc_w 1900814538
      // 9fa: i2l
      // 9fb: ldc_w 283273863
      // 9fe: i2l
      // 9ff: lxor
      // a00: l2i
      // a01: invokestatic com/nnpg/aliceclient/access/b/fW.P (II)I
      // a04: istore 9
      // a06: goto 2d0
      // a09: ldc2_w -2021125287
      // a0c: l2i
      // a0d: ldc_w -745734524
      // a10: ixor
      // a11: istore 9
      // a13: iload 9
      // a15: ldc_w 1981504225
      // a18: i2l
      // a19: ldc_w 745700297
      // a1c: i2l
      // a1d: lxor
      // a1e: l2i
      // a1f: invokestatic com/nnpg/aliceclient/access/b/fW.Q (II)I
      // a22: istore 9
      // a24: goto 2d0
      // a27: ldc_w -1790318830
      // a2a: i2l
      // a2b: ldc_w 1374872230
      // a2e: i2l
      // a2f: lxor
      // a30: l2i
      // a31: ldc2_w 1955630249
      // a34: l2i
      // a35: ldc_w 1638783620
      // a38: ixor
      // a39: ixor
      // a3a: ldc2_w -724343704
      // a3d: l2i
      // a3e: ldc_w -724343688
      // a41: ixor
      // a42: idiv
      // a43: ldc_w 825631555
      // a46: i2l
      // a47: ldc_w -744483724
      // a4a: i2l
      // a4b: lxor
      // a4c: l2i
      // a4d: isub
      // a4e: ldc_w 1908254772
      // a51: i2l
      // a52: ldc_w 2083430289
      // a55: i2l
      // a56: lxor
      // a57: l2i
      // a58: iadd
      // a59: istore 9
      // a5b: goto 2d0
      // a5e: ldc_w -1515490157
      // a61: i2l
      // a62: ldc_w -1645047079
      // a65: i2l
      // a66: lxor
      // a67: l2i
      // a68: ldc2_w -1761575005
      // a6b: l2i
      // a6c: ldc_w -1723301911
      // a6f: ixor
      // a70: invokestatic java/lang/Math.max (II)I
      // a73: ldc2_w -422575540
      // a76: l2i
      // a77: ldc_w -422575551
      // a7a: ixor
      // a7b: idiv
      // a7c: ldc2_w 236841238
      // a7f: l2i
      // a80: ldc_w -964868411
      // a83: ixor
      // a84: iadd
      // a85: ldc_w 1213348632
      // a88: i2l
      // a89: ldc_w 1644683428
      // a8c: i2l
      // a8d: lxor
      // a8e: l2i
      // a8f: ixor
      // a90: ldc_w -99411918
      // a93: i2l
      // a94: ldc_w 862613616
      // a97: i2l
      // a98: lxor
      // a99: l2i
      // a9a: ixor
      // a9b: istore 9
      // a9d: goto 360
      // aa0: ldc_w 182280689
      // aa3: i2l
      // aa4: ldc_w -786971869
      // aa7: i2l
      // aa8: lxor
      // aa9: l2i
      // aaa: istore 9
      // aac: iload 9
      // aae: ldc_w 345647018
      // ab1: i2l
      // ab2: ldc_w -386106598
      // ab5: i2l
      // ab6: lxor
      // ab7: l2i
      // ab8: invokestatic com/nnpg/aliceclient/access/b/fW.R (II)I
      // abb: istore 9
      // abd: goto 390
      // try (36 -> 41): 1121 java/nio/file/NoSuchFileException
      // try (63 -> 68): 1136 null
      // try (77 -> 79): 1136 null
      // try (137 -> 141): 1148 java/lang/RuntimeException
      // try (137 -> 141): 1148 java/lang/LinkageError
      // try (137 -> 141): 1163 null
      // try (170 -> 180): 1163 null
      // try (48 -> 94): 1195 null
      // try (105 -> 150): 1195 null
      // try (170 -> 199): 1195 null
      // try (212 -> 234): 1195 null
      // try (36 -> 47): 1232 null
      // try (48 -> 103): 1232 null
      // try (105 -> 150): 1232 null
      // try (170 -> 210): 1232 null
      // try (212 -> 248): 1232 null
   }

}
