package com.nnpg.aliceclient.access.b;

import com.google.gson.JsonElement;
import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import com.nnpg.aliceclient.bridge.HandViewBridge;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.builtin.FarmBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.utils.ChatUtils;
import com.nnpg.aliceclient.utils.DamageUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.LongSupplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class eG implements jy {
   public static final String a;
   public static final String b;
   public static final String c;
   private static final Logger d = LoggerFactory.getLogger("ALICE Access");
   private static final SecureRandom e = new SecureRandom();
   private static final int f = 80;
   public static final Set<String> g = Set.of("installation_revoked", "entitlement_revoked", "entitlement_expired");
   public static final long h = 120000L;
   private final Executor i;
   private final gd j;
   private final kw k;
   private final jv l;
   private final da m;
   private final sl n;
   private final gj o;
   private final fe p;
   private final nI q;
   private final jx r;
   private final String s;
   private final eo t;
   private final Random u;
   private final LongSupplier v;
   private final ScheduledExecutorService w;
   private volatile ub x = ub.a;
   private volatile String y = "";
   private volatile String z;
   private volatile String A;
   private volatile boolean B;
   private final Object C = new Object();
   private long D;
   private long E;
   private final AtomicBoolean F = new AtomicBoolean();
   private boolean G;
   private gE H;
   private String I;
   private long J;
   private String K;
   private long L;
   private long M;
   private hH N;
   private boolean O;
   private boolean P;
   private int Q;
   private int R;
   private int S;
   private boolean T;
   private boolean U;
   private ScheduledFuture<?> V;
   private ScheduledFuture<?> W;
public eG(Executor var1, gd var2, kw var3, jv var4, da var5, Function<jy, sl> var6, gj var7, fe var8, nI var9, jx var10, String var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, eo.a(), e, () -> Instant.now().getEpochSecond());
   }

   public eG(
      Executor var1,
      gd var2,
      kw var3,
      jv var4,
      da var5,
      Function<jy, sl> var6,
      gj var7,
      fe var8,
      nI var9,
      jx var10,
      String var11,
      eo var12,
      Random var13,
      LongSupplier var14
   ) {
      this.i = Objects.requireNonNull(var1, "clientThread");
      this.j = Objects.requireNonNull(var2, "store");
      this.k = Objects.requireNonNull(var3, "keys");
      this.l = Objects.requireNonNull(var4, "challenge");
      this.m = Objects.requireNonNull(var5, "refresh");
      this.o = Objects.requireNonNull(var7, "gate");
      this.p = Objects.requireNonNull(var8, "modules");
      this.q = Objects.requireNonNull(var9, "payload");
      this.r = Objects.requireNonNull(var10, "clock");
      this.s = Objects.requireNonNull(var11, "runtimeId");
      this.t = Objects.requireNonNull(var12, "timing");
      this.u = Objects.requireNonNull(var13, "random");
      this.v = Objects.requireNonNull(var14, "wallClockSeconds");
      this.K = var11;
      this.w = Executors.newSingleThreadScheduledExecutor(var0 -> {
         Thread var1x = new Thread(var0, "ALICE-Access");
         var1x.setDaemon((boolean)((int)1299509902L ^ true));
         return var1x;
      });
      this.n = Objects.requireNonNull((sl)Objects.requireNonNull(var6, "heartbeatFactory").apply(this), "heartbeat");
   }

   public static String a() {
      byte[] var0 = new byte[32];
      e.nextBytes(var0);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   public void b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 1638353093
      // 003: i2l
      // 004: ldc_w -442720596
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -582485719
      // 00d: l2i
      // 00e: ldc_w -582485727
      // 011: ixor
      // 012: idiv
      // 013: ldc2_w 1723235795
      // 016: l2i
      // 017: ldc_w -2142160515
      // 01a: ixor
      // 01b: ixor
      // 01c: ldc2_w 785364232
      // 01f: l2i
      // 020: ldc_w -1163555002
      // 023: ixor
      // 024: isub
      // 025: istore 3
      // 026: goto 130
      // 029: aload 0
      // 02a: dup
      // 02b: astore 1
      // 02c: monitorenter
      // 02d: goto 3d6
      // 030: aload 0
      // 031: getfield com/nnpg/aliceclient/access/b/eG.G Z
      // 034: ifeq 3f3
      // 037: goto 410
      // 03a: aload 1
      // 03b: monitorexit
      // 03c: goto 444
      // 03f: return
      // 040: aload 0
      // 041: ldc2_w -337976641
      // 044: l2i
      // 045: ldc_w -337976642
      // 048: ixor
      // 049: putfield com/nnpg/aliceclient/access/b/eG.G Z
      // 04c: aload 1
      // 04d: monitorexit
      // 04e: goto 466
      // 051: goto 483
      // 054: astore 2
      // 055: aload 1
      // 056: monitorexit
      // 057: goto 49e
      // 05a: nop
      // 05b: ldc2_w -1866346395
      // 05e: l2i
      // 05f: ldc_w 801230949
      // 062: ixor
      // 063: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 066: fconst_1
      // 067: ldc2_w -1162945776
      // 06a: l2i
      // 06b: ldc_w -1162945776
      // 06e: ixor
      // 06f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 072: ldc_w -1023222861
      // 075: i2l
      // 076: ldc_w -2096964685
      // 079: i2l
      // 07a: lxor
      // 07b: l2i
      // 07c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 07f: invokestatic com/nnpg/aliceclient/access/b/mn.b (FFFF)Z
      // 082: pop
      // 083: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 086: sipush 215
      // 089: aaload
      // 08a: bipush 32
      // 08c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08f: ldc2_w -7748832889601224537
      // 092: lxor
      // 093: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 096: ldc2_w 343541146
      // 099: l2i
      // 09a: ldc_w 343541144
      // 09d: ixor
      // 09e: invokestatic com/nnpg/aliceclient/access/b/jn.c (DI)Ljava/lang/Integer;
      // 0a1: pop
      // 0a2: aload 2
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: getfield com/nnpg/aliceclient/access/b/eG.p Lcom/nnpg/aliceclient/access/b/fe;
      // 0a8: aload 0
      // 0a9: getfield com/nnpg/aliceclient/access/b/eG.o Lcom/nnpg/aliceclient/access/b/gj;
      // 0ac: invokeinterface com/nnpg/aliceclient/access/b/fe.installGate (Lcom/nnpg/aliceclient/core/module/ModuleGate;)V 2
      // 0b1: goto 4b7
      // 0b4: goto 4e8
      // 0b7: astore 1
      // 0b8: getstatic com/nnpg/aliceclient/access/b/eG.d Lorg/slf4j/Logger;
      // 0bb: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0be: sipush 211
      // 0c1: aaload
      // 0c2: aload 1
      // 0c3: invokevirtual java/lang/RuntimeException.toString ()Ljava/lang/String;
      // 0c6: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 0cb: aload 0
      // 0cc: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0cf: bipush 80
      // 0d1: aaload
      // 0d2: invokevirtual com/nnpg/aliceclient/access/b/eG.O (Ljava/lang/String;)V
      // 0d5: aload 0
      // 0d6: aload 0
      // 0d7: invokedynamic run (Lcom/nnpg/aliceclient/access/b/eG;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/eG.az ()V, ()V ]
      // 0dc: invokevirtual com/nnpg/aliceclient/access/b/eG.ab (Ljava/lang/Runnable;)V
      // 0df: return
      // 0e0: aload 0
      // 0e1: getstatic com/nnpg/aliceclient/access/b/ub.b Lcom/nnpg/aliceclient/access/b/ub;
      // 0e4: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0e7: sipush 216
      // 0ea: aaload
      // 0eb: invokevirtual com/nnpg/aliceclient/access/b/eG.Z (Lcom/nnpg/aliceclient/access/b/ub;Ljava/lang/String;)Z
      // 0ee: pop
      // 0ef: aconst_null
      // 0f0: astore 1
      // 0f1: goto 511
      // 0f4: aload 0
      // 0f5: getfield com/nnpg/aliceclient/access/b/eG.j Lcom/nnpg/aliceclient/access/b/gd;
      // 0f8: invokeinterface com/nnpg/aliceclient/access/b/gd.load ()Ljava/util/Optional; 1
      // 0fd: aconst_null
      // 0fe: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 101: checkcast com/nnpg/aliceclient/access/b/gE
      // 104: astore 1
      // 105: goto 52e
      // 108: goto 54c
      // 10b: astore 2
      // 10c: getstatic com/nnpg/aliceclient/access/b/eG.d Lorg/slf4j/Logger;
      // 10f: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 112: sipush 220
      // 115: aaload
      // 116: aload 2
      // 117: invokevirtual java/lang/Exception.toString ()Ljava/lang/String;
      // 11a: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 11f: goto 569
      // 122: aload 1
      // 123: astore 2
      // 124: aload 0
      // 125: aload 0
      // 126: aload 2
      // 127: invokedynamic run (Lcom/nnpg/aliceclient/access/b/eG;Lcom/nnpg/aliceclient/access/b/gE;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/eG.au (Lcom/nnpg/aliceclient/access/b/gE;)V, ()V ]
      // 12c: invokevirtual com/nnpg/aliceclient/access/b/eG.ab (Ljava/lang/Runnable;)V
      // 12f: return
      // 130: iload 3
      // 131: tableswitch -264 -2114583534 -2114583533 -264 223
      // 148: iload 3
      // 149: tableswitch -281 -319555774 -319555766 -271 -165 -248 -105 -149 -266 277 -281 -265
      // 17c: iload 3
      // 17d: tableswitch -297 668058092 668058093 -297 317
      // 194: iload 3
      // 195: tableswitch -243 -513222641 -513222640 -243 -315
      // 1ac: iload 3
      // 1ad: tableswitch -246 1891029945 1891029946 443 -246
      // 1c4: iload 3
      // 1c5: tableswitch -209 1583347879 1583347880 423 -209
      // 1dc: iload 3
      // 1dd: tableswitch -213 2000776642 2000776644 -187 -213 402
      // 1f8: iload 3
      // 1f9: tableswitch -238 -1268831231 -1268831230 -238 475
      // 210: ldc_w -1007377986
      // 213: i2l
      // 214: ldc_w -1007377985
      // 217: i2l
      // 218: lxor
      // 219: l2i
      // 21a: ldc2_w 2089005215
      // 21d: l2i
      // 21e: ldc_w 2089005214
      // 221: ixor
      // 222: bipush 5
      // 223: ldc2_w 1596597004
      // 226: l2i
      // 227: ldc_w 1596597005
      // 22a: ixor
      // 22b: ldc_w -647313591
      // 22e: i2l
      // 22f: ldc_w 647313590
      // 232: i2l
      // 233: lxor
      // 234: l2i
      // 235: ldc2_w -1793172945
      // 238: l2i
      // 239: ldc_w -1793172945
      // 23c: ixor
      // 23d: ldc_w 916324210
      // 240: i2l
      // 241: ldc_w -916307991
      // 244: i2l
      // 245: lxor
      // 246: l2i
      // 247: ldc_w 1851279756
      // 24a: i2l
      // 24b: ldc_w 1851279500
      // 24e: i2l
      // 24f: lxor
      // 250: l2i
      // 251: ldc2_w 886151168
      // 254: l2i
      // 255: ldc_w 886151168
      // 258: ixor
      // 259: invokestatic com/nnpg/aliceclient/access/b/jV.l (ZZIIIZIII)Ljava/lang/Boolean;
      // 25c: pop
      // 25d: return
      // 25e: nop
      // 25f: ldc2_w 1875648577
      // 262: l2i
      // 263: ldc_w -800317375
      // 266: ixor
      // 267: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 26a: ldc2_w 1478565300
      // 26d: l2i
      // 26e: ldc_w 404823476
      // 271: ixor
      // 272: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 275: invokestatic com/nnpg/aliceclient/access/b/rO.g (FF)Ljava/lang/Float;
      // 278: pop
      // 279: ldc2_w 574471476
      // 27c: l2i
      // 27d: ldc_w 665723938
      // 280: ixor
      // 281: ldc2_w -296630791
      // 284: l2i
      // 285: ldc_w 793617820
      // 288: ixor
      // 289: iadd
      // 28a: ldc_w 2080809850
      // 28d: i2l
      // 28e: ldc_w -267991750
      // 291: i2l
      // 292: lxor
      // 293: l2i
      // 294: ixor
      // 295: ldc_w 1616692324
      // 298: i2l
      // 299: ldc_w 1071550172
      // 29c: i2l
      // 29d: lxor
      // 29e: l2i
      // 29f: iadd
      // 2a0: ldc_w 1589618476
      // 2a3: i2l
      // 2a4: ldc_w -917359370
      // 2a7: i2l
      // 2a8: lxor
      // 2a9: l2i
      // 2aa: iadd
      // 2ab: ldc_w -1737092742
      // 2ae: i2l
      // 2af: ldc_w -388485857
      // 2b2: i2l
      // 2b3: lxor
      // 2b4: l2i
      // 2b5: iadd
      // 2b6: istore 3
      // 2b7: goto 148
      // 2ba: nop
      // 2bb: ldc_w 1607903946
      // 2be: i2l
      // 2bf: ldc_w 1607903946
      // 2c2: i2l
      // 2c3: lxor
      // 2c4: l2i
      // 2c5: ldc2_w 12893389
      // 2c8: l2i
      // 2c9: ldc_w 12893389
      // 2cc: ixor
      // 2cd: ldc_w -1638104151
      // 2d0: i2l
      // 2d1: ldc_w -1638104152
      // 2d4: i2l
      // 2d5: lxor
      // 2d6: l2i
      // 2d7: ldc2_w -2068200235
      // 2da: l2i
      // 2db: ldc_w -2068200235
      // 2de: ixor
      // 2df: invokestatic com/nnpg/aliceclient/access/b/rp.y (ZZZZ)Z
      // 2e2: pop
      // 2e3: ldc_w -1849845078
      // 2e6: i2l
      // 2e7: ldc_w -1371694422
      // 2ea: i2l
      // 2eb: lxor
      // 2ec: l2i
      // 2ed: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2f0: ldc_w -1367207377
      // 2f3: i2l
      // 2f4: ldc_w 285348399
      // 2f7: i2l
      // 2f8: lxor
      // 2f9: l2i
      // 2fa: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2fd: ldc2_w -576816955
      // 300: l2i
      // 301: ldc_w -501319483
      // 304: ixor
      // 305: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 308: ldc2_w -1271165917
      // 30b: l2i
      // 30c: ldc_w 1966836771
      // 30f: ixor
      // 310: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 313: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 316: sipush 221
      // 319: aaload
      // 31a: bipush 32
      // 31c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 31f: ldc2_w 6445745346791734509
      // 322: lxor
      // 323: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 326: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 329: sipush 219
      // 32c: aaload
      // 32d: bipush 32
      // 32f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 332: ldc2_w 8416581949508722245
      // 335: lxor
      // 336: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 339: ldc2_w 1132652598
      // 33c: l2i
      // 33d: ldc_w 1132652598
      // 340: ixor
      // 341: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 344: ldc2_w 1342768490
      // 347: l2i
      // 348: ldc_w 1342768490
      // 34b: ixor
      // 34c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 34f: ldc2_w 239809
      // 352: l2i
      // 353: ldc_w 239820
      // 356: ixor
      // 357: ldc_w -59660512
      // 35a: i2l
      // 35b: ldc_w -59660510
      // 35e: i2l
      // 35f: lxor
      // 360: l2i
      // 361: invokestatic com/nnpg/aliceclient/access/b/td.b (FFFFDDFFII)I
      // 364: pop
      // 365: goto 054
      // 368: nop
      // 369: pop
      // 36a: aconst_null
      // 36b: athrow
      // 36c: nop
      // 36d: aconst_null
      // 36e: athrow
      // 36f: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 372: sipush 212
      // 375: aaload
      // 376: bipush 32
      // 378: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 37b: ldc2_w -5583287958287640358
      // 37e: lxor
      // 37f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 382: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 385: sipush 218
      // 388: aaload
      // 389: bipush 32
      // 38b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 38e: ldc2_w 8385258867138515556
      // 391: lxor
      // 392: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 395: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 398: sipush 213
      // 39b: aaload
      // 39c: bipush 32
      // 39e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3a1: ldc2_w 5185426511754496106
      // 3a4: lxor
      // 3a5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3a8: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 3ab: sipush 214
      // 3ae: aaload
      // 3af: bipush 32
      // 3b1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3b4: ldc2_w 1382208571081510924
      // 3b7: lxor
      // 3b8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3bb: invokestatic com/nnpg/aliceclient/access/b/kz.i (DDDD)[D
      // 3be: pop
      // 3bf: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 3c2: sipush 217
      // 3c5: aaload
      // 3c6: bipush 32
      // 3c8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3cb: ldc2_w -7507763032203581506
      // 3ce: lxor
      // 3cf: invokestatic com/nnpg/aliceclient/access/b/eH.s (J)Ljava/lang/String;
      // 3d2: pop
      // 3d3: return
      // 3d4: pop
      // 3d5: return
      // 3d6: ldc_w -362578470
      // 3d9: i2l
      // 3da: ldc_w 1555126456
      // 3dd: i2l
      // 3de: lxor
      // 3df: l2i
      // 3e0: istore 3
      // 3e1: iload 3
      // 3e2: ldc_w -1019363858
      // 3e5: i2l
      // 3e6: ldc_w -948180229
      // 3e9: i2l
      // 3ea: lxor
      // 3eb: l2i
      // 3ec: invokestatic com/nnpg/aliceclient/access/b/lj.au (II)I
      // 3ef: istore 3
      // 3f0: goto 148
      // 3f3: ldc_w -1625685510
      // 3f6: i2l
      // 3f7: ldc_w 2055164857
      // 3fa: i2l
      // 3fb: lxor
      // 3fc: l2i
      // 3fd: istore 3
      // 3fe: iload 3
      // 3ff: ldc_w 1917877664
      // 402: i2l
      // 403: ldc_w 853365794
      // 406: i2l
      // 407: lxor
      // 408: l2i
      // 409: invokestatic com/nnpg/aliceclient/access/b/lj.av (II)I
      // 40c: istore 3
      // 40d: goto 148
      // 410: ldc2_w 1833114571
      // 413: l2i
      // 414: ldc_w -1340352514
      // 417: ixor
      // 418: ldc_w 416445103
      // 41b: i2l
      // 41c: ldc_w 416445100
      // 41f: i2l
      // 420: lxor
      // 421: l2i
      // 422: idiv
      // 423: ldc2_w -89908899
      // 426: l2i
      // 427: ldc_w 93905672
      // 42a: ixor
      // 42b: ixor
      // 42c: ldc2_w 1232837945
      // 42f: l2i
      // 430: ldc_w -442938424
      // 433: ixor
      // 434: isub
      // 435: ldc_w -141114541
      // 438: i2l
      // 439: ldc_w 2032040472
      // 43c: i2l
      // 43d: lxor
      // 43e: l2i
      // 43f: iadd
      // 440: istore 3
      // 441: goto 148
      // 444: ldc_w 712003206
      // 447: i2l
      // 448: ldc_w 1907272116
      // 44b: i2l
      // 44c: lxor
      // 44d: l2i
      // 44e: ldc_w -253986991
      // 451: i2l
      // 452: ldc_w -924966679
      // 455: i2l
      // 456: lxor
      // 457: l2i
      // 458: isub
      // 459: ldc2_w -2112503172
      // 45c: l2i
      // 45d: ldc_w 1258464689
      // 460: ixor
      // 461: iadd
      // 462: istore 3
      // 463: goto 148
      // 466: ldc_w 1638202497
      // 469: i2l
      // 46a: ldc_w 314242676
      // 46d: i2l
      // 46e: lxor
      // 46f: l2i
      // 470: istore 3
      // 471: iload 3
      // 472: ldc_w -79187519
      // 475: i2l
      // 476: ldc_w 358614790
      // 479: i2l
      // 47a: lxor
      // 47b: l2i
      // 47c: invokestatic com/nnpg/aliceclient/access/b/lj.aw (II)I
      // 47f: istore 3
      // 480: goto 148
      // 483: ldc2_w -906957182
      // 486: l2i
      // 487: ldc_w -1088987145
      // 48a: ixor
      // 48b: istore 3
      // 48c: iload 3
      // 48d: ldc_w -1126712690
      // 490: i2l
      // 491: ldc_w 803165402
      // 494: i2l
      // 495: lxor
      // 496: l2i
      // 497: invokestatic com/nnpg/aliceclient/access/b/lj.ax (II)I
      // 49a: istore 3
      // 49b: goto 148
      // 49e: ldc2_w 1835312018
      // 4a1: l2i
      // 4a2: ldc_w 1588822986
      // 4a5: ixor
      // 4a6: istore 3
      // 4a7: iload 3
      // 4a8: ldc2_w 1192634206
      // 4ab: l2i
      // 4ac: ldc_w -1216340646
      // 4af: ixor
      // 4b0: invokestatic com/nnpg/aliceclient/access/b/lj.ay (II)I
      // 4b3: istore 3
      // 4b4: goto 194
      // 4b7: ldc_w -2123840882
      // 4ba: ldc_w -671079079
      // 4bd: i2l
      // 4be: ldc_w 1023700662
      // 4c1: i2l
      // 4c2: lxor
      // 4c3: l2i
      // 4c4: ixor
      // 4c5: ldc_w -1089807657
      // 4c8: i2l
      // 4c9: ldc_w -466554034
      // 4cc: i2l
      // 4cd: lxor
      // 4ce: l2i
      // 4cf: imul
      // 4d0: ldc2_w -611375147
      // 4d3: l2i
      // 4d4: ldc_w 1804364918
      // 4d7: ixor
      // 4d8: ixor
      // 4d9: ldc_w 335241879
      // 4dc: i2l
      // 4dd: ldc_w -685993085
      // 4e0: i2l
      // 4e1: lxor
      // 4e2: l2i
      // 4e3: isub
      // 4e4: istore 3
      // 4e5: goto 148
      // 4e8: ldc2_w 499544890
      // 4eb: l2i
      // 4ec: ldc_w 1087756970
      // 4ef: ixor
      // 4f0: ldc2_w -1834233875
      // 4f3: l2i
      // 4f4: ldc_w 747949992
      // 4f7: ixor
      // 4f8: isub
      // 4f9: ldc_w 1389452856
      // 4fc: i2l
      // 4fd: ldc_w -1406621853
      // 500: i2l
      // 501: lxor
      // 502: l2i
      // 503: imul
      // 504: ldc2_w -505716281
      // 507: l2i
      // 508: ldc_w -1801828189
      // 50b: ixor
      // 50c: isub
      // 50d: istore 3
      // 50e: goto 148
      // 511: ldc_w -1489050515
      // 514: i2l
      // 515: ldc_w -218289147
      // 518: i2l
      // 519: lxor
      // 51a: l2i
      // 51b: istore 3
      // 51c: iload 3
      // 51d: ldc_w 1008720365
      // 520: i2l
      // 521: ldc_w -482739160
      // 524: i2l
      // 525: lxor
      // 526: l2i
      // 527: invokestatic com/nnpg/aliceclient/access/b/lj.az (II)I
      // 52a: istore 3
      // 52b: goto 1c4
      // 52e: ldc2_w -502307285
      // 531: l2i
      // 532: ldc_w -553645757
      // 535: ixor
      // 536: ldc2_w 121534329
      // 539: l2i
      // 53a: ldc_w 121534334
      // 53d: ixor
      // 53e: idiv
      // 53f: ldc2_w -979428921
      // 542: l2i
      // 543: ldc_w 1424538592
      // 546: ixor
      // 547: isub
      // 548: istore 3
      // 549: goto 1dc
      // 54c: ldc_w -735258795
      // 54f: i2l
      // 550: ldc_w -1328761699
      // 553: i2l
      // 554: lxor
      // 555: l2i
      // 556: istore 3
      // 557: iload 3
      // 558: ldc_w 1011994835
      // 55b: i2l
      // 55c: ldc_w -256242727
      // 55f: i2l
      // 560: lxor
      // 561: l2i
      // 562: invokestatic com/nnpg/aliceclient/access/b/lj.aA (II)I
      // 565: istore 3
      // 566: goto 1dc
      // 569: ldc2_w -415241187
      // 56c: l2i
      // 56d: ldc_w -2082500651
      // 570: ixor
      // 571: istore 3
      // 572: iload 3
      // 573: ldc_w -1191510440
      // 576: i2l
      // 577: ldc_w -1504879989
      // 57a: i2l
      // 57b: lxor
      // 57c: l2i
      // 57d: invokestatic com/nnpg/aliceclient/access/b/lj.aB (II)I
      // 580: istore 3
      // 581: goto 1dc
      // 584: ldc2_w -1866841338
      // 587: l2i
      // 588: ldc_w -1422718177
      // 58b: ixor
      // 58c: ldc2_w -1074841059
      // 58f: l2i
      // 590: ldc_w -1074841063
      // 593: ixor
      // 594: idiv
      // 595: ldc_w -292336712
      // 598: i2l
      // 599: ldc_w -624609561
      // 59c: i2l
      // 59d: lxor
      // 59e: l2i
      // 59f: imul
      // 5a0: ldc_w 529301658
      // 5a3: i2l
      // 5a4: ldc_w -162521268
      // 5a7: i2l
      // 5a8: lxor
      // 5a9: l2i
      // 5aa: ixor
      // 5ab: istore 3
      // 5ac: goto 17c
      // 5af: ldc2_w -2118835086
      // 5b2: l2i
      // 5b3: ldc_w 1959713812
      // 5b6: ixor
      // 5b7: istore 3
      // 5b8: iload 3
      // 5b9: ldc2_w 1349159283
      // 5bc: l2i
      // 5bd: ldc_w 1741924336
      // 5c0: ixor
      // 5c1: invokestatic com/nnpg/aliceclient/access/b/lj.aC (II)I
      // 5c4: istore 3
      // 5c5: goto 1ac
      // 5c8: ldc_w -465814608
      // 5cb: i2l
      // 5cc: ldc_w 2110852189
      // 5cf: i2l
      // 5d0: lxor
      // 5d1: l2i
      // 5d2: ldc2_w -1262284792
      // 5d5: l2i
      // 5d6: ldc_w 1799226585
      // 5d9: ixor
      // 5da: imul
      // 5db: ldc2_w -1464803223
      // 5de: l2i
      // 5df: ldc_w -1638670315
      // 5e2: ixor
      // 5e3: isub
      // 5e4: istore 3
      // 5e5: goto 1f8
      // try (28 -> 35): 645 null
      // try (36 -> 45): 645 null
      // try (46 -> 50): 645 null
      // try (87 -> 93): 670 java/lang/RuntimeException
      // try (122 -> 130): 683 java/io/IOException
      // try (122 -> 130): 683 java/lang/RuntimeException
   }

   public gj c() {
      return this.o;
   }

   public ub d() {
      return this.x;
   }

   public String e() {
      return this.y;
   }

   public String f() {
      return this.z;
   }

   public String g() {
      return this.A;
   }

   public void h() {
      this.ab(() -> {
         this.Q = 0;
         this.R = 0;
         this.S = 0;
         this.U = (boolean)(0);
         this.G((boolean)(1));
      });
   }

   @Override
   public void onLeaseRenewed(aj var1) {
      this.ab(() -> this.q(var1));
   }

   @Override
   public void onHeartbeatDegraded(String var1) {
      this.ab(() -> {
         if (!this.B) {
            if (this.x == ub.h) {
               this.Z(ub.i, ah(var1));
            }
         }
      });
   }

   @Override
   public void onSessionLost(String var1) {
      this.K();
      String var2 = ah(var1);
      this.ab(() -> this.v(var2));
   }

   @Override
   public void onLicenseTerminated(String var1) {
      int var4 = -977445525;
      var4 = lj.dp(var4, -542167118);
      String var2;
      switch (var4) {
         case 561478814:
            FluidWork.Found.values();
         case 561478813:
         default:
            var2 = ah(var1);
            if (!g.contains(var2)) {
               var4 = 761329302;
               var4 = lj.dl(var4, 80798006);
            } else {
               var4 = ((-502569784) - -748687169) / (8) ^ 1781892799;
            }
      }

      label38:
      while (true) {
         switch (var4) {
            case 1809901629:
               var4 = -1438450564;
               var4 = lj.dn(var4, -357351601);
               break;
            case 1809901630:
               this.O(var2);
               var4 = 67851373;
               var4 = lj.dm(var4, 1594273568);
               break;
            case 1809901631:
               try {
                  this.w.execute(this.ac(() -> this.P(var2)));
               } catch (RejectedExecutionException var5) {
                  var4 = (
                           Math.max(-1860898771 ^ -1451323559, -1102461095)
                              ^ -1053198323
                        )
                        + (1131338003)
                     ^ -110080903;

                  while (true) {
                     switch (var4) {
                        case -978211595:
                        default:
                           this.ac(() -> this.P(var2)).run();
                           var4 = -1438450564;
                           var4 = lj.do(var4, 1735854815);
                           continue label38;
                        case -978211594:
                           bB.f(
                              1,
                              -5126,
                              (boolean)(1),
                              (boolean)(0),
                              (boolean)(1),
                              (boolean)(0)
                           );
                           uj.g(
                              Double.longBitsToDouble(Long.parseUnsignedLong("9f4l8kv6v9k01", 32) ^ 2910073747903139841L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e45nh1og23706", 32) ^ 6766360533141658630L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ci81cnb8f46te", 32) ^ -8573678609725514834L),
                              Float.intBitsToFloat(1120403456),
                              Float.intBitsToFloat(1056964608),
                              Double.longBitsToDouble(Long.parseUnsignedLong("9q9pjrchp13ir", 32) ^ 2510532333569871451L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("fptmeka2c4e49", 32) ^ -4830446352900933495L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5nlp0tgn22kpi", 32) ^ -2002095310584589518L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("t8rh8s8hnq30", 32) ^ 5666497306205874272L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("711g4lk98ll5f", 32) ^ -3497602919219669841L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3avct0f3p15v9", 32) ^ 760436551654086633L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("a2fri71lindim", 32) ^ -6998749709268699562L)
                           );
                           var4 = 172421742;
                           var4 = lj.dk(var4, 246716654);
                     }
                  }
               }

               var4 = Math.max(
                     ((-730354446) + (1576076258)) * (709349637), -2018790674
                  )
                  - -615276569;
               break;
            case 1809901632:
            default:
               this.K();
               this.ab(() -> this.u(var2));
               return;
            case 1809901633:
               return;
            case 1809901634:
               AutoReconnectBridge.toggle();
               fg.j(
                  (boolean)((int)1953174474L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7i6k0qefucn26", 32) ^ 5110038373614378054L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4rb6cqecln71f", 32) ^ 8240686627364248623L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("164thgeupeem7", 32) ^ 3239127736389155527L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cje84slqramlu", 32) ^ -700022883510560066L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1di1btpu90b5l", 32) ^ 2970172257542876341L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("21at2mv486aj8", 32) ^ 6965840158885358184L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("384f8ushsoclr", 32) ^ 8363722131158872763L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("docgnt5j63c6l", 32) ^ 7188334246449230037L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("65kvju6jiptpr", 32) ^ -2511895947925194949L)
               );
               var4 = ((1534876172) / (14) - -371050919 + (414387045))
                     / 14
                  + (614157734);
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void i() {
      int var3 = Math.max((344718498) / 12, -716353019) ^ 477445762;
      switch (var3) {
         case 499346318:
            throw null;
         case 499346319:
         default:
            Object var1 = this.C;
            synchronized (this.C){} // $VF: monitorenter 
            var3 = -2000713947;
            var3 = lj.X(var3, -2146077177);

            while (true) {
               switch (var3) {
                  case -805177045:
                     return;
                  case -805177044:
                     var3 = 483269696;
                     var3 = lj.Z(var3, -1657666200);
                     break;
                  case -805177043:
                     ae(this.n::stop);
                     ae(this.q::revoke);
                     this.w.shutdownNow();
                     var3 = 621942894 ^ -1978252853 ^ 2131075211;
                     break;
                  case -805177042:
                     try {
                        this.w.awaitTermination(Long.parseUnsignedLong("4t3s82bqs88o5", 32) ^ 5660892871642063620L, TimeUnit.SECONDS);
                     } catch (InterruptedException var13) {
                        var3 = (505620182 / 5 ^ 676658607) + (-1059048765);
                        switch (var3) {
                           case -281793235:
                              throw null;
                           case -281793234:
                           default:
                              var1 = var13;
                              Thread.currentThread().interrupt();
                              var3 = Math.max(
                                       (-1523520049) / (9) / (15),
                                       428137194
                                    )
                                    * 580474003
                                 ^ -117865099;
                              continue;
                        }
                     }

                     var3 = (-1156457328) * -936256995 / (9) + (-861862845);
                     break;
                  case -805177041:
                     var3 = -1523520049;
                     var3 = lj.aa(var3, 130099957);
                     break;
                  case -805177040:
                  default:
                     try {
                        this.B = (boolean)(1);
                        // $VF: monitorexit
                     } catch (Throwable var12) {
                        Throwable var10000 = var12;
                        var3 = -773422089;
                        var3 = lj.ab(var3, -2130881929);
                        switch (var3) {
                           case 1364078655:
                           default:
                              while (true) {
                                 boolean var7 = false /* VF: Semaphore variable */;

                                 Throwable var2;
                                 try {
                                    var7 = true;
                                    var2 = var10000;
                                    // $VF: monitorexit
                                    var7 = false;
                                 } finally {
                                    if (var7) {
                                       var3 = -773422089;
                                       var3 = lj.ab(var3, -2130881929);
                                       switch (var3) {
                                          case 1364078655:
                                          default:
                                             continue;
                                          case 1364078656:
                                             throw null;
                                       }
                                    }
                                 }

                                 var3 = Math.max(621122064 + 1648681075, 1260443198)
                                       / 8
                                    ^ 1306996442;
                                 switch (var3) {
                                    case 1149449245:
                                    default:
                                       throw var2;
                                    case 1149449246:
                                       return;
                                 }
                              }
                           case 1364078656:
                              throw null;
                        }
                     }

                     var3 = -543680334;
                     var3 = lj.Y(var3, 1655138351);
                     break;
                  case -805177039:
                     fS.values();
                     oy.e(
                        Double.longBitsToDouble(Long.parseUnsignedLong("afdgikmitrsdu", 32) ^ 7465862784935129534L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("amijedgld47l6", 32) ^ -1482125816504377690L),
                        Float.intBitsToFloat(-1082130432),
                        (boolean)((int)-2092546455L ^ true)
                     );
                     return;
               }
            }
      }
   }

   private void j(gE var1) {
      int var2 = (-1276249911) + -1816951034 ^ 556724660;

      while (true) {
         switch (var2) {
            case 1720684151:
               if (this.I != null) {
                  var2 = ((-1826341088) / 11 + (-124389068) ^ -2092975942)
                     + (-117416886);
               } else {
                  var2 = -59622071
                     - 1799657180
                     - 643017953
                     - 71985933;
               }
               break;
            case 1720684152:
               if (this.aa() < this.J) {
                  var2 = (
                           Math.max(6428946, -2137096039) / 13
                              ^ -1658963966
                        )
                        * (693894571)
                     ^ -940553840;
               } else {
                  var2 = -1363401656;
                  var2 = lj.dX(var2, 1604394715);
               }
               break;
            case 1720684153:
               fI.D(
                  (boolean)((int)930247272L ^ true),
                  (boolean)((int)-359923L ^ true),
                  (boolean)(0),
                  Long.parseUnsignedLong("75cj6f44num4j", 32) ^ 8264780936214698129L,
                  1,
                  Long.parseUnsignedLong("dg7tg3322dv7b", 32) ^ -2873384416822493974L,
                  (boolean)((int)-1126300448L ^ true),
                  Long.parseUnsignedLong("8eciiud3t7njs", 32) ^ -8704803924918149519L,
                  -1,
                  Long.parseUnsignedLong("5sjspt1l0o9i6", 32) ^ 6795819586216011336L,
                  Long.parseUnsignedLong("2387vqsn57men", 32) ^ -2423217899185625561L
               );
               var2 = -1959560241;
               var2 = lj.dU(var2, -561703725);
               break;
            case 1720684154:
               if (!ag(var1.c)) {
                  var2 = 614404612;
                  var2 = lj.dW(var2, 835989688);
               } else {
                  var2 = 525420872
                     - -1210600316
                     - (751119440)
                     - (-2073856233)
                     + -1338073830;
               }
               break;
            case 1720684155:
            default:
               this.H = var1;
               if (var1 != null) {
                  var2 = -1187953365;
                  var2 = lj.dV(var2, -470009527);
               } else {
                  var2 = 525420872
                     - (-1210600316)
                     - 751119440
                     - (-2073856233)
                     + (-1338073830);
               }
               break;
            case 1720684156:
               this.k();
               var2 = -1616054971;
               var2 = lj.dY(var2, -220919495);
               break;
            case 1720684157:
               return;
            case 1720684158:
               this.I = var1.c;
               this.J = var1.h;
               var2 = (525420872)
                  - (-1210600316)
                  - (751119440)
                  - -2073856233
                  + (-1338073830);
               break;
            case 1720684159:
               this.I = null;
               this.Z(ub.c, "no_access_token");
               this.l();
               var2 = -1616054971 * 550007483 / (7) + (1781877102);
         }
      }
   }

   private void k() {
      int var2 = (1118357498) + -507050039 ^ 2075872907;

      while (true) {
         switch (var2) {
            case 1607762240:
               if (this.aa() >= this.J) {
                  var2 = -1697313706 + (-1052212950) ^ 63507657;
               } else {
                  var2 = 1913529078;
                  var2 = lj.c(var2, 33478750);
               }
               break;
            case 1607762241:
               try {
                  this.n(this.m.refresh(this.I, this.s), (boolean)((int)-73545893L ^ true));
               } catch (lS var3) {
                  var2 = (1964163233) - (-347498614) - (1299347298);
                  switch (var2) {
                     case 1012314548:
                        ny.x(
                           Double.longBitsToDouble(Long.parseUnsignedLong("dfhbo7n9bed9u", 32) ^ -7522005070692010690L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6rcdn7vkhqdl3", 32) ^ -3291648367509293405L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7aai3djrgh5vq", 32) ^ 3851496241611970554L)
                        );
                        iu.S(Long.parseUnsignedLong("7ol4fl75jiet3", 32) ^ 8958943518168529826L);
                        return;
                     case 1012314549:
                     default:
                        this.x(var3);
                        var2 = 2016418904 / 9 - -1383715698;
                        continue;
                  }
               } catch (GeneralSecurityException var4) {
                  var2 = -1133409336;
                  var2 = lj.g(var2, 637039417);
                  switch (var2) {
                     case -1362561312:
                     default:
                        d.warn("Refresh response did not verify: {}", var4.toString());
                        this.B("grant_verification_failed");
                        var2 = 2016418904 / 9 - -1383715698;
                        continue;
                     case -1362561311:
                        sk.u(
                           (boolean)((int)52360495L ^ true),
                           (boolean)((int)981006980L ^ true),
                           Float.intBitsToFloat(0),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4k55iv16isq4", 32) ^ 4778501275860431684L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("buf8n691re5r8", 32) ^ -64995214968285336L)
                        );
                        uC.c();
                        return;
                  }
               }

               var2 = -702253394;
               var2 = lj.e(var2, 1351372582);
               break;
            case 1607762242:
               return;
            case 1607762243:
               var2 = 2016418904;
               var2 = lj.f(var2, 1035337368);
               break;
            case 1607762244:
               if (this.I != null) {
                  var2 = (-1197107309 - (286296446) ^ -2081415523)
                        / 3
                     ^ 1408577901;
               } else {
                  var2 = -1697313706;
                  var2 = lj.b(var2, 767758731);
               }
               break;
            case 1607762245:
               return;
            case 1607762246:
               this.Z(ub.g, null);
               var2 = 1395190953;
               var2 = lj.d(var2, 297332028);
               break;
            case 1607762247:
               throw null;
            case 1607762248:
            default:
               if (this.B) {
                  var2 = -1495544832;
                  var2 = lj.a(var2, 1519917873);
               } else {
                  var2 = 1458256290 + (149505954);
               }
               break;
            case 1607762249:
               this.I = null;
               this.l();
               return;
         }
      }
   }

   private void l() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 1099198199
      // 003: l2i
      // 004: ldc_w 1876157743
      // 007: ixor
      // 008: ldc_w -1569637071
      // 00b: i2l
      // 00c: ldc_w 156322854
      // 00f: i2l
      // 010: lxor
      // 011: l2i
      // 012: ixor
      // 013: ldc_w 1004900811
      // 016: i2l
      // 017: ldc_w -2105674260
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: imul
      // 01e: ldc_w -594322719
      // 021: i2l
      // 022: ldc_w -594322714
      // 025: i2l
      // 026: lxor
      // 027: l2i
      // 028: idiv
      // 029: ldc2_w -557646066
      // 02c: l2i
      // 02d: ldc_w -1567877751
      // 030: ixor
      // 031: isub
      // 032: istore 3
      // 033: goto 15b
      // 036: aload 0
      // 037: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 03a: ifeq 32e
      // 03d: goto 373
      // 040: return
      // 041: aload 0
      // 042: getstatic com/nnpg/aliceclient/access/b/ub.d Lcom/nnpg/aliceclient/access/b/ub;
      // 045: aconst_null
      // 046: invokevirtual com/nnpg/aliceclient/access/b/eG.Z (Lcom/nnpg/aliceclient/access/b/ub;Ljava/lang/String;)Z
      // 049: pop
      // 04a: goto 389
      // 04d: aload 0
      // 04e: getfield com/nnpg/aliceclient/access/b/eG.l Lcom/nnpg/aliceclient/access/b/jv;
      // 051: aload 0
      // 052: getfield com/nnpg/aliceclient/access/b/eG.s Ljava/lang/String;
      // 055: aload 0
      // 056: invokedynamic onAwaitingUser (Lcom/nnpg/aliceclient/access/b/eG;)Lcom/nnpg/aliceclient/access/b/hs; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V, com/nnpg/aliceclient/access/b/eG.m (Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V, (Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V ]
      // 05b: aload 0
      // 05c: invokedynamic getAsBoolean (Lcom/nnpg/aliceclient/access/b/eG;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, com/nnpg/aliceclient/access/b/eG.ak ()Z, ()Z ]
      // 061: invokeinterface com/nnpg/aliceclient/access/b/jv.run (Ljava/lang/String;Lcom/nnpg/aliceclient/access/b/hs;Ljava/util/function/BooleanSupplier;)Lcom/nnpg/aliceclient/access/b/jq; 4
      // 066: astore 1
      // 067: goto 3a6
      // 06a: nop
      // 06b: ldc2_w 705935832
      // 06e: l2i
      // 06f: ldc_w 705935834
      // 072: ixor
      // 073: invokestatic com/nnpg/aliceclient/access/b/py.c (I)Z
      // 076: pop
      // 077: ldc2_w 205130891
      // 07a: l2i
      // 07b: ldc_w 205130890
      // 07e: ixor
      // 07f: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 082: bipush 15
      // 084: aaload
      // 085: bipush 32
      // 087: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08a: ldc2_w 5693765861826895696
      // 08d: lxor
      // 08e: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 091: bipush 17
      // 093: aaload
      // 094: bipush 32
      // 096: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 099: ldc2_w 5838460226914451057
      // 09c: lxor
      // 09d: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0a0: bipush 18
      // 0a2: aaload
      // 0a3: bipush 32
      // 0a5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0a8: ldc2_w 7304026958447007877
      // 0ab: lxor
      // 0ac: invokestatic com/nnpg/aliceclient/access/b/nd.m (ZJJJ)Z
      // 0af: pop
      // 0b0: aload 0
      // 0b1: invokevirtual com/nnpg/aliceclient/access/b/eG.U ()V
      // 0b4: goto 3e5
      // 0b7: astore 2
      // 0b8: aload 0
      // 0b9: invokevirtual com/nnpg/aliceclient/access/b/eG.U ()V
      // 0bc: aload 2
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: aload 1
      // 0c0: ldc_w -1521656061
      // 0c3: i2l
      // 0c4: ldc_w -1521656062
      // 0c7: i2l
      // 0c8: lxor
      // 0c9: l2i
      // 0ca: invokevirtual com/nnpg/aliceclient/access/b/eG.n (Lcom/nnpg/aliceclient/access/b/jq;Z)V
      // 0cd: goto 426
      // 0d0: goto 455
      // 0d3: astore 1
      // 0d4: aload 0
      // 0d5: aload 1
      // 0d6: invokevirtual com/nnpg/aliceclient/access/b/eG.y (Lcom/nnpg/aliceclient/access/b/lS;)V
      // 0d9: goto 498
      // 0dc: astore 1
      // 0dd: getstatic com/nnpg/aliceclient/access/b/eG.d Lorg/slf4j/Logger;
      // 0e0: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0e3: bipush 14
      // 0e5: aaload
      // 0e6: aload 1
      // 0e7: invokevirtual java/security/GeneralSecurityException.toString ()Ljava/lang/String;
      // 0ea: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 0ef: aload 0
      // 0f0: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0f3: bipush 19
      // 0f5: aaload
      // 0f6: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 0f9: goto 4b3
      // 0fc: astore 1
      // 0fd: aload 0
      // 0fe: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 101: ifeq 4f6
      // 104: goto 50f
      // 107: nop
      // 108: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 10b: bipush 16
      // 10d: aaload
      // 10e: bipush 32
      // 110: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 113: ldc2_w 8866704695923686529
      // 116: lxor
      // 117: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 11a: invokestatic com/nnpg/aliceclient/access/b/fg.f (D)D
      // 11d: pop2
      // 11e: ldc2_w 1943246705
      // 121: l2i
      // 122: ldc_w 1943246606
      // 125: ixor
      // 126: ldc2_w -456781270
      // 129: l2i
      // 12a: ldc_w -456781234
      // 12d: ixor
      // 12e: ldc_w -1847045826
      // 131: i2l
      // 132: ldc_w -1847045832
      // 135: i2l
      // 136: lxor
      // 137: l2i
      // 138: ldc_w -1457779767
      // 13b: i2l
      // 13c: ldc_w -1457768244
      // 13f: i2l
      // 140: lxor
      // 141: l2i
      // 142: invokestatic com/nnpg/aliceclient/access/b/ey.y (IIII)I
      // 145: pop
      // 146: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 149: invokevirtual java/lang/Thread.interrupt ()V
      // 14c: return
      // 14d: aload 0
      // 14e: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 151: bipush 13
      // 153: aaload
      // 154: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 157: goto 528
      // 15a: return
      // 15b: iload 3
      // 15c: tableswitch -294 2030039910 2030039914 -271 -283 -294 216 -284
      // 180: iload 3
      // 181: tableswitch -209 1515972943 1515972946 -279 -177 -209 -195
      // 1a0: iload 3
      // 1a1: tableswitch -234 -153546573 -153546572 -234 148
      // 1b8: iload 3
      // 1b9: tableswitch -230 -409722035 -409722034 -230 169
      // 1d0: iload 3
      // 1d1: tableswitch -245 290218331 290218332 224 -245
      // 1e8: iload 3
      // 1e9: tableswitch -237 -332575173 -332575172 -237 321
      // 200: iload 3
      // 201: tableswitch -187 -219135065 -219135063 -250 -180 -187
      // 21c: iload 3
      // 21d: tableswitch -195 -963172081 -963172080 -195 23
      // 234: return
      // 235: nop
      // 236: invokestatic com/nnpg/aliceclient/access/b/qR.a ()Z
      // 239: pop
      // 23a: invokestatic com/nnpg/aliceclient/access/b/vE.a ()Z
      // 23d: pop
      // 23e: ldc2_w 260649284
      // 241: l2i
      // 242: ldc_w 278737349
      // 245: ixor
      // 246: ldc_w -1610788184
      // 249: i2l
      // 24a: ldc_w 804558687
      // 24d: i2l
      // 24e: lxor
      // 24f: l2i
      // 250: invokestatic java/lang/Math.max (II)I
      // 253: ldc_w 1066402767
      // 256: i2l
      // 257: ldc_w 474904551
      // 25a: i2l
      // 25b: lxor
      // 25c: l2i
      // 25d: isub
      // 25e: istore 3
      // 25f: goto 1a0
      // 262: pop
      // 263: ldc_w 1621527799
      // 266: i2l
      // 267: ldc_w 1621527799
      // 26a: i2l
      // 26b: lxor
      // 26c: l2i
      // 26d: ldc2_w -750993198
      // 270: l2i
      // 271: ldc_w -750993198
      // 274: ixor
      // 275: ldc2_w -1948269400
      // 278: l2i
      // 279: ldc_w -1948269353
      // 27c: ixor
      // 27d: ldc_w 1571283461
      // 280: i2l
      // 281: ldc_w 1571283471
      // 284: i2l
      // 285: lxor
      // 286: l2i
      // 287: ldc2_w 153537835
      // 28a: l2i
      // 28b: ldc_w 153549976
      // 28e: ixor
      // 28f: ldc_w -1743084313
      // 292: i2l
      // 293: ldc_w -1743084313
      // 296: i2l
      // 297: lxor
      // 298: l2i
      // 299: sipush -8527
      // 29c: ldc2_w 1791924246
      // 29f: l2i
      // 2a0: ldc_w 1791924242
      // 2a3: ixor
      // 2a4: ldc2_w -230425524
      // 2a7: l2i
      // 2a8: ldc_w -230424668
      // 2ab: ixor
      // 2ac: invokestatic com/nnpg/aliceclient/access/b/jV.l (ZZIIIZIII)Ljava/lang/Boolean;
      // 2af: pop
      // 2b0: return
      // 2b1: nop
      // 2b2: ldc_w -1488296491
      // 2b5: i2l
      // 2b6: ldc_w -1488296481
      // 2b9: i2l
      // 2ba: lxor
      // 2bb: l2i
      // 2bc: invokestatic com/nnpg/aliceclient/access/b/pk.c (I)Z
      // 2bf: pop
      // 2c0: ldc2_w -750921146
      // 2c3: l2i
      // 2c4: ldc_w -750921130
      // 2c7: ixor
      // 2c8: ldc_w 1675699856
      // 2cb: i2l
      // 2cc: ldc_w 1675699858
      // 2cf: i2l
      // 2d0: lxor
      // 2d1: l2i
      // 2d2: ldc_w 1050796845
      // 2d5: i2l
      // 2d6: ldc_w -1050796843
      // 2d9: i2l
      // 2da: lxor
      // 2db: l2i
      // 2dc: ldc2_w -1760320492
      // 2df: l2i
      // 2e0: ldc_w -1760320501
      // 2e3: ixor
      // 2e4: ldc2_w -690580348
      // 2e7: l2i
      // 2e8: ldc_w -690579604
      // 2eb: ixor
      // 2ec: invokestatic com/nnpg/aliceclient/access/b/bX.g (IIIII)Z
      // 2ef: pop
      // 2f0: ldc_w 522692775
      // 2f3: i2l
      // 2f4: ldc_w 710475611
      // 2f7: i2l
      // 2f8: lxor
      // 2f9: l2i
      // 2fa: ldc_w -1271304688
      // 2fd: i2l
      // 2fe: ldc_w 31162900
      // 301: i2l
      // 302: lxor
      // 303: l2i
      // 304: isub
      // 305: ldc_w -855312093
      // 308: i2l
      // 309: ldc_w -1391133031
      // 30c: i2l
      // 30d: lxor
      // 30e: l2i
      // 30f: iadd
      // 310: ldc_w -788441104
      // 313: i2l
      // 314: ldc_w -788441092
      // 317: i2l
      // 318: lxor
      // 319: l2i
      // 31a: idiv
      // 31b: ldc_w -1599360981
      // 31e: i2l
      // 31f: ldc_w -2146560503
      // 322: i2l
      // 323: lxor
      // 324: l2i
      // 325: ixor
      // 326: istore 3
      // 327: goto 1d0
      // 32a: nop
      // 32b: pop
      // 32c: aconst_null
      // 32d: athrow
      // 32e: ldc_w 1533055964
      // 331: i2l
      // 332: ldc_w -1451238104
      // 335: i2l
      // 336: lxor
      // 337: l2i
      // 338: ldc_w 1724702435
      // 33b: i2l
      // 33c: ldc_w -2070015811
      // 33f: i2l
      // 340: lxor
      // 341: l2i
      // 342: invokestatic java/lang/Math.max (II)I
      // 345: ldc_w 542262869
      // 348: i2l
      // 349: ldc_w 20382505
      // 34c: i2l
      // 34d: lxor
      // 34e: l2i
      // 34f: iadd
      // 350: ldc2_w -1850291158
      // 353: l2i
      // 354: ldc_w 2075797000
      // 357: ixor
      // 358: invokestatic java/lang/Math.max (II)I
      // 35b: ldc_w 383304938
      // 35e: i2l
      // 35f: ldc_w -695451937
      // 362: i2l
      // 363: lxor
      // 364: l2i
      // 365: imul
      // 366: ldc2_w 1150245795
      // 369: l2i
      // 36a: ldc_w 72909716
      // 36d: ixor
      // 36e: iadd
      // 36f: istore 3
      // 370: goto 15b
      // 373: ldc_w 75845479
      // 376: i2l
      // 377: ldc_w -1896297570
      // 37a: i2l
      // 37b: lxor
      // 37c: l2i
      // 37d: istore 3
      // 37e: iload 3
      // 37f: ldc_w -2115638741
      // 382: invokestatic com/nnpg/aliceclient/access/b/lj.aN (II)I
      // 385: istore 3
      // 386: goto 15b
      // 389: ldc_w 1183571313
      // 38c: i2l
      // 38d: ldc_w 2044048428
      // 390: i2l
      // 391: lxor
      // 392: l2i
      // 393: istore 3
      // 394: iload 3
      // 395: ldc_w 1820261389
      // 398: i2l
      // 399: ldc_w 35404746
      // 39c: i2l
      // 39d: lxor
      // 39e: l2i
      // 39f: invokestatic com/nnpg/aliceclient/access/b/lj.aO (II)I
      // 3a2: istore 3
      // 3a3: goto 15b
      // 3a6: ldc_w -672203686
      // 3a9: i2l
      // 3aa: ldc_w 1109309674
      // 3ad: i2l
      // 3ae: lxor
      // 3af: l2i
      // 3b0: ldc2_w -1473466692
      // 3b3: l2i
      // 3b4: ldc_w 2056232218
      // 3b7: ixor
      // 3b8: isub
      // 3b9: ldc2_w -511202563
      // 3bc: l2i
      // 3bd: ldc_w -2134739420
      // 3c0: ixor
      // 3c1: ixor
      // 3c2: ldc_w 75462054
      // 3c5: i2l
      // 3c6: ldc_w -152750109
      // 3c9: i2l
      // 3ca: lxor
      // 3cb: l2i
      // 3cc: imul
      // 3cd: ldc2_w -966830461
      // 3d0: l2i
      // 3d1: ldc_w -966830455
      // 3d4: ixor
      // 3d5: idiv
      // 3d6: ldc_w -778247348
      // 3d9: i2l
      // 3da: ldc_w -1905920300
      // 3dd: i2l
      // 3de: lxor
      // 3df: l2i
      // 3e0: ixor
      // 3e1: istore 3
      // 3e2: goto 180
      // 3e5: ldc_w -1320331087
      // 3e8: i2l
      // 3e9: ldc_w 1628965215
      // 3ec: i2l
      // 3ed: lxor
      // 3ee: l2i
      // 3ef: ldc2_w -504234596
      // 3f2: l2i
      // 3f3: ldc_w -1830709213
      // 3f6: ixor
      // 3f7: iadd
      // 3f8: ldc_w 1707590252
      // 3fb: i2l
      // 3fc: ldc_w 1707590248
      // 3ff: i2l
      // 400: lxor
      // 401: l2i
      // 402: idiv
      // 403: ldc_w 1267021420
      // 406: i2l
      // 407: ldc_w 1304939298
      // 40a: i2l
      // 40b: lxor
      // 40c: l2i
      // 40d: invokestatic java/lang/Math.max (II)I
      // 410: ldc2_w -908614772
      // 413: l2i
      // 414: ldc_w 2092287534
      // 417: ixor
      // 418: isub
      // 419: ldc2_w -1081673846
      // 41c: l2i
      // 41d: ldc_w -1096149359
      // 420: ixor
      // 421: ixor
      // 422: istore 3
      // 423: goto 180
      // 426: ldc2_w 1653046668
      // 429: l2i
      // 42a: ldc_w 2060902425
      // 42d: ixor
      // 42e: ldc_w 298494831
      // 431: i2l
      // 432: ldc_w 267735639
      // 435: i2l
      // 436: lxor
      // 437: l2i
      // 438: invokestatic java/lang/Math.max (II)I
      // 43b: ldc_w 909565458
      // 43e: i2l
      // 43f: ldc_w 1728339173
      // 442: i2l
      // 443: lxor
      // 444: l2i
      // 445: isub
      // 446: ldc_w 260667840
      // 449: i2l
      // 44a: ldc_w 2100884785
      // 44d: i2l
      // 44e: lxor
      // 44f: l2i
      // 450: isub
      // 451: istore 3
      // 452: goto 180
      // 455: ldc_w -777805706
      // 458: i2l
      // 459: ldc_w -619137147
      // 45c: i2l
      // 45d: lxor
      // 45e: l2i
      // 45f: ldc_w 1385064407
      // 462: i2l
      // 463: ldc_w -410968223
      // 466: i2l
      // 467: lxor
      // 468: l2i
      // 469: isub
      // 46a: ldc_w 1873152224
      // 46d: i2l
      // 46e: ldc_w 1214726583
      // 471: i2l
      // 472: lxor
      // 473: l2i
      // 474: imul
      // 475: ldc_w -1624837815
      // 478: i2l
      // 479: ldc_w -587456803
      // 47c: i2l
      // 47d: lxor
      // 47e: l2i
      // 47f: invokestatic java/lang/Math.max (II)I
      // 482: ldc2_w -1439023886
      // 485: l2i
      // 486: ldc_w 276315786
      // 489: ixor
      // 48a: isub
      // 48b: ldc2_w 1305753771
      // 48e: l2i
      // 48f: ldc_w 540381671
      // 492: ixor
      // 493: ixor
      // 494: istore 3
      // 495: goto 21c
      // 498: ldc_w -1972537741
      // 49b: i2l
      // 49c: ldc_w -2133433984
      // 49f: i2l
      // 4a0: lxor
      // 4a1: l2i
      // 4a2: istore 3
      // 4a3: iload 3
      // 4a4: ldc2_w 577701694
      // 4a7: l2i
      // 4a8: ldc_w 945719437
      // 4ab: ixor
      // 4ac: invokestatic com/nnpg/aliceclient/access/b/lj.aP (II)I
      // 4af: istore 3
      // 4b0: goto 21c
      // 4b3: ldc_w 657296520
      // 4b6: i2l
      // 4b7: ldc_w 764844923
      // 4ba: i2l
      // 4bb: lxor
      // 4bc: l2i
      // 4bd: ldc2_w -1284569073
      // 4c0: l2i
      // 4c1: ldc_w 106983609
      // 4c4: ixor
      // 4c5: isub
      // 4c6: ldc_w 501215279
      // 4c9: i2l
      // 4ca: ldc_w 975092088
      // 4cd: i2l
      // 4ce: lxor
      // 4cf: l2i
      // 4d0: imul
      // 4d1: ldc_w 1786108999
      // 4d4: i2l
      // 4d5: ldc_w 699347923
      // 4d8: i2l
      // 4d9: lxor
      // 4da: l2i
      // 4db: invokestatic java/lang/Math.max (II)I
      // 4de: ldc2_w -2058292056
      // 4e1: l2i
      // 4e2: ldc_w 1058207440
      // 4e5: ixor
      // 4e6: isub
      // 4e7: ldc_w 210570710
      // 4ea: i2l
      // 4eb: ldc_w 1634509978
      // 4ee: i2l
      // 4ef: lxor
      // 4f0: l2i
      // 4f1: ixor
      // 4f2: istore 3
      // 4f3: goto 21c
      // 4f6: ldc2_w 1670899835
      // 4f9: l2i
      // 4fa: ldc_w 1046346371
      // 4fd: ixor
      // 4fe: istore 3
      // 4ff: iload 3
      // 500: ldc2_w -1336035347
      // 503: l2i
      // 504: ldc_w 552293094
      // 507: ixor
      // 508: invokestatic com/nnpg/aliceclient/access/b/lj.aQ (II)I
      // 50b: istore 3
      // 50c: goto 200
      // 50f: ldc2_w -1997681526
      // 512: l2i
      // 513: ldc_w 1333202680
      // 516: ixor
      // 517: istore 3
      // 518: iload 3
      // 519: ldc2_w 1761124466
      // 51c: l2i
      // 51d: ldc_w 1576785174
      // 520: ixor
      // 521: invokestatic com/nnpg/aliceclient/access/b/lj.aR (II)I
      // 524: istore 3
      // 525: goto 200
      // 528: ldc2_w 1491010229
      // 52b: l2i
      // 52c: ldc_w 1382290758
      // 52f: ixor
      // 530: ldc2_w -730830414
      // 533: l2i
      // 534: ldc_w 1635717380
      // 537: ixor
      // 538: isub
      // 539: ldc2_w -619869709
      // 53c: l2i
      // 53d: ldc_w -53690204
      // 540: ixor
      // 541: imul
      // 542: ldc_w -1064908858
      // 545: i2l
      // 546: ldc_w -2091112366
      // 549: i2l
      // 54a: lxor
      // 54b: l2i
      // 54c: invokestatic java/lang/Math.max (II)I
      // 54f: ldc2_w -933534209
      // 552: l2i
      // 553: ldc_w 1914267527
      // 556: ixor
      // 557: isub
      // 558: ldc_w 867791645
      // 55b: i2l
      // 55c: ldc_w 1582881361
      // 55f: i2l
      // 560: lxor
      // 561: l2i
      // 562: ixor
      // 563: istore 3
      // 564: goto 21c
      // 567: ldc_w -2010623400
      // 56a: i2l
      // 56b: ldc_w -262631997
      // 56e: i2l
      // 56f: lxor
      // 570: l2i
      // 571: istore 3
      // 572: iload 3
      // 573: ldc2_w 1185526663
      // 576: l2i
      // 577: ldc_w -1301650983
      // 57a: ixor
      // 57b: invokestatic com/nnpg/aliceclient/access/b/lj.aS (II)I
      // 57e: istore 3
      // 57f: goto 1a0
      // 582: ldc_w 1354847067
      // 585: i2l
      // 586: ldc_w 85114058
      // 589: i2l
      // 58a: lxor
      // 58b: l2i
      // 58c: istore 3
      // 58d: iload 3
      // 58e: ldc_w 442519220
      // 591: i2l
      // 592: ldc_w -813055090
      // 595: i2l
      // 596: lxor
      // 597: l2i
      // 598: invokestatic com/nnpg/aliceclient/access/b/lj.aT (II)I
      // 59b: istore 3
      // 59c: goto 1b8
      // 59f: ldc_w -1061865817
      // 5a2: i2l
      // 5a3: ldc_w -936302511
      // 5a6: i2l
      // 5a7: lxor
      // 5a8: l2i
      // 5a9: ldc2_w 2099482670
      // 5ac: l2i
      // 5ad: ldc_w 1373873419
      // 5b0: ixor
      // 5b1: ixor
      // 5b2: ldc2_w -86329991
      // 5b5: l2i
      // 5b6: ldc_w -2057451432
      // 5b9: ixor
      // 5ba: ixor
      // 5bb: ldc_w -1249310102
      // 5be: iadd
      // 5bf: istore 3
      // 5c0: goto 1d0
      // 5c3: ldc_w -2106304115
      // 5c6: ldc_w 1767974372
      // 5c9: i2l
      // 5ca: ldc_w -952824355
      // 5cd: i2l
      // 5ce: lxor
      // 5cf: l2i
      // 5d0: iadd
      // 5d1: ldc_w 435615867
      // 5d4: i2l
      // 5d5: ldc_w 1567476720
      // 5d8: i2l
      // 5d9: lxor
      // 5da: l2i
      // 5db: isub
      // 5dc: istore 3
      // 5dd: goto 1e8
      // try (43 -> 54): 657 null
      // try (43 -> 54): 672 com/nnpg/aliceclient/access/b/lS
      // try (88 -> 106): 672 com/nnpg/aliceclient/access/b/lS
      // try (43 -> 54): 689 java/security/GeneralSecurityException
      // try (88 -> 106): 689 java/security/GeneralSecurityException
      // try (43 -> 54): 709 java/lang/InterruptedException
      // try (88 -> 106): 709 java/lang/InterruptedException
   }

   private void m(String var1, String var2, Instant var3) {
      int var4 = (1713936683 + 1366395763) / 9 * (577413379)
         + -2085242953;

      while (true) {
         switch (var4) {
            case -1044733714:
            default:
               if (this.B) {
                  var4 = -33236172;
                  var4 = lj.bB(var4, 912944577);
               } else {
                  var4 = 609867996;
                  var4 = lj.bA(var4, 1979086572);
               }
               break;
            case -1044733713:
               this.z = null;
               this.A = null;
               var4 = 1260585115;
               var4 = lj.bE(var4, -257138084);
               break;
            case -1044733712:
               return;
            case -1044733711:
               return;
            case -1044733710:
               this.z = var1;
               this.A = var2;
               if (!this.Z(ub.e, null)) {
                  var4 = 24306407;
                  var4 = lj.bD(var4, 1205904023);
               } else {
                  var4 = 1260585115;
                  var4 = lj.bC(var4, -1885911627);
               }
               break;
            case -1044733709:
               return;
         }
      }
   }

   private void n(jq param1, boolean param2) {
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
      // 000: ldc_w -77045816
      // 003: i2l
      // 004: ldc_w -1404781353
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 11
      // 00c: iload 11
      // 00e: ldc_w 701875433
      // 011: i2l
      // 012: ldc_w 1503437181
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/lj.bt (II)I
      // 01b: istore 11
      // 01d: goto 23f
      // 020: aload 0
      // 021: getfield com/nnpg/aliceclient/access/b/eG.C Ljava/lang/Object;
      // 024: dup
      // 025: astore 3
      // 026: monitorenter
      // 027: goto 493
      // 02a: aload 0
      // 02b: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 02e: ifeq 4d5
      // 031: goto 4f6
      // 034: aload 3
      // 035: monitorexit
      // 036: goto 514
      // 039: return
      // 03a: aload 0
      // 03b: aload 0
      // 03c: getfield com/nnpg/aliceclient/access/b/eG.D J
      // 03f: putfield com/nnpg/aliceclient/access/b/eG.M J
      // 042: aload 3
      // 043: monitorexit
      // 044: goto 54b
      // 047: goto 584
      // 04a: astore 4
      // 04c: aload 3
      // 04d: monitorexit
      // 04e: goto 5b2
      // 051: aload 4
      // 053: athrow
      // 054: aload 1
      // 055: ifnull 5ce
      // 058: goto 5ee
      // 05b: aload 1
      // 05c: invokevirtual com/nnpg/aliceclient/access/b/jq.b ()Lcom/nnpg/aliceclient/access/b/a;
      // 05f: ifnull 60c
      // 062: goto 628
      // 065: aload 1
      // 066: invokevirtual com/nnpg/aliceclient/access/b/jq.a ()Ljava/lang/String;
      // 069: invokestatic com/nnpg/aliceclient/access/b/eG.ag (Ljava/lang/String;)Z
      // 06c: ifne 65f
      // 06f: goto 67b
      // 072: aload 1
      // 073: invokevirtual com/nnpg/aliceclient/access/b/jq.c ()Ljava/lang/String;
      // 076: invokestatic com/nnpg/aliceclient/access/b/eG.ag (Ljava/lang/String;)Z
      // 079: ifeq 699
      // 07c: goto 6b5
      // 07f: aload 0
      // 080: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 083: bipush 34
      // 085: aaload
      // 086: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 089: return
      // 08a: iload 2
      // 08b: ifeq 6d3
      // 08e: goto 70e
      // 091: aload 0
      // 092: getstatic com/nnpg/aliceclient/access/b/ub.f Lcom/nnpg/aliceclient/access/b/ub;
      // 095: aconst_null
      // 096: invokevirtual com/nnpg/aliceclient/access/b/eG.Z (Lcom/nnpg/aliceclient/access/b/ub;Ljava/lang/String;)Z
      // 099: pop
      // 09a: goto 72c
      // 09d: aload 1
      // 09e: invokevirtual com/nnpg/aliceclient/access/b/jq.b ()Lcom/nnpg/aliceclient/access/b/a;
      // 0a1: astore 3
      // 0a2: aload 3
      // 0a3: invokestatic com/nnpg/aliceclient/access/b/eG.t (Lcom/nnpg/aliceclient/access/b/a;)J
      // 0a6: lstore 4
      // 0a8: lload 4
      // 0aa: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0ad: bipush 25
      // 0af: aaload
      // 0b0: bipush 32
      // 0b2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0b5: ldc2_w 3467820427463457333
      // 0b8: lxor
      // 0b9: lcmp
      // 0ba: ifgt 761
      // 0bd: goto 77d
      // 0c0: aload 0
      // 0c1: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0c4: bipush 31
      // 0c6: aaload
      // 0c7: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 0ca: return
      // 0cb: aload 3
      // 0cc: invokevirtual com/nnpg/aliceclient/access/b/a.k ()J
      // 0cf: invokestatic java/lang/System.currentTimeMillis ()J
      // 0d2: lcmp
      // 0d3: ifgt 7ab
      // 0d6: goto 7db
      // 0d9: aload 0
      // 0da: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 0dd: bipush 27
      // 0df: aaload
      // 0e0: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 0e3: return
      // 0e4: aload 0
      // 0e5: lload 4
      // 0e7: invokevirtual com/nnpg/aliceclient/access/b/eG.s (J)J
      // 0ea: lstore 8
      // 0ec: aload 0
      // 0ed: getfield com/nnpg/aliceclient/access/b/eG.r Lcom/nnpg/aliceclient/access/b/jx;
      // 0f0: aload 3
      // 0f1: invokevirtual com/nnpg/aliceclient/access/b/a.k ()J
      // 0f4: lload 8
      // 0f6: invokevirtual com/nnpg/aliceclient/access/b/jx.d (JJ)J
      // 0f9: lstore 6
      // 0fb: goto 81b
      // 0fe: goto 84b
      // 101: astore 8
      // 103: aload 0
      // 104: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 107: bipush 32
      // 109: aaload
      // 10a: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 10d: return
      // 10e: aload 0
      // 10f: getfield com/nnpg/aliceclient/access/b/eG.r Lcom/nnpg/aliceclient/access/b/jx;
      // 112: lload 6
      // 114: invokevirtual com/nnpg/aliceclient/access/b/jx.e (J)Z
      // 117: ifne 867
      // 11a: goto 897
      // 11d: aload 0
      // 11e: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 121: bipush 27
      // 123: aaload
      // 124: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 127: return
      // 128: aload 0
      // 129: aload 1
      // 12a: invokevirtual com/nnpg/aliceclient/access/b/jq.a ()Ljava/lang/String;
      // 12d: putfield com/nnpg/aliceclient/access/b/eG.I Ljava/lang/String;
      // 130: aload 0
      // 131: aload 3
      // 132: invokevirtual com/nnpg/aliceclient/access/b/a.i ()J
      // 135: putfield com/nnpg/aliceclient/access/b/eG.J J
      // 138: aload 0
      // 139: aload 1
      // 13a: invokevirtual com/nnpg/aliceclient/access/b/jq.c ()Ljava/lang/String;
      // 13d: putfield com/nnpg/aliceclient/access/b/eG.K Ljava/lang/String;
      // 140: aload 0
      // 141: aload 3
      // 142: aload 0
      // 143: getfield com/nnpg/aliceclient/access/b/eG.I Ljava/lang/String;
      // 146: lload 4
      // 148: invokevirtual com/nnpg/aliceclient/access/b/eG.S (Lcom/nnpg/aliceclient/access/b/a;Ljava/lang/String;J)V
      // 14b: aload 0
      // 14c: aload 3
      // 14d: invokevirtual com/nnpg/aliceclient/access/b/a.m ()Ljava/lang/String;
      // 150: invokestatic com/nnpg/aliceclient/access/b/dj.a (Ljava/lang/Object;Ljava/lang/String;)Z
      // 153: ifne 8c1
      // 156: goto 8df
      // 159: aload 0
      // 15a: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 15d: bipush 33
      // 15f: aaload
      // 160: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 163: return
      // 164: aload 0
      // 165: getfield com/nnpg/aliceclient/access/b/eG.C Ljava/lang/Object;
      // 168: dup
      // 169: astore 8
      // 16b: monitorenter
      // 16c: goto 916
      // 16f: aload 0
      // 170: dup
      // 171: getfield com/nnpg/aliceclient/access/b/eG.E J
      // 174: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 177: bipush 29
      // 179: aaload
      // 17a: bipush 32
      // 17c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 17f: ldc2_w -5518116433622614373
      // 182: lxor
      // 183: ladd
      // 184: putfield com/nnpg/aliceclient/access/b/eG.E J
      // 187: aload 8
      // 189: monitorexit
      // 18a: goto 95e
      // 18d: goto 99c
      // 190: astore 10
      // 192: aload 8
      // 194: monitorexit
      // 195: goto 9dc
      // 198: aload 10
      // 19a: athrow
      // 19b: aload 3
      // 19c: invokevirtual com/nnpg/aliceclient/access/b/a.n ()Ljava/lang/String;
      // 19f: aload 0
      // 1a0: getfield com/nnpg/aliceclient/access/b/eG.K Ljava/lang/String;
      // 1a3: invokestatic com/nnpg/aliceclient/access/b/eG.L (Ljava/lang/String;Ljava/lang/String;)Z
      // 1a6: ifne a04
      // 1a9: goto a1d
      // 1ac: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/dj.e ()V, ()V ]
      // 1b1: invokestatic com/nnpg/aliceclient/access/b/eG.ae (Ljava/lang/Runnable;)V
      // 1b4: aload 0
      // 1b5: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 1b8: bipush 24
      // 1ba: aaload
      // 1bb: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 1be: return
      // 1bf: new com/nnpg/aliceclient/access/b/hH
      // 1c2: dup
      // 1c3: aload 0
      // 1c4: getfield com/nnpg/aliceclient/access/b/eG.I Ljava/lang/String;
      // 1c7: aload 0
      // 1c8: getfield com/nnpg/aliceclient/access/b/eG.K Ljava/lang/String;
      // 1cb: aload 3
      // 1cc: invokevirtual com/nnpg/aliceclient/access/b/a.h ()Ljava/lang/String;
      // 1cf: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 1d2: bipush 26
      // 1d4: aaload
      // 1d5: aload 3
      // 1d6: invokevirtual com/nnpg/aliceclient/access/b/a.b ()Ljava/util/List;
      // 1d9: aload 3
      // 1da: invokevirtual com/nnpg/aliceclient/access/b/a.c ()Ljava/lang/String;
      // 1dd: aload 3
      // 1de: invokevirtual com/nnpg/aliceclient/access/b/a.d ()J
      // 1e1: invokespecial com/nnpg/aliceclient/access/b/hH.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V
      // 1e4: astore 8
      // 1e6: aload 0
      // 1e7: lload 6
      // 1e9: putfield com/nnpg/aliceclient/access/b/eG.L J
      // 1ec: aload 0
      // 1ed: aload 8
      // 1ef: putfield com/nnpg/aliceclient/access/b/eG.N Lcom/nnpg/aliceclient/access/b/hH;
      // 1f2: aload 0
      // 1f3: getfield com/nnpg/aliceclient/access/b/eG.n Lcom/nnpg/aliceclient/access/b/sl;
      // 1f6: new com/nnpg/aliceclient/access/b/jW
      // 1f9: dup
      // 1fa: aload 0
      // 1fb: getfield com/nnpg/aliceclient/access/b/eG.I Ljava/lang/String;
      // 1fe: aload 0
      // 1ff: getfield com/nnpg/aliceclient/access/b/eG.K Ljava/lang/String;
      // 202: aload 3
      // 203: invokevirtual com/nnpg/aliceclient/access/b/a.h ()Ljava/lang/String;
      // 206: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 209: bipush 28
      // 20b: aaload
      // 20c: bipush 32
      // 20e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 211: ldc2_w -3502591639996130504
      // 214: lxor
      // 215: lload 6
      // 217: invokespecial com/nnpg/aliceclient/access/b/jW.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V
      // 21a: invokeinterface com/nnpg/aliceclient/access/b/sl.start (Lcom/nnpg/aliceclient/access/b/jW;)V 2
      // 21f: aload 0
      // 220: lload 6
      // 222: invokevirtual com/nnpg/aliceclient/access/b/eG.Q (J)V
      // 225: aload 0
      // 226: getfield com/nnpg/aliceclient/access/b/eG.q Lcom/nnpg/aliceclient/access/b/nI;
      // 229: aload 8
      // 22b: invokeinterface com/nnpg/aliceclient/access/b/nI.install (Lcom/nnpg/aliceclient/access/b/hH;)Ljava/util/concurrent/CompletionStage; 2
      // 230: aload 0
      // 231: aload 8
      // 233: invokedynamic accept (Lcom/nnpg/aliceclient/access/b/eG;Lcom/nnpg/aliceclient/access/b/hH;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, com/nnpg/aliceclient/access/b/eG.al (Lcom/nnpg/aliceclient/access/b/hH;Ljava/lang/Boolean;Ljava/lang/Throwable;)V, (Ljava/lang/Boolean;Ljava/lang/Throwable;)V ]
      // 238: invokeinterface java/util/concurrent/CompletionStage.whenComplete (Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletionStage; 2
      // 23d: pop
      // 23e: return
      // 23f: iload 11
      // 241: tableswitch -545 1448089567 1448089568 335 -545
      // 258: iload 11
      // 25a: tableswitch -560 -2052661048 -2052661035 310 -545 -488 -550 -531 -445 -544 -464 -560 -511 -501 -457 -475 -518
      // 2a0: iload 11
      // 2a2: tableswitch -600 1537652698 1537652699 241 -600
      // 2b8: iload 11
      // 2ba: tableswitch -617 -1058040988 -1058040987 -617 271
      // 2d0: iload 11
      // 2d2: tableswitch -530 1419077774 1419077778 -505 248 -494 -519 -530
      // 2f4: iload 11
      // 2f6: tableswitch -504 1070185465 1070185471 -504 -488 213 -462 -473 -402 -413
      // 320: iload 11
      // 322: tableswitch -545 1837992278 1837992279 -545 297
      // 338: iload 11
      // 33a: tableswitch -459 -1814910254 -1814910249 -379 -459 -415 -398 -429 275
      // 360: iload 11
      // 362: tableswitch -466 -1243119247 -1243119246 236 -466
      // 378: iload 11
      // 37a: tableswitch -482 -1452517214 -1452517213 -482 247
      // 390: nop
      // 391: aconst_null
      // 392: athrow
      // 393: pop
      // 394: ldc2_w 116519000
      // 397: l2i
      // 398: ldc_w 116519000
      // 39b: ixor
      // 39c: invokestatic com/nnpg/aliceclient/access/b/py.F (I)I
      // 39f: pop
      // 3a0: ldc2_w 2139974658
      // 3a3: l2i
      // 3a4: ldc_w 2139974664
      // 3a7: ixor
      // 3a8: ldc2_w -1762579031
      // 3ab: l2i
      // 3ac: ldc_w -1762579029
      // 3af: ixor
      // 3b0: ldc_w -831293961
      // 3b3: i2l
      // 3b4: ldc_w -831293961
      // 3b7: i2l
      // 3b8: lxor
      // 3b9: l2i
      // 3ba: ldc_w -757792868
      // 3bd: i2l
      // 3be: ldc_w -757792868
      // 3c1: i2l
      // 3c2: lxor
      // 3c3: l2i
      // 3c4: invokestatic com/nnpg/aliceclient/access/b/tm.u (IIZI)I
      // 3c7: pop
      // 3c8: return
      // 3c9: return
      // 3ca: return
      // 3cb: ldc2_w 92713245
      // 3ce: l2i
      // 3cf: ldc_w 92713244
      // 3d2: ixor
      // 3d3: ldc_w 2079839716
      // 3d6: i2l
      // 3d7: ldc_w 2079839716
      // 3da: i2l
      // 3db: lxor
      // 3dc: l2i
      // 3dd: ldc2_w -1707387898
      // 3e0: l2i
      // 3e1: ldc_w -1707387890
      // 3e4: ixor
      // 3e5: invokestatic com/nnpg/aliceclient/access/b/fd.m (ZZI)Z
      // 3e8: pop
      // 3e9: ldc2_w -1662659239
      // 3ec: l2i
      // 3ed: ldc_w -1662659240
      // 3f0: ixor
      // 3f1: ldc_w 2020721752
      // 3f4: i2l
      // 3f5: ldc_w 2020721752
      // 3f8: i2l
      // 3f9: lxor
      // 3fa: l2i
      // 3fb: ldc_w -1177093526
      // 3fe: i2l
      // 3ff: ldc_w -1177093536
      // 402: i2l
      // 403: lxor
      // 404: l2i
      // 405: ldc2_w 748507049
      // 408: l2i
      // 409: ldc_w 748507048
      // 40c: ixor
      // 40d: ldc2_w 1366475604
      // 410: l2i
      // 411: ldc_w 1366475348
      // 414: ixor
      // 415: ldc2_w 1829834031
      // 418: l2i
      // 419: ldc_w 1829834030
      // 41c: ixor
      // 41d: ldc_w -2029064111
      // 420: i2l
      // 421: ldc_w 2029064108
      // 424: i2l
      // 425: lxor
      // 426: l2i
      // 427: ldc2_w 512724717
      // 42a: l2i
      // 42b: ldc_w 512724717
      // 42e: ixor
      // 42f: ldc_w 547993179
      // 432: i2l
      // 433: ldc_w -547993178
      // 436: i2l
      // 437: lxor
      // 438: l2i
      // 439: ldc_w 1839372185
      // 43c: i2l
      // 43d: ldc_w -1839372186
      // 440: i2l
      // 441: lxor
      // 442: l2i
      // 443: ldc_w -1.0
      // 446: invokestatic com/nnpg/aliceclient/access/b/jV.o (ZZIIIIIIIIF)[I
      // 449: pop
      // 44a: return
      // 44b: pop
      // 44c: return
      // 44d: return
      // 44e: pop
      // 44f: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 452: bipush 30
      // 454: aaload
      // 455: bipush 32
      // 457: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 45a: ldc2_w 661185271258869259
      // 45d: lxor
      // 45e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 461: ldc2_w -0.5
      // 464: ldc2_w -1147103901
      // 467: l2i
      // 468: ldc_w -1147103902
      // 46b: ixor
      // 46c: invokestatic com/nnpg/aliceclient/access/b/ua.d (DDZ)D
      // 46f: pop2
      // 470: return
      // 471: nop
      // 472: invokestatic com/nnpg/aliceclient/access/b/mC.a ()Z
      // 475: pop
      // 476: ldc_w -594597859
      // 479: i2l
      // 47a: ldc_w -594597859
      // 47d: i2l
      // 47e: lxor
      // 47f: l2i
      // 480: bipush -8
      // 482: ldc_w 438029952
      // 485: i2l
      // 486: ldc_w 438029954
      // 489: i2l
      // 48a: lxor
      // 48b: l2i
      // 48c: invokestatic com/nnpg/aliceclient/access/b/eH.T (III)I
      // 48f: pop
      // 490: goto 198
      // 493: ldc_w 1459011633
      // 496: i2l
      // 497: ldc_w 1034996548
      // 49a: i2l
      // 49b: lxor
      // 49c: l2i
      // 49d: ldc_w 725123943
      // 4a0: i2l
      // 4a1: ldc_w 725123950
      // 4a4: i2l
      // 4a5: lxor
      // 4a6: l2i
      // 4a7: idiv
      // 4a8: ldc2_w 366343264
      // 4ab: l2i
      // 4ac: ldc_w -929426787
      // 4af: ixor
      // 4b0: imul
      // 4b1: ldc_w -321960020
      // 4b4: i2l
      // 4b5: ldc_w 16315191
      // 4b8: i2l
      // 4b9: lxor
      // 4ba: l2i
      // 4bb: imul
      // 4bc: ldc_w 932732199
      // 4bf: i2l
      // 4c0: ldc_w 761107852
      // 4c3: i2l
      // 4c4: lxor
      // 4c5: l2i
      // 4c6: iadd
      // 4c7: ldc2_w 1385917198
      // 4ca: l2i
      // 4cb: ldc_w -1077733282
      // 4ce: ixor
      // 4cf: isub
      // 4d0: istore 11
      // 4d2: goto 258
      // 4d5: ldc2_w 443404641
      // 4d8: l2i
      // 4d9: ldc_w 1417909889
      // 4dc: ixor
      // 4dd: ldc_w 1715858904
      // 4e0: i2l
      // 4e1: ldc_w 2101908610
      // 4e4: i2l
      // 4e5: lxor
      // 4e6: l2i
      // 4e7: ixor
      // 4e8: ldc2_w -605255988
      // 4eb: l2i
      // 4ec: ldc_w -198236968
      // 4ef: ixor
      // 4f0: iadd
      // 4f1: istore 11
      // 4f3: goto 258
      // 4f6: ldc2_w 1515671796
      // 4f9: l2i
      // 4fa: ldc_w 820468524
      // 4fd: ixor
      // 4fe: istore 11
      // 500: iload 11
      // 502: ldc_w 77244550
      // 505: i2l
      // 506: ldc_w -637935750
      // 509: i2l
      // 50a: lxor
      // 50b: l2i
      // 50c: invokestatic com/nnpg/aliceclient/access/b/lj.be (II)I
      // 50f: istore 11
      // 511: goto 258
      // 514: ldc_w -1362291276
      // 517: i2l
      // 518: ldc_w -345727753
      // 51b: i2l
      // 51c: lxor
      // 51d: l2i
      // 51e: ldc2_w 1196147804
      // 521: l2i
      // 522: ldc_w 962335084
      // 525: ixor
      // 526: ixor
      // 527: ldc2_w 2126367474
      // 52a: l2i
      // 52b: ldc_w -1044070809
      // 52e: ixor
      // 52f: imul
      // 530: ldc_w 1981964698
      // 533: i2l
      // 534: ldc_w 1277795524
      // 537: i2l
      // 538: lxor
      // 539: l2i
      // 53a: ixor
      // 53b: ldc_w 853238766
      // 53e: i2l
      // 53f: ldc_w 92361990
      // 542: i2l
      // 543: lxor
      // 544: l2i
      // 545: isub
      // 546: istore 11
      // 548: goto 258
      // 54b: ldc2_w 1163910573
      // 54e: l2i
      // 54f: ldc_w 1624110970
      // 552: ixor
      // 553: ldc_w -196891022
      // 556: i2l
      // 557: ldc_w -1537159963
      // 55a: i2l
      // 55b: lxor
      // 55c: l2i
      // 55d: imul
      // 55e: ldc2_w 1521122215
      // 561: l2i
      // 562: ldc_w 1796376977
      // 565: ixor
      // 566: invokestatic java/lang/Math.max (II)I
      // 569: ldc_w 481297848
      // 56c: i2l
      // 56d: ldc_w 452049254
      // 570: i2l
      // 571: lxor
      // 572: l2i
      // 573: ixor
      // 574: ldc_w -273616621
      // 577: i2l
      // 578: ldc_w 1575968567
      // 57b: i2l
      // 57c: lxor
      // 57d: l2i
      // 57e: ixor
      // 57f: istore 11
      // 581: goto 258
      // 584: ldc_w 1067843637
      // 587: i2l
      // 588: ldc_w 1142917789
      // 58b: i2l
      // 58c: lxor
      // 58d: l2i
      // 58e: ldc2_w -1382358940
      // 591: l2i
      // 592: ldc_w 933994188
      // 595: ixor
      // 596: ixor
      // 597: ldc_w -2140056682
      // 59a: i2l
      // 59b: ldc_w -2140056684
      // 59e: i2l
      // 59f: lxor
      // 5a0: l2i
      // 5a1: idiv
      // 5a2: ldc_w 1328495064
      // 5a5: i2l
      // 5a6: ldc_w 978166541
      // 5a9: i2l
      // 5aa: lxor
      // 5ab: l2i
      // 5ac: ixor
      // 5ad: istore 11
      // 5af: goto 258
      // 5b2: ldc2_w -333897242
      // 5b5: l2i
      // 5b6: ldc_w -1303925680
      // 5b9: ixor
      // 5ba: istore 11
      // 5bc: iload 11
      // 5be: ldc2_w -173163720
      // 5c1: l2i
      // 5c2: ldc_w -1248157020
      // 5c5: ixor
      // 5c6: invokestatic com/nnpg/aliceclient/access/b/lj.bf (II)I
      // 5c9: istore 11
      // 5cb: goto 2b8
      // 5ce: ldc_w 216028055
      // 5d1: i2l
      // 5d2: ldc_w 537770332
      // 5d5: i2l
      // 5d6: lxor
      // 5d7: l2i
      // 5d8: istore 11
      // 5da: iload 11
      // 5dc: ldc_w 270236763
      // 5df: i2l
      // 5e0: ldc_w 2146875022
      // 5e3: i2l
      // 5e4: lxor
      // 5e5: l2i
      // 5e6: invokestatic com/nnpg/aliceclient/access/b/lj.bg (II)I
      // 5e9: istore 11
      // 5eb: goto 258
      // 5ee: ldc2_w 2126338918
      // 5f1: l2i
      // 5f2: ldc_w -248564604
      // 5f5: ixor
      // 5f6: istore 11
      // 5f8: iload 11
      // 5fa: ldc_w -269643424
      // 5fd: i2l
      // 5fe: ldc_w 1364590558
      // 601: i2l
      // 602: lxor
      // 603: l2i
      // 604: invokestatic com/nnpg/aliceclient/access/b/lj.bh (II)I
      // 607: istore 11
      // 609: goto 258
      // 60c: ldc2_w -533420011
      // 60f: l2i
      // 610: ldc_w -858176802
      // 613: ixor
      // 614: istore 11
      // 616: iload 11
      // 618: ldc2_w -1738862090
      // 61b: l2i
      // 61c: ldc_w 1868512486
      // 61f: ixor
      // 620: invokestatic com/nnpg/aliceclient/access/b/lj.bi (II)I
      // 623: istore 11
      // 625: goto 258
      // 628: ldc2_w 1279847738
      // 62b: l2i
      // 62c: ldc_w -495856901
      // 62f: ixor
      // 630: ldc_w -1739983139
      // 633: i2l
      // 634: ldc_w 76605364
      // 637: i2l
      // 638: lxor
      // 639: l2i
      // 63a: imul
      // 63b: ldc_w -382995878
      // 63e: i2l
      // 63f: ldc_w -1173091464
      // 642: i2l
      // 643: lxor
      // 644: l2i
      // 645: ixor
      // 646: ldc2_w 1404313448
      // 649: l2i
      // 64a: ldc_w -1350078193
      // 64d: ixor
      // 64e: ixor
      // 64f: ldc_w 1596156306
      // 652: i2l
      // 653: ldc_w -1614866936
      // 656: i2l
      // 657: lxor
      // 658: l2i
      // 659: isub
      // 65a: istore 11
      // 65c: goto 258
      // 65f: ldc2_w 7055581
      // 662: l2i
      // 663: ldc_w 746996246
      // 666: ixor
      // 667: istore 11
      // 669: iload 11
      // 66b: ldc2_w -2138067052
      // 66e: l2i
      // 66f: ldc_w -841789803
      // 672: ixor
      // 673: invokestatic com/nnpg/aliceclient/access/b/lj.bj (II)I
      // 676: istore 11
      // 678: goto 258
      // 67b: ldc_w -172732478
      // 67e: i2l
      // 67f: ldc_w -2072918953
      // 682: i2l
      // 683: lxor
      // 684: l2i
      // 685: istore 11
      // 687: iload 11
      // 689: ldc2_w -502201582
      // 68c: l2i
      // 68d: ldc_w 790136411
      // 690: ixor
      // 691: invokestatic com/nnpg/aliceclient/access/b/lj.bk (II)I
      // 694: istore 11
      // 696: goto 258
      // 699: ldc2_w -1002988241
      // 69c: l2i
      // 69d: ldc_w -1303296614
      // 6a0: ixor
      // 6a1: istore 11
      // 6a3: iload 11
      // 6a5: ldc2_w 1356844732
      // 6a8: l2i
      // 6a9: ldc_w 754576751
      // 6ac: ixor
      // 6ad: invokestatic com/nnpg/aliceclient/access/b/lj.bl (II)I
      // 6b0: istore 11
      // 6b2: goto 258
      // 6b5: ldc_w -1376982131
      // 6b8: i2l
      // 6b9: ldc_w -2130640570
      // 6bc: i2l
      // 6bd: lxor
      // 6be: l2i
      // 6bf: istore 11
      // 6c1: iload 11
      // 6c3: ldc2_w 1127371427
      // 6c6: l2i
      // 6c7: ldc_w 1412536389
      // 6ca: ixor
      // 6cb: invokestatic com/nnpg/aliceclient/access/b/lj.bm (II)I
      // 6ce: istore 11
      // 6d0: goto 258
      // 6d3: ldc_w 1420679523
      // 6d6: i2l
      // 6d7: ldc_w 181832045
      // 6da: i2l
      // 6db: lxor
      // 6dc: l2i
      // 6dd: ldc_w 1074009708
      // 6e0: i2l
      // 6e1: ldc_w -1977100340
      // 6e4: i2l
      // 6e5: lxor
      // 6e6: l2i
      // 6e7: invokestatic java/lang/Math.max (II)I
      // 6ea: ldc2_w 1252562371
      // 6ed: l2i
      // 6ee: ldc_w -159860847
      // 6f1: ixor
      // 6f2: iadd
      // 6f3: ldc_w 2057100276
      // 6f6: i2l
      // 6f7: ldc_w -46478197
      // 6fa: i2l
      // 6fb: lxor
      // 6fc: l2i
      // 6fd: imul
      // 6fe: ldc_w 164087227
      // 701: i2l
      // 702: ldc_w 1618298518
      // 705: i2l
      // 706: lxor
      // 707: l2i
      // 708: iadd
      // 709: istore 11
      // 70b: goto 258
      // 70e: ldc2_w -609404318
      // 711: l2i
      // 712: ldc_w 1785060600
      // 715: ixor
      // 716: istore 11
      // 718: iload 11
      // 71a: ldc_w 1367226599
      // 71d: i2l
      // 71e: ldc_w 742391266
      // 721: i2l
      // 722: lxor
      // 723: l2i
      // 724: invokestatic com/nnpg/aliceclient/access/b/lj.bn (II)I
      // 727: istore 11
      // 729: goto 258
      // 72c: ldc2_w -1407524065
      // 72f: l2i
      // 730: ldc_w -228478191
      // 733: ixor
      // 734: ldc_w 336012203
      // 737: i2l
      // 738: ldc_w -568008181
      // 73b: i2l
      // 73c: lxor
      // 73d: l2i
      // 73e: invokestatic java/lang/Math.max (II)I
      // 741: ldc2_w -1122726361
      // 744: l2i
      // 745: ldc_w 29666421
      // 748: ixor
      // 749: iadd
      // 74a: ldc2_w 1338993355
      // 74d: l2i
      // 74e: ldc_w -932610636
      // 751: ixor
      // 752: imul
      // 753: ldc2_w 1370314917
      // 756: l2i
      // 757: ldc_w 941611912
      // 75a: ixor
      // 75b: iadd
      // 75c: istore 11
      // 75e: goto 258
      // 761: ldc2_w 68737077
      // 764: l2i
      // 765: ldc_w -1962996080
      // 768: ixor
      // 769: istore 11
      // 76b: iload 11
      // 76d: ldc2_w -195270205
      // 770: l2i
      // 771: ldc_w 1777384218
      // 774: ixor
      // 775: invokestatic com/nnpg/aliceclient/access/b/lj.bo (II)I
      // 778: istore 11
      // 77a: goto 2d0
      // 77d: ldc2_w 1765927251
      // 780: l2i
      // 781: ldc_w 442526172
      // 784: ixor
      // 785: ldc_w 941858302
      // 788: i2l
      // 789: ldc_w -942685294
      // 78c: i2l
      // 78d: lxor
      // 78e: l2i
      // 78f: invokestatic java/lang/Math.max (II)I
      // 792: ldc2_w -1340582533
      // 795: l2i
      // 796: ldc_w -844009545
      // 799: ixor
      // 79a: iadd
      // 79b: ldc_w 1097873440
      // 79e: i2l
      // 79f: ldc_w 582653207
      // 7a2: i2l
      // 7a3: lxor
      // 7a4: l2i
      // 7a5: iadd
      // 7a6: istore 11
      // 7a8: goto 2d0
      // 7ab: ldc_w 930824772
      // 7ae: i2l
      // 7af: ldc_w 234549725
      // 7b2: i2l
      // 7b3: lxor
      // 7b4: l2i
      // 7b5: ldc_w -1273758117
      // 7b8: i2l
      // 7b9: ldc_w 2076029997
      // 7bc: i2l
      // 7bd: lxor
      // 7be: l2i
      // 7bf: iadd
      // 7c0: ldc_w 246974827
      // 7c3: i2l
      // 7c4: ldc_w 1471663936
      // 7c7: i2l
      // 7c8: lxor
      // 7c9: l2i
      // 7ca: ixor
      // 7cb: ldc_w 767622795
      // 7ce: i2l
      // 7cf: ldc_w 712322623
      // 7d2: i2l
      // 7d3: lxor
      // 7d4: l2i
      // 7d5: ixor
      // 7d6: istore 11
      // 7d8: goto 2d0
      // 7db: ldc_w -1955587860
      // 7de: i2l
      // 7df: ldc_w 1828815544
      // 7e2: i2l
      // 7e3: lxor
      // 7e4: l2i
      // 7e5: ldc_w -1307880334
      // 7e8: i2l
      // 7e9: ldc_w -775479283
      // 7ec: i2l
      // 7ed: lxor
      // 7ee: l2i
      // 7ef: imul
      // 7f0: ldc_w 889587146
      // 7f3: i2l
      // 7f4: ldc_w -1364187311
      // 7f7: i2l
      // 7f8: lxor
      // 7f9: l2i
      // 7fa: ixor
      // 7fb: ldc2_w -1139585039
      // 7fe: l2i
      // 7ff: ldc_w 2054188892
      // 802: ixor
      // 803: ixor
      // 804: ldc2_w -720447929
      // 807: l2i
      // 808: ldc_w -332272252
      // 80b: ixor
      // 80c: iadd
      // 80d: ldc2_w 490228549
      // 810: l2i
      // 811: ldc_w -514734988
      // 814: ixor
      // 815: iadd
      // 816: istore 11
      // 818: goto 2d0
      // 81b: ldc2_w -1727250711
      // 81e: l2i
      // 81f: ldc_w 2080093609
      // 822: ixor
      // 823: ldc_w -640541512
      // 826: i2l
      // 827: ldc_w 1068527818
      // 82a: i2l
      // 82b: lxor
      // 82c: l2i
      // 82d: invokestatic java/lang/Math.max (II)I
      // 830: ldc_w -1976500306
      // 833: i2l
      // 834: ldc_w -455150289
      // 837: i2l
      // 838: lxor
      // 839: l2i
      // 83a: isub
      // 83b: ldc_w -1753741905
      // 83e: i2l
      // 83f: ldc_w 1596809127
      // 842: i2l
      // 843: lxor
      // 844: l2i
      // 845: iadd
      // 846: istore 11
      // 848: goto 2f4
      // 84b: ldc_w -1418828944
      // 84e: ldc2_w 1917136733
      // 851: l2i
      // 852: ldc_w 847978704
      // 855: ixor
      // 856: isub
      // 857: ldc_w -516798652
      // 85a: i2l
      // 85b: ldc_w -1269059747
      // 85e: i2l
      // 85f: lxor
      // 860: l2i
      // 861: ixor
      // 862: istore 11
      // 864: goto 2f4
      // 867: ldc2_w 696300007
      // 86a: l2i
      // 86b: ldc_w 1584592897
      // 86e: ixor
      // 86f: ldc_w 1033448363
      // 872: i2l
      // 873: ldc_w -1550349910
      // 876: i2l
      // 877: lxor
      // 878: l2i
      // 879: isub
      // 87a: ldc_w -1120704437
      // 87d: iadd
      // 87e: ldc2_w -1051403495
      // 881: l2i
      // 882: ldc_w -1051403490
      // 885: ixor
      // 886: idiv
      // 887: ldc_w 1452086674
      // 88a: i2l
      // 88b: ldc_w -407594261
      // 88e: i2l
      // 88f: lxor
      // 890: l2i
      // 891: isub
      // 892: istore 11
      // 894: goto 2f4
      // 897: ldc2_w 1655186507
      // 89a: l2i
      // 89b: ldc_w 1854194782
      // 89e: ixor
      // 89f: ldc2_w -1693303046
      // 8a2: l2i
      // 8a3: ldc_w -2034919814
      // 8a6: ixor
      // 8a7: iadd
      // 8a8: ldc_w -1678007780
      // 8ab: i2l
      // 8ac: ldc_w 647895177
      // 8af: i2l
      // 8b0: lxor
      // 8b1: l2i
      // 8b2: imul
      // 8b3: ldc2_w -918641464
      // 8b6: l2i
      // 8b7: ldc_w 1361993612
      // 8ba: ixor
      // 8bb: iadd
      // 8bc: istore 11
      // 8be: goto 2f4
      // 8c1: ldc_w -1925310181
      // 8c4: i2l
      // 8c5: ldc_w 1476752438
      // 8c8: i2l
      // 8c9: lxor
      // 8ca: l2i
      // 8cb: istore 11
      // 8cd: iload 11
      // 8cf: ldc2_w -1906291415
      // 8d2: l2i
      // 8d3: ldc_w 600639434
      // 8d6: ixor
      // 8d7: invokestatic com/nnpg/aliceclient/access/b/lj.bp (II)I
      // 8da: istore 11
      // 8dc: goto 2f4
      // 8df: ldc2_w -1163173046
      // 8e2: l2i
      // 8e3: ldc_w 510069284
      // 8e6: ixor
      // 8e7: ldc_w 971619127
      // 8ea: i2l
      // 8eb: ldc_w -793637146
      // 8ee: i2l
      // 8ef: lxor
      // 8f0: l2i
      // 8f1: ixor
      // 8f2: ldc2_w -775700983
      // 8f5: l2i
      // 8f6: ldc_w 1897669981
      // 8f9: ixor
      // 8fa: iadd
      // 8fb: ldc_w 1502294485
      // 8fe: i2l
      // 8ff: ldc_w -785143838
      // 902: i2l
      // 903: lxor
      // 904: l2i
      // 905: invokestatic java/lang/Math.max (II)I
      // 908: ldc2_w 691407602
      // 90b: l2i
      // 90c: ldc_w 2019838238
      // 90f: ixor
      // 910: iadd
      // 911: istore 11
      // 913: goto 2f4
      // 916: ldc_w 1269509316
      // 919: i2l
      // 91a: ldc_w 1151529126
      // 91d: i2l
      // 91e: lxor
      // 91f: l2i
      // 920: ldc_w -749735980
      // 923: i2l
      // 924: ldc_w -1524768686
      // 927: i2l
      // 928: lxor
      // 929: l2i
      // 92a: isub
      // 92b: ldc_w -441631456
      // 92e: i2l
      // 92f: ldc_w -441631442
      // 932: i2l
      // 933: lxor
      // 934: l2i
      // 935: idiv
      // 936: ldc_w -1435567701
      // 939: i2l
      // 93a: ldc_w -1435567707
      // 93d: i2l
      // 93e: lxor
      // 93f: l2i
      // 940: idiv
      // 941: ldc_w -1888511613
      // 944: i2l
      // 945: ldc_w 47684684
      // 948: i2l
      // 949: lxor
      // 94a: l2i
      // 94b: invokestatic java/lang/Math.max (II)I
      // 94e: ldc_w -673820763
      // 951: i2l
      // 952: ldc_w 1133502291
      // 955: i2l
      // 956: lxor
      // 957: l2i
      // 958: iadd
      // 959: istore 11
      // 95b: goto 338
      // 95e: ldc2_w -158816029
      // 961: l2i
      // 962: ldc_w 2017951367
      // 965: ixor
      // 966: ldc2_w -603848891
      // 969: l2i
      // 96a: ldc_w 1110518076
      // 96d: ixor
      // 96e: imul
      // 96f: ldc_w 1898846215
      // 972: i2l
      // 973: ldc_w 1898846221
      // 976: i2l
      // 977: lxor
      // 978: l2i
      // 979: idiv
      // 97a: ldc_w 1014138269
      // 97d: i2l
      // 97e: ldc_w 506671030
      // 981: i2l
      // 982: lxor
      // 983: l2i
      // 984: iadd
      // 985: ldc2_w 245465766
      // 988: l2i
      // 989: ldc_w -1225181015
      // 98c: ixor
      // 98d: ixor
      // 98e: ldc2_w -523674816
      // 991: l2i
      // 992: ldc_w -360518181
      // 995: ixor
      // 996: isub
      // 997: istore 11
      // 999: goto 338
      // 99c: ldc2_w 1258445514
      // 99f: l2i
      // 9a0: ldc_w 1525039007
      // 9a3: ixor
      // 9a4: ldc2_w -142170245
      // 9a7: l2i
      // 9a8: ldc_w -1906643500
      // 9ab: ixor
      // 9ac: isub
      // 9ad: ldc2_w 734178381
      // 9b0: l2i
      // 9b1: ldc_w -691249569
      // 9b4: ixor
      // 9b5: iadd
      // 9b6: ldc_w -619140559
      // 9b9: i2l
      // 9ba: ldc_w -619140552
      // 9bd: i2l
      // 9be: lxor
      // 9bf: l2i
      // 9c0: idiv
      // 9c1: ldc_w -2116585747
      // 9c4: i2l
      // 9c5: ldc_w 168650645
      // 9c8: i2l
      // 9c9: lxor
      // 9ca: l2i
      // 9cb: invokestatic java/lang/Math.max (II)I
      // 9ce: ldc2_w -49689206
      // 9d1: l2i
      // 9d2: ldc_w -1656382692
      // 9d5: ixor
      // 9d6: isub
      // 9d7: istore 11
      // 9d9: goto 338
      // 9dc: ldc2_w -1335807195
      // 9df: l2i
      // 9e0: ldc_w -1205750509
      // 9e3: ixor
      // 9e4: ldc2_w -502885508
      // 9e7: l2i
      // 9e8: ldc_w 262052083
      // 9eb: ixor
      // 9ec: isub
      // 9ed: ldc2_w 1099037972
      // 9f0: l2i
      // 9f1: ldc_w 1099037968
      // 9f4: ixor
      // 9f5: idiv
      // 9f6: ldc2_w 1461806098
      // 9f9: l2i
      // 9fa: ldc_w -169648661
      // 9fd: ixor
      // 9fe: iadd
      // 9ff: istore 11
      // a01: goto 378
      // a04: ldc_w -207506780
      // a07: istore 11
      // a09: iload 11
      // a0b: ldc_w -1088806146
      // a0e: i2l
      // a0f: ldc_w 2080092668
      // a12: i2l
      // a13: lxor
      // a14: l2i
      // a15: invokestatic com/nnpg/aliceclient/access/b/lj.bq (II)I
      // a18: istore 11
      // a1a: goto 338
      // a1d: ldc_w 1358980860
      // a20: i2l
      // a21: ldc_w 1560480066
      // a24: i2l
      // a25: lxor
      // a26: l2i
      // a27: ldc2_w -1273002770
      // a2a: l2i
      // a2b: ldc_w 827239693
      // a2e: ixor
      // a2f: imul
      // a30: ldc2_w -381824484
      // a33: l2i
      // a34: ldc_w -850319865
      // a37: ixor
      // a38: iadd
      // a39: ldc_w -1417591163
      // a3c: iadd
      // a3d: ldc2_w -1136658152
      // a40: l2i
      // a41: ldc_w 1206207540
      // a44: ixor
      // a45: ixor
      // a46: ldc2_w 1422621973
      // a49: l2i
      // a4a: ldc_w 675206390
      // a4d: ixor
      // a4e: ixor
      // a4f: istore 11
      // a51: goto 338
      // a54: ldc_w 13554089
      // a57: i2l
      // a58: ldc_w -60741773
      // a5b: i2l
      // a5c: lxor
      // a5d: l2i
      // a5e: ldc_w -1936753187
      // a61: i2l
      // a62: ldc_w -1936753193
      // a65: i2l
      // a66: lxor
      // a67: l2i
      // a68: idiv
      // a69: ldc_w 379604908
      // a6c: i2l
      // a6d: ldc_w -1401025386
      // a70: i2l
      // a71: lxor
      // a72: l2i
      // a73: ixor
      // a74: ldc2_w 934343831
      // a77: l2i
      // a78: ldc_w 128007332
      // a7b: ixor
      // a7c: ixor
      // a7d: ldc2_w -982675974
      // a80: l2i
      // a81: ldc_w 590115681
      // a84: ixor
      // a85: iadd
      // a86: istore 11
      // a88: goto 2a0
      // a8b: ldc2_w 519314347
      // a8e: l2i
      // a8f: ldc_w -1226244042
      // a92: ixor
      // a93: istore 11
      // a95: iload 11
      // a97: ldc_w -1175594025
      // a9a: i2l
      // a9b: ldc_w 59230508
      // a9e: i2l
      // a9f: lxor
      // aa0: l2i
      // aa1: invokestatic com/nnpg/aliceclient/access/b/lj.br (II)I
      // aa4: istore 11
      // aa6: goto 320
      // aa9: ldc_w -1447686445
      // aac: i2l
      // aad: ldc_w -976902314
      // ab0: i2l
      // ab1: lxor
      // ab2: l2i
      // ab3: istore 11
      // ab5: iload 11
      // ab7: ldc_w -413147142
      // aba: i2l
      // abb: ldc_w -410059879
      // abe: i2l
      // abf: lxor
      // ac0: l2i
      // ac1: invokestatic com/nnpg/aliceclient/access/b/lj.bs (II)I
      // ac4: istore 11
      // ac6: goto 360
      // try (23 -> 30): 1242 null
      // try (31 -> 38): 1242 null
      // try (39 -> 43): 1242 null
      // try (112 -> 124): 1274 java/lang/ArithmeticException
      // try (180 -> 195): 1289 null
      // try (196 -> 200): 1289 null
   }

   private void o(hH param1, boolean param2) {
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
      // 000: ldc_w -2111579304
      // 003: i2l
      // 004: ldc_w 1019764884
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 5
      // 00c: iload 5
      // 00e: ldc_w -1769050307
      // 011: i2l
      // 012: ldc_w -1923761342
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/lj.bV (II)I
      // 01b: istore 5
      // 01d: goto 0de
      // 020: aload 0
      // 021: getfield com/nnpg/aliceclient/access/b/eG.C Ljava/lang/Object;
      // 024: dup
      // 025: astore 3
      // 026: monitorenter
      // 027: goto 1cf
      // 02a: aload 0
      // 02b: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 02e: ifne 208
      // 031: goto 246
      // 034: aload 0
      // 035: getfield com/nnpg/aliceclient/access/b/eG.M J
      // 038: aload 0
      // 039: getfield com/nnpg/aliceclient/access/b/eG.D J
      // 03c: lcmp
      // 03d: ifne 27d
      // 040: goto 29b
      // 043: aload 0
      // 044: getfield com/nnpg/aliceclient/access/b/eG.N Lcom/nnpg/aliceclient/access/b/hH;
      // 047: aload 1
      // 048: if_acmpeq 2b7
      // 04b: goto 2d5
      // 04e: aload 3
      // 04f: monitorexit
      // 050: goto 317
      // 053: return
      // 054: aload 3
      // 055: monitorexit
      // 056: goto 333
      // 059: goto 353
      // 05c: astore 4
      // 05e: aload 3
      // 05f: monitorexit
      // 060: goto 38c
      // 063: aload 4
      // 065: athrow
      // 066: iload 2
      // 067: ifne 3aa
      // 06a: goto 3c1
      // 06d: aload 0
      // 06e: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 071: sipush 183
      // 074: aaload
      // 075: invokevirtual com/nnpg/aliceclient/access/b/eG.B (Ljava/lang/String;)V
      // 078: return
      // 079: aload 0
      // 07a: getfield com/nnpg/aliceclient/access/b/eG.r Lcom/nnpg/aliceclient/access/b/jx;
      // 07d: aload 0
      // 07e: getfield com/nnpg/aliceclient/access/b/eG.L J
      // 081: invokevirtual com/nnpg/aliceclient/access/b/jx.e (J)Z
      // 084: ifne 401
      // 087: goto 431
      // 08a: aload 0
      // 08b: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 08e: bipush 97
      // 090: aaload
      // 091: invokevirtual com/nnpg/aliceclient/access/b/eG.v (Ljava/lang/String;)V
      // 094: return
      // 095: aload 0
      // 096: invokevirtual com/nnpg/aliceclient/access/b/eG.J ()Z
      // 099: ifne 44f
      // 09c: goto 46b
      // 09f: return
      // 0a0: aload 0
      // 0a1: aconst_null
      // 0a2: putfield com/nnpg/aliceclient/access/b/eG.N Lcom/nnpg/aliceclient/access/b/hH;
      // 0a5: aload 0
      // 0a6: getfield com/nnpg/aliceclient/access/b/eG.q Lcom/nnpg/aliceclient/access/b/nI;
      // 0a9: invokeinterface com/nnpg/aliceclient/access/b/nI.gateOpened ()V 1
      // 0ae: aload 0
      // 0af: ldc_w 1432739562
      // 0b2: i2l
      // 0b3: ldc_w 1432739562
      // 0b6: i2l
      // 0b7: lxor
      // 0b8: l2i
      // 0b9: putfield com/nnpg/aliceclient/access/b/eG.Q I
      // 0bc: aload 0
      // 0bd: ldc2_w -2030507655
      // 0c0: l2i
      // 0c1: ldc_w -2030507655
      // 0c4: ixor
      // 0c5: putfield com/nnpg/aliceclient/access/b/eG.S I
      // 0c8: aload 0
      // 0c9: ldc2_w -1945263874
      // 0cc: l2i
      // 0cd: ldc_w -1945263874
      // 0d0: ixor
      // 0d1: putfield com/nnpg/aliceclient/access/b/eG.U Z
      // 0d4: aload 0
      // 0d5: getstatic com/nnpg/aliceclient/access/b/ub.h Lcom/nnpg/aliceclient/access/b/ub;
      // 0d8: aconst_null
      // 0d9: invokevirtual com/nnpg/aliceclient/access/b/eG.Z (Lcom/nnpg/aliceclient/access/b/ub;Ljava/lang/String;)Z
      // 0dc: pop
      // 0dd: return
      // 0de: iload 5
      // 0e0: tableswitch -192 -713785867 -713785866 148 -192
      // 0f8: iload 5
      // 0fa: tableswitch -208 -1575744774 -1575744760 -198 -91 -112 -208 -167 157 -129 -141 -148 -166 -101 -161 -90 -172 -183
      // 144: iload 5
      // 146: tableswitch -234 1596954724 1596954725 -234 94
      // 15c: iload 5
      // 15e: tableswitch -251 2147174720 2147174721 -251 110
      // 174: nop
      // 175: invokestatic com/nnpg/aliceclient/access/b/gQ.k ()Ljava/util/List;
      // 178: pop
      // 179: ldc_w -643248853
      // 17c: i2l
      // 17d: ldc_w -2114871952
      // 180: i2l
      // 181: lxor
      // 182: l2i
      // 183: istore 5
      // 185: iload 5
      // 187: ldc2_w -1187060340
      // 18a: l2i
      // 18b: ldc_w -35364458
      // 18e: ixor
      // 18f: invokestatic com/nnpg/aliceclient/access/b/lj.bL (II)I
      // 192: istore 5
      // 194: goto 0de
      // 197: ldc2_w 670701341
      // 19a: l2i
      // 19b: ldc_w 670701328
      // 19e: ixor
      // 19f: invokestatic com/nnpg/aliceclient/utils/SlotUtils.isArmor (I)Z
      // 1a2: pop
      // 1a3: return
      // 1a4: nop
      // 1a5: invokestatic com/nnpg/aliceclient/bridge/VelocityPlusPlusBridge.shouldCancelPushOutOfBlocks ()Z
      // 1a8: pop
      // 1a9: ldc_w 892701969
      // 1ac: i2l
      // 1ad: ldc_w -1168683586
      // 1b0: i2l
      // 1b1: lxor
      // 1b2: l2i
      // 1b3: ldc_w 1713368260
      // 1b6: i2l
      // 1b7: ldc_w 1141188364
      // 1ba: i2l
      // 1bb: lxor
      // 1bc: l2i
      // 1bd: ixor
      // 1be: ldc2_w -1136311673
      // 1c1: l2i
      // 1c2: ldc_w -616612510
      // 1c5: ixor
      // 1c6: ixor
      // 1c7: istore 5
      // 1c9: goto 144
      // 1cc: nop
      // 1cd: aconst_null
      // 1ce: athrow
      // 1cf: ldc_w -442608746
      // 1d2: i2l
      // 1d3: ldc_w 1186470258
      // 1d6: i2l
      // 1d7: lxor
      // 1d8: l2i
      // 1d9: ldc2_w -1564631638
      // 1dc: l2i
      // 1dd: ldc_w 431663114
      // 1e0: ixor
      // 1e1: invokestatic java/lang/Math.max (II)I
      // 1e4: ldc_w 726101790
      // 1e7: i2l
      // 1e8: ldc_w -1830059299
      // 1eb: i2l
      // 1ec: lxor
      // 1ed: l2i
      // 1ee: imul
      // 1ef: ldc_w -1843902794
      // 1f2: i2l
      // 1f3: ldc_w -1965098
      // 1f6: i2l
      // 1f7: lxor
      // 1f8: l2i
      // 1f9: isub
      // 1fa: ldc2_w 1757259385
      // 1fd: l2i
      // 1fe: ldc_w -769061126
      // 201: ixor
      // 202: isub
      // 203: istore 5
      // 205: goto 0f8
      // 208: ldc2_w -2034813473
      // 20b: l2i
      // 20c: ldc_w 587887965
      // 20f: ixor
      // 210: ldc2_w -866936251
      // 213: l2i
      // 214: ldc_w -1655389556
      // 217: ixor
      // 218: isub
      // 219: ldc2_w 120264616
      // 21c: l2i
      // 21d: ldc_w 1034364057
      // 220: ixor
      // 221: imul
      // 222: ldc2_w 680551805
      // 225: l2i
      // 226: ldc_w 1936804384
      // 229: ixor
      // 22a: invokestatic java/lang/Math.max (II)I
      // 22d: ldc2_w 1664456905
      // 230: l2i
      // 231: ldc_w 1388401642
      // 234: ixor
      // 235: imul
      // 236: ldc_w -573673812
      // 239: i2l
      // 23a: ldc_w -1306115300
      // 23d: i2l
      // 23e: lxor
      // 23f: l2i
      // 240: isub
      // 241: istore 5
      // 243: goto 0f8
      // 246: ldc_w -1562990470
      // 249: i2l
      // 24a: ldc_w -1332847462
      // 24d: i2l
      // 24e: lxor
      // 24f: l2i
      // 250: ldc2_w -410377139
      // 253: l2i
      // 254: ldc_w -782274455
      // 257: ixor
      // 258: invokestatic java/lang/Math.max (II)I
      // 25b: ldc_w -1240450782
      // 25e: i2l
      // 25f: ldc_w -1860818889
      // 262: i2l
      // 263: lxor
      // 264: l2i
      // 265: iadd
      // 266: ldc2_w 1509282468
      // 269: l2i
      // 26a: ldc_w 838897259
      // 26d: ixor
      // 26e: ixor
      // 26f: ldc2_w -1994418829
      // 272: l2i
      // 273: ldc_w 489006719
      // 276: ixor
      // 277: ixor
      // 278: istore 5
      // 27a: goto 0f8
      // 27d: ldc_w -1071991705
      // 280: i2l
      // 281: ldc_w 1705506021
      // 284: i2l
      // 285: lxor
      // 286: l2i
      // 287: istore 5
      // 289: iload 5
      // 28b: ldc2_w -369671914
      // 28e: l2i
      // 28f: ldc_w 1552236660
      // 292: ixor
      // 293: invokestatic com/nnpg/aliceclient/access/b/lj.bM (II)I
      // 296: istore 5
      // 298: goto 0f8
      // 29b: ldc2_w -2065832111
      // 29e: l2i
      // 29f: ldc_w 281826783
      // 2a2: ixor
      // 2a3: istore 5
      // 2a5: iload 5
      // 2a7: ldc2_w -261795901
      // 2aa: l2i
      // 2ab: ldc_w -712434063
      // 2ae: ixor
      // 2af: invokestatic com/nnpg/aliceclient/access/b/lj.bN (II)I
      // 2b2: istore 5
      // 2b4: goto 0f8
      // 2b7: ldc2_w 315077658
      // 2ba: l2i
      // 2bb: ldc_w 599259699
      // 2be: ixor
      // 2bf: istore 5
      // 2c1: iload 5
      // 2c3: ldc_w 373245251
      // 2c6: i2l
      // 2c7: ldc_w -1674605290
      // 2ca: i2l
      // 2cb: lxor
      // 2cc: l2i
      // 2cd: invokestatic com/nnpg/aliceclient/access/b/lj.bO (II)I
      // 2d0: istore 5
      // 2d2: goto 0f8
      // 2d5: ldc2_w 1814820948
      // 2d8: l2i
      // 2d9: ldc_w -912869162
      // 2dc: ixor
      // 2dd: ldc2_w 464364699
      // 2e0: l2i
      // 2e1: ldc_w 1252719698
      // 2e4: ixor
      // 2e5: isub
      // 2e6: ldc_w 523246140
      // 2e9: i2l
      // 2ea: ldc_w 633088269
      // 2ed: i2l
      // 2ee: lxor
      // 2ef: l2i
      // 2f0: imul
      // 2f1: ldc_w 751593
      // 2f4: i2l
      // 2f5: ldc_w 1542084788
      // 2f8: i2l
      // 2f9: lxor
      // 2fa: l2i
      // 2fb: invokestatic java/lang/Math.max (II)I
      // 2fe: ldc2_w -1191479912
      // 301: l2i
      // 302: ldc_w -1995456837
      // 305: ixor
      // 306: imul
      // 307: ldc_w 1957500020
      // 30a: i2l
      // 30b: ldc_w 457521604
      // 30e: i2l
      // 30f: lxor
      // 310: l2i
      // 311: isub
      // 312: istore 5
      // 314: goto 0f8
      // 317: ldc2_w -1498794452
      // 31a: l2i
      // 31b: ldc_w -423774045
      // 31e: ixor
      // 31f: istore 5
      // 321: iload 5
      // 323: ldc2_w -473253667
      // 326: l2i
      // 327: ldc_w -220548135
      // 32a: ixor
      // 32b: invokestatic com/nnpg/aliceclient/access/b/lj.bP (II)I
      // 32e: istore 5
      // 330: goto 0f8
      // 333: ldc_w 982239553
      // 336: i2l
      // 337: ldc_w -867119763
      // 33a: i2l
      // 33b: lxor
      // 33c: l2i
      // 33d: istore 5
      // 33f: iload 5
      // 341: ldc_w 1611730257
      // 344: i2l
      // 345: ldc_w 2064476543
      // 348: i2l
      // 349: lxor
      // 34a: l2i
      // 34b: invokestatic com/nnpg/aliceclient/access/b/lj.bQ (II)I
      // 34e: istore 5
      // 350: goto 0f8
      // 353: ldc2_w 1695574743
      // 356: l2i
      // 357: ldc_w 493702033
      // 35a: ixor
      // 35b: ldc2_w 391510356
      // 35e: l2i
      // 35f: ldc_w 1166683538
      // 362: ixor
      // 363: invokestatic java/lang/Math.max (II)I
      // 366: ldc2_w -777602573
      // 369: l2i
      // 36a: ldc_w 516932116
      // 36d: ixor
      // 36e: isub
      // 36f: ldc_w 1498231428
      // 372: i2l
      // 373: ldc_w 1772599480
      // 376: i2l
      // 377: lxor
      // 378: l2i
      // 379: iadd
      // 37a: ldc2_w 207231582
      // 37d: l2i
      // 37e: ldc_w -644700141
      // 381: ixor
      // 382: iadd
      // 383: ldc_w -229824230
      // 386: iadd
      // 387: istore 5
      // 389: goto 0f8
      // 38c: ldc_w -280259084
      // 38f: i2l
      // 390: ldc_w -926032621
      // 393: i2l
      // 394: lxor
      // 395: l2i
      // 396: istore 5
      // 398: iload 5
      // 39a: ldc2_w -336381470
      // 39d: l2i
      // 39e: ldc_w 623686371
      // 3a1: ixor
      // 3a2: invokestatic com/nnpg/aliceclient/access/b/lj.bR (II)I
      // 3a5: istore 5
      // 3a7: goto 15c
      // 3aa: ldc2_w 10365285
      // 3ad: l2i
      // 3ae: ldc_w -1051625230
      // 3b1: ixor
      // 3b2: istore 5
      // 3b4: iload 5
      // 3b6: ldc_w -131138883
      // 3b9: invokestatic com/nnpg/aliceclient/access/b/lj.bS (II)I
      // 3bc: istore 5
      // 3be: goto 0f8
      // 3c1: ldc2_w -2053091130
      // 3c4: l2i
      // 3c5: ldc_w -332892858
      // 3c8: ixor
      // 3c9: ldc2_w 941110736
      // 3cc: l2i
      // 3cd: ldc_w -998131940
      // 3d0: ixor
      // 3d1: isub
      // 3d2: ldc_w -198204624
      // 3d5: i2l
      // 3d6: ldc_w -1388656576
      // 3d9: i2l
      // 3da: lxor
      // 3db: l2i
      // 3dc: invokestatic java/lang/Math.max (II)I
      // 3df: ldc_w -875153122
      // 3e2: i2l
      // 3e3: ldc_w -216120330
      // 3e6: i2l
      // 3e7: lxor
      // 3e8: l2i
      // 3e9: iadd
      // 3ea: ldc2_w 1898878929
      // 3ed: l2i
      // 3ee: ldc_w 1898878933
      // 3f1: ixor
      // 3f2: idiv
      // 3f3: ldc2_w 433206382
      // 3f6: l2i
      // 3f7: ldc_w -1586202636
      // 3fa: ixor
      // 3fb: iadd
      // 3fc: istore 5
      // 3fe: goto 0f8
      // 401: ldc_w -951176828
      // 404: i2l
      // 405: ldc_w 1371797328
      // 408: i2l
      // 409: lxor
      // 40a: l2i
      // 40b: ldc_w 913039193
      // 40e: i2l
      // 40f: ldc_w -1907736868
      // 412: i2l
      // 413: lxor
      // 414: l2i
      // 415: ixor
      // 416: ldc_w -1914594423
      // 419: i2l
      // 41a: ldc_w -1914594425
      // 41d: i2l
      // 41e: lxor
      // 41f: l2i
      // 420: idiv
      // 421: ldc_w 1057971875
      // 424: i2l
      // 425: ldc_w 1582185250
      // 428: i2l
      // 429: lxor
      // 42a: l2i
      // 42b: isub
      // 42c: istore 5
      // 42e: goto 0f8
      // 431: ldc2_w 1229510108
      // 434: l2i
      // 435: ldc_w -1867129364
      // 438: ixor
      // 439: istore 5
      // 43b: iload 5
      // 43d: ldc_w 2008195345
      // 440: i2l
      // 441: ldc_w 824167550
      // 444: i2l
      // 445: lxor
      // 446: l2i
      // 447: invokestatic com/nnpg/aliceclient/access/b/lj.bT (II)I
      // 44a: istore 5
      // 44c: goto 0f8
      // 44f: ldc2_w 1309434393
      // 452: l2i
      // 453: ldc_w -1147505648
      // 456: ixor
      // 457: istore 5
      // 459: iload 5
      // 45b: ldc2_w -189478778
      // 45e: l2i
      // 45f: ldc_w 1200203573
      // 462: ixor
      // 463: invokestatic com/nnpg/aliceclient/access/b/lj.bU (II)I
      // 466: istore 5
      // 468: goto 0f8
      // 46b: ldc_w 2146978622
      // 46e: i2l
      // 46f: ldc_w -1204023965
      // 472: i2l
      // 473: lxor
      // 474: l2i
      // 475: ldc2_w -1024511164
      // 478: l2i
      // 479: ldc_w -1024511165
      // 47c: ixor
      // 47d: idiv
      // 47e: ldc_w 1504585068
      // 481: i2l
      // 482: ldc_w -1646644115
      // 485: i2l
      // 486: lxor
      // 487: l2i
      // 488: imul
      // 489: ldc2_w -1553760987
      // 48c: l2i
      // 48d: ldc_w -1553760982
      // 490: ixor
      // 491: idiv
      // 492: ldc2_w 787709586
      // 495: l2i
      // 496: ldc_w 2073941652
      // 499: ixor
      // 49a: ixor
      // 49b: istore 5
      // 49d: goto 0f8
      // 4a0: ldc_w -190202632
      // 4a3: i2l
      // 4a4: ldc_w 906288383
      // 4a7: i2l
      // 4a8: lxor
      // 4a9: l2i
      // 4aa: ldc_w 862300610
      // 4ad: i2l
      // 4ae: ldc_w 862300619
      // 4b1: i2l
      // 4b2: lxor
      // 4b3: l2i
      // 4b4: idiv
      // 4b5: ldc2_w -336061502
      // 4b8: l2i
      // 4b9: ldc_w 1308112625
      // 4bc: ixor
      // 4bd: ixor
      // 4be: istore 5
      // 4c0: goto 144
      // try (23 -> 42): 553 null
      // try (43 -> 46): 553 null
      // try (47 -> 51): 553 null
   }

   private boolean p() {
      int var1 = Math.max(-1977738590, 59455479)
         + (251718427)
         - (-59693247)
         + (1346628725);

      while (true) {
         int var10000;
         switch (var1) {
            case 1717495877:
               if (this.x == ub.i) {
                  var1 = (
                           Math.max(795503030 ^ -903203786, -963415550)
                              ^ 864598877
                        )
                        / 15
                     ^ -1692500059;
               } else {
                  var1 = Math.max(
                        (Math.max(-1118539313, 2048618881) ^ -427169768)
                           - -1624184480,
                        1734803626
                     )
                     - 17307744;
               }
               continue;
            case 1717495878:
            default:
               if (this.N == null) {
                  var1 = -1347583065 * (916597489) + (46043666);
               } else {
                  var1 = (Math.max(795503030 ^ -903203786, -963415550) ^ 864598877)
                        / 15
                     ^ -1692500059;
               }
               continue;
            case 1717495879:
               throw null;
            case 1717495880:
               var10000 = 1;
               var1 = (Math.max(-1225552492, -522653847) + (-1933577896) ^ -702086752)
                  - -1584714847;
               break;
            case 1717495881:
               if (this.x != ub.h) {
                  var1 = 1272963470;
                  var1 = lj.ev(var1, -1238122693);
               } else {
                  var1 = (
                           Math.max(795503030 ^ -903203786, -963415550)
                              ^ 864598877
                        )
                        / (15)
                     ^ -1692500059;
               }
               continue;
            case 1717495882:
               var10000 = 0;
               var1 = -1225552492;
               var1 = lj.ew(var1, 596197558);
         }

         while (true) {
            switch (var1) {
               case 439662016:
               default:
                  return (boolean)var10000;
               case 439662017:
                  EventBus.LogAction.values();
                  var1 = -793737860;
                  var1 = lj.eu(var1, 1749840176);
            }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void q(aj var1) {
      int var7 = -248085943 * -1088132477 / 16
         + (-1050671081)
         + -1048665324;

      while (true) {
         switch (var7) {
            case 2139117953:
            default:
               if (this.B) {
                  var7 = -2048744173;
                  var7 = lj.eJ(var7, -637018987);
               } else {
                  var7 = -943040850;
                  var7 = lj.eI(var7, 99507659);
               }
               break;
            case 2139117954:
               if (!this.p()) {
                  var7 = 1829274170 + -1868054871 ^ -2110776992;
               } else {
                  var7 = -2018231767;
                  var7 = lj.eK(var7, 1053593763);
               }
               break;
            case 2139117955:
               d.debug("Ignoring a lease renewal in state {}", this.x);
               return;
            case 2139117956:
               long var2;
               try {
                  long var4 = this.s(var1.c());
                  var2 = this.r.d(var1.b(), var4);
               } catch (ArithmeticException var17) {
                  var7 = (1792296091 ^ -1048999894 ^ 1957229810) + 1211632173;
                  switch (var7) {
                     case 658326127:
                        FarmBridge.keepsBreaking();
                     case 658326128:
                  }

                  this.v("lease_clock_invalid");
                  return;
               }

               var7 = (-515957327) / (13) - -1916514870;

               while (true) {
                  switch (var7) {
                     case 1876825844:
                        mJ.c(
                           -1,
                           16,
                           1000,
                           4,
                           3,
                           -15412,
                           100,
                           0,
                           100
                        );
                        kk.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("ag7qrrupcet67", 32) ^ -6332241534724377401L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d195s11eqvqcj", 32) ^ 8022243580371265939L),
                           100,
                           2,
                           -1,
                           127
                        );
                        return;
                     case 1876825845:
                     default:
                        var7 = -611124905;
                        var7 = lj.eL(var7, -486411480);
                        break;
                     case 1876825846:
                        Object var18 = this.C;
                        synchronized (this.C){} // $VF: monitorenter 
                        var7 = 1022378166;
                        var7 = lj.eN(var7, 1654391753);

                        while (true) {
                           switch (var7) {
                              case -1622576318:
                                 jI.l((boolean)((int)2093811408L ^ true), (boolean)((int)337184837L ^ true), 1);
                                 iO.f(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("48tp4tj8ofs1h", 32) ^ 8901123788067303473L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("fqtpvptjgk101", 32) ^ -4814840791592991743L)
                                 );
                              case -1622576315:
                                 if (!L(var1.g(), this.K)) {
                                    var7 = 572744610;
                                    var7 = lj.eP(var7, -135454304);
                                 } else {
                                    var7 = Math.max(-117702014, 1799858766)
                                       - -949820566
                                       - (1678701199)
                                       + 1601412850;
                                 }
                                 break;
                              case -1622576317:
                              default:
                                 try {
                                    this.E = this.E + (Long.parseUnsignedLong("bgihk0bvggqsi", 32) ^ -5167260434980901997L);
                                    // $VF: monitorexit
                                 } catch (Throwable var16) {
                                    Throwable var10000 = var16;
                                    var7 = Math.max(
                                          (1095196695 + 1514467326) / (14),
                                          1567432401
                                       )
                                       - (-319773562);

                                    Throwable var6;
                                    label185:
                                    while (true) {
                                       switch (var7) {
                                          case 1887205963:
                                          default:
                                             boolean var11 = false /* VF: Semaphore variable */;

                                             try {
                                                var11 = true;
                                                var6 = var10000;
                                                // $VF: monitorexit
                                                var11 = false;
                                                break label185;
                                             } finally {
                                                if (var11) {
                                                   var7 = Math.max(
                                                         (1095196695 + 1514467326) / (14),
                                                         1567432401
                                                      )
                                                      - (-319773562);
                                                   break;
                                                }
                                             }
                                          case 1887205964:
                                             kk.h(Double.longBitsToDouble(Long.parseUnsignedLong("95b50odoqf3v3", 32) ^ -5954707846004764701L));
                                             var7 = -999865078;
                                             var7 = lj.eH(var7, -841228449);
                                       }
                                    }

                                    var7 = (-277338290) - (1491601650) ^ -357587130;
                                    switch (var7) {
                                       case 2084550938:
                                       default:
                                          throw var6;
                                       case 2084550939:
                                          dt.q();
                                          oY.o(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("emkl6bokorteq", 32) ^ -1489945603351906854L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4s49e5rp8lfr3", 32) ^ 1023775269469208419L),
                                             (boolean)(1)
                                          );
                                          return;
                                    }
                                 }

                                 var7 = 766088217;
                                 var7 = lj.eO(var7, -271544176);
                                 break;
                              case -1622576316:
                                 this.v("refresh_required");
                                 return;
                              case -1622576314:
                                 if (!this.J()) {
                                    var7 = 665653482 - -2006737504;
                                 } else {
                                    var7 = -1372113030
                                       - 2013842567
                                       - (-2123081800)
                                       + -359702514;
                                 }
                                 break;
                              case -1622576313:
                                 this.L = var2;
                                 this.Q(var2);
                                 if (this.N == null) {
                                    var7 = -819167318;
                                    var7 = lj.eR(var7, -837023542);
                                 } else {
                                    var7 = -1363684821;
                                    var7 = lj.eQ(var7, 1386564291);
                                 }
                                 break;
                              case -1622576312:
                                 var7 = -2107937041
                                       * 1888828171
                                       / (14)
                                    - 1562179502;
                                 break;
                              case -1622576311:
                                 this.Q = 0;
                                 this.R = 0;
                                 this.T = (boolean)(0);
                                 this.Z(ub.h, null);
                                 return;
                              case -1622576310:
                                 return;
                           }
                        }
                     case 1876825847:
                        this.v("lease_stale");
                        return;
                     case 1876825848:
                        if (!this.r.e(var2)) {
                           var7 = Math.max(
                                 (1716847448) * -1659716441 * 2088999263, 2058349794
                              )
                              + (-181523947);
                        } else {
                           var7 = -1424457656 - (993683790);
                        }
                        break;
                     case 1876825849:
                        this.v("lease_key_invalid");
                        return;
                     case 1876825850:
                        if (!dj.b(var1.e())) {
                           var7 = 624494627;
                           var7 = lj.eM(var7, 867227041);
                        } else {
                           var7 = (Math.max(592200127, -361126547) + 1492415379)
                                 * 1754355319
                              ^ -307117080;
                        }
                  }
               }
            case 2139117957:
               FreecamBridge.y(Float.intBitsToFloat(-1090519040));
               com.nnpg.aliceclient.access.b.x.n(-1.0, 1, (boolean)((int)437057763L ^ true), 2);
            case 2139117952:
               this.v("invalid_lease");
               return;
            case 2139117958:
               return;
            case 2139117959:
               if (var1 == null) {
                  var7 = (
                           ((-1639912010) + (-235946766)) * 161996465
                              - (-538900658)
                        )
                        * 1069097941
                     - 2135312354;
               } else {
                  var7 = ((1907926270) / 14 - 1508194937 ^ 54893646)
                     + (-882208777)
                     + 110503493;
               }
         }
      }
   }

   private void r(long var1) {
      int var3 = -1954750217;
      var3 = lj.aI(var3, 75713258);

      while (true) {
         switch (var3) {
            case -1488060628:
               if (this.r.e(var1)) {
                  var3 = 1301617646;
                  var3 = lj.aH(var3, -348580148);
               } else {
                  var3 = 1431973043;
                  var3 = lj.aG(var3, -1529736865);
               }
               break;
            case -1488060626:
               this.v("lease_expired");
               return;
            case -1488060625:
               if (var1 != this.L) {
                  var3 = (1415794887) / (5) ^ -1213376784;
               } else {
                  var3 = 1011499365;
                  var3 = lj.aF(var3, 107308175);
               }
               break;
            case -1488060624:
               return;
            case -1488060623:
               return;
            case -1488060622:
            default:
               if (this.B) {
                  var3 = (729134910 / (6) - (1094819546))
                        * (-1055484623)
                     - (-1945660613);
               } else {
                  var3 = 372442808;
                  var3 = lj.aD(var3, -905328361);
               }
               break;
            case -1488060621:
               ow.k(1, 6);
               rp.B(-1, 2);
            case -1488060627:
               this.Q(var1);
               return;
            case -1488060620:
               if (this.p()) {
                  var3 = (
                        Math.max(-967203977 / 12, -1627146488)
                           ^ -972538599
                           ^ -2094601634
                     )
                     + -382662275;
               } else {
                  var3 = 1415794887;
                  var3 = lj.aE(var3, -422335304);
               }
         }
      }
   }

   private long s(long var1) {
      int var9 = (-121213117 + (-709086333)) * -242598583 / (16)
         - -1187293951;
      switch (var9) {
         case 1230046341:
            throw null;
         case 1230046342:
         default:
            long var3 = Math.multiplyExact(var1, Long.parseUnsignedLong("bk1a3gvg85rs8", 32) ^ -5042549956905079712L);
            var9 = 1999406965;
            var9 = lj.cq(var9, 1672006100);

            while (true) {
               switch (var9) {
                  case -976587420:
                  default:
                     long var5;
                     label38: {
                        try {
                           var5 = this.r.c();
                        } catch (IllegalStateException var10) {
                           var9 = 2022369687;
                           var9 = lj.ct(var9, -254727683);

                           while (true) {
                              switch (var9) {
                                 case -1840800063:
                                 default:
                                    var5 = Math.subtractExact(
                                       Math.multiplyExact(this.v.getAsLong(), Long.parseUnsignedLong("1cvdmt77itsu2", 32) ^ 1620652556242841642L),
                                       Long.parseUnsignedLong("9gqsirkmourr9", 32) ^ -7463710478786708567L
                                    );
                                    var9 = 316004692;
                                    var9 = lj.cs(var9, 829725240);
                                    break label38;
                                 case -1840800062:
                                    ChatUtils.Level.values();
                                    kx.r(
                                       0,
                                       -4,
                                       2,
                                       0,
                                       Float.intBitsToFloat(1092616192)
                                    );
                                    var9 = -1357222328;
                                    var9 = lj.cp(var9, -1023666864);
                              }
                           }
                        }

                        var9 = 962719963;
                        var9 = lj.cr(var9, 425066933);
                     }

                     while (true) {
                        switch (var9) {
                           case -1228959040:
                              throw null;
                           case -1228959039:
                              long var7 = Math.max(var5, var3);
                              this.r.b(var7);
                              return var7;
                           case -1228959038:
                           default:
                              var9 = (316004692 + (-626116869)) / 13
                                 - (1205104257);
                        }
                     }
                  case -976587419:
                     dn.d();
                     bB.g(-1, 100);
                     var9 = 1812824609;
                     var9 = lj.co(var9, 85406501);
               }
            }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static long t(a var0) {
      int var2 = Math.max((-1797832001) / (16), -263615591) + (631066829);

      while (true) {
         label112: {
            JsonElement var10000;
            switch (var2) {
               case 518702326:
                  try {
                     var10000 = var0.g().get("iat");
                  } catch (RuntimeException var9) {
                     var2 = 1058932057 ^ 934737233 ^ -721363787;
                     break label112;
                  }

                  var2 = 650895421;
                  var2 = lj.eD(var2, -1590387883);
                  break;
               case 518702327:
                  try {
                     var10000 = null;
                  } catch (RuntimeException var10) {
                     var2 = 1058932057 ^ 934737233 ^ -721363787;
                     break label112;
                  }

                  var2 = (
                        Math.max((650895421) - 1619649533, -2004241897)
                              - -1124018251
                           ^ 844452055
                     )
                     + (-732849716);
                  break;
               case 518702328:
                  dq.o(
                     4,
                     2,
                     -806,
                     -8,
                     0
                  );
                  var2 = -1389037272;
                  var2 = lj.eB(var2, -914356942);
                  continue;
               case 518702329:
               default:
                  label95: {
                     try {
                        if (var0.g() != null) {
                           break label95;
                        }
                     } catch (RuntimeException var8) {
                        var2 = 1058932057 ^ 934737233 ^ -721363787;
                        break label112;
                     }

                     var2 = ((1267918879) - -1881478465) * (-2069637049)
                        + -1616122265
                        + 1565430000;
                     continue;
                  }

                  var2 = -1800420241 + 316875682 + (2002246885);
                  continue;
            }

            switch (var2) {
               case 258346535:
                  return 64L;
               case 258346536:
            }

            JsonElement var1;
            label88: {
               label87: {
                  try {
                     var1 = var10000;
                     if (var1 == null) {
                        break label87;
                     }
                  } catch (RuntimeException var7) {
                     var2 = 1058932057 ^ 934737233 ^ -721363787;
                     break label112;
                  }

                  var2 = (1786132422 - 605898363) * (169455067) + (-1782977047);
                  break label88;
               }

               var2 = (1438155364 - (1950304415)) / 8 - (-1627644122);
            }

            label81:
            while (true) {
               long var21;
               switch (var2) {
                  case 1563625489:
                     label71: {
                        try {
                           if (var1.getAsJsonPrimitive().isNumber()) {
                              break label71;
                           }
                        } catch (RuntimeException var5) {
                           var2 = 1058932057 ^ 934737233 ^ -721363787;
                           break label81;
                        }

                        var2 = (1438155364 - (1950304415))
                              / 8
                           - -1627644122;
                        continue;
                     }

                     var2 = -291195748;
                     var2 = lj.eF(var2, 975332387);
                     continue;
                  case 1563625490:
                  default:
                     label77: {
                        try {
                           if (!var1.isJsonPrimitive()) {
                              break label77;
                           }
                        } catch (RuntimeException var6) {
                           var2 = 1058932057 ^ 934737233 ^ -721363787;
                           break label81;
                        }

                        var2 = (-1616280303) + 432575599 - 1547637103;
                        continue;
                     }

                     var2 = 44124456;
                     var2 = lj.eE(var2, -1088688202);
                     continue;
                  case 1563625491:
                     try {
                        var21 = Long.parseUnsignedLong("a5k4c4hrtqojj", 32) ^ 6714712956151700876L;
                     } catch (RuntimeException var4) {
                        var2 = 1058932057 ^ 934737233 ^ -721363787;
                        break label81;
                     }

                     var2 = 1818528932;
                     var2 = lj.eG(var2, 828414471);
                     break;
                  case 1563625492:
                     try {
                        var21 = var1.getAsLong();
                     } catch (RuntimeException var3) {
                        var2 = 1058932057 ^ 934737233 ^ -721363787;
                        break label81;
                     }

                     var2 = (-509602734) * (148806435)
                        ^ -61475006
                        ^ 1201799072;
                     break;
                  case 1563625493:
                     return jn.J(Long.parseUnsignedLong("5d4drgcuk199i", 32) ^ -6237973131227604283L, Long.parseUnsignedLong("cih5crfunbbr0", 32) ^ -3943837312819548306L);
               }

               switch (var2) {
                  case 1337484755:
                     nX.g(0, 127);
                     return Long.parseUnsignedLong("c4h5hafar9bvc", 32) ^ 4448235558309416979L;
                  case 1337484756:
                     return var21;
                  case 1337484757:
                  default:
                     return var21;
               }
            }
         }

         while (true) {
            switch (var2) {
               case -576181059:
               default:
                  return Long.parseUnsignedLong("bkn28btickvv3", 32) ^ 5018056310247489564L;
               case -576181058:
                  wk.h(-1);
                  var2 = -1203075515;
                  var2 = lj.eC(var2, -1327218915);
            }
         }
      }
   }

   private void u(String var1) {
      int var2 = -349919152;
      var2 = lj.et(var2, -1829128880);

      while (true) {
         switch (var2) {
            case 1029874580:
               d.info("Heartbeat rejected with {}: re-checking with a challenge", var1);
               this.N();
               if (!this.Z(ub.j, var1)) {
                  var2 = (
                        Math.max(Math.max(1502207124, -1198131617), -1589581133)
                           ^ 1176054411
                     )
                     - -500280702;
               } else {
                  var2 = 1879607076;
                  var2 = lj.es(var2, -722096384);
               }
               break;
            case 1029874581:
               this.l();
               return;
            case 1029874582:
               return;
            case 1029874583:
               return;
            case 1029874584:
            default:
               if (this.B) {
                  var2 = (Math.max(-2060437038, 312903000) ^ 1178143574)
                     - 2097186111
                     + 1707317959;
               } else {
                  var2 = Math.max(
                           Math.max(1465689963 - -1542397674, 497769990),
                           2114652748
                        )
                        / 12
                     - (-853653523);
               }
               break;
            case 1029874585:
               if ("client_update_required".equals(var1)) {
                  var2 = -193524791;
                  var2 = lj.er(var2, -1167770802);
               } else {
                  var2 = -1124633472;
                  var2 = lj.eq(var2, -1224309465);
               }
               break;
            case 1029874586:
               throw null;
            case 1029874587:
               this.T();
               this.D(var1);
               return;
            case 1029874588:
               if (!this.p()) {
                  var2 = -513421485 * -1878342735 + -532123009 + (797679541);
               } else {
                  var2 = Math.max(2040340861, -482604102) + (-1010466281);
               }
               break;
            case 1029874589:
               return;
         }
      }
   }

   private void v(String var1) {
      int var2 = 1304829344;
      var2 = lj.dO(var2, -1315916482);

      while (true) {
         switch (var2) {
            case -1409727219:
               if (!this.p()) {
                  var2 = (Math.max(1835193660, -1491500597) ^ 1382094298)
                        * (1770555775)
                     + -1766753023;
               } else {
                  var2 = 1709504063;
                  var2 = lj.dB(var2, -693003528);
               }
               break;
            case -1409727218:
               this.Z(ub.j, var1);
               this.F((long)(this.t.d() * (Double.longBitsToDouble(Long.parseUnsignedLong("502okjotgaib9", 32) ^ 8069065827191966057L) + this.u.nextDouble())));
               var2 = -305694495;
               var2 = lj.dK(var2, -927976217);
               break;
            case -1409727217:
               if (w(var1)) {
                  var2 = 614961196;
                  var2 = lj.dL(var2, 159053343);
               } else {
                  var2 = (870340887 * 2085799421 + (-1226445451) + 1311858913)
                        * -1816493947
                     ^ -1687417657;
               }
               break;
            case -1409727216:
            default:
               if (this.B) {
                  var2 = 531322066;
                  var2 = lj.dA(var2, 2146670219);
               } else {
                  var2 = -1928663276;
                  var2 = lj.dz(var2, 159595525);
               }
               break;
            case -1409727215:
               if (!var1.contains("capacity")) {
                  var2 = (231176126) + -1804107097 ^ 570975670 ^ 735042240;
               } else {
                  var2 = -497588551;
                  var2 = lj.dD(var2, 70456161);
               }
               break;
            case -1409727214:
               this.B(var1);
               var2 = (-305694495) + (-1010904725) ^ -1580009438 ^ -1146226823;
               break;
            case -1409727213:
               if (var1.equals("throttled")) {
                  var2 = -497588551;
                  var2 = lj.dE(var2, -1334037854);
               } else {
                  var2 = (
                        Math.max(-1715525030, 40908974) * -1048149885
                           ^ 704360225
                     )
                     - (1898604815);
               }
               break;
            case -1409727212:
               return;
            case -1409727211:
               this.T = (boolean)(1);
               this.k();
               var2 = -305694495;
               var2 = lj.dN(var2, -787407800);
               break;
            case -1409727210:
               this.N();
               if (!var1.contains("rate_limit")) {
                  var2 = -71409989;
                  var2 = lj.dC(var2, -470304802);
               } else {
                  var2 = (-497588551) / (14) ^ 1444474611;
               }
               break;
            case -1409727209:
               return;
            case -1409727208:
               this.Z(ub.j, "in_use_elsewhere");
               af(this.W);
               var2 = -305694495;
               var2 = lj.dJ(var2, -857344501);
               break;
            case -1409727207:
               if (!this.T) {
                  var2 = -1909493052;
                  var2 = lj.dM(var2, -1261837391);
               } else {
                  var2 = (
                           870340887 * (2085799421)
                              + (-1226445451)
                              + (1311858913)
                        )
                        * -1816493947
                     ^ -1687417657;
               }
               break;
            case -1409727206:
               this.C(var1, this.t.e());
               var2 = -305694495;
               var2 = lj.dF(var2, -1178088911);
               break;
            case -1409727205:
               return;
            case -1409727204:
               if (var1.equals("inactive_runtime")) {
                  var2 = -1191744011;
                  var2 = lj.dH(var2, -154621877);
               } else {
                  var2 = 625293634;
                  var2 = lj.dG(var2, 349555397);
               }
               break;
            case -1409727203:
               tj.d(32, 0);
               return;
            case -1409727202:
               this.R += 1;
               if (this.R > this.t.g()) {
                  var2 = 1721694510;
                  var2 = lj.dI(var2, -1022116970);
               } else {
                  var2 = (
                        (Math.max(1587953891, 1806452055) ^ 1553960038) - (-926365635)
                           ^ -1707356688
                     )
                     - (1213695990);
               }
         }
      }
   }

   private static boolean w(String var0) {
      int var1 = Math.max((-727615445) / 9, -817592207)
            + -361723904
            - -1588346756
         ^ -1624699923;

      while (true) {
         int var10000;
         switch (var1) {
            case -614325799:
            default:
               if (!var0.equals("refresh_required")) {
                  var1 = (-906455966) + (213186512) ^ -1368856573 ^ -1549318677;
               } else {
                  var1 = -1052593006;
                  var1 = lj.ck(var1, 255914750);
               }
               continue;
            case -614325798:
               if (!var0.equals("heartbeat_replayed")) {
                  var1 = (Math.max(-916864267, 31757382) - (1243372511))
                        / (2)
                     ^ 8797673;
               } else {
                  var1 = 1563858799 - 1446913571 - 731271022;
               }
               continue;
            case -614325797:
               var10000 = 0;
               var1 = 2016888045;
               var1 = lj.cl(var1, -282749626);
               break;
            case -614325796:
               jI.k(
                  (boolean)(0),
                  (boolean)((int)-941128617L ^ true),
                  (boolean)(1),
                  (boolean)((int)437481981L ^ true),
                  (boolean)((int)1523287278L ^ true),
                  (boolean)((int)1011380695L ^ true),
                  (boolean)((int)1213012737L ^ true),
                  Long.parseUnsignedLong("7ma5tf7akdski", 32) ^ 8874551396700451474L,
                  Long.parseUnsignedLong("37mt43ce5g99f", 32) ^ 3736760752180569380L,
                  -1,
                  1,
                  0
               );
               return (boolean)(0);
            case -614325795:
               if (var0.equals("heartbeat_out_of_order")) {
                  var1 = 1563858799 - 1446913571 - 731271022;
               } else {
                  var1 = Math.max(1043031457, 1534877316)
                     - (1497134133)
                     + -1666883260
                     + 702736637
                     + 312077643;
               }
               continue;
            case -614325794:
               var10000 = 1;
               var1 = (2016888045) * 650958317 / 6 - (-308165572);
         }

         switch (var1) {
            case 583242026:
            default:
               return (boolean)var10000;
            case 583242027:
               throw null;
         }
      }
   }

   private void x(lS var1) {
      int var4 = Math.max(1651844253 ^ 361085194, -684819904)
         - -492547102
         + -969615093;

      while (true) {
         switch (var4) {
            case 1535189693:
               return;
            case 1535189694:
               return;
            case 1535189695:
               int var2 = var1.b();
               String var3 = var1.c();
               d.info("Refresh failed: status {} code {}", var2, var3);
               if (var2 == 0) {
                  var4 = 932736934;
                  var4 = lj.n(var4, 1893350155);
               } else {
                  var4 = Math.max(-6285023, -1306557474) - (1779867434);
               }

               label129:
               while (true) {
                  eG var10000;
                  switch (var4) {
                     case -1786152460:
                        if (var2 != 503) {
                           var4 = (-1631875017)
                                 + -1398767470
                                 - -2095138198
                                 - -672795746
                              ^ 1709054779;
                        } else {
                           var4 = Math.max(-948244500 ^ 933497190, 1411911209) + 1096903646;
                        }
                        continue;
                     case -1786152459:
                     default:
                        this.B("transport_failure");
                        var4 = 436893775;
                        var4 = lj.o(var4, 1475145146);
                        continue;
                     case -1786152458:
                        if (var2 == 403) {
                           var4 = (-1611147122 / (9) ^ -1149332866)
                              + 1197374184;
                        } else {
                           var4 = 961354533;
                           var4 = lj.p(var4, -1142958550);
                        }
                        continue;
                     case -1786152457:
                        if (var2 == (401)) {
                           var4 = ((1840504932) - (-153354537) ^ -917497369)
                              + -704544354;
                        } else {
                           var4 = Math.max(
                                 ((-353148745) + -1825040846) * -1013768329,
                                 913949384
                              )
                              - -1594865454;
                        }
                        continue;
                     case -1786152456:
                        if (var2 == (403)) {
                           var4 = 435146879;
                           var4 = lj.r(var4, 1409189554);
                        } else {
                           var4 = 1580474569;
                           var4 = lj.q(var4, -1269567337);
                        }
                        continue;
                     case -1786152455:
                        this.T();
                        this.D(var3);
                        var4 = (436893775 + (155330572)) * 1272471731
                           - (-889928296);
                        continue;
                     case -1786152454:
                        if (var2 == (504)) {
                           var4 = Math.max(-948244500 ^ 933497190, 1411911209)
                              + 1096903646;
                        } else {
                           var4 = -423469345 / (4) ^ 1815735738;
                        }
                        continue;
                     case -1786152453:
                        if ("client_update_required".equals(var3)) {
                           var4 = -1448013557;
                           var4 = lj.t(var4, 830477576);
                        } else {
                           var4 = 1580474569;
                           var4 = lj.s(var4, -1648546183);
                        }
                        continue;
                     case -1786152452:
                        if (A(var3)) {
                           var4 = (1481364224) - (-1758616779) ^ 1419204042;
                        } else {
                           var4 = -68547925;
                           var4 = lj.v(var4, 151619608);
                        }
                        continue;
                     case -1786152451:
                        if (var2 != 429) {
                           var4 = Math.max(Math.max(-914769820, 2022494269), 255750635)
                              - (-486320585);
                        } else {
                           var4 = -948244500;
                           var4 = lj.A(var4, 579502630);
                        }
                        continue;
                     case -1786152450:
                        if ("runtime_rotation_limited".equals(var3)) {
                           var4 = -1904297789;
                           var4 = lj.y(var4, 409715588);
                        } else {
                           var4 = Math.max(
                                 (1615155689)
                                    / (10)
                                    * -781900657
                                    * (-1087716019),
                                 742608468
                              )
                              + 1766206377;
                        }
                        continue;
                     case -1786152449:
                        this.C(var3, this.t.f());
                        var4 = 436893775;
                        var4 = lj.z(var4, 1540996173);
                        continue;
                     case -1786152448:
                        if (z(var3)) {
                           var4 = ((-64450147) * -212886649 ^ 1920633468)
                                 / 10
                              ^ 1798083750;
                        } else {
                           var4 = Math.max(961354533, 1685635096) / (5)
                                 - -1648787971
                              ^ 1318145403
                              ^ -1387881235;
                        }
                        continue;
                     case -1786152447:
                        this.T();
                        this.D(var3);
                        var4 = 436893775;
                        var4 = lj.w(var4, -1421233909);
                        continue;
                     case -1786152446:
                        var10000 = this;
                        if (var3 != null) {
                           var4 = (1537670439) + 1360287708 + (1080796543) ^ -779767956;
                        } else {
                           var4 = 1745325591;
                           var4 = lj.G(var4, -1392808795);
                        }
                        break;
                     case -1786152445:
                        if (var2 == (403)) {
                           var4 = 1285558263 * (1999762607) + -1090574129 ^ 459343702;
                        } else {
                           var4 = 1615155689;
                           var4 = lj.x(var4, 1946498014);
                        }
                        continue;
                     case -1786152444:
                        ul.e(-6, -1, 2);
                        return;
                     case -1786152443:
                        if (var2 == 403) {
                           var4 = 1292668925;
                           var4 = lj.u(var4, 1078563359);
                        } else {
                           var4 = (
                                    Math.max(-68547925 * 298054213, 1845444478)
                                       ^ -82523916
                                 )
                                 * (-1091924423)
                              + (1737281609);
                        }
                        continue;
                     case -1786152442:
                        if (var2 != 502) {
                           var4 = -1744386998;
                           var4 = lj.C(var4, -1106146199);
                        } else {
                           var4 = -948244500;
                           var4 = lj.B(var4, -983874097);
                        }
                        continue;
                     case -1786152441:
                        var10000 = this;
                        if (var3 != null) {
                           var4 = (-913994402 * 1713022567 * 1916550113 - -1870571770)
                                 / (13)
                              ^ 890747804;
                        } else {
                           var4 = 1149141740;
                           var4 = lj.D(var4, -1685298299);
                        }
                        break;
                     case -1786152440:
                        this.T();
                        this.l();
                        var4 = ((436893775) + 155330572) * (1272471731)
                           - -889928296;
                        continue;
                     case -1786152439:
                        return;
                     case -1786152438:
                        this.E(var3);
                        var4 = (436893775 + 155330572) * (1272471731)
                           - -889928296;
                        continue;
                  }

                  String var10001;
                  switch (var4) {
                     case 1017337325:
                        var10001 = "http_" + var2;
                        var4 = 1735792799;
                        var4 = lj.F(var4, -1269354986);
                        break;
                     case 1017337326:
                        var10001 = var3;
                        var4 = -1090943450;
                        var4 = lj.H(var4, -1463526494);
                        break;
                     case 1017337327:
                        pc.l(
                           Float.intBitsToFloat(0),
                           1.0F,
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(0)
                        );
                        pc.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("blt0jmkkrkif6", 32) ^ -4975330019527472666L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ebl4d1itl2sl5", 32) ^ 2730462359915164325L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ctklbjca23u0s", 32) ^ 8152266958040070172L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("44f3eonk1gi6a", 32) ^ 9064741946271484106L)
                        );
                        return;
                     case 1017337328:
                        var10001 = "http_" + var2;
                        var4 = -1090943450;
                        var4 = lj.I(var4, -1437660964);
                        break;
                     case 1017337329:
                     default:
                        var10001 = var3;
                        var4 = 1735792799;
                        var4 = lj.E(var4, -1956478462);
                  }

                  while (true) {
                     switch (var4) {
                        case 1896446550:
                           var10000.B(var10001);
                           var4 = 436893775;
                           var4 = lj.J(var4, -754479582);
                           continue label129;
                        case 1896446551:
                           ct.g(
                              2,
                              1,
                              2,
                              1,
                              12658,
                              -1,
                              0,
                              -6,
                              8
                           );
                           var4 = (Math.max(-1096262585, 1507848209) - (-303241882))
                                 * 352216051
                              + 1322438251
                              - -404277239;
                           break;
                        case 1896446552:
                        default:
                           var10000.C(var10001, this.t.e());
                           var4 = ((436893775) + 155330572) * 1272471731
                              - (-889928296);
                           continue label129;
                     }
                  }
               }
            case 1535189696:
            default:
               if (this.B) {
                  var4 = -1197833509;
                  var4 = lj.m(var4, 776064129);
               } else {
                  var4 = Math.max(
                        Math.max(1106810556, 1932191608) * 1180042801,
                        2066267333
                     )
                     - 531077638;
               }
         }
      }
   }

   private void y(lS var1) {
      int var4 = ((-940671395) - (1887074434)) / 13 + 1080403707
         ^ -725652946;

      while (true) {
         switch (var4) {
            case -1818188548:
               as.p(2, Float.intBitsToFloat(1065353216));
               return;
            case -1818188547:
               return;
            case -1818188546:
            default:
               if (this.B) {
                  var4 = -1917718372;
                  var4 = lj.cB(var4, -398622083);
               } else {
                  var4 = -1526718250;
                  var4 = lj.cA(var4, -1258869255);
               }
               break;
            case -1818188545:
               int var2 = var1.b();
               String var3 = var1.c();
               d.info("Challenge failed: status {} code {}", var2, var3);
               if (var2 == 0) {
                  var4 = 1019722753 - -766969643 - (-2014420488);
               } else {
                  var4 = -1025239706;
                  var4 = lj.cC(var4, -1185829972);
               }

               label195:
               while (true) {
                  eG var10000;
                  switch (var4) {
                     case -493854427:
                        if (var2 == 403) {
                           var4 = 476096612;
                           var4 = lj.cH(var4, 925386260);
                        } else {
                           var4 = 1870094153;
                           var4 = lj.cG(var4, 200499970);
                        }
                        continue;
                     case -493854426:
                        if (var2 != (409)) {
                           var4 = 620001943 / (11) ^ -92531792 ^ 464550332;
                        } else {
                           var4 = ((291907771) - -1885643607 ^ -956974840)
                                 / 11
                                 / 7
                              - (509378313);
                        }
                        continue;
                     case -493854425:
                        if ("invalid_challenge_proof".equals(var3)) {
                           var4 = Math.max(106212584 ^ -421107605, 1638593569)
                              ^ -2093312748;
                        } else {
                           var4 = 1619991708;
                           var4 = lj.cZ(var4, 1195436500);
                        }
                        continue;
                     case -493854424:
                        if (var2 != (502)) {
                           var4 = -1550837712 ^ -119573007 ^ -1176564608;
                        } else {
                           var4 = -1846607775
                              + (-356496679)
                              - 674923031
                              + -1910794215;
                        }
                        continue;
                     case -493854423:
                        if ("challenge_expired".equals(var3)) {
                           var4 = 291907771;
                           var4 = lj.dh(var4, 1575914016);
                        } else {
                           var4 = Math.max(
                                 -2019385696 + 565151992 + (1112054657),
                                 -648465479
                              )
                              ^ 151691814;
                        }
                        continue;
                     case -493854422:
                        return;
                     case -493854421:
                        if (var2 == 504) {
                           var4 = -1243741943;
                           var4 = lj.cU(var4, 171509001);
                        } else {
                           var4 = Math.max(921645320 + -25858846, -1776306414)
                              ^ -671810385;
                        }
                        continue;
                     case -493854420:
                        if ("challenge_expired".equals(var3)) {
                           var4 = 273930017 * 1333420459 + (429531481)
                              ^ -1740098470;
                        } else {
                           var4 = -1052364042;
                           var4 = lj.de(var4, 302392177);
                        }
                        continue;
                     case -493854419:
                        if (var2 == (403)) {
                           var4 = -198505110;
                           var4 = lj.cM(var4, -491692262);
                        } else {
                           var4 = 1202145729;
                           var4 = lj.cL(var4, 25293617);
                        }
                        continue;
                     case -493854418:
                        if (var2 != 409) {
                           var4 = 210392957;
                           var4 = lj.dd(var4, 750445200);
                        } else {
                           var4 = 273930017 * (1333420459) + (429531481)
                              ^ -1740098470;
                        }
                        continue;
                     case -493854417:
                        if ("invalid_challenge_request".equals(var3)) {
                           var4 = ((-1286979317) + 930635074) / 10
                              - (458219968);
                        } else {
                           var4 = 597867909;
                           var4 = lj.cQ(var4, -482180654);
                        }
                        continue;
                     case -493854416:
                        if (z(var3)) {
                           var4 = -801393784;
                           var4 = lj.cF(var4, -930230155);
                        } else {
                           var4 = -303180990;
                           var4 = lj.cE(var4, 399705889);
                        }
                        continue;
                     case -493854415:
                        if (var2 == (429)) {
                           var4 = -1572686988;
                           var4 = lj.cR(var4, 54781472);
                        } else {
                           var4 = (-908570642) * (1929517497) ^ 1684824521;
                        }
                        continue;
                     case -493854414:
                        this.E(var3);
                        var4 = (238295723) + (11239719) + -743389864;
                        continue;
                     case -493854413:
                        if (var2 == 400) {
                           var4 = -586236227
                              + (-1284076709)
                              - (-1376458519);
                        } else {
                           var4 = 597867909;
                           var4 = lj.cP(var4, 41258245);
                        }
                        continue;
                     case -493854412:
                     default:
                        this.B("transport_failure");
                        var4 = 238295723;
                        var4 = lj.cD(var4, 1016541671);
                        continue;
                     case -493854411:
                        if (!this.U) {
                           var4 = 468699262;
                           var4 = lj.db(var4, -1691697211);
                        } else {
                           var4 = 1619991708;
                           var4 = lj.da(var4, -1751773850);
                        }
                        continue;
                     case -493854410:
                        this.D(var3);
                        var4 = 238295723;
                        var4 = lj.cK(var4, 1646414414);
                        continue;
                     case -493854409:
                        if (var2 != 429) {
                           var4 = (-1259077637) * (-542133759) / (12)
                              ^ 493884669;
                        } else {
                           var4 = -1243741943;
                           var4 = lj.cT(var4, -872157970);
                        }
                        continue;
                     case -493854408:
                        this.C(var3, this.t.f());
                        var4 = 238295723 + 11239719 + -743389864;
                        continue;
                     case -493854407:
                        this.U = (boolean)(1);
                        this.w.execute(this.ac(this::l));
                        var4 = 238295723;
                        var4 = lj.dc(var4, -971101369);
                        continue;
                     case -493854406:
                        this.S += 1;
                        this.Z(ub.d, "challenge_restart");
                        this.w.execute(this.ac(this::l));
                        var4 = 238295723 + (11239719) + -743389864;
                        continue;
                     case -493854405:
                        if (var2 != 404) {
                           var4 = Math.max(628863139, 71512981) * (1302097407)
                              - (-936511441);
                        } else {
                           var4 = 273930017 * 1333420459 + 429531481
                              ^ -1740098470;
                        }
                        continue;
                     case -493854404:
                        var10000 = this;
                        if (var3 != null) {
                           var4 = 586874873 - -1293781221 + 1960458588;
                        } else {
                           var4 = 1644588292;
                           var4 = lj.cV(var4, -572078397);
                        }
                        break;
                     case -493854403:
                        this.D("challenge_expired");
                        var4 = 238295723 + 11239719 + -743389864;
                        continue;
                     case -493854402:
                        if (this.S < this.t.h()) {
                           var4 = Math.max(
                                 Math.max(
                                    -806239044 + (-660624143) - 1198462956,
                                    1592864629
                                 ),
                                 864219636
                              )
                              - 2123495559;
                        } else {
                           var4 = -1052364042;
                           var4 = lj.df(var4, -1672714765);
                        }
                        continue;
                     case -493854401:
                        var10000 = this;
                        if (var3 != null) {
                           var4 = -1253634030;
                           var4 = lj.di(var4, 1253125048);
                        } else {
                           var4 = ((597630425) - (297942083)) * (-1183085737)
                              - (-458466882);
                        }
                        break;
                     case -493854400:
                        if (var3.contains("capacity")) {
                           var4 = -565942029 / 3
                              + -305207065;
                        } else {
                           var4 = -908570642;
                           var4 = lj.cS(var4, 1732087388);
                        }
                        continue;
                     case -493854399:
                        if (var2 != 503) {
                           var4 = (1796667098) / (3) - -2077341489
                              ^ -542362950
                              ^ -1564976408;
                        } else {
                           var4 = -1846607775
                              + (-356496679)
                              - (674923031)
                              + -1910794215;
                        }
                        continue;
                     case -493854398:
                        if (var2 != (404)) {
                           var4 = Math.max(-999979532, -1521976127) - -506125106;
                        } else {
                           var4 = 291907771;
                           var4 = lj.dg(var4, 1057705101);
                        }
                        continue;
                     case -493854397:
                        if ("client_update_required".equals(var3)) {
                           var4 = 1487251800;
                           var4 = lj.cJ(var4, 1569576773);
                        } else {
                           var4 = 1870094153;
                           var4 = lj.cI(var4, 1366866013);
                        }
                        continue;
                     case -493854396:
                        if (var3 != null) {
                           var4 = 362208323 - 856062723;
                        } else {
                           var4 = -908570642 * 1929517497 ^ 1684824521;
                        }
                        continue;
                     case -493854395:
                        if (var2 == (401)) {
                           var4 = 1261752510;
                           var4 = lj.cY(var4, -1340795351);
                        } else {
                           var4 = 1619991708 * -29077297 / 13
                              + (-553345381);
                        }
                        continue;
                     case -493854394:
                        this.D(var3);
                        var4 = 238295723;
                        var4 = lj.cO(var4, -1827961889);
                        continue;
                     case -493854393:
                        throw null;
                     case -493854392:
                        this.D("client_update_required");
                        var4 = (238295723) + 11239719 + (-743389864);
                        continue;
                     case -493854391:
                        if (A(var3)) {
                           var4 = Math.max(300810697 ^ 1961188997, 1734123513)
                                 / (7)
                              - 741586324;
                        } else {
                           var4 = 1202145729;
                           var4 = lj.cN(var4, 1208612111);
                        }
                        continue;
                     case -493854390:
                        if (var2 == 403) {
                           var4 = (-1062315006 + (686157326))
                                 * (-285165651)
                              - (-409527392);
                        } else {
                           var4 = (-303180990 + 1894874534) * 1676396011 ^ 262778333;
                        }
                        continue;
                  }

                  while (true) {
                     String var10001;
                     switch (var4) {
                        case -453852616:
                           var10001 = "http_" + var2;
                           var4 = -960121615;
                           var4 = lj.cX(var4, 692733219);
                           break;
                        case -453852615:
                           var10001 = var3;
                           var4 = -1917874105;
                           var4 = lj.dj(var4, 999056887);
                           break;
                        case -453852614:
                        default:
                           var10001 = var3;
                           var4 = -960121615;
                           var4 = lj.cW(var4, -1021013749);
                           break;
                        case -453852613:
                           vS.y(100, (boolean)((int)261226405L ^ true));
                           gn.p((boolean)((int)916019950L ^ true), false, (boolean)((int)-1922601093L ^ true));
                           var4 = 1325691447 * 1833863865 - (853327656);
                           continue;
                        case -453852612:
                           var10001 = "http_" + var2;
                           var4 = (-1917874105) / 5
                              + (764369999)
                              + (-839720017);
                     }

                     switch (var4) {
                        case -458924841:
                        default:
                           var10000.C(var10001, this.t.e());
                           var4 = 238295723 + (11239719) + -743389864;
                           continue label195;
                        case -458924840:
                           throw null;
                        case -458924839:
                           var10000.B(var10001);
                           var4 = (238295723) + (11239719) + (-743389864);
                           continue label195;
                     }
                  }
               }
         }
      }
   }

   private static boolean z(String var0) {
      int var1 = -2041601957;
      var1 = lj.cj(var1, -520269406);

      int var10000;
      label29:
      while (true) {
         switch (var1) {
            case 357969243:
               HandViewBridge.skipSwap((boolean)((int)-800534675L ^ true));
            case 357969247:
            default:
               if (var0 != null) {
                  var1 = -1222791373;
                  var1 = lj.ch(var1, 911804989);
               } else {
                  var1 = 527340099;
                  var1 = lj.cg(var1, 1969112209);
               }
               break;
            case 357969244:
               var10000 = 1;
               var1 = (-481420932) + -1393802076 - (-1970119286);
               break label29;
            case 357969245:
               if (g.contains(var0)) {
                  var1 = -121885993;
                  var1 = lj.ci(var1, 168571353);
               } else {
                  var1 = ((527340099) * (-913174251) + 511850202) * 1660917279
                     - (-266372503);
               }
               break;
            case 357969246:
               var10000 = 0;
               var1 = -481420932 + (-1393802076) - -1970119286;
               break label29;
         }
      }

      while (true) {
         switch (var1) {
            case 94896278:
            default:
               return (boolean)var10000;
            case 94896279:
               iw.a();
               ct.x(0, -3, 1);
               var1 = -350677402;
               var1 = lj.cf(var1, -235203238);
         }
      }
   }

   private static boolean A(String var0) {
      int var1 = -96619016 + 1207939529;

      while (true) {
         int var10000;
         switch (var1) {
            case 1111320509:
               var10000 = 1;
               var1 = 351501843;
               var1 = lj.ar(var1, -765767183);
               break;
            case 1111320510:
               uJ.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e999ssdo72hv3", 32) ^ 6581233378013562851L),
                  (boolean)(1),
                  1.0,
                  Float.intBitsToFloat(-1082130432),
                  (boolean)((int)1085263930L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1v86tm4cdn719", 32) ^ 2279065164145466409L)
               );
               dk.e();
               return (boolean)(0);
            case 1111320511:
               if ("machine_fingerprint_required".equals(var0)) {
                  var1 = Math.max(
                        ((1038218445) + 1401260519) / 13, -1526641743
                     )
                     ^ -1253868852;
               } else {
                  var1 = 412518939 * (1042782693) - (1225999719);
               }
               continue;
            case 1111320512:
               var10000 = 0;
               var1 = 351501843 / (11) + 1624686650;
               break;
            case 1111320513:
            default:
               if (!"installation_machine_mismatch".equals(var0)) {
                  var1 = Math.max(363329092, -2000243017) * (-827506271)
                     + (-635419906);
               } else {
                  var1 = 1038218445;
                  var1 = lj.aq(var1, -1324166174);
               }
               continue;
            case 1111320514:
               if (!"installation_machine_unbound".equals(var0)) {
                  var1 = (1215264115 + (-1132038238))
                        / (8)
                        * (-936379153)
                        / (15)
                     + (1049120256);
               } else {
                  var1 = Math.max(
                        (1038218445 + 1401260519) / 13, -1526641743
                     )
                     ^ -1253868852;
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 1656641363:
               default:
                  return (boolean)var10000;
               case 1656641364:
                  iO.p(
                     (boolean)(1),
                     Long.parseUnsignedLong("21rmlcl5294ma", 32) ^ 2373068684683154122L,
                     Long.parseUnsignedLong("etrq31qe8dn9d", 32) ^ -1229690443214168788L
                  );
                  InventoryTweaksBridge.shiftDragMove();
                  var1 = -1184167248;
                  var1 = lj.ap(var1, -485008440);
            }
         }
      }
   }

   private void B(String var1) {
      int var2 = Math.max(
            Math.max(-976741977, 899198672) * -1274438597, 284204064
         )
         + (-456118404)
         - (1635870290);

      while (true) {
         switch (var2) {
            case -1807784631:
               return;
            case -1807784630:
            default:
               this.N();
               if (!this.Z(ub.j, var1)) {
                  var2 = -1735439778;
                  var2 = lj.cu(var2, 1468726032);
               } else {
                  var2 = ((825858029) + (-1649875253)) / 2 / (16)
                     + -1782034091;
               }
               break;
            case -1807784629:
               this.Q += 1;
               this.F(this.H(this.Q));
               return;
            case -1807784628:
               bR.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4pac0laaoluvs", 32) ^ 912401869660945404L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7vig61jf1fn56", 32) ^ 9208179040447880358L)
               );
               CrystalAuraPlusPlusContract.provider();
               return;
         }
      }
   }

   private void C(String var1, long var2) {
      int var4 = (Math.max(1634374831, 100618761) * (339902911) ^ -359842112)
         - (664321893);

      while (true) {
         switch (var4) {
            case 1718182892:
            default:
               this.N();
               if (!this.Z(ub.l, var1)) {
                  var4 = -924141850;
                  var4 = lj.dT(var4, -1071007557);
               } else {
                  var4 = (
                        Math.max(Math.max(1672982408, -1662784249), 1170341422)
                           ^ -1035252876
                           ^ 1305727690
                     )
                     - (-2050633144);
               }
               break;
            case 1718182893:
               throw null;
            case 1718182894:
               this.F(this.I(var2));
               return;
            case 1718182895:
               return;
         }
      }
   }

   private void D(String var1) {
      this.N();
      af(this.W);
      this.Z(ub.c, var1);
   }

   private void E(String var1) {
      this.O(var1);
      this.P(var1);
   }

   private void F(long var1) {
      int var4 = (1610195504) - (-1336449153) + -1607702142 - (-616358630)
         ^ 658752345;

      while (true) {
         switch (var4) {
            case 1405633597:
               try {
                  this.W = this.w
                     .schedule(
                        this.ac(() -> this.G((boolean)(0))),
                        Math.max(Long.parseUnsignedLong("516padvb8udbf", 32) ^ 5808282804253832559L, var1),
                        TimeUnit.MILLISECONDS
                     );
               } catch (RejectedExecutionException var5) {
                  var4 = 897802274;
                  var4 = lj.at(var4, -1043093659);
                  switch (var4) {
                     case 1109800886:
                     default:
                        break;
                     case 1109800887:
                        oX.s(1, -522);
                        com.nnpg.aliceclient.access.b.w.c(2, 2);
                  }

                  d.debug("Recovery not scheduled: executor stopped");
                  var4 = -69186314 + 1474819915;
                  break;
               }

               var4 = 1325893452;
               var4 = lj.as(var4, -2019604151);
               break;
            case 1405633598:
               tm.t(2, 127, 15);
            case 1405633596:
               var4 = -69186314 + (1474819915);
               break;
            case 1405633599:
               return;
            case 1405633600:
            default:
               af(this.W);
               if (this.B) {
                  var4 = Math.max(
                        1544294767 / 4 + (77144845),
                        -504853621
                     )
                     + (942415063);
               } else {
                  var4 = 2051708896 - (1772144224) ^ 1130468797;
               }
               break;
            case 1405633601:
               return;
         }
      }
   }

   private void G(boolean var1) {
      int var4 = 2113216619;
      var4 = lj.W(var4, 69917844);

      while (true) {
         switch (var4) {
            case 1526685481:
            default:
               if (this.B) {
                  var4 = 66233038;
                  var4 = lj.L(var4, 992332796);
               } else {
                  var4 = ((875775560) + (543084945)) / 8 ^ 1349328336;
               }
               break;
            case 1526685482:
               return;
            case 1526685483:
               ub var2 = this.x;
               if (var2 != ub.j) {
                  var4 = -1478908919;
                  var4 = lj.N(var4, -1822652036);
               } else {
                  var4 = 462325705;
                  var4 = lj.M(var4, -120496030);
               }

               int var10000;
               label69:
               while (true) {
                  switch (var4) {
                     case 1114148007:
                        if (var2 == ub.c) {
                           var4 = 462325705 * (-431280591) / 16
                              + 1046444788;
                        } else {
                           var4 = 1260595227;
                           var4 = lj.R(var4, 1596947532);
                        }
                        break;
                     case 1114148008:
                        var10000 = 0;
                        var4 = -978490817;
                        var4 = lj.T(var4, 1467241337);
                        break label69;
                     case 1114148009:
                     default:
                        if (var2 != ub.l) {
                           var4 = Math.max(
                                 Math.max(
                                    Math.max(482627395 ^ -368245796, -1815407927),
                                    -607859593
                                 ),
                                 572876544
                              )
                              ^ 1615719340;
                        } else {
                           var4 = 462325705;
                           var4 = lj.O(var4, 1594312317);
                        }
                        break;
                     case 1114148010:
                        nd.k(Long.parseUnsignedLong("1crochmvg4sfm", 32) ^ 1616524594183827958L);
                        com.nnpg.aliceclient.access.b.U.g(
                           2,
                           -1,
                           2,
                           0,
                           4517
                        );
                        var4 = 635102800;
                        var4 = lj.K(var4, -929345176);
                        break;
                     case 1114148011:
                        var10000 = 1;
                        var4 = -978490817;
                        var4 = lj.S(var4, -1640055752);
                        break label69;
                     case 1114148012:
                        if (var1) {
                           var4 = -1285724275;
                           var4 = lj.Q(var4, -1897561063);
                        } else {
                           var4 = 1260595227;
                           var4 = lj.P(var4, -1197831433);
                        }
                  }
               }

               switch (var4) {
                  case 1976829582:
                     oY.p(0, 7);
                     return;
                  case 1976829583:
                  default:
                     int var3 = var10000;
                     if (var3 == 0) {
                        var4 = (-638118982) + (-939328483) ^ 1791932455;
                     } else {
                        var4 = (1854347661) - -942954253 + 611927898;
                     }
               }

               while (true) {
                  switch (var4) {
                     case -885737490:
                        if (this.aa() < this.J) {
                           var4 = -1162233158 / 4 * -1611486313 / 5
                                 + (1182879941)
                              ^ -132941928;
                        } else {
                           var4 = (469115618) * (-1498514339)
                              + (-686930889)
                              + 2020877542
                              + (-658101574);
                        }
                        break;
                     case -885737489:
                        return;
                     case -885737488:
                     default:
                        return;
                     case -885737487:
                        this.I = null;
                        this.l();
                        var4 = 1966667355;
                        var4 = lj.V(var4, -653288368);
                        break;
                     case -885737486:
                        this.k();
                        var4 = 1966667355 - 2084457097 + -767947747;
                        break;
                     case -885737485:
                        throw null;
                     case -885737484:
                        af(this.W);
                        if (this.I != null) {
                           var4 = ((1081369987) * 669808551 ^ 2119163169)
                                 * 73518243
                              ^ -158543214;
                        } else {
                           var4 = 469115618;
                           var4 = lj.U(var4, 1262262907);
                        }
                  }
               }
            case 1526685484:
               gi.noop();
               vl.i(32, 0);
               var4 = -1379867608 ^ 20496515 ^ 1142088325;
         }
      }
   }

   private long H(int var1) {
      int var5 = 1607511061;
      var5 = lj.aK(var5, -1021382173);
      switch (var5) {
         case -1509992942:
         default:
            double var2 = this.t.b();
            int var4 = 1;
            var5 = Math.max((-1373595060 - (546181245)) / (4), 1865883104)
                  * 2005286781
               - (-1933484474);

            while (true) {
               switch (var5) {
                  case 348280858:
                  default:
                     if (var4 < var1) {
                        var5 = Math.max((185608486) + (559799806), 717042429)
                           - (397127433);
                     } else {
                        var5 = -1564008408 - (-1571689547) ^ 347565165;
                     }
                     break;
                  case 348280859:
                     if (var2 < this.t.c()) {
                        var5 = Math.max(
                              (551897220 + (-686042697) + (61677617))
                                 * -1345291407,
                              -1874995706
                           )
                           + (-83318159);
                     } else {
                        var5 = -1564008408;
                        var5 = lj.aJ(var5, -2091187431);
                     }
                     break;
                  case 348280860:
                     kN.q(2, 1, -1, 0);
                     return dz.m(
                        127,
                        -1,
                        0,
                        2,
                        1
                     );
                  case 348280861:
                     var2 *= Double.longBitsToDouble(Long.parseUnsignedLong("tn3cugcvrgnf", 32) ^ 5680284825684919023L);
                     var4++;
                     var5 = Math.max(
                              ((-1373595060) - 546181245) / (4),
                              1865883104
                           )
                           * 2005286781
                        - -1933484474;
                     break;
                  case 348280862:
                     return this.I((long)Math.min(var2, this.t.c()));
               }
            }
         case -1509992941:
            nV.e(
               (boolean)(0),
               (boolean)((int)-1063768594L ^ true),
               (boolean)(0),
               false,
               false,
               (boolean)(0)
            );
            aX.j(Float.intBitsToFloat(-1090519040));
            return Long.parseUnsignedLong("eoomklvaf5ol", 32) ^ 532294081010177277L;
      }
   }

   private long I(long var1) {
      double var3 = this.t.i();
      return Math.max(
         Long.parseUnsignedLong("b0fddp08k9ffo", 32) ^ -5747246474660102664L,
         (long)(
            var1
               * (
                  Double.longBitsToDouble(Long.parseUnsignedLong("2isfpls7rqbf1", 32) ^ 1621851871108738529L)
                     - var3
                     + Double.longBitsToDouble(Long.parseUnsignedLong("86o6hjnm5gujr", 32) ^ -4368261162344088965L) * var3 * this.u.nextDouble()
               )
         )
      );
   }

   private boolean J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 418047618
      // 003: i2l
      // 004: ldc_w 500702828
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -1670267756
      // 00d: l2i
      // 00e: ldc_w 1092288287
      // 011: ixor
      // 012: ixor
      // 013: ldc_w -1201916024
      // 016: i2l
      // 017: ldc_w -1201916008
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: idiv
      // 01e: ldc_w -1979321309
      // 021: i2l
      // 022: ldc_w 1903669179
      // 025: i2l
      // 026: lxor
      // 027: l2i
      // 028: isub
      // 029: ldc2_w -1203359724
      // 02c: l2i
      // 02d: ldc_w 266667888
      // 030: ixor
      // 031: ixor
      // 032: istore 3
      // 033: goto 099
      // 036: aload 0
      // 037: getfield com/nnpg/aliceclient/access/b/eG.C Ljava/lang/Object;
      // 03a: dup
      // 03b: astore 1
      // 03c: monitorenter
      // 03d: goto 2c0
      // 040: aload 0
      // 041: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 044: ifne 2db
      // 047: goto 2f4
      // 04a: aload 0
      // 04b: getfield com/nnpg/aliceclient/access/b/eG.M J
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/eG.D J
      // 052: lcmp
      // 053: ifeq 30f
      // 056: goto 338
      // 059: ldc2_w -1374872126
      // 05c: l2i
      // 05d: ldc_w -1374872126
      // 060: ixor
      // 061: aload 1
      // 062: monitorexit
      // 063: goto 353
      // 066: ireturn
      // 067: aload 0
      // 068: getfield com/nnpg/aliceclient/access/b/eG.o Lcom/nnpg/aliceclient/access/b/gj;
      // 06b: aload 0
      // 06c: getfield com/nnpg/aliceclient/access/b/eG.L J
      // 06f: invokevirtual com/nnpg/aliceclient/access/b/gj.a (J)V
      // 072: aload 1
      // 073: monitorexit
      // 074: goto 38b
      // 077: goto 3ad
      // 07a: astore 2
      // 07b: aload 1
      // 07c: monitorexit
      // 07d: goto 3d6
      // 080: aload 2
      // 081: athrow
      // 082: aload 0
      // 083: ldc_w -211203132
      // 086: i2l
      // 087: ldc_w -211203131
      // 08a: i2l
      // 08b: lxor
      // 08c: l2i
      // 08d: putfield com/nnpg/aliceclient/access/b/eG.O Z
      // 090: ldc2_w -1083116415
      // 093: l2i
      // 094: ldc_w -1083116416
      // 097: ixor
      // 098: ireturn
      // 099: iload 3
      // 09a: tableswitch -100 -1246726278 -1246726277 138 -100
      // 0b0: iload 3
      // 0b1: tableswitch -113 -959303609 -959303603 -47 -103 118 -58 -74 -88 -113
      // 0dc: iload 3
      // 0dd: tableswitch -119 -2058793021 -2058793020 194 -119
      // 0f4: iload 3
      // 0f5: tableswitch -123 1450122466 1450122467 310 -123
      // 10c: iload 3
      // 10d: tableswitch -141 147405311 147405312 -141 298
      // 124: nop
      // 125: aconst_null
      // 126: athrow
      // 127: ldc_w -1501264673
      // 12a: i2l
      // 12b: ldc_w -1501264675
      // 12e: i2l
      // 12f: lxor
      // 130: l2i
      // 131: ldc2_w -254989195
      // 134: l2i
      // 135: ldc_w -254989192
      // 138: ixor
      // 139: ldc2_w -1707053250
      // 13c: l2i
      // 13d: ldc_w -1707053249
      // 140: ixor
      // 141: ldc2_w 1437908589
      // 144: l2i
      // 145: ldc_w 1437908589
      // 148: ixor
      // 149: ldc_w 1195504320
      // 14c: i2l
      // 14d: ldc_w 1195504321
      // 150: i2l
      // 151: lxor
      // 152: l2i
      // 153: ldc_w 2043963040
      // 156: i2l
      // 157: ldc_w 2043963041
      // 15a: i2l
      // 15b: lxor
      // 15c: l2i
      // 15d: ldc_w 200557187
      // 160: i2l
      // 161: ldc_w 200557186
      // 164: i2l
      // 165: lxor
      // 166: l2i
      // 167: ldc2_w 360056697
      // 16a: l2i
      // 16b: ldc_w 360056697
      // 16e: ixor
      // 16f: ldc_w 1290538283
      // 172: i2l
      // 173: ldc_w 1290538283
      // 176: i2l
      // 177: lxor
      // 178: l2i
      // 179: ldc2_w -826377672
      // 17c: l2i
      // 17d: ldc_w -826377671
      // 180: ixor
      // 181: ldc2_w -1072377692
      // 184: l2i
      // 185: ldc_w -1072377691
      // 188: ixor
      // 189: ldc_w -742216972
      // 18c: i2l
      // 18d: ldc_w -742216972
      // 190: i2l
      // 191: lxor
      // 192: l2i
      // 193: ldc2_w 1497118273
      // 196: l2i
      // 197: ldc_w 1497118273
      // 19a: ixor
      // 19b: invokestatic com/nnpg/aliceclient/access/b/gn.e (IIZZZZZZZZZZZ)I
      // 19e: ireturn
      // 19f: nop
      // 1a0: ldc2_w -524729522
      // 1a3: l2i
      // 1a4: ldc_w -524729530
      // 1a7: ixor
      // 1a8: ldc2_w 1925772766
      // 1ab: l2i
      // 1ac: ldc_w 1925772752
      // 1af: ixor
      // 1b0: ldc2_w 1868882684
      // 1b3: l2i
      // 1b4: ldc_w 1868882683
      // 1b7: ixor
      // 1b8: ldc2_w -948052881
      // 1bb: l2i
      // 1bc: ldc_w -948052885
      // 1bf: ixor
      // 1c0: ldc_w 1125279822
      // 1c3: i2l
      // 1c4: ldc_w -1125279822
      // 1c7: i2l
      // 1c8: lxor
      // 1c9: l2i
      // 1ca: ldc_w -1379796466
      // 1cd: i2l
      // 1ce: ldc_w -1379796210
      // 1d1: i2l
      // 1d2: lxor
      // 1d3: l2i
      // 1d4: invokestatic com/nnpg/aliceclient/access/b/dq.g (IIIIII)[I
      // 1d7: pop
      // 1d8: ldc2_w -87182305
      // 1db: l2i
      // 1dc: ldc_w 87182304
      // 1df: ixor
      // 1e0: ldc_w 1647265337
      // 1e3: i2l
      // 1e4: ldc_w 1647265336
      // 1e7: i2l
      // 1e8: lxor
      // 1e9: l2i
      // 1ea: ldc2_w 665796840
      // 1ed: l2i
      // 1ee: ldc_w 665796841
      // 1f1: ixor
      // 1f2: ldc_w 1060196689
      // 1f5: i2l
      // 1f6: ldc_w 1060196689
      // 1f9: i2l
      // 1fa: lxor
      // 1fb: l2i
      // 1fc: ldc2_w 1111535993
      // 1ff: l2i
      // 200: ldc_w 1111535993
      // 203: ixor
      // 204: ldc2_w 1273587985
      // 207: l2i
      // 208: ldc_w -1273587986
      // 20b: ixor
      // 20c: invokestatic com/nnpg/aliceclient/access/b/as.E (IZZZZI)Z
      // 20f: pop
      // 210: ldc2_w 1847968825
      // 213: l2i
      // 214: ldc_w -2083961322
      // 217: ixor
      // 218: istore 3
      // 219: iload 3
      // 21a: ldc_w 1182198858
      // 21d: i2l
      // 21e: ldc_w -780874479
      // 221: i2l
      // 222: lxor
      // 223: l2i
      // 224: invokestatic com/nnpg/aliceclient/access/b/lj.bF (II)I
      // 227: istore 3
      // 228: goto 0dc
      // 22b: nop
      // 22c: invokestatic com/nnpg/aliceclient/access/b/gt.a ()Z
      // 22f: pop
      // 230: invokestatic com/nnpg/aliceclient/access/b/gv.values ()[Lcom/nnpg/aliceclient/access/b/gv;
      // 233: pop
      // 234: goto 07a
      // 237: ldc_w -1778843897
      // 23a: i2l
      // 23b: ldc_w -1778843898
      // 23e: i2l
      // 23f: lxor
      // 240: l2i
      // 241: ldc_w -1470995019
      // 244: i2l
      // 245: ldc_w -1470995019
      // 248: i2l
      // 249: lxor
      // 24a: l2i
      // 24b: ldc2_w -1857339201
      // 24e: l2i
      // 24f: ldc_w -1857339201
      // 252: ixor
      // 253: invokestatic com/nnpg/aliceclient/modules/autobuild/FluidWork.containmentGap (ZZZ)Z
      // 256: pop
      // 257: ldc2_w -768403664
      // 25a: l2i
      // 25b: ldc_w -768403662
      // 25e: ixor
      // 25f: ldc_w 964818481
      // 262: i2l
      // 263: ldc_w 964818487
      // 266: i2l
      // 267: lxor
      // 268: l2i
      // 269: ldc2_w 1600387759
      // 26c: l2i
      // 26d: ldc_w -1600387760
      // 270: ixor
      // 271: ldc2_w 878881332
      // 274: l2i
      // 275: ldc_w 878881334
      // 278: ixor
      // 279: ldc2_w -1687538117
      // 27c: l2i
      // 27d: ldc_w -1687538125
      // 280: ixor
      // 281: ldc_w 2099527538
      // 284: i2l
      // 285: ldc_w 2099527538
      // 288: i2l
      // 289: lxor
      // 28a: l2i
      // 28b: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 28e: sipush 210
      // 291: aaload
      // 292: bipush 32
      // 294: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 297: ldc2_w -5008115357462234959
      // 29a: lxor
      // 29b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 29e: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 2a1: sipush 209
      // 2a4: aaload
      // 2a5: bipush 32
      // 2a7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2aa: ldc2_w -1014851144661951036
      // 2ad: lxor
      // 2ae: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2b1: invokestatic com/nnpg/aliceclient/access/b/nu.c (IIIIIIDD)Z
      // 2b4: pop
      // 2b5: ldc_w 1030167756
      // 2b8: i2l
      // 2b9: ldc_w 1030167756
      // 2bc: i2l
      // 2bd: lxor
      // 2be: l2i
      // 2bf: ireturn
      // 2c0: ldc_w 908748337
      // 2c3: i2l
      // 2c4: ldc_w 1334547310
      // 2c7: i2l
      // 2c8: lxor
      // 2c9: l2i
      // 2ca: istore 3
      // 2cb: iload 3
      // 2cc: ldc2_w 1202766358
      // 2cf: l2i
      // 2d0: ldc_w -6998263
      // 2d3: ixor
      // 2d4: invokestatic com/nnpg/aliceclient/access/b/lj.bG (II)I
      // 2d7: istore 3
      // 2d8: goto 0b0
      // 2db: ldc2_w 1860928382
      // 2de: l2i
      // 2df: ldc_w 2094729691
      // 2e2: ixor
      // 2e3: istore 3
      // 2e4: iload 3
      // 2e5: ldc2_w 907790805
      // 2e8: l2i
      // 2e9: ldc_w 1948544739
      // 2ec: ixor
      // 2ed: invokestatic com/nnpg/aliceclient/access/b/lj.bH (II)I
      // 2f0: istore 3
      // 2f1: goto 0b0
      // 2f4: ldc_w -316878350
      // 2f7: i2l
      // 2f8: ldc_w -2075091114
      // 2fb: i2l
      // 2fc: lxor
      // 2fd: l2i
      // 2fe: istore 3
      // 2ff: iload 3
      // 300: ldc2_w 1138174789
      // 303: l2i
      // 304: ldc_w 1647227465
      // 307: ixor
      // 308: invokestatic com/nnpg/aliceclient/access/b/lj.bI (II)I
      // 30b: istore 3
      // 30c: goto 0b0
      // 30f: ldc_w 1404054046
      // 312: i2l
      // 313: ldc_w 1844706525
      // 316: i2l
      // 317: lxor
      // 318: l2i
      // 319: ldc2_w -1278044951
      // 31c: l2i
      // 31d: ldc_w -1278044957
      // 320: ixor
      // 321: idiv
      // 322: ldc2_w -576356485
      // 325: l2i
      // 326: ldc_w 1565751532
      // 329: ixor
      // 32a: iadd
      // 32b: ldc2_w 885312400
      // 32e: l2i
      // 32f: ldc_w 1965488300
      // 332: ixor
      // 333: ixor
      // 334: istore 3
      // 335: goto 0b0
      // 338: ldc_w 450036303
      // 33b: i2l
      // 33c: ldc_w 149129450
      // 33f: i2l
      // 340: lxor
      // 341: l2i
      // 342: istore 3
      // 343: iload 3
      // 344: ldc2_w -1580438712
      // 347: l2i
      // 348: ldc_w 167227806
      // 34b: ixor
      // 34c: invokestatic com/nnpg/aliceclient/access/b/lj.bJ (II)I
      // 34f: istore 3
      // 350: goto 0b0
      // 353: ldc_w -1170576759
      // 356: i2l
      // 357: ldc_w -457541417
      // 35a: i2l
      // 35b: lxor
      // 35c: l2i
      // 35d: ldc_w -1805426381
      // 360: i2l
      // 361: ldc_w -142754530
      // 364: i2l
      // 365: lxor
      // 366: l2i
      // 367: imul
      // 368: ldc2_w 236257116
      // 36b: l2i
      // 36c: ldc_w -1069566548
      // 36f: ixor
      // 370: isub
      // 371: ldc_w 32054824
      // 374: i2l
      // 375: ldc_w -1212761082
      // 378: i2l
      // 379: lxor
      // 37a: l2i
      // 37b: iadd
      // 37c: ldc_w -915030896
      // 37f: i2l
      // 380: ldc_w -1498330480
      // 383: i2l
      // 384: lxor
      // 385: l2i
      // 386: iadd
      // 387: istore 3
      // 388: goto 0dc
      // 38b: ldc_w 1907607705
      // 38e: i2l
      // 38f: ldc_w 1758687955
      // 392: i2l
      // 393: lxor
      // 394: l2i
      // 395: ldc_w 2116549427
      // 398: i2l
      // 399: ldc_w -328572878
      // 39c: i2l
      // 39d: lxor
      // 39e: l2i
      // 39f: iadd
      // 3a0: ldc2_w -179692040
      // 3a3: l2i
      // 3a4: ldc_w 295057657
      // 3a7: ixor
      // 3a8: isub
      // 3a9: istore 3
      // 3aa: goto 0b0
      // 3ad: ldc2_w 649681971
      // 3b0: l2i
      // 3b1: ldc_w -1817971550
      // 3b4: ixor
      // 3b5: ldc2_w -1553246345
      // 3b8: l2i
      // 3b9: ldc_w -1553246347
      // 3bc: ixor
      // 3bd: idiv
      // 3be: ldc2_w 444943426
      // 3c1: l2i
      // 3c2: ldc_w -2110076567
      // 3c5: ixor
      // 3c6: imul
      // 3c7: ldc_w -905701980
      // 3ca: i2l
      // 3cb: ldc_w -1546645856
      // 3ce: i2l
      // 3cf: lxor
      // 3d0: l2i
      // 3d1: iadd
      // 3d2: istore 3
      // 3d3: goto 0b0
      // 3d6: ldc_w 878188060
      // 3d9: i2l
      // 3da: ldc_w -387298215
      // 3dd: i2l
      // 3de: lxor
      // 3df: l2i
      // 3e0: ldc2_w -1756396110
      // 3e3: l2i
      // 3e4: ldc_w -1945204862
      // 3e7: ixor
      // 3e8: isub
      // 3e9: ldc2_w -826129837
      // 3ec: l2i
      // 3ed: ldc_w 750318518
      // 3f0: ixor
      // 3f1: invokestatic java/lang/Math.max (II)I
      // 3f4: ldc2_w 1621843844
      // 3f7: l2i
      // 3f8: ldc_w 13955454
      // 3fb: ixor
      // 3fc: isub
      // 3fd: ldc_w 69140189
      // 400: i2l
      // 401: ldc_w 1520332102
      // 404: i2l
      // 405: lxor
      // 406: l2i
      // 407: imul
      // 408: ldc_w -1555990749
      // 40b: i2l
      // 40c: ldc_w -790563947
      // 40f: i2l
      // 410: lxor
      // 411: l2i
      // 412: iadd
      // 413: istore 3
      // 414: goto 10c
      // 417: ldc_w -841430938
      // 41a: i2l
      // 41b: ldc_w 948444870
      // 41e: i2l
      // 41f: lxor
      // 420: l2i
      // 421: istore 3
      // 422: iload 3
      // 423: ldc_w -786679513
      // 426: i2l
      // 427: ldc_w 348289156
      // 42a: i2l
      // 42b: lxor
      // 42c: l2i
      // 42d: invokestatic com/nnpg/aliceclient/access/b/lj.bK (II)I
      // 430: istore 3
      // 431: goto 0f4
      // try (38 -> 56): 512 null
      // try (57 -> 65): 512 null
      // try (66 -> 70): 512 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void K() {
      int var3 = ((-54982835) * -1147557825 / 14 ^ -1180830823)
            / (16)
         - 1619594934;
      switch (var3) {
         case -1689099654:
         default:
            Object var1 = this.C;
            synchronized (this.C){} // $VF: monitorenter 
            var3 = (1742416523) / 5 / 12
               ^ -979930442
               ^ 284529332;

            while (true) {
               switch (var3) {
                  case -723911024:
                     var3 = 1031993525;
                     var3 = lj.eh(var3, -417259111);
                     break;
                  case -723911022:
                     com.nnpg.aliceclient.access.b.x.a();
                  case -723911023:
                  default:
                     try {
                        this.D = this.D + (Long.parseUnsignedLong("6umm29i7088rr", 32) ^ 8023939320169898874L);
                        this.o.b();
                        // $VF: monitorexit
                     } catch (Throwable var10) {
                        Throwable var10000 = var10;
                        var3 = (
                                 Math.max(-1921792481 / (15), 555047741)
                                    ^ -1939325981
                              )
                              * (-21260953)
                           + (-831004586);

                        Throwable var2;
                        label90:
                        while (true) {
                           switch (var3) {
                              case -1686827096:
                              default:
                                 boolean var6 = false /* VF: Semaphore variable */;

                                 try {
                                    var6 = true;
                                    var2 = var10000;
                                    // $VF: monitorexit
                                    var6 = false;
                                    break label90;
                                 } finally {
                                    if (var6) {
                                       var3 = (
                                                Math.max(-1921792481 / (15), 555047741)
                                                   ^ -1939325981
                                             )
                                             * (-21260953)
                                          + (-831004586);
                                       break;
                                    }
                                 }
                              case -1686827095:
                                 ga.a();
                                 ny.a();
                                 var3 = 220238931;
                                 var3 = lj.eg(var3, 1459215248);
                           }
                        }

                        var3 = -34764878;
                        var3 = lj.ei(var3, 38925555);
                        switch (var3) {
                           case -439313640:
                              throw null;
                           case -439313639:
                           default:
                              throw var2;
                        }
                     }

                     var3 = Math.max(2127955595 ^ -1773601456, -189045040)
                        + -534865984;
                     break;
                  case -723911021:
                     return;
               }
            }
         case -1689099653:
      }
   }

   private static boolean L(String var0, String var1) {
      int var5 = (-305343493) - -751022166 + -1275539177;
      boolean var2;
      switch (var5) {
         case -829860505:
            cR.o(-2, 2, (boolean)((int)-2105001694L ^ true));
            return (boolean)com.nnpg.aliceclient.access.b.J.l(
               -1,
               -1,
               4,
               1000,
               -4
            );
         case -829860504:
         default:
            var2 = cU.a();
            if (!dk.a()) {
               var5 = 2114650717;
               var5 = lj.aV(var5, -2074197014);
            } else {
               var5 = -1909031793;
               var5 = lj.aU(var5, 1613145191);
            }
      }

      while (true) {
         int var10000;
         switch (var5) {
            case -1143986770:
               var10000 = 1;
               var5 = 1275216206;
               var5 = lj.aX(var5, -1034598627);
               break;
            case -1143986769:
               if (var1 == null) {
                  var5 = (248732113 + 134472999) / (11)
                     - (1178823595);
               } else {
                  var5 = (-1651770884) - 1249459540 ^ -389900002;
               }
               continue;
            case -1143986768:
               var10000 = 1;
               var5 = Math.max(-1470592397, -1305857278) - (1188715626) - -1814699141
                  ^ 983572514;
               break;
            case -1143986767:
               if (!var2) {
                  var5 = 142415607;
                  var5 = lj.bb(var5, 1230656086);
               } else {
                  var5 = 47133385;
                  var5 = lj.ba(var5, 1253135960);
               }
               continue;
            case -1143986766:
               jA.m(
                  Float.intBitsToFloat(-1082130432),
                  1,
                  2,
                  (boolean)((int)-979571398L ^ true),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(-1082130432),
                  (boolean)((int)1753751594L ^ true),
                  5,
                  0,
                  (boolean)((int)-975969233L ^ true),
                  Float.intBitsToFloat(1073741824)
               );
               return tj.a();
            case -1143986765:
            default:
               if (!var2) {
                  var5 = Math.max(
                        (745434442) * -2112966533 + -218650355, 2131740912
                     )
                     ^ -991957666;
               } else {
                  var5 = 701646966;
                  var5 = lj.aW(var5, 418175777);
               }
               continue;
            case -1143986764:
               var10000 = 0;
               var5 = -1470592397;
               var5 = lj.bc(var5, 1606850343);
               break;
            case -1143986763:
               if (var0 != null) {
                  var5 = 154676804 ^ 953582378 ^ -1975613247;
               } else {
                  var5 = -659753075;
                  var5 = lj.aZ(var5, 1671429526);
               }
               continue;
            case -1143986762:
               try {
                  byte[] var3 = hF.a().getBytes(StandardCharsets.US_ASCII);
                  byte[] var4 = nA.n(var1).getBytes(StandardCharsets.US_ASCII);
                  var21 = dk.f(var0.getBytes(StandardCharsets.US_ASCII), var3, var4);
               } catch (IOException | GeneralSecurityException | LinkageError | RuntimeException var6) {
                  var5 = -112786734;
                  var5 = lj.bd(var5, 259451863);
                  switch (var5) {
                     case 2030919050:
                     default:
                        return (boolean)(0);
                     case 2030919051:
                        hI.i(12);
                        return as.z(
                           (boolean)((int)-1918613790L ^ true),
                           0,
                           (boolean)(1),
                           Float.intBitsToFloat(1120403456),
                           (boolean)((int)-584480139L ^ true)
                        );
                  }
               }

               var5 = 1398304570 - -355321053;
               switch (var5) {
                  case 1753625622:
                     throw null;
                  case 1753625623:
                  default:
                     return var21;
               }
            case -1143986761:
               var10000 = 0;
               var5 = 1275216206;
               var5 = lj.aY(var5, 1947238159);
         }

         switch (var5) {
            case -304491712:
               ai.p(5, -1, -1);
               jk.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("55lpo053eoloj", 32) ^ 7869820451989247763L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("57tigkj3bsj3d", 32) ^ -1434870762631705491L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bh0gl99n4p3jp", 32) ^ -8686857321821991303L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2nql068r2f6bg", 32) ^ 3164517825698568560L),
                  (boolean)((int)1454576581L ^ true)
               );
            case -304491713:
               return (boolean)var10000;
            case -304491711:
            default:
               return (boolean)var10000;
         }
      }
   }

   private void M(long param1) {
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
      // 000: ldc_w 557172335
      // 003: i2l
      // 004: ldc_w -306264071
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 5
      // 00c: iload 5
      // 00e: ldc_w -596652996
      // 011: i2l
      // 012: ldc_w 714108249
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/lj.cz (II)I
      // 01b: istore 5
      // 01d: goto 061
      // 020: aload 0
      // 021: getfield com/nnpg/aliceclient/access/b/eG.C Ljava/lang/Object;
      // 024: dup
      // 025: astore 3
      // 026: monitorenter
      // 027: goto 151
      // 02a: aload 0
      // 02b: getfield com/nnpg/aliceclient/access/b/eG.B Z
      // 02e: ifne 171
      // 031: goto 19b
      // 034: aload 0
      // 035: getfield com/nnpg/aliceclient/access/b/eG.E J
      // 038: lload 1
      // 039: lcmp
      // 03a: ifeq 1b9
      // 03d: goto 1e7
      // 040: aload 3
      // 041: monitorexit
      // 042: goto 20a
      // 045: return
      // 046: aload 3
      // 047: monitorexit
      // 048: goto 234
      // 04b: goto 268
      // 04e: astore 4
      // 050: aload 3
      // 051: monitorexit
      // 052: goto 2aa
      // 055: aload 4
      // 057: athrow
      // 058: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/dk.b ()V, ()V ]
      // 05d: invokestatic com/nnpg/aliceclient/access/b/eG.ae (Ljava/lang/Runnable;)V
      // 060: return
      // 061: iload 5
      // 063: tableswitch -67 2089458546 2089458547 -67 117
      // 078: iload 5
      // 07a: tableswitch -80 1938394875 1938394882 -47 -70 -53 102 -52 -58 -80 -34
      // 0a8: iload 5
      // 0aa: tableswitch -92 -1894921816 -1894921815 57 -92
      // 0c0: iload 5
      // 0c2: tableswitch -109 -891746736 -891746735 -109 22
      // 0d8: invokestatic com/nnpg/aliceclient/access/b/sZ.y ()V
      // 0db: invokestatic com/nnpg/aliceclient/access/b/kD.a ()Z
      // 0de: pop
      // 0df: return
      // 0e0: nop
      // 0e1: aconst_null
      // 0e2: athrow
      // 0e3: nop
      // 0e4: ldc2_w -1975938994
      // 0e7: l2i
      // 0e8: ldc_w -1975938994
      // 0eb: ixor
      // 0ec: ldc2_w 1083238259
      // 0ef: l2i
      // 0f0: ldc_w 1083238260
      // 0f3: ixor
      // 0f4: ldc2_w 1517935800
      // 0f7: l2i
      // 0f8: ldc_w 1517935803
      // 0fb: ixor
      // 0fc: ldc_w -443375834
      // 0ff: i2l
      // 100: ldc_w -443375834
      // 103: i2l
      // 104: lxor
      // 105: l2i
      // 106: ldc_w -330101056
      // 109: i2l
      // 10a: ldc_w -330101055
      // 10d: i2l
      // 10e: lxor
      // 10f: l2i
      // 110: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 113: bipush 6
      // 115: aaload
      // 116: bipush 32
      // 118: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 11b: ldc2_w -8275428967220725288
      // 11e: lxor
      // 11f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 122: ldc2_w 195887181
      // 125: l2i
      // 126: ldc_w 195887181
      // 129: ixor
      // 12a: invokestatic com/nnpg/aliceclient/access/b/iz.l (ZIIZZDZ)Ljava/lang/Boolean;
      // 12d: pop
      // 12e: ldc_w -883178503
      // 131: i2l
      // 132: ldc_w 2074310260
      // 135: i2l
      // 136: lxor
      // 137: l2i
      // 138: ldc2_w 258860181
      // 13b: l2i
      // 13c: ldc_w -865044194
      // 13f: ixor
      // 140: invokestatic java/lang/Math.max (II)I
      // 143: ldc2_w 1341715424
      // 146: l2i
      // 147: ldc_w 1415387548
      // 14a: ixor
      // 14b: ixor
      // 14c: istore 5
      // 14e: goto 0a8
      // 151: ldc_w -737387214
      // 154: i2l
      // 155: ldc_w -1078178058
      // 158: i2l
      // 159: lxor
      // 15a: l2i
      // 15b: istore 5
      // 15d: iload 5
      // 15f: ldc_w -426272087
      // 162: i2l
      // 163: ldc_w -590403071
      // 166: i2l
      // 167: lxor
      // 168: l2i
      // 169: invokestatic com/nnpg/aliceclient/access/b/lj.cv (II)I
      // 16c: istore 5
      // 16e: goto 078
      // 171: ldc2_w 1909651074
      // 174: l2i
      // 175: ldc_w 1859702017
      // 178: ixor
      // 179: ldc2_w -830958090
      // 17c: l2i
      // 17d: ldc_w -1147977446
      // 180: ixor
      // 181: iadd
      // 182: ldc_w -1143296730
      // 185: i2l
      // 186: ldc_w 1059305116
      // 189: i2l
      // 18a: lxor
      // 18b: l2i
      // 18c: ixor
      // 18d: ldc2_w -889431874
      // 190: l2i
      // 191: ldc_w -1450779756
      // 194: ixor
      // 195: iadd
      // 196: istore 5
      // 198: goto 078
      // 19b: ldc_w -1235997390
      // 19e: i2l
      // 19f: ldc_w -1424786066
      // 1a2: i2l
      // 1a3: lxor
      // 1a4: l2i
      // 1a5: istore 5
      // 1a7: iload 5
      // 1a9: ldc2_w 1173048506
      // 1ac: l2i
      // 1ad: ldc_w -869447874
      // 1b0: ixor
      // 1b1: invokestatic com/nnpg/aliceclient/access/b/lj.cw (II)I
      // 1b4: istore 5
      // 1b6: goto 078
      // 1b9: ldc_w 1325969899
      // 1bc: i2l
      // 1bd: ldc_w 1342343784
      // 1c0: i2l
      // 1c1: lxor
      // 1c2: l2i
      // 1c3: ldc_w -1210432685
      // 1c6: i2l
      // 1c7: ldc_w -1036937281
      // 1ca: i2l
      // 1cb: lxor
      // 1cc: l2i
      // 1cd: iadd
      // 1ce: ldc2_w -635072954
      // 1d1: l2i
      // 1d2: ldc_w 1591514620
      // 1d5: ixor
      // 1d6: ixor
      // 1d7: ldc_w 224288375
      // 1da: i2l
      // 1db: ldc_w 1847909725
      // 1de: i2l
      // 1df: lxor
      // 1e0: l2i
      // 1e1: iadd
      // 1e2: istore 5
      // 1e4: goto 078
      // 1e7: ldc_w 1237104007
      // 1ea: i2l
      // 1eb: ldc_w 940946574
      // 1ee: i2l
      // 1ef: lxor
      // 1f0: l2i
      // 1f1: ldc2_w 2128810362
      // 1f4: l2i
      // 1f5: ldc_w 2128810352
      // 1f8: ixor
      // 1f9: idiv
      // 1fa: ldc_w 568855125
      // 1fd: i2l
      // 1fe: ldc_w 1497118232
      // 201: i2l
      // 202: lxor
      // 203: l2i
      // 204: ixor
      // 205: istore 5
      // 207: goto 078
      // 20a: ldc2_w 450435586
      // 20d: l2i
      // 20e: ldc_w -1551135408
      // 211: ixor
      // 212: ldc_w 688521994
      // 215: i2l
      // 216: ldc_w -1833289977
      // 219: i2l
      // 21a: lxor
      // 21b: l2i
      // 21c: imul
      // 21d: ldc2_w -1696620986
      // 220: l2i
      // 221: ldc_w -1123036048
      // 224: ixor
      // 225: isub
      // 226: ldc2_w 260012154
      // 229: l2i
      // 22a: ldc_w -1920268915
      // 22d: ixor
      // 22e: isub
      // 22f: istore 5
      // 231: goto 078
      // 234: ldc2_w 992612297
      // 237: l2i
      // 238: ldc_w 1652172825
      // 23b: ixor
      // 23c: ldc_w -1136395980
      // 23f: i2l
      // 240: ldc_w -1163396379
      // 243: i2l
      // 244: lxor
      // 245: l2i
      // 246: invokestatic java/lang/Math.max (II)I
      // 249: ldc_w 1741906994
      // 24c: i2l
      // 24d: ldc_w 1741906996
      // 250: i2l
      // 251: lxor
      // 252: l2i
      // 253: idiv
      // 254: ldc_w 65634372
      // 257: iadd
      // 258: ldc_w -1875028761
      // 25b: i2l
      // 25c: ldc_w 260044401
      // 25f: i2l
      // 260: lxor
      // 261: l2i
      // 262: isub
      // 263: istore 5
      // 265: goto 078
      // 268: ldc2_w 242426002
      // 26b: l2i
      // 26c: ldc_w 1576384110
      // 26f: ixor
      // 270: ldc_w -1583682122
      // 273: i2l
      // 274: ldc_w 338499040
      // 277: i2l
      // 278: lxor
      // 279: l2i
      // 27a: isub
      // 27b: ldc_w 1174530495
      // 27e: i2l
      // 27f: ldc_w 2001836472
      // 282: i2l
      // 283: lxor
      // 284: l2i
      // 285: ixor
      // 286: ldc_w 1456732656
      // 289: i2l
      // 28a: ldc_w 1780125391
      // 28d: i2l
      // 28e: lxor
      // 28f: l2i
      // 290: isub
      // 291: ldc_w 1516213157
      // 294: i2l
      // 295: ldc_w -759429604
      // 298: i2l
      // 299: lxor
      // 29a: l2i
      // 29b: ixor
      // 29c: ldc2_w 12843875
      // 29f: l2i
      // 2a0: ldc_w 1936631994
      // 2a3: ixor
      // 2a4: isub
      // 2a5: istore 5
      // 2a7: goto 078
      // 2aa: ldc_w -1074421515
      // 2ad: i2l
      // 2ae: ldc_w 11178928
      // 2b1: i2l
      // 2b2: lxor
      // 2b3: l2i
      // 2b4: istore 5
      // 2b6: iload 5
      // 2b8: ldc2_w -2122699891
      // 2bb: l2i
      // 2bc: ldc_w 2122531607
      // 2bf: ixor
      // 2c0: invokestatic com/nnpg/aliceclient/access/b/lj.cx (II)I
      // 2c3: istore 5
      // 2c5: goto 0c0
      // 2c8: ldc2_w -1477933419
      // 2cb: l2i
      // 2cc: ldc_w 1086574292
      // 2cf: ixor
      // 2d0: istore 5
      // 2d2: iload 5
      // 2d4: ldc2_w 1393861562
      // 2d7: l2i
      // 2d8: ldc_w -1714830538
      // 2db: ixor
      // 2dc: invokestatic com/nnpg/aliceclient/access/b/lj.cy (II)I
      // 2df: istore 5
      // 2e1: goto 0a8
      // try (23 -> 36): 330 null
      // try (37 -> 40): 330 null
      // try (41 -> 45): 330 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void N() {
      int var5 = 235293768 * -702290059 + -193848536;
      switch (var5) {
         case -1442844656:
         default:
            this.N = null;
            this.o.b();
            ae(dj::e);
            af(this.V);
            ae(this.n::stop);
            Object var3 = this.C;
            synchronized (this.C){} // $VF: monitorenter 
            var5 = -611538726;
            var5 = lj.dq(var5, 704608217);
            switch (var5) {
               case 2110557934:
                  throw null;
               case 2110557935:
               default:
                  long var1;
                  try {
                     var1 = this.E = this.E + (Long.parseUnsignedLong("ccvvl60ol2vb3", 32) ^ -4143323544822907550L);
                     // $VF: monitorexit
                  } catch (Throwable var12) {
                     Throwable var10000 = var12;
                     var5 = 1417209567;
                     var5 = lj.dw(var5, 2136844411);
                     switch (var5) {
                        case -851749748:
                        default:
                           label102:
                           while (true) {
                              boolean var8 = false /* VF: Semaphore variable */;

                              Throwable var4;
                              try {
                                 var8 = true;
                                 var4 = var10000;
                                 // $VF: monitorexit
                                 var8 = false;
                              } finally {
                                 if (var8) {
                                    var5 = 1417209567;
                                    var5 = lj.dw(var5, 2136844411);
                                    switch (var5) {
                                       case -851749748:
                                       default:
                                          continue;
                                       case -851749747:
                                          break label102;
                                    }
                                 }
                              }

                              var5 = -1043302074;
                              var5 = lj.ds(var5, 1615686186);
                              switch (var5) {
                                 case -1258728262:
                                 default:
                                    throw var4;
                                 case -1258728261:
                                    throw null;
                              }
                           }
                        case -851749747:
                           uL.f(
                              -1,
                              -1,
                              5,
                              -1,
                              Float.intBitsToFloat(1073741824),
                              Float.intBitsToFloat(-1049624576)
                           );
                           PathManagerFactory.isPathing();
                           return;
                     }
                  }

                  var5 = 118670791;
                  var5 = lj.dr(var5, -306893114);

                  while (true) {
                     switch (var5) {
                        case 895826620:
                           return;
                        case 895826621:
                           this.O = (boolean)(0);
                           this.R(this.p::suspend, () -> this.M(var1));
                           var5 = 1967915795;
                           var5 = lj.du(var5, -830048323);
                           break;
                        case 895826622:
                           this.M(var1);
                           var5 = 1967915795;
                           var5 = lj.dv(var5, -159381080);
                           break;
                        case 895826623:
                           ae(this.q::suspend);
                           if (this.O) {
                              var5 = (86805649) * (-506284547) ^ 1765690096;
                           } else {
                              var5 = 869397139;
                              var5 = lj.dt(var5, -384855851);
                           }
                           break;
                        case 895826624:
                        default:
                           var5 = -253194496
                                 + (78621065)
                                 - (-1760599379)
                                 + 2142035608
                                 + (297433450)
                              ^ -627763359;
                           break;
                        case 895826625:
                           return;
                     }
                  }
            }
         case -1442844655:
            bB.f(
               1,
               0,
               (boolean)((int)-2097573746L ^ true),
               (boolean)(0),
               (boolean)((int)1604669555L ^ true),
               (boolean)(0)
            );
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void O(String var1) {
      int var4 = (-854111156) / 11 + 673686985;
      switch (var4) {
         case 596040517:
         default:
            Object var2 = this.C;
            synchronized (this.C){} // $VF: monitorenter 
            var4 = 1712923766 + (1882643481);

            while (true) {
               switch (var4) {
                  case -699400051:
                     throw null;
                  case -699400050:
                     ae(dk::b);
                     var4 = Math.max(1843469798 ^ 493880132, 1297434908)
                        + 1707008494;
                     continue;
                  case -699400049:
                  default:
                     try {
                        this.B = (boolean)(1);
                        this.E = this.E + (Long.parseUnsignedLong("e1fnkctj51cpl", 32) ^ -2252094038703295692L);
                        this.o.b();
                        // $VF: monitorexit
                     } catch (Throwable var11) {
                        Throwable var10000 = var11;
                        var4 = Math.max(
                              (-1996461573) + 1525374950 - (-875672929),
                              -1655461398
                           )
                           + 1679751946;

                        Throwable var3;
                        label128:
                        while (true) {
                           switch (var4) {
                              case 2084338252:
                              default:
                                 boolean var7 = false /* VF: Semaphore variable */;

                                 try {
                                    var7 = true;
                                    var3 = var10000;
                                    // $VF: monitorexit
                                    var7 = false;
                                    break label128;
                                 } finally {
                                    if (var7) {
                                       var4 = Math.max(
                                             (-1996461573) + 1525374950 - (-875672929),
                                             -1655461398
                                          )
                                          + 1679751946;
                                       break;
                                    }
                                 }
                              case 2084338253:
                                 tp.a();
                                 var4 = Math.max(Math.max(209408486, -1639647172), 1375412357)
                                    + 1886957253;
                           }
                        }

                        var4 = 1646480264;
                        var4 = lj.al(var4, -474010897);

                        while (true) {
                           switch (var4) {
                              case 934822699:
                                 com.nnpg.aliceclient.access.b.U.d(11);
                                 GrimCombatCoordinator.claimCleanExternalInventoryEpoch();
                                 var4 = Math.max(-792228223 + 305334899, 1696356343)
                                    - (1314493591)
                                    + 809494307
                                    + (-999372000);
                                 break;
                              case 934822700:
                              default:
                                 throw var3;
                           }
                        }
                     }

                     var4 = -355749989;
                     var4 = lj.aj(var4, 197521826);
                     continue;
                  case -699400048:
                     return;
                  case -699400047:
                     d.warn("Access terminated: {}", var1);
                     ae(this.q::revoke);
                     this.R(this.p::revoke, () -> ae(dk::b));
                     var4 = 1843469798;
                     var4 = lj.ao(var4, -2105862626);
                     continue;
                  case -699400046:
                     var4 = -423427120;
                     var4 = lj.ak(var4, -637730391);
                     continue;
                  case -699400045:
               }

               ae(dj::e);
               if (this.F.compareAndSet((boolean)((int)-1002886562L ^ true), true)) {
                  var4 = -465209304;
                  var4 = lj.an(var4, -447011964);
               } else {
                  var4 = 774583371;
                  var4 = lj.am(var4, -431549102);
               }
            }
         case 596040518:
            throw null;
      }
   }

   private void P(String var1) {
      this.N = null;
      this.o.b();
      ae(dj::e);
      af(this.V);
      af(this.W);
      ae(this.n::stop);
      this.T();
      this.Z(ub.k, var1);
   }

   private void Q(long var1) {
      int var6 = -867202992;
      var6 = lj.bz(var6, 411399276);

      while (true) {
         switch (var6) {
            case -1876956633:
               return;
            case -1876956632:
            default:
               af(this.V);
               if (this.B) {
                  var6 = ((1954525909) - (1167491830) - 601955647) / 4
                     + (-1923226241);
               } else {
                  var6 = (607525657)
                     + (-372377240)
                     + (1192773676)
                     - -990088573;
               }
               break;
            case -1876956631:
               lo.c(2);
               var6 = -99496170;
               var6 = lj.bu(var6, -1591069773);
               break;
            case -1876956630:
               long var3 = Math.max(Long.parseUnsignedLong("92vbdve1ru71o", 32) ^ -7963087639106610120L, var1 - this.r.a())
                  + TimeUnit.MILLISECONDS.toNanos(Long.parseUnsignedLong("19kpminoi41c7", 32) ^ 1500603118468072838L);
               var6 = -265875015;
               var6 = lj.bv(var6, 586235239);

               while (true) {
                  switch (var6) {
                     case -866592213:
                        return;
                     case -866592212:
                        var6 = -399351704 / 3
                           + -733474979;
                        break;
                     case -866592211:
                     default:
                        try {
                           this.V = this.w.schedule(this.ac(() -> this.r(var1)), var3, TimeUnit.NANOSECONDS);
                        } catch (RejectedExecutionException var7) {
                           var6 = 79043922;
                           var6 = lj.by(var6, -317110260);
                           switch (var6) {
                              case 310804483:
                                 return;
                              case 310804484:
                              default:
                                 d.debug("Watchdog not scheduled: executor stopped");
                                 var6 = -1286759961;
                                 var6 = lj.bx(var6, 360075285);
                                 continue;
                           }
                        }

                        var6 = -1594816536;
                        var6 = lj.bw(var6, 432564393);
                        break;
                     case -866592210:
                        throw null;
                  }
               }
         }
      }
   }

   private void R(Runnable param1, Runnable param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -852708294
      // 003: l2i
      // 004: ldc_w 493446365
      // 007: ixor
      // 008: ldc2_w 1228165388
      // 00b: l2i
      // 00c: ldc_w -1468413904
      // 00f: ixor
      // 010: iadd
      // 011: ldc2_w -24852351
      // 014: l2i
      // 015: ldc_w 1765906735
      // 018: ixor
      // 019: iadd
      // 01a: ldc2_w -1385078106
      // 01d: l2i
      // 01e: ldc_w -1385078109
      // 021: ixor
      // 022: idiv
      // 023: ldc2_w 1690117834
      // 026: l2i
      // 027: ldc_w -402911431
      // 02a: ixor
      // 02b: isub
      // 02c: istore 6
      // 02e: goto 0ad
      // 031: ldc_w 1649703089
      // 034: i2l
      // 035: ldc_w 1649703089
      // 038: i2l
      // 039: lxor
      // 03a: l2i
      // 03b: istore 3
      // 03c: goto 210
      // 03f: aload 0
      // 040: getfield com/nnpg/aliceclient/access/b/eG.i Ljava/util/concurrent/Executor;
      // 043: aload 1
      // 044: aload 2
      // 045: invokedynamic run (Ljava/lang/Runnable;Ljava/lang/Runnable;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/eG.aC (Ljava/lang/Runnable;Ljava/lang/Runnable;)V, ()V ]
      // 04a: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 04f: ldc2_w -2135798911
      // 052: l2i
      // 053: ldc_w -2135798912
      // 056: ixor
      // 057: istore 3
      // 058: goto 240
      // 05b: iload 3
      // 05c: ifne 259
      // 05f: goto 277
      // 062: aload 2
      // 063: invokeinterface java/lang/Runnable.run ()V 1
      // 068: goto 2b9
      // 06b: astore 4
      // 06d: getstatic com/nnpg/aliceclient/access/b/eG.d Lorg/slf4j/Logger;
      // 070: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 073: sipush 128
      // 076: aaload
      // 077: aload 4
      // 079: invokevirtual java/lang/RuntimeException.toString ()Ljava/lang/String;
      // 07c: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Object;)V 3
      // 081: goto 2d5
      // 084: iload 3
      // 085: ifne 30c
      // 088: goto 34a
      // 08b: aload 2
      // 08c: invokeinterface java/lang/Runnable.run ()V 1
      // 091: goto 374
      // 094: astore 5
      // 096: goto 3b8
      // 099: iload 3
      // 09a: ifne 3d8
      // 09d: goto 3f9
      // 0a0: aload 2
      // 0a1: invokeinterface java/lang/Runnable.run ()V 1
      // 0a6: goto 42e
      // 0a9: aload 5
      // 0ab: athrow
      // 0ac: return
      // 0ad: iload 6
      // 0af: tableswitch -126 -1955975473 -1955975472 165 -126
      // 0c4: iload 6
      // 0c6: tableswitch -135 -304060466 -304060462 -107 221 -26 -135 -100
      // 0e8: iload 6
      // 0ea: tableswitch -127 851953052 851953053 -127 264
      // 100: iload 6
      // 102: tableswitch -126 -983690796 -983690794 -119 -126 262
      // 11c: iload 6
      // 11e: tableswitch -138 -93757068 -93757067 237 -138
      // 134: iload 6
      // 136: tableswitch -157 -556190838 -556190835 -157 215 -150 -141
      // 154: nop
      // 155: ldc2_w -2071206939
      // 158: l2i
      // 159: ldc_w 2071208481
      // 15c: ixor
      // 15d: invokestatic com/nnpg/aliceclient/access/b/br.g (I)I
      // 160: pop
      // 161: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 164: bipush 123
      // 166: aaload
      // 167: bipush 32
      // 169: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 16c: ldc2_w 2473890240395974884
      // 16f: lxor
      // 170: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 173: bipush 125
      // 175: aaload
      // 176: bipush 32
      // 178: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 17b: ldc2_w 6274612352075914546
      // 17e: lxor
      // 17f: invokestatic com/nnpg/aliceclient/access/b/mu.f (JJ)F
      // 182: pop
      // 183: ldc_w -591110445
      // 186: i2l
      // 187: ldc_w -1883865346
      // 18a: i2l
      // 18b: lxor
      // 18c: l2i
      // 18d: istore 6
      // 18f: iload 6
      // 191: ldc_w 635674214
      // 194: i2l
      // 195: ldc_w 251696953
      // 198: i2l
      // 199: lxor
      // 19a: l2i
      // 19b: invokestatic com/nnpg/aliceclient/access/b/lj.bY (II)I
      // 19e: istore 6
      // 1a0: goto 0ad
      // 1a3: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 1a6: bipush 127
      // 1a8: aaload
      // 1a9: bipush 32
      // 1ab: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1ae: ldc2_w 6660031570506563216
      // 1b1: lxor
      // 1b2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1b5: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 1b8: bipush 124
      // 1ba: aaload
      // 1bb: bipush 32
      // 1bd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1c0: ldc2_w 7623014782773168008
      // 1c3: lxor
      // 1c4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1c7: getstatic com/nnpg/aliceclient/access/b/eG.X [Ljava/lang/String;
      // 1ca: bipush 126
      // 1cc: aaload
      // 1cd: bipush 32
      // 1cf: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1d2: ldc2_w 1947544688953049003
      // 1d5: lxor
      // 1d6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1d9: invokestatic com/nnpg/aliceclient/access/b/ny.l (DDD)Ljava/lang/Double;
      // 1dc: pop
      // 1dd: ldc2_w -2141093791
      // 1e0: l2i
      // 1e1: ldc_w -2141093762
      // 1e4: ixor
      // 1e5: ldc2_w -1255945125
      // 1e8: l2i
      // 1e9: ldc_w -1255945125
      // 1ec: ixor
      // 1ed: invokestatic com/nnpg/aliceclient/access/b/bi.r (II)Z
      // 1f0: pop
      // 1f1: return
      // 1f2: pop
      // 1f3: ldc2_w 464484015
      // 1f6: l2i
      // 1f7: ldc_w 464484013
      // 1fa: ixor
      // 1fb: ldc2_w -869883096
      // 1fe: l2i
      // 1ff: ldc_w -869883095
      // 202: ixor
      // 203: invokestatic com/nnpg/aliceclient/access/b/qa.e (IZ)D
      // 206: pop2
      // 207: return
      // 208: nop
      // 209: aconst_null
      // 20a: athrow
      // 20b: pop
      // 20c: return
      // 20d: nop
      // 20e: aconst_null
      // 20f: athrow
      // 210: ldc_w -1343117642
      // 213: i2l
      // 214: ldc_w -653228005
      // 217: i2l
      // 218: lxor
      // 219: l2i
      // 21a: ldc2_w 604183242
      // 21d: l2i
      // 21e: ldc_w -1485387508
      // 221: ixor
      // 222: invokestatic java/lang/Math.max (II)I
      // 225: ldc_w -1544102689
      // 228: i2l
      // 229: ldc_w -1544102697
      // 22c: i2l
      // 22d: lxor
      // 22e: l2i
      // 22f: idiv
      // 230: ldc_w 2147412592
      // 233: i2l
      // 234: ldc_w -1664964492
      // 237: i2l
      // 238: lxor
      // 239: l2i
      // 23a: ixor
      // 23b: istore 6
      // 23d: goto 0c4
      // 240: ldc_w -392162475
      // 243: istore 6
      // 245: iload 6
      // 247: ldc_w 386481460
      // 24a: i2l
      // 24b: ldc_w 638433794
      // 24e: i2l
      // 24f: lxor
      // 250: l2i
      // 251: invokestatic com/nnpg/aliceclient/access/b/lj.bZ (II)I
      // 254: istore 6
      // 256: goto 0c4
      // 259: ldc_w -1748767843
      // 25c: i2l
      // 25d: ldc_w -1791157366
      // 260: i2l
      // 261: lxor
      // 262: l2i
      // 263: istore 6
      // 265: iload 6
      // 267: ldc2_w 298955676
      // 26a: l2i
      // 26b: ldc_w 1343998909
      // 26e: ixor
      // 26f: invokestatic com/nnpg/aliceclient/access/b/lj.ca (II)I
      // 272: istore 6
      // 274: goto 0c4
      // 277: ldc2_w -460217689
      // 27a: l2i
      // 27b: ldc_w -1556433749
      // 27e: ixor
      // 27f: ldc_w 561459314
      // 282: i2l
      // 283: ldc_w 13253486
      // 286: i2l
      // 287: lxor
      // 288: l2i
      // 289: ixor
      // 28a: ldc2_w -1976384069
      // 28d: l2i
      // 28e: ldc_w -1633802787
      // 291: ixor
      // 292: ixor
      // 293: ldc_w 1228168895
      // 296: i2l
      // 297: ldc_w -1364982143
      // 29a: i2l
      // 29b: lxor
      // 29c: l2i
      // 29d: invokestatic java/lang/Math.max (II)I
      // 2a0: ldc2_w -1492312878
      // 2a3: l2i
      // 2a4: ldc_w -1492312871
      // 2a7: ixor
      // 2a8: idiv
      // 2a9: ldc_w 1310298134
      // 2ac: i2l
      // 2ad: ldc_w -1449664306
      // 2b0: i2l
      // 2b1: lxor
      // 2b2: l2i
      // 2b3: ixor
      // 2b4: istore 6
      // 2b6: goto 0c4
      // 2b9: ldc2_w 247344718
      // 2bc: l2i
      // 2bd: ldc_w 205577817
      // 2c0: ixor
      // 2c1: istore 6
      // 2c3: iload 6
      // 2c5: ldc2_w 397584510
      // 2c8: l2i
      // 2c9: ldc_w 545897527
      // 2cc: ixor
      // 2cd: invokestatic com/nnpg/aliceclient/access/b/lj.cb (II)I
      // 2d0: istore 6
      // 2d2: goto 0c4
      // 2d5: ldc_w 1552974684
      // 2d8: i2l
      // 2d9: ldc_w -1396942673
      // 2dc: i2l
      // 2dd: lxor
      // 2de: l2i
      // 2df: ldc2_w 1893759361
      // 2e2: l2i
      // 2e3: ldc_w 425351063
      // 2e6: ixor
      // 2e7: ixor
      // 2e8: ldc2_w -905685145
      // 2eb: l2i
      // 2ec: ldc_w 1331141442
      // 2ef: ixor
      // 2f0: imul
      // 2f1: ldc2_w -309714830
      // 2f4: l2i
      // 2f5: ldc_w -142584189
      // 2f8: ixor
      // 2f9: invokestatic java/lang/Math.max (II)I
      // 2fc: ldc_w -131806581
      // 2ff: i2l
      // 300: ldc_w 209313095
      // 303: i2l
      // 304: lxor
      // 305: l2i
      // 306: ixor
      // 307: istore 6
      // 309: goto 100
      // 30c: ldc2_w -84277233
      // 30f: l2i
      // 310: ldc_w -133892072
      // 313: ixor
      // 314: ldc_w -121376460
      // 317: i2l
      // 318: ldc_w -1461251888
      // 31b: i2l
      // 31c: lxor
      // 31d: l2i
      // 31e: isub
      // 31f: ldc2_w -1941706423
      // 322: l2i
      // 323: ldc_w -1765036832
      // 326: ixor
      // 327: ixor
      // 328: ldc2_w -1862451204
      // 32b: l2i
      // 32c: ldc_w -1945053737
      // 32f: ixor
      // 330: iadd
      // 331: ldc2_w -731851664
      // 334: l2i
      // 335: ldc_w 1088876171
      // 338: ixor
      // 339: imul
      // 33a: ldc_w 1994098637
      // 33d: i2l
      // 33e: ldc_w 1618655802
      // 341: i2l
      // 342: lxor
      // 343: l2i
      // 344: ixor
      // 345: istore 6
      // 347: goto 0c4
      // 34a: ldc2_w 1841179437
      // 34d: l2i
      // 34e: ldc_w -170983029
      // 351: ixor
      // 352: ldc2_w 1944554541
      // 355: l2i
      // 356: ldc_w -405647100
      // 359: ixor
      // 35a: isub
      // 35b: ldc2_w 100261051
      // 35e: l2i
      // 35f: ldc_w 1327387677
      // 362: ixor
      // 363: isub
      // 364: ldc_w -1348230944
      // 367: i2l
      // 368: ldc_w -1549145059
      // 36b: i2l
      // 36c: lxor
      // 36d: l2i
      // 36e: iadd
      // 36f: istore 6
      // 371: goto 100
      // 374: ldc_w 1724204946
      // 377: i2l
      // 378: ldc_w 1681635205
      // 37b: i2l
      // 37c: lxor
      // 37d: l2i
      // 37e: ldc2_w -1102342638
      // 381: l2i
      // 382: ldc_w -294684682
      // 385: ixor
      // 386: isub
      // 387: ldc_w 425979844
      // 38a: i2l
      // 38b: ldc_w 65776237
      // 38e: i2l
      // 38f: lxor
      // 390: l2i
      // 391: ixor
      // 392: ldc_w -1689259099
      // 395: i2l
      // 396: ldc_w -2019419762
      // 399: i2l
      // 39a: lxor
      // 39b: l2i
      // 39c: iadd
      // 39d: ldc_w 374188898
      // 3a0: i2l
      // 3a1: ldc_w -2100588135
      // 3a4: i2l
      // 3a5: lxor
      // 3a6: l2i
      // 3a7: imul
      // 3a8: ldc_w -1827952687
      // 3ab: i2l
      // 3ac: ldc_w -2052416986
      // 3af: i2l
      // 3b0: lxor
      // 3b1: l2i
      // 3b2: ixor
      // 3b3: istore 6
      // 3b5: goto 0c4
      // 3b8: ldc_w 1836525880
      // 3bb: i2l
      // 3bc: ldc_w 821059377
      // 3bf: i2l
      // 3c0: lxor
      // 3c1: l2i
      // 3c2: istore 6
      // 3c4: iload 6
      // 3c6: ldc_w -563966500
      // 3c9: i2l
      // 3ca: ldc_w 702979542
      // 3cd: i2l
      // 3ce: lxor
      // 3cf: l2i
      // 3d0: invokestatic com/nnpg/aliceclient/access/b/lj.cc (II)I
      // 3d3: istore 6
      // 3d5: goto 134
      // 3d8: ldc_w -1218774310
      // 3db: i2l
      // 3dc: ldc_w 561484069
      // 3df: i2l
      // 3e0: lxor
      // 3e1: l2i
      // 3e2: ldc2_w -1511157658
      // 3e5: l2i
      // 3e6: ldc_w 1714545475
      // 3e9: ixor
      // 3ea: ixor
      // 3eb: ldc2_w -1452510253
      // 3ee: l2i
      // 3ef: ldc_w 574904452
      // 3f2: ixor
      // 3f3: ixor
      // 3f4: istore 6
      // 3f6: goto 134
      // 3f9: ldc2_w -1357369202
      // 3fc: l2i
      // 3fd: ldc_w 457289653
      // 400: ixor
      // 401: ldc_w -501555351
      // 404: i2l
      // 405: ldc_w -469507375
      // 408: i2l
      // 409: lxor
      // 40a: l2i
      // 40b: iadd
      // 40c: ldc2_w -1310210334
      // 40f: l2i
      // 410: ldc_w -714013154
      // 413: ixor
      // 414: ixor
      // 415: ldc2_w 490768944
      // 418: l2i
      // 419: ldc_w -46080679
      // 41c: ixor
      // 41d: imul
      // 41e: ldc_w -1371976254
      // 421: i2l
      // 422: ldc_w 1677317543
      // 425: i2l
      // 426: lxor
      // 427: l2i
      // 428: iadd
      // 429: istore 6
      // 42b: goto 134
      // 42e: ldc_w 925340320
      // 431: i2l
      // 432: ldc_w -1593116321
      // 435: i2l
      // 436: lxor
      // 437: l2i
      // 438: istore 6
      // 43a: iload 6
      // 43c: ldc2_w -1418792734
      // 43f: l2i
      // 440: ldc_w 1299810863
      // 443: ixor
      // 444: invokestatic com/nnpg/aliceclient/access/b/lj.cd (II)I
      // 447: istore 6
      // 449: goto 134
      // 44c: ldc_w -413225416
      // 44f: i2l
      // 450: ldc_w 1984122072
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: ldc_w 1243500546
      // 459: i2l
      // 45a: ldc_w 59788287
      // 45d: i2l
      // 45e: lxor
      // 45f: l2i
      // 460: imul
      // 461: ldc_w -1301483487
      // 464: i2l
      // 465: ldc_w -2142235160
      // 468: i2l
      // 469: lxor
      // 46a: l2i
      // 46b: imul
      // 46c: ldc_w -1607469992
      // 46f: i2l
      // 470: ldc_w 422297217
      // 473: i2l
      // 474: lxor
      // 475: l2i
      // 476: isub
      // 477: ldc2_w 1931457348
      // 47a: l2i
      // 47b: ldc_w -1329433968
      // 47e: ixor
      // 47f: ixor
      // 480: ldc2_w -142324923
      // 483: l2i
      // 484: ldc_w -164765558
      // 487: ixor
      // 488: ixor
      // 489: istore 6
      // 48b: goto 0e8
      // 48e: ldc_w -424371855
      // 491: i2l
      // 492: ldc_w -1480668095
      // 495: i2l
      // 496: lxor
      // 497: l2i
      // 498: istore 6
      // 49a: iload 6
      // 49c: ldc_w 1125039093
      // 49f: i2l
      // 4a0: ldc_w 674307832
      // 4a3: i2l
      // 4a4: lxor
      // 4a5: l2i
      // 4a6: invokestatic com/nnpg/aliceclient/access/b/lj.ce (II)I
      // 4a9: istore 6
      // 4ab: goto 11c
      // try (34 -> 46): 500 java/lang/RuntimeException
      // try (34 -> 46): 539 null
      // try (52 -> 61): 539 null
      // try (67 -> 69): 539 null
   }

   private void S(a var1, String var2, long var3) {
      int var6 = (
            Math.max((-710191697) / 16, -160204201)
               ^ -504681615
               ^ -1304537592
         )
         - (-595195604);
      switch (var6) {
         case -771113226:
         default:
            label31: {
               try {
                  gE var5 = this.V(Y(this.X()));
                  var5.c = var2;
                  var5.h = var1.i();
                  var5.i = var1.j();
                  var5.g = var1.h();
                  var5.k = Math.max(var5.k, var3);
                  var5.e = null;
                  var5.d = null;
                  var5.j = Long.parseUnsignedLong("f11op1444vcbm", 32) ^ -1114894856166067850L;
                  this.W(var5);
               } catch (IOException | RuntimeException var7) {
                  var6 = 137967305;
                  var6 = lj.eA(var6, -641418495);
                  switch (var6) {
                     case 445207133:
                     default:
                        d.warn("Could not save the access token: {}", var7.toString());
                        var6 = -1302799517;
                        var6 = lj.ez(var6, 1010077138);
                        break label31;
                     case 445207134:
                        aC.a();
                        ct.v(
                           -7,
                           16,
                           -1,
                           0,
                           -1,
                           13,
                           12,
                           -3,
                           -8838,
                           2
                        );
                        return;
                  }
               }

               var6 = -1710789963;
               var6 = lj.ex(var6, 1669084223);
               switch (var6) {
                  case -1341202974:
                  default:
                     var6 = -1302799517;
                     var6 = lj.ey(var6, 1446959955);
                     break;
                  case -1341202973:
                     throw null;
               }
            }

            switch (var6) {
               case 388571123:
               default:
                  return;
               case 388571124:
            }
         case -771113225:
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void T() {
      int var3 = Math.max(1209406557, 1577206929) / 3 - 948734642;

      label91:
      while (true) {
         switch (var3) {
            case -422999000:
               com.nnpg.aliceclient.access.b.t.i(
                  11,
                  Double.longBitsToDouble(Long.parseUnsignedLong("hngpukrof44c", 32) ^ 5250662756549890188L),
                  10.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("baa2770ggctar", 32) ^ -760748555651091109L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("49r25ktnkojlm", 32) ^ 354735056084553398L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8iqu98on7ubca", 32) ^ 3934960002703240586L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("apa7992ihvshh", 32) ^ -6005293604881305039L),
                  (boolean)(0),
                  1
               );
               gt.k(-7);
               break label91;
            case -422998999:
            default:
               this.I = null;
               this.J = Long.parseUnsignedLong("3p7o590p6bl8e", 32) ^ 4368215971213989134L;
               var3 = (Math.max(583860508, -329122757) + (1949415622)) * (-936061445)
                  - (1736949356);
               break;
            case -422998998:
               break label91;
         }
      }

      label84: {
         label83: {
            IOException var10000;
            label82: {
               label81: {
                  gE var1;
                  label80: {
                     label79: {
                        try {
                           var1 = this.X();
                           if (var1 != null) {
                              break label79;
                           }
                        } catch (IOException | RuntimeException var6) {
                           var10000 = var6;
                           var3 = Math.max((-2045321153) * 1336729645, 601081089)
                                 + (1099910841)
                              ^ 725586681;
                           switch (var3) {
                              case 1314685251:
                              default:
                                 break label82;
                              case 1314685252:
                                 break label81;
                           }
                        }

                        var3 = 1181527207;
                        var3 = lj.j(var3, 710474702);
                        break label80;
                     }

                     var3 = 1017318202;
                     var3 = lj.i(var3, 1347217387);
                  }

                  label74:
                  while (true) {
                     switch (var3) {
                        case -84576300:
                        default:
                           label71: {
                              try {
                                 if (this.P) {
                                    break label71;
                                 }
                              } catch (IOException | RuntimeException var5) {
                                 var10000 = var5;
                                 var3 = Math.max((-2045321153) * 1336729645, 601081089)
                                       + (1099910841)
                                    ^ 725586681;
                                 switch (var3) {
                                    case 1314685251:
                                    default:
                                       break label82;
                                    case 1314685252:
                                       break label74;
                                 }
                              }

                              var3 = 374907419 - (2096407775) ^ 1670810347;
                              break;
                           }

                           var3 = 1017318202;
                           var3 = lj.k(var3, -436675268);
                           break;
                        case -84576299:
                           try {
                              gE var2 = this.V(Y(var1));
                              var2.c = null;
                              var2.d = null;
                              var2.e = null;
                              var2.h = Long.parseUnsignedLong("9qbvgvatuq34e", 32) ^ -7120207526164099954L;
                              var2.i = Long.parseUnsignedLong("a77riq5h60be0", 32) ^ -6656475480606102080L;
                              var2.j = Long.parseUnsignedLong("4sb53kbon0hp0", 32) ^ 5633057154164344608L;
                              var2.g = null;
                              this.W(var2);
                              break label83;
                           } catch (IOException | RuntimeException var4) {
                              var10000 = var4;
                              var3 = Math.max((-2045321153) * 1336729645, 601081089)
                                    + (1099910841)
                                 ^ 725586681;
                              switch (var3) {
                                 case 1314685251:
                                 default:
                                    break label82;
                                 case 1314685252:
                                    break label74;
                              }
                           }
                        case -84576298:
                           return;
                        case -84576297:
                           return;
                     }
                  }
               }

               hv.b(1);
            }

            IOException var7 = var10000;
            d.warn("Could not clear the access token: {}", var7.toString());
            var3 = (154713205) + 272398846 + (-1473961165) + 1088082279;
            break label84;
         }

         var3 = -14432890;
         var3 = lj.l(var3, -2051275773);
         switch (var3) {
            case -1353242830:
               throw null;
            case -1353242829:
            default:
               var3 = (154713205) + 272398846 + (-1473961165) + 1088082279;
         }
      }

      while (true) {
         switch (var3) {
            case 41233164:
               nu.c(
                  10,
                  1000,
                  -1,
                  -1,
                  13,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("2mc56oka3mga4", 32) ^ 7715975426970698052L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1h2k1nernsf62", 32) ^ 6380054465361099970L)
               );
               iD.k(
                  (boolean)(1),
                  31,
                  3,
                  5,
                  64,
                  2,
                  1,
                  2,
                  0,
                  -1,
                  -5519
               );
               var3 = -1579045394;
               var3 = lj.h(var3, -1031242718);
               break;
            case 41233165:
            default:
               return;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void U() {
      int var4 = 175979837;
      var4 = lj.ai(var4, 297505422);
      qM var1;
      switch (var4) {
         case -2097365887:
         default:
            var1 = this.l.installationKey();
            if (var1 != null) {
               var4 = 1501830666;
               var4 = lj.ac(var4, 831706295);
            } else {
               var4 = (((-1806830514) / (14) ^ 1114503401) + (-14513610))
                     * 578912835
                  - 1658379044;
            }
            break;
         case -2097365886:
            return;
      }

      while (true) {
         switch (var4) {
            case -396835959:
            default:
               if (this.k.a().d().equals(var1.d())) {
                  var4 = -1806830514;
                  var4 = lj.ad(var4, -401785393);
               } else {
                  var4 = Math.max(1320567420, -1895390297)
                     + (-1366746541)
                     + -350656837;
               }
               break;
            case -396835958:
               d.warn("The installation key was rotated by the challenge flow");
               this.k.b(var1);
               this.P = (boolean)(1);
               this.I = null;
               this.J = Long.parseUnsignedLong("94rnblvkivqfl", 32) ^ -7895113955969865227L;
               var4 = (461590015) * 1709710707 * -888628593 / 5
                  ^ -852146867
                  ^ -726500608;
               break;
            case -396835957:
               return;
            case -396835955:
               ol.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3feotqsahe87i", 32) ^ -8625767851689041678L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cspv6ll87m99q", 32) ^ -1038107557031631558L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("488d3qgqjuqu9", 32) ^ -8918917455208813623L),
                  1,
                  2,
                  9
               );
            case -396835956:
               label84: {
                  IOException var10000;
                  label69: {
                     gE var2;
                     gE var3;
                     label68: {
                        label67: {
                           try {
                              var2 = this.X();
                              var3 = new gE();
                              if (var2 == null) {
                                 break label67;
                              }
                           } catch (IOException | RuntimeException var7) {
                              var10000 = var7;
                              var4 = 1583277763 - (-1729775477) ^ 28337280;
                              break label69;
                           }

                           var4 = 1138103228;
                           var4 = lj.af(var4, 283833671);
                           break label68;
                        }

                        var4 = -2061389245;
                        var4 = lj.ae(var4, -1293782456);
                     }

                     label61:
                     while (true) {
                        switch (var4) {
                           case -2022194605:
                              var4 = Math.max(Math.max(1157278074, -777497336), 1075041521)
                                    / 8
                                 + -1830558154;
                              break label84;
                           case -2022194603:
                           default:
                              try {
                                 var3.k = var2.k;
                              } catch (IOException | RuntimeException var6) {
                                 var10000 = var6;
                                 var4 = 1583277763 - (-1729775477) ^ 28337280;
                                 break label61;
                              }

                              var4 = (-2061389245 * -1085368501 ^ -191338037)
                                    / 2
                                    * -1005004323
                                 - (-950491667);
                              break;
                           case -2022194602:
                              bX.u(2, 0, 100);
                              tj.t(
                                 true,
                                 1,
                                 0,
                                 1,
                                 0,
                                 (boolean)(1),
                                 (boolean)(0)
                              );
                           case -2022194604:
                              try {
                                 this.W(this.V(var3));
                              } catch (IOException | RuntimeException var5) {
                                 var10000 = var5;
                                 var4 = 1583277763 - (-1729775477) ^ 28337280;
                                 break label61;
                              }

                              var4 = 1255627359;
                              var4 = lj.ag(var4, 974222711);
                        }
                     }
                  }

                  label51:
                  while (true) {
                     switch (var4) {
                        case -993441097:
                           lo.c(0);
                           NoRenderBridge.module();
                           var4 = (1571022831) + (1595736994) - -2057379390;
                           break;
                        case -993441096:
                        default:
                           IOException var8 = var10000;
                           d.warn("Could not save the rotated installation key: {}", var8.toString());
                           var4 = 1157278074;
                           var4 = lj.ah(var4, -478060882);
                           break label51;
                     }
                  }
               }

               switch (var4) {
                  case -1685898395:
                  default:
                     return;
                  case -1685898394:
                     return;
               }
         }
      }
   }

   private gE V(gE var1) {
      int var3 = (Math.max((-1542291283) + -1620968336, 1109290451) + 2107543398)
            * -1340691169
         - 1313032943;

      while (true) {
         switch (var3) {
            case 365019118:
            default:
               if (this.P) {
                  var3 = 1900604011;
                  var3 = lj.aL(var3, 220309474);
               } else {
                  var3 = Math.max(496970062, 222692390) - (823310049) + 691359106;
               }
               break;
            case 365019119:
               return var1;
            case 365019120:
               throw null;
            case 365019121:
               qM var2 = this.k.a();
               var1.a = var2.e();
               var1.b = var2.d();
               var3 = 496970062;
               var3 = lj.aM(var3, -728589425);
         }
      }
   }

   private void W(gE var1) throws IOException {
      this.j.save(var1);
      this.H = var1;
      this.P = (boolean)(0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private gE X() {
      int var2 = ((-728064461) * 1264033049 * (1435544075) ^ 696502464)
         + -1362931410
         + (1829838450);
      switch (var2) {
         case 1157550760:
            com.nnpg.aliceclient.access.b.G.f(0);
         case 1157550761:
      }

      label59: {
         IOException var10000;
         label58: {
            gE var1;
            label57: {
               label56: {
                  try {
                     var1 = this.j.load().orElse(null);
                     if (var1 == null) {
                        break label56;
                     }
                  } catch (IOException | RuntimeException var4) {
                     var10000 = var4;
                     var2 = Math.max(-201851751 / (13), 409132156)
                        - -2043659845
                        - (-1928306819);
                     break label58;
                  }

                  var2 = Math.max(Math.max(1002421647, -46527323), -402599867)
                     - (1099870923);
                  break label57;
               }

               var2 = ((-1807093036 ^ -1525351520 ^ 383517975) + 1782947705)
                     / 4
                  ^ 507551794;
            }

            switch (var2) {
               case -97449276:
               default:
                  try {
                     var12 = var1;
                  } catch (IOException | RuntimeException var3) {
                     var10000 = var3;
                     var2 = Math.max(-201851751 / (13), 409132156)
                        - -2043659845
                        - (-1928306819);
                     break;
                  }

                  var2 = -1317155119 - 901234184 ^ 2101474546;

                  while (true) {
                     switch (var2) {
                        case 109569082:
                           com.nnpg.aliceclient.access.b.J.s(
                              -1, 1, 31, 2
                           );
                           var2 = -1452590540 - (1568399234);
                           break;
                        case 109569083:
                        default:
                           return var12;
                     }
                  }
               case -97449275:
                  var2 = (-1611322565) / 10 + (-1884387347);
                  break label59;
               case -97449274:
                  com.nnpg.aliceclient.access.b.v.a();
                  BuildInventoryBridge.hookInstalled();
                  return null;
            }
         }

         label50:
         while (true) {
            switch (var2) {
               case 86131523:
                  gM.f(5, 1);
                  dP.u(
                     Double.longBitsToDouble(Long.parseUnsignedLong("1iuk9j320bhte", 32) ^ -2784199180405061714L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("1q6qmv85i8qfa", 32) ^ 6709051701827234282L)
                  );
                  var2 = 2021735698;
                  var2 = lj.dx(var2, 399323008);
                  break;
               case 86131524:
               default:
                  IOException var5 = var10000;
                  d.debug("Store reload failed: {}", var5.toString());
                  var2 = -1611322565;
                  var2 = lj.dy(var2, 927993393);
                  break label50;
            }
         }
      }

      switch (var2) {
         case -2045519604:
            throw null;
         case -2045519603:
         default:
            return this.H;
      }
   }

   private static gE Y(gE var0) {
      int var2 = -997293848;
      var2 = lj.ep(var2, 955382721);
      switch (var2) {
         case 1519517087:
         default:
            gE var1 = new gE();
            if (var0 == null) {
               var2 = -385833011;
               var2 = lj.eo(var2, -1936520087);
            } else {
               var2 = (272820340 * (-2140681195) ^ -437651611)
                  - 994731922
                  - (-138606134);
            }

            switch (var2) {
               case -1786444411:
                  var1.a = var0.a;
                  var1.b = var0.b;
                  var1.c = var0.c;
                  var1.d = var0.d;
                  var1.e = var0.e;
                  var1.f = var0.f;
                  var1.g = var0.g;
                  var1.h = var0.h;
                  var1.i = var0.i;
                  var1.j = var0.j;
                  var1.k = var0.k;
                  return var1;
               case -1786444410:
                  ey.c(1, -1, Float.intBitsToFloat(-1082130432));
                  return null;
               case -1786444409:
               default:
                  return var1;
            }
         case 1519517088:
            as.t(
               (boolean)((int)515123769L ^ true),
               Long.parseUnsignedLong("65qv0ehmjg3cf", 32) ^ 7128037625897160077L,
               Long.parseUnsignedLong("4us028ec0c5om", 32) ^ -5724077615724500759L,
               4
            );
            com.nnpg.aliceclient.access.b.J.z(
               64,
               0,
               9,
               2,
               -1
            );
            return null;
      }
   }

   private boolean Z(ub var1, String var2) {
      int var4 = Math.max(777789078, 651506675) ^ 1166395120;
      ub var3;
      switch (var4) {
         case 1809438822:
         default:
            var3 = this.x;
            if (var3 == ub.k) {
               var4 = (
                     Math.max(1549798029, 524159214) + 1216753940
                        ^ 1280034056
                        ^ -333903682
                  )
                  - -1000572288;
            } else {
               var4 = Math.max(
                     (-522625559) + (1945694950) + -1976258724, 988027154
                  )
                  - (-91513480);
            }
            break;
         case 1809438823:
            qk.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("8u2gi2g8ds0ar", 32) ^ -8139673499127119525L),
               Double.longBitsToDouble(Long.parseUnsignedLong("an44ftc01jvbh", 32) ^ -1462385739506778767L),
               Double.longBitsToDouble(Long.parseUnsignedLong("70d5u9do533l0", 32) ^ 3463477344664129184L)
            );
            return (boolean)(0);
      }

      label73:
      while (true) {
         String var20;
         Logger var10000;
         Object[] var10002;
         int var10004;
         switch (var4) {
            case 1079540627:
               if (var3 != var1) {
                  var4 = -547755740;
                  var4 = lj.eY(var4, 1254485943);
               } else {
                  var4 = -1215890213
                        / (6)
                        * -1683506977
                        / (3)
                     ^ -1442607581;
               }
               continue;
            case 1079540628:
               ev.f(
                  (boolean)((int)973976589L ^ true),
                  -1,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("f5g3l139ogt3o", 32) ^ -954634440233421704L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("c3kq3v0scgg94", 32) ^ -9091848489347301084L),
                  2
               );
               gM.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("v2du8vpvvkpi", 32) ^ 3493032202248114994L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a1eqol8p6lgo5", 32) ^ -2253109700555259131L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7pp8ho08cu0m4", 32) ^ 4387932928555811524L),
                  1
               );
               return (boolean)((int)2071254106L ^ true);
            case 1079540629:
               return (boolean)((int)382138259L ^ true);
            case 1079540630:
               this.z = null;
               this.A = null;
               var4 = 2093369053;
               var4 = lj.eX(var4, 1648798454);
               continue;
            case 1079540631:
            default:
               if (var1 != ub.k) {
                  var4 = -1287734512 / (5) + (1337087531);
               } else {
                  var4 = -522625559;
                  var4 = lj.eT(var4, -1163527644);
               }
               continue;
            case 1079540632:
               return (boolean)(1);
            case 1079540633:
               var10000 = d;
               var20 = "Access state {} -> {}{}";
               var10002 = new Object[3];
               var10002[0] = var3;
               var10002[1] = var1;
               var10004 = 2;
               if (var2 == null) {
                  var4 = -601368883;
                  var4 = lj.eZ(var4, -638549887);
               } else {
                  var4 = Math.max(-1958240104 ^ -998129871, -1644341312)
                     + (1111278786)
                     - -794380767;
               }
               break;
            case 1079540634:
               this.x = var1;
               if (var2 == null) {
                  var4 = -1688863112;
                  var4 = lj.eV(var4, 226831648);
               } else {
                  var4 = 948796895;
                  var4 = lj.eU(var4, 738045255);
               }

               switch (var4) {
                  case 1709792771:
                     var20 = var2;
                     var4 = -1076561299;
                     var4 = lj.eW(var4, 2009564621);
                     break;
                  case 1709792772:
                  default:
                     var20 = "";
                     var4 = -1076561299 * -2111242407 * 260575359 / 3
                        ^ 1594994701;
                     break;
                  case 1709792773:
                     throw null;
               }

               switch (var4) {
                  case -1247298941:
                     throw null;
                  case -1247298940:
                  default:
                     this.y = var20;
                     if (var1 != ub.e) {
                        var4 = (
                                 Math.max(816285216 * (-1615130311), 1566918118)
                                    - (-1395403151)
                              )
                              * (-1094603823)
                           + (385111569);
                     } else {
                        var4 = Math.max(
                              ((2093369053) * -434030181 + -46159519)
                                 / (9),
                              244297432
                           )
                           ^ 1322767691;
                     }
                     continue;
               }
         }

         String var10005;
         label70:
         while (true) {
            switch (var4) {
               case -1050923446:
                  var10005 = " (" + var2 + ")";
                  var4 = 530442715;
                  var4 = lj.fb(var4, -684870803);
                  break label70;
               case -1050923445:
               default:
                  var10005 = "";
                  var4 = 530442715;
                  var4 = lj.fa(var4, 1136419501);
                  break label70;
               case -1050923444:
                  kD.a();
                  var4 = 1919232622;
                  var4 = lj.eS(var4, -1199191260);
            }
         }

         while (true) {
            switch (var4) {
               case -1696707799:
                  sZ.L();
                  dq.p(
                     2,
                     1,
                     1,
                     -1,
                     0,
                     -1,
                     0
                  );
                  var4 = Math.max(
                           Math.max(-801803263 ^ -1215369324, 1745716356),
                           -1004002897
                        )
                        - (-2103502456)
                     ^ 2136916294;
                  break;
               case -1696707798:
               default:
                  var10002[var10004] = var10005;
                  var10000.info(var20, var10002);
                  var4 = -1215890213
                        / 6
                        * -1683506977
                        / 3
                     ^ -1442607581;
                  continue label73;
            }
         }
      }
   }

   private long aa() {
      int var3 = (1423834081 / (2) ^ -366956161)
         - (1183578896)
         - (-2075977980);

      long var10000;
      label20:
      while (true) {
         switch (var3) {
            case -176211336:
               var10000 = this.H.k;
               var3 = -1519095535 * 1236666359
                     - -1899156341
                     + (1013955762)
                     + (-1538860527)
                  ^ 1716701057;
               break label20;
            case -176211335:
               jV.l(
                  (boolean)(0),
                  (boolean)(0),
                  0,
                  2,
                  256,
                  (boolean)(1),
                  2,
                  0,
                  1
               );
               DamageUtils.model();
               var3 = -967981628;
               var3 = lj.cm(var3, 889703898);
               break;
            case -176211334:
               var10000 = Long.parseUnsignedLong("58e8u3ns92f56", 32) ^ 6068915086931606694L;
               var3 = -1519095535;
               var3 = lj.cn(var3, -678086996);
               break label20;
            case -176211333:
            default:
               if (this.H != null) {
                  var3 = (((1341174505) - (-1708240729)) * -1100809113 ^ 1712017006)
                        / (7)
                     + -457171733;
               } else {
                  var3 = Math.max(834230036, 428522244) * -890715699
                     - (1219597450);
               }
         }
      }

      switch (var3) {
         case 960315167:
            bX.A(Long.parseUnsignedLong("a5stm84r0kr8v", 32) ^ -6704815029028754147L, Long.parseUnsignedLong("8k0lemuemdsof", 32) ^ 8502041042879057136L);
         case 960315166:
         default:
            long var1 = var10000;
            return Math.max(this.v.getAsLong(), var1);
      }
   }

   private void ab(Runnable var1) {
      int var3 = (-1261409708) * (1692252941) ^ -1405894471;

      while (true) {
         switch (var3) {
            case -1426652419:
            default:
               try {
                  this.w.execute(this.ac(var1));
               } catch (RejectedExecutionException var4) {
                  var3 = 1726665708 / 13
                     + 1145420253
                     + 969332419;
                  switch (var3) {
                     case -2047394186:
                        ai.t(
                           -2,
                           -1,
                           2,
                           2,
                           -1,
                           -15290,
                           2
                        );
                        ar.c(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(-1050673152),
                           Float.intBitsToFloat(-1063256064),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dcj0trteuf29h", 32) ^ 7618997514794404145L),
                           (boolean)((int)1725364039L ^ true),
                           (boolean)(1)
                        );
                     case -2047394185:
                  }

                  d.debug("Access task dropped: executor stopped");
                  var3 = Math.max(
                        Math.max(
                           -1241434954 / (16), -10787177
                        ),
                        1952200393
                     )
                     - -916114486;
                  break;
               }

               var3 = Math.max(43633077, 1730197689) + (-986224938) ^ -2035344015;
               break;
            case -1426652418:
               var3 = Math.max(
                     Math.max(-1241434954 / 16, -10787177),
                     1952200393
                  )
                  - -916114486;
               break;
            case -1426652417:
               return;
            case -1426652416:
               return;
         }
      }
   }

   private Runnable ac(Runnable var1) {
      return () -> {
         try {
            var1.run();
         } catch (Throwable var3) {
            this.ad(var3);
         }
      };
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void ad(Throwable var1) {
      int var3 = (-993164638 + (440791062)) / (14) + (-708016693)
         ^ -45251089
         ^ -136617372;

      while (true) {
         label65:
         while (true) {
            switch (var3) {
               case -639329218:
                  try {
                     this.N();
                     this.Z(ub.j, "internal_error");
                     this.Q += 1;
                     this.F(this.H(this.Q));
                  } catch (Throwable var6) {
                     var3 = Math.max(
                           (-141701230 - 149260277 ^ 953265357) / (2),
                           1230981904
                        )
                        ^ -1774000307;
                     switch (var3) {
                        case -551703459:
                        default:
                           break label65;
                        case -551703458:
                           return;
                     }
                  }

                  var3 = 206192550;
                  var3 = lj.em(var3, -1563732402);
                  break;
               case -639329217:
               default:
                  d.error("Access coordinator error, failing closed: {}", var1.toString());
                  var3 = 1904387607;
                  var3 = lj.ek(var3, 1843448939);
                  break;
               case -639329216:
                  return;
               case -639329215:
                  var3 = 385733553;
                  var3 = lj.en(var3, -657481067);
                  break;
               case -639329214:
                  label56: {
                     try {
                        if (!this.B) {
                           break label56;
                        }
                     } catch (Throwable var5) {
                        var3 = Math.max(
                              (-141701230 - 149260277 ^ 953265357) / (2),
                              1230981904
                           )
                           ^ -1774000307;
                        switch (var3) {
                           case -551703459:
                           default:
                              break label65;
                           case -551703458:
                              return;
                        }
                     }

                     var3 = Math.max(532013954 - -2019238624, 2057455863)
                        ^ 661520549
                        ^ -2077699054;
                     break;
                  }

                  var3 = 190752662;
                  var3 = lj.el(var3, 1487909388);
                  break;
               case -639329213:
                  label50: {
                     try {
                        this.o.b();
                        ae(dj::e);
                        if (this.x == ub.k) {
                           break label50;
                        }
                     } catch (Throwable var4) {
                        var3 = Math.max(
                              (-141701230 - 149260277 ^ 953265357) / (2),
                              1230981904
                           )
                           ^ -1774000307;
                        switch (var3) {
                           case -551703459:
                           default:
                              break label65;
                           case -551703458:
                              return;
                        }
                     }

                     var3 = (1378002171)
                           - -1477007478
                           - (648182091)
                           + 391071919
                           - -1095398345
                        ^ 96984284;
                     break;
                  }

                  var3 = Math.max((532013954) - (-2019238624), 2057455863)
                     ^ 661520549
                     ^ -2077699054;
                  break;
               case -639329212:
                  vl.k(
                     Float.intBitsToFloat(-1082130432),
                     Float.intBitsToFloat(1065353216),
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(1092616192)
                  );
                  return;
               case -639329211:
                  return;
            }
         }

         var3 = Math.max(
               (385733553) * (-832979233) / (11) / (3),
               -1166205103
            )
            ^ -628218845;
      }
   }

   private static void ae(Runnable var0) {
      int var2 = (((-1651333331) - -719400397) / (16) ^ 1586445085)
         + -1486178425;

      while (true) {
         switch (var2) {
            case 1232256466:
               uw.h(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(-1082130432));
               tV.a();
               var2 = Math.max((-679207553) * 1518504209, -826134189)
                     / 15
                     * (1805009631)
                  ^ 35741374;
               break;
            case 1232256467:
               return;
            case 1232256468:
            default:
               try {
                  var0.run();
               } catch (Throwable var3) {
                  var2 = (-187944012 ^ -1126195109 ^ 1764308016)
                     + -521294825
                     - -432130883;
                  switch (var2) {
                     case 468328249:
                     default:
                        break;
                     case 468328250:
                        bX.w(Long.parseUnsignedLong("928naonjdm4ik", 32) ^ -7988564653299265092L, 1, -1);
                  }

                  d.warn("Ignored failure while closing access: {}", var3.toString());
                  var2 = -777369047 * (1032414339) * (1504343677) + (-812092604);
                  break;
               }

               var2 = -1631672897;
               var2 = lj.bW(var2, -264909860);
               break;
            case 1232256469:
               var2 = -777369047;
               var2 = lj.bX(var2, -2127464499);
         }
      }
   }

   private static void af(ScheduledFuture<?> var0) {
      int var1 = Math.max(1819223488 + 586123071, 715503958)
         + (2132563238);

      while (true) {
         switch (var1) {
            case -1446900101:
               ai.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("cbdh7ef1vkcjq", 32) ^ 8815276698787000954L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("el5a5v2el14bv", 32) ^ 6153401399965159807L),
                  1000,
                  16,
                  -5,
                  2,
                  -1,
                  2
               );
               var1 = (-996232402) - -687980344 ^ -554185949;
               break;
            case -1446900100:
            default:
               if (var0 != null) {
                  var1 = (((1025472440) - -1324191590) * 1557017569 ^ -286564261)
                     + (-858213511);
               } else {
                  var1 = (1873915253)
                     - 1671364669
                     + 493358621
                     - (-1814382477)
                     + 337775515;
               }
               break;
            case -1446900099:
               return;
            case -1446900098:
               var0.cancel((boolean)((int)-511049323L ^ true));
               var1 = 1873915253;
               var1 = lj.ej(var1, 8043807);
         }
      }
   }

   private static boolean ag(String var0) {
      int var1 = 671583452;
      var1 = lj.dS(var1, -6320236);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 1618775030:
            default:
               if (var0 != null) {
                  var1 = 2282795 / (3)
                     - 921230766
                     - -537537815
                     - -2001707053;
               } else {
                  var1 = -591332985;
                  var1 = lj.dP(var1, 2008303887);
               }
               break;
            case 1618775032:
               var10000 = 1;
               var1 = 422829308;
               var1 = lj.dR(var1, 1168237681);
               break label25;
            case 1618775033:
               if (var0.isBlank()) {
                  var1 = -591332985;
                  var1 = lj.dQ(var1, 1022384261);
               } else {
                  var1 = -1056831049 / 12 - (-1706844285);
               }
               break;
            case 1618775034:
               GrimCombatCoordinator.serverYaw();
            case 1618775031:
               var10000 = 0;
               var1 = -151329597 - (-195258090);
               break label25;
         }
      }

      switch (var1) {
         case 43928492:
            uJ.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("5sp9vnb1t4f5v", 32) ^ 6801912883594804415L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b8e9omjsafhat", 32) ^ -5460270723293002403L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1amn2a5shunfg", 32) ^ -6144349902041293328L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cfo7m2qeu2p5u", 32) ^ -571686575677545282L)
            );
            iQ.j(-1, -1);
         case 43928493:
         default:
            return (boolean)var10000;
      }
   }

   private static String ah(String var0) {
      int var1 = -1891095623;
      var1 = lj.ef(var1, -889560550);

      while (true) {
         String var10000;
         switch (var1) {
            case 1500813070:
               var10000 = var0.substring(0, 80);
               var1 = 1609474375;
               var1 = lj.ee(var1, -1956884029);
               break;
            case 1500813071:
            default:
               if (var0 != null) {
                  var1 = -122644819;
                  var1 = lj.ea(var1, -726767289);
               } else {
                  var1 = Math.max(18428784, 218804194) + (1282008882);
               }
               continue;
            case 1500813072:
               if (var0.isEmpty()) {
                  var1 = Math.max(18428784, 218804194) + 1282008882;
               } else {
                  var1 = 557928282;
                  var1 = lj.eb(var1, 1818146972);
               }
               continue;
            case 1500813073:
               var10000 = var0;
               var1 = (Math.max(1609474375, -243631615) - (144105247))
                     / 3
                  ^ 50793358
                  ^ -173321582;
               break;
            case 1500813074:
               oX.n(
                  -2,
                  100,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ubpqofcl41dg", 32) ^ -5701773990388693584L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5shgkffku8puk", 32) ^ 2189334891293075412L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9uf53khe4vr9", 32) ^ -8427953314345091223L),
                  0
               );
               var1 = 958056054;
               var1 = lj.dZ(var1, -1288859893);
               continue;
            case 1500813075:
               if (var0.length() > 80) {
                  var1 = -234322242;
                  var1 = lj.ed(var1, -1969414194);
               } else {
                  var1 = -1888157492;
                  var1 = lj.ec(var1, 209148612);
               }
               continue;
            case 1500813076:
               return "unknown";
         }

         switch (var1) {
            case -340715100:
            default:
               return var10000;
            case -340715099:
               return "value";
         }
      }
   }

   static {
      String[] var10000 = new String[3];
      _u("Լߎ֬ۜЅ\u0603ܯ؋߶Ԍކխѩ߲ьޱޚފ\u07b4݈ܒ٦ۏ֎ьۨՇՅվڱڋߒӜӤڡݡݱՈ݉ۋުݚҐ׳ޯ܁ضڧߥډѰؘәޫݏ܅ЈӉߴ", var10000, 0, 3, -461347937);
      _s = var10000;
      a = _s[0];
      b = _s[1];
      c = _s[2];
}

}
