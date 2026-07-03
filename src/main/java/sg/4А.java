package sg;

import java.util.Comparator;

public class 4А implements Comparator {
   public int э(кК var1, кК var2) {
      if (var1.getWidth() != var2.getWidth()) {
         return var1.getWidth() - var2.getWidth();
      } else if (var1.getHeight() != var2.getHeight()) {
         return var1.getHeight() - var2.getHeight();
      } else if (var1.getRefreshRate() != var2.getRefreshRate()) {
         return var1.getRefreshRate() - var2.getRefreshRate();
      } else {
         int var3 = var1.getRedBits() + var1.getGreenBits() + var1.getBlueBits();
         int var4 = var2.getRedBits() + var2.getGreenBits() + var2.getBlueBits();
         return var3 != var4 ? var3 - var4 : 0;
      }
   }
}
