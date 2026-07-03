package catlavan.util;

public class ColorTheme {
   int[] colors;
   String name;

   public int getInterpolatedColor(int var1) {
      return ColorUtil.rainbowColor(5, var1, this.colors);
   }

   public ColorTheme(String var1, int... var2) {
      this.name = var1;
      this.colors = var2;
   }
}
