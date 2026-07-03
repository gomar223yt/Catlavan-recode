package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.serialization.Dynamic;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 8Ы extends Schema implements BiFunction {
   Logger LOGGER;
   Map field_206693_d;
   static HookFunction field_206691_b;

   protected static void registerMinecart(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var0)));
   }

   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> equipment(var0));
   }

   public Map registerBlockEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      registerInventory(var1, var2, "Furnace");
      registerInventory(var1, var2, "Chest");
      var1.registerSimple(var2, "EnderChest");
      var1.register(var2, "RecordPlayer", var1x -> DSL.optionalFields("RecordItem", 7з.ITEM_STACK.in(var1)));
      registerInventory(var1, var2, "Trap");
      registerInventory(var1, var2, "Dropper");
      var1.registerSimple(var2, "Sign");
      var1.register(var2, "MobSpawner", var1x -> 7з.UNTAGGED_SPAWNER.in(var1));
      var1.registerSimple(var2, "Music");
      var1.registerSimple(var2, "Piston");
      registerInventory(var1, var2, "Cauldron");
      var1.registerSimple(var2, "EnchantTable");
      var1.registerSimple(var2, "Airportal");
      var1.registerSimple(var2, "Control");
      var1.registerSimple(var2, "Beacon");
      var1.registerSimple(var2, "Skull");
      var1.registerSimple(var2, "DLDetector");
      registerInventory(var1, var2, "Hopper");
      var1.registerSimple(var2, "Comparator");
      var1.register(var2, "FlowerPot", var1x -> DSL.optionalFields("Item", DSL.or(DSL.constType(DSL.intType()), 7з.ITEM_NAME.in(var1))));
      var1.registerSimple(var2, "Banner");
      var1.registerSimple(var2, "Structure");
      var1.registerSimple(var2, "EndGateway");
      return var2;
   }

   protected static void registerThrowableProjectile(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var0)));
   }

   public static void л衣р() {
      LOGGER = LogManager.getLogger();
      field_206693_d = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         var0.put("minecraft:furnace", "Furnace");
         var0.put("minecraft:lit_furnace", "Furnace");
         var0.put("minecraft:chest", "Chest");
         var0.put("minecraft:trapped_chest", "Chest");
         var0.put("minecraft:ender_chest", "EnderChest");
         var0.put("minecraft:jukebox", "RecordPlayer");
         var0.put("minecraft:dispenser", "Trap");
         var0.put("minecraft:dropper", "Dropper");
         var0.put("minecraft:sign", "Sign");
         var0.put("minecraft:mob_spawner", "MobSpawner");
         var0.put("minecraft:noteblock", "Music");
         var0.put("minecraft:brewing_stand", "Cauldron");
         var0.put("minecraft:enhanting_table", "EnchantTable");
         var0.put("minecraft:command_block", "CommandBlock");
         var0.put("minecraft:beacon", "Beacon");
         var0.put("minecraft:skull", "Skull");
         var0.put("minecraft:daylight_detector", "DLDetector");
         var0.put("minecraft:hopper", "Hopper");
         var0.put("minecraft:banner", "Banner");
         var0.put("minecraft:flower_pot", "FlowerPot");
         var0.put("minecraft:repeating_command_block", "CommandBlock");
         var0.put("minecraft:chain_command_block", "CommandBlock");
         var0.put("minecraft:standing_sign", "Sign");
         var0.put("minecraft:wall_sign", "Sign");
         var0.put("minecraft:piston_head", "Piston");
         var0.put("minecraft:daylight_detector_inverted", "DLDetector");
         var0.put("minecraft:unpowered_comparator", "Comparator");
         var0.put("minecraft:powered_comparator", "Comparator");
         var0.put("minecraft:wall_banner", "Banner");
         var0.put("minecraft:standing_banner", "Banner");
         var0.put("minecraft:structure_block", "Structure");
         var0.put("minecraft:end_portal", "Airportal");
         var0.put("minecraft:end_gateway", "EndGateway");
         var0.put("minecraft:shield", "Banner");
      });
      field_206691_b = new зн();
   }

   public _Ы/* $VF was: 8Ы*/(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      HashMap var2 = Maps.newHashMap();
      var1.register(var2, "Item", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "XPOrb");
      registerThrowableProjectile(var1, var2, "ThrownEgg");
      var1.registerSimple(var2, "LeashKnot");
      var1.registerSimple(var2, "Painting");
      var1.register(var2, "Arrow", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1)));
      var1.register(var2, "TippedArrow", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1)));
      var1.register(var2, "SpectralArrow", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1)));
      registerThrowableProjectile(var1, var2, "Snowball");
      registerThrowableProjectile(var1, var2, "Fireball");
      registerThrowableProjectile(var1, var2, "SmallFireball");
      registerThrowableProjectile(var1, var2, "ThrownEnderpearl");
      var1.registerSimple(var2, "EyeOfEnderSignal");
      var1.register(var2, "ThrownPotion", var1x -> DSL.optionalFields("inTile", 7з.BLOCK_NAME.in(var1), "Potion", 7з.ITEM_STACK.in(var1)));
      registerThrowableProjectile(var1, var2, "ThrownExpBottle");
      var1.register(var2, "ItemFrame", var1x -> DSL.optionalFields("Item", 7з.ITEM_STACK.in(var1)));
      registerThrowableProjectile(var1, var2, "WitherSkull");
      var1.registerSimple(var2, "PrimedTnt");
      var1.register(var2, "FallingSand", var1x -> DSL.optionalFields("Block", 7з.BLOCK_NAME.in(var1), "TileEntityData", 7з.BLOCK_ENTITY.in(var1)));
      var1.register(var2, "FireworksRocketEntity", var1x -> DSL.optionalFields("FireworksItem", 7з.ITEM_STACK.in(var1)));
      var1.registerSimple(var2, "Boat");
      var1.register(var2, "Minecart", () -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1))));
      registerMinecart(var1, var2, "MinecartRideable");
      var1.register(var2, "MinecartChest", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1))));
      registerMinecart(var1, var2, "MinecartFurnace");
      registerMinecart(var1, var2, "MinecartTNT");
      var1.register(var2, "MinecartSpawner", () -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), 7з.UNTAGGED_SPAWNER.in(var1)));
      var1.register(var2, "MinecartHopper", var1x -> DSL.optionalFields("DisplayTile", 7з.BLOCK_NAME.in(var1), "Items", DSL.list(7з.ITEM_STACK.in(var1))));
      registerMinecart(var1, var2, "MinecartCommandBlock");
      registerEntity(var1, var2, "ArmorStand");
      registerEntity(var1, var2, "Creeper");
      registerEntity(var1, var2, "Skeleton");
      registerEntity(var1, var2, "Spider");
      registerEntity(var1, var2, "Giant");
      registerEntity(var1, var2, "Zombie");
      registerEntity(var1, var2, "Slime");
      registerEntity(var1, var2, "Ghast");
      registerEntity(var1, var2, "PigZombie");
      var1.register(var2, "Enderman", var1x -> DSL.optionalFields("carried", 7з.BLOCK_NAME.in(var1), equipment(var1)));
      registerEntity(var1, var2, "CaveSpider");
      registerEntity(var1, var2, "Silverfish");
      registerEntity(var1, var2, "Blaze");
      registerEntity(var1, var2, "LavaSlime");
      registerEntity(var1, var2, "EnderDragon");
      registerEntity(var1, var2, "WitherBoss");
      registerEntity(var1, var2, "Bat");
      registerEntity(var1, var2, "Witch");
      registerEntity(var1, var2, "Endermite");
      registerEntity(var1, var2, "Guardian");
      registerEntity(var1, var2, "Pig");
      registerEntity(var1, var2, "Sheep");
      registerEntity(var1, var2, "Cow");
      registerEntity(var1, var2, "Chicken");
      registerEntity(var1, var2, "Squid");
      registerEntity(var1, var2, "Wolf");
      registerEntity(var1, var2, "MushroomCow");
      registerEntity(var1, var2, "SnowMan");
      registerEntity(var1, var2, "Ozelot");
      registerEntity(var1, var2, "VillagerGolem");
      var1.register(
         var2,
         "EntityHorse",
         var1x -> DSL.optionalFields(
               "Items", DSL.list(7з.ITEM_STACK.in(var1)), "ArmorItem", 7з.ITEM_STACK.in(var1), "SaddleItem", 7з.ITEM_STACK.in(var1), equipment(var1)
            )
      );
      registerEntity(var1, var2, "Rabbit");
      var1.register(
         var2,
         "Villager",
         var1x -> DSL.optionalFields(
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "Offers",
               DSL.optionalFields(
                  "Recipes", DSL.list(DSL.optionalFields("buy", 7з.ITEM_STACK.in(var1), "buyB", 7з.ITEM_STACK.in(var1), "sell", 7з.ITEM_STACK.in(var1)))
               ),
               equipment(var1)
            )
      );
      var1.registerSimple(var2, "EnderCrystal");
      var1.registerSimple(var2, "AreaEffectCloud");
      var1.registerSimple(var2, "ShulkerBullet");
      registerEntity(var1, var2, "Shulker");
      return var2;
   }

   protected static TypeTemplate equipment(Schema var0) {
      return DSL.optionalFields("Equipment", DSL.list(7з.ITEM_STACK.in(var0)));
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      var1.registerType(false, 7з.LEVEL, DSL::remainder);
      var1.registerType(
         false, 7з.PLAYER, () -> DSL.optionalFields("Inventory", DSL.list(7з.ITEM_STACK.in(var1)), "EnderItems", DSL.list(7з.ITEM_STACK.in(var1)))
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
                  DSL.list(DSL.fields("i", 7з.BLOCK_NAME.in(var1)))
               )
            )
      );
      var1.registerType(true, 7з.BLOCK_ENTITY, () -> DSL.taggedChoiceLazy("id", DSL.string(), var3));
      var1.registerType(true, 7з.ENTITY_TYPE, () -> DSL.optionalFields("Riding", 7з.ENTITY_TYPE.in(var1), 7з.ENTITY.in(var1)));
      var1.registerType(false, 7з.ENTITY_NAME, () -> DSL.constType(СГ.func_233457_a_()));
      var1.registerType(true, 7з.ENTITY, () -> DSL.taggedChoiceLazy("id", DSL.string(), var2));
      var1.registerType(
         true,
         7з.ITEM_STACK,
         () -> DSL.hook(
               DSL.optionalFields(
                  "id",
                  DSL.or(DSL.constType(DSL.intType()), 7з.ITEM_NAME.in(var1)),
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
               field_206691_b,
               HookFunction.IDENTITY
            )
      );
      var1.registerType(false, 7з.OPTIONS, DSL::remainder);
      var1.registerType(false, 7з.BLOCK_NAME, () -> DSL.or(DSL.constType(DSL.intType()), DSL.constType(СГ.func_233457_a_())));
      var1.registerType(false, 7з.ITEM_NAME, () -> DSL.constType(СГ.func_233457_a_()));
      var1.registerType(false, 7з.STATS, DSL::remainder);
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
      var1.registerType(false, 7з.STRUCTURE_FEATURE, DSL::remainder);
      var1.registerType(false, 7з.OBJECTIVE, DSL::remainder);
      var1.registerType(false, 7з.TEAM, DSL::remainder);
      var1.registerType(true, 7з.UNTAGGED_SPAWNER, DSL::remainder);
      var1.registerType(false, 7з.POI_CHUNK, DSL::remainder);
      var1.registerType(true, 7з.WORLD_GEN_SETTINGS, DSL::remainder);
   }

   protected static Object func_209869_a(Dynamic var0, Map var1, String var2) {
      return var0.update("tag", var3 -> var3.update("BlockEntityTag", var2xx -> {
            String var3x = var0.get("id").asString("");
            String var4 = (String)var1.get(СГ.ensureNamespaced(var3x));
            if (var4 == null) {
               LOGGER.warn("Unable to resolve BlockEntity for ItemStack: {}", var3x);
               return var2xx;
            } else {
               return var2xx.set("id", var0.createString(var4));
            }
         }).update("EntityTag", var2xx -> {
            String var3x = var0.get("id").asString("");
            return Objects.equals(СГ.ensureNamespaced(var3x), "minecraft:armor_stand") ? var2xx.set("id", var0.createString(var2)) : var2xx;
         })).getValue();
   }

   protected static void registerInventory(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var0))));
   }
}
