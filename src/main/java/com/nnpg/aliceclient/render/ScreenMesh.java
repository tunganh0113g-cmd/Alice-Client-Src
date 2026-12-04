package com.nnpg.aliceclient.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.nnpg.aliceclient.access.b.uz;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import net.minecraft.client.gl.GpuDeviceInfo;
public final class ScreenMesh implements AutoCloseable {
   private static final int INITIAL_VERTICES = 16;
   private static final int INITIAL_INDICES = 24;
   private final AliceVertexFormats.Layout layout;
   private final int stride;
   private ByteBuffer pool;
   private int vertexCount;
   private int[] indices = new int[24];
   private int indexCount;
   private ByteBuffer stream;
   private boolean dirty = true;
   private boolean pixelSpace;
   private double pixelsToNdcX = 1.0;
   private double pixelsToNdcY = 1.0;
   private boolean hasPos;
   private boolean hasUv;
   private boolean hasColor;
   private double rawPosX;
   private double rawPosY;
   private float posX;
   private float posY;
   private float uvU;
   private float uvV;
   private int colorR;
   private int colorG;
   private int colorB;
   private int colorA;
   private double[] rawXY = new double[32];
   private float[] rawUV = new float[32];
   private int[] rawRGBA = new int[64];
   private GpuBuffer gpu;
public ScreenMesh(AliceVertexFormats.Layout var1) {
      this.layout = var1;
      this.stride = var1.stride();
      this.pool = allocate(16 * this.stride);
   }

   public AliceVertexFormats.Layout layout() {
      return this.layout;
   }

   public void begin() {
      this.clear();
      this.pixelSpace = false;
      this.pixelsToNdcX = 1.0;
      this.pixelsToNdcY = 1.0;
   }

