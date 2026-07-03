package sg;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

class вц implements Supplier {
   List models;
   List colorValues;

   @Override
   public int hashCode() {
      return 31 * this.models.hashCode() + this.colorValues.hashCode();
   }

   public static вц makeWrapper(йщ var0, Йш var1, Collection var2) {
      4ч var3 = var0.getBlock().getStateContainer();
      List var4 = var1.getSelectors()
         .stream()
         .filter(var2x -> var2x.getPredicate(var3).test(var0))
         .map(IЬ::getVariantList)
         .collect(ImmutableList.toImmutableList());
      List var5 = getColorValues(var0, var2);
      return new вц(var4, var5);
   }

   private static List getColorValues(йщ var0, Collection var1) {
      return var1.stream().map(var0::get).collect(ImmutableList.toImmutableList());
   }

   public вц(List var1, List var2) {
      this.models = var1;
      this.colorValues = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof вц)) {
         return false;
      } else {
         вц var2 = (вц)var1;
         return Objects.equals(this.models, var2.models) && Objects.equals(this.colorValues, var2.colorValues);
      }
   }

   public static вц makeWrapper(йщ var0, иЦ var1, Collection var2) {
      List var3 = getColorValues(var0, var2);
      return new вц(ImmutableList.of(var1), var3);
   }
}
