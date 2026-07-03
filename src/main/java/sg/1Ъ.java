package sg;

public class 1Ъ implements жА, Бй {
   byte[] data;

   public _Ъ/* $VF was: 1Ъ*/(byte[] var1) {
      this.data = var1;
      if (var1.length != 2048) {
         throw (IllegalArgumentException)诶У.pauseDevMode(new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + var1.length));
      }
   }

   public _Ъ/* $VF was: 1Ъ*/() {
   }

   public int get(int var1, int var2, int var3) {
      return this.getFromIndex(this.getCoordinateIndex(var1, var2, var3));
   }

   public 1Ъ copy() {
      return this.data == null ? new 1Ъ() : new 1Ъ((byte[])this.data.clone());
   }

   public byte[] getData() {
      if (this.data == null) {
         this.data = new byte[2048];
      }

      return this.data;
   }

   private int getNibbleIndex(int var1) {
      return var1 >> 1;
   }

   private boolean isLowerNibble(int var1) {
      return (var1 & 1) == 0;
   }

   protected _Ъ/* $VF was: 1Ъ*/(int var1) {
      this.data = new byte[var1];
   }

   private int getFromIndex(int var1) {
      if (this.data == null) {
         return 0;
      } else {
         int var2 = this.getNibbleIndex(var1);
         return this.isLowerNibble(var1) ? this.data[var2] & 15 : this.data[var2] >> 4 & 15;
      }
   }

   public boolean isEmpty() {
      return this.data == null;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < 4096; var2++) {
         var1.append(Integer.toHexString(this.getFromIndex(var2)));
         if ((var2 & 15) == 15) {
            var1.append("\n");
         }

         if ((var2 & 0xFF) == 255) {
            var1.append("\n");
         }
      }

      return var1.toString();
   }

   public void set(int var1, int var2, int var3, int var4) {
      this.setIndex(this.getCoordinateIndex(var1, var2, var3), var4);
   }

   protected int getCoordinateIndex(int var1, int var2, int var3) {
      return var2 << 8 | var3 << 4 | var1;
   }

   private void setIndex(int var1, int var2) {
      if (this.data == null) {
         this.data = new byte[2048];
      }

      int var3 = this.getNibbleIndex(var1);
      if (this.isLowerNibble(var1)) {
         this.data[var3] = (byte)(this.data[var3] & 240 | var2 & 15);
      } else {
         this.data[var3] = (byte)(this.data[var3] & 15 | (var2 & 15) << 4);
      }
   }
}
