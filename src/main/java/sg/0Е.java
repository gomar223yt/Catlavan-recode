package sg;

import java.lang.constant.Constable;
import java.util.function.Supplier;

public enum 0Е implements Constable, Comparable, сь {
   0Е[] $VALUES;
   String name;
   int maxDamageFactor;
   int[] damageReductionAmountArray;
   int enchantability;
   бВ soundEvent;
   float toughness;
   float knockbackResistance;
   0з repairMaterial;
   static int[] MAX_DAMAGE_ARRAY;
   0Е LEATHER;
   0Е CHAIN;
   0Е IRON;
   0Е GOLD;
   0Е DIAMOND;
   0Е TURTLE;
   0Е NETHERITE;

   private _Е/* $VF was: 0Е*/(String var3, int var4, int[] var5, int var6, бВ var7, float var8, float var9, Supplier var10) {
      this.name = var3;
      this.maxDamageFactor = var4;
      this.damageReductionAmountArray = var5;
      this.enchantability = var6;
      this.soundEvent = var7;
      this.toughness = var8;
      this.knockbackResistance = var9;
      this.repairMaterial = new 0з(var10);
   }

   @Override
   public int getDurability(м2 var1) {
      return MAX_DAMAGE_ARRAY[var1.getIndex()] * this.maxDamageFactor;
   }

   @Override
   public int getDamageReductionAmount(м2 var1) {
      return this.damageReductionAmountArray[var1.getIndex()];
   }

   @Override
   public int getEnchantability() {
      return this.enchantability;
   }

   @Override
   public бВ getSoundEvent() {
      return this.soundEvent;
   }

   @Override
   public Чш getRepairMaterial() {
      return (Чш)this.repairMaterial.getValue();
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public float getToughness() {
      return this.toughness;
   }

   @Override
   public float getKnockbackResistance() {
      return this.knockbackResistance;
   }

   public static void ЖЖ() {
      LEATHER = new 0Е("leather", 5, new int[]{1, 2, 3, 1}, 15, фы.ITEM_ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, () -> Чш.fromItems(оТ.LEATHER));
      CHAIN = new 0Е("chainmail", 15, new int[]{1, 4, 5, 2}, 12, фы.ITEM_ARMOR_EQUIP_CHAIN, 0.0F, 0.0F, () -> Чш.fromItems(оТ.IRON_INGOT));
      IRON = new 0Е("iron", 15, new int[]{2, 5, 6, 2}, 9, фы.ITEM_ARMOR_EQUIP_IRON, 0.0F, 0.0F, () -> Чш.fromItems(оТ.IRON_INGOT));
      GOLD = new 0Е("gold", 7, new int[]{1, 3, 5, 2}, 25, фы.ITEM_ARMOR_EQUIP_GOLD, 0.0F, 0.0F, () -> Чш.fromItems(оТ.GOLD_INGOT));
      DIAMOND = new 0Е("diamond", 33, new int[]{3, 6, 8, 3}, 10, фы.ITEM_ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F, () -> Чш.fromItems(оТ.DIAMOND));
      TURTLE = new 0Е("turtle", 25, new int[]{2, 5, 6, 2}, 9, фы.ITEM_ARMOR_EQUIP_TURTLE, 0.0F, 0.0F, () -> Чш.fromItems(оТ.SCUTE));
      NETHERITE = new 0Е("netherite", 37, new int[]{3, 6, 8, 3}, 15, фы.ITEM_ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F, () -> Чш.fromItems(оТ.NETHERITE_INGOT));
      $VALUES = $values();
      MAX_DAMAGE_ARRAY = new int[]{13, 15, 16, 11};
   }
}
