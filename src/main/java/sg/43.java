package sg;

import java.util.List;
import java.util.Random;

public class 43 extends Дб implements Ж弟 {
   Random random;

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      var1.playSound(
         (М3)null,
         var2.getPosX(),
         var2.getPosY(),
         var2.getPosZ(),
         фы.ENTITY_LINGERING_POTION_THROW,
         А衣.NEUTRAL,
         0.5F,
         0.4F / (random.nextFloat() * 0.4F + 0.8F)
      );
      return super.onItemRightClick(var1, var2, var3);
   }

   @Override
   public void addInformation(мЕ var1, Вг var2, List var3, Яа var4) {
      Ьь.addPotionTooltip(var1, var3, 0.25F);
   }

   public _3/* $VF was: 43*/(ф9$西 var1) {
      super(var1);
   }
}
