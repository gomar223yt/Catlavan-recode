package sg;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Function;

class фИ implements П4 {
   String val$p_218923_0_;

   фИ(String var1) {
      this.val$p_218923_0_ = var1;
      super();
   }

   @Override
   public ArgumentBuilder createArgument(ArgumentBuilder var1, Function var2) {
      return var1.then(Ез.literal("block").then((ArgumentBuilder)var2.apply(Ез.argument(this.val$p_218923_0_ + "Pos", ам.blockPos()))));
   }

   @Override
   public Хэ createAccessor(CommandContext var1) {
      цМ var2 = ам.getLoadedBlockPos(var1, this.val$p_218923_0_ + "Pos");
      ев var3 = ((Эп)var1.getSource()).getWorld().getTileEntity(var2);
      if (var3 == null) {
         throw фе.DATA_BLOCK_INVALID_EXCEPTION.create();
      } else {
         return new фе(var3, var2);
      }
   }
}
