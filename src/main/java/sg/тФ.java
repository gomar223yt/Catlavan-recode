package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.Int2ObjectFunction;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;

public class тФ extends ЩФ implements Function, it.unimi.dsi.fastutil.Function, IntFunction, Int2ObjectFunction, Map, Int2ObjectMap {
   ImmutableSet allowedValues;

   @Override
   public int computeHashCode() {
      return 31 * super.computeHashCode() + this.allowedValues.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof тФ && super.equals(var1)) {
         тФ var2 = (тФ)var1;
         return this.allowedValues.equals(var2.allowedValues);
      } else {
         return false;
      }
   }

   protected тФ(String var1, int var2, int var3) {
      super(var1, Integer.class);
      if (var2 < 0) {
         throw new IllegalArgumentException("Min value of " + var1 + " must be 0 or greater");
      } else if (var3 <= var2) {
         throw new IllegalArgumentException("Max value of " + var1 + " must be greater than min (" + var2 + ")");
      } else {
         HashSet var4 = Sets.newHashSet();

         for (int var5 = var2; var5 <= var3; var5++) {
            var4.add(var5);
         }

         this.allowedValues = ImmutableSet.copyOf(var4);
      }
   }

   @Override
   public Optional parseValue(String var1) {
      Integer var2 = Integer.valueOf(var1);
      return this.allowedValues.contains(var2) ? Optional.of(var2) : Optional.empty();
   }

   public static тФ create(String var0, int var1, int var2) {
      return new тФ(var0, var1, var2);
   }

   public String getName(Integer var1) {
      return var1.toString();
   }

   @Override
   public Collection getAllowedValues() {
      return this.allowedValues;
   }
}
