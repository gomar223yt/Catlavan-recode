package sg;

public class юв extends ГЫ {
   @Override
   protected бВ getFlopSound() {
      return фы.ENTITY_COD_FLOP;
   }

   @Override
   protected мЕ getFishBucket() {
      return new мЕ(оТ.COD_BUCKET);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_COD_AMBIENT;
   }

   public юв(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_COD_HURT;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_COD_DEATH;
   }
}
