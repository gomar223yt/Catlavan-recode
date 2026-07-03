package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class рЭ extends Да implements Supplier {
   рЭ field_237100_b_;
   Codec field_237099_a_;

   @Override
   public boolean func_230385_a_(цМ var1, цМ var2, цМ var3, Random var4) {
      return true;
   }

   @Override
   protected Ма func_230384_a_() {
      return Ма.field_237103_a_;
   }

   public static void _衣/* $VF was: 0衣*/() {
      field_237100_b_ = new рЭ();
      field_237099_a_ = Codec.unit(() -> field_237100_b_);
   }

   private рЭ() {
   }
}
