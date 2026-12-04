package com.nnpg.aliceclient.core.setting;

@FunctionalInterface
public interface IVisible {
   boolean isVisible();

   static IVisible whenEnabled(Setting<Boolean> var0) {
      return new EnabledSettingVisibility(var0);
   }
}
