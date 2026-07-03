package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import java.util.List;

public class БР$西 implements Comparable {
   boolean meat;
   boolean fastToEat;
   List effects = Lists.newArrayList();
   boolean alwaysEdible;
   float saturation;
   int value;

   public БР$西 meat() {
      this.meat = true;
      return this;
   }

   public БР$西 fastToEat() {
      this.fastToEat = true;
      return this;
   }

   public БР$西 setAlwaysEdible() {
      this.alwaysEdible = true;
      return this;
   }

   public БР$西 saturation(float var1) {
      this.saturation = var1;
      return this;
   }

   public БР build() {
      return new БР(this.value, this.saturation, this.meat, this.alwaysEdible, this.fastToEat, this.effects);
   }

   public БР$西 hunger(int var1) {
      this.value = var1;
      return this;
   }

   public БР$西 effect(хЛ var1, float var2) {
      this.effects.add(Pair.of(var1, var2));
      return this;
   }
}
