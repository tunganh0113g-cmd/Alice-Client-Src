package com.nnpg.aliceclient.access.b;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public final class qO {
   private ScheduledExecutorService a;
   private long b;
   private boolean c;
   private Consumer<Runnable> d;
   private Runnable e;
   private long f;
   private hq g;
public synchronized void a(Consumer<Runnable> var1, Runnable var2) {
      this.d();
      long var3 = this.b;
      this.d = var1;
      this.e = var2;
      this.f = var3;
      this.a = Executors.newSingleThreadScheduledExecutor(var0 -> {
         Thread var1x = new Thread(var0, "ALICE-SpawnerOrder");
         var1x.setDaemon((boolean)((int)595862938L ^ true));
         var1x.setContextClassLoader(qO.class.getClassLoader());
         return var1x;
      });
      this.a
         .scheduleWithFixedDelay(
            this::b, Long.parseUnsignedLong("70v8vtd8qfpvq", 32) ^ 8105669999884494842L, Long.parseUnsignedLong("8ujhm8dovmgtn", 32) ^ -8120493414799424587L, TimeUnit.MILLISECONDS
         );
   }

   private void b() {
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
      // 000: ldc2_w 1909283396
      // 003: l2i
      // 004: ldc 1446752107
      // 006: ixor
      // 007: ldc 1979106331
      // 009: i2l
      // 00a: ldc 1979106326
      // 00c: i2l
      // 00d: lxor
      // 00e: l2i
      // 00f: idiv
      // 010: ldc -554311928
      // 012: i2l
      // 013: ldc 862014898
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: iadd
      // 019: ldc2_w 1717488534
      // 01c: l2i
      // 01d: ldc -1648188142
      // 01f: ixor
      // 020: invokestatic java/lang/Math.max (II)I
      // 023: ldc2_w -1118006005
      // 026: l2i
      // 027: ldc 1911560708
      // 029: ixor
      // 02a: ixor
      // 02b: istore 7
      // 02d: goto 083
      // 030: aload 0
      // 031: dup
      // 032: astore 5
      // 034: monitorenter
      // 035: goto 1ca
      // 038: aload 0
      // 039: getfield com/nnpg/aliceclient/access/b/qO.a Ljava/util/concurrent/ScheduledExecutorService;
      // 03c: ifnonnull 205
      // 03f: goto 220
      // 042: aload 5
      // 044: monitorexit
      // 045: goto 23b
      // 048: return
      // 049: aload 0
      // 04a: getfield com/nnpg/aliceclient/access/b/qO.d Ljava/util/function/Consumer;
      // 04d: astore 1
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/qO.e Ljava/lang/Runnable;
      // 052: astore 2
      // 053: aload 0
      // 054: getfield com/nnpg/aliceclient/access/b/qO.f J
      // 057: lstore 3
      // 058: aload 5
      // 05a: monitorexit
      // 05b: goto 257
      // 05e: goto 271
      // 061: astore 6
      // 063: aload 5
      // 065: monitorexit
      // 066: goto 2a1
      // 069: aload 6
      // 06b: athrow
      // 06c: aload 1
      // 06d: ifnull 2bd
      // 070: goto 2fb
      // 073: aload 2
      // 074: ifnonnull 31b
      // 077: goto 339
      // 07a: return
      // 07b: aload 0
      // 07c: aload 1
      // 07d: aload 2
      // 07e: lload 3
      // 07f: invokevirtual com/nnpg/aliceclient/access/b/qO.c (Ljava/util/function/Consumer;Ljava/lang/Runnable;J)V
      // 082: return
      // 083: iload 7
      // 085: tableswitch -85 925950347 925950348 -85 147
      // 09c: iload 7
      // 09e: tableswitch -102 -1642249609 -1642249605 125 -92 -85 -102 -86
      // 0c0: iload 7
      // 0c2: tableswitch -100 1025070835 1025070840 -100 -71 -79 -72 -86 150
      // 0e8: iload 7
      // 0ea: tableswitch -137 -1068133939 -1068133938 131 -137
      // 100: iload 7
      // 102: tableswitch -153 378843872 378843873 -153 192
      // 118: nop
      // 119: aconst_null
      // 11a: athrow
      // 11b: nop
      // 11c: ldc2_w -781064022
      // 11f: l2i
      // 120: ldc -781064021
      // 122: ixor
      // 123: invokestatic com/nnpg/aliceclient/access/b/dP.d (I)Z
      // 126: pop
      // 127: ldc2_w -1910308721
      // 12a: l2i
      // 12b: ldc -99690670
      // 12d: ixor
      // 12e: ldc2_w -977651945
      // 131: l2i
      // 132: ldc -977651952
      // 134: ixor
      // 135: idiv
      // 136: ldc -1955581630
      // 138: i2l
      // 139: ldc 619984960
      // 13b: i2l
      // 13c: lxor
      // 13d: l2i
      // 13e: isub
      // 13f: ldc -126909385
      // 141: i2l
      // 142: ldc -1400623333
      // 144: i2l
      // 145: lxor
      // 146: l2i
      // 147: invokestatic java/lang/Math.max (II)I
      // 14a: ldc 1548010357
      // 14c: i2l
      // 14d: ldc -685554127
      // 14f: i2l
      // 150: lxor
      // 151: l2i
      // 152: ixor
      // 153: istore 7
      // 155: goto 09c
      // 158: ldc 1352227766
      // 15a: i2l
      // 15b: ldc -1352227766
      // 15d: i2l
      // 15e: lxor
      // 15f: l2i
      // 160: ldc -886475005
      // 162: i2l
      // 163: ldc -886474884
      // 165: i2l
      // 166: lxor
      // 167: l2i
      // 168: invokestatic com/nnpg/aliceclient/access/b/br.n (II)I
      // 16b: pop
      // 16c: return
      // 16d: nop
      // 16e: ldc2_w -2112427663
      // 171: l2i
      // 172: ldc -2112427653
      // 174: ixor
      // 175: ldc 35334034
      // 177: i2l
      // 178: ldc 35334032
      // 17a: i2l
      // 17b: lxor
      // 17c: l2i
      // 17d: ldc -1972901872
      // 17f: i2l
      // 180: ldc 1972901871
      // 182: i2l
      // 183: lxor
      // 184: l2i
      // 185: ldc2_w 809247
      // 188: l2i
      // 189: ldc -809248
      // 18b: ixor
      // 18c: invokestatic com/nnpg/aliceclient/access/b/dz.y (IIII)[I
      // 18f: pop
      // 190: ldc -683283271
      // 192: i2l
      // 193: ldc -683283271
      // 195: i2l
      // 196: lxor
      // 197: l2i
      // 198: invokestatic com/nnpg/aliceclient/access/b/t.c (I)Z
      // 19b: pop
      // 19c: ldc2_w -651950188
      // 19f: l2i
      // 1a0: ldc 1098977328
      // 1a2: ixor
      // 1a3: ldc 94384229
      // 1a5: i2l
      // 1a6: ldc -1552942653
      // 1a8: i2l
      // 1a9: lxor
      // 1aa: l2i
      // 1ab: iadd
      // 1ac: ldc -1050819751
      // 1ae: i2l
      // 1af: ldc 1237783888
      // 1b1: i2l
      // 1b2: lxor
      // 1b3: l2i
      // 1b4: isub
      // 1b5: ldc2_w 2086146090
      // 1b8: l2i
      // 1b9: ldc 2084679333
      // 1bb: ixor
      // 1bc: ixor
      // 1bd: istore 7
      // 1bf: goto 0e8
      // 1c2: nop
      // 1c3: invokestatic com/nnpg/aliceclient/access/b/py.a ()Z
      // 1c6: pop
      // 1c7: goto 069
      // 1ca: ldc -1657152355
      // 1cc: i2l
      // 1cd: ldc 1591888158
      // 1cf: i2l
      // 1d0: lxor
      // 1d1: l2i
      // 1d2: ldc -251673758
      // 1d4: i2l
      // 1d5: ldc 498642477
      // 1d7: i2l
      // 1d8: lxor
      // 1d9: l2i
      // 1da: invokestatic java/lang/Math.max (II)I
      // 1dd: ldc 405891333
      // 1df: i2l
      // 1e0: ldc -163895378
      // 1e2: i2l
      // 1e3: lxor
      // 1e4: l2i
      // 1e5: isub
      // 1e6: ldc2_w 1648288656
      // 1e9: l2i
      // 1ea: ldc -110444377
      // 1ec: ixor
      // 1ed: imul
      // 1ee: ldc -2036218567
      // 1f0: i2l
      // 1f1: ldc -1543057621
      // 1f3: i2l
      // 1f4: lxor
      // 1f5: l2i
      // 1f6: ixor
      // 1f7: ldc -472745482
      // 1f9: i2l
      // 1fa: ldc -733335390
      // 1fc: i2l
      // 1fd: lxor
      // 1fe: l2i
      // 1ff: ixor
      // 200: istore 7
      // 202: goto 09c
      // 205: ldc 1459096574
      // 207: i2l
      // 208: ldc -999937836
      // 20a: i2l
      // 20b: lxor
      // 20c: l2i
      // 20d: istore 7
      // 20f: iload 7
      // 211: ldc2_w 391298295
      // 214: l2i
      // 215: ldc 1224943358
      // 217: ixor
      // 218: invokestatic com/nnpg/aliceclient/access/b/i.i (II)I
      // 21b: istore 7
      // 21d: goto 09c
      // 220: ldc 607645296
      // 222: i2l
      // 223: ldc 788179920
      // 225: i2l
      // 226: lxor
      // 227: l2i
      // 228: istore 7
      // 22a: iload 7
      // 22c: ldc2_w -1179643111
      // 22f: l2i
      // 230: ldc -944148368
      // 232: ixor
      // 233: invokestatic com/nnpg/aliceclient/access/b/i.j (II)I
      // 236: istore 7
      // 238: goto 09c
      // 23b: ldc -1664365893
      // 23d: i2l
      // 23e: ldc -1711444846
      // 240: i2l
      // 241: lxor
      // 242: l2i
      // 243: istore 7
      // 245: iload 7
      // 247: ldc 621863788
      // 249: i2l
      // 24a: ldc -1570807266
      // 24c: i2l
      // 24d: lxor
      // 24e: l2i
      // 24f: invokestatic com/nnpg/aliceclient/access/b/i.k (II)I
      // 252: istore 7
      // 254: goto 09c
      // 257: ldc2_w 2097388910
      // 25a: l2i
      // 25b: ldc 449987942
      // 25d: ixor
      // 25e: istore 7
      // 260: iload 7
      // 262: ldc2_w 617413070
      // 265: l2i
      // 266: ldc -1215711312
      // 268: ixor
      // 269: invokestatic com/nnpg/aliceclient/access/b/i.l (II)I
      // 26c: istore 7
      // 26e: goto 0c0
      // 271: ldc -51236584
      // 273: i2l
      // 274: ldc 1049562562
      // 276: i2l
      // 277: lxor
      // 278: l2i
      // 279: ldc 296790692
      // 27b: i2l
      // 27c: ldc 296790702
      // 27e: i2l
      // 27f: lxor
      // 280: l2i
      // 281: idiv
      // 282: ldc -2014989106
      // 284: i2l
      // 285: ldc 545554331
      // 287: i2l
      // 288: lxor
      // 289: l2i
      // 28a: iadd
      // 28b: ldc -1552989638
      // 28d: i2l
      // 28e: ldc 507695558
      // 290: i2l
      // 291: lxor
      // 292: l2i
      // 293: ixor
      // 294: ldc2_w 761458842
      // 297: l2i
      // 298: ldc 208481193
      // 29a: ixor
      // 29b: ixor
      // 29c: istore 7
      // 29e: goto 0c0
      // 2a1: ldc 796507142
      // 2a3: i2l
      // 2a4: ldc 1511483035
      // 2a6: i2l
      // 2a7: lxor
      // 2a8: l2i
      // 2a9: istore 7
      // 2ab: iload 7
      // 2ad: ldc2_w -453160792
      // 2b0: l2i
      // 2b1: ldc_w 939096321
      // 2b4: ixor
      // 2b5: invokestatic com/nnpg/aliceclient/access/b/i.m (II)I
      // 2b8: istore 7
      // 2ba: goto 100
      // 2bd: ldc_w -1352215400
      // 2c0: i2l
      // 2c1: ldc_w -1893631224
      // 2c4: i2l
      // 2c5: lxor
      // 2c6: l2i
      // 2c7: ldc2_w -1517385099
      // 2ca: l2i
      // 2cb: ldc_w -1517385102
      // 2ce: ixor
      // 2cf: idiv
      // 2d0: ldc2_w 1730949590
      // 2d3: l2i
      // 2d4: ldc_w 93023250
      // 2d7: ixor
      // 2d8: ixor
      // 2d9: ldc2_w 490564620
      // 2dc: l2i
      // 2dd: ldc_w 490564636
      // 2e0: ixor
      // 2e1: idiv
      // 2e2: ldc_w -344181800
      // 2e5: i2l
      // 2e6: ldc_w -1646047663
      // 2e9: i2l
      // 2ea: lxor
      // 2eb: l2i
      // 2ec: imul
      // 2ed: ldc2_w -498193572
      // 2f0: l2i
      // 2f1: ldc_w -813184870
      // 2f4: ixor
      // 2f5: iadd
      // 2f6: istore 7
      // 2f8: goto 0c0
      // 2fb: ldc_w -1770535422
      // 2fe: i2l
      // 2ff: ldc_w -1078975608
      // 302: i2l
      // 303: lxor
      // 304: l2i
      // 305: istore 7
      // 307: iload 7
      // 309: ldc_w 1500539832
      // 30c: i2l
      // 30d: ldc_w -2093581611
      // 310: i2l
      // 311: lxor
      // 312: l2i
      // 313: invokestatic com/nnpg/aliceclient/access/b/i.n (II)I
      // 316: istore 7
      // 318: goto 0c0
      // 31b: ldc2_w 1178075118
      // 31e: l2i
      // 31f: ldc_w -1996783593
      // 322: ixor
      // 323: istore 7
      // 325: iload 7
      // 327: ldc_w -1150336253
      // 32a: i2l
      // 32b: ldc_w -192650151
      // 32e: i2l
      // 32f: lxor
      // 330: l2i
      // 331: invokestatic com/nnpg/aliceclient/access/b/i.o (II)I
      // 334: istore 7
      // 336: goto 0c0
      // 339: ldc2_w -988489793
      // 33c: l2i
      // 33d: ldc_w -447514577
      // 340: ixor
      // 341: ldc2_w -1258495330
      // 344: l2i
      // 345: ldc_w -1258495335
      // 348: ixor
      // 349: idiv
      // 34a: ldc_w -2102711813
      // 34d: i2l
      // 34e: ldc_w -536054721
      // 351: i2l
      // 352: lxor
      // 353: l2i
      // 354: ixor
      // 355: ldc_w -1341633648
      // 358: i2l
      // 359: ldc_w -1341633664
      // 35c: i2l
      // 35d: lxor
      // 35e: l2i
      // 35f: idiv
      // 360: ldc2_w -2025671073
      // 363: l2i
      // 364: ldc_w -237122602
      // 367: ixor
      // 368: imul
      // 369: ldc_w -2129950817
      // 36c: i2l
      // 36d: ldc_w -1396546471
      // 370: i2l
      // 371: lxor
      // 372: l2i
      // 373: iadd
      // 374: istore 7
      // 376: goto 0c0
      // 379: ldc2_w 1637243676
      // 37c: l2i
      // 37d: ldc_w -1419008162
      // 380: ixor
      // 381: ldc_w 1196503290
      // 384: i2l
      // 385: ldc_w -471151085
      // 388: i2l
      // 389: lxor
      // 38a: l2i
      // 38b: isub
      // 38c: ldc2_w 885359596
      // 38f: l2i
      // 390: ldc_w 1361700967
      // 393: ixor
      // 394: isub
      // 395: istore 7
      // 397: goto 0e8
      // try (35 -> 42): 456 null
      // try (43 -> 55): 456 null
      // try (56 -> 60): 456 null
   }

   private void c(Consumer<Runnable> param1, Runnable param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc_w -834901524
      // 003: i2l
      // 004: ldc_w 2070822975
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 8
      // 00c: iload 8
      // 00e: ldc_w -1542772109
      // 011: i2l
      // 012: ldc_w 1025643876
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/i.c (II)I
      // 01b: istore 8
      // 01d: goto 0a6
      // 020: aload 0
      // 021: dup
      // 022: astore 6
      // 024: monitorenter
      // 025: goto 2ab
      // 028: nop
      // 029: ldc2_w -551065035
      // 02c: l2i
      // 02d: ldc_w -551065036
      // 030: ixor
      // 031: ldc_w 1743235642
      // 034: i2l
      // 035: ldc_w 1743235640
      // 038: i2l
      // 039: lxor
      // 03a: l2i
      // 03b: invokestatic com/nnpg/aliceclient/access/b/eM.m (II)Z
      // 03e: pop
      // 03f: invokestatic com/nnpg/aliceclient/bridge/PathManagerFactory.backend ()Lcom/nnpg/aliceclient/bridge/PathManagerFactory$Backend;
      // 042: pop
      // 043: aload 0
      // 044: getfield com/nnpg/aliceclient/access/b/qO.a Ljava/util/concurrent/ScheduledExecutorService;
      // 047: ifnull 2ce
      // 04a: goto 305
      // 04d: lload 3
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/qO.b J
      // 052: lcmp
      // 053: ifne 323
      // 056: goto 35a
      // 059: aload 0
      // 05a: getfield com/nnpg/aliceclient/access/b/qO.c Z
      // 05d: ifeq 388
      // 060: goto 3bd
      // 063: aload 6
      // 065: monitorexit
      // 066: goto 3f6
      // 069: return
      // 06a: aload 0
      // 06b: ldc2_w -1248503876
      // 06e: l2i
      // 06f: ldc_w -1248503875
      // 072: ixor
      // 073: putfield com/nnpg/aliceclient/access/b/qO.c Z
      // 076: new com/nnpg/aliceclient/access/b/hq
      // 079: dup
      // 07a: aload 0
      // 07b: lload 3
      // 07c: aload 1
      // 07d: aload 2
      // 07e: invokespecial com/nnpg/aliceclient/access/b/hq.<init> (Lcom/nnpg/aliceclient/access/b/qO;JLjava/util/function/Consumer;Ljava/lang/Runnable;)V
      // 081: astore 5
      // 083: aload 0
      // 084: aload 5
      // 086: putfield com/nnpg/aliceclient/access/b/qO.g Lcom/nnpg/aliceclient/access/b/hq;
      // 089: aload 6
      // 08b: monitorexit
      // 08c: goto 417
      // 08f: goto 43a
      // 092: astore 7
      // 094: aload 6
      // 096: monitorexit
      // 097: goto 46a
      // 09a: aload 7
      // 09c: athrow
      // 09d: aload 1
      // 09e: aload 5
      // 0a0: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 0a5: return
      // 0a6: iload 8
      // 0a8: tableswitch -136 571954706 571954707 -136 144
      // 0c0: iload 8
      // 0c2: tableswitch -127 -1328672920 -1328672914 -95 -117 -154 -89 -127 -105 -88
      // 0ec: iload 8
      // 0ee: tableswitch -95 -25865957 -25865955 -95 -81 100
      // 108: iload 8
      // 10a: tableswitch -120 -747964802 -747964801 157 -120
      // 120: iload 8
      // 122: tableswitch -136 -700186025 -700186024 226 -136
      // 138: nop
      // 139: ldc_w 499075647
      // 13c: i2l
      // 13d: ldc_w -499075648
      // 140: i2l
      // 141: lxor
      // 142: l2i
      // 143: ldc2_w -243848413
      // 146: l2i
      // 147: ldc_w 243848412
      // 14a: ixor
      // 14b: invokestatic com/nnpg/aliceclient/access/b/jT.p (II)I
      // 14e: pop
      // 14f: goto 020
      // 152: nop
      // 153: ldc_w -211083477
      // 156: i2l
      // 157: ldc_w 1282088747
      // 15a: i2l
      // 15b: lxor
      // 15c: l2i
      // 15d: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 160: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 163: bipush 9
      // 165: aaload
      // 166: bipush 32
      // 168: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 16b: ldc2_w -2070529449083254978
      // 16e: lxor
      // 16f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 172: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 175: bipush 7
      // 177: aaload
      // 178: bipush 32
      // 17a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 17d: ldc2_w -4835357371156419724
      // 180: lxor
      // 181: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 184: invokestatic com/nnpg/aliceclient/access/b/wk.b (FDD)F
      // 187: pop
      // 188: ldc2_w 262251730
      // 18b: l2i
      // 18c: ldc_w 262251730
      // 18f: ixor
      // 190: ldc2_w -108804888
      // 193: l2i
      // 194: ldc_w -108804888
      // 197: ixor
      // 198: ldc2_w -1818854449
      // 19b: l2i
      // 19c: ldc_w -1818854450
      // 19f: ixor
      // 1a0: invokestatic com/nnpg/aliceclient/access/b/gn.p (ZZZ)Z
      // 1a3: pop
      // 1a4: goto 08f
      // 1a7: pop
      // 1a8: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 1ab: bipush 6
      // 1ad: aaload
      // 1ae: bipush 32
      // 1b0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1b3: ldc2_w -8594082368116410848
      // 1b6: lxor
      // 1b7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ba: ldc2_w 854353725
      // 1bd: l2i
      // 1be: ldc_w 854350583
      // 1c1: ixor
      // 1c2: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 1c5: bipush 5
      // 1c6: aaload
      // 1c7: bipush 32
      // 1c9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1cc: ldc2_w -3983647833131840014
      // 1cf: lxor
      // 1d0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1d3: invokestatic com/nnpg/aliceclient/access/b/cB.d (DID)Z
      // 1d6: pop
      // 1d7: ldc_w 522932097
      // 1da: i2l
      // 1db: ldc_w 522932096
      // 1de: i2l
      // 1df: lxor
      // 1e0: l2i
      // 1e1: ldc_w 2061671538
      // 1e4: i2l
      // 1e5: ldc_w 2061671539
      // 1e8: i2l
      // 1e9: lxor
      // 1ea: l2i
      // 1eb: ldc_w -726986362
      // 1ee: i2l
      // 1ef: ldc_w -726986363
      // 1f2: i2l
      // 1f3: lxor
      // 1f4: l2i
      // 1f5: ldc_w 1972913102
      // 1f8: i2l
      // 1f9: ldc_w 1972913098
      // 1fc: i2l
      // 1fd: lxor
      // 1fe: l2i
      // 1ff: invokestatic com/nnpg/aliceclient/access/b/ey.y (IIII)I
      // 202: pop
      // 203: return
      // 204: nop
      // 205: ldc_w -622290833
      // 208: i2l
      // 209: ldc_w -622290832
      // 20c: i2l
      // 20d: lxor
      // 20e: l2i
      // 20f: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 212: bipush 4
      // 213: aaload
      // 214: bipush 32
      // 216: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 219: ldc2_w -9207775845997352111
      // 21c: lxor
      // 21d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 220: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 223: bipush 3
      // 224: aaload
      // 225: bipush 32
      // 227: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 22a: ldc2_w 4938664694968919271
      // 22d: lxor
      // 22e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 231: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 234: bipush 2
      // 235: aaload
      // 236: bipush 32
      // 238: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23b: ldc2_w -678048653995544887
      // 23e: lxor
      // 23f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 242: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 245: bipush 1
      // 246: aaload
      // 247: bipush 32
      // 249: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 24c: ldc2_w -4502979242707865619
      // 24f: lxor
      // 250: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 253: getstatic com/nnpg/aliceclient/access/b/qO.h [Ljava/lang/String;
      // 256: bipush 8
      // 258: aaload
      // 259: bipush 32
      // 25b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 25e: ldc2_w -1544082782359235778
      // 261: lxor
      // 262: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 265: invokestatic com/nnpg/aliceclient/access/b/cF.p (IDDDDD)[D
      // 268: pop
      // 269: ldc_w 1005375791
      // 26c: i2l
      // 26d: ldc_w 1703515095
      // 270: i2l
      // 271: lxor
      // 272: l2i
      // 273: ldc_w 856967604
      // 276: i2l
      // 277: ldc_w 867069603
      // 27a: i2l
      // 27b: lxor
      // 27c: l2i
      // 27d: ixor
      // 27e: ldc2_w 1537906115
      // 281: l2i
      // 282: ldc_w -253225599
      // 285: ixor
      // 286: isub
      // 287: ldc2_w 274331752
      // 28a: l2i
      // 28b: ldc_w -948997289
      // 28e: ixor
      // 28f: invokestatic java/lang/Math.max (II)I
      // 292: ldc_w 2091708158
      // 295: i2l
      // 296: ldc_w 1353965664
      // 299: i2l
      // 29a: lxor
      // 29b: l2i
      // 29c: ixor
      // 29d: ldc2_w -690910598
      // 2a0: l2i
      // 2a1: ldc_w -901815632
      // 2a4: ixor
      // 2a5: ixor
      // 2a6: istore 8
      // 2a8: goto 120
      // 2ab: ldc_w -98485422
      // 2ae: i2l
      // 2af: ldc_w 467216260
      // 2b2: i2l
      // 2b3: lxor
      // 2b4: l2i
      // 2b5: ldc2_w -118578473
      // 2b8: l2i
      // 2b9: ldc_w -1595983766
      // 2bc: ixor
      // 2bd: iadd
      // 2be: ldc_w -1606630994
      // 2c1: i2l
      // 2c2: ldc_w 719026513
      // 2c5: i2l
      // 2c6: lxor
      // 2c7: l2i
      // 2c8: ixor
      // 2c9: istore 8
      // 2cb: goto 0c0
      // 2ce: ldc2_w 1980018796
      // 2d1: l2i
      // 2d2: ldc_w -1995657885
      // 2d5: ixor
      // 2d6: ldc2_w 281526958
      // 2d9: l2i
      // 2da: ldc_w -1402993067
      // 2dd: ixor
      // 2de: isub
      // 2df: ldc_w -1128479235
      // 2e2: i2l
      // 2e3: ldc_w 891540757
      // 2e6: i2l
      // 2e7: lxor
      // 2e8: l2i
      // 2e9: invokestatic java/lang/Math.max (II)I
      // 2ec: ldc2_w 1048925648
      // 2ef: l2i
      // 2f0: ldc_w -1778878252
      // 2f3: ixor
      // 2f4: ixor
      // 2f5: ldc_w -414373674
      // 2f8: i2l
      // 2f9: ldc_w -1096920402
      // 2fc: i2l
      // 2fd: lxor
      // 2fe: l2i
      // 2ff: ixor
      // 300: istore 8
      // 302: goto 0c0
      // 305: ldc_w -271290876
      // 308: i2l
      // 309: ldc_w 1926871369
      // 30c: i2l
      // 30d: lxor
      // 30e: l2i
      // 30f: istore 8
      // 311: iload 8
      // 313: ldc2_w 999003947
      // 316: l2i
      // 317: ldc_w 1859348839
      // 31a: ixor
      // 31b: invokestatic com/nnpg/aliceclient/access/b/i.a (II)I
      // 31e: istore 8
      // 320: goto 0c0
      // 323: ldc_w -1815998438
      // 326: i2l
      // 327: ldc_w 1825180949
      // 32a: i2l
      // 32b: lxor
      // 32c: l2i
      // 32d: ldc2_w -1819269439
      // 330: l2i
      // 331: ldc_w 792191546
      // 334: ixor
      // 335: isub
      // 336: ldc_w 1768220248
      // 339: i2l
      // 33a: ldc_w -520358224
      // 33d: i2l
      // 33e: lxor
      // 33f: l2i
      // 340: invokestatic java/lang/Math.max (II)I
      // 343: ldc2_w 1930395946
      // 346: l2i
      // 347: ldc_w -663573458
      // 34a: ixor
      // 34b: ixor
      // 34c: ldc2_w -992293839
      // 34f: l2i
      // 350: ldc_w -1660307895
      // 353: ixor
      // 354: ixor
      // 355: istore 8
      // 357: goto 0c0
      // 35a: ldc_w -1362797993
      // 35d: i2l
      // 35e: ldc_w -723935311
      // 361: i2l
      // 362: lxor
      // 363: l2i
      // 364: ldc2_w 1182084574
      // 367: l2i
      // 368: ldc_w 1612529577
      // 36b: ixor
      // 36c: iadd
      // 36d: ldc_w -393801655
      // 370: i2l
      // 371: ldc_w -393801653
      // 374: i2l
      // 375: lxor
      // 376: l2i
      // 377: idiv
      // 378: ldc_w 331930769
      // 37b: i2l
      // 37c: ldc_w 1933885395
      // 37f: i2l
      // 380: lxor
      // 381: l2i
      // 382: ixor
      // 383: istore 8
      // 385: goto 0c0
      // 388: ldc_w -1052245957
      // 38b: i2l
      // 38c: ldc_w 1572245547
      // 38f: i2l
      // 390: lxor
      // 391: l2i
      // 392: ldc2_w 23646062
      // 395: l2i
      // 396: ldc_w 1176147689
      // 399: ixor
      // 39a: iadd
      // 39b: ldc2_w -1377139289
      // 39e: l2i
      // 39f: ldc_w -1408586402
      // 3a2: ixor
      // 3a3: imul
      // 3a4: ldc2_w 1031877878
      // 3a7: l2i
      // 3a8: ldc_w 1389014488
      // 3ab: ixor
      // 3ac: isub
      // 3ad: ldc_w -1091497809
      // 3b0: i2l
      // 3b1: ldc_w -262681582
      // 3b4: i2l
      // 3b5: lxor
      // 3b6: l2i
      // 3b7: iadd
      // 3b8: istore 8
      // 3ba: goto 0c0
      // 3bd: ldc_w 541081883
      // 3c0: i2l
      // 3c1: ldc_w -548905964
      // 3c4: i2l
      // 3c5: lxor
      // 3c6: l2i
      // 3c7: ldc_w 1979489230
      // 3ca: i2l
      // 3cb: ldc_w -916758731
      // 3ce: i2l
      // 3cf: lxor
      // 3d0: l2i
      // 3d1: isub
      // 3d2: ldc2_w 1243616575
      // 3d5: l2i
      // 3d6: ldc_w -1010891305
      // 3d9: ixor
      // 3da: invokestatic java/lang/Math.max (II)I
      // 3dd: ldc2_w 1896145665
      // 3e0: l2i
      // 3e1: ldc_w -629551611
      // 3e4: ixor
      // 3e5: ixor
      // 3e6: ldc_w 1546402453
      // 3e9: i2l
      // 3ea: ldc_w 100614381
      // 3ed: i2l
      // 3ee: lxor
      // 3ef: l2i
      // 3f0: ixor
      // 3f1: istore 8
      // 3f3: goto 0c0
      // 3f6: ldc2_w 1216128731
      // 3f9: l2i
      // 3fa: ldc_w 1360642481
      // 3fd: ixor
      // 3fe: ldc_w 1886756126
      // 401: i2l
      // 402: ldc_w 883051034
      // 405: i2l
      // 406: lxor
      // 407: l2i
      // 408: isub
      // 409: ldc2_w 1409083027
      // 40c: l2i
      // 40d: ldc_w 935295390
      // 410: ixor
      // 411: ixor
      // 412: istore 8
      // 414: goto 0c0
      // 417: ldc2_w -355789284
      // 41a: l2i
      // 41b: ldc_w 1199004037
      // 41e: ixor
      // 41f: ldc_w -2024588639
      // 422: i2l
      // 423: ldc_w -697322839
      // 426: i2l
      // 427: lxor
      // 428: l2i
      // 429: invokestatic java/lang/Math.max (II)I
      // 42c: ldc2_w -841392984
      // 42f: l2i
      // 430: ldc_w 1653638587
      // 433: ixor
      // 434: ixor
      // 435: istore 8
      // 437: goto 0ec
      // 43a: ldc2_w 1461296937
      // 43d: l2i
      // 43e: ldc_w -74588878
      // 441: ixor
      // 442: ldc_w 2134172415
      // 445: i2l
      // 446: ldc_w -1505821863
      // 449: i2l
      // 44a: lxor
      // 44b: l2i
      // 44c: ixor
      // 44d: ldc2_w -634843924
      // 450: l2i
      // 451: ldc_w -571312753
      // 454: ixor
      // 455: ixor
      // 456: ldc_w 976070424
      // 459: i2l
      // 45a: ldc_w -615394969
      // 45d: i2l
      // 45e: lxor
      // 45f: l2i
      // 460: iadd
      // 461: ldc_w -1380661183
      // 464: ixor
      // 465: istore 8
      // 467: goto 0ec
      // 46a: ldc_w -1999674947
      // 46d: i2l
      // 46e: ldc_w -2116471767
      // 471: i2l
      // 472: lxor
      // 473: l2i
      // 474: ldc_w 399584348
      // 477: i2l
      // 478: ldc_w 1453582141
      // 47b: i2l
      // 47c: lxor
      // 47d: l2i
      // 47e: imul
      // 47f: ldc2_w -378132360
      // 482: l2i
      // 483: ldc_w -378132362
      // 486: ixor
      // 487: idiv
      // 488: ldc2_w 749489193
      // 48b: l2i
      // 48c: ldc_w 1627495583
      // 48f: ixor
      // 490: isub
      // 491: ldc2_w 2022223793
      // 494: l2i
      // 495: ldc_w 1506866986
      // 498: ixor
      // 499: imul
      // 49a: ldc_w 2119234005
      // 49d: i2l
      // 49e: ldc_w -1651711385
      // 4a1: i2l
      // 4a2: lxor
      // 4a3: l2i
      // 4a4: ixor
      // 4a5: istore 8
      // 4a7: goto 120
      // 4aa: ldc_w -225873907
      // 4ad: i2l
      // 4ae: ldc_w 648318590
      // 4b1: i2l
      // 4b2: lxor
      // 4b3: l2i
      // 4b4: istore 8
      // 4b6: iload 8
      // 4b8: ldc2_w -2009738738
      // 4bb: l2i
      // 4bc: ldc_w -1076505945
      // 4bf: ixor
      // 4c0: invokestatic com/nnpg/aliceclient/access/b/i.b (II)I
      // 4c3: istore 8
      // 4c5: goto 108
      // try (37 -> 54): 571 null
      // try (55 -> 75): 571 null
      // try (76 -> 80): 571 null
   }

   public synchronized void d() {
      int var1 = -844382325;
      var1 = i.h(var1, 1274208088);

      while (true) {
         switch (var1) {
            case -1942502026:
               this.a.shutdownNow();
               var1 = -179935692;
               var1 = i.g(var1, 1123079777);
               break;
            case -1942502025:
               if (this.a != null) {
                  var1 = 370815580;
                  var1 = i.f(var1, 570954735);
               } else {
                  var1 = Math.max(
                        Math.max(-179935692, -141014899) * -1972328465,
                        1278914604
                     )
                     ^ -1072859817;
               }
               break;
            case -1942502023:
               ln.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bgbhcctfehhfj", 32) ^ 8657656156151924211L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cr29cp9227ek", 32) ^ 5074511583953100244L)
               );
            case -1942502024:
            default:
               this.b = this.b + (Long.parseUnsignedLong("2haoq4b997qlv", 32) ^ 2930464719398759102L);
               this.c = (boolean)(0);
               this.d = null;
               this.e = null;
               if (this.g != null) {
                  var1 = 1432976453;
                  var1 = i.d(var1, 244035591);
               } else {
                  var1 = 2021323021 + 1910278854 + -1579136604;
               }
               break;
            case -1942502022:
               this.g.a();
               this.g = null;
               var1 = 2021323021;
               var1 = i.e(var1, -1086195885);
               break;
            case -1942502021:
               this.a = null;
               return;
         }
      }
   }

}
