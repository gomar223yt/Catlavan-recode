package sg;

import java.io.DataInput;

class Жо implements ею {
   public 7н readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(192L);
      int var4 = var1.readInt();
      var3.read(64L * (long)var4);
      long[] var5 = new long[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = var1.readLong();
      }

      return new 7н(var5);
   }

   @Override
   public String getTagName() {
      return "TAG_Long_Array";
   }

   @Override
   public String getName() {
      return "LONG[]";
   }
}
