package sg;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Function;

public class 必С implements Function {
   я9 trunkProvider;
   я9 leavesProvider;
   З5 field_236694_c_;
   Ol field_236695_d_;
   йэ field_236696_e_;
   List decorators = ImmutableList.of();
   int field_236697_g_;
   boolean field_236698_h_;
   必Ч$西 field_236699_i_ = 必Ч$西.OCEAN_FLOOR;

   public 6Г build() {
      return new 6Г(
         this.trunkProvider,
         this.leavesProvider,
         this.field_236694_c_,
         this.field_236695_d_,
         this.field_236696_e_,
         this.decorators,
         this.field_236697_g_,
         this.field_236698_h_,
         this.field_236699_i_
      );
   }

   public 必С func_236703_a_(List var1) {
      this.decorators = var1;
      return this;
   }

   public 必С setIgnoreVines() {
      this.field_236698_h_ = true;
      return this;
   }

   public 必С func_236702_a_(必Ч$西 var1) {
      this.field_236699_i_ = var1;
      return this;
   }

   public 必С(я9 var1, я9 var2, З5 var3, Ol var4, йэ var5) {
      this.trunkProvider = var1;
      this.leavesProvider = var2;
      this.field_236694_c_ = var3;
      this.field_236695_d_ = var4;
      this.field_236696_e_ = var5;
   }

   public 必С func_236701_a_(int var1) {
      this.field_236697_g_ = var1;
      return this;
   }
}
