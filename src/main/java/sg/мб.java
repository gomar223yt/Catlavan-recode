package sg;

import java.util.Random;

public class мб extends Юх implements Ж弟, Ж0 {
   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      return false;
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      return true;
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      spawnAsEntity(var1, var3, new мЕ(this));
   }

   public мб(щя$ф var1) {
      super(var1);
   }
}
