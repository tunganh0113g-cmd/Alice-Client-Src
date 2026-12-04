package com.nnpg.aliceclient.gui.theme;

import com.nnpg.aliceclient.access.b.mx;
import com.nnpg.aliceclient.access.b.og;
import com.nnpg.aliceclient.access.b.sG;
import com.nnpg.aliceclient.gui.GuiSettings;

public final class GuiThemes {
   private GuiThemes() {
   }

   public static GuiTheme current() {
      return switch ((GuiSettings.Theme)GuiSettings.get().theme.get()) {
         case Sketch -> new sG();
         case Frost -> new og();
         default -> new mx();
      };
   }
}
