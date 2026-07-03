package sg;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.util.Random;

public class чх extends эА {
   lЦ dataManager;
   чщ HANGING;
   Вг world;
   Random rand;
   float rotationYawHead;
   бе field_213813_c;
   цМ spawnPosition;
   float rotationYaw;
   float moveForward;

   @Override
   public void tick() {
      super.tick();
      if (this.getIsBatHanging()) {
         this.setMotion(Ды.ZERO);
         this.setRawPosition(this.getPosX(), (double)УХ.floor(this.getPosY()) + 1.0 - (double)this.getHeight(), this.getPosZ());
      } else {
         this.setMotion(this.getMotion().mul(1.0, 0.6, 1.0));
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_BAT_DEATH;
   }

   @Override
   protected void updateFallState(double var1, boolean var3, йщ var4, цМ var5) {
   }

   private static boolean isNearHalloween() {
      LocalDate var0 = LocalDate.now();
      int var1 = var0.get(ChronoField.DAY_OF_MONTH);
      int var2 = var0.get(ChronoField.MONTH_OF_YEAR);
      return var2 == 10 && var1 >= 20 || var2 == 11 && var1 <= 3;
   }

   public static 西0$西 func_234175_m_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 6.0);
   }

   public void setIsBatHanging(boolean var1) {
      byte var2 = (Byte)this.dataManager.get(HANGING);
      if (var1) {
         this.dataManager.set(HANGING, (byte)(var2 | 1));
      } else {
         this.dataManager.set(HANGING, (byte)(var2 & -2));
      }
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return var2.height / 2.0F;
   }

   @Override
   protected float getSoundPitch() {
      return super.getSoundPitch() * 0.95F;
   }

   @Override
   public boolean doesEntityNotTriggerPressurePlate() {
      return true;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putByte("BatFlags", (Byte)this.dataManager.get(HANGING));
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(HANGING, (byte)0);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.dataManager.set(HANGING, var1.getByte("BatFlags"));
   }

   @Override
   public boolean canBePushed() {
      return false;
   }

   public boolean getIsBatHanging() {
      return ((Byte)this.dataManager.get(HANGING) & 1) != 0;
   }

   @Override
   protected void collideWithNearbyEntities() {
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
      цМ var1 = this.getPosition();
      цМ var2 = var1.up();
      if (this.getIsBatHanging()) {
         boolean var3 = this.isSilent();
         if (this.world.getBlockState(var2).isNormalCube(this.world, var1)) {
            if (this.rand.nextInt(200) == 0) {
               this.rotationYawHead = (float)this.rand.nextInt(360);
            }

            if (this.world.getClosestPlayer(field_213813_c, this) != null) {
               this.setIsBatHanging(false);
               if (!var3) {
                  this.world.playEvent((М3)null, 1025, var1, 0);
               }
            }
         } else {
            this.setIsBatHanging(false);
            if (!var3) {
               this.world.playEvent((М3)null, 1025, var1, 0);
            }
         }
      } else {
         if (this.spawnPosition != null && (!this.world.isAirBlock(this.spawnPosition) || this.spawnPosition.getY() < 1)) {
            this.spawnPosition = null;
         }

         if (this.spawnPosition == null || this.rand.nextInt(30) == 0 || this.spawnPosition.withinDistance(this.getPositionVec(), 2.0)) {
            this.spawnPosition = new цМ(
               this.getPosX() + (double)this.rand.nextInt(7) - (double)this.rand.nextInt(7),
               this.getPosY() + (double)this.rand.nextInt(6) - 2.0,
               this.getPosZ() + (double)this.rand.nextInt(7) - (double)this.rand.nextInt(7)
            );
         }

         double var13 = (double)this.spawnPosition.getX() + 0.5 - this.getPosX();
         double var5 = (double)this.spawnPosition.getY() + 0.1 - this.getPosY();
         double var7 = (double)this.spawnPosition.getZ() + 0.5 - this.getPosZ();
         Ды var9 = this.getMotion();
         Ды var10 = var9.add((Math.signum(var13) * 0.5 - var9.x) * 0.1F, (Math.signum(var5) * 0.7F - var9.y) * 0.1F, (Math.signum(var7) * 0.5 - var9.z) * 0.1F);
         this.setMotion(var10);
         float var11 = (float)(УХ.atan2(var10.z, var10.x) * 180.0F / (float)Math.PI) - 90.0F;
         float var12 = УХ.wrapDegrees(var11 - this.rotationYaw);
         this.moveForward = 0.5F;
         this.rotationYaw += var12;
         if (this.rand.nextInt(100) == 0 && this.world.getBlockState(var2).isNormalCube(this.world, var2)) {
            this.setIsBatHanging(true);
         }
      }
   }

   public чх(1Х var1, Вг var2) {
      super(var1, var2);
      this.setIsBatHanging(true);
   }

   @Override
   public бВ getAmbientSound() {
      return this.getIsBatHanging() && this.rand.nextInt(4) != 0 ? null : фы.ENTITY_BAT_AMBIENT;
   }

   @Override
   protected void collideWithEntity(ЪЮ var1) {
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         if (!this.world.isRemote && this.getIsBatHanging()) {
            this.setIsBatHanging(false);
         }

         return super.attackEntityFrom(var1, var2);
      }
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_BAT_HURT;
   }

   @Override
   protected float getSoundVolume() {
      return 0.1F;
   }

   public static void МГ() {
      HANGING = lЦ.createKey(чх.class, КМ.BYTE);
      field_213813_c = new бе().setDistance(4.0).allowFriendlyFire();
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   public static boolean canSpawn(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      if (var3.getY() >= var1.getSeaLevel()) {
         return false;
      } else {
         int var5 = var1.getLight(var3);
         byte var6 = 4;
         if (isNearHalloween()) {
            var6 = 7;
         } else if (var4.nextBoolean()) {
            return false;
         }

         return var5 > var4.nextInt(var6) ? false : canSpawnOn(var0, var1, var2, var3, var4);
      }
   }
}
