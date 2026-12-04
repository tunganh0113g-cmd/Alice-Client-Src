package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.access.payload.PayloadEntrypoint;
import com.nnpg.aliceclient.access.payload.PayloadRuntimeHost;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.CRC32;

public final class rk extends ClassLoader implements PayloadRuntimeHost, qj {
   private static final String a;
   private static final AtomicInteger b = new AtomicInteger(0);
   private static final SecureRandom c = new SecureRandom();
   private final Map<String, hT> d;
   private final Map<String, hT> e;
   private final String f;
   private final int g = a();
   private final byte[] h = new byte[32];
   private volatile long i;
   private volatile long j;
   private volatile long k;
   private volatile long l;
   private volatile long m;
   private volatile long n;
   private volatile boolean o;
   private volatile boolean p;
   private volatile boolean q;
   private final AtomicBoolean r = new AtomicBoolean((boolean)((int)153098947L ^ true));
   private volatile boolean s;
   private PayloadEntrypoint t;
private rk(Map<String, hT> var1, Map<String, hT> var2, ClassLoader var3, String var4, long var5, long var7) {
      super(var3);
      this.d = var1;
      this.e = var2;
      this.f = var4;
      this.m = var5;
      this.n = var5 != (Long.parseUnsignedLong("fq40me8j40kgd", 32) ^ -211644502962580979L) ? var7 : Long.parseUnsignedLong("dlt7lipi8lik0", 32) ^ -2669238652843144576L;
      this.o = (boolean)(var5 != (Long.parseUnsignedLong("ff2qcb2us97d7", 32) ^ -609309380553957977L) ? 1 : 0);
      c.nextBytes(this.h);
      this.h[0] = (byte)(this.h[0] | 1);
      ByteBuffer var9 = ByteBuffer.wrap(this.h);
      this.i = var9.getLong(0);
      this.j = var9.getLong(8);
      this.k = var9.getLong(16);
      this.l = var9.getLong(24);
      this.f(this.d);
      this.f(this.e);
   }

   private static int a() {
      return b.updateAndGet(var0 -> var0 >= 2147483646 ? 1 : var0 + (1));
   }

