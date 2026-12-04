package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ji extends DelegatingInput {
   private final ClientPlayerEntity a;
   private final dW b;
   private final boolean c;
   private boolean d;
   private float e;
   private float f;
private ji(gD var1, Input var2, ClientPlayerEntity var3, dW var4, boolean var5) {
      super(var2);
      this.g = var1;
      this.a = var3;
      this.b = var4;
      this.c = var5;
   }

   private boolean a() {
      return this.d;
   }

   @Override
   public void onActiveTick() {
      int var6 = (Math.max((1517843811) - (-1073019969), -1823932781) ^ -787063202)
            + 1432023042
         ^ -98209606;

      while (true) {
         PlayerInput var10000;
         switch (var6) {
            case 1525903169:
               if (this.g.j.player.input != this) {
                  var6 = Math.max(845829482, 984534483) - (-541368687);
               } else {
                  var6 = 1236919084;
                  var6 = hz.b(var6, 758725043);
               }
               continue;
            case 1525903170:
               return;
            case 1525903171:
               var10000 = this.delegate().playerInput;
               var6 = (
                        Math.max(-775277707, -792693175) * 1392456729
                           - (1678460078)
                     )
                     * (-1592737937)
                  ^ -61284766;
               break;
            case 1525903172:
               var10000 = PlayerInput.DEFAULT;
               var6 = -775277707;
               var6 = hz.c(var6, 1512611662);
               break;
            case 1525903173:
               aG.e(Double.longBitsToDouble(Long.parseUnsignedLong("9lof70nb2br69", 32) ^ 2671170066261077193L));
               return;
            case 1525903174:
            default:
               if (this.g.j.player == this.a) {
                  var6 = -1283830245;
                  var6 = hz.a(var6, -622457414);
               } else {
                  var6 = Math.max(845829482, 984534483) - (-541368687);
               }
               continue;
            case 1525903175:
               if (this.delegate().playerInput == null) {
                  var6 = (-356027261) / 13 / 6 * -521026039
                     + (-413623224);
               } else {
                  var6 = (((1417092722) + 1565419047) * 716006397 ^ 1082209756)
                     - (745378982);
               }
               continue;
         }

         PlayerInput var1;
         Vec2f var2;
         label40:
         switch (var6) {
            case 1215930547:
            default:
               var1 = var10000;
               var2 = this.delegate().getMovementInput();
               this.e = this.a.getYaw();
               this.f = this.a.getPitch();
               if (GrimCombatCoordinator.serverLookKnown()) {
                  var6 = (-279021895 / (13) + (1667513318) ^ 1830982115)
                     + (790609310);
               } else {
                  var6 = Math.max(
                        (-1923936646) / 4 - (1803082027) ^ -2035714110,
                        -574490345
                     )
                     ^ -818973243;
               }

               switch (var6) {
                  case 1046341745:
                  default:
                     var15 = GrimCombatCoordinator.serverYaw();
                     var6 = 1239499037;
                     var6 = hz.d(var6, 1289208371);
                     break label40;
                  case 1046341746:
                     throw null;
                  case 1046341747:
                     var15 = this.e;
                     var6 = 1239499037;
                     var6 = hz.e(var6, -1631566596);
                     break label40;
               }
            case 1215930548:
               return;
         }

         while (true) {
            switch (var6) {
               case -528480106:
                  nu.e(
                     256,
                     0,
                     13,
                     0,
                     Float.intBitsToFloat(1120403456)
                  );
                  oY.r(1, (boolean)(1));
                  var6 = 175459384 * (93845023) ^ 905966235;
                  break;
               case -528480105:
               default:
                  float var3 = var15;
                  float var4 = gD.ab(this.b.a(), var3);
                  PlayerInput var5 = fX.a(var1, var2, this.e, var4);
                  this.setState(var5, gD.aa(var5));
                  this.a.setYaw(var4);
                  this.a.setPitch(this.b.b());
                  this.d = (boolean)(1);
                  return;
            }
         }
      }
   }

   private void b(boolean var1) {
      int var2 = 1264837445;
      var2 = hz.g(var2, -319026947);

      while (true) {
         switch (var2) {
            case 1313257082:
               cw.j(
                  2,
                  0,
                  -5,
                  100,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ok7g4i9qktma", 32) ^ 5499159184906286794L),
                  0
               );
            case 1313257084:
               if (!this.c) {
                  var2 = Math.max(
                        ((-1594605311) + (1823890960)) * 1540718095 - (-216642496),
                        1919241362
                     )
                     + (-605984276);
               } else {
                  var2 = (353935404 * 23743449 * 1292645875 - 1878863733)
                        / (4)
                     + 1665377935;
               }
               break;
            case 1313257083:
               this.d = (boolean)(0);
               return;
            case 1313257085:
               if (this.g.j.player != this.a) {
                  var2 = -1093529955 - (1888180252);
               } else {
                  var2 = (1258633403) / 11 - -1198835869;
               }
               break;
            case 1313257086:
               this.a.setYaw(this.e);
               this.a.setPitch(this.f);
               var2 = 353935404;
               var2 = hz.f(var2, -1977640369);
               break;
            case 1313257087:
               if (!var1) {
                  var2 = 1397081375 * 112849119 - (-776728699);
               } else {
                  var2 = Math.max(
                        ((-1594605311) + (1823890960)) * 1540718095
                           - -216642496,
                        1919241362
                     )
                     + -605984276;
               }
               break;
            case 1313257088:
            default:
               if (this.d) {
                  var2 = Math.max(120959419 - (-2135623951), 948534060) * 153692889
                        - (-968012497)
                     ^ -1271143072;
               } else {
                  var2 = -1093529955 - (1888180252);
               }
               break;
            case 1313257089:
               return;
         }
      }
   }

}
