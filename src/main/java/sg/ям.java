package sg;

import java.io.DataInput;

class ям implements ею {
   @Override
   public String getTagName() {
      return "TAG_Byte_Array";
   }

   @Override
   public String getName() {
      return "BYTE[]";
   }

   public ИЦ readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(192L);
      int var4 = var1.readInt();
      var3.read(8L * (long)var4);
      byte[] var5 = new byte[var4];
      var1.readFully(var5);
      return new ИЦ(var5);
   }
}
