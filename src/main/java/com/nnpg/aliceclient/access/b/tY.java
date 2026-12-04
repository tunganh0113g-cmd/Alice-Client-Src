package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class tY extends DelegatingInput {
   public final ClientPlayerEntity a;
   public final float b;
   public final float c;
   public final float d;
   public final float e;
   public boolean f;
   private final AttachmentScope.Reference<Module> g;
public tY(Input var1, ClientPlayerEntity var2, float var3, float var4, float var5, float var6, AttachmentScope.Reference<Module> var7) {
      super(var1);
      this.a = var2;
      this.b = var3;
      this.c = var4;
      this.d = var5;
      this.e = var6;
      this.g = var7;
   }

   @Override
   public void onActiveTick() {
      int var3 = -1304837250;
      var3 = bq.b(var3, -1422478307);
      Module var1;
      switch (var3) {
         case -1667188097:
         default:
            var1 = this.g.get();
            if (var1 instanceof bx) {
               var3 = Math.max(
                     Math.max(-326918161, -158038146) / (7),
                     414104110
                  )
                  + (876531734);
            } else {
               var3 = -2103707375 / 11 ^ -1200334191;
            }
            break;
         case -1667188096:
            py.l(-1);
            ua.s(Long.parseUnsignedLong("e4uc2ss06r7kk", 32) ^ 2127525420299608419L, Long.parseUnsignedLong("7qma492ujapi5", 32) ^ 9032325606870967879L);
            return;
      }

      while (true) {
         switch (var3) {
            case 1290635842:
               return;
            case 1290635843:
               BetterChatBridge.keepHistory();
               jU.e(
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1065353216)
               );
            case 1290635844:
            default:
               bx var2 = (bx)var1;
               var2.onKnockbackDirectionInputTick(this);
               var3 = 320946601;
               var3 = bq.a(var3, -844119693);
         }
      }
   }

   public void a(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

}
