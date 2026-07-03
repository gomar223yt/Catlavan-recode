package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class 弟1 extends СГ implements BiFunction {
   static HookFunction field_206597_b;

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(true, 7з.ENTITY, () -> DSL.taggedChoiceLazy("id", func_233457_a_(), var2));
      var1.registerType(
         true,
         7з.ITEM_STACK,
         () -> DSL.hook(
               DSL.optionalFields(
                  "id",
                  7з.ITEM_NAME.in(var1),
                  "tag",
                  DSL.optionalFields(
                     "EntityTag",
                     7з.ENTITY_TYPE.in(var1),
                     "BlockEntityTag",
                     7з.BLOCK_ENTITY.in(var1),
                     "CanDestroy",
                     DSL.list(7з.BLOCK_NAME.in(var1)),
                     "CanPlaceOn",
                     DSL.list(7з.BLOCK_NAME.in(var1))
                  )
               ),
               field_206597_b,
               HookFunction.IDENTITY
            )
      );
   }

   protected static void registerThrowableProjectile(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var0)));
   }

   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Map registerEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      var1.registerSimple(var2, "minecraft:area_effect_cloud");
      registerEntity(var1, var2, "minecraft:armor_stand");
      var1.register(var2, "minecraft:arrow", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:bat");
      registerEntity(var1, var2, "minecraft:blaze");
      var1.registerSimple(var2, "minecraft:boat");
      registerEntity(var1, var2, "minecraft:cave_spider");
      var1.register(
         var2, "minecraft:chest_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      registerEntity(var1, var2, "minecraft:chicken");
      var1.register(var2, "minecraft:commandblock_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:cow");
      registerEntity(var1, var2, "minecraft:creeper");
      var1.register(
         var2,
         "minecraft:donkey",
         var1x -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      var1.registerSimple(var2, "minecraft:dragon_fireball");
      registerThrowableProjectile(var1, var2, "minecraft:egg");
      registerEntity(var1, var2, "minecraft:elder_guardian");
      var1.registerSimple(var2, "minecraft:ender_crystal");
      registerEntity(var1, var2, "minecraft:ender_dragon");
      var1.register(var2, "minecraft:enderman", var1x -> DSL.optionalFields("carried", 7з.BLOCK_NAME.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:endermite");
      registerThrowableProjectile(var1, var2, "minecraft:ender_pearl");
      var1.registerSimple(var2, "minecraft:eye_of_ender_signal");
      var1.register(var2, "minecraft:falling_block", var1x -> DSL.optionalFields("Block", 7з.BLOCK_NAME.in(var1), "TileEntityData", 7з.BLOCK_ENTITY.in(var1)));
      registerThrowableProjectile(var1, var2, "minecraft:fireball");
      var1.register(var2, "minecraft:fireworks_rocket", var1x -> DSL.optionalFields("FireworksItem", 7з.ITEM_STACK.in(var1)));
      var1.register(var2, "minecraft:furnace_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:ghast");
      registerEntity(var1, var2, "minecraft:giant");
      registerEntity(var1, var2, "minecraft:guardian");
      var1.register(
         var2, "minecraft:hopper_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      var1.register(
         var2, "minecraft:horse", var1x -> DSL.optionalFields("ArmorItem", 7з.ITEM_STACK.in(var1), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      registerEntity(var1, var2, "minecraft:husk");
      var1.register(var2, "minecraft:item", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      var1.register(var2, "minecraft:item_frame", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "minecraft:leash_knot");
      registerEntity(var1, var2, "minecraft:magma_cube");
      var1.register(var2, "minecraft:minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:mooshroom");
      var1.register(
         var2,
         "minecraft:mule",
         var1x -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      registerEntity(var1, var2, "minecraft:ocelot");
      var1.registerSimple(var2, "minecraft:painting");
      var1.registerSimple(var2, "minecraft:parrot");
      registerEntity(var1, var2, "minecraft:pig");
      registerEntity(var1, var2, "minecraft:polar_bear");
      var1.register(var2, "minecraft:potion", var1x -> DSL.optionalFields("Potion", 7з.ITEM_STACK.in(var1), "inTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:rabbit");
      registerEntity(var1, var2, "minecraft:sheep");
      registerEntity(var1, var2, "minecraft:shulker");
      var1.registerSimple(var2, "minecraft:shulker_bullet");
      registerEntity(var1, var2, "minecraft:silverfish");
      registerEntity(var1, var2, "minecraft:skeleton");
      var1.register(var2, "minecraft:skeleton_horse", var1x -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:slime");
      registerThrowableProjectile(var1, var2, "minecraft:small_fireball");
      registerThrowableProjectile(var1, var2, "minecraft:snowball");
      registerEntity(var1, var2, "minecraft:snowman");
      var1.register(var2, "minecraft:spawner_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), 7з.UNTAGGED_SPAWNER.in(var1)));
      var1.register(var2, "minecraft:spectral_arrow", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1)));
      registerEntity(var1, var2, "minecraft:spider");
      registerEntity(var1, var2, "minecraft:squid");
      registerEntity(var1, var2, "minecraft:stray");
      var1.registerSimple(var2, "minecraft:tnt");
      var1.register(var2, "minecraft:tnt_minecart", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1)));
      var1.register(
         var2,
         "minecraft:villager",
         var1x -> DSL.optionalFields(
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "Offers",
               DSL.optionalFields(
                  "Recipes", DSL.list(DSL.optionalFields("buy", 7з.ITEM_STACK.in(var1), "buyB", 7з.ITEM_STACK.in(var1), "sell", 7з.ITEM_STACK.in(var1)))
               ),
               Еп.equipment(var1)
            )
      );
      registerEntity(var1, var2, "minecraft:villager_golem");
      registerEntity(var1, var2, "minecraft:witch");
      registerEntity(var1, var2, "minecraft:wither");
      registerEntity(var1, var2, "minecraft:wither_skeleton");
      registerThrowableProjectile(var1, var2, "minecraft:wither_skull");
      registerEntity(var1, var2, "minecraft:wolf");
      registerThrowableProjectile(var1, var2, "minecraft:xp_bottle");
      var1.registerSimple(var2, "minecraft:xp_orb");
      registerEntity(var1, var2, "minecraft:zombie");
      var1.register(var2, "minecraft:zombie_horse", var1x -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:zombie_pigman");
      registerEntity(var1, var2, "minecraft:zombie_villager");
      var1.registerSimple(var2, "minecraft:evocation_fangs");
      registerEntity(var1, var2, "minecraft:evocation_illager");
      var1.registerSimple(var2, "minecraft:illusion_illager");
      var1.register(
         var2,
         "minecraft:llama",
         var1x -> DSL.optionalFields(
               "Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), "DecorItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)
            )
      );
      var1.registerSimple(var2, "minecraft:llama_spit");
      registerEntity(var1, var2, "minecraft:vex");
      registerEntity(var1, var2, "minecraft:vindication_illager");
      return var2;
   }

   public static void ф3() {
      field_206597_b = new РЮ();
   }

   public 弟1(int var1, Schema var2) {
      super(var1, var2);
   }
}
