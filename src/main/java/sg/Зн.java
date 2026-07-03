package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

public class Зн extends Юо implements ToDoubleFunction {
   int field_220459_c;
   Optional hidingPos = Optional.empty();
   int field_220458_b;
   float speed;

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      Optional var3 = var1.getPointOfInterestManager().find(var0 -> var0 == Гш.HOME, var0 -> true, var2.getPosition(), this.field_220459_c + 1, М1$ф.ANY);
      if (var3.isPresent() && ((цМ)var3.get()).withinDistance(var2.getPositionVec(), (double)this.field_220459_c)) {
         this.hidingPos = var3;
      } else {
         this.hidingPos = Optional.empty();
      }

      return true;
   }

   public Зн(int var1, float var2, int var3) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.VALUE_ABSENT, кы.HOME, ро.REGISTERED, кы.HIDING_PLACE, ро.REGISTERED));
      this.field_220458_b = var1;
      this.speed = var2;
      this.field_220459_c = var3;
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      Optional var6 = this.hidingPos;
      if (!var6.isPresent()) {
         var6 = var1.getPointOfInterestManager()
            .getRandom(var0 -> var0 == Гш.HOME, var0 -> true, М1$ф.ANY, var2.getPosition(), this.field_220458_b, var2.getRNG());
         if (!var6.isPresent()) {
            Optional var7 = var5.getMemory(кы.HOME);
            if (var7.isPresent()) {
               var6 = Optional.of(((ъ5)var7.get()).getPos());
            }
         }
      }

      if (var6.isPresent()) {
         var5.removeMemory(кы.PATH);
         var5.removeMemory(кы.LOOK_TARGET);
         var5.removeMemory(кы.BREED_TARGET);
         var5.removeMemory(кы.INTERACTION_TARGET);
         var5.setMemory(кы.HIDING_PLACE, ъ5.getPosition(var1.getDimensionKey(), (цМ)var6.get()));
         if (!((цМ)var6.get()).withinDistance(var2.getPositionVec(), (double)this.field_220459_c)) {
            var5.setMemory(кы.WALK_TARGET, new lИ((цМ)var6.get(), this.speed, this.field_220459_c));
         }
      }
   }
}
