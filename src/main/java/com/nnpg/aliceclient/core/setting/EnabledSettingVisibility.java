package com.nnpg.aliceclient.core.setting;

public final class EnabledSettingVisibility implements IVisible {
   private final Setting<Boolean> setting;

   public EnabledSettingVisibility(Setting<Boolean> var1) {
      this.setting = var1;
   }

   @Override
   public boolean isVisible() {
      return this.setting.get();
   }
}
