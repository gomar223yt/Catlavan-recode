package sg;

import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class вх implements Consumer {
   LongSupplier field_233502_a_;
   IntSupplier field_233503_b_;
   ТЕ field_233504_c_ = 衣ь.INSTANCE;

   public void func_233507_c_() {
      this.field_233504_c_ = new Б4(this.field_233502_a_, this.field_233503_b_, true);
   }

   public Эъ func_233508_d_() {
      return this.field_233504_c_;
   }

   public void func_233506_b_() {
      this.field_233504_c_ = 衣ь.INSTANCE;
   }

   public ЮЭ func_233509_e_() {
      return this.field_233504_c_.getResults();
   }

   public вх(LongSupplier var1, IntSupplier var2) {
      this.field_233502_a_ = var1;
      this.field_233503_b_ = var2;
   }

   public boolean func_233505_a_() {
      return this.field_233504_c_ != 衣ь.INSTANCE;
   }
}
