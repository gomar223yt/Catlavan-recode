package catlavan.util;

import com.google.gson.JsonDeserializer;
import sg.ТЙ;
import sg.ъЬ;

public class BackOutEasing extends ТЙ implements JsonDeserializer {
   float overshoot;
   int duration;
   static double CUBIC_POWER = 3.0;
   static double SQUARE_POWER = 2.0;

   public BackOutEasing(int var1, double var2, float var4) {
      super(var1, var2);
      this.overshoot = var4;
   }

   public BackOutEasing(int var1, double var2, float var4, ъЬ var5) {
      super(var1, var2, var5);
      this.overshoot = var4;
   }

   protected boolean isOut() {
      return true;
   }

   protected double method9166(double var1) {
      double var3 = var1 / (double)this.duration;
      float var5 = this.overshoot + 1.0F;
      return Math.max(0.0, 1.0 + (double)var5 * Math.pow(var3 - 1.0, CUBIC_POWER) + (double)this.overshoot * Math.pow(var3 - 1.0, SQUARE_POWER));
   }
}
