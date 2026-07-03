package sg;

import java.io.DataInput;

class АА implements ею {
   @Override
   public String getName() {
      return "INT[]";
   }

   @Override
   public String getTagName() {
      return "TAG_Int_Array";
   }

   public йь readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(192L);
      int var4 = var1.readInt();
      var3.read(32L * (long)var4);
      int[] var5 = new int[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = var1.readInt();
      }

      return new йь(var5);
   }
}