   public void begin(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         this.clear();
         this.pixelSpace = true;
         double[] var3 = uz.h(var1, var2);
         if (var3 != null) {
            this.pixelsToNdcX = var3[0];
            this.pixelsToNdcY = var3[1];
         } else {
            this.pixelsToNdcX = 2.0 / var1;
            this.pixelsToNdcY = 2.0 / var2;
         }
      } else {
         throw new IllegalArgumentException("Target size must be positive: " + var1 + "x" + var2);
      }
   }

   private void clear() {
      this.vertexCount = 0;
      this.indexCount = 0;
      this.hasPos = false;
      this.hasUv = false;
      this.hasColor = false;
      this.dirty = true;
   }

   public ScreenMesh pos(double var1, double var3) {
      this.rawPosX = var1;
      this.rawPosY = var3;
      Long var5 = uz.i(this.pixelSpace, this.pixelsToNdcX, this.pixelsToNdcY, var1, var3);
      if (var5 != null) {
         long var6 = var5;
         this.posX = Float.intBitsToFloat((int)(var6 >>> 32));
         this.posY = Float.intBitsToFloat((int)var6);
      } else {
         this.posJava(var1, var3);
      }

      this.hasPos = true;
      return this;
   }

   private void posJava(double var1, double var3) {
      if (this.pixelSpace) {
         this.posX = (float)(var1 * this.pixelsToNdcX - 1.0);
         this.posY = (float)(1.0 - var3 * this.pixelsToNdcY);
      } else {
         this.posX = (float)var1;
         this.posY = (float)var3;
      }
   }

   public ScreenMesh uv(float var1, float var2) {
      if (!this.layout.hasUv()) {
         throw new IllegalStateException("Layout " + this.layout + " has no UV");
      }

      this.uvU = var1;
      this.uvV = var2;
      this.hasUv = true;
      return this;
   }

   public ScreenMesh color(Color var1) {
      return this.color(var1.r, var1.g, var1.b, var1.a);
   }

   public ScreenMesh color(int var1, int var2, int var3, int var4) {
      if (!this.layout.hasColor()) {
         throw new IllegalStateException("Layout " + this.layout + " has no colour");
      }

      this.colorR = Color.clamp(var1);
      this.colorG = Color.clamp(var2);
      this.colorB = Color.clamp(var3);
      this.colorA = Color.clamp(var4);
      this.hasColor = true;
      return this;
   }

   public int endVertex() {
      if (!this.hasPos) {
         throw new IllegalStateException("Vertex has no position");
      }

      if (this.layout.hasUv() && !this.hasUv) {
         throw new IllegalStateException("Vertex has no UV");
      }

      if (this.layout.hasColor() && !this.hasColor) {
         throw new IllegalStateException("Vertex has no colour");
      }

      int var1 = (this.vertexCount + 1) * this.stride;
      if (var1 > this.pool.capacity()) {
         ByteBuffer var2 = allocate(Math.max(var1, this.pool.capacity() * 2));
         var2.put(0, this.pool, 0, this.vertexCount * this.stride);
         this.pool = var2;
      }

      this.ensureRawCapacity(this.vertexCount + 1);
      int var6 = this.vertexCount * 2;
      this.rawXY[var6] = this.rawPosX;
      this.rawXY[var6 + 1] = this.rawPosY;
      int var3 = this.vertexCount * this.stride;
      this.pool.putFloat(var3 + this.layout.positionOffset(), this.posX);
      this.pool.putFloat(var3 + this.layout.positionOffset() + 4, this.posY);
      if (this.layout.hasUv()) {
         this.rawUV[var6] = this.uvU;
         this.rawUV[var6 + 1] = this.uvV;
         this.pool.putFloat(var3 + this.layout.uvOffset(), this.uvU);
         this.pool.putFloat(var3 + this.layout.uvOffset() + 4, this.uvV);
      }

      if (this.layout.hasColor()) {
         int var4 = this.vertexCount * 4;
         this.rawRGBA[var4] = this.colorR;
         this.rawRGBA[var4 + 1] = this.colorG;
         this.rawRGBA[var4 + 2] = this.colorB;
         this.rawRGBA[var4 + 3] = this.colorA;
         int var5 = var3 + this.layout.colorOffset();
         this.pool.put(var5, (byte)this.colorR);
         this.pool.put(var5 + 1, (byte)this.colorG);
         this.pool.put(var5 + 2, (byte)this.colorB);
         this.pool.put(var5 + 3, (byte)this.colorA);
      }

      this.hasPos = false;
      this.hasUv = false;
      this.hasColor = false;
      this.dirty = true;
      return this.vertexCount++;
   }

   private void ensureRawCapacity(int var1) {
      if (var1 * 2 > this.rawXY.length) {
         int var2 = Math.max(var1, this.rawXY.length);
         this.rawXY = Arrays.copyOf(this.rawXY, var2 * 2);
         if (this.layout.hasUv()) {
            this.rawUV = Arrays.copyOf(this.rawUV, var2 * 2);
         }

         if (this.layout.hasColor()) {
            this.rawRGBA = Arrays.copyOf(this.rawRGBA, var2 * 4);
         }
      } else {
         if (this.layout.hasUv() && var1 * 2 > this.rawUV.length) {
            this.rawUV = Arrays.copyOf(this.rawUV, Math.max(var1 * 2, this.rawUV.length * 2));
         }

         if (this.layout.hasColor() && var1 * 4 > this.rawRGBA.length) {
            this.rawRGBA = Arrays.copyOf(this.rawRGBA, Math.max(var1 * 4, this.rawRGBA.length * 2));
         }
      }
   }

   public void triangle(int var1, int var2, int var3) {
      this.checkIndex(var1);
      this.checkIndex(var2);
      this.checkIndex(var3);
      if (this.indexCount + 3 > this.indices.length) {
         this.indices = Arrays.copyOf(this.indices, this.indices.length * 2);
      }

      this.indices[this.indexCount++] = var1;
      this.indices[this.indexCount++] = var2;
      this.indices[this.indexCount++] = var3;
      this.dirty = true;
   }

   public void quad(int var1, int var2, int var3, int var4) {
      this.triangle(var1, var2, var3);
      this.triangle(var1, var3, var4);
   }

   private void checkIndex(int var1) {
      if (var1 < 0 || var1 >= this.vertexCount) {
         throw new IllegalArgumentException("Vertex " + var1 + " was not committed (vertex count " + this.vertexCount + ")");
      }
   }

   public int vertexCount() {
      return this.vertexCount;
   }

   public int drawVertexCount() {
      return this.indexCount;
   }

   public ByteBuffer drawData() {
      int var1 = this.indexCount * this.stride;
      if (this.stream == null || this.stream.capacity() < var1) {
         this.stream = allocate(Math.max(var1, this.stride * 6));
      }

      this.stream.clear();
      if (this.indexCount > 0 && this.vertexCount <= 65536 && this.indexCount <= 196608) {
         double[] var2 = Arrays.copyOf(this.rawXY, this.vertexCount * 2);
         float[] var3 = this.layout.hasUv() ? Arrays.copyOf(this.rawUV, this.vertexCount * 2) : null;
         int[] var4 = this.layout.hasColor() ? Arrays.copyOf(this.rawRGBA, this.vertexCount * 4) : null;
         byte[] var5 = uz.l(
            this.stride,
            this.layout.positionOffset(),
            this.layout.hasUv(),
            this.layout.uvOffset(),
            this.layout.hasColor(),
            this.layout.colorOffset(),
            this.pixelSpace,
            this.pixelsToNdcX,
            this.pixelsToNdcY,
            var2,
            var3,
            var4,
            this.indices,
            this.indexCount
         );
         if (var5 != null && var5.length == var1) {
            this.stream.put(0, var5, 0, var1);
            this.stream.limit(var1).position(0);
            return this.stream;
         }
      }

      this.drawDataJava(var1);
      return this.stream;
   }

   private void drawDataJava(int var1) {
      for (int var2 = 0; var2 < this.indexCount; var2++) {
         this.stream.put(var2 * this.stride, this.pool, this.indices[var2] * this.stride, this.stride);
      }

      this.stream.limit(var1).position(0);
   }

   public GpuBuffer upload() {
      RenderSystem.assertOnRenderThread();
      int var1 = this.indexCount * this.stride;
      if (var1 == 0) {
         return null;
      }

      if (!this.dirty && this.gpu != null && !this.gpu.isClosed()) {
         return this.gpu;
      }

      ByteBuffer var2 = this.drawData();
      GpuDevice var3 = RenderSystem.getDevice();
      boolean var4 = this.gpu != null && !this.gpu.isClosed() && this.gpu.size() >= var1 && !GpuDeviceInfo.get(var3).requiresRecreateOnUploadToBuffer();
      if (var4) {
         var3.createCommandEncoder().writeToBuffer(this.gpu.slice(0L, var1), var2);
      } else {
         this.closeGpu();
         this.gpu = var3.createBuffer(() -> "ALICE screen mesh " + this.layout, 40, var2);
      }

      this.dirty = false;
      return this.gpu;
   }

   private void closeGpu() {
      if (this.gpu != null && !this.gpu.isClosed()) {
         this.gpu.close();
      }

      this.gpu = null;
   }

   @Override
   public void close() {
      this.closeGpu();
      this.dirty = true;
   }

   private static ByteBuffer allocate(int var0) {
      return ByteBuffer.allocateDirect(var0).order(ByteOrder.nativeOrder());
   }

}
