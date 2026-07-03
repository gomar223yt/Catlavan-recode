package sg;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public abstract class Ol implements Function {
   Codec field_236905_c_;
   int field_236906_d_;
   int field_236907_e_;
   int field_236908_f_;

   public abstract List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7);

   public static void Пх() {
      field_236905_c_ = 2У.TRUNK_REPLACER.dispatch(Ol::func_230381_a_, М西::func_236927_a_);
   }

   public Ol(int var1, int var2, int var3) {
      this.field_236906_d_ = var1;
      this.field_236907_e_ = var2;
      this.field_236908_f_ = var3;
   }

   protected static void func_236910_a_(щ弟 var0, Random var1, цМ$Л var2, Set var3, сЮ var4, 6Г var5) {
      if (6м.func_236410_c_(var0, var2)) {
         func_236911_a_(var0, var1, var2, var3, var4, var5);
      }
   }

   protected abstract М西 func_230381_a_();

   private static boolean func_236912_a_(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> {
         Лм var1x = var0x.getBlock();
         return нЧ.isDirt(var1x) && !var0x.isIn(Рщ.GRASS_BLOCK) && !var0x.isIn(Рщ.MYCELIUM);
      });
   }

   protected static void func_236909_a_(щ弟 var0, цМ var1) {
      if (!func_236912_a_(var0, var1)) {
         6м.func_236408_b_(var0, var1, Рщ.DIRT.getDefaultState());
      }
   }

   protected static P3 func_236915_a_(Instance var0) {
      return var0.group(
         Codec.intRange(0, 32).fieldOf("base_height").forGetter(var0x -> var0x.field_236906_d_),
         Codec.intRange(0, 24).fieldOf("height_rand_a").forGetter(var0x -> var0x.field_236907_e_),
         Codec.intRange(0, 24).fieldOf("height_rand_b").forGetter(var0x -> var0x.field_236908_f_)
      );
   }

   protected static boolean func_236911_a_(щ弟 var0, Random var1, цМ var2, Set var3, сЮ var4, 6Г var5) {
      if (6м.isReplaceableAt(var0, var2)) {
         func_236913_a_(var0, var2, var5.trunkProvider.getBlockState(var1, var2), var4);
         var3.add(var2.toImmutable());
         return true;
      } else {
         return false;
      }
   }

   protected static void func_236913_a_(ЩЧ var0, цМ var1, йщ var2, сЮ var3) {
      6м.func_236408_b_(var0, var1, var2);
      var3.expandTo(new сЮ(var1, var1));
   }

   public int func_236917_a_(Random var1) {
      return this.field_236906_d_ + var1.nextInt(this.field_236907_e_ + 1) + var1.nextInt(this.field_236908_f_ + 1);
   }
}
