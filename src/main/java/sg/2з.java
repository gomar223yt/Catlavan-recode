package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class 2з extends И implements BiFunction {
   @Override
   protected Typed fix(Typed var1) {
      Type var2 = this.getInputSchema().getChoiceType(7з.BLOCK_ENTITY, "minecraft:jukebox");
      Type var3 = var2.findFieldType("RecordItem");
      OpticFinder var4 = DSL.fieldFinder("RecordItem", var3);
      Dynamic var5 = (Dynamic)var1.get(DSL.remainderFinder());
      int var6 = var5.get("").asInt(0);
      if (var6 > 0) {
         var5.remove("");
         String var7 = 3в.updateItem(ыс.getItem(var6), 0);
         if (var7 != null) {
            Dynamic var8 = var5.emptyMap();
            var8 = var8.set("id", var8.createString(var7));
            var8 = var8.set("Count", var8.createByte((byte)1));
            return var1.set(
                  var4,
                  (Typed)((Pair)var3.readTyped(var8).result().orElseThrow(() -> new IllegalStateException("Could not create record item stack."))).getFirst()
               )
               .set(DSL.remainderFinder(), var5);
         }
      }

      return var1;
   }

   public _з/* $VF was: 2з*/(Schema var1, boolean var2) {
      super(var1, var2, "BlockEntityJukeboxFix", 7з.BLOCK_ENTITY, "minecraft:jukebox");
   }
}
