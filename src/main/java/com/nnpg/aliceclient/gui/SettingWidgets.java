package com.nnpg.aliceclient.gui;

import com.nnpg.aliceclient.access.b.fz;
import com.nnpg.aliceclient.access.b.hX;
import com.nnpg.aliceclient.access.b.jF;
import com.nnpg.aliceclient.access.b.kl;
import com.nnpg.aliceclient.access.b.oz;
import com.nnpg.aliceclient.access.b.qv;
import com.nnpg.aliceclient.access.b.ru;
import com.nnpg.aliceclient.access.b.sP;
import com.nnpg.aliceclient.access.b.tt;
import com.nnpg.aliceclient.access.b.uV;
import com.nnpg.aliceclient.core.setting.BlockListSetting;
import com.nnpg.aliceclient.core.setting.BoolSetting;
import com.nnpg.aliceclient.core.setting.ColorSetting;
import com.nnpg.aliceclient.core.setting.DoubleSetting;
import com.nnpg.aliceclient.core.setting.EnumSetting;
import com.nnpg.aliceclient.core.setting.IntSetting;
import com.nnpg.aliceclient.core.setting.ItemListSetting;
import com.nnpg.aliceclient.core.setting.ItemSetting;
import com.nnpg.aliceclient.core.setting.KeybindSetting;
import com.nnpg.aliceclient.core.setting.PickableSet;
import com.nnpg.aliceclient.core.setting.ProvidedStringSetting;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.StringListSetting;
import com.nnpg.aliceclient.core.setting.StringSetting;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WSettingRow;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.render.SettingColor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
public final class SettingWidgets {
private SettingWidgets() {
   }

   public static WSettingRow create(Setting<?> var0, GuiTheme var1) {
      return var0 instanceof BoolSetting var2
         ? new WSettingRow(var0, new fz(var0.title, var2::get, () -> var2.set(!var2.get())), true)
         : new WSettingRow(var0, pp$04bd8b2c$control(var0, var1), false);
   }

   public static Widget pp$04bd8b2c$control(Setting<?> var0, GuiTheme var1) {
      if (var0 instanceof IntSetting var14) {
         return new kl(var14::get, 0, !var14.noSlider, var14.sliderMin, var14.sliderMax, var1x -> var14.set((int)Math.round(var1x)), var14::parse);
      } else if (var0 instanceof DoubleSetting var13) {
         return new kl(var13::get, var13.decimalPlaces, !var13.noSlider, var13.sliderMin, var13.sliderMax, var13::set, var13::parse);
      } else if (var0 instanceof EnumSetting var12) {
         EnumSetting var3 = var12;
         return new ru<>(var3::get, var3::getValues, SettingWidgets::pp$04bd8b2c$prettyEnum, var1x -> var3.set(var1x));
      } else if (var0 instanceof ProvidedStringSetting var11) {
         return new ru<>(var11::get, () -> Arrays.asList(var11.getSuggestions()), var0x -> var0x, var11::set);
      } else if (var0 instanceof StringSetting var10) {
         return new WTextBox(var10::get, var10::set, false, "");
      } else if (var0 instanceof StringListSetting var9) {
         return new jF(var9::get, var9::set);
      } else if (var0 instanceof ColorSetting var8) {
         return new oz(var8::get, var1x -> var8.set(new SettingColor(var1x)));
      } else if (var0 instanceof KeybindSetting var7) {
         return new sP(var7::get, var7::set);
      } else if (var0 instanceof ItemSetting var6) {
         return new qv<>(
            () -> List.of(var6.get()),
            SettingWidgets::itemIcon,
            SettingWidgets::itemName,
            () -> openPicker(
               var0.title, var1, items(var6::accepts), SettingWidgets::itemIcon, SettingWidgets::itemName, var1xx -> var1xx == var6.get(), var6::set, true
            )
         );
      } else if (var0 instanceof ItemListSetting var5) {
         return new qv<>(
            var5::get,
            SettingWidgets::itemIcon,
            SettingWidgets::itemName,
            () -> openPicker(
               var0.title,
               var1,
               items(var5::accepts),
               SettingWidgets::itemIcon,
               SettingWidgets::itemName,
               var1xx -> var5.get().contains(var1xx),
               var1xx -> var5.set(pp$04bd8b2c$toggled(var5.get(), var1xx)),
               false
            )
         );
      } else if (var0 instanceof BlockListSetting var4) {
         return new qv<>(
            var4::get,
            SettingWidgets::blockIcon,
            SettingWidgets::blockName,
            () -> openPicker(
               var0.title,
               var1,
               blocks(var4::accepts),
               SettingWidgets::blockIcon,
               SettingWidgets::blockName,
               var1xx -> var4.get().contains(var1xx),
               var1xx -> var4.set(pp$04bd8b2c$toggled(var4.get(), var1xx)),
               false
            )
         );
      } else {
         return var0 instanceof PickableSet var2 ? pickableSet(var0.title, var2, var1) : new uV(var0::toString);
      }
   }

   private static <T> Widget pickableSet(String var0, PickableSet<T> var1, GuiTheme var2) {
      return new qv<>(
         var1::chosen,
         var1::iconOf,
         var1::nameOf,
         () -> openPicker(var0, var2, var1.choices(), var1::iconOf, var1::nameOf, var1::isChosen, var1::toggle, false)
      );
   }

   public static String pp$04bd8b2c$prettyEnum(Object var0) {
      String var1 = String.valueOf(var0);
      if (var1.isEmpty()) {
         return var1;
      } else if (var0 instanceof Enum var2 && !var1.equals(var2.name())) {
         return var1;
      } else {
         String var3 = tt.f(var1);
         return var3 != null ? var3 : pp$04bd8b2c$prettyEnumOriginal(var1);
      }
   }

   public static String pp$04bd8b2c$prettyEnumOriginal(String var0) {
      String var1 = var0.contains("_")
         ? var0.replace('_', ' ').toLowerCase(Locale.ROOT)
         : var0.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ").toLowerCase(Locale.ROOT);
      return Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   public static <T> List<T> pp$04bd8b2c$toggled(List<T> var0, T var1) {
      ArrayList var2 = new ArrayList(var0);
      if (!var2.remove(var1)) {
         var2.add(var1);
      }

      return var2;
   }

   private static List<Item> items(Predicate<Item> var0) {
      ArrayList var1 = new ArrayList();

      for (Item var3 : Registries.ITEM) {
         if (var3 != Items.AIR && var0.test(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static List<Block> blocks(Predicate<Block> var0) {
      ArrayList var1 = new ArrayList();

      for (Block var3 : Registries.BLOCK) {
         if (var0.test(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static ItemStack itemIcon(Item var0) {
      return var0 == null ? ItemStack.EMPTY : new ItemStack(var0);
   }

   private static String itemName(Item var0) {
      return var0 == null ? "" : var0.getName().getString();
   }

   private static ItemStack blockIcon(Block var0) {
      return var0 == null ? ItemStack.EMPTY : new ItemStack(var0.asItem());
   }

   private static String blockName(Block var0) {
      return var0 == null ? "" : var0.getName().getString();
   }

   private static <T> void openPicker(
      String var0, GuiTheme var1, List<T> var2, Function<T, ItemStack> var3, Function<T, String> var4, Predicate<T> var5, Consumer<T> var6, boolean var7
   ) {
      MinecraftClient var8 = MinecraftClient.getInstance();
      Screen var9 = var8.currentScreen;
      var8.setScreen(new hX(Text.literal(var0), var9, var1, var2, var3, var4, var5, var6, var7));
   }

}
