package sg;

import java.util.function.Function;

public final class ЩФ$西 implements Function {
   Comparable field_240180_b_;
   ЩФ field_240179_a_;

   public Comparable func_241493_b_() {
      return this.field_240180_b_;
   }

   public ЩФ func_240181_a_() {
      return this.field_240179_a_;
   }

   @Override
   public String toString() {
      return this.field_240179_a_.getName() + "=" + this.field_240179_a_.getName(this.field_240180_b_);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ЩФ$西)) {
         return false;
      } else {
         ЩФ$西 var2 = (ЩФ$西)var1;
         return this.field_240179_a_ == var2.field_240179_a_ && this.field_240180_b_.equals(var2.field_240180_b_);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.field_240179_a_.hashCode();
      return 31 * var1 + this.field_240180_b_.hashCode();
   }

   private ЩФ$西(ЩФ var1, Comparable var2) {
      if (!var1.getAllowedValues().contains(var2)) {
         throw new IllegalArgumentException("Value " + var2 + " does not belong to property " + var1);
      } else {
         this.field_240179_a_ = var1;
         this.field_240180_b_ = var2;
      }
   }
}
