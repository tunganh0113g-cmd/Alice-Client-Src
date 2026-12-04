package com.nnpg.aliceclient.core.setting;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.nbt.NbtByte;
import net.minecraft.nbt.NbtElement;
public class BoolSetting extends Setting<Boolean> {
private BoolSetting(String var1, String var2, Boolean var3, Consumer<Boolean> var4, IVisible var5) {
      super(var1, var2, var3, var4, var5);
   }

   public boolean isValueValid(Boolean var1) {
      return true;
   }

   public Boolean parseValue(String var1) {
      return switch (var1.toLowerCase(Locale.ROOT)) {
         case "true", "on", "yes", "1" -> true;
         case "false", "off", "no", "0" -> false;
         case "toggle" -> !this.value;
         default -> null;
      };
   }

   public NbtElement save(Boolean var1) {
      return NbtByte.of(var1);
   }

   public Boolean load(NbtElement var1) {
      return var1 instanceof NbtByte ? (Boolean)var1.asBoolean().orElse(null) : null;
   }

   static {
      _4irQfty2tccSTgb/* $VF was: 74irQfty2tccSTgb */();
   }

@GeneratedMethod
   private static void _4irQfty2tccSTgb/* $VF was: 74irQfty2tccSTgb */() {
      "on" = hMyYSZ9HdDWlbFd1(new char[]{'랅', '脵'}, 20113L, 711634790);
      "1" = hMyYSZ9HdDWlbFd1(new char[]{'ﮑ'}, 20100L, -1851942232);
      "false" = hMyYSZ9HdDWlbFd1(new char[]{'䋤', '괨', '줆', '싘', 'ա'}, 91906L, -1732916261);
      "toggle" = hMyYSZ9HdDWlbFd1(new char[]{'\ued84', '廌', '伥', '쯬', '扰', '䶠'}, 62408L, -358023823);
      "yes" = hMyYSZ9HdDWlbFd1(new char[]{'憉', 'ᾤ', '쭱'}, 55679L, 541561712);
      "0" = hMyYSZ9HdDWlbFd1(new char[]{'ⷴ'}, 36300L, 1837333955);
      "off" = hMyYSZ9HdDWlbFd1(new char[]{'汕', '귧', '盅'}, 58619L, -1326387582);
      "no" = hMyYSZ9HdDWlbFd1(new char[]{'ᶢ', '쪴'}, 12948L, -663526305);
      "true" = hMyYSZ9HdDWlbFd1(new char[]{'腘', '喯', '\uf1a3', '䩖'}, 11284L, 1335734135);
   }

   public static class Builder extends Setting.SettingBuilder<BoolSetting.Builder, Boolean, BoolSetting> {
      public Builder() {
         super(false);
      }

      public BoolSetting build() {
         return new BoolSetting(this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }
   }
}
