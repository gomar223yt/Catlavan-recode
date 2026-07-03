package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.Long2LongFunction;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.LongUnaryOperator;

public class щУ implements Function, it.unimi.dsi.fastutil.Function, LongUnaryOperator, Long2LongFunction, Map, Long2LongMap {
   public static ImmutableList meet(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(2, new ЫЩ(ImmutableList.of(Pair.of(new аЬ(кы.MEETING_POINT, 0.4F, 40), 2), Pair.of(new Ыр(), 2)))),
         Pair.of(10, new Х西(400, 1600)),
         Pair.of(10, new 3Ч(1Х.PLAYER, 4)),
         Pair.of(2, new 29(кы.MEETING_POINT, var1, 6, 100, 200)),
         Pair.of(3, new ъа(100)),
         Pair.of(3, new ЛO(Гш.MEETING, кы.MEETING_POINT)),
         Pair.of(3, new 1П(ImmutableMap.of(), ImmutableSet.of(кы.INTERACTION_TARGET), 西й.ORDERED, ФO.RUN_ONE, ImmutableList.of(Pair.of(new кФ(), 1)))),
         lookAtMany(),
         Pair.of(99, new т3())
      );
   }

   public static ImmutableList work(СХ var0, float var1) {
      Object var2;
      if (var0 == СХ.FARMER) {
         var2 = new ЬЮ();
      } else {
         var2 = new Iс();
      }

      return ImmutableList.of(
         lookAtPlayerOrVillager(),
         Pair.of(
            5,
            new ЫЩ(
               ImmutableList.of(
                  Pair.of(var2, 7),
                  Pair.of(new аЬ(кы.JOB_SITE, 0.4F, 4), 2),
                  Pair.of(new Ь必(кы.JOB_SITE, 0.4F, 1, 10), 5),
                  Pair.of(new тъ(кы.SECONDARY_JOB_SITE, var1, 1, 6, кы.JOB_SITE), 5),
                  Pair.of(new тС(), var0 == СХ.FARMER ? 2 : 5),
                  Pair.of(new Ы诶(), var0 == СХ.FARMER ? 4 : 7)
               )
            )
         ),
         Pair.of(10, new Х西(400, 1600)),
         Pair.of(10, new 3Ч(1Х.PLAYER, 4)),
         Pair.of(2, new 29(кы.JOB_SITE, var1, 9, 100, 1200)),
         Pair.of(3, new ъа(100)),
         Pair.of(99, new т3())
      );
   }

   public static ImmutableList panic(СХ var0, float var1) {
      float var2 = var1 * 1.5F;
      return ImmutableList.of(
         Pair.of(0, new ъД()),
         Pair.of(1, 8К.func_233965_b_(кы.NEAREST_HOSTILE, var2, 6, false)),
         Pair.of(1, 8К.func_233965_b_(кы.HURT_BY_ENTITY, var2, 6, false)),
         Pair.of(3, new ЩИ(var2, 2, 2)),
         lookAtPlayerOrVillager()
      );
   }

   public static ImmutableList play(float var0) {
      return ImmutableList.of(
         Pair.of(0, new _я(80, 120)),
         lookAtMany(),
         Pair.of(5, new вБ()),
         Pair.of(
            5,
            new ЫЩ(
               ImmutableMap.of(кы.VISIBLE_VILLAGER_BABIES, ро.VALUE_ABSENT),
               ImmutableList.of(
                  Pair.of(НФ.func_220445_a(1Х.VILLAGER, 8, кы.INTERACTION_TARGET, var0, 2), 2),
                  Pair.of(НФ.func_220445_a(1Х.CAT, 8, кы.INTERACTION_TARGET, var0, 2), 1),
                  Pair.of(new ЩИ(var0), 1),
                  Pair.of(new йС(var0, 2), 1),
                  Pair.of(new К_(var0), 2),
                  Pair.of(new Ы弟(20, 40), 2)
               )
            )
         ),
         Pair.of(99, new т3())
      );
   }

   private static Pair lookAtPlayerOrVillager() {
      return Pair.of(5, new ЫЩ(ImmutableList.of(Pair.of(new ек(1Х.VILLAGER, 8.0F), 2), Pair.of(new ек(1Х.PLAYER, 8.0F), 2), Pair.of(new Ы弟(30, 60), 8))));
   }

   public static ImmutableList hide(СХ var0, float var1) {
      byte var2 = 2;
      return ImmutableList.of(Pair.of(0, new О9(15, 3)), Pair.of(1, new Зн(32, var1 * 1.25F, 2)), lookAtPlayerOrVillager());
   }

   public static ImmutableList raid(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(0, new ЫЩ(ImmutableList.of(Pair.of(new Чц(var1), 5), Pair.of(new 1в(var1 * 1.1F), 2)))),
         Pair.of(0, new ью(600, 600)),
         Pair.of(2, new уМ(24, var1 * 1.4F)),
         lookAtPlayerOrVillager(),
         Pair.of(99, new 1弟())
      );
   }

   public static ImmutableList preRaid(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(0, new 4ы()),
         Pair.of(0, new ЫЩ(ImmutableList.of(Pair.of(new 29(кы.MEETING_POINT, var1 * 1.5F, 2, 150, 200), 6), Pair.of(new ЩИ(var1 * 1.5F), 2)))),
         lookAtPlayerOrVillager(),
         Pair.of(99, new 1弟())
      );
   }

   private static Pair lookAtMany() {
      return Pair.of(
         5,
         new ЫЩ(
            ImmutableList.of(
               Pair.of(new ек(1Х.CAT, 8.0F), 8),
               Pair.of(new ек(1Х.VILLAGER, 8.0F), 2),
               Pair.of(new ек(1Х.PLAYER, 8.0F), 2),
               Pair.of(new ек(вЦ.CREATURE, 8.0F), 1),
               Pair.of(new ек(вЦ.WATER_CREATURE, 8.0F), 1),
               Pair.of(new ек(вЦ.WATER_AMBIENT, 8.0F), 1),
               Pair.of(new ек(вЦ.MONSTER, 8.0F), 1),
               Pair.of(new Ы弟(30, 60), 2)
            )
         )
      );
   }

   public static ImmutableList idle(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(
            2,
            new ЫЩ(
               ImmutableList.of(
                  Pair.of(НФ.func_220445_a(1Х.VILLAGER, 8, кы.INTERACTION_TARGET, var1, 2), 2),
                  Pair.of(new НФ(1Х.VILLAGER, 8, вЮ::canBreed, вЮ::canBreed, кы.BREED_TARGET, var1, 2), 1),
                  Pair.of(НФ.func_220445_a(1Х.CAT, 8, кы.INTERACTION_TARGET, var1, 2), 1),
                  Pair.of(new ЩИ(var1), 1),
                  Pair.of(new йС(var1, 2), 1),
                  Pair.of(new К_(var1), 1),
                  Pair.of(new Ы弟(30, 60), 1)
               )
            )
         ),
         Pair.of(3, new ъа(100)),
         Pair.of(3, new 3Ч(1Х.PLAYER, 4)),
         Pair.of(3, new Х西(400, 1600)),
         Pair.of(3, new 1П(ImmutableMap.of(), ImmutableSet.of(кы.INTERACTION_TARGET), 西й.ORDERED, ФO.RUN_ONE, ImmutableList.of(Pair.of(new кФ(), 1)))),
         Pair.of(3, new 1П(ImmutableMap.of(), ImmutableSet.of(кы.BREED_TARGET), 西й.ORDERED, ФO.RUN_ONE, ImmutableList.of(Pair.of(new ел(), 1)))),
         lookAtMany(),
         Pair.of(99, new т3())
      );
   }

   public static ImmutableList core(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(0, new В西(0.8F)),
         Pair.of(0, new цФ()),
         Pair.of(0, new ПЧ(45, 90)),
         Pair.of(0, new АЙ()),
         Pair.of(0, new тН()),
         Pair.of(0, new _п()),
         Pair.of(0, new ищ()),
         Pair.of(0, new ЛO(var0.getPointOfInterest(), кы.JOB_SITE)),
         Pair.of(0, new ЛO(var0.getPointOfInterest(), кы.POTENTIAL_JOB_SITE)),
         Pair.of(1, new _я()),
         Pair.of(2, new Ых(var0)),
         Pair.of(3, new 8Р(var1)),
         new Pair[]{
            Pair.of(5, new КO(var1, false, 4)),
            Pair.of(6, new од(var0.getPointOfInterest(), кы.JOB_SITE, кы.POTENTIAL_JOB_SITE, true, Optional.empty())),
            Pair.of(7, new 衣Ю(var1)),
            Pair.of(8, new Ыь(var1)),
            Pair.of(10, new од(Гш.HOME, кы.HOME, false, Optional.of((byte)14))),
            Pair.of(10, new од(Гш.MEETING, кы.MEETING_POINT, true, Optional.of((byte)14))),
            Pair.of(10, new гЬ()),
            Pair.of(10, new фт())
         }
      );
   }

   public static ImmutableList rest(СХ var0, float var1) {
      return ImmutableList.of(
         Pair.of(2, new 29(кы.HOME, var1, 1, 150, 1200)),
         Pair.of(3, new ЛO(Гш.HOME, кы.HOME)),
         Pair.of(3, new ду()),
         Pair.of(
            5,
            new ЫЩ(
               ImmutableMap.of(кы.HOME, ро.VALUE_ABSENT),
               ImmutableList.of(Pair.of(new лЕ(var1), 1), Pair.of(new Д3(var1), 4), Pair.of(new Iя(var1, 4), 2), Pair.of(new Ы弟(20, 40), 2))
            )
         ),
         lookAtPlayerOrVillager(),
         Pair.of(99, new т3())
      );
   }
}
