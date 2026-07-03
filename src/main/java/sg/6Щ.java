package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class 6Щ extends рI implements Supplier {
   static 6Щ INSTANCE;
   Codec field_237043_a_;

   private _Щ/* $VF was: 6Щ*/() {
   }

   @Override
   public boolean test(йщ var1, Random var2) {
      return true;
   }

   @Override
   protected е6 getType() {
      return е6.ALWAYS_TRUE;
   }

   public static void вК() {
      INSTANCE = new 6Щ();
      field_237043_a_ = Codec.unit(() -> INSTANCE);
   }
}
