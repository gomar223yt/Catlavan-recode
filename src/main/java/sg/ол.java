package sg;

import catlavan.render.MatrixStack;
import java.util.List;

class ол implements Ь0 {
   List val$p_243262_1_;
   бщ val$p_243262_0_;

   ол(List var1, бщ var2) {
      this.val$p_243262_1_ = var1;
      this.val$p_243262_0_ = var2;
      super();
   }

   @Override
   public int func_241863_a(MatrixStack var1, int var2, int var3) {
      return this.func_241864_a(var1, var2, var3, 9, 16777215);
   }

   @Override
   public int func_241864_a(MatrixStack var1, int var2, int var3, int var4, int var5) {
      int var6 = var3;

      for (тй var8 : this.val$p_243262_1_) {
         this.val$p_243262_0_.func_238407_a_(var1, var8.field_243267_a, (float)(var2 - var8.field_243268_b / 2), (float)var6, var5);
         var6 += var4;
      }

      return var6;
   }

   @Override
   public int func_241866_c(MatrixStack var1, int var2, int var3, int var4, int var5) {
      int var6 = var3;

      for (тй var8 : this.val$p_243262_1_) {
         this.val$p_243262_0_.func_238422_b_(var1, var8.field_243267_a, (float)var2, (float)var6, var5);
         var6 += var4;
      }

      return var6;
   }

   @Override
   public int func_241862_a() {
      return this.val$p_243262_1_.size();
   }

   @Override
   public int func_241865_b(MatrixStack var1, int var2, int var3, int var4, int var5) {
      int var6 = var3;

      for (тй var8 : this.val$p_243262_1_) {
         this.val$p_243262_0_.func_238407_a_(var1, var8.field_243267_a, (float)var2, (float)var6, var5);
         var6 += var4;
      }

      return var6;
   }
}
