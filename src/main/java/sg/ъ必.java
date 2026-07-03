package sg;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;

class ъ必 implements BooleanSupplier {
   Path val$p_244366_0_;

   ъ必(Path var1) {
      this.val$p_244366_0_ = var1;
      super();
   }

   @Override
   public boolean getAsBoolean() {
      return !Files.exists(this.val$p_244366_0_);
   }

   @Override
   public String toString() {
      return "verify that " + this.val$p_244366_0_ + " is deleted";
   }
}
