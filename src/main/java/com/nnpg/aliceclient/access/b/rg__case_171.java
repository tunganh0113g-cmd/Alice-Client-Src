package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class rg {
   public static final String a;
private rg() {
   }

   public static lF a() {
      vI var0 = tr.b();
      return c(tr.d(), var0);
   }

   public static lF b(eG var0) {
      return c(var0, tr.b());
   }

   public static lF c(eG var0, vI var1) {
      int var2 = -464462210;
      var2 = hw.aj(var2, 1449317345);

      while (true) {
         switch (var2) {
            case 915111579:
               return new lF(var0.d(), var0.e(), var0.f(), var0.g(), ga.a().b(), var1);
            case 915111580:
               throw null;
            case 915111581:
            default:
               if (var0 == null) {
                  var2 = 727020079
                     - (352881658)
                     + -1012879102
                     + (1553852263);
               } else {
                  var2 = 881180051 + (1756002189) - (1722070661);
               }
               break;
            case 915111582:
               return new lF(ub.a, "", null, null, ga.a().b(), var1);
         }
      }
   }

   public static boolean d(lF var0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/nnpg/aliceclient/access/b/ub; with value 8
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.DoStatement.toJava(DoStatement.java:104)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: ldc2_w 1146614796
      // 003: l2i
      // 004: ldc -2035744717
      // 006: ixor
      // 007: istore 1
      // 008: iload 1
      // 009: ldc -1703006751
      // 00b: i2l
      // 00c: ldc -395072020
      // 00e: i2l
      // 00f: lxor
      // 010: l2i
      // 011: invokestatic com/nnpg/aliceclient/access/b/hw.z (II)I
      // 014: istore 1
      // 015: goto 0de
      // 018: aload 0
      // 019: ifnonnull 226
      // 01c: goto 256
      // 01f: ldc -2102424238
      // 021: i2l
      // 022: ldc -2102424238
      // 024: i2l
      // 025: lxor
      // 026: l2i
      // 027: ireturn
      // 028: aload 0
      // 029: invokevirtual com/nnpg/aliceclient/access/b/lF.f ()Lcom/nnpg/aliceclient/access/b/vI;
      // 02c: getstatic com/nnpg/aliceclient/access/b/vI.e Lcom/nnpg/aliceclient/access/b/vI;
      // 02f: if_acmpeq 26d
      // 032: goto 288
      // 035: aload 0
      // 036: invokevirtual com/nnpg/aliceclient/access/b/lF.f ()Lcom/nnpg/aliceclient/access/b/vI;
      // 039: getstatic com/nnpg/aliceclient/access/b/vI.d Lcom/nnpg/aliceclient/access/b/vI;
      // 03c: if_acmpne 2a3
      // 03f: goto 2be
      // 042: ldc -1869845320
      // 044: i2l
      // 045: ldc -1869845319
      // 047: i2l
      // 048: lxor
      // 049: l2i
      // 04a: goto 2d9
      // 04d: ldc 532770555
      // 04f: i2l
      // 050: ldc 532770555
      // 052: i2l
      // 053: lxor
      // 054: l2i
      // 055: goto 2f2
      // 058: ireturn
      // 059: aload 0
      // 05a: invokevirtual com/nnpg/aliceclient/access/b/lF.e ()Lcom/nnpg/aliceclient/access/b/np;
      // 05d: ifnull 318
      // 060: goto 33f
      // 063: getstatic com/nnpg/aliceclient/access/b/vX.a [I
      // 066: aload 0
      // 067: invokevirtual com/nnpg/aliceclient/access/b/lF.e ()Lcom/nnpg/aliceclient/access/b/np;
      // 06a: invokevirtual com/nnpg/aliceclient/access/b/np.b ()Lcom/nnpg/aliceclient/access/b/bI;
      // 06d: invokevirtual com/nnpg/aliceclient/access/b/bI.ordinal ()I
      // 070: iaload
      // 071: tableswitch 898 1 3 745 770 837
      // 08c: goto 40c
      // 08f: goto 429
      // 092: ldc -987792490
      // 094: i2l
      // 095: ldc -987792489
      // 097: i2l
      // 098: lxor
      // 099: l2i
      // 09a: ireturn
      // 09b: getstatic com/nnpg/aliceclient/access/b/vX.b [I
      // 09e: aload 0
      // 09f: invokevirtual com/nnpg/aliceclient/access/b/lF.a ()Lcom/nnpg/aliceclient/access/b/ub;
      // 0a2: invokevirtual com/nnpg/aliceclient/access/b/ub.ordinal ()I
      // 0a5: iaload
      // 0a6: tableswitch 1153 1 5 942 985 1028 1067 1108
      // 0c8: ldc2_w -2114195177
      // 0cb: l2i
      // 0cc: ldc -2114195178
      // 0ce: ixor
      // 0cf: goto 566
      // 0d2: ldc 616414640
      // 0d4: i2l
      // 0d5: ldc 616414640
      // 0d7: i2l
      // 0d8: lxor
      // 0d9: l2i
      // 0da: goto 595
      // 0dd: ireturn
      // 0de: iload 1
      // 0df: tableswitch -199 -1479910095 -1479910081 -183 -13 101 -192 -68 -170 -157 -134 -146 -77 -23 -83 -124 -199 -80
      // 128: iload 1
      // 129: tableswitch -209 -854379936 -854379934 -76 -209 115
      // 144: nop
      // 145: ldc 1304818980
      // 147: i2l
      // 148: ldc 1304818985
      // 14a: i2l
      // 14b: lxor
      // 14c: l2i
      // 14d: ldc -1863896415
      // 14f: i2l
      // 150: ldc -1863896415
      // 152: i2l
      // 153: lxor
      // 154: l2i
      // 155: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 158: bipush 8
      // 15a: aaload
      // 15b: bipush 32
      // 15d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 160: ldc2_w 7778145425149351111
      // 163: lxor
      // 164: ldc -1204855412
      // 166: i2l
      // 167: ldc -1204855411
      // 169: i2l
      // 16a: lxor
      // 16b: l2i
      // 16c: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 16f: bipush 0
      // 170: aaload
      // 171: bipush 32
      // 173: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 176: ldc2_w 1866884121342745126
      // 179: lxor
      // 17a: ldc -57969038
      // 17c: i2l
      // 17d: ldc -57969040
      // 17f: i2l
      // 180: lxor
      // 181: l2i
      // 182: ldc -1044022729
      // 184: i2l
      // 185: ldc -1044022730
      // 187: i2l
      // 188: lxor
      // 189: l2i
      // 18a: invokestatic com/nnpg/aliceclient/access/b/dM.g (IIJZJII)[I
      // 18d: pop
      // 18e: ldc2_w 511801104
      // 191: l2i
      // 192: ldc 511801105
      // 194: ixor
      // 195: invokestatic com/nnpg/aliceclient/access/b/kD.f (I)I
      // 198: pop
      // 199: goto 059
      // 19c: pop
      // 19d: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1a0: bipush 6
      // 1a2: aaload
      // 1a3: bipush 32
      // 1a5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1a8: ldc2_w -2916691370229767444
      // 1ab: lxor
      // 1ac: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1af: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1b2: bipush 4
      // 1b3: aaload
      // 1b4: bipush 32
      // 1b6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1b9: ldc2_w 6686364919349290383
      // 1bc: lxor
      // 1bd: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1c0: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1c3: bipush 5
      // 1c4: aaload
      // 1c5: bipush 32
      // 1c7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1ca: ldc2_w -3732176743642302648
      // 1cd: lxor
      // 1ce: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1d1: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1d4: bipush 3
      // 1d5: aaload
      // 1d6: bipush 32
      // 1d8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1db: ldc2_w 6773485325602663195
      // 1de: lxor
      // 1df: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1e2: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1e5: bipush 7
      // 1e7: aaload
      // 1e8: bipush 32
      // 1ea: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1ed: ldc2_w -7098890773831473682
      // 1f0: lxor
      // 1f1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1f4: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1f7: bipush 1
      // 1f8: aaload
      // 1f9: bipush 32
      // 1fb: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1fe: ldc2_w -5139282268484111446
      // 201: lxor
      // 202: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 205: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 208: bipush 2
      // 209: aaload
      // 20a: bipush 32
      // 20c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 20f: ldc2_w 5665444663263924643
      // 212: lxor
      // 213: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 216: invokestatic com/nnpg/aliceclient/access/b/ny.g (DDDDDDD)Ljava/lang/Float;
      // 219: pop
      // 21a: invokestatic com/nnpg/aliceclient/access/b/eJ.a ()Z
      // 21d: pop
      // 21e: ldc2_w -1702591479
      // 221: l2i
      // 222: ldc -1702591480
      // 224: ixor
      // 225: ireturn
      // 226: ldc2_w -2032720434
      // 229: l2i
      // 22a: ldc -1992831020
      // 22c: ixor
      // 22d: ldc -1516811612
      // 22f: i2l
      // 230: ldc -1209282056
      // 232: i2l
      // 233: lxor
      // 234: l2i
      // 235: iadd
      // 236: ldc -437639752
      // 238: i2l
      // 239: ldc -1695316970
      // 23b: i2l
      // 23c: lxor
      // 23d: l2i
      // 23e: ixor
      // 23f: ldc2_w -1352856519
      // 242: l2i
      // 243: ldc 1453583693
      // 245: ixor
      // 246: invokestatic java/lang/Math.max (II)I
      // 249: ldc -1667106715
      // 24b: i2l
      // 24c: ldc 1714389388
      // 24e: i2l
      // 24f: lxor
      // 250: l2i
      // 251: ixor
      // 252: istore 1
      // 253: goto 0de
      // 256: ldc2_w -1726548194
      // 259: l2i
      // 25a: ldc 44205099
      // 25c: ixor
      // 25d: istore 1
      // 25e: iload 1
      // 25f: ldc2_w -849579909
      // 262: l2i
      // 263: ldc 1057143851
      // 265: ixor
      // 266: invokestatic com/nnpg/aliceclient/access/b/hw.p (II)I
      // 269: istore 1
      // 26a: goto 0de
      // 26d: ldc -1167786617
      // 26f: i2l
      // 270: ldc 1702115372
      // 272: i2l
      // 273: lxor
      // 274: l2i
      // 275: istore 1
      // 276: iload 1
      // 277: ldc_w -1231909673
      // 27a: i2l
      // 27b: ldc_w -1126892006
      // 27e: i2l
      // 27f: lxor
      // 280: l2i
      // 281: invokestatic com/nnpg/aliceclient/access/b/hw.q (II)I
      // 284: istore 1
      // 285: goto 0de
      // 288: ldc_w 1000935304
      // 28b: i2l
      // 28c: ldc_w -289068438
      // 28f: i2l
      // 290: lxor
      // 291: l2i
      // 292: istore 1
      // 293: iload 1
      // 294: ldc2_w 147914087
      // 297: l2i
      // 298: ldc_w 169979706
      // 29b: ixor
      // 29c: invokestatic com/nnpg/aliceclient/access/b/hw.r (II)I
      // 29f: istore 1
      // 2a0: goto 0de
      // 2a3: ldc_w 1236785326
      // 2a6: i2l
      // 2a7: ldc_w 276732413
      // 2aa: i2l
      // 2ab: lxor
      // 2ac: l2i
      // 2ad: istore 1
      // 2ae: iload 1
      // 2af: ldc2_w -1256194223
      // 2b2: l2i
      // 2b3: ldc_w 1682200048
      // 2b6: ixor
      // 2b7: invokestatic com/nnpg/aliceclient/access/b/hw.s (II)I
      // 2ba: istore 1
      // 2bb: goto 0de
      // 2be: ldc2_w 1323199980
      // 2c1: l2i
      // 2c2: ldc_w 1557185673
      // 2c5: ixor
      // 2c6: istore 1
      // 2c7: iload 1
      // 2c8: ldc_w -1063163597
      // 2cb: i2l
      // 2cc: ldc_w -899146221
      // 2cf: i2l
      // 2d0: lxor
      // 2d1: l2i
      // 2d2: invokestatic com/nnpg/aliceclient/access/b/hw.t (II)I
      // 2d5: istore 1
      // 2d6: goto 0de
      // 2d9: ldc2_w 1395148938
      // 2dc: l2i
      // 2dd: ldc_w 1001061789
      // 2e0: ixor
      // 2e1: istore 1
      // 2e2: iload 1
      // 2e3: ldc2_w 1288609214
      // 2e6: l2i
      // 2e7: ldc_w -374374142
      // 2ea: ixor
      // 2eb: invokestatic com/nnpg/aliceclient/access/b/hw.u (II)I
      // 2ee: istore 1
      // 2ef: goto 128
      // 2f2: ldc2_w 903428116
      // 2f5: l2i
      // 2f6: ldc_w 1566280963
      // 2f9: ixor
      // 2fa: ldc_w -2058426734
      // 2fd: iadd
      // 2fe: ldc_w -480090804
      // 301: i2l
      // 302: ldc_w 2144308772
      // 305: i2l
      // 306: lxor
      // 307: l2i
      // 308: iadd
      // 309: ldc_w -319310732
      // 30c: i2l
      // 30d: ldc_w -1415905020
      // 310: i2l
      // 311: lxor
      // 312: l2i
      // 313: ixor
      // 314: istore 1
      // 315: goto 128
      // 318: ldc2_w 949032969
      // 31b: l2i
      // 31c: ldc_w -1630357503
      // 31f: ixor
      // 320: ldc2_w -307495930
      // 323: l2i
      // 324: ldc_w -3440606
      // 327: ixor
      // 328: ixor
      // 329: ldc2_w -1491587489
      // 32c: l2i
      // 32d: ldc_w 568585514
      // 330: ixor
      // 331: ixor
      // 332: ldc2_w 1384223850
      // 335: l2i
      // 336: ldc_w -645114290
      // 339: ixor
      // 33a: isub
      // 33b: istore 1
      // 33c: goto 0de
      // 33f: ldc_w -1059292895
      // 342: i2l
      // 343: ldc_w 2025379682
      // 346: i2l
      // 347: lxor
      // 348: l2i
      // 349: istore 1
      // 34a: iload 1
      // 34b: ldc2_w 1568135203
      // 34e: l2i
      // 34f: ldc_w -1279389571
      // 352: ixor
      // 353: invokestatic com/nnpg/aliceclient/access/b/hw.v (II)I
      // 356: istore 1
      // 357: goto 0de
      // 35a: ldc2_w -564905252
      // 35d: l2i
      // 35e: ldc_w -1707637609
      // 361: ixor
      // 362: istore 1
      // 363: iload 1
      // 364: ldc2_w -454496501
      // 367: l2i
      // 368: ldc_w -768780269
      // 36b: ixor
      // 36c: invokestatic com/nnpg/aliceclient/access/b/hw.w (II)I
      // 36f: istore 1
      // 370: goto 0de
      // 373: ldc_w -323688805
      // 376: i2l
      // 377: ldc_w -1462282032
      // 37a: i2l
      // 37b: lxor
      // 37c: l2i
      // 37d: ldc_w -392381542
      // 380: i2l
      // 381: ldc_w 1807938671
      // 384: i2l
      // 385: lxor
      // 386: l2i
      // 387: iadd
      // 388: ldc_w -1871742359
      // 38b: i2l
      // 38c: ldc_w -1871742357
      // 38f: i2l
      // 390: lxor
      // 391: l2i
      // 392: idiv
      // 393: ldc_w -1883990460
      // 396: i2l
      // 397: ldc_w 1909386973
      // 39a: i2l
      // 39b: lxor
      // 39c: l2i
      // 39d: imul
      // 39e: ldc2_w 1716798749
      // 3a1: l2i
      // 3a2: ldc_w -854734561
      // 3a5: ixor
      // 3a6: ixor
      // 3a7: ldc_w -466019128
      // 3aa: i2l
      // 3ab: ldc_w 901409838
      // 3ae: i2l
      // 3af: lxor
      // 3b0: l2i
      // 3b1: isub
      // 3b2: istore 1
      // 3b3: goto 0de
      // 3b6: ldc2_w 550551456
      // 3b9: l2i
      // 3ba: ldc_w 1689453035
      // 3bd: ixor
      // 3be: ldc_w 311005462
      // 3c1: i2l
      // 3c2: ldc_w -1848123677
      // 3c5: i2l
      // 3c6: lxor
      // 3c7: l2i
      // 3c8: iadd
      // 3c9: ldc2_w -588935212
      // 3cc: l2i
      // 3cd: ldc_w -588935210
      // 3d0: ixor
      // 3d1: idiv
      // 3d2: ldc2_w 1278701895
      // 3d5: l2i
      // 3d6: ldc_w -1303574050
      // 3d9: ixor
      // 3da: imul
      // 3db: ldc2_w -559987611
      // 3de: l2i
      // 3df: ldc_w 1975961703
      // 3e2: ixor
      // 3e3: ixor
      // 3e4: ldc_w 1474721609
      // 3e7: i2l
      // 3e8: ldc_w -2040199249
      // 3eb: i2l
      // 3ec: lxor
      // 3ed: l2i
      // 3ee: isub
      // 3ef: istore 1
      // 3f0: goto 0de
      // 3f3: ldc2_w -810020285
      // 3f6: l2i
      // 3f7: ldc_w 309300348
      // 3fa: ixor
      // 3fb: istore 1
      // 3fc: iload 1
      // 3fd: ldc2_w 1838232789
      // 400: l2i
      // 401: ldc_w 853672590
      // 404: ixor
      // 405: invokestatic com/nnpg/aliceclient/access/b/hw.x (II)I
      // 408: istore 1
      // 409: goto 0de
      // 40c: ldc_w -1736594005
      // 40f: i2l
      // 410: ldc_w -2063788263
      // 413: i2l
      // 414: lxor
      // 415: l2i
      // 416: istore 1
      // 417: iload 1
      // 418: ldc_w -1523514700
      // 41b: i2l
      // 41c: ldc_w 1888161183
      // 41f: i2l
      // 420: lxor
      // 421: l2i
      // 422: invokestatic com/nnpg/aliceclient/access/b/hw.y (II)I
      // 425: istore 1
      // 426: goto 0de
      // 429: ldc_w 552662073
      // 42c: i2l
      // 42d: ldc_w -2035067855
      // 430: i2l
      // 431: lxor
      // 432: l2i
      // 433: ldc_w -1081743704
      // 436: i2l
      // 437: ldc_w -1377461620
      // 43a: i2l
      // 43b: lxor
      // 43c: l2i
      // 43d: ixor
      // 43e: ldc2_w -278891911
      // 441: l2i
      // 442: ldc_w 1771811084
      // 445: ixor
      // 446: ixor
      // 447: ldc2_w 505797007
      // 44a: l2i
      // 44b: ldc_w -1792533589
      // 44e: ixor
      // 44f: isub
      // 450: istore 1
      // 451: goto 0de
      // 454: ldc2_w -1967323252
      // 457: l2i
      // 458: ldc_w 463822841
      // 45b: ixor
      // 45c: ldc2_w -540362534
      // 45f: l2i
      // 460: ldc_w -269772518
      // 463: ixor
      // 464: iadd
      // 465: ldc_w -1781117792
      // 468: i2l
      // 469: ldc_w 523250098
      // 46c: i2l
      // 46d: lxor
      // 46e: l2i
      // 46f: isub
      // 470: ldc_w 1429503507
      // 473: i2l
      // 474: ldc_w -995281397
      // 477: i2l
      // 478: lxor
      // 479: l2i
      // 47a: ixor
      // 47b: istore 1
      // 47c: goto 0de
      // 47f: ldc2_w 368672615
      // 482: l2i
      // 483: ldc_w -2065619182
      // 486: ixor
      // 487: ldc_w -694101812
      // 48a: i2l
      // 48b: ldc_w -427689716
      // 48e: i2l
      // 48f: lxor
      // 490: l2i
      // 491: iadd
      // 492: ldc_w 495098620
      // 495: i2l
      // 496: ldc_w -1754988562
      // 499: i2l
      // 49a: lxor
      // 49b: l2i
      // 49c: isub
      // 49d: ldc2_w 869776695
      // 4a0: l2i
      // 4a1: ldc_w -1571883729
      // 4a4: ixor
      // 4a5: ixor
      // 4a6: istore 1
      // 4a7: goto 0de
      // 4aa: ldc2_w -1558983443
      // 4ad: l2i
      // 4ae: ldc_w 839619736
      // 4b1: ixor
      // 4b2: ldc2_w 1894170324
      // 4b5: l2i
      // 4b6: ldc_w 1086824212
      // 4b9: ixor
      // 4ba: iadd
      // 4bb: ldc2_w -9171758
      // 4be: l2i
      // 4bf: ldc_w 1972529600
      // 4c2: ixor
      // 4c3: isub
      // 4c4: ldc2_w 692134981
      // 4c7: l2i
      // 4c8: ldc_w -1193776035
      // 4cb: ixor
      // 4cc: ixor
      // 4cd: istore 1
      // 4ce: goto 0de
      // 4d1: ldc2_w 876493850
      // 4d4: l2i
      // 4d5: ldc_w -1524210577
      // 4d8: ixor
      // 4d9: ldc2_w 1311114270
      // 4dc: l2i
      // 4dd: ldc_w 2114397662
      // 4e0: ixor
      // 4e1: iadd
      // 4e2: ldc2_w 1557569883
      // 4e5: l2i
      // 4e6: ldc_w -701447095
      // 4e9: ixor
      // 4ea: isub
      // 4eb: ldc_w 841557041
      // 4ee: i2l
      // 4ef: ldc_w -1548719063
      // 4f2: i2l
      // 4f3: lxor
      // 4f4: l2i
      // 4f5: ixor
      // 4f6: istore 1
      // 4f7: goto 0de
      // 4fa: ldc_w 1421467130
      // 4fd: i2l
      // 4fe: ldc_w -979270257
      // 501: i2l
      // 502: lxor
      // 503: l2i
      // 504: ldc2_w -492507566
      // 507: l2i
      // 508: ldc_w -762982510
      // 50b: ixor
      // 50c: iadd
      // 50d: ldc_w -1585685366
      // 510: i2l
      // 511: ldc_w 731527576
      // 514: i2l
      // 515: lxor
      // 516: l2i
      // 517: isub
      // 518: ldc_w -1006457010
      // 51b: i2l
      // 51c: ldc_w 1436280662
      // 51f: i2l
      // 520: lxor
      // 521: l2i
      // 522: ixor
      // 523: istore 1
      // 524: goto 0de
      // 527: ldc_w 599675151
      // 52a: i2l
      // 52b: ldc_w 2008850368
      // 52e: i2l
      // 52f: lxor
      // 530: l2i
      // 531: ldc2_w -1679036234
      // 534: l2i
      // 535: ldc_w -1455201530
      // 538: ixor
      // 539: iadd
      // 53a: ldc_w 1133925843
      // 53d: i2l
      // 53e: ldc_w -780838562
      // 541: i2l
      // 542: lxor
      // 543: l2i
      // 544: isub
      // 545: ldc_w 1071716395
      // 548: i2l
      // 549: ldc_w 1071716387
      // 54c: i2l
      // 54d: lxor
      // 54e: l2i
      // 54f: idiv
      // 550: ldc2_w -1856191438
      // 553: l2i
      // 554: ldc_w 1336125156
      // 557: ixor
      // 558: isub
      // 559: ldc2_w 1875239319
      // 55c: l2i
      // 55d: ldc_w -409643810
      // 560: ixor
      // 561: iadd
      // 562: istore 1
      // 563: goto 0de
      // 566: ldc_w -1135728822
      // 569: i2l
      // 56a: ldc_w -926868716
      // 56d: i2l
      // 56e: lxor
      // 56f: l2i
      // 570: ldc_w -1388335825
      // 573: i2l
      // 574: ldc_w -487978561
      // 577: i2l
      // 578: lxor
      // 579: l2i
      // 57a: ixor
      // 57b: ldc_w -1323471861
      // 57e: i2l
      // 57f: ldc_w -1019349782
      // 582: i2l
      // 583: lxor
      // 584: l2i
      // 585: invokestatic java/lang/Math.max (II)I
      // 588: ldc2_w -681121855
      // 58b: l2i
      // 58c: ldc_w -1919648066
      // 58f: ixor
      // 590: iadd
      // 591: istore 1
      // 592: goto 128
      // 595: ldc_w 798307503
      // 598: i2l
      // 599: ldc_w 1528432881
      // 59c: i2l
      // 59d: lxor
      // 59e: l2i
      // 59f: ldc2_w 286568781
      // 5a2: l2i
      // 5a3: ldc_w 1589712349
      // 5a6: ixor
      // 5a7: ixor
      // 5a8: ldc2_w 984348690
      // 5ab: l2i
      // 5ac: ldc_w 1217093875
      // 5af: ixor
      // 5b0: invokestatic java/lang/Math.max (II)I
      // 5b3: ldc2_w -1781754184
      // 5b6: l2i
      // 5b7: ldc_w -818016313
      // 5ba: ixor
      // 5bb: iadd
      // 5bc: istore 1
      // 5bd: goto 128
   }

   public static boolean e(lF var0) {
      int var1 = -964330332;
      var1 = hw.ai(var1, 160264075);

      while (true) {
         int var10000;
         switch (var1) {
            case 363278648:
               throw null;
            case 363278649:
               if (var0.a() != ub.h) {
                  var1 = 1727681585;
                  var1 = hw.ac(var1, 1087053449);
               } else {
                  var1 = -524457023;
                  var1 = hw.ab(var1, -616710742);
               }
               continue;
            case 363278650:
               var10000 = 1;
               var1 = 752679369;
               var1 = hw.ag(var1, 1782123775);
               break;
            case 363278651:
               if (var0.a() == ub.i) {
                  var1 = -524457023;
                  var1 = hw.ad(var1, 1868929622);
               } else {
                  var1 = (((-1652189749) + (-1784469003)) / 6 ^ 73236835)
                        * 279353769
                     ^ -925253753;
               }
               continue;
            case 363278652:
               var10000 = 0;
               var1 = 752679369;
               var1 = hw.ah(var1, 1680209685);
               break;
            case 363278653:
               if (var0.f() == vI.e) {
                  var1 = 1947684894;
                  var1 = hw.aa(var1, 1909273260);
               } else {
                  var1 = (((-1652189749) + -1784469003) / (6) ^ 73236835)
                        * 279353769
                     ^ -925253753;
               }
               continue;
            case 363278654:
            default:
               if (var0 != null) {
                  var1 = 776331078;
                  var1 = hw.Z(var1, 2063635373);
               } else {
                  var1 = -1652189749;
                  var1 = hw.Y(var1, 270985283);
               }
               continue;
            case 363278655:
               if (var0.e() != null) {
                  var1 = (-1185866746) * -1105742173 - -1427553613 - -527783969;
               } else {
                  var1 = -1652189749;
                  var1 = hw.ae(var1, 311480867);
               }
               continue;
            case 363278656:
               if (var0.e().b() == bI.g) {
                  var1 = (-1166580829) / 2 ^ -929267480;
               } else {
                  var1 = -1652189749;
                  var1 = hw.af(var1, 1419797512);
               }
               continue;
         }

         switch (var1) {
            case 684602221:
            default:
               return (boolean)var10000;
            case 684602222:
               return (boolean)(0);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String f(lF var0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/nnpg/aliceclient/access/b/bI; with value 6
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.DoStatement.toJava(DoStatement.java:104)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: ldc_w 1403739935
      // 003: i2l
      // 004: ldc_w 1377800956
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc2_w 2005888836
      // 00d: l2i
      // 00e: ldc_w 2005888842
      // 011: ixor
      // 012: idiv
      // 013: ldc_w -1681468091
      // 016: i2l
      // 017: ldc_w -2107319822
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: invokestatic java/lang/Math.max (II)I
      // 020: ldc_w 1231087095
      // 023: i2l
      // 024: ldc_w -328850504
      // 027: i2l
      // 028: lxor
      // 029: l2i
      // 02a: invokestatic java/lang/Math.max (II)I
      // 02d: ldc_w -1893654459
      // 030: i2l
      // 031: ldc_w -531629162
      // 034: i2l
      // 035: lxor
      // 036: l2i
      // 037: imul
      // 038: ldc_w -1865772548
      // 03b: i2l
      // 03c: ldc_w -469180965
      // 03f: i2l
      // 040: lxor
      // 041: l2i
      // 042: isub
      // 043: istore 1
      // 044: goto 1f6
      // 047: aload 0
      // 048: ifnonnull 29f
      // 04b: goto 2c1
      // 04e: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 051: bipush 60
      // 053: aaload
      // 054: areturn
      // 055: aload 0
      // 056: invokevirtual com/nnpg/aliceclient/access/b/lF.f ()Lcom/nnpg/aliceclient/access/b/vI;
      // 059: getstatic com/nnpg/aliceclient/access/b/vI.e Lcom/nnpg/aliceclient/access/b/vI;
      // 05c: if_acmpeq 2da
      // 05f: goto 30c
      // 062: getstatic com/nnpg/aliceclient/access/b/vX.c [I
      // 065: aload 0
      // 066: invokevirtual com/nnpg/aliceclient/access/b/lF.f ()Lcom/nnpg/aliceclient/access/b/vI;
      // 069: invokevirtual com/nnpg/aliceclient/access/b/vI.ordinal ()I
      // 06c: iaload
      // 06d: tableswitch 848 1 5 696 723 743 770 792
      // 090: new java/lang/MatchException
      // 093: dup
      // 094: aconst_null
      // 095: aconst_null
      // 096: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 099: athrow
      // 09a: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 09d: bipush 65
      // 09f: aaload
      // 0a0: goto 3da
      // 0a3: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0a6: bipush 59
      // 0a8: aaload
      // 0a9: goto 412
      // 0ac: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0af: bipush 63
      // 0b1: aaload
      // 0b2: goto 44a
      // 0b5: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0b8: bipush 61
      // 0ba: aaload
      // 0bb: goto 467
      // 0be: new java/lang/AssertionError
      // 0c1: dup
      // 0c2: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0c5: bipush 69
      // 0c7: aaload
      // 0c8: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0cb: athrow
      // 0cc: areturn
      // 0cd: aload 0
      // 0ce: invokevirtual com/nnpg/aliceclient/access/b/lF.e ()Lcom/nnpg/aliceclient/access/b/np;
      // 0d1: ifnull 47d
      // 0d4: goto 498
      // 0d7: getstatic com/nnpg/aliceclient/access/b/vX.b [I
      // 0da: aload 0
      // 0db: invokevirtual com/nnpg/aliceclient/access/b/lF.a ()Lcom/nnpg/aliceclient/access/b/ub;
      // 0de: invokevirtual com/nnpg/aliceclient/access/b/ub.ordinal ()I
      // 0e1: iaload
      // 0e2: tableswitch 1152 1 5 975 1042 1069 1103 1130
      // 104: goto 576
      // 107: getstatic com/nnpg/aliceclient/access/b/vX.a [I
      // 10a: aload 0
      // 10b: invokevirtual com/nnpg/aliceclient/access/b/lF.e ()Lcom/nnpg/aliceclient/access/b/np;
      // 10e: invokevirtual com/nnpg/aliceclient/access/b/np.b ()Lcom/nnpg/aliceclient/access/b/bI;
      // 111: invokevirtual com/nnpg/aliceclient/access/b/bI.ordinal ()I
      // 114: iaload
      // 115: tableswitch 1254 1 3 1150 1177 1222
      // 130: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 133: bipush 71
      // 135: aaload
      // 136: areturn
      // 137: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 13a: bipush 70
      // 13c: aaload
      // 13d: areturn
      // 13e: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 141: bipush 58
      // 143: aaload
      // 144: areturn
      // 145: getstatic com/nnpg/aliceclient/access/b/vX.b [I
      // 148: aload 0
      // 149: invokevirtual com/nnpg/aliceclient/access/b/lF.a ()Lcom/nnpg/aliceclient/access/b/ub;
      // 14c: invokevirtual com/nnpg/aliceclient/access/b/ub.ordinal ()I
      // 14f: iaload
      // 150: tableswitch 1642 1 12 1224 1251 1273 1298 1323 1368 1431 1489 1516 1543 1572 1599
      // 190: new java/lang/MatchException
      // 193: dup
      // 194: aconst_null
      // 195: aconst_null
      // 196: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 199: athrow
      // 19a: aload 0
      // 19b: invokestatic com/nnpg/aliceclient/access/b/rg.e (Lcom/nnpg/aliceclient/access/b/lF;)Z
      // 19e: ifeq 7d5
      // 1a1: goto 800
      // 1a4: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1a7: bipush 56
      // 1a9: aaload
      // 1aa: goto 819
      // 1ad: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1b0: bipush 67
      // 1b2: aaload
      // 1b3: goto 836
      // 1b6: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1b9: bipush 66
      // 1bb: aaload
      // 1bc: goto 865
      // 1bf: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1c2: bipush 19
      // 1c4: aaload
      // 1c5: goto 880
      // 1c8: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1cb: bipush 68
      // 1cd: aaload
      // 1ce: goto 89b
      // 1d1: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1d4: bipush 64
      // 1d6: aaload
      // 1d7: goto 8c8
      // 1da: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1dd: bipush 55
      // 1df: aaload
      // 1e0: goto 8f7
      // 1e3: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1e6: bipush 62
      // 1e8: aaload
      // 1e9: goto 914
      // 1ec: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1ef: bipush 57
      // 1f1: aaload
      // 1f2: goto 92f
      // 1f5: areturn
      // 1f6: iload 1
      // 1f7: tableswitch -432 475052967 475052996 -322 -65 -298 -243 -56 -74 -38 -432 -425 -11 -418 -192 -83 -240 -93 -405 -288 -20 -340 -47 -331 -349 -313 161 -103 -199 -178 -359 -185 -29
      // 27c: iload 1
      // 27d: tableswitch -433 -1409235331 -1409235329 -433 -136 30
      // 298: nop
      // 299: aconst_null
      // 29a: athrow
      // 29b: nop
      // 29c: pop
      // 29d: aconst_null
      // 29e: athrow
      // 29f: ldc2_w -471358555
      // 2a2: l2i
      // 2a3: ldc_w -735459448
      // 2a6: ixor
      // 2a7: ldc_w 1919682191
      // 2aa: i2l
      // 2ab: ldc_w -1621981488
      // 2ae: i2l
      // 2af: lxor
      // 2b0: l2i
      // 2b1: imul
      // 2b2: ldc_w -517629578
      // 2b5: i2l
      // 2b6: ldc_w -1449617528
      // 2b9: i2l
      // 2ba: lxor
      // 2bb: l2i
      // 2bc: iadd
      // 2bd: istore 1
      // 2be: goto 1f6
      // 2c1: ldc2_w 955683461
      // 2c4: l2i
      // 2c5: ldc_w -1216069533
      // 2c8: ixor
      // 2c9: istore 1
      // 2ca: iload 1
      // 2cb: ldc2_w -112169589
      // 2ce: l2i
      // 2cf: ldc_w 1946866418
      // 2d2: ixor
      // 2d3: invokestatic com/nnpg/aliceclient/access/b/hw.ar (II)I
      // 2d6: istore 1
      // 2d7: goto 1f6
      // 2da: ldc2_w 777618131
      // 2dd: l2i
      // 2de: ldc_w -1593167516
      // 2e1: ixor
      // 2e2: ldc2_w 673086303
      // 2e5: l2i
      // 2e6: ldc_w 1780864116
      // 2e9: ixor
      // 2ea: imul
      // 2eb: ldc2_w 254043356
      // 2ee: l2i
      // 2ef: ldc_w -1300646079
      // 2f2: ixor
      // 2f3: isub
      // 2f4: ldc2_w 363006822
      // 2f7: l2i
      // 2f8: ldc_w -1821172850
      // 2fb: ixor
      // 2fc: ixor
      // 2fd: ldc_w 1234800943
      // 300: i2l
      // 301: ldc_w 846316750
      // 304: i2l
      // 305: lxor
      // 306: l2i
      // 307: iadd
      // 308: istore 1
      // 309: goto 1f6
      // 30c: ldc2_w 1252481717
      // 30f: l2i
      // 310: ldc_w -448054931
      // 313: ixor
      // 314: istore 1
      // 315: iload 1
      // 316: ldc2_w 1562087385
      // 319: l2i
      // 31a: ldc_w 1549019129
      // 31d: ixor
      // 31e: invokestatic com/nnpg/aliceclient/access/b/hw.as (II)I
      // 321: istore 1
      // 322: goto 1f6
      // 325: ldc_w -1006738582
      // 328: i2l
      // 329: ldc_w -75266196
      // 32c: i2l
      // 32d: lxor
      // 32e: l2i
      // 32f: istore 1
      // 330: iload 1
      // 331: ldc2_w -1078148384
      // 334: l2i
      // 335: ldc_w -1747067458
      // 338: ixor
      // 339: invokestatic com/nnpg/aliceclient/access/b/hw.at (II)I
      // 33c: istore 1
      // 33d: goto 1f6
      // 340: ldc2_w 1367891223
      // 343: l2i
      // 344: ldc_w -1641557978
      // 347: ixor
      // 348: istore 1
      // 349: iload 1
      // 34a: ldc_w -2055676931
      // 34d: invokestatic com/nnpg/aliceclient/access/b/hw.au (II)I
      // 350: istore 1
      // 351: goto 1f6
      // 354: ldc_w -304214863
      // 357: i2l
      // 358: ldc_w -756288186
      // 35b: i2l
      // 35c: lxor
      // 35d: l2i
      // 35e: istore 1
      // 35f: iload 1
      // 360: ldc2_w -1442596109
      // 363: l2i
      // 364: ldc_w 493323618
      // 367: ixor
      // 368: invokestatic com/nnpg/aliceclient/access/b/hw.av (II)I
      // 36b: istore 1
      // 36c: goto 1f6
      // 36f: ldc_w 923489390
      // 372: i2l
      // 373: ldc_w -452993136
      // 376: i2l
      // 377: lxor
      // 378: l2i
      // 379: istore 1
      // 37a: iload 1
      // 37b: ldc_w 1389574701
      // 37e: invokestatic com/nnpg/aliceclient/access/b/hw.aw (II)I
      // 381: istore 1
      // 382: goto 1f6
      // 385: ldc_w 1950245224
      // 388: i2l
      // 389: ldc_w 205647570
      // 38c: i2l
      // 38d: lxor
      // 38e: l2i
      // 38f: ldc_w -323107333
      // 392: i2l
      // 393: ldc_w -1789104784
      // 396: i2l
      // 397: lxor
      // 398: l2i
      // 399: isub
      // 39a: ldc2_w 1239163374
      // 39d: l2i
      // 39e: ldc_w 2110801898
      // 3a1: ixor
      // 3a2: iadd
      // 3a3: ldc_w 2099501269
      // 3a6: i2l
      // 3a7: ldc_w 2099501276
      // 3aa: i2l
      // 3ab: lxor
      // 3ac: l2i
      // 3ad: idiv
      // 3ae: ldc_w -1310616585
      // 3b1: i2l
      // 3b2: ldc_w 1488059071
      // 3b5: i2l
      // 3b6: lxor
      // 3b7: l2i
      // 3b8: isub
      // 3b9: istore 1
      // 3ba: goto 1f6
      // 3bd: ldc_w 492681444
      // 3c0: i2l
      // 3c1: ldc_w 1273889208
      // 3c4: i2l
      // 3c5: lxor
      // 3c6: l2i
      // 3c7: istore 1
      // 3c8: iload 1
      // 3c9: ldc_w -1487674582
      // 3cc: i2l
      // 3cd: ldc_w 90993830
      // 3d0: i2l
      // 3d1: lxor
      // 3d2: l2i
      // 3d3: invokestatic com/nnpg/aliceclient/access/b/hw.ax (II)I
      // 3d6: istore 1
      // 3d7: goto 1f6
      // 3da: ldc_w -1421279161
      // 3dd: i2l
      // 3de: ldc_w -1284630093
      // 3e1: i2l
      // 3e2: lxor
      // 3e3: l2i
      // 3e4: ldc2_w -65134750
      // 3e7: l2i
      // 3e8: ldc_w 537192333
      // 3eb: ixor
      // 3ec: isub
      // 3ed: ldc2_w -1198607711
      // 3f0: l2i
      // 3f1: ldc_w -894899412
      // 3f4: ixor
      // 3f5: invokestatic java/lang/Math.max (II)I
      // 3f8: ldc_w 53572486
      // 3fb: i2l
      // 3fc: ldc_w 53572480
      // 3ff: i2l
      // 400: lxor
      // 401: l2i
      // 402: idiv
      // 403: ldc_w 1718322947
      // 406: i2l
      // 407: ldc_w -647158468
      // 40a: i2l
      // 40b: lxor
      // 40c: l2i
      // 40d: ixor
      // 40e: istore 1
      // 40f: goto 27c
      // 412: ldc_w -1550183467
      // 415: i2l
      // 416: ldc_w -1145239007
      // 419: i2l
      // 41a: lxor
      // 41b: l2i
      // 41c: ldc_w -1072672254
      // 41f: i2l
      // 420: ldc_w 470461165
      // 423: i2l
      // 424: lxor
      // 425: l2i
      // 426: isub
      // 427: ldc2_w -130383687
      // 42a: l2i
      // 42b: ldc_w -1977820876
      // 42e: ixor
      // 42f: invokestatic java/lang/Math.max (II)I
      // 432: ldc2_w -325093818
      // 435: l2i
      // 436: ldc_w -325093824
      // 439: ixor
      // 43a: idiv
      // 43b: ldc_w -1403175070
      // 43e: i2l
      // 43f: ldc_w 324771165
      // 442: i2l
      // 443: lxor
      // 444: l2i
      // 445: ixor
      // 446: istore 1
      // 447: goto 27c
      // 44a: ldc_w -84422018
      // 44d: i2l
      // 44e: ldc_w -489632886
      // 451: i2l
      // 452: lxor
      // 453: l2i
      // 454: istore 1
      // 455: iload 1
      // 456: ldc_w -1266872750
      // 459: i2l
      // 45a: ldc_w 2048158105
      // 45d: i2l
      // 45e: lxor
      // 45f: l2i
      // 460: invokestatic com/nnpg/aliceclient/access/b/hw.ay (II)I
      // 463: istore 1
      // 464: goto 27c
      // 467: ldc_w -1414882612
      // 46a: i2l
      // 46b: ldc_w -1282571464
      // 46e: i2l
      // 46f: lxor
      // 470: l2i
      // 471: istore 1
      // 472: iload 1
      // 473: ldc_w -106844914
      // 476: invokestatic com/nnpg/aliceclient/access/b/hw.az (II)I
      // 479: istore 1
      // 47a: goto 27c
      // 47d: ldc_w -501074354
      // 480: i2l
      // 481: ldc_w 1261112505
      // 484: i2l
      // 485: lxor
      // 486: l2i
      // 487: istore 1
      // 488: iload 1
      // 489: ldc2_w 1389649759
      // 48c: l2i
      // 48d: ldc_w -1075052508
      // 490: ixor
      // 491: invokestatic com/nnpg/aliceclient/access/b/hw.aA (II)I
      // 494: istore 1
      // 495: goto 1f6
      // 498: ldc2_w 293783119
      // 49b: l2i
      // 49c: ldc_w 31820159
      // 49f: ixor
      // 4a0: istore 1
      // 4a1: iload 1
      // 4a2: ldc2_w -1935023569
      // 4a5: l2i
      // 4a6: ldc_w -571377159
      // 4a9: ixor
      // 4aa: invokestatic com/nnpg/aliceclient/access/b/hw.aB (II)I
      // 4ad: istore 1
      // 4ae: goto 1f6
      // 4b1: ldc_w 1551203778
      // 4b4: i2l
      // 4b5: ldc_w 1196022828
      // 4b8: i2l
      // 4b9: lxor
      // 4ba: l2i
      // 4bb: ldc_w 615294347
      // 4be: i2l
      // 4bf: ldc_w -709191616
      // 4c2: i2l
      // 4c3: lxor
      // 4c4: l2i
      // 4c5: ixor
      // 4c6: ldc_w 1550812154
      // 4c9: i2l
      // 4ca: ldc_w 1550812152
      // 4cd: i2l
      // 4ce: lxor
      // 4cf: l2i
      // 4d0: idiv
      // 4d1: ldc2_w 1773469684
      // 4d4: l2i
      // 4d5: ldc_w 1773469682
      // 4d8: ixor
      // 4d9: idiv
      // 4da: ldc2_w -536108991
      // 4dd: l2i
      // 4de: ldc_w 1492656653
      // 4e1: ixor
      // 4e2: invokestatic java/lang/Math.max (II)I
      // 4e5: ldc_w 1144602658
      // 4e8: i2l
      // 4e9: ldc_w 1511769054
      // 4ec: i2l
      // 4ed: lxor
      // 4ee: l2i
      // 4ef: iadd
      // 4f0: istore 1
      // 4f1: goto 1f6
      // 4f4: ldc_w -20351390
      // 4f7: i2l
      // 4f8: ldc_w -436873332
      // 4fb: i2l
      // 4fc: lxor
      // 4fd: l2i
      // 4fe: istore 1
      // 4ff: iload 1
      // 500: ldc2_w -352342678
      // 503: l2i
      // 504: ldc_w -1078921744
      // 507: ixor
      // 508: invokestatic com/nnpg/aliceclient/access/b/hw.aC (II)I
      // 50b: istore 1
      // 50c: goto 1f6
      // 50f: ldc_w 1051703492
      // 512: i2l
      // 513: ldc_w 672047097
      // 516: i2l
      // 517: lxor
      // 518: l2i
      // 519: ldc_w -1947346388
      // 51c: i2l
      // 51d: ldc_w -449955367
      // 520: i2l
      // 521: lxor
      // 522: l2i
      // 523: imul
      // 524: ldc2_w 456072602
      // 527: l2i
      // 528: ldc_w -1878723273
      // 52b: ixor
      // 52c: isub
      // 52d: istore 1
      // 52e: goto 1f6
      // 531: ldc_w 479432699
      // 534: i2l
      // 535: ldc_w 171092166
      // 538: i2l
      // 539: lxor
      // 53a: l2i
      // 53b: istore 1
      // 53c: iload 1
      // 53d: ldc2_w -981835849
      // 540: l2i
      // 541: ldc_w 1195204883
      // 544: ixor
      // 545: invokestatic com/nnpg/aliceclient/access/b/hw.aD (II)I
      // 548: istore 1
      // 549: goto 1f6
      // 54c: ldc_w 456958446
      // 54f: istore 1
      // 550: iload 1
      // 551: ldc_w -2005596570
      // 554: i2l
      // 555: ldc_w -1483849997
      // 558: i2l
      // 559: lxor
      // 55a: l2i
      // 55b: invokestatic com/nnpg/aliceclient/access/b/hw.aE (II)I
      // 55e: istore 1
      // 55f: goto 1f6
      // 562: ldc2_w -831897312
      // 565: l2i
      // 566: ldc_w -657758691
      // 569: ixor
      // 56a: istore 1
      // 56b: iload 1
      // 56c: ldc_w -1331104775
      // 56f: invokestatic com/nnpg/aliceclient/access/b/hw.aF (II)I
      // 572: istore 1
      // 573: goto 1f6
      // 576: ldc_w -1816502682
      // 579: i2l
      // 57a: ldc_w 984835217
      // 57d: i2l
      // 57e: lxor
      // 57f: l2i
      // 580: istore 1
      // 581: iload 1
      // 582: ldc_w -1963124008
      // 585: i2l
      // 586: ldc_w -428469406
      // 589: i2l
      // 58a: lxor
      // 58b: l2i
      // 58c: invokestatic com/nnpg/aliceclient/access/b/hw.aG (II)I
      // 58f: istore 1
      // 590: goto 1f6
      // 593: ldc_w 164525202
      // 596: i2l
      // 597: ldc_w -1491122795
      // 59a: i2l
      // 59b: lxor
      // 59c: l2i
      // 59d: istore 1
      // 59e: iload 1
      // 59f: ldc2_w 399403837
      // 5a2: l2i
      // 5a3: ldc_w 496983981
      // 5a6: ixor
      // 5a7: invokestatic com/nnpg/aliceclient/access/b/hw.aH (II)I
      // 5aa: istore 1
      // 5ab: goto 1f6
      // 5ae: ldc_w -876628282
      // 5b1: i2l
      // 5b2: ldc_w -650334449
      // 5b5: i2l
      // 5b6: lxor
      // 5b7: l2i
      // 5b8: ldc_w -531253794
      // 5bb: i2l
      // 5bc: ldc_w -1805234821
      // 5bf: i2l
      // 5c0: lxor
      // 5c1: l2i
      // 5c2: ixor
      // 5c3: ldc2_w 1904566889
      // 5c6: l2i
      // 5c7: ldc_w -2090920591
      // 5ca: ixor
      // 5cb: invokestatic java/lang/Math.max (II)I
      // 5ce: ldc2_w -474374045
      // 5d1: l2i
      // 5d2: ldc_w -1445362215
      // 5d5: ixor
      // 5d6: isub
      // 5d7: istore 1
      // 5d8: goto 1f6
      // 5db: ldc2_w 1714819889
      // 5de: l2i
      // 5df: ldc_w 1434557152
      // 5e2: ixor
      // 5e3: ldc2_w -859687856
      // 5e6: l2i
      // 5e7: ldc_w 1231923551
      // 5ea: ixor
      // 5eb: imul
      // 5ec: ldc_w -1569668023
      // 5ef: i2l
      // 5f0: ldc_w -408666059
      // 5f3: i2l
      // 5f4: lxor
      // 5f5: l2i
      // 5f6: isub
      // 5f7: istore 1
      // 5f8: goto 1f6
      // 5fb: ldc_w 641475290
      // 5fe: i2l
      // 5ff: ldc_w -1892345811
      // 602: i2l
      // 603: lxor
      // 604: l2i
      // 605: istore 1
      // 606: iload 1
      // 607: ldc_w 376647991
      // 60a: i2l
      // 60b: ldc_w 1736201460
      // 60e: i2l
      // 60f: lxor
      // 610: l2i
      // 611: invokestatic com/nnpg/aliceclient/access/b/hw.aI (II)I
      // 614: istore 1
      // 615: goto 1f6
      // 618: ldc_w 775547542
      // 61b: i2l
      // 61c: ldc_w 1089853783
      // 61f: i2l
      // 620: lxor
      // 621: l2i
      // 622: istore 1
      // 623: iload 1
      // 624: ldc2_w 1859837101
      // 627: l2i
      // 628: ldc_w -1530157372
      // 62b: ixor
      // 62c: invokestatic com/nnpg/aliceclient/access/b/hw.aJ (II)I
      // 62f: istore 1
      // 630: goto 1f6
      // 633: ldc_w 2116574757
      // 636: i2l
      // 637: ldc_w 713901893
      // 63a: i2l
      // 63b: lxor
      // 63c: l2i
      // 63d: istore 1
      // 63e: iload 1
      // 63f: ldc_w 1059376558
      // 642: invokestatic com/nnpg/aliceclient/access/b/hw.aK (II)I
      // 645: istore 1
      // 646: goto 1f6
      // 649: ldc2_w -645902377
      // 64c: l2i
      // 64d: ldc_w -14058429
      // 650: ixor
      // 651: istore 1
      // 652: iload 1
      // 653: ldc2_w 1909848096
      // 656: l2i
      // 657: ldc_w 412246902
      // 65a: ixor
      // 65b: invokestatic com/nnpg/aliceclient/access/b/hw.aL (II)I
      // 65e: istore 1
      // 65f: goto 1f6
      // 662: ldc2_w -1797166904
      // 665: l2i
      // 666: ldc_w -961492673
      // 669: ixor
      // 66a: istore 1
      // 66b: iload 1
      // 66c: ldc2_w -13988590
      // 66f: l2i
      // 670: ldc_w -111354303
      // 673: ixor
      // 674: invokestatic com/nnpg/aliceclient/access/b/hw.aM (II)I
      // 677: istore 1
      // 678: goto 1f6
      // 67b: ldc_w -1904194163
      // 67e: i2l
      // 67f: ldc_w 223158159
      // 682: i2l
      // 683: lxor
      // 684: l2i
      // 685: ldc2_w -2014703833
      // 688: l2i
      // 689: ldc_w -2014703838
      // 68c: ixor
      // 68d: idiv
      // 68e: ldc_w 1997667280
      // 691: i2l
      // 692: ldc_w -534758768
      // 695: i2l
      // 696: lxor
      // 697: l2i
      // 698: iadd
      // 699: ldc_w -21568132
      // 69c: i2l
      // 69d: ldc_w 1665339245
      // 6a0: i2l
      // 6a1: lxor
      // 6a2: l2i
      // 6a3: iadd
      // 6a4: istore 1
      // 6a5: goto 1f6
      // 6a8: ldc2_w -1935384225
      // 6ab: l2i
      // 6ac: ldc_w 470854367
      // 6af: ixor
      // 6b0: ldc_w -1425390868
      // 6b3: i2l
      // 6b4: ldc_w -1425390877
      // 6b7: i2l
      // 6b8: lxor
      // 6b9: l2i
      // 6ba: idiv
      // 6bb: ldc2_w 313721142
      // 6be: l2i
      // 6bf: ldc_w 280168690
      // 6c2: ixor
      // 6c3: isub
      // 6c4: ldc_w -1960871953
      // 6c7: i2l
      // 6c8: ldc_w -432214496
      // 6cb: i2l
      // 6cc: lxor
      // 6cd: l2i
      // 6ce: ixor
      // 6cf: ldc2_w 1980692022
      // 6d2: l2i
      // 6d3: ldc_w 1308072831
      // 6d6: ixor
      // 6d7: imul
      // 6d8: ldc_w 1442928710
      // 6db: i2l
      // 6dc: ldc_w -706295382
      // 6df: i2l
      // 6e0: lxor
      // 6e1: l2i
      // 6e2: isub
      // 6e3: istore 1
      // 6e4: goto 1f6
      // 6e7: ldc_w -1485394233
      // 6ea: i2l
      // 6eb: ldc_w -444689403
      // 6ee: i2l
      // 6ef: lxor
      // 6f0: l2i
      // 6f1: ldc_w 22454667
      // 6f4: imul
      // 6f5: ldc_w 1639667334
      // 6f8: i2l
      // 6f9: ldc_w -668123917
      // 6fc: i2l
      // 6fd: lxor
      // 6fe: l2i
      // 6ff: imul
      // 700: ldc2_w 1003727294
      // 703: l2i
      // 704: ldc_w -346427965
      // 707: ixor
      // 708: imul
      // 709: ldc2_w 1371062297
      // 70c: l2i
      // 70d: ldc_w -629852900
      // 710: ixor
      // 711: invokestatic java/lang/Math.max (II)I
      // 714: ldc2_w -1269414720
      // 717: l2i
      // 718: ldc_w -1836328622
      // 71b: ixor
      // 71c: iadd
      // 71d: istore 1
      // 71e: goto 1f6
      // 721: ldc2_w 776652547
      // 724: l2i
      // 725: ldc_w 1593097735
      // 728: ixor
      // 729: istore 1
      // 72a: iload 1
      // 72b: ldc_w -995744002
      // 72e: i2l
      // 72f: ldc_w -343457509
      // 732: i2l
      // 733: lxor
      // 734: l2i
      // 735: invokestatic com/nnpg/aliceclient/access/b/hw.aN (II)I
      // 738: istore 1
      // 739: goto 1f6
      // 73c: ldc2_w 996839553
      // 73f: l2i
      // 740: ldc_w 1272244613
      // 743: ixor
      // 744: istore 1
      // 745: iload 1
      // 746: ldc_w -1666780445
      // 749: i2l
      // 74a: ldc_w -2142407442
      // 74d: i2l
      // 74e: lxor
      // 74f: l2i
      // 750: invokestatic com/nnpg/aliceclient/access/b/hw.aO (II)I
      // 753: istore 1
      // 754: goto 1f6
      // 757: ldc_w 1487459827
      // 75a: i2l
      // 75b: ldc_w 672574711
      // 75e: i2l
      // 75f: lxor
      // 760: l2i
      // 761: istore 1
      // 762: iload 1
      // 763: ldc_w 897129164
      // 766: i2l
      // 767: ldc_w 1499835626
      // 76a: i2l
      // 76b: lxor
      // 76c: l2i
      // 76d: invokestatic com/nnpg/aliceclient/access/b/hw.aP (II)I
      // 770: istore 1
      // 771: goto 1f6
      // 774: ldc2_w -1210272991
      // 777: l2i
      // 778: ldc_w -949827035
      // 77b: ixor
      // 77c: istore 1
      // 77d: iload 1
      // 77e: ldc_w -1051228234
      // 781: i2l
      // 782: ldc_w -1658224424
      // 785: i2l
      // 786: lxor
      // 787: l2i
      // 788: invokestatic com/nnpg/aliceclient/access/b/hw.aQ (II)I
      // 78b: istore 1
      // 78c: goto 1f6
      // 78f: ldc_w -1467604912
      // 792: i2l
      // 793: ldc_w -667395756
      // 796: i2l
      // 797: lxor
      // 798: l2i
      // 799: ldc2_w -1590651972
      // 79c: l2i
      // 79d: ldc_w -514010852
      // 7a0: ixor
      // 7a1: iadd
      // 7a2: ldc_w 1710156408
      // 7a5: i2l
      // 7a6: ldc_w 1710156414
      // 7a9: i2l
      // 7aa: lxor
      // 7ab: l2i
      // 7ac: idiv
      // 7ad: ldc2_w 1749248548
      // 7b0: l2i
      // 7b1: ldc_w -1094135096
      // 7b4: ixor
      // 7b5: isub
      // 7b6: istore 1
      // 7b7: goto 1f6
      // 7ba: ldc2_w -45495267
      // 7bd: l2i
      // 7be: ldc_w 422307697
      // 7c1: ixor
      // 7c2: istore 1
      // 7c3: iload 1
      // 7c4: ldc_w 1979489879
      // 7c7: i2l
      // 7c8: ldc_w 865208834
      // 7cb: i2l
      // 7cc: lxor
      // 7cd: l2i
      // 7ce: invokestatic com/nnpg/aliceclient/access/b/hw.aR (II)I
      // 7d1: istore 1
      // 7d2: goto 1f6
      // 7d5: ldc_w -808401330
      // 7d8: i2l
      // 7d9: ldc_w -679380701
      // 7dc: i2l
      // 7dd: lxor
      // 7de: l2i
      // 7df: ldc2_w -1467432089
      // 7e2: l2i
      // 7e3: ldc_w -1199692725
      // 7e6: ixor
      // 7e7: ixor
      // 7e8: ldc2_w -1662792144
      // 7eb: l2i
      // 7ec: ldc_w -1081504437
      // 7ef: ixor
      // 7f0: imul
      // 7f1: ldc_w 344152067
      // 7f4: i2l
      // 7f5: ldc_w 1790544276
      // 7f8: i2l
      // 7f9: lxor
      // 7fa: l2i
      // 7fb: ixor
      // 7fc: istore 1
      // 7fd: goto 1f6
      // 800: ldc2_w -846820177
      // 803: l2i
      // 804: ldc_w 595470072
      // 807: ixor
      // 808: istore 1
      // 809: iload 1
      // 80a: ldc2_w -2135749935
      // 80d: l2i
      // 80e: ldc_w 1204615354
      // 811: ixor
      // 812: invokestatic com/nnpg/aliceclient/access/b/hw.aS (II)I
      // 815: istore 1
      // 816: goto 1f6
      // 819: ldc_w -328084543
      // 81c: i2l
      // 81d: ldc_w 446722813
      // 820: i2l
      // 821: lxor
      // 822: l2i
      // 823: istore 1
      // 824: iload 1
      // 825: ldc_w -2043437068
      // 828: i2l
      // 829: ldc_w 1044354691
      // 82c: i2l
      // 82d: lxor
      // 82e: l2i
      // 82f: invokestatic com/nnpg/aliceclient/access/b/hw.aT (II)I
      // 832: istore 1
      // 833: goto 27c
      // 836: ldc_w 1732548385
      // 839: i2l
      // 83a: ldc_w -1852492259
      // 83d: i2l
      // 83e: lxor
      // 83f: l2i
      // 840: ldc2_w -556213519
      // 843: l2i
      // 844: ldc_w -354108953
      // 847: ixor
      // 848: invokestatic java/lang/Math.max (II)I
      // 84b: ldc_w 1743506081
      // 84e: i2l
      // 84f: ldc_w 105144759
      // 852: i2l
      // 853: lxor
      // 854: l2i
      // 855: isub
      // 856: ldc_w 587746421
      // 859: i2l
      // 85a: ldc_w -92519925
      // 85d: i2l
      // 85e: lxor
      // 85f: l2i
      // 860: iadd
      // 861: istore 1
      // 862: goto 27c
      // 865: ldc2_w 1375381293
      // 868: l2i
      // 869: ldc_w -1490352623
      // 86c: ixor
      // 86d: istore 1
      // 86e: iload 1
      // 86f: ldc_w 790075309
      // 872: i2l
      // 873: ldc_w 944803860
      // 876: i2l
      // 877: lxor
      // 878: l2i
      // 879: invokestatic com/nnpg/aliceclient/access/b/hw.aU (II)I
      // 87c: istore 1
      // 87d: goto 27c
      // 880: ldc2_w 2117608673
      // 883: l2i
      // 884: ldc_w -1997961763
      // 887: ixor
      // 888: istore 1
      // 889: iload 1
      // 88a: ldc_w -1002067635
      // 88d: i2l
      // 88e: ldc_w 1177371218
      // 891: i2l
      // 892: lxor
      // 893: l2i
      // 894: invokestatic com/nnpg/aliceclient/access/b/hw.aV (II)I
      // 897: istore 1
      // 898: goto 27c
      // 89b: ldc_w -634944420
      // 89e: i2l
      // 89f: ldc_w 754328928
      // 8a2: i2l
      // 8a3: lxor
      // 8a4: l2i
      // 8a5: ldc2_w -690841358
      // 8a8: l2i
      // 8a9: ldc_w -487654428
      // 8ac: ixor
      // 8ad: invokestatic java/lang/Math.max (II)I
      // 8b0: ldc_w -986589968
      // 8b3: i2l
      // 8b4: ldc_w -1533116442
      // 8b7: i2l
      // 8b8: lxor
      // 8b9: l2i
      // 8ba: isub
      // 8bb: ldc2_w 638337030
      // 8be: l2i
      // 8bf: ldc_w -8892808
      // 8c2: ixor
      // 8c3: iadd
      // 8c4: istore 1
      // 8c5: goto 27c
      // 8c8: ldc_w -804628712
      // 8cb: i2l
      // 8cc: ldc_w 651949604
      // 8cf: i2l
      // 8d0: lxor
      // 8d1: l2i
      // 8d2: ldc2_w -1756476739
      // 8d5: l2i
      // 8d6: ldc_w -1552799317
      // 8d9: ixor
      // 8da: invokestatic java/lang/Math.max (II)I
      // 8dd: ldc_w 224292789
      // 8e0: i2l
      // 8e1: ldc_w 1827783843
      // 8e4: i2l
      // 8e5: lxor
      // 8e6: l2i
      // 8e7: isub
      // 8e8: ldc_w -601630795
      // 8eb: i2l
      // 8ec: ldc_w 89643467
      // 8ef: i2l
      // 8f0: lxor
      // 8f1: l2i
      // 8f2: iadd
      // 8f3: istore 1
      // 8f4: goto 27c
      // 8f7: ldc_w 32625212
      // 8fa: i2l
      // 8fb: ldc_w -148868352
      // 8fe: i2l
      // 8ff: lxor
      // 900: l2i
      // 901: istore 1
      // 902: iload 1
      // 903: ldc_w 2112478380
      // 906: i2l
      // 907: ldc_w -499271222
      // 90a: i2l
      // 90b: lxor
      // 90c: l2i
      // 90d: invokestatic com/nnpg/aliceclient/access/b/hw.aW (II)I
      // 910: istore 1
      // 911: goto 27c
      // 914: ldc_w -1561839521
      // 917: i2l
      // 918: ldc_w 1413060963
      // 91b: i2l
      // 91c: lxor
      // 91d: l2i
      // 91e: istore 1
      // 91f: iload 1
      // 920: ldc2_w 372911616
      // 923: l2i
      // 924: ldc_w -718434079
      // 927: ixor
      // 928: invokestatic com/nnpg/aliceclient/access/b/hw.aX (II)I
      // 92b: istore 1
      // 92c: goto 27c
      // 92f: ldc2_w -717321950
      // 932: l2i
      // 933: ldc_w 602875934
      // 936: ixor
      // 937: istore 1
      // 938: iload 1
      // 939: ldc2_w 1530347936
      // 93c: l2i
      // 93d: ldc_w 185441294
      // 940: ixor
      // 941: invokestatic com/nnpg/aliceclient/access/b/hw.aY (II)I
      // 944: istore 1
      // 945: goto 27c
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<aQ> g(lF var0) {
      int var5 = Math.max(-835891263 * 1443051723, -1705719085)
         + 1389741816
         - (-313019042);
      ArrayList var1;
      switch (var5) {
         case -1843296346:
            fH.t(
               100,
               -1,
               2,
               4,
               (boolean)(0),
               6,
               -1,
               0,
               2,
               (boolean)((int)652873779L ^ true)
            );
         case -1843296347:
         default:
            var1 = new ArrayList();
            if (var0 == null) {
               var5 = (Math.max(6000043, -1671274203) - (741184827))
                     / 13
                  + (-1819554620);
            } else {
               var5 = -1526402721;
               var5 = hw.A(var5, 2031857346);
            }
      }

      while (true) {
         switch (var5) {
            case -1876107296:
               return var1;
            case -1876107295:
            default:
               var1.add(new aQ(vF.b, f(null)));
               return var1;
            case -1876107294:
               if (var0.f() != vI.e) {
                  var5 = 423784667;
                  var5 = hw.C(var5, -407995526);
               } else {
                  var5 = 1027649546;
                  var5 = hw.B(var5, 876090094);
               }
               break;
            case -1876107293:
               aQ var10001 = new aQ;
               if (var0.f() == vI.d) {
                  var5 = 1167078561;
                  var5 = hw.D(var5, -915764388);
               } else {
                  var5 = (-1519533034 ^ 1841173810 ^ 1156343620)
                        + (-380515627)
                        + 948133776
                     ^ 118842318;
               }

               vF var10003;
               switch (var5) {
                  case -1459518709:
                     var10003 = vF.a;
                     var5 = -405848281;
                     var5 = hw.E(var5, -812375963);
                     break;
                  case -1459518708:
                     jT.q(0, 8, 100);
                  case -1459518707:
                  default:
                     var10003 = vF.c;
                     var5 = Math.max(-405848281, 1865135568)
                           * 494446703
                           * (957620367)
                        - (-402659277);
               }

               switch (var5) {
                  case 2081533340:
                     FluidWork.configure((boolean)((int)1902579873L ^ true), (boolean)((int)-767331226L ^ true), (boolean)(0));
                     eN.a();
                     return null;
                  case 2081533341:
                  default:
                     var10001./* $VF: Unable to resugar constructor */<init>(var10003, f(var0));
                     var1.add(var10001);
                     if (var0.f() == vI.d) {
                        var5 = (1874794198 + (1926706191))
                              * (599074957)
                              / 6
                           - -1803837049
                           + 941086053;
                     } else {
                        var5 = (1510426899) * (903399853) + (24099085)
                           ^ -1209476604;
                     }
                     continue;
               }
            case -1876107292:
               var1.add(new aQ(vF.a, "Check the local startup log, resolve the cause, then restart the game."));
               var5 = (1510426899) * 903399853 + (24099085) ^ -1209476604;
               break;
            case -1876107291:
               throw null;
            case -1876107290:
               String var2 = var0.c();
               String var3 = var0.d();
               String var4 = j(var0.b());

               var5 = switch (<unrepresentable>.b[var0.a().ordinal()]) {
                  case 1 -> {
                     var5 = 317420546;
                     yield hw.F(var5, 300870574);
                  }
                  case 2 -> Math.max(-660553931, 1249214711) + -2064323088;
                  case 3 -> (-1385277346) / 10 + (-676580641);
                  case 4 -> (-1993037042 + (1730275778)) / 10 - 788832257;
                  case 5 -> {
                     var5 = 1316967510;
                     yield hw.G(var5, -164761689);
                  }
                  case 6 -> {
                     var5 = -704752692;
                     yield hw.H(var5, 1343342444);
                  }
                  case 7 -> {
                     var5 = -342195454;
                     yield hw.I(var5, -1404136263);
                  }
                  case 8 -> 1370869736 - -408307783 ^ -1520011577;
                  case 9 -> 1370869736 - (-408307783) ^ -1520011577;
                  case 10 -> (1370869736) - -408307783 ^ -1520011577;
                  case 11 -> {
                     var5 = 1370869736;
                     yield hw.J(var5, 405568060);
                  }
                  case 12 -> 1370869736 - -408307783 ^ -1520011577;
                  default -> {
                     var5 = -952208223;
                     yield hw.K(var5, -1118166207);
                  }
               };

               while (true) {
                  switch (var5) {
                     case -815108387:
                        var1.add(new aQ(vF.a, "1. Open this link in a browser:"));
                        var1.add(new aQ(vF.a, "   " + var2));
                        var1.add(new aQ(vF.a, "2. Complete Link4M or use an owner-issued key on that page."));
                        var5 = -2105116405;
                        var5 = hw.M(var5, 698328247);
                        break;
                     case -815108386:
                        var1.add(new aQ(vF.a, "After activation, ALICE downloads and verifies the protected payload automatically."));
                        var5 = -952208223;
                        var5 = hw.P(var5, -2111093379);
                        break;
                     case -815108385:
                        var1.add(new aQ(vF.a, "This device: " + var3));
                        var5 = -765753666;
                        var5 = hw.O(var5, 1488627842);
                        break;
                     case -815108384:
                        if (var0.a() == ub.i) {
                           var5 = 1258240858;
                           var5 = hw.X(var5, 322584616);
                        } else {
                           var5 = -1000520070;
                           var5 = hw.W(var5, -2112840667);
                        }
                        break;
                     case -815108383:
                        var1.add(new aQ(vF.b, "The server is busy" + var4 + b[10]));
                        var1.add(new aQ(vF.a, "Use .access retry to try now."));
                        var5 = (-952208223 + 2128491884 ^ 1467938283)
                           - (1106768128);
                        break;
                     case -815108382:
                        var1.add(new aQ(vF.c, "ALICE access has ended" + var4 + "."));
                        var1.add(new aQ(vF.a, "Access is no longer available in this session. Resolve the cause shown above, then restart the game."));
                        var5 = ((-952208223) + 2128491884 ^ 1467938283)
                           - (1106768128);
                        break;
                     case -815108381:
                        if (var0.a() != ub.h) {
                           var5 = -2122669201 - -1307560817;
                        } else {
                           var5 = 1258240858;
                           var5 = hw.V(var5, 469113400);
                        }
                        break;
                     case -815108380:
                        var1.add(new aQ(vF.b, "ALICE is active but the connection is unstable" + var4 + "."));
                        var1.add(new aQ(vF.a, "ALICE is trying to restore the connection; payload status is shown separately."));
                        var5 = (-952208223 + (2128491884) ^ 1467938283)
                           - 1106768128;
                        break;
                     case -815108379:
                        throw null;
                     case -815108378:
                        if (var0.a() != ub.k) {
                           var5 = -755039057;
                           var5 = hw.T(var5, -1905128189);
                        } else {
                           var5 = -1000520070;
                           var5 = hw.S(var5, -1016108335);
                        }
                        break;
                     case -815108377:
                        var1.add(new aQ(vF.b, "ALICE is not activated on this device" + var4 + "."));
                        var1.add(new aQ(vF.a, "Use .access retry to start activation."));
                        var5 = -952208223;
                        var5 = hw.Q(var5, 912200858);
                        break;
                     case -815108376:
                        var1.add(new aQ(vF.a, "ALICE is connecting; protected payload readiness is not confirmed yet."));
                        var5 = ((-952208223) + 2128491884 ^ 1467938283)
                           - 1106768128;
                        break;
                     case -815108375:
                        var1.add(new aQ(vF.b, "ALICE lost its connection and is retrying" + var4 + "."));
                        var1.add(new aQ(vF.a, "It retries on its own; use .access retry to try now."));
                        var5 = -952208223;
                        var5 = hw.R(var5, -42972338);
                        break;
                     case -815108374:
                        if (k(var3)) {
                           var5 = 186039509;
                           var5 = hw.N(var5, -1012221542);
                        } else {
                           var5 = -765753666 * (2036554643)
                              - 1390339808
                              + (-1157006700)
                              - (-710013456);
                        }
                        break;
                     case -815108373:
                     default:
                        var1.add(new aQ(vF.a, f(var0)));
                        var5 = (-952208223 + (2128491884) ^ 1467938283)
                           - (1106768128);
                        break;
                     case -815108372:
                        if (var0.e() != null) {
                           var5 = (1628567027 ^ 1418639550 ^ 415621662) / 9
                              - 899654794;
                        } else {
                           var5 = (Math.max(1258240858, -1990402878) ^ -1498372179)
                                 * 1931606575
                              + 2091673495;
                        }
                        break;
                     case -815108371:
                        var1.add(new aQ(vF.c, "The activation link is not available yet. Wait for the link or check .access for status."));
                        var5 = Math.max(-2105116405, -1009326868) / (15)
                           ^ -662883426
                           ^ -320200957;
                        break;
                     case -815108370:
                        var1.add(new aQ(vF.b, "ALICE needs activation on this device."));
                        if (k(var2)) {
                           var5 = -1252406821;
                           var5 = hw.L(var5, 1829312539);
                        } else {
                           var5 = Math.max((-2136361091) + -705448523 + (791768184), 660242826)
                              + (-1475351197);
                        }
                        break;
                     case -815108369:
                        return var1;
                     case -815108368:
                        h(var1, var0.e());
                        var5 = Math.max(-1000520070 * (701654179), -504356687)
                           + 730195740
                           + -1040947422;
                        break;
                     case -815108367:
                        if (var0.e().b() == bI.g) {
                           var5 = 1447072872 / 6 ^ -1056278945;
                        } else {
                           var5 = 1258240858;
                           var5 = hw.U(var5, 655226678);
                        }
                  }
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void h(List<aQ> var0, np var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/nnpg/aliceclient/access/b/bI; with value 6
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.toJava(SwitchHeadExprent.java:92)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:130)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.DoStatement.toJava(DoStatement.java:104)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: ldc2_w -1631007931
      // 003: l2i
      // 004: ldc_w 1593445469
      // 007: ixor
      // 008: ldc_w -1604238110
      // 00b: i2l
      // 00c: ldc_w 389309527
      // 00f: i2l
      // 010: lxor
      // 011: l2i
      // 012: invokestatic java/lang/Math.max (II)I
      // 015: ldc_w -958031942
      // 018: i2l
      // 019: ldc_w 1355054923
      // 01c: i2l
      // 01d: lxor
      // 01e: l2i
      // 01f: isub
      // 020: istore 4
      // 022: goto 1f8
      // 025: aload 1
      // 026: ifnull 3c9
      // 029: goto 3ee
      // 02c: aload 1
      // 02d: invokevirtual com/nnpg/aliceclient/access/b/np.b ()Lcom/nnpg/aliceclient/access/b/bI;
      // 030: getstatic com/nnpg/aliceclient/access/b/bI.a Lcom/nnpg/aliceclient/access/b/bI;
      // 033: if_acmpne 40c
      // 036: goto 42c
      // 039: return
      // 03a: getstatic com/nnpg/aliceclient/access/b/vX.a [I
      // 03d: aload 1
      // 03e: invokevirtual com/nnpg/aliceclient/access/b/np.b ()Lcom/nnpg/aliceclient/access/b/bI;
      // 041: invokevirtual com/nnpg/aliceclient/access/b/bI.ordinal ()I
      // 044: iaload
      // 045: tableswitch 1456 1 10 1022 1057 1087 1135 1172 1202 1268 1300 1342 1412
      // 07c: new java/lang/MatchException
      // 07f: dup
      // 080: aconst_null
      // 081: aconst_null
      // 082: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 085: athrow
      // 086: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 089: bipush 45
      // 08b: aaload
      // 08c: goto 61e
      // 08f: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 092: bipush 37
      // 094: aaload
      // 095: goto 648
      // 098: new java/lang/StringBuilder
      // 09b: dup
      // 09c: invokespecial java/lang/StringBuilder.<init> ()V
      // 09f: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0a2: bipush 30
      // 0a4: aaload
      // 0a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a8: aload 1
      // 0a9: invokevirtual com/nnpg/aliceclient/access/b/np.c ()J
      // 0ac: invokestatic com/nnpg/aliceclient/access/b/rg.i (J)Ljava/lang/String;
      // 0af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b2: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0b5: bipush 47
      // 0b7: aaload
      // 0b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bb: aload 1
      // 0bc: invokevirtual com/nnpg/aliceclient/access/b/np.d ()J
      // 0bf: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0c2: bipush 38
      // 0c4: aaload
      // 0c5: bipush 32
      // 0c7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ca: ldc2_w 1339168992188623047
      // 0cd: lxor
      // 0ce: lcmp
      // 0cf: iflt 676
      // 0d2: goto 692
      // 0d5: new java/lang/StringBuilder
      // 0d8: dup
      // 0d9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0dc: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0df: bipush 44
      // 0e1: aaload
      // 0e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e5: aload 1
      // 0e6: invokevirtual com/nnpg/aliceclient/access/b/np.d ()J
      // 0e9: invokestatic com/nnpg/aliceclient/access/b/rg.i (J)Ljava/lang/String;
      // 0ec: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ef: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 0f2: bipush 48
      // 0f4: aaload
      // 0f5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0fb: goto 6b7
      // 0fe: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 101: bipush 34
      // 103: aaload
      // 104: goto 6d5
      // 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 10d: goto 717
      // 110: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 113: bipush 33
      // 115: aaload
      // 116: goto 745
      // 119: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 11c: bipush 39
      // 11e: aaload
      // 11f: goto 76a
      // 122: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 125: bipush 32
      // 127: aaload
      // 128: goto 796
      // 12b: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 12e: bipush 52
      // 130: aaload
      // 131: goto 7bb
      // 134: new java/lang/StringBuilder
      // 137: dup
      // 138: invokespecial java/lang/StringBuilder.<init> ()V
      // 13b: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 13e: bipush 49
      // 140: aaload
      // 141: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 144: aload 1
      // 145: invokevirtual com/nnpg/aliceclient/access/b/np.e ()Ljava/lang/String;
      // 148: invokestatic com/nnpg/aliceclient/access/b/rg.j (Ljava/lang/String;)Ljava/lang/String;
      // 14b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14e: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 151: bipush 41
      // 153: aaload
      // 154: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 157: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 15a: goto 7e7
      // 15d: new java/lang/StringBuilder
      // 160: dup
      // 161: invokespecial java/lang/StringBuilder.<init> ()V
      // 164: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 167: bipush 42
      // 169: aaload
      // 16a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16d: aload 1
      // 16e: invokevirtual com/nnpg/aliceclient/access/b/np.e ()Ljava/lang/String;
      // 171: invokestatic com/nnpg/aliceclient/access/b/rg.j (Ljava/lang/String;)Ljava/lang/String;
      // 174: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 177: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 17a: bipush 16
      // 17c: aaload
      // 17d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 180: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 183: goto 807
      // 186: new java/lang/StringBuilder
      // 189: dup
      // 18a: invokespecial java/lang/StringBuilder.<init> ()V
      // 18d: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 190: bipush 36
      // 192: aaload
      // 193: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 196: aload 1
      // 197: invokevirtual com/nnpg/aliceclient/access/b/np.e ()Ljava/lang/String;
      // 19a: invokestatic com/nnpg/aliceclient/access/b/rg.j (Ljava/lang/String;)Ljava/lang/String;
      // 19d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a0: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 1a3: bipush 31
      // 1a5: aaload
      // 1a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1ac: goto 835
      // 1af: astore 2
      // 1b0: getstatic com/nnpg/aliceclient/access/b/vX.a [I
      // 1b3: aload 1
      // 1b4: invokevirtual com/nnpg/aliceclient/access/b/np.b ()Lcom/nnpg/aliceclient/access/b/bI;
      // 1b7: invokevirtual com/nnpg/aliceclient/access/b/bI.ordinal ()I
      // 1ba: iaload
      // 1bb: tableswitch 1809 1 3 1702 1730 1776
      // 1d4: getstatic com/nnpg/aliceclient/access/b/vF.c Lcom/nnpg/aliceclient/access/b/vF;
      // 1d7: goto 908
      // 1da: getstatic com/nnpg/aliceclient/access/b/vF.b Lcom/nnpg/aliceclient/access/b/vF;
      // 1dd: goto 924
      // 1e0: getstatic com/nnpg/aliceclient/access/b/vF.a Lcom/nnpg/aliceclient/access/b/vF;
      // 1e3: goto 964
      // 1e6: astore 3
      // 1e7: aload 0
      // 1e8: new com/nnpg/aliceclient/access/b/aQ
      // 1eb: dup
      // 1ec: aload 3
      // 1ed: aload 2
      // 1ee: invokespecial com/nnpg/aliceclient/access/b/aQ.<init> (Lcom/nnpg/aliceclient/access/b/vF;Ljava/lang/String;)V
      // 1f1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f6: pop
      // 1f7: return
      // 1f8: iload 4
      // 1fa: tableswitch -469 705748519 705748534 -469 -234 -382 -116 -198 -372 -448 -225 -207 210 -449 -216 -462 -354 -157 -363
      // 248: iload 4
      // 24a: tableswitch -373 281117046 281117048 -373 133 -332
      // 264: iload 4
      // 266: tableswitch -351 685473375 685473376 109 -351
      // 27c: iload 4
      // 27e: tableswitch -207 -537442556 -537442555 186 -207
      // 294: iload 4
      // 296: tableswitch -194 -1099600828 -1099600825 -194 166 -188 -182
      // 2b4: iload 4
      // 2b6: tableswitch -208 931941689 931941690 197 -208
      // 2cc: nop
      // 2cd: aconst_null
      // 2ce: athrow
      // 2cf: nop
      // 2d0: pop
      // 2d1: aconst_null
      // 2d2: athrow
      // 2d3: nop
      // 2d4: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 2d7: bipush 46
      // 2d9: aaload
      // 2da: bipush 32
      // 2dc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2df: ldc2_w 7348530267958864314
      // 2e2: lxor
      // 2e3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2e6: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 2e9: bipush 43
      // 2eb: aaload
      // 2ec: bipush 32
      // 2ee: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2f1: ldc2_w -9159098906768599994
      // 2f4: lxor
      // 2f5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f8: invokestatic com/nnpg/aliceclient/access/b/aG.d (DD)Ljava/lang/Double;
      // 2fb: pop
      // 2fc: ldc2_w -2055462160
      // 2ff: l2i
      // 300: ldc_w -2055462160
      // 303: ixor
      // 304: ldc_w 1499068444
      // 307: i2l
      // 308: ldc_w 1499068438
      // 30b: i2l
      // 30c: lxor
      // 30d: l2i
      // 30e: ldc_w 2139742229
      // 311: i2l
      // 312: ldc_w -2139742230
      // 315: i2l
      // 316: lxor
      // 317: l2i
      // 318: invokestatic com/nnpg/aliceclient/access/b/pG.T (ZII)Z
      // 31b: pop
      // 31c: ldc2_w -643332349
      // 31f: l2i
      // 320: ldc_w 1066160860
      // 323: ixor
      // 324: istore 4
      // 326: iload 4
      // 328: ldc2_w 1848823656
      // 32b: l2i
      // 32c: ldc_w -923698930
      // 32f: ixor
      // 330: invokestatic com/nnpg/aliceclient/access/b/hw.a (II)I
      // 333: istore 4
      // 335: goto 264
      // 338: nop
      // 339: pop
      // 33a: aconst_null
      // 33b: athrow
      // 33c: ldc_w -1561734108
      // 33f: i2l
      // 340: ldc_w -1561733852
      // 343: i2l
      // 344: lxor
      // 345: l2i
      // 346: ldc2_w 958071798
      // 349: l2i
      // 34a: ldc_w 958071804
      // 34d: ixor
      // 34e: ldc2_w 1794664938
      // 351: l2i
      // 352: ldc_w 1794664936
      // 355: ixor
      // 356: invokestatic com/nnpg/aliceclient/access/b/fH.m (III)J
      // 359: pop2
      // 35a: ldc_w 2071050556
      // 35d: i2l
      // 35e: ldc_w 2071050556
      // 361: i2l
      // 362: lxor
      // 363: l2i
      // 364: ldc_w -1784996473
      // 367: i2l
      // 368: ldc_w -1784996475
      // 36b: i2l
      // 36c: lxor
      // 36d: l2i
      // 36e: ldc2_w 756471240
      // 371: l2i
      // 372: ldc_w -756471242
      // 375: ixor
      // 376: invokestatic com/nnpg/aliceclient/access/b/ul.e (III)[J
      // 379: pop
      // 37a: return
      // 37b: pop
      // 37c: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 37f: bipush 50
      // 381: aaload
      // 382: bipush 32
      // 384: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 387: ldc2_w 667970031893232165
      // 38a: lxor
      // 38b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 38e: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 391: bipush 51
      // 393: aaload
      // 394: bipush 32
      // 396: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 399: ldc2_w 3359127822816371947
      // 39c: lxor
      // 39d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3a0: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 3a3: bipush 40
      // 3a5: aaload
      // 3a6: bipush 32
      // 3a8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3ab: ldc2_w 6872690471892137993
      // 3ae: lxor
      // 3af: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3b2: getstatic com/nnpg/aliceclient/access/b/rg.b [Ljava/lang/String;
      // 3b5: bipush 35
      // 3b7: aaload
      // 3b8: bipush 32
      // 3ba: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3bd: ldc2_w -3870137182795505924
      // 3c0: lxor
      // 3c1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3c4: invokestatic com/nnpg/aliceclient/access/b/dz.i (DDDD)J
      // 3c7: pop2
      // 3c8: return
      // 3c9: ldc_w -535937158
      // 3cc: ldc2_w -208680101
      // 3cf: l2i
      // 3d0: ldc_w 587704144
      // 3d3: ixor
      // 3d4: iadd
      // 3d5: ldc_w -2058153263
      // 3d8: i2l
      // 3d9: ldc_w 157453206
      // 3dc: i2l
      // 3dd: lxor
      // 3de: l2i
      // 3df: iadd
      // 3e0: ldc2_w 2075230743
      // 3e3: l2i
      // 3e4: ldc_w -1762059406
      // 3e7: ixor
      // 3e8: iadd
      // 3e9: istore 4
      // 3eb: goto 1f8
      // 3ee: ldc2_w 145572873
      // 3f1: l2i
      // 3f2: ldc_w 1315508026
      // 3f5: ixor
      // 3f6: istore 4
      // 3f8: iload 4
      // 3fa: ldc_w 2032454668
      // 3fd: i2l
      // 3fe: ldc_w -1355794707
      // 401: i2l
      // 402: lxor
      // 403: l2i
      // 404: invokestatic com/nnpg/aliceclient/access/b/hw.b (II)I
      // 407: istore 4
      // 409: goto 1f8
      // 40c: ldc_w 7075950
      // 40f: i2l
      // 410: ldc_w 495486090
      // 413: i2l
      // 414: lxor
      // 415: l2i
      // 416: istore 4
      // 418: iload 4
      // 41a: ldc_w 900089659
      // 41d: i2l
      // 41e: ldc_w -1517395269
      // 421: i2l
      // 422: lxor
      // 423: l2i
      // 424: invokestatic com/nnpg/aliceclient/access/b/hw.c (II)I
      // 427: istore 4
      // 429: goto 1f8
      // 42c: ldc_w -535937158
      // 42f: istore 4
      // 431: iload 4
      // 433: ldc2_w -483810707
      // 436: l2i
      // 437: ldc_w -1386708318
      // 43a: ixor
      // 43b: invokestatic com/nnpg/aliceclient/access/b/hw.d (II)I
      // 43e: istore 4
      // 440: goto 1f8
      // 443: ldc_w 1805434410
      // 446: i2l
      // 447: ldc_w 163899263
      // 44a: i2l
      // 44b: lxor
      // 44c: l2i
      // 44d: ldc_w 218204635
      // 450: i2l
      // 451: ldc_w 1764127712
      // 454: i2l
      // 455: lxor
      // 456: l2i
      // 457: ixor
      // 458: ldc2_w 124793766
      // 45b: l2i
      // 45c: ldc_w -618727707
      // 45f: ixor
      // 460: isub
      // 461: istore 4
      // 463: goto 1f8
      // 466: ldc_w -1444845336
      // 469: i2l
      // 46a: ldc_w 573198118
      // 46d: i2l
      // 46e: lxor
      // 46f: l2i
      // 470: istore 4
      // 472: iload 4
      // 474: ldc2_w -1390546173
      // 477: l2i
      // 478: ldc_w -1216851772
      // 47b: ixor
      // 47c: invokestatic com/nnpg/aliceclient/access/b/hw.e (II)I
      // 47f: istore 4
      // 481: goto 1f8
      // 484: ldc_w -1665454898
      // 487: i2l
      // 488: ldc_w -469093399
      // 48b: i2l
      // 48c: lxor
      // 48d: l2i
      // 48e: ldc_w 998063560
      // 491: i2l
      // 492: ldc_w 1668975797
      // 495: i2l
      // 496: lxor
      // 497: l2i
      // 498: ixor
      // 499: ldc_w 617346619
      // 49c: i2l
      // 49d: ldc_w -291345136
      // 4a0: i2l
      // 4a1: lxor
      // 4a2: l2i
      // 4a3: iadd
      // 4a4: ldc_w 2094594312
      // 4a7: i2l
      // 4a8: ldc_w -1109945773
      // 4ab: i2l
      // 4ac: lxor
      // 4ad: l2i
      // 4ae: isub
      // 4af: istore 4
      // 4b1: goto 1f8
      // 4b4: ldc2_w -1342844583
      // 4b7: l2i
      // 4b8: ldc_w -1830851222
      // 4bb: ixor
      // 4bc: ldc_w 364833677
      // 4bf: i2l
      // 4c0: ldc_w 72427316
      // 4c3: i2l
      // 4c4: lxor
      // 4c5: l2i
      // 4c6: imul
      // 4c7: ldc2_w -1830843339
      // 4ca: l2i
      // 4cb: ldc_w -1830843336
      // 4ce: ixor
      // 4cf: idiv
      // 4d0: ldc_w -591576525
      // 4d3: isub
      // 4d4: istore 4
      // 4d6: goto 1f8
      // 4d9: ldc2_w 1243263876
      // 4dc: l2i
      // 4dd: ldc_w -1369949955
      // 4e0: ixor
      // 4e1: istore 4
      // 4e3: iload 4
      // 4e5: ldc_w 1729692128
      // 4e8: i2l
      // 4e9: ldc_w 283890395
      // 4ec: i2l
      // 4ed: lxor
      // 4ee: l2i
      // 4ef: invokestatic com/nnpg/aliceclient/access/b/hw.f (II)I
      // 4f2: istore 4
      // 4f4: goto 1f8
      // 4f7: ldc_w 1068154456
      // 4fa: i2l
      // 4fb: ldc_w -1490376941
      // 4fe: i2l
      // 4ff: lxor
      // 500: l2i
      // 501: ldc_w -2094281812
      // 504: i2l
      // 505: ldc_w -1928879049
      // 508: i2l
      // 509: lxor
      // 50a: l2i
      // 50b: invokestatic java/lang/Math.max (II)I
      // 50e: ldc_w -870374765
      // 511: i2l
      // 512: ldc_w 1663056257
      // 515: i2l
      // 516: lxor
      // 517: l2i
      // 518: ixor
      // 519: ldc2_w 928383729
      // 51c: l2i
      // 51d: ldc_w -1322227934
      // 520: ixor
      // 521: ixor
      // 522: ldc2_w 27766759
      // 525: l2i
      // 526: ldc_w 38714248
      // 529: ixor
      // 52a: imul
      // 52b: ldc2_w -342999603
      // 52e: l2i
      // 52f: ldc_w -75010589
      // 532: ixor
      // 533: iadd
      // 534: istore 4
      // 536: goto 1f8
      // 539: ldc_w 288874353
      // 53c: i2l
      // 53d: ldc_w -1102822633
      // 540: i2l
      // 541: lxor
      // 542: l2i
      // 543: istore 4
      // 545: iload 4
      // 547: ldc_w 1363500763
      // 54a: i2l
      // 54b: ldc_w 1622627484
      // 54e: i2l
      // 54f: lxor
      // 550: l2i
      // 551: invokestatic com/nnpg/aliceclient/access/b/hw.g (II)I
      // 554: istore 4
      // 556: goto 1f8
      // 559: ldc2_w -336712701
      // 55c: l2i
      // 55d: ldc_w -39615670
      // 560: ixor
      // 561: ldc_w -1030273451
      // 564: i2l
      // 565: ldc_w -1068784756
      // 568: i2l
      // 569: lxor
      // 56a: l2i
      // 56b: isub
      // 56c: ldc2_w -1724199730
      // 56f: l2i
      // 570: ldc_w 1046369503
      // 573: ixor
      // 574: imul
      // 575: ldc2_w 158192719
      // 578: l2i
      // 579: ldc_w -559229427
      // 57c: ixor
      // 57d: isub
      // 57e: istore 4
      // 580: goto 1f8
      // 583: ldc_w 1275631418
      // 586: i2l
      // 587: ldc_w -73381029
      // 58a: i2l
      // 58b: lxor
      // 58c: l2i
      // 58d: ldc_w 76846524
      // 590: i2l
      // 591: ldc_w -746258379
      // 594: i2l
      // 595: lxor
      // 596: l2i
      // 597: ixor
      // 598: ldc_w 600598395
      // 59b: i2l
      // 59c: ldc_w 1506390504
      // 59f: i2l
      // 5a0: lxor
      // 5a1: l2i
      // 5a2: ixor
      // 5a3: ldc_w 1497673138
      // 5a6: i2l
      // 5a7: ldc_w 396680401
      // 5aa: i2l
      // 5ab: lxor
      // 5ac: l2i
      // 5ad: invokestatic java/lang/Math.max (II)I
      // 5b0: ldc_w 1346873382
      // 5b3: i2l
      // 5b4: ldc_w 1098682699
      // 5b7: i2l
      // 5b8: lxor
      // 5b9: l2i
      // 5ba: imul
      // 5bb: ldc2_w -784179820
      // 5be: l2i
      // 5bf: ldc_w -926077343
      // 5c2: ixor
      // 5c3: isub
      // 5c4: istore 4
      // 5c6: goto 1f8
      // 5c9: ldc2_w -1199927290
      // 5cc: l2i
      // 5cd: ldc_w -1803300864
      // 5d0: ixor
      // 5d1: ldc2_w 290906242
      // 5d4: l2i
      // 5d5: ldc_w -823638549
      // 5d8: ixor
      // 5d9: imul
      // 5da: ldc_w -1378593251
      // 5dd: i2l
      // 5de: ldc_w -2075329462
      // 5e1: i2l
      // 5e2: lxor
      // 5e3: l2i
      // 5e4: imul
      // 5e5: ldc_w -1222726475
      // 5e8: i2l
      // 5e9: ldc_w -892545376
      // 5ec: i2l
      // 5ed: lxor
      // 5ee: l2i
      // 5ef: iadd
      // 5f0: istore 4
      // 5f2: goto 1f8
      // 5f5: ldc_w 377487694
      // 5f8: i2l
      // 5f9: ldc_w -525867400
      // 5fc: i2l
      // 5fd: lxor
      // 5fe: l2i
      // 5ff: ldc_w -1694583512
      // 602: i2l
      // 603: ldc_w 125666118
      // 606: i2l
      // 607: lxor
      // 608: l2i
      // 609: ixor
      // 60a: ldc_w -2060167598
      // 60d: i2l
      // 60e: ldc_w -1964169600
      // 611: i2l
      // 612: lxor
      // 613: l2i
      // 614: isub
      // 615: ldc_w 1910226607
      // 618: ixor
      // 619: istore 4
      // 61b: goto 1f8
      // 61e: ldc2_w 1693448135
      // 621: l2i
      // 622: ldc_w 204704306
      // 625: ixor
      // 626: ldc2_w 758403375
      // 629: l2i
      // 62a: ldc_w 1670630254
      // 62d: ixor
      // 62e: isub
      // 62f: ldc2_w -267583891
      // 632: l2i
      // 633: ldc_w -1000488578
      // 636: ixor
      // 637: ixor
      // 638: ldc_w 803772150
      // 63b: i2l
      // 63c: ldc_w -1636172632
      // 63f: i2l
      // 640: lxor
      // 641: l2i
      // 642: iadd
      // 643: istore 4
      // 645: goto 27c
      // 648: ldc_w 1549680660
      // 64b: i2l
      // 64c: ldc_w 880950753
      // 64f: i2l
      // 650: lxor
      // 651: l2i
      // 652: ldc_w 233914279
      // 655: i2l
      // 656: ldc_w 1129752038
      // 659: i2l
      // 65a: lxor
      // 65b: l2i
      // 65c: isub
      // 65d: ldc_w 1115840036
      // 660: i2l
      // 661: ldc_w 1993564471
      // 664: i2l
      // 665: lxor
      // 666: l2i
      // 667: ixor
      // 668: ldc2_w -1084800360
      // 66b: l2i
      // 66c: ldc_w 247867590
      // 66f: ixor
      // 670: iadd
      // 671: istore 4
      // 673: goto 27c
      // 676: ldc2_w -2134963225
      // 679: l2i
      // 67a: ldc_w -1379948895
      // 67d: ixor
      // 67e: istore 4
      // 680: iload 4
      // 682: ldc2_w 182237056
      // 685: l2i
      // 686: ldc_w 943603084
      // 689: ixor
      // 68a: invokestatic com/nnpg/aliceclient/access/b/hw.h (II)I
      // 68d: istore 4
      // 68f: goto 248
      // 692: ldc2_w 225015327
      // 695: l2i
      // 696: ldc_w -1901182154
      // 699: ixor
      // 69a: ldc_w 1928181528
      // 69d: i2l
      // 69e: ldc_w 573774384
      // 6a1: i2l
      // 6a2: lxor
      // 6a3: l2i
      // 6a4: invokestatic java/lang/Math.max (II)I
      // 6a7: ldc_w -2018641229
      // 6aa: i2l
      // 6ab: ldc_w 944713469
      // 6ae: i2l
      // 6af: lxor
      // 6b0: l2i
      // 6b1: iadd
      // 6b2: istore 4
      // 6b4: goto 248
      // 6b7: ldc2_w -1012797583
      // 6ba: l2i
      // 6bb: ldc_w -1569581938
      // 6be: ixor
      // 6bf: istore 4
      // 6c1: iload 4
      // 6c3: ldc_w 2093263317
      // 6c6: i2l
      // 6c7: ldc_w 450500728
      // 6ca: i2l
      // 6cb: lxor
      // 6cc: l2i
      // 6cd: invokestatic com/nnpg/aliceclient/access/b/hw.i (II)I
      // 6d0: istore 4
      // 6d2: goto 264
      // 6d5: ldc_w -436302635
      // 6d8: i2l
      // 6d9: ldc_w -2077395158
      // 6dc: i2l
      // 6dd: lxor
      // 6de: l2i
      // 6df: ldc2_w -974313467
      // 6e2: l2i
      // 6e3: ldc_w -1786973591
      // 6e6: ixor
      // 6e7: ixor
      // 6e8: ldc2_w 182005683
      // 6eb: l2i
      // 6ec: ldc_w -1968285190
      // 6ef: ixor
      // 6f0: ixor
      // 6f1: ldc2_w 2029131717
      // 6f4: l2i
      // 6f5: ldc_w 41421038
      // 6f8: ixor
      // 6f9: imul
      // 6fa: ldc_w 257140361
      // 6fd: i2l
      // 6fe: ldc_w 92061822
      // 701: i2l
      // 702: lxor
      // 703: l2i
      // 704: invokestatic java/lang/Math.max (II)I
      // 707: ldc_w -1796562252
      // 70a: i2l
      // 70b: ldc_w 995423350
      // 70e: i2l
      // 70f: lxor
      // 710: l2i
      // 711: iadd
      // 712: istore 4
      // 714: goto 264
      // 717: ldc_w 562543038
      // 71a: i2l
      // 71b: ldc_w 1230750795
      // 71e: i2l
      // 71f: lxor
      // 720: l2i
      // 721: ldc2_w -1143269968
      // 724: l2i
      // 725: ldc_w -176386063
      // 728: ixor
      // 729: isub
      // 72a: ldc_w 412655092
      // 72d: i2l
      // 72e: ldc_w 751411943
      // 731: i2l
      // 732: lxor
      // 733: l2i
      // 734: ixor
      // 735: ldc_w 1202949163
      // 738: i2l
      // 739: ldc_w -165484939
      // 73c: i2l
      // 73d: lxor
      // 73e: l2i
      // 73f: iadd
      // 740: istore 4
      // 742: goto 27c
      // 745: ldc_w -2011260984
      // 748: i2l
      // 749: ldc_w -524096963
      // 74c: i2l
      // 74d: lxor
      // 74e: l2i
      // 74f: ldc2_w 1138977136
      // 752: l2i
      // 753: ldc_w 222622513
      // 756: ixor
      // 757: isub
      // 758: ldc_w 877739795
      // 75b: ixor
      // 75c: ldc2_w -78957001
      // 75f: l2i
      // 760: ldc_w 1255824489
      // 763: ixor
      // 764: iadd
      // 765: istore 4
      // 767: goto 27c
      // 76a: ldc_w -1168302255
      // 76d: i2l
      // 76e: ldc_w -763272540
      // 771: i2l
      // 772: lxor
      // 773: l2i
      // 774: ldc2_w 42121116
      // 777: l2i
      // 778: ldc_w 1277504989
      // 77b: ixor
      // 77c: isub
      // 77d: ldc2_w 143187931
      // 780: l2i
      // 781: ldc_w 1020911816
      // 784: ixor
      // 785: ixor
      // 786: ldc_w 1924007057
      // 789: i2l
      // 78a: ldc_w -1019253041
      // 78d: i2l
      // 78e: lxor
      // 78f: l2i
      // 790: iadd
      // 791: istore 4
      // 793: goto 27c
      // 796: ldc_w 1759280629
      // 799: ldc2_w 47245176
      // 79c: l2i
      // 79d: ldc_w 1282899257
      // 7a0: ixor
      // 7a1: isub
      // 7a2: ldc2_w 769292067
      // 7a5: l2i
      // 7a6: ldc_w 428558384
      // 7a9: ixor
      // 7aa: ixor
      // 7ab: ldc_w 1790136560
      // 7ae: i2l
      // 7af: ldc_w -618513746
      // 7b2: i2l
      // 7b3: lxor
      // 7b4: l2i
      // 7b5: iadd
      // 7b6: istore 4
      // 7b8: goto 27c
      // 7bb: ldc2_w 987279494
      // 7be: l2i
      // 7bf: ldc_w 1376046451
      // 7c2: ixor
      // 7c3: ldc_w 301293932
      // 7c6: i2l
      // 7c7: ldc_w 1599273773
      // 7ca: i2l
      // 7cb: lxor
      // 7cc: l2i
      // 7cd: isub
      // 7ce: ldc_w -1253520304
      // 7d1: i2l
      // 7d2: ldc_w -2129005757
      // 7d5: i2l
      // 7d6: lxor
      // 7d7: l2i
      // 7d8: ixor
      // 7d9: ldc2_w -1754306303
      // 7dc: l2i
      // 7dd: ldc_w 654181215
      // 7e0: ixor
      // 7e1: iadd
      // 7e2: istore 4
      // 7e4: goto 27c
      // 7e7: ldc_w 572110698
      // 7ea: i2l
      // 7eb: ldc_w 1254476447
      // 7ee: i2l
      // 7ef: lxor
      // 7f0: l2i
      // 7f1: istore 4
      // 7f3: iload 4
      // 7f5: ldc_w 1261962994
      // 7f8: i2l
      // 7f9: ldc_w 1503770524
      // 7fc: i2l
      // 7fd: lxor
      // 7fe: l2i
      // 7ff: invokestatic com/nnpg/aliceclient/access/b/hw.j (II)I
      // 802: istore 4
      // 804: goto 27c
      // 807: ldc_w 179800336
      // 80a: i2l
      // 80b: ldc_w 1651242213
      // 80e: i2l
      // 80f: lxor
      // 810: l2i
      // 811: ldc_w 1851234733
      // 814: i2l
      // 815: ldc_w 552600556
      // 818: i2l
      // 819: lxor
      // 81a: l2i
      // 81b: isub
      // 81c: ldc_w -2073603083
      // 81f: i2l
      // 820: ldc_w -1338610458
      // 823: i2l
      // 824: lxor
      // 825: l2i
      // 826: ixor
      // 827: ldc2_w -2020688193
      // 82a: l2i
      // 82b: ldc_w 908055777
      // 82e: ixor
      // 82f: iadd
      // 830: istore 4
      // 832: goto 27c
      // 835: ldc_w 466145451
      // 838: i2l
      // 839: ldc_w 1930734942
      // 83c: i2l
      // 83d: lxor
      // 83e: l2i
      // 83f: ldc2_w -874889012
      // 842: l2i
      // 843: ldc_w -2055349619
      // 846: ixor
      // 847: isub
      // 848: ldc_w -1354029113
      // 84b: i2l
      // 84c: ldc_w -1692788524
      // 84f: i2l
      // 850: lxor
      // 851: l2i
      // 852: ixor
      // 853: ldc2_w 350026596
      // 856: l2i
      // 857: ldc_w -1521643206
      // 85a: ixor
      // 85b: iadd
      // 85c: istore 4
      // 85e: goto 27c
      // 861: ldc2_w 962335866
      // 864: l2i
      // 865: ldc_w 1849527439
      // 868: ixor
      // 869: ldc_w -1700559118
      // 86c: isub
      // 86d: ldc_w -498581161
      // 870: i2l
      // 871: ldc_w -469820650
      // 874: i2l
      // 875: lxor
      // 876: l2i
      // 877: iadd
      // 878: istore 4
      // 87a: goto 294
      // 87d: ldc_w 1714384687
      // 880: i2l
      // 881: ldc_w -380675241
      // 884: i2l
      // 885: lxor
      // 886: l2i
      // 887: ldc_w -1393651501
      // 88a: i2l
      // 88b: ldc_w -2039102742
      // 88e: i2l
      // 88f: lxor
      // 890: l2i
      // 891: iadd
      // 892: ldc_w -563411119
      // 895: i2l
      // 896: ldc_w 652043154
      // 899: i2l
      // 89a: lxor
      // 89b: l2i
      // 89c: ixor
      // 89d: ldc2_w -621290390
      // 8a0: l2i
      // 8a1: ldc_w 634344030
      // 8a4: ixor
      // 8a5: ixor
      // 8a6: istore 4
      // 8a8: goto 294
      // 8ab: ldc_w 158790245
      // 8ae: i2l
      // 8af: ldc_w 1578592912
      // 8b2: i2l
      // 8b3: lxor
      // 8b4: l2i
      // 8b5: ldc2_w 1350896246
      // 8b8: l2i
      // 8b9: ldc_w -903443324
      // 8bc: ixor
      // 8bd: isub
      // 8be: ldc2_w 1719652719
      // 8c1: l2i
      // 8c2: ldc_w 1741196078
      // 8c5: ixor
      // 8c6: iadd
      // 8c7: istore 4
      // 8c9: goto 294
      // 8cc: ldc2_w 535154291
      // 8cf: l2i
      // 8d0: ldc_w 1508472384
      // 8d3: ixor
      // 8d4: ldc2_w -1124001568
      // 8d7: l2i
      // 8d8: ldc_w 1156545643
      // 8db: ixor
      // 8dc: imul
      // 8dd: ldc2_w -201379362
      // 8e0: l2i
      // 8e1: ldc_w -201379364
      // 8e4: ixor
      // 8e5: idiv
      // 8e6: ldc_w 132892098
      // 8e9: i2l
      // 8ea: ldc_w 1225041686
      // 8ed: i2l
      // 8ee: lxor
      // 8ef: l2i
      // 8f0: isub
      // 8f1: ldc2_w -1938265199
      // 8f4: l2i
      // 8f5: ldc_w -1938265186
      // 8f8: ixor
      // 8f9: idiv
      // 8fa: ldc2_w 1314759668
      // 8fd: l2i
      // 8fe: ldc_w 162250725
      // 901: ixor
      // 902: ixor
      // 903: istore 4
      // 905: goto 294
      // 908: ldc2_w -74995223
      // 90b: l2i
      // 90c: ldc_w -845444316
      // 90f: ixor
      // 910: istore 4
      // 912: iload 4
      // 914: ldc2_w -488220361
      // 917: l2i
      // 918: ldc_w -1343451636
      // 91b: ixor
      // 91c: invokestatic com/nnpg/aliceclient/access/b/hw.k (II)I
      // 91f: istore 4
      // 921: goto 2b4
      // 924: ldc2_w 2134036380
      // 927: l2i
      // 928: ldc_w 1227812177
      // 92b: ixor
      // 92c: ldc_w 966007823
      // 92f: i2l
      // 930: ldc_w -356846040
      // 933: i2l
      // 934: lxor
      // 935: l2i
      // 936: invokestatic java/lang/Math.max (II)I
      // 939: ldc_w -328539163
      // 93c: i2l
      // 93d: ldc_w -328539157
      // 940: i2l
      // 941: lxor
      // 942: l2i
      // 943: idiv
      // 944: ldc2_w 1977089211
      // 947: l2i
      // 948: ldc_w 271529745
      // 94b: ixor
      // 94c: iadd
      // 94d: ldc2_w 1228773217
      // 950: l2i
      // 951: ldc_w 1536714560
      // 954: ixor
      // 955: ixor
      // 956: ldc2_w -712810593
      // 959: l2i
      // 95a: ldc_w -1771822755
      // 95d: ixor
      // 95e: isub
      // 95f: istore 4
      // 961: goto 2b4
      // 964: ldc2_w -1786078586
      // 967: l2i
      // 968: ldc_w -1550403509
      // 96b: ixor
      // 96c: istore 4
      // 96e: iload 4
      // 970: ldc_w 2059019791
      // 973: i2l
      // 974: ldc_w -626341124
      // 977: i2l
      // 978: lxor
      // 979: l2i
      // 97a: invokestatic com/nnpg/aliceclient/access/b/hw.l (II)I
      // 97d: istore 4
      // 97f: goto 2b4
   }

   private static String i(long var0) {
      Locale var10000 = Locale.ROOT;
      String var10001 = "%.1f";
      Object[] var10002 = new Object[1];
      var10002[0] = var0 / Double.longBitsToDouble(Long.parseUnsignedLong("afukab7a7v985", 32) ^ -1816487381268716283L);
      return String.format(var10000, var10001, var10002);
   }

   private static String j(String var0) {
      int var1 = -207288295;
      var1 = hw.aq(var1, -803487320);

      String var10000;
      label29:
      while (true) {
         switch (var1) {
            case -579194886:
               var10000 = "";
               var1 = -249810313;
               var1 = hw.ao(var1, -83865914);
               break label29;
            case -579194885:
               GrimCombatCoordinator.claimEmergencyMainhandBridgeInventoryEpoch(Long.parseUnsignedLong("fquu6et99vg7r", 32) ^ 181333144188763908L);
               var1 = -942875704;
               var1 = hw.ak(var1, -69015172);
               break;
            case -579194884:
               if (var0.isBlank()) {
                  var1 = 470841389;
                  var1 = hw.an(var1, 1836997440);
               } else {
                  var1 = (520328412) / 4 + (-709276986);
               }
               break;
            case -579194883:
               var10000 = " (" + var0 + ")";
               var1 = -249810313;
               var1 = hw.ap(var1, -1304379330);
               break label29;
            case -579194882:
            default:
               if (var0 != null) {
                  var1 = 1569572717;
                  var1 = hw.am(var1, 40633092);
               } else {
                  var1 = 470841389 - 1448866480 ^ 416197255;
               }
         }
      }

      while (true) {
         switch (var1) {
            case 1163740277:
            default:
               return var10000;
            case 1163740278:
               jA.a();
               ClickGuiKey.createScreen();
               var1 = -1993878137;
               var1 = hw.al(var1, 115683153);
         }
      }
   }

   private static boolean k(String var0) {
      int var1 = -151946865;
      var1 = hw.o(var1, 1754473801);

      while (true) {
         int var10000;
         switch (var1) {
            case 1999984331:
               return (boolean)(0);
            case 1999984332:
               var10000 = 1;
               var1 = -916792125;
               var1 = hw.n(var1, 460435619);
               break;
            case 1999984333:
            default:
               if (var0 != null) {
                  var1 = (1828259672 * (-110442493) * (2138960589) ^ 531292782)
                     + (-1733079529)
                     + 1585902257;
               } else {
                  var1 = (-1198782403) - -1624207084 - 875814036 - 1844593606;
               }
               continue;
            case 1999984334:
               if (!var0.isBlank()) {
                  var1 = -267709883;
                  var1 = hw.m(var1, -1520614882);
               } else {
                  var1 = -1198782403 - (-1624207084) - 875814036 - 1844593606;
               }
               continue;
            case 1999984335:
               var10000 = 0;
               var1 = (-916792125)
                  - (-1080413103)
                  - (141239946)
                  - (-943441037)
                  + -1927666387;
         }

         switch (var1) {
            case -961844319:
               return az.c(0);
            case -961844318:
            default:
               return (boolean)var10000;
         }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ۆ߀߬\u074bߧӸۊ߀\u0603ӏޛ֖Ԍє", var10000, 0, 1, 843077975);
      _s = var10000;
      a = _s[0];
}

}
