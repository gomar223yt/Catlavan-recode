package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class FloatShaderUniform extends ShaderUniform {
   float[] cachedValues;

   public FloatShaderUniform(String var1) {
      super(var1);
      this.init();
   }

   @Override
   protected void ensureCapacity(int var1) {
      if (var1 >= this.cachedValues.length) {
         float[] var2 = this.cachedValues;
         float[] var3 = new float[var1 + 10];
         System.arraycopy(var2, 0, var3, 0, var2.length);

         for (int var4 = var2.length; var4 < var3.length; var4++) {
            var3[var4] = -Float.MAX_VALUE;
         }

         this.cachedValues = var3;
      }
   }

   public void set(float var1) {
      int var2 = this.getProgramId();
      float var3 = this.cachedValues[var2];
      if (var1 != var3) {
         this.cachedValues[var2] = var1;
         int var4 = this.getLocation();
         if (var4 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform1fARB(var4, var1);
            this.findAndCacheLocation();
         }
      }
   }

   @Override
   protected void init() {
      this.cachedValues = new float[]{-Float.MAX_VALUE};
   }

   public float get() {
      int var1 = this.getProgramId();
      return this.cachedValues[var1];
   }

   static {
      ей = 0.0F;
   }
}
