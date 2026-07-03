package sg;

import java.lang.constant.Constable;

public enum 弟В implements Constable, Comparable {
   弟В[] $VALUES;
   String typeName;
   int minEnchantability;
   int levelCost;
   弟В ALL;
   弟В FIRE;
   弟В FALL;
   弟В EXPLOSION;
   弟В PROJECTILE;

   private 弟В(String var3, int var4, int var5) {
      this.typeName = var3;
      this.minEnchantability = var4;
      this.levelCost = var5;
   }

   public int getMinimalEnchantability() {
      return this.minEnchantability;
   }

   public int getEnchantIncreasePerLevel() {
      return this.levelCost;
   }

   public static void _г/* $VF was: 7г*/() {
      ALL = new 弟В("all", 1, 11);
      FIRE = new 弟В("fire", 10, 8);
      FALL = new 弟В("fall", 5, 6);
      EXPLOSION = new 弟В("explosion", 5, 8);
      PROJECTILE = new 弟В("projectile", 3, 6);
      $VALUES = $values();
   }
}
