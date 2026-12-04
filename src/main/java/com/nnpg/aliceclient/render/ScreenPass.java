package com.nnpg.aliceclient.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import net.minecraft.client.gl.GpuSampler;
public final class ScreenPass {
   private GpuTextureView color;
   private GpuTextureView depth;
   private RenderPipeline pipeline;
   private ScreenMesh mesh;
   private boolean fullscreen;
   private final Map<String, GpuBufferSlice> uniforms = new LinkedHashMap<>();
   private final Map<String, ScreenPass.Sampled> samplers = new LinkedHashMap<>();
   @GeneratedField
   private static String[] 1nwMGA7pYvlB9rCu = new String[9];

   private ScreenPass() {
   }

   public static ScreenPass begin() {
      return new ScreenPass();
   }

   public ScreenPass target(GpuTextureView var1) {
      return this.target(var1, null);
   }

   public ScreenPass target(GpuTextureView var1, GpuTextureView var2) {
      this.color = var1;
      this.depth = var2;
      return this;
   }

   public ScreenPass pipeline(RenderPipeline var1) {
      this.pipeline = var1;
      return this;
   }

   public ScreenPass mesh(ScreenMesh var1) {
      this.mesh = var1;
      this.fullscreen = false;
      return this;
   }

   public ScreenPass fullscreen() {
      this.mesh = null;
      this.fullscreen = true;
      return this;
   }

   public ScreenPass uniform(String var1, GpuBufferSlice var2) {
      this.uniforms.put(var1, var2);
      return this;
   }

   public ScreenPass uniform(String var1, GpuBuffer var2) {
      return this.uniform(var1, var2.slice());
   }

   public ScreenPass sampler(String var1, GpuTextureView var2, GpuSampler var3) {
      this.samplers.put(var1, new ScreenPass.Sampled(var2, var3));
      return this;
   }

   public void pp$81b56591$validate() {
      if (this.pipeline == null) {
         throw new IllegalStateException(1nwMGA7pYvlB9rCu[7]);
      }

      if (this.mesh == null && !this.fullscreen) {
         throw new IllegalStateException(1nwMGA7pYvlB9rCu[4]);
      }

      if (this.pipeline.getVertexFormatMode() != DrawMode.TRIANGLES) {
         throw new IllegalStateException(
            1nwMGA7pYvlB9rCu[3] + this.pipeline.getLocation() + 1nwMGA7pYvlB9rCu[5] + this.pipeline.getVertexFormatMode() + 1nwMGA7pYvlB9rCu[8]
         );
      }

      AliceVertexFormats.Layout var1 = this.fullscreen ? AliceVertexFormats.POS2 : this.mesh.layout();
      if (!var1.format().equals(this.pipeline.getVertexFormat())) {
         throw new IllegalStateException(
            1nwMGA7pYvlB9rCu[3] + this.pipeline.getLocation() + 1nwMGA7pYvlB9rCu[6] + this.pipeline.getVertexFormat() + 1nwMGA7pYvlB9rCu[2] + var1
         );
      }
   }

   public void draw() {
      RenderSystem.assertOnRenderThread();
      if (this.color == null) {
         throw new IllegalStateException(1nwMGA7pYvlB9rCu[1]);
      }

      this.pp$81b56591$validate();
      ScreenMesh var1 = this.fullscreen ? ScreenPass.Fullscreen.MESH : this.mesh;
      GpuBuffer var2 = var1.upload();
      if (var2 != null) {
         CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var4 = var3.createRenderPass(
            () -> 1nwMGA7pYvlB9rCu[0] + this.pipeline.getLocation(), this.color, OptionalInt.empty(), this.depth, OptionalDouble.empty()
         );

         try {
            var4.setPipeline(this.pipeline);

            for (Entry var6 : this.uniforms.entrySet()) {
               var4.setUniform((String)var6.getKey(), (GpuBufferSlice)var6.getValue());
            }

            for (Entry var10 : this.samplers.entrySet()) {
               var4.bindTexture((String)var10.getKey(), ((ScreenPass.Sampled)var10.getValue()).view(), ((ScreenPass.Sampled)var10.getValue()).sampler());
            }

            var4.setVertexBuffer(0, var2);
            var4.draw(0, var1.drawVertexCount());
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            var4.close();
         }
      }
   }

