package com.nnpg.aliceclient.gui;

import com.nnpg.aliceclient.core.config.ConfigSystem;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.setting.BoolSetting;
import com.nnpg.aliceclient.core.setting.ColorSetting;
import com.nnpg.aliceclient.core.setting.EnumSetting;
import com.nnpg.aliceclient.core.setting.KeybindSetting;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
import com.nnpg.aliceclient.core.setting.Settings;
import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.render.SettingColor;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.nbt.NbtCompound;
public final class GuiSettings implements ConfigSystem {
   private static final GuiSettings INSTANCE = new GuiSettings();
   public static final String STATE_KEY = "state";
   public final Settings settings = new Settings();
   private final SettingGroup window;
   private final SettingGroup colors;
   private final SettingGroup list;
   private final SettingGroup overlays;
   public final Setting<GuiSettings.Theme> theme;
   public final Setting<UiFont.Choice> font;
   public final Setting<SettingColor> accent;
   public final Setting<SettingColor> windowBackground;
   public final Setting<SettingColor> titleBar;
   public final Setting<SettingColor> sidebar;
   public final Setting<SettingColor> sidebarSelected;
   public final Setting<SettingColor> panel;
   public final Setting<SettingColor> surface;
   public final Setting<SettingColor> rowHover;
   public final Setting<SettingColor> text;
   public final Setting<SettingColor> textMuted;
   public final Setting<SettingColor> border;
   public final Setting<SettingColor> moduleOn;
   public final Setting<SettingColor> moduleOff;
   public final Setting<GuiSettings.SortMode> sort;
   public final Setting<Boolean> palette;
   public final Setting<Keybind> paletteKey;
   public final Setting<Boolean> radial;
   public final Setting<Keybind> radialKey;
   public final Setting<Boolean> dock;
   public final Setting<Boolean> tabGui;
   public static final List<Entry<String, Integer>> ACCENTS = List.of(
      Map.entry("Rose", -1740645),
      Map.entry("Mint", -10496856),
      Map.entry("Sky", -10508043),
      Map.entry("Lilac", -5665803),
      Map.entry("Amber", -874918),
      Map.entry("Coral", -890005)
   );
   public final GuiState state;
public void applyAccent(int var1) {
      this.accent.set(new SettingColor(Color.fromPacked(var1)));
      this.moduleOn.set(new SettingColor(Color.fromPacked(var1)));
   }

   public GuiSettings() {
      this.window = this.settings.createGroup("Window");
      this.colors = this.settings.createGroup("Colors", false);
      this.list = this.settings.createGroup("Module list");
      this.overlays = this.settings.createGroup("Overlays");
      this.theme = this.window
         .add(
            ((EnumSetting.Builder)((EnumSetting.Builder)((EnumSetting.Builder)new EnumSetting.Builder().name("theme"))
                     .description("Which window Right Shift opens."))
                  .defaultValue(GuiSettings.Theme.Sketch))
               .build()
         );
      this.font = this.window
         .add(
            ((EnumSetting.Builder)((EnumSetting.Builder)((EnumSetting.Builder)new EnumSetting.Builder().name("font"))
                     .description("Font of the ALICE GUI. Auto = handwritten with the Sketch window, Be Vietnam Pro otherwise; Minecraft = the vanilla pixel font."))
                  .defaultValue(UiFont.Choice.Auto))
               .build()
         );
      this.accent = this.color("accent", "The one accent colour: switches that are on, the selected page, focused inputs, slider fill.", -1740645);
      this.windowBackground = this.color("window-background", "Behind everything in the window.", -199747555);
      this.titleBar = this.color("title-bar", "The strip with the window title, panel headers, tooltips.", -15527145);
      this.sidebar = this.color("sidebar", "The category column.", -15921904);
      this.sidebarSelected = this.color("selected-row", "The selected category or module.", -14013903);
      this.panel = this.color("panel", "The module column.", -15461352);
      this.surface = this.color("control", "Text boxes, buttons and segmented switches.", -14540248);
      this.rowHover = this.color("hover", "Over the row under the mouse.", 318767103);
      this.text = this.color("text", "Normal text.", -1184272);
      this.textMuted = this.color("text-muted", "Inactive modules, hints, headers.", -7039840);
      this.border = this.color("border", "Hairlines and outlines.", -13948109);
      this.moduleOn = this.color("module-on", "Track of a switch that is on.", -1740645);
      this.moduleOff = this.color("module-off", "Track of a switch that is off, empty slider track.", -12961214);
      this.sort = this.list
         .add(
            ((EnumSetting.Builder)((EnumSetting.Builder)((EnumSetting.Builder)new EnumSetting.Builder().name("sort"))
                     .description("Order of the module list; favourites always come first."))
                  .defaultValue(GuiSettings.SortMode.Default))
               .build()
         );
      this.palette = this.overlays.add(new BoolSetting.Builder().name("command-palette").description("A search box over modules and commands, opened with its key.").defaultValue(true).build());
      this.paletteKey = this.overlays
         .add(new KeybindSetting.Builder().name("command-palette-key").description("Opens the command palette.").defaultValue(Keybind.fromKeys(75, 2)).build());
      this.radial = this.overlays.add(new BoolSetting.Builder().name("radial-menu").description("A wheel of favourite modules while its key is held.").defaultValue(true).build());
      this.radialKey = this.overlays
         .add(new KeybindSetting.Builder().name("radial-menu-key").description("Hold to show the radial menu.").defaultValue(Keybind.fromKey(90)).build());
      this.dock = this.overlays.add(new BoolSetting.Builder().name("dock").description("A row of favourite modules under the hotbar.").defaultValue(false).build());
      this.tabGui = this.overlays.add(new BoolSetting.Builder().name("tab-gui").description("A keyboard-driven category and module list in the corner.").defaultValue(false).build());
      this.state = new GuiState();
   }

   public static GuiSettings get() {
      return INSTANCE;
   }

   private Setting<SettingColor> color(String var1, String var2, int var3) {
      return this.colors.add(new ColorSetting.Builder().name(var1).description(var2).defaultValue(Color.fromPacked(var3)).build());
   }

   @Override
   public String name() {
      return "gui";
   }

   @Override
   public NbtCompound toTag() {
      NbtCompound var1 = this.settings.toTag();
      NbtCompound var2 = this.state.toTag();
      if (!var2.isEmpty()) {
         var1.put("state", var2);
      }

      return var1;
   }

   @Override
   public void fromTag(NbtCompound var1) {
      this.settings.fromTag(var1);
      this.state.fromTag(var1.getCompoundOrEmpty("state"));
   }

public enum SortMode {
      Default,
      Alphabetical,
      ActiveFirst;

}

   public enum Theme {
      Sidebar,
      Classic,
      Sketch,
      Frost;

}
}
