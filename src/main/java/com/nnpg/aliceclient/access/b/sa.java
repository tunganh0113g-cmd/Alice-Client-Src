package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.nio.file.attribute.AclEntry.Builder;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public final class sa {
   private static final Set<PosixFilePermission> a = EnumSet.of(
      PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE
   );
   private static final Set<PosixFilePermission> b = EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE);
private sa() {
   }

   public static void a(Path var0) throws IOException {
      Files.createDirectories(var0);
      b(var0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void b(Path var0) throws IOException {
      int var5 = Math.max(-963166822 + -1832109059, 84525184) / (11)
         + 581654284;
      switch (var5) {
         case 717989867:
         default:
            boolean var1 = Files.isDirectory(var0);
            var5 = -1386207224;
            var5 = pU.a(var5, 1107893713);

            label153:
            while (true) {
               switch (var5) {
                  case -1795757597:
                  default:
                     label157: {
                        IOException var10000;
                        label158: {
                           label159: {
                              label144: {
                                 label143: {
                                    try {
                                       var47 = var0;
                                       if (!var1) {
                                          break label143;
                                       }
                                    } catch (UnsupportedOperationException var12) {
                                       var5 = -641089330;
                                       var5 = pU.j(var5, 1617982472);
                                       switch (var5) {
                                          case -560090848:
                                          default:
                                             break label159;
                                          case -560090847:
                                             throw null;
                                       }
                                    } catch (IOException var13) {
                                       var10000 = var13;
                                       var5 = -156163488;
                                       var5 = pU.k(var5, 589481687);
                                       switch (var5) {
                                          case -2120003142:
                                             throw null;
                                          case -2120003141:
                                          default:
                                             break label158;
                                       }
                                    }

                                    var5 = (Math.max(-586978268, 196525370) ^ 1268992195)
                                          / 3
                                       + -1083299601;
                                    break label144;
                                 }

                                 var5 = -1307288900;
                                 var5 = pU.b(var5, -1055070058);
                              }

                              Set var10001;
                              switch (var5) {
                                 case -724905918:
                                 default:
                                    try {
                                       var10001 = a;
                                    } catch (UnsupportedOperationException var10) {
                                       var5 = -641089330;
                                       var5 = pU.j(var5, 1617982472);
                                       switch (var5) {
                                          case -560090848:
                                          default:
                                             break label159;
                                          case -560090847:
                                             throw null;
                                       }
                                    } catch (IOException var11) {
                                       var10000 = var11;
                                       var5 = -156163488;
                                       var5 = pU.k(var5, 589481687);
                                       switch (var5) {
                                          case -2120003142:
                                             throw null;
                                          case -2120003141:
                                          default:
                                             break label158;
                                       }
                                    }

                                    var5 = -1511309221;
                                    var5 = pU.c(var5, -1373703541);
                                    break;
                                 case -724905917:
                                    return;
                                 case -724905916:
                                    try {
                                       var10001 = b;
                                    } catch (UnsupportedOperationException var8) {
                                       var5 = -641089330;
                                       var5 = pU.j(var5, 1617982472);
                                       switch (var5) {
                                          case -560090848:
                                          default:
                                             break label159;
                                          case -560090847:
                                             throw null;
                                       }
                                    } catch (IOException var9) {
                                       var10000 = var9;
                                       var5 = -156163488;
                                       var5 = pU.k(var5, 589481687);
                                       switch (var5) {
                                          case -2120003142:
                                             throw null;
                                          case -2120003141:
                                          default:
                                             break label158;
                                       }
                                    }

                                    var5 = -1511309221;
                                    var5 = pU.d(var5, 1613016568);
                              }

                              switch (var5) {
                                 case 1493555817:
                                    throw null;
                                 case 1493555818:
                              }

                              try {
                                 Files.setPosixFilePermissions(var47, var10001);
                                 break label157;
                              } catch (UnsupportedOperationException var6) {
                                 var5 = -641089330;
                                 var5 = pU.j(var5, 1617982472);
                                 switch (var5) {
                                    case -560090848:
                                    default:
                                       break;
                                    case -560090847:
                                       throw null;
                                 }
                              } catch (IOException var7) {
                                 var10000 = var7;
                                 var5 = -156163488;
                                 var5 = pU.k(var5, 589481687);
                                 switch (var5) {
                                    case -2120003142:
                                       throw null;
                                    case -2120003141:
                                    default:
                                       break label158;
                                 }
                              }
                           }

                           var5 = Math.max(
                                    Math.max(-1069802880 + (1167319901), 889581857),
                                    628884125
                                 )
                                 / (14)
                              - (1219621723);
                           AclFileAttributeView var14;
                           switch (var5) {
                              case -1156080163:
                                 break label153;
                              case -1156080162:
                              default:
                                 var14 = Files.getFileAttributeView(var0, AclFileAttributeView.class);
                                 if (var14 == null) {
                                    var5 = 332885166 / 3 + -1053957549;
                                 } else {
                                    var5 = -419620554 + 480985559 - (1004360835);
                                 }
                           }

                           while (true) {
                              switch (var5) {
                                 case -942995830:
                                    UserPrincipal var3 = Files.getOwner(var0);
                                    Builder var4 = AclEntry.newBuilder()
                                       .setType(AclEntryType.ALLOW)
                                       .setPrincipal(var3)
                                       .setPermissions(EnumSet.allOf(AclEntryPermission.class));
                                    if (var1) {
                                       var5 = -424504394;
                                       var5 = pU.h(var5, 957550812);
                                    } else {
                                       var5 = 2024479321;
                                       var5 = pU.g(var5, 1092967067);
                                    }

                                    while (true) {
                                       switch (var5) {
                                          case 376106053:
                                             br.b(-1);
                                             cR.m(
                                                2,
                                                10,
                                                1,
                                                1
                                             );
                                             var5 = 1864354132 * -460650663 ^ -1298013909;
                                             break;
                                          case 376106054:
                                             var14.setAcl(List.of(var4.build()));
                                             return;
                                          case 376106055:
                                          default:
                                             AclEntryFlag[] var48 = new AclEntryFlag[2];
                                             var48[0] = AclEntryFlag.FILE_INHERIT;
                                             var48[1] = AclEntryFlag.DIRECTORY_INHERIT;
                                             var4.setFlags(var48);
                                             var5 = 2024479321;
                                             var5 = pU.i(var5, -1590460943);
                                       }
                                    }
                                 case -942995829:
                                    throw new IOException("The operating system cannot protect ALICE access files");
                                 case -942995828:
                                    return;
                                 case -942995827:
                                 default:
                                    if (!System.getProperty("os.name", "").startsWith("Windows")) {
                                       var5 = -1933675637 - 912428987 - -1903108796;
                                    } else {
                                       var5 = 1056093470;
                                       var5 = pU.f(var5, -1939633319);
                                    }
                                    break;
                                 case -942995826:
                                    break label153;
                              }
                           }
                        }

                        IOException var2 = var10000;
                        if (!System.getProperty("os.name", "").startsWith("Windows")) {
                           var5 = Math.max(-606332434, -1121211167) + -1390762318;
                        } else {
                           var5 = 1246753502;
                           var5 = pU.e(var5, 1711317654);
                        }

                        switch (var5) {
                           case -1997094754:
                              break label153;
                           case -1997094753:
                              throw var2;
                           case -1997094752:
                           default:
                              return;
                        }
                     }

                     var5 = (-329056076 ^ -1555253821 ^ 204477357)
                        - (959519948)
                        - 1962385449;
                     break;
                  case -1795757596:
                     nu.k(
                        3,
                        2,
                        1,
                        3878,
                        100,
                        -1,
                        (boolean)((int)333200672L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6jbt3auh7tnjg", 32) ^ 3003799073263115888L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("r91if4cu0k8v", 32) ^ 3626579095646654751L)
                     );
                  case -1795757595:
                     return;
               }
            }
         case 717989866:
            ln.v(
               Double.longBitsToDouble(Long.parseUnsignedLong("1b2hpo602dbt8", 32) ^ -6162549636861612120L),
               Double.longBitsToDouble(Long.parseUnsignedLong("71cvloqa7i8vm", 32) ^ 3509418767895045110L)
            );
      }
   }

   public static void c(Path var0, byte[] var1) throws IOException {
      e(var0, var1, (boolean)(0));
   }

   public static void d(Path var0, byte[] var1) throws IOException {
      e(var0, var1, (boolean)((int)-1077932629L ^ true));
   }

   private static void e(Path param0, byte[] param1, boolean param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc_w 2086080265
      // 003: i2l
      // 004: ldc_w -29750605
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 7
      // 00c: iload 7
      // 00e: ldc_w -685927333
      // 011: i2l
      // 012: ldc_w -398215410
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/pU.u (II)I
      // 01b: istore 7
      // 01d: goto 0ed
      // 020: aload 0
      // 021: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 026: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 02b: astore 3
      // 02c: aload 3
      // 02d: new java/lang/StringBuilder
      // 030: dup
      // 031: invokespecial java/lang/StringBuilder.<init> ()V
      // 034: aload 0
      // 035: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 03a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 03d: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 040: bipush 0
      // 041: aaload
      // 042: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 045: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 048: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 04b: bipush 1
      // 04c: aaload
      // 04d: ldc2_w 1302477333
      // 050: l2i
      // 051: ldc_w 1302477333
      // 054: ixor
      // 055: anewarray 25
      // 058: invokestatic java/nio/file/Files.createTempFile (Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 05b: astore 4
      // 05d: goto 1dd
      // 060: aload 4
      // 062: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 065: aload 4
      // 067: aload 1
      // 068: invokestatic com/nnpg/aliceclient/access/b/sa.g (Ljava/nio/file/Path;[B)V
      // 06b: goto 1fe
      // 06e: aload 4
      // 070: aload 0
      // 071: ldc2_w 747639070
      // 074: l2i
      // 075: ldc_w 747639068
      // 078: ixor
      // 079: anewarray 457
      // 07c: dup
      // 07d: ldc2_w -127656402
      // 080: l2i
      // 081: ldc_w -127656402
      // 084: ixor
      // 085: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE Ljava/nio/file/StandardCopyOption;
      // 088: aastore
      // 089: dup
      // 08a: ldc2_w 2134716459
      // 08d: l2i
      // 08e: ldc_w 2134716458
      // 091: ixor
      // 092: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 095: aastore
      // 096: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 099: pop
      // 09a: goto 21a
      // 09d: goto 254
      // 0a0: astore 5
      // 0a2: iload 2
      // 0a3: ifeq 272
      // 0a6: goto 2ad
      // 0a9: aload 5
      // 0ab: athrow
      // 0ac: aload 4
      // 0ae: aload 0
      // 0af: ldc2_w 47934311
      // 0b2: l2i
      // 0b3: ldc_w 47934310
      // 0b6: ixor
      // 0b7: anewarray 457
      // 0ba: dup
      // 0bb: ldc2_w -745128867
      // 0be: l2i
      // 0bf: ldc_w -745128867
      // 0c2: ixor
      // 0c3: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 0c6: aastore
      // 0c7: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 0ca: pop
      // 0cb: goto 2cd
      // 0ce: aload 0
      // 0cf: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 0d2: goto 2eb
      // 0d5: aload 4
      // 0d7: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 0da: pop
      // 0db: goto 30e
      // 0de: astore 6
      // 0e0: goto 356
      // 0e3: aload 4
      // 0e5: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 0e8: pop
      // 0e9: aload 6
      // 0eb: athrow
      // 0ec: return
      // 0ed: iload 7
      // 0ef: tableswitch -207 -650526067 -650526066 165 -207
      // 104: iload 7
      // 106: tableswitch -166 37940570 37940576 -56 204 -152 -166 -105 -26 -49
      // 130: iload 7
      // 132: tableswitch -146 -1427162218 -1427162217 165 -146
      // 148: iload 7
      // 14a: tableswitch -161 -1012333235 -1012333233 -161 -158 136
      // 164: iload 7
      // 166: tableswitch -136 -583712888 -583712887 -136 117
      // 17c: iload 7
      // 17e: tableswitch -155 -2075602763 -2075602762 84 -155
      // 194: nop
      // 195: invokestatic com/nnpg/aliceclient/access/b/wg.a ()Z
      // 198: pop
      // 199: ldc_w 1582167682
      // 19c: i2l
      // 19d: ldc_w -1666320605
      // 1a0: i2l
      // 1a1: lxor
      // 1a2: l2i
      // 1a3: ldc_w -1247732158
      // 1a6: i2l
      // 1a7: ldc_w 897304614
      // 1aa: i2l
      // 1ab: lxor
      // 1ac: l2i
      // 1ad: iadd
      // 1ae: ldc2_w -2027717804
      // 1b1: l2i
      // 1b2: ldc_w 1326033618
      // 1b5: ixor
      // 1b6: ixor
      // 1b7: ldc_w 857320970
      // 1ba: i2l
      // 1bb: ldc_w 857320965
      // 1be: i2l
      // 1bf: lxor
      // 1c0: l2i
      // 1c1: idiv
      // 1c2: ldc_w 718195551
      // 1c5: i2l
      // 1c6: ldc_w 810930291
      // 1c9: i2l
      // 1ca: lxor
      // 1cb: l2i
      // 1cc: isub
      // 1cd: istore 7
      // 1cf: goto 0ed
      // 1d2: invokestatic com/nnpg/aliceclient/bridge/VisualBridge.failureCount ()I
      // 1d5: pop
      // 1d6: return
      // 1d7: nop
      // 1d8: pop
      // 1d9: aconst_null
      // 1da: athrow
      // 1db: pop
      // 1dc: return
      // 1dd: ldc_w -1724800752
      // 1e0: i2l
      // 1e1: ldc_w 2073454221
      // 1e4: i2l
      // 1e5: lxor
      // 1e6: l2i
      // 1e7: ldc2_w -1105166414
      // 1ea: l2i
      // 1eb: ldc_w -1105166430
      // 1ee: ixor
      // 1ef: idiv
      // 1f0: ldc2_w 813612243
      // 1f3: l2i
      // 1f4: ldc_w -879152178
      // 1f7: ixor
      // 1f8: isub
      // 1f9: istore 7
      // 1fb: goto 104
      // 1fe: ldc2_w 2024841155
      // 201: l2i
      // 202: ldc_w -1600920137
      // 205: ixor
      // 206: istore 7
      // 208: iload 7
      // 20a: ldc2_w -643406361
      // 20d: l2i
      // 20e: ldc_w 1260206538
      // 211: ixor
      // 212: invokestatic com/nnpg/aliceclient/access/b/pU.p (II)I
      // 215: istore 7
      // 217: goto 104
      // 21a: ldc2_w -1355596680
      // 21d: l2i
      // 21e: ldc_w 1122676185
      // 221: ixor
      // 222: ldc2_w -1951472046
      // 225: l2i
      // 226: ldc_w -1951472041
      // 229: ixor
      // 22a: idiv
      // 22b: ldc2_w -1269208279
      // 22e: l2i
      // 22f: ldc_w 424110838
      // 232: ixor
      // 233: imul
      // 234: ldc2_w -1464691235
      // 237: l2i
      // 238: ldc_w -396355664
      // 23b: ixor
      // 23c: iadd
      // 23d: ldc2_w 471213199
      // 240: l2i
      // 241: ldc_w 471213191
      // 244: ixor
      // 245: idiv
      // 246: ldc2_w 1930317977
      // 249: l2i
      // 24a: ldc_w -2089389880
      // 24d: ixor
      // 24e: ixor
      // 24f: istore 7
      // 251: goto 104
      // 254: ldc_w 1590715908
      // 257: i2l
      // 258: ldc_w 140142131
      // 25b: i2l
      // 25c: lxor
      // 25d: l2i
      // 25e: istore 7
      // 260: iload 7
      // 262: ldc2_w -470377984
      // 265: l2i
      // 266: ldc_w -1256187074
      // 269: ixor
      // 26a: invokestatic com/nnpg/aliceclient/access/b/pU.q (II)I
      // 26d: istore 7
      // 26f: goto 104
      // 272: ldc2_w -1765724988
      // 275: l2i
      // 276: ldc_w 305782874
      // 279: ixor
      // 27a: ldc_w 404051119
      // 27d: i2l
      // 27e: ldc_w 404051106
      // 281: i2l
      // 282: lxor
      // 283: l2i
      // 284: idiv
      // 285: ldc_w 1733185117
      // 288: i2l
      // 289: ldc_w -1089337833
      // 28c: i2l
      // 28d: lxor
      // 28e: l2i
      // 28f: invokestatic java/lang/Math.max (II)I
      // 292: ldc2_w -2067723241
      // 295: l2i
      // 296: ldc_w -1030720948
      // 299: ixor
      // 29a: invokestatic java/lang/Math.max (II)I
      // 29d: ldc_w 1129776342
      // 2a0: i2l
      // 2a1: ldc_w -1040220709
      // 2a4: i2l
      // 2a5: lxor
      // 2a6: l2i
      // 2a7: isub
      // 2a8: istore 7
      // 2aa: goto 148
      // 2ad: ldc_w 173812298
      // 2b0: i2l
      // 2b1: ldc_w 1363178769
      // 2b4: i2l
      // 2b5: lxor
      // 2b6: l2i
      // 2b7: istore 7
      // 2b9: iload 7
      // 2bb: ldc_w -231471538
      // 2be: i2l
      // 2bf: ldc_w 613493746
      // 2c2: i2l
      // 2c3: lxor
      // 2c4: l2i
      // 2c5: invokestatic com/nnpg/aliceclient/access/b/pU.r (II)I
      // 2c8: istore 7
      // 2ca: goto 148
      // 2cd: ldc_w -792524684
      // 2d0: i2l
      // 2d1: ldc_w -2042034109
      // 2d4: i2l
      // 2d5: lxor
      // 2d6: l2i
      // 2d7: istore 7
      // 2d9: iload 7
      // 2db: ldc2_w -171104541
      // 2de: l2i
      // 2df: ldc_w -74934627
      // 2e2: ixor
      // 2e3: invokestatic com/nnpg/aliceclient/access/b/pU.s (II)I
      // 2e6: istore 7
      // 2e8: goto 104
      // 2eb: ldc2_w -1940415284
      // 2ee: l2i
      // 2ef: ldc_w 851466179
      // 2f2: ixor
      // 2f3: ldc_w -2082135686
      // 2f6: i2l
      // 2f7: ldc_w -2082135682
      // 2fa: i2l
      // 2fb: lxor
      // 2fc: l2i
      // 2fd: idiv
      // 2fe: ldc_w -1306431879
      // 301: i2l
      // 302: ldc_w 1598188317
      // 305: i2l
      // 306: lxor
      // 307: l2i
      // 308: isub
      // 309: istore 7
      // 30b: goto 104
      // 30e: ldc_w -1919467412
      // 311: i2l
      // 312: ldc_w 2079079275
      // 315: i2l
      // 316: lxor
      // 317: l2i
      // 318: ldc_w -279415120
      // 31b: i2l
      // 31c: ldc_w -394547226
      // 31f: i2l
      // 320: lxor
      // 321: l2i
      // 322: isub
      // 323: ldc2_w 1854521117
      // 326: l2i
      // 327: ldc_w 2143649690
      // 32a: ixor
      // 32b: ixor
      // 32c: ldc_w -1446047958
      // 32f: i2l
      // 330: ldc_w -168958546
      // 333: i2l
      // 334: lxor
      // 335: l2i
      // 336: invokestatic java/lang/Math.max (II)I
      // 339: ldc_w 542063243
      // 33c: i2l
      // 33d: ldc_w -2123654838
      // 340: i2l
      // 341: lxor
      // 342: l2i
      // 343: invokestatic java/lang/Math.max (II)I
      // 346: ldc_w -1534387051
      // 349: i2l
      // 34a: ldc_w 44768846
      // 34d: i2l
      // 34e: lxor
      // 34f: l2i
      // 350: iadd
      // 351: istore 7
      // 353: goto 104
      // 356: ldc_w -827794458
      // 359: i2l
      // 35a: ldc_w -1286668882
      // 35d: i2l
      // 35e: lxor
      // 35f: l2i
      // 360: ldc_w -238798463
      // 363: i2l
      // 364: ldc_w -679837805
      // 367: i2l
      // 368: lxor
      // 369: l2i
      // 36a: invokestatic java/lang/Math.max (II)I
      // 36d: ldc_w 1444920540
      // 370: i2l
      // 371: ldc_w 547067795
      // 374: i2l
      // 375: lxor
      // 376: l2i
      // 377: imul
      // 378: ldc2_w -1393679718
      // 37b: l2i
      // 37c: ldc_w -1393679728
      // 37f: ixor
      // 380: idiv
      // 381: ldc2_w -1808686114
      // 384: l2i
      // 385: ldc_w -317599889
      // 388: ixor
      // 389: iadd
      // 38a: istore 7
      // 38c: goto 17c
      // 38f: ldc_w -885874455
      // 392: i2l
      // 393: ldc_w -936709970
      // 396: i2l
      // 397: lxor
      // 398: l2i
      // 399: ldc_w 660717615
      // 39c: i2l
      // 39d: ldc_w -556988304
      // 3a0: i2l
      // 3a1: lxor
      // 3a2: l2i
      // 3a3: imul
      // 3a4: ldc_w 225750206
      // 3a7: i2l
      // 3a8: ldc_w 1979099772
      // 3ab: i2l
      // 3ac: lxor
      // 3ad: l2i
      // 3ae: isub
      // 3af: istore 7
      // 3b1: goto 130
      // 3b4: ldc_w -1881352685
      // 3b7: i2l
      // 3b8: ldc_w -791170774
      // 3bb: i2l
      // 3bc: lxor
      // 3bd: l2i
      // 3be: istore 7
      // 3c0: iload 7
      // 3c2: ldc_w 1864573500
      // 3c5: i2l
      // 3c6: ldc_w 1262691867
      // 3c9: i2l
      // 3ca: lxor
      // 3cb: l2i
      // 3cc: invokestatic com/nnpg/aliceclient/access/b/pU.t (II)I
      // 3cf: istore 7
      // 3d1: goto 164
      // try (50 -> 74): 405 java/nio/file/AtomicMoveNotSupportedException
      // try (44 -> 101): 427 null
      // try (105 -> 107): 427 null
   }

   public static boolean f(Path param0, byte[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 1853966268
      // 003: l2i
      // 004: ldc_w 1904600149
      // 007: ixor
      // 008: ldc2_w -174420649
      // 00b: l2i
      // 00c: ldc_w -2006611120
      // 00f: ixor
      // 010: invokestatic java/lang/Math.max (II)I
      // 013: ldc_w -854943729
      // 016: i2l
      // 017: ldc_w 1270242828
      // 01a: i2l
      // 01b: lxor
      // 01c: l2i
      // 01d: isub
      // 01e: istore 7
      // 020: goto 1da
      // 023: nop
      // 024: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 027: bipush 2
      // 028: aaload
      // 029: bipush 32
      // 02b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 02e: ldc2_w 6982782036191429406
      // 031: lxor
      // 032: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 035: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 038: bipush 10
      // 03a: aaload
      // 03b: bipush 32
      // 03d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 040: ldc2_w -5482702569135578123
      // 043: lxor
      // 044: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 047: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 04a: bipush 13
      // 04c: aaload
      // 04d: bipush 32
      // 04f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 052: ldc2_w 1823378722186712298
      // 055: lxor
      // 056: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 059: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 05c: bipush 8
      // 05e: aaload
      // 05f: bipush 32
      // 061: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 064: ldc2_w -8963660716987822634
      // 067: lxor
      // 068: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 06b: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 06e: bipush 18
      // 070: aaload
      // 071: bipush 32
      // 073: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 076: ldc2_w 853628891082046839
      // 079: lxor
      // 07a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 07d: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 080: bipush 11
      // 082: aaload
      // 083: bipush 32
      // 085: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 088: ldc2_w -2546412928350770309
      // 08b: lxor
      // 08c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 08f: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 092: bipush 5
      // 093: aaload
      // 094: bipush 32
      // 096: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 099: ldc2_w 3085717179144782180
      // 09c: lxor
      // 09d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0a0: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 0a3: bipush 15
      // 0a5: aaload
      // 0a6: bipush 32
      // 0a8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ab: ldc2_w 3450423624810753997
      // 0ae: lxor
      // 0af: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0b2: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 0b5: bipush 14
      // 0b7: aaload
      // 0b8: bipush 32
      // 0ba: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0bd: ldc2_w -8259837106129757135
      // 0c0: lxor
      // 0c1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0c4: invokestatic com/nnpg/aliceclient/access/b/ol.i (DDDDDDDDD)I
      // 0c7: pop
      // 0c8: ldc_w 700258340
      // 0cb: i2l
      // 0cc: ldc_w -700258341
      // 0cf: i2l
      // 0d0: lxor
      // 0d1: l2i
      // 0d2: ldc2_w -416394486
      // 0d5: l2i
      // 0d6: ldc_w 416391316
      // 0d9: ixor
      // 0da: ldc2_w 184285321
      // 0dd: l2i
      // 0de: ldc_w 184285323
      // 0e1: ixor
      // 0e2: ldc2_w -464915024
      // 0e5: l2i
      // 0e6: ldc_w -464915024
      // 0e9: ixor
      // 0ea: ldc2_w -510524842
      // 0ed: l2i
      // 0ee: ldc_w -510524837
      // 0f1: ixor
      // 0f2: ldc_w 1952465215
      // 0f5: i2l
      // 0f6: ldc_w 1952465215
      // 0f9: i2l
      // 0fa: lxor
      // 0fb: l2i
      // 0fc: invokestatic com/nnpg/aliceclient/access/b/jn.B (IIIZII)[I
      // 0ff: pop
      // 100: aload 0
      // 101: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 106: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 10b: astore 2
      // 10c: aload 2
      // 10d: new java/lang/StringBuilder
      // 110: dup
      // 111: invokespecial java/lang/StringBuilder.<init> ()V
      // 114: aload 0
      // 115: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 11a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 11d: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 120: bipush 0
      // 121: aaload
      // 122: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 125: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 128: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 12b: bipush 1
      // 12c: aaload
      // 12d: ldc_w 1018810959
      // 130: i2l
      // 131: ldc_w 1018810959
      // 134: i2l
      // 135: lxor
      // 136: l2i
      // 137: anewarray 25
      // 13a: invokestatic java/nio/file/Files.createTempFile (Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 13d: astore 3
      // 13e: goto 377
      // 141: aload 3
      // 142: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 145: aload 3
      // 146: aload 1
      // 147: invokestatic com/nnpg/aliceclient/access/b/sa.g (Ljava/nio/file/Path;[B)V
      // 14a: goto 3a5
      // 14d: aload 3
      // 14e: aload 0
      // 14f: ldc_w -1977403348
      // 152: i2l
      // 153: ldc_w -1977403348
      // 156: i2l
      // 157: lxor
      // 158: l2i
      // 159: anewarray 457
      // 15c: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 15f: pop
      // 160: goto 3c1
      // 163: goto 3e4
      // 166: astore 4
      // 168: ldc2_w 18665477
      // 16b: l2i
      // 16c: ldc_w 18665477
      // 16f: ixor
      // 170: istore 5
      // 172: goto 402
      // 175: aload 3
      // 176: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 179: pop
      // 17a: iload 5
      // 17c: ireturn
      // 17d: aload 0
      // 17e: invokestatic com/nnpg/aliceclient/access/b/sa.b (Ljava/nio/file/Path;)V
      // 181: ldc_w 2133649910
      // 184: i2l
      // 185: ldc_w 2133649911
      // 188: i2l
      // 189: lxor
      // 18a: l2i
      // 18b: istore 4
      // 18d: goto 42c
      // 190: aload 3
      // 191: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 194: pop
      // 195: iload 4
      // 197: ireturn
      // 198: astore 6
      // 19a: goto 46e
      // 19d: nop
      // 19e: invokestatic com/nnpg/aliceclient/bridge/builtin/SafeWalkBridge.beginAutoJump ()V
      // 1a1: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 1a4: bipush 3
      // 1a5: aaload
      // 1a6: bipush 32
      // 1a8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1ab: ldc2_w 7398359757467016478
      // 1ae: lxor
      // 1af: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1b2: ldc_w -849385371
      // 1b5: i2l
      // 1b6: ldc_w -849381756
      // 1b9: i2l
      // 1ba: lxor
      // 1bb: l2i
      // 1bc: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 1bf: bipush 17
      // 1c1: aaload
      // 1c2: bipush 32
      // 1c4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 1c7: ldc2_w -1806801088793428556
      // 1ca: lxor
      // 1cb: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 1ce: invokestatic com/nnpg/aliceclient/access/b/x.k (DID)Z
      // 1d1: pop
      // 1d2: aload 3
      // 1d3: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 1d6: pop
      // 1d7: aload 6
      // 1d9: athrow
      // 1da: iload 7
      // 1dc: tableswitch -220 -146653180 -146653179 -220 -441
      // 1f4: iload 7
      // 1f6: tableswitch -181 -1328321664 -1328321660 -181 154 -147 -169 -121
      // 218: iload 7
      // 21a: tableswitch -180 1892306130 1892306131 -180 121
      // 230: iload 7
      // 232: tableswitch -189 -1019273256 -1019273255 275 -189
      // 248: iload 7
      // 24a: tableswitch -186 -131303046 -131303045 -186 259
      // 260: iload 7
      // 262: tableswitch -202 508792667 508792668 273 -202
      // 278: iload 7
      // 27a: tableswitch -168 -203505928 -203505927 -221 -168
      // 290: nop
      // 291: aconst_null
      // 292: athrow
      // 293: nop
      // 294: ldc_w 533848888
      // 297: i2l
      // 298: ldc_w 533848888
      // 29b: i2l
      // 29c: lxor
      // 29d: l2i
      // 29e: ldc_w -1939201754
      // 2a1: i2l
      // 2a2: ldc_w -1939201753
      // 2a5: i2l
      // 2a6: lxor
      // 2a7: l2i
      // 2a8: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 2ab: bipush 7
      // 2ad: aaload
      // 2ae: bipush 32
      // 2b0: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2b3: ldc2_w 6359368330599485992
      // 2b6: lxor
      // 2b7: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2ba: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 2bd: bipush 16
      // 2bf: aaload
      // 2c0: bipush 32
      // 2c2: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2c5: ldc2_w -2239274613268618598
      // 2c8: lxor
      // 2c9: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2cc: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 2cf: bipush 6
      // 2d1: aaload
      // 2d2: bipush 32
      // 2d4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2d7: ldc2_w 7076976146244356426
      // 2da: lxor
      // 2db: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2de: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 2e1: bipush 9
      // 2e3: aaload
      // 2e4: bipush 32
      // 2e6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2e9: ldc2_w -7021002124328835993
      // 2ec: lxor
      // 2ed: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 2f0: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 2f3: bipush 12
      // 2f5: aaload
      // 2f6: bipush 32
      // 2f8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 2fb: ldc2_w -4372628973962879494
      // 2fe: lxor
      // 2ff: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 302: getstatic com/nnpg/aliceclient/access/b/sa.c [Ljava/lang/String;
      // 305: bipush 4
      // 306: aaload
      // 307: bipush 32
      // 309: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 30c: ldc2_w 8940414439983512435
      // 30f: lxor
      // 310: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 313: invokestatic com/nnpg/aliceclient/access/b/cg.h (IZDDDDDD)Ljava/lang/Boolean;
      // 316: pop
      // 317: ldc_w 503869277
      // 31a: i2l
      // 31b: ldc_w -1767595466
      // 31e: i2l
      // 31f: lxor
      // 320: l2i
      // 321: ldc2_w 1817271360
      // 324: l2i
      // 325: ldc_w -1801524432
      // 328: ixor
      // 329: isub
      // 32a: ldc_w 698370946
      // 32d: i2l
      // 32e: ldc_w 698370953
      // 331: i2l
      // 332: lxor
      // 333: l2i
      // 334: idiv
      // 335: ldc_w 423856101
      // 338: i2l
      // 339: ldc_w -1967298749
      // 33c: i2l
      // 33d: lxor
      // 33e: l2i
      // 33f: iadd
      // 340: istore 7
      // 342: goto 218
      // 345: nop
      // 346: invokestatic com/nnpg/aliceclient/utils/PathManagers.getPathManager ()Lcom/nnpg/aliceclient/utils/PathManagers$PathManager;
      // 349: pop
      // 34a: goto 175
      // 34d: nop
      // 34e: ldc_w -522249128
      // 351: i2l
      // 352: ldc_w 522249127
      // 355: i2l
      // 356: lxor
      // 357: l2i
      // 358: ldc2_w -745533789
      // 35b: l2i
      // 35c: ldc_w -745533789
      // 35f: ixor
      // 360: ldc2_w 538444405
      // 363: l2i
      // 364: ldc_w 538444404
      // 367: ixor
      // 368: invokestatic com/nnpg/aliceclient/access/b/bB.j (IIZ)Ljava/lang/Boolean;
      // 36b: pop
      // 36c: invokestatic com/nnpg/aliceclient/access/b/tj.a ()Z
      // 36f: pop
      // 370: goto 190
      // 373: nop
      // 374: pop
      // 375: aconst_null
      // 376: athrow
      // 377: ldc2_w 1997694095
      // 37a: l2i
      // 37b: ldc_w 1112977520
      // 37e: ixor
      // 37f: ldc_w -1226625714
      // 382: i2l
      // 383: ldc_w -135302376
      // 386: i2l
      // 387: lxor
      // 388: l2i
      // 389: iadd
      // 38a: ldc_w 842114837
      // 38d: i2l
      // 38e: ldc_w -903975043
      // 391: i2l
      // 392: lxor
      // 393: l2i
      // 394: ixor
      // 395: ldc_w -1113442756
      // 398: i2l
      // 399: ldc_w -2096126335
      // 39c: i2l
      // 39d: lxor
      // 39e: l2i
      // 39f: ixor
      // 3a0: istore 7
      // 3a2: goto 1f4
      // 3a5: ldc2_w 1904123169
      // 3a8: l2i
      // 3a9: ldc_w -105455017
      // 3ac: ixor
      // 3ad: istore 7
      // 3af: iload 7
      // 3b1: ldc2_w 967154096
      // 3b4: l2i
      // 3b5: ldc_w -1179747403
      // 3b8: ixor
      // 3b9: invokestatic com/nnpg/aliceclient/access/b/pU.l (II)I
      // 3bc: istore 7
      // 3be: goto 1f4
      // 3c1: ldc2_w 1350624037
      // 3c4: l2i
      // 3c5: ldc_w -531244761
      // 3c8: ixor
      // 3c9: ldc_w -1490019706
      // 3cc: i2l
      // 3cd: ldc_w -710087577
      // 3d0: i2l
      // 3d1: lxor
      // 3d2: l2i
      // 3d3: invokestatic java/lang/Math.max (II)I
      // 3d6: ldc2_w 328985952
      // 3d9: l2i
      // 3da: ldc_w 766351809
      // 3dd: ixor
      // 3de: iadd
      // 3df: istore 7
      // 3e1: goto 1f4
      // 3e4: ldc_w -1996085257
      // 3e7: i2l
      // 3e8: ldc_w 1369418931
      // 3eb: i2l
      // 3ec: lxor
      // 3ed: l2i
      // 3ee: istore 7
      // 3f0: iload 7
      // 3f2: ldc2_w 2028333956
      // 3f5: l2i
      // 3f6: ldc_w -480849153
      // 3f9: ixor
      // 3fa: invokestatic com/nnpg/aliceclient/access/b/pU.m (II)I
      // 3fd: istore 7
      // 3ff: goto 1f4
      // 402: ldc2_w -1324936208
      // 405: l2i
      // 406: ldc_w 291005925
      // 409: ixor
      // 40a: ldc_w -2044804686
      // 40d: i2l
      // 40e: ldc_w -554241365
      // 411: i2l
      // 412: lxor
      // 413: l2i
      // 414: imul
      // 415: ldc2_w 1053759759
      // 418: l2i
      // 419: ldc_w 1279089138
      // 41c: ixor
      // 41d: iadd
      // 41e: ldc2_w 379838790
      // 421: l2i
      // 422: ldc_w -1907489131
      // 425: ixor
      // 426: ixor
      // 427: istore 7
      // 429: goto 230
      // 42c: ldc_w -2046502238
      // 42f: i2l
      // 430: ldc_w -1457974916
      // 433: i2l
      // 434: lxor
      // 435: l2i
      // 436: ldc_w -1893691325
      // 439: i2l
      // 43a: ldc_w -1999410820
      // 43d: i2l
      // 43e: lxor
      // 43f: l2i
      // 440: imul
      // 441: ldc_w -583152787
      // 444: i2l
      // 445: ldc_w 903121420
      // 448: i2l
      // 449: lxor
      // 44a: l2i
      // 44b: iadd
      // 44c: ldc2_w 212127490
      // 44f: l2i
      // 450: ldc_w 212127498
      // 453: ixor
      // 454: idiv
      // 455: ldc_w -1835830190
      // 458: i2l
      // 459: ldc_w -1835830187
      // 45c: i2l
      // 45d: lxor
      // 45e: l2i
      // 45f: idiv
      // 460: ldc2_w -824386596
      // 463: l2i
      // 464: ldc_w -956573617
      // 467: ixor
      // 468: isub
      // 469: istore 7
      // 46b: goto 248
      // 46e: ldc_w 1846716118
      // 471: i2l
      // 472: ldc_w -1867906074
      // 475: i2l
      // 476: lxor
      // 477: l2i
      // 478: istore 7
      // 47a: iload 7
      // 47c: ldc2_w -1993358692
      // 47f: l2i
      // 480: ldc_w -329532895
      // 483: ixor
      // 484: invokestatic com/nnpg/aliceclient/access/b/pU.n (II)I
      // 487: istore 7
      // 489: goto 278
      // 48c: ldc_w 1421369650
      // 48f: i2l
      // 490: ldc_w -1168719056
      // 493: i2l
      // 494: lxor
      // 495: l2i
      // 496: istore 7
      // 498: iload 7
      // 49a: ldc2_w -2122447329
      // 49d: l2i
      // 49e: ldc_w 1432242529
      // 4a1: ixor
      // 4a2: invokestatic com/nnpg/aliceclient/access/b/pU.o (II)I
      // 4a5: istore 7
      // 4a7: goto 218
      // 4aa: ldc2_w -754005063
      // 4ad: l2i
      // 4ae: ldc_w -317710453
      // 4b1: ixor
      // 4b2: ldc2_w -32863736
      // 4b5: l2i
      // 4b6: ldc_w -1420865944
      // 4b9: ixor
      // 4ba: iadd
      // 4bb: ldc_w 510485347
      // 4be: i2l
      // 4bf: ldc_w -1822788435
      // 4c2: i2l
      // 4c3: lxor
      // 4c4: l2i
      // 4c5: ixor
      // 4c6: istore 7
      // 4c8: goto 260
      // try (158 -> 170): 516 java/nio/file/FileAlreadyExistsException
      // try (152 -> 178): 531 null
      // try (183 -> 193): 531 null
      // try (198 -> 200): 531 null
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void g(Path var0, byte[] var1) throws IOException {
      int var5 = 1567446024;
      var5 = pU.F(var5, -1445037271);

      while (true) {
         switch (var5) {
            case -1943554207:
            default:
               OpenOption[] var10001 = new OpenOption[2];
               var10001[0] = StandardOpenOption.WRITE;
               var10001[1] = StandardOpenOption.TRUNCATE_EXISTING;
               FileChannel var2 = FileChannel.open(var0, var10001);
               var5 = -1211112946;
               var5 = pU.x(var5, -1611203480);

               while (true) {
                  switch (var5) {
                     case -1395968641:
                        gT.a();
                        var5 = -127823697
                           - (-328784010)
                           + (-295226986);
                        break;
                     case -1395968640:
                     default:
                        Throwable var10000;
                        label111: {
                           ByteBuffer var3;
                           try {
                              var3 = ByteBuffer.wrap(var1);
                           } catch (Throwable var10) {
                              var10000 = var10;
                              var5 = -1471224704;
                              var5 = pU.D(var5, 1158390672);
                              break label111;
                           }

                           var5 = Math.max((1336131045) / 6, -620475374)
                              ^ -1050031636
                              ^ 2127269199;

                           label90:
                           while (true) {
                              switch (var5) {
                                 case -1293438893:
                                    ul.a();
                                    sO.a();
                                    var5 = 522617472 - (-446280870);
                                    break;
                                 case -1293438892:
                                    try {
                                       var2.write(var3);
                                    } catch (Throwable var8) {
                                       var10000 = var8;
                                       var5 = -1471224704;
                                       var5 = pU.D(var5, 1158390672);
                                       break label90;
                                    }

                                    var5 = 1336131045;
                                    var5 = pU.A(var5, -865015009);
                                    break;
                                 case -1293438891:
                                    var2.close();
                                    var5 = ((-2084075846) + -500524444)
                                             / 6
                                             / (11)
                                          - (-2077093991)
                                       ^ -809570860;
                                    break;
                                 case -1293438890:
                                    return;
                                 case -1293438889:
                                    try {
                                       var2.force((boolean)((int)551249591L ^ true));
                                    } catch (Throwable var7) {
                                       var10000 = var7;
                                       var5 = -1471224704;
                                       var5 = pU.D(var5, 1158390672);
                                       break label90;
                                    }

                                    var5 = Math.max(
                                          (-1593909276 - (636194791)) * (614256173)
                                             ^ 1464674370,
                                          -542493338
                                       )
                                       + -1992023266;
                                    break;
                                 case -1293438888:
                                 default:
                                    label87: {
                                       try {
                                          if (!var3.hasRemaining()) {
                                             break label87;
                                          }
                                       } catch (Throwable var9) {
                                          var10000 = var9;
                                          var5 = -1471224704;
                                          var5 = pU.D(var5, 1158390672);
                                          break label90;
                                       }

                                       var5 = 466157539;
                                       var5 = pU.z(var5, 195980030);
                                       break;
                                    }

                                    var5 = 969007733;
                                    var5 = pU.y(var5, -707368439);
                                    break;
                                 case -1293438887:
                                    if (var2 != null) {
                                       var5 = -2059993840;
                                       var5 = pU.B(var5, -466607450);
                                    } else {
                                       var5 = ((-2084075846) + (-500524444))
                                                / (6)
                                                / 11
                                             - -2077093991
                                          ^ -809570860;
                                    }
                              }
                           }
                        }

                        while (true) {
                           switch (var5) {
                              case -1504622341:
                              default:
                                 Throwable var11 = var10000;
                                 if (var2 != null) {
                                    var5 = (-1199510218) / 2 + -769046249;
                                 } else {
                                    var5 = 657229742 ^ -1901932403 ^ 132638864;
                                 }

                                 label66:
                                 while (true) {
                                    switch (var5) {
                                       case -1368801360:
                                          py.z(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("91vg72vkm82j9", 32) ^ 5828228667052132969L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5n1cvuhajfgd2", 32) ^ 1983167082677125538L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eo4m62gte78r1", 32) ^ 6044611440074269537L),
                                             -14924,
                                             16,
                                             -1
                                          );
                                          mj.g(
                                             0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3a8g1er3gavp3", 32) ^ 779687295145312035L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3le0pd32kteto", 32) ^ 380582106290371512L),
                                             -1.0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a1e4ofq3cc1n4", 32) ^ -2242343470259370268L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("pcqgtha1hjq3", 32) ^ 3693885095327354691L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("23p0lql0gsp4e", 32) ^ 2442100903605331086L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("49ijt9ocachbe", 32) ^ 355359194983318894L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("91pa594f0ekoa", 32) ^ -3405771037860211958L)
                                          );
                                          var5 = 399531380;
                                          var5 = pU.w(var5, 773243607);
                                          break;
                                       case -1368801359:
                                          var5 = 657229742;
                                          var5 = pU.C(var5, -531411708);
                                          break;
                                       case -1368801358:
                                       default:
                                          try {
                                             var2.close();
                                          } catch (Throwable var6) {
                                             var5 = -752234977;
                                             var5 = pU.E(var5, -388301871);

                                             while (true) {
                                                switch (var5) {
                                                   case 16783858:
                                                      bR.n(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("2g72jtt0mj90f", 32) ^ -7499526992418986993L),
                                                         4
                                                      );
                                                      XrayBridge.setShaderPack((boolean)(0));
                                                      var5 = (1186242126) * (418547313)
                                                         ^ 1329380332
                                                         ^ 1470462226;
                                                      break;
                                                   case 16783859:
                                                   default:
                                                      var11.addSuppressed(var6);
                                                      var5 = 657229742 ^ -1901932403 ^ 132638864;
                                                      continue label66;
                                                }
                                             }
                                          }

                                          var5 = Math.max(-509451711 * (727273413), -64071526)
                                             + (-1304729833);
                                          break;
                                       case -1368801357:
                                          throw var11;
                                    }
                                 }
                              case -1504622340:
                                 sY.b();
                                 kx.q(
                                    4,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9c9nceqdmrtna", 32) ^ 3010353395101726442L),
                                    100,
                                    4,
                                    0
                                 );
                                 var5 = (-266965428) + -1812317287 - (-646977272);
                           }
                        }
                  }
               }
            case -1943554206:
               vS.t(
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7plphhlb634d9", 32) ^ -4384481229112503895L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9mgd17p5j1tf", 32) ^ -5415001265587779665L)
               );
               var5 = 1431850193;
               var5 = pU.v(var5, -1057760534);
         }
      }
   }

}
