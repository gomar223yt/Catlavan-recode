package sg;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;

class ХГ implements BooleanSupplier {
   Path val$p_244362_0_;

   @Override
   public String toString() {
      return "delete old " + this.val$p_244362_0_;
   }

   @Override
   public boolean getAsBoolean() {
      Files.deleteIfExists(this.val$p_244362_0_);
      return true;
   }

   ХГ(Path var1) {
      this.val$p_244362_0_ = var1;
      super();
   }
}
