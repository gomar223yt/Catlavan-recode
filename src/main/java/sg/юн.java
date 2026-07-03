package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.system.MemoryUtil;

public class юн extends 西Е implements AutoCloseable {
   FloatBuffer uniformFloatBuffer;
   int uniformType;
   int uniformLocation;
   Logger LOGGER;
   int uniformCount;
   IntBuffer uniformIntBuffer;
   boolean dirty;
   П1 shaderManager;
   String shaderName;

   private void uploadFloat() {
      ((Buffer)this.uniformFloatBuffer).clear();
      switch (this.uniformType) {
         case 4:
            RenderSystem.uniformMatrix4fvAlt(this.uniformLocation, this.uniformFloatBuffer);
            break;
         case 5:
            RenderSystem.uniformFloatBuffer(this.uniformLocation, this.uniformFloatBuffer);
            break;
         case 6:
            RenderSystem.uniformMatrix4fv(this.uniformLocation, this.uniformFloatBuffer);
            break;
         case 7:
            RenderSystem.method5468(this.uniformLocation, this.uniformFloatBuffer);
            break;
         default:
            LOGGER.warn("Uniform.upload called, but count value ({}) is not in the range of 1 to 4. Ignoring.", this.uniformCount);
      }
   }

   @Override
   public void close() {
      if (this.uniformIntBuffer != null) {
         MemoryUtil.memFree(this.uniformIntBuffer);
      }

      if (this.uniformFloatBuffer != null) {
         MemoryUtil.memFree(this.uniformFloatBuffer);
      }
   }

   private void markDirty() {
      this.dirty = true;
      if (this.shaderManager != null) {
         this.shaderManager.markDirty();
      }
   }

   public static void НБ() {
      LOGGER = LogManager.getLogger();
   }

   public static int parseType(String var0) {
      byte var1 = -1;
      if ("int".equals(var0)) {
         var1 = 0;
      } else if ("float".equals(var0)) {
         var1 = 4;
      } else if (var0.startsWith("matrix")) {
         if (var0.endsWith("2x2")) {
            var1 = 8;
         } else if (var0.endsWith("3x3")) {
            var1 = 9;
         } else if (var0.endsWith("4x4")) {
            var1 = 10;
         }
      }

      return var1;
   }

   public static void func_227805_a_(int var0, int var1) {
      RenderSystem.blendEquation(var0, var1);
   }

   @Override
   public void set(float[] var1) {
      if (var1.length < this.uniformCount) {
         LOGGER.warn("Uniform.set called with a too-small value array (expected {}, got {}). Ignoring.", this.uniformCount, var1.length);
      } else {
         ((Buffer)this.uniformFloatBuffer).position(0);
         this.uniformFloatBuffer.put(var1);
         ((Buffer)this.uniformFloatBuffer).position(0);
         this.markDirty();
      }
   }

