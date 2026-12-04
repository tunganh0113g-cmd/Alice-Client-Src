package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.utils.InvUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class aF extends Command {
   private static final String a;
public aF() {
      super("hclip", "Moves you forward through blocks, in the direction you face. Negative values go back.");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(argument("blocks", DoubleArgumentType.doubleArg()).executes(var1x -> {
         this.a((Double)var1x.getArgument("blocks", Double.class));
         return 1;
      }));
   }

   private void a(double var1) throws CommandSyntaxException {
      int var11 = 1009211770;
      var11 = hc.d(var11, 787562273);

      while (true) {
         switch (var11) {
            case 1670191698:
               iO.s(Float.intBitsToFloat(-1082130432));
               var11 = -1070449158;
               var11 = hc.a(var11, 1284703142);
               break;
            case 1670191699:
            default:
               if (!Double.isFinite(var1)) {
                  var11 = Math.max(-1503792095, -1355759589)
                     + (1020485470)
                     + (2005465820);
               } else {
                  var11 = -1827195773;
                  var11 = hc.b(var11, 497441223);
               }
               break;
            case 1670191700:
               MinecraftClient var3 = requireWorld();
               ClientPlayerEntity var4 = var3.player;
               Vec3d var5 = Vec3d.fromPolar(Float.intBitsToFloat(0), var4.getYaw()).normalize();
               double var6 = var5.x * var1;
               double var8 = var5.z * var1;
               if (var4.hasVehicle()) {
                  var11 = Math.max(132931570, -207582665)
                     - (-882471822)
                     + (-427963373)
                     + -1778155559;
               } else {
                  var11 = ((50300913) - (1876483593)) / 7
                     - (929832299);
               }

               while (true) {
                  switch (var11) {
                     case -1190715539:
                        var4.setPosition(var4.getX() + var6, var4.getY(), var4.getZ() + var8);
                        String var10001 = "Moved %.2f blocks forward.";
                        Object[] var10002 = new Object[1];
                        var10002[0] = var1;
                        this.info(var10001, var10002);
                        return;
                     case -1190715538:
                        InvUtils.swapBack();
                     case -1190715540:
                     default:
                        Entity var10 = var4.getVehicle();
                        var10.setPosition(var10.getX() + var6, var10.getY(), var10.getZ() + var8);
                        var11 = 50300913;
                        var11 = hc.c(var11, 1643471697);
                  }
               }
            case 1670191701:
               throw er.a("The distance must be a finite number.");
         }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("բۍѤٞܜԾ݄", var10000, 0, 1, 299048340);
      _s = var10000;
      a = _s[0];
}

}
