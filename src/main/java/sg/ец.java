package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Function;

public class ец extends И implements Function {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), ец::fixTag);
   }

   private static Dynamic fixTag(Dynamic var0) {
      return var0.set("keepPacked", var0.createBoolean(true));
   }

   public ец(Schema var1, boolean var2) {
      super(var1, var2, "BlockEntityKeepPacked", 7з.BLOCK_ENTITY, "DUMMY");
   }
}
