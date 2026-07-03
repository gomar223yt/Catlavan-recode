package sg;

import it.unimi.dsi.fastutil.ints.IntComparator;
import java.util.Comparator;

class 必В implements Comparator, IntComparator {
   int[] val$aint1;
   int[] val$aint2;

   public int compare(Integer var1, Integer var2) {
      return this.compare(var1.intValue(), var2.intValue());
   }

   必В(Ш0 var1, int[] var2, int[] var3) {
      this.val$aint1 = var2;
      this.val$aint2 = var3;
      super();
   }

   public int compare(int var1, int var2) {
      return this.val$aint1[var1] == this.val$aint1[var2]
         ? Integer.compare(this.val$aint2[var1], this.val$aint2[var2])
         : Integer.compare(this.val$aint1[var1], this.val$aint1[var2]);
   }
}
