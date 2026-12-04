package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public final class rx {
   public static final String a;
   public static final String b;
   public static final String c;
   public static final String d;
   public static final String e;
   private static final double f = 0.1;
   private static final long g = 1L;
   private static final long h = 900000L;
   private static final long i = TimeUnit.SECONDS.toNanos(Long.parseUnsignedLong("ffvj0anjh6t8p", 32) ^ -576917780191546105L);
   private static final long j = TimeUnit.SECONDS.toNanos(Long.parseUnsignedLong("68l38l5kgp48n", 32) ^ 7229518378657681707L);
   private static final long k = 5000L;
   private static final long l = 45000L;
   private static final long m = 30000L;
   private static final long n = 60000L;
   private static final long o = 2000L;
   private static final long p = 3000L;
   private final rD q;
   private final hf r;
   private final Supplier<ik> s;
   private final qU t;
   private final String u;
   private final jx v;
   private final jy w;
   private final me x;
   private final ScheduledExecutorService y;
   private final RandomGenerator z;
   private final Object A = new Object();
   private nR B;
public rx(rD var1, hf var2, Supplier<qM> var3, qU var4, String var5, jx var6, jy var7, me var8, ScheduledExecutorService var9) {
      this(var1, var2, d(var3), var4, var5, var6, var7, var8, var9, new SecureRandom());
   }

   public rx(rD var1, hf var2, ik var3, qU var4, String var5, jx var6, jy var7, me var8, ScheduledExecutorService var9, RandomGenerator var10) {
      this(var1, var2, c(var3), var4, var5, var6, var7, var8, var9, var10);
   }

   private rx(rD var1, hf var2, Supplier<ik> var3, qU var4, String var5, jx var6, jy var7, me var8, ScheduledExecutorService var9, RandomGenerator var10) {
      this.q = Objects.requireNonNull(var1, "api");
      this.r = Objects.requireNonNull(var2, "verifier");
      this.s = Objects.requireNonNull(var3, "signers");
      this.t = Objects.requireNonNull(var4, "loaderIdentity");
      this.u = Objects.requireNonNull(var5, "machineFingerprint");
      this.v = Objects.requireNonNull(var6, "clock");
      this.w = Objects.requireNonNull(var7, "listener");
      this.x = Objects.requireNonNull(var8, "config");
      this.y = Objects.requireNonNull(var9, "executor");
      this.z = Objects.requireNonNull(var10, "random");
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static String a(String var0, long var1, String var3, String var4) {
      int var8 = 1765187697;
      var8 = nC.az(var8, -575519981);

      while (true) {
         switch (var8) {
            case 877066480:
               kN.o(-1);
               return "0";
            case 877066481:
               label67: {
                  byte[] var7;
                  label59: {
                     label58: {
                        try {
                           byte[] var5 = (var0 + "\n" + var1 + "\n" + var3).getBytes(StandardCharsets.UTF_8);
                           byte[] var6 = HexFormat.of().parseHex(var4);
                           var7 = dk.g(var5, var6);
                           if (var7 != null) {
                              break label58;
                           }
                        } catch (RuntimeException | LinkageError var11) {
                           var8 = -869967148;
                           var8 = nC.ay(var8, 841967332);
                           switch (var8) {
                              case 1036196151:
                                 break label67;
                              case 1036196152:
                              default:
                                 return "";
                           }
                        }

                        var8 = -1734910197;
                        var8 = nC.aw(var8, 1361404897);
                        break label59;
                     }

                     var8 = (1240851605 * -800076871 * (-642475799) ^ 540290764)
                           + -1500195162
                        ^ 1573807732;
                  }

                  String var10000;
                  switch (var8) {
                     case -946345430:
                     default:
                        try {
                           var10000 = "";
                        } catch (RuntimeException | LinkageError var10) {
                           var8 = -869967148;
                           var8 = nC.ay(var8, 841967332);
                           switch (var8) {
                              case 1036196151:
                                 break label67;
                              case 1036196152:
                              default:
                                 return "";
                           }
                        }

                        var8 = Math.max(1493762272 * (-711926863), 1445966762)
                              / 8
                           - 553418608;
                        break;
                     case -946345429:
                        try {
                           var10000 = Base64.getUrlEncoder().withoutPadding().encodeToString(var7);
                        } catch (RuntimeException | LinkageError var9) {
                           var8 = -869967148;
                           var8 = nC.ay(var8, 841967332);
                           switch (var8) {
                              case 1036196151:
                                 break label67;
                              case 1036196152:
                              default:
                                 return "";
                           }
                        }

                        var8 = 1493762272;
                        var8 = nC.ax(var8, -391011687);
                        break;
                     case -946345428:
                        aq.e(1);
                        oh.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("1ig0amv61n5oc", 32) ^ 6441285151566305036L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("284j53m9buptf", 32) ^ -7214092475403638865L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("871l8bfa6uf8u", 32) ^ -4866517234967692002L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1tvntruj5moe7", 32) ^ -6836748047291293241L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c4i9t2d2koc10", 32) ^ 9054835678781386784L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("80florfq4q3lh", 32) ^ -4604164414196871503L)
                        );
                        return "value";
                  }

                  switch (var8) {
                     case -372672764:
                        GuiDraw.fadeJava(14, Float.intBitsToFloat(-1082130432));
                        return "false";
                     case -372672763:
                     default:
                        return var10000;
                  }
               }

               iu.E(Double.longBitsToDouble(Long.parseUnsignedLong("aoni4dm3ib8cf", 32) ^ -6026304014165630577L));
               return "";
            case 877066482:
            default:
               if (!dk.a()) {
                  var8 = 1375306352 - 498239869;
               } else {
                  var8 = Math.max(278534294, -1403704186) + (-1436921652) - (-2035453839);
               }
               break;
            case 877066483:
               return "";
         }
      }
   }

   private static void b(String var0) {
      int var2 = -1865811251;
      var2 = nC.bk(var2, 1324660664);

      while (true) {
         switch (var2) {
            case 1649655745:
               if (!dk.a()) {
                  var2 = Math.max(1927707092, 45185491) * (92613933)
                     ^ 1195512195;
               } else {
                  var2 = 338429963;
                  var2 = nC.bj(var2, -176766901);
               }
               break;
            case 1649655746:
               try {
                  dk.h(var0.getBytes(StandardCharsets.US_ASCII));
               } catch (RuntimeException | LinkageError var3) {
                  var2 = (
                        (-1101056796 + (-319868722)) * 1356153827 * 1413471451
                           ^ 529337438
                     )
                     - 1563428268;
                  switch (var2) {
                     case 293901215:
                        R.b(
                           Double.longBitsToDouble(Long.parseUnsignedLong("b9890ape16osl", 32) ^ -819338101920668779L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1n4qg4v1olqa9", 32) ^ 6598706010742516041L)
                        );
                        uj.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("81mmjb4edk5v2", 32) ^ -4539958994653276190L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("85409hcdjtkuo", 32) ^ -4410983866970483752L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fuq61a5mrd321", 32) ^ 4650179170737228865L),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1065353216),
                           Double.longBitsToDouble(Long.parseUnsignedLong("eltavgv09d9gf", 32) ^ -6127886681311369713L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9v5v2hjec6m00", 32) ^ 6897793398921713664L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("96nq2nsv2a309", 32) ^ -3208459870375965687L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3skt7hkplrrio", 32) ^ -9105249796718989736L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6dip30sbjdp85", 32) ^ 7407052525502129413L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2ccjmn93l2vte", 32) ^ 1856176538862583726L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3mp3vtgn33cv8", 32) ^ -8893342711785868312L)
                        );
                     case 293901216:
                  }

                  var2 = (-1096034397 / 10 ^ 1055853409) - (1699012397);
                  break;
               }

               var2 = (Math.max(-591118797 * -886908077, 1496346408) ^ 1679816399)
                  + (623125983);
               break;
            case 1649655747:
               return;
            case 1649655748:
               dp.a();
            case 1649655750:
               var2 = ((-1096034397) / 10 ^ 1055853409) - (1699012397);
               break;
            case 1649655749:
            default:
               if (var0 != null) {
                  var2 = 1658132092;
                  var2 = nC.bi(var2, 1062451511);
               } else {
                  var2 = 1927707092;
                  var2 = nC.bh(var2, 852470413);
               }
               break;
            case 1649655751:
               return;
         }
      }
   }

   private static Supplier<ik> c(ik var0) {
      Objects.requireNonNull(var0, "signer");
      return () -> var0;
   }

   private static Supplier<ik> d(Supplier<qM> var0) {
      Objects.requireNonNull(var0, "installationKey");
      return () -> e(Objects.requireNonNull((qM)var0.get(), "installationKey"));
   }

   private static ik e(final qM var0) {
      return new ik() {
         @Override
         public String keyHash() throws GeneralSecurityException {
            return var0.f();
         }

         @Override
         public String sign(String var1) throws GeneralSecurityException {
            return var0.h(var1);
         }
      };
   }

   public void f(jW param1) {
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
      // 000: ldc_w -1455106861
      // 003: i2l
      // 004: ldc_w 48538807
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 5
      // 00c: iload 5
      // 00e: ldc_w -1159170372
      // 011: i2l
      // 012: ldc_w -595669201
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/nC.aJ (II)I
      // 01b: istore 5
      // 01d: goto 111
      // 020: aload 1
      // 021: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 024: bipush 85
      // 026: aaload
      // 027: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02a: pop
      // 02b: aload 1
      // 02c: invokevirtual com/nnpg/aliceclient/access/b/jW.a ()Ljava/lang/String;
      // 02f: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 032: bipush 88
      // 034: aaload
      // 035: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 038: pop
      // 039: aload 1
      // 03a: invokevirtual com/nnpg/aliceclient/access/b/jW.b ()Ljava/lang/String;
      // 03d: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 040: bipush 83
      // 042: aaload
      // 043: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 046: pop
      // 047: aload 1
      // 048: invokevirtual com/nnpg/aliceclient/access/b/jW.c ()Ljava/lang/String;
      // 04b: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 04e: bipush 86
      // 050: aaload
      // 051: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 054: pop
      // 055: aload 1
      // 056: invokevirtual com/nnpg/aliceclient/access/b/jW.d ()J
      // 059: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 05c: bipush 84
      // 05e: aaload
      // 05f: bipush 32
      // 061: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 064: ldc2_w -3595162992112434287
      // 067: lxor
      // 068: lcmp
      // 069: ifge 1b7
      // 06c: goto 1d3
      // 06f: new java/lang/IllegalArgumentException
      // 072: dup
      // 073: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 076: bipush 87
      // 078: aaload
      // 079: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 07c: athrow
      // 07d: aload 0
      // 07e: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 081: dup
      // 082: astore 2
      // 083: monitorenter
      // 084: goto 1f1
      // 087: aload 0
      // 088: getfield com/nnpg/aliceclient/access/b/rx.B Lcom/nnpg/aliceclient/access/b/nR;
      // 08b: ifnull 21f
      // 08e: goto 256
      // 091: aload 0
      // 092: getfield com/nnpg/aliceclient/access/b/rx.B Lcom/nnpg/aliceclient/access/b/nR;
      // 095: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 098: ifne 276
      // 09b: goto 2a9
      // 09e: aload 0
      // 09f: getfield com/nnpg/aliceclient/access/b/rx.B Lcom/nnpg/aliceclient/access/b/nR;
      // 0a2: getfield com/nnpg/aliceclient/access/b/nR.a Lcom/nnpg/aliceclient/access/b/jW;
      // 0a5: aload 1
      // 0a6: invokevirtual com/nnpg/aliceclient/access/b/jW.equals (Ljava/lang/Object;)Z
      // 0a9: ifeq 2c7
      // 0ac: goto 2e3
      // 0af: aload 2
      // 0b0: monitorexit
      // 0b1: goto 321
      // 0b4: return
      // 0b5: aload 0
      // 0b6: invokevirtual com/nnpg/aliceclient/access/b/rx.u ()V
      // 0b9: new com/nnpg/aliceclient/access/b/nR
      // 0bc: dup
      // 0bd: aload 1
      // 0be: aload 0
      // 0bf: getfield com/nnpg/aliceclient/access/b/rx.v Lcom/nnpg/aliceclient/access/b/jx;
      // 0c2: aload 0
      // 0c3: getfield com/nnpg/aliceclient/access/b/rx.x Lcom/nnpg/aliceclient/access/b/me;
      // 0c6: invokevirtual com/nnpg/aliceclient/access/b/me.j ()Ljava/time/Duration;
      // 0c9: invokespecial com/nnpg/aliceclient/access/b/nR.<init> (Lcom/nnpg/aliceclient/access/b/jW;Lcom/nnpg/aliceclient/access/b/jx;Ljava/time/Duration;)V
      // 0cc: astore 3
      // 0cd: aload 0
      // 0ce: aload 3
      // 0cf: putfield com/nnpg/aliceclient/access/b/rx.B Lcom/nnpg/aliceclient/access/b/nR;
      // 0d2: aload 0
      // 0d3: aload 3
      // 0d4: aload 0
      // 0d5: invokevirtual com/nnpg/aliceclient/access/b/rx.p ()J
      // 0d8: invokevirtual com/nnpg/aliceclient/access/b/rx.t (Lcom/nnpg/aliceclient/access/b/nR;J)Z
      // 0db: ifne 33d
      // 0de: goto 374
      // 0e1: aload 0
      // 0e2: aload 3
      // 0e3: aload 0
      // 0e4: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.D ()V, ()V ]
      // 0e9: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 0ec: goto 3b4
      // 0ef: aload 2
      // 0f0: monitorexit
      // 0f1: goto 3d0
      // 0f4: goto 3ec
      // 0f7: astore 4
      // 0f9: aload 2
      // 0fa: monitorexit
      // 0fb: goto 40f
      // 0fe: aload 4
      // 100: athrow
      // 101: nop
      // 102: ldc_w 1771783986
      // 105: i2l
      // 106: ldc_w 1771784022
      // 109: i2l
      // 10a: lxor
      // 10b: l2i
      // 10c: invokestatic com/nnpg/aliceclient/access/b/fg.x (I)[I
      // 10f: pop
      // 110: return
      // 111: iload 5
      // 113: tableswitch -243 1379895628 1379895631 -164 157 -243 -150
      // 130: iload 5
      // 132: tableswitch -171 681911 681917 -161 -125 -126 -131 -171 -148 126
      // 15c: iload 5
      // 15e: tableswitch -125 207563020 207563024 -78 -111 -106 -93 -125
      // 180: iload 5
      // 182: tableswitch -139 -1076984754 -1076984753 49 -139
      // 198: iload 5
      // 19a: tableswitch -156 -146625777 -146625776 22 -156
      // 1b0: nop
      // 1b1: aconst_null
      // 1b2: athrow
      // 1b3: nop
      // 1b4: pop
      // 1b5: aconst_null
      // 1b6: athrow
      // 1b7: ldc2_w 60053492
      // 1ba: l2i
      // 1bb: ldc_w 2141317012
      // 1be: ixor
      // 1bf: istore 5
      // 1c1: iload 5
      // 1c3: ldc2_w -1195982682
      // 1c6: l2i
      // 1c7: ldc_w -1999398256
      // 1ca: ixor
      // 1cb: invokestatic com/nnpg/aliceclient/access/b/nC.aA (II)I
      // 1ce: istore 5
      // 1d0: goto 111
      // 1d3: ldc2_w 418162069
      // 1d6: l2i
      // 1d7: ldc_w -722950362
      // 1da: ixor
      // 1db: istore 5
      // 1dd: iload 5
      // 1df: ldc_w -467264125
      // 1e2: i2l
      // 1e3: ldc_w 299973788
      // 1e6: i2l
      // 1e7: lxor
      // 1e8: l2i
      // 1e9: invokestatic com/nnpg/aliceclient/access/b/nC.aB (II)I
      // 1ec: istore 5
      // 1ee: goto 111
      // 1f1: ldc_w 609891730
      // 1f4: i2l
      // 1f5: ldc_w -1219896125
      // 1f8: i2l
      // 1f9: lxor
      // 1fa: l2i
      // 1fb: ldc2_w -919358331
      // 1fe: l2i
      // 1ff: ldc_w -1798012967
      // 202: ixor
      // 203: iadd
      // 204: ldc2_w 1808848473
      // 207: l2i
      // 208: ldc_w 671234710
      // 20b: ixor
      // 20c: invokestatic java/lang/Math.max (II)I
      // 20f: ldc_w 1959857631
      // 212: i2l
      // 213: ldc_w 923371179
      // 216: i2l
      // 217: lxor
      // 218: l2i
      // 219: ixor
      // 21a: istore 5
      // 21c: goto 130
      // 21f: ldc_w -170714059
      // 222: i2l
      // 223: ldc_w -509316494
      // 226: i2l
      // 227: lxor
      // 228: l2i
      // 229: ldc2_w 274715878
      // 22c: l2i
      // 22d: ldc_w 69644857
      // 230: ixor
      // 231: isub
      // 232: ldc2_w -303516810
      // 235: l2i
      // 236: ldc_w 1935411673
      // 239: ixor
      // 23a: imul
      // 23b: ldc_w 1950502121
      // 23e: i2l
      // 23f: ldc_w -2011374568
      // 242: i2l
      // 243: lxor
      // 244: l2i
      // 245: iadd
      // 246: ldc_w -1254049065
      // 249: i2l
      // 24a: ldc_w 1154346086
      // 24d: i2l
      // 24e: lxor
      // 24f: l2i
      // 250: ixor
      // 251: istore 5
      // 253: goto 130
      // 256: ldc_w -1227214789
      // 259: i2l
      // 25a: ldc_w -1483837604
      // 25d: i2l
      // 25e: lxor
      // 25f: l2i
      // 260: istore 5
      // 262: iload 5
      // 264: ldc_w -701526649
      // 267: i2l
      // 268: ldc_w 707917956
      // 26b: i2l
      // 26c: lxor
      // 26d: l2i
      // 26e: invokestatic com/nnpg/aliceclient/access/b/nC.aC (II)I
      // 271: istore 5
      // 273: goto 130
      // 276: ldc_w 371189419
      // 279: i2l
      // 27a: ldc_w 40405228
      // 27d: i2l
      // 27e: lxor
      // 27f: l2i
      // 280: ldc2_w -1305747243
      // 283: l2i
      // 284: ldc_w -1504541174
      // 287: ixor
      // 288: isub
      // 289: ldc2_w -469128079
      // 28c: l2i
      // 28d: ldc_w 2059212510
      // 290: ixor
      // 291: imul
      // 292: ldc2_w -574293061
      // 295: l2i
      // 296: ldc_w 563768138
      // 299: ixor
      // 29a: iadd
      // 29b: ldc2_w -786848699
      // 29e: l2i
      // 29f: ldc_w 546632436
      // 2a2: ixor
      // 2a3: ixor
      // 2a4: istore 5
      // 2a6: goto 130
      // 2a9: ldc2_w 1765125736
      // 2ac: l2i
      // 2ad: ldc_w -1533153879
      // 2b0: ixor
      // 2b1: istore 5
      // 2b3: iload 5
      // 2b5: ldc_w -1225797509
      // 2b8: i2l
      // 2b9: ldc_w -485612006
      // 2bc: i2l
      // 2bd: lxor
      // 2be: l2i
      // 2bf: invokestatic com/nnpg/aliceclient/access/b/nC.aD (II)I
      // 2c2: istore 5
      // 2c4: goto 130
      // 2c7: ldc2_w 1313313747
      // 2ca: l2i
      // 2cb: ldc_w 1513160084
      // 2ce: ixor
      // 2cf: istore 5
      // 2d1: iload 5
      // 2d3: ldc2_w 425130407
      // 2d6: l2i
      // 2d7: ldc_w -1305395211
      // 2da: ixor
      // 2db: invokestatic com/nnpg/aliceclient/access/b/nC.aE (II)I
      // 2de: istore 5
      // 2e0: goto 130
      // 2e3: ldc2_w -1050504092
      // 2e6: l2i
      // 2e7: ldc_w -675748449
      // 2ea: ixor
      // 2eb: ldc_w -1836353182
      // 2ee: i2l
      // 2ef: ldc_w 86788642
      // 2f2: i2l
      // 2f3: lxor
      // 2f4: l2i
      // 2f5: invokestatic java/lang/Math.max (II)I
      // 2f8: ldc2_w -913936610
      // 2fb: l2i
      // 2fc: ldc_w -1164717191
      // 2ff: ixor
      // 300: imul
      // 301: ldc2_w -898614159
      // 304: l2i
      // 305: ldc_w -320151394
      // 308: ixor
      // 309: iadd
      // 30a: ldc2_w -278213857
      // 30d: l2i
      // 30e: ldc_w 1956221837
      // 311: ixor
      // 312: ixor
      // 313: ldc2_w -395177120
      // 316: l2i
      // 317: ldc_w -1386414172
      // 31a: ixor
      // 31b: isub
      // 31c: istore 5
      // 31e: goto 130
      // 321: ldc2_w -495612599
      // 324: l2i
      // 325: ldc_w -1174093008
      // 328: ixor
      // 329: istore 5
      // 32b: iload 5
      // 32d: ldc2_w 110596659
      // 330: l2i
      // 331: ldc_w -953111755
      // 334: ixor
      // 335: invokestatic com/nnpg/aliceclient/access/b/nC.aF (II)I
      // 338: istore 5
      // 33a: goto 130
      // 33d: ldc_w 1288774974
      // 340: i2l
      // 341: ldc_w 2111735890
      // 344: i2l
      // 345: lxor
      // 346: l2i
      // 347: ldc2_w -1751276117
      // 34a: l2i
      // 34b: ldc_w -813400885
      // 34e: ixor
      // 34f: ixor
      // 350: ldc_w -2845891
      // 353: i2l
      // 354: ldc_w -1754978612
      // 357: i2l
      // 358: lxor
      // 359: l2i
      // 35a: ixor
      // 35b: ldc2_w -9019979
      // 35e: l2i
      // 35f: ldc_w -51509836
      // 362: ixor
      // 363: imul
      // 364: ldc_w -2127530269
      // 367: i2l
      // 368: ldc_w 1558308371
      // 36b: i2l
      // 36c: lxor
      // 36d: l2i
      // 36e: ixor
      // 36f: istore 5
      // 371: goto 15c
      // 374: ldc2_w -427586374
      // 377: l2i
      // 378: ldc_w 1410954034
      // 37b: ixor
      // 37c: ldc2_w 2021842109
      // 37f: l2i
      // 380: ldc_w -1587791517
      // 383: ixor
      // 384: isub
      // 385: ldc_w 2114932554
      // 388: i2l
      // 389: ldc_w -2004050031
      // 38c: i2l
      // 38d: lxor
      // 38e: l2i
      // 38f: invokestatic java/lang/Math.max (II)I
      // 392: ldc2_w -1074802413
      // 395: l2i
      // 396: ldc_w -1074802410
      // 399: ixor
      // 39a: idiv
      // 39b: ldc2_w 766931743
      // 39e: l2i
      // 39f: ldc_w 1059845561
      // 3a2: ixor
      // 3a3: isub
      // 3a4: ldc_w 995394145
      // 3a7: i2l
      // 3a8: ldc_w -596148958
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: ixor
      // 3af: istore 5
      // 3b1: goto 15c
      // 3b4: ldc2_w -1944748690
      // 3b7: l2i
      // 3b8: ldc_w -1122316286
      // 3bb: ixor
      // 3bc: istore 5
      // 3be: iload 5
      // 3c0: ldc2_w 634605183
      // 3c3: l2i
      // 3c4: ldc_w -1413452621
      // 3c7: ixor
      // 3c8: invokestatic com/nnpg/aliceclient/access/b/nC.aG (II)I
      // 3cb: istore 5
      // 3cd: goto 15c
      // 3d0: ldc2_w -1247611788
      // 3d3: l2i
      // 3d4: ldc_w 1730577491
      // 3d7: ixor
      // 3d8: istore 5
      // 3da: iload 5
      // 3dc: ldc2_w 1441932434
      // 3df: l2i
      // 3e0: ldc_w -1634407421
      // 3e3: ixor
      // 3e4: invokestatic com/nnpg/aliceclient/access/b/nC.aH (II)I
      // 3e7: istore 5
      // 3e9: goto 15c
      // 3ec: ldc_w 318714292
      // 3ef: i2l
      // 3f0: ldc_w -1206845512
      // 3f3: i2l
      // 3f4: lxor
      // 3f5: l2i
      // 3f6: ldc2_w -565556163
      // 3f9: l2i
      // 3fa: ldc_w -1156533700
      // 3fd: ixor
      // 3fe: imul
      // 3ff: ldc_w 894337437
      // 402: i2l
      // 403: ldc_w -1938420579
      // 406: i2l
      // 407: lxor
      // 408: l2i
      // 409: isub
      // 40a: istore 5
      // 40c: goto 15c
      // 40f: ldc_w -2005765394
      // 412: i2l
      // 413: ldc_w -554042651
      // 416: i2l
      // 417: lxor
      // 418: l2i
      // 419: ldc2_w -1929782275
      // 41c: l2i
      // 41d: ldc_w -603210051
      // 420: ixor
      // 421: invokestatic java/lang/Math.max (II)I
      // 424: ldc2_w 2038609046
      // 427: l2i
      // 428: ldc_w -666134643
      // 42b: ixor
      // 42c: ixor
      // 42d: istore 5
      // 42f: goto 198
      // 432: ldc2_w 1202055721
      // 435: l2i
      // 436: ldc_w 991830711
      // 439: ixor
      // 43a: istore 5
      // 43c: iload 5
      // 43e: ldc_w -1998626988
      // 441: i2l
      // 442: ldc_w -1949793740
      // 445: i2l
      // 446: lxor
      // 447: l2i
      // 448: invokestatic com/nnpg/aliceclient/access/b/nC.aI (II)I
      // 44b: istore 5
      // 44d: goto 180
      // try (69 -> 88): 489 null
      // try (89 -> 120): 489 null
      // try (121 -> 125): 489 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void g() {
      int var3 = (-1973484732) / 12
         + (1693636213)
         - 1186051841
         + (-1463560720);
      switch (var3) {
         case -1120433410:
            iz.q(
               (boolean)((int)885613657L ^ true),
               15,
               -1,
               (boolean)(0),
               (boolean)(0),
               Double.longBitsToDouble(Long.parseUnsignedLong("dd89h8cpd1lkh", 32) ^ -7588229732457458031L),
               (boolean)(0)
            );
            GrimCombatCoordinator.pp$2ef9c39d$managedSlotSendInProgress();
            return;
         case -1120433409:
         default:
            Object var1 = this.A;
            synchronized (this.A){} // $VF: monitorenter 
            var3 = (
                     Math.max((287314084) / 11, -569609924)
                        - (591066598)
                  )
                  / 16
               - -1849993911;

            while (true) {
               switch (var3) {
                  case 1814684712:
                     jI.f(
                        (boolean)((int)-169276768L ^ true),
                        (boolean)(0),
                        (boolean)((int)-916732405L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6juao9iv67cro", 32) ^ 7636231729818350456L),
                        -1
                     );
                     return;
                  case 1814684713:
                     var3 = 450813095;
                     var3 = nC.aS(var3, -599760480);
                     break;
                  case 1814684714:
                     return;
                  case 1814684715:
                  default:
                     try {
                        this.u();
                        this.B = null;
                        // $VF: monitorexit
                     } catch (Throwable var10) {
                        Throwable var10000 = var10;
                        var3 = Math.max(
                                 (889550925) / (7) / 9,
                                 1934875628
                              )
                              * -1402420579
                           - 560584915;
                        switch (var3) {
                           case 227335913:
                           default:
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
                                       var3 = Math.max(
                                                (889550925) / (7) / 9,
                                                1934875628
                                             )
                                             * -1402420579
                                          - 560584915;
                                       switch (var3) {
                                          case 227335913:
                                          default:
                                             continue;
                                          case 227335914:
                                             return;
                                       }
                                    }
                                 }

                                 var3 = 268829297;
                                 var3 = nC.aT(var3, -59217665);
                                 switch (var3) {
                                    case -1872990524:
                                       nX.f(1);
                                       return;
                                    case -1872990523:
                                    default:
                                       throw var2;
                                 }
                              }
                           case 227335914:
                              return;
                        }
                     }

                     var3 = -230954148;
                     var3 = nC.aR(var3, 1975923397);
               }
            }
      }
   }

   private void h(nR var1) {
      int var3 = 1476990097;
      var3 = nC.aZ(var3, 587474621);

      while (true) {
         switch (var3) {
            case -1823249586:
               try {
                  this.i(var1);
               } catch (RuntimeException var4) {
                  var3 = -103242088;
                  var3 = nC.aY(var3, -328563112);
                  switch (var3) {
                     case 503135179:
                        sO.c(
                           1,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("2tqcf9jsd7o3n", 32) ^ 7976032500828070007L)
                        );
                     case 503135180:
                  }

                  this.n(var1, "unexpected_" + var4.getClass().getSimpleName());
                  var3 = (1963198189 - 2029654412) / (11)
                        + -738744280
                        - (128435468)
                     ^ 1486936277;
                  break;
               }

               var3 = -1480916044;
               var3 = nC.aW(var3, -195747851);
               break;
            case -1823249584:
               G.h(31, 1);
               GrimCombatCoordinator.pp$2ef9c39d$swapHotbarItemToOffhand(
                  1, Long.parseUnsignedLong("ep154lo5kbink", 32) ^ -1403816116412364043L
               );
            case -1823249585:
               return;
            case -1823249583:
            default:
               if (var1.b) {
                  var3 = 1464473263;
                  var3 = nC.aV(var3, 387330822);
               } else {
                  var3 = -785856386;
                  var3 = nC.aU(var3, -1068972650);
               }
               break;
            case -1823249582:
               var3 = 1963198189;
               var3 = nC.aX(var3, -1748839567);
               break;
            case -1823249581:
               return;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void i(nR var1) {
      int var17 = Math.max(
            Math.max(-1079158913, -1857042262) ^ -984734565, 89813570
         )
         ^ 172471397
         ^ 37877444;
      switch (var17) {
         case 1927622981:
         default:
            label113: {
               jW var2 = var1.a;
               long var3 = var1.d;
               var17 = 485708396;
               var17 = nC.aq(var17, 159698397);
               switch (var17) {
                  case -1767979239:
                  default:
                     label120: {
                        kX var5;
                        aj var6;
                        label107: {
                           label108: {
                              lS var10000;
                              label96: {
                                 ik var7;
                                 label95: {
                                    label94: {
                                       try {
                                          var7 = this.s.get();
                                          long var8 = this.v.f() / (Long.parseUnsignedLong("j7djqp1nff81", 32) ^ 692907650521218793L);
                                          String var10 = nA.c();
                                          String var11 = Long.toString(var8);
                                          String var12 = a(var2.b(), var3, var10, this.t.d());
                                          String var13 = rD.x(dk.h((boolean)(0)));
                                          String var14 = rD.E(var2.a(), var2.b(), var3, var10, var11, var12, this.u, var13);
                                          vo var15 = new vo();
                                          var15.a = var2.b();
                                          var15.b = var3;
                                          var15.c = var10;
                                          var15.d = var11;
                                          var15.e = var12;
                                          var15.f = this.u;
                                          var15.g = var13;
                                          var15.h = var7.sign(var14);
                                          var5 = this.q.i(var2.a(), var2.b(), var15);
                                          if (var13 == null) {
                                             break label94;
                                          }
                                       } catch (lS var24) {
                                          var10000 = var24;
                                          var17 = (1812969539 + 364292224) * 1440294193
                                             ^ 591042384
                                             ^ 1914893809;
                                          break label96;
                                       } catch (GeneralSecurityException var25) {
                                          var17 = (-1565169482 + 1304610968) / (7)
                                                - -145857720
                                             ^ 915779805;
                                          break label108;
                                       } catch (IllegalStateException var26) {
                                          var17 = ((11598021) + (-1103696716)) * (-1047575069)
                                             - 232423954
                                             + 1919747055
                                             + 995933295;
                                          switch (var17) {
                                             case -805284458:
                                                return;
                                             case -805284457:
                                             default:
                                                break label113;
                                          }
                                       }

                                       var17 = -694550452;
                                       var17 = nC.as(var17, -1686258800);
                                       break label95;
                                    }

                                    var17 = 201890390;
                                    var17 = nC.ar(var17, -1649141788);
                                 }

                                 label89:
                                 while (true) {
                                    switch (var17) {
                                       case 1087085778:
                                       default:
                                          try {
                                             dk.h((boolean)(1));
                                          } catch (lS var21) {
                                             var10000 = var21;
                                             var17 = (1812969539 + 364292224) * 1440294193
                                                ^ 591042384
                                                ^ 1914893809;
                                             break label89;
                                          } catch (GeneralSecurityException var22) {
                                             var17 = (-1565169482 + 1304610968) / (7)
                                                   - -145857720
                                                ^ 915779805;
                                             break label108;
                                          } catch (IllegalStateException var23) {
                                             var17 = ((11598021) + (-1103696716)) * (-1047575069)
                                                - 232423954
                                                + 1919747055
                                                + 995933295;
                                             switch (var17) {
                                                case -805284458:
                                                   return;
                                                case -805284457:
                                                default:
                                                   break label113;
                                             }
                                          }

                                          var17 = 201890390;
                                          var17 = nC.at(var17, 1672443827);
                                          break;
                                       case 1087085779:
                                          break label120;
                                       case 1087085780:
                                          try {
                                             eX var16 = new eX(var7.keyHash(), this.t.d(), var2.b(), var2.c(), this.j(), dk.e());
                                             var6 = this.r.c(var5, var2.a(), var3, var16);
                                             break label107;
                                          } catch (lS var18) {
                                             var10000 = var18;
                                             var17 = (1812969539 + 364292224) * 1440294193
                                                ^ 591042384
                                                ^ 1914893809;
                                             break label89;
                                          } catch (GeneralSecurityException var19) {
                                             var17 = (-1565169482 + 1304610968) / (7)
                                                   - -145857720
                                                ^ 915779805;
                                             break label108;
                                          } catch (IllegalStateException var20) {
                                             var17 = ((11598021) + (-1103696716)) * (-1047575069)
                                                - 232423954
                                                + 1919747055
                                                + 995933295;
                                             switch (var17) {
                                                case -805284458:
                                                   return;
                                                case -805284457:
                                                default:
                                                   break label113;
                                             }
                                          }
                                    }
                                 }
                              }

                              while (true) {
                                 switch (var17) {
                                    case 371709682:
                                    default:
                                       lS var27 = var10000;
                                       this.l(var1, var27);
                                       return;
                                    case 371709683:
                                       uL.p(
                                          0,
                                          2,
                                          1,
                                          -4,
                                          Float.intBitsToFloat(1065353216),
                                          Float.intBitsToFloat(1092616192)
                                       );
                                       ct.y(100, 14, -1);
                                       var17 = Math.max(
                                             -840097744 * (46060285) * (-134978987),
                                             -2098576590
                                          )
                                          - 1017162952
                                          + -1741289091;
                                 }
                              }
                           }

                           while (true) {
                              switch (var17) {
                                 case 820777753:
                                 default:
                                    this.n(var1, "verify_failed");
                                    return;
                                 case 820777754:
                                    fI.f(Long.parseUnsignedLong("ck316jso5c72o", 32) ^ -3887689913174975399L);
                                    var17 = (
                                             Math.max(-119232723, 147464398) + (720291530)
                                                ^ 1443305451
                                          )
                                          / (3)
                                       ^ 853157958;
                              }
                           }
                        }

                        var17 = 1815109594;
                        var17 = nC.au(var17, 1967985443);

                        while (true) {
                           switch (var17) {
                              case -743174843:
                                 b(var5.f);
                                 this.k(var1, var6);
                                 return;
                              case -743174842:
                              default:
                                 var17 = 1670686546;
                                 var17 = nC.av(var17, 1149111664);
                                 break;
                              case -743174841:
                                 mj.f(
                                    -6,
                                    Long.parseUnsignedLong("f44eluenc65m9", 32) ^ -1003785999341119799L,
                                    Long.parseUnsignedLong("9t4ni2p8t8sar", 32) ^ -7020282691441102503L,
                                    Long.parseUnsignedLong("1fa2u9uu199b6", 32) ^ -1704716155510629734L,
                                    Long.parseUnsignedLong("5vr57pjtv8ens", 32) ^ 6912084026949122813L,
                                    Long.parseUnsignedLong("2a82ro7d630cp", 32) ^ -2675239066808713632L,
                                    Long.parseUnsignedLong("4khjus65mru9f", 32) ^ 5352104714348394799L,
                                    Long.parseUnsignedLong("4pluuep18jmoo", 32) ^ 5537138866379152153L,
                                    Long.parseUnsignedLong("3adfhtkokgcmi", 32) ^ 3834236658812203730L
                                 );
                                 return;
                           }
                        }
                     }
                  case -1767979238:
               }

               cw.j(
                  0,
                  1,
                  -1,
                  1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8f9ioq1th94lu", 32) ^ -8672146380013923650L),
                  0
               );
               return;
            }

            this.n(var1, "clock_not_anchored");
            return;
         case 1927622982:
            throw null;
      }
   }

   private long j() {
      return this.v.c() / (Long.parseUnsignedLong("ao7gdk4gk0n9m", 32) ^ -6044378664185864482L);
   }

   private void k(nR param1, aj param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 485258302
      // 003: i2l
      // 004: ldc_w 2110777608
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 12
      // 00c: iload 12
      // 00e: ldc2_w -1257168880
      // 011: l2i
      // 012: ldc_w -479756510
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/nC.A (II)I
      // 019: istore 12
      // 01b: goto 1b5
      // 01e: aload 0
      // 01f: getfield com/nnpg/aliceclient/access/b/rx.v Lcom/nnpg/aliceclient/access/b/jx;
      // 022: invokevirtual com/nnpg/aliceclient/access/b/jx.c ()J
      // 025: aload 2
      // 026: invokevirtual com/nnpg/aliceclient/access/b/aj.c ()J
      // 029: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 02c: bipush 67
      // 02e: aaload
      // 02f: bipush 32
      // 031: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 034: ldc2_w -514864007725859038
      // 037: lxor
      // 038: invokestatic java/lang/Math.multiplyExact (JJ)J
      // 03b: invokestatic java/lang/Math.max (JJ)J
      // 03e: lstore 3
      // 03f: aload 0
      // 040: getfield com/nnpg/aliceclient/access/b/rx.v Lcom/nnpg/aliceclient/access/b/jx;
      // 043: lload 3
      // 044: invokevirtual com/nnpg/aliceclient/access/b/jx.b (J)V
      // 047: aload 0
      // 048: getfield com/nnpg/aliceclient/access/b/rx.v Lcom/nnpg/aliceclient/access/b/jx;
      // 04b: aload 2
      // 04c: invokevirtual com/nnpg/aliceclient/access/b/aj.b ()J
      // 04f: lload 3
      // 050: invokevirtual com/nnpg/aliceclient/access/b/jx.d (JJ)J
      // 053: lstore 5
      // 055: goto 4b3
      // 058: goto 4d8
      // 05b: astore 7
      // 05d: aload 0
      // 05e: aload 1
      // 05f: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 062: bipush 45
      // 064: aaload
      // 065: invokevirtual com/nnpg/aliceclient/access/b/rx.n (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/String;)V
      // 068: return
      // 069: aload 0
      // 06a: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 06d: dup
      // 06e: astore 7
      // 070: monitorenter
      // 071: goto 4f4
      // 074: aload 1
      // 075: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 078: ifeq 53c
      // 07b: goto 57e
      // 07e: aload 7
      // 080: monitorexit
      // 081: goto 59e
      // 084: return
      // 085: aload 1
      // 086: getfield com/nnpg/aliceclient/access/b/nR.e I
      // 089: ifgt 5ba
      // 08c: goto 5fe
      // 08f: aload 1
      // 090: getfield com/nnpg/aliceclient/access/b/nR.f I
      // 093: ifle 617
      // 096: goto 63a
      // 099: ldc2_w 1771225928
      // 09c: l2i
      // 09d: ldc_w 1771225929
      // 0a0: ixor
      // 0a1: goto 678
      // 0a4: ldc_w 237258173
      // 0a7: i2l
      // 0a8: ldc_w 237258173
      // 0ab: i2l
      // 0ac: lxor
      // 0ad: l2i
      // 0ae: goto 696
      // 0b1: istore 8
      // 0b3: aload 1
      // 0b4: aload 2
      // 0b5: invokevirtual com/nnpg/aliceclient/access/b/aj.f ()J
      // 0b8: putfield com/nnpg/aliceclient/access/b/nR.d J
      // 0bb: aload 1
      // 0bc: ldc2_w 1553430787
      // 0bf: l2i
      // 0c0: ldc_w 1553430787
      // 0c3: ixor
      // 0c4: putfield com/nnpg/aliceclient/access/b/nR.e I
      // 0c7: aload 1
      // 0c8: ldc_w 1488520837
      // 0cb: i2l
      // 0cc: ldc_w 1488520837
      // 0cf: i2l
      // 0d0: lxor
      // 0d1: l2i
      // 0d2: putfield com/nnpg/aliceclient/access/b/nR.f I
      // 0d5: aload 1
      // 0d6: ldc_w -113956705
      // 0d9: i2l
      // 0da: ldc_w -113956705
      // 0dd: i2l
      // 0de: lxor
      // 0df: l2i
      // 0e0: putfield com/nnpg/aliceclient/access/b/nR.g Z
      // 0e3: aload 1
      // 0e4: aload 0
      // 0e5: getfield com/nnpg/aliceclient/access/b/rx.v Lcom/nnpg/aliceclient/access/b/jx;
      // 0e8: invokevirtual com/nnpg/aliceclient/access/b/jx.a ()J
      // 0eb: putfield com/nnpg/aliceclient/access/b/nR.h J
      // 0ee: aload 1
      // 0ef: ldc2_w -1299623589
      // 0f2: l2i
      // 0f3: ldc_w -1299623590
      // 0f6: ixor
      // 0f7: putfield com/nnpg/aliceclient/access/b/nR.j Z
      // 0fa: aload 1
      // 0fb: lload 5
      // 0fd: putfield com/nnpg/aliceclient/access/b/nR.k J
      // 100: aload 1
      // 101: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 104: bipush 68
      // 106: aaload
      // 107: bipush 32
      // 109: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 10c: ldc2_w 4695613936240059584
      // 10f: lxor
      // 110: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 113: lconst_0
      // 114: aload 2
      // 115: invokevirtual com/nnpg/aliceclient/access/b/aj.b ()J
      // 118: lload 3
      // 119: lsub
      // 11a: invokestatic java/lang/Math.max (JJ)J
      // 11d: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 120: invokestatic java/lang/Math.max (JJ)J
      // 123: putfield com/nnpg/aliceclient/access/b/nR.i J
      // 126: aload 2
      // 127: invokevirtual com/nnpg/aliceclient/access/b/aj.e ()Ljava/lang/String;
      // 12a: invokestatic com/nnpg/aliceclient/access/b/dj.b (Ljava/lang/String;)Z
      // 12d: pop
      // 12e: aload 0
      // 12f: aload 2
      // 130: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;Lcom/nnpg/aliceclient/access/b/aj;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.A (Lcom/nnpg/aliceclient/access/b/aj;)V, ()V ]
      // 135: invokestatic com/nnpg/aliceclient/access/b/rx.w (Ljava/lang/Runnable;)V
      // 138: iload 8
      // 13a: ifeq 6d1
      // 13d: goto 6f4
      // 140: aload 0
      // 141: invokevirtual com/nnpg/aliceclient/access/b/rx.r ()J
      // 144: goto 732
      // 147: aload 0
      // 148: invokevirtual com/nnpg/aliceclient/access/b/rx.p ()J
      // 14b: goto 750
      // 14e: lstore 9
      // 150: aload 1
      // 151: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 154: ifne 76c
      // 157: goto 79e
      // 15a: aload 0
      // 15b: aload 1
      // 15c: lload 9
      // 15e: invokevirtual com/nnpg/aliceclient/access/b/rx.t (Lcom/nnpg/aliceclient/access/b/nR;J)Z
      // 161: ifne 7bc
      // 164: goto 7d8
      // 167: aload 0
      // 168: aload 1
      // 169: aload 0
      // 16a: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.z ()V, ()V ]
      // 16f: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 172: goto 7f8
      // 175: aload 7
      // 177: monitorexit
      // 178: goto 814
      // 17b: goto 832
      // 17e: nop
      // 17f: ldc_w -56662460
      // 182: i2l
      // 183: ldc_w -56662459
      // 186: i2l
      // 187: lxor
      // 188: l2i
      // 189: invokestatic com/nnpg/aliceclient/gui/UiFont.fontId (Z)Lnet/minecraft/util/Identifier;
      // 18c: pop
      // 18d: ldc2_w 620488114
      // 190: l2i
      // 191: ldc_w 620488114
      // 194: ixor
      // 195: ldc2_w 411440323
      // 198: l2i
      // 199: ldc_w 411440320
      // 19c: ixor
      // 19d: ldc2_w -2126639284
      // 1a0: l2i
      // 1a1: ldc_w -2126639284
      // 1a4: ixor
      // 1a5: invokestatic com/nnpg/aliceclient/access/b/ai.u (IIZ)[I
      // 1a8: pop
      // 1a9: astore 11
      // 1ab: aload 7
      // 1ad: monitorexit
      // 1ae: goto 874
      // 1b1: aload 11
      // 1b3: athrow
      // 1b4: return
      // 1b5: iload 12
      // 1b7: tableswitch -409 -688522890 -688522889 285 -409
      // 1cc: iload 12
      // 1ce: tableswitch -374 -998046226 -998046224 -374 337 -357
      // 1e8: iload 12
      // 1ea: tableswitch -399 -377806168 -377806167 403 -399
      // 200: iload 12
      // 202: tableswitch -398 1255269072 1255269079 -382 -371 -350 -361 -388 403 -381 -398
      // 230: iload 12
      // 232: tableswitch -385 1334415826 1334415827 -385 452
      // 248: iload 12
      // 24a: tableswitch -266 1426212501 1426212503 -266 497 -259
      // 264: iload 12
      // 266: tableswitch -280 144740768 144740769 472 -280
      // 27c: iload 12
      // 27e: tableswitch -292 660734634 660734639 -265 -279 557 -292 -259 -202
      // 2a4: iload 12
      // 2a6: tableswitch -253 1680730708 1680730709 -296 -253
      // 2bc: iload 12
      // 2be: tableswitch -269 -1723003656 -1723003655 496 -269
      // 2d4: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 2d7: bipush 66
      // 2d9: aaload
      // 2da: bipush 32
      // 2dc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2df: ldc2_w -6423117341266033247
      // 2e2: lxor
      // 2e3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2e6: invokestatic com/nnpg/aliceclient/access/b/ed.d (D)Ljava/lang/Double;
      // 2e9: pop
      // 2ea: ldc_w -1347846275
      // 2ed: i2l
      // 2ee: ldc_w -284590211
      // 2f1: i2l
      // 2f2: lxor
      // 2f3: l2i
      // 2f4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2f7: ldc2_w -1534354333
      // 2fa: l2i
      // 2fb: ldc_w -1534354333
      // 2fe: ixor
      // 2ff: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 302: ldc2_w -220331983
      // 305: l2i
      // 306: ldc_w 1306394673
      // 309: ixor
      // 30a: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 30d: ldc_w -867677876
      // 310: i2l
      // 311: ldc_w 1942505804
      // 314: i2l
      // 315: lxor
      // 316: l2i
      // 317: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 31a: invokestatic com/nnpg/aliceclient/access/b/fl.d (FFFF)F
      // 31d: pop
      // 31e: return
      // 31f: nop
      // 320: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 323: bipush 70
      // 325: aaload
      // 326: bipush 32
      // 328: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 32b: ldc2_w -4860036715803910195
      // 32e: lxor
      // 32f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 332: ldc_w -840724431
      // 335: i2l
      // 336: ldc_w -840724432
      // 339: i2l
      // 33a: lxor
      // 33b: l2i
      // 33c: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 33f: bipush 64
      // 341: aaload
      // 342: bipush 32
      // 344: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 347: ldc2_w -5425567435361300699
      // 34a: lxor
      // 34b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 34e: ldc_w 2127160162
      // 351: i2l
      // 352: ldc_w 2127160163
      // 355: i2l
      // 356: lxor
      // 357: l2i
      // 358: ldc2_w 2.0
      // 35b: invokestatic com/nnpg/aliceclient/access/b/cF.s (DIDZD)Z
      // 35e: pop
      // 35f: ldc2_w -764860997
      // 362: l2i
      // 363: ldc_w -920197019
      // 366: ixor
      // 367: istore 12
      // 369: iload 12
      // 36b: ldc_w -1572517830
      // 36e: i2l
      // 36f: ldc_w -1038764060
      // 372: i2l
      // 373: lxor
      // 374: l2i
      // 375: invokestatic com/nnpg/aliceclient/access/b/nC.j (II)I
      // 378: istore 12
      // 37a: goto 1cc
      // 37d: pop
      // 37e: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 381: bipush 65
      // 383: aaload
      // 384: bipush 32
      // 386: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 389: ldc2_w 5044933987526945675
      // 38c: lxor
      // 38d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 390: invokestatic com/nnpg/aliceclient/access/b/eM.g (D)Ljava/lang/Double;
      // 393: pop
      // 394: return
      // 395: nop
      // 396: invokestatic com/nnpg/aliceclient/access/b/rD.a ()J
      // 399: pop2
      // 39a: ldc_w 2102473363
      // 39d: i2l
      // 39e: ldc_w 2102473362
      // 3a1: i2l
      // 3a2: lxor
      // 3a3: l2i
      // 3a4: ldc_w 1844354241
      // 3a7: i2l
      // 3a8: ldc_w 1844354240
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: ldc_w -1785540452
      // 3b1: i2l
      // 3b2: ldc_w -1785540462
      // 3b5: i2l
      // 3b6: lxor
      // 3b7: l2i
      // 3b8: ldc_w 256672048
      // 3bb: i2l
      // 3bc: ldc_w -256672049
      // 3bf: i2l
      // 3c0: lxor
      // 3c1: l2i
      // 3c2: ldc2_w -2056348633
      // 3c5: l2i
      // 3c6: ldc_w 2056348632
      // 3c9: ixor
      // 3ca: ldc2_w -1936984619
      // 3cd: l2i
      // 3ce: ldc_w -1936984515
      // 3d1: ixor
      // 3d2: invokestatic com/nnpg/aliceclient/access/b/kk.e (IIIIII)[D
      // 3d5: pop
      // 3d6: ldc_w -1468027192
      // 3d9: i2l
      // 3da: ldc_w -1065541365
      // 3dd: i2l
      // 3de: lxor
      // 3df: l2i
      // 3e0: istore 12
      // 3e2: iload 12
      // 3e4: ldc_w -418040640
      // 3e7: i2l
      // 3e8: ldc_w -1409313831
      // 3eb: i2l
      // 3ec: lxor
      // 3ed: l2i
      // 3ee: invokestatic com/nnpg/aliceclient/access/b/nC.k (II)I
      // 3f1: istore 12
      // 3f3: goto 200
      // 3f6: nop
      // 3f7: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 3fa: bipush 63
      // 3fc: aaload
      // 3fd: bipush 32
      // 3ff: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 402: ldc2_w 3789286088021380360
      // 405: lxor
      // 406: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 409: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 40c: bipush 69
      // 40e: aaload
      // 40f: bipush 32
      // 411: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 414: ldc2_w 2538230346248326144
      // 417: lxor
      // 418: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 41b: ldc2_w 932815325
      // 41e: l2i
      // 41f: ldc_w -2011586083
      // 422: ixor
      // 423: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 426: ldc_w 437175041
      // 429: i2l
      // 42a: ldc_w 437175041
      // 42d: i2l
      // 42e: lxor
      // 42f: l2i
      // 430: invokestatic com/nnpg/aliceclient/access/b/oy.e (DDFZ)[D
      // 433: pop
      // 434: invokestatic com/nnpg/aliceclient/access/b/sC.C ()I
      // 437: pop
      // 438: goto 0b1
      // 43b: nop
      // 43c: aconst_null
      // 43d: athrow
      // 43e: nop
      // 43f: ldc_w -934958283
      // 442: i2l
      // 443: ldc_w -934958284
      // 446: i2l
      // 447: lxor
      // 448: l2i
      // 449: ldc_w -743699719
      // 44c: i2l
      // 44d: ldc_w 743699714
      // 450: i2l
      // 451: lxor
      // 452: l2i
      // 453: ldc2_w -490163951
      // 456: l2i
      // 457: ldc_w 490163950
      // 45a: ixor
      // 45b: ldc2_w -1967859720
      // 45e: l2i
      // 45f: ldc_w -1967859726
      // 462: ixor
      // 463: ldc_w 1258256585
      // 466: i2l
      // 467: ldc_w 1258256585
      // 46a: i2l
      // 46b: lxor
      // 46c: l2i
      // 46d: ldc_w 543059445
      // 470: i2l
      // 471: ldc_w -1621201419
      // 474: i2l
      // 475: lxor
      // 476: l2i
      // 477: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 47a: ldc2_w -2135868202
      // 47d: l2i
      // 47e: ldc_w 1060191446
      // 481: ixor
      // 482: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 485: invokestatic com/nnpg/aliceclient/access/b/uL.m (IIIIIFF)[I
      // 488: pop
      // 489: invokestatic com/nnpg/aliceclient/bridge/PathManagerFactory.goalNavigator ()Lcom/nnpg/aliceclient/bridge/PathManagerFactory$GoalNavigator;
      // 48c: pop
      // 48d: ldc2_w -1848466525
      // 490: l2i
      // 491: ldc_w -92149023
      // 494: ixor
      // 495: istore 12
      // 497: iload 12
      // 499: ldc_w 1683399282
      // 49c: i2l
      // 49d: ldc_w -293017561
      // 4a0: i2l
      // 4a1: lxor
      // 4a2: l2i
      // 4a3: invokestatic com/nnpg/aliceclient/access/b/nC.l (II)I
      // 4a6: istore 12
      // 4a8: goto 264
      // 4ab: nop
      // 4ac: aconst_null
      // 4ad: athrow
      // 4ae: invokestatic com/nnpg/aliceclient/access/b/hu.d ()F
      // 4b1: pop
      // 4b2: return
      // 4b3: ldc_w 1086366293
      // 4b6: i2l
      // 4b7: ldc_w -2030284247
      // 4ba: i2l
      // 4bb: lxor
      // 4bc: l2i
      // 4bd: ldc2_w 648809731
      // 4c0: l2i
      // 4c1: ldc_w 1698849494
      // 4c4: ixor
      // 4c5: invokestatic java/lang/Math.max (II)I
      // 4c8: ldc_w -1005695815
      // 4cb: i2l
      // 4cc: ldc_w 1150999200
      // 4cf: i2l
      // 4d0: lxor
      // 4d1: l2i
      // 4d2: iadd
      // 4d3: istore 12
      // 4d5: goto 1cc
      // 4d8: ldc2_w 1658146749
      // 4db: l2i
      // 4dc: ldc_w 2055287969
      // 4df: ixor
      // 4e0: istore 12
      // 4e2: iload 12
      // 4e4: ldc2_w 10050565
      // 4e7: l2i
      // 4e8: ldc_w -852626302
      // 4eb: ixor
      // 4ec: invokestatic com/nnpg/aliceclient/access/b/nC.m (II)I
      // 4ef: istore 12
      // 4f1: goto 1cc
      // 4f4: ldc_w 1057450499
      // 4f7: i2l
      // 4f8: ldc_w -329228326
      // 4fb: i2l
      // 4fc: lxor
      // 4fd: l2i
      // 4fe: ldc_w -1346351764
      // 501: i2l
      // 502: ldc_w 476035791
      // 505: i2l
      // 506: lxor
      // 507: l2i
      // 508: imul
      // 509: ldc_w -789393054
      // 50c: i2l
      // 50d: ldc_w 747213470
      // 510: i2l
      // 511: lxor
      // 512: l2i
      // 513: invokestatic java/lang/Math.max (II)I
      // 516: ldc_w -1369867902
      // 519: i2l
      // 51a: ldc_w 831790158
      // 51d: i2l
      // 51e: lxor
      // 51f: l2i
      // 520: isub
      // 521: ldc_w -65391428
      // 524: i2l
      // 525: ldc_w -65391430
      // 528: i2l
      // 529: lxor
      // 52a: l2i
      // 52b: idiv
      // 52c: ldc_w 244445723
      // 52f: i2l
      // 530: ldc_w 1486511879
      // 533: i2l
      // 534: lxor
      // 535: l2i
      // 536: iadd
      // 537: istore 12
      // 539: goto 200
      // 53c: ldc2_w -1828298226
      // 53f: l2i
      // 540: ldc_w -1190538540
      // 543: ixor
      // 544: ldc_w 1243770716
      // 547: i2l
      // 548: ldc_w 1486233096
      // 54b: i2l
      // 54c: lxor
      // 54d: l2i
      // 54e: isub
      // 54f: ldc_w -1929349438
      // 552: i2l
      // 553: ldc_w -2020609345
      // 556: i2l
      // 557: lxor
      // 558: l2i
      // 559: ixor
      // 55a: ldc_w -1575637059
      // 55d: i2l
      // 55e: ldc_w 532944801
      // 561: i2l
      // 562: lxor
      // 563: l2i
      // 564: invokestatic java/lang/Math.max (II)I
      // 567: ldc2_w 925522450
      // 56a: l2i
      // 56b: ldc_w -1682364198
      // 56e: ixor
      // 56f: ixor
      // 570: ldc2_w 2010691712
      // 573: l2i
      // 574: ldc_w -296574685
      // 577: ixor
      // 578: iadd
      // 579: istore 12
      // 57b: goto 200
      // 57e: ldc_w 1693288721
      // 581: i2l
      // 582: ldc_w -184662486
      // 585: i2l
      // 586: lxor
      // 587: l2i
      // 588: istore 12
      // 58a: iload 12
      // 58c: ldc_w -743175304
      // 58f: i2l
      // 590: ldc_w 1037783557
      // 593: i2l
      // 594: lxor
      // 595: l2i
      // 596: invokestatic com/nnpg/aliceclient/access/b/nC.n (II)I
      // 599: istore 12
      // 59b: goto 200
      // 59e: ldc2_w 8133111
      // 5a1: l2i
      // 5a2: ldc_w 1887857096
      // 5a5: ixor
      // 5a6: istore 12
      // 5a8: iload 12
      // 5aa: ldc2_w -1258223724
      // 5ad: l2i
      // 5ae: ldc_w 840063994
      // 5b1: ixor
      // 5b2: invokestatic com/nnpg/aliceclient/access/b/nC.o (II)I
      // 5b5: istore 12
      // 5b7: goto 200
      // 5ba: ldc_w 1534155374
      // 5bd: i2l
      // 5be: ldc_w -2073893697
      // 5c1: i2l
      // 5c2: lxor
      // 5c3: l2i
      // 5c4: ldc2_w -1910588301
      // 5c7: l2i
      // 5c8: ldc_w -1480636453
      // 5cb: ixor
      // 5cc: ixor
      // 5cd: ldc_w -1703529288
      // 5d0: i2l
      // 5d1: ldc_w 1993981559
      // 5d4: i2l
      // 5d5: lxor
      // 5d6: l2i
      // 5d7: invokestatic java/lang/Math.max (II)I
      // 5da: ldc2_w -595006293
      // 5dd: l2i
      // 5de: ldc_w 319734903
      // 5e1: ixor
      // 5e2: iadd
      // 5e3: ldc_w -1795589213
      // 5e6: i2l
      // 5e7: ldc_w -1795589210
      // 5ea: i2l
      // 5eb: lxor
      // 5ec: l2i
      // 5ed: idiv
      // 5ee: ldc_w 16733430
      // 5f1: i2l
      // 5f2: ldc_w -1453287378
      // 5f5: i2l
      // 5f6: lxor
      // 5f7: l2i
      // 5f8: isub
      // 5f9: istore 12
      // 5fb: goto 200
      // 5fe: ldc_w 1063197320
      // 601: i2l
      // 602: ldc_w -1033280612
      // 605: i2l
      // 606: lxor
      // 607: l2i
      // 608: istore 12
      // 60a: iload 12
      // 60c: ldc_w -80156729
      // 60f: invokestatic com/nnpg/aliceclient/access/b/nC.p (II)I
      // 612: istore 12
      // 614: goto 200
      // 617: ldc_w 1138973969
      // 61a: i2l
      // 61b: ldc_w 1638997736
      // 61e: i2l
      // 61f: lxor
      // 620: l2i
      // 621: ldc_w 1245848104
      // 624: i2l
      // 625: ldc_w -344550767
      // 628: i2l
      // 629: lxor
      // 62a: l2i
      // 62b: imul
      // 62c: ldc2_w -1987652118
      // 62f: l2i
      // 630: ldc_w 243877387
      // 633: ixor
      // 634: iadd
      // 635: istore 12
      // 637: goto 200
      // 63a: ldc2_w 1177014325
      // 63d: l2i
      // 63e: ldc_w -1724616988
      // 641: ixor
      // 642: ldc2_w 654340552
      // 645: l2i
      // 646: ldc_w 245467744
      // 649: ixor
      // 64a: ixor
      // 64b: ldc2_w -1702371811
      // 64e: l2i
      // 64f: ldc_w 1982354642
      // 652: ixor
      // 653: invokestatic java/lang/Math.max (II)I
      // 656: ldc2_w 544878011
      // 659: l2i
      // 65a: ldc_w -268696217
      // 65d: ixor
      // 65e: iadd
      // 65f: ldc2_w -1425219863
      // 662: l2i
      // 663: ldc_w -1425219860
      // 666: ixor
      // 667: idiv
      // 668: ldc_w 212031768
      // 66b: i2l
      // 66c: ldc_w -1522756160
      // 66f: i2l
      // 670: lxor
      // 671: l2i
      // 672: isub
      // 673: istore 12
      // 675: goto 200
      // 678: ldc2_w -1118839792
      // 67b: l2i
      // 67c: ldc_w 1466737524
      // 67f: ixor
      // 680: istore 12
      // 682: iload 12
      // 684: ldc_w 516247130
      // 687: i2l
      // 688: ldc_w -365350194
      // 68b: i2l
      // 68c: lxor
      // 68d: l2i
      // 68e: invokestatic com/nnpg/aliceclient/access/b/nC.q (II)I
      // 691: istore 12
      // 693: goto 230
      // 696: ldc2_w 796902911
      // 699: l2i
      // 69a: ldc_w -983778661
      // 69d: ixor
      // 69e: ldc_w 231350844
      // 6a1: i2l
      // 6a2: ldc_w -244254471
      // 6a5: i2l
      // 6a6: lxor
      // 6a7: l2i
      // 6a8: invokestatic java/lang/Math.max (II)I
      // 6ab: ldc_w 183561283
      // 6ae: i2l
      // 6af: ldc_w 183561285
      // 6b2: i2l
      // 6b3: lxor
      // 6b4: l2i
      // 6b5: idiv
      // 6b6: ldc_w -1869499691
      // 6b9: i2l
      // 6ba: ldc_w -1695406624
      // 6bd: i2l
      // 6be: lxor
      // 6bf: l2i
      // 6c0: ixor
      // 6c1: ldc_w 1455536734
      // 6c4: i2l
      // 6c5: ldc_w -329267851
      // 6c8: i2l
      // 6c9: lxor
      // 6ca: l2i
      // 6cb: ixor
      // 6cc: istore 12
      // 6ce: goto 230
      // 6d1: ldc_w -1555268382
      // 6d4: i2l
      // 6d5: ldc_w -2109663989
      // 6d8: i2l
      // 6d9: lxor
      // 6da: l2i
      // 6db: ldc_w -32261113
      // 6de: i2l
      // 6df: ldc_w 6680506
      // 6e2: i2l
      // 6e3: lxor
      // 6e4: l2i
      // 6e5: ixor
      // 6e6: ldc2_w -1368276404
      // 6e9: l2i
      // 6ea: ldc_w -604582385
      // 6ed: ixor
      // 6ee: iadd
      // 6ef: istore 12
      // 6f1: goto 248
      // 6f4: ldc_w 1060951746
      // 6f7: i2l
      // 6f8: ldc_w -1576660612
      // 6fb: i2l
      // 6fc: lxor
      // 6fd: l2i
      // 6fe: ldc2_w -1279814165
      // 701: l2i
      // 702: ldc_w 130697400
      // 705: ixor
      // 706: ixor
      // 707: ldc2_w -923900073
      // 70a: l2i
      // 70b: ldc_w 845287348
      // 70e: ixor
      // 70f: imul
      // 710: ldc2_w 1421230403
      // 713: l2i
      // 714: ldc_w 1421230414
      // 717: ixor
      // 718: idiv
      // 719: ldc2_w 1061477486
      // 71c: l2i
      // 71d: ldc_w -2099565969
      // 720: ixor
      // 721: iadd
      // 722: ldc_w 1212129110
      // 725: i2l
      // 726: ldc_w -1411708811
      // 729: i2l
      // 72a: lxor
      // 72b: l2i
      // 72c: ixor
      // 72d: istore 12
      // 72f: goto 248
      // 732: ldc2_w -2089167372
      // 735: l2i
      // 736: ldc_w -1057923024
      // 739: ixor
      // 73a: istore 12
      // 73c: iload 12
      // 73e: ldc_w 1650194082
      // 741: i2l
      // 742: ldc_w 666853523
      // 745: i2l
      // 746: lxor
      // 747: l2i
      // 748: invokestatic com/nnpg/aliceclient/access/b/nC.r (II)I
      // 74b: istore 12
      // 74d: goto 264
      // 750: ldc2_w -1929440882
      // 753: l2i
      // 754: ldc_w -814242742
      // 757: ixor
      // 758: istore 12
      // 75a: iload 12
      // 75c: ldc2_w 1733175036
      // 75f: l2i
      // 760: ldc_w 2099546664
      // 763: ixor
      // 764: invokestatic com/nnpg/aliceclient/access/b/nC.s (II)I
      // 767: istore 12
      // 769: goto 264
      // 76c: ldc_w 1993581078
      // 76f: i2l
      // 770: ldc_w 72309522
      // 773: i2l
      // 774: lxor
      // 775: l2i
      // 776: ldc2_w -1362008360
      // 779: l2i
      // 77a: ldc_w 1075445814
      // 77d: ixor
      // 77e: isub
      // 77f: ldc_w -582150961
      // 782: iadd
      // 783: ldc_w -845556089
      // 786: i2l
      // 787: ldc_w -1866422483
      // 78a: i2l
      // 78b: lxor
      // 78c: l2i
      // 78d: isub
      // 78e: ldc_w -1881389414
      // 791: i2l
      // 792: ldc_w -1405056011
      // 795: i2l
      // 796: lxor
      // 797: l2i
      // 798: iadd
      // 799: istore 12
      // 79b: goto 27c
      // 79e: ldc_w 28539162
      // 7a1: i2l
      // 7a2: ldc_w 1985076695
      // 7a5: i2l
      // 7a6: lxor
      // 7a7: l2i
      // 7a8: istore 12
      // 7aa: iload 12
      // 7ac: ldc2_w 2077110491
      // 7af: l2i
      // 7b0: ldc_w -162709988
      // 7b3: ixor
      // 7b4: invokestatic com/nnpg/aliceclient/access/b/nC.t (II)I
      // 7b7: istore 12
      // 7b9: goto 27c
      // 7bc: ldc2_w -344453944
      // 7bf: l2i
      // 7c0: ldc_w -1713048116
      // 7c3: ixor
      // 7c4: istore 12
      // 7c6: iload 12
      // 7c8: ldc2_w 1362501705
      // 7cb: l2i
      // 7cc: ldc_w 1681940203
      // 7cf: ixor
      // 7d0: invokestatic com/nnpg/aliceclient/access/b/nC.u (II)I
      // 7d3: istore 12
      // 7d5: goto 27c
      // 7d8: ldc_w -498582519
      // 7db: i2l
      // 7dc: ldc_w -1855678797
      // 7df: i2l
      // 7e0: lxor
      // 7e1: l2i
      // 7e2: istore 12
      // 7e4: iload 12
      // 7e6: ldc_w 927430787
      // 7e9: i2l
      // 7ea: ldc_w -1195496739
      // 7ed: i2l
      // 7ee: lxor
      // 7ef: l2i
      // 7f0: invokestatic com/nnpg/aliceclient/access/b/nC.v (II)I
      // 7f3: istore 12
      // 7f5: goto 27c
      // 7f8: ldc2_w -978394677
      // 7fb: l2i
      // 7fc: ldc_w -1221453617
      // 7ff: ixor
      // 800: istore 12
      // 802: iload 12
      // 804: ldc2_w 1874791279
      // 807: l2i
      // 808: ldc_w -1701695231
      // 80b: ixor
      // 80c: invokestatic com/nnpg/aliceclient/access/b/nC.w (II)I
      // 80f: istore 12
      // 811: goto 27c
      // 814: ldc2_w -514196305
      // 817: l2i
      // 818: ldc_w 474040802
      // 81b: ixor
      // 81c: istore 12
      // 81e: iload 12
      // 820: ldc_w -867251897
      // 823: i2l
      // 824: ldc_w -548858293
      // 827: i2l
      // 828: lxor
      // 829: l2i
      // 82a: invokestatic com/nnpg/aliceclient/access/b/nC.x (II)I
      // 82d: istore 12
      // 82f: goto 27c
      // 832: ldc2_w 60920678
      // 835: l2i
      // 836: ldc_w -1122850324
      // 839: ixor
      // 83a: ldc2_w -1056743892
      // 83d: l2i
      // 83e: ldc_w 665293926
      // 841: ixor
      // 842: iadd
      // 843: ldc_w -86996416
      // 846: i2l
      // 847: ldc_w -331825244
      // 84a: i2l
      // 84b: lxor
      // 84c: l2i
      // 84d: ixor
      // 84e: ldc2_w -179699036
      // 851: l2i
      // 852: ldc_w 1667910921
      // 855: ixor
      // 856: invokestatic java/lang/Math.max (II)I
      // 859: ldc2_w -1082849091
      // 85c: l2i
      // 85d: ldc_w -2027855913
      // 860: ixor
      // 861: invokestatic java/lang/Math.max (II)I
      // 864: ldc_w -1271651174
      // 867: i2l
      // 868: ldc_w 1530499039
      // 86b: i2l
      // 86c: lxor
      // 86d: l2i
      // 86e: iadd
      // 86f: istore 12
      // 871: goto 27c
      // 874: ldc_w -1263413304
      // 877: i2l
      // 878: ldc_w 1665554391
      // 87b: i2l
      // 87c: lxor
      // 87d: l2i
      // 87e: istore 12
      // 880: iload 12
      // 882: ldc_w -1827341463
      // 885: i2l
      // 886: ldc_w 393070798
      // 889: i2l
      // 88a: lxor
      // 88b: l2i
      // 88c: invokestatic com/nnpg/aliceclient/access/b/nC.y (II)I
      // 88f: istore 12
      // 891: goto 2bc
      // 894: ldc2_w -358506244
      // 897: l2i
      // 898: ldc_w 1754051694
      // 89b: ixor
      // 89c: istore 12
      // 89e: iload 12
      // 8a0: ldc_w -1839003219
      // 8a3: i2l
      // 8a4: ldc_w 1585151951
      // 8a7: i2l
      // 8a8: lxor
      // 8a9: l2i
      // 8aa: invokestatic com/nnpg/aliceclient/access/b/nC.z (II)I
      // 8ad: istore 12
      // 8af: goto 1e8
      // 8b2: ldc2_w 1726356190
      // 8b5: l2i
      // 8b6: ldc_w 1735621509
      // 8b9: ixor
      // 8ba: ldc2_w 443421238
      // 8bd: l2i
      // 8be: ldc_w 443421243
      // 8c1: ixor
      // 8c2: idiv
      // 8c3: ldc2_w -2011961157
      // 8c6: l2i
      // 8c7: ldc_w -333622323
      // 8ca: ixor
      // 8cb: iadd
      // 8cc: istore 12
      // 8ce: goto 2a4
      // try (15 -> 42): 1015 java/lang/ArithmeticException
      // try (15 -> 42): 1015 java/lang/IllegalStateException
      // try (57 -> 64): 1030 null
      // try (65 -> 181): 1030 null
      // try (205 -> 209): 1030 null
   }

   private void l(nR param1, lS param2) {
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
      // 000: ldc_w 979419860
      // 003: i2l
      // 004: ldc_w 1666988021
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 7
      // 00c: iload 7
      // 00e: ldc_w -902729362
      // 011: i2l
      // 012: ldc_w 184279214
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/nC.ap (II)I
      // 01b: istore 7
      // 01d: goto 211
      // 020: aload 2
      // 021: invokevirtual com/nnpg/aliceclient/access/b/lS.b ()I
      // 024: istore 3
      // 025: aload 2
      // 026: invokevirtual com/nnpg/aliceclient/access/b/lS.c ()Ljava/lang/String;
      // 029: astore 4
      // 02b: iload 3
      // 02c: ldc_w 1009150373
      // 02f: i2l
      // 030: ldc_w 1009150004
      // 033: i2l
      // 034: lxor
      // 035: l2i
      // 036: if_icmpne 487
      // 039: goto 4a5
      // 03c: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 03f: bipush 1
      // 040: aaload
      // 041: aload 4
      // 043: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 046: ifeq 4c3
      // 049: goto 4df
      // 04c: aload 0
      // 04d: aload 1
      // 04e: aload 0
      // 04f: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.E ()V, ()V ]
      // 054: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 057: goto 4fd
      // 05a: iload 3
      // 05b: sipush 401
      // 05e: if_icmpeq 51b
      // 061: goto 55d
      // 064: iload 3
      // 065: ldc2_w -156405020
      // 068: l2i
      // 069: ldc_w -156404873
      // 06c: ixor
      // 06d: if_icmpne 57b
      // 070: goto 5b5
      // 073: aload 4
      // 075: ifnull 5d3
      // 078: goto 5fd
      // 07b: aload 4
      // 07d: goto 61b
      // 080: new java/lang/StringBuilder
      // 083: dup
      // 084: invokespecial java/lang/StringBuilder.<init> ()V
      // 087: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 08a: bipush 93
      // 08c: aaload
      // 08d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 090: iload 3
      // 091: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 094: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 097: goto 63b
      // 09a: astore 5
      // 09c: aload 0
      // 09d: aload 1
      // 09e: aload 0
      // 09f: aload 5
      // 0a1: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.B (Ljava/lang/String;)V, ()V ]
      // 0a6: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 0a9: goto 679
      // 0ac: iload 3
      // 0ad: ldc2_w 1036626214
      // 0b0: l2i
      // 0b1: ldc_w 1036626111
      // 0b4: ixor
      // 0b5: if_icmpne 690
      // 0b8: goto 6ac
      // 0bb: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 0be: bipush 91
      // 0c0: aaload
      // 0c1: aload 4
      // 0c3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c6: ifne 6ca
      // 0c9: goto 6fa
      // 0cc: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 0cf: bipush 94
      // 0d1: aaload
      // 0d2: aload 4
      // 0d4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d7: ifeq 730
      // 0da: goto 74e
      // 0dd: aload 2
      // 0de: invokevirtual com/nnpg/aliceclient/access/b/lS.d ()Ljava/lang/Long;
      // 0e1: ifnull 783
      // 0e4: goto 7a3
      // 0e7: aload 2
      // 0e8: invokevirtual com/nnpg/aliceclient/access/b/lS.d ()Ljava/lang/Long;
      // 0eb: invokevirtual java/lang/Long.longValue ()J
      // 0ee: aload 1
      // 0ef: getfield com/nnpg/aliceclient/access/b/nR.d J
      // 0f2: lconst_1
      // 0f3: ladd
      // 0f4: lcmp
      // 0f5: ifne 7bf
      // 0f8: goto 7fa
      // 0fb: aload 0
      // 0fc: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 0ff: dup
      // 100: astore 5
      // 102: monitorenter
      // 103: goto 833
      // 106: aload 1
      // 107: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 10a: ifeq 84a
      // 10d: goto 871
      // 110: aload 5
      // 112: monitorexit
      // 113: goto 8ac
      // 116: return
      // 117: aload 1
      // 118: getfield com/nnpg/aliceclient/access/b/nR.g Z
      // 11b: ifne 8f2
      // 11e: goto 910
      // 121: aload 0
      // 122: aload 1
      // 123: invokevirtual com/nnpg/aliceclient/access/b/rx.o (Lcom/nnpg/aliceclient/access/b/nR;)Z
      // 126: ifeq 947
      // 129: goto 984
      // 12c: aload 1
      // 12d: ldc2_w -1738011594
      // 130: l2i
      // 131: ldc_w -1738011593
      // 134: ixor
      // 135: putfield com/nnpg/aliceclient/access/b/nR.g Z
      // 138: aload 1
      // 139: aload 2
      // 13a: invokevirtual com/nnpg/aliceclient/access/b/lS.d ()Ljava/lang/Long;
      // 13d: invokevirtual java/lang/Long.longValue ()J
      // 140: putfield com/nnpg/aliceclient/access/b/nR.d J
      // 143: aload 0
      // 144: aload 1
      // 145: aload 0
      // 146: invokevirtual com/nnpg/aliceclient/access/b/rx.s ()J
      // 149: invokevirtual com/nnpg/aliceclient/access/b/rx.t (Lcom/nnpg/aliceclient/access/b/nR;J)Z
      // 14c: ifne 9ad
      // 14f: goto 9e2
      // 152: aload 0
      // 153: aload 1
      // 154: aload 0
      // 155: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.F ()V, ()V ]
      // 15a: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 15d: goto a17
      // 160: aload 5
      // 162: monitorexit
      // 163: goto a50
      // 166: return
      // 167: aload 5
      // 169: monitorexit
      // 16a: goto a69
      // 16d: goto a85
      // 170: astore 6
      // 172: aload 5
      // 174: monitorexit
      // 175: goto aa1
      // 178: aload 6
      // 17a: athrow
      // 17b: aload 0
      // 17c: aload 1
      // 17d: aload 0
      // 17e: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.J ()V, ()V ]
      // 183: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 186: goto abf
      // 189: iload 3
      // 18a: ldc_w -153753412
      // 18d: i2l
      // 18e: ldc_w -153753327
      // 191: i2l
      // 192: lxor
      // 193: l2i
      // 194: if_icmpeq add
      // 197: goto b0e
      // 19a: iload 3
      // 19b: ldc2_w 504363997
      // 19e: l2i
      // 19f: ldc_w 504363563
      // 1a2: ixor
      // 1a3: if_icmpeq b43
      // 1a6: goto b78
      // 1a9: iload 3
      // 1aa: ldc_w 1574092326
      // 1ad: i2l
      // 1ae: ldc_w 1574092753
      // 1b1: i2l
      // 1b2: lxor
      // 1b3: l2i
      // 1b4: if_icmpeq bb1
      // 1b7: goto bd1
      // 1ba: iload 3
      // 1bb: ldc2_w -1062346930
      // 1be: l2i
      // 1bf: ldc_w -1062347082
      // 1c2: ixor
      // 1c3: if_icmpne bf6
      // 1c6: goto c12
      // 1c9: aload 0
      // 1ca: aload 1
      // 1cb: invokevirtual com/nnpg/aliceclient/access/b/rx.m (Lcom/nnpg/aliceclient/access/b/nR;)V
      // 1ce: goto c45
      // 1d1: aload 0
      // 1d2: aload 1
      // 1d3: aload 4
      // 1d5: ifnull c63
      // 1d8: goto c83
      // 1db: aload 4
      // 1dd: goto ca1
      // 1e0: iload 3
      // 1e1: ifne cc4
      // 1e4: goto ce4
      // 1e7: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 1ea: bipush 89
      // 1ec: aaload
      // 1ed: goto d04
      // 1f0: new java/lang/StringBuilder
      // 1f3: dup
      // 1f4: invokespecial java/lang/StringBuilder.<init> ()V
      // 1f7: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 1fa: bipush 93
      // 1fc: aaload
      // 1fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 200: iload 3
      // 201: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 204: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 207: goto d27
      // 20a: invokevirtual com/nnpg/aliceclient/access/b/rx.n (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/String;)V
      // 20d: goto d4a
      // 210: return
      // 211: iload 7
      // 213: tableswitch -499 1425710118 1425710119 -499 321
      // 228: iload 7
      // 22a: tableswitch -494 -1855772599 -1855772578 -350 -439 -303 -129 -454 -161 -144 -333 -478 -97 -367 -323 -431 -382 -112 -175 -426 -494 306 -26 -464 -89
      // 290: iload 7
      // 292: tableswitch -504 -1554246143 -1554246142 -504 210
      // 2a8: iload 7
      // 2aa: tableswitch -420 -434970913 -434970902 -324 -393 -330 -404 -420 -403 -317 -323 -410 -344 190 -382
      // 2e8: iload 7
      // 2ea: tableswitch -378 -435843795 -435843794 179 -378
      // 300: iload 7
      // 302: tableswitch -394 -1554508408 -1554508407 -394 207
      // 318: iload 7
      // 31a: tableswitch -319 2036234841 2036234845 -298 319 -319 -307 -314
      // 33c: iload 7
      // 33e: tableswitch -308 -58267651 -58267650 -308 286
      // 354: invokestatic com/nnpg/aliceclient/access/b/hu.g ()V
      // 357: invokestatic com/nnpg/aliceclient/bridge/SmpPaymentBridge.completionCommand ()Ljava/lang/String;
      // 35a: pop
      // 35b: return
      // 35c: nop
      // 35d: invokestatic com/nnpg/aliceclient/bridge/builtin/XrayBridge.fullAmbientLight ()Z
      // 360: pop
      // 361: goto 073
      // 364: nop
      // 365: pop
      // 366: aconst_null
      // 367: athrow
      // 368: nop
      // 369: ldc2_w 23065455
      // 36c: l2i
      // 36d: ldc_w 23065454
      // 370: ixor
      // 371: ldc_w 741303523
      // 374: i2l
      // 375: ldc_w -741303525
      // 378: i2l
      // 379: lxor
      // 37a: l2i
      // 37b: invokestatic com/nnpg/aliceclient/access/b/fI.c (II)J
      // 37e: pop2
      // 37f: ldc2_w 243559216
      // 382: l2i
      // 383: ldc_w 121489109
      // 386: ixor
      // 387: istore 7
      // 389: iload 7
      // 38b: ldc_w -2037415572
      // 38e: i2l
      // 38f: ldc_w -417421163
      // 392: i2l
      // 393: lxor
      // 394: l2i
      // 395: invokestatic com/nnpg/aliceclient/access/b/nC.K (II)I
      // 398: istore 7
      // 39a: goto 2a8
      // 39d: pop
      // 39e: ldc_w 127346469
      // 3a1: i2l
      // 3a2: ldc_w 127346468
      // 3a5: i2l
      // 3a6: lxor
      // 3a7: l2i
      // 3a8: ldc_w -1553687042
      // 3ab: i2l
      // 3ac: ldc_w -1553687042
      // 3af: i2l
      // 3b0: lxor
      // 3b1: l2i
      // 3b2: ldc2_w -1740946198
      // 3b5: l2i
      // 3b6: ldc_w -1740946262
      // 3b9: ixor
      // 3ba: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 3bd: bipush 95
      // 3bf: aaload
      // 3c0: bipush 32
      // 3c2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3c5: ldc2_w 8754247471496830361
      // 3c8: lxor
      // 3c9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3cc: invokestatic com/nnpg/aliceclient/access/b/x.g (IZID)Ljava/lang/Boolean;
      // 3cf: pop
      // 3d0: return
      // 3d1: nop
      // 3d2: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 3d5: bipush 90
      // 3d7: aaload
      // 3d8: bipush 32
      // 3da: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3dd: ldc2_w 6516080978763955323
      // 3e0: lxor
      // 3e1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3e4: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 3e7: bipush 92
      // 3e9: aaload
      // 3ea: bipush 32
      // 3ec: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3ef: ldc2_w 575085626662649644
      // 3f2: lxor
      // 3f3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3f6: ldc2_w -832241455
      // 3f9: l2i
      // 3fa: ldc_w -832241456
      // 3fd: ixor
      // 3fe: ldc2_w -180276315
      // 401: l2i
      // 402: ldc_w 180276319
      // 405: ixor
      // 406: ldc2_w 1783449483
      // 409: l2i
      // 40a: ldc_w 1783448675
      // 40d: ixor
      // 40e: ldc2_w 1976207554
      // 411: l2i
      // 412: ldc_w -1976207555
      // 415: ixor
      // 416: ldc_w -616231796
      // 419: i2l
      // 41a: ldc_w -616231796
      // 41d: i2l
      // 41e: lxor
      // 41f: l2i
      // 420: bipush 2
      // 421: invokestatic com/nnpg/aliceclient/access/b/iC.t (DDIIIIII)I
      // 424: pop
      // 425: ldc2_w -752027960
      // 428: l2i
      // 429: ldc_w -752027955
      // 42c: ixor
      // 42d: bipush 15
      // 42f: ldc2_w -1372435556
      // 432: l2i
      // 433: ldc_w 1372435553
      // 436: ixor
      // 437: invokestatic com/nnpg/aliceclient/access/b/ai.p (III)I
      // 43a: pop
      // 43b: ldc_w 979960140
      // 43e: i2l
      // 43f: ldc_w 160949597
      // 442: i2l
      // 443: lxor
      // 444: l2i
      // 445: istore 7
      // 447: iload 7
      // 449: ldc2_w -2068696522
      // 44c: l2i
      // 44d: ldc_w -165349770
      // 450: ixor
      // 451: invokestatic com/nnpg/aliceclient/access/b/nC.L (II)I
      // 454: istore 7
      // 456: goto 300
      // 459: pop
      // 45a: pop
      // 45b: return
      // 45c: nop
      // 45d: ldc2_w -1246237630
      // 460: l2i
      // 461: ldc_w -1246237629
      // 464: ixor
      // 465: invokestatic com/nnpg/aliceclient/access/b/oY.d (I)Z
      // 468: pop
      // 469: ldc_w 1386920660
      // 46c: i2l
      // 46d: ldc_w -1424912465
      // 470: i2l
      // 471: lxor
      // 472: l2i
      // 473: istore 7
      // 475: iload 7
      // 477: ldc2_w -1333419965
      // 47a: l2i
      // 47b: ldc_w -219549286
      // 47e: ixor
      // 47f: invokestatic com/nnpg/aliceclient/access/b/nC.M (II)I
      // 482: istore 7
      // 484: goto 33c
      // 487: ldc2_w 1296419869
      // 48a: l2i
      // 48b: ldc_w -282253782
      // 48e: ixor
      // 48f: istore 7
      // 491: iload 7
      // 493: ldc_w -152058169
      // 496: i2l
      // 497: ldc_w -366496145
      // 49a: i2l
      // 49b: lxor
      // 49c: l2i
      // 49d: invokestatic com/nnpg/aliceclient/access/b/nC.N (II)I
      // 4a0: istore 7
      // 4a2: goto 228
      // 4a5: ldc_w -590753877
      // 4a8: i2l
      // 4a9: ldc_w -1092183225
      // 4ac: i2l
      // 4ad: lxor
      // 4ae: l2i
      // 4af: istore 7
      // 4b1: iload 7
      // 4b3: ldc2_w 581523640
      // 4b6: l2i
      // 4b7: ldc_w -1144449976
      // 4ba: ixor
      // 4bb: invokestatic com/nnpg/aliceclient/access/b/nC.O (II)I
      // 4be: istore 7
      // 4c0: goto 228
      // 4c3: ldc2_w 299086308
      // 4c6: l2i
      // 4c7: ldc_w -1279566893
      // 4ca: ixor
      // 4cb: istore 7
      // 4cd: iload 7
      // 4cf: ldc2_w -53886047
      // 4d2: l2i
      // 4d3: ldc_w -1991325624
      // 4d6: ixor
      // 4d7: invokestatic com/nnpg/aliceclient/access/b/nC.P (II)I
      // 4da: istore 7
      // 4dc: goto 228
      // 4df: ldc2_w 1464829481
      // 4e2: l2i
      // 4e3: ldc_w 272940526
      // 4e6: ixor
      // 4e7: istore 7
      // 4e9: iload 7
      // 4eb: ldc_w -1864360878
      // 4ee: i2l
      // 4ef: ldc_w -303762000
      // 4f2: i2l
      // 4f3: lxor
      // 4f4: l2i
      // 4f5: invokestatic com/nnpg/aliceclient/access/b/nC.Q (II)I
      // 4f8: istore 7
      // 4fa: goto 228
      // 4fd: ldc_w 67125004
      // 500: i2l
      // 501: ldc_w -924405319
      // 504: i2l
      // 505: lxor
      // 506: l2i
      // 507: istore 7
      // 509: iload 7
      // 50b: ldc2_w 869971290
      // 50e: l2i
      // 50f: ldc_w 298563985
      // 512: ixor
      // 513: invokestatic com/nnpg/aliceclient/access/b/nC.R (II)I
      // 516: istore 7
      // 518: goto 228
      // 51b: ldc2_w -1137513660
      // 51e: l2i
      // 51f: ldc_w 1655714321
      // 522: ixor
      // 523: ldc_w 1051598117
      // 526: i2l
      // 527: ldc_w 1003518987
      // 52a: i2l
      // 52b: lxor
      // 52c: l2i
      // 52d: ixor
      // 52e: ldc2_w -1037702559
      // 531: l2i
      // 532: ldc_w -669294735
      // 535: ixor
      // 536: iadd
      // 537: ldc_w -1410948778
      // 53a: i2l
      // 53b: ldc_w -787428796
      // 53e: i2l
      // 53f: lxor
      // 540: l2i
      // 541: invokestatic java/lang/Math.max (II)I
      // 544: ldc2_w -367277465
      // 547: l2i
      // 548: ldc_w -234861934
      // 54b: ixor
      // 54c: imul
      // 54d: ldc_w -2082840910
      // 550: i2l
      // 551: ldc_w -856027454
      // 554: i2l
      // 555: lxor
      // 556: l2i
      // 557: ixor
      // 558: istore 7
      // 55a: goto 228
      // 55d: ldc2_w 1865784688
      // 560: l2i
      // 561: ldc_w 767946709
      // 564: ixor
      // 565: istore 7
      // 567: iload 7
      // 569: ldc_w -516872212
      // 56c: i2l
      // 56d: ldc_w -1210460984
      // 570: i2l
      // 571: lxor
      // 572: l2i
      // 573: invokestatic com/nnpg/aliceclient/access/b/nC.S (II)I
      // 576: istore 7
      // 578: goto 228
      // 57b: ldc_w -160829173
      // 57e: i2l
      // 57f: ldc_w 2107079666
      // 582: i2l
      // 583: lxor
      // 584: l2i
      // 585: ldc2_w -851048304
      // 588: l2i
      // 589: ldc_w -851048301
      // 58c: ixor
      // 58d: idiv
      // 58e: ldc_w 82426490
      // 591: i2l
      // 592: ldc_w 215474753
      // 595: i2l
      // 596: lxor
      // 597: l2i
      // 598: ixor
      // 599: ldc2_w -2081406130
      // 59c: l2i
      // 59d: ldc_w 2113706811
      // 5a0: ixor
      // 5a1: imul
      // 5a2: bipush 13
      // 5a4: idiv
      // 5a5: ldc_w 1274886758
      // 5a8: i2l
      // 5a9: ldc_w -604743583
      // 5ac: i2l
      // 5ad: lxor
      // 5ae: l2i
      // 5af: iadd
      // 5b0: istore 7
      // 5b2: goto 228
      // 5b5: ldc_w 1314627803
      // 5b8: i2l
      // 5b9: ldc_w -1864795762
      // 5bc: i2l
      // 5bd: lxor
      // 5be: l2i
      // 5bf: istore 7
      // 5c1: iload 7
      // 5c3: ldc2_w 1780708388
      // 5c6: l2i
      // 5c7: ldc_w -1797522356
      // 5ca: ixor
      // 5cb: invokestatic com/nnpg/aliceclient/access/b/nC.T (II)I
      // 5ce: istore 7
      // 5d0: goto 228
      // 5d3: ldc2_w 521389645
      // 5d6: l2i
      // 5d7: ldc_w -2056374494
      // 5da: ixor
      // 5db: ldc_w 1278833917
      // 5de: i2l
      // 5df: ldc_w -883451490
      // 5e2: i2l
      // 5e3: lxor
      // 5e4: l2i
      // 5e5: iadd
      // 5e6: ldc2_w 1107388437
      // 5e9: l2i
      // 5ea: ldc_w 1107388444
      // 5ed: ixor
      // 5ee: idiv
      // 5ef: ldc2_w 115888801
      // 5f2: l2i
      // 5f3: ldc_w -1806727512
      // 5f6: ixor
      // 5f7: ixor
      // 5f8: istore 7
      // 5fa: goto 228
      // 5fd: ldc_w -1853632290
      // 600: i2l
      // 601: ldc_w 673340817
      // 604: i2l
      // 605: lxor
      // 606: l2i
      // 607: istore 7
      // 609: iload 7
      // 60b: ldc2_w 457455525
      // 60e: l2i
      // 60f: ldc_w -1315823618
      // 612: ixor
      // 613: invokestatic com/nnpg/aliceclient/access/b/nC.U (II)I
      // 616: istore 7
      // 618: goto 228
      // 61b: ldc_w -1343526232
      // 61e: i2l
      // 61f: ldc_w -43286550
      // 622: i2l
      // 623: lxor
      // 624: l2i
      // 625: istore 7
      // 627: iload 7
      // 629: ldc_w 963660129
      // 62c: i2l
      // 62d: ldc_w -1356342270
      // 630: i2l
      // 631: lxor
      // 632: l2i
      // 633: invokestatic com/nnpg/aliceclient/access/b/nC.V (II)I
      // 636: istore 7
      // 638: goto 290
      // 63b: ldc_w 1923915375
      // 63e: i2l
      // 63f: ldc_w 539790125
      // 642: i2l
      // 643: lxor
      // 644: l2i
      // 645: ldc_w -1012756221
      // 648: i2l
      // 649: ldc_w -340100360
      // 64c: i2l
      // 64d: lxor
      // 64e: l2i
      // 64f: iadd
      // 650: ldc2_w -1066289465
      // 653: l2i
      // 654: ldc_w 485504080
      // 657: ixor
      // 658: isub
      // 659: ldc2_w -1189899003
      // 65c: l2i
      // 65d: ldc_w 854871776
      // 660: ixor
      // 661: isub
      // 662: ldc2_w -503127829
      // 665: l2i
      // 666: ldc_w -1486885056
      // 669: ixor
      // 66a: iadd
      // 66b: ldc2_w -71457199
      // 66e: l2i
      // 66f: ldc_w 1334655546
      // 672: ixor
      // 673: isub
      // 674: istore 7
      // 676: goto 290
      // 679: ldc2_w 61902576
      // 67c: l2i
      // 67d: ldc_w -816447419
      // 680: ixor
      // 681: istore 7
      // 683: iload 7
      // 685: ldc_w 24911398
      // 688: invokestatic com/nnpg/aliceclient/access/b/nC.W (II)I
      // 68b: istore 7
      // 68d: goto 228
      // 690: ldc2_w 1219244732
      // 693: l2i
      // 694: ldc_w 1535584204
      // 697: ixor
      // 698: ldc_w -241036735
      // 69b: isub
      // 69c: ldc_w -1450508270
      // 69f: i2l
      // 6a0: ldc_w 425798515
      // 6a3: i2l
      // 6a4: lxor
      // 6a5: l2i
      // 6a6: ixor
      // 6a7: istore 7
      // 6a9: goto 228
      // 6ac: ldc_w 208515327
      // 6af: i2l
      // 6b0: ldc_w 958246548
      // 6b3: i2l
      // 6b4: lxor
      // 6b5: l2i
      // 6b6: istore 7
      // 6b8: iload 7
      // 6ba: ldc2_w -1184527741
      // 6bd: l2i
      // 6be: ldc_w -1057623494
      // 6c1: ixor
      // 6c2: invokestatic com/nnpg/aliceclient/access/b/nC.X (II)I
      // 6c5: istore 7
      // 6c7: goto 228
      // 6ca: ldc_w -1874803736
      // 6cd: i2l
      // 6ce: ldc_w -768041804
      // 6d1: i2l
      // 6d2: lxor
      // 6d3: l2i
      // 6d4: ldc2_w 1108881814
      // 6d7: l2i
      // 6d8: ldc_w 287359374
      // 6db: ixor
      // 6dc: iadd
      // 6dd: ldc_w 771195390
      // 6e0: ixor
      // 6e1: ldc_w 433647789
      // 6e4: i2l
      // 6e5: ldc_w 230799023
      // 6e8: i2l
      // 6e9: lxor
      // 6ea: l2i
      // 6eb: ixor
      // 6ec: ldc2_w 1698752462
      // 6ef: l2i
      // 6f0: ldc_w -2143062010
      // 6f3: ixor
      // 6f4: iadd
      // 6f5: istore 7
      // 6f7: goto 228
      // 6fa: ldc_w 1127279451
      // 6fd: ldc_w -1907977818
      // 700: invokestatic java/lang/Math.max (II)I
      // 703: ldc2_w 1846316561
      // 706: l2i
      // 707: ldc_w -983489209
      // 70a: ixor
      // 70b: ixor
      // 70c: ldc_w -2131884333
      // 70f: i2l
      // 710: ldc_w -2131884336
      // 713: i2l
      // 714: lxor
      // 715: l2i
      // 716: idiv
      // 717: ldc_w 466774360
      // 71a: i2l
      // 71b: ldc_w 1629932265
      // 71e: i2l
      // 71f: lxor
      // 720: l2i
      // 721: imul
      // 722: ldc2_w -1702100603
      // 725: l2i
      // 726: ldc_w -1640941322
      // 729: ixor
      // 72a: ixor
      // 72b: istore 7
      // 72d: goto 228
      // 730: ldc2_w -1454359292
      // 733: l2i
      // 734: ldc_w -716321205
      // 737: ixor
      // 738: istore 7
      // 73a: iload 7
      // 73c: ldc_w -113914851
      // 73f: i2l
      // 740: ldc_w -2104203179
      // 743: i2l
      // 744: lxor
      // 745: l2i
      // 746: invokestatic com/nnpg/aliceclient/access/b/nC.Y (II)I
      // 749: istore 7
      // 74b: goto 228
      // 74e: ldc2_w 1896237973
      // 751: l2i
      // 752: ldc_w 863900873
      // 755: ixor
      // 756: ldc2_w 387084044
      // 759: l2i
      // 75a: ldc_w 1143643924
      // 75d: ixor
      // 75e: iadd
      // 75f: ldc_w -1279227071
      // 762: i2l
      // 763: ldc_w -1640559937
      // 766: i2l
      // 767: lxor
      // 768: l2i
      // 769: ixor
      // 76a: ldc2_w -2010266340
      // 76d: l2i
      // 76e: ldc_w -1674280162
      // 771: ixor
      // 772: ixor
      // 773: ldc_w -412225342
      // 776: i2l
      // 777: ldc_w 40791818
      // 77a: i2l
      // 77b: lxor
      // 77c: l2i
      // 77d: iadd
      // 77e: istore 7
      // 780: goto 228
      // 783: ldc_w 405659417
      // 786: i2l
      // 787: ldc_w 1680878678
      // 78a: i2l
      // 78b: lxor
      // 78c: l2i
      // 78d: istore 7
      // 78f: iload 7
      // 791: ldc_w 89937924
      // 794: i2l
      // 795: ldc_w -97993021
      // 798: i2l
      // 799: lxor
      // 79a: l2i
      // 79b: invokestatic com/nnpg/aliceclient/access/b/nC.Z (II)I
      // 79e: istore 7
      // 7a0: goto 228
      // 7a3: ldc2_w 1112833283
      // 7a6: l2i
      // 7a7: ldc_w -1369092272
      // 7aa: ixor
      // 7ab: istore 7
      // 7ad: iload 7
      // 7af: ldc2_w 47667122
      // 7b2: l2i
      // 7b3: ldc_w -1378708033
      // 7b6: ixor
      // 7b7: invokestatic com/nnpg/aliceclient/access/b/nC.aa (II)I
      // 7ba: istore 7
      // 7bc: goto 228
      // 7bf: ldc_w 2142646200
      // 7c2: i2l
      // 7c3: ldc_w 61594871
      // 7c6: i2l
      // 7c7: lxor
      // 7c8: l2i
      // 7c9: ldc_w -1502876827
      // 7cc: i2l
      // 7cd: ldc_w -1318832576
      // 7d0: i2l
      // 7d1: lxor
      // 7d2: l2i
      // 7d3: invokestatic java/lang/Math.max (II)I
      // 7d6: ldc2_w 46646994
      // 7d9: l2i
      // 7da: ldc_w -265986671
      // 7dd: ixor
      // 7de: iadd
      // 7df: ldc_w 433596632
      // 7e2: i2l
      // 7e3: ldc_w 433596639
      // 7e6: i2l
      // 7e7: lxor
      // 7e8: l2i
      // 7e9: idiv
      // 7ea: ldc_w 700217643
      // 7ed: i2l
      // 7ee: ldc_w 1472471191
      // 7f1: i2l
      // 7f2: lxor
      // 7f3: l2i
      // 7f4: isub
      // 7f5: istore 7
      // 7f7: goto 228
      // 7fa: ldc_w -1722491965
      // 7fd: i2l
      // 7fe: ldc_w 512002283
      // 801: i2l
      // 802: lxor
      // 803: l2i
      // 804: ldc_w 1739927825
      // 807: i2l
      // 808: ldc_w -1435677736
      // 80b: i2l
      // 80c: lxor
      // 80d: l2i
      // 80e: isub
      // 80f: ldc_w -306291317
      // 812: i2l
      // 813: ldc_w 1963927242
      // 816: i2l
      // 817: lxor
      // 818: l2i
      // 819: invokestatic java/lang/Math.max (II)I
      // 81c: ldc2_w -1437470771
      // 81f: l2i
      // 820: ldc_w -1437470780
      // 823: ixor
      // 824: idiv
      // 825: ldc2_w 1434250150
      // 828: l2i
      // 829: ldc_w 1009268852
      // 82c: ixor
      // 82d: ixor
      // 82e: istore 7
      // 830: goto 228
      // 833: ldc_w -1961445294
      // 836: istore 7
      // 838: iload 7
      // 83a: ldc2_w -2144844239
      // 83d: l2i
      // 83e: ldc_w -1831429033
      // 841: ixor
      // 842: invokestatic com/nnpg/aliceclient/access/b/nC.ab (II)I
      // 845: istore 7
      // 847: goto 2a8
      // 84a: ldc2_w -323509437
      // 84d: l2i
      // 84e: ldc_w -2089657013
      // 851: ixor
      // 852: ldc_w -2055208102
      // 855: isub
      // 856: ldc_w 1413551915
      // 859: i2l
      // 85a: ldc_w 1413551907
      // 85d: i2l
      // 85e: lxor
      // 85f: l2i
      // 860: idiv
      // 861: ldc_w -647612086
      // 864: i2l
      // 865: ldc_w -1036232456
      // 868: i2l
      // 869: lxor
      // 86a: l2i
      // 86b: ixor
      // 86c: istore 7
      // 86e: goto 2a8
      // 871: ldc_w 1692670843
      // 874: i2l
      // 875: ldc_w 2108049212
      // 878: i2l
      // 879: lxor
      // 87a: l2i
      // 87b: ldc_w -268066303
      // 87e: i2l
      // 87f: ldc_w -823931082
      // 882: i2l
      // 883: lxor
      // 884: l2i
      // 885: isub
      // 886: ldc_w -2116231103
      // 889: i2l
      // 88a: ldc_w 575868270
      // 88d: i2l
      // 88e: lxor
      // 88f: l2i
      // 890: iadd
      // 891: ldc_w -1052453698
      // 894: i2l
      // 895: ldc_w 1386770327
      // 898: i2l
      // 899: lxor
      // 89a: l2i
      // 89b: invokestatic java/lang/Math.max (II)I
      // 89e: ldc2_w -898926910
      // 8a1: l2i
      // 8a2: ldc_w -1572047766
      // 8a5: ixor
      // 8a6: iadd
      // 8a7: istore 7
      // 8a9: goto 2a8
      // 8ac: ldc_w 2080084121
      // 8af: i2l
      // 8b0: ldc_w 1758964057
      // 8b3: i2l
      // 8b4: lxor
      // 8b5: l2i
      // 8b6: ldc_w -451803962
      // 8b9: i2l
      // 8ba: ldc_w -614114947
      // 8bd: i2l
      // 8be: lxor
      // 8bf: l2i
      // 8c0: isub
      // 8c1: ldc2_w -218982365
      // 8c4: l2i
      // 8c5: ldc_w 1488820848
      // 8c8: ixor
      // 8c9: iadd
      // 8ca: ldc_w 452456244
      // 8cd: i2l
      // 8ce: ldc_w 1502784715
      // 8d1: i2l
      // 8d2: lxor
      // 8d3: l2i
      // 8d4: ixor
      // 8d5: ldc_w 1555824255
      // 8d8: i2l
      // 8d9: ldc_w 1308417867
      // 8dc: i2l
      // 8dd: lxor
      // 8de: l2i
      // 8df: invokestatic java/lang/Math.max (II)I
      // 8e2: ldc_w -890579121
      // 8e5: i2l
      // 8e6: ldc_w -1665570422
      // 8e9: i2l
      // 8ea: lxor
      // 8eb: l2i
      // 8ec: isub
      // 8ed: istore 7
      // 8ef: goto 2a8
      // 8f2: ldc2_w -760715792
      // 8f5: l2i
      // 8f6: ldc_w 1082689386
      // 8f9: ixor
      // 8fa: istore 7
      // 8fc: iload 7
      // 8fe: ldc_w 1402999808
      // 901: i2l
      // 902: ldc_w 682961989
      // 905: i2l
      // 906: lxor
      // 907: l2i
      // 908: invokestatic com/nnpg/aliceclient/access/b/nC.ac (II)I
      // 90b: istore 7
      // 90d: goto 2a8
      // 910: ldc2_w -1558046658
      // 913: l2i
      // 914: ldc_w -263010059
      // 917: ixor
      // 918: ldc_w -1582820928
      // 91b: i2l
      // 91c: ldc_w 642948485
      // 91f: i2l
      // 920: lxor
      // 921: l2i
      // 922: ixor
      // 923: ldc_w 518456752
      // 926: i2l
      // 927: ldc_w 1457835520
      // 92a: i2l
      // 92b: lxor
      // 92c: l2i
      // 92d: ixor
      // 92e: ldc2_w 1341727782
      // 931: l2i
      // 932: ldc_w -29835538
      // 935: ixor
      // 936: ixor
      // 937: ldc_w 273887141
      // 93a: i2l
      // 93b: ldc_w -620102477
      // 93e: i2l
      // 93f: lxor
      // 940: l2i
      // 941: ixor
      // 942: istore 7
      // 944: goto 2a8
      // 947: ldc_w -1230559380
      // 94a: i2l
      // 94b: ldc_w 612877814
      // 94e: i2l
      // 94f: lxor
      // 950: l2i
      // 951: ldc_w -962805754
      // 954: i2l
      // 955: ldc_w 1945608209
      // 958: i2l
      // 959: lxor
      // 95a: l2i
      // 95b: ixor
      // 95c: ldc_w -558675234
      // 95f: iadd
      // 960: ldc_w 1312894626
      // 963: i2l
      // 964: ldc_w 845836704
      // 967: i2l
      // 968: lxor
      // 969: l2i
      // 96a: ixor
      // 96b: ldc_w -1581610425
      // 96e: i2l
      // 96f: ldc_w 2090064468
      // 972: i2l
      // 973: lxor
      // 974: l2i
      // 975: isub
      // 976: ldc2_w -153190318
      // 979: l2i
      // 97a: ldc_w 1078453026
      // 97d: ixor
      // 97e: isub
      // 97f: istore 7
      // 981: goto 2a8
      // 984: ldc2_w 2112089865
      // 987: l2i
      // 988: ldc_w 1751150463
      // 98b: ixor
      // 98c: ldc_w 1370570582
      // 98f: i2l
      // 990: ldc_w 1370570578
      // 993: i2l
      // 994: lxor
      // 995: l2i
      // 996: idiv
      // 997: ldc_w 1845595779
      // 99a: invokestatic java/lang/Math.max (II)I
      // 99d: ldc_w -555455828
      // 9a0: i2l
      // 9a1: ldc_w 1493878069
      // 9a4: i2l
      // 9a5: lxor
      // 9a6: l2i
      // 9a7: isub
      // 9a8: istore 7
      // 9aa: goto 2a8
      // 9ad: ldc2_w -2046707698
      // 9b0: l2i
      // 9b1: ldc_w 200544273
      // 9b4: ixor
      // 9b5: ldc2_w 1334168997
      // 9b8: l2i
      // 9b9: ldc_w 1334168993
      // 9bc: ixor
      // 9bd: idiv
      // 9be: ldc_w 1536139622
      // 9c1: i2l
      // 9c2: ldc_w 1592559239
      // 9c5: i2l
      // 9c6: lxor
      // 9c7: l2i
      // 9c8: iadd
      // 9c9: ldc2_w 1498657215
      // 9cc: l2i
      // 9cd: ldc_w 659900513
      // 9d0: ixor
      // 9d1: isub
      // 9d2: ldc_w 456486753
      // 9d5: i2l
      // 9d6: ldc_w -1744950901
      // 9d9: i2l
      // 9da: lxor
      // 9db: l2i
      // 9dc: ixor
      // 9dd: istore 7
      // 9df: goto 2a8
      // 9e2: ldc2_w 1695143909
      // 9e5: l2i
      // 9e6: ldc_w -2080953168
      // 9e9: ixor
      // 9ea: ldc2_w 1093588752
      // 9ed: l2i
      // 9ee: ldc_w 1093588760
      // 9f1: ixor
      // 9f2: idiv
      // 9f3: ldc_w 1225119680
      // 9f6: i2l
      // 9f7: ldc_w -1556665905
      // 9fa: i2l
      // 9fb: lxor
      // 9fc: l2i
      // 9fd: imul
      // 9fe: ldc2_w -623024225
      // a01: l2i
      // a02: ldc_w 2063008434
      // a05: ixor
      // a06: isub
      // a07: ldc_w -1475989249
      // a0a: i2l
      // a0b: ldc_w -1937034705
      // a0e: i2l
      // a0f: lxor
      // a10: l2i
      // a11: iadd
      // a12: istore 7
      // a14: goto 2a8
      // a17: ldc_w -1251575316
      // a1a: i2l
      // a1b: ldc_w 949211635
      // a1e: i2l
      // a1f: lxor
      // a20: l2i
      // a21: ldc_w -3401215
      // a24: i2l
      // a25: ldc_w -3401211
      // a28: i2l
      // a29: lxor
      // a2a: l2i
      // a2b: idiv
      // a2c: ldc_w 444660725
      // a2f: i2l
      // a30: ldc_w 535026708
      // a33: i2l
      // a34: lxor
      // a35: l2i
      // a36: iadd
      // a37: ldc2_w 545061580
      // a3a: l2i
      // a3b: ldc_w 1585054482
      // a3e: ixor
      // a3f: isub
      // a40: ldc_w 1651223244
      // a43: i2l
      // a44: ldc_w -291443674
      // a47: i2l
      // a48: lxor
      // a49: l2i
      // a4a: ixor
      // a4b: istore 7
      // a4d: goto 2a8
      // a50: ldc_w 1834795208
      // a53: istore 7
      // a55: iload 7
      // a57: ldc_w 1940953647
      // a5a: i2l
      // a5b: ldc_w -2091180538
      // a5e: i2l
      // a5f: lxor
      // a60: l2i
      // a61: invokestatic com/nnpg/aliceclient/access/b/nC.ad (II)I
      // a64: istore 7
      // a66: goto 2a8
      // a69: ldc2_w 860482648
      // a6c: l2i
      // a6d: ldc_w 1361652675
      // a70: ixor
      // a71: istore 7
      // a73: iload 7
      // a75: ldc2_w 215748437
      // a78: l2i
      // a79: ldc_w -1457617362
      // a7c: ixor
      // a7d: invokestatic com/nnpg/aliceclient/access/b/nC.ae (II)I
      // a80: istore 7
      // a82: goto 2a8
      // a85: ldc2_w -353001911
      // a88: l2i
      // a89: ldc_w -1763152634
      // a8c: ixor
      // a8d: istore 7
      // a8f: iload 7
      // a91: ldc2_w -1319554980
      // a94: l2i
      // a95: ldc_w -10578222
      // a98: ixor
      // a99: invokestatic com/nnpg/aliceclient/access/b/nC.af (II)I
      // a9c: istore 7
      // a9e: goto 228
      // aa1: ldc_w -1902481792
      // aa4: i2l
      // aa5: ldc_w -919827305
      // aa8: i2l
      // aa9: lxor
      // aaa: l2i
      // aab: istore 7
      // aad: iload 7
      // aaf: ldc2_w 1954979773
      // ab2: l2i
      // ab3: ldc_w -63632557
      // ab6: ixor
      // ab7: invokestatic com/nnpg/aliceclient/access/b/nC.ag (II)I
      // aba: istore 7
      // abc: goto 300
      // abf: ldc_w -590740797
      // ac2: i2l
      // ac3: ldc_w 271354998
      // ac6: i2l
      // ac7: lxor
      // ac8: l2i
      // ac9: istore 7
      // acb: iload 7
      // acd: ldc2_w 298322918
      // ad0: l2i
      // ad1: ldc_w -266972022
      // ad4: ixor
      // ad5: invokestatic com/nnpg/aliceclient/access/b/nC.ah (II)I
      // ad8: istore 7
      // ada: goto 228
      // add: ldc2_w 1453509735
      // ae0: l2i
      // ae1: ldc_w 1352808767
      // ae4: ixor
      // ae5: ldc2_w -510831323
      // ae8: l2i
      // ae9: ldc_w -1505700050
      // aec: ixor
      // aed: isub
      // aee: ldc2_w 1139874962
      // af1: l2i
      // af2: ldc_w 1139874970
      // af5: ixor
      // af6: idiv
      // af7: ldc2_w 2019117698
      // afa: l2i
      // afb: ldc_w 590466222
      // afe: ixor
      // aff: iadd
      // b00: ldc2_w 1894997689
      // b03: l2i
      // b04: ldc_w 1321692421
      // b07: ixor
      // b08: iadd
      // b09: istore 7
      // b0b: goto 228
      // b0e: ldc2_w 420427457
      // b11: l2i
      // b12: ldc_w -503632138
      // b15: ixor
      // b16: ldc2_w -612856570
      // b19: l2i
      // b1a: ldc_w 538107032
      // b1d: ixor
      // b1e: ixor
      // b1f: ldc_w -988421907
      // b22: i2l
      // b23: ldc_w 1969968172
      // b26: i2l
      // b27: lxor
      // b28: l2i
      // b29: imul
      // b2a: ldc_w 742623097
      // b2d: i2l
      // b2e: ldc_w 1093986530
      // b31: i2l
      // b32: lxor
      // b33: l2i
      // b34: iadd
      // b35: ldc2_w -295075528
      // b38: l2i
      // b39: ldc_w 1123343731
      // b3c: ixor
      // b3d: iadd
      // b3e: istore 7
      // b40: goto 228
      // b43: ldc_w -743132561
      // b46: i2l
      // b47: ldc_w -709605577
      // b4a: i2l
      // b4b: lxor
      // b4c: l2i
      // b4d: ldc_w 1418069665
      // b50: i2l
      // b51: ldc_w 323716266
      // b54: i2l
      // b55: lxor
      // b56: l2i
      // b57: isub
      // b58: ldc2_w -1507585926
      // b5b: l2i
      // b5c: ldc_w -1507585934
      // b5f: ixor
      // b60: idiv
      // b61: ldc2_w -249194360
      // b64: l2i
      // b65: ldc_w -1437786460
      // b68: ixor
      // b69: iadd
      // b6a: ldc2_w -168720333
      // b6d: l2i
      // b6e: ldc_w -876233841
      // b71: ixor
      // b72: iadd
      // b73: istore 7
      // b75: goto 228
      // b78: ldc2_w -1188622822
      // b7b: l2i
      // b7c: ldc_w 2141703053
      // b7f: ixor
      // b80: ldc2_w -956594124
      // b83: l2i
      // b84: ldc_w 1807186614
      // b87: ixor
      // b88: iadd
      // b89: ldc2_w 1440150406
      // b8c: l2i
      // b8d: ldc_w -1990681819
      // b90: ixor
      // b91: imul
      // b92: ldc2_w -828914449
      // b95: l2i
      // b96: ldc_w -1275636435
      // b99: ixor
      // b9a: invokestatic java/lang/Math.max (II)I
      // b9d: ldc_w 1116789884
      // ba0: ixor
      // ba1: ldc_w 1796607434
      // ba4: i2l
      // ba5: ldc_w 979687236
      // ba8: i2l
      // ba9: lxor
      // baa: l2i
      // bab: iadd
      // bac: istore 7
      // bae: goto 228
      // bb1: ldc_w 1688501388
      // bb4: i2l
      // bb5: ldc_w 1654950356
      // bb8: i2l
      // bb9: lxor
      // bba: l2i
      // bbb: istore 7
      // bbd: iload 7
      // bbf: ldc_w -1945230628
      // bc2: i2l
      // bc3: ldc_w 1125013029
      // bc6: i2l
      // bc7: lxor
      // bc8: l2i
      // bc9: invokestatic com/nnpg/aliceclient/access/b/nC.ai (II)I
      // bcc: istore 7
      // bce: goto 228
      // bd1: ldc_w 1209318522
      // bd4: i2l
      // bd5: ldc_w -773539773
      // bd8: i2l
      // bd9: lxor
      // bda: l2i
      // bdb: ldc_w -2063130011
      // bde: i2l
      // bdf: ldc_w -54081393
      // be2: i2l
      // be3: lxor
      // be4: l2i
      // be5: iadd
      // be6: ldc_w 1665749904
      // be9: i2l
      // bea: ldc_w -519596708
      // bed: i2l
      // bee: lxor
      // bef: l2i
      // bf0: isub
      // bf1: istore 7
      // bf3: goto 228
      // bf6: ldc2_w 1554821451
      // bf9: l2i
      // bfa: ldc_w -1954812410
      // bfd: ixor
      // bfe: istore 7
      // c00: iload 7
      // c02: ldc2_w -1880007187
      // c05: l2i
      // c06: ldc_w 978122520
      // c09: ixor
      // c0a: invokestatic com/nnpg/aliceclient/access/b/nC.aj (II)I
      // c0d: istore 7
      // c0f: goto 228
      // c12: ldc2_w 1135364703
      // c15: l2i
      // c16: ldc_w 1168948999
      // c19: ixor
      // c1a: ldc2_w 2023258279
      // c1d: l2i
      // c1e: ldc_w 1062599340
      // c21: ixor
      // c22: isub
      // c23: ldc2_w -1100628247
      // c26: l2i
      // c27: ldc_w -1100628255
      // c2a: ixor
      // c2b: idiv
      // c2c: ldc_w -1226849644
      // c2f: i2l
      // c30: ldc_w -306756424
      // c33: i2l
      // c34: lxor
      // c35: l2i
      // c36: iadd
      // c37: ldc2_w -7236855
      // c3a: l2i
      // c3b: ldc_w -1046110027
      // c3e: ixor
      // c3f: iadd
      // c40: istore 7
      // c42: goto 228
      // c45: ldc_w -710385188
      // c48: i2l
      // c49: ldc_w 424603497
      // c4c: i2l
      // c4d: lxor
      // c4e: l2i
      // c4f: istore 7
      // c51: iload 7
      // c53: ldc2_w -374496091
      // c56: l2i
      // c57: ldc_w 981729748
      // c5a: ixor
      // c5b: invokestatic com/nnpg/aliceclient/access/b/nC.ak (II)I
      // c5e: istore 7
      // c60: goto 228
      // c63: ldc_w 391056227
      // c66: i2l
      // c67: ldc_w -958838365
      // c6a: i2l
      // c6b: lxor
      // c6c: l2i
      // c6d: istore 7
      // c6f: iload 7
      // c71: ldc_w 1623823122
      // c74: i2l
      // c75: ldc_w 710914135
      // c78: i2l
      // c79: lxor
      // c7a: l2i
      // c7b: invokestatic com/nnpg/aliceclient/access/b/nC.al (II)I
      // c7e: istore 7
      // c80: goto 318
      // c83: ldc_w -1960314371
      // c86: i2l
      // c87: ldc_w 1627394871
      // c8a: i2l
      // c8b: lxor
      // c8c: l2i
      // c8d: istore 7
      // c8f: iload 7
      // c91: ldc2_w 144232848
      // c94: l2i
      // c95: ldc_w 2117473186
      // c98: ixor
      // c99: invokestatic com/nnpg/aliceclient/access/b/nC.am (II)I
      // c9c: istore 7
      // c9e: goto 318
      // ca1: ldc2_w 594430485
      // ca4: l2i
      // ca5: ldc_w -867421757
      // ca8: ixor
      // ca9: ldc2_w 1459026634
      // cac: l2i
      // cad: ldc_w -1310622672
      // cb0: ixor
      // cb1: invokestatic java/lang/Math.max (II)I
      // cb4: ldc_w 1119519017
      // cb7: i2l
      // cb8: ldc_w 1340009742
      // cbb: i2l
      // cbc: lxor
      // cbd: l2i
      // cbe: iadd
      // cbf: istore 7
      // cc1: goto 33c
      // cc4: ldc_w 751673054
      // cc7: i2l
      // cc8: ldc_w 1063587344
      // ccb: i2l
      // ccc: lxor
      // ccd: l2i
      // cce: istore 7
      // cd0: iload 7
      // cd2: ldc_w -1942917653
      // cd5: i2l
      // cd6: ldc_w -2022480129
      // cd9: i2l
      // cda: lxor
      // cdb: l2i
      // cdc: invokestatic com/nnpg/aliceclient/access/b/nC.an (II)I
      // cdf: istore 7
      // ce1: goto 318
      // ce4: ldc_w -1124896943
      // ce7: i2l
      // ce8: ldc_w 304483482
      // ceb: i2l
      // cec: lxor
      // ced: l2i
      // cee: istore 7
      // cf0: iload 7
      // cf2: ldc_w -142451834
      // cf5: i2l
      // cf6: ldc_w -1257747693
      // cf9: i2l
      // cfa: lxor
      // cfb: l2i
      // cfc: invokestatic com/nnpg/aliceclient/access/b/nC.ao (II)I
      // cff: istore 7
      // d01: goto 318
      // d04: ldc_w -1884288552
      // d07: i2l
      // d08: ldc_w 1620210190
      // d0b: i2l
      // d0c: lxor
      // d0d: l2i
      // d0e: ldc2_w -244074712
      // d11: l2i
      // d12: ldc_w 375665106
      // d15: ixor
      // d16: invokestatic java/lang/Math.max (II)I
      // d19: ldc2_w 1997245805
      // d1c: l2i
      // d1d: ldc_w 2054152522
      // d20: ixor
      // d21: iadd
      // d22: istore 7
      // d24: goto 33c
      // d27: ldc2_w -409162128
      // d2a: l2i
      // d2b: ldc_w 146724262
      // d2e: ixor
      // d2f: ldc2_w 528873537
      // d32: l2i
      // d33: ldc_w -124617029
      // d36: ixor
      // d37: invokestatic java/lang/Math.max (II)I
      // d3a: ldc_w 748798571
      // d3d: i2l
      // d3e: ldc_w 566603340
      // d41: i2l
      // d42: lxor
      // d43: l2i
      // d44: iadd
      // d45: istore 7
      // d47: goto 33c
      // d4a: ldc_w 2067137200
      // d4d: i2l
      // d4e: ldc_w -1211069435
      // d51: i2l
      // d52: lxor
      // d53: l2i
      // d54: ldc_w 923467048
      // d57: i2l
      // d58: ldc_w -1866117716
      // d5b: i2l
      // d5c: lxor
      // d5d: l2i
      // d5e: iadd
      // d5f: ldc2_w -1475812208
      // d62: l2i
      // d63: ldc_w 430966181
      // d66: ixor
      // d67: imul
      // d68: ldc_w 1436860501
      // d6b: i2l
      // d6c: ldc_w 1436860506
      // d6f: i2l
      // d70: lxor
      // d71: l2i
      // d72: idiv
      // d73: ldc_w 548237100
      // d76: i2l
      // d77: ldc_w -1209477453
      // d7a: i2l
      // d7b: lxor
      // d7c: l2i
      // d7d: invokestatic java/lang/Math.max (II)I
      // d80: ldc_w 957017062
      // d83: i2l
      // d84: ldc_w -1223642234
      // d87: i2l
      // d88: lxor
      // d89: l2i
      // d8a: iadd
      // d8b: istore 7
      // d8d: goto 228
      // d90: ldc_w -1659658061
      // d93: i2l
      // d94: ldc_w -1238313854
      // d97: i2l
      // d98: lxor
      // d99: l2i
      // d9a: ldc2_w 607764851
      // d9d: l2i
      // d9e: ldc_w 607764854
      // da1: ixor
      // da2: idiv
      // da3: ldc2_w -1997466557
      // da6: l2i
      // da7: ldc_w -1157712257
      // daa: ixor
      // dab: ixor
      // dac: ldc2_w 1864509783
      // daf: l2i
      // db0: ldc_w -999009517
      // db3: ixor
      // db4: iadd
      // db5: istore 7
      // db7: goto 2e8
      // try (121 -> 128): 1670 null
      // try (129 -> 165): 1670 null
      // try (166 -> 169): 1670 null
      // try (170 -> 174): 1670 null
   }

   private void m(nR param1) {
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
      // 000: ldc_w 919226846
      // 003: i2l
      // 004: ldc_w -1130413625
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w -2087675897
      // 00d: l2i
      // 00e: ldc_w 1023795772
      // 011: ixor
      // 012: ixor
      // 013: ldc2_w -891428771
      // 016: l2i
      // 017: ldc_w 1552689542
      // 01a: ixor
      // 01b: isub
      // 01c: istore 5
      // 01e: goto 09d
      // 021: aload 0
      // 022: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 025: dup
      // 026: astore 2
      // 027: monitorenter
      // 028: goto 236
      // 02b: aload 1
      // 02c: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 02f: ifeq 26b
      // 032: goto 287
      // 035: aload 2
      // 036: monitorexit
      // 037: goto 2af
      // 03a: return
      // 03b: aload 0
      // 03c: aload 1
      // 03d: invokevirtual com/nnpg/aliceclient/access/b/rx.o (Lcom/nnpg/aliceclient/access/b/nR;)Z
      // 040: ifne 2cd
      // 043: goto 2eb
      // 046: aload 0
      // 047: aload 1
      // 048: aload 0
      // 049: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.I ()V, ()V ]
      // 04e: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 051: aload 2
      // 052: monitorexit
      // 053: goto 326
      // 056: return
      // 057: aload 1
      // 058: dup
      // 059: getfield com/nnpg/aliceclient/access/b/nR.f I
      // 05c: dup_x1
      // 05d: ldc_w -369206898
      // 060: i2l
      // 061: ldc_w -369206897
      // 064: i2l
      // 065: lxor
      // 066: l2i
      // 067: iadd
      // 068: putfield com/nnpg/aliceclient/access/b/nR.f I
      // 06b: istore 3
      // 06c: aload 0
      // 06d: aload 1
      // 06e: aload 0
      // 06f: iload 3
      // 070: invokevirtual com/nnpg/aliceclient/access/b/rx.q (I)J
      // 073: invokevirtual com/nnpg/aliceclient/access/b/rx.t (Lcom/nnpg/aliceclient/access/b/nR;J)Z
      // 076: ifne 342
      // 079: goto 363
      // 07c: aload 0
      // 07d: aload 1
      // 07e: aload 0
      // 07f: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.N ()V, ()V ]
      // 084: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 087: goto 3a3
      // 08a: aload 2
      // 08b: monitorexit
      // 08c: goto 3c6
      // 08f: goto 3f4
      // 092: astore 4
      // 094: aload 2
      // 095: monitorexit
      // 096: goto 42b
      // 099: aload 4
      // 09b: athrow
      // 09c: return
      // 09d: iload 5
      // 09f: tableswitch -126 -1636915129 -1636915128 -126 153
      // 0b4: iload 5
      // 0b6: tableswitch -139 -1034939179 -1034939172 -112 -95 -96 -139 -123 165 -129 -124
      // 0e4: iload 5
      // 0e6: tableswitch -106 672468376 672468380 -92 -87 -106 204 -74
      // 108: iload 5
      // 10a: tableswitch -120 1859316861 1859316862 263 -120
      // 120: iload 5
      // 122: tableswitch -137 -867481967 -867481966 273 -137
      // 138: nop
      // 139: invokestatic com/nnpg/aliceclient/core/friend/Friends.get ()Lcom/nnpg/aliceclient/core/friend/Friends;
      // 13c: pop
      // 13d: ldc_w 512856144
      // 140: i2l
      // 141: ldc_w -2045078827
      // 144: i2l
      // 145: lxor
      // 146: l2i
      // 147: istore 5
      // 149: iload 5
      // 14b: ldc2_w 907969995
      // 14e: l2i
      // 14f: ldc_w 467094094
      // 152: ixor
      // 153: invokestatic com/nnpg/aliceclient/access/b/nC.ba (II)I
      // 156: istore 5
      // 158: goto 09d
      // 15b: ldc_w 1277421435
      // 15e: i2l
      // 15f: ldc_w 1277421435
      // 162: i2l
      // 163: lxor
      // 164: l2i
      // 165: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 168: bipush 107
      // 16a: aaload
      // 16b: bipush 32
      // 16d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 170: ldc2_w 4302055736160883905
      // 173: lxor
      // 174: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 177: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 17a: bipush 104
      // 17c: aaload
      // 17d: bipush 32
      // 17f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 182: ldc2_w 5023219945013965287
      // 185: lxor
      // 186: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 189: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 18c: bipush 105
      // 18e: aaload
      // 18f: bipush 32
      // 191: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 194: ldc2_w -6544817782398654590
      // 197: lxor
      // 198: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 19b: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 19e: bipush 106
      // 1a0: aaload
      // 1a1: bipush 32
      // 1a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1a6: ldc2_w 2774835063750855257
      // 1a9: lxor
      // 1aa: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ad: invokestatic com/nnpg/aliceclient/access/b/cg.o (IDDDD)Z
      // 1b0: pop
      // 1b1: return
      // 1b2: nop
      // 1b3: ldc2_w -1824809376
      // 1b6: l2i
      // 1b7: ldc_w -1824809368
      // 1ba: ixor
      // 1bb: ldc2_w 725023359
      // 1be: l2i
      // 1bf: ldc_w -725023356
      // 1c2: ixor
      // 1c3: ldc2_w 1158971150
      // 1c6: l2i
      // 1c7: ldc_w 1158971151
      // 1ca: ixor
      // 1cb: ldc2_w -117775204
      // 1ce: l2i
      // 1cf: ldc_w -117775209
      // 1d2: ixor
      // 1d3: ldc2_w 483125763
      // 1d6: l2i
      // 1d7: ldc_w -483130658
      // 1da: ixor
      // 1db: ldc2_w -411056692
      // 1de: l2i
      // 1df: ldc_w -411056691
      // 1e2: ixor
      // 1e3: ldc_w 1277084942
      // 1e6: i2l
      // 1e7: ldc_w 1277084941
      // 1ea: i2l
      // 1eb: lxor
      // 1ec: l2i
      // 1ed: invokestatic com/nnpg/aliceclient/access/b/U.f (IIIIIII)Z
      // 1f0: pop
      // 1f1: ldc_w -322418805
      // 1f4: i2l
      // 1f5: ldc_w 1268087939
      // 1f8: i2l
      // 1f9: lxor
      // 1fa: l2i
      // 1fb: istore 5
      // 1fd: iload 5
      // 1ff: ldc_w 165694256
      // 202: i2l
      // 203: ldc_w 1831532413
      // 206: i2l
      // 207: lxor
      // 208: l2i
      // 209: invokestatic com/nnpg/aliceclient/access/b/nC.bb (II)I
      // 20c: istore 5
      // 20e: goto 0e4
      // 211: pop
      // 212: ldc_w 891065990
      // 215: i2l
      // 216: ldc_w 891065991
      // 219: i2l
      // 21a: lxor
      // 21b: l2i
      // 21c: ldc2_w -2054253875
      // 21f: l2i
      // 220: ldc_w -2054253883
      // 223: ixor
      // 224: ldc_w 1047903290
      // 227: i2l
      // 228: ldc_w 1047903291
      // 22b: i2l
      // 22c: lxor
      // 22d: l2i
      // 22e: invokestatic com/nnpg/aliceclient/access/b/sC.aa (ZII)Z
      // 231: pop
      // 232: return
      // 233: nop
      // 234: aconst_null
      // 235: athrow
      // 236: ldc2_w -1503445897
      // 239: l2i
      // 23a: ldc_w -138476212
      // 23d: ixor
      // 23e: ldc_w -1489923209
      // 241: i2l
      // 242: ldc_w -1693947736
      // 245: i2l
      // 246: lxor
      // 247: l2i
      // 248: imul
      // 249: ldc_w 1269111902
      // 24c: i2l
      // 24d: ldc_w 1546315650
      // 250: i2l
      // 251: lxor
      // 252: l2i
      // 253: iadd
      // 254: ldc2_w 22537572
      // 257: l2i
      // 258: ldc_w -51048023
      // 25b: ixor
      // 25c: imul
      // 25d: ldc2_w -1624597498
      // 260: l2i
      // 261: ldc_w 2057552851
      // 264: ixor
      // 265: ixor
      // 266: istore 5
      // 268: goto 0b4
      // 26b: ldc2_w -1886036539
      // 26e: l2i
      // 26f: ldc_w 1283661905
      // 272: ixor
      // 273: istore 5
      // 275: iload 5
      // 277: ldc2_w 263642987
      // 27a: l2i
      // 27b: ldc_w 178624389
      // 27e: ixor
      // 27f: invokestatic com/nnpg/aliceclient/access/b/nC.bc (II)I
      // 282: istore 5
      // 284: goto 0b4
      // 287: ldc2_w -1358286540
      // 28a: l2i
      // 28b: ldc_w 1967257710
      // 28e: ixor
      // 28f: ldc2_w -1826494168
      // 292: l2i
      // 293: ldc_w -1826494164
      // 296: ixor
      // 297: idiv
      // 298: ldc2_w 1970245062
      // 29b: l2i
      // 29c: ldc_w 958409875
      // 29f: ixor
      // 2a0: ixor
      // 2a1: ldc2_w 1267055209
      // 2a4: l2i
      // 2a5: ldc_w 856227248
      // 2a8: ixor
      // 2a9: ixor
      // 2aa: istore 5
      // 2ac: goto 0b4
      // 2af: ldc2_w 1027676801
      // 2b2: l2i
      // 2b3: ldc_w -1179514510
      // 2b6: ixor
      // 2b7: istore 5
      // 2b9: iload 5
      // 2bb: ldc_w -108855509
      // 2be: i2l
      // 2bf: ldc_w -1634504102
      // 2c2: i2l
      // 2c3: lxor
      // 2c4: l2i
      // 2c5: invokestatic com/nnpg/aliceclient/access/b/nC.bd (II)I
      // 2c8: istore 5
      // 2ca: goto 0b4
      // 2cd: ldc2_w 1664978063
      // 2d0: l2i
      // 2d1: ldc_w -1983903815
      // 2d4: ixor
      // 2d5: istore 5
      // 2d7: iload 5
      // 2d9: ldc_w -2077401789
      // 2dc: i2l
      // 2dd: ldc_w 1538103832
      // 2e0: i2l
      // 2e1: lxor
      // 2e2: l2i
      // 2e3: invokestatic com/nnpg/aliceclient/access/b/nC.be (II)I
      // 2e6: istore 5
      // 2e8: goto 0b4
      // 2eb: ldc_w -763520299
      // 2ee: i2l
      // 2ef: ldc_w 1438043142
      // 2f2: i2l
      // 2f3: lxor
      // 2f4: l2i
      // 2f5: ldc_w 910389886
      // 2f8: i2l
      // 2f9: ldc_w 1745459653
      // 2fc: i2l
      // 2fd: lxor
      // 2fe: l2i
      // 2ff: isub
      // 300: ldc2_w -24200875
      // 303: l2i
      // 304: ldc_w -1002788140
      // 307: ixor
      // 308: imul
      // 309: ldc_w 1144793512
      // 30c: i2l
      // 30d: ldc_w 1831967305
      // 310: i2l
      // 311: lxor
      // 312: l2i
      // 313: invokestatic java/lang/Math.max (II)I
      // 316: ldc_w 1275691058
      // 319: i2l
      // 31a: ldc_w -1596904449
      // 31d: i2l
      // 31e: lxor
      // 31f: l2i
      // 320: ixor
      // 321: istore 5
      // 323: goto 0b4
      // 326: ldc2_w 1869179874
      // 329: l2i
      // 32a: ldc_w -1195485956
      // 32d: ixor
      // 32e: istore 5
      // 330: iload 5
      // 332: ldc2_w -757465856
      // 335: l2i
      // 336: ldc_w 809678348
      // 339: ixor
      // 33a: invokestatic com/nnpg/aliceclient/access/b/nC.bf (II)I
      // 33d: istore 5
      // 33f: goto 0b4
      // 342: ldc2_w 2004827837
      // 345: l2i
      // 346: ldc_w -1818907682
      // 349: ixor
      // 34a: ldc2_w 1751698093
      // 34d: l2i
      // 34e: ldc_w 1451775638
      // 351: ixor
      // 352: isub
      // 353: ldc_w -1388770036
      // 356: i2l
      // 357: ldc_w 589691324
      // 35a: i2l
      // 35b: lxor
      // 35c: l2i
      // 35d: ixor
      // 35e: istore 5
      // 360: goto 0e4
      // 363: ldc2_w -691894576
      // 366: l2i
      // 367: ldc_w -1114556725
      // 36a: ixor
      // 36b: ldc_w -288253035
      // 36e: i2l
      // 36f: ldc_w 809815102
      // 372: i2l
      // 373: lxor
      // 374: l2i
      // 375: ixor
      // 376: ldc2_w -4784157
      // 379: l2i
      // 37a: ldc_w -4784156
      // 37d: ixor
      // 37e: idiv
      // 37f: ldc_w -1961376908
      // 382: i2l
      // 383: ldc_w 1686162477
      // 386: i2l
      // 387: lxor
      // 388: l2i
      // 389: imul
      // 38a: ldc2_w 1373392322
      // 38d: l2i
      // 38e: ldc_w -1111307421
      // 391: ixor
      // 392: invokestatic java/lang/Math.max (II)I
      // 395: ldc2_w -483999940
      // 398: l2i
      // 399: ldc_w -657442363
      // 39c: ixor
      // 39d: iadd
      // 39e: istore 5
      // 3a0: goto 0e4
      // 3a3: ldc_w 1554765696
      // 3a6: i2l
      // 3a7: ldc_w -1203682589
      // 3aa: i2l
      // 3ab: lxor
      // 3ac: l2i
      // 3ad: ldc_w -1600601385
      // 3b0: i2l
      // 3b1: ldc_w -1636278548
      // 3b4: i2l
      // 3b5: lxor
      // 3b6: l2i
      // 3b7: isub
      // 3b8: ldc2_w -1710043227
      // 3bb: l2i
      // 3bc: ldc_w 336476949
      // 3bf: ixor
      // 3c0: ixor
      // 3c1: istore 5
      // 3c3: goto 0e4
      // 3c6: ldc_w -713598050
      // 3c9: i2l
      // 3ca: ldc_w 1576533359
      // 3cd: i2l
      // 3ce: lxor
      // 3cf: l2i
      // 3d0: ldc_w -1254858899
      // 3d3: i2l
      // 3d4: ldc_w 875275831
      // 3d7: i2l
      // 3d8: lxor
      // 3d9: l2i
      // 3da: iadd
      // 3db: ldc_w -1093344512
      // 3de: i2l
      // 3df: ldc_w -1093344508
      // 3e2: i2l
      // 3e3: lxor
      // 3e4: l2i
      // 3e5: idiv
      // 3e6: ldc2_w 52439492
      // 3e9: l2i
      // 3ea: ldc_w -646761539
      // 3ed: ixor
      // 3ee: isub
      // 3ef: istore 5
      // 3f1: goto 0e4
      // 3f4: ldc_w -1303925842
      // 3f7: i2l
      // 3f8: ldc_w 1729638057
      // 3fb: i2l
      // 3fc: lxor
      // 3fd: l2i
      // 3fe: ldc2_w -372130724
      // 401: l2i
      // 402: ldc_w -1220375734
      // 405: ixor
      // 406: invokestatic java/lang/Math.max (II)I
      // 409: ldc2_w -1537350258
      // 40c: l2i
      // 40d: ldc_w -1537350259
      // 410: ixor
      // 411: idiv
      // 412: ldc2_w -1055160322
      // 415: l2i
      // 416: ldc_w 1045808865
      // 419: ixor
      // 41a: iadd
      // 41b: ldc_w -472362238
      // 41e: i2l
      // 41f: ldc_w 359122999
      // 422: i2l
      // 423: lxor
      // 424: l2i
      // 425: isub
      // 426: istore 5
      // 428: goto 0e4
      // 42b: ldc2_w -1418425127
      // 42e: l2i
      // 42f: ldc_w -380613897
      // 432: ixor
      // 433: ldc2_w 1271299811
      // 436: l2i
      // 437: ldc_w 1398160424
      // 43a: ixor
      // 43b: ixor
      // 43c: ldc2_w 1680256507
      // 43f: l2i
      // 440: ldc_w 1680256511
      // 443: ixor
      // 444: idiv
      // 445: ldc2_w 1009460135
      // 448: l2i
      // 449: ldc_w 960548420
      // 44c: ixor
      // 44d: iadd
      // 44e: ldc2_w -1832931474
      // 451: l2i
      // 452: ldc_w 1122887392
      // 455: ixor
      // 456: ixor
      // 457: istore 5
      // 459: goto 120
      // 45c: ldc_w 148025958
      // 45f: i2l
      // 460: ldc_w 823988964
      // 463: i2l
      // 464: lxor
      // 465: l2i
      // 466: ldc2_w -753648241
      // 469: l2i
      // 46a: ldc_w 1731835182
      // 46d: ixor
      // 46e: imul
      // 46f: ldc_w 693883628
      // 472: i2l
      // 473: ldc_w 1927150040
      // 476: i2l
      // 477: lxor
      // 478: l2i
      // 479: invokestatic java/lang/Math.max (II)I
      // 47c: ldc_w -1416934499
      // 47f: i2l
      // 480: ldc_w -1416934509
      // 483: i2l
      // 484: lxor
      // 485: l2i
      // 486: idiv
      // 487: ldc_w 1948192740
      // 48a: i2l
      // 48b: ldc_w 474248901
      // 48e: i2l
      // 48f: lxor
      // 490: l2i
      // 491: ixor
      // 492: istore 5
      // 494: goto 108
      // try (24 -> 31): 523 null
      // try (32 -> 45): 523 null
      // try (46 -> 76): 523 null
      // try (77 -> 81): 523 null
   }

   private void n(nR param1, String param2) {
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
      // 000: ldc_w 1878459173
      // 003: i2l
      // 004: ldc_w 830495644
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w 1116215695
      // 00d: l2i
      // 00e: ldc_w -274137646
      // 011: ixor
      // 012: invokestatic java/lang/Math.max (II)I
      // 015: ldc2_w -45713180
      // 018: l2i
      // 019: ldc_w -45713184
      // 01c: ixor
      // 01d: idiv
      // 01e: ldc2_w -939924243
      // 021: l2i
      // 022: ldc_w 23047763
      // 025: ixor
      // 026: isub
      // 027: ldc2_w -692379398
      // 02a: l2i
      // 02b: ldc_w 414935823
      // 02e: ixor
      // 02f: imul
      // 030: ldc_w -167747102
      // 033: i2l
      // 034: ldc_w 1895933098
      // 037: i2l
      // 038: lxor
      // 039: l2i
      // 03a: iadd
      // 03b: istore 6
      // 03d: goto 0d2
      // 040: aload 0
      // 041: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 044: dup
      // 045: astore 3
      // 046: monitorenter
      // 047: goto 267
      // 04a: aload 1
      // 04b: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 04e: ifeq 2a7
      // 051: goto 2e7
      // 054: aload 3
      // 055: monitorexit
      // 056: goto 305
      // 059: return
      // 05a: aload 1
      // 05b: dup
      // 05c: getfield com/nnpg/aliceclient/access/b/nR.e I
      // 05f: dup_x1
      // 060: ldc_w -1985059758
      // 063: i2l
      // 064: ldc_w -1985059757
      // 067: i2l
      // 068: lxor
      // 069: l2i
      // 06a: iadd
      // 06b: putfield com/nnpg/aliceclient/access/b/nR.e I
      // 06e: istore 4
      // 070: aload 0
      // 071: aload 1
      // 072: invokevirtual com/nnpg/aliceclient/access/b/rx.o (Lcom/nnpg/aliceclient/access/b/nR;)Z
      // 075: ifne 323
      // 078: goto 344
      // 07b: aload 0
      // 07c: aload 1
      // 07d: aload 0
      // 07e: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.M ()V, ()V ]
      // 083: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 086: aload 3
      // 087: monitorexit
      // 088: goto 362
      // 08b: return
      // 08c: aload 0
      // 08d: aload 2
      // 08e: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.G (Ljava/lang/String;)V, ()V ]
      // 093: invokestatic com/nnpg/aliceclient/access/b/rx.w (Ljava/lang/Runnable;)V
      // 096: aload 1
      // 097: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 09a: ifne 39b
      // 09d: goto 3b7
      // 0a0: aload 0
      // 0a1: aload 1
      // 0a2: aload 0
      // 0a3: iload 4
      // 0a5: invokevirtual com/nnpg/aliceclient/access/b/rx.q (I)J
      // 0a8: invokevirtual com/nnpg/aliceclient/access/b/rx.t (Lcom/nnpg/aliceclient/access/b/nR;J)Z
      // 0ab: ifne 3d5
      // 0ae: goto 3ec
      // 0b1: aload 0
      // 0b2: aload 1
      // 0b3: aload 0
      // 0b4: invokedynamic run (Lcom/nnpg/aliceclient/access/b/rx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/nnpg/aliceclient/access/b/rx.H ()V, ()V ]
      // 0b9: invokevirtual com/nnpg/aliceclient/access/b/rx.v (Lcom/nnpg/aliceclient/access/b/nR;Ljava/lang/Runnable;)V
      // 0bc: goto 40d
      // 0bf: aload 3
      // 0c0: monitorexit
      // 0c1: goto 442
      // 0c4: goto 486
      // 0c7: astore 5
      // 0c9: aload 3
      // 0ca: monitorexit
      // 0cb: goto 4a6
      // 0ce: aload 5
      // 0d0: athrow
      // 0d1: return
      // 0d2: iload 6
      // 0d4: tableswitch -148 -1446770825 -1446770824 160 -148
      // 0ec: iload 6
      // 0ee: tableswitch -164 326324660 326324664 -149 -148 137 -164 -154
      // 110: iload 6
      // 112: tableswitch -151 -205367036 -205367028 -135 168 -134 -83 -65 -97 -114 -151 -78
      // 144: iload 6
      // 146: tableswitch -127 1023559187 1023559188 150 -127
      // 15c: iload 6
      // 15e: tableswitch -144 897388855 897388856 250 -144
      // 174: nop
      // 175: aconst_null
      // 176: athrow
      // 177: nop
      // 178: ldc2_w -611589693
      // 17b: l2i
      // 17c: ldc_w -611589694
      // 17f: ixor
      // 180: ldc_w 942380179
      // 183: i2l
      // 184: ldc_w 942380172
      // 187: i2l
      // 188: lxor
      // 189: l2i
      // 18a: ldc2_w -573550950
      // 18d: l2i
      // 18e: ldc_w -573550950
      // 191: ixor
      // 192: invokestatic com/nnpg/aliceclient/access/b/cR.o (IIZ)[I
      // 195: pop
      // 196: invokestatic com/nnpg/aliceclient/access/b/nA.b ()Ljava/security/KeyPair;
      // 199: pop
      // 19a: ldc_w 1708477443
      // 19d: i2l
      // 19e: ldc_w -716862240
      // 1a1: i2l
      // 1a2: lxor
      // 1a3: l2i
      // 1a4: istore 6
      // 1a6: iload 6
      // 1a8: ldc_w 1802678457
      // 1ab: i2l
      // 1ac: ldc_w -1746086411
      // 1af: i2l
      // 1b0: lxor
      // 1b1: l2i
      // 1b2: invokestatic com/nnpg/aliceclient/access/b/nC.B (II)I
      // 1b5: istore 6
      // 1b7: goto 0ec
      // 1ba: ldc2_w -514819097
      // 1bd: l2i
      // 1be: ldc_w 514819096
      // 1c1: ixor
      // 1c2: ldc_w -1407276265
      // 1c5: i2l
      // 1c6: ldc_w -1407276265
      // 1c9: i2l
      // 1ca: lxor
      // 1cb: l2i
      // 1cc: ldc2_w -727268569
      // 1cf: l2i
      // 1d0: ldc_w -1801010393
      // 1d3: ixor
      // 1d4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1d7: invokestatic com/nnpg/aliceclient/access/b/bt.j (IIF)I
      // 1da: pop
      // 1db: return
      // 1dc: pop
      // 1dd: ldc_w -1683775055
      // 1e0: i2l
      // 1e1: ldc_w -1683775026
      // 1e4: i2l
      // 1e5: lxor
      // 1e6: l2i
      // 1e7: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 1ea: bipush 100
      // 1ec: aaload
      // 1ed: bipush 32
      // 1ef: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1f2: ldc2_w 6325557981491213777
      // 1f5: lxor
      // 1f6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1f9: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 1fc: bipush 101
      // 1fe: aaload
      // 1ff: bipush 32
      // 201: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 204: ldc2_w 7176227878600575796
      // 207: lxor
      // 208: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 20b: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 20e: bipush 102
      // 210: aaload
      // 211: bipush 32
      // 213: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 216: ldc2_w 8088564851817848867
      // 219: lxor
      // 21a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 21d: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 220: bipush 98
      // 222: aaload
      // 223: bipush 32
      // 225: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 228: ldc2_w -934422156253279261
      // 22b: lxor
      // 22c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 22f: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 232: bipush 103
      // 234: aaload
      // 235: bipush 32
      // 237: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23a: ldc2_w 6529527491611258802
      // 23d: lxor
      // 23e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 241: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 244: bipush 99
      // 246: aaload
      // 247: bipush 32
      // 249: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 24c: ldc2_w -9187959759076376562
      // 24f: lxor
      // 250: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 253: invokestatic com/nnpg/aliceclient/access/b/cg.l (IDDDDDD)Z
      // 256: pop
      // 257: return
      // 258: ldc_w -1305392146
      // 25b: i2l
      // 25c: ldc_w 1305392145
      // 25f: i2l
      // 260: lxor
      // 261: l2i
      // 262: invokestatic com/nnpg/aliceclient/access/b/py.m (I)Z
      // 265: pop
      // 266: return
      // 267: ldc_w 1619097787
      // 26a: i2l
      // 26b: ldc_w 1238029955
      // 26e: i2l
      // 26f: lxor
      // 270: l2i
      // 271: ldc2_w -1875373760
      // 274: l2i
      // 275: ldc_w -1194243881
      // 278: ixor
      // 279: imul
      // 27a: ldc2_w -1713835
      // 27d: l2i
      // 27e: ldc_w -1713838
      // 281: ixor
      // 282: idiv
      // 283: ldc2_w 1132880421
      // 286: l2i
      // 287: ldc_w -593602068
      // 28a: ixor
      // 28b: imul
      // 28c: ldc2_w -1532543797
      // 28f: l2i
      // 290: ldc_w 1024275546
      // 293: ixor
      // 294: invokestatic java/lang/Math.max (II)I
      // 297: ldc_w -2057448917
      // 29a: i2l
      // 29b: ldc_w 1491619598
      // 29e: i2l
      // 29f: lxor
      // 2a0: l2i
      // 2a1: ixor
      // 2a2: istore 6
      // 2a4: goto 0ec
      // 2a7: ldc_w 1186069204
      // 2aa: i2l
      // 2ab: ldc_w 1895915155
      // 2ae: i2l
      // 2af: lxor
      // 2b0: l2i
      // 2b1: ldc2_w -2108296196
      // 2b4: l2i
      // 2b5: ldc_w 1313166013
      // 2b8: ixor
      // 2b9: invokestatic java/lang/Math.max (II)I
      // 2bc: ldc2_w 905881520
      // 2bf: l2i
      // 2c0: ldc_w -1209958269
      // 2c3: ixor
      // 2c4: isub
      // 2c5: ldc2_w 1651453199
      // 2c8: l2i
      // 2c9: ldc_w -58573803
      // 2cc: ixor
      // 2cd: isub
      // 2ce: ldc2_w -329963629
      // 2d1: l2i
      // 2d2: ldc_w -329963628
      // 2d5: ixor
      // 2d6: idiv
      // 2d7: ldc_w 1517134685
      // 2da: i2l
      // 2db: ldc_w -1247469846
      // 2de: i2l
      // 2df: lxor
      // 2e0: l2i
      // 2e1: isub
      // 2e2: istore 6
      // 2e4: goto 0ec
      // 2e7: ldc_w -1426744750
      // 2ea: i2l
      // 2eb: ldc_w 1950486386
      // 2ee: i2l
      // 2ef: lxor
      // 2f0: l2i
      // 2f1: istore 6
      // 2f3: iload 6
      // 2f5: ldc2_w -105594893
      // 2f8: l2i
      // 2f9: ldc_w 1826909542
      // 2fc: ixor
      // 2fd: invokestatic com/nnpg/aliceclient/access/b/nC.C (II)I
      // 300: istore 6
      // 302: goto 0ec
      // 305: ldc2_w -322825598
      // 308: l2i
      // 309: ldc_w -104962308
      // 30c: ixor
      // 30d: istore 6
      // 30f: iload 6
      // 311: ldc_w -323004688
      // 314: i2l
      // 315: ldc_w 296541836
      // 318: i2l
      // 319: lxor
      // 31a: l2i
      // 31b: invokestatic com/nnpg/aliceclient/access/b/nC.D (II)I
      // 31e: istore 6
      // 320: goto 0ec
      // 323: ldc2_w 809061111
      // 326: l2i
      // 327: ldc_w -1848498470
      // 32a: ixor
      // 32b: ldc2_w 1025360352
      // 32e: l2i
      // 32f: ldc_w 1858142920
      // 332: ixor
      // 333: isub
      // 334: ldc_w -734729617
      // 337: i2l
      // 338: ldc_w 1904695918
      // 33b: i2l
      // 33c: lxor
      // 33d: l2i
      // 33e: iadd
      // 33f: istore 6
      // 341: goto 110
      // 344: ldc2_w -863224376
      // 347: l2i
      // 348: ldc_w 1801138379
      // 34b: ixor
      // 34c: istore 6
      // 34e: iload 6
      // 350: ldc_w -1910212157
      // 353: i2l
      // 354: ldc_w 619175280
      // 357: i2l
      // 358: lxor
      // 359: l2i
      // 35a: invokestatic com/nnpg/aliceclient/access/b/nC.E (II)I
      // 35d: istore 6
      // 35f: goto 110
      // 362: ldc2_w -231545190
      // 365: l2i
      // 366: ldc_w 680248323
      // 369: ixor
      // 36a: ldc_w -81358224
      // 36d: i2l
      // 36e: ldc_w 682796726
      // 371: i2l
      // 372: lxor
      // 373: l2i
      // 374: invokestatic java/lang/Math.max (II)I
      // 377: ldc_w -3770608
      // 37a: i2l
      // 37b: ldc_w -3770599
      // 37e: i2l
      // 37f: lxor
      // 380: l2i
      // 381: idiv
      // 382: ldc2_w -860993361
      // 385: l2i
      // 386: ldc_w -860993375
      // 389: ixor
      // 38a: idiv
      // 38b: ldc_w 1824392797
      // 38e: i2l
      // 38f: ldc_w 1623727114
      // 392: i2l
      // 393: lxor
      // 394: l2i
      // 395: ixor
      // 396: istore 6
      // 398: goto 110
      // 39b: ldc2_w -525843286
      // 39e: l2i
      // 39f: ldc_w -282595357
      // 3a2: ixor
      // 3a3: istore 6
      // 3a5: iload 6
      // 3a7: ldc2_w -2139817588
      // 3aa: l2i
      // 3ab: ldc_w 853595714
      // 3ae: ixor
      // 3af: invokestatic com/nnpg/aliceclient/access/b/nC.F (II)I
      // 3b2: istore 6
      // 3b4: goto 110
      // 3b7: ldc2_w 1261569212
      // 3ba: l2i
      // 3bb: ldc_w 1823460396
      // 3be: ixor
      // 3bf: istore 6
      // 3c1: iload 6
      // 3c3: ldc_w 483834315
      // 3c6: i2l
      // 3c7: ldc_w -2040349697
      // 3ca: i2l
      // 3cb: lxor
      // 3cc: l2i
      // 3cd: invokestatic com/nnpg/aliceclient/access/b/nC.G (II)I
      // 3d0: istore 6
      // 3d2: goto 110
      // 3d5: ldc_w 261073737
      // 3d8: istore 6
      // 3da: iload 6
      // 3dc: ldc2_w 1695114606
      // 3df: l2i
      // 3e0: ldc_w -1790626932
      // 3e3: ixor
      // 3e4: invokestatic com/nnpg/aliceclient/access/b/nC.H (II)I
      // 3e7: istore 6
      // 3e9: goto 110
      // 3ec: ldc_w -680822158
      // 3ef: i2l
      // 3f0: ldc_w -612756651
      // 3f3: i2l
      // 3f4: lxor
      // 3f5: l2i
      // 3f6: ldc2_w 1022882812
      // 3f9: l2i
      // 3fa: ldc_w 1189336437
      // 3fd: ixor
      // 3fe: iadd
      // 3ff: ldc2_w 1996501771
      // 402: l2i
      // 403: ldc_w 446495314
      // 406: ixor
      // 407: iadd
      // 408: istore 6
      // 40a: goto 110
      // 40d: ldc2_w 99984925
      // 410: l2i
      // 411: ldc_w 175770964
      // 414: ixor
      // 415: ldc_w -1994557716
      // 418: i2l
      // 419: ldc_w -39703629
      // 41c: i2l
      // 41d: lxor
      // 41e: l2i
      // 41f: isub
      // 420: ldc2_w -771437999
      // 423: l2i
      // 424: ldc_w 2078556048
      // 427: ixor
      // 428: ixor
      // 429: ldc2_w 81844136
      // 42c: l2i
      // 42d: ldc_w -391115249
      // 430: ixor
      // 431: iadd
      // 432: ldc_w 1853925094
      // 435: i2l
      // 436: ldc_w -2101121485
      // 439: i2l
      // 43a: lxor
      // 43b: l2i
      // 43c: ixor
      // 43d: istore 6
      // 43f: goto 110
      // 442: ldc_w 340816457
      // 445: i2l
      // 446: ldc_w 1484888660
      // 449: i2l
      // 44a: lxor
      // 44b: l2i
      // 44c: ldc2_w 1229440959
      // 44f: l2i
      // 450: ldc_w -401995985
      // 453: ixor
      // 454: ixor
      // 455: ldc_w 1272621858
      // 458: i2l
      // 459: ldc_w -247772207
      // 45c: i2l
      // 45d: lxor
      // 45e: l2i
      // 45f: imul
      // 460: ldc_w 2094897060
      // 463: i2l
      // 464: ldc_w 573721841
      // 467: i2l
      // 468: lxor
      // 469: l2i
      // 46a: invokestatic java/lang/Math.max (II)I
      // 46d: ldc2_w -496687613
      // 470: l2i
      // 471: ldc_w -1024635449
      // 474: ixor
      // 475: iadd
      // 476: ldc_w 1093520985
      // 479: i2l
      // 47a: ldc_w -845688756
      // 47d: i2l
      // 47e: lxor
      // 47f: l2i
      // 480: ixor
      // 481: istore 6
      // 483: goto 110
      // 486: ldc_w -136202829
      // 489: i2l
      // 48a: ldc_w 1598844734
      // 48d: i2l
      // 48e: lxor
      // 48f: l2i
      // 490: istore 6
      // 492: iload 6
      // 494: ldc_w -603640577
      // 497: i2l
      // 498: ldc_w 1384600256
      // 49b: i2l
      // 49c: lxor
      // 49d: l2i
      // 49e: invokestatic com/nnpg/aliceclient/access/b/nC.I (II)I
      // 4a1: istore 6
      // 4a3: goto 110
      // 4a6: ldc_w -610211681
      // 4a9: i2l
      // 4aa: ldc_w 2064732143
      // 4ad: i2l
      // 4ae: lxor
      // 4af: l2i
      // 4b0: istore 6
      // 4b2: iload 6
      // 4b4: ldc_w -992772197
      // 4b7: invokestatic com/nnpg/aliceclient/access/b/nC.J (II)I
      // 4ba: istore 6
      // 4bc: goto 15c
      // 4bf: ldc2_w 878627946
      // 4c2: l2i
      // 4c3: ldc_w -1817813191
      // 4c6: ixor
      // 4c7: ldc_w -99852136
      // 4ca: i2l
      // 4cb: ldc_w 1861365396
      // 4ce: i2l
      // 4cf: lxor
      // 4d0: l2i
      // 4d1: ixor
      // 4d2: ldc_w -1102346044
      // 4d5: i2l
      // 4d6: ldc_w -171875044
      // 4d9: i2l
      // 4da: lxor
      // 4db: l2i
      // 4dc: invokestatic java/lang/Math.max (II)I
      // 4df: ldc2_w -648888692
      // 4e2: l2i
      // 4e3: ldc_w -648888689
      // 4e6: ixor
      // 4e7: idiv
      // 4e8: ldc2_w -1462454230
      // 4eb: l2i
      // 4ec: ldc_w -745015499
      // 4ef: ixor
      // 4f0: isub
      // 4f1: ldc_w -667099179
      // 4f4: i2l
      // 4f5: ldc_w -1194039872
      // 4f8: i2l
      // 4f9: lxor
      // 4fa: l2i
      // 4fb: isub
      // 4fc: istore 6
      // 4fe: goto 144
      // try (41 -> 48): 562 null
      // try (49 -> 75): 562 null
      // try (76 -> 101): 562 null
      // try (102 -> 106): 562 null
   }

   private boolean o(nR var1) {
      int var4 = ((1666531377 - (294854864)) / 9 + (457605880))
            * (-1765012789)
         + 2011709573;

      while (true) {
         long var10000;
         switch (var4) {
            case -1114150988:
            default:
               if (var1.j) {
                  var4 = 1900339485;
                  var4 = nC.d(var4, -1586295860);
               } else {
                  var4 = 1857024608;
                  var4 = nC.c(var4, 1068804326);
               }
               continue;
            case -1114150987:
               return (boolean)((int)-305495455L ^ true);
            case -1114150986:
               var10000 = Long.parseUnsignedLong("at7dfut6i8olo", 32) ^ -5864337663080504648L;
               var4 = -1980750019;
               var4 = nC.h(var4, -800110864);
               break;
            case -1114150985:
               return this.v.e(var1.h + var1.i);
            case -1114150984:
               var10000 = i;
               var4 = -1980750019;
               var4 = nC.g(var4, 620808191);
               break;
            case -1114150983:
               if (var1.i >= j) {
                  var4 = 188510439;
                  var4 = nC.f(var4, 1551539251);
               } else {
                  var4 = -395055449;
                  var4 = nC.e(var4, 335224414);
               }
               continue;
         }

         switch (var4) {
            case -1213125493:
               tk.a(1);
            case -1213125492:
            default:
               long var2 = var10000;
               return this.v.e(var1.k - var2);
         }
      }
   }

   private long p() {
      long var1 = this.x.j().toMillis();
      double var3 = Double.longBitsToDouble(Long.parseUnsignedLong("dhb4cl44jfd9s", 32) ^ -1775389495458810564L)
         + (
               this.z.nextDouble() * Double.longBitsToDouble(Long.parseUnsignedLong("d8lfm3a38v15d", 32) ^ -7758024189288676179L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("81fntdov7qi3h", 32) ^ -4661509914345256847L)
            )
            * Double.longBitsToDouble(Long.parseUnsignedLong("3r71ln6rvq733", 32) ^ 154719016431420921L);
      return Math.max(Long.parseUnsignedLong("bns6rt3ab750k", 32) ^ -4904178201159035883L, Math.round(var1 * var3));
   }

   private long q(int var1) {
      long var2 = Math.min(
         Long.parseUnsignedLong("chkuuj7puls7a", 32) ^ -3975589293234430174L,
         (Long.parseUnsignedLong("8agofiaieif18", 32) ^ -8844208120719134816L) << Math.min(Math.max(0, var1), 4)
      );
      long var4 = (long)(var2 * (Double.longBitsToDouble(Long.parseUnsignedLong("1vcbf42tjbts9", 32) ^ 2328764668697769865L) + this.z.nextDouble()));
      return Math.max(Long.parseUnsignedLong("bqlcc6on20ni0", 32) ^ -4803779263190770111L, var4);
   }

   private long r() {
      return (Long.parseUnsignedLong("7ruv8ch6mh6j7", 32) ^ 9078104991388462935L)
         + (long)(this.z.nextDouble() * Double.longBitsToDouble(Long.parseUnsignedLong("dv6rpl5uiak67", 32) ^ -6956313572361809721L));
   }

   private long s() {
      return (Long.parseUnsignedLong("73htraa2slnvm", 32) ^ 8198727609757653030L)
         + (long)(this.z.nextDouble() * Double.longBitsToDouble(Long.parseUnsignedLong("d49rs1mosh4bs", 32) ^ -7890293294196289156L));
   }

   private boolean t(nR var1, long var2) {
      int var5 = (1358947319) - 1652384177 + (-1191871760) + (1287777671);
      switch (var5) {
         case -197530948:
            throw null;
         case -197530947:
         default:
            int var10000;
            try {
               var1.c = this.y.schedule(() -> this.h(var1), var2, TimeUnit.MILLISECONDS);
               var10000 = 1;
            } catch (RejectedExecutionException var6) {
               var5 = 635358276;
               var5 = nC.i(var5, -248124669);
               switch (var5) {
                  case 1630646612:
                  default:
                     return (boolean)(0);
                  case 1630646613:
                     ThudamBridge.isActive();
                     return (boolean)(1);
               }
            }

            var5 = ((1056574725) / 8 * (2048028797) + (2080673475))
                  / 12
               - (-1203890207);
            switch (var5) {
               case 1156341661:
               default:
                  return (boolean)var10000;
               case 1156341662:
                  throw null;
            }
      }
   }

   private void u() {
      int var3 = (132113797) - -318446612 - (525795072);
      nR var1;
      switch (var3) {
         case -75234664:
            aG.a();
            return;
         case -75234663:
         default:
            var1 = this.B;
            if (var1 == null) {
               var3 = -1737944820;
               var3 = nC.bg(var3, 623654483);
            } else {
               var3 = 1268089373 * 1307775259
                  ^ -1524843214
                  ^ -101203507
                  ^ 864670147;
            }
      }

      while (true) {
         switch (var3) {
            case 1334643505:
            default:
               return;
            case 1334643506:
               mK.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7l4upg6k5ov3r", 32) ^ -4223292874644751237L),
                  (boolean)((int)1407496102L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dqmqgvm5509is", 32) ^ -7097865437835155876L)
               );
               var3 = Math.max(
                     Math.max((89475228) * (1677495877), -2054800158)
                        - (631679576),
                     877802971
                  )
                  ^ 32902327;
               break;
            case 1334643507:
               var1.b = (boolean)(1);
               ScheduledFuture var2 = var1.c;
               if (var2 != null) {
                  var3 = Math.max(-1309802351, -1688705927) ^ 962729191;
               } else {
                  var3 = Math.max(
                        ((1836410883) - 803781728) / (8)
                           - 718574767,
                        1593077629
                     )
                     - -697804027;
               }

               while (true) {
                  switch (var3) {
                     case -2004085641:
                        cw.g(
                           -1,
                           8699,
                           -1,
                           1,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("b8db8iknsbvnv", 32) ^ -5461343983155937537L),
                           -4063
                        );
                     case -2004085642:
                     default:
                        var2.cancel((boolean)(0));
                        var3 = Math.max(
                              ((1836410883) - 803781728) / (8)
                                 - 718574767,
                              1593077629
                           )
                           - -697804027;
                        break;
                     case -2004085640:
                        return;
                  }
               }
         }
      }
   }

   private void v(nR param1, Runnable param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 794408391
      // 003: i2l
      // 004: ldc_w -1034023335
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 6
      // 00c: iload 6
      // 00e: ldc2_w 420876472
      // 011: l2i
      // 012: ldc_w 285890023
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/nC.aQ (II)I
      // 019: istore 6
      // 01b: goto 080
      // 01e: aload 0
      // 01f: getfield com/nnpg/aliceclient/access/b/rx.A Ljava/lang/Object;
      // 022: dup
      // 023: astore 3
      // 024: monitorenter
      // 025: goto 243
      // 028: aload 1
      // 029: getfield com/nnpg/aliceclient/access/b/nR.b Z
      // 02c: ifeq 266
      // 02f: goto 284
      // 032: aload 3
      // 033: monitorexit
      // 034: goto 2b6
      // 037: return
      // 038: aload 1
      // 039: ldc_w 1309111928
      // 03c: i2l
      // 03d: ldc_w 1309111929
      // 040: i2l
      // 041: lxor
      // 042: l2i
      // 043: putfield com/nnpg/aliceclient/access/b/nR.b Z
      // 046: aload 1
      // 047: getfield com/nnpg/aliceclient/access/b/nR.c Ljava/util/concurrent/ScheduledFuture;
      // 04a: astore 4
      // 04c: aload 4
      // 04e: ifnull 2e9
      // 051: goto 329
      // 054: aload 4
      // 056: ldc_w -1202044591
      // 059: i2l
      // 05a: ldc_w -1202044591
      // 05d: i2l
      // 05e: lxor
      // 05f: l2i
      // 060: invokeinterface java/util/concurrent/ScheduledFuture.cancel (Z)Z 2
      // 065: pop
      // 066: goto 362
      // 069: aload 2
      // 06a: invokestatic com/nnpg/aliceclient/access/b/rx.w (Ljava/lang/Runnable;)V
      // 06d: aload 3
      // 06e: monitorexit
      // 06f: goto 380
      // 072: goto 39e
      // 075: astore 5
      // 077: aload 3
      // 078: monitorexit
      // 079: goto 3be
      // 07c: aload 5
      // 07e: athrow
      // 07f: return
      // 080: iload 6
      // 082: tableswitch -100 500848698 500848699 -100 142
      // 098: iload 6
      // 09a: tableswitch -114 -441561553 -441561549 182 -98 -99 -114 -104
      // 0bc: iload 6
      // 0be: tableswitch -106 -2126721513 -2126721509 -106 -85 -76 181 -63
      // 0e0: iload 6
      // 0e2: tableswitch -109 1132598785 1132598786 196 -109
      // 0f8: iload 6
      // 0fa: tableswitch -126 -761003955 -761003954 -126 248
      // 110: nop
      // 111: ldc2_w -697005327
      // 114: l2i
      // 115: ldc_w -697005322
      // 118: ixor
      // 119: ldc_w -1983002548
      // 11c: i2l
      // 11d: ldc_w -1983002548
      // 120: i2l
      // 121: lxor
      // 122: l2i
      // 123: ldc2_w -269177783
      // 126: l2i
      // 127: ldc_w 269177782
      // 12a: ixor
      // 12b: ldc_w 1499016763
      // 12e: i2l
      // 12f: ldc_w 1499016762
      // 132: i2l
      // 133: lxor
      // 134: l2i
      // 135: ldc_w 2035844621
      // 138: i2l
      // 139: ldc_w 2035844637
      // 13c: i2l
      // 13d: lxor
      // 13e: l2i
      // 13f: ldc_w 222443739
      // 142: i2l
      // 143: ldc_w 222443737
      // 146: i2l
      // 147: lxor
      // 148: l2i
      // 149: invokestatic com/nnpg/aliceclient/access/b/aB.c (IIIIII)Lcom/nnpg/aliceclient/access/b/aB;
      // 14c: pop
      // 14d: goto 01e
      // 150: ldc2_w 912467337
      // 153: l2i
      // 154: ldc_w 912467336
      // 157: ixor
      // 158: ldc2_w -1789276754
      // 15b: l2i
      // 15c: ldc_w -1789276753
      // 15f: ixor
      // 160: ldc_w -654657445
      // 163: i2l
      // 164: ldc_w -654657451
      // 167: i2l
      // 168: lxor
      // 169: l2i
      // 16a: invokestatic com/nnpg/aliceclient/access/b/eT.e (ZII)Ljava/lang/Boolean;
      // 16d: pop
      // 16e: invokestatic com/nnpg/aliceclient/access/b/sZ.P ()I
      // 171: pop
      // 172: return
      // 173: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 176: bipush 96
      // 178: aaload
      // 179: bipush 32
      // 17b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 17e: ldc2_w 4987370584922266696
      // 181: lxor
      // 182: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 185: getstatic com/nnpg/aliceclient/access/b/rx.C [Ljava/lang/String;
      // 188: bipush 97
      // 18a: aaload
      // 18b: bipush 32
      // 18d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 190: ldc2_w -6340028464223819524
      // 193: lxor
      // 194: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 197: ldc_w -1135764181
      // 19a: i2l
      // 19b: ldc_w -1135764181
      // 19e: i2l
      // 19f: lxor
      // 1a0: l2i
      // 1a1: invokestatic com/nnpg/aliceclient/access/b/oY.o (DDZ)Z
      // 1a4: pop
      // 1a5: return
      // 1a6: nop
      // 1a7: ldc_w -1728836131
      // 1aa: i2l
      // 1ab: ldc_w -1728836131
      // 1ae: i2l
      // 1af: lxor
      // 1b0: l2i
      // 1b1: invokestatic com/nnpg/aliceclient/access/b/bi.H (I)Z
      // 1b4: pop
      // 1b5: ldc_w -1517949421
      // 1b8: i2l
      // 1b9: ldc_w -1517949422
      // 1bc: i2l
      // 1bd: lxor
      // 1be: l2i
      // 1bf: ldc2_w -616406607
      // 1c2: l2i
      // 1c3: ldc_w -616406607
      // 1c6: ixor
      // 1c7: ldc_w 693076754
      // 1ca: i2l
      // 1cb: ldc_w 693076755
      // 1ce: i2l
      // 1cf: lxor
      // 1d0: l2i
      // 1d1: ldc_w 1873371182
      // 1d4: i2l
      // 1d5: ldc_w 1873371182
      // 1d8: i2l
      // 1d9: lxor
      // 1da: l2i
      // 1db: ldc2_w 1162462742
      // 1de: l2i
      // 1df: ldc_w 1162462742
      // 1e2: ixor
      // 1e3: ldc2_w 767429356
      // 1e6: l2i
      // 1e7: ldc_w 767429357
      // 1ea: ixor
      // 1eb: invokestatic com/nnpg/aliceclient/access/b/ma.e (ZZZZZZ)Ljava/lang/Integer;
      // 1ee: pop
      // 1ef: goto 075
      // 1f2: nop
      // 1f3: ldc2_w 917297659
      // 1f6: l2i
      // 1f7: ldc_w -140715525
      // 1fa: ixor
      // 1fb: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1fe: ldc2_w -790122251
      // 201: l2i
      // 202: ldc_w -1863864075
      // 205: ixor
      // 206: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 209: ldc_w -557600060
      // 20c: i2l
      // 20d: ldc_w -1612467516
      // 210: i2l
      // 211: lxor
      // 212: l2i
      // 213: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 216: ldc2_w -1674318997
      // 219: l2i
      // 21a: ldc_w -1674318997
      // 21d: ixor
      // 21e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 221: invokestatic com/nnpg/aliceclient/access/b/vl.h (FFFF)[F
      // 224: pop
      // 225: ldc2_w 858436595
      // 228: l2i
      // 229: ldc_w -1556363443
      // 22c: ixor
      // 22d: istore 6
      // 22f: iload 6
      // 231: ldc_w -1958814716
      // 234: i2l
      // 235: ldc_w 154178281
      // 238: i2l
      // 239: lxor
      // 23a: l2i
      // 23b: invokestatic com/nnpg/aliceclient/access/b/nC.aK (II)I
      // 23e: istore 6
      // 240: goto 0f8
      // 243: ldc_w -961662519
      // 246: i2l
      // 247: ldc_w 1940303669
      // 24a: i2l
      // 24b: lxor
      // 24c: l2i
      // 24d: ldc2_w 83372027
      // 250: l2i
      // 251: ldc_w 331284510
      // 254: ixor
      // 255: invokestatic java/lang/Math.max (II)I
      // 258: ldc2_w 1206181579
      // 25b: l2i
      // 25c: ldc_w 1987839864
      // 25f: ixor
      // 260: isub
      // 261: istore 6
      // 263: goto 098
      // 266: ldc2_w 166052210
      // 269: l2i
      // 26a: ldc_w 1215751510
      // 26d: ixor
      // 26e: istore 6
      // 270: iload 6
      // 272: ldc_w 457843940
      // 275: i2l
      // 276: ldc_w -2003679603
      // 279: i2l
      // 27a: lxor
      // 27b: l2i
      // 27c: invokestatic com/nnpg/aliceclient/access/b/nC.aL (II)I
      // 27f: istore 6
      // 281: goto 098
      // 284: ldc_w -1585546034
      // 287: ldc_w 1886967271
      // 28a: i2l
      // 28b: ldc_w 221621389
      // 28e: i2l
      // 28f: lxor
      // 290: l2i
      // 291: isub
      // 292: ldc2_w -1667266638
      // 295: l2i
      // 296: ldc_w -1146264012
      // 299: ixor
      // 29a: ixor
      // 29b: ldc_w -152092838
      // 29e: i2l
      // 29f: ldc_w 328254857
      // 2a2: i2l
      // 2a3: lxor
      // 2a4: l2i
      // 2a5: iadd
      // 2a6: ldc_w -150740153
      // 2a9: i2l
      // 2aa: ldc_w -170496827
      // 2ad: i2l
      // 2ae: lxor
      // 2af: l2i
      // 2b0: isub
      // 2b1: istore 6
      // 2b3: goto 098
      // 2b6: ldc_w -1101398776
      // 2b9: i2l
      // 2ba: ldc_w 602009865
      // 2bd: i2l
      // 2be: lxor
      // 2bf: l2i
      // 2c0: ldc2_w 1137279347
      // 2c3: l2i
      // 2c4: ldc_w -2100420268
      // 2c7: ixor
      // 2c8: ixor
      // 2c9: ldc2_w -1641846120
      // 2cc: l2i
      // 2cd: ldc_w 774626508
      // 2d0: ixor
      // 2d1: isub
      // 2d2: ldc2_w -792973278
      // 2d5: l2i
      // 2d6: ldc_w 284038755
      // 2d9: ixor
      // 2da: iadd
      // 2db: ldc2_w -1537164523
      // 2de: l2i
      // 2df: ldc_w 591034103
      // 2e2: ixor
      // 2e3: isub
      // 2e4: istore 6
      // 2e6: goto 098
      // 2e9: ldc_w 1159709283
      // 2ec: i2l
      // 2ed: ldc_w -788722854
      // 2f0: i2l
      // 2f1: lxor
      // 2f2: l2i
      // 2f3: ldc2_w 1745434004
      // 2f6: l2i
      // 2f7: ldc_w -445877032
      // 2fa: ixor
      // 2fb: iadd
      // 2fc: ldc_w -1303021023
      // 2ff: i2l
      // 300: ldc_w 1362499501
      // 303: i2l
      // 304: lxor
      // 305: l2i
      // 306: ixor
      // 307: ldc2_w 1487246753
      // 30a: l2i
      // 30b: ldc_w -316409070
      // 30e: ixor
      // 30f: isub
      // 310: ldc2_w 773457415
      // 313: l2i
      // 314: ldc_w 1935225088
      // 317: ixor
      // 318: iadd
      // 319: ldc_w 629419239
      // 31c: i2l
      // 31d: ldc_w -1018114654
      // 320: i2l
      // 321: lxor
      // 322: l2i
      // 323: ixor
      // 324: istore 6
      // 326: goto 0bc
      // 329: ldc_w -800084612
      // 32c: i2l
      // 32d: ldc_w 935061296
      // 330: i2l
      // 331: lxor
      // 332: l2i
      // 333: ldc_w 1187488892
      // 336: i2l
      // 337: ldc_w 1187488891
      // 33a: i2l
      // 33b: lxor
      // 33c: l2i
      // 33d: idiv
      // 33e: ldc2_w 2079328710
      // 341: l2i
      // 342: ldc_w 2079328713
      // 345: ixor
      // 346: idiv
      // 347: ldc_w 339950960
      // 34a: i2l
      // 34b: ldc_w 1529483532
      // 34e: i2l
      // 34f: lxor
      // 350: l2i
      // 351: invokestatic java/lang/Math.max (II)I
      // 354: ldc2_w -377899447
      // 357: l2i
      // 358: ldc_w 657216546
      // 35b: ixor
      // 35c: ixor
      // 35d: istore 6
      // 35f: goto 0bc
      // 362: ldc2_w -1241431046
      // 365: l2i
      // 366: ldc_w 602114755
      // 369: ixor
      // 36a: istore 6
      // 36c: iload 6
      // 36e: ldc_w 579225722
      // 371: i2l
      // 372: ldc_w -285020566
      // 375: i2l
      // 376: lxor
      // 377: l2i
      // 378: invokestatic com/nnpg/aliceclient/access/b/nC.aM (II)I
      // 37b: istore 6
      // 37d: goto 0bc
      // 380: ldc_w -45511620
      // 383: i2l
      // 384: ldc_w -53177514
      // 387: i2l
      // 388: lxor
      // 389: l2i
      // 38a: istore 6
      // 38c: iload 6
      // 38e: ldc2_w 1940319558
      // 391: l2i
      // 392: ldc_w -169259504
      // 395: ixor
      // 396: invokestatic com/nnpg/aliceclient/access/b/nC.aN (II)I
      // 399: istore 6
      // 39b: goto 0bc
      // 39e: ldc_w -1915983083
      // 3a1: i2l
      // 3a2: ldc_w -1919632902
      // 3a5: i2l
      // 3a6: lxor
      // 3a7: l2i
      // 3a8: istore 6
      // 3aa: iload 6
      // 3ac: ldc_w -1856198821
      // 3af: i2l
      // 3b0: ldc_w -1853497879
      // 3b3: i2l
      // 3b4: lxor
      // 3b5: l2i
      // 3b6: invokestatic com/nnpg/aliceclient/access/b/nC.aO (II)I
      // 3b9: istore 6
      // 3bb: goto 0bc
      // 3be: ldc_w 1143737102
      // 3c1: istore 6
      // 3c3: iload 6
      // 3c5: ldc_w 1982130830
      // 3c8: i2l
      // 3c9: ldc_w 726721421
      // 3cc: i2l
      // 3cd: lxor
      // 3ce: l2i
      // 3cf: invokestatic com/nnpg/aliceclient/access/b/nC.aP (II)I
      // 3d2: istore 6
      // 3d4: goto 0f8
      // 3d7: ldc_w 262426950
      // 3da: i2l
      // 3db: ldc_w -380898950
      // 3de: i2l
      // 3df: lxor
      // 3e0: l2i
      // 3e1: ldc2_w -1733949650
      // 3e4: l2i
      // 3e5: ldc_w 1851532612
      // 3e8: ixor
      // 3e9: ixor
      // 3ea: ldc_w 1279642955
      // 3ed: i2l
      // 3ee: ldc_w 1279642953
      // 3f1: i2l
      // 3f2: lxor
      // 3f3: l2i
      // 3f4: idiv
      // 3f5: ldc_w 379472158
      // 3f8: i2l
      // 3f9: ldc_w -1939293574
      // 3fc: i2l
      // 3fd: lxor
      // 3fe: l2i
      // 3ff: invokestatic java/lang/Math.max (II)I
      // 402: ldc2_w 2112670117
      // 405: l2i
      // 406: ldc_w -1184603508
      // 409: ixor
      // 40a: isub
      // 40b: istore 6
      // 40d: goto 0e0
      // try (21 -> 28): 456 null
      // try (29 -> 58): 456 null
      // try (59 -> 63): 456 null
   }

   private static void w(Runnable var0) {
      int var2 = -2142105324 * (-677748975) / (2) + (-1112444063);

      while (true) {
         switch (var2) {
            case -1013302645:
            default:
               try {
                  var0.run();
               } catch (RuntimeException var3) {
                  var2 = (-1800311213) - (-1891092742) - -1696153710 ^ 1599008478;
                  switch (var2) {
                     case 902600984:
                        throw null;
                     case 902600985:
                     default:
                        var2 = -429095929;
                        var2 = nC.b(var2, -1161028758);
                        continue;
                  }
               }

               var2 = 1146892904;
               var2 = nC.a(var2, 725132080);
               break;
            case -1013302644:
               iC.e(8, 1);
               iO.p(
                  (boolean)(1),
                  Long.parseUnsignedLong("crosairqepbog", 32) ^ 3610890095262126311L,
                  Long.parseUnsignedLong("5ljgs1m9rgt0d", 32) ^ 6543198153254401037L
               );
               return;
            case -1013302643:
               return;
            case -1013302642:
               var2 = Math.max(
                     Math.max(-429095929 + 325088638 - 1327595904, 107231432),
                     1790687572
                  )
                  ^ -1457421351;
         }
      }
   }

   static {
      String[] var10000 = new String[5];
      _u("ӵ״՞ފԊӎۿԷַЖܝܓӬРҲڈޗޖЫܹڗҺګӍթ\u074bگԈխݖգطބпԨߋ\u05ecֵ֚ۧ۶ֿڃܱ֔ԇчѴѾӕڋԄЯз١՟ףӚڢו\u07bcѯݍӗа߬ճգՖ֔ݎۚӻԜݗսحۅЅЁןߢҬ܊־ߡى", var10000, 0, 5, -90997845);
      _s = var10000;
      a = _s[0];
      b = _s[1];
      c = _s[2];
      d = _s[3];
      e = _s[4];
}

}
