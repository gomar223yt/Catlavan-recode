package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Map;
import java.util.function.BiFunction;

public class Еп extends Schema implements BiFunction {
   protected static void registerEntity(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> equipment(var0));
   }

   public Еп(int var1, Schema var2) {
      super(var1, var2);
   }

   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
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
      var1.registerType(false, 7з.BLOCK_STATE, DSL::remainder);
   }

   protected static TypeTemplate equipment(Schema var0) {
      return DSL.optionalFields("ArmorItems", DSL.list(7з.ITEM_STACK.in(var0)), "HandItems", DSL.list(7з.ITEM_STACK.in(var0)));
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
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
      registerEntity(var1, var2, "Shulker");
      var1.registerSimple(var2, "AreaEffectCloud");
      var1.registerSimple(var2, "ShulkerBullet");
      return var2;
   }
}
