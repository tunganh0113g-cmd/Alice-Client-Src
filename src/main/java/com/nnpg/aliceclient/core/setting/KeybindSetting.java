package com.nnpg.aliceclient.core.setting;

import com.nnpg.aliceclient.core.keybind.Keybind;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
public class KeybindSetting extends Setting<Keybind> {
   public final Runnable action;
private KeybindSetting(KeybindSetting.Builder var1) {
      super(var1.name, var1.description, var1.defaultValue, var1.onChanged, var1.visible);
      this.action = var1.action;
   }

   public void runAction() {
      if (this.action != null) {
         this.action.run();
      }
   }

   public boolean isValueValid(Keybind var1) {
      return var1 != null;
   }

   public Keybind parseValue(String var1) {
      if (var1.equalsIgnoreCase("none")) {
         return Keybind.none();
      } else if (var1.regionMatches(true, 0, "mouse ", 0, 6)) {
         Integer var3 = parseNumber(var1.substring(6).trim());
         return var3 == null ? null : Keybind.fromButton(var3);
      } else {
         Integer var2 = parseNumber(var1);
         return var2 == null ? null : Keybind.fromKey(var2);
      }
   }

   public NbtElement save(Keybind var1) {
      return var1.toTag();
   }

   public Keybind load(NbtElement var1) {
      return var1 instanceof NbtCompound var2 ? Keybind.none().fromTag(var2) : null;
   }

   public Keybind copy(Keybind var1) {
      return var1.copy();
   }

   private static Integer parseNumber(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         return null;
      }
   }

public static class Builder extends Setting.SettingBuilder<KeybindSetting.Builder, Keybind, KeybindSetting> {
      private Runnable action;

      public Builder() {
         super(Keybind.none());
      }

      public KeybindSetting.Builder action(Runnable var1) {
         this.action = var1;
         return this;
      }

      public KeybindSetting build() {
         return new KeybindSetting(this);
      }
   }
}
