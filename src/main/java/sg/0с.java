package sg;

import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import java.util.function.Function;

public final class 0с implements Function {
   float z;
   float x;
   float y;
   0с XN;
   0с XP;
   0с YN;
   0с YP;
   0с ZN;
   0с ZP;

   public float getZ() {
      return this.z;
   }

   public void add(0с var1) {
      this.x = this.x + var1.x;
      this.y = this.y + var1.y;
      this.z = this.z + var1.z;
   }

   public void sub(0с var1) {
      this.x = this.x - var1.x;
      this.y = this.y - var1.y;
      this.z = this.z - var1.z;
   }

   public void mul(float var1) {
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
   }

   @Override
   public int hashCode() {
      int var1 = Float.floatToIntBits(this.x);
      var1 = 31 * var1 + Float.floatToIntBits(this.y);
      return 31 * var1 + Float.floatToIntBits(this.z);
   }

   public void lerp(0с var1, float var2) {
      float var3 = 1.0F - var2;
      this.x = this.x * var3 + var1.x * var2;
      this.y = this.y * var3 + var1.y * var2;
      this.z = this.z * var3 + var1.z * var2;
   }

   public float y() {
      return this.y;
   }

   public float getY() {
      return this.y;
   }

   public _с/* $VF was: 0с*/(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public _с/* $VF was: 0с*/(Ды var1) {
      this((float)var1.x, (float)var1.y, (float)var1.z);
   }

   public ъO rotationDegrees(float var1) {
      return new ъO(this, var1, true);
   }

   public ъO rotation(float var1) {
      return new ъO(this, var1, false);
   }

   public float getX() {
      return this.x;
   }

   public void mul(float var1, float var2, float var3) {
      this.x *= var1;
      this.y *= var2;
      this.z *= var3;
   }

   public float dot(0с var1) {
      return this.x * var1.x + this.y * var1.y + this.z * var1.z;
   }

   public 0с copy() {
      return new 0с(this.x, this.y, this.z);
   }

   public void add(float var1, float var2, float var3) {
      this.x += var1;
      this.y += var2;
      this.z += var3;
   }

   @Override
   public String toString() {
      return "[" + this.x + ", " + this.y + ", " + this.z + "]";
   }

   public _с/* $VF was: 0с*/() {
   }

   public float x() {
      return this.x;
   }

   public void setY(float var1) {
      this.y = this.y;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         0с var2 = (0с)var1;
         if (Float.compare(var2.x, this.x) != 0) {
            return false;
         } else {
            return Float.compare(var2.y, this.y) != 0 ? false : Float.compare(var2.z, this.z) == 0;
         }
      } else {
         return false;
      }
   }

   public void cross(0с var1) {
      float var2 = this.x;
      float var3 = this.y;
      float var4 = this.z;
      float var5 = var1.getX();
      float var6 = var1.getY();
      float var7 = var1.getZ();
      this.x = var3 * var7 - var4 * var6;
      this.y = var4 * var5 - var2 * var7;
      this.z = var2 * var6 - var3 * var5;
   }

   public void set(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public boolean normalize() {
      float var1 = this.x * this.x + this.y * this.y + this.z * this.z;
      if ((double)var1 < 1.0E-5) {
         return false;
      } else {
         float var2 = УХ.fastInvSqrt(var1);
         this.x *= var2;
         this.y *= var2;
         this.z *= var2;
         return true;
      }
   }

   public static void ЕДз() {
      XN = new 0с(-1.0F, 0.0F, 0.0F);
      XP = new 0с(1.0F, 0.0F, 0.0F);
      YN = new 0с(0.0F, -1.0F, 0.0F);
      YP = new 0с(0.0F, 1.0F, 0.0F);
      ZN = new 0с(0.0F, 0.0F, -1.0F);
      ZP = new 0с(0.0F, 0.0F, 1.0F);
   }

   public void clamp(float var1, float var2) {
      this.x = УХ.clamp(this.x, var1, var2);
      this.y = УХ.clamp(this.y, var1, var2);
      this.z = УХ.clamp(this.z, var1, var2);
   }

   public void apply(Float2FloatFunction var1) {
      this.x = var1.get(this.x);
      this.y = var1.get(this.y);
      this.z = var1.get(this.z);
   }

   public void transform(2Ф var1) {
      float var2 = this.x;
      float var3 = this.y;
      float var4 = this.z;
      this.x = var1.m00 * var2 + var1.m01 * var3 + var1.m02 * var4;
      this.y = var1.m10 * var2 + var1.m11 * var3 + var1.m12 * var4;
      this.z = var1.m20 * var2 + var1.m21 * var3 + var1.m22 * var4;
   }

   public float z() {
      return this.z;
   }

   public void transform(ъO var1) {
      ъO var2 = new ъO(var1);
      var2.multiply(new ъO(this.getX(), this.getY(), this.getZ(), 0.0F));
      ъO var3 = new ъO(var1);
      var3.conjugate();
      var2.multiply(var3);
      this.set(var2.getX(), var2.getY(), var2.getZ());
   }
}