   public static long b(List<String> var0) {
      int var9 = -1291855169;
      var9 = sH.aE(var9, -1865493020);
      switch (var9) {
         case 184100769:
            return fI.c(2, -8);
         case 184100770:
         default:
            String var1 = "ALICE-SEAL-V2\n"
               + (String)var0.get(0)
               + "\n"
               + (String)var0.get(1)
               + "\n"
               + (String)var0.get(2)
               + "\n"
               + (String)var0.get(3)
               + "\n"
               + (String)var0.get(4);
            byte[] var2 = var1.getBytes(StandardCharsets.US_ASCII);
            long var3 = Long.parseUnsignedLong("f0bm0dtatfdpc", 32) ^ 4313424298706834441L;
            byte[] var5 = var2;
            int var6 = var5.length;
            int var7 = 0;
            var9 = ((-94536644 + 1457902946 ^ 31348780) + 829458451)
                  / 11
               + (308149588);

            while (true) {
               switch (var9) {
                  case 116055046:
                     byte var8 = var5[var7];
                     var3 ^= var8 & (Long.parseUnsignedLong("b5au25r9b5d9m", 32) ^ -5572146607581645367L);
                     var3 *= Long.parseUnsignedLong("87qc9r7d4c7pr", 32) ^ -8941465115916099960L;
                     var7++;
                     var9 = -94536644;
                     var9 = sH.aD(var9, 732049338);
                     break;
                  case 116055047:
                     return fI.c(2, -8);
                  case 116055048:
                     return var3;
                  case 116055049:
                  default:
                     if (var7 < var6) {
                        var9 = (
                                 ((-1971750319) + (-1065482465)) * (-1280521441)
                                    ^ -1827592488
                              )
                              * -1920728995
                           + (-835645474);
                     } else {
                        var9 = (
                              Math.max(57588908 ^ 1744284871, -1205833606)
                                 ^ 875892562
                                 ^ 1548018135
                           )
                           + (-100541158);
                     }
               }
            }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static rk c(byte[] var0, ClassLoader var1, String var2, long var3, List<String> var5) throws IOException {
      int var9 = 752047873;
      var9 = sH.ag(var9, 1065085006);

      while (true) {
         switch (var9) {
            case -1881700783:
            default:
               mi var6 = e(var0);
               var9 = -809431828;
               var9 = sH.ac(var9, 1738453984);

               IOException var10000;
               label59:
               while (true) {
                  switch (var9) {
                     case 165659092:
                        try {
                           throw new IOException("Signed payload is missing its entrypoint");
                        } catch (IOException | RuntimeException var11) {
                           var10000 = var11;
                           var9 = -1248155312;
                           var9 = sH.af(var9, -1672494286);
                           switch (var9) {
                              case -185883601:
                              default:
                                 break label59;
                              case -185883600:
                                 throw null;
                           }
                        }
                     case 165659093:
                        try {
                           i(var6.a, var5);
                           long var7 = b(var5);
                           var27 = new rk(var6.a, var6.b, var1, var2, var3, var7);
                        } catch (IOException | RuntimeException var10) {
                           var10000 = var10;
                           var9 = -1248155312;
                           var9 = sH.af(var9, -1672494286);
                           switch (var9) {
                              case -185883601:
                              default:
                                 break label59;
                              case -185883600:
                                 throw null;
                           }
                        }

                        var9 = -1603906079;
                        var9 = sH.ae(var9, -1093952063);

                        while (true) {
                           switch (var9) {
                              case 672653784:
                                 dq.j(64, 2, 2);
                                 hu.a(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1050673152));
                                 var9 = (-1876718857) * -2068728383
                                    - (-1925574445)
                                    - -1610436292;
                                 break;
                              case 672653785:
                              default:
                                 return var27;
                           }
                        }
                     case 165659094:
                     default:
                        label55: {
                           try {
                              if (var6.a.containsKey(var2)) {
                                 break label55;
                              }
                           } catch (IOException | RuntimeException var12) {
                              var10000 = var12;
                              var9 = -1248155312;
                              var9 = sH.af(var9, -1672494286);
                              switch (var9) {
                                 case -185883601:
                                 default:
                                    break label59;
                                 case -185883600:
                                    throw null;
                              }
                           }

                           var9 = (-1986179456 ^ 212563995 ^ -1789119128)
                              + -351569210
                              - (-241845019);
                           break;
                        }

                        var9 = 613019805;
                        var9 = sH.ad(var9, -113973355);
                        break;
                     case 165659095:
                        return null;
                  }
               }

               IOException var13 = var10000;
               z(var6.a);
               z(var6.b);
               throw var13;
            case -1881700782:
               br.m(2, 1);
               var9 = -2082220097;
               var9 = sH.ab(var9, -134621088);
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void d(byte[] var0, List<String> var1) throws IOException {
      int var4 = 1944386225;
      var4 = sH.bZ(var4, 1191561127);
      switch (var4) {
         case -1959855539:
            return;
         case -1959855538:
         default:
            mi var2 = e(var0);
            var4 = Math.max(Math.max(-840196516, 1132232729), 1609885376)
                  / 16
               + (-849114261);

            while (true) {
               switch (var4) {
                  case -748496428:
                     z(var2.a);
                     z(var2.b);
                     var4 = Math.max((-1280356106) * 806593605, 875841901)
                              / (7)
                           - (262665610)
                        ^ 615506000;
                     break;
                  case -748496427:
                     return;
                  case -748496426:
                     return;
                  case -748496425:
                  default:
                     try {
                        i(var2.a, var1);
                     } catch (Throwable var6) {
                        var4 = Math.max(1759185708 * (-869492043), -1260719155)
                              * (-1980367963)
                           - (2142877758);
                        switch (var4) {
                           case -1900583986:
                           default:
                              break;
                           case -1900583985:
                              uw.p(
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(1098907648),
                                 Float.intBitsToFloat(1092616192),
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(1073741824),
                                 0,
                                 (boolean)((int)-146492688L ^ true)
                              );
                        }

                        z(var2.a);
                        z(var2.b);
                        throw var6;
                     }

                     var4 = Math.max((162010912) * 1936518521, -1348997656)
                        - 2079896652;
               }
            }
      }
   }

   private static mi e(byte[] param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -939649016
      // 003: l2i
      // 004: ldc_w 669047504
      // 007: ixor
      // 008: istore 14
      // 00a: iload 14
      // 00c: ldc_w 775972125
      // 00f: i2l
      // 010: ldc_w -1382432039
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/sH.bk (II)I
      // 019: istore 14
      // 01b: goto 248
      // 01e: aload 0
      // 01f: invokestatic com/nnpg/aliceclient/access/b/gX.a ([B)Ljava/util/List;
      // 022: astore 1
      // 023: new java/util/concurrent/ConcurrentHashMap
      // 026: dup
      // 027: invokespecial java/util/concurrent/ConcurrentHashMap.<init> ()V
      // 02a: astore 2
      // 02b: new java/util/concurrent/ConcurrentHashMap
      // 02e: dup
      // 02f: invokespecial java/util/concurrent/ConcurrentHashMap.<init> ()V
      // 032: astore 3
      // 033: bipush 0
      // 034: istore 4
      // 036: ldc_w 1380918465
      // 039: i2l
      // 03a: ldc_w 1380918465
      // 03d: i2l
      // 03e: lxor
      // 03f: l2i
      // 040: istore 5
      // 042: ldc_w 1664544270
      // 045: i2l
      // 046: ldc_w 1664544271
      // 049: i2l
      // 04a: lxor
      // 04b: l2i
      // 04c: istore 6
      // 04e: goto 590
      // 051: aload 1
      // 052: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 057: astore 7
      // 059: goto 5c9
      // 05c: aload 7
      // 05e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 063: ifeq 607
      // 066: goto 62f
      // 069: aload 7
      // 06b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 070: checkcast com/nnpg/aliceclient/access/b/os
      // 073: astore 8
      // 075: new com/nnpg/aliceclient/access/b/hT
      // 078: dup
      // 079: aload 0
      // 07a: aload 8
      // 07c: invokevirtual com/nnpg/aliceclient/access/b/os.c ()I
      // 07f: aload 8
      // 081: invokevirtual com/nnpg/aliceclient/access/b/os.c ()I
      // 084: aload 8
      // 086: invokevirtual com/nnpg/aliceclient/access/b/os.d ()I
      // 089: iadd
      // 08a: invokestatic java/util/Arrays.copyOfRange ([BII)[B
      // 08d: aload 8
      // 08f: invokevirtual com/nnpg/aliceclient/access/b/os.b ()I
      // 092: aload 8
      // 094: invokevirtual com/nnpg/aliceclient/access/b/os.e ()I
      // 097: aload 8
      // 099: invokevirtual com/nnpg/aliceclient/access/b/os.f ()J
      // 09c: iload 6
      // 09e: iinc 6 1
      // 0a1: invokespecial com/nnpg/aliceclient/access/b/hT.<init> ([BIIJI)V
      // 0a4: astore 9
      // 0a6: bipush 0
      // 0a7: istore 10
      // 0a9: goto 64b
      // 0ac: aload 9
      // 0ae: invokestatic com/nnpg/aliceclient/access/b/rk.j (Lcom/nnpg/aliceclient/access/b/hT;)[B
      // 0b1: astore 11
      // 0b3: aload 11
      // 0b5: ldc_w 1113873451
      // 0b8: i2l
      // 0b9: ldc_w 1113873451
      // 0bc: i2l
      // 0bd: lxor
      // 0be: l2i
      // 0bf: invokestatic java/util/Arrays.fill ([BB)V
      // 0c2: aload 8
      // 0c4: invokevirtual com/nnpg/aliceclient/access/b/os.a ()Ljava/lang/String;
      // 0c7: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0ca: bipush 37
      // 0cc: aaload
      // 0cd: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0d0: ifeq 68a
      // 0d3: goto 6a8
      // 0d6: aload 8
      // 0d8: invokevirtual com/nnpg/aliceclient/access/b/os.a ()Ljava/lang/String;
      // 0db: ldc2_w 1843267632
      // 0de: l2i
      // 0df: ldc_w 1843267632
      // 0e2: ixor
      // 0e3: aload 8
      // 0e5: invokevirtual com/nnpg/aliceclient/access/b/os.a ()Ljava/lang/String;
      // 0e8: invokevirtual java/lang/String.length ()I
      // 0eb: ldc2_w 320011354
      // 0ee: l2i
      // 0ef: ldc_w 320011356
      // 0f2: ixor
      // 0f3: isub
      // 0f4: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0f7: bipush 47
      // 0f9: bipush 46
      // 0fb: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 0fe: astore 12
      // 100: aload 2
      // 101: aload 12
      // 103: aload 9
      // 105: invokeinterface java/util/Map.putIfAbsent (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 10a: ifnull 6e1
      // 10d: goto 718
      // 110: new java/io/IOException
      // 113: dup
      // 114: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 117: bipush 34
      // 119: aaload
      // 11a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 11d: athrow
      // 11e: ldc2_w -1658077543
      // 121: l2i
      // 122: ldc_w -1658077544
      // 125: ixor
      // 126: istore 10
      // 128: goto 746
      // 12b: aload 8
      // 12d: invokevirtual com/nnpg/aliceclient/access/b/os.a ()Ljava/lang/String;
      // 130: invokestatic com/nnpg/aliceclient/access/b/rk.w (Ljava/lang/String;)Z
      // 133: ifeq 77d
      // 136: goto 7b4
      // 139: iload 4
      // 13b: aload 9
      // 13d: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 140: invokestatic java/lang/Math.addExact (II)I
      // 143: istore 4
      // 145: aload 3
      // 146: invokeinterface java/util/Map.size ()I 1
      // 14b: ldc2_w -1494022132
      // 14e: l2i
      // 14f: ldc_w -1494021620
      // 152: ixor
      // 153: if_icmpge 7de
      // 156: goto 806
      // 159: iload 4
      // 15b: ldc2_w 1971820005
      // 15e: l2i
      // 15f: ldc_w 1955042789
      // 162: ixor
      // 163: if_icmple 841
      // 166: goto 85d
      // 169: new java/io/IOException
      // 16c: dup
      // 16d: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 170: bipush 29
      // 172: aaload
      // 173: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 176: athrow
      // 177: aload 3
      // 178: aload 8
      // 17a: invokevirtual com/nnpg/aliceclient/access/b/os.a ()Ljava/lang/String;
      // 17d: aload 9
      // 17f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 184: pop
      // 185: bipush 1
      // 186: istore 10
      // 188: goto 887
      // 18b: iload 10
      // 18d: ifeq 8a7
      // 190: goto 8c5
      // 193: iload 5
      // 195: aload 9
      // 197: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 19a: arraylength
      // 19b: invokestatic java/lang/Math.addExact (II)I
      // 19e: istore 5
      // 1a0: iload 5
      // 1a2: ldc_w -548328929
      // 1a5: i2l
      // 1a6: ldc_w -581883361
      // 1a9: i2l
      // 1aa: lxor
      // 1ab: l2i
      // 1ac: if_icmple 8e3
      // 1af: goto 901
      // 1b2: new java/io/IOException
      // 1b5: dup
      // 1b6: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1b9: bipush 41
      // 1bb: aaload
      // 1bc: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1bf: athrow
      // 1c0: iload 10
      // 1c2: ifne 91f
      // 1c5: goto 93f
      // 1c8: aload 9
      // 1ca: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 1cd: goto 96f
      // 1d0: astore 13
      // 1d2: goto 98b
      // 1d5: iload 10
      // 1d7: ifne 9a2
      // 1da: goto 9be
      // 1dd: aload 9
      // 1df: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 1e2: goto 9dc
      // 1e5: aload 13
      // 1e7: athrow
      // 1e8: goto a0c
      // 1eb: goto a2c
      // 1ee: astore 7
      // 1f0: aload 2
      // 1f1: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 1f4: aload 3
      // 1f5: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 1f8: new java/io/IOException
      // 1fb: dup
      // 1fc: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1ff: bipush 36
      // 201: aaload
      // 202: aload 7
      // 204: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 207: athrow
      // 208: nop
      // 209: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 20c: bipush 27
      // 20e: aaload
      // 20f: bipush 32
      // 211: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 214: ldc2_w 7670480714492990704
      // 217: lxor
      // 218: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 21b: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 21e: bipush 38
      // 220: aaload
      // 221: bipush 32
      // 223: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 226: ldc2_w -7008677721943996122
      // 229: lxor
      // 22a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 22d: invokestatic com/nnpg/aliceclient/access/b/oh.c (DD)Ljava/lang/Double;
      // 230: pop
      // 231: astore 7
      // 233: aload 2
      // 234: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 237: aload 3
      // 238: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 23b: aload 7
      // 23d: athrow
      // 23e: new com/nnpg/aliceclient/access/b/mi
      // 241: dup
      // 242: aload 2
      // 243: aload 3
      // 244: invokespecial com/nnpg/aliceclient/access/b/mi.<init> (Ljava/util/Map;Ljava/util/Map;)V
      // 247: areturn
      // 248: iload 14
      // 24a: tableswitch -556 366379897 366379898 306 -556
      // 260: iload 14
      // 262: tableswitch -529 2060090228 2060090229 398 -529
      // 278: iload 14
      // 27a: tableswitch -542 1702179442 1702179446 377 -60 -143 -542 -529
      // 29c: iload 14
      // 29e: tableswitch -498 -1629862901 -1629862900 341 -498
      // 2b4: iload 14
      // 2b6: tableswitch -480 -2027315266 -2027315254 -319 -206 -381 -480 -349 -246 -333 317 -291 -299 -238 -395 -260
      // 2f8: iload 14
      // 2fa: tableswitch -490 -1886284164 -1886284162 -476 -490 319
      // 314: iload 14
      // 316: tableswitch -326 -180271105 -180271104 438 -326
      // 32c: iload 14
      // 32e: tableswitch -345 1926006211 1926006214 417 -337 -345 -329
      // 34c: iload 14
      // 34e: tableswitch -352 -1022145667 -1022145666 508 -352
      // 364: iload 14
      // 366: tableswitch -309 505538618 505538619 -350 -309
      // 37c: nop
      // 37d: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 380: bipush 26
      // 382: aaload
      // 383: bipush 32
      // 385: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 388: ldc2_w 8057417278756936366
      // 38b: lxor
      // 38c: invokestatic com/nnpg/aliceclient/access/b/gZ.O (J)Lnet/minecraft/util/math/BlockPos;
      // 38f: pop
      // 390: ldc2_w -1147939884
      // 393: l2i
      // 394: ldc_w 1147939883
      // 397: ixor
      // 398: ldc2_w 1426281992
      // 39b: l2i
      // 39c: ldc_w -1426281993
      // 39f: ixor
      // 3a0: ldc2_w 880589546
      // 3a3: l2i
      // 3a4: ldc_w 880589544
      // 3a7: ixor
      // 3a8: ldc_w -1335962707
      // 3ab: i2l
      // 3ac: ldc_w -1335962713
      // 3af: i2l
      // 3b0: lxor
      // 3b1: l2i
      // 3b2: ldc2_w 494233578
      // 3b5: l2i
      // 3b6: ldc_w 494233583
      // 3b9: ixor
      // 3ba: invokestatic com/nnpg/aliceclient/access/b/ai.z (IIIII)[I
      // 3bd: pop
      // 3be: ldc_w 774521647
      // 3c1: ldc2_w -1067323050
      // 3c4: l2i
      // 3c5: ldc_w 1048372387
      // 3c8: ixor
      // 3c9: ixor
      // 3ca: ldc_w 1770123313
      // 3cd: i2l
      // 3ce: ldc_w 1704259308
      // 3d1: i2l
      // 3d2: lxor
      // 3d3: l2i
      // 3d4: invokestatic java/lang/Math.max (II)I
      // 3d7: ldc2_w -116408801
      // 3da: l2i
      // 3db: ldc_w 1758879383
      // 3de: ixor
      // 3df: invokestatic java/lang/Math.max (II)I
      // 3e2: ldc2_w 1062684648
      // 3e5: l2i
      // 3e6: ldc_w -714684439
      // 3e9: ixor
      // 3ea: isub
      // 3eb: istore 14
      // 3ed: goto 248
      // 3f0: nop
      // 3f1: aconst_null
      // 3f2: athrow
      // 3f3: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 3f6: bipush 28
      // 3f8: aaload
      // 3f9: bipush 32
      // 3fb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3fe: ldc2_w -2259853444516660101
      // 401: lxor
      // 402: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 405: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 408: bipush 42
      // 40a: aaload
      // 40b: bipush 32
      // 40d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 410: ldc2_w -6419336738771481222
      // 413: lxor
      // 414: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 417: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 41a: bipush 31
      // 41c: aaload
      // 41d: bipush 32
      // 41f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 422: ldc2_w -6113317218948524387
      // 425: lxor
      // 426: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 429: ldc_w 1827983210
      // 42c: i2l
      // 42d: ldc_w 1827983215
      // 430: i2l
      // 431: lxor
      // 432: l2i
      // 433: invokestatic com/nnpg/aliceclient/access/b/iB.c (DDDI)Ljava/lang/Double;
      // 436: pop
      // 437: aconst_null
      // 438: areturn
      // 439: nop
      // 43a: ldc2_w -1653304411
      // 43d: l2i
      // 43e: ldc_w 1653304410
      // 441: ixor
      // 442: ldc_w 331254979
      // 445: i2l
      // 446: ldc_w -331254980
      // 449: i2l
      // 44a: lxor
      // 44b: l2i
      // 44c: ldc_w -742924556
      // 44f: i2l
      // 450: ldc_w -742924546
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: bipush 100
      // 458: ldc2_w -947400390
      // 45b: l2i
      // 45c: ldc_w -947400390
      // 45f: ixor
      // 460: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 463: bipush 32
      // 465: aaload
      // 466: bipush 32
      // 468: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 46b: ldc2_w 6817689947907306180
      // 46e: lxor
      // 46f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 472: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 475: bipush 40
      // 477: aaload
      // 478: bipush 32
      // 47a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 47d: ldc2_w -4309404520961607606
      // 480: lxor
      // 481: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 484: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 487: bipush 39
      // 489: aaload
      // 48a: bipush 32
      // 48c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 48f: ldc2_w 7462107381166328067
      // 492: lxor
      // 493: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 496: ldc2_w -1062806827
      // 499: l2i
      // 49a: ldc_w -1062806827
      // 49d: ixor
      // 49e: invokestatic com/nnpg/aliceclient/access/b/aA.e (IIIIZDDDZ)[D
      // 4a1: pop
      // 4a2: ldc2_w -1981066306
      // 4a5: l2i
      // 4a6: ldc_w -1981066311
      // 4a9: ixor
      // 4aa: invokestatic com/nnpg/aliceclient/access/b/aq.k (I)[I
      // 4ad: pop
      // 4ae: ldc2_w 916348266
      // 4b1: l2i
      // 4b2: ldc_w 2099732958
      // 4b5: ixor
      // 4b6: istore 14
      // 4b8: iload 14
      // 4ba: ldc_w -1760971698
      // 4bd: i2l
      // 4be: ldc_w 634490716
      // 4c1: i2l
      // 4c2: lxor
      // 4c3: l2i
      // 4c4: invokestatic com/nnpg/aliceclient/access/b/sH.aR (II)I
      // 4c7: istore 14
      // 4c9: goto 2f8
      // 4cc: pop
      // 4cd: aconst_null
      // 4ce: areturn
      // 4cf: nop
      // 4d0: ldc2_w -1283889732
      // 4d3: l2i
      // 4d4: ldc_w -1283889731
      // 4d7: ixor
      // 4d8: ldc2_w 1797092208
      // 4db: l2i
      // 4dc: ldc_w 1797092209
      // 4df: ixor
      // 4e0: ldc_w 570736234
      // 4e3: i2l
      // 4e4: ldc_w 570736235
      // 4e7: i2l
      // 4e8: lxor
      // 4e9: l2i
      // 4ea: invokestatic com/nnpg/aliceclient/access/b/wg.c (ZZZ)Ljava/lang/Boolean;
      // 4ed: pop
      // 4ee: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 4f1: bipush 30
      // 4f3: aaload
      // 4f4: bipush 32
      // 4f6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4f9: ldc2_w 5338305473232570864
      // 4fc: lxor
      // 4fd: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 500: bipush 35
      // 502: aaload
      // 503: bipush 32
      // 505: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 508: ldc2_w 8782781630416019198
      // 50b: lxor
      // 50c: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 50f: bipush 43
      // 511: aaload
      // 512: bipush 32
      // 514: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 517: ldc2_w 169462274166211505
      // 51a: lxor
      // 51b: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 51e: bipush 33
      // 520: aaload
      // 521: bipush 32
      // 523: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 526: ldc2_w -3647031159969214778
      // 529: lxor
      // 52a: invokestatic com/nnpg/aliceclient/access/b/jn.I (JJJJ)Z
      // 52d: pop
      // 52e: ldc2_w 70977146
      // 531: l2i
      // 532: ldc_w 671170
      // 535: ixor
      // 536: istore 14
      // 538: iload 14
      // 53a: ldc2_w -1384740792
      // 53d: l2i
      // 53e: ldc_w 1469891185
      // 541: ixor
      // 542: invokestatic com/nnpg/aliceclient/access/b/sH.aS (II)I
      // 545: istore 14
      // 547: goto 32c
      // 54a: nop
      // 54b: ldc_w -1823714492
      // 54e: i2l
      // 54f: ldc_w 1823714491
      // 552: i2l
      // 553: lxor
      // 554: l2i
      // 555: invokestatic com/nnpg/aliceclient/access/b/wk.h (I)F
      // 558: pop
      // 559: ldc_w 2138722483
      // 55c: i2l
      // 55d: ldc_w 1876194709
      // 560: i2l
      // 561: lxor
      // 562: l2i
      // 563: ldc2_w -1255170180
      // 566: l2i
      // 567: ldc_w -408055794
      // 56a: ixor
      // 56b: iadd
      // 56c: ldc2_w 1127909039
      // 56f: l2i
      // 570: ldc_w 1127909031
      // 573: ixor
      // 574: idiv
      // 575: ldc_w 125511559
      // 578: i2l
      // 579: ldc_w -605957176
      // 57c: i2l
      // 57d: lxor
      // 57e: l2i
      // 57f: ixor
      // 580: ldc_w -1615385852
      // 583: i2l
      // 584: ldc_w 1678894678
      // 587: i2l
      // 588: lxor
      // 589: l2i
      // 58a: iadd
      // 58b: istore 14
      // 58d: goto 34c
      // 590: ldc_w 1622256087
      // 593: i2l
      // 594: ldc_w 520240583
      // 597: i2l
      // 598: lxor
      // 599: l2i
      // 59a: ldc_w 1434523633
      // 59d: i2l
      // 59e: ldc_w -671058609
      // 5a1: i2l
      // 5a2: lxor
      // 5a3: l2i
      // 5a4: isub
      // 5a5: ldc2_w -1012614054
      // 5a8: l2i
      // 5a9: ldc_w -1012614052
      // 5ac: ixor
      // 5ad: idiv
      // 5ae: ldc_w -605018044
      // 5b1: i2l
      // 5b2: ldc_w -37428511
      // 5b5: i2l
      // 5b6: lxor
      // 5b7: l2i
      // 5b8: imul
      // 5b9: ldc_w -461643049
      // 5bc: i2l
      // 5bd: ldc_w -1949226593
      // 5c0: i2l
      // 5c1: lxor
      // 5c2: l2i
      // 5c3: isub
      // 5c4: istore 14
      // 5c6: goto 260
      // 5c9: ldc2_w -1199287155
      // 5cc: l2i
      // 5cd: ldc_w 1019242702
      // 5d0: ixor
      // 5d1: ldc2_w 1195426824
      // 5d4: l2i
      // 5d5: ldc_w 1195426826
      // 5d8: ixor
      // 5d9: idiv
      // 5da: ldc_w 1598697021
      // 5dd: i2l
      // 5de: ldc_w -1378603158
      // 5e1: i2l
      // 5e2: lxor
      // 5e3: l2i
      // 5e4: imul
      // 5e5: ldc2_w -853976925
      // 5e8: l2i
      // 5e9: ldc_w -101787892
      // 5ec: ixor
      // 5ed: imul
      // 5ee: ldc2_w 755233249
      // 5f1: l2i
      // 5f2: ldc_w 564710361
      // 5f5: ixor
      // 5f6: ixor
      // 5f7: ldc_w -1023569301
      // 5fa: i2l
      // 5fb: ldc_w 1685208628
      // 5fe: i2l
      // 5ff: lxor
      // 600: l2i
      // 601: ixor
      // 602: istore 14
      // 604: goto 278
      // 607: ldc2_w -1772294948
      // 60a: l2i
      // 60b: ldc_w 522386267
      // 60e: ixor
      // 60f: ldc2_w 1603857939
      // 612: l2i
      // 613: ldc_w 1603857943
      // 616: ixor
      // 617: idiv
      // 618: ldc2_w -628919993
      // 61b: l2i
      // 61c: ldc_w -465497336
      // 61f: ixor
      // 620: isub
      // 621: ldc2_w 1945717654
      // 624: l2i
      // 625: ldc_w 1306442377
      // 628: ixor
      // 629: isub
      // 62a: istore 14
      // 62c: goto 278
      // 62f: ldc2_w 1205774233
      // 632: l2i
      // 633: ldc_w -1840547379
      // 636: ixor
      // 637: istore 14
      // 639: iload 14
      // 63b: ldc2_w -2016162613
      // 63e: l2i
      // 63f: ldc_w 1568106116
      // 642: ixor
      // 643: invokestatic com/nnpg/aliceclient/access/b/sH.aT (II)I
      // 646: istore 14
      // 648: goto 278
      // 64b: ldc_w -1584098341
      // 64e: ldc_w -12976289
      // 651: i2l
      // 652: ldc_w 947105642
      // 655: i2l
      // 656: lxor
      // 657: l2i
      // 658: ixor
      // 659: ldc2_w 1743637499
      // 65c: l2i
      // 65d: ldc_w 174152528
      // 660: ixor
      // 661: isub
      // 662: ldc_w -1820440622
      // 665: i2l
      // 666: ldc_w -871730548
      // 669: i2l
      // 66a: lxor
      // 66b: l2i
      // 66c: invokestatic java/lang/Math.max (II)I
      // 66f: ldc_w 101505821
      // 672: i2l
      // 673: ldc_w 979746113
      // 676: i2l
      // 677: lxor
      // 678: l2i
      // 679: ixor
      // 67a: ldc_w 1361980610
      // 67d: i2l
      // 67e: ldc_w 1788009928
      // 681: i2l
      // 682: lxor
      // 683: l2i
      // 684: iadd
      // 685: istore 14
      // 687: goto 29c
      // 68a: ldc2_w -1081528343
      // 68d: l2i
      // 68e: ldc_w -1167895394
      // 691: ixor
      // 692: istore 14
      // 694: iload 14
      // 696: ldc_w -1291071718
      // 699: i2l
      // 69a: ldc_w 823033345
      // 69d: i2l
      // 69e: lxor
      // 69f: l2i
      // 6a0: invokestatic com/nnpg/aliceclient/access/b/sH.aU (II)I
      // 6a3: istore 14
      // 6a5: goto 2b4
      // 6a8: ldc2_w -1340138906
      // 6ab: l2i
      // 6ac: ldc_w -364376740
      // 6af: ixor
      // 6b0: ldc2_w -748009738
      // 6b3: l2i
      // 6b4: ldc_w 295976688
      // 6b7: ixor
      // 6b8: iadd
      // 6b9: ldc_w 1080538182
      // 6bc: i2l
      // 6bd: ldc_w 1286390581
      // 6c0: i2l
      // 6c1: lxor
      // 6c2: l2i
      // 6c3: isub
      // 6c4: ldc_w -1774855389
      // 6c7: i2l
      // 6c8: ldc_w 29353512
      // 6cb: i2l
      // 6cc: lxor
      // 6cd: l2i
      // 6ce: invokestatic java/lang/Math.max (II)I
      // 6d1: ldc_w -2001194207
      // 6d4: i2l
      // 6d5: ldc_w 25709357
      // 6d8: i2l
      // 6d9: lxor
      // 6da: l2i
      // 6db: isub
      // 6dc: istore 14
      // 6de: goto 2b4
      // 6e1: ldc2_w 657579131
      // 6e4: l2i
      // 6e5: ldc_w 1614828634
      // 6e8: ixor
      // 6e9: ldc_w 1633607573
      // 6ec: i2l
      // 6ed: ldc_w 1203927640
      // 6f0: i2l
      // 6f1: lxor
      // 6f2: l2i
      // 6f3: invokestatic java/lang/Math.max (II)I
      // 6f6: ldc_w 2095214
      // 6f9: i2l
      // 6fa: ldc_w 2095200
      // 6fd: i2l
      // 6fe: lxor
      // 6ff: l2i
      // 700: idiv
      // 701: ldc2_w 401633828
      // 704: l2i
      // 705: ldc_w -142514514
      // 708: ixor
      // 709: iadd
      // 70a: ldc2_w -2067704109
      // 70d: l2i
      // 70e: ldc_w -784812569
      // 711: ixor
      // 712: isub
      // 713: istore 14
      // 715: goto 2f8
      // 718: ldc2_w -975822025
      // 71b: l2i
      // 71c: ldc_w 1875680856
      // 71f: ixor
      // 720: ldc2_w -1334500698
      // 723: l2i
      // 724: ldc_w 1085027451
      // 727: ixor
      // 728: isub
      // 729: ldc_w -1795766343
      // 72c: i2l
      // 72d: ldc_w -1361327777
      // 730: i2l
      // 731: lxor
      // 732: l2i
      // 733: invokestatic java/lang/Math.max (II)I
      // 736: ldc_w -1252635032
      // 739: i2l
      // 73a: ldc_w 15390451
      // 73d: i2l
      // 73e: lxor
      // 73f: l2i
      // 740: ixor
      // 741: istore 14
      // 743: goto 2f8
      // 746: ldc2_w -1615009452
      // 749: l2i
      // 74a: ldc_w 1324753348
      // 74d: ixor
      // 74e: ldc_w 759252462
      // 751: i2l
      // 752: ldc_w 759252461
      // 755: i2l
      // 756: lxor
      // 757: l2i
      // 758: idiv
      // 759: ldc_w -634907698
      // 75c: i2l
      // 75d: ldc_w -634907708
      // 760: i2l
      // 761: lxor
      // 762: l2i
      // 763: idiv
      // 764: ldc_w 1787859964
      // 767: i2l
      // 768: ldc_w 1421010714
      // 76b: i2l
      // 76c: lxor
      // 76d: l2i
      // 76e: iadd
      // 76f: ldc2_w -1109377579
      // 772: l2i
      // 773: ldc_w 143294432
      // 776: ixor
      // 777: isub
      // 778: istore 14
      // 77a: goto 2b4
      // 77d: ldc_w -1650056901
      // 780: i2l
      // 781: ldc_w 1290594731
      // 784: i2l
      // 785: lxor
      // 786: l2i
      // 787: ldc_w -324658888
      // 78a: i2l
      // 78b: ldc_w -324658885
      // 78e: i2l
      // 78f: lxor
      // 790: l2i
      // 791: idiv
      // 792: ldc2_w 112796696
      // 795: l2i
      // 796: ldc_w 112796690
      // 799: ixor
      // 79a: idiv
      // 79b: ldc2_w 191491785
      // 79e: l2i
      // 79f: ldc_w 894147119
      // 7a2: ixor
      // 7a3: iadd
      // 7a4: ldc_w 1290189645
      // 7a7: i2l
      // 7a8: ldc_w -108201608
      // 7ab: i2l
      // 7ac: lxor
      // 7ad: l2i
      // 7ae: isub
      // 7af: istore 14
      // 7b1: goto 2b4
      // 7b4: ldc2_w 1064150250
      // 7b7: l2i
      // 7b8: ldc_w 7554472
      // 7bb: ixor
      // 7bc: ldc2_w -712476393
      // 7bf: l2i
      // 7c0: ldc_w -1800709644
      // 7c3: ixor
      // 7c4: isub
      // 7c5: ldc_w 369701882
      // 7c8: i2l
      // 7c9: ldc_w 1545853687
      // 7cc: i2l
      // 7cd: lxor
      // 7ce: l2i
      // 7cf: iadd
      // 7d0: ldc2_w 43580461
      // 7d3: l2i
      // 7d4: ldc_w 1033505401
      // 7d7: ixor
      // 7d8: iadd
      // 7d9: istore 14
      // 7db: goto 2b4
      // 7de: ldc2_w 763487154
      // 7e1: l2i
      // 7e2: ldc_w 42183248
      // 7e5: ixor
      // 7e6: ldc2_w 810687874
      // 7e9: l2i
      // 7ea: ldc_w 810687877
      // 7ed: ixor
      // 7ee: idiv
      // 7ef: ldc2_w 849667829
      // 7f2: l2i
      // 7f3: ldc_w -709850620
      // 7f6: ixor
      // 7f7: isub
      // 7f8: ldc2_w 30032278
      // 7fb: l2i
      // 7fc: ldc_w -1723786115
      // 7ff: ixor
      // 800: ixor
      // 801: istore 14
      // 803: goto 2b4
      // 806: ldc_w 983672144
      // 809: i2l
      // 80a: ldc_w -891194345
      // 80d: i2l
      // 80e: lxor
      // 80f: l2i
      // 810: ldc_w 1126139148
      // 813: i2l
      // 814: ldc_w -209874738
      // 817: i2l
      // 818: lxor
      // 819: l2i
      // 81a: ixor
      // 81b: ldc_w -5085350
      // 81e: i2l
      // 81f: ldc_w -2112618380
      // 822: i2l
      // 823: lxor
      // 824: l2i
      // 825: ixor
      // 826: ldc_w 1487179507
      // 829: i2l
      // 82a: ldc_w -843039551
      // 82d: i2l
      // 82e: lxor
      // 82f: l2i
      // 830: ixor
      // 831: ldc_w 940586227
      // 834: i2l
      // 835: ldc_w 400145064
      // 838: i2l
      // 839: lxor
      // 83a: l2i
      // 83b: ixor
      // 83c: istore 14
      // 83e: goto 2b4
      // 841: ldc2_w -333715685
      // 844: l2i
      // 845: ldc_w -1950646851
      // 848: ixor
      // 849: istore 14
      // 84b: iload 14
      // 84d: ldc2_w -1337213954
      // 850: l2i
      // 851: ldc_w -476427347
      // 854: ixor
      // 855: invokestatic com/nnpg/aliceclient/access/b/sH.aV (II)I
      // 858: istore 14
      // 85a: goto 2b4
      // 85d: ldc2_w 1256710858
      // 860: l2i
      // 861: ldc_w 1709550376
      // 864: ixor
      // 865: ldc_w -106811241
      // 868: i2l
      // 869: ldc_w -106811248
      // 86c: i2l
      // 86d: lxor
      // 86e: l2i
      // 86f: idiv
      // 870: ldc2_w 1691453799
      // 873: l2i
      // 874: ldc_w -2084182634
      // 877: ixor
      // 878: isub
      // 879: ldc2_w 2114443533
      // 87c: l2i
      // 87d: ldc_w -426998554
      // 880: ixor
      // 881: ixor
      // 882: istore 14
      // 884: goto 2b4
      // 887: ldc_w 782512852
      // 88a: i2l
      // 88b: ldc_w -1115580
      // 88e: i2l
      // 88f: lxor
      // 890: l2i
      // 891: istore 14
      // 893: iload 14
      // 895: ldc_w -1251649339
      // 898: i2l
      // 899: ldc_w -1463517581
      // 89c: i2l
      // 89d: lxor
      // 89e: l2i
      // 89f: invokestatic com/nnpg/aliceclient/access/b/sH.aW (II)I
      // 8a2: istore 14
      // 8a4: goto 2b4
      // 8a7: ldc_w 2040376432
      // 8aa: i2l
      // 8ab: ldc_w 1529200698
      // 8ae: i2l
      // 8af: lxor
      // 8b0: l2i
      // 8b1: istore 14
      // 8b3: iload 14
      // 8b5: ldc2_w 1237353975
      // 8b8: l2i
      // 8b9: ldc_w -1596314253
      // 8bc: ixor
      // 8bd: invokestatic com/nnpg/aliceclient/access/b/sH.aX (II)I
      // 8c0: istore 14
      // 8c2: goto 2b4
      // 8c5: ldc2_w 1022023948
      // 8c8: l2i
      // 8c9: ldc_w -1791551422
      // 8cc: ixor
      // 8cd: istore 14
      // 8cf: iload 14
      // 8d1: ldc_w -1130376980
      // 8d4: i2l
      // 8d5: ldc_w 888600486
      // 8d8: i2l
      // 8d9: lxor
      // 8da: l2i
      // 8db: invokestatic com/nnpg/aliceclient/access/b/sH.aY (II)I
      // 8de: istore 14
      // 8e0: goto 2b4
      // 8e3: ldc_w 112983124
      // 8e6: i2l
      // 8e7: ldc_w 604213278
      // 8ea: i2l
      // 8eb: lxor
      // 8ec: l2i
      // 8ed: istore 14
      // 8ef: iload 14
      // 8f1: ldc2_w 1852550077
      // 8f4: l2i
      // 8f5: ldc_w -708734300
      // 8f8: ixor
      // 8f9: invokestatic com/nnpg/aliceclient/access/b/sH.aZ (II)I
      // 8fc: istore 14
      // 8fe: goto 2b4
      // 901: ldc2_w -440778649
      // 904: l2i
      // 905: ldc_w -767059947
      // 908: ixor
      // 909: istore 14
      // 90b: iload 14
      // 90d: ldc_w 972148423
      // 910: i2l
      // 911: ldc_w 2138973348
      // 914: i2l
      // 915: lxor
      // 916: l2i
      // 917: invokestatic com/nnpg/aliceclient/access/b/sH.ba (II)I
      // 91a: istore 14
      // 91c: goto 2b4
      // 91f: ldc_w 723464793
      // 922: i2l
      // 923: ldc_w -2016721936
      // 926: i2l
      // 927: lxor
      // 928: l2i
      // 929: istore 14
      // 92b: iload 14
      // 92d: ldc_w 2134470221
      // 930: i2l
      // 931: ldc_w -246203305
      // 934: i2l
      // 935: lxor
      // 936: l2i
      // 937: invokestatic com/nnpg/aliceclient/access/b/sH.bb (II)I
      // 93a: istore 14
      // 93c: goto 2b4
      // 93f: ldc_w -1025448380
      // 942: i2l
      // 943: ldc_w 244071216
      // 946: i2l
      // 947: lxor
      // 948: l2i
      // 949: ldc2_w -1633484622
      // 94c: l2i
      // 94d: ldc_w -1633484620
      // 950: ixor
      // 951: idiv
      // 952: ldc_w -1775292636
      // 955: i2l
      // 956: ldc_w -1775292631
      // 959: i2l
      // 95a: lxor
      // 95b: l2i
      // 95c: idiv
      // 95d: ldc2_w 1301690408
      // 960: l2i
      // 961: ldc_w 1832374203
      // 964: ixor
      // 965: isub
      // 966: ldc_w -1468736328
      // 969: iadd
      // 96a: istore 14
      // 96c: goto 2b4
      // 96f: ldc2_w 149882925
      // 972: l2i
      // 973: ldc_w -1539606140
      // 976: ixor
      // 977: istore 14
      // 979: iload 14
      // 97b: ldc2_w 1462927253
      // 97e: l2i
      // 97f: ldc_w 993085691
      // 982: ixor
      // 983: invokestatic com/nnpg/aliceclient/access/b/sH.bc (II)I
      // 986: istore 14
      // 988: goto 2b4
      // 98b: ldc_w 1976035206
      // 98e: istore 14
      // 990: iload 14
      // 992: ldc2_w 1191809257
      // 995: l2i
      // 996: ldc_w -1763750933
      // 999: ixor
      // 99a: invokestatic com/nnpg/aliceclient/access/b/sH.bd (II)I
      // 99d: istore 14
      // 99f: goto 32c
      // 9a2: ldc2_w -975819506
      // 9a5: l2i
      // 9a6: ldc_w -599019343
      // 9a9: ixor
      // 9aa: istore 14
      // 9ac: iload 14
      // 9ae: ldc2_w -1625052106
      // 9b1: l2i
      // 9b2: ldc_w -519836247
      // 9b5: ixor
      // 9b6: invokestatic com/nnpg/aliceclient/access/b/sH.be (II)I
      // 9b9: istore 14
      // 9bb: goto 32c
      // 9be: ldc_w -999798502
      // 9c1: i2l
      // 9c2: ldc_w -1176389456
      // 9c5: i2l
      // 9c6: lxor
      // 9c7: l2i
      // 9c8: istore 14
      // 9ca: iload 14
      // 9cc: ldc2_w -817524648
      // 9cf: l2i
      // 9d0: ldc_w 405677462
      // 9d3: ixor
      // 9d4: invokestatic com/nnpg/aliceclient/access/b/sH.bf (II)I
      // 9d7: istore 14
      // 9d9: goto 32c
      // 9dc: ldc_w 2100270351
      // 9df: i2l
      // 9e0: ldc_w 1689389232
      // 9e3: i2l
      // 9e4: lxor
      // 9e5: l2i
      // 9e6: ldc2_w -425247820
      // 9e9: l2i
      // 9ea: ldc_w -425247836
      // 9ed: ixor
      // 9ee: idiv
      // 9ef: ldc_w 474860669
      // 9f2: i2l
      // 9f3: ldc_w -522549307
      // 9f6: i2l
      // 9f7: lxor
      // 9f8: l2i
      // 9f9: invokestatic java/lang/Math.max (II)I
      // 9fc: ldc_w 1900340312
      // 9ff: i2l
      // a00: ldc_w 7753651
      // a03: i2l
      // a04: lxor
      // a05: l2i
      // a06: iadd
      // a07: istore 14
      // a09: goto 32c
      // a0c: ldc_w 2011412993
      // a0f: i2l
      // a10: ldc_w -207124926
      // a13: i2l
      // a14: lxor
      // a15: l2i
      // a16: istore 14
      // a18: iload 14
      // a1a: ldc_w -517841597
      // a1d: i2l
      // a1e: ldc_w 1638287270
      // a21: i2l
      // a22: lxor
      // a23: l2i
      // a24: invokestatic com/nnpg/aliceclient/access/b/sH.bg (II)I
      // a27: istore 14
      // a29: goto 278
      // a2c: ldc2_w 2105797313
      // a2f: l2i
      // a30: ldc_w -1989846949
      // a33: ixor
      // a34: istore 14
      // a36: iload 14
      // a38: ldc_w -202220062
      // a3b: invokestatic com/nnpg/aliceclient/access/b/sH.bh (II)I
      // a3e: istore 14
      // a40: goto 278
      // a43: ldc_w -830563866
      // a46: i2l
      // a47: ldc_w 30592425
      // a4a: i2l
      // a4b: lxor
      // a4c: l2i
      // a4d: ldc2_w 1802576006
      // a50: l2i
      // a51: ldc_w -1640411912
      // a54: ixor
      // a55: iadd
      // a56: ldc2_w 583586604
      // a59: l2i
      // a5a: ldc_w -1867905196
      // a5d: ixor
      // a5e: invokestatic java/lang/Math.max (II)I
      // a61: ldc2_w -1051208195
      // a64: l2i
      // a65: ldc_w -249867570
      // a68: ixor
      // a69: iadd
      // a6a: istore 14
      // a6c: goto 314
      // a6f: ldc2_w -102518986
      // a72: l2i
      // a73: ldc_w -1108463652
      // a76: ixor
      // a77: istore 14
      // a79: iload 14
      // a7b: ldc2_w -1570945967
      // a7e: l2i
      // a7f: ldc_w -940781485
      // a82: ixor
      // a83: invokestatic com/nnpg/aliceclient/access/b/sH.bi (II)I
      // a86: istore 14
      // a88: goto 34c
      // a8b: ldc_w 1068188005
      // a8e: i2l
      // a8f: ldc_w -370205471
      // a92: i2l
      // a93: lxor
      // a94: l2i
      // a95: istore 14
      // a97: iload 14
      // a99: ldc_w -522657637
      // a9c: i2l
      // a9d: ldc_w -1926922831
      // aa0: i2l
      // aa1: lxor
      // aa2: l2i
      // aa3: invokestatic com/nnpg/aliceclient/access/b/sH.bj (II)I
      // aa6: istore 14
      // aa8: goto 364
      // try (79 -> 202): 1205 null
      // try (208 -> 210): 1205 null
      // try (43 -> 219): 1228 java/lang/ArithmeticException
      // try (43 -> 219): 1241 java/io/IOException
      // try (43 -> 219): 1241 java/lang/RuntimeException
   }

   private void f(Map<String, hT> var1) {
      int var4 = 1723495300;
      var4 = sH.cg(var4, 1866247435);
      switch (var4) {
         case -1511935516:
            kM.l(64);
            dM.m(
               -4,
               1,
               Long.parseUnsignedLong("6cjkf9bmhim5g", 32) ^ -7371987192020293809L,
               (boolean)((int)46859796L ^ true),
               Long.parseUnsignedLong("aegbmgvg20gvb", 32) ^ -6394699669936520215L,
               0,
               2
            );
         case -1511935515:
         default:
            Iterator var2 = var1.values().iterator();
            var4 = (973712793 ^ 1181901775 ^ -742844958)
               - (1729837407)
               + 672987208
               - -697820971;

            while (true) {
               switch (var4) {
                  case -1705213498:
                     hT var3 = (hT)var2.next();
                     this.g(var3.a(), var3.e());
                     var4 = (973712793 ^ 1181901775 ^ -742844958)
                        - (1729837407)
                        + (672987208)
                        - (-697820971);
                     break;
                  case -1705213497:
                     return;
                  case -1705213496:
                  default:
                     if (var2.hasNext()) {
                        var4 = -1650506655;
                        var4 = sH.cf(var4, 680869667);
                     } else {
                        var4 = 2020002750;
                        var4 = sH.ce(var4, -188819353);
                     }
                     break;
                  case -1705213495:
                     VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
                     tk.w(
                        Double.longBitsToDouble(Long.parseUnsignedLong("co05nsjd8tgnn", 32) ^ -8333427441925176585L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1hd9j4ej40s76", 32) ^ 6392071474328400102L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7nff529mn5bcr", 32) ^ 4299219186610253211L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("52io057d2u7r2", 32) ^ 7978971344571146082L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("593m9ors8s9fa", 32) ^ 1481343183862244842L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e4s95bghnfq26", 32) ^ -6762113762834519994L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dfntg1r1uttpu", 32) ^ 7507412681313154878L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eq1gvsvrnnf6g", 32) ^ -5954005101210518320L)
                     );
                     return;
               }
            }
      }
   }

   private void g(byte[] var1, int var2) {
      int var21 = -1061227316;
      var21 = sH.aN(var21, -2023165709);

      while (true) {
         switch (var21) {
            case 1072273565:
            default:
               long var3 = this.i;
               long var5 = this.j;
               long var7 = this.k;
               long var9 = this.l;
               long var11 = var3
                  ^ Long.rotateLeft(var5, 17)
                  ^ Long.rotateLeft(var7, 31)
                  ^ Long.rotateLeft(var9, 47)
                  ^ var2 * (Long.parseUnsignedLong("fepb5gi0ckhsq", 32) ^ 7589159374677883791L);
               int var13 = 0;
               int var14 = var1.length;
               long var15 = Long.parseUnsignedLong("2j999nsqvupm0", 32) ^ 3000850627933726400L;
               var21 = 718804460;
               var21 = sH.aH(var21, -900431690);

               label55:
               while (true) {
                  long var35;
                  long var10000;
                  label44:
                  switch (var21) {
                     case 1548174017:
                        var35 = var15;
                        var15 += Long.parseUnsignedLong("6vdbktgpsk04l", 32) ^ 8049468466824609940L;
                        var10000 = var11 + var35 * (Long.parseUnsignedLong("7o05p36sqo16b", 32) ^ -4370463661420387982L);
                        if ((var15 & (Long.parseUnsignedLong("ffi9me09a52dg", 32) ^ -591882021045630543L))
                           == (Long.parseUnsignedLong("4lvj3fk53rmkj", 32) ^ 5403865991585061523L)) {
                           var21 = ((1396848084) + 531422027) * -612416569
                              ^ -1832108347;
                        } else {
                           var21 = Math.max(663288979 / 10, 2146981203)
                              - (-1111693512)
                              - (1903828507)
                              - -767361754;
                        }

                        switch (var21) {
                           case 2122207963:
                              oV.i(
                                 -1,
                                 9,
                                 -1,
                                 1,
                                 0,
                                 1
                              );
                           case 2122207962:
                              var35 = var9;
                              var21 = 2093579217;
                              var21 = sH.aL(var21, 440507999);
                              break label44;
                           case 2122207964:
                           default:
                              var35 = var7;
                              var21 = 2093579217;
                              var21 = sH.aK(var21, 697511564);
                              break label44;
                        }
                     case 1548174018:
                        throw null;
                     case 1548174019:
                        return;
                     case 1548174020:
                     default:
                        if (var13 < var14) {
                           var21 = -1593144335;
                           var21 = sH.aJ(var21, -1976891337);
                        } else {
                           var21 = 724140453;
                           var21 = sH.aI(var21, -531238340);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var21) {
                        case -429788600:
                           gn.m(-1, (boolean)(1));
                           var21 = 99774851;
                           var21 = sH.aG(var21, 2080448116);
                           break;
                        case -429788599:
                        default:
                           long var17 = h(var10000 ^ var35);
                           int var19 = Math.min(8, var14 - var13);
                           int var20 = 0;
                           var21 = Math.max(
                                 Math.max(1206633874, -1409408079) + -559985908,
                                 436262011
                              )
                              - -168620216;

                           while (true) {
                              switch (var21) {
                                 case 815268179:
                                    var13 += var19;
                                    var21 = 718804460;
                                    var21 = sH.aM(var21, 1582282264);
                                    continue label55;
                                 case 815268180:
                                    throw null;
                                 case 815268181:
                                    var1[var13 + var20] = (byte)(var1[var13 + var20] ^ (byte)(var17 >>> (var20 << (3))));
                                    var20++;
                                    var21 = Math.max(
                                          Math.max(1206633874, -1409408079) + (-559985908),
                                          436262011
                                       )
                                       - -168620216;
                                    break;
                                 case 815268182:
                                 default:
                                    if (var20 < var19) {
                                       var21 = ((621267157) + (-63205476)) / (16)
                                          - -780389326;
                                    } else {
                                       var21 = Math.max(-1215517495 ^ -829272479, -1782417665)
                                          - (-515180669)
                                          + -1731979730;
                                    }
                              }
                           }
                     }
                  }
               }
            case 1072273566:
               jn.a();
               uJ.h(
                  -1,
                  1,
                  1,
                  1,
                  2,
                  1,
                  (boolean)((int)2091652209L ^ true)
               );
               var21 = -1192986703;
               var21 = sH.aF(var21, -956467092);
         }
      }
   }

   private static long h(long var0) {
      var0 += Long.parseUnsignedLong("f3ii19r3bs62k", 32) ^ 8069668743945675841L;
      var0 = (var0 ^ var0 >>> 30) * (Long.parseUnsignedLong("5tu22otbdnbcj", 32) ^ -2188743189953820630L);
      var0 = (var0 ^ var0 >>> (27)) * (Long.parseUnsignedLong("2a9392r1b4jvl", 32) ^ -5623834103762428386L);
      return var0 ^ var0 >>> (31);
   }

   private static void i(Map<String, hT> param0, List<String> param1) throws IOException {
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
      // 000: ldc2_w -1935386322
      // 003: l2i
      // 004: ldc_w -902605108
      // 007: ixor
      // 008: istore 15
      // 00a: iload 15
      // 00c: ldc2_w -141562086
      // 00f: l2i
      // 010: ldc_w 277822037
      // 013: ixor
      // 014: invokestatic com/nnpg/aliceclient/access/b/sH.I (II)I
      // 017: istore 15
      // 019: goto 2c9
      // 01c: aload 1
      // 01d: ifnull 482
      // 020: goto 49e
      // 023: nop
      // 024: invokestatic com/nnpg/aliceclient/access/b/uz.a ()Z
      // 027: pop
      // 028: ldc_w 479722885
      // 02b: i2l
      // 02c: ldc_w 479722888
      // 02f: i2l
      // 030: lxor
      // 031: l2i
      // 032: ldc_w -447202335
      // 035: i2l
      // 036: ldc_w -447202335
      // 039: i2l
      // 03a: lxor
      // 03b: l2i
      // 03c: invokestatic com/nnpg/aliceclient/access/b/gp.h (II)[I
      // 03f: pop
      // 040: aload 1
      // 041: invokeinterface java/util/List.size ()I 1
      // 046: ldc_w 229208461
      // 049: i2l
      // 04a: ldc_w 229208456
      // 04d: i2l
      // 04e: lxor
      // 04f: l2i
      // 050: if_icmpne 4bc
      // 053: goto 4d8
      // 056: aload 1
      // 057: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 05c: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/nnpg/aliceclient/access/b/rk.D (Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 061: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 066: ifne 4f6
      // 069: goto 514
      // 06c: new java/util/HashSet
      // 06f: dup
      // 070: aload 1
      // 071: invokespecial java/util/HashSet.<init> (Ljava/util/Collection;)V
      // 074: invokevirtual java/util/HashSet.size ()I
      // 077: ldc2_w 793405751
      // 07a: l2i
      // 07b: ldc_w 793405746
      // 07e: ixor
      // 07f: if_icmpeq 530
      // 082: goto 54f
      // 085: new java/io/IOException
      // 088: dup
      // 089: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 08c: bipush 115
      // 08e: aaload
      // 08f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 092: athrow
      // 093: ldc_w 311029041
      // 096: i2l
      // 097: ldc_w 311029044
      // 09a: i2l
      // 09b: lxor
      // 09c: l2i
      // 09d: anewarray 254
      // 0a0: astore 2
      // 0a1: ldc_w 948008306
      // 0a4: i2l
      // 0a5: ldc_w 948008311
      // 0a8: i2l
      // 0a9: lxor
      // 0aa: l2i
      // 0ab: anewarray 254
      // 0ae: astore 3
      // 0af: ldc2_w 248897258
      // 0b2: l2i
      // 0b3: ldc_w 248897258
      // 0b6: ixor
      // 0b7: istore 4
      // 0b9: goto 574
      // 0bc: iload 4
      // 0be: ldc_w 1861342508
      // 0c1: i2l
      // 0c2: ldc_w 1861342505
      // 0c5: i2l
      // 0c6: lxor
      // 0c7: l2i
      // 0c8: if_icmpge 592
      // 0cb: goto 5b2
      // 0ce: ldc2_w -33780439
      // 0d1: l2i
      // 0d2: ldc_w -33780376
      // 0d5: ixor
      // 0d6: iload 4
      // 0d8: iadd
      // 0d9: i2c
      // 0da: istore 5
      // 0dc: aload 2
      // 0dd: iload 4
      // 0df: new java/lang/StringBuilder
      // 0e2: dup
      // 0e3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e6: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0e9: bipush 112
      // 0eb: aaload
      // 0ec: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ef: iload 5
      // 0f1: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 0f4: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0f7: bipush 111
      // 0f9: aaload
      // 0fa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 100: getstatic java/nio/charset/StandardCharsets.US_ASCII Ljava/nio/charset/Charset;
      // 103: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 106: aastore
      // 107: aload 3
      // 108: iload 4
      // 10a: aload 1
      // 10b: iload 4
      // 10d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 112: checkcast java/lang/String
      // 115: getstatic java/nio/charset/StandardCharsets.US_ASCII Ljava/nio/charset/Charset;
      // 118: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 11b: aastore
      // 11c: iinc 4 1
      // 11f: goto 5d0
      // 122: ldc2_w -2026612560
      // 125: l2i
      // 126: ldc_w -2026612555
      // 129: ixor
      // 12a: newarray 10
      // 12c: astore 4
      // 12e: ldc2_w -153006555
      // 131: l2i
      // 132: ldc_w -153006560
      // 135: ixor
      // 136: anewarray 111
      // 139: astore 5
      // 13b: ldc_w 197935276
      // 13e: i2l
      // 13f: ldc_w 197935273
      // 142: i2l
      // 143: lxor
      // 144: l2i
      // 145: newarray 4
      // 147: astore 6
      // 149: aload 0
      // 14a: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 14f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 154: astore 7
      // 156: goto 5ee
      // 159: aload 7
      // 15b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 160: ifeq 62e
      // 163: goto 667
      // 166: aload 7
      // 168: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 16d: checkcast java/util/Map$Entry
      // 170: astore 8
      // 172: aload 8
      // 174: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 179: checkcast com/nnpg/aliceclient/access/b/hT
      // 17c: invokestatic com/nnpg/aliceclient/access/b/rk.j (Lcom/nnpg/aliceclient/access/b/hT;)[B
      // 17f: astore 9
      // 181: goto 6a7
      // 184: ldc_w -520568860
      // 187: i2l
      // 188: ldc_w -520568860
      // 18b: i2l
      // 18c: lxor
      // 18d: l2i
      // 18e: istore 10
      // 190: goto 6da
      // 193: iload 10
      // 195: ldc2_w 559884544
      // 198: l2i
      // 199: ldc_w 559884549
      // 19c: ixor
      // 19d: if_icmpge 713
      // 1a0: goto 72a
      // 1a3: bipush 0
      // 1a4: istore 11
      // 1a6: goto 746
      // 1a9: aload 9
      // 1ab: aload 2
      // 1ac: iload 10
      // 1ae: aaload
      // 1af: iload 11
      // 1b1: invokestatic com/nnpg/aliceclient/access/b/rk.m ([B[BI)I
      // 1b4: dup
      // 1b5: istore 11
      // 1b7: iflt 764
      // 1ba: goto 77d
      // 1bd: aload 4
      // 1bf: iload 10
      // 1c1: dup2
      // 1c2: iaload
      // 1c3: ldc2_w 421074262
      // 1c6: l2i
      // 1c7: ldc_w 421074263
      // 1ca: ixor
      // 1cb: iadd
      // 1cc: iastore
      // 1cd: iload 11
      // 1cf: aload 2
      // 1d0: iload 10
      // 1d2: aaload
      // 1d3: arraylength
      // 1d4: iadd
      // 1d5: istore 12
      // 1d7: iload 12
      // 1d9: ldc2_w -607885009
      // 1dc: l2i
      // 1dd: ldc_w -607885041
      // 1e0: ixor
      // 1e1: iadd
      // 1e2: istore 13
      // 1e4: iload 13
      // 1e6: aload 9
      // 1e8: arraylength
      // 1e9: if_icmpgt 799
      // 1ec: goto 7bc
      // 1ef: aload 6
      // 1f1: iload 10
      // 1f3: aload 9
      // 1f5: iload 12
      // 1f7: iload 13
      // 1f9: invokestatic java/util/Arrays.copyOfRange ([BII)[B
      // 1fc: aload 3
      // 1fd: iload 10
      // 1ff: aaload
      // 200: invokestatic java/security/MessageDigest.isEqual ([B[B)Z
      // 203: bastore
      // 204: goto 7dc
      // 207: aload 5
      // 209: iload 10
      // 20b: aload 8
      // 20d: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 212: checkcast java/lang/String
      // 215: aastore
      // 216: iload 12
      // 218: istore 11
      // 21a: goto 801
      // 21d: iinc 10 1
      // 220: goto 818
      // 223: aload 9
      // 225: ldc_w 1743903304
      // 228: i2l
      // 229: ldc_w 1743903304
      // 22c: i2l
      // 22d: lxor
      // 22e: l2i
      // 22f: invokestatic java/util/Arrays.fill ([BB)V
      // 232: goto 84d
      // 235: astore 14
      // 237: goto 88a
      // 23a: aload 9
      // 23c: ldc_w 1978613650
      // 23f: i2l
      // 240: ldc_w 1978613650
      // 243: i2l
      // 244: lxor
      // 245: l2i
      // 246: invokestatic java/util/Arrays.fill ([BB)V
      // 249: aload 14
      // 24b: athrow
      // 24c: goto 8a8
      // 24f: new java/util/HashSet
      // 252: dup
      // 253: invokespecial java/util/HashSet.<init> ()V
      // 256: astore 7
      // 258: ldc_w -405089148
      // 25b: i2l
      // 25c: ldc_w -405089148
      // 25f: i2l
      // 260: lxor
      // 261: l2i
      // 262: istore 8
      // 264: goto 8e3
      // 267: iload 8
      // 269: ldc2_w 246650865
      // 26c: l2i
      // 26d: ldc_w 246650868
      // 270: ixor
      // 271: if_icmpge 901
      // 274: goto 91f
      // 277: aload 4
      // 279: iload 8
      // 27b: iaload
      // 27c: ldc_w -289736299
      // 27f: i2l
      // 280: ldc_w -289736300
      // 283: i2l
      // 284: lxor
      // 285: l2i
      // 286: if_icmpne 93d
      // 289: goto 96d
      // 28c: aload 6
      // 28e: iload 8
      // 290: baload
      // 291: ifeq 9ab
      // 294: goto 9d9
      // 297: aload 5
      // 299: iload 8
      // 29b: aaload
      // 29c: ifnull 9f0
      // 29f: goto a20
      // 2a2: aload 7
      // 2a4: aload 5
      // 2a6: iload 8
      // 2a8: aaload
      // 2a9: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 2ae: ifne a59
      // 2b1: goto a79
      // 2b4: new java/io/IOException
      // 2b7: dup
      // 2b8: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2bb: bipush 113
      // 2bd: aaload
      // 2be: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 2c1: athrow
      // 2c2: iinc 8 1
      // 2c5: goto a97
      // 2c8: return
      // 2c9: iload 15
      // 2cb: tableswitch -687 -777869627 -777869621 -582 -687 -568 -629 -680 -651 -607
      // 2f4: iload 15
      // 2f6: tableswitch -570 165279630 165279633 -468 -552 282 -570
      // 314: iload 15
      // 316: tableswitch -445 1686600881 1686600884 -432 -445 -199 335
      // 334: iload 15
      // 336: tableswitch -434 1097534944 1097534945 -434 303
      // 34c: iload 15
      // 34e: tableswitch -443 -1370933462 -1370933458 -443 -427 284 -258 -299
      // 370: iload 15
      // 372: tableswitch -457 -1492802833 -1492802830 -437 248 -341 -457
      // 390: iload 15
      // 392: tableswitch -419 -174260701 -174260699 219 -419 -395
      // 3ac: iload 15
      // 3ae: tableswitch -377 938166978 938166979 194 -377
      // 3c4: iload 15
      // 3c6: tableswitch -396 -2011344243 -2011344242 174 -396
      // 3dc: iload 15
      // 3de: tableswitch -375 -2026613306 -2026613298 -327 -316 -375 -284 155 -298 -359 -278 -338
      // 410: nop
      // 411: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 414: bipush 114
      // 416: aaload
      // 417: bipush 32
      // 419: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 41c: ldc2_w 4919158255892714648
      // 41f: lxor
      // 420: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 423: ldc2_w 848250882
      // 426: l2i
      // 427: ldc_w 848250883
      // 42a: ixor
      // 42b: ldc_w -1624423462
      // 42e: i2l
      // 42f: ldc_w -1624423472
      // 432: i2l
      // 433: lxor
      // 434: l2i
      // 435: invokestatic com/nnpg/aliceclient/access/b/kl.d (DII)Ljava/lang/String;
      // 438: pop
      // 439: ldc_w -1094147188
      // 43c: ldc_w 1181668329
      // 43f: iadd
      // 440: ldc_w 1677905611
      // 443: invokestatic java/lang/Math.max (II)I
      // 446: ldc_w 1855603200
      // 449: i2l
      // 44a: ldc_w 1855603215
      // 44d: i2l
      // 44e: lxor
      // 44f: l2i
      // 450: idiv
      // 451: ldc_w 1111000466
      // 454: i2l
      // 455: ldc_w -1064180048
      // 458: i2l
      // 459: lxor
      // 45a: l2i
      // 45b: isub
      // 45c: ldc_w 227458616
      // 45f: isub
      // 460: istore 15
      // 462: goto 2f4
      // 465: invokestatic com/nnpg/aliceclient/access/b/iC.a ()Z
      // 468: pop
      // 469: return
      // 46a: nop
      // 46b: aconst_null
      // 46c: athrow
      // 46d: nop
      // 46e: aconst_null
      // 46f: athrow
      // 470: nop
      // 471: pop
      // 472: aconst_null
      // 473: athrow
      // 474: invokestatic com/nnpg/aliceclient/modules/autobuild/FluidWork$Found.values ()[Lcom/nnpg/aliceclient/modules/autobuild/FluidWork$Found;
      // 477: pop
      // 478: return
      // 479: invokestatic com/nnpg/aliceclient/access/b/uz.a ()Z
      // 47c: pop
      // 47d: invokestatic com/nnpg/aliceclient/access/b/sZ.L ()Z
      // 480: pop
      // 481: return
      // 482: ldc_w -1221979631
      // 485: i2l
      // 486: ldc_w 126919211
      // 489: i2l
      // 48a: lxor
      // 48b: l2i
      // 48c: ldc2_w 32854552
      // 48f: l2i
      // 490: ldc_w 1729887446
      // 493: ixor
      // 494: iadd
      // 495: ldc_w -972293683
      // 498: ixor
      // 499: istore 15
      // 49b: goto 2c9
      // 49e: ldc_w 211930309
      // 4a1: i2l
      // 4a2: ldc_w -1563808523
      // 4a5: i2l
      // 4a6: lxor
      // 4a7: l2i
      // 4a8: istore 15
      // 4aa: iload 15
      // 4ac: ldc2_w 1303788917
      // 4af: l2i
      // 4b0: ldc_w -527547423
      // 4b3: ixor
      // 4b4: invokestatic com/nnpg/aliceclient/access/b/sH.m (II)I
      // 4b7: istore 15
      // 4b9: goto 2c9
      // 4bc: ldc_w 839271313
      // 4bf: i2l
      // 4c0: ldc_w -2101546069
      // 4c3: i2l
      // 4c4: lxor
      // 4c5: l2i
      // 4c6: ldc_w 1726918350
      // 4c9: iadd
      // 4ca: ldc2_w 1002994957
      // 4cd: l2i
      // 4ce: ldc_w -37518144
      // 4d1: ixor
      // 4d2: ixor
      // 4d3: istore 15
      // 4d5: goto 2c9
      // 4d8: ldc2_w 1342171460
      // 4db: l2i
      // 4dc: ldc_w -272753539
      // 4df: ixor
      // 4e0: istore 15
      // 4e2: iload 15
      // 4e4: ldc_w 276540552
      // 4e7: i2l
      // 4e8: ldc_w 2036853125
      // 4eb: i2l
      // 4ec: lxor
      // 4ed: l2i
      // 4ee: invokestatic com/nnpg/aliceclient/access/b/sH.n (II)I
      // 4f1: istore 15
      // 4f3: goto 2c9
      // 4f6: ldc2_w -2057518521
      // 4f9: l2i
      // 4fa: ldc_w 904295037
      // 4fd: ixor
      // 4fe: istore 15
      // 500: iload 15
      // 502: ldc_w -293365430
      // 505: i2l
      // 506: ldc_w -401196914
      // 509: i2l
      // 50a: lxor
      // 50b: l2i
      // 50c: invokestatic com/nnpg/aliceclient/access/b/sH.o (II)I
      // 50f: istore 15
      // 511: goto 2c9
      // 514: ldc2_w -1044942742
      // 517: l2i
      // 518: ldc_w 1142252649
      // 51b: ixor
      // 51c: istore 15
      // 51e: iload 15
      // 520: ldc2_w 451656700
      // 523: l2i
      // 524: ldc_w 1927082482
      // 527: ixor
      // 528: invokestatic com/nnpg/aliceclient/access/b/sH.p (II)I
      // 52b: istore 15
      // 52d: goto 2c9
      // 530: ldc2_w 381333359
      // 533: l2i
      // 534: ldc_w 887617261
      // 537: ixor
      // 538: ldc2_w -1157607987
      // 53b: l2i
      // 53c: ldc_w 857879029
      // 53f: ixor
      // 540: iadd
      // 541: ldc2_w 1715490947
      // 544: l2i
      // 545: ldc_w 496837630
      // 548: ixor
      // 549: ixor
      // 54a: istore 15
      // 54c: goto 2c9
      // 54f: ldc_w 733298268
      // 552: i2l
      // 553: ldc_w -1693479322
      // 556: i2l
      // 557: lxor
      // 558: l2i
      // 559: ldc_w 1234636371
      // 55c: i2l
      // 55d: ldc_w 796500125
      // 560: i2l
      // 561: lxor
      // 562: l2i
      // 563: iadd
      // 564: ldc_w 1112823902
      // 567: i2l
      // 568: ldc_w -2074107501
      // 56b: i2l
      // 56c: lxor
      // 56d: l2i
      // 56e: ixor
      // 56f: istore 15
      // 571: goto 2c9
      // 574: ldc2_w -1088609743
      // 577: l2i
      // 578: ldc_w 1065953888
      // 57b: ixor
      // 57c: istore 15
      // 57e: iload 15
      // 580: ldc_w -1243437337
      // 583: i2l
      // 584: ldc_w 1178146051
      // 587: i2l
      // 588: lxor
      // 589: l2i
      // 58a: invokestatic com/nnpg/aliceclient/access/b/sH.q (II)I
      // 58d: istore 15
      // 58f: goto 2f4
      // 592: ldc_w 1803277148
      // 595: i2l
      // 596: ldc_w 1473637889
      // 599: i2l
      // 59a: lxor
      // 59b: l2i
      // 59c: istore 15
      // 59e: iload 15
      // 5a0: ldc_w 317533010
      // 5a3: i2l
      // 5a4: ldc_w -929737629
      // 5a7: i2l
      // 5a8: lxor
      // 5a9: l2i
      // 5aa: invokestatic com/nnpg/aliceclient/access/b/sH.r (II)I
      // 5ad: istore 15
      // 5af: goto 2f4
      // 5b2: ldc_w -1260853401
      // 5b5: i2l
      // 5b6: ldc_w 576395
      // 5b9: i2l
      // 5ba: lxor
      // 5bb: l2i
      // 5bc: istore 15
      // 5be: iload 15
      // 5c0: ldc2_w -490327747
      // 5c3: l2i
      // 5c4: ldc_w -1231211409
      // 5c7: ixor
      // 5c8: invokestatic com/nnpg/aliceclient/access/b/sH.s (II)I
      // 5cb: istore 15
      // 5cd: goto 2f4
      // 5d0: ldc_w 1831502848
      // 5d3: i2l
      // 5d4: ldc_w -306279343
      // 5d7: i2l
      // 5d8: lxor
      // 5d9: l2i
      // 5da: ldc_w 1416760033
      // 5dd: i2l
      // 5de: ldc_w -996208447
      // 5e1: i2l
      // 5e2: lxor
      // 5e3: l2i
      // 5e4: isub
      // 5e5: ldc_w -427877984
      // 5e8: ixor
      // 5e9: istore 15
      // 5eb: goto 2f4
      // 5ee: ldc_w -1658083831
      // 5f1: i2l
      // 5f2: ldc_w -1255760392
      // 5f5: i2l
      // 5f6: lxor
      // 5f7: l2i
      // 5f8: ldc_w 368467349
      // 5fb: i2l
      // 5fc: ldc_w 368467333
      // 5ff: i2l
      // 600: lxor
      // 601: l2i
      // 602: idiv
      // 603: ldc2_w -441780420
      // 606: l2i
      // 607: ldc_w -441780418
      // 60a: ixor
      // 60b: idiv
      // 60c: ldc_w -697185128
      // 60f: i2l
      // 610: ldc_w 1760011431
      // 613: i2l
      // 614: lxor
      // 615: l2i
      // 616: imul
      // 617: ldc2_w -766111688
      // 61a: l2i
      // 61b: ldc_w 1674711316
      // 61e: ixor
      // 61f: isub
      // 620: ldc2_w -1136739357
      // 623: l2i
      // 624: ldc_w -1380291554
      // 627: ixor
      // 628: iadd
      // 629: istore 15
      // 62b: goto 314
      // 62e: ldc2_w -1855378824
      // 631: l2i
      // 632: ldc_w 1005116589
      // 635: ixor
      // 636: ldc_w 115078610
      // 639: i2l
      // 63a: ldc_w 115078613
      // 63d: i2l
      // 63e: lxor
      // 63f: l2i
      // 640: idiv
      // 641: ldc_w 1798406839
      // 644: i2l
      // 645: ldc_w -1129662375
      // 648: i2l
      // 649: lxor
      // 64a: l2i
      // 64b: invokestatic java/lang/Math.max (II)I
      // 64e: ldc_w -692747418
      // 651: i2l
      // 652: ldc_w 711668824
      // 655: i2l
      // 656: lxor
      // 657: l2i
      // 658: isub
      // 659: ldc2_w -885227601
      // 65c: l2i
      // 65d: ldc_w 1498527286
      // 660: ixor
      // 661: ixor
      // 662: istore 15
      // 664: goto 314
      // 667: ldc2_w -1743051459
      // 66a: l2i
      // 66b: ldc_w -658927918
      // 66e: ixor
      // 66f: ldc2_w 1211162537
      // 672: l2i
      // 673: ldc_w -706828156
      // 676: ixor
      // 677: invokestatic java/lang/Math.max (II)I
      // 67a: ldc2_w -1141946490
      // 67d: l2i
      // 67e: ldc_w -6930985
      // 681: ixor
      // 682: imul
      // 683: ldc2_w -1314806826
      // 686: l2i
      // 687: ldc_w -1314806821
      // 68a: ixor
      // 68b: idiv
      // 68c: ldc_w -908075815
      // 68f: i2l
      // 690: ldc_w -894770474
      // 693: i2l
      // 694: lxor
      // 695: l2i
      // 696: invokestatic java/lang/Math.max (II)I
      // 699: ldc2_w -1865682154
      // 69c: l2i
      // 69d: ldc_w -147213912
      // 6a0: ixor
      // 6a1: ixor
      // 6a2: istore 15
      // 6a4: goto 314
      // 6a7: ldc2_w 647845784
      // 6aa: l2i
      // 6ab: ldc_w -1857374281
      // 6ae: ixor
      // 6af: ldc2_w 1916484192
      // 6b2: l2i
      // 6b3: ldc_w 1086144434
      // 6b6: ixor
      // 6b7: iadd
      // 6b8: ldc2_w -1122841848
      // 6bb: l2i
      // 6bc: ldc_w -1719703885
      // 6bf: ixor
      // 6c0: isub
      // 6c1: ldc2_w 2006413980
      // 6c4: l2i
      // 6c5: ldc_w -1998879632
      // 6c8: ixor
      // 6c9: invokestatic java/lang/Math.max (II)I
      // 6cc: ldc2_w 1969370109
      // 6cf: l2i
      // 6d0: ldc_w -884619023
      // 6d3: ixor
      // 6d4: ixor
      // 6d5: istore 15
      // 6d7: goto 334
      // 6da: ldc_w 478809176
      // 6dd: i2l
      // 6de: ldc_w -1106419641
      // 6e1: i2l
      // 6e2: lxor
      // 6e3: l2i
      // 6e4: ldc2_w -334006696
      // 6e7: l2i
      // 6e8: ldc_w 1736939469
      // 6eb: ixor
      // 6ec: imul
      // 6ed: ldc2_w -409269614
      // 6f0: l2i
      // 6f1: ldc_w -110799499
      // 6f4: ixor
      // 6f5: imul
      // 6f6: ldc_w 1176981317
      // 6f9: i2l
      // 6fa: ldc_w -1287639399
      // 6fd: i2l
      // 6fe: lxor
      // 6ff: l2i
      // 700: invokestatic java/lang/Math.max (II)I
      // 703: ldc_w -1997116668
      // 706: i2l
      // 707: ldc_w 806862410
      // 70a: i2l
      // 70b: lxor
      // 70c: l2i
      // 70d: iadd
      // 70e: istore 15
      // 710: goto 34c
      // 713: ldc2_w 859984783
      // 716: l2i
      // 717: ldc_w 2058904439
      // 71a: ixor
      // 71b: istore 15
      // 71d: iload 15
      // 71f: ldc_w 1118678942
      // 722: invokestatic com/nnpg/aliceclient/access/b/sH.t (II)I
      // 725: istore 15
      // 727: goto 34c
      // 72a: ldc2_w 503847760
      // 72d: l2i
      // 72e: ldc_w -1966289945
      // 731: ixor
      // 732: istore 15
      // 734: iload 15
      // 736: ldc2_w 2143984895
      // 739: l2i
      // 73a: ldc_w -401176500
      // 73d: ixor
      // 73e: invokestatic com/nnpg/aliceclient/access/b/sH.u (II)I
      // 741: istore 15
      // 743: goto 34c
      // 746: ldc_w -2036616814
      // 749: i2l
      // 74a: ldc_w 1293451166
      // 74d: i2l
      // 74e: lxor
      // 74f: l2i
      // 750: istore 15
      // 752: iload 15
      // 754: ldc2_w 43365113
      // 757: l2i
      // 758: ldc_w 1500893793
      // 75b: ixor
      // 75c: invokestatic com/nnpg/aliceclient/access/b/sH.v (II)I
      // 75f: istore 15
      // 761: goto 370
      // 764: ldc_w 814515641
      // 767: istore 15
      // 769: iload 15
      // 76b: ldc_w 35414193
      // 76e: i2l
      // 76f: ldc_w -18811873
      // 772: i2l
      // 773: lxor
      // 774: l2i
      // 775: invokestatic com/nnpg/aliceclient/access/b/sH.w (II)I
      // 778: istore 15
      // 77a: goto 370
      // 77d: ldc2_w 1869401952
      // 780: l2i
      // 781: ldc_w -2014571673
      // 784: ixor
      // 785: istore 15
      // 787: iload 15
      // 789: ldc2_w -418293676
      // 78c: l2i
      // 78d: ldc_w -1151047281
      // 790: ixor
      // 791: invokestatic com/nnpg/aliceclient/access/b/sH.x (II)I
      // 794: istore 15
      // 796: goto 370
      // 799: ldc_w -588612848
      // 79c: i2l
      // 79d: ldc_w 1795795632
      // 7a0: i2l
      // 7a1: lxor
      // 7a2: l2i
      // 7a3: ldc2_w 371349118
      // 7a6: l2i
      // 7a7: ldc_w 371349105
      // 7aa: ixor
      // 7ab: idiv
      // 7ac: ldc_w -653228975
      // 7af: i2l
      // 7b0: ldc_w -595275704
      // 7b3: i2l
      // 7b4: lxor
      // 7b5: l2i
      // 7b6: isub
      // 7b7: istore 15
      // 7b9: goto 390
      // 7bc: ldc_w -445475912
      // 7bf: i2l
      // 7c0: ldc_w 1642494041
      // 7c3: i2l
      // 7c4: lxor
      // 7c5: l2i
      // 7c6: istore 15
      // 7c8: iload 15
      // 7ca: ldc_w -1795961507
      // 7cd: i2l
      // 7ce: ldc_w 1961620918
      // 7d1: i2l
      // 7d2: lxor
      // 7d3: l2i
      // 7d4: invokestatic com/nnpg/aliceclient/access/b/sH.y (II)I
      // 7d7: istore 15
      // 7d9: goto 390
      // 7dc: ldc_w 1606808486
      // 7df: i2l
      // 7e0: ldc_w -400154106
      // 7e3: i2l
      // 7e4: lxor
      // 7e5: l2i
      // 7e6: ldc_w 243590446
      // 7e9: i2l
      // 7ea: ldc_w 243590433
      // 7ed: i2l
      // 7ee: lxor
      // 7ef: l2i
      // 7f0: idiv
      // 7f1: ldc_w -709009019
      // 7f4: i2l
      // 7f5: ldc_w -802605668
      // 7f8: i2l
      // 7f9: lxor
      // 7fa: l2i
      // 7fb: isub
      // 7fc: istore 15
      // 7fe: goto 390
      // 801: ldc2_w -114753817
      // 804: l2i
      // 805: ldc_w 850079979
      // 808: ixor
      // 809: istore 15
      // 80b: iload 15
      // 80d: ldc_w 1459184102
      // 810: invokestatic com/nnpg/aliceclient/access/b/sH.z (II)I
      // 813: istore 15
      // 815: goto 370
      // 818: ldc2_w 899381090
      // 81b: l2i
      // 81c: ldc_w -1759765635
      // 81f: ixor
      // 820: ldc_w 13370680
      // 823: i2l
      // 824: ldc_w -1956846419
      // 827: i2l
      // 828: lxor
      // 829: l2i
      // 82a: imul
      // 82b: ldc2_w -140725
      // 82e: l2i
      // 82f: ldc_w -519862868
      // 832: ixor
      // 833: imul
      // 834: ldc2_w -1391280850
      // 837: l2i
      // 838: ldc_w 1484119282
      // 83b: ixor
      // 83c: invokestatic java/lang/Math.max (II)I
      // 83f: ldc2_w 1492158638
      // 842: l2i
      // 843: ldc_w -535732768
      // 846: ixor
      // 847: iadd
      // 848: istore 15
      // 84a: goto 34c
      // 84d: ldc_w -1377252863
      // 850: i2l
      // 851: ldc_w 40765481
      // 854: i2l
      // 855: lxor
      // 856: l2i
      // 857: ldc_w 1385475730
      // 85a: i2l
      // 85b: ldc_w -52106480
      // 85e: i2l
      // 85f: lxor
      // 860: l2i
      // 861: invokestatic java/lang/Math.max (II)I
      // 864: ldc_w -2061761798
      // 867: i2l
      // 868: ldc_w 2052651920
      // 86b: i2l
      // 86c: lxor
      // 86d: l2i
      // 86e: invokestatic java/lang/Math.max (II)I
      // 871: ldc2_w 2126462538
      // 874: l2i
      // 875: ldc_w 2126462554
      // 878: ixor
      // 879: idiv
      // 87a: ldc_w -2101620692
      // 87d: i2l
      // 87e: ldc_w -754538346
      // 881: i2l
      // 882: lxor
      // 883: l2i
      // 884: ixor
      // 885: istore 15
      // 887: goto 34c
      // 88a: ldc2_w -1852093271
      // 88d: l2i
      // 88e: ldc_w 716549675
      // 891: ixor
      // 892: istore 15
      // 894: iload 15
      // 896: ldc_w 1971140491
      // 899: i2l
      // 89a: ldc_w 850217678
      // 89d: i2l
      // 89e: lxor
      // 89f: l2i
      // 8a0: invokestatic com/nnpg/aliceclient/access/b/sH.A (II)I
      // 8a3: istore 15
      // 8a5: goto 3c4
      // 8a8: ldc2_w -975701029
      // 8ab: l2i
      // 8ac: ldc_w -304431062
      // 8af: ixor
      // 8b0: ldc_w 632592917
      // 8b3: i2l
      // 8b4: ldc_w 632592901
      // 8b7: i2l
      // 8b8: lxor
      // 8b9: l2i
      // 8ba: idiv
      // 8bb: ldc_w 78221312
      // 8be: i2l
      // 8bf: ldc_w 78221314
      // 8c2: i2l
      // 8c3: lxor
      // 8c4: l2i
      // 8c5: idiv
      // 8c6: ldc_w -1097439169
      // 8c9: imul
      // 8ca: ldc_w -249538558
      // 8cd: i2l
      // 8ce: ldc_w 1084512558
      // 8d1: i2l
      // 8d2: lxor
      // 8d3: l2i
      // 8d4: isub
      // 8d5: ldc2_w -1789985631
      // 8d8: l2i
      // 8d9: ldc_w -2067125412
      // 8dc: ixor
      // 8dd: iadd
      // 8de: istore 15
      // 8e0: goto 314
      // 8e3: ldc2_w 801227723
      // 8e6: l2i
      // 8e7: ldc_w -1341233548
      // 8ea: ixor
      // 8eb: istore 15
      // 8ed: iload 15
      // 8ef: ldc_w 1781455986
      // 8f2: i2l
      // 8f3: ldc_w 1020155253
      // 8f6: i2l
      // 8f7: lxor
      // 8f8: l2i
      // 8f9: invokestatic com/nnpg/aliceclient/access/b/sH.B (II)I
      // 8fc: istore 15
      // 8fe: goto 3dc
      // 901: ldc2_w 217240700
      // 904: l2i
      // 905: ldc_w 922168000
      // 908: ixor
      // 909: istore 15
      // 90b: iload 15
      // 90d: ldc_w 1959031095
      // 910: i2l
      // 911: ldc_w -553537641
      // 914: i2l
      // 915: lxor
      // 916: l2i
      // 917: invokestatic com/nnpg/aliceclient/access/b/sH.C (II)I
      // 91a: istore 15
      // 91c: goto 3dc
      // 91f: ldc2_w -1426759059
      // 922: l2i
      // 923: ldc_w -1181933677
      // 926: ixor
      // 927: istore 15
      // 929: iload 15
      // 92b: ldc_w -866604080
      // 92e: i2l
      // 92f: ldc_w -1024073272
      // 932: i2l
      // 933: lxor
      // 934: l2i
      // 935: invokestatic com/nnpg/aliceclient/access/b/sH.D (II)I
      // 938: istore 15
      // 93a: goto 3dc
      // 93d: ldc2_w 1853546088
      // 940: l2i
      // 941: ldc_w 620831179
      // 944: ixor
      // 945: ldc_w -665306621
      // 948: i2l
      // 949: ldc_w 1106268563
      // 94c: i2l
      // 94d: lxor
      // 94e: l2i
      // 94f: invokestatic java/lang/Math.max (II)I
      // 952: ldc_w -877945732
      // 955: i2l
      // 956: ldc_w 1190336875
      // 959: i2l
      // 95a: lxor
      // 95b: l2i
      // 95c: imul
      // 95d: ldc_w 1089324796
      // 960: i2l
      // 961: ldc_w 488781202
      // 964: i2l
      // 965: lxor
      // 966: l2i
      // 967: ixor
      // 968: istore 15
      // 96a: goto 3dc
      // 96d: ldc2_w -1878103394
      // 970: l2i
      // 971: ldc_w -268086332
      // 974: ixor
      // 975: ldc2_w 289587347
      // 978: l2i
      // 979: ldc_w -1859358331
      // 97c: ixor
      // 97d: iadd
      // 97e: ldc_w 1027546840
      // 981: i2l
      // 982: ldc_w -994350601
      // 985: i2l
      // 986: lxor
      // 987: l2i
      // 988: imul
      // 989: ldc2_w -190625216
      // 98c: l2i
      // 98d: ldc_w -110631303
      // 990: ixor
      // 991: imul
      // 992: ldc2_w -1577706980
      // 995: l2i
      // 996: ldc_w -1577706996
      // 999: ixor
      // 99a: idiv
      // 99b: ldc_w -904051891
      // 99e: i2l
      // 99f: ldc_w 1192487008
      // 9a2: i2l
      // 9a3: lxor
      // 9a4: l2i
      // 9a5: iadd
      // 9a6: istore 15
      // 9a8: goto 3dc
      // 9ab: ldc2_w -1034525514
      // 9ae: l2i
      // 9af: ldc_w -1993499883
      // 9b2: ixor
      // 9b3: ldc2_w -1774230446
      // 9b6: l2i
      // 9b7: ldc_w 261558210
      // 9ba: ixor
      // 9bb: invokestatic java/lang/Math.max (II)I
      // 9be: ldc_w -1376392400
      // 9c1: i2l
      // 9c2: ldc_w 548236839
      // 9c5: i2l
      // 9c6: lxor
      // 9c7: l2i
      // 9c8: imul
      // 9c9: ldc_w 1685223914
      // 9cc: i2l
      // 9cd: ldc_w 968723076
      // 9d0: i2l
      // 9d1: lxor
      // 9d2: l2i
      // 9d3: ixor
      // 9d4: istore 15
      // 9d6: goto 3dc
      // 9d9: ldc2_w 12067953
      // 9dc: l2i
      // 9dd: ldc_w 657553750
      // 9e0: ixor
      // 9e1: istore 15
      // 9e3: iload 15
      // 9e5: ldc_w 1477839589
      // 9e8: invokestatic com/nnpg/aliceclient/access/b/sH.E (II)I
      // 9eb: istore 15
      // 9ed: goto 3dc
      // 9f0: ldc2_w 1448262681
      // 9f3: l2i
      // 9f4: ldc_w 489243578
      // 9f7: ixor
      // 9f8: ldc_w -1652416486
      // 9fb: i2l
      // 9fc: ldc_w 69880714
      // 9ff: i2l
      // a00: lxor
      // a01: l2i
      // a02: invokestatic java/lang/Math.max (II)I
      // a05: ldc_w -339404226
      // a08: i2l
      // a09: ldc_w 1721605929
      // a0c: i2l
      // a0d: lxor
      // a0e: l2i
      // a0f: imul
      // a10: ldc_w 900458589
      // a13: i2l
      // a14: ldc_w 1751391027
      // a17: i2l
      // a18: lxor
      // a19: l2i
      // a1a: ixor
      // a1b: istore 15
      // a1d: goto 3dc
      // a20: ldc_w 2081241979
      // a23: i2l
      // a24: ldc_w 257260603
      // a27: i2l
      // a28: lxor
      // a29: l2i
      // a2a: ldc_w -2024776513
      // a2d: i2l
      // a2e: ldc_w -980473040
      // a31: i2l
      // a32: lxor
      // a33: l2i
      // a34: isub
      // a35: ldc_w 1190560809
      // a38: i2l
      // a39: ldc_w 54022865
      // a3c: i2l
      // a3d: lxor
      // a3e: l2i
      // a3f: iadd
      // a40: ldc_w 2106954163
      // a43: i2l
      // a44: ldc_w -802849112
      // a47: i2l
      // a48: lxor
      // a49: l2i
      // a4a: ixor
      // a4b: ldc2_w 311695629
      // a4e: l2i
      // a4f: ldc_w 1180101350
      // a52: ixor
      // a53: isub
      // a54: istore 15
      // a56: goto 3dc
      // a59: ldc_w -1063346654
      // a5c: i2l
      // a5d: ldc_w 2132025535
      // a60: i2l
      // a61: lxor
      // a62: l2i
      // a63: istore 15
      // a65: iload 15
      // a67: ldc_w -631772608
      // a6a: i2l
      // a6b: ldc_w -1374698269
      // a6e: i2l
      // a6f: lxor
      // a70: l2i
      // a71: invokestatic com/nnpg/aliceclient/access/b/sH.F (II)I
      // a74: istore 15
      // a76: goto 3dc
      // a79: ldc2_w 1770851382
      // a7c: l2i
      // a7d: ldc_w 586609557
      // a80: ixor
      // a81: istore 15
      // a83: iload 15
      // a85: ldc_w 427058861
      // a88: i2l
      // a89: ldc_w 1241286440
      // a8c: i2l
      // a8d: lxor
      // a8e: l2i
      // a8f: invokestatic com/nnpg/aliceclient/access/b/sH.G (II)I
      // a92: istore 15
      // a94: goto 3dc
      // a97: ldc_w -72051689
      // a9a: i2l
      // a9b: ldc_w 1685795240
      // a9e: i2l
      // a9f: lxor
      // aa0: l2i
      // aa1: istore 15
      // aa3: iload 15
      // aa5: ldc2_w -1831433012
      // aa8: l2i
      // aa9: ldc_w 1981518202
      // aac: ixor
      // aad: invokestatic com/nnpg/aliceclient/access/b/sH.H (II)I
      // ab0: istore 15
      // ab2: goto 3dc
      // ab5: ldc_w -135952667
      // ab8: i2l
      // ab9: ldc_w 847009255
      // abc: i2l
      // abd: lxor
      // abe: l2i
      // abf: ldc_w -1708155001
      // ac2: i2l
      // ac3: ldc_w -556251490
      // ac6: i2l
      // ac7: lxor
      // ac8: l2i
      // ac9: invokestatic java/lang/Math.max (II)I
      // acc: ldc_w 336231133
      // acf: i2l
      // ad0: ldc_w 419886219
      // ad3: i2l
      // ad4: lxor
      // ad5: l2i
      // ad6: isub
      // ad7: istore 15
      // ad9: goto 3ac
      // try (175 -> 255): 1262 null
      // try (264 -> 266): 1262 null
   }

   private static byte[] j(hT param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 912953900
      // 003: l2i
      // 004: ldc_w 420477269
      // 007: ixor
      // 008: istore 7
      // 00a: iload 7
      // 00c: ldc_w 1641521014
      // 00f: i2l
      // 010: ldc_w -499780671
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/sH.bG (II)I
      // 019: istore 7
      // 01b: goto 1b8
      // 01e: aload 0
      // 01f: invokevirtual com/nnpg/aliceclient/access/b/hT.b ()I
      // 022: ifne 3c0
      // 025: goto 3e3
      // 028: aload 0
      // 029: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 02c: arraylength
      // 02d: aload 0
      // 02e: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 031: if_icmpeq 411
      // 034: goto 42a
      // 037: new java/io/IOException
      // 03a: dup
      // 03b: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 03e: bipush 12
      // 040: aaload
      // 041: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 044: athrow
      // 045: aload 0
      // 046: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 049: aload 0
      // 04a: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 04d: arraylength
      // 04e: invokestatic java/util/Arrays.copyOf ([BI)[B
      // 051: astore 1
      // 052: aload 1
      // 053: aload 0
      // 054: invokevirtual com/nnpg/aliceclient/access/b/hT.d ()J
      // 057: invokestatic com/nnpg/aliceclient/access/b/rk.k ([BJ)V
      // 05a: aload 1
      // 05b: areturn
      // 05c: aload 0
      // 05d: invokevirtual com/nnpg/aliceclient/access/b/hT.b ()I
      // 060: ldc2_w 1594643371
      // 063: l2i
      // 064: ldc_w 1594643363
      // 067: ixor
      // 068: if_icmpeq 448
      // 06b: goto 464
      // 06e: new java/io/IOException
      // 071: dup
      // 072: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 075: bipush 13
      // 077: aaload
      // 078: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 07b: athrow
      // 07c: new java/util/zip/Inflater
      // 07f: dup
      // 080: bipush 1
      // 081: invokespecial java/util/zip/Inflater.<init> (Z)V
      // 084: astore 1
      // 085: ldc2_w -558410174
      // 088: l2i
      // 089: ldc_w -558426558
      // 08c: ixor
      // 08d: newarray 8
      // 08f: astore 2
      // 090: new java/io/ByteArrayOutputStream
      // 093: dup
      // 094: aload 0
      // 095: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 098: ldc_w -1218063527
      // 09b: i2l
      // 09c: ldc_w -1218325671
      // 09f: i2l
      // 0a0: lxor
      // 0a1: l2i
      // 0a2: invokestatic java/lang/Math.min (II)I
      // 0a5: invokespecial java/io/ByteArrayOutputStream.<init> (I)V
      // 0a8: astore 3
      // 0a9: ldc2_w 823050204
      // 0ac: l2i
      // 0ad: ldc_w 823050204
      // 0b0: ixor
      // 0b1: istore 4
      // 0b3: goto 496
      // 0b6: aload 1
      // 0b7: aload 0
      // 0b8: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 0bb: invokevirtual java/util/zip/Inflater.setInput ([B)V
      // 0be: goto 4b4
      // 0c1: aload 1
      // 0c2: invokevirtual java/util/zip/Inflater.finished ()Z
      // 0c5: ifne 4d4
      // 0c8: goto 4ed
      // 0cb: aload 1
      // 0cc: aload 2
      // 0cd: invokevirtual java/util/zip/Inflater.inflate ([B)I
      // 0d0: istore 5
      // 0d2: iload 4
      // 0d4: iload 5
      // 0d6: invokestatic java/lang/Math.addExact (II)I
      // 0d9: istore 4
      // 0db: iload 4
      // 0dd: aload 0
      // 0de: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 0e1: if_icmpgt 509
      // 0e4: goto 525
      // 0e7: iload 5
      // 0e9: ifne 545
      // 0ec: goto 565
      // 0ef: aload 1
      // 0f0: invokevirtual java/util/zip/Inflater.needsInput ()Z
      // 0f3: ifne 59a
      // 0f6: goto 5bb
      // 0f9: aload 1
      // 0fa: invokevirtual java/util/zip/Inflater.needsDictionary ()Z
      // 0fd: ifeq 5e7
      // 100: goto 603
      // 103: new java/io/IOException
      // 106: dup
      // 107: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 10a: bipush 9
      // 10c: aaload
      // 10d: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 110: athrow
      // 111: aload 3
      // 112: aload 2
      // 113: ldc_w 1204342549
      // 116: i2l
      // 117: ldc_w 1204342549
      // 11a: i2l
      // 11b: lxor
      // 11c: l2i
      // 11d: iload 5
      // 11f: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 122: goto 623
      // 125: aload 1
      // 126: invokevirtual java/util/zip/Inflater.getRemaining ()I
      // 129: ifeq 65c
      // 12c: goto 67c
      // 12f: new java/io/IOException
      // 132: dup
      // 133: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 136: bipush 11
      // 138: aaload
      // 139: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 13c: athrow
      // 13d: aload 1
      // 13e: invokevirtual java/util/zip/Inflater.end ()V
      // 141: aload 2
      // 142: ldc2_w -1220528183
      // 145: l2i
      // 146: ldc_w -1220528183
      // 149: ixor
      // 14a: invokestatic java/util/Arrays.fill ([BB)V
      // 14d: goto 6a2
      // 150: astore 5
      // 152: new java/io/IOException
      // 155: dup
      // 156: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 159: bipush 9
      // 15b: aaload
      // 15c: aload 5
      // 15e: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 161: athrow
      // 162: astore 5
      // 164: new java/io/IOException
      // 167: dup
      // 168: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 16b: bipush 10
      // 16d: aaload
      // 16e: aload 5
      // 170: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 173: athrow
      // 174: astore 6
      // 176: goto 6ce
      // 179: aload 1
      // 17a: invokevirtual java/util/zip/Inflater.end ()V
      // 17d: aload 2
      // 17e: ldc2_w 1382770916
      // 181: l2i
      // 182: ldc_w 1382770916
      // 185: ixor
      // 186: invokestatic java/util/Arrays.fill ([BB)V
      // 189: aload 6
      // 18b: athrow
      // 18c: iload 4
      // 18e: aload 0
      // 18f: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 192: if_icmpeq 6ee
      // 195: goto 72c
      // 198: new java/io/IOException
      // 19b: dup
      // 19c: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 19f: bipush 12
      // 1a1: aaload
      // 1a2: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1a5: athrow
      // 1a6: aload 3
      // 1a7: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 1aa: astore 5
      // 1ac: aload 5
      // 1ae: aload 0
      // 1af: invokevirtual com/nnpg/aliceclient/access/b/hT.d ()J
      // 1b2: invokestatic com/nnpg/aliceclient/access/b/rk.k ([BJ)V
      // 1b5: aload 5
      // 1b7: areturn
      // 1b8: iload 7
      // 1ba: tableswitch -412 636150047 636150054 -387 238 -350 -402 -318 -373 -412 -332
      // 1e8: iload 7
      // 1ea: tableswitch -308 -696358848 -696358839 -82 -187 -197 -308 203 -94 -297 -68 -173 -287
      // 220: iload 7
      // 222: tableswitch -315 451798901 451798906 -307 -287 -297 -273 -315 192
      // 248: iload 7
      // 24a: tableswitch -250 -1482504278 -1482504277 253 -250
      // 260: iload 7
      // 262: tableswitch -256 124655990 124655991 282 -256
      // 278: iload 7
      // 27a: tableswitch -262 663126036 663126037 270 -262
      // 290: iload 7
      // 292: tableswitch -281 -630496995 -630496994 262 -281
      // 2a8: ldc_w -119811311
      // 2ab: i2l
      // 2ac: ldc_w -119811311
      // 2af: i2l
      // 2b0: lxor
      // 2b1: l2i
      // 2b2: newarray 8
      // 2b4: areturn
      // 2b5: nop
      // 2b6: ldc_w 1929942969
      // 2b9: i2l
      // 2ba: ldc_w 1929942971
      // 2bd: i2l
      // 2be: lxor
      // 2bf: l2i
      // 2c0: invokestatic com/nnpg/aliceclient/access/b/dP.c (I)Z
      // 2c3: pop
      // 2c4: ldc_w 560173853
      // 2c7: i2l
      // 2c8: ldc_w 198788964
      // 2cb: i2l
      // 2cc: lxor
      // 2cd: l2i
      // 2ce: istore 7
      // 2d0: iload 7
      // 2d2: ldc2_w -819929527
      // 2d5: l2i
      // 2d6: ldc_w 96788878
      // 2d9: ixor
      // 2da: invokestatic com/nnpg/aliceclient/access/b/sH.bn (II)I
      // 2dd: istore 7
      // 2df: goto 1e8
      // 2e2: nop
      // 2e3: ldc_w 840684093
      // 2e6: i2l
      // 2e7: ldc_w 840684093
      // 2ea: i2l
      // 2eb: lxor
      // 2ec: l2i
      // 2ed: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2f0: ldc_w -179170264
      // 2f3: i2l
      // 2f4: ldc_w 1246893096
      // 2f7: i2l
      // 2f8: lxor
      // 2f9: l2i
      // 2fa: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2fd: ldc2_w 919664213
      // 300: l2i
      // 301: ldc_w 1993406037
      // 304: ixor
      // 305: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 308: ldc_w -1844058454
      // 30b: i2l
      // 30c: ldc_w -1844058454
      // 30f: i2l
      // 310: lxor
      // 311: l2i
      // 312: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 315: invokestatic com/nnpg/aliceclient/access/b/mn.b (FFFF)Z
      // 318: pop
      // 319: ldc_w 269492118
      // 31c: i2l
      // 31d: ldc_w -281909712
      // 320: i2l
      // 321: lxor
      // 322: l2i
      // 323: ldc2_w -69177430
      // 326: l2i
      // 327: ldc_w 315987361
      // 32a: ixor
      // 32b: ixor
      // 32c: ldc_w 1630390286
      // 32f: i2l
      // 330: ldc_w 713697595
      // 333: i2l
      // 334: lxor
      // 335: l2i
      // 336: ixor
      // 337: ldc_w 760294215
      // 33a: i2l
      // 33b: ldc_w -297499865
      // 33e: i2l
      // 33f: lxor
      // 340: l2i
      // 341: isub
      // 342: istore 7
      // 344: goto 220
      // 347: nop
      // 348: ldc2_w 2144131724
      // 34b: l2i
      // 34c: ldc_w -2144131722
      // 34f: ixor
      // 350: ldc_w 1818423506
      // 353: i2l
      // 354: ldc_w -1818423507
      // 357: i2l
      // 358: lxor
      // 359: l2i
      // 35a: invokestatic com/nnpg/aliceclient/access/b/iC.e (II)[I
      // 35d: pop
      // 35e: ldc2_w 1707826310
      // 361: l2i
      // 362: ldc_w 297254854
      // 365: ixor
      // 366: istore 7
      // 368: iload 7
      // 36a: ldc_w -1808372763
      // 36d: i2l
      // 36e: ldc_w -461818371
      // 371: i2l
      // 372: lxor
      // 373: l2i
      // 374: invokestatic com/nnpg/aliceclient/access/b/sH.bo (II)I
      // 377: istore 7
      // 379: goto 248
      // 37c: nop
      // 37d: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 380: pop
      // 381: invokestatic com/nnpg/aliceclient/gui/GuiSettings$Theme.values ()[Lcom/nnpg/aliceclient/gui/GuiSettings$Theme;
      // 384: pop
      // 385: goto 162
      // 388: pop
      // 389: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.serverAttackProgress ()F
      // 38c: pop
      // 38d: ldc2_w -1348410099
      // 390: l2i
      // 391: ldc_w -1348410099
      // 394: ixor
      // 395: newarray 8
      // 397: areturn
      // 398: nop
      // 399: invokestatic com/nnpg/aliceclient/access/b/av.a ()Z
      // 39c: pop
      // 39d: ldc_w 854524495
      // 3a0: i2l
      // 3a1: ldc_w 1208298013
      // 3a4: i2l
      // 3a5: lxor
      // 3a6: l2i
      // 3a7: ldc2_w 1686977390
      // 3aa: l2i
      // 3ab: ldc_w -1167886749
      // 3ae: ixor
      // 3af: isub
      // 3b0: ldc_w -833344134
      // 3b3: i2l
      // 3b4: ldc_w 1893384891
      // 3b7: i2l
      // 3b8: lxor
      // 3b9: l2i
      // 3ba: iadd
      // 3bb: istore 7
      // 3bd: goto 290
      // 3c0: ldc2_w 943891876
      // 3c3: l2i
      // 3c4: ldc_w -2061666587
      // 3c7: ixor
      // 3c8: ldc_w -317743076
      // 3cb: i2l
      // 3cc: ldc_w -317743073
      // 3cf: i2l
      // 3d0: lxor
      // 3d1: l2i
      // 3d2: idiv
      // 3d3: ldc_w -1467568848
      // 3d6: i2l
      // 3d7: ldc_w -1801000880
      // 3da: i2l
      // 3db: lxor
      // 3dc: l2i
      // 3dd: iadd
      // 3de: istore 7
      // 3e0: goto 1b8
      // 3e3: ldc_w -194710320
      // 3e6: i2l
      // 3e7: ldc_w -1157061621
      // 3ea: i2l
      // 3eb: lxor
      // 3ec: l2i
      // 3ed: ldc_w 17229906
      // 3f0: i2l
      // 3f1: ldc_w -1406669531
      // 3f4: i2l
      // 3f5: lxor
      // 3f6: l2i
      // 3f7: imul
      // 3f8: ldc2_w 228702222
      // 3fb: l2i
      // 3fc: ldc_w 1715638881
      // 3ff: ixor
      // 400: iadd
      // 401: ldc_w 1396412168
      // 404: i2l
      // 405: ldc_w 384128750
      // 408: i2l
      // 409: lxor
      // 40a: l2i
      // 40b: iadd
      // 40c: istore 7
      // 40e: goto 1b8
      // 411: ldc_w -785286955
      // 414: i2l
      // 415: ldc_w -1397875414
      // 418: i2l
      // 419: lxor
      // 41a: l2i
      // 41b: istore 7
      // 41d: iload 7
      // 41f: ldc_w -1389988843
      // 422: invokestatic com/nnpg/aliceclient/access/b/sH.bp (II)I
      // 425: istore 7
      // 427: goto 1b8
      // 42a: ldc2_w -305531280
      // 42d: l2i
      // 42e: ldc_w -63593801
      // 431: ixor
      // 432: istore 7
      // 434: iload 7
      // 436: ldc_w -1792324747
      // 439: i2l
      // 43a: ldc_w -719798822
      // 43d: i2l
      // 43e: lxor
      // 43f: l2i
      // 440: invokestatic com/nnpg/aliceclient/access/b/sH.bq (II)I
      // 443: istore 7
      // 445: goto 1b8
      // 448: ldc2_w -1469275885
      // 44b: l2i
      // 44c: ldc_w -168149943
      // 44f: ixor
      // 450: istore 7
      // 452: iload 7
      // 454: ldc2_w -116969602
      // 457: l2i
      // 458: ldc_w 751200620
      // 45b: ixor
      // 45c: invokestatic com/nnpg/aliceclient/access/b/sH.br (II)I
      // 45f: istore 7
      // 461: goto 1b8
      // 464: ldc2_w -305258153
      // 467: l2i
      // 468: ldc_w -1600936209
      // 46b: ixor
      // 46c: ldc_w -449868356
      // 46f: i2l
      // 470: ldc_w 1341343413
      // 473: i2l
      // 474: lxor
      // 475: l2i
      // 476: invokestatic java/lang/Math.max (II)I
      // 479: ldc_w -1368171635
      // 47c: imul
      // 47d: ldc2_w 621908045
      // 480: l2i
      // 481: ldc_w -1006645706
      // 484: ixor
      // 485: imul
      // 486: ldc_w 2093965460
      // 489: i2l
      // 48a: ldc_w 696667722
      // 48d: i2l
      // 48e: lxor
      // 48f: l2i
      // 490: iadd
      // 491: istore 7
      // 493: goto 1b8
      // 496: ldc_w 505183844
      // 499: i2l
      // 49a: ldc_w 669261829
      // 49d: i2l
      // 49e: lxor
      // 49f: l2i
      // 4a0: istore 7
      // 4a2: iload 7
      // 4a4: ldc2_w -704544518
      // 4a7: l2i
      // 4a8: ldc_w -139816576
      // 4ab: ixor
      // 4ac: invokestatic com/nnpg/aliceclient/access/b/sH.bs (II)I
      // 4af: istore 7
      // 4b1: goto 1e8
      // 4b4: ldc_w -897469667
      // 4b7: i2l
      // 4b8: ldc_w -331109166
      // 4bb: i2l
      // 4bc: lxor
      // 4bd: l2i
      // 4be: istore 7
      // 4c0: iload 7
      // 4c2: ldc_w -1612601021
      // 4c5: i2l
      // 4c6: ldc_w 97435733
      // 4c9: i2l
      // 4ca: lxor
      // 4cb: l2i
      // 4cc: invokestatic com/nnpg/aliceclient/access/b/sH.bt (II)I
      // 4cf: istore 7
      // 4d1: goto 1e8
      // 4d4: ldc_w -2144964484
      // 4d7: i2l
      // 4d8: ldc_w 401576370
      // 4db: i2l
      // 4dc: lxor
      // 4dd: l2i
      // 4de: istore 7
      // 4e0: iload 7
      // 4e2: ldc_w -289911024
      // 4e5: invokestatic com/nnpg/aliceclient/access/b/sH.bu (II)I
      // 4e8: istore 7
      // 4ea: goto 1e8
      // 4ed: ldc2_w 1666327606
      // 4f0: l2i
      // 4f1: ldc_w 1357546453
      // 4f4: ixor
      // 4f5: istore 7
      // 4f7: iload 7
      // 4f9: ldc2_w 1544179285
      // 4fc: l2i
      // 4fd: ldc_w 862776043
      // 500: ixor
      // 501: invokestatic com/nnpg/aliceclient/access/b/sH.bv (II)I
      // 504: istore 7
      // 506: goto 1e8
      // 509: ldc2_w 391535194
      // 50c: l2i
      // 50d: ldc_w 830025040
      // 510: ixor
      // 511: istore 7
      // 513: iload 7
      // 515: ldc2_w -1299437228
      // 518: l2i
      // 519: ldc_w 955067786
      // 51c: ixor
      // 51d: invokestatic com/nnpg/aliceclient/access/b/sH.bw (II)I
      // 520: istore 7
      // 522: goto 220
      // 525: ldc_w -1953029099
      // 528: i2l
      // 529: ldc_w 52871798
      // 52c: i2l
      // 52d: lxor
      // 52e: l2i
      // 52f: istore 7
      // 531: iload 7
      // 533: ldc_w 1762849776
      // 536: i2l
      // 537: ldc_w -679934797
      // 53a: i2l
      // 53b: lxor
      // 53c: l2i
      // 53d: invokestatic com/nnpg/aliceclient/access/b/sH.bx (II)I
      // 540: istore 7
      // 542: goto 220
      // 545: ldc_w -2101570307
      // 548: i2l
      // 549: ldc_w 1104348082
      // 54c: i2l
      // 54d: lxor
      // 54e: l2i
      // 54f: istore 7
      // 551: iload 7
      // 553: ldc_w -1391190196
      // 556: i2l
      // 557: ldc_w 1077218431
      // 55a: i2l
      // 55b: lxor
      // 55c: l2i
      // 55d: invokestatic com/nnpg/aliceclient/access/b/sH.by (II)I
      // 560: istore 7
      // 562: goto 220
      // 565: ldc2_w 956729253
      // 568: l2i
      // 569: ldc_w 1953513695
      // 56c: ixor
      // 56d: ldc2_w 724484044
      // 570: l2i
      // 571: ldc_w -2023644069
      // 574: ixor
      // 575: imul
      // 576: ldc_w 58341759
      // 579: i2l
      // 57a: ldc_w 477047157
      // 57d: i2l
      // 57e: lxor
      // 57f: l2i
      // 580: isub
      // 581: ldc_w -1968371948
      // 584: i2l
      // 585: ldc_w 257077847
      // 588: i2l
      // 589: lxor
      // 58a: l2i
      // 58b: ixor
      // 58c: ldc2_w -1390353123
      // 58f: l2i
      // 590: ldc_w -1382497849
      // 593: ixor
      // 594: ixor
      // 595: istore 7
      // 597: goto 220
      // 59a: ldc_w -1204283795
      // 59d: i2l
      // 59e: ldc_w -1642634905
      // 5a1: i2l
      // 5a2: lxor
      // 5a3: l2i
      // 5a4: ldc2_w -1465719331
      // 5a7: l2i
      // 5a8: ldc_w -1465719341
      // 5ab: ixor
      // 5ac: idiv
      // 5ad: ldc2_w 109813817
      // 5b0: l2i
      // 5b1: ldc_w -515377185
      // 5b4: ixor
      // 5b5: isub
      // 5b6: istore 7
      // 5b8: goto 220
      // 5bb: ldc2_w -1283585333
      // 5be: l2i
      // 5bf: ldc_w -287519969
      // 5c2: ixor
      // 5c3: ldc2_w 1743407559
      // 5c6: l2i
      // 5c7: ldc_w -216141145
      // 5ca: ixor
      // 5cb: ixor
      // 5cc: ldc_w -1198344737
      // 5cf: i2l
      // 5d0: ldc_w -1348838030
      // 5d3: i2l
      // 5d4: lxor
      // 5d5: l2i
      // 5d6: imul
      // 5d7: ldc_w -1815530549
      // 5da: i2l
      // 5db: ldc_w 10479640
      // 5de: i2l
      // 5df: lxor
      // 5e0: l2i
      // 5e1: iadd
      // 5e2: istore 7
      // 5e4: goto 220
      // 5e7: ldc2_w 696997544
      // 5ea: l2i
      // 5eb: ldc_w -354106905
      // 5ee: ixor
      // 5ef: istore 7
      // 5f1: iload 7
      // 5f3: ldc2_w 1368974265
      // 5f6: l2i
      // 5f7: ldc_w -28030202
      // 5fa: ixor
      // 5fb: invokestatic com/nnpg/aliceclient/access/b/sH.bz (II)I
      // 5fe: istore 7
      // 600: goto 220
      // 603: ldc_w 2051597213
      // 606: i2l
      // 607: ldc_w 1550292119
      // 60a: i2l
      // 60b: lxor
      // 60c: l2i
      // 60d: istore 7
      // 60f: iload 7
      // 611: ldc_w -1557258918
      // 614: i2l
      // 615: ldc_w 2084908601
      // 618: i2l
      // 619: lxor
      // 61a: l2i
      // 61b: invokestatic com/nnpg/aliceclient/access/b/sH.bA (II)I
      // 61e: istore 7
      // 620: goto 220
      // 623: ldc_w -1285766540
      // 626: i2l
      // 627: ldc_w -1784750661
      // 62a: i2l
      // 62b: lxor
      // 62c: l2i
      // 62d: ldc2_w -2117740668
      // 630: l2i
      // 631: ldc_w -2128980075
      // 634: ixor
      // 635: imul
      // 636: ldc2_w 899545837
      // 639: l2i
      // 63a: ldc_w -764284054
      // 63d: ixor
      // 63e: isub
      // 63f: ldc_w 1403645770
      // 642: i2l
      // 643: ldc_w 1867274344
      // 646: i2l
      // 647: lxor
      // 648: l2i
      // 649: invokestatic java/lang/Math.max (II)I
      // 64c: ldc_w 594092937
      // 64f: i2l
      // 650: ldc_w 1160050311
      // 653: i2l
      // 654: lxor
      // 655: l2i
      // 656: iadd
      // 657: istore 7
      // 659: goto 1e8
      // 65c: ldc_w 160857235
      // 65f: i2l
      // 660: ldc_w -1889840864
      // 663: i2l
      // 664: lxor
      // 665: l2i
      // 666: istore 7
      // 668: iload 7
      // 66a: ldc_w -1331515163
      // 66d: i2l
      // 66e: ldc_w 252176429
      // 671: i2l
      // 672: lxor
      // 673: l2i
      // 674: invokestatic com/nnpg/aliceclient/access/b/sH.bB (II)I
      // 677: istore 7
      // 679: goto 1e8
      // 67c: ldc_w -93671861
      // 67f: i2l
      // 680: ldc_w 339933244
      // 683: i2l
      // 684: lxor
      // 685: l2i
      // 686: ldc_w -456044100
      // 689: i2l
      // 68a: ldc_w 1398053323
      // 68d: i2l
      // 68e: lxor
      // 68f: l2i
      // 690: iadd
      // 691: bipush 11
      // 693: idiv
      // 694: ldc2_w 505350416
      // 697: l2i
      // 698: ldc_w -1062507423
      // 69b: ixor
      // 69c: iadd
      // 69d: istore 7
      // 69f: goto 1e8
      // 6a2: ldc_w 954939585
      // 6a5: i2l
      // 6a6: ldc_w 321769368
      // 6a9: i2l
      // 6aa: lxor
      // 6ab: l2i
      // 6ac: ldc2_w 1266656796
      // 6af: l2i
      // 6b0: ldc_w -1506149980
      // 6b3: ixor
      // 6b4: ixor
      // 6b5: ldc2_w -1710147
      // 6b8: l2i
      // 6b9: ldc_w -1321166657
      // 6bc: ixor
      // 6bd: isub
      // 6be: ldc_w -461295501
      // 6c1: i2l
      // 6c2: ldc_w 1172173289
      // 6c5: i2l
      // 6c6: lxor
      // 6c7: l2i
      // 6c8: isub
      // 6c9: istore 7
      // 6cb: goto 1e8
      // 6ce: ldc_w 858024930
      // 6d1: i2l
      // 6d2: ldc_w -822981498
      // 6d5: i2l
      // 6d6: lxor
      // 6d7: l2i
      // 6d8: istore 7
      // 6da: iload 7
      // 6dc: ldc_w 1103885241
      // 6df: i2l
      // 6e0: ldc_w -649309756
      // 6e3: i2l
      // 6e4: lxor
      // 6e5: l2i
      // 6e6: invokestatic com/nnpg/aliceclient/access/b/sH.bC (II)I
      // 6e9: istore 7
      // 6eb: goto 290
      // 6ee: ldc2_w 1901184014
      // 6f1: l2i
      // 6f2: ldc_w 947380592
      // 6f5: ixor
      // 6f6: ldc_w -820739731
      // 6f9: i2l
      // 6fa: ldc_w 463068998
      // 6fd: i2l
      // 6fe: lxor
      // 6ff: l2i
      // 700: imul
      // 701: ldc_w -904846099
      // 704: i2l
      // 705: ldc_w 590761064
      // 708: i2l
      // 709: lxor
      // 70a: l2i
      // 70b: isub
      // 70c: ldc2_w -584681257
      // 70f: l2i
      // 710: ldc_w -1116598016
      // 713: ixor
      // 714: imul
      // 715: ldc2_w 631363940
      // 718: l2i
      // 719: ldc_w -421185456
      // 71c: ixor
      // 71d: iadd
      // 71e: ldc2_w -1376843205
      // 721: l2i
      // 722: ldc_w 298089403
      // 725: ixor
      // 726: isub
      // 727: istore 7
      // 729: goto 1e8
      // 72c: ldc_w -793779068
      // 72f: i2l
      // 730: ldc_w 1367004412
      // 733: i2l
      // 734: lxor
      // 735: l2i
      // 736: istore 7
      // 738: iload 7
      // 73a: ldc_w -259558984
      // 73d: i2l
      // 73e: ldc_w 219573281
      // 741: i2l
      // 742: lxor
      // 743: l2i
      // 744: invokestatic com/nnpg/aliceclient/access/b/sH.bD (II)I
      // 747: istore 7
      // 749: goto 1e8
      // 74c: ldc_w -1378380982
      // 74f: istore 7
      // 751: iload 7
      // 753: ldc_w -2031875958
      // 756: i2l
      // 757: ldc_w 1814255380
      // 75a: i2l
      // 75b: lxor
      // 75c: l2i
      // 75d: invokestatic com/nnpg/aliceclient/access/b/sH.bE (II)I
      // 760: istore 7
      // 762: goto 248
      // 765: ldc_w -490518631
      // 768: ldc_w 1036216552
      // 76b: i2l
      // 76c: ldc_w 467911996
      // 76f: i2l
      // 770: lxor
      // 771: l2i
      // 772: ixor
      // 773: ldc2_w 333880173
      // 776: l2i
      // 777: ldc_w -1366078533
      // 77a: ixor
      // 77b: isub
      // 77c: istore 7
      // 77e: goto 260
      // 781: ldc2_w 276101057
      // 784: l2i
      // 785: ldc_w -1147939722
      // 788: ixor
      // 789: istore 7
      // 78b: iload 7
      // 78d: ldc_w 944459280
      // 790: i2l
      // 791: ldc_w -1681764469
      // 794: i2l
      // 795: lxor
      // 796: l2i
      // 797: invokestatic com/nnpg/aliceclient/access/b/sH.bF (II)I
      // 79a: istore 7
      // 79c: goto 278
      // try (91 -> 153): 867 java/util/zip/DataFormatException
      // try (91 -> 153): 879 java/lang/ArithmeticException
      // try (91 -> 153): 894 null
      // try (162 -> 182): 894 null
   }

   private static void k(byte[] var0, long var1) throws IOException {
      int var4 = 213158740 / (6) * (-828391885)
         ^ -1554840411;

      var4 = switch (var4) {
         case -1638845300 -> throw null;
         default -> {
            CRC32 var3 = new CRC32();
            var3.update(var0);
            if (var3.getValue() != var1) {
               yield (1235468696) + (544363379) - (444894615);
            } else {
               var4 = 2076874135;
               yield sH.bm(var4, -2059123662);
            }
         }
      };

      while (true) {
         switch (var4) {
            case 1334937458:
               fh.n(2);
               var4 = 435707659;
               var4 = sH.bl(var4, -542060435);
               break;
            case 1334937459:
               return;
            case 1334937460:
            default:
               throw new IOException("Signed payload entry checksum mismatch");
         }
      }
   }

   private static boolean l(String var0) {
      int var3 = 476170823;
      var3 = sH.bY(var3, 147004950);

      while (true) {
         switch (var3) {
            case 1650329785:
               throw null;
            case 1650329786:
               int var1 = 0;
               var3 = (2060925332) + (-2102179014) - 482354446;

               label78:
               while (true) {
                  char var2;
                  switch (var3) {
                     case -523608131:
                        return (boolean)((int)164587256L ^ true);
                     case -523608130:
                        eM.a();
                        uw.e(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1120403456),
                           Float.intBitsToFloat(-1090519040),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1056964608)
                        );
                        var3 = 1393109411;
                        var3 = sH.bP(var3, -325699872);
                        continue;
                     case -523608129:
                        var2 = var0.charAt(var1);
                        if (var2 >= 65) {
                           var3 = 263845446;
                           var3 = sH.bS(var3, -1653335802);
                        } else {
                           var3 = Math.max(
                                    Math.max(-1144408394, 1866111518) ^ 1743207011,
                                    -439618110
                                 )
                                 * -927222663
                              ^ 835172898;
                        }
                        break;
                     case -523608128:
                     default:
                        if (var1 < var0.length()) {
                           var3 = Math.max(651198915, -941813266) ^ -971317636;
                        } else {
                           var3 = Math.max(
                                 Math.max(
                                    Math.max(Math.max(2067156586, -497611328), 1607587238),
                                    1390756707
                                 ),
                                 1766240867
                              )
                              ^ -1677979177;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var3) {
                        case -652212941:
                        default:
                           if (var2 > 90) {
                              var3 = -1144408394;
                              var3 = sH.bT(var3, 924546155);
                           } else {
                              var3 = Math.max(-1036457282 / 7, -1322111429)
                                 + -504147607;
                           }
                           break;
                        case -652212940:
                           if (var2 > 122) {
                              var3 = -1907303279;
                              var3 = sH.bV(var3, -54611582);
                           } else {
                              var3 = -1036457282;
                              var3 = sH.bU(var3, -277320331);
                           }
                           break;
                        case -652212939:
                           if (var2 != 45) {
                              var3 = Math.max(1514869884, 1483295016) + (2127884474);
                           } else {
                              var3 = Math.max(-1036457282 / 7, -1322111429)
                                 + -504147607;
                           }
                           break;
                        case -652212938:
                           return (boolean)((int)-1134831459L ^ true);
                        case -652212937:
                           if (var2 >= (97)) {
                              var3 = ((-1656110469) + (-1763862252) ^ -826655145)
                                 + -561864868;
                           } else {
                              var3 = (-500177487 - (-161440502))
                                    / (12)
                                 ^ 661734198;
                           }
                           break;
                        case -652212936:
                           if (var2 >= (48)) {
                              var3 = Math.max(2078872967, -289964793) - (-1563881394);
                           } else {
                              var3 = (-392269636) * 757597907 ^ -1011132472;
                           }
                           break;
                        case -652212935:
                           if (var2 > (57)) {
                              var3 = -392269636;
                              var3 = sH.bW(var3, -1528930513);
                           } else {
                              var3 = Math.max((-1036457282) / 7, -1322111429)
                                 + (-504147607);
                           }
                           break;
                        case -652212934:
                           aG.i(
                              Double.longBitsToDouble(Long.parseUnsignedLong("9fjkb9g3gsi25", 32) ^ 6332777184688490565L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("afraj972admg", 32) ^ 4237722985347495632L),
                              2,
                              2
                           );
                           return (boolean)((int)-927362924L ^ true);
                        case -652212933:
                           var1++;
                           var3 = 2060925332 + (-2102179014) - 482354446;
                           continue label78;
                        case -652212932:
                           if (var2 != 95) {
                              var3 = Math.max(
                                    Math.max(43268221, 1670081061) - (-634483899),
                                    -861125937
                                 )
                                 + (208912998);
                           } else {
                              var3 = -1036457282;
                              var3 = sH.bX(var3, -1795505625);
                           }
                     }
                  }
               }
            case 1650329787:
               if (var0.length() != 32) {
                  var3 = ((-895101461) + 1100139918) * 74638599
                     - -1087821005
                     - (-674791537)
                     + (1235549743);
               } else {
                  var3 = (-692891976 - (1109449772) - 863348783)
                        * (918218685)
                     ^ 808671507;
               }
               break;
            case 1650329788:
               return (boolean)(0);
            case 1650329789:
            default:
               if (var0 != null) {
                  var3 = 2073909122;
                  var3 = sH.bR(var3, 410735976);
               } else {
                  var3 = -895101461;
                  var3 = sH.bQ(var3, -2040431376);
               }
         }
      }
   }

   private static int m(byte[] var0, byte[] var1, int var2) {
      int var6 = -1165823535;
      var6 = sH.aC(var6, 1906740889);

      while (true) {
         switch (var6) {
            case 246159354:
               throw null;
            case 246159355:
               if (var1.length > var0.length) {
                  var6 = -1990236807;
                  var6 = sH.aw(var6, -285543616);
               } else {
                  var6 = Math.max(
                        115220978 / (7) / 16 - (-1735758251),
                        642347856
                     )
                     + -1490627653;
               }
               break;
            case 246159356:
               int var3 = Math.max(0, var2);
               var6 = (
                     1454861076 + 2115203336 - (-859434101)
                        ^ 1822791336
                        ^ 1023937292
                  )
                  - -1672923588;

               label59:
               while (true) {
                  switch (var6) {
                     case -1117774088:
                        int var4 = 1;
                        int var5 = 0;
                        var6 = 203106090;
                        var6 = sH.ay(var6, -1796302756);

                        while (true) {
                           switch (var6) {
                              case 1463248468:
                                 var3++;
                                 var6 = (
                                       1454861076 + (2115203336) - -859434101
                                          ^ 1822791336
                                          ^ 1023937292
                                    )
                                    - (-1672923588);
                                 continue label59;
                              case 1463248469:
                                 var5++;
                                 var6 = 203106090;
                                 var6 = sH.aA(var6, -635380822);
                                 break;
                              case 1463248470:
                                 return var3;
                              case 1463248471:
                                 return 1;
                              case 1463248472:
                                 var4 = 0;
                                 var6 = Math.max(
                                          Math.max(1703946424, -1923968965) - 1562664733,
                                          -440755224
                                       )
                                       * (-977517455)
                                    + -1455276816;
                                 break;
                              case 1463248473:
                                 if (var0[var3 + var5] != var1[var5]) {
                                    var6 = -2136847878;
                                    var6 = sH.az(var6, 1608699707);
                                 } else {
                                    var6 = Math.max((1056800193) / (3), 2112378968)
                                          * (1543158013)
                                       ^ -1422268243;
                                 }
                                 break;
                              case 1463248474:
                              default:
                                 if (var5 < var1.length) {
                                    var6 = (334415251) - (-313184280) - (-815648942);
                                 } else {
                                    var6 = Math.max(
                                             Math.max(1703946424, -1923968965) - (1562664733),
                                             -440755224
                                          )
                                          * (-977517455)
                                       + (-1455276816);
                                 }
                                 break;
                              case 1463248475:
                                 if (var4 != 0) {
                                    var6 = -1665669143 - 1166049683;
                                 } else {
                                    var6 = 1844759303;
                                    var6 = sH.aB(var6, 1565086555);
                                 }
                           }
                        }
                     case -1117774087:
                     default:
                        if (var3 <= var0.length - var1.length) {
                           var6 = 1214377529;
                           var6 = sH.ax(var6, 238424583);
                        } else {
                           var6 = (Math.max(-1766336558, 1881187861) ^ 1126291126)
                                 / (5)
                                 / (5)
                              + (-1152003384);
                        }
                        break;
                     case -1117774086:
                        bt.d(-4);
                        ai.l(8, 100, (boolean)((int)-86462690L ^ true));
                     case -1117774089:
                        return -1;
                  }
               }
            case 246159357:
               return -1;
            case 246159358:
            default:
               if (var1.length != 0) {
                  var6 = (-40704361) * (1850606249) - (-1591914572);
               } else {
                  var6 = (-1990236807 + -1516992958) / 2
                     - (-920306918)
                     + -1068016326;
               }
         }
      }
   }

   public void n() throws IOException {
      int var1 = (
            Math.max(-889700216 - -73047496, -999184508) - -692364690
               ^ 1198207350
         )
         + -1084180134;

      while (true) {
         switch (var1) {
            case 2136828909:
               this.q = (boolean)(1);
               return;
            case 2136828910:
            default:
               if (this.s) {
                  var1 = 1167700894;
                  var1 = sH.cx(var1, -1940571015);
               } else {
                  var1 = (
                           Math.max(408711813, 17328853) - -988842120
                              ^ -1194761274
                        )
                        * 723010621
                     ^ 2016296882;
               }
               break;
            case 2136828911:
               pq.q(
                  Double.longBitsToDouble(Long.parseUnsignedLong("euqj1kinabc9f", 32) ^ 5803558429752930607L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cnoknc59qsoln", 32) ^ -3755272695002013001L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cemq9f0qg5nuo", 32) ^ -528247750651617320L)
               );
               nu.q(
                  2,
                  100,
                  10,
                  1,
                  Float.intBitsToFloat(1065353216)
               );
               var1 = -703491186;
               var1 = sH.cw(var1, -1781061737);
               break;
            case 2136828912:
               throw new IOException("Signed payload shard is revoked");
         }
      }
   }

