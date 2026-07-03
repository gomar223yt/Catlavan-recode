package catlavan.util;

import catlavan.event.Event;
import java.util.function.Function;

public class SmoothValueAnimation extends Event implements Function {
   double field_D;
   boolean active;
   float startValue;
   double startValueD;
   float currentValue;
   double field_D2;
   Runnable completionCallback;

   public void setValueD0(double var1) {
      this.field_D = var1;
   }

   public void method7382(boolean var1) {
      this.active = var1;
   }

   public void setStartValue(float var1) {
      this.startValue = var1;
   }

   public void setTargetD(double var1) {
      this.startValueD = var1;
   }

   public float getCurrentValue() {
      return this.currentValue;
   }

   public boolean isActive() {
      return this.active;
   }

   public SmoothValueAnimation(float var1, float var2, double var3, double var5, double var7, boolean var9) {
      this.currentValue = var1;
      this.startValue = var2;
      this.field_D = var3;
      this.startValueD = var5;
      this.field_D2 = var7;
      this.active = var9;
   }

   public double getValueD1() {
      return this.field_D2;
   }

   public void setCurrentValue(float var1) {
      this.currentValue = var1;
   }

   public double method7164() {
      return this.startValueD;
   }

   public void setValueD1(double var1) {
      this.field_D2 = var1;
   }

   public float getStartValue() {
      return this.startValue;
   }

   public void setCompletionCallback(Runnable var1) {
      this.completionCallback = var1;
   }

   public double getValueD0() {
      return this.field_D;
   }
}
