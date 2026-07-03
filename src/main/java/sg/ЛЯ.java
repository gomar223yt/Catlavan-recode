package sg;

public class ЛЯ extends ЭЪ {
   Ря targetSelector;

   @Override
   protected void dropSpecialItems(ЪЭ var1, int var2, boolean var3) {
      super.dropSpecialItems(var1, var2, var3);
      ЪЮ var4 = var1.getTrueSource();
      if (var4 instanceof ЖЫ) {
         ЖЫ var5 = (ЖЫ)var4;
         if (var5.ableToCauseSkullDrop()) {
            var5.incrementDroppedSkulls();
            this.entityDropItem(оТ.WITHER_SKELETON_SKULL);
         }
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_WITHER_SKELETON_AMBIENT;
   }

   @Override
   protected void setEquipmentBasedOnDifficulty(жД var1) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.STONE_SWORD));
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      if (!super.attackEntityAsMob(var1)) {
         return false;
      } else {
         if (var1 instanceof ск) {
            ((ск)var1).addPotionEffect(new хЛ(кЕ.WITHER, 200));
         }

         return true;
      }
   }

   @Override
   public boolean isPotionApplicable(хЛ var1) {
      return var1.getPotion() == кЕ.WITHER ? false : super.isPotionApplicable(var1);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_WITHER_SKELETON_DEATH;
   }

   public ЛЯ(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.LAVA, 8.0F);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      бс var6 = super.onInitialSpawn(var1, var2, var3, var4, var5);
      this.getAttribute(Эч.ATTACK_DAMAGE).setBaseValue(4.0);
      this.setCombatTask();
      return var6;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 2.1F;
   }

   @Override
   protected void registerGoals() {
      this.targetSelector.addGoal(3, new 西Н(this, фй.class, true));
      super.registerGoals();
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_WITHER_SKELETON_HURT;
   }

   @Override
   бВ getStepSound() {
      return фы.ENTITY_WITHER_SKELETON_STEP;
   }

   @Override
   protected жг fireArrow(мЕ var1, float var2) {
      жг var3 = super.fireArrow(var1, var2);
      var3.setFire(100);
      return var3;
   }

   @Override
   protected void setEnchantmentBasedOnDifficulty(жД var1) {
   }
}
