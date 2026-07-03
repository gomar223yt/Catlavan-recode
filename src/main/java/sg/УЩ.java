package sg;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DynamicOps;
import java.util.function.BiFunction;

public abstract class УЩ extends DataFix implements BiFunction {
   String name;

   protected abstract Pair fix(String var1, Typed var2);

   public УЩ(String var1, Schema var2, boolean var3) {
      super(var2, var3);
      this.name = var1;
   }

   public TypeRewriteRule makeRule() {
      TaggedChoiceType var1 = this.getInputSchema().findChoiceType(7з.ENTITY);
      TaggedChoiceType var2 = this.getOutputSchema().findChoiceType(7з.ENTITY);
      return this.fixTypeEverywhere(this.name, var1, var2, var3 -> var4 -> {
            String var5 = (String)var4.getFirst();
            Type var6 = (Type)var1.types().get(var5);
            Pair var7 = this.fix(var5, this.getEntity(var4.getSecond(), var3, var6));
            Type var8 = (Type)var2.types().get(var7.getFirst());
            if (!var8.equals(((Typed)var7.getSecond()).getType(), true, true)) {
               throw new IllegalStateException(String.format("Dynamic type check failed: %s not equal to %s", var8, ((Typed)var7.getSecond()).getType()));
            } else {
               return Pair.of((String)var7.getFirst(), ((Typed)var7.getSecond()).getValue());
            }
         });
   }

   private Typed getEntity(Object var1, DynamicOps var2, Type var3) {
      return new Typed(var3, var2, var1);
   }
}
