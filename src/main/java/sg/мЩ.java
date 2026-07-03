package sg;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Function;

class мЩ implements П4 {
   String val$p_229839_0_;

   @Override
   public Хэ createAccessor(CommandContext var1) {
      return new 0и(0и.func_229840_b_(var1), ЖВ.getResourceLocation(var1, this.val$p_229839_0_));
   }

   @Override
   public ArgumentBuilder createArgument(ArgumentBuilder var1, Function var2) {
      return var1.then(
         Ез.literal("storage").then((ArgumentBuilder)var2.apply(Ез.argument(this.val$p_229839_0_, ЖВ.resourceLocation()).suggests(0и.field_229834_b_)))
      );
   }

   мЩ(String var1) {
      this.val$p_229839_0_ = var1;
      super();
   }
}
