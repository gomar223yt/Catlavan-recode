package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.function.BiFunction;

public class дч extends УЩ implements BiFunction {
   public дч(Schema var1, boolean var2) {
      super("EntityHorseSplitFix", var1, var2);
   }

   @Override
   protected Pair fix(String var1, Typed var2) {
      Dynamic var3 = (Dynamic)var2.get(DSL.remainderFinder());
      if (Objects.equals("EntityHorse", var1)) {
         int var4 = var3.get("Type").asInt(0);
         String var5;
         switch (var4) {
            case 0:
            default:
               var5 = "Horse";
               break;
            case 1:
               var5 = "Donkey";
               break;
            case 2:
               var5 = "Mule";
               break;
            case 3:
               var5 = "ZombieHorse";
               break;
            case 4:
               var5 = "SkeletonHorse";
         }

         var3.remove("Type");
         Type var6 = (Type)this.getOutputSchema().findChoiceType(7з.ENTITY).types().get(var5);
         return Pair.of(
            var5,
            (Typed)((Pair)var2.write().flatMap(var6::readTyped).result().orElseThrow(() -> new IllegalStateException("Could not parse the new horse")))
               .getFirst()
         );
      } else {
         return Pair.of(var1, var2);
      }
   }
}
