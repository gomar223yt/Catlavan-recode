package sg;

import java.lang.constant.Constable;

public class оР implements Constable, Comparable {
   float width;
   float height;
   boolean fixed;

   public эл func_242286_a(Ды var1) {
      return this.func_242285_a(var1.x, var1.y, var1.z);
   }

   public оР scale(float var1) {
      return this.scale(var1, var1);
   }

   public static оР fixed(float var0, float var1) {
      return new оР(var0, var1, true);
   }

   @Override
   public String toString() {
      return "EntityDimensions w=" + this.width + ", h=" + this.height + ", fixed=" + this.fixed;
   }

   public эл func_242285_a(double var1, double var3, double var5) {
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      return new эл(var1 - (double)var7, var3, var5 - (double)var7, var1 + (double)var7, var3 + (double)var8, var5 + (double)var7);
   }

   public static оР flexible(float var0, float var1) {
      return new оР(var0, var1, false);
   }

   public оР scale(float var1, float var2) {
      return this.fixed || var1 == 1.0F && var2 == 1.0F ? this : flexible(this.width * var1, this.height * var2);
   }

   public оР(float var1, float var2, boolean var3) {
      this.width = var1;
      this.height = var2;
      this.fixed = var3;
   }
}
