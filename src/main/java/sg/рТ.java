package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class рТ extends Щы implements Supplier {
   static ImmutableMap enemyPresenceRange;

   @Override
   protected void update(Oм var1, ск var2) {
      var2.getBrain().setMemory(кы.NEAREST_HOSTILE, this.findNearestHostile(var2));
   }

   private int compareHostileDistances(ск var1, ск var2, ск var3) {
      return УХ.floor(var2.getDistanceSq(var1) - var3.getDistanceSq(var1));
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.NEAREST_HOSTILE);
   }

   private Optional findNearestHostile(ск var1) {
      return this.getVisibleEntities(var1)
         .flatMap(
            var2 -> var2.stream()
                  .filter(this::hasPresence)
                  .filter(var2x -> this.canNoticePresence(var1, var2x))
                  .min((var2x, var3) -> this.compareHostileDistances(var1, var2x, var3))
         );
   }

   public static void 必3() {
      enemyPresenceRange = ImmutableMap.builder()
         .put(1Х.DROWNED, 8.0F)
         .put(1Х.EVOKER, 12.0F)
         .put(1Х.HUSK, 8.0F)
         .put(1Х.ILLUSIONER, 12.0F)
         .put(1Х.PILLAGER, 15.0F)
         .put(1Х.RAVAGER, 12.0F)
         .put(1Х.VEX, 8.0F)
         .put(1Х.VINDICATOR, 10.0F)
         .put(1Х.ZOGLIN, 10.0F)
         .put(1Х.ZOMBIE, 8.0F)
         .put(1Х.ZOMBIE_VILLAGER, 8.0F)
         .build();
   }

   private Optional getVisibleEntities(ск var1) {
      return var1.getBrain().getMemory(кы.VISIBLE_MOBS);
   }

   private boolean hasPresence(ск var1) {
      return enemyPresenceRange.containsKey(var1.getType());
   }

   private boolean canNoticePresence(ск var1, ск var2) {
      float var3 = (Float)enemyPresenceRange.get(var2.getType());
      return var2.getDistanceSq(var1) <= (double)(var3 * var3);
   }
}
