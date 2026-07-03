package sg;

import java.util.Random;

public class УБ extends ф9 implements Ж弟 {
   Random random;

   @Override
   public int getItemEnchantability() {
      return 1;
   }

   public УБ(ф9$西 var1) {
      super(var1);
   }

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      if (var2.fishingBobber != null) {
         if (!var1.isRemote) {
            int var5 = var2.fishingBobber.handleHookRetraction(var4);
            var4.damageItem(var5, var2, var1x -> var1x.sendBreakAnimation(var3));
         }

         var1.playSound(
            (М3)null,
            var2.getPosX(),
            var2.getPosY(),
            var2.getPosZ(),
            фы.ENTITY_FISHING_BOBBER_RETRIEVE,
            А衣.NEUTRAL,
            1.0F,
            0.4F / (random.nextFloat() * 0.4F + 0.8F)
         );
      } else {
         var1.playSound(
            (М3)null,
            var2.getPosX(),
            var2.getPosY(),
            var2.getPosZ(),
            фы.ENTITY_FISHING_BOBBER_THROW,
            А衣.NEUTRAL,
            0.5F,
            0.4F / (random.nextFloat() * 0.4F + 0.8F)
         );
         if (!var1.isRemote) {
            int var7 = ЯО.getFishingSpeedBonus(var4);
            int var6 = ЯО.getFishingLuckBonus(var4);
            var1.addEntity(new ЭI(var2, var1, var6, var7));
         }

         var2.addStat(Oс.ITEM_USED.get(this));
      }

      return ащ.func_233538_a_(var4, var1.isRemote());
   }
}
