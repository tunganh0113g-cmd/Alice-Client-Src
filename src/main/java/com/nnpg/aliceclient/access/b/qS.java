package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.utils.PlayerUtils;
import com.nnpg.aliceclient.utils.TickRate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;

public final class qS extends Command {
public qS() {
      super("server", "Shows the server's address, version and brand, your ping and the tick rate.");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.executes(var1x -> {
         this.a();
         return 1;
      });
   }

   private void a() throws CommandSyntaxException {
      int var4 = Math.max((1018545021) * 1518522935, 150871889) + (-98883239);
      MinecraftClient var1;
      ServerInfo var2;
      qS var10000;
      String var10001;
      Object[] var10002;
      Object[] var10003;
      int var10004;
      switch (var4) {
         case 1459532595:
            throw null;
         case 1459532596:
         default:
            var1 = requireWorld();
            if (var1.isIntegratedServerRunning()) {
               var4 = -630605339;
               var4 = rJ.a(var4, 980464579);
            } else {
               var4 = Math.max(Math.max(-901055789, 750398120), 1524657470)
                  - -1467689304;
            }

            switch (var4) {
               case -1302620523:
               default:
                  this.info("Singleplayer.");
                  return;
               case -1302620522:
                  var2 = var1.getCurrentServerEntry();
                  var10000 = this;
                  var10001 = "Address: %s";
                  var10002 = new Object[1];
                  var10003 = var10002;
                  var10004 = 0;
                  if (var2 == null) {
                     var4 = 859163506;
                     var4 = rJ.c(var4, -208222143);
                  } else {
                     var4 = -1744350916;
                     var4 = rJ.b(var4, -1226023989);
                  }
                  break;
               case -1302620521:
                  iQ.n(
                     (boolean)(1),
                     -1,
                     1,
                     (boolean)((int)1879826053L ^ true),
                     (boolean)((int)-1401216780L ^ true),
                     64,
                     (boolean)((int)-1586205272L ^ true)
                  );
                  kN.r(-8);
                  return;
            }
      }

      while (true) {
         String var10005;
         switch (var4) {
            case 2007701071:
               var10005 = var2.version.getString();
               var4 = -1623613611;
               var4 = rJ.g(var4, 1158294661);
               break;
            case 2007701072:
               return;
            case 2007701073:
               var10005 = "unknown";
               var4 = -1623613611;
               var4 = rJ.f(var4, 605438776);
               break;
            case 2007701074:
               if (var2.version == null) {
                  var4 = 1689087497;
                  var4 = rJ.e(var4, -918359917);
               } else {
                  var4 = Math.max(
                        ((-1522074025) + 134551899) * (-1007028801), -1966254356
                     )
                     + -1223291263;
               }
               continue;
            case 2007701075:
               var10005 = var2.address;
               var4 = 169572322;
               var4 = rJ.d(var4, -575937912);
               break;
            case 2007701076:
            default:
               var10005 = "unknown";
               var4 = 685488604 * 1839083559 * (-1051414207)
                  - (568693609);
         }

         switch (var4) {
            case -2146147815:
               var10003[var10004] = var10005;
               var10000.info(var10001, var10002);
               String var3 = var1.getNetworkHandler().getBrand();
               var10001 = "Brand: %s";
               var10002 = new Object[1];
               var10004 = 0;
               if (var3 == null) {
                  var4 = 679827908;
                  var4 = rJ.i(var4, 544127080);
               } else {
                  var4 = -1331362533;
                  var4 = rJ.h(var4, -1037795449);
               }

               switch (var4) {
                  case -954951961:
                     return;
                  case -954951960:
                  default:
                     var10005 = "unknown";
                     var4 = Math.max(-590878512, -1888702171) + 1572924216;
                     break;
                  case -954951959:
                     var10005 = var3;
                     var4 = -590878512;
                     var4 = rJ.j(var4, 652909622);
               }

               switch (var4) {
                  case 982045704:
                  default:
                     var10002[var10004] = var10005;
                     this.info(var10001, var10002);
                     var10001 = "Ping: %d ms";
                     var10002 = new Object[1];
                     var10002[0] = PlayerUtils.getPing();
                     this.info(var10001, var10002);
                     var10001 = "Tick rate: %.2f TPS";
                     var10002 = new Object[1];
                     var10002[0] = TickRate.INSTANCE.getTickRate();
                     this.info(var10001, var10002);
                     return;
                  case 982045705:
                     return;
               }
            case -2146147814:
               throw null;
            case -2146147813:
            default:
               var10003[var10004] = var10005;
               var10000.info(var10001, var10002);
               var10000 = this;
               var10001 = "Version: %s";
               var10002 = new Object[1];
               var10003 = var10002;
               var10004 = 0;
               if (var2 != null) {
                  var4 = 1861015202 / (3) / (10) * 563279263
                     ^ -1503545342;
               } else {
                  var4 = Math.max(1689087497 + 1803359683, -81779846)
                        / (3)
                     - -2034961021;
               }
         }
      }
   }

}
