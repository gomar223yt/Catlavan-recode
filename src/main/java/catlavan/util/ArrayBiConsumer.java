package catlavan.util;

import java.util.function.BiConsumer;

public class ArrayBiConsumer implements BiConsumer {
   ShortRgbColor[] entries;

   public ArrayBiConsumer(ShortRgbColor[] var1) {
      this.entries = var1;
   }

   public void setEntries(ShortRgbColor[] var1) {
      this.entries = var1;
   }

   public ShortRgbColor[] getEntries() {
      return this.entries;
   }
}
