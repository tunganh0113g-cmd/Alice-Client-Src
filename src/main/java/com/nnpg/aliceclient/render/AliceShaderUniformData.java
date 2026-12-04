package com.nnpg.aliceclient.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.gl.DynamicUniformStorage.Uploadable;

public record AliceShaderUniformData(
   float brightness,
   float contrast,
   float saturation,
   float gamma,
   float tintR,
   float tintG,
   float tintB,
   float tintStrength,
   float vignette,
   float vignetteRadius,
   float chromatic,
   float grain,
   float sharpen,
   float hueShift,
   float filter,
   float filterStrength,
   float texelX,
   float texelY,
   float time,
   float aspect
) implements Uploadable {
   public void write(ByteBuffer buffer) {
      Std140Builder.intoBuffer(buffer)
         .putVec4(this.brightness, this.contrast, this.saturation, this.gamma)
         .putVec4(this.tintR, this.tintG, this.tintB, this.tintStrength)
         .putVec4(this.vignette, this.vignetteRadius, this.chromatic, this.grain)
         .putVec4(this.sharpen, this.hueShift, this.filter, this.filterStrength)
         .putVec4(this.texelX, this.texelY, this.time, this.aspect);
   }
}
