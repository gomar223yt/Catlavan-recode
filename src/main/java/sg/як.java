package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;

public class як extends DataFix implements BiFunction {
   private TypeRewriteRule cap(Schema var1, Schema var2, Type var3, Type var4, Type var5) {
      Type var6 = DSL.named(7з.ENTITY_TYPE.typeName(), DSL.and(DSL.optional(DSL.field("Riding", var3)), var5));
      Type var7 = DSL.named(7з.ENTITY_TYPE.typeName(), DSL.and(DSL.optional(DSL.field("Passengers", DSL.list(var4))), var5));
      Type var8 = var1.getType(7з.ENTITY_TYPE);
      Type var9 = var2.getType(7з.ENTITY_TYPE);
      if (!Objects.equals(var8, var6)) {
         throw new IllegalStateException("Old entity type is not what was expected.");
      } else if (!var9.equals(var7, true, true)) {
         throw new IllegalStateException("New entity type is not what was expected.");
      } else {
         OpticFinder var10 = DSL.typeFinder(var6);
         OpticFinder var11 = DSL.typeFinder(var7);
         OpticFinder var12 = DSL.typeFinder(var4);
         Type var13 = var1.getType(7з.PLAYER);
         Type var14 = var2.getType(7з.PLAYER);
         return TypeRewriteRule.seq(
            this.fixTypeEverywhere(
               "EntityRidingToPassengerFix",
               var6,
               var7,
               var5x -> var6x -> {
                     Optional var7x = Optional.empty();
                     Pair var8x = var6x;

                     while (true) {
                        Either var9x = (Either)DataFixUtils.orElse(
                           var7x.map(
                              var4xxx -> {
                                 Typed var5xxx = (Typed)var4.pointTyped(var5x).orElseThrow(() -> new IllegalStateException("Could not create new entity tree"));
                                 Object var6xx = var5xxx.set(var11, var4xxx)
                                    .getOptional(var12)
                                    .orElseThrow(() -> new IllegalStateException("Should always have an entity tree here"));
                                 return Either.left(ImmutableList.of(var6xx));
                              }
                           ),
                           Either.right(DSL.unit())
                        );
                        var7x = Optional.of(Pair.of(7з.ENTITY_TYPE.typeName(), Pair.of(var9x, ((Pair)var8x.getSecond()).getSecond())));
                        Optional var10x = ((Either)((Pair)var8x.getSecond()).getFirst()).left();
                        if (!var10x.isPresent()) {
                           return (Pair)var7x.orElseThrow(() -> new IllegalStateException("Should always have an entity tree here"));
                        }

                        var8x = (Pair)new Typed(var3, var5x, var10x.get())
                           .getOptional(var10)
                           .orElseThrow(() -> new IllegalStateException("Should always have an entity here"));
                     }
                  }
            ),
            this.writeAndRead("player RootVehicle injecter", var13, var14)
         );
      }
   }

   public як(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public TypeRewriteRule makeRule() {
      Schema var1 = this.getInputSchema();
      Schema var2 = this.getOutputSchema();
      Type var3 = var1.getTypeRaw(7з.ENTITY_TYPE);
      Type var4 = var2.getTypeRaw(7з.ENTITY_TYPE);
      Type var5 = var1.getTypeRaw(7з.ENTITY);
      return this.cap(var1, var2, var3, var4, var5);
   }
}
