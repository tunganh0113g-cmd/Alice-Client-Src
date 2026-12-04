package com.nnpg.aliceclient.gui.screens.menu;

import com.nnpg.aliceclient.access.b.cv;
import com.nnpg.aliceclient.access.b.fx;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
public final class ProxiesScreen extends ListScreen<Proxy> {
public ProxiesScreen(Screen var1, GuiTheme var2) {
      super(Text.literal("Proxies"), var1, var2, "host:port, host:port:user:pass or socks5://user:pass@host:port");
      this.button(() -> "Add", () -> this.submit(this.input.text().trim()));
      this.button(() -> "Paste", () -> {
         String var1x = MinecraftClient.getInstance().keyboard.getClipboard();
         this.report(cv.a().j(Arrays.asList(var1x.split("\\R"))));
      });
      this.button(() -> "On / off", () -> {
         Proxy var1x = this.selected();
         if (var1x != null) {
            this.activate(var1x);
         }
      });
      this.button(() -> "Check", () -> {
         cv.a().m(5000);
         this.setStatus("Checking " + cv.a().g() + " proxies...");
      });
      this.button(() -> "Remove", () -> {
         Proxy var1x = this.selected();
         if (var1x != null && cv.a().c(var1x)) {
            this.setStatus("Removed " + var1x.getName() + ".");
         }
      });
      Proxy var3 = cv.a().d();
      this.setStatus(var3 == null ? "No proxy is on: connections go direct." : "Connections go through " + var3.getName() + ".");
   }

   @Override
   public List<Proxy> entries() {
      return cv.a().f();
   }

   public String line(Proxy var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.isEnabled() ? "[on] " : "")
         .append(var1.getName())
         .append("  ")
         .append(var1.getType())
         .append(' ')
         .append(var1.getEndpoint());
      switch (var1.getStatus()) {
         case ALIVE:
            var2.append("  ").append(var1.getLatencyMs()).append(" ms");
            break;
         case DEAD:
            var2.append("  dead");
            break;
         case CHECKING:
            var2.append("  checking...");
      }

      return var2.toString();
   }

   public int lineColor(Proxy var1) {
      if (var1.isEnabled()) {
         return this.theme.accent();
      } else {
         return var1.getStatus() == Proxy.Status.DEAD ? this.theme.textMuted() : this.theme.text();
      }
   }

   @Override
   public void submit(String var1) {
      if (!var1.isEmpty()) {
         this.report(cv.a().j(List.of(var1)));
      }
   }

   public void activate(Proxy var1) {
      boolean var2 = !var1.isEnabled();
      cv.a().e(var1, var2);
      this.setStatus(var2 ? "Connections go through " + var1.getName() + "." : "No proxy is on: connections go direct.");
   }

   private void report(fx var1) {
      this.setStatus("Added " + var1.b() + ", duplicates " + var1.c() + ", invalid " + var1.d() + ".");
   }

}
