package sg;

import java.util.Random;

public class 必ж extends ЗO {
   float rotationYaw;
   ьO summonSilverfish;
   Ря goalSelector;
   Ря targetSelector;
   float renderYawOffset;

   @Override
   public lе getCreatureAttribute() {
      return lе.ARTHROPOD;
   }

   public static boolean func_223331_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      if (canMonsterSpawn(var0, var1, var2, var3, var4)) {
         М3 var5 = var1.getClosestPlayer((double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5, 5.0, true);
         return var5 == null;
      } else {
         return false;
      }
   }

   public 必ж(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public double getYOffset() {
      return 0.1;
   }

   @Override
   public void setRenderYawOffset(float var1) {
      this.rotationYaw = var1;
      super.setRenderYawOffset(var1);
   }

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      return Яl.canContainSilverfish(var2.getBlockState(var1.down())) ? 10.0F : super.getBlockPathWeight(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_SILVERFISH_HURT;
   }

   @Override
   protected void registerGoals() {
      this.summonSilverfish = new ьO(this);
      this.goalSelector.addGoal(1, new эВ(this));
      this.goalSelector.addGoal(3, this.summonSilverfish);
      this.goalSelector.addGoal(4, new ЙЩ(this, 1.0, false));
      this.goalSelector.addGoal(5, new тв(this));
      this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SILVERFISH_DEATH;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         if ((var1 instanceof Хш || var1 == ЪЭ.MAGIC) && this.summonSilverfish != null) {
            this.summonSilverfish.notifyHurt();
         }

         return super.attackEntityFrom(var1, var2);
      }
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 0.13F;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SILVERFISH_AMBIENT;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_SILVERFISH_STEP, 0.15F, 1.0F);
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   public static 西0$西 func_234301_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 8.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 1.0);
   }

   @Override
   public void tick() {
      this.renderYawOffset = this.rotationYaw;
      super.tick();
   }
}
