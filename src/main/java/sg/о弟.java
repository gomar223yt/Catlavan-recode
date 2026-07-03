package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class о弟 extends И implements Function, UnaryOperator {
   public о弟(Schema var1, boolean var2) {
      super(var1, var2, "BlockEntityShulkerBoxColorFix", 7з.BLOCK_ENTITY, "minecraft:shulker_box");
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), var0 -> var0.remove("Color"));
   }
}
