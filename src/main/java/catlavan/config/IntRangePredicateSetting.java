package catlavan.config;

import catlavan.event.Event;
import java.util.function.Predicate;

public class IntRangePredicateSetting extends Event implements Predicate {
   boolean inverted;
   int maxValue;
   int minValue;

   public boolean isInverted() {
      return this.inverted;
   }

   public int getMaxValue() {
      return this.maxValue;
   }

   public IntRangePredicateSetting(int var1, int var2, boolean var3) {
      this.minValue = var1;
      this.maxValue = var2;
      this.inverted = var3;
   }

   public int getMinValue() {
      return this.minValue;
   }
}
