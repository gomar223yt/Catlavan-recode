package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class ЩГ extends гЭ implements Function {
   float field_227417_b_;
   Codec field_236866_a_;

   @Override
   public void func_225576_a_(Яу var1, Random var2, List var3, List var4, Set var5, сЮ var6) {
      if (!(var2.nextFloat() >= this.field_227417_b_)) {
         int var7 = ((цМ)var3.get(0)).getY();
         var3.stream().filter(var1x -> var1x.getY() - var7 <= 2).forEach(var5x -> {
            for (弟l var7x : 弟l$Б.HORIZONTAL) {
               if (var2.nextFloat() <= 0.25F) {
                  弟l var8 = var7x.getOpposite();
                  цМ var9 = var5x.add(var8.getXOffset(), 0, var8.getZOffset());
                  if (нЧ.isAirAt(var1, var9)) {
                     йщ var10 = (йщ)((йщ)Рщ.COCOA.getDefaultState().with(lД.AGE, Integer.valueOf(var2.nextInt(3)))).with(lД.HORIZONTAL_FACING, var7x);
                     this.func_227423_a_(var1, var9, var10, var5, var6);
                  }
               }
            }
         });
      }
   }

   public ЩГ(float var1) {
      this.field_227417_b_ = var1;
   }

   public static void Тйъ() {
      field_236866_a_ = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(ЩГ::new, var0 -> var0.field_227417_b_).codec();
   }

   @Override
   protected ус func_230380_a_() {
      return ус.COCOA;
   }
}
