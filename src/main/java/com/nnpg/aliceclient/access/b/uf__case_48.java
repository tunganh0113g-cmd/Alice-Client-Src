package com.nnpg.aliceclient.access.b;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class uf {
   public static final int a = 4;
   public static final long b = 5L;
   public static final int c = 20;
private uf() {
   }

   public static boolean a(IOException var0, int[] var1) {
      int var2 = -2039576891;
      var2 = fA.e(var2, 1107695837);

      while (true) {
         switch (var2) {
            case 1301686901:
               return (boolean)(1);
            case 1301686902:
               if ((var1[0] = var1[0] + (1))
                  < (20)) {
                  var2 = -1897355187 + (1250485759) + 1948556334;
               } else {
                  var2 = -1175434831;
                  var2 = fA.d(var2, -1191112847);
               }
               break;
            case 1301686903:
            default:
               if (!(var0 instanceof AccessDeniedException)) {
                  var2 = (
                        Math.max(-1683864579, 613154329) * (2025041359)
                           ^ -601400636
                     )
                     + (-162322302);
               } else {
                  var2 = 1751102829;
                  var2 = fA.c(var2, -915873844);
               }
               break;
            case 1301686904:
               var1[0] = 0;
               return (boolean)((int)-422623435L ^ true);
            case 1301686905:
               sZ.E(-1);
               qk.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ig6v0947qjso", 32) ^ -5282477162006491240L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a2enfasb150pg", 32) ^ -6828882727642430672L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7t0h06af4l9lo", 32) ^ -4713544558220499272L)
               );
               return ln.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("aqgnbfqiuee8", 32) ^ 5001836019871332808L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("11jnjug3gs93", 32) ^ -4650398037741899485L)
               );
            case 1301686906:
               return (boolean)(0);
         }
      }
   }

   public static void b(Path var0, Path var1) throws IOException {
      int var5 = Math.max(-915989714 - -1286291791 - (1263400140), -746439853)
         + -170224618
         + (424369573);
      switch (var5) {
         case -492294898:
         default:
            int var2 = 1;
            var5 = -895102136;
            var5 = fA.a(var5, 134128580);

            label53:
            while (true) {
               switch (var5) {
                  case 324868484:
                     return;
                  case 324868485:
                     gT.d(Long.parseUnsignedLong("4ng07fjnue0rd", 32) ^ 5458370981555274604L);
                     py.B(0, 0);
                     return;
                  case 324868486:
                  default:
                     try {
                        CopyOption[] var10002 = new CopyOption[2];
                        var10002[0] = StandardCopyOption.REPLACE_EXISTING;
                        var10002[1] = StandardCopyOption.ATOMIC_MOVE;
                        Files.move(var0, var1, var10002);
                     } catch (AccessDeniedException var7) {
                        var5 = 1811281119 * (1721635657) ^ 785949495;
                        switch (var5) {
                           case 724157344:
                           default:
                              if (var2 >= 4) {
                                 var5 = Math.max(403188334, 587671817) - (-1517039879);
                              } else {
                                 var5 = -587382402 * (1752204759)
                                    - (1712700895)
                                    - (525295330);
                              }

                              while (true) {
                                 switch (var5) {
                                    case 2104711695:
                                       var2++;
                                       var5 = -895102136 - 1483353270 + -488995616
                                          ^ 1179333364;
                                       continue label53;
                                    case 2104711696:
                                    default:
                                       throw var7;
                                    case 2104711697:
                                       try {
                                          Thread.sleep(Long.parseUnsignedLong("rnj0pef39u35", 32) ^ 999342594971727968L);
                                       } catch (InterruptedException var6) {
                                          var5 = Math.max(
                                                   Math.max(1899425959 ^ 974156194, -1177198404),
                                                   -1518980362
                                                )
                                                - 1670244391
                                             ^ 2056288856;
                                          switch (var5) {
                                             case -1660362107:
                                                uL.d(
                                                   Float.intBitsToFloat(0), Float.intBitsToFloat(1073741824)
                                                );
                                                nQ.a();
                                                return;
                                             case -1660362106:
                                             default:
                                                Thread.currentThread().interrupt();
                                                throw var7;
                                          }
                                       }

                                       var5 = (1779552734 + (1973624797) - -126424691)
                                             * (919392621)
                                          + (716460156);
                                       break;
                                    case 2104711699:
                                       iz.r(Double.longBitsToDouble(Long.parseUnsignedLong("3dfsl6gh7jp7c", 32) ^ 670918920650745068L), 0);
                                    case 2104711698:
                                       var5 = (658668510) + (-2144195516) ^ -637013459;
                                 }
                              }
                           case 724157345:
                              throw null;
                        }
                     }

                     var5 = -208554169;
                     var5 = fA.b(var5, -671818906);
               }
            }
         case -492294897:
            throw null;
      }
   }

}
