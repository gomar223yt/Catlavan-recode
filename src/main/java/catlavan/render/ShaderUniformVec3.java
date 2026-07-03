package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformVec3 extends ShaderUniform {
   float[][] values;

   public ShaderUniformVec3(String var1) {
      super(var1);
      this.init();
   }

   public void set(float var1, float var2, float var3) {
      int var4 = this.getProgramId();
      float[] var5 = this.values[var4];
      if (var5[0] != var1 || var5[1] != var2 || var5[2] != var3) {
         var5[0] = var1;
         var5[1] = var2;
         var5[2] = var3;
         int var6 = this.getLocation();
         if (var6 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform3fARB(var6, var1, var2, var3);
            this.findAndCacheLocation();
         }
      }
   }

   public float[] get() {
      int var1 = this.getProgramId();
      return this.values[var1];
   }

   @Override
   protected void init() {
      this.values = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
   }

   @Override
   protected void ensureCapacity(int var1) {
      if (var1 >= this.values.length) {
         float[][] var2 = this.values;
         float[][] var3 = new float[var1 + 10][];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.values = var3;
      }

      if (this.values[var1] == null) {
         this.values[var1] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   static {
      аЗ = 0.0F;
   }
}
