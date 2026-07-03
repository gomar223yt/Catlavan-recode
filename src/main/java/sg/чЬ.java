package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class чЬ implements Consumer {
   Logger LOGGER;
   static Map VANILLA_ATTRIBUTES;

   public static void validateEntityAttributes() {
      2У.ENTITY_TYPE
         .stream()
         .filter(var0 -> var0.getClassification() != вЦ.MISC)
         .filter(var0 -> !doesEntityHaveAttributes(var0))
         .map(2У.ENTITY_TYPE::getKey)
         .forEach(var0 -> {
            if (Тщ.developmentMode) {
               throw new IllegalStateException("Entity " + var0 + " has no attributes");
            } else {
               LOGGER.error("Entity {} has no attributes", var0);
            }
         });
   }

   public static 西0 getAttributesForEntity(1Х var0) {
      return (西0)VANILLA_ATTRIBUTES.get(var0);
   }

   public static void д4() {
      LOGGER = LogManager.getLogger();
      VANILLA_ATTRIBUTES = ImmutableMap.builder()
         .put(1Х.ARMOR_STAND, ск.registerAttributes().create())
         .put(1Х.BAT, чх.func_234175_m_().create())
         .put(1Х.BEE, 7З.func_234182_eX_().create())
         .put(1Х.BLAZE, оэ.registerAttributes().create())
         .put(1Х.CAT, _Г.func_234184_eY_().create())
         .put(1Х.CAVE_SPIDER, 弟е.registerAttributes().create())
         .put(1Х.CHICKEN, Лю.func_234187_eI_().create())
         .put(1Х.COD, яЮ.func_234176_m_().create())
         .put(1Х.COW, еМ.func_234188_eI_().create())
         .put(1Х.CREEPER, ЖЫ.registerAttributes().create())
         .put(1Х.DOLPHIN, п衣.func_234190_eK_().create())
         .put(1Х.DONKEY, 衣0.func_234234_eJ_().create())
         .put(1Х.DROWNED, ЭД.func_234342_eQ_().create())
         .put(1Х.ELDER_GUARDIAN, юм.func_234283_m_().create())
         .put(1Х.ENDERMAN, Ы6.func_234287_m_().create())
         .put(1Х.ENDERMITE, ыА.func_234288_m_().create())
         .put(1Х.ENDER_DRAGON, БЬ.registerAttributes().create())
         .put(1Х.EVOKER, Нй.func_234289_eI_().create())
         .put(1Х.FOX, ди.func_234192_eI_().create())
         .put(1Х.GHAST, Рф.func_234290_eH_().create())
         .put(1Х.GIANT, йЧ.func_234291_m_().create())
         .put(1Х.GUARDIAN, пм.func_234292_eK_().create())
         .put(1Х.HOGLIN, р5.func_234362_eI_().create())
         .put(1Х.HORSE, У6.func_234237_fg_().create())
         .put(1Х.HUSK, ЭД.func_234342_eQ_().create())
         .put(1Х.ILLUSIONER, Ь_.func_234293_eI_().create())
         .put(1Х.IRON_GOLEM, ПП.func_234200_m_().create())
         .put(1Х.LLAMA, Щг.func_234244_fu_().create())
         .put(1Х.MAGMA_CUBE, сЖ.func_234294_m_().create())
         .put(1Х.MOOSHROOM, еМ.func_234188_eI_().create())
         .put(1Х.MULE, 衣0.func_234234_eJ_().create())
         .put(1Х.OCELOT, Пк.func_234201_eI_().create())
         .put(1Х.PANDA, я弟.func_234204_eW_().create())
         .put(1Х.PARROT, юБ.func_234213_eS_().create())
         .put(1Х.PHANTOM, ЗO.func_234295_eP_().create())
         .put(1Х.PIG, Ц诶.func_234215_eI_().create())
         .put(1Х.PIGLIN, пф.func_234420_eI_().create())
         .put(1Х.field_242287_aj, 西у.func_242344_eS().create())
         .put(1Х.PILLAGER, 0й.func_234296_eI_().create())
         .put(1Х.PLAYER, М3.func_234570_el_().create())
         .put(1Х.POLAR_BEAR, lх.func_234219_eI_().create())
         .put(1Х.PUFFERFISH, яЮ.func_234176_m_().create())
         .put(1Х.RABBIT, ох.func_234224_eJ_().create())
         .put(1Х.RAVAGER, 诶у.func_234297_m_().create())
         .put(1Х.SALMON, яЮ.func_234176_m_().create())
         .put(1Х.SHEEP, ЬЖ.func_234225_eI_().create())
         .put(1Х.SHULKER, 弟к.func_234300_m_().create())
         .put(1Х.SILVERFISH, 必ж.func_234301_m_().create())
         .put(1Х.SKELETON, ЭЪ.registerAttributes().create())
         .put(1Х.SKELETON_HORSE, Ын.func_234250_eJ_().create())
         .put(1Х.SLIME, ЗO.func_234295_eP_().create())
         .put(1Х.SNOW_GOLEM, Сф.func_234226_m_().create())
         .put(1Х.SPIDER, лЦ.func_234305_eI_().create())
         .put(1Х.SQUID, СЙ.func_234227_m_().create())
         .put(1Х.STRAY, ЭЪ.registerAttributes().create())
         .put(1Х.STRIDER, ЬИ.func_234317_eK_().create())
         .put(1Х.TRADER_LLAMA, Щг.func_234244_fu_().create())
         .put(1Х.TROPICAL_FISH, яЮ.func_234176_m_().create())
         .put(1Х.TURTLE, ФИ.func_234228_eK_().create())
         .put(1Х.VEX, кш.func_234321_m_().create())
         .put(1Х.VILLAGER, йИ.registerAttributes().create())
         .put(1Х.VINDICATOR, З6.func_234322_eI_().create())
         .put(1Х.WANDERING_TRADER, 0Ф.func_233666_p_().create())
         .put(1Х.WITCH, ШН.func_234323_eI_().create())
         .put(1Х.WITHER, Вэ.registerAttributes().create())
         .put(1Х.WITHER_SKELETON, ЭЪ.registerAttributes().create())
         .put(1Х.WOLF, Уж.func_234233_eS_().create())
         .put(1Х.ZOGLIN, жЯ.func_234339_m_().create())
         .put(1Х.ZOMBIE, ЭД.func_234342_eQ_().create())
         .put(1Х.ZOMBIE_HORSE, Рг.func_234256_eJ_().create())
         .put(1Х.ZOMBIE_VILLAGER, ЭД.func_234342_eQ_().create())
         .put(1Х.ZOMBIFIED_PIGLIN, Т2.func_234352_eU_().create())
         .build();
   }

   public static boolean doesEntityHaveAttributes(1Х var0) {
      return VANILLA_ATTRIBUTES.containsKey(var0);
   }
}
