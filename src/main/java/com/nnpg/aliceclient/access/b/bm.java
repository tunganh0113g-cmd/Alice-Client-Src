package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.function.Consumer;

public final class bm implements Consumer<String> {
   private final AttachmentScope.Reference<Consumer<String>> a;

   private bm(AttachmentScope.Reference<Consumer<String>> var1) {
      this.a = var1;
   }

   public void a(String var1) {
      int var3 = ((-1765578550) + (-1687017547) - -1489897332) * -999475915
         ^ -490457819;
      Consumer var2;
      switch (var3) {
         case -1502678679:
            sZ.N();
            return;
         case -1502678678:
         default:
            var2 = this.a.get();
            if (var2 != null) {
               var3 = 1556873398;
               var3 = fP.a(var3, 66668368);
            } else {
               var3 = -1938699689 - (-1583576643) - 326386979;
            }
      }

      while (true) {
         switch (var3) {
            case -681510027:
            default:
               var2.accept(var1);
               var3 = -1938699689 - -1583576643 - (326386979);
               break;
            case -681510026:
               dM.a();
               var3 = (840038961 + (-343375249)) * -590634125 ^ -800742952;
               break;
            case -681510025:
               return;
         }
      }
   }
}
