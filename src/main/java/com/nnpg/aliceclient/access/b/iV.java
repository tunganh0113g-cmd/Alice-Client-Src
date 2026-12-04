package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;

public final class iV implements IListener {
   private final Class<?> a;

   private iV(sN var1, Class var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public Class<?> getTarget() {
      return this.a;
   }

   @Override
   public int getPriority() {
      return -2000000;
   }

   @Override
   public void call(Object var1) {
      int var4 = (-1947449315 + 1728221526) / 8 ^ -1222666742;

      while (true) {
         switch (var4) {
            case 1229081885:
               if (var1 instanceof GameLeftEvent) {
                  var4 = 1628831790;
                  var4 = j.g(var4, -480784606);
               } else {
                  var4 = (205575030) * (-1173725075) + -1010826271;
               }
               break;
            case 1229081886:
               PacketEvent.Send var2 = (PacketEvent.Send)var1;
               this.b.h(var2);
               var4 = 205575030;
               var4 = j.a(var4, -1418587429);
               break;
            case 1229081887:
               return;
            case 1229081888:
               this.b.i();
               var4 = 205575030;
               var4 = j.f(var4, 707063116);
               break;
            case 1229081889:
               if (var1 instanceof SendMovementPacketsEvent.Pre) {
                  var4 = Math.max(-783057773 * (248568425), -679760462)
                        * (1829043621)
                     + 1120001993;
               } else {
                  var4 = -1302920472;
                  var4 = j.e(var4, -671491035);
               }
               break;
            case 1229081890:
               PacketEvent.Sent var3 = (PacketEvent.Sent)var1;
               this.b.j(var3);
               var4 = 205575030;
               var4 = j.d(var4, -242295668);
               break;
            case 1229081891:
               kN.h(-1, 0, 1, 0);
               return;
            case 1229081892:
               this.b.l();
               this.b.m();
               var4 = 205575030 * -1173725075 + -1010826271;
               break;
            case 1229081893:
            default:
               if (var1 instanceof PacketEvent.Send) {
                  var4 = (790479838 - (74633139)) * (832993115) + (404456661);
               } else {
                  var4 = (
                        Math.max((1480698699) - (1066752069), 4925989)
                           ^ 768767769
                           ^ 1305724877
                     )
                     - 795580076;
               }
               break;
            case 1229081894:
               if (var1 instanceof PacketEvent.Sent) {
                  var4 = 1169266573;
                  var4 = j.c(var4, 1280641826);
               } else {
                  var4 = -880763440;
                  var4 = j.b(var4, -639175627);
               }
         }
      }
   }
}
