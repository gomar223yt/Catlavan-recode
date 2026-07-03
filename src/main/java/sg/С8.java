package sg;

import com.google.common.collect.Maps;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class С8 implements Supplier {
   Map activityToDutiesMap = Maps.newHashMap();
   С8 EMPTY;
   С8 SIMPLE;
   С8 VILLAGER_BABY;
   С8 VILLAGER_DEFAULT;

   protected 4э getDutiesFor(必б var1) {
      return (4э)this.activityToDutiesMap.get(var1);
   }

   protected static ДК register(String var0) {
      С8 var1 = (С8)2У.register(2У.SCHEDULE, var0, new С8());
      return new ДК(var1);
   }

   public 必б getScheduledActivity(int var1) {
      return this.activityToDutiesMap
         .entrySet()
         .stream()
         .max(Comparator.comparingDouble(var1x -> (double)((4э)var1x.getValue()).updateActiveDutyTime(var1)))
         .map(Entry::getKey)
         .orElse(必б.IDLE);
   }

   public static void ОI() {
      EMPTY = register("empty").add(0, 必б.IDLE).build();
      SIMPLE = register("simple").add(5000, 必б.WORK).add(11000, 必б.REST).build();
      VILLAGER_BABY = register("villager_baby").add(10, 必б.IDLE).add(3000, 必б.PLAY).add(6000, 必б.IDLE).add(10000, 必б.PLAY).add(12000, 必б.REST).build();
      VILLAGER_DEFAULT = register("villager_default").add(10, 必б.IDLE).add(2000, 必б.WORK).add(9000, 必б.MEET).add(11000, 必б.IDLE).add(12000, 必б.REST).build();
   }

   protected void createDutiesFor(必б var1) {
      if (!this.activityToDutiesMap.containsKey(var1)) {
         this.activityToDutiesMap.put(var1, new 4э());
      }
   }

   protected List getAllDutiesExcept(必б var1) {
      return this.activityToDutiesMap.entrySet().stream().filter(var1x -> var1x.getKey() != var1).map(Entry::getValue).collect(Collectors.toList());
   }
}
