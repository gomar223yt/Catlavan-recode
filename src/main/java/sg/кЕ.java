package sg;

import java.lang.constant.Constable;

public class кЕ implements Constable, Comparable {
   lЭ SPEED;
   lЭ SLOWNESS;
   lЭ HASTE;
   lЭ MINING_FATIGUE;
   lЭ STRENGTH;
   lЭ INSTANT_HEALTH;
   lЭ INSTANT_DAMAGE;
   lЭ JUMP_BOOST;
   lЭ NAUSEA;
   lЭ REGENERATION;
   lЭ RESISTANCE;
   lЭ FIRE_RESISTANCE;
   lЭ WATER_BREATHING;
   lЭ INVISIBILITY;
   lЭ BLINDNESS;
   lЭ NIGHT_VISION;
   lЭ HUNGER;
   lЭ WEAKNESS;
   lЭ POISON;
   lЭ WITHER;
   lЭ HEALTH_BOOST;
   lЭ ABSORPTION;
   lЭ SATURATION;
   lЭ GLOWING;
   lЭ LEVITATION;
   lЭ LUCK;
   lЭ UNLUCK;
   lЭ SLOW_FALLING;
   lЭ CONDUIT_POWER;
   lЭ DOLPHINS_GRACE;
   lЭ BAD_OMEN;
   lЭ HERO_OF_THE_VILLAGE;

   private static lЭ register(int var0, String var1, lЭ var2) {
      return (lЭ)2У.register(2У.EFFECTS, var0, var1, var2);
   }

   public static void ААД() {
      SPEED = register(
         1, "speed", new lЭ(АК.BENEFICIAL, 8171462).addAttributesModifier(Эч.MOVEMENT_SPEED, "91AEAA56-376B-4498-935B-2F7F68070635", 0.2F, ЭШ$西.MULTIPLY_TOTAL)
      );
      SLOWNESS = register(
         2,
         "slowness",
         new lЭ(АК.HARMFUL, 5926017).addAttributesModifier(Эч.MOVEMENT_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890", -0.15F, ЭШ$西.MULTIPLY_TOTAL)
      );
      HASTE = register(
         3, "haste", new lЭ(АК.BENEFICIAL, 14270531).addAttributesModifier(Эч.ATTACK_SPEED, "AF8B6E3F-3328-4C0A-AA36-5BA2BB9DBEF3", 0.1F, ЭШ$西.MULTIPLY_TOTAL)
      );
      MINING_FATIGUE = register(
         4,
         "mining_fatigue",
         new lЭ(АК.HARMFUL, 4866583).addAttributesModifier(Эч.ATTACK_SPEED, "55FCED67-E92A-486E-9800-B47F202C4386", -0.1F, ЭШ$西.MULTIPLY_TOTAL)
      );
      STRENGTH = register(
         5, "strength", new Мо(АК.BENEFICIAL, 9643043, 3.0).addAttributesModifier(Эч.ATTACK_DAMAGE, "648D7064-6A60-4F59-8ABE-C2C23A6DD7A9", 0.0, ЭШ$西.ADDITION)
      );
      INSTANT_HEALTH = register(6, "instant_health", new ДЛ(АК.BENEFICIAL, 16262179));
      INSTANT_DAMAGE = register(7, "instant_damage", new ДЛ(АК.HARMFUL, 4393481));
      JUMP_BOOST = register(8, "jump_boost", new lЭ(АК.BENEFICIAL, 2293580));
      NAUSEA = register(9, "nausea", new lЭ(АК.HARMFUL, 5578058));
      REGENERATION = register(10, "regeneration", new lЭ(АК.BENEFICIAL, 13458603));
      RESISTANCE = register(11, "resistance", new lЭ(АК.BENEFICIAL, 10044730));
      FIRE_RESISTANCE = register(12, "fire_resistance", new lЭ(АК.BENEFICIAL, 14981690));
      WATER_BREATHING = register(13, "water_breathing", new lЭ(АК.BENEFICIAL, 3035801));
      INVISIBILITY = register(14, "invisibility", new lЭ(АК.BENEFICIAL, 8356754));
      BLINDNESS = register(15, "blindness", new lЭ(АК.HARMFUL, 2039587));
      NIGHT_VISION = register(16, "night_vision", new lЭ(АК.BENEFICIAL, 2039713));
      HUNGER = register(17, "hunger", new lЭ(АК.HARMFUL, 5797459));
      WEAKNESS = register(
         18, "weakness", new Мо(АК.HARMFUL, 4738376, -4.0).addAttributesModifier(Эч.ATTACK_DAMAGE, "22653B89-116E-49DC-9B6B-9971489B5BE5", 0.0, ЭШ$西.ADDITION)
      );
      POISON = register(19, "poison", new lЭ(АК.HARMFUL, 5149489));
      WITHER = register(20, "wither", new lЭ(АК.HARMFUL, 3484199));
      HEALTH_BOOST = register(
         21, "health_boost", new ф4(АК.BENEFICIAL, 16284963).addAttributesModifier(Эч.MAX_HEALTH, "5D6F0BA2-1186-46AC-B896-C61C5CEE99CC", 4.0, ЭШ$西.ADDITION)
      );
      ABSORPTION = register(22, "absorption", new вУ(АК.BENEFICIAL, 2445989));
      SATURATION = register(23, "saturation", new ДЛ(АК.BENEFICIAL, 16262179));
      GLOWING = register(24, "glowing", new lЭ(АК.NEUTRAL, 9740385));
      LEVITATION = register(25, "levitation", new lЭ(АК.HARMFUL, 13565951));
      LUCK = register(26, "luck", new lЭ(АК.BENEFICIAL, 3381504).addAttributesModifier(Эч.LUCK, "03C3C89D-7037-4B42-869F-B146BCB64D2E", 1.0, ЭШ$西.ADDITION));
      UNLUCK = register(27, "unluck", new lЭ(АК.HARMFUL, 12624973).addAttributesModifier(Эч.LUCK, "CC5AF142-2BD2-4215-B636-2605AED11727", -1.0, ЭШ$西.ADDITION));
      SLOW_FALLING = register(28, "slow_falling", new lЭ(АК.BENEFICIAL, 16773073));
      CONDUIT_POWER = register(29, "conduit_power", new lЭ(АК.BENEFICIAL, 1950417));
      DOLPHINS_GRACE = register(30, "dolphins_grace", new lЭ(АК.BENEFICIAL, 8954814));
      BAD_OMEN = register(31, "bad_omen", new Дя(АК.NEUTRAL, 745784));
      HERO_OF_THE_VILLAGE = register(32, "hero_of_the_village", new lЭ(АК.BENEFICIAL, 4521796));
   }
}
