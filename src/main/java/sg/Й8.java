package sg;

public class Й8 extends ЭЪ {
   public Й8(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void dropSpecialItems(ЪЭ var1, int var2, boolean var3) {
      super.dropSpecialItems(var1, var2, var3);
      ЪЮ var4 = var1.getTrueSource();
      if (var4 instanceof ЖЫ) {
         ЖЫ var5 = (ЖЫ)var4;
         if (var5.ableToCauseSkullDrop()) {
            var5.incrementDroppedSkulls();
            this.entityDropItem(оТ.SKELETON_SKULL);
         }
      }
   }

   @Override
   бВ getStepSound() {
      return фы.ENTITY_SKELETON_STEP;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SKELETON_AMBIENT;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_SKELETON_HURT;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SKELETON_DEATH;
   }
}
