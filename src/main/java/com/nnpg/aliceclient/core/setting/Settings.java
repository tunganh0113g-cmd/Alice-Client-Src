package com.nnpg.aliceclient.core.setting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
public class Settings implements Iterable<SettingGroup> {
   public static final int SCHEMA_VERSION = 1;
   public static final String DEFAULT_GROUP = "General";
   private final List<SettingGroup> groups = new ArrayList<>();
   private SettingGroup defaultGroup;
public SettingGroup getDefaultGroup() {
      if (this.defaultGroup == null) {
         this.defaultGroup = this.createGroup("General");
      }

      return this.defaultGroup;
   }

   public SettingGroup createGroup(String var1) {
      return this.createGroup(var1, true);
   }

   public SettingGroup createGroup(String var1, boolean var2) {
      SettingGroup var3 = this.getGroup(var1);
      if (var3 != null) {
         return var3;
      }

      SettingGroup var4 = new SettingGroup(var1, var2);
      this.groups.add(var4);
      return var4;
   }

   public SettingGroup getGroup(String var1) {
      for (SettingGroup var3 : this.groups) {
         if (var3.name.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public List<SettingGroup> getGroups() {
      return Collections.unmodifiableList(this.groups);
   }

   public Setting<?> get(String var1) {
      for (SettingGroup var3 : this.groups) {
         Setting var4 = var3.get(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   public <S extends Setting<?>> S get(String var1, Class<S> var2) {
      Setting var3 = this.get(var1);
      return (S)(var2.isInstance(var3) ? var2.cast(var3) : null);
   }

   public void reset() {
      for (SettingGroup var2 : this.groups) {
         for (Setting var4 : var2) {
            var4.reset();
         }
      }
   }

   public boolean isEmpty() {
      for (SettingGroup var2 : this.groups) {
         if (!var2.getSettings().isEmpty()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public Iterator<SettingGroup> iterator() {
      return this.getGroups().iterator();
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putInt("schemaVersion", 1);
      NbtCompound var2 = new NbtCompound();

      for (SettingGroup var4 : this.groups) {
         NbtCompound var5 = new NbtCompound();

         for (Setting var7 : var4) {
            if (var7.isChanged()) {
               var5.put(var7.name, var7.pp$31e7d4a0$saveValue());
            }
         }

         if (!var5.isEmpty()) {
            var2.put(var4.name, var5);
         }
      }

      var1.put("groups", var2);
      return var1;
   }

   public Settings fromTag(NbtCompound var1) {
      int var2 = var1.getInt("schemaVersion", 1);
      if (var2 > 1) {
         Setting.LOG.warn("Settings saved with schema {} (this client reads {}); loading what matches", var2, 1);
      }

      NbtCompound var3 = var1.getCompoundOrEmpty("groups");

      for (SettingGroup var5 : this.groups) {
         NbtCompound var6 = var3.getCompoundOrEmpty(var5.name);

         for (Setting var8 : var5) {
            NbtElement var9 = var6.get(var8.name);

            try {
               if (var9 == null) {
                  var8.reset();
               } else if (!var8.pp$31e7d4a0$loadValue(var9)) {
                  Setting.LOG.warn("Ignored unreadable saved value for setting {}: {}", var8.name, var9);
               }
            } catch (RuntimeException var11) {
               Setting.LOG.error("Loading setting {} failed", var8.name, var11);
            }
         }
      }

      return this;
   }

}
