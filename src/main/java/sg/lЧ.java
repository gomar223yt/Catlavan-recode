package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Consumer;
import sg.lЧ.西;

public class lЧ implements Consumer {
   List field_234997_a_ = Lists.newArrayList();

   public void func_234998_a_(цМ var1, double var2) {
      if (var2 != 0.0) {
         this.field_234997_a_.add(new 西(var1, var2));
      }
   }

   public double func_234999_b_(цМ var1, double var2) {
      if (var2 == 0.0) {
         return 0.0;
      } else {
         double var4 = 0.0;

         for (西 var7 : this.field_234997_a_) {
            var4 += var7.func_235002_a_(var1);
         }

         return var4 * var2;
      }
   }
}
