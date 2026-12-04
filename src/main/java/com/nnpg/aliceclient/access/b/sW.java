package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.builtin.OptimizationBridge;
import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.event.events.DoItemUseEvent;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.hud.BossBars;
import com.nnpg.aliceclient.render.Render2DContext;
import com.nnpg.aliceclient.utils.ReportOnce;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.util.math.BlockPos;

public final class sW {
   public static final int a = 6;
   public static final int b = 1;
   public static final long c = 10000L;
   public static final long d = 500L;
   public static final long e = 500L;
   public static final long f = 2000L;
   public static final long g = 60000L;
   public static final long h = 600000L;
   private Path i;
   private String j;
   private long k;
   private long l;
   private long m;
   private List<io> n = List.of();
   private List<pg> o = List.of();
   private final Map<BlockPos, pg> p = new LinkedHashMap<>();
   private final Map<String, Entry<BlockPos, Long>> q = new HashMap<>();
   private boolean r;
   private final int[] s = new int[1];
public void a(String var1, String var2) {
      int var4 = (1208492888 + 1303612677)
            / 4
            * (168051867)
            * -1184899671
         + (-1116411474);

      while (true) {
         switch (var4) {
            case 586796403:
               if (var2 == null) {
                  var4 = -837871096;
                  var4 = ex.c(var4, -610037479);
               } else {
                  var4 = (Math.max(178384146, -1924199123) ^ 590531641)
                     + (-946917289)
                     - -836205554;
               }
               break;
            case 586796405:
               this.p();
               return;
            case 586796406:
            default:
               if (var1 != null) {
                  var4 = 1785437490;
                  var4 = ex.b(var4, 380315351);
               } else {
                  var4 = -837871096;
                  var4 = ex.a(var4, -1573642591);
               }
               break;
            case 586796407:
               ly.E(
                  Double.longBitsToDouble(Long.parseUnsignedLong("an2hppk8agc8a", 32) ^ -1474302375099879158L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9fsft8ud1smbr", 32) ^ -2906795075497469573L),
                  (boolean)((int)-396603810L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d7j119ajfhtqq", 32) ^ 1427677686389077850L)
               );
            case 586796404:
               Path var3 = E(var1);
               if (var3.equals(this.i)) {
                  var4 = -687165824 + (-1212509968);
               } else {
                  var4 = -266745216;
                  var4 = ex.d(var4, 682841734);
               }

               while (true) {
                  switch (var4) {
                     case -1899675792:
                     default:
                        if (var2.equals(this.j)) {
                           var4 = (-701603990) * (-1030298653)
                              + -880964491
                              - (-2104629758);
                        } else {
                           var4 = -266745216;
                           var4 = ex.e(var4, -1604258479);
                        }
                        break;
                     case -1899675791:
                        return;
                     case -1899675790:
                        this.p();
                        this.i = var3;
                        this.j = var2;
                        return;
                     case -1899675789:
                        throw null;
                  }
               }
         }
      }
   }

   public String b() {
      return this.j;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void c(BlockPos var1, BlockPos var2, Supplier<Map<String, Integer>> var3, long var4) {
      int var7 = 1732800370;
      var7 = ex.U(var7, 723208002);

      while (true) {
         RuntimeException var10000;
         label151: {
            label150:
            while (true) {
               IOException var44;
               switch (var7) {
                  case 1659458725:
                     return;
                  case 1659458726:
                     var7 = Math.max(128088843, -531440985) * (569040241)
                        + (-588610102);
                     continue;
                  case 1659458727:
                     try {
                        this.d(var4);
                        this.e(".stock", A(this.p.values()));
                        this.r = (boolean)(0);
                     } catch (IOException var18) {
                        var44 = var18;
                        var7 = Math.max(
                              (-465580131) + (-1468584917) - -837413938 - -1519015698,
                              -1826471582
                           )
                           ^ -1019332693;
                        break;
                     } catch (RuntimeException var19) {
                        var10000 = var19;
                        var7 = 451994079 + -1391147408;
                        switch (var7) {
                           case -939153330:
                              break label150;
                           case -939153329:
                           default:
                              break label151;
                        }
                     }

                     var7 = 170210834 / (11) / (6) ^ 1657671329;
                     continue;
                  case 1659458728:
                  default:
                     if (this.i != null) {
                        var7 = 1282464310;
                        var7 = ex.J(var7, -981891970);
                     } else {
                        var7 = (-1069019037) * -1185110967 / (10)
                           - -2073285798
                           + (-1062337400)
                           + 464589486;
                     }
                     continue;
                  case 1659458729:
                     try {
                        this.s[0] = 0;
                     } catch (IOException var16) {
                        var44 = var16;
                        var7 = Math.max(
                              (-465580131) + (-1468584917) - -837413938 - -1519015698,
                              -1826471582
                           )
                           ^ -1019332693;
                        break;
                     } catch (RuntimeException var17) {
                        var10000 = var17;
                        var7 = 451994079 + -1391147408;
                        switch (var7) {
                           case -939153330:
                              break label150;
                           case -939153329:
                           default:
                              break label151;
                        }
                     }

                     var7 = -505234302 / (7) - -1731635054;
                     continue;
                  case 1659458730:
                     if (var4 - this.k < (Long.parseUnsignedLong("a0gn5lg4mivgn", 32) ^ -6898699152123133981L)) {
                        var7 = -1069019037;
                        var7 = ex.M(var7, 1026084538);
                     } else {
                        var7 = Math.max(1133894630, -35936136) / 6
                           ^ -1483783581
                           ^ -836390296;
                     }
                     continue;
                  case 1659458731:
                     throw null;
                  case 1659458732:
                     if (var1 != null) {
                        var7 = 2121387805;
                        var7 = ex.L(var7, 48471017);
                     } else {
                        var7 = -1069019037;
                        var7 = ex.K(var7, -1453146481);
                     }
                     continue;
                  case 1659458733:
                     this.k = var4;
                     var7 = Math.max(1033900610, 532058788) ^ 1598637805;
                     continue;
                  case 1659458734:
                     return;
                  case 1659458735:
                     label160: {
                        String var10001;
                        BlockPos var10002;
                        BlockPos var10003;
                        long var10004;
                        label138: {
                           label137: {
                              try {
                                 Files.createDirectories(this.i);
                                 var45 = this;
                                 var10001 = ".txt";
                                 var10002 = var1;
                                 var10003 = var2;
                                 var10004 = var4;
                                 if (var3 != null) {
                                    break label137;
                                 }
                              } catch (IOException var14) {
                                 var44 = var14;
                                 var7 = Math.max(
                                       (-465580131) + (-1468584917) - -837413938 - -1519015698,
                                       -1826471582
                                    )
                                    ^ -1019332693;
                                 break label160;
                              } catch (RuntimeException var15) {
                                 var10000 = var15;
                                 var7 = 451994079 + -1391147408;
                                 switch (var7) {
                                    case -939153330:
                                       break label150;
                                    case -939153329:
                                    default:
                                       break label151;
                                 }
                              }

                              var7 = -825874201;
                              var7 = ex.N(var7, -921712065);
                              break label138;
                           }

                           var7 = Math.max(-885546277, 2075945717) - (-748508429)
                              ^ -451222953
                              ^ 1105268485;
                        }

                        Map var10005;
                        switch (var7) {
                           case 211955023:
                              rX.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1p8og81tu5f0o", 32) ^ 6675196941835615256L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("et67imp3uvi7b", 32) ^ -3352663057872467733L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ab6nbh9mijcv1", 32) ^ 1908096371914290145L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3jmbj5s3tsubt", 32) ^ -8779359352749393539L)
                              );
                           case 211955022:
                           default:
                              try {
                                 var10005 = Map.of();
                              } catch (IOException var12) {
                                 var44 = var12;
                                 var7 = Math.max(
                                       (-465580131) + (-1468584917) - -837413938 - -1519015698,
                                       -1826471582
                                    )
                                    ^ -1019332693;
                                 break label160;
                              } catch (RuntimeException var13) {
                                 var10000 = var13;
                                 var7 = 451994079 + -1391147408;
                                 switch (var7) {
                                    case -939153330:
                                       break label150;
                                    case -939153329:
                                    default:
                                       break label151;
                                 }
                              }

                              var7 = (-861557757 + -288818141 ^ 1728765204)
                                 - 1103889787;
                              break;
                           case 211955024:
                              try {
                                 var10005 = (Map)var3.get();
                              } catch (IOException var10) {
                                 var44 = var10;
                                 var7 = Math.max(
                                       (-465580131) + (-1468584917) - -837413938 - -1519015698,
                                       -1826471582
                                    )
                                    ^ -1019332693;
                                 break label160;
                              } catch (RuntimeException var11) {
                                 var10000 = var11;
                                 var7 = 451994079 + -1391147408;
                                 switch (var7) {
                                    case -939153330:
                                       break label150;
                                    case -939153329:
                                    default:
                                       break label151;
                                 }
                              }

                              var7 = -861557757;
                              var7 = ex.O(var7, -814234773);
                        }

                        label129:
                        while (true) {
                           switch (var7) {
                              case -1701285961:
                              default:
                                 label118: {
                                    try {
                                       var45.e(var10001, y(var10002, var10003, var10004, var10005));
                                       if (!this.r) {
                                          break label118;
                                       }
                                    } catch (IOException var8) {
                                       var44 = var8;
                                       var7 = Math.max(
                                             (-465580131) + (-1468584917) - -837413938 - -1519015698,
                                             -1826471582
                                          )
                                          ^ -1019332693;
                                       break label129;
                                    } catch (RuntimeException var9) {
                                       var10000 = var9;
                                       var7 = 451994079 + -1391147408;
                                       switch (var7) {
                                          case -939153330:
                                             break label150;
                                          case -939153329:
                                          default:
                                             break label151;
                                       }
                                    }

                                    var7 = -1041118097;
                                    var7 = ex.Q(var7, 863581297);
                                    continue label150;
                                 }

                                 var7 = 170210834;
                                 var7 = ex.P(var7, 1761085481);
                                 continue label150;
                              case -1701285960:
                                 aq.d(-5, (boolean)(1));
                                 var7 = Math.max(
                                       Math.max(1533160506, 1686418405) * (931780409),
                                       1232077396
                                    )
                                    - -539326944;
                           }
                        }
                     }
               }

               while (true) {
                  switch (var7) {
                     case -636155738:
                        x.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("ag4l8gfr98hb4", 32) ^ -6335816441025772188L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e48otfgdmmeom", 32) ^ -2462592152368366826L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("30qsgirbjfnc6", 32) ^ 8100727332286225798L)
                        );
                        ba.c();
                        var7 = -1064306192;
                        var7 = ex.I(var7, -1830183634);
                        break;
                     case -636155737:
                     default:
                        IOException var20 = var44;
                        if (uf.a(var20, this.s)) {
                           var7 = 913201208;
                           var7 = ex.S(var7, -1052281820);
                        } else {
                           var7 = 1515113376;
                           var7 = ex.R(var7, 808640134);
                        }

                        while (true) {
                           switch (var7) {
                              case -902707699:
                              default:
                                 ReportOnce.report("AutoBuild team claim write", var20);
                                 var7 = (1515113376 + (469770206))
                                       / 11
                                       * 545639641
                                    ^ 495667749;
                                 break;
                              case -902707698:
                                 rb.a();
                                 return;
                              case -902707697:
                                 var7 = Math.max(128088843, -531440985) * 569040241
                                    + (-588610102);
                                 continue label150;
                           }
                        }
                  }
               }
            }

            jA.h(Float.intBitsToFloat(1073741824), -8);
         }

         RuntimeException var6 = var10000;
         ReportOnce.report("AutoBuild team claim write", var6);
         var7 = 128088843;
         var7 = ex.T(var7, 480903600);
      }
   }

   private void d(long var1) {
      int var9 = 986686897 * 64141151 * 1848483971 / (2) / 16
         + (-1225979207);
      int var3;
      switch (var9) {
         case -1198109491:
         default:
            var3 = this.p.size();
            if (var3 > 0) {
               var9 = -1586108321
                  - 404069538
                  + -224807892
                  + -402176217
                  + -653756911;
            } else {
               var9 = (-683019758 - (-1671777499) - -1342176375)
                     * 1080274211
                  + (-1685714316);
            }
            break;
         case -1198109490:
            kz.j(
               Double.longBitsToDouble(Long.parseUnsignedLong("et45ulgsje5d2", 32) ^ -1256294649132804702L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4l4hh1ven8jtd", 32) ^ 761725231188692909L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8cqtd1vvgnp9i", 32) ^ -4149032347476695758L),
               Double.longBitsToDouble(Long.parseUnsignedLong("784e1sarhqrgv", 32) ^ -3755507434771354081L),
               Double.longBitsToDouble(Long.parseUnsignedLong("aemb8mq85csm8", 32) ^ -6387959463133416760L),
               Double.longBitsToDouble(Long.parseUnsignedLong("13kr2sjgn2ph3", 32) ^ 3324609685103928867L)
            );
            return;
      }

