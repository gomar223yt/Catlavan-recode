package sg;

import java.io.DataInput;

class Чl implements ею {
   @Override
   public String getName() {
      return "BYTE";
   }

   @Override
   public String getTagName() {
      return "TAG_Byte";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   public фI readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(72L);
      return фI.valueOf(var1.readByte());
   }
}
