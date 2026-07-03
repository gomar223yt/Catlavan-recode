package sg;

import java.util.function.BiFunction;

public class Жй implements BiFunction {
   static BiFunction IDENTITY;
   ъш SET_COUNT;
   ъш ENCHANT_WITH_LEVELS;
   ъш ENCHANT_RANDOMLY;
   ъш SET_NBT;
   ъш FURNACE_SMELT;
   ъш LOOTING_ENCHANT;
   ъш SET_DAMAGE;
   ъш SET_ATTRIBUTES;
   ъш SET_NAME;
   ъш EXPLORATION_MAP;
   ъш SET_STEW_EFFECT;
   ъш COPY_NAME;
   ъш SET_CONTENTS;
   ъш LIMIT_COUNT;
   ъш APPLY_BONUS;
   ъш SET_LOOT_TABLE;
   ъш EXPLOSION_DECAY;
   ъш SET_LORE;
   ъш FILL_PLAYER_HEAD;
   ъш COPY_NBT;
   ъш COPY_STATE;

   private static ъш func_237451_a_(String var0, 弟5 var1) {
      return (ъш)2У.register(2У.LOOT_FUNCTION_TYPE, new до(var0), new ъш(var1));
   }

   public static Object func_237450_a_() {
      return юН.getLootTypeRegistryWrapper(2У.LOOT_FUNCTION_TYPE, "function", "function", Р西::getFunctionType).getSerializer();
   }

   public static BiFunction combine(BiFunction[] var0) {
      switch (var0.length) {
         case 0:
            return IDENTITY;
         case 1:
            return var0[0];
         case 2:
            BiFunction var1 = var0[0];
            BiFunction var2 = var0[1];
            return (var2x, var3) -> (мЕ)var2.apply((мЕ)var1.apply(var2x, var3), var3);
         default:
            return (var1x, var2x) -> {
               for (BiFunction var6 : var0) {
                  var1x = (мЕ)var6.apply(var1x, var2x);
               }

               return var1x;
            };
      }
   }

   public static void КС() {
      IDENTITY = (var0, var1) -> var0;
      SET_COUNT = func_237451_a_("set_count", new Яя());
      ENCHANT_WITH_LEVELS = func_237451_a_("enchant_with_levels", new ЛК());
      ENCHANT_RANDOMLY = func_237451_a_("enchant_randomly", new нк());
      SET_NBT = func_237451_a_("set_nbt", new ПХ());
      FURNACE_SMELT = func_237451_a_("furnace_smelt", new щг());
      LOOTING_ENCHANT = func_237451_a_("looting_enchant", new ЬI());
      SET_DAMAGE = func_237451_a_("set_damage", new lУ());
      SET_ATTRIBUTES = func_237451_a_("set_attributes", new 8й());
      SET_NAME = func_237451_a_("set_name", new ЛЭ());
      EXPLORATION_MAP = func_237451_a_("exploration_map", new ЫС());
      SET_STEW_EFFECT = func_237451_a_("set_stew_effect", new ип());
      COPY_NAME = func_237451_a_("copy_name", new РВ());
      SET_CONTENTS = func_237451_a_("set_contents", new 必ц());
      LIMIT_COUNT = func_237451_a_("limit_count", new ЙИ());
      APPLY_BONUS = func_237451_a_("apply_bonus", new хК());
      SET_LOOT_TABLE = func_237451_a_("set_loot_table", new Н诶());
      EXPLOSION_DECAY = func_237451_a_("explosion_decay", new к诶());
      SET_LORE = func_237451_a_("set_lore", new щР());
      FILL_PLAYER_HEAD = func_237451_a_("fill_player_head", new зо());
      COPY_NBT = func_237451_a_("copy_nbt", new ъ0());
      COPY_STATE = func_237451_a_("copy_state", new ло());
   }
}
