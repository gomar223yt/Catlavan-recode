package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ДД extends DataFix {
   TypeReference reference;
   Logger LOGGER;

   protected static Optional func_233057_a_(Dynamic var0, String var1) {
      return var0.get(var1).result().flatMap(var1x -> {
         String var2 = var1x.asString((String)null);
         if (var2 != null) {
            UUID var3 = UUID.fromString(var2);
            return func_233055_a_(var0, var3.getMostSignificantBits(), var3.getLeastSignificantBits());
         } else {
            return Optional.empty();
         }
      });
   }

   protected Typed func_233053_a_(Typed var1, String var2, Function var3) {
      Type var4 = this.getInputSchema().getChoiceType(this.reference, var2);
      Type var5 = this.getOutputSchema().getChoiceType(this.reference, var2);
      return var1.updateTyped(DSL.namedChoice(var2, var4), var5, var1x -> var1x.update(DSL.remainderFinder(), var3));
   }

   public ДД(Schema var1, TypeReference var2) {
      super(var1, false);
      this.reference = var2;
   }

   protected static Optional func_233062_b_(Dynamic var0, String var1, String var2) {
      return var0.get(var1).result().flatMap(ДД::func_233054_a_).map(var3 -> var0.remove(var1).set(var2, var3));
   }

   protected static Optional func_233065_d_(Dynamic var0, String var1, String var2) {
      long var3 = var0.get(var1).asLong(0L);
      long var5 = var0.get(var2).asLong(0L);
      return var3 != 0L && var5 != 0L ? func_233055_a_(var0, var3, var5) : Optional.empty();
   }

   protected static Optional func_233058_a_(Dynamic var0, String var1, String var2) {
      return func_233057_a_(var0, var1).map(var3 -> var0.remove(var1).set(var2, var3));
   }

   public static void ЮнЭ() {
      LOGGER = LogManager.getLogger();
   }

   protected static Optional func_233054_a_(Dynamic var0) {
      return func_233065_d_(var0, "M", "L");
   }

   protected static Optional func_233064_c_(Dynamic var0, String var1, String var2) {
      String var3 = var1 + "Most";
      String var4 = var1 + "Least";
      return func_233065_d_(var0, var3, var4).map(var4x -> var0.remove(var3).remove(var4).set(var2, var4x));
   }

   protected static Optional func_233055_a_(Dynamic var0, long var1, long var3) {
      return Optional.of(var0.createIntList(Arrays.stream(new int[]{(int)(var1 >> 32), (int)var1, (int)(var3 >> 32), (int)var3})));
   }
}
