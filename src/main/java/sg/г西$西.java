package sg;

final class г西$西 implements Comparable {
   boolean field_242162_a;
   boolean field_242163_b;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof г西$西)) {
         return false;
      } else {
         г西$西 var2 = (г西$西)var1;
         return this.field_242162_a == var2.field_242162_a && this.field_242163_b == var2.field_242163_b;
      }
   }

   public г西$西(boolean var1, boolean var2) {
      this.field_242162_a = var1;
      this.field_242163_b = var2;
   }

   @Override
   public String toString() {
      return "[open=" + this.field_242162_a + ", filtering=" + this.field_242163_b + "]";
   }

   @Override
   public int hashCode() {
      int var1 = this.field_242162_a ? 1 : 0;
      return 31 * var1 + (this.field_242163_b ? 1 : 0);
   }

   public г西$西 func_242164_a() {
      return new г西$西(this.field_242162_a, this.field_242163_b);
   }
}
