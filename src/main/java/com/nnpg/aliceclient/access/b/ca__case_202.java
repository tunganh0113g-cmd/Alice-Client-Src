package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ca extends DelegatingInput {
private ca(ba var1, Input var2) {
      super(var2);
      this.a = var1;
   }

   @Override
   public void onActiveTick() {
      int var3 = (-1163719312) / 2 ^ -1748861203;

      while (true) {
         PlayerInput var10000;
         switch (var3) {
            case 1251211348:
               throw null;
            case 1251211349:
            default:
               if (this.a.e != null) {
                  var3 = -216696234;
                  var3 = lK.b(var3, 892577225);
               } else {
                  var3 = 307425737;
                  var3 = lK.a(var3, -238952316);
               }
               continue;
            case 1251211350:
               var10000 = PlayerInput.DEFAULT;
               var3 = -341671605;
               var3 = lK.h(var3, 1100153774);
               break;
            case 1251211351:
               var10000 = this.delegate().playerInput;
               var3 = -341671605;
               var3 = lK.i(var3, 1364434914);
               break;
            case 1251211352:
               if (this.a.c.player.input != this) {
                  var3 = 307425737;
                  var3 = lK.f(var3, 1342244083);
               } else {
                  var3 = -2108786474 * -1455198333 + (-328852325) + -1012974532;
               }
               continue;
            case 1251211353:
               if (this.delegate().playerInput == null) {
                  var3 = 264381765;
                  var3 = lK.g(var3, 1614322977);
               } else {
                  var3 = -1906112095 - (1137643850);
               }
               continue;
            case 1251211354:
               if (this.a.e.f == nh.b) {
                  var3 = 1703967240;
                  var3 = lK.c(var3, 498267078);
               } else {
                  var3 = 307425737 - -438775667 - (-505009953);
               }
               continue;
            case 1251211355:
               if (ba.a == this.a) {
                  var3 = -129899610;
                  var3 = lK.e(var3, -1244702095);
               } else {
                  var3 = 307425737;
                  var3 = lK.d(var3, -202098607);
               }
               continue;
            case 1251211356:
               if (this.a.c.player != null) {
                  var3 = 1177062738 / (5) + (1015798805);
               } else {
                  var3 = (307425737) - (-438775667) - -505009953;
               }
               continue;
            case 1251211357:
               return;
         }

         while (true) {
            switch (var3) {
               case -1008060007:
               default:
                  PlayerInput var1 = var10000;
                  PlayerInput var2 = new PlayerInput(
                     (boolean)((int)176396882L ^ true),
                     (boolean)(0),
                     (boolean)((int)1308314618L ^ true),
                     (boolean)((int)-43774034L ^ true),
                     (boolean)((int)1257684788L ^ true),
                     var1.sneak(),
                     (boolean)((int)792311497L ^ true)
                  );
                  this.setState(var2, Vec2f.ZERO);
                  this.a.c.player.setSprinting((boolean)((int)1954955416L ^ true));
                  this.a.h = this.a.c.player;
                  this.a.e.f = nh.c;
                  return;
               case -1008060006:
                  gM.l(
                     Double.longBitsToDouble(Long.parseUnsignedLong("8slcigqqbe1p7", 32) ^ -3578793221620824281L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("6arl0jarikj71", 32) ^ -2693538940762567455L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("bbvgv37vcro0h", 32) ^ -721104693823152111L),
                     0
                  );
                  rO.f(
                     2,
                     Float.intBitsToFloat(1065353216),
                     Float.intBitsToFloat(-1090519040),
                     Double.longBitsToDouble(Long.parseUnsignedLong("e79fnd0h2v8jj", 32) ^ 6648992451504611955L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3db1vt69lem49", 32) ^ -8548887720224139127L),
                     (boolean)(0),
                     Float.intBitsToFloat(0),
                     0,
                     Float.intBitsToFloat(1073741824),
                     Float.intBitsToFloat(1073741824),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2dkh1rp6hkv4", 32) ^ 4699102754590217188L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("adhlau9ofr92i", 32) ^ -1817577441342938030L),
                     (boolean)(1),
                     Float.intBitsToFloat(-1051721728),
                     10
                  );
                  var3 = Math.max(Math.max(2114423361, 10171164), 1943140719)
                        - 109258971
                     ^ -1718174037;
            }
         }
      }
   }

}
