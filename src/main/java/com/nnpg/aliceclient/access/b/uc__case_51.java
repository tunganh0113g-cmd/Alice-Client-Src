package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.EndExtraction;

public record uc(AttachmentScope.Reference<pH> render) implements EndExtraction {
   private final AttachmentScope.Reference<pH> a;
private uc(AttachmentScope.Reference<pH> render) {
      this.a = render;
   }

   public void endExtraction(WorldExtractionContext var1) {
      int var3 = -896300253;
      var3 = pp.a(var3, -604404417);
      pH var2;
      switch (var3) {
         case -1146681461:
            vS.n(
               Double.longBitsToDouble(Long.parseUnsignedLong("9c1itjtlg2kg", 32) ^ 4941630684542798480L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5hu032dicvth", 32) ^ -4812166464907345999L),
               Double.longBitsToDouble(Long.parseUnsignedLong("copst15tgdcl8", 32) ^ -894073336965451096L),
               1,
               1,
               -7,
               Double.longBitsToDouble(Long.parseUnsignedLong("e5pbjdidgh3lo", 32) ^ -2515977906521862472L)
            );
            return;
         case -1146681460:
         default:
            var2 = this.a.get();
            if (var2 != null) {
               var3 = Math.max(
                     (269427676 - (-1600662094) ^ -884588275) / (2),
                     1876421273
                  )
                  + 2121904084;
            } else {
               var3 = -305193964 / 7 ^ 322379956;
            }
      }

      while (true) {
         switch (var3) {
            case -296641941:
               return;
            case -296641940:
               throw null;
            case -296641939:
            default:
               var2.d(var1);
               var3 = -305193964 / (7) ^ 322379956;
         }
      }
   }

}
