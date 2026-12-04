package com.nnpg.aliceclient.core.setting;

import java.util.function.Consumer;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;

public class StringSetting extends Setting<String> {
   public StringSetting(String var1, String var2, String var3, Consumer<String> var4, IVisible var5) {
      super(var1, var2, var3, var4, var5);
   }

   public boolean isValueValid(String var1) {
      return var1 != null;
   }

   public String parseValue(String var1) {
      return var1;
   }

   public NbtElement save(String var1) {
      return NbtString.of(var1);
   }

   public String load(NbtElement var1) {
      return var1 instanceof NbtString ? (String)var1.asString().orElse(null) : null;
   }

   public static class Builder extends Setting.SettingBuilder<StringSetting.Builder, String, StringSetting> {
      public Builder() {
         super("");
      }

      public StringSetting build() {
         return new StringSetting(this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }
   }
}
