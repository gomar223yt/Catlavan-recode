package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class Oп implements Supplier {
   Oп TWO_LAYERS_FEATURE_SIZE;
   Oп THREE_LAYERS_FEATURE_SIZE;
   Codec codec;

   public static void цф() {
      TWO_LAYERS_FEATURE_SIZE = register("two_layers_feature_size", Ь诶.field_236728_c_);
      THREE_LAYERS_FEATURE_SIZE = register("three_layers_feature_size", МР.field_236716_c_);
   }

   private Oп(Codec var1) {
      this.codec = var1;
   }

   private static Oп register(String var0, Codec var1) {
      return (Oп)2У.register(2У.FEATURE_SIZE_TYPE, var0, new Oп(var1));
   }

   public Codec getCodec() {
      return this.codec;
   }
}
