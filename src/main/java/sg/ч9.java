package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class ч9 implements цl {
   ыу decorator;
   ЙO config;
   Codec field_236952_a_;

   public ЙO func_242877_b() {
      return this.config;
   }

   public Stream func_242876_a(9Б var1, Random var2, цМ var3) {
      return this.decorator.func_241857_a(var1, var2, this.config, var3);
   }

   @Override
   public String toString() {
      return String.format("[%s %s]", 2У.DECORATOR.getKey(this.decorator), this.config);
   }

   public ч9(ыу var1, ЙO var2) {
      this.decorator = var1;
      this.config = var2;
   }

   public ч9 withPlacement(ч9 var1) {
      return new ч9(ыу.field_242896_B, new 7Я(var1, this));
   }

   public static void _ш/* $VF was: 2ш*/() {
      field_236952_a_ = 2У.DECORATOR.dispatch("type", var0 -> var0.decorator, ыу::getCodec);
   }
}
