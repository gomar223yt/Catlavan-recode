package catlavan.gui.clickgui;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class ArmPositionScreen extends Module implements McContextHolder {
   static String RIGHT_X_LABEL = "Правая рука X:";
   static float RIGHT_X_MIN = -2.0F;
   static float RIGHT_X_STEP = 0.1F;
   static String RIGHT_X_KEY = "RightX:";
   FloatSliderSetting rightXSlider = new FloatSliderSetting(RIGHT_X_LABEL, 0.0F, RIGHT_X_MIN, 2.0F, RIGHT_X_STEP, RIGHT_X_KEY);
   static String RIGHT_Y_LABEL = "Правая рука Y:";
   static float RIGHT_Y_MIN = -2.0F;
   static float RIGHT_Y_STEP = 0.1F;
   static String RIGHT_Y_KEY = "RightY:";
   FloatSliderSetting rightYSlider = new FloatSliderSetting(RIGHT_Y_LABEL, 0.0F, RIGHT_Y_MIN, 2.0F, RIGHT_Y_STEP, RIGHT_Y_KEY);
   static String RIGHT_Z_LABEL = "Правая рука Z:";
   static float RIGHT_Z_MIN = -2.0F;
   static float RIGHT_Z_STEP = 0.1F;
   static String RIGHT_Z_KEY = "RightZ:";
   FloatSliderSetting rightZSlider = new FloatSliderSetting(RIGHT_Z_LABEL, 0.0F, RIGHT_Z_MIN, 2.0F, RIGHT_Z_STEP, RIGHT_Z_KEY);
   static String LEFT_X_LABEL = "Левая рука X:";
   static float LEFT_X_MIN = -2.0F;
   static float LEFT_X_STEP = 0.1F;
   static String LEFT_X_KEY = "LeftX:";
   FloatSliderSetting leftXSlider = new FloatSliderSetting(LEFT_X_LABEL, 0.0F, LEFT_X_MIN, 2.0F, LEFT_X_STEP, LEFT_X_KEY);
   static String LEFT_Y_LABEL = "Левая рука Y:";
   static float LEFT_Y_MIN = -2.0F;
   static float LEFT_Y_STEP = 0.1F;
   static String LEFT_Y_KEY = "LeftY:";
   FloatSliderSetting leftYSlider = new FloatSliderSetting(LEFT_Y_LABEL, 0.0F, LEFT_Y_MIN, 2.0F, LEFT_Y_STEP, LEFT_Y_KEY);
   static String LEFT_Z_LABEL = "Левая рука Z:";
   static float LEFT_Z_MIN = -2.0F;
   static float LEFT_Z_STEP = 0.1F;
   static String LEFT_Z_KEY = "LeftZ:";
   FloatSliderSetting leftZSlider = new FloatSliderSetting(LEFT_Z_LABEL, 0.0F, LEFT_Z_MIN, 2.0F, LEFT_Z_STEP, LEFT_Z_KEY);

   public ArmPositionScreen() {
      this.addSettings(
         new AbstractModuleSetting[]{this.leftXSlider, this.leftYSlider, this.leftZSlider, this.rightXSlider, this.rightYSlider, this.rightZSlider}
      );
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
      }
   }
}
