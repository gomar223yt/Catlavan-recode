package sg;

import java.lang.constant.Constable;

enum Цм implements Constable, Comparable {
   static 弟l$ы[] AXES;
   static Цу BACKWARD;

   @Override
   public int getCoordinate(int var1, int var2, int var3, 弟l$ы var4) {
      return var4.getCoordinate(var3, var1, var2);
   }

   @Override
   public 弟l$ы rotate(弟l$ы var1) {
      return AXES[Math.floorMod(var1.ordinal() + 1, 3)];
   }

   @Override
   public Цу reverse() {
      return BACKWARD;
   }
}
