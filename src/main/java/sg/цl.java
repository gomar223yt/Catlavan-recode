package sg;

import java.util.function.Supplier;

public interface цl extends Supplier {
   default Object func_242732_c(int var1) {
      return this.func_242730_a(АЧ.func_242253_a(0, var1));
   }

   default Object func_242729_a(int var1) {
      return this.withPlacement(ыу.field_242898_b.configure(new ФЧ(var1)));
   }

   default Object func_242730_a(АЧ var1) {
      return this.withPlacement(ыу.field_242899_c.configure(new аэ(var1)));
   }

   default Object func_242733_d(int var1) {
      return this.withPlacement(ыу.field_242907_l.configure(new ач(0, 0, var1)));
   }

   Object withPlacement(ч9 var1);

   default Object func_242731_b(int var1) {
      return this.func_242730_a(АЧ.func_242252_a(var1));
   }

   default Object func_242728_a() {
      return this.withPlacement(ыу.field_242903_g.configure(45.field_236556_b_));
   }
}
