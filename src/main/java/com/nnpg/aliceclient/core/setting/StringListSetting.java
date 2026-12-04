package com.nnpg.aliceclient.core.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
public class StringListSetting extends Setting<List<String>> {
   @GeneratedField
   private static String[] DyX0JV6IWVWEbdOq = new String[2];

   private StringListSetting(String var1, String var2, List<String> var3, Consumer<List<String>> var4, IVisible var5) {
      super(var1, var2, var3, var4, var5);
      this.checkDefault();
   }

   public boolean isValueValid(List<String> var1) {
      for (String var3 : var1) {
         if (var3 == null) {
            return false;
         }
      }

      return true;
   }

   public List<String> parseValue(String var1) {
      ArrayList var2 = new ArrayList();

      for (String var6 : var1.split(DyX0JV6IWVWEbdOq[1])) {
         String var7 = var6.trim();
         if (!var7.isEmpty()) {
            var2.add(var7);
         }
      }

      return var2;
   }

   public NbtElement save(List<String> var1) {
      NbtList var2 = new NbtList();

      for (String var4 : var1) {
         var2.add(NbtString.of(var4));
      }

      return var2;
   }

   public List<String> load(NbtElement var1) {
      if (var1 instanceof NbtList var2) {
         ArrayList var3 = new ArrayList();

         for (NbtElement var5 : var2) {
            if (!(var5 instanceof NbtString)) {
               return null;
            }

            var3.add((String)var5.asString().orElse(null));
         }

         return var3;
      } else {
         return null;
      }
   }

   public List<String> copy(List<String> var1) {
      return new ArrayList<>(var1);
   }

   public String valueToString(List<String> var1) {
      return String.join(DyX0JV6IWVWEbdOq[0], var1);
   }

   private static List<String> frozenCopy(List<String> var0) {
      return var0 == null ? null : Collections.unmodifiableList(new ArrayList<>(var0));
   }

   static {
      QPOnIIDn8J9ojpzS();
   }

   @GeneratedMethod
   private static String _FFhngoeWFtuXQmE/* $VF was: 9FFhngoeWFtuXQmE */(char[] var0, long var1, int var3) {
      int var4 = -1649751061 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void QPOnIIDn8J9ojpzS() {
      DyX0JV6IWVWEbdOq[0] = _FFhngoeWFtuXQmE/* $VF was: 9FFhngoeWFtuXQmE */(new char[]{'窰', 'ṍ'}, 76523L, 352738972);
      DyX0JV6IWVWEbdOq[1] = _FFhngoeWFtuXQmE/* $VF was: 9FFhngoeWFtuXQmE */(new char[]{'첄'}, 53484L, 1834481333);
   }

   public static class Builder extends Setting.SettingBuilder<StringListSetting.Builder, List<String>, StringListSetting> {
      public Builder() {
         super(List.of());
      }

      public StringListSetting.Builder defaultValue(String... var1) {
         return this.defaultValue(Arrays.asList(var1));
      }

      public StringListSetting build() {
         return new StringListSetting(this.name, this.description, StringListSetting.frozenCopy(this.defaultValue), this.onChanged, this.visible);
      }
   }
}
