package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class юш extends И implements BiFunction {
   public Dynamic fixTag(Dynamic var1) {
      return var1.update("CollarColor", var0 -> var0.createByte((byte)(15 - var0.asInt(0))));
   }

   public юш(Schema var1, boolean var2) {
      super(var1, var2, "EntityWolfColorFix", 7з.ENTITY, "minecraft:wolf");
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::fixTag);
   }
}
