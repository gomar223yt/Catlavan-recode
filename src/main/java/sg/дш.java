package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import java.util.function.Function;

public class дш extends И implements Function {
   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), var0 -> var0.get("Color").asInt(0) == 10 ? var0.set("Color", var0.createByte((byte)16)) : var0);
   }

   public дш(Schema var1, boolean var2) {
      super(var1, var2, "Colorless shulker entity fix", 7з.ENTITY, "minecraft:shulker");
   }
}
