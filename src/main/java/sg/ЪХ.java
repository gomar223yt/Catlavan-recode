package sg;

import java.lang.constant.Constable;

public interface ЪХ extends Constable, Comparable, аы, ът, рт {
   int apply(弟Ы var1, int var2);

   @Override
   default int apply(мп var1, 9ч var2, int var3, int var4) {
      return this.apply(var1, var2.getValue(this.getOffsetX(var3), this.getOffsetZ(var4)));
   }
}
