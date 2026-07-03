package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public abstract class гЭ implements Function {
   Codec field_236874_c_;

   public abstract void func_225576_a_(Яу var1, Random var2, List var3, List var4, Set var5, сЮ var6);

   public static void нд() {
      field_236874_c_ = 2У.TREE_DECORATOR_TYPE.dispatch(гЭ::func_230380_a_, ус::func_236876_a_);
   }

   protected abstract ус func_230380_a_();

   protected void func_227424_a_(ЩЧ var1, цМ var2, ъо var3, Set var4, сЮ var5) {
      this.func_227423_a_(var1, var2, (йщ)Рщ.VINE.getDefaultState().with(var3, Boolean.valueOf(true)), var4, var5);
   }

   protected void func_227423_a_(ЩЧ var1, цМ var2, йщ var3, Set var4, сЮ var5) {
      var1.setBlockState(var2, var3, 19);
      var4.add(var2);
      var5.expandTo(new сЮ(var2, var2));
   }
}