      label75:
      while (true) {
         switch (var9) {
            case 1024048414:
               ArrayList var4 = new ArrayList(var3);
               long[] var5 = new long[var3];
               int var6 = 0;
               Iterator var7 = this.p.entrySet().iterator();
               var9 = -1847820448 - 1891971735 ^ -448722943;

               while (true) {
                  switch (var9) {
                     case -1000979257:
                        Entry var11 = (Entry)var7.next();
                        var4.add((BlockPos)var11.getKey());
                        var5[var6++] = ((pg)var11.getValue()).c();
                        var9 = -1847820448;
                        var9 = ex.C(var9, 1771681057);
                        break;
                     case -1000979256:
                     default:
                        if (var7.hasNext()) {
                           var9 = 450768259;
                           var9 = ex.B(var9, -1468044460);
                        } else {
                           var9 = Math.max(
                                 1971188810
                                    + -1310548149
                                    + (958406515)
                                    + -571373892,
                                 218790126
                              )
                              ^ -98271986;
                        }
                        break;
                     case -1000979255:
                        uw.g(
                           Float.intBitsToFloat(-1090519040),
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1065353216)
                        );
                        ki.b(Float.intBitsToFloat(0));
                        return;
                     case -1000979254:
                        byte[] var10 = com.nnpg.aliceclient.access.b.p.m(var5, var1, Long.parseUnsignedLong("367rd2b7u41gh", 32) ^ 3683782947777487313L);
                        if (var10 != null) {
                           var9 = Math.max(
                                 871594825 / 3 ^ -1083631639 ^ -1854120437,
                                 -626211756
                              )
                              + (1890567371);
                           switch (var9) {
                              case -1342954044:
                                 af.e();
                                 fI.p(
                                    (boolean)(0),
                                    (boolean)(1),
                                    (boolean)((int)590273188L ^ true),
                                    Long.parseUnsignedLong("1jc98f01hv7cn", 32) ^ 1851305417739574677L,
                                    (boolean)(0),
                                    Long.parseUnsignedLong("f76aoejbp4540", 32) ^ -893585792200207231L,
                                    Long.parseUnsignedLong("9gv827ai6nu59", 32) ^ -7458802956965774527L
                                 );
                                 return;
                              case -1342954043:
                              default:
                                 int var8 = 0;
                                 var9 = 1601865644;
                                 var9 = ex.E(var9, 23064600);

                                 while (true) {
                                    switch (var9) {
                                       case 651944935:
                                       default:
                                          if (var8 < var3) {
                                             var9 = -502337213 - (-1749447757) ^ 1821279867;
                                          } else {
                                             var9 = (1411673355 ^ 1729001773 ^ 1838462225)
                                                + (-937606478);
                                          }
                                          break;
                                       case 651944936:
                                          tV.a();
                                          var9 = -1776080267;
                                          var9 = ex.y(var9, 1344068184);
                                          break;
                                       case 651944937:
                                          return;
                                       case 651944938:
                                          this.p.remove(var4.get(var8));
                                          var9 = (-1149983517) - (-330860713) - (-1471067744);
                                          break;
                                       case 651944939:
                                          if (var10[var8] == 0) {
                                             var9 = (-297099499) * -8557021 ^ 437528117;
                                          } else {
                                             var9 = -1149983517;
                                             var9 = ex.F(var9, -379795514);
                                          }
                                          break;
                                       case 651944940:
                                          var8++;
                                          var9 = (1601865644 + (-1201620773) ^ -1888156331)
                                             + -1909613035;
                                    }
                                 }
                           }
                        }

                        var9 = -2089586800;
                        var9 = ex.D(var9, 1508949663);
                        continue label75;
                  }
               }
            case 1024048415:
               if (com.nnpg.aliceclient.access.b.p.a()) {
                  var9 = (1247851071) * 2086492009 * (1468031689) - 1678761393;
               } else {
                  var9 = -2089586800;
                  var9 = ex.A(var9, 536968560);
               }
               break;
            case 1024048416:
               this.p
                  .values()
                  .removeIf(
                     var2 -> (boolean)(var1 - var2.c() > (Long.parseUnsignedLong("73emocu0plkh4", 32) ^ 8195100411021227492L)
                        ? 1
                        : 0)
                  );
               return;
            case 1024048418:
               mD.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("941bnith1936b", 32) ^ 3307180993442778315L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("euqcm6s7ldpv8", 32) ^ -3415533679159089176L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dv3an554q3qfe", 32) ^ 6952809234570537454L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8n8ajm7jh2shu", 32) ^ 3769886386636812862L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("51qvl19cqdplc", 32) ^ 8001758587756406444L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7iqh8vja4ek9e", 32) ^ -5090711362430611154L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dq05is6vbup35", 32) ^ 7129394892765095013L)
               );
               uz.i(
                  (boolean)((int)1860677432L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1voqltfc9s552", 32) ^ -6912086531643665246L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8bfmqnch1852v", 32) ^ -4207810404558826401L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1dqpmi3ca4jq8", 32) ^ -6261350861190836408L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("css3na89od3pu", 32) ^ 8178668117703429950L)
               );
            case 1024048417:
            default:
               if (var3 <= (16384)) {
                  var9 = 684116553 * (429822977) / (12) ^ 1012475951;
               } else {
                  var9 = -2089586800;
                  var9 = ex.z(var9, 1958244288);
               }
         }
      }
   }

   private void e(String var1, String var2) throws IOException {
      Path var3 = this.i.resolve(F(this.j) + var1);
      Path var4 = this.i.resolve(F(this.j) + var1 + ".tmp");
      Files.writeString(var4, var2, StandardCharsets.UTF_8);
      uf.b(var4, var3);
   }

   public void f(BlockPos var1, List<String> var2, long var3) {
      int var5 = -47759171;
      var5 = ex.aU(var5, -447122381);

      while (true) {
         switch (var5) {
            case -2043275301:
               if (var1 != null) {
                  var5 = 1451006905;
                  var5 = ex.aS(var5, -364673000);
               } else {
                  var5 = -887671997;
                  var5 = ex.aR(var5, 2048784100);
               }
               break;
            case -2043275300:
            default:
               if (this.i != null) {
                  var5 = Math.max(
                        1192984063 / 9 * (165377419) * -1164866461,
                        1249854625
                     )
                     - -317198755;
               } else {
                  var5 = -887671997;
                  var5 = ex.aQ(var5, -1766428661);
               }
               break;
            case -2043275299:
               return;
            case -2043275298:
               if (var2 == null) {
                  var5 = -887671997;
                  var5 = ex.aT(var5, -1354423316);
               } else {
                  var5 = (1477534165) / (8) + 2067000229;
               }
               break;
            case -2043275297:
               this.p.remove(var1);
               this.p.put(var1.toImmutable(), new pg(this.j, var1.toImmutable(), var3, List.copyOf(var2)));
               this.r = (boolean)(1);
               return;
            case -2043275296:
               throw null;
         }
      }
   }

   public List<io> g(long var1) {
      int var7 = 2145926602 - (1696146200) - -1128765758;

      while (true) {
         switch (var7) {
            case 1578546158:
               if (var1 - this.l < (Long.parseUnsignedLong("45mi6707ueu27", 32) ^ 4817239958025107891L)) {
                  var7 = 1075972977;
                  var7 = ex.cm(var7, 283803991);
               } else {
                  var7 = -910116692;
                  var7 = ex.cl(var7, -15945461);
               }
               break;
            case 1578546159:
               return List.of();
            case 1578546160:
            default:
               if (this.i == null) {
                  var7 = -1341916566;
                  var7 = ex.ck(var7, 933825995);
               } else {
                  var7 = -2108280087 / (12) + 1754236165;
               }
               break;
            case 1578546161:
               throw null;
            case 1578546162:
               this.l = var1;
               ArrayList var3 = new ArrayList();
               Iterator var4 = this.n(".txt").iterator();
               var7 = (655830997) - (1225667175) - (-1482452841);

               label47:
               while (true) {
                  io var6;
                  switch (var7) {
                     case 912616662:
                        List var8 = h(var3, var1);
                        this.n = i(var8, this.q, var1);
                        return this.n;
                     case 912616663:
                     default:
                        if (var4.hasNext()) {
                           var7 = -634438593;
                           var7 = ex.co(var7, 1295755294);
                        } else {
                           var7 = 1928621077;
                           var7 = ex.cn(var7, 1242768812);
                        }
                        continue;
                     case 912616664:
                        Entry var5 = (Entry)var4.next();
                        var6 = z((String)var5.getKey(), (String)var5.getValue());
                        if (var6 != null) {
                           var7 = -1680262977;
                           var7 = ex.cp(var7, 320274912);
                        } else {
                           var7 = Math.max(
                                 Math.max(-1280449921 * 414077847, -666535356)
                                    - (-1020294800),
                                 -1596941135
                              )
                              ^ 208897384;
                        }
                        break;
                     case 912616665:
                        uL.v(
                           -1,
                           0,
                           10,
                           -1,
                           2,
                           -1,
                           1
                        );
                        bi.s(
                           6,
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("1c6v37229iq1", 32) ^ 4557888124656864065L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("edd92hjf8jlon", 32) ^ 6432585631192962839L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("510vhnr94uh95", 32) ^ 1214548851404260645L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("89vhg0qmqpagk", 32) ^ -4264856041878148588L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3idsj7ttc0jlf", 32) ^ 4122925884732624559L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ebt0040dl2beb", 32) ^ 2728618562130357707L)
                        );
                        var7 = -970552795;
                        var7 = ex.ci(var7, -693606323);
                        continue;
                  }

                  while (true) {
                     switch (var7) {
                        case 2136062224:
                           hQ.a();
                           var7 = -1028503019;
                           var7 = ex.cj(var7, -104499804);
                           break;
                        case 2136062225:
                           var7 = 655830997;
                           var7 = ex.cr(var7, -358201989);
                           continue label47;
                        case 2136062226:
                        default:
                           var3.add(var6);
                           var7 = -1280449921;
                           var7 = ex.cq(var7, 137781761);
                     }
                  }
               }
            case 1578546163:
               return this.n;
         }
      }
   }

   private static List<io> h(List<io> var0, long var1) {
      int var8 = 733800451;
      var8 = ex.t(var8, 1224770204);
      int var3;
      switch (var8) {
         case -2073665175:
         default:
            var3 = var0.size();
            if (var3 > 0) {
               var8 = -604698622;
               var8 = ex.g(var8, -1273302919);
            } else {
               var8 = -1799841413;
               var8 = ex.f(var8, -1151624107);
            }
            break;
         case -2073665174:
            throw null;
      }

      label108:
      while (true) {
         switch (var8) {
            case 1035649483:
            default:
               if (var3 <= 16384) {
                  var8 = (2049647292) * (-1374158097) - (812655544);
               } else {
                  var8 = (Math.max(-1799841413, -1697052349) ^ -1486786611)
                        + 234350614
                        - 4886000
                     ^ 1994326393;
               }
               break;
            case 1035649484:
               if (com.nnpg.aliceclient.access.b.p.a()) {
                  var8 = 342263111;
                  var8 = ex.i(var8, -1544375253);
               } else {
                  var8 = -1799841413;
                  var8 = ex.h(var8, 288739344);
               }
               break;
            case 1035649485:
               ArrayList var9 = new ArrayList(var3);
               Iterator var11 = var0.iterator();
               var8 = -669705173 / (11)
                  + (-1950701942)
                  - -1796954142
                  + -1670733695;

               label98:
               while (true) {
                  io var12;
                  switch (var8) {
                     case -1885363783:
                     default:
                        if (var11.hasNext()) {
                           var8 = Math.max(214988584 + (-1699580532), 566609580)
                                 - (-1685977632)
                              ^ 165437814;
                        } else {
                           var8 = -43885765;
                           var8 = ex.r(var8, -1147344640);
                        }
                        continue;
                     case -1885363781:
                        an.l();
                     case -1885363782:
                        var12 = (io)var11.next();
                        if (var1 - var12.d() <= (Long.parseUnsignedLong("72uac9o3kulm6", 32) ^ 8176650496481653206L)) {
                           var8 = (
                                 Math.max((1289429027) + (-834360836), -1966753152) - 1995228230
                                    ^ 1407907180
                              )
                              + -90838572;
                        } else {
                           var8 = ((-31513202) - 345966328) * (217358949)
                              + -1869554342;
                        }
                        break;
                     case -1885363780:
                        return var9;
                  }

                  while (true) {
                     switch (var8) {
                        case -227550585:
                           ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("b7e9ir5u5qhqs", 32) ^ -892501241473710244L));
                           iO.m(
                              Double.longBitsToDouble(Long.parseUnsignedLong("2o7a79651ck6n", 32) ^ 7798342610943627479L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("c43ics1bfpeu2", 32) ^ -9075231672689181758L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("98fv8vbucedtl", 32) ^ -6061870408737015883L)
                           );
                           var8 = Math.max(
                                    (1020211414 - (836238403)) * (2017564569),
                                    1626924428
                                 )
                                 / 16
                              ^ 1643082713;
                           break;
                        case -227550584:
                           var8 = -669705173 / (11)
                              + -1950701942
                              - (-1796954142)
                              + (-1670733695);
                           continue label98;
                        case -227550583:
                        default:
                           var9.add(var12);
                           var8 = -31513202;
                           var8 = ex.s(var8, 977020280);
                     }
                  }
               }
            case 1035649486:
               long[] var4 = new long[var3];
               int var5 = 0;
               var8 = ((543986637) * 1466661705 ^ -1879656746) / (13)
                  ^ 183695848;

               while (true) {
                  switch (var8) {
                     case 210737677:
                     default:
                        if (var5 < var3) {
                           var8 = (
                                 (162160149) - (-851205684) + (1308413216)
                                    ^ -1186117806
                              )
                              - (647967787);
                        } else {
                           var8 = -3782431;
                           var8 = ex.j(var8, -400359954);
                        }
                        break;
                     case 210737678:
                        qa.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3250ct36todeg", 32) ^ -8150375231608048176L),
                           14,
                           (boolean)(0)
                        );
                        eM.k(
                           Double.longBitsToDouble(Long.parseUnsignedLong("fcouc0bosn25j", 32) ^ 5301805499363854515L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("asr07rh6r00i6", 32) ^ -1266628752420371898L)
                        );
                     case 210737680:
                        var4[var5] = ((io)var0.get(var5)).d();
                        var5++;
                        var8 = 543986637;
                        var8 = ex.k(var8, -1431299495);
                        break;
                     case 210737679:
                        byte[] var10 = com.nnpg.aliceclient.access.b.p.m(var4, var1, Long.parseUnsignedLong("diciej7tcnpng", 32) ^ -2796085995399036448L);
                        if (var10 != null) {
                           var8 = -763715724;
                           var8 = ex.l(var8, 1591437559);
                           switch (var8) {
                              case 626046531:
                                 py.k(16, -1);
                                 return uC.e(1000, 0);
                              case 626046532:
                              default:
                                 ArrayList var6 = new ArrayList(var3);
                                 int var7 = 0;
                                 var8 = (-175367329 - -840238734) / (11)
                                       + -2046934847
                                    ^ 551535669;

                                 while (true) {
                                    switch (var8) {
                                       case -1454944867:
                                       default:
                                          if (var7 < var3) {
                                             var8 = -1580494019;
                                             var8 = ex.n(var8, 1279883061);
                                          } else {
                                             var8 = 1418196102;
                                             var8 = ex.m(var8, -606065898);
                                          }
                                          break;
                                       case -1454944865:
                                          if (var10[var7] != 0) {
                                             var8 = -543916991;
                                             var8 = ex.p(var8, -111958229);
                                          } else {
                                             var8 = 1451897604;
                                             var8 = ex.o(var8, 1281785618);
                                          }
                                          break;
                                       case -1454944864:
                                          var6.add((io)var0.get(var7));
                                          var8 = 1451897604;
                                          var8 = ex.q(var8, -1952363142);
                                          break;
                                       case -1454944863:
                                          kN.o(2);
                                          dz.t(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("35vqbj5dv4pcl", 32) ^ -8282318067666360939L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("cda8gl1hu40u7", 32) ^ 8744038466932835271L),
                                             16
                                          );
                                       case -1454944866:
                                          var7++;
                                          var8 = ((-175367329) - -840238734) / 11
                                                + (-2046934847)
                                             ^ 551535669;
                                          break;
                                       case -1454944862:
                                          return var6;
                                    }
                                 }
                           }
                        }

                        var8 = (Math.max(-1799841413, -1697052349) ^ -1486786611)
                              + (234350614)
                              - 4886000
                           ^ 1994326393;
                        continue label108;
                  }
               }
            case 1035649487:
               iQ.m(
                  (boolean)((int)-1788792084L ^ true),
                  127,
                  (boolean)(0),
                  5,
                  16
               );
               nJ.e(-1);
               var8 = Math.max(-103629418, 2081947988) * (-793917877) / 6
                  + (233610854)
                  - (-1997873302);
         }
      }
   }

   public static List<io> i(List<io> var0, Map<String, Entry<BlockPos, Long>> var1, long var2) {
      int var6 = 2132337396;
      var6 = ex.ak(var6, -1560021433);
      switch (var6) {
         case 1357469057:
         default:
            int var4 = var0.size();
            if (var4 <= 4096) {
               var6 = 1827200175;
               var6 = ex.ai(var6, 736980176);
            } else {
               var6 = Math.max(
                        Math.max(-2080425357, 1939622093) - 538995507, 548319077
                     )
                     * 682030311
                  + 1311735833;
            }
            break;
         case 1357469058:
            return null;
      }

      while (true) {
         switch (var6) {
            case 1946631692:
               throw null;
            case 1946631693:
               List var5 = j(var0, var1, var2);
               if (var5 != null) {
                  var6 = Math.max((-2117277783) / 9, 13037281)
                     + 1872187969
                     + (-1055299053);

                  while (true) {
                     switch (var6) {
                        case 829926197:
                        default:
                           return var5;
                        case 829926198:
                           ai.m(7, -1);
                           var6 = 1449085526 - (-345359958) ^ 907480336;
                     }
                  }
               }

               var6 = Math.max(
                        Math.max(-2080425357, 1939622093) - (538995507),
                        548319077
                     )
                     * 682030311
                  + (1311735833);
               break;
            case 1946631694:
            default:
               if (com.nnpg.aliceclient.access.b.p.a()) {
                  var6 = Math.max(
                           Math.max(1641808028, 1592404025) + 1090466140,
                           2139042679
                        )
                        * (2001506401)
                     + -7483914;
               } else {
                  var6 = -2080425357;
                  var6 = ex.aj(var6, -1394475339);
               }
               break;
            case 1946631695:
               return k(var0, var1, var2);
         }
      }
   }

   private static List<io> j(List<io> var0, Map<String, Entry<BlockPos, Long>> var1, long var2) {
      int var22 = -25952022;
      var22 = ex.df(var22, -180905221);
      switch (var22) {
         case 283966573:
         default:
            int var4 = var0.size();
            if (var4 == 0) {
               var22 = 1734562092;
               var22 = ex.cG(var22, -1776827361);
            } else {
               var22 = 2033025609 ^ -1393547994 ^ -1137020392;
            }

            switch (var22) {
               case 1776801144:
               default:
                  var1.clear();
                  return List.of();
               case 1776801145:
                  nV.j(4, -1, Long.parseUnsignedLong("9hnkavlfjbm9j", 32) ^ -7431349514286016201L);
                  kN.k(127, 1, 11, -5172);
               case 1776801143:
                  LinkedHashMap var5 = new LinkedHashMap();
                  ArrayList var6 = new ArrayList(var4);
                  int[] var7 = new int[var4];
                  byte[] var8 = new byte[var4];
                  int[] var9 = new int[var4 * 3];
                  int var10 = 0;
                  var22 = ((-452169808) / (16) + 1724600622) / 13
                     - -1866554526;

                  label192:
                  while (true) {
                     io var24;
                     String var25;
                     Integer var26;
                     switch (var22) {
                        case 1997042217:
                           var24 = (io)var0.get(var10);
                           var25 = var24.a();
                           var26 = (Integer)var5.get(var25);
                           if (var26 == null) {
                              var22 = (1805587893) + -1398722112 + (820986062);
                           } else {
                              var22 = 393288670;
                              var22 = ex.cI(var22, 20991148);
                           }
                           break;
                        case 1997042218:
                           var10 = var6.size();
                           byte[] var11 = new byte[var10];
                           int[] var12 = new int[var10 * 3];
                           long[] var13 = new long[var10];
                           int var14 = 0;
                           var22 = 212636797
                              + (694204574)
                              + (-429686864)
                              - 1214916699;

                           label180:
                           while (true) {
                              Entry var15;
                              switch (var22) {
                                 case -737762195:
                                    byte[] var27 = com.nnpg.aliceclient.access.b.p.n(var7, var8, var9, var11, var12, var13, var2);
                                    if (var27 == null) {
                                       var22 = -1586768846;
                                       var22 = ex.cT(var22, 2061686685);
                                    } else {
                                       var22 = Math.max(
                                             Math.max((-2040834247) / 12, 1397661040)
                                                * (-1218211507),
                                             1319254406
                                          )
                                          ^ -1271708909;
                                    }

                                    while (true) {
                                       switch (var22) {
                                          case -91129196:
                                             oh.a();
                                             var22 = -353431561;
                                             var22 = ex.cE(var22, -631636442);
                                             break;
                                          case -91129195:
                                             var1.keySet().retainAll(var5.keySet());
                                             int var29 = 0;
                                             var22 = 1400095875
                                                   / 15
                                                   * 1778768211
                                                   * (1916500309)
                                                   * -812882273
                                                + 376825727;

                                             label168:
                                             while (true) {
                                                String var33;
                                                switch (var22) {
                                                   case 237152603:
                                                      throw null;
                                                   case 237152604:
                                                   default:
                                                      if (var29 < var10) {
                                                         var22 = (
                                                                  Math.max(2097475089, 921856230)
                                                                        - (1823013443)
                                                                     ^ 1635692513
                                                               )
                                                               * (-1381983905)
                                                            - (-1556962540);
                                                      } else {
                                                         var22 = (
                                                               (-1260486363 ^ 1571785978 ^ -610331470)
                                                                     / (12)
                                                                  ^ -646574963
                                                            )
                                                            - (-819600075);
                                                      }
                                                      continue;
                                                   case 237152605:
                                                      var33 = (String)var6.get(var29);
                                                      if (var11[var29] == 0) {
                                                         var22 = 243996769 - (116003369);
                                                      } else {
                                                         var22 = (-1817889824) / (16)
                                                               - 1960629102
                                                            ^ -1756863294
                                                            ^ 347348267;
                                                      }
                                                      break;
                                                   case 237152606:
                                                      ArrayList var30 = new ArrayList(var4);
                                                      int var32 = 0;
                                                      var22 = 121948183;
                                                      var22 = ex.da(var22, -1562874821);

                                                      label154:
                                                      while (true) {
                                                         io var34;
                                                         switch (var22) {
                                                            case -1790710547:
                                                               return List.copyOf(var30);
                                                            case -1790710546:
                                                               var34 = (io)var0.get(var32);
                                                               if (var34.c() != null) {
                                                                  var22 = -453540833;
                                                                  var22 = ex.dc(var22, -150314221);
                                                               } else {
                                                                  var22 = -1739262727
                                                                        - (1782695568)
                                                                     ^ -810574616;
                                                               }
                                                               break;
                                                            case -1790710545:
                                                            default:
                                                               if (var32 < var4) {
                                                                  var22 = 1420432706;
                                                                  var22 = ex.db(var22, 2029128162);
                                                               } else {
                                                                  var22 = Math.max(
                                                                           Math.max(-980307083, 53630283),
                                                                           -1791759922
                                                                        )
                                                                        - 1903606865
                                                                     ^ 83391511;
                                                               }
                                                               continue;
                                                            case -1790710544:
                                                               uL.j(
                                                                  4846,
                                                                  1,
                                                                  Float.intBitsToFloat(1073741824)
                                                               );
                                                               var22 = 982242328;
                                                               var22 = ex.cF(var22, -1700937861);
                                                               continue;
                                                         }

                                                         while (true) {
                                                            switch (var22) {
                                                               case -507727232:
                                                                  throw null;
                                                               case -507727231:
                                                                  var30.add(var34);
                                                                  var22 = Math.max(
                                                                        (459603340)
                                                                           / (14)
                                                                           * (979811669),
                                                                        -138335555
                                                                     )
                                                                     + 2131685809;
                                                                  break;
                                                               case -507727230:
                                                                  var30.add(new io(var34.a(), var34.b(), null, var34.d(), var34.e()));
                                                                  var22 = 459603340;
                                                                  var22 = ex.de(var22, -728969659);
                                                                  break;
                                                               case -507727229:
                                                                  var32++;
                                                                  var22 = (
                                                                        (Math.max(121948183, 106750941) ^ 1092401804)
                                                                              - (1958633218)
                                                                           ^ 1166651500
                                                                     )
                                                                     - (-19941626);
                                                                  continue label154;
                                                               case -507727228:
                                                               default:
                                                                  if (var27[var32] != 0) {
                                                                     var22 = 247514096;
                                                                     var22 = ex.dd(var22, 957372811);
                                                                  } else {
                                                                     var22 = (
                                                                              (197773569) / 10
                                                                                 ^ 1620892770
                                                                           )
                                                                           - 1486079507
                                                                        ^ -392042599;
                                                                  }
                                                            }
                                                         }
                                                      }
                                                }

                                                label166:
                                                while (true) {
                                                   BlockPos var18;
                                                   long var19;
                                                   Entry var21;
                                                   switch (var22) {
                                                      case 127993400:
                                                      default:
                                                         var1.remove(var33);
                                                         var22 = 2038875245;
                                                         var22 = ex.cU(var22, -932577714);
                                                         continue;
                                                      case 127993402:
                                                         bB.c(5);
                                                         br.p(1, 0);
                                                      case 127993401:
                                                         int var35 = var29 * (3);
                                                         var18 = new BlockPos(
                                                            var12[var35],
                                                            var12[var35 + 1],
                                                            var12[var35 + 2]
                                                         );
                                                         var19 = var13[var29];
                                                         var21 = (Entry)var1.get(var33);
                                                         if (var21 != null) {
                                                            var22 = 1207216697;
                                                            var22 = ex.cV(var22, -722823825);
                                                         } else {
                                                            var22 = (-1274962150 + -1207450594 + (-276930913))
                                                                  * -694726851
                                                                  / (5)
                                                               - 1889915094;
                                                         }
                                                         break;
                                                      case 127993403:
                                                         var29++;
                                                         var22 = 1400095875;
                                                         var22 = ex.cZ(var22, 1010619023);
                                                         continue label168;
                                                   }

                                                   while (true) {
                                                      switch (var22) {
                                                         case -2091300195:
                                                            var1.put(var33, Map.entry(var18, var19));
                                                            var22 = 2038875245;
                                                            var22 = ex.cY(var22, -1066955640);
                                                            continue label166;
                                                         case -2091300194:
                                                         default:
                                                            if (((BlockPos)var21.getKey()).equals(var18)) {
                                                               var22 = Math.max(
                                                                     (1951681157) + (-1058810845),
                                                                     -1648851553
                                                                  )
                                                                  ^ -1235135480;
                                                            } else {
                                                               var22 = -1274962150;
                                                               var22 = ex.cW(var22, 902245924);
                                                            }
                                                            break;
                                                         case -2091300193:
                                                            throw null;
                                                         case -2091300192:
                                                            if ((Long)var21.getValue() == var19) {
                                                               var22 = (
                                                                     ((2038875245) - (-1823446484))
                                                                           * 878358333
                                                                        ^ -2035872968
                                                                  )
                                                                  + -1882715402;
                                                               continue label166;
                                                            }

                                                            var22 = -1274962150;
                                                            var22 = ex.cX(var22, 72785793);
                                                      }
                                                   }
                                                }
                                             }
                                          case -91129194:
                                          default:
                                             return null;
                                       }
                                    }
                                 case -737762194:
                                    var15 = (Entry)var1.get(var6.get(var14));
                                    if (var15 != null) {
                                       var22 = -1590169444;
                                       var22 = ex.cN(var22, -159743916);
                                    } else {
                                       var22 = Math.max((-853217243) - 496546029, 728078124)
                                          - -363807418
                                          - (672273179);
                                    }
                                    break;
                                 case -737762193:
                                    py.C(5, -1);
                                    var22 = -1126669418 - -725266144;
                                    continue;
                                 case -737762192:
                                 default:
                                    if (var14 < var10) {
                                       var22 = -842917948 + (105155754);
                                    } else {
                                       var22 = -1104618847;
                                       var22 = ex.cM(var22, -1316628598);
                                    }
                                    continue;
                              }

                              while (true) {
                                 switch (var22) {
                                    case 419612361:
                                    default:
                                       if (var15.getKey() != null) {
                                          var22 = -10575870;
                                          var22 = ex.cP(var22, -761367296);
                                       } else {
                                          var22 = -853217243;
                                          var22 = ex.cO(var22, -681729535);
                                       }
                                       break;
                                    case 419612362:
                                       gn.B(-7, -8, 0);
                                       return gQ.l();
                                    case 419612363:
                                       var14++;
                                       var22 = 212636797;
                                       var22 = ex.cS(var22, 1240189129);
                                       continue label180;
                                    case 419612364:
                                       if (var15.getValue() != null) {
                                          var22 = 2081373807;
                                          var22 = ex.cR(var22, -2031442623);
                                       } else {
                                          var22 = -853217243;
                                          var22 = ex.cQ(var22, -581385421);
                                       }
                                       break;
                                    case 419612365:
                                       var11[var14] = (byte)(1);
                                       BlockPos var16 = (BlockPos)var15.getKey();
                                       int var17 = var14 * (3);
                                       var12[var17] = var16.getX();
                                       var12[var17 + 1] = var16.getY();
                                       var12[var17 + 2] = var16.getZ();
                                       var13[var14] = (Long)var15.getValue();
                                       var22 = Math.max((-853217243) - (496546029), 728078124)
                                          - (-363807418)
                                          - (672273179);
                                 }
                              }
                           }
                        case 1997042219:
                        default:
                           if (var10 < var4) {
                              var22 = -1946867680;
                              var22 = ex.cH(var22, 411232027);
                           } else {
                              var22 = (-266574626 - 869575846 + 404413468 ^ 1966038730)
                                 + -709187700;
                           }
                           continue;
                        case 1997042220:
                           cG.g();
                           var22 = 1257175932;
                           var22 = ex.cD(var22, 1639436398);
                           continue;
                     }

                     while (true) {
                        switch (var22) {
                           case 1227851843:
                           default:
                              var26 = var6.size();
                              var5.put(var25, var26);
                              var6.add(var25);
                              var22 = (393288670) - 1476428109 - (1983976013);
                              break;
                           case 1227851844:
                              var7[var10] = var26;
                              BlockPos var28 = var24.c();
                              if (var28 != null) {
                                 var22 = -1659218985;
                                 var22 = ex.cK(var22, 1236150735);
                              } else {
                                 var22 = 1779466985;
                                 var22 = ex.cJ(var22, -1723882472);
                              }

                              while (true) {
                                 switch (var22) {
                                    case -1663386717:
                                       throw null;
                                    case -1663386716:
                                       var10++;
                                       var22 = ((-452169808) / (16) + 1724600622)
                                             / 13
                                          - -1866554526;
                                       continue label192;
                                    case -1663386715:
                                    default:
                                       var8[var10] = (byte)(1);
                                       int var31 = var10 * 3;
                                       var9[var31] = var28.getX();
                                       var9[var31 + (1)] = var28.getY();
                                       var9[var31 + (2)] = var28.getZ();
                                       var22 = 1779466985;
                                       var22 = ex.cL(var22, -140522308);
                                 }
                              }
                           case 1227851845:
                              throw null;
                        }
                     }
                  }
            }
         case 283966574:
            vR.a();
            return null;
      }
   }

   private static List<io> k(List<io> var0, Map<String, Entry<BlockPos, Long>> var1, long var2) {
      int var9 = 826233473;
      var9 = ex.cC(var9, 446238787);
      switch (var9) {
         case -1677250208:
         default:
            ArrayList var4 = new ArrayList(var0.size());
            HashSet var5 = new HashSet();
            Iterator var6 = var0.iterator();
            var9 = -221935043 - 678245043 ^ 1664248968;

            label72:
            while (true) {
               io var7;
               switch (var9) {
                  case -1452655873:
                     var1.keySet().retainAll(var5);
                     return List.copyOf(var4);
                  case -1452655872:
                     var7 = (io)var6.next();
                     var5.add(var7.a());
                     if (var7.c() == null) {
                        var9 = (1543400737) / (14)
                           + (1492410405)
                           - 598699771
                           + 13399501;
                     } else {
                        var9 = 482870094;
                        var9 = ex.cw(var9, -1713802741);
                     }
                     break;
                  case -1452655871:
                     hv.b(1);
                     pq.s(-1);
                     var9 = Math.max(-1362455417, -451773669) + -1530971503;
                     continue;
                  case -1452655870:
                  default:
                     if (var6.hasNext()) {
                        var9 = 697658304;
                        var9 = ex.cv(var9, 798369055);
                     } else {
                        var9 = 648480468;
                        var9 = ex.cu(var9, -1687907097);
                     }
                     continue;
               }

               while (true) {
                  switch (var9) {
                     case 1017353044:
                     default:
                        var1.remove(var7.a());
                        var4.add(var7);
                        var9 = -384047334;
                        var9 = ex.cx(var9, -1655090682);
                        continue label72;
                     case 1017353045:
                        Entry var8 = (Entry)var1.get(var7.a());
                        if (var8 != null) {
                           var9 = (
                                    -2123502549
                                       - -1053296208
                                       - (72864159)
                                 )
                                 / 16
                              + -1414793406;
                        } else {
                           var9 = -795785267
                                 + (-885309145)
                                 - 1699848699
                                 - (-125288236)
                              ^ -809842720
                              ^ 1428273290;
                        }

                        while (true) {
                           switch (var9) {
                              case -1486235313:
                                 var8 = Map.entry(var7.c(), var2);
                                 var1.put(var7.a(), var8);
                                 var9 = 8873481;
                                 var9 = ex.cz(var9, 989576971);
                                 break;
                              case -1486235312:
                              default:
                                 if (!((BlockPos)var8.getKey()).equals(var7.c())) {
                                    var9 = -795785267;
                                    var9 = ex.cy(var9, 1136669493);
                                 } else {
                                    var9 = (
                                          Math.max(8873481 / 2, 1719092087) + -1646961181
                                             ^ -1010451520
                                       )
                                       + (-538919241);
                                 }
                                 break;
                              case -1486235311:
                                 if (var2 - (Long)var8.getValue() > (Long.parseUnsignedLong("n1up4h8gnm3u", 32) ^ 830871406274884126L)) {
                                    var9 = (-421407271) + 278615412 + 2132110532;
                                 } else {
                                    var9 = -270817229;
                                    var9 = ex.cA(var9, -650810660);
                                 }

                                 io var10001;
                                 switch (var9) {
                                    case 1989318672:
                                       var10001 = var7;
                                       var9 = 935901274;
                                       var9 = ex.cB(var9, 1127910282);
                                       break;
                                    case 1989318673:
                                    default:
                                       var10001 = new io(var7.a(), var7.b(), null, var7.d(), var7.e());
                                       var9 = Math.max(
                                             (935901274) / 6 / (11),
                                             167950300
                                          )
                                          + (-184295422);
                                       break;
                                    case 1989318674:
                                       return null;
                                 }

                                 while (true) {
                                    switch (var9) {
                                       case -16345123:
                                          Render2DContext.current();
                                          gt.a();
                                          var9 = 35659448;
                                          var9 = ex.ct(var9, 336405948);
                                          break;
                                       case -16345122:
                                       default:
                                          var4.add(var10001);
                                          var9 = -221935043 - (678245043)
                                             ^ 1664248968;
                                          continue label72;
                                    }
                                 }
                              case -1486235310:
                                 rj.i(
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(-1082130432),
                                    2,
                                    Float.intBitsToFloat(1073741824),
                                    1
                                 );
                                 var9 = 715981785 - (659019822)
                                    ^ 886378015
                                    ^ -265252449;
                           }
                        }
                     case 1017353046:
                        gM.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("b790q9pchdfsc", 32) ^ -865506629580832884L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("drgjsrfb7sdk", 32) ^ 499358490984444340L)
                        );
                        var9 = -781978174;
                        var9 = ex.cs(var9, -1613363287);
                  }
               }
            }
         case -1677250207:
            my.D(-1, Long.parseUnsignedLong("5bv278tilh48v", 32) ^ -6195905559323513120L);
            AutoTotemContract.module();
            return uC.d();
      }
   }

   public List<pg> l(long var1) {
      int var6 = (Math.max(-1988590968, -388148412) ^ 1481156603) + -1754297532
         ^ -1263031002;

      while (true) {
         switch (var6) {
            case -55431900:
               BossBars.pp$4f6e420d$minTop(
                  127, -1, 2, 31, 2
               );
            case -55431898:
               return this.o;
            case -55431899:
            default:
               if (this.i == null) {
                  var6 = -859941697;
                  var6 = ex.ae(var6, 1724679529);
               } else {
                  var6 = ((1550984600) - (-848966737)) * 1303489813
                     + (546941229)
                     + -2009485601;
               }
               break;
            case -55431897:
               return List.of();
            case -55431896:
               this.m = var1;
               ArrayList var3 = new ArrayList();
               Iterator var4 = this.n(".stock").iterator();
               var6 = -1458711767;
               var6 = ex.ag(var6, 1710731223);

               label33:
               while (true) {
                  switch (var6) {
                     case 327206405:
                     default:
                        if (var4.hasNext()) {
                           var6 = (
                                 342619449 / 16
                                    ^ 1941191764
                                    ^ -458725064
                              )
                              + 1438849316
                              + 660783780;
                        } else {
                           var6 = -1530739260;
                           var6 = ex.ah(var6, -1458394896);
                        }
                        break;
                     case 327206406:
                        break label33;
                     case 327206407:
                        Entry var5 = (Entry)var4.next();
                        var3.addAll(B((String)var5.getKey(), (String)var5.getValue()));
                        var6 = (
                                 (-1458711767) * 1703188753
                                    + (1682208598)
                                    + 866894178
                              )
                              * -673597099
                           + (-1987736448);
                        break;
                     case 327206408:
                        ow.v(-1, 2);
                        break label33;
                  }
               }

               this.o = m(var3, var1);
               return this.o;
            case -55431895:
               if (var1 - this.m < (Long.parseUnsignedLong("85ti90f0ceijo", 32) ^ -9009933724040082008L)) {
                  var6 = -617995364;
                  var6 = ex.af(var6, -1372661272);
               } else {
                  var6 = (
                           Math.max(343673901, -965833422) * -226489465
                              ^ -1474921277
                        )
                        * (-1431069771)
                     + 1397117520;
               }
         }
      }
   }

   private static List<pg> m(List<pg> var0, long var1) {
      int var8 = 490133807;
      var8 = ex.dD(var8, 367179532);
      int var3;
      switch (var8) {
         case -234766683:
            throw null;
         case -234766682:
         default:
            var3 = var0.size();
            if (var3 > 0) {
               var8 = -1477738789;
               var8 = ex.do(var8, 1195793610);
            } else {
               var8 = -352242857;
               var8 = ex.dn(var8, 1306084982);
            }
      }

      label106:
      while (true) {
         switch (var8) {
            case -296673449:
               ct.A(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f5t1enta96f2l", 32) ^ 5549612040119860309L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ij7mh4aili9l", 32) ^ 6419307912512588085L),
                  256,
                  2,
                  2,
                  0,
                  1,
                  -4,
                  8
               );
               rp.l(
                  (boolean)((int)-2138746129L ^ true),
                  (boolean)((int)-286722863L ^ true),
                  (boolean)((int)-66527803L ^ true),
                  (boolean)((int)-1502399587L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  true,
                  (boolean)(0),
                  (boolean)((int)1816640321L ^ true),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)-1179013702L ^ true)
               );
            case -296673450:
               long[] var9 = new long[var3];
               int var10 = 0;
               var8 = Math.max((-1474823039) / 5, -1227804450) - 143172622;

               while (true) {
                  switch (var8) {
                     case -438137230:
                        var9[var10] = ((pg)var0.get(var10)).c();
                        var10++;
                        var8 = Math.max(-1474823039 / 5, -1227804450)
                           - 143172622;
                        break;
                     case -438137229:
                     default:
                        if (var10 < var3) {
                           var8 = 941459636;
                           var8 = ex.dt(var8, -168291582);
                        } else {
                           var8 = Math.max(
                                 Math.max((873419417) / 7, -1803443294),
                                 1428989046
                              )
                              + -1867126273;
                        }
                        break;
                     case -438137228:
                        uw.g(
                           Float.intBitsToFloat(-1051721728),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1056964608),
                           Float.intBitsToFloat(1073741824)
                        );
                        var8 = Math.max(1357652585, 1828321970) + (230374779);
                        break;
                     case -438137227:
                        byte[] var11 = com.nnpg.aliceclient.access.b.p.m(var9, var1, Long.parseUnsignedLong("f2p46854mi73c", 32) ^ -1052568797935813716L);
                        if (var11 != null) {
                           var8 = 477465070 * -113887699 + -1297298354;
                           switch (var8) {
                              case 346177316:
                              default:
                                 ArrayList var12 = new ArrayList(var3);
                                 int var7 = 0;
                                 var8 = 1128161176;
                                 var8 = ex.dv(var8, 1294228305);

                                 while (true) {
                                    switch (var8) {
                                       case 1934702469:
                                          if (var11[var7] != 0) {
                                             var8 = -1733402564;
                                             var8 = ex.dy(var8, 88352624);
                                          } else {
                                             var8 = -512893194;
                                             var8 = ex.dx(var8, -843702046);
                                          }
                                          break;
                                       case 1934702470:
                                          var12.add((pg)var0.get(var7));
                                          var8 = -512893194;
                                          var8 = ex.dz(var8, -1879458604);
                                          break;
                                       case 1934702471:
                                          return List.copyOf(var12);
                                       case 1934702472:
                                          SkyBridge.fog(0);
                                          qN.g(
                                             100,
                                             2,
                                             -1.0,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5shgnedn3fgba", 32) ^ -2182531184876600982L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("469cle8nb3b26", 32) ^ 8995260148384640070L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("237233mmki99l", 32) ^ 7039200012320449845L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("66an4b1peespu", 32) ^ 6690911264948319038L),
                                             -0.5,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("c5dq2nnepf3tg", 32) ^ -196114675533377616L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("f1c5s1k1c2l3j", 32) ^ -5714861163066338189L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eje2ak77699og", 32) ^ -1605451208344688880L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("41qu78909a5lm", 32) ^ 58484407544387254L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3msa2uecfitat", 32) ^ -8898757774696417955L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8dvvvpdscoer2", 32) ^ 4116289833810017122L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8srdv8dl9a1an", 32) ^ 3575223975473907031L)
                                          );
                                          var8 = 1489858377
                                             + 694773068
                                             - (-1930171483);
                                          break;
                                       case 1934702473:
                                          var7++;
                                          var8 = 1128161176;
                                          var8 = ex.dA(var8, 1952428305);
                                          break;
                                       case 1934702474:
                                       default:
                                          if (var7 < var3) {
                                             var8 = -243530887;
                                             var8 = ex.dw(var8, -1451804940);
                                          } else {
                                             var8 = 245524314 / 11 + (1912382079);
                                          }
                                    }
                                 }
                              case 346177317:
                                 throw null;
                           }
                        }

                        var8 = -352242857;
                        var8 = ex.du(var8, -52928474);
                        continue label106;
                  }
               }
            case -296673448:
               if (com.nnpg.aliceclient.access.b.p.a()) {
                  var8 = -1071154516;
                  var8 = ex.ds(var8, -1388424326);
               } else {
                  var8 = -352242857;
                  var8 = ex.dr(var8, -586799627);
               }
               break;
            case -296673447:
            default:
               if (var3 <= (16384)) {
                  var8 = 26479823;
                  var8 = ex.dq(var8, -1467717478);
               } else {
                  var8 = -352242857;
                  var8 = ex.dp(var8, -1219485347);
               }
               break;
            case -296673446:
               ArrayList var4 = new ArrayList(var3);
               Iterator var5 = var0.iterator();
               var8 = -2049222783
                     * -28937581
                     / (13)
                     * -1187610789
                  + 217630905;

               label89:
               while (true) {
                  pg var6;
                  switch (var8) {
                     case -386415052:
                        throw null;
                     case -386415051:
                        return List.copyOf(var4);
                     case -386415050:
                        var6 = (pg)var5.next();
                        if (var1 - var6.c() <= (Long.parseUnsignedLong("72a1ha8lcnv4", 32) ^ 254806917323388964L)) {
                           var8 = (
                                    543806518 / 12
                                       + (743931753)
                                       - (-167537773)
                                 )
                                 / (5)
                              - 572466170;
                        } else {
                           var8 = 1167502605 / (7) - 547894910;
                        }
                        break;
                     case -386415049:
                     default:
                        if (var5.hasNext()) {
                           var8 = (-713330814 - (-2120798673)) / 14
                              - -1140459874
                              - 1627408342;
                        } else {
                           var8 = 2121708761;
                           var8 = ex.dB(var8, 867492439);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var8) {
                        case -381108824:
                           var8 = -2049222783
                                 * (-28937581)
                                 / (13)
                                 * -1187610789
                              + 217630905;
                           continue label89;
                        case -381108822:
                           uz.c(
                              3,
                              -3,
                              (boolean)((int)-493364300L ^ true),
                              0,
                              (boolean)((int)-399421022L ^ true),
                              10
                           );
                        case -381108823:
                        default:
                           var4.add(var6);
                           var8 = 1167502605;
                           var8 = ex.dC(var8, -929255421);
                     }
                  }
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private List<Entry<String, String>> n(String var1) {
      int var9 = -300671948;
      var9 = ex.bq(var9, 565473950);
      switch (var9) {
         case -8150077:
         default:
            ArrayList var2 = new ArrayList();
            if (!Files.isDirectory(this.i)) {
               var9 = ((1077176334) / (10) - (-1916954565)) / 13
                  ^ 655369018;
            } else {
               var9 = -716144567;
               var9 = ex.aX(var9, 990734007);
            }

            switch (var9) {
               case 777540660:
                  label197: {
                     IOException var10000;
                     label196: {
                        DirectoryStream var3;
                        try {
                           var3 = Files.newDirectoryStream(this.i, "*" + var1);
                        } catch (IOException | RuntimeException var28) {
                           var10000 = var28;
                           var9 = 1652698808;
                           var9 = ex.bp(var9, 1746120204);
                           break label196;
                        }

                        var9 = -1043835560;
                        var9 = ex.aY(var9, 231326295);
                        label192:
                        switch (var9) {
                           case -2094099241:
                           default:
                              label209: {
                                 Iterator var4;
                                 try {
                                    var4 = var3.iterator();
                                 } catch (Throwable var26) {
                                    var10000 = var26;
                                    var9 = Math.max(
                                          (2056906376) * 1710950109 + (1128553653),
                                          -831177720
                                       )
                                       - (1930760097);
                                    switch (var9) {
                                       case -238387076:
                                       default:
                                          break label209;
                                       case -238387075:
                                          throw null;
                                    }
                                 } catch (IOException | RuntimeException var27) {
                                    var10000 = var27;
                                    var9 = 1652698808;
                                    var9 = ex.bp(var9, 1746120204);
                                    break;
                                 }

                                 var9 = -1972801507;
                                 var9 = ex.aZ(var9, 148014238);

                                 label185:
                                 while (true) {
                                    switch (var9) {
                                       case -168144844:
                                       default:
                                          label182: {
                                             try {
                                                if (!var4.hasNext()) {
                                                   break label182;
                                                }
                                             } catch (Throwable var24) {
                                                var10000 = var24;
                                                var9 = Math.max(
                                                      (2056906376) * 1710950109 + (1128553653),
                                                      -831177720
                                                   )
                                                   - (1930760097);
                                                switch (var9) {
                                                   case -238387076:
                                                   default:
                                                      break label185;
                                                   case -238387075:
                                                      throw null;
                                                }
                                             } catch (IOException | RuntimeException var25) {
                                                var10000 = var25;
                                                var9 = 1652698808;
                                                var9 = ex.bp(var9, 1746120204);
                                                break label192;
                                             }

                                             var9 = (1218338690 * 628137009 - -1799741890)
                                                   / 11
                                                + 2129034415
                                                + (1841208350);
                                             break;
                                          }

                                          var9 = Math.max(-1334117508 ^ 1863538044, 977814970)
                                             + -1145959811;
                                          break;
                                       case -168144843:
                                          try {
                                             var3.close();
                                          } catch (IOException | RuntimeException var12) {
                                             var10000 = var12;
                                             var9 = 1652698808;
                                             var9 = ex.bp(var9, 1746120204);
                                             break label192;
                                          }

                                          var9 = 1164012381;
                                          var9 = ex.bg(var9, -2030899449);
                                          break;
                                       case -168144842:
                                          var9 = 260644163;
                                          var9 = ex.bm(var9, -1233938401);
                                          break label197;
                                       case -168144841:
                                          label172: {
                                             try {
                                                if (var3 == null) {
                                                   break label172;
                                                }
                                             } catch (IOException | RuntimeException var23) {
                                                var10000 = var23;
                                                var9 = 1652698808;
                                                var9 = ex.bp(var9, 1746120204);
                                                break label192;
                                             }

                                             var9 = 317988600;
                                             var9 = ex.bf(var9, -1824882040);
                                             break;
                                          }

                                          var9 = (1133129644 - 1884039088)
                                                / 15
                                             - (-727022895)
                                             - (845107108);
                                          break;
                                       case -168144840:
                                          return null;
                                       case -168144839:
                                          Path var5;
                                          String var7;
                                          label166: {
                                             label165: {
                                                try {
                                                   var5 = (Path)var4.next();
                                                   String var6 = var5.getFileName().toString();
                                                   var7 = var6.substring(0, var6.length() - var1.length());
                                                   if (!var7.equals(F(this.j))) {
                                                      break label165;
                                                   }
                                                } catch (Throwable var21) {
                                                   var10000 = var21;
                                                   var9 = Math.max(
                                                         (2056906376) * 1710950109 + (1128553653),
                                                         -831177720
                                                      )
                                                      - (1930760097);
                                                   switch (var9) {
                                                      case -238387076:
                                                      default:
                                                         break label185;
                                                      case -238387075:
                                                         throw null;
                                                   }
                                                } catch (IOException | RuntimeException var22) {
                                                   var10000 = var22;
                                                   var9 = 1652698808;
                                                   var9 = ex.bp(var9, 1746120204);
                                                   break label192;
                                                }

                                                var9 = -757725195;
                                                var9 = ex.bb(var9, -1962293431);
                                                break label166;
                                             }

                                             var9 = -1795360904;
                                             var9 = ex.ba(var9, -654332853);
                                          }

                                          label160:
                                          while (true) {
                                             switch (var9) {
                                                case -1741746648:
                                                   var9 = -1972801507 - -856056902 - -948599761;
                                                   continue label185;
                                                case -1741746647:
                                                default:
                                                   var9 = -1972801507;
                                                   var9 = ex.bc(var9, -591563486);
                                                   continue label185;
                                                case -1741746646:
                                                   try {
                                                      var2.add(Map.entry(var7, Files.readString(var5, StandardCharsets.UTF_8)));
                                                   } catch (IOException | RuntimeException var18) {
                                                      var9 = -330850232;
                                                      var9 = ex.bo(var9, 1245942205);

                                                      while (true) {
                                                         switch (var9) {
                                                            case -1675270482:
                                                               ed.p(14.0, Double.longBitsToDouble(Long.parseUnsignedLong("49o9nmj99k6pv", 32) ^ 351623495678565183L));
                                                               var9 = -1572397487;
                                                               var9 = ex.aV(var9, 954835430);
                                                               break;
                                                            case -1675270481:
                                                            default:
                                                               try {
                                                                  ;
                                                               } catch (Throwable var16) {
                                                                  var10000 = var16;
                                                                  var9 = Math.max(
                                                                        (2056906376) * 1710950109
                                                                           + (1128553653),
                                                                        -831177720
                                                                     )
                                                                     - (1930760097);
                                                                  switch (var9) {
                                                                     case -238387076:
                                                                     default:
                                                                        break label185;
                                                                     case -238387075:
                                                                        throw null;
                                                                  }
                                                               } catch (IOException | RuntimeException var17) {
                                                                  var10000 = var17;
                                                                  var9 = 1652698808;
                                                                  var9 = ex.bp(var9, 1746120204);
                                                                  break label192;
                                                               }

                                                               var9 = Math.max(
                                                                     Math.max(
                                                                        -2132876997 * 1893342871,
                                                                        1456568827
                                                                     ),
                                                                     1331454549
                                                                  )
                                                                  + 1096651821;
                                                               continue label160;
                                                         }
                                                      }
                                                   } catch (Throwable var19) {
                                                      var10000 = var19;
                                                      var9 = Math.max(
                                                            (2056906376) * 1710950109 + (1128553653),
                                                            -831177720
                                                         )
                                                         - (1930760097);
                                                      switch (var9) {
                                                         case -238387076:
                                                         default:
                                                            break label185;
                                                         case -238387075:
                                                            throw null;
                                                      }
                                                   } catch (IOException | RuntimeException var20) {
                                                      var10000 = var20;
                                                      var9 = 1652698808;
                                                      var9 = ex.bp(var9, 1746120204);
                                                      break label192;
                                                   }

                                                   var9 = 1654554179;
                                                   var9 = ex.bd(var9, 346034389);
                                                   break;
                                                case -1741746645:
                                                   return null;
                                                case -1741746644:
                                                   var9 = -2132876997;
                                                   var9 = ex.be(var9, -1551485799);
                                             }
                                          }
                                    }
                                 }
                              }

                              Throwable var30;
                              label130: {
                                 label129: {
                                    try {
                                       var30 = var10000;
                                       if (var3 == null) {
                                          break label129;
                                       }
                                    } catch (IOException | RuntimeException var15) {
                                       var10000 = var15;
                                       var9 = 1652698808;
                                       var9 = ex.bp(var9, 1746120204);
                                       break;
                                    }

                                    var9 = -588353085;
                                    var9 = ex.bi(var9, 1992882112);
                                    break label130;
                                 }

                                 var9 = 79258206;
                                 var9 = ex.bh(var9, 1395815783);
                              }

                              while (true) {
                                 switch (var9) {
                                    case -50383429:
                                       try {
                                          throw var30;
                                       } catch (IOException | RuntimeException var10) {
                                          var10000 = var10;
                                          var9 = 1652698808;
                                          var9 = ex.bp(var9, 1746120204);
                                          break label192;
                                       }
                                    case -50383428:
                                    default:
                                       try {
                                          var3.close();
                                       } catch (Throwable var13) {
                                          var10000 = var13;
                                          var9 = Math.max(-183048603 + -1366084475, -2005689536)
                                             - 1286618813
                                             + 689562716;
                                          switch (var9) {
                                             case -2146189175:
                                             default:
                                                try {
                                                   Throwable var31 = var10000;
                                                   var30.addSuppressed(var31);
                                                } catch (IOException | RuntimeException var11) {
                                                   var10000 = var11;
                                                   var9 = 1652698808;
                                                   var9 = ex.bp(var9, 1746120204);
                                                   break label192;
                                                }

                                                var9 = 79258206;
                                                var9 = ex.bl(var9, -52251844);
                                                continue;
                                             case -2146189174:
                                                sg.a();
                                                iC.i(
                                                   256,
                                                   9,
                                                   -1,
                                                   5,
                                                   127,
                                                   1000
                                                );
                                                return null;
                                          }
                                       } catch (IOException | RuntimeException var14) {
                                          var10000 = var14;
                                          var9 = 1652698808;
                                          var9 = ex.bp(var9, 1746120204);
                                          break label192;
                                       }

                                       var9 = -30509335;
                                       var9 = ex.bj(var9, -1498677073);
                                       break;
                                    case -50383427:
                                       var9 = 79258206;
                                       var9 = ex.bk(var9, -682061661);
                                       break;
                                    case -50383426:
                                       com.nnpg.aliceclient.access.b.t.d(-1);
                                       rp.o(-1);
                                       var9 = -82133520;
                                       var9 = ex.aW(var9, 112322784);
                                 }
                              }
                           case -2094099240:
                              return null;
                        }
                     }

                     label109:
                     while (true) {
                        switch (var9) {
                           case -535568128:
                           default:
                              IOException var29 = var10000;
                              ReportOnce.report("AutoBuild team claim read", var29);
                              var9 = 260644163;
                              var9 = ex.bn(var9, 441652643);
                              break label109;
                           case -535568127:
                              pk.c(2);
                              lo.l(2, -1, -1);
                              var9 = Math.max(-1342305790, -1481383922)
                                    * 2113769647
                                    / (14)
                                 + -1762274343;
                        }
                     }
                  }

                  switch (var9) {
                     case -1062913303:
                        throw null;
                     case -1062913302:
                     default:
                        return var2;
                  }
               case 777540661:
               default:
                  return var2;
               case 777540662:
                  ei.b(
                     Double.longBitsToDouble(Long.parseUnsignedLong("6v41q96por5cb", 32) ^ -5800572231833774709L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3pnjev56sapcm", 32) ^ 4386065104136136086L)
                  );
                  return null;
            }
         case -8150076:
            return null;
      }
   }

   public List<io> o() {
      return this.n;
   }

   public void p() {
      int var2 = -640275025;
      var2 = ex.x(var2, -1054769392);

      while (true) {
         switch (var2) {
            case -640487905:
               if (this.j != null) {
                  var2 = 534471094;
                  var2 = ex.v(var2, 1789041093);
               } else {
                  var2 = Math.max(-1679458140, -279473005) + (-361014895);
               }
               break;
            case -640487904:
               try {
                  Files.deleteIfExists(this.i.resolve(F(this.j) + ".txt"));
                  Files.deleteIfExists(this.i.resolve(F(this.j) + ".stock"));
               } catch (IOException | RuntimeException var3) {
                  var2 = Math.max(
                        Math.max(Math.max(-1397312872, -1515304007), 1722330637)
                           / (15),
                        -598422392
                     )
                     - 2072404875;
                  switch (var2) {
                     case -1957582833:
                     default:
                        ReportOnce.report("AutoBuild team claim release", var3);
                        var2 = -1679458140;
                        var2 = ex.w(var2, 1695771710);
                        continue;
                     case -1957582832:
                        I.values();
                        ai.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5uu8s8ert27f8", 32) ^ 6879560982957465064L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8m8aacg9ccii5", 32) ^ -5417467083077825979L),
                           -1,
                           1
                        );
                        return;
                  }
               }

               var2 = Math.max(1692296765, 1416570000) * (454729527)
                  - 956968320
                  + 1952661895;
               break;
            case -640487903:
            default:
               if (this.i != null) {
                  var2 = (1183355382) + (-1923288006) + (99444719);
               } else {
                  var2 = Math.max(-1679458140, -279473005) + (-361014895);
               }
               break;
            case -640487902:
               var2 = Math.max(-1679458140, -279473005) + -361014895;
               break;
            case -640487901:
               ed.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fqtjcdpcrg3t3", 32) ^ -4429733962264866909L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bv7b371d144mt", 32) ^ -9192582170712861987L)
               );
               fI.z(
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)794039007L ^ true),
                  1000,
                  Long.parseUnsignedLong("2ck0pufie12k", 32) ^ 86272972090180692L,
                  1,
                  Long.parseUnsignedLong("3f6hhp10t9urp", 32) ^ 4006569554667174779L,
                  Long.parseUnsignedLong("7ni6k87mauvhh", 32) ^ 8919612441616154163L,
                  0,
                  Long.parseUnsignedLong("e13hsveilh7aj", 32) ^ 2265806511012274860L
               );
               var2 = -1645122053;
               var2 = ex.u(var2, -1257047060);
               break;
            case -640487900:
               this.i = null;
               this.j = null;
               this.n = List.of();
               this.o = List.of();
               this.p.clear();
               this.q.clear();
               this.r = (boolean)(0);
               this.k = Long.parseUnsignedLong("api90guvsh520", 32) ^ -5996225661456837568L;
               this.l = Long.parseUnsignedLong("27ktcbrp8ng08", 32) ^ 2581596535209574408L;
               this.m = Long.parseUnsignedLong("4e4pcv15276mb", 32) ^ 5121486646157744843L;
               return;
         }
      }
   }

   public static boolean q(List<io> var0, BlockPos var1) {
      int var12 = Math.max(-2146511159, 178216418) + 270820761;

      label136:
      while (true) {
         int var2;
         switch (var12) {
            case 449037177:
               return (boolean)(0);
            case 449037178:
               if (var0.isEmpty()) {
                  var12 = -226396619;
                  var12 = ex.aG(var12, 1019584482);
               } else {
                  var12 = 1941133376;
                  var12 = ex.aF(var12, -2134270530);
               }
               continue;
            case 449037179:
            default:
               if (var1 != null) {
                  var12 = 441162019;
                  var12 = ex.aD(var12, -1085661219);
               } else {
                  var12 = 351722246 - (-2031684259) - 395105647
                     ^ 1816187715;
               }
               continue;
            case 449037180:
               if (var0 != null) {
                  var12 = (Math.max((-1687324915) / 4, -1442508665) - 1874714490 ^ -1385495047)
                     - (-1078806471);
               } else {
                  var12 = -226396619;
                  var12 = ex.aE(var12, 1941922728);
               }
               continue;
            case 449037181:
               break label136;
            case 449037182:
               var2 = var0.size();
               if (var2 <= (4096)) {
                  var12 = Math.max(-539616937, 393053934) ^ -2307721;
               } else {
                  var12 = -28626186 * 37406749 ^ -291390906;
               }
         }

         label134:
         while (true) {
            switch (var12) {
               case -391032937:
                  byte[] var13 = new byte[var2];
                  int[] var14 = new int[var2 * 3];
                  byte[] var5 = new byte[var2];
                  int[] var6 = new int[var2 * 3];
                  int var7 = 0;
                  var12 = -1910126826;
                  var12 = ex.aI(var12, -812574686);

                  label132:
                  while (true) {
                     io var8;
                     int var9;
                     BlockPos var10;
                     switch (var12) {
                        case 1588840322:
                           var8 = (io)var0.get(var7);
                           var9 = var7 * 3;
                           var10 = var8.b();
                           if (var10 != null) {
                              var12 = (
                                       Math.max(2136192038 - -298252101, -21890334)
                                          + (675481190)
                                    )
                                    * 818506677
                                 + -52552836;
                           } else {
                              var12 = Math.max((-953792678) - 1315996309, 742973233)
                                 - (126658914);
                           }
                           break;
                        case 1588840323:
                        default:
                           if (var7 < var2) {
                              var12 = Math.max(52974380, -1524935808) ^ 1570477230;
                           } else {
                              var12 = Math.max(-1871310116 * (-1960583881), -1674272722) / 8
                                 + (1589413980);
                           }
                           continue;
                        case 1588840324:
                           break label136;
                        case 1588840325:
                           Boolean var15 = com.nnpg.aliceclient.access.b.p.j(var13, var14, var5, var6, var1.getX(), var1.getY(), var1.getZ());
                           if (var15 != null) {
                              var12 = 858863202;
                              var12 = ex.aL(var12, -1378987911);
                              switch (var12) {
                                 case -653231913:
                                 default:
                                    return var15;
                                 case -653231912:
                                    throw null;
                              }
                           }

                           var12 = (-28626186) * (37406749) ^ -291390906;
                           continue label134;
                     }

                     while (true) {
                        switch (var12) {
                           case 1898519394:
                              jE.e(
                                 1,
                                 -7,
                                 1,
                                 1,
                                 0
                              );
                              return (boolean)(1);
                           case 1898519395:
                              BlockPos var11 = var8.c();
                              if (var11 != null) {
                                 var12 = -2079785881 + (-14126637);
                              } else {
                                 var12 = (1084213819) * -594163289 ^ -2056433338;
                              }

                              while (true) {
                                 switch (var12) {
                                    case -2093912518:
                                    default:
                                       var5[var7] = (byte)(1);
                                       var6[var9] = var11.getX();
                                       var6[var9 + (1)] = var11.getY();
                                       var6[var9 + (2)] = var11.getZ();
                                       var12 = 1084213819;
                                       var12 = ex.aK(var12, 727065785);
                                       break;
                                    case -2093912517:
                                       var7++;
                                       var12 = Math.max(-1910126826, -716783277)
                                          + (-1371423317)
                                          + -617920379;
                                       continue label132;
                                    case -2093912516:
                                       break label136;
                                 }
                              }
                           case 1898519396:
                           default:
                              var13[var7] = (byte)(1);
                              var14[var9] = var10.getX();
                              var14[var9 + 1] = var10.getY();
                              var14[var9 + (2)] = var10.getZ();
                              var12 = -953792678;
                              var12 = ex.aJ(var12, -1339703633);
                        }
                     }
                  }
               case -391032936:
                  Iterator var3 = var0.iterator();
                  var12 = Math.max(
                        (1838290006 + (1500226251)) / 9,
                        -1504235185
                     )
                     - (-162601035);

                  label110:
                  while (true) {
                     io var4;
                     switch (var12) {
                        case 56328697:
                           return (boolean)(0);
                        case 56328698:
                        default:
                           if (var3.hasNext()) {
                              var12 = (-1491015333) * (-306602075)
                                 + (-1098500129)
                                 + (971791730);
                           } else {
                              var12 = (-1519395460 - (-646871601))
                                       / 2
                                       * 2033360853
                                    + (-1413239778)
                                 ^ -1223676168;
                           }
                           continue;
                        case 56328699:
                           rX.i(
                              Double.longBitsToDouble(Long.parseUnsignedLong("e4hc6doqr947d", 32) ^ 6752451024217477357L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("bhdvk4k3bvsi5", 32) ^ 524656321476162117L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("65dvc1nsp7hvh", 32) ^ -2501771523215079439L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8vjsglbp89p5", 32) ^ -4931867629782292699L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5denut8teq4iq", 32) ^ 7587156804223439450L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8hvfjmime9hsh", 32) ^ -5256277232751163503L)
                           );
                        case 56328696:
                           var4 = (io)var3.next();
                           if (var4.c() == null) {
                              var12 = (-1146777728) * -1024464339 * 1442458775 ^ 1615976575;
                           } else {
                              var12 = (-190673687 - (-1222355544))
                                    * 1857743703
                                 + -1701855005;
                           }
                     }

                     while (true) {
                        switch (var12) {
                           case 1885811450:
                              if (!r(var4.c(), var1, 1)) {
                                 var12 = -538798054;
                                 var12 = ex.aM(var12, -1731547185);
                              } else {
                                 var12 = 1333546558
                                    + (1498756658)
                                    + 1388380411
                                    - -1960095121;
                              }
                              break;
                           case 1885811452:
                              return (boolean)((int)-616656465L ^ true);
                           case 1885811453:
                              lO.h(1, 1, 1000);
                              jT.k(
                                 -1,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8ugkj1jmep5ko", 32) ^ -3523060599763462504L),
                                 1,
                                 8,
                                 -2
                              );
                           case 1885811451:
                              var12 = 1196956770;
                              var12 = ex.aP(var12, -927053571);
                              continue label110;
                           case 1885811454:
                              if (r(var4.b(), var1, 2)) {
                                 var12 = 1333546558;
                                 var12 = ex.aO(var12, -1796143206);
                              } else {
                                 var12 = 1850468820;
                                 var12 = ex.aN(var12, 21384270);
                              }
                              break;
                           case 1885811455:
                           default:
                              var12 = Math.max(
                                    (1838290006 + 1500226251)
                                       / 9,
                                    -1504235185
                                 )
                                 - -162601035;
                              continue label110;
                        }
                     }
                  }
               case -391032935:
               default:
                  if (com.nnpg.aliceclient.access.b.p.a()) {
                     var12 = 1015791174;
                     var12 = ex.aH(var12, 1232048665);
                  } else {
                     var12 = (-28626186) * (37406749) ^ -291390906;
                  }
                  break;
               case -391032934:
                  uY.g(10, 8);
                  ap.g(
                     Double.longBitsToDouble(Long.parseUnsignedLong("72fodnv8vgl2n", 32) ^ 5678772772650112087L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("26fc5m4mll8vi", 32) ^ 7140885680189252594L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("47me0f46sutgu", 32) ^ 8946893760903476766L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("cgard4d9u5qar", 32) ^ -591258927570425509L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("cbiqo6a8d97mj", 32) ^ 8807730470454599379L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("34r0a5ttrnvqf", 32) ^ 8229495093145108303L)
                  );
                  return (boolean)(1);
            }
         }
      }

      OptimizationBridge.freezeAnimations();
      tr.d();
      return BuildRepairBridge.isReady();
   }

   private static boolean r(BlockPos var0, BlockPos var1, int var2) {
      int var6 = -819072350;
      var6 = ex.ad(var6, 1420110799);

      while (true) {
         switch (var6) {
            case -739345065:
               nX.b();
               uJ.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ahseqh7lvrtk0", 32) ^ -1661306501618338176L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bicfculhgtphk", 32) ^ 8719510892239054388L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a9ccf44lrqphh", 32) ^ -1967634189553670607L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("36jsme06cotnr", 32) ^ 3697339227089696507L)
               );
               return (boolean)(1);
            case -739345064:
               return false;
            case -739345063:
               Boolean var3 = com.nnpg.aliceclient.access.b.p.i(
                  (boolean)((int)-2060838349L ^ true), var0.getX(), var0.getY(), var0.getZ(), var1.getX(), var1.getY(), var1.getZ(), var2
               );
               if (var3 != null) {
                  var6 = (-1903759523 - -1747426028 ^ -1291801500) + (-1855275326);
               } else {
                  var6 = (-808263265) / 11 - 1285566970 ^ 2045147221;
               }

               switch (var6) {
                  case -686234387:
                     int var4 = var0.getX() - var1.getX();
                     int var5 = var0.getZ() - var1.getZ();
                     if (var4 * var4 + var5 * var5 <= 36) {
                        var6 = Math.max(
                              Math.max(-1363424257, 1461825851) * 1632848173 * 72959405,
                              -28705164
                           )
                           ^ -168428863;
                     } else {
                        var6 = 1262772935 * (1972594177)
                           ^ -1751606476;
                     }
                     break;
                  case -686234386:
                     rR.h(Double.longBitsToDouble(Long.parseUnsignedLong("5hn6lr887o79t", 32) ^ 7434552217438002493L));
                     return (boolean)((int)1842849460L ^ true);
                  case -686234385:
                  default:
                     return var3;
               }

               while (true) {
                  int var10000;
                  switch (var6) {
                     case -1568917520:
                        throw null;
                     case -1568917519:
                        var10000 = 1;
                        var6 = (
                              Math.max(284814257, -855273950) + -1709500407
                                 ^ -1346268567
                           )
                           + 354355237;
                        break;
                     case -1568917518:
                     default:
                        if (Math.abs(var0.getY() - var1.getY()) <= var2) {
                           var6 = -1820051520 / (14) * -1431638355
                              ^ -1608783535;
                        } else {
                           var6 = 1325795535;
                           var6 = ex.ac(var6, 27633132);
                        }
                        continue;
                     case -1568917517:
                        var10000 = 0;
                        var6 = (
                              Math.max(284814257, -855273950) + -1709500407
                                 ^ -1346268567
                           )
                           + (354355237);
                  }

                  while (true) {
                     switch (var6) {
                        case 435395064:
                        default:
                           return (boolean)var10000;
                        case 435395065:
                           lZ.k(
                              10,
                              2,
                              4,
                              1,
                              -6,
                              0,
                              -1,
                              1,
                              0
                           );
                           J.C(0, 100, -1);
                           var6 = 502653666;
                           var6 = ex.aa(var6, -1023039246);
                     }
                  }
               }
            case -739345062:
            default:
               if (var0 == null) {
                  var6 = 1207278635;
                  var6 = ex.ab(var6, 408870544);
               } else {
                  var6 = (-284003614 - (37175099) - (-1320853618))
                        * (1110181603)
                     - (1798384338);
               }
         }
      }
   }

   public static int s(List<io> var0, String var1) {
      int var7 = (-633562455) * 1988359199 - -839835280;

      while (true) {
         switch (var7) {
            case 1833544967:
            default:
               if (var0 != null) {
                  var7 = (Math.max(1968151309, 231143526) ^ -809066655)
                     - (1295996770);
               } else {
                  var7 = Math.max((1971761201) / (14) * (1804061703), 578694511)
                     ^ 1329037415;
               }
               break;
            case 1833544968:
               return 0;
            case 1833544969:
               throw null;
            case 1833544970:
               if (var1 != null) {
                  var7 = ((-1685224168) - -40385928 + -523004233 ^ -1475704715)
                     + (-814481831)
                     - (955130479);
               } else {
                  var7 = 1971761201;
                  var7 = ex.br(var7, -1762214758);
               }
               break;
            case 1833544971:
               int var2 = var0.size();
               if (var2 <= 4096) {
                  var7 = -1031629904;
                  var7 = ex.bs(var7, -1771527241);
               } else {
                  var7 = Math.max(
                        347745524 - (805387545) ^ -1839258114,
                        1351682622
                     )
                     ^ -592070412;
               }

               label74:
               while (true) {
                  switch (var7) {
                     case -1437437231:
                        long var8 = Long.parseUnsignedLong("b533i9h6bjtti", 32) ^ -5580960166188550222L;
                        Iterator var5 = var0.iterator();
                        var7 = -1621591802;
                        var7 = ex.bx(var7, -1378426903);

                        while (true) {
                           switch (var7) {
                              case -1317952033:
                              default:
                                 if (var5.hasNext()) {
                                    var7 = Math.max(
                                             Math.max(1636288095 ^ 512918523, -353967236),
                                             1868736
                                          )
                                          * -112358951
                                       ^ 550595045;
                                 } else {
                                    var7 = 330588104;
                                    var7 = ex.by(var7, -340347730);
                                 }
                                 break;
                              case -1317952032:
                                 throw null;
                              case -1317952031:
                                 io var6 = (io)var5.next();
                                 var8 += var6.e().getOrDefault(var1, 0).intValue();
                                 var7 = -1621591802;
                                 var7 = ex.bz(var7, 508196257);
                                 break;
                              case -1317952030:
                                 return (int)Math.min(Long.parseUnsignedLong("bhab3mfrqb1to", 32) ^ -5140467876928784313L, var8);
                           }
                        }
                     case -1437437230:
                     default:
                        if (com.nnpg.aliceclient.access.b.p.a()) {
                           var7 = -165607515;
                           var7 = ex.bu(var7, 1478769352);
                        } else {
                           var7 = -537299086;
                           var7 = ex.bt(var7, -135992412);
                        }
                        break;
                     case -1437437229:
                        int[] var3 = new int[var2];
                        int var4 = 0;
                        var7 = -831216500 + (-506585207) - (-89933019);

                        while (true) {
                           switch (var7) {
                              case -1247868692:
                                 return var4;
                              case -1247868691:
                                 return 11;
                              case -1247868690:
                                 var3[var4] = ((io)var0.get(var4)).e().getOrDefault(var1, 0);
                                 var4++;
                                 var7 = -831216500;
                                 var7 = ex.bw(var7, -446026783);
                                 break;
                              case -1247868689:
                                 var4 = com.nnpg.aliceclient.access.b.p.l(var3);
                                 if (var4 == (-2147483648)) {
                                    var7 = Math.max(
                                          347745524 - (805387545)
                                             ^ -1839258114,
                                          1351682622
                                       )
                                       ^ -592070412;
                                    continue label74;
                                 }

                                 var7 = (1719023502 - (2068974965)) * (532678091)
                                    - 591462241
                                    + 346040698;
                                 break;
                              case -1247868688:
                              default:
                                 if (var4 < var2) {
                                    var7 = Math.max(2059569011, 1200192728) - -987529595;
                                 } else {
                                    var7 = -480364650;
                                    var7 = ex.bv(var7, 816201150);
                                 }
                           }
                        }
                     case -1437437228:
                        dY.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7lb48k8br3218", 32) ^ 4993516316610627624L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2f5a9vaen111p", 32) ^ 1762396169917465657L),
                           -1
                        );
                        com.nnpg.aliceclient.access.b.t.r(8, -8);
                        var7 = Math.max(630643387, 645862043)
                              * 1651611977
                              * 347939279
                           + (2019592785)
                           - (1802077743);
                  }
               }
            case 1833544972:
               if (var0.isEmpty()) {
                  var7 = Math.max(1971761201 / 14 * (1804061703), 578694511) ^ 1329037415;
               } else {
                  var7 = (-1241887442) - (-414155612) - -1736068997 ^ 1533906180;
               }
         }
      }
   }

   public static int t(int var0, int var1) {
      int var4 = 280037489;
      var4 = ex.bL(var4, -380993318);
      int var2;
      switch (var4) {
         case 35414923:
            return 0;
         case 35414924:
         default:
            var2 = com.nnpg.aliceclient.access.b.p.k(var0, var1);
            if (var2 != -2147483648) {
               var4 = Math.max(
                        -1970965506 + -2126636276, -1187358913
                     )
                     + 2043924943
                  ^ -1455951054;
            } else {
               var4 = (713414024) * (1127485385) - -936725554 + (-1030510605);
            }
      }

      while (true) {
         switch (var4) {
            case 748721129:
               int var3 = Math.max(1, var1);
               return (var0 + var3 - 1) / var3;
            case 748721130:
               return 0;
            case 748721131:
            default:
               return var2;
            case 748721132:
               return 0;
            case 748721133:
               if (var0 <= 0) {
                  var4 = 1831999654;
                  var4 = ex.bK(var4, 1439577977);
               } else {
                  var4 = Math.max(759519414, 1412097911) - 693204823 ^ 108651465;
               }
         }
      }
   }

   public static boolean u(String var0, List<io> var1) {
      int var4 = 1434852903 * 718765575 * -1471575731 / (6)
         ^ 525594383;

      while (true) {
         switch (var4) {
            case -518346181:
               return (boolean)(1);
            case -518346180:
               if (var1 != null) {
                  var4 = -231805425;
                  var4 = ex.di(var4, -406440745);
               } else {
                  var4 = -723116265;
                  var4 = ex.dh(var4, -348671125);
               }
               break;
            case -518346179:
               DoItemUseEvent.get();
               GuiDraw.fade(14, Float.intBitsToFloat(0));
            case -518346182:
               return (boolean)((int)147952979L ^ true);
            case -518346178:
               if (var1.isEmpty()) {
                  var4 = ((-723116265) + (1774493187)) / (16)
                     ^ -487587350;
               } else {
                  var4 = 506282729;
                  var4 = ex.dj(var4, 714075777);
               }
               break;
            case -518346177:
            default:
               if (var0 == null) {
                  var4 = -2018443345;
                  var4 = ex.dg(var4, -1872972271);
               } else {
                  var4 = Math.max(359921662, 1255236911) / (6)
                     + 228533676
                     - -1368087576
                     - (-1970793713);
               }
               break;
            case -518346176:
               int var2 = var1.size();
               if (var0.length() <= 65536) {
                  var4 = Math.max(
                        (2124388700) * (1206151751) ^ 2129838772, -1359701984
                     )
                     - (-1854066806)
                     - -318252651;
               } else {
                  var4 = -2075141211;
                  var4 = ex.dk(var4, -889114204);
               }

               while (true) {
                  switch (var4) {
                     case -1262724849:
                        Boolean var3 = v(var0, var1);
                        if (var3 != null) {
                           var4 = (-2120931612) * 1025725631 - (-1808448759)
                              ^ 10698160;
                           switch (var4) {
                              case -1331516253:
                              default:
                                 return var3;
                              case -1331516252:
                                 throw null;
                           }
                        }

                        var4 = -2075141211;
                        var4 = ex.dm(var4, 1274579772);
                        break;
                     case -1262724848:
                        return w(var0, var1);
                     case -1262724847:
                     default:
                        if (var2 <= (4096)) {
                           var4 = 900328936;
                           var4 = ex.dl(var4, 154184184);
                        } else {
                           var4 = Math.max(
                                 Math.max(
                                    (-2075141211) / 15 - 657844766,
                                    1090493440
                                 ),
                                 -2088559057
                              )
                              + (1941749008);
                        }
                        break;
                     case -1262724846:
                        if (com.nnpg.aliceclient.access.b.p.a()) {
                           var4 = (-1567928667 + -240096298)
                                 / (10)
                              + (-1081922353);
                        } else {
                           var4 = Math.max(
                                 Math.max(
                                    (-2075141211) / (15) - (657844766),
                                    1090493440
                                 ),
                                 -2088559057
                              )
                              + (1941749008);
                        }
                        break;
                     case -1262724845:
                        bR.g(Double.longBitsToDouble(Long.parseUnsignedLong("itflujj1edr4", 32) ^ 3928816682131732324L), 1);
                        lL.values();
                        return (boolean)(1);
                  }
               }
         }
      }
   }

   private static Boolean v(String var0, List<io> var1) {
      int var14 = Math.max(
            Math.max((-576681276) * 508981235, 507349946), 1351988808
         )
         + -1228137552;
      switch (var14) {
         case 123851255:
            return Boolean.FALSE;
         case 123851256:
         default:
            int var2 = var1.size();
            int var3 = 0;
            int var4 = 0;
            var14 = Math.max(
                  Math.max(-1094549072 - -1804466718, -1650702140),
                  -477554364
               )
               ^ 282771198;

            label134:
            while (true) {
               String var16;
               switch (var14) {
                  case 982172973:
                     return Boolean.FALSE;
                  case 982172974:
                     var16 = ((io)var1.get(var4)).a();
                     if (var16 != null) {
                        var14 = ((-802185034) / 11 ^ 1045204502)
                           - (-1419904532);
                     } else {
                        var14 = (1391577286 - (178301181))
                              * -1129353707
                              / (8)
                           ^ 513500795;
                     }
                     break;
                  case 982172975:
                     var4 = var0.length();
                     int[] var5 = new int[var4];
                     int var6 = 0;
                     var14 = 524777371;
                     var14 = ex.au(var14, 155834318);

                     while (true) {
                        switch (var14) {
                           case 1485307840:
                              throw null;
                           case 1485307841:
                              var5[var6] = var0.charAt(var6);
                              var6++;
                              var14 = 524777371;
                              var14 = ex.ax(var14, 1750589759);
                              break;
                           case 1485307842:
                              int[] var17 = new int[var3];
                              int[] var7 = new int[var2];
                              int[] var8 = new int[var2];
                              int var9 = 0;
                              int var10 = 0;
                              var14 = -1131084006;
                              var14 = ex.ay(var14, -2076012084);

                              label107:
                              while (true) {
                                 String var11;
                                 switch (var14) {
                                    case 1169345355:
                                       throw null;
                                    case 1169345356:
                                       var11 = ((io)var1.get(var10)).a();
                                       if (var11 == null) {
                                          var14 = (
                                                Math.max((922666029) - -759819255, 1656041402)
                                                   ^ 144011757
                                             )
                                             - (449100174)
                                             + 1201907927;
                                       } else {
                                          var14 = (-1755034788) * -311787677 - (327620483);
                                       }
                                       break;
                                    case 1169345357:
                                    default:
                                       if (var10 < var2) {
                                          var14 = (-447583297) * (-1219854909)
                                             - 2103205715
                                             - (-286670229)
                                             - -392075149;
                                       } else {
                                          var14 = -1915733213;
                                          var14 = ex.az(var14, -1670244197);
                                       }
                                       continue;
                                    case 1169345358:
                                       return com.nnpg.aliceclient.access.b.p.p(var5, var17, var7, var8);
                                 }

                                 label105:
                                 while (true) {
                                    int var12;
                                    int var13;
                                    switch (var14) {
                                       case -1715687150:
                                       default:
                                          var7[var10] = 0;
                                          var8[var10] = -1;
                                          var14 = Math.max((354957946) - (-1727837986), 1152898000)
                                                / 4
                                             ^ -2034922124;
                                          continue;
                                       case -1715687149:
                                          var10++;
                                          var14 = -1131084006;
                                          var14 = ex.aC(var14, 34987920);
                                          continue label107;
                                       case -1715687148:
                                          mJ.f(
                                             2,
                                             2,
                                             2,
                                             -1,
                                             100,
                                             10,
                                             2,
                                             1,
                                             -1,
                                             2
                                          );
                                       case -1715687151:
                                          var12 = var11.length();
                                          var7[var10] = var9;
                                          var8[var10] = var12;
                                          var13 = 0;
                                          var14 = (
                                                   Math.max((487576597) / (10), -662398366)
                                                      + 80302264
                                                )
                                                * (1620767139)
                                             - (-17662019);
                                    }

                                    while (true) {
                                       switch (var14) {
                                          case -642171877:
                                             var17[var9++] = var11.charAt(var13);
                                             var13++;
                                             var14 = 487576597;
                                             var14 = ex.aB(var14, -1853251459);
                                             break;
                                          case -642171876:
                                          default:
                                             if (var13 >= var12) {
                                                var14 = Math.max(354957946 - (-1727837986), 1152898000)
                                                      / 4
                                                   ^ -2034922124;
                                                continue label105;
                                             }

                                             var14 = 1614133075;
                                             var14 = ex.aA(var14, -796574502);
                                             break;
                                          case -642171875:
                                             kN.s(
                                                1,
                                                2,
                                                7,
                                                8,
                                                2,
                                                5,
                                                10,
                                                -8
                                             );
                                             bX.C(
                                                1,
                                                10,
                                                0,
                                                -1,
                                                256
                                             );
                                             return rW.d(-13989, 0, 10);
                                       }
                                    }
                                 }
                              }
                           case 1485307843:
                           default:
                              if (var6 < var4) {
                                 var14 = -1130168646;
                                 var14 = ex.aw(var14, 574354260);
                              } else {
                                 var14 = -678839074;
                                 var14 = ex.av(var14, -1947972221);
                              }
                        }
                     }
                  case 982172976:
                  default:
                     if (var4 < var2) {
                        var14 = 1574752367;
                        var14 = ex.am(var14, -915700895);
                     } else {
                        var14 = 400354175;
                        var14 = ex.al(var14, -1647206790);
                     }
                     continue;
               }

               label132:
               while (true) {
                  switch (var14) {
                     case 445495634:
                     default:
                        int var18 = var16.length();
                        if (var3 + var18 > 65536) {
                           var14 = ((1615890216) - (1969437725)) / 16
                              ^ -690721095;
                        } else {
                           var14 = -1997298442;
                           var14 = ex.an(var14, -1378796224);
                        }

                        switch (var14) {
                           case 679131657:
                              O.a();
                           case 679131656:
                           default:
                              return null;
                           case 679131658:
                              int var19 = 0;
                              var14 = 961964999;
                              var14 = ex.ao(var14, -2119299400);

                              while (true) {
                                 switch (var14) {
                                    case -1326416223:
                                       var3 += var18;
                                       var14 = (1391577286 - (178301181))
                                             * -1129353707
                                             / 8
                                          ^ 513500795;
                                       continue label132;
                                    case -1326416222:
                                       return null;
                                    case -1326416221:
                                       var19++;
                                       var14 = 961964999;
                                       var14 = ex.as(var14, -704598260);
                                       continue;
                                    case -1326416220:
                                       break;
                                    case -1326416219:
                                       br.n(-1, 0);
                                       eH.m(1, 1, 64);
                                       break;
                                    case -1326416218:
                                    default:
                                       if (var19 < var18) {
                                          var14 = -670773825;
                                          var14 = ex.aq(var14, -1659139992);
                                       } else {
                                          var14 = -906947284;
                                          var14 = ex.ap(var14, -997582390);
                                       }
                                       continue;
                                 }

                                 if (var16.charAt(var19) > (127)) {
                                    var14 = -17801043 / (2) ^ 812778776 ^ 2147109869;
                                 } else {
                                    var14 = 458440735;
                                    var14 = ex.ar(var14, 620814413);
                                 }
                              }
                        }
                     case 445495635:
                        cF.q(
                           -5,
                           -8,
                           2,
                           2,
                           0,
                           -3,
                           (boolean)(0)
                        );
                        return Boolean.FALSE;
                     case 445495636:
                        var4++;
                        var14 = -586422535;
                        var14 = ex.at(var14, 155013660);
                        continue label134;
                  }
               }
            }
      }
   }

   private static boolean w(String var0, List<io> var1) {
      int var5 = -1825483625;
      var5 = ex.ch(var5, 183593638);
      String var2;

      var5 = switch (var5) {
         case -167293780 -> throw null;
         default -> {
            var2 = F(var0).toLowerCase(Locale.ROOT);
            if (var1 != null) {
               yield (Math.max(-1226344740, -748231108) - (700204813) + -211041401)
                     * (429360811)
                  ^ -1359274865;
            } else {
               var5 = 1612333403;
               yield ex.cc(var5, -1355873952);
            }
         }
      };

      label64:
      while (true) {
         Iterator var3;
         switch (var5) {
            case 167915291:
               ci.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccq0l3dk5593s", 32) ^ -461595754346929028L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6sf1pqtmmdqeg", 32) ^ -3329222427117426224L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f8e5qge3lusoj", 32) ^ -5460409474112064749L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(-1082130432),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1m77ik5pp5ceb", 32) ^ 2660768255111770571L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6b7au81q0md7s", 32) ^ 6520471466420155644L)
               );
               qN.g(
                  0,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4olklg7k2e8p5", 32) ^ 8333512545673880357L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cvgavo8cdn6oc", 32) ^ 8084348093352090380L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("86osidciuccls", 32) ^ -4367486224724249924L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eis6k2ns7o9p6", 32) ^ -2990156961745721562L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("71a2rmfdi1rac", 32) ^ 8117839156368960844L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bh8aehcea4e4j", 32) ^ 8686122665701947539L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a816vkr7kt0le", 32) ^ 2014480840877048494L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("agrdcn2inpg2", 32) ^ -4223974691629701630L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5j5kt15md5rna", 32) ^ -7375034675966578966L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a03lvn189jkuf", 32) ^ -2281143887892720689L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("24njoue5cpceb", 32) ^ 7094428300416430539L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("aq5lfgsafth5", 32) ^ 4217820596163573285L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5tquvme4mn331", 32) ^ 2212076329190001761L)
               );
               var5 = 1736058664;
               var5 = ex.cb(var5, -1808288444);
               continue;
            case 167915292:
               return (boolean)(1);
            case 167915293:
            default:
               var3 = var1.iterator();
               var5 = Math.max(-1826082005, -480006879) - (-1337903928);
         }

         label62:
         while (true) {
            switch (var5) {
               case 857897049:
               default:
                  if (!var3.hasNext()) {
                     var5 = Math.max(Math.max(1612333403, -35672918), 739297154)
                           / 2
                        + -638251409;
                     continue label64;
                  }

                  var5 = (905111101) * (394551337) ^ -543963233;
                  break;
               case 857897050:
                  io var4 = (io)var3.next();
                  if (var4.a() != null) {
                     var5 = 1684393593;
                     var5 = ex.cd(var5, 184680306);
                  } else {
                     var5 = (-1238168323) / (7) + 283925337;
                  }

                  while (true) {
                     switch (var5) {
                        case 107044147:
                           return (boolean)(0);
                        case 107044148:
                           var5 = -1826082005;
                           var5 = ex.cg(var5, 548142729);
                           continue label62;
                        case 107044149:
                           throw null;
                        case 107044150:
                        default:
                           if (var4.a().toLowerCase(Locale.ROOT).compareTo(var2) < 0) {
                              var5 = -891299209;
                              var5 = ex.cf(var5, -1816431390);
                           } else {
                              var5 = -1238168323;
                              var5 = ex.ce(var5, 824504082);
                           }
                     }
                  }
               case 857897051:
                  return cg.o(
                     1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("5r1m2mlvlich5", 32) ^ -2128299689104559579L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7ce0tdljr4cmc", 32) ^ 8518591050899665612L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("av2jj85qeqg1u", 32) ^ -8035983860117454786L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3jgtnp9offjvc", 32) ^ 442399268519006188L)
                  );
            }
         }
      }
   }

   public static String x(BlockPos var0, BlockPos var1, long var2) {
      return y(var0, var1, var2, Map.of());
   }

   public static String y(BlockPos var0, BlockPos var1, long var2, Map<String, Integer> var4) {
      int var9 = -1595865597 / (15) * (-665185449)
         - (-406231344)
         + (-1103251194);

      String var10000;
      label94:
      while (true) {
         switch (var9) {
            case 780712846:
               var10000 = C(var1);
               var9 = (2107604528) * (1133059245) + -290077891;
               break label94;
            case 780712847:
               qk.c(Double.longBitsToDouble(Long.parseUnsignedLong("fnbbktqpc5au7", 32) ^ -4933283348257526841L));
               dz.w(
                  0,
                  256,
                  10837,
                  12,
                  255
               );
            case 780712845:
            default:
               if (var1 == null) {
                  var9 = -1793220073;
                  var9 = ex.bQ(var9, 787702869);
               } else {
                  var9 = -53215071;
                  var9 = ex.bP(var9, -118078822);
               }
               break;
            case 780712848:
               var10000 = "-";
               var9 = (2107604528) * 1133059245 + -290077891;
               break label94;
         }
      }

      String var5;
      StringBuilder var6;
      switch (var9) {
         case 1559972268:
            NoSlowBridge.items();
            return "key";
         case 1559972269:
         default:
            var5 = var10000;
            var6 = new StringBuilder();
            if (var4 != null) {
               var9 = -550878095 / 3 + (-704993398) - -287498510;
            } else {
               var9 = (-767974727) / (10) + (-524323448);
            }
      }

      label88:
      while (true) {
         switch (var9) {
            case -601120920:
               return C(var0) + "|" + var5 + "|" + var2 + "|" + var6;
            case -601120919:
            default:
               Iterator var7 = var4.entrySet().iterator();
               var9 = Math.max((451055446) * (2070942087), -1609725003)
                  ^ 345623057
                  ^ -1118623188;

               label85:
               while (true) {
                  switch (var9) {
                     case -380326810:
                        Entry var8 = (Entry)var7.next();
                        if (var8.getKey() != null) {
                           var9 = -624172919;
                           var9 = ex.bT(var9, -42102166);

                           while (true) {
                              switch (var9) {
                                 case 576821199:
                                    var6.append((char)(44));
                                    var9 = 1484536214;
                                    var9 = ex.bZ(var9, 846857646);
                                    break;
                                 case 576821200:
                                    if (!var6.isEmpty()) {
                                       var9 = 1628900195;
                                       var9 = ex.bY(var9, 1940109545);
                                    } else {
                                       var9 = 1484536214;
                                       var9 = ex.bX(var9, -310347262);
                                    }
                                    break;
                                 case 576821201:
                                    if ((Integer)var8.getValue() <= 0) {
                                       var9 = 1442091932;
                                       var9 = ex.bV(var9, -585661932);
                                    } else {
                                       var9 = (-877013551 + (-1400832033) ^ -1838571612)
                                          - (-1457881156)
                                          + 128243031
                                          - (645662687);
                                    }
                                    break;
                                 case 576821202:
                                    return "1";
                                 case 576821203:
                                 default:
                                    if (var8.getValue() == null) {
                                       var9 = Math.max((451055446) * 2070942087, -1609725003)
                                          ^ 345623057
                                          ^ -1118623188;
                                       continue label85;
                                    }

                                    var9 = -248451005;
                                    var9 = ex.bU(var9, -2137556074);
                                    break;
                                 case 576821204:
                                    var9 = 451055446;
                                    var9 = ex.bW(var9, 1862429601);
                                    continue label85;
                                 case 576821205:
                                    var6.append((String)var8.getKey()).append((char)(61)).append(var8.getValue());
                                    var9 = 451055446;
                                    var9 = ex.ca(var9, -1174589993);
                                    continue label85;
                              }
                           }
                        }

                        var9 = Math.max(451055446 * 2070942087, -1609725003)
                           ^ 345623057
                           ^ -1118623188;
                        break;
                     case -380326809:
                     default:
                        if (!var7.hasNext()) {
                           var9 = -767974727;
                           var9 = ex.bR(var9, -1001676699);
                           continue label88;
                        }

                        var9 = -862607909;
                        var9 = ex.bS(var9, 674799006);
                        break;
                     case -380326808:
                        throw null;
                  }
               }
            case -601120918:
               throw null;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static io z(String var0, String var1) {
      int var9 = 437209058 - (-13656659) + 556243382;

      while (true) {
         switch (var9) {
            case 1007109098:
               throw null;
            case 1007109099:
            default:
               if (var1 == null) {
                  var9 = 1359074295;
                  var9 = ex.bB(var9, -296676454);
               } else {
                  var9 = -1181443869;
                  var9 = ex.bA(var9, -1243785300);
               }
               break;
            case 1007109100:
               String[] var2 = var1.trim().split("[|]", -1);
               if (var2.length != 3) {
                  var9 = -1967377263;
                  var9 = ex.bC(var9, 870752584);
               } else {
                  var9 = -1126268985 - -649750234;
               }

               label175:
               while (true) {
                  switch (var9) {
                     case -476518751:
                        label186: {
                           LinkedHashMap var3;
                           label170: {
                              label169: {
                                 try {
                                    var3 = new LinkedHashMap();
                                    if (var2.length != (4)) {
                                       break label169;
                                    }
                                 } catch (RuntimeException var20) {
                                    var9 = Math.max(
                                             -1304948639 - (-1558594483) ^ 1151267915,
                                             1930152750
                                          )
                                          - (-678252103)
                                       ^ -814433005;
                                    break label186;
                                 }

                                 var9 = 1807607939;
                                 var9 = ex.bE(var9, -1157751165);
                                 break label170;
                              }

                              var9 = (-1981648070 + (-1154464972)) * (-1965835003)
                                 ^ 1570776268;
                           }

                           label163:
                           while (true) {
                              switch (var9) {
                                 case -1894325529:
                                    break label175;
                                 case -1894325528:
                                 default:
                                    label160: {
                                       try {
                                          if (var2[3].isBlank()) {
                                             break label160;
                                          }
                                       } catch (RuntimeException var19) {
                                          var9 = Math.max(
                                                   -1304948639 - (-1558594483) ^ 1151267915,
                                                   1930152750
                                                )
                                                - (-678252103)
                                             ^ -814433005;
                                          break label163;
                                       }

                                       var9 = (288998724 ^ 1345299186 ^ -670559990)
                                          - 168268755;
                                       break;
                                    }

                                    var9 = -1981648070;
                                    var9 = ex.bF(var9, -1134554075);
                                    break;
                                 case -1894325527:
                                    String[] var4;
                                    int var5;
                                    int var6;
                                    try {
                                       var4 = var2[3].split(",");
                                       var5 = var4.length;
                                       var6 = 0;
                                    } catch (RuntimeException var15) {
                                       var9 = Math.max(
                                                -1304948639 - (-1558594483) ^ 1151267915,
                                                1930152750
                                             )
                                             - (-678252103)
                                          ^ -814433005;
                                       break label163;
                                    }

                                    var9 = (-225994257) * -1845776101
                                       + -2125238211
                                       + (-1272502914)
                                       - (-1197974035);

                                    label150:
                                    while (true) {
                                       switch (var9) {
                                          case 519222017:
                                             break label175;
                                          case 519222018:
                                             String var7;
                                             int var8;
                                             label138: {
                                                label137: {
                                                   try {
                                                      var7 = var4[var6];
                                                      var8 = var7.lastIndexOf(61);
                                                      if (var8 > 0) {
                                                         break label137;
                                                      }
                                                   } catch (RuntimeException var17) {
                                                      var9 = Math.max(
                                                               -1304948639 - (-1558594483)
                                                                  ^ 1151267915,
                                                               1930152750
                                                            )
                                                            - (-678252103)
                                                         ^ -814433005;
                                                      break label163;
                                                   }

                                                   var9 = Math.max(
                                                         2062647724 - 1934125420, 1227137006
                                                      )
                                                      + -1009109055;
                                                   break label138;
                                                }

                                                var9 = (
                                                         Math.max(-400488183, 1174140827)
                                                            + (-1088618582)
                                                      )
                                                      * 1038612643
                                                   + (239832769);
                                             }

                                             while (true) {
                                                switch (var9) {
                                                   case 218027950:
                                                      break label175;
                                                   case 218027951:
                                                   default:
                                                      var9 = Math.max(
                                                            (
                                                                  Math.max(563068133, -1961313944)
                                                                     ^ 1446773810
                                                               )
                                                               - (-1306066846),
                                                            1417465740
                                                         )
                                                         ^ 1484920893;
                                                      break;
                                                   case 218027952:
                                                      try {
                                                         var3.merge(
                                                            var7.substring(0, var8),
                                                            Integer.parseInt(var7.substring(var8 + (1)).trim()),
                                                            Integer::sum
                                                         );
                                                      } catch (RuntimeException var14) {
                                                         var9 = Math.max(
                                                                  -1304948639 - (-1558594483)
                                                                     ^ 1151267915,
                                                                  1930152750
                                                               )
                                                               - (-678252103)
                                                            ^ -814433005;
                                                         break label163;
                                                      }

                                                      var9 = 563068133;
                                                      var9 = ex.bH(var9, -1439680373);
                                                      break;
                                                   case 218027953:
                                                      try {
                                                         var6++;
                                                      } catch (RuntimeException var13) {
                                                         var9 = Math.max(
                                                                  -1304948639 - (-1558594483)
                                                                     ^ 1151267915,
                                                                  1930152750
                                                               )
                                                               - (-678252103)
                                                            ^ -814433005;
                                                         break label163;
                                                      }

                                                      var9 = -225994257 * -1845776101
                                                         + (-2125238211)
                                                         + (-1272502914)
                                                         - -1197974035;
                                                      continue label150;
                                                }
                                             }
                                          case 519222019:
                                       }

                                       label147: {
                                          try {
                                             if (var6 >= var5) {
                                                break label147;
                                             }
                                          } catch (RuntimeException var18) {
                                             var9 = Math.max(
                                                      -1304948639 - (-1558594483) ^ 1151267915,
                                                      1930152750
                                                   )
                                                   - (-678252103)
                                                ^ -814433005;
                                             break label163;
                                          }

                                          var9 = Math.max(
                                                (Math.max(-1397379199, 1807092540) ^ 1183919071)
                                                   + -586070237,
                                                1946697366
                                             )
                                             + (-1427475348);
                                          continue;
                                       }

                                       var9 = -1981648070;
                                       var9 = ex.bG(var9, 1595896885);
                                       continue label163;
                                    }
                                 case -1894325526:
                                    io var10000;
                                    io var10001;
                                    String var10002;
                                    BlockPos var10003;
                                    label125: {
                                       label124: {
                                          try {
                                             var10000 = new io;
                                             var10001 = var10000;
                                             var10002 = var0;
                                             var10003 = D(var2[0]);
                                             if (!"-".equals(var2[1])) {
                                                break label124;
                                             }
                                          } catch (RuntimeException var16) {
                                             var9 = Math.max(
                                                      -1304948639 - (-1558594483) ^ 1151267915,
                                                      1930152750
                                                   )
                                                   - (-678252103)
                                                ^ -814433005;
                                             break label163;
                                          }

                                          var9 = Math.max(
                                                   1746823196 * -66431603 ^ -1478530348, -71960238
                                                )
                                                * 260012359
                                             + -1379502178;
                                          break label125;
                                       }

                                       var9 = 303839766;
                                       var9 = ex.bI(var9, 617127850);
                                    }

                                    BlockPos var10004;
                                    switch (var9) {
                                       case -37462181:
                                          gM.f(-1, 1);
                                          jE.g(32);
                                          return null;
                                       case -37462180:
                                       default:
                                          try {
                                             var10004 = null;
                                          } catch (RuntimeException var12) {
                                             var9 = Math.max(
                                                      -1304948639 - (-1558594483) ^ 1151267915,
                                                      1930152750
                                                   )
                                                   - (-678252103)
                                                ^ -814433005;
                                             break label163;
                                          }

                                          var9 = 773224269;
                                          var9 = ex.bJ(var9, 1677224526);
                                          break;
                                       case -37462179:
                                          try {
                                             var10004 = D(var2[1]);
                                          } catch (RuntimeException var11) {
                                             var9 = Math.max(
                                                      -1304948639 - (-1558594483) ^ 1151267915,
                                                      1930152750
                                                   )
                                                   - (-678252103)
                                                ^ -814433005;
                                             break label163;
                                          }

                                          var9 = Math.max(
                                                Math.max(773224269, -2074478761) + (-1174491185),
                                                -1788320164
                                             )
                                             + (-202289416);
                                    }

                                    switch (var9) {
                                       case -603556333:
                                          nu.g(
                                             -5,
                                             13,
                                             0,
                                             -1,
                                             127,
                                             6,
                                             16
                                          );
                                          return null;
                                       case -603556332:
                                       default:
                                          try {
                                             var10001./* $VF: Unable to resugar constructor */<init>(
                                                var10002, var10003, var10004, Long.parseLong(var2[2].trim()), Map.copyOf(var3)
                                             );
                                          } catch (RuntimeException var10) {
                                             var9 = Math.max(
                                                      -1304948639 - (-1558594483) ^ 1151267915,
                                                      1930152750
                                                   )
                                                   - (-678252103)
                                                ^ -814433005;
                                             break label163;
                                          }

                                          var9 = (-393246237) * 729764565 + 1786984737;
                                          switch (var9) {
                                             case 1824041215:
                                                kN.r(-2);
                                                return null;
                                             case 1824041216:
                                             default:
                                                return var10000;
                                          }
                                    }
                              }
                           }
                        }

                        while (true) {
                           switch (var9) {
                              case 1410180198:
                              default:
                                 return null;
                              case 1410180199:
                                 oV.j(2, 1000);
                                 vE.p(-5, -1, 16);
                                 var9 = 321241240 + (350844747) ^ 694066786;
                           }
                        }
                     case -476518750:
                        return null;
                     case -476518749:
                     default:
                        if (var2.length != (4)) {
                           var9 = 1492907335;
                           var9 = ex.bD(var9, 2033664202);
                        } else {
                           var9 = -1126268985 - -649750234;
                        }
                        break;
                     case -476518748:
                        break label175;
                  }
               }

               fH.s(
                  14754,
                  2,
                  2,
                  1,
                  1,
                  8,
                  Double.longBitsToDouble(Long.parseUnsignedLong("6h6jhsrnhl0mh", 32) ^ 7537462163025855185L)
               );
               as.t(
                  (boolean)(1),
                  Long.parseUnsignedLong("89h220ke5s3ek", 32) ^ -8879899975549579820L,
                  Long.parseUnsignedLong("7jf4h7t9o3vnl", 32) ^ -8772045875380879092L,
                  -8
               );
               return null;
            case 1007109101:
               return null;
         }
      }
   }

   public static String A(Iterable<pg> var0) {
      int var4 = -1568047584;
      var4 = ex.bO(var4, 691531683);
      switch (var4) {
         case -557271414:
            as.B(1, Float.intBitsToFloat(-1082130432));
         case -557271415:
         default:
            StringBuilder var1 = new StringBuilder();
            Iterator var2 = var0.iterator();
            var4 = 1095126997;
            var4 = ex.bM(var4, -486714478);

            while (true) {
               switch (var4) {
                  case 1693485059:
                     throw null;
                  case 1693485060:
                     pg var3 = (pg)var2.next();
                     var1.append(C(var3.b()))
                        .append((char)(124))
                        .append(var3.c())
                        .append((char)(124))
                        .append(String.join(";", var3.d()))
                        .append((char)(10));
                     var4 = Math.max(1095126997, -1259885144) - (-598358065);
                     break;
                  case 1693485061:
                     return var1.toString();
                  case 1693485062:
                  default:
                     if (var2.hasNext()) {
                        var4 = 821335356;
                        var4 = ex.bN(var4, -1756646961);
                     } else {
                        var4 = (74238594) - -1698314780
                           ^ -860768780
                           ^ -1041876625;
                     }
               }
            }
      }
   }

   public static List<pg> B(String var0, String var1) {
      int var9 = Math.max(
            Math.max(-1552237721 ^ 1768671050, 1479590213), -1407951467
         )
         + 1963516637
         + 978950437;
      switch (var9) {
         case 127089991:
         default:
            ArrayList var2 = new ArrayList();
            if (var1 == null) {
               var9 = 1815151991;
               var9 = ex.W(var9, -467888893);
            } else {
               var9 = 1234350177;
               var9 = ex.V(var9, 525589442);
            }

            switch (var9) {
               case 2002745771:
               default:
                  return var2;
               case 2002745772:
                  String[] var3 = var1.split("\n");
                  int var4 = var3.length;
                  int var5 = 0;
                  var9 = Math.max(
                        -1279550780 - (-879941928) - (831466550) ^ -273992568,
                        -1648457579
                     )
                     - (225354808);

                  label61:
                  while (true) {
                     String[] var7;
                     switch (var9) {
                        case 1271254787:
                           String var6 = var3[var5];
                           var7 = var6.trim().split("[|]", -1);
                           if (var7.length != (3)) {
                              var9 = -1466049716;
                              var9 = ex.Y(var9, 1129419885);
                           } else {
                              var9 = 966984378;
                              var9 = ex.X(var9, -701014136);
                           }
                           break;
                        case 1271254788:
                           pq.d(
                              Double.longBitsToDouble(Long.parseUnsignedLong("du89uss5m8ml3", 32) ^ -6980228785398064477L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ind6jr7f4nie", 32) ^ 5286564738609864270L)
                           );
                           ow.q(
                              -1,
                              2,
                              14,
                              0,
                              0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("eof90buv3r2a7", 32) ^ -6035632330020910777L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("4do7clhgpqkf8", 32) ^ -499639333521894936L)
                           );
                           var9 = -1882830175
                                 * -126364803
                                 * 1097999943
                                 / 14
                                 * 490531023
                              ^ 1698116812;
                           continue;
                        case 1271254789:
                           return var2;
                        case 1271254790:
                        default:
                           if (var5 < var4) {
                              var9 = -241864277 / 6
                                 - (487470005)
                                 + (1799035504);
                           } else {
                              var9 = 322128544 / (10)
                                 ^ -1291481404
                                 ^ -114571593;
                           }
                           continue;
                     }

                     while (true) {
                        switch (var9) {
                           case -1840515380:
                              var5++;
                              var9 = -1279550780;
                              var9 = ex.Z(var9, -1863760931);
                              continue label61;
                           case -1840515379:
                           default:
                              var9 = Math.max(-1320595372 ^ 1358000901, 1087703995)
                                       / (7)
                                    - -936136862
                                 ^ -750476153;
                              break;
                           case -1840515377:
                              var9 = Math.max(-1320595372 ^ 1358000901, 1087703995)
                                       / (7)
                                    - -936136862
                                 ^ -750476153;
                              break;
                           case -1840515376:
                              tm.n(0, 2, (boolean)((int)-1353318252L ^ true), 0);
                           case -1840515378:
                              try {
                                 var2.add(
                                    new pg(
                                       var0,
                                       D(var7[0]),
                                       Long.parseLong(var7[1].trim()),
                                       List.of(var7[2].split(";", -1))
                                    )
                                 );
                              } catch (RuntimeException var10) {
                                 var9 = (1282811330) + 1388931009 - -18248603;
                                 switch (var9) {
                                    case -1604976354:
                                    default:
                                       var9 = Math.max(-1320595372 ^ 1358000901, 1087703995)
                                                / (7)
                                             - (-936136862)
                                          ^ -750476153;
                                       continue;
                                    case -1604976353:
                                       return qY.ab(14);
                                 }
                              }

                              var9 = 706533258 + -1257650156 - (1289398479);
                        }
                     }
                  }
               case 2002745773:
                  throw null;
            }
         case 127089992:
            throw null;
      }
   }

   private static String C(BlockPos var0) {
      return var0.getX() + " " + var0.getY() + " " + var0.getZ();
   }

   private static BlockPos D(String var0) {
      String[] var1 = var0.trim().split(" ");
      return new BlockPos(
         Integer.parseInt(var1[0]),
         Integer.parseInt(var1[1]),
         Integer.parseInt(var1[2])
      );
   }

   public static Path E(String var0) {
      String var10000 = System.getProperty("user.home");
      String[] var10001 = new String[3];
      var10001[0] = ".alice-client";
      var10001[1] = "autobuild-team";
      var10001[2] = F(var0);
      return Path.of(var10000, var10001);
   }

   public static String F(String var0) {
      int var2 = -1299592381 * 1295868427 ^ -1107187551 ^ 496038402;

      while (true) {
         switch (var2) {
            case -1574749374:
            default:
               String var1 = com.nnpg.aliceclient.access.b.p.o(var0);
               if (var1 != null) {
                  var2 = -1907488575 / 10 + 867942089 ^ -814592053;
               } else {
                  var2 = Math.max(1152475358 - 644176464, 1762473186)
                           / 8
                        - (1520193375)
                     ^ 1437220576;
               }

               while (true) {
                  String var10000;
                  switch (var2) {
                     case -416323110:
                        gQ.l();
                        var2 = -1620032925;
                        var2 = ex.G(var2, 432183115);
                        continue;
                     case -416323109:
                     default:
                        return var1;
                     case -416323108:
                        var10000 = "_";
                        var2 = Math.max(
                              Math.max(1760359044, -1765398205)
                                 + (-578842824)
                                 + (-1607148505),
                              -1053431137
                           )
                           ^ 31732776;
                        break;
                     case -416323107:
                        if (var0 == null) {
                           var2 = -2113890481;
                           var2 = ex.H(var2, -387286036);
                        } else {
                           var2 = -83799097
                              - (167783947)
                              + 344067790
                              + (-508807852);
                        }
                        continue;
                     case -416323106:
                        var10000 = var0.replaceAll("[^A-Za-z0-9._-]", "_");
                        var2 = Math.max(
                              Math.max(1760359044, -1765398205)
                                 + (-578842824)
                                 + (-1607148505),
                              -1053431137
                           )
                           ^ 31732776;
                  }

                  switch (var2) {
                     case -414881334:
                        throw null;
                     case -414881333:
                     default:
                        return var10000;
                  }
               }
            case -1574749373:
               eM.g(Double.longBitsToDouble(Long.parseUnsignedLong("1hk7709bn8bdi", 32) ^ -2814495769863377486L));
               var2 = (
                     963924902 * 610537637 / (10)
                        ^ 1855781793
                        ^ 2145088288
                  )
                  + (1417427389);
         }
      }
   }

}
