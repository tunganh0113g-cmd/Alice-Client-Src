package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class aM extends Command {
   private static final String a;
   private static final String b;
   private final Supplier<rK> c;
   private final hQ d;
public aM(Supplier<rK> var1, hQ var2) {
      super("macro", "Makes macros: a key that sends or runs a list of lines. Lines that start with the prefix run as commands.");
      this.c = Objects.requireNonNull(var1, "registry");
      this.d = Objects.requireNonNull(var2, "keybinds");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(
                           var1x -> this.b()
                        ))
                        .then(literal("list").executes(var1x -> this.b())))
                     .then(
                        literal("add")
                           .then(
                              this.a()
                                 .then(
                                    argument("line", StringArgumentType.greedyString())
                                       .executes(var1x -> this.c((String)var1x.getArgument("name", String.class), (String)var1x.getArgument("line", String.class)))
                                 )
                           )
                     ))
                  .then(literal("remove").then(this.a().executes(var1x -> this.d((String)var1x.getArgument("name", String.class))))))
               .then(literal("clear").then(this.a().executes(var1x -> this.e((String)var1x.getArgument("name", String.class))))))
            .then(literal("bind").then(this.a().executes(var1x -> this.f((String)var1x.getArgument("name", String.class))))))
         .then(literal("run").then(this.a().executes(var1x -> this.g((String)var1x.getArgument("name", String.class)))));
   }

   private RequiredArgumentBuilder<gV, String> a() {
      return argument("name", StringArgumentType.word()).suggests((var1, var2) -> {
         for (cN var4 : this.c.get().c()) {
            var2.suggest(var4.a());
         }

         return var2.buildFuture();
      });
   }

   private int b() {
      int var7 = 1549831599;
      var7 = gx.l(var7, 854465536);
      switch (var7) {
         case -1626415257:
         default:
            List var1 = this.c.get().c();
            String var10001 = "--- Macros (%d) ---";
            Object[] var10002 = new Object[1];
            var10002[0] = var1.size();
            this.info(var10001, var10002);
            Iterator var2 = var1.iterator();
            var7 = -1827328578;
            var7 = gx.e(var7, 1677507880);

            label54:
            while (true) {
               switch (var7) {
                  case 1653080954:
                  default:
                     if (var2.hasNext()) {
                        var7 = -1663093461;
                        var7 = gx.g(var7, 1015144178);
                     } else {
                        var7 = 555667929;
                        var7 = gx.f(var7, -48493860);
                     }
                     break;
                  case 1653080955:
                     cN var3 = (cN)var2.next();
                     Keybind var4 = var3.b();
                     var10001 = "%s - %s, %d lines";
                     var10002 = new Object[3];
                     var10002[0] = var3.a();
                     int var10004 = 1;
                     if (var4.isSet()) {
                        var7 = -223396506;
                        var7 = gx.i(var7, 2034649748);
                     } else {
                        var7 = 908899805;
                        var7 = gx.h(var7, 496841082);
                     }

                     String var10005;
                     switch (var7) {
                        case -580475301:
                           var10005 = "no bind";
                           var7 = (593872456 - 2084298896) / 15
                              - (-1650431982);
                           break;
                        case -580475299:
                           FluidWork.containmentGap(
                              (boolean)(1), (boolean)(1), (boolean)((int)-629535134L ^ true)
                           );
                        case -580475300:
                        default:
                           var10005 = var4.toString();
                           var7 = ((593872456) - (2084298896)) / 15
                              - -1650431982;
                     }

                     switch (var7) {
                        case 1551070219:
                           throw null;
                        case 1551070220:
                        default:
                           var10002[var10004] = var10005;
                           var10002[2] = var3.c().size();
                           this.info(var10001, var10002);
                           Iterator var5 = var3.c().iterator();
                           var7 = (1115225372 - (2053128549) ^ 1924268769)
                                 - -527301100
                              ^ 1336853882;

                           while (true) {
                              switch (var7) {
                                 case -1783204297:
                                    var7 = -1827328578;
                                    var7 = gx.k(var7, -408857442);
                                    continue label54;
                                 case -1783204296:
                                 default:
                                    if (var5.hasNext()) {
                                       var7 = Math.max(
                                             (-283277157) / 8 ^ 2014122678,
                                             -1410740625
                                          )
                                          ^ 1046460501;
                                    } else {
                                       var7 = -1319352666;
                                       var7 = gx.j(var7, -1393258580);
                                    }
                                    break;
                                 case -1783204295:
                                    return 1;
                                 case -1783204294:
                                    String var6 = (String)var5.next();
                                    var10001 = "  %s";
                                    var10002 = new Object[1];
                                    var10002[0] = var6;
                                    this.info(var10001, var10002);
                                    var7 = ((1115225372) - (2053128549) ^ 1924268769)
                                          - (-527301100)
                                       ^ 1336853882;
                              }
                           }
                     }
                  case 1653080956:
                     EventBus.LogAction.values();
                     return 1;
                  case 1653080957:
                     return 1;
               }
            }
         case -1626415256:
            return 1;
      }
   }

   private int c(String var1, String var2) throws CommandSyntaxException {
      int var5 = 1110603873;
      var5 = gx.d(var5, 1770392016);

      while (true) {
         switch (var5) {
            case -1928903410:
               if (!cN.j(var2)) {
                  var5 = Math.max(919178846, -1279907363) + 1446885042;
               } else {
                  var5 = 1211423566
                     + (-1360972209)
                     + (1699700705)
                     + 1393479926
                     + (-577568099);
               }
               break;
            case -1928903409:
               throw er.a("A macro name is one word of up to 32 characters.");
            case -1928903408:
               throw er.a("A line is 1 to 256 characters and is not blank.");
            case -1928903407:
               rK var3 = this.c.get();
               cN var4 = var3.b(var1);
               if (var4 == null) {
                  var5 = -670158990;
                  var5 = gx.c(var5, -980220367);
               } else {
                  var5 = Math.max(-1022136646 * 577776887, 2140959510)
                     - (182626835);
               }

               label31:
               while (true) {
                  switch (var5) {
                     case 1958332673:
                     default:
                        var4 = new cN(var1);
                        var3.e(var4);
                        var5 = Math.max(-1022136646 * (577776887), 2140959510)
                           - 182626835;
                        break;
                     case 1958332674:
                        eT.h(
                           2,
                           12,
                           0,
                           -1,
                           -8,
                           -2,
                           3,
                           0,
                           0,
                           4,
                           14
                        );
                        iC.s(0, 2, 0);
                     case 1958332675:
                        break label31;
                  }
               }

               var4.d(var2);
               String var10001 = "Added line %d to macro %s.";
               Object[] var10002 = new Object[2];
               var10002[0] = var4.c().size();
               var10002[1] = var4.a();
               this.info(var10001, var10002);
               return 1;
            case -1928903406:
               aA.i(
                  100,
                  0,
                  1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("2v0sun08rut54", 32) ^ 8045573772729611428L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("639nqupchltej", 32) ^ 2424901385349428691L)
               );
               uR.c();
               var5 = 1718499334;
               var5 = gx.a(var5, 1672046804);
               break;
            case -1928903405:
            default:
               if (!cN.i(var1)) {
                  var5 = 213121877 * 894621423 / 4
                     + (1094958760)
                     + 825022929;
               } else {
                  var5 = 1049412336;
                  var5 = gx.b(var5, 1056110656);
               }
         }
      }
   }

   private int d(String var1) throws CommandSyntaxException {
      cN var2 = this.h(var1);
      this.c.get().f(var2.a());
      String var10001 = "Removed macro %s.";
      Object[] var10002 = new Object[1];
      var10002[0] = var2.a();
      this.info(var10001, var10002);
      return 1;
   }

   private int e(String var1) throws CommandSyntaxException {
      cN var2 = this.h(var1);
      int var3 = var2.c().size();
      var2.e();
      String var10001 = "Cleared %d lines from macro %s.";
      Object[] var10002 = new Object[2];
      var10002[0] = var3;
      var10002[1] = var2.a();
      this.info(var10001, var10002);
      return 1;
   }

   private int f(String var1) throws CommandSyntaxException {
      cN var2 = this.h(var1);
      this.d.e(var2.b(), () -> {
         Keybind var2x = var2.b();
         if (var2x.isSet()) {
            String var10001x = "Bound macro %s to %s.";
            Object[] var10002x = new Object[2];
            var10002x[0] = var2.a();
            var10002x[1] = var2x;
            this.info(var10001x, var10002x);
         } else {
            String var3 = "Removed the bind of macro %s.";
            Object[] var4 = new Object[1];
            var4[0] = var2.a();
            this.info(var3, var4);
         }
      });
      String var10001 = "Press a key or mouse button to bind macro %s. Escape removes the bind.";
      Object[] var10002 = new Object[1];
      var10002[0] = var2.a();
      this.info(var10001, var10002);
      return 1;
   }

   private int g(String var1) throws CommandSyntaxException {
      cN var2 = this.h(var1);
      String var10001 = "Running macro %s.";
      Object[] var10002 = new Object[1];
      var10002[0] = var2.a();
      this.info(var10001, var10002);
      this.c.get().h(var2);
      return 1;
   }

   private cN h(String var1) throws CommandSyntaxException {
      int var3 = ((-452188200) * (159428085) + (380827748) ^ 755982757)
         + 416131603
         + -1544571723;
      cN var2;
      switch (var3) {
         case -401943936:
            return null;
         case -401943935:
         default:
            var2 = this.c.get().b(var1);
            if (var2 == null) {
               var3 = ((582140698) - (904447157)) / 7 * (-82089941)
                     - 1976955684
                  ^ -1999365081;
            } else {
               var3 = -104662209;
               var3 = gx.m(var3, 564883885);
            }
      }

      while (true) {
         switch (var3) {
            case 1258628348:
            default:
               throw er.a("No macro named " + var1 + ".");
            case 1258628349:
               af.h();
               hQ.b();
               var3 = Math.max(
                     Math.max(237509684 + -1880758616, 940349037),
                     -219163138
                  )
                  ^ -1582821356;
               break;
            case 1258628350:
               return var2;
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("֣շؘ݀ҵܱۏҖ٘ڧ", var10000, 0, 2, -1221137918);
      _s = var10000;
      a = _s[0];
      b = _s[1];
}

}
