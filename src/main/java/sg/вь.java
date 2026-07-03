package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class вь extends рI implements Supplier {
   еъ tag;
   Codec field_237161_a_;

   @Override
   protected е6 getType() {
      return е6.TAG_MATCH;
   }

   @Override
   public boolean test(йщ var1, Random var2) {
      return var1.isIn(this.tag);
   }

   public вь(еъ var1) {
      this.tag = var1;
   }

   public static void Ы3() {
      field_237161_a_ = еъ.getTagCodec(() -> зж.getManager().getBlockTags()).fieldOf("tag").xmap(вь::new, var0 -> var0.tag).codec();
   }
}
