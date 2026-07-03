package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class Ш衣 extends СГ implements BiFunction {
   protected static void registerInventory(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }

   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }

   public Map registerEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      var1.registerSimple(var2, "minecraft:area_effect_cloud");
      registerEntity(var1, var2, "minecraft:armor_stand");
      var1.register(var2, "minecraft:arrow", var1x -> DSL.optionalFields("inBlockState", 7з.BLOCK_STATE.in(var1)));
      registerEntity(var1, var2, "minecraft:bat");
      registerEntity(var1, var2, "minecraft:blaze");
      var1.registerSimple(var2, "minecraft:boat");
      registerEntity(var1, var2, "minecraft:cave_spider");
      var1.register(
         var2, "minecraft:chest_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      registerEntity(var1, var2, "minecraft:chicken");
      var1.register(var2, "minecraft:commandblock_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      registerEntity(var1, var2, "minecraft:cow");
      registerEntity(var1, var2, "minecraft:creeper");
      var1.register(
         var2,
         "minecraft:donkey",
         var1x -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      var1.registerSimple(var2, "minecraft:dragon_fireball");
      var1.registerSimple(var2, "minecraft:egg");
      registerEntity(var1, var2, "minecraft:elder_guardian");
      var1.registerSimple(var2, "minecraft:ender_crystal");
      registerEntity(var1, var2, "minecraft:ender_dragon");
      var1.register(var2, "minecraft:enderman", var1x -> DSL.optionalFields("carriedBlockState", 7з.BLOCK_STATE.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:endermite");
      var1.registerSimple(var2, "minecraft:ender_pearl");
      var1.registerSimple(var2, "minecraft:evocation_fangs");
      registerEntity(var1, var2, "minecraft:evocation_illager");
      var1.registerSimple(var2, "minecraft:eye_of_ender_signal");
      var1.register(
         var2, "minecraft:falling_block", var1x -> DSL.optionalFields("BlockState", 7з.BLOCK_STATE.in(var1), "TileEntityData", 7з.BLOCK_ENTITY.in(var1))
      );
      var1.registerSimple(var2, "minecraft:fireball");
      var1.register(var2, "minecraft:fireworks_rocket", var1x -> DSL.optionalFields("FireworksItem", 7з.ITEM_STACK.in(var1)));
      var1.register(var2, "minecraft:furnace_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      registerEntity(var1, var2, "minecraft:ghast");
      registerEntity(var1, var2, "minecraft:giant");
      registerEntity(var1, var2, "minecraft:guardian");
      var1.register(
         var2, "minecraft:hopper_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1)))
      );
      var1.register(
         var2, "minecraft:horse", var1x -> DSL.optionalFields("ArmorItem", 7з.ITEM_STACK.in(var1), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      registerEntity(var1, var2, "minecraft:husk");
      var1.registerSimple(var2, "minecraft:illusion_illager");
      var1.register(var2, "minecraft:item", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      var1.register(var2, "minecraft:item_frame", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "minecraft:leash_knot");
      var1.register(
         var2,
         "minecraft:llama",
         var1x -> DSL.optionalFields(
               "Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), "DecorItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)
            )
      );
      var1.registerSimple(var2, "minecraft:llama_spit");
      registerEntity(var1, var2, "minecraft:magma_cube");
      var1.register(var2, "minecraft:minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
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
      var1.register(var2, "minecraft:potion", var1x -> DSL.optionalFields("Potion", 7з.ITEM_STACK.in(var1)));
      registerEntity(var1, var2, "minecraft:rabbit");
      registerEntity(var1, var2, "minecraft:sheep");
      registerEntity(var1, var2, "minecraft:shulker");
      var1.registerSimple(var2, "minecraft:shulker_bullet");
      registerEntity(var1, var2, "minecraft:silverfish");
      registerEntity(var1, var2, "minecraft:skeleton");
      var1.register(var2, "minecraft:skeleton_horse", var1x -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:slime");
      var1.registerSimple(var2, "minecraft:small_fireball");
      var1.registerSimple(var2, "minecraft:snowball");
      registerEntity(var1, var2, "minecraft:snowman");
      var1.register(var2, "minecraft:spawner_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1), 7з.UNTAGGED_SPAWNER.in(var1)));
      var1.register(var2, "minecraft:spectral_arrow", var1x -> DSL.optionalFields("inBlockState", 7з.BLOCK_STATE.in(var1)));
      registerEntity(var1, var2, "minecraft:spider");
      registerEntity(var1, var2, "minecraft:squid");
      registerEntity(var1, var2, "minecraft:stray");
      var1.registerSimple(var2, "minecraft:tnt");
      var1.register(var2, "minecraft:tnt_minecart", var1x -> DSL.optionalFields("DisplayState", 7з.BLOCK_STATE.in(var1)));
      registerEntity(var1, var2, "minecraft:vex");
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
      registerEntity(var1, var2, "minecraft:vindication_illager");
      registerEntity(var1, var2, "minecraft:witch");
      registerEntity(var1, var2, "minecraft:wither");
      registerEntity(var1, var2, "minecraft:wither_skeleton");
      var1.registerSimple(var2, "minecraft:wither_skull");
      registerEntity(var1, var2, "minecraft:wolf");
      var1.registerSimple(var2, "minecraft:xp_bottle");
      var1.registerSimple(var2, "minecraft:xp_orb");
      registerEntity(var1, var2, "minecraft:zombie");
      var1.register(var2, "minecraft:zombie_horse", var1x -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      registerEntity(var1, var2, "minecraft:zombie_pigman");
      registerEntity(var1, var2, "minecraft:zombie_villager");
      return var2;
   }

   public Map registerBlockEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      registerInventory(var1, var2, "minecraft:furnace");
      registerInventory(var1, var2, "minecraft:chest");
      registerInventory(var1, var2, "minecraft:trapped_chest");
      var1.registerSimple(var2, "minecraft:ender_chest");
      var1.register(var2, "minecraft:jukebox", var1x -> DSL.optionalFields("RecordItem", 7з.ITEM_STACK.in(var1)));
      registerInventory(var1, var2, "minecraft:dispenser");
      registerInventory(var1, var2, "minecraft:dropper");
      var1.registerSimple(var2, "minecraft:sign");
      var1.register(var2, "minecraft:mob_spawner", var1x -> 7з.UNTAGGED_SPAWNER.in(var1));
      var1.register(var2, "minecraft:piston", var1x -> DSL.optionalFields("blockState", 7з.BLOCK_STATE.in(var1)));
      registerInventory(var1, var2, "minecraft:brewing_stand");
      var1.registerSimple(var2, "minecraft:enchanting_table");
      var1.registerSimple(var2, "minecraft:end_portal");
      var1.registerSimple(var2, "minecraft:beacon");
      var1.registerSimple(var2, "minecraft:skull");
      var1.registerSimple(var2, "minecraft:daylight_detector");
      registerInventory(var1, var2, "minecraft:hopper");
      var1.registerSimple(var2, "minecraft:comparator");
      var1.registerSimple(var2, "minecraft:banner");
      var1.registerSimple(var2, "minecraft:structure_block");
      var1.registerSimple(var2, "minecraft:end_gateway");
      var1.registerSimple(var2, "minecraft:command_block");
      registerInventory(var1, var2, "minecraft:shulker_box");
      var1.registerSimple(var2, "minecraft:bed");
      return var2;
   }

   public Ш衣(int var1, Schema var2) {
      super(var1, var2);
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      var1.registerType(false, 7з.LEVEL, DSL::remainder);
      var1.registerType(false, 7з.RECIPE, () -> DSL.constType(func_233457_a_()));
      var1.registerType(
         false,
         7з.PLAYER,
         () -> DSL.optionalFields(
               "RootVehicle",
               DSL.optionalFields("Entity", 7з.ENTITY_TYPE.in(var1)),
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "EnderItems",
               DSL.list(7з.ITEM_STACK.in(var1)),
               DSL.optionalFields(
                  "ShoulderEntityLeft",
                  7з.ENTITY_TYPE.in(var1),
                  "ShoulderEntityRight",
                  7з.ENTITY_TYPE.in(var1),
                  "recipeBook",
                  DSL.optionalFields("recipes", DSL.list(7з.RECIPE.in(var1)), "toBeDisplayed", DSL.list(7з.RECIPE.in(var1)))
               )
            )
      );
      var1.registerType(
         false,
         7з.CHUNK,
         () -> DSL.fields(
               "Level",
               DSL.optionalFields(
                  "Entities",
                  DSL.list(7з.ENTITY_TYPE.in(var1)),
                  "TileEntities",
                  DSL.list(7з.BLOCK_ENTITY.in(var1)),
                  "TileTicks",
                  DSL.list(DSL.fields("i", 7з.BLOCK_NAME.in(var1))),
                  "Sections",
                  DSL.list(DSL.optionalFields("Palette", DSL.list(7з.BLOCK_STATE.in(var1))))
               )
            )
      );
      var1.registerType(true, 7з.BLOCK_ENTITY, () -> DSL.taggedChoiceLazy("id", func_233457_a_(), var3));
      var1.registerType(true, 7з.ENTITY_TYPE, () -> DSL.optionalFields("Passengers", DSL.list(7з.ENTITY_TYPE.in(var1)), 7з.ENTITY.in(var1)));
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
               弟1.field_206597_b,
               HookFunction.IDENTITY
            )
      );
      var1.registerType(false, 7з.HOTBAR, () -> DSL.compoundList(DSL.list(7з.ITEM_STACK.in(var1))));
      var1.registerType(false, 7з.OPTIONS, DSL::remainder);
      var1.registerType(
         false,
         7з.STRUCTURE,
         () -> DSL.optionalFields(
               "entities",
               DSL.list(DSL.optionalFields("nbt", 7з.ENTITY_TYPE.in(var1))),
               "blocks",
               DSL.list(DSL.optionalFields("nbt", 7з.BLOCK_ENTITY.in(var1))),
               "palette",
               DSL.list(7з.BLOCK_STATE.in(var1))
            )
      );
      var1.registerType(false, 7з.BLOCK_NAME, () -> DSL.constType(func_233457_a_()));
      var1.registerType(false, 7з.ITEM_NAME, () -> DSL.constType(func_233457_a_()));
      var1.registerType(false, 7з.BLOCK_STATE, DSL::remainder);
      Supplier var4 = () -> DSL.compoundList(7з.ITEM_NAME.in(var1), DSL.constType(DSL.intType()));
      var1.registerType(
         false,
         7з.STATS,
         () -> DSL.optionalFields(
               "stats",
               DSL.optionalFields(
                  "minecraft:mined",
                  DSL.compoundList(7з.BLOCK_NAME.in(var1), DSL.constType(DSL.intType())),
                  "minecraft:crafted",
                  (TypeTemplate)var4.get(),
                  "minecraft:used",
                  (TypeTemplate)var4.get(),
                  "minecraft:broken",
                  (TypeTemplate)var4.get(),
                  "minecraft:picked_up",
                  (TypeTemplate)var4.get(),
                  DSL.optionalFields(
                     "minecraft:dropped",
                     (TypeTemplate)var4.get(),
                     "minecraft:killed",
                     DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.intType())),
                     "minecraft:killed_by",
                     DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.intType())),
                     "minecraft:custom",
                     DSL.compoundList(DSL.constType(func_233457_a_()), DSL.constType(DSL.intType()))
                  )
               )
            )
      );
      var1.registerType(
         false,
         7з.SAVED_DATA,
         () -> DSL.optionalFields(
               "data",
               DSL.optionalFields(
                  "Features",
                  DSL.compoundList(7з.STRUCTURE_FEATURE.in(var1)),
                  "Objectives",
                  DSL.list(7з.OBJECTIVE.in(var1)),
                  "Teams",
                  DSL.list(7з.TEAM.in(var1))
               )
            )
      );
      var1.registerType(
         false,
         7з.STRUCTURE_FEATURE,
         () -> DSL.optionalFields(
               "Children",
               DSL.list(
                  DSL.optionalFields("CA", 7з.BLOCK_STATE.in(var1), "CB", 7з.BLOCK_STATE.in(var1), "CC", 7з.BLOCK_STATE.in(var1), "CD", 7з.BLOCK_STATE.in(var1))
               )
            )
      );
      var1.registerType(false, 7з.OBJECTIVE, DSL::remainder);
      var1.registerType(false, 7з.TEAM, DSL::remainder);
      var1.registerType(
         true,
         7з.UNTAGGED_SPAWNER,
         () -> DSL.optionalFields("SpawnPotentials", DSL.list(DSL.fields("Entity", 7з.ENTITY_TYPE.in(var1))), "SpawnData", 7з.ENTITY_TYPE.in(var1))
      );
      var1.registerType(
         false,
         7з.ADVANCEMENTS,
         () -> DSL.optionalFields(
               "minecraft:adventure/adventuring_time",
               DSL.optionalFields("criteria", DSL.compoundList(7з.BIOME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:adventure/kill_a_mob",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:adventure/kill_all_mobs",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string()))),
               "minecraft:husbandry/bred_all_animals",
               DSL.optionalFields("criteria", DSL.compoundList(7з.ENTITY_NAME.in(var1), DSL.constType(DSL.string())))
            )
      );
      var1.registerType(false, 7з.BIOME, () -> DSL.constType(func_233457_a_()));
      var1.registerType(false, 7з.ENTITY_NAME, () -> DSL.constType(func_233457_a_()));
      var1.registerType(false, 7з.POI_CHUNK, DSL::remainder);
      var1.registerType(true, 7з.WORLD_GEN_SETTINGS, DSL::remainder);
   }
}
