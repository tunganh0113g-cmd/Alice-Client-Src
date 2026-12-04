package com.nnpg.aliceclient.core.setting;

import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.render.SettingColor;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
public class ColorSetting extends Setting<SettingColor> {
   private static final Pattern HEX = Pattern.compile("#(?:[0-9a-fA-F]{6}|[0-9a-fA-F]{8})");
private ColorSetting(String var1, String var2, SettingColor var3, Consumer<SettingColor> var4, IVisible var5) {
      super(var1, var2, var3, var4, var5);
      this.checkDefault();
   }

   public boolean isValueValid(SettingColor var1) {
      return inRange(var1.r) && inRange(var1.g) && inRange(var1.b) && inRange(var1.a);
   }

   public SettingColor parseValue(String var1) {
      if (var1.startsWith("#")) {
         if (!HEX.matcher(var1).matches()) {
            return null;
         }

         String var4 = var1.substring(1);
         int var5 = var4.length() == 8 ? hexByte(var4, 6) : 255;
         return fromChannels(hexByte(var4, 0), hexByte(var4, 2), hexByte(var4, 4), var5);
      } else {
         String[] var2 = var1.split("[\\s,]+");
         if (var2.length != 3 && var2.length != 4) {
            return null;
         }

         int var3 = var2.length == 4 ? Integer.parseInt(var2[3]) : 255;
         return fromChannels(Integer.parseInt(var2[0]), Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), var3);
      }
   }

   public NbtElement save(SettingColor var1) {
      NbtCompound var2 = new NbtCompound();
      var2.putInt("r", var1.r);
      var2.putInt("g", var1.g);
      var2.putInt("b", var1.b);
      var2.putInt("a", var1.a);
      return var2;
   }

   public SettingColor load(NbtElement var1) {
      if (var1 instanceof NbtCompound var2) {
         Integer var3 = (Integer)var2.getInt("r").orElse(null);
         Integer var4 = (Integer)var2.getInt("g").orElse(null);
         Integer var5 = (Integer)var2.getInt("b").orElse(null);
         Integer var6 = (Integer)var2.getInt("a").orElse(null);
         return var3 != null && var4 != null && var5 != null && var6 != null ? fromChannels(var3, var4, var5, var6) : null;
      } else {
         return null;
      }
   }

   public SettingColor copy(SettingColor var1) {
      return new SettingColor(var1);
   }

   public String valueToString(SettingColor var1) {
      return var1.toString();
   }

   private static boolean inRange(int var0) {
      return var0 >= 0 && var0 <= 255;
   }

   private static int hexByte(String var0, int var1) {
      return Integer.parseInt(var0.substring(var1, var1 + 2), 16);
   }

   private static SettingColor fromChannels(int var0, int var1, int var2, int var3) {
      SettingColor var4 = new SettingColor();
      var4.r = var0;
      var4.g = var1;
      var4.b = var2;
      var4.a = var3;
      return var4;
   }

   static {
      _wbdsVQVn3of541D/* $VF was: 4wbdsVQVn3of541D */();
   }

@GeneratedMethod
   private static void _wbdsVQVn3of541D/* $VF was: 4wbdsVQVn3of541D */() {
      "a" = EexcSbtMT8dnbMpX(new char[]{'隢'}, 20068L, -940752653);
      "r" = EexcSbtMT8dnbMpX(new char[]{'\uef4e'}, 69006L, 1314770292);
      "g" = EexcSbtMT8dnbMpX(new char[]{'⋧'}, 47947L, 1097121388);
      "b" = EexcSbtMT8dnbMpX(new char[]{'홶'}, 34020L, 369709396);
      "#(?:[0-9a-fA-F]{6}|[0-9a-fA-F]{8})" = EexcSbtMT8dnbMpX(
         new char[]{
            '蚣',
            '籑',
            'ߠ',
            '浑',
            '鷧',
            '뭗',
            '\udad2',
            '葆',
            '羫',
            '聖',
            '머',
            '\udd9e',
            '\uf201',
            '훛',
            'ᨓ',
            '徤',
            'ﮀ',
            'ை',
            '曦',
            '\uf8e0',
            '润',
            '繘',
            '婯',
            '\u1f1e',
            '籕',
            '\ue17b',
            '㘛',
            '\uf596',
            '갘',
            '丂',
            'ޥ',
            '闧',
            'ᮕ',
            '䶄'
         },
         35067L,
         -239924648
      );
      "#" = EexcSbtMT8dnbMpX(new char[]{'ﻗ'}, 90900L, 233343220);
      "[\\s,]+" = EexcSbtMT8dnbMpX(new char[]{'㝙', '\uf443', 'ⅱ', '麋', 'ʉ', '璮'}, 64245L, 1885254481);
   }

   public static class Builder extends Setting.SettingBuilder<ColorSetting.Builder, SettingColor, ColorSetting> {
      public Builder() {
         super(new SettingColor());
      }

      public ColorSetting.Builder defaultValue(Color var1) {
         this.defaultValue = new SettingColor(var1);
         return this;
      }

      public ColorSetting build() {
         return new ColorSetting(this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }
   }
}
