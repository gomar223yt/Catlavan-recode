package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class _я extends Юо implements Predicate {
   жИ field_220488_a;
   цМ field_220489_b;
   int field_242302_b;
   float field_220490_c;

   protected void updateTask(Oм var1, 0Ф var2, long var3) {
      жИ var5 = var2.getNavigator().getPath();
      ЭО var6 = var2.getBrain();
      if (this.field_220488_a != var5) {
         this.field_220488_a = var5;
         var6.setMemory(кы.PATH, var5);
      }

      if (var5 != null && this.field_220489_b != null) {
         lИ var7 = (lИ)var6.getMemory(кы.WALK_TARGET).get();
         if (var7.getTarget().getBlockPos().distanceSq(this.field_220489_b) > 4.0 && this.func_220487_a(var2, var7, var1.getGameTime())) {
            this.field_220489_b = var7.getTarget().getBlockPos();
            this.startExecuting(var1, var2, var3);
         }
      }
   }

   protected boolean shouldExecute(Oм var1, 0Ф var2) {
      if (this.field_242302_b > 0) {
         this.field_242302_b--;
         return false;
      } else {
         ЭО var3 = var2.getBrain();
         lИ var4 = (lИ)var3.getMemory(кы.WALK_TARGET).get();
         boolean var5 = this.hasReachedTarget(var2, var4);
         if (!var5 && this.func_220487_a(var2, var4, var1.getGameTime())) {
            this.field_220489_b = var4.getTarget().getBlockPos();
            return true;
         } else {
            var3.removeMemory(кы.WALK_TARGET);
            if (var5) {
               var3.removeMemory(кы.CANT_REACH_WALK_TARGET_SINCE);
            }

            return false;
         }
      }
   }

   private boolean hasReachedTarget(0Ф var1, lИ var2) {
      return var2.getTarget().getBlockPos().manhattanDistance(var1.getPosition()) <= var2.getDistance();
   }

   private boolean func_220487_a(0Ф var1, lИ var2, long var3) {
      цМ var5 = var2.getTarget().getBlockPos();
      this.field_220488_a = var1.getNavigator().getPathToPos(var5, 0);
      this.field_220490_c = var2.getSpeed();
      ЭО var6 = var1.getBrain();
      if (this.hasReachedTarget(var1, var2)) {
         var6.removeMemory(кы.CANT_REACH_WALK_TARGET_SINCE);
      } else {
         boolean var7 = this.field_220488_a != null && this.field_220488_a.reachesTarget();
         if (var7) {
            var6.removeMemory(кы.CANT_REACH_WALK_TARGET_SINCE);
         } else if (!var6.hasMemory(кы.CANT_REACH_WALK_TARGET_SINCE)) {
            var6.setMemory(кы.CANT_REACH_WALK_TARGET_SINCE, var3);
         }

         if (this.field_220488_a != null) {
            return true;
         }

         Ды var8 = е7.findRandomTargetBlockTowards((Гл)var1, 10, 7, Ды.copyCenteredHorizontally(var5));
         if (var8 != null) {
            this.field_220488_a = var1.getNavigator().getPathToPos(var8.x, var8.y, var8.z, 0);
            return this.field_220488_a != null;
         }
      }

      return false;
   }

   protected void startExecuting(Oм var1, 0Ф var2, long var3) {
      var2.getBrain().setMemory(кы.PATH, this.field_220488_a);
      var2.getNavigator().setPath(this.field_220488_a, (double)this.field_220490_c);
   }

   public _я() {
      this(150, 250);
   }

   public _я(int var1, int var2) {
      super(ImmutableMap.of(кы.CANT_REACH_WALK_TARGET_SINCE, ро.REGISTERED, кы.PATH, ро.VALUE_ABSENT, кы.WALK_TARGET, ро.VALUE_PRESENT), var1, var2);
   }

   protected boolean shouldContinueExecuting(Oм var1, 0Ф var2, long var3) {
      if (this.field_220488_a != null && this.field_220489_b != null) {
         Optional var5 = var2.getBrain().getMemory(кы.WALK_TARGET);
         诶М var6 = var2.getNavigator();
         return !var6.noPath() && var5.isPresent() && !this.hasReachedTarget(var2, (lИ)var5.get());
      } else {
         return false;
      }
   }

   protected void resetTask(Oм var1, 0Ф var2, long var3) {
      if (var2.getBrain().hasMemory(кы.WALK_TARGET)
         && !this.hasReachedTarget(var2, (lИ)var2.getBrain().getMemory(кы.WALK_TARGET).get())
         && var2.getNavigator().func_244428_t()) {
         this.field_242302_b = var1.getRandom().nextInt(40);
      }

      var2.getNavigator().clearPath();
      var2.getBrain().removeMemory(кы.WALK_TARGET);
      var2.getBrain().removeMemory(кы.PATH);
      this.field_220488_a = null;
   }
}
