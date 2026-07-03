package catlavan.config;

import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import java.util.function.Supplier;
import sg.ъI;

public class ColorSetting extends AbstractModuleSetting implements McContextHolder {
   Supplier hueSupplier;
   boolean rainbowEnabled;
   float hue;
   float saturation;
   float brightness;
   int rgbColor;
   boolean chromaEnabled;

   public ColorSetting setHueSupplier(Supplier var1) {
      this.hueSupplier = var1;
      return this;
   }

   public void setRainbowEnabled(boolean var1) {
      this.rainbowEnabled = var1;
   }

   public void setHue(float var1) {
      this.hue = this.clamp(var1);
      this.updateRgbFromHsb();
   }

   private void updateRgbFromHsb() {
      this.rgbColor = Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
      this.rgbColor = ColorUtil.setAlpha(this.rgbColor, 255);
      ColorUtil.setDefaultColor(this.rgbColor);
   }

   public void setChromaEnabled(boolean var1) {
      this.chromaEnabled = var1;
   }

   private float clamp(float var1) {
      return Math.max(0.0F, Math.min(1.0F, var1));
   }

   public float getSaturation() {
      return this.saturation;
   }

   public float getHue() {
      return this.hue;
   }

   public int getRgbColor() {
      return this.rgbColor;
   }

   public float getBrightness() {
      return this.brightness;
   }

   public void setRgbColor(int var1) {
      this.rgbColor = ColorUtil.setAlpha(var1, 255);
      float[] var2 = Color.RGBtoHSB(ColorUtil.getRedChannel(this.rgbColor), ColorUtil.getGreenChannel(this.rgbColor), ColorUtil.getBlueRaw(this.rgbColor), null);
      this.hue = var2[0];
      this.saturation = var2[1];
      this.brightness = var2[2];
      ColorUtil.setDefaultColor(this.rgbColor);
   }

   public boolean isChromaEnabled() {
      return this.chromaEnabled;
   }

   public void setSaturationAndBrightness(float var1, float var2) {
      this.saturation = this.clamp(var1);
      this.brightness = this.clamp(var2);
      this.updateRgbFromHsb();
   }

   public boolean isRainbowEnabled() {
      return this.rainbowEnabled;
   }

   public ColorSetting(String var1, String var2, int var3) {
      super(var1, var2);
      this.setRgbColor(var3);
   }

   @Override
   public ъI getType() {
      return ъI.COLOR_SETTING;
   }
}
