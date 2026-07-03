package sg;

import java.io.DataInput;

class ы4 implements ею {
   public Эж readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(80L);
      return Эж.valueOf(var1.readShort());
   }

   @Override
   public String getName() {
      return "SHORT";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }

   @Override
   public String getTagName() {
      return "TAG_Short";
   }
}
