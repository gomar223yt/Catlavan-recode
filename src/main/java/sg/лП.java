package sg;

import java.util.EnumSet;

public abstract class лП extends др {
   Гл creature;
   boolean isAboveDestination;
   int timeoutCounter;
   double movementSpeed;
   цМ destinationBlock = цМ.ZERO;
   int maxStayTicks;
   int searchLength;
   int field_203113_j;
   int field_203112_e;
   int runDelay;

   public double getTargetDistanceSq() {
      return 1.0;
   }

   @Override
   public void tick() {
      цМ var1 = this.func_241846_j();
      if (!var1.withinDistance(this.creature.getPositionVec(), this.getTargetDistanceSq())) {
         this.isAboveDestination = false;
         this.timeoutCounter++;
         if (this.shouldMove()) {
            this.creature
               .getNavigator()
               .tryMoveToXYZ((double)((float)var1.getX()) + 0.5, (double)var1.getY(), (double)((float)var1.getZ()) + 0.5, this.movementSpeed);
         }
      } else {
         this.isAboveDestination = true;
         this.timeoutCounter--;
      }
   }

   protected цМ func_241846_j() {
      return this.destinationBlock.up();
   }

   protected void func_220725_g() {
      this.creature
         .getNavigator()
         .tryMoveToXYZ(
            (double)((float)this.destinationBlock.getX()) + 0.5,
            (double)(this.destinationBlock.getY() + 1),
            (double)((float)this.destinationBlock.getZ()) + 0.5,
            this.movementSpeed
         );
   }

   @Override
   public void startExecuting() {
      this.func_220725_g();
      this.timeoutCounter = 0;
      this.maxStayTicks = this.creature.getRNG().nextInt(this.creature.getRNG().nextInt(1200) + 1200) + 1200;
   }

   public лП(Гл var1, double var2, int var4) {
      this(var1, var2, var4, 1);
   }

   protected boolean getIsAboveDestination() {
      return this.isAboveDestination;
   }

   protected boolean searchForDestination() {
      int var1 = this.searchLength;
      int var2 = this.field_203113_j;
      цМ var3 = this.creature.getPosition();
      цМ$Л var4 = new цМ$Л();

      for (int var5 = this.field_203112_e; var5 <= var2; var5 = var5 > 0 ? -var5 : 1 - var5) {
         for (int var6 = 0; var6 < var1; var6++) {
            for (int var7 = 0; var7 <= var6; var7 = var7 > 0 ? -var7 : 1 - var7) {
               for (int var8 = var7 < var6 && var7 > -var6 ? var6 : 0; var8 <= var6; var8 = var8 > 0 ? -var8 : 1 - var8) {
                  var4.setAndOffset(var3, var7, var5 - 1, var8);
                  if (this.creature.isWithinHomeDistanceFromPosition(var4) && this.shouldMoveTo(this.creature.world, var4)) {
                     this.destinationBlock = var4;
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   protected abstract boolean shouldMoveTo(да var1, цМ var2);

   @Override
   public boolean shouldExecute() {
      if (this.runDelay > 0) {
         this.runDelay--;
         return false;
      } else {
         this.runDelay = this.getRunDelay(this.creature);
         return this.searchForDestination();
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.timeoutCounter >= -this.maxStayTicks && this.timeoutCounter <= 1200 && this.shouldMoveTo(this.creature.world, this.destinationBlock);
   }

   public boolean shouldMove() {
      return this.timeoutCounter % 40 == 0;
   }

   protected int getRunDelay(Гл var1) {
      return 200 + var1.getRNG().nextInt(200);
   }

   public лП(Гл var1, double var2, int var4, int var5) {
      this.creature = var1;
      this.movementSpeed = var2;
      this.searchLength = var4;
      this.field_203112_e = 0;
      this.field_203113_j = var5;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.JUMP));
   }
}
