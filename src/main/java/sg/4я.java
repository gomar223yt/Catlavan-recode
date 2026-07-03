package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 4я implements Function {
   Codec field_236656_a_;
   int field_236658_c_;
   int field_236659_d_;
   int field_236657_b_;

   public static void ЖБ() {
      field_236656_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 1023).fieldOf("distance").forGetter(4я::func_236660_a_),
                  Codec.intRange(0, 1023).fieldOf("spread").forGetter(4я::func_236662_b_),
                  Codec.intRange(1, 4095).fieldOf("count").forGetter(4я::func_236663_c_)
               )
               .apply(var0, 4я::new)
      );
   }

   public int func_236662_b_() {
      return this.field_236658_c_;
   }

   public int func_236663_c_() {
      return this.field_236659_d_;
   }

   public int func_236660_a_() {
      return this.field_236657_b_;
   }

   public _я/* $VF was: 4я*/(int var1, int var2, int var3) {
      this.field_236657_b_ = var1;
      this.field_236658_c_ = var2;
      this.field_236659_d_ = var3;
   }
}
