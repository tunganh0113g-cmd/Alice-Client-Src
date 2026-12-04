package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoPushBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.render.ScreenPass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.util.math.BlockPos;

public final class gZ {
   private static final int[] a;
   private static final int[] b;
   private static final b[] c = com.nnpg.aliceclient.access.b.b.values();
   private static final double d = 1.0;
   private static final double e = Math.sqrt(Double.longBitsToDouble(Long.parseUnsignedLong("4l56cr3onp6s1", 32) ^ 762459469068934017L));
   private static final double f = 2.2;
   private static final double g = 3.0;
   private static final double h = 1.5;
   public static final double i = 8.0;
   private static final double j = 3.0;
   private static final double k = 6.0;
   public static final double l = 16.0;
   public static final double m = 16.5;
   public static final double n = 15.0;
   public static final double o = 2.0;
   private static final double p = 0.8;
   public static final double q = 5.0;
   public static final int r = 10;
   public static final double s = 64.0;
   public static final double t = 1.5;
   private static final double u = 1.2000000000000002;
   private static final double v = 1.1;
   private final gs w;
   private final Set<tC> x;
   private final iY y = new iY();
   private BlockPos z;
   private sr A;
   private int B;
   private int C = 4;
   private int D = -1;
   private int E;
   private double F;
   private boolean G;
   private int H = 10;
   private final iY I = new iY();
   private volatile boolean J;
   private cO K;
   private gG L;
   private pl M;
   private int[] N;
   private int[] O;
   private int[] P;
   private iY Q;
   private boolean R;
   private double S;
   private long T;
   private static volatile boolean U = (boolean)(!"false".equalsIgnoreCase(System.getProperty("alice.autobuild.nativePathfinder", "true"))
      ? 1
      : 0);
   public static final double V = 0.0625;
   private static final int W = 7;
public void a() {
      this.J = (boolean)(1);
   }

   public gZ(gs var1) {
      this(var1, Set.of());
   }

   public gZ(gs var1, Set<tC> var2) {
      this.T = Long.parseUnsignedLong("2od9cjdd3tnha", 32) ^ -6037870679674659286L;
      this.w = var1;
      this.x = Set.copyOf(var2);

      for (tC var4 : this.x) {
         this.y.d(N(var4.b()));
      }
   }

   public gZ b(sr var1, int var2) {
      int var3 = -970851209 - -1241784751 + -326267853 + 1835079103;
      switch (var3) {
         case 1779744791:
            uL.q(
               -1,
               0,
               -1,
               5,
               6,
               0,
               -4473
            );
            return null;
         case 1779744792:
         default:
            this.A = var1;
            if (var1 == null) {
               var3 = -673248091;
               var3 = ad.aY(var3, -980499163);
            } else {
               var3 = (
                        Math.max(1824881722, -24359023) * -277369617
                           - (677582804)
                     )
                     / (9)
                  - (-1952280408);
            }

            int var10001;
            switch (var3) {
               case 1938130843:
               default:
                  var10001 = 0;
                  var3 = Math.max(
                        Math.max(
                           (1213987066) * (2141538885) / 12,
                           -1040407225
                        ),
                        -1163160987
                     )
                     - (-504676304);
                  break;
               case 1938130844:
                  ol.j(
                     Double.longBitsToDouble(Long.parseUnsignedLong("bl9eidagvfgbd", 32) ^ 379941099008409965L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("eql42mo9jhtca", 32) ^ 3260749848734397834L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("edam7rgunimag", 32) ^ -6433735268914079408L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9s327l5m36b3g", 32) ^ -6778964546109100944L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ai5mt4kld9ohc", 32) ^ -6262575080109972948L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("90ch2hhoh1ffi", 32) ^ -5777517385375236622L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2b2pmjbcs893n", 32) ^ 7320379758020404343L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("6i02b0fatkgn9", 32) ^ 2954443835399881449L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9vte6d6qr62as", 32) ^ -6920407095062623908L)
                  );
               case 1938130842:
                  var10001 = Math.max(0, var2);
                  var3 = Math.max(
                        Math.max(
                           1213987066 * 2141538885 / 12, -1040407225
                        ),
                        -1163160987
                     )
                     - -504676304;
            }

