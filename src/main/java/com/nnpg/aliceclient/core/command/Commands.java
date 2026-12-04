package com.nnpg.aliceclient.core.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.tree.CommandNode;
import com.nnpg.aliceclient.access.b.gA;
import com.nnpg.aliceclient.access.b.gL;
import com.nnpg.aliceclient.access.b.gV;
import com.nnpg.aliceclient.access.b.hQ;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Commands {
   public static final String DEFAULT_PREFIX = ".";
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/Commands");
   private final List<Command> commands = new ArrayList<>();
   private CommandDispatcher<gV> dispatcher = new CommandDispatcher();
   private String prefix;
public static Commands get() {
      return Commands.Global.INSTANCE;
   }

   public Commands() {
      this.prefix = ".";
   }

   public void add(Command var1) {
      Objects.requireNonNull(var1, "command");
      ArrayList var2 = new ArrayList();
      var2.add(var1.getName());
      var2.addAll(var1.getAliases());

      for (Command var4 : this.commands) {
         if (!var4.getName().equals(var1.getName())) {
            for (String var6 : var2) {
               if (var4.getName().equals(var6) || var4.getAliases().contains(var6)) {
                  throw new IllegalArgumentException("Command word " + var6 + " is already used by " + var4.getName());
               }
            }
         }
      }

      this.commands.removeIf(var1x -> var1x.getName().equals(var1.getName()));
      this.commands.add(var1);
      this.commands.sort(Comparator.comparing(Command::getName));
      this.rebuild();
   }

   public Command get(String var1) {
      if (var1 == null) {
         return null;
      }

      for (Command var3 : this.commands) {
         if (var3.getName().equals(var1) || var3.getAliases().contains(var1)) {
            return var3;
         }
      }

      return null;
   }

   public List<Command> getAll() {
      return List.copyOf(this.commands);
   }

   public String getPrefix() {
      return this.prefix;
   }

   public void setPrefix(String var1) {
      if (var1 != null && !var1.isEmpty() && !var1.startsWith("/") && !var1.chars().anyMatch(Character::isWhitespace)) {
         this.prefix = var1;
      } else {
         throw new IllegalArgumentException("Invalid command prefix: " + var1);
      }
   }

   public CommandResult dispatch(String var1) {
      if (var1 == null) {
         return CommandResult.failed("No command given.");
      }

      try {
         this.dispatcher.execute(var1, gV.a);
         return CommandResult.OK;
      } catch (CommandSyntaxException var4) {
         return CommandResult.failed(this.pp$f21b6cba$describe(var4, var1));
      } catch (RuntimeException var5) {
         LOG.error("Command failed unexpectedly", var5);
         String var3 = var5.getMessage() != null && !var5.getMessage().isBlank() ? var5.getMessage() : var5.getClass().getSimpleName();
         return CommandResult.failed("Internal error: " + var3);
      }
   }

   public String pp$f21b6cba$describe(CommandSyntaxException var1, String var2) {
      String var3 = var2.trim().split("\\s+", 2)[0];
      boolean var4 = var1.getType() == CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand()
         && (var3.isEmpty() || this.dispatcher.getRoot().getChild(var3) == null);
      if (var4) {
         return var3.isEmpty()
            ? "No command given. Type " + this.prefix + "help for the list."
            : "Unknown command \"" + var3 + "\". Type " + this.prefix + "help for the list.";
      }

      String var5 = var1.getRawMessage().getString();
      String var6 = var1.getContext();
      return var6 != null && !var6.isBlank() ? var5 + ": " + var6 : var5;
   }

   public CompletableFuture<Suggestions> suggest(String var1, int var2) {
      Objects.requireNonNull(var1, "input");
      ParseResults var3 = this.dispatcher.parse(var1, gV.a);
      return this.dispatcher.getCompletionSuggestions(var3, var2);
   }

   public List<String> usage(Command var1) {
      String var2 = var1.getName();
      CommandNode var3 = this.dispatcher.getRoot().getChild(var2);
      if (var3 == null) {
         return List.of(var2);
      }

      ArrayList var4 = new ArrayList();

      for (String var8 : this.dispatcher.getAllUsage(var3, gV.a, false)) {
         var4.add(var8.isEmpty() ? var2 : var2 + " " + var8);
      }

      return var4.isEmpty() ? List.of(var2) : List.copyOf(var4);
   }

   private void rebuild() {
      CommandDispatcher var1 = new CommandDispatcher();

      for (Command var3 : this.commands) {
         var3.pp$f21b6cba$registerTo(var1);
      }

      this.dispatcher = var1;
   }

private static final class Global {
      public static final Commands INSTANCE = create();

      private static Commands create() {
         Commands var0 = new Commands();
         gL.a(var0, Modules.get(), hQ.a(), Friends.get(), gA::a);
         return var0;
      }
   }
}
