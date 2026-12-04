package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

public final class oQ implements nI {
   private static final Logger a = System.getLogger("ALICE Access/Payload");
   private final ga b;
   private long c;
   private final nO d;
   private final Executor e;
   private final Executor f;
   private final Supplier<Modules> g;
   private long h;
   private boolean i;
   private List<Module> j = List.of();
   private long k;
   private boolean l;
public oQ(nO var1, Executor var2, Executor var3, Supplier<Modules> var4) {
      this(var1, var2, var3, var4, new ga());
   }

   public oQ(nO var1, Executor var2, Executor var3, Supplier<Modules> var4, ga var5) {
      this.b = Objects.requireNonNull(var5, "progress");
      this.d = Objects.requireNonNull(var1, "session");
      this.e = Objects.requireNonNull(var2, "downloadExecutor");
      this.f = Objects.requireNonNull(var3, "clientThread");
      this.g = Objects.requireNonNull(var4, "modules");
   }

   @Override
   public CompletionStage<Boolean> install(hH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 1467943891
      // 003: l2i
      // 004: ldc 1174682995
      // 006: ixor
      // 007: ldc 567958235
      // 009: i2l
      // 00a: ldc 567958224
      // 00c: i2l
      // 00d: lxor
      // 00e: l2i
      // 00f: idiv
      // 010: ldc 1929408633
      // 012: i2l
      // 013: ldc -1589843443
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: isub
      // 019: istore 10
      // 01b: goto 117
      // 01e: aload 0
      // 01f: dup
      // 020: astore 7
      // 022: monitorenter
      // 023: goto 3d7
      // 026: aload 0
      // 027: getfield com/nnpg/aliceclient/access/b/oQ.i Z
      // 02a: ifeq 3f3
      // 02d: goto 411
      // 030: ldc -2054475495
      // 032: i2l
      // 033: ldc -2054475495
      // 035: i2l
      // 036: lxor
      // 037: l2i
      // 038: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 03b: invokestatic java/util/concurrent/CompletableFuture.completedFuture (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
      // 03e: aload 7
      // 040: monitorexit
      // 041: goto 455
      // 044: areturn
      // 045: aload 0
      // 046: dup
      // 047: getfield com/nnpg/aliceclient/access/b/oQ.h J
      // 04a: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 04d: bipush 10
      // 04f: aaload
      // 050: bipush 32
      // 052: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 055: ldc2_w -5620371270689513375
      // 058: lxor
      // 059: ladd
      // 05a: dup2_x1
      // 05b: putfield com/nnpg/aliceclient/access/b/oQ.h J
      // 05e: lstore 2
      // 05f: goto 471
      // 062: aload 0
      // 063: aload 0
      // 064: getfield com/nnpg/aliceclient/access/b/oQ.b Lcom/nnpg/aliceclient/access/b/ga;
      // 067: invokevirtual com/nnpg/aliceclient/access/b/ga.c ()J
      // 06a: putfield com/nnpg/aliceclient/access/b/oQ.c J
      // 06d: goto 4aa
      // 070: goto 4c8
      // 073: astore 8
      // 075: getstatic com/nnpg/aliceclient/access/b/oQ.a Ljava/lang/System$Logger;
      // 078: getstatic java/lang/System$Logger$Level.WARNING Ljava/lang/System$Logger$Level;
      // 07b: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 07e: bipush 0
      // 07f: aaload
      // 080: invokeinterface java/lang/System$Logger.log (Ljava/lang/System$Logger$Level;Ljava/lang/String;)V 3
      // 085: aload 0
      // 086: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 089: bipush 3
      // 08a: aaload
      // 08b: bipush 32
      // 08d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 090: ldc2_w 6927822371664612241
      // 093: lxor
      // 094: putfield com/nnpg/aliceclient/access/b/oQ.c J
      // 097: goto 4e6
      // 09a: aload 0
      // 09b: getfield com/nnpg/aliceclient/access/b/oQ.c J
      // 09e: lstore 5
      // 0a0: goto 52a
      // 0a3: aload 0
      // 0a4: getfield com/nnpg/aliceclient/access/b/oQ.d Lcom/nnpg/aliceclient/access/b/nO;
      // 0a7: aload 0
      // 0a8: getfield com/nnpg/aliceclient/access/b/oQ.e Ljava/util/concurrent/Executor;
      // 0ab: aload 1
      // 0ac: invokevirtual com/nnpg/aliceclient/access/b/hH.a ()Ljava/lang/String;
      // 0af: aload 1
      // 0b0: invokevirtual com/nnpg/aliceclient/access/b/hH.b ()Ljava/lang/String;
      // 0b3: aload 1
      // 0b4: invokevirtual com/nnpg/aliceclient/access/b/hH.c ()Ljava/lang/String;
      // 0b7: aload 1
      // 0b8: invokevirtual com/nnpg/aliceclient/access/b/hH.d ()Ljava/lang/String;
      // 0bb: aload 1
      // 0bc: invokevirtual com/nnpg/aliceclient/access/b/hH.e ()Ljava/util/List;
      // 0bf: aload 1
      // 0c0: invokevirtual com/nnpg/aliceclient/access/b/hH.f ()Ljava/lang/String;
      // 0c3: aload 1
      // 0c4: invokevirtual com/nnpg/aliceclient/access/b/hH.g ()J
      // 0c7: aload 0
      // 0c8: getfield com/nnpg/aliceclient/access/b/oQ.b Lcom/nnpg/aliceclient/access/b/ga;
      // 0cb: lload 5
      // 0cd: invokevirtual com/nnpg/aliceclient/access/b/nO.g (Ljava/util/concurrent/Executor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLcom/nnpg/aliceclient/access/b/ga;J)Ljava/util/concurrent/CompletionStage;
      // 0d0: astore 4
      // 0d2: goto 548
      // 0d5: goto 572
      // 0d8: astore 8
      // 0da: aload 0
      // 0db: lload 2
      // 0dc: lload 5
      // 0de: invokevirtual com/nnpg/aliceclient/access/b/oQ.d (JJ)V
      // 0e1: aload 8
      // 0e3: athrow
      // 0e4: aload 7
      // 0e6: monitorexit
      // 0e7: goto 5ad
      // 0ea: goto 5cb
      // 0ed: astore 9
      // 0ef: aload 7
      // 0f1: monitorexit
      // 0f2: goto 5e9
      // 0f5: aload 9
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: aload 0
      // 0fb: lload 2
      // 0fc: lload 5
      // 0fe: invokedynamic apply (Lcom/nnpg/aliceclient/access/b/oQ;JJ)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/nnpg/aliceclient/access/b/oQ.r (JJLjava/lang/Boolean;)Ljava/util/concurrent/CompletionStage;, (Ljava/lang/Boolean;)Ljava/util/concurrent/CompletionStage; ]
      // 103: invokeinterface java/util/concurrent/CompletionStage.thenCompose (Ljava/util/function/Function;)Ljava/util/concurrent/CompletionStage; 2
      // 108: aload 0
      // 109: lload 2
      // 10a: lload 5
      // 10c: invokedynamic accept (Lcom/nnpg/aliceclient/access/b/oQ;JJ)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, com/nnpg/aliceclient/access/b/oQ.j (JJLjava/lang/Boolean;Ljava/lang/Throwable;)V, (Ljava/lang/Boolean;Ljava/lang/Throwable;)V ]
      // 111: invokeinterface java/util/concurrent/CompletionStage.whenComplete (Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletionStage; 2
      // 116: areturn
      // 117: iload 10
      // 119: tableswitch -251 794442742 794442743 267 -251
      // 130: iload 10
      // 132: tableswitch -268 -1103370525 -1103370522 -268 242 -258 -237
      // 150: iload 10
      // 152: tableswitch -270 2021540438 2021540439 -270 326
      // 168: iload 10
      // 16a: tableswitch -264 1527892251 1527892254 186 -250 -208 -264
      // 188: iload 10
      // 18a: tableswitch -279 602820150 602820151 371 -279
      // 1a0: iload 10
      // 1a2: tableswitch -255 -1352934794 -1352934793 -255 405
      // 1b8: iload 10
      // 1ba: tableswitch -229 -1024061258 -1024061254 -194 -229 -214 -208 384
      // 1dc: iload 10
      // 1de: tableswitch -262 -837346587 -837346586 -262 386
      // 1f4: iload 10
      // 1f6: tableswitch -265 1394197962 1394197963 366 -265
      // 20c: iload 10
      // 20e: tableswitch -281 -2063263567 -2063263566 -281 454
      // 224: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 227: bipush 4
      // 228: aaload
      // 229: bipush 32
      // 22b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 22e: ldc2_w -4581919456284385405
      // 231: lxor
      // 232: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 235: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 238: bipush 6
      // 23a: aaload
      // 23b: bipush 32
      // 23d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 240: ldc2_w 3384067529487913686
      // 243: lxor
      // 244: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 247: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 24a: bipush 2
      // 24b: aaload
      // 24c: bipush 32
      // 24e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 251: ldc2_w 1706540730728639684
      // 254: lxor
      // 255: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 258: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 25b: bipush 12
      // 25d: aaload
      // 25e: bipush 32
      // 260: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 263: ldc2_w 3157607125634167150
      // 266: lxor
      // 267: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 26a: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 26d: bipush 8
      // 26f: aaload
      // 270: bipush 32
      // 272: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 275: ldc2_w -427367276359196473
      // 278: lxor
      // 279: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 27c: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 27f: bipush 7
      // 281: aaload
      // 282: bipush 32
      // 284: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 287: ldc2_w -2548311626233723178
      // 28a: lxor
      // 28b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 28e: invokestatic com/nnpg/aliceclient/access/b/pc.h (DDDDDD)Ljava/lang/Float;
      // 291: pop
      // 292: invokestatic com/nnpg/aliceclient/access/b/I.values ()[Lcom/nnpg/aliceclient/access/b/I;
      // 295: pop
      // 296: aconst_null
      // 297: areturn
      // 298: nop
      // 299: ldc -654327287
      // 29b: i2l
      // 29c: ldc -654327285
      // 29e: i2l
      // 29f: lxor
      // 2a0: l2i
      // 2a1: ldc2_w 2119540147
      // 2a4: l2i
      // 2a5: ldc 2119540044
      // 2a7: ixor
      // 2a8: ldc -1029690501
      // 2aa: i2l
      // 2ab: ldc -1029690506
      // 2ad: i2l
      // 2ae: lxor
      // 2af: l2i
      // 2b0: ldc 1044846629
      // 2b2: i2l
      // 2b3: ldc 1044846629
      // 2b5: i2l
      // 2b6: lxor
      // 2b7: l2i
      // 2b8: ldc 263201272
      // 2ba: i2l
      // 2bb: ldc 1336943096
      // 2bd: i2l
      // 2be: lxor
      // 2bf: l2i
      // 2c0: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2c3: invokestatic com/nnpg/aliceclient/access/b/kx.A (IIIIF)F
      // 2c6: pop
      // 2c7: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 2ca: bipush 13
      // 2cc: aaload
      // 2cd: bipush 32
      // 2cf: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2d2: ldc2_w -2043298540441492042
      // 2d5: lxor
      // 2d6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2d9: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 2dc: bipush 9
      // 2de: aaload
      // 2df: bipush 32
      // 2e1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2e4: ldc2_w 7846170520812315010
      // 2e7: lxor
      // 2e8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2eb: ldc2_w 917407976
      // 2ee: l2i
      // 2ef: ldc_w 1991149800
      // 2f2: ixor
      // 2f3: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2f6: invokestatic com/nnpg/aliceclient/access/b/jV.r (DDF)[I
      // 2f9: pop
      // 2fa: goto 044
      // 2fd: nop
      // 2fe: invokestatic com/nnpg/aliceclient/access/b/ab.a ()Z
      // 301: pop
      // 302: ldc_w -470064233
      // 305: i2l
      // 306: ldc_w -540136423
      // 309: i2l
      // 30a: lxor
      // 30b: l2i
      // 30c: ldc2_w 1660363568
      // 30f: l2i
      // 310: ldc_w -1400642807
      // 313: ixor
      // 314: isub
      // 315: ldc2_w -1307659222
      // 318: l2i
      // 319: ldc_w 1682836044
      // 31c: ixor
      // 31d: ixor
      // 31e: ldc_w -2122805460
      // 321: i2l
      // 322: ldc_w -69134953
      // 325: i2l
      // 326: lxor
      // 327: l2i
      // 328: isub
      // 329: ldc2_w -1424409293
      // 32c: l2i
      // 32d: ldc_w 1991691913
      // 330: ixor
      // 331: iadd
      // 332: istore 10
      // 334: goto 188
      // 337: nop
      // 338: aconst_null
      // 339: athrow
      // 33a: nop
      // 33b: invokestatic com/nnpg/aliceclient/access/b/sZ.u ()Z
      // 33e: pop
      // 33f: ldc2_w -374609656
      // 342: l2i
      // 343: ldc_w -374609655
      // 346: ixor
      // 347: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 34a: bipush 11
      // 34c: aaload
      // 34d: bipush 32
      // 34f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 352: ldc2_w 824334619885719132
      // 355: lxor
      // 356: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 359: invokestatic com/nnpg/aliceclient/access/b/oY.l (ZD)Ljava/lang/Boolean;
      // 35c: pop
      // 35d: goto 0f8
      // 360: nop
      // 361: pop
      // 362: aconst_null
      // 363: athrow
      // 364: nop
      // 365: ldc2_w -549706734
      // 368: l2i
      // 369: ldc_w -549706634
      // 36c: ixor
      // 36d: ldc_w -34321362
      // 370: i2l
      // 371: ldc_w -34321361
      // 374: i2l
      // 375: lxor
      // 376: l2i
      // 377: ldc_w -27103017
      // 37a: i2l
      // 37b: ldc_w -27103015
      // 37e: i2l
      // 37f: lxor
      // 380: l2i
      // 381: ldc_w -1886939457
      // 384: i2l
      // 385: ldc_w -1886939459
      // 388: i2l
      // 389: lxor
      // 38a: l2i
      // 38b: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 38e: bipush 5
      // 38f: aaload
      // 390: bipush 32
      // 392: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 395: ldc2_w 124357611509694250
      // 398: lxor
      // 399: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 39c: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 39f: bipush 1
      // 3a0: aaload
      // 3a1: bipush 32
      // 3a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3a6: ldc2_w -7655178778627253147
      // 3a9: lxor
      // 3aa: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3ad: invokestatic com/nnpg/aliceclient/access/b/dq.e (IIIIDD)I
      // 3b0: pop
      // 3b1: invokestatic com/nnpg/aliceclient/access/b/dn.d ()Ljava/lang/String;
      // 3b4: pop
      // 3b5: ldc2_w -188027150
      // 3b8: l2i
      // 3b9: ldc_w -1457023374
      // 3bc: ixor
      // 3bd: ldc2_w -1413611784
      // 3c0: l2i
      // 3c1: ldc_w -1407451359
      // 3c4: ixor
      // 3c5: isub
      // 3c6: ldc2_w 1350877869
      // 3c9: l2i
      // 3ca: ldc_w 331157568
      // 3cd: ixor
      // 3ce: iadd
      // 3cf: istore 10
      // 3d1: goto 1f4
      // 3d4: nop
      // 3d5: aconst_null
      // 3d6: athrow
      // 3d7: ldc2_w 445487668
      // 3da: l2i
      // 3db: ldc_w -668545916
      // 3de: ixor
      // 3df: istore 10
      // 3e1: iload 10
      // 3e3: ldc2_w -1398284207
      // 3e6: l2i
      // 3e7: ldc_w 1696187168
      // 3ea: ixor
      // 3eb: invokestatic com/nnpg/aliceclient/access/b/jL.a (II)I
      // 3ee: istore 10
      // 3f0: goto 130
      // 3f3: ldc_w 771600532
      // 3f6: i2l
      // 3f7: ldc_w 1383101155
      // 3fa: i2l
      // 3fb: lxor
      // 3fc: l2i
      // 3fd: istore 10
      // 3ff: iload 10
      // 401: ldc2_w 9581870
      // 404: l2i
      // 405: ldc_w 952331472
      // 408: ixor
      // 409: invokestatic com/nnpg/aliceclient/access/b/jL.b (II)I
      // 40c: istore 10
      // 40e: goto 130
      // 411: ldc2_w -608002330
      // 414: l2i
      // 415: ldc_w 622937859
      // 418: ixor
      // 419: ldc_w -1268411864
      // 41c: i2l
      // 41d: ldc_w -1268411867
      // 420: i2l
      // 421: lxor
      // 422: l2i
      // 423: idiv
      // 424: ldc_w -945550526
      // 427: i2l
      // 428: ldc_w 1678416222
      // 42b: i2l
      // 42c: lxor
      // 42d: l2i
      // 42e: ixor
      // 42f: ldc2_w -1752862595
      // 432: l2i
      // 433: ldc_w -613834946
      // 436: ixor
      // 437: invokestatic java/lang/Math.max (II)I
      // 43a: ldc_w -2092101628
      // 43d: i2l
      // 43e: ldc_w -2092101624
      // 441: i2l
      // 442: lxor
      // 443: l2i
      // 444: idiv
      // 445: ldc_w -1344055013
      // 448: i2l
      // 449: ldc_w 426302278
      // 44c: i2l
      // 44d: lxor
      // 44e: l2i
      // 44f: iadd
      // 450: istore 10
      // 452: goto 130
      // 455: ldc2_w 1784104466
      // 458: l2i
      // 459: ldc_w -1756489541
      // 45c: ixor
      // 45d: istore 10
      // 45f: iload 10
      // 461: ldc2_w 1168617633
      // 464: l2i
      // 465: ldc_w 791209210
      // 468: ixor
      // 469: invokestatic com/nnpg/aliceclient/access/b/jL.c (II)I
      // 46c: istore 10
      // 46e: goto 150
      // 471: ldc2_w -2031830994
      // 474: l2i
      // 475: ldc_w 499838819
      // 478: ixor
      // 479: ldc_w -1048413682
      // 47c: i2l
      // 47d: ldc_w 305636951
      // 480: i2l
      // 481: lxor
      // 482: l2i
      // 483: imul
      // 484: ldc_w 2060488412
      // 487: i2l
      // 488: ldc_w 1667074853
      // 48b: i2l
      // 48c: lxor
      // 48d: l2i
      // 48e: iadd
      // 48f: ldc2_w 1738008625
      // 492: l2i
      // 493: ldc_w -800936583
      // 496: ixor
      // 497: invokestatic java/lang/Math.max (II)I
      // 49a: ldc_w 680922247
      // 49d: i2l
      // 49e: ldc_w 1650930151
      // 4a1: i2l
      // 4a2: lxor
      // 4a3: l2i
      // 4a4: iadd
      // 4a5: istore 10
      // 4a7: goto 168
      // 4aa: ldc_w -639799175
      // 4ad: i2l
      // 4ae: ldc_w -1899182703
      // 4b1: i2l
      // 4b2: lxor
      // 4b3: l2i
      // 4b4: istore 10
      // 4b6: iload 10
      // 4b8: ldc2_w -411199451
      // 4bb: l2i
      // 4bc: ldc_w -1847975152
      // 4bf: ixor
      // 4c0: invokestatic com/nnpg/aliceclient/access/b/jL.d (II)I
      // 4c3: istore 10
      // 4c5: goto 168
      // 4c8: ldc2_w 347252405
      // 4cb: l2i
      // 4cc: ldc_w 1564920414
      // 4cf: ixor
      // 4d0: istore 10
      // 4d2: iload 10
      // 4d4: ldc_w 379099122
      // 4d7: i2l
      // 4d8: ldc_w -505833808
      // 4db: i2l
      // 4dc: lxor
      // 4dd: l2i
      // 4de: invokestatic com/nnpg/aliceclient/access/b/jL.e (II)I
      // 4e1: istore 10
      // 4e3: goto 168
      // 4e6: ldc2_w 1648153102
      // 4e9: l2i
      // 4ea: ldc_w 734576357
      // 4ed: ixor
      // 4ee: ldc_w -1536082692
      // 4f1: i2l
      // 4f2: ldc_w -1536082697
      // 4f5: i2l
      // 4f6: lxor
      // 4f7: l2i
      // 4f8: idiv
      // 4f9: ldc_w -2021515192
      // 4fc: i2l
      // 4fd: ldc_w 486476335
      // 500: i2l
      // 501: lxor
      // 502: l2i
      // 503: imul
      // 504: ldc_w 1218397626
      // 507: i2l
      // 508: ldc_w -1514927724
      // 50b: i2l
      // 50c: lxor
      // 50d: l2i
      // 50e: isub
      // 50f: ldc2_w 487144613
      // 512: l2i
      // 513: ldc_w -130623986
      // 516: ixor
      // 517: invokestatic java/lang/Math.max (II)I
      // 51a: ldc_w -1250503013
      // 51d: i2l
      // 51e: ldc_w 324623104
      // 521: i2l
      // 522: lxor
      // 523: l2i
      // 524: ixor
      // 525: istore 10
      // 527: goto 168
      // 52a: ldc2_w -1103136216
      // 52d: l2i
      // 52e: ldc_w 1189610465
      // 531: ixor
      // 532: istore 10
      // 534: iload 10
      // 536: ldc_w -311253180
      // 539: i2l
      // 53a: ldc_w 8746917
      // 53d: i2l
      // 53e: lxor
      // 53f: l2i
      // 540: invokestatic com/nnpg/aliceclient/access/b/jL.f (II)I
      // 543: istore 10
      // 545: goto 1a0
      // 548: ldc2_w -1233283628
      // 54b: l2i
      // 54c: ldc_w 1736719400
      // 54f: ixor
      // 550: ldc2_w -1937805822
      // 553: l2i
      // 554: ldc_w 924028517
      // 557: ixor
      // 558: ixor
      // 559: ldc2_w 950355216
      // 55c: l2i
      // 55d: ldc_w -1041416063
      // 560: ixor
      // 561: invokestatic java/lang/Math.max (II)I
      // 564: ldc2_w 1987631044
      // 567: l2i
      // 568: ldc_w 773329112
      // 56b: ixor
      // 56c: iadd
      // 56d: istore 10
      // 56f: goto 1b8
      // 572: ldc2_w 1102355557
      // 575: l2i
      // 576: ldc_w -1416548630
      // 579: ixor
      // 57a: ldc_w 1845337539
      // 57d: i2l
      // 57e: ldc_w -91682508
      // 581: i2l
      // 582: lxor
      // 583: l2i
      // 584: isub
      // 585: ldc_w -1537083747
      // 588: i2l
      // 589: ldc_w -915663678
      // 58c: i2l
      // 58d: lxor
      // 58e: l2i
      // 58f: invokestatic java/lang/Math.max (II)I
      // 592: ldc_w -1540591762
      // 595: i2l
      // 596: ldc_w 170511376
      // 599: i2l
      // 59a: lxor
      // 59b: l2i
      // 59c: invokestatic java/lang/Math.max (II)I
      // 59f: ldc2_w -920928729
      // 5a2: l2i
      // 5a3: ldc_w -1661759362
      // 5a6: ixor
      // 5a7: iadd
      // 5a8: istore 10
      // 5aa: goto 1b8
      // 5ad: ldc2_w 1087222357
      // 5b0: l2i
      // 5b1: ldc_w -1542087094
      // 5b4: ixor
      // 5b5: istore 10
      // 5b7: iload 10
      // 5b9: ldc_w 1349812289
      // 5bc: i2l
      // 5bd: ldc_w -2041164765
      // 5c0: i2l
      // 5c1: lxor
      // 5c2: l2i
      // 5c3: invokestatic com/nnpg/aliceclient/access/b/jL.g (II)I
      // 5c6: istore 10
      // 5c8: goto 1b8
      // 5cb: ldc_w 14034442
      // 5ce: i2l
      // 5cf: ldc_w 468232872
      // 5d2: i2l
      // 5d3: lxor
      // 5d4: l2i
      // 5d5: istore 10
      // 5d7: iload 10
      // 5d9: ldc2_w 524237024
      // 5dc: l2i
      // 5dd: ldc_w 1744934243
      // 5e0: ixor
      // 5e1: invokestatic com/nnpg/aliceclient/access/b/jL.h (II)I
      // 5e4: istore 10
      // 5e6: goto 1b8
      // 5e9: ldc_w 1024853795
      // 5ec: i2l
      // 5ed: ldc_w 1392252540
      // 5f0: i2l
      // 5f1: lxor
      // 5f2: l2i
      // 5f3: istore 10
      // 5f5: iload 10
      // 5f7: ldc_w 130055893
      // 5fa: i2l
      // 5fb: ldc_w 1750391268
      // 5fe: i2l
      // 5ff: lxor
      // 600: l2i
      // 601: invokestatic com/nnpg/aliceclient/access/b/jL.i (II)I
      // 604: istore 10
      // 606: goto 20c
      // 609: ldc2_w 2125876099
      // 60c: l2i
      // 60d: ldc_w -346939755
      // 610: ixor
      // 611: ldc_w -824368569
      // 614: i2l
      // 615: ldc_w 1976611621
      // 618: i2l
      // 619: lxor
      // 61a: l2i
      // 61b: isub
      // 61c: ldc_w 283898414
      // 61f: i2l
      // 620: ldc_w -1509718189
      // 623: i2l
      // 624: lxor
      // 625: l2i
      // 626: isub
      // 627: istore 10
      // 629: goto 188
      // 62c: ldc_w -1708781642
      // 62f: i2l
      // 630: ldc_w 1476462857
      // 633: i2l
      // 634: lxor
      // 635: l2i
      // 636: ldc2_w -1963370101
      // 639: l2i
      // 63a: ldc_w 1025363488
      // 63d: ixor
      // 63e: invokestatic java/lang/Math.max (II)I
      // 641: ldc_w -1164555850
      // 644: i2l
      // 645: ldc_w -602468008
      // 648: i2l
      // 649: lxor
      // 64a: l2i
      // 64b: invokestatic java/lang/Math.max (II)I
      // 64e: ldc2_w 411636225
      // 651: l2i
      // 652: ldc_w 48057253
      // 655: ixor
      // 656: isub
      // 657: ldc2_w 1858592021
      // 65a: l2i
      // 65b: ldc_w -282212722
      // 65e: ixor
      // 65f: iadd
      // 660: istore 10
      // 662: goto 1dc
      // 665: ldc2_w -1915883887
      // 668: l2i
      // 669: ldc_w -991504318
      // 66c: ixor
      // 66d: istore 10
      // 66f: iload 10
      // 671: ldc_w -53602106
      // 674: i2l
      // 675: ldc_w 1390973451
      // 678: i2l
      // 679: lxor
      // 67a: l2i
      // 67b: invokestatic com/nnpg/aliceclient/access/b/jL.j (II)I
      // 67e: istore 10
      // 680: goto 1f4
      // try (56 -> 62): 684 java/lang/Throwable
      // try (84 -> 108): 704 java/lang/RuntimeException
      // try (84 -> 108): 704 java/lang/Error
      // try (25 -> 40): 734 null
      // try (41 -> 119): 734 null
      // try (120 -> 124): 734 null
   }

