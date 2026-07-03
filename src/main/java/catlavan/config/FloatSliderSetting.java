package catlavan.config;

import java.util.function.Supplier;
import sg.УХ;
import sg.ъI;

public class FloatSliderSetting extends AbstractModuleSetting implements Supplier {
   float defaultValue;
   float minValue;
   float maxValue;
   float currentValue;
   boolean isExpanded;
   Supplier valueSupplier;

   public float getDefaultValue() {
      return this.defaultValue;
   }

   public float getMinValue() {
      return this.minValue;
   }

   public void setValue(float var1) {
      this.currentValue = УХ.clamp(var1, this.minValue, this.maxValue);
   }

   public FloatSliderSetting(String var1, float var2, float var3, float var4, float var5, String var6) {
      super(var1, var6);
      this.currentValue = var2;
      this.minValue = var3;
      this.maxValue = var4;
      this.defaultValue = var5;
   }

   public float getMaxValue() {
      return this.maxValue;
   }

   public void setExpanded(boolean var1) {
      this.isExpanded = var1;
   }

   public FloatSliderSetting(String var1, float var2, float var3, float var4, float var5) {
      super(var1, var1);
      this.currentValue = var2;
      this.minValue = var3;
      this.maxValue = var4;
      this.defaultValue = var5;
   }

   public FloatSliderSetting withSupplier(Supplier var1) {
      this.valueSupplier = var1;
      return this;
   }

   public boolean isExpanded() {
      return this.isExpanded;
   }

   public Number get() {
      return УХ.clamp(this.currentValue, this.minValue, this.maxValue);
   }

   @Override
   public ъI getType() {
      return ъI.SLIDER_SETTING;
   }
}
