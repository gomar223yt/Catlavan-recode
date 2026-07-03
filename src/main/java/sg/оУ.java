package sg;

public class оУ extends ГЫ {
   @Override
   protected мЕ getFishBucket() {
      return new мЕ(оТ.SALMON_BUCKET);
   }

   @Override
   public int getMaxGroupSize() {
      return 5;
   }

   @Override
   protected бВ getFlopSound() {
      return фы.ENTITY_SALMON_FLOP;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SALMON_DEATH;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SALMON_AMBIENT;
   }

   public оУ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_SALMON_HURT;
   }
}
