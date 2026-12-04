package com.nnpg.aliceclient.gui;

import com.nnpg.aliceclient.access.b.aq;
import com.nnpg.aliceclient.access.b.fz;
import com.nnpg.aliceclient.access.b.hy;
import com.nnpg.aliceclient.access.b.pE;
import com.nnpg.aliceclient.access.b.sP;
import com.nnpg.aliceclient.access.b.uV;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.ModuleAction;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
import com.nnpg.aliceclient.core.setting.Settings;
import com.nnpg.aliceclient.gui.sketch.SketchDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WList;
import com.nnpg.aliceclient.gui.widgets.WSettingRow;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.hud.HudModuleView;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SettingsPanel {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/GUI");
   private static final int ARROW_SPACE = 9;
   private final GuiTheme theme;
   private final WList list;
   private final Module module;
   private final Settings settings;
   private final Map<Setting<?>, WSettingRow> rows = new IdentityHashMap<>();
   private final Map<SettingGroup, Widget> headers = new IdentityHashMap<>();
   private final Widget bindRow;
   private final Widget holdRow;
   private final Widget favoriteRow;
   private final List<Widget> actionRows = new ArrayList<>();
public SettingsPanel(Module var1, GuiTheme var2) {
      this(var1, var1.settings, var2);
   }

   public SettingsPanel(Settings var1, GuiTheme var2) {
      this(null, var1, var2);
   }

   private SettingsPanel(Module var1, Settings var2, GuiTheme var3) {
      this.module = var1;
      this.settings = Objects.requireNonNull(var2, "settings");
      this.theme = Objects.requireNonNull(var3, "theme");
      this.list = new WList(var3);
      if (var1 != null) {
         hy var4 = new hy(var3);
         var4.a(new uV(() -> "Keybind"), new sP(() -> var1.keybind, var1.keybind::set));
         this.bindRow = new SettingsPanel.FixedFirstColumn(var4);
         this.holdRow = new fz("Hold to use (off when the key is released)", () -> var1.toggleOnBindRelease, () -> var1.toggleOnBindRelease = !var1.toggleOnBindRelease);
         this.favoriteRow = new fz("Favourite", () -> var1.favorite, () -> var1.favorite = !var1.favorite);
         if (var1 instanceof HudModuleView var5) {
            this.actionRows.add(new pE(() -> "Edit HUD position", var5::openEditor));
         }

         for (ModuleAction var6 : var1.actions()) {
            this.actionRows.add(new SettingsPanel.ActionRow(var1, var6));
         }
      } else {
         this.bindRow = null;
         this.holdRow = null;
         this.favoriteRow = null;
      }
   }

   private static void run(Module var0, ModuleAction var1) {
      try {
         var1.run().run();
      } catch (RuntimeException var3) {
         LOG.error("Action '{}' of module {} failed", new Object[]{var1.label(), var0.name, var3});
      }
   }

   public Module module() {
      return this.module;
   }

   public WList list() {
      return this.list;
   }

   public WSettingRow row(Setting<?> var1) {
      return this.rows.computeIfAbsent(var1, var1x -> SettingWidgets.create((Setting<?>)var1x, this.theme));
   }

   public void layout(int var1, int var2, int var3, int var4) {
      int var5 = this.list.getScroll();
      this.list.clear();
      if (this.bindRow != null) {
         this.list.add(this.bindRow);
         this.list.add(this.holdRow);
         this.list.add(this.favoriteRow);

         for (Widget var7 : this.actionRows) {
            this.list.add(var7);
         }
      }

      for (SettingGroup var12 : this.settings) {
         boolean var8 = false;

         for (Setting var10 : var12) {
            if (var10.isVisible()) {
               var8 = true;
               break;
            }
         }

         if (var8) {
            this.list.add(this.headers.computeIfAbsent(var12, SettingsPanel.GroupHeader::new));
            if (var12.sectionExpanded) {
               for (Setting var14 : var12) {
                  if (var14.isVisible()) {
                     this.list.add(this.row(var14));
                  }
               }
            }
         }
      }

      this.list.setBounds(var1, var2, var3, var4);
      this.list.setScroll(var5);
   }

   public void render(DrawContext var1, int var2, int var3) {
      this.list.render(var1, var2, var3, this.theme);
   }

private static final class ActionRow extends Widget {
      private final Module module;
      private final ModuleAction action;
      private final pE button;
      private String status;
public ActionRow(Module var1, ModuleAction var2) {
         this.module = var1;
         this.action = var2;
         this.button = new pE(var2::label, () -> {
            SettingsPanel.run(var1, var2);
            this.refresh();
         });
         this.refresh();
      }

      private void refresh() {
         if (this.action.status() != null) {
            try {
               this.status = this.action.status().get();
            } catch (RuntimeException var2) {
               SettingsPanel.LOG.error("Status of action '{}' of module {} failed", new Object[]{this.action.label(), this.module.name, var2});
               this.status = null;
            }
         }
      }

      @Override
      public void setBounds(int var1, int var2, int var3, int var4) {
         super.setBounds(var1, var2, var3, var4);
         Integer var5 = aq.d(var3, this.action.status() != null);
         int var6 = var5 != null ? var5 : aq.f(var3, this.action.status() != null);
         this.button.setBounds(var1, var2, var6, var4);
      }

      @Override
      public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
         this.button.render(var1, var2, var3, var4);
         if (this.status != null && !this.status.isEmpty()) {
            int var5 = this.button.x + this.button.width + 6;
            String var6 = GuiDraw.ellipsize(this.status, this.x + this.width - var5);
            UiFont.draw(var1, var6, var5, this.y + (this.height - UiFont.lineHeight()) / 2 + 1, var4.textMuted(), false);
         }
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         return this.button.mouseClicked(var1, var3, var5);
      }

      @Override
      public String tooltip(double var1, double var3) {
         return this.isHovered(var1, var3) ? this.action.tooltip() : null;
      }

}

   private static final class FixedFirstColumn extends Widget {
      private final hy table;

      public FixedFirstColumn(hy var1) {
         this.table = var1;
      }

      @Override
      public void setBounds(int var1, int var2, int var3, int var4) {
         super.setBounds(var1, var2, var3, var4);
         int[] var5 = aq.e(var3);
         if (var5 == null) {
            var5 = aq.g(var3);
         }

         this.table.b(var5[0], var5[1]);
         this.table.setBounds(var1, var2, var3, var4);
      }

      @Override
      public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
         this.table.render(var1, var2, var3, var4);
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         return this.table.mouseClicked(var1, var3, var5);
      }

      @Override
      public boolean isFocused() {
         return this.table.isFocused();
      }

      @Override
      public void unfocus() {
         this.table.unfocus();
      }

      @Override
      public String tooltip(double var1, double var3) {
         return this.table.tooltip(var1, var3);
      }
   }

   private static final class GroupHeader extends Widget {
      private final SettingGroup group;
      private final String label;

      public GroupHeader(SettingGroup var1) {
         this.group = var1;
         this.label = var1.name;
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         if (var5 == 0 && this.isHovered(var1, var3)) {
            this.group.sectionExpanded = !this.group.sectionExpanded;
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
         boolean var5 = this.isHovered(var2, var3);
         int var6 = var5 && var4.sketch() ? var4.accent() : var4.text();
         if (!var4.sketch()) {
            int var7 = var5 ? GuiDraw.mix(var4.surface(), var4.text(), 0.06F) : var4.surface();
            GuiDraw.roundedRect(var1, this.x, this.y + 2, this.width, this.height - 4, var4.controlRadius(), var7);
         }

         int var12 = UiFont.lineHeight();
         int var8 = this.y + this.height / 2;
         int var9 = this.y + (this.height - var12) / 2 + 1;
         drawArrow(var1, this.x + 5, var8, this.group.sectionExpanded, var6);
         int var10 = this.x + 9 + 5;
         String var11 = GuiDraw.ellipsize(this.label, Math.max(0, this.width - 9 - 2));
         UiFont.draw(var1, var11, var10, var9, var6, false, true);
         if (var4.sketch()) {
            SketchDraw.wave(
               var1, var10, var9 + var12 + 1, UiFont.width(var11, true), 0.7F, GuiDraw.fade(var4.textMuted(), 0.8F), Wobble.seed(this.label.hashCode())
            );
         }
      }

      private static void drawArrow(DrawContext var0, int var1, int var2, boolean var3, int var4) {
         int[] var5 = aq.c(var1, var2, var3);
         if (var5 == null) {
            var5 = aq.h(var1, var2, var3);
         }

         for (byte var6 = 0; var6 < var5.length; var6 += 4) {
            var0.fill(var5[var6], var5[var6 + 1], var5[var6 + 2], var5[var6 + 3], var4);
         }
      }
   }
}
