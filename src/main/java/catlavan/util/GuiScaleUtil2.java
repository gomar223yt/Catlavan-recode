package catlavan.util;

import sg.西ж;

public class GuiScaleUtil2 implements McContextHolder {
   static double DEFAULT_GUI_SCALE = 2.0;

   public static IntPair scalePoint(int var0, int var1, double var2) {
      double var4 = 西ж.getInstance().getMainWindow().getGuiScaleFactor();
      if (var2 <= 0.0) {
         var2 = var4;
      }

      return new IntPair((int)((double)var0 * var4 / var2), (int)((double)var1 * var4 / var2));
   }

   public static IntPair scalePointDefault(int var0, int var1) {
      return scalePoint(var0, var1, DEFAULT_GUI_SCALE);
   }
}
