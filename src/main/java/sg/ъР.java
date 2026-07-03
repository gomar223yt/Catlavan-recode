package sg;

import java.util.function.Function;

public class ъР extends 4O implements Function {
   int age;
   int maxAge;
   float particleScale;

   @Override
   public int getBrightnessForRender(float var1) {
      float var2 = ((float)this.age + var1) / (float)this.maxAge;
      var2 = УХ.clamp(var2, 0.0F, 1.0F);
      int var3 = super.getBrightnessForRender(var1);
      int var4 = var3 & 0xFF;
      int var5 = var3 >> 16 & 0xFF;
      var4 += (int)(var2 * 15.0F * 16.0F);
      if (var4 > 240) {
         var4 = 240;
      }

      return var4 | var5 << 16;
   }

   @Override
   public void move(double var1, double var3, double var5) {
      this.setBoundingBox(this.getBoundingBox().offset(var1, var3, var5));
      this.resetPositionToBB();
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_OPAQUE;
   }

   @Override
   public float getScale(float var1) {
      float var2 = ((float)this.age + var1) / (float)this.maxAge;
      return this.particleScale * (1.0F - var2 * var2 * 0.5F);
   }

   private ъР(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
   }
}
