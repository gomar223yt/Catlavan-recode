package sg;

import java.util.function.Predicate;

public class мэ extends ЮЬ implements Predicate {
   Гл creature;
   float probability;

   @Override
   protected Ды getPosition() {
      if (this.creature.isInWaterOrBubbleColumn()) {
         Ды var1 = е7.getLandPos(this.creature, 15, 7);
         return var1 == null ? super.getPosition() : var1;
      } else {
         return this.creature.getRNG().nextFloat() >= this.probability ? е7.getLandPos(this.creature, 10, 7) : super.getPosition();
      }
   }

   public мэ(Гл var1, double var2, float var4) {
      super(var1, var2);
      this.probability = var4;
   }

   public мэ(Гл var1, double var2) {
      this(var1, var2, 0.001F);
   }
}
