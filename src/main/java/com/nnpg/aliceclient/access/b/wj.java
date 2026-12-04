package com.nnpg.aliceclient.access.b;

public final class wj implements AutoCloseable {
   private final gg a;
   private final wj b;
   private final String c;
private wj(gg var1, wj var2, String var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   @Override
   public void close() {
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
      // 000: ldc -984301329
      // 002: i2l
      // 003: ldc -947375501
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: ldc 1655020406
      // 00a: i2l
      // 00b: ldc -1361249192
      // 00d: i2l
      // 00e: lxor
      // 00f: l2i
      // 010: invokestatic java/lang/Math.max (II)I
      // 013: ldc 1939381606
      // 015: i2l
      // 016: ldc 1123504111
      // 018: i2l
      // 019: lxor
      // 01a: l2i
      // 01b: invokestatic java/lang/Math.max (II)I
      // 01e: ldc -889167492
      // 020: i2l
      // 021: ldc -1126739682
      // 023: i2l
      // 024: lxor
      // 025: l2i
      // 026: iadd
      // 027: istore 2
      // 028: goto 0ab
      // 02b: aload 0
      // 02c: getfield com/nnpg/aliceclient/access/b/wj.a Lcom/nnpg/aliceclient/access/b/gg;
      // 02f: ifnonnull 18b
      // 032: goto 1af
      // 035: return
      // 036: aload 0
      // 037: getfield com/nnpg/aliceclient/access/b/wj.a Lcom/nnpg/aliceclient/access/b/gg;
      // 03a: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 03d: bipush 3
      // 03e: aaload
      // 03f: invokevirtual com/nnpg/aliceclient/access/b/gg.g (Ljava/lang/String;)V
      // 042: aload 0
      // 043: getfield com/nnpg/aliceclient/access/b/wj.c Ljava/lang/String;
      // 046: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 049: bipush 2
      // 04a: aaload
      // 04b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 04e: ifne 1e6
      // 051: goto 1fd
      // 054: aload 0
      // 055: getfield com/nnpg/aliceclient/access/b/wj.a Lcom/nnpg/aliceclient/access/b/gg;
      // 058: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 05b: bipush 5
      // 05c: aaload
      // 05d: aload 0
      // 05e: getfield com/nnpg/aliceclient/access/b/wj.c Ljava/lang/String;
      // 061: invokevirtual com/nnpg/aliceclient/access/b/gg.k (Ljava/lang/String;Ljava/lang/String;)V
      // 064: goto 215
      // 067: aload 0
      // 068: getfield com/nnpg/aliceclient/access/b/wj.b Lcom/nnpg/aliceclient/access/b/wj;
      // 06b: ifnonnull 23b
      // 06e: goto 268
      // 071: getstatic com/nnpg/aliceclient/access/b/cG.b Ljava/lang/ThreadLocal;
      // 074: invokevirtual java/lang/ThreadLocal.remove ()V
      // 077: goto 27f
      // 07a: getstatic com/nnpg/aliceclient/access/b/cG.b Ljava/lang/ThreadLocal;
      // 07d: aload 0
      // 07e: getfield com/nnpg/aliceclient/access/b/wj.b Lcom/nnpg/aliceclient/access/b/wj;
      // 081: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 084: goto 29c
      // 087: astore 1
      // 088: aload 0
      // 089: getfield com/nnpg/aliceclient/access/b/wj.b Lcom/nnpg/aliceclient/access/b/wj;
      // 08c: ifnonnull 2b5
      // 08f: goto 2d9
      // 092: getstatic com/nnpg/aliceclient/access/b/cG.b Ljava/lang/ThreadLocal;
      // 095: invokevirtual java/lang/ThreadLocal.remove ()V
      // 098: goto 2f1
      // 09b: getstatic com/nnpg/aliceclient/access/b/cG.b Ljava/lang/ThreadLocal;
      // 09e: aload 0
      // 09f: getfield com/nnpg/aliceclient/access/b/wj.b Lcom/nnpg/aliceclient/access/b/wj;
      // 0a2: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0a5: goto 31e
      // 0a8: aload 1
      // 0a9: athrow
      // 0aa: return
      // 0ab: iload 2
      // 0ac: tableswitch -129 -1454963997 -1454963989 -69 -59 -119 -50 -2 -88 -118 108 -129
      // 0e0: iload 2
      // 0e1: tableswitch -90 338024821 338024822 89 -90
      // 0f8: iload 2
      // 0f9: tableswitch -103 -80256792 -80256789 69 -81 -94 -103
      // 118: nop
      // 119: invokestatic com/nnpg/aliceclient/access/b/iz.a ()Z
      // 11c: pop
      // 11d: invokestatic com/nnpg/aliceclient/access/b/dP.a ()Z
      // 120: pop
      // 121: ldc 990269839
      // 123: i2l
      // 124: ldc 765421635
      // 126: i2l
      // 127: lxor
      // 128: l2i
      // 129: istore 2
      // 12a: iload 2
      // 12b: ldc -443904729
      // 12d: i2l
      // 12e: ldc -150280619
      // 130: i2l
      // 131: lxor
      // 132: l2i
      // 133: invokestatic com/nnpg/aliceclient/access/b/qP.a (II)I
      // 136: istore 2
      // 137: goto 0ab
      // 13a: nop
      // 13b: pop
      // 13c: aconst_null
      // 13d: athrow
      // 13e: nop
      // 13f: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 142: bipush 6
      // 144: aaload
      // 145: bipush 32
      // 147: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 14a: ldc2_w 6888280704750229768
      // 14d: lxor
      // 14e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 151: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 154: bipush 1
      // 155: aaload
      // 156: bipush 32
      // 158: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 15b: ldc2_w 9199128294074523971
      // 15e: lxor
      // 15f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 162: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 165: bipush 0
      // 166: aaload
      // 167: bipush 32
      // 169: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 16c: ldc2_w 6455319407640262218
      // 16f: lxor
      // 170: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 173: getstatic com/nnpg/aliceclient/access/b/wj.d [Ljava/lang/String;
      // 176: bipush 4
      // 177: aaload
      // 178: bipush 32
      // 17a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 17d: ldc2_w -3905127894435885355
      // 180: lxor
      // 181: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 184: invokestatic com/nnpg/aliceclient/access/b/uJ.l (DDDD)[I
      // 187: pop
      // 188: goto 09b
      // 18b: ldc2_w 349504991
      // 18e: l2i
      // 18f: ldc -210197947
      // 191: ixor
      // 192: ldc2_w -903635378
      // 195: l2i
      // 196: ldc -1225104178
      // 198: ixor
      // 199: isub
      // 19a: ldc2_w 801920908
      // 19d: l2i
      // 19e: ldc 1831511769
      // 1a0: ixor
      // 1a1: ixor
      // 1a2: ldc -595979298
      // 1a4: i2l
      // 1a5: ldc 1567339844
      // 1a7: i2l
      // 1a8: lxor
      // 1a9: l2i
      // 1aa: iadd
      // 1ab: istore 2
      // 1ac: goto 0ab
      // 1af: ldc 516835676
      // 1b1: i2l
      // 1b2: ldc -1343777091
      // 1b4: i2l
      // 1b5: lxor
      // 1b6: l2i
      // 1b7: ldc2_w 462794033
      // 1ba: l2i
      // 1bb: ldc 1869982223
      // 1bd: ixor
      // 1be: isub
      // 1bf: ldc -2011210322
      // 1c1: i2l
      // 1c2: ldc 1810665413
      // 1c4: i2l
      // 1c5: lxor
      // 1c6: l2i
      // 1c7: ixor
      // 1c8: ldc -1109266257
      // 1ca: i2l
      // 1cb: ldc 1590812639
      // 1cd: i2l
      // 1ce: lxor
      // 1cf: l2i
      // 1d0: isub
      // 1d1: ldc2_w 1119179177
      // 1d4: l2i
      // 1d5: ldc -1034926418
      // 1d7: ixor
      // 1d8: isub
      // 1d9: ldc 796597642
      // 1db: i2l
      // 1dc: ldc -47784730
      // 1de: i2l
      // 1df: lxor
      // 1e0: l2i
      // 1e1: isub
      // 1e2: istore 2
      // 1e3: goto 0ab
      // 1e6: ldc2_w 1555925826
      // 1e9: l2i
      // 1ea: ldc -1852031370
      // 1ec: ixor
      // 1ed: istore 2
      // 1ee: iload 2
      // 1ef: ldc2_w -837486447
      // 1f2: l2i
      // 1f3: ldc -1390164041
      // 1f5: ixor
      // 1f6: invokestatic com/nnpg/aliceclient/access/b/qP.b (II)I
      // 1f9: istore 2
      // 1fa: goto 0ab
      // 1fd: ldc 936452103
      // 1ff: i2l
      // 200: ldc 1594630975
      // 202: i2l
      // 203: lxor
      // 204: l2i
      // 205: istore 2
      // 206: iload 2
      // 207: ldc2_w 415703846
      // 20a: l2i
      // 20b: ldc 1904886820
      // 20d: ixor
      // 20e: invokestatic com/nnpg/aliceclient/access/b/qP.c (II)I
      // 211: istore 2
      // 212: goto 0ab
      // 215: ldc2_w -1113134608
      // 218: l2i
      // 219: ldc 1887919300
      // 21b: ixor
      // 21c: ldc -336721341
      // 21e: i2l
      // 21f: ldc -41778174
      // 221: i2l
      // 222: lxor
      // 223: l2i
      // 224: invokestatic java/lang/Math.max (II)I
      // 227: ldc2_w 395172935
      // 22a: l2i
      // 22b: ldc -2044094127
      // 22d: ixor
      // 22e: isub
      // 22f: ldc2_w -761030563
      // 232: l2i
      // 233: ldc 153280021
      // 235: ixor
      // 236: isub
      // 237: istore 2
      // 238: goto 0ab
      // 23b: ldc2_w 1550072478
      // 23e: l2i
      // 23f: ldc 632058173
      // 241: ixor
      // 242: ldc2_w -517625289
      // 245: l2i
      // 246: ldc -666902766
      // 248: ixor
      // 249: isub
      // 24a: ldc2_w 415454931
      // 24d: l2i
      // 24e: ldc 415454941
      // 250: ixor
      // 251: idiv
      // 252: ldc -1100029470
      // 254: i2l
      // 255: ldc 1339336285
      // 257: i2l
      // 258: lxor
      // 259: l2i
      // 25a: imul
      // 25b: ldc -1608214525
      // 25d: i2l
      // 25e: ldc -996677127
      // 260: i2l
      // 261: lxor
      // 262: l2i
      // 263: ixor
      // 264: istore 2
      // 265: goto 0ab
      // 268: ldc2_w 1217266481
      // 26b: l2i
      // 26c: ldc -491009348
      // 26e: ixor
      // 26f: istore 2
      // 270: iload 2
      // 271: ldc2_w -77735174
      // 274: l2i
      // 275: ldc -219447161
      // 277: ixor
      // 278: invokestatic com/nnpg/aliceclient/access/b/qP.d (II)I
      // 27b: istore 2
      // 27c: goto 0ab
      // 27f: ldc -208267354
      // 281: i2l
      // 282: ldc 334404240
      // 284: i2l
      // 285: lxor
      // 286: l2i
      // 287: ldc2_w -1465924236
      // 28a: l2i
      // 28b: ldc 2014434823
      // 28d: ixor
      // 28e: ixor
      // 28f: ldc 2141799378
      // 291: i2l
      // 292: ldc -434577552
      // 294: i2l
      // 295: lxor
      // 296: l2i
      // 297: ixor
      // 298: istore 2
      // 299: goto 0ab
      // 29c: ldc 1385586084
      // 29e: i2l
      // 29f: ldc -1292971886
      // 2a1: i2l
      // 2a2: lxor
      // 2a3: l2i
      // 2a4: istore 2
      // 2a5: iload 2
      // 2a6: ldc -766293871
      // 2a8: i2l
      // 2a9: ldc -1554658128
      // 2ab: i2l
      // 2ac: lxor
      // 2ad: l2i
      // 2ae: invokestatic com/nnpg/aliceclient/access/b/qP.e (II)I
      // 2b1: istore 2
      // 2b2: goto 0ab
      // 2b5: ldc2_w 996007755
      // 2b8: l2i
      // 2b9: ldc -1650434937
      // 2bb: ixor
      // 2bc: ldc -1757128817
      // 2be: i2l
      // 2bf: ldc 1217361821
      // 2c1: i2l
      // 2c2: lxor
      // 2c3: l2i
      // 2c4: ixor
      // 2c5: ldc2_w 864914080
      // 2c8: l2i
      // 2c9: ldc 249186852
      // 2cb: ixor
      // 2cc: isub
      // 2cd: ldc2_w -1384141554
      // 2d0: l2i
      // 2d1: ldc -304599170
      // 2d3: ixor
      // 2d4: isub
      // 2d5: istore 2
      // 2d6: goto 0f8
      // 2d9: ldc -527362957
      // 2db: i2l
      // 2dc: ldc 177310842
      // 2de: i2l
      // 2df: lxor
      // 2e0: l2i
      // 2e1: istore 2
      // 2e2: iload 2
      // 2e3: ldc2_w -274293676
      // 2e6: l2i
      // 2e7: ldc -1689611698
      // 2e9: ixor
      // 2ea: invokestatic com/nnpg/aliceclient/access/b/qP.f (II)I
      // 2ed: istore 2
      // 2ee: goto 0f8
      // 2f1: ldc2_w 463035869
      // 2f4: l2i
      // 2f5: ldc -998612737
      // 2f7: ixor
      // 2f8: ldc2_w 1401574941
      // 2fb: l2i
      // 2fc: ldc -1560147634
      // 2fe: ixor
      // 2ff: iadd
      // 300: ldc 1043570878
      // 302: i2l
      // 303: ldc 1043570868
      // 305: i2l
      // 306: lxor
      // 307: l2i
      // 308: idiv
      // 309: ldc 183272199
      // 30b: i2l
      // 30c: ldc -2058639199
      // 30e: i2l
      // 30f: lxor
      // 310: l2i
      // 311: ixor
      // 312: ldc2_w 1410298309
      // 315: l2i
      // 316: ldc -762055942
      // 318: ixor
      // 319: iadd
      // 31a: istore 2
      // 31b: goto 0f8
      // 31e: ldc -951938934
      // 320: i2l
      // 321: ldc 413248936
      // 323: i2l
      // 324: lxor
      // 325: l2i
      // 326: ldc2_w -921272022
      // 329: l2i
      // 32a: ldc 966712953
      // 32c: ixor
      // 32d: iadd
      // 32e: ldc2_w -448806036
      // 331: l2i
      // 332: ldc -448806042
      // 334: ixor
      // 335: idiv
      // 336: ldc2_w 1217379968
      // 339: l2i
      // 33a: ldc -953641690
      // 33c: ixor
      // 33d: ixor
      // 33e: ldc2_w -1074508609
      // 341: l2i
      // 342: ldc 963170176
      // 344: ixor
      // 345: iadd
      // 346: istore 2
      // 347: goto 0f8
      // 34a: ldc2_w 819291340
      // 34d: l2i
      // 34e: ldc -863976510
      // 350: ixor
      // 351: istore 2
      // 352: iload 2
      // 353: ldc2_w 148233485
      // 356: l2i
      // 357: ldc_w 1968788541
      // 35a: ixor
      // 35b: invokestatic com/nnpg/aliceclient/access/b/qP.g (II)I
      // 35e: istore 2
      // 35f: goto 0e0
      // try (34 -> 57): 442 null
   }

}
