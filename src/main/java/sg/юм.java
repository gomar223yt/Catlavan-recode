package sg;

import java.util.List;

public class юм extends пм {
   float field_213629_b;
   ЮЬ wander;
   int ticksExisted;
   Вг world;

   @Override
   protected бВ getDeathSound() {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_ELDER_GUARDIAN_DEATH : фы.ENTITY_ELDER_GUARDIAN_DEATH_LAND;
   }

   public static void еК() {
      field_213629_b = 1Х.ELDER_GUARDIAN.getWidth() / 1Х.GUARDIAN.getWidth();
   }

   @Override
   public int getAttackDuration() {
      return 60;
   }

   public static 西0$西 func_234283_m_() {
      return пм.func_234292_eK_()
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 8.0)
         .createMutableAttribute(Эч.MAX_HEALTH, 80.0);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_ELDER_GUARDIAN_HURT : фы.ENTITY_ELDER_GUARDIAN_HURT_LAND;
   }

   @Override
   protected бВ getFlopSound() {
      return фы.ENTITY_ELDER_GUARDIAN_FLOP;
   }

   public юм(1Х var1, Вг var2) {
      super(var1, var2);
      this.enablePersistence();
      if (this.wander != null) {
         this.wander.setExecutionChance(400);
      }
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
      short var1 = 1200;
      if ((this.ticksExisted + this.getEntityId()) % 1200 == 0) {
         lЭ var2 = кЕ.MINING_FATIGUE;
         List var3 = ((Oм)this.world).getPlayers(var1x -> this.getDistanceSq(var1x) < 2500.0 && var1x.interactionManager.survivalOrAdventure());
         byte var4 = 2;
         short var5 = 6000;
         short var6 = 1200;

         for (ГЕ var8 : var3) {
            if (!var8.isPotionActive(var2) || var8.getActivePotionEffect(var2).getAmplifier() < 2 || var8.getActivePotionEffect(var2).getDuration() < 1200) {
               var8.connection.sendPacket(new уБ(уБ.field_241774_k_, this.isSilent() ? 0.0F : 1.0F));
               var8.addPotionEffect(new хЛ(var2, 6000, 2));
            }
         }
      }

      if (!this.detachHome()) {
         this.setHomePosAndDistance(this.getPosition(), 16);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_ELDER_GUARDIAN_AMBIENT : фы.ENTITY_ELDER_GUARDIAN_AMBIENT_LAND;
   }
}
