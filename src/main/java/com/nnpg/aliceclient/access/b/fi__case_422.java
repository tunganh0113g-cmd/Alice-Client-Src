package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public final class fi implements ArgumentType<jd> {
   public static final String a;
   private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType(var0 -> new LiteralMessage("No online player named " + var0 + "."));
   private final Supplier<? extends Collection<jd>> c;
public fi(Supplier<? extends Collection<jd>> var1) {
      this.c = Objects.requireNonNull(var1, "online");
   }

   public static jd a(CommandContext<?> var0) {
      return (jd)var0.getArgument("player", jd.class);
   }

   public jd b(StringReader var1) throws CommandSyntaxException {
      int var6 = -699672325 - 646114041 - (2070887087) + (-760646966);
      switch (var6) {
         case 117646877:
         default:
            int var2 = var1.getCursor();
            String var3 = var1.readUnquotedString();
            Iterator var4 = this.c.get().iterator();
            var6 = (1089591507) + 1858627661 ^ -1263045224;

            while (true) {
               switch (var6) {
                  case 453850295:
                     return null;
                  case 453850296:
                  default:
                     if (var4.hasNext()) {
                        var6 = -495835893;
                        var6 = lR.a(var6, 1961632869);
                     } else {
                        var6 = (-2128068175) + (345821615) - (2058870438);
                     }
                     break;
                  case 453850297:
                     jd var5 = (jd)var4.next();
                     if (var5.a().equalsIgnoreCase(var3)) {
                        var6 = -1387017583;
                        var6 = lR.c(var6, -446053626);
                     } else {
                        var6 = -398334680;
                        var6 = lR.b(var6, 1482895206);
                     }

                     switch (var6) {
                        case -129465985:
                           var6 = 1089591507 + 1858627661 ^ -1263045224;
                           continue;
                        case -129465984:
                           gn.A(
                              (boolean)(1),
                              (boolean)(0),
                              (boolean)(0),
                              (boolean)((int)-160962725L ^ true)
                           );
                        case -129465986:
                        default:
                           return var5;
                     }
                  case 453850298:
                     var1.setCursor(var2);
                     throw b.createWithContext(var1, var3);
               }
            }
         case 117646878:
            return null;
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      int var6 = (296920015 * 1220487653 + 1549712898 ^ 2103591779)
         + 2062549238;
      switch (var6) {
         case -1129697469:
            throw null;
         case -1129697468:
         default:
            String var3 = var2.getRemainingLowerCase();
            Iterator var4 = this.c.get().iterator();
            var6 = Math.max((-1293170021) - (419421282), -577367988)
                  / (8)
               - (-428375514);

            label35:
            while (true) {
               jd var5;
               switch (var6) {
                  case 356204513:
                     var5 = (jd)var4.next();
                     if (var5.a().toLowerCase(Locale.ROOT).startsWith(var3)) {
                        var6 = ((-1965253844) - (637215959) + (-24235524))
                                 / 12
                              + -382129809
                           ^ -1785065548;
                     } else {
                        var6 = -413846591;
                        var6 = lR.f(var6, -65939596);
                     }
                     break;
                  case 356204514:
                     eT.h(
                        -1,
                        32,
                        1,
                        -1,
                        100,
                        2,
                        1,
                        100,
                        1,
                        7,
                        0
                     );
                     return null;
                  case 356204515:
                     return var2.buildFuture();
                  case 356204516:
                  default:
                     if (var4.hasNext()) {
                        var6 = -907474875;
                        var6 = lR.e(var6, 1819991285);
                     } else {
                        var6 = 122144095;
                        var6 = lR.d(var6, -484451192);
                     }
                     continue;
               }

               while (true) {
                  switch (var6) {
                     case 1679325377:
                     default:
                        var2.suggest(var5.a());
                        var6 = -413846591;
                        var6 = lR.g(var6, 1506266407);
                        break;
                     case 1679325378:
                        var6 = Math.max(-1293170021 - 419421282, -577367988)
                              / 8
                           - -428375514;
                        continue label35;
                     case 1679325379:
                        throw null;
                  }
               }
            }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ڡԭؖ҇ܿӥ\u05fa", var10000, 0, 1, 877132600);
      _s = var10000;
      a = _s[0];
}

}
