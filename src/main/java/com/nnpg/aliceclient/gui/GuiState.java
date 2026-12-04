package com.nnpg.aliceclient.gui;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.nbt.NbtCompound;
public final class GuiState {
   public static final String KEY_PAGE = "page";
   public static final String KEY_MODULE = "module";
   public static final String KEY_QUERY = "query";
   public static final String KEY_SIDEBAR_SCROLL = "sidebarScroll";
   public static final String KEY_MODULE_SCROLL = "moduleScroll";
   public static final String KEY_SETTINGS_SCROLL = "settingsScroll";
   public static final String KEY_GUI_SCROLL = "guiScroll";
   public static final String KEY_CLASSIC_QUERY = "classicQuery";
   public static final String KEY_CLASSIC_SCROLL = "classicScroll";
   public String page;
   public String module;
   public String query = "";
   public int sidebarScroll;
   public int moduleScroll;
   public int settingsScroll;
   public int guiScroll;
   public String classicQuery = "";
   public final Map<String, Integer> classicScroll = new LinkedHashMap<>();
public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      if (this.page != null) {
         var1.putString("page", this.page);
      }

      if (this.module != null) {
         var1.putString("module", this.module);
      }

      if (!this.query.isEmpty()) {
         var1.putString("query", this.query);
      }

      putPositive(var1, "sidebarScroll", this.sidebarScroll);
      putPositive(var1, "moduleScroll", this.moduleScroll);
      putPositive(var1, "settingsScroll", this.settingsScroll);
      putPositive(var1, "guiScroll", this.guiScroll);
      if (!this.classicQuery.isEmpty()) {
         var1.putString("classicQuery", this.classicQuery);
      }

      NbtCompound var2 = new NbtCompound();
      this.classicScroll.forEach((var1x, var2x) -> putPositive(var2, var1x, var2x));
      if (!var2.isEmpty()) {
         var1.put("classicScroll", var2);
      }

      return var1;
   }

   public void fromTag(NbtCompound var1) {
      this.page = (String)var1.getString("page").orElse(null);
      this.module = (String)var1.getString("module").orElse(null);
      this.query = var1.getString("query", "");
      this.sidebarScroll = Math.max(0, var1.getInt("sidebarScroll", 0));
      this.moduleScroll = Math.max(0, var1.getInt("moduleScroll", 0));
      this.settingsScroll = Math.max(0, var1.getInt("settingsScroll", 0));
      this.guiScroll = Math.max(0, var1.getInt("guiScroll", 0));
      this.classicQuery = var1.getString("classicQuery", "");
      this.classicScroll.clear();
      NbtCompound var2 = var1.getCompoundOrEmpty("classicScroll");

      for (String var4 : var2.getKeys()) {
         int var5 = var2.getInt(var4, 0);
         if (var5 > 0) {
            this.classicScroll.put(var4, var5);
         }
      }
   }

   private static void putPositive(NbtCompound var0, String var1, int var2) {
      if (var2 > 0) {
         var0.putInt(var1, var2);
      }
   }

}
