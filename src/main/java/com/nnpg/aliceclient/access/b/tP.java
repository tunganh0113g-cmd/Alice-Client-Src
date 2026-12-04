package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.RenderAfterWorldEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.function.Consumer;

public final class tP implements Consumer<String> {
   private final AttachmentScope.Reference<Consumer<String>> a;

   private tP(AttachmentScope.Reference<Consumer<String>> var1) {
      this.a = var1;
   }

   public void a(String var1) {
      int var3 = ((-781502808) - (-672487301)) / 8
         + -2021149156
         - -490374536;
      Consumer var2;
      switch (var3) {
         case -1544401557:
            uK.c(5);
            RenderAfterWorldEvent.get();
         case -1544401558:
         default:
            var2 = this.a.get();
            if (var2 != null) {
               var3 = (-1454937828 * (2077797073) ^ 315570878) / (8)
                  + (-830347678);
            } else {
               var3 = -1634378589;
               var3 = fN.a(var3, 2125677705);
            }
      }

      while (true) {
         switch (var3) {
            case -930041330:
               return;
            case -930041329:
            default:
               var2.accept(var1);
               var3 = (-1634378589) / (7) - 696558675;
               break;
            case -930041328:
               uY.e(-1, 15);
               return;
         }
      }
   }
}
