package catlavan.config;

import catlavan.event.Event;
import catlavan.util.McContextHolder;

public class FloatRangeSetting extends Event implements McContextHolder {
   float value;
   float maxValue;

   public FloatRangeSetting(float var1, float var2) {
      this.value = var1;
      this.maxValue = var2;
   }

   public void setValue(float var1) {
      this.value = var1;
   }

   public float getValue() {
      return this.value;
   }

   public float getMaxValue() {
      return this.maxValue;
   }

   public void setMaxValue(float var1) {
      this.maxValue = var1;
   }
}
