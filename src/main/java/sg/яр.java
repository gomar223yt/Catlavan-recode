package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Function;

public class яр extends сБ implements Function {
   Codec field_237073_a_;
   яр STRUCTURE_BLOCK;
   яр AIR;
   яр AIR_AND_STRUCTURE_BLOCK;
   ImmutableList blocks;

   public static void я弟() {
      field_237073_a_ = йщ.CODEC.xmap(щя$И::getBlock, Лм::getDefaultState).listOf().fieldOf("blocks").xmap(яр::new, var0 -> var0.blocks).codec();
      STRUCTURE_BLOCK = new яр(ImmutableList.of(Рщ.STRUCTURE_BLOCK));
      AIR = new яр(ImmutableList.of(Рщ.AIR));
      AIR_AND_STRUCTURE_BLOCK = new яр(ImmutableList.of(Рщ.AIR, Рщ.STRUCTURE_BLOCK));
   }

   public яр(List var1) {
      this.blocks = ImmutableList.copyOf(var1);
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      return this.blocks.contains(var5.state.getBlock()) ? null : var5;
   }

   @Override
   protected ИФ getType() {
      return ИФ.BLOCK_IGNORE;
   }
}
