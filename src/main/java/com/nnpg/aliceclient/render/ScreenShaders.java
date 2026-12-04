package com.nnpg.aliceclient.render;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderSourceGetter;
import net.minecraft.util.Identifier;
public final class ScreenShaders {
   public static final Identifier COLOR_VERTEX = Identifier.of("aliceclient", "shaders/screen_color.vert");
   public static final Identifier COLOR_FRAGMENT = Identifier.of("aliceclient", "shaders/screen_color.frag");
   public static final Identifier TEXTURE_VERTEX = Identifier.of("aliceclient", "shaders/screen_texture.vert");
   public static final Identifier TEXTURE_FRAGMENT = Identifier.of("aliceclient", "shaders/screen_texture.frag");
   public static final String COLOR_VERTEX_SOURCE = "#version 330 core\n\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec4 Color;\n\nout vec4 vertexColor;\n\nvoid main() {\n    gl_Position = vec4(Position, 0.0, 1.0);\n    vertexColor = Color;\n}\n";
   public static final String COLOR_FRAGMENT_SOURCE = "#version 330 core\n\nin vec4 vertexColor;\nout vec4 fragColor;\n\nvoid main() {\n    fragColor = vertexColor;\n}\n";
   public static final String TEXTURE_VERTEX_SOURCE = "#version 330 core\n\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV0;\nlayout (location = 2) in vec4 Color;\n\nout vec2 texCoord;\nout vec4 vertexColor;\n\nvoid main() {\n    gl_Position = vec4(Position, 0.0, 1.0);\n    texCoord = UV0;\n    vertexColor = Color;\n}\n";
   public static final String TEXTURE_FRAGMENT_SOURCE = "#version 330 core\n\nuniform sampler2D u_Texture;\n\nin vec2 texCoord;\nin vec4 vertexColor;\nout vec4 fragColor;\n\nvoid main() {\n    fragColor = texture(u_Texture, texCoord) * vertexColor;\n}\n";
   public static final ShaderSourceGetter SOURCES = ScreenShaders::pp$81b56591$source;
private ScreenShaders() {
   }

   public static String pp$81b56591$source(Identifier var0, ShaderType var1) {
      if (var1 == ShaderType.VERTEX) {
         if (var0.equals(COLOR_VERTEX)) {
            return "#version 330 core\n\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec4 Color;\n\nout vec4 vertexColor;\n\nvoid main() {\n    gl_Position = vec4(Position, 0.0, 1.0);\n    vertexColor = Color;\n}\n";
         }

         if (var0.equals(TEXTURE_VERTEX)) {
            return "#version 330 core\n\nlayout (location = 0) in vec2 Position;\nlayout (location = 1) in vec2 UV0;\nlayout (location = 2) in vec4 Color;\n\nout vec2 texCoord;\nout vec4 vertexColor;\n\nvoid main() {\n    gl_Position = vec4(Position, 0.0, 1.0);\n    texCoord = UV0;\n    vertexColor = Color;\n}\n";
         }
      } else if (var1 == ShaderType.FRAGMENT) {
         if (var0.equals(COLOR_FRAGMENT)) {
            return "#version 330 core\n\nin vec4 vertexColor;\nout vec4 fragColor;\n\nvoid main() {\n    fragColor = vertexColor;\n}\n";
         }

         if (var0.equals(TEXTURE_FRAGMENT)) {
            return "#version 330 core\n\nuniform sampler2D u_Texture;\n\nin vec2 texCoord;\nin vec4 vertexColor;\nout vec4 fragColor;\n\nvoid main() {\n    fragColor = texture(u_Texture, texCoord) * vertexColor;\n}\n";
         }
      }

      return null;
   }

   public static void precompile(RenderPipeline var0, ShaderSourceGetter var1) {
      CompiledRenderPipeline var2 = RenderSystem.getDevice().precompilePipeline(var0, var1);
      if (!var2.isValid()) {
         throw new IllegalStateException("Shader pipeline " + var0.getLocation() + " failed to compile");
      }
   }

}
