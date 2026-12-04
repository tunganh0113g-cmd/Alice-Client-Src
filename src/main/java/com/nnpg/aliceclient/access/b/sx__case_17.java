package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.nnpg.aliceclient.core.friend.Friend;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public final class sx implements ArgumentType<Friend> {
   public static final String a;
   private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType(var0 -> new LiteralMessage("Not friends with " + var0 + "."));
   private final Friends c;
public sx(Friends var1) {
      this.c = Objects.requireNonNull(var1, "friends");
   }

   public static Friend a(CommandContext<?> var0) {
      return (Friend)var0.getArgument("friend", Friend.class);
   }

   public Friend b(StringReader var1) throws CommandSyntaxException {
      int var5 = 1919346241;
      var5 = fm.d(var5, -2121070011);
      switch (var5) {
         case -694720125:
         default:
            int var2 = var1.getCursor();
            String var3 = var1.readUnquotedString();
            Friend var4 = this.c.get(var3);
            if (var4 == null) {
               var5 = (882064447) * -2014001995 * (66959909) - (-1398348749)
                  ^ 419401233;
            } else {
               var5 = (-110294444 + (-171168016)) / (13) * -1652661427
                     + (1905602963)
                  ^ -1389354325;
            }

            switch (var5) {
               case -943497227:
               default:
                  var1.setCursor(var2);
                  throw b.createWithContext(var1, var3);
               case -943497226:
                  return var4;
               case -943497225:
                  return null;
            }
         case -694720124:
            throw null;
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      int var6 = Math.max(1303347357, -1105588127)
            * (394005687)
            * (12746413)
         + 457837706;
      switch (var6) {
         case 111188585:
         default:
            String var3 = var2.getRemainingLowerCase();
            Iterator var4 = this.c.getAll().iterator();
            var6 = 195928321 - (1278708746) ^ 1160525141;

            label36:
            while (true) {
               Friend var5;
               switch (var6) {
                  case -94756445:
                     var5 = (Friend)var4.next();
                     if (var5.getName().toLowerCase(Locale.ROOT).startsWith(var3)) {
                        var6 = 382765229;
                        var6 = fm.b(var6, 771023536);
                     } else {
                        var6 = -851377213
                           + (962334949)
                           + (-1713614909);
                     }
                     break;
                  case -94756444:
                     return var2.buildFuture();
                  case -94756443:
                     an.a();
                  case -94756446:
                  default:
                     if (var4.hasNext()) {
                        var6 = (-417785596) + (1942990616) - 1619961465;
                     } else {
                        var6 = -1232787892;
                        var6 = fm.a(var6, 350732942);
                     }
                     continue;
               }

               while (true) {
                  switch (var6) {
                     case -1602657173:
                        var6 = 195928321 - 1278708746 ^ 1160525141;
                        continue label36;
                     case -1602657172:
                        ol.a();
                        var6 = (148241596)
                              / (16)
                              / (3)
                              / 13
                           - (-1691280345);
                        break;
                     case -1602657171:
                     default:
                        var2.suggest(var5.getName());
                        var6 = -38283322;
                        var6 = fm.c(var6, 975889367);
                  }
               }
            }
         case 111188586:
            iB.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("5oieto863tpi", 32) ^ 4808523811532175154L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4vfgadn1ef4ip", 32) ^ 1134355622681612889L),
               Double.longBitsToDouble(Long.parseUnsignedLong("91mr2g2q510gr", 32) ^ 3403422248329052699L),
               -7
            );
            FluidWork.Supply.values();
            return null;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ضӳإܚ\u05ecߵի", var10000, 0, 1, 783134708);
      _s = var10000;
      a = _s[0];
}

}
