package sg;

import catlavan.lib.optifine.Config;
import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Т6 extends Оь implements Function {
   Function getter;
   double minValue;
   double maxValue;
   float stepSize;
   BiConsumer setter;
   BiFunction getDisplayStringFunc;
   double[] stepValues;

   public double get(щ6 var1) {
      return (Double)this.getter.apply(var1);
   }

   public Т6(String var1, double var2, double var4, float var6, Function var7, BiConsumer var8, BiFunction var9) {
      super(var1);
      this.minValue = var2;
      this.maxValue = var4;
      this.stepSize = var6;
      this.getter = var7;
      this.setter = var8;
      this.getDisplayStringFunc = var9;
   }

   public щЖ func_238334_c_(щ6 var1) {
      return (щЖ)this.getDisplayStringFunc.apply(var1, this);
   }

   private double snapToStepClamp(double var1) {
      if (this.stepSize > 0.0F) {
         var1 = (double)(this.stepSize * (float)Math.round(var1 / (double)this.stepSize));
      }

      if (this.stepValues != null) {
         for (int var3 = 0; var3 < this.stepValues.length; var3++) {
            double var4 = var3 <= 0 ? -Double.MAX_VALUE : (this.stepValues[var3 - 1] + this.stepValues[var3]) / 2.0;
            double var6 = var3 >= this.stepValues.length - 1 ? Double.MAX_VALUE : (this.stepValues[var3] + this.stepValues[var3 + 1]) / 2.0;
            if (Config.isInRangeDouble(var1, var4, var6)) {
               var1 = this.stepValues[var3];
               break;
            }
         }
      }

      return УХ.clamp(var1, this.minValue, this.maxValue);
   }

   public double getMaxValue() {
      return this.maxValue;
   }

   public double denormalizeValue(double var1) {
      return this.snapToStepClamp(УХ.lerp(УХ.clamp(var1, 0.0, 1.0), this.minValue, this.maxValue));
   }

   public double getMinValue() {
      return this.minValue;
   }

   public void set(щ6 var1, double var2) {
      this.setter.accept(var1, var2);
   }

   @Override
   public ГК createWidget(щ6 var1, int var2, int var3, int var4) {
      return new 衣ш(var1, var2, var3, var4, 20, this);
   }

   public void setMaxValue(float var1) {
      this.maxValue = (double)var1;
   }

   public double normalizeValue(double var1) {
      return УХ.clamp((this.snapToStepClamp(var1) - this.minValue) / (this.maxValue - this.minValue), 0.0, 1.0);
   }

   public Т6(String var1, double var2, double var4, double[] var6, Function var7, BiConsumer var8, BiFunction var9) {
      super(var1);
      this.minValue = var2;
      this.maxValue = var4;
      this.stepSize = 0.0F;
      this.getter = var7;
      this.setter = var8;
      this.getDisplayStringFunc = var9;
      this.stepValues = var6;
      if (var6 != null) {
         var6 = (double[])var6.clone();
         Arrays.sort(var6);
      }
   }
}
