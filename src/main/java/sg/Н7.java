package sg;

import java.io.DataInput;

class Н7 implements ею {
   @Override
   public String getTagName() {
      return "TAG_Long";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   public Ув readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(128L);
      return Ув.valueOf(var1.readLong());
   }

   @Override
   public String getName() {
      return "LONG";
   }
}
