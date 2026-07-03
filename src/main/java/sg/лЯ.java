package sg;

import java.util.function.Supplier;

public final class лЯ implements Supplier {
   public лЯ б() {
      return new лЯ(this.Ъ, this.я, this.д);
   }

   @Override
   public int hashCode() {
      if (this.кЧ == 0) {
         this.кЧ = 31 * this.кЧ + this.Ъ.hashCode();
         this.кЧ = 31 * this.кЧ + this.я.hashCode();
         this.кЧ = 31 * this.кЧ + this.д.hashCode();
      }

      return this.кЧ;
   }

   private void л(йщ var1, йщ var2, 弟l var3) {
      this.Ъ = var1;
      this.я = var2;
      this.д = var3;
      this.кЧ = 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof лЯ)) {
         return false;
      } else {
         лЯ var2 = (лЯ)var1;
         return this.Ъ == var2.Ъ && this.я == var2.я && this.д == var2.д;
      }
   }

   private лЯ(йщ var1, йщ var2, 弟l var3) {
      this.Ъ = var1;
      this.я = var2;
      this.д = var3;
   }
}
