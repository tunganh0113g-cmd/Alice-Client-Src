package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.ModuleMessages;
import com.nnpg.aliceclient.render.NametagUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class hG implements ModuleMessages {
// $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void send(Module var1, ModuleMessages.Level var2, Text var3) {
      int var6 = -923897325;
      var6 = ds.n(var6, 2033058262);
      MinecraftClient var4;
      switch (var6) {
         case 1884560139:
            oX.g(
               (boolean)((int)1675566380L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("tkja6nalb9ef", 32) ^ 5679718859512587727L),
               Double.longBitsToDouble(Long.parseUnsignedLong("90jq82dkgngf1", 32) ^ 3436044288910934497L),
               1
            );
            as.O(
               256,
               (boolean)(1),
               (boolean)(0),
               (boolean)(0),
               true,
               -7
            );
            return;
         case 1884560140:
         default:
            var4 = MinecraftClient.getInstance();
            if (var4 != null) {
               var6 = 1004985853 * (-2074735795) + (1400832842);
            } else {
               var6 = Math.max((469545391) * 537745259, 2074746557) + -825390932;
            }
      }

      while (true) {
         switch (var6) {
            case 1249355619:
            default:
               if (var4.player != null) {
                  var6 = 1846968067;
                  var6 = ds.h(var6, 737020425);
               } else {
                  var6 = 469545391;
                  var6 = ds.g(var6, 771909391);
               }
               break;
            case 1249355620:
               MutableText var5 = Text.literal("[ALICE] ")
                  .formatted(Formatting.LIGHT_PURPLE)
                  .append(Text.literal("[" + var1.title + "] ").formatted(Formatting.AQUA))
                  .append(Text.empty().formatted(a(var2)).append(var3));
               var4.execute(() -> {
                  if (var4.inGameHud != null) {
                     var4.inGameHud.getChatHud().addMessage(var5);
                  }
               });
               return;
            case 1249355621:
               return;
            case 1249355622:
               AliceClient.LOG.error("[{}] {}", var1.title, var3.getString());
               var6 = 741307492;
               var6 = ds.m(var6, 1151942797);
               break;
            case 1249355623:
               return;
            case 1249355624:
               AliceClient.LOG.info("[{}] {}", var1.title, var3.getString());
               var6 = 741307492 + (-1683736840) + -2103182325;
               break;
            case 1249355625:
               switch (<unrepresentable>.a[var2.ordinal()]) {
                  case 1:
                     var6 = -1734930226 + (1004938674) - -1979347176;
                     continue;
                  case 2:
                     var6 = -1618603185;
                     var6 = ds.j(var6, 1828009149);
                     continue;
                  case 3:
                     var6 = 2078750948;
                     var6 = ds.k(var6, 1156903348);
                     continue;
                  default:
                     var6 = 741307492;
                     var6 = ds.l(var6, -542183794);
                     continue;
               }
            case 1249355626:
               AliceClient.LOG.warn("[{}] {}", var1.title, var3.getString());
               var6 = 741307492 + -1683736840 + (-2103182325);
               break;
            case 1249355627:
               if (var4.inGameHud == null) {
                  var6 = Math.max((469545391) * 537745259, 2074746557)
                     + (-825390932);
               } else {
                  var6 = -1726312168;
                  var6 = ds.i(var6, 2138387672);
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Formatting a(ModuleMessages.Level var0) {
      int var1 = -1872374675;
      var1 = ds.f(var1, 1291391487);

      while (true) {
         Formatting var10000;
         switch (var1) {
            case 1707112574:
            default:
               switch (<unrepresentable>.a[var0.ordinal()]) {
                  case 1:
                     var1 = Math.max((136449289) + -237973998, -1779928784)
                        + 1808637288;
                     continue;
                  case 2:
                     var1 = 794652126;
                     var1 = ds.b(var1, -94605749);
                     continue;
                  case 3:
                     var1 = -914150058;
                     var1 = ds.c(var1, -1125605355);
                     continue;
                  default:
                     var1 = Math.max(Math.max(262137101, 2037839222), 1006670326)
                        - 330726644;
                     continue;
               }
            case 1707112575:
               var10000 = Formatting.RED;
               var1 = -806559788;
               var1 = ds.e(var1, 511706428);
               break;
            case 1707112576:
               var10000 = Formatting.YELLOW;
               var1 = -806559788;
               var1 = ds.d(var1, 10971342);
               break;
            case 1707112577:
               kN.i(-1);
               uK.d();
               var1 = 1821779735;
               var1 = ds.a(var1, -453327386);
               continue;
            case 1707112578:
               throw new MatchException(null, null);
            case 1707112579:
               var10000 = Formatting.GRAY;
               var1 = (-806559788) * (340785219) ^ -279916647;
         }

         switch (var1) {
            case 1768897509:
            default:
               return var10000;
            case 1768897510:
               NametagUtils.end();
               return null;
         }
      }
   }

}
