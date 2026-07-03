package sg;

import java.lang.constant.Constable;
import java.util.function.Supplier;

public enum ЪO implements Constable, Comparable, кЪ {
   ЪO[] $VALUES;
   int harvestLevel;
   int maxUses;
   float efficiency;
   float attackDamage;
   int enchantability;
   0з repairMaterial;
   ЪO WOOD;
   ЪO STONE;
   ЪO IRON;
   ЪO DIAMOND;
   ЪO GOLD;
   ЪO NETHERITE;

   @Override
   public int getHarvestLevel() {
      return this.harvestLevel;
   }

   @Override
   public int getEnchantability() {
      return this.enchantability;
   }

   @Override
   public Чш getRepairMaterial() {
      return (Чш)this.repairMaterial.getValue();
   }

   public static void _ь/* $VF was: 5ь*/() {
      WOOD = new ЪO(0, 59, 2.0F, 0.0F, 15, () -> Чш.fromTag(П_.PLANKS));
      STONE = new ЪO(1, 131, 4.0F, 1.0F, 5, () -> Чш.fromTag(П_.STONE_TOOL_MATERIALS));
      IRON = new ЪO(2, 250, 6.0F, 2.0F, 14, () -> Чш.fromItems(оТ.IRON_INGOT));
      DIAMOND = new ЪO(3, 1561, 8.0F, 3.0F, 10, () -> Чш.fromItems(оТ.DIAMOND));
      GOLD = new ЪO(0, 32, 12.0F, 0.0F, 22, () -> Чш.fromItems(оТ.GOLD_INGOT));
      NETHERITE = new ЪO(4, 2031, 9.0F, 4.0F, 15, () -> Чш.fromItems(оТ.NETHERITE_INGOT));
      $VALUES = $values();
   }

   private ЪO(int var3, int var4, float var5, float var6, int var7, Supplier var8) {
      this.harvestLevel = var3;
      this.maxUses = var4;
      this.efficiency = var5;
      this.attackDamage = var6;
      this.enchantability = var7;
      this.repairMaterial = new 0з(var8);
   }

   @Override
   public int getMaxUses() {
      return this.maxUses;
   }

   @Override
   public float getEfficiency() {
      return this.efficiency;
   }

   @Override
   public float getAttackDamage() {
      return this.attackDamage;
   }
}
