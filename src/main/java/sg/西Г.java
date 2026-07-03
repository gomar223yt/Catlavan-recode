package sg;

import java.util.List;
import java.util.function.Function;

public class 西Г extends др implements Function {
   Е_ childAnimal;
   Е_ parentAnimal;
   int delayCounter;
   double moveSpeed;

   @Override
   public boolean shouldExecute() {
      if (this.childAnimal.getGrowingAge() >= 0) {
         return false;
      } else {
         List var1 = this.childAnimal.world.getEntitiesWithinAABB(this.childAnimal.getClass(), this.childAnimal.getBoundingBox().grow(8.0, 4.0, 8.0));
         Е_ var2 = null;
         double var3 = Double.MAX_VALUE;

         for (Е_ var6 : var1) {
            if (var6.getGrowingAge() >= 0) {
               double var7 = this.childAnimal.getDistanceSq(var6);
               if (!(var7 > var3)) {
                  var3 = var7;
                  var2 = var6;
               }
            }
         }

         if (var2 == null) {
            return false;
         } else if (var3 < 9.0) {
            return false;
         } else {
            this.parentAnimal = var2;
            return true;
         }
      }
   }

   @Override
   public void resetTask() {
      this.parentAnimal = null;
   }

   @Override
   public void tick() {
      if (--this.delayCounter <= 0) {
         this.delayCounter = 10;
         this.childAnimal.getNavigator().tryMoveToEntityLiving(this.parentAnimal, this.moveSpeed);
      }
   }

   public 西Г(Е_ var1, double var2) {
      this.childAnimal = var1;
      this.moveSpeed = var2;
   }

   @Override
   public boolean shouldContinueExecuting() {
      if (this.childAnimal.getGrowingAge() >= 0) {
         return false;
      } else if (!this.parentAnimal.isAlive()) {
         return false;
      } else {
         double var1 = this.childAnimal.getDistanceSq(this.parentAnimal);
         return !(var1 < 9.0) && !(var1 > 256.0);
      }
   }

   @Override
   public void startExecuting() {
      this.delayCounter = 0;
   }
}
