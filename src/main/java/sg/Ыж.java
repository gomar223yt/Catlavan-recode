package sg;

import java.io.DataInput;

class Ыж implements ею {
   @Override
   public String getName() {
      return "STRING";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   @Override
   public String getTagName() {
      return "TAG_String";
   }

   public яф readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(288L);
      String var4 = var1.readUTF();
      var3.read((long)(16 * var4.length()));
      return яф.valueOf(var4);
   }
}
