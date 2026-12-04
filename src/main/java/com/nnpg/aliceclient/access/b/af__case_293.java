package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.item.Item;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public final class af {
   public static final String[] a;
   public static final String[] b;
   public static final int c = 0;
   public static final int d = 8;
   public static final int e = 9;
   public static final int f = 35;
   private static final ArrayDeque<mU> g = new ArrayDeque<>();
   private static final Set<Integer> h = ConcurrentHashMap.newKeySet();
   private static final ThreadLocal<Boolean> i = ThreadLocal.withInitial(() -> Boolean.valueOf((boolean)(0)));
   private static final long j = 30000L;
   private static int k;
   private static volatile boolean l;
private af() {
   }

   public static int a() {
      int var5;
      int var10000;
      var5 = 1728104589;
      var5 = km.aq(var5, 1523403881);
      label21:
      switch (var5) {
         case -112189625:
         default:
            int var0 = GrimCombatCoordinator.observedServerSlot();
            if (var0 >= 0) {
               var5 = ((1650089089) * (1277795019) - 265165653)
                     / (12)
                     / 7
                  + (-892135542);
            } else {
               var5 = 1862906195 + (1560328980);
            }

            switch (var5) {
               case -871732122:
                  throw null;
               case -871732121:
                  var10000 = k;
                  var5 = 114762063;
                  var5 = km.ap(var5, -402920645);
                  break label21;
               case -871732120:
               default:
                  var10000 = var0;
                  var5 = 114762063;
                  var5 = km.ao(var5, -1593985533);
                  break label21;
            }
         case -112189624:
            throw null;
      }

      while (true) {
         switch (var5) {
            case -224543098:
            default:
               return var10000;
            case -224543097:
               oy.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ei4k3dkf9bslc", 32) ^ 2969705508985238188L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("as1blekhsj45e", 32) ^ -1295500171827113810L),
                  Float.intBitsToFloat(0),
                  (boolean)((int)905797857L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fc8a93r24ab9", 32) ^ 554235537626638697L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("97fkr8586nu9", 32) ^ -4936520399211765815L),
                  Float.intBitsToFloat(1065353216),
                  (boolean)((int)-5124672L ^ true)
               );
               jA.l(9);
               var5 = 1389261804;
               var5 = km.an(var5, -1075754807);
         }
      }
   }

   public static void b(int var0) {
      k = var0;
   }

   public static void c(int var0) {
      h.add(var0);
   }

   public static void d(int var0) {
      h.remove(var0);
   }

   public static boolean e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc -1194080105
      // 002: i2l
      // 003: ldc 1063372717
      // 005: i2l
      // 006: lxor
      // 007: l2i
      // 008: ldc 956635932
      // 00a: i2l
      // 00b: ldc 1388520318
      // 00d: i2l
      // 00e: lxor
      // 00f: l2i
      // 010: invokestatic java/lang/Math.max (II)I
      // 013: ldc 511904798
      // 015: i2l
      // 016: ldc -156760741
      // 018: i2l
      // 019: lxor
      // 01a: l2i
      // 01b: imul
      // 01c: ldc 493644383
      // 01e: i2l
      // 01f: ldc 1410596071
      // 021: i2l
      // 022: lxor
      // 023: l2i
      // 024: ixor
      // 025: istore 4
      // 027: goto 161
      // 02a: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 02d: dup
      // 02e: astore 0
      // 02f: monitorenter
      // 030: goto 38e
      // 033: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 036: invokevirtual java/util/ArrayDeque.iterator ()Ljava/util/Iterator;
      // 039: astore 1
      // 03a: goto 3aa
      // 03d: aload 1
      // 03e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 043: ifeq 3cb
      // 046: goto 40b
      // 049: nop
      // 04a: ldc2_w -1206935001
      // 04d: l2i
      // 04e: ldc 1206935000
      // 050: ixor
      // 051: ldc2_w -1401343496
      // 054: l2i
      // 055: ldc -1401343494
      // 057: ixor
      // 058: ldc2_w 1767908699
      // 05b: l2i
      // 05c: ldc 1767908699
      // 05e: ixor
      // 05f: ldc2_w -903370493
      // 062: l2i
      // 063: ldc -903370493
      // 065: ixor
      // 066: ldc2_w 33933742
      // 069: l2i
      // 06a: ldc 33933743
      // 06c: ixor
      // 06d: ldc -2104261701
      // 06f: i2l
      // 070: ldc -2104261702
      // 072: i2l
      // 073: lxor
      // 074: l2i
      // 075: ldc2_w 1041701836
      // 078: l2i
      // 079: ldc -1041701837
      // 07b: ixor
      // 07c: ldc 261130064
      // 07e: i2l
      // 07f: ldc 261130066
      // 081: i2l
      // 082: lxor
      // 083: l2i
      // 084: ldc2_w 2014759723
      // 087: l2i
      // 088: ldc 2014759721
      // 08a: ixor
      // 08b: ldc2_w -1659198435
      // 08e: l2i
      // 08f: ldc -1659198435
      // 091: ixor
      // 092: ldc -2006486617
      // 094: i2l
      // 095: ldc -2006486617
      // 097: i2l
      // 098: lxor
      // 099: l2i
      // 09a: ldc -1698597362
      // 09c: i2l
      // 09d: ldc -1698597362
      // 09f: i2l
      // 0a0: lxor
      // 0a1: l2i
      // 0a2: ldc2_w 1500109207
      // 0a5: l2i
      // 0a6: ldc -1500115981
      // 0a8: ixor
      // 0a9: ldc2_w 127323068
      // 0ac: l2i
      // 0ad: ldc 127323069
      // 0af: ixor
      // 0b0: ldc2_w -1135261101
      // 0b3: l2i
      // 0b4: ldc -1135261165
      // 0b6: ixor
      // 0b7: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0ba: bipush 84
      // 0bc: aaload
      // 0bd: bipush 32
      // 0bf: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0c2: ldc2_w -4281977686842842621
      // 0c5: lxor
      // 0c6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0c9: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0cc: bipush 80
      // 0ce: aaload
      // 0cf: bipush 32
      // 0d1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0d4: ldc2_w 4779991250518787123
      // 0d7: lxor
      // 0d8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0db: ldc2_w -749831265
      // 0de: l2i
      // 0df: ldc_w -749831265
      // 0e2: ixor
      // 0e3: ldc2_w 1214944905
      // 0e6: l2i
      // 0e7: ldc_w 1214945005
      // 0ea: ixor
      // 0eb: ldc2_w 1589681468
      // 0ee: l2i
      // 0ef: ldc_w 1589681468
      // 0f2: ixor
      // 0f3: ldc2_w -271662506
      // 0f6: l2i
      // 0f7: ldc_w 271662504
      // 0fa: ixor
      // 0fb: invokestatic com/nnpg/aliceclient/access/b/fH.u (IIIZIZIIIIZZIIIDDZIII)D
      // 0fe: pop2
      // 0ff: aload 1
      // 100: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 105: checkcast com/nnpg/aliceclient/access/b/mU
      // 108: astore 2
      // 109: getstatic com/nnpg/aliceclient/access/b/af.h Ljava/util/Set;
      // 10c: aload 2
      // 10d: invokevirtual com/nnpg/aliceclient/access/b/mU.a ()I
      // 110: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 113: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 118: ifeq 437
      // 11b: goto 455
      // 11e: goto 488
      // 121: ldc2_w 553292801
      // 124: l2i
      // 125: ldc_w 553292800
      // 128: ixor
      // 129: aload 0
      // 12a: monitorexit
      // 12b: goto 4a6
      // 12e: ireturn
      // 12f: aload 0
      // 130: monitorexit
      // 131: goto 4c7
      // 134: goto 4e5
      // 137: nop
      // 138: ldc_w 565964056
      // 13b: i2l
      // 13c: ldc_w -565962370
      // 13f: i2l
      // 140: lxor
      // 141: l2i
      // 142: ldc2_w 891673138
      // 145: l2i
      // 146: ldc_w 891682330
      // 149: ixor
      // 14a: invokestatic com/nnpg/aliceclient/access/b/kF.h (II)I
      // 14d: pop
      // 14e: astore 3
      // 14f: aload 0
      // 150: monitorexit
      // 151: goto 506
      // 154: aload 3
      // 155: athrow
      // 156: ldc_w -1988160474
      // 159: i2l
      // 15a: ldc_w -1988160474
      // 15d: i2l
      // 15e: lxor
      // 15f: l2i
      // 160: ireturn
      // 161: iload 4
      // 163: tableswitch -313 94450385 94450386 185 -313
      // 178: iload 4
      // 17a: tableswitch -327 -1936025924 -1936025923 269 -327
      // 190: iload 4
      // 192: tableswitch -341 295125011 295125016 -329 -60 -94 -99 -147 -341
      // 1b8: iload 4
      // 1ba: tableswitch -156 -442669912 -442669910 -156 208 -153
      // 1d4: iload 4
      // 1d6: tableswitch -168 -841764806 -841764805 198 -168
      // 1ec: iload 4
      // 1ee: tableswitch -160 1819947799 1819947800 -160 -183
      // 204: iload 4
      // 206: tableswitch -178 654428267 654428268 263 -178
      // 21c: nop
      // 21d: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 220: bipush 77
      // 222: aaload
      // 223: bipush 32
      // 225: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 228: ldc2_w -458939287717881476
      // 22b: lxor
      // 22c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 22f: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 232: bipush 81
      // 234: aaload
      // 235: bipush 32
      // 237: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 23a: ldc2_w -3930132072740499097
      // 23d: lxor
      // 23e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 241: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 244: bipush 72
      // 246: aaload
      // 247: bipush 32
      // 249: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 24c: ldc2_w -4355331217971994999
      // 24f: lxor
      // 250: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 253: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 256: bipush 76
      // 258: aaload
      // 259: bipush 32
      // 25b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 25e: ldc2_w -2760467480021774345
      // 261: lxor
      // 262: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 265: invokestatic com/nnpg/aliceclient/access/b/pG.P (DDDD)F
      // 268: pop
      // 269: ldc2_w -1737697178
      // 26c: l2i
      // 26d: ldc_w 854252760
      // 270: ixor
      // 271: istore 4
      // 273: iload 4
      // 275: ldc_w 849867709
      // 278: i2l
      // 279: ldc_w -132082252
      // 27c: i2l
      // 27d: lxor
      // 27e: l2i
      // 27f: invokestatic com/nnpg/aliceclient/access/b/km.G (II)I
      // 282: istore 4
      // 284: goto 161
      // 287: nop
      // 288: aconst_null
      // 289: athrow
      // 28a: nop
      // 28b: ldc_w -66827997
      // 28e: i2l
      // 28f: ldc_w 66827996
      // 292: i2l
      // 293: lxor
      // 294: l2i
      // 295: invokestatic com/nnpg/aliceclient/access/b/dP.d (I)Z
      // 298: pop
      // 299: goto 121
      // 29c: nop
      // 29d: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2a0: bipush 71
      // 2a2: aaload
      // 2a3: bipush 32
      // 2a5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a8: ldc2_w -2775873385893502875
      // 2ab: lxor
      // 2ac: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2af: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2b2: bipush 73
      // 2b4: aaload
      // 2b5: bipush 32
      // 2b7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ba: ldc2_w -1798676514808175320
      // 2bd: lxor
      // 2be: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2c1: ldc_w -130714983
      // 2c4: i2l
      // 2c5: ldc_w 1203073689
      // 2c8: i2l
      // 2c9: lxor
      // 2ca: l2i
      // 2cb: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2ce: bipush 1
      // 2cf: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2d2: bipush 78
      // 2d4: aaload
      // 2d5: bipush 32
      // 2d7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2da: ldc2_w 7222698048734918873
      // 2dd: lxor
      // 2de: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2e1: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2e4: bipush 82
      // 2e6: aaload
      // 2e7: bipush 32
      // 2e9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ec: ldc2_w -4833327051882704023
      // 2ef: lxor
      // 2f0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f3: ldc2_w -688112309
      // 2f6: l2i
      // 2f7: ldc_w -377733813
      // 2fa: ixor
      // 2fb: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2fe: ldc2_w -1268904340
      // 301: l2i
      // 302: ldc_w -1268904339
      // 305: ixor
      // 306: invokestatic com/nnpg/aliceclient/access/b/oy.f (DDFZDDFZ)[I
      // 309: pop
      // 30a: goto 12e
      // 30d: nop
      // 30e: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 311: bipush 74
      // 313: aaload
      // 314: bipush 32
      // 316: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 319: ldc2_w -1189683655240060780
      // 31c: lxor
      // 31d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 320: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 323: bipush 75
      // 325: aaload
      // 326: bipush 32
      // 328: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 32b: ldc2_w -8664588476958059518
      // 32e: lxor
      // 32f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 332: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 335: bipush 79
      // 337: aaload
      // 338: bipush 32
      // 33a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 33d: ldc2_w -6922135287936248654
      // 340: lxor
      // 341: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 344: ldc2_w 1964306076
      // 347: l2i
      // 348: ldc_w 1964306076
      // 34b: ixor
      // 34c: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 34f: ldc2_w 777641862
      // 352: l2i
      // 353: ldc_w -291905658
      // 356: ixor
      // 357: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 35a: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 35d: bipush 83
      // 35f: aaload
      // 360: bipush 32
      // 362: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 365: ldc2_w -8320037735798852140
      // 368: lxor
      // 369: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 36c: invokestatic com/nnpg/aliceclient/access/b/ci.p (DDDFFD)[D
      // 36f: pop
      // 370: ldc_w -987752026
      // 373: i2l
      // 374: ldc_w -1712844973
      // 377: i2l
      // 378: lxor
      // 379: l2i
      // 37a: istore 4
      // 37c: iload 4
      // 37e: ldc2_w -738344824
      // 381: l2i
      // 382: ldc_w 1472912526
      // 385: ixor
      // 386: invokestatic com/nnpg/aliceclient/access/b/km.H (II)I
      // 389: istore 4
      // 38b: goto 204
      // 38e: ldc2_w 1897502958
      // 391: l2i
      // 392: ldc_w 966421122
      // 395: ixor
      // 396: istore 4
      // 398: iload 4
      // 39a: ldc2_w -1545427128
      // 39d: l2i
      // 39e: ldc_w 1952467361
      // 3a1: ixor
      // 3a2: invokestatic com/nnpg/aliceclient/access/b/km.I (II)I
      // 3a5: istore 4
      // 3a7: goto 178
      // 3aa: ldc2_w 1576227631
      // 3ad: l2i
      // 3ae: ldc_w -1603530919
      // 3b1: ixor
      // 3b2: ldc2_w 6219275
      // 3b5: l2i
      // 3b6: ldc_w 1433880637
      // 3b9: ixor
      // 3ba: isub
      // 3bb: ldc_w -2089753721
      // 3be: i2l
      // 3bf: ldc_w -363761057
      // 3c2: i2l
      // 3c3: lxor
      // 3c4: l2i
      // 3c5: iadd
      // 3c6: istore 4
      // 3c8: goto 190
      // 3cb: ldc2_w 991128224
      // 3ce: l2i
      // 3cf: ldc_w -203684967
      // 3d2: ixor
      // 3d3: ldc_w -790917880
      // 3d6: i2l
      // 3d7: ldc_w -1650620772
      // 3da: i2l
      // 3db: lxor
      // 3dc: l2i
      // 3dd: isub
      // 3de: ldc2_w 1868620972
      // 3e1: l2i
      // 3e2: ldc_w 1100723733
      // 3e5: ixor
      // 3e6: imul
      // 3e7: ldc2_w 52417868
      // 3ea: l2i
      // 3eb: ldc_w 1824990847
      // 3ee: ixor
      // 3ef: imul
      // 3f0: ldc_w -171182015
      // 3f3: i2l
      // 3f4: ldc_w -171182012
      // 3f7: i2l
      // 3f8: lxor
      // 3f9: l2i
      // 3fa: idiv
      // 3fb: ldc_w -1752611068
      // 3fe: i2l
      // 3ff: ldc_w 1769411910
      // 402: i2l
      // 403: lxor
      // 404: l2i
      // 405: iadd
      // 406: istore 4
      // 408: goto 190
      // 40b: ldc_w -1045646097
      // 40e: i2l
      // 40f: ldc_w -2133000039
      // 412: i2l
      // 413: lxor
      // 414: l2i
      // 415: ldc2_w -2118686037
      // 418: l2i
      // 419: ldc_w 1720232616
      // 41c: ixor
      // 41d: ixor
      // 41e: ldc2_w -756919439
      // 421: l2i
      // 422: ldc_w -2142299388
      // 425: ixor
      // 426: invokestatic java/lang/Math.max (II)I
      // 429: ldc2_w 1592362629
      // 42c: l2i
      // 42d: ldc_w -536841945
      // 430: ixor
      // 431: iadd
      // 432: istore 4
      // 434: goto 190
      // 437: ldc_w -992075430
      // 43a: ldc_w -1119819095
      // 43d: i2l
      // 43e: ldc_w -1119819098
      // 441: i2l
      // 442: lxor
      // 443: l2i
      // 444: idiv
      // 445: ldc_w 2093969931
      // 448: i2l
      // 449: ldc_w 1700583847
      // 44c: i2l
      // 44d: lxor
      // 44e: l2i
      // 44f: ixor
      // 450: istore 4
      // 452: goto 1b8
      // 455: ldc_w 2066106885
      // 458: i2l
      // 459: ldc_w 1783935245
      // 45c: i2l
      // 45d: lxor
      // 45e: l2i
      // 45f: ldc2_w 1451834064
      // 462: l2i
      // 463: ldc_w -2031730307
      // 466: ixor
      // 467: ixor
      // 468: ldc2_w -994429473
      // 46b: l2i
      // 46c: ldc_w 965064018
      // 46f: ixor
      // 470: imul
      // 471: ldc2_w 1390987649
      // 474: l2i
      // 475: ldc_w -1676758062
      // 478: ixor
      // 479: ixor
      // 47a: ldc2_w -574801234
      // 47d: l2i
      // 47e: ldc_w -376404316
      // 481: ixor
      // 482: isub
      // 483: istore 4
      // 485: goto 1b8
      // 488: ldc2_w -2015549839
      // 48b: l2i
      // 48c: ldc_w 2051176967
      // 48f: ixor
      // 490: istore 4
      // 492: iload 4
      // 494: ldc_w -454898429
      // 497: i2l
      // 498: ldc_w -1211580917
      // 49b: i2l
      // 49c: lxor
      // 49d: l2i
      // 49e: invokestatic com/nnpg/aliceclient/access/b/km.J (II)I
      // 4a1: istore 4
      // 4a3: goto 190
      // 4a6: ldc2_w 1365734302
      // 4a9: l2i
      // 4aa: ldc_w 1522511503
      // 4ad: ixor
      // 4ae: ldc2_w -2003492184
      // 4b1: l2i
      // 4b2: ldc_w -2003492179
      // 4b5: ixor
      // 4b6: idiv
      // 4b7: ldc_w 427101076
      // 4ba: i2l
      // 4bb: ldc_w 771746294
      // 4be: i2l
      // 4bf: lxor
      // 4c0: l2i
      // 4c1: isub
      // 4c2: istore 4
      // 4c4: goto 1d4
      // 4c7: ldc2_w -892731898
      // 4ca: l2i
      // 4cb: ldc_w -1336601110
      // 4ce: ixor
      // 4cf: istore 4
      // 4d1: iload 4
      // 4d3: ldc_w -1320336081
      // 4d6: i2l
      // 4d7: ldc_w -1279710683
      // 4da: i2l
      // 4db: lxor
      // 4dc: l2i
      // 4dd: invokestatic com/nnpg/aliceclient/access/b/km.K (II)I
      // 4e0: istore 4
      // 4e2: goto 190
      // 4e5: ldc2_w -1431847555
      // 4e8: l2i
      // 4e9: ldc_w -1717907848
      // 4ec: ixor
      // 4ed: ldc2_w -685498201
      // 4f0: l2i
      // 4f1: ldc_w -606828093
      // 4f4: ixor
      // 4f5: iadd
      // 4f6: ldc_w -279220248
      // 4f9: i2l
      // 4fa: ldc_w 1043483715
      // 4fd: i2l
      // 4fe: lxor
      // 4ff: l2i
      // 500: iadd
      // 501: istore 4
      // 503: goto 190
      // 506: ldc_w 1517618223
      // 509: i2l
      // 50a: ldc_w 159686459
      // 50d: i2l
      // 50e: lxor
      // 50f: l2i
      // 510: istore 4
      // 512: iload 4
      // 514: ldc_w 201750057
      // 517: i2l
      // 518: ldc_w -1440062432
      // 51b: i2l
      // 51c: lxor
      // 51d: l2i
      // 51e: invokestatic com/nnpg/aliceclient/access/b/km.L (II)I
      // 521: istore 4
      // 523: goto 204
      // 526: ldc2_w -381821708
      // 529: l2i
      // 52a: ldc_w 737997001
      // 52d: ixor
      // 52e: ldc_w 1280704234
      // 531: i2l
      // 532: ldc_w 885440040
      // 535: i2l
      // 536: lxor
      // 537: l2i
      // 538: iadd
      // 539: ldc2_w 597723615
      // 53c: l2i
      // 53d: ldc_w 310726599
      // 540: ixor
      // 541: iadd
      // 542: istore 4
      // 544: goto 1ec
      // try (34 -> 42): 604 null
      // try (145 -> 164): 604 null
      // try (165 -> 168): 604 null
      // try (182 -> 186): 604 null
   }

   public static boolean f() {
      return i.get();
   }

   private static int g() {
      int var0 = 1799528762;
      var0 = km.P(var0, 1783279006);

      int var10000;
      label24:
      while (true) {
         switch (var0) {
            case -1183420317:
            default:
               if (C.a.player == null) {
                  var0 = -111421777;
                  var0 = km.N(var0, -206590731);
               } else {
                  var0 = 1095770841;
                  var0 = km.M(var0, 54475756);
               }
               break;
            case -1183420316:
               var10000 = a();
               var0 = 2098392207;
               var0 = km.O(var0, -325687028);
               break label24;
            case -1183420315:
               var10000 = C.a.player.getInventory().getSelectedSlot();
               var0 = 1959736649 / 16 * 2068072609
                  ^ 1000785061;
               break label24;
            case -1183420314:
               ev.e((boolean)((int)1678541396L ^ true), 100);
               var0 = Math.max(Math.max(-783181856, 160396321), -1310239071)
                  - (443266887)
                  - 1092970711;
         }
      }

      while (true) {
         switch (var0) {
            case 25322353:
            default:
               return var10000;
            case 25322354:
               aX.e(
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(1056964608)
               );
               var0 = Math.max(
                        1626138507 / (5) + 1984664414, -1989078651
                     )
                     / (5)
                  ^ 1113208086;
         }
      }
   }

   public static void h() {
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
      // 000: ldc_w 242010413
      // 003: i2l
      // 004: ldc_w 15672710
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 4
      // 00c: iload 4
      // 00e: ldc_w 269349846
      // 011: i2l
      // 012: ldc_w -84564113
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/km.aU (II)I
      // 01b: istore 4
      // 01d: goto 120
      // 020: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 023: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 026: ifnonnull 43b
      // 029: goto 457
      // 02c: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 02f: dup
      // 030: astore 0
      // 031: monitorenter
      // 032: goto 46e
      // 035: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 038: invokevirtual java/util/ArrayDeque.clear ()V
      // 03b: aload 0
      // 03c: monitorexit
      // 03d: goto 4a9
      // 040: goto 4c7
      // 043: astore 1
      // 044: aload 0
      // 045: monitorexit
      // 046: goto 4e7
      // 049: aload 1
      // 04a: athrow
      // 04b: getstatic com/nnpg/aliceclient/access/b/af.h Ljava/util/Set;
      // 04e: invokeinterface java/util/Set.clear ()V 1
      // 053: ldc_w 1861791846
      // 056: i2l
      // 057: ldc_w 1861791846
      // 05a: i2l
      // 05b: lxor
      // 05c: l2i
      // 05d: putstatic com/nnpg/aliceclient/access/b/af.l Z
      // 060: return
      // 061: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 064: getfield net/minecraft/client/MinecraftClient.options Lnet/minecraft/client/option/GameOptions;
      // 067: getfield net/minecraft/client/option/GameOptions.useKey Lnet/minecraft/client/option/KeyBinding;
      // 06a: invokevirtual net/minecraft/client/option/KeyBinding.isPressed ()Z
      // 06d: ifne 513
      // 070: goto 52f
      // 073: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 076: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 079: invokevirtual net/minecraft/client/network/ClientPlayerEntity.isUsingItem ()Z
      // 07c: ifeq 54d
      // 07f: goto 584
      // 082: ldc_w -1576778445
      // 085: i2l
      // 086: ldc_w -1576778446
      // 089: i2l
      // 08a: lxor
      // 08b: l2i
      // 08c: goto 5a2
      // 08f: ldc2_w -599680041
      // 092: l2i
      // 093: ldc_w -599680041
      // 096: ixor
      // 097: goto 5c0
      // 09a: istore 0
      // 09b: iload 0
      // 09c: ifne 5dc
      // 09f: goto 5f8
      // 0a2: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 0a5: getfield net/minecraft/client/MinecraftClient.options Lnet/minecraft/client/option/GameOptions;
      // 0a8: getfield net/minecraft/client/option/GameOptions.attackKey Lnet/minecraft/client/option/KeyBinding;
      // 0ab: invokevirtual net/minecraft/client/option/KeyBinding.isPressed ()Z
      // 0ae: ifeq 616
      // 0b1: goto 648
      // 0b4: invokestatic com/nnpg/aliceclient/access/b/af.i ()V
      // 0b7: goto 672
      // 0ba: iload 0
      // 0bb: ifeq 69e
      // 0be: goto 6bf
      // 0c1: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 0c4: dup
      // 0c5: astore 1
      // 0c6: monitorenter
      // 0c7: goto 6eb
      // 0ca: invokestatic com/nnpg/aliceclient/access/b/af.l ()V
      // 0cd: aload 1
      // 0ce: monitorexit
      // 0cf: goto 707
      // 0d2: goto 743
      // 0d5: astore 2
      // 0d6: aload 1
      // 0d7: monitorexit
      // 0d8: goto 75a
      // 0db: aload 2
      // 0dc: athrow
      // 0dd: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 0e0: dup
      // 0e1: astore 1
      // 0e2: monitorenter
      // 0e3: goto 77d
      // 0e6: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 0e9: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/nnpg/aliceclient/access/b/af.D (Lcom/nnpg/aliceclient/access/b/mU;)Z, (Lcom/nnpg/aliceclient/access/b/mU;)Z ]
      // 0ee: invokevirtual java/util/ArrayDeque.removeIf (Ljava/util/function/Predicate;)Z
      // 0f1: ifeq 7c1
      // 0f4: goto 7ed
      // 0f7: invokestatic com/nnpg/aliceclient/access/b/af.k ()V
      // 0fa: goto 809
      // 0fd: iload 0
      // 0fe: ifne 827
      // 101: goto 84a
      // 104: invokestatic com/nnpg/aliceclient/access/b/af.k ()V
      // 107: goto 86a
      // 10a: aload 1
      // 10b: monitorexit
      // 10c: goto 88d
      // 10f: goto 8ab
      // 112: astore 3
      // 113: aload 1
      // 114: monitorexit
      // 115: goto 8c9
      // 118: nop
      // 119: invokestatic com/nnpg/aliceclient/access/b/qN.a ()Z
      // 11c: pop
      // 11d: aload 3
      // 11e: athrow
      // 11f: return
      // 120: iload 4
      // 122: tableswitch -258 857416222 857416228 -160 -258 -175 -147 -193 -246 318
      // 14c: iload 4
      // 14e: tableswitch -281 -625469902 -625469899 -270 -281 -259 277
      // 16c: iload 4
      // 16e: tableswitch -299 -1466843066 -1466843065 246 -299
      // 184: iload 4
      // 186: tableswitch -317 1811450882 1811450883 226 -317
      // 19c: iload 4
      // 19e: tableswitch -260 348343725 348343726 323 -260
      // 1b4: iload 4
      // 1b6: tableswitch -276 -1512048226 -1512048221 -245 -217 354 -252 -258 -276
      // 1dc: iload 4
      // 1de: tableswitch -276 683745396 683745405 -191 -276 -218 -207 -212 -268 -225 472 -248 -231
      // 214: iload 4
      // 216: tableswitch -321 1244821531 1244821533 -260 -321 421
      // 230: iload 4
      // 232: tableswitch -343 115841695 115841696 395 -343
      // 248: iload 4
      // 24a: tableswitch -301 -2136370704 -2136370703 -306 -301
      // 260: nop
      // 261: aconst_null
      // 262: athrow
      // 263: return
      // 264: nop
      // 265: pop
      // 266: aconst_null
      // 267: athrow
      // 268: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 26b: bipush 10
      // 26d: aaload
      // 26e: bipush 32
      // 270: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 273: ldc2_w 747881372288060455
      // 276: lxor
      // 277: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 27a: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 27d: bipush 13
      // 27f: aaload
      // 280: bipush 32
      // 282: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 285: ldc2_w 3371875144648740680
      // 288: lxor
      // 289: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 28c: ldc_w 944453177
      // 28f: i2l
      // 290: ldc_w 2037069369
      // 293: i2l
      // 294: lxor
      // 295: l2i
      // 296: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 299: ldc_w -962750450
      // 29c: i2l
      // 29d: ldc_w -962750450
      // 2a0: i2l
      // 2a1: lxor
      // 2a2: l2i
      // 2a3: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2a6: bipush 9
      // 2a8: aaload
      // 2a9: bipush 32
      // 2ab: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2ae: ldc2_w 1640025725413694838
      // 2b1: lxor
      // 2b2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2b5: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 2b8: bipush 11
      // 2ba: aaload
      // 2bb: bipush 32
      // 2bd: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c0: ldc2_w 7512868322541586129
      // 2c3: lxor
      // 2c4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2c7: ldc2_w -769273621
      // 2ca: l2i
      // 2cb: ldc_w 1839583467
      // 2ce: ixor
      // 2cf: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2d2: ldc_w 1250300059
      // 2d5: i2l
      // 2d6: ldc_w 1250300058
      // 2d9: i2l
      // 2da: lxor
      // 2db: l2i
      // 2dc: invokestatic com/nnpg/aliceclient/access/b/oy.k (DDFZDDFZ)[I
      // 2df: pop
      // 2e0: return
      // 2e1: nop
      // 2e2: ldc_w 1109143266
      // 2e5: i2l
      // 2e6: ldc_w 1109143266
      // 2e9: i2l
      // 2ea: lxor
      // 2eb: l2i
      // 2ec: ldc2_w 2053393815
      // 2ef: l2i
      // 2f0: ldc_w 2053393821
      // 2f3: ixor
      // 2f4: invokestatic com/nnpg/aliceclient/access/b/ow.x (II)D
      // 2f7: pop2
      // 2f8: ldc_w 334156019
      // 2fb: i2l
      // 2fc: ldc_w 1307141480
      // 2ff: i2l
      // 300: lxor
      // 301: l2i
      // 302: istore 4
      // 304: iload 4
      // 306: ldc_w -98824766
      // 309: i2l
      // 30a: ldc_w -1453932972
      // 30d: i2l
      // 30e: lxor
      // 30f: l2i
      // 310: invokestatic com/nnpg/aliceclient/access/b/km.aB (II)I
      // 313: istore 4
      // 315: goto 19c
      // 318: nop
      // 319: invokestatic com/nnpg/aliceclient/bridge/AutoReconnectBridge.reconnect ()V
      // 31c: ldc_w -1887923799
      // 31f: i2l
      // 320: ldc_w -1887923799
      // 323: i2l
      // 324: lxor
      // 325: l2i
      // 326: ldc_w -612582024
      // 329: i2l
      // 32a: ldc_w -612582024
      // 32d: i2l
      // 32e: lxor
      // 32f: l2i
      // 330: ldc2_w -834568146
      // 333: l2i
      // 334: ldc_w -834568145
      // 337: ixor
      // 338: ldc2_w 894008828
      // 33b: l2i
      // 33c: ldc_w 894008828
      // 33f: ixor
      // 340: ldc_w -2075117621
      // 343: i2l
      // 344: ldc_w -2075117621
      // 347: i2l
      // 348: lxor
      // 349: l2i
      // 34a: bipush 1
      // 34b: ldc2_w -969920287
      // 34e: l2i
      // 34f: ldc_w -969920287
      // 352: ixor
      // 353: ldc_w -1032064217
      // 356: i2l
      // 357: ldc_w -1032064218
      // 35a: i2l
      // 35b: lxor
      // 35c: l2i
      // 35d: ldc_w -1364860714
      // 360: i2l
      // 361: ldc_w -1364860714
      // 364: i2l
      // 365: lxor
      // 366: l2i
      // 367: ldc2_w -1424546821
      // 36a: l2i
      // 36b: ldc_w -1424546821
      // 36e: ixor
      // 36f: ldc_w 1623380323
      // 372: i2l
      // 373: ldc_w 1623380322
      // 376: i2l
      // 377: lxor
      // 378: l2i
      // 379: ldc_w 1092872623
      // 37c: i2l
      // 37d: ldc_w 1092872622
      // 380: i2l
      // 381: lxor
      // 382: l2i
      // 383: ldc2_w 192217645
      // 386: l2i
      // 387: ldc_w 192217644
      // 38a: ixor
      // 38b: ldc2_w -58285200
      // 38e: l2i
      // 38f: ldc_w -58285199
      // 392: ixor
      // 393: ldc_w 722247611
      // 396: i2l
      // 397: ldc_w 722247610
      // 39a: i2l
      // 39b: lxor
      // 39c: l2i
      // 39d: ldc2_w -675898367
      // 3a0: l2i
      // 3a1: ldc_w -675898367
      // 3a4: ixor
      // 3a5: ldc_w -2033149912
      // 3a8: i2l
      // 3a9: ldc_w -2033149911
      // 3ac: i2l
      // 3ad: lxor
      // 3ae: l2i
      // 3af: invokestatic com/nnpg/aliceclient/access/b/rW.g (ZZZZZZZZZZZZZZZZZ)I
      // 3b2: pop
      // 3b3: goto 0dd
      // 3b6: invokestatic com/nnpg/aliceclient/access/b/gQ.g ()I
      // 3b9: pop
      // 3ba: return
      // 3bb: pop
      // 3bc: return
      // 3bd: nop
      // 3be: bipush 0
      // 3bf: ldc_w 125511147
      // 3c2: i2l
      // 3c3: ldc_w 125511145
      // 3c6: i2l
      // 3c7: lxor
      // 3c8: l2i
      // 3c9: ldc_w -2047424268
      // 3cc: i2l
      // 3cd: ldc_w 2047424267
      // 3d0: i2l
      // 3d1: lxor
      // 3d2: l2i
      // 3d3: ldc2_w 1284227523
      // 3d6: l2i
      // 3d7: ldc_w 1284227523
      // 3da: ixor
      // 3db: ldc2_w -60779469
      // 3de: l2i
      // 3df: ldc_w -60779471
      // 3e2: ixor
      // 3e3: ldc2_w -1776519361
      // 3e6: l2i
      // 3e7: ldc_w -1776519363
      // 3ea: ixor
      // 3eb: invokestatic com/nnpg/aliceclient/access/b/ct.k (IIIIII)[I
      // 3ee: pop
      // 3ef: ldc2_w -1006196067
      // 3f2: l2i
      // 3f3: ldc_w -1006194159
      // 3f6: ixor
      // 3f7: ldc_w -2105427364
      // 3fa: i2l
      // 3fb: ldc_w -2105427108
      // 3fe: i2l
      // 3ff: lxor
      // 400: l2i
      // 401: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 404: bipush 12
      // 406: aaload
      // 407: bipush 32
      // 409: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 40c: ldc2_w -5789124037260724199
      // 40f: lxor
      // 410: invokestatic com/nnpg/aliceclient/access/b/nV.c (IIJ)J
      // 413: pop2
      // 414: ldc2_w -522577599
      // 417: l2i
      // 418: ldc_w -1668816147
      // 41b: ixor
      // 41c: ldc2_w -1279172420
      // 41f: l2i
      // 420: ldc_w -1279172423
      // 423: ixor
      // 424: idiv
      // 425: ldc_w 1369879900
      // 428: i2l
      // 429: ldc_w -649105472
      // 42c: i2l
      // 42d: lxor
      // 42e: l2i
      // 42f: invokestatic java/lang/Math.max (II)I
      // 432: ldc_w 557617934
      // 435: isub
      // 436: istore 4
      // 438: goto 230
      // 43b: ldc_w 369393197
      // 43e: ldc_w -1944465896
      // 441: i2l
      // 442: ldc_w 1596959989
      // 445: i2l
      // 446: lxor
      // 447: l2i
      // 448: iadd
      // 449: ldc2_w 442395328
      // 44c: l2i
      // 44d: ldc_w -1065375240
      // 450: ixor
      // 451: ixor
      // 452: istore 4
      // 454: goto 120
      // 457: ldc2_w 4822950
      // 45a: l2i
      // 45b: ldc_w -1697504964
      // 45e: ixor
      // 45f: istore 4
      // 461: iload 4
      // 463: ldc_w 2131875730
      // 466: invokestatic com/nnpg/aliceclient/access/b/km.aC (II)I
      // 469: istore 4
      // 46b: goto 120
      // 46e: ldc_w -1607032168
      // 471: i2l
      // 472: ldc_w 658198185
      // 475: i2l
      // 476: lxor
      // 477: l2i
      // 478: ldc_w -937488224
      // 47b: i2l
      // 47c: ldc_w 901992456
      // 47f: i2l
      // 480: lxor
      // 481: l2i
      // 482: invokestatic java/lang/Math.max (II)I
      // 485: ldc2_w 545802828
      // 488: l2i
      // 489: ldc_w -1974988669
      // 48c: ixor
      // 48d: isub
      // 48e: ldc2_w -164759760
      // 491: l2i
      // 492: ldc_w 1789312100
      // 495: ixor
      // 496: invokestatic java/lang/Math.max (II)I
      // 499: ldc_w 1572846720
      // 49c: i2l
      // 49d: ldc_w 635204390
      // 4a0: i2l
      // 4a1: lxor
      // 4a2: l2i
      // 4a3: isub
      // 4a4: istore 4
      // 4a6: goto 14c
      // 4a9: ldc_w -90451412
      // 4ac: i2l
      // 4ad: ldc_w 1578195886
      // 4b0: i2l
      // 4b1: lxor
      // 4b2: l2i
      // 4b3: istore 4
      // 4b5: iload 4
      // 4b7: ldc2_w 1124697663
      // 4ba: l2i
      // 4bb: ldc_w 440190254
      // 4be: ixor
      // 4bf: invokestatic com/nnpg/aliceclient/access/b/km.aD (II)I
      // 4c2: istore 4
      // 4c4: goto 14c
      // 4c7: ldc_w 1326516216
      // 4ca: i2l
      // 4cb: ldc_w -1314218511
      // 4ce: i2l
      // 4cf: lxor
      // 4d0: l2i
      // 4d1: istore 4
      // 4d3: iload 4
      // 4d5: ldc_w 999566742
      // 4d8: i2l
      // 4d9: ldc_w -71158084
      // 4dc: i2l
      // 4dd: lxor
      // 4de: l2i
      // 4df: invokestatic com/nnpg/aliceclient/access/b/km.aE (II)I
      // 4e2: istore 4
      // 4e4: goto 14c
      // 4e7: ldc_w 1257114950
      // 4ea: i2l
      // 4eb: ldc_w -1368136477
      // 4ee: i2l
      // 4ef: lxor
      // 4f0: l2i
      // 4f1: ldc2_w -531256858
      // 4f4: l2i
      // 4f5: ldc_w 458330533
      // 4f8: ixor
      // 4f9: ixor
      // 4fa: ldc2_w 2012684745
      // 4fd: l2i
      // 4fe: ldc_w 900446871
      // 501: ixor
      // 502: invokestatic java/lang/Math.max (II)I
      // 505: ldc2_w 2134257403
      // 508: l2i
      // 509: ldc_w -1454235232
      // 50c: ixor
      // 50d: isub
      // 50e: istore 4
      // 510: goto 184
      // 513: ldc2_w -1500911418
      // 516: l2i
      // 517: ldc_w -713360391
      // 51a: ixor
      // 51b: istore 4
      // 51d: iload 4
      // 51f: ldc2_w 2048026864
      // 522: l2i
      // 523: ldc_w -1179022005
      // 526: ixor
      // 527: invokestatic com/nnpg/aliceclient/access/b/km.aF (II)I
      // 52a: istore 4
      // 52c: goto 120
      // 52f: ldc_w -1787690468
      // 532: i2l
      // 533: ldc_w -796502381
      // 536: i2l
      // 537: lxor
      // 538: l2i
      // 539: istore 4
      // 53b: iload 4
      // 53d: ldc2_w 973610230
      // 540: l2i
      // 541: ldc_w -1397285291
      // 544: ixor
      // 545: invokestatic com/nnpg/aliceclient/access/b/km.aG (II)I
      // 548: istore 4
      // 54a: goto 120
      // 54d: ldc_w 541483472
      // 550: i2l
      // 551: ldc_w 1691156838
      // 554: i2l
      // 555: lxor
      // 556: l2i
      // 557: ldc2_w 1882131255
      // 55a: l2i
      // 55b: ldc_w 622429604
      // 55e: ixor
      // 55f: imul
      // 560: ldc_w -864641605
      // 563: i2l
      // 564: ldc_w -864641603
      // 567: i2l
      // 568: lxor
      // 569: l2i
      // 56a: idiv
      // 56b: ldc_w -714420049
      // 56e: i2l
      // 56f: ldc_w -1070529380
      // 572: i2l
      // 573: lxor
      // 574: l2i
      // 575: ixor
      // 576: ldc2_w -417046987
      // 579: l2i
      // 57a: ldc_w -738148582
      // 57d: ixor
      // 57e: iadd
      // 57f: istore 4
      // 581: goto 120
      // 584: ldc2_w 306700235
      // 587: l2i
      // 588: ldc_w 1639238900
      // 58b: ixor
      // 58c: istore 4
      // 58e: iload 4
      // 590: ldc_w -231041240
      // 593: i2l
      // 594: ldc_w -984131489
      // 597: i2l
      // 598: lxor
      // 599: l2i
      // 59a: invokestatic com/nnpg/aliceclient/access/b/km.aH (II)I
      // 59d: istore 4
      // 59f: goto 120
      // 5a2: ldc_w -324479322
      // 5a5: i2l
      // 5a6: ldc_w 678879480
      // 5a9: i2l
      // 5aa: lxor
      // 5ab: l2i
      // 5ac: istore 4
      // 5ae: iload 4
      // 5b0: ldc2_w 610585952
      // 5b3: l2i
      // 5b4: ldc_w -2101439324
      // 5b7: ixor
      // 5b8: invokestatic com/nnpg/aliceclient/access/b/km.aI (II)I
      // 5bb: istore 4
      // 5bd: goto 19c
      // 5c0: ldc2_w -593220930
      // 5c3: l2i
      // 5c4: ldc_w 410655968
      // 5c7: ixor
      // 5c8: istore 4
      // 5ca: iload 4
      // 5cc: ldc2_w -1197648842
      // 5cf: l2i
      // 5d0: ldc_w 1070346593
      // 5d3: ixor
      // 5d4: invokestatic com/nnpg/aliceclient/access/b/km.aJ (II)I
      // 5d7: istore 4
      // 5d9: goto 19c
      // 5dc: ldc2_w 705648392
      // 5df: l2i
      // 5e0: ldc_w 2022871058
      // 5e3: ixor
      // 5e4: istore 4
      // 5e6: iload 4
      // 5e8: ldc2_w -1875015336
      // 5eb: l2i
      // 5ec: ldc_w -356499333
      // 5ef: ixor
      // 5f0: invokestatic com/nnpg/aliceclient/access/b/km.aK (II)I
      // 5f3: istore 4
      // 5f5: goto 1b4
      // 5f8: ldc_w -1497271280
      // 5fb: i2l
      // 5fc: ldc_w 866088656
      // 5ff: i2l
      // 600: lxor
      // 601: l2i
      // 602: istore 4
      // 604: iload 4
      // 606: ldc2_w 1227130360
      // 609: l2i
      // 60a: ldc_w -99442853
      // 60d: ixor
      // 60e: invokestatic com/nnpg/aliceclient/access/b/km.aL (II)I
      // 611: istore 4
      // 613: goto 1b4
      // 616: ldc_w -1857962090
      // 619: i2l
      // 61a: ldc_w -364241256
      // 61d: i2l
      // 61e: lxor
      // 61f: l2i
      // 620: ldc_w 211146346
      // 623: i2l
      // 624: ldc_w -1103287057
      // 627: i2l
      // 628: lxor
      // 629: l2i
      // 62a: iadd
      // 62b: ldc_w 209254763
      // 62e: i2l
      // 62f: ldc_w -1842549644
      // 632: i2l
      // 633: lxor
      // 634: l2i
      // 635: invokestatic java/lang/Math.max (II)I
      // 638: ldc_w -363456557
      // 63b: i2l
      // 63c: ldc_w -1837282851
      // 63f: i2l
      // 640: lxor
      // 641: l2i
      // 642: iadd
      // 643: istore 4
      // 645: goto 1b4
      // 648: ldc2_w -792167104
      // 64b: l2i
      // 64c: ldc_w -2108310950
      // 64f: ixor
      // 650: ldc_w -1263688104
      // 653: i2l
      // 654: ldc_w -2060798067
      // 657: i2l
      // 658: lxor
      // 659: l2i
      // 65a: ixor
      // 65b: ldc2_w -1240448194
      // 65e: l2i
      // 65f: ldc_w -1240448198
      // 662: ixor
      // 663: idiv
      // 664: ldc2_w 1189659585
      // 667: l2i
      // 668: ldc_w -873365458
      // 66b: ixor
      // 66c: iadd
      // 66d: istore 4
      // 66f: goto 1b4
      // 672: ldc2_w -1439024076
      // 675: l2i
      // 676: ldc_w -785277638
      // 679: ixor
      // 67a: ldc_w 1290314497
      // 67d: i2l
      // 67e: ldc_w -29337212
      // 681: i2l
      // 682: lxor
      // 683: l2i
      // 684: iadd
      // 685: ldc2_w 97378240
      // 688: l2i
      // 689: ldc_w -1684419873
      // 68c: ixor
      // 68d: invokestatic java/lang/Math.max (II)I
      // 690: ldc2_w -708072904
      // 693: l2i
      // 694: ldc_w -1377766346
      // 697: ixor
      // 698: iadd
      // 699: istore 4
      // 69b: goto 1b4
      // 69e: ldc_w -316032440
      // 6a1: i2l
      // 6a2: ldc_w 344062245
      // 6a5: i2l
      // 6a6: lxor
      // 6a7: l2i
      // 6a8: ldc2_w 471307838
      // 6ab: l2i
      // 6ac: ldc_w 471307826
      // 6af: ixor
      // 6b0: idiv
      // 6b1: ldc2_w 945065850
      // 6b4: l2i
      // 6b5: ldc_w 1640774097
      // 6b8: ixor
      // 6b9: isub
      // 6ba: istore 4
      // 6bc: goto 1b4
      // 6bf: ldc2_w -747327094
      // 6c2: l2i
      // 6c3: ldc_w -1774007904
      // 6c6: ixor
      // 6c7: ldc2_w 1179758141
      // 6ca: l2i
      // 6cb: ldc_w -240313131
      // 6ce: ixor
      // 6cf: iadd
      // 6d0: ldc2_w -217351812
      // 6d3: l2i
      // 6d4: ldc_w 882422590
      // 6d7: ixor
      // 6d8: invokestatic java/lang/Math.max (II)I
      // 6db: ldc_w -486296793
      // 6de: i2l
      // 6df: ldc_w -1269792173
      // 6e2: i2l
      // 6e3: lxor
      // 6e4: l2i
      // 6e5: isub
      // 6e6: istore 4
      // 6e8: goto 1b4
      // 6eb: ldc2_w 1582396264
      // 6ee: l2i
      // 6ef: ldc_w 1885132419
      // 6f2: ixor
      // 6f3: istore 4
      // 6f5: iload 4
      // 6f7: ldc2_w 557269738
      // 6fa: l2i
      // 6fb: ldc_w 43067145
      // 6fe: ixor
      // 6ff: invokestatic com/nnpg/aliceclient/access/b/km.aM (II)I
      // 702: istore 4
      // 704: goto 1dc
      // 707: ldc2_w 1903769795
      // 70a: l2i
      // 70b: ldc_w -1155278451
      // 70e: ixor
      // 70f: ldc2_w 515362360
      // 712: l2i
      // 713: ldc_w 229089935
      // 716: ixor
      // 717: iadd
      // 718: ldc2_w 759302444
      // 71b: l2i
      // 71c: ldc_w 759302442
      // 71f: ixor
      // 720: idiv
      // 721: ldc2_w -2100995436
      // 724: l2i
      // 725: ldc_w 1572731129
      // 728: ixor
      // 729: imul
      // 72a: ldc_w -1369271073
      // 72d: i2l
      // 72e: ldc_w -1096464820
      // 731: i2l
      // 732: lxor
      // 733: l2i
      // 734: isub
      // 735: ldc2_w 476534922
      // 738: l2i
      // 739: ldc_w -149643223
      // 73c: ixor
      // 73d: ixor
      // 73e: istore 4
      // 740: goto 1dc
      // 743: ldc_w -106413203
      // 746: istore 4
      // 748: iload 4
      // 74a: ldc2_w -1764026713
      // 74d: l2i
      // 74e: ldc_w -1786317130
      // 751: ixor
      // 752: invokestatic com/nnpg/aliceclient/access/b/km.aN (II)I
      // 755: istore 4
      // 757: goto 1b4
      // 75a: ldc2_w 1699973922
      // 75d: l2i
      // 75e: ldc_w -1801001750
      // 761: ixor
      // 762: ldc_w -1624321613
      // 765: i2l
      // 766: ldc_w -1499076412
      // 769: i2l
      // 76a: lxor
      // 76b: l2i
      // 76c: isub
      // 76d: ldc_w 1139522557
      // 770: i2l
      // 771: ldc_w -43641076
      // 774: i2l
      // 775: lxor
      // 776: l2i
      // 777: ixor
      // 778: istore 4
      // 77a: goto 230
      // 77d: ldc2_w -2029957000
      // 780: l2i
      // 781: ldc_w -1710245490
      // 784: ixor
      // 785: ldc_w -1061208258
      // 788: i2l
      // 789: ldc_w -1270166056
      // 78c: i2l
      // 78d: lxor
      // 78e: l2i
      // 78f: invokestatic java/lang/Math.max (II)I
      // 792: ldc_w -218576377
      // 795: i2l
      // 796: ldc_w -1363795584
      // 799: i2l
      // 79a: lxor
      // 79b: l2i
      // 79c: iadd
      // 79d: ldc2_w 1333101209
      // 7a0: l2i
      // 7a1: ldc_w -1700965277
      // 7a4: ixor
      // 7a5: invokestatic java/lang/Math.max (II)I
      // 7a8: ldc_w -693215940
      // 7ab: i2l
      // 7ac: ldc_w -1370075863
      // 7af: i2l
      // 7b0: lxor
      // 7b1: l2i
      // 7b2: ixor
      // 7b3: ldc2_w -1437023911
      // 7b6: l2i
      // 7b7: ldc_w 773285674
      // 7ba: ixor
      // 7bb: isub
      // 7bc: istore 4
      // 7be: goto 1dc
      // 7c1: ldc_w -1207418502
      // 7c4: i2l
      // 7c5: ldc_w 411332811
      // 7c8: i2l
      // 7c9: lxor
      // 7ca: l2i
      // 7cb: ldc_w -462170377
      // 7ce: i2l
      // 7cf: ldc_w -1505803876
      // 7d2: i2l
      // 7d3: lxor
      // 7d4: l2i
      // 7d5: imul
      // 7d6: ldc2_w -239364264
      // 7d9: l2i
      // 7da: ldc_w -515404411
      // 7dd: ixor
      // 7de: isub
      // 7df: ldc2_w 2060921718
      // 7e2: l2i
      // 7e3: ldc_w 1906189354
      // 7e6: ixor
      // 7e7: iadd
      // 7e8: istore 4
      // 7ea: goto 1dc
      // 7ed: ldc2_w -160122373
      // 7f0: l2i
      // 7f1: ldc_w 1891101623
      // 7f4: ixor
      // 7f5: istore 4
      // 7f7: iload 4
      // 7f9: ldc2_w -1616868669
      // 7fc: l2i
      // 7fd: ldc_w 158046563
      // 800: ixor
      // 801: invokestatic com/nnpg/aliceclient/access/b/km.aO (II)I
      // 804: istore 4
      // 806: goto 1dc
      // 809: ldc_w 590785513
      // 80c: i2l
      // 80d: ldc_w -2084922792
      // 810: i2l
      // 811: lxor
      // 812: l2i
      // 813: istore 4
      // 815: iload 4
      // 817: ldc2_w 1559118706
      // 81a: l2i
      // 81b: ldc_w 206547341
      // 81e: ixor
      // 81f: invokestatic com/nnpg/aliceclient/access/b/km.aP (II)I
      // 822: istore 4
      // 824: goto 1dc
      // 827: ldc2_w -1131062351
      // 82a: l2i
      // 82b: ldc_w 2025899851
      // 82e: ixor
      // 82f: ldc_w 694994994
      // 832: i2l
      // 833: ldc_w -740492185
      // 836: i2l
      // 837: lxor
      // 838: l2i
      // 839: imul
      // 83a: ldc_w -297653735
      // 83d: i2l
      // 83e: ldc_w 1792217967
      // 841: i2l
      // 842: lxor
      // 843: l2i
      // 844: iadd
      // 845: istore 4
      // 847: goto 1dc
      // 84a: ldc_w 54042032
      // 84d: i2l
      // 84e: ldc_w -494636130
      // 851: i2l
      // 852: lxor
      // 853: l2i
      // 854: istore 4
      // 856: iload 4
      // 858: ldc_w 489709848
      // 85b: i2l
      // 85c: ldc_w 1974548833
      // 85f: i2l
      // 860: lxor
      // 861: l2i
      // 862: invokestatic com/nnpg/aliceclient/access/b/km.aQ (II)I
      // 865: istore 4
      // 867: goto 1dc
      // 86a: ldc2_w -555926950
      // 86d: l2i
      // 86e: ldc_w 445163168
      // 871: ixor
      // 872: ldc_w -2146051617
      // 875: i2l
      // 876: ldc_w 2057694602
      // 879: i2l
      // 87a: lxor
      // 87b: l2i
      // 87c: imul
      // 87d: ldc_w -398383242
      // 880: i2l
      // 881: ldc_w 1825578496
      // 884: i2l
      // 885: lxor
      // 886: l2i
      // 887: iadd
      // 888: istore 4
      // 88a: goto 1dc
      // 88d: ldc_w -94975988
      // 890: i2l
      // 891: ldc_w -1692005763
      // 894: i2l
      // 895: lxor
      // 896: l2i
      // 897: istore 4
      // 899: iload 4
      // 89b: ldc2_w -1944717044
      // 89e: l2i
      // 89f: ldc_w 343063828
      // 8a2: ixor
      // 8a3: invokestatic com/nnpg/aliceclient/access/b/km.aR (II)I
      // 8a6: istore 4
      // 8a8: goto 1dc
      // 8ab: ldc2_w 1302153535
      // 8ae: l2i
      // 8af: ldc_w -998638026
      // 8b2: ixor
      // 8b3: istore 4
      // 8b5: iload 4
      // 8b7: ldc_w -554879257
      // 8ba: i2l
      // 8bb: ldc_w -1671097628
      // 8be: i2l
      // 8bf: lxor
      // 8c0: l2i
      // 8c1: invokestatic com/nnpg/aliceclient/access/b/km.aS (II)I
      // 8c4: istore 4
      // 8c6: goto 1dc
      // 8c9: ldc_w 1392162336
      // 8cc: i2l
      // 8cd: ldc_w -368624899
      // 8d0: i2l
      // 8d1: lxor
      // 8d2: l2i
      // 8d3: ldc2_w -1251587158
      // 8d6: l2i
      // 8d7: ldc_w -1406450526
      // 8da: ixor
      // 8db: isub
      // 8dc: ldc2_w 1085227634
      // 8df: l2i
      // 8e0: ldc_w 217938606
      // 8e3: ixor
      // 8e4: iadd
      // 8e5: ldc_w 68148036
      // 8e8: i2l
      // 8e9: ldc_w 397105279
      // 8ec: i2l
      // 8ed: lxor
      // 8ee: l2i
      // 8ef: iadd
      // 8f0: ldc2_w -520650627
      // 8f3: l2i
      // 8f4: ldc_w -1239271038
      // 8f7: ixor
      // 8f8: imul
      // 8f9: ldc_w 1862753244
      // 8fc: i2l
      // 8fd: ldc_w -371718143
      // 900: i2l
      // 901: lxor
      // 902: l2i
      // 903: iadd
      // 904: istore 4
      // 906: goto 248
      // 909: ldc2_w -1128100294
      // 90c: l2i
      // 90d: ldc_w 149957120
      // 910: ixor
      // 911: ldc_w -1271669738
      // 914: i2l
      // 915: ldc_w -575819819
      // 918: i2l
      // 919: lxor
      // 91a: l2i
      // 91b: imul
      // 91c: ldc_w 2140366311
      // 91f: isub
      // 920: istore 4
      // 922: goto 16c
      // 925: ldc_w 1061979629
      // 928: i2l
      // 929: ldc_w -2092688617
      // 92c: i2l
      // 92d: lxor
      // 92e: l2i
      // 92f: ldc_w -712857246
      // 932: i2l
      // 933: ldc_w -49511307
      // 936: i2l
      // 937: lxor
      // 938: l2i
      // 939: ixor
      // 93a: ldc_w 105040338
      // 93d: i2l
      // 93e: ldc_w -2130848547
      // 941: i2l
      // 942: lxor
      // 943: l2i
      // 944: invokestatic java/lang/Math.max (II)I
      // 947: ldc_w -1987975117
      // 94a: i2l
      // 94b: ldc_w 1009396764
      // 94e: i2l
      // 94f: lxor
      // 950: l2i
      // 951: iadd
      // 952: istore 4
      // 954: goto 214
      // 957: ldc2_w -557461369
      // 95a: l2i
      // 95b: ldc_w 1117903518
      // 95e: ixor
      // 95f: istore 4
      // 961: iload 4
      // 963: ldc_w -1714569507
      // 966: i2l
      // 967: ldc_w 1971205928
      // 96a: i2l
      // 96b: lxor
      // 96c: l2i
      // 96d: invokestatic com/nnpg/aliceclient/access/b/km.aT (II)I
      // 970: istore 4
      // 972: goto 214
      // try (26 -> 31): 1059 null
      // try (32 -> 36): 1059 null
      // try (91 -> 95): 1074 null
      // try (96 -> 100): 1074 null
      // try (107 -> 122): 1103 null
      // try (123 -> 127): 1103 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void i() {
      int var2 = Math.max(-848892458, -1155975335) ^ -2042106346;
      switch (var2) {
         case 1260454848:
         default:
            ArrayDeque var0 = g;
            synchronized (g){} // $VF: monitorenter 
            var2 = -979284377 + -1603287102 ^ 1818146384;

            while (true) {
               switch (var2) {
                  case 172990585:
                  default:
                     try {
// $VF: monitorexit
                     } catch (Throwable var9) {
                        Throwable var10000 = var9;
                        var2 = Math.max(
                              (1312687859) * (1672347647) + (-1364350857)
                                 ^ 1741222681,
                              -869437592
                           )
                           - (299654961);
                        switch (var2) {
                           case 1668608876:
                           default:
                              label114:
                              while (true) {
                                 boolean var5 = false /* VF: Semaphore variable */;

                                 Throwable var1;
                                 try {
                                    var5 = true;
                                    var1 = var10000;
                                    // $VF: monitorexit
                                    var5 = false;
                                 } finally {
                                    if (var5) {
                                       var2 = Math.max(
                                             (1312687859) * (1672347647) + (-1364350857)
                                                ^ 1741222681,
                                             -869437592
                                          )
                                          - (299654961);
                                       switch (var2) {
                                          case 1668608875:
                                             break label114;
                                          case 1668608876:
                                          default:
                                             continue;
                                       }
                                    }
                                 }

                                 var2 = 1758644026;
                                 var2 = km.aY(var2, -1756414290);

                                 while (true) {
                                    switch (var2) {
                                       case 1221696232:
                                       default:
                                          throw var1;
                                       case 1221696233:
                                          ol.i(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("c11c6lliqa8s6", 32) ^ -9161299462685645946L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8bifupcddeqlc", 32) ^ 4195664676154469036L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6djmbusn5ian5", 32) ^ 6430801580426603237L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3ibmhrv8m95d2", 32) ^ 490560168650904994L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("994aomjt4me7i", 32) ^ -7741308750156580622L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6g5dcpcngt2b7", 32) ^ 2888404724695861607L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9n7h52t99ehd0", 32) ^ -2613172901681609312L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("lmkqm9aene5h", 32) ^ 5403926693610764465L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8a4osirolct3o", 32) ^ 4243266708532786296L)
                                          );
                                          sZ.L();
                                          var2 = -578298460;
                                          var2 = km.aV(var2, 1640464287);
                                    }
                                 }
                              }
                           case 1668608875:
                              iB.a();
                              return;
                        }
                     }

                     var2 = -1881138872;
                     var2 = km.aW(var2, -1775980751);
                     break;
                  case 172990586:
                     return;
                  case 172990587:
                     var2 = 1783013332;
                     var2 = km.aX(var2, 1078645570);
                     break;
                  case 172990588:
                     return;
               }
            }
         case 1260454849:
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void j() {
      int var2 = ((-1169142192) + (1549428383)) * (1959984411) + (-1121605544);
      switch (var2) {
         case -1912278899:
         default:
            ArrayDeque var0 = g;
            synchronized (g){} // $VF: monitorenter 
            var2 = 1434701833;
            var2 = km.A(var2, 117945567);

            while (true) {
               switch (var2) {
                  case -650867500:
                  default:
                     try {
                        g.removeIf(var0x -> (boolean)(!h.contains(var0x.a()) ? (int)-1697603351L ^ true : 0));
// $VF: monitorexit
                     } catch (Throwable var9) {
                        Throwable var10000 = var9;
                        var2 = (
                                 (1734339384) / (8)
                                    - -1098203150
                                    + (-139796269)
                              )
                              / 9
                           - -245824996;

                        Throwable var1;
                        while (true) {
                           switch (var2) {
                              case 376402695:
                                 mu.f(Long.parseUnsignedLong("6ci5oifg1vatq", 32) ^ 7370343735451691963L, Long.parseUnsignedLong("7mp5pvp7c9vf4", 32) ^ 8891436066230566412L);
                                 SkyBridge.observeSky(10);
                                 var2 = (1370614606 ^ 529005884 ^ 986781238)
                                       - -993942795
                                    ^ -1021094881;
                                 continue;
                              case 376402696:
                           }

                           boolean var5 = false /* VF: Semaphore variable */;

                           try {
                              var5 = true;
                              var1 = var10000;
                              // $VF: monitorexit
                              var5 = false;
                              break;
                           } finally {
                              if (var5) {
                                 var2 = (
                                          (1734339384) / (8)
                                             - -1098203150
                                             + (-139796269)
                                       )
                                       / 9
                                    - -245824996;
                                 continue;
                              }
                           }
                        }

                        var2 = -808344161;
                        var2 = km.B(var2, -1144749045);
                        switch (var2) {
                           case 1964102202:
                              ll.values();
                              sZ.case 1964102203:
                           default:
                              throw var1;
                        }
                     }

                     var2 = (
                           Math.max(755506508, 1914849678) + -2039664904
                              ^ 766582168
                        )
                        + (66463672);
                     break;
                  case -650867499:
                     return;
                  case -650867498:
                     var2 = (-518935792 ^ 19849639 ^ -1992136222)
                        + -1187007114
                        - 1233669110;
                     break;
                  case -650867497:
                     throw null;
               }
            }
         case -1912278898:
            throw null;
      }
   }

