package catlavan.util;

import catlavan.event.Event;

public class MutableVec2f extends Event implements McContextHolder {
   public float getX() {
      return this.тк;
   }

   public float getY() {
      return this.тф;
   }

   public MutableVec2f(float var1, float var2) {
      this.тк = var1;
      this.тф = var2;
   }

   public void setX(float var1) {
      this.тк = var1;
   }

   public void setY(float var1) {
      this.тф = var1;
   }
}
