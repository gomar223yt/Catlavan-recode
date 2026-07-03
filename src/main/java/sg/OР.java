package sg;

import java.lang.constant.Constable;

enum OР implements Constable, Comparable {
   @Override
   public int getCoordinate(int var1, int var2, int var3, 弟l$ы var4) {
      return var4.getCoordinate(var1, var2, var3);
   }

   @Override
   public 弟l$ы rotate(弟l$ы var1) {
      return var1;
   }

   @Override
   public Цу reverse() {
      return this;
   }
}
