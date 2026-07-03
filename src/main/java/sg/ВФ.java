package sg;

import java.util.function.Consumer;

public class ВФ extends 1Ъ implements Consumer {
   byte[] data;

   public ВФ(1Ъ var1, int var2) {
      super(128);
      System.arraycopy(var1.getData(), var2 * 128, this.data, 0, 128);
   }

   @Override
   public byte[] getData() {
      byte[] var1 = new byte[2048];

      for (int var2 = 0; var2 < 16; var2++) {
         System.arraycopy(this.data, 0, var1, var2 * 128, 128);
      }

      return var1;
   }

   public ВФ() {
      super(128);
   }

   @Override
   protected int getCoordinateIndex(int var1, int var2, int var3) {
      return var3 << 4 | var1;
   }
}
