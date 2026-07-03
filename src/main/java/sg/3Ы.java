package sg;

import java.lang.constant.Constable;

public enum 3Ы implements Constable, Comparable {
   3Ы[] $VALUES;
   3Ы ARMOR;
   3Ы ARMOR_FEET;
   3Ы ARMOR_LEGS;
   3Ы ARMOR_CHEST;
   3Ы ARMOR_HEAD;
   3Ы WEAPON;
   3Ы DIGGER;
   3Ы FISHING_ROD;
   3Ы TRIDENT;
   3Ы BREAKABLE;
   3Ы BOW;
   3Ы WEARABLE;
   3Ы CROSSBOW;
   3Ы VANISHABLE;

   public abstract boolean canEnchantItem(ф9 var1);

   public static void _м/* $VF was: 6м*/() {
      ARMOR = new 3Ы$西();
      ARMOR_FEET = new 3Ы$ф();
      ARMOR_LEGS = new 3Ы$Л();
      ARMOR_CHEST = new 3Ы$l();
      ARMOR_HEAD = new 3Ы$Ъ();
      WEAPON = new 3Ы$Й();
      DIGGER = new 3Ы$ы();
      FISHING_ROD = new 3Ы$ж();
      TRIDENT = new 3Ы$с();
      BREAKABLE = new 3Ы$Б();
      BOW = new 3Ы$И();
      WEARABLE = new 3Ы$к();
      CROSSBOW = new 3Ы$М();
      VANISHABLE = new 3Ы$м();
      $VALUES = $values();
   }
}
