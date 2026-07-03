package sg;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.Random;
import java.util.function.Function;

public class АЧ implements Function {
   int field_242251_c;
   int field_242250_b;
   static Codec field_242249_a;

   public int func_242259_a(Random var1) {
      return this.field_242251_c == 0 ? this.field_242250_b : this.field_242250_b + var1.nextInt(this.field_242251_c + 1);
   }

   public static АЧ func_242252_a(int var0) {
      return new АЧ(var0, 0);
   }

   @Override
   public String toString() {
      return "[" + this.field_242250_b + "-" + (this.field_242250_b + this.field_242251_c) + "]";
   }

   public static АЧ func_242253_a(int var0, int var1) {
      return new АЧ(var0, var1);
   }

   public static void _6诶/* $VF was: 46诶*/() {
      field_242249_a = Codec.either(
            Codec.INT,
            RecordCodecBuilder.create(
                  var0 -> var0.group(
                           Codec.INT.fieldOf("base").forGetter(var0x -> var0x.field_242250_b),
                           Codec.INT.fieldOf("spread").forGetter(var0x -> var0x.field_242251_c)
                        )
                        .apply(var0, АЧ::new)
               )
               .comapFlatMap(
                  var0 -> var0.field_242251_c < 0 ? DataResult.error("Spread must be non-negative, got: " + var0.field_242251_c) : DataResult.success(var0),
                  Function.identity()
               )
         )
         .xmap(
            var0 -> (АЧ)var0.map(АЧ::func_242252_a, var0x -> var0x), var0 -> var0.field_242251_c == 0 ? Either.left(var0.field_242250_b) : Either.right(var0)
         );
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.field_242250_b, this.field_242251_c);
   }

   private АЧ(int var1, int var2) {
      this.field_242250_b = var1;
      this.field_242251_c = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         АЧ var2 = (АЧ)var1;
         return this.field_242250_b == var2.field_242250_b && this.field_242251_c == var2.field_242251_c;
      } else {
         return false;
      }
   }

   public static Codec func_242254_a(int var0, int var1, int var2) {
      Function var3 = var3x -> {
         if (var3x.field_242250_b >= var0 && var3x.field_242250_b <= var1) {
            return var3x.field_242251_c <= var2 ? DataResult.success(var3x) : DataResult.error("Spread too big: " + var3x.field_242251_c + " > " + var2);
         } else {
            return DataResult.error("Base value out of range: " + var3x.field_242250_b + " [" + var0 + "-" + var1 + "]");
         }
      };
      return field_242249_a.flatXmap(var3, var3);
   }
}