   private CompletionStage<Boolean> a(long var1, long var3) {
      CompletableFuture var5 = new CompletableFuture();
      this.f.execute(() -> {
         try {
            boolean var6 = this.b(var1, var3);
            if (!var6) {
               this.d(var1, var3);
            }

            var5.complete(var6);
         } catch (RuntimeException | Error var8) {
            var5.completeExceptionally(var8);
            if (var8 instanceof Error var7 && !(var7 instanceof LinkageError)) {
               throw var7;
            }
         }
      });
      return var5;
   }

   private boolean b(long param1, long param3) {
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
      // 000: ldc_w -1560211963
      // 003: i2l
      // 004: ldc_w -784632368
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -1831947478
      // 00d: l2i
      // 00e: ldc_w 444217689
      // 011: ixor
      // 012: iadd
      // 013: ldc2_w -241017297
      // 016: l2i
      // 017: ldc_w -2075608782
      // 01a: ixor
      // 01b: iadd
      // 01c: ldc_w 76352222
      // 01f: i2l
      // 020: ldc_w -546588918
      // 023: i2l
      // 024: lxor
      // 025: l2i
      // 026: iadd
      // 027: ldc_w 917095357
      // 02a: i2l
      // 02b: ldc_w -570553316
      // 02e: i2l
      // 02f: lxor
      // 030: l2i
      // 031: ixor
      // 032: istore 16
      // 034: goto 2d6
      // 037: aload 0
      // 038: lload 1
      // 039: invokevirtual com/nnpg/aliceclient/access/b/oQ.f (J)Z
      // 03c: ifne 65c
      // 03f: goto 678
      // 042: bipush 0
      // 043: ireturn
      // 044: aload 0
      // 045: getfield com/nnpg/aliceclient/access/b/oQ.d Lcom/nnpg/aliceclient/access/b/nO;
      // 048: invokevirtual com/nnpg/aliceclient/access/b/nO.j ()Lcom/nnpg/aliceclient/access/payload/PayloadEntrypoint;
      // 04b: astore 5
      // 04d: aload 5
      // 04f: ifnonnull 6ab
      // 052: goto 6d4
      // 055: ldc_w 1841974221
      // 058: i2l
      // 059: ldc_w 1841974221
      // 05c: i2l
      // 05d: lxor
      // 05e: l2i
      // 05f: ireturn
      // 060: aload 5
      // 062: invokeinterface com/nnpg/aliceclient/access/payload/PayloadEntrypoint.createModules ()Ljava/util/List; 1
      // 067: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 06a: astore 6
      // 06c: aload 6
      // 06e: invokeinterface java/util/List.isEmpty ()Z 1
      // 073: ifeq 6f2
      // 076: goto 710
      // 079: new java/lang/IllegalStateException
      // 07c: dup
      // 07d: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 080: bipush 34
      // 082: aaload
      // 083: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 086: athrow
      // 087: aload 0
      // 088: getfield com/nnpg/aliceclient/access/b/oQ.g Ljava/util/function/Supplier;
      // 08b: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 090: checkcast com/nnpg/aliceclient/core/module/Modules
      // 093: astore 7
      // 095: new java/util/HashSet
      // 098: dup
      // 099: invokespecial java/util/HashSet.<init> ()V
      // 09c: astore 8
      // 09e: new java/util/HashSet
      // 0a1: dup
      // 0a2: invokespecial java/util/HashSet.<init> ()V
      // 0a5: astore 9
      // 0a7: aload 6
      // 0a9: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ae: astore 10
      // 0b0: goto 740
      // 0b3: aload 10
      // 0b5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ba: ifeq 75c
      // 0bd: goto 77c
      // 0c0: aload 10
      // 0c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c7: checkcast com/nnpg/aliceclient/core/module/Module
      // 0ca: astore 11
      // 0cc: aload 11
      // 0ce: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0d1: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 0d4: aload 5
      // 0d6: invokeinterface com/nnpg/aliceclient/access/payload/PayloadEntrypoint.getClass ()Ljava/lang/Class; 1
      // 0db: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 0de: if_acmpeq 795
      // 0e1: goto 7b5
      // 0e4: new java/lang/IllegalStateException
      // 0e7: dup
      // 0e8: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 0eb: bipush 33
      // 0ed: aaload
      // 0ee: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0f1: athrow
      // 0f2: aload 8
      // 0f4: aload 11
      // 0f6: getfield com/nnpg/aliceclient/core/module/Module.name Ljava/lang/String;
      // 0f9: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 0fc: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0ff: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 102: ifeq 7d3
      // 105: goto 801
      // 108: aload 9
      // 10a: aload 11
      // 10c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 10f: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 112: ifne 83f
      // 115: goto 85f
      // 118: new java/lang/IllegalStateException
      // 11b: dup
      // 11c: new java/lang/StringBuilder
      // 11f: dup
      // 120: invokespecial java/lang/StringBuilder.<init> ()V
      // 123: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 126: bipush 38
      // 128: aaload
      // 129: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12c: aload 11
      // 12e: getfield com/nnpg/aliceclient/core/module/Module.name Ljava/lang/String;
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 137: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 13a: athrow
      // 13b: aload 7
      // 13d: aload 11
      // 13f: getfield com/nnpg/aliceclient/core/module/Module.name Ljava/lang/String;
      // 142: invokevirtual com/nnpg/aliceclient/core/module/Modules.get (Ljava/lang/String;)Lcom/nnpg/aliceclient/core/module/Module;
      // 145: astore 12
      // 147: aload 12
      // 149: ifnull 87d
      // 14c: goto 8bd
      // 14f: aload 0
      // 150: getfield com/nnpg/aliceclient/access/b/oQ.j Ljava/util/List;
      // 153: aload 12
      // 155: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 15a: ifne 8fd
      // 15d: goto 91b
      // 160: new java/lang/IllegalStateException
      // 163: dup
      // 164: new java/lang/StringBuilder
      // 167: dup
      // 168: invokespecial java/lang/StringBuilder.<init> ()V
      // 16b: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 16e: bipush 39
      // 170: aaload
      // 171: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 174: aload 11
      // 176: getfield com/nnpg/aliceclient/core/module/Module.name Ljava/lang/String;
      // 179: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 17f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 182: athrow
      // 183: aload 7
      // 185: aload 11
      // 187: getfield com/nnpg/aliceclient/core/module/Module.category Lcom/nnpg/aliceclient/core/module/Category;
      // 18a: invokevirtual com/nnpg/aliceclient/core/module/Modules.isRegistered (Lcom/nnpg/aliceclient/core/module/Category;)Z
      // 18d: ifne 958
      // 190: goto 978
      // 193: new java/lang/IllegalStateException
      // 196: dup
      // 197: new java/lang/StringBuilder
      // 19a: dup
      // 19b: invokespecial java/lang/StringBuilder.<init> ()V
      // 19e: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 1a1: bipush 36
      // 1a3: aaload
      // 1a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a7: aload 11
      // 1a9: getfield com/nnpg/aliceclient/core/module/Module.name Ljava/lang/String;
      // 1ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1af: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1b2: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 1b5: athrow
      // 1b6: goto 9b4
      // 1b9: aload 0
      // 1ba: lload 1
      // 1bb: invokevirtual com/nnpg/aliceclient/access/b/oQ.f (J)Z
      // 1be: ifne 9e2
      // 1c1: goto a12
      // 1c4: ldc_w -1976546535
      // 1c7: i2l
      // 1c8: ldc_w -1976546535
      // 1cb: i2l
      // 1cc: lxor
      // 1cd: l2i
      // 1ce: ireturn
      // 1cf: aload 0
      // 1d0: invokevirtual com/nnpg/aliceclient/access/b/oQ.g ()V
      // 1d3: new java/util/ArrayList
      // 1d6: dup
      // 1d7: invokespecial java/util/ArrayList.<init> ()V
      // 1da: astore 10
      // 1dc: goto a32
      // 1df: aload 6
      // 1e1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1e6: astore 11
      // 1e8: goto a57
      // 1eb: aload 11
      // 1ed: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f2: ifeq a9d
      // 1f5: goto abd
      // 1f8: aload 11
      // 1fa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ff: checkcast com/nnpg/aliceclient/core/module/Module
      // 202: astore 12
      // 204: aload 10
      // 206: aload 12
      // 208: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 20b: pop
      // 20c: aload 7
      // 20e: aload 12
      // 210: invokevirtual com/nnpg/aliceclient/core/module/Modules.addDelivered (Lcom/nnpg/aliceclient/core/module/Module;)V
      // 213: goto adb
      // 216: goto b1f
      // 219: astore 11
      // 21b: aload 10
      // 21d: invokevirtual java/util/ArrayList.size ()I
      // 220: ldc_w -1982417448
      // 223: i2l
      // 224: ldc_w -1982417447
      // 227: i2l
      // 228: lxor
      // 229: l2i
      // 22a: isub
      // 22b: istore 12
      // 22d: goto b3d
      // 230: iload 12
      // 232: iflt b71
      // 235: goto baa
      // 238: aload 7
      // 23a: aload 10
      // 23c: iload 12
      // 23e: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 241: checkcast com/nnpg/aliceclient/core/module/Module
      // 244: ldc_w -2079276022
      // 247: i2l
      // 248: ldc_w -2079276022
      // 24b: i2l
      // 24c: lxor
      // 24d: l2i
      // 24e: invokevirtual com/nnpg/aliceclient/core/module/Modules.removeDelivered (Lcom/nnpg/aliceclient/core/module/Module;Z)V
      // 251: goto bcd
      // 254: goto bf0
      // 257: astore 13
      // 259: aload 13
      // 25b: aload 11
      // 25d: if_acmpeq c10
      // 260: goto c2e
      // 263: aload 11
      // 265: aload 13
      // 267: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 26a: goto c4c
      // 26d: goto c6a
      // 270: astore 14
      // 272: goto c98
      // 275: iinc 12 -1
      // 278: goto cb8
      // 27b: aload 11
      // 27d: athrow
      // 27e: aload 0
      // 27f: aload 6
      // 281: putfield com/nnpg/aliceclient/access/b/oQ.j Ljava/util/List;
      // 284: aload 0
      // 285: lload 1
      // 286: putfield com/nnpg/aliceclient/access/b/oQ.k J
      // 289: aload 0
      // 28a: dup
      // 28b: astore 11
      // 28d: monitorenter
      // 28e: goto cd8
      // 291: aload 0
      // 292: lload 1
      // 293: invokevirtual com/nnpg/aliceclient/access/b/oQ.f (J)Z
      // 296: ifeq cf8
      // 299: goto d2d
      // 29c: aload 0
      // 29d: lload 3
      // 29e: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.s (J)V, ()V ]
      // 2a3: invokestatic com/nnpg/aliceclient/access/b/oQ.e (Ljava/lang/Runnable;)V
      // 2a6: ldc2_w -1460620196
      // 2a9: l2i
      // 2aa: ldc_w -1460620195
      // 2ad: ixor
      // 2ae: aload 11
      // 2b0: monitorexit
      // 2b1: goto d6f
      // 2b4: ireturn
      // 2b5: aload 11
      // 2b7: monitorexit
      // 2b8: goto d8d
      // 2bb: goto dab
      // 2be: astore 15
      // 2c0: aload 11
      // 2c2: monitorexit
      // 2c3: goto dc4
      // 2c6: aload 15
      // 2c8: athrow
      // 2c9: aload 0
      // 2ca: invokevirtual com/nnpg/aliceclient/access/b/oQ.g ()V
      // 2cd: ldc2_w -467540411
      // 2d0: l2i
      // 2d1: ldc_w -467540411
      // 2d4: ixor
      // 2d5: ireturn
      // 2d6: iload 16
      // 2d8: tableswitch -673 -1483250539 -1483250536 520 -662 -660 -673
      // 2f8: iload 16
      // 2fa: tableswitch -677 -681838729 -681838727 557 -666 -677
      // 314: iload 16
      // 316: tableswitch -669 1820031194 1820031196 -669 563 -655
      // 330: iload 16
      // 332: tableswitch -639 29534475 29534480 -639 -366 573 -355 -626 -377
      // 358: iload 16
      // 35a: tableswitch -630 -81536874 -81536869 -616 -630 536 -578 -543 -594
      // 380: iload 16
      // 382: tableswitch -563 -1056790498 -1056790493 -563 -460 -495 -546 -511 514
      // 3a8: iload 16
      // 3aa: tableswitch -459 -298979646 -298979645 477 -459
      // 3c0: iload 16
      // 3c2: tableswitch -471 -1574169883 -1574169879 -428 357 -324 -471 -458
      // 3e4: iload 16
      // 3e6: tableswitch -461 -2143127436 -2143127435 420 -461
      // 3fc: iload 16
      // 3fe: tableswitch -462 -1296745639 -1296745634 -462 -426 -454 -393 400 -387
      // 424: iload 16
      // 426: tableswitch -463 1697501305 1697501306 -463 356
      // 43c: iload 16
      // 43e: tableswitch -475 -1470694107 -1470694105 -465 -475 391
      // 458: iload 16
      // 45a: tableswitch -490 1744031023 1744031024 -490 428
      // 470: iload 16
      // 472: tableswitch -481 -983245412 -983245407 -445 -470 -425 416 -439 -481
      // 498: iload 16
      // 49a: tableswitch -486 -97338930 -97338929 -486 379
      // 4b0: iload 16
      // 4b2: tableswitch -500 1047389134 1047389135 358 -500
      // 4c8: iload 16
      // 4ca: tableswitch -516 -55804422 -55804421 -516 328
      // 4e0: nop
      // 4e1: ldc2_w 1791836423
      // 4e4: l2i
      // 4e5: ldc_w 709705991
      // 4e8: ixor
      // 4e9: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 4ec: ldc_w -0.5
      // 4ef: invokestatic com/nnpg/aliceclient/access/b/sk.q (FF)F
      // 4f2: pop
      // 4f3: ldc_w -1475320819
      // 4f6: i2l
      // 4f7: ldc_w -1475320817
      // 4fa: i2l
      // 4fb: lxor
      // 4fc: l2i
      // 4fd: ldc_w 1157891964
      // 500: i2l
      // 501: ldc_w 1157891960
      // 504: i2l
      // 505: lxor
      // 506: l2i
      // 507: invokestatic com/nnpg/aliceclient/access/b/ey.g (II)I
      // 50a: pop
      // 50b: ldc_w 1363609093
      // 50e: i2l
      // 50f: ldc_w 1786302828
      // 512: i2l
      // 513: lxor
      // 514: l2i
      // 515: ldc2_w -1652392431
      // 518: l2i
      // 519: ldc_w -330846982
      // 51c: ixor
      // 51d: ixor
      // 51e: ldc_w 1041782533
      // 521: iadd
      // 522: istore 16
      // 524: goto 2d6
      // 527: invokestatic com/nnpg/aliceclient/access/b/jM.values ()[Lcom/nnpg/aliceclient/access/b/jM;
      // 52a: pop
      // 52b: invokestatic com/nnpg/aliceclient/access/b/aJ.a ()Z
      // 52e: pop
      // 52f: ldc2_w 1322086263
      // 532: l2i
      // 533: ldc_w 267218807
      // 536: ixor
      // 537: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 53a: ldc2_w -772753064
      // 53d: l2i
      // 53e: ldc_w -286213800
      // 541: ixor
      // 542: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 545: invokestatic com/nnpg/aliceclient/access/b/gt.r (FF)Z
      // 548: ireturn
      // 549: nop
      // 54a: invokestatic com/nnpg/aliceclient/access/b/cW.values ()[Lcom/nnpg/aliceclient/access/b/cW;
      // 54d: pop
      // 54e: ldc2_w 1568377453
      // 551: l2i
      // 552: ldc_w -561552440
      // 555: ixor
      // 556: ldc2_w -556875551
      // 559: l2i
      // 55a: ldc_w -118400873
      // 55d: ixor
      // 55e: isub
      // 55f: ldc_w 857407370
      // 562: i2l
      // 563: ldc_w -220840502
      // 566: i2l
      // 567: lxor
      // 568: l2i
      // 569: iadd
      // 56a: istore 16
      // 56c: goto 314
      // 56f: nop
      // 570: aconst_null
      // 571: athrow
      // 572: invokestatic com/nnpg/aliceclient/access/b/uL.a ()Z
      // 575: pop
      // 576: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.releaseCleanExternalInventoryEpoch ()V
      // 579: ldc_w -746069426
      // 57c: i2l
      // 57d: ldc_w -746069425
      // 580: i2l
      // 581: lxor
      // 582: l2i
      // 583: ireturn
      // 584: nop
      // 585: aconst_null
      // 586: athrow
      // 587: nop
      // 588: aconst_null
      // 589: athrow
      // 58a: nop
      // 58b: pop
      // 58c: aconst_null
      // 58d: athrow
      // 58e: nop
      // 58f: ldc_w 1697798951
      // 592: i2l
      // 593: ldc_w 1697798957
      // 596: i2l
      // 597: lxor
      // 598: l2i
      // 599: ldc_w -853328534
      // 59c: i2l
      // 59d: ldc_w -853328533
      // 5a0: i2l
      // 5a1: lxor
      // 5a2: l2i
      // 5a3: invokestatic com/nnpg/aliceclient/access/b/gT.k (II)[I
      // 5a6: pop
      // 5a7: ldc_w 367264439
      // 5aa: i2l
      // 5ab: ldc_w -2146038941
      // 5ae: i2l
      // 5af: lxor
      // 5b0: l2i
      // 5b1: ldc_w -1054332537
      // 5b4: imul
      // 5b5: ldc_w -1687414813
      // 5b8: i2l
      // 5b9: ldc_w 175073731
      // 5bc: i2l
      // 5bd: lxor
      // 5be: l2i
      // 5bf: ixor
      // 5c0: istore 16
      // 5c2: goto 3fc
      // 5c5: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 5c8: bipush 37
      // 5ca: aaload
      // 5cb: bipush 32
      // 5cd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 5d0: ldc2_w 7623663657989580398
      // 5d3: lxor
      // 5d4: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 5d7: bipush 35
      // 5d9: aaload
      // 5da: bipush 32
      // 5dc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 5df: ldc2_w 481968009967994896
      // 5e2: lxor
      // 5e3: ldc2_w 920988421
      // 5e6: l2i
      // 5e7: ldc_w 920988420
      // 5ea: ixor
      // 5eb: invokestatic com/nnpg/aliceclient/access/b/nq.m (JJI)J
      // 5ee: pop2
      // 5ef: ldc_w 1127652588
      // 5f2: i2l
      // 5f3: ldc_w 1127652584
      // 5f6: i2l
      // 5f7: lxor
      // 5f8: l2i
      // 5f9: invokestatic com/nnpg/aliceclient/access/b/aq.g (I)[I
      // 5fc: pop
      // 5fd: ldc2_w 1239181478
      // 600: l2i
      // 601: ldc_w 1239181478
      // 604: ixor
      // 605: ireturn
      // 606: pop
      // 607: ldc_w -1723373369
      // 60a: i2l
      // 60b: ldc_w -1723373369
      // 60e: i2l
      // 60f: lxor
      // 610: l2i
      // 611: ireturn
      // 612: nop
      // 613: aconst_null
      // 614: athrow
      // 615: pop
      // 616: bipush 0
      // 617: ireturn
      // 618: nop
      // 619: invokestatic com/nnpg/aliceclient/access/b/nd.a ()Z
      // 61c: pop
      // 61d: ldc_w -893110487
      // 620: i2l
      // 621: ldc_w -737843885
      // 624: i2l
      // 625: lxor
      // 626: l2i
      // 627: ldc_w -1327206269
      // 62a: i2l
      // 62b: ldc_w -1301602496
      // 62e: i2l
      // 62f: lxor
      // 630: l2i
      // 631: iadd
      // 632: ldc_w -1489679217
      // 635: imul
      // 636: ldc_w 1770527086
      // 639: i2l
      // 63a: ldc_w 1246184040
      // 63d: i2l
      // 63e: lxor
      // 63f: l2i
      // 640: ixor
      // 641: ldc2_w 764111580
      // 644: l2i
      // 645: ldc_w -1731552449
      // 648: ixor
      // 649: invokestatic java/lang/Math.max (II)I
      // 64c: ldc_w -2093105646
      // 64f: i2l
      // 650: ldc_w -1056721724
      // 653: i2l
      // 654: lxor
      // 655: l2i
      // 656: iadd
      // 657: istore 16
      // 659: goto 4b0
      // 65c: ldc2_w -879245017
      // 65f: l2i
      // 660: ldc_w 1540928923
      // 663: ixor
      // 664: istore 16
      // 666: iload 16
      // 668: ldc2_w -1345003080
      // 66b: l2i
      // 66c: ldc_w 686838614
      // 66f: ixor
      // 670: invokestatic com/nnpg/aliceclient/access/b/jL.T (II)I
      // 673: istore 16
      // 675: goto 2d6
      // 678: ldc2_w 919279936
      // 67b: l2i
      // 67c: ldc_w 1515743711
      // 67f: ixor
      // 680: ldc2_w 1683321457
      // 683: l2i
      // 684: ldc_w -114097283
      // 687: ixor
      // 688: isub
      // 689: ldc2_w -437839779
      // 68c: l2i
      // 68d: ldc_w -238917518
      // 690: ixor
      // 691: iadd
      // 692: ldc_w -1602154531
      // 695: i2l
      // 696: ldc_w -1602154539
      // 699: i2l
      // 69a: lxor
      // 69b: l2i
      // 69c: idiv
      // 69d: ldc2_w 1796279760
      // 6a0: l2i
      // 6a1: ldc_w -1069802675
      // 6a4: ixor
      // 6a5: iadd
      // 6a6: istore 16
      // 6a8: goto 2d6
      // 6ab: ldc_w 1526098271
      // 6ae: i2l
      // 6af: ldc_w 613744936
      // 6b2: i2l
      // 6b3: lxor
      // 6b4: l2i
      // 6b5: ldc_w -1637425303
      // 6b8: imul
      // 6b9: ldc_w 1583318006
      // 6bc: i2l
      // 6bd: ldc_w 370884707
      // 6c0: i2l
      // 6c1: lxor
      // 6c2: l2i
      // 6c3: ixor
      // 6c4: ldc_w 1880513648
      // 6c7: i2l
      // 6c8: ldc_w -2129062254
      // 6cb: i2l
      // 6cc: lxor
      // 6cd: l2i
      // 6ce: isub
      // 6cf: istore 16
      // 6d1: goto 2f8
      // 6d4: ldc2_w 579396251
      // 6d7: l2i
      // 6d8: ldc_w -1549682709
      // 6db: ixor
      // 6dc: istore 16
      // 6de: iload 16
      // 6e0: ldc_w -282452162
      // 6e3: i2l
      // 6e4: ldc_w -1611426877
      // 6e7: i2l
      // 6e8: lxor
      // 6e9: l2i
      // 6ea: invokestatic com/nnpg/aliceclient/access/b/jL.U (II)I
      // 6ed: istore 16
      // 6ef: goto 2f8
      // 6f2: ldc2_w 14399965
      // 6f5: l2i
      // 6f6: ldc_w 436859334
      // 6f9: ixor
      // 6fa: istore 16
      // 6fc: iload 16
      // 6fe: ldc_w -1836118716
      // 701: i2l
      // 702: ldc_w -1004510208
      // 705: i2l
      // 706: lxor
      // 707: l2i
      // 708: invokestatic com/nnpg/aliceclient/access/b/jL.V (II)I
      // 70b: istore 16
      // 70d: goto 314
      // 710: ldc_w -1243653535
      // 713: i2l
      // 714: ldc_w -624730483
      // 717: i2l
      // 718: lxor
      // 719: l2i
      // 71a: ldc_w 1437506340
      // 71d: i2l
      // 71e: ldc_w 17758639
      // 721: i2l
      // 722: lxor
      // 723: l2i
      // 724: imul
      // 725: ldc_w 1765886685
      // 728: isub
      // 729: ldc2_w -1194424212
      // 72c: l2i
      // 72d: ldc_w 1661436257
      // 730: ixor
      // 731: imul
      // 732: ldc2_w 362822446
      // 735: l2i
      // 736: ldc_w -23374353
      // 739: ixor
      // 73a: isub
      // 73b: istore 16
      // 73d: goto 314
      // 740: ldc2_w 46495587
      // 743: l2i
      // 744: ldc_w -1851316808
      // 747: ixor
      // 748: istore 16
      // 74a: iload 16
      // 74c: ldc2_w 458351627
      // 74f: l2i
      // 750: ldc_w 1566368142
      // 753: ixor
      // 754: invokestatic com/nnpg/aliceclient/access/b/jL.W (II)I
      // 757: istore 16
      // 759: goto 330
      // 75c: ldc_w -1627789824
      // 75f: i2l
      // 760: ldc_w 1545511650
      // 763: i2l
      // 764: lxor
      // 765: l2i
      // 766: istore 16
      // 768: iload 16
      // 76a: ldc_w 513925506
      // 76d: i2l
      // 76e: ldc_w -1479948623
      // 771: i2l
      // 772: lxor
      // 773: l2i
      // 774: invokestatic com/nnpg/aliceclient/access/b/jL.X (II)I
      // 777: istore 16
      // 779: goto 330
      // 77c: ldc_w 597935528
      // 77f: istore 16
      // 781: iload 16
      // 783: ldc_w -1932701703
      // 786: i2l
      // 787: ldc_w 2101515879
      // 78a: i2l
      // 78b: lxor
      // 78c: l2i
      // 78d: invokestatic com/nnpg/aliceclient/access/b/jL.Y (II)I
      // 790: istore 16
      // 792: goto 330
      // 795: ldc_w 570192208
      // 798: i2l
      // 799: ldc_w -1455480695
      // 79c: i2l
      // 79d: lxor
      // 79e: l2i
      // 79f: istore 16
      // 7a1: iload 16
      // 7a3: ldc_w 1772241743
      // 7a6: i2l
      // 7a7: ldc_w -670920475
      // 7aa: i2l
      // 7ab: lxor
      // 7ac: l2i
      // 7ad: invokestatic com/nnpg/aliceclient/access/b/jL.Z (II)I
      // 7b0: istore 16
      // 7b2: goto 358
      // 7b5: ldc2_w -1914427545
      // 7b8: l2i
      // 7b9: ldc_w -1567836826
      // 7bc: ixor
      // 7bd: istore 16
      // 7bf: iload 16
      // 7c1: ldc_w -908741898
      // 7c4: i2l
      // 7c5: ldc_w 704055183
      // 7c8: i2l
      // 7c9: lxor
      // 7ca: l2i
      // 7cb: invokestatic com/nnpg/aliceclient/access/b/jL.aa (II)I
      // 7ce: istore 16
      // 7d0: goto 358
      // 7d3: ldc2_w -2099256365
      // 7d6: l2i
      // 7d7: ldc_w 935511562
      // 7da: ixor
      // 7db: ldc2_w 2056003863
      // 7de: l2i
      // 7df: ldc_w 776175203
      // 7e2: ixor
      // 7e3: iadd
      // 7e4: ldc_w 1784617676
      // 7e7: ixor
      // 7e8: bipush 5
      // 7e9: idiv
      // 7ea: ldc2_w 1742700968
      // 7ed: l2i
      // 7ee: ldc_w 21270162
      // 7f1: ixor
      // 7f2: ixor
      // 7f3: ldc2_w -499188482
      // 7f6: l2i
      // 7f7: ldc_w 1819710173
      // 7fa: ixor
      // 7fb: ixor
      // 7fc: istore 16
      // 7fe: goto 358
      // 801: ldc2_w 1408340900
      // 804: l2i
      // 805: ldc_w 1376006001
      // 808: ixor
      // 809: ldc_w 232535656
      // 80c: i2l
      // 80d: ldc_w 1146598017
      // 810: i2l
      // 811: lxor
      // 812: l2i
      // 813: iadd
      // 814: ldc_w -1240417749
      // 817: i2l
      // 818: ldc_w 1620602133
      // 81b: i2l
      // 81c: lxor
      // 81d: l2i
      // 81e: isub
      // 81f: ldc2_w 752240874
      // 822: l2i
      // 823: ldc_w 1934903308
      // 826: ixor
      // 827: iadd
      // 828: ldc2_w -1400428944
      // 82b: l2i
      // 82c: ldc_w -1341850130
      // 82f: ixor
      // 830: ixor
      // 831: ldc2_w 612779796
      // 834: l2i
      // 835: ldc_w 391917431
      // 838: ixor
      // 839: ixor
      // 83a: istore 16
      // 83c: goto 358
      // 83f: ldc_w -1678135144
      // 842: i2l
      // 843: ldc_w 1744932933
      // 846: i2l
      // 847: lxor
      // 848: l2i
      // 849: istore 16
      // 84b: iload 16
      // 84d: ldc_w 930148075
      // 850: i2l
      // 851: ldc_w -898733448
      // 854: i2l
      // 855: lxor
      // 856: l2i
      // 857: invokestatic com/nnpg/aliceclient/access/b/jL.ab (II)I
      // 85a: istore 16
      // 85c: goto 358
      // 85f: ldc_w -477487702
      // 862: i2l
      // 863: ldc_w 1452750963
      // 866: i2l
      // 867: lxor
      // 868: l2i
      // 869: istore 16
      // 86b: iload 16
      // 86d: ldc2_w -1667497481
      // 870: l2i
      // 871: ldc_w 46938549
      // 874: ixor
      // 875: invokestatic com/nnpg/aliceclient/access/b/jL.ac (II)I
      // 878: istore 16
      // 87a: goto 358
      // 87d: ldc_w 1379178991
      // 880: i2l
      // 881: ldc_w 1613140306
      // 884: i2l
      // 885: lxor
      // 886: l2i
      // 887: ldc_w 196782831
      // 88a: i2l
      // 88b: ldc_w 196782821
      // 88e: i2l
      // 88f: lxor
      // 890: l2i
      // 891: idiv
      // 892: ldc2_w -1037702871
      // 895: l2i
      // 896: ldc_w -1037702869
      // 899: ixor
      // 89a: idiv
      // 89b: ldc2_w 1496697869
      // 89e: l2i
      // 89f: ldc_w -147773990
      // 8a2: ixor
      // 8a3: isub
      // 8a4: ldc2_w 1683742696
      // 8a7: l2i
      // 8a8: ldc_w 2119728505
      // 8ab: ixor
      // 8ac: iadd
      // 8ad: ldc_w -1064335443
      // 8b0: i2l
      // 8b1: ldc_w 1878175775
      // 8b4: i2l
      // 8b5: lxor
      // 8b6: l2i
      // 8b7: ixor
      // 8b8: istore 16
      // 8ba: goto 380
      // 8bd: ldc_w -2025250806
      // 8c0: i2l
      // 8c1: ldc_w -108558030
      // 8c4: i2l
      // 8c5: lxor
      // 8c6: l2i
      // 8c7: ldc_w 433173424
      // 8ca: i2l
      // 8cb: ldc_w 794811983
      // 8ce: i2l
      // 8cf: lxor
      // 8d0: l2i
      // 8d1: ixor
      // 8d2: ldc2_w -276593268
      // 8d5: l2i
      // 8d6: ldc_w -276593266
      // 8d9: ixor
      // 8da: idiv
      // 8db: ldc2_w 1936323691
      // 8de: l2i
      // 8df: ldc_w -1959639916
      // 8e2: ixor
      // 8e3: iadd
      // 8e4: ldc2_w -1808969360
      // 8e7: l2i
      // 8e8: ldc_w 1061818542
      // 8eb: ixor
      // 8ec: invokestatic java/lang/Math.max (II)I
      // 8ef: ldc2_w -130449401
      // 8f2: l2i
      // 8f3: ldc_w 1556026555
      // 8f6: ixor
      // 8f7: iadd
      // 8f8: istore 16
      // 8fa: goto 380
      // 8fd: ldc_w 135833583
      // 900: i2l
      // 901: ldc_w 973778770
      // 904: i2l
      // 905: lxor
      // 906: l2i
      // 907: istore 16
      // 909: iload 16
      // 90b: ldc2_w -635934268
      // 90e: l2i
      // 90f: ldc_w -1838845327
      // 912: ixor
      // 913: invokestatic com/nnpg/aliceclient/access/b/jL.ad (II)I
      // 916: istore 16
      // 918: goto 380
      // 91b: ldc_w -1362879098
      // 91e: ldc_w -1633940527
      // 921: i2l
      // 922: ldc_w 2028492369
      // 925: i2l
      // 926: lxor
      // 927: l2i
      // 928: isub
      // 929: ldc2_w -561519484
      // 92c: l2i
      // 92d: ldc_w 887911035
      // 930: ixor
      // 931: imul
      // 932: ldc_w 1811995445
      // 935: i2l
      // 936: ldc_w -587543484
      // 939: i2l
      // 93a: lxor
      // 93b: l2i
      // 93c: ixor
      // 93d: ldc_w 1595999774
      // 940: i2l
      // 941: ldc_w 1595999762
      // 944: i2l
      // 945: lxor
      // 946: l2i
      // 947: idiv
      // 948: ldc_w 558265146
      // 94b: i2l
      // 94c: ldc_w 421058897
      // 94f: i2l
      // 950: lxor
      // 951: l2i
      // 952: isub
      // 953: istore 16
      // 955: goto 380
      // 958: ldc_w -48131247
      // 95b: i2l
      // 95c: ldc_w -900376903
      // 95f: i2l
      // 960: lxor
      // 961: l2i
      // 962: istore 16
      // 964: iload 16
      // 966: ldc_w -1372744108
      // 969: i2l
      // 96a: ldc_w 1380828702
      // 96d: i2l
      // 96e: lxor
      // 96f: l2i
      // 970: invokestatic com/nnpg/aliceclient/access/b/jL.ae (II)I
      // 973: istore 16
      // 975: goto 380
      // 978: ldc_w -743881243
      // 97b: i2l
      // 97c: ldc_w 486574059
      // 97f: i2l
      // 980: lxor
      // 981: l2i
      // 982: bipush 8
      // 984: idiv
      // 985: ldc2_w -2016806223
      // 988: l2i
      // 989: ldc_w -948303080
      // 98c: ixor
      // 98d: iadd
      // 98e: ldc2_w -1069252906
      // 991: l2i
      // 992: ldc_w -1069252899
      // 995: ixor
      // 996: idiv
      // 997: ldc_w -207770343
      // 99a: i2l
      // 99b: ldc_w -1052166878
      // 99e: i2l
      // 99f: lxor
      // 9a0: l2i
      // 9a1: invokestatic java/lang/Math.max (II)I
      // 9a4: ldc_w -668795774
      // 9a7: i2l
      // 9a8: ldc_w 1443689319
      // 9ab: i2l
      // 9ac: lxor
      // 9ad: l2i
      // 9ae: iadd
      // 9af: istore 16
      // 9b1: goto 380
      // 9b4: ldc2_w 1132796429
      // 9b7: l2i
      // 9b8: ldc_w -790148906
      // 9bb: ixor
      // 9bc: ldc_w -1837015041
      // 9bf: i2l
      // 9c0: ldc_w -1078237168
      // 9c3: i2l
      // 9c4: lxor
      // 9c5: l2i
      // 9c6: isub
      // 9c7: ldc_w -1765104660
      // 9ca: i2l
      // 9cb: ldc_w -703956936
      // 9ce: i2l
      // 9cf: lxor
      // 9d0: l2i
      // 9d1: isub
      // 9d2: ldc_w 905211998
      // 9d5: i2l
      // 9d6: ldc_w 374400595
      // 9d9: i2l
      // 9da: lxor
      // 9db: l2i
      // 9dc: isub
      // 9dd: istore 16
      // 9df: goto 330
      // 9e2: ldc2_w 302656835
      // 9e5: l2i
      // 9e6: ldc_w 537963096
      // 9e9: ixor
      // 9ea: ldc_w -220470555
      // 9ed: i2l
      // 9ee: ldc_w -220470557
      // 9f1: i2l
      // 9f2: lxor
      // 9f3: l2i
      // 9f4: idiv
      // 9f5: ldc_w 98673102
      // 9f8: iadd
      // 9f9: ldc_w -293577993
      // 9fc: i2l
      // 9fd: ldc_w -293577991
      // a00: i2l
      // a01: lxor
      // a02: l2i
      // a03: idiv
      // a04: ldc2_w 180266003
      // a07: l2i
      // a08: ldc_w 167825202
      // a0b: ixor
      // a0c: iadd
      // a0d: istore 16
      // a0f: goto 330
      // a12: ldc_w 200992937
      // a15: i2l
      // a16: ldc_w 107196361
      // a19: i2l
      // a1a: lxor
      // a1b: l2i
      // a1c: istore 16
      // a1e: iload 16
      // a20: ldc_w 1382108673
      // a23: i2l
      // a24: ldc_w 1281101828
      // a27: i2l
      // a28: lxor
      // a29: l2i
      // a2a: invokestatic com/nnpg/aliceclient/access/b/jL.af (II)I
      // a2d: istore 16
      // a2f: goto 330
      // a32: ldc_w -162291800
      // a35: i2l
      // a36: ldc_w -907549425
      // a39: i2l
      // a3a: lxor
      // a3b: l2i
      // a3c: ldc_w 1564172437
      // a3f: i2l
      // a40: ldc_w 391405624
      // a43: i2l
      // a44: lxor
      // a45: l2i
      // a46: imul
      // a47: ldc_w -411000462
      // a4a: i2l
      // a4b: ldc_w -1997361814
      // a4e: i2l
      // a4f: lxor
      // a50: l2i
      // a51: ixor
      // a52: istore 16
      // a54: goto 3a8
      // a57: ldc_w -1572569481
      // a5a: i2l
      // a5b: ldc_w -708425296
      // a5e: i2l
      // a5f: lxor
      // a60: l2i
      // a61: ldc_w -2133264020
      // a64: i2l
      // a65: ldc_w -858595769
      // a68: i2l
      // a69: lxor
      // a6a: l2i
      // a6b: invokestatic java/lang/Math.max (II)I
      // a6e: ldc_w -1521291633
      // a71: i2l
      // a72: ldc_w 702169933
      // a75: i2l
      // a76: lxor
      // a77: l2i
      // a78: isub
      // a79: ldc2_w -1471450698
      // a7c: l2i
      // a7d: ldc_w -1809389008
      // a80: ixor
      // a81: ixor
      // a82: ldc_w 1029856699
      // a85: i2l
      // a86: ldc_w 170697230
      // a89: i2l
      // a8a: lxor
      // a8b: l2i
      // a8c: ixor
      // a8d: ldc_w 1120401612
      // a90: i2l
      // a91: ldc_w 19989522
      // a94: i2l
      // a95: lxor
      // a96: l2i
      // a97: ixor
      // a98: istore 16
      // a9a: goto 3c0
      // a9d: ldc_w -800417952
      // aa0: i2l
      // aa1: ldc_w -501255322
      // aa4: i2l
      // aa5: lxor
      // aa6: l2i
      // aa7: istore 16
      // aa9: iload 16
      // aab: ldc_w 539015456
      // aae: i2l
      // aaf: ldc_w 1356212545
      // ab2: i2l
      // ab3: lxor
      // ab4: l2i
      // ab5: invokestatic com/nnpg/aliceclient/access/b/jL.ag (II)I
      // ab8: istore 16
      // aba: goto 3c0
      // abd: ldc2_w 1630612104
      // ac0: l2i
      // ac1: ldc_w 751165742
      // ac4: ixor
      // ac5: istore 16
      // ac7: iload 16
      // ac9: ldc_w -1146632353
      // acc: i2l
      // acd: ldc_w -1582617957
      // ad0: i2l
      // ad1: lxor
      // ad2: l2i
      // ad3: invokestatic com/nnpg/aliceclient/access/b/jL.ah (II)I
      // ad6: istore 16
      // ad8: goto 3c0
      // adb: ldc2_w -92776306
      // ade: l2i
      // adf: ldc_w -1912967351
      // ae2: ixor
      // ae3: ldc_w -677700634
      // ae6: i2l
      // ae7: ldc_w -1684980531
      // aea: i2l
      // aeb: lxor
      // aec: l2i
      // aed: invokestatic java/lang/Math.max (II)I
      // af0: ldc_w -1558798544
      // af3: i2l
      // af4: ldc_w 798896882
      // af7: i2l
      // af8: lxor
      // af9: l2i
      // afa: isub
      // afb: ldc_w 1352940655
      // afe: i2l
      // aff: ldc_w 1825155049
      // b02: i2l
      // b03: lxor
      // b04: l2i
      // b05: ixor
      // b06: ldc_w 904493045
      // b09: i2l
      // b0a: ldc_w 44533824
      // b0d: i2l
      // b0e: lxor
      // b0f: l2i
      // b10: ixor
      // b11: ldc2_w 1181405491
      // b14: l2i
      // b15: ldc_w 94121453
      // b18: ixor
      // b19: ixor
      // b1a: istore 16
      // b1c: goto 3c0
      // b1f: ldc_w 416886311
      // b22: i2l
      // b23: ldc_w 676586468
      // b26: i2l
      // b27: lxor
      // b28: l2i
      // b29: istore 16
      // b2b: iload 16
      // b2d: ldc2_w -63088366
      // b30: l2i
      // b31: ldc_w -1117525075
      // b34: ixor
      // b35: invokestatic com/nnpg/aliceclient/access/b/jL.ai (II)I
      // b38: istore 16
      // b3a: goto 3c0
      // b3d: ldc2_w 1285343112
      // b40: l2i
      // b41: ldc_w -1831174884
      // b44: ixor
      // b45: ldc_w 1219297743
      // b48: imul
      // b49: ldc_w -810594227
      // b4c: i2l
      // b4d: ldc_w 501999021
      // b50: i2l
      // b51: lxor
      // b52: l2i
      // b53: invokestatic java/lang/Math.max (II)I
      // b56: ldc_w -2024747410
      // b59: i2l
      // b5a: ldc_w 396621844
      // b5d: i2l
      // b5e: lxor
      // b5f: l2i
      // b60: ixor
      // b61: ldc_w 1651089866
      // b64: i2l
      // b65: ldc_w -1838474999
      // b68: i2l
      // b69: lxor
      // b6a: l2i
      // b6b: ixor
      // b6c: istore 16
      // b6e: goto 3fc
      // b71: ldc_w -2124865186
      // b74: i2l
      // b75: ldc_w -1349176525
      // b78: i2l
      // b79: lxor
      // b7a: l2i
      // b7b: ldc_w 503447365
      // b7e: i2l
      // b7f: ldc_w -227144817
      // b82: i2l
      // b83: lxor
      // b84: l2i
      // b85: invokestatic java/lang/Math.max (II)I
      // b88: ldc2_w -432522373
      // b8b: l2i
      // b8c: ldc_w 797477206
      // b8f: ixor
      // b90: imul
      // b91: ldc2_w -277423693
      // b94: l2i
      // b95: ldc_w -1243089756
      // b98: ixor
      // b99: ixor
      // b9a: ldc_w -1795515195
      // b9d: i2l
      // b9e: ldc_w -979209691
      // ba1: i2l
      // ba2: lxor
      // ba3: l2i
      // ba4: isub
      // ba5: istore 16
      // ba7: goto 3fc
      // baa: ldc_w 2062730921
      // bad: i2l
      // bae: ldc_w 237047852
      // bb1: i2l
      // bb2: lxor
      // bb3: l2i
      // bb4: ldc2_w 1612406447
      // bb7: l2i
      // bb8: ldc_w 1489836828
      // bbb: ixor
      // bbc: isub
      // bbd: ldc_w -967393308
      // bc0: i2l
      // bc1: ldc_w 1327426195
      // bc4: i2l
      // bc5: lxor
      // bc6: l2i
      // bc7: isub
      // bc8: istore 16
      // bca: goto 3fc
      // bcd: ldc_w -1876353746
      // bd0: i2l
      // bd1: ldc_w 2124700524
      // bd4: i2l
      // bd5: lxor
      // bd6: l2i
      // bd7: ldc2_w 2018827024
      // bda: l2i
      // bdb: ldc_w 2018827037
      // bde: ixor
      // bdf: idiv
      // be0: ldc_w -1383551671
      // be3: i2l
      // be4: ldc_w -428113459
      // be7: i2l
      // be8: lxor
      // be9: l2i
      // bea: isub
      // beb: istore 16
      // bed: goto 3fc
      // bf0: ldc_w 1214673197
      // bf3: ldc_w -1358892403
      // bf6: i2l
      // bf7: ldc_w 1189571228
      // bfa: i2l
      // bfb: lxor
      // bfc: l2i
      // bfd: imul
      // bfe: ldc2_w 833669851
      // c01: l2i
      // c02: ldc_w 833669847
      // c05: ixor
      // c06: idiv
      // c07: ldc_w -1194133924
      // c0a: iadd
      // c0b: istore 16
      // c0d: goto 3fc
      // c10: ldc2_w -1680434887
      // c13: l2i
      // c14: ldc_w -743380972
      // c17: ixor
      // c18: istore 16
      // c1a: iload 16
      // c1c: ldc_w 949227542
      // c1f: i2l
      // c20: ldc_w -1489602019
      // c23: i2l
      // c24: lxor
      // c25: l2i
      // c26: invokestatic com/nnpg/aliceclient/access/b/jL.aj (II)I
      // c29: istore 16
      // c2b: goto 3fc
      // c2e: ldc2_w -734902642
      // c31: l2i
      // c32: ldc_w -1154597523
      // c35: ixor
      // c36: istore 16
      // c38: iload 16
      // c3a: ldc_w -1641540197
      // c3d: i2l
      // c3e: ldc_w 1532370852
      // c41: i2l
      // c42: lxor
      // c43: l2i
      // c44: invokestatic com/nnpg/aliceclient/access/b/jL.ak (II)I
      // c47: istore 16
      // c49: goto 43c
      // c4c: ldc_w 1391299802
      // c4f: i2l
      // c50: ldc_w -863373465
      // c53: i2l
      // c54: lxor
      // c55: l2i
      // c56: istore 16
      // c58: iload 16
      // c5a: ldc2_w 1664129360
      // c5d: l2i
      // c5e: ldc_w -1710820081
      // c61: ixor
      // c62: invokestatic com/nnpg/aliceclient/access/b/jL.al (II)I
      // c65: istore 16
      // c67: goto 43c
      // c6a: ldc_w 35720048
      // c6d: i2l
      // c6e: ldc_w 1246198365
      // c71: i2l
      // c72: lxor
      // c73: l2i
      // c74: ldc_w 1012457770
      // c77: i2l
      // c78: ldc_w -708871877
      // c7b: i2l
      // c7c: lxor
      // c7d: l2i
      // c7e: imul
      // c7f: ldc_w 352157150
      // c82: i2l
      // c83: ldc_w 352157138
      // c86: i2l
      // c87: lxor
      // c88: l2i
      // c89: idiv
      // c8a: ldc2_w 838181461
      // c8d: l2i
      // c8e: ldc_w -1993911287
      // c91: ixor
      // c92: iadd
      // c93: istore 16
      // c95: goto 3fc
      // c98: ldc_w 765705645
      // c9b: i2l
      // c9c: ldc_w 1707461760
      // c9f: i2l
      // ca0: lxor
      // ca1: l2i
      // ca2: istore 16
      // ca4: iload 16
      // ca6: ldc_w -860574859
      // ca9: i2l
      // caa: ldc_w 1636869286
      // cad: i2l
      // cae: lxor
      // caf: l2i
      // cb0: invokestatic com/nnpg/aliceclient/access/b/jL.am (II)I
      // cb3: istore 16
      // cb5: goto 3fc
      // cb8: ldc_w 995520712
      // cbb: i2l
      // cbc: ldc_w -451884452
      // cbf: i2l
      // cc0: lxor
      // cc1: l2i
      // cc2: istore 16
      // cc4: iload 16
      // cc6: ldc_w 1900265898
      // cc9: i2l
      // cca: ldc_w -424812427
      // ccd: i2l
      // cce: lxor
      // ccf: l2i
      // cd0: invokestatic com/nnpg/aliceclient/access/b/jL.an (II)I
      // cd3: istore 16
      // cd5: goto 3fc
      // cd8: ldc_w 671687387
      // cdb: i2l
      // cdc: ldc_w 1727166928
      // cdf: i2l
      // ce0: lxor
      // ce1: l2i
      // ce2: istore 16
      // ce4: iload 16
      // ce6: ldc_w -1226825092
      // ce9: i2l
      // cea: ldc_w 1845160417
      // ced: i2l
      // cee: lxor
      // cef: l2i
      // cf0: invokestatic com/nnpg/aliceclient/access/b/jL.ao (II)I
      // cf3: istore 16
      // cf5: goto 470
      // cf8: ldc2_w -848831241
      // cfb: l2i
      // cfc: ldc_w -1665225067
      // cff: ixor
      // d00: ldc_w -766050528
      // d03: i2l
      // d04: ldc_w -1758085418
      // d07: i2l
      // d08: lxor
      // d09: l2i
      // d0a: iadd
      // d0b: ldc2_w 622671417
      // d0e: l2i
      // d0f: ldc_w 94282896
      // d12: ixor
      // d13: iadd
      // d14: ldc2_w -1255136840
      // d17: l2i
      // d18: ldc_w -1255136834
      // d1b: ixor
      // d1c: idiv
      // d1d: ldc_w 754755731
      // d20: i2l
      // d21: ldc_w 40643356
      // d24: i2l
      // d25: lxor
      // d26: l2i
      // d27: isub
      // d28: istore 16
      // d2a: goto 470
      // d2d: ldc2_w -185651920
      // d30: l2i
      // d31: ldc_w 779649411
      // d34: ixor
      // d35: ldc2_w 1686560710
      // d38: l2i
      // d39: ldc_w 1616945153
      // d3c: ixor
      // d3d: invokestatic java/lang/Math.max (II)I
      // d40: ldc2_w -1622919275
      // d43: l2i
      // d44: ldc_w -1622919268
      // d47: ixor
      // d48: idiv
      // d49: ldc_w -1789824240
      // d4c: i2l
      // d4d: ldc_w -839581975
      // d50: i2l
      // d51: lxor
      // d52: l2i
      // d53: imul
      // d54: ldc_w -1266886232
      // d57: i2l
      // d58: ldc_w -672317066
      // d5b: i2l
      // d5c: lxor
      // d5d: l2i
      // d5e: invokestatic java/lang/Math.max (II)I
      // d61: ldc2_w 1219290825
      // d64: l2i
      // d65: ldc_w 696230518
      // d68: ixor
      // d69: iadd
      // d6a: istore 16
      // d6c: goto 470
      // d6f: ldc2_w 173235501
      // d72: l2i
      // d73: ldc_w -1800535439
      // d76: ixor
      // d77: istore 16
      // d79: iload 16
      // d7b: ldc_w 572245837
      // d7e: i2l
      // d7f: ldc_w 1817397036
      // d82: i2l
      // d83: lxor
      // d84: l2i
      // d85: invokestatic com/nnpg/aliceclient/access/b/jL.ap (II)I
      // d88: istore 16
      // d8a: goto 498
      // d8d: ldc2_w -661482975
      // d90: l2i
      // d91: ldc_w -1960677018
      // d94: ixor
      // d95: istore 16
      // d97: iload 16
      // d99: ldc_w -7835025
      // d9c: i2l
      // d9d: ldc_w -1808797340
      // da0: i2l
      // da1: lxor
      // da2: l2i
      // da3: invokestatic com/nnpg/aliceclient/access/b/jL.aq (II)I
      // da6: istore 16
      // da8: goto 470
      // dab: ldc_w 1569169568
      // dae: i2l
      // daf: ldc_w 1530203988
      // db2: i2l
      // db3: lxor
      // db4: l2i
      // db5: istore 16
      // db7: iload 16
      // db9: ldc_w 1184007696
      // dbc: invokestatic com/nnpg/aliceclient/access/b/jL.ar (II)I
      // dbf: istore 16
      // dc1: goto 470
      // dc4: ldc2_w 805823161
      // dc7: l2i
      // dc8: ldc_w 1392401759
      // dcb: ixor
      // dcc: ldc2_w 439034356
      // dcf: l2i
      // dd0: ldc_w -996376365
      // dd3: ixor
      // dd4: imul
      // dd5: ldc_w -1213935488
      // dd8: i2l
      // dd9: ldc_w 2111681680
      // ddc: i2l
      // ddd: lxor
      // dde: l2i
      // ddf: isub
      // de0: istore 16
      // de2: goto 4c8
      // de5: ldc_w 1975529885
      // de8: i2l
      // de9: ldc_w -1288795921
      // dec: i2l
      // ded: lxor
      // dee: l2i
      // def: istore 16
      // df1: iload 16
      // df3: ldc2_w -1371440282
      // df6: l2i
      // df7: ldc_w -1109760825
      // dfa: ixor
      // dfb: invokestatic com/nnpg/aliceclient/access/b/jL.as (II)I
      // dfe: istore 16
      // e00: goto 3e4
      // e03: ldc2_w -2123113568
      // e06: l2i
      // e07: ldc_w -4837369
      // e0a: ixor
      // e0b: ldc2_w 1890886775
      // e0e: l2i
      // e0f: ldc_w -1141373990
      // e12: ixor
      // e13: imul
      // e14: ldc_w -574481602
      // e17: i2l
      // e18: ldc_w -404912992
      // e1b: i2l
      // e1c: lxor
      // e1d: l2i
      // e1e: iadd
      // e1f: istore 16
      // e21: goto 424
      // e24: ldc_w 1343335407
      // e27: i2l
      // e28: ldc_w -625577883
      // e2b: i2l
      // e2c: lxor
      // e2d: l2i
      // e2e: ldc_w 2101360986
      // e31: i2l
      // e32: ldc_w -1498530178
      // e35: i2l
      // e36: lxor
      // e37: l2i
      // e38: invokestatic java/lang/Math.max (II)I
      // e3b: ldc_w 1402236653
      // e3e: i2l
      // e3f: ldc_w 559213022
      // e42: i2l
      // e43: lxor
      // e44: l2i
      // e45: ixor
      // e46: ldc_w 1220831102
      // e49: i2l
      // e4a: ldc_w -1593197213
      // e4d: i2l
      // e4e: lxor
      // e4f: l2i
      // e50: isub
      // e51: ldc2_w 190878239
      // e54: l2i
      // e55: ldc_w -167297767
      // e58: ixor
      // e59: isub
      // e5a: ldc2_w 1049888799
      // e5d: l2i
      // e5e: ldc_w -1687232988
      // e61: ixor
      // e62: iadd
      // e63: istore 16
      // e65: goto 458
      // e68: ldc_w -920399419
      // e6b: i2l
      // e6c: ldc_w 2042360496
      // e6f: i2l
      // e70: lxor
      // e71: l2i
      // e72: ldc2_w 709012213
      // e75: l2i
      // e76: ldc_w -791823670
      // e79: ixor
      // e7a: invokestatic java/lang/Math.max (II)I
      // e7d: ldc2_w -1943236862
      // e80: l2i
      // e81: ldc_w -434001639
      // e84: ixor
      // e85: isub
      // e86: ldc2_w -1543221424
      // e89: l2i
      // e8a: ldc_w 2051795783
      // e8d: ixor
      // e8e: imul
      // e8f: ldc2_w 1895031133
      // e92: l2i
      // e93: ldc_w 1646073575
      // e96: ixor
      // e97: ixor
      // e98: ldc_w -1867898319
      // e9b: i2l
      // e9c: ldc_w 317314936
      // e9f: i2l
      // ea0: lxor
      // ea1: l2i
      // ea2: iadd
      // ea3: istore 16
      // ea5: goto 4b0
      // try (207 -> 227): 1616 java/lang/RuntimeException
      // try (207 -> 227): 1616 java/lang/Error
      // try (243 -> 256): 1631 java/lang/RuntimeException
      // try (243 -> 256): 1631 java/lang/Error
      // try (262 -> 266): 1649 java/lang/Throwable
      // try (284 -> 300): 1688 null
      // try (301 -> 304): 1688 null
      // try (305 -> 309): 1688 null
   }

