package com.nnpg.aliceclient.core.module;

import java.util.Optional;
import net.minecraft.nbt.NbtCompound;

@FunctionalInterface
public interface ModuleStore {
   ModuleStore NONE = var0 -> Optional.empty();

   Optional<NbtCompound> saved(String var1);

   default void remember(Module var1) {
   }
}
