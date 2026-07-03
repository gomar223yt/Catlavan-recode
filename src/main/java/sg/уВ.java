package sg;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.function.BiFunction;

public class уВ extends Оо implements BiFunction {
   @Override
   protected Pair getNewNameAndTag(String var1, Dynamic var2) {
      return Pair.of(Objects.equals(var1, "Guardian") && var2.get("Elder").asBoolean(false) ? "ElderGuardian" : var1, var2);
   }

   public уВ(Schema var1, boolean var2) {
      super("EntityElderGuardianSplitFix", var1, var2);
   }
}
