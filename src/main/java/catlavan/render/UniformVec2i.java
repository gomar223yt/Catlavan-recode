package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class UniformVec2i extends ShaderUniform {
   int[][] cachedValues;

   public int[] method9222() {
      int var1 = this.getProgramId();
      return this.cachedValues[var1];
   }

   @Override
   protected void init() {
      this.cachedValues = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE}};
   }

   @Override
   protected void ensureCapacity(int var1) {
      if (var1 >= this.cachedValues.length) {
         int[][] var2 = this.cachedValues;
         int[][] var3 = new int[var1 + 10][];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.cachedValues = var3;
      }

      if (this.cachedValues[var1] == null) {
         this.cachedValues[var1] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
      }
   }

   public void set(int var1, int var2) {
      int var3 = this.getProgramId();
      int[] var4 = this.cachedValues[var3];
      if (var4[0] != var1 || var4[1] != var2) {
         var4[0] = var1;
         var4[1] = var2;
         int var5 = this.getLocation();
         if (var5 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform2iARB(var5, var1, var2);
            this.findAndCacheLocation();
         }
      }
   }

   public UniformVec2i(String var1) {
      super(var1);
      this.init();
   }

   static {
      ыЫ = 0;
   }
}
