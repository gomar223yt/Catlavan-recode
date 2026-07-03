package sg;

import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class 必Й extends Щы implements Supplier {
   Long2LongMap bedPositionToTimeMap = new Long2LongOpenHashMap();
   int bedsFound;
   long persistTime;

   public 必Й() {
      super(20);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.NEAREST_BED);
   }

   protected void update(Oм var1, 0Ф var2) {
      if (var2.isChild()) {
         this.bedsFound = 0;
         this.persistTime = var1.getGameTime() + (long)var1.getRandom().nextInt(20);
         М1 var3 = var1.getPointOfInterestManager();
         Predicate var4 = var1x -> {
            long var2x = var1x.toLong();
            if (this.bedPositionToTimeMap.containsKey(var2x)) {
               return false;
            } else if (++this.bedsFound >= 5) {
               return false;
            } else {
               this.bedPositionToTimeMap.put(var2x, this.persistTime + 40L);
               return true;
            }
         };
         Stream var5 = var3.findAll(Гш.HOME.getPredicate(), var4, var2.getPosition(), 48, М1$ф.ANY);
         жИ var6 = var2.getNavigator().pathfind(var5, Гш.HOME.getValidRange());
         if (var6 != null && var6.reachesTarget()) {
            цМ var7 = var6.getTarget();
            Optional var8 = var3.getType(var7);
            if (var8.isPresent()) {
               var2.getBrain().setMemory(кы.NEAREST_BED, var7);
            }
         } else if (this.bedsFound < 5) {
            this.bedPositionToTimeMap.long2LongEntrySet().removeIf(var1x -> var1x.getLongValue() < this.persistTime);
         }
      }
   }
}
