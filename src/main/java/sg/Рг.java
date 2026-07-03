package sg;

public class Рг extends У6 {
   Вг world;

   @Override
   protected бВ getDeathSound() {
      super.getDeathSound();
      return фы.ENTITY_ZOMBIE_HORSE_DEATH;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.UNDEAD;
   }

   @Override
   protected бВ getAmbientSound() {
      super.getAmbientSound();
      return фы.ENTITY_ZOMBIE_HORSE_AMBIENT;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      super.getHurtSound(var1);
      return фы.ENTITY_ZOMBIE_HORSE_HURT;
   }

   public Рг(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      return (вЮ)1Х.ZOMBIE_HORSE.create(var1);
   }

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (!this.isTame()) {
         return _8.PASS;
      } else if (this.isChild()) {
         return super.func_230254_b_(var1, var2);
      } else if (var1.isSecondaryUseActive()) {
         this.openGUI(var1);
         return _8.func_233537_a_(this.world.isRemote);
      } else if (this.isBeingRidden()) {
         return super.func_230254_b_(var1, var2);
      } else {
         if (!var3.isEmpty()) {
            if (var3.getItem() == оТ.SADDLE && !this.isHorseSaddled()) {
               this.openGUI(var1);
               return _8.func_233537_a_(this.world.isRemote);
            }

            _8 var4 = var3.interactWithEntity(var1, this, var2);
            if (var4.isSuccessOrConsume()) {
               return var4;
            }
         }

         this.mountTo(var1);
         return _8.func_233537_a_(this.world.isRemote);
      }
   }

   @Override
   protected void func_230273_eI_() {
      this.getAttribute(Эч.HORSE_JUMP_STRENGTH).setBaseValue(this.getModifiedJumpStrength());
   }

   public static 西0$西 func_234256_eJ_() {
      return func_234237_fg_().createMutableAttribute(Эч.MAX_HEALTH, 15.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.2F);
   }

   @Override
   protected void initExtraAI() {
   }
}
