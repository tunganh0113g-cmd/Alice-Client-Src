package com.nnpg.aliceclient.gui.screens.menu;

import com.nnpg.aliceclient.access.b.sp;
import com.nnpg.aliceclient.core.account.Account;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
public final class AccountsScreen extends ListScreen<Account> {
public AccountsScreen(Screen var1, GuiTheme var2) {
      super(Text.literal("Accounts"), var1, var2, "Offline name (3-16 letters, digits, _)");
      this.button(() -> "Add", () -> this.submit(this.input.text().trim()));
      this.button(() -> "Log in", () -> {
         Account var1x = this.selected();
         if (var1x != null) {
            this.activate(var1x);
         }
      });
      this.button(() -> "Remove", () -> {
         Account var1x = this.selected();
         if (var1x != null && sp.a().c(var1x)) {
            this.setStatus("Removed " + var1x.getName() + ".");
         }
      });
      this.setStatus("Using " + currentName() + ".");
   }

   private static String currentName() {
      return MinecraftClient.getInstance().getSession().getUsername();
   }

   @Override
   public List<Account> entries() {
      return sp.a().h();
   }

   public String line(Account var1) {
      String var2 = var1.getUuid().toString().substring(0, 8);
      boolean var3 = var1.getName().equals(currentName());
      return var1.getName()
         + "  ("
         + var1.getType().name().toLowerCase()
         + ", "
         + var2
         + "...)"
         + (var3 ? "  in use" : "");
   }

   public int lineColor(Account var1) {
      return var1.getName().equals(currentName()) ? this.theme.accent() : this.theme.text();
   }

   @Override
   public void submit(String var1) {
      if (!var1.isEmpty()) {
         if (!Account.isValidName(var1)) {
            this.setStatus("\"" + var1 + "\" is not a valid name: 3-16 letters, digits or _.");
         } else {
            this.setStatus(sp.a().b(Account.offline(var1)) ? "Added " + var1 + "." : var1 + " is already in the list.");
         }
      }
   }

   public void activate(Account var1) {
      this.setStatus(sp.a().j(var1) ? "Logged in as " + var1.getName() + "." : "Could not switch to " + var1.getName() + ".");
   }

}
