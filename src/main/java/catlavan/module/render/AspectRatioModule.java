package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class AspectRatioModule extends Module implements McContextHolder {
   FloatSliderSetting ratioSlider;
   ModeSetting modeOption;
   String mode43;
   static String mode169 = "16:9";
   String mode1610;
   String modeCustom;
   float ratio43;
   float currentRatio;
   static float ratio169 = 1.7777778F;
   float ratio1610;
   static String modeLabel = "Кастомный";
   static String modeNameLabel = "Режим";
   static String modeCustomLabel = "Кастомный";
   static String mode43Label = "4:3";
   static String sliderLabel;
   static String widthLabel;
   static String defaultRatioMode;
   static String widthSliderName = "Ширина";
   static float sliderMin = 0.6F;
   static float sliderMax = 2.5F;
   static float sliderStep = 0.1F;
   static String sliderDefault = "???";

   private void updateRatioFromMode() {
      this.ratioSlider.withSupplier(() -> this.modeOption.getValue().equals(modeLabel));
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is3D()) {
            String var3 = this.modeOption.getValue();
            switch (var3) {
               case mode43:
                  this.currentRatio = ratio43;
                  break;
               case mode169:
                  this.currentRatio = ratio169;
                  break;
               case mode1610:
                  this.currentRatio = ratio1610;
                  break;
               case modeCustom:
                  this.currentRatio = this.ratioSlider.get().floatValue();
            }
         }
      }
   }

   public float getCurrentRatio() {
      return this.currentRatio;
   }

   @Override
   public void onEnable() {
      this.updateRatioFromMode();
   }

   @Override
   public void onDisable() {
      this.updateRatioFromMode();
   }

   public AspectRatioModule() {
      this.modeOption = new ModeSetting(modeNameLabel, modeCustomLabel, mode43Label, sliderLabel, widthLabel, defaultRatioMode);
      this.ratioSlider = new FloatSliderSetting(widthSliderName, 1.0F, sliderMin, sliderMax, sliderStep, sliderDefault);
      this.currentRatio = 0.0F;
      this.addSettings(new AbstractModuleSetting[]{this.modeOption, this.ratioSlider});
   }
}