   public static ScreenMesh pp$81b56591$buildFullscreen() {
      ScreenMesh var0 = new ScreenMesh(AliceVertexFormats.POS2);
      var0.begin();
      var0.quad(var0.pos(-1.0, -1.0).endVertex(), var0.pos(1.0, -1.0).endVertex(), var0.pos(1.0, 1.0).endVertex(), var0.pos(-1.0, 1.0).endVertex());
      return var0;
   }

   static {
      cF76IGTAhoIBHHDf();
   }

   @GeneratedMethod
   private static String _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(char[] var0, long var1, int var3) {
      int var4 = 1125085718 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void cF76IGTAhoIBHHDf() {
      1nwMGA7pYvlB9rCu[0] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'\uea07', '玩', '푺', '녨', '稉', 'ꌿ', 'ꎄ', '➄', '吊', '\uddea', '똾', 'ᑑ', '셾', '얯', '洞', '召', 'ﰩ', 'ꍹ'}, 36963L, -1587655367
      );
      1nwMGA7pYvlB9rCu[1] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'䧿', '⯮', '往', '즞', 'ꗘ', '瘳', '蔞', 'ᝇ', '纉', '\udefa', '敉', '펻', '핔', '᧞', '�', '\ue09f', '㤟', '㧸', '唺', '拯', '᪔', '苭', '쨑', '\uda32', '껭'},
         17734L,
         -1658266644
      );
      1nwMGA7pYvlB9rCu[2] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'㬸', 'ᨩ', '娋', '캏', '\ue886', 'ﾡ', '빆', '翂', '㤚', '\ue664', '䢮', '￨', '搄', '붍', '簪', '哌', 'ⲗ', '쌮', '諲'}, 27569L, 2032671543
      );
      1nwMGA7pYvlB9rCu[3] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'\ude30', '靖', 'ૻ', '\u2d72', 'ᕺ', '\ue526', '流', '빂', 'ႚ'}, 88421L, -20193160
      );
      1nwMGA7pYvlB9rCu[4] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'胉', '筤', 'ℴ', '岦', 'ཡ', '哣', 'ꫮ', '胇', '노', 'ၺ', '톙', '\uf07b', '枔', '垬', '\udf0d', '\uecef', '刞', '뇐', '\ude3e', '뾞', '椙', '搬', '앾'},
         61366L,
         16930394
      );
      1nwMGA7pYvlB9rCu[5] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(new char[]{'賬', '⮟', '㓑', '檚', '泻', '䭌', '췞'}, 97261L, -1871930035);
      1nwMGA7pYvlB9rCu[6] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{'圜', '\udfd7', 'ᆟ', '穤', 'ꋔ', '쟳', '똋', '筕', 'ꩌ', '둺', '\u0ad7', '⁋', '빚', '洲', '塞', '鸂', '쵽', '䳅', '\uea3a'}, 89917L, 808986893
      );
      1nwMGA7pYvlB9rCu[7] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{
            '熥',
            '렠',
            '胐',
            'Ế',
            '厁',
            '\ud86b',
            'ആ',
            '鍿',
            '䐽',
            'ﰺ',
            'ﳼ',
            '䪯',
            '㵶',
            'ꏎ',
            '\ueb2c',
            '몯',
            'ぐ',
            '顖',
            '薓',
            '呣',
            '穿',
            '랭',
            'ﲳ',
            'ᒓ',
            '\uf391',
            '绳',
            '䗚'
         },
         23347L,
         1276982009
      );
      1nwMGA7pYvlB9rCu[8] = _mJ5H6F9k0pBJRni/* $VF was: 4mJ5H6F9k0pBJRni */(
         new char[]{
            '徠',
            '\udbbb',
            '\uf541',
            '揰',
            '샞',
            'ퟺ',
            '쳒',
            '궹',
            '㛺',
            'ఋ',
            '윪',
            '\u20f8',
            '촯',
            '˺',
            '쳌',
            '㔟',
            '≺',
            '獃',
            '帓',
            '뚨',
            '뗜',
            '棃',
            '빭',
            '毾',
            '꼻',
            '\ued97',
            '㽹',
            '菓',
            '摹',
            '伎'
         },
         98069L,
         1408935459
      );
   }

   private static final class Fullscreen {
      public static final ScreenMesh MESH = ScreenPass.pp$81b56591$buildFullscreen();
   }

   private record Sampled(GpuTextureView view, GpuSampler sampler) {
   }
}
