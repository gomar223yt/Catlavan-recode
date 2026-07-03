package catlavan.render;

import java.nio.FloatBuffer;
import org.lwjgl.opengl.ARBShaderObjects;

public class UniformMatrix4fv extends ShaderUniform {
   boolean transpose;
   FloatBuffer matrixBuffer;

   @Override
   protected void ensureCapacity(int var1) {
   }

   public void set(boolean var1, FloatBuffer var2) {
      this.transpose = var1;
      this.matrixBuffer = var2;
      int var3 = this.getLocation();
      if (var3 >= 0) {
         clearProgram();
         ARBShaderObjects.glUniformMatrix4fvARB(var3, var1, var2);
         this.findAndCacheLocation();
      }
   }

   public float get(int var1, int var2) {
      if (this.matrixBuffer == null) {
         return 0.0F;
      } else {
         int var3 = this.transpose ? var2 * 4 + var1 : var1 * 4 + var2;
         return this.matrixBuffer.get(var3);
      }
   }

   @Override
   protected void init() {
      this.matrixBuffer = null;
   }

   public UniformMatrix4fv(String var1) {
      super(var1);
   }
}
