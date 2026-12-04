package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.module.ModuleGate;
import com.nnpg.aliceclient.core.module.Modules;
import java.io.IOException;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class tr {
   private static final Logger a = LoggerFactory.getLogger("ALICE Access");
   private static final String b;
   private static final String c;
   private static final cA d = new cA();
   private static boolean e;
   private static eG f;
private tr() {
   }

   public static synchronized eG a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc 43418223
      // 002: i2l
      // 003: ldc 1060968344
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: istore 4
      // 00a: iload 4
      // 00c: ldc 1056519656
      // 00e: i2l
      // 00f: ldc -147552200
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: invokestatic com/nnpg/aliceclient/access/b/dD.j (II)I
      // 017: istore 4
      // 019: goto 188
      // 01c: getstatic com/nnpg/aliceclient/access/b/tr.e Z
      // 01f: ifeq 2e9
      // 022: goto 304
      // 025: getstatic com/nnpg/aliceclient/access/b/tr.f Lcom/nnpg/aliceclient/access/b/eG;
      // 028: areturn
      // 029: ldc -1497508660
      // 02b: i2l
      // 02c: ldc -1497508659
      // 02e: i2l
      // 02f: lxor
      // 030: l2i
      // 031: putstatic com/nnpg/aliceclient/access/b/tr.e Z
      // 034: getstatic com/nnpg/aliceclient/access/b/tr.d Lcom/nnpg/aliceclient/access/b/cA;
      // 037: invokevirtual com/nnpg/aliceclient/access/b/cA.c ()V
      // 03a: ldc2_w -685030701
      // 03d: l2i
      // 03e: ldc -685030701
      // 040: ixor
      // 041: istore 0
      // 042: goto 31f
      // 045: invokestatic com/nnpg/aliceclient/access/b/tr.e ()Lcom/nnpg/aliceclient/access/b/eG;
      // 048: astore 1
      // 049: aload 1
      // 04a: putstatic com/nnpg/aliceclient/access/b/tr.f Lcom/nnpg/aliceclient/access/b/eG;
      // 04d: aload 1
      // 04e: invokevirtual com/nnpg/aliceclient/access/b/eG.b ()V
      // 051: invokestatic com/nnpg/aliceclient/access/b/ql.a ()V
      // 054: ldc2_w -335539920
      // 057: l2i
      // 058: ldc -335539919
      // 05a: ixor
      // 05b: istore 0
      // 05c: getstatic com/nnpg/aliceclient/access/b/tr.d Lcom/nnpg/aliceclient/access/b/cA;
      // 05f: invokevirtual com/nnpg/aliceclient/access/b/cA.e ()V
      // 062: goto 33d
      // 065: iload 0
      // 066: ifne 359
      // 069: goto 385
      // 06c: getstatic com/nnpg/aliceclient/access/b/tr.d Lcom/nnpg/aliceclient/access/b/cA;
      // 06f: invokevirtual com/nnpg/aliceclient/access/b/cA.d ()V
      // 072: goto 3bc
      // 075: astore 1
      // 076: getstatic com/nnpg/aliceclient/access/b/tr.a Lorg/slf4j/Logger;
      // 079: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 07c: bipush 32
      // 07e: aaload
      // 07f: aload 1
      // 080: invokevirtual java/lang/Throwable.toString ()Ljava/lang/String;
      // 083: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 088: goto 3ea
      // 08b: getstatic com/nnpg/aliceclient/core/module/ModuleGate.DENY Lcom/nnpg/aliceclient/core/module/ModuleGate;
      // 08e: invokestatic com/nnpg/aliceclient/core/module/Modules.installGate (Lcom/nnpg/aliceclient/core/module/ModuleGate;)V
      // 091: goto 41d
      // 094: goto 43b
      // 097: nop
      // 098: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 09b: bipush 35
      // 09d: aaload
      // 09e: bipush 32
      // 0a0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0a3: ldc2_w -2284417762909848919
      // 0a6: lxor
      // 0a7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0aa: ldc2_w 2.0
      // 0ad: ldc2_w -2039661748
      // 0b0: l2i
      // 0b1: ldc -2039661748
      // 0b3: ixor
      // 0b4: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 0b7: bipush 36
      // 0b9: aaload
      // 0ba: bipush 32
      // 0bc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0bf: ldc2_w 7877003084128640616
      // 0c2: lxor
      // 0c3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0c6: invokestatic com/nnpg/aliceclient/access/b/ly.t (DDZD)D
      // 0c9: pop2
      // 0ca: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 0cd: bipush 33
      // 0cf: aaload
      // 0d0: bipush 32
      // 0d2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0d5: ldc2_w -7102359548660465123
      // 0d8: lxor
      // 0d9: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 0dc: bipush 29
      // 0de: aaload
      // 0df: bipush 32
      // 0e1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0e4: ldc2_w -2963176801732539656
      // 0e7: lxor
      // 0e8: ldc -360259350
      // 0ea: i2l
      // 0eb: ldc -360259350
      // 0ed: i2l
      // 0ee: lxor
      // 0ef: l2i
      // 0f0: ldc 362241746
      // 0f2: i2l
      // 0f3: ldc 362241682
      // 0f5: i2l
      // 0f6: lxor
      // 0f7: l2i
      // 0f8: ldc 2102694010
      // 0fa: i2l
      // 0fb: ldc -2102694011
      // 0fd: i2l
      // 0fe: lxor
      // 0ff: l2i
      // 100: ldc2_w -8124991
      // 103: l2i
      // 104: ldc 8124990
      // 106: ixor
      // 107: ldc2_w -145504866
      // 10a: l2i
      // 10b: ldc 145504865
      // 10d: ixor
      // 10e: ldc 1387511346
      // 110: i2l
      // 111: ldc 1387511330
      // 113: i2l
      // 114: lxor
      // 115: l2i
      // 116: ldc2_w -1441834275
      // 119: l2i
      // 11a: ldc -1441834243
      // 11c: ixor
      // 11d: invokestatic com/nnpg/aliceclient/access/b/nq.h (JJZIIIIII)Z
      // 120: pop
      // 121: astore 2
      // 122: goto 470
      // 125: iload 0
      // 126: ifne 48e
      // 129: goto 4b8
      // 12c: getstatic com/nnpg/aliceclient/access/b/tr.d Lcom/nnpg/aliceclient/access/b/cA;
      // 12f: invokevirtual com/nnpg/aliceclient/access/b/cA.d ()V
      // 132: goto 4d6
      // 135: nop
      // 136: ldc2_w 1036498646
      // 139: l2i
      // 13a: ldc 1036498652
      // 13c: ixor
      // 13d: invokestatic com/nnpg/aliceclient/access/b/uK.c (I)I
      // 140: pop
      // 141: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 144: bipush 31
      // 146: aaload
      // 147: bipush 32
      // 149: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 14c: ldc2_w -5914058941667430614
      // 14f: lxor
      // 150: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 153: ldc -770063798
      // 155: i2l
      // 156: ldc -770063797
      // 158: i2l
      // 159: lxor
      // 15a: l2i
      // 15b: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 15e: bipush 28
      // 160: aaload
      // 161: bipush 32
      // 163: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 166: ldc2_w -7874198626494732157
      // 169: lxor
      // 16a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 16d: invokestatic com/nnpg/aliceclient/access/b/x.f (DID)Ljava/lang/Boolean;
      // 170: pop
      // 171: astore 3
      // 172: iload 0
      // 173: ifne 4ef
      // 176: goto 51b
      // 179: getstatic com/nnpg/aliceclient/access/b/tr.d Lcom/nnpg/aliceclient/access/b/cA;
      // 17c: invokevirtual com/nnpg/aliceclient/access/b/cA.d ()V
      // 17f: goto 537
      // 182: aload 3
      // 183: athrow
      // 184: getstatic com/nnpg/aliceclient/access/b/tr.f Lcom/nnpg/aliceclient/access/b/eG;
      // 187: areturn
      // 188: iload 4
      // 18a: tableswitch -366 26909751 26909754 222 -353 -366 -357
      // 1a8: iload 4
      // 1aa: tableswitch -357 885620796 885620797 -357 210
      // 1c0: iload 4
      // 1c2: tableswitch -349 -46321318 -46321316 -342 -349 189
      // 1dc: iload 4
      // 1de: tableswitch -361 -1893701925 -1893701923 -361 -169 -109
      // 1f8: iload 4
      // 1fa: tableswitch -367 1722867597 1722867601 110 -358 -367 -213 -206
      // 21c: iload 4
      // 21e: tableswitch -253 1868809692 1868809693 -391 -253
      // 234: iload 4
      // 236: tableswitch -189 -1735579127 -1735579125 -189 76 -180
      // 250: iload 4
      // 252: tableswitch -206 -1890011013 -1890011012 -206 22
      // 268: ldc2_w 472624445
      // 26b: l2i
      // 26c: ldc 472624438
      // 26e: ixor
      // 26f: ldc2_w -178458010
      // 272: l2i
      // 273: ldc -178458010
      // 275: ixor
      // 276: invokestatic com/nnpg/aliceclient/access/b/br.f (IZ)I
      // 279: pop
      // 27a: aconst_null
      // 27b: areturn
      // 27c: nop
      // 27d: aconst_null
      // 27e: athrow
      // 27f: nop
      // 280: aconst_null
      // 281: athrow
      // 282: nop
      // 283: ldc -1016157886
      // 285: i2l
      // 286: ldc -51467966
      // 288: i2l
      // 289: lxor
      // 28a: l2i
      // 28b: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 28e: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 291: bipush 30
      // 293: aaload
      // 294: bipush 32
      // 296: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 299: ldc2_w 7209768544324214431
      // 29c: lxor
      // 29d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2a0: getstatic com/nnpg/aliceclient/access/b/tr.g [Ljava/lang/String;
      // 2a3: bipush 34
      // 2a5: aaload
      // 2a6: bipush 32
      // 2a8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ab: ldc2_w 389954911052674284
      // 2ae: lxor
      // 2af: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2b2: invokestatic com/nnpg/aliceclient/access/b/wk.a (FDD)F
      // 2b5: pop
      // 2b6: ldc 304791179
      // 2b8: i2l
      // 2b9: ldc 368249149
      // 2bb: i2l
      // 2bc: lxor
      // 2bd: l2i
      // 2be: ldc -1062074340
      // 2c0: i2l
      // 2c1: ldc -1062074347
      // 2c3: i2l
      // 2c4: lxor
      // 2c5: l2i
      // 2c6: idiv
      // 2c7: ldc 636300571
      // 2c9: i2l
      // 2ca: ldc -1876361071
      // 2cc: i2l
      // 2cd: lxor
      // 2ce: l2i
      // 2cf: iadd
      // 2d0: ldc -765842723
      // 2d2: i2l
      // 2d3: ldc 1454088124
      // 2d5: i2l
      // 2d6: lxor
      // 2d7: l2i
      // 2d8: iadd
      // 2d9: bipush 10
      // 2db: idiv
      // 2dc: ldc2_w -523326799
      // 2df: l2i
      // 2e0: ldc 481317777
      // 2e2: ixor
      // 2e3: isub
      // 2e4: istore 4
      // 2e6: goto 234
      // 2e9: ldc2_w 719475845
      // 2ec: l2i
      // 2ed: ldc 1897289453
      // 2ef: ixor
      // 2f0: istore 4
      // 2f2: iload 4
      // 2f4: ldc 1787785770
      // 2f6: i2l
      // 2f7: ldc 572082541
      // 2f9: i2l
      // 2fa: lxor
      // 2fb: l2i
      // 2fc: invokestatic com/nnpg/aliceclient/access/b/dD.a (II)I
      // 2ff: istore 4
      // 301: goto 188
      // 304: ldc 700754235
      // 306: i2l
      // 307: ldc -1088399578
      // 309: i2l
      // 30a: lxor
      // 30b: l2i
      // 30c: istore 4
      // 30e: iload 4
      // 310: ldc2_w -1409210714
      // 313: l2i
      // 314: ldc 1106292498
      // 316: ixor
      // 317: invokestatic com/nnpg/aliceclient/access/b/dD.b (II)I
      // 31a: istore 4
      // 31c: goto 188
      // 31f: ldc_w 1652409303
      // 322: i2l
      // 323: ldc_w -1597217764
      // 326: i2l
      // 327: lxor
      // 328: l2i
      // 329: istore 4
      // 32b: iload 4
      // 32d: ldc2_w -1158513187
      // 330: l2i
      // 331: ldc_w -1237445795
      // 334: ixor
      // 335: invokestatic com/nnpg/aliceclient/access/b/dD.c (II)I
      // 338: istore 4
      // 33a: goto 1a8
      // 33d: ldc2_w -770431131
      // 340: l2i
      // 341: ldc_w 806976935
      // 344: ixor
      // 345: istore 4
      // 347: iload 4
      // 349: ldc2_w -1724200429
      // 34c: l2i
      // 34d: ldc_w -2051131162
      // 350: ixor
      // 351: invokestatic com/nnpg/aliceclient/access/b/dD.d (II)I
      // 354: istore 4
      // 356: goto 1c0
      // 359: ldc2_w -374037336
      // 35c: l2i
      // 35d: ldc_w 1481576026
      // 360: ixor
      // 361: ldc2_w -1626832575
      // 364: l2i
      // 365: ldc_w 153068930
      // 368: ixor
      // 369: ixor
      // 36a: ldc_w -349157499
      // 36d: i2l
      // 36e: ldc_w 2099436002
      // 371: i2l
      // 372: lxor
      // 373: l2i
      // 374: isub
      // 375: ldc_w -968307517
      // 378: i2l
      // 379: ldc_w 993395826
      // 37c: i2l
      // 37d: lxor
      // 37e: l2i
      // 37f: iadd
      // 380: istore 4
      // 382: goto 250
      // 385: ldc2_w 1798911272
      // 388: l2i
      // 389: ldc_w -1520738253
      // 38c: ixor
      // 38d: ldc2_w 774574038
      // 390: l2i
      // 391: ldc_w -1638098017
      // 394: ixor
      // 395: invokestatic java/lang/Math.max (II)I
      // 398: ldc_w -1650037826
      // 39b: i2l
      // 39c: ldc_w -1650037835
      // 39f: i2l
      // 3a0: lxor
      // 3a1: l2i
      // 3a2: idiv
      // 3a3: ldc_w 1746914610
      // 3a6: i2l
      // 3a7: ldc_w -1215772826
      // 3aa: i2l
      // 3ab: lxor
      // 3ac: l2i
      // 3ad: ixor
      // 3ae: ldc2_w -1745614119
      // 3b1: l2i
      // 3b2: ldc_w 1336337318
      // 3b5: ixor
      // 3b6: iadd
      // 3b7: istore 4
      // 3b9: goto 1c0
      // 3bc: ldc_w 786889903
      // 3bf: i2l
      // 3c0: ldc_w -1625467299
      // 3c3: i2l
      // 3c4: lxor
      // 3c5: l2i
      // 3c6: ldc2_w 1821210952
      // 3c9: l2i
      // 3ca: ldc_w -90546805
      // 3cd: ixor
      // 3ce: ixor
      // 3cf: ldc_w -1231423266
      // 3d2: i2l
      // 3d3: ldc_w 546006713
      // 3d6: i2l
      // 3d7: lxor
      // 3d8: l2i
      // 3d9: isub
      // 3da: ldc_w -601441142
      // 3dd: i2l
      // 3de: ldc_w 559445051
      // 3e1: i2l
      // 3e2: lxor
      // 3e3: l2i
      // 3e4: iadd
      // 3e5: istore 4
      // 3e7: goto 250
      // 3ea: ldc_w 672724200
      // 3ed: i2l
      // 3ee: ldc_w -1637543705
      // 3f1: i2l
      // 3f2: lxor
      // 3f3: l2i
      // 3f4: ldc2_w -1727031879
      // 3f7: l2i
      // 3f8: ldc_w 871581621
      // 3fb: ixor
      // 3fc: isub
      // 3fd: ldc2_w 269044254
      // 400: l2i
      // 401: ldc_w -1605555055
      // 404: ixor
      // 405: iadd
      // 406: ldc2_w -2080427288
      // 409: l2i
      // 40a: ldc_w -2080427295
      // 40d: ixor
      // 40e: idiv
      // 40f: ldc2_w -430007221
      // 412: l2i
      // 413: ldc_w -2011495154
      // 416: ixor
      // 417: iadd
      // 418: istore 4
      // 41a: goto 1f8
      // 41d: ldc_w -737999649
      // 420: i2l
      // 421: ldc_w 1718675941
      // 424: i2l
      // 425: lxor
      // 426: l2i
      // 427: istore 4
      // 429: iload 4
      // 42b: ldc2_w -826413504
      // 42e: l2i
      // 42f: ldc_w -1494106181
      // 432: ixor
      // 433: invokestatic com/nnpg/aliceclient/access/b/dD.e (II)I
      // 436: istore 4
      // 438: goto 1f8
      // 43b: ldc2_w -1332137596
      // 43e: l2i
      // 43f: ldc_w -502307332
      // 442: ixor
      // 443: ldc2_w 1207346810
      // 446: l2i
      // 447: ldc_w 1207346801
      // 44a: ixor
      // 44b: idiv
      // 44c: ldc_w -915359239
      // 44f: i2l
      // 450: ldc_w 1517969833
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: iadd
      // 457: ldc2_w 1756413762
      // 45a: l2i
      // 45b: ldc_w 1211660985
      // 45e: ixor
      // 45f: imul
      // 460: ldc_w -663046963
      // 463: i2l
      // 464: ldc_w 263267660
      // 467: i2l
      // 468: lxor
      // 469: l2i
      // 46a: iadd
      // 46b: istore 4
      // 46d: goto 1f8
      // 470: ldc_w -1738013757
      // 473: i2l
      // 474: ldc_w -889301061
      // 477: i2l
      // 478: lxor
      // 479: l2i
      // 47a: istore 4
      // 47c: iload 4
      // 47e: ldc2_w 1416607130
      // 481: l2i
      // 482: ldc_w -1276489032
      // 485: ixor
      // 486: invokestatic com/nnpg/aliceclient/access/b/dD.f (II)I
      // 489: istore 4
      // 48b: goto 1f8
      // 48e: ldc2_w -261797226
      // 491: l2i
      // 492: ldc_w 1100931172
      // 495: ixor
      // 496: ldc2_w 70020102
      // 499: l2i
      // 49a: ldc_w -1841608507
      // 49d: ixor
      // 49e: ixor
      // 49f: ldc_w -778497052
      // 4a2: i2l
      // 4a3: ldc_w 1200328067
      // 4a6: i2l
      // 4a7: lxor
      // 4a8: l2i
      // 4a9: isub
      // 4aa: ldc2_w -624236271
      // 4ad: l2i
      // 4ae: ldc_w 666116512
      // 4b1: ixor
      // 4b2: iadd
      // 4b3: istore 4
      // 4b5: goto 250
      // 4b8: ldc_w 221668341
      // 4bb: i2l
      // 4bc: ldc_w -2026151522
      // 4bf: i2l
      // 4c0: lxor
      // 4c1: l2i
      // 4c2: istore 4
      // 4c4: iload 4
      // 4c6: ldc2_w -511079860
      // 4c9: l2i
      // 4ca: ldc_w 1796917982
      // 4cd: ixor
      // 4ce: invokestatic com/nnpg/aliceclient/access/b/dD.g (II)I
      // 4d1: istore 4
      // 4d3: goto 1f8
      // 4d6: ldc_w -1300613022
      // 4d9: i2l
      // 4da: ldc_w 58823312
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: istore 4
      // 4e2: iload 4
      // 4e4: ldc_w -1638903865
      // 4e7: invokestatic com/nnpg/aliceclient/access/b/dD.h (II)I
      // 4ea: istore 4
      // 4ec: goto 250
      // 4ef: ldc_w -1487045991
      // 4f2: i2l
      // 4f3: ldc_w 477105684
      // 4f6: i2l
      // 4f7: lxor
      // 4f8: l2i
      // 4f9: ldc2_w -1682292483
      // 4fc: l2i
      // 4fd: ldc_w -299847072
      // 500: ixor
      // 501: invokestatic java/lang/Math.max (II)I
      // 504: ldc2_w 714994221
      // 507: l2i
      // 508: ldc_w 991150430
      // 50b: ixor
      // 50c: imul
      // 50d: ldc2_w -1635573826
      // 510: l2i
      // 511: ldc_w 2063989050
      // 514: ixor
      // 515: iadd
      // 516: istore 4
      // 518: goto 234
      // 51b: ldc2_w 1033583360
      // 51e: l2i
      // 51f: ldc_w -686978416
      // 522: ixor
      // 523: istore 4
      // 525: iload 4
      // 527: ldc2_w -574144613
      // 52a: l2i
      // 52b: ldc_w 202886833
      // 52e: ixor
      // 52f: invokestatic com/nnpg/aliceclient/access/b/dD.i (II)I
      // 532: istore 4
      // 534: goto 234
      // 537: ldc2_w 1487975802
      // 53a: l2i
      // 53b: ldc_w -476200457
      // 53e: ixor
      // 53f: ldc_w 1697599935
      // 542: i2l
      // 543: ldc_w 280339234
      // 546: i2l
      // 547: lxor
      // 548: l2i
      // 549: invokestatic java/lang/Math.max (II)I
      // 54c: ldc_w -1232250185
      // 54f: i2l
      // 550: ldc_w -1492948540
      // 553: i2l
      // 554: lxor
      // 555: l2i
      // 556: imul
      // 557: ldc2_w 2142494735
      // 55a: l2i
      // 55b: ldc_w -1707800949
      // 55e: ixor
      // 55f: iadd
      // 560: istore 4
      // 562: goto 234
      // 565: ldc_w 1794238924
      // 568: i2l
      // 569: ldc_w 1261304107
      // 56c: i2l
      // 56d: lxor
      // 56e: l2i
      // 56f: ldc2_w -932763428
      // 572: l2i
      // 573: ldc_w -995449879
      // 576: ixor
      // 577: ixor
      // 578: ldc_w -1508213428
      // 57b: i2l
      // 57c: ldc_w 1788073859
      // 57f: i2l
      // 580: lxor
      // 581: l2i
      // 582: invokestatic java/lang/Math.max (II)I
      // 585: ldc2_w -219988479
      // 588: l2i
      // 589: ldc_w -677786939
      // 58c: ixor
      // 58d: invokestatic java/lang/Math.max (II)I
      // 590: ldc_w -199217509
      // 593: i2l
      // 594: ldc_w 411576540
      // 597: i2l
      // 598: lxor
      // 599: l2i
      // 59a: imul
      // 59b: ldc2_w -80114080
      // 59e: l2i
      // 59f: ldc_w 822005245
      // 5a2: ixor
      // 5a3: iadd
      // 5a4: istore 4
      // 5a6: goto 1dc
      // 5a9: ldc2_w 8286843
      // 5ac: l2i
      // 5ad: ldc_w -629842481
      // 5b0: ixor
      // 5b1: ldc_w -868122976
      // 5b4: i2l
      // 5b5: ldc_w 1581325059
      // 5b8: i2l
      // 5b9: lxor
      // 5ba: l2i
      // 5bb: imul
      // 5bc: ldc2_w -193786053
      // 5bf: l2i
      // 5c0: ldc_w 1976836276
      // 5c3: ixor
      // 5c4: ixor
      // 5c5: ldc_w 7785920
      // 5c8: i2l
      // 5c9: ldc_w 142324746
      // 5cc: i2l
      // 5cd: lxor
      // 5ce: l2i
      // 5cf: iadd
      // 5d0: istore 4
      // 5d2: goto 21c
      // 5d5: ldc2_w -1504831953
      // 5d8: l2i
      // 5d9: ldc_w 1641022098
      // 5dc: ixor
      // 5dd: ldc_w 652734925
      // 5e0: i2l
      // 5e1: ldc_w 652734915
      // 5e4: i2l
      // 5e5: lxor
      // 5e6: l2i
      // 5e7: idiv
      // 5e8: ldc_w 918089009
      // 5eb: i2l
      // 5ec: ldc_w 659174015
      // 5ef: i2l
      // 5f0: lxor
      // 5f1: l2i
      // 5f2: iadd
      // 5f3: ldc_w -1253224186
      // 5f6: i2l
      // 5f7: ldc_w -1253224178
      // 5fa: i2l
      // 5fb: lxor
      // 5fc: l2i
      // 5fd: idiv
      // 5fe: ldc_w 642245995
      // 601: i2l
      // 602: ldc_w -1462042705
      // 605: i2l
      // 606: lxor
      // 607: l2i
      // 608: ixor
      // 609: istore 4
      // 60b: goto 1dc
      // try (37 -> 52): 632 java/lang/Exception
      // try (37 -> 52): 632 java/lang/LinkageError
      // try (67 -> 70): 669 java/lang/IllegalStateException
      // try (37 -> 52): 694 null
      // try (58 -> 71): 694 null
      // try (147 -> 149): 694 null
   }

   public static vI b() {
      return d.a();
   }

   public static synchronized void c() {
      int var0 = Math.max(-512968996, 1170039403) - (-83824019);

      while (true) {
         switch (var0) {
            case 1253863420:
               throw new IllegalStateException("Development gate is not permitted");
            case 1253863421:
               if (e) {
                  var0 = -1944932596 - 1096171276;
               } else {
                  var0 = Math.max(
                        Math.max((-2104982484) / (5), 941728341), 744630641
                     )
                     - -312135084;
               }
               break;
            case 1253863422:
            default:
               if (!cU.c()) {
                  var0 = Math.max(Math.max(865796683, -1251683687), -497349515)
                     - (-388066737);
               } else {
                  var0 = Math.max(-38564554, 1779360965) ^ 548571960;
               }
               break;
            case 1253863423:
               throw null;
            case 1253863424:
               throw new IllegalStateException("Access bootstrap was already attempted");
            case 1253863425:
               Modules.installGate(ModuleGate.ALLOW_ALL);
               d.b();
               return;
         }
      }
   }

   public static synchronized eG d() {
      return f;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static eG e() throws IOException, GeneralSecurityException {
      int var14 = -259626457;
      var14 = dD.o(var14, 648519618);

      while (true) {
         switch (var14) {
            case 1210290123:
               cg.c(0);
               fl.e(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1094713344),
                  Float.intBitsToFloat(1092616192)
               );
               var14 = 751731639;
               var14 = dD.k(var14, 444269271);
               break;
            case 1210290124:
            default:
               String var10000 = System.getProperty("user.home");
               String[] var10001 = new String[1];
               var10001[0] = ".alice-client";
               Path var0 = Path.of(var10000, var10001);
               byte[] var1 = hF.c();
               var14 = -77000873;
               var14 = dD.l(var14, -2081803406);
               switch (var14) {
                  case 2095351717:
                     rb.f(
                        -6,
                        2,
                        -1,
                        2,
                        1,
                        -1,
                        0,
                        (boolean)((int)-28757981L ^ true)
                     );
                     ar.i(
                        Double.longBitsToDouble(Long.parseUnsignedLong("c4b27ascjrt7o", 32) ^ -9066793510392433416L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3ejbl7o44e3tp", 32) ^ 625284832561663929L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3o1co987uaj76", 32) ^ 8936716479448304870L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9dfvc51ia0rhl", 32) ^ 2981361136573640245L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e1pfgm4gv10di", 32) ^ -2376228584798781006L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("24v7p1o2nvm4d", 32) ^ 7086687852284598413L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4nfd51u9siphu", 32) ^ -842836068925872578L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fdhsb5149anio", 32) ^ -5276095433308545448L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4ef4uli14dcd8", 32) ^ 515836621091156392L)
                     );
                  case 2095351716:
                  default:
                     od var2;
                     try {
                        var2 = new od(var0, var1, on.fileKey(var0.resolve("state.key")));
                     } catch (Throwable var16) {
                        var14 = (779013245 / (14) ^ 369673856)
                              / 2
                           + (-1443396634);
                        switch (var14) {
                           case -1264293901:
                           default:
                              Arrays.fill(var1, (byte)(0));
                              throw var16;
                           case -1264293900:
                              qk.p(Double.longBitsToDouble(Long.parseUnsignedLong("fhjnvk6j6kbdh", 32) ^ -5145362979500708431L));
                              ab.c(Double.longBitsToDouble(Long.parseUnsignedLong("4ud74rb4grnph", 32) ^ 8125871256010350385L), 0);
                              return d();
                        }
                     }

                     var14 = 1266843437;
                     var14 = dD.m(var14, 2144309079);

                     while (true) {
                        switch (var14) {
                           case -1432075422:
                              return d();
                           case -1432075421:
                           default:
                              Arrays.fill(var1, (byte)(0));
                              var14 = (
                                    -1944904237 - -2142471202 + 22345567
                                       ^ 450559109
                                 )
                                 + -1830625901;
                              break;
                           case -1432075420:
                              kw var3 = new kw(qM.c(var2));
                              me var4 = me.a();
                              if (!var4.g()) {
                                 var14 = (-1195387087 + (961364692) ^ 1937214478) / 5
                                    ^ 909852182;
                              } else {
                                 var14 = (1330560356) / (16) + -2139926163
                                    ^ 1440816469;
                              }

                              rD var5;
                              hf var6;
                              qU var7;
                              switch (var14) {
                                 case -796319723:
                                 default:
                                    throw new GeneralSecurityException("access config is not provisioned (needs an https API origin and TLS pins)");
                                 case -796319721:
                                    hU.d(3, 5);
                                    pc.i(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5fb9er88abq70", 32) ^ 1706071347960342752L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ech330aqps70b", 32) ^ -1854248283281679349L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("enruuahme6ps", 32) ^ 5117917607141776188L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("392n8qi9juaib", 32) ^ 8397780454886812235L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("b6uhd0vam4knb", 32) ^ 903584186909217515L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3upbl3rt4hivt", 32) ^ 4568186172945779709L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("39ov3sld5uu6d", 32) ^ 793728533550561485L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("fbt8qf44c3g7b", 32) ^ -5355876749710081813L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5sp7u00el9rcg", 32) ^ -7030965641786626672L)
                                    );
                                 case -796319722:
                                    var5 = new rD(var4);
                                    var6 = new hf(var4);
                                    var7 = qU.b(AliceClient.class);
                                    if (var7.e()) {
                                       var14 = 1063239528 / 7 / (6)
                                             + 1057707446
                                          ^ 427297230;
                                    } else {
                                       var14 = (
                                                -527745406
                                                   + 22427497
                                                   - (-1231937424)
                                                   + (866980189)
                                             )
                                             * -1267491177
                                          ^ -1198232075;
                                    }
                              }

                              while (true) {
                                 switch (var14) {
                                    case 1509266588:
                                       throw null;
                                    case 1509266589:
                                       String var8 = hF.a();
                                       st var9 = new st(var5, var6, var3.a(), var7, var8);
                                       oL var10 = new oL(var5, var6, var3, var7, var8);
                                       jx var11 = new jx();
                                       Executor var12 = var0x -> MinecraftClient.getInstance().execute(var0x);
                                       oQ var13 = new oQ(
                                          new nO(var5, var3::a, var8, AliceClient.class.getClassLoader()), Executors.newSingleThreadExecutor(var0x -> {
                                             Thread var1x = new Thread(var0x, "ALICE-Payload");
                                             var1x.setDaemon((boolean)((int)52286722L ^ true));
                                             return var1x;
                                          }), var12, Modules::get, ga.a()
                                       );
                                       return new eG(
                                          var12,
                                          gd.of(var2),
                                          var3,
                                          jv.of(var9),
                                          var10::a,
                                          var7x -> sl.of(new rx(var5, var6, var3, var7, var8, var11, var7x, var4, f())),
                                          new gj((boolean)((int)993362702L ^ true)),
                                          fe.real(),
                                          var13,
                                          var11,
                                          eG.a()
                                       );
                                    case 1509266590:
                                    default:
                                       a.warn("ALICE is not running from a JAR; the backend will not accept this loader");
                                       var14 = -527745406;
                                       var14 = dD.n(var14, 2125378091);
                                 }
                              }
                        }
                     }
               }
         }
      }
   }

   private static ScheduledExecutorService f() {
      return Executors.newSingleThreadScheduledExecutor(var0 -> {
         Thread var1 = new Thread(var0, "ALICE-Heartbeat");
         var1.setDaemon((boolean)(1));
         return var1;
      });
   }

   static {
      String[] var10000 = new Strin"4ud74rb4grnph";
      _u("ݺףѮجՋܥغժתݯأյ\u0604г\u0601ֿۖ܉՟ؐԔШӵڜ", var10000, 0, 2, -1358946150);
      _s = var10000;
      b = _s[0];
      c = _s[1];
}

}
