package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class лк extends сБ implements Function {
   ImmutableList rules;
   Codec field_237125_a_;

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      Random var7 = new Random(УХ.getPositionRandom(var5.pos));
      йщ var8 = var1.getBlockState(var5.pos);
      UnmodifiableIterator var9 = this.rules.iterator();

      while (var9.hasNext()) {
         ЩА var10 = (ЩА)var9.next();
         if (var10.func_237110_a_(var5.state, var8, var4.pos, var5.pos, var3, var7)) {
            return new 9П$И(var5.pos, var10.getOutputState(), var10.getOutputNbt());
         }
      }

      return var5;
   }

   public static void _2/* $VF was: 42*/() {
      field_237125_a_ = ЩА.field_237108_a_.listOf().fieldOf("rules").xmap(лк::new, var0 -> var0.rules).codec();
   }

   @Override
   protected ИФ getType() {
      return ИФ.RULE;
   }

   public лк(List var1) {
      this.rules = ImmutableList.copyOf(var1);
   }
}
