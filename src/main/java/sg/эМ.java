package sg;

import java.io.DataInput;

class эМ implements ею {
   public нх readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(96L);
      return нх.valueOf(var1.readFloat());
   }

   @Override
   public String getName() {
      return "FLOAT";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   @Override
   public String getTagName() {
      return "TAG_Float";
   }
}
