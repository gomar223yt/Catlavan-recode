package sg;

import java.util.function.Predicate;

public class IЬ implements AutoCloseable {
   пВ condition;
   т必 variantList;

   public IЬ(пВ var1, т必 var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("Missing condition for selector");
      } else if (var2 == null) {
         throw new IllegalArgumentException("Missing variant for selector");
      } else {
         this.condition = var1;
         this.variantList = var2;
      }
   }

   public т必 getVariantList() {
      return this.variantList;
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this);
   }

   public Predicate getPredicate(4ч var1) {
      return this.condition.getPredicate(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1;
   }
}
