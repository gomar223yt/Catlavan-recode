package sg;

import it.unimi.dsi.fastutil.doubles.DoubleList;

public class Оу implements 3н {
   DoubleList list;

   public Оу(DoubleList var1) {
      this.list = var1;
   }

   @Override
   public boolean forMergedIndexes(ЗХ var1) {
      for (int var2 = 0; var2 <= this.list.size(); var2++) {
         if (!var1.merge(var2, var2, var2)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public DoubleList func_212435_a() {
      return this.list;
   }
}
