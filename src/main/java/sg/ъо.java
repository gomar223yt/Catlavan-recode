package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Optional;

public class ъо extends ЩФ {
   ImmutableSet allowedValues = ImmutableSet.of(true, false);

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof ъо && super.equals(var1)) {
         ъо var2 = (ъо)var1;
         return this.allowedValues.equals(var2.allowedValues);
      } else {
         return false;
      }
   }

   public static ъо create(String var0) {
      return new ъо(var0);
   }

   @Override
   public Collection getAllowedValues() {
      return this.allowedValues;
   }

   protected ъо(String var1) {
      super(var1, Boolean.class);
   }

   public String getName(Boolean var1) {
      return var1.toString();
   }

   @Override
   public int computeHashCode() {
      return 31 * super.computeHashCode() + this.allowedValues.hashCode();
   }

   @Override
   public Optional parseValue(String var1) {
      return !"true".equals(var1) && !"false".equals(var1) ? Optional.empty() : Optional.of(Boolean.valueOf(var1));
   }
}
