package sg;

import java.util.Optional;

public class тЖ$西 implements Щм {
   Optional function = Optional.empty();
   до id;
   boolean isValid;
   тЖ$西 EMPTY;

   public тЖ$西(до var1) {
      this.id = var1;
   }

   public тЖ$西(тЖ var1) {
      this.isValid = true;
      this.id = null;
      this.function = Optional.of(var1);
   }

   public static void Тш() {
      EMPTY = new тЖ$西((до)null);
   }

   public Optional func_218039_a(эБ var1) {
      if (!this.isValid) {
         if (this.id != null) {
            this.function = var1.get(this.id);
         }

         this.isValid = true;
      }

      return this.function;
   }

   @Override
   public до getId() {
      return this.function.<до>map(var0 -> var0.id).orElse(this.id);
   }
}
