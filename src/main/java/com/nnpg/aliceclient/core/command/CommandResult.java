package com.nnpg.aliceclient.core.command;

public record CommandResult(boolean ok, String error) {
   public static final CommandResult OK = new CommandResult(true, null);
public CommandResult(boolean ok, String error) {
      if (!ok && (error == null || error.isBlank())) {
         error = "Command failed.";
      }

      this.ok = ok;
      this.error = error;
   }

   public static CommandResult failed(String var0) {
      return new CommandResult(false, var0);
   }

}
