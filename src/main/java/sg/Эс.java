package sg;

import java.util.EnumSet;

public class Эс extends др {
   boolean isRunning;
   Гл creature;
   М3 closestPlayer;
   double speed;
   boolean scaredByPlayerMovement;
   static бе ENTITY_PREDICATE;
   Чш temptItem;
   double targetX;
   double targetY;
   double targetZ;
   double pitch;
   double yaw;
   int delayTemptCounter;

   public boolean isRunning() {
      return this.isRunning;
   }

   @Override
   public void tick() {
      this.creature
         .getLookController()
         .setLookPositionWithEntity(this.closestPlayer, (float)(this.creature.getHorizontalFaceSpeed() + 20), (float)this.creature.getVerticalFaceSpeed());
      if (this.creature.getDistanceSq(this.closestPlayer) < 6.25) {
         this.creature.getNavigator().clearPath();
      } else {
         this.creature.getNavigator().tryMoveToEntityLiving(this.closestPlayer, this.speed);
      }
   }

   protected boolean isScaredByPlayerMovement() {
      return this.scaredByPlayerMovement;
   }

   public static void вг() {
      ENTITY_PREDICATE = new бе().setDistance(10.0).allowInvulnerable().allowFriendlyFire().setSkipAttackChecks().setLineOfSiteRequired();
   }

   public Эс(Гл var1, double var2, boolean var4, Чш var5) {
      this.creature = var1;
      this.speed = var2;
      this.temptItem = var5;
      this.scaredByPlayerMovement = var4;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
      if (!(var1.getNavigator() instanceof хЮ) && !(var1.getNavigator() instanceof ЮЖ)) {
         throw new IllegalArgumentException("Unsupported mob type for TemptGoal");
      }
   }

   @Override
   public void startExecuting() {
      this.targetX = this.closestPlayer.getPosX();
      this.targetY = this.closestPlayer.getPosY();
      this.targetZ = this.closestPlayer.getPosZ();
      this.isRunning = true;
   }

   @Override
   public boolean shouldContinueExecuting() {
      if (this.isScaredByPlayerMovement()) {
         if (this.creature.getDistanceSq(this.closestPlayer) < 36.0) {
            if (this.closestPlayer.getDistanceSq(this.targetX, this.targetY, this.targetZ) > 0.010000000000000002) {
               return false;
            }

            if (Math.abs((double)this.closestPlayer.rotationPitch - this.pitch) > 5.0 || Math.abs((double)this.closestPlayer.rotationYaw - this.yaw) > 5.0) {
               return false;
            }
         } else {
            this.targetX = this.closestPlayer.getPosX();
            this.targetY = this.closestPlayer.getPosY();
            this.targetZ = this.closestPlayer.getPosZ();
         }

         this.pitch = (double)this.closestPlayer.rotationPitch;
         this.yaw = (double)this.closestPlayer.rotationYaw;
      }

      return this.shouldExecute();
   }

   public Эс(Гл var1, double var2, Чш var4, boolean var5) {
      this(var1, var2, var5, var4);
   }

   @Override
   public boolean shouldExecute() {
      if (this.delayTemptCounter > 0) {
         this.delayTemptCounter--;
         return false;
      } else {
         this.closestPlayer = this.creature.world.getClosestPlayer(ENTITY_PREDICATE, this.creature);
         return this.closestPlayer == null
            ? false
            : this.isTempting(this.closestPlayer.getHeldItemMainhand()) || this.isTempting(this.closestPlayer.getHeldItemOffhand());
      }
   }

   @Override
   public void resetTask() {
      this.closestPlayer = null;
      this.creature.getNavigator().clearPath();
      this.delayTemptCounter = 100;
      this.isRunning = false;
   }

   protected boolean isTempting(мЕ var1) {
      return this.temptItem.test(var1);
   }
}
