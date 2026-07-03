package sg;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.UUID;

public class Мщ extends юЦ implements Ж弟 {
   float attackDamage;
   static UUID ATTACK_DAMAGE_MODIFIER;
   static UUID ATTACK_SPEED_MODIFIER;
   Multimap attributeModifiers;

   public Мщ(кЪ var1, int var2, float var3, ф9$西 var4) {
      super(var1, var4);
      this.attackDamage = (float)var2 + var1.getAttackDamage();
      Builder var5 = ImmutableMultimap.builder();
      var5.put(Эч.ATTACK_DAMAGE, new ЭШ(ATTACK_DAMAGE_MODIFIER, "Weapon modifier", (double)this.attackDamage, ЭШ$西.ADDITION));
      var5.put(Эч.ATTACK_SPEED, new ЭШ(ATTACK_SPEED_MODIFIER, "Weapon modifier", (double)var3, ЭШ$西.ADDITION));
      this.attributeModifiers = var5.build();
   }

   @Override
   public boolean canPlayerBreakBlockWhileHolding(йщ var1, Вг var2, цМ var3, М3 var4) {
      return !var4.isCreative();
   }

   @Override
   public boolean canHarvestBlock(йщ var1) {
      return var1.isIn(Рщ.COBWEB);
   }

   @Override
   public boolean onBlockDestroyed(мЕ var1, Вг var2, йщ var3, цМ var4, ск var5) {
      if (var3.getBlockHardness(var2, var4) != 0.0F) {
         var1.damageItem(2, var5, var0 -> var0.sendBreakAnimation(м2.MAINHAND));
      }

      return true;
   }

   @Override
   public boolean hitEntity(мЕ var1, ск var2, ск var3) {
      var1.damageItem(1, var3, var0 -> var0.sendBreakAnimation(м2.MAINHAND));
      return true;
   }

   @Override
   public float getDestroySpeed(мЕ var1, йщ var2) {
      if (var2.isIn(Рщ.COBWEB)) {
         return 15.0F;
      } else {
         щЩ var3 = var2.getMaterial();
         return var3 != щЩ.PLANTS && var3 != щЩ.TALL_PLANTS && var3 != щЩ.CORAL && !var2.isIn(Еи.LEAVES) && var3 != щЩ.GOURD ? 1.0F : 1.5F;
      }
   }

   public float getAttackDamage() {
      return this.attackDamage;
   }

   @Override
   public Multimap getAttributeModifiers(м2 var1) {
      return var1 == м2.MAINHAND ? this.attributeModifiers : super.getAttributeModifiers(var1);
   }
}
