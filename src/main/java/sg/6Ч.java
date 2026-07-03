package sg;

import com.mojang.datafixers.schemas.Schema;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import java.util.Map;
import java.util.function.Function;
import java.util.function.LongFunction;

public class 6Ч extends СГ implements Function, it.unimi.dsi.fastutil.Function, LongFunction, Long2ObjectFunction {
   protected static void func_242270_a(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      func_242270_a(var1, var2, "minecraft:piglin_brute");
      return var2;
   }

   public _Ч/* $VF was: 6Ч*/(int var1, Schema var2) {
      super(var1, var2);
   }
}
