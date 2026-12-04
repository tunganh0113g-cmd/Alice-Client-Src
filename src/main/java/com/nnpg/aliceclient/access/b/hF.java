package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.EnumSet;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class hF {
   private static final String a;
   private static final String b;
   private static final SecureRandom c = new SecureRandom();
   private static final Set<PosixFilePermission> d = EnumSet.of(
      PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE
   );
   private static final Set<PosixFilePermission> e = EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE);
private hF() {
   }

   public static String a() throws IOException, GeneralSecurityException {
      return b(e());
   }

   public static String b(Path param0) throws IOException, GeneralSecurityException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -938034146
      // 003: l2i
      // 004: ldc -2087347144
      // 006: ixor
      // 007: istore 7
      // 009: iload 7
      // 00b: ldc2_w -939415079
      // 00e: l2i
      // 00f: ldc -1632663339
      // 011: ixor
      // 012: invokestatic com/nnpg/aliceclient/access/b/cH.n (II)I
      // 015: istore 7
      // 017: goto 0b6
      // 01a: aload 0
      // 01b: invokestatic com/nnpg/aliceclient/access/b/hF.h (Ljava/nio/file/Path;)[B
      // 01e: astore 1
      // 01f: goto 40c
      // 022: new java/lang/StringBuilder
      // 025: dup
      // 026: invokespecial java/lang/StringBuilder.<init> ()V
      // 029: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 02c: bipush 14
      // 02e: aaload
      // 02f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 032: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 035: bipush 9
      // 037: aaload
      // 038: ldc ""
      // 03a: invokestatic java/lang/System.getProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 03d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 040: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 043: bipush 18
      // 045: aaload
      // 046: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 049: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 04c: bipush 5
      // 04d: aaload
      // 04e: ldc ""
      // 050: invokestatic java/lang/System.getProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 053: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 056: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 059: astore 2
      // 05a: aload 1
      // 05b: aload 2
      // 05c: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 05f: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 062: invokestatic com/nnpg/aliceclient/access/b/hF.g ([B[B)[B
      // 065: astore 3
      // 066: goto 42c
      // 069: aload 3
      // 06a: invokestatic com/nnpg/aliceclient/access/b/hF.f ([B)Ljava/lang/String;
      // 06d: astore 4
      // 06f: goto 44c
      // 072: aload 3
      // 073: ldc2_w 120568789
      // 076: l2i
      // 077: ldc 120568789
      // 079: ixor
      // 07a: invokestatic java/util/Arrays.fill ([BB)V
      // 07d: goto 46b
      // 080: aload 1
      // 081: ldc -81890257
      // 083: i2l
      // 084: ldc -81890257
      // 086: i2l
      // 087: lxor
      // 088: l2i
      // 089: invokestatic java/util/Arrays.fill ([BB)V
      // 08c: aload 4
      // 08e: areturn
      // 08f: astore 5
      // 091: goto 48b
      // 094: aload 3
      // 095: ldc2_w 166021787
      // 098: l2i
      // 099: ldc 166021787
      // 09b: ixor
      // 09c: invokestatic java/util/Arrays.fill ([BB)V
      // 09f: aload 5
      // 0a1: athrow
      // 0a2: astore 6
      // 0a4: goto 4cf
      // 0a7: aload 1
      // 0a8: ldc 403204303
      // 0aa: i2l
      // 0ab: ldc 403204303
      // 0ad: i2l
      // 0ae: lxor
      // 0af: l2i
      // 0b0: invokestatic java/util/Arrays.fill ([BB)V
      // 0b3: aload 6
      // 0b5: athrow
      // 0b6: iload 7
      // 0b8: tableswitch -158 1630612380 1630612381 -158 196
      // 0d0: iload 7
      // 0d2: tableswitch -176 1446793261 1446793262 -176 243
      // 0e8: iload 7
      // 0ea: tableswitch -129 816776023 816776024 -129 219
      // 100: iload 7
      // 102: tableswitch -144 -313602916 -313602914 -144 -130 332
      // 11c: iload 7
      // 11e: tableswitch -143 -1181695559 -1181695558 461 -143
      // 134: iload 7
      // 136: tableswitch -162 -1888808238 -1888808237 502 -162
      // 14c: iload 7
      // 14e: tableswitch -172 1973731244 1973731245 -172 578
      // 164: iload 7
      // 166: tableswitch -191 1928526896 1928526897 95 -191
      // 17c: nop
      // 17d: ldc -657747688
      // 17f: i2l
      // 180: ldc 1733005592
      // 182: i2l
      // 183: lxor
      // 184: l2i
      // 185: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 188: ldc2_w -1818102940
      // 18b: l2i
      // 18c: ldc -744361116
      // 18e: ixor
      // 18f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 192: ldc2_w 217750591
      // 195: l2i
      // 196: ldc -1275421633
      // 198: ixor
      // 199: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 19c: ldc2_w 1826486703
      // 19f: l2i
      // 1a0: ldc 773192111
      // 1a2: ixor
      // 1a3: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1a6: invokestatic com/nnpg/aliceclient/access/b/nv.a (FFFF)F
      // 1a9: pop
      // 1aa: ldc2_w 838176788
      // 1ad: l2i
      // 1ae: ldc -702557507
      // 1b0: ixor
      // 1b1: istore 7
      // 1b3: iload 7
      // 1b5: ldc 1521157925
      // 1b7: i2l
      // 1b8: ldc 1421658668
      // 1ba: i2l
      // 1bb: lxor
      // 1bc: l2i
      // 1bd: invokestatic com/nnpg/aliceclient/access/b/cH.g (II)I
      // 1c0: istore 7
      // 1c2: goto 0b6
      // 1c5: ldc -692301483
      // 1c7: i2l
      // 1c8: ldc -692301481
      // 1ca: i2l
      // 1cb: lxor
      // 1cc: l2i
      // 1cd: ldc2_w 550498833
      // 1d0: l2i
      // 1d1: ldc 550498844
      // 1d3: ixor
      // 1d4: invokestatic com/nnpg/aliceclient/access/b/dq.d (II)[I
      // 1d7: pop
      // 1d8: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1db: bipush 17
      // 1dd: aaload
      // 1de: bipush 32
      // 1e0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1e3: ldc2_w -1547301509245644013
      // 1e6: lxor
      // 1e7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ea: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1ed: bipush 11
      // 1ef: aaload
      // 1f0: bipush 32
      // 1f2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1f5: ldc2_w 6919968770554416533
      // 1f8: lxor
      // 1f9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1fc: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1ff: bipush 19
      // 201: aaload
      // 202: bipush 32
      // 204: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 207: ldc2_w -8291642895314605896
      // 20a: lxor
      // 20b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 20e: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 211: bipush 10
      // 213: aaload
      // 214: bipush 32
      // 216: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 219: ldc2_w 5476337373639288424
      // 21c: lxor
      // 21d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 220: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 223: bipush 2
      // 224: aaload
      // 225: bipush 32
      // 227: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 22a: ldc2_w 3844978015468099913
      // 22d: lxor
      // 22e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 231: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 234: bipush 12
      // 236: aaload
      // 237: bipush 32
      // 239: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23c: ldc2_w -2347747781590425541
      // 23f: lxor
      // 240: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 243: invokestatic com/nnpg/aliceclient/access/b/kz.j (DDDDDD)Ljava/lang/Boolean;
      // 246: pop
      // 247: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 24a: bipush 6
      // 24c: aaload
      // 24d: areturn
      // 24e: nop
      // 24f: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 252: bipush 13
      // 254: aaload
      // 255: bipush 32
      // 257: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 25a: ldc2_w 2545632588793194816
      // 25d: lxor
      // 25e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 261: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 264: bipush 8
      // 266: aaload
      // 267: bipush 32
      // 269: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 26c: ldc2_w 7035677127832783341
      // 26f: lxor
      // 270: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 273: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 276: bipush 23
      // 278: aaload
      // 279: bipush 32
      // 27b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 27e: ldc2_w -663957817955251557
      // 281: lxor
      // 282: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 285: dconst_0
      // 286: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 289: bipush 24
      // 28b: aaload
      // 28c: bipush 32
      // 28e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 291: ldc2_w -7277825846640844334
      // 294: lxor
      // 295: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 298: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 29b: bipush 15
      // 29d: aaload
      // 29e: bipush 32
      // 2a0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a3: ldc2_w -3405677349197361759
      // 2a6: lxor
      // 2a7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2aa: invokestatic com/nnpg/aliceclient/access/b/kz.h (DDDDDD)[D
      // 2ad: pop
      // 2ae: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 2b1: bipush 7
      // 2b3: aaload
      // 2b4: bipush 32
      // 2b6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2b9: ldc2_w -6918926260377046545
      // 2bc: lxor
      // 2bd: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 2c0: bipush 16
      // 2c2: aaload
      // 2c3: bipush 32
      // 2c5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c8: ldc2_w 5219831210776270147
      // 2cb: lxor
      // 2cc: invokestatic com/nnpg/aliceclient/access/b/bi.l (JJ)Z
      // 2cf: pop
      // 2d0: ldc2_w 433117633
      // 2d3: l2i
      // 2d4: ldc -896774061
      // 2d6: ixor
      // 2d7: istore 7
      // 2d9: iload 7
      // 2db: ldc -1345825759
      // 2dd: i2l
      // 2de: ldc 29763951
      // 2e0: i2l
      // 2e1: lxor
      // 2e2: l2i
      // 2e3: invokestatic com/nnpg/aliceclient/access/b/cH.h (II)I
      // 2e6: istore 7
      // 2e8: goto 100
      // 2eb: nop
      // 2ec: invokestatic com/nnpg/aliceclient/access/b/dt.m ()V
      // 2ef: invokestatic com/nnpg/aliceclient/bridge/BetterChatBridge.bypassing ()Z
      // 2f2: pop
      // 2f3: ldc2_w 938154263
      // 2f6: l2i
      // 2f7: ldc 1055515398
      // 2f9: ixor
      // 2fa: ldc2_w 962195881
      // 2fd: l2i
      // 2fe: ldc -1217616763
      // 300: ixor
      // 301: ixor
      // 302: ldc -1736543031
      // 304: i2l
      // 305: ldc 115545593
      // 307: i2l
      // 308: lxor
      // 309: l2i
      // 30a: isub
      // 30b: ldc 442521968
      // 30d: i2l
      // 30e: ldc 400641385
      // 310: i2l
      // 311: lxor
      // 312: l2i
      // 313: invokestatic java/lang/Math.max (II)I
      // 316: ldc2_w -894830381
      // 319: l2i
      // 31a: ldc -1520786622
      // 31c: ixor
      // 31d: imul
      // 31e: ldc 1561409273
      // 320: i2l
      // 321: ldc -7960877
      // 323: i2l
      // 324: lxor
      // 325: l2i
      // 326: iadd
      // 327: istore 7
      // 329: goto 11c
      // 32c: nop
      // 32d: invokestatic com/nnpg/aliceclient/access/b/J.a ()Z
      // 330: pop
      // 331: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 334: bipush 21
      // 336: aaload
      // 337: bipush 32
      // 339: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 33c: ldc2_w -6106458174770091207
      // 33f: lxor
      // 340: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 343: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 346: bipush 3
      // 347: aaload
      // 348: bipush 32
      // 34a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 34d: ldc2_w 8893343441112921813
      // 350: lxor
      // 351: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 354: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 357: bipush 22
      // 359: aaload
      // 35a: bipush 32
      // 35c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 35f: ldc2_w 7448609212252042796
      // 362: lxor
      // 363: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 366: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 369: bipush 20
      // 36b: aaload
      // 36c: bipush 32
      // 36e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 371: ldc2_w 7790686373424489613
      // 374: lxor
      // 375: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 378: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 37b: bipush 4
      // 37c: aaload
      // 37d: bipush 32
      // 37f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 382: ldc2_w 8352914240413002502
      // 385: lxor
      // 386: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 389: invokestatic com/nnpg/aliceclient/access/b/gc.f (DDDDD)Z
      // 38c: pop
      // 38d: goto 094
      // 390: nop
      // 391: ldc2_w -913519902
      // 394: l2i
      // 395: ldc_w -913519902
      // 398: ixor
      // 399: ldc2_w 746204923
      // 39c: l2i
      // 39d: ldc_w 746204922
      // 3a0: ixor
      // 3a1: ldc2_w 241388151
      // 3a4: l2i
      // 3a5: ldc_w 241388149
      // 3a8: ixor
      // 3a9: ldc_w 757065594
      // 3ac: i2l
      // 3ad: ldc_w 757065595
      // 3b0: i2l
      // 3b1: lxor
      // 3b2: l2i
      // 3b3: ldc2_w -1553336177
      // 3b6: l2i
      // 3b7: ldc_w -1553336178
      // 3ba: ixor
      // 3bb: ldc_w 2103884198
      // 3be: i2l
      // 3bf: ldc_w 2103884199
      // 3c2: i2l
      // 3c3: lxor
      // 3c4: l2i
      // 3c5: ldc_w 730696422
      // 3c8: i2l
      // 3c9: ldc_w -730696423
      // 3cc: i2l
      // 3cd: lxor
      // 3ce: l2i
      // 3cf: ldc2_w -1359384952
      // 3d2: l2i
      // 3d3: ldc_w -1359384951
      // 3d6: ixor
      // 3d7: ldc2_w -891030856
      // 3da: l2i
      // 3db: ldc_w -891030856
      // 3de: ixor
      // 3df: ldc_w -1652014947
      // 3e2: i2l
      // 3e3: ldc_w -1652014948
      // 3e6: i2l
      // 3e7: lxor
      // 3e8: l2i
      // 3e9: ldc_w 1196652690
      // 3ec: i2l
      // 3ed: ldc_w 1196652688
      // 3f0: i2l
      // 3f1: lxor
      // 3f2: l2i
      // 3f3: ldc_w 230163759
      // 3f6: i2l
      // 3f7: ldc_w -230163760
      // 3fa: i2l
      // 3fb: lxor
      // 3fc: l2i
      // 3fd: ldc2_w 834540981
      // 400: l2i
      // 401: ldc_w -834540982
      // 404: ixor
      // 405: invokestatic com/nnpg/aliceclient/access/b/tm.q (ZIIIIZIIIZIII)Z
      // 408: pop
      // 409: goto 0a2
      // 40c: ldc_w 533926547
      // 40f: i2l
      // 410: ldc_w -596732146
      // 413: i2l
      // 414: lxor
      // 415: l2i
      // 416: istore 7
      // 418: iload 7
      // 41a: ldc_w 1587340616
      // 41d: i2l
      // 41e: ldc_w 1555421795
      // 421: i2l
      // 422: lxor
      // 423: l2i
      // 424: invokestatic com/nnpg/aliceclient/access/b/cH.i (II)I
      // 427: istore 7
      // 429: goto 0d0
      // 42c: ldc_w 1389817099
      // 42f: i2l
      // 430: ldc_w 1831171163
      // 433: i2l
      // 434: lxor
      // 435: l2i
      // 436: istore 7
      // 438: iload 7
      // 43a: ldc_w -808763431
      // 43d: i2l
      // 43e: ldc_w -941605221
      // 441: i2l
      // 442: lxor
      // 443: l2i
      // 444: invokestatic com/nnpg/aliceclient/access/b/cH.j (II)I
      // 447: istore 7
      // 449: goto 0e8
      // 44c: ldc2_w 1856399926
      // 44f: l2i
      // 450: ldc_w 412534499
      // 453: ixor
      // 454: ldc2_w -12488352
      // 457: l2i
      // 458: ldc_w -1273704505
      // 45b: ixor
      // 45c: ixor
      // 45d: ldc2_w 2103411527
      // 460: l2i
      // 461: ldc_w -759809683
      // 464: ixor
      // 465: iadd
      // 466: istore 7
      // 468: goto 100
      // 46b: ldc_w -874733895
      // 46e: i2l
      // 46f: ldc_w 530253033
      // 472: i2l
      // 473: lxor
      // 474: l2i
      // 475: istore 7
      // 477: iload 7
      // 479: ldc_w -785343675
      // 47c: i2l
      // 47d: ldc_w 372357031
      // 480: i2l
      // 481: lxor
      // 482: l2i
      // 483: invokestatic com/nnpg/aliceclient/access/b/cH.k (II)I
      // 486: istore 7
      // 488: goto 100
      // 48b: ldc2_w -1477834307
      // 48e: l2i
      // 48f: ldc_w 468676484
      // 492: ixor
      // 493: ldc_w 1262363800
      // 496: i2l
      // 497: ldc_w 1593018311
      // 49a: i2l
      // 49b: lxor
      // 49c: l2i
      // 49d: isub
      // 49e: ldc_w 1371709406
      // 4a1: i2l
      // 4a2: ldc_w -1186683168
      // 4a5: i2l
      // 4a6: lxor
      // 4a7: l2i
      // 4a8: iadd
      // 4a9: ldc_w 1563037664
      // 4ac: i2l
      // 4ad: ldc_w 801748065
      // 4b0: i2l
      // 4b1: lxor
      // 4b2: l2i
      // 4b3: imul
      // 4b4: ldc_w -1824139480
      // 4b7: i2l
      // 4b8: ldc_w -158071488
      // 4bb: i2l
      // 4bc: lxor
      // 4bd: l2i
      // 4be: isub
      // 4bf: ldc_w -1387178510
      // 4c2: i2l
      // 4c3: ldc_w 1438514991
      // 4c6: i2l
      // 4c7: lxor
      // 4c8: l2i
      // 4c9: isub
      // 4ca: istore 7
      // 4cc: goto 134
      // 4cf: ldc2_w -1842535290
      // 4d2: l2i
      // 4d3: ldc_w 1695525383
      // 4d6: ixor
      // 4d7: istore 7
      // 4d9: iload 7
      // 4db: ldc_w 1717597482
      // 4de: i2l
      // 4df: ldc_w -986057069
      // 4e2: i2l
      // 4e3: lxor
      // 4e4: l2i
      // 4e5: invokestatic com/nnpg/aliceclient/access/b/cH.l (II)I
      // 4e8: istore 7
      // 4ea: goto 164
      // 4ed: ldc_w 1941803252
      // 4f0: i2l
      // 4f1: ldc_w -1733310050
      // 4f4: i2l
      // 4f5: lxor
      // 4f6: l2i
      // 4f7: istore 7
      // 4f9: iload 7
      // 4fb: ldc2_w -577365612
      // 4fe: l2i
      // 4ff: ldc_w 638101042
      // 502: ixor
      // 503: invokestatic com/nnpg/aliceclient/access/b/cH.m (II)I
      // 506: istore 7
      // 508: goto 11c
      // 50b: ldc2_w 402587486
      // 50e: l2i
      // 50f: ldc_w 79971155
      // 512: ixor
      // 513: ldc2_w -559875381
      // 516: l2i
      // 517: ldc_w 719835588
      // 51a: ixor
      // 51b: imul
      // 51c: ldc2_w 1879601827
      // 51f: l2i
      // 520: ldc_w 1677002420
      // 523: ixor
      // 524: isub
      // 525: istore 7
      // 527: goto 14c
      // try (49 -> 53): 567 null
      // try (70 -> 72): 567 null
      // try (17 -> 60): 582 null
      // try (70 -> 82): 582 null
   }

   public static byte[] c() throws IOException, GeneralSecurityException {
      return d(e());
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] d(Path var0) throws IOException, GeneralSecurityException {
      int var5 = -2119756891;
      var5 = cH.z(var5, 732548294);
      switch (var5) {
         case -1929305194:
         default:
            byte[] var1 = h(var0);
            var5 = 890628458;
            var5 = cH.x(var5, 2093111428);
            switch (var5) {
               case -2087604259:
                  break;
               case -2087604258:
               default:
                  byte[] var3;
                  try {
                     Mac var2 = Mac.getInstance("HmacSHA256");
                     var2.init(new SecretKeySpec(var1, "HmacSHA256"));
                     var2.update("alice-state-envelope-mac-v1".getBytes(StandardCharsets.UTF_8));
                     var3 = var2.doFina} catch (Throwable var12) {
                     Throwable var10000 = var12;
                     var5 = (-2086981795) * -644243253 / 10
                        - 1708227297;

                     Throwable var4;
                     label81:
                     while (true) {
                        switch (var5) {
                           case -1498107854:
                           default:
                              boolean var8 = false /* VF: Semaphore variable */;

                              try {
                                 var8 = true;
                                 var4 = var10000;
                                 var8 = false;
                                 break label81;
                              } finally {
                                 if (var8) {
                                    var5 = (-2086981795) * -644243253 / 10
                                       - 1708227297;
                                    break;
                                 }
                              }
                           case -1498107853:
                              ul.a();
                              eH.c(Long.parseUnsignedLong("47abg7qvj3gfl", 32) ^ 4875551486403265053L);
                              var5 = -970969801;
                              var5 = cH.w(var5, -137143824);
                        }
                     }

                     var5 = 1528414599;
                     var5 = cH.y(var5, -1645714114);
                     switch (var5) {
                        case -171164937:
                        default:
                           Arrays.fill(var1, (byte)(0));
                           throw var4;
                        case -171164936:
                           throw null;
                     }
                  }

                  var5 = (1180783541) * (858280695) - (-991498438) - (-1763236043)
                     ^ -64062892;
                  switch (var5) {
                     case 538959201:
                        mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("765iqndppkrro", 32) ^ 5541216152670859128L));
                     case 538959200:
                     default:
                        Arrays.fill(var1, (byte)(0));
                        return var3;
                  }
            }
         case -1929305195:
            return new byte[0];
      }
   }

   private static Path e() {
      return Path.of(System.getProperty("user.home"));
   }

   private static String f(byte[] var0) throws GeneralSecurityException {
      byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var1);
   }

   private static byte[] g(byte[] var0, byte[] var1) {
      byte[] var2 = new byte[var0.length + var1.length];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return var2;
   }

   private static byte[] h(Path param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w -358560087
      // 003: i2l
      // 004: ldc_w 14559716
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w -1710797584
      // 00d: i2l
      // 00e: ldc_w -20538331
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: invokestatic java/lang/Math.max (II)I
      // 017: ldc2_w -42967915
      // 01a: l2i
      // 01b: ldc_w -1146367766
      // 01e: ixor
      // 01f: iadd
      // 020: istore 6
      // 022: goto 0ff
      // 025: aload 0
      // 026: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 029: bipush 28
      // 02b: aaload
      // 02c: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 031: astore 1
      // 032: aload 1
      // 033: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 036: bipush 37
      // 038: aaload
      // 039: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 03e: astore 2
      // 03f: aload 1
      // 040: ldc2_w -505312401
      // 043: l2i
      // 044: ldc_w -505312401
      // 047: ixor
      // 048: anewarray 523
      // 04b: invokestatic java/nio/file/Files.createDirectories (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 04e: pop
      // 04f: aload 1
      // 050: getstatic com/nnpg/aliceclient/access/b/hF.d Ljava/util/Set;
      // 053: invokestatic com/nnpg/aliceclient/access/b/hF.j (Ljava/nio/file/Path;Ljava/util/Set;)V
      // 056: aload 2
      // 057: ldc2_w 1076200773
      // 05a: l2i
      // 05b: ldc_w 1076200773
      // 05e: ixor
      // 05f: anewarray 539
      // 062: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 065: ifne 3bc
      // 068: goto 3da
      // 06b: ldc_w -1173169034
      // 06e: i2l
      // 06f: ldc_w -1173169066
      // 072: i2l
      // 073: lxor
      // 074: l2i
      // 075: newarray 8
      // 077: astore 3
      // 078: getstatic com/nnpg/aliceclient/access/b/hF.c Ljava/security/SecureRandom;
      // 07b: aload 3
      // 07c: invokevirtual java/security/SecureRandom.nextBytes ([B)V
      // 07f: goto 40d
      // 082: aload 2
      // 083: aload 3
      // 084: invokestatic com/nnpg/aliceclient/access/b/hF.i (Ljava/nio/file/Path;[B)V
      // 087: goto 451
      // 08a: aload 3
      // 08b: ldc2_w -1272718344
      // 08e: l2i
      // 08f: ldc_w -1272718344
      // 092: ixor
      // 093: invokestatic java/util/Arrays.fill ([BB)V
      // 096: goto 46f
      // 099: astore 4
      // 09b: goto 48e
      // 09e: aload 3
      // 09f: ldc_w -1175182134
      // 0a2: i2l
      // 0a3: ldc_w -1175182134
      // 0a6: i2l
      // 0a7: lxor
      // 0a8: l2i
      // 0a9: invokestatic java/util/Arrays.fill ([BB)V
      // 0ac: goto 4aa
      // 0af: astore 5
      // 0b1: goto 4c6
      // 0b4: aload 3
      // 0b5: ldc_w -181558165
      // 0b8: i2l
      // 0b9: ldc_w -181558165
      // 0bc: i2l
      // 0bd: lxor
      // 0be: l2i
      // 0bf: invokestatic java/util/Arrays.fill ([BB)V
      // 0c2: aload 5
      // 0c4: athrow
      // 0c5: aload 2
      // 0c6: getstatic com/nnpg/aliceclient/access/b/hF.e Ljava/util/Set;
      // 0c9: invokestatic com/nnpg/aliceclient/access/b/hF.j (Ljava/nio/file/Path;Ljava/util/Set;)V
      // 0cc: aload 2
      // 0cd: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 0d0: astore 3
      // 0d1: aload 3
      // 0d2: arraylength
      // 0d3: ldc2_w 2077928546
      // 0d6: l2i
      // 0d7: ldc_w 2077928514
      // 0da: ixor
      // 0db: if_icmpeq 4eb
      // 0de: goto 51e
      // 0e1: aload 3
      // 0e2: ldc_w 392320459
      // 0e5: i2l
      // 0e6: ldc_w 392320459
      // 0e9: i2l
      // 0ea: lxor
      // 0eb: l2i
      // 0ec: invokestatic java/util/Arrays.fill ([BB)V
      // 0ef: new java/io/IOException
      // 0f2: dup
      // 0f3: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 0f6: bipush 33
      // 0f8: aaload
      // 0f9: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0fc: athrow
      // 0fd: aload 3
      // 0fe: areturn
      // 0ff: iload 6
      // 101: tableswitch -220 -1415750316 -1415750315 -220 183
      // 118: iload 6
      // 11a: tableswitch -175 -1592787036 -1592787034 -175 289 -85
      // 134: iload 6
      // 136: tableswitch -180 729104784 729104788 -57 -172 -180 -85 345
      // 158: iload 6
      // 15a: tableswitch -193 1084280340 1084280341 312 -193
      // 170: iload 6
      // 172: tableswitch -212 -1599142135 -1599142134 434 -212
      // 188: iload 6
      // 18a: tableswitch -219 -573673903 -573673902 -219 413
      // 1a0: iload 6
      // 1a2: tableswitch -238 373560211 373560212 519 -238
      // 1b8: nop
      // 1b9: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1bc: bipush 36
      // 1be: aaload
      // 1bf: bipush 32
      // 1c1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1c4: ldc2_w 492373335005576122
      // 1c7: lxor
      // 1c8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1cb: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1ce: bipush 29
      // 1d0: aaload
      // 1d1: bipush 32
      // 1d3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1d6: ldc2_w -6856552543426146000
      // 1d9: lxor
      // 1da: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1dd: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1e0: bipush 35
      // 1e2: aaload
      // 1e3: bipush 32
      // 1e5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1e8: ldc2_w -5634235011247886986
      // 1eb: lxor
      // 1ec: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ef: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 1f2: bipush 39
      // 1f4: aaload
      // 1f5: bipush 32
      // 1f7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1fa: ldc2_w 938300027122267777
      // 1fd: lxor
      // 1fe: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 201: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 204: bipush 25
      // 206: aaload
      // 207: bipush 32
      // 209: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 20c: ldc2_w 8809321412427208801
      // 20f: lxor
      // 210: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 213: ldc2_w 1699520416
      // 216: l2i
      // 217: ldc_w 1699520416
      // 21a: ixor
      // 21b: invokestatic com/nnpg/aliceclient/access/b/ow.n (DDDDDZ)[D
      // 21e: pop
      // 21f: ldc2_w -348565872
      // 222: l2i
      // 223: ldc_w 406611961
      // 226: ixor
      // 227: istore 6
      // 229: iload 6
      // 22b: ldc2_w -119916140
      // 22e: l2i
      // 22f: ldc_w -2074906096
      // 232: ixor
      // 233: invokestatic com/nnpg/aliceclient/access/b/cH.q (II)I
      // 236: istore 6
      // 238: goto 0ff
      // 23b: nop
      // 23c: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 23f: bipush 27
      // 241: aaload
      // 242: bipush 32
      // 244: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 247: ldc2_w 7781404503351458958
      // 24a: lxor
      // 24b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 24e: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 251: bipush 34
      // 253: aaload
      // 254: bipush 32
      // 256: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 259: ldc2_w 3172955834060976968
      // 25c: lxor
      // 25d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 260: invokestatic com/nnpg/aliceclient/access/b/R.ae (DD)Z
      // 263: pop
      // 264: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 267: bipush 32
      // 269: aaload
      // 26a: bipush 32
      // 26c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 26f: ldc2_w -2250851206463940675
      // 272: lxor
      // 273: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 276: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 279: bipush 38
      // 27b: aaload
      // 27c: bipush 32
      // 27e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 281: ldc2_w 176063573699697966
      // 284: lxor
      // 285: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 288: invokestatic com/nnpg/aliceclient/access/b/cb.b (DD)D
      // 28b: pop2
      // 28c: goto 0c5
      // 28f: nop
      // 290: aconst_null
      // 291: athrow
      // 292: nop
      // 293: ldc_w -1216002384
      // 296: i2l
      // 297: ldc_w 1216002383
      // 29a: i2l
      // 29b: lxor
      // 29c: l2i
      // 29d: ldc_w 826472272
      // 2a0: i2l
      // 2a1: ldc_w 826472287
      // 2a4: i2l
      // 2a5: lxor
      // 2a6: l2i
      // 2a7: ldc2_w -1888621210
      // 2aa: l2i
      // 2ab: ldc_w -1888621212
      // 2ae: ixor
      // 2af: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 2b2: bipush 26
      // 2b4: aaload
      // 2b5: bipush 32
      // 2b7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ba: ldc2_w -7500852307234025125
      // 2bd: lxor
      // 2be: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2c1: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 2c4: bipush 42
      // 2c6: aaload
      // 2c7: bipush 32
      // 2c9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2cc: ldc2_w 3934858243300186276
      // 2cf: lxor
      // 2d0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2d3: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 2d6: bipush 31
      // 2d8: aaload
      // 2d9: bipush 32
      // 2db: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2de: ldc2_w -2972380923448723162
      // 2e1: lxor
      // 2e2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2e5: ldc2_w -1677242925
      // 2e8: l2i
      // 2e9: ldc_w -1677242941
      // 2ec: ixor
      // 2ed: invokestatic com/nnpg/aliceclient/access/b/py.w (IIIDDDI)[I
      // 2f0: pop
      // 2f1: ldc2_w -477749841
      // 2f4: l2i
      // 2f5: ldc_w 771139400
      // 2f8: ixor
      // 2f9: ldc2_w -219297652
      // 2fc: l2i
      // 2fd: ldc_w -219297655
      // 300: ixor
      // 301: idiv
      // 302: ldc2_w 2018168468
      // 305: l2i
      // 306: ldc_w -1591756808
      // 309: ixor
      // 30a: ixor
      // 30b: ldc2_w 925887132
      // 30e: l2i
      // 30f: ldc_w 1777156661
      // 312: ixor
      // 313: iadd
      // 314: ldc_w 719667308
      // 317: i2l
      // 318: ldc_w 265962102
      // 31b: i2l
      // 31c: lxor
      // 31d: l2i
      // 31e: iadd
      // 31f: istore 6
      // 321: goto 158
      // 324: nop
      // 325: aconst_null
      // 326: athrow
      // 327: nop
      // 328: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 32b: bipush 40
      // 32d: aaload
      // 32e: bipush 32
      // 330: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 333: ldc2_w -1066737816318024829
      // 336: lxor
      // 337: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 33a: ldc2_w -0.5
      // 33d: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 340: bipush 30
      // 342: aaload
      // 343: bipush 32
      // 345: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 348: ldc2_w 1072589801038950896
      // 34b: lxor
      // 34c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 34f: getstatic com/nnpg/aliceclient/access/b/hF.f [Ljava/lang/String;
      // 352: bipush 41
      // 354: aaload
      // 355: bipush 32
      // 357: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 35a: ldc2_w -1958203947367491553
      // 35d: lxor
      // 35e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 361: ldc2_w -1681907410
      // 364: l2i
      // 365: ldc_w -1681907410
      // 368: ixor
      // 369: ldc_w -579245600
      // 36c: i2l
      // 36d: ldc_w -579245600
      // 370: i2l
      // 371: lxor
      // 372: l2i
      // 373: ldc_w -385535175
      // 376: i2l
      // 377: ldc_w -385535173
      // 37a: i2l
      // 37b: lxor
      // 37c: l2i
      // 37d: ldc_w -1145691522
      // 380: i2l
      // 381: ldc_w -1145691266
      // 384: i2l
      // 385: lxor
      // 386: l2i
      // 387: invokestatic com/nnpg/aliceclient/access/b/br.h (DDDDZZII)I
      // 38a: pop
      // 38b: ldc_w -158337204
      // 38e: i2l
      // 38f: ldc_w 2018633184
      // 392: i2l
      // 393: lxor
      // 394: l2i
      // 395: istore 6
      // 397: iload 6
      // 399: ldc2_w -629906090
      // 39c: l2i
      // 39d: ldc_w 627142858
      // 3a0: ixor
      // 3a1: invokestatic com/nnpg/aliceclient/access/b/cH.r (II)I
      // 3a4: istore 6
      // 3a6: goto 188
      // 3a9: invokestatic com/nnpg/aliceclient/access/b/uL.a ()Z
      // 3ac: pop
      // 3ad: invokestatic com/nnpg/aliceclient/bridge/builtin/ZoomBridge.renderHands ()Z
      // 3b0: pop
      // 3b1: ldc2_w 964649326
      // 3b4: l2i
      // 3b5: ldc_w 964649326
      // 3b8: ixor
      // 3b9: newarray 8
      // 3bb: areturn
      // 3bc: ldc_w 218170135
      // 3bf: i2l
      // 3c0: ldc_w 642418802
      // 3c3: i2l
      // 3c4: lxor
      // 3c5: l2i
      // 3c6: istore 6
      // 3c8: iload 6
      // 3ca: ldc2_w 2007439957
      // 3cd: l2i
      // 3ce: ldc_w 62733752
      // 3d1: ixor
      // 3d2: invokestatic com/nnpg/aliceclient/access/b/cH.s (II)I
      // 3d5: istore 6
      // 3d7: goto 118
      // 3da: ldc2_w 650041856
      // 3dd: l2i
      // 3de: ldc_w -1726739515
      // 3e1: ixor
      // 3e2: ldc2_w -519262713
      // 3e5: l2i
      // 3e6: ldc_w -519262708
      // 3e9: ixor
      // 3ea: idiv
      // 3eb: ldc2_w -42175279
      // 3ee: l2i
      // 3ef: ldc_w -749081934
      // 3f2: ixor
      // 3f3: ixor
      // 3f4: ldc_w 569133767
      // 3f7: i2l
      // 3f8: ldc_w 1188852114
      // 3fb: i2l
      // 3fc: lxor
      // 3fd: l2i
      // 3fe: ixor
      // 3ff: ldc2_w 1681206708
      // 402: l2i
      // 403: ldc_w 1980349031
      // 406: ixor
      // 407: ixor
      // 408: istore 6
      // 40a: goto 118
      // 40d: ldc_w -475895036
      // 410: i2l
      // 411: ldc_w 461682626
      // 414: i2l
      // 415: lxor
      // 416: l2i
      // 417: ldc_w 1797427104
      // 41a: i2l
      // 41b: ldc_w -84284329
      // 41e: i2l
      // 41f: lxor
      // 420: l2i
      // 421: ixor
      // 422: ldc2_w 186447332
      // 425: l2i
      // 426: ldc_w -1530770459
      // 429: ixor
      // 42a: imul
      // 42b: ldc_w 1279235430
      // 42e: i2l
      // 42f: ldc_w -2040616451
      // 432: i2l
      // 433: lxor
      // 434: l2i
      // 435: invokestatic java/lang/Math.max (II)I
      // 438: ldc_w -1067771467
      // 43b: i2l
      // 43c: ldc_w -1680542795
      // 43f: i2l
      // 440: lxor
      // 441: l2i
      // 442: ixor
      // 443: ldc2_w -471942551
      // 446: l2i
      // 447: ldc_w -1706685238
      // 44a: ixor
      // 44b: ixor
      // 44c: istore 6
      // 44e: goto 134
      // 451: ldc_w 972667219
      // 454: i2l
      // 455: ldc_w 865317553
      // 458: i2l
      // 459: lxor
      // 45a: l2i
      // 45b: istore 6
      // 45d: iload 6
      // 45f: ldc2_w 1564552829
      // 462: l2i
      // 463: ldc_w -648749146
      // 466: ixor
      // 467: invokestatic com/nnpg/aliceclient/access/b/cH.t (II)I
      // 46a: istore 6
      // 46c: goto 134
      // 46f: ldc2_w -954906764
      // 472: l2i
      // 473: ldc_w -329331695
      // 476: ixor
      // 477: ldc2_w -1003327808
      // 47a: l2i
      // 47b: ldc_w -1003327805
      // 47e: ixor
      // 47f: idiv
      // 480: ldc2_w -241079638
      // 483: l2i
      // 484: ldc_w 1589647040
      // 487: ixor
      // 488: ixor
      // 489: istore 6
      // 48b: goto 118
      // 48e: ldc2_w -804433684
      // 491: l2i
      // 492: ldc_w 512806380
      // 495: ixor
      // 496: istore 6
      // 498: iload 6
      // 49a: ldc2_w -1029749830
      // 49d: l2i
      // 49e: ldc_w 1428216752
      // 4a1: ixor
      // 4a2: invokestatic com/nnpg/aliceclient/access/b/cH.u (II)I
      // 4a5: istore 6
      // 4a7: goto 170
      // 4aa: ldc2_w -312590048
      // 4ad: l2i
      // 4ae: ldc_w -971650491
      // 4b1: ixor
      // 4b2: istore 6
      // 4b4: iload 6
      // 4b6: ldc2_w -388933399
      // 4b9: l2i
      // 4ba: ldc_w -866670409
      // 4bd: ixor
      // 4be: invokestatic com/nnpg/aliceclient/access/b/cH.v (II)I
      // 4c1: istore 6
      // 4c3: goto 118
      // 4c6: ldc_w -271854261
      // 4c9: i2l
      // 4ca: ldc_w 24342875
      // 4cd: i2l
      // 4ce: lxor
      // 4cf: l2i
      // 4d0: ldc_w 1143708936
      // 4d3: i2l
      // 4d4: ldc_w 1839869516
      // 4d7: i2l
      // 4d8: lxor
      // 4d9: l2i
      // 4da: invokestatic java/lang/Math.max (II)I
      // 4dd: ldc2_w -489903047
      // 4e0: l2i
      // 4e1: ldc_w -586609431
      // 4e4: ixor
      // 4e5: ixor
      // 4e6: istore 6
      // 4e8: goto 1a0
      // 4eb: ldc2_w 1473261118
      // 4ee: l2i
      // 4ef: ldc_w -955905260
      // 4f2: ixor
      // 4f3: ldc2_w 100111283
      // 4f6: l2i
      // 4f7: ldc_w -1896141993
      // 4fa: ixor
      // 4fb: ixor
      // 4fc: ldc2_w -784478855
      // 4ff: l2i
      // 500: ldc_w 988996232
      // 503: ixor
      // 504: ixor
      // 505: ldc2_w -940182357
      // 508: l2i
      // 509: ldc_w -128450904
      // 50c: ixor
      // 50d: iadd
      // 50e: ldc_w 1916005613
      // 511: i2l
      // 512: ldc_w 1987155551
      // 515: i2l
      // 516: lxor
      // 517: l2i
      // 518: isub
      // 519: istore 6
      // 51b: goto 134
      // 51e: ldc_w -2018330495
      // 521: i2l
      // 522: ldc_w 464653219
      // 525: i2l
      // 526: lxor
      // 527: l2i
      // 528: ldc_w 41999088
      // 52b: i2l
      // 52c: ldc_w -1851774802
      // 52f: i2l
      // 530: lxor
      // 531: l2i
      // 532: iadd
      // 533: ldc2_w -1734681876
      // 536: l2i
      // 537: ldc_w -1181337795
      // 53a: ixor
      // 53b: invokestatic java/lang/Math.max (II)I
      // 53e: ldc_w -1516019381
      // 541: i2l
      // 542: ldc_w 1508965720
      // 545: i2l
      // 546: lxor
      // 547: l2i
      // 548: iadd
      // 549: istore 6
      // 54b: goto 134
      // 54e: ldc2_w 851941434
      // 551: l2i
      // 552: ldc_w 1191225107
      // 555: ixor
      // 556: ldc2_w 469967561
      // 559: l2i
      // 55a: ldc_w 1941549615
      // 55d: ixor
      // 55e: invokestatic java/lang/Math.max (II)I
      // 561: ldc2_w 1795892312
      // 564: l2i
      // 565: ldc_w -1421349807
      // 568: ixor
      // 569: imul
      // 56a: ldc_w 567879212
      // 56d: i2l
      // 56e: ldc_w 497235815
      // 571: i2l
      // 572: lxor
      // 573: l2i
      // 574: isub
      // 575: ldc_w -1803949005
      // 578: i2l
      // 579: ldc_w -976089856
      // 57c: i2l
      // 57d: lxor
      // 57e: l2i
      // 57f: ixor
      // 580: istore 6
      // 582: goto 158
      // 585: ldc_w -1595702588
      // 588: i2l
      // 589: ldc_w -1593261470
      // 58c: i2l
      // 58d: lxor
      // 58e: l2i
      // 58f: ldc_w -2019243659
      // 592: i2l
      // 593: ldc_w 1181863671
      // 596: i2l
      // 597: lxor
      // 598: l2i
      // 599: isub
      // 59a: ldc_w 1099883263
      // 59d: i2l
      // 59e: ldc_w 600385580
      // 5a1: i2l
      // 5a2: lxor
      // 5a3: l2i
      // 5a4: isub
      // 5a5: istore 6
      // 5a7: goto 188
      // try (64 -> 68): 611 java/nio/file/FileAlreadyExistsException
      // try (64 -> 68): 641 null
      // try (75 -> 77): 641 null
      // try (86 -> 88): 641 null
   }

   private static void i(Path var0, byte[] var1) throws IOException {
      int var3 = Math.max(Math.max(1525185196, 33868015) / 2, 1130091768)
         + -1380944214
         - 766848230;

      label49:
      while (true) {
         switch (var3) {
            case -1017700677:
               break label49;
            case -1017700676:
            default:
               try {
                  FileAttribute[] var10001 = new FileAttribute[1];
                  var10001[0] = PosixFilePermissions.asFileAttribute(e);
                  Files.createFile(var0, var10001);
               } catch (UnsupportedOperationException | IOException var5) {
                  var3 = 2105588226;
                  var3 = cH.e(var3, 403001141);
                  switch (var3) {
                     case 1863864435:
                        rW.l(10, 2446, 10);
                        return;
                     case 1863864436:
                     default:
                        if (!Files.exists(var0)) {
                           var3 = Math.max(
                                 -1351419576 + 251840082
                                    ^ 348178229
                                    ^ 1281729542,
                                 -1452587530
                              )
                              ^ 1985562905;
                           switch (var3) {
                              case -1870031440:
                              default:
                                 Files.createFile(var0);
                                 var3 = 650626590;
                                 var3 = cH.d(var3, 922101398);
                                 continue;
                              case -1870031439:
                                 ma.h(
                                    (boolean)(1),
                                    (boolean)(1),
                                    (boolean)((int)-628873602L ^ true),
                                    (boolean)((int)1932472629L ^ true),
                                    (boolean)((int)117246013L ^ true),
                                    (boolean)((int)-1523226809L ^ true)
                                 );
                                 return;
                           }
                        } else {
                           var3 = 650626590;
                           var3 = cH.c(var3, -1325900045);
                           continue;
                        }
                  }
               }

               var3 = 1865203531;
               var3 = cH.a(var3, -398953378);
               break;
            case -1017700675:
               var3 = 650626590;
               var3 = cH.b(var3, 1315182307);
               break;
            case -1017700674:
               if.a();
               bY.a();
               break label49;
            case -1017700673:
               var3 = (((-276277314) + -1542560093) * 235800461 - -309855378)
                     / (5)
                  - 1188848299;
               break;
            case -1017700672:
               try {
                  OpenOption[] var10002 = new OpenOption[1];
                  var10002[0] = StandardOpenOption.WRITE;
                  Files.write(var0, var1, var10002);
               } catch (IOException var4) {
                  var3 = -262828771;
                  var3 = cH.f(var3, 101993021);
                  switch (var3) {
                     case 1662397478:
                        oY.k((boolean)((int)845663273L ^ true), (boolean)((int)338153050L ^ true));
                        GuiDraw.withAlpha(9, 1);
                     case 1662397479:
                  }

                  Files.deleteIfExists(var0);
                  throw var4;
               }

               var3 = (101964412) * -897616417 - -7629704 ^ 1497986867;
         }
      }

      j(var0, e);
   }

   private static void j(Path var0, Set<PosixFilePermission> var1) {
      int var3 = (
            Math.max(Math.max(241205566, -158272484) + 583691696, 1284168154)
               ^ -1120127418
         )
         - (-990517298);

      while (true) {
         switch (var3) {
            case 750847950:
            default:
               try {
                  Files.setPosixFilePermissions(var0, var1);
               } catch (UnsupportedOperationException | IOException var4) {
                  var3 = -1296003611;
                  var3 = cH.p(var3, -1192168763);
                  switch (var3) {
                     case -1084343754:
                     default:
                        var3 = (1796180389 + (251746558)) * (1948622853)
                           - (-1231662461)
                           + (1439567141);
                        continue;
                     case -1084343753:
                        tz.e(4, 10, Long.parseUnsignedLong("erp182dmadf4", 32) ^ 535683442049103329L);
                        return;
                  }
               }

               var3 = 466521599;
               var3 = cH.o(var3, -1543706458);
               break;
            case 750847951:
               throw null;
            case 750847952:
               var3 = (1796180389 + 251746558) * 1948622853
                  - -1231662461
                  + (1439567141);
               break;
            case 750847953:
               return;
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("٢ѯމ۵ޛػԳׇ܂Ӊ߉ԻԢټߠҔҴۧߒ݀ܞՎձ܂ТѸ\u05ebӛؗٛѓҶԙҢ", var10000, 0, 2, -1143880177);
      _s = var10000;
      a = _s[0];
      b = _s[1];
}

}
