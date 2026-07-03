package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class чИ extends сБ implements Supplier {
   чИ INSTANCE;
   Codec field_237097_a_;

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      return var5;
   }

   @Override
   protected ИФ getType() {
      return ИФ.NOP;
   }

   public static void УЩ() {
      INSTANCE = new чИ();
      field_237097_a_ = Codec.unit(() -> INSTANCE);
   }

   private чИ() {
   }
}
