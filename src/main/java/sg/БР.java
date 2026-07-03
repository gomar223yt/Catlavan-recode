package sg;

import java.util.List;

public class БР implements Comparable {
   float saturation;
   boolean meat;
   boolean fastToEat;
   int value;
   List effects;
   boolean canEatWhenFull;

   public float getSaturation() {
      return this.saturation;
   }

   public boolean isMeat() {
      return this.meat;
   }

   public boolean isFastEating() {
      return this.fastToEat;
   }

   public int getHealing() {
      return this.value;
   }

   public List getEffects() {
      return this.effects;
   }

   private БР(int var1, float var2, boolean var3, boolean var4, boolean var5, List var6) {
      this.value = var1;
      this.saturation = var2;
      this.meat = var3;
      this.canEatWhenFull = var4;
      this.fastToEat = var5;
      this.effects = var6;
   }

   public boolean canEatWhenFull() {
      return this.canEatWhenFull;
   }
}
