package sg;

public class ер extends ф9 implements Ж弟 {
   @Override
   public мЕ onItemUseFinish(мЕ var1, Вг var2, ск var3) {
      мЕ var4 = super.onItemUseFinish(var1, var2, var3);
      if (!var2.isRemote) {
         double var5 = var3.getPosX();
         double var7 = var3.getPosY();
         double var9 = var3.getPosZ();

         for (int var11 = 0; var11 < 16; var11++) {
            double var12 = var3.getPosX() + (var3.getRNG().nextDouble() - 0.5) * 16.0;
            double var14 = УХ.clamp(var3.getPosY() + (double)(var3.getRNG().nextInt(16) - 8), 0.0, (double)(var2.func_234938_ad_() - 1));
            double var16 = var3.getPosZ() + (var3.getRNG().nextDouble() - 0.5) * 16.0;
            if (var3.isPassenger()) {
               var3.stopRiding();
            }

            if (var3.attemptTeleport(var12, var14, var16, true)) {
               бВ var18 = var3 instanceof ди ? фы.ENTITY_FOX_TELEPORT : фы.ITEM_CHORUS_FRUIT_TELEPORT;
               var2.playSound((М3)null, var5, var7, var9, var18, А衣.PLAYERS, 1.0F, 1.0F);
               var3.playSound(var18, 1.0F, 1.0F);
               break;
            }
         }

         if (var3 instanceof М3) {
            ((М3)var3).getCooldownTracker().setCooldown(this, 20);
         }
      }

      return var4;
   }

   public ер(ф9$西 var1) {
      super(var1);
   }
}
