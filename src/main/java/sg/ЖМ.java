package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class ЖМ extends ДД implements BiFunction {
   TypeReference reference;

   private Dynamic func_233283_c_(Dynamic var1) {
      return var1.update("SkullOwner", var0 -> func_233058_a_(var0, "Id", "Id").orElse(var0));
   }

   private Dynamic func_233282_b_(Dynamic var1) {
      return var1.update(
         "AttributeModifiers", var1x -> var1.createList(var1x.asStream().map(var0x -> (Dynamic)func_233064_c_(var0x, "UUID", "UUID").orElse(var0x)))
      );
   }

   public ЖМ(Schema var1) {
      super(var1, 7з.ITEM_STACK);
   }

   public TypeRewriteRule makeRule() {
      OpticFinder var1 = DSL.fieldFinder("id", DSL.named(7з.ITEM_NAME.typeName(), СГ.func_233457_a_()));
      return this.fixTypeEverywhereTyped("ItemStackUUIDFix", this.getInputSchema().getType(this.reference), var2 -> {
         OpticFinder var3 = var2.getType().findField("tag");
         return var2.updateTyped(var3, var3x -> var3x.update(DSL.remainderFinder(), var3xx -> {
               var3xx = this.func_233282_b_(var3xx);
               if (var2.getOptional(var1).map(var0 -> "minecraft:player_head".equals(var0.getSecond())).orElse(false)) {
                  var3xx = this.func_233283_c_(var3xx);
               }

               return var3xx;
            }));
      });
   }
}
