package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Set;
import java.util.function.BiFunction;

public class лЛ extends DataFix implements BiFunction {
   Set field_233415_a_;

   private static Dynamic func_233418_a_(Dynamic var0, String var1) {
      return var0.update(var1, var0x -> (Dynamic)DataFixUtils.orElse(var0x.asString().result().map(лЛ::func_233419_a_).map(var0x::createString), var0x));
   }

   public лЛ(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private static Dynamic func_233417_a_(Dynamic var0) {
      boolean var1 = var0.get("Name").asString().result().filter(field_233415_a_::contains).isPresent();
      return !var1 ? var0 : var0.update("Properties", var0x -> {
         Dynamic var1x = func_233418_a_(var0x, "east");
         var1x = func_233418_a_(var1x, "west");
         var1x = func_233418_a_(var1x, "north");
         return func_233418_a_(var1x, "south");
      });
   }

   public static void Лл() {
      field_233415_a_ = ImmutableSet.of(
         "minecraft:andesite_wall",
         "minecraft:brick_wall",
         "minecraft:cobblestone_wall",
         "minecraft:diorite_wall",
         "minecraft:end_stone_brick_wall",
         "minecraft:granite_wall",
         new String[]{
            "minecraft:mossy_cobblestone_wall",
            "minecraft:mossy_stone_brick_wall",
            "minecraft:nether_brick_wall",
            "minecraft:prismarine_wall",
            "minecraft:red_nether_brick_wall",
            "minecraft:red_sandstone_wall",
            "minecraft:sandstone_wall",
            "minecraft:stone_brick_wall"
         }
      );
   }

   private static String func_233419_a_(String var0) {
      return "true".equals(var0) ? "low" : "none";
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "WallPropertyFix", this.getInputSchema().getType(7з.BLOCK_STATE), var0 -> var0.update(DSL.remainderFinder(), лЛ::func_233417_a_)
      );
   }
}
