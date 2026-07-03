package sg;

import java.lang.constant.Constable;

public interface ри extends Constable, Comparable, аы, ЭТ, ът {
   @Override
   default int apply(мп var1, 9ч var2, int var3, int var4) {
      return this.apply(
         var1,
         var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4 + 0)),
         var2.getValue(this.getOffsetX(var3 + 2), this.getOffsetZ(var4 + 1)),
         var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4 + 2)),
         var2.getValue(this.getOffsetX(var3 + 0), this.getOffsetZ(var4 + 1)),
         var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4 + 1))
      );
   }

   int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6);
}
