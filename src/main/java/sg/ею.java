package sg;

import java.io.DataInput;

public interface ею extends 衣弟 {
   String getTagName();

   default boolean isPrimitive() {
      return false;
   }

   static ею getEndNBT(int var0) {
      return new ъ西(var0);
   }

   String getName();

   衣弟 readNBT(DataInput var1, int var2, _5 var3);
}
