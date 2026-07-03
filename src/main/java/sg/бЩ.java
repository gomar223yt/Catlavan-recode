package sg;

import java.lang.constant.Constable;

public interface бЩ extends Constable, Comparable, аы, ът, ЭТ {
   int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6);

   @Override
   default int apply(мп var1, 9ч var2, int var3, int var4) {
      return this.apply(
         var1,
         var2.getValue(this.getOffsetX(var3 + 0), this.getOffsetZ(var4 + 2)),
         var2.getValue(this.getOffsetX(var3 + 2), this.getOffsetZ(var4 + 2)),
         var2.getValue(this.getOffsetX(var3 + 2), this.getOffsetZ(var4 + 0)),
         var2.getValue(this.getOffsetX(var3 + 0), this.getOffsetZ(var4 + 0)),
         var2.getValue(this.getOffsetX(var3 + 1), this.getOffsetZ(var4 + 1))
      );
   }
}
