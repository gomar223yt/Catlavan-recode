package sg;

public class еМ extends Е_ {
   Вг world;
   Ря goalSelector;

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_COW_AMBIENT;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return this.isChild() ? var2.height * 0.95F : 1.3F;
   }

   public еМ func_241840_a(Oм var1, вЮ var2) {
      return (еМ)1Х.COW.create(var1);
   }

   public static 西0$西 func_234188_eI_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 10.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.2F);
   }

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (var3.getItem() == оТ.BUCKET && !this.isChild()) {
         var1.playSound(фы.ENTITY_COW_MILK, 1.0F, 1.0F);
         мЕ var4 = с5.fill(var3, var1, оТ.MILK_BUCKET.getDefaultInstance());
         var1.setHeldItem(var2, var4);
         return _8.func_233537_a_(this.world.isRemote);
      } else {
         return super.func_230254_b_(var1, var2);
      }
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_COW_STEP, 0.15F, 1.0F);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_COW_DEATH;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new у0(this, 2.0));
      this.goalSelector.addGoal(2, new 0У(this, 1.0));
      this.goalSelector.addGoal(3, new Эс(this, 1.25, Чш.fromItems(оТ.WHEAT), false));
      this.goalSelector.addGoal(4, new 西Г(this, 1.25));
      this.goalSelector.addGoal(5, new мэ(this, 1.0));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(7, new 衣э(this));
   }

   public еМ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_COW_HURT;
   }

   @Override
   protected float getSoundVolume() {
      return 0.4F;
   }
}
