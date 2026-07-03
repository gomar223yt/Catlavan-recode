package catlavan.config;

import catlavan.event.Event;
import catlavan.util.McContextHolder;

public class DoubleRangeSetting extends Event implements McContextHolder {
   double value;
   double minValue;

   public double getValue() {
      return this.value;
   }

   public double method6601() {
      return this.minValue;
   }

   public void setValue(double var1) {
      this.value = var1;
   }

   public void method251(double var1) {
      this.minValue = var1;
   }

   public DoubleRangeSetting(double var1, double var3) {
      this.minValue = var1;
      this.value = var3;
   }
}