   @Override
   public void gateOpened() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 698481160
      // 003: l2i
      // 004: ldc_w 681403387
      // 007: ixor
      // 008: istore 5
      // 00a: iload 5
      // 00c: ldc2_w -1827229758
      // 00f: l2i
      // 010: ldc_w -80939859
      // 013: ixor
      // 014: invokestatic com/nnpg/aliceclient/access/b/jL.ay (II)I
      // 017: istore 5
      // 019: goto 076
      // 01c: aload 0
      // 01d: dup
      // 01e: astore 3
      // 01f: monitorenter
      // 020: goto 1ae
      // 023: aload 0
      // 024: getfield com/nnpg/aliceclient/access/b/oQ.h J
      // 027: lstore 1
      // 028: aload 3
      // 029: monitorexit
      // 02a: goto 1d8
      // 02d: goto 1f8
      // 030: nop
      // 031: ldc2_w -531286129
      // 034: l2i
      // 035: ldc_w -531286037
      // 038: ixor
      // 039: invokestatic com/nnpg/aliceclient/access/b/as.g (I)Z
      // 03c: pop
      // 03d: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 040: bipush 26
      // 042: aaload
      // 043: bipush 32
      // 045: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 048: ldc2_w 2924225542166630145
      // 04b: lxor
      // 04c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 04f: ldc2_w -1291721985
      // 052: l2i
      // 053: ldc_w -1291721985
      // 056: ixor
      // 057: invokestatic com/nnpg/aliceclient/access/b/iO.n (DZ)Z
      // 05a: pop
      // 05b: astore 4
      // 05d: aload 3
      // 05e: monitorexit
      // 05f: goto 218
      // 062: aload 4
      // 064: athrow
      // 065: aload 0
      // 066: getfield com/nnpg/aliceclient/access/b/oQ.f Ljava/util/concurrent/Executor;
      // 069: aload 0
      // 06a: lload 1
      // 06b: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.q (J)V, ()V ]
      // 070: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 075: return
      // 076: iload 5
      // 078: tableswitch -92 -1380281036 -1380281035 124 -92
      // 090: iload 5
      // 092: tableswitch -111 1989243586 1989243587 -111 215
      // 0a8: iload 5
      // 0aa: tableswitch -125 -1539427104 -1539427102 224 -125 -69
      // 0c4: iload 5
      // 0c6: tableswitch -107 -523734099 -523734098 -150 -107
      // 0dc: iload 5
      // 0de: tableswitch -124 -915223282 -915223281 -124 175
      // 0f4: nop
      // 0f5: ldc_w 1356394849
      // 0f8: i2l
      // 0f9: ldc_w 1356394848
      // 0fc: i2l
      // 0fd: lxor
      // 0fe: l2i
      // 0ff: ldc2_w -2096277585
      // 102: l2i
      // 103: ldc_w 2096277584
      // 106: ixor
      // 107: ldc_w -590252396
      // 10a: i2l
      // 10b: ldc_w -590252412
      // 10e: i2l
      // 10f: lxor
      // 110: l2i
      // 111: ldc_w -1435225116
      // 114: i2l
      // 115: ldc_w -1435225114
      // 118: i2l
      // 119: lxor
      // 11a: l2i
      // 11b: ldc2_w -1959356473
      // 11e: l2i
      // 11f: ldc_w -1959356475
      // 122: ixor
      // 123: ldc2_w 1896002736
      // 126: l2i
      // 127: ldc_w 1896002737
      // 12a: ixor
      // 12b: ldc_w 442618360
      // 12e: i2l
      // 12f: ldc_w 442618362
      // 132: i2l
      // 133: lxor
      // 134: l2i
      // 135: ldc_w -769812889
      // 138: i2l
      // 139: ldc_w -769812893
      // 13c: i2l
      // 13d: lxor
      // 13e: l2i
      // 13f: ldc_w -555354766
      // 142: i2l
      // 143: ldc_w -555354762
      // 146: i2l
      // 147: lxor
      // 148: l2i
      // 149: invokestatic com/nnpg/aliceclient/access/b/jV.k (ZIIIIIIII)Ljava/lang/Boolean;
      // 14c: pop
      // 14d: ldc2_w -2127293414
      // 150: l2i
      // 151: ldc_w -190562736
      // 154: ixor
      // 155: istore 5
      // 157: iload 5
      // 159: ldc2_w 1377711153
      // 15c: l2i
      // 15d: ldc_w 2002408886
      // 160: ixor
      // 161: invokestatic com/nnpg/aliceclient/access/b/jL.at (II)I
      // 164: istore 5
      // 166: goto 076
      // 169: invokestatic com/nnpg/aliceclient/access/b/gi.noop ()Lcom/nnpg/aliceclient/access/b/gi;
      // 16c: pop
      // 16d: ldc2_w 705300491
      // 170: l2i
      // 171: ldc_w 705300490
      // 174: ixor
      // 175: ldc2_w -1134638300
      // 178: l2i
      // 179: ldc_w 1134638302
      // 17c: ixor
      // 17d: ldc2_w 1709496109
      // 180: l2i
      // 181: ldc_w 1709496102
      // 184: ixor
      // 185: invokestatic com/nnpg/aliceclient/access/b/pP.j (III)I
      // 188: pop
      // 189: return
      // 18a: nop
      // 18b: aconst_null
      // 18c: athrow
      // 18d: nop
      // 18e: invokestatic com/nnpg/aliceclient/bridge/NoSlowBridge.crouchSlowdownSkipped ()Z
      // 191: pop
      // 192: ldc2_w -534280857
      // 195: l2i
      // 196: ldc_w 1054714823
      // 199: ixor
      // 19a: istore 5
      // 19c: iload 5
      // 19e: ldc2_w -334314651
      // 1a1: l2i
      // 1a2: ldc_w -422766122
      // 1a5: ixor
      // 1a6: invokestatic com/nnpg/aliceclient/access/b/jL.au (II)I
      // 1a9: istore 5
      // 1ab: goto 0dc
      // 1ae: ldc2_w 250972039
      // 1b1: l2i
      // 1b2: ldc_w 1264721052
      // 1b5: ixor
      // 1b6: ldc2_w -2139550604
      // 1b9: l2i
      // 1ba: ldc_w -1150698200
      // 1bd: ixor
      // 1be: iadd
      // 1bf: ldc2_w 1584731862
      // 1c2: l2i
      // 1c3: ldc_w 2050588996
      // 1c6: ixor
      // 1c7: iadd
      // 1c8: ldc_w 899023856
      // 1cb: i2l
      // 1cc: ldc_w 469070519
      // 1cf: i2l
      // 1d0: lxor
      // 1d1: l2i
      // 1d2: isub
      // 1d3: istore 5
      // 1d5: goto 090
      // 1d8: ldc_w 599263657
      // 1db: i2l
      // 1dc: ldc_w -1317328209
      // 1df: i2l
      // 1e0: lxor
      // 1e1: l2i
      // 1e2: istore 5
      // 1e4: iload 5
      // 1e6: ldc_w -540738698
      // 1e9: i2l
      // 1ea: ldc_w 138892984
      // 1ed: i2l
      // 1ee: lxor
      // 1ef: l2i
      // 1f0: invokestatic com/nnpg/aliceclient/access/b/jL.av (II)I
      // 1f3: istore 5
      // 1f5: goto 0a8
      // 1f8: ldc_w -1228952792
      // 1fb: i2l
      // 1fc: ldc_w -1210592166
      // 1ff: i2l
      // 200: lxor
      // 201: l2i
      // 202: istore 5
      // 204: iload 5
      // 206: ldc_w -1490800347
      // 209: i2l
      // 20a: ldc_w 1683459639
      // 20d: i2l
      // 20e: lxor
      // 20f: l2i
      // 210: invokestatic com/nnpg/aliceclient/access/b/jL.aw (II)I
      // 213: istore 5
      // 215: goto 0a8
      // 218: ldc_w -317722547
      // 21b: i2l
      // 21c: ldc_w 1357375990
      // 21f: i2l
      // 220: lxor
      // 221: l2i
      // 222: ldc2_w 1082582870
      // 225: l2i
      // 226: ldc_w 1580620222
      // 229: ixor
      // 22a: invokestatic java/lang/Math.max (II)I
      // 22d: ldc2_w -2064003498
      // 230: l2i
      // 231: ldc_w -1715355531
      // 234: ixor
      // 235: iadd
      // 236: ldc_w 503818972
      // 239: i2l
      // 23a: ldc_w 1408202090
      // 23d: i2l
      // 23e: lxor
      // 23f: l2i
      // 240: invokestatic java/lang/Math.max (II)I
      // 243: ldc_w 97332216
      // 246: i2l
      // 247: ldc_w -2118436528
      // 24a: i2l
      // 24b: lxor
      // 24c: l2i
      // 24d: isub
      // 24e: istore 5
      // 250: goto 0dc
      // 253: ldc_w 1376537201
      // 256: i2l
      // 257: ldc_w 1462940358
      // 25a: i2l
      // 25b: lxor
      // 25c: l2i
      // 25d: istore 5
      // 25f: iload 5
      // 261: ldc_w -1964448923
      // 264: i2l
      // 265: ldc_w 487824603
      // 268: i2l
      // 269: lxor
      // 26a: l2i
      // 26b: invokestatic com/nnpg/aliceclient/access/b/jL.ax (II)I
      // 26e: istore 5
      // 270: goto 0c4
      // try (18 -> 24): 258 null
      // try (46 -> 50): 258 null
   }

   @Override
   public void suspend() {
      this.c((boolean)(0));
   }

   @Override
   public void revoke() {
      this.c((boolean)(1));
   }

   private void c(boolean param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:84)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: ldc_w 1351638922
      // 003: i2l
      // 004: ldc_w 1606373837
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w 1357061431
      // 00d: i2l
      // 00e: ldc_w -1943543114
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: isub
      // 015: ldc_w -1027007693
      // 018: i2l
      // 019: ldc_w -580864871
      // 01c: i2l
      // 01d: lxor
      // 01e: l2i
      // 01f: isub
      // 020: istore 10
      // 022: goto 10b
      // 025: aload 0
      // 026: dup
      // 027: astore 5
      // 029: monitorenter
      // 02a: goto 3cd
      // 02d: aload 0
      // 02e: getfield com/nnpg/aliceclient/access/b/oQ.i Z
      // 031: ifeq 3e9
      // 034: goto 426
      // 037: aload 5
      // 039: monitorexit
      // 03a: goto 43d
      // 03d: return
      // 03e: aload 0
      // 03f: iload 1
      // 040: putfield com/nnpg/aliceclient/access/b/oQ.i Z
      // 043: aload 0
      // 044: dup
      // 045: getfield com/nnpg/aliceclient/access/b/oQ.h J
      // 048: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 04b: bipush 42
      // 04d: aaload
      // 04e: bipush 32
      // 050: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 053: ldc2_w -3913384663298674028
      // 056: lxor
      // 057: ladd
      // 058: dup2_x1
      // 059: putfield com/nnpg/aliceclient/access/b/oQ.h J
      // 05c: lstore 2
      // 05d: aload 0
      // 05e: getfield com/nnpg/aliceclient/access/b/oQ.c J
      // 061: lstore 6
      // 063: iload 1
      // 064: ifeq 467
      // 067: goto 485
      // 06a: aload 0
      // 06b: lload 6
      // 06d: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.l (J)V, ()V ]
      // 072: invokestatic com/nnpg/aliceclient/access/b/oQ.e (Ljava/lang/Runnable;)V
      // 075: goto 4af
      // 078: aload 0
      // 079: lload 6
      // 07b: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.p (J)V, ()V ]
      // 080: invokestatic com/nnpg/aliceclient/access/b/oQ.e (Ljava/lang/Runnable;)V
      // 083: goto 4cb
      // 086: aload 0
      // 087: getfield com/nnpg/aliceclient/access/b/oQ.d Lcom/nnpg/aliceclient/access/b/nO;
      // 08a: iload 1
      // 08b: invokevirtual com/nnpg/aliceclient/access/b/nO.l (Z)Lcom/nnpg/aliceclient/access/b/rk;
      // 08e: astore 4
      // 090: aload 5
      // 092: monitorexit
      // 093: goto 4e9
      // 096: goto 52d
      // 099: astore 8
      // 09b: aload 5
      // 09d: monitorexit
      // 09e: goto 54b
      // 0a1: aload 8
      // 0a3: athrow
      // 0a4: ldc_w -2119877597
      // 0a7: i2l
      // 0a8: ldc_w -2119877597
      // 0ab: i2l
      // 0ac: lxor
      // 0ad: l2i
      // 0ae: istore 5
      // 0b0: goto 570
      // 0b3: aload 0
      // 0b4: getfield com/nnpg/aliceclient/access/b/oQ.f Ljava/util/concurrent/Executor;
      // 0b7: aload 0
      // 0b8: lload 2
      // 0b9: aload 4
      // 0bb: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;JLcom/nnpg/aliceclient/access/b/rk;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.o (JLcom/nnpg/aliceclient/access/b/rk;)V, ()V ]
      // 0c0: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 0c5: ldc2_w 624363667
      // 0c8: l2i
      // 0c9: ldc_w 624363666
      // 0cc: ixor
      // 0cd: istore 5
      // 0cf: goto 5a3
      // 0d2: iload 5
      // 0d4: ifne 5c1
      // 0d7: goto 5f1
      // 0da: aload 4
      // 0dc: ifnull 628
      // 0df: goto 658
      // 0e2: aload 4
      // 0e4: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 0e7: goto 67b
      // 0ea: astore 9
      // 0ec: goto 699
      // 0ef: iload 5
      // 0f1: ifne 6b9
      // 0f4: goto 6d2
      // 0f7: aload 4
      // 0f9: ifnull 6f0
      // 0fc: goto 70e
      // 0ff: aload 4
      // 101: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 104: goto 733
      // 107: aload 9
      // 109: athrow
      // 10a: return
      // 10b: iload 10
      // 10d: tableswitch -232 314597147 314597148 267 -232
      // 124: iload 10
      // 126: tableswitch -249 781781082 781781086 -233 -232 242 -239 -249
      // 148: iload 10
      // 14a: tableswitch -224 730658922 730658925 -196 -210 -224 209
      // 168: iload 10
      // 16a: tableswitch -212 777702495 777702497 239 -212 -198
      // 184: iload 10
      // 186: tableswitch -237 -1545279088 -1545279087 355 -237
      // 19c: iload 10
      // 19e: tableswitch -253 -1144935499 -1144935498 -253 335
      // 1b4: iload 10
      // 1b6: tableswitch -259 -2104126334 -2104126329 312 -212 -172 -220 -259 -228
      // 1dc: iload 10
      // 1de: tableswitch -244 -1813144817 -1813144816 398 -244
      // 1f4: iload 10
      // 1f6: tableswitch -263 -284628555 -284628551 -239 -263 434 -247 -255
      // 218: nop
      // 219: aconst_null
      // 21a: athrow
      // 21b: nop
      // 21c: bipush -1
      // 21d: invokestatic com/nnpg/aliceclient/bridge/builtin/FullbrightBridge.sky (I)I
      // 220: pop
      // 221: ldc_w 316264006
      // 224: i2l
      // 225: ldc_w 316264038
      // 228: i2l
      // 229: lxor
      // 22a: l2i
      // 22b: invokestatic com/nnpg/aliceclient/utils/SlotUtils.isMain (I)Z
      // 22e: pop
      // 22f: ldc2_w 187734084
      // 232: l2i
      // 233: ldc_w -1020438699
      // 236: ixor
      // 237: ldc_w -579169677
      // 23a: i2l
      // 23b: ldc_w 875546416
      // 23e: i2l
      // 23f: lxor
      // 240: l2i
      // 241: ixor
      // 242: ldc2_w -631749917
      // 245: l2i
      // 246: ldc_w -631749912
      // 249: ixor
      // 24a: idiv
      // 24b: ldc2_w 631114026
      // 24e: l2i
      // 24f: ldc_w -472272838
      // 252: ixor
      // 253: iadd
      // 254: istore 10
      // 256: goto 148
      // 259: nop
      // 25a: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 25d: bipush 46
      // 25f: aaload
      // 260: bipush 32
      // 262: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 265: ldc2_w -6512384190015201915
      // 268: lxor
      // 269: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 26c: ldc2_w 100.0
      // 26f: ldc2_w 10.0
      // 272: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 275: bipush 52
      // 277: aaload
      // 278: bipush 32
      // 27a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 27d: ldc2_w 7301951820048948468
      // 280: lxor
      // 281: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 284: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 287: bipush 45
      // 289: aaload
      // 28a: bipush 32
      // 28c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 28f: ldc2_w 2199030054394873456
      // 292: lxor
      // 293: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 296: invokestatic com/nnpg/aliceclient/access/b/gc.f (DDDDD)Z
      // 299: pop
      // 29a: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 29d: bipush 43
      // 29f: aaload
      // 2a0: bipush 32
      // 2a2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a5: ldc2_w 3775785177434767987
      // 2a8: lxor
      // 2a9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ac: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 2af: bipush 49
      // 2b1: aaload
      // 2b2: bipush 32
      // 2b4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2b7: ldc2_w -8333580455307316670
      // 2ba: lxor
      // 2bb: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2be: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 2c1: bipush 53
      // 2c3: aaload
      // 2c4: bipush 32
      // 2c6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c9: ldc2_w -5934760384309178222
      // 2cc: lxor
      // 2cd: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2d0: ldc_w 1591682081
      // 2d3: i2l
      // 2d4: ldc_w 1591682081
      // 2d7: i2l
      // 2d8: lxor
      // 2d9: l2i
      // 2da: ldc2_w -300640638
      // 2dd: l2i
      // 2de: ldc_w 300640638
      // 2e1: ixor
      // 2e2: invokestatic com/nnpg/aliceclient/access/b/jE.n (DDDZI)[D
      // 2e5: pop
      // 2e6: goto 0a4
      // 2e9: nop
      // 2ea: pop
      // 2eb: aconst_null
      // 2ec: athrow
      // 2ed: return
      // 2ee: ldc2_w 353094796
      // 2f1: l2i
      // 2f2: ldc_w 353094798
      // 2f5: ixor
      // 2f6: ldc2_w -771355583
      // 2f9: l2i
      // 2fa: ldc_w -771355573
      // 2fd: ixor
      // 2fe: ldc2_w -1771920145
      // 301: l2i
      // 302: ldc_w -1771920147
      // 305: ixor
      // 306: invokestatic com/nnpg/aliceclient/access/b/pk.i (III)I
      // 309: pop
      // 30a: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 30d: bipush 41
      // 30f: aaload
      // 310: bipush 32
      // 312: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 315: ldc2_w 6797805564599969382
      // 318: lxor
      // 319: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 31c: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 31f: bipush 47
      // 321: aaload
      // 322: bipush 32
      // 324: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 327: ldc2_w -2500835712349557627
      // 32a: lxor
      // 32b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 32e: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 331: bipush 44
      // 333: aaload
      // 334: bipush 32
      // 336: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 339: ldc2_w -7031430512165613525
      // 33c: lxor
      // 33d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 340: ldc2_w 2.0
      // 343: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 346: bipush 48
      // 348: aaload
      // 349: bipush 32
      // 34b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 34e: ldc2_w -5605591718542737991
      // 351: lxor
      // 352: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 355: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 358: bipush 50
      // 35a: aaload
      // 35b: bipush 32
      // 35d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 360: ldc2_w 9007774052297695618
      // 363: lxor
      // 364: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 367: invokestatic com/nnpg/aliceclient/access/b/gc.g (DDDDDD)Z
      // 36a: pop
      // 36b: return
      // 36c: nop
      // 36d: invokestatic com/nnpg/aliceclient/core/module/Modules$GateHolder.pp$fcdfc3c7$take ()Lcom/nnpg/aliceclient/core/module/ModuleGate;
      // 370: pop
      // 371: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 374: bipush 51
      // 376: aaload
      // 377: bipush 32
      // 379: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 37c: ldc2_w 6126060160360433830
      // 37f: lxor
      // 380: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 383: invokestatic com/nnpg/aliceclient/access/b/bp.a (D)D
      // 386: pop2
      // 387: ldc2_w 1654637998
      // 38a: l2i
      // 38b: ldc_w 1095810521
      // 38e: ixor
      // 38f: ldc2_w -1486236992
      // 392: l2i
      // 393: ldc_w -1486236987
      // 396: ixor
      // 397: idiv
      // 398: ldc_w 1582385821
      // 39b: i2l
      // 39c: ldc_w -1038921426
      // 39f: i2l
      // 3a0: lxor
      // 3a1: l2i
      // 3a2: ixor
      // 3a3: istore 10
      // 3a5: goto 1dc
      // 3a8: nop
      // 3a9: invokestatic com/nnpg/aliceclient/access/b/dP.a ()Z
      // 3ac: pop
      // 3ad: invokestatic com/nnpg/aliceclient/access/b/az.a ()Z
      // 3b0: pop
      // 3b1: ldc2_w -1770972688
      // 3b4: l2i
      // 3b5: ldc_w 582711971
      // 3b8: ixor
      // 3b9: istore 10
      // 3bb: iload 10
      // 3bd: ldc2_w -1866558813
      // 3c0: l2i
      // 3c1: ldc_w -788930588
      // 3c4: ixor
      // 3c5: invokestatic com/nnpg/aliceclient/access/b/jL.p (II)I
      // 3c8: istore 10
      // 3ca: goto 1f4
      // 3cd: ldc2_w -331120118
      // 3d0: l2i
      // 3d1: ldc_w -1688443657
      // 3d4: ixor
      // 3d5: istore 10
      // 3d7: iload 10
      // 3d9: ldc2_w -1092499191
      // 3dc: l2i
      // 3dd: ldc_w -1431107339
      // 3e0: ixor
      // 3e1: invokestatic com/nnpg/aliceclient/access/b/jL.q (II)I
      // 3e4: istore 10
      // 3e6: goto 124
      // 3e9: ldc_w 1056865246
      // 3ec: ldc_w -9505072
      // 3ef: i2l
      // 3f0: ldc_w 1059770429
      // 3f3: i2l
      // 3f4: lxor
      // 3f5: l2i
      // 3f6: isub
      // 3f7: ldc2_w -1006229607
      // 3fa: l2i
      // 3fb: ldc_w -599340508
      // 3fe: ixor
      // 3ff: invokestatic java/lang/Math.max (II)I
      // 402: ldc_w 1773712442
      // 405: i2l
      // 406: ldc_w -808390139
      // 409: i2l
      // 40a: lxor
      // 40b: l2i
      // 40c: iadd
      // 40d: ldc2_w 1890537086
      // 410: l2i
      // 411: ldc_w -1678398933
      // 414: ixor
      // 415: imul
      // 416: ldc_w -188181332
      // 419: i2l
      // 41a: ldc_w 1647553081
      // 41d: i2l
      // 41e: lxor
      // 41f: l2i
      // 420: isub
      // 421: istore 10
      // 423: goto 124
      // 426: ldc_w -368605779
      // 429: istore 10
      // 42b: iload 10
      // 42d: ldc2_w 70458430
      // 430: l2i
      // 431: ldc_w -1569698078
      // 434: ixor
      // 435: invokestatic com/nnpg/aliceclient/access/b/jL.r (II)I
      // 438: istore 10
      // 43a: goto 124
      // 43d: ldc2_w 1533066495
      // 440: l2i
      // 441: ldc_w 1251946716
      // 444: ixor
      // 445: ldc2_w 690656712
      // 448: l2i
      // 449: ldc_w 756190224
      // 44c: ixor
      // 44d: ixor
      // 44e: ldc2_w -1617932843
      // 451: l2i
      // 452: ldc_w -683477995
      // 455: ixor
      // 456: invokestatic java/lang/Math.max (II)I
      // 459: ldc2_w 1412048123
      // 45c: l2i
      // 45d: ldc_w 845256033
      // 460: ixor
      // 461: ixor
      // 462: istore 10
      // 464: goto 124
      // 467: ldc_w 274844845
      // 46a: i2l
      // 46b: ldc_w 1617883046
      // 46e: i2l
      // 46f: lxor
      // 470: l2i
      // 471: istore 10
      // 473: iload 10
      // 475: ldc2_w -363709356
      // 478: l2i
      // 479: ldc_w 1587973733
      // 47c: ixor
      // 47d: invokestatic com/nnpg/aliceclient/access/b/jL.s (II)I
      // 480: istore 10
      // 482: goto 148
      // 485: ldc2_w -150879381
      // 488: l2i
      // 489: ldc_w -403762999
      // 48c: ixor
      // 48d: ldc2_w 1523905688
      // 490: l2i
      // 491: ldc_w -876230477
      // 494: ixor
      // 495: imul
      // 496: ldc2_w -939025321
      // 499: l2i
      // 49a: ldc_w -363975463
      // 49d: ixor
      // 49e: iadd
      // 49f: ldc_w 1895745598
      // 4a2: i2l
      // 4a3: ldc_w -1733229418
      // 4a6: i2l
      // 4a7: lxor
      // 4a8: l2i
      // 4a9: ixor
      // 4aa: istore 10
      // 4ac: goto 148
      // 4af: ldc2_w 913091473
      // 4b2: l2i
      // 4b3: ldc_w 1912163868
      // 4b6: ixor
      // 4b7: istore 10
      // 4b9: iload 10
      // 4bb: ldc2_w 843463818
      // 4be: l2i
      // 4bf: ldc_w -1997787016
      // 4c2: ixor
      // 4c3: invokestatic com/nnpg/aliceclient/access/b/jL.t (II)I
      // 4c6: istore 10
      // 4c8: goto 148
      // 4cb: ldc_w 440559035
      // 4ce: i2l
      // 4cf: ldc_w 1574404150
      // 4d2: i2l
      // 4d3: lxor
      // 4d4: l2i
      // 4d5: istore 10
      // 4d7: iload 10
      // 4d9: ldc2_w 1380136032
      // 4dc: l2i
      // 4dd: ldc_w 2093076943
      // 4e0: ixor
      // 4e1: invokestatic com/nnpg/aliceclient/access/b/jL.u (II)I
      // 4e4: istore 10
      // 4e6: goto 148
      // 4e9: ldc_w 1725013806
      // 4ec: i2l
      // 4ed: ldc_w 72647779
      // 4f0: i2l
      // 4f1: lxor
      // 4f2: l2i
      // 4f3: ldc_w -1608746401
      // 4f6: i2l
      // 4f7: ldc_w -1608746416
      // 4fa: i2l
      // 4fb: lxor
      // 4fc: l2i
      // 4fd: idiv
      // 4fe: ldc_w 1298046656
      // 501: i2l
      // 502: ldc_w 1298046672
      // 505: i2l
      // 506: lxor
      // 507: l2i
      // 508: idiv
      // 509: ldc_w 1285228981
      // 50c: i2l
      // 50d: ldc_w -541408023
      // 510: i2l
      // 511: lxor
      // 512: l2i
      // 513: iadd
      // 514: ldc_w -57943624
      // 517: i2l
      // 518: ldc_w -830471992
      // 51b: i2l
      // 51c: lxor
      // 51d: l2i
      // 51e: isub
      // 51f: ldc2_w 63450190
      // 522: l2i
      // 523: ldc_w 1290660417
      // 526: ixor
      // 527: ixor
      // 528: istore 10
      // 52a: goto 168
      // 52d: ldc_w 1244361157
      // 530: i2l
      // 531: ldc_w 1488335198
      // 534: i2l
      // 535: lxor
      // 536: l2i
      // 537: istore 10
      // 539: iload 10
      // 53b: ldc2_w -131652392
      // 53e: l2i
      // 53f: ldc_w 1581624379
      // 542: ixor
      // 543: invokestatic com/nnpg/aliceclient/access/b/jL.v (II)I
      // 546: istore 10
      // 548: goto 168
      // 54b: ldc_w 769372096
      // 54e: i2l
      // 54f: ldc_w -1181250166
      // 552: i2l
      // 553: lxor
      // 554: l2i
      // 555: ldc_w -1203614352
      // 558: i2l
      // 559: ldc_w -1813435185
      // 55c: i2l
      // 55d: lxor
      // 55e: l2i
      // 55f: imul
      // 560: ldc_w -635637825
      // 563: i2l
      // 564: ldc_w -1293624516
      // 567: i2l
      // 568: lxor
      // 569: l2i
      // 56a: ixor
      // 56b: istore 10
      // 56d: goto 19c
      // 570: ldc2_w -1287630040
      // 573: l2i
      // 574: ldc_w -1986879822
      // 577: ixor
      // 578: ldc2_w -264355414
      // 57b: l2i
      // 57c: ldc_w -557969285
      // 57f: ixor
      // 580: isub
      // 581: ldc2_w 1092769859
      // 584: l2i
      // 585: ldc_w -317680272
      // 588: ixor
      // 589: invokestatic java/lang/Math.max (II)I
      // 58c: ldc2_w 162081749
      // 58f: l2i
      // 590: ldc_w -1774313316
      // 593: ixor
      // 594: isub
      // 595: ldc2_w 1416998472
      // 598: l2i
      // 599: ldc_w -1102023246
      // 59c: ixor
      // 59d: isub
      // 59e: istore 10
      // 5a0: goto 1b4
      // 5a3: ldc2_w 1092945035
      // 5a6: l2i
      // 5a7: ldc_w 339799252
      // 5aa: ixor
      // 5ab: istore 10
      // 5ad: iload 10
      // 5af: ldc_w 1741943213
      // 5b2: i2l
      // 5b3: ldc_w 1015282877
      // 5b6: i2l
      // 5b7: lxor
      // 5b8: l2i
      // 5b9: invokestatic com/nnpg/aliceclient/access/b/jL.w (II)I
      // 5bc: istore 10
      // 5be: goto 1b4
      // 5c1: ldc_w 1885180296
      // 5c4: i2l
      // 5c5: ldc_w 1710569501
      // 5c8: i2l
      // 5c9: lxor
      // 5ca: l2i
      // 5cb: ldc2_w 738070817
      // 5ce: l2i
      // 5cf: ldc_w -172782569
      // 5d2: ixor
      // 5d3: invokestatic java/lang/Math.max (II)I
      // 5d6: ldc2_w -966665815
      // 5d9: l2i
      // 5da: ldc_w 1878904277
      // 5dd: ixor
      // 5de: invokestatic java/lang/Math.max (II)I
      // 5e1: ldc_w -589855288
      // 5e4: i2l
      // 5e5: ldc_w 1273673945
      // 5e8: i2l
      // 5e9: lxor
      // 5ea: l2i
      // 5eb: ixor
      // 5ec: istore 10
      // 5ee: goto 1b4
      // 5f1: ldc2_w -1894105460
      // 5f4: l2i
      // 5f5: ldc_w -1594590656
      // 5f8: ixor
      // 5f9: ldc_w -1242366551
      // 5fc: i2l
      // 5fd: ldc_w -289239633
      // 600: i2l
      // 601: lxor
      // 602: l2i
      // 603: iadd
      // 604: ldc_w -787780832
      // 607: i2l
      // 608: ldc_w 976384444
      // 60b: i2l
      // 60c: lxor
      // 60d: l2i
      // 60e: ixor
      // 60f: ldc2_w -1184834884
      // 612: l2i
      // 613: ldc_w 534100712
      // 616: ixor
      // 617: ixor
      // 618: ldc_w 1359623289
      // 61b: i2l
      // 61c: ldc_w 353201894
      // 61f: i2l
      // 620: lxor
      // 621: l2i
      // 622: ixor
      // 623: istore 10
      // 625: goto 1b4
      // 628: ldc2_w 327469564
      // 62b: l2i
      // 62c: ldc_w 103571561
      // 62f: ixor
      // 630: ldc2_w -12819110
      // 633: l2i
      // 634: ldc_w 561117292
      // 637: ixor
      // 638: invokestatic java/lang/Math.max (II)I
      // 63b: ldc_w 2020617093
      // 63e: i2l
      // 63f: ldc_w -773046279
      // 642: i2l
      // 643: lxor
      // 644: l2i
      // 645: invokestatic java/lang/Math.max (II)I
      // 648: ldc_w -1901337448
      // 64b: i2l
      // 64c: ldc_w 429316489
      // 64f: i2l
      // 650: lxor
      // 651: l2i
      // 652: ixor
      // 653: istore 10
      // 655: goto 1b4
      // 658: ldc2_w -1252971452
      // 65b: l2i
      // 65c: ldc_w -803985811
      // 65f: ixor
      // 660: ldc_w 349452387
      // 663: i2l
      // 664: ldc_w 1349232218
      // 667: i2l
      // 668: lxor
      // 669: l2i
      // 66a: isub
      // 66b: ldc_w 1536524533
      // 66e: i2l
      // 66f: ldc_w -965060712
      // 672: i2l
      // 673: lxor
      // 674: l2i
      // 675: isub
      // 676: istore 10
      // 678: goto 1b4
      // 67b: ldc_w -1721636508
      // 67e: i2l
      // 67f: ldc_w -1932967695
      // 682: i2l
      // 683: lxor
      // 684: l2i
      // 685: istore 10
      // 687: iload 10
      // 689: ldc2_w 1808498082
      // 68c: l2i
      // 68d: ldc_w -236965003
      // 690: ixor
      // 691: invokestatic com/nnpg/aliceclient/access/b/jL.x (II)I
      // 694: istore 10
      // 696: goto 1b4
      // 699: ldc_w -861969690
      // 69c: i2l
      // 69d: ldc_w -377382588
      // 6a0: i2l
      // 6a1: lxor
      // 6a2: l2i
      // 6a3: istore 10
      // 6a5: iload 10
      // 6a7: ldc_w -562818792
      // 6aa: i2l
      // 6ab: ldc_w 1159943576
      // 6ae: i2l
      // 6af: lxor
      // 6b0: l2i
      // 6b1: invokestatic com/nnpg/aliceclient/access/b/jL.y (II)I
      // 6b4: istore 10
      // 6b6: goto 1f4
      // 6b9: ldc_w -826291414
      // 6bc: i2l
      // 6bd: ldc_w -1812983214
      // 6c0: i2l
      // 6c1: lxor
      // 6c2: l2i
      // 6c3: istore 10
      // 6c5: iload 10
      // 6c7: ldc_w 190284220
      // 6ca: invokestatic com/nnpg/aliceclient/access/b/jL.z (II)I
      // 6cd: istore 10
      // 6cf: goto 1f4
      // 6d2: ldc_w -1824875757
      // 6d5: i2l
      // 6d6: ldc_w -638132809
      // 6d9: i2l
      // 6da: lxor
      // 6db: l2i
      // 6dc: istore 10
      // 6de: iload 10
      // 6e0: ldc2_w 330716836
      // 6e3: l2i
      // 6e4: ldc_w -1778659889
      // 6e7: ixor
      // 6e8: invokestatic com/nnpg/aliceclient/access/b/jL.A (II)I
      // 6eb: istore 10
      // 6ed: goto 1f4
      // 6f0: ldc2_w 174788407
      // 6f3: l2i
      // 6f4: ldc_w 1462031951
      // 6f7: ixor
      // 6f8: istore 10
      // 6fa: iload 10
      // 6fc: ldc_w -1293484422
      // 6ff: i2l
      // 700: ldc_w 1290321252
      // 703: i2l
      // 704: lxor
      // 705: l2i
      // 706: invokestatic com/nnpg/aliceclient/access/b/jL.B (II)I
      // 709: istore 10
      // 70b: goto 1f4
      // 70e: ldc_w 623358417
      // 711: i2l
      // 712: ldc_w -1383635898
      // 715: i2l
      // 716: lxor
      // 717: l2i
      // 718: ldc_w 498615228
      // 71b: i2l
      // 71c: ldc_w -1623448738
      // 71f: i2l
      // 720: lxor
      // 721: l2i
      // 722: isub
      // 723: ldc_w 338774888
      // 726: i2l
      // 727: ldc_w -52609429
      // 72a: i2l
      // 72b: lxor
      // 72c: l2i
      // 72d: iadd
      // 72e: istore 10
      // 730: goto 1f4
      // 733: ldc2_w -639302514
      // 736: l2i
      // 737: ldc_w -2069176842
      // 73a: ixor
      // 73b: ldc2_w -1123799844
      // 73e: l2i
      // 73f: ldc_w 1935360459
      // 742: ixor
      // 743: imul
      // 744: ldc2_w -2085653701
      // 747: l2i
      // 748: ldc_w -907330746
      // 74b: ixor
      // 74c: ixor
      // 74d: istore 10
      // 74f: goto 1f4
      // 752: ldc_w 776500865
      // 755: i2l
      // 756: ldc_w -1735405808
      // 759: i2l
      // 75a: lxor
      // 75b: l2i
      // 75c: istore 10
      // 75e: iload 10
      // 760: ldc_w 431638598
      // 763: i2l
      // 764: ldc_w -256364002
      // 767: i2l
      // 768: lxor
      // 769: l2i
      // 76a: invokestatic com/nnpg/aliceclient/access/b/jL.C (II)I
      // 76d: istore 10
      // 76f: goto 184
      // 772: ldc2_w -1165930758
      // 775: l2i
      // 776: ldc_w -1487506264
      // 779: ixor
      // 77a: ldc2_w -532962145
      // 77d: l2i
      // 77e: ldc_w 486862570
      // 781: ixor
      // 782: imul
      // 783: ldc_w -2055785291
      // 786: i2l
      // 787: ldc_w -1645521452
      // 78a: i2l
      // 78b: lxor
      // 78c: l2i
      // 78d: imul
      // 78e: ldc2_w -143369941
      // 791: l2i
      // 792: ldc_w -630769863
      // 795: ixor
      // 796: invokestatic java/lang/Math.max (II)I
      // 799: ldc_w -1725574398
      // 79c: isub
      // 79d: istore 10
      // 79f: goto 1dc
      // try (27 -> 34): 838 null
      // try (35 -> 76): 838 null
      // try (77 -> 81): 838 null
      // try (91 -> 104): 855 null
      // try (113 -> 115): 855 null
   }

   private void d(long param1, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 715576433
      // 003: ldc_w 1539308954
      // 006: i2l
      // 007: ldc_w -1812970573
      // 00a: i2l
      // 00b: lxor
      // 00c: l2i
      // 00d: imul
      // 00e: ldc2_w -1291458735
      // 011: l2i
      // 012: ldc_w -1559104583
      // 015: ixor
      // 016: iadd
      // 017: ldc_w -587778079
      // 01a: i2l
      // 01b: ldc_w -736940853
      // 01e: i2l
      // 01f: lxor
      // 020: l2i
      // 021: isub
      // 022: ldc_w 1057935160
      // 025: i2l
      // 026: ldc_w 302876969
      // 029: i2l
      // 02a: lxor
      // 02b: l2i
      // 02c: ixor
      // 02d: istore 8
      // 02f: goto 0e0
      // 032: aload 0
      // 033: dup
      // 034: astore 5
      // 036: monitorenter
      // 037: goto 22e
      // 03a: aload 0
      // 03b: getfield com/nnpg/aliceclient/access/b/oQ.i Z
      // 03e: ifne 25c
      // 041: goto 28f
      // 044: aload 0
      // 045: getfield com/nnpg/aliceclient/access/b/oQ.h J
      // 048: lload 1
      // 049: lcmp
      // 04a: ifeq 2bd
      // 04d: goto 2e9
      // 050: aload 5
      // 052: monitorexit
      // 053: goto 307
      // 056: return
      // 057: aload 0
      // 058: dup
      // 059: getfield com/nnpg/aliceclient/access/b/oQ.h J
      // 05c: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 05f: bipush 16
      // 061: aaload
      // 062: bipush 32
      // 064: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 067: ldc2_w -6272888562540616921
      // 06a: lxor
      // 06b: ladd
      // 06c: putfield com/nnpg/aliceclient/access/b/oQ.h J
      // 06f: aload 0
      // 070: lload 3
      // 071: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.n (J)V, ()V ]
      // 076: invokestatic com/nnpg/aliceclient/access/b/oQ.e (Ljava/lang/Runnable;)V
      // 079: goto 342
      // 07c: aload 0
      // 07d: getfield com/nnpg/aliceclient/access/b/oQ.d Lcom/nnpg/aliceclient/access/b/nO;
      // 080: invokevirtual com/nnpg/aliceclient/access/b/nO.m ()V
      // 083: goto 382
      // 086: goto 3ae
      // 089: astore 6
      // 08b: getstatic com/nnpg/aliceclient/access/b/oQ.a Ljava/lang/System$Logger;
      // 08e: getstatic java/lang/System$Logger$Level.WARNING Ljava/lang/System$Logger$Level;
      // 091: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 094: bipush 18
      // 096: aaload
      // 097: invokeinterface java/lang/System$Logger.log (Ljava/lang/System$Logger$Level;Ljava/lang/String;)V 3
      // 09c: goto 3ce
      // 09f: aload 5
      // 0a1: monitorexit
      // 0a2: goto 3ec
      // 0a5: goto 42b
      // 0a8: astore 7
      // 0aa: aload 5
      // 0ac: monitorexit
      // 0ad: goto 44e
      // 0b0: aload 7
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield com/nnpg/aliceclient/access/b/oQ.f Ljava/util/concurrent/Executor;
      // 0b7: aload 0
      // 0b8: lload 1
      // 0b9: invokedynamic run (Lcom/nnpg/aliceclient/access/b/oQ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/oQ.m (J)V, ()V ]
      // 0be: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 0c3: goto 46e
      // 0c6: goto 48c
      // 0c9: astore 5
      // 0cb: getstatic com/nnpg/aliceclient/access/b/oQ.a Ljava/lang/System$Logger;
      // 0ce: getstatic java/lang/System$Logger$Level.WARNING Ljava/lang/System$Logger$Level;
      // 0d1: getstatic com/nnpg/aliceclient/access/b/oQ.m [Ljava/lang/String;
      // 0d4: bipush 17
      // 0d6: aaload
      // 0d7: invokeinterface java/lang/System$Logger.log (Ljava/lang/System$Logger$Level;Ljava/lang/String;)V 3
      // 0dc: goto 4ad
      // 0df: return
      // 0e0: iload 8
      // 0e2: tableswitch -176 -1452172347 -1452172346 166 -176
      // 0f8: iload 8
      // 0fa: tableswitch -192 334974063 334974074 -170 -85 -182 -91 -116 -71 184 -163 -192 -164 -126 -52
      // 138: iload 8
      // 13a: tableswitch -177 -969757184 -969757181 162 -146 -177 -113
      // 158: iload 8
      // 15a: tableswitch -170 -248501256 -248501255 208 -170
      // 170: iload 8
      // 172: tableswitch -147 53499960 53499961 -147 185
      // 188: nop
      // 189: ldc2_w 509109942
      // 18c: l2i
      // 18d: ldc_w 567830198
      // 190: ixor
      // 191: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 194: ldc_w -961265326
      // 197: i2l
      // 198: ldc_w -114015918
      // 19b: i2l
      // 19c: lxor
      // 19d: l2i
      // 19e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1a1: ldc_w 127135696
      // 1a4: i2l
      // 1a5: ldc_w 127135696
      // 1a8: i2l
      // 1a9: lxor
      // 1aa: l2i
      // 1ab: invokestatic com/nnpg/aliceclient/bridge/builtin/FovBridge.fov (FFZ)F
      // 1ae: pop
      // 1af: goto 032
      // 1b2: ldc_w 1077509872
      // 1b5: i2l
      // 1b6: ldc_w 49381104
      // 1b9: i2l
      // 1ba: lxor
      // 1bb: l2i
      // 1bc: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1bf: ldc2_w -2112560912
      // 1c2: l2i
      // 1c3: ldc_w -1122705168
      // 1c6: ixor
      // 1c7: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1ca: ldc_w -1541051170
      // 1cd: i2l
      // 1ce: ldc_w -1692046114
      // 1d1: i2l
      // 1d2: lxor
      // 1d3: l2i
      // 1d4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1d7: invokestatic com/nnpg/aliceclient/access/b/uw.d (FFF)Z
      // 1da: pop
      // 1db: return
      // 1dc: nop
      // 1dd: ldc2_w 1444064098
      // 1e0: l2i
      // 1e1: ldc_w 1444064098
      // 1e4: ixor
      // 1e5: ldc2_w 2038654214
      // 1e8: l2i
      // 1e9: ldc_w 2038654222
      // 1ec: ixor
      // 1ed: ldc2_w -2116316450
      // 1f0: l2i
      // 1f1: ldc_w -2116316486
      // 1f4: ixor
      // 1f5: ldc_w 995418998
      // 1f8: i2l
      // 1f9: ldc_w -995418999
      // 1fc: i2l
      // 1fd: lxor
      // 1fe: l2i
      // 1ff: bipush 0
      // 200: ldc2_w -243208059
      // 203: l2i
      // 204: ldc_w -243208055
      // 207: ixor
      // 208: invokestatic com/nnpg/aliceclient/access/b/eH.V (IIIIII)I
      // 20b: pop
      // 20c: ldc2_w 1001796824
      // 20f: l2i
      // 210: ldc_w -2079923340
      // 213: ixor
      // 214: istore 8
      // 216: iload 8
      // 218: ldc_w 105405232
      // 21b: i2l
      // 21c: ldc_w 2097049972
      // 21f: i2l
      // 220: lxor
      // 221: l2i
      // 222: invokestatic com/nnpg/aliceclient/access/b/jL.D (II)I
      // 225: istore 8
      // 227: goto 138
      // 22a: return
      // 22b: nop
      // 22c: aconst_null
      // 22d: athrow
      // 22e: ldc2_w -2046638823
      // 231: l2i
      // 232: ldc_w 934309258
      // 235: ixor
      // 236: ldc_w 1305688320
      // 239: i2l
      // 23a: ldc_w 1534605125
      // 23d: i2l
      // 23e: lxor
      // 23f: l2i
      // 240: imul
      // 241: ldc2_w -2112391692
      // 244: l2i
      // 245: ldc_w 80977299
      // 248: ixor
      // 249: invokestatic java/lang/Math.max (II)I
      // 24c: ldc_w 980532579
      // 24f: i2l
      // 250: ldc_w -387411893
      // 253: i2l
      // 254: lxor
      // 255: l2i
      // 256: isub
      // 257: istore 8
      // 259: goto 0f8
      // 25c: ldc2_w -975787568
      // 25f: l2i
      // 260: ldc_w -720794040
      // 263: ixor
      // 264: ldc2_w -1788002955
      // 267: l2i
      // 268: ldc_w -376952136
      // 26b: ixor
      // 26c: imul
      // 26d: ldc2_w -98080126
      // 270: l2i
      // 271: ldc_w -98080115
      // 274: ixor
      // 275: idiv
      // 276: ldc_w 1825870304
      // 279: i2l
      // 27a: ldc_w 681687983
      // 27d: i2l
      // 27e: lxor
      // 27f: l2i
      // 280: ixor
      // 281: ldc2_w -2031564543
      // 284: l2i
      // 285: ldc_w 677226766
      // 288: ixor
      // 289: ixor
      // 28a: istore 8
      // 28c: goto 0f8
      // 28f: ldc_w -1398691354
      // 292: i2l
      // 293: ldc_w 956343061
      // 296: i2l
      // 297: lxor
      // 298: l2i
      // 299: ldc_w 1888025337
      // 29c: i2l
      // 29d: ldc_w 1281618682
      // 2a0: i2l
      // 2a1: lxor
      // 2a2: l2i
      // 2a3: invokestatic java/lang/Math.max (II)I
      // 2a6: ldc2_w 1145754209
      // 2a9: l2i
      // 2aa: ldc_w 1653776731
      // 2ad: ixor
      // 2ae: ixor
      // 2af: ldc2_w -962582217
      // 2b2: l2i
      // 2b3: ldc_w 1063516175
      // 2b6: ixor
      // 2b7: iadd
      // 2b8: istore 8
      // 2ba: goto 0f8
      // 2bd: ldc2_w 1769496952
      // 2c0: l2i
      // 2c1: ldc_w 48173567
      // 2c4: ixor
      // 2c5: ldc_w 858984693
      // 2c8: i2l
      // 2c9: ldc_w 583646866
      // 2cc: i2l
      // 2cd: lxor
      // 2ce: l2i
      // 2cf: iadd
      // 2d0: ldc_w 1790472168
      // 2d3: i2l
      // 2d4: ldc_w -1997740083
      // 2d7: i2l
      // 2d8: lxor
      // 2d9: l2i
      // 2da: iadd
      // 2db: ldc2_w -603993893
      // 2de: l2i
      // 2df: ldc_w 1879010744
      // 2e2: ixor
      // 2e3: iadd
      // 2e4: istore 8
      // 2e6: goto 0f8
      // 2e9: ldc_w 1619960288
      // 2ec: i2l
      // 2ed: ldc_w 1884391032
      // 2f0: i2l
      // 2f1: lxor
      // 2f2: l2i
      // 2f3: istore 8
      // 2f5: iload 8
      // 2f7: ldc2_w -1772959851
      // 2fa: l2i
      // 2fb: ldc_w -383976373
      // 2fe: ixor
      // 2ff: invokestatic com/nnpg/aliceclient/access/b/jL.E (II)I
      // 302: istore 8
      // 304: goto 0f8
      // 307: ldc_w 608959165
      // 30a: i2l
      // 30b: ldc_w -790972049
      // 30e: i2l
      // 30f: lxor
      // 310: l2i
      // 311: ldc_w -782015870
      // 314: i2l
      // 315: ldc_w -782015868
      // 318: i2l
      // 319: lxor
      // 31a: l2i
      // 31b: idiv
      // 31c: ldc2_w -1275526214
      // 31f: l2i
      // 320: ldc_w -1275526209
      // 323: ixor
      // 324: idiv
      // 325: ldc_w -1789209867
      // 328: i2l
      // 329: ldc_w -1864406489
      // 32c: i2l
      // 32d: lxor
      // 32e: l2i
      // 32f: invokestatic java/lang/Math.max (II)I
      // 332: ldc_w 438513092
      // 335: i2l
      // 336: ldc_w 340967010
      // 339: i2l
      // 33a: lxor
      // 33b: l2i
      // 33c: iadd
      // 33d: istore 8
      // 33f: goto 0f8
      // 342: ldc2_w 1818025029
      // 345: l2i
      // 346: ldc_w -800551894
      // 349: ixor
      // 34a: ldc_w 919862139
      // 34d: i2l
      // 34e: ldc_w 223136309
      // 351: i2l
      // 352: lxor
      // 353: l2i
      // 354: iadd
      // 355: ldc_w -1830811684
      // 358: i2l
      // 359: ldc_w 56786939
      // 35c: i2l
      // 35d: lxor
      // 35e: l2i
      // 35f: imul
      // 360: ldc2_w -833269202
      // 363: l2i
      // 364: ldc_w 416450929
      // 367: ixor
      // 368: iadd
      // 369: ldc2_w -1410629972
      // 36c: l2i
      // 36d: ldc_w -1469260572
      // 370: ixor
      // 371: isub
      // 372: ldc_w -2043529980
      // 375: i2l
      // 376: ldc_w -152993133
      // 379: i2l
      // 37a: lxor
      // 37b: l2i
      // 37c: iadd
      // 37d: istore 8
      // 37f: goto 0f8
      // 382: ldc2_w -41221251
      // 385: l2i
      // 386: ldc_w 1433094407
      // 389: ixor
      // 38a: ldc_w 39098954
      // 38d: i2l
      // 38e: ldc_w 9783010
      // 391: i2l
      // 392: lxor
      // 393: l2i
      // 394: isub
      // 395: ldc2_w 1672535394
      // 398: l2i
      // 399: ldc_w 1672535397
      // 39c: ixor
      // 39d: idiv
      // 39e: ldc_w 342871519
      // 3a1: i2l
      // 3a2: ldc_w -189764942
      // 3a5: i2l
      // 3a6: lxor
      // 3a7: l2i
      // 3a8: ixor
      // 3a9: istore 8
      // 3ab: goto 0f8
      // 3ae: ldc_w -843635739
      // 3b1: i2l
      // 3b2: ldc_w -830145879
      // 3b5: i2l
      // 3b6: lxor
      // 3b7: l2i
      // 3b8: istore 8
      // 3ba: iload 8
      // 3bc: ldc_w 987511866
      // 3bf: i2l
      // 3c0: ldc_w 90656516
      // 3c3: i2l
      // 3c4: lxor
      // 3c5: l2i
      // 3c6: invokestatic com/nnpg/aliceclient/access/b/jL.F (II)I
      // 3c9: istore 8
      // 3cb: goto 0f8
      // 3ce: ldc_w -1517019071
      // 3d1: i2l
      // 3d2: ldc_w -1498941171
      // 3d5: i2l
      // 3d6: lxor
      // 3d7: l2i
      // 3d8: istore 8
      // 3da: iload 8
      // 3dc: ldc2_w 134123876
      // 3df: l2i
      // 3e0: ldc_w 44064946
      // 3e3: ixor
      // 3e4: invokestatic com/nnpg/aliceclient/access/b/jL.G (II)I
      // 3e7: istore 8
      // 3e9: goto 0f8
      // 3ec: ldc_w -855481457
      // 3ef: i2l
      // 3f0: ldc_w 148911118
      // 3f3: i2l
      // 3f4: lxor
      // 3f5: l2i
      // 3f6: ldc_w -368737957
      // 3f9: i2l
      // 3fa: ldc_w -1600487873
      // 3fd: i2l
      // 3fe: lxor
      // 3ff: l2i
      // 400: invokestatic java/lang/Math.max (II)I
      // 403: ldc2_w -1051450390
      // 406: l2i
      // 407: ldc_w 1589605361
      // 40a: ixor
      // 40b: imul
      // 40c: ldc_w -883561682
      // 40f: i2l
      // 410: ldc_w -1065315053
      // 413: i2l
      // 414: lxor
      // 415: l2i
      // 416: isub
      // 417: ldc_w -886713132
      // 41a: ixor
      // 41b: ldc_w -1218946060
      // 41e: i2l
      // 41f: ldc_w 936461023
      // 422: i2l
      // 423: lxor
      // 424: l2i
      // 425: isub
      // 426: istore 8
      // 428: goto 0f8
      // 42b: ldc_w -1733402177
      // 42e: i2l
      // 42f: ldc_w -588376172
      // 432: i2l
      // 433: lxor
      // 434: l2i
      // 435: ldc2_w 266085801
      // 438: l2i
      // 439: ldc_w -1078702765
      // 43c: ixor
      // 43d: iadd
      // 43e: ldc_w -754778797
      // 441: i2l
      // 442: ldc_w -867397604
      // 445: i2l
      // 446: lxor
      // 447: l2i
      // 448: iadd
      // 449: istore 8
      // 44b: goto 0f8
      // 44e: ldc_w 846037066
      // 451: i2l
      // 452: ldc_w -1733462324
      // 455: i2l
      // 456: lxor
      // 457: l2i
      // 458: istore 8
      // 45a: iload 8
      // 45c: ldc_w -878896378
      // 45f: i2l
      // 460: ldc_w -561483441
      // 463: i2l
      // 464: lxor
      // 465: l2i
      // 466: invokestatic com/nnpg/aliceclient/access/b/jL.H (II)I
      // 469: istore 8
      // 46b: goto 158
      // 46e: ldc_w 681596923
      // 471: i2l
      // 472: ldc_w -2066807150
      // 475: i2l
      // 476: lxor
      // 477: l2i
      // 478: istore 8
      // 47a: iload 8
      // 47c: ldc2_w 1736761061
      // 47f: l2i
      // 480: ldc_w -1072337762
      // 483: ixor
      // 484: invokestatic com/nnpg/aliceclient/access/b/jL.I (II)I
      // 487: istore 8
      // 489: goto 0f8
      // 48c: ldc2_w 1198194651
      // 48f: l2i
      // 490: ldc_w 1488839352
      // 493: ixor
      // 494: ldc2_w -2104826709
      // 497: l2i
      // 498: ldc_w -1391623021
      // 49b: ixor
      // 49c: ixor
      // 49d: ldc_w 1403350085
      // 4a0: i2l
      // 4a1: ldc_w 2122664294
      // 4a4: i2l
      // 4a5: lxor
      // 4a6: l2i
      // 4a7: isub
      // 4a8: istore 8
      // 4aa: goto 170
      // 4ad: ldc_w 135305116
      // 4b0: i2l
      // 4b1: ldc_w 398953215
      // 4b4: i2l
      // 4b5: lxor
      // 4b6: l2i
      // 4b7: istore 8
      // 4b9: iload 8
      // 4bb: ldc2_w -1409301076
      // 4be: l2i
      // 4bf: ldc_w 1784500651
      // 4c2: ixor
      // 4c3: invokestatic com/nnpg/aliceclient/access/b/jL.J (II)I
      // 4c6: istore 8
      // 4c8: goto 170
      // 4cb: ldc2_w -1488332794
      // 4ce: l2i
      // 4cf: ldc_w -1626747562
      // 4d2: ixor
      // 4d3: istore 8
      // 4d5: iload 8
      // 4d7: ldc_w -157372545
      // 4da: i2l
      // 4db: ldc_w 161229907
      // 4de: i2l
      // 4df: lxor
      // 4e0: l2i
      // 4e1: invokestatic com/nnpg/aliceclient/access/b/jL.K (II)I
      // 4e4: istore 8
      // 4e6: goto 138
      // 4e9: ldc2_w 1810512819
      // 4ec: l2i
      // 4ed: ldc_w 37716241
      // 4f0: ixor
      // 4f1: ldc_w 47349022
      // 4f4: i2l
      // 4f5: ldc_w -137347447
      // 4f8: i2l
      // 4f9: lxor
      // 4fa: l2i
      // 4fb: ixor
      // 4fc: ldc2_w 1778253107
      // 4ff: l2i
      // 500: ldc_w 225883450
      // 503: ixor
      // 504: invokestatic java/lang/Math.max (II)I
      // 507: ldc2_w -1618630665
      // 50a: l2i
      // 50b: ldc_w -29837033
      // 50e: ixor
      // 50f: ixor
      // 510: ldc_w 2111053789
      // 513: i2l
      // 514: ldc_w -1093605579
      // 517: i2l
      // 518: lxor
      // 519: l2i
      // 51a: ixor
      // 51b: istore 8
      // 51d: goto 138
      // 520: ldc2_w -1671125209
      // 523: l2i
      // 524: ldc_w -2057540894
      // 527: ixor
      // 528: istore 8
      // 52a: iload 8
      // 52c: ldc_w -264893956
      // 52f: i2l
      // 530: ldc_w -682012255
      // 533: i2l
      // 534: lxor
      // 535: l2i
      // 536: invokestatic com/nnpg/aliceclient/access/b/jL.L (II)I
      // 539: istore 8
      // 53b: goto 138
      // try (65 -> 69): 571 java/lang/Throwable
      // try (34 -> 47): 586 null
      // try (48 -> 81): 586 null
      // try (82 -> 86): 586 null
      // try (88 -> 95): 616 java/lang/Throwable
   }

   private static void e(Runnable var0) {
      int var2 = 396777357 + (-1345262772);

      label27:
      while (true) {
         switch (var2) {
            case -948485415:
            default:
               try {
                  var0.run();
               } catch (Throwable var3) {
                  var2 = Math.max(Math.max(1806362834, 721576026), -1027225059)
                        / (12)
                     + (1227668829)
                     - 1094146497;

                  while (true) {
                     switch (var2) {
                        case 284052567:
                           bi.s(
                              -1,
                              255,
                              Double.longBitsToDouble(Long.parseUnsignedLong("7qb8paqfsvfs", 32) ^ 4330607736522702332L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5r9d3rh7lpi11", 32) ^ -7095522521279313887L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8amjn88j1u6fj", 32) ^ -4215801075181086221L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("bcmcogjbdba6d", 32) ^ 696255313712883917L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("52t71jo5naq1h", 32) ^ 1247745165694953521L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8b1i78vppm4fg", 32) ^ 5012021809665217008L)
                           );
                           var2 = ((-874465114) - (-1773784146) ^ -614985559)
                              - 1848589091;
                           break;
                        case 284052568:
                        default:
                           a.log(Level.WARNING, "Payload progress update failed");
                           var2 = Math.max(-2116173929, -1924277533) + -1328307088
                              ^ -111788657;
                           continue label27;
                     }
                  }
               }

               var2 = 954022669
                  ^ 897289651
                  ^ -684441503
                  ^ -794630933
                  ^ -850964242;
               break;
            case -948485414:
               var2 = Math.max(-2116173929, -1924277533) + -1328307088 ^ -111788657;
               break;
            case -948485413:
               return;
            case -948485412:
               return;
         }
      }
   }

   private synchronized boolean f(long var1) {
      int var3 = -582223504;
      var3 = jL.o(var3, -427959164);

      int var10000;
      label30:
      while (true) {
         switch (var3) {
            case -1819344003:
               var10000 = 1;
               var3 = Math.max(
                        (2008999797) / (2) + 1112639385, -31408630
                     )
                     + (592990537)
                  ^ -1464773612;
               break label30;
            case -1819344002:
               if (this.h == var1) {
                  var3 = -230606723;
                  var3 = jL.n(var3, 1140765144);
               } else {
                  var3 = -239604957;
                  var3 = jL.m(var3, 1667467014);
               }
               break;
            case -1819344001:
               if (this.d.k()) {
                  var3 = 959393383 + -604514902 + (2120744812);
               } else {
                  var3 = -239604957 - 1836344484 - (-400712511) + -144107069;
               }
               break;
            case -1819344000:
            default:
               if (!this.i) {
                  var3 = -1229269061;
                  var3 = jL.l(var3, 1579604901);
               } else {
                  var3 = -239604957;
                  var3 = jL.k(var3, 1665947575);
               }
               break;
            case -1819343998:
               AutoReconnectBridge.showButtons();
               bB.p(
                  (boolean)(1),
                  Float.intBitsToFloat(-1082130432),
                  7062,
                  3
               );
            case -1819343999:
               var10000 = 0;
               var3 = Math.max(
                        (2008999797) / 2 + (1112639385), -31408630
                     )
                     + 592990537
                  ^ -1464773612;
               break label30;
         }
      }

      switch (var3) {
         case 154671239:
            return (boolean)((int)1233615317L ^ true);
         case 154671240:
         default:
            return (boolean)var10000;
      }
   }

   private void g() {
      int var6 = Math.max(2084897916 / 7, 477907114) / 11
         ^ 1516232182;

      while (true) {
         switch (var6) {
            case 1489580705:
               cR.g(100, 100, (boolean)(0));
               return;
            case 1489580706:
               return;
            case 1489580707:
            default:
               if (this.j.isEmpty()) {
                  var6 = Math.max(206104517, 323133513) * -704621841
                        - (1179365779)
                        + (-1736800442)
                     ^ -227481224;
               } else {
                  var6 = 1238134833;
                  var6 = jL.M(var6, 785720051);
               }
               break;
            case 1489580708:
               List var1 = this.j;
               boolean var2 = this.l;
               this.j = List.of();
               this.l = (boolean)(0);
               IllegalStateException var3 = null;
               int var4 = var1.size() - (1);
               var6 = Math.max((1014211307) + 351970814, 2014187431)
                        / (12)
                     - (1648074965)
                  ^ -521482297;

               label61:
               while (true) {
                  switch (var6) {
                     case 1194280157:
                        var4--;
                        var6 = 1014211307;
                        var6 = jL.R(var6, 491123108);
                        break;
                     case 1194280158:
                        throw var3;
                     case 1194280159:
                        var6 = (
                              -1877086321 * (1657635135) - -1607085580
                                 ^ -1503623517
                           )
                           - (-556567871);
                        break;
                     case 1194280160:
                        if (var3 != null) {
                           var6 = ((-1119854454) + (-1079364187) ^ 188730288)
                              + (-816191681);
                        } else {
                           var6 = -94129521 - -1288409684;
                        }
                        break;
                     case 1194280161:
                        try {
                           this.g.get().removeDelivered((Module)var1.get(var4), var2);
                        } catch (RuntimeException | LinkageError var7) {
                           var6 = 61189933;
                           var6 = jL.S(var6, 1873470887);
                           switch (var6) {
                              case 1990796052:
                                 throw null;
                              case 1990796053:
                              default:
                                 if (var3 == null) {
                                    var6 = -571254505 - (23923197) + (342228643);
                                 } else {
                                    var6 = 944598162;
                                    var6 = jL.P(var6, -243333621);
                                 }

                                 while (true) {
                                    switch (var6) {
                                       case -252949059:
                                       default:
                                          var3 = new IllegalStateException("Payload cleanup failed", var7);
                                          var6 = -1877086321;
                                          var6 = jL.Q(var6, -1623907828);
                                          continue label61;
                                       case -252949058:
                                          var3.addSuppressed(var7);
                                          var6 = (
                                                (-1877086321) * 1657635135 - -1607085580
                                                   ^ -1503623517
                                             )
                                             - (-556567871);
                                          continue label61;
                                       case -252949057:
                                          vE.e(9, 0, 2);
                                          oZ.c();
                                          var6 = (362754003) * (513291165) * -1922650673
                                             - (1907712734)
                                             + (529144956)
                                             + (1722635958);
                                    }
                                 }
                           }
                        }

                        var6 = Math.max(-806654495, -1103093807)
                           + (-666980469)
                           + (-1627052173);
                        break;
                     case 1194280162:
                        return;
                     case 1194280163:
                        return;
                     case 1194280164:
                     default:
                        if (var4 >= 0) {
                           var6 = -1390947466;
                           var6 = jL.O(var6, -1520865062);
                        } else {
                           var6 = 619058310;
                           var6 = jL.N(var6, 583221348);
                        }
                  }
               }
         }
      }
   }

}
