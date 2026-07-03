package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import java.util.function.BiFunction;

public class пу extends И implements BiFunction {
   public пу(Schema var1, boolean var2) {
      super(var1, var2, "EntityHorseSaddleFix", 7з.ENTITY, "EntityHorse");
   }

   @Override
   protected Typed fix(Typed var1) {
      OpticFinder var2 = DSL.fieldFinder("id", DSL.named(7з.ITEM_NAME.typeName(), СГ.func_233457_a_()));
      Type var3 = this.getInputSchema().getTypeRaw(7з.ITEM_STACK);
      OpticFinder var4 = DSL.fieldFinder("SaddleItem", var3);
      Optional var5 = var1.getOptionalTyped(var4);
      Dynamic var6 = (Dynamic)var1.get(DSL.remainderFinder());
      if (!var5.isPresent() && var6.get("Saddle").asBoolean(false)) {
         Typed var7 = (Typed)var3.pointTyped(var1.getOps()).orElseThrow(IllegalStateException::new);
         var7 = var7.set(var2, Pair.of(7з.ITEM_NAME.typeName(), "minecraft:saddle"));
         Dynamic var8 = var6.emptyMap();
         var8 = var8.set("Count", var8.createByte((byte)1));
         var8 = var8.set("Damage", var8.createShort((short)0));
         var7 = var7.set(DSL.remainderFinder(), var8);
         var6.remove("Saddle");
         return var1.set(var4, var7).set(DSL.remainderFinder(), var6);
      } else {
         return var1;
      }
   }
}