            switch (var3) {
               case 356326682:
                  qY.R();
               case 356326681:
               default:
                  this.B = var10001;
                  return this;
            }
      }
   }

   public gZ c(int var1) {
      this.C = Math.max(0, Math.min(4, var1));
      return this;
   }

   public gZ d(int var1) {
      this.D = var1;
      return this;
   }

   public gZ e(int var1, double var2) {
      this.E = Math.max(0, Math.min(var1, 15));
      this.F = var2;
      return this;
   }

   public gZ f(Set<BlockPos> var1) {
      int var4 = -30398975;
      var4 = ad.dy(var4, 28703952);

      label34:
      while (true) {
         switch (var4) {
            case -631172814:
               Iterator var2 = var1.iterator();
               var4 = -1561059455;
               var4 = ad.dv(var4, -80495776);

               while (true) {
                  switch (var4) {
                     case -1920908647:
                        rp.f(-1);
                        ny.h(Float.intBitsToFloat(0), Float.intBitsToFloat(-1082130432));
                        var4 = 144858873;
                        var4 = ad.dt(var4, -124409891);
                        break;
                     case -1920908646:
                        BlockPos var3 = (BlockPos)var2.next();
                        this.I.d(N(var3));
                        var4 = -1561059455;
                        var4 = ad.dx(var4, -164389438);
                        break;
                     case -1920908645:
                     default:
                        if (!var2.hasNext()) {
                           var4 = (
                                 Math.max(-1280482277, 1633855617) * -1270871783
                                    ^ 1549311388
                              )
                              + (1151564508)
                              - (-52901458);
                           continue label34;
                        }

                        var4 = -1743403296;
                        var4 = ad.dw(var4, -1439471503);
                  }
               }
            case -631172813:
               return this;
            case -631172812:
               oY.m(
                  -11340,
                  Double.longBitsToDouble(Long.parseUnsignedLong("59vt9sedj1n0c", 32) ^ -1508800555119485940L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("mfsvptptiesl", 32) ^ 5412095090566445973L),
                  (boolean)(0),
                  16,
                  0,
                  (boolean)(0)
               );
               bB.i(
                  (boolean)(1),
                  Float.intBitsToFloat(0),
                  10,
                  -1
               );
               var4 = -467103019;
               var4 = ad.ds(var4, 1012804757);
               break;
            case -631172811:
            default:
               this.I.b();
               if (var1 != null) {
                  var4 = Math.max(719977125, -1021851026)
                     ^ 1655615098
                     ^ -1842985491;
               } else {
                  var4 = -1280482277;
                  var4 = ad.du(var4, 1026547715);
               }
         }
      }
   }

   public gZ g(BlockPos var1) {
      int var2 = 420317420;
      var2 = ad.dD(var2, -38140882);

      var2 = switch (var2) {
         default -> {
            if (var1 == null) {
               yield (1506433361) - -1519501687 + (-1044075879);
            } else {
               var2 = -79495155;
               yield ad.dB(var2, 1591512249);
            }
         }
         case -1942760698 -> throw null;
      };

      BlockPos var10001;
      label27:
      while (true) {
         switch (var2) {
            case 1981859168:
               ci.x(
                  Double.longBitsToDouble(Long.parseUnsignedLong("cgoqkjblge0ht", 32) ^ 8616323536434692669L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("50mbkjv2vsna6", 32) ^ -1177281598010270394L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2evtmg2q6pcu6", 32) ^ 7432828898920674246L),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1059061760),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dth3fk0gjmm8s", 32) ^ -2219025982843823844L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fplg6g20p6ten", 32) ^ -4384810038199093801L)
               );
               oh.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("39r72kc8ql0n", 32) ^ 4730863273879884823L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2f6kedvvb6jsr", 32) ^ 7465435943985696667L)
               );
               var2 = 1783670553;
               var2 = ad.dz(var2, -1513619474);
               break;
            case 1981859169:
            default:
               var10001 = null;
               var2 = 364276680;
               var2 = ad.dC(var2, 68727351);
               break label27;
            case 1981859170:
               var10001 = var1.toImmutable();
               var2 = (Math.max(364276680, -2128979930) ^ 282618182)
                  - (175807874)
                  + -1156311866;
               break label27;
         }
      }

      while (true) {
         switch (var2) {
            case -1241024047:
               qk.h(Double.longBitsToDouble(Long.parseUnsignedLong("67nj29bljlkjj", 32) ^ -2581017462523112845L));
               var2 = -2008858924;
               var2 = ad.dA(var2, 1900565695);
               break;
            case -1241024046:
            default:
               this.z = var10001;
               return this;
         }
      }
   }

   public static void h(boolean var0) {
      U = var0;
   }

   public static boolean i() {
      return U;
   }

   public co j(BlockPos var1, List<BlockPos> var2, cO var3) {
      return this.k(var1, var2, var3, (boolean)(1));
   }

   public co k(BlockPos param1, List<BlockPos> param2, cO param3, boolean param4) {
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
      // 000: ldc_w -1219735394
      // 003: i2l
      // 004: ldc_w -1520803118
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 12
      // 00c: iload 12
      // 00e: ldc2_w 1171766107
      // 011: l2i
      // 012: ldc_w 503494733
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/ad.do (II)I
      // 019: istore 12
      // 01b: goto 338
      // 01e: aload 1
      // 01f: ifnull 61f
      // 022: goto 649
      // 025: aload 2
      // 026: ifnull 667
      // 029: goto 680
      // 02c: aload 2
      // 02d: invokeinterface java/util/List.isEmpty ()Z 1
      // 032: ifeq 69e
      // 035: goto 6c3
      // 038: new com/nnpg/aliceclient/access/b/co
      // 03b: dup
      // 03c: invokestatic java/util/List.of ()Ljava/util/List;
      // 03f: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 042: sipush 163
      // 045: aaload
      // 046: bipush 32
      // 048: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 04b: ldc2_w 5692794902492715930
      // 04e: lxor
      // 04f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 052: ldc_w -30526033
      // 055: i2l
      // 056: ldc_w -30526033
      // 059: i2l
      // 05a: lxor
      // 05b: l2i
      // 05c: ldc_w 492020478
      // 05f: i2l
      // 060: ldc_w 492020478
      // 063: i2l
      // 064: lxor
      // 065: l2i
      // 066: getstatic com/nnpg/aliceclient/access/b/cW.f Lcom/nnpg/aliceclient/access/b/cW;
      // 069: invokespecial com/nnpg/aliceclient/access/b/co.<init> (Ljava/util/List;DZILcom/nnpg/aliceclient/access/b/cW;)V
      // 06c: areturn
      // 06d: getstatic com/nnpg/aliceclient/access/b/gZ.U Z
      // 070: ifeq 6e5
      // 073: goto 71a
      // 076: aload 0
      // 077: getfield com/nnpg/aliceclient/access/b/gZ.w Lcom/nnpg/aliceclient/access/b/gs;
      // 07a: invokeinterface com/nnpg/aliceclient/access/b/gs.bounds ()[I 1
      // 07f: ifnull 748
      // 082: goto 764
      // 085: invokestatic com/nnpg/aliceclient/access/b/fU.a ()Z
      // 088: ifeq 790
      // 08b: goto 7cb
      // 08e: new java/util/HashSet
      // 091: dup
      // 092: invokespecial java/util/HashSet.<init> ()V
      // 095: astore 5
      // 097: aload 0
      // 098: getfield com/nnpg/aliceclient/access/b/gZ.I Lcom/nnpg/aliceclient/access/b/iY;
      // 09b: invokevirtual com/nnpg/aliceclient/access/b/iY.f ()[J
      // 09e: astore 6
      // 0a0: aload 6
      // 0a2: arraylength
      // 0a3: istore 7
      // 0a5: ldc_w 1554626812
      // 0a8: i2l
      // 0a9: ldc_w 1554626812
      // 0ac: i2l
      // 0ad: lxor
      // 0ae: l2i
      // 0af: istore 8
      // 0b1: goto 7fb
      // 0b4: iload 8
      // 0b6: iload 7
      // 0b8: if_icmpge 81b
      // 0bb: goto 850
      // 0be: aload 6
      // 0c0: iload 8
      // 0c2: laload
      // 0c3: lstore 9
      // 0c5: aload 5
      // 0c7: lload 9
      // 0c9: invokestatic com/nnpg/aliceclient/access/b/gZ.O (J)Lnet/minecraft/util/math/BlockPos;
      // 0cc: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 0d1: pop
      // 0d2: iinc 8 1
      // 0d5: goto 873
      // 0d8: aload 0
      // 0d9: getfield com/nnpg/aliceclient/access/b/gZ.w Lcom/nnpg/aliceclient/access/b/gs;
      // 0dc: aload 1
      // 0dd: aload 2
      // 0de: aload 3
      // 0df: aload 0
      // 0e0: getfield com/nnpg/aliceclient/access/b/gZ.C I
      // 0e3: aload 0
      // 0e4: getfield com/nnpg/aliceclient/access/b/gZ.D I
      // 0e7: aload 0
      // 0e8: getfield com/nnpg/aliceclient/access/b/gZ.E I
      // 0eb: aload 0
      // 0ec: getfield com/nnpg/aliceclient/access/b/gZ.F D
      // 0ef: aload 0
      // 0f0: getfield com/nnpg/aliceclient/access/b/gZ.A Lcom/nnpg/aliceclient/access/b/sr;
      // 0f3: aload 0
      // 0f4: getfield com/nnpg/aliceclient/access/b/gZ.B I
      // 0f7: aload 5
      // 0f9: aload 0
      // 0fa: getfield com/nnpg/aliceclient/access/b/gZ.z Lnet/minecraft/util/math/BlockPos;
      // 0fd: aload 0
      // 0fe: getfield com/nnpg/aliceclient/access/b/gZ.x Ljava/util/Set;
      // 101: iload 4
      // 103: invokestatic com/nnpg/aliceclient/access/b/vN.a (Lcom/nnpg/aliceclient/access/b/gs;Lnet/minecraft/util/math/BlockPos;Ljava/util/List;Lcom/nnpg/aliceclient/access/b/cO;IIIDLcom/nnpg/aliceclient/access/b/sr;ILjava/util/Set;Lnet/minecraft/util/math/BlockPos;Ljava/util/Set;Z)Lcom/nnpg/aliceclient/access/b/co;
      // 106: astore 6
      // 108: aload 6
      // 10a: ifnull 8a8
      // 10d: goto 8c6
      // 110: aload 6
      // 112: areturn
      // 113: aload 0
      // 114: aload 3
      // 115: putfield com/nnpg/aliceclient/access/b/gZ.K Lcom/nnpg/aliceclient/access/b/cO;
      // 118: aload 0
      // 119: iload 4
      // 11b: putfield com/nnpg/aliceclient/access/b/gZ.R Z
      // 11e: aload 0
      // 11f: iload 4
      // 121: ifne 8e4
      // 124: goto 912
      // 127: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 12a: sipush 165
      // 12d: aaload
      // 12e: bipush 32
      // 130: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 133: ldc2_w -2061559775131036892
      // 136: lxor
      // 137: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 13a: goto 94f
      // 13d: aload 3
      // 13e: invokevirtual com/nnpg/aliceclient/access/b/cO.b ()I
      // 141: ldc2_w -1590262775
      // 144: l2i
      // 145: ldc_w 557220873
      // 148: ixor
      // 149: if_icmpne 97f
      // 14c: goto 998
      // 14f: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 152: sipush 171
      // 155: aaload
      // 156: bipush 32
      // 158: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 15b: ldc2_w -7969991525341760433
      // 15e: lxor
      // 15f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 162: goto 9b8
      // 165: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 168: sipush 170
      // 16b: aaload
      // 16c: bipush 32
      // 16e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 171: ldc2_w -1741722612772830510
      // 174: lxor
      // 175: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 178: goto 9d4
      // 17b: putfield com/nnpg/aliceclient/access/b/gZ.S D
      // 17e: aload 0
      // 17f: aload 0
      // 180: getfield com/nnpg/aliceclient/access/b/gZ.z Lnet/minecraft/util/math/BlockPos;
      // 183: ifnonnull a04
      // 186: goto a24
      // 189: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 18c: sipush 174
      // 18f: aaload
      // 190: bipush 32
      // 192: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 195: ldc2_w -5011781706992022811
      // 198: lxor
      // 199: goto a50
      // 19c: aload 0
      // 19d: getfield com/nnpg/aliceclient/access/b/gZ.z Lnet/minecraft/util/math/BlockPos;
      // 1a0: invokestatic com/nnpg/aliceclient/access/b/gZ.N (Lnet/minecraft/util/math/BlockPos;)J
      // 1a3: goto a6a
      // 1a6: nop
      // 1a7: ldc2_w -1899429355
      // 1aa: l2i
      // 1ab: ldc_w -1899429353
      // 1ae: ixor
      // 1af: ldc2_w -204656152
      // 1b2: l2i
      // 1b3: ldc_w -204656152
      // 1b6: ixor
      // 1b7: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 1ba: sipush 166
      // 1bd: aaload
      // 1be: bipush 32
      // 1c0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1c3: ldc2_w 9024801471250158466
      // 1c6: lxor
      // 1c7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ca: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 1cd: sipush 164
      // 1d0: aaload
      // 1d1: bipush 32
      // 1d3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1d6: ldc2_w -1337990953314177157
      // 1d9: lxor
      // 1da: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1dd: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 1e0: sipush 160
      // 1e3: aaload
      // 1e4: bipush 32
      // 1e6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1e9: ldc2_w -2138712264805058323
      // 1ec: lxor
      // 1ed: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1f0: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 1f3: sipush 172
      // 1f6: aaload
      // 1f7: bipush 32
      // 1f9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1fc: ldc2_w 1284319125582988106
      // 1ff: lxor
      // 200: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 203: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 206: sipush 162
      // 209: aaload
      // 20a: bipush 32
      // 20c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 20f: ldc2_w 8550975061063191722
      // 212: lxor
      // 213: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 216: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 219: sipush 169
      // 21c: aaload
      // 21d: bipush 32
      // 21f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 222: ldc2_w 3996682413875216339
      // 225: lxor
      // 226: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 229: invokestatic com/nnpg/aliceclient/access/b/bi.s (IIDDDDDD)Z
      // 22c: pop
      // 22d: putfield com/nnpg/aliceclient/access/b/gZ.T J
      // 230: aload 0
      // 231: ldc2_w 403519725
      // 234: l2i
      // 235: ldc_w 403519725
      // 238: ixor
      // 239: putfield com/nnpg/aliceclient/access/b/gZ.G Z
      // 23c: aload 0
      // 23d: new com/nnpg/aliceclient/access/b/gG
      // 240: dup
      // 241: aload 0
      // 242: getfield com/nnpg/aliceclient/access/b/gZ.w Lcom/nnpg/aliceclient/access/b/gs;
      // 245: aload 1
      // 246: invokespecial com/nnpg/aliceclient/access/b/gG.<init> (Lcom/nnpg/aliceclient/access/b/gs;Lnet/minecraft/util/math/BlockPos;)V
      // 249: putfield com/nnpg/aliceclient/access/b/gZ.L Lcom/nnpg/aliceclient/access/b/gG;
      // 24c: goto a8a
      // 24f: aload 0
      // 250: aload 0
      // 251: aload 1
      // 252: invokevirtual net/minecraft/util/math/BlockPos.getX ()I
      // 255: aload 1
      // 256: invokevirtual net/minecraft/util/math/BlockPos.getY ()I
      // 259: aload 1
      // 25a: invokevirtual net/minecraft/util/math/BlockPos.getZ ()I
      // 25d: invokevirtual com/nnpg/aliceclient/access/b/gZ.G (III)Z
      // 260: ifeq aa8
      // 263: goto ac1
      // 266: ldc_w 2147483647
      // 269: goto adf
      // 26c: ldc2_w -2069357756
      // 26f: l2i
      // 270: ldc_w -2069357746
      // 273: ixor
      // 274: goto b04
      // 277: putfield com/nnpg/aliceclient/access/b/gZ.H I
      // 27a: aload 0
      // 27b: aload 1
      // 27c: aload 2
      // 27d: invokevirtual com/nnpg/aliceclient/access/b/gZ.l (Lnet/minecraft/util/math/BlockPos;Ljava/util/List;)Z
      // 280: ifne b22
      // 283: goto b52
      // 286: new com/nnpg/aliceclient/access/b/co
      // 289: dup
      // 28a: invokestatic java/util/List.of ()Ljava/util/List;
      // 28d: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 290: sipush 167
      // 293: aaload
      // 294: bipush 32
      // 296: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 299: ldc2_w -1481382231379987439
      // 29c: lxor
      // 29d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2a0: ldc2_w -1102833243
      // 2a3: l2i
      // 2a4: ldc_w -1102833243
      // 2a7: ixor
      // 2a8: ldc2_w -1278111737
      // 2ab: l2i
      // 2ac: ldc_w -1278111737
      // 2af: ixor
      // 2b0: getstatic com/nnpg/aliceclient/access/b/cW.f Lcom/nnpg/aliceclient/access/b/cW;
      // 2b3: invokespecial com/nnpg/aliceclient/access/b/co.<init> (Ljava/util/List;DZILcom/nnpg/aliceclient/access/b/cW;)V
      // 2b6: astore 5
      // 2b8: goto b6e
      // 2bb: aload 0
      // 2bc: aconst_null
      // 2bd: putfield com/nnpg/aliceclient/access/b/gZ.L Lcom/nnpg/aliceclient/access/b/gG;
      // 2c0: aload 0
      // 2c1: aconst_null
      // 2c2: putfield com/nnpg/aliceclient/access/b/gZ.M Lcom/nnpg/aliceclient/access/b/pl;
      // 2c5: aload 0
      // 2c6: aconst_null
      // 2c7: putfield com/nnpg/aliceclient/access/b/gZ.Q Lcom/nnpg/aliceclient/access/b/iY;
      // 2ca: aload 5
      // 2cc: areturn
      // 2cd: aload 0
      // 2ce: new com/nnpg/aliceclient/access/b/pl
      // 2d1: dup
      // 2d2: invokespecial com/nnpg/aliceclient/access/b/pl.<init> ()V
      // 2d5: putfield com/nnpg/aliceclient/access/b/gZ.M Lcom/nnpg/aliceclient/access/b/pl;
      // 2d8: aload 0
      // 2d9: aload 1
      // 2da: invokevirtual com/nnpg/aliceclient/access/b/gZ.m (Lnet/minecraft/util/math/BlockPos;)Lcom/nnpg/aliceclient/access/b/co;
      // 2dd: astore 5
      // 2df: new com/nnpg/aliceclient/access/b/co
      // 2e2: dup
      // 2e3: aload 5
      // 2e5: invokevirtual com/nnpg/aliceclient/access/b/co.d ()Ljava/util/List;
      // 2e8: aload 5
      // 2ea: invokevirtual com/nnpg/aliceclient/access/b/co.e ()D
      // 2ed: aload 5
      // 2ef: invokevirtual com/nnpg/aliceclient/access/b/co.f ()Z
      // 2f2: aload 5
      // 2f4: invokevirtual com/nnpg/aliceclient/access/b/co.g ()I
      // 2f7: aload 5
      // 2f9: invokevirtual com/nnpg/aliceclient/access/b/co.h ()Lcom/nnpg/aliceclient/access/b/cW;
      // 2fc: aload 0
      // 2fd: getfield com/nnpg/aliceclient/access/b/gZ.G Z
      // 300: aload 0
      // 301: getfield com/nnpg/aliceclient/access/b/gZ.L Lcom/nnpg/aliceclient/access/b/gG;
      // 304: getfield com/nnpg/aliceclient/access/b/gG.s Z
      // 307: invokespecial com/nnpg/aliceclient/access/b/co.<init> (Ljava/util/List;DZILcom/nnpg/aliceclient/access/b/cW;ZZ)V
      // 30a: astore 6
      // 30c: goto b8a
      // 30f: aload 0
      // 310: aconst_null
      // 311: putfield com/nnpg/aliceclient/access/b/gZ.L Lcom/nnpg/aliceclient/access/b/gG;
      // 314: aload 0
      // 315: aconst_null
      // 316: putfield com/nnpg/aliceclient/access/b/gZ.M Lcom/nnpg/aliceclient/access/b/pl;
      // 319: aload 0
      // 31a: aconst_null
      // 31b: putfield com/nnpg/aliceclient/access/b/gZ.Q Lcom/nnpg/aliceclient/access/b/iY;
      // 31e: aload 6
      // 320: areturn
      // 321: astore 11
      // 323: goto ba3
      // 326: aload 0
      // 327: aconst_null
      // 328: putfield com/nnpg/aliceclient/access/b/gZ.L Lcom/nnpg/aliceclient/access/b/gG;
      // 32b: aload 0
      // 32c: aconst_null
      // 32d: putfield com/nnpg/aliceclient/access/b/gZ.M Lcom/nnpg/aliceclient/access/b/pl;
      // 330: aload 0
      // 331: aconst_null
      // 332: putfield com/nnpg/aliceclient/access/b/gZ.Q Lcom/nnpg/aliceclient/access/b/iY;
      // 335: aload 11
      // 337: athrow
      // 338: iload 12
      // 33a: tableswitch -796 1871252115 1871252127 -109 -782 -684 -693 -717 -796 -551 -708 342 -235 -180 -770 -789
      // 37c: iload 12
      // 37e: tableswitch -714 -1904192365 -1904192362 -678 -704 276 -714
      // 39c: iload 12
      // 39e: tableswitch -654 994614278 994614279 247 -654
      // 3b4: iload 12
      // 3b6: tableswitch -655 -2087509650 -2087509642 -336 -538 -330 -633 -655 -557 -615 -593 338
      // 3e8: iload 12
      // 3ea: tableswitch -623 -1762917815 -1762917814 455 -623
      // 400: iload 12
      // 402: tableswitch -469 -1522247853 -1522247852 -604 -469
      // 418: iload 12
      // 41a: tableswitch -419 1167454322 1167454323 -419 463
      // 430: iload 12
      // 432: tableswitch -375 -1682447970 -1682447969 443 -375
      // 448: iload 12
      // 44a: tableswitch -315 1663625231 1663625232 -315 419
      // 460: iload 12
      // 462: tableswitch -321 -1096371997 -1096371996 429 -321
      // 478: iload 12
      // 47a: tableswitch -340 -1602497669 -1602497668 409 -340
      // 490: aconst_null
      // 491: areturn
      // 492: nop
      // 493: aconst_null
      // 494: athrow
      // 495: ldc_w -307472606
      // 498: i2l
      // 499: ldc_w -307472606
      // 49c: i2l
      // 49d: lxor
      // 49e: l2i
      // 49f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 4a2: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 4a5: sipush 159
      // 4a8: aaload
      // 4a9: bipush 32
      // 4ab: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4ae: ldc2_w 3205573702167064376
      // 4b1: lxor
      // 4b2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4b5: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 4b8: sipush 168
      // 4bb: aaload
      // 4bc: bipush 32
      // 4be: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4c1: ldc2_w -7677676947532989124
      // 4c4: lxor
      // 4c5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4c8: invokestatic com/nnpg/aliceclient/access/b/jA.d (FDD)Ljava/lang/Float;
      // 4cb: pop
      // 4cc: ldc_w 326940481
      // 4cf: i2l
      // 4d0: ldc_w -326940482
      // 4d3: i2l
      // 4d4: lxor
      // 4d5: l2i
      // 4d6: ldc_w -455103896
      // 4d9: i2l
      // 4da: ldc_w -455103902
      // 4dd: i2l
      // 4de: lxor
      // 4df: l2i
      // 4e0: ldc2_w -1123435556
      // 4e3: l2i
      // 4e4: ldc_w -1123435557
      // 4e7: ixor
      // 4e8: ldc2_w -2069685763
      // 4eb: l2i
      // 4ec: ldc_w -2069685764
      // 4ef: ixor
      // 4f0: ldc2_w -705105543
      // 4f3: l2i
      // 4f4: ldc_w -705105544
      // 4f7: ixor
      // 4f8: ldc_w 1438564442
      // 4fb: i2l
      // 4fc: ldc_w 1438564434
      // 4ff: i2l
      // 500: lxor
      // 501: l2i
      // 502: invokestatic com/nnpg/aliceclient/access/b/eH.p (IIIIII)I
      // 505: pop
      // 506: aconst_null
      // 507: areturn
      // 508: nop
      // 509: ldc2_w -1438462369
      // 50c: l2i
      // 50d: ldc_w 1438462368
      // 510: ixor
      // 511: ldc_w -139411037
      // 514: i2l
      // 515: ldc_w 139411036
      // 518: i2l
      // 519: lxor
      // 51a: l2i
      // 51b: ldc_w -2044525158
      // 51e: i2l
      // 51f: ldc_w -2044525157
      // 522: i2l
      // 523: lxor
      // 524: l2i
      // 525: ldc2_w 1787902420
      // 528: l2i
      // 529: ldc_w 1787902384
      // 52c: ixor
      // 52d: ldc2_w -1734942120
      // 530: l2i
      // 531: ldc_w -1734942120
      // 534: ixor
      // 535: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 538: ldc2_w 88992081
      // 53b: l2i
      // 53c: ldc_w -88992082
      // 53f: ixor
      // 540: ldc2_w -1833324135
      // 543: l2i
      // 544: ldc_w -1833324135
      // 547: ixor
      // 548: ldc2_w -1649051052
      // 54b: l2i
      // 54c: ldc_w -1649051051
      // 54f: ixor
      // 550: invokestatic com/nnpg/aliceclient/access/b/ey.n (IIIIFIII)[I
      // 553: pop
      // 554: ldc2_w -1028762872
      // 557: l2i
      // 558: ldc_w -1028762871
      // 55b: ixor
      // 55c: ldc_w 163647313
      // 55f: i2l
      // 560: ldc_w 163647313
      // 563: i2l
      // 564: lxor
      // 565: l2i
      // 566: ldc_w -1766650809
      // 569: i2l
      // 56a: ldc_w -1766650810
      // 56d: i2l
      // 56e: lxor
      // 56f: l2i
      // 570: ldc2_w 149925914
      // 573: l2i
      // 574: ldc_w 149925912
      // 577: ixor
      // 578: invokestatic com/nnpg/aliceclient/access/b/df.d (ZZZI)I
      // 57b: pop
      // 57c: ldc2_w -116364549
      // 57f: l2i
      // 580: ldc_w 281247046
      // 583: ixor
      // 584: ldc2_w 1317448323
      // 587: l2i
      // 588: ldc_w 1317448324
      // 58b: ixor
      // 58c: idiv
      // 58d: ldc_w -1423433026
      // 590: i2l
      // 591: ldc_w -2056541698
      // 594: i2l
      // 595: lxor
      // 596: l2i
      // 597: ixor
      // 598: ldc_w 1565330677
      // 59b: i2l
      // 59c: ldc_w 1954936730
      // 59f: i2l
      // 5a0: lxor
      // 5a1: l2i
      // 5a2: imul
      // 5a3: ldc2_w 1102784467
      // 5a6: l2i
      // 5a7: ldc_w -1762948548
      // 5aa: ixor
      // 5ab: isub
      // 5ac: istore 12
      // 5ae: goto 3b4
      // 5b1: nop
      // 5b2: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 5b5: sipush 173
      // 5b8: aaload
      // 5b9: bipush 32
      // 5bb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 5be: ldc2_w -6481312796673732668
      // 5c1: lxor
      // 5c2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 5c5: getstatic com/nnpg/aliceclient/access/b/gZ.X [Ljava/lang/String;
      // 5c8: sipush 161
      // 5cb: aaload
      // 5cc: bipush 32
      // 5ce: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 5d1: ldc2_w -4861248110842518282
      // 5d4: lxor
      // 5d5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 5d8: ldc_w 1291057492
      // 5db: i2l
      // 5dc: ldc_w 1291057492
      // 5df: i2l
      // 5e0: lxor
      // 5e1: l2i
      // 5e2: invokestatic com/nnpg/aliceclient/access/b/oY.o (DDZ)Z
      // 5e5: pop
      // 5e6: goto 17b
      // 5e9: pop
      // 5ea: pop
      // 5eb: aconst_null
      // 5ec: areturn
      // 5ed: ldc2_w -588455258
      // 5f0: l2i
      // 5f1: ldc_w -588455260
      // 5f4: ixor
      // 5f5: ldc_w 352553005
      // 5f8: i2l
      // 5f9: ldc_w 352553005
      // 5fc: i2l
      // 5fd: lxor
      // 5fe: l2i
      // 5ff: ldc_w -1568330220
      // 602: i2l
      // 603: ldc_w -1568330244
      // 606: i2l
      // 607: lxor
      // 608: l2i
      // 609: invokestatic com/nnpg/aliceclient/access/b/nu.r (III)I
      // 60c: pop
      // 60d: aconst_null
      // 60e: areturn
      // 60f: nop
      // 610: pop
      // 611: aconst_null
      // 612: athrow
      // 613: nop
      // 614: invokestatic com/nnpg/aliceclient/access/b/oy.a ()Z
      // 617: pop
      // 618: invokestatic com/nnpg/aliceclient/bridge/builtin/ZoomBridge.renderHands ()Z
      // 61b: pop
      // 61c: goto 326
      // 61f: ldc2_w 1209147184
      // 622: l2i
      // 623: ldc_w -1621858950
      // 626: ixor
      // 627: ldc_w 1336782985
      // 62a: i2l
      // 62b: ldc_w 1251392240
      // 62e: i2l
      // 62f: lxor
      // 630: l2i
      // 631: ixor
      // 632: ldc2_w -2022475883
      // 635: l2i
      // 636: ldc_w -853441761
      // 639: ixor
      // 63a: ixor
      // 63b: ldc2_w 1151499299
      // 63e: l2i
      // 63f: ldc_w -1291521532
      // 642: ixor
      // 643: ixor
      // 644: istore 12
      // 646: goto 338
      // 649: ldc2_w 247705307
      // 64c: l2i
      // 64d: ldc_w -808891027
      // 650: ixor
      // 651: istore 12
      // 653: iload 12
      // 655: ldc_w -838733294
      // 658: i2l
      // 659: ldc_w 652469493
      // 65c: i2l
      // 65d: lxor
      // 65e: l2i
      // 65f: invokestatic com/nnpg/aliceclient/access/b/ad.cV (II)I
      // 662: istore 12
      // 664: goto 338
      // 667: ldc_w 32267163
      // 66a: i2l
      // 66b: ldc_w -693493295
      // 66e: i2l
      // 66f: lxor
      // 670: l2i
      // 671: istore 12
      // 673: iload 12
      // 675: ldc_w -1109350280
      // 678: invokestatic com/nnpg/aliceclient/access/b/ad.cW (II)I
      // 67b: istore 12
      // 67d: goto 338
      // 680: ldc2_w -1412041800
      // 683: l2i
      // 684: ldc_w 2042445095
      // 687: ixor
      // 688: istore 12
      // 68a: iload 12
      // 68c: ldc_w 1861634225
      // 68f: i2l
      // 690: ldc_w 1338896362
      // 693: i2l
      // 694: lxor
      // 695: l2i
      // 696: invokestatic com/nnpg/aliceclient/access/b/ad.cX (II)I
      // 699: istore 12
      // 69b: goto 338
      // 69e: ldc2_w 1128810776
      // 6a1: l2i
      // 6a2: ldc_w -1538188330
      // 6a5: ixor
      // 6a6: ldc_w -2125917720
      // 6a9: i2l
      // 6aa: ldc_w 1330152768
      // 6ad: i2l
      // 6ae: lxor
      // 6af: l2i
      // 6b0: ixor
      // 6b1: ldc2_w 980065955
      // 6b4: l2i
      // 6b5: ldc_w 980065960
      // 6b8: ixor
      // 6b9: idiv
      // 6ba: ldc_w 1808571255
      // 6bd: iadd
      // 6be: istore 12
      // 6c0: goto 338
      // 6c3: ldc_w 1005903432
      // 6c6: i2l
      // 6c7: ldc_w -323836926
      // 6ca: i2l
      // 6cb: lxor
      // 6cc: l2i
      // 6cd: ldc_w 87755385
      // 6d0: ixor
      // 6d1: ldc_w 1246950538
      // 6d4: ixor
      // 6d5: ldc_w 1159682040
      // 6d8: i2l
      // 6d9: ldc_w -1296442913
      // 6dc: i2l
      // 6dd: lxor
      // 6de: l2i
      // 6df: ixor
      // 6e0: istore 12
      // 6e2: goto 338
      // 6e5: ldc2_w -93002219
      // 6e8: l2i
      // 6e9: ldc_w 1076858505
      // 6ec: ixor
      // 6ed: ldc_w 2054250687
      // 6f0: i2l
      // 6f1: ldc_w 4872479
      // 6f4: i2l
      // 6f5: lxor
      // 6f6: l2i
      // 6f7: invokestatic java/lang/Math.max (II)I
      // 6fa: ldc2_w 1811577802
      // 6fd: l2i
      // 6fe: ldc_w -1361690967
      // 701: ixor
      // 702: imul
      // 703: ldc2_w 1230718551
      // 706: l2i
      // 707: ldc_w 1977545758
      // 70a: ixor
      // 70b: imul
      // 70c: ldc2_w 1367028354
      // 70f: l2i
      // 710: ldc_w -1218273285
      // 713: ixor
      // 714: ixor
      // 715: istore 12
      // 717: goto 338
      // 71a: ldc_w 1133885973
      // 71d: i2l
      // 71e: ldc_w -44293082
      // 721: i2l
      // 722: lxor
      // 723: l2i
      // 724: ldc_w 609014533
      // 727: i2l
      // 728: ldc_w 1981528049
      // 72b: i2l
      // 72c: lxor
      // 72d: l2i
      // 72e: ixor
      // 72f: ldc2_w 1697702116
      // 732: l2i
      // 733: ldc_w -334794964
      // 736: ixor
      // 737: invokestatic java/lang/Math.max (II)I
      // 73a: ldc2_w 1035717599
      // 73d: l2i
      // 73e: ldc_w -1096008830
      // 741: ixor
      // 742: ixor
      // 743: istore 12
      // 745: goto 338
      // 748: ldc2_w 798947111
      // 74b: l2i
      // 74c: ldc_w -1782210629
      // 74f: ixor
      // 750: istore 12
      // 752: iload 12
      // 754: ldc2_w -1547700185
      // 757: l2i
      // 758: ldc_w -775272536
      // 75b: ixor
      // 75c: invokestatic com/nnpg/aliceclient/access/b/ad.cY (II)I
      // 75f: istore 12
      // 761: goto 338
      // 764: ldc2_w 225391165
      // 767: l2i
      // 768: ldc_w -446635429
      // 76b: ixor
      // 76c: ldc_w 1982530103
      // 76f: i2l
      // 770: ldc_w 2029669856
      // 773: i2l
      // 774: lxor
      // 775: l2i
      // 776: imul
      // 777: ldc_w -1293732227
      // 77a: i2l
      // 77b: ldc_w -1756666148
      // 77e: i2l
      // 77f: lxor
      // 780: l2i
      // 781: ixor
      // 782: ldc2_w 105473691
      // 785: l2i
      // 786: ldc_w 291159312
      // 789: ixor
      // 78a: iadd
      // 78b: istore 12
      // 78d: goto 338
      // 790: ldc_w 1565000913
      // 793: i2l
      // 794: ldc_w -418157491
      // 797: i2l
      // 798: lxor
      // 799: l2i
      // 79a: ldc_w 913887828
      // 79d: i2l
      // 79e: ldc_w 1279519732
      // 7a1: i2l
      // 7a2: lxor
      // 7a3: l2i
      // 7a4: invokestatic java/lang/Math.max (II)I
      // 7a7: ldc2_w 333144463
      // 7aa: l2i
      // 7ab: ldc_w -688446228
      // 7ae: ixor
      // 7af: imul
      // 7b0: ldc_w 931635017
      // 7b3: i2l
      // 7b4: ldc_w 184691968
      // 7b7: i2l
      // 7b8: lxor
      // 7b9: l2i
      // 7ba: imul
      // 7bb: ldc_w 1911019557
      // 7be: i2l
      // 7bf: ldc_w -1744931492
      // 7c2: i2l
      // 7c3: lxor
      // 7c4: l2i
      // 7c5: ixor
      // 7c6: istore 12
      // 7c8: goto 338
      // 7cb: ldc_w -1356462387
      // 7ce: i2l
      // 7cf: ldc_w -580874997
      // 7d2: i2l
      // 7d3: lxor
      // 7d4: l2i
      // 7d5: ldc2_w 1278741797
      // 7d8: l2i
      // 7d9: ldc_w 702693625
      // 7dc: ixor
      // 7dd: invokestatic java/lang/Math.max (II)I
      // 7e0: ldc_w -83266060
      // 7e3: i2l
      // 7e4: ldc_w 355686501
      // 7e7: i2l
      // 7e8: lxor
      // 7e9: l2i
      // 7ea: ixor
      // 7eb: ldc_w -1031737084
      // 7ee: i2l
      // 7ef: ldc_w 829775302
      // 7f2: i2l
      // 7f3: lxor
      // 7f4: l2i
      // 7f5: ixor
      // 7f6: istore 12
      // 7f8: goto 338
      // 7fb: ldc_w -514777832
      // 7fe: i2l
      // 7ff: ldc_w 416900098
      // 802: i2l
      // 803: lxor
      // 804: l2i
      // 805: istore 12
      // 807: iload 12
      // 809: ldc_w 1120026819
      // 80c: i2l
      // 80d: ldc_w 1061684694
      // 810: i2l
      // 811: lxor
      // 812: l2i
      // 813: invokestatic com/nnpg/aliceclient/access/b/ad.cZ (II)I
      // 816: istore 12
      // 818: goto 37c
      // 81b: ldc2_w 2085180525
      // 81e: l2i
      // 81f: ldc_w -81455616
      // 822: ixor
      // 823: ldc2_w -1342006517
      // 826: l2i
      // 827: ldc_w -168315443
      // 82a: ixor
      // 82b: isub
      // 82c: ldc_w -1754513499
      // 82f: i2l
      // 830: ldc_w -135422331
      // 833: i2l
      // 834: lxor
      // 835: l2i
      // 836: iadd
      // 837: ldc_w -595406580
      // 83a: i2l
      // 83b: ldc_w 1843353360
      // 83e: i2l
      // 83f: lxor
      // 840: l2i
      // 841: iadd
      // 842: ldc2_w 618328258
      // 845: l2i
      // 846: ldc_w -535882094
      // 849: ixor
      // 84a: isub
      // 84b: istore 12
      // 84d: goto 37c
      // 850: ldc_w -1392991283
      // 853: i2l
      // 854: ldc_w -250729699
      // 857: i2l
      // 858: lxor
      // 859: l2i
      // 85a: ldc_w 39516280
      // 85d: i2l
      // 85e: ldc_w 39516277
      // 861: i2l
      // 862: lxor
      // 863: l2i
      // 864: idiv
      // 865: ldc2_w 974709006
      // 868: l2i
      // 869: ldc_w -1117971897
      // 86c: ixor
      // 86d: iadd
      // 86e: istore 12
      // 870: goto 37c
      // 873: ldc_w -648152977
      // 876: i2l
      // 877: ldc_w 550863221
      // 87a: i2l
      // 87b: lxor
      // 87c: l2i
      // 87d: ldc2_w -1661757611
      // 880: l2i
      // 881: ldc_w -1435164981
      // 884: ixor
      // 885: isub
      // 886: ldc_w 999248825
      // 889: i2l
      // 88a: ldc_w 999248827
      // 88d: i2l
      // 88e: lxor
      // 88f: l2i
      // 890: idiv
      // 891: ldc2_w 1775129697
      // 894: l2i
      // 895: ldc_w 19267619
      // 898: ixor
      // 899: ixor
      // 89a: ldc2_w -1411493492
      // 89d: l2i
      // 89e: ldc_w -1405704474
      // 8a1: ixor
      // 8a2: ixor
      // 8a3: istore 12
      // 8a5: goto 37c
      // 8a8: ldc2_w 739769631
      // 8ab: l2i
      // 8ac: ldc_w -1773365885
      // 8af: ixor
      // 8b0: istore 12
      // 8b2: iload 12
      // 8b4: ldc_w 394306484
      // 8b7: i2l
      // 8b8: ldc_w -1090947633
      // 8bb: i2l
      // 8bc: lxor
      // 8bd: l2i
      // 8be: invokestatic com/nnpg/aliceclient/access/b/ad.da (II)I
      // 8c1: istore 12
      // 8c3: goto 338
      // 8c6: ldc2_w 591894465
      // 8c9: l2i
      // 8ca: ldc_w 985633445
      // 8cd: ixor
      // 8ce: istore 12
      // 8d0: iload 12
      // 8d2: ldc_w 1782047846
      // 8d5: i2l
      // 8d6: ldc_w -363284951
      // 8d9: i2l
      // 8da: lxor
      // 8db: l2i
      // 8dc: invokestatic com/nnpg/aliceclient/access/b/ad.db (II)I
      // 8df: istore 12
      // 8e1: goto 39c
      // 8e4: ldc_w -358312408
      // 8e7: i2l
      // 8e8: ldc_w 348144849
      // 8eb: i2l
      // 8ec: lxor
      // 8ed: l2i
      // 8ee: ldc_w 1227906760
      // 8f1: i2l
      // 8f2: ldc_w 482447303
      // 8f5: i2l
      // 8f6: lxor
      // 8f7: l2i
      // 8f8: imul
      // 8f9: ldc2_w 915834707
      // 8fc: l2i
      // 8fd: ldc_w -314903020
      // 900: ixor
      // 901: isub
      // 902: ldc_w 556670635
      // 905: i2l
      // 906: ldc_w 56691828
      // 909: i2l
      // 90a: lxor
      // 90b: l2i
      // 90c: isub
      // 90d: istore 12
      // 90f: goto 3b4
      // 912: ldc2_w 1964472831
      // 915: l2i
      // 916: ldc_w 1332259690
      // 919: ixor
      // 91a: ldc_w -380432302
      // 91d: i2l
      // 91e: ldc_w -648940234
      // 921: i2l
      // 922: lxor
      // 923: l2i
      // 924: iadd
      // 925: ldc_w -981784818
      // 928: i2l
      // 929: ldc_w -842313915
      // 92c: i2l
      // 92d: lxor
      // 92e: l2i
      // 92f: iadd
      // 930: ldc_w 748167188
      // 933: isub
      // 934: ldc_w -1304525075
      // 937: i2l
      // 938: ldc_w -655494316
      // 93b: i2l
      // 93c: lxor
      // 93d: l2i
      // 93e: ixor
      // 93f: ldc_w 1901563965
      // 942: i2l
      // 943: ldc_w -639450070
      // 946: i2l
      // 947: lxor
      // 948: l2i
      // 949: isub
      // 94a: istore 12
      // 94c: goto 3b4
      // 94f: ldc2_w -186497262
      // 952: l2i
      // 953: ldc_w 513759072
      // 956: ixor
      // 957: ldc_w 1349829111
      // 95a: i2l
      // 95b: ldc_w 2005997265
      // 95e: i2l
      // 95f: lxor
      // 960: l2i
      // 961: iadd
      // 962: ldc_w 1341276317
      // 965: i2l
      // 966: ldc_w -982984473
      // 969: i2l
      // 96a: lxor
      // 96b: l2i
      // 96c: invokestatic java/lang/Math.max (II)I
      // 96f: ldc_w 1416357588
      // 972: i2l
      // 973: ldc_w -790430618
      // 976: i2l
      // 977: lxor
      // 978: l2i
      // 979: iadd
      // 97a: istore 12
      // 97c: goto 3e8
      // 97f: ldc_w -1843235355
      // 982: istore 12
      // 984: iload 12
      // 986: ldc_w 38972495
      // 989: i2l
      // 98a: ldc_w 1459280131
      // 98d: i2l
      // 98e: lxor
      // 98f: l2i
      // 990: invokestatic com/nnpg/aliceclient/access/b/ad.dc (II)I
      // 993: istore 12
      // 995: goto 3b4
      // 998: ldc_w -2129362543
      // 99b: i2l
      // 99c: ldc_w 264565443
      // 99f: i2l
      // 9a0: lxor
      // 9a1: l2i
      // 9a2: istore 12
      // 9a4: iload 12
      // 9a6: ldc_w 1928186462
      // 9a9: i2l
      // 9aa: ldc_w 1825667329
      // 9ad: i2l
      // 9ae: lxor
      // 9af: l2i
      // 9b0: invokestatic com/nnpg/aliceclient/access/b/ad.dd (II)I
      // 9b3: istore 12
      // 9b5: goto 3b4
      // 9b8: ldc2_w -2052506571
      // 9bb: l2i
      // 9bc: ldc_w 1876175943
      // 9bf: ixor
      // 9c0: istore 12
      // 9c2: iload 12
      // 9c4: ldc2_w -215567585
      // 9c7: l2i
      // 9c8: ldc_w 1006509707
      // 9cb: ixor
      // 9cc: invokestatic com/nnpg/aliceclient/access/b/ad.de (II)I
      // 9cf: istore 12
      // 9d1: goto 3e8
      // 9d4: ldc2_w 1972860377
      // 9d7: l2i
      // 9d8: ldc_w -1612028501
      // 9db: ixor
      // 9dc: ldc_w 1662817206
      // 9df: i2l
      // 9e0: ldc_w 1157186704
      // 9e3: i2l
      // 9e4: lxor
      // 9e5: l2i
      // 9e6: iadd
      // 9e7: ldc_w -584849126
      // 9ea: i2l
      // 9eb: ldc_w 1471770976
      // 9ee: i2l
      // 9ef: lxor
      // 9f0: l2i
      // 9f1: invokestatic java/lang/Math.max (II)I
      // 9f4: ldc_w -143228327
      // 9f7: i2l
      // 9f8: ldc_w 1946130667
      // 9fb: i2l
      // 9fc: lxor
      // 9fd: l2i
      // 9fe: iadd
      // 9ff: istore 12
      // a01: goto 3e8
      // a04: ldc_w -771264545
      // a07: i2l
      // a08: ldc_w 683400580
      // a0b: i2l
      // a0c: lxor
      // a0d: l2i
      // a0e: istore 12
      // a10: iload 12
      // a12: ldc_w -1750625597
      // a15: i2l
      // a16: ldc_w -795293274
      // a19: i2l
      // a1a: lxor
      // a1b: l2i
      // a1c: invokestatic com/nnpg/aliceclient/access/b/ad.df (II)I
      // a1f: istore 12
      // a21: goto 3b4
      // a24: ldc_w -821012332
      // a27: i2l
      // a28: ldc_w -560356358
      // a2b: i2l
      // a2c: lxor
      // a2d: l2i
      // a2e: ldc2_w 1370184021
      // a31: l2i
      // a32: ldc_w 1370184030
      // a35: ixor
      // a36: idiv
      // a37: ldc2_w -924396643
      // a3a: l2i
      // a3b: ldc_w -915735684
      // a3e: ixor
      // a3f: invokestatic java/lang/Math.max (II)I
      // a42: ldc2_w 577550417
      // a45: l2i
      // a46: ldc_w 1550431487
      // a49: ixor
      // a4a: isub
      // a4b: istore 12
      // a4d: goto 3b4
      // a50: ldc2_w 1679896500
      // a53: l2i
      // a54: ldc_w -1040489404
      // a57: ixor
      // a58: ldc_w 1722071411
      // a5b: imul
      // a5c: ldc2_w 1728616731
      // a5f: l2i
      // a60: ldc_w -2056999833
      // a63: ixor
      // a64: isub
      // a65: istore 12
      // a67: goto 400
      // a6a: ldc_w 1766435141
      // a6d: i2l
      // a6e: ldc_w -862723403
      // a71: i2l
      // a72: lxor
      // a73: l2i
      // a74: istore 12
      // a76: iload 12
      // a78: ldc_w -2140207645
      // a7b: i2l
      // a7c: ldc_w 250765759
      // a7f: i2l
      // a80: lxor
      // a81: l2i
      // a82: invokestatic com/nnpg/aliceclient/access/b/ad.dg (II)I
      // a85: istore 12
      // a87: goto 400
      // a8a: ldc_w 231153793
      // a8d: i2l
      // a8e: ldc_w -1711613794
      // a91: i2l
      // a92: lxor
      // a93: l2i
      // a94: istore 12
      // a96: iload 12
      // a98: ldc2_w 236325436
      // a9b: l2i
      // a9c: ldc_w 1478871257
      // a9f: ixor
      // aa0: invokestatic com/nnpg/aliceclient/access/b/ad.dh (II)I
      // aa3: istore 12
      // aa5: goto 338
      // aa8: ldc_w -1441978595
      // aab: i2l
      // aac: ldc_w 911107926
      // aaf: i2l
      // ab0: lxor
      // ab1: l2i
      // ab2: istore 12
      // ab4: iload 12
      // ab6: ldc_w -199371174
      // ab9: invokestatic com/nnpg/aliceclient/access/b/ad.di (II)I
      // abc: istore 12
      // abe: goto 3b4
      // ac1: ldc2_w 56239616
      // ac4: l2i
      // ac5: ldc_w 797337119
      // ac8: ixor
      // ac9: istore 12
      // acb: iload 12
      // acd: ldc_w 1510967865
      // ad0: i2l
      // ad1: ldc_w -1765269344
      // ad4: i2l
      // ad5: lxor
      // ad6: l2i
      // ad7: invokestatic com/nnpg/aliceclient/access/b/ad.dj (II)I
      // ada: istore 12
      // adc: goto 3b4
      // adf: ldc_w -1234316126
      // ae2: i2l
      // ae3: ldc_w -1579726333
      // ae6: i2l
      // ae7: lxor
      // ae8: l2i
      // ae9: ldc_w -819972363
      // aec: i2l
      // aed: ldc_w 1033098815
      // af0: i2l
      // af1: lxor
      // af2: l2i
      // af3: iadd
      // af4: ldc_w -390790742
      // af7: i2l
      // af8: ldc_w -745377619
      // afb: i2l
      // afc: lxor
      // afd: l2i
      // afe: iadd
      // aff: istore 12
      // b01: goto 418
      // b04: ldc_w 398106273
      // b07: ldc_w -1124214519
      // b0a: i2l
      // b0b: ldc_w 1313749443
      // b0e: i2l
      // b0f: lxor
      // b10: l2i
      // b11: iadd
      // b12: ldc_w -1647864817
      // b15: i2l
      // b16: ldc_w -1495210744
      // b19: i2l
      // b1a: lxor
      // b1b: l2i
      // b1c: iadd
      // b1d: istore 12
      // b1f: goto 418
      // b22: ldc2_w -1971282939
      // b25: l2i
      // b26: ldc_w -11083616
      // b29: ixor
      // b2a: ldc_w -1839449471
      // b2d: i2l
      // b2e: ldc_w 1041988931
      // b31: i2l
      // b32: lxor
      // b33: l2i
      // b34: iadd
      // b35: ldc2_w -1129106384
      // b38: l2i
      // b39: ldc_w -1968490
      // b3c: ixor
      // b3d: iadd
      // b3e: ldc_w 914128869
      // b41: imul
      // b42: ldc_w 734171444
      // b45: i2l
      // b46: ldc_w 1655285306
      // b49: i2l
      // b4a: lxor
      // b4b: l2i
      // b4c: isub
      // b4d: istore 12
      // b4f: goto 338
      // b52: ldc2_w 801644911
      // b55: l2i
      // b56: ldc_w 740123613
      // b59: ixor
      // b5a: istore 12
      // b5c: iload 12
      // b5e: ldc2_w 2070022283
      // b61: l2i
      // b62: ldc_w -1446467884
      // b65: ixor
      // b66: invokestatic com/nnpg/aliceclient/access/b/ad.dk (II)I
      // b69: istore 12
      // b6b: goto 338
      // b6e: ldc2_w -1633173665
      // b71: l2i
      // b72: ldc_w 1852800113
      // b75: ixor
      // b76: istore 12
      // b78: iload 12
      // b7a: ldc2_w -1300403612
      // b7d: l2i
      // b7e: ldc_w 493236006
      // b81: ixor
      // b82: invokestatic com/nnpg/aliceclient/access/b/ad.dl (II)I
      // b85: istore 12
      // b87: goto 430
      // b8a: ldc_w -787909600
      // b8d: i2l
      // b8e: ldc_w 719256689
      // b91: i2l
      // b92: lxor
      // b93: l2i
      // b94: istore 12
      // b96: iload 12
      // b98: ldc_w 1589587027
      // b9b: invokestatic com/nnpg/aliceclient/access/b/ad.dm (II)I
      // b9e: istore 12
      // ba0: goto 448
      // ba3: ldc_w 581916739
      // ba6: i2l
      // ba7: ldc_w 1363177749
      // baa: i2l
      // bab: lxor
      // bac: l2i
      // bad: istore 12
      // baf: iload 12
      // bb1: ldc_w -1334440931
      // bb4: i2l
      // bb5: ldc_w -1374969531
      // bb8: i2l
      // bb9: lxor
      // bba: l2i
      // bbb: invokestatic com/nnpg/aliceclient/access/b/ad.dn (II)I
      // bbe: istore 12
      // bc0: goto 478
      // bc3: ldc2_w 1469064358
      // bc6: l2i
      // bc7: ldc_w 30875890
      // bca: ixor
      // bcb: ldc2_w 198495954
      // bce: l2i
      // bcf: ldc_w 1705178767
      // bd2: ixor
      // bd3: iadd
      // bd4: ldc_w -1118272254
      // bd7: ixor
      // bd8: ldc2_w -1077441847
      // bdb: l2i
      // bdc: ldc_w 2021950366
      // bdf: ixor
      // be0: ixor
      // be1: istore 12
      // be3: goto 460
      // try (264 -> 312): 1389 null
      // try (323 -> 352): 1389 null
      // try (363 -> 365): 1389 null
   }

   private boolean l(BlockPos var1, List<BlockPos> var2) {
      int var18 = 34883740 / (13) / (5) - 1745167028
         ^ -1743912332;

      while (true) {
         int var10000;
         switch (var18) {
            case 856022:
               throw null;
            case 856023:
               if (this.B > 0) {
                  var18 = (1441592704) - (502175962) ^ 938693500;
               } else {
                  var18 = (1218660675 * -980833407 ^ 903799525)
                     + 659267064
                     + -1829427013;
               }
               continue;
            case 856024:
            default:
               if (this.A != null) {
                  var18 = 2032138399;
                  var18 = ad.cz(var18, 1227711574);
               } else {
                  var18 = 1218660675;
                  var18 = ad.cy(var18, 227276748);
               }
               continue;
            case 856025:
               var10000 = 0;
               var18 = (-469995041 ^ -336165163 ^ -301606044) / (4)
                  + (1881051903);
               break;
            case 856026:
               var10000 = 1;
               var18 = (-469995041 ^ -336165163 ^ -301606044) / (4)
                  + 1881051903;
               break;
            case 856027:
               if (this.K.c()) {
                  var18 = Math.max(
                        (-1744430410 - -348614813) * (-2036890377), 1379328650
                     )
                     - 1443899710;
               } else {
                  var18 = (1218660675 * -980833407 ^ 903799525)
                     + (659267064)
                     + -1829427013;
               }
               continue;
         }

         int var3;

         var18 = switch (var18) {
            default -> {
               var3 = var10000;
               if (this.K.d()) {
                  yield 1344561454 - -926871951 ^ 307979142;
               } else {
                  yield (Math.max(-779984427, -394246314) + 125602400)
                        * -491121725
                     ^ 240651930;
               }
            }
            case 1772248604 -> throw null;
         };

         label185:
         while (true) {
            switch (var18) {
               case -1791479496:
                  var10000 = 0;
                  var18 = -520220377;
                  var18 = ad.cD(var18, 431756403);
                  break label185;
               case -1791479495:
                  var10000 = 1;
                  var18 = Math.max(
                        Math.max(
                           351559807 - (-1725529302), -265185755
                        ),
                        1507569522
                     )
                     - (442255605);
                  break label185;
               case -1791479494:
                  tj.u(127, 14186, 16, 100, false);
                  ny.j(
                     (boolean)(0),
                     (boolean)(0),
                     (boolean)((int)-745711102L ^ true),
                     8,
                     2,
                     0,
                     Double.longBitsToDouble(Long.parseUnsignedLong("bjqv7n4u7rf1u", 32) ^ -454045829641159618L),
                     (boolean)((int)975699653L ^ true),
                     (boolean)(0),
                     Float.intBitsToFloat(1073741824)
                  );
               case -1791479497:
                  if (this.K.e() > 0) {
                     var18 = -1399061686;
                     var18 = ad.cC(var18, 1750038199);
                  } else {
                     var18 = (Math.max(-779984427, -394246314) + (125602400))
                           * (-491121725)
                        ^ 240651930;
                  }
                  break;
               case -1791479493:
               default:
                  if (this.K.f() != null) {
                     var18 = 1290818491;
                     var18 = ad.cB(var18, 298371526);
                  } else {
                     var18 = -779984427;
                     var18 = ad.cA(var18, 495481026);
                  }
            }
         }

         while (true) {
            switch (var18) {
               case 1634833503:
                  FluidWork.Step.values();
                  iQ.f(
                     (boolean)((int)-1662428158L ^ true),
                     2,
                     (boolean)((int)2107409697L ^ true),
                     1,
                     1
                  );
                  var18 = 524848425;
                  var18 = ad.cx(var18, 1779172100);
                  break;
               case 1634833504:
               default:
                  int var4 = var10000;
                  long var5 = N(var1);
                  long var7 = M(var1.getX(), var1.getY() + 1, var1.getZ());
                  int var9 = 0;
                  this.N = new int[var2.size()];
                  this.O = new int[var2.size()];
                  this.P = new int[var2.size()];
                  this.Q = new iY();
                  Iterator var10 = var2.iterator();
                  var18 = 1588080462;
                  var18 = ad.cE(var18, -1004262687);

                  label176:
                  while (true) {
                     switch (var18) {
                        case 14197804:
                           if (var9 > 0) {
                              var18 = (-345564933) * (-851835535) + 1828435555;
                           } else {
                              var18 = Math.max(-1183644033 + 699029307, -16849729)
                                 + (31047536);
                           }
                           continue;
                        case 14197805:
                        default:
                           if (var10.hasNext()) {
                              var18 = -2053309727;
                              var18 = ad.cF(var18, 1190315962);
                           } else {
                              var18 = -1100214880 * (-1192049699) + (553887608)
                                 ^ -1288376664;
                           }
                           continue;
                        case 14197806:
                           var10000 = 1;
                           var18 = Math.max(-1676956992 + -1198737520, 665215278)
                                 / (6)
                              - 313770730;
                           break;
                        case 14197807:
                           var10000 = 0;
                           var18 = Math.max(
                                    -1676956992 + -1198737520,
                                    665215278
                                 )
                                 / (6)
                              - 313770730;
                           break;
                        case 14197808:
                           if (var9 < this.N.length) {
                              var18 = 1375560770
                                 - -1426670875
                                 + (1506933462);
                           } else {
                              var18 = 1432796083 + -1623766089 - (-205167810);
                           }
                           continue;
                        case 14197809:
                           bB.m(
                              8910,
                              1,
                              (boolean)((int)207202492L ^ true),
                              (boolean)(1),
                              (boolean)(0),
                              (boolean)(1)
                           );
                           return (boolean)((int)400156823L ^ true);
                        case 14197810:
                           BlockPos var11 = (BlockPos)var10.next();
                           if (var11 == null) {
                              var18 = ((527228440) + -272304758) / 8
                                 + -956753516;
                           } else {
                              var18 = -885520144;
                              var18 = ad.cG(var18, 246874941);
                           }

                           int var12;
                           int var13;
                           int var14;
                           long var15;
                           switch (var18) {
                              case -924888058:
                                 var12 = var11.getX();
                                 var13 = var11.getY();
                                 var14 = var11.getZ();
                                 var15 = M(var12, var13, var14);
                                 if (var4 == 0) {
                                    var18 = 1008499390;
                                    var18 = ad.cI(var18, 1813007973);
                                 } else {
                                    var18 = 234657094;
                                    var18 = ad.cH(var18, -862009366);
                                 }
                                 break;
                              case -924888057:
                                 ly.I(
                                    0,
                                    -9093,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("due5ptv8jf1dr", 32) ^ 6978532062268982715L)
                                 );
                                 NoPushBridge.isEnabled();
                              case -924888056:
                              default:
                                 var18 = 1588080462 * (1558242297) + 1628469071;
                                 continue;
                           }

                           label171:
                           while (true) {
                              switch (var18) {
                                 case -1397154254:
                                    var10000 = 0;
                                    var18 = Math.max(
                                          (2085834091 + 1821419759) * (-324156747),
                                          -45326397
                                       )
                                       ^ 1575672080;
                                    break label171;
                                 case -1397154253:
                                    var10000 = 1;
                                    var18 = Math.max(
                                          ((2085834091) + (1821419759)) * (-324156747),
                                          -45326397
                                       )
                                       ^ 1575672080;
                                    break label171;
                                 case -1397154252:
                                    if (var3 != 0) {
                                       var18 = -1927157241 ^ -1989551273 ^ -1460588693;
                                    } else {
                                       var18 = 62849019;
                                       var18 = ad.cM(var18, 723038570);
                                    }
                                    break;
                                 case -1397154251:
                                    if (var3 != 0) {
                                       var18 = -1645474979;
                                       var18 = ad.cK(var18, 2011772380);
                                    } else {
                                       var18 = 398601202 * 1401711121 + 951905771 ^ 496308937;
                                    }
                                    break;
                                 case -1397154250:
                                    oX.f(
                                       14,
                                       1,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("32206bnja34pe", 32) ^ -8149256525355838674L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5idaf7uvik860", 32) ^ 1806312060761022656L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8jfa18o5eh9pt", 32) ^ -3898919608309471427L),
                                       2
                                    );
                                    var18 = -1659240838 ^ 1298817436 ^ -1687744764;
                                    break;
                                 case -1397154249:
                                    var18 = 234657094 ^ 1900240166 ^ -804858285;
                                    break;
                                 case -1397154248:
                                    if (this.H(var12, var13 + 1, var14)) {
                                       var18 = -511433077;
                                       var18 = ad.cN(var18, 1630362274);
                                    } else {
                                       var18 = Math.max(
                                             (744198634 + -1527944169 ^ 569726619)
                                                + 1824429914,
                                             -1510167016
                                          )
                                          ^ -238739002;
                                    }
                                    break;
                                 case -1397154247:
                                    if (var15 != var7) {
                                       var18 = 398601202;
                                       var18 = ad.cL(var18, 205036670);
                                    } else {
                                       var18 = 234657094 ^ 1900240166 ^ -804858285;
                                    }
                                    break;
                                 case -1397154246:
                                 default:
                                    if (var15 != var5) {
                                       var18 = 1569327892;
                                       var18 = ad.cJ(var18, -1489294777);
                                    } else {
                                       var18 = 234657094 ^ 1900240166 ^ -804858285;
                                    }
                                    break;
                                 case -1397154245:
                                    if (this.H(var12, var13, var14)) {
                                       var18 = Math.max(-1939629962, 395009036) + -1835682567
                                          ^ 110628669;
                                    } else {
                                       var18 = Math.max(
                                             (744198634 + (-1527944169) ^ 569726619)
                                                + 1824429914,
                                             -1510167016
                                          )
                                          ^ -238739002;
                                    }
                                    break;
                                 case -1397154244:
                                    if (this.J(var12, var13, var14)) {
                                       var18 = 234657094;
                                       var18 = ad.cO(var18, -1000013033);
                                    } else {
                                       var18 = Math.max(
                                             ((744198634) + (-1527944169) ^ 569726619)
                                                + (1824429914),
                                             -1510167016
                                          )
                                          ^ -238739002;
                                    }
                              }
                           }

                           switch (var18) {
                              case -1599699246:
                                 rb.k(255, Float.intBitsToFloat(0), -5);
                                 return (boolean)(1);
                              case -1599699245:
                           }

                           int var17 = var10000;
                           if (var17 == 0) {
                              var18 = 1588080462;
                              var18 = ad.cP(var18, 1215248734);
                              continue;
                           }

                           var18 = 2093760050 * (-1745109541) ^ 225510198;

                           while (true) {
                              switch (var18) {
                                 case 148577774:
                                    var18 = 1588080462 * (1558242297) + 1628469071;
                                    continue label176;
                                 case 148577775:
                                    mD.p(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1kuvf3t945vdn", 32) ^ 1908381784924683703L),
                                       0.0,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ccamauj2sroj4", 32) ^ -8758433697666047388L)
                                    );
                                    return (boolean)(0);
                                 case 148577776:
                                 default:
                                    if (!this.Q.d(var15)) {
                                       var18 = 211273627 - (-1608314344) ^ 1689233517;
                                    } else {
                                       var18 = -209330898;
                                       var18 = ad.cQ(var18, -2123037092);
                                    }
                                    break;
                                 case 148577777:
                                    this.N[var9] = var12;
                                    this.O[var9] = var13;
                                    this.P[var9] = var14;
                                    var9++;
                                    var18 = (1588080462) * 1558242297 + 1628469071;
                                    continue label176;
                              }
                           }
                        case 14197811:
                           this.N = Arrays.copyOf(this.N, var9);
                           this.O = Arrays.copyOf(this.O, var9);
                           this.P = Arrays.copyOf(this.P, var9);
                           var18 = 1432796083 + -1623766089 - -205167810;
                           continue;
                     }

                     while (true) {
                        switch (var18) {
                           case -77225267:
                              nv.a(
                                 Float.intBitsToFloat(-1090519040),
                                 Float.intBitsToFloat(1092616192),
                                 Float.intBitsToFloat(1073741824),
                                 Float.intBitsToFloat(1056964608)
                              );
                              var18 = Math.max(-1591592207, 1520108539) + (-1027685140);
                              break;
                           case -77225266:
                           default:
                              return (boolean)var10000;
                        }
                     }
                  }
            }
         }
      }
   }

   private co m(BlockPos var1) {
      int var10 = Math.max((-1325540966) - (-251631831), 1330380394)
            / (7)
            * (1467682027)
         + -107652683;
      pl var2;
      int var4;
      switch (var10) {
         case 2110811254:
            ly.v(-1, Float.intBitsToFloat(1120403456));
         case 2110811255:
         default:
            var2 = this.M;
            int var3 = var2.b(N(var1), var1.getX(), var1.getY(), var1.getZ());
            this.L.i(var1.getX(), var1.getY(), var1.getZ(), var3);
            var2.h[var3] = Double.longBitsToDouble(Long.parseUnsignedLong("biq7t4klqo351", 32) ^ -5086537443026662239L);
            var2.i[var3] = this.n(var1.getX(), var1.getY(), var1.getZ()) * this.S;
            var2.e(var3);
            var4 = 0;
            if (this.K.h() > (Long.parseUnsignedLong("crn1bq7qkvp8s", 32) ^ -3612964620294167268L)) {
               var10 = 447198392;
               var10 = ad.az(var10, 1108904854);
            } else {
               var10 = 702793170 * (1673045371) / (2)
                  + 974010169;
            }
      }

      int var10000;
      label109:
      while (true) {
         switch (var10) {
            case 1677617706:
            default:
               var10000 = 1;
               var10 = -97451150;
               var10 = ad.aA(var10, 436956557);
               break label109;
            case 1677617707:
               as.H((boolean)((int)-1931187123L ^ true), (boolean)(0), (boolean)((int)1295755651L ^ true));
               sC.B();
               var10 = 2128154844;
               var10 = ad.ay(var10, -869880332);
               break;
            case 1677617708:
               var10000 = 0;
               var10 = -97451150;
               var10 = ad.aB(var10, 2069744654);
               break label109;
         }
      }

      switch (var10) {
         case -792429250:
            sC.B();
            return null;
         case -792429249:
         default:
            int var5 = var10000;
            if (var5 != 0) {
               var10 = 1916364760;
               var10 = ad.aC(var10, -1706530374);
            } else {
               var10 = (1784110931) / (5) / 6 ^ -1273917973;
            }

            long var37;
            switch (var10) {
               case -1214578697:
                  var37 = Long.parseUnsignedLong("63vld83nhu6mc", 32) ^ 7061271760164821708L;
                  var10 = 2061675996;
                  var10 = ad.aD(var10, 578346849);
                  break;
               case -1214578696:
                  throw null;
               case -1214578695:
               default:
                  var37 = System.nanoTime();
                  var10 = Math.max(2061675996, -2030539441) ^ -1200422347;
            }

            switch (var10) {
               case -1030639640:
                  iO.o(Float.intBitsToFloat(1073741824), Float.intBitsToFloat(0));
                  hP.a(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1073741824));
                  return null;
               case -1030639639:
               default:
                  long var6 = var37;
                  int var8 = this.K.g();
                  var10 = 1423581338;
                  var10 = ad.aE(var10, -647726084);

                  while (true) {
                     switch (var10) {
                        case -819445118:
                           if (this.J) {
                              var10 = 1526648839;
                              var10 = ad.aI(var10, -1074308209);
                           } else {
                              var10 = -167559768 / (7) + (-795508006);
                           }
                           break;
                        case -819445117:
                           co var38 = new co;
                           List var10002 = List.of();
                           double var10003 = Double.longBitsToDouble(Long.parseUnsignedLong("45gb0samoj3b8", 32) ^ 4810232403698748776L);
                           int var10004 = 0;
                           if (var2.t == 0) {
                              var10 = (
                                       Math.max(-1295540173 + 497966938, -1865135540)
                                          + (664634341)
                                    )
                                    * (-321744151)
                                 ^ -986787341;
                           } else {
                              var10 = -1185271790;
                              var10 = ad.aN(var10, 245769037);
                           }

                           cW var10006;
                           switch (var10) {
                              case 320042801:
                              default:
                                 var10006 = cW.b;
                                 var10 = -1302006234;
                                 var10 = ad.aO(var10, 1663911495);
                                 break;
                              case 320042802:
                                 var10006 = cW.c;
                                 var10 = -1302006234;
                                 var10 = ad.aP(var10, 523481278);
                                 break;
                              case 320042803:
                                 throw null;
                           }

                           switch (var10) {
                              case -2091631996:
                              default:
                                 var38./* $VF: Unable to resugar constructor */<init>(var10002, var10003, (boolean)var10004, var4, var10006);
                                 return var38;
                              case -2091631995:
                                 vS.v(-1);
                                 bX.e(Long.parseUnsignedLong("5eogtthtfafb0", 32) ^ 6296628130529754464L, Long.parseUnsignedLong("6h4sihg9ei77f", 32) ^ 7535527731831316231L);
                                 return null;
                           }
                        case -819445116:
                           if (System.nanoTime() - var6 > this.K.h()) {
                              var10 = 216550158;
                              var10 = ad.aK(var10, -422231770);
                           } else {
                              var10 = -1111652598 * (731964359) ^ 1853461581;
                           }
                           break;
                        case -819445115:
                           if (var5 != 0) {
                              var10 = 159342734;
                              var10 = ad.aJ(var10, 224929855);
                           } else {
                              var10 = -1111652598 * 731964359 ^ 1853461581;
                           }
                           break;
                        case -819445114:
                           if (var4 < var8) {
                              var10 = (537898517) / 9 + -879211609;
                           } else {
                              var10 = -352769452;
                              var10 = ad.aG(var10, 997515430);
                           }
                           break;
                        case -819445113:
                           return new co(
                              List.of(),
                              Double.longBitsToDouble(Long.parseUnsignedLong("4mmoeffhgjeab", 32) ^ 5429949700978096459L),
                              (boolean)(0),
                              var4,
                              cW.e
                           );
                        case -819445112:
                           kF.k(8, 0, 0);
                           return null;
                        case -819445111:
                        default:
                           if (var2.t > 0) {
                              var10 = -179951770;
                              var10 = ad.aF(var10, 1990730253);
                           } else {
                              var10 = -352769452
                                    + (1938679494)
                                    - (-1623727409)
                                    - (-363153145)
                                    + 1365047434
                                 ^ -377934003;
                           }
                           break;
                        case -819445110:
                           return new co(
                              List.of(),
                              Double.longBitsToDouble(Long.parseUnsignedLong("diccrll2dral6", 32) ^ -2796282725133342042L),
                              (boolean)(0),
                              var4,
                              cW.d
                           );
                        case -819445109:
                           int var9 = var2.f();
                           var4++;
                           if (this.Q.c(var2.d[var9])) {
                              var10 = Math.max(Math.max(331886800, 1259849808), 1249092624)
                                 - (622580428)
                                 - (1376725952);
                           } else {
                              var10 = -682735759;
                              var10 = ad.aL(var10, 907061879);
                           }

                           switch (var10) {
                              case -739456572:
                              default:
                                 return new co(this.o(var9), var2.h[var9], (boolean)((int)-501609615L ^ true), var4);
                              case -739456571:
                                 this.p(var9);
                                 var10 = 1423581338;
                                 var10 = ad.aM(var10, 999227408);
                                 continue;
                              case -739456570:
                                 mK.d(Double.longBitsToDouble(Long.parseUnsignedLong("49j5gp795sim", 32) ^ -4767511528006815146L));
                                 dq.d(-1, 5);
                                 return null;
                           }
                        case -819445108:
                           if ((var4 & 63) == 0) {
                              var10 = (546651702)
                                 - 812524803
                                 + (-470871486)
                                 + 1457131565
                                 + -1539832096;
                           } else {
                              var10 = -1111652598;
                              var10 = ad.aH(var10, -2104674248);
                           }
                     }
                  }
            }
      }
   }

   private double n(int var1, int var2, int var3) {
      int var14 = (914517608) / 8 + -1611862332;
      switch (var14) {
         case -1497547631:
         default:
            double var4 = Double.longBitsToDouble(Long.parseUnsignedLong("29qdir3ukenm2", 32) ^ 6559014737256423741L);
            int var6 = 0;
            var14 = -1716712541;
            var14 = ad.aQ(var14, -1861891075);

            label63:
            while (true) {
               switch (var14) {
                  case 470251956:
                     return var4;
                  case 470251957:
                  default:
                     if (var6 < this.N.length) {
                        var14 = ((2048330270) * (26768897) - -917824715)
                              * 598260875
                              / (7)
                           ^ 321309971;
                     } else {
                        var14 = (1757837365) / 13
                              + 1164400114
                              + (-581381258)
                           ^ 919081998;
                     }
                     break;
                  case 470251958:
                     int var7 = Math.abs(var1 - this.N[var6]);
                     int var8 = Math.abs(var3 - this.P[var6]);
                     double var9 = Math.max(var7, var8)
                        + (e - Double.longBitsToDouble(Long.parseUnsignedLong("6u1q45i620vb4", 32) ^ 5834206800401956196L)) * Math.min(var7, var8);
                     int var11 = this.O[var6] - var2;
                     if (var11 > 0) {
                        var14 = 954663438;
                        var14 = ad.aR(var14, -455797523);
                     } else {
                        var14 = -192484029 * 1815540683 / 10
                           + 1646377954
                           + -845788101;
                     }

                     double var10000;
                     switch (var14) {
                        case 925309701:
                           com.nnpg.aliceclient.access.b.U.e(
                              2, 539, 10, 0, 4
                           );
                           tj.g(100, 2);
                        case 925309702:
                           var10000 = Math.max(var9, -var11 * Double.longBitsToDouble(Long.parseUnsignedLong("2bs2042609dhb", 32) ^ 1874018308917637041L));
                           var14 = ((-1561574839) - 2094402431 ^ -1940225488)
                              + -1855245243;
                           break;
                        case 925309703:
                        default:
                           var10000 = Math.max(var9, var11) + Double.longBitsToDouble(Long.parseUnsignedLong("5m4rfphe9m32q", 32) ^ 7268912050735693678L) * var11;
                           var14 = ((-1561574839) - (2094402431) ^ -1940225488)
                              + (-1855245243);
                     }

                     double var12;
                     switch (var14) {
                        case 1001908542:
                           kE.values();
                           gT.l(
                              Double.longBitsToDouble(Long.parseUnsignedLong("bskamv1celdh1", 32) ^ -9105901346922777055L),
                              100.0,
                              15,
                              2,
                              100,
                              -4365
                           );
                           return Double.longBitsToDouble(Long.parseUnsignedLong("20tu14muomeve", 32) ^ 6941103818546035694L);
                        case 1001908543:
                        default:
                           var12 = var10000;
                           if (var12 < var4) {
                              var14 = -786078238;
                              var14 = ad.aT(var14, 712727026);
                           } else {
                              var14 = -1041667788;
                              var14 = ad.aS(var14, 1919773680);
                           }
                     }

                     while (true) {
                        switch (var14) {
                           case -1709600833:
                              var6++;
                              var14 = -1716712541;
                              var14 = ad.aU(var14, -619819878);
                              continue label63;
                           case -1709600832:
                           default:
                              var4 = var12;
                              var14 = (
                                       Math.max((-1041667788) - (1938787924), 1245899903)
                                          ^ -599251814
                                    )
                                    * (1353491509)
                                 + (-1151223683);
                              continue;
                           case -1709600831:
                        }

                        py.o(0);
                        var14 = -690010100 * (599041805)
                           - -1934469639
                           - (1662721786);
                     }
                  case 470251959:
                     break label63;
               }
            }
         case -1497547630:
      }

      qk.x(Double.longBitsToDouble(Long.parseUnsignedLong("bemrlplunekp2", 32) ^ -647825870954212574L));
      HudDraw.insetJava(0, -1, 0);
      return Double.longBitsToDouble(Long.parseUnsignedLong("3a8nj9e8thd3f", 32) ^ 8440576157540725871L);
   }

   private List<sv> o(int var1) {
      int var10 = 1607540823;
      var10 = ad.bo(var10, -1948161655);

      while (true) {
         switch (var10) {
            case -500148886:
            default:
               pl var2 = this.M;
               int var3 = 0;
               int var4 = var1;
               var10 = 1102924750;
               var10 = ad.bf(var10, 836997892);

               while (true) {
                  switch (var10) {
                     case -2076703885:
                     default:
                        if (var2.k[var4] >= 0) {
                           var10 = -1936066840;
                           var10 = ad.bh(var10, -1461377494);
                        } else {
                           var10 = -569204187;
                           var10 = ad.bg(var10, 2108592539);
                        }
                        break;
                     case -2076703884:
                        var3++;
                        var4 = var2.k[var4];
                        var10 = Math.max(1102924750 + (56072632), -123912555)
                           + 815857200
                           + 168592157
                           + (74816672);
                        break;
                     case -2076703883:
                        sv[] var11 = new sv[var3];
                        int var5 = var1;
                        int var6 = var3 - (1);
                        var10 = 1751621200;
                        var10 = ad.bi(var10, 1480098350);

                        label49:
                        while (true) {
                           int var7;
                           sv var10002;
                           BlockPos var10004;
                           BlockPos var10005;
                           b var10006;
                           double var10007;
                           BlockPos var10008;
                           label43:
                           switch (var10) {
                              case -688117204:
                                 var7 = var2.k[var5];
                                 long var8 = var2.m[var5];
                                 var10002 = new sv;
                                 var10004 = var2.a(var7);
                                 var10005 = var2.a(var5);
                                 var10006 = c[var2.l[var5]];
                                 var10007 = var2.h[var5] - var2.h[var7];
                                 if (var8 == (Long.parseUnsignedLong("39fq5l25ubdm6", 32) ^ -5422538836126878010L)) {
                                    var10 = 611365244;
                                    var10 = ad.bk(var10, 461404495);
                                 } else {
                                    var10 = (
                                             (Math.max(-205624142, 189963864) ^ 470866989)
                                                + 718114386
                                          )
                                          / 15
                                       + (-1021589741);
                                 }

                                 switch (var10) {
                                    case -947700894:
                                    default:
                                       var10008 = null;
                                       var10 = -1135417174;
                                       var10 = ad.bl(var10, 2081943946);
                                       break label43;
                                    case -947700893:
                                       return null;
                                    case -947700892:
                                       var10008 = O(var8);
                                       var10 = -1135417174;
                                       var10 = ad.bm(var10, 1567557897);
                                       break label43;
                                 }
                              case -688117203:
                                 return new ArrayList<>(Arrays.asList(var11));
                              case -688117202:
                                 aq.d(2, (boolean)(0));
                              case -688117205:
                              default:
                                 if (var6 >= 0) {
                                    var10 = -1295116194;
                                    var10 = ad.bj(var10, -1427786130);
                                 } else {
                                    var10 = Math.max(-1008793597, -1386767152) - -1287102737
                                       ^ -966098119;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var10) {
                                 case -857969104:
                                    lG.a();
                                    var10 = -453197429;
                                    var10 = ad.be(var10, -653874880);
                                    break;
                                 case -857969103:
                                 default:
                                    var10002./* $VF: Unable to resugar constructor */<init>(var10004, var10005, var10006, var10007, var10008);
                                    var11[var6] = var10002;
                                    var5 = var7;
                                    var6--;
                                    var10 = 1751621200;
                                    var10 = ad.bn(var10, 2142629460);
                                    continue label49;
                              }
                           }
                        }
                     case -2076703882:
                        ei.c(Double.longBitsToDouble(Long.parseUnsignedLong("5vocg4dhq7gho", 32) ^ 2299527566419280440L));
                        pq.C(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7got5mf25bpcd", 32) ^ -4070227446701103731L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b5llnu2f7oei2", 32) ^ 947647015687043650L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cral13okju5q6", 32) ^ -8246476716755708090L)
                        );
                        var10 = (
                              (1467182956 + (-1766919425)) / (12)
                                 ^ 2126460828
                                 ^ -583891503
                           )
                           - (851391798);
                  }
               }
            case -500148885:
               gQ.g();
               var10 = 1876357798 / 2
                     - (-96431912)
                     - -1360539031
                  ^ 2080189455;
         }
      }
   }

   private void p(int var1) {
      int var14 = (980833146) / (8) - (1774573280);

      while (true) {
         switch (var14) {
            case -1651969137:
            default:
               pl var2 = this.M;
               int var3 = var2.e[var1];
               int var4 = var2.f[var1];
               int var5 = var2.g[var1];
               if (var2.l[var1] == com.nnpg.aliceclient.access.b.b.g.ordinal()) {
                  var14 = 579793445 - (546066071) + 2046596268 - 1881300537;
               } else {
                  var14 = 2109239822;
                  var14 = ad.dP(var14, -76230511);
               }

               while (true) {
                  int var10000;
                  switch (var14) {
                     case 199023102:
                        var10000 = 0;
                        var14 = Math.max(Math.max(-1547853990, -2115736643), -285660414) - -1436830625;
                        break;
                     case 199023103:
                        var10000 = 1;
                        var14 = Math.max(Math.max(-1547853990, -2115736643), -285660414)
                           - -1436830625;
                        break;
                     case 199023104:
                        throw null;
                     case 199023105:
                     default:
                        if (var2.m[var1] == M(var3, var4 - 1, var5)) {
                           var14 = -1858472484 - (-1349609692) - -707885895;
                        } else {
                           var14 = (2109239822) + (689609139) - (-1695141437);
                        }
                        continue;
                  }

                  switch (var14) {
                     case 1151170211:
                     default:
                        int var6 = var10000;
                        int var7 = 0;
                        var14 = (1512548662 - -1861639754) * (-625489219)
                           ^ -232407305
                           ^ 41146416;

                        label323:
                        while (true) {
                           label293:
                           while (true) {
                              int var8;
                              switch (var14) {
                                 case 2042687290:
                                    if (this.H(var3, var4 + (2), var5)) {
                                       var14 = 1864841333;
                                       var14 = ad.er(var14, -1216740244);
                                    } else {
                                       var14 = -14983438;
                                       var14 = ad.eq(var14, -1836045647);
                                    }
                                    continue;
                                 case 2042687291:
                                    if (this.C > 0) {
                                       var14 = -735056782 / (4)
                                          + -2068515811;
                                    } else {
                                       var14 = -14983438;
                                       var14 = ad.ep(var14, -1148422391);
                                    }
                                    continue;
                                 case 2042687292:
                                    this.v(var1, var3, var4, var5, var3 + a[var7], var4, var5 + b[var7]);
                                    var7++;
                                    var14 = 1512548662;
                                    var14 = ad.dZ(var14, -631753205);
                                    continue;
                                 case 2042687293:
                                    if (this.H(var3, var4 + (3), var5)) {
                                       var14 = -377696996 - (-293187939) - -2127196356;
                                    } else {
                                       var14 = -14983438;
                                       var14 = ad.es(var14, -527248177);
                                    }
                                    continue;
                                 case 2042687294:
                                    return;
                                 case 2042687295:
                                    throw null;
                                 case 2042687296:
                                    var10000 = 0;
                                    var14 = (
                                          (1147373477 - (-1343839182)) / 7
                                                - -1544179675
                                             ^ -1373266882
                                       )
                                       - (159311577);
                                    break label293;
                                 case 2042687297:
                                    if (this.K.c()) {
                                       var14 = 1847298927;
                                       var14 = ad.dX(var14, 643208188);
                                    } else {
                                       var14 = (
                                                -889870759
                                                   - 635164258
                                                   + (-294021972)
                                             )
                                             * -1105731799
                                          ^ 1915417637;
                                    }
                                    continue;
                                 case 2042687298:
                                    this.q(var1, var3, var4, var5, (boolean)var7, (boolean)var6);
                                    var14 = 1364874257;
                                    var14 = ad.dY(var14, -88265801);
                                    continue;
                                 case 2042687299:
                                    var8 = 0;
                                    var14 = -617727458;
                                    var14 = ad.et(var14, 1837244859);
                                    break;
                                 case 2042687300:
                                    if (this.A != null) {
                                       var14 = -775110115;
                                       var14 = ad.dW(var14, -1379905976);
                                    } else {
                                       var14 = 1364874257;
                                       var14 = ad.dV(var14, -1293596599);
                                    }
                                    continue;
                                 case 2042687301:
                                    var10000 = 1;
                                    var14 = (
                                          (1147373477 - -1343839182) / 7 - -1544179675 ^ -1373266882
                                       )
                                       - 159311577;
                                    break label293;
                                 case 2042687302:
                                    if (var7 <= 1) {
                                       var14 = -1411095597 * -1572175429
                                          + (1923133737);
                                    } else {
                                       var14 = 189815299 + (-1656748853) ^ -783240826;
                                    }
                                    continue;
                                 case 2042687303:
                                 default:
                                    if (var7 < (4)) {
                                       var14 = Math.max(716068584 / (15), 1298786884)
                                             / (3)
                                          + (1609758331);
                                    } else {
                                       var14 = Math.max(
                                             59751791 * (-1512202589) + (-1045329006), -8518862
                                          )
                                          - -2051206167;
                                    }
                                    continue;
                                 case 2042687304:
                                    if (this.T != (Long.parseUnsignedLong("8105hid9f7ttp", 32) ^ 36224043328993209L)) {
                                       var14 = -318498224 / (7)
                                             - (2122343941)
                                          ^ 118078418;
                                    } else {
                                       var14 = -1603246258;
                                       var14 = ad.el(var14, 1615603014);
                                    }
                                    continue;
                                 case 2042687305:
                                    var7 = -1;
                                    var14 = 1121493998;
                                    var14 = ad.ea(var14, 1119897105);
                                    continue;
                                 case 2042687306:
                                    var8 = -1;
                                    var14 = (-1020032573 + 1508629899 + (-302538900)) / 13
                                       - 2137239065;
                                    break;
                                 case 2042687307:
                                    if (this.T != var2.d[var1]) {
                                       var14 = -1603246258;
                                       var14 = ad.em(var14, 1981278007);
                                    } else {
                                       var14 = (-343742909 - 471658878 ^ 1541171266) + (-452504903);
                                    }
                                    continue;
                              }

                              label265:
                              while (true) {
                                 int var9;
                                 int var10;
                                 switch (var14) {
                                    case -2122926895:
                                       var9 = a[var8];
                                       var10 = b[var8];
                                       if (this.K(var3 + var9, var4, var5 + var10)) {
                                          var14 = (
                                                Math.max(-1998600121 ^ 1453461924, -2116476456)
                                                   ^ 2006919890
                                                   ^ 878952069
                                             )
                                             + 889772080;
                                       } else {
                                          var14 = 270062849;
                                          var14 = ad.ew(var14, 62379305);
                                       }
                                       break;
                                    case -2122926894:
                                       if (!this.K(var3, var4, var5 + var8)) {
                                          var14 = (
                                                   485441364
                                                      ^ 80643367
                                                      ^ 1681333117
                                                      ^ -1858663153
                                                )
                                                / (12)
                                             ^ 2132528596;
                                       } else {
                                          var14 = -1720750131;
                                          var14 = ad.eh(var14, 762600768);
                                       }
                                       continue;
                                    case -2122926893:
                                       var14 = 2132511477;
                                       var14 = ad.ef(var14, -832677866);
                                       continue;
                                    case -2122926892:
                                       if (this.H(var3 + var7, var4, var5)) {
                                          var14 = Math.max(-1920869781, -861303848)
                                             + 939423964
                                             - -2093920290;
                                       } else {
                                          var14 = 2132511477;
                                          var14 = ad.ec(var14, -887657629);
                                       }
                                       continue;
                                    case -2122926891:
                                       var14 = 2132511477 * (-1675405319) ^ -923476080;
                                       continue;
                                    case -2122926890:
                                       if (!this.H(var3, var4, var5 + var8)) {
                                          var14 = -2089218625 + (-33708256);
                                       } else {
                                          var14 = 2078120142;
                                          var14 = ad.ed(var14, 140039107);
                                       }
                                       continue;
                                    case -2122926889:
                                       if (this.H(var3 + var7, var4 + 1, var5)) {
                                          var14 = Math.max((103622404) - (331508670), 387963968)
                                             - (-1784076443);
                                       } else {
                                          var14 = 2132511477;
                                          var14 = ad.ee(var14, -2054402264);
                                       }
                                       continue;
                                    case -2122926888:
                                       var7 += 2;
                                       var14 = 1121493998;
                                       var14 = ad.ek(var14, 1725103011);
                                       continue label293;
                                    case -2122926887:
                                       if (this.K(var3 + var7, var4, var5)) {
                                          var14 = 1697265476;
                                          var14 = ad.eg(var14, -89913228);
                                       } else {
                                          var14 = 2132511477 * (-1675405319) ^ -923476080;
                                       }
                                       continue;
                                    case -2122926886:
                                       this.B(var1, var3 + var7, var4, var5 + var8, com.nnpg.aliceclient.access.b.b.a, e, Long.MIN_VALUE);
                                       var14 = 2132511477 * -1675405319 ^ -923476080;
                                       continue;
                                    case -2122926885:
                                       if (!this.H(var3, var4 + (1), var5 + var8)) {
                                          var14 = -1426684363 - (-967968964) - 557369164
                                             ^ -1577095463
                                             ^ -471458393;
                                       } else {
                                          var14 = ((-1507125405) * (1569379303) + (302755943))
                                                * (202089697)
                                             ^ 35520266
                                             ^ -641117201;
                                       }
                                       continue;
                                    case -2122926884:
                                       if (var8 >= (4)) {
                                          var14 = -14983438;
                                          var14 = ad.eu(var14, 708535119);
                                          continue label293;
                                       }

                                       var14 = 685406622;
                                       var14 = ad.ev(var14, 525740231);
                                       continue;
                                    case -2122926883:
                                       var8 += 2;
                                       var14 = -1020032573;
                                       var14 = ad.ej(var14, 1811274544);
                                       continue;
                                    case -2122926882:
                                       if (this.J(var3 + var7, var4, var5 + var8)) {
                                          var14 = -887558509;
                                          var14 = ad.ei(var14, -2071615080);
                                       } else {
                                          var14 = (2132511477) * -1675405319 ^ -923476080;
                                       }
                                       continue;
                                    case -2122926881:
                                       var14 = 2132511477 * -1675405319 ^ -923476080;
                                       continue;
                                    case -2122926880:
                                       break label265;
                                    case -2122926879:
                                    default:
                                       if (var8 <= 1) {
                                          var14 = -1599552298 - (-2044001502) + 1727591200;
                                       } else {
                                          var14 = 813300535;
                                          var14 = ad.eb(var14, -539382724);
                                       }
                                       continue;
                                 }

                                 label263:
                                 while (true) {
                                    int var11;
                                    switch (var14) {
                                       case -762698267:
                                          jE.o(
                                             64,
                                             -1,
                                             -1,
                                             -4,
                                             100
                                          );
                                          com.nnpg.aliceclient.access.b.O.c(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a477hvhdvqo61", 32) ^ -7067007649073766207L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2q9u99iqm7ci0", 32) ^ 1353271544346030656L),
                                             0.5,
                                             Float.intBitsToFloat(-1082130432),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6qoltsifl7vjb", 32) ^ 5945523247705751147L),
                                             0.0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("bisk3oh3psfca", 32) ^ 469082190238334346L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9ldnaku3h3r7t", 32) ^ -2670658048760877827L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("cfdai43pqlrov", 32) ^ 8666423359424884511L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1rd68fnue4s60", 32) ^ 6742109085612798144L),
                                             0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("fp2c18a6fsugn", 32) ^ -4361312641298302441L)
                                          );
                                       case -762698268:
                                       default:
                                          var14 = -1364341694;
                                          var14 = ad.ex(var14, -1161264256);
                                          continue;
                                       case -762698266:
                                          var8++;
                                          var14 = (-617727458)
                                             - (1140319414)
                                             + (1623920544)
                                             - 658190747
                                             - (-1060058447)
                                             + (1904299040);
                                          continue label265;
                                       case -762698265:
                                          var11 = 1;
                                          var14 = -2087433749 - (954988955) ^ 1102188853;
                                    }

                                    label261:
                                    while (true) {
                                       switch (var14) {
                                          case 186270052:
                                             int var12 = var3 + var9 * var11;
                                             int var13 = var5 + var10 * var11;
                                             if (!this.H(var12, var4, var13)) {
                                                var14 = (-1364341694) - (2089779981) - 1603543887;
                                                continue label263;
                                             }

                                             var14 = -121549076;
                                             var14 = ad.eA(var14, 2076414756);

                                             while (true) {
                                                switch (var14) {
                                                   case -1474822417:
                                                      if (this.K(var12, var4, var13)) {
                                                         var14 = 664251983 * (1434116763)
                                                            ^ -1431484218
                                                            ^ 803533280;
                                                      } else {
                                                         var14 = -715623676;
                                                         var14 = ad.eD(var14, -211645166);
                                                      }
                                                      break;
                                                   case -1474822416:
                                                      break label265;
                                                   case -1474822415:
                                                      if (!this.z(var12, var4, var13, this.D)) {
                                                         var14 = 1542264295;
                                                         var14 = ad.dR(var14, -1170391510);
                                                      } else {
                                                         var14 = 1135439299;
                                                         var14 = ad.dQ(var14, -594934067);
                                                      }
                                                      break;
                                                   case -1474822414:
                                                      if (!this.H(var12, var4 + 2, var13)) {
                                                         var14 = -1364341694 - (2089779981) - (1603543887);
                                                         continue label263;
                                                      }

                                                      var14 = (-1640505063) - (1632251303)
                                                         ^ 1499048724
                                                         ^ -844896609;
                                                      break;
                                                   case -1474822413:
                                                      var14 = -1364341694;
                                                      var14 = ad.eE(var14, -1106715650);
                                                      continue label263;
                                                   case -1474822412:
                                                      var14 = -1364341694;
                                                      var14 = ad.dS(var14, -1444895232);
                                                      continue label263;
                                                   case -1474822411:
                                                      if (this.D >= 0) {
                                                         var14 = -988656642;
                                                         var14 = ad.eG(var14, 1787861025);
                                                      } else {
                                                         var14 = 1135439299;
                                                         var14 = ad.eF(var14, -630216348);
                                                      }
                                                      break;
                                                   case -1474822410:
                                                      var14 = (-1364341694)
                                                         - (2089779981)
                                                         - 1603543887;
                                                      continue label263;
                                                   case -1474822409:
                                                      var11++;
                                                      var14 = -2087433749;
                                                      var14 = ad.dU(var14, -1556910885);
                                                      continue label261;
                                                   case -1474822408:
                                                      this.A(
                                                         var1,
                                                         var3 + var9 * (var11 + (1)),
                                                         var4,
                                                         var5 + var10 * (var11 + 1),
                                                         var11
                                                      );
                                                      var14 = (-299154714) / (9) ^ 1444098171;
                                                      break;
                                                   case -1474822407:
                                                      if (!this.H(var12, var4 + 3, var13)) {
                                                         var14 = (-1206486012 + (-1306870151))
                                                               * (544275961)
                                                            + (476025467)
                                                            - -1683554278;
                                                      } else {
                                                         var14 = (1174798140) * (-305539143)
                                                            ^ 1037772967;
                                                      }
                                                      break;
                                                   case -1474822406:
                                                   default:
                                                      if (!this.H(var12, var4 + (1), var13)) {
                                                         var14 = -1364341694 - 2089779981 - 1603543887;
                                                         continue label263;
                                                      }

                                                      var14 = 1999628286;
                                                      var14 = ad.eB(var14, -1809814206);
                                                      break;
                                                   case -1474822405:
                                                      if (var11 > (1)) {
                                                         var14 = -406532890;
                                                         var14 = ad.eC(var14, 1642530573);
                                                      } else {
                                                         var14 = Math.max(
                                                               -715623676 * -50202881 ^ -642903071,
                                                               -1657699332
                                                            )
                                                            ^ 176742438
                                                            ^ -1818925618;
                                                      }
                                                      break;
                                                   case -1474822404:
                                                      var14 = -299154714 / (9) ^ 1444098171;
                                                      break;
                                                   case -1474822403:
                                                      if (!hU.c(var11)) {
                                                         var14 = 240534349
                                                                  / (3)
                                                                  * 1305463663
                                                               + (-1659077378)
                                                            ^ 1100176390;
                                                      } else {
                                                         var14 = -526280358;
                                                         var14 = ad.dT(var14, -1996046353);
                                                      }
                                                }
                                             }
                                          case 186270053:
                                          default:
                                             if (var11 > this.C) {
                                                var14 = -1364341694;
                                                var14 = ad.ey(var14, 591566814);
                                                continue label263;
                                             }

                                             var14 = 1478255135;
                                             var14 = ad.ez(var14, -1080016645);
                                             break;
                                          case 186270054:
                                             throw null;
                                       }
                                    }
                                 }
                              }

                              gn.y(1);
                              return;
                           }

                           while (true) {
                              switch (var14) {
                                 case -653458037:
                                 default:
                                    var7 = var10000;
                                    if (var7 != 0) {
                                       var14 = -264471654;
                                       var14 = ad.eo(var14, -219110288);
                                    } else {
                                       var14 = -14983438;
                                       var14 = ad.en(var14, -1117065202);
                                    }
                                    continue label323;
                                 case -653458036:
                                    df.d(false, (boolean)(0), (boolean)((int)-8571334L ^ true), -8);
                                    gT.a();
                                    var14 = 1027893853;
                                    var14 = ad.dO(var14, 1321013697);
                              }
                           }
                        }
                     case 1151170212:
                        return;
                  }
               }
            case -1651969136:
               qk.c(Double.longBitsToDouble(Long.parseUnsignedLong("64ltfsofi8tuv", 32) ^ 6753059569165170655L));
               bR.a();
               var14 = 856953327 - -356791877 + (1126483573);
         }
      }
   }

   private void q(int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      int var14 = -1167014113;
      var14 = ad.bY(var14, -1933138909);

      while (true) {
         switch (var14) {
            case -667827255:
            default:
               if (!this.A.launchAllowed(var2, var3, var4)) {
                  var14 = (909946545 - -451315664) / 6 + -894704287;
               } else {
                  var14 = Math.max(
                        Math.max(-1987464630 - -1795721405 ^ 1159946448, 526605276),
                        2136392395
                     )
                     + (1490747647);
               }
               break;
            case -667827254:
               boolean var7 = this.H(var2, var3 + (2), var4);
               if (var5) {
                  var14 = -841944412;
                  var14 = ad.bx(var14, -1641070678);
               } else {
                  var14 = 1015207146 / 4 + (1417537279);
               }

               double var10000;
               label185:
               while (true) {
                  switch (var14) {
                     case 1671339061:
                     default:
                        if (var7) {
                           var14 = 1524155129;
                           var14 = ad.by(var14, 346314392);
                        } else {
                           var14 = (1015207146) / 4 + (1417537279);
                        }
                        break;
                     case 1671339062:
                        kN.r(1000);
                        ed.j(
                           -1,
                           2.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("art3bu4g8qvbu", 32) ^ 1302784875594349950L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5hp9eih1r0kqu", 32) ^ -1799981261738978466L),
                           (boolean)(0),
                           false
                        );
                     case 1671339063:
                        var10000 = this.s(var2, var3, var4);
                        var14 = (1363280068 + (-1546277557)) / 12
                           - (1183508413);
                        break label185;
                     case 1671339064:
                        if (this.r(var2, var3, var4)) {
                           var14 = (308227961) * -947597813 - (-2012230660);
                        } else {
                           var14 = 1015207146;
                           var14 = ad.bz(var14, 54502354);
                        }
                        break;
                     case 1671339065:
                        var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("75fp17ssocl04", 32) ^ -3652664217342422012L);
                        var14 = 1363280068;
                        var14 = ad.bA(var14, 1809670957);
                        break label185;
                  }
               }

               double var8;
               switch (var14) {
                  case -1198758204:
                     ScreenPass.pp$81b56591$buildFullscreen();
                  case -1198758203:
                  default:
                     var8 = var10000;
                     if (var8 >= Double.longBitsToDouble(Long.parseUnsignedLong("e2fdvpin0ubl6", 32) ^ -2216404555781951834L)) {
                        var14 = -1695812164;
                        var14 = ad.bC(var14, 2052741802);
                     } else {
                        var14 = -205968072;
                        var14 = ad.bB(var14, 122733309);
                     }
               }

               while (true) {
                  switch (var14) {
                     case -537458245:
                        ct.x(3, 1, 100);
                     case -537458243:
                     default:
                        this.B(
                           var1,
                           var2,
                           var3 + (1),
                           var4,
                           com.nnpg.aliceclient.access.b.b.g,
                           Double.longBitsToDouble(Long.parseUnsignedLong("4c81didsbvkr2", 32) ^ 436899275264217954L) + var8,
                           M(var2, var3, var4)
                        );
                        var14 = -205968072;
                        var14 = ad.bD(var14, -313853630);
                        break;
                     case -537458244:
                        int var10 = 0;
                        var14 = 1688275862;
                        var14 = ad.bE(var14, 2018527358);

                        label175:
                        while (true) {
                           int var11;
                           int var12;
                           switch (var14) {
                              case 300442415:
                                 return;
                              case 300442416:
                                 return;
                              case 300442417:
                              default:
                                 if (var10 < 4) {
                                    var14 = -1718566915 - -2019009333;
                                 } else {
                                    var14 = -242577006 / 15 ^ -287219752;
                                 }
                                 continue;
                              case 300442418:
                                 var11 = var2 + a[var10];
                                 var12 = var4 + b[var10];
                                 if (var5) {
                                    var14 = 2020424231 / 13 - -760448041;
                                 } else {
                                    var14 = 1769033945
                                          * 825163075
                                          * (1018162011)
                                       + -688091491;
                                 }
                           }

                           label173:
                           while (true) {
                              switch (var14) {
                                 case 915865280:
                                    throw null;
                                 case 915865281:
                                    if (this.K(var11, var3, var12)) {
                                       var14 = -2145628332;
                                       var14 = ad.bK(var14, 1624401064);
                                    } else {
                                       var14 = (
                                             508812494
                                                ^ -1720640279
                                                ^ -1213489766
                                                ^ 1430996329
                                          )
                                          + (-791353871);
                                    }
                                    continue;
                                 case 915865282:
                                    var14 = -753641184;
                                    var14 = ad.bL(var14, 715920867);
                                    continue;
                                 case 915865283:
                                    if (this.H(var11, var3 + (1), var12)) {
                                       var14 = ((1269633797) + (-619628402)) / 16
                                          - (-875239953);
                                    } else {
                                       var14 = 1769033945
                                             * 825163075
                                             * (1018162011)
                                          + -688091491;
                                    }
                                    continue;
                                 case 915865284:
                                    var10000 = this.s(var11, var3, var12);
                                    var14 = 1635117204 / (13) + -450350279;
                                    break;
                                 case 915865285:
                                    boolean var13 = this.t(
                                       var11, var3 - (1), var12, var2, var3 - 1, var4
                                    );
                                    if (!var13) {
                                       var14 = 1901195321;
                                       var14 = ad.bN(var14, 337424401);
                                    } else {
                                       var14 = 183283174;
                                       var14 = ad.bM(var14, 1685056605);
                                    }

                                    while (true) {
                                       switch (var14) {
                                          case 2098354105:
                                             if (this.u(var2, var3 - (1), var4)) {
                                                var14 = 183283174;
                                                var14 = ad.bR(var14, -237871176);
                                             } else {
                                                var14 = 1796659702;
                                                var14 = ad.bQ(var14, -443430052);
                                             }
                                             continue;
                                          case 2098354106:
                                          default:
                                             if (!var6) {
                                                var14 = 1681919690;
                                                var14 = ad.bP(var14, -1896113519);
                                             } else {
                                                var14 = 183283174;
                                                var14 = ad.bO(var14, -52877276);
                                             }
                                             continue;
                                          case 2098354107:
                                             gC.d(
                                                1000,
                                                (boolean)((int)-2094613364L ^ true),
                                                0,
                                                0
                                             );
                                             var14 = -1989361729;
                                             var14 = ad.bw(var14, 2131717778);
                                             continue;
                                          case 2098354108:
                                             b var10005 = com.nnpg.aliceclient.access.b.b.g;
                                             double var10006 = Double.longBitsToDouble(Long.parseUnsignedLong("6lil9logh0nda", 32) ^ 3090781809627127210L);
                                             if (var13) {
                                                var14 = -323886199;
                                                var14 = ad.bV(var14, 1325067899);
                                             } else {
                                                var14 = (257630476) * (1678874847)
                                                   - -1904503311
                                                   + (-1535002269)
                                                   - 1069445195;
                                             }

                                             double var10007;
                                             switch (var14) {
                                                case 873766041:
                                                default:
                                                   var10007 = Double.longBitsToDouble(Long.parseUnsignedLong("cql9k9cb4djr2", 32) ^ -3650954425812988062L);
                                                   var14 = 410562748 + 1407933478;
                                                   break;
                                                case 873766042:
                                                   uL.l(32, 2);
                                                   ey.D(
                                                      0,
                                                      12,
                                                      16,
                                                      100,
                                                      -1,
                                                      2,
                                                      -1
                                                   );
                                                case 873766043:
                                                   var10007 = Double.longBitsToDouble(Long.parseUnsignedLong("a68do1gfs3bln", 32) ^ -2080179190656553289L);
                                                   var14 = -1090950581;
                                                   var14 = ad.bW(var14, 1404397850);
                                             }

                                             switch (var14) {
                                                case 1818496226:
                                                default:
                                                   this.B(
                                                      var1,
                                                      var11,
                                                      var3,
                                                      var12,
                                                      var10005,
                                                      var10006 + var10007 + var8,
                                                      M(var11, var3 - 1, var12)
                                                   );
                                                   var14 = -753641184;
                                                   var14 = ad.bX(var14, -160620254);
                                                   continue label173;
                                                case 1818496227:
                                                   uR.c();
                                                   return;
                                             }
                                          case 2098354109:
                                             var10000 = this.s(var11, var3 - (1), var12);
                                             var14 = -1996776483;
                                             var14 = ad.bS(var14, -461036224);
                                             break;
                                          case 2098354110:
                                             var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("4sl0et0aeuunm", 32) ^ -1034685624441931018L);
                                             var14 = -1996776483;
                                             var14 = ad.bT(var14, -1794574795);
                                       }

                                       switch (var14) {
                                          case -401804978:
                                          default:
                                             var8 = var10000;
                                             if (!(var8 >= Double.longBitsToDouble(Long.parseUnsignedLong("cirl2c5voconn", 32) ^ -3932026885012823305L))) {
                                                var14 = -753641184;
                                                var14 = ad.bU(var14, 1349853357);
                                                continue label173;
                                             }

                                             var14 = Math.max(-851557925, -354034604) ^ -1745384472;
                                             break;
                                          case -401804977:
                                             qN.i(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("3u845gd77b2um", 32) ^ 58693594159352790L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ftflapekq2q3k", 32) ^ -90447150799820684L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5pbk0a3n86ub4", 32) ^ -2067574093829146268L)
                                             );
                                             dq.q(2, -4, 2);
                                             return;
                                       }
                                    }
                                 case 915865286:
                                    var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("77jo6k0jg1pt0", 32) ^ -3729254681520576608L);
                                    var14 = (1635117204) / 13 + (-450350279);
                                    break;
                                 case 915865287:
                                    this.B(
                                       var1,
                                       var11,
                                       var3 + (1),
                                       var12,
                                       com.nnpg.aliceclient.access.b.b.g,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("9u6as66af6eac", 32) ^ -2366118023696008884L) + var8,
                                       M(var11, var3, var12)
                                    );
                                    var14 = (-650406503) / 13
                                          + 873832711
                                          + (-827656905)
                                       ^ -917252779;
                                    continue;
                                 case 915865288:
                                    if (this.H(var11, var3 + 1, var12)) {
                                       var14 = -1909609837 + (-2084368001) ^ 661013203;
                                    } else {
                                       var14 = Math.max(
                                             Math.max(
                                                (-753641184) * (-2117755677) + -2046626386,
                                                963942259
                                             ),
                                             -142481195
                                          )
                                          - 48076966;
                                    }
                                    continue;
                                 case 915865289:
                                 default:
                                    if (var7) {
                                       var14 = -804534865 * 1171506007 - -1891992394;
                                    } else {
                                       var14 = 1769033945
                                             * 825163075
                                             * (1018162011)
                                          + -688091491;
                                    }
                                    continue;
                                 case 915865290:
                                    if (this.H(var11, var3 + 2, var12)) {
                                       var14 = 1030914515;
                                       var14 = ad.bG(var14, 775506013);
                                    } else {
                                       var14 = 1406733216;
                                       var14 = ad.bF(var14, 389082022);
                                    }
                                    continue;
                                 case 915865291:
                                    if (this.t(var11, var3, var12, var2, var3, var4)) {
                                       var14 = -1929061057;
                                       var14 = ad.bH(var14, -1563534815);
                                    } else {
                                       var14 = 1769033945
                                             * 825163075
                                             * 1018162011
                                          + -688091491;
                                    }
                                    continue;
                                 case 915865292:
                                    if (this.H(var11, var3, var12)) {
                                       var14 = (
                                             -1344678886 - 431706429
                                                ^ 827145623
                                                ^ -150863699
                                          )
                                          + (-431669535);
                                    } else {
                                       var14 = -753641184;
                                       var14 = ad.bJ(var14, 1213691832);
                                    }
                                    continue;
                                 case 915865293:
                                    var10++;
                                    var14 = 1688275862 - 1999820971 + (952901175) ^ 936522259;
                                    continue label175;
                              }

                              switch (var14) {
                                 case -324572034:
                                    throw null;
                                 case -324572033:
                                 default:
                                    var8 = var10000;
                                    if (var8 >= Double.longBitsToDouble(Long.parseUnsignedLong("8s7g9tnb1phpo", 32) ^ -8206110553918355656L)) {
                                       var14 = -406717822;
                                       var14 = ad.bI(var14, -1284463975);
                                    } else {
                                       var14 = -650406503 / 13
                                             + 873832711
                                             + (-827656905)
                                          ^ -917252779;
                                    }
                              }
                           }
                        }
                  }
               }
            case -667827253:
               return;
            case -667827252:
               hD.i(
                  (boolean)(1),
                  (boolean)((int)-1197589373L ^ true),
                  (boolean)(0),
                  (boolean)((int)-624601478L ^ true),
                  2,
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dhe6m95f17rg1", 32) ^ -7452658822745428479L),
                  (boolean)((int)1338639151L ^ true),
                  (boolean)(1)
               );
               nu.p(
                  0,
                  2,
                  14,
                  0,
                  1,
                  31,
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f7han4rcat9g4", 32) ^ -5485007046804855292L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cl2fqsrpnrnv4", 32) ^ -8453825055670018076L)
               );
               return;
         }
      }
   }

   private boolean r(int var1, int var2, int var3) {
      int var6 = 1689949823;
      var6 = ad.bq(var6, 1860501475);
      double var4;
      switch (var6) {
         case -1519596221:
            cg.i(
               0,
               Double.longBitsToDouble(Long.parseUnsignedLong("229ejqedu1cv0", 32) ^ -7001457139870813216L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8b13jubm8mhnu", 32) ^ 4212119038686086910L),
               Double.longBitsToDouble(Long.parseUnsignedLong("97nnmbh6thh0g", 32) ^ -3185462910107728880L),
               Double.longBitsToDouble(Long.parseUnsignedLong("di7a4uqlncv6b", 32) ^ 7421163587205758155L)
            );
         case -1519596222:
         default:
            var4 = this.L.j(var1, var2 - 1, var3);
            if (Double.isFinite(var4)) {
               var6 = (-1940886712 - (-1288912052)) * (-1179929153) * (-2056442277)
                  - (-1053237172)
                  - 1123826496;
            } else {
               var6 = -1281708130 ^ 1107017240 ^ 622684519;
            }
      }

      while (true) {
         int var10000;
         switch (var6) {
            case -679708449:
               var10000 = 0;
               var6 = Math.max(-484621601, -2037289193) * (616905197)
                  ^ 1988182859;
               break;
            case -679708448:
            default:
               if (var4
                  >= var2
                     - Double.longBitsToDouble(Long.parseUnsignedLong("351f1abr2rje1", 32) ^ 951914642692492737L)
                     - Double.longBitsToDouble(Long.parseUnsignedLong("coo2gbeito6r0", 32) ^ -950093855805802771L)) {
                  var6 = -1281708130 ^ 1107017240 ^ 622684519;
               } else {
                  var6 = 1140616847;
                  var6 = ad.bp(var6, 993975964);
               }
               continue;
            case -679708447:
               var10000 = 1;
               var6 = Math.max(-484621601, -2037289193) * (616905197) ^ 1988182859;
               break;
            case -679708446:
               return uJ.a();
         }

         switch (var6) {
            case -518730697:
               com.nnpg.aliceclient.access.b.G.i(0, -6);
               return (boolean)((int)-1497442930L ^ true);
            case -518730696:
            default:
               return (boolean)var10000;
         }
      }
   }

   private double s(int var1, int var2, int var3) {
      int var6 = (-1179614464) / 9 / (14)
         - (2058253197)
         - -462221212;

      while (true) {
         switch (var6) {
            case -1605394006:
               Keybind.fromKey(2);
            case -1605394007:
               return Double.longBitsToDouble(Long.parseUnsignedLong("difua7kltobo2", 32) ^ 7408362276125421314L);
            case -1605394005:
               double var4 = this.A.penalty(var1, var2, var3);
               if (Double.isNaN(var4)) {
                  var6 = ((1033660137 / (16) ^ -1688908946) - (-181868784))
                        * (-1498645449)
                     ^ -1255286737;
               } else {
                  var6 = Math.max(Math.max(1835360649, 2095071346), 199340571)
                     + 1279589966;
               }

               double var10000;
               switch (var6) {
                  case -920305985:
                  default:
                     var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("8iv6s7d5e1qn5", 32) ^ 3930758722005035749L);
                     var6 = -198295645;
                     var6 = ad.eJ(var6, -1315686053);
                     break;
                  case -920305984:
                     var10000 = var4;
                     var6 = -198295645;
                     var6 = ad.eK(var6, 129076290);
                     break;
                  case -920305983:
                     vl.j(
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1065353216)
                     );
                     uz.i(
                        (boolean)((int)1310323410L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1uiqdm4vl1n2v", 32) ^ 2358564253525400671L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9cc6crm1ssjh8", 32) ^ -6214742234000110040L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2k781tu72834", 32) ^ 4512861979835179108L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("35dhqm4q1n09h", 32) ^ 961020103248019761L)
                     );
                     return Double.longBitsToDouble(Long.parseUnsignedLong("fhceqqp74edp", 32) ^ 4050300492657605049L);
               }

               while (true) {
                  switch (var6) {
                     case -151972279:
                     default:
                        return var10000;
                     case -151972278:
                        bR.l(Double.longBitsToDouble(Long.parseUnsignedLong("fs1sfcpfdfls6", 32) ^ -4750295512105101434L));
                        uw.p(
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(0),
                           14,
                           (boolean)(1)
                        );
                        var6 = (-1538067208)
                           + 1868958950
                           + (-589317763)
                           - -1811464432;
                  }
               }
            case -1605394004:
            default:
               if (!this.H(var1, var2, var3)) {
                  var6 = 228854088;
                  var6 = ad.eI(var6, -313125222);
               } else {
                  var6 = 345403387;
                  var6 = ad.eH(var6, 816361871);
               }
         }
      }
   }

   private boolean t(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var10 = Math.max((1151335661) + 1068070431, -1101305913) - (-1045103585);

      while (true) {
         switch (var10) {
            case -56202331:
               throw null;
            case -56202330:
               return (boolean)(1);
            case -56202329:
               int var7 = 0;
               var10 = Math.max(1614170961, -1069016787) - (394981552);

               label55:
               while (true) {
                  int var8;
                  int var9;
                  switch (var10) {
                     case 1219189408:
                        ln.l(
                           Double.longBitsToDouble(Long.parseUnsignedLong("f31a2hv75c4cf", 32) ^ -5655040571684286065L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8e9jrp5cq3o9d", 32) ^ -8708136724751851219L)
                        );
                        var10 = Math.max(-1974811674, 1864488440) / (10)
                              + -1869347781
                           ^ 1206151238;
                        continue;
                     case 1219189409:
                     default:
                        if (var7 < (4)) {
                           var10 = -1672548212;
                           var10 = ad.ag(var10, 925263522);
                        } else {
                           var10 = 125297253 * -1914227623
                              - 351183906
                              - 2134063704;
                        }
                        continue;
                     case 1219189410:
                        var8 = var1 + a[var7];
                        var9 = var3 + b[var7];
                        if (var8 == var4) {
                           var10 = Math.max(-1559973081, -1086159820) + (-721203341) ^ 1676432199;
                        } else {
                           var10 = -1089848707;
                           var10 = ad.ah(var10, 1268667685);
                        }
                        break;
                     case 1219189411:
                        return (boolean)(0);
                  }

                  while (true) {
                     switch (var10) {
                        case -139886369:
                           var10 = -850934816;
                           var10 = ad.ak(var10, 387029432);
                           break;
                        case -139886368:
                        default:
                           if (var2 == var5) {
                              var10 = -541764210;
                              var10 = ad.ai(var10, -1262755780);
                           } else {
                              var10 = (-1089848707 * -1905177323 - (-1471956501))
                                    / (3)
                                 ^ -479304925;
                           }
                           break;
                        case -139886367:
                           var7++;
                           var10 = Math.max(1614170961, -1069016787) - (394981552);
                           continue label55;
                        case -139886366:
                           com.nnpg.aliceclient.access.b.t.c(-8);
                           bp.k(
                              Double.longBitsToDouble(Long.parseUnsignedLong("etkt2emd7auc5", 32) ^ -3376676669611476603L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("4ndbuf5s3qmde", 32) ^ 859200689094351278L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("adof6nmck7d6i", 32) ^ -1821452347276806958L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("b5i45m5t3h0ju", 32) ^ 952658318495089278L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6nf7g71v17i1l", 32) ^ 6074494122840016949L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6s1cgf3aho2rm", 32) ^ -3322090301470012554L)
                           );
                           var10 = -370692887;
                           var10 = ad.ae(var10, -284820564);
                           break;
                        case -139886365:
                           if (var9 == var6) {
                              var10 = Math.max(-2058512303, -1653002332) + (1513115963);
                           } else {
                              var10 = -1089848707;
                              var10 = ad.aj(var10, 103980349);
                           }
                           break;
                        case -139886364:
                           if (this.u(var8, var2, var9)) {
                              var10 = 1912332567 - 2052218930;
                           } else {
                              var10 = -850934816;
                              var10 = ad.al(var10, 1598196861);
                           }
                           break;
                        case -139886363:
                           return (boolean)(1);
                     }
                  }
               }
            case -56202328:
            default:
               if (this.u(var1, var2 - 1, var3)) {
                  var10 = Math.max(339237458 ^ -1550847211, -1797010874)
                     + 1156498015;
               } else {
                  var10 = -1932431560;
                  var10 = ad.af(var10, -2040912774);
               }
         }
      }
   }

   private boolean u(int var1, int var2, int var3) {
      int var4 = -1963727855;
      var4 = ad.cU(var4, -1759533325);

      while (true) {
         int var10000;
         switch (var4) {
            case -1722780746:
               var10000 = 0;
               var4 = 2384775;
               var4 = ad.cT(var4, -1304187643);
               break;
            case -1722780745:
               if ((this.L.c(var1, var2, var3) & (512)) == 0) {
                  var4 = 170488356 - (2078071106) - -184802007;
               } else {
                  var4 = (-1982104472) * (1598937739) * -658308341 + 1211074845
                     ^ 2064996851;
               }
               continue;
            case -1722780744:
               return qN.a();
            case -1722780743:
               var10000 = 1;
               var4 = 956327434 / 14
                  - -785310082
                  - 945757801;
               break;
            case -1722780742:
            default:
               if (this.I(var1, var2, var3)) {
                  var4 = 2023590378;
                  var4 = ad.cS(var4, -597197788);
               } else {
                  var4 = -1982104472;
                  var4 = ad.cR(var4, 676406292);
               }
               continue;
         }

         while (true) {
            switch (var4) {
               case -92138618:
                  rW.g(
                     (boolean)(0),
                     (boolean)((int)943998984L ^ true),
                     (boolean)((int)-157026515L ^ true),
                     (boolean)((int)13543156L ^ true),
                     (boolean)(0),
                     (boolean)((int)1333083179L ^ true),
                     (boolean)(1),
                     (boolean)((int)1997905839L ^ true),
                     (boolean)(1),
                     (boolean)((int)-123023432L ^ true),
                     (boolean)(1),
                     (boolean)((int)862298973L ^ true),
                     (boolean)(1),
                     (boolean)((int)1032091160L ^ true),
                     (boolean)(1),
                     (boolean)((int)-1830208226L ^ true),
                     (boolean)(0)
                  );
                  aq.e(2);
                  var4 = Math.max(131721279, -338471707) / (9)
                     - 251729972;
                  break;
               case -92138617:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   private void v(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var14 = -915076486
         + (1335259549)
         - 1206102250
         - 1864665305;

      while (true) {
         switch (var14) {
            case 1644382804:
            default:
               if (this.J(var5, var6, var7)) {
                  var14 = (
                           Math.max(-964496766 + (217867220), -810582770)
                              ^ 1348466362
                        )
                        + -2138904648
                     ^ 1637925629;
               } else {
                  var14 = -1749646264;
                  var14 = ad.E(var14, -267076770);
               }
               break;
            case 1644382805:
               throw null;
            case 1644382806:
               if (this.J(var5, var6 + 1, var7)) {
                  var14 = -2055519571;
                  var14 = ad.F(var14, 540577161);
               } else {
                  var14 = (1184489217) * (1083052727) / (16) + 1581228704;
               }
               break;
            case 1644382807:
               if (this.H(var2, var6 + 2, var4)) {
                  var14 = (585504854) - -2114294536 ^ -1024925434;
               } else {
                  var14 = 1184489217 * 1083052727 / 16 + 1581228704;
               }
               break;
            case 1644382808:
               if (this.w(var2, var3, var4, var5, var6, var7)) {
                  var14 = ((-798137425) + 493776946 ^ -1178325235)
                     + 233000302;
               } else {
                  var14 = (1184489217) * 1083052727 / 16 + 1581228704;
               }
               break;
            case 1644382809:
               this.B(
                  var1,
                  var5,
                  var6,
                  var7,
                  com.nnpg.aliceclient.access.b.b.a,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8o6ndifl26a79", 32) ^ -5482308376826009367L),
                  Long.parseUnsignedLong("8jekgdqnc306b", 32) ^ 701031497062252747L
               );
               return;
            case 1644382810:
               this.B(
                  var1,
                  var5,
                  var6 + (1),
                  var7,
                  com.nnpg.aliceclient.access.b.b.b,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3pckf8in30nfc", 32) ^ 8985550820911727734L),
                  Long.parseUnsignedLong("5f88tl2pqlfis", 32) ^ -2909011273898607012L
               );
               return;
            case 1644382811:
               int var8 = Math.max(this.K.a(), this.E);
               int var9 = 1;
               var14 = -1776131879 + (677858668) - 1122625674;

               while (true) {
                  label196: {
                     boolean var16;
                     label175:
                     switch (var14) {
                        case 2074068400:
                           if (this.L(var5, var6 - var9, var7)) {
                              var14 = -805556751;
                              var14 = ad.N(var14, 66158975);
                           } else {
                              var14 = ((1760595265) / 11 - -339133573)
                                    * (-1997018121)
                                 ^ 1936139547;
                           }
                           continue;
                        case 2074068401:
                           var9++;
                           var14 = -1776131879 + (677858668) - 1122625674;
                           continue;
                        case 2074068402:
                           if (var9 >= 2) {
                              var14 = -783739974;
                              var14 = ad.M(var14, -851948777);
                           } else {
                              var14 = ((1760595265) / (11) - -339133573)
                                    * (-1997018121)
                                 ^ 1936139547;
                           }
                           continue;
                        case 2074068403:
                           kN.q(0, 1, 0, 2);
                           return;
                        case 2074068404:
                           if (var9 > this.K.a()) {
                              var14 = -2138313561;
                              var14 = ad.R(var14, 1380380928);
                           } else {
                              var14 = Math.max(-2113605186 / 7, -119942154)
                                 + (-2100956727);
                           }
                           continue;
                        case 2074068405:
                           if (this.K.d()) {
                              var14 = 940033273;
                              var14 = ad.U(var14, 394005920);
                              continue;
                           }

                           var14 = -2119249512;
                           var14 = ad.T(var14, 1719631812);
                           break label196;
                        case 2074068406:
                           if (!this.H(var5, var6 - var9, var7)) {
                              var14 = -448181434;
                              var14 = ad.J(var14, 1320058607);
                           } else {
                              var14 = -2001407806;
                              var14 = ad.I(var14, 1782597380);
                           }
                           continue;
                        case 2074068407:
                           var14 = -209604977 * (1215155913)
                              + (1201977577)
                              - (-500100229);
                           continue;
                        case 2074068408:
                           var14 = 202754726;
                           var14 = ad.S(var14, 666183831);
                           continue;
                        case 2074068409:
                           var14 = 202754726;
                           var14 = ad.Q(var14, 1003761286);
                           continue;
                        case 2074068410:
                           var14 = 202754726;
                           var14 = ad.O(var14, 1374694824);
                           continue;
                        case 2074068411:
                        default:
                           if (var9 <= var8) {
                              var14 = 326497342;
                              var14 = ad.H(var14, 1123450545);
                           } else {
                              var14 = 1350579120;
                              var14 = ad.G(var14, -2034212075);
                           }
                           continue;
                        case 2074068412:
                           BlockPos var15 = new BlockPos(var5, var6, var7);
                           if (!this.K.f().test(var15)) {
                              var14 = -2119249512;
                              var14 = ad.Y(var14, 1194725538);
                              break label196;
                           }

                           var14 = Math.max(
                                 (-1801630563 - -217813152) * 1539974923
                                    ^ 899412478,
                                 39194361
                              )
                              + (-1012012046);
                           switch (var14) {
                              case 229255506:
                                 jV.x(
                                    (boolean)((int)1810749258L ^ true),
                                    9,
                                    64,
                                    11,
                                    32,
                                    -1,
                                    0,
                                    15,
                                    0
                                 );
                              case 229255507:
                              default:
                                 var16 = this.H(var5, var6 + 1, var7);
                                 if (!var16) {
                                    var14 = -2119658064;
                                    var14 = ad.Z(var14, 1137296971);
                                 } else {
                                    var14 = -521552454 - -213982373 + (819575185);
                                 }
                                 break label175;
                           }
                        case 2074068413:
                           if (!this.H(var5, var6, var7)) {
                              var14 = 1854968675;
                              var14 = ad.X(var14, -1199708596);
                              continue;
                           }

                           var14 = -2119249512;
                           var14 = ad.W(var14, 1718733163);
                           break label196;
                        case 2074068414:
                           if (this.K.f() != null) {
                              var14 = 865741665;
                              var14 = ad.V(var14, -1867850703);
                              continue;
                           }

                           var14 = -2119249512 - 1035056448 - -92257091;
                           break label196;
                        case 2074068415:
                           double var10 = Double.longBitsToDouble(Long.parseUnsignedLong("2hqfn2sbqejg8", 32) ^ 7557593328257551880L)
                              + var9 * Double.longBitsToDouble(Long.parseUnsignedLong("fj35ivilsimmk", 32) ^ -4146492558617781548L);
                           double var12 = Math.max(0, var9 - this.K.a())
                              * Double.longBitsToDouble(Long.parseUnsignedLong("bvt9l9jup2ptv", 32) ^ -12044819210606657L);
                           this.C(
                              var1,
                              var5,
                              var6 - var9,
                              var7,
                              com.nnpg.aliceclient.access.b.b.c,
                              var10,
                              Long.parseUnsignedLong("2167qf6isrdc8", 32) ^ -6874469430801353336L,
                              var12
                           );
                           return;
                        case 2074068416:
                           if (!this.y(var1, var5, var6 - var9, var7, var9)) {
                              var14 = Math.max(-41502481, -913637965) + 2115570889;
                           } else {
                              var14 = Math.max((-2113605186) / 7, -119942154) + -2100956727;
                           }
                           continue;
                        case 2074068417:
                           if (!this.J(var5, var6 - var9, var7)) {
                              var14 = (-1337284571 + -176289213 ^ 1536499684)
                                    * 1825899867
                                 + (-965519106);
                           } else {
                              var14 = 1604352715;
                              var14 = ad.K(var14, -1763764585);
                           }
                           continue;
                        case 2074068418:
                           var14 = 202754726;
                           var14 = ad.L(var14, -5638001);
                           continue;
                        case 2074068419:
                           if (!this.x(var5, var7, var6, var6 - var9)) {
                              var14 = Math.max(1233998435 + -1097473222, 547598675)
                                 - (-1526469734);
                           } else {
                              var14 = 2022298574;
                              var14 = ad.P(var14, -1110796345);
                           }
                           continue;
                     }

                     label195:
                     while (true) {
                        switch (var14) {
                           case 512005101:
                              throw null;
                           case 512005102:
                              b var10005 = com.nnpg.aliceclient.access.b.b.f;
                              double var10006 = Double.longBitsToDouble(Long.parseUnsignedLong("emo7poog6gmn7", 32) ^ -6090843866676045081L);
                              if (var16) {
                                 var14 = ((-1006684416) - (-653514761)) * 1616635091
                                    ^ -1416638027
                                    ^ 961246311;
                              } else {
                                 var14 = 1095488867;
                                 var14 = ad.ac(var14, -1068670177);
                              }

                              double var10007;
                              switch (var14) {
                                 case 1160302009:
                                 default:
                                    var10007 = Double.longBitsToDouble(Long.parseUnsignedLong("fl41hlggi77l8", 32) ^ -391758552221114712L);
                                    var14 = (
                                             (963212825 - 391847730) * (1496769711)
                                                - -455890935
                                          )
                                          * (185614695)
                                       + (-1933594797);
                                    break;
                                 case 1160302011:
                                    uL.e(
                                       2,
                                       2,
                                       -1,
                                       2,
                                       0,
                                       Float.intBitsToFloat(1065353216),
                                       Float.intBitsToFloat(1065353216),
                                       Float.intBitsToFloat(-1082130432)
                                    );
                                 case 1160302010:
                                    var10007 = Double.longBitsToDouble(Long.parseUnsignedLong("ue4ur2r58cfd", 32) ^ 5701731781860143597L);
                                    var14 = 963212825;
                                    var14 = ad.ad(var14, -636069325);
                              }

                              switch (var14) {
                                 case -2123078030:
                                    rp.y(
                                       (boolean)((int)1639349848L ^ true),
                                       (boolean)(1),
                                       (boolean)(1),
                                       false
                                    );
                                    return;
                                 case -2123078029:
                                 default:
                                    this.B(var1, var5, var6, var7, var10005, var10006 + var10007, M(var5, var6, var7));
                                    var14 = (-2119249512) - (1035056448) - (-92257091);
                                    break label195;
                              }
                           case 512005103:
                           default:
                              if (!this.K.f().test(new BlockPos(var5, var6 + 1, var7))) {
                                 var14 = -2119249512 - (1035056448) - (-92257091);
                                 break label195;
                              }

                              var14 = (-521552454) - (-213982373) + 819575185;
                              break;
                           case 512005104:
                              if (!this.K(var5, var6, var7)) {
                                 var14 = -2119249512;
                                 var14 = ad.aa(var14, 2042822051);
                                 break label195;
                              }

                              var14 = -2107205688;
                              var14 = ad.ab(var14, 297896376);
                        }
                     }
                  }

                  while (true) {
                     switch (var14) {
                        case 1232918426:
                           gT.n(127, 20, 6);
                           fV.k(
                              (boolean)((int)-1029452647L ^ true),
                              (boolean)(1),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3168378edlsu6", 32) ^ 3501833733384369094L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("fpa24dje6rgcq", 32) ^ -4832005690846494310L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("fehtfgbvaudeu", 32) ^ -5229893565107194402L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("c1l0clia2fjm", 32) ^ 434210771428261494L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5i8b24tetbgfq", 32) ^ 1810836446397186554L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("7lng3rdnskt48", 32) ^ 4217343817064019080L),
                              2,
                              -1,
                              2
                           );
                           var14 = 283405433;
                           var14 = ad.D(var14, -1909751141);
                           break;
                        case 1232918427:
                        default:
                           return;
                     }
                  }
               }
         }
      }
   }

   private boolean w(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var11 = 730167237 * 43622431 - (-1023690792);
      double var7;
      double var9;
      switch (var11) {
         case 197519618:
            NoSlowBridge.crouchSlowdownSkipped();
            iD.g(9, 100, (boolean)((int)-404890243L ^ true));
         case 197519619:
         default:
            var7 = this.L.j(var1, var2 - 1, var3);
            var9 = this.L.j(var4, var5, var6);
            if (Double.isFinite(var7)) {
               var11 = -1996911547;
               var11 = ad.bs(var11, -143043012);
            } else {
               var11 = 1382057089;
               var11 = ad.br(var11, 1390644882);
            }
      }

      int var10000;
      label33:
      while (true) {
         switch (var11) {
            case 1916059833:
               var10000 = 0;
               var11 = (-831759418) * (620443571) + (-9875487) ^ -351460015;
               break label33;
            case 1916059835:
               mu.a();
            case 1916059834:
            default:
               if (Double.isFinite(var9)) {
                  var11 = -1337258816;
                  var11 = ad.bu(var11, -431405263);
               } else {
                  var11 = 1382057089;
                  var11 = ad.bt(var11, -1206691432);
               }
               break;
            case 1916059836:
               if (var9 - var7 <= Double.longBitsToDouble(Long.parseUnsignedLong("e26vt320gpsvm", 32) ^ -2382407391667582467L)) {
                  var11 = (-254376526 - 1657534588 - (-1209137915))
                        / 15
                     ^ -1895703909;
               } else {
                  var11 = -1723388680;
                  var11 = ad.bv(var11, 1082652342);
               }
               break;
            case 1916059837:
               var10000 = 1;
               var11 = (-831759418) * 620443571 + (-9875487) ^ -351460015;
               break label33;
         }
      }

      switch (var11) {
         case -1693835263:
            ey.d(-1, 1, Float.intBitsToFloat(0));
            return oY.p(-1, 255);
         case -1693835262:
         default:
            return (boolean)var10000;
      }
   }

   private boolean x(int var1, int var2, int var3, int var4) {
      label37: {
         int var8 = 1110330726;
         var8 = ad.aX(var8, 835377327);
         int var6;
         int var7;
         switch (var8) {
            case 874524532:
               break label37;
            case 874524533:
            default:
               int var5 = Math.min(var3, var4);
               var6 = Math.max(var3, var4);
               var7 = var5;
               var8 = (
                     ((1925350380) / 3 - -537003375) * (2088931967)
                        ^ -1789311941
                  )
                  + 1450521874;
         }

         label36:
         while (true) {
            switch (var8) {
               case -1115521945:
                  if (!this.H(var1, var7, var2)) {
                     var8 = -2049871584;
                     var8 = ad.aW(var8, -1287240435);
                  } else {
                     var8 = (
                           (1711173922) + (-1964473814) - 1035157378
                              ^ -1756745868
                        )
                        - 1727471698;
                  }
                  continue;
               case -1115521944:
               default:
                  if (var7 <= var6 + 1) {
                     var8 = (Math.max(-28822810, -1790674619) ^ 415358228)
                           * (1673097155)
                        + (-1458669779)
                        - (1367977500);
                  } else {
                     var8 = -1154220564;
                     var8 = ad.aV(var8, -1679094182);
                  }
                  continue;
               case -1115521943:
                  return (boolean)(0);
               case -1115521942:
                  return (boolean)(1);
               case -1115521941:
                  break label36;
               case -1115521940:
            }

            var7++;
            var8 = (
                  (1925350380 / (3) - (-537003375)) * 2088931967
                     ^ -1789311941
               )
               + 1450521874;
         }
      }

      ResourcePacksReloadedEvent.get();
      oh.g(
         Double.longBitsToDouble(Long.parseUnsignedLong("9efgrrh6mcpri", 32) ^ -6278550197502580878L),
         Double.longBitsToDouble(Long.parseUnsignedLong("7k83u8839p730", 32) ^ 4188486475498429536L),
         Double.longBitsToDouble(Long.parseUnsignedLong("71bgbjlaobmlo", 32) ^ 3528301603440679608L),
         Double.longBitsToDouble(Long.parseUnsignedLong("uu6b9h7jmdg8", 32) ^ 5726550454808819208L),
         Double.longBitsToDouble(Long.parseUnsignedLong("fcku761o5j3u1", 32) ^ 5306303796829851585L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5hramicev6sb5", 32) ^ 1780142942580863333L)
      );
      return gn.j(5);
   }

   private boolean y(int var1, int var2, int var3, int var4, int var5) {
      int var7 = (811734799 - (599081906)) / (11) / 15
            - 261993610
         ^ 1492603534;

      while (true) {
         int var10000;
         switch (var7) {
            case -1467832496:
               if ((this.L.c(var2, var3, var4) & 16) != 0) {
                  var7 = -1857035947;
                  var7 = ad.dp(var7, -611783306);
               } else {
                  var7 = ((-706782155 / 7 ^ -2069569032) + -861422515)
                        * (-1196441605)
                     - (-1854237472);
               }
               continue;
            case -1467832495:
               com.nnpg.aliceclient.access.b.J.c(4, 127, 0);
            case -1467832493:
               var10000 = 1;
               var7 = (1672287621 + (1005675583)) * (-1709026507)
                  + (884445314)
                  - (-162498290);
               break;
            case -1467832494:
               var10000 = 0;
               var7 = 1672287621;
               var7 = ad.dq(var7, 869644240);
               break;
            case -1467832492:
               return (boolean)(0);
            case -1467832491:
            default:
               if (var5 > this.E) {
                  var7 = Math.max(Math.max(-1581419092, 1439815763), 171751121)
                     - 822123955
                     + (-2085524300);
               } else {
                  var7 = -1180185557 * 395017023 - 1597653061;
               }
               continue;
         }

         switch (var7) {
            case -1078404856:
            default:
               int var6 = var10000;
               if (au.a(this.F - this.M.q[var1], var5, (boolean)var6)) {
                  var7 = 351803049 + -1325261731;
               } else {
                  var7 = -1348266665;
                  var7 = ad.dr(var7, -194702066);
               }

               switch (var7) {
                  case -973458683:
                     this.G = (boolean)(1);
                     return (boolean)(0);
                  case -973458681:
                     tj.l(
                        9,
                        0,
                        8,
                        2,
                        (boolean)((int)808895515L ^ true)
                     );
                     oY.r(0, (boolean)(1));
                  case -973458682:
                  default:
                     return (boolean)((int)1181943152L ^ true);
               }
            case -1078404855:
               throw null;
         }
      }
   }

   private boolean z(int var1, int var2, int var3, int var4) {
      int var7 = -220539437 * -2038370639 * -646399971
            + -251276334
         ^ -1305986445;
      switch (var7) {
         case 1633759225:
            throw null;
         case 1633759226:
         default:
            int var5 = 1;
            var7 = Math.max(1610831186, -1606193483) + 1152436387 + (-1184841775);

            label39:
            while (true) {
               int var6;
               switch (var7) {
                  case 1578425798:
                  default:
                     if (var5 <= var4 + (1)) {
                        var7 = (-1064624158) - (-147384228)
                           ^ 1876181283
                           ^ -1845302628
                           ^ 1788244465;
                     } else {
                        var7 = ((-568484970) / (9) ^ -132118353)
                              - (186481091)
                           ^ -1494583657;
                     }
                     continue;
                  case 1578425799:
                     return (boolean)((int)-1920821236L ^ true);
                  case 1578425800:
                     var6 = this.L.c(var1, var2 - var5, var3);
                     if ((var6 & (8)) != 0) {
                        var7 = 1253801737;
                        var7 = ad.an(var7, -2115212059);
                     } else {
                        var7 = (1785696190) * 2124069687 ^ 261290726;
                     }
                     break;
                  case 1578425801:
                     jA.l(-1);
                     var7 = 1539776171;
                     var7 = ad.am(var7, -2002601188);
                     continue;
               }

               while (true) {
                  switch (var7) {
                     case 1473335602:
                        var5++;
                        var7 = Math.max(1610831186, -1606193483) + 1152436387 + -1184841775;
                        continue label39;
                     case 1473335603:
                        kR.a();
                        var7 = Math.max(
                              263599125 - 790008605 + 1232438148 + 1967903483,
                              1873333563
                           )
                           ^ 280887956;
                        break;
                     case 1473335604:
                        if ((var6 & 7) != (2)) {
                           var7 = 1399007445;
                           var7 = ad.ap(var7, 626797555);
                        } else {
                           var7 = 413197924;
                           var7 = ad.ao(var7, -1737305502);
                        }
                        break;
                     case 1473335605:
                        return (boolean)((int)74180452L ^ true);
                     case 1473335606:
                     default:
                        return (boolean)((int)-62586365L ^ true);
                  }
               }
            }
      }
   }

   private void A(int var1, int var2, int var3, int var4, int var5) {
      int var7 = 1921148270;
      var7 = ad.eS(var7, 718901935);

      while (true) {
         int var10000;
         switch (var7) {
            case -555360481:
               var10000 = var3 - 1;
               var7 = -1261589695;
               var7 = ad.eQ(var7, -880523154);
               break;
            case -555360480:
               if (!this.H(var2, var3 + 3, var4)) {
                  var7 = Math.max(-1308886477, -1966198354)
                     ^ -844017940
                     ^ -1565561859;
               } else {
                  var7 = -1541352946;
                  var7 = ad.eN(var7, 1228382128);
               }
               continue;
            case -555360479:
               var10000 = var3;
               var7 = ((-1261589695) - -58352075)
                     / 3
                     / (9)
                     / (11)
                  + (1613632097);
               break;
            case -555360478:
               return;
            case -555360477:
               if (this.J(var2, var3 - 1, var4)) {
                  var7 = -322321974;
                  var7 = ad.eP(var7, 1091667737);
               } else {
                  var7 = (-1913241592) * -1090761413 * 1357485597 ^ 1463652957;
               }
               continue;
            case -555360476:
               throw null;
            case -555360475:
               var10000 = -2147483648;
               var7 = (-1261589695 - -58352075)
                     / 3
                     / 9
                     / (11)
                  + (1613632097);
               break;
            case -555360474:
               if (this.J(var2, var3, var4)) {
                  var7 = Math.max(-307938343, -974238715) + (-247422136);
               } else {
                  var7 = 2069104772;
                  var7 = ad.eO(var7, -519583935);
               }
               continue;
            case -555360473:
            default:
               if (this.H(var2, var3 + (2), var4)) {
                  var7 = 316850727;
                  var7 = ad.eM(var7, 180272409);
               } else {
                  var7 = -1308886477;
                  var7 = ad.eL(var7, 1064978469);
               }
               continue;
         }

         while (true) {
            switch (var7) {
               case 1609580791:
                  FluidWork.active();
                  com.nnpg.aliceclient.access.b.G.a();
                  var7 = 1478561511 - 1908508501 + (585783210);
                  break;
               case 1609580792:
               default:
                  int var6 = var10000;
                  if (var6 == -2147483648) {
                     var7 = -2024863651 - (411469859) - 1735139496;
                  } else {
                     var7 = 252647067;
                     var7 = ad.eR(var7, 1074136792);
                  }

                  switch (var7) {
                     case 123494289:
                        py.w(
                           -1329,
                           13,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("4ildbprtmimgm", 32) ^ -673943663752422890L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ajkkbc5bfpu2b", 32) ^ -7623877968997320629L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1t2nu1a5bnulv", 32) ^ -6810852165213750593L),
                           0
                        );
                        dt.p();
                     case 123494290:
                     default:
                        return;
                     case 123494291:
                        this.B(
                           var1,
                           var2,
                           var6,
                           var4,
                           com.nnpg.aliceclient.access.b.b.d,
                           Double.longBitsToDouble(Long.parseUnsignedLong("diumg9t7mrgfi", 32) ^ -7389614999507975694L)
                              + var5 * Double.longBitsToDouble(Long.parseUnsignedLong("1psnekjb2jlp7", 32) ^ 2527344732643383079L),
                           Long.parseUnsignedLong("537danulsqj9b", 32) ^ -3342327608241205973L
                        );
                        return;
                  }
            }
         }
      }
   }

   private void B(int var1, int var2, int var3, int var4, b var5, double var6, long var8) {
      this.C(var1, var2, var3, var4, var5, var6, var8, Double.longBitsToDouble(Long.parseUnsignedLong("nsh6agrdhk5m", 32) ^ 860792621920473270L));
   }

   private void C(int var1, int var2, int var3, int var4, b var5, double var6, long var8, double var10) {
      label249: {
         int var25 = -1047432038;
         var25 = ad.cw(var25, -798131820);
         pl var12;
         int var13;
         switch (var25) {
            case -1800640748:
               break label249;
            case -1800640747:
            default:
               var12 = this.M;
               var13 = this.L.h(var2, var3, var4);
               if (var13 >= 0) {
                  var25 = -1775023296;
                  var25 = ad.cg(var25, 1261689510);
               } else {
                  var25 = 929226430;
                  var25 = ad.cf(var25, -988565760);
               }
         }

         label248:
         while (true) {
            switch (var25) {
               case 271200057:
                  return;
               case 271200058:
                  return;
               case 271200059:
                  nq.f(
                     2,
                     2,
                     1,
                     3,
                     0,
                     127
                  );
                  sk.t(
                     Float.intBitsToFloat(-1082130432),
                     Float.intBitsToFloat(1065353216),
                     2.0F,
                     Float.intBitsToFloat(0)
                  );
                  return;
               case 271200060:
                  long var14 = M(var2, var3, var4);
                  if (!this.x.isEmpty()) {
                     var25 = (430564178) / 14 ^ -1548177811;
                  } else {
                     var25 = 716751560 + (2008360619);
                  }

                  while (true) {
                     switch (var25) {
                        case -1569855117:
                           int var10000 = var12.n[var1];
                           if (var5 == com.nnpg.aliceclient.access.b.b.f) {
                              var25 = 3548324 * 85694443
                                 ^ 1939516167;
                           } else {
                              var25 = (-1000506257 / 15 - -1628684163)
                                    / 6
                                 + (830644492);
                           }

                           int var10001;
                           switch (var25) {
                              case 1090975115:
                              default:
                                 var10001 = 1;
                                 var25 = -360607343;
                                 var25 = ad.cj(var25, 1687144381);
                                 break;
                              case 1090975116:
                                 var10001 = 0;
                                 var25 = (-360607343)
                                    + 1372563538
                                    + -415312784
                                    - 888951835
                                    - -1301495545
                                    - 187748581;
                                 break;
                              case 1090975117:
                                 jn.c(Double.longBitsToDouble(Long.parseUnsignedLong("f9pjj47crq9pn", 32) ^ -5411511313014905033L), 0);
                                 uJ.j(
                                    0,
                                    2,
                                    10,
                                    -1,
                                    100,
                                    2.0F
                                 );
                                 return;
                           }

                           int var16;
                           int var17;
                           switch (var25) {
                              case 821438539:
                                 throw null;
                              case 821438540:
                              default:
                                 var16 = var10000 + var10001;
                                 if (var16 > this.K.e()) {
                                    var25 = 926411211;
                                    var25 = ad.ck(var25, -790883448);
                                 } else {
                                    var25 = 1280389889 + (-1190367206);
                                 }

                                 switch (var25) {
                                    case 90022682:
                                       as.J(
                                          false,
                                          0,
                                          (boolean)(1),
                                          0.0F,
                                          (boolean)(1)
                                       );
                                       dq.h(
                                          -1,
                                          0,
                                          2,
                                          -6,
                                          1000
                                       );
                                    case 90022681:
                                    default:
                                       return;
                                    case 90022683:
                                       var10000 = var12.o[var1];
                                       if (var5 == com.nnpg.aliceclient.access.b.b.g) {
                                          var25 = -636674177 - (667415918) - (-130689757)
                                             ^ -1516321893;
                                       } else {
                                          var25 = 130747776 - (-1542668498) + (-1143781086);
                                       }

                                       byte var69;
                                       switch (var25) {
                                          case 529635187:
                                             throw null;
                                          case 529635188:
                                             var69 = 0;
                                             var25 = Math.max(
                                                   Math.max(-1720440553 - (1300525843), 448720032),
                                                   -745711088
                                                )
                                                + (936380415)
                                                + 1936984881;
                                             break;
                                          case 529635189:
                                          default:
                                             var69 = 1;
                                             var25 = Math.max(
                                                   Math.max(-1720440553 - 1300525843, 448720032),
                                                   -745711088
                                                )
                                                + 936380415
                                                + 1936984881;
                                       }

                                       switch (var25) {
                                          case -147601101:
                                             ua.w(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("1bhte8srg98di", 32) ^ 6169560160433119666L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5rrv427ribrkt", 32) ^ 7070620705807003293L),
                                                (boolean)(0)
                                             );
                                             return;
                                          case -147601100:
                                          default:
                                             var17 = var10000 + var69;
                                             if (var17 > this.B) {
                                                var25 = (Math.max(-1069194478, 1176572952) ^ 1487494737)
                                                   - (-130439451)
                                                   + -816040807
                                                   + -2006205075;
                                             } else {
                                                var25 = -1632842940;
                                                var25 = ad.cl(var25, 1192373038);
                                             }
                                       }
                                 }
                           }

                           while (true) {
                              switch (var25) {
                                 case 2115409255:
                                    var10000 = 0;
                                    var25 = (-370514511) / 13
                                       - (1168814351)
                                       - (-2024628818);
                                    break;
                                 case 2115409256:
                                    var10000 = var12.p[var1] + 1;
                                    var25 = -370514511 / 13
                                       - 1168814351
                                       - (-2024628818);
                                    break;
                                 case 2115409257:
                                    if (this.G(var2, var3, var4)) {
                                       var25 = -2100005394;
                                       var25 = ad.cm(var25, -886396012);
                                    } else {
                                       var25 = Math.max(
                                             ((139564272) / 13 ^ -104599811)
                                                - (-2134297235),
                                             643430868
                                          )
                                          - -92245048;
                                    }
                                    continue;
                                 case 2115409258:
                                 default:
                                    return;
                                 case 2115409259:
                                    GrimCombatCoordinator.sentUtilityItemCount();
                                    fy.o();
                                    return;
                              }

                              while (true) {
                                 switch (var25) {
                                    case 827313351:
                                    default:
                                       int var18 = var10000;
                                       if (var18 > this.H) {
                                          var25 = -960681651;
                                          var25 = ad.cn(var25, -460951882);
                                       } else {
                                          var25 = Math.max(
                                                   Math.max(976371314, 1483462261) - (1809577693),
                                                   1902923881
                                                )
                                                / (8)
                                             ^ -1543355624;
                                       }

                                       while (true) {
                                          switch (var25) {
                                             case -1439708907:
                                                double var19 = var12.q[var1];
                                                if (var5 == com.nnpg.aliceclient.access.b.b.c) {
                                                   var25 = (
                                                            (
                                                                  (330186335) / (2)
                                                                     ^ 1357522813
                                                               )
                                                               - -1928151044
                                                         )
                                                         * -1708609017
                                                      ^ -1257884197;
                                                } else {
                                                   var25 = Math.max(
                                                         Math.max(1762184580 * (1154517241), -1349637053)
                                                            ^ 256701681,
                                                         -1886789809
                                                      )
                                                      ^ -34483689;
                                                }

                                                label216:
                                                while (true) {
                                                   switch (var25) {
                                                      case 323167103:
                                                         ct.p(
                                                            1,
                                                            -1,
                                                            -1,
                                                            10,
                                                            2,
                                                            0,
                                                            10,
                                                            1,
                                                            1
                                                         );
                                                         eH.u(100L, Long.parseUnsignedLong("8sauo3690sqa3", 32) ^ -8202224691989026495L);
                                                      case 323167107:
                                                         var10000 = 1;
                                                         var25 = (1472971200 + 1798390936)
                                                                  / 16
                                                                  / 11
                                                               + (-1978988790)
                                                            ^ 1534628788;
                                                         break;
                                                      case 323167104:
                                                         var10000 = 0;
                                                         var25 = (1472971200 + 1798390936)
                                                                  / 16
                                                                  / 11
                                                               + -1978988790
                                                            ^ 1534628788;
                                                         break;
                                                      case 323167105:
                                                      default:
                                                         if ((this.L.c(var2, var3, var4) & (16)) != 0) {
                                                            var25 = -717652272 * -1207157849 + 1221032403;
                                                         } else {
                                                            var25 = Math.max(
                                                                     (1457919137) * (-361148433),
                                                                     1597169230
                                                                  )
                                                                  * (-1094603851)
                                                               - -1291836506;
                                                         }
                                                         continue;
                                                      case 323167106:
                                                         double var21 = var6;
                                                         if (this.K.b() != (-2147483648)) {
                                                            var25 = -1245182840;
                                                            var25 = ad.co(var25, -1571535920);
                                                         } else {
                                                            var25 = (-2085576155) / 5
                                                               + (-1890744477)
                                                               + 1121080830;
                                                         }

                                                         while (true) {
                                                            switch (var25) {
                                                               case -1186778880:
                                                                  var21 += Double.longBitsToDouble(Long.parseUnsignedLong("4be8ig28digmp", 32) ^ 8809342689508672217L);
                                                                  var25 = (1059289115)
                                                                        / (3)
                                                                        * (-803799579)
                                                                        / (16)
                                                                     + (-1150530923)
                                                                     - 51126179;
                                                                  break;
                                                               case -1186778879:
                                                                  break label248;
                                                               case -1186778878:
                                                                  var21 += var10;
                                                                  var21 += this.E(var12.e[var1], var12.f[var1], var12.g[var1], var2, var3, var4, var14);
                                                                  if ((this.L.c(var2, var3 - 1, var4) & 32)
                                                                     != 0) {
                                                                     var25 = -1041630834
                                                                           / 6
                                                                        - 1013173741;
                                                                  } else {
                                                                     var25 = 1059289115
                                                                           / 3
                                                                           * (-803799579)
                                                                           / 16
                                                                        + -1150530923
                                                                        - 51126179;
                                                                  }
                                                                  break;
                                                               case -1186778877:
                                                                  double var23 = var12.h[var1] + var21;
                                                                  if (var13 >= 0) {
                                                                     var25 = 433884058;
                                                                     var25 = ad.cq(var25, 197366929);
                                                                  } else {
                                                                     var25 = 1077550958;
                                                                     var25 = ad.cp(var25, 1786995807);
                                                                  }

                                                                  while (true) {
                                                                     switch (var25) {
                                                                        case 890444764:
                                                                        default:
                                                                           if (var23
                                                                              >= var12.h[var13]
                                                                                 - Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("dfei65kph9070", 32) ^ -1654368236837180051L
                                                                                 )) {
                                                                              var25 = -1932167071;
                                                                              var25 = ad.cr(var25, -564050383);
                                                                           } else {
                                                                              var25 = 1077550958
                                                                                    * (-1928621459)
                                                                                    * (-1776702279)
                                                                                 ^ -2068951993;
                                                                           }
                                                                           break;
                                                                        case 890444765:
                                                                           hU.e(
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("dmithljr12sev", 32) ^ -1969285055623630369L)
                                                                           );
                                                                           gn.d(
                                                                              0,
                                                                              0,
                                                                              false,
                                                                              (boolean)((int)530216081L ^ true),
                                                                              (boolean)(1),
                                                                              (boolean)((int)1504800692L ^ true),
                                                                              (boolean)((int)-1452486642L ^ true),
                                                                              (boolean)((int)-1045985327L ^ true),
                                                                              (boolean)((int)-1341162433L ^ true),
                                                                              (boolean)(1)
                                                                           );
                                                                        case 890444769:
                                                                           if (var13 < 0) {
                                                                              var25 = -1225096368;
                                                                              var25 = ad.ct(var25, -1665979833);
                                                                           } else {
                                                                              var25 = 1075143402;
                                                                              var25 = ad.cs(var25, -1349321046);
                                                                           }
                                                                           break;
                                                                        case 890444766:
                                                                           var12.h[var13] = var23;
                                                                           var12.i[var13] = var23 + var12.j[var13];
                                                                           var12.k[var13] = var1;
                                                                           var12.l[var13] = (byte)var5.ordinal();
                                                                           var12.m[var13] = var8;
                                                                           var12.n[var13] = var16;
                                                                           var12.o[var13] = var17;
                                                                           var12.p[var13] = var18;
                                                                           var12.q[var13] = var19;
                                                                           var12.e(var13);
                                                                           return;
                                                                        case 890444767:
                                                                           var13 = var12.b(var14, var2, var3, var4);
                                                                           this.L.i(var2, var3, var4, var13);
                                                                           double[] var67 = var12.j;
                                                                           if (this.R) {
                                                                              var25 = -608039526;
                                                                              var25 = ad.cu(var25, 1112009024);
                                                                           } else {
                                                                              var25 = Math.max(
                                                                                    -473320480 / 10 + 660034127,
                                                                                    1257542724
                                                                                 )
                                                                                 ^ 1193894961;
                                                                           }

                                                                           double var10002;
                                                                           switch (var25) {
                                                                              case 232648821:
                                                                                 var10002 = Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("8a87vd14lrmcv", 32) ^ -8853796044037826145L
                                                                                 );
                                                                                 var25 = (
                                                                                       1782177426 + (-1239880803)
                                                                                          ^ -1355775961
                                                                                          ^ 1805002904
                                                                                    )
                                                                                    - -2105615142;
                                                                                 break;
                                                                              case 232648822:
                                                                              default:
                                                                                 var10002 = this.n(var2, var3, var4) * this.S;
                                                                                 var25 = (
                                                                                       (1782177426) + -1239880803
                                                                                          ^ -1355775961
                                                                                          ^ 1805002904
                                                                                    )
                                                                                    - (-2105615142);
                                                                                 break;
                                                                              case 232648823:
                                                                                 bB.g(4, 12);
                                                                                 return;
                                                                           }

                                                                           switch (var25) {
                                                                              case 1651869109:
                                                                                 ap.p(
                                                                                    -2,
                                                                                    2,
                                                                                    8,
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("bq9fa7btprd5o", 32) ^ 9010553018535228600L
                                                                                    ),
                                                                                    2.0,
                                                                                    -7.0
                                                                                 );
                                                                                 sg.a();
                                                                                 return;
                                                                              case 1651869110:
                                                                              default:
                                                                                 var67[var13] = var10002;
                                                                                 var25 = 1075143402;
                                                                                 var25 = ad.cv(var25, 978687191);
                                                                                 continue;
                                                                           }
                                                                        case 890444768:
                                                                           return;
                                                                     }
                                                                  }
                                                               case -1186778876:
                                                               default:
                                                                  if (var3 == this.K.b()) {
                                                                     var25 = 436537141 - (1865234366)
                                                                        ^ -329235790
                                                                        ^ -738112;
                                                                  } else {
                                                                     var25 = -2085576155 / 5
                                                                        + -1890744477
                                                                        + 1121080830;
                                                                  }
                                                                  break;
                                                               case -1186778875:
                                                                  var21 *= 0.8;
                                                                  var25 = -2085576155 / 5
                                                                     + (-1890744477)
                                                                     + (1121080830);
                                                            }
                                                         }
                                                   }

                                                   while (true) {
                                                      switch (var25) {
                                                         case -758457540:
                                                         default:
                                                            int var27 = var10000;
                                                            var19 += au.c(var12.f[var1] - var3, (boolean)var27);
                                                            var25 = Math.max(
                                                                  Math.max(
                                                                        (1762184580) * (1154517241),
                                                                        -1349637053
                                                                     )
                                                                     ^ 256701681,
                                                                  -1886789809
                                                               )
                                                               ^ -34483689;
                                                            continue label216;
                                                         case -758457539:
                                                            hu.b();
                                                            var25 = -1272843245;
                                                            var25 = ad.ce(var25, -1064552231);
                                                      }
                                                   }
                                                }
                                             case -1439708906:
                                                com.nnpg.aliceclient.access.b.t.i(
                                                   14,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("da3rmljo6hiku", 32) ^ -3094123933840389474L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("63ol6dusumra5", 32) ^ 2430719422687309125L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("893uh60glcim5", 32) ^ -4262989992611657019L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("atm158lgvq4ni", 32) ^ -1236197117786254606L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("bfrqaqbuc7ojf", 32) ^ -591296656024804753L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("9ou1udqjphdch", 32) ^ -6658503404088150639L),
                                                   (boolean)((int)-867255705L ^ true),
                                                   1
                                                );
                                                oV.g(32, 2);
                                                var25 = -328986836;
                                                var25 = ad.cd(var25, 2108281527);
                                                break;
                                             case -1439708905:
                                             default:
                                                return;
                                          }
                                       }
                                    case 827313352:
                                       py.p(-1, 5);
                                       var25 = Math.max(1759381892, -820487484) + 1906795424;
                                 }
                              }
                           }
                        case -1569855116:
                           return;
                        case -1569855115:
                        default:
                           if (this.y.c(var12.d[var1])) {
                              var25 = (-754673201) + -1735238049 - -920056136;
                           } else {
                              var25 = 716751560 + (2008360619);
                           }
                           break;
                        case -1569855114:
                           if (this.x.contains(new tC(var12.a(var1), new BlockPos(var2, var3, var4), var5))) {
                              var25 = -1218342658;
                              var25 = ad.ci(var25, -2053656833);
                           } else {
                              var25 = 716751560 + (2008360619);
                           }
                           break;
                        case -1569855113:
                           kN.p(-1, -1, -5, 0);
                           var25 = 80326749;
                           var25 = ad.cc(var25, 1622519699);
                     }
                  }
               case 271200061:
               default:
                  if (var12.r[var13] == -2) {
                     var25 = (Math.max(-1899965621, -1790854277) ^ 135936580 ^ -2070969807)
                        - -94243802
                        + (-256368559);
                  } else {
                     var25 = ((929226430) + -1082790013 ^ 1928413465)
                        + -1946116122;
                  }
                  break;
               case 271200062:
                  if (!this.D(var1, var2, var3, var4, var5)) {
                     var25 = -2019392572;
                     var25 = ad.ch(var25, -1309941938);
                  } else {
                     var25 = (
                              ((-661409499) + 1941934909) * (2062162297)
                                 - 1388857748
                           )
                           * (1959269663)
                        - 1068901318;
                  }
            }
         }
      }

      aG.a();
   }

   private boolean D(int var1, int var2, int var3, int var4, b var5) {
      int var13 = -791782008;
      var13 = ad.ax(var13, -353289691);
      int var7;
      int var8;
      int var9;
      boolean var10;
      switch (var13) {
         case -666060097:
            cn.values();
            sk.c(13, -4, 2);
            return (boolean)td.c(
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1065353216),
               Double.longBitsToDouble(Long.parseUnsignedLong("a3a7kgc50n6tp", 32) ^ -2165681102142071879L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4ftohkl580vmh", 32) ^ 8648901011005538001L),
               Float.intBitsToFloat(1086324736),
               Float.intBitsToFloat(1065353216),
               -5,
               0
            );
         case -666060096:
         default:
            pl var6 = this.M;
            var7 = var6.e[var1];
            var8 = var6.f[var1];
            var9 = var6.g[var1];
            var10 = this.L.g(var2, var3 - 1, var4);
            if (!var10) {
               var13 = 1311989114;
               var13 = ad.aq(var13, -769318899);
            } else {
               var13 = 1903345315 - (-1233395997) + (-1597896527) + (-822163785);
            }
      }

      while (true) {
         switch (var13) {
            case 716680993:
               return (boolean)((int)1638953362L ^ true);
            case 716680994:
               return (boolean)((int)-421180198L ^ true);
            case 716680995:
               double var11 = this.L.j(var2, var3 - 1, var4) - this.L.j(var7, var8 - (1), var9);
               if (Double.isFinite(var11)) {
                  var13 = (-1072027524 - (-663008297) ^ -1756456171) - -311883191;
               } else {
                  var13 = -1273436040;
                  var13 = ad.at(var13, -578353820);
               }

               while (true) {
                  int var10000;
                  switch (var13) {
                     case -2090386073:
                     default:
                        if (var11 <= Double.longBitsToDouble(Long.parseUnsignedLong("6l15labejnavo", 32) ^ 6154035195200244914L)) {
                           var13 = 1637458374;
                           var13 = ad.au(var13, -1935312690);
                        } else {
                           var13 = Math.max(Math.max(-1273436040, -171727872), 655221108)
                                 * -2025322105
                                 * -1894200721
                              - -331803221;
                        }
                        continue;
                     case -2090386072:
                        fh.e();
                        return (boolean)(0);
                     case -2090386071:
                        var10000 = 0;
                        var13 = -1177252918;
                        var13 = ad.aw(var13, 83323100);
                        break;
                     case -2090386070:
                        var10000 = 1;
                        var13 = -1177252918;
                        var13 = ad.av(var13, -247054162);
                  }

                  switch (var13) {
                     case -1699220022:
                        NoSlowBridge.items();
                        gn.z(
                           0,
                           2,
                           2,
                           6,
                           6,
                           2
                        );
                     case -1699220021:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 716680996:
               return (boolean)(1);
            case 716680997:
            default:
               if (!this.L.g(var7, var8 - 1, var9)) {
                  var13 = ((-963752983) + -1898719094) / 16
                        + -1611949449
                     ^ -513133508
                     ^ 1855727526;
               } else {
                  var13 = (1903345315)
                     - (-1233395997)
                     + -1597896527
                     + (-822163785);
               }
               break;
            case 716680998:
               if (!var10) {
                  var13 = (Math.max((-1006323231) + 2076216916, -732247169) + -284077559)
                        / (5)
                     - -559517769;
               } else {
                  var13 = Math.max(-697332515, 1501486591) - (784805596);
               }
               break;
            case 716681000:
               if (var5 == com.nnpg.aliceclient.access.b.b.c) {
                  var13 = Math.max(
                        (-643519214 * 781493435 - -2135188361) * (425972877),
                        -1195118816
                     )
                     + (1298102206);
               } else {
                  var13 = -923540657;
                  var13 = ad.ar(var13, -350960361);
               }
               break;
            case 716681001:
               cR.p(1, -1, 0, 2);
            case 716680999:
               if (var5 != com.nnpg.aliceclient.access.b.b.a) {
                  var13 = Math.max(58055335, 500924070) * (-2009171073)
                     ^ 189151600;
               } else {
                  var13 = -1699445879;
                  var13 = ad.as(var13, -1347562347);
               }
               break;
            case 716681002:
               return (boolean)(0);
         }
      }
   }

   private double E(int var1, int var2, int var3, int var4, int var5, int var6, long var7) {
      int var9 = -1686054347;
      var9 = ad.bd(var9, 1091007603);

      while (true) {
         double var10000;
         switch (var9) {
            case -2005781666:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("dlemrr3aioh9n", 32) ^ -2685592503437212361L);
               var9 = (1471455247) + (581464868) - 218363089
                  ^ 129621028
                  ^ 380176572;
               break;
            case -2005781665:
               nV.d(
                  (boolean)((int)169789286L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)75673183L ^ true),
                  (boolean)((int)-758976216L ^ true)
               );
               ja.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fq29fr99ftavp", 32) ^ -4805288187662521351L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2gogekbdpu0vi", 32) ^ -7524935934750555150L)
               );
               var9 = Math.max((1886187944) * (-1221750849), 1944565801)
                  + (-1448137828);
               continue;
            case -2005781664:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("6gjvab0vke766", 32) ^ 2891287150534794438L);
               var9 = 1471455247;
               var9 = ad.bc(var9, -1421032785);
               break;
            case -2005781663:
               if (!this.I.a()) {
                  var9 = 1496490778 / 7 - (-2075401241);
               } else {
                  var9 = ((-1668421858) - 15952470) / (8)
                     + 1706862077
                     - -792870344;
               }
               continue;
            case -2005781662:
               if (this.F(var1, var2, var3)) {
                  var9 = 1355472493;
                  var9 = ad.bb(var9, -2088456319);
               } else {
                  var9 = ((-1668421858) - 15952470) / 8
                     + 1706862077
                     - -792870344;
               }
               continue;
            case -2005781661:
            default:
               if (this.F(var4, var5, var6)) {
                  var9 = (725233022) * 416391583 * (-1582903189)
                        + (2024098434)
                        + (561111311)
                     ^ -490483901;
               } else {
                  var9 = -1420377950 / (7) + (1448378711) + 1043718057;
               }
               continue;
            case -2005781660:
               return Double.longBitsToDouble(Long.parseUnsignedLong("r7kbf3k409c0", 32) ^ 5587431639115376000L);
            case -2005781659:
               if (this.I.c(var7)) {
                  var9 = -1067898543;
                  var9 = ad.ba(var9, 270639017);
               } else {
                  var9 = ((-1668421858) - (15952470)) / 8
                     + (1706862077)
                     - -792870344;
               }
               continue;
         }

         while (true) {
            switch (var9) {
               case 2085210874:
               default:
                  return var10000;
               case 2085210875:
                  ua.y(
                     Double.longBitsToDouble(Long.parseUnsignedLong("cpserlm6mjfll", 32) ^ 8287146327786766005L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3q9s981t4o73b", 32) ^ 9018327688855428203L)
                  );
                  wg.a();
                  var9 = -973814086;
                  var9 = ad.aZ(var9, -1251932178);
            }
         }
      }
   }

   private boolean F(int var1, int var2, int var3) {
      int var4 = -2109352546;
      var4 = ad.C(var4, -769387008);

      while (true) {
         int var10000;
         switch (var4) {
            case -529305149:
               var10000 = 0;
               var4 = 660033858;
               var4 = ad.B(var4, 1759131908);
               break;
            case -529305148:
               throw null;
            case -529305147:
               if ((this.L.c(var1, var2 + 1, var3) & (16)) != 0) {
                  var4 = -1102784367;
                  var4 = ad.z(var4, -1208651805);
               } else {
                  var4 = 1297397230;
                  var4 = ad.y(var4, -358957436);
               }
               continue;
            case -529305146:
               var10000 = 1;
               var4 = 660033858;
               var4 = ad.A(var4, -224570177);
               break;
            case -529305145:
            default:
               if ((this.L.c(var1, var2, var3) & 16) == 0) {
                  var4 = -416171649;
                  var4 = ad.x(var4, -1526566309);
               } else {
                  var4 = -1102784367;
                  var4 = ad.w(var4, 1636693944);
               }
               continue;
         }

         switch (var4) {
            case -1929733723:
            default:
               return (boolean)var10000;
            case -1929733722:
               throw null;
         }
      }
   }

   private boolean G(int var1, int var2, int var3) {
      int var4 = -1632736854;
      var4 = ad.d(var4, -523198711);

      int var10000;
      label20:
      while (true) {
         switch (var4) {
            case -768600140:
            default:
               if ((this.L.c(var1, var2 + (1), var3) & 16) != 0) {
                  var4 = -1416027481 / 10 / 2 - (1104787248)
                     ^ 1024523359
                     ^ 1456282394;
               } else {
                  var4 = -2066503417 - -1297903278;
               }
               break;
            case -768600139:
               var10000 = 0;
               var4 = -1823014232;
               var4 = ad.c(var4, -165150121);
               break label20;
            case -768600138:
               com.nnpg.aliceclient.access.b.p.k(10, 13);
               var4 = -711766851;
               var4 = ad.a(var4, -266465092);
               break;
            case -768600137:
               var10000 = 1;
               var4 = -1823014232;
               var4 = ad.b(var4, 1406904968);
               break label20;
         }
      }

      switch (var4) {
         case -187431584:
         default:
            return (boolean)var10000;
         case -187431583:
            throw null;
      }
   }

   private boolean H(int var1, int var2, int var3) {
      int var4 = -2118910241;
      var4 = ad.dG(var4, 542726365);

      int var10000;
      label20:
      while (true) {
         switch (var4) {
            case 1006986530:
            default:
               if ((this.L.c(var1, var2, var3) & (7)) == 2) {
                  var4 = (((-1006473910) + 2129753631) / 4 ^ 55776307)
                     + -1250730342
                     + (1923226016);
               } else {
                  var4 = 1699507157 - 1815190445 ^ 1731325674 ^ -1574020122;
               }
               break;
            case 1006986531:
               var10000 = 1;
               var4 = 149115197;
               var4 = ad.dF(var4, 482684912);
               break label20;
            case 1006986532:
               var10000 = 0;
               var4 = Math.max(149115197 + (-2020961209), -377706878)
                     * (-477823131)
                  ^ -942782649
                  ^ 575773532;
               break label20;
            case 1006986533:
               wa.b(Double.longBitsToDouble(Long.parseUnsignedLong("8gn7d5kupqrb6", 32) ^ 4011842146643307878L));
               lG.a();
               var4 = -712870374;
               var4 = ad.dE(var4, 846046978);
         }
      }

      switch (var4) {
         case -1936788656:
            throw null;
         case -1936788655:
         default:
            return (boolean)var10000;
      }
   }

   private boolean I(int var1, int var2, int var3) {
      int var4 = (337179987 + (-569822553) + (908682693)) / (4)
         ^ -1655451592;

      int var10000;
      label20:
      while (true) {
         switch (var4) {
            case -1757334700:
               var10000 = 0;
               var4 = -373811853;
               var4 = ad.cb(var4, 1519250840);
               break label20;
            case -1757334699:
               tn.c(-3, 10, 1, (boolean)((int)-90861022L ^ true));
               var4 = -71822114;
               var4 = ad.bZ(var4, 175941658);
               break;
            case -1757334698:
               var10000 = 1;
               var4 = Math.max(
                     Math.max(-373811853 * (-594156203), 488448511), 1229301823
                  )
                  - 945505781
                  + -663781795;
               break label20;
            case -1757334697:
            default:
               if ((this.L.c(var1, var2, var3) & (7)) == 0) {
                  var4 = 11920752;
                  var4 = ad.ca(var4, -17625142);
               } else {
                  var4 = ((-2079576219) / 10 ^ 2033118694)
                        * -979298263
                        * (1235720025)
                     + -497915225;
               }
         }
      }

      switch (var4) {
         case -379985754:
            throw null;
         case -379985753:
         default:
            return (boolean)var10000;
      }
   }

   private boolean J(int var1, int var2, int var3) {
      return this.L.e(var1, var2, var3);
   }

   private boolean K(int var1, int var2, int var3) {
      int var4 = -1564228368;
      var4 = ad.dN(var4, -1839227408);

      while (true) {
         int var10000;
         switch (var4) {
            case 1942106852:
            default:
               if (var2 <= -64) {
                  var4 = (-1690210983) / 14 ^ -1961893357;
               } else {
                  var4 = -1474649181;
                  var4 = ad.dJ(var4, 1826236660);
               }
               continue;
            case 1942106853:
               if ((this.L.c(var1, var2 - 1, var3) & (8)) != 0) {
                  var4 = -571529310;
                  var4 = ad.dL(var4, -571222517);
               } else {
                  var4 = -1065653269;
                  var4 = ad.dK(var4, 185504322);
               }
               continue;
            case 1942106854:
               return (boolean)((int)131865193L ^ true);
            case 1942106855:
               var10000 = 1;
               var4 = 2070420268;
               var4 = ad.dM(var4, 1625139651);
               break;
            case 1942106856:
               af.a();
               eJ.k(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1065353216));
               var4 = 1682341941;
               var4 = ad.dH(var4, -1992490385);
               continue;
            case 1942106857:
               var10000 = 0;
               var4 = (2070420268 ^ 1161986791 ^ -1967667290) - -57612306;
         }

         while (true) {
            switch (var4) {
               case -1207142786:
                  NukerBridge.keepsBreaking();
                  var4 = 1517214348;
                  var4 = ad.dI(var4, -201087912);
                  break;
               case -1207142785:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   private boolean L(int var1, int var2, int var3) {
      int var8 = -1860083658;
      var8 = ad.v(var8, -385565435);
      switch (var8) {
         case 79008722:
            GrimCombatCoordinator.observedServerSlot();
            return (boolean)((int)-319267103L ^ true);
         case 79008723:
         default:
            int var4 = 0;
            var8 = -1009959445;
            var8 = ad.e(var8, 2054228283);

            label101:
            while (true) {
               int var5;
               int var6;
               switch (var8) {
                  case 762599231:
                     var5 = var1 + a[var4];
                     var6 = var3 + b[var4];
                     if (this.J(var5, var2, var6)) {
                        var8 = 2020139514;
                        var8 = ad.g(var8, 152377678);
                     } else {
                        var8 = (2113020184) / 2 - (-1351917773);
                     }
                     break;
                  case 762599232:
                     throw null;
                  case 762599233:
                  default:
                     if (var4 < 4) {
                        var8 = -1516617950;
                        var8 = ad.f(var8, 1864287264);
                     } else {
                        var8 = -834843846 + (-598557554) - 2147445139 - (-48478477);
                     }
                     continue;
                  case 762599234:
                     return (boolean)(1);
               }

               label95:
               while (true) {
                  switch (var8) {
                     case -1886539431:
                        if (this.J(var5, var2 + (1), var6)) {
                           var8 = 2022458345;
                           var8 = ad.i(var8, -1835933489);
                        } else {
                           var8 = 232020150;
                           var8 = ad.h(var8, -2109095206);
                        }
                        break;
                     case -1886539430:
                        if (this.H(var5, var2 + 1, var6)) {
                           var8 = 415652799;
                           var8 = ad.n(var8, -427656082);
                        } else {
                           var8 = -2090021101;
                           var8 = ad.m(var8, -1006512165);
                        }
                        break;
                     case -1886539429:
                        if (this.H(var5, var2, var6)) {
                           var8 = 882361783;
                           var8 = ad.l(var8, 1146494555);
                        } else {
                           var8 = -2090021101;
                           var8 = ad.k(var8, -1747158145);
                        }
                        break;
                     case -1886539428:
                        throw null;
                     case -1886539427:
                        int var7 = 1;
                        var8 = 758136507;
                        var8 = ad.o(var8, -129913947);

                        while (true) {
                           switch (var8) {
                              case -316252481:
                                 return (boolean)(0);
                              case -316252480:
                              default:
                                 if (var7 > this.K.a()) {
                                    var8 = -2090021101;
                                    var8 = ad.p(var8, -2010050566);
                                    continue label95;
                                 }

                                 var8 = 1218564189;
                                 var8 = ad.q(var8, -1958457849);
                                 break;
                              case -316252479:
                                 var8 = -2090021101;
                                 var8 = ad.t(var8, -932270955);
                                 continue label95;
                              case -316252478:
                                 throw null;
                              case -316252477:
                                 var7++;
                                 var8 = 758136507;
                                 var8 = ad.u(var8, 316298599);
                                 break;
                              case -316252476:
                                 if (this.J(var5, var2 - var7, var6)) {
                                    var8 = 1095040088 ^ -1517510299 ^ 166593410;
                                 } else {
                                    var8 = -348794778
                                       + 1463292726
                                       - (1430750425);
                                 }
                                 break;
                              case -316252475:
                                 if (!this.H(var5, var2 - var7, var6)) {
                                    var8 = 653001629;
                                    var8 = ad.s(var8, -1637984655);
                                 } else {
                                    var8 = 1704720580;
                                    var8 = ad.r(var8, 1753309781);
                                 }
                           }
                        }
                     case -1886539426:
                        var4++;
                        var8 = -1009959445 + 1003343524 ^ -958878311 ^ 339211863;
                        continue label101;
                     case -1886539425:
                        if (this.H(var1, var2 + (2), var3)) {
                           var8 = (1621171108) * (-1491551877)
                              - (232733206)
                              - (-799743915);
                        } else {
                           var8 = 232020150;
                           var8 = ad.j(var8, 354850948);
                        }
                        break;
                     case -1886539424:
                     default:
                        return (boolean)(0);
                     case -1886539423:
                        return (boolean)((int)-1092995077L ^ true);
                  }
               }
            }
      }
   }

   public static long M(int var0, int var1, int var2) {
      return (var0 & (Long.parseUnsignedLong("cvlp1p8frsklh", 32) ^ -3470267835924501170L)) << (38)
         | (var2 & (Long.parseUnsignedLong("eqvfo7ti7vb6s", 32) ^ -1333636963428707549L)) << 12
         | var1 & (Long.parseUnsignedLong("9nqri58kbgdsi", 32) ^ -7211544852906362771L);
   }

   public static long N(BlockPos var0) {
      return M(var0.getX(), var0.getY(), var0.getZ());
   }

   public static BlockPos O(long var0) {
      return new BlockPos(
         (int)(var0 >> (38)),
         (int)(var0 << 52 >> (52)),
         (int)(var0 << (26) >> 38)
      );
   }

   private static int P(long var0) {
      var0 ^= var0 >>> (33);
      var0 *= Long.parseUnsignedLong("btcd783vkh8a4", 32) ^ 4746803452185488777L;
      var0 ^= var0 >>> (33);
      var0 *= Long.parseUnsignedLong("4pgv8m5o2cikv", 32) ^ -8643162708320737588L;
      var0 ^= var0 >>> (33);
      return (int)var0;
   }

   private static long[] Q(int var0) {
      long[] var1 = new long[var0];
      Arrays.fill(var1, Long.parseUnsignedLong("90f3glr07mad1", 32) ^ 1169933899065403809L);
      return var1;
   }

   static {
int[] var10000 = new int[4];
      var10000[0] = 1;
      var10000[1] = -1;
      var10000[2] = 0;
      var10000[3] = 0;
      a = var10000;
      var10000 = new int[4];
      var10000[0] = 0;
      var10000[1] = 0;
      var10000[2] = 1;
      var10000[3] = -1;
      b = var10000;
   }

}
