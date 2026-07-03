package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class I诶 extends нЧ implements МЖ {
   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, 7ю var5) {
      MutableBoolean var6 = new MutableBoolean();
      var5.decorator.func_242876_a(new 9Б(var1, var2), var3, var4).forEach(var5x -> {
         if (((ьу)var5.feature.get()).func_242765_a(var1, var2, var3, var5x)) {
            var6.setTrue();
         }
      });
      return var6.isTrue();
   }

   public I诶(Codec var1) {
      super(var1);
   }

   @Override
   public String toString() {
      return String.format("< %s [%s] >", this.getClass().getSimpleName(), 2У.FEATURE.getKey(this));
   }
}
