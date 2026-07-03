package sg;

import java.util.function.Predicate;

final class цд implements Predicate {
   private цд(су var1, int var2) {
      this.field_244701_a = var1;
      this.field_244702_b = var2;
   }

   private boolean func_244704_a() {
      this.field_244701_a.setProgress(Math.min((float)(++this.field_244703_c) / (float)this.field_244702_b, 1.0F));
      if (this.field_244703_c > this.field_244702_b) {
         this.field_244701_a.hide();
         return true;
      } else {
         return false;
      }
   }
}
