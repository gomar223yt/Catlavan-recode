package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class РЕ extends И implements Function, UnaryOperator {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), this::fixTag);
   }

   public РЕ(Schema var1, boolean var2) {
      super(var1, var2, "EntityShulkerColorFix", 7з.ENTITY, "minecraft:shulker");
   }

   public Dynamic fixTag(Dynamic var1) {
      return !var1.get("Color").map(Dynamic::asNumber).result().isPresent() ? var1.set("Color", var1.createByte((byte)10)) : var1;
   }
}
