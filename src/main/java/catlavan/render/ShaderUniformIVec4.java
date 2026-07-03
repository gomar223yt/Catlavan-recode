package catlavan.render;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformIVec4 extends ShaderUniform {
   int[][] cachedValues;

   public void set(int var1, int var2, int var3, int var4) {
      int var5 = this.getProgramId();
      int[] var6 = this.cachedValues[var5];
      if (var6[0] != var1 || var6[1] != var2 || var6[2] != var3 || var6[3] != var4) {
         var6[0] = var1;
         var6[1] = var2;
         var6[2] = var3;
         var6[3] = var4;
         int var7 = this.getLocation();
         if (var7 >= 0) {
            clearProgram();
            ARBShaderObjects.glUniform4iARB(var7, var1, var2, var3, var4);
            this.findAndCacheLocation();
         }
      }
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
         this.cachedValues[var1] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      }
   }

   public int[] getCurrentValues() {
      int var1 = this.getProgramId();
      return this.cachedValues[var1];
   }

   public ShaderUniformIVec4(String var1) {
      super(var1);
      this.init();
   }

   @Override
   protected void init() {
      this.cachedValues = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}};
   }

   static {
      衣А = 0;
   }
}
