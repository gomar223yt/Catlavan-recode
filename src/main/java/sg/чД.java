package sg;

import java.io.DataInput;

class чД implements ею {
   @Override
   public boolean isPrimitive() {
      return true;
   }

   @Override
   public String getName() {
      return "END";
   }

   @Override
   public String getTagName() {
      return "TAG_End";
   }

   public жу readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(64L);
      return жу.INSTANCE;
   }
}
