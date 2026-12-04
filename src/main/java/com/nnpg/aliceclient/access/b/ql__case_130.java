package com.nnpg.aliceclient.access.b;

import java.net.URI;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.util.Util;

public final class ql {
   private static final Set<String> a = new HashSet<>();
public static synchronized void a() {
      int var0 = (
            (Math.max(1065847155, -1264094200) - 1094530538) * (-1545796647)
               ^ -1464239856
         )
         - -980810403;

      while (true) {
         switch (var0) {
            case -1485894190:
               ed.i(Float.intBitsToFloat(-1082130432), Double.longBitsToDouble(Long.parseUnsignedLong("e1v062ckdofq9", 32) ^ 6848855812683349833L));
               ct.d(11, 1);
               break;
            case -1485894189:
               return;
            case -1485894188:
            default:
               break;
            case -1485894187:
               b = (boolean)(1);
               ClientTickEvents.END_CLIENT_TICK
                  .register(
                     (EndTick)var0x -> {
                        eG var1x = tr.d();
                        if (var1x != null && var1x.d() == ub.e) {
                           String var2 = var1x.f();
                           if (var2 != null && !a.contains(var2) && a.size() < 16) {
                              try {
                                 URI var3 = URI.create(var2);
                                 URI var4 = URI.create("https://auth.aliceclient.xyz");
                                 if (!"https".equalsIgnoreCase(var3.getScheme())
                                    || var3.getUserInfo() != null
                                    || !var4.getHost().equalsIgnoreCase(var3.getHost())
                                    || var3.getPort() != var4.getPort()) {
                                    return;
                                 }

                                 a.add(var2);
                                 Util.getOperatingSystem().open(var3);
                              } catch (RuntimeException var5) {
                                 a.add(var2);
                              }
                           }
                        }
                     }
                  );
               return;
         }

         if (b) {
            var0 = -2033479304;
            var0 = tE.a(var0, 984658837);
         } else {
            var0 = (
                  ((-371320741) / (8) ^ 1747194368) - -402444575
                     ^ 1827691843
               )
               + (-444461459);
         }
      }
   }

}
