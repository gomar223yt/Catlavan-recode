package sg;

import catlavan.util.McContextHolder;

public class 衣х implements McContextHolder {
   float x;
   float y;
   衣х ZERO;
   衣х ONE;
   衣х UNIT_X;
   衣х NEGATIVE_UNIT_X;
   衣х UNIT_Y;
   衣х NEGATIVE_UNIT_Y;
   衣х MAX;
   衣х MIN;

   public void set(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public static void Т弟() {
      ZERO = new 衣х(0.0F, 0.0F);
      ONE = new 衣х(1.0F, 1.0F);
      UNIT_X = new 衣х(1.0F, 0.0F);
      NEGATIVE_UNIT_X = new 衣х(-1.0F, 0.0F);
      UNIT_Y = new 衣х(0.0F, 1.0F);
      NEGATIVE_UNIT_Y = new 衣х(0.0F, -1.0F);
      MAX = new 衣х(Float.MAX_VALUE, Float.MAX_VALUE);
      MIN = new 衣х(Float.MIN_VALUE, Float.MIN_VALUE);
   }

   public boolean equals(衣х var1) {
      return this.x == var1.x && this.y == var1.y;
   }

   public 衣х(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }
}
