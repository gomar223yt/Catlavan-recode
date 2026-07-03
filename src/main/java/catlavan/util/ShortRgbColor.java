package catlavan.util;

import java.util.function.BiConsumer;

public class ShortRgbColor implements BiConsumer {
   short green;
   short red;
   short blue;

   public short getGreen() {
      return this.green;
   }

   public ShortRgbColor(short var1, short var2, short var3) {
      this.red = var1;
      this.green = var2;
      this.blue = var3;
   }

   public short getRed() {
      return this.red;
   }

   public short method6089() {
      return this.blue;
   }
}
