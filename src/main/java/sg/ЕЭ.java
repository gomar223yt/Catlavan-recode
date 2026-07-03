package sg;

import java.io.DataInput;

class ЕЭ implements ею {
   @Override
   public String getTagName() {
      return "TAG_Double";
   }

   public РШ readNBT(DataInput var1, int var2, _5 var3) {
      var3.read(128L);
      return РШ.valueOf(var1.readDouble());
   }

   @Override
   public String getName() {
      return "DOUBLE";
   }

   @Override
   public boolean isPrimitive() {
      return true;
   }
}
