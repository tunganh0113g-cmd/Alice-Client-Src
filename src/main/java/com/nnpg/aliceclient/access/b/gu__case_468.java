package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.util.PlayerInput;

public final class gu extends Command {
   private static final PlayerInput a = new PlayerInput(
      (boolean)((int)1645058351L ^ true),
      (boolean)((int)-677277653L ^ true),
      (boolean)(0),
      (boolean)(0),
      (boolean)((int)67136408L ^ true),
      (boolean)(1),
      (boolean)(0)
   );
public gu() {
      super("dismount", "Gets you off the entity you are riding.");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.executes(var1x -> {
         this.a();
         return 1;
      });
   }

   private void a() throws CommandSyntaxException {
      int var2 = ((1402656487) - (274744262) ^ 1449687922 ^ -107863602)
            * -884075181
         + -1255077798;
      switch (var2) {
         case 890390336:
            iC.q(
               9,
               0,
               -1,
               15,
               1,
               0
            );
            return;
         case 890390337:
         default:
            MinecraftClient var1 = requireWorld();
            if (!var1.player.hasVehicle()) {
               var2 = 1367210432;
               var2 = iG.a(var2, 1284301094);
            } else {
               var2 = -981313030 / (10) / (4)
                  - 1717604036
                  + (-1682150722);
            }

            switch (var2) {
               case 870679711:
               default:
                  this.info("You are not riding anything.");
                  return;
               case 870679712:
                  return;
               case 870679713:
                  var1.getNetworkHandler().sendPacket(new PlayerInputC2SPacket(a));
            }
      }
   }

}
