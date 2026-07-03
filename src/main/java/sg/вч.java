package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class вч extends И implements BiFunction {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), вч::func_233289_a_);
   }

   private static Dynamic func_233289_a_(Dynamic var0) {
      String var1 = var0.get("attachement_type").asString("minecraft:empty");
      String var2 = var0.get("target_pool").asString("minecraft:empty");
      return var0.set("name", var0.createString(var1))
         .set("target", var0.createString(var1))
         .remove("attachement_type")
         .set("pool", var0.createString(var2))
         .remove("target_pool");
   }

   public вч(Schema var1, boolean var2) {
      super(var1, var2, "JigsawPropertiesFix", 7з.BLOCK_ENTITY, "minecraft:jigsaw");
   }
}
