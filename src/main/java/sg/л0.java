package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class л0 extends СГ implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var1.registerSimple(var2, "minecraft:egg");
      var1.registerSimple(var2, "minecraft:ender_pearl");
      var1.registerSimple(var2, "minecraft:fireball");
      var1.register(var2, "minecraft:potion", var1x -> DSL.optionalFields("Potion", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "minecraft:small_fireball");
      var1.registerSimple(var2, "minecraft:snowball");
      var1.registerSimple(var2, "minecraft:wither_skull");
      var1.registerSimple(var2, "minecraft:xp_bottle");
      var1.register(var2, "minecraft:arrow", () -> DSL.optionalFields("inBlockState", 7з.BLOCK_STATE.in(var1)));
      var1.register(var2, "minecraft:enderman", () -> DSL.optionalFields("carriedBlockState", 7з.BLOCK_STATE.in(var1), Еп.equipment(var1)));
      var1.register(
         var2, "minecraft:falling_block", () -> DSL.optionalFields("BlockState", 7з.BLOCK_STATE.in(var1), "TileEntityData", 7з.BLOCK_ENTITY.in(var1))
      );
      var1.register(var2, "minecraft:spectral_arrow", () -> DSL.optionalFields("inBlockState", 7з.BLOCK_STATE.in(var1)));
      var1.register(
         var2, "minecraft:chest_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      var1.register(var2, "minecraft:commandblock_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      var1.register(var2, "minecraft:furnace_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      var1.register(
         var2, "minecraft:hopper_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      var1.register(var2, "minecraft:minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      var1.register(var2, "minecraft:spawner_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), 7з.UNTAGGED_SPAWNER.in(var1)));
      var1.register(var2, "minecraft:tnt_minecart", () -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      return var2;
   }

   public л0(int var1, Schema var2) {
      super(var1, var2);
   }
}
