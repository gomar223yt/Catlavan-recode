package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 7Я implements Function {
   ч9 field_242884_c;
   ч9 field_242885_d;
   Codec field_242883_a;

   public ч9 func_242886_a() {
      return this.field_242884_c;
   }

   public _Я/* $VF was: 7Я*/(ч9 var1, ч9 var2) {
      this.field_242884_c = var1;
      this.field_242885_d = var2;
   }

   public ч9 func_242888_b() {
      return this.field_242885_d;
   }

   public static void дД() {
      field_242883_a = RecordCodecBuilder.create(
         var0 -> var0.group(ч9.field_236952_a_.fieldOf("outer").forGetter(7Я::func_242886_a), ч9.field_236952_a_.fieldOf("inner").forGetter(7Я::func_242888_b))
               .apply(var0, 7Я::new)
      );
   }
}
