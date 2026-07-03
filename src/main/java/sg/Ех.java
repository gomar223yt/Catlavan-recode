package sg;

public class Ех extends 衣0 {
   @Override
   protected бВ getAngrySound() {
      super.getAngrySound();
      return фы.ENTITY_DONKEY_ANGRY;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      super.getHurtSound(var1);
      return фы.ENTITY_DONKEY_HURT;
   }

   @Override
   public boolean canMateWith(Е_ var1) {
      if (var1 == this) {
         return false;
      } else {
         return !(var1 instanceof Ех) && !(var1 instanceof у诶) ? false : this.canMate() && ((У6)var1).canMate();
      }
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      1Х var3 = var2 instanceof у诶 ? 1Х.MULE : 1Х.DONKEY;
      У6 var4 = (У6)var3.create(var1);
      this.setOffspringAttributes(var2, var4);
      return var4;
   }

   public Ех(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getAmbientSound() {
      super.getAmbientSound();
      return фы.ENTITY_DONKEY_AMBIENT;
   }

   @Override
   protected бВ func_230274_fe_() {
      return фы.ENTITY_DONKEY_EAT;
   }

   @Override
   protected бВ getDeathSound() {
      super.getDeathSound();
      return фы.ENTITY_DONKEY_DEATH;
   }
}
