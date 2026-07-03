package catlavan.render;

import java.util.Arrays;
import org.lwjgl.opengl.ARBShaderObjects;

public abstract class ShaderUniform {
   int programId = 0;
   int[] locationCache = new int[]{-1};
   String uniformName;

   public void useProgram(int var1) {
      if (this.programId != var1) {
         this.programId = var1;
         this.detach();
         this.ensureCapacity(var1);
      }
   }

   public void ensureCapacity() {
      this.programId = 0;
      this.locationCache = new int[]{-1};
      this.init();
   }

   protected abstract void ensureCapacity(int var1);

   private void detach() {
      if (this.programId >= this.locationCache.length) {
         int[] var1 = new int[this.programId * 2];
         Arrays.fill(var1, Integer.MIN_VALUE);
         System.arraycopy(this.locationCache, 0, var1, 0, this.locationCache.length);
         this.locationCache = var1;
      }
   }

   public ShaderUniform(String var1) {
      this.uniformName = var1;
   }

   public int getLocation() {
      if (this.programId <= 0) {
         return -1;
      } else {
         int var1 = this.locationCache[this.programId];
         if (var1 == Integer.MIN_VALUE) {
            var1 = ARBShaderObjects.glGetUniformLocationARB(this.programId, this.uniformName);
            this.locationCache[this.programId] = var1;
         }

         return var1;
      }
   }

   @Override
   public String toString() {
      return this.uniformName;
   }

   public boolean isActive() {
      return this.getLocation() >= 0;
   }

   public String getName() {
      return this.uniformName;
   }

   protected void findAndCacheLocation() {
      if (ShadersRender.method4936(this.uniformName) != 0) {
         this.invalidateCache();
      }
   }

   public void invalidateCache() {
      this.locationCache[this.programId] = -1;
   }

   protected abstract void init();

   public int getProgramId() {
      return this.programId;
   }

   protected static final void clearProgram() {
      ShadersRender.resetShaderState();
   }

   static {
      Жк = 0;
      Жф = 0;
   }
}
