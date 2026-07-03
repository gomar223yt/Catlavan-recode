package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class ЦЙ extends И implements BiFunction {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::func_219810_a);
   }

   public Dynamic func_219810_a(Dynamic var1) {
      return var1.get("CatType").asInt(0) == 9 ? var1.set("CatType", var1.createInt(10)) : var1;
   }

   public ЦЙ(Schema var1, boolean var2) {
      super(var1, var2, "CatTypeFix", 7з.ENTITY, "minecraft:cat");
   }
}
