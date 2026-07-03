package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;

public class иЭ extends гЭ implements Supplier {
   static иЭ field_236871_b_;
   Codec field_236870_a_;

   private void func_227420_a_(щ弟 var1, цМ var2, ъо var3, Set var4, сЮ var5) {
      this.func_227424_a_(var1, var2, var3, var4, var5);
      int var6 = 4;

      for (цМ var7 = var2.down(); нЧ.isAirAt(var1, var7) && var6 > 0; var6--) {
         this.func_227424_a_(var1, var7, var3, var4, var5);
         var7 = var7.down();
      }
   }

   @Override
   protected ус func_230380_a_() {
      return ус.LEAVE_VINE;
   }

   public static void 西П() {
      field_236871_b_ = new иЭ();
      field_236870_a_ = Codec.unit(() -> field_236871_b_);
   }

   @Override
   public void func_225576_a_(Яу var1, Random var2, List var3, List var4, Set var5, сЮ var6) {
      var4.forEach(var5x -> {
         if (var2.nextInt(4) == 0) {
            цМ var6x = var5x.west();
            if (нЧ.isAirAt(var1, var6x)) {
               this.func_227420_a_(var1, var6x, Щ5.EAST, var5, var6);
            }
         }

         if (var2.nextInt(4) == 0) {
            цМ var7 = var5x.east();
            if (нЧ.isAirAt(var1, var7)) {
               this.func_227420_a_(var1, var7, Щ5.WEST, var5, var6);
            }
         }

         if (var2.nextInt(4) == 0) {
            цМ var8 = var5x.north();
            if (нЧ.isAirAt(var1, var8)) {
               this.func_227420_a_(var1, var8, Щ5.SOUTH, var5, var6);
            }
         }

         if (var2.nextInt(4) == 0) {
            цМ var9 = var5x.south();
            if (нЧ.isAirAt(var1, var9)) {
               this.func_227420_a_(var1, var9, Щ5.NORTH, var5, var6);
            }
         }
      });
   }
}
