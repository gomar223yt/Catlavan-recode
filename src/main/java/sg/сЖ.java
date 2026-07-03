package sg;

import java.util.Random;

public class сЖ extends 05 {
   float squishAmount;
   boolean isAirBorne;

   @Override
   protected бВ getDeathSound() {
      return this.isSmallSlime() ? фы.ENTITY_MAGMA_CUBE_DEATH_SMALL : фы.ENTITY_MAGMA_CUBE_DEATH;
   }

   @Override
   public boolean isNotColliding(да var1) {
      return var1.checkNoEntityCollision(this) && !var1.containsAnyLiquid(this.getBoundingBox());
   }

   @Override
   protected void setSlimeSize(int var1, boolean var2) {
      super.setSlimeSize(var1, var2);
      this.getAttribute(Эч.ARMOR).setBaseValue((double)(var1 * 3));
   }

   @Override
   protected int getJumpDelay() {
      return super.getJumpDelay() * 4;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isSmallSlime() ? фы.ENTITY_MAGMA_CUBE_HURT_SMALL : фы.ENTITY_MAGMA_CUBE_HURT;
   }

   @Override
   public boolean isBurning() {
      return false;
   }

   @Override
   protected бВ getSquishSound() {
      return this.isSmallSlime() ? фы.ENTITY_MAGMA_CUBE_SQUISH_SMALL : фы.ENTITY_MAGMA_CUBE_SQUISH;
   }

   @Override
   protected void alterSquishAmount() {
      this.squishAmount *= 0.9F;
   }

   public static boolean func_223367_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var1.getDifficulty() != яl.PEACEFUL;
   }

   @Override
   protected boolean canDamagePlayer() {
      return this.isServerWorld();
   }

   @Override
   protected Х5 getSquishParticle() {
      return ъН.FLAME;
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   public static 西0$西 func_234294_m_() {
      return ЗO.func_234295_eP_().createMutableAttribute(Эч.MOVEMENT_SPEED, 0.2F);
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   @Override
   protected void handleFluidJump(еъ var1) {
      if (var1 == оI.LAVA) {
         Ды var2 = this.getMotion();
         this.setMotion(var2.x, (double)(0.22F + (float)this.getSlimeSize() * 0.05F), var2.z);
         this.isAirBorne = true;
      } else {
         super.handleFluidJump(var1);
      }
   }

   @Override
   protected void jump() {
      Ды var1 = this.getMotion();
      this.setMotion(var1.x, (double)(this.getJumpUpwardsMotion() + (float)this.getSlimeSize() * 0.1F), var1.z);
      this.isAirBorne = true;
   }

   @Override
   protected float func_225512_er_() {
      return super.func_225512_er_() + 2.0F;
   }

   @Override
   protected бВ getJumpSound() {
      return фы.ENTITY_MAGMA_CUBE_JUMP;
   }

   public сЖ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected до getLootTable() {
      return this.isSmallSlime() ? У2.EMPTY : this.getType().getLootTable();
   }
}
