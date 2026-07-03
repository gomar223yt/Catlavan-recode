package sg;

import java.util.function.Function;

public class тХ implements Function {
   lЫ criterionInstance;
   6а advancement;
   String criterionName;

   @Override
   public int hashCode() {
      int var1 = this.criterionInstance.hashCode();
      var1 = 31 * var1 + this.advancement.hashCode();
      return 31 * var1 + this.criterionName.hashCode();
   }

   public void grantCriterion(йл var1) {
      var1.grantCriterion(this.advancement, this.criterionName);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         тХ var2 = (тХ)var1;
         if (!this.criterionInstance.equals(var2.criterionInstance)) {
            return false;
         } else {
            return !this.advancement.equals(var2.advancement) ? false : this.criterionName.equals(var2.criterionName);
         }
      } else {
         return false;
      }
   }

   public lЫ getCriterionInstance() {
      return this.criterionInstance;
   }

   public тХ(lЫ var1, 6а var2, String var3) {
      this.criterionInstance = var1;
      this.advancement = var2;
      this.criterionName = var3;
   }
}
