package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class М西 implements Supplier {
   Codec field_236926_g_;
   М西 STRAIGHT_TRUNK_PLACER;
   М西 FORKING_TRUNK_PLACER;
   М西 GIANT_TRUNK_PLACER;
   М西 MEGA_TRUNK_PLACER;
   М西 DARK_OAK_TRUNK_PLACER;
   М西 FANCY_TRUNK_PLACER;

   public Codec func_236927_a_() {
      return this.field_236926_g_;
   }

   private М西(Codec var1) {
      this.field_236926_g_ = var1;
   }

   private static М西 register(String var0, Codec var1) {
      return (М西)2У.register(2У.TRUNK_REPLACER, var0, new М西(var1));
   }

   public static void 西Ъ() {
      STRAIGHT_TRUNK_PLACER = register("straight_trunk_placer", чл.field_236903_a_);
      FORKING_TRUNK_PLACER = register("forking_trunk_placer", 衣щ.field_236896_a_);
      GIANT_TRUNK_PLACER = register("giant_trunk_placer", Ях.field_236898_a_);
      MEGA_TRUNK_PLACER = register("mega_jungle_trunk_placer", 4р.field_236901_b_);
      DARK_OAK_TRUNK_PLACER = register("dark_oak_trunk_placer", вН.field_236882_a_);
      FANCY_TRUNK_PLACER = register("fancy_trunk_placer", ЙВ.field_236884_a_);
   }
}
