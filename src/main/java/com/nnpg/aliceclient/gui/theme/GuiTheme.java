package com.nnpg.aliceclient.gui.theme;

public interface GuiTheme {
   String name();

   int windowBackground();

   int titleBar();

   int sidebar();

   int sidebarSelected();

   int panel();

   int rowHover();

   int accent();

   int text();

   int textMuted();

   int border();

   int moduleOn();

   int moduleOff();

   int padding();

   int rowHeight();

   default int surface() {
      return this.panel();
   }

   default int radius() {
      return 0;
   }

   default int controlRadius() {
      return 0;
   }

   default boolean sketch() {
      return false;
   }

   default boolean largeControls() {
      return this.sketch();
   }
}
