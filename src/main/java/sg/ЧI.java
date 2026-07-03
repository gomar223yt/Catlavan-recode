package sg;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ЧI extends Т6 implements Function {
   double minValue;
   double maxValue;

   @Override
   public double denormalizeValue(double var1) {
      return this.minValue * Math.pow(Math.E, Math.log(this.maxValue / this.minValue) * var1);
   }

   @Override
   public double normalizeValue(double var1) {
      return Math.log(var1 / this.minValue) / Math.log(this.maxValue / this.minValue);
   }

   public ЧI(String var1, double var2, double var4, float var6, Function var7, BiConsumer var8, BiFunction var9) {
      super(var1, var2, var4, var6, var7, var8, var9);
   }
}
