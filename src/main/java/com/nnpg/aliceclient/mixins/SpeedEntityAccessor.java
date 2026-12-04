package com.nnpg.aliceclient.mixins;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Entity.class)
public interface SpeedEntityAccessor {
   @Accessor("lastPos")
   Vec3d aliceclient$lastPos();
}
