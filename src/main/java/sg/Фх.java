package sg;

import catlavan.util.PrimitiveCodecInterface;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface Фх extends PrimitiveCodecInterface {
   default цМ getHeight(必Ч$西 var1, цМ var2) {
      return да.super.getHeight(var1, var2);
   }

   default Optional func_242406_i(цМ var1) {
      return this.func_241828_r().getRegistry(2У.BIOME_KEY).getOptionalKey(this.getBiome(var1));
   }

   п1 func_241828_r();

   default boolean checkNoEntityCollision(ЪЮ var1, 9Ы var2) {
      return ыД.super.checkNoEntityCollision(var1, var2);
   }

   default Stream func_230318_c_(ЪЮ var1, эл var2, Predicate var3) {
      return ыД.super.func_230318_c_(var1, var2, var3);
   }
}
