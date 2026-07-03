package sg;

import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleCollection;
import it.unimi.dsi.fastutil.doubles.DoubleIterable;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleStack;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class Жм
   extends AbstractDoubleList
   implements Iterable,
   Collection,
   DoubleIterable,
   DoubleCollection,
   SequencedCollection,
   List,
   Comparable,
   Stack,
   DoubleList,
   DoubleStack,
   3н {
   DoubleList list1;
   DoubleList list2;
   boolean field_199640_c;

   public double getDouble(int var1) {
      return var1 < this.list1.size() ? this.list1.getDouble(var1) : this.list2.getDouble(var1 - this.list1.size());
   }

   public Жм(DoubleList var1, DoubleList var2, boolean var3) {
      this.list1 = var1;
      this.list2 = var2;
      this.field_199640_c = var3;
   }

   @Override
   public int size() {
      return this.list1.size() + this.list2.size();
   }

   private boolean func_199637_b(ЗХ var1) {
      int var2 = this.list1.size() - 1;

      for (int var3 = 0; var3 < var2; var3++) {
         if (!var1.merge(var3, -1, var3)) {
            return false;
         }
      }

      if (!var1.merge(var2, -1, var2)) {
         return false;
      } else {
         for (int var4 = 0; var4 < this.list2.size(); var4++) {
            if (!var1.merge(var2, var4, var2 + 1 + var4)) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public DoubleList func_212435_a() {
      return this;
   }

   @Override
   public boolean forMergedIndexes(ЗХ var1) {
      return this.field_199640_c ? this.func_199637_b((var1x, var2, var3) -> var1.merge(var2, var1x, var3)) : this.func_199637_b(var1);
   }
}
