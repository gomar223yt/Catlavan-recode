package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformVec4f extends ShaderUniform {
   float[][] cachedValues;

   @Override
   protected void ensureCapacity(int var1) {
      if (var1 >= this.cachedValues.length) {
         float[][] var2 = this.cachedValues;
         float[][] var3 = new float[var1 + 10][];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.cachedValues = var3;
      }

      if (this.cachedValues[var1] == null) {
         this.cachedValues[var1] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   public float[] getCurrentValues() {
      int var1 = this.getProgramId();
      return this.cachedValues[var1];
   }

   @Override
   protected void init() {
      this.cachedValues = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
   }

   public ShaderUniformVec4f(String var1) {
      super(var1);
      this.init();
   }

   public void set(float var1, float var2, float var3, float var4) {
      int var5 = this.getProgramId();
      float[] var6 = this.cachedValues[var5];
      if (var6[0] != var1 || var6[1] != var2 || var6[2] != var3 || var6[3] != var4) {
         var6[0] = var1;
         var6[1] = var2;
         var6[2] = var3;
         var6[3] = var4;
         int var7 = this.getLocation();
         if (var7 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform4fARB(var7, var1, var2, var3, var4);
            this.findAndCacheLocation();
         }
      }
   }

   static {
      еп = 0.0F;
   }
}
