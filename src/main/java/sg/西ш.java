package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.function.Function;

class 西ш extends НК implements Function {
   Function val$p_207437_2_;

   西ш(Schema var1, String var2, Function var3) {
      this.val$p_207437_2_ = var3;
      super(var1, var2);
   }

   @Override
   protected String fixBlock(String var1) {
      return (String)this.val$p_207437_2_.apply(var1);
   }
}
