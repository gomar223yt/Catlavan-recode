package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;

public class _В implements Encoder, Decoder, Codec {
   double field_220653_d;
   int field_220652_c;
   Object field_220651_b;

   private double func_220649_a() {
      return this.field_220653_d;
   }

   public static Codec func_234008_a_(Codec var0) {
      return new Т4(var0);
   }

   @Override
   public String toString() {
      return this.field_220652_c + ":" + this.field_220651_b;
   }

   private void func_220648_a(float var1) {
      this.field_220653_d = -Math.pow((double)var1, (double)(1.0F / (float)this.field_220652_c));
   }

   public Object func_220647_b() {
      return this.field_220651_b;
   }

   private _В(Object var1, int var2) {
      this.field_220652_c = var2;
      this.field_220651_b = var1;
   }
}
