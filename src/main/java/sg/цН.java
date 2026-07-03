package sg;

import com.mojang.datafixers.schemas.Schema;
import java.util.Objects;
import java.util.function.BiFunction;

public class цН extends 2_ implements BiFunction {
   @Override
   protected String rename(String var1) {
      return Objects.equals(var1, "TippedArrow") ? "Arrow" : var1;
   }

   public цН(Schema var1, boolean var2) {
      super("EntityTippedArrowFix", var1, var2);
   }
}
