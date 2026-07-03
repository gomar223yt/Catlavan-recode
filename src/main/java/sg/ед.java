package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class ед extends Щы implements Supplier {
   @Override
   protected void update(Oм var1, ск var2) {
      ЭО var3 = var2.getBrain();
      var3.setMemory(кы.NEAREST_REPELLENT, findNearestRepellent(var1, var2));
      Optional var4 = Optional.empty();
      Optional var5 = Optional.empty();
      Optional var6 = Optional.empty();
      Optional var7 = Optional.empty();
      Optional var8 = Optional.empty();
      Optional var9 = Optional.empty();
      Optional var10 = Optional.empty();
      int var11 = 0;
      ArrayList var12 = Lists.newArrayList();
      ArrayList var13 = Lists.newArrayList();

      for (ск var15 : (List)var3.getMemory(кы.VISIBLE_MOBS).orElse(ImmutableList.of())) {
         if (var15 instanceof р5) {
            р5 var20 = (р5)var15;
            if (var20.isChild() && !var6.isPresent()) {
               var6 = Optional.of(var20);
            } else if (var20.func_234363_eJ_()) {
               var11++;
               if (!var5.isPresent() && var20.func_234365_eM_()) {
                  var5 = Optional.of(var20);
               }
            }
         } else if (var15 instanceof 西у) {
            var12.add((西у)var15);
         } else if (var15 instanceof пф) {
            пф var19 = (пф)var15;
            if (var19.isChild() && !var7.isPresent()) {
               var7 = Optional.of(var19);
            } else if (var19.func_242337_eM()) {
               var12.add(var19);
            }
         } else if (var15 instanceof М3) {
            М3 var16 = (М3)var15;
            if (!var9.isPresent() && 诶А.CAN_HOSTILE_AI_TARGET.test(var15) && !必т.func_234460_a_(var16)) {
               var9 = Optional.of(var16);
            }

            if (!var10.isPresent() && !var16.isSpectator() && 必т.func_234482_b_(var16)) {
               var10 = Optional.of(var16);
            }
         } else if (var4.isPresent() || !(var15 instanceof ЛЯ) && !(var15 instanceof Вэ)) {
            if (!var8.isPresent() && 必т.func_234459_a_(var15.getType())) {
               var8 = Optional.of(var15);
            }
         } else {
            var4 = Optional.of((0Ф)var15);
         }
      }

      for (ск var18 : (List)var3.getMemory(кы.MOBS).orElse(ImmutableList.of())) {
         if (var18 instanceof фй && ((фй)var18).func_242337_eM()) {
            var13.add((фй)var18);
         }
      }

      var3.setMemory(кы.NEAREST_VISIBLE_NEMESIS, var4);
      var3.setMemory(кы.NEAREST_VISIBLE_HUNTABLE_HOGLIN, var5);
      var3.setMemory(кы.NEAREST_VISIBLE_BABY_HOGLIN, var6);
      var3.setMemory(кы.NEAREST_VISIBLE_ZOMBIFIED, var8);
      var3.setMemory(кы.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD, var9);
      var3.setMemory(кы.NEAREST_PLAYER_HOLDING_WANTED_ITEM, var10);
      var3.setMemory(кы.NEAREST_ADULT_PIGLINS, var13);
      var3.setMemory(кы.NEAREST_VISIBLE_ADULT_PIGLINS, var12);
      var3.setMemory(кы.VISIBLE_ADULT_PIGLIN_COUNT, var12.size());
      var3.setMemory(кы.VISIBLE_ADULT_HOGLIN_COUNT, var11);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(
         кы.VISIBLE_MOBS,
         кы.MOBS,
         кы.NEAREST_VISIBLE_NEMESIS,
         кы.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD,
         кы.NEAREST_PLAYER_HOLDING_WANTED_ITEM,
         кы.NEAREST_VISIBLE_HUNTABLE_HOGLIN,
         new кы[]{
            кы.NEAREST_VISIBLE_BABY_HOGLIN,
            кы.NEAREST_VISIBLE_ADULT_PIGLINS,
            кы.NEAREST_ADULT_PIGLINS,
            кы.VISIBLE_ADULT_PIGLIN_COUNT,
            кы.VISIBLE_ADULT_HOGLIN_COUNT,
            кы.NEAREST_REPELLENT
         }
      );
   }

   private static boolean isRepellent(Oм var0, цМ var1) {
      йщ var2 = var0.getBlockState(var1);
      boolean var3 = var2.isIn(Еи.PIGLIN_REPELLENTS);
      return var3 && var2.isIn(Рщ.SOUL_CAMPFIRE) ? НВ.isLit(var2) : var3;
   }

   private static Optional findNearestRepellent(Oм var0, ск var1) {
      return цМ.getClosestMatchingPosition(var1.getPosition(), 8, 4, var1x -> isRepellent(var0, var1x));
   }
}
