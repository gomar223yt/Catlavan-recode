package sg;

import java.util.Random;

public class дщ extends 衣0 {
   Random rand;

   @Override
   protected бВ getAngrySound() {
      super.getAngrySound();
      return фы.ENTITY_MULE_ANGRY;
   }

   @Override
   protected бВ func_230274_fe_() {
      return фы.ENTITY_MULE_EAT;
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      return (вЮ)1Х.MULE.create(var1);
   }

   public дщ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getAmbientSound() {
      super.getAmbientSound();
      return фы.ENTITY_MULE_AMBIENT;
   }

   @Override
   protected void playChestEquipSound() {
      this.playSound(фы.ENTITY_MULE_CHEST, 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      super.getHurtSound(var1);
      return фы.ENTITY_MULE_HURT;
   }

   @Override
   protected бВ getDeathSound() {
      super.getDeathSound();
      return фы.ENTITY_MULE_DEATH;
   }
}
