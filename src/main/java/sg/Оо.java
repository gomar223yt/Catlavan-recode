package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public abstract class Оо extends УЩ implements BiFunction {
   public Оо(String var1, Schema var2, boolean var3) {
      super(var1, var2, var3);
   }

   @Override
   protected Pair fix(String var1, Typed var2) {
      Pair var3 = this.getNewNameAndTag(var1, (Dynamic)var2.getOrCreate(DSL.remainderFinder()));
      return Pair.of((String)var3.getFirst(), var2.set(DSL.remainderFinder(), (Dynamic)var3.getSecond()));
   }

   protected abstract Pair getNewNameAndTag(String var1, Dynamic var2);
}
