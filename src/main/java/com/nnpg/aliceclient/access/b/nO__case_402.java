package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.access.payload.PayloadEntrypoint;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.NameProtectionBridge;
import java.io.IOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public final class nO {
   private static final Logger a = System.getLogger("ALICE Access/Payload");
   private final rD b;
   private final Supplier<qM> c;
   private final String d;
   private final ClassLoader e;
   private final LongSupplier f;
   private final AtomicReference<rk> g = new AtomicReference<>();
   private final Object h = new Object();
   private long i;
   private volatile boolean j;
public nO(rD var1, Supplier<qM> var2, String var3, ClassLoader var4) {
      this(var1, var2, var3, var4, () -> Instant.now().getEpochSecond());
   }

   public nO(rD var1, Supplier<qM> var2, String var3, ClassLoader var4, LongSupplier var5) {
      this.b = Objects.requireNonNull(var1, "api");
      this.c = Objects.requireNonNull(var2, "installationKey");
      this.d = Objects.requireNonNull(var3, "machineFingerprint");
      this.e = Objects.requireNonNull(var4, "parent");
      this.f = Objects.requireNonNull(var5, "wallClockSeconds");
   }

   public uX a(String var1, String var2, String var3, String var4, List<String> var5, String var6, long var7) throws lS, GeneralSecurityException, IOException {
      return this.b(var1, var2, var3, var4, var5, var6, var7, null, Long.parseUnsignedLong("b3gj34d6bg5f2", 32) ^ -5637834780252301854L);
   }

   private uX b(String param1, String param2, String param3, String param4, List<String> param5, String param6, long param7, ga param9, long param10) throws lS, GeneralSecurityException, IOException {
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
      // 000: ldc -63021677
      // 002: i2l
      // 003: ldc 212744871
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: istore 31
      // 00a: iload 31
      // 00c: ldc2_w -1120298153
      // 00f: l2i
      // 010: ldc 867307969
      // 012: ixor
      // 013: invokestatic com/nnpg/aliceclient/access/b/iJ.ai (II)I
      // 016: istore 31
      // 018: goto 2f7
      // 01b: aload 1
      // 01c: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 01f: bipush 80
      // 021: aaload
      // 022: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 025: pop
      // 026: aload 2
      // 027: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 02a: bipush 79
      // 02c: aaload
      // 02d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 030: pop
      // 031: aload 3
      // 032: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 035: bipush 82
      // 037: aaload
      // 038: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 03b: pop
      // 03c: aload 4
      // 03e: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 041: bipush 85
      // 043: aaload
      // 044: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 047: pop
      // 048: aload 5
      // 04a: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 04d: bipush 87
      // 04f: aaload
      // 050: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 053: pop
      // 054: aload 0
      // 055: getfield com/nnpg/aliceclient/access/b/nO.c Ljava/util/function/Supplier;
      // 058: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 05d: checkcast com/nnpg/aliceclient/access/b/qM
      // 060: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 063: bipush 7
      // 065: aaload
      // 066: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 069: checkcast com/nnpg/aliceclient/access/b/qM
      // 06c: astore 12
      // 06e: aload 0
      // 06f: aload 12
      // 071: aload 1
      // 072: aload 2
      // 073: aload 3
      // 074: invokevirtual com/nnpg/aliceclient/access/b/nO.c (Lcom/nnpg/aliceclient/access/b/qM;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 077: astore 13
      // 079: invokestatic com/nnpg/aliceclient/access/b/nA.b ()Ljava/security/KeyPair;
      // 07c: astore 14
      // 07e: aload 14
      // 080: invokevirtual java/security/KeyPair.getPublic ()Ljava/security/PublicKey;
      // 083: invokeinterface java/security/PublicKey.getEncoded ()[B 1
      // 088: astore 15
      // 08a: aload 15
      // 08c: invokestatic com/nnpg/aliceclient/access/b/nA.o ([B)Ljava/lang/String;
      // 08f: astore 16
      // 091: aload 15
      // 093: invokestatic com/nnpg/aliceclient/access/b/nA.m ([B)Ljava/lang/String;
      // 096: astore 17
      // 098: aload 0
      // 099: getfield com/nnpg/aliceclient/access/b/nO.f Ljava/util/function/LongSupplier;
      // 09c: invokeinterface java/util/function/LongSupplier.getAsLong ()J 1
      // 0a1: invokestatic java/lang/Long.toString (J)Ljava/lang/String;
      // 0a4: astore 18
      // 0a6: aload 1
      // 0a7: aload 18
      // 0a9: aload 13
      // 0ab: aload 3
      // 0ac: aload 17
      // 0ae: aload 2
      // 0af: aload 0
      // 0b0: getfield com/nnpg/aliceclient/access/b/nO.d Ljava/lang/String;
      // 0b3: invokestatic com/nnpg/aliceclient/access/b/rD.G (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 0b6: astore 19
      // 0b8: new com/nnpg/aliceclient/access/b/lQ
      // 0bb: dup
      // 0bc: invokespecial com/nnpg/aliceclient/access/b/lQ.<init> ()V
      // 0bf: astore 20
      // 0c1: aload 20
      // 0c3: aload 3
      // 0c4: putfield com/nnpg/aliceclient/access/b/lQ.a Ljava/lang/String;
      // 0c7: aload 20
      // 0c9: aload 13
      // 0cb: putfield com/nnpg/aliceclient/access/b/lQ.b Ljava/lang/String;
      // 0ce: aload 20
      // 0d0: aload 16
      // 0d2: putfield com/nnpg/aliceclient/access/b/lQ.c Ljava/lang/String;
      // 0d5: aload 20
      // 0d7: aload 18
      // 0d9: putfield com/nnpg/aliceclient/access/b/lQ.d Ljava/lang/String;
      // 0dc: aload 20
      // 0de: aload 0
      // 0df: getfield com/nnpg/aliceclient/access/b/nO.d Ljava/lang/String;
      // 0e2: putfield com/nnpg/aliceclient/access/b/lQ.e Ljava/lang/String;
      // 0e5: aload 20
      // 0e7: aload 12
      // 0e9: aload 19
      // 0eb: invokevirtual com/nnpg/aliceclient/access/b/qM.h (Ljava/lang/String;)Ljava/lang/String;
      // 0ee: putfield com/nnpg/aliceclient/access/b/lQ.f Ljava/lang/String;
      // 0f1: invokestatic com/nnpg/aliceclient/access/b/gi.noop ()Lcom/nnpg/aliceclient/access/b/gi;
      // 0f4: astore 21
      // 0f6: aload 9
      // 0f8: ifnull 459
      // 0fb: goto 496
      // 0fe: aload 9
      // 100: lload 10
      // 102: invokevirtual com/nnpg/aliceclient/access/b/ga.l (J)Lcom/nnpg/aliceclient/access/b/gi;
      // 105: astore 21
      // 107: goto 4b6
      // 10a: goto 4ed
      // 10d: astore 22
      // 10f: getstatic com/nnpg/aliceclient/access/b/nO.a Ljava/lang/System$Logger;
      // 112: getstatic java/lang/System$Logger$Level.WARNING Ljava/lang/System$Logger$Level;
      // 115: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 118: bipush 83
      // 11a: aaload
      // 11b: invokeinterface java/lang/System$Logger.log (Ljava/lang/System$Logger$Level;Ljava/lang/String;)V 3
      // 120: goto 50b
      // 123: aload 0
      // 124: getfield com/nnpg/aliceclient/access/b/nO.b Lcom/nnpg/aliceclient/access/b/rD;
      // 127: aload 1
      // 128: aload 2
      // 129: aload 20
      // 12b: aload 21
      // 12d: invokevirtual com/nnpg/aliceclient/access/b/rD.l (Ljava/lang/String;Ljava/lang/String;Lcom/nnpg/aliceclient/access/b/lQ;Lcom/nnpg/aliceclient/access/b/gi;)[B
      // 130: astore 22
      // 132: aload 9
      // 134: lload 10
      // 136: getstatic com/nnpg/aliceclient/access/b/bI.e Lcom/nnpg/aliceclient/access/b/bI;
      // 139: invokestatic com/nnpg/aliceclient/access/b/nO.h (Lcom/nnpg/aliceclient/access/b/ga;JLcom/nnpg/aliceclient/access/b/bI;)V
      // 13c: aload 14
      // 13e: invokevirtual java/security/KeyPair.getPrivate ()Ljava/security/PrivateKey;
      // 141: astore 23
      // 143: aload 22
      // 145: aload 23
      // 147: aload 13
      // 149: aload 3
      // 14a: invokestatic com/nnpg/aliceclient/access/b/nA.g ([BLjava/security/PrivateKey;Ljava/lang/String;Ljava/lang/String;)[B
      // 14d: astore 24
      // 14f: aconst_null
      // 150: astore 25
      // 152: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 155: bipush 88
      // 157: aaload
      // 158: bipush 32
      // 15a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 15d: ldc2_w -4832613150727348723
      // 160: lxor
      // 161: lstore 26
      // 163: goto 529
      // 166: aload 24
      // 168: arraylength
      // 169: ldc_w 395865312
      // 16c: i2l
      // 16d: ldc_w 395865320
      // 170: i2l
      // 171: lxor
      // 172: l2i
      // 173: if_icmpge 547
      // 176: goto 58d
      // 179: nop
      // 17a: ldc2_w 203927162
      // 17d: l2i
      // 17e: ldc_w 203927070
      // 181: ixor
      // 182: ldc_w -2039407105
      // 185: i2l
      // 186: ldc_w -2039407106
      // 189: i2l
      // 18a: lxor
      // 18b: l2i
      // 18c: ldc2_w -1391039009
      // 18f: l2i
      // 190: ldc_w 1391039008
      // 193: ixor
      // 194: ldc2_w 1775253541
      // 197: l2i
      // 198: ldc_w -1775253542
      // 19b: ixor
      // 19c: ldc2_w -1649760675
      // 19f: l2i
      // 1a0: ldc_w -1649760419
      // 1a3: ixor
      // 1a4: ldc2_w 1984313702
      // 1a7: l2i
      // 1a8: ldc_w 1984313702
      // 1ab: ixor
      // 1ac: ldc_w -649324263
      // 1af: i2l
      // 1b0: ldc_w -649324058
      // 1b3: i2l
      // 1b4: lxor
      // 1b5: l2i
      // 1b6: ldc2_w 1638877789
      // 1b9: l2i
      // 1ba: ldc_w 1638877791
      // 1bd: ixor
      // 1be: ldc2_w -1109854547
      // 1c1: l2i
      // 1c2: ldc_w -1109854547
      // 1c5: ixor
      // 1c6: ldc_w 638052129
      // 1c9: i2l
      // 1ca: ldc_w 638052131
      // 1cd: i2l
      // 1ce: lxor
      // 1cf: l2i
      // 1d0: invokestatic com/nnpg/aliceclient/access/b/ct.v (IIIIIIIIII)[I
      // 1d3: pop
      // 1d4: invokestatic com/nnpg/aliceclient/access/b/tz.b ()Z
      // 1d7: pop
      // 1d8: new java/io/IOException
      // 1db: dup
      // 1dc: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 1df: bipush 81
      // 1e1: aaload
      // 1e2: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1e5: athrow
      // 1e6: aload 24
      // 1e8: ldc2_w 2096329598
      // 1eb: l2i
      // 1ec: ldc_w 2096329598
      // 1ef: ixor
      // 1f0: ldc2_w -113960513
      // 1f3: l2i
      // 1f4: ldc_w -113960521
      // 1f7: ixor
      // 1f8: invokestatic java/nio/ByteBuffer.wrap ([BII)Ljava/nio/ByteBuffer;
      // 1fb: invokevirtual java/nio/ByteBuffer.getLong ()J
      // 1fe: lstore 26
      // 200: aload 24
      // 202: ldc2_w -1023791356
      // 205: l2i
      // 206: ldc_w -1023791348
      // 209: ixor
      // 20a: aload 24
      // 20c: arraylength
      // 20d: invokestatic java/util/Arrays.copyOfRange ([BII)[B
      // 210: astore 25
      // 212: lload 7
      // 214: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 217: bipush 90
      // 219: aaload
      // 21a: bipush 32
      // 21c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 21f: ldc2_w -6569662627830257812
      // 222: lxor
      // 223: lcmp
      // 224: iflt 5b2
      // 227: goto 5ed
      // 22a: aload 25
      // 22c: arraylength
      // 22d: i2l
      // 22e: lload 7
      // 230: lcmp
      // 231: ifeq 612
      // 234: goto 649
      // 237: new java/io/IOException
      // 23a: dup
      // 23b: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 23e: bipush 84
      // 240: aaload
      // 241: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 244: athrow
      // 245: aload 6
      // 247: ifnull 66a
      // 24a: goto 686
      // 24d: aload 6
      // 24f: aload 25
      // 251: invokestatic com/nnpg/aliceclient/access/b/nA.m ([B)Ljava/lang/String;
      // 254: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 257: ifne 6b0
      // 25a: goto 6e0
      // 25d: new java/io/IOException
      // 260: dup
      // 261: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 264: bipush 89
      // 266: aaload
      // 267: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 26a: athrow
      // 26b: aload 25
      // 26d: aload 0
      // 26e: getfield com/nnpg/aliceclient/access/b/nO.e Ljava/lang/ClassLoader;
      // 271: aload 4
      // 273: lload 26
      // 275: aload 5
      // 277: invokestatic com/nnpg/aliceclient/access/b/rk.c ([BLjava/lang/ClassLoader;Ljava/lang/String;JLjava/util/List;)Lcom/nnpg/aliceclient/access/b/rk;
      // 27a: astore 28
      // 27c: new com/nnpg/aliceclient/access/b/uX
      // 27f: dup
      // 280: aload 28
      // 282: invokespecial com/nnpg/aliceclient/access/b/uX.<init> (Lcom/nnpg/aliceclient/access/b/rk;)V
      // 285: astore 29
      // 287: goto 707
      // 28a: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 28d: bipush 86
      // 28f: aaload
      // 290: bipush 32
      // 292: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 295: ldc2_w 6046932870333564994
      // 298: lxor
      // 299: lstore 26
      // 29b: aload 24
      // 29d: ldc_w -1878956499
      // 2a0: i2l
      // 2a1: ldc_w -1878956499
      // 2a4: i2l
      // 2a5: lxor
      // 2a6: l2i
      // 2a7: invokestatic java/util/Arrays.fill ([BB)V
      // 2aa: aload 25
      // 2ac: ifnull 73e
      // 2af: goto 773
      // 2b2: aload 25
      // 2b4: ldc2_w -831070366
      // 2b7: l2i
      // 2b8: ldc_w -831070366
      // 2bb: ixor
      // 2bc: invokestatic java/util/Arrays.fill ([BB)V
      // 2bf: goto 78f
      // 2c2: aload 29
      // 2c4: areturn
      // 2c5: astore 30
      // 2c7: goto 7c2
      // 2ca: lconst_0
      // 2cb: lstore 26
      // 2cd: aload 24
      // 2cf: ldc2_w -1072884961
      // 2d2: l2i
      // 2d3: ldc_w -1072884961
      // 2d6: ixor
      // 2d7: invokestatic java/util/Arrays.fill ([BB)V
      // 2da: aload 25
      // 2dc: ifnull 7e0
      // 2df: goto 800
      // 2e2: aload 25
      // 2e4: ldc_w -1641570879
      // 2e7: i2l
      // 2e8: ldc_w -1641570879
      // 2eb: i2l
      // 2ec: lxor
      // 2ed: l2i
      // 2ee: invokestatic java/util/Arrays.fill ([BB)V
      // 2f1: goto 825
      // 2f4: aload 30
      // 2f6: athrow
      // 2f7: iload 31
      // 2f9: tableswitch -734 836549787 836549788 -734 243
      // 310: iload 31
      // 312: tableswitch -532 -1780925223 -1780925220 -532 -495 -520 221
      // 330: iload 31
      // 332: tableswitch -549 1836394260 1836394261 -549 203
      // 348: iload 31
      // 34a: tableswitch -484 -1512131345 -1512131342 -356 -370 -465 -484
      // 368: iload 31
      // 36a: tableswitch -320 -65444603 -65444597 -320 151 -307 -293 -285 -255 -269
      // 394: iload 31
      // 396: tableswitch -268 -1616163327 -1616163324 -212 173 -268 -228
      // 3b4: iload 31
      // 3b6: tableswitch -241 1631402723 1631402724 -241 144
      // 3cc: iload 31
      // 3ce: tableswitch -260 -305166143 -305166140 -218 136 -236 -260
      // 3ec: nop
      // 3ed: aconst_null
      // 3ee: athrow
      // 3ef: ldc2_w 1084371263
      // 3f2: l2i
      // 3f3: ldc_w 1084371291
      // 3f6: ixor
      // 3f7: invokestatic com/nnpg/aliceclient/bridge/ThudamBridge.pose (I)[F
      // 3fa: pop
      // 3fb: aconst_null
      // 3fc: areturn
      // 3fd: nop
      // 3fe: pop
      // 3ff: aconst_null
      // 400: athrow
      // 401: nop
      // 402: ldc2_w -1562260205
      // 405: l2i
      // 406: ldc_w -1562260196
      // 409: ixor
      // 40a: ldc2_w -1853665654
      // 40d: l2i
      // 40e: ldc_w -1853665662
      // 411: ixor
      // 412: invokestatic com/nnpg/aliceclient/hud/HudDraw.withAlpha (II)I
      // 415: pop
      // 416: ldc2_w -2140770040
      // 419: l2i
      // 41a: ldc_w -1067028216
      // 41d: ixor
      // 41e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 421: invokestatic com/nnpg/aliceclient/access/b/uw.c (F)I
      // 424: pop
      // 425: ldc_w 248482437
      // 428: i2l
      // 429: ldc_w 473881996
      // 42c: i2l
      // 42d: lxor
      // 42e: l2i
      // 42f: istore 31
      // 431: iload 31
      // 433: ldc2_w 498746266
      // 436: l2i
      // 437: ldc_w -1615637907
      // 43a: ixor
      // 43b: invokestatic com/nnpg/aliceclient/access/b/iJ.X (II)I
      // 43e: istore 31
      // 440: goto 368
      // 443: nop
      // 444: aconst_null
      // 445: athrow
      // 446: pop
      // 447: ldc2_w 1060411195
      // 44a: l2i
      // 44b: ldc_w 1060411194
      // 44e: ixor
      // 44f: bipush 0
      // 450: invokestatic com/nnpg/aliceclient/access/b/aw.m (II)I
      // 453: pop
      // 454: aconst_null
      // 455: areturn
      // 456: nop
      // 457: aconst_null
      // 458: athrow
      // 459: ldc2_w 1921949134
      // 45c: l2i
      // 45d: ldc_w -1601310141
      // 460: ixor
      // 461: ldc_w 457861711
      // 464: i2l
      // 465: ldc_w 460038216
      // 468: i2l
      // 469: lxor
      // 46a: l2i
      // 46b: imul
      // 46c: ldc_w 369135095
      // 46f: i2l
      // 470: ldc_w 1350022498
      // 473: i2l
      // 474: lxor
      // 475: l2i
      // 476: invokestatic java/lang/Math.max (II)I
      // 479: ldc2_w -856267875
      // 47c: l2i
      // 47d: ldc_w -856267874
      // 480: ixor
      // 481: idiv
      // 482: ldc_w -58955867
      // 485: iadd
      // 486: ldc_w 1515369854
      // 489: i2l
      // 48a: ldc_w 611485913
      // 48d: i2l
      // 48e: lxor
      // 48f: l2i
      // 490: isub
      // 491: istore 31
      // 493: goto 310
      // 496: ldc_w 2009198287
      // 499: i2l
      // 49a: ldc_w -267643340
      // 49d: i2l
      // 49e: lxor
      // 49f: l2i
      // 4a0: istore 31
      // 4a2: iload 31
      // 4a4: ldc_w 748989223
      // 4a7: i2l
      // 4a8: ldc_w 949291491
      // 4ab: i2l
      // 4ac: lxor
      // 4ad: l2i
      // 4ae: invokestatic com/nnpg/aliceclient/access/b/iJ.Y (II)I
      // 4b1: istore 31
      // 4b3: goto 310
      // 4b6: ldc_w -1486295048
      // 4b9: i2l
      // 4ba: ldc_w 1143660768
      // 4bd: i2l
      // 4be: lxor
      // 4bf: l2i
      // 4c0: ldc_w -369374821
      // 4c3: i2l
      // 4c4: ldc_w 734172315
      // 4c7: i2l
      // 4c8: lxor
      // 4c9: l2i
      // 4ca: iadd
      // 4cb: ldc2_w 2096575322
      // 4ce: l2i
      // 4cf: ldc_w -36022092
      // 4d2: ixor
      // 4d3: ixor
      // 4d4: ldc2_w -676470077
      // 4d7: l2i
      // 4d8: ldc_w -127927974
      // 4db: ixor
      // 4dc: isub
      // 4dd: ldc_w 1047996398
      // 4e0: i2l
      // 4e1: ldc_w 1607333736
      // 4e4: i2l
      // 4e5: lxor
      // 4e6: l2i
      // 4e7: ixor
      // 4e8: istore 31
      // 4ea: goto 310
      // 4ed: ldc_w 1266026797
      // 4f0: i2l
      // 4f1: ldc_w -1720359264
      // 4f4: i2l
      // 4f5: lxor
      // 4f6: l2i
      // 4f7: istore 31
      // 4f9: iload 31
      // 4fb: ldc2_w -1371546006
      // 4fe: l2i
      // 4ff: ldc_w -1948334382
      // 502: ixor
      // 503: invokestatic com/nnpg/aliceclient/access/b/iJ.Z (II)I
      // 506: istore 31
      // 508: goto 310
      // 50b: ldc_w 1172134634
      // 50e: i2l
      // 50f: ldc_w -1747045017
      // 512: i2l
      // 513: lxor
      // 514: l2i
      // 515: istore 31
      // 517: iload 31
      // 519: ldc2_w 849310858
      // 51c: l2i
      // 51d: ldc_w -1429327259
      // 520: ixor
      // 521: invokestatic com/nnpg/aliceclient/access/b/iJ.aa (II)I
      // 524: istore 31
      // 526: goto 310
      // 529: ldc2_w 173576310
      // 52c: l2i
      // 52d: ldc_w -1438548899
      // 530: ixor
      // 531: istore 31
      // 533: iload 31
      // 535: ldc_w -1587954337
      // 538: i2l
      // 539: ldc_w -1018849634
      // 53c: i2l
      // 53d: lxor
      // 53e: l2i
      // 53f: invokestatic com/nnpg/aliceclient/access/b/iJ.ab (II)I
      // 542: istore 31
      // 544: goto 348
      // 547: ldc_w -2117680636
      // 54a: i2l
      // 54b: ldc_w 1853064540
      // 54e: i2l
      // 54f: lxor
      // 550: l2i
      // 551: ldc_w 1334128646
      // 554: i2l
      // 555: ldc_w -2009710754
      // 558: i2l
      // 559: lxor
      // 55a: l2i
      // 55b: isub
      // 55c: ldc_w -2047694138
      // 55f: i2l
      // 560: ldc_w -1051359984
      // 563: i2l
      // 564: lxor
      // 565: l2i
      // 566: ixor
      // 567: ldc_w 1385162989
      // 56a: i2l
      // 56b: ldc_w 1083953787
      // 56e: i2l
      // 56f: lxor
      // 570: l2i
      // 571: ixor
      // 572: ldc_w -579400548
      // 575: i2l
      // 576: ldc_w -1925502075
      // 579: i2l
      // 57a: lxor
      // 57b: l2i
      // 57c: imul
      // 57d: ldc_w 1855218865
      // 580: i2l
      // 581: ldc_w 125369118
      // 584: i2l
      // 585: lxor
      // 586: l2i
      // 587: ixor
      // 588: istore 31
      // 58a: goto 348
      // 58d: ldc_w 1071761291
      // 590: i2l
      // 591: ldc_w 1224384971
      // 594: i2l
      // 595: lxor
      // 596: l2i
      // 597: ldc_w 494157374
      // 59a: i2l
      // 59b: ldc_w 1556800488
      // 59e: i2l
      // 59f: lxor
      // 5a0: l2i
      // 5a1: iadd
      // 5a2: ldc_w 728674678
      // 5a5: i2l
      // 5a6: ldc_w -966082132
      // 5a9: i2l
      // 5aa: lxor
      // 5ab: l2i
      // 5ac: iadd
      // 5ad: istore 31
      // 5af: goto 348
      // 5b2: ldc_w -1470928840
      // 5b5: i2l
      // 5b6: ldc_w 858582047
      // 5b9: i2l
      // 5ba: lxor
      // 5bb: l2i
      // 5bc: ldc_w 1402035218
      // 5bf: i2l
      // 5c0: ldc_w 1402035216
      // 5c3: i2l
      // 5c4: lxor
      // 5c5: l2i
      // 5c6: idiv
      // 5c7: ldc_w 1778583435
      // 5ca: iadd
      // 5cb: ldc_w -206242208
      // 5ce: i2l
      // 5cf: ldc_w -1652866234
      // 5d2: i2l
      // 5d3: lxor
      // 5d4: l2i
      // 5d5: iadd
      // 5d6: ldc2_w 2144394765
      // 5d9: l2i
      // 5da: ldc_w 2144394757
      // 5dd: ixor
      // 5de: idiv
      // 5df: ldc2_w 915712166
      // 5e2: l2i
      // 5e3: ldc_w 1046453623
      // 5e6: ixor
      // 5e7: ixor
      // 5e8: istore 31
      // 5ea: goto 368
      // 5ed: ldc_w -2094366028
      // 5f0: i2l
      // 5f1: ldc_w -497741031
      // 5f4: i2l
      // 5f5: lxor
      // 5f6: l2i
      // 5f7: ldc_w 1052762642
      // 5fa: i2l
      // 5fb: ldc_w -1589656979
      // 5fe: i2l
      // 5ff: lxor
      // 600: l2i
      // 601: imul
      // 602: ldc_w -1580566600
      // 605: i2l
      // 606: ldc_w 1009715318
      // 609: i2l
      // 60a: lxor
      // 60b: l2i
      // 60c: isub
      // 60d: istore 31
      // 60f: goto 368
      // 612: ldc2_w 1944623831
      // 615: l2i
      // 616: ldc_w -392749328
      // 619: ixor
      // 61a: bipush 2
      // 61b: idiv
      // 61c: ldc_w -2100568625
      // 61f: i2l
      // 620: ldc_w -389490108
      // 623: i2l
      // 624: lxor
      // 625: l2i
      // 626: iadd
      // 627: ldc2_w -631319306
      // 62a: l2i
      // 62b: ldc_w -1265538608
      // 62e: ixor
      // 62f: iadd
      // 630: ldc2_w -1583350540
      // 633: l2i
      // 634: ldc_w -1583350532
      // 637: ixor
      // 638: idiv
      // 639: ldc_w 190018609
      // 63c: i2l
      // 63d: ldc_w 60309984
      // 640: i2l
      // 641: lxor
      // 642: l2i
      // 643: ixor
      // 644: istore 31
      // 646: goto 368
      // 649: ldc2_w -1498465026
      // 64c: l2i
      // 64d: ldc_w 888713243
      // 650: ixor
      // 651: ldc2_w 707454774
      // 654: l2i
      // 655: ldc_w -2056060475
      // 658: ixor
      // 659: iadd
      // 65a: ldc_w 1704913571
      // 65d: i2l
      // 65e: ldc_w -667485060
      // 661: i2l
      // 662: lxor
      // 663: l2i
      // 664: ixor
      // 665: istore 31
      // 667: goto 368
      // 66a: ldc2_w -1396795720
      // 66d: l2i
      // 66e: ldc_w -1783336801
      // 671: ixor
      // 672: istore 31
      // 674: iload 31
      // 676: ldc2_w -596496838
      // 679: l2i
      // 67a: ldc_w -1348452311
      // 67d: ixor
      // 67e: invokestatic com/nnpg/aliceclient/access/b/iJ.ac (II)I
      // 681: istore 31
      // 683: goto 368
      // 686: ldc2_w -1280308176
      // 689: l2i
      // 68a: ldc_w -834824150
      // 68d: ixor
      // 68e: ldc2_w -624376771
      // 691: l2i
      // 692: ldc_w -2092814900
      // 695: ixor
      // 696: invokestatic java/lang/Math.max (II)I
      // 699: ldc2_w 821790144
      // 69c: l2i
      // 69d: ldc_w 821790154
      // 6a0: ixor
      // 6a1: idiv
      // 6a2: ldc2_w -599147695
      // 6a5: l2i
      // 6a6: ldc_w 752809521
      // 6a9: ixor
      // 6aa: ixor
      // 6ab: istore 31
      // 6ad: goto 368
      // 6b0: ldc_w -1187724157
      // 6b3: i2l
      // 6b4: ldc_w -2143411548
      // 6b7: i2l
      // 6b8: lxor
      // 6b9: l2i
      // 6ba: ldc_w -1041809320
      // 6bd: i2l
      // 6be: ldc_w -1668577354
      // 6c1: i2l
      // 6c2: lxor
      // 6c3: l2i
      // 6c4: iadd
      // 6c5: ldc_w 948229695
      // 6c8: i2l
      // 6c9: ldc_w 823490479
      // 6cc: i2l
      // 6cd: lxor
      // 6ce: l2i
      // 6cf: iadd
      // 6d0: ldc_w 857699440
      // 6d3: i2l
      // 6d4: ldc_w 1863278869
      // 6d7: i2l
      // 6d8: lxor
      // 6d9: l2i
      // 6da: iadd
      // 6db: istore 31
      // 6dd: goto 368
      // 6e0: ldc_w -1210083581
      // 6e3: i2l
      // 6e4: ldc_w -834459148
      // 6e7: i2l
      // 6e8: lxor
      // 6e9: l2i
      // 6ea: ldc_w -1794252941
      // 6ed: i2l
      // 6ee: ldc_w 312188224
      // 6f1: i2l
      // 6f2: lxor
      // 6f3: l2i
      // 6f4: invokestatic java/lang/Math.max (II)I
      // 6f7: ldc_w -1425789434
      // 6fa: i2l
      // 6fb: ldc_w -695765014
      // 6fe: i2l
      // 6ff: lxor
      // 700: l2i
      // 701: isub
      // 702: istore 31
      // 704: goto 368
      // 707: ldc_w -1479467303
      // 70a: i2l
      // 70b: ldc_w -1506514575
      // 70e: i2l
      // 70f: lxor
      // 710: l2i
      // 711: ldc2_w -1253835473
      // 714: l2i
      // 715: ldc_w -634110363
      // 718: ixor
      // 719: isub
      // 71a: ldc2_w 897136727
      // 71d: l2i
      // 71e: ldc_w -788160418
      // 721: ixor
      // 722: imul
      // 723: ldc_w -596187459
      // 726: i2l
      // 727: ldc_w -596187466
      // 72a: i2l
      // 72b: lxor
      // 72c: l2i
      // 72d: idiv
      // 72e: ldc_w -63053365
      // 731: i2l
      // 732: ldc_w -1797888305
      // 735: i2l
      // 736: lxor
      // 737: l2i
      // 738: isub
      // 739: istore 31
      // 73b: goto 394
      // 73e: ldc_w -464778957
      // 741: i2l
      // 742: ldc_w -76388742
      // 745: i2l
      // 746: lxor
      // 747: l2i
      // 748: ldc2_w 1457660182
      // 74b: l2i
      // 74c: ldc_w 1457660184
      // 74f: ixor
      // 750: idiv
      // 751: ldc2_w 1224465946
      // 754: l2i
      // 755: ldc_w -1270442107
      // 758: ixor
      // 759: ixor
      // 75a: ldc_w -1839379460
      // 75d: i2l
      // 75e: ldc_w -401780485
      // 761: i2l
      // 762: lxor
      // 763: l2i
      // 764: imul
      // 765: ldc2_w -1221861020
      // 768: l2i
      // 769: ldc_w -1111381203
      // 76c: ixor
      // 76d: iadd
      // 76e: istore 31
      // 770: goto 394
      // 773: ldc2_w -93998284
      // 776: l2i
      // 777: ldc_w -662294482
      // 77a: ixor
      // 77b: istore 31
      // 77d: iload 31
      // 77f: ldc2_w -1248384521
      // 782: l2i
      // 783: ldc_w 1960801534
      // 786: ixor
      // 787: invokestatic com/nnpg/aliceclient/access/b/iJ.ad (II)I
      // 78a: istore 31
      // 78c: goto 394
      // 78f: ldc2_w -1669754654
      // 792: l2i
      // 793: ldc_w -2092433493
      // 796: ixor
      // 797: ldc2_w 124138002
      // 79a: l2i
      // 79b: ldc_w 124138012
      // 79e: ixor
      // 79f: idiv
      // 7a0: ldc2_w -1754058890
      // 7a3: l2i
      // 7a4: ldc_w 1808688873
      // 7a7: ixor
      // 7a8: ixor
      // 7a9: ldc2_w -1851503381
      // 7ac: l2i
      // 7ad: ldc_w -336308244
      // 7b0: ixor
      // 7b1: imul
      // 7b2: ldc_w 1804724970
      // 7b5: i2l
      // 7b6: ldc_w 1635492003
      // 7b9: i2l
      // 7ba: lxor
      // 7bb: l2i
      // 7bc: iadd
      // 7bd: istore 31
      // 7bf: goto 394
      // 7c2: ldc2_w 1834971039
      // 7c5: l2i
      // 7c6: ldc_w -1858866963
      // 7c9: ixor
      // 7ca: istore 31
      // 7cc: iload 31
      // 7ce: ldc_w -1951022218
      // 7d1: i2l
      // 7d2: ldc_w 1902106804
      // 7d5: i2l
      // 7d6: lxor
      // 7d7: l2i
      // 7d8: invokestatic com/nnpg/aliceclient/access/b/iJ.ae (II)I
      // 7db: istore 31
      // 7dd: goto 3cc
      // 7e0: ldc_w 1144437691
      // 7e3: i2l
      // 7e4: ldc_w -656127019
      // 7e7: i2l
      // 7e8: lxor
      // 7e9: l2i
      // 7ea: istore 31
      // 7ec: iload 31
      // 7ee: ldc_w -1260785643
      // 7f1: i2l
      // 7f2: ldc_w -1733073788
      // 7f5: i2l
      // 7f6: lxor
      // 7f7: l2i
      // 7f8: invokestatic com/nnpg/aliceclient/access/b/iJ.af (II)I
      // 7fb: istore 31
      // 7fd: goto 3cc
      // 800: ldc2_w -739475096
      // 803: l2i
      // 804: ldc_w 1135905298
      // 807: ixor
      // 808: ldc_w -1897849160
      // 80b: i2l
      // 80c: ldc_w -723194960
      // 80f: i2l
      // 810: lxor
      // 811: l2i
      // 812: invokestatic java/lang/Math.max (II)I
      // 815: ldc_w -143354331
      // 818: i2l
      // 819: ldc_w 1086254062
      // 81c: i2l
      // 81d: lxor
      // 81e: l2i
      // 81f: ixor
      // 820: istore 31
      // 822: goto 3cc
      // 825: ldc2_w 285702330
      // 828: l2i
      // 829: ldc_w -1915385644
      // 82c: ixor
      // 82d: ldc_w 1820687435
      // 830: i2l
      // 831: ldc_w -1388465881
      // 834: i2l
      // 835: lxor
      // 836: l2i
      // 837: isub
      // 838: ldc_w -1076458451
      // 83b: i2l
      // 83c: ldc_w -1385961070
      // 83f: i2l
      // 840: lxor
      // 841: l2i
      // 842: iadd
      // 843: istore 31
      // 845: goto 3cc
      // 848: ldc2_w 1007423334
      // 84b: l2i
      // 84c: ldc_w 2141672857
      // 84f: ixor
      // 850: istore 31
      // 852: iload 31
      // 854: ldc2_w 599812184
      // 857: l2i
      // 858: ldc_w -997770172
      // 85b: ixor
      // 85c: invokestatic com/nnpg/aliceclient/access/b/iJ.ag (II)I
      // 85f: istore 31
      // 861: goto 330
      // 864: ldc2_w 1112806316
      // 867: l2i
      // 868: ldc_w 722471962
      // 86b: ixor
      // 86c: istore 31
      // 86e: iload 31
      // 870: ldc_w -784229002
      // 873: i2l
      // 874: ldc_w 542832921
      // 877: i2l
      // 878: lxor
      // 879: l2i
      // 87a: invokestatic com/nnpg/aliceclient/access/b/iJ.ah (II)I
      // 87d: istore 31
      // 87f: goto 3b4
      // try (119 -> 124): 1000 java/lang/Throwable
      // try (165 -> 175): 1013 null
      // try (226 -> 309): 1013 null
      // try (337 -> 339): 1013 null
   }

   private String c(qM var1, String var2, String var3, String var4) throws lS, GeneralSecurityException, IOException {
      int var9 = Math.max(782464921 + (-601970648), -1238227148)
         - (-2024656492)
         + -2141682652;
      qm var8;
      switch (var9) {
         case 63468114:
            eH.c(Long.parseUnsignedLong("eaciilimgrkj1", 32) ^ 1931390388597304724L);
            py.F(100);
         case 63468113:
         default:
            String var5 = Long.toString(this.f.getAsLong());
            String var6 = rD.F(var2, var4, var3, var5, this.d);
            mO var7 = new mO();
            var7.a = var4;
            var7.b = var5;
            var7.c = this.d;
            var7.d = var1.h(var6);
            var8 = this.b.j(var2, var3, var7);
            if (var8.a != null) {
               var9 = (1012540418) / (10) - -1868386944 + 1795380834;
            } else {
               var9 = 835316078;
               var9 = iJ.ar(var9, -442449082);
            }
      }

      while (true) {
         switch (var9) {
            case -529945480:
               return var8.a;
            case -529945479:
               throw new IOException("Download nonce response is missing its nonce");
            case -529945478:
               ja.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dce6t97henm4k", 32) ^ 1591139877778086036L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ttgs5ctl6lmg", 32) ^ 3537045529350592208L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4pk6n667cih83", 32) ^ 920096831739348227L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8sg3v83i0rna5", 32) ^ 3580501620440292677L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eaota80aouama", 32) ^ -6529187842540754230L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4icetlv4hp90l", 32) ^ 8557364514043765781L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cvf0ftacfkvns", 32) ^ -1131511906113519876L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bhne9l5fi1bdc", 32) ^ -8701577175727297108L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("24ig4ff3tl0mi", 32) ^ -7081342534406208814L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6pv2sthak5q5s", 32) ^ -3239111861873743684L)
               );
               var9 = 1845097925 / 3 - -1929358423
                  ^ 378115840
                  ^ -483904249;
               break;
            case -529945477:
            default:
               if (var8.a.isEmpty()) {
                  var9 = Math.max(
                        Math.max(835316078 - -755126926, 1272579070), -148544587
                     )
                     - (853324006)
                     - 1267064477;
               } else {
                  var9 = 938502302 / (12) - 608154005;
               }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public rk d(uX var1) throws IOException {
      int var6 = -1781131340;
      var6 = iJ.B(var6, 29803788);

      while (true) {
         switch (var6) {
            case -718128689:
            default:
               Object var4 = this.h;
               synchronized (this.h){} // $VF: monitorenter 
               var6 = 1312429530;
               var6 = iJ.y(var6, -590743323);
               switch (var6) {
                  case 1881481891:
                  default:
                     long var2;
                     try {
                        var2 = this.i;
                        // $VF: monitorexit
                     } catch (Throwable var13) {
                        Throwable var10000 = var13;
                        var6 = (-1367596849) - -2100776224 - 1315990650;
                        switch (var6) {
                           case -582811275:
                           default:
                              while (true) {
                                 boolean var9 = false /* VF: Semaphore variable */;

                                 Throwable var5;
                                 try {
                                    var9 = true;
                                    var5 = var10000;
                                    // $VF: monitorexit
                                    var9 = false;
                                 } finally {
                                    if (var9) {
                                       var6 = (-1367596849) - -2100776224 - 1315990650;
                                       switch (var6) {
                                          case -582811276:
                                             throw null;
                                          case -582811275:
                                          default:
                                             continue;
                                       }
                                    }
                                 }

                                 var6 = 1514169355;
                                 var6 = iJ.A(var6, -1751422450);
                                 switch (var6) {
                                    case -1447328592:
                                    default:
                                       throw var5;
                                    case -1447328591:
                                       wk.a(
                                          Float.intBitsToFloat(1073741824),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fn2h80f3t8iat", 32) ^ -321400426700977827L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("bqs8qgrffksvr", 32) ^ 184958226267796475L)
                                       );
                                       cv.a();
                                       return null;
                                 }
                              }
                           case -582811276:
                              throw null;
                        }
                     }

                     var6 = -1192140036;
                     var6 = iJ.z(var6, 449163444);

                     while (true) {
                        switch (var6) {
                           case -456614515:
                              aX.m(
                                 (boolean)((int)-29751694L ^ true),
                                 1,
                                 (boolean)(1),
                                 13,
                                 0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("dcjqlkd9ugr1v", 32) ^ -7615774284884448193L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bkpfesrvc0t8d", 32) ^ -403653915695876851L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bt9j28h81bf7b", 32) ^ 91868887948573931L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2kscgqsio7tjo", 32) ^ 7662189594762540664L),
                                 (boolean)((int)1513939454L ^ true)
                              );
                              BuildRepairBridge.managerHookInstalled();
                              return this.e(var1, var2);
                           case -456614514:
                           default:
                              var6 = Math.max((-2064561584) * 968880025, 1789029030)
                                 ^ -1905592535;
                              break;
                           case -456614513:
                              return this.e(var1, var2);
                        }
                     }
                  case 1881481892:
                     return null;
               }
            case -718128688:
               ly.u(Double.longBitsToDouble(Long.parseUnsignedLong("6e2g075pis714", 32) ^ 7424747182419221540L));
               var6 = -9849043;
               var6 = iJ.x(var6, -1483618387);
         }
      }
   }

   private rk e(uX param1, long param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 978055041
      // 003: l2i
      // 004: ldc_w 102447203
      // 007: ixor
      // 008: istore 10
      // 00a: iload 10
      // 00c: ldc_w 1352202579
      // 00f: i2l
      // 010: ldc_w 1737361892
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/iJ.u (II)I
      // 019: istore 10
      // 01b: goto 0e6
      // 01e: aload 1
      // 01f: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 022: bipush 59
      // 024: aaload
      // 025: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 028: pop
      // 029: aload 1
      // 02a: invokevirtual com/nnpg/aliceclient/access/b/uX.a ()Lcom/nnpg/aliceclient/access/b/rk;
      // 02d: astore 4
      // 02f: aload 0
      // 030: getfield com/nnpg/aliceclient/access/b/nO.h Ljava/lang/Object;
      // 033: dup
      // 034: astore 5
      // 036: monitorenter
      // 037: goto 485
      // 03a: aload 0
      // 03b: getfield com/nnpg/aliceclient/access/b/nO.j Z
      // 03e: ifne 4a3
      // 041: goto 4c3
      // 044: aload 0
      // 045: getfield com/nnpg/aliceclient/access/b/nO.i J
      // 048: lload 2
      // 049: lcmp
      // 04a: ifeq 4f1
      // 04d: goto 50f
      // 050: aload 4
      // 052: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 055: aload 4
      // 057: aload 5
      // 059: monitorexit
      // 05a: goto 532
      // 05d: areturn
      // 05e: aload 4
      // 060: invokevirtual com/nnpg/aliceclient/access/b/rk.n ()V
      // 063: aload 4
      // 065: invokevirtual com/nnpg/aliceclient/access/b/rk.leaseAuthorized ()Z
      // 068: ifeq 54e
      // 06b: goto 578
      // 06e: aload 4
      // 070: invokevirtual com/nnpg/aliceclient/access/b/rk.p ()V
      // 073: goto 596
      // 076: goto 5bb
      // 079: astore 6
      // 07b: goto 5f2
      // 07e: aload 4
      // 080: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 083: goto 610
      // 086: goto 62e
      // 089: astore 7
      // 08b: aload 7
      // 08d: aload 6
      // 08f: if_acmpeq 670
      // 092: goto 68c
      // 095: aload 6
      // 097: aload 7
      // 099: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 09c: goto 6c3
      // 09f: goto 6e8
      // 0a2: astore 8
      // 0a4: goto 708
      // 0a7: aload 6
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: getfield com/nnpg/aliceclient/access/b/nO.g Ljava/util/concurrent/atomic/AtomicReference;
      // 0ae: aload 4
      // 0b0: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 0b3: checkcast com/nnpg/aliceclient/access/b/rk
      // 0b6: astore 6
      // 0b8: aload 6
      // 0ba: ifnull 726
      // 0bd: goto 740
      // 0c0: aload 6
      // 0c2: aload 4
      // 0c4: if_acmpeq 77b
      // 0c7: goto 79e
      // 0ca: aload 6
      // 0cc: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 0cf: goto 7bc
      // 0d2: aload 4
      // 0d4: aload 5
      // 0d6: monitorexit
      // 0d7: goto 7df
      // 0da: areturn
      // 0db: astore 9
      // 0dd: aload 5
      // 0df: monitorexit
      // 0e0: goto 7ff
      // 0e3: aload 9
      // 0e5: athrow
      // 0e6: iload 10
      // 0e8: tableswitch -202 478076084 478076085 312 -202
      // 100: iload 10
      // 102: tableswitch -200 1421305416 1421305423 -200 -140 -148 -164 -178 294 -190 -88
      // 130: iload 10
      // 132: tableswitch -213 1681847718 1681847719 353 -213
      // 148: iload 10
      // 14a: tableswitch -209 92251303 92251305 -209 -111 333
      // 164: iload 10
      // 166: tableswitch -232 1593782133 1593782136 460 -232 -224 -191
      // 184: iload 10
      // 186: tableswitch -253 -177116488 -177116487 -253 491
      // 19c: iload 10
      // 19e: tableswitch -265 170900891 170900893 -255 -265 470
      // 1b8: iload 10
      // 1ba: tableswitch -280 -1975873641 -1975873640 -280 518
      // 1d0: iload 10
      // 1d2: tableswitch -274 1534567135 1534567138 -274 -264 -256 500
      // 1f0: iload 10
      // 1f2: tableswitch -280 -581910036 -581910035 470 -280
      // 208: iload 10
      // 20a: tableswitch -295 -1962207414 -1962207413 633 -295
      // 220: nop
      // 221: invokestatic com/nnpg/aliceclient/access/b/cV.values ()[Lcom/nnpg/aliceclient/access/b/cV;
      // 224: pop
      // 225: goto 01e
      // 228: nop
      // 229: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 22c: bipush 63
      // 22e: aaload
      // 22f: bipush 32
      // 231: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 234: ldc2_w 2351595950067405447
      // 237: lxor
      // 238: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 23b: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 23e: bipush 60
      // 240: aaload
      // 241: bipush 32
      // 243: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 246: ldc2_w 7740868744401285046
      // 249: lxor
      // 24a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 24d: ldc2_w -1107230193
      // 250: l2i
      // 251: ldc_w -1107230193
      // 254: ixor
      // 255: invokestatic com/nnpg/aliceclient/access/b/dY.e (DDI)I
      // 258: pop
      // 259: ldc2_w -1263728519
      // 25c: l2i
      // 25d: ldc_w -1263728519
      // 260: ixor
      // 261: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 264: ldc2_w -1974299052
      // 267: l2i
      // 268: ldc_w -1244490156
      // 26b: ixor
      // 26c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 26f: invokestatic com/nnpg/aliceclient/access/b/bi.z (FF)Z
      // 272: pop
      // 273: ldc_w 1446470963
      // 276: i2l
      // 277: ldc_w 1066823966
      // 27a: i2l
      // 27b: lxor
      // 27c: l2i
      // 27d: istore 10
      // 27f: iload 10
      // 281: ldc_w 1030006832
      // 284: i2l
      // 285: ldc_w 1531479604
      // 288: i2l
      // 289: lxor
      // 28a: l2i
      // 28b: invokestatic com/nnpg/aliceclient/access/b/iJ.e (II)I
      // 28e: istore 10
      // 290: goto 100
      // 293: nop
      // 294: pop
      // 295: aconst_null
      // 296: athrow
      // 297: nop
      // 298: ldc2_w 369644140
      // 29b: l2i
      // 29c: ldc_w 1421890156
      // 29f: ixor
      // 2a0: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2a3: invokestatic com/nnpg/aliceclient/access/b/mD.a (F)Z
      // 2a6: pop
      // 2a7: ldc2_w 1276022994
      // 2aa: l2i
      // 2ab: ldc_w 1276022994
      // 2ae: ixor
      // 2af: ldc_w -2072447294
      // 2b2: i2l
      // 2b3: ldc_w -2072447702
      // 2b6: i2l
      // 2b7: lxor
      // 2b8: l2i
      // 2b9: ldc2_w -1580074205
      // 2bc: l2i
      // 2bd: ldc_w 1580074204
      // 2c0: ixor
      // 2c1: ldc2_w 1841046611
      // 2c4: l2i
      // 2c5: ldc_w 1841046604
      // 2c8: ixor
      // 2c9: ldc_w 67392124
      // 2cc: i2l
      // 2cd: ldc_w 67392126
      // 2d0: i2l
      // 2d1: lxor
      // 2d2: l2i
      // 2d3: bipush -1
      // 2d4: ldc2_w -1521139280
      // 2d7: l2i
      // 2d8: ldc_w 1521139276
      // 2db: ixor
      // 2dc: ldc_w -1941714702
      // 2df: i2l
      // 2e0: ldc_w -1941714696
      // 2e3: i2l
      // 2e4: lxor
      // 2e5: l2i
      // 2e6: ldc2_w 1463589729
      // 2e9: l2i
      // 2ea: ldc_w -1463589733
      // 2ed: ixor
      // 2ee: ldc_w 749486000
      // 2f1: i2l
      // 2f2: ldc_w 749486000
      // 2f5: i2l
      // 2f6: lxor
      // 2f7: l2i
      // 2f8: ldc_w 1028630362
      // 2fb: i2l
      // 2fc: ldc_w 1028630362
      // 2ff: i2l
      // 300: lxor
      // 301: l2i
      // 302: invokestatic com/nnpg/aliceclient/access/b/iD.k (ZIIIIIIIIII)[I
      // 305: pop
      // 306: ldc2_w -419271172
      // 309: l2i
      // 30a: ldc_w -2142341679
      // 30d: ixor
      // 30e: ldc2_w -1275198837
      // 311: l2i
      // 312: ldc_w -1672469058
      // 315: ixor
      // 316: imul
      // 317: ldc_w 1628451362
      // 31a: i2l
      // 31b: ldc_w 1195273733
      // 31e: i2l
      // 31f: lxor
      // 320: l2i
      // 321: isub
      // 322: ldc_w -1183169038
      // 325: i2l
      // 326: ldc_w 2548481
      // 329: i2l
      // 32a: lxor
      // 32b: l2i
      // 32c: ixor
      // 32d: istore 10
      // 32f: goto 148
      // 332: nop
      // 333: ldc2_w -1286710674
      // 336: l2i
      // 337: ldc_w -1286710906
      // 33a: ixor
      // 33b: ldc_w 1413995334
      // 33e: i2l
      // 33f: ldc_w 1413995332
      // 342: i2l
      // 343: lxor
      // 344: l2i
      // 345: ldc_w -186103900
      // 348: i2l
      // 349: ldc_w 186103899
      // 34c: i2l
      // 34d: lxor
      // 34e: l2i
      // 34f: invokestatic com/nnpg/aliceclient/access/b/bX.u (III)Z
      // 352: pop
      // 353: ldc_w -349453349
      // 356: i2l
      // 357: ldc_w 1040234139
      // 35a: i2l
      // 35b: lxor
      // 35c: l2i
      // 35d: istore 10
      // 35f: iload 10
      // 361: ldc2_w 1302184296
      // 364: l2i
      // 365: ldc_w -801147249
      // 368: ixor
      // 369: invokestatic com/nnpg/aliceclient/access/b/iJ.f (II)I
      // 36c: istore 10
      // 36e: goto 164
      // 371: pop
      // 372: aconst_null
      // 373: areturn
      // 374: ldc_w -689047855
      // 377: i2l
      // 378: ldc_w -689047845
      // 37b: i2l
      // 37c: lxor
      // 37d: l2i
      // 37e: ldc_w -1301855612
      // 381: i2l
      // 382: ldc_w -1301855612
      // 385: i2l
      // 386: lxor
      // 387: l2i
      // 388: ldc_w -276097394
      // 38b: i2l
      // 38c: ldc_w -276097396
      // 38f: i2l
      // 390: lxor
      // 391: l2i
      // 392: ldc_w 830659815
      // 395: i2l
      // 396: ldc_w 830659814
      // 399: i2l
      // 39a: lxor
      // 39b: l2i
      // 39c: ldc2_w -1729241346
      // 39f: l2i
      // 3a0: ldc_w -1729241345
      // 3a3: ixor
      // 3a4: ldc_w -1406172511
      // 3a7: i2l
      // 3a8: ldc_w 1406172506
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: invokestatic com/nnpg/aliceclient/access/b/eH.o (IZIIZI)I
      // 3b1: pop
      // 3b2: ldc2_w -116911667
      // 3b5: l2i
      // 3b6: ldc_w -116911666
      // 3b9: ixor
      // 3ba: invokestatic com/nnpg/aliceclient/access/b/eH.w (I)I
      // 3bd: pop
      // 3be: aconst_null
      // 3bf: areturn
      // 3c0: pop
      // 3c1: invokestatic com/nnpg/aliceclient/access/b/hu.g ()V
      // 3c4: aconst_null
      // 3c5: areturn
      // 3c6: aconst_null
      // 3c7: areturn
      // 3c8: pop
      // 3c9: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 3cc: bipush 55
      // 3ce: aaload
      // 3cf: bipush 32
      // 3d1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3d4: ldc2_w -2796620549308339038
      // 3d7: lxor
      // 3d8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3db: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 3de: bipush 65
      // 3e0: aaload
      // 3e1: bipush 32
      // 3e3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3e6: ldc2_w -6554857372656076623
      // 3e9: lxor
      // 3ea: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3ed: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 3f0: bipush 57
      // 3f2: aaload
      // 3f3: bipush 32
      // 3f5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3f8: ldc2_w -5426617136509188071
      // 3fb: lxor
      // 3fc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3ff: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 402: bipush 54
      // 404: aaload
      // 405: bipush 32
      // 407: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 40a: ldc2_w -5621413263750073389
      // 40d: lxor
      // 40e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 411: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 414: bipush 64
      // 416: aaload
      // 417: bipush 32
      // 419: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 41c: ldc2_w 6489586631884675910
      // 41f: lxor
      // 420: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 423: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 426: bipush 62
      // 428: aaload
      // 429: bipush 32
      // 42b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 42e: ldc2_w -4635710894924791082
      // 431: lxor
      // 432: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 435: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 438: bipush 66
      // 43a: aaload
      // 43b: bipush 32
      // 43d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 440: ldc2_w 317194110170879847
      // 443: lxor
      // 444: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 447: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 44a: bipush 56
      // 44c: aaload
      // 44d: bipush 32
      // 44f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 452: ldc2_w 296926995760293669
      // 455: lxor
      // 456: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 459: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 45c: bipush 58
      // 45e: aaload
      // 45f: bipush 32
      // 461: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 464: ldc2_w -7838501223085913922
      // 467: lxor
      // 468: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 46b: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 46e: bipush 61
      // 470: aaload
      // 471: bipush 32
      // 473: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 476: ldc2_w 461248045859607931
      // 479: lxor
      // 47a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 47d: invokestatic com/nnpg/aliceclient/access/b/ja.j (DDDDDDDDDD)Z
      // 480: pop
      // 481: aconst_null
      // 482: areturn
      // 483: aconst_null
      // 484: areturn
      // 485: ldc_w 466327986
      // 488: i2l
      // 489: ldc_w 897025867
      // 48c: i2l
      // 48d: lxor
      // 48e: l2i
      // 48f: istore 10
      // 491: iload 10
      // 493: ldc2_w 1583658714
      // 496: l2i
      // 497: ldc_w 40004285
      // 49a: ixor
      // 49b: invokestatic com/nnpg/aliceclient/access/b/iJ.g (II)I
      // 49e: istore 10
      // 4a0: goto 100
      // 4a3: ldc_w 713822995
      // 4a6: i2l
      // 4a7: ldc_w 1049554158
      // 4aa: i2l
      // 4ab: lxor
      // 4ac: l2i
      // 4ad: istore 10
      // 4af: iload 10
      // 4b1: ldc_w -401083072
      // 4b4: i2l
      // 4b5: ldc_w 1912696290
      // 4b8: i2l
      // 4b9: lxor
      // 4ba: l2i
      // 4bb: invokestatic com/nnpg/aliceclient/access/b/iJ.h (II)I
      // 4be: istore 10
      // 4c0: goto 100
      // 4c3: ldc_w -561312457
      // 4c6: i2l
      // 4c7: ldc_w 745511345
      // 4ca: i2l
      // 4cb: lxor
      // 4cc: l2i
      // 4cd: ldc2_w 1354142608
      // 4d0: l2i
      // 4d1: ldc_w -771885129
      // 4d4: ixor
      // 4d5: iadd
      // 4d6: ldc_w 2024478684
      // 4d9: i2l
      // 4da: ldc_w 892106165
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: ixor
      // 4e1: ldc_w 1721195304
      // 4e4: i2l
      // 4e5: ldc_w -2107216034
      // 4e8: i2l
      // 4e9: lxor
      // 4ea: l2i
      // 4eb: isub
      // 4ec: istore 10
      // 4ee: goto 100
      // 4f1: ldc_w -1943828980
      // 4f4: i2l
      // 4f5: ldc_w -702483700
      // 4f8: i2l
      // 4f9: lxor
      // 4fa: l2i
      // 4fb: istore 10
      // 4fd: iload 10
      // 4ff: ldc2_w -1347986712
      // 502: l2i
      // 503: ldc_w 979485129
      // 506: ixor
      // 507: invokestatic com/nnpg/aliceclient/access/b/iJ.i (II)I
      // 50a: istore 10
      // 50c: goto 100
      // 50f: ldc2_w 1133984261
      // 512: l2i
      // 513: ldc_w 1469433336
      // 516: ixor
      // 517: ldc_w -406064198
      // 51a: i2l
      // 51b: ldc_w -1845056981
      // 51e: i2l
      // 51f: lxor
      // 520: l2i
      // 521: isub
      // 522: ldc_w -427633974
      // 525: i2l
      // 526: ldc_w 1342401834
      // 529: i2l
      // 52a: lxor
      // 52b: l2i
      // 52c: iadd
      // 52d: istore 10
      // 52f: goto 100
      // 532: ldc2_w -875449016
      // 535: l2i
      // 536: ldc_w -476661465
      // 539: ixor
      // 53a: istore 10
      // 53c: iload 10
      // 53e: ldc2_w 344814227
      // 541: l2i
      // 542: ldc_w -2085894601
      // 545: ixor
      // 546: invokestatic com/nnpg/aliceclient/access/b/iJ.j (II)I
      // 549: istore 10
      // 54b: goto 130
      // 54e: ldc2_w -246516193
      // 551: l2i
      // 552: ldc_w 663366980
      // 555: ixor
      // 556: ldc2_w 2028887215
      // 559: l2i
      // 55a: ldc_w 1461823219
      // 55d: ixor
      // 55e: iadd
      // 55f: ldc_w 1364899370
      // 562: i2l
      // 563: ldc_w 1364899364
      // 566: i2l
      // 567: lxor
      // 568: l2i
      // 569: idiv
      // 56a: ldc2_w -829330497
      // 56d: l2i
      // 56e: ldc_w -1705098571
      // 571: ixor
      // 572: ixor
      // 573: istore 10
      // 575: goto 100
      // 578: ldc2_w -1594736868
      // 57b: l2i
      // 57c: ldc_w -1193965132
      // 57f: ixor
      // 580: istore 10
      // 582: iload 10
      // 584: ldc_w -327593529
      // 587: i2l
      // 588: ldc_w 2036357923
      // 58b: i2l
      // 58c: lxor
      // 58d: l2i
      // 58e: invokestatic com/nnpg/aliceclient/access/b/iJ.k (II)I
      // 591: istore 10
      // 593: goto 100
      // 596: ldc_w 382551625
      // 599: i2l
      // 59a: ldc_w -1073144558
      // 59d: i2l
      // 59e: lxor
      // 59f: l2i
      // 5a0: ldc2_w 1965713207
      // 5a3: l2i
      // 5a4: ldc_w 1524997483
      // 5a7: ixor
      // 5a8: iadd
      // 5a9: ldc2_w -61488139
      // 5ac: l2i
      // 5ad: ldc_w -61488133
      // 5b0: ixor
      // 5b1: idiv
      // 5b2: ldc_w 1422862602
      // 5b5: ixor
      // 5b6: istore 10
      // 5b8: goto 100
      // 5bb: ldc_w -222793061
      // 5be: i2l
      // 5bf: ldc_w -1953827512
      // 5c2: i2l
      // 5c3: lxor
      // 5c4: l2i
      // 5c5: ldc2_w 2083884294
      // 5c8: l2i
      // 5c9: ldc_w 1176499373
      // 5cc: ixor
      // 5cd: imul
      // 5ce: ldc_w 1336626026
      // 5d1: i2l
      // 5d2: ldc_w 1336626031
      // 5d5: i2l
      // 5d6: lxor
      // 5d7: l2i
      // 5d8: idiv
      // 5d9: ldc_w -1768293098
      // 5dc: i2l
      // 5dd: ldc_w -102026675
      // 5e0: i2l
      // 5e1: lxor
      // 5e2: l2i
      // 5e3: imul
      // 5e4: ldc2_w -486457468
      // 5e7: l2i
      // 5e8: ldc_w 459278810
      // 5eb: ixor
      // 5ec: isub
      // 5ed: istore 10
      // 5ef: goto 100
      // 5f2: ldc_w 2029655705
      // 5f5: i2l
      // 5f6: ldc_w -1813855387
      // 5f9: i2l
      // 5fa: lxor
      // 5fb: l2i
      // 5fc: istore 10
      // 5fe: iload 10
      // 600: ldc2_w 1777195519
      // 603: l2i
      // 604: ldc_w -1708930299
      // 607: ixor
      // 608: invokestatic com/nnpg/aliceclient/access/b/iJ.l (II)I
      // 60b: istore 10
      // 60d: goto 164
      // 610: ldc_w 643206739
      // 613: i2l
      // 614: ldc_w -945409243
      // 617: i2l
      // 618: lxor
      // 619: l2i
      // 61a: istore 10
      // 61c: iload 10
      // 61e: ldc2_w -359181573
      // 621: l2i
      // 622: ldc_w 1931395012
      // 625: ixor
      // 626: invokestatic com/nnpg/aliceclient/access/b/iJ.m (II)I
      // 629: istore 10
      // 62b: goto 164
      // 62e: ldc2_w -897252778
      // 631: l2i
      // 632: ldc_w -1072127381
      // 635: ixor
      // 636: ldc2_w -1150025355
      // 639: l2i
      // 63a: ldc_w -781877454
      // 63d: ixor
      // 63e: ixor
      // 63f: ldc_w -397813742
      // 642: i2l
      // 643: ldc_w 1335085068
      // 646: i2l
      // 647: lxor
      // 648: l2i
      // 649: ixor
      // 64a: ldc_w -369177870
      // 64d: i2l
      // 64e: ldc_w 676417765
      // 651: i2l
      // 652: lxor
      // 653: l2i
      // 654: imul
      // 655: ldc_w -486367249
      // 658: i2l
      // 659: ldc_w -486367252
      // 65c: i2l
      // 65d: lxor
      // 65e: l2i
      // 65f: idiv
      // 660: ldc_w -2027497894
      // 663: i2l
      // 664: ldc_w 128565896
      // 667: i2l
      // 668: lxor
      // 669: l2i
      // 66a: ixor
      // 66b: istore 10
      // 66d: goto 164
      // 670: ldc2_w -538939734
      // 673: l2i
      // 674: ldc_w -713175401
      // 677: ixor
      // 678: istore 10
      // 67a: iload 10
      // 67c: ldc2_w -523559914
      // 67f: l2i
      // 680: ldc_w -678530815
      // 683: ixor
      // 684: invokestatic com/nnpg/aliceclient/access/b/iJ.n (II)I
      // 687: istore 10
      // 689: goto 164
      // 68c: ldc_w -1414882291
      // 68f: i2l
      // 690: ldc_w 1371222372
      // 693: i2l
      // 694: lxor
      // 695: l2i
      // 696: ldc_w -875646160
      // 699: i2l
      // 69a: ldc_w -875646149
      // 69d: i2l
      // 69e: lxor
      // 69f: l2i
      // 6a0: idiv
      // 6a1: ldc2_w 2131569984
      // 6a4: l2i
      // 6a5: ldc_w -65590110
      // 6a8: ixor
      // 6a9: isub
      // 6aa: ldc2_w 473830996
      // 6ad: l2i
      // 6ae: ldc_w -1911707279
      // 6b1: ixor
      // 6b2: iadd
      // 6b3: ldc_w 198744938
      // 6b6: i2l
      // 6b7: ldc_w -260531023
      // 6ba: i2l
      // 6bb: lxor
      // 6bc: l2i
      // 6bd: iadd
      // 6be: istore 10
      // 6c0: goto 19c
      // 6c3: ldc_w 1770640725
      // 6c6: i2l
      // 6c7: ldc_w 691625125
      // 6ca: i2l
      // 6cb: lxor
      // 6cc: l2i
      // 6cd: ldc2_w 1897632320
      // 6d0: l2i
      // 6d1: ldc_w 517074064
      // 6d4: ixor
      // 6d5: invokestatic java/lang/Math.max (II)I
      // 6d8: ldc_w 1807492962
      // 6db: i2l
      // 6dc: ldc_w 240772137
      // 6df: i2l
      // 6e0: lxor
      // 6e1: l2i
      // 6e2: ixor
      // 6e3: istore 10
      // 6e5: goto 19c
      // 6e8: ldc_w 2083631728
      // 6eb: i2l
      // 6ec: ldc_w 1990988365
      // 6ef: i2l
      // 6f0: lxor
      // 6f1: l2i
      // 6f2: istore 10
      // 6f4: iload 10
      // 6f6: ldc_w -965560415
      // 6f9: i2l
      // 6fa: ldc_w 1319196989
      // 6fd: i2l
      // 6fe: lxor
      // 6ff: l2i
      // 700: invokestatic com/nnpg/aliceclient/access/b/iJ.o (II)I
      // 703: istore 10
      // 705: goto 164
      // 708: ldc2_w -131103805
      // 70b: l2i
      // 70c: ldc_w -223206402
      // 70f: ixor
      // 710: istore 10
      // 712: iload 10
      // 714: ldc_w 1775563524
      // 717: i2l
      // 718: ldc_w -1076527365
      // 71b: i2l
      // 71c: lxor
      // 71d: l2i
      // 71e: invokestatic com/nnpg/aliceclient/access/b/iJ.p (II)I
      // 721: istore 10
      // 723: goto 164
      // 726: ldc_w 1766433593
      // 729: ldc2_w -1344078644
      // 72c: l2i
      // 72d: ldc_w -1940475725
      // 730: ixor
      // 731: imul
      // 732: ldc2_w 2145738692
      // 735: l2i
      // 736: ldc_w -2088626078
      // 739: ixor
      // 73a: ixor
      // 73b: istore 10
      // 73d: goto 1d0
      // 740: ldc_w 1660487313
      // 743: ldc_w -1699909207
      // 746: i2l
      // 747: ldc_w -817671364
      // 74a: i2l
      // 74b: lxor
      // 74c: l2i
      // 74d: imul
      // 74e: ldc2_w 1177608451
      // 751: l2i
      // 752: ldc_w 1664510356
      // 755: ixor
      // 756: invokestatic java/lang/Math.max (II)I
      // 759: ldc_w 1786165630
      // 75c: i2l
      // 75d: ldc_w -461720742
      // 760: i2l
      // 761: lxor
      // 762: l2i
      // 763: isub
      // 764: ldc2_w 769610119
      // 767: l2i
      // 768: ldc_w 1971624690
      // 76b: ixor
      // 76c: imul
      // 76d: ldc2_w -1590783267
      // 770: l2i
      // 771: ldc_w 1661258349
      // 774: ixor
      // 775: isub
      // 776: istore 10
      // 778: goto 1d0
      // 77b: ldc_w -1846062966
      // 77e: i2l
      // 77f: ldc_w -121703501
      // 782: i2l
      // 783: lxor
      // 784: l2i
      // 785: ldc_w 804805698
      // 788: i2l
      // 789: ldc_w 206311485
      // 78c: i2l
      // 78d: lxor
      // 78e: l2i
      // 78f: imul
      // 790: ldc2_w -1875514236
      // 793: l2i
      // 794: ldc_w 1817357090
      // 797: ixor
      // 798: ixor
      // 799: istore 10
      // 79b: goto 1d0
      // 79e: ldc_w -1807492433
      // 7a1: i2l
      // 7a2: ldc_w -51711675
      // 7a5: i2l
      // 7a6: lxor
      // 7a7: l2i
      // 7a8: istore 10
      // 7aa: iload 10
      // 7ac: ldc2_w -1432187458
      // 7af: l2i
      // 7b0: ldc_w -450506827
      // 7b3: ixor
      // 7b4: invokestatic com/nnpg/aliceclient/access/b/iJ.q (II)I
      // 7b7: istore 10
      // 7b9: goto 1d0
      // 7bc: ldc_w 104965494
      // 7bf: i2l
      // 7c0: ldc_w 1862796879
      // 7c3: i2l
      // 7c4: lxor
      // 7c5: l2i
      // 7c6: ldc2_w -1358197652
      // 7c9: l2i
      // 7ca: ldc_w -1933590509
      // 7cd: ixor
      // 7ce: imul
      // 7cf: ldc_w 119470568
      // 7d2: i2l
      // 7d3: ldc_w -75907506
      // 7d6: i2l
      // 7d7: lxor
      // 7d8: l2i
      // 7d9: ixor
      // 7da: istore 10
      // 7dc: goto 1d0
      // 7df: ldc_w -228491883
      // 7e2: i2l
      // 7e3: ldc_w 399516198
      // 7e6: i2l
      // 7e7: lxor
      // 7e8: l2i
      // 7e9: istore 10
      // 7eb: iload 10
      // 7ed: ldc_w 138696437
      // 7f0: i2l
      // 7f1: ldc_w 2021561389
      // 7f4: i2l
      // 7f5: lxor
      // 7f6: l2i
      // 7f7: invokestatic com/nnpg/aliceclient/access/b/iJ.r (II)I
      // 7fa: istore 10
      // 7fc: goto 1f0
      // 7ff: ldc2_w -872746243
      // 802: l2i
      // 803: ldc_w 53428770
      // 806: ixor
      // 807: istore 10
      // 809: iload 10
      // 80b: ldc_w 279252927
      // 80e: i2l
      // 80f: ldc_w 951071475
      // 812: i2l
      // 813: lxor
      // 814: l2i
      // 815: invokestatic com/nnpg/aliceclient/access/b/iJ.s (II)I
      // 818: istore 10
      // 81a: goto 208
      // 81d: ldc_w -106016312
      // 820: i2l
      // 821: ldc_w -988290473
      // 824: i2l
      // 825: lxor
      // 826: l2i
      // 827: istore 10
      // 829: iload 10
      // 82b: ldc_w 872477076
      // 82e: i2l
      // 82f: ldc_w 1096547086
      // 832: i2l
      // 833: lxor
      // 834: l2i
      // 835: invokestatic com/nnpg/aliceclient/access/b/iJ.t (II)I
      // 838: istore 10
      // 83a: goto 148
      // 83d: ldc_w 1578989985
      // 840: i2l
      // 841: ldc_w 1376896712
      // 844: i2l
      // 845: lxor
      // 846: l2i
      // 847: ldc_w -1541942621
      // 84a: i2l
      // 84b: ldc_w -1541942618
      // 84e: i2l
      // 84f: lxor
      // 850: l2i
      // 851: idiv
      // 852: ldc_w -1724288954
      // 855: i2l
      // 856: ldc_w -1781598181
      // 859: i2l
      // 85a: lxor
      // 85b: l2i
      // 85c: isub
      // 85d: istore 10
      // 85f: goto 184
      // 862: ldc_w -1252209339
      // 865: i2l
      // 866: ldc_w -949952922
      // 869: i2l
      // 86a: lxor
      // 86b: l2i
      // 86c: ldc_w -315726781
      // 86f: i2l
      // 870: ldc_w 1706006124
      // 873: i2l
      // 874: lxor
      // 875: l2i
      // 876: isub
      // 877: ldc_w -88445375
      // 87a: i2l
      // 87b: ldc_w 973139116
      // 87e: i2l
      // 87f: lxor
      // 880: l2i
      // 881: isub
      // 882: ldc_w -1846670272
      // 885: i2l
      // 886: ldc_w 254476848
      // 889: i2l
      // 88a: lxor
      // 88b: l2i
      // 88c: isub
      // 88d: istore 10
      // 88f: goto 1b8
      // 892: ldc2_w -341106096
      // 895: l2i
      // 896: ldc_w -1126771299
      // 899: ixor
      // 89a: ldc_w -406977928
      // 89d: i2l
      // 89e: ldc_w 1467722977
      // 8a1: i2l
      // 8a2: lxor
      // 8a3: l2i
      // 8a4: imul
      // 8a5: ldc_w 294251947
      // 8a8: i2l
      // 8a9: ldc_w -267746800
      // 8ac: i2l
      // 8ad: lxor
      // 8ae: l2i
      // 8af: imul
      // 8b0: ldc2_w -805531718
      // 8b3: l2i
      // 8b4: ldc_w -805531723
      // 8b7: ixor
      // 8b8: idiv
      // 8b9: ldc_w 1239429165
      // 8bc: i2l
      // 8bd: ldc_w -1264092079
      // 8c0: i2l
      // 8c1: lxor
      // 8c2: l2i
      // 8c3: isub
      // 8c4: istore 10
      // 8c6: goto 148
      // try (47 -> 56): 941 java/io/IOException
      // try (47 -> 56): 941 java/lang/RuntimeException
      // try (47 -> 56): 941 java/lang/Error
      // try (59 -> 62): 958 java/lang/Throwable
      // try (68 -> 72): 980 java/lang/Throwable
      // try (30 -> 46): 1009 null
      // try (47 -> 97): 1009 null
      // try (98 -> 102): 1009 null
   }

   public CompletionStage<Boolean> f(Executor var1, String var2, String var3, String var4, String var5, List<String> var6, String var7, long var8) {
      return this.g(var1, var2, var3, var4, var5, var6, var7, var8, null, Long.parseUnsignedLong("8tp3hei5i3ula", 32) ^ -8150264680269350230L);
   }

   public CompletionStage<Boolean> g(
      Executor param1, String param2, String param3, String param4, String param5, List<String> param6, String param7, long param8, ga param10, long param11
   ) {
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
      // 000: ldc_w 839866256
      // 003: i2l
      // 004: ldc_w 57434948
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -807365112
      // 00d: l2i
      // 00e: ldc_w 1185103902
      // 011: ixor
      // 012: iadd
      // 013: ldc_w 1948347401
      // 016: i2l
      // 017: ldc_w -1281630392
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: isub
      // 01e: istore 18
      // 020: goto 15a
      // 023: aload 1
      // 024: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 027: bipush 27
      // 029: aaload
      // 02a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02d: pop
      // 02e: aload 6
      // 030: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 033: astore 13
      // 035: aload 0
      // 036: getfield com/nnpg/aliceclient/access/b/nO.h Ljava/lang/Object;
      // 039: dup
      // 03a: astore 16
      // 03c: monitorenter
      // 03d: goto 3c7
      // 040: aload 0
      // 041: getfield com/nnpg/aliceclient/access/b/nO.j Z
      // 044: ifeq 3e7
      // 047: goto 407
      // 04a: ldc2_w -348061971
      // 04d: l2i
      // 04e: ldc_w -348061971
      // 051: ixor
      // 052: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 055: invokestatic java/util/concurrent/CompletableFuture.completedFuture (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
      // 058: aload 16
      // 05a: monitorexit
      // 05b: goto 435
      // 05e: areturn
      // 05f: aload 0
      // 060: dup
      // 061: getfield com/nnpg/aliceclient/access/b/nO.i J
      // 064: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 067: bipush 34
      // 069: aaload
      // 06a: bipush 32
      // 06c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 06f: ldc2_w 1902468144002773467
      // 072: lxor
      // 073: ladd
      // 074: dup2_x1
      // 075: putfield com/nnpg/aliceclient/access/b/nO.i J
      // 078: lstore 14
      // 07a: aload 16
      // 07c: monitorexit
      // 07d: goto 453
      // 080: nop
      // 081: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 084: bipush 33
      // 086: aaload
      // 087: bipush 32
      // 089: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08c: ldc2_w 1008106478977791251
      // 08f: lxor
      // 090: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 093: ldc_w -742107443
      // 096: i2l
      // 097: ldc_w 742107442
      // 09a: i2l
      // 09b: lxor
      // 09c: l2i
      // 09d: ldc2_w 1680334339
      // 0a0: l2i
      // 0a1: ldc_w 1680334339
      // 0a4: ixor
      // 0a5: ldc_w 405685304
      // 0a8: i2l
      // 0a9: ldc_w 405685305
      // 0ac: i2l
      // 0ad: lxor
      // 0ae: l2i
      // 0af: invokestatic com/nnpg/aliceclient/access/b/x.i (DIZI)Ljava/lang/Integer;
      // 0b2: pop
      // 0b3: ldc_w 1480015942
      // 0b6: i2l
      // 0b7: ldc_w -1480018063
      // 0ba: i2l
      // 0bb: lxor
      // 0bc: l2i
      // 0bd: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 0c0: bipush 37
      // 0c2: aaload
      // 0c3: bipush 32
      // 0c5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0c8: ldc2_w -404078139038401251
      // 0cb: lxor
      // 0cc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0cf: dconst_0
      // 0d0: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 0d3: bipush 38
      // 0d5: aaload
      // 0d6: bipush 32
      // 0d8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0db: ldc2_w 737294467493782013
      // 0de: lxor
      // 0df: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0e2: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 0e5: bipush 39
      // 0e7: aaload
      // 0e8: bipush 32
      // 0ea: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ed: ldc2_w -2086868439542832210
      // 0f0: lxor
      // 0f1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0f4: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 0f7: bipush 36
      // 0f9: aaload
      // 0fa: bipush 32
      // 0fc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ff: ldc2_w 8730671956542953216
      // 102: lxor
      // 103: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 106: invokestatic com/nnpg/aliceclient/access/b/cF.d (IDDDDD)[D
      // 109: pop
      // 10a: goto 471
      // 10d: astore 17
      // 10f: aload 16
      // 111: monitorexit
      // 112: goto 494
      // 115: aload 17
      // 117: athrow
      // 118: new java/util/concurrent/CompletableFuture
      // 11b: dup
      // 11c: invokespecial java/util/concurrent/CompletableFuture.<init> ()V
      // 11f: astore 16
      // 121: goto 4d6
      // 124: aload 1
      // 125: aload 0
      // 126: lload 14
      // 128: aload 16
      // 12a: aload 2
      // 12b: aload 3
      // 12c: aload 4
      // 12e: aload 5
      // 130: aload 13
      // 132: aload 7
      // 134: lload 8
      // 136: aload 10
      // 138: lload 11
      // 13a: invokedynamic run (Lcom/nnpg/aliceclient/access/b/nO;JLjava/util/concurrent/CompletableFuture;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLcom/nnpg/aliceclient/access/b/ga;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/nO.r (JLjava/util/concurrent/CompletableFuture;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLcom/nnpg/aliceclient/access/b/ga;J)V, ()V ]
      // 13f: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 144: goto 4f4
      // 147: goto 52b
      // 14a: astore 17
      // 14c: aload 0
      // 14d: lload 14
      // 14f: aload 17
      // 151: invokevirtual com/nnpg/aliceclient/access/b/nO.i (JLjava/lang/Throwable;)V
      // 154: aload 17
      // 156: athrow
      // 157: aload 16
      // 159: areturn
      // 15a: iload 18
      // 15c: tableswitch -313 -219392087 -219392086 -313 212
      // 174: iload 18
      // 176: tableswitch -310 1441324474 1441324477 -300 -310 -279 239
      // 194: iload 18
      // 196: tableswitch -312 -519000399 -519000398 -312 325
      // 1ac: iload 18
      // 1ae: tableswitch -164 629139187 629139189 -150 -164 -302
      // 1c8: iload 18
      // 1ca: tableswitch -189 -1972691475 -1972691474 -189 276
      // 1e0: iload 18
      // 1e2: tableswitch -205 584567800 584567801 317 -205
      // 1f8: iload 18
      // 1fa: tableswitch -214 -1168630631 -1168630628 -163 -179 -214 296
      // 218: iload 18
      // 21a: tableswitch -208 258413517 258413518 -208 386
      // 230: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 233: bipush 29
      // 235: aaload
      // 236: bipush 32
      // 238: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23b: ldc2_w -4531259564051109309
      // 23e: lxor
      // 23f: ldc_w -1730009052
      // 242: i2l
      // 243: ldc_w -1730009052
      // 246: i2l
      // 247: lxor
      // 248: l2i
      // 249: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.finishEmergencyMainhandBridgeClick (JZ)Z
      // 24c: pop
      // 24d: ldc_w 1779699147
      // 250: i2l
      // 251: ldc_w 1779699150
      // 254: i2l
      // 255: lxor
      // 256: l2i
      // 257: ldc2_w -186601675
      // 25a: l2i
      // 25b: ldc_w -186601673
      // 25e: ixor
      // 25f: invokestatic com/nnpg/aliceclient/access/b/jT.p (II)I
      // 262: pop
      // 263: aconst_null
      // 264: areturn
      // 265: nop
      // 266: ldc2_w 36314376
      // 269: l2i
      // 26a: ldc_w 36314848
      // 26d: ixor
      // 26e: ldc2_w 1076534769
      // 271: l2i
      // 272: ldc_w -1076534770
      // 275: ixor
      // 276: ldc_w 1084919092
      // 279: i2l
      // 27a: ldc_w 1084919092
      // 27d: i2l
      // 27e: lxor
      // 27f: l2i
      // 280: ldc2_w -522764221
      // 283: l2i
      // 284: ldc_w 522764220
      // 287: ixor
      // 288: ldc2_w -523372960
      // 28b: l2i
      // 28c: ldc_w -523372960
      // 28f: ixor
      // 290: ldc2_w -1499877098
      // 293: l2i
      // 294: ldc_w -1499877097
      // 297: ixor
      // 298: ldc_w -492123987
      // 29b: i2l
      // 29c: ldc_w -492124078
      // 29f: i2l
      // 2a0: lxor
      // 2a1: l2i
      // 2a2: ldc2_w 1583209054
      // 2a5: l2i
      // 2a6: ldc_w 1583209054
      // 2a9: ixor
      // 2aa: ldc2_w -510462974
      // 2ad: l2i
      // 2ae: ldc_w -510462975
      // 2b1: ixor
      // 2b2: ldc_w -659062622
      // 2b5: i2l
      // 2b6: ldc_w -659062595
      // 2b9: i2l
      // 2ba: lxor
      // 2bb: l2i
      // 2bc: invokestatic com/nnpg/aliceclient/access/b/vE.o (IIIIIIIIII)Z
      // 2bf: pop
      // 2c0: invokestatic com/nnpg/aliceclient/access/b/hF.a ()Ljava/lang/String;
      // 2c3: pop
      // 2c4: ldc2_w 1398303282
      // 2c7: l2i
      // 2c8: ldc_w -1532583661
      // 2cb: ixor
      // 2cc: istore 18
      // 2ce: iload 18
      // 2d0: ldc_w 1563891783
      // 2d3: invokestatic com/nnpg/aliceclient/access/b/iJ.C (II)I
      // 2d6: istore 18
      // 2d8: goto 174
      // 2db: pop
      // 2dc: aconst_null
      // 2dd: areturn
      // 2de: pop
      // 2df: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 2e2: bipush 28
      // 2e4: aaload
      // 2e5: bipush 32
      // 2e7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ea: ldc2_w 1755376110095566859
      // 2ed: lxor
      // 2ee: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f1: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 2f4: bipush 32
      // 2f6: aaload
      // 2f7: bipush 32
      // 2f9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2fc: ldc2_w -1888694403456964959
      // 2ff: lxor
      // 300: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 303: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 306: bipush 30
      // 308: aaload
      // 309: bipush 32
      // 30b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 30e: ldc2_w 6437882397101812925
      // 311: lxor
      // 312: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 315: invokestatic com/nnpg/aliceclient/access/b/nk.s (DDD)Z
      // 318: pop
      // 319: invokestatic com/nnpg/aliceclient/access/b/sC.t ()Z
      // 31c: pop
      // 31d: aconst_null
      // 31e: areturn
      // 31f: nop
      // 320: aconst_null
      // 321: athrow
      // 322: nop
      // 323: ldc_w -1293967309
      // 326: i2l
      // 327: ldc_w -1293967310
      // 32a: i2l
      // 32b: lxor
      // 32c: l2i
      // 32d: ldc_w 2102640233
      // 330: i2l
      // 331: ldc_w 2102640235
      // 334: i2l
      // 335: lxor
      // 336: l2i
      // 337: invokestatic com/nnpg/aliceclient/access/b/w.c (II)Z
      // 33a: pop
      // 33b: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 33e: bipush 31
      // 340: aaload
      // 341: bipush 32
      // 343: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 346: ldc2_w -731971642152043504
      // 349: lxor
      // 34a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 34d: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 350: bipush 35
      // 352: aaload
      // 353: bipush 32
      // 355: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 358: ldc2_w 7098697112239522018
      // 35b: lxor
      // 35c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 35f: ldc_w -292552570
      // 362: i2l
      // 363: ldc_w -292552572
      // 366: i2l
      // 367: lxor
      // 368: l2i
      // 369: ldc2_w -1382135025
      // 36c: l2i
      // 36d: ldc_w -1382135030
      // 370: ixor
      // 371: ldc2_w -89455002
      // 374: l2i
      // 375: ldc_w -89455002
      // 378: ixor
      // 379: ldc_w 463752686
      // 37c: i2l
      // 37d: ldc_w 463752593
      // 380: i2l
      // 381: lxor
      // 382: l2i
      // 383: ldc_w -81314603
      // 386: i2l
      // 387: ldc_w -81314608
      // 38a: i2l
      // 38b: lxor
      // 38c: l2i
      // 38d: ldc2_w 1672838056
      // 390: l2i
      // 391: ldc_w -1672838057
      // 394: ixor
      // 395: invokestatic com/nnpg/aliceclient/access/b/iC.B (DDIIIIII)I
      // 398: pop
      // 399: goto 157
      // 39c: pop
      // 39d: ldc2_w -190906538
      // 3a0: l2i
      // 3a1: ldc_w -1264648362
      // 3a4: ixor
      // 3a5: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 3a8: ldc2_w 2019997895
      // 3ab: l2i
      // 3ac: ldc_w 1206302919
      // 3af: ixor
      // 3b0: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 3b3: invokestatic com/nnpg/aliceclient/access/b/pc.k (FF)[D
      // 3b6: pop
      // 3b7: ldc_w 155365804
      // 3ba: i2l
      // 3bb: ldc_w -155365805
      // 3be: i2l
      // 3bf: lxor
      // 3c0: l2i
      // 3c1: invokestatic com/nnpg/aliceclient/access/b/jA.c (I)Z
      // 3c4: pop
      // 3c5: aconst_null
      // 3c6: areturn
      // 3c7: ldc_w 1515457745
      // 3ca: i2l
      // 3cb: ldc_w -1572159163
      // 3ce: i2l
      // 3cf: lxor
      // 3d0: l2i
      // 3d1: istore 18
      // 3d3: iload 18
      // 3d5: ldc_w 1330781095
      // 3d8: i2l
      // 3d9: ldc_w 1927034579
      // 3dc: i2l
      // 3dd: lxor
      // 3de: l2i
      // 3df: invokestatic com/nnpg/aliceclient/access/b/iJ.D (II)I
      // 3e2: istore 18
      // 3e4: goto 174
      // 3e7: ldc_w 1208969424
      // 3ea: i2l
      // 3eb: ldc_w -1342695044
      // 3ee: i2l
      // 3ef: lxor
      // 3f0: l2i
      // 3f1: istore 18
      // 3f3: iload 18
      // 3f5: ldc_w 1274470652
      // 3f8: i2l
      // 3f9: ldc_w 1234744943
      // 3fc: i2l
      // 3fd: lxor
      // 3fe: l2i
      // 3ff: invokestatic com/nnpg/aliceclient/access/b/iJ.E (II)I
      // 402: istore 18
      // 404: goto 174
      // 407: ldc2_w 2120237019
      // 40a: l2i
      // 40b: ldc_w -2127423757
      // 40e: ixor
      // 40f: ldc_w 956849215
      // 412: i2l
      // 413: ldc_w 451002795
      // 416: i2l
      // 417: lxor
      // 418: l2i
      // 419: iadd
      // 41a: ldc2_w 1960743232
      // 41d: l2i
      // 41e: ldc_w 991273694
      // 421: ixor
      // 422: invokestatic java/lang/Math.max (II)I
      // 425: ldc_w -592513149
      // 428: i2l
      // 429: ldc_w -963831385
      // 42c: i2l
      // 42d: lxor
      // 42e: l2i
      // 42f: ixor
      // 430: istore 18
      // 432: goto 174
      // 435: ldc_w -1210111308
      // 438: i2l
      // 439: ldc_w 1125521406
      // 43c: i2l
      // 43d: lxor
      // 43e: l2i
      // 43f: istore 18
      // 441: iload 18
      // 443: ldc2_w -539182141
      // 446: l2i
      // 447: ldc_w 1737247840
      // 44a: ixor
      // 44b: invokestatic com/nnpg/aliceclient/access/b/iJ.F (II)I
      // 44e: istore 18
      // 450: goto 194
      // 453: ldc2_w 1317783829
      // 456: l2i
      // 457: ldc_w 388983679
      // 45a: ixor
      // 45b: istore 18
      // 45d: iload 18
      // 45f: ldc_w -485702374
      // 462: i2l
      // 463: ldc_w -399693470
      // 466: i2l
      // 467: lxor
      // 468: l2i
      // 469: invokestatic com/nnpg/aliceclient/access/b/iJ.G (II)I
      // 46c: istore 18
      // 46e: goto 1ac
      // 471: ldc2_w -1265132572
      // 474: l2i
      // 475: ldc_w -831532901
      // 478: ixor
      // 479: ldc_w -1108540990
      // 47c: i2l
      // 47d: ldc_w 1059653101
      // 480: i2l
      // 481: lxor
      // 482: l2i
      // 483: invokestatic java/lang/Math.max (II)I
      // 486: ldc2_w -226820901
      // 489: l2i
      // 48a: ldc_w -1493002153
      // 48d: ixor
      // 48e: isub
      // 48f: istore 18
      // 491: goto 1ac
      // 494: ldc2_w 2143731118
      // 497: l2i
      // 498: ldc_w -45851401
      // 49b: ixor
      // 49c: ldc_w -590166621
      // 49f: i2l
      // 4a0: ldc_w 1500929784
      // 4a3: i2l
      // 4a4: lxor
      // 4a5: l2i
      // 4a6: imul
      // 4a7: ldc_w -722844418
      // 4aa: i2l
      // 4ab: ldc_w 1606044850
      // 4ae: i2l
      // 4af: lxor
      // 4b0: l2i
      // 4b1: ixor
      // 4b2: ldc2_w -1127056985
      // 4b5: l2i
      // 4b6: ldc_w 689621231
      // 4b9: ixor
      // 4ba: invokestatic java/lang/Math.max (II)I
      // 4bd: ldc_w 67483865
      // 4c0: i2l
      // 4c1: ldc_w 67483857
      // 4c4: i2l
      // 4c5: lxor
      // 4c6: l2i
      // 4c7: idiv
      // 4c8: ldc2_w 165533152
      // 4cb: l2i
      // 4cc: ldc_w 574601435
      // 4cf: ixor
      // 4d0: iadd
      // 4d1: istore 18
      // 4d3: goto 1e0
      // 4d6: ldc2_w 1626160396
      // 4d9: l2i
      // 4da: ldc_w -524825946
      // 4dd: ixor
      // 4de: istore 18
      // 4e0: iload 18
      // 4e2: ldc_w 64662384
      // 4e5: i2l
      // 4e6: ldc_w 860597497
      // 4e9: i2l
      // 4ea: lxor
      // 4eb: l2i
      // 4ec: invokestatic com/nnpg/aliceclient/access/b/iJ.H (II)I
      // 4ef: istore 18
      // 4f1: goto 1f8
      // 4f4: ldc_w -524456436
      // 4f7: i2l
      // 4f8: ldc_w -574705810
      // 4fb: i2l
      // 4fc: lxor
      // 4fd: l2i
      // 4fe: ldc_w -2119764548
      // 501: i2l
      // 502: ldc_w -1431185301
      // 505: i2l
      // 506: lxor
      // 507: l2i
      // 508: imul
      // 509: ldc2_w -1254224820
      // 50c: l2i
      // 50d: ldc_w 451945713
      // 510: ixor
      // 511: ixor
      // 512: ldc2_w 638288273
      // 515: l2i
      // 516: ldc_w -1071488172
      // 519: ixor
      // 51a: imul
      // 51b: ldc_w 1843939208
      // 51e: i2l
      // 51f: ldc_w 1217682669
      // 522: i2l
      // 523: lxor
      // 524: l2i
      // 525: isub
      // 526: istore 18
      // 528: goto 1f8
      // 52b: ldc_w -151060924
      // 52e: i2l
      // 52f: ldc_w 669718616
      // 532: i2l
      // 533: lxor
      // 534: l2i
      // 535: istore 18
      // 537: iload 18
      // 539: ldc_w -1109489153
      // 53c: i2l
      // 53d: ldc_w -1839984187
      // 540: i2l
      // 541: lxor
      // 542: l2i
      // 543: invokestatic com/nnpg/aliceclient/access/b/iJ.I (II)I
      // 546: istore 18
      // 548: goto 1f8
      // 54b: ldc_w -1930161705
      // 54e: istore 18
      // 550: iload 18
      // 552: ldc2_w -806771629
      // 555: l2i
      // 556: ldc_w 1894082541
      // 559: ixor
      // 55a: invokestatic com/nnpg/aliceclient/access/b/iJ.J (II)I
      // 55d: istore 18
      // 55f: goto 1c8
      // 562: ldc_w -495241251
      // 565: i2l
      // 566: ldc_w -1232658559
      // 569: i2l
      // 56a: lxor
      // 56b: l2i
      // 56c: ldc2_w 288254042
      // 56f: l2i
      // 570: ldc_w -1635067829
      // 573: ixor
      // 574: imul
      // 575: ldc_w 2029432523
      // 578: i2l
      // 579: ldc_w -1967420068
      // 57c: i2l
      // 57d: lxor
      // 57e: l2i
      // 57f: imul
      // 580: ldc_w -2020225719
      // 583: iadd
      // 584: istore 18
      // 586: goto 218
      // try (35 -> 48): 610 null
      // try (49 -> 66): 610 null
      // try (135 -> 139): 610 null
      // try (146 -> 162): 620 java/util/concurrent/RejectedExecutionException
   }

   private static void h(ga var0, long var1, bI var3) {
      int var5 = Math.max(587237643 + (-1017600236) ^ 1387822072, -1014520116)
         - (662416391);

      while (true) {
         switch (var5) {
            case -1676936508:
               throw null;
            case -1676936507:
            default:
               if (var0 == null) {
                  var5 = -1774895274;
                  var5 = iJ.w(var5, -958351621);
               } else {
                  var5 = -1186889381;
                  var5 = iJ.v(var5, 966614773);
               }
               break;
            case -1676936506:
               return;
            case -1676936505:
               return;
            case -1676936504:
               try {
                  var0.d(var1, var3);
               } catch (Throwable var6) {
                  var5 = (Math.max(-1329880375, 651521864) - -518607899)
                        * -1090939171
                     - 1238501121;
                  switch (var5) {
                     case 933472117:
                        throw null;
                     case 933472118:
                     default:
                        a.log(Level.WARNING, "Payload progress update failed");
                        var5 = -608170949 * -1376596689
                           + (188251377);
                        continue;
                  }
               }

               var5 = (-1266423678) / (3) ^ 2061326367;
               break;
            case -1676936503:
               var5 = -608170949 * (-1376596689) + 188251377;
         }
      }
   }

   private void i(long param1, Throwable param3) {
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
      // 000: ldc_w 717040733
      // 003: i2l
      // 004: ldc_w -1502446048
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w 157852968
      // 00d: i2l
      // 00e: ldc_w -78021966
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: invokestatic java/lang/Math.max (II)I
      // 017: ldc2_w 1237457321
      // 01a: l2i
      // 01b: ldc_w 433627965
      // 01e: ixor
      // 01f: ixor
      // 020: ldc_w 1688435314
      // 023: i2l
      // 024: ldc_w -727460835
      // 027: i2l
      // 028: lxor
      // 029: l2i
      // 02a: iadd
      // 02b: ldc2_w -1877447693
      // 02e: l2i
      // 02f: ldc_w 432753938
      // 032: ixor
      // 033: isub
      // 034: istore 6
      // 036: goto 0a7
      // 039: aload 0
      // 03a: getfield com/nnpg/aliceclient/access/b/nO.h Ljava/lang/Object;
      // 03d: dup
      // 03e: astore 4
      // 040: monitorenter
      // 041: goto 198
      // 044: aload 0
      // 045: getfield com/nnpg/aliceclient/access/b/nO.j Z
      // 048: ifne 1b4
      // 04b: goto 1d4
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/nO.i J
      // 052: lload 1
      // 053: lcmp
      // 054: ifeq 1f4
      // 057: goto 234
      // 05a: aload 4
      // 05c: monitorexit
      // 05d: goto 257
      // 060: return
      // 061: aload 0
      // 062: invokevirtual com/nnpg/aliceclient/access/b/nO.m ()V
      // 065: aload 4
      // 067: monitorexit
      // 068: goto 283
      // 06b: goto 2b1
      // 06e: astore 5
      // 070: aload 4
      // 072: monitorexit
      // 073: goto 2cf
      // 076: aload 5
      // 078: athrow
      // 079: getstatic com/nnpg/aliceclient/access/b/nO.a Ljava/lang/System$Logger;
      // 07c: getstatic java/lang/System$Logger$Level.WARNING Ljava/lang/System$Logger$Level;
      // 07f: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 082: bipush 48
      // 084: aaload
      // 085: ldc2_w -2016990046
      // 088: l2i
      // 089: ldc_w -2016990045
      // 08c: ixor
      // 08d: anewarray 4
      // 090: dup
      // 091: ldc2_w 1800412260
      // 094: l2i
      // 095: ldc_w 1800412260
      // 098: ixor
      // 099: aload 3
      // 09a: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 09d: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 0a0: aastore
      // 0a1: invokeinterface java/lang/System$Logger.log (Ljava/lang/System$Logger$Level;Ljava/lang/String;[Ljava/lang/Object;)V 4
      // 0a6: return
      // 0a7: iload 6
      // 0a9: tableswitch -112 -933696356 -933696355 -112 119
      // 0c0: iload 6
      // 0c2: tableswitch -126 2142856610 2142856617 -73 -116 -87 -126 -97 -104 -98 95
      // 0f0: iload 6
      // 0f2: tableswitch -132 -1171814748 -1171814747 159 -132
      // 108: iload 6
      // 10a: tableswitch -148 -1949891469 -1949891468 -148 139
      // 120: return
      // 121: nop
      // 122: ldc2_w -891233996
      // 125: l2i
      // 126: ldc_w -891233994
      // 129: ixor
      // 12a: ldc_w 1443460112
      // 12d: i2l
      // 12e: ldc_w 1443460114
      // 131: i2l
      // 132: lxor
      // 133: l2i
      // 134: ldc2_w 1235800721
      // 137: l2i
      // 138: ldc_w 1235800821
      // 13b: ixor
      // 13c: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 13f: bipush 45
      // 141: aaload
      // 142: bipush 32
      // 144: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 147: ldc2_w -5412393480197127462
      // 14a: lxor
      // 14b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 14e: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 151: bipush 47
      // 153: aaload
      // 154: bipush 32
      // 156: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 159: ldc2_w 7036532141573666241
      // 15c: lxor
      // 15d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 160: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 163: bipush 46
      // 165: aaload
      // 166: bipush 32
      // 168: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 16b: ldc2_w 5709350012115508281
      // 16e: lxor
      // 16f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 172: ldc_w 879424056
      // 175: i2l
      // 176: ldc_w -879424057
      // 179: i2l
      // 17a: lxor
      // 17b: l2i
      // 17c: invokestatic com/nnpg/aliceclient/access/b/py.N (IIIDDDI)[I
      // 17f: pop
      // 180: ldc_w 395769077
      // 183: i2l
      // 184: ldc_w 395769087
      // 187: i2l
      // 188: lxor
      // 189: l2i
      // 18a: invokestatic com/nnpg/aliceclient/bridge/BetterChatBridge.chatLimit (I)I
      // 18d: pop
      // 18e: goto 079
      // 191: nop
      // 192: pop
      // 193: aconst_null
      // 194: athrow
      // 195: nop
      // 196: aconst_null
      // 197: athrow
      // 198: ldc2_w -1741381588
      // 19b: l2i
      // 19c: ldc_w 2147483112
      // 19f: ixor
      // 1a0: istore 6
      // 1a2: iload 6
      // 1a4: ldc2_w -1164603265
      // 1a7: l2i
      // 1a8: ldc_w 901305904
      // 1ab: ixor
      // 1ac: invokestatic com/nnpg/aliceclient/access/b/iJ.S (II)I
      // 1af: istore 6
      // 1b1: goto 0c0
      // 1b4: ldc_w 1773687116
      // 1b7: i2l
      // 1b8: ldc_w -670631114
      // 1bb: i2l
      // 1bc: lxor
      // 1bd: l2i
      // 1be: istore 6
      // 1c0: iload 6
      // 1c2: ldc_w -1429589044
      // 1c5: i2l
      // 1c6: ldc_w 515615661
      // 1c9: i2l
      // 1ca: lxor
      // 1cb: l2i
      // 1cc: invokestatic com/nnpg/aliceclient/access/b/iJ.T (II)I
      // 1cf: istore 6
      // 1d1: goto 0c0
      // 1d4: ldc_w -693915578
      // 1d7: i2l
      // 1d8: ldc_w -281384974
      // 1db: i2l
      // 1dc: lxor
      // 1dd: l2i
      // 1de: istore 6
      // 1e0: iload 6
      // 1e2: ldc_w -295341749
      // 1e5: i2l
      // 1e6: ldc_w 143873494
      // 1e9: i2l
      // 1ea: lxor
      // 1eb: l2i
      // 1ec: invokestatic com/nnpg/aliceclient/access/b/iJ.U (II)I
      // 1ef: istore 6
      // 1f1: goto 0c0
      // 1f4: ldc2_w 1889150760
      // 1f7: l2i
      // 1f8: ldc_w -724951545
      // 1fb: ixor
      // 1fc: ldc_w 559944791
      // 1ff: i2l
      // 200: ldc_w 1515252044
      // 203: i2l
      // 204: lxor
      // 205: l2i
      // 206: isub
      // 207: ldc_w 205288244
      // 20a: i2l
      // 20b: ldc_w 205288246
      // 20e: i2l
      // 20f: lxor
      // 210: l2i
      // 211: idiv
      // 212: ldc2_w -907255273
      // 215: l2i
      // 216: ldc_w -1711103320
      // 219: ixor
      // 21a: imul
      // 21b: ldc_w -458266488
      // 21e: i2l
      // 21f: ldc_w 297050809
      // 222: i2l
      // 223: lxor
      // 224: l2i
      // 225: imul
      // 226: ldc2_w -1754985880
      // 229: l2i
      // 22a: ldc_w 1682378872
      // 22d: ixor
      // 22e: iadd
      // 22f: istore 6
      // 231: goto 0c0
      // 234: ldc_w -1660463968
      // 237: i2l
      // 238: ldc_w 750386906
      // 23b: i2l
      // 23c: lxor
      // 23d: l2i
      // 23e: ldc_w 1794214413
      // 241: i2l
      // 242: ldc_w -1269929547
      // 245: i2l
      // 246: lxor
      // 247: l2i
      // 248: isub
      // 249: ldc2_w 2028900366
      // 24c: l2i
      // 24d: ldc_w -732688661
      // 250: ixor
      // 251: iadd
      // 252: istore 6
      // 254: goto 0c0
      // 257: ldc_w -337579010
      // 25a: i2l
      // 25b: ldc_w -2023580878
      // 25e: i2l
      // 25f: lxor
      // 260: l2i
      // 261: ldc_w -1934756059
      // 264: i2l
      // 265: ldc_w 357349838
      // 268: i2l
      // 269: lxor
      // 26a: l2i
      // 26b: imul
      // 26c: ldc2_w 56282532
      // 26f: l2i
      // 270: ldc_w 1443667600
      // 273: ixor
      // 274: iadd
      // 275: ldc2_w 1095272494
      // 278: l2i
      // 279: ldc_w -1975894242
      // 27c: ixor
      // 27d: iadd
      // 27e: istore 6
      // 280: goto 0c0
      // 283: ldc_w -478590398
      // 286: i2l
      // 287: ldc_w -1966570188
      // 28a: i2l
      // 28b: lxor
      // 28c: l2i
      // 28d: ldc_w -168774727
      // 290: i2l
      // 291: ldc_w -941651104
      // 294: i2l
      // 295: lxor
      // 296: l2i
      // 297: imul
      // 298: ldc2_w -1501740312
      // 29b: l2i
      // 29c: ldc_w -1501740306
      // 29f: ixor
      // 2a0: idiv
      // 2a1: ldc_w -391818644
      // 2a4: i2l
      // 2a5: ldc_w -1734744911
      // 2a8: i2l
      // 2a9: lxor
      // 2aa: l2i
      // 2ab: isub
      // 2ac: istore 6
      // 2ae: goto 0c0
      // 2b1: ldc2_w 1742554277
      // 2b4: l2i
      // 2b5: ldc_w -2046920324
      // 2b8: ixor
      // 2b9: istore 6
      // 2bb: iload 6
      // 2bd: ldc_w 809644338
      // 2c0: i2l
      // 2c1: ldc_w -382873595
      // 2c4: i2l
      // 2c5: lxor
      // 2c6: l2i
      // 2c7: invokestatic com/nnpg/aliceclient/access/b/iJ.V (II)I
      // 2ca: istore 6
      // 2cc: goto 0c0
      // 2cf: ldc_w -1683916569
      // 2d2: i2l
      // 2d3: ldc_w -134668324
      // 2d6: i2l
      // 2d7: lxor
      // 2d8: l2i
      // 2d9: istore 6
      // 2db: iload 6
      // 2dd: ldc2_w 326488352
      // 2e0: l2i
      // 2e1: ldc_w -132196516
      // 2e4: ixor
      // 2e5: invokestatic com/nnpg/aliceclient/access/b/iJ.W (II)I
      // 2e8: istore 6
      // 2ea: goto 108
      // 2ed: ldc_w 1547704558
      // 2f0: i2l
      // 2f1: ldc_w -2147229839
      // 2f4: i2l
      // 2f5: lxor
      // 2f6: l2i
      // 2f7: ldc_w -611292510
      // 2fa: i2l
      // 2fb: ldc_w -1303354313
      // 2fe: i2l
      // 2ff: lxor
      // 300: l2i
      // 301: iadd
      // 302: ldc2_w 1423560406
      // 305: l2i
      // 306: ldc_w -1459773881
      // 309: ixor
      // 30a: ixor
      // 30b: istore 6
      // 30d: goto 0f0
      // try (38 -> 51): 343 null
      // try (52 -> 57): 343 null
      // try (58 -> 62): 343 null
   }

   public PayloadEntrypoint j() {
      int var2 = -519735225;
      var2 = iJ.d(var2, -687210473);

      while (true) {
         switch (var2) {
            case -1025886063:
            default:
               rk var1 = this.g.get();
               if (var1 != null) {
                  var2 = 678710424;
                  var2 = iJ.a(var2, 628388758);
               } else {
                  var2 = (1752689796) / 8 - 1588189577 + 651719848;
               }

               while (true) {
                  PayloadEntrypoint var10000;
                  switch (var2) {
                     case -717383507:
                     default:
                        if (var1.leaseAuthorized()) {
                           var2 = (387739993 - (794031680))
                                 * (858302327)
                                 * -1923139709
                              - 73266861;
                        } else {
                           var2 = 1752689796 / 8
                              - 1588189577
                              + (651719848);
                        }
                        continue;
                     case -717383506:
                        rW.d(5, 2, 1);
                        return null;
                     case -717383505:
                        var10000 = null;
                        var2 = -1654603737;
                        var2 = iJ.c(var2, 331526046);
                        break;
                     case -717383504:
                        var10000 = var1.r();
                        var2 = -1654603737;
                        var2 = iJ.b(var2, -1859359174);
                  }

                  switch (var2) {
                     case -355020999:
                        eJ.c(Double.longBitsToDouble(Long.parseUnsignedLong("av8vd0dvv88r1", 32) ^ -1178838078153546911L));
                     case -355021000:
                     default:
                        return var10000;
                  }
               }
            case -1025886062:
               fI.e(Long.parseUnsignedLong("f13n5r3nne908", 32) ^ -1112699338020674551L);
               var2 = (868139455 ^ 1740960654 ^ 879701036)
                  + 321168050
                  - (-1291931534)
                  + -1717077933;
         }
      }
   }

   public boolean k() {
      int var2 = -915241300;
      var2 = iJ.R(var2, -1111367955);
      rk var1;
      switch (var2) {
         case 831893161:
            gv.values();
         case 831893160:
         default:
            var1 = this.g.get();
            if (!this.j) {
               var2 = Math.max(1887545121, -295337429) / (9)
                  - (-831242792);
            } else {
               var2 = ((1161502060) - (-1536667139)) / 14
                  + -738639152
                  + (1893666186);
            }
      }

      int var10000;
      label33:
      while (true) {
         switch (var2) {
            case 1040970025:
               var10000 = 1;
               var2 = 388004597;
               var2 = iJ.P(var2, 276964889);
               break label33;
            case 1040970026:
               ey.c(-1, 10, Float.intBitsToFloat(1073741824));
               var2 = 277913556;
               var2 = iJ.K(var2, -122094299);
               break;
            case 1040970027:
            default:
               if (var1 != null) {
                  var2 = 529764620;
                  var2 = iJ.M(var2, -1795308371);
               } else {
                  var2 = 1161502060;
                  var2 = iJ.L(var2, -1734437453);
               }
               break;
            case 1040970028:
               var10000 = 0;
               var2 = 388004597;
               var2 = iJ.Q(var2, 854950282);
               break label33;
            case 1040970029:
               if (var1.leaseAuthorized()) {
                  var2 = -1622836713;
                  var2 = iJ.O(var2, -1345704047);
               } else {
                  var2 = 1161502060;
                  var2 = iJ.N(var2, 1698456254);
               }
         }
      }

      switch (var2) {
         case -315232139:
            cF.r(
               Double.longBitsToDouble(Long.parseUnsignedLong("2gfdrvbm7se5u", 32) ^ 1715233719481940158L),
               2,
               Double.longBitsToDouble(Long.parseUnsignedLong("cmqc0cq1een8v", 32) ^ -3789356433684341473L),
               (boolean)((int)-1446279920L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("bcmrvo3oniu4i", 32) ^ -8526581002834184046L)
            );
            oY.l((boolean)((int)1653769192L ^ true), Double.longBitsToDouble(Long.parseUnsignedLong("5usjvuq0akeec", 32) ^ 6954261471310789068L));
         case -315232138:
         default:
            return (boolean)var10000;
      }
   }

   public rk l(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 1148342517
      // 003: i2l
      // 004: ldc_w 1204247679
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 5
      // 00c: iload 5
      // 00e: ldc_w 965097946
      // 011: i2l
      // 012: ldc_w 642472728
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/iJ.aw (II)I
      // 01b: istore 5
      // 01d: goto 0ae
      // 020: aload 0
      // 021: getfield com/nnpg/aliceclient/access/b/nO.h Ljava/lang/Object;
      // 024: dup
      // 025: astore 2
      // 026: monitorenter
      // 027: goto 18c
      // 02a: iload 1
      // 02b: ifeq 1c7
      // 02e: goto 1fe
      // 031: aload 0
      // 032: ldc2_w -1487476057
      // 035: l2i
      // 036: ldc_w -1487476058
      // 039: ixor
      // 03a: putfield com/nnpg/aliceclient/access/b/nO.j Z
      // 03d: goto 235
      // 040: aload 0
      // 041: dup
      // 042: getfield com/nnpg/aliceclient/access/b/nO.i J
      // 045: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 048: bipush 8
      // 04a: aaload
      // 04b: bipush 32
      // 04d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 050: ldc2_w -6960046657634534526
      // 053: lxor
      // 054: ladd
      // 055: putfield com/nnpg/aliceclient/access/b/nO.i J
      // 058: aload 0
      // 059: getfield com/nnpg/aliceclient/access/b/nO.g Ljava/util/concurrent/atomic/AtomicReference;
      // 05c: aconst_null
      // 05d: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 060: checkcast com/nnpg/aliceclient/access/b/rk
      // 063: astore 3
      // 064: aload 3
      // 065: ifnull 251
      // 068: goto 27f
      // 06b: aload 3
      // 06c: invokevirtual com/nnpg/aliceclient/access/b/rk.s ()V
      // 06f: goto 29d
      // 072: aload 3
      // 073: aload 2
      // 074: monitorexit
      // 075: goto 2cb
      // 078: areturn
      // 079: astore 4
      // 07b: aload 2
      // 07c: monitorexit
      // 07d: goto 2e9
      // 080: nop
      // 081: ldc_w 1686104518
      // 084: i2l
      // 085: ldc_w 1543498182
      // 088: i2l
      // 089: lxor
      // 08a: l2i
      // 08b: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 08e: invokestatic com/nnpg/aliceclient/access/b/iO.l (F)F
      // 091: pop
      // 092: ldc_w -1980341171
      // 095: i2l
      // 096: ldc_w -1980341172
      // 099: i2l
      // 09a: lxor
      // 09b: l2i
      // 09c: bipush 1
      // 09d: ldc_w -304401884
      // 0a0: i2l
      // 0a1: ldc_w -304401883
      // 0a4: i2l
      // 0a5: lxor
      // 0a6: l2i
      // 0a7: invokestatic com/nnpg/aliceclient/access/b/wg.f (ZZZ)Z
      // 0aa: pop
      // 0ab: aload 4
      // 0ad: athrow
      // 0ae: iload 5
      // 0b0: tableswitch -144 728980752 728980753 156 -144
      // 0c8: iload 5
      // 0ca: tableswitch -160 407980589 407980592 -138 -153 130 -160
      // 0e8: iload 5
      // 0ea: tableswitch -127 -1074219424 -1074219422 -127 101 -120
      // 104: iload 5
      // 106: tableswitch -142 -455125539 -455125538 -142 78
      // 11c: iload 5
      // 11e: tableswitch -165 2078919175 2078919176 -165 94
      // 134: iload 5
      // 136: tableswitch -139 1923246438 1923246439 -139 -182
      // 14c: nop
      // 14d: aconst_null
      // 14e: athrow
      // 14f: invokestatic com/nnpg/aliceclient/access/b/hu.f ()V
      // 152: aconst_null
      // 153: areturn
      // 154: nop
      // 155: invokestatic com/nnpg/aliceclient/access/b/vO.a ()[B
      // 158: pop
      // 159: ldc_w -1477524635
      // 15c: i2l
      // 15d: ldc_w -1490914299
      // 160: i2l
      // 161: lxor
      // 162: l2i
      // 163: ldc_w 1796373019
      // 166: i2l
      // 167: ldc_w -430755442
      // 16a: i2l
      // 16b: lxor
      // 16c: l2i
      // 16d: imul
      // 16e: ldc2_w 863304424
      // 171: l2i
      // 172: ldc_w -2012766992
      // 175: ixor
      // 176: ixor
      // 177: istore 5
      // 179: goto 104
      // 17c: nop
      // 17d: ldc2_w 2000591743
      // 180: l2i
      // 181: ldc_w 2000591743
      // 184: ixor
      // 185: invokestatic com/nnpg/aliceclient/access/b/jA.b (I)Z
      // 188: pop
      // 189: goto 079
      // 18c: ldc_w 1739809423
      // 18f: i2l
      // 190: ldc_w 78625854
      // 193: i2l
      // 194: lxor
      // 195: l2i
      // 196: ldc_w 695496377
      // 199: i2l
      // 19a: ldc_w -13964211
      // 19d: i2l
      // 19e: lxor
      // 19f: l2i
      // 1a0: ixor
      // 1a1: ldc2_w -1717627660
      // 1a4: l2i
      // 1a5: ldc_w 2105003481
      // 1a8: ixor
      // 1a9: imul
      // 1aa: ldc2_w 1537358684
      // 1ad: l2i
      // 1ae: ldc_w -2063523570
      // 1b1: ixor
      // 1b2: ixor
      // 1b3: ldc_w -451224192
      // 1b6: i2l
      // 1b7: ldc_w -1142101677
      // 1ba: i2l
      // 1bb: lxor
      // 1bc: l2i
      // 1bd: ixor
      // 1be: ldc_w -1217605232
      // 1c1: ixor
      // 1c2: istore 5
      // 1c4: goto 0c8
      // 1c7: ldc2_w 304473412
      // 1ca: l2i
      // 1cb: ldc_w 911983608
      // 1ce: ixor
      // 1cf: ldc_w 35273904
      // 1d2: i2l
      // 1d3: ldc_w -837995137
      // 1d6: i2l
      // 1d7: lxor
      // 1d8: l2i
      // 1d9: iadd
      // 1da: ldc2_w 25053690
      // 1dd: l2i
      // 1de: ldc_w 884733691
      // 1e1: ixor
      // 1e2: imul
      // 1e3: ldc_w 37052853
      // 1e6: i2l
      // 1e7: ldc_w -1673774185
      // 1ea: i2l
      // 1eb: lxor
      // 1ec: l2i
      // 1ed: ixor
      // 1ee: ldc_w 1867106309
      // 1f1: i2l
      // 1f2: ldc_w 2010071681
      // 1f5: i2l
      // 1f6: lxor
      // 1f7: l2i
      // 1f8: iadd
      // 1f9: istore 5
      // 1fb: goto 0c8
      // 1fe: ldc2_w 1775906673
      // 201: l2i
      // 202: ldc_w 465474201
      // 205: ixor
      // 206: ldc_w 470737509
      // 209: i2l
      // 20a: ldc_w 470737518
      // 20d: i2l
      // 20e: lxor
      // 20f: l2i
      // 210: idiv
      // 211: ldc_w 410354042
      // 214: i2l
      // 215: ldc_w 990186618
      // 218: i2l
      // 219: lxor
      // 21a: l2i
      // 21b: invokestatic java/lang/Math.max (II)I
      // 21e: ldc2_w -1924806230
      // 221: l2i
      // 222: ldc_w -1082530570
      // 225: ixor
      // 226: isub
      // 227: ldc2_w 2123202485
      // 22a: l2i
      // 22b: ldc_w -1746376129
      // 22e: ixor
      // 22f: ixor
      // 230: istore 5
      // 232: goto 0c8
      // 235: ldc2_w 1257641411
      // 238: l2i
      // 239: ldc_w 1854419839
      // 23c: ixor
      // 23d: istore 5
      // 23f: iload 5
      // 241: ldc2_w 881728783
      // 244: l2i
      // 245: ldc_w -707818121
      // 248: ixor
      // 249: invokestatic com/nnpg/aliceclient/access/b/iJ.as (II)I
      // 24c: istore 5
      // 24e: goto 0c8
      // 251: ldc2_w -1071161559
      // 254: l2i
      // 255: ldc_w -919932218
      // 258: ixor
      // 259: ldc_w -182559410
      // 25c: i2l
      // 25d: ldc_w -13752765
      // 260: i2l
      // 261: lxor
      // 262: l2i
      // 263: ixor
      // 264: ldc_w 649706206
      // 267: i2l
      // 268: ldc_w 1955805925
      // 26b: i2l
      // 26c: lxor
      // 26d: l2i
      // 26e: invokestatic java/lang/Math.max (II)I
      // 271: ldc2_w 1214397047
      // 274: l2i
      // 275: ldc_w -632032338
      // 278: ixor
      // 279: isub
      // 27a: istore 5
      // 27c: goto 0e8
      // 27f: ldc2_w -522544194
      // 282: l2i
      // 283: ldc_w -1217445813
      // 286: ixor
      // 287: istore 5
      // 289: iload 5
      // 28b: ldc_w 1660495231
      // 28e: i2l
      // 28f: ldc_w -565806533
      // 292: i2l
      // 293: lxor
      // 294: l2i
      // 295: invokestatic com/nnpg/aliceclient/access/b/iJ.at (II)I
      // 298: istore 5
      // 29a: goto 0e8
      // 29d: ldc_w -42468114
      // 2a0: i2l
      // 2a1: ldc_w -193310463
      // 2a4: i2l
      // 2a5: lxor
      // 2a6: l2i
      // 2a7: ldc2_w 1042377805
      // 2aa: l2i
      // 2ab: ldc_w 873535296
      // 2ae: ixor
      // 2af: ixor
      // 2b0: ldc_w 1718787418
      // 2b3: i2l
      // 2b4: ldc_w 878189921
      // 2b7: i2l
      // 2b8: lxor
      // 2b9: l2i
      // 2ba: invokestatic java/lang/Math.max (II)I
      // 2bd: ldc2_w -1627830762
      // 2c0: l2i
      // 2c1: ldc_w 214470607
      // 2c4: ixor
      // 2c5: isub
      // 2c6: istore 5
      // 2c8: goto 0e8
      // 2cb: ldc_w -985642466
      // 2ce: i2l
      // 2cf: ldc_w -343429715
      // 2d2: i2l
      // 2d3: lxor
      // 2d4: l2i
      // 2d5: istore 5
      // 2d7: iload 5
      // 2d9: ldc2_w 748278969
      // 2dc: l2i
      // 2dd: ldc_w -1732462731
      // 2e0: ixor
      // 2e1: invokestatic com/nnpg/aliceclient/access/b/iJ.au (II)I
      // 2e4: istore 5
      // 2e6: goto 104
      // 2e9: ldc_w 811137917
      // 2ec: i2l
      // 2ed: ldc_w 2034185465
      // 2f0: i2l
      // 2f1: lxor
      // 2f2: l2i
      // 2f3: istore 5
      // 2f5: iload 5
      // 2f7: ldc2_w 635334663
      // 2fa: l2i
      // 2fb: ldc_w 2057696269
      // 2fe: ixor
      // 2ff: invokestatic com/nnpg/aliceclient/access/b/iJ.av (II)I
      // 302: istore 5
      // 304: goto 134
      // 307: ldc2_w -1368208959
      // 30a: l2i
      // 30b: ldc_w 1369839083
      // 30e: ixor
      // 30f: ldc2_w -2027745471
      // 312: l2i
      // 313: ldc_w -1335098950
      // 316: ixor
      // 317: imul
      // 318: ldc_w 1721869027
      // 31b: imul
      // 31c: ldc_w 88322569
      // 31f: i2l
      // 320: ldc_w 1433376820
      // 323: i2l
      // 324: lxor
      // 325: l2i
      // 326: iadd
      // 327: istore 5
      // 329: goto 11c
      // try (23 -> 61): 346 null
      // try (62 -> 66): 346 null
   }

   public void m() {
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
      // 000: ldc_w 903791631
      // 003: i2l
      // 004: ldc_w 1491812030
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w 475716438
      // 00d: l2i
      // 00e: ldc_w 268001051
      // 011: ixor
      // 012: imul
      // 013: ldc_w -750104553
      // 016: i2l
      // 017: ldc_w -750104557
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: idiv
      // 01e: ldc_w 1674611177
      // 021: i2l
      // 022: ldc_w 1221198494
      // 025: i2l
      // 026: lxor
      // 027: l2i
      // 028: imul
      // 029: ldc_w 680750206
      // 02c: i2l
      // 02d: ldc_w 783226952
      // 030: i2l
      // 031: lxor
      // 032: l2i
      // 033: iadd
      // 034: istore 4
      // 036: goto 086
      // 039: aload 0
      // 03a: getfield com/nnpg/aliceclient/access/b/nO.h Ljava/lang/Object;
      // 03d: dup
      // 03e: astore 1
      // 03f: monitorenter
      // 040: goto 151
      // 043: aload 0
      // 044: dup
      // 045: getfield com/nnpg/aliceclient/access/b/nO.i J
      // 048: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 04b: bipush 50
      // 04d: aaload
      // 04e: bipush 32
      // 050: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 053: ldc2_w -1790985525274373374
      // 056: lxor
      // 057: ladd
      // 058: putfield com/nnpg/aliceclient/access/b/nO.i J
      // 05b: aload 0
      // 05c: getfield com/nnpg/aliceclient/access/b/nO.g Ljava/util/concurrent/atomic/AtomicReference;
      // 05f: aconst_null
      // 060: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 063: checkcast com/nnpg/aliceclient/access/b/rk
      // 066: astore 2
      // 067: aload 2
      // 068: ifnull 16f
      // 06b: goto 18d
      // 06e: aload 2
      // 06f: invokevirtual com/nnpg/aliceclient/access/b/rk.revokeShard ()V
      // 072: goto 1ab
      // 075: aload 1
      // 076: monitorexit
      // 077: goto 1c9
      // 07a: goto 20d
      // 07d: astore 3
      // 07e: aload 1
      // 07f: monitorexit
      // 080: goto 24b
      // 083: aload 3
      // 084: athrow
      // 085: return
      // 086: iload 4
      // 088: tableswitch -79 249839470 249839471 132 -79
      // 0a0: iload 4
      // 0a2: tableswitch -95 -782801547 -782801546 109 -95
      // 0b8: iload 4
      // 0ba: tableswitch -76 679017699 679017703 -76 -69 90 -53 -64
      // 0dc: iload 4
      // 0de: tableswitch -97 -1184445894 -1184445893 113 -97
      // 0f4: iload 4
      // 0f6: tableswitch -115 1823166371 1823166372 22 -115
      // 10c: nop
      // 10d: aconst_null
      // 10e: athrow
      // 10f: invokestatic com/nnpg/aliceclient/access/b/sk.a ()Z
      // 112: pop
      // 113: return
      // 114: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 117: bipush 49
      // 119: aaload
      // 11a: bipush 32
      // 11c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 11f: ldc2_w 7295243124120733090
      // 122: lxor
      // 123: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 126: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 129: bipush 52
      // 12b: aaload
      // 12c: bipush 32
      // 12e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 131: ldc2_w -5513388773327685131
      // 134: lxor
      // 135: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 138: getstatic com/nnpg/aliceclient/access/b/nO.k [Ljava/lang/String;
      // 13b: bipush 51
      // 13d: aaload
      // 13e: bipush 32
      // 140: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 143: ldc2_w -8519536435165091018
      // 146: lxor
      // 147: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 14a: invokestatic com/nnpg/aliceclient/access/b/iO.i (DDD)D
      // 14d: pop2
      // 14e: return
      // 14f: pop
      // 150: return
      // 151: ldc2_w -1777026347
      // 154: l2i
      // 155: ldc_w -155530898
      // 158: ixor
      // 159: istore 4
      // 15b: iload 4
      // 15d: ldc_w 228483254
      // 160: i2l
      // 161: ldc_w 1885213071
      // 164: i2l
      // 165: lxor
      // 166: l2i
      // 167: invokestatic com/nnpg/aliceclient/access/b/iJ.al (II)I
      // 16a: istore 4
      // 16c: goto 0a0
      // 16f: ldc_w -111404533
      // 172: i2l
      // 173: ldc_w -879658978
      // 176: i2l
      // 177: lxor
      // 178: l2i
      // 179: istore 4
      // 17b: iload 4
      // 17d: ldc2_w 1375156591
      // 180: l2i
      // 181: ldc_w -950790639
      // 184: ixor
      // 185: invokestatic com/nnpg/aliceclient/access/b/iJ.am (II)I
      // 188: istore 4
      // 18a: goto 0b8
      // 18d: ldc2_w 1939049407
      // 190: l2i
      // 191: ldc_w -1719187390
      // 194: ixor
      // 195: istore 4
      // 197: iload 4
      // 199: ldc_w -1011410922
      // 19c: i2l
      // 19d: ldc_w 1931639027
      // 1a0: i2l
      // 1a1: lxor
      // 1a2: l2i
      // 1a3: invokestatic com/nnpg/aliceclient/access/b/iJ.an (II)I
      // 1a6: istore 4
      // 1a8: goto 0b8
      // 1ab: ldc2_w -1005653783
      // 1ae: l2i
      // 1af: ldc_w -154955012
      // 1b2: ixor
      // 1b3: istore 4
      // 1b5: iload 4
      // 1b7: ldc_w -1061849059
      // 1ba: i2l
      // 1bb: ldc_w -949136791
      // 1be: i2l
      // 1bf: lxor
      // 1c0: l2i
      // 1c1: invokestatic com/nnpg/aliceclient/access/b/iJ.ao (II)I
      // 1c4: istore 4
      // 1c6: goto 0b8
      // 1c9: ldc2_w -852701206
      // 1cc: l2i
      // 1cd: ldc_w 810448670
      // 1d0: ixor
      // 1d1: ldc2_w 1332400146
      // 1d4: l2i
      // 1d5: ldc_w 1332400151
      // 1d8: ixor
      // 1d9: idiv
      // 1da: ldc_w 1463727743
      // 1dd: i2l
      // 1de: ldc_w 541956219
      // 1e1: i2l
      // 1e2: lxor
      // 1e3: l2i
      // 1e4: invokestatic java/lang/Math.max (II)I
      // 1e7: ldc_w 2138836872
      // 1ea: i2l
      // 1eb: ldc_w -528238911
      // 1ee: i2l
      // 1ef: lxor
      // 1f0: l2i
      // 1f1: iadd
      // 1f2: ldc2_w -725342253
      // 1f5: l2i
      // 1f6: ldc_w 1236959910
      // 1f9: ixor
      // 1fa: invokestatic java/lang/Math.max (II)I
      // 1fd: ldc_w 1190138166
      // 200: i2l
      // 201: ldc_w -1475740848
      // 204: i2l
      // 205: lxor
      // 206: l2i
      // 207: isub
      // 208: istore 4
      // 20a: goto 0b8
      // 20d: ldc2_w -1649303774
      // 210: l2i
      // 211: ldc_w 8501792
      // 214: ixor
      // 215: ldc2_w 2012141245
      // 218: l2i
      // 219: ldc_w -163538986
      // 21c: ixor
      // 21d: ixor
      // 21e: ldc_w -46170757
      // 221: i2l
      // 222: ldc_w -1098601931
      // 225: i2l
      // 226: lxor
      // 227: l2i
      // 228: isub
      // 229: ldc2_w 1931471955
      // 22c: l2i
      // 22d: ldc_w -2050496296
      // 230: ixor
      // 231: iadd
      // 232: ldc_w 1176900125
      // 235: i2l
      // 236: ldc_w 1803294666
      // 239: i2l
      // 23a: lxor
      // 23b: l2i
      // 23c: iadd
      // 23d: ldc2_w 734483426
      // 240: l2i
      // 241: ldc_w -10696331
      // 244: ixor
      // 245: isub
      // 246: istore 4
      // 248: goto 0b8
      // 24b: ldc2_w 255844126
      // 24e: l2i
      // 24f: ldc_w -1982724052
      // 252: ixor
      // 253: istore 4
      // 255: iload 4
      // 257: ldc_w 1358582573
      // 25a: i2l
      // 25b: ldc_w 1858246603
      // 25e: i2l
      // 25f: lxor
      // 260: l2i
      // 261: invokestatic com/nnpg/aliceclient/access/b/iJ.ap (II)I
      // 264: istore 4
      // 266: goto 0f4
      // 269: ldc2_w -49129162
      // 26c: l2i
      // 26d: ldc_w -775211621
      // 270: ixor
      // 271: istore 4
      // 273: iload 4
      // 275: ldc2_w 798443361
      // 278: l2i
      // 279: ldc_w -1996222193
      // 27c: ixor
      // 27d: invokestatic com/nnpg/aliceclient/access/b/iJ.aq (II)I
      // 280: istore 4
      // 282: goto 0dc
      // try (40 -> 67): 267 null
      // try (68 -> 72): 267 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void n() {
      int var3 = Math.max(-370497999 - 687841427, 1336506052)
         + 1212939844;
      switch (var3) {
         case -1745521401:
            jV.n(
               1,
               (boolean)(1),
               (boolean)((int)1529065421L ^ true),
               (boolean)((int)-929622057L ^ true),
               (boolean)((int)-2130423650L ^ true),
               (boolean)(0),
               (boolean)(0),
               15,
               Double.longBitsToDouble(Long.parseUnsignedLong("4ls74f4682cbc", 32) ^ 8430989710989537644L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d33b1rc9n65er", 32) ^ -3346911354514369061L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cjndp7j5pdhpj", 32) ^ -707705895662467277L),
               Double.longBitsToDouble(Long.parseUnsignedLong("54483vbdn5h6f", 32) ^ 7917613995852481743L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3r5nkk1ove2kp", 32) ^ 9045185871564180121L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2i591vrdqvn98", 32) ^ -7573609819862475480L),
               -1,
               255,
               4,
               255,
               1,
               -4,
               Float.intBitsToFloat(1065353216)
            );
         case -1745521400:
         default:
            Object var1 = this.h;
            synchronized (this.h){} // $VF: monitorenter 
            var3 = Math.max(Math.max(1270646280, 1273670324), -1720385333)
               + -1596633525;

            while (true) {
               switch (var3) {
                  case -322963202:
                     var3 = 1670506702;
                     var3 = iJ.aj(var3, -1545841771);
                     break;
                  case -322963201:
                  default:
                     try {
                        this.j = (boolean)(1);
                        this.m();
                        // $VF: monitorexit
                     } catch (Throwable var10) {
                        Throwable var10000 = var10;
                        var3 = 500162727;
                        var3 = iJ.ak(var3, 777055717);
                        switch (var3) {
                           case -1633337678:
                           default:
                              label80:
                              while (true) {
                                 boolean var6 = false /* VF: Semaphore variable */;

                                 Throwable var2;
                                 try {
                                    var6 = true;
                                    var2 = var10000;
                                    // $VF: monitorexit
                                    var6 = false;
                                 } finally {
                                    if (var6) {
                                       var3 = 500162727;
                                       var3 = iJ.ak(var3, 777055717);
                                       switch (var3) {
                                          case -1633337679:
                                             break label80;
                                          case -1633337678:
                                          default:
                                             continue;
                                       }
                                    }
                                 }

                                 var3 = -1479178818 / (14)
                                    - (637700548);
                                 switch (var3) {
                                    case -743356176:
                                       dP.t(
                                          2,
                                          13,
                                          1,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5to01qj2b0ffs", 32) ^ 2224780229265604092L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("6lm9leu446vnc", 32) ^ 7699243825470078700L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("b5hqsvfbee4q2", 32) ^ -944809260105657534L)
                                       );
                                       vS.w((boolean)((int)1712641575L ^ true), (boolean)((int)-1982823124L ^ true), (boolean)(0));
                                    case -743356177:
                                    default:
                                       throw var2;
                                 }
                              }
                           case -1633337679:
                              tr.c();
                              NameProtectionBridge.textFilter();
                              return;
                        }
                     }

                     var3 = Math.max(
                           Math.max(-2124791129 ^ 1051646021, -397286385), -821983999
                        )
                        ^ 82713841;
                     break;
                  case -322963200:
                     return;
                  case -322963199:
                     ly.x(
                        -1,
                        1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("71m6pahkf301n", 32) ^ 3495313742377353271L)
                     );
                     eT.k(
                        2,
                        1,
                        -1,
                        0,
                        0,
                        0,
                        1,
                        1,
                        0,
                        1
                     );
                     return;
               }
            }
      }
   }

}
