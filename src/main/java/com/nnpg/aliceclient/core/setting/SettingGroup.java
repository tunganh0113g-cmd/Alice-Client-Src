package com.nnpg.aliceclient.core.setting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
public class SettingGroup implements Iterable<Setting<?>> {
   public final String name;
   public boolean sectionExpanded;
   private final List<Setting<?>> settings = new ArrayList<>();
public SettingGroup(String var1, boolean var2) {
      this.name = var1;
      this.sectionExpanded = var2;
   }

   public <T> Setting<T> add(Setting<T> var1) {
      Objects.requireNonNull(var1, "setting");
      if (this.get(var1.name) != null) {
         Setting.LOG.warn("Settings group {} already has a setting named {}; both share one saved value", this.name, var1.name);
      }

      this.settings.add(var1);
      return var1;
   }

   public Setting<?> get(String var1) {
      for (Setting var3 : this.settings) {
         if (var3.name.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public List<Setting<?>> getSettings() {
      return Collections.unmodifiableList(this.settings);
   }

   @Override
   public Iterator<Setting<?>> iterator() {
      return this.getSettings().iterator();
   }

}
