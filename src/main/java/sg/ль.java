package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class ль implements Supplier {
   ль SIMPLE_BLOCK;
   ль DOUBLE_PLANT;
   ль COLUMN;
   Codec codec;

   public static void Ми() {
      SIMPLE_BLOCK = register("simple_block_placer", 6С.CODEC);
      DOUBLE_PLANT = register("double_plant_placer", Зы.CODEC);
      COLUMN = register("column_placer", б衣.CODEC);
   }

   private ль(Codec var1) {
      this.codec = var1;
   }

   private static ль register(String var0, Codec var1) {
      return (ль)2У.register(2У.BLOCK_PLACER_TYPE, var0, new ль(var1));
   }

   public Codec getCodec() {
      return this.codec;
   }
}
