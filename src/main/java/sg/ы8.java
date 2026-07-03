package sg;

import java.util.EnumSet;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ы8 extends др implements Consumer {
   int eatingGrassTimer;
   Вг entityWorld;
   0Ф grassEaterEntity;
   static Predicate IS_GRASS;

   @Override
   public boolean shouldContinueExecuting() {
      return this.eatingGrassTimer > 0;
   }

   public int getEatingGrassTimer() {
      return this.eatingGrassTimer;
   }

   @Override
   public void startExecuting() {
      this.eatingGrassTimer = 40;
      this.entityWorld.setEntityState(this.grassEaterEntity, (byte)10);
      this.grassEaterEntity.getNavigator().clearPath();
   }

   public ы8(0Ф var1) {
      this.grassEaterEntity = var1;
      this.entityWorld = var1.world;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK, др$西.JUMP));
   }

   @Override
   public void tick() {
      this.eatingGrassTimer = Math.max(0, this.eatingGrassTimer - 1);
      if (this.eatingGrassTimer == 4) {
         цМ var1 = this.grassEaterEntity.getPosition();
         if (IS_GRASS.test(this.entityWorld.getBlockState(var1))) {
            if (this.entityWorld.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
               this.entityWorld.destroyBlock(var1, false);
            }

            this.grassEaterEntity.eatGrassBonus();
         } else {
            цМ var2 = var1.down();
            if (this.entityWorld.getBlockState(var2).isIn(Рщ.GRASS_BLOCK)) {
               if (this.entityWorld.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
                  this.entityWorld.playEvent(2001, var2, Лм.getStateId(Рщ.GRASS_BLOCK.getDefaultState()));
                  this.entityWorld.setBlockState(var2, Рщ.DIRT.getDefaultState(), 2);
               }

               this.grassEaterEntity.eatGrassBonus();
            }
         }
      }
   }

   @Override
   public boolean shouldExecute() {
      if (this.grassEaterEntity.getRNG().nextInt(this.grassEaterEntity.isChild() ? 50 : 1000) != 0) {
         return false;
      } else {
         цМ var1 = this.grassEaterEntity.getPosition();
         return IS_GRASS.test(this.entityWorld.getBlockState(var1)) ? true : this.entityWorld.getBlockState(var1.down()).isIn(Рщ.GRASS_BLOCK);
      }
   }

   public static void еъ() {
      IS_GRASS = 西х.forBlock(Рщ.GRASS);
   }

   @Override
   public void resetTask() {
      this.eatingGrassTimer = 0;
   }
}
