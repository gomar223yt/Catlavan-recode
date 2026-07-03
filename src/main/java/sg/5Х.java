package sg;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;

class 5Х implements BooleanSupplier {
   Path val$p_244363_0_;
   Path val$p_244363_1_;

   @Override
   public String toString() {
      return "rename " + this.val$p_244363_0_ + " to " + this.val$p_244363_1_;
   }

   _Х/* $VF was: 5Х*/(Path var1, Path var2) {
      this.val$p_244363_0_ = var1;
      this.val$p_244363_1_ = var2;
      super();
   }

   @Override
   public boolean getAsBoolean() {
      Files.move(this.val$p_244363_0_, this.val$p_244363_1_);
      return true;
   }
}
