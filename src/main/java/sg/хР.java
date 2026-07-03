package sg;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.Set;
import java.util.UUID;

public class хР extends юЦ implements Ж弟 {
   Multimap toolAttributes;
   Set effectiveBlocks;
   float efficiency;
   float attackDamage;
   static UUID ATTACK_DAMAGE_MODIFIER;
   static UUID ATTACK_SPEED_MODIFIER;

   @Override
   public Multimap getAttributeModifiers(м2 var1) {
      return var1 == м2.MAINHAND ? this.toolAttributes : super.getAttributeModifiers(var1);
   }

   @Override
   public boolean hitEntity(мЕ var1, ск var2, ск var3) {
      var1.damageItem(2, var3, var0 -> var0.sendBreakAnimation(м2.MAINHAND));
      return true;
   }

   @Override
   public boolean onBlockDestroyed(мЕ var1, Вг var2, йщ var3, цМ var4, ск var5) {
      if (!var2.isRemote && var3.getBlockHardness(var2, var4) != 0.0F) {
         var1.damageItem(1, var5, var0 -> var0.sendBreakAnimation(м2.MAINHAND));
      }

      return true;
   }

   protected хР(float var1, float var2, кЪ var3, Set var4, ф9$西 var5) {
      super(var3, var5);
      this.effectiveBlocks = var4;
      this.efficiency = var3.getEfficiency();
      this.attackDamage = var1 + var3.getAttackDamage();
      Builder var6 = ImmutableMultimap.builder();
      var6.put(Эч.ATTACK_DAMAGE, new ЭШ(ATTACK_DAMAGE_MODIFIER, "Tool modifier", (double)this.attackDamage, ЭШ$西.ADDITION));
      var6.put(Эч.ATTACK_SPEED, new ЭШ(ATTACK_SPEED_MODIFIER, "Tool modifier", (double)var2, ЭШ$西.ADDITION));
      this.toolAttributes = var6.build();
   }

   public float getAttackDamage() {
      return this.attackDamage;
   }

   @Override
   public float getDestroySpeed(мЕ var1, йщ var2) {
      return this.effectiveBlocks.contains(var2.getBlock()) ? this.efficiency : 1.0F;
   }
}
