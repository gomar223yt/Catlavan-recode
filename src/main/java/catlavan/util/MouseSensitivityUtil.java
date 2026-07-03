package catlavan.util;

import sg.西ж;

public class MouseSensitivityUtil implements McContextHolder {
   static double SENSITIVITY_MULTIPLIER = 0.15;
   static 西ж mc;
   static double SENSITIVITY_A = 0.6;
   static double SENSITIVITY_B = 0.2;
   static float SENSITIVITY_SCALE = 8.0F;

   public static float toSteps(float var0) {
      return (float)Math.round(var0 / getSensitivityStep());
   }

   public static float getSensitivityStep() {
      return (float)((double)getSensitivityRaw() * SENSITIVITY_MULTIPLIER);
   }

   public static float getSensitivityRaw() {
      float var0;
      return (var0 = (float)(mc.gameSettings.mouseSensitivity * SENSITIVITY_A + SENSITIVITY_B)) * var0 * var0 * SENSITIVITY_SCALE;
   }

   public static float fromSteps(float var0) {
      return toSteps(var0) * getSensitivityStep();
   }
}
