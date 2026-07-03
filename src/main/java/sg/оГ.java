package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class оГ extends Schema implements BiFunction {
   Map field_206647_b;
   static HookFunction field_206648_c;

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(false, 7з.BLOCK_ENTITY, () -> DSL.taggedChoiceLazy("id", СГ.func_233457_a_(), var3));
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
               field_206648_c,
               HookFunction.IDENTITY
            )
      );
   }

   public static void ЛЗ() {
      field_206647_b = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         var0.put("minecraft:furnace", "minecraft:furnace");
         var0.put("minecraft:lit_furnace", "minecraft:furnace");
         var0.put("minecraft:chest", "minecraft:chest");
         var0.put("minecraft:trapped_chest", "minecraft:chest");
         var0.put("minecraft:ender_chest", "minecraft:ender_chest");
         var0.put("minecraft:jukebox", "minecraft:jukebox");
         var0.put("minecraft:dispenser", "minecraft:dispenser");
         var0.put("minecraft:dropper", "minecraft:dropper");
         var0.put("minecraft:sign", "minecraft:sign");
         var0.put("minecraft:mob_spawner", "minecraft:mob_spawner");
         var0.put("minecraft:noteblock", "minecraft:noteblock");
         var0.put("minecraft:brewing_stand", "minecraft:brewing_stand");
         var0.put("minecraft:enhanting_table", "minecraft:enchanting_table");
         var0.put("minecraft:command_block", "minecraft:command_block");
         var0.put("minecraft:beacon", "minecraft:beacon");
         var0.put("minecraft:skull", "minecraft:skull");
         var0.put("minecraft:daylight_detector", "minecraft:daylight_detector");
         var0.put("minecraft:hopper", "minecraft:hopper");
         var0.put("minecraft:banner", "minecraft:banner");
         var0.put("minecraft:flower_pot", "minecraft:flower_pot");
         var0.put("minecraft:repeating_command_block", "minecraft:command_block");
         var0.put("minecraft:chain_command_block", "minecraft:command_block");
         var0.put("minecraft:shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:white_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:orange_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:magenta_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:light_blue_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:yellow_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:lime_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:pink_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:gray_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:silver_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:cyan_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:purple_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:blue_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:brown_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:green_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:red_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:black_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:bed", "minecraft:bed");
         var0.put("minecraft:light_gray_shulker_box", "minecraft:shulker_box");
         var0.put("minecraft:banner", "minecraft:banner");
         var0.put("minecraft:white_banner", "minecraft:banner");
         var0.put("minecraft:orange_banner", "minecraft:banner");
         var0.put("minecraft:magenta_banner", "minecraft:banner");
         var0.put("minecraft:light_blue_banner", "minecraft:banner");
         var0.put("minecraft:yellow_banner", "minecraft:banner");
         var0.put("minecraft:lime_banner", "minecraft:banner");
         var0.put("minecraft:pink_banner", "minecraft:banner");
         var0.put("minecraft:gray_banner", "minecraft:banner");
         var0.put("minecraft:silver_banner", "minecraft:banner");
         var0.put("minecraft:cyan_banner", "minecraft:banner");
         var0.put("minecraft:purple_banner", "minecraft:banner");
         var0.put("minecraft:blue_banner", "minecraft:banner");
         var0.put("minecraft:brown_banner", "minecraft:banner");
         var0.put("minecraft:green_banner", "minecraft:banner");
         var0.put("minecraft:red_banner", "minecraft:banner");
         var0.put("minecraft:black_banner", "minecraft:banner");
         var0.put("minecraft:standing_sign", "minecraft:sign");
         var0.put("minecraft:wall_sign", "minecraft:sign");
         var0.put("minecraft:piston_head", "minecraft:piston");
         var0.put("minecraft:daylight_detector_inverted", "minecraft:daylight_detector");
         var0.put("minecraft:unpowered_comparator", "minecraft:comparator");
         var0.put("minecraft:powered_comparator", "minecraft:comparator");
         var0.put("minecraft:wall_banner", "minecraft:banner");
         var0.put("minecraft:standing_banner", "minecraft:banner");
         var0.put("minecraft:structure_block", "minecraft:structure_block");
         var0.put("minecraft:end_portal", "minecraft:end_portal");
         var0.put("minecraft:end_gateway", "minecraft:end_gateway");
         var0.put("minecraft:sign", "minecraft:sign");
         var0.put("minecraft:shield", "minecraft:banner");
      });
      field_206648_c = new бП();
   }

   public Type getChoiceType(TypeReference var1, String var2) {
      return Objects.equals(var1.typeName(), 7з.BLOCK_ENTITY.typeName())
         ? super.getChoiceType(var1, СГ.ensureNamespaced(var2))
         : super.getChoiceType(var1, var2);
   }

   protected static void registerInventory(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }

   public Map registerBlockEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      registerInventory(var1, var2, "minecraft:furnace");
      registerInventory(var1, var2, "minecraft:chest");
      var1.registerSimple(var2, "minecraft:ender_chest");
      var1.register(var2, "minecraft:jukebox", var1x -> DSL.optionalFields("RecordItem", 7з.ITEM_STACK.in(var1)));
      registerInventory(var1, var2, "minecraft:dispenser");
      registerInventory(var1, var2, "minecraft:dropper");
      var1.registerSimple(var2, "minecraft:sign");
      var1.register(var2, "minecraft:mob_spawner", var1x -> 7з.UNTAGGED_SPAWNER.in(var1));
      var1.registerSimple(var2, "minecraft:noteblock");
      var1.registerSimple(var2, "minecraft:piston");
      registerInventory(var1, var2, "minecraft:brewing_stand");
      var1.registerSimple(var2, "minecraft:enchanting_table");
      var1.registerSimple(var2, "minecraft:end_portal");
      var1.registerSimple(var2, "minecraft:beacon");
      var1.registerSimple(var2, "minecraft:skull");
      var1.registerSimple(var2, "minecraft:daylight_detector");
      registerInventory(var1, var2, "minecraft:hopper");
      var1.registerSimple(var2, "minecraft:comparator");
      var1.register(var2, "minecraft:flower_pot", var1x -> DSL.optionalFields("Item", DSL.or(DSL.constType(DSL.intType()), 7з.ITEM_NAME.in(var1))));
      var1.registerSimple(var2, "minecraft:banner");
      var1.registerSimple(var2, "minecraft:structure_block");
      var1.registerSimple(var2, "minecraft:end_gateway");
      var1.registerSimple(var2, "minecraft:command_block");
      return var2;
   }

   public оГ(int var1, Schema var2) {
      super(var1, var2);
   }
}
