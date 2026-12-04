package com.nnpg.aliceclient.core.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.nnpg.aliceclient.access.b.er;
import com.nnpg.aliceclient.access.b.lA;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
public final class SettingArgumentType implements ArgumentType<String> {
   public static final String NAME = "setting";
public static Setting<?> get(CommandContext<?> var0) throws CommandSyntaxException {
      Module var1 = lA.a(var0);
      String var2 = (String)var0.getArgument("setting", String.class);
      Setting var3 = var1.settings.get(var2);
      if (var3 == null) {
         throw er.a(var1.title + " has no setting named " + var2 + ".");
      } else {
         return var3;
      }
   }

   public String parse(StringReader var1) {
      return var1.readUnquotedString();
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      Module var3 = moduleTyped(var1);
      if (var3 != null) {
         String var4 = var2.getRemainingLowerCase();

         for (SettingGroup var6 : var3.settings) {
            for (Setting var8 : var6) {
               if (var8.name.toLowerCase(Locale.ROOT).startsWith(var4)) {
                  var2.suggest(var8.name);
               }
            }
         }
      }

      return var2.buildFuture();
   }

   private static Module moduleTyped(CommandContext<?> var0) {
      try {
         return lA.a(var0);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

}
