package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.function.BiFunction;
import java.util.function.Function;

class 17 extends ас implements BiFunction {
   Function val$p_207476_2_;

   _7/* $VF was: 17*/(Schema var1, String var2, Function var3) {
      this.val$p_207476_2_ = var3;
      super(var1, var2);
   }

   @Override
   protected String fixItem(String var1) {
      return (String)this.val$p_207476_2_.apply(var1);
   }
}
