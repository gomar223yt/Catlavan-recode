package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;

public class 弟ю extends гЭ implements Supplier {
   static 弟ю field_236879_b_;
   Codec field_236878_a_;

   @Override
   public void func_225576_a_(Яу var1, Random var2, List var3, List var4, Set var5, сЮ var6) {
      var3.forEach(var5x -> {
         if (var2.nextInt(3) > 0) {
            цМ var6x = var5x.west();
            if (нЧ.isAirAt(var1, var6x)) {
               this.func_227424_a_(var1, var6x, Щ5.EAST, var5, var6);
            }
         }

         if (var2.nextInt(3) > 0) {
            цМ var7 = var5x.east();
            if (нЧ.isAirAt(var1, var7)) {
               this.func_227424_a_(var1, var7, Щ5.WEST, var5, var6);
            }
         }

         if (var2.nextInt(3) > 0) {
            цМ var8 = var5x.north();
            if (нЧ.isAirAt(var1, var8)) {
               this.func_227424_a_(var1, var8, Щ5.SOUTH, var5, var6);
            }
         }

         if (var2.nextInt(3) > 0) {
            цМ var9 = var5x.south();
            if (нЧ.isAirAt(var1, var9)) {
               this.func_227424_a_(var1, var9, Щ5.NORTH, var5, var6);
            }
         }
      });
   }

   public static void нф() {
      field_236879_b_ = new 弟ю();
      field_236878_a_ = Codec.unit(() -> field_236879_b_);
   }

   @Override
   protected ус func_230380_a_() {
      return ус.TRUNK_VINE;
   }
}
