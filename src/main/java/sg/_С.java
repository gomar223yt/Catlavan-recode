package sg;

import java.util.Random;

public class _С implements ь5 {
   float min;
   float max;
   до UNIFORM;

   public float generateFloat(Random var1) {
      return УХ.nextFloat(var1, this.min, this.max);
   }

   @Override
   public int generateInt(Random var1) {
      return УХ.nextInt(var1, УХ.floor(this.min), УХ.floor(this.max));
   }

   public _С(float var1, float var2) {
      this.min = var1;
      this.max = var2;
   }

   public float getMax() {
      return this.max;
   }

   public float getMin() {
      return this.min;
   }

   public static _С of(float var0, float var1) {
      return new _С(var0, var1);
   }

   @Override
   public до getType() {
      return UNIFORM;
   }

   public _С(float var1) {
      this.min = var1;
      this.max = var1;
   }

   public boolean isInRange(int var1) {
      return (float)var1 <= this.max && (float)var1 >= this.min;
   }
}
