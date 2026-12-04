package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Objects;

public final class oc extends Command {
   private final Modules a;
public oc(Modules var1) {
      String var10001 = "toggle";
      String var10002 = "Switches a module on or off. Add on or off to set it.";
      String[] var10003 = new String[1];
      var10003[0] = "t";
      super(var10001, var10002, var10003);
      this.a = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)argument("module", new lA(this.a)).executes(var1x -> {
         Module var2 = lA.a(var1x);
         var2.toggle();
         this.a(var2);
         return 1;
      })).then(literal("on").executes(var1x -> {
         Module var2 = lA.a(var1x);
         var2.enable();
         this.a(var2);
         return 1;
      }))).then(literal("off").executes(var1x -> {
         Module var2 = lA.a(var1x);
         var2.disable();
         this.a(var2);
         return 1;
      })));
   }

   private void a(Module var1) {
      int var2 = Math.max(473047389 - (1164660944), -1489993498)
         - (-392803465)
         - 539633543;

      while (true) {
         switch (var2) {
            case -838443634:
               nQ.y(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8mlf2ht7u4gl4", 32) ^ -3794878005841345884L),
                  10,
                  -11642,
                  Double.longBitsToDouble(Long.parseUnsignedLong("38knduv9o3r8d", 32) ^ 8362038781804670221L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2j6p8rcflfni7", 32) ^ -7603438624296149433L),
                  -2
               );
               fe.real();
               var2 = ((540530336) * -854787189 ^ 946799384) / (10)
                  ^ 1310987522
                  ^ -1277664174;
               break;
            case -838443633:
            default:
               String var10001 = "%s is %s.";
               Object[] var10002 = new Object[2];
               var10002[0] = var1.title;
               int var10004 = 1;
               if (var1.isActive()) {
                  var2 = -812059280;
                  var2 = pO.a(var2, -231838052);
               } else {
                  var2 = 26771986 + 221770071 + (-1951401785) + 1146751684;
               }

               String var10005;
               switch (var2) {
                  case -556108044:
                     var10005 = "off";
                     var2 = 2020799818;
                     var2 = pO.c(var2, 2004495300);
                     break;
                  case -556108043:
                     return;
                  case -556108042:
                  default:
                     var10005 = "on";
                     var2 = 2020799818;
                     var2 = pO.b(var2, 844039981);
               }

               switch (var2) {
                  case -1334840700:
                     E.a();
                  case -1334840699:
                  default:
                     var10002[var10004] = var10005;
                     this.info(var10001, var10002);
                     return;
               }
         }
      }
   }

}
