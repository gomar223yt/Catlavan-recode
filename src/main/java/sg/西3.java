package sg;

import java.util.function.Supplier;

public class 西3 extends Фч implements Supplier {
   double minimumValue;
   double maximumValue;

   public 西3(String var1, double var2, double var4, double var6) {
      super(var1, var2);
      this.minimumValue = var4;
      this.maximumValue = var6;
      if (var4 > var6) {
         throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
      } else if (var2 < var4) {
         throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
      } else if (var2 > var6) {
         throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
      }
   }

   @Override
   public double clampValue(double var1) {
      return УХ.clamp(var1, this.minimumValue, this.maximumValue);
   }
}
