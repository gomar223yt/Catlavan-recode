package sg;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.IntArrayList;

public final class Чя implements 3н {
   DoubleArrayList field_197856_a;
   IntArrayList list1;
   IntArrayList list2;

   @Override
   public DoubleList func_212435_a() {
      return this.field_197856_a;
   }

   protected Чя(DoubleList var1, DoubleList var2, boolean var3, boolean var4) {
      int var5 = 0;
      int var6 = 0;
      double var7 = Double.NaN;
      int var9 = var1.size();
      int var10 = var2.size();
      int var11 = var9 + var10;
      this.field_197856_a = new DoubleArrayList(var11);
      this.list1 = new IntArrayList(var11);
      this.list2 = new IntArrayList(var11);

      while (true) {
         boolean var12 = var5 < var9;
         boolean var13 = var6 < var10;
         if (!var12 && !var13) {
            if (this.field_197856_a.isEmpty()) {
               this.field_197856_a.add(Math.min(var1.getDouble(var9 - 1), var2.getDouble(var10 - 1)));
            }

            return;
         }

         boolean var14 = var12 && (!var13 || var1.getDouble(var5) < var2.getDouble(var6) + 1.0E-7);
         double var15 = var14 ? var1.getDouble(var5++) : var2.getDouble(var6++);
         if ((var5 != 0 && var12 || var14 || var4) && (var6 != 0 && var13 || !var14 || var3)) {
            if (!(var7 >= var15 - 1.0E-7)) {
               this.list1.add(var5 - 1);
               this.list2.add(var6 - 1);
               this.field_197856_a.add(var15);
               var7 = var15;
            } else if (!this.field_197856_a.isEmpty()) {
               this.list1.set(this.list1.size() - 1, var5 - 1);
               this.list2.set(this.list2.size() - 1, var6 - 1);
            }
         }
      }
   }

   @Override
   public boolean forMergedIndexes(ЗХ var1) {
      for (int var2 = 0; var2 < this.field_197856_a.size() - 1; var2++) {
         if (!var1.merge(this.list1.getInt(var2), this.list2.getInt(var2), var2)) {
            return false;
         }
      }

      return true;
   }
}
