package sg;

import java.util.function.Supplier;

public class Эч implements Supplier {
   Фч MAX_HEALTH;
   Фч FOLLOW_RANGE;
   Фч KNOCKBACK_RESISTANCE;
   Фч MOVEMENT_SPEED;
   Фч FLYING_SPEED;
   Фч ATTACK_DAMAGE;
   Фч ATTACK_KNOCKBACK;
   Фч ATTACK_SPEED;
   Фч ARMOR;
   Фч ARMOR_TOUGHNESS;
   Фч LUCK;
   Фч ZOMBIE_SPAWN_REINFORCEMENTS;
   Фч HORSE_JUMP_STRENGTH;

   private static Фч register(String var0, Фч var1) {
      return (Фч)2У.register(2У.ATTRIBUTE, var0, var1);
   }

   public static void а5() {
      MAX_HEALTH = register("generic.max_health", new 西3("attribute.name.generic.max_health", 20.0, 1.0, 1024.0).setShouldWatch(true));
      FOLLOW_RANGE = register("generic.follow_range", new 西3("attribute.name.generic.follow_range", 32.0, 0.0, 2048.0));
      KNOCKBACK_RESISTANCE = register("generic.knockback_resistance", new 西3("attribute.name.generic.knockback_resistance", 0.0, 0.0, 1.0));
      MOVEMENT_SPEED = register("generic.movement_speed", new 西3("attribute.name.generic.movement_speed", 0.7F, 0.0, 1024.0).setShouldWatch(true));
      FLYING_SPEED = register("generic.flying_speed", new 西3("attribute.name.generic.flying_speed", 0.4F, 0.0, 1024.0).setShouldWatch(true));
      ATTACK_DAMAGE = register("generic.attack_damage", new 西3("attribute.name.generic.attack_damage", 2.0, 0.0, 2048.0));
      ATTACK_KNOCKBACK = register("generic.attack_knockback", new 西3("attribute.name.generic.attack_knockback", 0.0, 0.0, 5.0));
      ATTACK_SPEED = register("generic.attack_speed", new 西3("attribute.name.generic.attack_speed", 4.0, 0.0, 1024.0).setShouldWatch(true));
      ARMOR = register("generic.armor", new 西3("attribute.name.generic.armor", 0.0, 0.0, 30.0).setShouldWatch(true));
      ARMOR_TOUGHNESS = register("generic.armor_toughness", new 西3("attribute.name.generic.armor_toughness", 0.0, 0.0, 20.0).setShouldWatch(true));
      LUCK = register("generic.luck", new 西3("attribute.name.generic.luck", 0.0, -1024.0, 1024.0).setShouldWatch(true));
      ZOMBIE_SPAWN_REINFORCEMENTS = register("zombie.spawn_reinforcements", new 西3("attribute.name.zombie.spawn_reinforcements", 0.0, 0.0, 1.0));
      HORSE_JUMP_STRENGTH = register("horse.jump_strength", new 西3("attribute.name.horse.jump_strength", 0.7, 0.0, 2.0).setShouldWatch(true));
   }
}