   @Override
   public void set(float var1, float var2) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      this.uniformFloatBuffer.put(0, var1);
      this.uniformFloatBuffer.put(1, var2);
      this.markDirty();
   }

   @Override
   public void set(Ф8 var1) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      var1.write(this.uniformFloatBuffer);
      this.markDirty();
   }

   public void upload() {
      if (!this.dirty) {
      }

      this.dirty = false;
      if (this.uniformType <= 3) {
         this.uploadInt();
      } else if (this.uniformType <= 7) {
         this.uploadFloat();
      } else {
         if (this.uniformType > 10) {
            LOGGER.warn("Uniform.upload called, but type value ({}) is not a valid type. Ignoring.", this.uniformType);
            return;
         }

         this.uploadFloatMatrix();
      }
   }

   @Override
   public void setSafe(float var1, float var2, float var3, float var4) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      if (this.uniformType >= 4) {
         this.uniformFloatBuffer.put(0, var1);
      }

      if (this.uniformType >= 5) {
         this.uniformFloatBuffer.put(1, var2);
      }

      if (this.uniformType >= 6) {
         this.uniformFloatBuffer.put(2, var3);
      }

      if (this.uniformType >= 7) {
         this.uniformFloatBuffer.put(3, var4);
      }

      this.markDirty();
   }

   public юн(String var1, int var2, int var3, П1 var4) {
      this.shaderName = var1;
      this.uniformCount = var3;
      this.uniformType = var2;
      this.shaderManager = var4;
      if (var2 <= 3) {
         this.uniformIntBuffer = MemoryUtil.memAllocInt(var3);
         this.uniformFloatBuffer = null;
      } else {
         this.uniformIntBuffer = null;
         this.uniformFloatBuffer = MemoryUtil.memAllocFloat(var3);
      }

      this.uniformLocation = -1;
      this.markDirty();
   }

   public static int func_227806_a_(int var0, CharSequence var1) {
      return GlStateManager.getUniformLocation(var0, var1);
   }

   private void uploadFloatMatrix() {
      ((Buffer)this.uniformFloatBuffer).clear();
      switch (this.uniformType) {
         case 8:
            RenderSystem.uniformMatrix4fvTranspose(this.uniformLocation, false, this.uniformFloatBuffer);
            break;
         case 9:
            RenderSystem.uniformMatrix4fvGenBuffers(this.uniformLocation, false, this.uniformFloatBuffer);
            break;
         case 10:
            RenderSystem.uniformMatrix3fv(this.uniformLocation, false, this.uniformFloatBuffer);
      }
   }

   @Override
   public void set(float var1, float var2, float var3) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      this.uniformFloatBuffer.put(0, var1);
      this.uniformFloatBuffer.put(1, var2);
      this.uniformFloatBuffer.put(2, var3);
      this.markDirty();
   }

   @Override
   public void set(int var1, int var2, int var3, int var4) {
      ((Buffer)this.uniformIntBuffer).position(0);
      if (this.uniformType >= 0) {
         this.uniformIntBuffer.put(0, var1);
      }

      if (this.uniformType >= 1) {
         this.uniformIntBuffer.put(1, var2);
      }

      if (this.uniformType >= 2) {
         this.uniformIntBuffer.put(2, var3);
      }

      if (this.uniformType >= 3) {
         this.uniformIntBuffer.put(3, var4);
      }

      this.markDirty();
   }

   public String getShaderName() {
      return this.shaderName;
   }

   @Override
   public void set(float var1, float var2, float var3, float var4) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      this.uniformFloatBuffer.put(var1);
      this.uniformFloatBuffer.put(var2);
      this.uniformFloatBuffer.put(var3);
      this.uniformFloatBuffer.put(var4);
      ((Buffer)this.uniformFloatBuffer).flip();
      this.markDirty();
   }

   public static int func_227807_b_(int var0, CharSequence var1) {
      return GlStateManager.getAttribLocation(var0, var1);
   }

   private void uploadInt() {
      ((Buffer)this.uniformFloatBuffer).clear();
      switch (this.uniformType) {
         case 0:
            RenderSystem.genBuffers(this.uniformLocation, this.uniformIntBuffer);
            break;
         case 1:
            RenderSystem.genTextures(this.uniformLocation, this.uniformIntBuffer);
            break;
         case 2:
            RenderSystem.uniformIntBuffer(this.uniformLocation, this.uniformIntBuffer);
            break;
         case 3:
            RenderSystem.deleteTextures(this.uniformLocation, this.uniformIntBuffer);
            break;
         default:
            LOGGER.warn("Uniform.upload called, but count value ({}) is  not in the range of 1 to 4. Ignoring.", this.uniformCount);
      }
   }

   @Override
   public void set(float var1) {
      ((Buffer)this.uniformFloatBuffer).position(0);
      this.uniformFloatBuffer.put(0, var1);
      this.markDirty();
   }

   public void setUniformLocation(int var1) {
      this.uniformLocation = var1;
   }
}
