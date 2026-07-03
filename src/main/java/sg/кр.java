package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class кр implements Supplier {
   кр BLOB;
   кр SPRUCE;
   кр PINE;
   кр ACACIA;
   кр field_236766_e_;
   кр field_236767_f_;
   кр field_236768_g_;
   кр field_236769_h_;
   кр field_236770_i_;
   Codec field_236771_j_;

   private static кр func_236773_a_(String var0, Codec var1) {
      return (кр)2У.register(2У.FOLIAGE_PLACER_TYPE, var0, new кр(var1));
   }

   public static void В1() {
      BLOB = func_236773_a_("blob_foliage_placer", йЛ.field_236738_a_);
      SPRUCE = func_236773_a_("spruce_foliage_placer", АМ.field_236790_a_);
      PINE = func_236773_a_("pine_foliage_placer", 诶8.field_236784_a_);
      ACACIA = func_236773_a_("acacia_foliage_placer", Зь.field_236736_a_);
      field_236766_e_ = func_236773_a_("bush_foliage_placer", Э必.field_236743_c_);
      field_236767_f_ = func_236773_a_("fancy_foliage_placer", OЖ.field_236747_c_);
      field_236768_g_ = func_236773_a_("jungle_foliage_placer", 弟.field_236774_a_);
      field_236769_h_ = func_236773_a_("mega_pine_foliage_placer", IО.field_236778_a_);
      field_236770_i_ = func_236773_a_("dark_oak_foliage_placer", аЫ.field_236745_a_);
   }

   public Codec func_236772_a_() {
      return this.field_236771_j_;
   }

   private кр(Codec var1) {
      this.field_236771_j_ = var1;
   }
}
