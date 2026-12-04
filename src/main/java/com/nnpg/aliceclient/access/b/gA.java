package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;

public final class gA {
private gA() {
   }

   public static List<jd> a() {
      int var5 = 567207162;
      var5 = em.e(var5, 1395609389);

      while (true) {
         switch (var5) {
            case -348062606:
               SkyBridge.fog(2);
               var5 = 506249069;
               var5 = em.a(var5, -349898922);
               break;
            case -348062605:
            default:
               MinecraftClient var0 = MinecraftClient.getInstance();
               if (var0 == null) {
                  var5 = -1983513245;
                  var5 = em.b(var5, 2118197456);
               } else {
                  var5 = (1519156925) / 7 - (-1511913284);
               }

               ClientPlayNetworkHandler var10000;
               switch (var5) {
                  case 1728935702:
                  default:
                     var10000 = null;
                     var5 = Math.max((-332896183) * -1942465673, -1082444426)
                        - (164619933);
                     break;
                  case 1728935703:
                     nu.m(0, -3, 2);
                     w.c(3, 16);
                  case 1728935701:
                     var10000 = var0.getNetworkHandler();
                     var5 = Math.max(-332896183 * (-1942465673), -1082444426)
                        - (164619933);
               }

               switch (var5) {
                  case -1247064358:
                     au.a(
                        Double.longBitsToDouble(Long.parseUnsignedLong("b43lsq1tp576j", 32) ^ -984110389944738605L),
                        2,
                        (boolean)((int)-1012098389L ^ true)
                     );
                  case -1247064359:
                  default:
                     ClientPlayNetworkHandler var1 = var10000;
                     if (var1 == null) {
                        var5 = (-1801327130 + (1937005261)) * -861939503
                           + (-2069673502);
                     } else {
                        var5 = -1447038195 ^ 1295733179 ^ 1406930610;
                     }

                     switch (var5) {
                        case -1218925565:
                           return null;
                        case -1218925564:
                           ArrayList var2 = new ArrayList();
                           Iterator var3 = var1.getPlayerList().iterator();
                           var5 = Math.max((1288517041) - (-1283050979), -654498715)
                                 / (16)
                                 * -198914807
                              - (-650646391);

                           while (true) {
                              switch (var5) {
                                 case 2050314998:
                                 default:
                                    if (var3.hasNext()) {
                                       var5 = 992172963;
                                       var5 = em.c(var5, -289964533);
                                    } else {
                                       var5 = (1722823478) / (12) - (-1906746378);
                                    }
                                    break;
                                 case 2050314999:
                                    PlayerListEntry var4 = (PlayerListEntry)var3.next();
                                    var2.add(new jd(var4.getProfile().name(), var4.getProfile().id()));
                                    var5 = 1288517041;
                                    var5 = em.d(var5, 1869156520);
                                    break;
                                 case 2050315000:
                                    FreecamBridge.isRunning();
                                    var5 = (
                                          (238487619 ^ 1740383722 ^ -233037843)
                                                + -22939536
                                             ^ -1576848843
                                       )
                                       - (-229120455);
                                    break;
                                 case 2050315001:
                                    return var2;
                              }
                           }
                        case -1218925563:
                        default:
                           return List.of();
                     }
               }
         }
      }
   }

}
