package com.nnpg.aliceclient.bridge;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;

public final class SmpPaymentBridge {
   private static volatile SmpPaymentBridge.Payment payment;
   private static volatile SmpPaymentBridge.Balance balance;
   private static volatile SmpPaymentBridge.Players players;
   private static volatile SmpPaymentBridge.Suggestions suggestions;
   private static volatile SmpPaymentBridge.Completion completion;

   private SmpPaymentBridge() {
   }

   public static void installPayment(Object var0, Predicate<String> var1, Predicate<String> var2) {
      if (var0 != null && var1 != null && var2 != null) {
         payment = new SmpPaymentBridge.Payment(var0, var1, var2);
      }
   }

   public static void installBalance(Object var0, UnaryOperator<Scoreboard> var1, UnaryOperator<Text> var2, UnaryOperator<Text> var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         balance = new SmpPaymentBridge.Balance(var0, var1, var2, var3);
      }
   }

   public static void installPlayers(Object var0, UnaryOperator<List<PlayerListEntry>> var1) {
      if (var0 != null && var1 != null) {
         players = new SmpPaymentBridge.Players(var0, var1);
      }
   }

   public static void installSuggestions(Object var0, BiPredicate<ClientPlayNetworkHandler, CommandSuggestionsS2CPacket> var1) {
      if (var0 != null && var1 != null) {
         suggestions = new SmpPaymentBridge.Suggestions(var0, var1);
      }
   }

   public static synchronized void installCompletion(
      Object var0, Supplier<String> var1, Function<String, List<String>> var2, BiFunction<String, Integer, OrderedText> var3
   ) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         completion = new SmpPaymentBridge.Completion(var0, var1, var2, var3);
      }
   }

   public static String completionCommand() {
      SmpPaymentBridge.Completion var0 = completion;
      return var0 == null ? null : var0.command.get();
   }

   public static List<String> completionNames(String var0) {
      SmpPaymentBridge.Completion var1 = completion;
      return var1 != null && var0 != null ? var1.candidates.apply(var0) : List.of();
   }

   public static OrderedText completionText(String var0, int var1) {
      SmpPaymentBridge.Completion var2 = completion;
      return var2 != null && var0 != null ? var2.format.apply(var0, var1) : null;
   }

   public static synchronized void uninstall(Object var0) {
      if (payment != null && payment.owner == var0) {
         payment = null;
      }

      if (balance != null && balance.owner == var0) {
         balance = null;
      }

      if (players != null && players.owner == var0) {
         players = null;
      }

      if (suggestions != null && suggestions.owner == var0) {
         suggestions = null;
      }

      if (completion != null && completion.owner == var0) {
         completion = null;
      }
   }

   public static boolean consume(String var0) {
      SmpPaymentBridge.Payment var1 = payment;
      return var1 != null && var0 != null && var1.consume.test(var0);
   }

   public static boolean suggestions(ClientPlayNetworkHandler var0, CommandSuggestionsS2CPacket var1) {
      SmpPaymentBridge.Suggestions var2 = suggestions;
      return var2 != null && var1 != null && var2.consume.test(var0, var1);
   }

   public static boolean blocks(String var0) {
      SmpPaymentBridge.Payment var1 = payment;
      return var1 != null && var0 != null && var1.matches.test(var0);
   }

   public static Scoreboard sidebar(Scoreboard var0) {
      SmpPaymentBridge.Balance var1 = balance;
      if (var1 == null) {
         return var0;
      }

      Scoreboard var2 = var1.sidebar.apply(var0);
      return var2 == null ? var0 : var2;
   }

   public static Text incoming(Text var0) {
      SmpPaymentBridge.Balance var1 = balance;
      if (var1 != null && var0 != null) {
         Text var2 = var1.incoming.apply(var0);
         return var2 == null ? var0 : var2;
      } else {
         return var0;
      }
   }

   public static Text overlay(Text var0) {
      SmpPaymentBridge.Balance var1 = balance;
      if (var1 != null && var0 != null) {
         Text var2 = var1.overlay.apply(var0);
         return var2 == null ? var0 : var2;
      } else {
         return var0;
      }
   }

   public static List<PlayerListEntry> players(List<PlayerListEntry> var0) {
      SmpPaymentBridge.Players var1 = players;
      if (var1 != null && var0 != null) {
         List var2 = var1.transform.apply(var0);
         return var2 == null ? var0 : var2;
      } else {
         return var0;
      }
   }

   private record Balance(Object owner, UnaryOperator<Scoreboard> sidebar, UnaryOperator<Text> incoming, UnaryOperator<Text> overlay) {
   }

   private record Completion(Object owner, Supplier<String> command, Function<String, List<String>> candidates, BiFunction<String, Integer, OrderedText> format) {
   }

   private record Payment(Object owner, Predicate<String> consume, Predicate<String> matches) {
   }

   private record Players(Object owner, UnaryOperator<List<PlayerListEntry>> transform) {
   }

   public interface ReceiptOwner {
      boolean isActive();

      void showReceipt(String var1, String var2);
   }

   private record Suggestions(Object owner, BiPredicate<ClientPlayNetworkHandler, CommandSuggestionsS2CPacket> consume) {
   }
}
