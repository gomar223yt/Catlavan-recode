package sg;

import java.util.function.Function;

public final class ъO implements Function {
   float x;
   float y;
   float z;
   float w;
   ъO ONE;

   @Override
   public int hashCode() {
      int var1 = Float.floatToIntBits(this.x);
      var1 = 31 * var1 + Float.floatToIntBits(this.y);
      var1 = 31 * var1 + Float.floatToIntBits(this.z);
      return 31 * var1 + Float.floatToIntBits(this.w);
   }

   private static float cos(float var0) {
      return (float)Math.cos((double)var0);
   }

   public ъO copy() {
      return new ъO(this);
   }

   public void set(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.w = var4;
   }

   public ъO(0с var1, float var2, boolean var3) {
      if (var3) {
         var2 *= (float) (Math.PI / 180.0);
      }

      float var4 = sin(var2 / 2.0F);
      this.x = var1.getX() * var4;
      this.y = var1.getY() * var4;
      this.z = var1.getZ() * var4;
      this.w = cos(var2 / 2.0F);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Quaternion[").append(this.getW()).append(" + ");
      var1.append(this.getX()).append("i + ");
      var1.append(this.getY()).append("j + ");
      var1.append(this.getZ()).append("k]");
      return var1.toString();
   }

   public static void _З/* $VF was: 3З*/() {
      ONE = new ъO(0.0F, 0.0F, 0.0F, 1.0F);
   }

   public float getW() {
      return this.w;
   }

   public ъO(float var1, float var2, float var3, boolean var4) {
      if (var4) {
         var1 *= (float) (Math.PI / 180.0);
         var2 *= (float) (Math.PI / 180.0);
         var3 *= (float) (Math.PI / 180.0);
      }

      float var5 = sin(0.5F * var1);
      float var6 = cos(0.5F * var1);
      float var7 = sin(0.5F * var2);
      float var8 = cos(0.5F * var2);
      float var9 = sin(0.5F * var3);
      float var10 = cos(0.5F * var3);
      this.x = var5 * var8 * var10 + var6 * var7 * var9;
      this.y = var6 * var7 * var10 - var5 * var8 * var9;
      this.z = var5 * var7 * var10 + var6 * var8 * var9;
      this.w = var6 * var8 * var10 - var5 * var7 * var9;
   }

   public ъO(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.w = var4;
   }

   public float getX() {
      return this.x;
   }

   public void conjugate() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
   }

   public float getZ() {
      return this.z;
   }

   public ъO(ъO var1) {
      this.x = var1.x;
      this.y = var1.y;
      this.z = var1.z;
      this.w = var1.w;
   }

   public float getY() {
      return this.y;
   }

   public void normalize() {
      float var1 = this.getX() * this.getX() + this.getY() * this.getY() + this.getZ() * this.getZ() + this.getW() * this.getW();
      if (var1 > 1.0E-6F) {
         float var2 = УХ.fastInvSqrt(var1);
         this.x *= var2;
         this.y *= var2;
         this.z *= var2;
         this.w *= var2;
      } else {
         this.x = 0.0F;
         this.y = 0.0F;
         this.z = 0.0F;
         this.w = 0.0F;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ъO var2 = (ъO)var1;
         if (Float.compare(var2.x, this.x) != 0) {
            return false;
         } else if (Float.compare(var2.y, this.y) != 0) {
            return false;
         } else {
            return Float.compare(var2.z, this.z) != 0 ? false : Float.compare(var2.w, this.w) == 0;
         }
      } else {
         return false;
      }
   }

   public void multiply(ъO var1) {
      float var2 = this.getX();
      float var3 = this.getY();
      float var4 = this.getZ();
      float var5 = this.getW();
      float var6 = var1.getX();
      float var7 = var1.getY();
      float var8 = var1.getZ();
      float var9 = var1.getW();
      this.x = var5 * var6 + var2 * var9 + var3 * var8 - var4 * var7;
      this.y = var5 * var7 - var2 * var8 + var3 * var9 + var4 * var6;
      this.z = var5 * var8 + var2 * var7 - var3 * var6 + var4 * var9;
      this.w = var5 * var9 - var2 * var6 - var3 * var7 - var4 * var8;
   }

   private static float sin(float var0) {
      return (float)Math.sin((double)var0);
   }

   public void multiply(float var1) {
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      this.w *= var1;
   }
}
