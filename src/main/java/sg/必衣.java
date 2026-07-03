package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Codec;
import com.mojang.serialization.OptionalDynamic;
import java.util.function.BiFunction;

public class 必衣 extends DataFix implements BiFunction {
   Codec field_241303_a_;

   public static void цНю() {
      field_241303_a_ = Codec.FLOAT.listOf();
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "EntityRedundantChanceTagsFix", this.getInputSchema().getType(7з.ENTITY), var0 -> var0.update(DSL.remainderFinder(), var0x -> {
               if (func_241306_a_(var0x.get("HandDropChances"), 2)) {
                  var0x = var0x.remove("HandDropChances");
               }

               if (func_241306_a_(var0x.get("ArmorDropChances"), 4)) {
                  var0x = var0x.remove("ArmorDropChances");
               }

               return var0x;
            })
      );
   }

   private static boolean func_241306_a_(OptionalDynamic var0, int var1) {
      return var0.flatMap(field_241303_a_::parse)
         .map(var1x -> var1x.size() == var1 && var1x.stream().allMatch(var0xx -> var0xx == 0.0F))
         .result()
         .orElse(false);
   }

   public 必衣(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
