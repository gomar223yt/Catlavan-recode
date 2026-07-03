package sg;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;

class 69 implements BooleanSupplier {
   Path val$p_244367_0_;

   @Override
   public boolean getAsBoolean() {
      return Files.isRegularFile(this.val$p_244367_0_);
   }

   _9/* $VF was: 69*/(Path var1) {
      this.val$p_244367_0_ = var1;
      super();
   }

   @Override
   public String toString() {
      return "verify that " + this.val$p_244367_0_ + " is present";
   }
}
