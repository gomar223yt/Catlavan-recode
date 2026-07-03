package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class IntUniformShaderArg extends ShaderUniform {
   int[] cachedValues;

   @Override
   protected void init() {
      this.cachedValues = new int[]{Integer.MIN_VALUE};
   }

   @Override
   protected void ensureCapacity(int var1) {
      if (var1 >= this.cachedValues.length) {
         int[] var2 = this.cachedValues;
         int[] var3 = new int[var1 + 10];
         System.arraycopy(var2, 0, var3, 0, var2.length);

         for (int var4 = var2.length; var4 < var3.length; var4++) {
            var3[var4] = Integer.MIN_VALUE;
         }

         this.cachedValues = var3;
      }
   }

   public void setInt(int var1) {
      int var2 = this.getProgramId();
      int var3 = this.cachedValues[var2];
      if (var1 != var3) {
         this.cachedValues[var2] = var1;
         int var4 = this.getLocation();
         if (var4 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform1iARB(var4, var1);
            this.findAndCacheLocation();
         }
      }
   }

   public int getInt() {
      int var1 = this.getProgramId();
      return this.cachedValues[var1];
   }

   public IntUniformShaderArg(String var1) {
      super(var1);
      this.init();
   }

   static {
      衣Ы = 0;
   }
}
