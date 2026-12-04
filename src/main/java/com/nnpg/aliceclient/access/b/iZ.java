package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public final class iZ implements ArgumentType<String> {
   public static final String a;
   private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType(var0 -> new LiteralMessage("No fake player named " + var0 + "."));
public static String a(CommandContext<?> var0) {
      return (String)var0.getArgument("fp", String.class);
   }

   public String b(StringReader var1) throws CommandSyntaxException {
      int var4 = Math.max(-627154287 - (-2206306) ^ 1074543570, -765620100)
         - (144276395);

      while (true) {
         switch (var4) {
            case -909896496:
               ly.v(1, Float.intBitsToFloat(1065353216));
               ob.a();
               var4 = Math.max(-1880112943 - -512806881, 1714526664)
                  ^ 1185707785;
               break;
            case -909896495:
            default:
               int var2 = var1.getCursor();
               String var3 = var1.readString();
               if (!gQ.i(var3)) {
                  var4 = 238553404;
                  var4 = cx.d(var4, -186513875);
               } else {
                  var4 = (
                        Math.max(
                              Math.max(-1003384741 - (1762131821), 1000653376),
                              1644836366
                           )
                           ^ 536668763
                     )
                     - 1116374416;
               }

               switch (var4) {
                  case 996955843:
                  default:
                     var1.setCursor(var2);
                     throw b.createWithContext(var1, var3);
                  case 996955844:
                     tj.f(Long.parseUnsignedLong("739774q6mi32t", 32) ^ -8188924175233649757L);
                     ar.e(
                        Float.intBitsToFloat(1088421888),
                        Float.intBitsToFloat(1120403456),
                        (boolean)((int)-903944990L ^ true),
                        Float.intBitsToFloat(1056964608),
                        Float.intBitsToFloat(1056964608),
                        (boolean)(1)
                     );
                     return "";
                  case 996955845:
                     return var3;
               }
         }
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      int var6 = 737352702;
      var6 = cx.c(var6, 707749924);
      switch (var6) {
         case -291418341:
         default:
            String var3 = var2.getRemainingLowerCase();
            Iterator var4 = gQ.l().iterator();
            var6 = -1001324863 * 1831981957
               + -510751700
               + (886642064)
               + 773905600;

            label35:
            while (true) {
               String var5;
               switch (var6) {
                  case -192484418:
                     var5 = (String)var4.next();
                     if (var5.toLowerCase(Locale.ROOT).startsWith(var3)) {
                        var6 = -1087412627 / 15 ^ -822906454;
                     } else {
                        var6 = 1912142383;
                        var6 = cx.b(var6, 916469115);
                     }
                     break;
                  case -192484416:
                     DoAttackEvent.get();
                     ai.s(
                        -1,
                        32,
                        0,
                        13,
                        (boolean)((int)-1364920678L ^ true),
                        -1,
                        (boolean)((int)637038934L ^ true),
                        -7,
                        -1,
                        true,
                        0
                     );
                  case -192484417:
                     return var2.buildFuture();
                  case -192484415:
                  default:
                     if (var4.hasNext()) {
                        var6 = Math.max((-1154083498) * 211500799, 312097152)
                              / 8
                           ^ -153768818;
                     } else {
                        var6 = -285379915;
                        var6 = cx.a(var6, -1686445953);
                     }
                     continue;
               }

               while (true) {
                  switch (var6) {
                     case 895394314:
                        var6 = -1001324863 * (1831981957)
                           + (-510751700)
                           + 886642064
                           + (773905600);
                        continue label35;
                     case 895394315:
                     default:
                        var2.suggest(StringArgumentType.escapeIfRequired(var5));
                        var6 = Math.max((1912142383) + 1046672436, 1718434170)
                              / (14)
                           - (-772649017);
                        break;
                     case 895394316:
                        return null;
                  }
               }
            }
         case -291418340:
            throw null;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ӫոՌ", var10000, 0, 1, 394743130);
      _s = var10000;
      a = _s[0];
}

}
