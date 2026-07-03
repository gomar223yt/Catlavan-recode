package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class цп extends сБ implements Supplier {
   цп field_241532_b_;
   Codec field_241531_a_;

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      цМ var7 = var5.pos;
      boolean var8 = var1.getBlockState(var7).isIn(Рщ.LAVA);
      return var8 && !Лм.isOpaque(var5.state.getShape(var1, var7)) ? new 9П$И(var7, Рщ.LAVA.getDefaultState(), var5.nbt) : var5;
   }

   @Override
   protected ИФ getType() {
      return ИФ.field_241534_i_;
   }

   public static void фО() {
      field_241532_b_ = new цп();
      field_241531_a_ = Codec.unit(() -> field_241532_b_);
   }
}