private static void l() {
      int var1 = Math.max(1347737332, 1917020169) * 276038721 + (-1335594727);

      while (true) {
         int var0;
         switch (var1) {
            case 1966473057:
               var0 = g();
               if (var0 >= 0) {
                  var1 = 214485220;
                  var1 = km.l(var1, -1578233119);
               } else {
                  var1 = Math.max(-1541564805 + (556257111), -2142231053)
                     - (-1177854046);
               }
               break;
            case 1966473058:
            default:
               if (!l) {
                  var1 = Math.max(Math.max(-1364664053, 1809839742), -2087206063)
                     - -1480622680
                     - (1323989363);
               } else {
                  var1 = -390743129;
                  var1 = km.k(var1, 1435705871);
               }
               continue;
            case 1966473059:
               return;
            case 1966473060:
               throw null;
         }

         while (true) {
            switch (var1) {
               case 192546350:
               default:
                  if (var0 != a()) {
                     var1 = (1240244142 / 2 ^ 937705086) + (-127429496);
                  } else {
                     var1 = Math.max((-1541564805) + (556257111), -2142231053)
                        - -1177854046;
                  }
                  break;
               case 192546351:
                  return;
               case 192546352:
                  l = (boolean)(0);
                  var1 = Math.max(
                           (-111220627) + 620330515 - (2099906130), 1788986088
                        )
                        / (10)
                     - (-13647743);
                  break;
               case 192546353:
                  if (m(var0)) {
                     var1 = Math.max(-1541564805 + (556257111), -2142231053)
                        - -1177854046;
                  } else {
                     var1 = -111220627;
                     var1 = km.m(var1, 1294864228);
                  }
                  break;
               case 192546354:
                  throw null;
            }
         }
      }
   }

   private static boolean m(int param0) {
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
      // 000: ldc_w -302851350
      // 003: i2l
      // 004: ldc_w 160752027
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 5
      // 00c: iload 5
      // 00e: ldc2_w -620020220
      // 011: l2i
      // 012: ldc_w -462974371
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/km.bq (II)I
      // 019: istore 5
      // 01b: goto 135
      // 01e: iload 0
      // 01f: iflt 379
      // 022: goto 39c
      // 025: iload 0
      // 026: ldc2_w -776321318
      // 029: l2i
      // 02a: ldc_w -776321326
      // 02d: ixor
      // 02e: if_icmpgt 3bf
      // 031: goto 3dd
      // 034: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 037: invokevirtual net/minecraft/client/MinecraftClient.getNetworkHandler ()Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 03a: ifnonnull 3fb
      // 03d: goto 432
      // 040: ldc2_w 539381683
      // 043: l2i
      // 044: ldc_w 539381683
      // 047: ixor
      // 048: ireturn
      // 049: iload 0
      // 04a: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 04d: if_icmpne 450
      // 050: goto 48e
      // 053: iload 0
      // 054: invokestatic com/nnpg/aliceclient/access/b/af.n (I)V
      // 057: ldc_w 93527905
      // 05a: i2l
      // 05b: ldc_w 93527904
      // 05e: i2l
      // 05f: lxor
      // 060: l2i
      // 061: ireturn
      // 062: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 065: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 068: checkcast java/lang/Boolean
      // 06b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06e: istore 1
      // 06f: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 072: ldc2_w 1820900093
      // 075: l2i
      // 076: ldc_w 1820900092
      // 079: ixor
      // 07a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07d: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 080: goto 4c0
      // 083: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.lastSentSlotValue ()I
      // 086: iload 0
      // 087: if_icmpne 4de
      // 08a: goto 517
      // 08d: iload 0
      // 08e: ldc_w -782863441
      // 091: i2l
      // 092: ldc_w -782863442
      // 095: i2l
      // 096: lxor
      // 097: l2i
      // 098: iadd
      // 099: ldc_w 727141816
      // 09c: i2l
      // 09d: ldc_w 727141809
      // 0a0: i2l
      // 0a1: lxor
      // 0a2: l2i
      // 0a3: irem
      // 0a4: istore 2
      // 0a5: new net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket
      // 0a8: dup
      // 0a9: iload 2
      // 0aa: invokespecial net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket.<init> (I)V
      // 0ad: invokestatic com/nnpg/aliceclient/access/b/C.c (Lnet/minecraft/network/packet/Packet;)V
      // 0b0: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 0b3: iload 2
      // 0b4: if_icmpeq 54c
      // 0b7: goto 56a
      // 0ba: ldc_w 1956754249
      // 0bd: i2l
      // 0be: ldc_w 1956754249
      // 0c1: i2l
      // 0c2: lxor
      // 0c3: l2i
      // 0c4: istore 3
      // 0c5: goto 5ac
      // 0c8: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0cb: iload 1
      // 0cc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0cf: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0d2: iload 3
      // 0d3: ireturn
      // 0d4: new net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket
      // 0d7: dup
      // 0d8: iload 0
      // 0d9: invokespecial net/minecraft/network/packet/c2s/play/UpdateSelectedSlotC2SPacket.<init> (I)V
      // 0dc: invokestatic com/nnpg/aliceclient/access/b/C.c (Lnet/minecraft/network/packet/Packet;)V
      // 0df: goto 5cd
      // 0e2: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0e5: iload 1
      // 0e6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e9: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0ec: goto 5ed
      // 0ef: astore 4
      // 0f1: goto 60e
      // 0f4: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0f7: iload 1
      // 0f8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0fb: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0fe: aload 4
      // 100: athrow
      // 101: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.observedServerSlot ()I
      // 104: ifge 62a
      // 107: goto 668
      // 10a: iload 0
      // 10b: putstatic com/nnpg/aliceclient/access/b/af.k I
      // 10e: goto 69d
      // 111: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 114: iload 0
      // 115: if_icmpeq 6b6
      // 118: goto 6f8
      // 11b: ldc_w -216785736
      // 11e: i2l
      // 11f: ldc_w -216785736
      // 122: i2l
      // 123: lxor
      // 124: l2i
      // 125: ireturn
      // 126: iload 0
      // 127: invokestatic com/nnpg/aliceclient/access/b/af.n (I)V
      // 12a: ldc_w -1700936122
      // 12d: i2l
      // 12e: ldc_w -1700936121
      // 131: i2l
      // 132: lxor
      // 133: l2i
      // 134: ireturn
      // 135: iload 5
      // 137: tableswitch -281 736836374 736836381 -238 -274 -228 -259 -247 -281 -213 197
      // 164: iload 5
      // 166: tableswitch -227 -1946290893 -1946290884 -132 -92 -64 -75 -85 -227 -101 431 -217 -146
      // 19c: iload 5
      // 19e: tableswitch -228 1632555611 1632555612 409 -228
      // 1b4: iload 5
      // 1b6: tableswitch -238 1030513231 1030513232 385 -238
      // 1cc: iload 5
      // 1ce: tableswitch -223 1037978299 1037978300 382 -223
      // 1e4: iload 5
      // 1e6: tableswitch -242 631428787 631428788 -242 400
      // 1fc: nop
      // 1fd: ldc_w -820118918
      // 200: i2l
      // 201: ldc_w -820118920
      // 204: i2l
      // 205: lxor
      // 206: l2i
      // 207: ldc_w 813261841
      // 20a: i2l
      // 20b: ldc_w 813261840
      // 20e: i2l
      // 20f: lxor
      // 210: l2i
      // 211: ldc2_w -834954132
      // 214: l2i
      // 215: ldc_w -834954131
      // 218: ixor
      // 219: ldc_w 169047566
      // 21c: i2l
      // 21d: ldc_w 169047567
      // 220: i2l
      // 221: lxor
      // 222: l2i
      // 223: ldc_w 1270955507
      // 226: i2l
      // 227: ldc_w 1270955507
      // 22a: i2l
      // 22b: lxor
      // 22c: l2i
      // 22d: ldc2_w -1173429448
      // 230: l2i
      // 231: ldc_w -1173429448
      // 234: ixor
      // 235: ldc2_w -1130085444
      // 238: l2i
      // 239: ldc_w 1130085446
      // 23c: ixor
      // 23d: ldc2_w -741856614
      // 240: l2i
      // 241: ldc_w 741856615
      // 244: ixor
      // 245: ldc_w 186802777
      // 248: i2l
      // 249: ldc_w 186802780
      // 24c: i2l
      // 24d: lxor
      // 24e: l2i
      // 24f: ldc_w -562202933
      // 252: i2l
      // 253: ldc_w -562202934
      // 256: i2l
      // 257: lxor
      // 258: l2i
      // 259: ldc2_w -120003679
      // 25c: l2i
      // 25d: ldc_w -120003679
      // 260: ixor
      // 261: ldc_w -200605659
      // 264: i2l
      // 265: ldc_w -200605659
      // 268: i2l
      // 269: lxor
      // 26a: l2i
      // 26b: ldc_w -359461412
      // 26e: i2l
      // 26f: ldc_w -359461410
      // 272: i2l
      // 273: lxor
      // 274: l2i
      // 275: ldc_w -1276029790
      // 278: i2l
      // 279: ldc_w -1276029780
      // 27c: i2l
      // 27d: lxor
      // 27e: l2i
      // 27f: ldc_w -501317785
      // 282: i2l
      // 283: ldc_w -501317785
      // 286: i2l
      // 287: lxor
      // 288: l2i
      // 289: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 28c: bipush 55
      // 28e: aaload
      // 28f: bipush 32
      // 291: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 294: ldc2_w 5111891720575254213
      // 297: lxor
      // 298: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 29b: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 29e: bipush 54
      // 2a0: aaload
      // 2a1: bipush 32
      // 2a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2a6: ldc2_w 2448481181166656905
      // 2a9: lxor
      // 2aa: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ad: ldc_w -62627676
      // 2b0: i2l
      // 2b1: ldc_w -62627676
      // 2b4: i2l
      // 2b5: lxor
      // 2b6: l2i
      // 2b7: ldc_w 247336788
      // 2ba: i2l
      // 2bb: ldc_w 247336747
      // 2be: i2l
      // 2bf: lxor
      // 2c0: l2i
      // 2c1: ldc2_w 853415312
      // 2c4: l2i
      // 2c5: ldc_w 853415312
      // 2c8: ixor
      // 2c9: ldc2_w 417829587
      // 2cc: l2i
      // 2cd: ldc_w -417829588
      // 2d0: ixor
      // 2d1: invokestatic com/nnpg/aliceclient/access/b/fH.l (IIIZIZIIIIZZIIIDDZIII)Ljava/lang/Double;
      // 2d4: pop
      // 2d5: ldc2_w 1649751303
      // 2d8: l2i
      // 2d9: ldc_w 749407687
      // 2dc: ixor
      // 2dd: ldc2_w -417207230
      // 2e0: l2i
      // 2e1: ldc_w -213551687
      // 2e4: ixor
      // 2e5: ixor
      // 2e6: ldc_w 1139926715
      // 2e9: i2l
      // 2ea: ldc_w 1139926704
      // 2ed: i2l
      // 2ee: lxor
      // 2ef: l2i
      // 2f0: idiv
      // 2f1: ldc_w -1348760687
      // 2f4: i2l
      // 2f5: ldc_w 985613684
      // 2f8: i2l
      // 2f9: lxor
      // 2fa: l2i
      // 2fb: imul
      // 2fc: ldc2_w -1193389504
      // 2ff: l2i
      // 300: ldc_w -1940435383
      // 303: ixor
      // 304: imul
      // 305: ldc_w -54901874
      // 308: i2l
      // 309: ldc_w 423136266
      // 30c: i2l
      // 30d: lxor
      // 30e: l2i
      // 30f: isub
      // 310: istore 5
      // 312: goto 135
      // 315: nop
      // 316: ldc_w 1566753940
      // 319: i2l
      // 31a: ldc_w 1566753941
      // 31d: i2l
      // 31e: lxor
      // 31f: l2i
      // 320: ldc2_w -224589108
      // 323: l2i
      // 324: ldc_w -224589108
      // 327: ixor
      // 328: ldc2_w 381933371
      // 32b: l2i
      // 32c: ldc_w 381933370
      // 32f: ixor
      // 330: invokestatic com/nnpg/aliceclient/access/b/dA.z (III)I
      // 333: pop
      // 334: goto 10a
      // 337: ldc2_w -1387300679
      // 33a: l2i
      // 33b: ldc_w -1387300677
      // 33e: ixor
      // 33f: invokestatic com/nnpg/aliceclient/access/b/br.g (I)I
      // 342: pop
      // 343: ldc2_w 1159634524
      // 346: l2i
      // 347: ldc_w 1159634525
      // 34a: ixor
      // 34b: ireturn
      // 34c: pop
      // 34d: ldc2_w 1477379706
      // 350: l2i
      // 351: ldc_w -410057094
      // 354: ixor
      // 355: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 358: ldc2_w 1602384699
      // 35b: l2i
      // 35c: ldc_w 1602384699
      // 35f: ixor
      // 360: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 363: invokestatic com/nnpg/aliceclient/access/b/gD.ab (FF)F
      // 366: pop
      // 367: invokestatic com/nnpg/aliceclient/render/Render2DContext.current ()Lnet/minecraft/client/gui/DrawContext;
      // 36a: pop
      // 36b: ldc_w -1200933557
      // 36e: i2l
      // 36f: ldc_w -1200933558
      // 372: i2l
      // 373: lxor
      // 374: l2i
      // 375: ireturn
      // 376: nop
      // 377: aconst_null
      // 378: athrow
      // 379: ldc2_w 261451438
      // 37c: l2i
      // 37d: ldc_w -1269049847
      // 380: ixor
      // 381: ldc2_w 1166334042
      // 384: l2i
      // 385: ldc_w -1078585224
      // 388: ixor
      // 389: invokestatic java/lang/Math.max (II)I
      // 38c: ldc_w -699269523
      // 38f: i2l
      // 390: ldc_w -404126571
      // 393: i2l
      // 394: lxor
      // 395: l2i
      // 396: iadd
      // 397: istore 5
      // 399: goto 135
      // 39c: ldc_w 981674277
      // 39f: i2l
      // 3a0: ldc_w 420196203
      // 3a3: i2l
      // 3a4: lxor
      // 3a5: l2i
      // 3a6: ldc2_w 1218867378
      // 3a9: l2i
      // 3aa: ldc_w -1107796183
      // 3ad: ixor
      // 3ae: imul
      // 3af: ldc_w -1347638705
      // 3b2: i2l
      // 3b3: ldc_w 246559330
      // 3b6: i2l
      // 3b7: lxor
      // 3b8: l2i
      // 3b9: ixor
      // 3ba: istore 5
      // 3bc: goto 135
      // 3bf: ldc_w 1281247959
      // 3c2: i2l
      // 3c3: ldc_w -141495696
      // 3c6: i2l
      // 3c7: lxor
      // 3c8: l2i
      // 3c9: istore 5
      // 3cb: iload 5
      // 3cd: ldc2_w 1543142329
      // 3d0: l2i
      // 3d1: ldc_w -2001101852
      // 3d4: ixor
      // 3d5: invokestatic com/nnpg/aliceclient/access/b/km.bh (II)I
      // 3d8: istore 5
      // 3da: goto 135
      // 3dd: ldc2_w -693517901
      // 3e0: l2i
      // 3e1: ldc_w -9060156
      // 3e4: ixor
      // 3e5: istore 5
      // 3e7: iload 5
      // 3e9: ldc_w 226998264
      // 3ec: i2l
      // 3ed: ldc_w 1907793167
      // 3f0: i2l
      // 3f1: lxor
      // 3f2: l2i
      // 3f3: invokestatic com/nnpg/aliceclient/access/b/km.bi (II)I
      // 3f6: istore 5
      // 3f8: goto 135
      // 3fb: ldc_w -1748904006
      // 3fe: i2l
      // 3ff: ldc_w 1673565144
      // 402: i2l
      // 403: lxor
      // 404: l2i
      // 405: ldc2_w -701622687
      // 408: l2i
      // 409: ldc_w 460748533
      // 40c: ixor
      // 40d: invokestatic java/lang/Math.max (II)I
      // 410: ldc2_w -170274151
      // 413: l2i
      // 414: ldc_w 1588648755
      // 417: ixor
      // 418: ixor
      // 419: ldc_w -741863381
      // 41c: i2l
      // 41d: ldc_w -942308151
      // 420: i2l
      // 421: lxor
      // 422: l2i
      // 423: isub
      // 424: ldc2_w -1381470904
      // 427: l2i
      // 428: ldc_w -1292431208
      // 42b: ixor
      // 42c: isub
      // 42d: istore 5
      // 42f: goto 135
      // 432: ldc_w 1185539099
      // 435: i2l
      // 436: ldc_w -43557700
      // 439: i2l
      // 43a: lxor
      // 43b: l2i
      // 43c: istore 5
      // 43e: iload 5
      // 440: ldc2_w 571954604
      // 443: l2i
      // 444: ldc_w -2003763432
      // 447: ixor
      // 448: invokestatic com/nnpg/aliceclient/access/b/km.bj (II)I
      // 44b: istore 5
      // 44d: goto 135
      // 450: ldc_w -571247500
      // 453: i2l
      // 454: ldc_w 453783775
      // 457: i2l
      // 458: lxor
      // 459: l2i
      // 45a: ldc2_w 931057483
      // 45d: l2i
      // 45e: ldc_w 931057484
      // 461: ixor
      // 462: idiv
      // 463: ldc2_w -921608007
      // 466: l2i
      // 467: ldc_w -65318224
      // 46a: ixor
      // 46b: iadd
      // 46c: ldc2_w -17566809
      // 46f: l2i
      // 470: ldc_w -1129413221
      // 473: ixor
      // 474: invokestatic java/lang/Math.max (II)I
      // 477: ldc2_w 1868948002
      // 47a: l2i
      // 47b: ldc_w 1762894719
      // 47e: ixor
      // 47f: ixor
      // 480: ldc2_w -1420750694
      // 483: l2i
      // 484: ldc_w -997122841
      // 487: ixor
      // 488: ixor
      // 489: istore 5
      // 48b: goto 135
      // 48e: ldc2_w 1091714596
      // 491: l2i
      // 492: ldc_w -894652507
      // 495: ixor
      // 496: ldc_w 251778108
      // 499: ixor
      // 49a: ldc2_w 1513763309
      // 49d: l2i
      // 49e: ldc_w -764530757
      // 4a1: ixor
      // 4a2: isub
      // 4a3: ldc_w 1368501335
      // 4a6: i2l
      // 4a7: ldc_w 1647657995
      // 4aa: i2l
      // 4ab: lxor
      // 4ac: l2i
      // 4ad: invokestatic java/lang/Math.max (II)I
      // 4b0: ldc_w -1064637502
      // 4b3: i2l
      // 4b4: ldc_w -952940922
      // 4b7: i2l
      // 4b8: lxor
      // 4b9: l2i
      // 4ba: isub
      // 4bb: istore 5
      // 4bd: goto 135
      // 4c0: ldc_w 1289879303
      // 4c3: i2l
      // 4c4: ldc_w 47207089
      // 4c7: i2l
      // 4c8: lxor
      // 4c9: l2i
      // 4ca: istore 5
      // 4cc: iload 5
      // 4ce: ldc2_w 411279074
      // 4d1: l2i
      // 4d2: ldc_w 1984674909
      // 4d5: ixor
      // 4d6: invokestatic com/nnpg/aliceclient/access/b/km.bk (II)I
      // 4d9: istore 5
      // 4db: goto 164
      // 4de: ldc_w 691778778
      // 4e1: i2l
      // 4e2: ldc_w -187099736
      // 4e5: i2l
      // 4e6: lxor
      // 4e7: l2i
      // 4e8: ldc_w -509886911
      // 4eb: i2l
      // 4ec: ldc_w -860805170
      // 4ef: i2l
      // 4f0: lxor
      // 4f1: l2i
      // 4f2: imul
      // 4f3: ldc_w -1462378809
      // 4f6: i2l
      // 4f7: ldc_w -1462378805
      // 4fa: i2l
      // 4fb: lxor
      // 4fc: l2i
      // 4fd: idiv
      // 4fe: ldc2_w 1647723456
      // 501: l2i
      // 502: ldc_w -2128721134
      // 505: ixor
      // 506: iadd
      // 507: ldc_w 1613133002
      // 50a: i2l
      // 50b: ldc_w 179895232
      // 50e: i2l
      // 50f: lxor
      // 510: l2i
      // 511: ixor
      // 512: istore 5
      // 514: goto 164
      // 517: ldc_w 2084606508
      // 51a: i2l
      // 51b: ldc_w 1974932538
      // 51e: i2l
      // 51f: lxor
      // 520: l2i
      // 521: ldc_w 1071728521
      // 524: i2l
      // 525: ldc_w 313978198
      // 528: i2l
      // 529: lxor
      // 52a: l2i
      // 52b: ixor
      // 52c: ldc2_w -106835544
      // 52f: l2i
      // 530: ldc_w -1418348003
      // 533: ixor
      // 534: iadd
      // 535: ldc2_w 1686652323
      // 538: l2i
      // 539: ldc_w -63174807
      // 53c: ixor
      // 53d: ixor
      // 53e: ldc2_w -2081470695
      // 541: l2i
      // 542: ldc_w -533880224
      // 545: ixor
      // 546: isub
      // 547: istore 5
      // 549: goto 164
      // 54c: ldc_w 360324253
      // 54f: i2l
      // 550: ldc_w -929514001
      // 553: i2l
      // 554: lxor
      // 555: l2i
      // 556: istore 5
      // 558: iload 5
      // 55a: ldc2_w 229217570
      // 55d: l2i
      // 55e: ldc_w 1892425603
      // 561: ixor
      // 562: invokestatic com/nnpg/aliceclient/access/b/km.bl (II)I
      // 565: istore 5
      // 567: goto 164
      // 56a: ldc_w -1479200278
      // 56d: i2l
      // 56e: ldc_w -639282593
      // 571: i2l
      // 572: lxor
      // 573: l2i
      // 574: ldc2_w 1984221699
      // 577: l2i
      // 578: ldc_w 1023307981
      // 57b: ixor
      // 57c: ixor
      // 57d: ldc2_w 101632957
      // 580: l2i
      // 581: ldc_w -79794906
      // 584: ixor
      // 585: iadd
      // 586: ldc2_w -322987288
      // 589: l2i
      // 58a: ldc_w 1097133627
      // 58d: ixor
      // 58e: invokestatic java/lang/Math.max (II)I
      // 591: ldc_w 11634397
      // 594: i2l
      // 595: ldc_w -1744297126
      // 598: i2l
      // 599: lxor
      // 59a: l2i
      // 59b: imul
      // 59c: ldc_w -1657648655
      // 59f: i2l
      // 5a0: ldc_w 2008250063
      // 5a3: i2l
      // 5a4: lxor
      // 5a5: l2i
      // 5a6: isub
      // 5a7: istore 5
      // 5a9: goto 19c
      // 5ac: ldc2_w 1202439398
      // 5af: l2i
      // 5b0: ldc_w -1411530393
      // 5b3: ixor
      // 5b4: ldc_w -1101125514
      // 5b7: i2l
      // 5b8: ldc_w -1221371494
      // 5bb: i2l
      // 5bc: lxor
      // 5bd: l2i
      // 5be: isub
      // 5bf: ldc2_w -1396937076
      // 5c2: l2i
      // 5c3: ldc_w -153116617
      // 5c6: ixor
      // 5c7: iadd
      // 5c8: istore 5
      // 5ca: goto 1b4
      // 5cd: ldc_w 770534591
      // 5d0: i2l
      // 5d1: ldc_w 1520945621
      // 5d4: i2l
      // 5d5: lxor
      // 5d6: l2i
      // 5d7: istore 5
      // 5d9: iload 5
      // 5db: ldc_w -159211194
      // 5de: i2l
      // 5df: ldc_w -1662695658
      // 5e2: i2l
      // 5e3: lxor
      // 5e4: l2i
      // 5e5: invokestatic com/nnpg/aliceclient/access/b/km.bm (II)I
      // 5e8: istore 5
      // 5ea: goto 164
      // 5ed: ldc2_w -198258852
      // 5f0: l2i
      // 5f1: ldc_w -836405884
      // 5f4: ixor
      // 5f5: ldc2_w -1328077429
      // 5f8: l2i
      // 5f9: ldc_w -1328077427
      // 5fc: ixor
      // 5fd: idiv
      // 5fe: ldc_w 643813632
      // 601: i2l
      // 602: ldc_w -1542538467
      // 605: i2l
      // 606: lxor
      // 607: l2i
      // 608: ixor
      // 609: istore 5
      // 60b: goto 164
      // 60e: ldc2_w 1276853051
      // 611: l2i
      // 612: ldc_w 1988946034
      // 615: ixor
      // 616: istore 5
      // 618: iload 5
      // 61a: ldc2_w -534100544
      // 61d: l2i
      // 61e: ldc_w -223216870
      // 621: ixor
      // 622: invokestatic com/nnpg/aliceclient/access/b/km.bn (II)I
      // 625: istore 5
      // 627: goto 1e4
      // 62a: ldc_w -1109008060
      // 62d: i2l
      // 62e: ldc_w -1927744917
      // 631: i2l
      // 632: lxor
      // 633: l2i
      // 634: ldc2_w 1895418114
      // 637: l2i
      // 638: ldc_w 1130434973
      // 63b: ixor
      // 63c: imul
      // 63d: ldc2_w 1722733676
      // 640: l2i
      // 641: ldc_w 1964724808
      // 644: ixor
      // 645: iadd
      // 646: ldc2_w 1132950599
      // 649: l2i
      // 64a: ldc_w -1580529004
      // 64d: ixor
      // 64e: imul
      // 64f: ldc2_w -26026444
      // 652: l2i
      // 653: ldc_w 304508485
      // 656: ixor
      // 657: imul
      // 658: ldc_w -80543040
      // 65b: i2l
      // 65c: ldc_w 1577515096
      // 65f: i2l
      // 660: lxor
      // 661: l2i
      // 662: iadd
      // 663: istore 5
      // 665: goto 164
      // 668: ldc_w 230391104
      // 66b: i2l
      // 66c: ldc_w 44413945
      // 66f: i2l
      // 670: lxor
      // 671: l2i
      // 672: ldc2_w -154452096
      // 675: l2i
      // 676: ldc_w -1215237546
      // 679: ixor
      // 67a: ixor
      // 67b: ldc2_w -101251806
      // 67e: l2i
      // 67f: ldc_w -1210046808
      // 682: ixor
      // 683: isub
      // 684: ldc2_w 592515936
      // 687: l2i
      // 688: ldc_w -72482261
      // 68b: ixor
      // 68c: imul
      // 68d: ldc_w 255257998
      // 690: i2l
      // 691: ldc_w -761080403
      // 694: i2l
      // 695: lxor
      // 696: l2i
      // 697: ixor
      // 698: istore 5
      // 69a: goto 164
      // 69d: ldc_w -1121030222
      // 6a0: i2l
      // 6a1: ldc_w -1915519843
      // 6a4: i2l
      // 6a5: lxor
      // 6a6: l2i
      // 6a7: istore 5
      // 6a9: iload 5
      // 6ab: ldc_w 1159067516
      // 6ae: invokestatic com/nnpg/aliceclient/access/b/km.bo (II)I
      // 6b1: istore 5
      // 6b3: goto 164
      // 6b6: ldc_w -1869829604
      // 6b9: i2l
      // 6ba: ldc_w 1433212500
      // 6bd: i2l
      // 6be: lxor
      // 6bf: l2i
      // 6c0: ldc_w 1573826447
      // 6c3: i2l
      // 6c4: ldc_w 1182919720
      // 6c7: i2l
      // 6c8: lxor
      // 6c9: l2i
      // 6ca: imul
      // 6cb: ldc2_w -192659103
      // 6ce: l2i
      // 6cf: ldc_w -192659093
      // 6d2: ixor
      // 6d3: idiv
      // 6d4: ldc2_w 1209496912
      // 6d7: l2i
      // 6d8: ldc_w 1850873000
      // 6db: ixor
      // 6dc: invokestatic java/lang/Math.max (II)I
      // 6df: ldc_w 1695936373
      // 6e2: i2l
      // 6e3: ldc_w 1737339557
      // 6e6: i2l
      // 6e7: lxor
      // 6e8: l2i
      // 6e9: ixor
      // 6ea: ldc2_w -1326879253
      // 6ed: l2i
      // 6ee: ldc_w -674638618
      // 6f1: ixor
      // 6f2: iadd
      // 6f3: istore 5
      // 6f5: goto 164
      // 6f8: ldc_w 1488677633
      // 6fb: i2l
      // 6fc: ldc_w -53785478
      // 6ff: i2l
      // 700: lxor
      // 701: l2i
      // 702: istore 5
      // 704: iload 5
      // 706: ldc_w -1219369729
      // 709: i2l
      // 70a: ldc_w 286705695
      // 70d: i2l
      // 70e: lxor
      // 70f: l2i
      // 710: invokestatic com/nnpg/aliceclient/access/b/km.bp (II)I
      // 713: istore 5
      // 715: goto 164
      // 718: ldc_w 191238066
      // 71b: i2l
      // 71c: ldc_w -141684703
      // 71f: i2l
      // 720: lxor
      // 721: l2i
      // 722: ldc_w 1048737652
      // 725: i2l
      // 726: ldc_w -1799180068
      // 729: i2l
      // 72a: lxor
      // 72b: l2i
      // 72c: ixor
      // 72d: ldc2_w 2011041139
      // 730: l2i
      // 731: ldc_w -217009095
      // 734: ixor
      // 735: invokestatic java/lang/Math.max (II)I
      // 738: ldc_w 1160082597
      // 73b: i2l
      // 73c: ldc_w -1576008156
      // 73f: i2l
      // 740: lxor
      // 741: l2i
      // 742: iadd
      // 743: istore 5
      // 745: goto 1cc
      // try (60 -> 97): 871 null
      // try (103 -> 109): 871 null
      // try (114 -> 116): 871 null
   }

   private static void n(int var0) {
      int var1 = 657624730;
      var1 = km.j(var1, -541056120);

      while (true) {
         int var10000;
         switch (var1) {
            case 1292611284:
               throw null;
            case 1292611285:
               if (var0 != C.a.player.getInventory().getSelectedSlot()) {
                  var1 = 579913556;
                  var1 = km.h(var1, -526787322);
               } else {
                  var1 = Math.max(819635985, -1150437188) - (-472975304);
               }
               continue;
            case 1292611286:
               var10000 = 1;
               var1 = 1040740007;
               var1 = km.i(var1, -1174294075);
               break;
            case 1292611287:
               return;
            case 1292611288:
            default:
               if (C.a.player != null) {
                  var1 = 580804035;
                  var1 = km.g(var1, 618125482);
               } else {
                  var1 = (-1701534938) + 1598347435 - (-1395798790);
               }
               continue;
            case 1292611289:
               var10000 = 0;
               var1 = Math.max(1040740007, -1097873305) - 1379508146;
         }

         switch (var1) {
            case -338768139:
            default:
               l = (boolean)var10000;
               var1 = -1701534938 + 1598347435 - (-1395798790);
               break;
            case -338768138:
               fI.m(
                  Long.parseUnsignedLong("ci79m5044vgcm", 32) ^ -3954945352195391087L,
                  Long.parseUnsignedLong("6s8ll6hbdfchr", 32) ^ 7936104729780138619L,
                  Long.parseUnsignedLong("1qvpqhmehm8m1", 32) ^ 2125481929042764480L
               );
               vZ.values();
               return;
         }
      }
   }

   private static boolean o(int param0, int param1) {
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
      // 000: ldc_w 1013664715
      // 003: i2l
      // 004: ldc_w 1701298726
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w 1804979717
      // 00d: i2l
      // 00e: ldc_w -1450106230
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: isub
      // 015: ldc_w -1249548840
      // 018: i2l
      // 019: ldc_w -632695786
      // 01c: i2l
      // 01d: lxor
      // 01e: l2i
      // 01f: iadd
      // 020: ldc_w -502425824
      // 023: i2l
      // 024: ldc_w -9360606
      // 027: i2l
      // 028: lxor
      // 029: l2i
      // 02a: iadd
      // 02b: ldc_w -1037183557
      // 02e: i2l
      // 02f: ldc_w 446363314
      // 032: i2l
      // 033: lxor
      // 034: l2i
      // 035: imul
      // 036: ldc2_w -2046963175
      // 039: l2i
      // 03a: ldc_w 5845732
      // 03d: ixor
      // 03e: ixor
      // 03f: istore 5
      // 041: goto 09c
      // 044: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 047: dup
      // 048: astore 2
      // 049: monitorenter
      // 04a: goto 1e6
      // 04d: new com/nnpg/aliceclient/access/b/mU
      // 050: dup
      // 051: iload 0
      // 052: iload 1
      // 053: invokestatic java/lang/System.currentTimeMillis ()J
      // 056: invokespecial com/nnpg/aliceclient/access/b/mU.<init> (IIJ)V
      // 059: astore 3
      // 05a: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 05d: aload 3
      // 05e: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 061: iload 1
      // 062: invokestatic com/nnpg/aliceclient/access/b/af.m (I)Z
      // 065: ifeq 206
      // 068: goto 224
      // 06b: ldc2_w -1517703645
      // 06e: l2i
      // 06f: ldc_w -1517703646
      // 072: ixor
      // 073: aload 2
      // 074: monitorexit
      // 075: goto 242
      // 078: ireturn
      // 079: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 07c: aload 3
      // 07d: invokevirtual java/util/ArrayDeque.remove (Ljava/lang/Object;)Z
      // 080: pop
      // 081: invokestatic com/nnpg/aliceclient/access/b/af.k ()V
      // 084: ldc2_w 1527685382
      // 087: l2i
      // 088: ldc_w 1527685382
      // 08b: ixor
      // 08c: aload 2
      // 08d: monitorexit
      // 08e: goto 260
      // 091: ireturn
      // 092: astore 4
      // 094: aload 2
      // 095: monitorexit
      // 096: goto 27c
      // 099: aload 4
      // 09b: athrow
      // 09c: iload 5
      // 09e: tableswitch -90 -1394192797 -1394192796 -90 150
      // 0b4: iload 5
      // 0b6: tableswitch -105 -99545450 -99545449 -105 126
      // 0cc: iload 5
      // 0ce: tableswitch -99 534141858 534141860 -99 -85 202
      // 0e8: iload 5
      // 0ea: tableswitch -114 -1089345021 -1089345019 -114 -89 182
      // 104: iload 5
      // 106: tableswitch -116 1394994132 1394994133 186 -116
      // 11c: iload 5
      // 11e: tableswitch -133 -1253550703 -1253550702 -133 166
      // 134: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 137: bipush 19
      // 139: aaload
      // 13a: bipush 32
      // 13c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 13f: ldc2_w -5035552271263101431
      // 142: lxor
      // 143: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 146: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 149: bipush 15
      // 14b: aaload
      // 14c: bipush 32
      // 14e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 151: ldc2_w -6540081472583369231
      // 154: lxor
      // 155: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 158: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 15b: bipush 16
      // 15d: aaload
      // 15e: bipush 32
      // 160: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 163: ldc2_w -868536165869948316
      // 166: lxor
      // 167: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 16a: invokestatic com/nnpg/aliceclient/access/b/pq.p (DDD)Ljava/lang/Double;
      // 16d: pop
      // 16e: ldc_w -181557332
      // 171: i2l
      // 172: ldc_w -181557331
      // 175: i2l
      // 176: lxor
      // 177: l2i
      // 178: ldc2_w -1360379612
      // 17b: l2i
      // 17c: ldc_w -1360379548
      // 17f: ixor
      // 180: ldc_w 237016215
      // 183: i2l
      // 184: ldc_w 237016214
      // 187: i2l
      // 188: lxor
      // 189: l2i
      // 18a: ldc_w 992622230
      // 18d: i2l
      // 18e: ldc_w 992622231
      // 191: i2l
      // 192: lxor
      // 193: l2i
      // 194: invokestatic com/nnpg/aliceclient/access/b/G.r (IIZI)I
      // 197: ireturn
      // 198: nop
      // 199: invokestatic com/nnpg/aliceclient/access/b/fg.a ()Z
      // 19c: pop
      // 19d: goto 06b
      // 1a0: pop
      // 1a1: ldc_w 201137303
      // 1a4: i2l
      // 1a5: ldc_w 201137302
      // 1a8: i2l
      // 1a9: lxor
      // 1aa: l2i
      // 1ab: ldc2_w -1000823020
      // 1ae: l2i
      // 1af: ldc_w -1000823020
      // 1b2: ixor
      // 1b3: invokestatic com/nnpg/aliceclient/access/b/kx.t (II)[I
      // 1b6: pop
      // 1b7: ldc2_w 377341573
      // 1ba: l2i
      // 1bb: ldc_w 377341572
      // 1be: ixor
      // 1bf: ireturn
      // 1c0: nop
      // 1c1: pop
      // 1c2: aconst_null
      // 1c3: athrow
      // 1c4: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 1c7: bipush 18
      // 1c9: aaload
      // 1ca: bipush 32
      // 1cc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1cf: ldc2_w 6294934240339167541
      // 1d2: lxor
      // 1d3: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 1d6: bipush 17
      // 1d8: aaload
      // 1d9: bipush 32
      // 1db: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1de: ldc2_w -7917811782253563884
      // 1e1: lxor
      // 1e2: invokestatic com/nnpg/aliceclient/access/b/eH.g (JJ)I
      // 1e5: ireturn
      // 1e6: ldc_w -615418113
      // 1e9: i2l
      // 1ea: ldc_w 211286670
      // 1ed: i2l
      // 1ee: lxor
      // 1ef: l2i
      // 1f0: istore 5
      // 1f2: iload 5
      // 1f4: ldc_w -653899956
      // 1f7: i2l
      // 1f8: ldc_w 282614167
      // 1fb: i2l
      // 1fc: lxor
      // 1fd: l2i
      // 1fe: invokestatic com/nnpg/aliceclient/access/b/km.a (II)I
      // 201: istore 5
      // 203: goto 0b4
      // 206: ldc_w 446863102
      // 209: i2l
      // 20a: ldc_w -226621559
      // 20d: i2l
      // 20e: lxor
      // 20f: l2i
      // 210: istore 5
      // 212: iload 5
      // 214: ldc2_w -1989853056
      // 217: l2i
      // 218: ldc_w -1162673581
      // 21b: ixor
      // 21c: invokestatic com/nnpg/aliceclient/access/b/km.b (II)I
      // 21f: istore 5
      // 221: goto 0cc
      // 224: ldc_w 1966034187
      // 227: i2l
      // 228: ldc_w 1530044627
      // 22b: i2l
      // 22c: lxor
      // 22d: l2i
      // 22e: istore 5
      // 230: iload 5
      // 232: ldc2_w -1388707264
      // 235: l2i
      // 236: ldc_w 519160239
      // 239: ixor
      // 23a: invokestatic com/nnpg/aliceclient/access/b/km.c (II)I
      // 23d: istore 5
      // 23f: goto 0cc
      // 242: ldc2_w 2029099295
      // 245: l2i
      // 246: ldc_w 264275171
      // 249: ixor
      // 24a: istore 5
      // 24c: iload 5
      // 24e: ldc_w 995259208
      // 251: i2l
      // 252: ldc_w 359594232
      // 255: i2l
      // 256: lxor
      // 257: l2i
      // 258: invokestatic com/nnpg/aliceclient/access/b/km.d (II)I
      // 25b: istore 5
      // 25d: goto 0e8
      // 260: ldc2_w -1154982069
      // 263: l2i
      // 264: ldc_w -1101358231
      // 267: ixor
      // 268: istore 5
      // 26a: iload 5
      // 26c: ldc2_w -2111182712
      // 26f: l2i
      // 270: ldc_w -307537377
      // 273: ixor
      // 274: invokestatic com/nnpg/aliceclient/access/b/km.e (II)I
      // 277: istore 5
      // 279: goto 0e8
      // 27c: ldc_w 1086027860
      // 27f: i2l
      // 280: ldc_w 1385000307
      // 283: i2l
      // 284: lxor
      // 285: l2i
      // 286: ldc_w 775437814
      // 289: i2l
      // 28a: ldc_w 1179820110
      // 28d: i2l
      // 28e: lxor
      // 28f: l2i
      // 290: iadd
      // 291: ldc_w 1917869974
      // 294: i2l
      // 295: ldc_w -1111967528
      // 298: i2l
      // 299: lxor
      // 29a: l2i
      // 29b: ixor
      // 29c: istore 5
      // 29e: goto 11c
      // 2a1: ldc_w 592779413
      // 2a4: i2l
      // 2a5: ldc_w 756738903
      // 2a8: i2l
      // 2a9: lxor
      // 2aa: l2i
      // 2ab: istore 5
      // 2ad: iload 5
      // 2af: ldc_w -2018569772
      // 2b2: i2l
      // 2b3: ldc_w -516083000
      // 2b6: i2l
      // 2b7: lxor
      // 2b8: l2i
      // 2b9: invokestatic com/nnpg/aliceclient/access/b/km.f (II)I
      // 2bc: istore 5
      // 2be: goto 104
      // try (46 -> 67): 288 null
      // try (68 -> 80): 288 null
      // try (81 -> 85): 288 null
   }

   private static void p(int param0) {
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
      // 000: ldc_w -1598813477
      // 003: i2l
      // 004: ldc_w -1231375303
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 6
      // 00c: iload 6
      // 00e: ldc_w 1997214431
      // 011: invokestatic com/nnpg/aliceclient/access/b/km.am (II)I
      // 014: istore 6
      // 016: goto 10a
      // 019: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 01c: dup
      // 01d: astore 1
      // 01e: monitorenter
      // 01f: goto 28c
      // 022: nop
      // 023: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 026: bipush 14
      // 028: aaload
      // 029: bipush 32
      // 02b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 02e: ldc2_w 1745891510497701077
      // 031: lxor
      // 032: invokestatic com/nnpg/aliceclient/access/b/iu.F (J)Ljava/lang/String;
      // 035: pop
      // 036: ldc2_w -1131957630
      // 039: l2i
      // 03a: ldc_w -1131957624
      // 03d: ixor
      // 03e: ldc_w 2133962007
      // 041: i2l
      // 042: ldc_w -2133962008
      // 045: i2l
      // 046: lxor
      // 047: l2i
      // 048: ldc2_w -979753228
      // 04b: l2i
      // 04c: ldc_w 979753227
      // 04f: ixor
      // 050: ldc_w -110194511
      // 053: i2l
      // 054: ldc_w -110194447
      // 057: i2l
      // 058: lxor
      // 059: l2i
      // 05a: ldc_w -1167270348
      // 05d: i2l
      // 05e: ldc_w -1167270347
      // 061: i2l
      // 062: lxor
      // 063: l2i
      // 064: ldc_w -432424403
      // 067: i2l
      // 068: ldc_w 432423916
      // 06b: i2l
      // 06c: lxor
      // 06d: l2i
      // 06e: ldc_w 781264447
      // 071: i2l
      // 072: ldc_w 781264475
      // 075: i2l
      // 076: lxor
      // 077: l2i
      // 078: invokestatic com/nnpg/aliceclient/access/b/uL.g (IIIIIII)[I
      // 07b: pop
      // 07c: ldc2_w -1093686112
      // 07f: l2i
      // 080: ldc_w -1093686112
      // 083: ixor
      // 084: istore 2
      // 085: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 088: invokevirtual java/util/ArrayDeque.iterator ()Ljava/util/Iterator;
      // 08b: astore 3
      // 08c: goto 2d2
      // 08f: aload 3
      // 090: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 095: ifeq 2ee
      // 098: goto 323
      // 09b: aload 3
      // 09c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a1: checkcast com/nnpg/aliceclient/access/b/mU
      // 0a4: invokevirtual com/nnpg/aliceclient/access/b/mU.a ()I
      // 0a7: iload 0
      // 0a8: if_icmpeq 35a
      // 0ab: goto 37d
      // 0ae: goto 3a0
      // 0b1: aload 3
      // 0b2: invokeinterface java/util/Iterator.remove ()V 1
      // 0b7: ldc_w -496594875
      // 0ba: i2l
      // 0bb: ldc_w -496594876
      // 0be: i2l
      // 0bf: lxor
      // 0c0: l2i
      // 0c1: istore 2
      // 0c2: goto 3e4
      // 0c5: iload 2
      // 0c6: ifne 400
      // 0c9: goto 41e
      // 0cc: aload 1
      // 0cd: monitorexit
      // 0ce: goto 44a
      // 0d1: return
      // 0d2: getstatic com/nnpg/aliceclient/access/b/af.g Ljava/util/ArrayDeque;
      // 0d5: invokevirtual java/util/ArrayDeque.peek ()Ljava/lang/Object;
      // 0d8: checkcast com/nnpg/aliceclient/access/b/mU
      // 0db: astore 4
      // 0dd: aload 4
      // 0df: ifnull 474
      // 0e2: goto 4b8
      // 0e5: aload 4
      // 0e7: invokevirtual com/nnpg/aliceclient/access/b/mU.b ()I
      // 0ea: invokestatic com/nnpg/aliceclient/access/b/af.m (I)Z
      // 0ed: pop
      // 0ee: aload 1
      // 0ef: monitorexit
      // 0f0: goto 4d9
      // 0f3: return
      // 0f4: invokestatic com/nnpg/aliceclient/access/b/af.k ()V
      // 0f7: aload 1
      // 0f8: monitorexit
      // 0f9: goto 4fc
      // 0fc: goto 533
      // 0ff: astore 5
      // 101: aload 1
      // 102: monitorexit
      // 103: goto 55a
      // 106: aload 5
      // 108: athrow
      // 109: return
      // 10a: iload 6
      // 10c: tableswitch -243 1326470349 1326470350 188 -243
      // 124: iload 6
      // 126: tableswitch -170 -1760401346 -1760401345 -260 -170
      // 13c: iload 6
      // 13e: tableswitch -175 945769861 945769869 -121 -108 -175 -109 -114 -141 -144 -163 138
      // 170: iload 6
      // 172: tableswitch -141 977378633 977378638 -105 -141 -126 -127 91 -118
      // 198: iload 6
      // 19a: tableswitch -155 1440150592 1440150593 -155 106
      // 1b0: iload 6
      // 1b2: tableswitch -172 -1071264685 -1071264684 -172 114
      // 1c8: invokestatic com/nnpg/aliceclient/bridge/VelocityPlusPlusBridge.shouldCancelPushOutOfBlocks ()Z
      // 1cb: pop
      // 1cc: return
      // 1cd: nop
      // 1ce: ldc_w -48318273
      // 1d1: i2l
      // 1d2: ldc_w -48318273
      // 1d5: i2l
      // 1d6: lxor
      // 1d7: l2i
      // 1d8: ldc_w 1888289102
      // 1db: i2l
      // 1dc: ldc_w 1888289102
      // 1df: i2l
      // 1e0: lxor
      // 1e1: l2i
      // 1e2: invokestatic com/nnpg/aliceclient/modules/autobuild/FluidWork.setSupplyShortage (ZZ)Z
      // 1e5: pop
      // 1e6: ldc_w 2133057319
      // 1e9: i2l
      // 1ea: ldc_w 193599748
      // 1ed: i2l
      // 1ee: lxor
      // 1ef: l2i
      // 1f0: istore 6
      // 1f2: iload 6
      // 1f4: ldc2_w 1456336860
      // 1f7: l2i
      // 1f8: ldc_w -1099899936
      // 1fb: ixor
      // 1fc: invokestatic com/nnpg/aliceclient/access/b/km.ah (II)I
      // 1ff: istore 6
      // 201: goto 170
      // 204: pop
      // 205: ldc_w 810592363
      // 208: i2l
      // 209: ldc_w 810592363
      // 20c: i2l
      // 20d: lxor
      // 20e: l2i
      // 20f: ldc2_w 1995021090
      // 212: l2i
      // 213: ldc_w -1995021091
      // 216: ixor
      // 217: ldc2_w -494251625
      // 21a: l2i
      // 21b: ldc_w 494251624
      // 21e: ixor
      // 21f: invokestatic com/nnpg/aliceclient/access/b/bX.h (III)Z
      // 222: pop
      // 223: return
      // 224: nop
      // 225: ldc_w 183269188
      // 228: i2l
      // 229: ldc_w 183269197
      // 22c: i2l
      // 22d: lxor
      // 22e: l2i
      // 22f: invokestatic com/nnpg/aliceclient/access/b/gM.h (I)I
      // 232: pop
      // 233: ldc2_w 387952646
      // 236: l2i
      // 237: ldc_w 387952710
      // 23a: ixor
      // 23b: ldc2_w -1738177392
      // 23e: l2i
      // 23f: ldc_w 1738177391
      // 242: ixor
      // 243: ldc2_w -391567233
      // 246: l2i
      // 247: ldc_w -391567235
      // 24a: ixor
      // 24b: invokestatic com/nnpg/aliceclient/access/b/eH.T (III)I
      // 24e: pop
      // 24f: ldc_w 267413928
      // 252: i2l
      // 253: ldc_w -5335623
      // 256: i2l
      // 257: lxor
      // 258: l2i
      // 259: ldc2_w -893684621
      // 25c: l2i
      // 25d: ldc_w 1086739195
      // 260: ixor
      // 261: invokestatic java/lang/Math.max (II)I
      // 264: ldc_w -1881839570
      // 267: i2l
      // 268: ldc_w 1188082875
      // 26b: i2l
      // 26c: lxor
      // 26d: l2i
      // 26e: iadd
      // 26f: ldc_w 1181068068
      // 272: i2l
      // 273: ldc_w -1155828515
      // 276: i2l
      // 277: lxor
      // 278: l2i
      // 279: invokestatic java/lang/Math.max (II)I
      // 27c: ldc_w 647000266
      // 27f: i2l
      // 280: ldc_w -177718003
      // 283: i2l
      // 284: lxor
      // 285: l2i
      // 286: ixor
      // 287: istore 6
      // 289: goto 1b0
      // 28c: ldc_w -244596947
      // 28f: i2l
      // 290: ldc_w 1559687644
      // 293: i2l
      // 294: lxor
      // 295: l2i
      // 296: ldc2_w -1044667634
      // 299: l2i
      // 29a: ldc_w 1178000632
      // 29d: ixor
      // 29e: isub
      // 29f: ldc_w -281936601
      // 2a2: i2l
      // 2a3: ldc_w 1350270500
      // 2a6: i2l
      // 2a7: lxor
      // 2a8: l2i
      // 2a9: invokestatic java/lang/Math.max (II)I
      // 2ac: ldc_w 594068186
      // 2af: i2l
      // 2b0: ldc_w 909734064
      // 2b3: i2l
      // 2b4: lxor
      // 2b5: l2i
      // 2b6: iadd
      // 2b7: ldc_w -602989993
      // 2ba: i2l
      // 2bb: ldc_w 1680629222
      // 2be: i2l
      // 2bf: lxor
      // 2c0: l2i
      // 2c1: imul
      // 2c2: ldc_w -325055183
      // 2c5: i2l
      // 2c6: ldc_w -665459877
      // 2c9: i2l
      // 2ca: lxor
      // 2cb: l2i
      // 2cc: iadd
      // 2cd: istore 6
      // 2cf: goto 124
      // 2d2: ldc2_w -674839053
      // 2d5: l2i
      // 2d6: ldc_w -173101724
      // 2d9: ixor
      // 2da: istore 6
      // 2dc: iload 6
      // 2de: ldc2_w -1835055866
      // 2e1: l2i
      // 2e2: ldc_w 1325111482
      // 2e5: ixor
      // 2e6: invokestatic com/nnpg/aliceclient/access/b/km.ai (II)I
      // 2e9: istore 6
      // 2eb: goto 13c
      // 2ee: ldc2_w -1390924595
      // 2f1: l2i
      // 2f2: ldc_w -1254269862
      // 2f5: ixor
      // 2f6: ldc2_w 58555387
      // 2f9: l2i
      // 2fa: ldc_w 1802630278
      // 2fd: ixor
      // 2fe: iadd
      // 2ff: ldc2_w -687429029
      // 302: l2i
      // 303: ldc_w 403881725
      // 306: ixor
      // 307: invokestatic java/lang/Math.max (II)I
      // 30a: ldc_w -194985646
      // 30d: i2l
      // 30e: ldc_w -194985648
      // 311: i2l
      // 312: lxor
      // 313: l2i
      // 314: idiv
      // 315: ldc2_w -2064915351
      // 318: l2i
      // 319: ldc_w 734091431
      // 31c: ixor
      // 31d: isub
      // 31e: istore 6
      // 320: goto 13c
      // 323: ldc2_w 1418722606
      // 326: l2i
      // 327: ldc_w 734297971
      // 32a: ixor
      // 32b: ldc_w -768392494
      // 32e: i2l
      // 32f: ldc_w 1220441733
      // 332: i2l
      // 333: lxor
      // 334: l2i
      // 335: ixor
      // 336: ldc2_w 53971949
      // 339: l2i
      // 33a: ldc_w 797606172
      // 33d: ixor
      // 33e: ixor
      // 33f: ldc2_w 1033385367
      // 342: l2i
      // 343: ldc_w 398522700
      // 346: ixor
      // 347: invokestatic java/lang/Math.max (II)I
      // 34a: ldc_w 802879331
      // 34d: i2l
      // 34e: ldc_w -568096724
      // 351: i2l
      // 352: lxor
      // 353: l2i
      // 354: isub
      // 355: istore 6
      // 357: goto 13c
      // 35a: ldc_w 898104012
      // 35d: i2l
      // 35e: ldc_w 149497296
      // 361: i2l
      // 362: lxor
      // 363: l2i
      // 364: ldc2_w 1517054496
      // 367: l2i
      // 368: ldc_w -1160615631
      // 36b: ixor
      // 36c: iadd
      // 36d: ldc_w 279903725
      // 370: i2l
      // 371: ldc_w -178034354
      // 374: i2l
      // 375: lxor
      // 376: l2i
      // 377: isub
      // 378: istore 6
      // 37a: goto 13c
      // 37d: ldc2_w -1649950409
      // 380: l2i
      // 381: ldc_w -103193421
      // 384: ixor
      // 385: ldc_w -1440620035
      // 388: i2l
      // 389: ldc_w 250008663
      // 38c: i2l
      // 38d: lxor
      // 38e: l2i
      // 38f: isub
      // 390: ldc_w 119594619
      // 393: i2l
      // 394: ldc_w 2139554762
      // 397: i2l
      // 398: lxor
      // 399: l2i
      // 39a: iadd
      // 39b: istore 6
      // 39d: goto 13c
      // 3a0: ldc_w 2094100621
      // 3a3: i2l
      // 3a4: ldc_w 1589188634
      // 3a7: i2l
      // 3a8: lxor
      // 3a9: l2i
      // 3aa: ldc_w 1415126512
      // 3ad: i2l
      // 3ae: ldc_w 601457579
      // 3b1: i2l
      // 3b2: lxor
      // 3b3: l2i
      // 3b4: isub
      // 3b5: ldc_w 1369139763
      // 3b8: i2l
      // 3b9: ldc_w 1369139765
      // 3bc: i2l
      // 3bd: lxor
      // 3be: l2i
      // 3bf: idiv
      // 3c0: ldc2_w -1421958557
      // 3c3: l2i
      // 3c4: ldc_w 1820893228
      // 3c7: ixor
      // 3c8: isub
      // 3c9: ldc2_w -169829610
      // 3cc: l2i
      // 3cd: ldc_w -1972149473
      // 3d0: ixor
      // 3d1: invokestatic java/lang/Math.max (II)I
      // 3d4: ldc_w -971330178
      // 3d7: i2l
      // 3d8: ldc_w -2116675344
      // 3db: i2l
      // 3dc: lxor
      // 3dd: l2i
      // 3de: ixor
      // 3df: istore 6
      // 3e1: goto 13c
      // 3e4: ldc2_w -1431120840
      // 3e7: l2i
      // 3e8: ldc_w -1298684753
      // 3eb: ixor
      // 3ec: istore 6
      // 3ee: iload 6
      // 3f0: ldc2_w 1534163443
      // 3f3: l2i
      // 3f4: ldc_w -317052713
      // 3f7: ixor
      // 3f8: invokestatic com/nnpg/aliceclient/access/b/km.aj (II)I
      // 3fb: istore 6
      // 3fd: goto 13c
      // 400: ldc2_w 766536775
      // 403: l2i
      // 404: ldc_w 1707592088
      // 407: ixor
      // 408: istore 6
      // 40a: iload 6
      // 40c: ldc_w 1544563977
      // 40f: i2l
      // 410: ldc_w -947560763
      // 413: i2l
      // 414: lxor
      // 415: l2i
      // 416: invokestatic com/nnpg/aliceclient/access/b/km.ak (II)I
      // 419: istore 6
      // 41b: goto 13c
      // 41e: ldc_w -37154913
      // 421: i2l
      // 422: ldc_w 1702972860
      // 425: i2l
      // 426: lxor
      // 427: l2i
      // 428: ldc2_w -55965683
      // 42b: l2i
      // 42c: ldc_w -1683767904
      // 42f: ixor
      // 430: ixor
      // 431: ldc2_w -930618569
      // 434: l2i
      // 435: ldc_w -930618568
      // 438: ixor
      // 439: idiv
      // 43a: ldc_w 849590848
      // 43d: i2l
      // 43e: ldc_w 180896387
      // 441: i2l
      // 442: lxor
      // 443: l2i
      // 444: iadd
      // 445: istore 6
      // 447: goto 13c
      // 44a: ldc2_w -783238562
      // 44d: l2i
      // 44e: ldc_w -418641540
      // 451: ixor
      // 452: ldc_w -709110215
      // 455: i2l
      // 456: ldc_w 2023807532
      // 459: i2l
      // 45a: lxor
      // 45b: l2i
      // 45c: ixor
      // 45d: ldc2_w -69004495
      // 460: l2i
      // 461: ldc_w -69004490
      // 464: ixor
      // 465: idiv
      // 466: ldc2_w -1652175110
      // 469: l2i
      // 46a: ldc_w 616101242
      // 46d: ixor
      // 46e: isub
      // 46f: istore 6
      // 471: goto 13c
      // 474: ldc2_w 554802112
      // 477: l2i
      // 478: ldc_w -1848116219
      // 47b: ixor
      // 47c: ldc_w -405069251
      // 47f: i2l
      // 480: ldc_w 1786838468
      // 483: i2l
      // 484: lxor
      // 485: l2i
      // 486: imul
      // 487: ldc_w -951808394
      // 48a: i2l
      // 48b: ldc_w 1387037054
      // 48e: i2l
      // 48f: lxor
      // 490: l2i
      // 491: ixor
      // 492: ldc_w 257276774
      // 495: i2l
      // 496: ldc_w 1713620671
      // 499: i2l
      // 49a: lxor
      // 49b: l2i
      // 49c: invokestatic java/lang/Math.max (II)I
      // 49f: ldc_w 252537051
      // 4a2: i2l
      // 4a3: ldc_w 626097551
      // 4a6: i2l
      // 4a7: lxor
      // 4a8: l2i
      // 4a9: iadd
      // 4aa: ldc2_w 1460022067
      // 4ad: l2i
      // 4ae: ldc_w -244768467
      // 4b1: ixor
      // 4b2: iadd
      // 4b3: istore 6
      // 4b5: goto 170
      // 4b8: ldc2_w 2112266457
      // 4bb: l2i
      // 4bc: ldc_w -1557532111
      // 4bf: ixor
      // 4c0: ldc2_w 1198966469
      // 4c3: l2i
      // 4c4: ldc_w 1198966470
      // 4c7: ixor
      // 4c8: idiv
      // 4c9: ldc_w 954721123
      // 4cc: i2l
      // 4cd: ldc_w 2109093279
      // 4d0: i2l
      // 4d1: lxor
      // 4d2: l2i
      // 4d3: iadd
      // 4d4: istore 6
      // 4d6: goto 170
      // 4d9: ldc2_w -271475627
      // 4dc: l2i
      // 4dd: ldc_w 1144556330
      // 4e0: ixor
      // 4e1: ldc2_w -1972098108
      // 4e4: l2i
      // 4e5: ldc_w 386130666
      // 4e8: ixor
      // 4e9: invokestatic java/lang/Math.max (II)I
      // 4ec: ldc_w -1883343359
      // 4ef: i2l
      // 4f0: ldc_w 504822834
      // 4f3: i2l
      // 4f4: lxor
      // 4f5: l2i
      // 4f6: ixor
      // 4f7: istore 6
      // 4f9: goto 170
      // 4fc: ldc2_w 1520908135
      // 4ff: l2i
      // 500: ldc_w -898588263
      // 503: ixor
      // 504: ldc_w 2001970556
      // 507: i2l
      // 508: ldc_w 980044464
      // 50b: i2l
      // 50c: lxor
      // 50d: l2i
      // 50e: isub
      // 50f: ldc2_w 2054432938
      // 512: l2i
      // 513: ldc_w 899530282
      // 516: ixor
      // 517: invokestatic java/lang/Math.max (II)I
      // 51a: ldc_w 1156399661
      // 51d: i2l
      // 51e: ldc_w -272653299
      // 521: i2l
      // 522: lxor
      // 523: l2i
      // 524: iadd
      // 525: ldc2_w -273066519
      // 528: l2i
      // 529: ldc_w -792955577
      // 52c: ixor
      // 52d: iadd
      // 52e: istore 6
      // 530: goto 170
      // 533: ldc_w 588420370
      // 536: i2l
      // 537: ldc_w 911790505
      // 53a: i2l
      // 53b: lxor
      // 53c: l2i
      // 53d: ldc_w -647226842
      // 540: i2l
      // 541: ldc_w 753069121
      // 544: i2l
      // 545: lxor
      // 546: l2i
      // 547: invokestatic java/lang/Math.max (II)I
      // 54a: ldc_w 424104592
      // 54d: i2l
      // 54e: ldc_w 910986082
      // 551: i2l
      // 552: lxor
      // 553: l2i
      // 554: ixor
      // 555: istore 6
      // 557: goto 170
      // 55a: ldc2_w 935389054
      // 55d: l2i
      // 55e: ldc_w 734940185
      // 561: ixor
      // 562: istore 6
      // 564: iload 6
      // 566: ldc2_w 479754304
      // 569: l2i
      // 56a: ldc_w 338323135
      // 56d: ixor
      // 56e: invokestatic com/nnpg/aliceclient/access/b/km.al (II)I
      // 571: istore 6
      // 573: goto 1b0
      // 576: ldc_w -255793237
      // 579: i2l
      // 57a: ldc_w -239261817
      // 57d: i2l
      // 57e: lxor
      // 57f: l2i
      // 580: ldc2_w 1650988625
      // 583: l2i
      // 584: ldc_w 1650988626
      // 587: ixor
      // 588: idiv
      // 589: ldc2_w 1270482142
      // 58c: l2i
      // 58d: ldc_w -518893808
      // 590: ixor
      // 591: isub
      // 592: istore 6
      // 594: goto 198
      // try (67 -> 104): 659 null
      // try (105 -> 119): 659 null
      // try (120 -> 124): 659 null
      // try (125 -> 129): 659 null
   }

   public static boolean q(String param0, int param1, int param2) {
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
      // 0000: ldc2_w -1327324078
      // 0003: l2i
      // 0004: ldc_w -1486917125
      // 0007: ixor
      // 0008: ldc2_w 1913318390
      // 000b: l2i
      // 000c: ldc_w 1705871501
      // 000f: ixor
      // 0010: ixor
      // 0011: ldc_w 517819635
      // 0014: i2l
      // 0015: ldc_w 1762898569
      // 0018: i2l
      // 0019: lxor
      // 001a: l2i
      // 001b: isub
      // 001c: ldc2_w -339114432
      // 001f: l2i
      // 0020: ldc_w 2068744556
      // 0023: ixor
      // 0024: invokestatic java/lang/Math.max (II)I
      // 0027: ldc2_w 111079855
      // 002a: l2i
      // 002b: ldc_w -512153912
      // 002e: ixor
      // 002f: iadd
      // 0030: ldc2_w -1948766992
      // 0033: l2i
      // 0034: ldc_w -1482744903
      // 0037: ixor
      // 0038: isub
      // 0039: istore 7
      // 003b: goto 03cd
      // 003e: invokestatic com/nnpg/aliceclient/access/b/cG.g ()Z
      // 0041: ifeq 072f
      // 0044: goto 074d
      // 0047: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 004a: bipush 70
      // 004c: aaload
      // 004d: new java/lang/StringBuilder
      // 0050: dup
      // 0051: invokespecial java/lang/StringBuilder.<init> ()V
      // 0054: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0057: bipush 49
      // 0059: aaload
      // 005a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 005d: aload 0
      // 005e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0061: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0064: bipush 53
      // 0066: aaload
      // 0067: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 006a: iload 1
      // 006b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 006e: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0071: bipush 50
      // 0073: aaload
      // 0074: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0077: iload 2
      // 0078: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 007b: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 007e: bipush 47
      // 0080: aaload
      // 0081: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0084: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 0087: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 008a: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 008d: bipush 61
      // 008f: aaload
      // 0090: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0093: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 0096: invokevirtual net/minecraft/client/MinecraftClient.isOnThread ()Z
      // 0099: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 009c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 009f: invokestatic com/nnpg/aliceclient/access/b/cG.h (Ljava/lang/String;Ljava/lang/String;)V
      // 00a2: goto 076b
      // 00a5: aload 0
      // 00a6: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 00a9: bipush 24
      // 00ab: aaload
      // 00ac: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 00af: ifeq 078c
      // 00b2: goto 07c3
      // 00b5: ldc2_w 1346185975
      // 00b8: l2i
      // 00b9: ldc_w 1346185974
      // 00bc: ixor
      // 00bd: ireturn
      // 00be: iload 1
      // 00bf: ldc2_w 1195168698
      // 00c2: l2i
      // 00c3: ldc_w -1195168699
      // 00c6: ixor
      // 00c7: if_icmpeq 07fe
      // 00ca: goto 0831
      // 00cd: iload 2
      // 00ce: ldc2_w -80948898
      // 00d1: l2i
      // 00d2: ldc_w 80948897
      // 00d5: ixor
      // 00d6: if_icmpne 0843
      // 00d9: goto 085f
      // 00dc: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 00df: bipush 39
      // 00e1: aaload
      // 00e2: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 00e5: bipush 58
      // 00e7: aaload
      // 00e8: invokestatic com/nnpg/aliceclient/access/b/cG.h (Ljava/lang/String;Ljava/lang/String;)V
      // 00eb: ldc_w -1196897721
      // 00ee: i2l
      // 00ef: ldc_w -1196897721
      // 00f2: i2l
      // 00f3: lxor
      // 00f4: l2i
      // 00f5: ireturn
      // 00f6: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 00f9: ldc2_w -675872879
      // 00fc: l2i
      // 00fd: ldc_w -675872880
      // 0100: ixor
      // 0101: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0104: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0107: goto 0898
      // 010a: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 010d: invokevirtual net/minecraft/client/MinecraftClient.isOnThread ()Z
      // 0110: ifne 08bd
      // 0113: goto 08db
      // 0116: aload 0
      // 0117: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 011a: bipush 22
      // 011c: aaload
      // 011d: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0120: ifne 08f9
      // 0123: goto 0912
      // 0126: iload 1
      // 0127: ldc_w -257560789
      // 012a: i2l
      // 012b: ldc_w -257560797
      // 012e: i2l
      // 012f: lxor
      // 0130: l2i
      // 0131: if_icmple 0947
      // 0134: goto 0982
      // 0137: ldc_w 1367854707
      // 013a: i2l
      // 013b: ldc_w 1367854707
      // 013e: i2l
      // 013f: lxor
      // 0140: l2i
      // 0141: istore 3
      // 0142: goto 09b0
      // 0145: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0148: ldc_w -865908853
      // 014b: i2l
      // 014c: ldc_w -865908853
      // 014f: i2l
      // 0150: lxor
      // 0151: l2i
      // 0152: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0155: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0158: iload 3
      // 0159: ireturn
      // 015a: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 015d: bipush 22
      // 015f: aaload
      // 0160: astore 0
      // 0161: goto 09d0
      // 0164: aload 0
      // 0165: astore 3
      // 0166: bipush -1
      // 0167: istore 4
      // 0169: aload 3
      // 016a: invokevirtual java/lang/String.hashCode ()I
      // 016d: lookupswitch 2370 4 -1955878649 2177 -1818460043 2221 -13898395 2272 759863996 2302
      // 0198: aload 3
      // 0199: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 019c: bipush 23
      // 019e: aaload
      // 019f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01a2: ifeq 0ac6
      // 01a5: goto 0add
      // 01a8: bipush 0
      // 01a9: istore 4
      // 01ab: goto 0af9
      // 01ae: aload 3
      // 01af: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 01b2: bipush 22
      // 01b4: aaload
      // 01b5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01b8: ifeq 0b17
      // 01bb: goto 0b3a
      // 01be: ldc2_w 1869869420
      // 01c1: l2i
      // 01c2: ldc_w 1869869421
      // 01c5: ixor
      // 01c6: istore 4
      // 01c8: goto 0b5d
      // 01cb: aload 3
      // 01cc: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 01cf: bipush 20
      // 01d1: aaload
      // 01d2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01d5: ifeq 0b80
      // 01d8: goto 0ba0
      // 01db: ldc2_w -1380667912
      // 01de: l2i
      // 01df: ldc_w -1380667910
      // 01e2: ixor
      // 01e3: istore 4
      // 01e5: goto 0bbe
      // 01e8: aload 3
      // 01e9: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 01ec: bipush 26
      // 01ee: aaload
      // 01ef: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01f2: ifeq 0bd8
      // 01f5: goto 0bf4
      // 01f8: ldc2_w 2106590751
      // 01fb: l2i
      // 01fc: ldc_w 2106590748
      // 01ff: ixor
      // 0200: istore 4
      // 0202: goto 0c10
      // 0205: iload 4
      // 0207: tableswitch 2745 0 3 2599 2627 2671 2715
      // 0224: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 0227: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 022a: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 022d: iload 1
      // 022e: invokevirtual net/minecraft/entity/player/PlayerInventory.setSelectedSlot (I)V
      // 0231: invokestatic com/nnpg/aliceclient/access/b/C.e ()V
      // 0234: ldc2_w -288719044
      // 0237: l2i
      // 0238: ldc_w -288719043
      // 023b: ixor
      // 023c: istore 5
      // 023e: goto 0cdf
      // 0241: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0244: ldc2_w 338128687
      // 0247: l2i
      // 0248: ldc_w 338128687
      // 024b: ixor
      // 024c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 024f: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0252: iload 5
      // 0254: ireturn
      // 0255: iload 1
      // 0256: iload 1
      // 0257: invokestatic com/nnpg/aliceclient/access/b/af.o (II)Z
      // 025a: ifne 0cff
      // 025d: goto 0d1b
      // 0260: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0263: bipush 65
      // 0265: aaload
      // 0266: invokestatic com/nnpg/aliceclient/access/b/af.r (Ljava/lang/String;)Z
      // 0269: ifeq 0d3b
      // 026c: goto 0d59
      // 026f: ldc2_w -1835536175
      // 0272: l2i
      // 0273: ldc_w -1835536176
      // 0276: ixor
      // 0277: goto 0d84
      // 027a: ldc2_w 1993587837
      // 027d: l2i
      // 027e: ldc_w 1993587837
      // 0281: ixor
      // 0282: goto 0da9
      // 0285: istore 5
      // 0287: goto 0dd5
      // 028a: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 028d: ldc_w -1654722801
      // 0290: i2l
      // 0291: ldc_w -1654722801
      // 0294: i2l
      // 0295: lxor
      // 0296: l2i
      // 0297: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 029a: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 029d: iload 5
      // 029f: ireturn
      // 02a0: iload 1
      // 02a1: ldc2_w 848489747
      // 02a4: l2i
      // 02a5: ldc_w 848489755
      // 02a8: ixor
      // 02a9: if_icmpgt 0df3
      // 02ac: goto 0e11
      // 02af: iload 1
      // 02b0: iload 1
      // 02b1: invokestatic com/nnpg/aliceclient/access/b/af.o (II)Z
      // 02b4: ifne 0e31
      // 02b7: goto 0e4d
      // 02ba: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 02bd: bipush 65
      // 02bf: aaload
      // 02c0: invokestatic com/nnpg/aliceclient/access/b/af.r (Ljava/lang/String;)Z
      // 02c3: ifeq 0e6b
      // 02c6: goto 0e87
      // 02c9: ldc_w 1623563440
      // 02cc: i2l
      // 02cd: ldc_w 1623563441
      // 02d0: i2l
      // 02d1: lxor
      // 02d2: l2i
      // 02d3: goto 0ea7
      // 02d6: ldc_w -306793736
      // 02d9: i2l
      // 02da: ldc_w -306793736
      // 02dd: i2l
      // 02de: lxor
      // 02df: l2i
      // 02e0: goto 0ed1
      // 02e3: istore 5
      // 02e5: goto 0ef1
      // 02e8: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 02eb: ldc2_w -490132100
      // 02ee: l2i
      // 02ef: ldc_w -490132100
      // 02f2: ixor
      // 02f3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 02f6: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 02f9: iload 5
      // 02fb: ireturn
      // 02fc: aload 0
      // 02fd: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0300: bipush 20
      // 0302: aaload
      // 0303: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0306: ifeq 0f0b
      // 0309: goto 0f2e
      // 030c: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 030f: bipush 25
      // 0311: aaload
      // 0312: goto 0f69
      // 0315: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0318: bipush 21
      // 031a: aaload
      // 031b: goto 0f85
      // 031e: iload 1
      // 031f: iload 2
      // 0320: invokestatic com/nnpg/aliceclient/access/b/af.u (Ljava/lang/String;II)V
      // 0323: iload 1
      // 0324: iload 2
      // 0325: invokestatic com/nnpg/aliceclient/access/b/af.o (II)Z
      // 0328: ifeq 0fa3
      // 032b: goto 0fc1
      // 032e: ldc2_w -460018988
      // 0331: l2i
      // 0332: ldc_w -460018987
      // 0335: ixor
      // 0336: istore 5
      // 0338: goto 0fdf
      // 033b: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 033e: ldc_w -258582147
      // 0341: i2l
      // 0342: ldc_w -258582147
      // 0345: i2l
      // 0346: lxor
      // 0347: l2i
      // 0348: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 034b: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 034e: iload 5
      // 0350: ireturn
      // 0351: aload 0
      // 0352: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0355: bipush 20
      // 0357: aaload
      // 0358: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 035b: ifeq 0fff
      // 035e: goto 1039
      // 0361: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0364: bipush 25
      // 0366: aaload
      // 0367: goto 1057
      // 036a: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 036d: bipush 21
      // 036f: aaload
      // 0370: goto 1083
      // 0373: iload 1
      // 0374: iload 2
      // 0375: invokestatic com/nnpg/aliceclient/access/b/af.u (Ljava/lang/String;II)V
      // 0378: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 037b: bipush 68
      // 037d: aaload
      // 037e: invokestatic com/nnpg/aliceclient/access/b/af.r (Ljava/lang/String;)Z
      // 0381: istore 5
      // 0383: goto 109f
      // 0386: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 0389: ldc_w 602506748
      // 038c: i2l
      // 038d: ldc_w 602506748
      // 0390: i2l
      // 0391: lxor
      // 0392: l2i
      // 0393: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0396: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0399: iload 5
      // 039b: ireturn
      // 039c: bipush 1
      // 039d: istore 3
      // 039e: goto 10bf
      // 03a1: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 03a4: ldc2_w -1669861674
      // 03a7: l2i
      // 03a8: ldc_w -1669861674
      // 03ab: ixor
      // 03ac: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 03af: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 03b2: iload 3
      // 03b3: ireturn
      // 03b4: astore 6
      // 03b6: goto 10de
      // 03b9: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 03bc: ldc2_w -775408742
      // 03bf: l2i
      // 03c0: ldc_w -775408742
      // 03c3: ixor
      // 03c4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 03c7: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 03ca: aload 6
      // 03cc: athrow
      // 03cd: iload 7
      // 03cf: tableswitch -913 1277669184 1277669198 -629 -794 -770 -904 -697 -755 -729 -785 -664 -681 -913 -619 -709 -810 393
      // 0418: iload 7
      // 041a: tableswitch -725 -1245870565 -1245870564 318 -725
      // 0430: iload 7
      // 0432: tableswitch -666 -457745613 -457745586 -387 -644 -586 -402 -451 -477 -440 -294 -376 -466 -310 -260 -348 -285 -570 -225 -150 -599 -615 -209 -628 -650 -361 -666 -200 297 -557 -526
      // 04b0: iload 7
      // 04b2: tableswitch -625 -1613108011 -1613108006 236 -375 -300 -458 -552 -625
      // 04d8: iload 7
      // 04da: tableswitch -597 -1018937046 -1018937044 -597 -503 373
      // 04f4: iload 7
      // 04f6: tableswitch -472 -1624626270 -1624626268 -387 -472 349
      // 0510: iload 7
      // 0512: tableswitch -369 -641500238 -641500237 406 -369
      // 0528: iload 7
      // 052a: tableswitch -374 739501313 739501314 385 -374
      // 0540: iload 7
      // 0542: tableswitch -393 973057365 973057366 402 -393
      // 0558: nop
      // 0559: aconst_null
      // 055a: athrow
      // 055b: nop
      // 055c: ldc2_w -766487767
      // 055f: l2i
      // 0560: ldc_w -766487731
      // 0563: ixor
      // 0564: ldc2_w 1272780199
      // 0567: l2i
      // 0568: ldc_w -1272780200
      // 056b: ixor
      // 056c: ldc2_w -755066121
      // 056f: l2i
      // 0570: ldc_w -755066121
      // 0573: ixor
      // 0574: ldc_w 2047190308
      // 0577: i2l
      // 0578: ldc_w 2047190315
      // 057b: i2l
      // 057c: lxor
      // 057d: l2i
      // 057e: invokestatic com/nnpg/aliceclient/access/b/J.s (IIII)I
      // 0581: pop
      // 0582: ldc2_w 933357880
      // 0585: l2i
      // 0586: ldc_w 373052385
      // 0589: ixor
      // 058a: istore 7
      // 058c: iload 7
      // 058e: ldc2_w 124932752
      // 0591: l2i
      // 0592: ldc_w 1313197853
      // 0595: ixor
      // 0596: invokestatic com/nnpg/aliceclient/access/b/km.bt (II)I
      // 0599: istore 7
      // 059b: goto 0430
      // 059e: nop
      // 059f: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.claimEmergencyExternalInventoryEpoch ()Z
      // 05a2: pop
      // 05a3: ldc_w -447495939
      // 05a6: i2l
      // 05a7: ldc_w 447495938
      // 05aa: i2l
      // 05ab: lxor
      // 05ac: l2i
      // 05ad: ldc_w 858996459
      // 05b0: i2l
      // 05b1: ldc_w 858996459
      // 05b4: i2l
      // 05b5: lxor
      // 05b6: l2i
      // 05b7: ldc_w -1117436096
      // 05ba: i2l
      // 05bb: ldc_w -1117436087
      // 05be: i2l
      // 05bf: lxor
      // 05c0: l2i
      // 05c1: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 05c4: bipush 64
      // 05c6: aaload
      // 05c7: bipush 32
      // 05c9: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 05cc: ldc2_w -6493878324338839579
      // 05cf: lxor
      // 05d0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 05d3: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 05d6: bipush 66
      // 05d8: aaload
      // 05d9: bipush 32
      // 05db: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 05de: ldc2_w 3456304727840510938
      // 05e1: lxor
      // 05e2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 05e5: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 05e8: bipush 69
      // 05ea: aaload
      // 05eb: bipush 32
      // 05ed: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 05f0: ldc2_w 3434625360222776026
      // 05f3: lxor
      // 05f4: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 05f7: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 05fa: bipush 67
      // 05fc: aaload
      // 05fd: bipush 32
      // 05ff: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0602: ldc2_w -7397075712611087016
      // 0605: lxor
      // 0606: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0609: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 060c: bipush 60
      // 060e: aaload
      // 060f: bipush 32
      // 0611: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0614: ldc2_w 5936060087470670938
      // 0617: lxor
      // 0618: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 061b: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 061e: bipush 62
      // 0620: aaload
      // 0621: bipush 32
      // 0623: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0626: ldc2_w -7804450233220697602
      // 0629: lxor
      // 062a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 062d: invokestatic com/nnpg/aliceclient/access/b/sk.j (IIIDDDDDD)Ljava/lang/Double;
      // 0630: pop
      // 0631: ldc_w 451273029
      // 0634: i2l
      // 0635: ldc_w 1686264448
      // 0638: i2l
      // 0639: lxor
      // 063a: l2i
      // 063b: istore 7
      // 063d: iload 7
      // 063f: ldc2_w -1525280569
      // 0642: l2i
      // 0643: ldc_w -1004483767
      // 0646: ixor
      // 0647: invokestatic com/nnpg/aliceclient/access/b/km.bu (II)I
      // 064a: istore 7
      // 064c: goto 04b0
      // 064f: nop
      // 0650: pop
      // 0651: aconst_null
      // 0652: athrow
      // 0653: pop
      // 0654: ldc_w -769930686
      // 0657: i2l
      // 0658: ldc_w -769930688
      // 065b: i2l
      // 065c: lxor
      // 065d: l2i
      // 065e: ldc_w 1851475924
      // 0661: i2l
      // 0662: ldc_w -1851475926
      // 0665: i2l
      // 0666: lxor
      // 0667: l2i
      // 0668: ldc2_w 1036395145
      // 066b: l2i
      // 066c: ldc_w 1036395146
      // 066f: ixor
      // 0670: ldc_w -583587666
      // 0673: i2l
      // 0674: ldc_w -583587668
      // 0677: i2l
      // 0678: lxor
      // 0679: l2i
      // 067a: invokestatic com/nnpg/aliceclient/access/b/cR.p (IIII)[I
      // 067d: pop
      // 067e: ldc2_w -1252955737
      // 0681: l2i
      // 0682: ldc_w -1252955739
      // 0685: ixor
      // 0686: ldc_w 196177159
      // 0689: i2l
      // 068a: ldc_w 196177159
      // 068d: i2l
      // 068e: lxor
      // 068f: l2i
      // 0690: ldc_w -368837089
      // 0693: i2l
      // 0694: ldc_w -368837100
      // 0697: i2l
      // 0698: lxor
      // 0699: l2i
      // 069a: ldc_w -455177918
      // 069d: i2l
      // 069e: ldc_w -455177918
      // 06a1: i2l
      // 06a2: lxor
      // 06a3: l2i
      // 06a4: invokestatic com/nnpg/aliceclient/access/b/J.e (IIII)I
      // 06a7: ireturn
      // 06a8: nop
      // 06a9: aconst_null
      // 06aa: athrow
      // 06ab: pop
      // 06ac: ldc2_w -831624057
      // 06af: l2i
      // 06b0: ldc_w -831624058
      // 06b3: ixor
      // 06b4: ldc_w 187839338
      // 06b7: i2l
      // 06b8: ldc_w 187839331
      // 06bb: i2l
      // 06bc: lxor
      // 06bd: l2i
      // 06be: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 06c1: bipush 59
      // 06c3: aaload
      // 06c4: bipush 32
      // 06c6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 06c9: ldc2_w 80941395580873336
      // 06cc: lxor
      // 06cd: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 06d0: invokestatic com/nnpg/aliceclient/access/b/ly.x (IID)I
      // 06d3: ireturn
      // 06d4: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 06d7: bipush 57
      // 06d9: aaload
      // 06da: bipush 32
      // 06dc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 06df: ldc2_w 1139833287433315994
      // 06e2: lxor
      // 06e3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 06e6: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 06e9: bipush 63
      // 06eb: aaload
      // 06ec: bipush 32
      // 06ee: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 06f1: ldc2_w 5073822690967751350
      // 06f4: lxor
      // 06f5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 06f8: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 06fb: bipush 56
      // 06fd: aaload
      // 06fe: bipush 32
      // 0700: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0703: ldc2_w 7544823050795536886
      // 0706: lxor
      // 0707: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 070a: invokestatic com/nnpg/aliceclient/access/b/oh.k (DDD)[D
      // 070d: pop
      // 070e: ldc_w -1665251667
      // 0711: i2l
      // 0712: ldc_w -1665251678
      // 0715: i2l
      // 0716: lxor
      // 0717: l2i
      // 0718: ldc2_w -1243828300
      // 071b: l2i
      // 071c: ldc_w -1243828300
      // 071f: ixor
      // 0720: invokestatic com/nnpg/aliceclient/access/b/py.C (II)I
      // 0723: pop
      // 0724: ldc_w -980797017
      // 0727: i2l
      // 0728: ldc_w -980797018
      // 072b: i2l
      // 072c: lxor
      // 072d: l2i
      // 072e: ireturn
      // 072f: ldc2_w 1149538415
      // 0732: l2i
      // 0733: ldc_w 685263375
      // 0736: ixor
      // 0737: istore 7
      // 0739: iload 7
      // 073b: ldc_w -813342015
      // 073e: i2l
      // 073f: ldc_w -1629425548
      // 0742: i2l
      // 0743: lxor
      // 0744: l2i
      // 0745: invokestatic com/nnpg/aliceclient/access/b/km.bB (II)I
      // 0748: istore 7
      // 074a: goto 03cd
      // 074d: ldc_w 71573792
      // 0750: i2l
      // 0751: ldc_w -296703732
      // 0754: i2l
      // 0755: lxor
      // 0756: l2i
      // 0757: istore 7
      // 0759: iload 7
      // 075b: ldc2_w -153650837
      // 075e: l2i
      // 075f: ldc_w -16229708
      // 0762: ixor
      // 0763: invokestatic com/nnpg/aliceclient/access/b/km.bC (II)I
      // 0766: istore 7
      // 0768: goto 03cd
      // 076b: ldc_w -1095013998
      // 076e: i2l
      // 076f: ldc_w -756567054
      // 0772: i2l
      // 0773: lxor
      // 0774: l2i
      // 0775: ldc2_w -1887030895
      // 0778: l2i
      // 0779: ldc_w 601447608
      // 077c: ixor
      // 077d: imul
      // 077e: ldc2_w -714653756
      // 0781: l2i
      // 0782: ldc_w -197572119
      // 0785: ixor
      // 0786: ixor
      // 0787: istore 7
      // 0789: goto 03cd
      // 078c: ldc_w 1941057000
      // 078f: i2l
      // 0790: ldc_w 57446411
      // 0793: i2l
      // 0794: lxor
      // 0795: l2i
      // 0796: ldc2_w 495272461
      // 0799: l2i
      // 079a: ldc_w -202846056
      // 079d: ixor
      // 079e: imul
      // 079f: ldc_w -1189437481
      // 07a2: i2l
      // 07a3: ldc_w -1104739953
      // 07a6: i2l
      // 07a7: lxor
      // 07a8: l2i
      // 07a9: isub
      // 07aa: ldc2_w -1504872736
      // 07ad: l2i
      // 07ae: ldc_w -1504872725
      // 07b1: ixor
      // 07b2: idiv
      // 07b3: ldc_w -578115552
      // 07b6: i2l
      // 07b7: ldc_w 2008493972
      // 07ba: i2l
      // 07bb: lxor
      // 07bc: l2i
      // 07bd: isub
      // 07be: istore 7
      // 07c0: goto 03cd
      // 07c3: ldc_w 1610682493
      // 07c6: i2l
      // 07c7: ldc_w 285163377
      // 07ca: i2l
      // 07cb: lxor
      // 07cc: l2i
      // 07cd: ldc2_w 451884414
      // 07d0: l2i
      // 07d1: ldc_w 438439862
      // 07d4: ixor
      // 07d5: invokestatic java/lang/Math.max (II)I
      // 07d8: ldc_w 970040068
      // 07db: i2l
      // 07dc: ldc_w 900470317
      // 07df: i2l
      // 07e0: lxor
      // 07e1: l2i
      // 07e2: iadd
      // 07e3: ldc_w -980144714
      // 07e6: i2l
      // 07e7: ldc_w -2036173074
      // 07ea: i2l
      // 07eb: lxor
      // 07ec: l2i
      // 07ed: ixor
      // 07ee: ldc_w 886120278
      // 07f1: i2l
      // 07f2: ldc_w 956887170
      // 07f5: i2l
      // 07f6: lxor
      // 07f7: l2i
      // 07f8: iadd
      // 07f9: istore 7
      // 07fb: goto 03cd
      // 07fe: ldc2_w 1576518501
      // 0801: l2i
      // 0802: ldc_w 262890961
      // 0805: ixor
      // 0806: ldc2_w -124256403
      // 0809: l2i
      // 080a: ldc_w -175587910
      // 080d: ixor
      // 080e: imul
      // 080f: ldc2_w -943587991
      // 0812: l2i
      // 0813: ldc_w -2138715153
      // 0816: ixor
      // 0817: isub
      // 0818: ldc2_w -1689905850
      // 081b: l2i
      // 081c: ldc_w 1211699825
      // 081f: ixor
      // 0820: ixor
      // 0821: ldc_w 1154308757
      // 0824: i2l
      // 0825: ldc_w -952687839
      // 0828: i2l
      // 0829: lxor
      // 082a: l2i
      // 082b: iadd
      // 082c: istore 7
      // 082e: goto 03cd
      // 0831: ldc_w 705864928
      // 0834: istore 7
      // 0836: iload 7
      // 0838: ldc_w 293055756
      // 083b: invokestatic com/nnpg/aliceclient/access/b/km.bD (II)I
      // 083e: istore 7
      // 0840: goto 03cd
      // 0843: ldc_w 1862514059
      // 0846: ldc2_w -1573194826
      // 0849: l2i
      // 084a: ldc_w 1867833794
      // 084d: ixor
      // 084e: iadd
      // 084f: ldc_w -1679199143
      // 0852: i2l
      // 0853: ldc_w -1805872354
      // 0856: i2l
      // 0857: lxor
      // 0858: l2i
      // 0859: iadd
      // 085a: istore 7
      // 085c: goto 03cd
      // 085f: ldc_w 1002526181
      // 0862: i2l
      // 0863: ldc_w 1771959121
      // 0866: i2l
      // 0867: lxor
      // 0868: l2i
      // 0869: ldc_w 1489309228
      // 086c: i2l
      // 086d: ldc_w 1440369915
      // 0870: i2l
      // 0871: lxor
      // 0872: l2i
      // 0873: imul
      // 0874: ldc2_w 288345051
      // 0877: l2i
      // 0878: ldc_w 1449917789
      // 087b: ixor
      // 087c: isub
      // 087d: ldc_w 1009887797
      // 0880: i2l
      // 0881: ldc_w -280056574
      // 0884: i2l
      // 0885: lxor
      // 0886: l2i
      // 0887: ixor
      // 0888: ldc_w -710437969
      // 088b: i2l
      // 088c: ldc_w 1448995355
      // 088f: i2l
      // 0890: lxor
      // 0891: l2i
      // 0892: iadd
      // 0893: istore 7
      // 0895: goto 03cd
      // 0898: ldc_w -241156316
      // 089b: i2l
      // 089c: ldc_w -522885741
      // 089f: i2l
      // 08a0: lxor
      // 08a1: l2i
      // 08a2: ldc_w 606115374
      // 08a5: i2l
      // 08a6: ldc_w 82999595
      // 08a9: i2l
      // 08aa: lxor
      // 08ab: l2i
      // 08ac: invokestatic java/lang/Math.max (II)I
      // 08af: ldc2_w -537495296
      // 08b2: l2i
      // 08b3: ldc_w -1291634359
      // 08b6: ixor
      // 08b7: ixor
      // 08b8: istore 7
      // 08ba: goto 03cd
      // 08bd: ldc_w -42714665
      // 08c0: i2l
      // 08c1: ldc_w 1356094734
      // 08c4: i2l
      // 08c5: lxor
      // 08c6: l2i
      // 08c7: istore 7
      // 08c9: iload 7
      // 08cb: ldc2_w 30074077
      // 08ce: l2i
      // 08cf: ldc_w 1994783036
      // 08d2: ixor
      // 08d3: invokestatic com/nnpg/aliceclient/access/b/km.bE (II)I
      // 08d6: istore 7
      // 08d8: goto 03cd
      // 08db: ldc2_w 1238610074
      // 08de: l2i
      // 08df: ldc_w 1160233463
      // 08e2: ixor
      // 08e3: istore 7
      // 08e5: iload 7
      // 08e7: ldc_w -75735830
      // 08ea: i2l
      // 08eb: ldc_w -707723660
      // 08ee: i2l
      // 08ef: lxor
      // 08f0: l2i
      // 08f1: invokestatic com/nnpg/aliceclient/access/b/km.bF (II)I
      // 08f4: istore 7
      // 08f6: goto 03cd
      // 08f9: ldc_w -1381997351
      // 08fc: istore 7
      // 08fe: iload 7
      // 0900: ldc_w 336678620
      // 0903: i2l
      // 0904: ldc_w 731217245
      // 0907: i2l
      // 0908: lxor
      // 0909: l2i
      // 090a: invokestatic com/nnpg/aliceclient/access/b/km.bG (II)I
      // 090d: istore 7
      // 090f: goto 03cd
      // 0912: ldc2_w 797265236
      // 0915: l2i
      // 0916: ldc_w -44181454
      // 0919: ixor
      // 091a: ldc2_w 2002372513
      // 091d: l2i
      // 091e: ldc_w 1385957828
      // 0921: ixor
      // 0922: iadd
      // 0923: ldc2_w -898985753
      // 0926: l2i
      // 0927: ldc_w 1052839595
      // 092a: ixor
      // 092b: ixor
      // 092c: ldc2_w 2039117169
      // 092f: l2i
      // 0930: ldc_w -2123526790
      // 0933: ixor
      // 0934: imul
      // 0935: ldc2_w 653760886
      // 0938: l2i
      // 0939: ldc_w 2069175587
      // 093c: ixor
      // 093d: isub
      // 093e: ldc_w 1329366833
      // 0941: ixor
      // 0942: istore 7
      // 0944: goto 03cd
      // 0947: ldc_w -1402388024
      // 094a: i2l
      // 094b: ldc_w 18105826
      // 094e: i2l
      // 094f: lxor
      // 0950: l2i
      // 0951: ldc_w -1160246886
      // 0954: i2l
      // 0955: ldc_w 526780
      // 0958: i2l
      // 0959: lxor
      // 095a: l2i
      // 095b: ixor
      // 095c: ldc_w -1940746511
      // 095f: i2l
      // 0960: ldc_w -1838085317
      // 0963: i2l
      // 0964: lxor
      // 0965: l2i
      // 0966: invokestatic java/lang/Math.max (II)I
      // 0969: ldc_w -282633428
      // 096c: i2l
      // 096d: ldc_w -1536918389
      // 0970: i2l
      // 0971: lxor
      // 0972: l2i
      // 0973: isub
      // 0974: ldc2_w 1943488090
      // 0977: l2i
      // 0978: ldc_w -177215303
      // 097b: ixor
      // 097c: isub
      // 097d: istore 7
      // 097f: goto 03cd
      // 0982: ldc2_w -2057299597
      // 0985: l2i
      // 0986: ldc_w 1463904189
      // 0989: ixor
      // 098a: ldc_w 768979125
      // 098d: i2l
      // 098e: ldc_w 667324116
      // 0991: i2l
      // 0992: lxor
      // 0993: l2i
      // 0994: iadd
      // 0995: ldc_w 448416677
      // 0998: i2l
      // 0999: ldc_w 448416674
      // 099c: i2l
      // 099d: lxor
      // 099e: l2i
      // 099f: idiv
      // 09a0: ldc_w -326902340
      // 09a3: i2l
      // 09a4: ldc_w 1514570881
      // 09a7: i2l
      // 09a8: lxor
      // 09a9: l2i
      // 09aa: ixor
      // 09ab: istore 7
      // 09ad: goto 03cd
      // 09b0: ldc_w -568309111
      // 09b3: i2l
      // 09b4: ldc_w -1881130294
      // 09b7: i2l
      // 09b8: lxor
      // 09b9: l2i
      // 09ba: istore 7
      // 09bc: iload 7
      // 09be: ldc_w -400966948
      // 09c1: i2l
      // 09c2: ldc_w 1186593380
      // 09c5: i2l
      // 09c6: lxor
      // 09c7: l2i
      // 09c8: invokestatic com/nnpg/aliceclient/access/b/km.bH (II)I
      // 09cb: istore 7
      // 09cd: goto 0418
      // 09d0: ldc_w 1147332177
      // 09d3: i2l
      // 09d4: ldc_w -373128568
      // 09d7: i2l
      // 09d8: lxor
      // 09d9: l2i
      // 09da: istore 7
      // 09dc: iload 7
      // 09de: ldc2_w -1798587458
      // 09e1: l2i
      // 09e2: ldc_w -777918626
      // 09e5: ixor
      // 09e6: invokestatic com/nnpg/aliceclient/access/b/km.bI (II)I
      // 09e9: istore 7
      // 09eb: goto 03cd
      // 09ee: ldc_w 1249537076
      // 09f1: i2l
      // 09f2: ldc_w 194847259
      // 09f5: i2l
      // 09f6: lxor
      // 09f7: l2i
      // 09f8: ldc_w 1707014150
      // 09fb: i2l
      // 09fc: ldc_w -1583301823
      // 09ff: i2l
      // 0a00: lxor
      // 0a01: l2i
      // 0a02: ixor
      // 0a03: ldc2_w 143181460
      // 0a06: l2i
      // 0a07: ldc_w 1660951936
      // 0a0a: ixor
      // 0a0b: isub
      // 0a0c: ldc2_w 137989793
      // 0a0f: l2i
      // 0a10: ldc_w -1031887273
      // 0a13: ixor
      // 0a14: iadd
      // 0a15: istore 7
      // 0a17: goto 0430
      // 0a1a: ldc2_w -525913675
      // 0a1d: l2i
      // 0a1e: ldc_w 897698689
      // 0a21: ixor
      // 0a22: ldc2_w 66971212
      // 0a25: l2i
      // 0a26: ldc_w -2081885111
      // 0a29: ixor
      // 0a2a: imul
      // 0a2b: ldc_w -1594160869
      // 0a2e: i2l
      // 0a2f: ldc_w 137999302
      // 0a32: i2l
      // 0a33: lxor
      // 0a34: l2i
      // 0a35: isub
      // 0a36: ldc2_w 742307340
      // 0a39: l2i
      // 0a3a: ldc_w 1340645247
      // 0a3d: ixor
      // 0a3e: isub
      // 0a3f: ldc2_w 1665417704
      // 0a42: l2i
      // 0a43: ldc_w -420037528
      // 0a46: ixor
      // 0a47: ixor
      // 0a48: istore 7
      // 0a4a: goto 0430
      // 0a4d: ldc2_w -1559206802
      // 0a50: l2i
      // 0a51: ldc_w 1863213038
      // 0a54: ixor
      // 0a55: istore 7
      // 0a57: iload 7
      // 0a59: ldc_w -1918106929
      // 0a5c: i2l
      // 0a5d: ldc_w 239578135
      // 0a60: i2l
      // 0a61: lxor
      // 0a62: l2i
      // 0a63: invokestatic com/nnpg/aliceclient/access/b/km.bJ (II)I
      // 0a66: istore 7
      // 0a68: goto 0430
      // 0a6b: ldc2_w 1964761167
      // 0a6e: l2i
      // 0a6f: ldc_w 1075695287
      // 0a72: ixor
      // 0a73: ldc2_w -1248054643
      // 0a76: l2i
      // 0a77: ldc_w -246926507
      // 0a7a: ixor
      // 0a7b: isub
      // 0a7c: ldc_w -1900422746
      // 0a7f: i2l
      // 0a80: ldc_w 1297250999
      // 0a83: i2l
      // 0a84: lxor
      // 0a85: l2i
      // 0a86: invokestatic java/lang/Math.max (II)I
      // 0a89: ldc_w -1349423396
      // 0a8c: i2l
      // 0a8d: ldc_w 1385827507
      // 0a90: i2l
      // 0a91: lxor
      // 0a92: l2i
      // 0a93: imul
      // 0a94: ldc_w 1145007350
      // 0a97: i2l
      // 0a98: ldc_w -341454623
      // 0a9b: i2l
      // 0a9c: lxor
      // 0a9d: l2i
      // 0a9e: iadd
      // 0a9f: ldc_w -903227610
      // 0aa2: i2l
      // 0aa3: ldc_w -1248067356
      // 0aa6: i2l
      // 0aa7: lxor
      // 0aa8: l2i
      // 0aa9: ixor
      // 0aaa: istore 7
      // 0aac: goto 0430
      // 0aaf: ldc_w -1022173922
      // 0ab2: istore 7
      // 0ab4: iload 7
      // 0ab6: ldc2_w -1311704544
      // 0ab9: l2i
      // 0aba: ldc_w -446568367
      // 0abd: ixor
      // 0abe: invokestatic com/nnpg/aliceclient/access/b/km.bK (II)I
      // 0ac1: istore 7
      // 0ac3: goto 0430
      // 0ac6: ldc2_w 1983284719
      // 0ac9: l2i
      // 0aca: ldc_w -1255909135
      // 0acd: ixor
      // 0ace: istore 7
      // 0ad0: iload 7
      // 0ad2: ldc_w 1674553878
      // 0ad5: invokestatic com/nnpg/aliceclient/access/b/km.bL (II)I
      // 0ad8: istore 7
      // 0ada: goto 0430
      // 0add: ldc2_w 1365765166
      // 0ae0: l2i
      // 0ae1: ldc_w 307101648
      // 0ae4: ixor
      // 0ae5: istore 7
      // 0ae7: iload 7
      // 0ae9: ldc2_w 1265286131
      // 0aec: l2i
      // 0aed: ldc_w -720377443
      // 0af0: ixor
      // 0af1: invokestatic com/nnpg/aliceclient/access/b/km.bM (II)I
      // 0af4: istore 7
      // 0af6: goto 0430
      // 0af9: ldc_w 1618632784
      // 0afc: i2l
      // 0afd: ldc_w -1553416882
      // 0b00: i2l
      // 0b01: lxor
      // 0b02: l2i
      // 0b03: istore 7
      // 0b05: iload 7
      // 0b07: ldc2_w -183755927
      // 0b0a: l2i
      // 0b0b: ldc_w 786643930
      // 0b0e: ixor
      // 0b0f: invokestatic com/nnpg/aliceclient/access/b/km.bN (II)I
      // 0b12: istore 7
      // 0b14: goto 0430
      // 0b17: ldc2_w 795505854
      // 0b1a: l2i
      // 0b1b: ldc_w -327636576
      // 0b1e: ixor
      // 0b1f: ldc_w 1547546028
      // 0b22: i2l
      // 0b23: ldc_w 1547546017
      // 0b26: i2l
      // 0b27: lxor
      // 0b28: l2i
      // 0b29: idiv
      // 0b2a: ldc_w -52966126
      // 0b2d: i2l
      // 0b2e: ldc_w 363917306
      // 0b31: i2l
      // 0b32: lxor
      // 0b33: l2i
      // 0b34: iadd
      // 0b35: istore 7
      // 0b37: goto 0430
      // 0b3a: ldc_w 420620315
      // 0b3d: i2l
      // 0b3e: ldc_w 2111124277
      // 0b41: i2l
      // 0b42: lxor
      // 0b43: l2i
      // 0b44: ldc_w 477450034
      // 0b47: i2l
      // 0b48: ldc_w 477450041
      // 0b4b: i2l
      // 0b4c: lxor
      // 0b4d: l2i
      // 0b4e: idiv
      // 0b4f: ldc2_w 1724723873
      // 0b52: l2i
      // 0b53: ldc_w 1119827689
      // 0b56: ixor
      // 0b57: isub
      // 0b58: istore 7
      // 0b5a: goto 0430
      // 0b5d: ldc_w -984789458
      // 0b60: i2l
      // 0b61: ldc_w 106926896
      // 0b64: i2l
      // 0b65: lxor
      // 0b66: l2i
      // 0b67: ldc_w 226381389
      // 0b6a: i2l
      // 0b6b: ldc_w 226381376
      // 0b6e: i2l
      // 0b6f: lxor
      // 0b70: l2i
      // 0b71: idiv
      // 0b72: ldc2_w 970137188
      // 0b75: l2i
      // 0b76: ldc_w -793494388
      // 0b79: ixor
      // 0b7a: iadd
      // 0b7b: istore 7
      // 0b7d: goto 0430
      // 0b80: ldc_w -15660533
      // 0b83: i2l
      // 0b84: ldc_w 1006884629
      // 0b87: i2l
      // 0b88: lxor
      // 0b89: l2i
      // 0b8a: istore 7
      // 0b8c: iload 7
      // 0b8e: ldc_w -1499984671
      // 0b91: i2l
      // 0b92: ldc_w -1799328573
      // 0b95: i2l
      // 0b96: lxor
      // 0b97: l2i
      // 0b98: invokestatic com/nnpg/aliceclient/access/b/km.bO (II)I
      // 0b9b: istore 7
      // 0b9d: goto 0430
      // 0ba0: ldc2_w 2145393390
      // 0ba3: l2i
      // 0ba4: ldc_w 1555009491
      // 0ba7: ixor
      // 0ba8: istore 7
      // 0baa: iload 7
      // 0bac: ldc_w 1212074186
      // 0baf: i2l
      // 0bb0: ldc_w 1815048321
      // 0bb3: i2l
      // 0bb4: lxor
      // 0bb5: l2i
      // 0bb6: invokestatic com/nnpg/aliceclient/access/b/km.bP (II)I
      // 0bb9: istore 7
      // 0bbb: goto 0430
      // 0bbe: ldc_w -1022173922
      // 0bc1: ldc2_w -1690181977
      // 0bc4: l2i
      // 0bc5: ldc_w -1690181974
      // 0bc8: ixor
      // 0bc9: idiv
      // 0bca: ldc2_w 724076961
      // 0bcd: l2i
      // 0bce: ldc_w -1034966199
      // 0bd1: ixor
      // 0bd2: iadd
      // 0bd3: istore 7
      // 0bd5: goto 0430
      // 0bd8: ldc2_w 573113946
      // 0bdb: l2i
      // 0bdc: ldc_w -516170940
      // 0bdf: ixor
      // 0be0: istore 7
      // 0be2: iload 7
      // 0be4: ldc2_w -1798239938
      // 0be7: l2i
      // 0be8: ldc_w -961418344
      // 0beb: ixor
      // 0bec: invokestatic com/nnpg/aliceclient/access/b/km.bQ (II)I
      // 0bef: istore 7
      // 0bf1: goto 0430
      // 0bf4: ldc2_w -1999997172
      // 0bf7: l2i
      // 0bf8: ldc_w 1167564898
      // 0bfb: ixor
      // 0bfc: istore 7
      // 0bfe: iload 7
      // 0c00: ldc2_w -2018756639
      // 0c03: l2i
      // 0c04: ldc_w 1839886856
      // 0c07: ixor
      // 0c08: invokestatic com/nnpg/aliceclient/access/b/km.bR (II)I
      // 0c0b: istore 7
      // 0c0d: goto 0430
      // 0c10: ldc_w -174236133
      // 0c13: i2l
      // 0c14: ldc_w 915374853
      // 0c17: i2l
      // 0c18: lxor
      // 0c19: l2i
      // 0c1a: istore 7
      // 0c1c: iload 7
      // 0c1e: ldc2_w 776650802
      // 0c21: l2i
      // 0c22: ldc_w -1834387023
      // 0c25: ixor
      // 0c26: invokestatic com/nnpg/aliceclient/access/b/km.bS (II)I
      // 0c29: istore 7
      // 0c2b: goto 0430
      // 0c2e: ldc2_w -654657954
      // 0c31: l2i
      // 0c32: ldc_w 654672391
      // 0c35: ixor
      // 0c36: istore 7
      // 0c38: iload 7
      // 0c3a: ldc2_w 1838798572
      // 0c3d: l2i
      // 0c3e: ldc_w 1672344969
      // 0c41: ixor
      // 0c42: invokestatic com/nnpg/aliceclient/access/b/km.bT (II)I
      // 0c45: istore 7
      // 0c47: goto 0430
      // 0c4a: ldc_w -192269452
      // 0c4d: i2l
      // 0c4e: ldc_w -1304805258
      // 0c51: i2l
      // 0c52: lxor
      // 0c53: l2i
      // 0c54: ldc2_w 458421284
      // 0c57: l2i
      // 0c58: ldc_w 458421291
      // 0c5b: ixor
      // 0c5c: idiv
      // 0c5d: ldc_w 1972745236
      // 0c60: i2l
      // 0c61: ldc_w 2018116303
      // 0c64: i2l
      // 0c65: lxor
      // 0c66: l2i
      // 0c67: imul
      // 0c68: ldc2_w -1236842976
      // 0c6b: l2i
      // 0c6c: ldc_w 622896499
      // 0c6f: ixor
      // 0c70: isub
      // 0c71: istore 7
      // 0c73: goto 0430
      // 0c76: ldc2_w -1019925505
      // 0c79: l2i
      // 0c7a: ldc_w 1937457663
      // 0c7d: ixor
      // 0c7e: ldc_w -207063909
      // 0c81: i2l
      // 0c82: ldc_w -332230784
      // 0c85: i2l
      // 0c86: lxor
      // 0c87: l2i
      // 0c88: imul
      // 0c89: ldc_w -1370715933
      // 0c8c: i2l
      // 0c8d: ldc_w 1069902224
      // 0c90: i2l
      // 0c91: lxor
      // 0c92: l2i
      // 0c93: iadd
      // 0c94: ldc2_w 384396349
      // 0c97: l2i
      // 0c98: ldc_w -34809856
      // 0c9b: ixor
      // 0c9c: isub
      // 0c9d: istore 7
      // 0c9f: goto 0430
      // 0ca2: ldc2_w 2006894818
      // 0ca5: l2i
      // 0ca6: ldc_w -942628126
      // 0ca9: ixor
      // 0caa: istore 7
      // 0cac: iload 7
      // 0cae: ldc_w -952209745
      // 0cb1: i2l
      // 0cb2: ldc_w -908926156
      // 0cb5: i2l
      // 0cb6: lxor
      // 0cb7: l2i
      // 0cb8: invokestatic com/nnpg/aliceclient/access/b/km.bU (II)I
      // 0cbb: istore 7
      // 0cbd: goto 0430
      // 0cc0: ldc2_w -1191131351
      // 0cc3: l2i
      // 0cc4: ldc_w -751060240
      // 0cc7: ixor
      // 0cc8: ldc2_w -559182750
      // 0ccb: l2i
      // 0ccc: ldc_w 1526831958
      // 0ccf: ixor
      // 0cd0: ixor
      // 0cd1: ldc2_w 361119003
      // 0cd4: l2i
      // 0cd5: ldc_w -526135987
      // 0cd8: ixor
      // 0cd9: iadd
      // 0cda: istore 7
      // 0cdc: goto 0430
      // 0cdf: ldc_w -1341342495
      // 0ce2: i2l
      // 0ce3: ldc_w -957830429
      // 0ce6: i2l
      // 0ce7: lxor
      // 0ce8: l2i
      // 0ce9: istore 7
      // 0ceb: iload 7
      // 0ced: ldc_w 290562558
      // 0cf0: i2l
      // 0cf1: ldc_w -1328886607
      // 0cf4: i2l
      // 0cf5: lxor
      // 0cf6: l2i
      // 0cf7: invokestatic com/nnpg/aliceclient/access/b/km.bV (II)I
      // 0cfa: istore 7
      // 0cfc: goto 04b0
      // 0cff: ldc2_w 2088559025
      // 0d02: l2i
      // 0d03: ldc_w 1407799085
      // 0d06: ixor
      // 0d07: istore 7
      // 0d09: iload 7
      // 0d0b: ldc2_w 2120185755
      // 0d0e: l2i
      // 0d0f: ldc_w 969383288
      // 0d12: ixor
      // 0d13: invokestatic com/nnpg/aliceclient/access/b/km.bW (II)I
      // 0d16: istore 7
      // 0d18: goto 0430
      // 0d1b: ldc_w -428612437
      // 0d1e: i2l
      // 0d1f: ldc_w -1874859666
      // 0d22: i2l
      // 0d23: lxor
      // 0d24: l2i
      // 0d25: istore 7
      // 0d27: iload 7
      // 0d29: ldc_w 383473111
      // 0d2c: i2l
      // 0d2d: ldc_w 1836903062
      // 0d30: i2l
      // 0d31: lxor
      // 0d32: l2i
      // 0d33: invokestatic com/nnpg/aliceclient/access/b/km.bX (II)I
      // 0d36: istore 7
      // 0d38: goto 0430
      // 0d3b: ldc2_w -1316430301
      // 0d3e: l2i
      // 0d3f: ldc_w 1090542960
      // 0d42: ixor
      // 0d43: istore 7
      // 0d45: iload 7
      // 0d47: ldc_w -500343675
      // 0d4a: i2l
      // 0d4b: ldc_w 1053085736
      // 0d4e: i2l
      // 0d4f: lxor
      // 0d50: l2i
      // 0d51: invokestatic com/nnpg/aliceclient/access/b/km.bY (II)I
      // 0d54: istore 7
      // 0d56: goto 0430
      // 0d59: ldc_w -322616511
      // 0d5c: i2l
      // 0d5d: ldc_w -1018106403
      // 0d60: i2l
      // 0d61: lxor
      // 0d62: l2i
      // 0d63: ldc2_w 1758731781
      // 0d66: l2i
      // 0d67: ldc_w 1995853759
      // 0d6a: ixor
      // 0d6b: invokestatic java/lang/Math.max (II)I
      // 0d6e: ldc_w 1241263527
      // 0d71: i2l
      // 0d72: ldc_w 1197361514
      // 0d75: i2l
      // 0d76: lxor
      // 0d77: l2i
      // 0d78: invokestatic java/lang/Math.max (II)I
      // 0d7b: ldc_w -886901333
      // 0d7e: ixor
      // 0d7f: istore 7
      // 0d81: goto 0430
      // 0d84: ldc2_w -2123968150
      // 0d87: l2i
      // 0d88: ldc_w -1134285546
      // 0d8b: ixor
      // 0d8c: ldc_w 1903441605
      // 0d8f: imul
      // 0d90: ldc_w -240905880
      // 0d93: i2l
      // 0d94: ldc_w -1939918192
      // 0d97: i2l
      // 0d98: lxor
      // 0d99: l2i
      // 0d9a: iadd
      // 0d9b: ldc2_w -429195886
      // 0d9e: l2i
      // 0d9f: ldc_w 328674268
      // 0da2: ixor
      // 0da3: ixor
      // 0da4: istore 7
      // 0da6: goto 04d8
      // 0da9: ldc_w 1025579629
      // 0dac: i2l
      // 0dad: ldc_w 2352657
      // 0db0: i2l
      // 0db1: lxor
      // 0db2: l2i
      // 0db3: ldc2_w 537599018
      // 0db6: l2i
      // 0db7: ldc_w 1367288559
      // 0dba: ixor
      // 0dbb: imul
      // 0dbc: ldc2_w -1930568198
      // 0dbf: l2i
      // 0dc0: ldc_w -250151422
      // 0dc3: ixor
      // 0dc4: iadd
      // 0dc5: ldc_w -844134928
      // 0dc8: i2l
      // 0dc9: ldc_w 944919486
      // 0dcc: i2l
      // 0dcd: lxor
      // 0dce: l2i
      // 0dcf: ixor
      // 0dd0: istore 7
      // 0dd2: goto 04d8
      // 0dd5: ldc2_w 1065623586
      // 0dd8: l2i
      // 0dd9: ldc_w 111602144
      // 0ddc: ixor
      // 0ddd: istore 7
      // 0ddf: iload 7
      // 0de1: ldc_w -363400866
      // 0de4: i2l
      // 0de5: ldc_w 74786408
      // 0de8: i2l
      // 0de9: lxor
      // 0dea: l2i
      // 0deb: invokestatic com/nnpg/aliceclient/access/b/km.bZ (II)I
      // 0dee: istore 7
      // 0df0: goto 04b0
      // 0df3: ldc_w -879597678
      // 0df6: i2l
      // 0df7: ldc_w -392903964
      // 0dfa: i2l
      // 0dfb: lxor
      // 0dfc: l2i
      // 0dfd: istore 7
      // 0dff: iload 7
      // 0e01: ldc2_w 23908440
      // 0e04: l2i
      // 0e05: ldc_w 1134027477
      // 0e08: ixor
      // 0e09: invokestatic com/nnpg/aliceclient/access/b/km.ca (II)I
      // 0e0c: istore 7
      // 0e0e: goto 0430
      // 0e11: ldc_w -688178845
      // 0e14: i2l
      // 0e15: ldc_w 706749055
      // 0e18: i2l
      // 0e19: lxor
      // 0e1a: l2i
      // 0e1b: istore 7
      // 0e1d: iload 7
      // 0e1f: ldc_w -252755860
      // 0e22: i2l
      // 0e23: ldc_w -1069851722
      // 0e26: i2l
      // 0e27: lxor
      // 0e28: l2i
      // 0e29: invokestatic com/nnpg/aliceclient/access/b/km.cb (II)I
      // 0e2c: istore 7
      // 0e2e: goto 0430
      // 0e31: ldc2_w 1455356306
      // 0e34: l2i
      // 0e35: ldc_w 2008801591
      // 0e38: ixor
      // 0e39: ldc_w 1111450357
      // 0e3c: ixor
      // 0e3d: ldc_w -1346948341
      // 0e40: i2l
      // 0e41: ldc_w 674894354
      // 0e44: i2l
      // 0e45: lxor
      // 0e46: l2i
      // 0e47: ixor
      // 0e48: istore 7
      // 0e4a: goto 0430
      // 0e4d: ldc_w -1239523034
      // 0e50: i2l
      // 0e51: ldc_w -513490030
      // 0e54: i2l
      // 0e55: lxor
      // 0e56: l2i
      // 0e57: istore 7
      // 0e59: iload 7
      // 0e5b: ldc2_w -941989109
      // 0e5e: l2i
      // 0e5f: ldc_w 1804481447
      // 0e62: ixor
      // 0e63: invokestatic com/nnpg/aliceclient/access/b/km.cc (II)I
      // 0e66: istore 7
      // 0e68: goto 0430
      // 0e6b: ldc2_w -1242295577
      // 0e6e: l2i
      // 0e6f: ldc_w -1025783354
      // 0e72: ixor
      // 0e73: istore 7
      // 0e75: iload 7
      // 0e77: ldc2_w 370947804
      // 0e7a: l2i
      // 0e7b: ldc_w 1120430944
      // 0e7e: ixor
      // 0e7f: invokestatic com/nnpg/aliceclient/access/b/km.cd (II)I
      // 0e82: istore 7
      // 0e84: goto 0430
      // 0e87: ldc_w -1760977327
      // 0e8a: i2l
      // 0e8b: ldc_w -1240693004
      // 0e8e: i2l
      // 0e8f: lxor
      // 0e90: l2i
      // 0e91: istore 7
      // 0e93: iload 7
      // 0e95: ldc_w -628988634
      // 0e98: i2l
      // 0e99: ldc_w -303853327
      // 0e9c: i2l
      // 0e9d: lxor
      // 0e9e: l2i
      // 0e9f: invokestatic com/nnpg/aliceclient/access/b/km.ce (II)I
      // 0ea2: istore 7
      // 0ea4: goto 0430
      // 0ea7: ldc2_w 597084171
      // 0eaa: l2i
      // 0eab: ldc_w 564462188
      // 0eae: ixor
      // 0eaf: ldc2_w 391386377
      // 0eb2: l2i
      // 0eb3: ldc_w 391386382
      // 0eb6: ixor
      // 0eb7: idiv
      // 0eb8: ldc2_w 1479940806
      // 0ebb: l2i
      // 0ebc: ldc_w -714127404
      // 0ebf: ixor
      // 0ec0: iadd
      // 0ec1: ldc_w 137738699
      // 0ec4: i2l
      // 0ec5: ldc_w -1034936509
      // 0ec8: i2l
      // 0ec9: lxor
      // 0eca: l2i
      // 0ecb: isub
      // 0ecc: istore 7
      // 0ece: goto 04d8
      // 0ed1: ldc_w 759722801
      // 0ed4: i2l
      // 0ed5: ldc_w 796637526
      // 0ed8: i2l
      // 0ed9: lxor
      // 0eda: l2i
      // 0edb: istore 7
      // 0edd: iload 7
      // 0edf: ldc_w -642894427
      // 0ee2: i2l
      // 0ee3: ldc_w 1090340179
      // 0ee6: i2l
      // 0ee7: lxor
      // 0ee8: l2i
      // 0ee9: invokestatic com/nnpg/aliceclient/access/b/km.cf (II)I
      // 0eec: istore 7
      // 0eee: goto 04d8
      // 0ef1: ldc2_w -1693328994
      // 0ef4: l2i
      // 0ef5: ldc_w -613166083
      // 0ef8: ixor
      // 0ef9: ldc2_w 305948498
      // 0efc: l2i
      // 0efd: ldc_w -752889959
      // 0f00: ixor
      // 0f01: ixor
      // 0f02: ldc_w 513296944
      // 0f05: iadd
      // 0f06: istore 7
      // 0f08: goto 04b0
      // 0f0b: ldc2_w -411037673
      // 0f0e: l2i
      // 0f0f: ldc_w -924377171
      // 0f12: ixor
      // 0f13: ldc_w -1851734081
      // 0f16: i2l
      // 0f17: ldc_w -2071437872
      // 0f1a: i2l
      // 0f1b: lxor
      // 0f1c: l2i
      // 0f1d: iadd
      // 0f1e: ldc_w -668936930
      // 0f21: i2l
      // 0f22: ldc_w -2013750281
      // 0f25: i2l
      // 0f26: lxor
      // 0f27: l2i
      // 0f28: isub
      // 0f29: istore 7
      // 0f2b: goto 0430
      // 0f2e: ldc_w 1010479178
      // 0f31: i2l
      // 0f32: ldc_w 812061341
      // 0f35: i2l
      // 0f36: lxor
      // 0f37: l2i
      // 0f38: ldc_w 1281992010
      // 0f3b: i2l
      // 0f3c: ldc_w 1281992013
      // 0f3f: i2l
      // 0f40: lxor
      // 0f41: l2i
      // 0f42: idiv
      // 0f43: ldc2_w 800814334
      // 0f46: l2i
      // 0f47: ldc_w -1902016365
      // 0f4a: ixor
      // 0f4b: imul
      // 0f4c: ldc2_w 144726099
      // 0f4f: l2i
      // 0f50: ldc_w 144726083
      // 0f53: ixor
      // 0f54: idiv
      // 0f55: ldc_w 448056561
      // 0f58: isub
      // 0f59: ldc_w 1063506286
      // 0f5c: i2l
      // 0f5d: ldc_w -1061749921
      // 0f60: i2l
      // 0f61: lxor
      // 0f62: l2i
      // 0f63: isub
      // 0f64: istore 7
      // 0f66: goto 0430
      // 0f69: ldc2_w 334180179
      // 0f6c: l2i
      // 0f6d: ldc_w -1381194805
      // 0f70: ixor
      // 0f71: istore 7
      // 0f73: iload 7
      // 0f75: ldc2_w -241488949
      // 0f78: l2i
      // 0f79: ldc_w 272068493
      // 0f7c: ixor
      // 0f7d: invokestatic com/nnpg/aliceclient/access/b/km.cg (II)I
      // 0f80: istore 7
      // 0f82: goto 04f4
      // 0f85: ldc_w -1815293465
      // 0f88: i2l
      // 0f89: ldc_w 764108159
      // 0f8c: i2l
      // 0f8d: lxor
      // 0f8e: l2i
      // 0f8f: istore 7
      // 0f91: iload 7
      // 0f93: ldc2_w -628767682
      // 0f96: l2i
      // 0f97: ldc_w -1986509253
      // 0f9a: ixor
      // 0f9b: invokestatic com/nnpg/aliceclient/access/b/km.ch (II)I
      // 0f9e: istore 7
      // 0fa0: goto 04f4
      // 0fa3: ldc2_w -120779104
      // 0fa6: l2i
      // 0fa7: ldc_w -932752225
      // 0faa: ixor
      // 0fab: istore 7
      // 0fad: iload 7
      // 0faf: ldc_w 62003848
      // 0fb2: i2l
      // 0fb3: ldc_w 744542792
      // 0fb6: i2l
      // 0fb7: lxor
      // 0fb8: l2i
      // 0fb9: invokestatic com/nnpg/aliceclient/access/b/km.ci (II)I
      // 0fbc: istore 7
      // 0fbe: goto 0430
      // 0fc1: ldc_w 1985552168
      // 0fc4: i2l
      // 0fc5: ldc_w 2066020192
      // 0fc8: i2l
      // 0fc9: lxor
      // 0fca: l2i
      // 0fcb: istore 7
      // 0fcd: iload 7
      // 0fcf: ldc2_w 96883146
      // 0fd2: l2i
      // 0fd3: ldc_w -1080584259
      // 0fd6: ixor
      // 0fd7: invokestatic com/nnpg/aliceclient/access/b/km.bv (II)I
      // 0fda: istore 7
      // 0fdc: goto 0430
      // 0fdf: ldc_w 1488719481
      // 0fe2: i2l
      // 0fe3: ldc_w 1406969408
      // 0fe6: i2l
      // 0fe7: lxor
      // 0fe8: l2i
      // 0fe9: istore 7
      // 0feb: iload 7
      // 0fed: ldc_w 2017259463
      // 0ff0: i2l
      // 0ff1: ldc_w -515422959
      // 0ff4: i2l
      // 0ff5: lxor
      // 0ff6: l2i
      // 0ff7: invokestatic com/nnpg/aliceclient/access/b/km.bw (II)I
      // 0ffa: istore 7
      // 0ffc: goto 04b0
      // 0fff: ldc_w 865319922
      // 1002: i2l
      // 1003: ldc_w -922375682
      // 1006: i2l
      // 1007: lxor
      // 1008: l2i
      // 1009: bipush 15
      // 100b: idiv
      // 100c: ldc_w -1937509068
      // 100f: i2l
      // 1010: ldc_w 2099495053
      // 1013: i2l
      // 1014: lxor
      // 1015: l2i
      // 1016: isub
      // 1017: ldc2_w 1503554737
      // 101a: l2i
      // 101b: ldc_w 1641881428
      // 101e: ixor
      // 101f: ixor
      // 1020: ldc2_w 1762793339
      // 1023: l2i
      // 1024: ldc_w -750797266
      // 1027: ixor
      // 1028: isub
      // 1029: ldc_w -967283744
      // 102c: i2l
      // 102d: ldc_w -1359182256
      // 1030: i2l
      // 1031: lxor
      // 1032: l2i
      // 1033: iadd
      // 1034: istore 7
      // 1036: goto 0430
      // 1039: ldc_w -1344666802
      // 103c: i2l
      // 103d: ldc_w 100377061
      // 1040: i2l
      // 1041: lxor
      // 1042: l2i
      // 1043: istore 7
      // 1045: iload 7
      // 1047: ldc2_w 486149290
      // 104a: l2i
      // 104b: ldc_w -1132384695
      // 104e: ixor
      // 104f: invokestatic com/nnpg/aliceclient/access/b/km.bx (II)I
      // 1052: istore 7
      // 1054: goto 0430
      // 1057: ldc_w -876082384
      // 105a: i2l
      // 105b: ldc_w 566608601
      // 105e: i2l
      // 105f: lxor
      // 1060: l2i
      // 1061: ldc2_w 790033462
      // 1064: l2i
      // 1065: ldc_w -275783385
      // 1068: ixor
      // 1069: invokestatic java/lang/Math.max (II)I
      // 106c: ldc2_w -1302922820
      // 106f: l2i
      // 1070: ldc_w -1494475647
      // 1073: ixor
      // 1074: iadd
      // 1075: ldc2_w -1284650465
      // 1078: l2i
      // 1079: ldc_w -319600229
      // 107c: ixor
      // 107d: isub
      // 107e: istore 7
      // 1080: goto 04f4
      // 1083: ldc2_w 1325158217
      // 1086: l2i
      // 1087: ldc_w -1527675232
      // 108a: ixor
      // 108b: istore 7
      // 108d: iload 7
      // 108f: ldc2_w 1302678719
      // 1092: l2i
      // 1093: ldc_w 1463682341
      // 1096: ixor
      // 1097: invokestatic com/nnpg/aliceclient/access/b/km.by (II)I
      // 109a: istore 7
      // 109c: goto 04f4
      // 109f: ldc_w -1734379978
      // 10a2: i2l
      // 10a3: ldc_w -453617611
      // 10a6: i2l
      // 10a7: lxor
      // 10a8: l2i
      // 10a9: istore 7
      // 10ab: iload 7
      // 10ad: ldc_w 1912783239
      // 10b0: i2l
      // 10b1: ldc_w 1686848104
      // 10b4: i2l
      // 10b5: lxor
      // 10b6: l2i
      // 10b7: invokestatic com/nnpg/aliceclient/access/b/km.bz (II)I
      // 10ba: istore 7
      // 10bc: goto 04b0
      // 10bf: ldc2_w 1474191628
      // 10c2: l2i
      // 10c3: ldc_w -1106005448
      // 10c6: ixor
      // 10c7: ldc2_w -410451985
      // 10ca: l2i
      // 10cb: ldc_w -410451987
      // 10ce: ixor
      // 10cf: idiv
      // 10d0: ldc2_w 1528401129
      // 10d3: l2i
      // 10d4: ldc_w -1077600528
      // 10d7: ixor
      // 10d8: iadd
      // 10d9: istore 7
      // 10db: goto 0510
      // 10de: ldc_w -974636415
      // 10e1: i2l
      // 10e2: ldc_w -1798222542
      // 10e5: i2l
      // 10e6: lxor
      // 10e7: l2i
      // 10e8: ldc2_w -548253142
      // 10eb: l2i
      // 10ec: ldc_w 1765276328
      // 10ef: ixor
      // 10f0: iadd
      // 10f1: ldc2_w -873785406
      // 10f4: l2i
      // 10f5: ldc_w 1776350735
      // 10f8: ixor
      // 10f9: iadd
      // 10fa: ldc_w 1076001430
      // 10fd: i2l
      // 10fe: ldc_w -797518398
      // 1101: i2l
      // 1102: lxor
      // 1103: l2i
      // 1104: ixor
      // 1105: istore 7
      // 1107: goto 0540
      // 110a: ldc2_w 206739134
      // 110d: l2i
      // 110e: ldc_w -445393299
      // 1111: ixor
      // 1112: istore 7
      // 1114: iload 7
      // 1116: ldc_w -1254043528
      // 1119: i2l
      // 111a: ldc_w -584853746
      // 111d: i2l
      // 111e: lxor
      // 111f: l2i
      // 1120: invokestatic com/nnpg/aliceclient/access/b/km.bA (II)I
      // 1123: istore 7
      // 1125: goto 0528
      // try (124 -> 152): 2022 null
      // try (163 -> 238): 2022 null
      // try (247 -> 270): 2022 null
      // try (281 -> 315): 2022 null
      // try (324 -> 353): 2022 null
      // try (364 -> 388): 2022 null
      // try (399 -> 402): 2022 null
      // try (411 -> 413): 2022 null
   }

   private static boolean r(String var0) {
      cG.h("SWITCH_REJECT", var0);
      return (boolean)((int)1071043625L ^ true);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void s(int var0) {
      int var2 = -1214282392;
      var2 = km.bg(var2, -523731871);

      while (true) {
         switch (var2) {
            case 1285983089:
               return;
            case 1285983090:
               ur.a();
               fH.e(
                  -3,
                  8,
                  100,
                  64,
                  1
               );
               var2 = (1797120948) * (-888545609) / 15
                  - 1601590413
                  + 545272500;
               break;
            case 1285983091:
            default:
               if (var0 != -1) {
                  var2 = 1114443486;
                  var2 = km.ba(var2, 1825708801);
               } else {
                  var2 = Math.max(
                        (-1988891057) * -214736613 * (1915195995), 158647170
                     )
                     - (-295832766)
                     - (-831503157);
               }
               break;
            case 1285983092:
               i.set(Boolean.valueOf((boolean)(0)));
               var2 = 1028359950;
               var2 = km.bf(var2, -248692294);
               break;
            case 1285983093:
               return;
            case 1285983094:
               if (var0 == a()) {
                  var2 = -1988891057;
                  var2 = km.bc(var2, -396887142);
               } else {
                  var2 = -1636882493;
                  var2 = km.bb(var2, 1654223912);
               }
               break;
            case 1285983095:
               i.set(Boolean.valueOf((boolean)(1)));
               var2 = -698319473;
               var2 = km.bd(var2, 374125288);
               break;
            case 1285983096:
               try {
                  C.a.player.getInventory().setSelectedSlot(var0);
                  C.e();
               } catch (Throwable var4) {
                  var2 = (-1561365394 - -1875940603 - (-26892718)) * (1012072107)
                     ^ 1130515174;

                  while (true) {
                     switch (var2) {
                        case 728582331:
                        default:
                           i.set(Boolean.valueOf((boolean)(0)));
                           throw var4;
                        case 728582332:
                           gC.g(-1);
                           var2 = -314044960;
                           var2 = km.aZ(var2, 1216895169);
                     }
                  }
               }

               var2 = 1165900290;
               var2 = km.be(var2, 255796751);
         }
      }
   }

   public static void t(String param0, int param1, int param2) {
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
      // 000: ldc_w 332739146
      // 003: i2l
      // 004: ldc_w 1716335352
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 4
      // 00c: iload 4
      // 00e: ldc2_w 158555786
      // 011: l2i
      // 012: ldc_w 1085194170
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/km.ag (II)I
      // 019: istore 4
      // 01b: goto 141
      // 01e: invokestatic com/nnpg/aliceclient/access/b/cG.g ()Z
      // 021: ifeq 217
      // 024: goto 235
      // 027: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 02a: bipush 51
      // 02c: aaload
      // 02d: new java/lang/StringBuilder
      // 030: dup
      // 031: invokespecial java/lang/StringBuilder.<init> ()V
      // 034: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 037: bipush 49
      // 039: aaload
      // 03a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03d: aload 0
      // 03e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 041: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 044: bipush 53
      // 046: aaload
      // 047: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04a: iload 1
      // 04b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 04e: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 051: bipush 50
      // 053: aaload
      // 054: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 057: iload 2
      // 058: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 05b: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 05e: bipush 47
      // 060: aaload
      // 061: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 064: invokestatic com/nnpg/aliceclient/access/b/af.a ()I
      // 067: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 06a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 06d: invokestatic com/nnpg/aliceclient/access/b/cG.h (Ljava/lang/String;Ljava/lang/String;)V
      // 070: goto 253
      // 073: aload 0
      // 074: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 077: bipush 24
      // 079: aaload
      // 07a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 07d: ifeq 286
      // 080: goto 2a4
      // 083: return
      // 084: iload 2
      // 085: ldc_w 197810086
      // 088: i2l
      // 089: ldc_w -197810087
      // 08c: i2l
      // 08d: lxor
      // 08e: l2i
      // 08f: if_icmpne 2c0
      // 092: goto 2fb
      // 095: return
      // 096: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 099: ldc2_w 231982357
      // 09c: l2i
      // 09d: ldc_w 231982356
      // 0a0: ixor
      // 0a1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a4: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 0a7: goto 319
      // 0aa: aload 0
      // 0ab: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0ae: bipush 20
      // 0b0: aaload
      // 0b1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b4: ifne 335
      // 0b7: goto 36c
      // 0ba: aload 0
      // 0bb: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0be: bipush 26
      // 0c0: aaload
      // 0c1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c4: ifeq 38a
      // 0c7: goto 3a9
      // 0ca: iload 1
      // 0cb: ldc_w -688132820
      // 0ce: i2l
      // 0cf: ldc_w -688132828
      // 0d2: i2l
      // 0d3: lxor
      // 0d4: l2i
      // 0d5: if_icmple 3c7
      // 0d8: goto 3ea
      // 0db: getstatic com/nnpg/aliceclient/access/b/C.a Lnet/minecraft/client/MinecraftClient;
      // 0de: invokevirtual net/minecraft/client/MinecraftClient.isOnThread ()Z
      // 0e1: ifeq 408
      // 0e4: goto 426
      // 0e7: aload 0
      // 0e8: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0eb: bipush 20
      // 0ed: aaload
      // 0ee: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f1: ifeq 444
      // 0f4: goto 464
      // 0f7: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 0fa: bipush 25
      // 0fc: aaload
      // 0fd: goto 484
      // 100: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 103: bipush 21
      // 105: aaload
      // 106: goto 4ae
      // 109: iload 1
      // 10a: iload 2
      // 10b: invokestatic com/nnpg/aliceclient/access/b/af.u (Ljava/lang/String;II)V
      // 10e: goto 4d8
      // 111: iload 1
      // 112: invokestatic com/nnpg/aliceclient/access/b/af.p (I)V
      // 115: goto 4f6
      // 118: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 11b: ldc2_w -1243578878
      // 11e: l2i
      // 11f: ldc_w -1243578878
      // 122: ixor
      // 123: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 126: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 129: goto 532
      // 12c: astore 3
      // 12d: getstatic com/nnpg/aliceclient/access/b/af.i Ljava/lang/ThreadLocal;
      // 130: ldc2_w -910588879
      // 133: l2i
      // 134: ldc_w -910588879
      // 137: ixor
      // 138: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13b: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 13e: aload 3
      // 13f: athrow
      // 140: return
      // 141: iload 4
      // 143: tableswitch -293 1170864935 1170864952 -3 -173 -191 -50 -137 -121 -104 -293 -76 -208 -192 -284 -43 -92 -153 -67 -174 133
      // 198: iload 4
      // 19a: tableswitch -145 467262955 467262956 -145 47
      // 1b0: iload 4
      // 1b2: tableswitch -134 -1802028315 -1802028314 -134 53
      // 1c8: return
      // 1c9: pop
      // 1ca: invokestatic com/nnpg/aliceclient/access/b/pZ.values ()[Lcom/nnpg/aliceclient/access/b/pZ;
      // 1cd: pop
      // 1ce: ldc_w -856043864
      // 1d1: i2l
      // 1d2: ldc_w -856043870
      // 1d5: i2l
      // 1d6: lxor
      // 1d7: l2i
      // 1d8: ldc_w 543709214
      // 1db: i2l
      // 1dc: ldc_w -543709215
      // 1df: i2l
      // 1e0: lxor
      // 1e1: l2i
      // 1e2: invokestatic com/nnpg/aliceclient/access/b/w.c (II)Z
      // 1e5: pop
      // 1e6: return
      // 1e7: nop
      // 1e8: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 1eb: bipush 48
      // 1ed: aaload
      // 1ee: bipush 32
      // 1f0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1f3: ldc2_w 7799341501771009351
      // 1f6: lxor
      // 1f7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1fa: getstatic com/nnpg/aliceclient/access/b/af.m [Ljava/lang/String;
      // 1fd: bipush 52
      // 1ff: aaload
      // 200: bipush 32
      // 202: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 205: ldc2_w -2695113708186085524
      // 208: lxor
      // 209: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 20c: invokestatic com/nnpg/aliceclient/access/b/ja.h (DD)D
      // 20f: pop2
      // 210: invokestatic com/nnpg/aliceclient/access/b/sZ.x ()Z
      // 213: pop
      // 214: goto 12c
      // 217: ldc_w -843689614
      // 21a: i2l
      // 21b: ldc_w -811676635
      // 21e: i2l
      // 21f: lxor
      // 220: l2i
      // 221: istore 4
      // 223: iload 4
      // 225: ldc2_w 1876193827
      // 228: l2i
      // 229: ldc_w 1256138221
      // 22c: ixor
      // 22d: invokestatic com/nnpg/aliceclient/access/b/km.Q (II)I
      // 230: istore 4
      // 232: goto 141
      // 235: ldc2_w 2129624148
      // 238: l2i
      // 239: ldc_w 821336095
      // 23c: ixor
      // 23d: istore 4
      // 23f: iload 4
      // 241: ldc_w -924072947
      // 244: i2l
      // 245: ldc_w -2011835447
      // 248: i2l
      // 249: lxor
      // 24a: l2i
      // 24b: invokestatic com/nnpg/aliceclient/access/b/km.R (II)I
      // 24e: istore 4
      // 250: goto 141
      // 253: ldc_w 594610432
      // 256: i2l
      // 257: ldc_w 559518807
      // 25a: i2l
      // 25b: lxor
      // 25c: l2i
      // 25d: bipush 15
      // 25f: idiv
      // 260: ldc_w 1377560542
      // 263: i2l
      // 264: ldc_w 2008764905
      // 267: i2l
      // 268: lxor
      // 269: l2i
      // 26a: imul
      // 26b: ldc_w 1010955786
      // 26e: i2l
      // 26f: ldc_w 1010955783
      // 272: i2l
      // 273: lxor
      // 274: l2i
      // 275: idiv
      // 276: ldc_w -1564750906
      // 279: i2l
      // 27a: ldc_w 1630724793
      // 27d: i2l
      // 27e: lxor
      // 27f: l2i
      // 280: isub
      // 281: istore 4
      // 283: goto 141
      // 286: ldc_w 1830725855
      // 289: i2l
      // 28a: ldc_w 768196716
      // 28d: i2l
      // 28e: lxor
      // 28f: l2i
      // 290: istore 4
      // 292: iload 4
      // 294: ldc2_w -722860891
      // 297: l2i
      // 298: ldc_w -827297992
      // 29b: ixor
      // 29c: invokestatic com/nnpg/aliceclient/access/b/km.S (II)I
      // 29f: istore 4
      // 2a1: goto 141
      // 2a4: ldc2_w -761002401
      // 2a7: l2i
      // 2a8: ldc_w 1380836638
      // 2ab: ixor
      // 2ac: istore 4
      // 2ae: iload 4
      // 2b0: ldc2_w 1048754811
      // 2b3: l2i
      // 2b4: ldc_w 1078392432
      // 2b7: ixor
      // 2b8: invokestatic com/nnpg/aliceclient/access/b/km.T (II)I
      // 2bb: istore 4
      // 2bd: goto 141
      // 2c0: ldc_w 187815382
      // 2c3: i2l
      // 2c4: ldc_w -1335304443
      // 2c7: i2l
      // 2c8: lxor
      // 2c9: l2i
      // 2ca: ldc_w -870804898
      // 2cd: i2l
      // 2ce: ldc_w 1961919655
      // 2d1: i2l
      // 2d2: lxor
      // 2d3: l2i
      // 2d4: invokestatic java/lang/Math.max (II)I
      // 2d7: ldc_w -710146520
      // 2da: i2l
      // 2db: ldc_w 2018431264
      // 2de: i2l
      // 2df: lxor
      // 2e0: l2i
      // 2e1: isub
      // 2e2: ldc_w -408249923
      // 2e5: i2l
      // 2e6: ldc_w -907915766
      // 2e9: i2l
      // 2ea: lxor
      // 2eb: l2i
      // 2ec: iadd
      // 2ed: ldc2_w 1256621107
      // 2f0: l2i
      // 2f1: ldc_w 1089235861
      // 2f4: ixor
      // 2f5: iadd
      // 2f6: istore 4
      // 2f8: goto 141
      // 2fb: ldc2_w -327703816
      // 2fe: l2i
      // 2ff: ldc_w 1855472016
      // 302: ixor
      // 303: istore 4
      // 305: iload 4
      // 307: ldc_w 708260128
      // 30a: i2l
      // 30b: ldc_w 1693228166
      // 30e: i2l
      // 30f: lxor
      // 310: l2i
      // 311: invokestatic com/nnpg/aliceclient/access/b/km.U (II)I
      // 314: istore 4
      // 316: goto 141
      // 319: ldc2_w -2143971501
      // 31c: l2i
      // 31d: ldc_w 1528143987
      // 320: ixor
      // 321: istore 4
      // 323: iload 4
      // 325: ldc2_w 196894215
      // 328: l2i
      // 329: ldc_w -1513082432
      // 32c: ixor
      // 32d: invokestatic com/nnpg/aliceclient/access/b/km.V (II)I
      // 330: istore 4
      // 332: goto 141
      // 335: ldc_w -1076764
      // 338: i2l
      // 339: ldc_w -1509368260
      // 33c: i2l
      // 33d: lxor
      // 33e: l2i
      // 33f: ldc2_w -138212800
      // 342: l2i
      // 343: ldc_w -1964383016
      // 346: ixor
      // 347: isub
      // 348: ldc2_w 413770955
      // 34b: l2i
      // 34c: ldc_w -59925103
      // 34f: ixor
      // 350: isub
      // 351: ldc_w 1817999469
      // 354: i2l
      // 355: ldc_w -1964922803
      // 358: i2l
      // 359: lxor
      // 35a: l2i
      // 35b: invokestatic java/lang/Math.max (II)I
      // 35e: ldc2_w -734873024
      // 361: l2i
      // 362: ldc_w -1713149690
      // 365: ixor
      // 366: iadd
      // 367: istore 4
      // 369: goto 141
      // 36c: ldc_w -1186832807
      // 36f: i2l
      // 370: ldc_w 708715016
      // 373: i2l
      // 374: lxor
      // 375: l2i
      // 376: istore 4
      // 378: iload 4
      // 37a: ldc2_w 1161426051
      // 37d: l2i
      // 37e: ldc_w 728905069
      // 381: ixor
      // 382: invokestatic com/nnpg/aliceclient/access/b/km.W (II)I
      // 385: istore 4
      // 387: goto 141
      // 38a: ldc2_w -407520341
      // 38d: l2i
      // 38e: ldc_w 1885586044
      // 391: ixor
      // 392: ldc2_w 1262705076
      // 395: l2i
      // 396: ldc_w 1262705082
      // 399: ixor
      // 39a: idiv
      // 39b: ldc2_w -983401948
      // 39e: l2i
      // 39f: ldc_w -2007444619
      // 3a2: ixor
      // 3a3: iadd
      // 3a4: istore 4
      // 3a6: goto 141
      // 3a9: ldc2_w 1971872416
      // 3ac: l2i
      // 3ad: ldc_w 745483640
      // 3b0: ixor
      // 3b1: istore 4
      // 3b3: iload 4
      // 3b5: ldc_w -1723387060
      // 3b8: i2l
      // 3b9: ldc_w -897858352
      // 3bc: i2l
      // 3bd: lxor
      // 3be: l2i
      // 3bf: invokestatic com/nnpg/aliceclient/access/b/km.X (II)I
      // 3c2: istore 4
      // 3c4: goto 141
      // 3c7: ldc_w -1825758565
      // 3ca: i2l
      // 3cb: ldc_w 83581772
      // 3ce: i2l
      // 3cf: lxor
      // 3d0: l2i
      // 3d1: ldc_w 1484924973
      // 3d4: i2l
      // 3d5: ldc_w 1484924963
      // 3d8: i2l
      // 3d9: lxor
      // 3da: l2i
      // 3db: idiv
      // 3dc: ldc2_w -1372340043
      // 3df: l2i
      // 3e0: ldc_w -485922332
      // 3e3: ixor
      // 3e4: iadd
      // 3e5: istore 4
      // 3e7: goto 141
      // 3ea: ldc_w 1218173382
      // 3ed: i2l
      // 3ee: ldc_w 2122711409
      // 3f1: i2l
      // 3f2: lxor
      // 3f3: l2i
      // 3f4: istore 4
      // 3f6: iload 4
      // 3f8: ldc2_w 1920791973
      // 3fb: l2i
      // 3fc: ldc_w -441930958
      // 3ff: ixor
      // 400: invokestatic com/nnpg/aliceclient/access/b/km.Y (II)I
      // 403: istore 4
      // 405: goto 141
      // 408: ldc_w 21050816
      // 40b: i2l
      // 40c: ldc_w -1768469481
      // 40f: i2l
      // 410: lxor
      // 411: l2i
      // 412: istore 4
      // 414: iload 4
      // 416: ldc2_w -96297377
      // 419: l2i
      // 41a: ldc_w 1785224130
      // 41d: ixor
      // 41e: invokestatic com/nnpg/aliceclient/access/b/km.Z (II)I
      // 421: istore 4
      // 423: goto 141
      // 426: ldc_w -1627412296
      // 429: i2l
      // 42a: ldc_w 1427041689
      // 42d: i2l
      // 42e: lxor
      // 42f: l2i
      // 430: istore 4
      // 432: iload 4
      // 434: ldc2_w 364022623
      // 437: l2i
      // 438: ldc_w -1246174810
      // 43b: ixor
      // 43c: invokestatic com/nnpg/aliceclient/access/b/km.aa (II)I
      // 43f: istore 4
      // 441: goto 141
      // 444: ldc_w 561851193
      // 447: i2l
      // 448: ldc_w -161477951
      // 44b: i2l
      // 44c: lxor
      // 44d: l2i
      // 44e: istore 4
      // 450: iload 4
      // 452: ldc_w 858368585
      // 455: i2l
      // 456: ldc_w 1068243876
      // 459: i2l
      // 45a: lxor
      // 45b: l2i
      // 45c: invokestatic com/nnpg/aliceclient/access/b/km.ab (II)I
      // 45f: istore 4
      // 461: goto 141
      // 464: ldc_w -308929416
      // 467: i2l
      // 468: ldc_w 1465530910
      // 46b: i2l
      // 46c: lxor
      // 46d: l2i
      // 46e: istore 4
      // 470: iload 4
      // 472: ldc_w -1369131508
      // 475: i2l
      // 476: ldc_w 45417461
      // 479: i2l
      // 47a: lxor
      // 47b: l2i
      // 47c: invokestatic com/nnpg/aliceclient/access/b/km.ac (II)I
      // 47f: istore 4
      // 481: goto 141
      // 484: ldc2_w -1163902570
      // 487: l2i
      // 488: ldc_w 924220716
      // 48b: ixor
      // 48c: ldc2_w -744480403
      // 48f: l2i
      // 490: ldc_w -1137937310
      // 493: ixor
      // 494: ixor
      // 495: ldc_w 1841845171
      // 498: i2l
      // 499: ldc_w -1483601667
      // 49c: i2l
      // 49d: lxor
      // 49e: l2i
      // 49f: iadd
      // 4a0: ldc2_w 1497678122
      // 4a3: l2i
      // 4a4: ldc_w -906090958
      // 4a7: ixor
      // 4a8: isub
      // 4a9: istore 4
      // 4ab: goto 198
      // 4ae: ldc2_w 418965887
      // 4b1: l2i
      // 4b2: ldc_w -1789995579
      // 4b5: ixor
      // 4b6: ldc2_w -1713455487
      // 4b9: l2i
      // 4ba: ldc_w -162337906
      // 4bd: ixor
      // 4be: ixor
      // 4bf: ldc_w 439500189
      // 4c2: i2l
      // 4c3: ldc_w -798464301
      // 4c6: i2l
      // 4c7: lxor
      // 4c8: l2i
      // 4c9: iadd
      // 4ca: ldc2_w -1180373764
      // 4cd: l2i
      // 4ce: ldc_w 689834980
      // 4d1: ixor
      // 4d2: isub
      // 4d3: istore 4
      // 4d5: goto 198
      // 4d8: ldc_w -114026244
      // 4db: i2l
      // 4dc: ldc_w 1860329771
      // 4df: i2l
      // 4e0: lxor
      // 4e1: l2i
      // 4e2: istore 4
      // 4e4: iload 4
      // 4e6: ldc2_w 1139627397
      // 4e9: l2i
      // 4ea: ldc_w 2100213887
      // 4ed: ixor
      // 4ee: invokestatic com/nnpg/aliceclient/access/b/km.ad (II)I
      // 4f1: istore 4
      // 4f3: goto 141
      // 4f6: ldc2_w 1100441940
      // 4f9: l2i
      // 4fa: ldc_w 2002196666
      // 4fd: ixor
      // 4fe: ldc2_w 851881073
      // 501: l2i
      // 502: ldc_w -441863778
      // 505: ixor
      // 506: ixor
      // 507: ldc2_w 407807941
      // 50a: l2i
      // 50b: ldc_w 407807944
      // 50e: ixor
      // 50f: idiv
      // 510: ldc2_w 933064524
      // 513: l2i
      // 514: ldc_w -727088617
      // 517: ixor
      // 518: invokestatic java/lang/Math.max (II)I
      // 51b: ldc2_w 856829930
      // 51e: l2i
      // 51f: ldc_w -425918257
      // 522: ixor
      // 523: imul
      // 524: ldc2_w -1108149070
      // 527: l2i
      // 528: ldc_w -1805171318
      // 52b: ixor
      // 52c: isub
      // 52d: istore 4
      // 52f: goto 141
      // 532: ldc2_w 1845369078
      // 535: l2i
      // 536: ldc_w -36243947
      // 539: ixor
      // 53a: istore 4
      // 53c: iload 4
      // 53e: ldc2_w 1331618064
      // 541: l2i
      // 542: ldc_w 1801167940
      // 545: ixor
      // 546: invokestatic com/nnpg/aliceclient/access/b/km.ae (II)I
      // 549: istore 4
      // 54b: goto 141
      // 54e: ldc2_w -1998464185
      // 551: l2i
      // 552: ldc_w -1024610674
      // 555: ixor
      // 556: istore 4
      // 558: iload 4
      // 55a: ldc_w -533063115
      // 55d: i2l
      // 55e: ldc_w -1460909038
      // 561: i2l
      // 562: lxor
      // 563: l2i
      // 564: invokestatic com/nnpg/aliceclient/access/b/km.af (II)I
      // 567: istore 4
      // 569: goto 1b0
      // try (77 -> 126): 623 null
   }

   public static void u(String var0, int var1, int var2) {
      int var5 = 2101843948;
      var5 = km.aA(var5, 738197542);

      while (true) {
         switch (var5) {
            case 1774783507:
            default:
               String var3 = var0;
               int var4 = -1;
               switch (var3.hashCode()) {
                  case -1904609636:
                     var5 = 160913840;
                     var5 = km.at(var5, -187784508);
                     break;
                  case 2590131:
                     var5 = (-73770981) - (1565929128) + (1680539003);
                     break;
                  default:
                     var5 = -1680647894;
                     var5 = km.au(var5, -1503705476);
               }

               while (true) {
                  switch (var5) {
                     case 40838894:
                        if (var3.equals("Swap")) {
                           var5 = -565645986;
                           var5 = km.ax(var5, -701274641);
                        } else {
                           var5 = -1680647894;
                           var5 = km.aw(var5, -1890106257);
                        }
                        break;
                     case 40838895:
                        var4 = 1;
                        var5 = Math.max(-1680647894 / 7, -1668248503)
                           + (280931458);
                        break;
                     case 40838896:
                        return;
                     case 40838897:
                        as.c(-1);
                        var5 = -852210952;
                        var5 = km.as(var5, -797989805);
                        break;
                     case 40838898:
                     default:
                        if (var3.equals("Pickup")) {
                           var5 = -412590406 ^ -920348310 ^ 740548900;
                        } else {
                           var5 = Math.max((-1680647894) / (7), -1668248503)
                              + (280931458);
                        }
                        break;
                     case 40838899:
                        v(w(var1), var2, SlotActionType.SWAP);
                        var5 = 904281849;
                        var5 = km.az(var5, 708240754);
                        break;
                     case 40838900:
                        var4 = 0;
                        var5 = -1680647894;
                        var5 = km.av(var5, -603532617);
                        break;
                     case 40838901:
                        v(w(var1), 0, SlotActionType.PICKUP);
                        v(w(var2), 0, SlotActionType.PICKUP);
                        v(w(var1), 0, SlotActionType.PICKUP);
                        var5 = (904281849) - (-1517856269) ^ -1842232330;
                        break;
                     case 40838902:
                        switch (var4) {
                           case 0:
                              var5 = 808855403;
                              var5 = km.ay(var5, 325640164);
                              break;
                           case 1:
                              var5 = (402969441) / (4) - 59903461;
                              break;
                           default:
                              var5 = 904281849 - -1517856269 ^ -1842232330;
                        }
                  }
               }
            case 1774783508:
               uL.e(
                  2,
                  -6,
                  -1,
                  -4,
                  256,
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824)
               );
               t.s(1, -4);
               var5 = -1516640645;
               var5 = km.ar(var5, -2021699594);
         }
      }
   }

   private static void v(int var0, int var1, SlotActionType var2) {
      int var3 = -1453409257;
      var3 = km.r(var3, 374729315);

      while (true) {
         switch (var3) {
            case -1342773541:
               if (C.a.interactionManager == null) {
                  var3 = 384518845;
                  var3 = km.q(var3, 1635875286);
               } else {
                  var3 = 177557482;
                  var3 = km.p(var3, 1078330716);
               }
               break;
            case -1342773540:
               aA.b(2);
            case -1342773542:
               return;
            case -1342773539:
               C.a.interactionManager.clickSlot(C.a.player.currentScreenHandler.syncId, var0, var1, var2, C.a.player);
               return;
            case -1342773538:
            default:
               if (C.a.player != null) {
                  var3 = 1373853091;
                  var3 = km.o(var3, -1541131657);
               } else {
                  var3 = 384518845;
                  var3 = km.n(var3, -807445158);
               }
         }
      }
   }

   public static int w(int var0) {
      int var3 = 2060862775;
      var3 = km.z(var3, -1230869783);

      ScreenHandler var10000;
      label85:
      while (true) {
         switch (var3) {
            case 1245978124:
               dz.r(6, 1, 12, 8);
               bp.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("cqaprni1b5ls3", 32) ^ -8272202409716820093L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bf0cf4aj4p4jq", 32) ^ 603921204026053242L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("clrrnhc4uun44", 32) ^ 778409749655805060L),
                  64
               );
            case 1245978125:
               var10000 = null;
               var3 = 1098495708 + -1089671383 ^ 1942557037;
               break label85;
            case 1245978126:
            default:
               if (C.a.player != null) {
                  var3 = (
                        Math.max(
                              -1598841338 - -943475118, -1559632944
                           )
                           ^ 1478959607
                     )
                     + (-914663476);
               } else {
                  var3 = (1800328786) * -1405914885 ^ 874650731;
               }
               break;
            case 1245978127:
               var10000 = C.a.player.currentScreenHandler;
               var3 = (1098495708) + (-1089671383) ^ 1942557037;
               break label85;
         }
      }

      ScreenHandler var1;
      switch (var3) {
         case 1934604137:
            oy.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("8v9siqn64hdkc", 32) ^ -3483654339794782580L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4mqgaccndiqdo", 32) ^ 5434167321479965112L),
               Float.intBitsToFloat(0),
               (boolean)((int)941925565L ^ true)
            );
         case 1934604136:
         default:
            var1 = var10000;
            if (var1 != null) {
               var3 = 1490900370;
               var3 = km.u(var3, -2025942360);
            } else {
               var3 = -720572061;
               var3 = km.t(var3, -673004159);
            }
      }

      while (true) {
         switch (var3) {
            case -1734823005:
               if (var0 <= 8) {
                  var3 = Math.max((1183598292) * (1606797241), 42816014)
                        * 1552220239
                        / 11
                     + -1777627061;
               } else {
                  var3 = Math.max(-454974048 - 1586769893, 1527869838)
                     - -1032274454;
               }
               break;
            case -1734823004:
               return var0;
            case -1734823003:
               if (var0 <= (35)) {
                  var3 = -1519237688;
                  var3 = km.w(var3, -874412646);
               } else {
                  var3 = Math.max(-720572061, -2068449183)
                        / 8
                        * (-1727144481)
                     ^ 1560678805;
               }
               break;
            case -1734823002:
               if (var0 >= 0) {
                  var3 = (-1230481555 + (2037381438)) * 286979425 - (1555278316) + -196935793
                     ^ 986660557;
               } else {
                  var3 = Math.max((-454974048) - 1586769893, 1527869838)
                     - -1032274454;
               }
               break;
            case -1734823001:
               int var2 = var1.slots.size() - (36);
               if (var2 >= 0) {
                  var3 = (474085358 * (-1211810399) + 896154372) * (-546277611)
                        - -1081194114
                     ^ 307530407;

                  label74:
                  while (true) {
                     switch (var3) {
                        case -1287311685:
                        default:
                           if (var0 <= (8)) {
                              var3 = 1154525557;
                              var3 = km.y(var3, 1805959854);
                           } else {
                              var3 = 582813166;
                              var3 = km.x(var3, 1832984625);
                           }
                           break;
                        case -1287311684:
                           ey.i(-7, 9167);
                           fI.C(
                              (boolean)(1),
                              (boolean)(0),
                              (boolean)((int)-295771625L ^ true),
                              Long.parseUnsignedLong("2u6etru3l551e", 32) ^ 3393987746318160910L,
                              2,
                              Long.parseUnsignedLong("c9l5sgnan6ea4", 32) ^ -4263575664215246492L,
                              (boolean)((int)-1001085193L ^ true),
                              Long.parseUnsignedLong("b5bogi94onch7", 32) ^ -5571215993548852729L,
                              10,
                              Long.parseUnsignedLong("f3lcpb7j6lbnu", 32) ^ -1020741129132658946L
                           );
                           var3 = -744208896;
                           var3 = km.s(var3, -376426299);
                           break;
                        case -1287311683:
                           var16 = var2 + (var0 - 9);
                           var3 = -1227266152 + (53407579);
                           break label74;
                        case -1287311682:
                           var16 = var2 + (27) + var0;
                           var3 = -1227266152 + (53407579);
                           break label74;
                     }
                  }

                  switch (var3) {
                     case -1173858574:
                        pK.f(-1, Float.intBitsToFloat(1082130432));
                     case -1173858573:
                     default:
                        return var16;
                  }
               }

               var3 = Math.max(-720572061, -2068449183)
                     / (8)
                     * -1727144481
                  ^ 1560678805;
               break;
            case -1734823000:
               return 10;
            case -1734822999:
               return 36 + var0;
            case -1734822998:
            default:
               if (C.a.player.playerScreenHandler != var1) {
                  var3 = -1684199250;
                  var3 = km.v(var3, 1110362571);
               } else {
                  var3 = Math.max(-720572061, -2068449183)
                        / 8
                        * (-1727144481)
                     ^ 1560678805;
               }
               break;
            case -1734822997:
               if (var0 >= 0) {
                  var3 = 594763066 - (-1965381227);
               } else {
                  var3 = Math.max(-720572061, -2068449183)
                        / 8
                        * -1727144481
                     ^ 1560678805;
               }
         }
      }
   }

   public static int x(Item var0) {
      return A(var0, 0, 35);
   }

   public static int y(Item var0) {
      return A(var0, 0, 8);
   }

   public static int z(Item var0) {
      return A(var0, 9, 35);
   }

   public static int A(Item var0, int var1, int var2) {
      int var4 = -587223090;
      var4 = km.F(var4, 1735275513);
      switch (var4) {
         case -992187848:
            return br.c((boolean)((int)30882226L ^ true), 11);
         case -992187847:
         default:
            int var3 = var2;
            var4 = -1580007172;
            var4 = km.C(var4, -544050214);

            while (true) {
               switch (var4) {
                  case 43642457:
                     if (C.a.player == null) {
                        var4 = -106560589 + 150203053;
                     } else {
                        var4 = 1623395055
                              * 2005523435
                              / 15
                              * 2128580535
                              * (-890979921)
                           - 424167166;
                     }
                     break;
                  case 43642458:
                     if (C.a.player.getInventory().getStack(var3).getItem() != var0) {
                        var4 = -1783581272 - -1178588413 + -2057403664 - 1588928313;
                     } else {
                        var4 = Math.max(
                              (-1857606660 * 1110340035 - -787047373) / 9,
                              -1874572057
                           )
                           ^ 22801912;
                     }
                     break;
                  case 43642459:
                     return var3;
                  case 43642460:
                     var4 = -324297241;
                     var4 = km.E(var4, 822069368);
                     break;
                  case 43642461:
                  default:
                     if (var3 >= var1) {
                        var4 = -1317523232;
                        var4 = km.D(var4, 66684835);
                     } else {
                        var4 = (
                                 (649573617) + (1823035539)
                                    ^ -1220951518
                                    ^ 998991960
                              )
                              - (-1296154991)
                           ^ 1871486771;
                     }
                     break;
                  case 43642462:
                     return -1;
                  case 43642463:
                     var3--;
                     var4 = Math.max(
                           -1580007172 * (-1805910419) - -602581483, 1717062985
                        )
                        + -1823878874;
                     break;
                  case 43642464:
                     return -1;
                  case 43642465:
                     throw null;
               }
            }
      }
   }

   static {
String[] var10000 = new String[5];
      var10000[0] = "None";
      var10000[1] = "Normal";
      var10000[2] = "Silent";
      var10000[3] = "AltPickup";
      var10000[4] = "AltSwap";
      a = var10000;
      var10000 = new String[2];
      var10000[0] = "Pickup";
      var10000[1] = "Swap";
      b = var10000;
   }

}
