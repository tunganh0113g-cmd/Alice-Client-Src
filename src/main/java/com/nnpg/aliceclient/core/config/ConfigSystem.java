package com.nnpg.aliceclient.core.config;

import net.minecraft.nbt.NbtCompound;

public interface ConfigSystem {
   String name();

   NbtCompound toTag();

   void fromTag(NbtCompound var1);
}
