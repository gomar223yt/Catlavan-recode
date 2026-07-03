package sg;

import com.mojang.datafixers.Products.P2;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public abstract class З5 implements Function {
   АЧ field_227381_a_;
   АЧ field_236750_g_;
   Codec field_236749_d_;

   protected abstract кр func_230371_a_();

   public З5(АЧ var1, АЧ var2) {
      this.field_227381_a_ = var1;
      this.field_236750_g_ = var2;
   }

   protected void func_236753_a_(щ弟 var1, Random var2, 6Г var3, цМ var4, int var5, Set var6, int var7, boolean var8, сЮ var9) {
      int var10 = var8 ? 1 : 0;
      цМ$Л var11 = new цМ$Л();

      for (int var12 = -var5; var12 <= var5 + var10; var12++) {
         for (int var13 = -var5; var13 <= var5 + var10; var13++) {
            if (!this.func_230375_b_(var2, var12, var7, var13, var5, var8)) {
               var11.setAndOffset(var4, var12, var7, var13);
               if (6м.isReplaceableAt(var1, var11)) {
                  var1.setBlockState(var11, var3.leavesProvider.getBlockState(var2, var11), 19);
                  var9.expandTo(new сЮ(var11, var11));
                  var6.add(var11.toImmutable());
               }
            }
         }
      }
   }

   protected abstract void func_230372_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, int var9, сЮ var10);

   protected boolean func_230375_b_(Random var1, int var2, int var3, int var4, int var5, boolean var6) {
      int var7;
      int var8;
      if (var6) {
         var7 = Math.min(Math.abs(var2), Math.abs(var2 - 1));
         var8 = Math.min(Math.abs(var4), Math.abs(var4 - 1));
      } else {
         var7 = Math.abs(var2);
         var8 = Math.abs(var4);
      }

      return this.func_230373_a_(var1, var7, var3, var8, var5, var6);
   }

   public void func_236752_a_(щ弟 var1, Random var2, 6Г var3, int var4, С必 var5, int var6, int var7, Set var8, сЮ var9) {
      this.func_230372_a_(var1, var2, var3, var4, var5, var6, var7, var8, this.func_236755_a_(var2), var9);
   }

   public abstract int func_230374_a_(Random var1, int var2, 6Г var3);

   protected static P2 func_242830_b(Instance var0) {
      return var0.group(
         АЧ.func_242254_a(0, 8, 8).fieldOf("radius").forGetter(var0x -> var0x.field_227381_a_),
         АЧ.func_242254_a(0, 8, 8).fieldOf("offset").forGetter(var0x -> var0x.field_236750_g_)
      );
   }

   public static void Т4() {
      field_236749_d_ = 2У.FOLIAGE_PLACER_TYPE.dispatch(З5::func_230371_a_, кр::func_236772_a_);
   }

   private int func_236755_a_(Random var1) {
      return this.field_236750_g_.func_242259_a(var1);
   }

   public int func_230376_a_(Random var1, int var2) {
      return this.field_227381_a_.func_242259_a(var1);
   }

   protected abstract boolean func_230373_a_(Random var1, int var2, int var3, int var4, int var5, boolean var6);
}
