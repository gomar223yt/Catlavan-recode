package sg;

import java.util.function.Predicate;

public class дЮ extends ЮЬ implements Predicate {
   Гл creature;

   @Override
   protected Ды getPosition() {
      Oм var1 = (Oм)this.creature.world;
      цМ var2 = this.creature.getPosition();
      Гд var3 = Гд.from(var2);
      Гд var4 = Ьи.getClosestVillageSection(var1, var3, 2);
      return var4 != var3 ? е7.findRandomTargetBlockTowards(this.creature, 10, 7, Ды.copyCenteredHorizontally(var4.getCenter())) : null;
   }

   public дЮ(Гл var1, double var2, boolean var4) {
      super(var1, var2, 10, var4);
   }

   @Override
   public boolean shouldExecute() {
      Oм var1 = (Oм)this.creature.world;
      цМ var2 = this.creature.getPosition();
      return var1.isVillage(var2) ? false : super.shouldExecute();
   }
}
