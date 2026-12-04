package com.nnpg.aliceclient.access.b;

import java.util.function.Consumer;

public final class hq implements Runnable {
   private final qO a;
   private final long b;
   private Consumer<Runnable> c;
   private Runnable d;
public hq(qO var1, long var2, Consumer<Runnable> var4, Runnable var5) {
      this.a = var1;
      this.b = var2;
      this.c = var4;
      this.d = var5;
   }

   public void a() {
      this.c = null;
      this.d = null;
   }

   @Override
   public void run() {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:84)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: ldc -749297137
      // 002: i2l
      // 003: ldc 546076475
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: ldc2_w 1753168448
      // 00b: l2i
      // 00c: ldc -847677779
      // 00e: ixor
      // 00f: imul
      // 010: ldc2_w 1287428421
      // 013: l2i
      // 014: ldc 2071650662
      // 016: ixor
      // 017: imul
      // 018: ldc 1695941177
      // 01a: i2l
      // 01b: ldc 1695941175
      // 01d: i2l
      // 01e: lxor
      // 01f: l2i
      // 020: idiv
      // 021: ldc2_w -1456069216
      // 024: l2i
      // 025: ldc -1456069208
      // 027: ixor
      // 028: idiv
      // 029: ldc2_w -959453176
      // 02c: l2i
      // 02d: ldc 701362055
      // 02f: ixor
      // 030: isub
      // 031: istore 8
      // 033: goto 19d
      // 036: aload 0
      // 037: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 03a: dup
      // 03b: astore 2
      // 03c: monitorenter
      // 03d: goto 5d5
      // 040: aload 0
      // 041: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 044: getfield com/nnpg/aliceclient/access/b/qO.a Ljava/util/concurrent/ScheduledExecutorService;
      // 047: ifnull 607
      // 04a: goto 627
      // 04d: aload 0
      // 04e: getfield com/nnpg/aliceclient/access/b/hq.b J
      // 051: aload 0
      // 052: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 055: getfield com/nnpg/aliceclient/access/b/qO.b J
      // 058: lcmp
      // 059: ifne 645
      // 05c: goto 680
      // 05f: aload 0
      // 060: getfield com/nnpg/aliceclient/access/b/hq.d Ljava/lang/Runnable;
      // 063: ifnonnull 6a5
      // 066: goto 6e0
      // 069: aload 0
      // 06a: invokevirtual com/nnpg/aliceclient/access/b/hq.a ()V
      // 06d: aload 0
      // 06e: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 071: getfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 074: aload 0
      // 075: if_acmpne 6fe
      // 078: goto 71a
      // 07b: aload 0
      // 07c: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 07f: aconst_null
      // 080: putfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 083: goto 736
      // 086: aload 2
      // 087: monitorexit
      // 088: goto 759
      // 08b: return
      // 08c: aload 0
      // 08d: getfield com/nnpg/aliceclient/access/b/hq.d Ljava/lang/Runnable;
      // 090: astore 1
      // 091: aload 2
      // 092: monitorexit
      // 093: goto 775
      // 096: goto 7aa
      // 099: astore 3
      // 09a: aload 2
      // 09b: monitorexit
      // 09c: goto 7c6
      // 09f: aload 3
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: invokeinterface java/lang/Runnable.run ()V 1
      // 0a7: goto 7f2
      // 0aa: aload 0
      // 0ab: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 0ae: dup
      // 0af: astore 2
      // 0b0: monitorenter
      // 0b1: goto 820
      // 0b4: aload 0
      // 0b5: getfield com/nnpg/aliceclient/access/b/hq.b J
      // 0b8: aload 0
      // 0b9: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 0bc: getfield com/nnpg/aliceclient/access/b/qO.b J
      // 0bf: lcmp
      // 0c0: ifne 840
      // 0c3: goto 859
      // 0c6: aload 0
      // 0c7: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 0ca: ldc -934705644
      // 0cc: i2l
      // 0cd: ldc -934705644
      // 0cf: i2l
      // 0d0: lxor
      // 0d1: l2i
      // 0d2: putfield com/nnpg/aliceclient/access/b/qO.c Z
      // 0d5: goto 885
      // 0d8: aload 0
      // 0d9: invokevirtual com/nnpg/aliceclient/access/b/hq.a ()V
      // 0dc: aload 0
      // 0dd: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 0e0: getfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 0e3: aload 0
      // 0e4: if_acmpne 8a3
      // 0e7: goto 8bf
      // 0ea: aload 0
      // 0eb: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 0ee: aconst_null
      // 0ef: putfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 0f2: goto 8e9
      // 0f5: aload 2
      // 0f6: monitorexit
      // 0f7: goto 91c
      // 0fa: goto 933
      // 0fd: nop
      // 0fe: ldc2_w 138128591
      // 101: l2i
      // 102: ldc -138128592
      // 104: ixor
      // 105: ldc2_w 1765390459
      // 108: l2i
      // 109: ldc 1765390459
      // 10b: ixor
      // 10c: ldc2_w 1601438185
      // 10f: l2i
      // 110: ldc 1601438187
      // 112: ixor
      // 113: ldc -1077564026
      // 115: i2l
      // 116: ldc -1077564020
      // 118: i2l
      // 119: lxor
      // 11a: l2i
      // 11b: bipush 3
      // 11c: ldc -826237356
      // 11e: i2l
      // 11f: ldc -826237354
      // 121: i2l
      // 122: lxor
      // 123: l2i
      // 124: invokestatic com/nnpg/aliceclient/access/b/nq.e (IIIIII)I
      // 127: pop
      // 128: astore 4
      // 12a: aload 2
      // 12b: monitorexit
      // 12c: goto 951
      // 12f: aload 4
      // 131: athrow
      // 132: goto 96d
      // 135: astore 5
      // 137: goto 9a8
      // 13a: aload 0
      // 13b: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 13e: dup
      // 13f: astore 6
      // 141: monitorenter
      // 142: goto 9c6
      // 145: aload 0
      // 146: getfield com/nnpg/aliceclient/access/b/hq.b J
      // 149: aload 0
      // 14a: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 14d: getfield com/nnpg/aliceclient/access/b/qO.b J
      // 150: lcmp
      // 151: ifne 9fc
      // 154: goto a18
      // 157: aload 0
      // 158: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 15b: ldc2_w 1007073408
      // 15e: l2i
      // 15f: ldc 1007073408
      // 161: ixor
      // 162: putfield com/nnpg/aliceclient/access/b/qO.c Z
      // 165: goto a58
      // 168: aload 0
      // 169: invokevirtual com/nnpg/aliceclient/access/b/hq.a ()V
      // 16c: aload 0
      // 16d: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 170: getfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 173: aload 0
      // 174: if_acmpne a9a
      // 177: goto ab3
      // 17a: aload 0
      // 17b: getfield com/nnpg/aliceclient/access/b/hq.a Lcom/nnpg/aliceclient/access/b/qO;
      // 17e: aconst_null
      // 17f: putfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 182: goto acf
      // 185: aload 6
      // 187: monitorexit
      // 188: goto aeb
      // 18b: goto b07
      // 18e: astore 7
      // 190: aload 6
      // 192: monitorexit
      // 193: goto b25
      // 196: aload 7
      // 198: athrow
      // 199: aload 5
      // 19b: athrow
      // 19c: return
      // 19d: iload 8
      // 19f: tableswitch -361 295796830 295796831 -361 357
      // 1b4: iload 8
      // 1b6: tableswitch -374 2078667856 2078667864 -333 -304 -343 337 -374 -361 -315 -298 -299
      // 1e8: iload 8
      // 1ea: tableswitch -340 -1966322701 -1966322690 -240 -256 -320 -274 -292 -329 -78 -184 -310 -245 -340 345
      // 228: iload 8
      // 22a: tableswitch -401 -1446817549 -1446817548 -401 402
      // 240: iload 8
      // 242: tableswitch -419 695578571 695578572 -419 433
      // 258: iload 8
      // 25a: tableswitch -306 1692147575 1692147577 -349 -293 -306
      // 274: iload 8
      // 276: tableswitch -327 -1474523744 -1474523743 382 -327
      // 28c: iload 8
      // 28e: tableswitch -340 1142597 1142598 506 -340
      // 2a4: iload 8
      // 2a6: tableswitch -353 1370716626 1370716633 -283 -269 -289 -353 575 -335 -300 -318
      // 2d4: iload 8
      // 2d6: tableswitch -328 -1093586452 -1093586451 678 -328
      // 2ec: iload 8
      // 2ee: tableswitch -344 -778984156 -778984155 740 -344
      // 304: nop
      // 305: aconst_null
      // 306: athrow
      // 307: nop
      // 308: invokestatic com/nnpg/aliceclient/bridge/builtin/ZoomBridge.scaling ()D
      // 30b: pop2
      // 30c: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 30f: bipush 6
      // 311: aaload
      // 312: bipush 32
      // 314: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 317: ldc2_w -159575495319258602
      // 31a: lxor
      // 31b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 31e: ldc2_w 468415618
      // 321: l2i
      // 322: ldc 468415618
      // 324: ixor
      // 325: dconst_1
      // 326: invokestatic com/nnpg/aliceclient/access/b/pq.z (DZD)D
      // 329: pop2
      // 32a: ldc 2123341199
      // 32c: i2l
      // 32d: ldc -351617108
      // 32f: i2l
      // 330: lxor
      // 331: l2i
      // 332: ldc 96829758
      // 334: i2l
      // 335: ldc -20844659
      // 337: i2l
      // 338: lxor
      // 339: l2i
      // 33a: iadd
      // 33b: ldc 1637040506
      // 33d: isub
      // 33e: istore 8
      // 340: goto 1b4
      // 343: nop
      // 344: ldc2_w 879672616
      // 347: l2i
      // 348: ldc 879672617
      // 34a: ixor
      // 34b: ldc -1249137443
      // 34d: i2l
      // 34e: ldc 1249137442
      // 350: i2l
      // 351: lxor
      // 352: l2i
      // 353: ldc -1229316752
      // 355: i2l
      // 356: ldc -1229316750
      // 358: i2l
      // 359: lxor
      // 35a: l2i
      // 35b: ldc -1915397392
      // 35d: i2l
      // 35e: ldc -1915397392
      // 360: i2l
      // 361: lxor
      // 362: l2i
      // 363: ldc 844720845
      // 365: i2l
      // 366: ldc -844720842
      // 368: i2l
      // 369: lxor
      // 36a: l2i
      // 36b: ldc2_w -1353632468
      // 36e: l2i
      // 36f: ldc -1353632467
      // 371: ixor
      // 372: ldc 693365854
      // 374: i2l
      // 375: ldc 693365844
      // 377: i2l
      // 378: lxor
      // 379: l2i
      // 37a: ldc 400814045
      // 37c: i2l
      // 37d: ldc 400814047
      // 37f: i2l
      // 380: lxor
      // 381: l2i
      // 382: ldc 1616273370
      // 384: i2l
      // 385: ldc -1616275817
      // 387: i2l
      // 388: lxor
      // 389: l2i
      // 38a: invokestatic com/nnpg/aliceclient/access/b/lZ.l (IIIIIIIII)Z
      // 38d: pop
      // 38e: ldc2_w 882453969
      // 391: l2i
      // 392: ldc 1178524325
      // 394: ixor
      // 395: ldc2_w -1229353555
      // 398: l2i
      // 399: ldc -837049832
      // 39b: ixor
      // 39c: imul
      // 39d: ldc2_w -1218837401
      // 3a0: l2i
      // 3a1: ldc 884770377
      // 3a3: ixor
      // 3a4: ixor
      // 3a5: ldc 706986994
      // 3a7: i2l
      // 3a8: ldc 706986992
      // 3aa: i2l
      // 3ab: lxor
      // 3ac: l2i
      // 3ad: idiv
      // 3ae: ldc 888041490
      // 3b0: i2l
      // 3b1: ldc -1337325051
      // 3b3: i2l
      // 3b4: lxor
      // 3b5: l2i
      // 3b6: isub
      // 3b7: istore 8
      // 3b9: goto 1e8
      // 3bc: pop
      // 3bd: ldc2_w 237891600
      // 3c0: l2i
      // 3c1: ldc 237891601
      // 3c3: ixor
      // 3c4: ldc2_w -827791293
      // 3c7: l2i
      // 3c8: ldc -827791293
      // 3ca: ixor
      // 3cb: ldc2_w 1374608926
      // 3ce: l2i
      // 3cf: ldc 1374608927
      // 3d1: ixor
      // 3d2: ldc2_w 1903833171
      // 3d5: l2i
      // 3d6: ldc 1903833169
      // 3d8: ixor
      // 3d9: ldc2_w -1573512162
      // 3dc: l2i
      // 3dd: ldc 1573512161
      // 3df: ixor
      // 3e0: ldc2_w -454922065
      // 3e3: l2i
      // 3e4: ldc -454922066
      // 3e6: ixor
      // 3e7: ldc2_w -899531575
      // 3ea: l2i
      // 3eb: ldc -899531576
      // 3ed: ixor
      // 3ee: invokestatic com/nnpg/aliceclient/access/b/rp.c (ZZZIIZZ)I
      // 3f1: pop
      // 3f2: return
      // 3f3: return
      // 3f4: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 3f7: bipush 11
      // 3f9: aaload
      // 3fa: bipush 32
      // 3fc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3ff: ldc2_w 8702236712427137593
      // 402: lxor
      // 403: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 406: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 409: bipush 12
      // 40b: aaload
      // 40c: bipush 32
      // 40e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 411: ldc2_w 8853044371840424085
      // 414: lxor
      // 415: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 418: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 41b: bipush 1
      // 41c: aaload
      // 41d: bipush 32
      // 41f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 422: ldc2_w 4464382730153005289
      // 425: lxor
      // 426: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 429: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 42c: bipush 13
      // 42e: aaload
      // 42f: bipush 32
      // 431: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 434: ldc2_w -8295642762511110510
      // 437: lxor
      // 438: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 43b: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 43e: bipush 3
      // 43f: aaload
      // 440: bipush 32
      // 442: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 445: ldc2_w 63120307881725165
      // 448: lxor
      // 449: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 44c: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 44f: bipush 8
      // 451: aaload
      // 452: bipush 32
      // 454: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 457: ldc2_w 7276623531196194920
      // 45a: lxor
      // 45b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 45e: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 461: bipush 4
      // 462: aaload
      // 463: bipush 32
      // 465: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 468: ldc2_w 5934931518496334232
      // 46b: lxor
      // 46c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 46f: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 472: bipush 2
      // 473: aaload
      // 474: bipush 32
      // 476: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 479: ldc2_w -5534146652725636817
      // 47c: lxor
      // 47d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 480: ldc2_w 100.0
      // 483: invokestatic com/nnpg/aliceclient/access/b/ol.q (DDDDDDDDD)I
      // 486: pop
      // 487: return
      // 488: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 48b: bipush 7
      // 48d: aaload
      // 48e: bipush 32
      // 490: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 493: ldc2_w 2946085206114508207
      // 496: lxor
      // 497: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 49a: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 49d: bipush 0
      // 49e: aaload
      // 49f: bipush 32
      // 4a1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4a4: ldc2_w 4532202244695931245
      // 4a7: lxor
      // 4a8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4ab: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 4ae: bipush 10
      // 4b0: aaload
      // 4b1: bipush 32
      // 4b3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4b6: ldc2_w -4159680017870655214
      // 4b9: lxor
      // 4ba: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4bd: ldc -813249239
      // 4bf: i2l
      // 4c0: ldc -813249238
      // 4c2: i2l
      // 4c3: lxor
      // 4c4: l2i
      // 4c5: ldc -844406101
      // 4c7: i2l
      // 4c8: ldc -844406103
      // 4ca: i2l
      // 4cb: lxor
      // 4cc: l2i
      // 4cd: ldc2_w -1085758455
      // 4d0: l2i
      // 4d1: ldc -1085758453
      // 4d3: ixor
      // 4d4: invokestatic com/nnpg/aliceclient/access/b/ol.p (DDDIII)[D
      // 4d7: pop
      // 4d8: ldc -1673735003
      // 4da: i2l
      // 4db: ldc 1673735003
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: invokestatic com/nnpg/aliceclient/access/b/ct.c (I)Z
      // 4e3: pop
      // 4e4: return
      // 4e5: ldc 2021048987
      // 4e7: i2l
      // 4e8: ldc 2021048986
      // 4ea: i2l
      // 4eb: lxor
      // 4ec: l2i
      // 4ed: ldc 1005445376
      // 4ef: i2l
      // 4f0: ldc 1005445378
      // 4f2: i2l
      // 4f3: lxor
      // 4f4: l2i
      // 4f5: ldc2_w 805601559
      // 4f8: l2i
      // 4f9: ldc 805601558
      // 4fb: ixor
      // 4fc: ldc2_w 697131054
      // 4ff: l2i
      // 500: ldc 697131055
      // 502: ixor
      // 503: ldc2_w -1867011551
      // 506: l2i
      // 507: ldc -1867011552
      // 509: ixor
      // 50a: ldc2_w 8149095
      // 50d: l2i
      // 50e: ldc 8149094
      // 510: ixor
      // 511: ldc2_w 1662523180
      // 514: l2i
      // 515: ldc_w 1662523181
      // 518: ixor
      // 519: ldc_w -1855411938
      // 51c: i2l
      // 51d: ldc_w -1855411938
      // 520: i2l
      // 521: lxor
      // 522: l2i
      // 523: ldc2_w -623802274
      // 526: l2i
      // 527: ldc_w -623802274
      // 52a: ixor
      // 52b: ldc_w 2036642758
      // 52e: i2l
      // 52f: ldc_w 2036642759
      // 532: i2l
      // 533: lxor
      // 534: l2i
      // 535: ldc2_w 1410441325
      // 538: l2i
      // 539: ldc_w 1410441325
      // 53c: ixor
      // 53d: ldc_w 6957164
      // 540: i2l
      // 541: ldc_w 6957165
      // 544: i2l
      // 545: lxor
      // 546: l2i
      // 547: ldc2_w -906530483
      // 54a: l2i
      // 54b: ldc_w -906530484
      // 54e: ixor
      // 54f: invokestatic com/nnpg/aliceclient/access/b/gn.x (IIZZZZZZZZZZZ)I
      // 552: pop
      // 553: bipush 1
      // 554: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 557: bipush 9
      // 559: aaload
      // 55a: bipush 32
      // 55c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 55f: ldc2_w 8222747266714232023
      // 562: lxor
      // 563: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 566: getstatic com/nnpg/aliceclient/access/b/hq.e [Ljava/lang/String;
      // 569: bipush 5
      // 56a: aaload
      // 56b: bipush 32
      // 56d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 570: ldc2_w -1782932472261830255
      // 573: lxor
      // 574: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 577: invokestatic com/nnpg/aliceclient/access/b/vK.i (IDD)I
      // 57a: pop
      // 57b: return
      // 57c: nop
      // 57d: ldc2_w 1178795034
      // 580: l2i
      // 581: ldc_w -1178795035
      // 584: ixor
      // 585: invokestatic com/nnpg/aliceclient/bridge/builtin/SkyBridge.fog (I)I
      // 588: pop
      // 589: ldc_w 1922743357
      // 58c: i2l
      // 58d: ldc_w 1922743357
      // 590: i2l
      // 591: lxor
      // 592: l2i
      // 593: invokestatic com/nnpg/aliceclient/bridge/NoSlowBridge.forceInteractSneak (Z)Z
      // 596: pop
      // 597: ldc2_w 1065069914
      // 59a: l2i
      // 59b: ldc_w 236100804
      // 59e: ixor
      // 59f: ldc_w -673575832
      // 5a2: i2l
      // 5a3: ldc_w 2131731076
      // 5a6: i2l
      // 5a7: lxor
      // 5a8: l2i
      // 5a9: invokestatic java/lang/Math.max (II)I
      // 5ac: ldc_w -840976439
      // 5af: i2l
      // 5b0: ldc_w -132406237
      // 5b3: i2l
      // 5b4: lxor
      // 5b5: l2i
      // 5b6: isub
      // 5b7: ldc_w 673731505
      // 5ba: i2l
      // 5bb: ldc_w -871174694
      // 5be: i2l
      // 5bf: lxor
      // 5c0: l2i
      // 5c1: invokestatic java/lang/Math.max (II)I
      // 5c4: ldc2_w 386880327
      // 5c7: l2i
      // 5c8: ldc_w 1238927392
      // 5cb: ixor
      // 5cc: iadd
      // 5cd: istore 8
      // 5cf: goto 2d4
      // 5d2: nop
      // 5d3: aconst_null
      // 5d4: athrow
      // 5d5: ldc_w 2127176872
      // 5d8: ldc2_w 1411387861
      // 5db: l2i
      // 5dc: ldc_w 697302726
      // 5df: ixor
      // 5e0: invokestatic java/lang/Math.max (II)I
      // 5e3: ldc_w 1209266188
      // 5e6: i2l
      // 5e7: ldc_w 1173068274
      // 5ea: i2l
      // 5eb: lxor
      // 5ec: l2i
      // 5ed: isub
      // 5ee: ldc2_w 1499956546
      // 5f1: l2i
      // 5f2: ldc_w 899418341
      // 5f5: ixor
      // 5f6: imul
      // 5f7: ldc_w 1706641208
      // 5fa: i2l
      // 5fb: ldc_w -955066998
      // 5fe: i2l
      // 5ff: lxor
      // 600: l2i
      // 601: ixor
      // 602: istore 8
      // 604: goto 1b4
      // 607: ldc_w 1601220757
      // 60a: i2l
      // 60b: ldc_w 2061829195
      // 60e: i2l
      // 60f: lxor
      // 610: l2i
      // 611: istore 8
      // 613: iload 8
      // 615: ldc_w -398965129
      // 618: i2l
      // 619: ldc_w 1354542735
      // 61c: i2l
      // 61d: lxor
      // 61e: l2i
      // 61f: invokestatic com/nnpg/aliceclient/access/b/pi.a (II)I
      // 622: istore 8
      // 624: goto 1b4
      // 627: ldc2_w 1685174964
      // 62a: l2i
      // 62b: ldc_w -1451951306
      // 62e: ixor
      // 62f: istore 8
      // 631: iload 8
      // 633: ldc_w -62137518
      // 636: i2l
      // 637: ldc_w -305094461
      // 63a: i2l
      // 63b: lxor
      // 63c: l2i
      // 63d: invokestatic com/nnpg/aliceclient/access/b/pi.b (II)I
      // 640: istore 8
      // 642: goto 1b4
      // 645: ldc_w -784372523
      // 648: i2l
      // 649: ldc_w -190130165
      // 64c: i2l
      // 64d: lxor
      // 64e: l2i
      // 64f: ldc_w 1295884659
      // 652: i2l
      // 653: ldc_w 1498832538
      // 656: i2l
      // 657: lxor
      // 658: l2i
      // 659: invokestatic java/lang/Math.max (II)I
      // 65c: ldc_w 777858465
      // 65f: i2l
      // 660: ldc_w 1939089160
      // 663: i2l
      // 664: lxor
      // 665: l2i
      // 666: ixor
      // 667: ldc2_w -315109884
      // 66a: l2i
      // 66b: ldc_w -1213519026
      // 66e: ixor
      // 66f: isub
      // 670: ldc_w -1688303023
      // 673: i2l
      // 674: ldc_w -981954190
      // 677: i2l
      // 678: lxor
      // 679: l2i
      // 67a: iadd
      // 67b: istore 8
      // 67d: goto 1b4
      // 680: ldc_w 1203635366
      // 683: i2l
      // 684: ldc_w 123052195
      // 687: i2l
      // 688: lxor
      // 689: l2i
      // 68a: ldc_w 319476193
      // 68d: i2l
      // 68e: ldc_w -2060267094
      // 691: i2l
      // 692: lxor
      // 693: l2i
      // 694: isub
      // 695: ldc_w 1432013762
      // 698: i2l
      // 699: ldc_w 2073519274
      // 69c: i2l
      // 69d: lxor
      // 69e: l2i
      // 69f: isub
      // 6a0: istore 8
      // 6a2: goto 1b4
      // 6a5: ldc_w 2116512489
      // 6a8: i2l
      // 6a9: ldc_w 826788451
      // 6ac: i2l
      // 6ad: lxor
      // 6ae: l2i
      // 6af: bipush 5
      // 6b0: idiv
      // 6b1: ldc_w -960853076
      // 6b4: i2l
      // 6b5: ldc_w -973611568
      // 6b8: i2l
      // 6b9: lxor
      // 6ba: l2i
      // 6bb: iadd
      // 6bc: ldc_w 784923487
      // 6bf: i2l
      // 6c0: ldc_w -1559560008
      // 6c3: i2l
      // 6c4: lxor
      // 6c5: l2i
      // 6c6: ixor
      // 6c7: ldc2_w -307910233
      // 6ca: l2i
      // 6cb: ldc_w -1109721
      // 6ce: ixor
      // 6cf: iadd
      // 6d0: ldc_w 453090523
      // 6d3: i2l
      // 6d4: ldc_w -774034052
      // 6d7: i2l
      // 6d8: lxor
      // 6d9: l2i
      // 6da: ixor
      // 6db: istore 8
      // 6dd: goto 1b4
      // 6e0: ldc2_w -894115627
      // 6e3: l2i
      // 6e4: ldc_w -283028469
      // 6e7: ixor
      // 6e8: istore 8
      // 6ea: iload 8
      // 6ec: ldc_w -385083571
      // 6ef: i2l
      // 6f0: ldc_w 1927023212
      // 6f3: i2l
      // 6f4: lxor
      // 6f5: l2i
      // 6f6: invokestatic com/nnpg/aliceclient/access/b/pi.c (II)I
      // 6f9: istore 8
      // 6fb: goto 1b4
      // 6fe: ldc2_w 828507709
      // 701: l2i
      // 702: ldc_w 515946814
      // 705: ixor
      // 706: istore 8
      // 708: iload 8
      // 70a: ldc2_w -643202321
      // 70d: l2i
      // 70e: ldc_w -1703903069
      // 711: ixor
      // 712: invokestatic com/nnpg/aliceclient/access/b/pi.d (II)I
      // 715: istore 8
      // 717: goto 1b4
      // 71a: ldc_w -1568381411
      // 71d: ldc_w 27839947
      // 720: i2l
      // 721: ldc_w -1637217245
      // 724: i2l
      // 725: lxor
      // 726: l2i
      // 727: ixor
      // 728: ldc2_w -1897982301
      // 72b: l2i
      // 72c: ldc_w -931379968
      // 72f: ixor
      // 730: ixor
      // 731: istore 8
      // 733: goto 1b4
      // 736: ldc2_w 1959148159
      // 739: l2i
      // 73a: ldc_w 1533314428
      // 73d: ixor
      // 73e: ldc_w -374086117
      // 741: i2l
      // 742: ldc_w -965575642
      // 745: i2l
      // 746: lxor
      // 747: l2i
      // 748: imul
      // 749: ldc_w 673490088
      // 74c: i2l
      // 74d: ldc_w 2066282958
      // 750: i2l
      // 751: lxor
      // 752: l2i
      // 753: isub
      // 754: istore 8
      // 756: goto 1b4
      // 759: ldc2_w -1779820252
      // 75c: l2i
      // 75d: ldc_w -1264351221
      // 760: ixor
      // 761: istore 8
      // 763: iload 8
      // 765: ldc2_w 2048182483
      // 768: l2i
      // 769: ldc_w -1310108395
      // 76c: ixor
      // 76d: invokestatic com/nnpg/aliceclient/access/b/pi.e (II)I
      // 770: istore 8
      // 772: goto 1b4
      // 775: ldc_w 947037165
      // 778: i2l
      // 779: ldc_w -1705365868
      // 77c: i2l
      // 77d: lxor
      // 77e: l2i
      // 77f: ldc_w 1399799640
      // 782: i2l
      // 783: ldc_w -520556699
      // 786: i2l
      // 787: lxor
      // 788: l2i
      // 789: imul
      // 78a: ldc2_w 1943533259
      // 78d: l2i
      // 78e: ldc_w 1913439240
      // 791: ixor
      // 792: isub
      // 793: ldc2_w 1991146246
      // 796: l2i
      // 797: ldc_w -1571995193
      // 79a: ixor
      // 79b: isub
      // 79c: ldc2_w 954859163
      // 79f: l2i
      // 7a0: ldc_w 2056893135
      // 7a3: ixor
      // 7a4: isub
      // 7a5: istore 8
      // 7a7: goto 1e8
      // 7aa: ldc2_w -1212465386
      // 7ad: l2i
      // 7ae: ldc_w 1233136976
      // 7b1: ixor
      // 7b2: istore 8
      // 7b4: iload 8
      // 7b6: ldc2_w -413039532
      // 7b9: l2i
      // 7ba: ldc_w -709325514
      // 7bd: ixor
      // 7be: invokestatic com/nnpg/aliceclient/access/b/pi.f (II)I
      // 7c1: istore 8
      // 7c3: goto 1e8
      // 7c6: ldc2_w -841443684
      // 7c9: l2i
      // 7ca: ldc_w 1876122013
      // 7cd: ixor
      // 7ce: ldc2_w 728388428
      // 7d1: l2i
      // 7d2: ldc_w 376186433
      // 7d5: ixor
      // 7d6: ixor
      // 7d7: ldc_w 829851465
      // 7da: i2l
      // 7db: ldc_w 829851467
      // 7de: i2l
      // 7df: lxor
      // 7e0: l2i
      // 7e1: idiv
      // 7e2: ldc_w -1324751685
      // 7e5: i2l
      // 7e6: ldc_w 387500416
      // 7e9: i2l
      // 7ea: lxor
      // 7eb: l2i
      // 7ec: isub
      // 7ed: istore 8
      // 7ef: goto 240
      // 7f2: ldc_w 934562631
      // 7f5: i2l
      // 7f6: ldc_w -1572315790
      // 7f9: i2l
      // 7fa: lxor
      // 7fb: l2i
      // 7fc: ldc2_w 572841987
      // 7ff: l2i
      // 800: ldc_w 1082561396
      // 803: ixor
      // 804: ixor
      // 805: ldc2_w -1675059867
      // 808: l2i
      // 809: ldc_w -672112313
      // 80c: ixor
      // 80d: invokestatic java/lang/Math.max (II)I
      // 810: ldc_w 469293459
      // 813: i2l
      // 814: ldc_w -622039484
      // 817: i2l
      // 818: lxor
      // 819: l2i
      // 81a: ixor
      // 81b: istore 8
      // 81d: goto 1e8
      // 820: ldc_w 1010165
      // 823: i2l
      // 824: ldc_w -1730954662
      // 827: i2l
      // 828: lxor
      // 829: l2i
      // 82a: istore 8
      // 82c: iload 8
      // 82e: ldc_w 2005717773
      // 831: i2l
      // 832: ldc_w 244304100
      // 835: i2l
      // 836: lxor
      // 837: l2i
      // 838: invokestatic com/nnpg/aliceclient/access/b/pi.g (II)I
      // 83b: istore 8
      // 83d: goto 1e8
      // 840: ldc_w 1946575318
      // 843: istore 8
      // 845: iload 8
      // 847: ldc_w 2147130714
      // 84a: i2l
      // 84b: ldc_w -2118491275
      // 84e: i2l
      // 84f: lxor
      // 850: l2i
      // 851: invokestatic com/nnpg/aliceclient/access/b/pi.h (II)I
      // 854: istore 8
      // 856: goto 1e8
      // 859: ldc_w 2130976092
      // 85c: i2l
      // 85d: ldc_w 1074552801
      // 860: i2l
      // 861: lxor
      // 862: l2i
      // 863: ldc2_w 601548909
      // 866: l2i
      // 867: ldc_w -1238041136
      // 86a: ixor
      // 86b: invokestatic java/lang/Math.max (II)I
      // 86e: ldc2_w 476008871
      // 871: l2i
      // 872: ldc_w -256976444
      // 875: ixor
      // 876: ixor
      // 877: ldc2_w -827908723
      // 87a: l2i
      // 87b: ldc_w 2020973716
      // 87e: ixor
      // 87f: iadd
      // 880: istore 8
      // 882: goto 1e8
      // 885: ldc2_w -139564416
      // 888: l2i
      // 889: ldc_w -2086139050
      // 88c: ixor
      // 88d: istore 8
      // 88f: iload 8
      // 891: ldc_w -1022394772
      // 894: i2l
      // 895: ldc_w -2022325765
      // 898: i2l
      // 899: lxor
      // 89a: l2i
      // 89b: invokestatic com/nnpg/aliceclient/access/b/pi.i (II)I
      // 89e: istore 8
      // 8a0: goto 1e8
      // 8a3: ldc2_w -658199557
      // 8a6: l2i
      // 8a7: ldc_w -1905521195
      // 8aa: ixor
      // 8ab: istore 8
      // 8ad: iload 8
      // 8af: ldc2_w -1822645571
      // 8b2: l2i
      // 8b3: ldc_w -1386095413
      // 8b6: ixor
      // 8b7: invokestatic com/nnpg/aliceclient/access/b/pi.j (II)I
      // 8ba: istore 8
      // 8bc: goto 1e8
      // 8bf: ldc2_w 620895597
      // 8c2: l2i
      // 8c3: ldc_w 1519044598
      // 8c6: ixor
      // 8c7: ldc_w -335899618
      // 8ca: i2l
      // 8cb: ldc_w -1355106541
      // 8ce: i2l
      // 8cf: lxor
      // 8d0: l2i
      // 8d1: isub
      // 8d2: ldc2_w 2062626258
      // 8d5: l2i
      // 8d6: ldc_w 5010535
      // 8d9: ixor
      // 8da: iadd
      // 8db: ldc2_w -1361860417
      // 8de: l2i
      // 8df: ldc_w 2073399822
      // 8e2: ixor
      // 8e3: iadd
      // 8e4: istore 8
      // 8e6: goto 1e8
      // 8e9: ldc_w -135520412
      // 8ec: i2l
      // 8ed: ldc_w -1589331638
      // 8f0: i2l
      // 8f1: lxor
      // 8f2: l2i
      // 8f3: ldc2_w -1147843213
      // 8f6: l2i
      // 8f7: ldc_w -574623093
      // 8fa: ixor
      // 8fb: iadd
      // 8fc: ldc2_w 1837993591
      // 8ff: l2i
      // 900: ldc_w 1076637916
      // 903: ixor
      // 904: iadd
      // 905: ldc2_w 993779004
      // 908: l2i
      // 909: ldc_w -1858198946
      // 90c: ixor
      // 90d: iadd
      // 90e: ldc2_w 272444257
      // 911: l2i
      // 912: ldc_w 243942574
      // 915: ixor
      // 916: ixor
      // 917: istore 8
      // 919: goto 1e8
      // 91c: ldc2_w 1715709568
      // 91f: l2i
      // 920: ldc_w 61147103
      // 923: ixor
      // 924: istore 8
      // 926: iload 8
      // 928: ldc_w 985950217
      // 92b: invokestatic com/nnpg/aliceclient/access/b/pi.k (II)I
      // 92e: istore 8
      // 930: goto 1e8
      // 933: ldc_w -1155562774
      // 936: i2l
      // 937: ldc_w -1142251677
      // 93a: i2l
      // 93b: lxor
      // 93c: l2i
      // 93d: istore 8
      // 93f: iload 8
      // 941: ldc2_w -843246937
      // 944: l2i
      // 945: ldc_w -312214337
      // 948: ixor
      // 949: invokestatic com/nnpg/aliceclient/access/b/pi.l (II)I
      // 94c: istore 8
      // 94e: goto 1e8
      // 951: ldc2_w 549559324
      // 954: l2i
      // 955: ldc_w -970202467
      // 958: ixor
      // 959: istore 8
      // 95b: iload 8
      // 95d: ldc2_w 2137377608
      // 960: l2i
      // 961: ldc_w -709232568
      // 964: ixor
      // 965: invokestatic com/nnpg/aliceclient/access/b/pi.m (II)I
      // 968: istore 8
      // 96a: goto 274
      // 96d: ldc2_w -1471777130
      // 970: l2i
      // 971: ldc_w 641687730
      // 974: ixor
      // 975: ldc2_w 1112401264
      // 978: l2i
      // 979: ldc_w 1995575643
      // 97c: ixor
      // 97d: iadd
      // 97e: ldc_w -657854213
      // 981: i2l
      // 982: ldc_w 1570467506
      // 985: i2l
      // 986: lxor
      // 987: l2i
      // 988: invokestatic java/lang/Math.max (II)I
      // 98b: ldc_w 1487175186
      // 98e: iadd
      // 98f: ldc2_w -2078194954
      // 992: l2i
      // 993: ldc_w -1183994460
      // 996: ixor
      // 997: isub
      // 998: ldc_w -1410697151
      // 99b: i2l
      // 99c: ldc_w 131189419
      // 99f: i2l
      // 9a0: lxor
      // 9a1: l2i
      // 9a2: iadd
      // 9a3: istore 8
      // 9a5: goto 1e8
      // 9a8: ldc_w 1771708651
      // 9ab: i2l
      // 9ac: ldc_w -2012217725
      // 9af: i2l
      // 9b0: lxor
      // 9b1: l2i
      // 9b2: istore 8
      // 9b4: iload 8
      // 9b6: ldc2_w -1715064749
      // 9b9: l2i
      // 9ba: ldc_w 28611278
      // 9bd: ixor
      // 9be: invokestatic com/nnpg/aliceclient/access/b/pi.n (II)I
      // 9c1: istore 8
      // 9c3: goto 28c
      // 9c6: ldc_w 1981810722
      // 9c9: i2l
      // 9ca: ldc_w 620671162
      // 9cd: i2l
      // 9ce: lxor
      // 9cf: l2i
      // 9d0: ldc_w 1705494454
      // 9d3: i2l
      // 9d4: ldc_w -2078270583
      // 9d7: i2l
      // 9d8: lxor
      // 9d9: l2i
      // 9da: imul
      // 9db: ldc_w -470291889
      // 9de: i2l
      // 9df: ldc_w -470291893
      // 9e2: i2l
      // 9e3: lxor
      // 9e4: l2i
      // 9e5: idiv
      // 9e6: ldc_w -1164033810
      // 9e9: i2l
      // 9ea: ldc_w -1065912373
      // 9ed: i2l
      // 9ee: lxor
      // 9ef: l2i
      // 9f0: invokestatic java/lang/Math.max (II)I
      // 9f3: ldc_w 727338736
      // 9f6: ixor
      // 9f7: istore 8
      // 9f9: goto 2a4
      // 9fc: ldc2_w -1182287688
      // 9ff: l2i
      // a00: ldc_w 1753217469
      // a03: ixor
      // a04: istore 8
      // a06: iload 8
      // a08: ldc2_w 153940767
      // a0b: l2i
      // a0c: ldc_w -52832976
      // a0f: ixor
      // a10: invokestatic com/nnpg/aliceclient/access/b/pi.o (II)I
      // a13: istore 8
      // a15: goto 2a4
      // a18: ldc2_w 542359296
      // a1b: l2i
      // a1c: ldc_w -1468842862
      // a1f: ixor
      // a20: ldc2_w -1570984194
      // a23: l2i
      // a24: ldc_w -669865703
      // a27: ixor
      // a28: invokestatic java/lang/Math.max (II)I
      // a2b: ldc_w 1015296179
      // a2e: i2l
      // a2f: ldc_w -118217575
      // a32: i2l
      // a33: lxor
      // a34: l2i
      // a35: isub
      // a36: ldc2_w 84308122
      // a39: l2i
      // a3a: ldc_w 80035785
      // a3d: ixor
      // a3e: invokestatic java/lang/Math.max (II)I
      // a41: ldc2_w 836258872
      // a44: l2i
      // a45: ldc_w 467674845
      // a48: ixor
      // a49: isub
      // a4a: ldc2_w 1271400016
      // a4d: l2i
      // a4e: ldc_w -839803927
      // a51: ixor
      // a52: ixor
      // a53: istore 8
      // a55: goto 2a4
      // a58: ldc2_w 966205513
      // a5b: l2i
      // a5c: ldc_w -395353780
      // a5f: ixor
      // a60: ldc2_w -142227310
      // a63: l2i
      // a64: ldc_w 910456888
      // a67: ixor
      // a68: invokestatic java/lang/Math.max (II)I
      // a6b: ldc_w 1350665226
      // a6e: i2l
      // a6f: ldc_w -1514960375
      // a72: i2l
      // a73: lxor
      // a74: l2i
      // a75: ixor
      // a76: ldc2_w 1735888108
      // a79: l2i
      // a7a: ldc_w 443719822
      // a7d: ixor
      // a7e: invokestatic java/lang/Math.max (II)I
      // a81: ldc2_w -453998302
      // a84: l2i
      // a85: ldc_w 1441487595
      // a88: ixor
      // a89: ixor
      // a8a: ldc_w 1882636229
      // a8d: i2l
      // a8e: ldc_w -308594249
      // a91: i2l
      // a92: lxor
      // a93: l2i
      // a94: ixor
      // a95: istore 8
      // a97: goto 2a4
      // a9a: ldc_w 1114824130
      // a9d: istore 8
      // a9f: iload 8
      // aa1: ldc_w 1614589578
      // aa4: i2l
      // aa5: ldc_w 2078329593
      // aa8: i2l
      // aa9: lxor
      // aaa: l2i
      // aab: invokestatic com/nnpg/aliceclient/access/b/pi.p (II)I
      // aae: istore 8
      // ab0: goto 2a4
      // ab3: ldc2_w 19641371
      // ab6: l2i
      // ab7: ldc_w 1239609843
      // aba: ixor
      // abb: istore 8
      // abd: iload 8
      // abf: ldc2_w -1818269124
      // ac2: l2i
      // ac3: ldc_w -1263591125
      // ac6: ixor
      // ac7: invokestatic com/nnpg/aliceclient/access/b/pi.q (II)I
      // aca: istore 8
      // acc: goto 2a4
      // acf: ldc2_w 1698219677
      // ad2: l2i
      // ad3: ldc_w 659168095
      // ad6: ixor
      // ad7: istore 8
      // ad9: iload 8
      // adb: ldc2_w 21576470
      // ade: l2i
      // adf: ldc_w -349203114
      // ae2: ixor
      // ae3: invokestatic com/nnpg/aliceclient/access/b/pi.r (II)I
      // ae6: istore 8
      // ae8: goto 2a4
      // aeb: ldc2_w -1763053618
      // aee: l2i
      // aef: ldc_w -323473399
      // af2: ixor
      // af3: istore 8
      // af5: iload 8
      // af7: ldc2_w -1765155557
      // afa: l2i
      // afb: ldc_w 518181037
      // afe: ixor
      // aff: invokestatic com/nnpg/aliceclient/access/b/pi.s (II)I
      // b02: istore 8
      // b04: goto 2a4
      // b07: ldc_w -645327405
      // b0a: i2l
      // b0b: ldc_w 626250025
      // b0e: i2l
      // b0f: lxor
      // b10: l2i
      // b11: istore 8
      // b13: iload 8
      // b15: ldc2_w 636395489
      // b18: l2i
      // b19: ldc_w 2128236761
      // b1c: ixor
      // b1d: invokestatic com/nnpg/aliceclient/access/b/pi.t (II)I
      // b20: istore 8
      // b22: goto 2a4
      // b25: ldc2_w -1022139142
      // b28: l2i
      // b29: ldc_w 379422042
      // b2c: ixor
      // b2d: ldc_w -1407173148
      // b30: i2l
      // b31: ldc_w -1407173142
      // b34: i2l
      // b35: lxor
      // b36: l2i
      // b37: idiv
      // b38: ldc2_w 1877748367
      // b3b: l2i
      // b3c: ldc_w -1176012646
      // b3f: ixor
      // b40: imul
      // b41: ldc_w -252098679
      // b44: i2l
      // b45: ldc_w -252098684
      // b48: i2l
      // b49: lxor
      // b4a: l2i
      // b4b: idiv
      // b4c: ldc_w -1551237945
      // b4f: i2l
      // b50: ldc_w 1619298702
      // b53: i2l
      // b54: lxor
      // b55: l2i
      // b56: imul
      // b57: ldc2_w -175102538
      // b5a: l2i
      // b5b: ldc_w -2142434000
      // b5e: ixor
      // b5f: iadd
      // b60: istore 8
      // b62: goto 2ec
      // b65: ldc2_w 756872851
      // b68: l2i
      // b69: ldc_w -1963569524
      // b6c: ixor
      // b6d: istore 8
      // b6f: iload 8
      // b71: ldc2_w 1251821932
      // b74: l2i
      // b75: ldc_w 519892002
      // b78: ixor
      // b79: invokestatic com/nnpg/aliceclient/access/b/pi.u (II)I
      // b7c: istore 8
      // b7e: goto 228
      // b81: ldc2_w -2126374926
      // b84: l2i
      // b85: ldc_w 1184654389
      // b88: ixor
      // b89: ldc2_w 819199723
      // b8c: l2i
      // b8d: ldc_w -1952632081
      // b90: ixor
      // b91: invokestatic java/lang/Math.max (II)I
      // b94: ldc2_w 1419139656
      // b97: l2i
      // b98: ldc_w 177652181
      // b9b: ixor
      // b9c: imul
      // b9d: ldc2_w 639245728
      // ba0: l2i
      // ba1: ldc_w 1325894861
      // ba4: ixor
      // ba5: isub
      // ba6: ldc_w -550112517
      // ba9: i2l
      // baa: ldc_w 1488535518
      // bad: i2l
      // bae: lxor
      // baf: l2i
      // bb0: isub
      // bb1: istore 8
      // bb3: goto 258
      // bb6: ldc2_w -483150445
      // bb9: l2i
      // bba: ldc_w -2050163736
      // bbd: ixor
      // bbe: ldc2_w -1038918914
      // bc1: l2i
      // bc2: ldc_w -1643063347
      // bc5: ixor
      // bc6: iadd
      // bc7: ldc2_w 2137277602
      // bca: l2i
      // bcb: ldc_w -658866060
      // bce: ixor
      // bcf: ixor
      // bd0: istore 8
      // bd2: goto 258
      // bd5: ldc2_w 1147309073
      // bd8: l2i
      // bd9: ldc_w -764136659
      // bdc: ixor
      // bdd: ldc_w 487718548
      // be0: i2l
      // be1: ldc_w -691676486
      // be4: i2l
      // be5: lxor
      // be6: l2i
      // be7: iadd
      // be8: ldc_w -214192931
      // beb: i2l
      // bec: ldc_w 1940304994
      // bef: i2l
      // bf0: lxor
      // bf1: l2i
      // bf2: iadd
      // bf3: ldc_w 437809355
      // bf6: i2l
      // bf7: ldc_w 437809344
      // bfa: i2l
      // bfb: lxor
      // bfc: l2i
      // bfd: idiv
      // bfe: ldc_w -649326868
      // c01: i2l
      // c02: ldc_w -590636196
      // c05: i2l
      // c06: lxor
      // c07: l2i
      // c08: ixor
      // c09: ldc_w -1048628141
      // c0c: i2l
      // c0d: ldc_w 75776569
      // c10: i2l
      // c11: lxor
      // c12: l2i
      // c13: iadd
      // c14: istore 8
      // c16: goto 2d4
      // try (41 -> 74): 1397 null
      // try (75 -> 81): 1397 null
      // try (82 -> 86): 1397 null
      // try (97 -> 131): 1410 null
      // try (160 -> 164): 1410 null
      // try (88 -> 91): 1438 null
      // try (175 -> 207): 1454 null
      // try (208 -> 212): 1454 null
      // try (167 -> 169): 1438 null
   }

}
