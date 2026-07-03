package sg;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Function;

class сС implements П4 {
   String val$p_218922_0_;

   @Override
   public Хэ createAccessor(CommandContext var1) {
      return new хБ(弟O.getEntity(var1, this.val$p_218922_0_));
   }

   @Override
   public ArgumentBuilder createArgument(ArgumentBuilder var1, Function var2) {
      return var1.then(Ез.literal("entity").then((ArgumentBuilder)var2.apply(Ез.argument(this.val$p_218922_0_, 弟O.entity()))));
   }

   сС(String var1) {
      this.val$p_218922_0_ = var1;
      super();
   }
}
