package sg;

import java.lang.constant.Constable;

public interface ЭТ extends Constable, Comparable, аы, ът {
   @Override
   default int getOffsetX(int var1) {
      return var1 - 1;
   }

   @Override
   default int getOffsetZ(int var1) {
      return var1 - 1;
   }
}
