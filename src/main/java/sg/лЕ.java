package sg;

import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class лЕ extends Юо implements Predicate {
   long field_220525_b;
   int field_225456_c;
   float field_220524_a;
   Long2LongMap field_225455_b = new Long2LongOpenHashMap();

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      if (var1.getGameTime() - this.field_220525_b < 20L) {
         return false;
      } else {
         Гл var3 = (Гл)var2;
         М1 var4 = var1.getPointOfInterestManager();
         Optional var5 = var4.func_234148_d_(Гш.HOME.getPredicate(), var2.getPosition(), 48, М1$ф.ANY);
         return var5.isPresent() && !(((цМ)var5.get()).distanceSq(var3.getPosition()) <= 4.0);
      }
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      this.field_225456_c = 0;
      this.field_220525_b = var1.getGameTime() + (long)var1.getRandom().nextInt(20);
      Гл var5 = (Гл)var2;
      М1 var6 = var1.getPointOfInterestManager();
      Predicate var7 = var1x -> {
         long var2x = var1x.toLong();
         if (this.field_225455_b.containsKey(var2x)) {
            return false;
         } else if (++this.field_225456_c >= 5) {
            return false;
         } else {
            this.field_225455_b.put(var2x, this.field_220525_b + 40L);
            return true;
         }
      };
      Stream var8 = var6.findAll(Гш.HOME.getPredicate(), var7, var2.getPosition(), 48, М1$ф.ANY);
      жИ var9 = var5.getNavigator().pathfind(var8, Гш.HOME.getValidRange());
      if (var9 != null && var9.reachesTarget()) {
         цМ var10 = var9.getTarget();
         Optional var11 = var6.getType(var10);
         if (var11.isPresent()) {
            var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(var10, this.field_220524_a, 1));
            Э9.func_218801_c(var1, var10);
         }
      } else if (this.field_225456_c < 5) {
         this.field_225455_b.long2LongEntrySet().removeIf(var1x -> var1x.getLongValue() < this.field_220525_b);
      }
   }

   public лЕ(float var1) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.VALUE_ABSENT, кы.HOME, ро.VALUE_ABSENT));
      this.field_220524_a = var1;
   }
}
