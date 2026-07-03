package sg;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.List;
import java.util.UUID;

public class _Ь extends ф9 implements Ж弟, Ъ0 {
   сь material;
   м2 slot;
   int damageReduceAmount;
   float toughness;
   float knockbackResistance;
   static мж DISPENSER_BEHAVIOR;
   static UUID[] ARMOR_MODIFIERS;
   Multimap field_234656_m_;

   public _Ь(сь var1, м2 var2, ф9$西 var3) {
      super(var3.defaultMaxDamage(var1.getDurability(var2)));
      this.material = var1;
      this.slot = var2;
      this.damageReduceAmount = var1.getDamageReductionAmount(var2);
      this.toughness = var1.getToughness();
      this.knockbackResistance = var1.getKnockbackResistance();
      О.registerDispenseBehavior(this, DISPENSER_BEHAVIOR);
      Builder var4 = ImmutableMultimap.builder();
      UUID var5 = ARMOR_MODIFIERS[var2.getIndex()];
      var4.put(Эч.ARMOR, new ЭШ(var5, "Armor modifier", (double)this.damageReduceAmount, ЭШ$西.ADDITION));
      var4.put(Эч.ARMOR_TOUGHNESS, new ЭШ(var5, "Armor toughness", (double)this.toughness, ЭШ$西.ADDITION));
      if (var1 == 0Е.NETHERITE) {
         var4.put(Эч.KNOCKBACK_RESISTANCE, new ЭШ(var5, "Armor knockback resistance", (double)this.knockbackResistance, ЭШ$西.ADDITION));
      }

      this.field_234656_m_ = var4.build();
   }

   @Override
   public Multimap getAttributeModifiers(м2 var1) {
      return var1 == this.slot ? this.field_234656_m_ : super.getAttributeModifiers(var1);
   }

   public сь getArmorMaterial() {
      return this.material;
   }

   @Override
   public boolean getIsRepairable(мЕ var1, мЕ var2) {
      return this.material.getRepairMaterial().test(var2) || super.getIsRepairable(var1, var2);
   }

   public int getDamageReduceAmount() {
      return this.damageReduceAmount;
   }

   public м2 getEquipmentSlot() {
      return this.slot;
   }

   public float func_234657_f_() {
      return this.toughness;
   }

   public static boolean func_226626_a_(ь_ var0, мЕ var1) {
      цМ var2 = var0.getBlockPos().offset((弟l)var0.getBlockState().get(О.FACING));
      List var3 = var0.getWorld().getEntitiesWithinAABB(ск.class, new эл(var2), 诶А.NOT_SPECTATING.and(new Оа(var1)));
      if (var3.isEmpty()) {
         return false;
      } else {
         ск var4 = (ск)var3.get(0);
         м2 var5 = 0Ф.getSlotForItemStack(var1);
         мЕ var6 = var1.split(1);
         var4.setItemStackToSlot(var5, var6);
         if (var4 instanceof 0Ф) {
            ((0Ф)var4).setDropChance(var5, 2.0F);
            ((0Ф)var4).enablePersistence();
         }

         return true;
      }
   }

   @Override
   public int getItemEnchantability() {
      return this.material.getEnchantability();
   }

   public static void Х4() {
      ARMOR_MODIFIERS = new UUID[]{
         UUID.fromString("845DB27C-C624-495F-8C9F-6020A9A58B6B"),
         UUID.fromString("D8499B04-0E66-4726-AB29-64469D734E0D"),
         UUID.fromString("9F3D476D-C118-4544-8365-64846904B48E"),
         UUID.fromString("2AD3F246-FEE1-4E67-B886-69FD380BB150")
      };
      DISPENSER_BEHAVIOR = new ДЗ();
   }

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      м2 var5 = 0Ф.getSlotForItemStack(var4);
      мЕ var6 = var2.getItemStackFromSlot(var5);
      if (var6.isEmpty()) {
         var2.setItemStackToSlot(var5, var4.copy());
         var4.setCount(0);
         return ащ.func_233538_a_(var4, var1.isRemote());
      } else {
         return ащ.resultFail(var4);
      }
   }
}
