package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class Гl implements Predicate, щй, _Ъ {
   float chance;
   float lootingMultiplier;

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.KILLER_ENTITY);
   }

   public 2А func_230419_b_() {
      return АТ.RANDOM_CHANCE_WITH_LOOTING;
   }

   public static 西 builder(float var0, float var1) {
      return () -> new Гl(var0, var1);
   }

   public boolean test(9O var1) {
      ЪЮ var2 = (ЪЮ)var1.get(西т.KILLER_ENTITY);
      int var3 = 0;
      if (var2 instanceof ск) {
         var3 = ЯО.getLootingModifier((ск)var2);
      }

      return var1.getRandom().nextFloat() < this.chance + (float)var3 * this.lootingMultiplier;
   }

   private Гl(float var1, float var2) {
      this.chance = var1;
      this.lootingMultiplier = var2;
   }
}
