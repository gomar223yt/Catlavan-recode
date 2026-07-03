package sg;

import java.util.Random;

public class Ь_ extends 衣7 {
   int ghostTime;
   Ды[][] renderLocations;
   int experienceValue = 5;
   Вг world;
   int hurtTime;
   int ticksExisted;
   int maxHurtTime;
   Random rand;
   Ря goalSelector;
   Ря targetSelector;

   public Ды[] getRenderLocations(float var1) {
      if (this.ghostTime <= 0) {
         return this.renderLocations[1];
      } else {
         double var2 = (double)(((float)this.ghostTime - var1) / 3.0F);
         var2 = Math.pow(var2, 0.25);
         Ды[] var4 = new Ды[4];

         for (int var5 = 0; var5 < 4; var5++) {
            var4[var5] = this.renderLocations[1][var5].scale(1.0 - var2).add(this.renderLocations[0][var5].scale(var2));
         }

         return var4;
      }
   }

   @Override
   protected бВ getSpellSound() {
      return фы.ENTITY_ILLUSIONER_CAST_SPELL;
   }

   @Override
   protected void registerData() {
      super.registerData();
   }

   @Override
   public бВ getRaidLossSound() {
      return фы.ENTITY_ILLUSIONER_AMBIENT;
   }

   public Ь_(1Х var1, Вг var2) {
      super(var1, var2);
      this.renderLocations = new Ды[2][4];

      for (int var3 = 0; var3 < 4; var3++) {
         this.renderLocations[0][var3] = Ды.ZERO;
         this.renderLocations[1][var3] = Ды.ZERO;
      }
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_ILLUSIONER_HURT;
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.world.isRemote && this.isInvisible()) {
         this.ghostTime--;
         if (this.ghostTime < 0) {
            this.ghostTime = 0;
         }

         if (this.hurtTime == 1 || this.ticksExisted % 1200 == 0) {
            this.ghostTime = 3;
            float var4 = -6.0F;
            byte var2 = 13;

            for (int var3 = 0; var3 < 4; var3++) {
               this.renderLocations[0][var3] = this.renderLocations[1][var3];
               this.renderLocations[1][var3] = new Ды(
                  (double)(-6.0F + (float)this.rand.nextInt(13)) * 0.5,
                  (double)Math.max(0, this.rand.nextInt(6) - 4),
                  (double)(-6.0F + (float)this.rand.nextInt(13)) * 0.5
               );
            }

            for (int var5 = 0; var5 < 16; var5++) {
               this.world.addParticle(ъН.CLOUD, this.getPosXRandom(0.5), this.getPosYRandom(), this.getPosZWidth(0.5), 0.0, 0.0, 0.0);
            }

            this.world.playSound(this.getPosX(), this.getPosY(), this.getPosZ(), фы.ENTITY_ILLUSIONER_MIRROR_MOVE, this.getSoundCategory(), 1.0F, 1.0F, false);
         } else if (this.hurtTime == this.maxHurtTime - 1) {
            this.ghostTime = 3;

            for (int var1 = 0; var1 < 4; var1++) {
               this.renderLocations[0][var1] = this.renderLocations[1][var1];
               this.renderLocations[1][var1] = new Ды(0.0, 0.0, 0.0);
            }
         }
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.BOW));
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   public void attackEntityWithRangedAttack(ск var1, float var2) {
      мЕ var3 = this.findAmmo(this.getHeldItem(Хя.getHandWith(this, оТ.BOW)));
      жг var4 = Хя.fireArrow(this, var3, var2);
      double var5 = var1.getPosX() - this.getPosX();
      double var7 = var1.getPosYHeight(0.3333333333333333) - var4.getPosY();
      double var9 = var1.getPosZ() - this.getPosZ();
      double var11 = (double)УХ.sqrt(var5 * var5 + var9 * var9);
      var4.shoot(var5, var7 + var11 * 0.2F, var9, 1.6F, (float)(14 - this.world.getDifficulty().getId() * 4));
      this.playSound(фы.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (this.getRNG().nextFloat() * 0.4F + 0.8F));
      this.world.addEntity(var4);
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new 5в(this));
      this.goalSelector.addGoal(4, new 4М(this));
      this.goalSelector.addGoal(5, new Оф(this));
      this.goalSelector.addGoal(6, new ГТ(this, 0.5, 20, 15.0F));
      this.goalSelector.addGoal(8, new ЮЬ(this, 0.6));
      this.goalSelector.addGoal(9, new ЖЛ(this, М3.class, 3.0F, 1.0F));
      this.goalSelector.addGoal(10, new ЖЛ(this, 0Ф.class, 8.0F));
      this.targetSelector.addGoal(1, new Зщ(this, ьЧ.class).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true).setUnseenMemoryTicks(300));
      this.targetSelector.addGoal(3, new 西Н(this, ЭЧ.class, false).setUnseenMemoryTicks(300));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, false).setUnseenMemoryTicks(300));
   }

   @Override
   public эл getRenderBoundingBox() {
      return this.getBoundingBox().grow(3.0, 0.0, 3.0);
   }

   @Override
   public void applyWaveBonus(int var1, boolean var2) {
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_ILLUSIONER_AMBIENT;
   }

   public static 西0$西 func_234293_eI_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.5)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 18.0)
         .createMutableAttribute(Эч.MAX_HEALTH, 32.0);
   }

   @Override
   public Ч衣 getArmPose() {
      if (this.isSpellcasting()) {
         return Ч衣.SPELLCASTING;
      } else {
         return this.isAggressive() ? Ч衣.BOW_AND_ARROW : Ч衣.CROSSED;
      }
   }

   @Override
   public boolean isOnSameTeam(ЪЮ var1) {
      if (super.isOnSameTeam(var1)) {
         return true;
      } else {
         return var1 instanceof ск && ((ск)var1).getCreatureAttribute() == lе.ILLAGER ? this.getTeam() == null && var1.getTeam() == null : false;
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_ILLUSIONER_DEATH;
   }
}
