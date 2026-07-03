package sg;

import java.io.DataInput;

class 西7 implements ею {
   @Override
   public String getName() {
      return "INT";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   @Override
   public String getTagName() {
      return "TAG_Int";
   }

   public Йй readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(96L);
      return Йй.valueOf(var1.readInt());
   }
}