   public boolean o() {
      return this.q;
   }

   public void p() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -1347291479
      // 003: l2i
      // 004: ldc_w -1253743528
      // 007: ixor
      // 008: ldc_w -1830278369
      // 00b: i2l
      // 00c: ldc_w -197897185
      // 00f: i2l
      // 010: lxor
      // 011: l2i
      // 012: ixor
      // 013: ldc_w 98134794
      // 016: i2l
      // 017: ldc_w -1617880787
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: imul
      // 01e: ldc2_w 1801671290
      // 021: l2i
      // 022: ldc_w 642491101
      // 025: ixor
      // 026: iadd
      // 027: ldc_w 1626273816
      // 02a: ixor
      // 02b: ldc2_w -979232560
      // 02e: l2i
      // 02f: ldc_w 2077152260
      // 032: ixor
      // 033: ixor
      // 034: istore 4
      // 036: goto 105
      // 039: aload 0
      // 03a: aload 0
      // 03b: getfield com/nnpg/aliceclient/access/b/rk.f Ljava/lang/String;
      // 03e: invokevirtual com/nnpg/aliceclient/access/b/rk.loadClass (Ljava/lang/String;)Ljava/lang/Class;
      // 041: astore 1
      // 042: aload 1
      // 043: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 046: aload 0
      // 047: if_acmpeq 2c1
      // 04a: goto 2f8
      // 04d: new java/io/IOException
      // 050: dup
      // 051: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 054: bipush 56
      // 056: aaload
      // 057: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 05a: athrow
      // 05b: aload 0
      // 05c: invokevirtual com/nnpg/aliceclient/access/b/rk.q ()V
      // 05f: aload 0
      // 060: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 063: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 066: aload 1
      // 067: ldc_w com/nnpg/aliceclient/access/payload/PayloadEntrypoint
      // 06a: invokevirtual java/lang/Class.asSubclass (Ljava/lang/Class;)Ljava/lang/Class;
      // 06d: ldc2_w -393257942
      // 070: l2i
      // 071: ldc_w -393257942
      // 074: ixor
      // 075: anewarray 3154
      // 078: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 07b: ldc2_w 53549499
      // 07e: l2i
      // 07f: ldc_w 53549499
      // 082: ixor
      // 083: anewarray 3178
      // 086: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 089: checkcast com/nnpg/aliceclient/access/payload/PayloadEntrypoint
      // 08c: astore 2
      // 08d: aload 2
      // 08e: aload 0
      // 08f: invokeinterface com/nnpg/aliceclient/access/payload/PayloadEntrypoint.prepare (Lcom/nnpg/aliceclient/access/payload/PayloadRuntimeHost;)V 2
      // 094: aload 0
      // 095: getfield com/nnpg/aliceclient/access/b/rk.r Ljava/util/concurrent/atomic/AtomicBoolean;
      // 098: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 09b: ifeq 316
      // 09e: goto 34b
      // 0a1: new java/io/IOException
      // 0a4: dup
      // 0a5: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0a8: bipush 52
      // 0aa: aaload
      // 0ab: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: aload 2
      // 0b1: putfield com/nnpg/aliceclient/access/b/rk.t Lcom/nnpg/aliceclient/access/payload/PayloadEntrypoint;
      // 0b4: goto 370
      // 0b7: aload 0
      // 0b8: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0bb: bipush 55
      // 0bd: aaload
      // 0be: bipush 32
      // 0c0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0c3: ldc2_w -100621151812727392
      // 0c6: lxor
      // 0c7: putfield com/nnpg/aliceclient/access/b/rk.m J
      // 0ca: aload 0
      // 0cb: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 0ce: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 0d1: goto 3a9
      // 0d4: astore 1
      // 0d5: new java/io/IOException
      // 0d8: dup
      // 0d9: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0dc: bipush 57
      // 0de: aaload
      // 0df: aload 1
      // 0e0: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0e3: athrow
      // 0e4: astore 3
      // 0e5: goto 3c7
      // 0e8: aload 0
      // 0e9: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0ec: bipush 50
      // 0ee: aaload
      // 0ef: bipush 32
      // 0f1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0f4: ldc2_w 2038119998972099135
      // 0f7: lxor
      // 0f8: putfield com/nnpg/aliceclient/access/b/rk.m J
      // 0fb: aload 0
      // 0fc: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 0ff: invokestatic com/nnpg/aliceclient/access/b/rk.z (Ljava/util/Map;)V
      // 102: aload 3
      // 103: athrow
      // 104: return
      // 105: iload 4
      // 107: tableswitch -206 -1985956206 -1985956205 -206 137
      // 11c: iload 4
      // 11e: tableswitch -209 1362619500 1362619502 257 -195 -209
      // 138: iload 4
      // 13a: tableswitch -153 -121046916 -121046912 -54 -153 -131 244 -139
      // 15c: iload 4
      // 15e: tableswitch -138 1002374738 1002374740 -122 300 -138
      // 178: iload 4
      // 17a: tableswitch -146 724963681 724963682 319 -146
      // 190: ldc2_w 2086572807
      // 193: l2i
      // 194: ldc_w -2086572805
      // 197: ixor
      // 198: ldc_w 229139381
      // 19b: i2l
      // 19c: ldc_w 229139409
      // 19f: i2l
      // 1a0: lxor
      // 1a1: l2i
      // 1a2: ldc_w -1699900846
      // 1a5: i2l
      // 1a6: ldc_w 1699900845
      // 1a9: i2l
      // 1aa: lxor
      // 1ab: l2i
      // 1ac: ldc_w 1512368698
      // 1af: i2l
      // 1b0: ldc_w 1512368698
      // 1b3: i2l
      // 1b4: lxor
      // 1b5: l2i
      // 1b6: ldc2_w 947701177
      // 1b9: l2i
      // 1ba: ldc_w 947701179
      // 1bd: ixor
      // 1be: ldc2_w 561172945
      // 1c1: l2i
      // 1c2: ldc_w 519229905
      // 1c5: ixor
      // 1c6: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1c9: ldc_w 388328894
      // 1cc: i2l
      // 1cd: ldc_w -1473942082
      // 1d0: i2l
      // 1d1: lxor
      // 1d2: l2i
      // 1d3: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1d6: invokestatic com/nnpg/aliceclient/access/b/uL.c (IIIIIFF)[I
      // 1d9: pop
      // 1da: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1dd: bipush 54
      // 1df: aaload
      // 1e0: bipush 32
      // 1e2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1e5: ldc2_w -4374365056935503045
      // 1e8: lxor
      // 1e9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ec: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1ef: bipush 60
      // 1f1: aaload
      // 1f2: bipush 32
      // 1f4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1f7: ldc2_w 3637979051907425637
      // 1fa: lxor
      // 1fb: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1fe: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 201: bipush 59
      // 203: aaload
      // 204: bipush 32
      // 206: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 209: ldc2_w 8537524113571125248
      // 20c: lxor
      // 20d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 210: ldc_w -994889085
      // 213: i2l
      // 214: ldc_w -994889088
      // 217: i2l
      // 218: lxor
      // 219: l2i
      // 21a: invokestatic com/nnpg/aliceclient/access/b/iB.c (DDDI)Ljava/lang/Double;
      // 21d: pop
      // 21e: return
      // 21f: ldc_w -2023908957
      // 222: i2l
      // 223: ldc_w -2023908789
      // 226: i2l
      // 227: lxor
      // 228: l2i
      // 229: invokestatic com/nnpg/aliceclient/access/b/as.f (I)Z
      // 22c: pop
      // 22d: return
      // 22e: nop
      // 22f: invokestatic com/nnpg/aliceclient/modules/autobuild/FluidWork.preferIce ()Z
      // 232: pop
      // 233: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 236: bipush 58
      // 238: aaload
      // 239: bipush 32
      // 23b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23e: ldc2_w 1662816081591805432
      // 241: lxor
      // 242: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 245: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 248: bipush 51
      // 24a: aaload
      // 24b: bipush 32
      // 24d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 250: ldc2_w 3325923448023048018
      // 253: lxor
      // 254: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 257: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 25a: bipush 53
      // 25c: aaload
      // 25d: bipush 32
      // 25f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 262: ldc2_w -3281512331756961466
      // 265: lxor
      // 266: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 269: ldc2_w -1211468095
      // 26c: l2i
      // 26d: ldc_w 1211468094
      // 270: ixor
      // 271: ldc2_w 1819849918
      // 274: l2i
      // 275: ldc_w 1819849908
      // 278: ixor
      // 279: ldc_w 2132113891
      // 27c: i2l
      // 27d: ldc_w -2132113892
      // 280: i2l
      // 281: lxor
      // 282: l2i
      // 283: invokestatic com/nnpg/aliceclient/access/b/py.z (DDDIII)Z
      // 286: pop
      // 287: goto 0b7
      // 28a: nop
      // 28b: invokestatic com/nnpg/aliceclient/access/b/qD.values ()[Lcom/nnpg/aliceclient/access/b/qD;
      // 28e: pop
      // 28f: ldc2_w -1427094355
      // 292: l2i
      // 293: ldc_w 927042541
      // 296: ixor
      // 297: ldc2_w -25365694
      // 29a: l2i
      // 29b: ldc_w 50562383
      // 29e: ixor
      // 29f: ixor
      // 2a0: ldc2_w -1523718439
      // 2a3: l2i
      // 2a4: ldc_w 284591846
      // 2a7: ixor
      // 2a8: imul
      // 2a9: ldc_w 660242741
      // 2ac: i2l
      // 2ad: ldc_w 1438211415
      // 2b0: i2l
      // 2b1: lxor
      // 2b2: l2i
      // 2b3: iadd
      // 2b4: istore 4
      // 2b6: goto 15c
      // 2b9: nop
      // 2ba: invokestatic com/nnpg/aliceclient/access/b/vR.a ()Z
      // 2bd: pop
      // 2be: goto 0e8
      // 2c1: ldc_w -617039609
      // 2c4: i2l
      // 2c5: ldc_w 1210191902
      // 2c8: i2l
      // 2c9: lxor
      // 2ca: l2i
      // 2cb: ldc_w -1725877464
      // 2ce: i2l
      // 2cf: ldc_w 1056105633
      // 2d2: i2l
      // 2d3: lxor
      // 2d4: l2i
      // 2d5: isub
      // 2d6: ldc_w -1021824169
      // 2d9: i2l
      // 2da: ldc_w -734140083
      // 2dd: i2l
      // 2de: lxor
      // 2df: l2i
      // 2e0: ixor
      // 2e1: ldc2_w -1718644070
      // 2e4: l2i
      // 2e5: ldc_w -1718644076
      // 2e8: ixor
      // 2e9: idiv
      // 2ea: ldc2_w 519337896
      // 2ed: l2i
      // 2ee: ldc_w -1333889713
      // 2f1: ixor
      // 2f2: ixor
      // 2f3: istore 4
      // 2f5: goto 11c
      // 2f8: ldc_w 686861614
      // 2fb: i2l
      // 2fc: ldc_w -146778220
      // 2ff: i2l
      // 300: lxor
      // 301: l2i
      // 302: istore 4
      // 304: iload 4
      // 306: ldc2_w 157319847
      // 309: l2i
      // 30a: ldc_w -1482484237
      // 30d: ixor
      // 30e: invokestatic com/nnpg/aliceclient/access/b/sH.W (II)I
      // 311: istore 4
      // 313: goto 11c
      // 316: ldc2_w 848421654
      // 319: l2i
      // 31a: ldc_w 201843818
      // 31d: ixor
      // 31e: ldc2_w 633258209
      // 321: l2i
      // 322: ldc_w 633258215
      // 325: ixor
      // 326: idiv
      // 327: ldc2_w -944910110
      // 32a: l2i
      // 32b: ldc_w -1816505801
      // 32e: ixor
      // 32f: invokestatic java/lang/Math.max (II)I
      // 332: ldc2_w -793281987
      // 335: l2i
      // 336: ldc_w 1909232058
      // 339: ixor
      // 33a: isub
      // 33b: ldc_w -1976555550
      // 33e: i2l
      // 33f: ldc_w -870496560
      // 342: i2l
      // 343: lxor
      // 344: l2i
      // 345: iadd
      // 346: istore 4
      // 348: goto 138
      // 34b: ldc_w -2126738992
      // 34e: i2l
      // 34f: ldc_w 973007760
      // 352: i2l
      // 353: lxor
      // 354: l2i
      // 355: ldc_w 1839120079
      // 358: i2l
      // 359: ldc_w 705742126
      // 35c: i2l
      // 35d: lxor
      // 35e: l2i
      // 35f: imul
      // 360: ldc_w 1691780661
      // 363: i2l
      // 364: ldc_w 1779607542
      // 367: i2l
      // 368: lxor
      // 369: l2i
      // 36a: isub
      // 36b: istore 4
      // 36d: goto 138
      // 370: ldc2_w -1664391974
      // 373: l2i
      // 374: ldc_w -692568271
      // 377: ixor
      // 378: ldc_w 614357920
      // 37b: i2l
      // 37c: ldc_w 1023615427
      // 37f: i2l
      // 380: lxor
      // 381: l2i
      // 382: imul
      // 383: ldc2_w -115931432
      // 386: l2i
      // 387: ldc_w -461290111
      // 38a: ixor
      // 38b: isub
      // 38c: ldc_w -1567077883
      // 38f: i2l
      // 390: ldc_w 1171679037
      // 393: i2l
      // 394: lxor
      // 395: l2i
      // 396: invokestatic java/lang/Math.max (II)I
      // 399: ldc_w 1237508572
      // 39c: i2l
      // 39d: ldc_w 1241079594
      // 3a0: i2l
      // 3a1: lxor
      // 3a2: l2i
      // 3a3: ixor
      // 3a4: istore 4
      // 3a6: goto 138
      // 3a9: ldc2_w -1672599024
      // 3ac: l2i
      // 3ad: ldc_w -589437009
      // 3b0: ixor
      // 3b1: istore 4
      // 3b3: iload 4
      // 3b5: ldc_w 471890028
      // 3b8: i2l
      // 3b9: ldc_w -142595239
      // 3bc: i2l
      // 3bd: lxor
      // 3be: l2i
      // 3bf: invokestatic com/nnpg/aliceclient/access/b/sH.X (II)I
      // 3c2: istore 4
      // 3c4: goto 138
      // 3c7: ldc2_w -683698211
      // 3ca: l2i
      // 3cb: ldc_w 2032778143
      // 3ce: ixor
      // 3cf: ldc2_w -979047818
      // 3d2: l2i
      // 3d3: ldc_w -979047823
      // 3d6: ixor
      // 3d7: idiv
      // 3d8: ldc2_w -1052404071
      // 3db: l2i
      // 3dc: ldc_w -486769747
      // 3df: ixor
      // 3e0: invokestatic java/lang/Math.max (II)I
      // 3e3: ldc2_w 1411810556
      // 3e6: l2i
      // 3e7: ldc_w -1398448338
      // 3ea: ixor
      // 3eb: isub
      // 3ec: istore 4
      // 3ee: goto 178
      // 3f1: ldc_w 630918788
      // 3f4: i2l
      // 3f5: ldc_w -1754615924
      // 3f8: i2l
      // 3f9: lxor
      // 3fa: l2i
      // 3fb: ldc2_w 1706875052
      // 3fe: l2i
      // 3ff: ldc_w 512491763
      // 402: ixor
      // 403: imul
      // 404: ldc_w -60537909
      // 407: i2l
      // 408: ldc_w -1764572057
      // 40b: i2l
      // 40c: lxor
      // 40d: l2i
      // 40e: ixor
      // 40f: istore 4
      // 411: goto 15c
      // 414: ldc_w -2046665703
      // 417: i2l
      // 418: ldc_w -1898955213
      // 41b: i2l
      // 41c: lxor
      // 41d: l2i
      // 41e: ldc_w -932063855
      // 421: i2l
      // 422: ldc_w 1042304496
      // 425: i2l
      // 426: lxor
      // 427: l2i
      // 428: imul
      // 429: ldc_w 1989467665
      // 42c: i2l
      // 42d: ldc_w -511514359
      // 430: i2l
      // 431: lxor
      // 432: l2i
      // 433: iadd
      // 434: ldc2_w 1409243607
      // 437: l2i
      // 438: ldc_w -272641450
      // 43b: ixor
      // 43c: iadd
      // 43d: ldc_w -1340144440
      // 440: i2l
      // 441: ldc_w -1962875367
      // 444: i2l
      // 445: lxor
      // 446: l2i
      // 447: ixor
      // 448: istore 4
      // 44a: goto 15c
      // try (32 -> 90): 460 java/lang/ReflectiveOperationException
      // try (32 -> 90): 460 java/lang/RuntimeException
      // try (32 -> 90): 460 java/lang/LinkageError
      // try (32 -> 90): 480 null
      // try (103 -> 114): 480 null
   }

   private void q() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w -167955264
      // 003: i2l
      // 004: ldc_w 1371186274
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 7
      // 00c: iload 7
      // 00e: ldc_w 9149505
      // 011: i2l
      // 012: ldc_w 1440923749
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/sH.cJ (II)I
      // 01b: istore 7
      // 01d: goto 101
      // 020: aload 0
      // 021: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 024: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 027: bipush 24
      // 029: aaload
      // 02a: invokestatic com/nnpg/aliceclient/access/b/rk.x (Ljava/lang/String;)Ljava/lang/String;
      // 02d: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 032: checkcast com/nnpg/aliceclient/access/b/hT
      // 035: astore 1
      // 036: aload 1
      // 037: ifnonnull 33f
      // 03a: goto 35b
      // 03d: aload 0
      // 03e: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 041: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 044: bipush 24
      // 046: aaload
      // 047: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 04c: checkcast com/nnpg/aliceclient/access/b/hT
      // 04f: astore 1
      // 050: goto 37b
      // 053: aload 1
      // 054: ifnonnull 399
      // 057: goto 3d4
      // 05a: return
      // 05b: aload 0
      // 05c: getfield com/nnpg/aliceclient/access/b/rk.m J
      // 05f: lstore 2
      // 060: lload 2
      // 061: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 064: bipush 23
      // 066: aaload
      // 067: bipush 32
      // 069: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 06c: ldc2_w -8651299965228316628
      // 06f: lxor
      // 070: lcmp
      // 071: ifeq 416
      // 074: goto 432
      // 077: nop
      // 078: ldc2_w -667262753
      // 07b: l2i
      // 07c: ldc_w -667262753
      // 07f: ixor
      // 080: ldc_w 1361914513
      // 083: i2l
      // 084: ldc_w 1361914512
      // 087: i2l
      // 088: lxor
      // 089: l2i
      // 08a: ldc2_w -442661229
      // 08d: l2i
      // 08e: ldc_w -442661229
      // 091: ixor
      // 092: invokestatic com/nnpg/aliceclient/access/b/bB.j (IIZ)Ljava/lang/Boolean;
      // 095: pop
      // 096: aload 0
      // 097: aload 1
      // 098: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 09b: aload 1
      // 09c: invokevirtual com/nnpg/aliceclient/access/b/hT.e ()I
      // 09f: invokevirtual com/nnpg/aliceclient/access/b/rk.g ([BI)V
      // 0a2: aload 1
      // 0a3: invokestatic com/nnpg/aliceclient/access/b/rk.j (Lcom/nnpg/aliceclient/access/b/hT;)[B
      // 0a6: astore 4
      // 0a8: goto 46b
      // 0ab: aload 0
      // 0ac: ldc_w 1025206165
      // 0af: i2l
      // 0b0: ldc_w 1025206164
      // 0b3: i2l
      // 0b4: lxor
      // 0b5: l2i
      // 0b6: putfield com/nnpg/aliceclient/access/b/rk.p Z
      // 0b9: aload 0
      // 0ba: getfield com/nnpg/aliceclient/access/b/rk.g I
      // 0bd: lload 2
      // 0be: aload 4
      // 0c0: invokestatic com/nnpg/aliceclient/access/b/nJ.d (IJ[B)V
      // 0c3: goto 4a4
      // 0c6: aload 4
      // 0c8: ldc_w -2091664976
      // 0cb: i2l
      // 0cc: ldc_w -2091664976
      // 0cf: i2l
      // 0d0: lxor
      // 0d1: l2i
      // 0d2: invokestatic java/util/Arrays.fill ([BB)V
      // 0d5: goto 4c4
      // 0d8: astore 5
      // 0da: goto 4e2
      // 0dd: aload 4
      // 0df: ldc2_w -853652662
      // 0e2: l2i
      // 0e3: ldc_w -853652662
      // 0e6: ixor
      // 0e7: invokestatic java/util/Arrays.fill ([BB)V
      // 0ea: aload 5
      // 0ec: athrow
      // 0ed: aload 1
      // 0ee: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 0f1: goto 512
      // 0f4: astore 6
      // 0f6: goto 530
      // 0f9: aload 1
      // 0fa: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 0fd: aload 6
      // 0ff: athrow
      // 100: return
      // 101: iload 7
      // 103: tableswitch -227 -1324078935 -1324078934 -227 213
      // 118: iload 7
      // 11a: tableswitch -221 1289859557 1289859561 -192 -199 -191 -221 191
      // 13c: iload 7
      // 13e: tableswitch -168 -1909838468 -1909838465 -81 -62 -199 -168
      // 15c: iload 7
      // 15e: tableswitch -179 1671098319 1671098321 -152 180 -179
      // 178: iload 7
      // 17a: tableswitch -162 1848357205 1848357206 -162 270
      // 190: iload 7
      // 192: tableswitch -181 -1288159882 -1288159881 -181 250
      // 1a8: iload 7
      // 1aa: tableswitch -182 686505394 686505395 320 -182
      // 1c0: iload 7
      // 1c2: tableswitch -201 -511874236 -511874235 -201 378
      // 1d8: return
      // 1d9: nop
      // 1da: ldc2_w 641769024
      // 1dd: l2i
      // 1de: ldc_w -641769025
      // 1e1: ixor
      // 1e2: invokestatic com/nnpg/aliceclient/access/b/ue.c (I)Z
      // 1e5: pop
      // 1e6: ldc2_w 330093237
      // 1e9: l2i
      // 1ea: ldc_w -1308416214
      // 1ed: ixor
      // 1ee: ldc2_w 192307846
      // 1f1: l2i
      // 1f2: ldc_w -2131262748
      // 1f5: ixor
      // 1f6: invokestatic java/lang/Math.max (II)I
      // 1f9: ldc2_w -1957016793
      // 1fc: l2i
      // 1fd: ldc_w -478970656
      // 200: ixor
      // 201: iadd
      // 202: ldc_w 2037738383
      // 205: i2l
      // 206: ldc_w -1542104661
      // 209: i2l
      // 20a: lxor
      // 20b: l2i
      // 20c: ixor
      // 20d: istore 7
      // 20f: goto 118
      // 212: nop
      // 213: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 216: bipush 25
      // 218: aaload
      // 219: bipush 32
      // 21b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 21e: ldc2_w 8321981582222193443
      // 221: lxor
      // 222: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 225: ldc_w -974951776
      // 228: i2l
      // 229: ldc_w -974951776
      // 22c: i2l
      // 22d: lxor
      // 22e: l2i
      // 22f: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 232: bipush 20
      // 234: aaload
      // 235: bipush 32
      // 237: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23a: ldc2_w -6339237492044889205
      // 23d: lxor
      // 23e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 241: ldc2_w -1379796899
      // 244: l2i
      // 245: ldc_w -1841170339
      // 248: ixor
      // 249: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 24c: ldc2_w 209518928
      // 24f: l2i
      // 250: ldc_w 209518928
      // 253: ixor
      // 254: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 257: bipush 22
      // 259: aaload
      // 25a: bipush 32
      // 25c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 25f: ldc2_w -511477951143529059
      // 262: lxor
      // 263: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 266: invokestatic com/nnpg/aliceclient/access/b/uJ.t (DZDFZD)D
      // 269: pop2
      // 26a: ldc2_w 1373775506
      // 26d: l2i
      // 26e: ldc_w 373084034
      // 271: ixor
      // 272: istore 7
      // 274: iload 7
      // 276: ldc_w 1822071005
      // 279: i2l
      // 27a: ldc_w 59990208
      // 27d: i2l
      // 27e: lxor
      // 27f: l2i
      // 280: invokestatic com/nnpg/aliceclient/access/b/sH.cy (II)I
      // 283: istore 7
      // 285: goto 15c
      // 288: nop
      // 289: pop
      // 28a: aconst_null
      // 28b: athrow
      // 28c: nop
      // 28d: ldc_w -400819344
      // 290: i2l
      // 291: ldc_w -400819342
      // 294: i2l
      // 295: lxor
      // 296: l2i
      // 297: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 29a: bipush 21
      // 29c: aaload
      // 29d: bipush 32
      // 29f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a2: ldc2_w 1398664972411003074
      // 2a5: lxor
      // 2a6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2a9: invokestatic com/nnpg/aliceclient/access/b/dP.n (ID)I
      // 2ac: pop
      // 2ad: ldc2_w 238543331
      // 2b0: l2i
      // 2b1: ldc_w 1326965219
      // 2b4: ixor
      // 2b5: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2b8: ldc_w 413471890
      // 2bb: i2l
      // 2bc: ldc_w 1517098130
      // 2bf: i2l
      // 2c0: lxor
      // 2c1: l2i
      // 2c2: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2c5: invokestatic com/nnpg/aliceclient/access/b/uL.s (FF)[I
      // 2c8: pop
      // 2c9: ldc2_w -726153389
      // 2cc: l2i
      // 2cd: ldc_w 573582218
      // 2d0: ixor
      // 2d1: ldc2_w 1055437786
      // 2d4: l2i
      // 2d5: ldc_w 1691166345
      // 2d8: ixor
      // 2d9: iadd
      // 2da: ldc_w 321380312
      // 2dd: i2l
      // 2de: ldc_w -1911012260
      // 2e1: i2l
      // 2e2: lxor
      // 2e3: l2i
      // 2e4: ixor
      // 2e5: istore 7
      // 2e7: goto 190
      // 2ea: pop
      // 2eb: ldc2_w 885145787
      // 2ee: l2i
      // 2ef: ldc_w -885145788
      // 2f2: ixor
      // 2f3: ldc_w 1975655781
      // 2f6: i2l
      // 2f7: ldc_w -1975655777
      // 2fa: i2l
      // 2fb: lxor
      // 2fc: l2i
      // 2fd: ldc_w -1974913682
      // 300: i2l
      // 301: ldc_w -1974913683
      // 304: i2l
      // 305: lxor
      // 306: l2i
      // 307: ldc2_w -1305757334
      // 30a: l2i
      // 30b: ldc_w -1305759731
      // 30e: ixor
      // 30f: ldc2_w -1894231821
      // 312: l2i
      // 313: ldc_w -1894231821
      // 316: ixor
      // 317: ldc2_w -400015840
      // 31a: l2i
      // 31b: ldc_w -400015839
      // 31e: ixor
      // 31f: ldc2_w 1532141002
      // 322: l2i
      // 323: ldc_w 1532140938
      // 326: ixor
      // 327: ldc2_w -1443666256
      // 32a: l2i
      // 32b: ldc_w -1443666251
      // 32e: ixor
      // 32f: ldc2_w -703528655
      // 332: l2i
      // 333: ldc_w -703528653
      // 336: ixor
      // 337: invokestatic com/nnpg/aliceclient/access/b/sR.l (IIIIIZIII)[I
      // 33a: pop
      // 33b: return
      // 33c: nop
      // 33d: aconst_null
      // 33e: athrow
      // 33f: ldc2_w 1309706844
      // 342: l2i
      // 343: ldc_w 50910551
      // 346: ixor
      // 347: istore 7
      // 349: iload 7
      // 34b: ldc2_w -1459070713
      // 34e: l2i
      // 34f: ldc_w -1455443331
      // 352: ixor
      // 353: invokestatic com/nnpg/aliceclient/access/b/sH.cz (II)I
      // 356: istore 7
      // 358: goto 118
      // 35b: ldc_w -1394003267
      // 35e: i2l
      // 35f: ldc_w 1187938808
      // 362: i2l
      // 363: lxor
      // 364: l2i
      // 365: istore 7
      // 367: iload 7
      // 369: ldc_w -1274172228
      // 36c: i2l
      // 36d: ldc_w 1461390333
      // 370: i2l
      // 371: lxor
      // 372: l2i
      // 373: invokestatic com/nnpg/aliceclient/access/b/sH.cA (II)I
      // 376: istore 7
      // 378: goto 118
      // 37b: ldc2_w 773029768
      // 37e: l2i
      // 37f: ldc_w 1661673603
      // 382: ixor
      // 383: istore 7
      // 385: iload 7
      // 387: ldc_w -2059909504
      // 38a: i2l
      // 38b: ldc_w -1024938468
      // 38e: i2l
      // 38f: lxor
      // 390: l2i
      // 391: invokestatic com/nnpg/aliceclient/access/b/sH.cB (II)I
      // 394: istore 7
      // 396: goto 118
      // 399: ldc2_w -1597578148
      // 39c: l2i
      // 39d: ldc_w 1478462136
      // 3a0: ixor
      // 3a1: ldc_w -1700128912
      // 3a4: i2l
      // 3a5: ldc_w 2040899675
      // 3a8: i2l
      // 3a9: lxor
      // 3aa: l2i
      // 3ab: invokestatic java/lang/Math.max (II)I
      // 3ae: ldc_w 1531912006
      // 3b1: i2l
      // 3b2: ldc_w -557965516
      // 3b5: i2l
      // 3b6: lxor
      // 3b7: l2i
      // 3b8: invokestatic java/lang/Math.max (II)I
      // 3bb: ldc2_w -443709515
      // 3be: l2i
      // 3bf: ldc_w -1999756547
      // 3c2: ixor
      // 3c3: isub
      // 3c4: ldc_w -1552408640
      // 3c7: i2l
      // 3c8: ldc_w -1647572875
      // 3cb: i2l
      // 3cc: lxor
      // 3cd: l2i
      // 3ce: isub
      // 3cf: istore 7
      // 3d1: goto 118
      // 3d4: ldc2_w 2145993318
      // 3d7: l2i
      // 3d8: ldc_w 162979292
      // 3db: ixor
      // 3dc: ldc_w -872116954
      // 3df: i2l
      // 3e0: ldc_w -185334760
      // 3e3: i2l
      // 3e4: lxor
      // 3e5: l2i
      // 3e6: invokestatic java/lang/Math.max (II)I
      // 3e9: ldc2_w 776222104
      // 3ec: l2i
      // 3ed: ldc_w 776222111
      // 3f0: ixor
      // 3f1: idiv
      // 3f2: ldc_w -187229124
      // 3f5: i2l
      // 3f6: ldc_w 1022696569
      // 3f9: i2l
      // 3fa: lxor
      // 3fb: l2i
      // 3fc: isub
      // 3fd: ldc2_w -1529231803
      // 400: l2i
      // 401: ldc_w -1069261854
      // 404: ixor
      // 405: iadd
      // 406: ldc_w -60425895
      // 409: i2l
      // 40a: ldc_w -1662584041
      // 40d: i2l
      // 40e: lxor
      // 40f: l2i
      // 410: isub
      // 411: istore 7
      // 413: goto 118
      // 416: ldc2_w 562014283
      // 419: l2i
      // 41a: ldc_w -1288556557
      // 41d: ixor
      // 41e: istore 7
      // 420: iload 7
      // 422: ldc2_w 369932828
      // 425: l2i
      // 426: ldc_w -1995013937
      // 429: ixor
      // 42a: invokestatic com/nnpg/aliceclient/access/b/sH.cC (II)I
      // 42d: istore 7
      // 42f: goto 13c
      // 432: ldc_w 1597064405
      // 435: i2l
      // 436: ldc_w -745879306
      // 439: i2l
      // 43a: lxor
      // 43b: l2i
      // 43c: ldc_w -911207392
      // 43f: i2l
      // 440: ldc_w -911207376
      // 443: i2l
      // 444: lxor
      // 445: l2i
      // 446: idiv
      // 447: ldc_w -1034189935
      // 44a: i2l
      // 44b: ldc_w 1951712786
      // 44e: i2l
      // 44f: lxor
      // 450: l2i
      // 451: isub
      // 452: ldc_w -1199315625
      // 455: i2l
      // 456: ldc_w 1626371528
      // 459: i2l
      // 45a: lxor
      // 45b: l2i
      // 45c: isub
      // 45d: ldc2_w -350919718
      // 460: l2i
      // 461: ldc_w 923522808
      // 464: ixor
      // 465: isub
      // 466: istore 7
      // 468: goto 13c
      // 46b: ldc2_w -636686751
      // 46e: l2i
      // 46f: ldc_w -874185258
      // 472: ixor
      // 473: ldc_w -566596959
      // 476: i2l
      // 477: ldc_w -551960334
      // 47a: i2l
      // 47b: lxor
      // 47c: l2i
      // 47d: ixor
      // 47e: ldc_w 1341082578
      // 481: i2l
      // 482: ldc_w 1341082588
      // 485: i2l
      // 486: lxor
      // 487: l2i
      // 488: idiv
      // 489: ldc_w 1890129823
      // 48c: i2l
      // 48d: ldc_w -235846542
      // 490: i2l
      // 491: lxor
      // 492: l2i
      // 493: imul
      // 494: ldc_w -89929885
      // 497: i2l
      // 498: ldc_w -2143895326
      // 49b: i2l
      // 49c: lxor
      // 49d: l2i
      // 49e: ixor
      // 49f: istore 7
      // 4a1: goto 15c
      // 4a4: ldc_w -997280652
      // 4a7: i2l
      // 4a8: ldc_w -1127042566
      // 4ab: i2l
      // 4ac: lxor
      // 4ad: l2i
      // 4ae: istore 7
      // 4b0: iload 7
      // 4b2: ldc_w -675558413
      // 4b5: i2l
      // 4b6: ldc_w 973054392
      // 4b9: i2l
      // 4ba: lxor
      // 4bb: l2i
      // 4bc: invokestatic com/nnpg/aliceclient/access/b/sH.cD (II)I
      // 4bf: istore 7
      // 4c1: goto 15c
      // 4c4: ldc2_w 1444576266
      // 4c7: l2i
      // 4c8: ldc_w -1000866894
      // 4cb: ixor
      // 4cc: istore 7
      // 4ce: iload 7
      // 4d0: ldc_w 1741976908
      // 4d3: i2l
      // 4d4: ldc_w -1197091566
      // 4d7: i2l
      // 4d8: lxor
      // 4d9: l2i
      // 4da: invokestatic com/nnpg/aliceclient/access/b/sH.cE (II)I
      // 4dd: istore 7
      // 4df: goto 13c
      // 4e2: ldc_w -1509727478
      // 4e5: i2l
      // 4e6: ldc_w -503104999
      // 4e9: i2l
      // 4ea: lxor
      // 4eb: l2i
      // 4ec: ldc2_w -1833480271
      // 4ef: l2i
      // 4f0: ldc_w -124324883
      // 4f3: ixor
      // 4f4: invokestatic java/lang/Math.max (II)I
      // 4f7: ldc_w 462355016
      // 4fa: i2l
      // 4fb: ldc_w -691911798
      // 4fe: i2l
      // 4ff: lxor
      // 500: l2i
      // 501: ixor
      // 502: ldc_w 217827146
      // 505: i2l
      // 506: ldc_w 120647826
      // 509: i2l
      // 50a: lxor
      // 50b: l2i
      // 50c: iadd
      // 50d: istore 7
      // 50f: goto 190
      // 512: ldc_w 1975665726
      // 515: i2l
      // 516: ldc_w -605046428
      // 519: i2l
      // 51a: lxor
      // 51b: l2i
      // 51c: istore 7
      // 51e: iload 7
      // 520: ldc2_w -26055301
      // 523: l2i
      // 524: ldc_w 1638106479
      // 527: ixor
      // 528: invokestatic com/nnpg/aliceclient/access/b/sH.cF (II)I
      // 52b: istore 7
      // 52d: goto 13c
      // 530: ldc2_w -1989043950
      // 533: l2i
      // 534: ldc_w 172259203
      // 537: ixor
      // 538: istore 7
      // 53a: iload 7
      // 53c: ldc_w 950244099
      // 53f: i2l
      // 540: ldc_w 736360266
      // 543: i2l
      // 544: lxor
      // 545: l2i
      // 546: invokestatic com/nnpg/aliceclient/access/b/sH.cG (II)I
      // 549: istore 7
      // 54b: goto 1c0
      // 54e: ldc_w 1324548886
      // 551: i2l
      // 552: ldc_w 1064325761
      // 555: i2l
      // 556: lxor
      // 557: l2i
      // 558: istore 7
      // 55a: iload 7
      // 55c: ldc2_w -916617397
      // 55f: l2i
      // 560: ldc_w -959084326
      // 563: ixor
      // 564: invokestatic com/nnpg/aliceclient/access/b/sH.cH (II)I
      // 567: istore 7
      // 569: goto 178
      // 56c: ldc2_w 113306656
      // 56f: l2i
      // 570: ldc_w 1532226747
      // 573: ixor
      // 574: istore 7
      // 576: iload 7
      // 578: ldc_w -1911239765
      // 57b: i2l
      // 57c: ldc_w -1914585921
      // 57f: i2l
      // 580: lxor
      // 581: l2i
      // 582: invokestatic com/nnpg/aliceclient/access/b/sH.cI (II)I
      // 585: istore 7
      // 587: goto 1a8
      // try (83 -> 97): 614 null
      // try (106 -> 108): 614 null
      // try (42 -> 56): 629 null
      // try (73 -> 116): 629 null
      // try (119 -> 121): 629 null
   }

   public PayloadEntrypoint r() {
      return this.t;
   }

   @Override
   public int shardTablesEpoch() {
      return this.g;
   }

   @Override
   public long shardSealHash() {
      int var1 = ((-1807573369) - -1967215973) / 7 + -1677474409
         ^ -1036578816;

      while (true) {
         long var10000;
         switch (var1) {
            case 1600705499:
               var10000 = Long.parseUnsignedLong("ai8h08vn950hh", 32) ^ -6259405038774222287L;
               var1 = 1918249020 / (8) ^ -231643423;
               break;
            case 1600705500:
               throw null;
            case 1600705501:
            default:
               if (this.s) {
                  var1 = 1877738230;
                  var1 = sH.Z(var1, 1722879489);
               } else {
                  var1 = 1129087518;
                  var1 = sH.Y(var1, 1075249081);
               }
               continue;
            case 1600705502:
               var10000 = this.n;
               var1 = 739452178;
               var1 = sH.aa(var1, 1776308627);
         }

         switch (var1) {
            case -59005979:
               ny.t(Float.intBitsToFloat(0), Float.intBitsToFloat(1065353216));
            case -59005978:
            default:
               return var10000;
         }
      }
   }

   @Override
   public long authorizeShard(Class<?> var1) {
      int var4 = -1545501705;
      var4 = sH.l(var4, 1573977816);

      while (true) {
         switch (var4) {
            case -1561698767:
            default:
               if (var1 != null) {
                  var4 = Math.max(2119627799 * (1287482617), -646058845)
                     - 915639919;
               } else {
                  var4 = -822572399;
                  var4 = sH.e(var4, 194602054);
               }
               break;
            case -1561698766:
               if (var1.getClassLoader() == this) {
                  var4 = -1435839480;
                  var4 = sH.g(var4, -388183673);
               } else {
                  var4 = Math.max(-822572399, -1241235794) / 5 - 1397184284;
               }
               break;
            case -1561698765:
               if (!this.r.compareAndSet((boolean)((int)874194161L ^ true), (boolean)(0))) {
                  var4 = -822572399;
                  var4 = sH.i(var4, 306651496);
               } else {
                  var4 = -1229469647;
                  var4 = sH.h(var4, -112942097);
               }
               break;
            case -1561698764:
               if (this.f.equals(var1.getName())) {
                  var4 = Math.max(
                        (552047405) * (1639949759) * 1045316257, 1611997319
                     )
                     ^ -1023443275;
               } else {
                  var4 = -822572399;
                  var4 = sH.f(var4, -577458556);
               }
               break;
            case -1561698763:
               throw new LinkageError("ALICE shard runtime authorization failed");
            case -1561698762:
               aA.h(
                  0,
                  -5,
                  1,
                  1,
                  (boolean)((int)-817565584L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9qelnqiqm4c4", 32) ^ -8423466613219847804L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4egvokegro3v7", 32) ^ 523535363381923815L),
                  2.0,
                  (boolean)((int)-799672476L ^ true)
               );
               aA.i(
                  1,
                  -1,
                  -1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("6otr8q2h092ie", 32) ^ 3204144905178090062L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a5j37inooph7l", 32) ^ 2106672619402872053L)
               );
            case -1561698768:
               long var2 = this.m;
               this.m = Long.parseUnsignedLong("9gjf95g6sc61r", 32) ^ -7472059831318865861L;
               if (this.s) {
                  var4 = -1000799371 / 5 - -188071594;
               } else {
                  var4 = 498953831;
                  var4 = sH.j(var4, -2009575554);
               }

               long var10000;
               switch (var4) {
                  case -12088280:
                  default:
                     var10000 = Long.parseUnsignedLong("83fb3v44v3l7t", 32) ^ -9098005750953683715L;
                     var4 = -218070859;
                     var4 = sH.k(var4, 816679861);
                     break;
                  case -12088279:
                     var10000 = var2;
                     var4 = (-218070859) - (1343721752) - (-931608631);
                     break;
                  case -12088278:
                     br.r(
                        Double.longBitsToDouble(Long.parseUnsignedLong("57afr22jkm0u9", 32) ^ 1409058307381593033L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4nmm4e4at3vju", 32) ^ -848149589829484930L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("l28bm0tpp7co", 32) ^ 5370836882158296472L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("34helns9ftf", 32) ^ 4610720052092911535L),
                        -8,
                        -1,
                        2,
                        -7
                     );
                     ba.c();
                     return Long.parseUnsignedLong("47f8d6go1qah1", 32) ^ 4881072088936163878L;
               }

               while (true) {
                  switch (var4) {
                     case -630183980:
                     default:
                        return var10000;
                     case -630183979:
                        nu.n(
                           -1,
                           -1,
                           -1,
                           -1,
                           255,
                           0,
                           0
                        );
                        var4 = (401181632) * -379980311 + 171898246 - (1553933612);
                  }
               }
         }
      }
   }

   @Override
   public boolean leaseAuthorized() {
      int var1 = 1977643935;
      var1 = sH.d(var1, -1133205255);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case -426168885:
               C.e();
               gZ.h((boolean)(1));
            case -426168886:
               if (this.o) {
                  var1 = (-1678103592) * -670311309 + -1253975100;
               } else {
                  var1 = 1866118376;
                  var1 = sH.b(var1, 507087392);
               }
               break;
            case -426168884:
               var10000 = 1;
               var1 = -676065104;
               var1 = sH.c(var1, -113312387);
               break label25;
            case -426168883:
            default:
               if (!this.s) {
                  var1 = Math.max(
                        Math.max(1171232042, 732114866)
                           * (1585829901)
                           * (-1245031321),
                        1306402424
                     )
                     + -1732571310;
               } else {
                  var1 = 1866118376;
                  var1 = sH.a(var1, 926565671);
               }
               break;
            case -426168882:
               var10000 = 0;
               var1 = (-676065104 ^ -2074283643 ^ -1047871060) * (375831485)
                  - 1283824357
                  + 1384486040;
               break label25;
         }
      }

      switch (var1) {
         case -382218841:
            G.n(1);
            ny.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("1cvlhb92gr54t", 32) ^ 6232613935591036061L),
               Double.longBitsToDouble(Long.parseUnsignedLong("87v0dm049bjni", 32) ^ -4892020045521760526L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c7v5oifarj237", 32) ^ 8938722305509001319L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1l0qcn4ll20i3", 32) ^ 2698584959904449091L)
            );
         case -382218840:
         default:
            return (boolean)var10000;
      }
   }

   public void s() {
      this.o = (boolean)(0);
      this.m = Long.parseUnsignedLong("94gd1lcd01t7d", 32) ^ -7907861714438130451L;
      this.n = Long.parseUnsignedLong("fa2p53gnbs3uc", 32) ^ -789496506699870260L;
      this.r.set((boolean)(0));
   }

   @Override
   public void revokeShard() {
      int var1 = 1857381891;
      var1 = sH.av(var1, 1164595941);

      while (true) {
         switch (var1) {
            case 1129385734:
               return;
            case 1129385735:
               as.r(1, 0, 0);
               dY.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fk0lp67h63b9r", 32) ^ -4183077479971181253L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fqpk7ifcte3l1", 32) ^ -4808006483086733663L),
                  -4947
               );
            case 1129385737:
            default:
               this.s = (boolean)(1);
               this.s();
               Arrays.fill(this.h, (byte)(0));
               this.i = Long.parseUnsignedLong("bt5jfd8thcaab", 32) ^ -4713457457948120757L;
               this.j = Long.parseUnsignedLong("208d6nuj05271", 32) ^ 2315315025499293921L;
               this.k = Long.parseUnsignedLong("1ih280a9cjkci", 32) ^ 1820659325254357394L;
               this.l = Long.parseUnsignedLong("a18mtmbbmqu3n", 32) ^ -6871686321225762697L;
               z(this.d);
               z(this.e);
               if (this.p) {
                  var1 = Math.max(
                        (-1468596899) - -1749406294 ^ 2057704560, 1783899276
                     )
                     + -654513540;
               } else {
                  var1 = 1189428755;
                  var1 = sH.at(var1, 1223607764);
               }
               break;
            case 1129385736:
               this.p = (boolean)(0);
               nJ.e(this.g);
               var1 = 1189428755;
               var1 = sH.au(var1, -1980790914);
         }
      }
   }

   public boolean t() {
      return this.s;
   }

   public byte[] u(String var1) {
      int var3 = (1996907245 * -1987170639 - -460773141) / (16)
            - (-1021293630)
         ^ 1272640332;
      switch (var3) {
         case 187392544:
            dz.w(
               1,
               7,
               0,
               1,
               1
            );
            return new byte[0];
         case 187392545:
         default:
            hT var2 = this.d.get(var1);
            if (var2 == null) {
               var3 = Math.max((264321321) / 6, 1366009974)
                     / (16)
                  ^ 1815138883;
            } else {
               var3 = -1928195946;
               var3 = sH.J(var3, -923403298);
            }

            byte[] var10000;
            switch (var3) {
               case 1764124868:
               default:
                  var10000 = null;
                  var3 = -1478354624;
                  var3 = sH.K(var3, 995897593);
                  break;
               case 1764124869:
                  throw null;
               case 1764124870:
                  var10000 = Arrays.copyOf(var2.a(), var2.a().length);
                  var3 = Math.max(-1478354624, -160453316) ^ 1458799747;
            }

            switch (var3) {
               case -1600378433:
               default:
                  return var10000;
               case -1600378432:
                  af.b(6);
                  eH.c(Long.parseUnsignedLong("70fvqthb2sqsp", 32) ^ -8088459348745808794L);
                  return new byte[0];
            }
      }
   }

   public boolean v(String var1) {
      int var2 = 1747829177;
      var2 = sH.cd(var2, -486310977);

      while (true) {
         int var10000;
         switch (var2) {
            case -1311102451:
               var10000 = 0;
               var2 = 971482876;
               var2 = sH.cc(var2, 256458375);
               break;
            case -1311102450:
               var10000 = 1;
               var2 = Math.max(
                     ((971482876) + -6651734) / (14) + (1644704970),
                     1548051483
                  )
                  - (7631563);
               break;
            case -1311102449:
               return (boolean)((int)-1024095221L ^ true);
            case -1311102448:
            default:
               if (this.findLoadedClass(var1) != null) {
                  var2 = Math.max(1378959003 + (-1287543557), 649832320)
                        / 12
                        * -1872659917
                     ^ 1984127937;
               } else {
                  var2 = -1571255171;
                  var2 = sH.cb(var2, 235846662);
               }
               continue;
         }

         while (true) {
            switch (var2) {
               case 1705989916:
                  bi.B(
                     1,
                     255,
                     Double.longBitsToDouble(Long.parseUnsignedLong("cofduu5ufaqdm", 32) ^ -8330323466335721034L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9qeuham7056dd", 32) ^ -7116864620743976531L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("f7vbcs3v3ra35", 32) ^ 3741766579008677989L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("44irletq0d1eg", 32) ^ 175488066398881232L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7gn26utpd7bl6", 32) ^ 5164580901284458150L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("t3e9sf8e9p59", 32) ^ 5660402286974002345L)
                  );
                  var2 = 1411185542;
                  var2 = sH.ca(var2, 66119194);
                  break;
               case 1705989917:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   @Override
   public Class<?> loadClass(String param1, boolean param2) throws ClassNotFoundException {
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
      // 000: ldc_w 689294560
      // 003: i2l
      // 004: ldc_w -1953261609
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 6
      // 00c: iload 6
      // 00e: ldc_w -822406363
      // 011: i2l
      // 012: ldc_w -1516762678
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/sH.T (II)I
      // 01b: istore 6
      // 01d: goto 09a
      // 020: aload 0
      // 021: aload 1
      // 022: invokevirtual com/nnpg/aliceclient/access/b/rk.getClassLoadingLock (Ljava/lang/String;)Ljava/lang/Object;
      // 025: dup
      // 026: astore 3
      // 027: monitorenter
      // 028: goto 2f0
      // 02b: aload 0
      // 02c: aload 1
      // 02d: invokevirtual com/nnpg/aliceclient/access/b/rk.findLoadedClass (Ljava/lang/String;)Ljava/lang/Class;
      // 030: astore 4
      // 032: aload 4
      // 034: ifnonnull 30e
      // 037: goto 32a
      // 03a: aload 1
      // 03b: invokestatic com/nnpg/aliceclient/access/payload/PayloadConstants.ownsPayloadClass (Ljava/lang/String;)Z
      // 03e: ifeq 363
      // 041: goto 3a5
      // 044: aload 0
      // 045: getfield com/nnpg/aliceclient/access/b/rk.d Ljava/util/Map;
      // 048: aload 1
      // 049: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 04e: ifeq 3c5
      // 051: goto 409
      // 054: aload 0
      // 055: aload 1
      // 056: invokevirtual com/nnpg/aliceclient/access/b/rk.findClass (Ljava/lang/String;)Ljava/lang/Class;
      // 059: astore 4
      // 05b: goto 44d
      // 05e: aload 4
      // 060: ifnonnull 48f
      // 063: goto 4b6
      // 066: aload 0
      // 067: aload 1
      // 068: ldc2_w -1299956282
      // 06b: l2i
      // 06c: ldc_w -1299956282
      // 06f: ixor
      // 070: invokespecial java/lang/ClassLoader.loadClass (Ljava/lang/String;Z)Ljava/lang/Class;
      // 073: astore 4
      // 075: goto 4e2
      // 078: iload 2
      // 079: ifeq 4f9
      // 07c: goto 515
      // 07f: aload 0
      // 080: aload 4
      // 082: invokevirtual com/nnpg/aliceclient/access/b/rk.resolveClass (Ljava/lang/Class;)V
      // 085: goto 54a
      // 088: aload 4
      // 08a: aload 3
      // 08b: monitorexit
      // 08c: goto 56a
      // 08f: areturn
      // 090: astore 5
      // 092: aload 3
      // 093: monitorexit
      // 094: goto 594
      // 097: aload 5
      // 099: athrow
      // 09a: iload 6
      // 09c: tableswitch -124 -1997236179 -1997236178 172 -124
      // 0b4: iload 6
      // 0b6: tableswitch -139 1446583686 1446583687 -139 149
      // 0cc: iload 6
      // 0ce: tableswitch -148 1482667069 1482667077 -148 -86 173 -112 -138 -70 -104 -122 -79
      // 100: iload 6
      // 102: tableswitch -115 -1553000019 -1553000018 -115 218
      // 118: iload 6
      // 11a: tableswitch -138 -1253938925 -1253938924 -138 198
      // 130: iload 6
      // 132: tableswitch -155 -549932436 -549932435 178 -155
      // 148: nop
      // 149: aconst_null
      // 14a: athrow
      // 14b: nop
      // 14c: ldc_w 229987751
      // 14f: i2l
      // 150: ldc_w 229987749
      // 153: i2l
      // 154: lxor
      // 155: l2i
      // 156: invokestatic com/nnpg/aliceclient/access/b/uK.c (I)I
      // 159: pop
      // 15a: ldc2_w -1953023798
      // 15d: l2i
      // 15e: ldc_w 1257647997
      // 161: ixor
      // 162: ldc2_w 1640359031
      // 165: l2i
      // 166: ldc_w -1826125926
      // 169: ixor
      // 16a: iadd
      // 16b: ldc_w 483394338
      // 16e: i2l
      // 16f: ldc_w 1648427308
      // 172: i2l
      // 173: lxor
      // 174: l2i
      // 175: isub
      // 176: istore 6
      // 178: goto 0b4
      // 17b: nop
      // 17c: invokestatic com/nnpg/aliceclient/access/b/cV.values ()[Lcom/nnpg/aliceclient/access/b/cV;
      // 17f: pop
      // 180: ldc_w 1126704436
      // 183: i2l
      // 184: ldc_w 1126704436
      // 187: i2l
      // 188: lxor
      // 189: l2i
      // 18a: ldc_w -340931675
      // 18d: i2l
      // 18e: ldc_w 340931674
      // 191: i2l
      // 192: lxor
      // 193: l2i
      // 194: ldc_w -1301277739
      // 197: i2l
      // 198: ldc_w -1301277737
      // 19b: i2l
      // 19c: lxor
      // 19d: l2i
      // 19e: ldc_w 1342552726
      // 1a1: i2l
      // 1a2: ldc_w 1342552724
      // 1a5: i2l
      // 1a6: lxor
      // 1a7: l2i
      // 1a8: ldc2_w 1736293274
      // 1ab: l2i
      // 1ac: ldc_w 1736293338
      // 1af: ixor
      // 1b0: ldc_w -768307198
      // 1b3: i2l
      // 1b4: ldc_w -768307171
      // 1b7: i2l
      // 1b8: lxor
      // 1b9: l2i
      // 1ba: invokestatic com/nnpg/aliceclient/access/b/dq.n (IIIIII)[I
      // 1bd: pop
      // 1be: ldc_w -921210085
      // 1c1: i2l
      // 1c2: ldc_w 734906691
      // 1c5: i2l
      // 1c6: lxor
      // 1c7: l2i
      // 1c8: istore 6
      // 1ca: iload 6
      // 1cc: ldc2_w 1575163311
      // 1cf: l2i
      // 1d0: ldc_w 1582844800
      // 1d3: ixor
      // 1d4: invokestatic com/nnpg/aliceclient/access/b/sH.L (II)I
      // 1d7: istore 6
      // 1d9: goto 0cc
      // 1dc: nop
      // 1dd: pop
      // 1de: aconst_null
      // 1df: athrow
      // 1e0: nop
      // 1e1: pop
      // 1e2: aconst_null
      // 1e3: athrow
      // 1e4: nop
      // 1e5: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1e8: bipush 87
      // 1ea: aaload
      // 1eb: bipush 32
      // 1ed: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1f0: ldc2_w 3473673782002848638
      // 1f3: lxor
      // 1f4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1f7: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 1fa: bipush 92
      // 1fc: aaload
      // 1fd: bipush 32
      // 1ff: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 202: ldc2_w -3419423432825431963
      // 205: lxor
      // 206: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 209: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 20c: bipush 94
      // 20e: aaload
      // 20f: bipush 32
      // 211: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 214: ldc2_w 4131220243571230517
      // 217: lxor
      // 218: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 21b: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 21e: bipush 90
      // 220: aaload
      // 221: bipush 32
      // 223: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 226: ldc2_w 5582342643054396259
      // 229: lxor
      // 22a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 22d: ldc2_w 2.0
      // 230: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 233: bipush 97
      // 235: aaload
      // 236: bipush 32
      // 238: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23b: ldc2_w 88769613575226752
      // 23e: lxor
      // 23f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 242: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 245: bipush 96
      // 247: aaload
      // 248: bipush 32
      // 24a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 24d: ldc2_w -7213055931352131017
      // 250: lxor
      // 251: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 254: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 257: bipush 88
      // 259: aaload
      // 25a: bipush 32
      // 25c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 25f: ldc2_w -108392480800179420
      // 262: lxor
      // 263: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 266: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 269: bipush 89
      // 26b: aaload
      // 26c: bipush 32
      // 26e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 271: ldc2_w -5459107340353831772
      // 274: lxor
      // 275: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 278: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 27b: bipush 93
      // 27d: aaload
      // 27e: bipush 32
      // 280: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 283: ldc2_w 554121416397971768
      // 286: lxor
      // 287: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 28a: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 28d: bipush 95
      // 28f: aaload
      // 290: bipush 32
      // 292: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 295: ldc2_w -8593986667749699479
      // 298: lxor
      // 299: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 29c: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 29f: bipush 91
      // 2a1: aaload
      // 2a2: bipush 32
      // 2a4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a7: ldc2_w -6356761116852460234
      // 2aa: lxor
      // 2ab: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ae: invokestatic com/nnpg/aliceclient/access/b/rX.e (DDDDDDDDDDDD)Ljava/lang/Boolean;
      // 2b1: pop
      // 2b2: ldc2_w 892511049
      // 2b5: l2i
      // 2b6: ldc_w 841094619
      // 2b9: ixor
      // 2ba: ldc_w 1946163338
      // 2bd: i2l
      // 2be: ldc_w -1610384243
      // 2c1: i2l
      // 2c2: lxor
      // 2c3: l2i
      // 2c4: imul
      // 2c5: ldc2_w 1849254096
      // 2c8: l2i
      // 2c9: ldc_w -725426275
      // 2cc: ixor
      // 2cd: ixor
      // 2ce: ldc2_w -682119439
      // 2d1: l2i
      // 2d2: ldc_w -634665341
      // 2d5: ixor
      // 2d6: ixor
      // 2d7: ldc2_w 614060970
      // 2da: l2i
      // 2db: ldc_w 614060967
      // 2de: ixor
      // 2df: idiv
      // 2e0: ldc_w 1305480329
      // 2e3: i2l
      // 2e4: ldc_w 722092852
      // 2e7: i2l
      // 2e8: lxor
      // 2e9: l2i
      // 2ea: isub
      // 2eb: istore 6
      // 2ed: goto 130
      // 2f0: ldc2_w -454059865
      // 2f3: l2i
      // 2f4: ldc_w 1246039410
      // 2f7: ixor
      // 2f8: istore 6
      // 2fa: iload 6
      // 2fc: ldc_w 35561460
      // 2ff: i2l
      // 300: ldc_w 887261915
      // 303: i2l
      // 304: lxor
      // 305: l2i
      // 306: invokestatic com/nnpg/aliceclient/access/b/sH.M (II)I
      // 309: istore 6
      // 30b: goto 0b4
      // 30e: ldc2_w -868305962
      // 311: l2i
      // 312: ldc_w 1852159286
      // 315: ixor
      // 316: istore 6
      // 318: iload 6
      // 31a: ldc2_w -657017939
      // 31d: l2i
      // 31e: ldc_w -2095576232
      // 321: ixor
      // 322: invokestatic com/nnpg/aliceclient/access/b/sH.N (II)I
      // 325: istore 6
      // 327: goto 0cc
      // 32a: ldc_w -986785050
      // 32d: i2l
      // 32e: ldc_w 175297201
      // 331: i2l
      // 332: lxor
      // 333: l2i
      // 334: ldc2_w -32287891
      // 337: l2i
      // 338: ldc_w -251363406
      // 33b: ixor
      // 33c: iadd
      // 33d: ldc2_w 1985492439
      // 340: l2i
      // 341: ldc_w 419087421
      // 344: ixor
      // 345: invokestatic java/lang/Math.max (II)I
      // 348: ldc2_w 1491541658
      // 34b: l2i
      // 34c: ldc_w -1489701623
      // 34f: ixor
      // 350: invokestatic java/lang/Math.max (II)I
      // 353: ldc_w 874370239
      // 356: i2l
      // 357: ldc_w -576645396
      // 35a: i2l
      // 35b: lxor
      // 35c: l2i
      // 35d: iadd
      // 35e: istore 6
      // 360: goto 0cc
      // 363: ldc_w -127327821
      // 366: i2l
      // 367: ldc_w 1513236307
      // 36a: i2l
      // 36b: lxor
      // 36c: l2i
      // 36d: ldc2_w -1069604668
      // 370: l2i
      // 371: ldc_w 897869649
      // 374: ixor
      // 375: imul
      // 376: ldc2_w -495864804
      // 379: l2i
      // 37a: ldc_w -1458821768
      // 37d: ixor
      // 37e: isub
      // 37f: ldc2_w -1874203017
      // 382: l2i
      // 383: ldc_w 1588986662
      // 386: ixor
      // 387: imul
      // 388: ldc_w 541294692
      // 38b: i2l
      // 38c: ldc_w -549908177
      // 38f: i2l
      // 390: lxor
      // 391: l2i
      // 392: invokestatic java/lang/Math.max (II)I
      // 395: ldc_w -333259461
      // 398: i2l
      // 399: ldc_w 1261961264
      // 39c: i2l
      // 39d: lxor
      // 39e: l2i
      // 39f: isub
      // 3a0: istore 6
      // 3a2: goto 0cc
      // 3a5: ldc_w -2115336597
      // 3a8: i2l
      // 3a9: ldc_w -1813969156
      // 3ac: i2l
      // 3ad: lxor
      // 3ae: l2i
      // 3af: istore 6
      // 3b1: iload 6
      // 3b3: ldc_w -537723684
      // 3b6: i2l
      // 3b7: ldc_w 1945929887
      // 3ba: i2l
      // 3bb: lxor
      // 3bc: l2i
      // 3bd: invokestatic com/nnpg/aliceclient/access/b/sH.O (II)I
      // 3c0: istore 6
      // 3c2: goto 0cc
      // 3c5: ldc_w 598521017
      // 3c8: i2l
      // 3c9: ldc_w -2114473383
      // 3cc: i2l
      // 3cd: lxor
      // 3ce: l2i
      // 3cf: ldc_w -1755528382
      // 3d2: i2l
      // 3d3: ldc_w 1659339991
      // 3d6: i2l
      // 3d7: lxor
      // 3d8: l2i
      // 3d9: imul
      // 3da: ldc_w 840609976
      // 3dd: i2l
      // 3de: ldc_w 2036802012
      // 3e1: i2l
      // 3e2: lxor
      // 3e3: l2i
      // 3e4: isub
      // 3e5: ldc2_w 1558912105
      // 3e8: l2i
      // 3e9: ldc_w -1844121288
      // 3ec: ixor
      // 3ed: imul
      // 3ee: ldc_w 630922053
      // 3f1: i2l
      // 3f2: ldc_w -622753266
      // 3f5: i2l
      // 3f6: lxor
      // 3f7: l2i
      // 3f8: invokestatic java/lang/Math.max (II)I
      // 3fb: ldc2_w 407362926
      // 3fe: l2i
      // 3ff: ldc_w -1084424091
      // 402: ixor
      // 403: isub
      // 404: istore 6
      // 406: goto 0cc
      // 409: ldc_w 1337219696
      // 40c: i2l
      // 40d: ldc_w -58614115
      // 410: i2l
      // 411: lxor
      // 412: l2i
      // 413: ldc_w 1686250066
      // 416: i2l
      // 417: ldc_w 1686250077
      // 41a: i2l
      // 41b: lxor
      // 41c: l2i
      // 41d: idiv
      // 41e: ldc2_w -562823272
      // 421: l2i
      // 422: ldc_w 1169804242
      // 425: ixor
      // 426: iadd
      // 427: ldc_w -641047681
      // 42a: i2l
      // 42b: ldc_w -770974590
      // 42e: i2l
      // 42f: lxor
      // 430: l2i
      // 431: imul
      // 432: ldc_w 1180959704
      // 435: i2l
      // 436: ldc_w 1180959707
      // 439: i2l
      // 43a: lxor
      // 43b: l2i
      // 43c: idiv
      // 43d: ldc_w -1516867757
      // 440: i2l
      // 441: ldc_w 617001797
      // 444: i2l
      // 445: lxor
      // 446: l2i
      // 447: iadd
      // 448: istore 6
      // 44a: goto 0cc
      // 44d: ldc2_w 1775730631
      // 450: l2i
      // 451: ldc_w -879986393
      // 454: ixor
      // 455: ldc_w 370696939
      // 458: i2l
      // 459: ldc_w -475847298
      // 45c: i2l
      // 45d: lxor
      // 45e: l2i
      // 45f: imul
      // 460: ldc2_w -1875167620
      // 463: l2i
      // 464: ldc_w -616126696
      // 467: ixor
      // 468: isub
      // 469: ldc_w -571531332
      // 46c: i2l
      // 46d: ldc_w 319877869
      // 470: i2l
      // 471: lxor
      // 472: l2i
      // 473: imul
      // 474: ldc_w -195602644
      // 477: i2l
      // 478: ldc_w 187549287
      // 47b: i2l
      // 47c: lxor
      // 47d: l2i
      // 47e: invokestatic java/lang/Math.max (II)I
      // 481: ldc2_w 1818402450
      // 484: l2i
      // 485: ldc_w -881310823
      // 488: ixor
      // 489: isub
      // 48a: istore 6
      // 48c: goto 0cc
      // 48f: ldc2_w 1771723178
      // 492: l2i
      // 493: ldc_w 104780123
      // 496: ixor
      // 497: ldc_w -605170349
      // 49a: i2l
      // 49b: ldc_w 884703380
      // 49e: i2l
      // 49f: lxor
      // 4a0: l2i
      // 4a1: invokestatic java/lang/Math.max (II)I
      // 4a4: ldc_w -1772140541
      // 4a7: imul
      // 4a8: ldc2_w -156371588
      // 4ab: l2i
      // 4ac: ldc_w -1305650199
      // 4af: ixor
      // 4b0: isub
      // 4b1: istore 6
      // 4b3: goto 0cc
      // 4b6: ldc2_w 305019304
      // 4b9: l2i
      // 4ba: ldc_w 1746082373
      // 4bd: ixor
      // 4be: ldc_w -2049108906
      // 4c1: i2l
      // 4c2: ldc_w -520015999
      // 4c5: i2l
      // 4c6: lxor
      // 4c7: l2i
      // 4c8: ixor
      // 4c9: ldc_w 1431662725
      // 4cc: i2l
      // 4cd: ldc_w 1431662721
      // 4d0: i2l
      // 4d1: lxor
      // 4d2: l2i
      // 4d3: idiv
      // 4d4: ldc2_w -877838447
      // 4d7: l2i
      // 4d8: ldc_w -1807036964
      // 4db: ixor
      // 4dc: ixor
      // 4dd: istore 6
      // 4df: goto 0cc
      // 4e2: ldc_w 1873053937
      // 4e5: istore 6
      // 4e7: iload 6
      // 4e9: ldc2_w -384106709
      // 4ec: l2i
      // 4ed: ldc_w 2011933060
      // 4f0: ixor
      // 4f1: invokestatic com/nnpg/aliceclient/access/b/sH.P (II)I
      // 4f4: istore 6
      // 4f6: goto 0cc
      // 4f9: ldc2_w -1174404337
      // 4fc: l2i
      // 4fd: ldc_w -264931028
      // 500: ixor
      // 501: istore 6
      // 503: iload 6
      // 505: ldc2_w -2096527464
      // 508: l2i
      // 509: ldc_w 1333409610
      // 50c: ixor
      // 50d: invokestatic com/nnpg/aliceclient/access/b/sH.Q (II)I
      // 510: istore 6
      // 512: goto 0cc
      // 515: ldc2_w 947993628
      // 518: l2i
      // 519: ldc_w -1132492788
      // 51c: ixor
      // 51d: ldc2_w 1727452658
      // 520: l2i
      // 521: ldc_w 917042971
      // 524: ixor
      // 525: imul
      // 526: ldc2_w -493223712
      // 529: l2i
      // 52a: ldc_w -493223699
      // 52d: ixor
      // 52e: idiv
      // 52f: ldc2_w -1447984196
      // 532: l2i
      // 533: ldc_w 127556688
      // 536: ixor
      // 537: invokestatic java/lang/Math.max (II)I
      // 53a: ldc_w -844841075
      // 53d: i2l
      // 53e: ldc_w 1781262154
      // 541: i2l
      // 542: lxor
      // 543: l2i
      // 544: ixor
      // 545: istore 6
      // 547: goto 0cc
      // 54a: ldc_w -1688461358
      // 54d: i2l
      // 54e: ldc_w -781621775
      // 551: i2l
      // 552: lxor
      // 553: l2i
      // 554: istore 6
      // 556: iload 6
      // 558: ldc_w 602882249
      // 55b: i2l
      // 55c: ldc_w 167041857
      // 55f: i2l
      // 560: lxor
      // 561: l2i
      // 562: invokestatic com/nnpg/aliceclient/access/b/sH.R (II)I
      // 565: istore 6
      // 567: goto 0cc
      // 56a: ldc_w 642479859
      // 56d: i2l
      // 56e: ldc_w -139372344
      // 571: i2l
      // 572: lxor
      // 573: l2i
      // 574: ldc2_w -1710584869
      // 577: l2i
      // 578: ldc_w 1230713002
      // 57b: ixor
      // 57c: isub
      // 57d: ldc2_w 1756699359
      // 580: l2i
      // 581: ldc_w 1756699354
      // 584: ixor
      // 585: idiv
      // 586: ldc2_w -874714046
      // 589: l2i
      // 58a: ldc_w -1752114114
      // 58d: ixor
      // 58e: isub
      // 58f: istore 6
      // 591: goto 100
      // 594: ldc_w -391373536
      // 597: i2l
      // 598: ldc_w 1582498742
      // 59b: i2l
      // 59c: lxor
      // 59d: l2i
      // 59e: ldc2_w 2092664135
      // 5a1: l2i
      // 5a2: ldc_w -813082312
      // 5a5: ixor
      // 5a6: imul
      // 5a7: ldc_w -101735645
      // 5aa: i2l
      // 5ab: ldc_w -83639586
      // 5ae: i2l
      // 5af: lxor
      // 5b0: l2i
      // 5b1: isub
      // 5b2: istore 6
      // 5b4: goto 130
      // 5b7: ldc_w -481029308
      // 5ba: i2l
      // 5bb: ldc_w 1904272063
      // 5be: i2l
      // 5bf: lxor
      // 5c0: l2i
      // 5c1: istore 6
      // 5c3: iload 6
      // 5c5: ldc2_w 862614381
      // 5c8: l2i
      // 5c9: ldc_w 70532522
      // 5cc: ixor
      // 5cd: invokestatic com/nnpg/aliceclient/access/b/sH.S (II)I
      // 5d0: istore 6
      // 5d2: goto 118
      // try (24 -> 69): 692 null
      // try (70 -> 74): 692 null
   }

   @Override
   public Class<?> findClass(String param1) throws ClassNotFoundException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -2083064393
      // 003: l2i
      // 004: ldc_w 1513972474
      // 007: ixor
      // 008: ldc2_w 2091550782
      // 00b: l2i
      // 00c: ldc_w 2091550775
      // 00f: ixor
      // 010: idiv
      // 011: ldc_w 202172037
      // 014: i2l
      // 015: ldc_w 857832948
      // 018: i2l
      // 019: lxor
      // 01a: l2i
      // 01b: imul
      // 01c: ldc2_w -868951693
      // 01f: l2i
      // 020: ldc_w 420944316
      // 023: ixor
      // 024: iadd
      // 025: ldc2_w 203041041
      // 028: l2i
      // 029: ldc_w -1186590810
      // 02c: ixor
      // 02d: imul
      // 02e: ldc2_w 844203279
      // 031: l2i
      // 032: ldc_w -754582316
      // 035: ixor
      // 036: iadd
      // 037: istore 6
      // 039: goto 0fc
      // 03c: aload 0
      // 03d: getfield com/nnpg/aliceclient/access/b/rk.s Z
      // 040: ifeq 329
      // 043: goto 349
      // 046: new java/lang/ClassNotFoundException
      // 049: dup
      // 04a: new java/lang/StringBuilder
      // 04d: dup
      // 04e: invokespecial java/lang/StringBuilder.<init> ()V
      // 051: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 054: bipush 5
      // 055: aaload
      // 056: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 059: aload 1
      // 05a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 060: invokespecial java/lang/ClassNotFoundException.<init> (Ljava/lang/String;)V
      // 063: athrow
      // 064: aload 0
      // 065: getfield com/nnpg/aliceclient/access/b/rk.d Ljava/util/Map;
      // 068: aload 1
      // 069: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 06e: checkcast com/nnpg/aliceclient/access/b/hT
      // 071: astore 2
      // 072: aload 2
      // 073: ifnonnull 369
      // 076: goto 39e
      // 079: aload 0
      // 07a: aload 1
      // 07b: invokespecial java/lang/ClassLoader.findClass (Ljava/lang/String;)Ljava/lang/Class;
      // 07e: areturn
      // 07f: aconst_null
      // 080: astore 3
      // 081: goto 3bf
      // 084: aload 0
      // 085: aload 2
      // 086: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 089: aload 2
      // 08a: invokevirtual com/nnpg/aliceclient/access/b/hT.e ()I
      // 08d: invokevirtual com/nnpg/aliceclient/access/b/rk.g ([BI)V
      // 090: aload 2
      // 091: invokestatic com/nnpg/aliceclient/access/b/rk.j (Lcom/nnpg/aliceclient/access/b/hT;)[B
      // 094: astore 3
      // 095: aload 0
      // 096: aload 1
      // 097: aload 3
      // 098: ldc2_w 719335541
      // 09b: l2i
      // 09c: ldc_w 719335541
      // 09f: ixor
      // 0a0: aload 3
      // 0a1: arraylength
      // 0a2: invokevirtual com/nnpg/aliceclient/access/b/rk.defineClass (Ljava/lang/String;[BII)Ljava/lang/Class;
      // 0a5: astore 4
      // 0a7: goto 3dd
      // 0aa: aload 3
      // 0ab: ifnull 418
      // 0ae: goto 439
      // 0b1: aload 3
      // 0b2: ldc_w -1241938614
      // 0b5: i2l
      // 0b6: ldc_w -1241938614
      // 0b9: i2l
      // 0ba: lxor
      // 0bb: l2i
      // 0bc: invokestatic java/util/Arrays.fill ([BB)V
      // 0bf: goto 45c
      // 0c2: aload 2
      // 0c3: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 0c6: aload 4
      // 0c8: areturn
      // 0c9: astore 4
      // 0cb: new java/lang/ClassNotFoundException
      // 0ce: dup
      // 0cf: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0d2: bipush 4
      // 0d3: aaload
      // 0d4: aload 4
      // 0d6: invokespecial java/lang/ClassNotFoundException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0d9: athrow
      // 0da: astore 5
      // 0dc: goto 47d
      // 0df: aload 3
      // 0e0: ifnull 4ad
      // 0e3: goto 4c9
      // 0e6: aload 3
      // 0e7: ldc2_w 383360411
      // 0ea: l2i
      // 0eb: ldc_w 383360411
      // 0ee: ixor
      // 0ef: invokestatic java/util/Arrays.fill ([BB)V
      // 0f2: goto 4e7
      // 0f5: aload 2
      // 0f6: invokestatic com/nnpg/aliceclient/access/b/rk.A (Lcom/nnpg/aliceclient/access/b/hT;)V
      // 0f9: aload 5
      // 0fb: athrow
      // 0fc: iload 6
      // 0fe: tableswitch -194 503908366 503908369 -184 -194 -154 194
      // 11c: iload 6
      // 11e: tableswitch -165 -1833787446 -1833787444 176 -165 -159
      // 138: iload 6
      // 13a: tableswitch -182 2093041152 2093041153 -182 154
      // 150: iload 6
      // 152: tableswitch -168 1482429132 1482429135 -144 165 -161 -168
      // 170: iload 6
      // 172: tableswitch -169 -1057980006 -1057980005 323 -169
      // 188: iload 6
      // 18a: tableswitch -176 -189843990 -189843989 -176 379
      // 1a0: iload 6
      // 1a2: tableswitch -195 -570707381 -570707378 -188 -195 -173 358
      // 1c0: ldc2_w 1916685551
      // 1c3: l2i
      // 1c4: ldc_w 1916685549
      // 1c7: ixor
      // 1c8: invokestatic com/nnpg/aliceclient/access/b/wk.i (I)F
      // 1cb: pop
      // 1cc: aconst_null
      // 1cd: areturn
      // 1ce: invokestatic com/nnpg/aliceclient/access/b/vZ.values ()[Lcom/nnpg/aliceclient/access/b/vZ;
      // 1d1: pop
      // 1d2: aconst_null
      // 1d3: areturn
      // 1d4: nop
      // 1d5: invokestatic com/nnpg/aliceclient/access/b/mJ.a ()Z
      // 1d8: pop
      // 1d9: ldc_w 1925128875
      // 1dc: i2l
      // 1dd: ldc_w -1010771992
      // 1e0: i2l
      // 1e1: lxor
      // 1e2: l2i
      // 1e3: istore 6
      // 1e5: iload 6
      // 1e7: ldc2_w -875876351
      // 1ea: l2i
      // 1eb: ldc_w -229613195
      // 1ee: ixor
      // 1ef: invokestatic com/nnpg/aliceclient/access/b/sH.bH (II)I
      // 1f2: istore 6
      // 1f4: goto 138
      // 1f7: nop
      // 1f8: ldc_w -2125802284
      // 1fb: i2l
      // 1fc: ldc_w -2125802284
      // 1ff: i2l
      // 200: lxor
      // 201: l2i
      // 202: ldc2_w -1497147945
      // 205: l2i
      // 206: ldc_w -1497147946
      // 209: ixor
      // 20a: ldc_w -924449230
      // 20d: i2l
      // 20e: ldc_w -924449229
      // 211: i2l
      // 212: lxor
      // 213: l2i
      // 214: ldc2_w -1135431485
      // 217: l2i
      // 218: ldc_w -1135431486
      // 21b: ixor
      // 21c: ldc_w -2025896543
      // 21f: i2l
      // 220: ldc_w -2025896543
      // 223: i2l
      // 224: lxor
      // 225: l2i
      // 226: ldc2_w -538507131
      // 229: l2i
      // 22a: ldc_w -538507132
      // 22d: ixor
      // 22e: invokestatic com/nnpg/aliceclient/access/b/nV.g (ZZZZZZ)I
      // 231: pop
      // 232: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 235: bipush 6
      // 237: aaload
      // 238: bipush 32
      // 23a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23d: ldc2_w -6496681944807488874
      // 240: lxor
      // 241: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 244: ldc_w -1191210632
      // 247: i2l
      // 248: ldc_w 125800824
      // 24b: i2l
      // 24c: lxor
      // 24d: l2i
      // 24e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 251: ldc2_w -1595534839
      // 254: l2i
      // 255: ldc_w -500297207
      // 258: ixor
      // 259: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 25c: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 25f: bipush 3
      // 260: aaload
      // 261: bipush 32
      // 263: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 266: ldc2_w -4039567315104585048
      // 269: lxor
      // 26a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 26d: invokestatic com/nnpg/aliceclient/access/b/ei.d (DFFD)Z
      // 270: pop
      // 271: ldc2_w -1417623121
      // 274: l2i
      // 275: ldc_w -1343172159
      // 278: ixor
      // 279: ldc2_w -1453401533
      // 27c: l2i
      // 27d: ldc_w -1153681952
      // 280: ixor
      // 281: iadd
      // 282: ldc_w -1508891591
      // 285: i2l
      // 286: ldc_w 2032448371
      // 289: i2l
      // 28a: lxor
      // 28b: l2i
      // 28c: invokestatic java/lang/Math.max (II)I
      // 28f: ldc_w 1233894512
      // 292: i2l
      // 293: ldc_w 2022941859
      // 296: i2l
      // 297: lxor
      // 298: l2i
      // 299: isub
      // 29a: ldc_w -1087832930
      // 29d: i2l
      // 29e: ldc_w 554381759
      // 2a1: i2l
      // 2a2: lxor
      // 2a3: l2i
      // 2a4: isub
      // 2a5: ldc_w 355132827
      // 2a8: i2l
      // 2a9: ldc_w 890565743
      // 2ac: i2l
      // 2ad: lxor
      // 2ae: l2i
      // 2af: ixor
      // 2b0: istore 6
      // 2b2: goto 150
      // 2b5: nop
      // 2b6: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2b9: bipush 7
      // 2bb: aaload
      // 2bc: bipush 32
      // 2be: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c1: ldc2_w 1183874084281578583
      // 2c4: lxor
      // 2c5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2c8: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2cb: bipush 8
      // 2cd: aaload
      // 2ce: bipush 32
      // 2d0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2d3: ldc2_w -5343818724770006460
      // 2d6: lxor
      // 2d7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2da: ldc2_w -634675830
      // 2dd: l2i
      // 2de: ldc_w 634675829
      // 2e1: ixor
      // 2e2: ldc2_w 1527804454
      // 2e5: l2i
      // 2e6: ldc_w -1527804451
      // 2e9: ixor
      // 2ea: ldc_w 118014718
      // 2ed: i2l
      // 2ee: ldc_w -118014714
      // 2f1: i2l
      // 2f2: lxor
      // 2f3: l2i
      // 2f4: ldc_w -209893947
      // 2f7: i2l
      // 2f8: ldc_w -209893937
      // 2fb: i2l
      // 2fc: lxor
      // 2fd: l2i
      // 2fe: invokestatic com/nnpg/aliceclient/access/b/kx.h (DDIIII)I
      // 301: pop
      // 302: goto 0c9
      // 305: pop
      // 306: aconst_null
      // 307: areturn
      // 308: nop
      // 309: invokestatic com/nnpg/aliceclient/utils/DamageUtils.model ()Lcom/nnpg/aliceclient/utils/DamageUtils$Model;
      // 30c: pop
      // 30d: ldc2_w -310307344
      // 310: l2i
      // 311: ldc_w 172199380
      // 314: ixor
      // 315: istore 6
      // 317: iload 6
      // 319: ldc2_w 1931822675
      // 31c: l2i
      // 31d: ldc_w -452700588
      // 320: ixor
      // 321: invokestatic com/nnpg/aliceclient/access/b/sH.bI (II)I
      // 324: istore 6
      // 326: goto 1a0
      // 329: ldc_w 2051544621
      // 32c: i2l
      // 32d: ldc_w 1201969410
      // 330: i2l
      // 331: lxor
      // 332: l2i
      // 333: istore 6
      // 335: iload 6
      // 337: ldc_w -79103745
      // 33a: i2l
      // 33b: ldc_w -573361751
      // 33e: i2l
      // 33f: lxor
      // 340: l2i
      // 341: invokestatic com/nnpg/aliceclient/access/b/sH.bJ (II)I
      // 344: istore 6
      // 346: goto 0fc
      // 349: ldc_w 1887743772
      // 34c: i2l
      // 34d: ldc_w 426804031
      // 350: i2l
      // 351: lxor
      // 352: l2i
      // 353: istore 6
      // 355: iload 6
      // 357: ldc_w 655682146
      // 35a: i2l
      // 35b: ldc_w 878865461
      // 35e: i2l
      // 35f: lxor
      // 360: l2i
      // 361: invokestatic com/nnpg/aliceclient/access/b/sH.bK (II)I
      // 364: istore 6
      // 366: goto 0fc
      // 369: ldc2_w 609452172
      // 36c: l2i
      // 36d: ldc_w 1401449672
      // 370: ixor
      // 371: ldc2_w 859263853
      // 374: l2i
      // 375: ldc_w -1719978814
      // 378: ixor
      // 379: imul
      // 37a: ldc_w -47431439
      // 37d: i2l
      // 37e: ldc_w 1805469563
      // 381: i2l
      // 382: lxor
      // 383: l2i
      // 384: isub
      // 385: ldc2_w -611235019
      // 388: l2i
      // 389: ldc_w -1143406054
      // 38c: ixor
      // 38d: invokestatic java/lang/Math.max (II)I
      // 390: ldc2_w 610699371
      // 393: l2i
      // 394: ldc_w -694395256
      // 397: ixor
      // 398: ixor
      // 399: istore 6
      // 39b: goto 11c
      // 39e: ldc2_w 1065014368
      // 3a1: l2i
      // 3a2: ldc_w -1329211065
      // 3a5: ixor
      // 3a6: ldc_w 1967648629
      // 3a9: i2l
      // 3aa: ldc_w -1401258052
      // 3ad: i2l
      // 3ae: lxor
      // 3af: l2i
      // 3b0: ixor
      // 3b1: ldc2_w 1559269207
      // 3b4: l2i
      // 3b5: ldc_w -1623232140
      // 3b8: ixor
      // 3b9: isub
      // 3ba: istore 6
      // 3bc: goto 11c
      // 3bf: ldc_w -1681291044
      // 3c2: i2l
      // 3c3: ldc_w 1231293479
      // 3c6: i2l
      // 3c7: lxor
      // 3c8: l2i
      // 3c9: istore 6
      // 3cb: iload 6
      // 3cd: ldc2_w -1377057640
      // 3d0: l2i
      // 3d1: ldc_w 1358037843
      // 3d4: ixor
      // 3d5: invokestatic com/nnpg/aliceclient/access/b/sH.bL (II)I
      // 3d8: istore 6
      // 3da: goto 138
      // 3dd: ldc_w 511581698
      // 3e0: i2l
      // 3e1: ldc_w 831125563
      // 3e4: i2l
      // 3e5: lxor
      // 3e6: l2i
      // 3e7: ldc2_w -1461752574
      // 3ea: l2i
      // 3eb: ldc_w 1936722767
      // 3ee: ixor
      // 3ef: isub
      // 3f0: ldc_w -1654693767
      // 3f3: i2l
      // 3f4: ldc_w 1594040738
      // 3f7: i2l
      // 3f8: lxor
      // 3f9: l2i
      // 3fa: iadd
      // 3fb: ldc_w 300290178
      // 3fe: i2l
      // 3ff: ldc_w 1992675590
      // 402: i2l
      // 403: lxor
      // 404: l2i
      // 405: invokestatic java/lang/Math.max (II)I
      // 408: ldc_w -1890409073
      // 40b: i2l
      // 40c: ldc_w -2120938694
      // 40f: i2l
      // 410: lxor
      // 411: l2i
      // 412: isub
      // 413: istore 6
      // 415: goto 150
      // 418: ldc_w 679357925
      // 41b: i2l
      // 41c: ldc_w 2069284168
      // 41f: i2l
      // 420: lxor
      // 421: l2i
      // 422: ldc2_w -1307907388
      // 425: l2i
      // 426: ldc_w -746615362
      // 429: ixor
      // 42a: iadd
      // 42b: ldc2_w 1243368872
      // 42e: l2i
      // 42f: ldc_w -1495396541
      // 432: ixor
      // 433: ixor
      // 434: istore 6
      // 436: goto 150
      // 439: ldc_w 376175021
      // 43c: i2l
      // 43d: ldc_w 1381542416
      // 440: i2l
      // 441: lxor
      // 442: l2i
      // 443: ldc2_w -1517121953
      // 446: l2i
      // 447: ldc_w -1517121961
      // 44a: ixor
      // 44b: idiv
      // 44c: ldc_w 299819307
      // 44f: i2l
      // 450: ldc_w 1577798012
      // 453: i2l
      // 454: lxor
      // 455: l2i
      // 456: iadd
      // 457: istore 6
      // 459: goto 150
      // 45c: ldc2_w 949873591
      // 45f: l2i
      // 460: ldc_w 1807024922
      // 463: ixor
      // 464: ldc2_w 900175167
      // 467: l2i
      // 468: ldc_w 1423110725
      // 46b: ixor
      // 46c: iadd
      // 46d: ldc_w -417748344
      // 470: i2l
      // 471: ldc_w 198961251
      // 474: i2l
      // 475: lxor
      // 476: l2i
      // 477: ixor
      // 478: istore 6
      // 47a: goto 150
      // 47d: ldc_w -1984098900
      // 480: i2l
      // 481: ldc_w -548775680
      // 484: i2l
      // 485: lxor
      // 486: l2i
      // 487: ldc_w -80238966
      // 48a: i2l
      // 48b: ldc_w 591780569
      // 48e: i2l
      // 48f: lxor
      // 490: l2i
      // 491: imul
      // 492: ldc_w -782965831
      // 495: i2l
      // 496: ldc_w -1311864389
      // 499: i2l
      // 49a: lxor
      // 49b: l2i
      // 49c: ixor
      // 49d: ldc_w 1720885482
      // 4a0: i2l
      // 4a1: ldc_w 1278781548
      // 4a4: i2l
      // 4a5: lxor
      // 4a6: l2i
      // 4a7: iadd
      // 4a8: istore 6
      // 4aa: goto 1a0
      // 4ad: ldc2_w 67050960
      // 4b0: l2i
      // 4b1: ldc_w -2140175030
      // 4b4: ixor
      // 4b5: istore 6
      // 4b7: iload 6
      // 4b9: ldc2_w 236751604
      // 4bc: l2i
      // 4bd: ldc_w -1088683637
      // 4c0: ixor
      // 4c1: invokestatic com/nnpg/aliceclient/access/b/sH.bM (II)I
      // 4c4: istore 6
      // 4c6: goto 1a0
      // 4c9: ldc2_w 1462237882
      // 4cc: l2i
      // 4cd: ldc_w 221403293
      // 4d0: ixor
      // 4d1: istore 6
      // 4d3: iload 6
      // 4d5: ldc_w 1329381484
      // 4d8: i2l
      // 4d9: ldc_w 109762075
      // 4dc: i2l
      // 4dd: lxor
      // 4de: l2i
      // 4df: invokestatic com/nnpg/aliceclient/access/b/sH.bN (II)I
      // 4e2: istore 6
      // 4e4: goto 1a0
      // 4e7: ldc_w 204288978
      // 4ea: i2l
      // 4eb: ldc_w -1883395256
      // 4ee: i2l
      // 4ef: lxor
      // 4f0: l2i
      // 4f1: istore 6
      // 4f3: iload 6
      // 4f5: ldc2_w -626989741
      // 4f8: l2i
      // 4f9: ldc_w 1418689309
      // 4fc: ixor
      // 4fd: invokestatic com/nnpg/aliceclient/access/b/sH.bO (II)I
      // 500: istore 6
      // 502: goto 1a0
      // 505: ldc_w -198120241
      // 508: i2l
      // 509: ldc_w 1297532346
      // 50c: i2l
      // 50d: lxor
      // 50e: l2i
      // 50f: ldc2_w -340448860
      // 512: l2i
      // 513: ldc_w -77456639
      // 516: ixor
      // 517: invokestatic java/lang/Math.max (II)I
      // 51a: ldc2_w 1425450254
      // 51d: l2i
      // 51e: ldc_w 1425450244
      // 521: ixor
      // 522: idiv
      // 523: ldc2_w 1958442118
      // 526: l2i
      // 527: ldc_w -1966537888
      // 52a: ixor
      // 52b: invokestatic java/lang/Math.max (II)I
      // 52e: ldc_w -662899806
      // 531: i2l
      // 532: ldc_w 421751955
      // 535: i2l
      // 536: lxor
      // 537: l2i
      // 538: ixor
      // 539: istore 6
      // 53b: goto 170
      // 53e: ldc_w -1721719477
      // 541: i2l
      // 542: ldc_w 602172464
      // 545: i2l
      // 546: lxor
      // 547: l2i
      // 548: ldc2_w -466372193
      // 54b: l2i
      // 54c: ldc_w -193733540
      // 54f: ixor
      // 550: ixor
      // 551: ldc_w 1811606758
      // 554: i2l
      // 555: ldc_w 900799027
      // 558: i2l
      // 559: lxor
      // 55a: l2i
      // 55b: ixor
      // 55c: ldc_w 171505115
      // 55f: i2l
      // 560: ldc_w 170340006
      // 563: i2l
      // 564: lxor
      // 565: l2i
      // 566: iadd
      // 567: istore 6
      // 569: goto 188
      // try (67 -> 88): 591 java/io/IOException
      // try (67 -> 88): 621 null
      // try (104 -> 115): 621 null
   }

   @Override
   public InputStream getResourceAsStream(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -541165253
      // 003: l2i
      // 004: ldc_w -503200489
      // 007: ixor
      // 008: ldc2_w 402541085
      // 00b: l2i
      // 00c: ldc_w 895651189
      // 00f: ixor
      // 010: isub
      // 011: ldc_w -626927690
      // 014: i2l
      // 015: ldc_w -1753160323
      // 018: i2l
      // 019: lxor
      // 01a: l2i
      // 01b: isub
      // 01c: istore 9
      // 01e: goto 125
      // 021: aload 0
      // 022: getfield com/nnpg/aliceclient/access/b/rk.s Z
      // 025: ifeq 383
      // 028: goto 3c1
      // 02b: aconst_null
      // 02c: areturn
      // 02d: aload 1
      // 02e: ifnull 3e1
      // 031: goto 418
      // 034: aload 1
      // 035: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 038: bipush 75
      // 03a: aaload
      // 03b: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 03e: ifeq 42f
      // 041: goto 44d
      // 044: aload 1
      // 045: ldc_w -660817084
      // 048: i2l
      // 049: ldc_w -660817083
      // 04c: i2l
      // 04d: lxor
      // 04e: l2i
      // 04f: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 052: goto 46b
      // 055: aload 1
      // 056: goto 49e
      // 059: astore 2
      // 05a: aload 2
      // 05b: ifnull 4bc
      // 05e: goto 4db
      // 061: aload 2
      // 062: invokevirtual java/lang/String.isEmpty ()Z
      // 065: ifne 500
      // 068: goto 523
      // 06b: aload 2
      // 06c: invokestatic com/nnpg/aliceclient/access/b/rk.w (Ljava/lang/String;)Z
      // 06f: ifeq 561
      // 072: goto 59a
      // 075: aload 2
      // 076: goto 5ba
      // 079: aload 2
      // 07a: invokestatic com/nnpg/aliceclient/access/b/rk.x (Ljava/lang/String;)Ljava/lang/String;
      // 07d: goto 5f1
      // 080: astore 3
      // 081: aload 0
      // 082: getfield com/nnpg/aliceclient/access/b/rk.e Ljava/util/Map;
      // 085: aload 3
      // 086: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 08b: checkcast com/nnpg/aliceclient/access/b/hT
      // 08e: astore 4
      // 090: aload 4
      // 092: ifnull 628
      // 095: goto 646
      // 098: aload 4
      // 09a: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 09d: aload 4
      // 09f: invokevirtual com/nnpg/aliceclient/access/b/hT.a ()[B
      // 0a2: arraylength
      // 0a3: invokestatic java/util/Arrays.copyOf ([BI)[B
      // 0a6: astore 5
      // 0a8: aload 0
      // 0a9: aload 5
      // 0ab: aload 4
      // 0ad: invokevirtual com/nnpg/aliceclient/access/b/hT.e ()I
      // 0b0: invokevirtual com/nnpg/aliceclient/access/b/rk.g ([BI)V
      // 0b3: new com/nnpg/aliceclient/access/b/hT
      // 0b6: dup
      // 0b7: aload 5
      // 0b9: aload 4
      // 0bb: invokevirtual com/nnpg/aliceclient/access/b/hT.b ()I
      // 0be: aload 4
      // 0c0: invokevirtual com/nnpg/aliceclient/access/b/hT.c ()I
      // 0c3: aload 4
      // 0c5: invokevirtual com/nnpg/aliceclient/access/b/hT.d ()J
      // 0c8: aload 4
      // 0ca: invokevirtual com/nnpg/aliceclient/access/b/hT.e ()I
      // 0cd: invokespecial com/nnpg/aliceclient/access/b/hT.<init> ([BIIJI)V
      // 0d0: astore 6
      // 0d2: goto 664
      // 0d5: new java/io/ByteArrayInputStream
      // 0d8: dup
      // 0d9: aload 6
      // 0db: invokestatic com/nnpg/aliceclient/access/b/rk.j (Lcom/nnpg/aliceclient/access/b/hT;)[B
      // 0de: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 0e1: astore 7
      // 0e3: goto 680
      // 0e6: aload 5
      // 0e8: ldc2_w 304606920
      // 0eb: l2i
      // 0ec: ldc_w 304606920
      // 0ef: ixor
      // 0f0: invokestatic java/util/Arrays.fill ([BB)V
      // 0f3: aload 7
      // 0f5: areturn
      // 0f6: astore 7
      // 0f8: new java/lang/IllegalStateException
      // 0fb: dup
      // 0fc: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 0ff: bipush 76
      // 101: aaload
      // 102: aload 7
      // 104: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 107: athrow
      // 108: astore 8
      // 10a: goto 69e
      // 10d: aload 5
      // 10f: ldc_w 1043411828
      // 112: i2l
      // 113: ldc_w 1043411828
      // 116: i2l
      // 117: lxor
      // 118: l2i
      // 119: invokestatic java/util/Arrays.fill ([BB)V
      // 11c: aload 8
      // 11e: athrow
      // 11f: aload 0
      // 120: aload 1
      // 121: invokespecial java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 124: areturn
      // 125: iload 9
      // 127: tableswitch -262 -838745613 -838745607 -250 -243 -252 -210 273 -227 -262
      // 150: iload 9
      // 152: tableswitch -249 120768931 120768932 299 -249
      // 168: iload 9
      // 16a: tableswitch -265 -597444898 -597444893 -255 -75 -241 279 -245 -265
      // 190: iload 9
      // 192: tableswitch -274 -1832357103 -1832357102 -274 235
      // 1a8: iload 9
      // 1aa: tableswitch -274 464367243 464367244 269 -274
      // 1c0: iload 9
      // 1c2: tableswitch -237 1821688685 1821688686 -237 289
      // 1d8: iload 9
      // 1da: tableswitch -244 146923046 146923047 268 -244
      // 1f0: iload 9
      // 1f2: tableswitch -252 1446169034 1446169035 -252 365
      // 208: iload 9
      // 20a: tableswitch -258 421932031 421932032 344 -258
      // 220: iload 9
      // 222: tableswitch -277 1205267490 1205267491 323 -277
      // 238: nop
      // 239: ldc2_w 607629685
      // 23c: l2i
      // 23d: ldc_w 607629684
      // 240: ixor
      // 241: invokestatic com/nnpg/aliceclient/access/b/U.d (I)Z
      // 244: pop
      // 245: ldc2_w -1082855210
      // 248: l2i
      // 249: ldc_w -1082855210
      // 24c: ixor
      // 24d: invokestatic com/nnpg/aliceclient/bridge/NoSlowBridge.forceInteractSneak (Z)Z
      // 250: pop
      // 251: ldc_w 1265833225
      // 254: i2l
      // 255: ldc_w 1852907684
      // 258: i2l
      // 259: lxor
      // 25a: l2i
      // 25b: ldc2_w -899435822
      // 25e: l2i
      // 25f: ldc_w 1153797175
      // 262: ixor
      // 263: isub
      // 264: ldc_w -292626472
      // 267: i2l
      // 268: ldc_w -1903937228
      // 26b: i2l
      // 26c: lxor
      // 26d: l2i
      // 26e: iadd
      // 26f: ldc2_w 1038140225
      // 272: l2i
      // 273: ldc_w -2097105483
      // 276: ixor
      // 277: iadd
      // 278: istore 9
      // 27a: goto 125
      // 27d: nop
      // 27e: pop
      // 27f: aconst_null
      // 280: athrow
      // 281: nop
      // 282: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 285: bipush 73
      // 287: aaload
      // 288: bipush 32
      // 28a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 28d: ldc2_w 908340183448678450
      // 290: lxor
      // 291: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 294: ldc_w 1537496192
      // 297: i2l
      // 298: ldc_w 1537496200
      // 29b: i2l
      // 29c: lxor
      // 29d: l2i
      // 29e: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2a1: bipush 72
      // 2a3: aaload
      // 2a4: bipush 32
      // 2a6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a9: ldc2_w 1915295121073179238
      // 2ac: lxor
      // 2ad: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2b0: invokestatic com/nnpg/aliceclient/access/b/tM.m (DID)Z
      // 2b3: pop
      // 2b4: goto 075
      // 2b7: ldc2_w 564104483
      // 2ba: l2i
      // 2bb: ldc_w 564104227
      // 2be: ixor
      // 2bf: ldc2_w -736714313
      // 2c2: l2i
      // 2c3: ldc_w 736714312
      // 2c6: ixor
      // 2c7: ldc2_w -1376679038
      // 2ca: l2i
      // 2cb: ldc_w -1376679040
      // 2ce: ixor
      // 2cf: invokestatic com/nnpg/aliceclient/access/b/kF.k (III)I
      // 2d2: pop
      // 2d3: ldc_w 2135208888
      // 2d6: i2l
      // 2d7: ldc_w 2135208888
      // 2da: i2l
      // 2db: lxor
      // 2dc: l2i
      // 2dd: invokestatic com/nnpg/aliceclient/access/b/rp.t (I)Z
      // 2e0: pop
      // 2e1: aconst_null
      // 2e2: areturn
      // 2e3: nop
      // 2e4: aconst_null
      // 2e5: athrow
      // 2e6: nop
      // 2e7: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2ea: bipush 77
      // 2ec: aaload
      // 2ed: bipush 32
      // 2ef: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2f2: ldc2_w 6858642726040321820
      // 2f5: lxor
      // 2f6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f9: getstatic com/nnpg/aliceclient/access/b/rk.u [Ljava/lang/String;
      // 2fc: bipush 74
      // 2fe: aaload
      // 2ff: bipush 32
      // 301: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 304: ldc2_w 5928155959347565685
      // 307: lxor
      // 308: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 30b: ldc2_w -1214117529
      // 30e: l2i
      // 30f: ldc_w 1214117528
      // 312: ixor
      // 313: ldc_w -1291139417
      // 316: i2l
      // 317: ldc_w -1291139417
      // 31a: i2l
      // 31b: lxor
      // 31c: l2i
      // 31d: ldc2_w -1830524602
      // 320: l2i
      // 321: ldc_w -1830524638
      // 324: ixor
      // 325: ldc2_w -1378830949
      // 328: l2i
      // 329: ldc_w 1378830947
      // 32c: ixor
      // 32d: ldc_w -1071213546
      // 330: i2l
      // 331: ldc_w -1071213552
      // 334: i2l
      // 335: lxor
      // 336: l2i
      // 337: ldc2_w -1558864247
      // 33a: l2i
      // 33b: ldc_w -1558864249
      // 33e: ixor
      // 33f: invokestatic com/nnpg/aliceclient/access/b/ai.r (DDIIIIII)[I
      // 342: pop
      // 343: ldc2_w -1343929836
      // 346: l2i
      // 347: ldc_w 210253944
      // 34a: ixor
      // 34b: istore 9
      // 34d: iload 9
      // 34f: ldc2_w -806964353
      // 352: l2i
      // 353: ldc_w -1566977533
      // 356: ixor
      // 357: invokestatic com/nnpg/aliceclient/access/b/sH.ch (II)I
      // 35a: istore 9
      // 35c: goto 1d8
      // 35f: pop
      // 360: aconst_null
      // 361: areturn
      // 362: pop
      // 363: aconst_null
      // 364: areturn
      // 365: nop
      // 366: invokestatic com/nnpg/aliceclient/access/b/oY.a ()Z
      // 369: pop
      // 36a: ldc_w -1820526703
      // 36d: istore 9
      // 36f: iload 9
      // 371: ldc_w -164670374
      // 374: i2l
      // 375: ldc_w -1858125967
      // 378: i2l
      // 379: lxor
      // 37a: l2i
      // 37b: invokestatic com/nnpg/aliceclient/access/b/sH.ci (II)I
      // 37e: istore 9
      // 380: goto 220
      // 383: ldc2_w -1123128933
      // 386: l2i
      // 387: ldc_w 1224279533
      // 38a: ixor
      // 38b: ldc2_w -622660985
      // 38e: l2i
      // 38f: ldc_w 1255469301
      // 392: ixor
      // 393: invokestatic java/lang/Math.max (II)I
      // 396: ldc2_w -1645487935
      // 399: l2i
      // 39a: ldc_w -1645487924
      // 39d: ixor
      // 39e: idiv
      // 39f: ldc_w -711624235
      // 3a2: i2l
      // 3a3: ldc_w 88689810
      // 3a6: i2l
      // 3a7: lxor
      // 3a8: l2i
      // 3a9: iadd
      // 3aa: ldc2_w 536567841
      // 3ad: l2i
      // 3ae: ldc_w -138236306
      // 3b1: ixor
      // 3b2: imul
      // 3b3: ldc2_w 557056087
      // 3b6: l2i
      // 3b7: ldc_w -1799588561
      // 3ba: ixor
      // 3bb: iadd
      // 3bc: istore 9
      // 3be: goto 125
      // 3c1: ldc_w 617123294
      // 3c4: i2l
      // 3c5: ldc_w -274177198
      // 3c8: i2l
      // 3c9: lxor
      // 3ca: l2i
      // 3cb: istore 9
      // 3cd: iload 9
      // 3cf: ldc_w -248225929
      // 3d2: i2l
      // 3d3: ldc_w 1136013808
      // 3d6: i2l
      // 3d7: lxor
      // 3d8: l2i
      // 3d9: invokestatic com/nnpg/aliceclient/access/b/sH.cj (II)I
      // 3dc: istore 9
      // 3de: goto 125
      // 3e1: ldc_w -1818990797
      // 3e4: i2l
      // 3e5: ldc_w -1848725147
      // 3e8: i2l
      // 3e9: lxor
      // 3ea: l2i
      // 3eb: ldc2_w 79197245
      // 3ee: l2i
      // 3ef: ldc_w -1599073101
      // 3f2: ixor
      // 3f3: ixor
      // 3f4: ldc2_w -1786749052
      // 3f7: l2i
      // 3f8: ldc_w -1732270215
      // 3fb: ixor
      // 3fc: invokestatic java/lang/Math.max (II)I
      // 3ff: ldc_w 1791618208
      // 402: i2l
      // 403: ldc_w 772998017
      // 406: i2l
      // 407: lxor
      // 408: l2i
      // 409: imul
      // 40a: ldc2_w -1655725230
      // 40d: l2i
      // 40e: ldc_w 1097607925
      // 411: ixor
      // 412: isub
      // 413: istore 9
      // 415: goto 125
      // 418: ldc_w -1809130563
      // 41b: istore 9
      // 41d: iload 9
      // 41f: ldc2_w 201404970
      // 422: l2i
      // 423: ldc_w -1775562328
      // 426: ixor
      // 427: invokestatic com/nnpg/aliceclient/access/b/sH.ck (II)I
      // 42a: istore 9
      // 42c: goto 125
      // 42f: ldc2_w 206118609
      // 432: l2i
      // 433: ldc_w 236177543
      // 436: ixor
      // 437: istore 9
      // 439: iload 9
      // 43b: ldc_w -876057914
      // 43e: i2l
      // 43f: ldc_w -35222164
      // 442: i2l
      // 443: lxor
      // 444: l2i
      // 445: invokestatic com/nnpg/aliceclient/access/b/sH.cl (II)I
      // 448: istore 9
      // 44a: goto 125
      // 44d: ldc_w 1853969240
      // 450: i2l
      // 451: ldc_w 1172904456
      // 454: i2l
      // 455: lxor
      // 456: l2i
      // 457: istore 9
      // 459: iload 9
      // 45b: ldc2_w -1331872244
      // 45e: l2i
      // 45f: ldc_w 2105598396
      // 462: ixor
      // 463: invokestatic com/nnpg/aliceclient/access/b/sH.cm (II)I
      // 466: istore 9
      // 468: goto 125
      // 46b: ldc2_w -1755497616
      // 46e: l2i
      // 46f: ldc_w -551669487
      // 472: ixor
      // 473: ldc2_w 1841372977
      // 476: l2i
      // 477: ldc_w -1339712980
      // 47a: ixor
      // 47b: isub
      // 47c: ldc2_w 1355868109
      // 47f: l2i
      // 480: ldc_w 1355868104
      // 483: ixor
      // 484: idiv
      // 485: ldc2_w 1781209662
      // 488: l2i
      // 489: ldc_w 1008611107
      // 48c: ixor
      // 48d: imul
      // 48e: ldc_w 114476304
      // 491: i2l
      // 492: ldc_w 2063135913
      // 495: i2l
      // 496: lxor
      // 497: l2i
      // 498: iadd
      // 499: istore 9
      // 49b: goto 150
      // 49e: ldc2_w -1646966705
      // 4a1: l2i
      // 4a2: ldc_w -711572946
      // 4a5: ixor
      // 4a6: istore 9
      // 4a8: iload 9
      // 4aa: ldc_w -1701080393
      // 4ad: i2l
      // 4ae: ldc_w 882183185
      // 4b1: i2l
      // 4b2: lxor
      // 4b3: l2i
      // 4b4: invokestatic com/nnpg/aliceclient/access/b/sH.cn (II)I
      // 4b7: istore 9
      // 4b9: goto 150
      // 4bc: ldc2_w 1976136089
      // 4bf: l2i
      // 4c0: ldc_w -1865244063
      // 4c3: ixor
      // 4c4: ldc2_w -2020813586
      // 4c7: l2i
      // 4c8: ldc_w -2020813587
      // 4cb: ixor
      // 4cc: idiv
      // 4cd: ldc2_w -11189578
      // 4d0: l2i
      // 4d1: ldc_w -437203585
      // 4d4: ixor
      // 4d5: isub
      // 4d6: istore 9
      // 4d8: goto 168
      // 4db: ldc_w 301561571
      // 4de: i2l
      // 4df: ldc_w -479394800
      // 4e2: i2l
      // 4e3: lxor
      // 4e4: l2i
      // 4e5: ldc_w 1149874914
      // 4e8: i2l
      // 4e9: ldc_w -2038497955
      // 4ec: i2l
      // 4ed: lxor
      // 4ee: l2i
      // 4ef: iadd
      // 4f0: ldc_w -1511039628
      // 4f3: i2l
      // 4f4: ldc_w -871945947
      // 4f7: i2l
      // 4f8: lxor
      // 4f9: l2i
      // 4fa: ixor
      // 4fb: istore 9
      // 4fd: goto 168
      // 500: ldc_w 764937307
      // 503: i2l
      // 504: ldc_w -930883677
      // 507: i2l
      // 508: lxor
      // 509: l2i
      // 50a: ldc_w 2080029275
      // 50d: i2l
      // 50e: ldc_w 2080029272
      // 511: i2l
      // 512: lxor
      // 513: l2i
      // 514: idiv
      // 515: ldc2_w 2127095923
      // 518: l2i
      // 519: ldc_w 1684891578
      // 51c: ixor
      // 51d: isub
      // 51e: istore 9
      // 520: goto 168
      // 523: ldc2_w 1864259116
      // 526: l2i
      // 527: ldc_w -1513500731
      // 52a: ixor
      // 52b: ldc2_w -1782105213
      // 52e: l2i
      // 52f: ldc_w -1531901845
      // 532: ixor
      // 533: iadd
      // 534: ldc2_w -1427593950
      // 537: l2i
      // 538: ldc_w -1787297470
      // 53b: ixor
      // 53c: invokestatic java/lang/Math.max (II)I
      // 53f: ldc2_w 1905025247
      // 542: l2i
      // 543: ldc_w -704489674
      // 546: ixor
      // 547: imul
      // 548: ldc_w 326992076
      // 54b: i2l
      // 54c: ldc_w 326992065
      // 54f: i2l
      // 550: lxor
      // 551: l2i
      // 552: idiv
      // 553: ldc2_w -1012360486
      // 556: l2i
      // 557: ldc_w 570873100
      // 55a: ixor
      // 55b: iadd
      // 55c: istore 9
      // 55e: goto 168
      // 561: ldc_w -808725766
      // 564: i2l
      // 565: ldc_w 148914460
      // 568: i2l
      // 569: lxor
      // 56a: l2i
      // 56b: ldc2_w 1502863874
      // 56e: l2i
      // 56f: ldc_w -1734685947
      // 572: ixor
      // 573: imul
      // 574: ldc_w 359620244
      // 577: i2l
      // 578: ldc_w -1943542022
      // 57b: i2l
      // 57c: lxor
      // 57d: l2i
      // 57e: invokestatic java/lang/Math.max (II)I
      // 581: ldc_w -28785097
      // 584: i2l
      // 585: ldc_w 414631646
      // 588: i2l
      // 589: lxor
      // 58a: l2i
      // 58b: iadd
      // 58c: ldc2_w 1631823728
      // 58f: l2i
      // 590: ldc_w 1909623843
      // 593: ixor
      // 594: isub
      // 595: istore 9
      // 597: goto 168
      // 59a: ldc_w -113876330
      // 59d: i2l
      // 59e: ldc_w -511217165
      // 5a1: i2l
      // 5a2: lxor
      // 5a3: l2i
      // 5a4: istore 9
      // 5a6: iload 9
      // 5a8: ldc_w -1307219042
      // 5ab: i2l
      // 5ac: ldc_w 476983554
      // 5af: i2l
      // 5b0: lxor
      // 5b1: l2i
      // 5b2: invokestatic com/nnpg/aliceclient/access/b/sH.co (II)I
      // 5b5: istore 9
      // 5b7: goto 168
      // 5ba: ldc2_w 735735330
      // 5bd: l2i
      // 5be: ldc_w 994841783
      // 5c1: ixor
      // 5c2: ldc_w 1651217970
      // 5c5: i2l
      // 5c6: ldc_w 244777178
      // 5c9: i2l
      // 5ca: lxor
      // 5cb: l2i
      // 5cc: isub
      // 5cd: ldc2_w -425209266
      // 5d0: l2i
      // 5d1: ldc_w -425209271
      // 5d4: ixor
      // 5d5: idiv
      // 5d6: ldc_w 787990132
      // 5d9: i2l
      // 5da: ldc_w 93763690
      // 5dd: i2l
      // 5de: lxor
      // 5df: l2i
      // 5e0: iadd
      // 5e1: ldc_w -428989524
      // 5e4: i2l
      // 5e5: ldc_w 1829487043
      // 5e8: i2l
      // 5e9: lxor
      // 5ea: l2i
      // 5eb: isub
      // 5ec: istore 9
      // 5ee: goto 190
      // 5f1: ldc_w -566951479
      // 5f4: i2l
      // 5f5: ldc_w -828146852
      // 5f8: i2l
      // 5f9: lxor
      // 5fa: l2i
      // 5fb: ldc2_w 948314449
      // 5fe: l2i
      // 5ff: ldc_w 1417328569
      // 602: ixor
      // 603: isub
      // 604: ldc_w -2029395621
      // 607: i2l
      // 608: ldc_w -2029395620
      // 60b: i2l
      // 60c: lxor
      // 60d: l2i
      // 60e: idiv
      // 60f: ldc_w 324948536
      // 612: i2l
      // 613: ldc_w 943664166
      // 616: i2l
      // 617: lxor
      // 618: l2i
      // 619: iadd
      // 61a: ldc2_w 1355366682
      // 61d: l2i
      // 61e: ldc_w -609442955
      // 621: ixor
      // 622: isub
      // 623: istore 9
      // 625: goto 190
      // 628: ldc2_w 589597354
      // 62b: l2i
      // 62c: ldc_w -968926894
      // 62f: ixor
      // 630: istore 9
      // 632: iload 9
      // 634: ldc_w 529195571
      // 637: i2l
      // 638: ldc_w -1372477771
      // 63b: i2l
      // 63c: lxor
      // 63d: l2i
      // 63e: invokestatic com/nnpg/aliceclient/access/b/sH.cp (II)I
      // 641: istore 9
      // 643: goto 168
      // 646: ldc2_w 2013664882
      // 649: l2i
      // 64a: ldc_w 1056571387
      // 64d: ixor
      // 64e: istore 9
      // 650: iload 9
      // 652: ldc_w 1783398510
      // 655: i2l
      // 656: ldc_w -1128286039
      // 659: i2l
      // 65a: lxor
      // 65b: l2i
      // 65c: invokestatic com/nnpg/aliceclient/access/b/sH.cq (II)I
      // 65f: istore 9
      // 661: goto 1a8
      // 664: ldc2_w -1321419173
      // 667: l2i
      // 668: ldc_w -353930252
      // 66b: ixor
      // 66c: istore 9
      // 66e: iload 9
      // 670: ldc2_w -721093944
      // 673: l2i
      // 674: ldc_w 287809232
      // 677: ixor
      // 678: invokestatic com/nnpg/aliceclient/access/b/sH.cr (II)I
      // 67b: istore 9
      // 67d: goto 1c0
      // 680: ldc2_w -1817338618
      // 683: l2i
      // 684: ldc_w -51481395
      // 687: ixor
      // 688: istore 9
      // 68a: iload 9
      // 68c: ldc_w -755160310
      // 68f: i2l
      // 690: ldc_w 1285299194
      // 693: i2l
      // 694: lxor
      // 695: l2i
      // 696: invokestatic com/nnpg/aliceclient/access/b/sH.cs (II)I
      // 699: istore 9
      // 69b: goto 1d8
      // 69e: ldc_w -2092808080
      // 6a1: i2l
      // 6a2: ldc_w -162283755
      // 6a5: i2l
      // 6a6: lxor
      // 6a7: l2i
      // 6a8: istore 9
      // 6aa: iload 9
      // 6ac: ldc2_w 151077390
      // 6af: l2i
      // 6b0: ldc_w -1569176099
      // 6b3: ixor
      // 6b4: invokestatic com/nnpg/aliceclient/access/b/sH.ct (II)I
      // 6b7: istore 9
      // 6b9: goto 220
      // 6bc: ldc_w -1143710616
      // 6bf: i2l
      // 6c0: ldc_w 1246311528
      // 6c3: i2l
      // 6c4: lxor
      // 6c5: l2i
      // 6c6: istore 9
      // 6c8: iload 9
      // 6ca: ldc2_w -926385708
      // 6cd: l2i
      // 6ce: ldc_w -1326647687
      // 6d1: ixor
      // 6d2: invokestatic com/nnpg/aliceclient/access/b/sH.cu (II)I
      // 6d5: istore 9
      // 6d7: goto 1f0
      // 6da: ldc2_w -370777544
      // 6dd: l2i
      // 6de: ldc_w -935101740
      // 6e1: ixor
      // 6e2: istore 9
      // 6e4: iload 9
      // 6e6: ldc2_w 2003441405
      // 6e9: l2i
      // 6ea: ldc_w -394912496
      // 6ed: ixor
      // 6ee: invokestatic com/nnpg/aliceclient/access/b/sH.cv (II)I
      // 6f1: istore 9
      // 6f3: goto 208
      // try (98 -> 105): 774 java/io/IOException
      // try (98 -> 105): 789 null
      // try (113 -> 124): 789 null
   }

   private static boolean w(String var0) {
      int var5 = (246886848) / 7 / (6) + (-146228495)
         ^ -1562843196;

      label94:
      while (true) {
         switch (var5) {
            case 1434094373:
               return (boolean)((int)-736583879L ^ true);
            case 1434094374:
               int var1 = "META-INF/alice/r/".length();
               int var2 = var0.length() - ".bin".length();
               if (var2 - var1 != (64)) {
                  var5 = (1518219839) * -1188564857 * (539964765)
                     + (722245556)
                     + 1319157960;
               } else {
                  var5 = -419218198;
                  var5 = sH.al(var5, 141873870);
               }

               switch (var5) {
                  case -130077392:
                     mD.p(
                        Double.longBitsToDouble(Long.parseUnsignedLong("7isecr8m6e3eg", 32) ^ 5085070691697888720L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7755cg9ujjvvc", 32) ^ -3714154116227137556L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fpc2u99lam53f", 32) ^ -4834229051295329169L)
                     );
                  case -130077391:
                  default:
                     return (boolean)((int)456488083L ^ true);
                  case -130077390:
                     int var3 = var1;
                     var5 = Math.max(-1698692600, 1354757967) + (-1534962009)
                        ^ 1234063261;

                     label92:
                     while (true) {
                        switch (var5) {
                           case -1127480725:
                           default:
                              if (var3 < var2) {
                                 var5 = -1544835312;
                                 var5 = sH.am(var5, -1512162332);
                              } else {
                                 var5 = (728106501) * (324263399) - -770392809;
                              }
                              continue;
                           case -1127480724:
                              return (boolean)(1);
                           case -1127480723:
                              break label94;
                           case -1127480722:
                        }

                        char var4 = var0.charAt(var3);
                        if (var4 >= (48)) {
                           var5 = -1926255520;
                           var5 = sH.ao(var5, 1635062469);
                        } else {
                           var5 = 1502499147;
                           var5 = sH.an(var5, -43699976);
                        }

                        while (true) {
                           switch (var5) {
                              case 1198195782:
                                 if (var4 > 102) {
                                    var5 = (
                                             Math.max(-964580133 - (875475303), -1065151209)
                                                + -342379288
                                          )
                                          / 2
                                       + (1901961034);
                                 } else {
                                    var5 = -341056993;
                                    var5 = sH.ar(var5, -2118039756);
                                 }
                                 continue;
                              case 1198195783:
                                 var3++;
                                 var5 = Math.max(-1698692600, 1354757967) + (-1534962009)
                                    ^ 1234063261;
                                 continue label92;
                              case 1198195784:
                                 break label94;
                              case 1198195785:
                              default:
                                 if (var4 > (57)) {
                                    var5 = 1502499147;
                                    var5 = sH.ap(var5, -1205300084);
                                 } else {
                                    var5 = (-341056993) * -944102095 + (-263175848);
                                 }
                                 continue;
                              case 1198195786:
                                 return (boolean)((int)-2019822049L ^ true);
                              case 1198195787:
                           }

                           if (var4 >= 97) {
                              var5 = 1616547467;
                              var5 = sH.aq(var5, -2071240611);
                           } else {
                              var5 = (
                                       Math.max((-964580133) - (875475303), -1065151209)
                                          + (-342379288)
                                    )
                                    / 2
                                 + 1901961034;
                           }
                        }
                     }
               }
            case 1434094375:
            default:
               if (var0 != null) {
                  var5 = -1367856194;
                  var5 = sH.ai(var5, -1414047390);
               } else {
                  var5 = 1993579665;
                  var5 = sH.ah(var5, 1617322516);
               }
               break;
            case 1434094376:
               if (var0.startsWith("META-INF/alice/r/")) {
                  var5 = 992403005;
                  var5 = sH.ak(var5, 2059754818);
               } else {
                  var5 = 1993579665;
                  var5 = sH.aj(var5, 914598635);
               }
               break;
            case 1434094377:
               break label94;
            case 1434094378:
               if (!var0.endsWith(".bin")) {
                  var5 = 1993579665 - (-113146255) ^ 686333189;
               } else {
                  var5 = 1352860781 / (8) * -190204919
                     ^ -1697315885;
               }
         }
      }

      fh.m(Double.longBitsToDouble(Long.parseUnsignedLong("b6eud9jhfe8tg", 32) ^ -5531601987185466448L));
      return (boolean)(1);
   }

   private static String x(String var0) {
      int var2 = -1611363889 / 9 / (12) ^ 1694182361;
      switch (var2) {
         case -1679327932:
            throw null;
         case -1679327931:
         default:
            String var10000;
            try {
               MessageDigest var1 = MessageDigest.getInstance("SHA-256");
               var1.update("ALICE-RSRC-1\u0000".getBytes(StandardCharsets.UTF_8));
               var10000 = "META-INF/alice/r/" + y(var1.digest(var0.getBytes(StandardCharsets.UTF_8))) + ".bin";
            } catch (Exception var3) {
               var2 = -325750862;
               var2 = sH.V(var2, -732954539);
               switch (var2) {
                  case -1761473523:
                  default:
                     throw new IllegalStateException("Unable to hash payload resource", var3);
                  case -1761473522:
                     bN.a();
                     iu.R(Double.longBitsToDouble(Long.parseUnsignedLong("7006nqi6am0gu", 32) ^ 3469697870828601886L));
                     return "";
               }
            }

            var2 = -1557095655;
            var2 = sH.U(var2, -2070974612);
            switch (var2) {
               case -740870744:
                  dq.d(0, 1);
                  dt.e((boolean)((int)-944615870L ^ true));
               case -740870743:
               default:
                  return var10000;
            }
      }
   }

   private static String y(byte[] var0) {
      int var5 = -1881671868;
      var5 = sH.as(var5, -1872769429);
      switch (var5) {
         case 715774275:
         default:
            char[] var1 = "0123456789abcdef".toCharArray();
            char[] var2 = new char[var0.length * 2];
            int var3 = 0;
            var5 = -381991251 * 312243837 * -1532686803
               + (1407471810)
               - 289814283;

            while (true) {
               switch (var5) {
                  case 864685307:
                     vi.a();
                     return nA.c();
                  case 864685308:
                  default:
                     if (var3 < var0.length) {
                        var5 = Math.max(
                              851304284 - (57251827) + -159097155,
                              1528041956
                           )
                           - 663356647;
                     } else {
                        var5 = (
                              Math.max(-1125574064, -1471452520)
                                 ^ 826317632
                                 ^ -813154549
                           )
                           + (-244822301);
                     }
                     break;
                  case 864685309:
                     int var4 = var0[var3] & 255;
                     var2[var3 * (2)] = var1[var4 >>> 4];
                     var2[var3 * (2) + 1] = var1[var4 & 15];
                     var3++;
                     var5 = -381991251 * (312243837) * -1532686803
                        + 1407471810
                        - (289814283);
                     break;
                  case 864685310:
                     return new String(var2);
               }
            }
         case 715774276:
            throw null;
      }
   }

   private static void z(Map<String, hT> var0) {
      int var3 = (-1590794155) / (2) + 456322155;
      switch (var3) {
         case -339074923:
            lo.d(8);
         case -339074922:
         default:
            Iterator var1 = var0.values().iterator();
            var3 = 1681969841;
            var3 = sH.aO(var3, -929480199);

            while (true) {
               switch (var3) {
                  case -123331959:
                  default:
                     if (var1.hasNext()) {
                        var3 = 1036144506;
                        var3 = sH.aQ(var3, -1030509490);
                     } else {
                        var3 = 1948259514;
                        var3 = sH.aP(var3, 720353571);
                     }
                     break;
                  case -123331958:
                     var0.clear();
                     return;
                  case -123331957:
                     throw null;
                  case -123331956:
                     hT var2 = (hT)var1.next();
                     A(var2);
                     var3 = 1681969841 / (6) - 1508411915
                        ^ 1315632366;
               }
            }
      }
   }

   private static void A(hT var0) {
      Arrays.fill(var0.a(), (byte)(0));
   }

   static {
      String[] var10000 = new String[1];
      _u("ޫֽ۸՛։֑\u07b9ڱҬ\u070eۇݞӲմۡݹܞѴ߯Ӷ֑֬ٺַռѢҷ\u07fc߶ӶٝזݻѱڥѰߒޖ", var10000, 0, 1, -859778765);
      _s = var10000;
      a = _s[0];
}

}
