package sg;

import java.lang.constant.Constable;

public class Пъ implements Constable, Comparable {
   м2[] ARMOR_SLOTS;
   жЭ PROTECTION;
   жЭ FIRE_PROTECTION;
   жЭ FEATHER_FALLING;
   жЭ BLAST_PROTECTION;
   жЭ PROJECTILE_PROTECTION;
   жЭ RESPIRATION;
   жЭ AQUA_AFFINITY;
   жЭ THORNS;
   жЭ DEPTH_STRIDER;
   жЭ FROST_WALKER;
   жЭ BINDING_CURSE;
   жЭ SOUL_SPEED;
   жЭ SHARPNESS;
   жЭ SMITE;
   жЭ BANE_OF_ARTHROPODS;
   жЭ KNOCKBACK;
   жЭ FIRE_ASPECT;
   жЭ LOOTING;
   жЭ SWEEPING;
   жЭ EFFICIENCY;
   жЭ SILK_TOUCH;
   жЭ UNBREAKING;
   жЭ FORTUNE;
   жЭ POWER;
   жЭ PUNCH;
   жЭ FLAME;
   жЭ INFINITY;
   жЭ LUCK_OF_THE_SEA;
   жЭ LURE;
   жЭ LOYALTY;
   жЭ IMPALING;
   жЭ RIPTIDE;
   жЭ CHANNELING;
   жЭ MULTISHOT;
   жЭ QUICK_CHARGE;
   жЭ PIERCING;
   жЭ MENDING;
   жЭ VANISHING_CURSE;

   public static void 必и() {
      ARMOR_SLOTS = new м2[]{м2.HEAD, м2.CHEST, м2.LEGS, м2.FEET};
      PROTECTION = register("protection", new из(Фа.COMMON, 弟В.ALL, ARMOR_SLOTS));
      FIRE_PROTECTION = register("fire_protection", new из(Фа.UNCOMMON, 弟В.FIRE, ARMOR_SLOTS));
      FEATHER_FALLING = register("feather_falling", new из(Фа.UNCOMMON, 弟В.FALL, ARMOR_SLOTS));
      BLAST_PROTECTION = register("blast_protection", new из(Фа.RARE, 弟В.EXPLOSION, ARMOR_SLOTS));
      PROJECTILE_PROTECTION = register("projectile_protection", new из(Фа.UNCOMMON, 弟В.PROJECTILE, ARMOR_SLOTS));
      RESPIRATION = register("respiration", new в(Фа.RARE, ARMOR_SLOTS));
      AQUA_AFFINITY = register("aqua_affinity", new ЫЯ(Фа.RARE, ARMOR_SLOTS));
      THORNS = register("thorns", new Ъе(Фа.VERY_RARE, ARMOR_SLOTS));
      DEPTH_STRIDER = register("depth_strider", new Мц(Фа.RARE, ARMOR_SLOTS));
      FROST_WALKER = register("frost_walker", new чг(Фа.RARE, м2.FEET));
      BINDING_CURSE = register("binding_curse", new Жг(Фа.VERY_RARE, ARMOR_SLOTS));
      SOUL_SPEED = register("soul_speed", new Ю2(Фа.VERY_RARE, м2.FEET));
      SHARPNESS = register("sharpness", new АЮ(Фа.COMMON, 0, м2.MAINHAND));
      SMITE = register("smite", new АЮ(Фа.UNCOMMON, 1, м2.MAINHAND));
      BANE_OF_ARTHROPODS = register("bane_of_arthropods", new АЮ(Фа.UNCOMMON, 2, м2.MAINHAND));
      KNOCKBACK = register("knockback", new 弟Ц(Фа.UNCOMMON, м2.MAINHAND));
      FIRE_ASPECT = register("fire_aspect", new IВ(Фа.RARE, м2.MAINHAND));
      LOOTING = register("looting", new 5Ь(Фа.RARE, 3Ы.WEAPON, м2.MAINHAND));
      SWEEPING = register("sweeping", new тМ(Фа.RARE, м2.MAINHAND));
      EFFICIENCY = register("efficiency", new З弟(Фа.COMMON, м2.MAINHAND));
      SILK_TOUCH = register("silk_touch", new рП(Фа.VERY_RARE, м2.MAINHAND));
      UNBREAKING = register("unbreaking", new чС(Фа.UNCOMMON, м2.MAINHAND));
      FORTUNE = register("fortune", new 5Ь(Фа.RARE, 3Ы.DIGGER, м2.MAINHAND));
      POWER = register("power", new пй(Фа.COMMON, м2.MAINHAND));
      PUNCH = register("punch", new 9з(Фа.RARE, м2.MAINHAND));
      FLAME = register("flame", new Тф(Фа.RARE, м2.MAINHAND));
      INFINITY = register("infinity", new мЙ(Фа.VERY_RARE, м2.MAINHAND));
      LUCK_OF_THE_SEA = register("luck_of_the_sea", new 5Ь(Фа.RARE, 3Ы.FISHING_ROD, м2.MAINHAND));
      LURE = register("lure", new МЫ(Фа.RARE, 3Ы.FISHING_ROD, м2.MAINHAND));
      LOYALTY = register("loyalty", new Ке(Фа.UNCOMMON, м2.MAINHAND));
      IMPALING = register("impaling", new лО(Фа.RARE, м2.MAINHAND));
      RIPTIDE = register("riptide", new ьШ(Фа.RARE, м2.MAINHAND));
      CHANNELING = register("channeling", new 0о(Фа.VERY_RARE, м2.MAINHAND));
      MULTISHOT = register("multishot", new I西(Фа.RARE, м2.MAINHAND));
      QUICK_CHARGE = register("quick_charge", new Ч(Фа.UNCOMMON, м2.MAINHAND));
      PIERCING = register("piercing", new ц0(Фа.COMMON, м2.MAINHAND));
      MENDING = register("mending", new ЫЮ(Фа.RARE, м2.values()));
      VANISHING_CURSE = register("vanishing_curse", new _д(Фа.VERY_RARE, м2.values()));
   }

   private static жЭ register(String var0, жЭ var1) {
      return (жЭ)2У.register(2У.ENCHANTMENT, var0, var1);
   }
}
