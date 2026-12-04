package com.nnpg.aliceclient.core.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.access.b.er;
import com.nnpg.aliceclient.access.b.fQ;
import com.nnpg.aliceclient.access.b.gV;
import com.nnpg.aliceclient.utils.ChatUtils;
import java.util.ArrayList;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Formatting;
public abstract class Command {
   public static final int SINGLE_SUCCESS = 1;
   private final String name;
   private final String title;
   private final String description;
   private final List<String> aliases;
   @GeneratedField
   private static String[] V1LxJznArYI7fTBA = new String[5];

   public Command(String var1, String var2, String... var3) {
      this.name = requireWord(var1, V1LxJznArYI7fTBA[2]);
      this.title = fQ.a(this.name);
      this.description = var2 == null ? "" : var2;
      ArrayList var4 = new ArrayList();

      for (String var8 : var3) {
         var4.add(requireWord(var8, V1LxJznArYI7fTBA[3]));
      }

      this.aliases = List.copyOf(var4);
   }

   public final String getName() {
      return this.name;
   }

   public final String getTitle() {
      return this.title;
   }

   public final String getDescription() {
      return this.description;
   }

   public final List<String> getAliases() {
      return this.aliases;
   }

   public abstract void build(LiteralArgumentBuilder<gV> var1);

   public final void pp$f21b6cba$registerTo(CommandDispatcher<gV> var1) {
      var1.register(this.tree(this.name));

      for (String var3 : this.aliases) {
         var1.register(this.tree(var3));
      }
   }

   private LiteralArgumentBuilder<gV> tree(String var1) {
      LiteralArgumentBuilder var2 = LiteralArgumentBuilder.literal(var1);
      this.build(var2);
      return var2;
   }

   public static LiteralArgumentBuilder<gV> literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   public static <T> RequiredArgumentBuilder<gV, T> argument(String var0, ArgumentType<T> var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   public final void info(String var1, Object... var2) {
      this.send(Formatting.GRAY, var1, var2);
   }

   public final void warning(String var1, Object... var2) {
      this.send(Formatting.YELLOW, var1, var2);
   }

   public final void error(String var1, Object... var2) {
      this.send(Formatting.RED, var1, var2);
   }

   public static MinecraftClient requireWorld() throws CommandSyntaxException {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.player != null && var0.getNetworkHandler() != null) {
         return var0;
      } else {
         throw er.a(V1LxJznArYI7fTBA[0]);
      }
   }

   private void send(Formatting var1, String var2, Object... var3) {
      ChatUtils.sendMsg(0, this.title, null, format(var2, var3), var1);
   }

   private static String format(String var0, Object... var1) {
      if (var0 == null) {
         return V1LxJznArYI7fTBA[4];
      }

      if (var1 != null && var1.length != 0) {
         try {
            return String.format(Locale.ROOT, var0, var1);
         } catch (IllegalFormatException var8) {
            StringBuilder var3 = new StringBuilder(var0);

            for (Object var7 : var1) {
               var3.append(' ').append(var7);
            }

            return var3.toString();
         }
      } else {
         return var0;
      }
   }

   private static String requireWord(String var0, String var1) {
      Objects.requireNonNull(var0, var1);
      if (!var0.isBlank() && !var0.chars().anyMatch(Character::isWhitespace)) {
         return var0;
      } else {
         throw new IllegalArgumentException(var1 + V1LxJznArYI7fTBA[1] + var0);
      }
   }

   @Override
   public String toString() {
      return this.name;
   }

   static {
      A3SN4D5JvjDyNloI();
   }

   @GeneratedMethod
   private static String _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(char[] var0, long var1, int var3) {
      int var4 = 825916277 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void A3SN4D5JvjDyNloI() {
      V1LxJznArYI7fTBA[0] = _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(
         new char[]{'㥦', '蟾', 'ᇂ', 'ᜣ', '\ue9d5', '둫', '薎', '豦', '훍', '▊', '菕', '\uf2ad', '⒐', '㊙', '籀'}, 81474L, 315408211
      );
      V1LxJznArYI7fTBA[1] = _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(
         new char[]{'藌', 'ﳂ', 'ၻ', '致', 'ᵋ', '쥭', '鵔', '☚', '䔟', '询', '\ue5f4', '눞', '묌', '誸', '蝱', 'ഝ', '糴', '巯', 'ږ'}, 88696L, -1531293478
      );
      V1LxJznArYI7fTBA[2] = _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(
         new char[]{'歇', '佘', '킿', '夶', '뿼', '\ue6e1', '紺', '戯', '㊇', '넾', '泇', '肊'}, 97518L, -271468265
      );
      V1LxJznArYI7fTBA[3] = _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(
         new char[]{'\udf19', '林', '谳', '〒', '懎', '\uf659', '彚', '\ue827', '籾', '鲥', '칇', '䁪', '쇜'}, 46744L, 1204814203
      );
      V1LxJznArYI7fTBA[4] = _fBjhqG5IAxCqQ7e/* $VF was: 4fBjhqG5IAxCqQ7e */(new char[]{'\ude74', 'Ἶ', '䮆', 'ཛ'}, 65701L, 1557312762);
   }
}
