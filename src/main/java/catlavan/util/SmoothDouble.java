package catlavan.util;

import java.util.function.ToDoubleFunction;

class SmoothDouble implements ToDoubleFunction {
   long startTime;
   long duration;
   double fromValue;
   double toValue;

   double getCurrentValue() {
      double var1 = Math.min(1.0, (double)(System.currentTimeMillis() - this.startTime) / (double)this.duration);
      return this.fromValue + (this.toValue - this.fromValue) * var1;
   }

   void setTarget(double var1) {
      if (this.toValue != var1) {
         this.fromValue = this.getCurrentValue();
         this.toValue = var1;
         this.startTime = System.currentTimeMillis();
      }
   }

   SmoothDouble(long var1) {
      this.duration = var1;
      this.startTime = System.currentTimeMillis();
   }
}
