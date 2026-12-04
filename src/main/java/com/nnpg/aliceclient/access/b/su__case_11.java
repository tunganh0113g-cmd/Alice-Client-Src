package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class su extends Command {
   private static final String a;
   private final Supplier<? extends pW> b;
public su() {
      this(() -> Modules.get().contract(pW.class));
   }

   public su(Supplier<? extends pW> var1) {
      super("fake-player", "Adds, removes and lists client-only fake players.");
      this.b = Objects.requireNonNull(var1, "module");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  ((LiteralArgumentBuilder)literal("add").executes(var1x -> this.a(null)))
                     .then(argument("name", StringArgumentType.string()).executes(var1x -> this.a(StringArgumentType.getString(var1x, "name"))))
               ))
               .then(literal("remove").then(argument("fp", new iZ()).executes(var1x -> this.b(iZ.a(var1x))))))
            .then(literal("clear").executes(var1x -> this.c())))
         .then(literal("list").executes(var1x -> this.d()));
   }

   private int a(String var1) {
      int var4 = -478971059;
      var4 = ku.h(var4, 537834636);
      switch (var4) {
         case 1982436448:
            throw null;
         case 1982436449:
         default:
            pW var2 = this.b.get();
            if (var2 == null) {
               var4 = 111869756
                  + (1630585015)
                  + (-995176448)
                  - (462399345)
                  + 813217953
                  - (1136103466);
            } else {
               var4 = Math.max(1775556106 * (609191949) * (627528441), 1505631647)
                  + (-1543638183);
            }

            dX var10000;
            switch (var4) {
               case -38006537:
                  throw null;
               case -38006536:
                  var10000 = var2.options();
                  var4 = ((-444597506) + (1745840908) + 916164294 - -1027625206)
                        / 4
                     - 1843046045;
                  break;
               case -38006535:
               default:
                  var10000 = dX.a();
                  var4 = -444597506;
                  var4 = ku.e(var4, 1840486499);
            }

            switch (var4) {
               case -2105529642:
                  fH.d(4, 10, 0);
                  ly.u(Double.longBitsToDouble(Long.parseUnsignedLong("cf9ckdfk81j3j", 32) ^ -8647873993275028365L));
               case -2105529643:
               default:
                  dX var3 = var10000;
                  if (var1 == null) {
                     var4 = -1472649969;
                     var4 = ku.f(var4, 1966097823);
                  } else {
                     var4 = (954965900) / (11)
                        - (1911019945)
                        - -668155022;
                  }

                  switch (var4) {
                     case -1156049842:
                        var10000 = var3.b(var1);
                        var4 = Math.max(-340828171, 1722650217) + (-2057699900)
                           ^ -985131139;
                        break;
                     case -1156049841:
                        throw null;
                     case -1156049840:
                     default:
                        var10000 = var3;
                        var4 = -340828171;
                        var4 = ku.g(var4, 1091326142);
                  }

                  switch (var4) {
                     case 693082959:
                        cg.g(
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("b326audpakhva", 32) ^ -1021812493486766102L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("elfmnrfl885h7", 32) ^ 6147087880939640359L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bt4i31kgngeqb", 32) ^ -9123656171424040117L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("28n6e5llh53u5", 32) ^ 1994195429483515845L)
                        );
                     case 693082960:
                     default:
                        gQ.a(var10000);
                        return 1;
                  }
            }
      }
   }

   private int b(String var1) throws CommandSyntaxException {
      int var2 = 1321452965;
      var2 = ku.d(var2, -1148437797);

      while (true) {
         switch (var2) {
            case -1610172026:
               throw er.a("No fake player named " + var1 + ".");
            case -1610172025:
               return 1;
            case -1610172024:
               kF.n(0, 1000, 64, 10);
               dt.o();
               var2 = -2135860087;
               var2 = ku.c(var2, -349198461);
               break;
            case -1610172023:
            default:
               if (gQ.c(var1) == 0) {
                  var2 = (999589193) * (-1414221801) ^ 1346932745;
               } else {
                  var2 = 1955463403 - 493526365 + 1222858233;
               }
         }
      }
   }

   private int c() {
      gQ.return 1;
   }

   private int d() {
      int var4 = 57719860 / (9)
         + (690505621)
         - 705951879
         - (1021924247);
      switch (var4) {
         case -1030957188:
         default:
            List var1 = gQ.l();
            String var10001 = "Fake players: %d";
            Object[] var10002 = new Object[1];
            var10002[0] = var1.size();
            this.info(var10001, var10002);
            Iterator var2 = var1.iterator();
            var4 = (1452995273) * 719031891 + (-1384407509);

            label28:
            while (true) {
               switch (var4) {
                  case 1616302934:
                  default:
                     if (var2.hasNext()) {
                        var4 = -441777507;
                        var4 = ku.b(var4, -1027922400);
                     } else {
                        var4 = -2128990287;
                        var4 = ku.a(var4, 1070054957);
                     }
                     break;
                  case 1616302935:
                     String var3 = (String)var2.next();
                     var10001 = "%s";
                     var10002 = new Object[1];
                     var10002[0] = var3;
                     this.info(var10001, var10002);
                     var4 = 1452995273 * (719031891) + (-1384407509);
                     break;
                  case 1616302936:
                     break label28;
                  case 1616302937:
                     return 1;
               }
            }
         case -1030957187:
      }

      mK.k(
         Double.longBitsToDouble(Long.parseUnsignedLong("fvr9nkldpc1k8", 32) ^ -4633016933311707512L),
         Double.longBitsToDouble(Long.parseUnsignedLong("erbdc1s46tpv5", 32) ^ -1320209935183714331L),
         (boolean)((int)56831313L ^ true),
         1000
      );
      rb.l(
         2,
         10,
         -1,
         2,
         7,
         1,
         0,
         (boolean)((int)2121166596L ^ true)
      );
      return -1;
   }

   static {
      String[] var10000 = new String[1];
      _u("ܲҲҐٖܿ", var10000, 0, 1, -886130808);
      _s = var10000;
      a = _s[0];
}

}
